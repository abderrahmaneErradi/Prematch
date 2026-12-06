package com.example.prematch;

import android.app.Activity;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import com.example.prematch.data.TeamData;
import com.example.prematch.models.Team;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * SCREEN 5 - FAVORITES
 * One CheckBox per team. Shows how many teams are selected and which ones.
 * "Confirm" saves the choice with SharedPreferences, "Clear" removes it.
 */
public class FavoritesActivity extends Activity {

    private static final String PREFS_NAME = "prematch_prefs";
    private static final String KEY_FAVORITES = "favorite_teams";

    private final List<CheckBox> checkBoxes = new ArrayList<>();
    private TextView countText;
    private TextView namesText;
    private SharedPreferences preferences;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_favorites);

        countText = findViewById(R.id.tv_favorites_count);
        namesText = findViewById(R.id.tv_favorites_names);
        Button confirmButton = findViewById(R.id.btn_confirm_favorites);
        Button clearButton = findViewById(R.id.btn_clear_favorites);
        preferences = getSharedPreferences(PREFS_NAME, MODE_PRIVATE);

        buildTeamList();
        updateSummary();

        confirmButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                confirmSelection();
            }
        });

        clearButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                clearSelection();
            }
        });

        NavigationHelper.setupBottomNav(this, NavigationHelper.TAB_FAVORITES);
    }

    /** Adds one row (logo + name + CheckBox) per team and restores the saved favorites. */
    private void buildTeamList() {
        LinearLayout container = findViewById(R.id.container_favorite_teams);
        LayoutInflater inflater = LayoutInflater.from(this);
        Set<String> savedFavorites = new HashSet<>(
                preferences.getStringSet(KEY_FAVORITES, new HashSet<String>()));

        for (Team team : TeamData.getAllTeams()) {
            View row = inflater.inflate(R.layout.item_favorite_team, container, false);
            ((ImageView) row.findViewById(R.id.iv_fav_logo)).setImageResource(team.getLogoResId());
            ((TextView) row.findViewById(R.id.tv_fav_name)).setText(team.getName());

            final CheckBox checkBox = row.findViewById(R.id.cb_favorite);
            checkBox.setTag(team.getName());   // remember which team this box belongs to
            checkBox.setChecked(savedFavorites.contains(team.getName()));
            checkBox.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
                @Override
                public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                    updateSummary();
                }
            });

            // Tapping anywhere on the row toggles the CheckBox.
            row.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    checkBox.toggle();
                }
            });

            checkBoxes.add(checkBox);
            container.addView(row);
        }
    }

    /** Names of the teams whose CheckBox is currently ticked. */
    private List<String> getSelectedTeamNames() {
        List<String> selected = new ArrayList<>();
        for (CheckBox checkBox : checkBoxes) {
            if (checkBox.isChecked()) {
                selected.add((String) checkBox.getTag());
            }
        }
        return selected;
    }

    /** Updates the counter and the list of selected team names. */
    private void updateSummary() {
        List<String> selected = getSelectedTeamNames();
        countText.setText(String.valueOf(selected.size()));

        if (selected.isEmpty()) {
            namesText.setText("No favorite teams yet");
        } else {
            StringBuilder names = new StringBuilder();
            for (int i = 0; i < selected.size(); i++) {
                if (i > 0) {
                    names.append(", ");
                }
                names.append(selected.get(i));
            }
            namesText.setText(names.toString());
        }
    }

    private void confirmSelection() {
        List<String> selected = getSelectedTeamNames();

        // Basic validation.
        if (selected.isEmpty()) {
            Toast.makeText(this, "Select at least one team first", Toast.LENGTH_SHORT).show();
            return;
        }

        // Save a NEW set (SharedPreferences must not be given a set it already owns).
        preferences.edit().putStringSet(KEY_FAVORITES, new HashSet<>(selected)).apply();
        Toast.makeText(this, selected.size() + " favorite team(s) saved", Toast.LENGTH_SHORT).show();
    }

    private void clearSelection() {
        for (CheckBox checkBox : checkBoxes) {
            checkBox.setChecked(false);
        }
        preferences.edit().remove(KEY_FAVORITES).apply();
        Toast.makeText(this, "Selection cleared", Toast.LENGTH_SHORT).show();
    }
}
