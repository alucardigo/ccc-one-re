package com.cccis.cccone.views.workFile.areas.tlValuation.refurbishments;

import com.cccis.cccone.rfmobilex.tlvaluation.viewModel.refurbishments.detail.TLValuationRefurbishmentDetailViewModel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: TLValuationRefurbishmentDetailView.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
final /* synthetic */ class TLValuationRefurbishmentDetailViewKt$TLValuationRefurbishmentDetailView$5$1$1$1$3$1 extends FunctionReferenceImpl implements Function1<Short, Unit> {
    TLValuationRefurbishmentDetailViewKt$TLValuationRefurbishmentDetailView$5$1$1$1$3$1(Object obj) {
        super(1, obj, TLValuationRefurbishmentDetailViewModel.class, "onNumberOfTiresChanged", "onNumberOfTiresChanged(Ljava/lang/Short;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Short sh) {
        invoke2(sh);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(Short sh) {
        ((TLValuationRefurbishmentDetailViewModel) this.receiver).onNumberOfTiresChanged(sh);
    }
}
