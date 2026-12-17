package com.cccis.cccone.views.workFile.areas.overview;

import android.app.Activity;
import com.cccis.cccone.views.workFile.areas.overview.viewModels.OverviewContactDetailsViewModel;
import com.cccis.framework.ui.R;
import com.cccis.framework.ui.android.base.SingleFragmentActivityKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: OverviewContactDetailsViewController.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u0012\u0010\u0002\u001a\u00020\u0003*\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"CONTACT_DETAILS_PARCEL_KEY", "", "startContactDetailsActivity", "", "Landroid/app/Activity;", "viewModel", "Lcom/cccis/cccone/views/workFile/areas/overview/viewModels/OverviewContactDetailsViewModel;", "androidApp"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class OverviewContactDetailsViewControllerKt {
    private static final String CONTACT_DETAILS_PARCEL_KEY = "key-overview-contact-details";

    public static final void startContactDetailsActivity(Activity activity, final OverviewContactDetailsViewModel viewModel) {
        Intrinsics.checkNotNullParameter(activity, "<this>");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Activity activity2 = activity;
        activity.startActivityForResult(SingleFragmentActivityKt.createIntentForSingleFragmentActivity(activity2, OverviewContactDetailsViewController.class, Integer.valueOf(WorkfileOverviewViewControllerKt.getOVERVIEW_DETAILS_THEME()), new Function0() { // from class: com.cccis.cccone.views.workFile.areas.overview.OverviewContactDetailsViewControllerKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return OverviewContactDetailsViewController.INSTANCE.createArgsBundle(viewModel);
            }
        }), -1);
        activity.overridePendingTransition(R.anim.slide_in_right, R.anim.hold);
    }
}
