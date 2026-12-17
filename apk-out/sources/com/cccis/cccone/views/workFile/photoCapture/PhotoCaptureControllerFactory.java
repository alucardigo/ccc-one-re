package com.cccis.cccone.views.workFile.photoCapture;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import com.cccis.cccone.app.ui.viewControllers.ActivityViewController;
import com.cccis.cccone.views.workFile.photoCapture.API.AttachmentProcessor;
import com.cccis.cccone.views.workFile.photoCapture.controller.IPhotoCaptureDelegate;
import com.cccis.cccone.views.workFile.photoCapture.controller.WorkfilePhotoCaptureController;
import com.cccis.framework.core.android.base.ForActivity;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PhotoCaptureControllerFactory.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B#\b\u0007\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\"\u0010\n\u001a\u00020\u000b2\u000e\u0010\f\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/cccis/cccone/views/workFile/photoCapture/PhotoCaptureControllerFactory;", "Lcom/cccis/cccone/views/workFile/photoCapture/IPhotoCaptureControllerFactory;", "ctx", "Landroid/content/Context;", "photosController", "Lcom/cccis/cccone/views/workFile/photoCapture/IWorkfilePhotoManager;", "attachmentProcessor", "Lcom/cccis/cccone/views/workFile/photoCapture/API/AttachmentProcessor;", "<init>", "(Landroid/content/Context;Lcom/cccis/cccone/views/workFile/photoCapture/IWorkfilePhotoManager;Lcom/cccis/cccone/views/workFile/photoCapture/API/AttachmentProcessor;)V", "createInstance", "Lcom/cccis/cccone/views/workFile/photoCapture/controller/WorkfilePhotoCaptureController;", "parent", "Lcom/cccis/cccone/app/ui/viewControllers/ActivityViewController;", "delegate", "Lcom/cccis/cccone/views/workFile/photoCapture/controller/IPhotoCaptureDelegate;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class PhotoCaptureControllerFactory implements IPhotoCaptureControllerFactory {
    public static final int $stable = 8;
    private final AttachmentProcessor attachmentProcessor;
    private final Context ctx;
    private final IWorkfilePhotoManager photosController;

    @Inject
    public PhotoCaptureControllerFactory(@ForActivity Context ctx, IWorkfilePhotoManager photosController, AttachmentProcessor attachmentProcessor) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(photosController, "photosController");
        Intrinsics.checkNotNullParameter(attachmentProcessor, "attachmentProcessor");
        this.ctx = ctx;
        this.photosController = photosController;
        this.attachmentProcessor = attachmentProcessor;
    }

    @Override // com.cccis.cccone.views.workFile.photoCapture.IPhotoCaptureControllerFactory
    public WorkfilePhotoCaptureController createInstance(ActivityViewController<?, ?> parent, IPhotoCaptureDelegate delegate) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Activity activity = parent.getActivity();
        Intrinsics.checkNotNullExpressionValue(activity, "<get-activity>(...)");
        return new WorkfilePhotoCaptureController(activity, new View(this.ctx), parent, this.photosController, this.attachmentProcessor, delegate);
    }
}
