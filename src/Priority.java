public enum Priority {
    HIGH(0),
    MEDIUM(1),
    LOW(2);

    private final int rank;

    Priority(int rank) {
        this.rank = rank;
    }

    public int getRank() {
        return rank;
    }

    public static Priority fromInput(String raw) {
        if (raw == null || raw.trim().isEmpty()) {
            throw new IllegalArgumentException("Priority cannot be empty. Enter HIGH, MEDIUM, or LOW.");
        }
        try {
            return Priority.valueOf(raw.trim().toUpperCase());
        } catch (IllegalArgumentException ex) {
            throw new IllegalArgumentException("Invalid priority. Enter HIGH, MEDIUM, or LOW.");
        }
    }
}