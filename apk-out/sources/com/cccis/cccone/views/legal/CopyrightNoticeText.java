package com.cccis.cccone.views.legal;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: CopyrightNoticesText.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0007\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/cccis/cccone/views/legal/CopyrightNoticeText;", "", "<init>", "()V", "Companion", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class CopyrightNoticeText {
    public static final int $stable = 0;
    public static final String FordNotice = "This product contains copyrighted and other protected material owned by Ford Motor Company. Unauthorized use or reproduction, in whole or in part, is prohibited.";

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String FcaUsNotice = CopyrightNoticesTextKt.fcaUsNotice;
    private static final String MotorNotice = CopyrightNoticesTextKt.motorNotice;

    /* JADX INFO: compiled from: CopyrightNoticesText.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u0011\u0010\t\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u0007¨\u0006\u000b"}, d2 = {"Lcom/cccis/cccone/views/legal/CopyrightNoticeText$Companion;", "", "<init>", "()V", "FcaUsNotice", "", "getFcaUsNotice", "()Ljava/lang/String;", "FordNotice", "MotorNotice", "getMotorNotice", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final String getFcaUsNotice() {
            return CopyrightNoticeText.FcaUsNotice;
        }

        public final String getMotorNotice() {
            return CopyrightNoticeText.MotorNotice;
        }
    }
}
