package com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.upd.damageTypeList;

import com.cccis.cccone.p002domainobjects.DamageType;
import com.cccis.framework.core.common.ui.ViewModel;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DamageTypeModels.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\b\"\u0004\b\t\u0010\nR\u0011\u0010\u000b\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/checklistTab/sopItemDetail/upd/damageTypeList/DamageTypeViewModel;", "Lcom/cccis/framework/core/common/ui/ViewModel;", "Lcom/cccis/cccone/domainobjects/DamageType;", "domainObject", "<init>", "(Lcom/cccis/cccone/domainobjects/DamageType;)V", "isSelected", "", "()Z", "setSelected", "(Z)V", "damageType", "getDamageType", "()Lcom/cccis/cccone/domainobjects/DamageType;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class DamageTypeViewModel extends ViewModel<DamageType> {
    public static final int $stable = 8;
    private boolean isSelected;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DamageTypeViewModel(DamageType domainObject) {
        super(domainObject);
        Intrinsics.checkNotNullParameter(domainObject, "domainObject");
    }

    /* JADX INFO: renamed from: isSelected, reason: from getter */
    public final boolean getIsSelected() {
        return this.isSelected;
    }

    public final void setSelected(boolean z) {
        this.isSelected = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final DamageType getDamageType() {
        T t = this.domainObject;
        if (t != 0) {
            return (DamageType) t;
        }
        throw new IllegalArgumentException("Required value was null.".toString());
    }
}
