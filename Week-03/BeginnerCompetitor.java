package Week3Workshop;

public class BeginnerCompetitor extends XXXCompetitor {

    public BeginnerCompetitor(int id, String first, String last, String country) {
        super(id, first, last, "Beginner", country);
    }

    // beginner gets the normal score
    @Override
    public double getOverallScore() {
        return getScore();
    }
}