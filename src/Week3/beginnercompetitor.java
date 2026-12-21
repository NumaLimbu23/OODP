package Week3;

public class beginnercompetitor extends xxxcompetitor {
    public beginnercompetitor(int id, name name, String country, int[] scores) {
        super(id, name, "Beginner", country, scores);
    }

    @Override
    public double getoverallscore() {
        if (scores.length <= 1) return super.getoverallscore();
        int min = scores[0], sum = 0;
        for (int s : scores) {
            sum += s;
            if (s < min) min = s;
        }
        return (double) (sum - min) / (scores.length - 1);
    }
}