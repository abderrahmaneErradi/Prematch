package com.example.prematch.models;

import java.util.ArrayList;
import java.util.List;

/**
 * The OUTPUT of a prediction model for one match: three probabilities (summing to 100)
 * plus a list of comparison statistics for the analysis section.
 *
 * The UI only reads this class, so the mock generator can later be replaced by a real
 * machine-learning model that returns the same Prediction object.
 */
public class Prediction {

    public static final int HOME_WIN = 0;
    public static final int DRAW = 1;
    public static final int AWAY_WIN = 2;

    private final int homeWinPercent;
    private final int drawPercent;
    private final int awayWinPercent;
    // Each row = { label, homeValue, awayValue }
    private final List<String[]> statRows = new ArrayList<>();

    public Prediction(int homeWinPercent, int drawPercent, int awayWinPercent) {
        this.homeWinPercent = homeWinPercent;
        this.drawPercent = drawPercent;
        this.awayWinPercent = awayWinPercent;
    }

    public void addStatRow(String label, String homeValue, String awayValue) {
        statRows.add(new String[]{label, homeValue, awayValue});
    }

    public int getHomeWinPercent() { return homeWinPercent; }
    public int getDrawPercent() { return drawPercent; }
    public int getAwayWinPercent() { return awayWinPercent; }
    public List<String[]> getStatRows() { return statRows; }

    /** Returns HOME_WIN, DRAW or AWAY_WIN depending on the highest probability. */
    public int getMostLikelyOutcome() {
        if (homeWinPercent >= drawPercent && homeWinPercent >= awayWinPercent) {
            return HOME_WIN;
        }
        if (awayWinPercent >= drawPercent) {
            return AWAY_WIN;
        }
        return DRAW;
    }

    /** Probability (0-100) of the given outcome constant. */
    public int getPercentFor(int outcome) {
        if (outcome == HOME_WIN) {
            return homeWinPercent;
        }
        if (outcome == AWAY_WIN) {
            return awayWinPercent;
        }
        return drawPercent;
    }
}
