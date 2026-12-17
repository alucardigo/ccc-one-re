package com.cccis.cccone.views.workFile.areas.workOrders.details;

import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.viewmodel.CreationExtras;
import io.ktor.http.LinkHeader;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;

/* JADX INFO: compiled from: WorkOrderDetailsViewModel.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001BI\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ%\u0010\u0011\u001a\u0002H\u0012\"\b\b\u0000\u0010\u0012*\u00020\u00132\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u0002H\u00120\u0015H\u0016¢\u0006\u0002\u0010\u0016R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\f\u001a\u0004\u0018\u00010\u000bX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0010R\u0012\u0010\r\u001a\u0004\u0018\u00010\u000bX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0010¨\u0006\u0017"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/workOrders/details/WorkOrderDetailsViewModelFactory;", "Landroidx/lifecycle/ViewModelProvider$Factory;", "workOrderDetails", "Ljava/util/ArrayList;", "Lcom/cccis/cccone/views/workFile/areas/workOrders/details/WorkOrderDetailsFinalItemDto;", LinkHeader.Parameters.Title, "", "shouldShowAssignedHours", "", "showLaborAsUnits", "workerType", "", "teamType", "payType", "<init>", "(Ljava/util/ArrayList;Ljava/lang/String;ZZILjava/lang/Integer;Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "create", "T", "Landroidx/lifecycle/ViewModel;", "modelClass", "Ljava/lang/Class;", "(Ljava/lang/Class;)Landroidx/lifecycle/ViewModel;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class WorkOrderDetailsViewModelFactory implements ViewModelProvider.Factory {
    public static final int $stable = 8;
    private final Integer payType;
    private final boolean shouldShowAssignedHours;
    private final boolean showLaborAsUnits;
    private final Integer teamType;
    private final String title;
    private final ArrayList<WorkOrderDetailsFinalItemDto> workOrderDetails;
    private final int workerType;

    public WorkOrderDetailsViewModelFactory(ArrayList<WorkOrderDetailsFinalItemDto> workOrderDetails, String title, boolean z, boolean z2, int i, Integer num, Integer num2) {
        Intrinsics.checkNotNullParameter(workOrderDetails, "workOrderDetails");
        Intrinsics.checkNotNullParameter(title, "title");
        this.workOrderDetails = workOrderDetails;
        this.title = title;
        this.shouldShowAssignedHours = z;
        this.showLaborAsUnits = z2;
        this.workerType = i;
        this.teamType = num;
        this.payType = num2;
    }

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public /* bridge */ <T extends ViewModel> T create(Class<T> cls, CreationExtras creationExtras) {
        return (T) super.create(cls, creationExtras);
    }

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public /* bridge */ <T extends ViewModel> T create(KClass<T> kClass, CreationExtras creationExtras) {
        return (T) super.create(kClass, creationExtras);
    }

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public <T extends ViewModel> T create(Class<T> modelClass) {
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        return new WorkOrderDetailsViewModel(this.workOrderDetails, this.title, this.shouldShowAssignedHours, this.showLaborAsUnits, this.workerType, this.teamType, this.payType);
    }
}
