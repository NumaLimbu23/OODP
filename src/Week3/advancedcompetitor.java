package Week3;

public class advancedcompetitor extends xxxcompetitor {
    public advancedcompetitor(int id, name name, String country, int[] scores) {
        super(id, name, "Advanced", country, scores);
    }

    @Override
    public double getoverallscore() {
        if (scores.length == 0) return 0.0;
        double weightedsum = 0;
        int totalweight = 0;
        for (int i = 0; i < scores.length; i++) {
            int weight = i + 1;
            weightedsum += scores[i] * weight;
            totalweight += weight;
        }
        return weightedsum / totalweight;
    }

    public void extratraining() {
        System.out.println(getname() + " is attending advanced extra training.");
    }
}