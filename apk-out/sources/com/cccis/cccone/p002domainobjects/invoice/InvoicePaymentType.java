package com.cccis.cccone.p002domainobjects.invoice;

import com.cccis.framework.core.common.objectmodel.Identifiable;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: InvoicePaymentType.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0010\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u0000 \u000e2\b\u0012\u0004\u0012\u00020\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0003:\u0001\u000eB\u0011\b\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\r\u0010\f\u001a\u00020\u0002H\u0016¢\u0006\u0002\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0002¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\u000f"}, d2 = {"Lcom/cccis/cccone/domainobjects/invoice/InvoicePaymentType;", "Lcom/cccis/framework/core/common/objectmodel/Identifiable;", "", "", "value", "<init>", "(Ljava/lang/String;II)V", "getValue", "()I", "OnAccount", "COD", "CreditCard", "getId", "()Ljava/lang/Integer;", "Companion", "libCCCDomainObjects"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum InvoicePaymentType implements Identifiable<Integer> {
    OnAccount(1),
    COD(2),
    CreditCard(3);

    private final int value;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    public static EnumEntries<InvoicePaymentType> getEntries() {
        return $ENTRIES;
    }

    InvoicePaymentType(int i) {
        this.value = i;
    }

    public final int getValue() {
        return this.value;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.cccis.framework.core.common.objectmodel.Identifiable
    public Integer getId() {
        return Integer.valueOf(this.value);
    }

    /* JADX INFO: compiled from: InvoicePaymentType.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/cccis/cccone/domainobjects/invoice/InvoicePaymentType$Companion;", "", "<init>", "()V", "fromValue", "Lcom/cccis/cccone/domainobjects/invoice/InvoicePaymentType;", "value", "", "libCCCDomainObjects"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final InvoicePaymentType fromValue(int value) {
            InvoicePaymentType next;
            Iterator<InvoicePaymentType> it = InvoicePaymentType.getEntries().iterator();
            while (it.hasNext()) {
                next = it.next();
                if (next.getValue() == value) {
                    return next;
                }
            }
            next = null;
            return next;
        }
    }
}
