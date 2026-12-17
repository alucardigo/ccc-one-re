package com.cccis.cccone.views.workFile.areas.tlValuation.request;

import android.content.Context;
import android.content.Intent;
import com.cccis.cccone.rfmobilex.tlvaluation.viewModel.request.TLValuationRequestModel;
import com.cccis.cccone.views.workFile.common.WorkfileActivityBaseKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TLValuationRequestActivity.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u001a\u0010\u0002\u001a\u00020\u0003*\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"EXTRA_TL_VALUATION_MODEL_JSON", "", "startTlValuationRequestActivity", "", "Landroid/content/Context;", "workfileId", "", "model", "Lcom/cccis/cccone/rfmobilex/tlvaluation/viewModel/request/TLValuationRequestModel;", "androidApp"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class TLValuationRequestActivityKt {
    public static final String EXTRA_TL_VALUATION_MODEL_JSON = "TL_VALUATION_MODEL_JSON";

    public static final void startTlValuationRequestActivity(Context context, long j, TLValuationRequestModel model) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        Intrinsics.checkNotNullParameter(model, "model");
        Intent intent = new Intent(context, (Class<?>) TLValuationRequestActivity.class);
        intent.putExtra(WorkfileActivityBaseKt.EXTRA_WORKFILE_ID, j);
        intent.putExtra(EXTRA_TL_VALUATION_MODEL_JSON, model.toJson());
        context.startActivity(intent);
    }
}
