package com.cccis.cccone.rfmobilex.parts.invoicing.domainObject.invoiceScan;

import com.cccis.cccone.xrfmobile.core.p001enum.RawRepresentable;
import java.lang.annotation.Annotation;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.text.StringsKt;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.EnumsKt;

/* JADX INFO: compiled from: InvoiceScanFlagReason.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0010\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\f\b\u0087\u0081\u0002\u0018\u0000 \u00112\b\u0012\u0004\u0012\u00020\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0003:\u0001\u0011B\u0019\b\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u0004\u001a\u00020\u0002X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010¨\u0006\u0012"}, d2 = {"Lcom/cccis/cccone/rfmobilex/parts/invoicing/domainObject/invoiceScan/InvoiceScanFlagReason;", "Lcom/cccis/cccone/xrfmobile/core/enum/RawRepresentable;", "", "", "rawValue", "description", "", "<init>", "(Ljava/lang/String;IILjava/lang/String;)V", "getRawValue", "()Ljava/lang/Integer;", "getDescription", "()Ljava/lang/String;", "MissingFromOrder", "ReceivedDamaged", "ReturnNotOrdered", "ReturnDamaged", "Companion", "parts"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Serializable
public enum InvoiceScanFlagReason implements RawRepresentable<Integer> {
    MissingFromOrder(1, "Missing from order"),
    ReceivedDamaged(2, "Receive - Damaged"),
    ReturnNotOrdered(3, "Return - Not ordered"),
    ReturnDamaged(4, "Return - Damaged");

    private final String description;
    private final int rawValue;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Lazy<KSerializer<Object>> $cachedSerializer$delegate = LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.rfmobilex.parts.invoicing.domainObject.invoiceScan.InvoiceScanFlagReason$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return InvoiceScanFlagReason._init_$_anonymous_();
        }
    });

    public static EnumEntries<InvoiceScanFlagReason> getEntries() {
        return $ENTRIES;
    }

    InvoiceScanFlagReason(int i, String str) {
        this.rawValue = i;
        this.description = str;
    }

    public final String getDescription() {
        return this.description;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.cccis.cccone.xrfmobile.core.p001enum.RawRepresentable
    public Integer getRawValue() {
        return Integer.valueOf(this.rawValue);
    }

    /* JADX INFO: compiled from: InvoiceScanFlagReason.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007J\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\t¨\u0006\n"}, d2 = {"Lcom/cccis/cccone/rfmobilex/parts/invoicing/domainObject/invoiceScan/InvoiceScanFlagReason$Companion;", "", "<init>", "()V", "fromString", "Lcom/cccis/cccone/rfmobilex/parts/invoicing/domainObject/invoiceScan/InvoiceScanFlagReason;", "value", "", "serializer", "Lkotlinx/serialization/KSerializer;", "parts"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        private final /* synthetic */ KSerializer get$cachedSerializer() {
            return (KSerializer) InvoiceScanFlagReason.$cachedSerializer$delegate.getValue();
        }

        public final KSerializer<InvoiceScanFlagReason> serializer() {
            return get$cachedSerializer();
        }

        public final InvoiceScanFlagReason fromString(String value) {
            InvoiceScanFlagReason next;
            Iterator<InvoiceScanFlagReason> it = InvoiceScanFlagReason.getEntries().iterator();
            while (it.hasNext()) {
                next = it.next();
                if (StringsKt.equals(next.name(), value, true)) {
                    return next;
                }
            }
            next = null;
            return next;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _init_$_anonymous_() {
        return EnumsKt.createAnnotatedEnumSerializer("com.cccis.cccone.rfmobilex.parts.invoicing.domainObject.invoiceScan.InvoiceScanFlagReason", values(), new String[]{"MissingFromOrder", "ReceivedDamaged", "ReturnNotOrdered", "ReturnDamaged"}, new Annotation[][]{null, null, null, null}, null);
    }
}
