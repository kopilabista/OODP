package Week3Workshop;

// parent class, the other competitor classes extend this
public class Competitor {
    private int id;
    private String name;
    private String country;

    public Competitor(int id, String name, String country) {
        this.id = id;
        this.name = name;
        this.country = country;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getCountry() {
        return country;
    }

    // child classes override this with their own score
    public double getOverallScore() {
        return 0;
    }

    // child classes add their own details to this
    public String getFullDetails() {
        return "ID: " + id + ", Name: " + name + ", Country: " + country;
    }
}