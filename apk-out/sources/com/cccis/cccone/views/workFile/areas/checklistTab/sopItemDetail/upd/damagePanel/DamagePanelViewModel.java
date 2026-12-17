package com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.upd.damagePanel;

import com.cccis.cccone.p002domainobjects.DamagePanel;
import com.cccis.framework.core.common.ui.ViewModel;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DamagePanelModels.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0003\u001a\u00020\u0002¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR$\u0010\r\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u0005@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000b\"\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/checklistTab/sopItemDetail/upd/damagePanel/DamagePanelViewModel;", "Lcom/cccis/framework/core/common/ui/ViewModel;", "Lcom/cccis/cccone/domainobjects/DamagePanel;", "damagePanel", "shouldApplyContentInset", "", "<init>", "(Lcom/cccis/cccone/domainobjects/DamagePanel;Z)V", "getDamagePanel", "()Lcom/cccis/cccone/domainobjects/DamagePanel;", "getShouldApplyContentInset", "()Z", "newValue", "isSelected", "setSelected", "(Z)V", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class DamagePanelViewModel extends ViewModel<DamagePanel> {
    public static final int $stable = 8;
    private final DamagePanel damagePanel;
    private boolean isSelected;
    private final boolean shouldApplyContentInset;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DamagePanelViewModel(DamagePanel damagePanel, boolean z) {
        super(null);
        Intrinsics.checkNotNullParameter(damagePanel, "damagePanel");
        this.damagePanel = damagePanel;
        this.shouldApplyContentInset = z;
    }

    public /* synthetic */ DamagePanelViewModel(DamagePanel damagePanel, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(damagePanel, (i & 2) != 0 ? false : z);
    }

    public final DamagePanel getDamagePanel() {
        return this.damagePanel;
    }

    public final boolean getShouldApplyContentInset() {
        return this.shouldApplyContentInset;
    }

    /* JADX INFO: renamed from: isSelected, reason: from getter */
    public final boolean getIsSelected() {
        return this.isSelected;
    }

    public final void setSelected(boolean z) {
        boolean z2 = this.isSelected;
        if (z2 != z) {
            this.isSelected = z;
            this.propertyChangeSupport.firePropertyChange("isSelected", z2, z);
        }
    }
}
