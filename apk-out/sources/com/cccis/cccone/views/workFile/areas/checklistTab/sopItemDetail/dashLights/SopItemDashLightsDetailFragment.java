package com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.dashLights;

import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.EditText;
import android.widget.GridView;
import android.widget.ListAdapter;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.core.widget.NestedScrollView;
import com.cccis.cccone.R;
import com.cccis.cccone.databinding.WorkFileChecklistSopitemDetailDashlightsBinding;
import com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.common.SopItemDetailActivity;
import com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.common.SopItemDetailBaseFragment;
import com.cccis.framework.core.android.tools.ColorResCache;
import com.google.android.gms.analytics.ecommerce.Promotion;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SopItemDashLightsDetailFragment.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\t\b\u0016¢\u0006\u0004\b\u0004\u0010\u0005B\u0011\b\u0016\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0007J\b\u0010\b\u001a\u00020\tH\u0016J\u001a\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0017J\b\u0010%\u001a\u00020\u0010H\u0002J\b\u0010&\u001a\u00020\u0010H\u0002J0\u0010'\u001a\u00020\u00102\f\u0010(\u001a\b\u0012\u0002\b\u0003\u0018\u00010)2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00122\u0006\u0010*\u001a\u00020\t2\u0006\u0010+\u001a\u00020,H\u0016J\u0010\u0010-\u001a\u00020\u00102\u0006\u0010.\u001a\u00020/H\u0016J\b\u00100\u001a\u00020\u0010H\u0016R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\f\u001a\u00020\u000b8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000eR\u0014\u0010\u0015\u001a\u00020\u00168BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0019\u001a\u00020\u001a8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001cR\u0014\u0010\u001d\u001a\u00020\u001e8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001f\u0010 R\u0014\u0010!\u001a\u00020\"8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b#\u0010$¨\u00061"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/checklistTab/sopItemDetail/dashLights/SopItemDashLightsDetailFragment;", "Lcom/cccis/cccone/views/workFile/areas/checklistTab/sopItemDetail/common/SopItemDetailBaseFragment;", "Lcom/cccis/cccone/views/workFile/areas/checklistTab/sopItemDetail/dashLights/SopItemDashLightsModel;", "Landroid/widget/AdapterView$OnItemClickListener;", "<init>", "()V", "vm", "(Lcom/cccis/cccone/views/workFile/areas/checklistTab/sopItemDetail/dashLights/SopItemDashLightsModel;)V", "getLayoutRes", "", "_binding", "Lcom/cccis/cccone/databinding/WorkFileChecklistSopitemDetailDashlightsBinding;", "binding", "getBinding", "()Lcom/cccis/cccone/databinding/WorkFileChecklistSopitemDetailDashlightsBinding;", "onViewCreated", "", Promotion.ACTION_VIEW, "Landroid/view/View;", "savedInstanceState", "Landroid/os/Bundle;", "gridView", "Landroid/widget/GridView;", "getGridView", "()Landroid/widget/GridView;", "completeBtn", "Landroid/widget/Button;", "getCompleteBtn", "()Landroid/widget/Button;", "notesErrorMessage", "Landroid/widget/TextView;", "getNotesErrorMessage", "()Landroid/widget/TextView;", "nsvDash", "Landroidx/core/widget/NestedScrollView;", "getNsvDash", "()Landroidx/core/widget/NestedScrollView;", "requireNotes", "emptyNotesOK", "onItemClick", "parent", "Landroid/widget/AdapterView;", "position", "id", "", "onKeyboardVisibilityChanged", "isKeyboardVisible", "", "onDestroyView", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class SopItemDashLightsDetailFragment extends SopItemDetailBaseFragment<SopItemDashLightsModel> implements AdapterView.OnItemClickListener {
    public static final int $stable = 8;
    private WorkFileChecklistSopitemDetailDashlightsBinding _binding;

    public SopItemDashLightsDetailFragment() {
    }

    public SopItemDashLightsDetailFragment(SopItemDashLightsModel vm) {
        Intrinsics.checkNotNullParameter(vm, "vm");
        setBaseModel(vm);
    }

    @Override // com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.common.ISopItemFragment
    public int getLayoutRes() {
        return R.layout.work_file_checklist_sopitem_detail_dashlights;
    }

    private final WorkFileChecklistSopitemDetailDashlightsBinding getBinding() {
        WorkFileChecklistSopitemDetailDashlightsBinding workFileChecklistSopitemDetailDashlightsBinding = this._binding;
        Intrinsics.checkNotNull(workFileChecklistSopitemDetailDashlightsBinding);
        return workFileChecklistSopitemDetailDashlightsBinding;
    }

    @Override // com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.common.SopItemBaseFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        this._binding = WorkFileChecklistSopitemDetailDashlightsBinding.bind(view);
        getGridView().setAdapter((ListAdapter) new DashLightsGridAdapter(getRequireActivity(), getViewModel().getDashLights()));
        getGridView().setOnItemClickListener(this);
        getGridView().setOnTouchListener(new View.OnTouchListener() { // from class: com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.dashLights.SopItemDashLightsDetailFragment$$ExternalSyntheticLambda1
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view2, MotionEvent motionEvent) {
                return SopItemDashLightsDetailFragment.onViewCreated$lambda$0(this.f$0, view2, motionEvent);
            }
        });
        if (getViewModel().isNoteRequired()) {
            requireNotes();
        } else {
            emptyNotesOK();
        }
        String note = getViewModel().getNote();
        if (note != null && getViewModel().getSopItemIsComplete()) {
            getRequireNotesEdit().setText(note);
        }
        getCompleteBtn().setOnClickListener(new View.OnClickListener() { // from class: com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.dashLights.SopItemDashLightsDetailFragment$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                SopItemDashLightsDetailFragment.onViewCreated$lambda$2(this.f$0, view2);
            }
        });
    }

    static final boolean onViewCreated$lambda$0(SopItemDashLightsDetailFragment sopItemDashLightsDetailFragment, View view, MotionEvent motionEvent) {
        if (motionEvent.getActionMasked() != 1) {
            return false;
        }
        sopItemDashLightsDetailFragment.getRequireActivity().getKeyboardManager().hideKeyboard();
        return false;
    }

    static final void onViewCreated$lambda$2(SopItemDashLightsDetailFragment sopItemDashLightsDetailFragment, View view) {
        sopItemDashLightsDetailFragment.getViewModel().setFragment(sopItemDashLightsDetailFragment);
        sopItemDashLightsDetailFragment.getViewModel().onComplete(sopItemDashLightsDetailFragment.getRequireActivity());
    }

    private final GridView getGridView() {
        GridView gridView = getBinding().gridView;
        Intrinsics.checkNotNullExpressionValue(gridView, "gridView");
        return gridView;
    }

    private final Button getCompleteBtn() {
        Button completeBtn = getBinding().completeBtn;
        Intrinsics.checkNotNullExpressionValue(completeBtn, "completeBtn");
        return completeBtn;
    }

    private final TextView getNotesErrorMessage() {
        TextView notesErrorMessage = getBinding().notesErrorMessage;
        Intrinsics.checkNotNullExpressionValue(notesErrorMessage, "notesErrorMessage");
        return notesErrorMessage;
    }

    private final NestedScrollView getNsvDash() {
        NestedScrollView nsvDash = getBinding().nsvDash;
        Intrinsics.checkNotNullExpressionValue(nsvDash, "nsvDash");
        return nsvDash;
    }

    private final void requireNotes() {
        final EditText requireNotesEdit = getRequireNotesEdit();
        final SopItemDetailActivity requireActivity = getRequireActivity();
        requireNotesEdit.setHint(R.string.notesAsterisk);
        requireNotesEdit.setBackground(ContextCompat.getDrawable(requireActivity, com.cccis.framework.ui.R.drawable.bkgd_comment));
        requireNotesEdit.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.dashLights.SopItemDashLightsDetailFragment$$ExternalSyntheticLambda0
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z) {
                SopItemDashLightsDetailFragment.requireNotes$lambda$0(this.f$0, requireNotesEdit, requireActivity, view, z);
            }
        });
    }

    static final void requireNotes$lambda$0(SopItemDashLightsDetailFragment sopItemDashLightsDetailFragment, EditText editText, SopItemDetailActivity sopItemDetailActivity, View view, boolean z) {
        EditText editText2 = (EditText) view;
        if (editText2 != null) {
            sopItemDashLightsDetailFragment.getNotesErrorMessage().setVisibility(4);
            SopItemDetailActivity sopItemDetailActivity2 = sopItemDetailActivity;
            editText.setBackground(ContextCompat.getDrawable(sopItemDetailActivity2, com.cccis.framework.ui.R.drawable.bkgd_comment));
            editText.setHintTextColor(ColorResCache.INSTANCE.getOrResolve(sopItemDetailActivity2, R.color.grey68));
            if (sopItemDashLightsDetailFragment.getNotesErrorMessage().getVisibility() == 0) {
                editText.setHintTextColor(ColorResCache.INSTANCE.getOrResolve(sopItemDetailActivity2, R.color.indicator_red));
            }
            if (editText2.isFocused()) {
                editText.setHintTextColor(ColorResCache.INSTANCE.getOrResolve(sopItemDetailActivity2, R.color.primaryBlue));
            }
        }
    }

    private final void emptyNotesOK() {
        EditText requireNotesEdit = getRequireNotesEdit();
        SopItemDetailActivity requireActivity = getRequireActivity();
        getNotesErrorMessage().setVisibility(4);
        requireNotesEdit.setHint(R.string.notes);
        SopItemDetailActivity sopItemDetailActivity = requireActivity;
        requireNotesEdit.setBackground(ContextCompat.getDrawable(sopItemDetailActivity, com.cccis.framework.ui.R.drawable.bkgd_comment));
        requireNotesEdit.setHintTextColor(ColorResCache.INSTANCE.getColorStateList(sopItemDetailActivity, com.cccis.framework.ui.R.color.comment_hint_color_selector));
        requireNotesEdit.setOnFocusChangeListener(null);
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
        DashLightViewModel dashLightViewModel = getViewModel().getDashLights().get(position);
        dashLightViewModel.changeSelected(!dashLightViewModel.isSelected());
        if (getViewModel().isNoteRequired()) {
            requireNotes();
        } else {
            emptyNotesOK();
        }
    }

    @Override // com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.common.SopItemBaseFragment
    public void onKeyboardVisibilityChanged(boolean isKeyboardVisible) {
        if (isKeyboardVisible) {
            getNsvDash().postDelayed(new Runnable() { // from class: com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.dashLights.SopItemDashLightsDetailFragment$$ExternalSyntheticLambda3
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.getNsvDash().fullScroll(130);
                }
            }, 10L);
        }
    }

    @Override // com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.common.SopItemDetailBaseFragment, com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.common.SopItemBaseFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        this._binding = null;
        super.onDestroyView();
    }
}
