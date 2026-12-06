# PREMATCH - Premier League match prediction & statistics (Android, Java)

Dark "football meets data laboratory" UI. 100% offline. Uses ONLY the Android SDK
(Activities, Intents, TextView, EditText, ImageView, CheckBox, RadioButton/RadioGroup,
ListView + ArrayAdapter, LinearLayout, ScrollView, Toast, SharedPreferences). No libraries.

> All statistics and fixtures are MOCK (static). Team logos are the 2026-27 FootyLogos pack
> (https://www.footylogos.com/), resized to 256 px. Club marks belong to their owners; credit FootyLogos.com.

## 1. Setup and running
1. Install Android Studio (a recent version, which includes JDK 17).
2. `File > Open...` and select the `Prematch` folder (the one containing `settings.gradle`).
3. Wait for "Gradle sync". If Android Studio proposes to upgrade the Android Gradle Plugin, accept.
   If it asks for the SDK, install "Android 14 (API 34)" in SDK Manager.
4. Create/choose an emulator (API 24 or higher) or plug in a phone, then press the green **Run** button.

Package: `com.example.prematch` | minSdk 24 | compileSdk 34 | Java 8

## 2. Project structure
```
app/src/main/java/com/example/prematch
|- MainActivity.java            Home / dashboard
|- FixturesActivity.java        Fixtures list + search
|- PredictionActivity.java      Prediction screen
|- TeamsActivity.java           Teams list + search
|- TeamDetailsActivity.java     Team statistics
|- FavoritesActivity.java       Favorite teams (CheckBoxes)
|- NavigationHelper.java        Bottom navigation (shared)
|- models/  Team.java  Match.java  Prediction.java
|- data/    TeamData.java  MatchData.java  MockPredictionData.java
app/src/main/res
|- layout/    activity_*.xml, item_*.xml, view_bottom_nav.xml
|- drawable/  shapes & selectors (cards, pitch, buttons, form circles)
|- drawable-nodpi/  logo_ars.png ... logo_tot.png (20 team logos)
|- mipmap-anydpi/ic_launcher.xml
|- values/    colors.xml  strings.xml  styles.xml
```

## 3. The 5 screens
| Screen | What it does |
|---|---|
| **Home** (`MainActivity`) | PREMATCH brand, big matchday number, featured match card (pitch drawing, logos, mini probabilities), 4 upcoming fixtures, 3 latest predictions, link to Fixtures. |
| **Fixtures** (`FixturesActivity`) | ListView + `ArrayAdapter<Match>` with a custom row. `EditText` filters by home OR away team while typing. Tap a match -> Prediction (Intent extras: home, away, date, time). |
| **Prediction** (`PredictionActivity`) | Logos, date, time, venue; Home/Draw/Away probabilities with a split bar; the most probable outcome is highlighted; analysis table; RadioButtons for the user's pick; Toast confirmation (+ validation if nothing chosen). Opened from the nav bar it shows the featured match. |
| **Teams** (`TeamsActivity`) | ListView of 20 teams in table order with logo, points, W/D/L, GD; search field. Tap -> TeamDetails (extra: team name). |
| **Team details** (`TeamDetailsActivity`) | Position, points, W/D/L, goals scored/conceded/difference, last-5 form circles, next match with a "View prediction" button. |
| **Favorites** (`FavoritesActivity`) | 20 CheckBoxes, live counter + names, Confirm (saved with SharedPreferences, validated) and Clear. |

### Machine-learning integration later
Only `data/MockPredictionData.getPrediction(Team home, Team away)` produces probabilities.
Replace its body with the real model's output and return the same `Prediction` object.
No layout or Activity needs to change.

### Intent extras (the "contract" between screens)
`PredictionActivity.EXTRA_HOME_TEAM`, `EXTRA_AWAY_TEAM`, `EXTRA_DATE`, `EXTRA_TIME` - always build the
Intent with `PredictionActivity.createIntent(context, match)`.
`TeamDetailsActivity.EXTRA_TEAM_NAME` - team name.

## 4. Who works on what
Shared files (`models/`, `data/`, `colors.xml`, `styles.xml`, drawables, `view_bottom_nav.xml`,
`NavigationHelper.java`) are already complete: treat them as a contract and agree before changing them.
Each member owns their files below, so merge conflicts should be rare.

**Member 1 - Home + design system**
`MainActivity.java`, `activity_main.xml`, `item_fixture_compact.xml`, `item_prediction_row.xml`,
`NavigationHelper.java`, `view_bottom_nav.xml`, `values/colors.xml`, `values/styles.xml`,
`bg_pitch.xml`, `bg_card.xml`, `bg_nav.xml`, `nav_active_bg.xml`, `bg_button_*.xml`, `ic_launcher.xml`

**Member 2 - Fixtures + match data**
`FixturesActivity.java`, `activity_fixtures.xml`, `item_fixture.xml`, `models/Match.java`,
`data/MatchData.java`, `bg_search.xml`, `bg_row_selector.xml`

**Member 3 - Predictions (and the future ML hook)**
`PredictionActivity.java`, `activity_prediction.xml`, `item_stat_row.xml`, `models/Prediction.java`,
`data/MockPredictionData.java`, `bg_outcome.xml`, `bg_outcome_best.xml`

**Member 4 - Teams and statistics**
`TeamsActivity.java`, `TeamDetailsActivity.java`, `activity_teams.xml`, `activity_team_details.xml`,
`item_team.xml`, `models/Team.java`, `data/TeamData.java`, `drawable-nodpi/logo_*.png`, `bg_form_*.xml`, `bg_pill_filled.xml`

**Member 5 - Favorites + project/QA**
`FavoritesActivity.java`, `activity_favorites.xml`, `item_favorite_team.xml`, `AndroidManifest.xml`,
`build.gradle` files, `strings.xml`, this README, and running the full testing checklist.

## 5. Testing checklist
**Navigation**
- [ ] App opens on Home. Every bottom-nav tab (Home, Fixtures, Predict, Teams, Favs) opens the right screen and highlights its tab.
- [ ] Home: "SEE ALL" opens Fixtures; featured button, each upcoming row and each latest-prediction row open Prediction for THAT match.
- [ ] Back button returns to the previous screen without crashing.

**Fixtures**
- [ ] 20 matches listed; typing "ars" shows only Arsenal matches (home or away); "zzz" shows "No matches found"; clearing the text restores all.
- [ ] Tapping a match opens Prediction with the same teams, date and time.

**Prediction**
- [ ] Logos, names, date, time, stadium are correct. The three percentages add up to 100.
- [ ] Only the highest probability card has the lime border; the "Most likely" line matches it.
- [ ] Confirm with nothing selected -> Toast "Please choose an outcome first". Select an option, Confirm -> confirmation Toast.
- [ ] Opening Predict from the nav bar shows Arsenal vs Man City.

**Teams**
- [ ] 20 teams in table order; search "man" shows Man City and Man United; tap opens details of the right team.
- [ ] Details: W + D + L = matches played; points = 3 x W + D; goal difference is correct; 5 form circles with W/D/L colours; "View prediction" works; "ALL TEAMS" and the Teams tab go back.

**Favorites**
- [ ] Ticking boxes (or tapping a row) updates the counter and names live.
- [ ] Confirm with 0 teams -> warning Toast. Confirm with teams -> saved Toast; close and reopen the app: selections are restored.
- [ ] Clear unticks everything and resets the counter.

**Visual**
- [ ] Dark theme everywhere, no text cut off, screens scroll correctly on a small phone (5") and in landscape.
