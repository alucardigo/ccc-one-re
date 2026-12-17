package sdk.pendo.io.x6;

import android.app.Activity;
import android.view.MotionEvent;
import android.view.TouchDelegate;
import android.view.View;
import android.view.Window;
import androidx.compose.animation.core.MutatorMutex$$ExternalSyntheticBackportWithForwarding0;
import com.google.android.gms.analytics.ecommerce.Promotion;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;
import sdk.pendo.io.PendoTouchDelegate;
import sdk.pendo.io.logging.PendoLogger;
import sdk.pendo.io.sdk.react.PlatformStateManager;
import sdk.pendo.io.w7.d0;
import sdk.pendo.io.w7.d1;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0019\u001a\u00020\u0015¢\u0006\u0004\b\u001a\u0010\u001bJ-\u0010\b\u001a\u00020\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\b\u0010\tJ\n\u0010\n\u001a\u0004\u0018\u00010\u0002H\u0002J\b\u0010\f\u001a\u00020\u000bH\u0002J\u0012\u0010\b\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016J!\u0010\b\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\b\u0010\u0012J)\u0010\b\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\b\u0010\u0014R\u0017\u0010\u0019\u001a\u00020\u00158\u0006¢\u0006\f\n\u0004\b\b\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u001c"}, d2 = {"Lsdk/pendo/io/x6/q;", "Lsdk/pendo/io/w7/d0;", "Landroid/view/View;", Promotion.ACTION_VIEW, "", "rawX", "rawY", "", "a", "(Landroid/view/View;Ljava/lang/Float;Ljava/lang/Float;)V", "b", "Lsdk/pendo/io/x6/o;", "c", "Landroid/view/MotionEvent;", "event", "", "x", "y", "(FF)Landroid/view/View;", "root", "(Landroid/view/View;FF)Landroid/view/View;", "Lsdk/pendo/io/x6/j;", "Lsdk/pendo/io/x6/j;", "getScreenManagerBase", "()Lsdk/pendo/io/x6/j;", "screenManagerBase", "<init>", "(Lsdk/pendo/io/x6/j;)V", "pendoIO_release"}, k = 1, mv = {1, 9, 0})
public final class q implements d0 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final j screenManagerBase;

    public q(j screenManagerBase) {
        Intrinsics.checkNotNullParameter(screenManagerBase, "screenManagerBase");
        this.screenManagerBase = screenManagerBase;
    }

    private final View b() {
        Window window;
        Activity activity = this.screenManagerBase.getCurrentActivity().get();
        if (activity == null || (window = activity.getWindow()) == null) {
            return null;
        }
        return window.getDecorView();
    }

    private final o c() {
        return PlatformStateManager.INSTANCE.isXamarinFormsOrMaui() ? g.a : n.a;
    }

    public final View a(float x, float y) {
        View viewB = b();
        if (viewB == null) {
            return null;
        }
        return a(viewB, x, y);
    }

    public final View a(View root, float x, float y) {
        Intrinsics.checkNotNullParameter(root, "root");
        return c().a(root, (int) x, (int) y);
    }

    public boolean b(MotionEvent motionEvent) {
        return d0.a.a(this, motionEvent);
    }

    @Override // sdk.pendo.io.w7.d0
    public boolean a(MotionEvent event) {
        AtomicReference<PendoTouchDelegate.OnTouchEventState> atomicReferenceB;
        if (event == null) {
            return true;
        }
        float rawX = event.getRawX();
        float rawY = event.getRawY();
        if (b(event)) {
            PendoLogger.d("ViewMotionEventHandler", "isClickOnBannerOrTooltipOrBackdrop guide is visible and click should not be handled for touch event x=" + rawX + ", y=" + rawY);
            return true;
        }
        View viewA = a(event.getX(), event.getY());
        TouchDelegate touchDelegate = viewA != null ? viewA.getTouchDelegate() : null;
        PendoTouchDelegate pendoTouchDelegate = touchDelegate instanceof PendoTouchDelegate ? (PendoTouchDelegate) touchDelegate : null;
        if (pendoTouchDelegate != null && !MutatorMutex$$ExternalSyntheticBackportWithForwarding0.m(pendoTouchDelegate.b(), PendoTouchDelegate.OnTouchEventState.NONE, PendoTouchDelegate.OnTouchEventState.GLOBAL_INTERCEPTOR)) {
            PendoLogger.d("ViewMotionEventHandler", "Touch event was already handled " + pendoTouchDelegate.b().get());
            return true;
        }
        try {
            a(viewA, Float.valueOf(rawX), Float.valueOf(rawY));
            return true;
        } finally {
            if (PlatformStateManager.INSTANCE.isXamarinFormsOrMaui() && pendoTouchDelegate != null && (atomicReferenceB = pendoTouchDelegate.b()) != null) {
                MutatorMutex$$ExternalSyntheticBackportWithForwarding0.m(atomicReferenceB, PendoTouchDelegate.OnTouchEventState.GLOBAL_INTERCEPTOR, PendoTouchDelegate.OnTouchEventState.NONE);
            }
        }
    }

    @Override // sdk.pendo.io.w7.d0
    public void a() {
        d0.a.a(this);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    private final void a(View view, Float rawX, Float rawY) throws JSONException {
        if (view == null) {
            return;
        }
        JSONObject jSONObjectA = d1.a.a(view);
        if (rawX != null && rawY != null) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("x", (int) rawX.floatValue());
            jSONObject.put("y", (int) rawY.floatValue());
            jSONObjectA.put("tapLocation", jSONObject);
        }
        sdk.pendo.io.w6.a.a.a(jSONObjectA, false);
    }
}
