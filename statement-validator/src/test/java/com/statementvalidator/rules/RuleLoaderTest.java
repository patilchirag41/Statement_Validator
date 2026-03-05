package com.statementvalidator.rules;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.io.InputStream;

import static org.junit.jupiter.api.Assertions.*;

class RuleLoaderTest {

    private final RuleLoader ruleLoader = new RuleLoader();

    @Test
    @DisplayName("Should successfully load valid YAML profile")
    void shouldLoadValidYaml() {
        InputStream is = getClass().getResourceAsStream("/barclays-profile.yaml");
        assertNotNull(is, "Test resource not found");
        
        BankProfile profile = ruleLoader.loadRules(is);
        
        assertNotNull(profile);
        assertEquals("Barclays", profile.bankName());
        assertEquals("CAMT.053", profile.statementType());
        assertEquals(4, profile.rules().size());
        
        // Assert ENUM_RESTRICTED
        RuleDefinition enumRule = profile.rules().get(1);
        assertEquals(RuleType.ENUM_RESTRICTED, enumRule.type());
        assertNotNull(enumRule.allowedValues());
        assertEquals(3, enumRule.allowedValues().size());
    }
}
