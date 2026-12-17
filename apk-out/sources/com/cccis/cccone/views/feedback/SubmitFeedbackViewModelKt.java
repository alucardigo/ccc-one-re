package com.cccis.cccone.views.feedback;

import com.cccis.cccone.domainObjects.rfcloud.ClientInfo;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SubmitFeedbackViewModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\u001a\n\u0010\u0003\u001a\u00020\u0004*\u00020\u0005\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"POSTPONE_DELAY_DAYS", "", "SUCCESSFUL_REVIEW_DELAY_DAYS", "getAdditionalInfoWithSubmitFeedback", "", "Lcom/cccis/cccone/domainObjects/rfcloud/ClientInfo;", "androidApp"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class SubmitFeedbackViewModelKt {
    public static final long POSTPONE_DELAY_DAYS = 30;
    public static final long SUCCESSFUL_REVIEW_DELAY_DAYS = 365;

    public static final String getAdditionalInfoWithSubmitFeedback(ClientInfo clientInfo) {
        Intrinsics.checkNotNullParameter(clientInfo, "<this>");
        return clientInfo.getDevice() + "\n" + clientInfo.getOsVersion() + "\n" + clientInfo.getApplicationVersion() + "\n";
    }
}
