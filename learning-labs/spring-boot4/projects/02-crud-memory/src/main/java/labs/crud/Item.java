package labs.crud;

/** A stored item has an identifier; the request uses a separate input record. */
public record Item(long id, String name, int quantity) {}
