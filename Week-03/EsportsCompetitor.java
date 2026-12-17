package Week3Workshop;

public class EsportsCompetitor extends Competitor {
    private String gamePlayed;
    private int wins;

    public EsportsCompetitor(int id, String name, String country, String gamePlayed, int wins) {
        super(id, name, country);
        this.gamePlayed = gamePlayed;
        this.wins = wins;
    }

    // 10 points for each win
    @Override
    public double getOverallScore() {
        return wins * 10;
    }

    @Override
    public String getFullDetails() {
        return super.getFullDetails() + ", Sport: Esports, Game: " + gamePlayed + ", Wins: " + wins;
    }

    // only EsportsCompetitor has this
    public String getGamePlayed() {
        return gamePlayed;
    }
}