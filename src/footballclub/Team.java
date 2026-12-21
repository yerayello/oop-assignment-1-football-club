package footballclub;

public class Team {
    private String name;
    private int wins;
    private int draws;
    private int losses;

    public Team() {
        this("Unknown", 0, 0, 0);
    }

    public Team(String name, int wins, int draws, int losses) {
        this.name = name;
        setWins(wins);
        setDraws(draws);
        setLosses(losses);
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getWins() {
        return wins;
    }

    public void setWins(int wins) {
        if (wins >= 0) {
            this.wins = wins;
        }
    }

    public int getDraws() {
        return draws;
    }

    public void setDraws(int draws) {
        if (draws >= 0) {
            this.draws = draws;
        }
    }

    public int getLosses() {
        return losses;
    }

    public void setLosses(int losses) {
        if (losses >= 0) {
            this.losses = losses;
        }
    }

    public int calculatePoints() {
        return wins * 3 + draws;
    }

    public void recordMatch(int goalsFor, int goalsAgainst) {
        if (goalsFor < 0 || goalsAgainst < 0) {
            return;
        }

        if (goalsFor > goalsAgainst) {
            wins++;
        } else if (goalsFor == goalsAgainst) {
            draws++;
        } else {
            losses++;
        }
    }
}
