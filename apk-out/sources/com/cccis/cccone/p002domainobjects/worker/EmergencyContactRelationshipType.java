package com.cccis.cccone.p002domainobjects.worker;

import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: EmergencyContactRelationshipType.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u0000 \f2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\fB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\r"}, d2 = {"Lcom/cccis/cccone/domainobjects/worker/EmergencyContactRelationshipType;", "", "value", "", "<init>", "(Ljava/lang/String;II)V", "getValue", "()I", "Spouse", "Relative", "Friend", "Other", "Companion", "libCCCDomainObjects"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum EmergencyContactRelationshipType {
    Spouse(1),
    Relative(2),
    Friend(3),
    Other(4);

    private final int value;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    public static EnumEntries<EmergencyContactRelationshipType> getEntries() {
        return $ENTRIES;
    }

    EmergencyContactRelationshipType(int i) {
        this.value = i;
    }

    public final int getValue() {
        return this.value;
    }

    /* JADX INFO: compiled from: EmergencyContactRelationshipType.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0005¨\u0006\u000b"}, d2 = {"Lcom/cccis/cccone/domainobjects/worker/EmergencyContactRelationshipType$Companion;", "", "<init>", "()V", "fromValue", "Lcom/cccis/cccone/domainobjects/worker/EmergencyContactRelationshipType;", "value", "", "toString", "", "type", "libCCCDomainObjects"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {

        /* JADX INFO: compiled from: EmergencyContactRelationshipType.kt */
        @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
        public static final /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[EmergencyContactRelationshipType.values().length];
                try {
                    iArr[EmergencyContactRelationshipType.Spouse.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[EmergencyContactRelationshipType.Relative.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[EmergencyContactRelationshipType.Friend.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[EmergencyContactRelationshipType.Other.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final EmergencyContactRelationshipType fromValue(int value) {
            for (EmergencyContactRelationshipType emergencyContactRelationshipType : EmergencyContactRelationshipType.values()) {
                if (emergencyContactRelationshipType.getValue() == value) {
                    return emergencyContactRelationshipType;
                }
            }
            return null;
        }

        public final String toString(EmergencyContactRelationshipType type) {
            Intrinsics.checkNotNullParameter(type, "type");
            int i = WhenMappings.$EnumSwitchMapping$0[type.ordinal()];
            if (i == 1) {
                return "Spouse";
            }
            if (i == 2) {
                return "Relative";
            }
            if (i == 3) {
                return "Friend";
            }
            if (i != 4) {
                throw new NoWhenBranchMatchedException();
            }
            return "Other";
        }
    }
}
