package com.example.prematch.data;

import com.example.prematch.models.Match;

import java.util.ArrayList;
import java.util.List;

/**
 * Static (mock) fixtures for matchdays 13 and 14.
 * The FIRST match of the list is the "featured match" shown on the Home screen.
 *
 * Match(matchday, homeTeam, awayTeam, date, kickoffTime)
 */
public class MatchData {

    public static final int CURRENT_MATCHDAY = 13;
    public static final String CURRENT_MATCHDAY_DATES = "28 \u2013 29 Nov 2026";

    private static final List<Match> MATCHES = new ArrayList<>();

    static {
        MATCHES.add(new Match(13, "Arsenal", "Man City", "Sat 28 Nov", "17:30"));
        MATCHES.add(new Match(13, "Liverpool", "Newcastle", "Sat 28 Nov", "12:30"));
        MATCHES.add(new Match(13, "Chelsea", "Tottenham", "Sun 29 Nov", "16:30"));
        MATCHES.add(new Match(13, "Aston Villa", "Man United", "Sun 29 Nov", "14:00"));
        MATCHES.add(new Match(13, "Brighton", "Brentford", "Sat 28 Nov", "15:00"));
        MATCHES.add(new Match(13, "Crystal Palace", "Fulham", "Sat 28 Nov", "15:00"));
        MATCHES.add(new Match(13, "Bournemouth", "Everton", "Sat 28 Nov", "15:00"));
        MATCHES.add(new Match(13, "Nottingham Forest", "Coventry", "Sat 28 Nov", "15:00"));
        MATCHES.add(new Match(13, "Leeds", "Sunderland", "Sun 29 Nov", "14:00"));
        MATCHES.add(new Match(13, "Hull", "Ipswich", "Sat 28 Nov", "15:00"));
        MATCHES.add(new Match(14, "Man City", "Liverpool", "Sat 5 Dec", "17:30"));
        MATCHES.add(new Match(14, "Newcastle", "Arsenal", "Sun 6 Dec", "16:30"));
        MATCHES.add(new Match(14, "Tottenham", "Aston Villa", "Sat 5 Dec", "12:30"));
        MATCHES.add(new Match(14, "Man United", "Chelsea", "Sun 6 Dec", "14:00"));
        MATCHES.add(new Match(14, "Brentford", "Crystal Palace", "Sat 5 Dec", "15:00"));
        MATCHES.add(new Match(14, "Fulham", "Bournemouth", "Sat 5 Dec", "15:00"));
        MATCHES.add(new Match(14, "Everton", "Brighton", "Sat 5 Dec", "15:00"));
        MATCHES.add(new Match(14, "Coventry", "Leeds", "Sun 6 Dec", "14:00"));
        MATCHES.add(new Match(14, "Sunderland", "Hull", "Sat 5 Dec", "15:00"));
        MATCHES.add(new Match(14, "Ipswich", "Nottingham Forest", "Sat 5 Dec", "15:00"));
    }

    public static List<Match> getAllMatches() {
        return new ArrayList<>(MATCHES);
    }

    public static List<Match> getMatchesForMatchday(int matchday) {
        List<Match> results = new ArrayList<>();
        for (Match match : MATCHES) {
            if (match.getMatchday() == matchday) {
                results.add(match);
            }
        }
        return results;
    }

    /** The big match shown at the top of the Home screen. */
    public static Match getFeaturedMatch() {
        return MATCHES.get(0);
    }

    /** The next fixtures of the current matchday (the featured match is not included). */
    public static List<Match> getUpcomingMatches(int count) {
        List<Match> currentMatchday = getMatchesForMatchday(CURRENT_MATCHDAY);
        List<Match> results = new ArrayList<>();
        // start at index 1 to skip the featured match
        for (int i = 1; i < currentMatchday.size() && results.size() < count; i++) {
            results.add(currentMatchday.get(i));
        }
        return results;
    }

    /** First scheduled match that involves the given team (home or away). Null if none. */
    public static Match getNextMatchForTeam(String teamName) {
        for (Match match : MATCHES) {
            if (match.getHomeTeam().equalsIgnoreCase(teamName)
                    || match.getAwayTeam().equalsIgnoreCase(teamName)) {
                return match;
            }
        }
        return null;
    }

    /** Matches where the HOME or AWAY team name contains the text. An empty text returns every match. */
    public static List<Match> searchMatches(String query) {
        String text = query == null ? "" : query.trim().toLowerCase();
        List<Match> results = new ArrayList<>();
        for (Match match : MATCHES) {
            if (text.isEmpty()
                    || match.getHomeTeam().toLowerCase().contains(text)
                    || match.getAwayTeam().toLowerCase().contains(text)) {
                results.add(match);
            }
        }
        return results;
    }
}
