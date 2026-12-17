package com.cccis.cccone.views.workFile.areas.estimate;

import android.app.Activity;
import android.content.Intent;
import com.cccis.cccone.views.workFile.areas.jumpstart.JumpstartActivity;
import com.cccis.cccone.views.workFile.areas.jumpstart.JumpstartActivityKt;
import com.cccis.cccone.views.workFile.common.WorkfileActivityBaseKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: EstimateViewController.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\u001a\u0012\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004¨\u0006\u0005"}, d2 = {"startJumpstartActivity", "", "Landroid/app/Activity;", "workfileId", "", "androidApp"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class EstimateViewControllerKt {
    public static final void startJumpstartActivity(Activity activity, long j) {
        Intrinsics.checkNotNullParameter(activity, "<this>");
        activity.startActivityForResult(new Intent(activity, (Class<?>) JumpstartActivity.class).putExtra(WorkfileActivityBaseKt.EXTRA_WORKFILE_ID, j), JumpstartActivityKt.JUMPSTART_REQUEST_CODE);
    }
}
