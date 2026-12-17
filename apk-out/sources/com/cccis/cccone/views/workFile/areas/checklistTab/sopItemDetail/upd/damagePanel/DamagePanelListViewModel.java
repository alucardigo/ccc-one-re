package com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.upd.damagePanel;

import com.cccis.cccone.p002domainobjects.DamagePanel;
import com.cccis.cccone.p002domainobjects.Vehicle;
import com.cccis.framework.core.common.ui.ViewModel;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DamagePanelModels.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0016J\u000e\u0010\u0017\u001a\u00020\u00142\u0006\u0010\u0018\u001a\u00020\bR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0003\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fR(\u0010\u000e\u001a\u0004\u0018\u00010\b2\b\u0010\r\u001a\u0004\u0018\u00010\b@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012¨\u0006\u0019"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/checklistTab/sopItemDetail/upd/damagePanel/DamagePanelListViewModel;", "Lcom/cccis/framework/core/common/ui/ViewModel;", "Lcom/cccis/cccone/domainobjects/Vehicle;", "vehicle", "<init>", "(Lcom/cccis/cccone/domainobjects/Vehicle;)V", "damagePanels", "", "Lcom/cccis/cccone/views/workFile/areas/checklistTab/sopItemDetail/upd/damagePanel/DamagePanelViewModel;", "getDamagePanels", "()Ljava/util/List;", "getVehicle", "()Lcom/cccis/cccone/domainobjects/Vehicle;", "newPanel", "selectedDamagePanel", "getSelectedDamagePanel", "()Lcom/cccis/cccone/views/workFile/areas/checklistTab/sopItemDetail/upd/damagePanel/DamagePanelViewModel;", "setSelectedDamagePanel", "(Lcom/cccis/cccone/views/workFile/areas/checklistTab/sopItemDetail/upd/damagePanel/DamagePanelViewModel;)V", "restoreState", "", "damagePanel", "Lcom/cccis/cccone/domainobjects/DamagePanel;", "onItemSelected", "newItem", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class DamagePanelListViewModel extends ViewModel<Vehicle> {
    public static final int $stable = 8;
    private final List<DamagePanelViewModel> damagePanels;
    private DamagePanelViewModel selectedDamagePanel;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DamagePanelListViewModel(Vehicle vehicle) {
        super(vehicle);
        Intrinsics.checkNotNullParameter(vehicle, "vehicle");
        this.damagePanels = CollectionsKt.listOf((Object[]) new DamagePanelViewModel[]{new DamagePanelViewModel(DamagePanel.Front, true), new DamagePanelViewModel(DamagePanel.Left, false, 2, null), new DamagePanelViewModel(DamagePanel.Back, true), new DamagePanelViewModel(DamagePanel.Right, false, 2, null), new DamagePanelViewModel(DamagePanel.Top, false, 2, null)});
    }

    public final List<DamagePanelViewModel> getDamagePanels() {
        return this.damagePanels;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Vehicle getVehicle() {
        T t = this.domainObject;
        if (t != 0) {
            return (Vehicle) t;
        }
        throw new IllegalArgumentException("Required value was null.".toString());
    }

    public final DamagePanelViewModel getSelectedDamagePanel() {
        return this.selectedDamagePanel;
    }

    public final void setSelectedDamagePanel(DamagePanelViewModel damagePanelViewModel) {
        DamagePanelViewModel damagePanelViewModel2 = this.selectedDamagePanel;
        if (damagePanelViewModel2 != damagePanelViewModel) {
            if (damagePanelViewModel != null) {
                damagePanelViewModel.setSelected(true);
            }
            if (damagePanelViewModel2 != null) {
                damagePanelViewModel2.setSelected(false);
            }
        }
        this.selectedDamagePanel = damagePanelViewModel;
        this.propertyChangeSupport.firePropertyChange("selectedDamagePanel", damagePanelViewModel2, damagePanelViewModel);
    }

    public final void restoreState(DamagePanel damagePanel) {
        Intrinsics.checkNotNullParameter(damagePanel, "damagePanel");
        for (Object obj : this.damagePanels) {
            if (((DamagePanelViewModel) obj).getDamagePanel() == damagePanel) {
                setSelectedDamagePanel((DamagePanelViewModel) obj);
            }
        }
        obj = null;
        setSelectedDamagePanel((DamagePanelViewModel) obj);
    }

    public final void onItemSelected(DamagePanelViewModel newItem) {
        Intrinsics.checkNotNullParameter(newItem, "newItem");
        if (this.selectedDamagePanel != newItem) {
            for (DamagePanelViewModel damagePanelViewModel : this.damagePanels) {
                if (newItem != damagePanelViewModel) {
                    damagePanelViewModel.setSelected(false);
                }
            }
            newItem.setSelected(true);
            setSelectedDamagePanel(newItem);
        }
    }
}
