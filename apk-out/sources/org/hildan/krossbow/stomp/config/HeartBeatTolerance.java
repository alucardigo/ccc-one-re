package org.hildan.krossbow.stomp.config;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: StompConfig.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0010\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0012HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lorg/hildan/krossbow/stomp/config/HeartBeatTolerance;", "", "outgoingMarginMillis", "", "incomingMarginMillis", "<init>", "(II)V", "getOutgoingMarginMillis", "()I", "getIncomingMarginMillis", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "FrameworkStompClient"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class HeartBeatTolerance {
    private final int incomingMarginMillis;
    private final int outgoingMarginMillis;

    /* JADX WARN: Illegal instructions before constructor call */
    public HeartBeatTolerance() {
        int i = 0;
        this(i, i, 3, null);
    }

    public static /* synthetic */ HeartBeatTolerance copy$default(HeartBeatTolerance heartBeatTolerance, int i, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = heartBeatTolerance.outgoingMarginMillis;
        }
        if ((i3 & 2) != 0) {
            i2 = heartBeatTolerance.incomingMarginMillis;
        }
        return heartBeatTolerance.copy(i, i2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getOutgoingMarginMillis() {
        return this.outgoingMarginMillis;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getIncomingMarginMillis() {
        return this.incomingMarginMillis;
    }

    public final HeartBeatTolerance copy(int outgoingMarginMillis, int incomingMarginMillis) {
        return new HeartBeatTolerance(outgoingMarginMillis, incomingMarginMillis);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HeartBeatTolerance)) {
            return false;
        }
        HeartBeatTolerance heartBeatTolerance = (HeartBeatTolerance) other;
        return this.outgoingMarginMillis == heartBeatTolerance.outgoingMarginMillis && this.incomingMarginMillis == heartBeatTolerance.incomingMarginMillis;
    }

    public int hashCode() {
        return (Integer.hashCode(this.outgoingMarginMillis) * 31) + Integer.hashCode(this.incomingMarginMillis);
    }

    public String toString() {
        return "HeartBeatTolerance(outgoingMarginMillis=" + this.outgoingMarginMillis + ", incomingMarginMillis=" + this.incomingMarginMillis + ")";
    }

    public HeartBeatTolerance(int i, int i2) {
        this.outgoingMarginMillis = i;
        this.incomingMarginMillis = i2;
    }

    public /* synthetic */ HeartBeatTolerance(int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? 0 : i, (i3 & 2) != 0 ? 500 : i2);
    }

    public final int getOutgoingMarginMillis() {
        return this.outgoingMarginMillis;
    }

    public final int getIncomingMarginMillis() {
        return this.incomingMarginMillis;
    }
}
