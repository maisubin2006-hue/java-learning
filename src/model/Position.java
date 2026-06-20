package model;
// create enum for position such as Goalkeeper, Defender, Midfielder and Forward with value and display name for each position.
public enum Position {
    GOALKEEPER("Goalkeeper"),
    DEFENDER("Defender"),
    MIDFIELDER("Midfielder"),
    FORWARD("Forward");

    private final String displayName;

    Position(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }

    //create a method to get position by display name and parse it to enum value
    public static Position fromDisplayName(String displayName) {
        for (Position position : Position.values()) {
            if (position.getDisplayName().equalsIgnoreCase(displayName)) {
                return position;
            }
        }
        throw new IllegalArgumentException("Invalid position display name: " + displayName);
    }
}
