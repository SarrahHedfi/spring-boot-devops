package tn.esprit.backend.controller;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import java.util.List;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.backend.entity.ProjetDetaille;
import tn.esprit.backend.service.IProjetDetailleService;

@ExtendWith(MockitoExtension.class)
class ProjetDetailleControllerTest {
    @Mock IProjetDetailleService service;
    @InjectMocks ProjetDetailleController controller;

    @Test void add() {
        ProjetDetaille d = new ProjetDetaille();
        when(service.addProjetDetaille(d)).thenReturn(d);
        assertSame(d, controller.addProjetDetaille(d));
    }
    @Test void update() {
        ProjetDetaille d = new ProjetDetaille();
        when(service.updateProjetDetaille(d)).thenReturn(d);
        assertSame(d, controller.updateProjetDetaille(d));
    }
    @Test void delete() {
        controller.deleteProjetDetaille(1L);
        verify(service).deleteProjetDetaille(1L);
    }
    @Test void getById() {
        ProjetDetaille d = new ProjetDetaille();
        when(service.getProjetDetailleById(1L)).thenReturn(d);
        assertSame(d, controller.getProjetDetailleById(1L));
    }
    @Test void getAll() {
        when(service.getAllProjetsDetailles()).thenReturn(List.of(new ProjetDetaille()));
        assertEquals(1, controller.getAllProjetsDetailles().size());
    }
    @Test void byProjet() {
        when(service.getProjetDetaillesByProjet(4L)).thenReturn(List.of(new ProjetDetaille()));
        assertEquals(1, controller.getProjetDetaillesByProjet(4L).size());
    }
    @Test void assign() {
        ProjetDetaille d = new ProjetDetaille();
        when(service.assignProjetDetailleToProjet(1L, 2L)).thenReturn(d);
        assertSame(d, controller.assignProjetDetailleToProjet(1L, 2L));
    }
}
