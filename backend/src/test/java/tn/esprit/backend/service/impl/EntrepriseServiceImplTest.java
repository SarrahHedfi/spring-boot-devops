package tn.esprit.backend.service.impl;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.backend.entity.Entreprise;
import tn.esprit.backend.repository.EntrepriseRepository;

@ExtendWith(MockitoExtension.class)
class EntrepriseServiceImplTest {
    @Mock EntrepriseRepository repo;
    @InjectMocks EntrepriseServiceImpl service;

    @Test void add() {
        Entreprise e = new Entreprise();
        when(repo.save(e)).thenReturn(e);
        assertSame(e, service.addEntreprise(e));
    }
    @Test void update() {
        Entreprise e = new Entreprise();
        when(repo.save(e)).thenReturn(e);
        assertSame(e, service.updateEntreprise(e));
    }
    @Test void delete() {
        service.deleteEntreprise(1L);
        verify(repo).deleteById(1L);
    }
    @Test void getByIdFound() {
        Entreprise e = new Entreprise();
        when(repo.findById(1L)).thenReturn(Optional.of(e));
        assertSame(e, service.getEntrepriseById(1L));
    }
    @Test void getByIdNotFound() {
        when(repo.findById(2L)).thenReturn(Optional.empty());
        assertNull(service.getEntrepriseById(2L));
    }
    @Test void getAll() {
        when(repo.findAll()).thenReturn(List.of(new Entreprise()));
        assertEquals(1, service.getAllEntreprises().size());
    }
}
