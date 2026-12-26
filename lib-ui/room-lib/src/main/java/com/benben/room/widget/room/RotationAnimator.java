package com.benben.room.widget.room;


import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.animation.LinearInterpolator;

public class RotationAnimator {
    private ObjectAnimator rotationAnimator;

    public void startRotate(View view) {
        if (rotationAnimator != null && rotationAnimator.isRunning()) return;

        rotationAnimator = ObjectAnimator.ofFloat(view, "rotation", 0f, 360f);
        rotationAnimator.setDuration(3000); // 3秒一圈
        rotationAnimator.setInterpolator(new LinearInterpolator());
        rotationAnimator.setRepeatCount(ValueAnimator.INFINITE);
        rotationAnimator.start();
    }

    public boolean isPause() {
        return rotationAnimator != null && rotationAnimator.isPaused();
    }

    public void pauseRotate() {
        if (rotationAnimator != null && rotationAnimator.isRunning()) {
            rotationAnimator.pause();
        }
    }

    public void resumeRotate() {
        if (rotationAnimator != null && rotationAnimator.isPaused()) {
            rotationAnimator.resume();
        }
    }

    public void stopRotate() {
        if (rotationAnimator != null) {
            rotationAnimator.cancel();
            rotationAnimator = null;
        }
    }
}
