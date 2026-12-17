package com.google.accompanist.insets;

import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.LayoutDirection;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Padding.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0001\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0018\u0010/\u001a\u00020\bH\u0016ø\u0001\u0000ø\u0001\u0002ø\u0001\u0001¢\u0006\u0004\b0\u0010\u000bJ \u00101\u001a\u00020\b2\u0006\u00102\u001a\u000203H\u0016ø\u0001\u0000ø\u0001\u0002ø\u0001\u0001¢\u0006\u0004\b4\u00105J \u00106\u001a\u00020\b2\u0006\u00102\u001a\u000203H\u0016ø\u0001\u0000ø\u0001\u0002ø\u0001\u0001¢\u0006\u0004\b7\u00105J\u0018\u00108\u001a\u00020\bH\u0016ø\u0001\u0000ø\u0001\u0002ø\u0001\u0001¢\u0006\u0004\b9\u0010\u000bR4\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\b8F@FX\u0086\u008e\u0002ø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\u0012\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR4\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\b8F@FX\u0086\u008e\u0002ø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\u0012\n\u0004\b\u0013\u0010\u000f\u001a\u0004\b\u0011\u0010\u000b\"\u0004\b\u0012\u0010\rR4\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\b8F@FX\u0086\u008e\u0002ø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\u0012\n\u0004\b\u0017\u0010\u000f\u001a\u0004\b\u0015\u0010\u000b\"\u0004\b\u0016\u0010\rR4\u0010\u0018\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\b8F@FX\u0086\u008e\u0002ø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\u0012\n\u0004\b\u001b\u0010\u000f\u001a\u0004\b\u0019\u0010\u000b\"\u0004\b\u001a\u0010\rR+\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0007\u001a\u00020\u001c8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\"\u0010\u000f\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R+\u0010#\u001a\u00020\u001c2\u0006\u0010\u0007\u001a\u00020\u001c8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b&\u0010\u000f\u001a\u0004\b$\u0010\u001f\"\u0004\b%\u0010!R+\u0010'\u001a\u00020\u001c2\u0006\u0010\u0007\u001a\u00020\u001c8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b*\u0010\u000f\u001a\u0004\b(\u0010\u001f\"\u0004\b)\u0010!R+\u0010+\u001a\u00020\u001c2\u0006\u0010\u0007\u001a\u00020\u001c8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b.\u0010\u000f\u001a\u0004\b,\u0010\u001f\"\u0004\b-\u0010!R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u000f\n\u0002\b\u0019\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006:"}, d2 = {"Lcom/google/accompanist/insets/InsetsPaddingValues;", "Landroidx/compose/foundation/layout/PaddingValues;", "insets", "Lcom/google/accompanist/insets/Insets;", "density", "Landroidx/compose/ui/unit/Density;", "(Lcom/google/accompanist/insets/Insets;Landroidx/compose/ui/unit/Density;)V", "<set-?>", "Landroidx/compose/ui/unit/Dp;", "additionalBottom", "getAdditionalBottom-D9Ej5fM", "()F", "setAdditionalBottom-0680j_4", "(F)V", "additionalBottom$delegate", "Landroidx/compose/runtime/MutableState;", "additionalEnd", "getAdditionalEnd-D9Ej5fM", "setAdditionalEnd-0680j_4", "additionalEnd$delegate", "additionalStart", "getAdditionalStart-D9Ej5fM", "setAdditionalStart-0680j_4", "additionalStart$delegate", "additionalTop", "getAdditionalTop-D9Ej5fM", "setAdditionalTop-0680j_4", "additionalTop$delegate", "", "applyBottom", "getApplyBottom", "()Z", "setApplyBottom", "(Z)V", "applyBottom$delegate", "applyEnd", "getApplyEnd", "setApplyEnd", "applyEnd$delegate", "applyStart", "getApplyStart", "setApplyStart", "applyStart$delegate", "applyTop", "getApplyTop", "setApplyTop", "applyTop$delegate", "calculateBottomPadding", "calculateBottomPadding-D9Ej5fM", "calculateLeftPadding", "layoutDirection", "Landroidx/compose/ui/unit/LayoutDirection;", "calculateLeftPadding-u2uoSUM", "(Landroidx/compose/ui/unit/LayoutDirection;)F", "calculateRightPadding", "calculateRightPadding-u2uoSUM", "calculateTopPadding", "calculateTopPadding-D9Ej5fM", "insets_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class InsetsPaddingValues implements PaddingValues {

    /* JADX INFO: renamed from: additionalBottom$delegate, reason: from kotlin metadata */
    private final MutableState additionalBottom;

    /* JADX INFO: renamed from: additionalEnd$delegate, reason: from kotlin metadata */
    private final MutableState additionalEnd;

    /* JADX INFO: renamed from: additionalStart$delegate, reason: from kotlin metadata */
    private final MutableState additionalStart;

    /* JADX INFO: renamed from: additionalTop$delegate, reason: from kotlin metadata */
    private final MutableState additionalTop;

    /* JADX INFO: renamed from: applyBottom$delegate, reason: from kotlin metadata */
    private final MutableState applyBottom;

    /* JADX INFO: renamed from: applyEnd$delegate, reason: from kotlin metadata */
    private final MutableState applyEnd;

    /* JADX INFO: renamed from: applyStart$delegate, reason: from kotlin metadata */
    private final MutableState applyStart;

    /* JADX INFO: renamed from: applyTop$delegate, reason: from kotlin metadata */
    private final MutableState applyTop;
    private final Density density;
    private final Insets insets;

    /* JADX INFO: compiled from: Padding.kt */
    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[LayoutDirection.values().length];
            iArr[LayoutDirection.Ltr.ordinal()] = 1;
            iArr[LayoutDirection.Rtl.ordinal()] = 2;
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public InsetsPaddingValues(Insets insets, Density density) {
        Intrinsics.checkNotNullParameter(insets, "insets");
        Intrinsics.checkNotNullParameter(density, "density");
        this.insets = insets;
        this.density = density;
        this.applyStart = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
        this.applyTop = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
        this.applyEnd = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
        this.applyBottom = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
        this.additionalStart = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Dp.m9422boximpl(Dp.m9424constructorimpl(0.0f)), null, 2, null);
        this.additionalTop = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Dp.m9422boximpl(Dp.m9424constructorimpl(0.0f)), null, 2, null);
        this.additionalEnd = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Dp.m9422boximpl(Dp.m9424constructorimpl(0.0f)), null, 2, null);
        this.additionalBottom = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Dp.m9422boximpl(Dp.m9424constructorimpl(0.0f)), null, 2, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean getApplyStart() {
        return ((Boolean) this.applyStart.getValue()).booleanValue();
    }

    public final void setApplyStart(boolean z) {
        this.applyStart.setValue(Boolean.valueOf(z));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean getApplyTop() {
        return ((Boolean) this.applyTop.getValue()).booleanValue();
    }

    public final void setApplyTop(boolean z) {
        this.applyTop.setValue(Boolean.valueOf(z));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean getApplyEnd() {
        return ((Boolean) this.applyEnd.getValue()).booleanValue();
    }

    public final void setApplyEnd(boolean z) {
        this.applyEnd.setValue(Boolean.valueOf(z));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean getApplyBottom() {
        return ((Boolean) this.applyBottom.getValue()).booleanValue();
    }

    public final void setApplyBottom(boolean z) {
        this.applyBottom.setValue(Boolean.valueOf(z));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: getAdditionalStart-D9Ej5fM, reason: not valid java name */
    public final float m11558getAdditionalStartD9Ej5fM() {
        return ((Dp) this.additionalStart.getValue()).m9438unboximpl();
    }

    /* JADX INFO: renamed from: setAdditionalStart-0680j_4, reason: not valid java name */
    public final void m11562setAdditionalStart0680j_4(float f) {
        this.additionalStart.setValue(Dp.m9422boximpl(f));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: getAdditionalTop-D9Ej5fM, reason: not valid java name */
    public final float m11559getAdditionalTopD9Ej5fM() {
        return ((Dp) this.additionalTop.getValue()).m9438unboximpl();
    }

    /* JADX INFO: renamed from: setAdditionalTop-0680j_4, reason: not valid java name */
    public final void m11563setAdditionalTop0680j_4(float f) {
        this.additionalTop.setValue(Dp.m9422boximpl(f));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: getAdditionalEnd-D9Ej5fM, reason: not valid java name */
    public final float m11557getAdditionalEndD9Ej5fM() {
        return ((Dp) this.additionalEnd.getValue()).m9438unboximpl();
    }

    /* JADX INFO: renamed from: setAdditionalEnd-0680j_4, reason: not valid java name */
    public final void m11561setAdditionalEnd0680j_4(float f) {
        this.additionalEnd.setValue(Dp.m9422boximpl(f));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: getAdditionalBottom-D9Ej5fM, reason: not valid java name */
    public final float m11556getAdditionalBottomD9Ej5fM() {
        return ((Dp) this.additionalBottom.getValue()).m9438unboximpl();
    }

    /* JADX INFO: renamed from: setAdditionalBottom-0680j_4, reason: not valid java name */
    public final void m11560setAdditionalBottom0680j_4(float f) {
        this.additionalBottom.setValue(Dp.m9422boximpl(f));
    }

    @Override // androidx.compose.foundation.layout.PaddingValues
    /* JADX INFO: renamed from: calculateLeftPadding-u2uoSUM */
    public float mo1994calculateLeftPaddingu2uoSUM(LayoutDirection layoutDirection) {
        Intrinsics.checkNotNullParameter(layoutDirection, "layoutDirection");
        int i = WhenMappings.$EnumSwitchMapping$0[layoutDirection.ordinal()];
        if (i == 1) {
            return Dp.m9424constructorimpl(m11558getAdditionalStartD9Ej5fM() + (getApplyStart() ? this.density.mo1628toDpu2uoSUM(this.insets.getLeft()) : Dp.m9424constructorimpl(0.0f)));
        }
        if (i == 2) {
            return Dp.m9424constructorimpl(m11557getAdditionalEndD9Ej5fM() + (getApplyEnd() ? this.density.mo1628toDpu2uoSUM(this.insets.getLeft()) : Dp.m9424constructorimpl(0.0f)));
        }
        throw new NoWhenBranchMatchedException();
    }

    @Override // androidx.compose.foundation.layout.PaddingValues
    /* JADX INFO: renamed from: calculateTopPadding-D9Ej5fM */
    public float getTop() {
        return Dp.m9424constructorimpl(m11559getAdditionalTopD9Ej5fM() + (getApplyTop() ? this.density.mo1628toDpu2uoSUM(this.insets.getTop()) : Dp.m9424constructorimpl(0.0f)));
    }

    @Override // androidx.compose.foundation.layout.PaddingValues
    /* JADX INFO: renamed from: calculateRightPadding-u2uoSUM */
    public float mo1995calculateRightPaddingu2uoSUM(LayoutDirection layoutDirection) {
        Intrinsics.checkNotNullParameter(layoutDirection, "layoutDirection");
        int i = WhenMappings.$EnumSwitchMapping$0[layoutDirection.ordinal()];
        if (i == 1) {
            return Dp.m9424constructorimpl(m11557getAdditionalEndD9Ej5fM() + (getApplyEnd() ? this.density.mo1628toDpu2uoSUM(this.insets.getRight()) : Dp.m9424constructorimpl(0.0f)));
        }
        if (i == 2) {
            return Dp.m9424constructorimpl(m11558getAdditionalStartD9Ej5fM() + (getApplyStart() ? this.density.mo1628toDpu2uoSUM(this.insets.getRight()) : Dp.m9424constructorimpl(0.0f)));
        }
        throw new NoWhenBranchMatchedException();
    }

    @Override // androidx.compose.foundation.layout.PaddingValues
    /* JADX INFO: renamed from: calculateBottomPadding-D9Ej5fM */
    public float getBottom() {
        return Dp.m9424constructorimpl(m11556getAdditionalBottomD9Ej5fM() + (getApplyBottom() ? this.density.mo1628toDpu2uoSUM(this.insets.getBottom()) : Dp.m9424constructorimpl(0.0f)));
    }
}
