package com.cccis.cccone.services.notification;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Notifications.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0017\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0002\u0010\u0006\"\u0004\b\u0007\u0010\u0005¨\u0006\b"}, d2 = {"Lcom/cccis/cccone/services/notification/Notification;", "", "isHandled", "", "<init>", "(Z)V", "()Z", "setHandled", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public class Notification {
    public static final int $stable = 8;
    private boolean isHandled;

    public Notification() {
        this(false, 1, null);
    }

    public Notification(boolean z) {
        this.isHandled = z;
    }

    public /* synthetic */ Notification(boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? false : z);
    }

    /* JADX INFO: renamed from: isHandled, reason: from getter */
    public final boolean getIsHandled() {
        return this.isHandled;
    }

    public final void setHandled(boolean z) {
        this.isHandled = z;
    }
}
