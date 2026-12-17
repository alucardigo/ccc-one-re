package com.cccis.cccone.app.ui.compose;

import androidx.navigation.NavController;
import androidx.navigation.NavDestination;
import androidx.navigation.NavOptions;
import androidx.navigation.Navigator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NavController+Ext.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u001a\u0012\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004¨\u0006\u0005"}, d2 = {"navigateOnce", "", "Landroidx/navigation/NavController;", "targetRoute", "", "androidApp"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class NavController_ExtKt {
    public static final void navigateOnce(NavController navController, String targetRoute) {
        Intrinsics.checkNotNullParameter(navController, "<this>");
        Intrinsics.checkNotNullParameter(targetRoute, "targetRoute");
        NavDestination currentDestination = navController.getCurrentDestination();
        if ((currentDestination != null ? currentDestination.getRoute() : null) != targetRoute) {
            NavController.navigate$default(navController, targetRoute, (NavOptions) null, (Navigator.Extras) null, 6, (Object) null);
        }
    }
}
