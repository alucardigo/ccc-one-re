package com.cccis.cccone.views.workFile.areas.totalLoss.result;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: TotalLossResultView.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
final class TotalLossResultViewKt$TotalLossResultView$2$1$7$1 implements Function0<Unit> {
    final /* synthetic */ Function0<Unit> $onClosed;

    TotalLossResultViewKt$TotalLossResultView$2$1$7$1(Function0<Unit> function0) {
        this.$onClosed = function0;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        Function0<Unit> function0 = this.$onClosed;
        if (function0 != null) {
            function0.invoke();
        }
    }
}
