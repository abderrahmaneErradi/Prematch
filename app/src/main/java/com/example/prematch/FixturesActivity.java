package com.example.prematch;

import android.app.Activity;
import android.content.Context;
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

import com.example.prematch.data.MatchData;
import com.example.prematch.data.TeamData;
import com.example.prematch.models.Match;
import com.example.prematch.models.Team;

import java.util.ArrayList;
import java.util.List;

/**
 * SCREEN 2 - FIXTURES
 * ListView + ArrayAdapter of all matches, with a search field (home or away team).
 * Tapping a match opens PredictionActivity.
 */
public class FixturesActivity extends Activity {

    private MatchAdapter adapter;
    private TextView countText;
    private TextView noResultsText;
    private ListView listView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_fixtures);

        EditText searchField = findViewById(R.id.et_search_fixtures);
        listView = findViewById(R.id.list_fixtures);
        countText = findViewById(R.id.tv_fixtures_count);
        noResultsText = findViewById(R.id.tv_no_fixtures);

        adapter = new MatchAdapter(this, new ArrayList<Match>());
        listView.setAdapter(adapter);
        showMatches(MatchData.getAllMatches());

        // Search: every time the text changes, filter the list.
        searchField.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                showMatches(MatchData.searchMatches(s.toString()));
            }

            @Override
            public void afterTextChanged(Editable s) {
            }
        });

        // Tap a match -> open the prediction screen with that match's data.
        listView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                Match selectedMatch = adapter.getItem(position);
                startActivity(PredictionActivity.createIntent(FixturesActivity.this, selectedMatch));
            }
        });

        NavigationHelper.setupBottomNav(this, NavigationHelper.TAB_FIXTURES);
    }

    /** Replaces the list content and updates the counter / empty message. */
    private void showMatches(List<Match> matches) {
        adapter.clear();
        adapter.addAll(matches);
        adapter.notifyDataSetChanged();

        countText.setText(matches.size() + (matches.size() == 1 ? " match" : " matches"));
        if (matches.isEmpty()) {
            noResultsText.setVisibility(View.VISIBLE);
            listView.setVisibility(View.GONE);
        } else {
            noResultsText.setVisibility(View.GONE);
            listView.setVisibility(View.VISIBLE);
        }
    }

    /** ArrayAdapter that draws each Match with the custom row layout item_fixture.xml. */
    private static class MatchAdapter extends ArrayAdapter<Match> {

        MatchAdapter(Context context, List<Match> matches) {
            super(context, 0, matches);
        }

        @Override
        public View getView(int position, View convertView, ViewGroup parent) {
            View row = convertView;
            if (row == null) {
                row = LayoutInflater.from(getContext()).inflate(R.layout.item_fixture, parent, false);
            }

            Match match = getItem(position);
            Team home = TeamData.getTeamByName(match.getHomeTeam());
            Team away = TeamData.getTeamByName(match.getAwayTeam());

            ((TextView) row.findViewById(R.id.tv_fixture_time)).setText(match.getTime());
            ((TextView) row.findViewById(R.id.tv_fixture_date)).setText(match.getDate());
            ((TextView) row.findViewById(R.id.tv_fixture_home)).setText(home.getName());
            ((TextView) row.findViewById(R.id.tv_fixture_away)).setText(away.getName());
            ((ImageView) row.findViewById(R.id.iv_fixture_home)).setImageResource(home.getLogoResId());
            ((ImageView) row.findViewById(R.id.iv_fixture_away)).setImageResource(away.getLogoResId());
            ((TextView) row.findViewById(R.id.tv_fixture_info))
                    .setText("Matchday " + match.getMatchday() + " \u00b7 " + home.getStadium());
            return row;
        }
    }
}
