package com.cccis.cccone.services.workfile;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: IMruWorkfilesService.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\bf\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0016\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0002H¦@¢\u0006\u0002\u0010\u0006J\u0016\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH¦@¢\u0006\u0002\u0010\u000bJ\b\u0010\f\u001a\u00020\u0004H&¨\u0006\rÀ\u0006\u0003"}, d2 = {"Lcom/cccis/cccone/services/workfile/IMruWorkfilesService;", "Lcom/cccis/cccone/services/workfile/IMruService;", "Lcom/cccis/cccone/services/workfile/WorkfileMetaData;", "saveAsync", "", "workfileMetaData", "(Lcom/cccis/cccone/services/workfile/WorkfileMetaData;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "removeAsync", "", "workfileId", "", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "fireMruWorkfilesUpdatedEvent", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface IMruWorkfilesService extends IMruService<WorkfileMetaData> {
    void fireMruWorkfilesUpdatedEvent();

    Object removeAsync(long j, Continuation<? super Boolean> continuation);

    Object saveAsync(WorkfileMetaData workfileMetaData, Continuation<? super Unit> continuation);
}
