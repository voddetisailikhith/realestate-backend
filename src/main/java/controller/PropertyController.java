package controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.realestate.portal.entity.Property;

import service.PropertyService;

@RestController
@RequestMapping("/properties")
@CrossOrigin(origins = "http://localhost:5173")
public class PropertyController {

    @Autowired
    private PropertyService service;

    @GetMapping
    public List<Property> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Property> getById(@PathVariable Long id) {
        Optional<Property> property = service.getById(id);
        return property.map(ResponseEntity::ok)
                       .orElse(ResponseEntity.notFound().build());
    }

    // AddProperty.jsx sends: { title, location, price, type, bedrooms, area, status, description }
    // RealEstatePortal.jsx sends full entity with areaSize, pricePerSqft, etc.
    // Entity setters keep area <-> areaSize in sync automatically
    @PostMapping
    public Property add(@RequestBody Property property) {
        return service.save(property);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Property> update(@PathVariable Long id, @RequestBody Property updated) {
        Optional<Property> existing = service.getById(id);
        if (existing.isEmpty()) return ResponseEntity.notFound().build();
        updated.setId(id);
        return ResponseEntity.ok(service.save(updated));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/city/{city}")
    public List<Property> getByCity(@PathVariable String city) {
        return service.getByCity(city);
    }

    @GetMapping("/type/{type}")
    public List<Property> getByType(@PathVariable String type) {
        return service.getByType(type);
    }

    @GetMapping("/listing/{listingType}")
    public List<Property> getByListingType(@PathVariable String listingType) {
        return service.getByListingType(listingType);
    }
}