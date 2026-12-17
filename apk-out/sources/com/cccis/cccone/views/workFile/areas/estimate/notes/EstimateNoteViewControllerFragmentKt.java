package com.cccis.cccone.views.workFile.areas.estimate.notes;

import android.app.Activity;
import com.cccis.cccone.R;
import com.cccis.framework.ui.android.base.SingleFragmentActivityKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: EstimateNoteViewControllerFragment.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000 \n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u0012\u0010\b\u001a\u00020\t*\u00020\n2\u0006\u0010\u000b\u001a\u00020\f\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\u0005\"\u0016\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\u0005¨\u0006\r"}, d2 = {"ESTIMATE_NOTE_PARCEL_KEY", "", "ESTIMATE_NOTE_TITLE_COLOR", "", "getESTIMATE_NOTE_TITLE_COLOR", "()I", "ESTIMATE_NOTE_THEME", "getESTIMATE_NOTE_THEME", "startEstimateNoteActivity", "", "Landroid/app/Activity;", "viewModel", "Lcom/cccis/cccone/views/workFile/areas/estimate/notes/EstimateLineNoteViewModel;", "androidApp"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class EstimateNoteViewControllerFragmentKt {
    private static final String ESTIMATE_NOTE_PARCEL_KEY = "key-estimate-note";
    private static final int ESTIMATE_NOTE_TITLE_COLOR = R.color.overview_details_title_text_color;
    private static final int ESTIMATE_NOTE_THEME = R.style.AppTheme_NoActionBar_NoTitle_TranslucentDecor_Light_SecondaryBg;

    public static final int getESTIMATE_NOTE_TITLE_COLOR() {
        return ESTIMATE_NOTE_TITLE_COLOR;
    }

    public static final int getESTIMATE_NOTE_THEME() {
        return ESTIMATE_NOTE_THEME;
    }

    public static final void startEstimateNoteActivity(Activity activity, final EstimateLineNoteViewModel viewModel) {
        Intrinsics.checkNotNullParameter(activity, "<this>");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Activity activity2 = activity;
        activity.startActivityForResult(SingleFragmentActivityKt.createIntentForSingleFragmentActivity(activity2, EstimateNoteViewControllerFragment.class, Integer.valueOf(ESTIMATE_NOTE_THEME), new Function0() { // from class: com.cccis.cccone.views.workFile.areas.estimate.notes.EstimateNoteViewControllerFragmentKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return EstimateNoteViewControllerFragment.INSTANCE.createArgsBundle(viewModel);
            }
        }), -1);
        activity.overridePendingTransition(com.cccis.framework.ui.R.anim.slide_in_right, com.cccis.framework.ui.R.anim.hold);
    }
}
