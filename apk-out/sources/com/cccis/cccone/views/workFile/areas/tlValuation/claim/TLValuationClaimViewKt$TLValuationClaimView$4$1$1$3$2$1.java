package com.cccis.cccone.views.workFile.areas.tlValuation.claim;

import com.cccis.cccone.domainObjects.eaas.contact.ModernPhoneType;
import com.cccis.cccone.rfmobilex.tlvaluation.viewModel.claim.TLValuationClaimViewModel;
import com.cccis.cccone.xrfmobile.core.ui.componentModel.PickerItem;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: TLValuationClaimView.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
final /* synthetic */ class TLValuationClaimViewKt$TLValuationClaimView$4$1$1$3$2$1 extends FunctionReferenceImpl implements Function1<PickerItem<ModernPhoneType>, Unit> {
    TLValuationClaimViewKt$TLValuationClaimView$4$1$1$3$2$1(Object obj) {
        super(1, obj, TLValuationClaimViewModel.class, "onAdjusterPhoneTypeChanged", "onAdjusterPhoneTypeChanged(Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/PickerItem;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(PickerItem<ModernPhoneType> pickerItem) {
        invoke2(pickerItem);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(PickerItem<ModernPhoneType> pickerItem) {
        ((TLValuationClaimViewModel) this.receiver).onAdjusterPhoneTypeChanged(pickerItem);
    }
}
