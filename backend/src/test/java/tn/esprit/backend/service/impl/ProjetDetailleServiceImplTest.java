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
import tn.esprit.backend.entity.Projet;
import tn.esprit.backend.entity.ProjetDetaille;
import tn.esprit.backend.repository.ProjetDetailleRepository;
import tn.esprit.backend.repository.ProjetRepository;

@ExtendWith(MockitoExtension.class)
class ProjetDetailleServiceImplTest {
    @Mock ProjetDetailleRepository projetDetailleRepository;
    @Mock ProjetRepository projetRepository;
    @InjectMocks ProjetDetailleServiceImpl service;

    @Test void add() {
        ProjetDetaille d = new ProjetDetaille();
        when(projetDetailleRepository.save(d)).thenReturn(d);
        assertSame(d, service.addProjetDetaille(d));
    }
    @Test void update() {
        ProjetDetaille d = new ProjetDetaille();
        when(projetDetailleRepository.save(d)).thenReturn(d);
        assertSame(d, service.updateProjetDetaille(d));
    }
    @Test void delete() {
        service.deleteProjetDetaille(1L);
        verify(projetDetailleRepository).deleteById(1L);
    }
    @Test void getByIdFound() {
        ProjetDetaille d = new ProjetDetaille();
        when(projetDetailleRepository.findById(1L)).thenReturn(Optional.of(d));
        assertSame(d, service.getProjetDetailleById(1L));
    }
    @Test void getByIdNotFound() {
        when(projetDetailleRepository.findById(2L)).thenReturn(Optional.empty());
        assertNull(service.getProjetDetailleById(2L));
    }
    @Test void getAll() {
        when(projetDetailleRepository.findAll()).thenReturn(List.of(new ProjetDetaille()));
        assertEquals(1, service.getAllProjetsDetailles().size());
    }
    @Test void getByProjet() {
        when(projetDetailleRepository.findByProjetId(4L)).thenReturn(List.of(new ProjetDetaille()));
        assertEquals(1, service.getProjetDetaillesByProjet(4L).size());
    }
    @Test void assignToProjet() {
        ProjetDetaille d = new ProjetDetaille();
        Projet p = new Projet();
        when(projetDetailleRepository.findById(1L)).thenReturn(Optional.of(d));
        when(projetRepository.findById(2L)).thenReturn(Optional.of(p));
        when(projetDetailleRepository.save(d)).thenReturn(d);
        assertSame(p, service.assignProjetDetailleToProjet(1L, 2L).getProjet());
    }
}
