package sdk.pendo.io.s7;

import android.app.Activity;
import android.app.Application;
import android.graphics.Rect;
import android.os.SystemClock;
import android.view.Display;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.Window;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.cccis.framework.core.android.net.HttpStatusCodes;
import com.google.firebase.messaging.Constants;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineName;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.SharedFlowKt;
import kotlinx.coroutines.sync.Mutex;
import sdk.pendo.io.Pendo;
import sdk.pendo.io.activities.PendoGuideVisualActivity;
import sdk.pendo.io.l7.c0;
import sdk.pendo.io.l7.v;
import sdk.pendo.io.l7.x;
import sdk.pendo.io.logging.PendoLogger;
import sdk.pendo.io.models.SessionData;
import sdk.pendo.io.n7.w;
import sdk.pendo.io.w7.g1;
import sdk.pendo.io.w7.z;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000â\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0010\u0018\u0000 m2\u00020\u0001:\u0001\tBQ\b\u0007\u0012\u0006\u0010%\u001a\u00020\"\u0012\u0006\u0010g\u001a\u00020\u000e\u0012\u0006\u0010h\u001a\u00020\u000e\u0012\b\b\u0002\u0010)\u001a\u00020&\u0012\u0006\u0010-\u001a\u00020*\u0012\b\b\u0002\u00101\u001a\u00020.\u0012\b\b\u0002\u00102\u001a\u00020.\u0012\b\b\u0002\u0010j\u001a\u00020i¢\u0006\u0004\bk\u0010lJ+\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0096@ø\u0001\u0000¢\u0006\u0004\b\t\u0010\nJ\b\u0010\t\u001a\u00020\bH\u0016J\b\u0010\u000b\u001a\u00020\bH\u0014J\u0010\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0013\u0010\t\u001a\u00020\bH\u0082@ø\u0001\u0000¢\u0006\u0004\b\t\u0010\fJ\u0013\u0010\r\u001a\u00020\bH\u0082@ø\u0001\u0000¢\u0006\u0004\b\r\u0010\fJ\u001e\u0010\t\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u000e2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\b0\u0010H\u0002J\b\u0010\u0012\u001a\u00020\bH\u0002J\u001b\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u0002H\u0082@ø\u0001\u0000¢\u0006\u0004\b\t\u0010\u0013J\u0013\u0010\u0014\u001a\u00020\bH\u0082@ø\u0001\u0000¢\u0006\u0004\b\u0014\u0010\fJ\u001b\u0010\t\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\u0015H\u0082@ø\u0001\u0000¢\u0006\u0004\b\t\u0010\u0017J\u001c\u0010\t\u001a\u00020\b2\b\u0010\u0019\u001a\u0004\u0018\u00010\u00182\b\b\u0002\u0010\u001b\u001a\u00020\u001aH\u0002J\u0013\u0010\u000b\u001a\u00020\bH\u0082@ø\u0001\u0000¢\u0006\u0004\b\u000b\u0010\fJ\u0013\u0010\u001c\u001a\u00020\bH\u0082@ø\u0001\u0000¢\u0006\u0004\b\u001c\u0010\fJ\u0012\u0010\u0014\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0002J\b\u0010\u001d\u001a\u00020\bH\u0002J\b\u0010\u001f\u001a\u00020\u001eH\u0002J\u001b\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u0002H\u0082@ø\u0001\u0000¢\u0006\u0004\b\u0014\u0010\u0013J\b\u0010 \u001a\u00020\bH\u0002J\b\u0010!\u001a\u00020\bH\u0002J\u001a\u0010\u000b\u001a\u00020\u00152\b\u0010\u0019\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u001b\u001a\u00020\u001aH\u0002J\u0018\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u001aH\u0002R\u0014\u0010%\u001a\u00020\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u0014\u0010)\u001a\u00020&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u0014\u0010-\u001a\u00020*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,R\u0014\u00101\u001a\u00020.8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00100R\u0014\u00102\u001a\u00020.8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u00100R\u001b\u00106\u001a\u0002038BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b!\u00104\u001a\u0004\b/\u00105R\u001a\u00109\u001a\b\u0012\u0004\u0012\u00020\b078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u00108R\u001a\u0010;\u001a\b\u0012\u0004\u0012\u00020\b078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u00108R\u0018\u0010?\u001a\u0004\u0018\u00010<8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b=\u0010>R\u001e\u0010C\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010@8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bA\u0010BR$\u0010I\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020F\u0018\u00010E0D8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bG\u0010HR\u0016\u0010L\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bJ\u0010KR\u0016\u0010P\u001a\u00020M8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bN\u0010OR,\u0010W\u001a\u001a\u0012\u0016\u0012\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020S0@\u0012\u0004\u0012\u00020T0R0Q8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bU\u0010VR\u001a\u0010Z\u001a\b\u0012\u0004\u0012\u00020X0Q8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bY\u0010VR\u001b\u0010^\u001a\u00020[8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\\\u00104\u001a\u0004\b+\u0010]R\u001b\u0010b\u001a\u00020_8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b`\u00104\u001a\u0004\b'\u0010aR\u001b\u0010f\u001a\u00020c8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bd\u00104\u001a\u0004\b#\u0010e\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006n"}, d2 = {"Lsdk/pendo/io/s7/e;", "Lsdk/pendo/io/s7/a;", "Landroid/app/Activity;", "activity", "Lsdk/pendo/io/models/SessionData;", Constants.ScionAnalytics.MessageType.DATA_MESSAGE, "Lsdk/pendo/io/l7/p;", "config", "", "a", "(Landroid/app/Activity;Lsdk/pendo/io/models/SessionData;Lsdk/pendo/io/l7/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "c", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "e", "", "what", "Lkotlin/Function0;", "block", "o", "(Landroid/app/Activity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "b", "", "forceKeyframe", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroid/view/MotionEvent;", "motionEvent", "", "displayId", "d", "v", "Lsdk/pendo/io/l7/v;", "n", "t", "u", "Landroid/app/Application;", "p", "Landroid/app/Application;", "applicationContext", "Lsdk/pendo/io/Pendo$PendoOptions$Framework;", "q", "Lsdk/pendo/io/Pendo$PendoOptions$Framework;", Pendo.PendoOptions.FRAMEWORK, "Lsdk/pendo/io/p5/a;", "r", "Lsdk/pendo/io/p5/a;", "pendoComponents", "", "s", "J", "scanDebounceMs", "scanTimeoutMs", "Lsdk/pendo/io/v7/h;", "Lkotlin/Lazy;", "()Lsdk/pendo/io/v7/h;", "scanner", "Lkotlinx/coroutines/flow/MutableSharedFlow;", "Lkotlinx/coroutines/flow/MutableSharedFlow;", "onDrawEventFlow", "w", "onFocusChangedEventFlow", "Lkotlinx/coroutines/Job;", "x", "Lkotlinx/coroutines/Job;", "onFocusEventCollectionJob", "Ljava/lang/ref/WeakReference;", "y", "Ljava/lang/ref/WeakReference;", "currentActivityRef", "Ljava/util/concurrent/atomic/AtomicReference;", "", "Lsdk/pendo/io/w7/g1$a;", "z", "Ljava/util/concurrent/atomic/AtomicReference;", "currentVisibleRoots", "A", "I", "lastRootsSignature", "Lsdk/pendo/io/z6/e;", "B", "Lsdk/pendo/io/z6/e;", "displayLayout", "", "Lkotlin/Pair;", "Landroid/view/ViewGroup;", "Lsdk/pendo/io/s5/c;", "C", "Ljava/util/List;", "attachedTouchObservers", "Landroid/view/ViewTreeObserver;", "D", "attachedTreeObservers", "Landroid/view/ViewTreeObserver$OnWindowFocusChangeListener;", "E", "()Landroid/view/ViewTreeObserver$OnWindowFocusChangeListener;", "onWindowFocusChangeListener", "Landroid/view/ViewTreeObserver$OnDrawListener;", "F", "()Landroid/view/ViewTreeObserver$OnDrawListener;", "onDrawListener", "Lsdk/pendo/io/z6/d;", "G", "()Lsdk/pendo/io/z6/d;", "lifeCycleCallbacksListener", "apiKey", "baseUrl", "Lsdk/pendo/io/z6/b;", "dispatcherProvider", "<init>", "(Landroid/app/Application;Ljava/lang/String;Ljava/lang/String;Lsdk/pendo/io/Pendo$PendoOptions$Framework;Lsdk/pendo/io/p5/a;JJLsdk/pendo/io/z6/b;)V", "H", "pendoIO_release"}, k = 1, mv = {1, 9, 0})
public class e extends a {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    private int lastRootsSignature;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    private sdk.pendo.io.z6.e displayLayout;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    private final List<Pair<WeakReference<ViewGroup>, sdk.pendo.io.s5.c>> attachedTouchObservers;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    private final List<ViewTreeObserver> attachedTreeObservers;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    private final Lazy onWindowFocusChangeListener;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    private final Lazy onDrawListener;

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    private final Lazy lifeCycleCallbacksListener;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    private final Application applicationContext;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    private final Pendo.PendoOptions.Framework framework;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    private final sdk.pendo.io.p5.a pendoComponents;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    private final long scanDebounceMs;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    private final long scanTimeoutMs;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    private final Lazy scanner;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    private final MutableSharedFlow<Unit> onDrawEventFlow;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    private final MutableSharedFlow<Unit> onFocusChangedEventFlow;

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    private Job onFocusEventCollectionJob;

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    private WeakReference<Activity> currentActivityRef;

    /* JADX INFO: renamed from: z, reason: from kotlin metadata */
    private AtomicReference<List<g1.a>> currentVisibleRoots;

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, k = 3, mv = {1, 9, 0})
    @DebugMetadata(c = "sdk.pendo.io.sessionreplay.managers.SRNativeManager$addWindowsStatesListeners$2", f = "SRNativeManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class b extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int a;
        private /* synthetic */ Object b;

        @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroid/view/MotionEvent;", "it", "", "a", "(Landroid/view/MotionEvent;)V"}, k = 3, mv = {1, 9, 0})
        static final class a extends Lambda implements Function1<MotionEvent, Unit> {
            final /* synthetic */ e a;
            final /* synthetic */ int b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(e eVar, int i) {
                super(1);
                this.a = eVar;
                this.b = i;
            }

            public final void a(MotionEvent motionEvent) {
                this.a.a(motionEvent, this.b);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(MotionEvent motionEvent) {
                a(motionEvent);
                return Unit.INSTANCE;
            }
        }

        b(Continuation<? super b> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((b) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            b bVar = e.this.new b(continuation);
            bVar.b = obj;
            return bVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            ArrayList<View> arrayList;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            List list = (List) e.this.currentVisibleRoots.get();
            if (list != null) {
                arrayList = new ArrayList();
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    WeakReference<View> weakReference = ((g1.a) it.next()).a;
                    View view = weakReference != null ? weakReference.get() : null;
                    if (view != null) {
                        arrayList.add(view);
                    }
                }
            } else {
                arrayList = null;
            }
            if (arrayList == null || arrayList.isEmpty()) {
                PendoLogger.d("SRManager", "addWindowsStatesListeners -> no visible roots found");
            } else {
                e eVar = e.this;
                for (View view2 : arrayList) {
                    ViewGroup viewGroup = view2 instanceof ViewGroup ? (ViewGroup) view2 : null;
                    if (viewGroup == null) {
                        PendoLogger.d("SRManager", "addWindowsStatesListeners -> window decorView is null");
                    } else {
                        ViewTreeObserver viewTreeObserver = viewGroup.getViewTreeObserver();
                        if (viewTreeObserver.isAlive()) {
                            viewTreeObserver.addOnDrawListener(eVar.q());
                            viewTreeObserver.addOnWindowFocusChangeListener(eVar.r());
                            List list2 = eVar.attachedTreeObservers;
                            Intrinsics.checkNotNull(viewTreeObserver);
                            list2.add(viewTreeObserver);
                        }
                    }
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                e eVar2 = e.this;
                for (View view3 : arrayList) {
                    ViewGroup viewGroup2 = view3 instanceof ViewGroup ? (ViewGroup) view3 : null;
                    if (viewGroup2 != null) {
                        Display display = viewGroup2.getDisplay();
                        linkedHashMap.put(Boxing.boxInt(display != null ? display.getDisplayId() : eVar2.getDisplayData().getDisplayId()), viewGroup2);
                    }
                }
                e eVar3 = e.this;
                for (Map.Entry entry : linkedHashMap.entrySet()) {
                    int iIntValue = ((Number) entry.getKey()).intValue();
                    ViewGroup viewGroup3 = (ViewGroup) entry.getValue();
                    try {
                        PendoLogger.d("SRManager", "addWindowsStatesListeners add touch observer to decorView: " + viewGroup3 + " (display " + iIntValue + ")");
                        sdk.pendo.io.v7.d dVar = new sdk.pendo.io.v7.d(new a(eVar3, iIntValue));
                        eVar3.attachedTouchObservers.add(TuplesKt.to(new WeakReference(viewGroup3), dVar));
                        sdk.pendo.io.s5.a.a.a(viewGroup3, dVar);
                    } catch (Exception e) {
                        PendoLogger.d("SRManager", "addWindowsStatesListeners error: " + e);
                    }
                }
                e.this.t();
            }
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "sdk.pendo.io.sessionreplay.managers.SRNativeManager", f = "SRNativeManager.kt", i = {0, 0, 1}, l = {332, 343}, m = "createLayoutChangesListeners", n = {"this", "activity", "this"}, s = {"L$0", "L$1", "L$0"})
    static final class c extends ContinuationImpl {
        Object a;
        Object b;
        /* synthetic */ Object c;
        int e;

        c(Continuation<? super c> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.c = obj;
            this.e |= Integer.MIN_VALUE;
            return e.this.a((Activity) null, this);
        }
    }

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, k = 3, mv = {1, 9, 0})
    @DebugMetadata(c = "sdk.pendo.io.sessionreplay.managers.SRNativeManager$createLayoutChangesListeners$2", f = "SRNativeManager.kt", i = {}, l = {348}, m = "invokeSuspend", n = {}, s = {})
    static final class d extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int a;

        @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, k = 3, mv = {1, 9, 0})
        @DebugMetadata(c = "sdk.pendo.io.sessionreplay.managers.SRNativeManager$createLayoutChangesListeners$2$1", f = "SRNativeManager.kt", i = {}, l = {351}, m = "invokeSuspend", n = {}, s = {})
        static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            int a;
            final /* synthetic */ e b;

            /* JADX INFO: renamed from: sdk.pendo.io.s7.e$d$a$a, reason: collision with other inner class name */
            @Metadata(d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"", "it", "a", "(Lkotlin/Unit;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;"}, k = 3, mv = {1, 9, 0})
            static final class C0357a<T> implements FlowCollector {
                final /* synthetic */ e a;

                /* JADX INFO: renamed from: sdk.pendo.io.s7.e$d$a$a$a, reason: collision with other inner class name */
                @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
                @DebugMetadata(c = "sdk.pendo.io.sessionreplay.managers.SRNativeManager$createLayoutChangesListeners$2$1$1", f = "SRNativeManager.kt", i = {}, l = {353}, m = "emit", n = {}, s = {})
                static final class C0358a extends ContinuationImpl {
                    /* synthetic */ Object a;
                    final /* synthetic */ C0357a<T> b;
                    int c;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    C0358a(C0357a<? super T> c0357a, Continuation<? super C0358a> continuation) {
                        super(continuation);
                        this.b = c0357a;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.a = obj;
                        this.c |= Integer.MIN_VALUE;
                        return this.b.emit(null, this);
                    }
                }

                C0357a(e eVar) {
                    this.a = eVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // kotlinx.coroutines.flow.FlowCollector
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final Object emit(Unit unit, Continuation<? super Unit> continuation) {
                    C0358a c0358a;
                    if (continuation instanceof C0358a) {
                        c0358a = (C0358a) continuation;
                        int i = c0358a.c;
                        if ((i & Integer.MIN_VALUE) != 0) {
                            c0358a.c = i - Integer.MIN_VALUE;
                        } else {
                            c0358a = new C0358a(this, continuation);
                        }
                    } else {
                        c0358a = new C0358a(this, continuation);
                    }
                    Object obj = c0358a.a;
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i2 = c0358a.c;
                    try {
                        if (i2 == 0) {
                            ResultKt.throwOnFailure(obj);
                            e eVar = this.a;
                            c0358a.c = 1;
                            if (eVar.b(c0358a) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        } else {
                            if (i2 != 1) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            ResultKt.throwOnFailure(obj);
                        }
                    } catch (CancellationException e) {
                        throw e;
                    } catch (Exception e2) {
                        PendoLogger.e("SRManager", "handleOnDrawEvent: " + e2, e2);
                    }
                    return Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(e eVar, Continuation<? super a> continuation) {
                super(2, continuation);
                this.b = eVar;
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.b, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.a;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    Flow flowA = z.a(this.b.onDrawEventFlow, this.b.scanDebounceMs, this.b.scanTimeoutMs);
                    C0357a c0357a = new C0357a(this.b);
                    this.a = 1;
                    if (flowA.collect(c0357a, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Unit.INSTANCE;
            }
        }

        d(Continuation<? super d> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((d) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return e.this.new d(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.a;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                CoroutineDispatcher coroutineDispatcherC = e.this.getDispatcherProvider().c();
                a aVar = new a(e.this, null);
                this.a = 1;
                if (BuildersKt.withContext(coroutineDispatcherC, aVar, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: sdk.pendo.io.s7.e$e, reason: collision with other inner class name */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, k = 3, mv = {1, 9, 0})
    @DebugMetadata(c = "sdk.pendo.io.sessionreplay.managers.SRNativeManager$createLayoutChangesListeners$3", f = "SRNativeManager.kt", i = {}, l = {366}, m = "invokeSuspend", n = {}, s = {})
    static final class C0359e extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int a;

        /* JADX INFO: renamed from: sdk.pendo.io.s7.e$e$a */
        @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, k = 3, mv = {1, 9, 0})
        @DebugMetadata(c = "sdk.pendo.io.sessionreplay.managers.SRNativeManager$createLayoutChangesListeners$3$1", f = "SRNativeManager.kt", i = {}, l = {369}, m = "invokeSuspend", n = {}, s = {})
        static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            int a;
            final /* synthetic */ e b;

            /* JADX INFO: renamed from: sdk.pendo.io.s7.e$e$a$a, reason: collision with other inner class name */
            @Metadata(d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"", "it", "a", "(Lkotlin/Unit;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;"}, k = 3, mv = {1, 9, 0})
            static final class C0360a<T> implements FlowCollector {
                final /* synthetic */ e a;

                /* JADX INFO: renamed from: sdk.pendo.io.s7.e$e$a$a$a, reason: collision with other inner class name */
                @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
                @DebugMetadata(c = "sdk.pendo.io.sessionreplay.managers.SRNativeManager$createLayoutChangesListeners$3$1$1", f = "SRNativeManager.kt", i = {}, l = {371}, m = "emit", n = {}, s = {})
                static final class C0361a extends ContinuationImpl {
                    /* synthetic */ Object a;
                    final /* synthetic */ C0360a<T> b;
                    int c;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    C0361a(C0360a<? super T> c0360a, Continuation<? super C0361a> continuation) {
                        super(continuation);
                        this.b = c0360a;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.a = obj;
                        this.c |= Integer.MIN_VALUE;
                        return this.b.emit(null, this);
                    }
                }

                C0360a(e eVar) {
                    this.a = eVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // kotlinx.coroutines.flow.FlowCollector
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final Object emit(Unit unit, Continuation<? super Unit> continuation) {
                    C0361a c0361a;
                    if (continuation instanceof C0361a) {
                        c0361a = (C0361a) continuation;
                        int i = c0361a.c;
                        if ((i & Integer.MIN_VALUE) != 0) {
                            c0361a.c = i - Integer.MIN_VALUE;
                        } else {
                            c0361a = new C0361a(this, continuation);
                        }
                    } else {
                        c0361a = new C0361a(this, continuation);
                    }
                    Object obj = c0361a.a;
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i2 = c0361a.c;
                    try {
                        if (i2 == 0) {
                            ResultKt.throwOnFailure(obj);
                            e eVar = this.a;
                            c0361a.c = 1;
                            if (eVar.c(c0361a) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        } else {
                            if (i2 != 1) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            ResultKt.throwOnFailure(obj);
                        }
                    } catch (CancellationException e) {
                        throw e;
                    } catch (Exception e2) {
                        PendoLogger.e("SRManager", "handleOnFocusChangedEvent: " + e2, e2);
                    }
                    return Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(e eVar, Continuation<? super a> continuation) {
                super(2, continuation);
                this.b = eVar;
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.b, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.a;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    Flow flowA = z.a(this.b.onFocusChangedEventFlow, 50L, 150L);
                    C0360a c0360a = new C0360a(this.b);
                    this.a = 1;
                    if (flowA.collect(c0360a, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Unit.INSTANCE;
            }
        }

        C0359e(Continuation<? super C0359e> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C0359e) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return e.this.new C0359e(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.a;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                CoroutineDispatcher coroutineDispatcherC = e.this.getDispatcherProvider().c();
                a aVar = new a(e.this, null);
                this.a = 1;
                if (BuildersKt.withContext(coroutineDispatcherC, aVar, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "a", "()V"}, k = 3, mv = {1, 9, 0})
    static final class f extends Lambda implements Function0<Unit> {
        final /* synthetic */ ViewTreeObserver a;
        final /* synthetic */ e b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(ViewTreeObserver viewTreeObserver, e eVar) {
            super(0);
            this.a = viewTreeObserver;
            this.b = eVar;
        }

        public final void a() {
            if (this.a.isAlive()) {
                this.a.removeOnDrawListener(this.b.q());
                this.a.removeOnWindowFocusChangeListener(this.b.r());
            }
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            a();
            return Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "a", "()V"}, k = 3, mv = {1, 9, 0})
    static final class g extends Lambda implements Function0<Unit> {
        final /* synthetic */ WeakReference<ViewGroup> a;
        final /* synthetic */ sdk.pendo.io.s5.c b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        g(WeakReference<ViewGroup> weakReference, sdk.pendo.io.s5.c cVar) {
            super(0);
            this.a = weakReference;
            this.b = cVar;
        }

        public final void a() {
            ViewGroup viewGroup = this.a.get();
            if (viewGroup != null) {
                sdk.pendo.io.s5.a.a.b(viewGroup, this.b);
            }
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            a();
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "sdk.pendo.io.sessionreplay.managers.SRNativeManager", f = "SRNativeManager.kt", i = {0, 0, 1}, l = {674, 385}, m = "handleOnDrawEvent", n = {"this", "$this$withLock_u24default$iv", "$this$withLock_u24default$iv"}, s = {"L$0", "L$1", "L$0"})
    static final class h extends ContinuationImpl {
        Object a;
        Object b;
        /* synthetic */ Object c;
        int e;

        h(Continuation<? super h> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.c = obj;
            this.e |= Integer.MIN_VALUE;
            return e.this.b(this);
        }
    }

    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "sdk.pendo.io.sessionreplay.managers.SRNativeManager", f = "SRNativeManager.kt", i = {0, 0, 1, 1, 2}, l = {674, 498, TypedValues.PositionType.TYPE_PERCENT_HEIGHT}, m = "handleOnFocusChangedEvent", n = {"this", "$this$withLock_u24default$iv", "this", "$this$withLock_u24default$iv", "$this$withLock_u24default$iv"}, s = {"L$0", "L$1", "L$0", "L$1", "L$0"})
    static final class i extends ContinuationImpl {
        Object a;
        Object b;
        /* synthetic */ Object c;
        int e;

        i(Continuation<? super i> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.c = obj;
            this.e |= Integer.MIN_VALUE;
            return e.this.c(this);
        }
    }

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, k = 3, mv = {1, 9, 0})
    @DebugMetadata(c = "sdk.pendo.io.sessionreplay.managers.SRNativeManager$handleTouchEvent$1", f = "SRNativeManager.kt", i = {0, 1}, l = {674, 461}, m = "invokeSuspend", n = {"$this$withLock_u24default$iv", "$this$withLock_u24default$iv"}, s = {"L$0", "L$0"})
    static final class j extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        Object a;
        Object b;
        Object c;
        long d;
        long e;
        int f;
        float g;
        float h;
        int i;
        final /* synthetic */ c0 k;
        final /* synthetic */ long l;
        final /* synthetic */ int m;
        final /* synthetic */ long n;
        final /* synthetic */ float o;
        final /* synthetic */ float p;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        j(c0 c0Var, long j, int i, long j2, float f, float f2, Continuation<? super j> continuation) {
            super(2, continuation);
            this.k = c0Var;
            this.l = j;
            this.m = i;
            this.n = j2;
            this.o = f;
            this.p = f2;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((j) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return e.this.new j(this.k, this.l, this.m, this.n, this.o, this.p, continuation);
        }

        /* JADX WARN: Code duplicated, block: B:40:0x013f A[Catch: all -> 0x014a, TryCatch #2 {all -> 0x014a, blocks: (B:38:0x00ef, B:40:0x013f, B:41:0x0142), top: B:51:0x00ef }] */
        /* JADX WARN: Code restructure failed: missing block: B:29:0x00c6, code lost:
        
            if (r10.a(true, (kotlin.coroutines.Continuation<? super kotlin.Unit>) r18) == r2) goto L30;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r19) throws java.lang.Throwable {
            /*
                Method dump skipped, instruction units count: 339
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: sdk.pendo.io.s7.e.j.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    @Metadata(d1 = {"\u0000\u0007\n\u0002\b\u0003*\u0001\u0000\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"sdk/pendo/io/s7/e$k$a", "a", "()Lsdk/pendo/io/s7/e$k$a;"}, k = 3, mv = {1, 9, 0})
    static final class k extends Lambda implements Function0<a> {

        @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\b"}, d2 = {"sdk/pendo/io/s7/e$k$a", "Lsdk/pendo/io/z6/d;", "Landroid/app/Activity;", "activity", "", "onActivityResumed", "onActivityPaused", "onActivityDestroyed", "pendoIO_release"}, k = 1, mv = {1, 9, 0})
        public static final class a extends sdk.pendo.io.z6.d {
            final /* synthetic */ e a;

            /* JADX INFO: renamed from: sdk.pendo.io.s7.e$k$a$a, reason: collision with other inner class name */
            @Metadata(d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "a", "()V"}, k = 3, mv = {1, 9, 0})
            static final class C0362a extends Lambda implements Function0<Unit> {
                final /* synthetic */ e a;
                final /* synthetic */ Activity b;
                final /* synthetic */ a c;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                C0362a(e eVar, Activity activity, a aVar) {
                    super(0);
                    this.a = eVar;
                    this.b = activity;
                    this.c = aVar;
                }

                public final void a() {
                    WeakReference weakReference = this.a.currentActivityRef;
                    Activity activity = weakReference != null ? (Activity) weakReference.get() : null;
                    Activity activity2 = this.b;
                    if (activity != activity2) {
                        e eVar = this.a;
                        Window window = activity2.getWindow();
                        View viewPeekDecorView = window != null ? window.peekDecorView() : null;
                        if (viewPeekDecorView == null) {
                            return;
                        }
                        Intrinsics.checkNotNull(viewPeekDecorView);
                        List list = eVar.attachedTouchObservers;
                        if ((list instanceof Collection) && list.isEmpty()) {
                            return;
                        }
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            if (((WeakReference) ((Pair) it.next()).component1()).get() == viewPeekDecorView) {
                            }
                        }
                        return;
                    }
                    PendoLogger.i("SRManager", "onActivityDestroyed: dropping listeners for " + this.b);
                    try {
                        this.a.o();
                    } finally {
                        this.a.currentActivityRef = null;
                        this.a.lastRootsSignature = 0;
                    }
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    a();
                    return Unit.INSTANCE;
                }
            }

            @Metadata(d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "a", "()V"}, k = 3, mv = {1, 9, 0})
            static final class b extends Lambda implements Function0<Unit> {
                final /* synthetic */ e a;
                final /* synthetic */ Activity b;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                b(e eVar, Activity activity) {
                    super(0);
                    this.a = eVar;
                    this.b = activity;
                }

                public final void a() {
                    try {
                        WeakReference weakReference = this.a.currentActivityRef;
                        if ((weakReference != null ? (Activity) weakReference.get() : null) == this.b) {
                            try {
                                this.a.o();
                                this.a.currentActivityRef = null;
                                this.a.lastRootsSignature = 0;
                            } catch (Throwable th) {
                                this.a.currentActivityRef = null;
                                this.a.lastRootsSignature = 0;
                                throw th;
                            }
                        }
                        this.a.c();
                    } catch (Throwable th2) {
                        this.a.c();
                        throw th2;
                    }
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    a();
                    return Unit.INSTANCE;
                }
            }

            @Metadata(d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "a", "()V"}, k = 3, mv = {1, 9, 0})
            static final class c extends Lambda implements Function0<Unit> {
                final /* synthetic */ Activity a;
                final /* synthetic */ e b;

                /* JADX INFO: renamed from: sdk.pendo.io.s7.e$k$a$c$a, reason: collision with other inner class name */
                @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0006"}, d2 = {"sdk/pendo/io/s7/e$k$a$c$a", "Landroid/view/ViewTreeObserver$OnWindowFocusChangeListener;", "", "hasFocus", "", "onWindowFocusChanged", "pendoIO_release"}, k = 1, mv = {1, 9, 0})
                public static final class ViewTreeObserverOnWindowFocusChangeListenerC0363a implements ViewTreeObserver.OnWindowFocusChangeListener {
                    final /* synthetic */ Activity a;
                    final /* synthetic */ e b;

                    /* JADX INFO: renamed from: sdk.pendo.io.s7.e$k$a$c$a$a, reason: collision with other inner class name */
                    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, k = 3, mv = {1, 9, 0})
                    @DebugMetadata(c = "sdk.pendo.io.sessionreplay.managers.SRNativeManager$lifeCycleCallbacksListener$2$1$onActivityResumed$1$1$onWindowFocusChanged$2", f = "SRNativeManager.kt", i = {}, l = {218}, m = "invokeSuspend", n = {}, s = {})
                    static final class C0364a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                        int a;
                        final /* synthetic */ e b;
                        final /* synthetic */ Activity c;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        C0364a(e eVar, Activity activity, Continuation<? super C0364a> continuation) {
                            super(2, continuation);
                            this.b = eVar;
                            this.c = activity;
                        }

                        @Override // kotlin.jvm.functions.Function2
                        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                            return ((C0364a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                            return new C0364a(this.b, this.c, continuation);
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Object invokeSuspend(Object obj) {
                            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                            int i = this.a;
                            if (i == 0) {
                                ResultKt.throwOnFailure(obj);
                                e eVar = this.b;
                                Activity activity = this.c;
                                this.a = 1;
                                if (eVar.a(activity, this) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                            } else {
                                if (i != 1) {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                                ResultKt.throwOnFailure(obj);
                            }
                            return Unit.INSTANCE;
                        }
                    }

                    ViewTreeObserverOnWindowFocusChangeListenerC0363a(Activity activity, e eVar) {
                        this.a = activity;
                        this.b = eVar;
                    }

                    @Override // android.view.ViewTreeObserver.OnWindowFocusChangeListener
                    public void onWindowFocusChanged(boolean hasFocus) {
                        if (hasFocus) {
                            ViewTreeObserver viewTreeObserver = this.a.getWindow().getDecorView().getViewTreeObserver();
                            if (viewTreeObserver != null) {
                                if (!viewTreeObserver.isAlive()) {
                                    viewTreeObserver = null;
                                }
                                if (viewTreeObserver != null) {
                                    viewTreeObserver.removeOnWindowFocusChangeListener(this);
                                }
                            }
                            z.a(this.b.getCoroutineScope(), this.b.getSrMutex(), "SRNativeManager.onWindowFocusChanged", null, null, new C0364a(this.b, this.a, null), 12, null);
                        }
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                c(Activity activity, e eVar) {
                    super(0);
                    this.a = activity;
                    this.b = eVar;
                }

                public final void a() {
                    PendoLogger.i("SRManager", "onActivityResumed: " + this.a);
                    ViewTreeObserver viewTreeObserver = this.a.getWindow().getDecorView().getViewTreeObserver();
                    if (viewTreeObserver != null && viewTreeObserver.isAlive()) {
                        viewTreeObserver.addOnWindowFocusChangeListener(new ViewTreeObserverOnWindowFocusChangeListenerC0363a(this.a, this.b));
                    }
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    a();
                    return Unit.INSTANCE;
                }
            }

            a(e eVar) {
                this.a = eVar;
            }

            @Override // sdk.pendo.io.z6.d, android.app.Application.ActivityLifecycleCallbacks
            public void onActivityDestroyed(Activity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                this.a.a("onActivityDestroyed", new C0362a(this.a, activity, this));
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityPaused(Activity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                PendoLogger.i("SRManager", "onActivityPaused: " + activity);
                this.a.a("onActivityPaused", new b(this.a, activity));
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityResumed(Activity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                this.a.a("onActivityResumed", new c(activity, this.a));
            }
        }

        k() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final a invoke() {
            return new a(e.this);
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Landroid/view/ViewTreeObserver$OnDrawListener;", "a", "()Landroid/view/ViewTreeObserver$OnDrawListener;"}, k = 3, mv = {1, 9, 0})
    static final class l extends Lambda implements Function0<ViewTreeObserver.OnDrawListener> {
        l() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final ViewTreeObserver.OnDrawListener invoke() {
            final e eVar = e.this;
            return new ViewTreeObserver.OnDrawListener() { // from class: sdk.pendo.io.s7.e$l$$ExternalSyntheticLambda0
                @Override // android.view.ViewTreeObserver.OnDrawListener
                public final void onDraw() {
                    e.l.a(eVar);
                }
            };
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void a(e this$0) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            this$0.t();
        }
    }

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, k = 3, mv = {1, 9, 0})
    @DebugMetadata(c = "sdk.pendo.io.sessionreplay.managers.SRNativeManager$onStopSession$1", f = "SRNativeManager.kt", i = {}, l = {305}, m = "invokeSuspend", n = {}, s = {})
    static final class m extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int a;

        m(Continuation<? super m> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((m) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return e.this.new m(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Activity activity;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.a;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                if (e.this.getRecordingsManager() == null) {
                    return Unit.INSTANCE;
                }
                WeakReference weakReference = e.this.currentActivityRef;
                Activity activity2 = weakReference != null ? (Activity) weakReference.get() : null;
                sdk.pendo.io.t7.c recordingsManager = e.this.getRecordingsManager();
                PendoLogger.i("SRManager", "onStopSession -> " + activity2 + " visitor:" + (recordingsManager != null ? recordingsManager.getSessionVisitorId() : null));
                e.this.applicationContext.unregisterActivityLifecycleCallbacks(e.this.p());
                WeakReference weakReference2 = e.this.currentActivityRef;
                if (weakReference2 != null && (activity = (Activity) weakReference2.get()) != null) {
                    e eVar = e.this;
                    this.a = 1;
                    if (eVar.b(activity, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            e.this.s().b();
            e.this.a((sdk.pendo.io.l7.p) null);
            e.this.a((sdk.pendo.io.l7.m) null);
            sdk.pendo.io.t7.c recordingsManager2 = e.this.getRecordingsManager();
            if (recordingsManager2 != null) {
                recordingsManager2.a();
            }
            e.this.a((sdk.pendo.io.t7.c) null);
            return Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Landroid/view/ViewTreeObserver$OnWindowFocusChangeListener;", "a", "()Landroid/view/ViewTreeObserver$OnWindowFocusChangeListener;"}, k = 3, mv = {1, 9, 0})
    static final class n extends Lambda implements Function0<ViewTreeObserver.OnWindowFocusChangeListener> {
        n() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final ViewTreeObserver.OnWindowFocusChangeListener invoke() {
            final e eVar = e.this;
            return new ViewTreeObserver.OnWindowFocusChangeListener() { // from class: sdk.pendo.io.s7.e$n$$ExternalSyntheticLambda0
                @Override // android.view.ViewTreeObserver.OnWindowFocusChangeListener
                public final void onWindowFocusChanged(boolean z) {
                    e.n.a(eVar, z);
                }
            };
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void a(e this$0, boolean z) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            this$0.u();
        }
    }

    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "sdk.pendo.io.sessionreplay.managers.SRNativeManager", f = "SRNativeManager.kt", i = {0}, l = {534, 535}, m = "refreshVisibleRootsIfChanged", n = {"this"}, s = {"L$0"})
    static final class o extends ContinuationImpl {
        Object a;
        /* synthetic */ Object b;
        int d;

        o(Continuation<? super o> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.b = obj;
            this.d |= Integer.MIN_VALUE;
            return e.this.d(this);
        }
    }

    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "sdk.pendo.io.sessionreplay.managers.SRNativeManager", f = "SRNativeManager.kt", i = {0}, l = {592}, m = "removeLayoutChangesListeners", n = {"this"}, s = {"L$0"})
    static final class p extends ContinuationImpl {
        Object a;
        /* synthetic */ Object b;
        int d;

        p(Continuation<? super p> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.b = obj;
            this.d |= Integer.MIN_VALUE;
            return e.this.b((Activity) null, this);
        }
    }

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, k = 3, mv = {1, 9, 0})
    @DebugMetadata(c = "sdk.pendo.io.sessionreplay.managers.SRNativeManager$removeWindowsStatesListeners$2", f = "SRNativeManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class q extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int a;

        q(Continuation<? super q> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((q) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return e.this.new q(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            e.this.o();
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "sdk.pendo.io.sessionreplay.managers.SRNativeManager", f = "SRNativeManager.kt", i = {0, 0, 0, 1, 1, 1}, l = {397, HttpStatusCodes.RequestTimeout}, m = "scanAndRecordLayoutLocked", n = {"this", "facade", "forceKeyframe", "this", "compositeDisplayData", "forceKeyframe"}, s = {"L$0", "L$1", "Z$0", "L$0", "L$1", "Z$0"})
    static final class r extends ContinuationImpl {
        Object a;
        Object b;
        boolean c;
        /* synthetic */ Object d;
        int f;

        r(Continuation<? super r> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.d = obj;
            this.f |= Integer.MIN_VALUE;
            return e.this.a(false, (Continuation<? super Unit>) this);
        }
    }

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "Lsdk/pendo/io/n7/w;", "<anonymous>"}, k = 3, mv = {1, 9, 0})
    @DebugMetadata(c = "sdk.pendo.io.sessionreplay.managers.SRNativeManager$scanAndRecordLayoutLocked$2$childNodes$1", f = "SRNativeManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class s extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends w>>, Object> {
        int a;
        final /* synthetic */ List<g1.a> c;
        final /* synthetic */ sdk.pendo.io.l7.m d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        s(List<? extends g1.a> list, sdk.pendo.io.l7.m mVar, Continuation<? super s> continuation) {
            super(2, continuation);
            this.c = list;
            this.d = mVar;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends w>> continuation) {
            return ((s) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return e.this.new s(this.c, this.d, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return e.this.s().a(this.c, this.d, e.this.getDisplayData(), e.this.displayLayout);
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lsdk/pendo/io/c3/a;", "a", "()Lsdk/pendo/io/c3/a;"}, k = 3, mv = {1, 9, 0})
    static final class t extends Lambda implements Function0<sdk.pendo.io.c3.a> {
        t() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final sdk.pendo.io.c3.a invoke() {
            return sdk.pendo.io.c3.b.a(e.this.framework);
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0002\u0010\u0000\n\u0002\b\u0004\u0010\u0004\u001a\u00028\u0000\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"", "T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, k = 3, mv = {1, 9, 0})
    public static final class u extends Lambda implements Function0<sdk.pendo.io.v7.h> {
        final /* synthetic */ sdk.pendo.io.v2.a a;
        final /* synthetic */ sdk.pendo.io.d3.a b;
        final /* synthetic */ Function0 c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public u(sdk.pendo.io.v2.a aVar, sdk.pendo.io.d3.a aVar2, Function0 function0) {
            super(0);
            this.a = aVar;
            this.b = aVar2;
            this.c = function0;
        }

        /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.Object, sdk.pendo.io.v7.h] */
        @Override // kotlin.jvm.functions.Function0
        public final sdk.pendo.io.v7.h invoke() {
            sdk.pendo.io.v2.a aVar = this.a;
            return (aVar instanceof sdk.pendo.io.v2.b ? ((sdk.pendo.io.v2.b) aVar).getScope() : aVar.getKoin().getScopeRegistry().getRootScope()).b(Reflection.getOrCreateKotlinClass(sdk.pendo.io.v7.h.class), this.b, this.c);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(Application applicationContext, String apiKey, String baseUrl, Pendo.PendoOptions.Framework framework, sdk.pendo.io.p5.a pendoComponents, long j2, long j3, sdk.pendo.io.z6.b dispatcherProvider) {
        super(apiKey, baseUrl, dispatcherProvider);
        Intrinsics.checkNotNullParameter(applicationContext, "applicationContext");
        Intrinsics.checkNotNullParameter(apiKey, "apiKey");
        Intrinsics.checkNotNullParameter(baseUrl, "baseUrl");
        Intrinsics.checkNotNullParameter(framework, "framework");
        Intrinsics.checkNotNullParameter(pendoComponents, "pendoComponents");
        Intrinsics.checkNotNullParameter(dispatcherProvider, "dispatcherProvider");
        this.applicationContext = applicationContext;
        this.framework = framework;
        this.pendoComponents = pendoComponents;
        this.scanDebounceMs = j2;
        this.scanTimeoutMs = j3;
        this.scanner = LazyKt.lazy(sdk.pendo.io.i3.b.a.a(), (Function0) new u(this, null, new t()));
        this.onDrawEventFlow = SharedFlowKt.MutableSharedFlow$default(0, 1, null, 5, null);
        this.onFocusChangedEventFlow = SharedFlowKt.MutableSharedFlow$default(0, 1, null, 5, null);
        this.currentVisibleRoots = new AtomicReference<>(null);
        this.displayLayout = sdk.pendo.io.z6.e.INSTANCE.a(CollectionsKt.emptyList(), getDisplayData().getDisplayId(), getDisplayData().getWidth(), getDisplayData().getTopInset());
        this.attachedTouchObservers = new ArrayList();
        this.attachedTreeObservers = new ArrayList();
        this.onWindowFocusChangeListener = LazyKt.lazy(new n());
        this.onDrawListener = LazyKt.lazy(new l());
        this.lifeCycleCallbacksListener = LazyKt.lazy(new k());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void t() {
        this.onDrawEventFlow.tryEmit(Unit.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void u() {
        this.onFocusChangedEventFlow.tryEmit(Unit.INSTANCE);
    }

    private final void v() {
        sdk.pendo.io.z6.e.Companion companion = sdk.pendo.io.z6.e.INSTANCE;
        List<g1.a> listEmptyList = this.currentVisibleRoots.get();
        if (listEmptyList == null) {
            listEmptyList = CollectionsKt.emptyList();
        }
        this.displayLayout = companion.a(listEmptyList, getDisplayData().getDisplayId(), getDisplayData().getWidth(), getDisplayData().getTopInset());
    }

    public /* synthetic */ e(Application application, String str, String str2, Pendo.PendoOptions.Framework framework, sdk.pendo.io.p5.a aVar, long j2, long j3, sdk.pendo.io.z6.b bVar, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(application, str, str2, (i2 & 8) != 0 ? Pendo.PendoOptions.Framework.NATIVE : framework, aVar, (i2 & 32) != 0 ? x.a.h() : j2, (i2 & 64) != 0 ? x.a.i() : j3, (i2 & 128) != 0 ? sdk.pendo.io.z6.a.a : bVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x00fe, code lost:
    
        if (r8.a(r0) == r1) goto L62;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object d(kotlin.coroutines.Continuation<? super kotlin.Unit> r9) {
        /*
            Method dump skipped, instruction units count: 266
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: sdk.pendo.io.s7.e.d(kotlin.coroutines.Continuation):java.lang.Object");
    }

    private final Object e(Continuation<? super Unit> continuation) {
        Object objWithContext = BuildersKt.withContext(getDispatcherProvider().b(), new q(null), continuation);
        return objWithContext == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }

    private final v n() {
        if (!this.displayLayout.b()) {
            return getDisplayData();
        }
        return v.a(getDisplayData(), this.displayLayout.getExtraWidth() + getDisplayData().getWidth(), Math.max(getDisplayData().getHeight(), this.displayLayout.c()), 0, 0, 0, 0, 0, 124, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void o() {
        PendoLogger.d("SRManager", "detachWindowListeners tree observers: " + this.attachedTreeObservers.size() + ", touch observers: " + this.attachedTouchObservers.size());
        try {
            Iterator<T> it = this.attachedTreeObservers.iterator();
            while (it.hasNext()) {
                a("detachWindowListeners tree observer", new f((ViewTreeObserver) it.next(), this));
            }
            Iterator<T> it2 = this.attachedTouchObservers.iterator();
            while (it2.hasNext()) {
                Pair pair = (Pair) it2.next();
                a("detachWindowListeners touch observer", new g((WeakReference) pair.component1(), (sdk.pendo.io.s5.c) pair.component2()));
            }
        } finally {
            this.attachedTouchObservers.clear();
            this.attachedTreeObservers.clear();
            s().b();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final sdk.pendo.io.z6.d p() {
        return (sdk.pendo.io.z6.d) this.lifeCycleCallbacksListener.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ViewTreeObserver.OnDrawListener q() {
        return (ViewTreeObserver.OnDrawListener) this.onDrawListener.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ViewTreeObserver.OnWindowFocusChangeListener r() {
        return (ViewTreeObserver.OnWindowFocusChangeListener) this.onWindowFocusChangeListener.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final sdk.pendo.io.v7.h s() {
        return (sdk.pendo.io.v7.h) this.scanner.getValue();
    }

    @Override // sdk.pendo.io.s7.a
    protected void c() {
        super.c();
        this.onFocusEventCollectionJob = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(Continuation<? super Unit> continuation) throws Throwable {
        h hVar;
        Mutex srMutex;
        Mutex mutex;
        if (continuation instanceof h) {
            hVar = (h) continuation;
            int i2 = hVar.e;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                hVar.e = i2 - Integer.MIN_VALUE;
            } else {
                hVar = new h(continuation);
            }
        } else {
            hVar = new h(continuation);
        }
        Object obj = hVar.c;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = hVar.e;
        try {
            if (i3 == 0) {
                ResultKt.throwOnFailure(obj);
                srMutex = getSrMutex();
                hVar.a = this;
                hVar.b = srMutex;
                hVar.e = 1;
                if (srMutex.lock(null, hVar) != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i3 != 1) {
                if (i3 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                mutex = (Mutex) hVar.a;
                try {
                    ResultKt.throwOnFailure(obj);
                    Unit unit = Unit.INSTANCE;
                    mutex.unlock(null);
                    return Unit.INSTANCE;
                } catch (Throwable th) {
                    srMutex = mutex;
                    th = th;
                    srMutex.unlock(null);
                    throw th;
                }
            }
            Mutex mutex2 = (Mutex) hVar.b;
            e eVar = (e) hVar.a;
            ResultKt.throwOnFailure(obj);
            srMutex = mutex2;
            this = eVar;
            hVar.a = srMutex;
            hVar.b = null;
            hVar.e = 2;
            if (this.a(false, (Continuation<? super Unit>) hVar) != coroutine_suspended) {
                mutex = srMutex;
                Unit unit2 = Unit.INSTANCE;
                mutex.unlock(null);
                return Unit.INSTANCE;
            }
            return coroutine_suspended;
        } catch (Throwable th2) {
            th = th2;
            srMutex.unlock(null);
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:39:0x009f A[Catch: all -> 0x004d, TryCatch #1 {all -> 0x004d, blocks: (B:14:0x0034, B:48:0x00de, B:19:0x0049, B:37:0x009b, B:39:0x009f, B:41:0x00a7, B:43:0x00b4, B:45:0x00be), top: B:56:0x0028 }] */
    /* JADX WARN: Code duplicated, block: B:40:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:43:0x00b4 A[Catch: all -> 0x004d, TryCatch #1 {all -> 0x004d, blocks: (B:14:0x0034, B:48:0x00de, B:19:0x0049, B:37:0x009b, B:39:0x009f, B:41:0x00a7, B:43:0x00b4, B:45:0x00be), top: B:56:0x0028 }] */
    /* JADX WARN: Code duplicated, block: B:44:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00db, code lost:
    
        if (r3.a(r1) == r2) goto L47;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0, types: [java.lang.Object, sdk.pendo.io.s7.a, sdk.pendo.io.s7.e] */
    /* JADX WARN: Type inference failed for: r10v1 */
    /* JADX WARN: Type inference failed for: r10v11, types: [kotlinx.coroutines.sync.Mutex] */
    /* JADX WARN: Type inference failed for: r10v15 */
    /* JADX WARN: Type inference failed for: r10v2, types: [kotlinx.coroutines.sync.Mutex] */
    /* JADX WARN: Type inference failed for: r10v21 */
    /* JADX WARN: Type inference failed for: r10v22 */
    /* JADX WARN: Type inference failed for: r10v24 */
    /* JADX WARN: Type inference failed for: r10v3, types: [java.lang.Object, sdk.pendo.io.s7.e] */
    /* JADX WARN: Type inference failed for: r10v5 */
    /* JADX WARN: Type inference failed for: r10v9 */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v9, types: [sdk.pendo.io.s7.e] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object c(kotlin.coroutines.Continuation<? super kotlin.Unit> r11) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 238
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: sdk.pendo.io.s7.e.c(kotlin.coroutines.Continuation):java.lang.Object");
    }

    private final boolean b(MotionEvent motionEvent, int displayId) {
        List<Rect> listA = s().a();
        if (listA.isEmpty()) {
            return false;
        }
        int rawX = (int) (motionEvent.getRawX() + this.displayLayout.d(Integer.valueOf(displayId)));
        int rawY = (int) (motionEvent.getRawY() + this.displayLayout.e(Integer.valueOf(displayId)));
        if (!listA.isEmpty()) {
            Iterator<T> it = listA.iterator();
            while (it.hasNext()) {
                if (((Rect) it.next()).contains(rawX, rawY)) {
                    return true;
                }
            }
        }
        return false;
    }

    private final boolean c(MotionEvent motionEvent, int displayId) {
        if (!g1.a(motionEvent).booleanValue() || this.pendoComponents.a().isAnyGuideDisplayed()) {
            return true;
        }
        Intrinsics.checkNotNull(motionEvent);
        return b(motionEvent, displayId);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(Activity activity, Continuation<? super Unit> continuation) {
        p pVar;
        if (continuation instanceof p) {
            pVar = (p) continuation;
            int i2 = pVar.d;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                pVar.d = i2 - Integer.MIN_VALUE;
            } else {
                pVar = new p(continuation);
            }
        } else {
            pVar = new p(continuation);
        }
        Object obj = pVar.b;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = pVar.d;
        if (i3 == 0) {
            ResultKt.throwOnFailure(obj);
            if (activity instanceof PendoGuideVisualActivity) {
                PendoLogger.d("SRManager", "removeLayoutChangesListeners skipping " + activity);
            } else {
                PendoLogger.d("SRManager", "removeLayoutChangesListeners " + activity);
                pVar.a = this;
                pVar.d = 1;
                if (e(pVar) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
        if (i3 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        this = (e) pVar.a;
        ResultKt.throwOnFailure(obj);
        this.currentActivityRef = null;
        this.lastRootsSignature = 0;
        return Unit.INSTANCE;
    }

    public void c(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        v vVarA = a(activity);
        int width = (vVarA.getWidth() - vVarA.getLeftInset()) - vVarA.getRightInset();
        int height = (vVarA.getHeight() - vVarA.getTopInset()) - vVarA.getBottomInset();
        if (x.a.j()) {
            width += 6;
        }
        a(v.a(vVarA, width, height, 0, 0, 0, 0, 0, 124, null));
        v();
    }

    private final void b(Activity activity) {
        ArrayList arrayList;
        View view;
        Display display;
        List<g1.a> listA = g1.a(activity);
        ArrayList arrayList2 = null;
        if (listA != null) {
            arrayList = new ArrayList();
            for (Object obj : listA) {
                g1.a aVar = (g1.a) obj;
                if (aVar.e()) {
                    if (Intrinsics.areEqual(aVar.c(), activity != null ? activity.getWindow() : null)) {
                    }
                }
                arrayList.add(obj);
            }
        } else {
            arrayList = null;
        }
        AtomicReference<List<g1.a>> atomicReference = this.currentVisibleRoots;
        if (x.a.b()) {
            arrayList2 = arrayList;
        } else {
            int displayId = getDisplayData().getDisplayId();
            if (arrayList != null) {
                arrayList2 = new ArrayList();
                for (Object obj2 : arrayList) {
                    WeakReference<View> weakReference = ((g1.a) obj2).a;
                    if (((weakReference == null || (view = weakReference.get()) == null || (display = view.getDisplay()) == null) ? displayId : display.getDisplayId()) == displayId) {
                        arrayList2.add(obj2);
                    }
                }
            }
        }
        atomicReference.set(arrayList2);
    }

    private final Object a(Continuation<? super Unit> continuation) {
        Object objWithContext = BuildersKt.withContext(getDispatcherProvider().b(), new b(null), continuation);
        return objWithContext == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00d0, code lost:
    
        if (r12.a(r0) == r1) goto L31;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(android.app.Activity r13, kotlin.coroutines.Continuation<? super kotlin.Unit> r14) {
        /*
            Method dump skipped, instruction units count: 298
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: sdk.pendo.io.s7.e.a(android.app.Activity, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(String what, Function0<Unit> block) {
        StringBuilder sb;
        String str;
        try {
            block.invoke();
        } catch (Exception e) {
            e = e;
            sb = new StringBuilder();
            sb.append(what);
            str = " failed: ";
            sb.append(str);
            sb.append(e);
            PendoLogger.e("SRManager", sb.toString(), e);
        } catch (LinkageError e2) {
            e = e2;
            sb = new StringBuilder();
            sb.append(what);
            str = " failed to link: ";
            sb.append(str);
            sb.append(e);
            PendoLogger.e("SRManager", sb.toString(), e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(MotionEvent motionEvent, int displayId) {
        c0 c0Var;
        if (c(motionEvent, displayId)) {
            return;
        }
        Intrinsics.checkNotNull(motionEvent);
        int action = motionEvent.getAction();
        if (action == 0) {
            c0Var = c0.TOUCH_START;
        } else if (action != 1 && action != 3) {
            return;
        } else {
            c0Var = c0.TOUCH_END;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        BuildersKt__Builders_commonKt.launch$default(getCoroutineScope(), new CoroutineName("SRNativeManager.handleTouchEvent"), null, new j(c0Var, SystemClock.elapsedRealtime(), displayId, jCurrentTimeMillis, motionEvent.getRawX(), motionEvent.getRawY(), null), 2, null);
    }

    @Override // sdk.pendo.io.s7.a
    public Object a(Activity activity, SessionData sessionData, sdk.pendo.io.l7.p pVar, Continuation<? super Unit> continuation) {
        return a(this, activity, sessionData, pVar, continuation);
    }

    static /* synthetic */ Object a(e eVar, Activity activity, SessionData sessionData, sdk.pendo.io.l7.p pVar, Continuation<? super Unit> continuation) {
        eVar.a(new sdk.pendo.io.t7.c(sessionData.getVisitorId(), sessionData.getAccountId(), eVar.m(), pVar, eVar.k(), eVar.getDispatcherProvider()));
        eVar.applicationContext.registerActivityLifecycleCallbacks(eVar.p());
        Object objA = eVar.a(activity, continuation);
        return objA == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objA : Unit.INSTANCE;
    }

    @Override // sdk.pendo.io.s7.g
    public void a() {
        c();
        z.a(getCoroutineScope(), getSrMutex(), "SRNativeManager.onStopSession", getDispatcherProvider().b(), null, new m(null), 8, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:29:0x008a  */
    /* JADX WARN: Code duplicated, block: B:31:0x0090  */
    /* JADX WARN: Code duplicated, block: B:34:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:37:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:39:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:42:0x00da A[LOOP:0: B:40:0x00d4->B:42:0x00da, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:45:0x0105  */
    /* JADX WARN: Code duplicated, block: B:46:0x0109  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0077, code lost:
    
        if (r0.d(r2) == r3) goto L33;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(boolean r18, kotlin.coroutines.Continuation<? super kotlin.Unit> r19) throws java.lang.Exception {
        /*
            Method dump skipped, instruction units count: 276
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: sdk.pendo.io.s7.e.a(boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
