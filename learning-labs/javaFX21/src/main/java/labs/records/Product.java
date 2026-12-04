package labs.records;

public record Product(String name, int stock) {
    public Product {
        if (name == null || name.isBlank() || stock < 0) {
            throw new IllegalArgumentException("Enter a name and non-negative stock");
        }
    }
}
