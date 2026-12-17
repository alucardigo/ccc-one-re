package com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.upd;

import com.cccis.cccone.p002domainobjects.DamagePanel;
import com.cccis.cccone.p002domainobjects.DamagePoint;
import com.cccis.cccone.p002domainobjects.Vehicle;
import com.cccis.cccone.p002domainobjects.WorkFile;
import com.cccis.cccone.p002domainobjects.WorkFileSopItem;
import com.cccis.cccone.p002domainobjects.WorkFileSopItemStatusType;
import com.cccis.cccone.p002domainobjects.WorkFileSopItemUpdateRequest;
import com.cccis.cccone.p002domainobjects.WorkfileDocumentType;
import com.cccis.cccone.p002domainobjects.workfile.IWorkfileRepository;
import com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.common.SopItemDetailBaseModel;
import com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.common.SopItemUpdateResult;
import com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.upd.damagePanel.DamagePanelListViewModel;
import com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.upd.damagePanel.DamagePanelViewModel;
import com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.upd.damagePoints.DamagePointSelectorViewModel;
import com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.upd.damagePoints.DamagePointsUtil;
import com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.upd.damageTypeList.DamageTypeViewModel;
import com.cccis.framework.core.android.tools.StringExtensionsKt;
import java.beans.PropertyChangeEvent;
import java.beans.PropertyChangeListener;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SopItemUPDDetailFragment.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\b\u0010\u0016\u001a\u00020\u0017H\u0016J\u0018\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u0010\u0010\u001c\u001a\u00020\u00172\u0006\u0010\u001d\u001a\u00020\u001eH\u0016J\u0006\u0010\"\u001a\u00020#J\b\u0010$\u001a\u0004\u0018\u00010#J\u001c\u0010%\u001a\u00020\u00172\f\u0010&\u001a\b\u0012\u0004\u0012\u00020(0'2\u0006\u0010)\u001a\u00020*R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0012\u001a\u00020\u0013¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0014\u0010\u001f\u001a\u00020 8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001f\u0010!¨\u0006+"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/checklistTab/sopItemDetail/upd/SopItemUPDDetailModel;", "Lcom/cccis/cccone/views/workFile/areas/checklistTab/sopItemDetail/common/SopItemDetailBaseModel;", "Lcom/cccis/cccone/views/workFile/areas/checklistTab/sopItemDetail/upd/SopItemUPDDetailFragment;", "Ljava/beans/PropertyChangeListener;", "sopItem", "Lcom/cccis/cccone/domainobjects/WorkFileSopItem;", "workfile", "Lcom/cccis/cccone/domainobjects/WorkFile;", "<init>", "(Lcom/cccis/cccone/domainobjects/WorkFileSopItem;Lcom/cccis/cccone/domainobjects/WorkFile;)V", "vehicle", "Lcom/cccis/cccone/domainobjects/Vehicle;", "getVehicle", "()Lcom/cccis/cccone/domainobjects/Vehicle;", "damagePanelModel", "Lcom/cccis/cccone/views/workFile/areas/checklistTab/sopItemDetail/upd/damagePanel/DamagePanelListViewModel;", "getDamagePanelModel", "()Lcom/cccis/cccone/views/workFile/areas/checklistTab/sopItemDetail/upd/damagePanel/DamagePanelListViewModel;", "damagePointSelectorModel", "Lcom/cccis/cccone/views/workFile/areas/checklistTab/sopItemDetail/upd/damagePoints/DamagePointSelectorViewModel;", "getDamagePointSelectorModel", "()Lcom/cccis/cccone/views/workFile/areas/checklistTab/sopItemDetail/upd/damagePoints/DamagePointSelectorViewModel;", "executeSaveItem", "", "onWorkfileSave", "", "result", "Lcom/cccis/cccone/views/workFile/areas/checklistTab/sopItemDetail/common/SopItemUpdateResult;", "propertyChange", "event", "Ljava/beans/PropertyChangeEvent;", "isDirty", "", "()Z", "serializeDamagePoints", "", "serializeDamagePanel", "restoreState", "damagePoints", "", "Lcom/cccis/cccone/domainobjects/DamagePoint;", "selectedDamagePanel", "Lcom/cccis/cccone/domainobjects/DamagePanel;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class SopItemUPDDetailModel extends SopItemDetailBaseModel<SopItemUPDDetailModel, SopItemUPDDetailFragment> implements PropertyChangeListener {
    public static final int $stable = 8;
    private final DamagePanelListViewModel damagePanelModel;
    private final DamagePointSelectorViewModel damagePointSelectorModel;
    private final Vehicle vehicle;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SopItemUPDDetailModel(WorkFileSopItem sopItem, WorkFile workfile) {
        super(sopItem, workfile);
        Intrinsics.checkNotNullParameter(sopItem, "sopItem");
        Intrinsics.checkNotNullParameter(workfile, "workfile");
        Vehicle vehicleInfo = workfile.vehicleInfo;
        Intrinsics.checkNotNullExpressionValue(vehicleInfo, "vehicleInfo");
        this.vehicle = vehicleInfo;
        DamagePanelListViewModel damagePanelListViewModel = new DamagePanelListViewModel(vehicleInfo);
        this.damagePanelModel = damagePanelListViewModel;
        DamagePointSelectorViewModel damagePointSelectorViewModel = new DamagePointSelectorViewModel(workfile, damagePanelListViewModel.getDamagePanels());
        this.damagePointSelectorModel = damagePointSelectorViewModel;
        SopItemUPDDetailModel sopItemUPDDetailModel = this;
        damagePanelListViewModel.addPropertyChangedListener(sopItemUPDDetailModel);
        damagePointSelectorViewModel.addPropertyChangedListener(sopItemUPDDetailModel);
        damagePointSelectorViewModel.getDamageTypeListModel().addPropertyChangedListener(sopItemUPDDetailModel);
    }

    public final Vehicle getVehicle() {
        return this.vehicle;
    }

    public final DamagePanelListViewModel getDamagePanelModel() {
        return this.damagePanelModel;
    }

    public final DamagePointSelectorViewModel getDamagePointSelectorModel() {
        return this.damagePointSelectorModel;
    }

    @Override // com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.common.SopItemDetailBaseModel
    public void executeSaveItem() {
        SopItemUPDDetailModel sopItemUPDDetailModel = this;
        WorkFileSopItemUpdateRequest workFileSopItemUpdateRequestCreateSopItemUpdateRequest = getService().createSopItemUpdateRequest(sopItemUPDDetailModel);
        workFileSopItemUpdateRequestCreateSopItemUpdateRequest.updDocument = serializeDamagePoints();
        workFileSopItemUpdateRequestCreateSopItemUpdateRequest.status = WorkFileSopItemStatusType.Positive;
        workFileSopItemUpdateRequestCreateSopItemUpdateRequest.notes = DamagePointsUtil.INSTANCE.generateNotesForDamagePanels(this.damagePanelModel.getDamagePanels(), this.damagePointSelectorModel.getDamagePoints());
        getService().updateSopItem(sopItemUPDDetailModel, workFileSopItemUpdateRequestCreateSopItemUpdateRequest, this);
    }

    @Override // com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.common.SopItemDetailBaseModel
    public int onWorkfileSave(SopItemUpdateResult result, WorkFile workfile) {
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(workfile, "workfile");
        boolean zUpdateSopItem = workfile.updateSopItem(result.getSopItem());
        if (zUpdateSopItem) {
            workfile.upsertDocument(serializeDamagePoints(), WorkfileDocumentType.UPDDocument);
            IWorkfileRepository.addWorkfile$default(getWorkfileRepository(), workfile, false, 2, null);
        }
        return zUpdateSopItem ? -1 : 0;
    }

    @Override // java.beans.PropertyChangeListener
    public void propertyChange(PropertyChangeEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (StringExtensionsKt.equalsIgnoreCase(event.getPropertyName(), "selectedDamagePanel")) {
            DamagePointSelectorViewModel damagePointSelectorViewModel = this.damagePointSelectorModel;
            Object newValue = event.getNewValue();
            Intrinsics.checkNotNull(newValue, "null cannot be cast to non-null type com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.upd.damagePanel.DamagePanelViewModel");
            damagePointSelectorViewModel.setSelectedDamagePanel((DamagePanelViewModel) newValue);
            return;
        }
        if (StringExtensionsKt.equalsIgnoreCase(event.getPropertyName(), "selectedDamageType")) {
            DamagePointSelectorViewModel damagePointSelectorViewModel2 = this.damagePointSelectorModel;
            Object newValue2 = event.getNewValue();
            Intrinsics.checkNotNull(newValue2, "null cannot be cast to non-null type com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.upd.damageTypeList.DamageTypeViewModel");
            damagePointSelectorViewModel2.setSelectedDamageType((DamageTypeViewModel) newValue2);
        }
    }

    @Override // com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.common.SopItemDetailBaseModel, com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.common.SopItemBaseModel, com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.common.ISopItemModel
    /* JADX INFO: renamed from: isDirty */
    public boolean getIsDirty() {
        return this.damagePointSelectorModel.isDirty();
    }

    public final String serializeDamagePoints() {
        return DamagePointsUtil.INSTANCE.serializeUPDDocument(this.damagePointSelectorModel.getDamagePoints());
    }

    public final String serializeDamagePanel() {
        DamagePanel damagePanel;
        DamagePanelViewModel selectedDamagePanel = this.damagePanelModel.getSelectedDamagePanel();
        if (selectedDamagePanel == null || (damagePanel = selectedDamagePanel.getDamagePanel()) == null) {
            return null;
        }
        return DamagePointsUtil.INSTANCE.serializeDamagePanel(damagePanel);
    }

    public final void restoreState(List<? extends DamagePoint> damagePoints, DamagePanel selectedDamagePanel) {
        Intrinsics.checkNotNullParameter(damagePoints, "damagePoints");
        Intrinsics.checkNotNullParameter(selectedDamagePanel, "selectedDamagePanel");
        this.damagePointSelectorModel.restoreState(damagePoints);
        this.damagePanelModel.restoreState(selectedDamagePanel);
    }
}
