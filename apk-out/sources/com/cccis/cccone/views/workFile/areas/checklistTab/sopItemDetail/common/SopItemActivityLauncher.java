package com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.common;

import android.app.Activity;
import android.content.Intent;
import com.cccis.cccone.p002domainobjects.WorkFileSopItem;
import com.cccis.cccone.p002domainobjects.WorkFileSopItemStatusType;
import com.cccis.cccone.views.workFile.common.WorkfileActivityBaseKt;
import com.cccis.framework.ui.android.BaseActivityKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SopItemDetailActivity.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J>\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u0011H\u0002J(\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u0010\u001a\u00020\u0011J\u001e\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rJ&\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\r¨\u0006\u0015"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/checklistTab/sopItemDetail/common/SopItemActivityLauncher;", "", "<init>", "()V", "startSopItemActivity", "", "activity", "Landroid/app/Activity;", "requestCode", "", "sopItem", "Lcom/cccis/cccone/domainobjects/WorkFileSopItem;", "workfileId", "", "newStatus", "Lcom/cccis/cccone/domainobjects/WorkFileSopItemStatusType;", "landscapeMode", "", "startSopItemDetailActivity", "startSopItemHistoryActivity", "startSopItemAddNoteActivity", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class SopItemActivityLauncher {
    public static final int $stable = 0;

    static /* synthetic */ void startSopItemActivity$default(SopItemActivityLauncher sopItemActivityLauncher, Activity activity, int i, WorkFileSopItem workFileSopItem, long j, WorkFileSopItemStatusType workFileSopItemStatusType, boolean z, int i2, Object obj) {
        if ((i2 & 16) != 0) {
            workFileSopItemStatusType = null;
        }
        sopItemActivityLauncher.startSopItemActivity(activity, i, workFileSopItem, j, workFileSopItemStatusType, (i2 & 32) != 0 ? false : z);
    }

    private final void startSopItemActivity(Activity activity, int requestCode, WorkFileSopItem sopItem, long workfileId, WorkFileSopItemStatusType newStatus, boolean landscapeMode) {
        Intent intent = new Intent(activity, (Class<?>) SopItemDetailActivity.class);
        intent.addFlags(67108864);
        intent.putExtra(SopItemDetailActivityKt.SOP_ITEM_DETAIL_KEY, SopItemDetailDtoKt.toDto(sopItem));
        intent.putExtra(WorkfileActivityBaseKt.EXTRA_WORKFILE_ID, workfileId);
        intent.putExtra(BaseActivityKt.REQUEST_CODE_KEY, requestCode);
        if (newStatus != null) {
            Integer value = newStatus.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getId(...)");
            intent.putExtra(SopItemDetailActivityKt.SOP_ITEM_DETAIL_NEW_STATUS_KEY, value.intValue());
        }
        if (landscapeMode) {
            intent.putExtra(BaseActivityKt.LANDSCAPE_KEY, true);
        }
        activity.startActivityForResult(intent, requestCode);
    }

    public static /* synthetic */ void startSopItemDetailActivity$default(SopItemActivityLauncher sopItemActivityLauncher, Activity activity, WorkFileSopItem workFileSopItem, long j, boolean z, int i, Object obj) {
        if ((i & 8) != 0) {
            z = false;
        }
        sopItemActivityLauncher.startSopItemDetailActivity(activity, workFileSopItem, j, z);
    }

    public final void startSopItemDetailActivity(Activity activity, WorkFileSopItem sopItem, long workfileId, boolean landscapeMode) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(sopItem, "sopItem");
        startSopItemActivity(activity, SopItemDetailActivityKt.REQUEST_SOP_DETAIL, sopItem, workfileId, null, landscapeMode);
    }

    public final void startSopItemHistoryActivity(Activity activity, WorkFileSopItem sopItem, long workfileId) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(sopItem, "sopItem");
        startSopItemActivity$default(this, activity, SopItemDetailActivityKt.REQUEST_SOP_HISTORY, sopItem, workfileId, null, false, 48, null);
    }

    public final void startSopItemAddNoteActivity(Activity activity, WorkFileSopItem sopItem, WorkFileSopItemStatusType newStatus, long workfileId) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(sopItem, "sopItem");
        Intrinsics.checkNotNullParameter(newStatus, "newStatus");
        startSopItemActivity$default(this, activity, SopItemDetailActivityKt.REQUEST_SOP_ADD_NOTE, sopItem, workfileId, newStatus, false, 32, null);
    }
}
