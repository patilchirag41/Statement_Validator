package com.statementvalidator.rules;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.dataformat.yaml.YAMLFactory;

import java.io.IOException;
import java.io.InputStream;

public class RuleLoader {
    private final ObjectMapper mapper;

    public RuleLoader() {
        this.mapper = new ObjectMapper(new YAMLFactory());
    }

    public BankProfile loadRules(InputStream yamlInput) {
        if (yamlInput == null) {
            throw new InvalidConfigurationException("YAML input stream cannot be null");
        }
        try {
            BankProfile profile = mapper.readValue(yamlInput, BankProfile.class);
            validateProfile(profile);
            return profile;
        } catch (IOException e) {
            throw new InvalidConfigurationException("Failed to parse YAML configuration", e);
        }
    }

    private void validateProfile(BankProfile profile) {
        if (profile.bankName() == null || profile.bankName().isBlank()) {
            throw new InvalidConfigurationException("BankProfile must contain a valid bankName");
        }
        if (profile.rules() == null || profile.rules().isEmpty()) {
            throw new InvalidConfigurationException("BankProfile must contain at least one rule");
        }

        for (RuleDefinition rule : profile.rules()) {
            if (rule.field() == null || rule.field().isBlank()) {
                throw new InvalidConfigurationException("RuleDefinition must contain a valid field name");
            }
            if (rule.type() == null) {
                throw new InvalidConfigurationException("RuleDefinition must contain a valid RuleType on field: " + rule.field());
            }

            switch (rule.type()) {
                case ENUM_RESTRICTED:
                    if (rule.allowedValues() == null || rule.allowedValues().isEmpty()) {
                        throw new InvalidConfigurationException("ENUM_RESTRICTED rule requires 'allowedValues' for field: " + rule.field());
                    }
                    break;
                case LENGTH_RESTRICTED:
                    if (rule.maxLength() == null || rule.maxLength() <= 0) {
                        throw new InvalidConfigurationException("LENGTH_RESTRICTED rule requires a positive 'maxLength' for field: " + rule.field());
                    }
                    break;
                case FORMAT_RULE:
                    if (rule.formatRegex() == null || rule.formatRegex().isBlank()) {
                        throw new InvalidConfigurationException("FORMAT_RULE rule requires a 'formatRegex' for field: " + rule.field());
                    }
                    break;
                default:
                    break;
            }
        }
    }
}
