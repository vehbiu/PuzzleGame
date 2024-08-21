package me.vehbi.puzzleGame.view;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class BallView extends View {

    private static final int BALL_COUNT = 10; // Number of balls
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

    public void init() {
        paint.setColor(Color.RED); // Set the default color for balls
        paint.setStyle(Paint.Style.FILL); // Fill the balls
        generateNonOverlappingCircles();
    }

    @Override
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        this.init();
        for (Circle circle : circles) {
            paint.setColor(circle.color); // Set color for each circle
            canvas.drawCircle(circle.cx, circle.cy, circle.radius, paint);
        }
    }

    private void generateNonOverlappingCircles() {
        circles.clear();
        int width = getWidth();
        int height = getHeight();

        for (int i = 0; i < BALL_COUNT; i++) {
            float cx = random.nextFloat() * width;
            float cy = random.nextFloat() * height;
            float radius = MIN_RADIUS + random.nextFloat() * (MAX_RADIUS - MIN_RADIUS);
            int color = randomColor();
            Circle circle = new Circle(cx, cy, radius, color);

            if (isCircleOverlapping(circle)) {
                i--; // Retry the current iteration
                Log.d("BallView", "Overlapping circle detected at (" + cx + ", " + cy + ") with radius " + radius + ", retrying...");
            } else {
                circles.add(circle);
            }
        }
    }

    private boolean isCircleOverlapping(Circle circle) {
//        for (Circle c : circles) {
//            float dx = c.cx - circle.cx;
//            float dy = c.cy - circle.cy;
//            float distance = (float) Math.sqrt(dx * dx + dy * dy);
//            if (distance < c.radius + circle.radius) {
//                Log.d("BallView", "Overlap detected between circle at (" + circle.cx + ", " + circle.cy + ") and existing circle at (" + c.cx + ", " + c.cy + ")");
//                return true;
//            }
//        }
        return false;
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

//        onClick
        public void onClick(View v) {
            Log.d("BallView", "Circle clicked at (" + cx + ", " + cy + ")");
            ((BallView) v).flashPattern();
        }
//            flashPattern();

    }
}
