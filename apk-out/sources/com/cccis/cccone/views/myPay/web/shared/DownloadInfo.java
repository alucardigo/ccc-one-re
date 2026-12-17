package com.cccis.cccone.views.myPay.web.shared;

import android.net.Uri;
import com.cccis.cccone.app.ui.views.alerts.loading.LoadingViewController;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MyPayJavascriptBridge.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/cccis/cccone/views/myPay/web/shared/DownloadInfo;", "", "uri", "", "contentDisposition", "mimeType", "destinationUri", "Landroid/net/Uri;", "loadingVC", "Lcom/cccis/cccone/app/ui/views/alerts/loading/LoadingViewController;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroid/net/Uri;Lcom/cccis/cccone/app/ui/views/alerts/loading/LoadingViewController;)V", "getUri", "()Ljava/lang/String;", "getContentDisposition", "getMimeType", "getDestinationUri", "()Landroid/net/Uri;", "getLoadingVC", "()Lcom/cccis/cccone/app/ui/views/alerts/loading/LoadingViewController;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class DownloadInfo {
    public static final int $stable = 8;
    private final String contentDisposition;
    private final Uri destinationUri;
    private final LoadingViewController loadingVC;
    private final String mimeType;
    private final String uri;

    public DownloadInfo(String uri, String contentDisposition, String mimeType, Uri destinationUri, LoadingViewController loadingVC) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(contentDisposition, "contentDisposition");
        Intrinsics.checkNotNullParameter(mimeType, "mimeType");
        Intrinsics.checkNotNullParameter(destinationUri, "destinationUri");
        Intrinsics.checkNotNullParameter(loadingVC, "loadingVC");
        this.uri = uri;
        this.contentDisposition = contentDisposition;
        this.mimeType = mimeType;
        this.destinationUri = destinationUri;
        this.loadingVC = loadingVC;
    }

    public final String getUri() {
        return this.uri;
    }

    public final String getContentDisposition() {
        return this.contentDisposition;
    }

    public final String getMimeType() {
        return this.mimeType;
    }

    public final Uri getDestinationUri() {
        return this.destinationUri;
    }

    public final LoadingViewController getLoadingVC() {
        return this.loadingVC;
    }
}
