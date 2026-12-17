package com.cccis.cccone.app.photoCapture;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import androidx.core.view.PointerIconCompat;
import com.cccis.cccone.app.camera.CameraOverlayType;
import com.cccis.cccone.app.camera.IPhotoCaptureContext;
import com.cccis.cccone.app.ui.viewControllers.ActivityViewController;
import com.cccis.cccone.app.ui.viewControllers.PhotoCaptureController;
import com.cccis.cccone.app.ui.viewControllers.PhotoCaptureDelegate;
import com.cccis.framework.core.android.objectModel.IDisposable;
import io.ktor.http.ContentType;
import io.ktor.http.LinkHeader;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;

/* JADX INFO: compiled from: PhotoPicker.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u000e\u0010\u0005\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0006\u0010\u0018\u001a\u00020\u0019J\u001e\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\b\b\u0002\u0010\u001b\u001a\u00020\u001cH\u0086@¢\u0006\u0002\u0010\u001dJ*\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00130\u00122\u0006\u0010\u001f\u001a\u00020\u00102\u0006\u0010 \u001a\u00020!H\u0086@¢\u0006\u0002\u0010\"J\u0006\u0010#\u001a\u00020\u0019J\u0010\u0010$\u001a\u00020\u00192\u0006\u0010%\u001a\u00020\u0010H\u0016J\b\u0010&\u001a\u00020\u0019H\u0016J \u0010'\u001a\u00020\u00192\u0006\u0010%\u001a\u00020\u00102\u0006\u0010(\u001a\u00020\u00132\u0006\u0010)\u001a\u00020\u0013H\u0016J\u0016\u0010*\u001a\u00020\u00192\f\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fH\u0016J\u0010\u0010,\u001a\u00020\u00192\u0006\u0010-\u001a\u00020.H\u0016J\u0017\u0010/\u001a\u0002002\b\u00101\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0002\u00102J\b\u0010\u000b\u001a\u00020\nH\u0016J\b\u00103\u001a\u00020\u0019H\u0016R\u0016\u0010\u0005\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\r\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u000f\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\"\u0010\u0011\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00130\u0012\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\u0014\u001a\u00020\u0015¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017¨\u00064"}, d2 = {"Lcom/cccis/cccone/app/photoCapture/PhotoPicker;", "Lcom/cccis/cccone/app/ui/viewControllers/PhotoCaptureDelegate;", "Lcom/cccis/framework/core/android/objectModel/IDisposable;", "context", "Landroid/content/Context;", "parentVC", "Lcom/cccis/cccone/app/ui/viewControllers/ActivityViewController;", "<init>", "(Landroid/content/Context;Lcom/cccis/cccone/app/ui/viewControllers/ActivityViewController;)V", "maxPhotosReached", "", "isDisposed", "isMultiShotCamera", "multiShotContinuation", "Lkotlinx/coroutines/CancellableContinuation;", "", "", "continuation", "Lkotlin/Pair;", "Landroid/graphics/Bitmap;", "photoCaptureController", "Lcom/cccis/cccone/app/ui/viewControllers/PhotoCaptureController;", "getPhotoCaptureController", "()Lcom/cccis/cccone/app/ui/viewControllers/PhotoCaptureController;", "initialize", "", "captureImagesFromCamera", "maxPhotos", "", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "captureImageFromCamera", LinkHeader.Parameters.Title, "overlayType", "Lcom/cccis/cccone/app/camera/CameraOverlayType;", "(Ljava/lang/String;Lcom/cccis/cccone/app/camera/CameraOverlayType;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "reset", "onPhotoProcessing", "guid", "onPhotoCaptureDismissed", "onPhotoProcessed", ContentType.Image.TYPE, "thumbnail", "onPhotosCaptured", "imageUris", "onPhotoError", "throwable", "", "createDefaultPhotoCaptureContext", "Lcom/cccis/cccone/app/camera/IPhotoCaptureContext;", "isRetake", "(Ljava/lang/Boolean;)Lcom/cccis/cccone/app/camera/IPhotoCaptureContext;", "dispose", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class PhotoPicker implements PhotoCaptureDelegate, IDisposable {
    public static final int $stable = 8;
    private CancellableContinuation<? super Pair<String, Bitmap>> continuation;
    private boolean isDisposed;
    private boolean isMultiShotCamera;
    private boolean maxPhotosReached;
    private CancellableContinuation<? super List<String>> multiShotContinuation;
    private final ActivityViewController<?, ?> parentVC;
    private final PhotoCaptureController photoCaptureController;

    @Override // com.cccis.cccone.app.ui.viewControllers.PhotoCaptureDelegate
    public void onPhotoProcessing(String guid) {
        Intrinsics.checkNotNullParameter(guid, "guid");
    }

    public PhotoPicker(Context context, ActivityViewController<?, ?> parentVC) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(parentVC, "parentVC");
        this.parentVC = parentVC;
        this.isMultiShotCamera = true;
        this.photoCaptureController = new PhotoCaptureController((Activity) context, parentVC, this);
    }

    public final PhotoCaptureController getPhotoCaptureController() {
        return this.photoCaptureController;
    }

    public final void initialize() {
        this.parentVC.addViewController(this.photoCaptureController);
        this.photoCaptureController.setMultiShotCamera(this.isMultiShotCamera);
        this.photoCaptureController.setShouldTimeStampPhoto(false);
        this.photoCaptureController.execute();
    }

    public static /* synthetic */ Object captureImagesFromCamera$default(PhotoPicker photoPicker, int i, Continuation continuation, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = 300;
        }
        return photoPicker.captureImagesFromCamera(i, continuation);
    }

    public final void reset() {
        this.continuation = null;
        this.multiShotContinuation = null;
        this.isMultiShotCamera = true;
        this.photoCaptureController.setMultiShotCamera(true);
        this.maxPhotosReached = false;
    }

    @Override // com.cccis.cccone.app.ui.viewControllers.PhotoCaptureDelegate
    public void onPhotoCaptureDismissed() {
        CancellableContinuation<? super Pair<String, Bitmap>> cancellableContinuation = this.continuation;
        if (cancellableContinuation != null) {
            CancellableContinuation.cancel$default(cancellableContinuation, null, 1, null);
        }
    }

    @Override // com.cccis.cccone.app.ui.viewControllers.PhotoCaptureDelegate
    public void onPhotoProcessed(String guid, Bitmap image, Bitmap thumbnail) {
        Intrinsics.checkNotNullParameter(guid, "guid");
        Intrinsics.checkNotNullParameter(image, "image");
        Intrinsics.checkNotNullParameter(thumbnail, "thumbnail");
        CancellableContinuation<? super Pair<String, Bitmap>> cancellableContinuation = this.continuation;
        if (cancellableContinuation != null) {
            Result.Companion companion = Result.INSTANCE;
            cancellableContinuation.resumeWith(Result.m12054constructorimpl(new Pair(guid, image)));
        }
    }

    @Override // com.cccis.cccone.app.ui.viewControllers.PhotoCaptureDelegate
    public void onPhotosCaptured(List<String> imageUris) {
        Intrinsics.checkNotNullParameter(imageUris, "imageUris");
        CancellableContinuation<? super List<String>> cancellableContinuation = this.multiShotContinuation;
        if (cancellableContinuation != null) {
            Result.Companion companion = Result.INSTANCE;
            cancellableContinuation.resumeWith(Result.m12054constructorimpl(imageUris));
        }
    }

    @Override // com.cccis.cccone.app.ui.viewControllers.PhotoCaptureDelegate
    public void onPhotoError(Throwable throwable) {
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        if (this.isMultiShotCamera) {
            CancellableContinuation<? super List<String>> cancellableContinuation = this.multiShotContinuation;
            if (cancellableContinuation != null) {
                Result.Companion companion = Result.INSTANCE;
                cancellableContinuation.resumeWith(Result.m12054constructorimpl(ResultKt.createFailure(throwable)));
                return;
            }
            return;
        }
        CancellableContinuation<? super Pair<String, Bitmap>> cancellableContinuation2 = this.continuation;
        if (cancellableContinuation2 != null) {
            Result.Companion companion2 = Result.INSTANCE;
            cancellableContinuation2.resumeWith(Result.m12054constructorimpl(ResultKt.createFailure(throwable)));
        }
    }

    @Override // com.cccis.cccone.app.ui.viewControllers.PhotoCaptureDelegate
    public IPhotoCaptureContext createDefaultPhotoCaptureContext(Boolean isRetake) {
        return new MultiPhotoCaptureContext(isRetake != null ? isRetake.booleanValue() : false, false, 0, 0, 0, 0, false, null, null, false, PointerIconCompat.TYPE_GRAB, null);
    }

    @Override // com.cccis.framework.core.android.objectModel.IDisposable
    /* JADX INFO: renamed from: isDisposed, reason: from getter */
    public boolean getIsDisposed() {
        return this.isDisposed;
    }

    @Override // com.cccis.framework.core.android.objectModel.IDisposable
    public void dispose() {
        if (this.isDisposed) {
            return;
        }
        CancellableContinuation<? super Pair<String, Bitmap>> cancellableContinuation = this.continuation;
        if (cancellableContinuation != null) {
            CancellableContinuation.cancel$default(cancellableContinuation, null, 1, null);
        }
        this.continuation = null;
        CancellableContinuation<? super List<String>> cancellableContinuation2 = this.multiShotContinuation;
        if (cancellableContinuation2 != null) {
            CancellableContinuation.cancel$default(cancellableContinuation2, null, 1, null);
        }
        this.multiShotContinuation = null;
        this.photoCaptureController.dispose();
        this.isDisposed = true;
    }

    public final Object captureImagesFromCamera(int i, Continuation<? super List<String>> continuation) {
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        getPhotoCaptureController().setMultiShotCamera(true);
        this.isMultiShotCamera = true;
        this.multiShotContinuation = cancellableContinuationImpl;
        getPhotoCaptureController().showImagePickerForCamera(new MultiPhotoCaptureContext(false, false, 8, 8, 8, 8, false, CameraOverlayType.Paper, null, false, 768, null), i);
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result;
    }

    public final Object captureImageFromCamera(String str, CameraOverlayType cameraOverlayType, Continuation<? super Pair<String, Bitmap>> continuation) {
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        getPhotoCaptureController().setMultiShotCamera(false);
        this.isMultiShotCamera = false;
        this.continuation = cancellableContinuationImpl;
        PhotoCaptureController.showImagePickerForCamera$default(getPhotoCaptureController(), new MultiPhotoCaptureContext(false, false, 0, 8, 8, 8, false, cameraOverlayType, str, true), 0, 2, null);
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result;
    }
}
