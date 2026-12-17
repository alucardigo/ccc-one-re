package sdk.pendo.io.w7;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.compose.ui.geometry.Rect;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.core.text.TextUtilsCompat;
import androidx.core.view.GravityCompat;
import com.cccis.cccone.constants.Strings;
import com.google.android.gms.analytics.ecommerce.Promotion;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineExceptionHandler;
import kotlinx.coroutines.CoroutineName;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import org.json.JSONObject;
import sdk.pendo.io.logging.PendoLogger;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u001f2\u00020\u0001:\u0001\u0005B\u0013\b\u0002\u0012\b\b\u0002\u0010$\u001a\u00020\"¢\u0006\u0004\b7\u00108J\u0012\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0002J\u0010\u0010\u0005\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0007\u001a\u00020\u0006Jc\u0010\u0005\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000b2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00012\b\b\u0002\u0010\u0014\u001a\u00020\u00132\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0015¢\u0006\u0004\b\u0005\u0010\u0017J\u0010\u0010\u0005\u001a\u00020\u00042\b\u0010\u0018\u001a\u0004\u0018\u00010\bJ\u0006\u0010\u0019\u001a\u00020\u0004J\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00020\u001aJ\u0006\u0010\u001c\u001a\u00020\u0004J\u0006\u0010\u001d\u001a\u00020\u0004J\u000f\u0010\u001f\u001a\u00020\u001eH\u0000¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\u001eH\u0000¢\u0006\u0004\b!\u0010 R\u0014\u0010$\u001a\u00020\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010#R8\u0010*\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0018\u00010%2\u0010\u0010&\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0018\u00010%8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u0019\u0010'\u001a\u0004\b(\u0010)R\"\u0010/\u001a\u00020\u001e8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b(\u0010+\u001a\u0004\b,\u0010 \"\u0004\b-\u0010.R\u0014\u00103\u001a\u0002008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00102R\u0014\u00106\u001a\u0002048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u00105¨\u00069"}, d2 = {"Lsdk/pendo/io/w7/e;", "", "Lsdk/pendo/io/w7/k0;", Promotion.ACTION_VIEW, "", "a", "Lorg/json/JSONObject;", "viewAsJson", "Landroid/view/View;", "Landroid/app/Activity;", "activity", "", "left", "top", "width", "height", "", "featureSelector", TypedValues.Custom.S_REFERENCE, "Landroid/view/ViewGroup;", "rootView", "", "gravity", "(Landroid/app/Activity;DDDDLjava/lang/String;Ljava/lang/Object;Landroid/view/ViewGroup;Ljava/lang/Integer;)Landroid/view/View;", "anchorView", "b", "Landroidx/compose/ui/geometry/Rect;", "newBounds", "g", "h", "", "f", "()Z", "e", "Lsdk/pendo/io/w7/n;", "Lsdk/pendo/io/w7/n;", "dispatcherProvider", "Ljava/lang/ref/WeakReference;", "<set-?>", "Ljava/lang/ref/WeakReference;", "c", "()Ljava/lang/ref/WeakReference;", "activeAnchorView", "Z", "isRTLFlagEnabledInManifest$pendoIO_release", "setRTLFlagEnabledInManifest$pendoIO_release", "(Z)V", "isRTLFlagEnabledInManifest", "Lkotlinx/coroutines/CoroutineExceptionHandler;", "d", "Lkotlinx/coroutines/CoroutineExceptionHandler;", "coroutineExceptionHandler", "Lkotlinx/coroutines/CoroutineScope;", "Lkotlinx/coroutines/CoroutineScope;", "coroutineScope", "<init>", "(Lsdk/pendo/io/w7/n;)V", "pendoIO_release"}, k = 1, mv = {1, 9, 0})
public final class e {

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final ArrayList<WeakReference<k0>> g = new ArrayList<>();
    private static e h;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final n dispatcherProvider;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private WeakReference<k0> activeAnchorView;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private boolean isRTLFlagEnabledInManifest;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final CoroutineExceptionHandler coroutineExceptionHandler;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final CoroutineScope coroutineScope;

    /* JADX INFO: renamed from: sdk.pendo.io.w7.e$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\b\u0010\u0003\u001a\u00020\u0002H\u0007R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R0\u0010\u000b\u001a\u001e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u0007j\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b`\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0018\u0010\r\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u0011"}, d2 = {"Lsdk/pendo/io/w7/e$a;", "", "Lsdk/pendo/io/w7/e;", "a", "", "TAG", "Ljava/lang/String;", "Ljava/util/ArrayList;", "Ljava/lang/ref/WeakReference;", "Lsdk/pendo/io/w7/k0;", "Lkotlin/collections/ArrayList;", "anchorViewsList", "Ljava/util/ArrayList;", "instance", "Lsdk/pendo/io/w7/e;", "<init>", "()V", "pendoIO_release"}, k = 1, mv = {1, 9, 0})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Multi-variable type inference failed */
        @JvmStatic
        public final e a() {
            e eVar = e.h;
            if (eVar != null) {
                return eVar;
            }
            e eVar2 = e.h;
            if (eVar2 != null) {
                return eVar2;
            }
            e eVar3 = new e(null, 1, 0 == true ? 1 : 0);
            e.h = eVar3;
            return eVar3;
        }
    }

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, k = 3, mv = {1, 9, 0})
    @DebugMetadata(c = "sdk.pendo.io.utilities.AnchorViewUtils$createAnchorView$1", f = "AnchorViewUtils.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class b extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int a;
        final /* synthetic */ ViewGroup b;
        final /* synthetic */ k0 c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(ViewGroup viewGroup, k0 k0Var, Continuation<? super b> continuation) {
            super(2, continuation);
            this.b = viewGroup;
            this.c = k0Var;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((b) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.b, this.c, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            try {
                this.b.addView(this.c);
                i iVarA = d1.a.a();
                Rect rectB = iVarA != null ? iVarA.b(this.c.getReference()) : null;
                if (rectB != null && ((int) (rectB.getRight() - rectB.getLeft())) > 0 && ((int) (rectB.getBottom() - rectB.getTop())) > 0) {
                    this.c.setX(rectB.getLeft());
                    this.c.setY(rectB.getTop());
                }
            } catch (Exception e) {
                PendoLogger.w("AnchorViewUtils", "createAnchorView addView failed on " + this.b.getClass().getSimpleName() + " - " + e.getMessage());
            }
            return Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, k = 3, mv = {1, 9, 0})
    @DebugMetadata(c = "sdk.pendo.io.utilities.AnchorViewUtils$removeViewFromItsParent$1$1", f = "AnchorViewUtils.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class c extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int a;
        final /* synthetic */ k0 b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(k0 k0Var, Continuation<? super c> continuation) {
            super(2, continuation);
            this.b = k0Var;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((c) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(this.b, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            ViewGroup viewGroup = (ViewGroup) this.b.getParent();
            if (viewGroup != null) {
                viewGroup.removeView(this.b);
            }
            return Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u00012\u00020\u0002J\u0018\u0010\b\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¨\u0006\t¸\u0006\u0000"}, d2 = {"kotlinx/coroutines/CoroutineExceptionHandlerKt$CoroutineExceptionHandler$1", "Lkotlin/coroutines/AbstractCoroutineContextElement;", "Lkotlinx/coroutines/CoroutineExceptionHandler;", "Lkotlin/coroutines/CoroutineContext;", "context", "", "exception", "", "handleException", "kotlinx-coroutines-core"}, k = 1, mv = {1, 9, 0})
    public static final class d extends AbstractCoroutineContextElement implements CoroutineExceptionHandler {
        public d(CoroutineExceptionHandler.Companion companion) {
            super(companion);
        }

        @Override // kotlinx.coroutines.CoroutineExceptionHandler
        public void handleException(CoroutineContext context, Throwable exception) {
            String name;
            CoroutineName coroutineName = (CoroutineName) context.get(CoroutineName.INSTANCE);
            if (coroutineName == null || (name = coroutineName.getName()) == null) {
                name = Strings.UNKNOWN_STRING;
            }
            PendoLogger.e("AnchorViewUtils", "Coroutine uncaught exception in " + name, exception);
        }
    }

    private e(n nVar) {
        this.dispatcherProvider = nVar;
        this.isRTLFlagEnabledInManifest = f();
        d dVar = new d(CoroutineExceptionHandler.INSTANCE);
        this.coroutineExceptionHandler = dVar;
        this.coroutineScope = CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(dVar).plus(nVar.getMain()));
    }

    @JvmStatic
    public static final e d() {
        return INSTANCE.a();
    }

    public final synchronized void b() {
        WeakReference<k0> weakReference = this.activeAnchorView;
        k0 k0Var = weakReference != null ? weakReference.get() : null;
        PendoLogger.d("AnchorViewUtils", "disableActiveAnchorView  - " + k0Var);
        if (k0Var == null) {
            return;
        }
        k0Var.setSemanticsStrongRef(null);
        k0Var.setStatus(k0.b.DISABLED);
    }

    public final WeakReference<k0> c() {
        return this.activeAnchorView;
    }

    public final boolean e() {
        try {
            return TextUtilsCompat.getLayoutDirectionFromLocale(u0.a()) == 1;
        } catch (Exception e) {
            PendoLogger.d("AnchorViewUtils", "isCurrentLocaleRTL exception -  " + e.getMessage());
            return false;
        }
    }

    public final boolean f() {
        try {
            Context applicationContext = sdk.pendo.io.d6.c.h().a().getApplicationContext();
            ApplicationInfo applicationInfo = applicationContext.getPackageManager().getApplicationInfo(applicationContext.getPackageName(), 0);
            Intrinsics.checkNotNullExpressionValue(applicationInfo, "getApplicationInfo(...)");
            return (applicationInfo.flags & 4194304) != 0;
        } catch (Exception e) {
            PendoLogger.d("AnchorViewUtils", "isRTLFlagEnabled exception -  " + e.getMessage());
            return false;
        }
    }

    public final synchronized void g() {
        k0 k0Var;
        Rect rectB;
        WeakReference<k0> weakReference = this.activeAnchorView;
        if (weakReference != null && (k0Var = weakReference.get()) != null) {
            if (k0Var.getAndroidx.core.app.NotificationCompat.CATEGORY_STATUS java.lang.String() == k0.b.DISABLED) {
                return;
            }
            Object reference = k0Var.getReference();
            if (reference == null) {
                return;
            }
            i iVarA = d1.a.a();
            if (iVarA != null && (rectB = iVarA.b(reference)) != null) {
                if (((int) (rectB.getRight() - rectB.getLeft())) > 0 && ((int) (rectB.getBottom() - rectB.getTop())) > 0 && rectB.getRight() > 0.0f && rectB.getBottom() > 0.0f) {
                    ViewGroup.LayoutParams layoutParams = k0Var.getLayoutParams();
                    boolean z = (layoutParams != null && layoutParams.width == ((int) (rectB.getRight() - rectB.getLeft())) && layoutParams.height == ((int) (rectB.getBottom() - rectB.getTop()))) ? false : true;
                    if (rectB.getLeft() != k0Var.getX() || rectB.getTop() != k0Var.getY() || z) {
                        a(rectB);
                    }
                }
            }
        }
    }

    public final synchronized void h() {
        WeakReference<k0> weakReference = this.activeAnchorView;
        a(weakReference != null ? weakReference.get() : null);
        this.activeAnchorView = null;
    }

    /* synthetic */ e(n nVar, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? new l() : nVar);
    }

    public final synchronized View a(Activity activity, double left, double top, double width, double height, String featureSelector, Object reference, ViewGroup rootView, Integer gravity) {
        k0 k0Var;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        PendoLogger.d("AnchorViewUtils", "createAnchorView creating anchorView");
        k0Var = new k0(activity, new WeakReference(reference), featureSelector);
        k0Var.setSemanticsStrongRef(reference);
        k0Var.setLayoutParams(gravity == null ? new FrameLayout.LayoutParams((int) width, (int) height) : new FrameLayout.LayoutParams((int) width, (int) height, gravity.intValue()));
        k0Var.setX((float) left);
        k0Var.setY((float) top);
        BuildersKt__Builders_commonKt.launch$default(this.coroutineScope, new CoroutineName("createAnchorViewAddView"), null, new b(rootView, k0Var, null), 2, null);
        g.add(new WeakReference<>(k0Var));
        return k0Var;
    }

    public static /* synthetic */ View a(e eVar, Activity activity, double d2, double d3, double d4, double d5, String str, Object obj, ViewGroup viewGroup, Integer num, int i, Object obj2) {
        Activity activity2;
        ViewGroup viewGroup2;
        String str2 = (i & 32) != 0 ? null : str;
        Object obj3 = (i & 64) != 0 ? null : obj;
        if ((i & 128) != 0) {
            activity2 = activity;
            View viewFindViewById = activity2.findViewById(R.id.content);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            viewGroup2 = (ViewGroup) viewFindViewById;
        } else {
            activity2 = activity;
            viewGroup2 = viewGroup;
        }
        return eVar.a(activity2, d2, d3, d4, d5, str2, obj3, viewGroup2, (i & 256) != 0 ? null : num);
    }

    public final View a(JSONObject viewAsJson) {
        WeakReference<View> weakReference;
        Intrinsics.checkNotNullParameter(viewAsJson, "viewAsJson");
        try {
            Object obj = viewAsJson.get("boundsInWindow");
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type androidx.compose.ui.geometry.Rect");
            Rect rect = (Rect) obj;
            double left = rect.getLeft();
            double top = rect.getTop();
            double right = rect.getRight() - rect.getLeft();
            double bottom = rect.getBottom() - rect.getTop();
            Activity activityA = sdk.pendo.io.d6.c.h().a();
            d1 d1Var = d1.a;
            Intrinsics.checkNotNull(activityA);
            g1.a aVarA = t.a.a(d1Var, activityA, false, 2, null);
            View view = (aVarA == null || (weakReference = aVarA.a) == null) ? null : weakReference.get();
            if (view == null) {
                PendoLogger.w("AnchorViewUtils", "createAnchorViewComposeWrapper skipping - could not resolve a top root view");
                return null;
            }
            if (j.a(view)) {
                PendoLogger.w("AnchorViewUtils", "createAnchorViewComposeWrapper skipping - root cannot host an anchor view (Compose window)");
                return null;
            }
            ViewGroup viewGroup = view instanceof ViewGroup ? (ViewGroup) view : null;
            if (viewGroup == null) {
                return null;
            }
            return a(this, activityA, left, top, right, bottom, null, viewAsJson.get("semanticsNode"), viewGroup, Integer.valueOf((this.isRTLFlagEnabledInManifest && e()) ? GravityCompat.END : GravityCompat.START), 32, null);
        } catch (Exception e) {
            PendoLogger.w("AnchorViewUtils", "createAnchorViewForCompose failed to create viewRef - " + e.getMessage());
            return null;
        }
    }

    private final void a(k0 view) {
        if (view != null) {
            PendoLogger.d("AnchorViewUtils", "removeViewFromItsParent removing view - " + view);
            view.setSemanticsStrongRef(null);
            BuildersKt__Builders_commonKt.launch$default(this.coroutineScope, new CoroutineName("removeViewFromItsParent"), null, new c(view, null), 2, null);
        }
    }

    public final synchronized void a(View anchorView) {
        if (anchorView instanceof k0) {
            WeakReference<k0> weakReference = new WeakReference<>(anchorView);
            this.activeAnchorView = weakReference;
            PendoLogger.d("AnchorViewUtils", "setActiveAnchorView setting activeAnchorView - " + weakReference.get());
            Iterator<T> it = g.iterator();
            while (it.hasNext()) {
                k0 k0Var = (k0) ((WeakReference) it.next()).get();
                if (!Intrinsics.areEqual(k0Var, anchorView)) {
                    if (k0Var != null) {
                        k0Var.setSemanticsStrongRef(null);
                    }
                    a(k0Var);
                }
            }
            g.clear();
        }
    }

    public final synchronized void a(Rect newBounds) {
        k0 k0Var;
        Intrinsics.checkNotNullParameter(newBounds, "newBounds");
        WeakReference<k0> weakReference = this.activeAnchorView;
        if (weakReference != null && (k0Var = weakReference.get()) != null) {
            if (k0Var.getAndroidx.core.app.NotificationCompat.CATEGORY_STATUS java.lang.String() == k0.b.DISABLED) {
                return;
            }
            int right = (int) (newBounds.getRight() - newBounds.getLeft());
            int bottom = (int) (newBounds.getBottom() - newBounds.getTop());
            ViewGroup.LayoutParams layoutParams = k0Var.getLayoutParams();
            boolean z = (layoutParams != null && layoutParams.width == right && layoutParams.height == bottom) ? false : true;
            if (z) {
                FrameLayout.LayoutParams layoutParams2 = layoutParams instanceof FrameLayout.LayoutParams ? (FrameLayout.LayoutParams) layoutParams : null;
                if (layoutParams2 != null) {
                    layoutParams2.width = right;
                    layoutParams2.height = bottom;
                } else {
                    layoutParams2 = new FrameLayout.LayoutParams(right, bottom);
                }
                k0Var.setLayoutParams(layoutParams2);
            }
            k0Var.setX(newBounds.getLeft());
            k0Var.setY(newBounds.getTop());
            if (z) {
                k0Var.requestLayout();
                k0Var.setStatus(k0.b.UPDATED);
            }
        }
    }
}
