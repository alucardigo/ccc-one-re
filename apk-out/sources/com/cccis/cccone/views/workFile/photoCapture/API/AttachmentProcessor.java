package com.cccis.cccone.views.workFile.photoCapture.API;

import android.content.Context;
import android.graphics.Bitmap;
import com.cccis.cccone.app.UserSessionScope;
import com.cccis.cccone.constants.SettingKeys;
import com.cccis.cccone.services.attachment.AttachmentService;
import com.cccis.framework.camera.CameraStorageUtil;
import com.cccis.framework.core.android.base.ForApplication;
import com.cccis.framework.core.android.configuration.UserSettingsService;
import com.cccis.framework.core.android.imaging.ExifData;
import com.cccis.framework.core.android.imaging.ImageUtil;
import com.cccis.framework.core.android.net.UriPair;
import com.cccis.framework.core.android.tools.FileUtil;
import com.cccis.framework.core.android.tools.UriUtil;
import com.cccis.framework.core.common.api.Tracer;
import com.cccis.framework.core.common.constants.Ints;
import com.cccis.framework.core.common.exceptions.CCCException;
import com.cccis.framework.core.common.objectmodel.Size;
import com.cccis.framework.core.common.tools.DateTimeUtil;
import external.sdk.pendo.io.mozilla.javascript.Token;
import java.util.Date;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CompletableJob;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt__JobKt;

/* JADX INFO: compiled from: AttachmentProcessor.kt */
/* JADX INFO: loaded from: classes7.dex */
@UserSessionScope
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 \u001f2\u00020\u00012\u00020\u0002:\u0001\u001fB#\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ2\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00192\u001a\u0010\u001a\u001a\u0016\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u001bH\u0096@¢\u0006\u0002\u0010\u001eR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\r\u001a\u00020\u000e8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0011\u001a\u00020\u00128BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0015\u001a\u00020\u00128BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0014¨\u0006 "}, d2 = {"Lcom/cccis/cccone/views/workFile/photoCapture/API/AttachmentProcessor;", "Lcom/cccis/cccone/views/workFile/photoCapture/API/IAttachmentProcessor;", "Lkotlinx/coroutines/CoroutineScope;", "context", "Landroid/content/Context;", "userSettingsService", "Lcom/cccis/framework/core/android/configuration/UserSettingsService;", "attachmentService", "Lcom/cccis/cccone/services/attachment/AttachmentService;", "<init>", "(Landroid/content/Context;Lcom/cccis/framework/core/android/configuration/UserSettingsService;Lcom/cccis/cccone/services/attachment/AttachmentService;)V", "job", "Lkotlinx/coroutines/CompletableJob;", "coroutineContext", "Lkotlin/coroutines/CoroutineContext;", "getCoroutineContext", "()Lkotlin/coroutines/CoroutineContext;", "saveToGallerySettingEnabled", "", "getSaveToGallerySettingEnabled", "()Z", "isTimeStampSettingEnabled", "processNewPhotoAsync", "Lcom/cccis/cccone/views/workFile/photoCapture/API/ProcessPhotoResult;", "request", "Lcom/cccis/cccone/views/workFile/photoCapture/API/ProcessPhotoRequest;", "onBitmapsGenerated", "Lkotlin/Function2;", "Landroid/graphics/Bitmap;", "", "(Lcom/cccis/cccone/views/workFile/photoCapture/API/ProcessPhotoRequest;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class AttachmentProcessor implements IAttachmentProcessor, CoroutineScope {
    private static final String TIME_STAMP_DATE_FORMAT = "MM/dd/yyyy hh:mm a";
    private final AttachmentService attachmentService;
    private final Context context;
    private final CompletableJob job;
    private final UserSettingsService userSettingsService;
    public static final int $stable = 8;

    @Inject
    public AttachmentProcessor(@ForApplication Context context, UserSettingsService userSettingsService, AttachmentService attachmentService) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(userSettingsService, "userSettingsService");
        Intrinsics.checkNotNullParameter(attachmentService, "attachmentService");
        this.context = context;
        this.userSettingsService = userSettingsService;
        this.attachmentService = attachmentService;
        this.job = JobKt__JobKt.Job$default((Job) null, 1, (Object) null);
    }

    @Override // kotlinx.coroutines.CoroutineScope
    public CoroutineContext getCoroutineContext() {
        return this.job.plus(Dispatchers.getDefault());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean getSaveToGallerySettingEnabled() {
        Object setting = this.userSettingsService.getSetting(SettingKeys.User.IsSavePhotoCopyToGalleryEnabled, false);
        Intrinsics.checkNotNullExpressionValue(setting, "getSetting(...)");
        return ((Boolean) setting).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean isTimeStampSettingEnabled() {
        Object setting = this.userSettingsService.getSetting(SettingKeys.User.IsPhotoTimeStampingEnabled, false);
        Intrinsics.checkNotNullExpressionValue(setting, "getSetting(...)");
        return ((Boolean) setting).booleanValue();
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.workFile.photoCapture.API.AttachmentProcessor$processNewPhotoAsync$2, reason: invalid class name */
    /* JADX INFO: compiled from: AttachmentProcessor.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/cccis/cccone/views/workFile/photoCapture/API/ProcessPhotoResult;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.workFile.photoCapture.API.AttachmentProcessor$processNewPhotoAsync$2", f = "AttachmentProcessor.kt", i = {0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2}, l = {161, Token.ARROW, 177}, m = "invokeSuspend", n = {"fullSizeBitmap", "thumbnailBitmap", "fullSizeJpegBytes", "thumbnailJpegBytes", "exifData", "fullSizeBitmap", "thumbnailBitmap", "fullSizeJpegBytes", "thumbnailJpegBytes", "exifData", "fullSizeBitmap", "thumbnailBitmap", "fullSizeJpegBytes", "thumbnailJpegBytes", "exifData"}, nl = {Token.ARROW, 177, 179}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$0", "L$1", "L$2", "L$3", "L$4", "L$0", "L$1", "L$2", "L$3", "L$4"}, v = 2)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super ProcessPhotoResult>, Object> {
        final /* synthetic */ Function2<Bitmap, Bitmap, Unit> $onBitmapsGenerated;
        final /* synthetic */ ProcessPhotoRequest $request;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        final /* synthetic */ AttachmentProcessor this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass2(ProcessPhotoRequest processPhotoRequest, AttachmentProcessor attachmentProcessor, Function2<? super Bitmap, ? super Bitmap, Unit> function2, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$request = processPhotoRequest;
            this.this$0 = attachmentProcessor;
            this.$onBitmapsGenerated = function2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$request, this.this$0, this.$onBitmapsGenerated, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super ProcessPhotoResult> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:52:0x01f7  */
        /* JADX WARN: Code duplicated, block: B:61:0x0236  */
        /* JADX WARN: Code duplicated, block: B:64:0x0202 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            Bitmap bitmapResizeImage;
            byte[] bArrCompressToByteArray;
            Bitmap bitmap;
            byte[] bArr;
            ExifData exifData;
            Bitmap bitmap2;
            Bitmap bitmap3;
            byte[] bArr2;
            Bitmap bitmap4;
            Bitmap bitmap5;
            byte[] bArr3;
            byte[] bArr4;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                if (this.$request.getFullSizeImage() == null && this.$request.getUris() == null) {
                    throw new CCCException("Cannot process image without fullSizeImage or Uris", null, 2, null);
                }
                Bitmap fullSizeImage = this.$request.getFullSizeImage();
                if (fullSizeImage == null) {
                    Context context = this.this$0.context;
                    UriPair uris = this.$request.getUris();
                    Intrinsics.checkNotNull(uris);
                    fullSizeImage = ImageUtil.loadSampledDownImage(context, uris.getExternalUri(), 2048, AttachmentProcessorKt.MAX_2K_PHOTO_HEIGHT);
                    Intrinsics.checkNotNullExpressionValue(fullSizeImage, "loadSampledDownImage(...)");
                }
                if (this.$request.getShouldPostProcess()) {
                    fullSizeImage = ImageUtil.optimizeImageQuality(fullSizeImage);
                    Intrinsics.checkNotNullExpressionValue(fullSizeImage, "optimizeImageQuality(...)");
                }
                if (invokeSuspend$isTimeStampEnabled(this.$request, this.this$0)) {
                    String strConvertToString = DateTimeUtil.convertToString(new Date(), AttachmentProcessor.TIME_STAMP_DATE_FORMAT);
                    Intrinsics.checkNotNull(strConvertToString);
                    ImageUtil.timeStampImage(fullSizeImage, strConvertToString);
                }
                Bitmap thumbnail = this.$request.getThumbnail();
                if (thumbnail == null) {
                    thumbnail = fullSizeImage;
                }
                bitmapResizeImage = ImageUtil.resizeImage(thumbnail, new Size(150, 150));
                Intrinsics.checkNotNullExpressionValue(bitmapResizeImage, "resizeImage(...)");
                Function2<Bitmap, Bitmap, Unit> function2 = this.$onBitmapsGenerated;
                if (function2 != null) {
                    function2.invoke(fullSizeImage, bitmapResizeImage);
                }
                Tracer.traceDebug("processing new photo for guid='" + this.$request.getGuid() + "', uri=" + UriUtil.uriPairLogString(this.$request.getUris()), new Object[0]);
                bArrCompressToByteArray = ImageUtil.compressToByteArray(fullSizeImage, Bitmap.CompressFormat.JPEG, 70, 40, Ints.MAX_PHOTO_ATTACHMENT_SIZE);
                Intrinsics.checkNotNullExpressionValue(bArrCompressToByteArray, "compressToByteArray(...)");
                byte[] bArrCompressToByteArray2 = ImageUtil.compressToByteArray(bitmapResizeImage, Bitmap.CompressFormat.JPEG, 100, 60, 15360);
                Intrinsics.checkNotNullExpressionValue(bArrCompressToByteArray2, "compressToByteArray(...)");
                ExifData exifDataCreateInstance = this.$request.getUris() != null ? ExifData.INSTANCE.createInstance(this.this$0.context, this.$request.getUris().getExternalUri(), fullSizeImage) : null;
                if (!this.$request.getCacheBitmaps()) {
                    bitmap = fullSizeImage;
                    bArr = bArrCompressToByteArray2;
                    exifData = exifDataCreateInstance;
                    this.L$0 = bitmap;
                    this.L$1 = bitmapResizeImage;
                    this.L$2 = bArrCompressToByteArray;
                    this.L$3 = bArr;
                    this.L$4 = exifData;
                    this.label = 3;
                    if (this.this$0.attachmentService.cacheBitmapAsync(bitmapResizeImage, this.$request.getGuid(), true, false, true, this) != coroutine_suspended) {
                        bArr4 = bArrCompressToByteArray;
                        if (invokeSuspend$shouldSavePhotoToGallery(this.$request, this.this$0)) {
                            CameraStorageUtil.INSTANCE.saveBitmapToMediaStore(this.this$0.context, bitmap, exifData);
                        }
                        if (this.$request.getUris() != null) {
                            FileUtil.deleteFile(this.$request.getUris());
                        }
                        return new ProcessPhotoResult(new ProcessPhotoResultItem(bArr4, new Size(bitmap.getWidth(), bitmap.getHeight()), exifData), new ProcessPhotoResultItem(bArr, new Size(bitmapResizeImage.getWidth(), bitmapResizeImage.getHeight()), null, 4, null));
                    }
                } else {
                    this.L$0 = fullSizeImage;
                    this.L$1 = bitmapResizeImage;
                    this.L$2 = bArrCompressToByteArray;
                    this.L$3 = bArrCompressToByteArray2;
                    this.L$4 = exifDataCreateInstance;
                    this.label = 1;
                    ExifData exifData2 = exifDataCreateInstance;
                    if (this.this$0.attachmentService.cacheJpegImageBufferAsync(bArrCompressToByteArray, this.$request.getGuid(), false, true, exifData2, this) != coroutine_suspended) {
                        bitmap2 = fullSizeImage;
                        bitmap3 = bitmapResizeImage;
                        bArr2 = bArrCompressToByteArray2;
                        exifData = exifData2;
                    }
                }
                return coroutine_suspended;
            }
            if (i == 1) {
                exifData = (ExifData) this.L$4;
                byte[] bArr5 = (byte[]) this.L$3;
                byte[] bArr6 = (byte[]) this.L$2;
                Bitmap bitmap6 = (Bitmap) this.L$1;
                Bitmap bitmap7 = (Bitmap) this.L$0;
                ResultKt.throwOnFailure(obj);
                bArr2 = bArr5;
                bitmap3 = bitmap6;
                bArrCompressToByteArray = bArr6;
                bitmap2 = bitmap7;
            } else {
                if (i == 2) {
                    exifData = (ExifData) this.L$4;
                    bArr = (byte[]) this.L$3;
                    bArr3 = (byte[]) this.L$2;
                    bitmap4 = (Bitmap) this.L$1;
                    bitmap5 = (Bitmap) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    bArrCompressToByteArray = bArr3;
                    bitmap = bitmap5;
                    bitmapResizeImage = bitmap4;
                    this.L$0 = bitmap;
                    this.L$1 = bitmapResizeImage;
                    this.L$2 = bArrCompressToByteArray;
                    this.L$3 = bArr;
                    this.L$4 = exifData;
                    this.label = 3;
                    if (this.this$0.attachmentService.cacheBitmapAsync(bitmapResizeImage, this.$request.getGuid(), true, false, true, this) != coroutine_suspended) {
                        bArr4 = bArrCompressToByteArray;
                    }
                    return coroutine_suspended;
                }
                if (i != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ExifData exifData3 = (ExifData) this.L$4;
                byte[] bArr7 = (byte[]) this.L$3;
                bArr4 = (byte[]) this.L$2;
                Bitmap bitmap8 = (Bitmap) this.L$1;
                bitmap = (Bitmap) this.L$0;
                ResultKt.throwOnFailure(obj);
                bitmapResizeImage = bitmap8;
                bArr = bArr7;
                exifData = exifData3;
            }
            if (invokeSuspend$shouldSavePhotoToGallery(this.$request, this.this$0)) {
                try {
                    CameraStorageUtil.INSTANCE.saveBitmapToMediaStore(this.this$0.context, bitmap, exifData);
                } catch (Exception e) {
                    Tracer.traceError(e, "failed to copy the image file to gallery " + UriUtil.uriPairLogString(this.$request.getUris()), new Object[0]);
                }
            }
            if (this.$request.getUris() != null) {
                FileUtil.deleteFile(this.$request.getUris());
            }
            return new ProcessPhotoResult(new ProcessPhotoResultItem(bArr4, new Size(bitmap.getWidth(), bitmap.getHeight()), exifData), new ProcessPhotoResultItem(bArr, new Size(bitmapResizeImage.getWidth(), bitmapResizeImage.getHeight()), null, 4, null));
            this.L$0 = bitmap2;
            this.L$1 = bitmap3;
            this.L$2 = bArrCompressToByteArray;
            this.L$3 = bArr2;
            this.L$4 = exifData;
            this.label = 2;
            if (this.this$0.attachmentService.cacheJpegImageBufferAsync(bArr2, this.$request.getGuid(), true, true, this) != coroutine_suspended) {
                bitmap4 = bitmap3;
                bArr = bArr2;
                bitmap5 = bitmap2;
                bArr3 = bArrCompressToByteArray;
                bArrCompressToByteArray = bArr3;
                bitmap = bitmap5;
                bitmapResizeImage = bitmap4;
                this.L$0 = bitmap;
                this.L$1 = bitmapResizeImage;
                this.L$2 = bArrCompressToByteArray;
                this.L$3 = bArr;
                this.L$4 = exifData;
                this.label = 3;
                if (this.this$0.attachmentService.cacheBitmapAsync(bitmapResizeImage, this.$request.getGuid(), true, false, true, this) != coroutine_suspended) {
                    bArr4 = bArrCompressToByteArray;
                    if (invokeSuspend$shouldSavePhotoToGallery(this.$request, this.this$0)) {
                        CameraStorageUtil.INSTANCE.saveBitmapToMediaStore(this.this$0.context, bitmap, exifData);
                    }
                    if (this.$request.getUris() != null) {
                        FileUtil.deleteFile(this.$request.getUris());
                    }
                    return new ProcessPhotoResult(new ProcessPhotoResultItem(bArr4, new Size(bitmap.getWidth(), bitmap.getHeight()), exifData), new ProcessPhotoResultItem(bArr, new Size(bitmapResizeImage.getWidth(), bitmapResizeImage.getHeight()), null, 4, null));
                }
            }
            return coroutine_suspended;
        }

        private static final boolean invokeSuspend$isTimeStampEnabled(ProcessPhotoRequest processPhotoRequest, AttachmentProcessor attachmentProcessor) {
            return Intrinsics.areEqual((Object) processPhotoRequest.getShouldTimeStampPhoto(), (Object) true) || (processPhotoRequest.getShouldTimeStampPhoto() == null && attachmentProcessor.isTimeStampSettingEnabled());
        }

        private static final boolean invokeSuspend$shouldSavePhotoToGallery(ProcessPhotoRequest processPhotoRequest, AttachmentProcessor attachmentProcessor) {
            return Intrinsics.areEqual((Object) processPhotoRequest.getShouldSaveToGallery(), (Object) true) || (processPhotoRequest.getShouldSaveToGallery() == null && attachmentProcessor.getSaveToGallerySettingEnabled());
        }
    }

    @Override // com.cccis.cccone.views.workFile.photoCapture.API.IAttachmentProcessor
    public Object processNewPhotoAsync(ProcessPhotoRequest processPhotoRequest, Function2<? super Bitmap, ? super Bitmap, Unit> function2, Continuation<? super ProcessPhotoResult> continuation) throws Exception {
        return BuildersKt.withContext(Dispatchers.getDefault(), new AnonymousClass2(processPhotoRequest, this, function2, null), continuation);
    }
}
