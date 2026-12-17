package com.cccis.cccone.views.workFile.areas.workOrders.details;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.cccis.framework.core.common.collections.CollectionExtensionsKt;
import io.ktor.http.LinkHeader;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WorkOrderDetailsViewModel.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001BI\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\t\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0015\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\n\n\u0002\u0010\u001b\u001a\u0004\b\u0019\u0010\u001aR\u0015\u0010\r\u001a\u0004\u0018\u00010\u000b¢\u0006\n\n\u0002\u0010\u001b\u001a\u0004\b\u001c\u0010\u001aR\u001a\u0010\u001d\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020 0\u001f0\u001eX\u0082\u0004¢\u0006\u0002\n\u0000R\u001d\u0010!\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020 0\u001f0\"8F¢\u0006\u0006\u001a\u0004\b#\u0010$¨\u0006%"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/workOrders/details/WorkOrderDetailsViewModel;", "Landroidx/lifecycle/ViewModel;", "detailsFinalItemDto", "Ljava/util/ArrayList;", "Lcom/cccis/cccone/views/workFile/areas/workOrders/details/WorkOrderDetailsFinalItemDto;", LinkHeader.Parameters.Title, "", "shouldShowAssignedHours", "", "showLaborAsUnits", "workerType", "", "teamType", "payType", "<init>", "(Ljava/util/ArrayList;Ljava/lang/String;ZZILjava/lang/Integer;Ljava/lang/Integer;)V", "getDetailsFinalItemDto", "()Ljava/util/ArrayList;", "getTitle", "()Ljava/lang/String;", "getShouldShowAssignedHours", "()Z", "getShowLaborAsUnits", "getWorkerType", "()I", "getTeamType", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getPayType", "mutableLines", "Landroidx/lifecycle/MutableLiveData;", "", "Lcom/cccis/cccone/views/workFile/areas/workOrders/details/WorkOrderDetailItem;", "lines", "Landroidx/lifecycle/LiveData;", "getLines", "()Landroidx/lifecycle/LiveData;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class WorkOrderDetailsViewModel extends ViewModel {
    public static final int $stable = 8;
    private final ArrayList<WorkOrderDetailsFinalItemDto> detailsFinalItemDto;
    private final MutableLiveData<List<WorkOrderDetailItem>> mutableLines;
    private final Integer payType;
    private final boolean shouldShowAssignedHours;
    private final boolean showLaborAsUnits;
    private final Integer teamType;
    private final String title;
    private final int workerType;

    public WorkOrderDetailsViewModel(ArrayList<WorkOrderDetailsFinalItemDto> detailsFinalItemDto, String title, boolean z, boolean z2, int i, Integer num, Integer num2) {
        Intrinsics.checkNotNullParameter(detailsFinalItemDto, "detailsFinalItemDto");
        Intrinsics.checkNotNullParameter(title, "title");
        this.detailsFinalItemDto = detailsFinalItemDto;
        this.title = title;
        this.shouldShowAssignedHours = z;
        this.showLaborAsUnits = z2;
        this.workerType = i;
        this.teamType = num;
        this.payType = num2;
        MutableLiveData<List<WorkOrderDetailItem>> mutableLiveData = new MutableLiveData<>();
        this.mutableLines = mutableLiveData;
        List<WorkOrderDetailItem> listMapMutable = CollectionExtensionsKt.mapMutable(WorkOrderDetailsFinalItemDtoKt.toDomainList(detailsFinalItemDto), new Function1() { // from class: com.cccis.cccone.views.workFile.areas.workOrders.details.WorkOrderDetailsViewModel$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return WorkOrderDetailsViewModel._init_$lambda$0((WorkOrderDetailsFinalItem) obj);
            }
        });
        listMapMutable.add(0, new WorkOrderDetailHeaderViewModel(z, z2, i, num, num2));
        mutableLiveData.setValue(listMapMutable);
    }

    public final ArrayList<WorkOrderDetailsFinalItemDto> getDetailsFinalItemDto() {
        return this.detailsFinalItemDto;
    }

    public final String getTitle() {
        return this.title;
    }

    public final boolean getShouldShowAssignedHours() {
        return this.shouldShowAssignedHours;
    }

    public final boolean getShowLaborAsUnits() {
        return this.showLaborAsUnits;
    }

    public final int getWorkerType() {
        return this.workerType;
    }

    public final Integer getTeamType() {
        return this.teamType;
    }

    public final Integer getPayType() {
        return this.payType;
    }

    public final LiveData<List<WorkOrderDetailItem>> getLines() {
        return this.mutableLines;
    }

    static final WorkOrderDetailItem _init_$lambda$0(WorkOrderDetailsFinalItem lineItem) {
        Intrinsics.checkNotNullParameter(lineItem, "lineItem");
        return new WorkOrderDetailItemViewModel(lineItem, null, 2, null);
    }
}
