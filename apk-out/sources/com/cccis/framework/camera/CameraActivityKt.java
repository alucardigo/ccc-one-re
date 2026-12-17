package com.cccis.framework.camera;

import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;

/* JADX INFO: compiled from: CameraActivity.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\u0010\u000b\n\u0000\u001a\n\u0010\u0005\u001a\u00020\u0006*\u00020\u0007\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0003\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0004\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"EXTRA_DISPLAY_THUMBNAILS", "", "EXTRA_MULTI_SHOT", "EXTRA_PHOTO_TITLE", "EXTRA_CUSTOM_CAMERA_FLAG", "toVisibility", "", "", "FrameworkCamera"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class CameraActivityKt {
    public static final String EXTRA_CUSTOM_CAMERA_FLAG = "IS_CUSTOM_CAMERA";
    public static final String EXTRA_DISPLAY_THUMBNAILS = "shouldDisplayThumbnails";
    public static final String EXTRA_MULTI_SHOT = "multishot";
    public static final String EXTRA_PHOTO_TITLE = "photoTitle";

    public static final int toVisibility(boolean z) {
        if (z) {
            return 0;
        }
        if (z) {
            throw new NoWhenBranchMatchedException();
        }
        return 8;
    }
}
