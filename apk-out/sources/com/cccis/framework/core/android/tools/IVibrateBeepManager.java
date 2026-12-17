package com.cccis.framework.core.android.tools;

import java.io.Closeable;
import kotlin.Metadata;

/* JADX INFO: compiled from: IVibrateBeepManager.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&¨\u0006\u0005À\u0006\u0003"}, d2 = {"Lcom/cccis/framework/core/android/tools/IVibrateBeepManager;", "Ljava/io/Closeable;", "vibrateAndBeep", "", "restart", "FrameworkCore"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface IVibrateBeepManager extends Closeable {
    void restart();

    void vibrateAndBeep();
}
