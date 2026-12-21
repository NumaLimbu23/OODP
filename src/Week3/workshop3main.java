package Week3;

import java.util.ArrayList;

public class workshop3main {
    public static void main(String[] args) {
        // 1 & 3. immutable name
        System.out.println("--- 1 & 3: Immutable Name ---");
        name n1 = new name("Liam", "Carter");
        System.out.println("Immutable Name: " + n1.getfullname());
        // n1.firstname = "Other"; // compile error: firstname has private access and is final

        // 1 & 2. encapsulation & setter validation
        System.out.println("\n--- 1 & 2: Encapsulation & Validation ---");
        xxxcompetitor base = new xxxcompetitor(101, n1, "Intermediate", "Canada", new int[]{80, 85, 90});
        base.setcountry("UK");
        base.setlevel("Advanced");
        System.out.println("Updated base: " + base.getfulldetails());

        // test invalid level validation
        try {
            base.setlevel("Expert");
        } catch (IllegalArgumentException e) {
            System.out.println("Invalid level caught: " + e.getMessage());
        }

        // test negative competitorid validation
        try {
            new xxxcompetitor(-5, n1, "Beginner", "Canada", new int[]{70, 75});
        } catch (IllegalArgumentException e) {
            System.out.println("Negative ID caught: " + e.getMessage());
        }

        // 4. all three subclasses and overridden getoverallscore()
        System.out.println("\n--- 4: Subclasses & Overriding ---");
        xxxcompetitor beg = new beginnercompetitor(102, new name("Maya", "Reid"), "Ireland", new int[]{60, 75, 85});
        xxxcompetitor inter = new intermediatecompetitor(103, new name("Daniel", "Cole"), "Scotland", new int[]{70, 80, 90});
        xxxcompetitor adv = new advancedcompetitor(104, new name("Emma", "Brooks"), "Australia", new int[]{70, 80, 90});

        System.out.println("Beginner score (drops lowest): " + beg.getoverallscore());
        System.out.println("Intermediate score (standard avg): " + inter.getoverallscore());
        System.out.println("Advanced score (weighted by position): " + adv.getoverallscore());

        // 5. runtime polymorphism & overloading
        System.out.println("\n--- 5: Runtime Polymorphism & Overloading ---");
        System.out.println("Simple average (base): " + base.getoverallscore());
        System.out.println("Weighted average (base, Advanced): " + base.getoverallscore(true));

        xxxcompetitor c = new advancedcompetitor(105, new name("Chloe", "Grant"), "Australia", new int[]{75, 85, 95});
        System.out.println("Runtime polymorphism (calls advancedcompetitor): " + c.getoverallscore());

        // 6. final competitorid
        System.out.println("\n--- 6: Final competitorid ---");
        System.out.println("ID is final and fixed at construction: " + base.getcompetitorid());
        /*
         * Attempting to modify competitorid after creation causes a COMPILE-TIME ERROR:
         * base.setcompetitorid(999); // method removed because field is final
         * base.competitorid = 999;   // error: cannot assign a value to final variable competitorid
         */

        // 7. final method
        System.out.println("\n--- 7: Final Method ---");
        competitionrules rules = new competitionrules();
        rules.displayrules();
        // customrules cannot override displayrules() because it is declared final in competitionrules.
        // Attempting to override gives: "overridden method is final".

        // 8. upcasting explanation
        System.out.println("\n--- 8: Upcasting Explanation ---");
        System.out.println("c is declared as xxxcompetitor (reference type) pointing to an advancedcompetitor object.");
        System.out.println("Java checks allowed methods using the reference type at compile time,");
        System.out.println("so c can only call methods declared in xxxcompetitor.");
        System.out.println("At runtime, dynamic method dispatch runs advancedcompetitor's overridden getoverallscore().");

        // 9. archerycompetitor upcasting
        System.out.println("\n--- 9: ArcheryCompetitor Upcasting ---");
        competitor archup = new archerycompetitor(201, new name("Noah", "Bennett"), "USA",
                new int[]{88, 92, 95}, "Recurve");
        System.out.println("Upcast getoverallscore(): " + archup.getoverallscore());
        // archup.getbowtype(); // compile error: cannot find symbol method getbowtype() in competitor

        // 10 & 12. arraylist & safe downcasting with instanceof
        System.out.println("\n--- 10 & 12: ArrayList & Safe Downcasting ---");
        ArrayList<competitor> list = new ArrayList<>();
        list.add(archup);
        list.add(new esportscompetitor(202, new name("Hana", "Sato"), "Japan",
                new int[]{75, 98, 84}, "Valorant"));
        list.add(new shootingcompetitor(203, new name("Lucas", "Meyer"), "Germany",
                new int[]{90, 91, 89}, "10m Air Rifle"));

        for (competitor comp : list) {
            System.out.println(comp.getfulldetails());
            if (comp instanceof archerycompetitor archery) {
                System.out.println("   -> Bow Type: " + archery.getbowtype());
            } else if (comp instanceof esportscompetitor esports) {
                System.out.println("   -> Game Played: " + esports.getgameplayed());
            } else if (comp instanceof shootingcompetitor shooting) {
                System.out.println("   -> Caliber: " + shooting.getcaliber());
            }
        }

        // 11. downcasting back to advancedcompetitor
        System.out.println("\n--- 11: Downcasting ---");
        ((advancedcompetitor) c).extratraining();

        // 13. safe downcasting for esportscompetitor
        System.out.println("\n--- 13: Safe Downcast (Esports) ---");
        competitor esportsref = new esportscompetitor(204, new name("Sofia", "Rivas"), "Spain",
                new int[]{80, 95}, "CS2");
        if (esportsref instanceof esportscompetitor) {
            esportscompetitor ec = (esportscompetitor) esportsref;
            System.out.println("Game played: " + ec.getgameplayed());
        }

        // 14. invalid downcast & ClassCastException
        System.out.println("\n--- 14: ClassCastException ---");
        try {
            competitor wrongref = new archerycompetitor(205, new name("Ethan", "Hall"), "New Zealand",
                    new int[]{85, 90}, "Compound");
            esportscompetitor invalidcast = (esportscompetitor) wrongref;
            System.out.println(invalidcast.getgameplayed());
        } catch (ClassCastException e) {
            System.out.println("Caught ClassCastException: " + e.getMessage());
        }
    }
}