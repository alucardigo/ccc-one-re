package com.cccis.cccone.views.workFile.areas.tlValuation.claim;

import com.cccis.cccone.rfmobilex.tlvaluation.viewModel.claim.TLValuationClaimViewModel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: TLValuationClaimView.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
final /* synthetic */ class TLValuationClaimViewKt$TLValuationClaimView$4$1$1$2$1$1 extends FunctionReferenceImpl implements Function1<String, Unit> {
    TLValuationClaimViewKt$TLValuationClaimView$4$1$1$2$1$1(Object obj) {
        super(1, obj, TLValuationClaimViewModel.class, "onAdjusterFirstNameChanged", "onAdjusterFirstNameChanged(Ljava/lang/String;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(String str) {
        invoke2(str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(String str) {
        ((TLValuationClaimViewModel) this.receiver).onAdjusterFirstNameChanged(str);
    }
}
