package com.vrs.repository;

import com.vrs.model.SparePart;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface SparePartRepository extends JpaRepository<SparePart, Long> {
    List<SparePart> findByQuantityLessThan(int threshold);
    List<SparePart> findByBranchIdAndQuantityLessThan(Long branchId, int threshold);
}
