package com.vrs.service;

import com.vrs.model.SparePart;
import com.vrs.repository.SparePartRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.vrs.exception.SparePartNotFoundException;

import java.util.List;
@Service
public class SparePartService {
    private static final Logger logger = LoggerFactory.getLogger(SparePartService.class);

    @Autowired
    private SparePartRepository sparePartRepository;

    public String addOrUpdateSparePart(SparePart part) {
        logger.info("Saving spare part: {}", part.getName());

        if (part ==null){
            throw new ArrayStoreException("Spare part details are incomplete or missing.");
        }
        sparePartRepository.save(part);
        return "Spare part saved successfully";
    }
    public List<SparePart> getLowStockParts() {
        logger.warn("Low stock parts");
        logger.warn("Low stock parts found");

        return sparePartRepository.findByQuantityLessThan(10); // Example threshold
    }
    public SparePart addSparePart(SparePart part) {
        if (part == null) {
            throw new IllegalArgumentException("Spare part details are incomplete or missing.");
        }
        return sparePartRepository.save(part);
    }

    public List<SparePart> getAllSpareParts() {
        return sparePartRepository.findAll();
    }

    public SparePart getSparePartById(Long id) {
        return sparePartRepository.findById(id)
                .orElseThrow(() -> new SparePartNotFoundException("Spare part not found with ID: " + id));
    }

    public SparePart updateSparePart(Long id, SparePart updatedSparePart) {
        SparePart existingPart = getSparePartById(id);
        existingPart.setName(updatedSparePart.getName());
        existingPart.setQuantity(updatedSparePart.getQuantity());
        existingPart.setMinimumThreshold(updatedSparePart.getMinimumThreshold());
        existingPart.setBranch(updatedSparePart.getBranch());
        return sparePartRepository.save(existingPart);
    }

    public void deleteSparePart(Long id) {
        SparePart part = getSparePartById(id);
        sparePartRepository.delete(part);
    }
}
