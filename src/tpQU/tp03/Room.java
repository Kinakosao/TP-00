public enum Room {
    r0A18("0A18"),
    r0A20("0A20"),
    r0A51("0A51"),
    r0A49("0A49");

    private final String label;

    Room(String label) {
        this.label = label;
    }

    @Override
    public String toString() {
        return "room " + label;
    }
}
