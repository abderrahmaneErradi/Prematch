package com.example.prematch.models;

/**
 * One scheduled fixture. Teams are stored by NAME; use TeamData.getTeamByName(...) to get full team data.
 */
public class Match {

    private final int matchday;
    private final String homeTeam;
    private final String awayTeam;
    private final String date;   // e.g. "Sat 28 Nov"
    private final String time;   // e.g. "17:30"

    public Match(int matchday, String homeTeam, String awayTeam, String date, String time) {
        this.matchday = matchday;
        this.homeTeam = homeTeam;
        this.awayTeam = awayTeam;
        this.date = date;
        this.time = time;
    }

    public int getMatchday() { return matchday; }
    public String getHomeTeam() { return homeTeam; }
    public String getAwayTeam() { return awayTeam; }
    public String getDate() { return date; }
    public String getTime() { return time; }

    /** Example: "Arsenal vs Man City" */
    public String getTitle() {
        return homeTeam + " vs " + awayTeam;
    }

    @Override
    public String toString() {
        return getTitle();
    }
}
