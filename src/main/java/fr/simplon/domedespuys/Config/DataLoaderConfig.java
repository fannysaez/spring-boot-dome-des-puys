package fr.simplon.domedespuys.Config;

import com.github.javafaker.Faker;
import com.github.slugify.Slugify;
import fr.simplon.domedespuys.Entity.OrderProduct;
import fr.simplon.domedespuys.Entity.Purchase;
import fr.simplon.domedespuys.Entity.EnumPurchaseStatus;
import fr.simplon.domedespuys.Entity.Image;
import fr.simplon.domedespuys.Entity.Product;
import fr.simplon.domedespuys.Entity.Address;
import fr.simplon.domedespuys.Entity.Brand;
import fr.simplon.domedespuys.Entity.User;
import fr.simplon.domedespuys.Repository.OrderProductRepository;
import fr.simplon.domedespuys.Repository.PurchaseRepository;
import fr.simplon.domedespuys.Repository.ImageRepository;
import fr.simplon.domedespuys.Repository.ProductRepository;
import fr.simplon.domedespuys.Repository.AddressRepository;
import fr.simplon.domedespuys.Repository.BrandRepository;
import fr.simplon.domedespuys.Repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Locale;
import java.util.Random;

@Component
public class DataLoaderConfig implements CommandLineRunner {

    private UserRepository userRepository;
    private BrandRepository brandRepository;
    private AddressRepository addressRepository;
    private ProductRepository productRepository;
    private ImageRepository imageRepository;
    private PurchaseRepository purchaseRepository;
    private OrderProductRepository orderProductRepository;
    private BCryptPasswordEncoder passwordEncoder;

    public DataLoaderConfig(UserRepository userRepository, BrandRepository brandRepository,
                            AddressRepository addressRepository, ProductRepository productRepository,
                            ImageRepository imageRepository, PurchaseRepository purchaseRepository,
                            OrderProductRepository orderProductRepository,
                            BCryptPasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.brandRepository = brandRepository;
        this.addressRepository = addressRepository;
        this.productRepository = productRepository;
        this.imageRepository = imageRepository;
        this.purchaseRepository = purchaseRepository;
        this.orderProductRepository = orderProductRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void run(String... args) {
        createUsers();
        createBrands();
        createAddresses();
        createProducts();
        createImages();
        createPurchases();
        createOrderProducts();
    }

    private void createUsers() {
        if (userRepository.count() == 0) {
            Faker faker = new Faker(Locale.of("fr"));

            for (int i = 0; i < 100; i++) {
                User user = new User();
                user.setFirstname(faker.name().firstName());
                user.setLastname(faker.name().lastName());

                String email = faker.internet().emailAddress(
                        (user.getFirstname() + "." + user.getLastname()).toLowerCase()
                );
                user.setEmail(email);
                user.setPassword(passwordEncoder.encode("123"));

                String roles = "[\"ROLE_USER\"]";
                if (i == 0) {
                    roles = "[\"ROLE_USER\", \"ROLE_ADMIN\"]";
                    user.setFirstname("Admin");
                    user.setLastname("Admin");
                    user.setEmail("admin@domedespuys.fr");
                }
                user.setRoles(roles);

                if (hasProbability(2, 3)) {
                    user.setPhone(faker.phoneNumber().phoneNumber());
                }

                LocalDateTime createdAt = new java.sql.Date(faker.date().birthday(0, 5).getTime())
                        .toLocalDate().atTime(0, 0);
                user.setCreatedAt(createdAt);

                userRepository.save(user);
            }
        }
    }

    private void createBrands() {
        if (brandRepository.count() == 0) {
            Faker faker = new Faker(Locale.of("fr"));
            Slugify slugify = Slugify.builder().build();

            for (int i = 0; i < 50; i++) {
                Brand brand = new Brand();
                String label = faker.company().name();
                brand.setLabel(label);
                brand.setSlug(slugify.slugify(label));
                if (hasProbability(1, 2)) {
                    brand.setLogo("https://picsum.photos/seed/" + slugify.slugify(label) + "/200");
                }
                brandRepository.save(brand);
            }
        }
    }

    private void createAddresses() {
        if (addressRepository.count() == 0) {
            Faker faker = new Faker(Locale.of("fr"));
            List<User> users = userRepository.findAll();

            for (int i = 0; i < 120; i++) {
                Address address = new Address();
                address.setLine(faker.address().streetAddress());
                if (hasProbability(1, 4)) {
                    address.setExtraLine(faker.address().secondaryAddress());
                }
                address.setCity(faker.address().city());
                address.setZipCode(faker.address().zipCode());
                address.setCountry(faker.address().country());

                if (hasProbability(1, 2)) {
                    address.setPhone(faker.phoneNumber().phoneNumber());
                }
                address.setFirstname(faker.name().firstName());
                address.setLastname(faker.name().lastName());

                User randomUser = users.get(faker.number().numberBetween(0, users.size()));
                address.setUser(randomUser);

                LocalDateTime createdAt = new java.sql.Date(faker.date().birthday(0, 5).getTime())
                        .toLocalDate().atTime(0, 0);
                address.setCreatedAt(createdAt);

                addressRepository.save(address);
            }
        }
    }

    private void createProducts() {
        if (productRepository.count() == 0) {
            Faker faker = new Faker(Locale.of("fr"));
            Slugify slugify = Slugify.builder().build();
            List<Brand> brands = brandRepository.findAll();

            for (int i = 0; i < 180; i++) {
                Product product = new Product();
                String label = faker.commerce().productName();
                product.setLabel(label);
                product.setSlug(slugify.slugify(label + "-" + i));

                if (hasProbability(3, 4)) {
                    product.setDescription(faker.lorem().paragraph());
                }

                BigDecimal price = new BigDecimal(faker.commerce().price());
                product.setPrice(price);

                Brand randomBrand = brands.get(faker.number().numberBetween(0, brands.size()));
                product.setBrand(randomBrand);

                LocalDateTime createdAt = new java.sql.Date(faker.date().birthday(0, 5).getTime())
                        .toLocalDate().atTime(0, 0);
                product.setCreatedAt(createdAt);

                productRepository.save(product);
            }
        }
    }

    private void createImages() {
        if (imageRepository.count() == 0) {
            Faker faker = new Faker(Locale.of("fr"));
            List<Product> products = productRepository.findAll();

            for (Product product : products) {
                int nbImages = faker.number().numberBetween(1, 4);

                for (int i = 0; i < nbImages; i++) {
                    Image image = new Image();
                    image.setPath("https://picsum.photos/seed/" + product.getSlug() + "-" + i + "/400");
                    image.setExtension("jpg");
                    image.setDefault(i == 0);
                    image.setProduct(product);

                    imageRepository.save(image);
                }
            }
        }
    }

    private void createPurchases() {
        if (purchaseRepository.count() == 0) {
            Faker faker = new Faker(Locale.of("fr"));
            List<User> users = userRepository.findAll();
            List<Address> allAddresses = addressRepository.findAll();
            EnumPurchaseStatus[] statuses = EnumPurchaseStatus.values();

            for (int i = 0; i < 170; i++) {
                Purchase purchase = new Purchase();
                purchase.setNumber("CMD-2026-" + String.format("%06d", i + 1));
                purchase.setStatus(statuses[faker.number().numberBetween(0, statuses.length)]);

                User randomUser = users.get(faker.number().numberBetween(0, users.size()));
                purchase.setUser(randomUser);

                List<Address> userAddresses = allAddresses.stream()
                        .filter(a -> a.getUser().getId().equals(randomUser.getId()))
                        .toList();

                Address randomAddress;
                if (!userAddresses.isEmpty()) {
                    randomAddress = userAddresses.get(faker.number().numberBetween(0, userAddresses.size()));
                } else {
                    randomAddress = allAddresses.get(faker.number().numberBetween(0, allAddresses.size()));
                }
                purchase.setAddress(randomAddress);

                LocalDateTime createdAt = new java.sql.Date(faker.date().birthday(0, 5).getTime())
                        .toLocalDate().atTime(0, 0);
                purchase.setCreatedAt(createdAt);

                purchaseRepository.save(purchase);
            }
        }
    }

    private void createOrderProducts() {
        if (orderProductRepository.count() == 0) {
            Faker faker = new Faker(Locale.of("fr"));
            List<Purchase> purchases = purchaseRepository.findAll();
            List<Product> products = productRepository.findAll();

            for (Purchase purchase : purchases) {
                int nbLines = faker.number().numberBetween(1, 6);

                for (int i = 0; i < nbLines; i++) {
                    OrderProduct orderProduct = new OrderProduct();
                    orderProduct.setPurchase(purchase);

                    Product randomProduct = products.get(faker.number().numberBetween(0, products.size()));
                    orderProduct.setProduct(randomProduct);

                    orderProduct.setQuantity(faker.number().numberBetween(1, 4));
                    orderProduct.setPrice(randomProduct.getPrice());

                    orderProductRepository.save(orderProduct);
                }
            }
        }
    }

    private boolean hasProbability(int expected, int max) {
        Random random = new Random();
        return random.nextInt(max) < expected;
    }

}