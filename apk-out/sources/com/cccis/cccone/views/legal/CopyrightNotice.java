package com.cccis.cccone.views.legal;

import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: CopyrightNotices.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0007\u001a\u00020\bJ\u0006\u0010\t\u001a\u00020\bj\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\n"}, d2 = {"Lcom/cccis/cccone/views/legal/CopyrightNotice;", "", "<init>", "(Ljava/lang/String;I)V", "Ford", "FCA_US", "MOTOR", "displayTitle", "", "text", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum CopyrightNotice {
    Ford,
    FCA_US,
    MOTOR;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* JADX INFO: compiled from: CopyrightNotices.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[CopyrightNotice.values().length];
            try {
                iArr[CopyrightNotice.Ford.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[CopyrightNotice.FCA_US.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[CopyrightNotice.MOTOR.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static EnumEntries<CopyrightNotice> getEntries() {
        return $ENTRIES;
    }

    public final String displayTitle() {
        int i = WhenMappings.$EnumSwitchMapping$0[ordinal()];
        if (i == 1) {
            return "Ford";
        }
        if (i == 2) {
            return "FCA US";
        }
        if (i != 3) {
            throw new NoWhenBranchMatchedException();
        }
        return "MOTOR";
    }

    public final String text() {
        int i = WhenMappings.$EnumSwitchMapping$0[ordinal()];
        if (i == 1) {
            return CopyrightNoticeText.FordNotice;
        }
        if (i == 2) {
            return CopyrightNoticeText.INSTANCE.getFcaUsNotice();
        }
        if (i != 3) {
            throw new NoWhenBranchMatchedException();
        }
        return CopyrightNoticeText.INSTANCE.getMotorNotice();
    }
}
