package com.cccis.cccone.app.ui.pdf;

import android.content.Context;
import android.content.Intent;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PDFViewerActivity.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\u001a\u001e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00012\u0006\u0010\u0007\u001a\u00020\u00012\u0006\u0010\b\u001a\u00020\t\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0003\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"PDFViewerFileCacheKey", "", "PDFViewerSaveFileNameKey", PDFViewerActivityKt.PDFViewerShouldRemoveCachedFileKey, "launchPDFViewer", "", "guid", "proposedFileName", "context", "Landroid/content/Context;", "androidApp"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class PDFViewerActivityKt {
    public static final String PDFViewerFileCacheKey = "PDFCacheKey";
    public static final String PDFViewerSaveFileNameKey = "PDFSaveFileNameKey";
    public static final String PDFViewerShouldRemoveCachedFileKey = "PDFViewerShouldRemoveCachedFileKey";

    public static final void launchPDFViewer(String guid, String proposedFileName, Context context) {
        Intrinsics.checkNotNullParameter(guid, "guid");
        Intrinsics.checkNotNullParameter(proposedFileName, "proposedFileName");
        Intrinsics.checkNotNullParameter(context, "context");
        Intent intent = new Intent(context, (Class<?>) PDFViewerActivity.class);
        intent.putExtra(PDFViewerSaveFileNameKey, proposedFileName);
        intent.putExtra(PDFViewerFileCacheKey, guid);
        intent.putExtra(PDFViewerShouldRemoveCachedFileKey, false);
        context.startActivity(intent);
    }
}
