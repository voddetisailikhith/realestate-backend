package entity;

import jakarta.persistence.*;

@Entity
@Table(name = "property")
public class Property {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Basic Info
    private String title;
    private String type;          // Plot / Apartment / Villa / House / Commercial
    private String listingType;   // Sale / Rent / Lease
    private double price;
    private double pricePerSqft;

    // Area
    // areaSize → used by RealEstatePortal.jsx / PropertySlides.jsx
    // area     → used by AddProperty.jsx / PropertyList.jsx
    // Both are kept in sync automatically via their setters
    private double areaSize;
    private double area;
    private String areaUnit;      // Sqft / Sqyd

    // Location
    private String location;
    private String address;
    private String city;
    private String state;
    private String pincode;

    // Extra
    private int bedrooms;
    private String status;        // Available / Sold

    @Column(length = 1000)
    private String description;

    private String ownerName;
    private String ownerPhone;
    private String ownerEmail;
    private String brochureUrl;

    public Property() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getType() { return type; }
    public void setType(String type) { this.type = type; }

    public String getListingType() { return listingType; }
    public void setListingType(String listingType) { this.listingType = listingType; }

    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }

    public double getPricePerSqft() { return pricePerSqft; }
    public void setPricePerSqft(double pricePerSqft) { this.pricePerSqft = pricePerSqft; }

    public double getAreaSize() { return areaSize; }
    public void setAreaSize(double areaSize) {
        this.areaSize = areaSize;
        this.area = areaSize;   // keep in sync
    }

    public double getArea() { return area; }
    public void setArea(double area) {
        this.area = area;
        this.areaSize = area;   // keep in sync
    }

    public String getAreaUnit() { return areaUnit; }
    public void setAreaUnit(String areaUnit) { this.areaUnit = areaUnit; }

    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }

    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }

    public String getCity() { return city; }
    public void setCity(String city) { this.city = city; }

    public String getState() { return state; }
    public void setState(String state) { this.state = state; }

    public String getPincode() { return pincode; }
    public void setPincode(String pincode) { this.pincode = pincode; }

    public int getBedrooms() { return bedrooms; }
    public void setBedrooms(int bedrooms) { this.bedrooms = bedrooms; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getOwnerName() { return ownerName; }
    public void setOwnerName(String ownerName) { this.ownerName = ownerName; }

    public String getOwnerPhone() { return ownerPhone; }
    public void setOwnerPhone(String ownerPhone) { this.ownerPhone = ownerPhone; }

    public String getOwnerEmail() { return ownerEmail; }
    public void setOwnerEmail(String ownerEmail) { this.ownerEmail = ownerEmail; }

    public String getBrochureUrl() { return brochureUrl; }
    public void setBrochureUrl(String brochureUrl) { this.brochureUrl = brochureUrl; }
}