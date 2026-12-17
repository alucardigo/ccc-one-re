package com.cccis.cccone.app.ui.compose.utils;

import androidx.compose.runtime.MutableState;
import androidx.navigation.NavHostController;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ComposeNavigationUtils.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000 \n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u001a\u001c\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0005\u001a\u00020\u0006\u001a*\u0010\u0007\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0005\u001a\u00020\u00062\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00010\t¨\u0006\n"}, d2 = {"dismiss", "", "isNavigating", "Landroidx/compose/runtime/MutableState;", "", "navController", "Landroidx/navigation/NavHostController;", "dismissOnClosed", "onClose", "Lkotlin/Function0;", "androidApp"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class ComposeNavigationUtilsKt {
    public static final void dismiss(MutableState<Boolean> isNavigating, NavHostController navController) {
        Intrinsics.checkNotNullParameter(isNavigating, "isNavigating");
        Intrinsics.checkNotNullParameter(navController, "navController");
        if (isNavigating.getValue().booleanValue()) {
            return;
        }
        isNavigating.setValue(true);
        navController.popBackStack();
    }

    public static final void dismissOnClosed(MutableState<Boolean> isNavigating, NavHostController navController, Function0<Unit> onClose) {
        Intrinsics.checkNotNullParameter(isNavigating, "isNavigating");
        Intrinsics.checkNotNullParameter(navController, "navController");
        Intrinsics.checkNotNullParameter(onClose, "onClose");
        if (isNavigating.getValue().booleanValue()) {
            return;
        }
        isNavigating.setValue(true);
        onClose.invoke();
        navController.popBackStack();
    }
}
