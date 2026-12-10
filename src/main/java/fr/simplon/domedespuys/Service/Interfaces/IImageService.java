package fr.simplon.domedespuys.Service.Interfaces;

import fr.simplon.domedespuys.Entity.Image;
import fr.simplon.domedespuys.Entity.Product;
import fr.simplon.domedespuys.Service.Interfaces.dao.IDelete;
import fr.simplon.domedespuys.Service.Interfaces.dao.IPageCollection;
import fr.simplon.domedespuys.dto.ImageDTO;
import org.springframework.web.multipart.MultipartFile;

public interface IImageService extends IDelete, IPageCollection<Image> {
    Image create(ImageDTO dto, Product product);
    Image upload(Long productId, MultipartFile file, boolean isDefault);
}