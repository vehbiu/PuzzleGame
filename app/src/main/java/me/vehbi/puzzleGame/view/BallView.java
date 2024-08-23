package me.vehbi.puzzleGame.view;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.os.Handler;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.LinearInterpolator;

import androidx.vectordrawable.graphics.drawable.ArgbEvaluator;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class BallView extends View {
    private final static int START_COLOR = Color.rgb(167, 35, 58);
    private final static int ANIM_COLOR = Color.rgb(255, 255, 255);
    private static final int BALL_COUNT = 50; // Number of balls
    private static final int MIN_RADIUS = 30;
    private static final int MAX_RADIUS = 80;
    private final Paint paint = new Paint();
    private final Random random = new Random();
    private final List<Circle> circles = new ArrayList<>();

    public BallView(Context context) {
        super(context);
        init();
    }

    public BallView(Context context, AttributeSet attrs) {
        super(context, attrs);
        init();
    }

    public BallView(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        init();
    }

    @Override
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() {
            @Override
            public void onGlobalLayout() {
                // Remove the listener to prevent multiple calls
                getViewTreeObserver().removeOnGlobalLayoutListener(this);
                if (circles.isEmpty()) {
                    generateNonOverlappingCircles();
                }
            }
        });
    }

    @Override
    public boolean onTouchEvent(MotionEvent event) {
        if (event.getAction() == MotionEvent.ACTION_DOWN) {
            for (Circle circle : circles) {
                float dx = event.getX() - circle.cx;
                float dy = event.getY() - circle.cy;
                float distance = (float) Math.sqrt(dx * dx + dy * dy);
                Log.d("BallView", "Distance to circle at (" + circle.cx + ", " + circle.cy + ") is " + distance);
                if (distance < circle.radius) {
                    circle.onClick(this);
                    break;
                }
            }
        }
        return super.onTouchEvent(event);
    }

    public void setColor(int color) {
        paint.setColor(color);
        invalidate();
    }

    private void init() {
        paint.setColor(Color.RED); // Set the default color for balls
        paint.setStyle(Paint.Style.FILL); // Fill the balls
    }

    @Override
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int width = getWidth();
        int height = getHeight();
        Log.d("BallView", "onDraw - Width: " + width + ", Height: " + height);

        for (Circle circle : circles) {
            paint.setColor(circle.color); // Set color for each circle
            canvas.drawCircle(circle.cx, circle.cy, circle.radius, paint);
        }
    }

    private void generateNonOverlappingCircles() {
        circles.clear();
        int width = getWidth();
        int height = getHeight();
        Log.d("BallView", "Initial Width: " + width + ", Initial Height: " + height);

        if (width == 0 || height == 0) {
            width = ((View) getParent()).getWidth();
            height = ((View) getParent()).getHeight();
            Log.d("BallView", "Adjusted Width: " + width + ", Adjusted Height: " + height);
        }

        for (int i = 0; i < BALL_COUNT; i++) {
            boolean overlap;
            Circle circle;
            do {
                float cx = random.nextFloat() * (width - MAX_RADIUS * 2) + MAX_RADIUS;
                float cy = random.nextFloat() * (height - MAX_RADIUS * 2) + MAX_RADIUS;
                float radius = MIN_RADIUS + random.nextFloat() * (MAX_RADIUS - MIN_RADIUS);
                circle = new Circle(cx, cy, radius, Color.rgb(167, 35, 58));
                overlap = isCircleOverlapping(circle);
            } while (overlap);

            circles.add(circle);
        }
        invalidate(); // Redraw the view with new circles
    }

    private boolean isCircleOverlapping(Circle circle) {
        for (Circle c : circles) {
            float dx = c.cx - circle.cx;
            float dy = c.cy - circle.cy;
            float distance = (float) Math.sqrt(dx * dx + dy * dy);
            if (distance < c.radius + circle.radius) {
                // Log overlap detection for debugging
                Log.d("BallView", "Overlap detected between circle at (" + c.cx + ", " + c.cy + ") and new circle at (" + circle.cx + ", " + circle.cy + ")");
                return true; // Found an overlap
            }
        }
        return false; // No overlap
    }

    public void flashPattern() {
        // Example pattern: change colors of the circles randomly for a flash effect
        for (Circle circle : circles) {
            circle.color = randomColor();
        }
        invalidate(); // Redraw with the new colors
    }

    private int randomColor() {
        return Color.rgb(random.nextInt(256), random.nextInt(256), random.nextInt(256));
    }

    private static class Circle {
        float cx;
        float cy;
        float radius;
        int color;

        Circle(float cx, float cy, float radius, int color) {
            this.cx = cx;
            this.cy = cy;
            this.radius = radius;
            this.color = color;
        }

        public void setColor(int color) {
            this.color = color;
        }

        public void onClick(View v) {
            Log.d("BallView", "Circle clicked at (" + cx + ", " + cy + ")");
            this.flash(v);
        }

        public void flash(final View v) {
            ValueAnimator colorAnimation = ValueAnimator.ofArgb(START_COLOR, ANIM_COLOR, START_COLOR);
            colorAnimation.setDuration(750); // Animation duration in milliseconds
//            colorAnimation.setInterpolator(new LinearInterpolator()); // Smooth transition
            colorAnimation.setInterpolator(new AccelerateDecelerateInterpolator());

            colorAnimation.addUpdateListener(animator -> {
                Circle.this.color = (int) animator.getAnimatedValue();
                v.invalidate(); // Request a redraw of the view
            });

            colorAnimation.start();
        }
    }
}
