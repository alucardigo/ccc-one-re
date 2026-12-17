package com.airbnb.epoxy;

import android.util.Log;

/* JADX INFO: loaded from: classes5.dex */
class DebugTimer implements Timer {
    private String sectionName;
    private long startTime;
    private final String tag;

    DebugTimer(String str) {
        this.tag = str;
        reset();
    }

    private void reset() {
        this.startTime = -1L;
        this.sectionName = null;
    }

    @Override // com.airbnb.epoxy.Timer
    public void start(String str) {
        if (this.startTime != -1) {
            throw new IllegalStateException("Timer was already started");
        }
        this.startTime = System.nanoTime();
        this.sectionName = str;
    }

    @Override // com.airbnb.epoxy.Timer
    public void stop() {
        if (this.startTime == -1) {
            throw new IllegalStateException("Timer was not started");
        }
        float fNanoTime = (System.nanoTime() - this.startTime) / 1000000.0f;
        Log.d(this.tag, String.format(this.sectionName + ": %.3fms", Float.valueOf(fNanoTime)));
        reset();
    }
}
