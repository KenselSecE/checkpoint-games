package com.checkpointgames.distribution_service.repository;

import com.checkpointgames.distribution_service.model.DistributionCentre;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

public interface DistributionCentreRepository
        extends JpaRepository<DistributionCentre, Long>, JpaSpecificationExecutor<DistributionCentre> {

    boolean existsByNameIgnoreCase(String name);
}