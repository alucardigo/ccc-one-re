package sdk.pendo.io.network.guides;

import android.content.Context;
import android.graphics.Point;
import android.graphics.drawable.Drawable;
import com.cccis.cccone.constants.Strings;
import com.google.firebase.messaging.Constants;
import external.sdk.pendo.io.glide.request.target.Target;
import external.sdk.pendo.io.gson.Gson;
import io.ktor.http.ContentType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineExceptionHandler;
import kotlinx.coroutines.CoroutineName;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import sdk.pendo.io.actions.GuideActionConfiguration;
import sdk.pendo.io.actions.GuidesManager;
import sdk.pendo.io.l4.r;
import sdk.pendo.io.listeners.glide.GlideListener;
import sdk.pendo.io.logging.PendoLogger;
import sdk.pendo.io.models.GuideModel;
import sdk.pendo.io.models.GuideStatus;
import sdk.pendo.io.models.StepModel;
import sdk.pendo.io.models.networkReponses.GuideContentResponse;
import sdk.pendo.io.utilities.AndroidUtils;
import sdk.pendo.io.w7.l;
import sdk.pendo.io.w7.n;
import sdk.pendo.io.w7.v;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000ª\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B)\u0012\u0006\u0010(\u001a\u00020\u0013\u0012\u0006\u0010+\u001a\u00020*\u0012\u0006\u0010.\u001a\u00020-\u0012\b\b\u0002\u00101\u001a\u000200¢\u0006\u0004\bJ\u0010KJ\u001d\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0082@ø\u0001\u0000¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\t\u001a\u00020\bH\u0002J\u0016\u0010\f\u001a\u00020\b2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\nH\u0002J\u0016\u0010\u000f\u001a\u00020\b2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\b0\rH\u0002J\u0006\u0010\u0010\u001a\u00020\bJ\u0006\u0010\u0011\u001a\u00020\bJ\u0010\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u0005H\u0007J\u0010\u0010\u0017\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\u0015H\u0007J\b\u0010\u0019\u001a\u00020\u0018H\u0007J\b\u0010\u001a\u001a\u00020\u0018H\u0007J\u0006\u0010\u001b\u001a\u00020\bJ4\u0010#\u001a\u00020\u00182\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\u000e\u0010!\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010 2\u0006\u0010\"\u001a\u00020\u0018H\u0016J<\u0010'\u001a\u00020\u00182\u0006\u0010$\u001a\u00020\u00022\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\u000e\u0010!\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010 2\b\u0010\"\u001a\u0004\u0018\u00010%2\u0006\u0010&\u001a\u00020\u0018H\u0016R\u0014\u0010(\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)R\u0014\u0010+\u001a\u00020*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,R\u0014\u0010.\u001a\u00020-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/R\u0014\u00101\u001a\u0002008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00102R\u0014\u00104\u001a\u0002038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u00105R!\u0010;\u001a\b\u0012\u0004\u0012\u00020\u0003068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b7\u00108\u001a\u0004\b9\u0010:R\u0018\u0010=\u001a\u0004\u0018\u00010<8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b=\u0010>R\u0018\u0010?\u001a\u0004\u0018\u00010<8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b?\u0010>R\u0014\u0010A\u001a\u00020@8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u0010BR\u0014\u0010C\u001a\u00020@8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bC\u0010BR\u0014\u0010E\u001a\u00020D8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bE\u0010FR\u0014\u0010H\u001a\u00020G8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bH\u0010I\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006L"}, d2 = {"Lsdk/pendo/io/network/guides/GuideActor;", "Lsdk/pendo/io/u/b;", "Landroid/graphics/drawable/Drawable;", "", "guideUrl", "Lsdk/pendo/io/models/networkReponses/GuideContentResponse;", "guideService", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "removeGuideFromSystem", "", "imageSources", "fetchImages", "Lkotlin/Function0;", "action", "dispatchTerminalStateOnce", "prepareGuideContent", "prepareGuideImages", "content", "Lsdk/pendo/io/models/GuideModel;", "mergeContent", "", "count", "primeImageCounter", "", "isImagesJobActive", "isImagesJobCancelled", "cancelDownloads", "Lexternal/sdk/pendo/io/glide/load/engine/n;", Constants.IPC_BUNDLE_KEY_SEND_ERROR, "", "p1", "Lexternal/sdk/pendo/io/glide/request/target/Target;", "p2", "p3", "onLoadFailed", ContentType.Image.TYPE, "Lsdk/pendo/io/e/a;", "p4", "onResourceReady", GuideActionConfiguration.GUIDE_SCREEN_CONTENT_GUIDE, "Lsdk/pendo/io/models/GuideModel;", "Lsdk/pendo/io/actions/GuidesManager;", "guideManager", "Lsdk/pendo/io/actions/GuidesManager;", "Landroid/content/Context;", "context", "Landroid/content/Context;", "Lsdk/pendo/io/w7/n;", "dispatcherProvider", "Lsdk/pendo/io/w7/n;", "Ljava/util/concurrent/atomic/AtomicInteger;", "imageCounter", "Ljava/util/concurrent/atomic/AtomicInteger;", "", "inlineImageUrls$delegate", "Lkotlin/Lazy;", "getInlineImageUrls", "()Ljava/util/Set;", "inlineImageUrls", "Lkotlinx/coroutines/Job;", "jobContent", "Lkotlinx/coroutines/Job;", "jobImages", "Ljava/util/concurrent/atomic/AtomicBoolean;", "terminalDispatched", "Ljava/util/concurrent/atomic/AtomicBoolean;", "cancelled", "Lkotlinx/coroutines/CoroutineExceptionHandler;", "exceptionHandler", "Lkotlinx/coroutines/CoroutineExceptionHandler;", "Lkotlinx/coroutines/CoroutineScope;", "scope", "Lkotlinx/coroutines/CoroutineScope;", "<init>", "(Lsdk/pendo/io/models/GuideModel;Lsdk/pendo/io/actions/GuidesManager;Landroid/content/Context;Lsdk/pendo/io/w7/n;)V", "pendoIO_release"}, k = 1, mv = {1, 9, 0})
public final class GuideActor implements sdk.pendo.io.u.b<Drawable> {
    private final AtomicBoolean cancelled;
    private final Context context;
    private final n dispatcherProvider;
    private final CoroutineExceptionHandler exceptionHandler;
    private final GuideModel guide;
    private final GuidesManager guideManager;
    private final AtomicInteger imageCounter;

    /* JADX INFO: renamed from: inlineImageUrls$delegate, reason: from kotlin metadata */
    private final Lazy inlineImageUrls;
    private Job jobContent;
    private Job jobImages;
    private final CoroutineScope scope;
    private final AtomicBoolean terminalDispatched;

    @Metadata(d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "a", "()V"}, k = 3, mv = {1, 9, 0})
    static final class a extends Lambda implements Function0<Unit> {
        a() {
            super(0);
        }

        public final void a() {
            int status = GuideActor.this.guide.getStatusValue().getStatus();
            int content_ready = GuideStatus.INSTANCE.getCONTENT_READY();
            GuideModel guideModel = GuideActor.this.guide;
            if (status < content_ready) {
                guideModel.setContentError();
            } else {
                guideModel.setImageError();
            }
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            a();
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "sdk.pendo.io.network.guides.GuideActor", f = "GuideActor.kt", i = {0}, l = {66}, m = "guideService", n = {"this"}, s = {"L$0"})
    static final class b extends ContinuationImpl {
        Object a;
        /* synthetic */ Object b;
        int d;

        b(Continuation<? super b> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.b = obj;
            this.d |= Integer.MIN_VALUE;
            return GuideActor.this.guideService(null, this);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"", "", "a", "()Ljava/util/Set;"}, k = 3, mv = {1, 9, 0})
    static final class c extends Lambda implements Function0<Set<? extends String>> {
        c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Set<String> invoke() {
            List<String> inlineImageUrls = GuideActor.this.guide.getInlineImageUrls();
            Intrinsics.checkNotNullExpressionValue(inlineImageUrls, "getInlineImageUrls(...)");
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(inlineImageUrls, 10));
            for (String str : inlineImageUrls) {
                Intrinsics.checkNotNull(str);
                arrayList.add(StringsKt.trim((CharSequence) str).toString());
            }
            return CollectionsKt.toSet(arrayList);
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "a", "()V"}, k = 3, mv = {1, 9, 0})
    static final class d extends Lambda implements Function0<Unit> {
        d() {
            super(0);
        }

        public final void a() {
            sdk.pendo.io.g6.c cVar = sdk.pendo.io.g6.c.a;
            String guideId = GuideActor.this.guide.getGuideId();
            Intrinsics.checkNotNullExpressionValue(guideId, "getGuideId(...)");
            cVar.a(guideId);
            GuideActor.this.guide.setImageError();
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            a();
            return Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "a", "()V"}, k = 3, mv = {1, 9, 0})
    static final class e extends Lambda implements Function0<Unit> {
        e() {
            super(0);
        }

        public final void a() {
            GuideActor.this.guide.setImageReady();
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            a();
            return Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, k = 3, mv = {1, 9, 0})
    @DebugMetadata(c = "sdk.pendo.io.network.guides.GuideActor$prepareGuideContent$1", f = "GuideActor.kt", i = {}, l = {50}, m = "invokeSuspend", n = {}, s = {})
    static final class f extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int a;

        f(Continuation<? super f> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((f) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return GuideActor.this.new f(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.a;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                GuideActor guideActor = GuideActor.this;
                String contentUrl = guideActor.guide.getContentUrl();
                Intrinsics.checkNotNullExpressionValue(contentUrl, "getContentUrl(...)");
                this.a = 1;
                obj = guideActor.guideService(contentUrl, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            GuideContentResponse guideContentResponse = (GuideContentResponse) obj;
            if (guideContentResponse != null) {
                GuideActor guideActor2 = GuideActor.this;
                guideActor2.mergeContent(guideContentResponse);
                guideActor2.guide.setContentReady();
                guideActor2.prepareGuideImages();
            }
            return Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, k = 3, mv = {1, 9, 0})
    @DebugMetadata(c = "sdk.pendo.io.network.guides.GuideActor$prepareGuideImages$1", f = "GuideActor.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class g extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int a;

        @Metadata(d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "a", "()V"}, k = 3, mv = {1, 9, 0})
        static final class a extends Lambda implements Function0<Unit> {
            final /* synthetic */ GuideActor a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(GuideActor guideActor) {
                super(0);
                this.a = guideActor;
            }

            public final void a() {
                this.a.guide.setImageReady();
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                a();
                return Unit.INSTANCE;
            }
        }

        g(Continuation<? super g> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((g) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return GuideActor.this.new g(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            List<String> images = GuideActor.this.guide.getImages();
            boolean zIsEmpty = images.isEmpty();
            GuideActor guideActor = GuideActor.this;
            if (zIsEmpty) {
                guideActor.dispatchTerminalStateOnce(new a(GuideActor.this));
            } else {
                guideActor.guide.setNeedsImages();
                GuideActor.this.imageCounter.set(images.size());
                GuideActor guideActor2 = GuideActor.this;
                Intrinsics.checkNotNull(images);
                guideActor2.fetchImages(images);
            }
            return Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u00012\u00020\u0002J\u0018\u0010\b\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¨\u0006\t¸\u0006\u0000"}, d2 = {"kotlinx/coroutines/CoroutineExceptionHandlerKt$CoroutineExceptionHandler$1", "Lkotlin/coroutines/AbstractCoroutineContextElement;", "Lkotlinx/coroutines/CoroutineExceptionHandler;", "Lkotlin/coroutines/CoroutineContext;", "context", "", "exception", "", "handleException", "kotlinx-coroutines-core"}, k = 1, mv = {1, 9, 0})
    public static final class h extends AbstractCoroutineContextElement implements CoroutineExceptionHandler {
        public h(CoroutineExceptionHandler.Companion companion) {
            super(companion);
        }

        @Override // kotlinx.coroutines.CoroutineExceptionHandler
        public void handleException(CoroutineContext context, Throwable exception) {
            String name;
            CoroutineName coroutineName = (CoroutineName) context.get(CoroutineName.INSTANCE);
            if (coroutineName == null || (name = coroutineName.getName()) == null) {
                name = Strings.UNKNOWN_STRING;
            }
            PendoLogger.e(exception, "GuideActor download failed in " + name + ": " + exception.getMessage(), new Object[0]);
        }
    }

    public GuideActor(GuideModel guide, GuidesManager guideManager, Context context, n dispatcherProvider) {
        Intrinsics.checkNotNullParameter(guide, "guide");
        Intrinsics.checkNotNullParameter(guideManager, "guideManager");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dispatcherProvider, "dispatcherProvider");
        this.guide = guide;
        this.guideManager = guideManager;
        this.context = context;
        this.dispatcherProvider = dispatcherProvider;
        this.imageCounter = new AtomicInteger(0);
        this.inlineImageUrls = LazyKt.lazy(new c());
        this.terminalDispatched = new AtomicBoolean(false);
        this.cancelled = new AtomicBoolean(false);
        h hVar = new h(CoroutineExceptionHandler.INSTANCE);
        this.exceptionHandler = hVar;
        this.scope = CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(dispatcherProvider.getIo()).plus(hVar));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void dispatchTerminalStateOnce(Function0<Unit> action) {
        if (this.terminalDispatched.compareAndSet(false, true)) {
            action.invoke();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void fetchImages(List<String> imageSources) {
        try {
            Point pointH = AndroidUtils.h();
            for (String str : imageSources) {
                if (v.a(str)) {
                    PendoLogger.w("GuideActor: refusing insecure image URL for guideId=" + this.guide.getGuideId(), new Object[0]);
                    onLoadFailed(null, str, null, false);
                } else {
                    external.sdk.pendo.io.glide.a.d(this.context).m11813load(StringsKt.trim((CharSequence) str).toString()).override(pointH.x, pointH.y).disallowHardwareConfig().diskCacheStrategy(sdk.pendo.io.h.a.c).listener(this).submit(pointH.x, pointH.y);
                    PendoLogger.d("downloading image: %s", str);
                }
            }
        } catch (CancellationException e2) {
            throw e2;
        } catch (Exception e3) {
            StringBuilder sb = new StringBuilder();
            Iterator<String> it = imageSources.iterator();
            while (it.hasNext()) {
                sb.append(it.next());
                sb.append("\n");
            }
            PendoLogger.e(e3, e3.getMessage(), "Error getting images: GuideId: " + this.guide.getGuideId() + " images: " + ((Object) sb));
        }
    }

    private final Set<String> getInlineImageUrls() {
        return (Set) this.inlineImageUrls.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object guideService(String str, Continuation<? super GuideContentResponse> continuation) {
        b bVar;
        if (continuation instanceof b) {
            bVar = (b) continuation;
            int i = bVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                bVar.d = i - Integer.MIN_VALUE;
            } else {
                bVar = new b(continuation);
            }
        } else {
            bVar = new b(continuation);
        }
        Object objA = bVar.b;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = bVar.d;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(objA);
                sdk.pendo.io.g6.a aVarO = sdk.pendo.io.network.interfaces.a.o();
                if (aVarO != null) {
                    String str2 = sdk.pendo.io.network.interfaces.a.g() + str;
                    bVar.a = this;
                    bVar.d = 1;
                    objA = aVarO.a(str2, bVar);
                    if (objA == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                return null;
            }
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            this = (GuideActor) bVar.a;
            ResultKt.throwOnFailure(objA);
            r rVar = (r) objA;
            if (!rVar.d()) {
                this.removeGuideFromSystem();
                return null;
            }
            if (((GuideContentResponse) rVar.a()) != null) {
                try {
                    PendoLogger.d("Guide response JSON: " + new Gson().a((GuideContentResponse) rVar.a()), new Object[0]);
                } catch (Exception e2) {
                    PendoLogger.i(e2, "Failed to convert guide response to JSON: " + e2.getMessage(), new Object[0]);
                }
            }
            return rVar.a();
        } catch (CancellationException e3) {
            throw e3;
        } catch (Exception e4) {
            removeGuideFromSystem();
            PendoLogger.e(e4, e4.getMessage(), new Object[0]);
        }
    }

    private final void removeGuideFromSystem() {
        GuidesManager guidesManager = this.guideManager;
        String guideId = this.guide.getGuideId();
        Intrinsics.checkNotNullExpressionValue(guideId, "getGuideId(...)");
        guidesManager.removeGuideFromSystem(guideId);
        this.guide.setContentError();
    }

    public final void cancelDownloads() {
        this.cancelled.set(true);
        CoroutineScopeKt.cancel$default(this.scope, null, 1, null);
        sdk.pendo.io.g6.c cVar = sdk.pendo.io.g6.c.a;
        String guideId = this.guide.getGuideId();
        Intrinsics.checkNotNullExpressionValue(guideId, "getGuideId(...)");
        cVar.a(guideId);
        dispatchTerminalStateOnce(new a());
    }

    public final boolean isImagesJobActive() {
        Job job = this.jobImages;
        return job != null && job.isActive();
    }

    public final boolean isImagesJobCancelled() {
        Job job = this.jobImages;
        return job != null && job.isCancelled();
    }

    public final GuideModel mergeContent(GuideContentResponse content) {
        Intrinsics.checkNotNullParameter(content, "content");
        List<StepModel> steps = this.guide.getSteps();
        Intrinsics.checkNotNullExpressionValue(steps, "getSteps(...)");
        int i = 0;
        for (Object obj : steps) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            ((StepModel) obj).getStepContentModel().setStepContentModel(content.getSteps().get(i).getContent().getGuide());
            sdk.pendo.io.a0.f carousels = content.getCarousels();
            if (carousels != null) {
                this.guide.setCarousels(carousels);
            }
            i = i2;
        }
        return this.guide;
    }

    @Override // sdk.pendo.io.u.b
    public boolean onLoadFailed(external.sdk.pendo.io.glide.load.engine.n error, Object p1, Target<Drawable> p2, boolean p3) {
        dispatchTerminalStateOnce(new d());
        return false;
    }

    @Override // sdk.pendo.io.u.b
    public boolean onResourceReady(Drawable image, Object p1, Target<Drawable> p2, sdk.pendo.io.e.a p3, boolean p4) {
        Intrinsics.checkNotNullParameter(image, "image");
        if (!this.terminalDispatched.get() && !this.cancelled.get()) {
            String str = p1 instanceof String ? (String) p1 : null;
            if (str != null && getInlineImageUrls().contains(StringsKt.trim((CharSequence) str).toString()) && !this.cancelled.get()) {
                sdk.pendo.io.g6.c cVar = sdk.pendo.io.g6.c.a;
                String guideId = this.guide.getGuideId();
                Intrinsics.checkNotNullExpressionValue(guideId, "getGuideId(...)");
                cVar.a(guideId, str, image);
                PendoLogger.d("GuideActor: prefetch stored " + GlideListener.drawableInfo(image) + " guideId=" + this.guide.getGuideId(), new Object[0]);
            }
            if (this.imageCounter.decrementAndGet() == 0) {
                dispatchTerminalStateOnce(new e());
            }
        }
        return false;
    }

    public final void prepareGuideContent() {
        this.jobContent = BuildersKt__Builders_commonKt.launch$default(this.scope, new CoroutineName("GuideActor-content"), null, new f(null), 2, null);
    }

    public final void prepareGuideImages() {
        this.jobImages = BuildersKt__Builders_commonKt.launch$default(this.scope, new CoroutineName("GuideActor-images"), null, new g(null), 2, null);
    }

    public final void primeImageCounter(int count) {
        this.imageCounter.set(count);
    }

    public /* synthetic */ GuideActor(GuideModel guideModel, GuidesManager guidesManager, Context context, n nVar, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(guideModel, guidesManager, context, (i & 8) != 0 ? new l() : nVar);
    }
}
