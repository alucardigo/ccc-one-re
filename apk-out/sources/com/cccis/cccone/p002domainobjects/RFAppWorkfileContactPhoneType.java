package com.cccis.cccone.p002domainobjects;

import androidx.webkit.UserAgentMetadata;
import com.cccis.framework.core.common.objectmodel.Identifiable;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: WorkfileContact.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0010\n\u0002\b\r\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0081\u0002\u0018\u0000 \u00122\b\u0012\u0004\u0012\u00020\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0003:\u0001\u0012B\u0011\b\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\r\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0002\u0010\u000fJ\n\u0010\u0010\u001a\u00020\u0011H\u0096\u0080\u0004R\u0011\u0010\u0004\u001a\u00020\u0002¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000e¨\u0006\u0013"}, d2 = {"Lcom/cccis/cccone/domainobjects/RFAppWorkfileContactPhoneType;", "Lcom/cccis/framework/core/common/objectmodel/Identifiable;", "", "", "id", "<init>", "(Ljava/lang/String;II)V", "getId", "()I", "Business", UserAgentMetadata.FORM_FACTOR_MOBILE, "Day", "Evening", "Fax", "Other", "()Ljava/lang/Integer;", "toString", "", "Companion", "libCCCDomainObjects"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum RFAppWorkfileContactPhoneType implements Identifiable<Integer> {
    Business(1),
    Mobile(2),
    Day(3),
    Evening(4),
    Fax(5),
    Other(6);

    private final int id;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    public static EnumEntries<RFAppWorkfileContactPhoneType> getEntries() {
        return $ENTRIES;
    }

    RFAppWorkfileContactPhoneType(int i) {
        this.id = i;
    }

    public final int getId() {
        return this.id;
    }

    @Override // com.cccis.framework.core.common.objectmodel.Identifiable
    public Integer getId() {
        return Integer.valueOf(this.id);
    }

    @Override // java.lang.Enum
    public String toString() {
        return name();
    }

    /* JADX INFO: compiled from: WorkfileContact.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/cccis/cccone/domainobjects/RFAppWorkfileContactPhoneType$Companion;", "", "<init>", "()V", "fromInt", "Lcom/cccis/cccone/domainobjects/RFAppWorkfileContactPhoneType;", "value", "", "libCCCDomainObjects"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final RFAppWorkfileContactPhoneType fromInt(int value) {
            RFAppWorkfileContactPhoneType next;
            Iterator<RFAppWorkfileContactPhoneType> it = RFAppWorkfileContactPhoneType.getEntries().iterator();
            while (it.hasNext()) {
                next = it.next();
                if (next.getId() == value) {
                    return next;
                }
            }
            next = null;
            return next;
        }
    }
}
