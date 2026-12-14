package com.checkpointgames.distribution_service.service;

import com.checkpointgames.distribution_service.dto.InventoryRequest;
import com.checkpointgames.distribution_service.model.DistributionCentre;
import com.checkpointgames.distribution_service.model.Inventory;
import com.checkpointgames.distribution_service.repository.DistributionCentreRepository;
import com.checkpointgames.distribution_service.repository.InventoryRepository;
import jakarta.transaction.Transactional;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Optional;

@Service
public class InventoryService {

    private final InventoryRepository inventoryRepository;
    private final DistributionCentreRepository centreRepository;

    public InventoryService(InventoryRepository inventoryRepository,
                            DistributionCentreRepository centreRepository) {
        this.inventoryRepository = inventoryRepository;
        this.centreRepository = centreRepository;
    }

    public List<Inventory> findAll() {
        return inventoryRepository.findAll(Sort.by("id"));
    }

    public List<Inventory> findByProduct(Long productId) {
        return inventoryRepository.findByProductId(productId);
    }

    public Inventory findById(Long id) {
        return inventoryRepository.findById(id).orElseThrow(() ->
                new ResponseStatusException(HttpStatus.NOT_FOUND, "Inventory record " + id + " not found"));
    }

    @Transactional
    public Inventory create(InventoryRequest request) {
        DistributionCentre centre = findCentre(request.centreId());

        if (inventoryRepository.findByProductIdAndCentreId(request.productId(), centre.getId()).isPresent()) {
            throw new ResponseStatusException(HttpStatus.CONFLICT,
                    "Stock for product " + request.productId() + " already exists at this centre. Use PUT to update it");
        }
        checkCapacity(centre, request.quantity(), 0);

        Inventory inventory = new Inventory();
        inventory.setProductId(request.productId());
        inventory.setCentre(centre);
        inventory.setQuantity(request.quantity());
        return inventoryRepository.save(inventory);
    }

    @Transactional
    public Inventory update(Long id, InventoryRequest request) {
        Inventory existing = findById(id);
        DistributionCentre centre = findCentre(request.centreId());

        Optional<Inventory> duplicate =
                inventoryRepository.findByProductIdAndCentreId(request.productId(), centre.getId());
        if (duplicate.isPresent() && !duplicate.get().getId().equals(id)) {
            throw new ResponseStatusException(HttpStatus.CONFLICT,
                    "Stock for product " + request.productId() + " already exists at that centre");
        }

        // If it stays in the same centre, its current units must not be counted twice
        int alreadyCounted = existing.getCentre().getId().equals(centre.getId()) ? existing.getQuantity() : 0;
        checkCapacity(centre, request.quantity(), alreadyCounted);

        existing.setProductId(request.productId());
        existing.setCentre(centre);
        existing.setQuantity(request.quantity());
        return inventoryRepository.save(existing);
    }

    public void delete(Long id) {
        inventoryRepository.delete(findById(id));
    }

    private DistributionCentre findCentre(Long centreId) {
        return centreRepository.findById(centreId).orElseThrow(() ->
                new ResponseStatusException(HttpStatus.NOT_FOUND, "Distribution centre " + centreId + " not found"));
    }

    // Business rules: the centre must be active and cannot exceed its capacity
    private void checkCapacity(DistributionCentre centre, int newQuantity, int alreadyCounted) {
        if (!Boolean.TRUE.equals(centre.getActive())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT,
                    "Centre '" + centre.getName() + "' is inactive and cannot receive stock");
        }
        long used = inventoryRepository.sumQuantityByCentreId(centre.getId()) - alreadyCounted;
        if (used + newQuantity > centre.getCapacity()) {
            throw new ResponseStatusException(HttpStatus.CONFLICT,
                    "Not enough capacity at '" + centre.getName() + "': " + used + " of "
                            + centre.getCapacity() + " units already used");
        }
    }
}