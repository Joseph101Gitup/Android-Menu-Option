package com.example.menuoption;

import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

public class MainActivity extends AppCompatActivity
{
    // Overriding onCreate Method
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
    }

    // Overriding onCreateOptionsMenu Method
    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.popup_menu, menu);
        return true;
    }

    // Overriding onOptionsItemSelected Method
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