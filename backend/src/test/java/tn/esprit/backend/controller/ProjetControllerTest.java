package tn.esprit.backend.controller;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import java.util.List;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.backend.entity.Projet;
import tn.esprit.backend.service.IProjetService;

@ExtendWith(MockitoExtension.class)
class ProjetControllerTest {
    @Mock IProjetService service;
    @InjectMocks ProjetController controller;

    @Test void add() {
        Projet p = new Projet();
        when(service.addProjet(p)).thenReturn(p);
        assertSame(p, controller.addProjet(p));
    }
    @Test void update() {
        Projet p = new Projet();
        when(service.updateProjet(p)).thenReturn(p);
        assertSame(p, controller.updateProjet(p));
    }
    @Test void delete() {
        controller.deleteProjet(1L);
        verify(service).deleteProjet(1L);
    }
    @Test void getById() {
        Projet p = new Projet();
        when(service.getProjetById(1L)).thenReturn(p);
        assertSame(p, controller.getProjetById(1L));
    }
    @Test void getAll() {
        when(service.getAllProjets()).thenReturn(List.of(new Projet()));
        assertEquals(1, controller.getAllProjets().size());
    }
}
