package fr.simplon.domedespuys.Controller;

import com.fasterxml.jackson.annotation.JsonView;
import fr.simplon.domedespuys.Entity.Image;
import fr.simplon.domedespuys.Repository.ImageRepository;
import fr.simplon.domedespuys.Service.Interfaces.IImageService;
import fr.simplon.domedespuys.Views.ImageView;
import fr.simplon.domedespuys.dto.PageResponse;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.Optional;

@RestController
@RequestMapping("/api/images")
public class ImageController {

    private ImageRepository imageRepository;
    private IImageService imageService;

    public ImageController(ImageRepository imageRepository, IImageService imageService) {
        this.imageRepository = imageRepository;
        this.imageService = imageService;
    }

    @GetMapping
    @JsonView(ImageView.ImageListView.class)
    public PageResponse<Image> getAllImages(
            @PageableDefault(size = 20, sort = "id") Pageable pageable) {
        return PageResponse.of(imageService.getPage(pageable));
    }

    @GetMapping("/{id}")
    @JsonView(ImageView.ImageDetailView.class)
    public Optional<Image> getImageById(@PathVariable Long id) {
        return imageRepository.findById(id);
    }

    @PostMapping(path = "/{productId}/upload", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    @JsonView(ImageView.ImageDetailView.class)
    public Image uploadImage(
            @PathVariable Long productId,
            @RequestParam("file") MultipartFile file,
            @RequestParam(value = "isDefault", defaultValue = "false") boolean isDefault) {
        return imageService.upload(productId, file, isDefault);
    }

    @DeleteMapping("/{id}")
    public boolean deleteImage(@PathVariable String id) {
        return imageService.delete(id);
    }
}