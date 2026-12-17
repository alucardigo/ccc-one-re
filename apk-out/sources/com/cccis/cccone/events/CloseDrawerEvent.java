package com.cccis.cccone.events;

import androidx.core.view.GravityCompat;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: CloseDrawerEvent.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0013\b\u0007\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/cccis/cccone/events/CloseDrawerEvent;", "", "drawerGravity", "", "<init>", "(I)V", "getDrawerGravity", "()I", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class CloseDrawerEvent {
    public static final int $stable = 0;
    private final int drawerGravity;

    public CloseDrawerEvent() {
        this(0, 1, null);
    }

    public CloseDrawerEvent(int i) {
        this.drawerGravity = i;
    }

    public /* synthetic */ CloseDrawerEvent(int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? GravityCompat.START : i);
    }

    public final int getDrawerGravity() {
        return this.drawerGravity;
    }
}
