package com.google.accompanist.insets;

import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.IntrinsicMeasurable;
import androidx.compose.ui.layout.IntrinsicMeasureScope;
import androidx.compose.ui.layout.LayoutModifier;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.ConstraintsKt;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: Size.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0082\b\u0018\u00002\u00020\u0001B<\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u0007ø\u0001\u0000¢\u0006\u0002\u0010\u000bJ\t\u0010\u0012\u001a\u00020\u0003HÂ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0005HÂ\u0003J\u0019\u0010\u0014\u001a\u00020\u0007HÂ\u0003ø\u0001\u0000ø\u0001\u0002ø\u0001\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\tHÂ\u0003J\u0019\u0010\u0018\u001a\u00020\u0007HÂ\u0003ø\u0001\u0000ø\u0001\u0002ø\u0001\u0001¢\u0006\u0004\b\u0019\u0010\u0016JL\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\n\u001a\u00020\u0007HÆ\u0001ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u0013\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010 HÖ\u0003J\t\u0010!\u001a\u00020\"HÖ\u0001J\t\u0010#\u001a\u00020$HÖ\u0001J\u001c\u0010%\u001a\u00020\"*\u00020&2\u0006\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020\"H\u0016J\u001c\u0010*\u001a\u00020\"*\u00020&2\u0006\u0010'\u001a\u00020(2\u0006\u0010+\u001a\u00020\"H\u0016J)\u0010,\u001a\u00020-*\u00020.2\u0006\u0010'\u001a\u00020/2\u0006\u00100\u001a\u00020\u000eH\u0016ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b1\u00102J\u001c\u00103\u001a\u00020\"*\u00020&2\u0006\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020\"H\u0016J\u001c\u00104\u001a\u00020\"*\u00020&2\u0006\u0010'\u001a\u00020(2\u0006\u0010+\u001a\u00020\"H\u0016R\u0019\u0010\n\u001a\u00020\u0007X\u0082\u0004ø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\u0004\n\u0002\u0010\fR\u0019\u0010\u0006\u001a\u00020\u0007X\u0082\u0004ø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\u0004\n\u0002\u0010\fR\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R!\u0010\r\u001a\u00020\u000e*\u00020\u000f8BX\u0082\u0004ø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011\u0082\u0002\u000f\n\u0002\b\u0019\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u00065"}, d2 = {"Lcom/google/accompanist/insets/InsetsSizeModifier;", "Landroidx/compose/ui/layout/LayoutModifier;", "insetsType", "Lcom/google/accompanist/insets/WindowInsets$Type;", "widthSide", "Lcom/google/accompanist/insets/HorizontalSide;", "additionalWidth", "Landroidx/compose/ui/unit/Dp;", "heightSide", "Lcom/google/accompanist/insets/VerticalSide;", "additionalHeight", "(Lcom/google/accompanist/insets/WindowInsets$Type;Lcom/google/accompanist/insets/HorizontalSide;FLcom/google/accompanist/insets/VerticalSide;FLkotlin/jvm/internal/DefaultConstructorMarker;)V", "F", "targetConstraints", "Landroidx/compose/ui/unit/Constraints;", "Landroidx/compose/ui/unit/Density;", "getTargetConstraints-OenEA2s", "(Landroidx/compose/ui/unit/Density;)J", "component1", "component2", "component3", "component3-D9Ej5fM", "()F", "component4", "component5", "component5-D9Ej5fM", "copy", "copy---FCswI", "(Lcom/google/accompanist/insets/WindowInsets$Type;Lcom/google/accompanist/insets/HorizontalSide;FLcom/google/accompanist/insets/VerticalSide;F)Lcom/google/accompanist/insets/InsetsSizeModifier;", "equals", "", "other", "", "hashCode", "", "toString", "", "maxIntrinsicHeight", "Landroidx/compose/ui/layout/IntrinsicMeasureScope;", "measurable", "Landroidx/compose/ui/layout/IntrinsicMeasurable;", "width", "maxIntrinsicWidth", "height", "measure", "Landroidx/compose/ui/layout/MeasureResult;", "Landroidx/compose/ui/layout/MeasureScope;", "Landroidx/compose/ui/layout/Measurable;", "constraints", "measure-3p2s80s", "(Landroidx/compose/ui/layout/MeasureScope;Landroidx/compose/ui/layout/Measurable;J)Landroidx/compose/ui/layout/MeasureResult;", "minIntrinsicHeight", "minIntrinsicWidth", "insets_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
final /* data */ class InsetsSizeModifier implements LayoutModifier {
    private final float additionalHeight;
    private final float additionalWidth;
    private final VerticalSide heightSide;
    private final WindowInsets.Type insetsType;
    private final HorizontalSide widthSide;

    /* JADX INFO: compiled from: Size.kt */
    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[HorizontalSide.values().length];
            iArr[HorizontalSide.Left.ordinal()] = 1;
            iArr[HorizontalSide.Right.ordinal()] = 2;
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[VerticalSide.values().length];
            iArr2[VerticalSide.Top.ordinal()] = 1;
            iArr2[VerticalSide.Bottom.ordinal()] = 2;
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    public /* synthetic */ InsetsSizeModifier(WindowInsets.Type type, HorizontalSide horizontalSide, float f, VerticalSide verticalSide, float f2, DefaultConstructorMarker defaultConstructorMarker) {
        this(type, horizontalSide, f, verticalSide, f2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    private final WindowInsets.Type getInsetsType() {
        return this.insetsType;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    private final HorizontalSide getWidthSide() {
        return this.widthSide;
    }

    /* JADX INFO: renamed from: component3-D9Ej5fM, reason: not valid java name and from getter */
    private final float getAdditionalWidth() {
        return this.additionalWidth;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    private final VerticalSide getHeightSide() {
        return this.heightSide;
    }

    /* JADX INFO: renamed from: component5-D9Ej5fM, reason: not valid java name and from getter */
    private final float getAdditionalHeight() {
        return this.additionalHeight;
    }

    /* JADX INFO: renamed from: copy---FCswI$default, reason: not valid java name */
    public static /* synthetic */ InsetsSizeModifier m11566copyFCswI$default(InsetsSizeModifier insetsSizeModifier, WindowInsets.Type type, HorizontalSide horizontalSide, float f, VerticalSide verticalSide, float f2, int i, Object obj) {
        if ((i & 1) != 0) {
            type = insetsSizeModifier.insetsType;
        }
        if ((i & 2) != 0) {
            horizontalSide = insetsSizeModifier.widthSide;
        }
        if ((i & 4) != 0) {
            f = insetsSizeModifier.additionalWidth;
        }
        if ((i & 8) != 0) {
            verticalSide = insetsSizeModifier.heightSide;
        }
        if ((i & 16) != 0) {
            f2 = insetsSizeModifier.additionalHeight;
        }
        float f3 = f2;
        float f4 = f;
        return insetsSizeModifier.m11568copyFCswI(type, horizontalSide, f4, verticalSide, f3);
    }

    /* JADX INFO: renamed from: copy---FCswI, reason: not valid java name */
    public final InsetsSizeModifier m11568copyFCswI(WindowInsets.Type insetsType, HorizontalSide widthSide, float additionalWidth, VerticalSide heightSide, float additionalHeight) {
        Intrinsics.checkNotNullParameter(insetsType, "insetsType");
        return new InsetsSizeModifier(insetsType, widthSide, additionalWidth, heightSide, additionalHeight, null);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof InsetsSizeModifier)) {
            return false;
        }
        InsetsSizeModifier insetsSizeModifier = (InsetsSizeModifier) other;
        return Intrinsics.areEqual(this.insetsType, insetsSizeModifier.insetsType) && this.widthSide == insetsSizeModifier.widthSide && Dp.m9429equalsimpl0(this.additionalWidth, insetsSizeModifier.additionalWidth) && this.heightSide == insetsSizeModifier.heightSide && Dp.m9429equalsimpl0(this.additionalHeight, insetsSizeModifier.additionalHeight);
    }

    public int hashCode() {
        int iHashCode = this.insetsType.hashCode() * 31;
        HorizontalSide horizontalSide = this.widthSide;
        int iHashCode2 = (((iHashCode + (horizontalSide == null ? 0 : horizontalSide.hashCode())) * 31) + Dp.m9430hashCodeimpl(this.additionalWidth)) * 31;
        VerticalSide verticalSide = this.heightSide;
        return ((iHashCode2 + (verticalSide != null ? verticalSide.hashCode() : 0)) * 31) + Dp.m9430hashCodeimpl(this.additionalHeight);
    }

    public String toString() {
        return "InsetsSizeModifier(insetsType=" + this.insetsType + ", widthSide=" + this.widthSide + ", additionalWidth=" + ((Object) Dp.m9435toStringimpl(this.additionalWidth)) + ", heightSide=" + this.heightSide + ", additionalHeight=" + ((Object) Dp.m9435toStringimpl(this.additionalHeight)) + ')';
    }

    private InsetsSizeModifier(WindowInsets.Type type, HorizontalSide horizontalSide, float f, VerticalSide verticalSide, float f2) {
        this.insetsType = type;
        this.widthSide = horizontalSide;
        this.additionalWidth = f;
        this.heightSide = verticalSide;
        this.additionalHeight = f2;
    }

    @Override // androidx.compose.ui.Modifier.Element, androidx.compose.ui.Modifier
    public boolean all(Function1<? super Modifier.Element, Boolean> function1) {
        return LayoutModifier.DefaultImpls.all(this, function1);
    }

    @Override // androidx.compose.ui.Modifier.Element, androidx.compose.ui.Modifier
    public boolean any(Function1<? super Modifier.Element, Boolean> function1) {
        return LayoutModifier.DefaultImpls.any(this, function1);
    }

    @Override // androidx.compose.ui.Modifier.Element, androidx.compose.ui.Modifier
    public <R> R foldIn(R r, Function2<? super R, ? super Modifier.Element, ? extends R> function2) {
        return (R) LayoutModifier.DefaultImpls.foldIn(this, r, function2);
    }

    @Override // androidx.compose.ui.Modifier.Element, androidx.compose.ui.Modifier
    public <R> R foldOut(R r, Function2<? super Modifier.Element, ? super R, ? extends R> function2) {
        return (R) LayoutModifier.DefaultImpls.foldOut(this, r, function2);
    }

    @Override // androidx.compose.ui.Modifier
    public Modifier then(Modifier modifier) {
        return LayoutModifier.DefaultImpls.then(this, modifier);
    }

    /* JADX INFO: renamed from: getTargetConstraints-OenEA2s, reason: not valid java name */
    private final long m11567getTargetConstraintsOenEA2s(Density density) {
        int left;
        int i;
        int top;
        int left2;
        int iMo1625roundToPx0680j_4 = density.mo1625roundToPx0680j_4(this.additionalWidth);
        int iMo1625roundToPx0680j_5 = density.mo1625roundToPx0680j_4(this.additionalHeight);
        HorizontalSide horizontalSide = this.widthSide;
        int i2 = horizontalSide == null ? -1 : WhenMappings.$EnumSwitchMapping$0[horizontalSide.ordinal()];
        int top2 = 0;
        if (i2 == -1) {
            left = 0;
        } else if (i2 == 1) {
            left = this.insetsType.getLeft();
        } else if (i2 == 2) {
            left = this.insetsType.getRight();
        } else {
            throw new NoWhenBranchMatchedException();
        }
        int i3 = left + iMo1625roundToPx0680j_4;
        VerticalSide verticalSide = this.heightSide;
        int i4 = verticalSide == null ? -1 : WhenMappings.$EnumSwitchMapping$1[verticalSide.ordinal()];
        if (i4 != -1) {
            if (i4 == 1) {
                top2 = this.insetsType.getTop();
            } else if (i4 == 2) {
                top2 = this.insetsType.getBottom();
            } else {
                throw new NoWhenBranchMatchedException();
            }
        }
        int i5 = top2 + iMo1625roundToPx0680j_5;
        HorizontalSide horizontalSide2 = this.widthSide;
        int i6 = horizontalSide2 == null ? -1 : WhenMappings.$EnumSwitchMapping$0[horizontalSide2.ordinal()];
        int i7 = Integer.MAX_VALUE;
        if (i6 != -1) {
            if (i6 == 1) {
                left2 = this.insetsType.getLeft();
            } else if (i6 == 2) {
                left2 = this.insetsType.getRight();
            } else {
                throw new NoWhenBranchMatchedException();
            }
            i = left2 + iMo1625roundToPx0680j_4;
        } else {
            i = Integer.MAX_VALUE;
        }
        VerticalSide verticalSide2 = this.heightSide;
        int i8 = verticalSide2 == null ? -1 : WhenMappings.$EnumSwitchMapping$1[verticalSide2.ordinal()];
        if (i8 != -1) {
            if (i8 == 1) {
                top = this.insetsType.getTop();
            } else if (i8 == 2) {
                top = this.insetsType.getBottom();
            } else {
                throw new NoWhenBranchMatchedException();
            }
            i7 = top + iMo1625roundToPx0680j_5;
        }
        return ConstraintsKt.Constraints(i3, i, i5, i7);
    }

    @Override // androidx.compose.ui.layout.LayoutModifier
    /* JADX INFO: renamed from: measure-3p2s80s */
    public MeasureResult mo2424measure3p2s80s(MeasureScope receiver, Measurable measurable, long j) {
        int iCoerceAtMost;
        int iCoerceAtLeast;
        int iCoerceAtMost2;
        int iCoerceAtLeast2;
        Intrinsics.checkNotNullParameter(receiver, "$receiver");
        Intrinsics.checkNotNullParameter(measurable, "measurable");
        long jM11567getTargetConstraintsOenEA2s = m11567getTargetConstraintsOenEA2s(receiver);
        if (this.widthSide != null) {
            iCoerceAtMost = Constraints.m9379getMinWidthimpl(jM11567getTargetConstraintsOenEA2s);
        } else {
            iCoerceAtMost = RangesKt.coerceAtMost(Constraints.m9379getMinWidthimpl(j), Constraints.m9377getMaxWidthimpl(jM11567getTargetConstraintsOenEA2s));
        }
        if (this.widthSide != null) {
            iCoerceAtLeast = Constraints.m9377getMaxWidthimpl(jM11567getTargetConstraintsOenEA2s);
        } else {
            iCoerceAtLeast = RangesKt.coerceAtLeast(Constraints.m9377getMaxWidthimpl(j), Constraints.m9379getMinWidthimpl(jM11567getTargetConstraintsOenEA2s));
        }
        if (this.heightSide != null) {
            iCoerceAtMost2 = Constraints.m9378getMinHeightimpl(jM11567getTargetConstraintsOenEA2s);
        } else {
            iCoerceAtMost2 = RangesKt.coerceAtMost(Constraints.m9378getMinHeightimpl(j), Constraints.m9376getMaxHeightimpl(jM11567getTargetConstraintsOenEA2s));
        }
        if (this.heightSide != null) {
            iCoerceAtLeast2 = Constraints.m9376getMaxHeightimpl(jM11567getTargetConstraintsOenEA2s);
        } else {
            iCoerceAtLeast2 = RangesKt.coerceAtLeast(Constraints.m9376getMaxHeightimpl(j), Constraints.m9378getMinHeightimpl(jM11567getTargetConstraintsOenEA2s));
        }
        final Placeable placeableMo8057measureBRTryo0 = measurable.mo8057measureBRTryo0(ConstraintsKt.Constraints(iCoerceAtMost, iCoerceAtLeast, iCoerceAtMost2, iCoerceAtLeast2));
        return MeasureScope.layout$default(receiver, placeableMo8057measureBRTryo0.getWidth(), placeableMo8057measureBRTryo0.getHeight(), null, new Function1<Placeable.PlacementScope, Unit>() { // from class: com.google.accompanist.insets.InsetsSizeModifier$measure$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Placeable.PlacementScope placementScope) {
                invoke2(placementScope);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Placeable.PlacementScope layout) {
                Intrinsics.checkNotNullParameter(layout, "$this$layout");
                Placeable.PlacementScope.place$default(layout, placeableMo8057measureBRTryo0, 0, 0, 0.0f, 4, null);
            }
        }, 4, null);
    }

    @Override // androidx.compose.ui.layout.LayoutModifier
    public int minIntrinsicWidth(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable measurable, int i) {
        Intrinsics.checkNotNullParameter(intrinsicMeasureScope, "<this>");
        Intrinsics.checkNotNullParameter(measurable, "measurable");
        int iMinIntrinsicWidth = measurable.minIntrinsicWidth(i);
        long jM11567getTargetConstraintsOenEA2s = m11567getTargetConstraintsOenEA2s(intrinsicMeasureScope);
        return RangesKt.coerceIn(iMinIntrinsicWidth, Constraints.m9379getMinWidthimpl(jM11567getTargetConstraintsOenEA2s), Constraints.m9377getMaxWidthimpl(jM11567getTargetConstraintsOenEA2s));
    }

    @Override // androidx.compose.ui.layout.LayoutModifier
    public int maxIntrinsicWidth(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable measurable, int i) {
        Intrinsics.checkNotNullParameter(intrinsicMeasureScope, "<this>");
        Intrinsics.checkNotNullParameter(measurable, "measurable");
        int iMaxIntrinsicWidth = measurable.maxIntrinsicWidth(i);
        long jM11567getTargetConstraintsOenEA2s = m11567getTargetConstraintsOenEA2s(intrinsicMeasureScope);
        return RangesKt.coerceIn(iMaxIntrinsicWidth, Constraints.m9379getMinWidthimpl(jM11567getTargetConstraintsOenEA2s), Constraints.m9377getMaxWidthimpl(jM11567getTargetConstraintsOenEA2s));
    }

    @Override // androidx.compose.ui.layout.LayoutModifier
    public int minIntrinsicHeight(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable measurable, int i) {
        Intrinsics.checkNotNullParameter(intrinsicMeasureScope, "<this>");
        Intrinsics.checkNotNullParameter(measurable, "measurable");
        int iMinIntrinsicHeight = measurable.minIntrinsicHeight(i);
        long jM11567getTargetConstraintsOenEA2s = m11567getTargetConstraintsOenEA2s(intrinsicMeasureScope);
        return RangesKt.coerceIn(iMinIntrinsicHeight, Constraints.m9378getMinHeightimpl(jM11567getTargetConstraintsOenEA2s), Constraints.m9376getMaxHeightimpl(jM11567getTargetConstraintsOenEA2s));
    }

    @Override // androidx.compose.ui.layout.LayoutModifier
    public int maxIntrinsicHeight(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable measurable, int i) {
        Intrinsics.checkNotNullParameter(intrinsicMeasureScope, "<this>");
        Intrinsics.checkNotNullParameter(measurable, "measurable");
        int iMaxIntrinsicHeight = measurable.maxIntrinsicHeight(i);
        long jM11567getTargetConstraintsOenEA2s = m11567getTargetConstraintsOenEA2s(intrinsicMeasureScope);
        return RangesKt.coerceIn(iMaxIntrinsicHeight, Constraints.m9378getMinHeightimpl(jM11567getTargetConstraintsOenEA2s), Constraints.m9376getMaxHeightimpl(jM11567getTargetConstraintsOenEA2s));
    }

    public /* synthetic */ InsetsSizeModifier(WindowInsets.Type type, HorizontalSide horizontalSide, float f, VerticalSide verticalSide, float f2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(type, (i & 2) != 0 ? null : horizontalSide, (i & 4) != 0 ? Dp.m9424constructorimpl(0.0f) : f, (i & 8) != 0 ? null : verticalSide, (i & 16) != 0 ? Dp.m9424constructorimpl(0.0f) : f2, null);
    }
}
