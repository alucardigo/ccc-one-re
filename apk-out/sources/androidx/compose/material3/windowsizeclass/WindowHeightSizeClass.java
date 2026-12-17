package androidx.compose.material3.windowsizeclass;

import androidx.compose.ui.unit.Dp;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: WindowSizeClass.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087@\u0018\u0000 \u00122\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0012B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0000H\u0096\u0002¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0010HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÖ\u0001R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000\u0088\u0001\u0002\u0092\u0001\u00020\u0003¨\u0006\u0013"}, d2 = {"Landroidx/compose/material3/windowsizeclass/WindowHeightSizeClass;", "", "value", "", "constructor-impl", "(I)I", "compareTo", "other", "compareTo-pav6bQQ", "(II)I", "toString", "", "toString-impl", "(I)Ljava/lang/String;", "equals", "", "", "hashCode", "Companion", "material3-window-size-class"}, k = 1, mv = {2, 0, 0}, xi = 48)
@JvmInline
public final class WindowHeightSizeClass implements Comparable<WindowHeightSizeClass> {
    private static final List<WindowHeightSizeClass> AllSizeClassList;
    private static final Set<WindowHeightSizeClass> AllSizeClasses;
    private static final int Compact;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Set<WindowHeightSizeClass> DefaultSizeClasses;
    private static final int Expanded;
    private static final int Medium;
    private final int value;

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ WindowHeightSizeClass m5605boximpl(int i) {
        return new WindowHeightSizeClass(i);
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    private static int m5607constructorimpl(int i) {
        return i;
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m5608equalsimpl(int i, Object obj) {
        return (obj instanceof WindowHeightSizeClass) && i == ((WindowHeightSizeClass) obj).getValue();
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m5609equalsimpl0(int i, int i2) {
        return i == i2;
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m5610hashCodeimpl(int i) {
        return Integer.hashCode(i);
    }

    public boolean equals(Object other) {
        return m5608equalsimpl(this.value, other);
    }

    public int hashCode() {
        return m5610hashCodeimpl(this.value);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name and from getter */
    public final /* synthetic */ int getValue() {
        return this.value;
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(WindowHeightSizeClass windowHeightSizeClass) {
        return m5612compareTopav6bQQ(windowHeightSizeClass.getValue());
    }

    private /* synthetic */ WindowHeightSizeClass(int i) {
        this.value = i;
    }

    /* JADX INFO: renamed from: compareTo-pav6bQQ, reason: not valid java name */
    public int m5612compareTopav6bQQ(int i) {
        return m5606compareTopav6bQQ(this.value, i);
    }

    /* JADX INFO: renamed from: compareTo-pav6bQQ, reason: not valid java name */
    public static int m5606compareTopav6bQQ(int i, int i2) {
        Companion companion = INSTANCE;
        return Dp.m9423compareTo0680j_4(companion.m5615breakpointsr04XMo(i), companion.m5615breakpointsr04XMo(i2));
    }

    public String toString() {
        return m5611toStringimpl(this.value);
    }

    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m5611toStringimpl(int i) {
        String str;
        if (m5609equalsimpl0(i, Compact)) {
            str = "Compact";
        } else if (m5609equalsimpl0(i, Medium)) {
            str = "Medium";
        } else {
            str = m5609equalsimpl0(i, Expanded) ? "Expanded" : "";
        }
        return "WindowHeightSizeClass.".concat(str);
    }

    /* JADX INFO: compiled from: WindowSizeClass.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\"\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0018\u001a\u00020\u0019*\u00020\u0005H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ%\u0010\u001c\u001a\u00020\u00052\u0006\u0010\u001d\u001a\u00020\u00192\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00050\u000eH\u0000¢\u0006\u0004\b\u001f\u0010 R\u0013\u0010\u0004\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\t\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\n\u0010\u0007R\u0013\u0010\u000b\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\f\u0010\u0007R\u001d\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00050\u000e¢\u0006\u000e\n\u0000\u0012\u0004\b\u000f\u0010\u0003\u001a\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u0013X\u0082\u0004¢\u0006\b\n\u0000\u0012\u0004\b\u0014\u0010\u0003R\u001d\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00050\u000e¢\u0006\u000e\n\u0000\u0012\u0004\b\u0016\u0010\u0003\u001a\u0004\b\u0017\u0010\u0011¨\u0006!"}, d2 = {"Landroidx/compose/material3/windowsizeclass/WindowHeightSizeClass$Companion;", "", "<init>", "()V", "Compact", "Landroidx/compose/material3/windowsizeclass/WindowHeightSizeClass;", "getCompact-Pt018CI", "()I", "I", "Medium", "getMedium-Pt018CI", "Expanded", "getExpanded-Pt018CI", "DefaultSizeClasses", "", "getDefaultSizeClasses$annotations", "getDefaultSizeClasses", "()Ljava/util/Set;", "AllSizeClassList", "", "getAllSizeClassList$annotations", "AllSizeClasses", "getAllSizeClasses$annotations", "getAllSizeClasses", "breakpoint", "Landroidx/compose/ui/unit/Dp;", "breakpoint-sr04XMo", "(I)F", "fromHeight", "height", "supportedSizeClasses", "fromHeight-BkRwncw$material3_window_size_class", "(FLjava/util/Set;)I", "material3-window-size-class"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private static /* synthetic */ void getAllSizeClassList$annotations() {
        }

        public static /* synthetic */ void getAllSizeClasses$annotations() {
        }

        public static /* synthetic */ void getDefaultSizeClasses$annotations() {
        }

        private Companion() {
        }

        /* JADX INFO: renamed from: getCompact-Pt018CI, reason: not valid java name */
        public final int m5617getCompactPt018CI() {
            return WindowHeightSizeClass.Compact;
        }

        /* JADX INFO: renamed from: getMedium-Pt018CI, reason: not valid java name */
        public final int m5619getMediumPt018CI() {
            return WindowHeightSizeClass.Medium;
        }

        /* JADX INFO: renamed from: getExpanded-Pt018CI, reason: not valid java name */
        public final int m5618getExpandedPt018CI() {
            return WindowHeightSizeClass.Expanded;
        }

        public final Set<WindowHeightSizeClass> getDefaultSizeClasses() {
            return WindowHeightSizeClass.DefaultSizeClasses;
        }

        public final Set<WindowHeightSizeClass> getAllSizeClasses() {
            return WindowHeightSizeClass.AllSizeClasses;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: breakpoint-sr04XMo, reason: not valid java name */
        public final float m5615breakpointsr04XMo(int i) {
            if (!WindowHeightSizeClass.m5609equalsimpl0(i, m5618getExpandedPt018CI())) {
                if (WindowHeightSizeClass.m5609equalsimpl0(i, m5619getMediumPt018CI())) {
                    return Dp.m9424constructorimpl(480.0f);
                }
                return Dp.m9424constructorimpl(0.0f);
            }
            return Dp.m9424constructorimpl(900.0f);
        }

        /* JADX INFO: renamed from: fromHeight-BkRwncw$material3_window_size_class, reason: not valid java name */
        public final int m5616fromHeightBkRwncw$material3_window_size_class(float height, Set<WindowHeightSizeClass> supportedSizeClasses) {
            if (Dp.m9423compareTo0680j_4(height, Dp.m9424constructorimpl(0.0f)) < 0) {
                throw new IllegalArgumentException("Width must not be negative".toString());
            }
            if (supportedSizeClasses.isEmpty()) {
                throw new IllegalArgumentException("Must support at least one size class".toString());
            }
            int iM5618getExpandedPt018CI = m5618getExpandedPt018CI();
            List list = WindowHeightSizeClass.AllSizeClassList;
            int size = list.size();
            for (int i = 0; i < size; i++) {
                int value = ((WindowHeightSizeClass) list.get(i)).getValue();
                if (supportedSizeClasses.contains(WindowHeightSizeClass.m5605boximpl(value))) {
                    if (Dp.m9423compareTo0680j_4(height, WindowHeightSizeClass.INSTANCE.m5615breakpointsr04XMo(value)) >= 0) {
                        return value;
                    }
                    iM5618getExpandedPt018CI = value;
                }
            }
            return iM5618getExpandedPt018CI;
        }
    }

    static {
        int iM5607constructorimpl = m5607constructorimpl(0);
        Compact = iM5607constructorimpl;
        int iM5607constructorimpl2 = m5607constructorimpl(1);
        Medium = iM5607constructorimpl2;
        int iM5607constructorimpl3 = m5607constructorimpl(2);
        Expanded = iM5607constructorimpl3;
        DefaultSizeClasses = SetsKt.setOf((Object[]) new WindowHeightSizeClass[]{m5605boximpl(iM5607constructorimpl), m5605boximpl(iM5607constructorimpl2), m5605boximpl(iM5607constructorimpl3)});
        List<WindowHeightSizeClass> listListOf = CollectionsKt.listOf((Object[]) new WindowHeightSizeClass[]{m5605boximpl(iM5607constructorimpl3), m5605boximpl(iM5607constructorimpl2), m5605boximpl(iM5607constructorimpl)});
        AllSizeClassList = listListOf;
        AllSizeClasses = CollectionsKt.toSet(listListOf);
    }
}
