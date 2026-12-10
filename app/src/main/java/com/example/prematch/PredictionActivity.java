package com.example.prematch;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RadioGroup;
import android.widget.RadioButton;
import android.widget.TextView;
import android.widget.Toast;

import com.example.prematch.data.MatchData;
import com.example.prematch.data.MockPredictionData;
import com.example.prematch.data.TeamData;
import com.example.prematch.models.Match;
import com.example.prematch.models.Prediction;
import com.example.prematch.models.Team;

/**
 * SCREEN 3 - PREDICTION
 * Receives a match through Intent extras, shows the probabilities, a small analysis,
 * and lets the user pick their own prediction.
 *
 * If the screen is opened from the bottom navigation (no extras), the featured match is used.
 */
public class PredictionActivity extends Activity {

    // Keys used to pass the match between screens (Intent extras).
    public static final String EXTRA_HOME_TEAM = "home_team";
    public static final String EXTRA_AWAY_TEAM = "away_team";
    public static final String EXTRA_DATE = "match_date";
    public static final String EXTRA_TIME = "match_time";

    private Team homeTeam;
    private Team awayTeam;
    private String matchDate;
    private String matchTime;
    private Prediction prediction;

    /** Builds the Intent that opens this screen for a given match (used by Home, Fixtures, TeamDetails). */
    public static Intent createIntent(Context context, Match match) {
        Intent intent = new Intent(context, PredictionActivity.class);
        intent.putExtra(EXTRA_HOME_TEAM, match.getHomeTeam());
        intent.putExtra(EXTRA_AWAY_TEAM, match.getAwayTeam());
        intent.putExtra(EXTRA_DATE, match.getDate());
        intent.putExtra(EXTRA_TIME, match.getTime());
        return intent;
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_prediction);

        readMatchFromIntent();
        // Ask the (mock) prediction source. A real ML model can replace it later.
        prediction = MockPredictionData.getPrediction(homeTeam, awayTeam);

        showMatchHeader();
        showProbabilities();
        showAnalysis();
        setupUserPrediction();

        NavigationHelper.setupBottomNav(this, NavigationHelper.TAB_PREDICTIONS);
    }

    /** Reads the extras; falls back to the featured match if something is missing. */
    private void readMatchFromIntent() {
        Intent intent = getIntent();
        String homeName = intent.getStringExtra(EXTRA_HOME_TEAM);
        String awayName = intent.getStringExtra(EXTRA_AWAY_TEAM);
        matchDate = intent.getStringExtra(EXTRA_DATE);
        matchTime = intent.getStringExtra(EXTRA_TIME);

        homeTeam = TeamData.getTeamByName(homeName);
        awayTeam = TeamData.getTeamByName(awayName);

        if (homeTeam == null || awayTeam == null || matchDate == null || matchTime == null) {
            Match fallback = MatchData.getFeaturedMatch();
            homeTeam = TeamData.getTeamByName(fallback.getHomeTeam());
            awayTeam = TeamData.getTeamByName(fallback.getAwayTeam());
            matchDate = fallback.getDate();
            matchTime = fallback.getTime();
        }
    }

    private void showMatchHeader() {
        ((ImageView) findViewById(R.id.iv_home_logo)).setImageResource(homeTeam.getLogoResId());
        ((ImageView) findViewById(R.id.iv_away_logo)).setImageResource(awayTeam.getLogoResId());
        ((TextView) findViewById(R.id.tv_home_name)).setText(homeTeam.getName());
        ((TextView) findViewById(R.id.tv_away_name)).setText(awayTeam.getName());
        ((TextView) findViewById(R.id.tv_match_date)).setText(matchDate);
        ((TextView) findViewById(R.id.tv_match_time)).setText(matchTime);
        ((TextView) findViewById(R.id.tv_match_venue)).setText(homeTeam.getStadium());
    }

    private void showProbabilities() {
        int home = prediction.getHomeWinPercent();
        int draw = prediction.getDrawPercent();
        int away = prediction.getAwayWinPercent();

        ((TextView) findViewById(R.id.tv_percent_home)).setText(home + "%");
        ((TextView) findViewById(R.id.tv_percent_draw)).setText(draw + "%");
        ((TextView) findViewById(R.id.tv_percent_away)).setText(away + "%");
        ((TextView) findViewById(R.id.tv_outcome_home)).setText(homeTeam.getName());
        ((TextView) findViewById(R.id.tv_outcome_away)).setText(awayTeam.getName());

        // The bar is split in 3 parts. The layout "weight" of each part is its percentage.
        setBarWeight(findViewById(R.id.bar_home), home);
        setBarWeight(findViewById(R.id.bar_draw), draw);
        setBarWeight(findViewById(R.id.bar_away), away);

        // Highlight the most probable outcome.
        int best = prediction.getMostLikelyOutcome();
        View cardHome = findViewById(R.id.card_home);
        View cardDraw = findViewById(R.id.card_draw);
        View cardAway = findViewById(R.id.card_away);
        cardHome.setBackgroundResource(best == Prediction.HOME_WIN ? R.drawable.bg_outcome_best : R.drawable.bg_outcome);
        cardDraw.setBackgroundResource(best == Prediction.DRAW ? R.drawable.bg_outcome_best : R.drawable.bg_outcome);
        cardAway.setBackgroundResource(best == Prediction.AWAY_WIN ? R.drawable.bg_outcome_best : R.drawable.bg_outcome);

        String bestName;
        if (best == Prediction.HOME_WIN) {
            bestName = homeTeam.getName() + " win";
        } else if (best == Prediction.AWAY_WIN) {
            bestName = awayTeam.getName() + " win";
        } else {
            bestName = "Draw";
        }
        ((TextView) findViewById(R.id.tv_most_likely))
                .setText("Most likely: " + bestName + " (" + prediction.getPercentFor(best) + "%)");
    }

    private void setBarWeight(View bar, int weight) {
        LinearLayout.LayoutParams params = (LinearLayout.LayoutParams) bar.getLayoutParams();
        params.weight = weight;
        bar.setLayoutParams(params);
    }

    /** Fills the analysis section: one row per statistic. */
    private void showAnalysis() {
        ((TextView) findViewById(R.id.tv_analysis_home)).setText(homeTeam.getShortName());
        ((TextView) findViewById(R.id.tv_analysis_away)).setText(awayTeam.getShortName());

        LinearLayout container = findViewById(R.id.container_analysis);
        LayoutInflater inflater = LayoutInflater.from(this);
        for (String[] statRow : prediction.getStatRows()) {
            View row = inflater.inflate(R.layout.item_stat_row, container, false);
            ((TextView) row.findViewById(R.id.tv_stat_label)).setText(statRow[0]);
            ((TextView) row.findViewById(R.id.tv_stat_home)).setText(statRow[1]);
            ((TextView) row.findViewById(R.id.tv_stat_away)).setText(statRow[2]);
            container.addView(row);
        }
    }

    /** RadioButtons for the user's own guess + confirm button with validation and Toast. */
    private void setupUserPrediction() {
        final RadioGroup radioGroup = findViewById(R.id.radio_group_prediction);
        RadioButton homeButton = findViewById(R.id.rb_home_win);
        RadioButton drawButton = findViewById(R.id.rb_draw);
        RadioButton awayButton = findViewById(R.id.rb_away_win);
        Button confirmButton = findViewById(R.id.btn_confirm_prediction);

        homeButton.setText(homeTeam.getName() + " win");
        drawButton.setText("Draw");
        awayButton.setText(awayTeam.getName() + " win");

        confirmButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                int checkedId = radioGroup.getCheckedRadioButtonId();

                // Validation: the user must choose something.
                if (checkedId == -1) {
                    Toast.makeText(PredictionActivity.this,
                            "Please choose an outcome first", Toast.LENGTH_SHORT).show();
                    return;
                }

                String choice;
                if (checkedId == R.id.rb_home_win) {
                    choice = homeTeam.getName() + " win";
                } else if (checkedId == R.id.rb_away_win) {
                    choice = awayTeam.getName() + " win";
                } else {
                    choice = "Draw";
                }
                Toast.makeText(PredictionActivity.this,
                        "Prediction confirmed: " + choice, Toast.LENGTH_LONG).show();
            }
        });
    }
}
