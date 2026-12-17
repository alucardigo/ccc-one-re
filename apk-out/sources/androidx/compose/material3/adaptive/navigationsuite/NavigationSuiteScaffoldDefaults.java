package androidx.compose.material3.adaptive.navigationsuite;

import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.adaptive.WindowAdaptiveInfo;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.unit.Dp;
import androidx.window.core.layout.WindowSizeClass;
import kotlin.Metadata;

/* JADX INFO: compiled from: NavigationSuiteScaffold.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\n\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\u000b\u0010\tR\u0011\u0010\f\u001a\u00020\r8G¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0010\u001a\u00020\r8G¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u000fR\u0011\u0010\u0012\u001a\u00020\u0013¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Landroidx/compose/material3/adaptive/navigationsuite/NavigationSuiteScaffoldDefaults;", "", "<init>", "()V", "navigationSuiteType", "Landroidx/compose/material3/adaptive/navigationsuite/NavigationSuiteType;", "adaptiveInfo", "Landroidx/compose/material3/adaptive/WindowAdaptiveInfo;", "navigationSuiteType-JYfApLo", "(Landroidx/compose/material3/adaptive/WindowAdaptiveInfo;)Ljava/lang/String;", "calculateFromAdaptiveInfo", "calculateFromAdaptiveInfo-JYfApLo", "containerColor", "Landroidx/compose/ui/graphics/Color;", "getContainerColor", "(Landroidx/compose/runtime/Composer;I)J", "contentColor", "getContentColor", "primaryActionContentAlignment", "Landroidx/compose/ui/Alignment$Horizontal;", "getPrimaryActionContentAlignment", "()Landroidx/compose/ui/Alignment$Horizontal;", "material3-adaptive-navigation-suite"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class NavigationSuiteScaffoldDefaults {
    public static final int $stable = 0;
    public static final NavigationSuiteScaffoldDefaults INSTANCE = new NavigationSuiteScaffoldDefaults();
    private static final Alignment.Horizontal primaryActionContentAlignment = Alignment.INSTANCE.getEnd();

    private NavigationSuiteScaffoldDefaults() {
    }

    /* JADX INFO: renamed from: navigationSuiteType-JYfApLo, reason: not valid java name */
    public final String m4566navigationSuiteTypeJYfApLo(WindowAdaptiveInfo adaptiveInfo) {
        if (Dp.m9429equalsimpl0(WindowSizeClassHelperKt.getMinWidth(adaptiveInfo.getWindowSizeClass()), WindowSizeClassHelperKt.getWidthSizeClasses(WindowSizeClass.INSTANCE).m4550getCompactD9Ej5fM())) {
            return NavigationSuiteType.INSTANCE.m4600getShortNavigationBarCompactQfFTkUs();
        }
        if (adaptiveInfo.getWindowPosture().getIsTabletop() || Dp.m9429equalsimpl0(WindowSizeClassHelperKt.getMinHeight(adaptiveInfo.getWindowSizeClass()), WindowSizeClassHelperKt.getHeightSizeClasses(WindowSizeClass.INSTANCE).m4547getCompactD9Ej5fM())) {
            return NavigationSuiteType.INSTANCE.m4601getShortNavigationBarMediumQfFTkUs();
        }
        return NavigationSuiteType.INSTANCE.m4602getWideNavigationRailCollapsedQfFTkUs();
    }

    /* JADX INFO: renamed from: calculateFromAdaptiveInfo-JYfApLo, reason: not valid java name */
    public final String m4565calculateFromAdaptiveInfoJYfApLo(WindowAdaptiveInfo adaptiveInfo) {
        if (adaptiveInfo.getWindowPosture().getIsTabletop() || Dp.m9429equalsimpl0(WindowSizeClassHelperKt.getMinHeight(adaptiveInfo.getWindowSizeClass()), WindowSizeClassHelperKt.getHeightSizeClasses(WindowSizeClass.INSTANCE).m4547getCompactD9Ej5fM()) || Dp.m9429equalsimpl0(WindowSizeClassHelperKt.getMinWidth(adaptiveInfo.getWindowSizeClass()), WindowSizeClassHelperKt.getWidthSizeClasses(WindowSizeClass.INSTANCE).m4550getCompactD9Ej5fM())) {
            return NavigationSuiteType.INSTANCE.m4596getNavigationBarQfFTkUs();
        }
        return NavigationSuiteType.INSTANCE.m4598getNavigationRailQfFTkUs();
    }

    public final long getContainerColor(Composer composer, int i) {
        ComposerKt.sourceInformationMarkerStart(composer, 609206223, "C(<get-containerColor>)1201@55860L11:NavigationSuiteScaffold.kt#94yoxb");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(609206223, i, -1, "androidx.compose.material3.adaptive.navigationsuite.NavigationSuiteScaffoldDefaults.<get-containerColor> (NavigationSuiteScaffold.kt:1201)");
        }
        long background = MaterialTheme.INSTANCE.getColorScheme(composer, MaterialTheme.$stable).getBackground();
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        ComposerKt.sourceInformationMarkerEnd(composer);
        return background;
    }

    public final long getContentColor(Composer composer, int i) {
        ComposerKt.sourceInformationMarkerStart(composer, -188869809, "C(<get-contentColor>)1205@56020L11:NavigationSuiteScaffold.kt#94yoxb");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-188869809, i, -1, "androidx.compose.material3.adaptive.navigationsuite.NavigationSuiteScaffoldDefaults.<get-contentColor> (NavigationSuiteScaffold.kt:1205)");
        }
        long onBackground = MaterialTheme.INSTANCE.getColorScheme(composer, MaterialTheme.$stable).getOnBackground();
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        ComposerKt.sourceInformationMarkerEnd(composer);
        return onBackground;
    }

    public final Alignment.Horizontal getPrimaryActionContentAlignment() {
        return primaryActionContentAlignment;
    }
}
