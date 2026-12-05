package tn.esprit.backend;

import org.junit.jupiter.api.Test;
import tn.esprit.backend.repository.EntrepriseRepository;
import tn.esprit.backend.service.impl.EntrepriseServiceImpl;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class EntrepriseServiceImplTest {

    @Test
    void testGetAllEntreprises() {
        EntrepriseRepository repo = mock(EntrepriseRepository.class);
        EntrepriseServiceImpl service = new EntrepriseServiceImpl(repo);

        assertNotNull(service.getAllEntreprises());
        verify(repo).findAll();
    }
}