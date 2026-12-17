package com.cccis.cccone.views.workFile.areas.photos.fastPhoto360.complete;

import android.content.Context;
import android.content.Intent;
import androidx.compose.runtime.composer.linkbuffer.GroupFlagsKt;
import com.cccis.cccone.views.workFile.areas.photos.fastPhoto360.intro.FastPhotoIntroActivityKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FastPhotoCompleteActivity.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\"\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\u001a\"\u0010\u0003\u001a\u00020\u0004*\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\n\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"FAST_PHOTOS_TIME_SECONDS", "", "FAST_PHOTOS_COUNT", "startFastPhotoCompleteActivity", "", "Landroid/content/Context;", "photosTime", "", "photosCount", "workFileId", "", "androidApp"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class FastPhotoCompleteActivityKt {
    public static final String FAST_PHOTOS_COUNT = "fast_photos_count";
    public static final String FAST_PHOTOS_TIME_SECONDS = "fast_photos_time_seconds";

    public static final void startFastPhotoCompleteActivity(Context context, int i, int i2, long j) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        Intent intent = new Intent(context, (Class<?>) FastPhotoCompleteActivity.class);
        intent.addFlags(GroupFlagsKt.HasMovableContentFlag);
        intent.putExtra(FAST_PHOTOS_TIME_SECONDS, i);
        intent.putExtra(FAST_PHOTOS_COUNT, i2);
        intent.putExtra(FastPhotoIntroActivityKt.FAST_PHOTOS_WORK_FILE_ID, j);
        context.startActivity(intent);
    }
}
