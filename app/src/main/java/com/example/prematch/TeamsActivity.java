package com.example.prematch;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.ListView;
import android.widget.TextView;

import com.example.prematch.data.TeamData;
import com.example.prematch.models.Team;

import java.util.ArrayList;
import java.util.List;

/**
 * SCREEN 4a - TEAMS
 * ListView + ArrayAdapter of all teams (league table order) with a search field.
 * Tapping a team opens TeamDetailsActivity.
 */
public class TeamsActivity extends Activity {

    private TeamAdapter adapter;
    private TextView noResultsText;
    private ListView listView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_teams);

        EditText searchField = findViewById(R.id.et_search_teams);
        listView = findViewById(R.id.list_teams);
        noResultsText = findViewById(R.id.tv_no_teams);

        adapter = new TeamAdapter(this, new ArrayList<Team>());
        listView.setAdapter(adapter);
        showTeams(TeamData.getAllTeams());

        searchField.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                showTeams(TeamData.searchTeams(s.toString()));
            }

            @Override
            public void afterTextChanged(Editable s) {
            }
        });

        // Tap a team -> open its details (we only send the team name).
        listView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                Team selectedTeam = adapter.getItem(position);
                Intent intent = new Intent(TeamsActivity.this, TeamDetailsActivity.class);
                intent.putExtra(TeamDetailsActivity.EXTRA_TEAM_NAME, selectedTeam.getName());
                startActivity(intent);
            }
        });

        NavigationHelper.setupBottomNav(this, NavigationHelper.TAB_TEAMS);
    }

    private void showTeams(List<Team> teams) {
        adapter.clear();
        adapter.addAll(teams);
        adapter.notifyDataSetChanged();

        if (teams.isEmpty()) {
            noResultsText.setVisibility(View.VISIBLE);
            listView.setVisibility(View.GONE);
        } else {
            noResultsText.setVisibility(View.GONE);
            listView.setVisibility(View.VISIBLE);
        }
    }

    /** ArrayAdapter that draws each Team with the custom row layout item_team.xml. */
    private static class TeamAdapter extends ArrayAdapter<Team> {

        TeamAdapter(Context context, List<Team> teams) {
            super(context, 0, teams);
        }

        @Override
        public View getView(int position, View convertView, ViewGroup parent) {
            View row = convertView;
            if (row == null) {
                row = LayoutInflater.from(getContext()).inflate(R.layout.item_team, parent, false);
            }

            Team team = getItem(position);
            String goalDifference = team.getGoalDifference() > 0
                    ? "+" + team.getGoalDifference() : String.valueOf(team.getGoalDifference());

            ((TextView) row.findViewById(R.id.tv_team_position)).setText(String.valueOf(team.getPosition()));
            ((ImageView) row.findViewById(R.id.iv_team_logo)).setImageResource(team.getLogoResId());
            ((TextView) row.findViewById(R.id.tv_team_name)).setText(team.getName());
            ((TextView) row.findViewById(R.id.tv_team_record)).setText(
                    "W" + team.getWins() + " D" + team.getDraws() + " L" + team.getLosses()
                            + " \u00b7 GD " + goalDifference);
            ((TextView) row.findViewById(R.id.tv_team_points)).setText(String.valueOf(team.getPoints()));
            return row;
        }
    }
}
