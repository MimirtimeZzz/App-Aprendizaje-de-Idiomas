package com.example.linguapp;

import android.app.Activity;
import android.content.Intent;
import android.view.MenuItem;

/**
 * Centraliza la navegación entre activities a través del menú del toolbar
 * (app:showAsAction definido en res/menu/menu_main.xml).
 *
 * Cada Activity infla menu_main en onCreateOptionsMenu() y delega
 * la selección de un item a handleMenuNavigation().
 */
public class NavigationHelper {

    public static boolean handleMenuNavigation(Activity activity, MenuItem item) {
        int id = item.getItemId();
        Class<?> target = null;

        if (id == R.id.menu_home) {
            target = MainActivity.class;
        } else if (id == R.id.menu_flashcards) {
            target = FlashcardsActivity.class;
        } else if (id == R.id.menu_listening) {
            target = ListeningActivity.class;
        } else if (id == R.id.menu_repetition) {
            target = SpacedRepetitionActivity.class;
        } else if (id == R.id.menu_progress) {
            target = ProgressActivity.class;
        } else if (id == R.id.menu_difficulty) {
            target = DifficultyActivity.class;
        } else if (id == R.id.menu_stats) {
            target = StatsActivity.class;
        }

        if (target != null) {
            // Si ya estamos en esa Activity, no hacemos nada.
            if (!activity.getClass().equals(target)) {
                activity.startActivity(new Intent(activity, target));
            }
            return true;
        }
        return false;
    }
}
