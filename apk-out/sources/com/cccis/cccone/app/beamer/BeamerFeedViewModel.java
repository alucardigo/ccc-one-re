package com.cccis.cccone.app.beamer;

import android.content.res.AssetManager;
import androidx.core.app.NotificationCompat;
import com.cccis.cccone.app.error.Exception_ExtKt;
import com.cccis.cccone.constants.EventNames;
import com.cccis.cccone.constants.SettingKeys;
import com.cccis.cccone.services.beamer.BeamerFeedResponse;
import com.cccis.cccone.services.beamer.IBeamerFeedService;
import com.cccis.framework.core.android.configuration.UserSettingsService;
import com.cccis.framework.core.android.net.NetworkConnectivityService;
import com.cccis.framework.core.common.io.IOUtil;
import com.google.android.gms.common.internal.ImagesContract;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import java.io.InputStream;
import java.nio.charset.Charset;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import sdk.pendo.io.network.responses.AuthTokenErrorResponse;

/* JADX INFO: compiled from: BeamerFeedViewModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0006\u0010+\u001a\u00020\u001eJ\u0006\u00103\u001a\u000204J\n\u00105\u001a\u0004\u0018\u00010\u0018H\u0002J\u000e\u00106\u001a\u000207H\u0086@¢\u0006\u0002\u00108J\b\u0010B\u001a\u000204H\u0016J\b\u0010C\u001a\u000204H\u0016J\u0006\u0010D\u001a\u000204J\u0012\u0010E\u001a\u0002042\n\u0010F\u001a\u00060Gj\u0002`HJ\u000e\u0010I\u001a\u0002042\u0006\u0010J\u001a\u00020\u0018J\u000e\u0010K\u001a\u0002042\u0006\u0010L\u001a\u00020!J\u0006\u0010M\u001a\u000204R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u0016\u0010\u0016\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00180\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u0019\u0010\u0019\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00180\u001a8F¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001cR\u0014\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001e0\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001a8F¢\u0006\u0006\u001a\u0004\b\u001f\u0010\u001cR\u0014\u0010 \u001a\b\u0012\u0004\u0012\u00020!0\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\"\u001a\b\u0012\u0004\u0012\u00020!0\u001a¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u001cR\u0014\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00180\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00180\u001a¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u001cR\u0014\u0010'\u001a\b\u0012\u0004\u0012\u00020\u001e0\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010(\u001a\b\u0012\u0004\u0012\u00020\u001e0\u0017¢\u0006\b\n\u0000\u001a\u0004\b)\u0010*R\u001c\u0010,\u001a\u0004\u0018\u00010\u0018X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R\u0011\u00101\u001a\u00020\u00188F¢\u0006\u0006\u001a\u0004\b2\u0010.R\"\u00109\u001a\n\u0012\u0004\u0012\u000204\u0018\u00010:X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b;\u0010<\"\u0004\b=\u0010>R\"\u0010?\u001a\n\u0012\u0004\u0012\u000204\u0018\u00010:X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b@\u0010<\"\u0004\bA\u0010>¨\u0006N"}, d2 = {"Lcom/cccis/cccone/app/beamer/BeamerFeedViewModel;", "Lcom/cccis/cccone/app/beamer/BeamerWebModelDelegate;", "beamerFeedService", "Lcom/cccis/cccone/services/beamer/IBeamerFeedService;", "userSettingsService", "Lcom/cccis/framework/core/android/configuration/UserSettingsService;", "networkConnectivityService", "Lcom/cccis/framework/core/android/net/NetworkConnectivityService;", "<init>", "(Lcom/cccis/cccone/services/beamer/IBeamerFeedService;Lcom/cccis/framework/core/android/configuration/UserSettingsService;Lcom/cccis/framework/core/android/net/NetworkConnectivityService;)V", "assetManager", "Landroid/content/res/AssetManager;", "getAssetManager", "()Landroid/content/res/AssetManager;", "setAssetManager", "(Landroid/content/res/AssetManager;)V", "beamerWebModel", "Lcom/cccis/cccone/app/beamer/BeamerWebModel;", "getBeamerWebModel", "()Lcom/cccis/cccone/app/beamer/BeamerWebModel;", "setBeamerWebModel", "(Lcom/cccis/cccone/app/beamer/BeamerWebModel;)V", "urlFlow", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", ImagesContract.URL, "Lkotlinx/coroutines/flow/StateFlow;", "getUrl", "()Lkotlinx/coroutines/flow/StateFlow;", "isNewFlow", "", "isNew", "loadingStateFlow", "Lcom/cccis/cccone/app/beamer/BeamerLoadingState;", "loadingState", "getLoadingState", "errorMessageFlow", AuthTokenErrorResponse.AUTHTOKEN_ERROR_MESSAGE, "getErrorMessage", "showCloseButtonFlow", "showCloseButton", "getShowCloseButton", "()Lkotlinx/coroutines/flow/MutableStateFlow;", "isDeviceOffline", "scriptText", "getScriptText", "()Ljava/lang/String;", "setScriptText", "(Ljava/lang/String;)V", "beamerScript", "getBeamerScript", "setup", "", "loadBeamerScript", "getNotificationFeedInfo", "Lcom/cccis/cccone/services/beamer/BeamerFeedResponse;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onCloseAction", "Lkotlin/Function0;", "getOnCloseAction", "()Lkotlin/jvm/functions/Function0;", "setOnCloseAction", "(Lkotlin/jvm/functions/Function0;)V", "onReloadPage", "getOnReloadPage", "setOnReloadPage", "onWebCloseButtonNotFound", "onWebCloseEvent", "onAnnouncementsFeedClosed", "onWebError", "exc", "Ljava/lang/Exception;", "Lkotlin/Exception;", "setErrorMessage", NotificationCompat.CATEGORY_MESSAGE, "setLoadingState", RemoteConfigConstants.ResponseFieldKey.STATE, "reloadBeamerWebView", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class BeamerFeedViewModel implements BeamerWebModelDelegate {
    public static final int $stable = 8;
    private AssetManager assetManager;
    private final IBeamerFeedService beamerFeedService;
    private BeamerWebModel beamerWebModel;
    private final StateFlow<String> errorMessage;
    private final MutableStateFlow<String> errorMessageFlow;
    private final MutableStateFlow<Boolean> isNewFlow;
    private final StateFlow<BeamerLoadingState> loadingState;
    private final MutableStateFlow<BeamerLoadingState> loadingStateFlow;
    private final NetworkConnectivityService networkConnectivityService;
    private Function0<Unit> onCloseAction;
    private Function0<Unit> onReloadPage;
    private String scriptText;
    private final MutableStateFlow<Boolean> showCloseButton;
    private final MutableStateFlow<Boolean> showCloseButtonFlow;
    private final MutableStateFlow<String> urlFlow;
    private final UserSettingsService userSettingsService;

    /* JADX INFO: renamed from: com.cccis.cccone.app.beamer.BeamerFeedViewModel$getNotificationFeedInfo$1, reason: invalid class name */
    /* JADX INFO: compiled from: BeamerFeedViewModel.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.app.beamer.BeamerFeedViewModel", f = "BeamerFeedViewModel.kt", i = {}, l = {77}, m = "getNotificationFeedInfo", n = {}, nl = {79}, s = {}, v = 2)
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
            return BeamerFeedViewModel.this.getNotificationFeedInfo(this);
        }
    }

    public BeamerFeedViewModel(IBeamerFeedService beamerFeedService, UserSettingsService userSettingsService, NetworkConnectivityService networkConnectivityService) {
        Intrinsics.checkNotNullParameter(beamerFeedService, "beamerFeedService");
        Intrinsics.checkNotNullParameter(userSettingsService, "userSettingsService");
        Intrinsics.checkNotNullParameter(networkConnectivityService, "networkConnectivityService");
        this.beamerFeedService = beamerFeedService;
        this.userSettingsService = userSettingsService;
        this.networkConnectivityService = networkConnectivityService;
        this.beamerWebModel = new BeamerWebModel(this);
        this.urlFlow = StateFlowKt.MutableStateFlow("");
        this.isNewFlow = StateFlowKt.MutableStateFlow(true);
        MutableStateFlow<BeamerLoadingState> MutableStateFlow = StateFlowKt.MutableStateFlow(BeamerLoadingState.IsLoading);
        this.loadingStateFlow = MutableStateFlow;
        this.loadingState = MutableStateFlow;
        MutableStateFlow<String> MutableStateFlow2 = StateFlowKt.MutableStateFlow("");
        this.errorMessageFlow = MutableStateFlow2;
        this.errorMessage = MutableStateFlow2;
        MutableStateFlow<Boolean> MutableStateFlow3 = StateFlowKt.MutableStateFlow(false);
        this.showCloseButtonFlow = MutableStateFlow3;
        this.showCloseButton = MutableStateFlow3;
    }

    public final AssetManager getAssetManager() {
        return this.assetManager;
    }

    public final void setAssetManager(AssetManager assetManager) {
        this.assetManager = assetManager;
    }

    public final BeamerWebModel getBeamerWebModel() {
        return this.beamerWebModel;
    }

    public final void setBeamerWebModel(BeamerWebModel beamerWebModel) {
        this.beamerWebModel = beamerWebModel;
    }

    public final StateFlow<String> getUrl() {
        return this.urlFlow;
    }

    public final StateFlow<Boolean> isNew() {
        return this.isNewFlow;
    }

    public final StateFlow<BeamerLoadingState> getLoadingState() {
        return this.loadingState;
    }

    public final StateFlow<String> getErrorMessage() {
        return this.errorMessage;
    }

    public final MutableStateFlow<Boolean> getShowCloseButton() {
        return this.showCloseButton;
    }

    public final boolean isDeviceOffline() {
        return !this.networkConnectivityService.isDeviceOnline();
    }

    public final String getScriptText() {
        return this.scriptText;
    }

    public final void setScriptText(String str) {
        this.scriptText = str;
    }

    public final String getBeamerScript() {
        if (this.scriptText == null) {
            this.scriptText = loadBeamerScript();
        }
        String str = this.scriptText;
        Intrinsics.checkNotNull(str);
        return str;
    }

    public final void setup() {
        getBeamerScript();
        setLoadingState(BeamerLoadingState.IsLoading);
        this.errorMessageFlow.setValue("");
    }

    private final String loadBeamerScript() {
        InputStream inputStreamOpen;
        AssetManager assetManager = this.assetManager;
        if (assetManager == null || (inputStreamOpen = assetManager.open("CCC-Beamer.js")) == null) {
            return null;
        }
        InputStream inputStream = inputStreamOpen;
        try {
            byte[] bytesFromStream = IOUtil.getBytesFromStream(inputStream);
            Intrinsics.checkNotNullExpressionValue(bytesFromStream, "getBytesFromStream(...)");
            Charset charsetDefaultCharset = Charset.defaultCharset();
            Intrinsics.checkNotNullExpressionValue(charsetDefaultCharset, "defaultCharset(...)");
            String str = new String(bytesFromStream, charsetDefaultCharset);
            if (str.length() > 0) {
                CloseableKt.closeFinally(inputStream, null);
                return str;
            }
            throw new Exception("Unable to read CCC-Beamer.js");
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                CloseableKt.closeFinally(inputStream, th);
                throw th2;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object getNotificationFeedInfo(Continuation<? super BeamerFeedResponse> continuation) {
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
        Object notificationsFeed = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass1.label;
        if (i == 0) {
            ResultKt.throwOnFailure(notificationsFeed);
            IBeamerFeedService iBeamerFeedService = this.beamerFeedService;
            anonymousClass1.label = 1;
            notificationsFeed = iBeamerFeedService.getNotificationsFeed(anonymousClass1);
            if (notificationsFeed == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(notificationsFeed);
        }
        BeamerFeedResponse beamerFeedResponse = (BeamerFeedResponse) notificationsFeed;
        int count = beamerFeedResponse.getCount();
        Object setting = this.userSettingsService.getSetting(SettingKeys.User.UnreadBeamerPostsCount, Boxing.boxInt(-1));
        Intrinsics.checkNotNullExpressionValue(setting, "getSetting(...)");
        if (((Number) setting).intValue() == count) {
            this.isNewFlow.setValue(Boxing.boxBoolean(false));
        }
        this.userSettingsService.setSetting(SettingKeys.User.UnreadBeamerPostsCount, Boxing.boxInt(count));
        String url = beamerFeedResponse.getUrl();
        if (url != null && (!StringsKt.isBlank(url))) {
            this.urlFlow.setValue(beamerFeedResponse.getUrl());
        }
        return beamerFeedResponse;
    }

    public final Function0<Unit> getOnCloseAction() {
        return this.onCloseAction;
    }

    public final void setOnCloseAction(Function0<Unit> function0) {
        this.onCloseAction = function0;
    }

    public final Function0<Unit> getOnReloadPage() {
        return this.onReloadPage;
    }

    public final void setOnReloadPage(Function0<Unit> function0) {
        this.onReloadPage = function0;
    }

    @Override // com.cccis.cccone.app.beamer.BeamerWebModelDelegate
    public void onWebCloseButtonNotFound() {
        this.showCloseButton.setValue(true);
    }

    @Override // com.cccis.cccone.app.beamer.BeamerWebModelDelegate
    public void onWebCloseEvent() {
        Function0<Unit> function0 = this.onCloseAction;
        if (function0 != null) {
            function0.invoke();
        }
    }

    public final void onAnnouncementsFeedClosed() {
        this.isNewFlow.setValue(false);
    }

    public final void onWebError(Exception exc) {
        Intrinsics.checkNotNullParameter(exc, "exc");
        setLoadingState(BeamerLoadingState.LoadingError);
        this.errorMessageFlow.setValue((exc.getMessage() == null && exc.getLocalizedMessage() == null) ? EventNames.Categories.EVENT_CATEGORY_NAME_ERROR : Exception_ExtKt.toFriendlyErrorMessage(exc));
    }

    public final void setErrorMessage(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        this.errorMessageFlow.setValue(msg);
    }

    public final void setLoadingState(BeamerLoadingState state) {
        Intrinsics.checkNotNullParameter(state, "state");
        this.loadingStateFlow.setValue(state);
    }

    public final void reloadBeamerWebView() {
        setLoadingState(BeamerLoadingState.IsLoading);
        Function0<Unit> function0 = this.onReloadPage;
        if (function0 != null) {
            function0.invoke();
        }
    }
}
