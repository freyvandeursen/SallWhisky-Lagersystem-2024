package application.model;

public record Korn(String type) {
    @Override
    public String toString() {
        return type;
    }
}
// TODO: 20/05/2024 Tilføj høst tidspunkt til korn