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

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

import me.vehbi.puzzleGame.game.Circle;

public class BallView extends View {
//    private static final int MIN_RADIUS = 30;
//    private static final int MAX_RADIUS = 80;
    private static final int MIN_RADIUS = 60;
    private static final int MAX_RADIUS = 120;
    private final Paint paint = new Paint();
    private final Random random = new Random();
    private final List<Circle> circles = new ArrayList<>();

    private int width = 0;
    private int height = 0;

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

    public void init() {
        init(10);
    }

    public void init(int n) {
        paint.setColor(Color.RED); // Set the default color for balls
        paint.setStyle(Paint.Style.FILL); // Fill the balls
        getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() {
            @Override
            public void onGlobalLayout() {
                // Ensure dimensions are available
                width = getWidth();
                height = getHeight();
                generateNonOverlappingCircles(n); // Example: generate 10 circles
                // Remove the listener to prevent multiple calls
                getViewTreeObserver().removeOnGlobalLayoutListener(this);
            }
        });
    }

    @Override
    protected void onSizeChanged(int w, int h, int oldw, int oldh) {
        super.onSizeChanged(w, h, oldw, oldh);
        width = w;
        height = h;
        generateNonOverlappingCircles(10); // Example: generate 10 circles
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

    public List<Circle> getCircles() {
        return circles;
    }

    public void setColor(int color) {
        paint.setColor(color);
        invalidate();
    }

    @Override
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        for (Circle circle : circles) {
            paint.setColor(circle.color); // Set color for each circle
            canvas.drawCircle(circle.cx, circle.cy, circle.radius, paint);
        }
    }

    private void generateNonOverlappingCircles(int n) {
        circles.clear();
        for (int i = 0; i < n; i++) {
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
                Log.d("BallView", "Overlap detected between circle at (" + c.cx + ", " + c.cy + ") and new circle at (" + circle.cx + ", " + circle.cy + ")");
                return true; // Found an overlap
            }
        }
        return false; // No overlap
    }

    public void flashPattern() {
        for (Circle circle : circles) {
            circle.color = randomColor();
        }
        invalidate(); // Redraw with the new colors
    }

    private int randomColor() {
        return Color.rgb(random.nextInt(256), random.nextInt(256), random.nextInt(256));
    }

}
