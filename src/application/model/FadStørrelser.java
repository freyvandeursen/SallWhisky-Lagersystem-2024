package application.model;

public enum FadStørrelser {
    BLOOD_TUB_SMALL("Blood-tub-small 30 l", 30.0),
    BLOOD_TUB_BIG("Blood-tub-big 40 l", 40.0),
    OCTAVE("Octave 50 l", 50.0),
    QUARTER_CASK("Quarter Cask 125 l", 125.0),
    AMERICAN_STANDARD("American Standard 200 l", 200.0),
    HOGSHEAD("American Standard 230 l", 230.0),
    PORT_PIPES("Port Pipes 350 l", 350.0),
    BUTT("Butt 500 l", 500.0),
    PUNCHEON("Puncheon 700 l", 700.0);

    private final String type;
    private final double size;

    FadStørrelser(String type, double size) {
        this.type = type;
        this.size = size;
    }

    public String getType() {
        return type;
    }

    public double getSize() {
        return size;
    }
}
