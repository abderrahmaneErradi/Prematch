package com.example.prematch.data;

import com.example.prematch.models.Prediction;
import com.example.prematch.models.Team;

import java.util.Locale;

/**
 * MOCK prediction source.
 *
 * >>> FUTURE MACHINE LEARNING: replace the body of getPrediction(...) with a call to the real model
 * >>> (or load its results) and return a Prediction. No Activity or layout needs to change.
 *
 * For now the numbers come from a simple formula based on the static league table,
 * so they are always the same for the same match and look realistic.
 */
public class MockPredictionData {

    public static Prediction getPrediction(Team home, Team away) {
        // 1) Team strength = points + half of goal difference. The home side gets +4 (home advantage).
        double homeStrength = home.getPoints() + home.getGoalDifference() * 0.5 + 4.0;
        double awayStrength = away.getPoints() + away.getGoalDifference() * 0.5;
        double difference = homeStrength - awayStrength;

        // 2) A draw is less likely when one team is much stronger.
        int draw = (int) Math.round(28.0 - Math.min(12.0, Math.abs(difference) * 0.5));

        // 3) Split the remaining percentage between home and away.
        double homeShare = 1.0 / (1.0 + Math.exp(-difference / 10.0));
        int homeWin = (int) Math.round((100 - draw) * homeShare);
        int awayWin = 100 - draw - homeWin;

        Prediction prediction = new Prediction(homeWin, draw, awayWin);

        // 4) Simple analysis rows shown on the Prediction screen.
        prediction.addStatRow("League position",
                "#" + home.getPosition(), "#" + away.getPosition());
        prediction.addStatRow("Points",
                String.valueOf(home.getPoints()), String.valueOf(away.getPoints()));
        prediction.addStatRow("Goals scored / game",
                perGame(home.getGoalsFor(), home.getPlayed()),
                perGame(away.getGoalsFor(), away.getPlayed()));
        prediction.addStatRow("Goals conceded / game",
                perGame(home.getGoalsAgainst(), home.getPlayed()),
                perGame(away.getGoalsAgainst(), away.getPlayed()));
        prediction.addStatRow("Goal difference",
                signed(home.getGoalDifference()), signed(away.getGoalDifference()));
        prediction.addStatRow("Form points (last 5)",
                String.valueOf(home.getFormPoints()), String.valueOf(away.getFormPoints()));
        return prediction;
    }

    private static String perGame(int goals, int played) {
        return String.format(Locale.US, "%.2f", (double) goals / played);
    }

    private static String signed(int number) {
        return number > 0 ? "+" + number : String.valueOf(number);
    }
}
