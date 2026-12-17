package Week3Workshop;

public class IntermediateCompetitor extends XXXCompetitor {

    public IntermediateCompetitor(int id, String first, String last, String country) {
        super(id, first, last, "Intermediate", country);
    }

    // intermediate gets 10 extra
    @Override
    public double getOverallScore() {
        return getScore() + 10;
    }
}