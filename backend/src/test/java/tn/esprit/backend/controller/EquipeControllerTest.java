package tn.esprit.backend.controller;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import java.util.List;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.backend.entity.Equipe;
import tn.esprit.backend.service.IEquipeService;

@ExtendWith(MockitoExtension.class)
class EquipeControllerTest {
    @Mock IEquipeService service;
    @InjectMocks EquipeController controller;

    @Test void add() {
        Equipe e = new Equipe();
        when(service.addEquipe(e)).thenReturn(e);
        assertSame(e, controller.addEquipe(e));
    }
    @Test void update() {
        Equipe e = new Equipe();
        when(service.updateEquipe(e)).thenReturn(e);
        assertSame(e, controller.updateEquipe(e));
    }
    @Test void delete() {
        controller.deleteEquipe(1L);
        verify(service).deleteEquipe(1L);
    }
    @Test void getById() {
        Equipe e = new Equipe();
        when(service.getEquipeById(1L)).thenReturn(e);
        assertSame(e, controller.getEquipeById(1L));
    }
    @Test void getAll() {
        when(service.getAllEquipes()).thenReturn(List.of(new Equipe()));
        assertEquals(1, controller.getAllEquipes().size());
    }
    @Test void byEntreprise() {
        when(service.getEquipesByEntreprise(5L)).thenReturn(List.of(new Equipe()));
        assertEquals(1, controller.getEquipesByEntreprise(5L).size());
    }
    @Test void assignEntreprise() {
        Equipe e = new Equipe();
        when(service.assignEquipeToEntreprise(1L, 2L)).thenReturn(e);
        assertSame(e, controller.assignEquipeToEntreprise(1L, 2L));
    }
    @Test void assignProjet() {
        Equipe e = new Equipe();
        when(service.assignEquipeToProjet(1L, 3L)).thenReturn(e);
        assertSame(e, controller.assignEquipeToProjet(1L, 3L));
    }
}
