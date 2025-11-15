package com.bib.HomeRentalManagementSystem.system.persistence.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "properties")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class Property {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long ownerId;
    private String title;
    private Double price;
    private String address;
    private String description;
    private String status;
    private String image;
    private String location;

    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private String createdUser;
    private String updatedUser;

    private Boolean deletedFlag = false;

    @OneToMany(mappedBy = "property", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Image> images;

    // Custom methods for timestamps
    public void setCreatedAtNow() {
        this.createdAt = LocalDateTime.now();
    }

    public void setUpdatedAtNow() {
        this.updatedAt = LocalDateTime.now();
    }
}
