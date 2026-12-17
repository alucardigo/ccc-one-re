package com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.upd.damageTypeList;

import com.cccis.cccone.p002domainobjects.DamageType;
import com.cccis.framework.core.android.objectModel.BaseModel;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DamageTypeModels.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0006R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR$\u0010\r\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u0006@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/checklistTab/sopItemDetail/upd/damageTypeList/DamageTypeListViewModel;", "Lcom/cccis/framework/core/android/objectModel/BaseModel;", "<init>", "()V", "damageTypes", "", "Lcom/cccis/cccone/views/workFile/areas/checklistTab/sopItemDetail/upd/damageTypeList/DamageTypeViewModel;", "getDamageTypes", "()Ljava/util/List;", "onItemSelected", "", "item", "newType", "selectedDamageType", "getSelectedDamageType", "()Lcom/cccis/cccone/views/workFile/areas/checklistTab/sopItemDetail/upd/damageTypeList/DamageTypeViewModel;", "setSelectedDamageType", "(Lcom/cccis/cccone/views/workFile/areas/checklistTab/sopItemDetail/upd/damageTypeList/DamageTypeViewModel;)V", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class DamageTypeListViewModel extends BaseModel {
    public static final int $stable = 8;
    private final List<DamageTypeViewModel> damageTypes;
    private DamageTypeViewModel selectedDamageType;

    public DamageTypeListViewModel() {
        List<DamageTypeViewModel> listListOf = CollectionsKt.listOf((Object[]) new DamageTypeViewModel[]{new DamageTypeViewModel(DamageType.Scratch), new DamageTypeViewModel(DamageType.Chip), new DamageTypeViewModel(DamageType.Dent), new DamageTypeViewModel(DamageType.LooseMoulding), new DamageTypeViewModel(DamageType.Broken), new DamageTypeViewModel(DamageType.Rust), new DamageTypeViewModel(DamageType.MissingPart), new DamageTypeViewModel(DamageType.SunFade)});
        this.damageTypes = listListOf;
        this.selectedDamageType = listListOf.get(0);
    }

    public final List<DamageTypeViewModel> getDamageTypes() {
        return this.damageTypes;
    }

    public final void onItemSelected(DamageTypeViewModel item) {
        Intrinsics.checkNotNullParameter(item, "item");
        if (this.selectedDamageType != item) {
            for (DamageTypeViewModel damageTypeViewModel : this.damageTypes) {
                if (item != damageTypeViewModel) {
                    damageTypeViewModel.setSelected(false);
                }
            }
            item.setSelected(true);
            setSelectedDamageType(item);
        }
    }

    public final DamageTypeViewModel getSelectedDamageType() {
        return this.selectedDamageType;
    }

    public final void setSelectedDamageType(DamageTypeViewModel newType) {
        Intrinsics.checkNotNullParameter(newType, "newType");
        DamageTypeViewModel damageTypeViewModel = this.selectedDamageType;
        if (Intrinsics.areEqual(damageTypeViewModel, newType)) {
            return;
        }
        this.selectedDamageType = newType;
        this.propertyChangeSupport.firePropertyChange("selectedDamageType", damageTypeViewModel, this.selectedDamageType);
    }
}
