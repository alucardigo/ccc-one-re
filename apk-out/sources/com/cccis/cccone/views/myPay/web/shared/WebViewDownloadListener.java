package com.cccis.cccone.views.myPay.web.shared;

import android.app.DownloadManager;
import android.content.Context;
import android.net.Uri;
import android.os.Environment;
import android.webkit.DownloadListener;
import android.webkit.URLUtil;
import androidx.compose.runtime.MutableState;
import com.cccis.cccone.app.ui.views.alerts.loading.LoadingViewController;
import com.cccis.framework.core.common.objectmodel.Action;
import com.google.android.gms.common.internal.ImagesContract;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WebViewDownloadListener.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\t\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ8\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\f2\b\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u000e\u001a\u0004\u0018\u00010\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/cccis/cccone/views/myPay/web/shared/WebViewDownloadListener;", "Landroid/webkit/DownloadListener;", "context", "Landroid/content/Context;", "downloadState", "Landroidx/compose/runtime/MutableState;", "Lcom/cccis/cccone/views/myPay/web/shared/DownloadInfo;", "<init>", "(Landroid/content/Context;Landroidx/compose/runtime/MutableState;)V", "onDownloadStart", "", ImagesContract.URL, "", "userAgent", "contentDisposition", "mimeType", "contentLength", "", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class WebViewDownloadListener implements DownloadListener {
    public static final int $stable = 8;
    private final Context context;
    private final MutableState<DownloadInfo> downloadState;

    static final void onDownloadStart$lambda$0() {
    }

    public WebViewDownloadListener(Context context, MutableState<DownloadInfo> downloadState) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(downloadState, "downloadState");
        this.context = context;
        this.downloadState = downloadState;
    }

    @Override // android.webkit.DownloadListener
    public void onDownloadStart(String url, String userAgent, String contentDisposition, String mimeType, long contentLength) {
        LoadingViewController loadingVC;
        Object systemService = this.context.getSystemService("download");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.DownloadManager");
        DownloadManager.Request request = new DownloadManager.Request(Uri.parse(url));
        request.setMimeType(mimeType);
        request.addRequestHeader("User-Agent", userAgent);
        request.setDescription("Downloading file...");
        request.setTitle(URLUtil.guessFileName(url, contentDisposition, mimeType));
        request.allowScanningByMediaScanner();
        request.setNotificationVisibility(1);
        request.setDestinationInExternalFilesDir(this.context, Environment.DIRECTORY_DOWNLOADS, ".pdf");
        ((DownloadManager) systemService).enqueue(request);
        DownloadInfo value = this.downloadState.getValue();
        if (value == null || (loadingVC = value.getLoadingVC()) == null) {
            return;
        }
        loadingVC.hide(new Action() { // from class: com.cccis.cccone.views.myPay.web.shared.WebViewDownloadListener$$ExternalSyntheticLambda0
            @Override // com.cccis.framework.core.common.objectmodel.Action
            public final void invoke() {
                WebViewDownloadListener.onDownloadStart$lambda$0();
            }
        });
    }
}
