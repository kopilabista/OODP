package Week3Workshop;

public class CompetitionRules {

    // final method, so child classes cant override it
    public final void displayRules() {
        System.out.println("Rules: 1) Be fair  2) Respect officials  3) No cheating");
    }
}

// question 7: remove the comment to see the error
/*
class SpecialRules extends CompetitionRules {
    @Override
    public void displayRules() {
        System.out.println("My own rules");
    }
}
*/