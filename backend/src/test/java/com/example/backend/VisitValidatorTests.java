package com.example.backend;


import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertFalse;

public class VisitValidatorTests {

    @Test
    void ptSigningStartOfCareReturnsTrue() {
        // Arrange
        VisitValidator validator = new VisitValidator();

        // Act
        boolean result = validator.canSign("PT", "START_OF_CARE");

        // Assert
        assertTrue(result);
    }

    @Test
    void ptaSigningStartOfCareReturnsFalse() {
        // Arrange
        VisitValidator validator = new VisitValidator();

        // Act
        boolean result = validator.canSign("PTA", "START_OF_CARE");

        // Assert
        assertFalse(result);
    }
}

