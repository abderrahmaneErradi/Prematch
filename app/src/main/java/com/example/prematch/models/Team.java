package com.example.prematch.models;

/**
 * One Premier League team with its (mock) league statistics.
 * Played, points and goal difference are CALCULATED so the numbers can never contradict each other.
 */
public class Team {

    private final int position;        // current league position (1 = top)
    private final String name;         // e.g. "Man City"
    private final String shortName;    // 3-letter code, e.g. "MCI"
    private final String stadium;
    private final int logoResId;       // drawable resource of the team badge
    private final int wins;
    private final int draws;
    private final int losses;
    private final int goalsFor;
    private final int goalsAgainst;
    private final String recentForm;   // last 5 matches, oldest first, e.g. "WWDLW"

    public Team(int position, String name, String shortName, String stadium, int logoResId,
                int wins, int draws, int losses, int goalsFor, int goalsAgainst, String recentForm) {
        this.position = position;
        this.name = name;
        this.shortName = shortName;
        this.stadium = stadium;
        this.logoResId = logoResId;
        this.wins = wins;
        this.draws = draws;
        this.losses = losses;
        this.goalsFor = goalsFor;
        this.goalsAgainst = goalsAgainst;
        this.recentForm = recentForm;
    }

    public int getPosition() { return position; }
    public String getName() { return name; }
    public String getShortName() { return shortName; }
    public String getStadium() { return stadium; }
    public int getLogoResId() { return logoResId; }
    public int getWins() { return wins; }
    public int getDraws() { return draws; }
    public int getLosses() { return losses; }
    public int getGoalsFor() { return goalsFor; }
    public int getGoalsAgainst() { return goalsAgainst; }
    public String getRecentForm() { return recentForm; }

    public int getPlayed() { return wins + draws + losses; }

    public int getPoints() { return wins * 3 + draws; }

    public int getGoalDifference() { return goalsFor - goalsAgainst; }

    /** Points earned in the last 5 matches (win = 3, draw = 1, loss = 0). */
    public int getFormPoints() {
        int points = 0;
        for (int i = 0; i < recentForm.length(); i++) {
            char result = recentForm.charAt(i);
            if (result == 'W') {
                points += 3;
            } else if (result == 'D') {
                points += 1;
            }
        }
        return points;
    }

    @Override
    public String toString() {
        return name;
    }
}
