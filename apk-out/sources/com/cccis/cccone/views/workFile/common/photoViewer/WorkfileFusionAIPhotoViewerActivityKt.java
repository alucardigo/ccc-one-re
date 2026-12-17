package com.cccis.cccone.views.workFile.common.photoViewer;

import android.content.Context;
import android.content.Intent;
import com.cccis.cccone.views.workFile.common.WorkfileActivityBaseKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WorkfileFusionAIPhotoViewerActivity.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\u001a\u001a\u0010\u0003\u001a\u00020\u0004*\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0001\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"EXTRA_WORKFILE_FUSION_AI_PHOTO_VIEWER_SELECTED_PHOTO_GUID", "", WorkfileFusionAIPhotoViewerActivityKt.EXTRA_IS_FUSION_AI_PHOTO_VIEWER_RESULT, "createWorkfileFusionAIPhotoViewerIntent", "Landroid/content/Intent;", "Landroid/content/Context;", "workfileId", "", "selectedPhotoGuid", "androidApp"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class WorkfileFusionAIPhotoViewerActivityKt {
    public static final String EXTRA_IS_FUSION_AI_PHOTO_VIEWER_RESULT = "EXTRA_IS_FUSION_AI_PHOTO_VIEWER_RESULT";
    public static final String EXTRA_WORKFILE_FUSION_AI_PHOTO_VIEWER_SELECTED_PHOTO_GUID = "WORKFILE_FUSION_AI_PHOTO_VIEWER_SELECTED_PHOTO_GUID";

    public static final Intent createWorkfileFusionAIPhotoViewerIntent(Context context, long j, String selectedPhotoGuid) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        Intrinsics.checkNotNullParameter(selectedPhotoGuid, "selectedPhotoGuid");
        Intent intent = new Intent(context, (Class<?>) WorkfileFusionAIPhotoViewerActivity.class);
        intent.putExtra(WorkfileActivityBaseKt.EXTRA_WORKFILE_ID, j);
        intent.putExtra(EXTRA_WORKFILE_FUSION_AI_PHOTO_VIEWER_SELECTED_PHOTO_GUID, selectedPhotoGuid);
        return intent;
    }
}
