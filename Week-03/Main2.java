package Week3Workshop;

import java.util.ArrayList;

public class Main2 {

    public static void main(String[] args) {

        // question 9 - upcasting
        System.out.println("--- Q9 ---");
        // archery object stored in a Competitor variable
        Competitor c = new ArcheryCompetitor(1, "Asha", "Nepal", 90);
        // runs the archery version because the real object is archery
        System.out.println("Score: " + c.getOverallScore());
        // c.adjustSight();
        // error above: the variable type is Competitor and it doesnt have adjustSight()

        // question 10 - all three in one list
        System.out.println("\n--- Q10 ---");
        Competitor archer = new ArcheryCompetitor(1, "Asha", "Nepal", 90);
        Competitor gamer = new EsportsCompetitor(2, "Bikash", "Nepal", "Valorant", 8);
        Competitor shooter = new ShootingCompetitor(3, "Chandra", "India", 12);

        ArrayList<Competitor> list = new ArrayList<Competitor>();
        list.add(archer);
        list.add(gamer);
        list.add(shooter);

        // each object runs its own getFullDetails()
        for (Competitor comp : list) {
            System.out.println(comp.getFullDetails());
        }

        // question 12 - check with instanceof before downcasting
        System.out.println("\n--- Q12 ---");
        for (Competitor comp : list) {
            if (comp instanceof ArcheryCompetitor) {
                ArcheryCompetitor a = (ArcheryCompetitor) comp;
                a.adjustSight();
            } else if (comp instanceof EsportsCompetitor) {
                EsportsCompetitor e = (EsportsCompetitor) comp;
                System.out.println("Game: " + e.getGamePlayed());
            } else if (comp instanceof ShootingCompetitor) {
                ShootingCompetitor s = (ShootingCompetitor) comp;
                System.out.println("Targets hit: " + s.getTargetsHit());
            }
        }

        // question 13 - upcast first, then safe downcast
        System.out.println("\n--- Q13 ---");
        Competitor up = new EsportsCompetitor(4, "Dipesh", "Nepal", "FIFA", 5);
        if (up instanceof EsportsCompetitor) {
            // safe because instanceof said yes
            EsportsCompetitor e = (EsportsCompetitor) up;
            System.out.println("Game played: " + e.getGamePlayed());
        }

        // question 14 - wrong downcast
        System.out.println("\n--- Q14 ---");
        Competitor wrong = new ArcheryCompetitor(5, "Esha", "Nepal", 70);
        try {
            // compiles fine but the object is archery, so it fails when running
            EsportsCompetitor e = (EsportsCompetitor) wrong;
            System.out.println(e.getGamePlayed());
        } catch (ClassCastException ex) {
            System.out.println("Error: cant cast ArcheryCompetitor to EsportsCompetitor");
        }
    }
}