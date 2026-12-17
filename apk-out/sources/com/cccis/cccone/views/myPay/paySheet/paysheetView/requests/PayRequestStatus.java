package com.cccis.cccone.views.myPay.paySheet.paysheetView.requests;

import java.util.Iterator;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: PayRequestRowViewModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u0000 \f2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\fB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\r"}, d2 = {"Lcom/cccis/cccone/views/myPay/paySheet/paysheetView/requests/PayRequestStatus;", "", "value", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "PENDING", "APPLIED", "DISCARDED", "OBSOLETE", "Companion", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum PayRequestStatus {
    PENDING("pending"),
    APPLIED("applied"),
    DISCARDED("discarded"),
    OBSOLETE("obsolete");

    private final String value;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    public static EnumEntries<PayRequestStatus> getEntries() {
        return $ENTRIES;
    }

    PayRequestStatus(String str) {
        this.value = str;
    }

    public final String getValue() {
        return this.value;
    }

    /* JADX INFO: compiled from: PayRequestRowViewModel.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¨\u0006\b"}, d2 = {"Lcom/cccis/cccone/views/myPay/paySheet/paysheetView/requests/PayRequestStatus$Companion;", "", "<init>", "()V", "create", "Lcom/cccis/cccone/views/myPay/paySheet/paysheetView/requests/PayRequestStatus;", "rawValue", "", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final PayRequestStatus create(String rawValue) {
            PayRequestStatus next;
            Iterator<PayRequestStatus> it = PayRequestStatus.getEntries().iterator();
            while (it.hasNext()) {
                next = it.next();
                if (StringsKt.equals(next.getValue(), rawValue, true)) {
                    return next;
                }
            }
            next = null;
            return next;
        }
    }
}
