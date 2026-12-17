package com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.paysheet;

import androidx.core.app.NotificationCompat;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: PaysheetTimecardModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.paysheet.PaysheetTimecardModel$Companion", f = "PaysheetTimecardModel.kt", i = {0, 0, 0}, l = {26}, m = "getModel", n = {NotificationCompat.CATEGORY_SERVICE, "sharedAppViewModel", "timecardId"}, nl = {27}, s = {"L$0", "L$1", "J$0"}, v = 2)
final class PaysheetTimecardModel$Companion$getModel$1 extends ContinuationImpl {
    long J$0;
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ PaysheetTimecardModel.Companion this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    PaysheetTimecardModel$Companion$getModel$1(PaysheetTimecardModel.Companion companion, Continuation<? super PaysheetTimecardModel$Companion$getModel$1> continuation) {
        super(continuation);
        this.this$0 = companion;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.getModel(0L, this);
    }
}
