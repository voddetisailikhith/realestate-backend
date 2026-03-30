package service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.realestate.portal.entity.Property;

import repository.PropertyRepository;

@Service
public class PropertyService {

    @Autowired
    private PropertyRepository repository;

    public Property save(Property property) {
        return repository.save(property);
    }

    public List<Property> getAll() {
        return repository.findAll();
    }

    public Optional<Property> getById(Long id) {
        return repository.findById(id);
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }

    public List<Property> getByCity(String city) {
        return repository.findByCity(city);
    }

    public List<Property> getByType(String type) {
        return repository.findByType(type);
    }

    public List<Property> getByListingType(String listingType) {
        return repository.findByListingType(listingType);
    }
}