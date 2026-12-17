package com.cccis.cccone.views.myPay.paySheet.payHistory;

import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: PayRequestActionType.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\t\u001a\u00020\n8F¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fj\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\r"}, d2 = {"Lcom/cccis/cccone/views/myPay/paySheet/payHistory/PayRequestActionType;", "", "<init>", "(Ljava/lang/String;I)V", "Submitted", "Updated", "Applied", "Discarded", "Obsolete", "displayName", "", "getDisplayName", "()Ljava/lang/String;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum PayRequestActionType {
    Submitted,
    Updated,
    Applied,
    Discarded,
    Obsolete;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* JADX INFO: compiled from: PayRequestActionType.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[PayRequestActionType.values().length];
            try {
                iArr[PayRequestActionType.Submitted.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PayRequestActionType.Updated.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[PayRequestActionType.Applied.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[PayRequestActionType.Discarded.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[PayRequestActionType.Obsolete.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static EnumEntries<PayRequestActionType> getEntries() {
        return $ENTRIES;
    }

    public final String getDisplayName() {
        int i = WhenMappings.$EnumSwitchMapping$0[ordinal()];
        if (i == 1) {
            return "Request Submitted";
        }
        if (i == 2) {
            return "Request Updated";
        }
        if (i == 3) {
            return "Request Applied";
        }
        if (i == 4) {
            return "Request Discarded";
        }
        if (i != 5) {
            throw new NoWhenBranchMatchedException();
        }
        return "Request Obsolete";
    }
}
