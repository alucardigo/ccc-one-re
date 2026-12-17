package com.cccis.cccone.views.workFile.common.photoViewer;

import com.cccis.cccone.rfmobilex.workfilecommon.photoViewer.SharedWorkfilePhotoViewerViewModel;
import com.cccis.framework.ui.android.ApplicationDialog;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: WorkfileFusionAIPhotoViewer.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.cccis.cccone.views.workFile.common.photoViewer.WorkfileFusionAIPhotoViewerKt$WorkfileFusionAIPhotoViewer$3$1", f = "WorkfileFusionAIPhotoViewer.kt", i = {1}, l = {131, 136}, m = "invokeSuspend", n = {"ex"}, nl = {132, 139}, s = {"L$0"}, v = 2)
final class WorkfileFusionAIPhotoViewerKt$WorkfileFusionAIPhotoViewer$3$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ ApplicationDialog $appDialog;
    final /* synthetic */ SharedWorkfilePhotoViewerViewModel $viewModel;
    Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    WorkfileFusionAIPhotoViewerKt$WorkfileFusionAIPhotoViewer$3$1(SharedWorkfilePhotoViewerViewModel sharedWorkfilePhotoViewerViewModel, ApplicationDialog applicationDialog, Continuation<? super WorkfileFusionAIPhotoViewerKt$WorkfileFusionAIPhotoViewer$3$1> continuation) {
        super(2, continuation);
        this.$viewModel = sharedWorkfilePhotoViewerViewModel;
        this.$appDialog = applicationDialog;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new WorkfileFusionAIPhotoViewerKt$WorkfileFusionAIPhotoViewer$3$1(this.$viewModel, this.$appDialog, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((WorkfileFusionAIPhotoViewerKt$WorkfileFusionAIPhotoViewer$3$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0045, code lost:
    
        if (r10 == r1) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0067, code lost:
    
        if (com.cccis.cccone.app.ui.ApplicationDialog_AsyncKt.displayErrorAsync$default(r10.$appDialog, com.cccis.cccone.xrfmobile.app.error.KMPErrorFactory.INSTANCE.createError(r0), "Failed to activate view", null, r10, 4, null) == r1) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0069, code lost:
    
        r10 = r10;
        return r1;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v11 */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r11) {
        /*
            r10 = this;
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r10.label
            r2 = 2
            r3 = 1
            if (r0 == 0) goto L25
            if (r0 == r3) goto L1e
            if (r0 != r2) goto L16
            java.lang.Object r10 = r10.L$0
            java.lang.Exception r10 = (java.lang.Exception) r10
            kotlin.ResultKt.throwOnFailure(r11)
            goto L76
        L16:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L1e:
            kotlin.ResultKt.throwOnFailure(r11)     // Catch: java.lang.Exception -> L22 java.util.concurrent.CancellationException -> L6a
            goto L76
        L22:
            r0 = move-exception
            r11 = r0
            goto L48
        L25:
            kotlin.ResultKt.throwOnFailure(r11)
            com.cccis.cccone.rfmobilex.workfilecommon.photoViewer.SharedWorkfilePhotoViewerViewModel r11 = r10.$viewModel
            kotlinx.coroutines.flow.StateFlow r11 = r11.isActivated()
            java.lang.Object r11 = r11.getValue()
            java.lang.Boolean r11 = (java.lang.Boolean) r11
            boolean r11 = r11.booleanValue()
            if (r11 != 0) goto L76
            com.cccis.cccone.rfmobilex.workfilecommon.photoViewer.SharedWorkfilePhotoViewerViewModel r11 = r10.$viewModel     // Catch: java.lang.Exception -> L22 java.util.concurrent.CancellationException -> L6a
            r0 = r10
            kotlin.coroutines.Continuation r0 = (kotlin.coroutines.Continuation) r0     // Catch: java.lang.Exception -> L22 java.util.concurrent.CancellationException -> L6a
            r10.label = r3     // Catch: java.lang.Exception -> L22 java.util.concurrent.CancellationException -> L6a
            java.lang.Object r10 = r11.activate(r0)     // Catch: java.lang.Exception -> L22 java.util.concurrent.CancellationException -> L6a
            if (r10 != r1) goto L76
            goto L69
        L48:
            com.cccis.framework.ui.android.ApplicationDialog r3 = r10.$appDialog
            com.cccis.cccone.xrfmobile.app.error.KMPErrorFactory$Companion r0 = com.cccis.cccone.xrfmobile.app.error.KMPErrorFactory.INSTANCE
            r4 = r11
            java.lang.Throwable r4 = (java.lang.Throwable) r4
            java.lang.Throwable r4 = r0.createError(r4)
            r7 = r10
            kotlin.coroutines.Continuation r7 = (kotlin.coroutines.Continuation) r7
            java.lang.Object r11 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r11)
            r10.L$0 = r11
            r10.label = r2
            java.lang.String r5 = "Failed to activate view"
            r6 = 0
            r8 = 4
            r9 = 0
            java.lang.Object r10 = com.cccis.cccone.app.ui.ApplicationDialog_AsyncKt.displayErrorAsync$default(r3, r4, r5, r6, r7, r8, r9)
            if (r10 != r1) goto L76
        L69:
            return r1
        L6a:
            r0 = move-exception
            r10 = r0
            com.cccis.cccone.xrfmobile.core.tracing.Tracer r11 = com.cccis.cccone.xrfmobile.core.tracing.TracerKt.getTracerX()
            java.lang.String r0 = "WorkfileFusionAIPhotoViewer: activate cancelled"
            r11.traceWarning(r0)
            throw r10
        L76:
            kotlin.Unit r10 = kotlin.Unit.INSTANCE
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.cccis.cccone.views.workFile.common.photoViewer.WorkfileFusionAIPhotoViewerKt$WorkfileFusionAIPhotoViewer$3$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
