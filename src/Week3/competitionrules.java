package Week3;

public class competitionrules {
    public static final String ORGANIZATION = "Global Sports League";

    public final void displayrules() {
        System.out.println("Official Rules: Fair play, no external assistance, valid ID required.");
    }
}

class customrules extends competitionrules {
    /*
     * Attempting to override displayrules() causes a COMPILE-TIME ERROR:
     * "displayrules() in customrules cannot override displayrules() in competitionrules
     *  overridden method is final"
     *
     * @Override
     * public void displayrules() {
     *     System.out.println("Custom rules.");
     * }
     */
}