package model;

public class Club {
    private int clubId;
    private String clubName;
    private String sponsor;
    private double budget;

    public Club(int clubId, String clubName, String sponsor, double budget) {
        this.clubId = clubId;
        this.clubName = clubName;
        this.sponsor = sponsor;
        this.budget = budget;
    }

    public int getClubId() { return clubId; }
    public void setClubId(int clubId) { this.clubId = clubId; }

    public String getClubName() { return clubName; }
    public void setClubName(String clubName) { this.clubName = clubName; }

    public String getSponsor() { return sponsor; }
    public void setSponsor(String sponsor) { this.sponsor = sponsor; }

    public double getBudget() { return budget; }
    public void setBudget(double budget) { this.budget = budget; }
}
