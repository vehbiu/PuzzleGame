package me.vehbi.puzzleGame.activity;

import android.content.Intent;
import android.os.Bundle;
import android.widget.CheckBox;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import me.vehbi.puzzleGame.R;
import me.vehbi.puzzleGame.enums.Difficulty;

public class MainActivity extends AppCompatActivity {
    private CheckBox skibidiMode;

    private void start(Difficulty difficulty) {
        Intent intent = new Intent(this, GameActivity.class);
//        intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
        intent.putExtra("difficulty", difficulty.ordinal());
        intent.putExtra("skibidi", skibidiMode.isChecked());
        startActivity(intent);
//        finish();
    }

    private void addListeners() {
        findViewById(R.id.button_easy).setOnClickListener(v -> start(Difficulty.EASY));
        findViewById(R.id.button_medium).setOnClickListener(v -> start(Difficulty.MEDIUM));
        findViewById(R.id.button_hard).setOnClickListener(v -> start(Difficulty.HARD));
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        addListeners();
        skibidiMode = (CheckBox) findViewById(R.id.enable_skibidi);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, 0);
            return insets;
        });
    }
}