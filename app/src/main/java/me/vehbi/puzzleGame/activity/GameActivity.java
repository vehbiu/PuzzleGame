package me.vehbi.puzzleGame.activity;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.view.Gravity;
import android.view.View;
import android.widget.Button;
import android.widget.MediaController;
import android.widget.TextView;
import android.widget.Toast;
import android.widget.VideoView;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
import java.util.Objects;
import java.util.concurrent.Executors;

import me.vehbi.puzzleGame.R;
import me.vehbi.puzzleGame.enums.Difficulty;
import me.vehbi.puzzleGame.game.Circle;
import me.vehbi.puzzleGame.util.ArrayUtil;
import me.vehbi.puzzleGame.view.BallView;

public class GameActivity extends AppCompatActivity {
    private Difficulty difficulty;
    private TextView levelText;
    private BallView ballView;
    private final ArrayList<String> steps = new ArrayList<>();
    private final ArrayList<String> currentSteps = new ArrayList<>();

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_game);
        difficulty = Difficulty.values()[getIntent().getIntExtra("difficulty", 0)];

        levelText = findViewById(R.id.level_indicator);
        Button nextButton = findViewById(R.id.next_level_button);
        nextButton.setOnClickListener(this::nextLevel);
//        ((TextView)findViewById(R.id.test)).setText(difficulty.name());

        if (getIntent().hasExtra("skibidi") && getIntent().getBooleanExtra("skibidi", true)) {
            VideoView vw = (VideoView) findViewById(R.id.background_video_view);
            vw.setOnPreparedListener(mp -> {
                mp.setLooping(true);
                mp.setVolume(0, 0);
            });
            vw.setVisibility(View.VISIBLE);
            vw.setVideoURI(Uri.parse("android.resource://" + getPackageName() + "/" + R.raw.skibidi));
            vw.start();

        }

        ballView = findViewById(R.id.ball_view);
        ballView.init(difficulty == Difficulty.EASY ? 4 : difficulty == Difficulty.MEDIUM ? 6 : 10);
        initListeners();

        EdgeToEdge.enable(this);
    }

    private void initListeners() {
        ballView.getCircles().forEach(circle -> circle.setOnClick(() -> clicked(circle.getId())));
    }

    private Circle getCircleById(String id) {
        for (Circle circle : ballView.getCircles()) {
            if (circle.getId().equals(id)) {
                return circle;
            }
        }
        return null;
    }

    private void playStepsAnimation() {
//        requires looper thread as it runs an animation
        Handler handler = new Handler(getMainLooper());
        handler.post(() -> {
            for (int i = 0; i < steps.size(); i++) {
                String id = steps.get(i);
                Circle circle = getCircleById(id);
                if (circle != null) {
                    int delay = i * 1000; // Increase delay for each step in the animation sequence
                    final int duration = Math.max(750 - (i * 20), 100);
                    handler.postDelayed(() -> {
                        circle.flash(ballView, duration);
                    }, delay);
                }
            }
        });
    }

    private void nextLevel(View view) {
        initListeners();
        if (steps.size() != currentSteps.size()) {
            Toast.makeText(this, "Finish the current level 🤡", Toast.LENGTH_SHORT).show();
            return;
        }
        if (!steps.isEmpty()) {
            steps.add(ArrayUtil.randomElement(ballView.getCircles(), getCircleById(steps.get(steps.size() - 1))).getId());
        } else {
            steps.add(ArrayUtil.randomElement(ballView.getCircles()).getId());
        }
        levelText.setText(getString(R.string.level_indicator, steps.size()));
        currentSteps.clear();
        playStepsAnimation();

    }

    private void clicked(String id) {
        System.out.println("Own clicke dmethod");
        currentSteps.add(id);
        if (!Objects.equals(steps.get(currentSteps.size() - 1), id)) {
            Toast.makeText(this, "Wrong Step Bozo!", Toast.LENGTH_SHORT).show();
            Intent intent = new Intent(this, LostActivity.class);
            intent.putExtra("difficulty", difficulty.ordinal());
//            intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK);
            startActivity(intent);
            finish();
        } else if (steps.size() == currentSteps.size()) {
            Toast.makeText(this, "Level Completed", Toast.LENGTH_SHORT).show();
        }
    }


}
