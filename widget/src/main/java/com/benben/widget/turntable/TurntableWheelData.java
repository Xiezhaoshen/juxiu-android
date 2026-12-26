package com.benben.widget.turntable;

import android.graphics.Bitmap;

public interface TurntableWheelData {
    String getLotteryName();

    Bitmap getImageBitmap();

    String getImagePath();

    void setImageBitmap(Bitmap bitmap);

    String getDuration();
}
