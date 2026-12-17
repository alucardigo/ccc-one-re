package com.cccis.cccone.app.beamer;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: BeamerFeedView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
final class BeamerFeedViewKt$BeamerFeedView$3$5$1 implements Function0<Unit> {
    final /* synthetic */ Function0<Unit> $onClose;

    BeamerFeedViewKt$BeamerFeedView$3$5$1(Function0<Unit> function0) {
        this.$onClose = function0;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        this.$onClose.invoke();
    }
}
