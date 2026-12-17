package sdk.pendo.io.s5;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import java.lang.ref.WeakReference;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.WeakHashMap;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import sdk.pendo.io.logging.PendoLogger;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÀ\u0002\u0018\u00002\u00020\u0001:\u0001\u0006B\t\b\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u0010\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u0016\u0010\u0006\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007J\u0016\u0010\u0005\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007R \u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00040\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u000b¨\u0006\u000f"}, d2 = {"Lsdk/pendo/io/s5/a;", "", "Landroid/view/ViewGroup;", "root", "Lsdk/pendo/io/s5/a$a;", "b", "a", "Lsdk/pendo/io/s5/c;", "observer", "", "Ljava/util/WeakHashMap;", "Ljava/util/WeakHashMap;", "overlays", "<init>", "()V", "pendoIO_release"}, k = 1, mv = {1, 9, 0})
public final class a {
    public static final a a = new a();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private static final WeakHashMap<ViewGroup, C0349a> overlays = new WeakHashMap<>();

    /* JADX INFO: renamed from: sdk.pendo.io.s5.a$a, reason: collision with other inner class name */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010#\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0002\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u000f\u001a\u00020\t\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0010\u0010\u0011R\u001d\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0004\u0010\u0006R\"\u0010\r\u001a\u0010\u0012\f\u0012\n \n*\u0004\u0018\u00010\t0\t0\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0013\u0010\u000f\u001a\u0004\u0018\u00010\t8F¢\u0006\u0006\u001a\u0004\b\u000b\u0010\u000e¨\u0006\u0012"}, d2 = {"Lsdk/pendo/io/s5/a$a;", "", "", "Lsdk/pendo/io/s5/c;", "a", "Ljava/util/Set;", "()Ljava/util/Set;", "observers", "Ljava/lang/ref/WeakReference;", "Lsdk/pendo/io/s5/b;", "kotlin.jvm.PlatformType", "b", "Ljava/lang/ref/WeakReference;", "overlayRef", "()Lsdk/pendo/io/s5/b;", "overlay", "<init>", "(Lsdk/pendo/io/s5/b;Ljava/util/Set;)V", "pendoIO_release"}, k = 1, mv = {1, 9, 0})
    private static final class C0349a {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final Set<sdk.pendo.io.s5.c> observers;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final WeakReference<sdk.pendo.io.s5.b> overlayRef;

        public C0349a(sdk.pendo.io.s5.b overlay, Set<sdk.pendo.io.s5.c> observers) {
            Intrinsics.checkNotNullParameter(overlay, "overlay");
            Intrinsics.checkNotNullParameter(observers, "observers");
            this.observers = observers;
            this.overlayRef = new WeakReference<>(overlay);
        }

        public final Set<sdk.pendo.io.s5.c> a() {
            return this.observers;
        }

        public final sdk.pendo.io.s5.b b() {
            return this.overlayRef.get();
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "run", "()V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
    public static final class b implements Runnable {
        final /* synthetic */ View a;
        final /* synthetic */ String b;
        final /* synthetic */ ViewGroup c;
        final /* synthetic */ sdk.pendo.io.s5.b d;

        public b(View view, String str, ViewGroup viewGroup, sdk.pendo.io.s5.b bVar) {
            this.a = view;
            this.b = str;
            this.c = viewGroup;
            this.d = bVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            Object objM12054constructorimpl;
            try {
                Result.Companion companion = Result.INSTANCE;
                this.c.addView(this.d, new ViewGroup.LayoutParams(-1, -1));
                PendoLogger.d("PendoOverlayRegistry", "createOverlay -> added overlay to root " + this.c.hashCode());
                objM12054constructorimpl = Result.m12054constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM12054constructorimpl = Result.m12054constructorimpl(ResultKt.createFailure(th));
            }
            String str = this.b;
            Throwable thM12057exceptionOrNullimpl = Result.m12057exceptionOrNullimpl(objM12054constructorimpl);
            if (thM12057exceptionOrNullimpl != null) {
                PendoLogger.w(str, "runOnOwnerThread (posted) -> view op skipped: " + thM12057exceptionOrNullimpl);
            }
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "run", "()V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
    public static final class c implements Runnable {
        final /* synthetic */ View a;
        final /* synthetic */ String b;
        final /* synthetic */ ViewGroup c;
        final /* synthetic */ sdk.pendo.io.s5.b d;

        public c(View view, String str, ViewGroup viewGroup, sdk.pendo.io.s5.b bVar) {
            this.a = view;
            this.b = str;
            this.c = viewGroup;
            this.d = bVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            Object objM12054constructorimpl;
            try {
                Result.Companion companion = Result.INSTANCE;
                this.c.removeView(this.d);
                PendoLogger.d("PendoOverlayRegistry", "unregisterObserver -> removed overlay from root " + this.c.hashCode());
                objM12054constructorimpl = Result.m12054constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM12054constructorimpl = Result.m12054constructorimpl(ResultKt.createFailure(th));
            }
            String str = this.b;
            Throwable thM12057exceptionOrNullimpl = Result.m12057exceptionOrNullimpl(objM12054constructorimpl);
            if (thM12057exceptionOrNullimpl != null) {
                PendoLogger.w(str, "runOnOwnerThread (posted) -> view op skipped: " + thM12057exceptionOrNullimpl);
            }
        }
    }

    private a() {
    }

    private final C0349a a(ViewGroup root) {
        Object objM12054constructorimpl;
        Context context = root.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        sdk.pendo.io.s5.b bVar = new sdk.pendo.io.s5.b(context);
        Handler handler = root.getHandler();
        Looper looper = handler != null ? handler.getLooper() : null;
        if (looper == null || Intrinsics.areEqual(looper, Looper.myLooper())) {
            try {
                Result.Companion companion = Result.INSTANCE;
                root.addView(bVar, new ViewGroup.LayoutParams(-1, -1));
                PendoLogger.d("PendoOverlayRegistry", "createOverlay -> added overlay to root " + root.hashCode());
                objM12054constructorimpl = Result.m12054constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM12054constructorimpl = Result.m12054constructorimpl(ResultKt.createFailure(th));
            }
            Throwable thM12057exceptionOrNullimpl = Result.m12057exceptionOrNullimpl(objM12054constructorimpl);
            if (thM12057exceptionOrNullimpl != null) {
                PendoLogger.w("PendoOverlayRegistry", "runOnOwnerThread -> view op skipped: " + thM12057exceptionOrNullimpl);
            }
        } else {
            root.post(new b(root, "PendoOverlayRegistry", root, bVar));
        }
        return new C0349a(bVar, new LinkedHashSet());
    }

    private final C0349a b(ViewGroup root) {
        Set<sdk.pendo.io.s5.c> setA;
        C0349a c0349a = overlays.get(root);
        List<sdk.pendo.io.s5.c> list = (c0349a == null || (setA = c0349a.a()) == null) ? null : CollectionsKt.toList(setA);
        if (list == null) {
            list = CollectionsKt.emptyList();
        }
        C0349a c0349aA = a(root);
        for (sdk.pendo.io.s5.c cVar : list) {
            c0349aA.a().add(cVar);
            sdk.pendo.io.s5.b bVarB = c0349aA.b();
            if (bVarB != null) {
                bVarB.a(cVar);
            }
        }
        overlays.put(root, c0349aA);
        return c0349aA;
    }

    /* JADX WARN: Code duplicated, block: B:9:0x001e  */
    public final void a(ViewGroup root, sdk.pendo.io.s5.c observer) {
        Intrinsics.checkNotNullParameter(root, "root");
        Intrinsics.checkNotNullParameter(observer, "observer");
        C0349a c0349aB = overlays.get(root);
        if (c0349aB == null) {
            c0349aB = b(root);
        } else {
            if (c0349aB.b() == null) {
                c0349aB = null;
            }
            if (c0349aB == null) {
                c0349aB = b(root);
            }
        }
        Intrinsics.checkNotNull(c0349aB);
        if (c0349aB.a().add(observer)) {
            PendoLogger.d("PendoOverlayRegistry", "registerObserver -> adding observer " + observer + " to root " + root.hashCode());
            sdk.pendo.io.s5.b bVarB = c0349aB.b();
            if (bVarB != null) {
                bVarB.a(observer);
            }
        }
    }

    public final void b(ViewGroup root, sdk.pendo.io.s5.c observer) {
        Object objM12054constructorimpl;
        Intrinsics.checkNotNullParameter(root, "root");
        Intrinsics.checkNotNullParameter(observer, "observer");
        WeakHashMap<ViewGroup, C0349a> weakHashMap = overlays;
        C0349a c0349a = weakHashMap.get(root);
        if (c0349a != null && c0349a.a().remove(observer)) {
            PendoLogger.d("PendoOverlayRegistry", "unregisterObserver -> removed observer " + observer + " from root " + root.hashCode());
            sdk.pendo.io.s5.b bVarB = c0349a.b();
            if (bVarB != null) {
                bVarB.b(observer);
            }
            if (c0349a.a().isEmpty()) {
                weakHashMap.remove(root);
                sdk.pendo.io.s5.b bVarB2 = c0349a.b();
                if (bVarB2 == null) {
                    return;
                }
                Handler handler = root.getHandler();
                Looper looper = handler != null ? handler.getLooper() : null;
                if (looper != null && !Intrinsics.areEqual(looper, Looper.myLooper())) {
                    root.post(new c(root, "PendoOverlayRegistry", root, bVarB2));
                    return;
                }
                try {
                    Result.Companion companion = Result.INSTANCE;
                    root.removeView(bVarB2);
                    PendoLogger.d("PendoOverlayRegistry", "unregisterObserver -> removed overlay from root " + root.hashCode());
                    objM12054constructorimpl = Result.m12054constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.INSTANCE;
                    objM12054constructorimpl = Result.m12054constructorimpl(ResultKt.createFailure(th));
                }
                Throwable thM12057exceptionOrNullimpl = Result.m12057exceptionOrNullimpl(objM12054constructorimpl);
                if (thM12057exceptionOrNullimpl != null) {
                    PendoLogger.w("PendoOverlayRegistry", "runOnOwnerThread -> view op skipped: " + thM12057exceptionOrNullimpl);
                }
            }
        }
    }
}
