package com.cccis.cccone.views.workFile.photoCapture.API;

import android.graphics.Bitmap;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: AttachmentProcessor.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J4\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u001c\b\u0002\u0010\u0006\u001a\u0016\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0018\u00010\u0007H¦@¢\u0006\u0002\u0010\n¨\u0006\u000bÀ\u0006\u0003"}, d2 = {"Lcom/cccis/cccone/views/workFile/photoCapture/API/IAttachmentProcessor;", "", "processNewPhotoAsync", "Lcom/cccis/cccone/views/workFile/photoCapture/API/ProcessPhotoResult;", "request", "Lcom/cccis/cccone/views/workFile/photoCapture/API/ProcessPhotoRequest;", "onBitmapsGenerated", "Lkotlin/Function2;", "Landroid/graphics/Bitmap;", "", "(Lcom/cccis/cccone/views/workFile/photoCapture/API/ProcessPhotoRequest;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface IAttachmentProcessor {
    Object processNewPhotoAsync(ProcessPhotoRequest processPhotoRequest, Function2<? super Bitmap, ? super Bitmap, Unit> function2, Continuation<? super ProcessPhotoResult> continuation);

    /* JADX INFO: compiled from: AttachmentProcessor.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ Object processNewPhotoAsync$default(IAttachmentProcessor iAttachmentProcessor, ProcessPhotoRequest processPhotoRequest, Function2 function2, Continuation continuation, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: processNewPhotoAsync");
        }
        if ((i & 2) != 0) {
            function2 = null;
        }
        return iAttachmentProcessor.processNewPhotoAsync(processPhotoRequest, function2, continuation);
    }
}
