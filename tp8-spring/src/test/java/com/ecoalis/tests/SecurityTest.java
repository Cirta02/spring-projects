package com.ecoalis.tests;

import com.ecoalis.service.DemandeCongeService;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
class SecurityTest {

    @MockBean
    private DemandeCongeService demandeCongeService;

    @Test
    void testServiceAccess() {
        // Vérifie simplement que le bean est bien injecté
        assertThat(demandeCongeService).isNotNull();
    }
}
