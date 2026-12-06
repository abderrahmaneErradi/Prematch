package com.example.prematch.data;

import com.example.prematch.R;
import com.example.prematch.models.Team;

import java.util.ArrayList;
import java.util.List;

/**
 * Static (mock) data for the 20 Premier League teams, listed in league-table order.
 * Each team after 12 matches. Edit the numbers here to change any screen of the app.
 *
 * Team(position, name, code, stadium, badge, wins, draws, losses, goalsFor, goalsAgainst, last5Form)
 */
public class TeamData {

    private static final List<Team> TEAMS = new ArrayList<>();

    static {
        TEAMS.add(new Team(1, "Arsenal", "ARS", "Emirates Stadium", R.drawable.logo_ars, 9, 2, 1, 24, 8, "WWDWW"));
        TEAMS.add(new Team(2, "Man City", "MCI", "Etihad Stadium", R.drawable.logo_mci, 8, 2, 2, 27, 11, "WWLWW"));
        TEAMS.add(new Team(3, "Liverpool", "LIV", "Anfield", R.drawable.logo_liv, 7, 3, 2, 22, 13, "WDWWL"));
        TEAMS.add(new Team(4, "Chelsea", "CHE", "Stamford Bridge", R.drawable.logo_che, 7, 2, 3, 23, 14, "WLWWD"));
        TEAMS.add(new Team(5, "Newcastle", "NEW", "St James' Park", R.drawable.logo_new, 6, 4, 2, 20, 12, "DWWDL"));
        TEAMS.add(new Team(6, "Aston Villa", "AVL", "Villa Park", R.drawable.logo_avl, 6, 3, 3, 19, 14, "WWDLW"));
        TEAMS.add(new Team(7, "Tottenham", "TOT", "Tottenham Hotspur Stadium", R.drawable.logo_tot, 6, 2, 4, 21, 16, "LWWDL"));
        TEAMS.add(new Team(8, "Brighton", "BHA", "Amex Stadium", R.drawable.logo_bha, 5, 4, 3, 19, 16, "DDWLW"));
        TEAMS.add(new Team(9, "Man United", "MUN", "Old Trafford", R.drawable.logo_mun, 5, 3, 4, 20, 19, "WLDWL"));
        TEAMS.add(new Team(10, "Brentford", "BRE", "Gtech Community Stadium", R.drawable.logo_bre, 5, 2, 5, 19, 18, "LWLWW"));
        TEAMS.add(new Team(11, "Crystal Palace", "CRY", "Selhurst Park", R.drawable.logo_cry, 4, 4, 4, 15, 15, "DDLWD"));
        TEAMS.add(new Team(12, "Fulham", "FUL", "Craven Cottage", R.drawable.logo_ful, 4, 3, 5, 16, 18, "WLDLW"));
        TEAMS.add(new Team(13, "Bournemouth", "BOU", "Vitality Stadium", R.drawable.logo_bou, 4, 3, 5, 17, 20, "LWLDL"));
        TEAMS.add(new Team(14, "Everton", "EVE", "Hill Dickinson Stadium", R.drawable.logo_eve, 3, 5, 4, 11, 14, "DDLWD"));
        TEAMS.add(new Team(15, "Nottingham Forest", "NFO", "City Ground", R.drawable.logo_nfo, 3, 4, 5, 12, 17, "LDLWL"));
        TEAMS.add(new Team(16, "Coventry", "COV", "Coventry Building Society Arena", R.drawable.logo_cov, 3, 3, 6, 14, 22, "LLDWL"));
        TEAMS.add(new Team(17, "Leeds", "LEE", "Elland Road", R.drawable.logo_lee, 2, 5, 5, 12, 19, "DLDLL"));
        TEAMS.add(new Team(18, "Sunderland", "SUN", "Stadium of Light", R.drawable.logo_sun, 2, 4, 6, 10, 22, "LDLWL"));
        TEAMS.add(new Team(19, "Hull", "HUL", "MKM Stadium", R.drawable.logo_hul, 2, 2, 8, 9, 25, "LLDLL"));
        TEAMS.add(new Team(20, "Ipswich", "IPS", "Portman Road", R.drawable.logo_ips, 1, 4, 7, 8, 25, "LLDLD"));
    }

    /** All teams, ordered by league position. */
    public static List<Team> getAllTeams() {
        return new ArrayList<>(TEAMS);
    }

    /** Finds a team by its exact name (ignoring upper/lower case). Returns null if not found. */
    public static Team getTeamByName(String name) {
        if (name == null) {
            return null;
        }
        for (Team team : TEAMS) {
            if (team.getName().equalsIgnoreCase(name)) {
                return team;
            }
        }
        return null;
    }

    /** Teams whose name or 3-letter code contains the text. An empty text returns every team. */
    public static List<Team> searchTeams(String query) {
        String text = query == null ? "" : query.trim().toLowerCase();
        List<Team> results = new ArrayList<>();
        for (Team team : TEAMS) {
            if (text.isEmpty()
                    || team.getName().toLowerCase().contains(text)
                    || team.getShortName().toLowerCase().contains(text)) {
                results.add(team);
            }
        }
        return results;
    }
}
