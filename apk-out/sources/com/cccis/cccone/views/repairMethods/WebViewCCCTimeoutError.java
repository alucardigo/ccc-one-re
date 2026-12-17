package com.cccis.cccone.views.repairMethods;

import com.cccis.framework.core.android.net.CCCNetworkException;
import com.google.android.gms.common.internal.ImagesContract;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: RepairMethodsWebView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/cccis/cccone/views/repairMethods/WebViewCCCTimeoutError;", "Lcom/cccis/framework/core/android/net/CCCNetworkException;", ImagesContract.URL, "", "isForMainFrame", "", "<init>", "(Ljava/lang/String;Z)V", "getUrl", "()Ljava/lang/String;", "()Z", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class WebViewCCCTimeoutError extends CCCNetworkException {
    public static final int $stable = 8;
    private final boolean isForMainFrame;
    private final String url;

    public WebViewCCCTimeoutError(String str, boolean z) {
        super("Webview request timeout occurred.");
        this.url = str;
        this.isForMainFrame = z;
    }

    public /* synthetic */ WebViewCCCTimeoutError(String str, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? true : z);
    }

    public final String getUrl() {
        return this.url;
    }

    /* JADX INFO: renamed from: isForMainFrame, reason: from getter */
    public final boolean getIsForMainFrame() {
        return this.isForMainFrame;
    }
}
