package com.cccis.cccone.app.beamer;

import android.webkit.JavascriptInterface;
import com.cccis.cccone.views.repairMethods.JavascriptMessage;
import com.cccis.framework.core.common.api.Tracer;
import com.google.gson.Gson;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BeamerFeedViewModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0007J\u0010\u0010\n\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\tH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/cccis/cccone/app/beamer/BeamerWebModel;", "", "delegate", "Lcom/cccis/cccone/app/beamer/BeamerWebModelDelegate;", "<init>", "(Lcom/cccis/cccone/app/beamer/BeamerWebModelDelegate;)V", "postMessage", "", "message", "", "onBeamerEvent", "eventName", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class BeamerWebModel {
    public static final int $stable = 8;
    private final BeamerWebModelDelegate delegate;

    public BeamerWebModel(BeamerWebModelDelegate delegate) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        this.delegate = delegate;
    }

    @JavascriptInterface
    public final void postMessage(String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        JavascriptMessage javascriptMessage = (JavascriptMessage) new Gson().fromJson(message, JavascriptMessage.class);
        if (Intrinsics.areEqual(javascriptMessage.getMessageType(), "beamer")) {
            onBeamerEvent(javascriptMessage.getPayload());
            return;
        }
        Tracer.traceWarning("got JS message: type=" + javascriptMessage.getMessageType() + ", payload=" + javascriptMessage.getPayload(), new Object[0]);
    }

    private final void onBeamerEvent(String eventName) {
        if (Intrinsics.areEqual(eventName, "onClose")) {
            this.delegate.onWebCloseEvent();
        } else if (Intrinsics.areEqual(eventName, "closeButtonNotFound")) {
            this.delegate.onWebCloseButtonNotFound();
        }
    }
}
