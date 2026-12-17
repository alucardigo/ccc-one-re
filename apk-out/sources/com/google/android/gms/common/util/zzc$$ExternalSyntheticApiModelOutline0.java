package com.google.android.gms.common.util;

import android.app.ApplicationExitInfo;
import android.content.res.loader.ResourcesLoader;
import android.graphics.Bitmap;
import android.graphics.Gainmap;
import android.graphics.ImageDecoder;
import android.graphics.drawable.AdaptiveIconDrawable;
import android.os.ProfilingTrigger;
import dalvik.system.DelegateLastClassLoader;

/* JADX INFO: compiled from: D8$$SyntheticClass */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class zzc$$ExternalSyntheticApiModelOutline0 {
    public static /* bridge */ /* synthetic */ ApplicationExitInfo m(Object obj) {
        return (ApplicationExitInfo) obj;
    }

    /* JADX INFO: renamed from: m, reason: collision with other method in class */
    public static /* synthetic */ ResourcesLoader m11613m() {
        return new ResourcesLoader();
    }

    /* JADX INFO: renamed from: m, reason: collision with other method in class */
    public static /* bridge */ /* synthetic */ ImageDecoder.Source m11615m(Object obj) {
        return (ImageDecoder.Source) obj;
    }

    public static /* synthetic */ ProfilingTrigger.Builder m(int i) {
        return new ProfilingTrigger.Builder(i);
    }

    public static /* synthetic */ DelegateLastClassLoader m(String str, ClassLoader classLoader) {
        return new DelegateLastClassLoader(str, classLoader);
    }

    /* JADX INFO: renamed from: m, reason: collision with other method in class */
    public static /* synthetic */ void m11620m() {
    }

    /* JADX INFO: renamed from: m, reason: collision with other method in class */
    public static /* bridge */ /* synthetic */ boolean m11622m(Object obj) {
        return obj instanceof AdaptiveIconDrawable;
    }

    public static /* synthetic */ Gainmap m$1(Bitmap bitmap) {
        return new Gainmap(bitmap);
    }

    /* JADX INFO: renamed from: m$1, reason: collision with other method in class */
    public static /* synthetic */ void m11627m$1() {
    }
}
