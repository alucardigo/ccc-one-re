package com.cccis.cccone.app.camera.fusionai;

import com.cccis.cccone.rfmobilex.workfilecommon.camera.WorkfileFusionAICameraViewModel;
import com.cccis.framework.ui.android.ApplicationDialog;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: WorkfileFusionAICameraView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.cccis.cccone.app.camera.fusionai.WorkfileFusionAICameraViewKt$WorkfileFusionAICameraView$1$1", f = "WorkfileFusionAICameraView.kt", i = {1}, l = {55, 57, 62}, m = "invokeSuspend", n = {"ex"}, nl = {56, 58, 63}, s = {"L$0"}, v = 2)
final class WorkfileFusionAICameraViewKt$WorkfileFusionAICameraView$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ ApplicationDialog $appDialog;
    final /* synthetic */ WorkfileFusionAICameraViewModel $viewModel;
    Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    WorkfileFusionAICameraViewKt$WorkfileFusionAICameraView$1$1(WorkfileFusionAICameraViewModel workfileFusionAICameraViewModel, ApplicationDialog applicationDialog, Continuation<? super WorkfileFusionAICameraViewKt$WorkfileFusionAICameraView$1$1> continuation) {
        super(2, continuation);
        this.$viewModel = workfileFusionAICameraViewModel;
        this.$appDialog = applicationDialog;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new WorkfileFusionAICameraViewKt$WorkfileFusionAICameraView$1$1(this.$viewModel, this.$appDialog, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((WorkfileFusionAICameraViewKt$WorkfileFusionAICameraView$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x0062, code lost:
    
        if (r11 == r1) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0095, code lost:
    
        if (com.cccis.cccone.app.ui.ApplicationDialog_AsyncKt.displayErrorAsync$default(r11.$appDialog, com.cccis.cccone.xrfmobile.app.error.KMPErrorFactory.INSTANCE.createError(r0), "Failed to activate view", null, r11, 4, null) == r1) goto L28;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v9, types: [java.lang.Object] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r12) {
        /*
            r11 = this;
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r11.label
            r2 = 3
            r3 = 2
            r4 = 1
            if (r0 == 0) goto L2e
            if (r0 == r4) goto L27
            if (r0 == r3) goto L1e
            if (r0 != r2) goto L16
            kotlin.ResultKt.throwOnFailure(r12)     // Catch: java.lang.Exception -> L65
            goto L9b
        L16:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r12)
            throw r11
        L1e:
            java.lang.Object r11 = r11.L$0
            java.lang.Throwable r11 = (java.lang.Throwable) r11
            kotlin.ResultKt.throwOnFailure(r12)
            goto L98
        L27:
            kotlin.ResultKt.throwOnFailure(r12)     // Catch: java.lang.Throwable -> L2b
            goto L51
        L2b:
            r0 = move-exception
            r12 = r0
            goto L79
        L2e:
            kotlin.ResultKt.throwOnFailure(r12)
            com.cccis.cccone.rfmobilex.workfilecommon.camera.WorkfileFusionAICameraViewModel r12 = r11.$viewModel
            kotlinx.coroutines.flow.StateFlow r12 = r12.isActivated()
            java.lang.Object r12 = r12.getValue()
            java.lang.Boolean r12 = (java.lang.Boolean) r12
            boolean r12 = r12.booleanValue()
            if (r12 != 0) goto L9b
            com.cccis.cccone.rfmobilex.workfilecommon.camera.WorkfileFusionAICameraViewModel r12 = r11.$viewModel     // Catch: java.lang.Throwable -> L2b
            r0 = r11
            kotlin.coroutines.Continuation r0 = (kotlin.coroutines.Continuation) r0     // Catch: java.lang.Throwable -> L2b
            r11.label = r4     // Catch: java.lang.Throwable -> L2b
            java.lang.Object r12 = r12.activate(r0)     // Catch: java.lang.Throwable -> L2b
            if (r12 != r1) goto L51
            goto L97
        L51:
            com.cccis.cccone.rfmobilex.workfilecommon.camera.WorkfileFusionAICameraViewModel r12 = r11.$viewModel     // Catch: java.lang.Exception -> L65
            com.cccis.cccone.rfmobilex.fusionai.viewModels.camera.FusionAICameraViewModel r12 = r12.getCameraViewModel()     // Catch: java.lang.Exception -> L65
            r0 = r11
            kotlin.coroutines.Continuation r0 = (kotlin.coroutines.Continuation) r0     // Catch: java.lang.Exception -> L65
            r11.label = r2     // Catch: java.lang.Exception -> L65
            r11 = 0
            r2 = 0
            java.lang.Object r11 = com.cccis.cccone.rfmobilex.fusionai.viewModels.camera.FusionAICameraViewModel.ensureAIModelsLoaded$default(r12, r11, r0, r4, r2)     // Catch: java.lang.Exception -> L65
            if (r11 != r1) goto L9b
            goto L97
        L65:
            r0 = move-exception
            r11 = r0
            com.cccis.cccone.xrfmobile.core.tracing.Tracer r12 = com.cccis.cccone.xrfmobile.core.tracing.TracerKt.getTracerX()
            com.cccis.cccone.xrfmobile.app.error.KMPErrorFactory$Companion r0 = com.cccis.cccone.xrfmobile.app.error.KMPErrorFactory.INSTANCE
            java.lang.Throwable r11 = (java.lang.Throwable) r11
            java.lang.Throwable r11 = r0.createError(r11)
            java.lang.String r0 = "Failed to download one or more fusion ai models"
            r12.traceError(r0, r11)
            goto L9b
        L79:
            com.cccis.framework.ui.android.ApplicationDialog r4 = r11.$appDialog
            com.cccis.cccone.xrfmobile.app.error.KMPErrorFactory$Companion r0 = com.cccis.cccone.xrfmobile.app.error.KMPErrorFactory.INSTANCE
            java.lang.Throwable r5 = r0.createError(r12)
            r8 = r11
            kotlin.coroutines.Continuation r8 = (kotlin.coroutines.Continuation) r8
            java.lang.Object r12 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r12)
            r11.L$0 = r12
            r11.label = r3
            java.lang.String r6 = "Failed to activate view"
            r7 = 0
            r9 = 4
            r10 = 0
            java.lang.Object r11 = com.cccis.cccone.app.ui.ApplicationDialog_AsyncKt.displayErrorAsync$default(r4, r5, r6, r7, r8, r9, r10)
            if (r11 != r1) goto L98
        L97:
            return r1
        L98:
            kotlin.Unit r11 = kotlin.Unit.INSTANCE
            return r11
        L9b:
            kotlin.Unit r11 = kotlin.Unit.INSTANCE
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.cccis.cccone.app.camera.fusionai.WorkfileFusionAICameraViewKt$WorkfileFusionAICameraView$1$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
