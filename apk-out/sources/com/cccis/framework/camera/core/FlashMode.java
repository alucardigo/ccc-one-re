package com.cccis.framework.camera.core;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: ICameraSettings.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\b\u001a\u00020\tj\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\n"}, d2 = {"Lcom/cccis/framework/camera/core/FlashMode;", "", "<init>", "(Ljava/lang/String;I)V", "Auto", "On", "Off", "Torch", "toInt", "", "FrameworkCamera"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum FlashMode {
    Auto,
    On,
    Off,
    Torch;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    public static EnumEntries<FlashMode> getEntries() {
        return $ENTRIES;
    }

    public final int toInt() {
        return ordinal();
    }
}
