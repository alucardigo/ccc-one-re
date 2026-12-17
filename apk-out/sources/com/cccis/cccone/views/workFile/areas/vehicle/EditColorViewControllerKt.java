package com.cccis.cccone.views.workFile.areas.vehicle;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Parcelable;
import com.cccis.cccone.R;
import com.cccis.cccone.views.workFile.areas.vehicle.viewModels.ColorPickerViewModel;
import com.cccis.framework.core.android.base.ContextExtensionsKt;
import com.cccis.framework.ui.android.base.SingleFragmentActivityKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: EditColorViewController.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0012\u0010\u0003\u001a\u00020\u0004*\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007\u001a\u0012\u0010\b\u001a\u00020\u0004*\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007\u001a\u001a\u0010\t\u001a\u00020\u0004*\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u0001\u001a\n\u0010\u000b\u001a\u00020\f*\u00020\r\u001a\u0012\u0010\u000e\u001a\u00020\u000f*\u00020\u00102\u0006\u0010\u0011\u001a\u00020\f\u001a\u001c\u0010\u0012\u001a\u00020\u0010*\u00020\u00102\u0006\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\u000fH\u0002\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"EDIT_INTERIOR_COLOR_REQUEST_CODE", "", "EDIT_EXTERIOR_COLOR_REQUEST_CODE", "startEditExteriorColorActivity", "", "Landroid/app/Activity;", "viewModel", "Lcom/cccis/cccone/views/workFile/areas/vehicle/viewModels/ColorPickerViewModel;", "startEditInteriorColorActivity", "startEditColorActivity", "requestCode", "editColorIntentKey", "", "Landroid/content/Context;", "getColorPickerResult", "Lcom/cccis/cccone/views/workFile/areas/vehicle/ColorPickerResult;", "Landroid/content/Intent;", "intentKey", "setResult", "result", "androidApp"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class EditColorViewControllerKt {
    public static final int EDIT_EXTERIOR_COLOR_REQUEST_CODE = 828;
    public static final int EDIT_INTERIOR_COLOR_REQUEST_CODE = 284;

    public static final void startEditExteriorColorActivity(Activity activity, ColorPickerViewModel viewModel) {
        Intrinsics.checkNotNullParameter(activity, "<this>");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        startEditColorActivity(activity, viewModel, EDIT_EXTERIOR_COLOR_REQUEST_CODE);
    }

    public static final void startEditInteriorColorActivity(Activity activity, ColorPickerViewModel viewModel) {
        Intrinsics.checkNotNullParameter(activity, "<this>");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        startEditColorActivity(activity, viewModel, EDIT_INTERIOR_COLOR_REQUEST_CODE);
    }

    public static final void startEditColorActivity(final Activity activity, final ColorPickerViewModel viewModel, int i) {
        Intrinsics.checkNotNullParameter(activity, "<this>");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Activity activity2 = activity;
        activity.startActivityForResult(SingleFragmentActivityKt.createIntentForSingleFragmentActivity(activity2, EditColorViewController.class, Integer.valueOf(WorkFileVehicleViewControllerKt.getVEHICLE_EDIT_THEME()), new Function0() { // from class: com.cccis.cccone.views.workFile.areas.vehicle.EditColorViewControllerKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return EditColorViewController.Companion.createColorArgsBundle(viewModel, ContextExtensionsKt.getKey(activity, R.string.editColorParcelKey));
            }
        }), i);
        activity.overridePendingTransition(com.cccis.framework.ui.R.anim.slide_in_right, com.cccis.framework.ui.R.anim.hold);
    }

    public static final String editColorIntentKey(Context context) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        return ContextExtensionsKt.getKey(context, EditColorViewController.Companion.getEditColorIntentKey());
    }

    public static final ColorPickerResult getColorPickerResult(Intent intent, String intentKey) {
        Intrinsics.checkNotNullParameter(intent, "<this>");
        Intrinsics.checkNotNullParameter(intentKey, "intentKey");
        Parcelable parcelableExtra = intent.getParcelableExtra(intentKey);
        if (parcelableExtra != null) {
            return (ColorPickerResult) parcelableExtra;
        }
        throw new IllegalArgumentException("Required value was null.".toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Intent setResult(Intent intent, String str, ColorPickerResult colorPickerResult) {
        Intent intentPutExtra = intent.putExtra(str, colorPickerResult);
        Intrinsics.checkNotNullExpressionValue(intentPutExtra, "putExtra(...)");
        return intentPutExtra;
    }
}
