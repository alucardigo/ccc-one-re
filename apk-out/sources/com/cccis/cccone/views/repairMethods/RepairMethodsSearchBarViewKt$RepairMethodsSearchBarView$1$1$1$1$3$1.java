package com.cccis.cccone.views.repairMethods;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RepairMethodsSearchBarView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
final /* synthetic */ class RepairMethodsSearchBarViewKt$RepairMethodsSearchBarView$1$1$1$1$3$1 extends FunctionReferenceImpl implements Function1<String, Unit> {
    RepairMethodsSearchBarViewKt$RepairMethodsSearchBarView$1$1$1$1$3$1(Object obj) {
        super(1, obj, RepairMethodsViewModel.class, "onSearchTermChanged", "onSearchTermChanged(Ljava/lang/String;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(String str) {
        invoke2(str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(String p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        ((RepairMethodsViewModel) this.receiver).onSearchTermChanged(p0);
    }
}
