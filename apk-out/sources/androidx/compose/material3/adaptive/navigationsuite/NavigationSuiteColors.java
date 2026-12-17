package androidx.compose.material3.adaptive.navigationsuite;

import androidx.compose.material3.WideNavigationRailColors;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: NavigationSuiteScaffold.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0015\b\u0007\u0018\u00002\u00020\u0001BQ\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\u0003¢\u0006\u0004\b\r\u0010\u000eR\u0013\u0010\u0002\u001a\u00020\u0003¢\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0004\u001a\u00020\u0003¢\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u0012\u0010\u0010R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\u0007\u001a\u00020\u0003¢\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u0015\u0010\u0010R\u0013\u0010\b\u001a\u00020\u0003¢\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u0016\u0010\u0010R\u0013\u0010\t\u001a\u00020\u0003¢\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u0017\u0010\u0010R\u0013\u0010\n\u001a\u00020\u0003¢\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u0018\u0010\u0010R\u0013\u0010\u000b\u001a\u00020\u0003¢\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u0019\u0010\u0010R\u0013\u0010\f\u001a\u00020\u0003¢\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u001a\u0010\u0010¨\u0006\u001b"}, d2 = {"Landroidx/compose/material3/adaptive/navigationsuite/NavigationSuiteColors;", "", "shortNavigationBarContainerColor", "Landroidx/compose/ui/graphics/Color;", "shortNavigationBarContentColor", "wideNavigationRailColors", "Landroidx/compose/material3/WideNavigationRailColors;", "navigationBarContainerColor", "navigationBarContentColor", "navigationRailContainerColor", "navigationRailContentColor", "navigationDrawerContainerColor", "navigationDrawerContentColor", "<init>", "(JJLandroidx/compose/material3/WideNavigationRailColors;JJJJJJLkotlin/jvm/internal/DefaultConstructorMarker;)V", "getShortNavigationBarContainerColor-0d7_KjU", "()J", "J", "getShortNavigationBarContentColor-0d7_KjU", "getWideNavigationRailColors", "()Landroidx/compose/material3/WideNavigationRailColors;", "getNavigationBarContainerColor-0d7_KjU", "getNavigationBarContentColor-0d7_KjU", "getNavigationRailContainerColor-0d7_KjU", "getNavigationRailContentColor-0d7_KjU", "getNavigationDrawerContainerColor-0d7_KjU", "getNavigationDrawerContentColor-0d7_KjU", "material3-adaptive-navigation-suite"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class NavigationSuiteColors {
    public static final int $stable = 0;
    private final long navigationBarContainerColor;
    private final long navigationBarContentColor;
    private final long navigationDrawerContainerColor;
    private final long navigationDrawerContentColor;
    private final long navigationRailContainerColor;
    private final long navigationRailContentColor;
    private final long shortNavigationBarContainerColor;
    private final long shortNavigationBarContentColor;
    private final WideNavigationRailColors wideNavigationRailColors;

    public /* synthetic */ NavigationSuiteColors(long j, long j2, WideNavigationRailColors wideNavigationRailColors, long j3, long j4, long j5, long j6, long j7, long j8, DefaultConstructorMarker defaultConstructorMarker) {
        this(j, j2, wideNavigationRailColors, j3, j4, j5, j6, j7, j8);
    }

    private NavigationSuiteColors(long j, long j2, WideNavigationRailColors wideNavigationRailColors, long j3, long j4, long j5, long j6, long j7, long j8) {
        this.shortNavigationBarContainerColor = j;
        this.shortNavigationBarContentColor = j2;
        this.wideNavigationRailColors = wideNavigationRailColors;
        this.navigationBarContainerColor = j3;
        this.navigationBarContentColor = j4;
        this.navigationRailContainerColor = j5;
        this.navigationRailContentColor = j6;
        this.navigationDrawerContainerColor = j7;
        this.navigationDrawerContentColor = j8;
    }

    /* JADX INFO: renamed from: getShortNavigationBarContainerColor-0d7_KjU, reason: not valid java name and from getter */
    public final long getShortNavigationBarContainerColor() {
        return this.shortNavigationBarContainerColor;
    }

    /* JADX INFO: renamed from: getShortNavigationBarContentColor-0d7_KjU, reason: not valid java name and from getter */
    public final long getShortNavigationBarContentColor() {
        return this.shortNavigationBarContentColor;
    }

    public final WideNavigationRailColors getWideNavigationRailColors() {
        return this.wideNavigationRailColors;
    }

    /* JADX INFO: renamed from: getNavigationBarContainerColor-0d7_KjU, reason: not valid java name and from getter */
    public final long getNavigationBarContainerColor() {
        return this.navigationBarContainerColor;
    }

    /* JADX INFO: renamed from: getNavigationBarContentColor-0d7_KjU, reason: not valid java name and from getter */
    public final long getNavigationBarContentColor() {
        return this.navigationBarContentColor;
    }

    /* JADX INFO: renamed from: getNavigationRailContainerColor-0d7_KjU, reason: not valid java name and from getter */
    public final long getNavigationRailContainerColor() {
        return this.navigationRailContainerColor;
    }

    /* JADX INFO: renamed from: getNavigationRailContentColor-0d7_KjU, reason: not valid java name and from getter */
    public final long getNavigationRailContentColor() {
        return this.navigationRailContentColor;
    }

    /* JADX INFO: renamed from: getNavigationDrawerContainerColor-0d7_KjU, reason: not valid java name and from getter */
    public final long getNavigationDrawerContainerColor() {
        return this.navigationDrawerContainerColor;
    }

    /* JADX INFO: renamed from: getNavigationDrawerContentColor-0d7_KjU, reason: not valid java name and from getter */
    public final long getNavigationDrawerContentColor() {
        return this.navigationDrawerContentColor;
    }
}
