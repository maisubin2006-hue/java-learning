// Player class representing a football player with attributes sort the attributes in order such as playId, clubId, playName, position, shirtNumber and methods to get and set these attributes.
package model;

public class Player {
    // Player attributes
    private int playerId;
    private int clubId;
    private String playerName;
    private String position;
    private int shirtNumber;

    // Constructor
    public Player(int playerId, int clubId, String playerName, String position, int shirtNumber) {
        this.playerId = playerId;
        this.clubId = clubId;
        this.playerName = playerName;
        this.position = position;
        this.shirtNumber = shirtNumber;
    }

    // Empty constructor
    public Player() {
    }

    // Getters and Setters
    public int getPlayerId() { return playerId; }
    public void setPlayerId(int playerId) { this.playerId = playerId; }

    public int getClubId() { return clubId; }
    public void setClubId(int clubId) { this.clubId = clubId; }

    public String getPlayerName() { return playerName; }
    public void setPlayerName(String playerName) { this.playerName = playerName; }

    public String getPosition() { return position; }
    public void setPosition(String position) { this.position = position; }

    public int getShirtNumber() { return shirtNumber; }
    public void setShirtNumber(int shirtNumber) { this.shirtNumber = shirtNumber; }
}