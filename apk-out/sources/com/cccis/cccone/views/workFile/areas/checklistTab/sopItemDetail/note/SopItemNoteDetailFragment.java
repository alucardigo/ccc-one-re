package com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.note;

import android.os.Bundle;
import android.view.View;
import com.cccis.cccone.R;
import com.cccis.cccone.databinding.WorkFileChecklistSopitemDetailNoteViewBinding;
import com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.common.SopItemDetailActivity;
import com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.common.SopItemDetailBaseFragment;
import com.google.android.gms.analytics.ecommerce.Promotion;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SopItemNoteDetailFragment.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0016¢\u0006\u0004\b\u0003\u0010\u0004B\u0011\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0003\u0010\u0006J\b\u0010\u0007\u001a\u00020\bH\u0016J\u001a\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0016J\b\u0010\u0014\u001a\u00020\u000fH\u0016R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u000b\u001a\u00020\n8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\r¨\u0006\u0015"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/checklistTab/sopItemDetail/note/SopItemNoteDetailFragment;", "Lcom/cccis/cccone/views/workFile/areas/checklistTab/sopItemDetail/common/SopItemDetailBaseFragment;", "Lcom/cccis/cccone/views/workFile/areas/checklistTab/sopItemDetail/note/SopItemNoteDetailModel;", "<init>", "()V", "vm", "(Lcom/cccis/cccone/views/workFile/areas/checklistTab/sopItemDetail/note/SopItemNoteDetailModel;)V", "getLayoutRes", "", "_binding", "Lcom/cccis/cccone/databinding/WorkFileChecklistSopitemDetailNoteViewBinding;", "binding", "getBinding", "()Lcom/cccis/cccone/databinding/WorkFileChecklistSopitemDetailNoteViewBinding;", "onViewCreated", "", Promotion.ACTION_VIEW, "Landroid/view/View;", "savedInstanceState", "Landroid/os/Bundle;", "onDestroyView", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class SopItemNoteDetailFragment extends SopItemDetailBaseFragment<SopItemNoteDetailModel> {
    public static final int $stable = 8;
    private WorkFileChecklistSopitemDetailNoteViewBinding _binding;

    public SopItemNoteDetailFragment() {
    }

    public SopItemNoteDetailFragment(SopItemNoteDetailModel vm) {
        Intrinsics.checkNotNullParameter(vm, "vm");
        setBaseModel(vm);
    }

    @Override // com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.common.ISopItemFragment
    public int getLayoutRes() {
        return R.layout.work_file_checklist_sopitem_detail_note_view;
    }

    private final WorkFileChecklistSopitemDetailNoteViewBinding getBinding() {
        WorkFileChecklistSopitemDetailNoteViewBinding workFileChecklistSopitemDetailNoteViewBinding = this._binding;
        Intrinsics.checkNotNull(workFileChecklistSopitemDetailNoteViewBinding);
        return workFileChecklistSopitemDetailNoteViewBinding;
    }

    @Override // com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.common.SopItemBaseFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        this._binding = WorkFileChecklistSopitemDetailNoteViewBinding.bind(view);
        getBinding().saveButton.setOnClickListener(new View.OnClickListener() { // from class: com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.note.SopItemNoteDetailFragment$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                SopItemNoteDetailFragment.onViewCreated$lambda$0(this.f$0, view2);
            }
        });
        getBinding().cancelButton.setOnClickListener(new View.OnClickListener() { // from class: com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.note.SopItemNoteDetailFragment$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                SopItemNoteDetailFragment.onViewCreated$lambda$1(this.f$0, view2);
            }
        });
    }

    static final void onViewCreated$lambda$0(SopItemNoteDetailFragment sopItemNoteDetailFragment, View view) {
        sopItemNoteDetailFragment.getViewModel().setFragment(sopItemNoteDetailFragment);
        sopItemNoteDetailFragment.getViewModel().saveAsync(sopItemNoteDetailFragment.getRequireActivity());
    }

    static final void onViewCreated$lambda$1(SopItemNoteDetailFragment sopItemNoteDetailFragment, View view) {
        SopItemDetailActivity sopItemActivity = sopItemNoteDetailFragment.getSopItemActivity();
        if (sopItemActivity != null) {
            sopItemActivity.endImmediately();
        }
    }

    @Override // com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.common.SopItemDetailBaseFragment, com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.common.SopItemBaseFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        this._binding = null;
        super.onDestroyView();
    }
}
