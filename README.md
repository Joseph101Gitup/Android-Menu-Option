# Android Menu Option Application

This project is a clean, premium Android application that demonstrates how to implement and style an **Options Menu** using a custom `Toolbar` in a modern Material 3 theme.

---

## Code Architecture & File Explanations

Here is a detailed breakdown of the main files and the purpose of the code written in each of them.

### 1. Main Activity: [MainActivity.java](file:///c:/Users/cclab34/MenuOption/app/src/main/java/com/example/menuoption/MainActivity.java)

The `MainActivity` manages the layout inflation, options menu setup, and menu click events.

```java
package com.example.menuoption;

import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

public class MainActivity extends AppCompatActivity {
    
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Find the custom Toolbar by its ID and set it as the Activity's Action Bar.
        // This is critical because the application theme uses "NoActionBar".
        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
    }

    // This method is called to inflate the options menu resource into the toolbar.
    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.popup_menu, menu);
        return true;
    }

    // Handles user interactions with the menu items.
    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        int id = item.getItemId();

        if (id == R.id.send) {
            Toast.makeText(this, "Send clicked!", Toast.LENGTH_SHORT).show();
            return true;
        } else if (id == R.id.gallery) {
            Toast.makeText(this, "Gallery clicked!", Toast.LENGTH_SHORT).show();
            return true;
        } else if (id == R.id.call) {
            Toast.makeText(this, "Call clicked!", Toast.LENGTH_SHORT).show();
            return true;
        } else if (id == R.id.calculator) {
            Toast.makeText(this, "Calculator clicked!", Toast.LENGTH_SHORT).show();
            return true;
        } else if (id == R.id.exit) {
            finish(); // Closes the app
            return true;
        }

        return super.onOptionsItemSelected(item);
    }
}
```

#### Key Explanation of the Activity Code:
- **`setSupportActionBar(toolbar)`**: Binds our custom XML-defined `Toolbar` as the official Action Bar. Since the theme is `NoActionBar`, this is required for the options menu to render.
- **`onCreateOptionsMenu(Menu menu)`**: Inflates `R.menu.popup_menu` to populate the menu items.
- **`onOptionsItemSelected(MenuItem item)`**: Checks which item was selected using `item.getItemId()` and displays standard Android `Toast` notifications or closes the app using `finish()`.

---

### 2. Main Layout: [activity_main.xml](file:///c:/Users/cclab34/MenuOption/app/src/main/res/layout/activity_main.xml)

Uses `ConstraintLayout` as the parent view and defines the custom toolbar.

```xml
<?xml version="1.0" encoding="utf-8"?>
<androidx.constraintlayout.widget.ConstraintLayout 
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    xmlns:tools="http://schemas.android.com/tools"
    android:id="@+id/main"
    android:layout_width="match_parent"
    android:layout_height="match_parent"
    tools:context=".MainActivity">

    <androidx.appcompat.widget.Toolbar
        android:id="@+id/toolbar"
        android:layout_width="match_parent"
        android:layout_height="?attr/actionBarSize"
        android:background="?attr/colorPrimary"
        android:elevation="4dp"
        app:theme="@style/ThemeOverlay.AppCompat.Dark.ActionBar"
        app:popupTheme="@style/ThemeOverlay.AppCompat.Light"
        app:layout_constraintTop_toTopOf="parent"
        app:layout_constraintStart_toStartOf="parent"
        app:layout_constraintEnd_toEndOf="parent" />

    <TextView
        android:layout_width="wrap_content"
        android:layout_height="wrap_content"
        android:text="Hello World!"
        app:layout_constraintBottom_toBottomOf="parent"
        app:layout_constraintEnd_toEndOf="parent"
        app:layout_constraintStart_toStartOf="parent"
        app:layout_constraintTop_toBottomOf="@id/toolbar" />

</androidx.constraintlayout.widget.ConstraintLayout>
```

#### Key Explanation of the Layout Code:
- **`app:theme="@style/ThemeOverlay.AppCompat.Dark.ActionBar"`**: Styles the `Toolbar` container with a dark theme so that text/icons directly on the toolbar render in white/light colors.
- **`app:popupTheme="@style/ThemeOverlay.AppCompat.Light"`**: Forces a light theme specifically for the overflow/popup menu. This guarantees that items that overflow (like **calculator** and **exit**) are displayed in **black text** on a light background.

---

### 3. Options Menu Items: [popup_menu.xml](file:///c:/Users/cclab34/MenuOption/app/src/main/res/menu/popup_menu.xml)

Defines the structure of the menu options.

```xml
<?xml version="1.0" encoding="utf-8"?>
<menu
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto">
    <item
        android:id="@+id/send"
        android:icon="@android:drawable/ic_menu_send"
        android:title="send"
        app:showAsAction="always" />

    <item
        android:id="@+id/gallery"
        android:icon="@android:drawable/ic_menu_gallery"
        android:title="gallery"
        app:showAsAction="always" />

    <item
        android:id="@+id/call"
        android:icon="@android:drawable/ic_menu_call"
        android:title="call"
        app:showAsAction="always" />

    <item
        android:id="@+id/calculator"
        android:icon="@android:drawable/ic_menu_call"
        android:title="calculator"
        app:showAsAction="ifRoom" />

    <item
        android:id="@+id/exit"
        android:icon="@android:drawable/ic_menu_call"
        android:title="exit"
        app:showAsAction="ifRoom" />
</menu>
```

#### Key Explanation of the Menu Code:
- **`app:showAsAction="always"`**: Ensures that the `send`, `gallery`, and `call` items are always displayed directly as icons in the toolbar.
- **`app:showAsAction="ifRoom"`**: Puts `calculator` and `exit` in the overflow menu (accessible via the 3-dots popup) if there is not enough room on the toolbar.

---

### 4. Styles/Themes: [themes.xml](file:///c:/Users/cclab34/MenuOption/app/src/main/res/values/themes.xml)

The global application theme configures standard visual parameters.

```xml
<resources xmlns:tools="http://schemas.android.com/tools">
    <style name="Base.Theme.MenuOption" parent="Theme.Material3.DayNight.NoActionBar">
        <!-- Custom colors can be defined here -->
    </style>
    <style name="Theme.MenuOption" parent="Base.Theme.MenuOption" />
</resources>
```

- **`Theme.Material3.DayNight.NoActionBar`**: Used to hide the system's default Action Bar, letting the custom `Toolbar` layout handle navigation and menu rendering.
