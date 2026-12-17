package androidx.compose.material3.adaptive.navigationsuite;

import androidx.compose.material3.NavigationBarItemColors;
import androidx.compose.material3.NavigationDrawerItemColors;
import androidx.compose.material3.NavigationRailItemColors;
import kotlin.Metadata;

/* JADX INFO: compiled from: NavigationSuiteScaffold.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Landroidx/compose/material3/adaptive/navigationsuite/NavigationSuiteItemColors;", "", "navigationBarItemColors", "Landroidx/compose/material3/NavigationBarItemColors;", "navigationRailItemColors", "Landroidx/compose/material3/NavigationRailItemColors;", "navigationDrawerItemColors", "Landroidx/compose/material3/NavigationDrawerItemColors;", "<init>", "(Landroidx/compose/material3/NavigationBarItemColors;Landroidx/compose/material3/NavigationRailItemColors;Landroidx/compose/material3/NavigationDrawerItemColors;)V", "getNavigationBarItemColors", "()Landroidx/compose/material3/NavigationBarItemColors;", "getNavigationRailItemColors", "()Landroidx/compose/material3/NavigationRailItemColors;", "getNavigationDrawerItemColors", "()Landroidx/compose/material3/NavigationDrawerItemColors;", "material3-adaptive-navigation-suite"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class NavigationSuiteItemColors {
    public static final int $stable = 0;
    private final NavigationBarItemColors navigationBarItemColors;
    private final NavigationDrawerItemColors navigationDrawerItemColors;
    private final NavigationRailItemColors navigationRailItemColors;

    public NavigationSuiteItemColors(NavigationBarItemColors navigationBarItemColors, NavigationRailItemColors navigationRailItemColors, NavigationDrawerItemColors navigationDrawerItemColors) {
        this.navigationBarItemColors = navigationBarItemColors;
        this.navigationRailItemColors = navigationRailItemColors;
        this.navigationDrawerItemColors = navigationDrawerItemColors;
    }

    public final NavigationBarItemColors getNavigationBarItemColors() {
        return this.navigationBarItemColors;
    }

    public final NavigationRailItemColors getNavigationRailItemColors() {
        return this.navigationRailItemColors;
    }

    public final NavigationDrawerItemColors getNavigationDrawerItemColors() {
        return this.navigationDrawerItemColors;
    }
}
