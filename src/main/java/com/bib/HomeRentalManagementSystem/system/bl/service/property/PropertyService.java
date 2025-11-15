package com.bib.HomeRentalManagementSystem.system.bl.service.property;

import com.bib.HomeRentalManagementSystem.system.persistence.dao.property.PropertyRepository;
import com.bib.HomeRentalManagementSystem.system.persistence.dao.image.ImageRepository;
import com.bib.HomeRentalManagementSystem.system.persistence.entity.Property;
import com.bib.HomeRentalManagementSystem.system.persistence.entity.Image;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.*;
import java.util.List;

@Service
public class PropertyService {

    private final PropertyRepository propertyRepository;
    private final ImageRepository imageRepository;

    public PropertyService(PropertyRepository propertyRepository,
                           ImageRepository imageRepository) {
        this.propertyRepository = propertyRepository;
        this.imageRepository = imageRepository;
    }

    public void saveProperty(Property property, List<MultipartFile> imageFiles) throws IOException {

        // Save property first
        Property savedProperty = propertyRepository.save(property);

        // Save images
        if (imageFiles != null) {
            String uploadDir = System.getProperty("user.dir") + "/uploads/property/";
            Files.createDirectories(Paths.get(uploadDir));

            for (MultipartFile imageFile : imageFiles) {
                if (!imageFile.isEmpty()) {
                    String fileName = System.currentTimeMillis() + "_" + imageFile.getOriginalFilename();
                    Path filePath = Paths.get(uploadDir + fileName);
                    Files.copy(imageFile.getInputStream(), filePath, StandardCopyOption.REPLACE_EXISTING);

                    Image image = new Image();
                    image.setProperty(savedProperty);
                    image.setImageName(fileName);
                    image.setDeletedFlag(false);

                    imageRepository.save(image);
                }
            }
        }
    }

    public Property getPropertyById(Long id) {
        return propertyRepository.findById(id).orElse(new Property());
    }

    public List<Property> getAllProperties() {
        return propertyRepository.findAll();
    }

    public void deleteProperty(Long id) {
        propertyRepository.deleteById(id);
    }
}
