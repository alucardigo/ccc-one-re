package com.cccis.cccone.views.workFile.common.photoViewer;

import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.State;
import com.cccis.cccone.app.ui.views.alerts.loading.LoadingViewController;
import com.cccis.cccone.onecore.domainObjects.attachment.AttachmentHeader;
import com.cccis.cccone.rfmobilex.fusionai.viewModels.camera.PhotoClassificationResult;
import com.cccis.cccone.rfmobilex.workfilecommon.photoViewer.SharedWorkfilePhotoViewerModel;
import com.cccis.cccone.rfmobilex.workfilecommon.photoViewer.SharedWorkfilePhotoViewerViewModel;
import com.cccis.framework.ui.android.ApplicationDialog;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: WorkfileFusionAIPhotoViewer.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\n"}, d2 = {"<anonymous>", "", "imageBytes", "", "<unused var>", "Lcom/cccis/cccone/rfmobilex/fusionai/viewModels/camera/PhotoClassificationResult;"}, k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.cccis.cccone.views.workFile.common.photoViewer.WorkfileFusionAIPhotoViewerKt$WorkfileFusionAIPhotoViewer$7$4$1", f = "WorkfileFusionAIPhotoViewer.kt", i = {0, 0, 1, 1, 2, 2, 3, 3, 3, 3, 4, 4, 4, 5, 5, 5}, l = {331, 335, 337, 344, 352, 357}, m = "invokeSuspend", n = {"imageBytes", "photoModel", "imageBytes", "photoModel", "imageBytes", "photoModel", "imageBytes", "photoModel", "originalAttachment", "updatedAttachment", "imageBytes", "photoModel", "ex", "imageBytes", "photoModel", "ex"}, nl = {335, 337, 341, 348, 355, 362}, s = {"L$0", "L$1", "L$0", "L$1", "L$0", "L$1", "L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$0", "L$1", "L$2"}, v = 2)
final class WorkfileFusionAIPhotoViewerKt$WorkfileFusionAIPhotoViewer$7$4$1 extends SuspendLambda implements Function4<byte[], byte[], PhotoClassificationResult, Continuation<? super Boolean>, Object> {
    final /* synthetic */ ApplicationDialog $appDialog;
    final /* synthetic */ LoadingViewController $loadingView;
    final /* synthetic */ State<SharedWorkfilePhotoViewerModel> $model$delegate;
    final /* synthetic */ Function2<AttachmentHeader, AttachmentHeader, Unit> $onPhotoRetaken;
    final /* synthetic */ MutableState<AttachmentHeader> $pendingRetakeOriginalAttachment$delegate;
    final /* synthetic */ SharedWorkfilePhotoViewerViewModel $viewModel;
    /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    WorkfileFusionAIPhotoViewerKt$WorkfileFusionAIPhotoViewer$7$4$1(SharedWorkfilePhotoViewerViewModel sharedWorkfilePhotoViewerViewModel, LoadingViewController loadingViewController, ApplicationDialog applicationDialog, State<SharedWorkfilePhotoViewerModel> state, MutableState<AttachmentHeader> mutableState, Function2<? super AttachmentHeader, ? super AttachmentHeader, Unit> function2, Continuation<? super WorkfileFusionAIPhotoViewerKt$WorkfileFusionAIPhotoViewer$7$4$1> continuation) {
        super(4, continuation);
        this.$viewModel = sharedWorkfilePhotoViewerViewModel;
        this.$loadingView = loadingViewController;
        this.$appDialog = applicationDialog;
        this.$model$delegate = state;
        this.$pendingRetakeOriginalAttachment$delegate = mutableState;
        this.$onPhotoRetaken = function2;
    }

    @Override // kotlin.jvm.functions.Function4
    public final Object invoke(byte[] bArr, byte[] bArr2, PhotoClassificationResult photoClassificationResult, Continuation<? super Boolean> continuation) {
        WorkfileFusionAIPhotoViewerKt$WorkfileFusionAIPhotoViewer$7$4$1 workfileFusionAIPhotoViewerKt$WorkfileFusionAIPhotoViewer$7$4$1 = new WorkfileFusionAIPhotoViewerKt$WorkfileFusionAIPhotoViewer$7$4$1(this.$viewModel, this.$loadingView, this.$appDialog, this.$model$delegate, this.$pendingRetakeOriginalAttachment$delegate, this.$onPhotoRetaken, continuation);
        workfileFusionAIPhotoViewerKt$WorkfileFusionAIPhotoViewer$7$4$1.L$0 = bArr;
        return workfileFusionAIPhotoViewerKt$WorkfileFusionAIPhotoViewer$7$4$1.invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:36:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:39:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:40:0x00ef A[Catch: Exception -> 0x005a, CancellationException -> 0x005e, PHI: r1
  0x00ef: PHI (r1v17 com.cccis.cccone.rfmobilex.workfilecommon.photoViewer.WorkfilePhotoModel) = 
  (r1v14 com.cccis.cccone.rfmobilex.workfilecommon.photoViewer.WorkfilePhotoModel)
  (r1v19 com.cccis.cccone.rfmobilex.workfilecommon.photoViewer.WorkfilePhotoModel)
 binds: [B:38:0x00eb, B:13:0x0041] A[DONT_GENERATE, DONT_INLINE], TryCatch #3 {CancellationException -> 0x005e, Exception -> 0x005a, blocks: (B:10:0x0037, B:51:0x0150, B:13:0x0041, B:40:0x00ef, B:42:0x0107, B:44:0x010d, B:48:0x0117, B:16:0x004b, B:37:0x00c2, B:19:0x0055, B:30:0x0079), top: B:69:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:42:0x0107 A[Catch: Exception -> 0x005a, CancellationException -> 0x005e, TryCatch #3 {CancellationException -> 0x005e, Exception -> 0x005a, blocks: (B:10:0x0037, B:51:0x0150, B:13:0x0041, B:40:0x00ef, B:42:0x0107, B:44:0x010d, B:48:0x0117, B:16:0x004b, B:37:0x00c2, B:19:0x0055, B:30:0x0079), top: B:69:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:45:0x0112  */
    /* JADX WARN: Code duplicated, block: B:47:0x0115 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:50:0x014e  */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x0197, code lost:
    
        if (kotlinx.coroutines.BuildersKt.withContext(kotlinx.coroutines.Dispatchers.getMain().getImmediate(), new com.cccis.cccone.views.workFile.common.photoViewer.WorkfileFusionAIPhotoViewerKt$WorkfileFusionAIPhotoViewer$7$4$1.AnonymousClass5(r13.$loadingView, r13.$appDialog, r14, null), r13) == r10) goto L62;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x01d9, code lost:
    
        if (kotlinx.coroutines.BuildersKt.withContext(kotlinx.coroutines.Dispatchers.getMain().getImmediate(), new com.cccis.cccone.views.workFile.common.photoViewer.WorkfileFusionAIPhotoViewerKt$WorkfileFusionAIPhotoViewer$7$4$1.AnonymousClass4(r13.$loadingView, null), r13) == r10) goto L62;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r14) {
        /*
            Method dump skipped, instruction units count: 504
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.cccis.cccone.views.workFile.common.photoViewer.WorkfileFusionAIPhotoViewerKt$WorkfileFusionAIPhotoViewer$7$4$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.workFile.common.photoViewer.WorkfileFusionAIPhotoViewerKt$WorkfileFusionAIPhotoViewer$7$4$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: WorkfileFusionAIPhotoViewer.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.workFile.common.photoViewer.WorkfileFusionAIPhotoViewerKt$WorkfileFusionAIPhotoViewer$7$4$1$1", f = "WorkfileFusionAIPhotoViewer.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ LoadingViewController $loadingView;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(LoadingViewController loadingViewController, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$loadingView = loadingViewController;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$loadingView, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            this.$loadingView.show();
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.workFile.common.photoViewer.WorkfileFusionAIPhotoViewerKt$WorkfileFusionAIPhotoViewer$7$4$1$2, reason: invalid class name */
    /* JADX INFO: compiled from: WorkfileFusionAIPhotoViewer.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.workFile.common.photoViewer.WorkfileFusionAIPhotoViewerKt$WorkfileFusionAIPhotoViewer$7$4$1$2", f = "WorkfileFusionAIPhotoViewer.kt", i = {}, l = {338}, m = "invokeSuspend", n = {}, nl = {339}, s = {}, v = 2)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ LoadingViewController $loadingView;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(LoadingViewController loadingViewController, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$loadingView = loadingViewController;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$loadingView, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (this.$loadingView.hideAsync(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.workFile.common.photoViewer.WorkfileFusionAIPhotoViewerKt$WorkfileFusionAIPhotoViewer$7$4$1$3, reason: invalid class name */
    /* JADX INFO: compiled from: WorkfileFusionAIPhotoViewer.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.workFile.common.photoViewer.WorkfileFusionAIPhotoViewerKt$WorkfileFusionAIPhotoViewer$7$4$1$3", f = "WorkfileFusionAIPhotoViewer.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Function2<AttachmentHeader, AttachmentHeader, Unit> $onPhotoRetaken;
        final /* synthetic */ AttachmentHeader $originalAttachment;
        final /* synthetic */ AttachmentHeader $updatedAttachment;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass3(Function2<? super AttachmentHeader, ? super AttachmentHeader, Unit> function2, AttachmentHeader attachmentHeader, AttachmentHeader attachmentHeader2, Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
            this.$onPhotoRetaken = function2;
            this.$originalAttachment = attachmentHeader;
            this.$updatedAttachment = attachmentHeader2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass3(this.$onPhotoRetaken, this.$originalAttachment, this.$updatedAttachment, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass3) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            Function2<AttachmentHeader, AttachmentHeader, Unit> function2 = this.$onPhotoRetaken;
            if (function2 == null) {
                return null;
            }
            function2.invoke(this.$originalAttachment, this.$updatedAttachment);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.workFile.common.photoViewer.WorkfileFusionAIPhotoViewerKt$WorkfileFusionAIPhotoViewer$7$4$1$4, reason: invalid class name */
    /* JADX INFO: compiled from: WorkfileFusionAIPhotoViewer.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.workFile.common.photoViewer.WorkfileFusionAIPhotoViewerKt$WorkfileFusionAIPhotoViewer$7$4$1$4", f = "WorkfileFusionAIPhotoViewer.kt", i = {}, l = {353}, m = "invokeSuspend", n = {}, nl = {354}, s = {}, v = 2)
    static final class AnonymousClass4 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ LoadingViewController $loadingView;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass4(LoadingViewController loadingViewController, Continuation<? super AnonymousClass4> continuation) {
            super(2, continuation);
            this.$loadingView = loadingViewController;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass4(this.$loadingView, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass4) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (this.$loadingView.hideAsync(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.workFile.common.photoViewer.WorkfileFusionAIPhotoViewerKt$WorkfileFusionAIPhotoViewer$7$4$1$5, reason: invalid class name */
    /* JADX INFO: compiled from: WorkfileFusionAIPhotoViewer.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.workFile.common.photoViewer.WorkfileFusionAIPhotoViewerKt$WorkfileFusionAIPhotoViewer$7$4$1$5", f = "WorkfileFusionAIPhotoViewer.kt", i = {}, l = {358, 359}, m = "invokeSuspend", n = {}, nl = {359, 360}, s = {}, v = 2)
    static final class AnonymousClass5 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ ApplicationDialog $appDialog;
        final /* synthetic */ Exception $ex;
        final /* synthetic */ LoadingViewController $loadingView;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass5(LoadingViewController loadingViewController, ApplicationDialog applicationDialog, Exception exc, Continuation<? super AnonymousClass5> continuation) {
            super(2, continuation);
            this.$loadingView = loadingViewController;
            this.$appDialog = applicationDialog;
            this.$ex = exc;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass5(this.$loadingView, this.$appDialog, this.$ex, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass5) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x0049, code lost:
        
            if (com.cccis.cccone.app.ui.ApplicationDialog_AsyncKt.displayErrorAsync$default(r10.$appDialog, com.cccis.cccone.xrfmobile.app.error.KMPErrorFactory.INSTANCE.createError(r10.$ex), "Failed to retake photo", null, r10, 4, null) == r0) goto L15;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r11) {
            /*
                r10 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r10.label
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1e
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                kotlin.ResultKt.throwOnFailure(r11)
                goto L4c
            L12:
                java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
                java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
                r10.<init>(r11)
                throw r10
            L1a:
                kotlin.ResultKt.throwOnFailure(r11)
                goto L2f
            L1e:
                kotlin.ResultKt.throwOnFailure(r11)
                com.cccis.cccone.app.ui.views.alerts.loading.LoadingViewController r11 = r10.$loadingView
                r1 = r10
                kotlin.coroutines.Continuation r1 = (kotlin.coroutines.Continuation) r1
                r10.label = r3
                java.lang.Object r11 = r11.hideAsync(r1)
                if (r11 != r0) goto L2f
                goto L4b
            L2f:
                com.cccis.framework.ui.android.ApplicationDialog r3 = r10.$appDialog
                com.cccis.cccone.xrfmobile.app.error.KMPErrorFactory$Companion r11 = com.cccis.cccone.xrfmobile.app.error.KMPErrorFactory.INSTANCE
                java.lang.Exception r1 = r10.$ex
                java.lang.Throwable r1 = (java.lang.Throwable) r1
                java.lang.Throwable r4 = r11.createError(r1)
                r7 = r10
                kotlin.coroutines.Continuation r7 = (kotlin.coroutines.Continuation) r7
                r10.label = r2
                java.lang.String r5 = "Failed to retake photo"
                r6 = 0
                r8 = 4
                r9 = 0
                java.lang.Object r10 = com.cccis.cccone.app.ui.ApplicationDialog_AsyncKt.displayErrorAsync$default(r3, r4, r5, r6, r7, r8, r9)
                if (r10 != r0) goto L4c
            L4b:
                return r0
            L4c:
                kotlin.Unit r10 = kotlin.Unit.INSTANCE
                return r10
            */
            throw new UnsupportedOperationException("Method not decompiled: com.cccis.cccone.views.workFile.common.photoViewer.WorkfileFusionAIPhotoViewerKt$WorkfileFusionAIPhotoViewer$7$4$1.AnonymousClass5.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }
}
