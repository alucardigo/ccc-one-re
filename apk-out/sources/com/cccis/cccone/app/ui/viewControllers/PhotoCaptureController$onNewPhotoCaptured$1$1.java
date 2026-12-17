package com.cccis.cccone.app.ui.viewControllers;

import android.graphics.Bitmap;
import com.cccis.cccone.views.workFile.photoCapture.PhotoCaptureSession;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: PhotoCaptureController.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.cccis.cccone.app.ui.viewControllers.PhotoCaptureController$onNewPhotoCaptured$1$1", f = "PhotoCaptureController.kt", i = {0, 0, 1, 1, 1, 1}, l = {264, 269}, m = "invokeSuspend", n = {"guid", "request", "guid", "request", "fullSize", "thumbnail"}, nl = {266, 278}, s = {"L$0", "L$1", "L$0", "L$1", "L$2", "L$3"}, v = 2)
final class PhotoCaptureController$onNewPhotoCaptured$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ PhotoCaptureSession $captureSession;
    final /* synthetic */ boolean $isCustomCamera;
    final /* synthetic */ long $timeStampSeconds;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    final /* synthetic */ PhotoCaptureController this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    PhotoCaptureController$onNewPhotoCaptured$1$1(PhotoCaptureSession photoCaptureSession, long j, PhotoCaptureController photoCaptureController, boolean z, Continuation<? super PhotoCaptureController$onNewPhotoCaptured$1$1> continuation) {
        super(2, continuation);
        this.$captureSession = photoCaptureSession;
        this.$timeStampSeconds = j;
        this.this$0 = photoCaptureController;
        this.$isCustomCamera = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PhotoCaptureController$onNewPhotoCaptured$1$1(this.$captureSession, this.$timeStampSeconds, this.this$0, this.$isCustomCamera, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((PhotoCaptureController$onNewPhotoCaptured$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x00d8, code lost:
    
        if (kotlinx.coroutines.BuildersKt.withContext(kotlinx.coroutines.Dispatchers.getMain(), new com.cccis.cccone.app.ui.viewControllers.PhotoCaptureController$onNewPhotoCaptured$1$1.AnonymousClass1(r6, r8, r18.this$0, r10, null), r18) == r0) goto L21;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r19) {
        /*
            Method dump skipped, instruction units count: 241
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.cccis.cccone.app.ui.viewControllers.PhotoCaptureController$onNewPhotoCaptured$1$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX INFO: renamed from: com.cccis.cccone.app.ui.viewControllers.PhotoCaptureController$onNewPhotoCaptured$1$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: PhotoCaptureController.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.app.ui.viewControllers.PhotoCaptureController$onNewPhotoCaptured$1$1$1", f = "PhotoCaptureController.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Bitmap $fullSize;
        final /* synthetic */ String $guid;
        final /* synthetic */ Bitmap $thumbnail;
        int label;
        final /* synthetic */ PhotoCaptureController this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(Bitmap bitmap, Bitmap bitmap2, PhotoCaptureController photoCaptureController, String str, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$fullSize = bitmap;
            this.$thumbnail = bitmap2;
            this.this$0 = photoCaptureController;
            this.$guid = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$fullSize, this.$thumbnail, this.this$0, this.$guid, continuation);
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
            if (this.$fullSize == null || this.$thumbnail == null) {
                this.this$0.delegate.onPhotoError(new IllegalStateException("bitmaps missing from attachment-service: fullsize=" + this.$fullSize + " thumbnail=" + this.$thumbnail));
            } else {
                this.this$0.delegate.onPhotoProcessed(this.$guid, this.$fullSize, this.$thumbnail);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.cccis.cccone.app.ui.viewControllers.PhotoCaptureController$onNewPhotoCaptured$1$1$2, reason: invalid class name */
    /* JADX INFO: compiled from: PhotoCaptureController.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.app.ui.viewControllers.PhotoCaptureController$onNewPhotoCaptured$1$1$2", f = "PhotoCaptureController.kt", i = {}, l = {280}, m = "invokeSuspend", n = {}, nl = {281}, s = {}, v = 2)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ PhotoCaptureSession $captureSession;
        final /* synthetic */ String $guid;
        int label;
        final /* synthetic */ PhotoCaptureController this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(PhotoCaptureController photoCaptureController, PhotoCaptureSession photoCaptureSession, String str, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.this$0 = photoCaptureController;
            this.$captureSession = photoCaptureSession;
            this.$guid = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.this$0, this.$captureSession, this.$guid, continuation);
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
                if (this.this$0.saveCameraParameters(this.$captureSession.getSafeOutputImageUriPair().getExternalUri(), this.$guid, this) == coroutine_suspended) {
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
}
