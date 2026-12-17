package com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.upd;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import com.cccis.cccone.R;
import com.cccis.cccone.databinding.WorkFileChecklistSopitemDetailUpdViewBinding;
import com.cccis.cccone.p002domainobjects.DamagePanel;
import com.cccis.cccone.p002domainobjects.DamagePoint;
import com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.common.SopItemDetailActivity;
import com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.common.SopItemDetailBaseFragment;
import com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.upd.damagePanel.DamagePanelImageUtil;
import com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.upd.damagePanel.DamagePanelListView;
import com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.upd.damagePanel.DamagePanelViewModel;
import com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.upd.damagePoints.DamagePointSelectorView;
import com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.upd.damagePoints.DamagePointsUtil;
import com.cccis.framework.core.android.async.UIThreadExecutor;
import com.cccis.framework.core.android.tools.StringExtensionsKt;
import java.beans.PropertyChangeEvent;
import java.beans.PropertyChangeListener;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt__JobKt;

/* JADX INFO: compiled from: SopItemUPDDetailFragment.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u00032\u00020\u0004B\t\b\u0016¢\u0006\u0004\b\u0005\u0010\u0006B\u0011\b\u0016\u0012\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\bJ\b\u0010\r\u001a\u00020\u000eH\u0016J\u0010\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017H\u0016J\u0010\u0010\u0018\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017H\u0016J\u0010\u0010!\u001a\u00020\u00152\u0006\u0010\"\u001a\u00020#H\u0016J\b\u0010$\u001a\u00020\u0015H\u0002J\b\u0010%\u001a\u00020\u0015H\u0002J\b\u0010&\u001a\u00020\u0015H\u0016J\b\u0010'\u001a\u00020\u0015H\u0002J\u0012\u0010(\u001a\u00020\u00152\b\u0010)\u001a\u0004\u0018\u00010*H\u0016J\u0010\u0010+\u001a\u00020\u00152\u0006\u0010,\u001a\u00020*H\u0016J\b\u0010/\u001a\u00020\u0015H\u0016R\u0014\u0010\t\u001a\u00020\nX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u0011\u001a\u0004\u0018\u00010\u00108BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0019\u001a\u0004\u0018\u00010\u001a8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001cR\u0016\u0010\u001d\u001a\u0004\u0018\u00010\u001e8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001f\u0010 R\u000e\u0010-\u001a\u00020.X\u0082\u0004¢\u0006\u0002\n\u0000¨\u00060"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/checklistTab/sopItemDetail/upd/SopItemUPDDetailFragment;", "Lcom/cccis/cccone/views/workFile/areas/checklistTab/sopItemDetail/common/SopItemDetailBaseFragment;", "Lcom/cccis/cccone/views/workFile/areas/checklistTab/sopItemDetail/upd/SopItemUPDDetailModel;", "Ljava/beans/PropertyChangeListener;", "Lkotlinx/coroutines/CoroutineScope;", "<init>", "()V", "vm", "(Lcom/cccis/cccone/views/workFile/areas/checklistTab/sopItemDetail/upd/SopItemUPDDetailModel;)V", "coroutineContext", "Lkotlin/coroutines/CoroutineContext;", "getCoroutineContext", "()Lkotlin/coroutines/CoroutineContext;", "getLayoutRes", "", "_binding", "Lcom/cccis/cccone/databinding/WorkFileChecklistSopitemDetailUpdViewBinding;", "binding", "getBinding", "()Lcom/cccis/cccone/databinding/WorkFileChecklistSopitemDetailUpdViewBinding;", "bindViews", "", "rootView", "Landroid/view/View;", "initViews", "damagePanelListView", "Lcom/cccis/cccone/views/workFile/areas/checklistTab/sopItemDetail/upd/damagePanel/DamagePanelListView;", "getDamagePanelListView", "()Lcom/cccis/cccone/views/workFile/areas/checklistTab/sopItemDetail/upd/damagePanel/DamagePanelListView;", "damagePointSelectorView", "Lcom/cccis/cccone/views/workFile/areas/checklistTab/sopItemDetail/upd/damagePoints/DamagePointSelectorView;", "getDamagePointSelectorView", "()Lcom/cccis/cccone/views/workFile/areas/checklistTab/sopItemDetail/upd/damagePoints/DamagePointSelectorView;", "propertyChange", "evt", "Ljava/beans/PropertyChangeEvent;", "configureSelectedPanel", "loadDamagePoints", "onViewFinishedLayout", "configureCompleteButton", "onActivityCreated", "savedInstanceState", "Landroid/os/Bundle;", "onSaveInstanceState", "outState", "completeButtonClickHandler", "Landroid/view/View$OnClickListener;", "onDestroyView", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class SopItemUPDDetailFragment extends SopItemDetailBaseFragment<SopItemUPDDetailModel> implements PropertyChangeListener, CoroutineScope {
    public static final int $stable = 8;
    private WorkFileChecklistSopitemDetailUpdViewBinding _binding;
    private final View.OnClickListener completeButtonClickHandler;
    private final CoroutineContext coroutineContext;

    public SopItemUPDDetailFragment() {
        this.coroutineContext = JobKt__JobKt.Job$default((Job) null, 1, (Object) null).plus(Dispatchers.getMain());
        this.completeButtonClickHandler = new View.OnClickListener() { // from class: com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.upd.SopItemUPDDetailFragment$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SopItemUPDDetailFragment.completeButtonClickHandler$lambda$0(this.f$0, view);
            }
        };
    }

    public SopItemUPDDetailFragment(SopItemUPDDetailModel vm) {
        Intrinsics.checkNotNullParameter(vm, "vm");
        this.coroutineContext = JobKt__JobKt.Job$default((Job) null, 1, (Object) null).plus(Dispatchers.getMain());
        this.completeButtonClickHandler = new View.OnClickListener() { // from class: com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.upd.SopItemUPDDetailFragment$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SopItemUPDDetailFragment.completeButtonClickHandler$lambda$0(this.f$0, view);
            }
        };
        setBaseModel(vm);
    }

    @Override // com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.common.SopItemBaseFragment, kotlinx.coroutines.CoroutineScope
    public CoroutineContext getCoroutineContext() {
        return this.coroutineContext;
    }

    @Override // com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.common.ISopItemFragment
    public int getLayoutRes() {
        return R.layout.work_file_checklist_sopitem_detail_upd_view;
    }

    /* JADX INFO: renamed from: getBinding, reason: from getter */
    private final WorkFileChecklistSopitemDetailUpdViewBinding get_binding() {
        return this._binding;
    }

    @Override // com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.common.SopItemDetailBaseFragment, com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.common.SopItemBaseFragment
    public void bindViews(View rootView) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        this._binding = WorkFileChecklistSopitemDetailUpdViewBinding.bind(rootView);
    }

    @Override // com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.common.SopItemDetailBaseFragment, com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.common.SopItemBaseFragment
    public void initViews(View rootView) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        SopItemUPDDetailFragment sopItemUPDDetailFragment = this;
        getViewModel().getDamagePanelModel().addPropertyChangedListener(sopItemUPDDetailFragment);
        getViewModel().getDamagePointSelectorModel().addPropertyChangedListener(sopItemUPDDetailFragment);
        DamagePanelListView damagePanelListView = getDamagePanelListView();
        if (damagePanelListView != null) {
            damagePanelListView.initView(getViewModel().getDamagePanelModel());
        }
        DamagePointSelectorView damagePointSelectorView = getDamagePointSelectorView();
        if (damagePointSelectorView != null) {
            damagePointSelectorView.initView(getViewModel().getDamagePointSelectorModel());
        }
        configureSelectedPanel();
        configureCompleteButton();
    }

    private final DamagePanelListView getDamagePanelListView() {
        WorkFileChecklistSopitemDetailUpdViewBinding workFileChecklistSopitemDetailUpdViewBinding = get_binding();
        if (workFileChecklistSopitemDetailUpdViewBinding != null) {
            return workFileChecklistSopitemDetailUpdViewBinding.damagePanelListView;
        }
        return null;
    }

    private final DamagePointSelectorView getDamagePointSelectorView() {
        WorkFileChecklistSopitemDetailUpdViewBinding workFileChecklistSopitemDetailUpdViewBinding = get_binding();
        if (workFileChecklistSopitemDetailUpdViewBinding != null) {
            return workFileChecklistSopitemDetailUpdViewBinding.damagePointSelectorView;
        }
        return null;
    }

    @Override // java.beans.PropertyChangeListener
    public void propertyChange(PropertyChangeEvent evt) {
        Intrinsics.checkNotNullParameter(evt, "evt");
        if (StringExtensionsKt.equalsIgnoreCase(evt.getPropertyName(), "selectedDamagePanel")) {
            configureSelectedPanel();
            loadDamagePoints();
        }
    }

    private final void configureSelectedPanel() {
        DamagePointSelectorView damagePointSelectorView;
        ImageView mainVehicleImage;
        DamagePanelViewModel selectedDamagePanel = getViewModel().getDamagePanelModel().getSelectedDamagePanel();
        if (selectedDamagePanel == null || (damagePointSelectorView = getDamagePointSelectorView()) == null || (mainVehicleImage = damagePointSelectorView.getMainVehicleImage()) == null) {
            return;
        }
        mainVehicleImage.setImageDrawable(DamagePanelImageUtil.INSTANCE.getVehicleImageDrawable(getRequireActivity(), selectedDamagePanel.getDamagePanel(), getViewModel().getVehicle()));
    }

    private final void loadDamagePoints() {
        DamagePointSelectorView damagePointSelectorView = getDamagePointSelectorView();
        if (damagePointSelectorView != null) {
            damagePointSelectorView.clearDamagePoints();
        }
        DamagePointSelectorView damagePointSelectorView2 = getDamagePointSelectorView();
        if (damagePointSelectorView2 != null) {
            damagePointSelectorView2.renderDamagePoints();
        }
    }

    @Override // com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.common.SopItemBaseFragment, com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.common.ISopItemFragment
    public void onViewFinishedLayout() {
        DamagePointSelectorView damagePointSelectorView = getDamagePointSelectorView();
        if (damagePointSelectorView != null) {
            damagePointSelectorView.renderDamagePoints();
        }
        UIThreadExecutor.execute(new Runnable() { // from class: com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.upd.SopItemUPDDetailFragment$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                SopItemUPDDetailFragment.onViewFinishedLayout$lambda$0(this.f$0);
            }
        });
    }

    static final void onViewFinishedLayout$lambda$0(SopItemUPDDetailFragment sopItemUPDDetailFragment) {
        if (sopItemUPDDetailFragment.getViewModel().getDamagePanelModel().getSelectedDamagePanel() == null) {
            sopItemUPDDetailFragment.getViewModel().getDamagePanelModel().setSelectedDamagePanel(sopItemUPDDetailFragment.getViewModel().getDamagePanelModel().getDamagePanels().get(0));
            sopItemUPDDetailFragment.getViewModel().getDamagePointSelectorModel().setSelectedDamageType(sopItemUPDDetailFragment.getViewModel().getDamagePointSelectorModel().getDamageTypeListModel().getDamageTypes().get(0));
        }
    }

    private final void configureCompleteButton() {
        SopItemDetailActivity sopItemActivity = getSopItemActivity();
        if (sopItemActivity != null) {
            sopItemActivity.configureCompleteBtn(this.completeButtonClickHandler);
        }
    }

    @Override // com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.common.SopItemDetailBaseFragment, androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        if (savedInstanceState != null) {
            String string = savedInstanceState.getString(SopItemUPDDetailFragmentKt.SAVED_DAMAGE_POINTS_STATE);
            List<DamagePoint> listDeserializeUPDDocument = string != null ? DamagePointsUtil.INSTANCE.deserializeUPDDocument(string) : null;
            String string2 = savedInstanceState.getString(SopItemUPDDetailFragmentKt.SAVED_SELECTED_PANEL_STATE);
            DamagePanel damagePanelDeserializeDamagePanel = string2 != null ? DamagePointsUtil.INSTANCE.deserializeDamagePanel(string2) : null;
            if (listDeserializeUPDDocument == null || damagePanelDeserializeDamagePanel == null) {
                return;
            }
            getViewModel().restoreState(listDeserializeUPDDocument, damagePanelDeserializeDamagePanel);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        super.onSaveInstanceState(outState);
        outState.putString(SopItemUPDDetailFragmentKt.SAVED_SELECTED_PANEL_STATE, getViewModel().serializeDamagePanel());
        outState.putString(SopItemUPDDetailFragmentKt.SAVED_DAMAGE_POINTS_STATE, getViewModel().serializeDamagePoints());
    }

    static final void completeButtonClickHandler$lambda$0(SopItemUPDDetailFragment sopItemUPDDetailFragment, View view) {
        SopItemDetailActivity sopItemActivity = sopItemUPDDetailFragment.getSopItemActivity();
        if (sopItemActivity != null) {
            sopItemUPDDetailFragment.getViewModel().saveItem(sopItemActivity);
        }
    }

    @Override // com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.common.SopItemDetailBaseFragment, com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.common.SopItemBaseFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        this._binding = null;
        super.onDestroyView();
    }
}
