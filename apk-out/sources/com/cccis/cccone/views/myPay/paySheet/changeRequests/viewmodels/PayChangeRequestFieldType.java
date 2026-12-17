package com.cccis.cccone.views.myPay.paySheet.changeRequests.viewmodels;

import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: PayChangeRequestViewModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u00118F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0014\u001a\u00020\u00118F¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0013j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0016"}, d2 = {"Lcom/cccis/cccone/views/myPay/paySheet/changeRequests/viewmodels/PayChangeRequestFieldType;", "", "value", "", "<init>", "(Ljava/lang/String;II)V", "getValue", "()I", "REQUEST_TYPE", "HOURS", "ASSIGNED_HOURS", "UNPAID_HOURS", "MISSING_RO", "LABOR_TYPE", "AMOUNT", "COMMENT", "label", "", "getLabel", "()Ljava/lang/String;", "placeholder", "getPlaceholder", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum PayChangeRequestFieldType {
    REQUEST_TYPE(0),
    HOURS(1),
    ASSIGNED_HOURS(2),
    UNPAID_HOURS(3),
    MISSING_RO(4),
    LABOR_TYPE(5),
    AMOUNT(6),
    COMMENT(7);

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private final int value;

    /* JADX INFO: compiled from: PayChangeRequestViewModel.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[PayChangeRequestFieldType.values().length];
            try {
                iArr[PayChangeRequestFieldType.REQUEST_TYPE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PayChangeRequestFieldType.HOURS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[PayChangeRequestFieldType.ASSIGNED_HOURS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[PayChangeRequestFieldType.UNPAID_HOURS.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[PayChangeRequestFieldType.AMOUNT.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[PayChangeRequestFieldType.MISSING_RO.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[PayChangeRequestFieldType.LABOR_TYPE.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[PayChangeRequestFieldType.COMMENT.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static EnumEntries<PayChangeRequestFieldType> getEntries() {
        return $ENTRIES;
    }

    PayChangeRequestFieldType(int i) {
        this.value = i;
    }

    public final int getValue() {
        return this.value;
    }

    public final String getLabel() {
        switch (WhenMappings.$EnumSwitchMapping$0[ordinal()]) {
            case 1:
                return "Request type";
            case 2:
                return "Request Hours";
            case 3:
                return "Assigned Hours";
            case 4:
                return "Unpaid Hours";
            case 5:
                return "Request Amount";
            case 6:
                return "RO Number";
            case 7:
                return "Labor Type";
            case 8:
                return null;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    public final String getPlaceholder() {
        switch (WhenMappings.$EnumSwitchMapping$0[ordinal()]) {
            case 1:
            case 6:
            case 7:
                return "Select...";
            case 2:
                return "Request Hours";
            case 3:
            case 4:
                return "0.00";
            case 5:
                return "Request Amount";
            case 8:
                return "Comments";
            default:
                throw new NoWhenBranchMatchedException();
        }
    }
}
