package com.cccis.cccone.views.navigationHub.user_profile.cameraPreview;

import androidx.constraintlayout.compose.ConstrainScope;
import androidx.constraintlayout.compose.ConstrainedLayoutReference;
import androidx.constraintlayout.compose.HorizontalAnchorable;
import androidx.constraintlayout.compose.VerticalAnchorable;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MyAccountPreviewPhotoView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
final class MyAccountPreviewPhotoViewKt$MyAccountPreviewPhotoView$1$3$1 implements Function1<ConstrainScope, Unit> {
    final /* synthetic */ ConstrainedLayoutReference $bottomToolbar;
    final /* synthetic */ ConstrainedLayoutReference $topBar;

    MyAccountPreviewPhotoViewKt$MyAccountPreviewPhotoView$1$3$1(ConstrainedLayoutReference constrainedLayoutReference, ConstrainedLayoutReference constrainedLayoutReference2) {
        this.$topBar = constrainedLayoutReference;
        this.$bottomToolbar = constrainedLayoutReference2;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(ConstrainScope constrainScope) {
        invoke2(constrainScope);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(ConstrainScope constrainAs) {
        Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
        HorizontalAnchorable.m9799linkToVpY3zN4$default(constrainAs.getTop(), this.$topBar.getBottom(), 0.0f, 0.0f, 6, (Object) null);
        VerticalAnchorable.m9896linkToVpY3zN4$default(constrainAs.getStart(), constrainAs.getParent().getStart(), 0.0f, 0.0f, 6, null);
        VerticalAnchorable.m9896linkToVpY3zN4$default(constrainAs.getEnd(), constrainAs.getParent().getEnd(), 0.0f, 0.0f, 6, null);
        HorizontalAnchorable.m9799linkToVpY3zN4$default(constrainAs.getBottom(), this.$bottomToolbar.getTop(), 0.0f, 0.0f, 6, (Object) null);
    }
}
