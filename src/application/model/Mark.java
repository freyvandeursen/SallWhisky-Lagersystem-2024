package application.model;

public record Mark(String lokation, String dyrker) {
    @Override
    public String toString() {
        return lokation + ", dyrker: " + dyrker;
    }
}
