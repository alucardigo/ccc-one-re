package com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.history;

import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.DividerItemDecoration;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.cccis.cccone.R;
import com.cccis.cccone.databinding.WorkFileChecklistSopitemHistoryListBinding;
import com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.common.SopItemBaseFragment;
import com.cccis.framework.core.android.imaging.BitmapProviderFactory;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SopItemHistoryFragment.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0016¢\u0006\u0004\b\u0002\u0010\u0003B\u0011\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0002\u0010\u0006J\b\u0010\u0012\u001a\u00020\u0013H\u0016J\u0010\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001cH\u0016J\b\u0010!\u001a\u00020\u001aH\u0016J\u0010\u0010\"\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001cH\u0016R\u001e\u0010\u0007\u001a\u00020\b8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR(\u0010\u000e\u001a\u0004\u0018\u00010\u00052\b\u0010\r\u001a\u0004\u0018\u00010\u00058F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0006R\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0016\u001a\u00020\u00158BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001d\u001a\u00020\u001e8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001f\u0010 ¨\u0006#"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/checklistTab/sopItemDetail/history/SopItemHistoryFragment;", "Lcom/cccis/cccone/views/workFile/areas/checklistTab/sopItemDetail/common/SopItemBaseFragment;", "<init>", "()V", "vm", "Lcom/cccis/cccone/views/workFile/areas/checklistTab/sopItemDetail/history/SopItemHistoryModel;", "(Lcom/cccis/cccone/views/workFile/areas/checklistTab/sopItemDetail/history/SopItemHistoryModel;)V", "bitmapProviderFactory", "Lcom/cccis/framework/core/android/imaging/BitmapProviderFactory;", "getBitmapProviderFactory", "()Lcom/cccis/framework/core/android/imaging/BitmapProviderFactory;", "setBitmapProviderFactory", "(Lcom/cccis/framework/core/android/imaging/BitmapProviderFactory;)V", "value", "viewModel", "getViewModel", "()Lcom/cccis/cccone/views/workFile/areas/checklistTab/sopItemDetail/history/SopItemHistoryModel;", "setViewModel", "getLayoutRes", "", "_binding", "Lcom/cccis/cccone/databinding/WorkFileChecklistSopitemHistoryListBinding;", "binding", "getBinding", "()Lcom/cccis/cccone/databinding/WorkFileChecklistSopitemHistoryListBinding;", "initViews", "", "rootView", "Landroid/view/View;", "historyList", "Landroidx/recyclerview/widget/RecyclerView;", "getHistoryList", "()Landroidx/recyclerview/widget/RecyclerView;", "onDestroyView", "bindViews", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class SopItemHistoryFragment extends SopItemBaseFragment {
    public static final int $stable = 8;
    private WorkFileChecklistSopitemHistoryListBinding _binding;

    @Inject
    public BitmapProviderFactory bitmapProviderFactory;

    @Override // com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.common.SopItemBaseFragment
    public void bindViews(View rootView) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
    }

    public final BitmapProviderFactory getBitmapProviderFactory() {
        BitmapProviderFactory bitmapProviderFactory = this.bitmapProviderFactory;
        if (bitmapProviderFactory != null) {
            return bitmapProviderFactory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("bitmapProviderFactory");
        return null;
    }

    public final void setBitmapProviderFactory(BitmapProviderFactory bitmapProviderFactory) {
        Intrinsics.checkNotNullParameter(bitmapProviderFactory, "<set-?>");
        this.bitmapProviderFactory = bitmapProviderFactory;
    }

    public SopItemHistoryFragment() {
    }

    public SopItemHistoryFragment(SopItemHistoryModel vm) {
        Intrinsics.checkNotNullParameter(vm, "vm");
        setBaseModel(vm);
    }

    public final SopItemHistoryModel getViewModel() {
        return (SopItemHistoryModel) getBaseModel();
    }

    public final void setViewModel(SopItemHistoryModel sopItemHistoryModel) {
        setBaseModel(sopItemHistoryModel);
    }

    @Override // com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.common.ISopItemFragment
    public int getLayoutRes() {
        return R.layout.work_file_checklist_sopitem_history_list;
    }

    private final WorkFileChecklistSopitemHistoryListBinding getBinding() {
        WorkFileChecklistSopitemHistoryListBinding workFileChecklistSopitemHistoryListBinding = this._binding;
        Intrinsics.checkNotNull(workFileChecklistSopitemHistoryListBinding);
        return workFileChecklistSopitemHistoryListBinding;
    }

    @Override // com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.common.SopItemBaseFragment
    public void initViews(View rootView) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        this._binding = WorkFileChecklistSopitemHistoryListBinding.bind(rootView);
        FragmentActivity activity = getActivity();
        SopItemHistoryModel viewModel = getViewModel();
        if (activity == null || viewModel == null) {
            return;
        }
        FragmentActivity fragmentActivity = activity;
        getHistoryList().setLayoutManager(new LinearLayoutManager(fragmentActivity, 1, false));
        getHistoryList().setAdapter(new SopItemHistoryAdapter(fragmentActivity, getBitmapProviderFactory(), viewModel.getHistoryItems()));
        Drawable drawable = ContextCompat.getDrawable(fragmentActivity, com.cccis.framework.ui.R.drawable.divider_line_horizontal);
        if (drawable != null) {
            RecyclerView historyList = getHistoryList();
            DividerItemDecoration dividerItemDecoration = new DividerItemDecoration(fragmentActivity, 1);
            dividerItemDecoration.setDrawable(drawable);
            historyList.addItemDecoration(dividerItemDecoration);
        }
    }

    private final RecyclerView getHistoryList() {
        RecyclerView historyList = getBinding().historyList;
        Intrinsics.checkNotNullExpressionValue(historyList, "historyList");
        return historyList;
    }

    @Override // com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.common.SopItemBaseFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        getHistoryList().setAdapter(null);
        getHistoryList().setLayoutManager(null);
        this._binding = null;
        super.onDestroyView();
    }
}
