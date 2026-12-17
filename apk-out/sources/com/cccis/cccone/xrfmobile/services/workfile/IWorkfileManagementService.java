package com.cccis.cccone.xrfmobile.services.workfile;

import com.cccis.cccone.server.infrastructure.domainObjects.workfile.WorkfileDetail;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: IWorkfileManagementService.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u0005H¦@¢\u0006\u0002\u0010\u0006¨\u0006\u0007À\u0006\u0003"}, d2 = {"Lcom/cccis/cccone/xrfmobile/services/workfile/IWorkfileManagementService;", "", "getWorkfileSearchDetail", "Lcom/cccis/cccone/server/infrastructure/domainObjects/workfile/WorkfileDetail;", "workfileId", "", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "services"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface IWorkfileManagementService {
    Object getWorkfileSearchDetail(long j, Continuation<? super WorkfileDetail> continuation);
}
