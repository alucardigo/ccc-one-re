package com.cccis.cccone.views.workFile.areas.photos.fastPhoto360.intro;

import android.app.Activity;
import android.content.Intent;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FastPhotoIntroActivity.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\u001a\u0012\u0010\u0004\u001a\u00020\u0005*\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0003X\u0086T¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"REQUEST_FAST_PHOTO_INTRO", "", "FAST_PHOTOS_WORK_FILE_ID", "", "startFastPhotoIntroActivity", "", "Landroid/app/Activity;", "workFileId", "", "androidApp"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class FastPhotoIntroActivityKt {
    public static final String FAST_PHOTOS_WORK_FILE_ID = "fast_photos_work_file_id";
    public static final int REQUEST_FAST_PHOTO_INTRO = 41001;

    public static final void startFastPhotoIntroActivity(Activity activity, long j) {
        Intrinsics.checkNotNullParameter(activity, "<this>");
        Intent intent = new Intent(activity, (Class<?>) FastPhotoIntroActivity.class);
        intent.addFlags(67108864);
        intent.putExtra(FAST_PHOTOS_WORK_FILE_ID, j);
        activity.startActivityForResult(intent, REQUEST_FAST_PHOTO_INTRO);
    }
}
