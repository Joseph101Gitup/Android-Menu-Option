package com.example.project_1;

import android.graphics.Color;
import android.graphics.Typeface;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    // Options Menu State
    private boolean isBold = false;
    private boolean isLargeFont = false;
    private int currentBgColor = 0; // 0: Default, 1: Red, 2: Green, 3: Blue

    // UI Component References
    private FrameLayout previewContainer;
    private TextView previewText;
    private TextView statusBgColor;
    private TextView statusBold;
    private TextView statusLargeFont;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        // Apply Window Insets for transparent system bar spacing
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Initialize Toolbar and bind it as action bar
        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);

        // Initialize Views
        previewContainer = findViewById(R.id.preview_container);
        previewText = findViewById(R.id.preview_text);
        statusBgColor = findViewById(R.id.status_bg_color);
        statusBold = findViewById(R.id.status_bold);
        statusLargeFont = findViewById(R.id.status_large_font);
        Button btnOpenMenu = findViewById(R.id.btn_open_menu);

        // Action button to trigger the options menu programmatically
        btnOpenMenu.setOnClickListener(v -> {
            // Programmatically open the options menu to show the user where it is
            openOptionsMenu();
        });

        // Load the initial UI state
        updateUI();
    }

    /**
     * Inflates the menu resources into the Options Menu.
     */
    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_main, menu);
        return true;
    }

    /**
     * Prepares the screen's options menu to be displayed.
     * This is called right before the menu is shown, every time it is opened.
     */
    @Override
    public boolean onPrepareOptionsMenu(Menu menu) {
        // Dynamic menu check states update
        MenuItem boldItem = menu.findItem(R.id.action_toggle_bold);
        if (boldItem != null) {
            boldItem.setChecked(isBold);
        }

        MenuItem largeItem = menu.findItem(R.id.action_toggle_large);
        if (largeItem != null) {
            largeItem.setChecked(isLargeFont);
        }

        return super.onPrepareOptionsMenu(menu);
    }

    /**
     * Handles options menu items selections.
     */
    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        int id = item.getItemId();

        if (id == R.id.action_search) {
            Toast.makeText(this, "Search action clicked!", Toast.LENGTH_SHORT).show();
            return true;
        } else if (id == R.id.action_share) {
            Toast.makeText(this, "Share action clicked!", Toast.LENGTH_SHORT).show();
            return true;
        } else if (id == R.id.action_bg_default) {
            currentBgColor = 0;
            updateUI();
            Toast.makeText(this, "Changed background to Default", Toast.LENGTH_SHORT).show();
            return true;
        } else if (id == R.id.action_bg_red) {
            currentBgColor = 1;
            updateUI();
            Toast.makeText(this, "Changed background to Red", Toast.LENGTH_SHORT).show();
            return true;
        } else if (id == R.id.action_bg_green) {
            currentBgColor = 2;
            updateUI();
            Toast.makeText(this, "Changed background to Green", Toast.LENGTH_SHORT).show();
            return true;
        } else if (id == R.id.action_bg_blue) {
            currentBgColor = 3;
            updateUI();
            Toast.makeText(this, "Changed background to Blue", Toast.LENGTH_SHORT).show();
            return true;
        } else if (id == R.id.action_toggle_bold) {
            isBold = !isBold;
            // Force recreation of options menu to update checks immediately
            invalidateOptionsMenu();
            updateUI();
            Toast.makeText(this, isBold ? "Bold text enabled" : "Bold text disabled", Toast.LENGTH_SHORT).show();
            return true;
        } else if (id == R.id.action_toggle_large) {
            isLargeFont = !isLargeFont;
            invalidateOptionsMenu();
            updateUI();
            Toast.makeText(this, isLargeFont ? "Large font enabled" : "Large font disabled", Toast.LENGTH_SHORT).show();
            return true;
        } else if (id == R.id.action_about) {
            showAboutDialog();
            return true;
        } else if (id == R.id.action_reset) {
            resetAll();
            return true;
        }

        return super.onOptionsItemSelected(item);
    }

    /**
     * Displays a clean, custom information dialog about the app.
     */
    private void showAboutDialog() {
        new AlertDialog.Builder(this)
                .setTitle("About Options Menu Demo")
                .setMessage("This app demonstrates various capabilities of the Android Options Menu:\n\n" +
                        "1. Toolbar Action Items (Search & Share Icons)\n" +
                        "2. Nested Submenus (Background Color selection)\n" +
                        "3. Checkable Menu Items (Bold & Font Size controls)\n" +
                        "4. Dynamic Menu Refresh (via invalidateOptionsMenu)\n" +
                        "5. Programmatic Menu Invocation")
                .setPositiveButton("Close", (dialog, which) -> dialog.dismiss())
                .show();
    }

    /**
     * Resets the entire options menu configuration state.
     */
    private void resetAll() {
        isBold = false;
        isLargeFont = false;
        currentBgColor = 0;
        invalidateOptionsMenu();
        updateUI();
        Toast.makeText(this, "All options menu settings have been reset!", Toast.LENGTH_SHORT).show();
    }

    /**
     * Re-renders the preview card background and typography style based on current state.
     */
    private void updateUI() {
        // Update Preview Background
        int bgColor;
        String bgText;
        switch (currentBgColor) {
            case 1:
                bgColor = Color.parseColor("#E53935"); // Material Red
                bgText = "Red";
                break;
            case 2:
                bgColor = Color.parseColor("#4CAF50"); // Material Green
                bgText = "Green";
                break;
            case 3:
                bgColor = Color.parseColor("#1E88E5"); // Material Blue
                bgText = "Blue";
                break;
            case 0:
            default:
                bgColor = Color.parseColor("#6750A4"); // Material M3 Purple
                bgText = "Default";
                break;
        }
        previewContainer.setBackgroundColor(bgColor);
        statusBgColor.setText(bgText);

        // Update Text Style
        if (isBold) {
            previewText.setTypeface(null, Typeface.BOLD);
            statusBold.setText("Enabled");
        } else {
            previewText.setTypeface(null, Typeface.NORMAL);
            statusBold.setText("Disabled");
        }

        // Update Text Size
        if (isLargeFont) {
            previewText.setTextSize(26); // Large font size
            statusLargeFont.setText("Enabled");
        } else {
            previewText.setTextSize(18); // Default font size
            statusLargeFont.setText("Disabled");
        }
    }
}