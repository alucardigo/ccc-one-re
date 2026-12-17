package com.cccis.cccone.p002domainobjects;

import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: Parts.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u000b\u001a\u00020\f8F¢\u0006\u0006\u001a\u0004\b\r\u0010\u000ej\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000f"}, d2 = {"Lcom/cccis/cccone/domainobjects/BackorderStatus;", "", "value", "", "<init>", "(Ljava/lang/String;II)V", "getValue", "()I", "NotBackordered", "Backordered", "PreviouslyBackordered", "description", "", "getDescription", "()Ljava/lang/String;", "libCCCDomainObjects"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum BackorderStatus {
    NotBackordered(1),
    Backordered(2),
    PreviouslyBackordered(3);

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private final int value;

    /* JADX INFO: compiled from: Parts.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[BackorderStatus.values().length];
            try {
                iArr[BackorderStatus.NotBackordered.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[BackorderStatus.Backordered.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[BackorderStatus.PreviouslyBackordered.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static EnumEntries<BackorderStatus> getEntries() {
        return $ENTRIES;
    }

    BackorderStatus(int i) {
        this.value = i;
    }

    public final int getValue() {
        return this.value;
    }

    public final String getDescription() {
        int i = WhenMappings.$EnumSwitchMapping$0[ordinal()];
        if (i == 1) {
            return "Not Backordered";
        }
        if (i == 2) {
            return "Back Ordered";
        }
        if (i != 3) {
            throw new NoWhenBranchMatchedException();
        }
        return "Previously Backordered";
    }
}
