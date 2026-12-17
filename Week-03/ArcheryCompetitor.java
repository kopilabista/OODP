package Week3Workshop;

public class ArcheryCompetitor extends Competitor {
    private int arrowScore;

    public ArcheryCompetitor(int id, String name, String country, int arrowScore) {
        super(id, name, country);
        this.arrowScore = arrowScore;
    }

    // score for archery is just the arrow score
    @Override
    public double getOverallScore() {
        return arrowScore;
    }

    // super gives the common details, then we add archery details
    @Override
    public String getFullDetails() {
        return super.getFullDetails() + ", Sport: Archery, Score: " + arrowScore;
    }

    // only ArcheryCompetitor has this, Competitor doesnt know about it
    public void adjustSight() {
        System.out.println(getName() + " is adjusting the bow sight");
    }
}