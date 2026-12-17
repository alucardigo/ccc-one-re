package com.cccis.cccone.views.workFile.photoCapture;

import com.cccis.cccone.app.ui.viewControllers.ActivityViewController;
import com.cccis.cccone.views.workFile.photoCapture.controller.IPhotoCaptureDelegate;
import com.cccis.cccone.views.workFile.photoCapture.controller.WorkfilePhotoCaptureController;
import kotlin.Metadata;

/* JADX INFO: compiled from: PhotoCaptureControllerFactory.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J$\u0010\u0002\u001a\u00020\u00032\u000e\u0010\u0004\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007H&¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/cccis/cccone/views/workFile/photoCapture/IPhotoCaptureControllerFactory;", "", "createInstance", "Lcom/cccis/cccone/views/workFile/photoCapture/controller/WorkfilePhotoCaptureController;", "parent", "Lcom/cccis/cccone/app/ui/viewControllers/ActivityViewController;", "delegate", "Lcom/cccis/cccone/views/workFile/photoCapture/controller/IPhotoCaptureDelegate;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface IPhotoCaptureControllerFactory {
    WorkfilePhotoCaptureController createInstance(ActivityViewController<?, ?> parent, IPhotoCaptureDelegate delegate);

    /* JADX INFO: compiled from: PhotoCaptureControllerFactory.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
    }

    static /* synthetic */ WorkfilePhotoCaptureController createInstance$default(IPhotoCaptureControllerFactory iPhotoCaptureControllerFactory, ActivityViewController activityViewController, IPhotoCaptureDelegate iPhotoCaptureDelegate, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: createInstance");
        }
        if ((i & 2) != 0) {
            iPhotoCaptureDelegate = null;
        }
        return iPhotoCaptureControllerFactory.createInstance(activityViewController, iPhotoCaptureDelegate);
    }
}
