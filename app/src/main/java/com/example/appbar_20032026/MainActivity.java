package com.example.appbar_20032026;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        Toolbar toolbar = findViewById(R.id.mytoolbar);
        setSupportActionBar(toolbar);
        getSupportActionBar().setTitle("AppBar");

    }//onCreate


    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_toolbar,menu);
        return super.onCreateOptionsMenu(menu);
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        Intent it = null;
        if(R.id.java == item.getItemId()){
            Toast.makeText(this, "JAVA", Toast.LENGTH_SHORT).show();
        }
        if(R.id.php == item.getItemId()){
            Toast.makeText(this, "PHP", Toast.LENGTH_SHORT).show();
        }
        if(R.id.c == item.getItemId()){
            Toast.makeText(this, "C", Toast.LENGTH_SHORT).show();
        }
        return super.onOptionsItemSelected(item);
    }
}//class