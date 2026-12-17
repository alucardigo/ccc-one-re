package com.cccis.framework.camera.ui.thumbnails;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CameraThumbnailsFragment.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00028\u0000¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0005\u001a\u00028\u0000¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000b¨\u0006\r"}, d2 = {"Lcom/cccis/framework/camera/ui/thumbnails/TrackableObject;", "T", "", "guid", "", "item", "<init>", "(Ljava/lang/String;Ljava/lang/Object;)V", "getGuid", "()Ljava/lang/String;", "getItem", "()Ljava/lang/Object;", "Ljava/lang/Object;", "FrameworkCamera"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class TrackableObject<T> {
    private final String guid;
    private final T item;

    public TrackableObject(String guid, T t) {
        Intrinsics.checkNotNullParameter(guid, "guid");
        this.guid = guid;
        this.item = t;
    }

    public final String getGuid() {
        return this.guid;
    }

    public final T getItem() {
        return this.item;
    }
}
