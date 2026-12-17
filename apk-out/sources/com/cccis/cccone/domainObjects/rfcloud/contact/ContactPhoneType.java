package com.cccis.cccone.domainObjects.rfcloud.contact;

import androidx.webkit.UserAgentMetadata;
import com.cccis.cccone.domainObjects.eaas.contact.ModernPhoneType;
import com.cccis.cccone.xrfmobile.core.p001enum.RawRepresentable;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;

/* JADX INFO: compiled from: ContactPhoneType.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0010\n\u0002\b\f\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0087\u0081\u0002\u0018\u0000 \u00112\b\u0012\u0004\u0012\u00020\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0003:\u0001\u0011B\u0011\b\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\n\u0010\u000f\u001a\u00020\u0010H\u0096\u0080\u0004R\u0014\u0010\u0004\u001a\u00020\u0002X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000e¨\u0006\u0012"}, d2 = {"Lcom/cccis/cccone/domainObjects/rfcloud/contact/ContactPhoneType;", "Lcom/cccis/cccone/xrfmobile/core/enum/RawRepresentable;", "", "", "rawValue", "<init>", "(Ljava/lang/String;II)V", "getRawValue", "()Ljava/lang/Integer;", "Business", UserAgentMetadata.FORM_FACTOR_MOBILE, "Day", "Evening", "Fax", "Other", "toString", "", "Companion", "domainObjects"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Serializable(with = ContactPhoneTypeSerializer.class)
public enum ContactPhoneType implements RawRepresentable<Integer> {
    Business(1),
    Mobile(2),
    Day(3),
    Evening(4),
    Fax(5),
    Other(6);

    private final int rawValue;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: compiled from: ContactPhoneType.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ContactPhoneType.values().length];
            try {
                iArr[ContactPhoneType.Business.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ContactPhoneType.Mobile.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ContactPhoneType.Day.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[ContactPhoneType.Evening.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[ContactPhoneType.Fax.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[ContactPhoneType.Other.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static EnumEntries<ContactPhoneType> getEntries() {
        return $ENTRIES;
    }

    ContactPhoneType(int i) {
        this.rawValue = i;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.cccis.cccone.xrfmobile.core.p001enum.RawRepresentable
    public Integer getRawValue() {
        return Integer.valueOf(this.rawValue);
    }

    @Override // java.lang.Enum
    public String toString() {
        switch (WhenMappings.$EnumSwitchMapping$0[ordinal()]) {
            case 1:
                return "Business";
            case 2:
                return UserAgentMetadata.FORM_FACTOR_MOBILE;
            case 3:
                return "Day";
            case 4:
                return "Evening";
            case 5:
                return "Fax";
            case 6:
                return "Other";
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    /* JADX INFO: compiled from: ContactPhoneType.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007J\u0017\u0010\b\u001a\u0004\u0018\u00010\u00052\b\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0002\u0010\u000bJ\u0012\u0010\f\u001a\u0004\u0018\u00010\u00052\b\u0010\r\u001a\u0004\u0018\u00010\u000eJ\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00050\u0010¨\u0006\u0011"}, d2 = {"Lcom/cccis/cccone/domainObjects/rfcloud/contact/ContactPhoneType$Companion;", "", "<init>", "()V", "fromModernPhoneType", "Lcom/cccis/cccone/domainObjects/rfcloud/contact/ContactPhoneType;", "type", "Lcom/cccis/cccone/domainObjects/eaas/contact/ModernPhoneType;", "fromRawValue", "value", "", "(Ljava/lang/Integer;)Lcom/cccis/cccone/domainObjects/rfcloud/contact/ContactPhoneType;", "fromName", "name", "", "serializer", "Lkotlinx/serialization/KSerializer;", "domainObjects"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final KSerializer<ContactPhoneType> serializer() {
            return ContactPhoneTypeSerializer.INSTANCE;
        }

        public final ContactPhoneType fromModernPhoneType(ModernPhoneType type) {
            ContactPhoneType next;
            if (type == ModernPhoneType.Home) {
                return ContactPhoneType.Evening;
            }
            Iterator<ContactPhoneType> it = ContactPhoneType.getEntries().iterator();
            while (it.hasNext()) {
                next = it.next();
                ContactPhoneType contactPhoneType = next;
                if (type != null && contactPhoneType.getRawValue().intValue() == type.getRawValue().intValue()) {
                    return next;
                }
            }
            next = null;
            return next;
        }

        public final ContactPhoneType fromRawValue(Integer value) {
            ContactPhoneType next;
            Iterator<ContactPhoneType> it = ContactPhoneType.getEntries().iterator();
            while (it.hasNext()) {
                next = it.next();
                int iIntValue = next.getRawValue().intValue();
                if (value != null && iIntValue == value.intValue()) {
                    return next;
                }
            }
            next = null;
            return next;
        }

        public final ContactPhoneType fromName(String name) {
            ContactPhoneType next;
            Iterator<ContactPhoneType> it = ContactPhoneType.getEntries().iterator();
            while (it.hasNext()) {
                next = it.next();
                if (Intrinsics.areEqual(next.name(), name)) {
                    return next;
                }
            }
            next = null;
            return next;
        }
    }
}
