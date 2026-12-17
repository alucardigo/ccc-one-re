package com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.common;

import android.app.Activity;
import com.cccis.cccone.p002domainobjects.WorkFileSopItem;
import com.cccis.cccone.p002domainobjects.WorkFileSopItemStatusType;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SopItemDetailActivity.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000<\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\u001a,\u0010\n\u001a\u00020\u000b*\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\b\b\u0002\u0010\u0013\u001a\u00020\u0014\u001a\"\u0010\u0015\u001a\u00020\u000b*\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012\u001a*\u0010\u0016\u001a\u00020\u000b*\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0011\u001a\u00020\u0012\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0003\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"REQUEST_SOP_DETAIL", "", "REQUEST_SOP_HISTORY", "REQUEST_SOP_ADD_NOTE", "SOP_ITEM_DETAIL_NEW_STATUS_KEY", "", "SOP_ITEM_DETAIL_KEY", "SAVED_STATE_NOTE", "SAVED_STATE_PHOTO_GUID", "SAVED_STATE_DASH_LIGHTS_DTO", "startSopItemDetailActivity", "", "Landroid/app/Activity;", "launcher", "Lcom/cccis/cccone/views/workFile/areas/checklistTab/sopItemDetail/common/SopItemActivityLauncher;", "sopItem", "Lcom/cccis/cccone/domainobjects/WorkFileSopItem;", "workfileId", "", "landscapeMode", "", "startSopItemHistoryActivity", "startSopItemAddNoteActivity", "newStatus", "Lcom/cccis/cccone/domainobjects/WorkFileSopItemStatusType;", "androidApp"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class SopItemDetailActivityKt {
    public static final int REQUEST_SOP_ADD_NOTE = 59664;
    public static final int REQUEST_SOP_DETAIL = 59662;
    public static final int REQUEST_SOP_HISTORY = 59663;
    public static final String SAVED_STATE_DASH_LIGHTS_DTO = "checklist_dash_lights_saved_state";
    public static final String SAVED_STATE_NOTE = "checklist_note_saved_state";
    public static final String SAVED_STATE_PHOTO_GUID = "checklist_photo_guid_saved_state";
    public static final String SOP_ITEM_DETAIL_KEY = "sop_item_detail_key";
    public static final String SOP_ITEM_DETAIL_NEW_STATUS_KEY = "sop_item_detail_new_status_key";

    public static /* synthetic */ void startSopItemDetailActivity$default(Activity activity, SopItemActivityLauncher sopItemActivityLauncher, WorkFileSopItem workFileSopItem, long j, boolean z, int i, Object obj) {
        if ((i & 8) != 0) {
            z = false;
        }
        startSopItemDetailActivity(activity, sopItemActivityLauncher, workFileSopItem, j, z);
    }

    public static final void startSopItemDetailActivity(Activity activity, SopItemActivityLauncher launcher, WorkFileSopItem sopItem, long j, boolean z) {
        Intrinsics.checkNotNullParameter(activity, "<this>");
        Intrinsics.checkNotNullParameter(launcher, "launcher");
        Intrinsics.checkNotNullParameter(sopItem, "sopItem");
        launcher.startSopItemDetailActivity(activity, sopItem, j, z);
    }

    public static final void startSopItemHistoryActivity(Activity activity, SopItemActivityLauncher launcher, WorkFileSopItem sopItem, long j) {
        Intrinsics.checkNotNullParameter(activity, "<this>");
        Intrinsics.checkNotNullParameter(launcher, "launcher");
        Intrinsics.checkNotNullParameter(sopItem, "sopItem");
        launcher.startSopItemHistoryActivity(activity, sopItem, j);
    }

    public static final void startSopItemAddNoteActivity(Activity activity, SopItemActivityLauncher launcher, WorkFileSopItem sopItem, WorkFileSopItemStatusType newStatus, long j) {
        Intrinsics.checkNotNullParameter(activity, "<this>");
        Intrinsics.checkNotNullParameter(launcher, "launcher");
        Intrinsics.checkNotNullParameter(sopItem, "sopItem");
        Intrinsics.checkNotNullParameter(newStatus, "newStatus");
        launcher.startSopItemAddNoteActivity(activity, sopItem, newStatus, j);
    }
}
