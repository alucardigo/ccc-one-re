package com.cccis.cccone.rfmobilex.fusionai.dataDetector;

import com.cccis.cccone.rfmobilex.fusionai.stabilizers.LocationAnchorVote;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FuelReadingHold.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\b\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\b\u0000\u0018\u0000 \"*\u0004\b\u0000\u0010\u00012\u00020\u0002:\u0001\"B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J/\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u001b\u001a\u00020\n2\u0006\u0010\u001c\u001a\u00020\u00172\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00018\u0000¢\u0006\u0002\u0010\u001eJ\u0006\u0010\u001f\u001a\u00020\u0019J\u0006\u0010 \u001a\u00020\u0019J\u0006\u0010!\u001a\u00020\u0019R\"\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u001e\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\n@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR$\u0010\u000e\u001a\u0004\u0018\u00018\u00002\b\u0010\u0005\u001a\u0004\u0018\u00018\u0000@BX\u0086\u000e¢\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u000f\u0010\u0010R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006#"}, d2 = {"Lcom/cccis/cccone/rfmobilex/fusionai/dataDetector/FuelReadingHold;", "T", "", "<init>", "()V", "value", "", "className", "getClassName", "()Ljava/lang/String;", "", "confidence", "getConfidence", "()F", "payload", "getPayload", "()Ljava/lang/Object;", "Ljava/lang/Object;", "misses", "", "vote", "Lcom/cccis/cccone/rfmobilex/fusionai/stabilizers/LocationAnchorVote;", "heldSinceMs", "", "update", "", "newClassName", "newConfidence", "nowMs", "newPayload", "(Ljava/lang/String;FJLjava/lang/Object;)V", "recordMiss", "recordUnread", "reset", "Companion", "fusionai"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class FuelReadingHold<T> {
    private static final Companion Companion = new Companion(null);

    @Deprecated
    public static final long LOCK_WINDOW_MS = 2500;

    @Deprecated
    public static final int MISS_TOLERANCE = 3;

    @Deprecated
    public static final int VOTE_AGREEMENT = 3;
    private String className;
    private float confidence;
    private long heldSinceMs;
    private int misses;
    private T payload;
    private final LocationAnchorVote vote = new LocationAnchorVote(3);

    public final String getClassName() {
        return this.className;
    }

    public final float getConfidence() {
        return this.confidence;
    }

    public final T getPayload() {
        return this.payload;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void update$default(FuelReadingHold fuelReadingHold, String str, float f, long j, Object obj, int i, Object obj2) {
        if ((i & 8) != 0) {
            obj = null;
        }
        fuelReadingHold.update(str, f, j, obj);
    }

    public final void update(String newClassName, float newConfidence, long nowMs, T newPayload) {
        Intrinsics.checkNotNullParameter(newClassName, "newClassName");
        this.misses = 0;
        String strVote = this.vote.vote(newClassName);
        if (strVote == null) {
            return;
        }
        String str = this.className;
        if (str == null) {
            this.className = strVote;
            this.confidence = newConfidence;
            this.payload = newPayload;
            this.heldSinceMs = nowMs;
            return;
        }
        if (Intrinsics.areEqual(strVote, str)) {
            this.confidence = Math.max(this.confidence, newConfidence);
            if (newPayload == null) {
                newPayload = this.payload;
            }
            this.payload = newPayload;
            return;
        }
        if (nowMs - this.heldSinceMs < LOCK_WINDOW_MS) {
            return;
        }
        this.className = strVote;
        this.confidence = newConfidence;
        this.payload = newPayload;
        this.heldSinceMs = nowMs;
    }

    public final void recordMiss() {
        this.misses++;
        this.vote.reset();
        if (this.misses > 3) {
            this.className = null;
            this.confidence = 0.0f;
            this.payload = null;
            this.heldSinceMs = 0L;
        }
    }

    public final void recordUnread() {
        this.misses = 0;
    }

    public final void reset() {
        this.className = null;
        this.confidence = 0.0f;
        this.payload = null;
        this.misses = 0;
        this.heldSinceMs = 0L;
        this.vote.reset();
    }

    /* JADX INFO: compiled from: FuelReadingHold.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/cccis/cccone/rfmobilex/fusionai/dataDetector/FuelReadingHold$Companion;", "", "<init>", "()V", "MISS_TOLERANCE", "", "VOTE_AGREEMENT", "LOCK_WINDOW_MS", "", "fusionai"}, k = 1, mv = {2, 3, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
