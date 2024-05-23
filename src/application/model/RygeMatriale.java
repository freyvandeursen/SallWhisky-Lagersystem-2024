package application.model;

public record RygeMatriale(String type, String oprindelse) {
    @Override
    public String toString() {
        return "Type: " + type + ", Oprindelse: " + oprindelse;
    }
}
