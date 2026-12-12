package tn.esprit.backend.controller;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import java.util.List;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.backend.entity.Entreprise;
import tn.esprit.backend.service.IEntrepriseService;

@ExtendWith(MockitoExtension.class)
class EntrepriseControllerTest {
    @Mock IEntrepriseService service;
    @InjectMocks EntrepriseController controller;

    @Test void add() {
        Entreprise e = new Entreprise();
        when(service.addEntreprise(e)).thenReturn(e);
        assertSame(e, controller.addEntreprise(e));
    }
    @Test void update() {
        Entreprise e = new Entreprise();
        when(service.updateEntreprise(e)).thenReturn(e);
        assertSame(e, controller.updateEntreprise(e));
    }
    @Test void delete() {
        controller.deleteEntreprise(1L);
        verify(service).deleteEntreprise(1L);
    }
    @Test void getById() {
        Entreprise e = new Entreprise();
        when(service.getEntrepriseById(1L)).thenReturn(e);
        assertSame(e, controller.getEntrepriseById(1L));
    }
    @Test void getAll() {
        when(service.getAllEntreprises()).thenReturn(List.of(new Entreprise()));
        assertEquals(1, controller.getAllEntreprises().size());
    }
}
