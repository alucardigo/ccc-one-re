package com.cccis.cccone.views.workFile;

import com.cccis.cccone.p002domainobjects.WorkFile;
import kotlin.Metadata;

/* JADX INFO: compiled from: WorkfileMenuViewController.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0012\u0010\u0006\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\u0005R\u0012\u0010\b\u001a\u00020\tX¦\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u0012\u0010\f\u001a\u00020\rX¦\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u0012\u0010\u0010\u001a\u00020\u0011X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013R\u0012\u0010\u0014\u001a\u00020\u0015X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017R\u0012\u0010\u0018\u001a\u00020\u0019X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u001aR\u0014\u0010\u001b\u001a\u0004\u0018\u00010\u0011X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001d¨\u0006\u001eÀ\u0006\u0003"}, d2 = {"Lcom/cccis/cccone/views/workFile/IMenuDataProvider;", "", "currentTabAnalyticsLabel", "", "getCurrentTabAnalyticsLabel", "()Ljava/lang/String;", "currentTabTitle", "getCurrentTabTitle", "workFile", "Lcom/cccis/cccone/domainobjects/WorkFile;", "getWorkFile", "()Lcom/cccis/cccone/domainobjects/WorkFile;", "workfileId", "", "getWorkfileId", "()J", "selectedRepairFacilityId", "", "getSelectedRepairFacilityId", "()I", "currentTabId", "Lcom/cccis/cccone/views/workFile/WorkfileTabItemIdentifier;", "getCurrentTabId", "()Lcom/cccis/cccone/views/workFile/WorkfileTabItemIdentifier;", "isUserTechnician", "", "()Z", "serviceWriterWorkerID", "getServiceWriterWorkerID", "()Ljava/lang/Integer;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface IMenuDataProvider {
    String getCurrentTabAnalyticsLabel();

    WorkfileTabItemIdentifier getCurrentTabId();

    String getCurrentTabTitle();

    int getSelectedRepairFacilityId();

    Integer getServiceWriterWorkerID();

    WorkFile getWorkFile();

    long getWorkfileId();

    boolean isUserTechnician();
}
