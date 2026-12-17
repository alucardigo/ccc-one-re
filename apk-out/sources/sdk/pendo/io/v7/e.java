package sdk.pendo.io.v7;

import android.graphics.Rect;
import android.view.View;
import com.google.android.gms.analytics.ecommerce.Promotion;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0010¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0002H\u0001¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0002H\u0001¢\u0006\u0004\b\u000b\u0010\nR!\u0010\u0010\u001a\b\u0012\u0002\b\u0003\u0018\u00010\f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000b\u0010\u000fR!\u0010\u0012\u001a\b\u0012\u0002\b\u0003\u0018\u00010\f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0011\u0010\u000e\u001a\u0004\b\r\u0010\u000f¨\u0006\u0015"}, d2 = {"Lsdk/pendo/io/v7/e;", "Lsdk/pendo/io/v7/c;", "Landroid/view/View;", Promotion.ACTION_VIEW, "Landroid/graphics/Rect;", "windowBounds", "", "b", "(Landroid/view/View;Landroid/graphics/Rect;)Z", "d", "(Landroid/view/View;)Z", "e", "Ljava/lang/Class;", "f", "Lkotlin/Lazy;", "()Ljava/lang/Class;", "debugOverlayView", "g", "reactModalHostView", "<init>", "()V", "pendoIO_release"}, k = 1, mv = {1, 9, 0})
public final class e extends c {

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final Lazy debugOverlayView = LazyKt.lazy(a.a);

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final Lazy reactModalHostView = LazyKt.lazy(b.a);

    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Ljava/lang/Class;", "a", "()Ljava/lang/Class;"}, k = 3, mv = {1, 9, 0})
    static final class a extends Lambda implements Function0<Class<?>> {
        public static final a a = new a();

        a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Class<?> invoke() {
            try {
                return Class.forName("com.facebook.react.views.debuggingoverlay.DebuggingOverlay");
            } catch (ClassNotFoundException unused) {
                return null;
            }
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Ljava/lang/Class;", "a", "()Ljava/lang/Class;"}, k = 3, mv = {1, 9, 0})
    static final class b extends Lambda implements Function0<Class<?>> {
        public static final b a = new b();

        b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Class<?> invoke() {
            try {
                return Class.forName("com.facebook.react.views.modal.ReactModalHostView");
            } catch (ClassNotFoundException unused) {
                return null;
            }
        }
    }

    private final Class<?> e() {
        return (Class) this.debugOverlayView.getValue();
    }

    private final Class<?> f() {
        return (Class) this.reactModalHostView.getValue();
    }

    @Override // sdk.pendo.io.v7.c
    public boolean b(View view, Rect windowBounds) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(windowBounds, "windowBounds");
        return super.b(view, windowBounds) || d(view) || sdk.pendo.io.g7.f.a(view) || e(view);
    }

    public final boolean d(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        Class<?> clsE = e();
        return clsE != null && clsE.isInstance(view);
    }

    public final boolean e(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        Class<?> clsF = f();
        return clsF != null && clsF.isInstance(view);
    }
}
