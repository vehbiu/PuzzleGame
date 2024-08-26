package me.vehbi.puzzleGame.game;

import android.animation.ValueAnimator;
import android.graphics.Color;
import android.util.Log;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;

public class Circle {
    private final static int START_COLOR = Color.rgb(167, 35, 58);
    private final static int ANIM_COLOR = Color.rgb(255, 255, 255);

    public float cx;
    public float cy;
    public float radius;
    public int color;
    private Runnable onClick;
    private final String id;

    public Circle(float cx, float cy, float radius, int color) {
        this.cx = cx;
        this.cy = cy;
        this.radius = radius;
        this.color = color;
        this.id = "Circle at (" + cx + ", " + cy + ")";
    }

    public void setOnClick(Runnable onClick) {
        this.onClick = onClick;
    }

    public String getId() {
        return id;
    }

    public void setColor(int color) {
        this.color = color;
    }

    public void onClick(View v) {
        Log.d("BallView", "Circle clicked at (" + cx + ", " + cy + ")");
        this.flash(v, 750);
        System.out.println("Clicked on " + id);
        System.out.println("onClick: " + onClick);
        if (onClick != null) {
            onClick.run();
        }
    }

    public void flash(final View v, int duration) {
        ValueAnimator colorAnimation = ValueAnimator.ofArgb(START_COLOR, ANIM_COLOR, START_COLOR);
        colorAnimation.setDuration(duration); // Animation duration in milliseconds
        colorAnimation.setInterpolator(new AccelerateDecelerateInterpolator());
        colorAnimation.addUpdateListener(animator -> {
            Circle.this.color = (int) animator.getAnimatedValue();
            v.invalidate(); // Request a redraw of the view
        });
        colorAnimation.start();
    }
}
