package com.cccis.framework.camera.ui;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ZoomControl.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/cccis/framework/camera/ui/ZoomDisplayItem;", "", "zoom", "", "zoomText", "", "<init>", "(ILjava/lang/String;)V", "getZoom", "()I", "getZoomText", "()Ljava/lang/String;", "FrameworkCamera"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ZoomDisplayItem {
    private final int zoom;
    private final String zoomText;

    public ZoomDisplayItem(int i, String zoomText) {
        Intrinsics.checkNotNullParameter(zoomText, "zoomText");
        this.zoom = i;
        this.zoomText = zoomText;
    }

    public final int getZoom() {
        return this.zoom;
    }

    public final String getZoomText() {
        return this.zoomText;
    }
}
