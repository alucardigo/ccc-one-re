package com.cccis.cccone.app.camera.fusionai;

import androidx.compose.runtime.State;
import androidx.lifecycle.LifecycleOwner;
import com.cccis.cccone.rfmobilex.fusionai.viewModels.camera.PhotoClassificationResult;
import com.cccis.cccone.rfmobilex.workfilecommon.camera.WorkfileFusionAICameraModel;
import com.cccis.cccone.rfmobilex.workfilecommon.camera.WorkfileFusionAICameraViewModel;
import com.cccis.framework.ui.android.ApplicationDialog;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: WorkfileFusionAICameraView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00032\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\n"}, d2 = {"<anonymous>", "", "imageBytes", "", "thumbnailBytes", "classificationResult", "Lcom/cccis/cccone/rfmobilex/fusionai/viewModels/camera/PhotoClassificationResult;"}, k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.cccis.cccone.app.camera.fusionai.WorkfileFusionAICameraViewKt$WorkfileFusionAICameraView$6$1", f = "WorkfileFusionAICameraView.kt", i = {0, 0, 0, 0, 1, 1, 1, 1, 1}, l = {120, 127}, m = "invokeSuspend", n = {"imageBytes", "thumbnailBytes", "classificationResult", "autoCloseAfterCapture", "imageBytes", "thumbnailBytes", "classificationResult", "ex", "autoCloseAfterCapture"}, nl = {125, 132}, s = {"L$0", "L$1", "L$2", "I$0", "L$0", "L$1", "L$2", "L$3", "I$0"}, v = 2)
final class WorkfileFusionAICameraViewKt$WorkfileFusionAICameraView$6$1 extends SuspendLambda implements Function4<byte[], byte[], PhotoClassificationResult, Continuation<? super Boolean>, Object> {
    final /* synthetic */ ApplicationDialog $appDialog;
    final /* synthetic */ LifecycleOwner $lifecycleOwner;
    final /* synthetic */ State<WorkfileFusionAICameraModel> $model$delegate;
    final /* synthetic */ Function2<String, Boolean, Unit> $onPhotoCaptured;
    final /* synthetic */ WorkfileFusionAICameraViewModel $viewModel;
    int I$0;
    /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    /* synthetic */ Object L$2;
    Object L$3;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    WorkfileFusionAICameraViewKt$WorkfileFusionAICameraView$6$1(WorkfileFusionAICameraViewModel workfileFusionAICameraViewModel, Function2<? super String, ? super Boolean, Unit> function2, ApplicationDialog applicationDialog, LifecycleOwner lifecycleOwner, State<WorkfileFusionAICameraModel> state, Continuation<? super WorkfileFusionAICameraViewKt$WorkfileFusionAICameraView$6$1> continuation) {
        super(4, continuation);
        this.$viewModel = workfileFusionAICameraViewModel;
        this.$onPhotoCaptured = function2;
        this.$appDialog = applicationDialog;
        this.$lifecycleOwner = lifecycleOwner;
        this.$model$delegate = state;
    }

    @Override // kotlin.jvm.functions.Function4
    public final Object invoke(byte[] bArr, byte[] bArr2, PhotoClassificationResult photoClassificationResult, Continuation<? super Boolean> continuation) {
        WorkfileFusionAICameraViewKt$WorkfileFusionAICameraView$6$1 workfileFusionAICameraViewKt$WorkfileFusionAICameraView$6$1 = new WorkfileFusionAICameraViewKt$WorkfileFusionAICameraView$6$1(this.$viewModel, this.$onPhotoCaptured, this.$appDialog, this.$lifecycleOwner, this.$model$delegate, continuation);
        workfileFusionAICameraViewKt$WorkfileFusionAICameraView$6$1.L$0 = bArr;
        workfileFusionAICameraViewKt$WorkfileFusionAICameraView$6$1.L$1 = bArr2;
        workfileFusionAICameraViewKt$WorkfileFusionAICameraView$6$1.L$2 = photoClassificationResult;
        return workfileFusionAICameraViewKt$WorkfileFusionAICameraView$6$1.invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0084 A[Catch: Exception -> 0x0039, TRY_LEAVE, TryCatch #0 {Exception -> 0x0039, blocks: (B:10:0x0033, B:25:0x007e, B:27:0x0084, B:22:0x005c), top: B:35:0x001a }] */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00bf, code lost:
    
        if (com.cccis.cccone.app.ui.ApplicationDialog_AsyncKt.displayErrorAsync$default(r16.$appDialog, com.cccis.cccone.xrfmobile.app.error.KMPErrorFactory.INSTANCE.createError(r0), "Failed to process captured photo", null, r16, 4, null) == r2) goto L31;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r17) {
        /*
            Method dump skipped, instruction units count: 233
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.cccis.cccone.app.camera.fusionai.WorkfileFusionAICameraViewKt$WorkfileFusionAICameraView$6$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX INFO: renamed from: com.cccis.cccone.app.camera.fusionai.WorkfileFusionAICameraViewKt$WorkfileFusionAICameraView$6$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: WorkfileFusionAICameraView.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.app.camera.fusionai.WorkfileFusionAICameraViewKt$WorkfileFusionAICameraView$6$1$1", f = "WorkfileFusionAICameraView.kt", i = {1}, l = {138, 145}, m = "invokeSuspend", n = {"ex"}, nl = {143, 150}, s = {"L$0"}, v = 2)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ ApplicationDialog $appDialog;
        final /* synthetic */ PhotoClassificationResult $classificationResult;
        final /* synthetic */ byte[] $imageBytes;
        final /* synthetic */ Function2<String, Boolean, Unit> $onPhotoCaptured;
        final /* synthetic */ byte[] $thumbnailBytes;
        final /* synthetic */ WorkfileFusionAICameraViewModel $viewModel;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass1(WorkfileFusionAICameraViewModel workfileFusionAICameraViewModel, PhotoClassificationResult photoClassificationResult, byte[] bArr, byte[] bArr2, Function2<? super String, ? super Boolean, Unit> function2, ApplicationDialog applicationDialog, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$viewModel = workfileFusionAICameraViewModel;
            this.$classificationResult = photoClassificationResult;
            this.$imageBytes = bArr;
            this.$thumbnailBytes = bArr2;
            this.$onPhotoCaptured = function2;
            this.$appDialog = applicationDialog;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$viewModel, this.$classificationResult, this.$imageBytes, this.$thumbnailBytes, this.$onPhotoCaptured, this.$appDialog, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:22:0x006a, code lost:
        
            if (com.cccis.cccone.app.ui.ApplicationDialog_AsyncKt.displayErrorAsync$default(r10.$appDialog, com.cccis.cccone.xrfmobile.app.error.KMPErrorFactory.INSTANCE.createError(r0), "Failed to process captured photo", null, r10, 4, null) == r1) goto L23;
         */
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
                goto L6d
            L16:
                java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
                java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
                r10.<init>(r11)
                throw r10
            L1e:
                kotlin.ResultKt.throwOnFailure(r11)     // Catch: java.lang.Exception -> L22
                goto L3c
            L22:
                r0 = move-exception
                r11 = r0
                goto L4b
            L25:
                kotlin.ResultKt.throwOnFailure(r11)
                com.cccis.cccone.rfmobilex.workfilecommon.camera.WorkfileFusionAICameraViewModel r11 = r10.$viewModel     // Catch: java.lang.Exception -> L22
                com.cccis.cccone.rfmobilex.fusionai.viewModels.camera.PhotoClassificationResult r0 = r10.$classificationResult     // Catch: java.lang.Exception -> L22
                byte[] r4 = r10.$imageBytes     // Catch: java.lang.Exception -> L22
                byte[] r5 = r10.$thumbnailBytes     // Catch: java.lang.Exception -> L22
                r6 = r10
                kotlin.coroutines.Continuation r6 = (kotlin.coroutines.Continuation) r6     // Catch: java.lang.Exception -> L22
                r10.label = r3     // Catch: java.lang.Exception -> L22
                java.lang.Object r11 = r11.onPhotoCaptured(r0, r4, r5, r6)     // Catch: java.lang.Exception -> L22
                if (r11 != r1) goto L3c
                goto L6c
            L3c:
                java.lang.String r11 = (java.lang.String) r11     // Catch: java.lang.Exception -> L22
                kotlin.jvm.functions.Function2<java.lang.String, java.lang.Boolean, kotlin.Unit> r0 = r10.$onPhotoCaptured     // Catch: java.lang.Exception -> L22
                if (r0 == 0) goto L6d
                r3 = 0
                java.lang.Boolean r3 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r3)     // Catch: java.lang.Exception -> L22
                r0.invoke(r11, r3)     // Catch: java.lang.Exception -> L22
                goto L6d
            L4b:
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
                java.lang.String r5 = "Failed to process captured photo"
                r6 = 0
                r8 = 4
                r9 = 0
                java.lang.Object r10 = com.cccis.cccone.app.ui.ApplicationDialog_AsyncKt.displayErrorAsync$default(r3, r4, r5, r6, r7, r8, r9)
                if (r10 != r1) goto L6d
            L6c:
                return r1
            L6d:
                kotlin.Unit r10 = kotlin.Unit.INSTANCE
                return r10
            */
            throw new UnsupportedOperationException("Method not decompiled: com.cccis.cccone.app.camera.fusionai.WorkfileFusionAICameraViewKt$WorkfileFusionAICameraView$6$1.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }
}
