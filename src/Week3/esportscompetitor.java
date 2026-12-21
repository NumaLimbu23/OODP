package Week3;

public class esportscompetitor extends competitor {
    private String gameplayed;

    public esportscompetitor(int id, name name, String country, int[] scores, String gameplayed) {
        super(id, name, country, scores);
        this.gameplayed = gameplayed;
    }

    @Override
    public double getoverallscore() {
        if (scores.length == 0) return 0.0;
        int max = scores[0];
        for (int s : scores) if (s > max) max = s;
        return max;
    }

    public String getgameplayed() {
        return gameplayed;
    }
}