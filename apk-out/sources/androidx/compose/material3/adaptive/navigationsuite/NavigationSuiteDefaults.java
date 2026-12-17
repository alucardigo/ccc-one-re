package androidx.compose.material3.adaptive.navigationsuite;

import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.material3.ColorSchemeKt;
import androidx.compose.material3.DrawerDefaults;
import androidx.compose.material3.NavigationBarDefaults;
import androidx.compose.material3.NavigationBarItemColors;
import androidx.compose.material3.NavigationBarItemDefaults;
import androidx.compose.material3.NavigationDrawerItemColors;
import androidx.compose.material3.NavigationDrawerItemDefaults;
import androidx.compose.material3.NavigationRailDefaults;
import androidx.compose.material3.NavigationRailItemColors;
import androidx.compose.material3.NavigationRailItemDefaults;
import androidx.compose.material3.ShortNavigationBarDefaults;
import androidx.compose.material3.WideNavigationRailColors;
import androidx.compose.material3.WideNavigationRailDefaults;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;

/* JADX INFO: compiled from: NavigationSuiteScaffold.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003Ji\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u000b2\b\b\u0002\u0010\u0010\u001a\u00020\u000b2\b\b\u0002\u0010\u0011\u001a\u00020\u000b2\b\b\u0002\u0010\u0012\u001a\u00020\u000b2\b\b\u0002\u0010\u0013\u001a\u00020\u000b2\b\b\u0002\u0010\u0014\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\u0015\u0010\u0016JK\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\u000f\u001a\u00020\u000b2\b\b\u0002\u0010\u0010\u001a\u00020\u000b2\b\b\u0002\u0010\u0011\u001a\u00020\u000b2\b\b\u0002\u0010\u0012\u001a\u00020\u000b2\b\b\u0002\u0010\u0013\u001a\u00020\u000b2\b\b\u0002\u0010\u0014\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\u0017\u0010\u0018J+\u0010\u0019\u001a\u00020\u001a2\b\b\u0002\u0010\u001b\u001a\u00020\u001c2\b\b\u0002\u0010\u001d\u001a\u00020\u001e2\b\b\u0002\u0010\u001f\u001a\u00020 H\u0007¢\u0006\u0002\u0010!R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\""}, d2 = {"Landroidx/compose/material3/adaptive/navigationsuite/NavigationSuiteDefaults;", "", "<init>", "()V", "verticalArrangement", "Landroidx/compose/foundation/layout/Arrangement$Vertical;", "getVerticalArrangement", "()Landroidx/compose/foundation/layout/Arrangement$Vertical;", "colors", "Landroidx/compose/material3/adaptive/navigationsuite/NavigationSuiteColors;", "shortNavigationBarContentColor", "Landroidx/compose/ui/graphics/Color;", "shortNavigationBarContainerColor", "wideNavigationRailColors", "Landroidx/compose/material3/WideNavigationRailColors;", "navigationBarContainerColor", "navigationBarContentColor", "navigationRailContainerColor", "navigationRailContentColor", "navigationDrawerContainerColor", "navigationDrawerContentColor", "colors-0SPqQx0", "(JJLandroidx/compose/material3/WideNavigationRailColors;JJJJJJLandroidx/compose/runtime/Composer;II)Landroidx/compose/material3/adaptive/navigationsuite/NavigationSuiteColors;", "colors-5tl4gsc", "(JJJJJJLandroidx/compose/runtime/Composer;II)Landroidx/compose/material3/adaptive/navigationsuite/NavigationSuiteColors;", "itemColors", "Landroidx/compose/material3/adaptive/navigationsuite/NavigationSuiteItemColors;", "navigationBarItemColors", "Landroidx/compose/material3/NavigationBarItemColors;", "navigationRailItemColors", "Landroidx/compose/material3/NavigationRailItemColors;", "navigationDrawerItemColors", "Landroidx/compose/material3/NavigationDrawerItemColors;", "(Landroidx/compose/material3/NavigationBarItemColors;Landroidx/compose/material3/NavigationRailItemColors;Landroidx/compose/material3/NavigationDrawerItemColors;Landroidx/compose/runtime/Composer;II)Landroidx/compose/material3/adaptive/navigationsuite/NavigationSuiteItemColors;", "material3-adaptive-navigation-suite"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class NavigationSuiteDefaults {
    public static final int $stable = 0;
    public static final NavigationSuiteDefaults INSTANCE = new NavigationSuiteDefaults();
    private static final Arrangement.Vertical verticalArrangement = Arrangement.INSTANCE.getTop();

    private NavigationSuiteDefaults() {
    }

    public final Arrangement.Vertical getVerticalArrangement() {
        return verticalArrangement;
    }

    /* JADX INFO: renamed from: colors-0SPqQx0, reason: not valid java name */
    public final NavigationSuiteColors m4563colors0SPqQx0(long j, long j2, WideNavigationRailColors wideNavigationRailColors, long j3, long j4, long j5, long j6, long j7, long j8, Composer composer, int i, int i2) {
        ComposerKt.sourceInformationMarkerStart(composer, 1149707882, "C(colors)N(shortNavigationBarContentColor:c#ui.graphics.Color,shortNavigationBarContainerColor:c#ui.graphics.Color,wideNavigationRailColors,navigationBarContainerColor:c#ui.graphics.Color,navigationBarContentColor:c#ui.graphics.Color,navigationRailContainerColor:c#ui.graphics.Color,navigationRailContentColor:c#ui.graphics.Color,navigationDrawerContainerColor:c#ui.graphics.Color,navigationDrawerContentColor:c#ui.graphics.Color)1238@57863L12,1239@57954L14,1240@58058L8,1241@58135L14,1242@58194L44,1243@58309L14,1244@58369L45,1246@58516L14,1247@58578L47:NavigationSuiteScaffold.kt#94yoxb");
        long contentColor = (i2 & 1) != 0 ? ShortNavigationBarDefaults.INSTANCE.getContentColor(composer, ShortNavigationBarDefaults.$stable) : j;
        long containerColor = (i2 & 2) != 0 ? ShortNavigationBarDefaults.INSTANCE.getContainerColor(composer, ShortNavigationBarDefaults.$stable) : j2;
        WideNavigationRailColors wideNavigationRailColorsColors = (i2 & 4) != 0 ? WideNavigationRailDefaults.INSTANCE.colors(composer, WideNavigationRailDefaults.$stable) : wideNavigationRailColors;
        long containerColor2 = (i2 & 8) != 0 ? NavigationBarDefaults.INSTANCE.getContainerColor(composer, NavigationBarDefaults.$stable) : j3;
        long jM3488contentColorForek8zF_U = (i2 & 16) != 0 ? ColorSchemeKt.m3488contentColorForek8zF_U(containerColor2, composer, (i >> 9) & 14) : j4;
        long containerColor3 = (i2 & 32) != 0 ? NavigationRailDefaults.INSTANCE.getContainerColor(composer, NavigationRailDefaults.$stable) : j5;
        long jM3488contentColorForek8zF_U2 = (i2 & 64) != 0 ? ColorSchemeKt.m3488contentColorForek8zF_U(containerColor3, composer, (i >> 15) & 14) : j6;
        long containerColor4 = (i2 & 128) != 0 ? DrawerDefaults.INSTANCE.getContainerColor(composer, DrawerDefaults.$stable) : j7;
        long jM3488contentColorForek8zF_U3 = (i2 & 256) != 0 ? ColorSchemeKt.m3488contentColorForek8zF_U(containerColor4, composer, (i >> 21) & 14) : j8;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1149707882, i, -1, "androidx.compose.material3.adaptive.navigationsuite.NavigationSuiteDefaults.colors (NavigationSuiteScaffold.kt:1249)");
        }
        NavigationSuiteColors navigationSuiteColors = new NavigationSuiteColors(containerColor, contentColor, wideNavigationRailColorsColors, containerColor2, jM3488contentColorForek8zF_U, containerColor3, jM3488contentColorForek8zF_U2, containerColor4, jM3488contentColorForek8zF_U3, null);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        ComposerKt.sourceInformationMarkerEnd(composer);
        return navigationSuiteColors;
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Deprecated in favor of colors with shortNavigationBar*Color and wideNavigationRailColors parameters")
    /* JADX INFO: renamed from: colors-5tl4gsc, reason: not valid java name */
    public final /* synthetic */ NavigationSuiteColors m4564colors5tl4gsc(long j, long j2, long j3, long j4, long j5, long j6, Composer composer, int i, int i2) {
        ComposerKt.sourceInformationMarkerStart(composer, 1213444807, "C(colors)N(navigationBarContainerColor:c#ui.graphics.Color,navigationBarContentColor:c#ui.graphics.Color,navigationRailContainerColor:c#ui.graphics.Color,navigationRailContentColor:c#ui.graphics.Color,navigationDrawerContainerColor:c#ui.graphics.Color,navigationDrawerContentColor:c#ui.graphics.Color)1286@60735L14,1287@60794L44,1288@60909L14,1289@60969L45,1291@61116L14,1292@61178L47,1295@61363L14,1296@61451L12,1297@61531L8:NavigationSuiteScaffold.kt#94yoxb");
        long containerColor = (i2 & 1) != 0 ? NavigationBarDefaults.INSTANCE.getContainerColor(composer, NavigationBarDefaults.$stable) : j;
        long jM3488contentColorForek8zF_U = (i2 & 2) != 0 ? ColorSchemeKt.m3488contentColorForek8zF_U(containerColor, composer, i & 14) : j2;
        long containerColor2 = (i2 & 4) != 0 ? NavigationRailDefaults.INSTANCE.getContainerColor(composer, NavigationRailDefaults.$stable) : j3;
        long jM3488contentColorForek8zF_U2 = (i2 & 8) != 0 ? ColorSchemeKt.m3488contentColorForek8zF_U(containerColor2, composer, (i >> 6) & 14) : j4;
        long containerColor3 = (i2 & 16) != 0 ? DrawerDefaults.INSTANCE.getContainerColor(composer, DrawerDefaults.$stable) : j5;
        long jM3488contentColorForek8zF_U3 = (i2 & 32) != 0 ? ColorSchemeKt.m3488contentColorForek8zF_U(containerColor3, composer, (i >> 12) & 14) : j6;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1213444807, i, -1, "androidx.compose.material3.adaptive.navigationsuite.NavigationSuiteDefaults.colors (NavigationSuiteScaffold.kt:1294)");
        }
        NavigationSuiteColors navigationSuiteColors = new NavigationSuiteColors(ShortNavigationBarDefaults.INSTANCE.getContainerColor(composer, ShortNavigationBarDefaults.$stable), ShortNavigationBarDefaults.INSTANCE.getContentColor(composer, ShortNavigationBarDefaults.$stable), WideNavigationRailDefaults.INSTANCE.colors(composer, WideNavigationRailDefaults.$stable), containerColor, jM3488contentColorForek8zF_U, containerColor2, jM3488contentColorForek8zF_U2, containerColor3, jM3488contentColorForek8zF_U3, null);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        ComposerKt.sourceInformationMarkerEnd(composer);
        return navigationSuiteColors;
    }

    public final NavigationSuiteItemColors itemColors(NavigationBarItemColors navigationBarItemColors, NavigationRailItemColors navigationRailItemColors, NavigationDrawerItemColors navigationDrawerItemColors, Composer composer, int i, int i2) {
        NavigationBarItemColors navigationBarItemColors2;
        int i3;
        NavigationRailItemColors navigationRailItemColors2;
        NavigationDrawerItemColors navigationDrawerItemColorsM3867colorsoq7We08;
        ComposerKt.sourceInformationMarkerStart(composer, 97096824, "C(itemColors)N(navigationBarItemColors,navigationRailItemColors,navigationDrawerItemColors)1322@62868L8,1323@62966L8,1325@63082L8:NavigationSuiteScaffold.kt#94yoxb");
        NavigationBarItemColors navigationBarItemColorsColors = (i2 & 1) != 0 ? NavigationBarItemDefaults.INSTANCE.colors(composer, NavigationBarItemDefaults.$stable) : navigationBarItemColors;
        NavigationRailItemColors navigationRailItemColorsColors = (i2 & 2) != 0 ? NavigationRailItemDefaults.INSTANCE.colors(composer, NavigationRailItemDefaults.$stable) : navigationRailItemColors;
        if ((i2 & 4) != 0) {
            navigationBarItemColors2 = navigationBarItemColorsColors;
            i3 = 97096824;
            navigationRailItemColors2 = navigationRailItemColorsColors;
            navigationDrawerItemColorsM3867colorsoq7We08 = NavigationDrawerItemDefaults.INSTANCE.m3867colorsoq7We08(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composer, NavigationDrawerItemDefaults.$stable << 24, 255);
        } else {
            navigationBarItemColors2 = navigationBarItemColorsColors;
            i3 = 97096824;
            navigationRailItemColors2 = navigationRailItemColorsColors;
            navigationDrawerItemColorsM3867colorsoq7We08 = navigationDrawerItemColors;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(i3, i, -1, "androidx.compose.material3.adaptive.navigationsuite.NavigationSuiteDefaults.itemColors (NavigationSuiteScaffold.kt:1327)");
        }
        NavigationSuiteItemColors navigationSuiteItemColors = new NavigationSuiteItemColors(navigationBarItemColors2, navigationRailItemColors2, navigationDrawerItemColorsM3867colorsoq7We08);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        ComposerKt.sourceInformationMarkerEnd(composer);
        return navigationSuiteItemColors;
    }
}
