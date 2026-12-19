package football;

public class Player {

    private String name;
    private int age;
    private int goals;

    private String position;
    private double marketValue;
    private boolean isInjured;

    private static int playerCount = 0;

    public Player() {
        playerCount++;
    }
    public Player(String name, int age, boolean isInjured,
                  String position, double marketValue, int goals) {
        this.name = name;
        this.age = age;
        this.goals = goals;
        this.position = position;
        this.marketValue = marketValue;
        this.isInjured = isInjured;
        playerCount++;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public int getGoals() {
        return goals;
    }

    public String getPosition() {
        return position;
    }

    public double getMarketValue() {
        return marketValue;
    }

    public boolean isInjured() {
        return isInjured;
    }
    public static int getPlayerCount() {
        return playerCount;
    }
    public void setAge(int age) {
        if (age >= 18 && age <= 50) {
            this.age = age;
        }
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setGoals(int goals) {
        if (goals >= 0) {
            this.goals = goals;
        }
    }

    public void setPosition(String position) {
        this.position = position;
    }

    public void setMarketValue(double marketValue) {
        if (marketValue >= 0) {
            this.marketValue = marketValue;
        }
    }

    public void setInjured(boolean isInjured) {
        this.isInjured = isInjured;
    }

    public void updateSeasonStats(int newAge, int goalsScored,
                                  double newMarketValue) {
        setAge(newAge);
        if (goalsScored > 0) {
            this.goals += goalsScored;
        }
        if (newMarketValue >= 0) {
            this.marketValue = newMarketValue;
        }
    }

    public boolean isAvailableToPlay() {
        return !this.isInjured;
    }
}

