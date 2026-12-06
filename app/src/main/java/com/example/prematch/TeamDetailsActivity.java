package com.example.prematch;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import com.example.prematch.data.MatchData;
import com.example.prematch.data.TeamData;
import com.example.prematch.models.Match;
import com.example.prematch.models.Team;

/**
 * SCREEN 4b - TEAM DETAILS
 * Receives a team name through an Intent extra and shows its statistics and recent form.
 */
public class TeamDetailsActivity extends Activity {

    public static final String EXTRA_TEAM_NAME = "team_name";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_team_details);

        NavigationHelper.setupBottomNav(this, NavigationHelper.TAB_TEAMS);

        // Find the team that was selected.
        String teamName = getIntent().getStringExtra(EXTRA_TEAM_NAME);
        Team team = TeamData.getTeamByName(teamName);
        if (team == null) {
            Toast.makeText(this, "Team not found", Toast.LENGTH_SHORT).show();
            finish();
            return;
        }

        findViewById(R.id.tv_back_to_teams).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                finish();
            }
        });

        showTeamInfo(team);
        showRecentForm(team);
        showNextMatch(team);
    }

    private void showTeamInfo(Team team) {
        ((ImageView) findViewById(R.id.iv_detail_logo)).setImageResource(team.getLogoResId());
        ((TextView) findViewById(R.id.tv_detail_position)).setText("POSITION " + team.getPosition());
        ((TextView) findViewById(R.id.tv_detail_name)).setText(team.getName().toUpperCase());
        ((TextView) findViewById(R.id.tv_detail_stadium)).setText(team.getStadium());
        ((TextView) findViewById(R.id.tv_detail_points)).setText(String.valueOf(team.getPoints()));
        ((TextView) findViewById(R.id.tv_detail_played)).setText(team.getPlayed() + " matches played");
        ((TextView) findViewById(R.id.tv_detail_wins)).setText(String.valueOf(team.getWins()));
        ((TextView) findViewById(R.id.tv_detail_draws)).setText(String.valueOf(team.getDraws()));
        ((TextView) findViewById(R.id.tv_detail_losses)).setText(String.valueOf(team.getLosses()));
        ((TextView) findViewById(R.id.tv_detail_goals_for)).setText(String.valueOf(team.getGoalsFor()));
        ((TextView) findViewById(R.id.tv_detail_goals_against)).setText(String.valueOf(team.getGoalsAgainst()));

        int goalDifference = team.getGoalDifference();
        ((TextView) findViewById(R.id.tv_detail_goal_difference))
                .setText(goalDifference > 0 ? "+" + goalDifference : String.valueOf(goalDifference));
    }

    /** One coloured circle per result: W = green, D = grey, L = red. */
    private void showRecentForm(Team team) {
        int[] formViewIds = {R.id.tv_form_1, R.id.tv_form_2, R.id.tv_form_3, R.id.tv_form_4, R.id.tv_form_5};
        String form = team.getRecentForm();

        for (int i = 0; i < formViewIds.length; i++) {
            TextView circle = findViewById(formViewIds[i]);
            if (i >= form.length()) {
                circle.setVisibility(View.GONE);
                continue;
            }
            char result = form.charAt(i);
            circle.setText(String.valueOf(result));
            if (result == 'W') {
                circle.setBackgroundResource(R.drawable.bg_form_win);
            } else if (result == 'D') {
                circle.setBackgroundResource(R.drawable.bg_form_draw);
            } else {
                circle.setBackgroundResource(R.drawable.bg_form_loss);
            }
        }
    }

    /** Shows the next scheduled match with a shortcut to its prediction. */
    private void showNextMatch(Team team) {
        View nextMatchCard = findViewById(R.id.card_next_match);
        final Match nextMatch = MatchData.getNextMatchForTeam(team.getName());
        if (nextMatch == null) {
            nextMatchCard.setVisibility(View.GONE);
            return;
        }

        ((TextView) findViewById(R.id.tv_detail_next_match)).setText(nextMatch.getTitle());
        ((TextView) findViewById(R.id.tv_detail_next_date))
                .setText(nextMatch.getDate() + " \u00b7 " + nextMatch.getTime());

        Button predictButton = findViewById(R.id.btn_detail_predict);
        predictButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = PredictionActivity.createIntent(TeamDetailsActivity.this, nextMatch);
                startActivity(intent);
            }
        });
    }
}
