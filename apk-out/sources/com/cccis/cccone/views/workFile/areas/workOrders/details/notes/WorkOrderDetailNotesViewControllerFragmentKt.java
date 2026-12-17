package com.cccis.cccone.views.workFile.areas.workOrders.details.notes;

import android.app.Activity;
import com.cccis.cccone.R;
import com.cccis.framework.ui.android.base.SingleFragmentActivityKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WorkOrderDetailNotesViewControllerFragment.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000 \n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\u001a\u0012\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004\"\u000e\u0010\u0005\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000\"\u0016\u0010\u0007\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n\"\u0016\u0010\u000b\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\n¨\u0006\r"}, d2 = {"startWorkOrderDetailNoteActivity", "", "Landroid/app/Activity;", "viewModel", "Lcom/cccis/cccone/views/workFile/areas/workOrders/details/notes/WorkOrderDetailNotesViewModel;", "WORKORDER_DETAIL_NOTE_PARCEL_KEY", "", "WORKORDER_DETAIL_NOTE_TITLE_COLOR", "", "getWORKORDER_DETAIL_NOTE_TITLE_COLOR", "()I", "WORKORDER_DETAIL_NOTE_THEME", "getWORKORDER_DETAIL_NOTE_THEME", "androidApp"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class WorkOrderDetailNotesViewControllerFragmentKt {
    private static final String WORKORDER_DETAIL_NOTE_PARCEL_KEY = "key-workorder-detail-note";
    private static final int WORKORDER_DETAIL_NOTE_TITLE_COLOR = R.color.overview_details_title_text_color;
    private static final int WORKORDER_DETAIL_NOTE_THEME = R.style.AppTheme_NoActionBar_NoTitle_TranslucentDecor_Light_SecondaryBg;

    public static final void startWorkOrderDetailNoteActivity(Activity activity, final WorkOrderDetailNotesViewModel viewModel) {
        Intrinsics.checkNotNullParameter(activity, "<this>");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Activity activity2 = activity;
        activity.startActivityForResult(SingleFragmentActivityKt.createIntentForSingleFragmentActivity(activity2, WorkOrderDetailNotesViewControllerFragment.class, Integer.valueOf(WORKORDER_DETAIL_NOTE_THEME), new Function0() { // from class: com.cccis.cccone.views.workFile.areas.workOrders.details.notes.WorkOrderDetailNotesViewControllerFragmentKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return WorkOrderDetailNotesViewControllerFragment.INSTANCE.createArgsBundle(viewModel);
            }
        }), -1);
        activity.overridePendingTransition(com.cccis.framework.ui.R.anim.slide_in_right, com.cccis.framework.ui.R.anim.hold);
    }

    public static final int getWORKORDER_DETAIL_NOTE_TITLE_COLOR() {
        return WORKORDER_DETAIL_NOTE_TITLE_COLOR;
    }

    public static final int getWORKORDER_DETAIL_NOTE_THEME() {
        return WORKORDER_DETAIL_NOTE_THEME;
    }
}
