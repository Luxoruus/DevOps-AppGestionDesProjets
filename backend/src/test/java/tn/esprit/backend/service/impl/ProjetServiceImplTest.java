package tn.esprit.backend.service.impl;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.backend.entity.Projet;
import tn.esprit.backend.repository.ProjetRepository;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ProjetServiceImplTest {

    @Mock
    private ProjetRepository projetRepository;

    @InjectMocks
    private ProjetServiceImpl projetService;

    @Test
    void shouldAddProjet() {
        Projet projet = new Projet();
        when(projetRepository.save(projet)).thenReturn(projet);

        Projet result = projetService.addProjet(projet);

        assertSame(projet, result);
        verify(projetRepository, times(1)).save(projet);
    }

    @Test
    void shouldUpdateProjet() {
        Projet projet = new Projet();
        when(projetRepository.save(projet)).thenReturn(projet);

        Projet result = projetService.updateProjet(projet);

        assertSame(projet, result);
        verify(projetRepository, times(1)).save(projet);
    }

    @Test
    void shouldDeleteProjet() {
        Long id = 1L;

        projetService.deleteProjet(id);

        verify(projetRepository, times(1)).deleteById(id);
    }

    @Test
    void shouldReturnProjetByIdWhenFound() {
        Projet projet = new Projet();
        when(projetRepository.findById(1L)).thenReturn(Optional.of(projet));

        Projet result = projetService.getProjetById(1L);

        assertSame(projet, result);
        verify(projetRepository, times(1)).findById(1L);
    }

    @Test
    void shouldReturnNullWhenProjetNotFound() {
        when(projetRepository.findById(99L)).thenReturn(Optional.empty());

        Projet result = projetService.getProjetById(99L);

        assertNull(result);
        verify(projetRepository, times(1)).findById(99L);
    }

    @Test
    void shouldReturnAllProjets() {
        Projet p1 = new Projet();
        Projet p2 = new Projet();
        when(projetRepository.findAll()).thenReturn(List.of(p1, p2));

        List<Projet> result = projetService.getAllProjets();

        assertNotNull(result);
        assertEquals(2, result.size());
        verify(projetRepository, times(1)).findAll();
    }
}
