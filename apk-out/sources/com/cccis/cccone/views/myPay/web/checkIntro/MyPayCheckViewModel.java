package com.cccis.cccone.views.myPay.web.checkIntro;

import android.util.Base64;
import com.cccis.cccone.app.AppViewModel;
import com.cccis.cccone.services.payroll.IHRPayrollManagementService;
import com.cccis.cccone.views.myPay.shared.MyPayCheckComponentType;
import com.cccis.cccone.views.myPay.shared.MyPayWebLinkViewModel;
import com.cccis.cccone.views.workFile.areas.jumpstart.disambiguation.graphics.svg.WebViewLoadingState;
import com.cccis.framework.core.android.configuration.UserSettingsService;
import com.cccis.framework.core.android.net.NetworkConnectivityService;
import com.cccis.framework.core.common.api.Tracer;
import com.cccis.framework.core.common.caching.SecureFileSystemCache;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: MyPayCheckViewModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B;\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\n\u0010\n\u001a\u0006\u0012\u0002\b\u00030\u000b\u0012\u0006\u0010\f\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ\u0016\u0010;\u001a\u00020<2\u0006\u0010=\u001a\u00020\u00192\u0006\u0010>\u001a\u00020\u0019J\u000e\u0010?\u001a\u00020\u0019H\u0086@¢\u0006\u0002\u0010@J\u000e\u0010A\u001a\u00020 H\u0086@¢\u0006\u0002\u0010@J\u0006\u0010B\u001a\u00020<R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0012\u0010\n\u001a\u0006\u0012\u0002\b\u00030\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u001c\u0010\u0018\u001a\u0004\u0018\u00010\u0019X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR(\u0010\u001e\u001a\u0010\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020 \u0018\u00010\u001fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R,\u0010%\u001a\u0014\u0012\b\u0012\u00060&j\u0002`'\u0012\u0004\u0012\u00020 \u0018\u00010\u001fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010\"\"\u0004\b)\u0010$R\u0011\u0010*\u001a\u00020+¢\u0006\b\n\u0000\u001a\u0004\b,\u0010-R\u0014\u0010.\u001a\b\u0012\u0004\u0012\u0002000/X\u0082\u000e¢\u0006\u0002\n\u0000R\u0017\u00101\u001a\b\u0012\u0004\u0012\u000200028F¢\u0006\u0006\u001a\u0004\b3\u00104R$\u00106\u001a\u0002002\u0006\u00105\u001a\u000200@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b7\u00108\"\u0004\b9\u0010:¨\u0006C"}, d2 = {"Lcom/cccis/cccone/views/myPay/web/checkIntro/MyPayCheckViewModel;", "", "type", "Lcom/cccis/cccone/views/myPay/shared/MyPayCheckComponentType;", "userSettingsService", "Lcom/cccis/framework/core/android/configuration/UserSettingsService;", "networkConnectivityService", "Lcom/cccis/framework/core/android/net/NetworkConnectivityService;", "payrollManagementService", "Lcom/cccis/cccone/services/payroll/IHRPayrollManagementService;", "fsCache", "Lcom/cccis/framework/core/common/caching/SecureFileSystemCache;", "appViewModel", "Lcom/cccis/cccone/app/AppViewModel;", "<init>", "(Lcom/cccis/cccone/views/myPay/shared/MyPayCheckComponentType;Lcom/cccis/framework/core/android/configuration/UserSettingsService;Lcom/cccis/framework/core/android/net/NetworkConnectivityService;Lcom/cccis/cccone/services/payroll/IHRPayrollManagementService;Lcom/cccis/framework/core/common/caching/SecureFileSystemCache;Lcom/cccis/cccone/app/AppViewModel;)V", "getType", "()Lcom/cccis/cccone/views/myPay/shared/MyPayCheckComponentType;", "getUserSettingsService", "()Lcom/cccis/framework/core/android/configuration/UserSettingsService;", "getNetworkConnectivityService", "()Lcom/cccis/framework/core/android/net/NetworkConnectivityService;", "getAppViewModel", "()Lcom/cccis/cccone/app/AppViewModel;", "urlString", "", "getUrlString", "()Ljava/lang/String;", "setUrlString", "(Ljava/lang/String;)V", "onReloadPage", "Lkotlin/Function1;", "", "getOnReloadPage", "()Lkotlin/jvm/functions/Function1;", "setOnReloadPage", "(Lkotlin/jvm/functions/Function1;)V", "onErrorLoading", "Ljava/lang/Exception;", "Lkotlin/Exception;", "getOnErrorLoading", "setOnErrorLoading", "checkComponentLinkViewModel", "Lcom/cccis/cccone/views/myPay/shared/MyPayWebLinkViewModel;", "getCheckComponentLinkViewModel", "()Lcom/cccis/cccone/views/myPay/shared/MyPayWebLinkViewModel;", "_loadingStateFlow", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/cccis/cccone/views/workFile/areas/jumpstart/disambiguation/graphics/svg/WebViewLoadingState;", "loadingStateFlow", "Lkotlinx/coroutines/flow/StateFlow;", "getLoadingStateFlow", "()Lkotlinx/coroutines/flow/StateFlow;", "value", "loadingState", "getLoadingState", "()Lcom/cccis/cccone/views/workFile/areas/jumpstart/disambiguation/graphics/svg/WebViewLoadingState;", "setLoadingState", "(Lcom/cccis/cccone/views/workFile/areas/jumpstart/disambiguation/graphics/svg/WebViewLoadingState;)V", "cachePDFFile", "", "pdfBase64", "key", "getURL", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "reloadPage", "isDeviceOffline", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class MyPayCheckViewModel {
    public static final int $stable = 8;
    private MutableStateFlow<WebViewLoadingState> _loadingStateFlow;
    private final AppViewModel appViewModel;
    private final MyPayWebLinkViewModel checkComponentLinkViewModel;
    private final SecureFileSystemCache<?> fsCache;
    private WebViewLoadingState loadingState;
    private final NetworkConnectivityService networkConnectivityService;
    private Function1<? super Exception, Unit> onErrorLoading;
    private Function1<? super String, Unit> onReloadPage;
    private final MyPayCheckComponentType type;
    private String urlString;
    private final UserSettingsService userSettingsService;

    /* JADX INFO: renamed from: com.cccis.cccone.views.myPay.web.checkIntro.MyPayCheckViewModel$getURL$1, reason: invalid class name */
    /* JADX INFO: compiled from: MyPayCheckViewModel.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.myPay.web.checkIntro.MyPayCheckViewModel", f = "MyPayCheckViewModel.kt", i = {}, l = {50}, m = "getURL", n = {}, nl = {51}, s = {}, v = 2)
    static final class AnonymousClass1 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MyPayCheckViewModel.this.getURL(this);
        }
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.myPay.web.checkIntro.MyPayCheckViewModel$reloadPage$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MyPayCheckViewModel.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.myPay.web.checkIntro.MyPayCheckViewModel", f = "MyPayCheckViewModel.kt", i = {}, l = {56}, m = "reloadPage", n = {}, nl = {57}, s = {}, v = 2)
    static final class C11061 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C11061(Continuation<? super C11061> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MyPayCheckViewModel.this.reloadPage(this);
        }
    }

    public MyPayCheckViewModel(MyPayCheckComponentType type, UserSettingsService userSettingsService, NetworkConnectivityService networkConnectivityService, IHRPayrollManagementService payrollManagementService, SecureFileSystemCache<?> fsCache, AppViewModel appViewModel) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(userSettingsService, "userSettingsService");
        Intrinsics.checkNotNullParameter(networkConnectivityService, "networkConnectivityService");
        Intrinsics.checkNotNullParameter(payrollManagementService, "payrollManagementService");
        Intrinsics.checkNotNullParameter(fsCache, "fsCache");
        Intrinsics.checkNotNullParameter(appViewModel, "appViewModel");
        this.type = type;
        this.userSettingsService = userSettingsService;
        this.networkConnectivityService = networkConnectivityService;
        this.fsCache = fsCache;
        this.appViewModel = appViewModel;
        this.checkComponentLinkViewModel = new MyPayWebLinkViewModel("", type, payrollManagementService, appViewModel);
        this._loadingStateFlow = StateFlowKt.MutableStateFlow(WebViewLoadingState.IsLoading);
        this.loadingState = WebViewLoadingState.IsLoading;
    }

    public final MyPayCheckComponentType getType() {
        return this.type;
    }

    public final UserSettingsService getUserSettingsService() {
        return this.userSettingsService;
    }

    public final NetworkConnectivityService getNetworkConnectivityService() {
        return this.networkConnectivityService;
    }

    public final AppViewModel getAppViewModel() {
        return this.appViewModel;
    }

    public final String getUrlString() {
        return this.urlString;
    }

    public final void setUrlString(String str) {
        this.urlString = str;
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

    public final MyPayWebLinkViewModel getCheckComponentLinkViewModel() {
        return this.checkComponentLinkViewModel;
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

    public final boolean cachePDFFile(String pdfBase64, String key) {
        Intrinsics.checkNotNullParameter(pdfBase64, "pdfBase64");
        Intrinsics.checkNotNullParameter(key, "key");
        try {
            byte[] bArrDecode = Base64.decode(pdfBase64, 0);
            SecureFileSystemCache<?> secureFileSystemCache = this.fsCache;
            Intrinsics.checkNotNull(secureFileSystemCache, "null cannot be cast to non-null type com.cccis.framework.core.common.caching.SecureFileSystemCache<kotlin.ByteArray>");
            return secureFileSystemCache.put(key, bArrDecode);
        } catch (Exception e) {
            Tracer.traceError(e, "Failed to cache pdf file", new Object[0]);
            return false;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object getURL(Continuation<? super String> continuation) {
        AnonymousClass1 anonymousClass1;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label -= Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object clearComponentUrl = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass1.label;
        if (i == 0) {
            ResultKt.throwOnFailure(clearComponentUrl);
            MyPayWebLinkViewModel myPayWebLinkViewModel = this.checkComponentLinkViewModel;
            anonymousClass1.label = 1;
            clearComponentUrl = myPayWebLinkViewModel.getClearComponentUrl(anonymousClass1);
            if (clearComponentUrl == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(clearComponentUrl);
        }
        this.urlString = (String) clearComponentUrl;
        return clearComponentUrl;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object reloadPage(Continuation<? super Unit> continuation) {
        C11061 c11061;
        Function1<? super String, Unit> function1;
        if (continuation instanceof C11061) {
            c11061 = (C11061) continuation;
            if ((c11061.label & Integer.MIN_VALUE) != 0) {
                c11061.label -= Integer.MIN_VALUE;
            } else {
                c11061 = new C11061(continuation);
            }
        } else {
            c11061 = new C11061(continuation);
        }
        Object obj = c11061.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c11061.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            setLoadingState(WebViewLoadingState.IsLoading);
            Function1<? super String, Unit> function2 = this.onReloadPage;
            if (function2 != null) {
                c11061.L$0 = function2;
                c11061.label = 1;
                Object url = getURL(c11061);
                if (url == coroutine_suspended) {
                    return coroutine_suspended;
                }
                obj = url;
                function1 = function2;
            }
            return Unit.INSTANCE;
        }
        if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        function1 = (Function1) c11061.L$0;
        ResultKt.throwOnFailure(obj);
        function1.invoke(obj);
        return Unit.INSTANCE;
    }

    public final boolean isDeviceOffline() {
        return !this.networkConnectivityService.isDeviceOnline();
    }
}
