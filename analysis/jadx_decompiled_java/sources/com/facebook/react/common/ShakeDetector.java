package com.facebook.react.common;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.m;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class ShakeDetector implements SensorEventListener {
    private float accelerationX;
    private float accelerationY;
    private float accelerationZ;
    private long lastShakeTimestamp;
    private long lastTimestamp;
    private final int minNumShakes;
    private int numShakes;
    private SensorManager sensorManager;
    private final ShakeListener shakeListener;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public interface ShakeListener {
        void onShake();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ShakeDetector(ShakeListener shakeListener) {
        this(shakeListener, 0, 2, null);
        m.f(shakeListener, "shakeListener");
    }

    private final boolean atLeastRequiredForce(float f6) {
        return Math.abs(f6) > 13.042845f;
    }

    private final void maybeDispatchShake(long j6) {
        if (this.numShakes >= this.minNumShakes * 8) {
            reset();
            this.shakeListener.onShake();
        }
        if (j6 - this.lastShakeTimestamp > ShakeDetectorKt.SHAKING_WINDOW_NS) {
            reset();
        }
    }

    private final void recordShake(long j6) {
        this.lastShakeTimestamp = j6;
        this.numShakes++;
    }

    private final void reset() {
        this.numShakes = 0;
        this.accelerationX = 0.0f;
        this.accelerationY = 0.0f;
        this.accelerationZ = 0.0f;
    }

    @Override // android.hardware.SensorEventListener
    public void onAccuracyChanged(Sensor sensor, int i6) {
        m.f(sensor, "sensor");
    }

    @Override // android.hardware.SensorEventListener
    public void onSensorChanged(SensorEvent sensorEvent) {
        m.f(sensorEvent, "sensorEvent");
        if (sensorEvent.timestamp - this.lastTimestamp < ShakeDetectorKt.MIN_TIME_BETWEEN_SAMPLES_NS) {
            return;
        }
        float[] fArr = sensorEvent.values;
        float f6 = fArr[0];
        float f7 = fArr[1];
        float f8 = fArr[2] - 9.80665f;
        this.lastTimestamp = sensorEvent.timestamp;
        if (atLeastRequiredForce(f6) && this.accelerationX * f6 <= 0.0f) {
            recordShake(sensorEvent.timestamp);
            this.accelerationX = f6;
        } else if (atLeastRequiredForce(f7) && this.accelerationY * f7 <= 0.0f) {
            recordShake(sensorEvent.timestamp);
            this.accelerationY = f7;
        } else if (atLeastRequiredForce(f8) && this.accelerationZ * f8 <= 0.0f) {
            recordShake(sensorEvent.timestamp);
            this.accelerationZ = f8;
        }
        maybeDispatchShake(sensorEvent.timestamp);
    }

    public final void start(SensorManager manager) {
        m.f(manager, "manager");
        Sensor defaultSensor = manager.getDefaultSensor(1);
        if (defaultSensor == null) {
            return;
        }
        this.sensorManager = manager;
        this.lastTimestamp = -1L;
        manager.registerListener(this, defaultSensor, 2);
        this.lastShakeTimestamp = 0L;
        reset();
    }

    public final void stop() {
        SensorManager sensorManager = this.sensorManager;
        if (sensorManager != null) {
            sensorManager.unregisterListener(this);
        }
        this.sensorManager = null;
    }

    public ShakeDetector(ShakeListener shakeListener, int i6) {
        m.f(shakeListener, "shakeListener");
        this.shakeListener = shakeListener;
        this.minNumShakes = i6;
    }

    public /* synthetic */ ShakeDetector(ShakeListener shakeListener, int i6, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this(shakeListener, (i7 & 2) != 0 ? 1 : i6);
    }
}
