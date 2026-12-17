package com.cccis.cccone.views.myPay.paySheet.paysheetView.emptyPaysheetView;

import io.ktor.http.LinkHeader;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: EmptyPaysheetViewModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\u0005R\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/cccis/cccone/views/myPay/paySheet/paysheetView/emptyPaysheetView/EmptyPaysheetViewModel;", "", "type", "Lcom/cccis/cccone/views/myPay/paySheet/paysheetView/emptyPaysheetView/PaysheetEmptyType;", "<init>", "(Lcom/cccis/cccone/views/myPay/paySheet/paysheetView/emptyPaysheetView/PaysheetEmptyType;)V", "getType", "()Lcom/cccis/cccone/views/myPay/paySheet/paysheetView/emptyPaysheetView/PaysheetEmptyType;", "setType", LinkHeader.Parameters.Title, "", "getTitle", "()Ljava/lang/String;", "setTitle", "(Ljava/lang/String;)V", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class EmptyPaysheetViewModel {
    public static final int $stable = 8;
    private String title;
    private PaysheetEmptyType type;

    /* JADX INFO: compiled from: EmptyPaysheetViewModel.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[PaysheetEmptyType.values().length];
            try {
                iArr[PaysheetEmptyType.NoLabor.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PaysheetEmptyType.NoUnpaidLabor.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[PaysheetEmptyType.NoTimeCards.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[PaysheetEmptyType.NoUnpaidTimeCards.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[PaysheetEmptyType.NoUnpaidItems.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[PaysheetEmptyType.NoPayChangeRequests.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public EmptyPaysheetViewModel(PaysheetEmptyType type) {
        String str;
        Intrinsics.checkNotNullParameter(type, "type");
        this.type = type;
        switch (WhenMappings.$EnumSwitchMapping$0[type.ordinal()]) {
            case 1:
                str = "No labor to pay";
                break;
            case 2:
                str = "No unpaid labor";
                break;
            case 3:
                str = "No time cards to pay";
                break;
            case 4:
                str = "No unpaid time cards";
                break;
            case 5:
                str = "No unpaid items";
                break;
            case 6:
                str = "No change requests";
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        this.title = str;
    }

    public final PaysheetEmptyType getType() {
        return this.type;
    }

    public final void setType(PaysheetEmptyType paysheetEmptyType) {
        Intrinsics.checkNotNullParameter(paysheetEmptyType, "<set-?>");
        this.type = paysheetEmptyType;
    }

    public final String getTitle() {
        return this.title;
    }

    public final void setTitle(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.title = str;
    }
}
