package week3;

public class competitor {
    private final int competitorid;
    private name name;
    private String country;
    protected int[] scores;

    public competitor(int competitorid, name name, String country, int[] scores) {
        if (competitorid < 0) {
            throw new IllegalArgumentException("ID cannot be negative.");
        }
        this.competitorid = competitorid;
        this.name = name;
        this.country = country;
        this.scores = scores != null ? scores.clone() : new int[0];
    }

    public int getcompetitorid() {
        return competitorid;
    }

    public name getname() {
        return name;
    }

    public String getcountry() {
        return country;
    }

    public double getoverallscore() {
        if (scores.length == 0) return 0.0;
        double sum = 0;
        for (int s : scores) sum += s;
        return sum / scores.length;
    }

    public String getfulldetails() {
        return "ID: " + competitorid + " | " + name + " (" + country + ") | Score: "
                + String.format("%.2f", getoverallscore());
    }
}