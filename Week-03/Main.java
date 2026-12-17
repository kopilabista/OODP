package Week3Workshop;

public class Main {

    public static void main(String[] args) {

        // question 1 and 2
        XXXCompetitor x = new XXXCompetitor(1, "Kopila", "Bista", "Advanced", "America");
        System.out.println("Name: " + x.getFirstName() + " " + x.getLastName());
        System.out.println("ID: " + x.getCompetitorID());
        System.out.println("Level: " + x.getLevel());
        System.out.println("Country: " + x.getCountry());
        System.out.println("Overall Score: " + x.getOverallScore());

        // changing allowed fields only
        x.setLevel("Intermediate");
        x.setCountry("Nepal");
        System.out.println("After update: " + x.getLevel() + ", " + x.getCountry());

        // wrong level
        try {
            x.setLevel("Expert");
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }

        // negative id
        try {
            XXXCompetitor bad = new XXXCompetitor(-5, "Bad", "Id", "Beginner", "Nepal");
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }

        // question 3
        Name n = new Name("Ram", "Thapa");
        System.out.println("Name: " + n.getFirstName() + " " + n.getLastName());
        // n.firstName = "Hari";     // error
        // n.setFirstName("Hari");   // error, no setter

        // question 4
        XXXCompetitor c1 = new BeginnerCompetitor(1, "Kopila", "Bista", "Nepal");
        c1.setScore(80);
        System.out.println(c1.getLevel() + ": " + c1.getOverallScore());

        XXXCompetitor c2 = new IntermediateCompetitor(2, "Sita", "Rai", "Nepal");
        c2.setScore(80);
        System.out.println(c2.getLevel() + ": " + c2.getOverallScore());

        XXXCompetitor c3 = new AdvancedCompetitor(3, "Prati", "Raut", "Nepal");
        c3.setScore(80);
        System.out.println(c3.getLevel() + ": " + c3.getOverallScore());

        // question 5
        XXXCompetitor c = new AdvancedCompetitor(4, "Dhanu", "Vai", "Nepal");
        c.setScore(80);
        System.out.println("Polymorphism: " + c.getOverallScore());
        System.out.println("Average: " + c.getOverallScore(80, 90));
        System.out.println("Weighted: " + c.getOverallScore(80, 90, c.getWeight()));

        // question 6 - id cant be changed
        System.out.println("ID: " + c.getCompetitorID());

        // question 7
        CompetitionRules rules = new CompetitionRules();
        rules.displayRules();

        // question 8 - upcasting
        XXXCompetitor up = new AdvancedCompetitor(5, "Sunil", "Rana", "Nepal");
        up.setScore(80);
        System.out.println(up.getOverallScore());
        // up.extraTraining();   // error, parent type cant see child method

        // question 11 - downcasting
        ((AdvancedCompetitor) up).extraTraining();
    }
}