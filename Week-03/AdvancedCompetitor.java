package Week3Workshop;

public class AdvancedCompetitor extends XXXCompetitor {

    public AdvancedCompetitor(int id, String first, String last, String country) {
        super(id, first, last, "Advanced", country);
    }

    // advanced gets 20 extra
    @Override
    public double getOverallScore() {
        return getScore() + 20;
    }

    // only this class has this method
    public void extraTraining() {
        System.out.println(getFirstName() + " is doing extra training");
    }
}