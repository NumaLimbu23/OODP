package Week3;

public class archerycompetitor extends competitor {
    private String bowtype;

    public archerycompetitor(int id, name name, String country, int[] scores, String bowtype) {
        super(id, name, country, scores);
        this.bowtype = bowtype;
    }

    @Override
    public double getoverallscore() {
        return super.getoverallscore() + 1.5;
    }

    public String getbowtype() {
        return bowtype;
    }
}