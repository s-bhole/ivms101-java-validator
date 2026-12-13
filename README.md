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
