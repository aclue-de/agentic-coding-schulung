package de.rewe.marketbasket.core.model;

/**
 * Common base of all domain models (core layer).
 * Models are records (immutable); since a record cannot extend a class, the shared base is an interface.
 */
public interface BaseModel {
    Long id();
}
