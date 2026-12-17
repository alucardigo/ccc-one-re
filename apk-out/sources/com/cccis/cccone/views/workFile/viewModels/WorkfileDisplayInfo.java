package com.cccis.cccone.views.workFile.viewModels;

import com.cccis.cccone.views.home.workfileSearch.viewModels.WorkFileSearchItemViewModel;
import com.cccis.framework.core.android.tools.StringExtensionsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WorkfileDisplayInfo.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u000e\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0014\u0010\u0010\u001a\u00020\u000bX\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\rR\u0014\u0010\u0012\u001a\u00020\u000bX\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\rR\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\r¨\u0006\u0016"}, d2 = {"Lcom/cccis/cccone/views/workFile/viewModels/WorkfileDisplayInfo;", "", "searchResultViewModel", "Lcom/cccis/cccone/views/home/workfileSearch/viewModels/WorkFileSearchItemViewModel;", "<init>", "(Lcom/cccis/cccone/views/home/workfileSearch/viewModels/WorkFileSearchItemViewModel;)V", "workfileId", "", "getWorkfileId", "()J", "primaryPhotoGuid", "", "getPrimaryPhotoGuid", "()Ljava/lang/String;", "ownerDisplayName", "getOwnerDisplayName", "jobNumber", "getJobNumber", "vehicleDescription", "getVehicleDescription", "serviceWriterDisplayName", "getServiceWriterDisplayName", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class WorkfileDisplayInfo {
    public static final int $stable = 0;
    private final String jobNumber;
    private final String ownerDisplayName;
    private final String primaryPhotoGuid;
    private final String serviceWriterDisplayName;
    private final String vehicleDescription;
    private final long workfileId;

    public WorkfileDisplayInfo(WorkFileSearchItemViewModel searchResultViewModel) {
        Intrinsics.checkNotNullParameter(searchResultViewModel, "searchResultViewModel");
        this.workfileId = searchResultViewModel.searchResult.getId();
        this.primaryPhotoGuid = searchResultViewModel.searchResult.getPrimaryPhotoGuid();
        this.ownerDisplayName = StringExtensionsKt.ellipsize(searchResultViewModel.getOwnerName(), 20);
        String jobNumber = searchResultViewModel.jobNumber;
        Intrinsics.checkNotNullExpressionValue(jobNumber, "jobNumber");
        this.jobNumber = jobNumber;
        String vehicleDetails = searchResultViewModel.vehicleDetails;
        Intrinsics.checkNotNullExpressionValue(vehicleDetails, "vehicleDetails");
        this.vehicleDescription = vehicleDetails;
        this.serviceWriterDisplayName = searchResultViewModel.searchResult.getServiceWriterDisplayName();
    }

    public final long getWorkfileId() {
        return this.workfileId;
    }

    public final String getPrimaryPhotoGuid() {
        return this.primaryPhotoGuid;
    }

    public final String getOwnerDisplayName() {
        return this.ownerDisplayName;
    }

    public final String getJobNumber() {
        return this.jobNumber;
    }

    public final String getVehicleDescription() {
        return this.vehicleDescription;
    }

    public final String getServiceWriterDisplayName() {
        return this.serviceWriterDisplayName;
    }
}
