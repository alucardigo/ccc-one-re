package com.cccis.cccone.xrfmobile.app.composeUI;

import android.app.Activity;
import android.content.Context;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.navigation.NavHostController;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LocalNavController.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\u001a\n\u0010\u0005\u001a\u00020\u0006*\u00020\u0002\"\u0017\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0003\u0010\u0004¨\u0006\u0007"}, d2 = {"LocalNavController", "Landroidx/compose/runtime/ProvidableCompositionLocal;", "Landroidx/navigation/NavHostController;", "getLocalNavController", "()Landroidx/compose/runtime/ProvidableCompositionLocal;", "popStackOrFinish", "", "androidApp"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class LocalNavControllerKt {
    private static final ProvidableCompositionLocal<NavHostController> LocalNavController = CompositionLocalKt.compositionLocalOf$default(null, new Function0() { // from class: com.cccis.cccone.xrfmobile.app.composeUI.LocalNavControllerKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return LocalNavControllerKt.LocalNavController$lambda$0();
        }
    }, 1, null);

    public static final ProvidableCompositionLocal<NavHostController> getLocalNavController() {
        return LocalNavController;
    }

    static final NavHostController LocalNavController$lambda$0() {
        throw new IllegalStateException("No LocalNavController provided".toString());
    }

    public static final void popStackOrFinish(NavHostController navHostController) {
        Intrinsics.checkNotNullParameter(navHostController, "<this>");
        if (navHostController.popBackStack()) {
            return;
        }
        Context context = navHostController.getContext();
        Activity activity = context instanceof Activity ? (Activity) context : null;
        if (activity != null) {
            activity.finish();
        }
    }
}
