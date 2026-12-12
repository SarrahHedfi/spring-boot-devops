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
import tn.esprit.backend.entity.Equipe;
import tn.esprit.backend.entity.Projet;
import tn.esprit.backend.repository.EntrepriseRepository;
import tn.esprit.backend.repository.EquipeRepository;
import tn.esprit.backend.repository.ProjetRepository;

@ExtendWith(MockitoExtension.class)
class EquipeServiceImplTest {
    @Mock EquipeRepository equipeRepository;
    @Mock EntrepriseRepository entrepriseRepository;
    @Mock ProjetRepository projetRepository;
    @InjectMocks EquipeServiceImpl service;

    @Test void add() {
        Equipe e = new Equipe();
        when(equipeRepository.save(e)).thenReturn(e);
        assertSame(e, service.addEquipe(e));
    }
    @Test void update() {
        Equipe e = new Equipe();
        when(equipeRepository.save(e)).thenReturn(e);
        assertSame(e, service.updateEquipe(e));
    }
    @Test void delete() {
        service.deleteEquipe(1L);
        verify(equipeRepository).deleteById(1L);
    }
    @Test void getByIdFound() {
        Equipe e = new Equipe();
        when(equipeRepository.findById(1L)).thenReturn(Optional.of(e));
        assertSame(e, service.getEquipeById(1L));
    }
    @Test void getByIdNotFound() {
        when(equipeRepository.findById(2L)).thenReturn(Optional.empty());
        assertNull(service.getEquipeById(2L));
    }
    @Test void getAll() {
        when(equipeRepository.findAll()).thenReturn(List.of(new Equipe()));
        assertEquals(1, service.getAllEquipes().size());
    }
    @Test void getByEntreprise() {
        when(equipeRepository.findByEntrepriseId(5L)).thenReturn(List.of(new Equipe()));
        assertEquals(1, service.getEquipesByEntreprise(5L).size());
    }
    @Test void assignToEntreprise() {
        Equipe eq = new Equipe();
        Entreprise en = new Entreprise();
        when(equipeRepository.findById(1L)).thenReturn(Optional.of(eq));
        when(entrepriseRepository.findById(2L)).thenReturn(Optional.of(en));
        when(equipeRepository.save(eq)).thenReturn(eq);
        Equipe res = service.assignEquipeToEntreprise(1L, 2L);
        assertSame(en, res.getEntreprise());
    }
    @Test void assignToProjet() {
        Equipe eq = new Equipe();
        Projet p = new Projet();
        when(equipeRepository.findById(1L)).thenReturn(Optional.of(eq));
        when(projetRepository.findById(3L)).thenReturn(Optional.of(p));
        when(equipeRepository.save(eq)).thenReturn(eq);
        Equipe res = service.assignEquipeToProjet(1L, 3L);
        assertTrue(res.getProjets().contains(p));
    }
}
