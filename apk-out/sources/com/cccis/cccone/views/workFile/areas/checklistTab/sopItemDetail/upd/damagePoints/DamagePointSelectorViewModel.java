package com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.upd.damagePoints;

import com.cccis.cccone.constants.EventNames;
import com.cccis.cccone.p002domainobjects.DamagePoint;
import com.cccis.cccone.p002domainobjects.Vehicle;
import com.cccis.cccone.p002domainobjects.WorkFile;
import com.cccis.cccone.p002domainobjects.WorkfileDocument;
import com.cccis.cccone.p002domainobjects.WorkfileDocumentType;
import com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.upd.damagePanel.DamagePanelViewModel;
import com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.upd.damageTypeList.DamageTypeListViewModel;
import com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.upd.damageTypeList.DamageTypeViewModel;
import com.cccis.framework.core.android.tools.StringExtensionsKt;
import com.cccis.framework.core.common.objectmodel.IPersistable;
import com.cccis.framework.core.common.serialization.JsonSerializer;
import com.cccis.framework.core.common.ui.ViewModel;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DamagePointModels.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0003B\u001d\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0004¢\u0006\u0004\b\t\u0010\nJ\u000e\u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020\u0005J\u0014\u0010-\u001a\u00020+2\f\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004J\u000e\u0010/\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0016J\b\u00100\u001a\u000201H\u0016J\b\u00102\u001a\u00020+H\u0016R!\u0010\u000b\u001a\u0012\u0012\u0004\u0012\u00020\u00050\fj\b\u0012\u0004\u0012\u00020\u0005`\r¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0010\u001a\u00020\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001e\u0010\u0016\u001a\u0012\u0012\u0004\u0012\u00020\u00050\fj\b\u0012\u0004\u0012\u00020\u0005`\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\u0017\u001a\u00020\u0018¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u000e\u0010\u001b\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R$\u0010\u001d\u001a\u00020\b2\u0006\u0010\u001c\u001a\u00020\b8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\u000e\u0010\"\u001a\u00020#X\u0082\u000e¢\u0006\u0002\n\u0000R$\u0010%\u001a\u00020#2\u0006\u0010$\u001a\u00020#8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)¨\u00063"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/checklistTab/sopItemDetail/upd/damagePoints/DamagePointSelectorViewModel;", "Lcom/cccis/framework/core/common/ui/ViewModel;", "Lcom/cccis/cccone/domainobjects/WorkFile;", "Lcom/cccis/framework/core/common/objectmodel/IPersistable;", "", "Lcom/cccis/cccone/domainobjects/DamagePoint;", "workfile", "damagePanels", "Lcom/cccis/cccone/views/workFile/areas/checklistTab/sopItemDetail/upd/damagePanel/DamagePanelViewModel;", "<init>", "(Lcom/cccis/cccone/domainobjects/WorkFile;Ljava/util/List;)V", "damagePoints", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "getDamagePoints", "()Ljava/util/ArrayList;", "damageTypeListModel", "Lcom/cccis/cccone/views/workFile/areas/checklistTab/sopItemDetail/upd/damageTypeList/DamageTypeListViewModel;", "getDamageTypeListModel", "()Lcom/cccis/cccone/views/workFile/areas/checklistTab/sopItemDetail/upd/damageTypeList/DamageTypeListViewModel;", "setDamageTypeListModel", "(Lcom/cccis/cccone/views/workFile/areas/checklistTab/sopItemDetail/upd/damageTypeList/DamageTypeListViewModel;)V", "originalDamagePoints", "vehicle", "Lcom/cccis/cccone/domainobjects/Vehicle;", "getVehicle", "()Lcom/cccis/cccone/domainobjects/Vehicle;", "selectedPanel", "newPanel", "selectedDamagePanel", "getSelectedDamagePanel", "()Lcom/cccis/cccone/views/workFile/areas/checklistTab/sopItemDetail/upd/damagePanel/DamagePanelViewModel;", "setSelectedDamagePanel", "(Lcom/cccis/cccone/views/workFile/areas/checklistTab/sopItemDetail/upd/damagePanel/DamagePanelViewModel;)V", "selectedType", "Lcom/cccis/cccone/views/workFile/areas/checklistTab/sopItemDetail/upd/damageTypeList/DamageTypeViewModel;", "newType", "selectedDamageType", "getSelectedDamageType", "()Lcom/cccis/cccone/views/workFile/areas/checklistTab/sopItemDetail/upd/damageTypeList/DamageTypeViewModel;", "setSelectedDamageType", "(Lcom/cccis/cccone/views/workFile/areas/checklistTab/sopItemDetail/upd/damageTypeList/DamageTypeViewModel;)V", "addDamagePoint", "", "damagePoint", "restoreState", "newDamagePoints", EventNames.EVENT_NAME_SAVE_MY_ACCOUNT, "isDirty", "", "resetDirtyState", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class DamagePointSelectorViewModel extends ViewModel<WorkFile> implements IPersistable<List<? extends DamagePoint>> {
    public static final int $stable = 8;
    private final ArrayList<DamagePoint> damagePoints;
    private DamageTypeListViewModel damageTypeListModel;
    private ArrayList<DamagePoint> originalDamagePoints;
    private DamagePanelViewModel selectedPanel;
    private DamageTypeViewModel selectedType;
    private final Vehicle vehicle;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Code duplicated, block: B:7:0x004e  */
    public DamagePointSelectorViewModel(WorkFile workfile, List<DamagePanelViewModel> damagePanels) {
        List<DamagePoint> listEmptyList;
        super(workfile);
        Intrinsics.checkNotNullParameter(workfile, "workfile");
        Intrinsics.checkNotNullParameter(damagePanels, "damagePanels");
        this.damagePoints = new ArrayList<>();
        this.damageTypeListModel = new DamageTypeListViewModel();
        this.originalDamagePoints = new ArrayList<>();
        Vehicle vehicleInfo = workfile.vehicleInfo;
        Intrinsics.checkNotNullExpressionValue(vehicleInfo, "vehicleInfo");
        this.vehicle = vehicleInfo;
        WorkfileDocument documentByType = workfile.getDocumentByType(WorkfileDocumentType.UPDDocument);
        if (documentByType != null) {
            String document = documentByType.document;
            Intrinsics.checkNotNullExpressionValue(document, "document");
            if (document.length() > 0) {
                DamagePointsUtil damagePointsUtil = DamagePointsUtil.INSTANCE;
                String document2 = documentByType.document;
                Intrinsics.checkNotNullExpressionValue(document2, "document");
                listEmptyList = damagePointsUtil.deserializeUPDDocument(document2);
            } else {
                listEmptyList = CollectionsKt.emptyList();
            }
        } else {
            listEmptyList = CollectionsKt.emptyList();
        }
        restoreState(listEmptyList);
        this.selectedPanel = damagePanels.get(0);
        this.selectedType = this.damageTypeListModel.getDamageTypes().get(0);
    }

    public final ArrayList<DamagePoint> getDamagePoints() {
        return this.damagePoints;
    }

    public final DamageTypeListViewModel getDamageTypeListModel() {
        return this.damageTypeListModel;
    }

    public final void setDamageTypeListModel(DamageTypeListViewModel damageTypeListViewModel) {
        Intrinsics.checkNotNullParameter(damageTypeListViewModel, "<set-?>");
        this.damageTypeListModel = damageTypeListViewModel;
    }

    public final Vehicle getVehicle() {
        return this.vehicle;
    }

    /* JADX INFO: renamed from: getSelectedDamagePanel, reason: from getter */
    public final DamagePanelViewModel getSelectedPanel() {
        return this.selectedPanel;
    }

    public final void setSelectedDamagePanel(DamagePanelViewModel newPanel) {
        Intrinsics.checkNotNullParameter(newPanel, "newPanel");
        DamagePanelViewModel selectedPanel = getSelectedPanel();
        if (Intrinsics.areEqual(selectedPanel, newPanel)) {
            return;
        }
        this.selectedPanel = newPanel;
        this.propertyChangeSupport.firePropertyChange("selectedDamagePanel", selectedPanel, this.selectedPanel);
    }

    /* JADX INFO: renamed from: getSelectedDamageType, reason: from getter */
    public final DamageTypeViewModel getSelectedType() {
        return this.selectedType;
    }

    public final void setSelectedDamageType(DamageTypeViewModel newType) {
        Intrinsics.checkNotNullParameter(newType, "newType");
        DamageTypeViewModel damageTypeViewModel = this.selectedType;
        if (Intrinsics.areEqual(damageTypeViewModel, newType)) {
            return;
        }
        this.selectedType = newType;
        this.propertyChangeSupport.firePropertyChange("selectedDamageType", damageTypeViewModel, this.selectedType);
    }

    public final void addDamagePoint(DamagePoint damagePoint) {
        Intrinsics.checkNotNullParameter(damagePoint, "damagePoint");
        this.damagePoints.add(damagePoint);
    }

    public final void restoreState(List<? extends DamagePoint> newDamagePoints) {
        Intrinsics.checkNotNullParameter(newDamagePoints, "newDamagePoints");
        this.damagePoints.clear();
        List<? extends DamagePoint> list = newDamagePoints;
        this.damagePoints.addAll(list);
        this.originalDamagePoints.clear();
        this.originalDamagePoints.addAll(list);
    }

    @Override // com.cccis.framework.core.common.objectmodel.IPersistable
    public List<? extends DamagePoint> save() {
        return this.damagePoints;
    }

    @Override // com.cccis.framework.core.common.objectmodel.IPersistable
    public boolean isDirty() {
        return !StringExtensionsKt.equalsIgnoreCase(new JsonSerializer().serialize(this.originalDamagePoints), new JsonSerializer().serialize(this.damagePoints));
    }

    @Override // com.cccis.framework.core.common.objectmodel.IPersistable
    public void resetDirtyState() {
        this.originalDamagePoints = new ArrayList<>(this.damagePoints);
    }
}
