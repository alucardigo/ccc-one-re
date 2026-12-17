package com.cccis.cccone.views.workFile.areas.jumpstart.disambiguation.graphics.svg;

import android.content.res.AssetManager;
import android.webkit.JavascriptInterface;
import com.bumptech.glide.load.Key;
import com.cccis.cccone.app.net.CCCHttpException;
import com.cccis.cccone.views.workFile.areas.jumpstart.disambiguation.graphics.SVGRestApi;
import com.cccis.framework.core.common.api.Tracer;
import com.cccis.framework.core.common.io.IOUtil;
import java.io.Closeable;
import java.io.InputStream;
import java.net.URL;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import okhttp3.ResponseBody;
import retrofit2.Response;

/* JADX INFO: compiled from: SVGModel.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010!\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\b\u0007\u0018\u00002\u00020\u0001BI\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0006\u0010L\u001a\u00020\u0003J\u0006\u0010M\u001a\u00020,J\u000e\u0010N\u001a\u00020\u0003H\u0082@¢\u0006\u0002\u0010OJ\u000e\u0010P\u001a\u00020\u0003H\u0082@¢\u0006\u0002\u0010OJ\u000e\u0010Q\u001a\u00020\u0003H\u0086@¢\u0006\u0002\u0010OJ\u0006\u0010R\u001a\u00020\u0003J\u0006\u0010S\u001a\u00020,J\u0010\u0010T\u001a\u00020,2\u0006\u0010\u0002\u001a\u00020\u0003H\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0010R\u001c\u0010\u001e\u001a\u0004\u0018\u00010\u001fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\u001c\u0010$\u001a\u0004\u0018\u00010%X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R(\u0010*\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020,\u0018\u00010+X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R(\u00101\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020,\u0018\u00010+X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b2\u0010.\"\u0004\b3\u00100R,\u00104\u001a\u0014\u0012\b\u0012\u000605j\u0002`6\u0012\u0004\u0012\u00020,\u0018\u00010+X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b7\u0010.\"\u0004\b8\u00100R\u001a\u00109\u001a\u00020:X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b;\u0010<\"\u0004\b=\u0010>R\u0014\u0010?\u001a\b\u0012\u0004\u0012\u00020A0@X\u0082\u000e¢\u0006\u0002\n\u0000R\u0017\u0010B\u001a\b\u0012\u0004\u0012\u00020A0C8F¢\u0006\u0006\u001a\u0004\bD\u0010ER$\u0010G\u001a\u00020A2\u0006\u0010F\u001a\u00020A@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bH\u0010I\"\u0004\bJ\u0010K¨\u0006U"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/jumpstart/disambiguation/graphics/svg/SVGModel;", "", "id", "", "tag", "", "selectedLayerId", "", "userInteractionEnabled", "", "svgUrl", "Ljava/net/URL;", "svgId", "<init>", "(Ljava/lang/String;ILjava/util/List;ZLjava/net/URL;Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "getTag", "()I", "setTag", "(I)V", "getSelectedLayerId", "()Ljava/util/List;", "setSelectedLayerId", "(Ljava/util/List;)V", "getUserInteractionEnabled", "()Z", "getSvgUrl", "()Ljava/net/URL;", "getSvgId", "assetManager", "Landroid/content/res/AssetManager;", "getAssetManager", "()Landroid/content/res/AssetManager;", "setAssetManager", "(Landroid/content/res/AssetManager;)V", "svgCache", "Lcom/cccis/cccone/views/workFile/areas/jumpstart/disambiguation/graphics/svg/SVGCache;", "getSvgCache", "()Lcom/cccis/cccone/views/workFile/areas/jumpstart/disambiguation/graphics/svg/SVGCache;", "setSvgCache", "(Lcom/cccis/cccone/views/workFile/areas/jumpstart/disambiguation/graphics/svg/SVGCache;)V", "onTapPath", "Lkotlin/Function1;", "", "getOnTapPath", "()Lkotlin/jvm/functions/Function1;", "setOnTapPath", "(Lkotlin/jvm/functions/Function1;)V", "onReloadPage", "getOnReloadPage", "setOnReloadPage", "onErrorLoading", "Ljava/lang/Exception;", "Lkotlin/Exception;", "getOnErrorLoading", "setOnErrorLoading", "svgRestApi", "Lcom/cccis/cccone/views/workFile/areas/jumpstart/disambiguation/graphics/SVGRestApi;", "getSvgRestApi", "()Lcom/cccis/cccone/views/workFile/areas/jumpstart/disambiguation/graphics/SVGRestApi;", "setSvgRestApi", "(Lcom/cccis/cccone/views/workFile/areas/jumpstart/disambiguation/graphics/SVGRestApi;)V", "_loadingStateFlow", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/cccis/cccone/views/workFile/areas/jumpstart/disambiguation/graphics/svg/WebViewLoadingState;", "loadingStateFlow", "Lkotlinx/coroutines/flow/StateFlow;", "getLoadingStateFlow", "()Lkotlinx/coroutines/flow/StateFlow;", "value", "loadingState", "getLoadingState", "()Lcom/cccis/cccone/views/workFile/areas/jumpstart/disambiguation/graphics/svg/WebViewLoadingState;", "setLoadingState", "(Lcom/cccis/cccone/views/workFile/areas/jumpstart/disambiguation/graphics/svg/WebViewLoadingState;)V", "getHostUrl", "reloadPage", "getSVGRawStringFromAsset", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getSVGRawStringFromURL", "getJsFunc", "getScriptContents", "highlightPaths", "postMessage", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class SVGModel {
    public static final int $stable = 8;
    private MutableStateFlow<WebViewLoadingState> _loadingStateFlow;
    private AssetManager assetManager;
    private final String id;
    private WebViewLoadingState loadingState;
    private Function1<? super Exception, Unit> onErrorLoading;
    private Function1<? super String, Unit> onReloadPage;
    private Function1<? super String, Unit> onTapPath;
    private List<String> selectedLayerId;
    private SVGCache svgCache;
    private final String svgId;
    public SVGRestApi svgRestApi;
    private final URL svgUrl;
    private int tag;
    private final boolean userInteractionEnabled;

    /* JADX INFO: renamed from: com.cccis.cccone.views.workFile.areas.jumpstart.disambiguation.graphics.svg.SVGModel$getJsFunc$1, reason: invalid class name */
    /* JADX INFO: compiled from: SVGModel.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.workFile.areas.jumpstart.disambiguation.graphics.svg.SVGModel", f = "SVGModel.kt", i = {0, 0, 0, 1, 1, 1, 2}, l = {96, 104, 109}, m = "getJsFunc", n = {"cachedString", "it", "$i$a$-let-SVGModel$getJsFunc$2", "cachedString", "temp", "layerId", "cachedString"}, nl = {97, 105, 99}, s = {"L$0", "L$1", "I$0", "L$0", "L$1", "I$0", "L$0"}, v = 2)
    static final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SVGModel.this.getJsFunc(this);
        }
    }

    public SVGModel(String id, int i, List<String> selectedLayerId, boolean z, URL url, String str) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(selectedLayerId, "selectedLayerId");
        this.id = id;
        this.tag = i;
        this.selectedLayerId = selectedLayerId;
        this.userInteractionEnabled = z;
        this.svgUrl = url;
        this.svgId = str;
        this._loadingStateFlow = StateFlowKt.MutableStateFlow(WebViewLoadingState.IsLoading);
        this.loadingState = WebViewLoadingState.IsLoading;
    }

    public final String getId() {
        return this.id;
    }

    public final int getTag() {
        return this.tag;
    }

    public final void setTag(int i) {
        this.tag = i;
    }

    public /* synthetic */ SVGModel(String str, int i, ArrayList arrayList, boolean z, URL url, String str2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, i, (i2 & 4) != 0 ? new ArrayList() : arrayList, (i2 & 8) != 0 ? false : z, (i2 & 16) != 0 ? null : url, (i2 & 32) != 0 ? null : str2);
    }

    public final List<String> getSelectedLayerId() {
        return this.selectedLayerId;
    }

    public final void setSelectedLayerId(List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.selectedLayerId = list;
    }

    public final boolean getUserInteractionEnabled() {
        return this.userInteractionEnabled;
    }

    public final URL getSvgUrl() {
        return this.svgUrl;
    }

    public final String getSvgId() {
        return this.svgId;
    }

    public final AssetManager getAssetManager() {
        return this.assetManager;
    }

    public final void setAssetManager(AssetManager assetManager) {
        this.assetManager = assetManager;
    }

    public final SVGCache getSvgCache() {
        return this.svgCache;
    }

    public final void setSvgCache(SVGCache sVGCache) {
        this.svgCache = sVGCache;
    }

    public final Function1<String, Unit> getOnTapPath() {
        return this.onTapPath;
    }

    public final void setOnTapPath(Function1<? super String, Unit> function1) {
        this.onTapPath = function1;
    }

    public final Function1<String, Unit> getOnReloadPage() {
        return this.onReloadPage;
    }

    public final void setOnReloadPage(Function1<? super String, Unit> function1) {
        this.onReloadPage = function1;
    }

    public final Function1<Exception, Unit> getOnErrorLoading() {
        return this.onErrorLoading;
    }

    public final void setOnErrorLoading(Function1<? super Exception, Unit> function1) {
        this.onErrorLoading = function1;
    }

    public final SVGRestApi getSvgRestApi() {
        SVGRestApi sVGRestApi = this.svgRestApi;
        if (sVGRestApi != null) {
            return sVGRestApi;
        }
        Intrinsics.throwUninitializedPropertyAccessException("svgRestApi");
        return null;
    }

    public final void setSvgRestApi(SVGRestApi sVGRestApi) {
        Intrinsics.checkNotNullParameter(sVGRestApi, "<set-?>");
        this.svgRestApi = sVGRestApi;
    }

    public final StateFlow<WebViewLoadingState> getLoadingStateFlow() {
        return this._loadingStateFlow;
    }

    public final WebViewLoadingState getLoadingState() {
        return this.loadingState;
    }

    public final void setLoadingState(WebViewLoadingState value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.loadingState = value;
        this._loadingStateFlow.setValue(value);
    }

    public final String getHostUrl() {
        return "file:///android_asset/index.html";
    }

    public final void reloadPage() {
        setLoadingState(WebViewLoadingState.IsLoading);
        Function1<? super String, Unit> function1 = this.onReloadPage;
        if (function1 != null) {
            function1.invoke(getHostUrl());
        }
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.workFile.areas.jumpstart.disambiguation.graphics.svg.SVGModel$getSVGRawStringFromAsset$2, reason: invalid class name */
    /* JADX INFO: compiled from: SVGModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.workFile.areas.jumpstart.disambiguation.graphics.svg.SVGModel$getSVGRawStringFromAsset$2", f = "SVGModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super String>, Object> {
        int label;

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SVGModel.this.new AnonymousClass2(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super String> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            AssetManager assetManager = SVGModel.this.getAssetManager();
            InputStream inputStreamOpen = assetManager != null ? assetManager.open("test.svg") : null;
            try {
                InputStream inputStream = inputStreamOpen;
                Intrinsics.checkNotNull(inputStream);
                byte[] bytesFromStream = IOUtil.getBytesFromStream(inputStream);
                Intrinsics.checkNotNullExpressionValue(bytesFromStream, "getBytesFromStream(...)");
                Charset charsetDefaultCharset = Charset.defaultCharset();
                Intrinsics.checkNotNullExpressionValue(charsetDefaultCharset, "defaultCharset(...)");
                String str = new String(bytesFromStream, charsetDefaultCharset);
                if (str.length() > 0) {
                    CloseableKt.closeFinally(inputStreamOpen, null);
                    return str;
                }
                throw new Exception("Unable to read SVG raw string from test.svg file");
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    CloseableKt.closeFinally(inputStreamOpen, th);
                    throw th2;
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object getSVGRawStringFromAsset(Continuation<? super String> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass2(null), continuation);
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.workFile.areas.jumpstart.disambiguation.graphics.svg.SVGModel$getSVGRawStringFromURL$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: SVGModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.workFile.areas.jumpstart.disambiguation.graphics.svg.SVGModel$getSVGRawStringFromURL$2", f = "SVGModel.kt", i = {1, 1, 1, 1, 1, 1}, l = {70, 82}, m = "invokeSuspend", n = {"response", "scanner", "rawString", "it", "$i$a$-use-SVGModel$getSVGRawStringFromURL$2$1", "$i$a$-let-SVGModel$getSVGRawStringFromURL$2$1$1"}, nl = {72, 82}, s = {"L$0", "L$2", "L$3", "L$4", "I$0", "I$1"}, v = 2)
    static final class C11632 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super String>, Object> {
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;

        C11632(Continuation<? super C11632> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SVGModel.this.new C11632(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super String> continuation) {
            return ((C11632) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Type inference failed for: r1v0, types: [int, java.io.Closeable] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws CCCHttpException {
            Scanner scanner;
            String next;
            SVGCache svgCache;
            String str;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            ?? r1 = this.label;
            try {
                if (r1 == 0) {
                    ResultKt.throwOnFailure(obj);
                    if (SVGModel.this.getSvgUrl() != null) {
                        Tracer.traceDebugC("Jumpstart", "Downloading SVG (ID=" + SVGModel.this.getSvgId() + ") File from " + SVGModel.this.getSvgUrl(), new Object[0]);
                        SVGRestApi svgRestApi = SVGModel.this.getSvgRestApi();
                        String string = SVGModel.this.getSvgUrl().toString();
                        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                        this.label = 1;
                        obj = svgRestApi.downloadSVGFile(string, this);
                        if (obj != coroutine_suspended) {
                        }
                        return coroutine_suspended;
                    }
                    return "";
                }
                if (r1 == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    if (r1 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    str = (String) this.L$3;
                    scanner = (Closeable) this.L$1;
                    ResultKt.throwOnFailure(obj);
                }
                next = str;
                Intrinsics.checkNotNull(next);
                CloseableKt.closeFinally(scanner, null);
                return next;
                Response response = (Response) obj;
                if (response.isSuccessful() && response.body() != null) {
                    Tracer.traceDebugC("Jumpstart", "Successfully downloaded SVG (ID=" + SVGModel.this.getSvgId() + ") File from " + SVGModel.this.getSvgUrl(), new Object[0]);
                    Object objBody = response.body();
                    Intrinsics.checkNotNull(objBody);
                    scanner = new Scanner(((ResponseBody) objBody).byteStream(), Key.STRING_CHARSET_NAME);
                    SVGModel sVGModel = SVGModel.this;
                    Scanner scanner2 = scanner;
                    next = scanner2.useDelimiter("\\A").next();
                    Intrinsics.checkNotNull(next);
                    if (next.length() > 0) {
                        String svgId = sVGModel.getSvgId();
                        if (svgId != null && (svgCache = sVGModel.getSvgCache()) != null) {
                            this.L$0 = SpillingKt.nullOutSpilledVariable(response);
                            this.L$1 = scanner;
                            this.L$2 = SpillingKt.nullOutSpilledVariable(scanner2);
                            this.L$3 = next;
                            this.L$4 = SpillingKt.nullOutSpilledVariable(svgId);
                            this.I$0 = 0;
                            this.I$1 = 0;
                            this.label = 2;
                            obj = svgCache.cacheSVG(svgId, next, this);
                            if (obj != coroutine_suspended) {
                                str = next;
                                next = str;
                            }
                            return coroutine_suspended;
                        }
                        Intrinsics.checkNotNull(next);
                        CloseableKt.closeFinally(scanner, null);
                        return next;
                    }
                    throw new Exception("Unable to read SVG raw string from URL");
                }
                int iCode = response.code();
                String strMessage = response.message();
                Intrinsics.checkNotNullExpressionValue(strMessage, "message(...)");
                throw new CCCHttpException(iCode, strMessage, null, 4, null);
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    CloseableKt.closeFinally(r1, th);
                    throw th2;
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object getSVGRawStringFromURL(Continuation<? super String> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C11632(null), continuation);
    }

    /* JADX WARN: Code duplicated, block: B:31:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:36:0x00db  */
    /* JADX WARN: Code duplicated, block: B:38:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00d4, code lost:
    
        if (r13 == r1) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0118, code lost:
    
        if (r13 == r1) goto L44;
     */
    /* JADX WARN: Instruction removed from duplicated block: B:31:0x00a1, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object getJsFunc(kotlin.coroutines.Continuation<? super java.lang.String> r13) {
        /*
            Method dump skipped, instruction units count: 352
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.cccis.cccone.views.workFile.areas.jumpstart.disambiguation.graphics.svg.SVGModel.getJsFunc(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final String getScriptContents() {
        AssetManager assetManager = this.assetManager;
        InputStream inputStreamOpen = assetManager != null ? assetManager.open("SVGInteraction.js") : null;
        try {
            InputStream inputStream = inputStreamOpen;
            Intrinsics.checkNotNull(inputStream);
            byte[] bytesFromStream = IOUtil.getBytesFromStream(inputStream);
            Intrinsics.checkNotNullExpressionValue(bytesFromStream, "getBytesFromStream(...)");
            Charset charsetDefaultCharset = Charset.defaultCharset();
            Intrinsics.checkNotNullExpressionValue(charsetDefaultCharset, "defaultCharset(...)");
            String str = new String(bytesFromStream, charsetDefaultCharset);
            if (str.length() > 0) {
                CloseableKt.closeFinally(inputStreamOpen, null);
                return str;
            }
            throw new Exception("Unable to read SVG javascript");
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                CloseableKt.closeFinally(inputStreamOpen, th);
                throw th2;
            }
        }
    }

    public final void highlightPaths() {
        String str = String.format(Locale.getDefault(), "drawColor([%s],'%s','%s');", CollectionsKt.joinToString$default(this.selectedLayerId, null, null, null, 0, null, new Function1() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.disambiguation.graphics.svg.SVGModel$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SVGModel.highlightPaths$lambda$0((String) obj);
            }
        }, 31, null), "#3875CC", "#333333");
        Function1<? super String, Unit> function1 = this.onTapPath;
        if (function1 != null) {
            Intrinsics.checkNotNull(str);
            function1.invoke(str);
        }
    }

    static final CharSequence highlightPaths$lambda$0(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return "'" + it + "'";
    }

    @JavascriptInterface
    public final void postMessage(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        boolean zContains = this.selectedLayerId.contains(id);
        List<String> list = this.selectedLayerId;
        if (zContains) {
            list.remove(id);
        } else {
            list.add(id);
        }
        if (this.userInteractionEnabled) {
            highlightPaths();
        }
    }
}
