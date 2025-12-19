package com.ambulance.rapidambulanceservice.service;

import com.ambulance.rapidambulanceservice.entity.Ambulance;
import com.ambulance.rapidambulanceservice.repository.AmbulanceRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class AmbulanceServiceTest {

    @Mock
    private AmbulanceRepository ambulanceRepository;

    @InjectMocks
    private AmbulanceService ambulanceService;

    @Test
    void testGetAllAmbulances() {
        // Arrange
        Ambulance ambulance1 = new Ambulance(1L, "ABC123", "ALS", null, 12.34, 56.78, Ambulance.Status.AVAILABLE);
        Ambulance ambulance2 = new Ambulance(2L, "DEF456", "BLS", null, 98.76, 54.32, Ambulance.Status.BUSY);
        List<Ambulance> ambulances = Arrays.asList(ambulance1, ambulance2);
        when(ambulanceRepository.findAll()).thenReturn(ambulances);

        // Act
        List<Ambulance> result = ambulanceService.getAllAmbulances();

        // Assert
        assertEquals(2, result.size());
        verify(ambulanceRepository, times(1)).findAll();
    }

    @Test
    void testGetAmbulanceById() {
        // Arrange
        Ambulance ambulance = new Ambulance();
        ambulance.setId(1L);
        ambulance.setVehicleNumber("ABC123");
        ambulance.setType("ALS");
        ambulance.setLatitude(12.34);
        ambulance.setLongitude(56.78);
        ambulance.setStatus(Ambulance.Status.AVAILABLE);

        when(ambulanceRepository.findById(1L)).thenReturn(Optional.of(ambulance));

        // Act
        Optional<Ambulance> result = ambulanceService.getAmbulanceById(1L);

        // Assert
        assertTrue(result.isPresent());
        assertEquals(1L, result.get().getId());
        verify(ambulanceRepository, times(1)).findById(1L);
    }

    @Test
    void testSaveAmbulance() {
        // Arrange
        Ambulance ambulance = new Ambulance();
        ambulance.setId(1L);
        ambulance.setVehicleNumber("ABC123");
        ambulance.setType("ALS");
        ambulance.setLatitude(12.34);
        ambulance.setLongitude(56.78);
        ambulance.setStatus(Ambulance.Status.AVAILABLE);

        when(ambulanceRepository.save(ambulance)).thenReturn(ambulance);

        // Act
        Ambulance result = ambulanceService.saveAmbulance(ambulance);

        // Assert
        assertEquals(1L, result.getId());
        verify(ambulanceRepository, times(1)).save(ambulance);
    }

    @Test
    void testDeleteAmbulance() {
        // Act
        ambulanceService.deleteAmbulance(1L);

        // Assert
        verify(ambulanceRepository, times(1)).deleteById(1L);
    }

    @Test
    void testGetAvailableAmbulances() {
        // Arrange
        Ambulance ambulance = new Ambulance(1L, "ABC123", "ALS", null, 12.34, 56.78, Ambulance.Status.AVAILABLE);
        List<Ambulance> availableAmbulances = Arrays.asList(ambulance);
        when(ambulanceRepository.findByStatus(Ambulance.Status.AVAILABLE)).thenReturn(availableAmbulances);

        // Act
        List<Ambulance> result = ambulanceService.getAvailableAmbulances();

        // Assert
        assertEquals(1, result.size());
        assertEquals(Ambulance.Status.AVAILABLE, result.get(0).getStatus());
        verify(ambulanceRepository, times(1)).findByStatus(Ambulance.Status.AVAILABLE);
    }
}
