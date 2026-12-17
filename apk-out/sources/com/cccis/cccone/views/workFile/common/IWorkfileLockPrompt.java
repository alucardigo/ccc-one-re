package com.cccis.cccone.views.workFile.common;

import com.cccis.cccone.p002domainobjects.LockInformation;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: WorkfileLockPrompt.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H¦@¢\u0006\u0002\u0010\u0006¨\u0006\u0007À\u0006\u0003"}, d2 = {"Lcom/cccis/cccone/views/workFile/common/IWorkfileLockPrompt;", "", "show", "Lcom/cccis/cccone/views/workFile/common/WorkfileLockResult;", "lockInfo", "Lcom/cccis/cccone/domainobjects/LockInformation;", "(Lcom/cccis/cccone/domainobjects/LockInformation;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface IWorkfileLockPrompt {
    Object show(LockInformation lockInformation, Continuation<? super WorkfileLockResult> continuation);
}
