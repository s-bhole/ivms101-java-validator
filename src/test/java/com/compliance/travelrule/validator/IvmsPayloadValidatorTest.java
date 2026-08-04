package com.compliance.travelrule.validator;

import com.compliance.travelrule.validator.IvmsPayloadValidator.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class IvmsPayloadValidatorTest {
    private IvmsPayloadValidator validator;

    @BeforeEach
    void setUp() { validator = new IvmsPayloadValidator(); }

    @Test
    void testValidPayload() {
        PersonalName name = new PersonalName("LEGL", "Satoshi", "Nakamoto");
        GeographicAddress addr = new GeographicAddress("HOME", "Main St", "21", "10001", "US");
        OriginatorPayload op = new OriginatorPayload(name, addr, "0x1234567890abcdef");
        assertDoesNotThrow(() -> validator.validateOriginator(op));
    }

    @Test
    void testInvalidPayload() {
        PersonalName name = new PersonalName("LEGL", "", "Nakamoto");
        GeographicAddress addr = new GeographicAddress("HOME", "Main St", "21", "10001", "USA");
        OriginatorPayload op = new OriginatorPayload(name, addr, "");
        assertThrows(IvmsValidationException.class, () -> validator.validateOriginator(op));
    }
}
