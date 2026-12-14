package com.checkpointgames.distribution_service.repository;

import com.checkpointgames.distribution_service.model.Inventory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface InventoryRepository extends JpaRepository<Inventory, Long> {

    List<Inventory> findByProductId(Long productId);

    List<Inventory> findByCentreId(Long centreId);

    Optional<Inventory> findByProductIdAndCentreId(Long productId, Long centreId);

    @Query("select coalesce(sum(i.quantity), 0) from Inventory i where i.centre.id = :centreId")
    long sumQuantityByCentreId(@Param("centreId") Long centreId);

    void deleteByCentreId(Long centreId);
}