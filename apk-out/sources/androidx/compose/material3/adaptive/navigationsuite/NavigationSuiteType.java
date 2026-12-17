package androidx.compose.material3.adaptive.navigationsuite;

import kotlin.Metadata;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NavigationSuiteScaffold.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087@\u0018\u0000 \r2\u00020\u0001:\u0001\rB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0006\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0007\u0010\u0005J\u0013\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000b\u001a\u00020\fHÖ\u0001R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000\u0088\u0001\u0002\u0092\u0001\u00020\u0003¨\u0006\u000e"}, d2 = {"Landroidx/compose/material3/adaptive/navigationsuite/NavigationSuiteType;", "", "description", "", "constructor-impl", "(Ljava/lang/String;)Ljava/lang/String;", "toString", "toString-impl", "equals", "", "other", "hashCode", "", "Companion", "material3-adaptive-navigation-suite"}, k = 1, mv = {2, 0, 0}, xi = 48)
@JvmInline
public final class NavigationSuiteType {
    private final String description;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String ShortNavigationBarCompact = m4590constructorimpl("ShortNavigationBarCompact");
    private static final String ShortNavigationBarMedium = m4590constructorimpl("ShortNavigationBarMedium");
    private static final String WideNavigationRailCollapsed = m4590constructorimpl("WideNavigationRailCollapsed");
    private static final String WideNavigationRailExpanded = m4590constructorimpl("WideNavigationRailExpanded");
    private static final String NavigationBar = m4590constructorimpl("NavigationBar");
    private static final String NavigationRail = m4590constructorimpl("NavigationRail");
    private static final String NavigationDrawer = m4590constructorimpl("NavigationDrawer");
    private static final String None = m4590constructorimpl("None");

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ NavigationSuiteType m4589boximpl(String str) {
        return new NavigationSuiteType(str);
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    private static String m4590constructorimpl(String str) {
        return str;
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m4591equalsimpl(String str, Object obj) {
        return (obj instanceof NavigationSuiteType) && Intrinsics.areEqual(str, ((NavigationSuiteType) obj).getDescription());
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m4592equalsimpl0(String str, String str2) {
        return Intrinsics.areEqual(str, str2);
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m4593hashCodeimpl(String str) {
        return str.hashCode();
    }

    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m4594toStringimpl(String str) {
        return str;
    }

    public boolean equals(Object other) {
        return m4591equalsimpl(this.description, other);
    }

    public int hashCode() {
        return m4593hashCodeimpl(this.description);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name and from getter */
    public final /* synthetic */ String getDescription() {
        return this.description;
    }

    private /* synthetic */ NavigationSuiteType(String str) {
        this.description = str;
    }

    public String toString() {
        return m4594toStringimpl(this.description);
    }

    /* JADX INFO: compiled from: NavigationSuiteScaffold.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0012\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0013\u0010\u0004\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\t\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\n\u0010\u0007R\u0013\u0010\u000b\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\f\u0010\u0007R\u0013\u0010\r\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u000e\u0010\u0007R\u0013\u0010\u000f\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0010\u0010\u0007R\u0013\u0010\u0011\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0012\u0010\u0007R\u0013\u0010\u0013\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0014\u0010\u0007R\u0013\u0010\u0015\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0016\u0010\u0007¨\u0006\u0017"}, d2 = {"Landroidx/compose/material3/adaptive/navigationsuite/NavigationSuiteType$Companion;", "", "<init>", "()V", "ShortNavigationBarCompact", "Landroidx/compose/material3/adaptive/navigationsuite/NavigationSuiteType;", "getShortNavigationBarCompact-QfFTkUs", "()Ljava/lang/String;", "Ljava/lang/String;", "ShortNavigationBarMedium", "getShortNavigationBarMedium-QfFTkUs", "WideNavigationRailCollapsed", "getWideNavigationRailCollapsed-QfFTkUs", "WideNavigationRailExpanded", "getWideNavigationRailExpanded-QfFTkUs", "NavigationBar", "getNavigationBar-QfFTkUs", "NavigationRail", "getNavigationRail-QfFTkUs", "NavigationDrawer", "getNavigationDrawer-QfFTkUs", "None", "getNone-QfFTkUs", "material3-adaptive-navigation-suite"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX INFO: renamed from: getShortNavigationBarCompact-QfFTkUs, reason: not valid java name */
        public final String m4600getShortNavigationBarCompactQfFTkUs() {
            return NavigationSuiteType.ShortNavigationBarCompact;
        }

        /* JADX INFO: renamed from: getShortNavigationBarMedium-QfFTkUs, reason: not valid java name */
        public final String m4601getShortNavigationBarMediumQfFTkUs() {
            return NavigationSuiteType.ShortNavigationBarMedium;
        }

        /* JADX INFO: renamed from: getWideNavigationRailCollapsed-QfFTkUs, reason: not valid java name */
        public final String m4602getWideNavigationRailCollapsedQfFTkUs() {
            return NavigationSuiteType.WideNavigationRailCollapsed;
        }

        /* JADX INFO: renamed from: getWideNavigationRailExpanded-QfFTkUs, reason: not valid java name */
        public final String m4603getWideNavigationRailExpandedQfFTkUs() {
            return NavigationSuiteType.WideNavigationRailExpanded;
        }

        /* JADX INFO: renamed from: getNavigationBar-QfFTkUs, reason: not valid java name */
        public final String m4596getNavigationBarQfFTkUs() {
            return NavigationSuiteType.NavigationBar;
        }

        /* JADX INFO: renamed from: getNavigationRail-QfFTkUs, reason: not valid java name */
        public final String m4598getNavigationRailQfFTkUs() {
            return NavigationSuiteType.NavigationRail;
        }

        /* JADX INFO: renamed from: getNavigationDrawer-QfFTkUs, reason: not valid java name */
        public final String m4597getNavigationDrawerQfFTkUs() {
            return NavigationSuiteType.NavigationDrawer;
        }

        /* JADX INFO: renamed from: getNone-QfFTkUs, reason: not valid java name */
        public final String m4599getNoneQfFTkUs() {
            return NavigationSuiteType.None;
        }
    }
}
