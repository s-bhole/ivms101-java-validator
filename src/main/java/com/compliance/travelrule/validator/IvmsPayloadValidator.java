package com.compliance.travelrule.validator;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.regex.Pattern;

public class IvmsPayloadValidator {
    private static final Pattern ISO_COUNTRY_PATTERN = Pattern.compile("^[A-Z]{2}$");
    private static final Set<String> VALID_NAME_IDENTIFIERS = Set.of("LEGL", "BIOG", "MAID", "NICK", "SPSE");

    public record PersonalName(String nameIdentifierType, String primaryIdentifier, String secondaryIdentifier) {}
    public record GeographicAddress(String addressType, String streetName, String buildingNumber, String postCode, String countryCode) {}
    public record OriginatorPayload(PersonalName name, GeographicAddress address, String customerAccountNumber) {}

    public static class IvmsValidationException extends Exception {
        private final List<String> validationErrors;
        public IvmsValidationException(List<String> errors) {
            super("IVMS-101 Payload validation failed.");
            this.validationErrors = errors;
        }
        public List<String> getValidationErrors() { return validationErrors; }
    }

    public void validateOriginator(OriginatorPayload payload) throws IvmsValidationException {
        List<String> errors = new ArrayList<>();
        if (payload == null) { throw new IvmsValidationException(List.of("Payload cannot be null.")); }
        if (payload.customerAccountNumber() == null || payload.customerAccountNumber().isBlank()) {
            errors.add("IVMS-101 Error: Customer account identifier/wallet address is missing.");
        }
        PersonalName name = payload.name();
        if (name == null) { errors.add("IVMS-101 Error: Name block is required."); } else {
            if (!VALID_NAME_IDENTIFIERS.contains(name.nameIdentifierType())) { errors.add("IVMS-101 Error: Invalid nameIdentifierType."); }
            if (name.primaryIdentifier() == null || name.primaryIdentifier().isBlank()) { errors.add("IVMS-101 Error: Primary Identifier is empty."); }
        }
        GeographicAddress address = payload.address();
        if (address == null) { errors.add("IVMS-101 Error: Address block is required."); } else {
            if (address.countryCode() == null || !ISO_COUNTRY_PATTERN.matcher(address.countryCode()).matches()) {
                errors.add("IVMS-101 Error: Country code must be a valid ISO-3166-1 alpha-2 code.");
            }
        }
        if (!errors.isEmpty()) { throw new IvmsValidationException(errors); }
    }
}
