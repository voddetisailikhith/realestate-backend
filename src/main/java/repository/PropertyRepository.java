package repository;

import com.realestate.portal.entity.Property;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PropertyRepository extends JpaRepository<Property, Long> {
    List<Property> findByCity(String city);
    List<Property> findByType(String type);
    List<Property> findByListingType(String listingType);
    List<Property> findByStatus(String status);
}