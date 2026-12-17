package com.cccis.cccone.domainObjects.eaas.contact;

import androidx.webkit.UserAgentMetadata;
import com.cccis.cccone.constants.EventNames;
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
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.EnumsKt;

/* JADX INFO: compiled from: ModernPhoneType.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0010\n\u0002\b\f\b\u0087\u0081\u0002\u0018\u0000 \u000e2\b\u0012\u0004\u0012\u00020\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0003:\u0001\u000eB\u0011\b\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0004\u001a\u00020\u0002X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u000f"}, d2 = {"Lcom/cccis/cccone/domainObjects/eaas/contact/ModernPhoneType;", "Lcom/cccis/cccone/xrfmobile/core/enum/RawRepresentable;", "", "", "rawValue", "<init>", "(Ljava/lang/String;II)V", "getRawValue", "()Ljava/lang/Integer;", "Business", UserAgentMetadata.FORM_FACTOR_MOBILE, "Fax", "Other", EventNames.Categories.EVENT_CATEGORY_NAME_HOME, "Companion", "domainObjects"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Serializable
public enum ModernPhoneType implements RawRepresentable<Integer> {
    Business(1),
    Mobile(2),
    Fax(5),
    Other(6),
    Home(9);

    private final int rawValue;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Lazy<KSerializer<Object>> $cachedSerializer$delegate = LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.domainObjects.eaas.contact.ModernPhoneType$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return ModernPhoneType._init_$_anonymous_();
        }
    });

    public static EnumEntries<ModernPhoneType> getEntries() {
        return $ENTRIES;
    }

    ModernPhoneType(int i) {
        this.rawValue = i;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.cccis.cccone.xrfmobile.core.p001enum.RawRepresentable
    public Integer getRawValue() {
        return Integer.valueOf(this.rawValue);
    }

    /* JADX INFO: compiled from: ModernPhoneType.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\bJ\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\n¨\u0006\u000b"}, d2 = {"Lcom/cccis/cccone/domainObjects/eaas/contact/ModernPhoneType$Companion;", "", "<init>", "()V", "fromRawValue", "Lcom/cccis/cccone/domainObjects/eaas/contact/ModernPhoneType;", "rawValue", "", "(Ljava/lang/Integer;)Lcom/cccis/cccone/domainObjects/eaas/contact/ModernPhoneType;", "serializer", "Lkotlinx/serialization/KSerializer;", "domainObjects"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        private final /* synthetic */ KSerializer get$cachedSerializer() {
            return (KSerializer) ModernPhoneType.$cachedSerializer$delegate.getValue();
        }

        public final KSerializer<ModernPhoneType> serializer() {
            return get$cachedSerializer();
        }

        public final ModernPhoneType fromRawValue(Integer rawValue) {
            ModernPhoneType next;
            Iterator<ModernPhoneType> it = ModernPhoneType.getEntries().iterator();
            while (it.hasNext()) {
                next = it.next();
                int iIntValue = next.getRawValue().intValue();
                if (rawValue != null && iIntValue == rawValue.intValue()) {
                    return next;
                }
            }
            next = null;
            return next;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _init_$_anonymous_() {
        return EnumsKt.createAnnotatedEnumSerializer("com.cccis.cccone.domainObjects.eaas.contact.ModernPhoneType", values(), new String[]{"Business", UserAgentMetadata.FORM_FACTOR_MOBILE, "Fax", "Other", EventNames.Categories.EVENT_CATEGORY_NAME_HOME}, new Annotation[][]{null, null, null, null, null}, null);
    }
}
