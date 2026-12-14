package com.checkpointgames.distribution_service.controller;

import com.checkpointgames.distribution_service.model.DistributionCentre;
import com.checkpointgames.distribution_service.service.DistributionCentreService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/centres")
public class DistributionCentreController {

    private final DistributionCentreService service;

    public DistributionCentreController(DistributionCentreService service) {
        this.service = service;
    }

    @GetMapping
    public List<DistributionCentre> getAll() {
        return service.findAll();
    }

    @GetMapping("/search")
    public List<DistributionCentre> search(@RequestParam(required = false) String city,
                                           @RequestParam(required = false) String province,
                                           @RequestParam(required = false) Boolean active,
                                           @RequestParam(required = false) Integer minCapacity) {
        return service.search(city, province, active, minCapacity);
    }

    @GetMapping("/{id}")
    public DistributionCentre getById(@PathVariable Long id) {
        return service.findById(id);
    }

    @PostMapping
    public ResponseEntity<DistributionCentre> create(@Valid @RequestBody DistributionCentre centre) {
        DistributionCentre saved = service.create(centre);
        URI location = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}").buildAndExpand(saved.getId()).toUri();
        return ResponseEntity.created(location).body(saved);
    }

    @PutMapping("/{id}")
    public DistributionCentre update(@PathVariable Long id, @Valid @RequestBody DistributionCentre centre) {
        return service.update(id, centre);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}