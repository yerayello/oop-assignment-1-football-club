package footballclub;

public class Player {
    private String name;
    private int age;
    private int goals;
    private boolean injured;
    private static int playerCount = 0;

    public Player() {
        this("Unknown", 18, 0, false);
    }

    public Player(String name, int age, int goals, boolean injured) {
        this.name = name;
        this.age = 18;
        setAge(age);
        setGoals(goals);
        this.injured = injured;
        playerCount++;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        if (age >= 16 && age <= 60) {
            this.age = age;
        }
    }

    public int getGoals() {
        return goals;
    }

    public void setGoals(int goals) {
        if (goals >= 0) {
            this.goals = goals;
        }
    }

    public boolean getInjured() {
        return injured;
    }

    public void setInjured(boolean injured) {
        this.injured = injured;
    }

    public boolean canPlay() {
        return !injured;
    }

    public void scoreGoal() {
        if (canPlay()) {
            goals++;
        }
    }

    public static int getPlayerCount() {
        return playerCount;
    }
}
