package com.cccis.cccone.app.imaging;

import android.graphics.Bitmap;
import com.cccis.cccone.services.attachment.AttachmentService;
import com.cccis.framework.core.common.async.AsyncProvider;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* JADX INFO: compiled from: AttachmentBitmapProvider.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u000e\u0010\r\u001a\u00020\u0002H\u0096@¢\u0006\u0002\u0010\u000eJ\b\u0010\u000f\u001a\u00020\u0010H\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0018\u0010\u000b\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/cccis/cccone/app/imaging/AttachmentBitmapProvider;", "Lcom/cccis/framework/core/common/async/AsyncProvider;", "Landroid/graphics/Bitmap;", "attachmentService", "Lcom/cccis/cccone/services/attachment/AttachmentService;", "attachmentId", "", "isThumbnail", "", "<init>", "(Lcom/cccis/cccone/services/attachment/AttachmentService;Ljava/lang/String;Z)V", "deferred", "Lkotlinx/coroutines/Deferred;", "getAsync", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "cancelDownload", "", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class AttachmentBitmapProvider implements AsyncProvider<Bitmap> {
    public static final int $stable = 8;
    private final String attachmentId;
    private final AttachmentService attachmentService;
    private Deferred<Bitmap> deferred;
    private final boolean isThumbnail;

    public AttachmentBitmapProvider(AttachmentService attachmentService, String attachmentId, boolean z) {
        Intrinsics.checkNotNullParameter(attachmentService, "attachmentService");
        Intrinsics.checkNotNullParameter(attachmentId, "attachmentId");
        this.attachmentService = attachmentService;
        this.attachmentId = attachmentId;
        this.isThumbnail = z;
    }

    /* JADX INFO: renamed from: com.cccis.cccone.app.imaging.AttachmentBitmapProvider$getAsync$2, reason: invalid class name */
    /* JADX INFO: compiled from: AttachmentBitmapProvider.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Landroid/graphics/Bitmap;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.app.imaging.AttachmentBitmapProvider$getAsync$2", f = "AttachmentBitmapProvider.kt", i = {}, l = {24, 25, 27}, m = "invokeSuspend", n = {}, nl = {25, 24, -1}, s = {}, v = 2)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Bitmap>, Object> {
        Object L$0;
        int label;

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AttachmentBitmapProvider.this.new AnonymousClass2(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Bitmap> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:15:0x0078, code lost:
        
            if (r8 == r0) goto L24;
         */
        /* JADX WARN: Code restructure failed: missing block: B:19:0x0093, code lost:
        
            if (r8 == r0) goto L24;
         */
        /* JADX WARN: Code restructure failed: missing block: B:23:0x00b0, code lost:
        
            if (r8 == r0) goto L24;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r8) {
            /*
                r7 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r7.label
                r2 = 3
                r3 = 2
                r4 = 1
                if (r1 == 0) goto L2e
                if (r1 == r4) goto L26
                if (r1 == r3) goto L1e
                if (r1 != r2) goto L16
                kotlin.ResultKt.throwOnFailure(r8)
                goto Lb3
            L16:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r8)
                throw r7
            L1e:
                java.lang.Object r1 = r7.L$0
                com.cccis.cccone.app.imaging.AttachmentBitmapProvider r1 = (com.cccis.cccone.app.imaging.AttachmentBitmapProvider) r1
                kotlin.ResultKt.throwOnFailure(r8)
                goto L96
            L26:
                java.lang.Object r1 = r7.L$0
                com.cccis.cccone.app.imaging.AttachmentBitmapProvider r1 = (com.cccis.cccone.app.imaging.AttachmentBitmapProvider) r1
                kotlin.ResultKt.throwOnFailure(r8)
                goto L7b
            L2e:
                kotlin.ResultKt.throwOnFailure(r8)
                com.cccis.cccone.app.imaging.AttachmentBitmapProvider r8 = com.cccis.cccone.app.imaging.AttachmentBitmapProvider.this
                java.lang.String r8 = com.cccis.cccone.app.imaging.AttachmentBitmapProvider.access$getAttachmentId$p(r8)
                com.cccis.cccone.app.imaging.AttachmentBitmapProvider r1 = com.cccis.cccone.app.imaging.AttachmentBitmapProvider.this
                boolean r1 = com.cccis.cccone.app.imaging.AttachmentBitmapProvider.access$isThumbnail$p(r1)
                java.lang.StringBuilder r5 = new java.lang.StringBuilder
                java.lang.String r6 = "AttachmentBitmapProvider::getAsync for attachmentId '"
                r5.<init>(r6)
                r5.append(r8)
                java.lang.String r8 = "', isThumbnail: "
                r5.append(r8)
                r5.append(r1)
                java.lang.String r8 = r5.toString()
                r1 = 0
                java.lang.Object[] r1 = new java.lang.Object[r1]
                com.cccis.framework.core.common.api.Tracer.traceInfo(r8, r1)
                com.cccis.cccone.app.imaging.AttachmentBitmapProvider r1 = com.cccis.cccone.app.imaging.AttachmentBitmapProvider.this
                boolean r8 = com.cccis.cccone.app.imaging.AttachmentBitmapProvider.access$isThumbnail$p(r1)
                com.cccis.cccone.app.imaging.AttachmentBitmapProvider r5 = com.cccis.cccone.app.imaging.AttachmentBitmapProvider.this
                if (r8 == 0) goto L7e
                com.cccis.cccone.services.attachment.AttachmentService r8 = com.cccis.cccone.app.imaging.AttachmentBitmapProvider.access$getAttachmentService$p(r5)
                com.cccis.cccone.app.imaging.AttachmentBitmapProvider r3 = com.cccis.cccone.app.imaging.AttachmentBitmapProvider.this
                java.lang.String r3 = com.cccis.cccone.app.imaging.AttachmentBitmapProvider.access$getAttachmentId$p(r3)
                r5 = r7
                kotlin.coroutines.Continuation r5 = (kotlin.coroutines.Continuation) r5
                r7.L$0 = r1
                r7.label = r4
                java.lang.Object r8 = r8.downloadThumbnailBitmapAsync(r3, r5)
                if (r8 != r0) goto L7b
                goto Lb2
            L7b:
                kotlinx.coroutines.Deferred r8 = (kotlinx.coroutines.Deferred) r8
                goto L98
            L7e:
                com.cccis.cccone.services.attachment.AttachmentService r8 = com.cccis.cccone.app.imaging.AttachmentBitmapProvider.access$getAttachmentService$p(r5)
                com.cccis.cccone.app.imaging.AttachmentBitmapProvider r4 = com.cccis.cccone.app.imaging.AttachmentBitmapProvider.this
                java.lang.String r4 = com.cccis.cccone.app.imaging.AttachmentBitmapProvider.access$getAttachmentId$p(r4)
                r5 = r7
                kotlin.coroutines.Continuation r5 = (kotlin.coroutines.Continuation) r5
                r7.L$0 = r1
                r7.label = r3
                java.lang.Object r8 = r8.downloadBitmapAsync(r4, r5)
                if (r8 != r0) goto L96
                goto Lb2
            L96:
                kotlinx.coroutines.Deferred r8 = (kotlinx.coroutines.Deferred) r8
            L98:
                com.cccis.cccone.app.imaging.AttachmentBitmapProvider.access$setDeferred$p(r1, r8)
                com.cccis.cccone.app.imaging.AttachmentBitmapProvider r8 = com.cccis.cccone.app.imaging.AttachmentBitmapProvider.this
                kotlinx.coroutines.Deferred r8 = com.cccis.cccone.app.imaging.AttachmentBitmapProvider.access$getDeferred$p(r8)
                kotlin.jvm.internal.Intrinsics.checkNotNull(r8)
                r1 = r7
                kotlin.coroutines.Continuation r1 = (kotlin.coroutines.Continuation) r1
                r3 = 0
                r7.L$0 = r3
                r7.label = r2
                java.lang.Object r8 = r8.await(r1)
                if (r8 != r0) goto Lb3
            Lb2:
                return r0
            Lb3:
                kotlin.jvm.internal.Intrinsics.checkNotNull(r8)
                return r8
            */
            throw new UnsupportedOperationException("Method not decompiled: com.cccis.cccone.app.imaging.AttachmentBitmapProvider.AnonymousClass2.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    @Override // com.cccis.framework.core.common.async.AsyncProvider
    public Object getAsync(Continuation<? super Bitmap> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass2(null), continuation);
    }

    @Override // com.cccis.framework.core.common.async.AsyncProvider
    public void cancelDownload() {
        Deferred<Bitmap> deferred = this.deferred;
        if (deferred != null) {
            Job.cancel$default((Job) deferred, (CancellationException) null, 1, (Object) null);
        }
    }
}
