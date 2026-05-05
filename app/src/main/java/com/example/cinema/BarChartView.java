package com.example.cinema;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;

import androidx.annotation.Nullable;

import java.util.Map;

public class BarChartView extends View {
    private Paint barPaint;
    private Paint textPaint;
    private Map<String, Integer> data;

    public BarChartView(Context context, @Nullable AttributeSet attrs) {
        super(context, attrs);
        init();
    }

    private void init() {
        barPaint = new Paint();
        barPaint.setColor(Color.BLUE);
        barPaint.setStyle(Paint.Style.FILL);

        textPaint = new Paint();
        textPaint.setColor(Color.BLACK);
        textPaint.setTextSize(40f);
        textPaint.setTextAlign(Paint.Align.CENTER);
    }

    public void setData(Map<String, Integer> data) {
        this.data = data;
        invalidate(); // Redraw the view
    }

    @Override
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (data == null || data.isEmpty()) return;

        int width = getWidth();
        int height = getHeight();
        int padding = 100;
        int graphHeight = height - 2 * padding;
        int graphWidth = width - 2 * padding;

        int numBars = data.size();
        int barWidth = graphWidth / (numBars * 2);
        int spacing = barWidth;

        int maxCount = 0;
        for (int count : data.values()) {
            if (count > maxCount) maxCount = count;
        }

        int x = padding + spacing;
        for (Map.Entry<String, Integer> entry : data.entrySet()) {
            float barHeight = (float) entry.getValue() / maxCount * graphHeight;
            
            // Draw bar
            canvas.drawRect(x, height - padding - barHeight, x + barWidth, height - padding, barPaint);
            
            // Draw label (Rating)
            canvas.drawText(entry.getKey(), x + barWidth / 2f, height - padding + 50, textPaint);
            
            // Draw value (Count)
            canvas.drawText(String.valueOf(entry.getValue()), x + barWidth / 2f, height - padding - barHeight - 20, textPaint);

            x += barWidth + spacing;
        }
    }
}
