package com.bib.HomeRentalManagementSystem.system.persistence.dao.property;

import com.bib.HomeRentalManagementSystem.system.persistence.entity.Property;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PropertyRepository extends JpaRepository<Property,Long> {

}
