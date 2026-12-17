package com.cccis.cccone.services.workfile;

import com.cccis.cccone.p002domainobjects.Estimate;
import com.cccis.framework.core.android.objectModel.IDisposable;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: EstimateController.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\n\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&J\b\u0010\u0006\u001a\u00020\u0007H&J\u000e\u0010\b\u001a\u00020\tH¦@¢\u0006\u0002\u0010\n¨\u0006\u000bÀ\u0006\u0003"}, d2 = {"Lcom/cccis/cccone/services/workfile/IEstimateController;", "Lcom/cccis/framework/core/android/objectModel/IDisposable;", "resetState", "", "currentEstimate", "Lcom/cccis/cccone/domainobjects/Estimate;", "currentEstimateState", "Lcom/cccis/cccone/services/workfile/EstimateState;", "getEstimate", "Lcom/cccis/cccone/services/workfile/EstimateResult;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface IEstimateController extends IDisposable {
    Estimate currentEstimate();

    EstimateState currentEstimateState();

    Object getEstimate(Continuation<? super EstimateResult> continuation);

    boolean resetState();
}
