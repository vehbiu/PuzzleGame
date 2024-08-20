package me.vehbi.puzzleGame.view;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;
import java.util.Random;

public class BallView extends View {

    private static final int BALL_COUNT = 10; // Number of balls
    private final Paint paint = new Paint();
    private final Random random = new Random();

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
        for (int i = 0; i < BALL_COUNT; i++) {
            float radius = 30 + random.nextFloat() * 50; // Random radius between 30 and 80
            float cx = random.nextFloat() * (width - 2 * radius) + radius; // Random x position
            float cy = random.nextFloat() * (height - 2 * radius) + radius; // Random y position
            canvas.drawCircle(cx, cy, radius, paint);
        }
    }
}
