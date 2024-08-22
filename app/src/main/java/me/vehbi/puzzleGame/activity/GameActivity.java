package me.vehbi.puzzleGame.activity;

import android.os.Bundle;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import me.vehbi.puzzleGame.R;
import me.vehbi.puzzleGame.enums.Difficulty;
import me.vehbi.puzzleGame.view.BallView;

public class GameActivity extends AppCompatActivity {
    private Difficulty difficulty;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_game);

        difficulty = Difficulty.values()[getIntent().getIntExtra("difficulty", 0)];
//        ((TextView)findViewById(R.id.test)).setText(difficulty.name());

        BallView ballView = findViewById(R.id.ball_view);
//        ballView.init();
//        ballView.setColor("EASY".equals(difficulty.name()) ? 0xFF00FF00 : "MEDIUM".equals(difficulty.name()) ? 0xFFFFFF00 : 0xFFFF0000);
        // Enable edge-to-edge if necessary
        EdgeToEdge.enable(this);
    }
}
