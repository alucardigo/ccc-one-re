package com.cccis.cccone.services.workfile;

import com.cccis.cccone.p002domainobjects.OpportunityCreateRequest;
import com.cccis.cccone.p002domainobjects.WorkFile;
import com.cccis.framework.barcodeScanner.VinCaptureMode;
import com.cccis.framework.core.common.objectmodel.Function1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: IWorkfileService.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J.\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0014\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007H¦@¢\u0006\u0002\u0010\tJ\u001e\u0010\n\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH¦@¢\u0006\u0002\u0010\u000fJ\u0018\u0010\u0010\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0011\u001a\u00020\u0003H¦@¢\u0006\u0002\u0010\u0012J\u0016\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0011\u001a\u00020\u0003H¦@¢\u0006\u0002\u0010\u0012J\u0016\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0004\u001a\u00020\u0005H¦@¢\u0006\u0002\u0010\u0017J\u0016\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u0004\u001a\u00020\u0005H¦@¢\u0006\u0002\u0010\u0017J\u0016\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u0004\u001a\u00020\u0005H¦@¢\u0006\u0002\u0010\u0017J\u001e\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u001e\u001a\u00020\u0005H¦@¢\u0006\u0002\u0010\u001f¨\u0006 À\u0006\u0003"}, d2 = {"Lcom/cccis/cccone/services/workfile/IWorkfileService;", "", "downloadWorkfileAsync", "Lcom/cccis/cccone/domainobjects/WorkFile;", "workfileId", "", "mruCacheItemBuilder", "Lcom/cccis/framework/core/common/objectmodel/Function1;", "Lcom/cccis/cccone/services/workfile/WorkfileMetaData;", "(JLcom/cccis/framework/core/common/objectmodel/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "createOpportunityAsync", "request", "Lcom/cccis/cccone/domainobjects/OpportunityCreateRequest;", "vinCaptureMode", "Lcom/cccis/framework/barcodeScanner/VinCaptureMode;", "(Lcom/cccis/cccone/domainobjects/OpportunityCreateRequest;Lcom/cccis/framework/barcodeScanner/VinCaptureMode;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateWorkFileAsync", "workfile", "(Lcom/cccis/cccone/domainobjects/WorkFile;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "saveWorkfileToMruAsync", "", "getEstimateAsync", "Lcom/cccis/cccone/services/workfile/EstimateResult;", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getPartsAsync", "Lcom/cccis/cccone/services/workfile/PartsResult;", "getWorkOrdersAsync", "Lcom/cccis/cccone/services/workfile/WorkOrdersResult;", "getWorkOrderDetailsAsync", "Lcom/cccis/cccone/services/workfile/WorkOrderDetailsResult;", "laborAssignmentId", "(JJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface IWorkfileService {
    Object createOpportunityAsync(OpportunityCreateRequest opportunityCreateRequest, VinCaptureMode vinCaptureMode, Continuation<? super WorkFile> continuation);

    Object downloadWorkfileAsync(long j, Function1<WorkFile, WorkfileMetaData> function1, Continuation<? super WorkFile> continuation);

    Object getEstimateAsync(long j, Continuation<? super EstimateResult> continuation);

    Object getPartsAsync(long j, Continuation<? super PartsResult> continuation);

    Object getWorkOrderDetailsAsync(long j, long j2, Continuation<? super WorkOrderDetailsResult> continuation);

    Object getWorkOrdersAsync(long j, Continuation<? super WorkOrdersResult> continuation);

    Object saveWorkfileToMruAsync(WorkFile workFile, Continuation<? super Unit> continuation);

    Object updateWorkFileAsync(WorkFile workFile, Continuation<? super WorkFile> continuation);
}
