package com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.passFail;

import android.os.Bundle;
import android.view.View;
import com.cccis.cccone.R;
import com.cccis.cccone.databinding.WorkFileChecklistSopitemDetailPassfailBinding;
import com.cccis.cccone.p002domainobjects.SopItemType;
import com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.common.SopItemDetailBaseFragment;
import com.google.android.gms.analytics.ecommerce.Promotion;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SopItemPassFailDetailFragment.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0016¢\u0006\u0004\b\u0003\u0010\u0004B\u0011\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0003\u0010\u0006J\b\u0010\u0007\u001a\u00020\bH\u0016J\u001a\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0016J\u0010\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0015\u001a\u00020\u0016H\u0016J\b\u0010\u0017\u001a\u00020\u000fH\u0016R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u000b\u001a\u00020\n8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\r¨\u0006\u0018"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/checklistTab/sopItemDetail/passFail/SopItemPassFailDetailFragment;", "Lcom/cccis/cccone/views/workFile/areas/checklistTab/sopItemDetail/common/SopItemDetailBaseFragment;", "Lcom/cccis/cccone/views/workFile/areas/checklistTab/sopItemDetail/passFail/SopItemPassFailModel;", "<init>", "()V", "vm", "(Lcom/cccis/cccone/views/workFile/areas/checklistTab/sopItemDetail/passFail/SopItemPassFailModel;)V", "getLayoutRes", "", "_binding", "Lcom/cccis/cccone/databinding/WorkFileChecklistSopitemDetailPassfailBinding;", "binding", "getBinding", "()Lcom/cccis/cccone/databinding/WorkFileChecklistSopitemDetailPassfailBinding;", "onViewCreated", "", Promotion.ACTION_VIEW, "Landroid/view/View;", "savedInstanceState", "Landroid/os/Bundle;", "onKeyboardVisibilityChanged", "isKeyboardVisible", "", "onDestroyView", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class SopItemPassFailDetailFragment extends SopItemDetailBaseFragment<SopItemPassFailModel> {
    public static final int $stable = 8;
    private WorkFileChecklistSopitemDetailPassfailBinding _binding;

    public SopItemPassFailDetailFragment() {
    }

    public SopItemPassFailDetailFragment(SopItemPassFailModel vm) {
        Intrinsics.checkNotNullParameter(vm, "vm");
        setBaseModel(vm);
    }

    @Override // com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.common.ISopItemFragment
    public int getLayoutRes() {
        return R.layout.work_file_checklist_sopitem_detail_passfail;
    }

    private final WorkFileChecklistSopitemDetailPassfailBinding getBinding() {
        WorkFileChecklistSopitemDetailPassfailBinding workFileChecklistSopitemDetailPassfailBinding = this._binding;
        Intrinsics.checkNotNull(workFileChecklistSopitemDetailPassfailBinding);
        return workFileChecklistSopitemDetailPassfailBinding;
    }

    @Override // com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.common.SopItemBaseFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        this._binding = WorkFileChecklistSopitemDetailPassfailBinding.bind(view);
        if (getViewModel().getSopItem().sopItemType == SopItemType.YesNo) {
            getBinding().passBtn.setText(R.string.yes_all_caps);
            getBinding().failBtn.setText(R.string.no_all_caps);
        }
        getBinding().passBtn.setOnClickListener(new View.OnClickListener() { // from class: com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.passFail.SopItemPassFailDetailFragment$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                SopItemPassFailDetailFragment.onViewCreated$lambda$0(this.f$0, view2);
            }
        });
        getBinding().failBtn.setOnClickListener(new View.OnClickListener() { // from class: com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.passFail.SopItemPassFailDetailFragment$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                SopItemPassFailDetailFragment.onViewCreated$lambda$1(this.f$0, view2);
            }
        });
    }

    static final void onViewCreated$lambda$0(SopItemPassFailDetailFragment sopItemPassFailDetailFragment, View view) {
        sopItemPassFailDetailFragment.getViewModel().setFragment(sopItemPassFailDetailFragment);
        sopItemPassFailDetailFragment.getViewModel().onPass(sopItemPassFailDetailFragment.getRequireActivity());
    }

    static final void onViewCreated$lambda$1(SopItemPassFailDetailFragment sopItemPassFailDetailFragment, View view) {
        sopItemPassFailDetailFragment.getViewModel().setFragment(sopItemPassFailDetailFragment);
        sopItemPassFailDetailFragment.getViewModel().onFail(sopItemPassFailDetailFragment.getRequireActivity());
    }

    @Override // com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.common.SopItemBaseFragment
    public void onKeyboardVisibilityChanged(boolean isKeyboardVisible) {
        descriptionLabelVisibilityHandler(isKeyboardVisible);
    }

    @Override // com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.common.SopItemDetailBaseFragment, com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.common.SopItemBaseFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        this._binding = null;
        super.onDestroyView();
    }
}
