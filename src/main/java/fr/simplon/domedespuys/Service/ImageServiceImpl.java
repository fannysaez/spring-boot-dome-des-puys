package fr.simplon.domedespuys.Service;

import fr.simplon.domedespuys.dto.ImageDTO;
import fr.simplon.domedespuys.Entity.Image;
import fr.simplon.domedespuys.Entity.Product;
import fr.simplon.domedespuys.Repository.ImageRepository;
import fr.simplon.domedespuys.Repository.ProductRepository;
import fr.simplon.domedespuys.Service.Interfaces.IImageService;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

@Service
@AllArgsConstructor
public class ImageServiceImpl implements IImageService {

    private ImageRepository imageRepository;
    private ProductRepository productRepository;
    private FileStorageService fileStorageService;

    @Override
    public Image create(ImageDTO dto, Product product) {
        Image image = new Image();
        image.setPath(dto.url);
        image.setDefault(dto.isDefault);

        String extension = dto.url.substring(dto.url.lastIndexOf('.') + 1);
        image.setExtension(extension);

        image.setProduct(product);

        return imageRepository.save(image);
    }

    @Override
    public Image upload(Long productId, MultipartFile file, boolean isDefault) {
        Product product = productRepository.findById(productId).orElse(null);
        if (product == null) {
            return null;
        }

        String filename = fileStorageService.store(file);

        Image image = new Image();
        image.setPath("/uploads/" + filename);
        image.setExtension(filename.substring(filename.lastIndexOf('.') + 1));
        image.setDefault(isDefault);
        image.setProduct(product);

        return imageRepository.save(image);
    }

    @Override
    public boolean delete(String id) {
        try {
            imageRepository.deleteById(Long.parseLong(id));
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    @Override
    public Page<Image> getPage(Pageable pageable) {
        return imageRepository.findAll(pageable);
    }
}