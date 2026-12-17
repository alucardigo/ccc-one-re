package com.cccis.cccone.views.workFile.areas.jumpstart.loading;

import androidx.constraintlayout.compose.ConstrainScope;
import androidx.constraintlayout.compose.ConstrainedLayoutReference;
import androidx.constraintlayout.compose.HorizontalAnchorable;
import androidx.constraintlayout.compose.VerticalAnchorable;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: JumpstartPoiSelectView.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
final class JumpstartPoiSelectViewKt$JumpstartPoiSelectView$2$1$4$1 implements Function1<ConstrainScope, Unit> {
    final /* synthetic */ ConstrainedLayoutReference $pillarRightBtn;
    final /* synthetic */ ConstrainedLayoutReference $vehicleImage;

    JumpstartPoiSelectViewKt$JumpstartPoiSelectView$2$1$4$1(ConstrainedLayoutReference constrainedLayoutReference, ConstrainedLayoutReference constrainedLayoutReference2) {
        this.$vehicleImage = constrainedLayoutReference;
        this.$pillarRightBtn = constrainedLayoutReference2;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(ConstrainScope constrainScope) {
        invoke2(constrainScope);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(ConstrainScope constrainAs) {
        Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
        HorizontalAnchorable.m9799linkToVpY3zN4$default(constrainAs.getTop(), this.$vehicleImage.getTop(), 0.0f, 0.0f, 6, (Object) null);
        HorizontalAnchorable.m9799linkToVpY3zN4$default(constrainAs.getBottom(), this.$pillarRightBtn.getTop(), 0.0f, 0.0f, 6, (Object) null);
        VerticalAnchorable.m9896linkToVpY3zN4$default(constrainAs.getStart(), this.$vehicleImage.getEnd(), 0.0f, 0.0f, 6, null);
    }
}
