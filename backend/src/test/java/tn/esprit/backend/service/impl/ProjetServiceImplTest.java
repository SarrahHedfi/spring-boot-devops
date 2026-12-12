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
import tn.esprit.backend.repository.ProjetRepository;

@ExtendWith(MockitoExtension.class)
class ProjetServiceImplTest {
    @Mock ProjetRepository repo;
    @InjectMocks ProjetServiceImpl service;

    @Test void add() {
        Projet p = new Projet();
        when(repo.save(p)).thenReturn(p);
        assertSame(p, service.addProjet(p));
    }
    @Test void update() {
        Projet p = new Projet();
        when(repo.save(p)).thenReturn(p);
        assertSame(p, service.updateProjet(p));
    }
    @Test void delete() {
        service.deleteProjet(1L);
        verify(repo).deleteById(1L);
    }
    @Test void getByIdFound() {
        Projet p = new Projet();
        when(repo.findById(1L)).thenReturn(Optional.of(p));
        assertSame(p, service.getProjetById(1L));
    }
    @Test void getByIdNotFound() {
        when(repo.findById(2L)).thenReturn(Optional.empty());
        assertNull(service.getProjetById(2L));
    }
    @Test void getAll() {
        when(repo.findAll()).thenReturn(List.of(new Projet()));
        assertEquals(1, service.getAllProjets().size());
    }
}
