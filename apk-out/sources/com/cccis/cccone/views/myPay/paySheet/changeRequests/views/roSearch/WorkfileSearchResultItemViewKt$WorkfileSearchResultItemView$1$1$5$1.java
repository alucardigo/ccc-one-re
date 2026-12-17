package com.cccis.cccone.views.myPay.paySheet.changeRequests.views.roSearch;

import androidx.constraintlayout.compose.ConstrainScope;
import androidx.constraintlayout.compose.ConstrainedLayoutReference;
import androidx.constraintlayout.compose.Dimension;
import androidx.constraintlayout.compose.HorizontalAnchorable;
import androidx.constraintlayout.compose.VerticalAnchorable;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WorkfileSearchResultItemView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
final class WorkfileSearchResultItemViewKt$WorkfileSearchResultItemView$1$1$5$1 implements Function1<ConstrainScope, Unit> {
    final /* synthetic */ ConstrainedLayoutReference $cloudImageView;
    final /* synthetic */ ConstrainedLayoutReference $lowerDescriptionTextView;

    WorkfileSearchResultItemViewKt$WorkfileSearchResultItemView$1$1$5$1(ConstrainedLayoutReference constrainedLayoutReference, ConstrainedLayoutReference constrainedLayoutReference2) {
        this.$cloudImageView = constrainedLayoutReference;
        this.$lowerDescriptionTextView = constrainedLayoutReference2;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(ConstrainScope constrainScope) {
        invoke2(constrainScope);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(ConstrainScope constrainAs) {
        Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
        VerticalAnchorable.m9896linkToVpY3zN4$default(constrainAs.getStart(), this.$cloudImageView.getEnd(), 0.0f, 0.0f, 6, null);
        VerticalAnchorable.m9896linkToVpY3zN4$default(constrainAs.getEnd(), this.$lowerDescriptionTextView.getStart(), 0.0f, 0.0f, 6, null);
        HorizontalAnchorable.m9799linkToVpY3zN4$default(constrainAs.getBottom(), this.$cloudImageView.getBottom(), 0.0f, 0.0f, 6, (Object) null);
        constrainAs.setWidth(Dimension.INSTANCE.getFillToConstraints());
    }
}
