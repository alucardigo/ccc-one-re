package com.cccis.framework.camera.core.camera2;

import android.media.MediaActionSound;
import kotlin.Metadata;

/* JADX INFO: compiled from: CCCCamera2.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000$\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010\b\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\n\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000*\u0016\u0010\u0002\"\b\u0012\u0004\u0012\u00020\u00040\u00032\b\u0012\u0004\u0012\u00020\u00040\u0003*\"\u0010\u0005\"\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00040\u00062\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00040\u0006¨\u0006\u000b"}, d2 = {"shutterSound", "Landroid/media/MediaActionSound;", "CompletionHandler", "Lkotlin/Function0;", "", "CameraPhotoCompletionHandler", "Lkotlin/Function1;", "Lcom/cccis/framework/camera/core/TakePhotoResult;", "MAX_PREVIEW_WIDTH", "", "MAX_PREVIEW_HEIGHT", "FrameworkCamera"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class CCCCamera2Kt {
    public static final int MAX_PREVIEW_HEIGHT = 1080;
    public static final int MAX_PREVIEW_WIDTH = 1920;
    private static final MediaActionSound shutterSound;

    static {
        MediaActionSound mediaActionSound = new MediaActionSound();
        mediaActionSound.load(0);
        shutterSound = mediaActionSound;
    }
}
