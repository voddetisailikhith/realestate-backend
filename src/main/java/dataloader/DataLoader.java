package dataloader;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.realestate.portal.entity.Property;

import repository.PropertyRepository;

@Configuration
public class DataLoader {

    @Bean
    CommandLineRunner loadData(PropertyRepository repo) {
        return args -> {
            if (repo.count() > 0) return; // prevents duplicates on restart

            Property p1 = new Property();
            p1.setTitle("Luxury 3BHK Apartment in Banjara Hills");
            p1.setType("Apartment");
            p1.setListingType("Sale");
            p1.setPrice(9500000);
            p1.setPricePerSqft(6500);
            p1.setAreaSize(1460);
            p1.setArea(1460);
            p1.setAreaUnit("Sqft");
            p1.setBedrooms(3);
            p1.setLocation("Banjara Hills");
            p1.setAddress("Road No. 12, Banjara Hills");
            p1.setCity("Hyderabad");
            p1.setState("Telangana");
            p1.setPincode("500034");
            p1.setStatus("Available");
            p1.setDescription("A beautifully designed 3BHK apartment with premium fittings, modular kitchen, and stunning city views. Located in the heart of Banjara Hills with easy access to schools, hospitals, and malls.");
            p1.setOwnerName("Rajesh Kumar");
            p1.setOwnerPhone("+91 98765 43210");
            p1.setOwnerEmail("rajesh.kumar@email.com");
            p1.setBrochureUrl("/brochures/property1.pdf");
            repo.save(p1);

            Property p2 = new Property();
            p2.setTitle("Spacious Villa with Pool in Jubilee Hills");
            p2.setType("Villa");
            p2.setListingType("Rent");
            p2.setPrice(85000);
            p2.setPricePerSqft(2800);
            p2.setAreaSize(3200);
            p2.setArea(3200);
            p2.setAreaUnit("Sqft");
            p2.setBedrooms(4);
            p2.setLocation("Jubilee Hills");
            p2.setAddress("Plot 45, Road No. 36, Jubilee Hills");
            p2.setCity("Hyderabad");
            p2.setState("Telangana");
            p2.setPincode("500033");
            p2.setStatus("Available");
            p2.setDescription("An exquisite 4BHK villa with a private swimming pool, landscaped garden, home theatre, and smart home automation. Perfect for families seeking a premium lifestyle experience.");
            p2.setOwnerName("Priya Sharma");
            p2.setOwnerPhone("+91 91234 56789");
            p2.setOwnerEmail("priya.sharma@email.com");
            p2.setBrochureUrl("/brochures/property2.pdf");
            repo.save(p2);

            Property p3 = new Property();
            p3.setTitle("Prime Commercial Space in HITEC City");
            p3.setType("Commercial");
            p3.setListingType("Lease");
            p3.setPrice(150000);
            p3.setPricePerSqft(120);
            p3.setAreaSize(1250);
            p3.setArea(1250);
            p3.setAreaUnit("Sqft");
            p3.setBedrooms(0);
            p3.setLocation("HITEC City");
            p3.setAddress("Cyber Towers, HITEC City, Madhapur");
            p3.setCity("Hyderabad");
            p3.setState("Telangana");
            p3.setPincode("500081");
            p3.setStatus("Available");
            p3.setDescription("Premium commercial office space in the IT hub of Hyderabad. Fully furnished with high-speed internet, 24/7 power backup, centralized AC, and dedicated parking. Ideal for IT, startups, and consulting firms.");
            p3.setOwnerName("Anil Mehta");
            p3.setOwnerPhone("+91 99887 76655");
            p3.setOwnerEmail("anil.mehta@email.com");
            p3.setBrochureUrl("/brochures/property3.pdf");
            repo.save(p3);
        };
    }
}