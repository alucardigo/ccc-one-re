package androidx.compose.ui.hapticfeedback;

import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: HapticFeedbackType.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087@\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000eB\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0006\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\r\u001a\u00020\u0003HÖ\u0081\u0004R\u000e\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\u0002\n\u0000\u0088\u0001\u0002\u0092\u0001\u00020\u0003¨\u0006\u000f"}, d2 = {"Landroidx/compose/ui/hapticfeedback/HapticFeedbackType;", "", "value", "", "constructor-impl", "(I)I", "toString", "", "toString-impl", "(I)Ljava/lang/String;", "equals", "", "other", "hashCode", "Companion", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
@JvmInline
public final class HapticFeedbackType {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final int value;

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ HapticFeedbackType m7357boximpl(int i) {
        return new HapticFeedbackType(i);
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static int m7358constructorimpl(int i) {
        return i;
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m7359equalsimpl(int i, Object obj) {
        return (obj instanceof HapticFeedbackType) && i == ((HapticFeedbackType) obj).getValue();
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m7360equalsimpl0(int i, int i2) {
        return i == i2;
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m7361hashCodeimpl(int i) {
        return Integer.hashCode(i);
    }

    public boolean equals(Object other) {
        return m7359equalsimpl(this.value, other);
    }

    public int hashCode() {
        return m7361hashCodeimpl(this.value);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name and from getter */
    public final /* synthetic */ int getValue() {
        return this.value;
    }

    private /* synthetic */ HapticFeedbackType(int i) {
        this.value = i;
    }

    public String toString() {
        return m7362toStringimpl(this.value);
    }

    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m7362toStringimpl(int i) {
        Companion companion = INSTANCE;
        if (m7360equalsimpl0(i, companion.m7364getConfirm5zf0vsI())) {
            return "Confirm";
        }
        if (m7360equalsimpl0(i, companion.m7365getContextClick5zf0vsI())) {
            return "ContextClick";
        }
        if (m7360equalsimpl0(i, companion.m7366getGestureEnd5zf0vsI())) {
            return "GestureEnd";
        }
        if (m7360equalsimpl0(i, companion.m7367getGestureThresholdActivate5zf0vsI())) {
            return "GestureThresholdActivate";
        }
        if (m7360equalsimpl0(i, companion.m7368getKeyboardTap5zf0vsI())) {
            return "KeyboardTap";
        }
        if (m7360equalsimpl0(i, companion.m7369getLongPress5zf0vsI())) {
            return "LongPress";
        }
        if (m7360equalsimpl0(i, companion.m7370getReject5zf0vsI())) {
            return "Reject";
        }
        if (m7360equalsimpl0(i, companion.m7371getSegmentFrequentTick5zf0vsI())) {
            return "SegmentFrequentTick";
        }
        if (m7360equalsimpl0(i, companion.m7372getSegmentTick5zf0vsI())) {
            return "SegmentTick";
        }
        if (m7360equalsimpl0(i, companion.m7373getTextHandleMove5zf0vsI())) {
            return "TextHandleMove";
        }
        if (m7360equalsimpl0(i, companion.m7374getToggleOff5zf0vsI())) {
            return "ToggleOff";
        }
        if (m7360equalsimpl0(i, companion.m7375getToggleOn5zf0vsI())) {
            return "ToggleOn";
        }
        return m7360equalsimpl0(i, companion.m7376getVirtualKey5zf0vsI()) ? "VirtualKey" : "Invalid";
    }

    /* JADX INFO: compiled from: HapticFeedbackType.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0010 \n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00050!R\u0011\u0010\u0004\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\b\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\t\u0010\u0007R\u0011\u0010\n\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u000b\u0010\u0007R\u0011\u0010\f\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\r\u0010\u0007R\u0011\u0010\u000e\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0007R\u0011\u0010\u0010\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0007R\u0011\u0010\u0012\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0007R\u0011\u0010\u0014\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0007R\u0011\u0010\u0016\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0007R\u0011\u0010\u0018\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u0007R\u0011\u0010\u001a\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u0007R\u0011\u0010\u001c\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u0007R\u0011\u0010\u001e\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u001f\u0010\u0007¨\u0006\""}, d2 = {"Landroidx/compose/ui/hapticfeedback/HapticFeedbackType$Companion;", "", "<init>", "()V", "Confirm", "Landroidx/compose/ui/hapticfeedback/HapticFeedbackType;", "getConfirm-5zf0vsI", "()I", "ContextClick", "getContextClick-5zf0vsI", "GestureEnd", "getGestureEnd-5zf0vsI", "GestureThresholdActivate", "getGestureThresholdActivate-5zf0vsI", "KeyboardTap", "getKeyboardTap-5zf0vsI", "LongPress", "getLongPress-5zf0vsI", "Reject", "getReject-5zf0vsI", "SegmentFrequentTick", "getSegmentFrequentTick-5zf0vsI", "SegmentTick", "getSegmentTick-5zf0vsI", "TextHandleMove", "getTextHandleMove-5zf0vsI", "ToggleOff", "getToggleOff-5zf0vsI", "ToggleOn", "getToggleOn-5zf0vsI", "VirtualKey", "getVirtualKey-5zf0vsI", "values", "", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX INFO: renamed from: getConfirm-5zf0vsI, reason: not valid java name */
        public final int m7364getConfirm5zf0vsI() {
            return PlatformHapticFeedbackType.INSTANCE.m7377getConfirm5zf0vsI();
        }

        /* JADX INFO: renamed from: getContextClick-5zf0vsI, reason: not valid java name */
        public final int m7365getContextClick5zf0vsI() {
            return PlatformHapticFeedbackType.INSTANCE.m7378getContextClick5zf0vsI();
        }

        /* JADX INFO: renamed from: getGestureEnd-5zf0vsI, reason: not valid java name */
        public final int m7366getGestureEnd5zf0vsI() {
            return PlatformHapticFeedbackType.INSTANCE.m7379getGestureEnd5zf0vsI();
        }

        /* JADX INFO: renamed from: getGestureThresholdActivate-5zf0vsI, reason: not valid java name */
        public final int m7367getGestureThresholdActivate5zf0vsI() {
            return PlatformHapticFeedbackType.INSTANCE.m7380getGestureThresholdActivate5zf0vsI();
        }

        /* JADX INFO: renamed from: getKeyboardTap-5zf0vsI, reason: not valid java name */
        public final int m7368getKeyboardTap5zf0vsI() {
            return PlatformHapticFeedbackType.INSTANCE.m7381getKeyboardTap5zf0vsI();
        }

        /* JADX INFO: renamed from: getLongPress-5zf0vsI, reason: not valid java name */
        public final int m7369getLongPress5zf0vsI() {
            return PlatformHapticFeedbackType.INSTANCE.m7382getLongPress5zf0vsI();
        }

        /* JADX INFO: renamed from: getReject-5zf0vsI, reason: not valid java name */
        public final int m7370getReject5zf0vsI() {
            return PlatformHapticFeedbackType.INSTANCE.m7383getReject5zf0vsI();
        }

        /* JADX INFO: renamed from: getSegmentFrequentTick-5zf0vsI, reason: not valid java name */
        public final int m7371getSegmentFrequentTick5zf0vsI() {
            return PlatformHapticFeedbackType.INSTANCE.m7384getSegmentFrequentTick5zf0vsI();
        }

        /* JADX INFO: renamed from: getSegmentTick-5zf0vsI, reason: not valid java name */
        public final int m7372getSegmentTick5zf0vsI() {
            return PlatformHapticFeedbackType.INSTANCE.m7385getSegmentTick5zf0vsI();
        }

        /* JADX INFO: renamed from: getTextHandleMove-5zf0vsI, reason: not valid java name */
        public final int m7373getTextHandleMove5zf0vsI() {
            return PlatformHapticFeedbackType.INSTANCE.m7386getTextHandleMove5zf0vsI();
        }

        /* JADX INFO: renamed from: getToggleOff-5zf0vsI, reason: not valid java name */
        public final int m7374getToggleOff5zf0vsI() {
            return PlatformHapticFeedbackType.INSTANCE.m7387getToggleOff5zf0vsI();
        }

        /* JADX INFO: renamed from: getToggleOn-5zf0vsI, reason: not valid java name */
        public final int m7375getToggleOn5zf0vsI() {
            return PlatformHapticFeedbackType.INSTANCE.m7388getToggleOn5zf0vsI();
        }

        /* JADX INFO: renamed from: getVirtualKey-5zf0vsI, reason: not valid java name */
        public final int m7376getVirtualKey5zf0vsI() {
            return PlatformHapticFeedbackType.INSTANCE.m7389getVirtualKey5zf0vsI();
        }

        public final List<HapticFeedbackType> values() {
            return CollectionsKt.listOf((Object[]) new HapticFeedbackType[]{HapticFeedbackType.m7357boximpl(m7364getConfirm5zf0vsI()), HapticFeedbackType.m7357boximpl(m7365getContextClick5zf0vsI()), HapticFeedbackType.m7357boximpl(m7366getGestureEnd5zf0vsI()), HapticFeedbackType.m7357boximpl(m7367getGestureThresholdActivate5zf0vsI()), HapticFeedbackType.m7357boximpl(m7368getKeyboardTap5zf0vsI()), HapticFeedbackType.m7357boximpl(m7369getLongPress5zf0vsI()), HapticFeedbackType.m7357boximpl(m7370getReject5zf0vsI()), HapticFeedbackType.m7357boximpl(m7371getSegmentFrequentTick5zf0vsI()), HapticFeedbackType.m7357boximpl(m7372getSegmentTick5zf0vsI()), HapticFeedbackType.m7357boximpl(m7373getTextHandleMove5zf0vsI()), HapticFeedbackType.m7357boximpl(m7374getToggleOff5zf0vsI()), HapticFeedbackType.m7357boximpl(m7375getToggleOn5zf0vsI()), HapticFeedbackType.m7357boximpl(m7376getVirtualKey5zf0vsI())});
        }
    }
}
