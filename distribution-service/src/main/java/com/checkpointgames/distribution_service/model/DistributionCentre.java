package com.checkpointgames.distribution_service.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;

@Entity
@Table(name = "distribution_centres")
public class DistributionCentre {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Name is required")
    @Size(min = 3, max = 50, message = "Name must be between 3 and 50 characters")
    @Column(nullable = false, unique = true, length = 50)
    private String name;

    @NotBlank(message = "City is required")
    @Size(max = 60, message = "City is too long")
    @Column(nullable = false, length = 60)
    private String city;

    @NotBlank(message = "Province is required")
    @Size(max = 60, message = "Province is too long")
    @Column(nullable = false, length = 60)
    private String province;

    @NotBlank(message = "Address is required")
    @Size(max = 150, message = "Address is too long")
    @Column(nullable = false, length = 150)
    private String address;

    @NotNull(message = "Capacity is required")
    @Min(value = 100, message = "Capacity must be at least 100")
    @Column(nullable = false)
    private Integer capacity;

    @NotNull(message = "Active flag is required")
    @Column(nullable = false)
    private Boolean active = true;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getCity() { return city; }
    public void setCity(String city) { this.city = city; }

    public String getProvince() { return province; }
    public void setProvince(String province) { this.province = province; }

    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }

    public Integer getCapacity() { return capacity; }
    public void setCapacity(Integer capacity) { this.capacity = capacity; }

    public Boolean getActive() { return active; }
    public void setActive(Boolean active) { this.active = active; }
}