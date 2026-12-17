package com.cccis.cccone.views.workFile.areas.totalLoss;

import android.app.Activity;
import android.content.Intent;
import com.cccis.cccone.views.workFile.common.WorkfileActivityBaseKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TotalLossActivity.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000$\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0000\u001a\u001a\u0010\u0004\u001a\u00020\u0005*\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0003X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {TotalLossActivityKt.EXTRA_JUMPSTART_AVAILABLE, "", "TOTAL_LOSS_REQUEST_CODE", "", "startTotalLossActivity", "", "Landroid/app/Activity;", "workfileId", "", "jumpStartPermitted", "", "androidApp"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class TotalLossActivityKt {
    public static final String EXTRA_JUMPSTART_AVAILABLE = "EXTRA_JUMPSTART_AVAILABLE";
    public static final int TOTAL_LOSS_REQUEST_CODE = 9002;

    public static final void startTotalLossActivity(Activity activity, long j, boolean z) {
        Intrinsics.checkNotNullParameter(activity, "<this>");
        Intent intent = new Intent(activity, (Class<?>) TotalLossActivity.class);
        intent.putExtra(WorkfileActivityBaseKt.EXTRA_WORKFILE_ID, j);
        intent.putExtra(EXTRA_JUMPSTART_AVAILABLE, z);
        activity.startActivityForResult(intent, TOTAL_LOSS_REQUEST_CODE);
    }
}
