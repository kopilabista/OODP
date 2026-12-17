package Week3Workshop;

public class ShootingCompetitor extends Competitor {
    private int targetsHit;

    public ShootingCompetitor(int id, String name, String country, int targetsHit) {
        super(id, name, country);
        this.targetsHit = targetsHit;
    }

    // 5 points for each target hit
    @Override
    public double getOverallScore() {
        return targetsHit * 5;
    }

    @Override
    public String getFullDetails() {
        return super.getFullDetails() + ", Sport: Shooting, Targets hit: " + targetsHit;
    }

    // only ShootingCompetitor has this
    public int getTargetsHit() {
        return targetsHit;
    }
}