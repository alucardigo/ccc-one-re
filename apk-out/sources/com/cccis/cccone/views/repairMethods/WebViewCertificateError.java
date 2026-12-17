package com.cccis.cccone.views.repairMethods;

import android.webkit.ClientCertRequest;
import kotlin.Metadata;

/* JADX INFO: compiled from: RepairMethodsWebView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0013\u0010\u0003\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/cccis/cccone/views/repairMethods/WebViewCertificateError;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "request", "Landroid/webkit/ClientCertRequest;", "<init>", "(Landroid/webkit/ClientCertRequest;)V", "getRequest", "()Landroid/webkit/ClientCertRequest;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class WebViewCertificateError extends Exception {
    public static final int $stable = 8;
    private final ClientCertRequest request;

    public WebViewCertificateError(ClientCertRequest clientCertRequest) {
        this.request = clientCertRequest;
    }

    public final ClientCertRequest getRequest() {
        return this.request;
    }
}
