package labs.crud;

public record ItemInput(String name, int quantity) {
    public boolean valid() {
        return name != null && !name.isBlank() && quantity >= 0;
    }
}
