package football;

public class Club {
    private String name;
    private String league;
    private int points;
    private double budget;
    private boolean hasTitle;

    public Club() {
    }

    public Club(String name, String league, int points, double budget, boolean hasTitle) {
        this.name = name;
        this.league = league;
        this.points = points;
        this.budget = budget;
        this.hasTitle = hasTitle;
    }

    public String getName() {
        return name;
    }

    public String getLeague() {
        return league;
    }

    public int getPoints() {
        return points;
    }

    public double getBudget() {
        return budget;
    }

    public boolean getHasTitle() {
        return hasTitle;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setLeague(String league) {
        this.league = league;
    }

    public void setPoints(int points) {
        if (points >= 0) {
            this.points = points;
        }
    }

    public void setBudget(double budget) {
        if (budget >= 0) {
            this.budget = budget;
        }
    }

    public void setHasTitle(boolean hasTitle) {
        this.hasTitle = hasTitle;
    }

    public boolean canAfford(double fee) {
        if (budget >= fee) {
            return true;
        }
        return false;
    }

    public void addPoints(int earned) {
        if (earned > 0) {
            this.points += earned;
        }
    }
}
