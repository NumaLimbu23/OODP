package Week3;

public class xxxcompetitor {
    private final int competitorid;
    private name name;
    private String level;
    private String country;
    protected int[] scores;

    public xxxcompetitor(int competitorid, name name, String level, String country, int[] scores) {
        if (competitorid < 0) {
            throw new IllegalArgumentException("competitorid cannot be negative.");
        }
        this.competitorid = competitorid;
        this.name = name;
        setlevel(level);
        this.country = country;
        this.scores = scores != null ? scores.clone() : new int[0];
    }

    // getters
    public int getcompetitorid() {
        return competitorid;
    }

    public name getname() {
        return name;
    }

    public String getlevel() {
        return level;
    }

    public String getcountry() {
        return country;
    }

    public int[] getscores() {
        return scores.clone();
    }

   
    public void setname(name name) {
        this.name = name;
    }

    public void setlevel(String level) {
        if (level == null ||
            (!level.equals("Beginner") && !level.equals("Intermediate") && !level.equals("Advanced"))) {
            throw new IllegalArgumentException("level must be 'Beginner', 'Intermediate', or 'Advanced'.");
        }
        this.level = level;
    }

    public void setcountry(String country) {
        this.country = country;
    }

    public void setscores(int[] scores) {
        this.scores = scores != null ? scores.clone() : new int[0];
    }

    // overloaded method 1: simple average
    public double getoverallscore() {
        if (scores.length == 0) return 0.0;
        double sum = 0;
        for (int s : scores) {
            sum += s;
        }
        return sum / scores.length;
    }

    // overloaded method 2: weighted average based on level
    public double getoverallscore(boolean weighted) {
        double avg = getoverallscore();
        if (!weighted) {
            return avg;
        }
        return switch (level) {
            case "Beginner" -> avg * 0.8;
            case "Intermediate" -> avg * 1.0;
            case "Advanced" -> avg * 1.2;
            default -> avg;
        };
    }

    public String getfulldetails() {
        return "ID: " + competitorid + ", Name: " + name + ", Level: " + level +
               ", Country: " + country + ", Overall Score: " + String.format("%.2f", getoverallscore());
    }
}