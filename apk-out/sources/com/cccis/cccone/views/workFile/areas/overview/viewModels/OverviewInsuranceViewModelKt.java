package com.cccis.cccone.views.workFile.areas.overview.viewModels;

import com.cccis.cccone.R;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: OverviewInsuranceViewModel.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002¨\u0006\u0003"}, d2 = {"toInsuranceDetails", "Lcom/cccis/cccone/views/workFile/areas/overview/viewModels/OverviewInsuranceDetailsViewModel;", "Lcom/cccis/cccone/views/workFile/areas/overview/viewModels/OverviewInsuranceViewModel;", "androidApp"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class OverviewInsuranceViewModelKt {
    public static final OverviewInsuranceDetailsViewModel toInsuranceDetails(OverviewInsuranceViewModel overviewInsuranceViewModel) {
        Intrinsics.checkNotNullParameter(overviewInsuranceViewModel, "<this>");
        return OverviewInsuranceDetailsViewModel.INSTANCE.create(overviewInsuranceViewModel.getResolver().getString(R.string.title_activity_insurance_detail), overviewInsuranceViewModel.getContact(), overviewInsuranceViewModel.getClaim(), overviewInsuranceViewModel.getResolver());
    }
}
