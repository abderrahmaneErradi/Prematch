package com.example.prematch;

import android.app.Activity;
import android.content.Intent;
import android.view.View;
import android.widget.TextView;

/**
 * Wires the bottom navigation bar (layout: view_bottom_nav.xml) that every screen includes.
 * Each Activity only needs ONE line in onCreate:
 *     NavigationHelper.setupBottomNav(this, NavigationHelper.TAB_TEAMS);
 */
public class NavigationHelper {

    public static final int TAB_HOME = 0;
    public static final int TAB_FIXTURES = 1;
    public static final int TAB_PREDICTIONS = 2;
    public static final int TAB_TEAMS = 3;
    public static final int TAB_FAVORITES = 4;

    // The 5 navigation buttons, in tab order.
    private static final int[] TAB_VIEW_IDS = {
            R.id.nav_home, R.id.nav_fixtures, R.id.nav_predictions, R.id.nav_teams, R.id.nav_favorites
    };

    // The screen opened by each button, in the same order.
    private static final Class<?>[] TAB_SCREENS = {
            MainActivity.class, FixturesActivity.class, PredictionActivity.class,
            TeamsActivity.class, FavoritesActivity.class
    };

    public static void setupBottomNav(final Activity activity, int activeTab) {
        for (int i = 0; i < TAB_VIEW_IDS.length; i++) {
            TextView tabView = activity.findViewById(TAB_VIEW_IDS[i]);
            final Class<?> targetScreen = TAB_SCREENS[i];

            // Highlight the tab of the current screen.
            if (i == activeTab) {
                tabView.setTextColor(activity.getColor(R.color.primary));
                tabView.setBackgroundResource(R.drawable.nav_active_bg);
            }

            tabView.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    // Do nothing if we are already on that screen.
                    if (activity.getClass() == targetScreen) {
                        return;
                    }
                    Intent intent = new Intent(activity, targetScreen);
                    // If the screen is already open below us, go back to it instead of stacking copies.
                    intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP);
                    activity.startActivity(intent);
                }
            });
        }
    }
}
