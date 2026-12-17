package Week3Workshop;

public class XXXCompetitor {

    private final int competitorID;   // final, so it cant change after object is made
    private Name name;
    private String level;
    private String country;
    private int score = 50;

    public XXXCompetitor(int id, String firstName, String lastName, String level, String country) {
        if (id < 0) {
            throw new IllegalArgumentException("ID cannot be negative");
        }
        this.competitorID = id;
        this.name = new Name(firstName, lastName);
        setLevel(level);
        this.country = country;
    }

    // level can only be Beginner, Intermediate or Advanced
    public void setLevel(String level) {
        if (level.equals("Beginner") || level.equals("Intermediate") || level.equals("Advanced")) {
            this.level = level;
        } else {
            throw new IllegalArgumentException("Invalid level: " + level);
        }
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public void setName(Name name) {
        this.name = name;
    }

    public void setScore(int score) {
        this.score = score;
    }

    // question 6: remove the comment to see the error
    /*
    public void setCompetitorID(int id) {
        this.competitorID = id;
    }
    */

    public int getCompetitorID() {
        return competitorID;
    }

    public String getFirstName() {
        return name.getFirstName();
    }

    public String getLastName() {
        return name.getLastName();
    }

    public String getLevel() {
        return level;
    }

    public String getCountry() {
        return country;
    }

    public int getScore() {
        return score;
    }

    // normal score, child classes change this
    public double getOverallScore() {
        return score;
    }

    // overloading 1 - average of two scores
    public double getOverallScore(int a, int b) {
        return (a + b) / 2.0;
    }

    // overloading 2 - average with weight
    public double getOverallScore(int a, int b, double weight) {
        return (a + b) / 2.0 * weight;
    }

    // weight depends on level
    public double getWeight() {
        if (level.equals("Advanced")) {
            return 1.5;
        } else if (level.equals("Intermediate")) {
            return 1.2;
        } else {
            return 1.0;
        }
    }
}