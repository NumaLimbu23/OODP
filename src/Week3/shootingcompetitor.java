package week3;

public class shootingcompetitor extends competitor {
    private String caliber;

    public shootingcompetitor(int id, name name, String country, int[] scores, String caliber) {
        super(id, name, country, scores);
        this.caliber = caliber;
    }

    @Override
    public double getoverallscore() {
        return super.getoverallscore() * 0.95;
    }

    public String getcaliber() {
        return caliber;
    }
}