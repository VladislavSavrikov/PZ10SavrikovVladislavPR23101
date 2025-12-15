package com.example.myapplication;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.view.View;

// Java
public class Draw2D extends View {
    public Draw2D(Context context) {
        super(context);
        Resources res = this.getResources();
        mBitmap = BitmapFactory.decodeResource(res, R.drawable.flutterrshy);

    }

    // Java
    private Paint mPaint = new Paint();
    private Rect mRect = new Rect();
    private Bitmap mBitmap;

    @Override
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        Resources res = this.getResources();
        int width = canvas.getWidth();
        int height = canvas.getHeight();

        // стиль Заливка
        mPaint.setStyle(Paint.Style.FILL);

        // закрашиваем холст белым цветом
        mPaint.setColor(Color.parseColor("#ADD8E6"));
        canvas.drawPaint(mPaint);

        // Рисуем жёлтый круг
        mPaint.setAntiAlias(true);
        mPaint.setColor(Color.YELLOW);
        canvas.drawCircle(width - 30, 30, 100, mPaint);

        mPaint.setColor(Color.RED);
        canvas.drawCircle((float) ((double) width /2 * (0.2 + 1)), height - 350 - 25, 25, mPaint);

        mPaint.setColor(Color.GREEN);
        canvas.drawRect(0, height - 30, width, height, mPaint);
        mPaint.setColor(Color.parseColor("#964B00"));
        canvas.drawRect((float) width / 3, height - 330, (float) width / 3 + 20, height - 30, mPaint);
        canvas.drawRect((float) width / 3 * 2, height - 330, (float) width / 3 * 2 + 20, height - 30, mPaint);
        canvas.drawRect((float) width / 3 - 40, height - 350, (float) width / 3 * 2 + 60, height - 330, mPaint);

        mPaint.setColor(Color.BLUE);
        mPaint.setStyle(Paint.Style.FILL);
        mPaint.setAntiAlias(true);
        mPaint.setTextSize(32);
        canvas.drawText("Лужайка только для Флаттершай", 30, height - 32, mPaint);

        mPaint.setColor(Color.parseColor("#964B00"));
        mPaint.setStyle(Paint.Style.FILL);
        mPaint.setAntiAlias(true);
        mPaint.setTextSize(32);
        canvas.drawText("Стол. Для Пинки Пай", (float) width / 3 + 20, height - 330 + 32, mPaint);

        int x = width - 170-75;
        int y = 190+75;

        mPaint.setColor(Color.GRAY);
        mPaint.setTextSize(27);
        String str2rotate = "Лучик солнца!";

        canvas.save();
// Создаём ограничивающий прямоугольник для наклонного текста
// поворачиваем холст по центру текста
        canvas.rotate(-45, x + mRect.exactCenterX(), y + mRect.exactCenterY());

// Рисуем текст
        mPaint.setStyle(Paint.Style.FILL);
        canvas.drawText(str2rotate, x, y, mPaint);


        canvas.restore();

        canvas.drawBitmap(mBitmap, (float) width / 3 * 2 + 20, height - mBitmap.getHeight(), mPaint);
        mBitmap = BitmapFactory.decodeResource(res, R.drawable.pp);
        canvas.drawBitmap(mBitmap, (float) width / 3 - 40, height - 350 - mBitmap.getHeight(), mPaint);
        mBitmap = BitmapFactory.decodeResource(res, R.drawable.rd);
        canvas.drawBitmap(mBitmap, 0, 250, mPaint);

        mPaint.setColor(Color.BLUE);
        mPaint.setTextSize(27);
        String str4rotate = "Рейнбоу Дэш!";

        canvas.save();
        canvas.rotate(-50, 0 + (float) mBitmap.getWidth() / 2 + mRect.exactCenterX() + 100, 250 + 95 + mRect.exactCenterY());

        mPaint.setStyle(Paint.Style.FILL);
        canvas.drawText(str4rotate, (float) mBitmap.getWidth() / 2 + 100, 250 + 95, mPaint);


        canvas.restore();
    }

}


