package sdk.pendo.io.views.custom;

import android.R;
import android.content.Context;
import android.view.KeyEvent;
import android.widget.FrameLayout;
import androidx.activity.OnBackPressedCallback;
import androidx.activity.OnBackPressedDispatcherOwner;
import androidx.activity.ViewTreeOnBackPressedDispatcherOwner;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.LifecycleOwner;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;
import sdk.pendo.io.events.IdentificationData;
import sdk.pendo.io.logging.PendoLogger;
import sdk.pendo.io.o6.a;
import sdk.pendo.io.sdk.react.PlatformStateManager;
import sdk.pendo.io.w7.j0;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u00162\u00020\u0001:\u0001\u0016B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\r\u0010\t\u001a\u00020\bH\u0000¢\u0006\u0002\b\nJ\b\u0010\u000b\u001a\u00020\fH\u0014J\b\u0010\r\u001a\u00020\fH\u0014J\u0018\u0010\u000e\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J\r\u0010\u0013\u001a\u00020\fH\u0000¢\u0006\u0002\b\u0014J\u0006\u0010\u0015\u001a\u00020\fR\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lsdk/pendo/io/views/custom/PendoBackCapture;", "Landroid/widget/FrameLayout;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "backCallback", "Landroidx/activity/OnBackPressedCallback;", "keyEventPathObserved", "", "hasDispatcherCallback", "hasDispatcherCallback$pendoIO_release", "onAttachedToWindow", "", "onDetachedFromWindow", "onKeyUp", "keyCode", "", "event", "Landroid/view/KeyEvent;", "recordKeyEventBackEmit", "recordKeyEventBackEmit$pendoIO_release", "sendBackButtonPressedAnalytic", "Companion", "pendoIO_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class PendoBackCapture extends FrameLayout {
    private static final String TAG = "PendoBackCapture";
    private OnBackPressedCallback backCallback;
    private boolean keyEventPathObserved;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PendoBackCapture(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        setFocusable(true);
        setFocusableInTouchMode(true);
        setImportantForAccessibility(2);
        try {
            setBackgroundColor(ContextCompat.getColor(context, R.color.transparent));
        } catch (Exception e) {
            PendoLogger.w("PendoBackCapture Failed to set background color to PendoBackCapture " + e, new Object[0]);
        }
    }

    public final boolean hasDispatcherCallback$pendoIO_release() {
        return this.backCallback != null;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.backCallback != null) {
            return;
        }
        final OnBackPressedDispatcherOwner onBackPressedDispatcherOwner = ViewTreeOnBackPressedDispatcherOwner.get(this);
        OnBackPressedDispatcherOwner onBackPressedDispatcherOwner2 = onBackPressedDispatcherOwner instanceof LifecycleOwner ? onBackPressedDispatcherOwner : null;
        if (onBackPressedDispatcherOwner == null || onBackPressedDispatcherOwner2 == null) {
            PendoLogger.w("PendoBackCapture no OnBackPressedDispatcherOwner in view tree; using onKeyUp fallback", new Object[0]);
            return;
        }
        OnBackPressedCallback onBackPressedCallback = new OnBackPressedCallback() { // from class: sdk.pendo.io.views.custom.PendoBackCapture$onAttachedToWindow$callback$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(true);
            }

            @Override // androidx.activity.OnBackPressedCallback
            public void handleOnBackPressed() {
                try {
                    if (!this.this$0.keyEventPathObserved) {
                        this.this$0.sendBackButtonPressedAnalytic();
                    }
                } catch (Exception e) {
                    PendoLogger.w("PendoBackCapture sendBackButtonPressedAnalytic threw: " + e, new Object[0]);
                }
                setEnabled(false);
                try {
                    onBackPressedDispatcherOwner.getOnBackPressedDispatcher().onBackPressed();
                } finally {
                    setEnabled(true);
                }
            }
        };
        onBackPressedDispatcherOwner.getOnBackPressedDispatcher().addCallback(onBackPressedDispatcherOwner2, onBackPressedCallback);
        this.backCallback = onBackPressedCallback;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        OnBackPressedCallback onBackPressedCallback = this.backCallback;
        if (onBackPressedCallback != null) {
            onBackPressedCallback.remove();
        }
        this.backCallback = null;
        super.onDetachedFromWindow();
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyUp(int keyCode, KeyEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.isCanceled()) {
            return false;
        }
        if (keyCode == 4) {
            try {
                recordKeyEventBackEmit$pendoIO_release();
            } catch (Exception e) {
                PendoLogger.w("PendoBackCapture onKeyUp BACK recordKeyEventBackEmit threw: " + e, new Object[0]);
            }
        }
        if (keyCode == 24 && a.d().f()) {
            j0.b();
        }
        return false;
    }

    public final void recordKeyEventBackEmit$pendoIO_release() throws JSONException {
        sendBackButtonPressedAnalytic();
        this.keyEventPathObserved = true;
    }

    public final void sendBackButtonPressedAnalytic() throws JSONException {
        if (PlatformStateManager.INSTANCE.isTrackEventSolutionOnly()) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(IdentificationData.PREDICATE, "[PendoBackButton]");
        sdk.pendo.io.w6.a.a.a(jSONObject, false);
    }
}
