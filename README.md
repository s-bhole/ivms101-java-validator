# IVMS-101 Java Payload Validator

Ultra-low latency Java validation engine for FATF Travel Rule compliance.

## Overview

`ivms101-java-validator` is a Java 17 library with zero external runtime dependencies for validating IVMS-101 originator payloads. It models payload structures using Java records and collects all validation failures into a single `IvmsValidationException`.

## Requirements

* Java 17
* Apache Maven

## Maven Dependency

```xml
<dependency>
    <groupId>com.compliance.travelrule</groupId>
    <artifactId>ivms101-java-validator</artifactId>
    <version>1.0.0</version>
</dependency>
```

## Usage

```java
import com.compliance.travelrule.validator.IvmsPayloadValidator;
import com.compliance.travelrule.validator.IvmsPayloadValidator.GeographicAddress;
import com.compliance.travelrule.validator.IvmsPayloadValidator.IvmsValidationException;
import com.compliance.travelrule.validator.IvmsPayloadValidator.OriginatorPayload;
import com.compliance.travelrule.validator.IvmsPayloadValidator.PersonalName;

public class Example {
    public static void main(String[] args) {
        IvmsPayloadValidator validator = new IvmsPayloadValidator();

        PersonalName name = new PersonalName("LEGL", "Doe", "Jane");
        GeographicAddress address = new GeographicAddress("HOME", "Main St", "100", "01886", "US");
        OriginatorPayload payload = new OriginatorPayload(name, address, "0x1234567890abcdef");

        try {
            validator.validateOriginator(payload);
            System.out.println("Payload is valid.");
        } catch (IvmsValidationException e) {
            System.err.println("Validation failed:");
            e.getValidationErrors().forEach(System.err::println);
        }
    }
}
```

## Data Models

Defined as public records inside `com.compliance.travelrule.validator.IvmsPayloadValidator`:

* `PersonalName(String nameIdentifierType, String primaryIdentifier, String secondaryIdentifier)`
* `GeographicAddress(String addressType, String streetName, String buildingNumber, String postCode, String countryCode)`
* `OriginatorPayload(PersonalName name, GeographicAddress address, String customerAccountNumber)`

## Validation Rules

Calling `validateOriginator(OriginatorPayload payload)` checks the following rules and throws `IvmsValidationException` containing all detected errors:

| Field | Rule | Error Message |
| :--- | :--- | :--- |
| `payload` | Must not be `null` | `Payload cannot be null.` |
| `customerAccountNumber` | Must not be `null` or blank | `IVMS-101 Error: Customer account identifier/wallet address is missing.` |
| `name` | Must not be `null` | `IVMS-101 Error: Name block is required.` |
| `name.nameIdentifierType` | Must be one of `LEGL`, `BIOG`, `MAID`, `NICK`, `SPSE` | `IVMS-101 Error: Invalid nameIdentifierType.` |
| `name.primaryIdentifier` | Must not be `null` or blank | `IVMS-101 Error: Primary Identifier is empty.` |
| `address` | Must not be `null` | `IVMS-101 Error: Address block is required.` |
| `address.countryCode` | Must not be `null` and must match `^[A-Z]{2}$` | `IVMS-101 Error: Country code must be a valid ISO-3166-1 alpha-2 code.` |

## Build and Test

The project uses JUnit Jupiter 5.10.2 for testing.

```bash
git clone [https://github.com/s-bhole/ivms101-java-validator.git](https://github.com/s-bhole/ivms101-java-validator.git)
cd ivms101-java-validator
mvn clean test
```

To package the library:

```bash
mvn clean package
```
