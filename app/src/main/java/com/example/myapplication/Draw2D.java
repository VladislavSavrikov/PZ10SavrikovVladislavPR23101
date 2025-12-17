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
        mBitmap = BitmapFactory.decodeResource(res, R.drawable.twc);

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
        mPaint.setColor(Color.parseColor("#77c7d7"));
        canvas.drawPaint(mPaint);

        // Рисуем жёлтый круг
        mPaint.setAntiAlias(true);
        mPaint.setColor(Color.YELLOW);
        canvas.drawCircle(width - 30, 30, 100, mPaint);


        // Лужайка
        mPaint.setColor(Color.GREEN);
        canvas.drawRect(0, height - 30, width, height, mPaint);

        // Стол
        mPaint.setColor(Color.parseColor("#964B00"));
        canvas.drawRect((float) width / 10, (float) height / 5 - 30, (float) width / 10 + 20, height - 30, mPaint);
        canvas.drawRect((float) width / 10 * 9, (float) height / 5 - 30, (float) width / 10 * 9 + 20, height - 30, mPaint);
        canvas.drawRect((float) width / 10, (float) height / 5 * 3 - 20, (float) width / 10 * 9 + 20, (float) height / 5 * 3, mPaint);

        double kat1 = (double)height / 5 - 30;
        double kat2 = (double) width / 10 * 4;
        double hip = Math.sqrt(Math.pow(kat1, 2) + Math.pow(kat2, 2));
        float deg = (float)Math.toDegrees( Math.asin(kat1/hip) );
        canvas.save();
        canvas.rotate(-deg, (float) width / 10 + mRect.exactCenterX(), (float) height / 5 - 30 + mRect.exactCenterY());

        canvas.drawRect((float) width / 10, (float) height / 5 - 10, (float) width / 10 + (float)hip + 10, (float) height / 5 - 30, mPaint);

        canvas.restore();

        canvas.save();
        canvas.rotate(deg, (float) width / 10 * 9 + mRect.exactCenterX() + 20, (float) height / 5 - 30 + mRect.exactCenterY());


        canvas.drawRect((float) width / 10 * 9 - (float)hip + 10, (float) height / 5 - 10, (float) width / 10 * 9 + 20, (float) height / 5 - 30, mPaint);

        mPaint.setTextSize(45);
        mPaint.setStyle(Paint.Style.FILL);
        canvas.drawText("Крыша для поней", (float) width / 10 * 9 - (float)hip + 30, (float) height / 5 - 10 + 45, mPaint);
        canvas.restore();


        // Флаттершай
        canvas.drawBitmap(mBitmap,  (float) width / 10 + 20 - 180, (float) height / 5 * 3 - 20 - mBitmap.getHeight() + 120, mPaint);
        // Пинки
        mBitmap = BitmapFactory.decodeResource(res, R.drawable.rdc);
        canvas.drawBitmap(mBitmap, (float) width / 2 - ((float) mBitmap.getWidth() /2), (float) height / 5 * 3 - 20 - mBitmap.getHeight() + 10, mPaint);
        // Радуга
        mBitmap = BitmapFactory.decodeResource(res, R.drawable.rtc);
        canvas.drawBitmap(mBitmap, (float) width / 10 * 9 - mBitmap.getWidth(), (float) height / 5 * 3 - 20 - mBitmap.getHeight() + 30, mPaint);
        // Радуга
        mBitmap = BitmapFactory.decodeResource(res, R.drawable.ajc);
        canvas.drawBitmap(mBitmap, (float) width / 10 + 20, height - 30 - mBitmap.getHeight() + 10, mPaint);
        // Радуга
        mBitmap = BitmapFactory.decodeResource(res, R.drawable.ppc);
        canvas.drawBitmap(mBitmap, (float) width / 2 - ((float) mBitmap.getWidth() /2), height - 30 - mBitmap.getHeight() + 10, mPaint);
        // Радуга
        mBitmap = BitmapFactory.decodeResource(res, R.drawable.fsc);
        canvas.drawBitmap(mBitmap, (float) width / 10 * 9 - mBitmap.getWidth(), height - 30 - mBitmap.getHeight() + 80, mPaint);

    }

}


