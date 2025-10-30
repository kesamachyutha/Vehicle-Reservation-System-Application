package com.vrs.service;

import com.vrs.exception.SparePartNotFoundException;
import com.vrs.model.Branch;
import com.vrs.model.SparePart;
import com.vrs.repository.SparePartRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.*;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class SparePartServiceTest {

    @Mock
    private SparePartRepository sparePartRepository;

    @InjectMocks
    private SparePartService sparePartService;

    private SparePart sparePart;

    @BeforeEach
    void setUp() {
        Branch branch = new Branch();
        branch.setId(1L);
        branch.setName("Main Branch");
        branch.setLocation("City Center");

        sparePart = new SparePart();
        sparePart.setId(1L);
        sparePart.setName("Brake Pad");
        sparePart.setQuantity(50);
        sparePart.setMinimumThreshold(10);
        sparePart.setBranch(branch);
    }

    @Test
    void testAddSparePart() {
        when(sparePartRepository.save(any(SparePart.class))).thenReturn(sparePart);

        SparePart created = sparePartService.addSparePart(sparePart);

        assertNotNull(created);
        assertEquals("Brake Pad", created.getName());
        verify(sparePartRepository).save(sparePart);
    }

    @Test
    void testGetAllSpareParts() {
        when(sparePartRepository.findAll()).thenReturn(List.of(sparePart));

        List<SparePart> parts = sparePartService.getAllSpareParts();

        assertEquals(1, parts.size());
        assertEquals("Brake Pad", parts.get(0).getName());
        verify(sparePartRepository).findAll();
    }

    @Test
    void testGetSparePartById_Found() {
        when(sparePartRepository.findById(1L)).thenReturn(Optional.of(sparePart));

        SparePart found = sparePartService.getSparePartById(1L);

        assertEquals("Brake Pad", found.getName());
        verify(sparePartRepository).findById(1L);
    }

    @Test
    void testGetSparePartById_NotFound() {
        when(sparePartRepository.findById(1L)).thenReturn(Optional.empty());

        assertThrows(SparePartNotFoundException.class, () -> sparePartService.getSparePartById(1L));
        verify(sparePartRepository).findById(1L);
    }

    @Test
    void testUpdateSparePart() {
        SparePart updated = new SparePart();
        updated.setName("Oil Filter");
        updated.setQuantity(30);
        updated.setMinimumThreshold(5);
        updated.setBranch(sparePart.getBranch());

        when(sparePartRepository.findById(1L)).thenReturn(Optional.of(sparePart));
        when(sparePartRepository.save(any(SparePart.class))).thenReturn(sparePart);

        SparePart result = sparePartService.updateSparePart(1L, updated);

        assertEquals("Oil Filter", result.getName());
        assertEquals(30, result.getQuantity());
        assertEquals(5, result.getMinimumThreshold());
        verify(sparePartRepository).save(sparePart);
    }

    @Test
    void testDeleteSparePart() {
        when(sparePartRepository.findById(1L)).thenReturn(Optional.of(sparePart));
        doNothing().when(sparePartRepository).delete(sparePart);

        sparePartService.deleteSparePart(1L);

        verify(sparePartRepository).delete(sparePart);
    }
}