package fr.simplon.domedespuys.Service;

import fr.simplon.domedespuys.dto.AddressDTO;
import fr.simplon.domedespuys.Entity.Address;
import fr.simplon.domedespuys.Entity.User;
import fr.simplon.domedespuys.Repository.AddressRepository;
import fr.simplon.domedespuys.Service.Interfaces.IAddressService;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@AllArgsConstructor
public class AddressServiceImpl implements IAddressService {

    private AddressRepository addressRepository;

    @Override
    public Address create(AddressDTO dto) {
        Address address = null;
        if (SecurityContextHolder.getContext().getAuthentication().getPrincipal() instanceof User user) {
            address = new Address();
            address.setLine(dto.line);
            address.setExtraLine(dto.extraLine);
            address.setZipCode(dto.zipCode);
            address.setCity(dto.city);
            address.setCountry(dto.country);
            address.setPhone(dto.phone);
            address.setFirstname(dto.firstname);
            address.setLastname(dto.lastname);
            address.setCreatedAt(LocalDateTime.now());
            address.setUser(user);

            address = addressRepository.save(address);
        }
        return address;
    }

    @Override
    public Address getById(String id) {
        return addressRepository.findById(Long.parseLong(id)).orElse(null);
    }

    @Override
    public Address update(String id, AddressDTO dto) {
        Address address = getById(id);
        if (address != null) {
            address.setLine(dto.line);
            address.setExtraLine(dto.extraLine);
            address.setZipCode(dto.zipCode);
            address.setCity(dto.city);
            address.setCountry(dto.country);
            address.setPhone(dto.phone);
            address.setFirstname(dto.firstname);
            address.setLastname(dto.lastname);
            addressRepository.save(address);
        }
        return address;
    }

    @Override
    public boolean delete(String id) {
        try {
            addressRepository.deleteById(Long.parseLong(id));
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    @Override
    public Page<Address> getPage(Pageable pageable) {
        if (SecurityContextHolder.getContext().getAuthentication().getPrincipal() instanceof User user) {
            return addressRepository.findByUser(user, pageable);
        }
        return Page.empty(pageable);
    }
}