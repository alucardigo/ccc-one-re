package com.cccis.cccone.views.repairMethods;

import android.net.Uri;
import android.webkit.JavascriptInterface;
import androidx.lifecycle.ViewModel;
import com.cccis.cccone.app.AppViewModel;
import com.cccis.cccone.constants.EventNames;
import com.cccis.cccone.p002domainobjects.Vehicle;
import com.cccis.cccone.xrfmobile.services.environment.RepairMethodsConfig;
import com.cccis.framework.core.android.net.NetworkConnectivityService;
import com.cccis.framework.core.common.analytics.IAnalyticsService;
import com.cccis.framework.core.common.api.Tracer;
import com.google.android.gms.common.internal.ImagesContract;
import com.google.gson.Gson;
import io.ktor.http.LinkHeader;
import j$.util.DesugarTimeZone;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: RepairMethodsViewModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u008c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001BY\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0011\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b\u0014\u0010\u0015J\u0006\u00109\u001a\u00020\u0013J\u000e\u0010:\u001a\u00020!2\u0006\u0010;\u001a\u00020<J\u0014\u0010=\u001a\u00020\u00132\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0002J\u000e\u0010>\u001a\u00020!2\u0006\u0010?\u001a\u00020\u0013J\u000e\u0010@\u001a\u00020!2\u0006\u0010?\u001a\u00020\u0013J\u000e\u0010A\u001a\u00020!2\u0006\u0010B\u001a\u00020\u0013J\u0006\u0010C\u001a\u00020!J\u0010\u0010D\u001a\u00020!2\b\u0010?\u001a\u0004\u0018\u00010\u0013J\u0006\u0010E\u001a\u00020!J\u000e\u0010F\u001a\u00020!2\u0006\u0010G\u001a\u00020\u0013J\u0012\u0010H\u001a\u00020!2\b\b\u0002\u0010I\u001a\u00020<H\u0002J\u000e\u0010J\u001a\u00020!2\u0006\u0010?\u001a\u00020\u0013J\u0012\u0010K\u001a\u00020!2\b\u0010L\u001a\u0004\u0018\u00010\u0013H\u0002J\b\u0010M\u001a\u00020!H\u0002J\b\u0010N\u001a\u00020!H\u0002J\u0010\u0010O\u001a\u00020<2\u0006\u0010?\u001a\u00020\u0013H\u0002J\u0010\u0010P\u001a\u00020!2\u0006\u0010Q\u001a\u00020RH\u0002J\u001a\u0010S\u001a\u0004\u0018\u00010\u00132\u0006\u0010T\u001a\u00020\u00132\u0006\u0010U\u001a\u00020\u0013H\u0002J\b\u0010V\u001a\u00020!H\u0002J\u0010\u0010W\u001a\u00020!2\u0006\u0010Q\u001a\u00020XH\u0002J\u0010\u0010Y\u001a\u00020!2\u0006\u0010Q\u001a\u00020ZH\u0002J\u0010\u0010[\u001a\u00020!2\u0006\u0010Q\u001a\u00020\\H\u0002J\u0010\u0010]\u001a\u00020!2\u0006\u0010Q\u001a\u00020\u0013H\u0007J\u0006\u0010^\u001a\u00020!J\u000e\u0010_\u001a\u00020!2\u0006\u0010?\u001a\u00020\u0013J\u0010\u0010`\u001a\u00020\u00132\u0006\u0010?\u001a\u00020\u0013H\u0002J\u0006\u0010a\u001a\u00020!J\u0006\u0010b\u001a\u00020<J\u0006\u0010c\u001a\u00020!R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0015\u0010\u0010\u001a\u0004\u0018\u00010\u0011¢\u0006\n\n\u0002\u0010\u001e\u001a\u0004\b\u001c\u0010\u001dR\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\"\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020!\u0018\u00010 X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R(\u0010&\u001a\u0010\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020!\u0018\u00010'X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R(\u0010,\u001a\u0010\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020!\u0018\u00010'X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b-\u0010)\"\u0004\b.\u0010+R(\u0010/\u001a\u0010\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020!\u0018\u00010'X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b0\u0010)\"\u0004\b1\u0010+R\u0014\u00102\u001a\b\u0012\u0004\u0012\u00020403X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u00105\u001a\b\u0012\u0004\u0012\u00020406¢\u0006\b\n\u0000\u001a\u0004\b7\u00108¨\u0006d"}, d2 = {"Lcom/cccis/cccone/views/repairMethods/RepairMethodsViewModel;", "Landroidx/lifecycle/ViewModel;", "repairMethodsService", "Lcom/cccis/cccone/views/repairMethods/IRepairMethodsService;", "repairMethodsCache", "Lcom/cccis/cccone/views/repairMethods/RepairMethodsCache;", "config", "Lcom/cccis/cccone/xrfmobile/services/environment/RepairMethodsConfig;", "appViewModel", "Lcom/cccis/cccone/app/AppViewModel;", "analyticsService", "Lcom/cccis/framework/core/common/analytics/IAnalyticsService;", "networkConnectivityService", "Lcom/cccis/framework/core/android/net/NetworkConnectivityService;", "vehicle", "Lcom/cccis/cccone/domainobjects/Vehicle;", "workfileId", "", "searchTerm", "", "<init>", "(Lcom/cccis/cccone/views/repairMethods/IRepairMethodsService;Lcom/cccis/cccone/views/repairMethods/RepairMethodsCache;Lcom/cccis/cccone/xrfmobile/services/environment/RepairMethodsConfig;Lcom/cccis/cccone/app/AppViewModel;Lcom/cccis/framework/core/common/analytics/IAnalyticsService;Lcom/cccis/framework/core/android/net/NetworkConnectivityService;Lcom/cccis/cccone/domainobjects/Vehicle;Ljava/lang/Long;Ljava/lang/String;)V", "getAnalyticsService", "()Lcom/cccis/framework/core/common/analytics/IAnalyticsService;", "getNetworkConnectivityService", "()Lcom/cccis/framework/core/android/net/NetworkConnectivityService;", "getVehicle", "()Lcom/cccis/cccone/domainobjects/Vehicle;", "getWorkfileId", "()Ljava/lang/Long;", "Ljava/lang/Long;", "onPrintHtml", "Lkotlin/Function0;", "", "getOnPrintHtml", "()Lkotlin/jvm/functions/Function0;", "setOnPrintHtml", "(Lkotlin/jvm/functions/Function0;)V", "onRunScript", "Lkotlin/Function1;", "getOnRunScript", "()Lkotlin/jvm/functions/Function1;", "setOnRunScript", "(Lkotlin/jvm/functions/Function1;)V", "onRunDetailScript", "getOnRunDetailScript", "setOnRunDetailScript", "onReloadPage", "getOnReloadPage", "setOnReloadPage", "_uiState", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/cccis/cccone/views/repairMethods/RepairMethodsState;", "uiState", "Lkotlinx/coroutines/flow/StateFlow;", "getUiState", "()Lkotlinx/coroutines/flow/StateFlow;", "getScriptContents", "setSearchInProgress", "isSearching", "", "generateRepairMethodsUrl", "reloadPage", ImagesContract.URL, "setBaseUrl", "setTitle", LinkHeader.Parameters.Title, "navigateBackToMainView", "setSelectedArticleUrl", "onSearchPressed", "onSearchTermChanged", "value", "configureView", "enableSearch", "onMainUrlLoaded", "cacheVehicleId", "vehicleId", "showLoadingCloud", "hideLoadingCloud", "onModelSelectLoaded", "onUrlChangedMessageReceived", "message", "Lcom/cccis/cccone/views/repairMethods/UrlChangedMessage;", "getQueryParamValue", "urlString", "name", "onDetailViewLoaded", "onErrorMessageReceived", "Lcom/cccis/cccone/views/repairMethods/JavascriptErrorMessage;", "onDocumentHeaderChangedMessageReceived", "Lcom/cccis/cccone/views/repairMethods/DocumentHeaderChangedMessage;", "onPrintDocumentMessageReceived", "Lcom/cccis/cccone/views/repairMethods/PrintDocumentMessage;", "postMessage", "onSearchBarFocused", "onUrlChanged", "removeSearchTerm", "onClearSearch", "isDeviceOffline", "trackCloseDuringLoad", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class RepairMethodsViewModel extends ViewModel {
    public static final int $stable = 8;
    private final MutableStateFlow<RepairMethodsState> _uiState;
    private final IAnalyticsService analyticsService;
    private final AppViewModel appViewModel;
    private final RepairMethodsConfig config;
    private final NetworkConnectivityService networkConnectivityService;
    private Function0<Unit> onPrintHtml;
    private Function1<? super String, Unit> onReloadPage;
    private Function1<? super String, Unit> onRunDetailScript;
    private Function1<? super String, Unit> onRunScript;
    private final RepairMethodsCache repairMethodsCache;
    private final IRepairMethodsService repairMethodsService;
    private final String searchTerm;
    private final StateFlow<RepairMethodsState> uiState;
    private final Vehicle vehicle;
    private final Long workfileId;

    public RepairMethodsViewModel(IRepairMethodsService repairMethodsService, RepairMethodsCache repairMethodsCache, RepairMethodsConfig config, AppViewModel appViewModel, IAnalyticsService analyticsService, NetworkConnectivityService networkConnectivityService, Vehicle vehicle, Long l, String str) throws RepairMethodsErrorMissingParameter {
        Intrinsics.checkNotNullParameter(repairMethodsService, "repairMethodsService");
        Intrinsics.checkNotNullParameter(repairMethodsCache, "repairMethodsCache");
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(appViewModel, "appViewModel");
        Intrinsics.checkNotNullParameter(analyticsService, "analyticsService");
        Intrinsics.checkNotNullParameter(networkConnectivityService, "networkConnectivityService");
        this.repairMethodsService = repairMethodsService;
        this.repairMethodsCache = repairMethodsCache;
        this.config = config;
        this.appViewModel = appViewModel;
        this.analyticsService = analyticsService;
        this.networkConnectivityService = networkConnectivityService;
        this.vehicle = vehicle;
        this.workfileId = l;
        this.searchTerm = str;
        MutableStateFlow<RepairMethodsState> MutableStateFlow = StateFlowKt.MutableStateFlow(new RepairMethodsState(null, false, false, false, null, null, null, null, null, null, null, false, false, false, false, 32767, null));
        this._uiState = MutableStateFlow;
        this.uiState = FlowKt.asStateFlow(MutableStateFlow);
        generateRepairMethodsUrl(str);
    }

    public /* synthetic */ RepairMethodsViewModel(IRepairMethodsService iRepairMethodsService, RepairMethodsCache repairMethodsCache, RepairMethodsConfig repairMethodsConfig, AppViewModel appViewModel, IAnalyticsService iAnalyticsService, NetworkConnectivityService networkConnectivityService, Vehicle vehicle, Long l, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(iRepairMethodsService, repairMethodsCache, repairMethodsConfig, appViewModel, iAnalyticsService, networkConnectivityService, vehicle, (i & 128) != 0 ? null : l, (i & 256) != 0 ? null : str);
    }

    public final IAnalyticsService getAnalyticsService() {
        return this.analyticsService;
    }

    public final NetworkConnectivityService getNetworkConnectivityService() {
        return this.networkConnectivityService;
    }

    public final Vehicle getVehicle() {
        return this.vehicle;
    }

    public final Long getWorkfileId() {
        return this.workfileId;
    }

    public final Function0<Unit> getOnPrintHtml() {
        return this.onPrintHtml;
    }

    public final void setOnPrintHtml(Function0<Unit> function0) {
        this.onPrintHtml = function0;
    }

    public final Function1<String, Unit> getOnRunScript() {
        return this.onRunScript;
    }

    public final void setOnRunScript(Function1<? super String, Unit> function1) {
        this.onRunScript = function1;
    }

    public final Function1<String, Unit> getOnRunDetailScript() {
        return this.onRunDetailScript;
    }

    public final void setOnRunDetailScript(Function1<? super String, Unit> function1) {
        this.onRunDetailScript = function1;
    }

    public final Function1<String, Unit> getOnReloadPage() {
        return this.onReloadPage;
    }

    public final void setOnReloadPage(Function1<? super String, Unit> function1) {
        this.onReloadPage = function1;
    }

    public final StateFlow<RepairMethodsState> getUiState() {
        return this.uiState;
    }

    public final String getScriptContents() {
        return this.repairMethodsService.getScriptFileContents();
    }

    public final void setSearchInProgress(boolean isSearching) {
        MutableStateFlow<RepairMethodsState> mutableStateFlow = this._uiState;
        RepairMethodsState value = mutableStateFlow.getValue();
        mutableStateFlow.setValue(value.copy((24573 & 1) != 0 ? value.baseUrl : null, (24573 & 2) != 0 ? value.isSearchAllowed : false, (24573 & 4) != 0 ? value.didPerformSearch : false, (24573 & 8) != 0 ? value.isSearchInProgress : isSearching, (24573 & 16) != 0 ? value.searchTerm : null, (24573 & 32) != 0 ? value.lastSearchUrl : null, (24573 & 64) != 0 ? value.mainUrl : null, (24573 & 128) != 0 ? value.repairMethodsUrl : null, (24573 & 256) != 0 ? value.modelSelectUrl : null, (24573 & 512) != 0 ? value.title : null, (24573 & 1024) != 0 ? value.selectedArticleUrl : null, (24573 & 2048) != 0 ? value.didShowModelSelectView : false, (24573 & 4096) != 0 ? value.didShowDetailView : false, (24573 & 8192) != 0 ? value.shouldShowLoadingCloud : false, (24573 & 16384) != 0 ? value.didAutoSelectModel : false));
    }

    static /* synthetic */ String generateRepairMethodsUrl$default(RepairMethodsViewModel repairMethodsViewModel, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        return repairMethodsViewModel.generateRepairMethodsUrl(str);
    }

    private final String generateRepairMethodsUrl(String searchTerm) throws RepairMethodsErrorMissingParameter {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("MM/dd/yyyy hh:mm:ss a", Locale.getDefault());
        simpleDateFormat.setTimeZone(DesugarTimeZone.getTimeZone("UTC"));
        String str = simpleDateFormat.format(new Date());
        RepairMethodsUrlBuilder config = new RepairMethodsUrlBuilder().setConfig(this.config);
        String selectedRfLicenseNumber = this.appViewModel.getSelectedRfLicenseNumber();
        Intrinsics.checkNotNullExpressionValue(selectedRfLicenseNumber, "getSelectedRfLicenseNumber(...)");
        String strValueOf = String.valueOf(this.appViewModel.getUserId());
        Vehicle vehicle = this.vehicle;
        Intrinsics.checkNotNull(str);
        String strBuild = config.setParams(new GetRepairMethodsRequest(selectedRfLicenseNumber, strValueOf, vehicle, str, null, null, null, searchTerm)).build();
        MutableStateFlow<RepairMethodsState> mutableStateFlow = this._uiState;
        RepairMethodsState value = mutableStateFlow.getValue();
        mutableStateFlow.setValue(value.copy((24573 & 1) != 0 ? value.baseUrl : strBuild, (24573 & 2) != 0 ? value.isSearchAllowed : false, (24573 & 4) != 0 ? value.didPerformSearch : false, (24573 & 8) != 0 ? value.isSearchInProgress : false, (24573 & 16) != 0 ? value.searchTerm : searchTerm == null ? "" : searchTerm, (24573 & 32) != 0 ? value.lastSearchUrl : null, (24573 & 64) != 0 ? value.mainUrl : null, (24573 & 128) != 0 ? value.repairMethodsUrl : strBuild, (24573 & 256) != 0 ? value.modelSelectUrl : null, (24573 & 512) != 0 ? value.title : null, (24573 & 1024) != 0 ? value.selectedArticleUrl : null, (24573 & 2048) != 0 ? value.didShowModelSelectView : false, (24573 & 4096) != 0 ? value.didShowDetailView : false, (24573 & 8192) != 0 ? value.shouldShowLoadingCloud : true, (24573 & 16384) != 0 ? value.didAutoSelectModel : false));
        return strBuild;
    }

    public final void reloadPage(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        setBaseUrl(url);
        Function1<? super String, Unit> function1 = this.onReloadPage;
        if (function1 != null) {
            function1.invoke(url);
        }
    }

    public final void setBaseUrl(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        MutableStateFlow<RepairMethodsState> mutableStateFlow = this._uiState;
        RepairMethodsState value = mutableStateFlow.getValue();
        mutableStateFlow.setValue(value.copy((24573 & 1) != 0 ? value.baseUrl : url, (24573 & 2) != 0 ? value.isSearchAllowed : false, (24573 & 4) != 0 ? value.didPerformSearch : false, (24573 & 8) != 0 ? value.isSearchInProgress : false, (24573 & 16) != 0 ? value.searchTerm : null, (24573 & 32) != 0 ? value.lastSearchUrl : null, (24573 & 64) != 0 ? value.mainUrl : null, (24573 & 128) != 0 ? value.repairMethodsUrl : null, (24573 & 256) != 0 ? value.modelSelectUrl : null, (24573 & 512) != 0 ? value.title : null, (24573 & 1024) != 0 ? value.selectedArticleUrl : null, (24573 & 2048) != 0 ? value.didShowModelSelectView : false, (24573 & 4096) != 0 ? value.didShowDetailView : false, (24573 & 8192) != 0 ? value.shouldShowLoadingCloud : false, (24573 & 16384) != 0 ? value.didAutoSelectModel : false));
    }

    public final void setTitle(String title) {
        Intrinsics.checkNotNullParameter(title, "title");
        MutableStateFlow<RepairMethodsState> mutableStateFlow = this._uiState;
        RepairMethodsState value = mutableStateFlow.getValue();
        mutableStateFlow.setValue(value.copy((24573 & 1) != 0 ? value.baseUrl : null, (24573 & 2) != 0 ? value.isSearchAllowed : false, (24573 & 4) != 0 ? value.didPerformSearch : false, (24573 & 8) != 0 ? value.isSearchInProgress : false, (24573 & 16) != 0 ? value.searchTerm : null, (24573 & 32) != 0 ? value.lastSearchUrl : null, (24573 & 64) != 0 ? value.mainUrl : null, (24573 & 128) != 0 ? value.repairMethodsUrl : null, (24573 & 256) != 0 ? value.modelSelectUrl : null, (24573 & 512) != 0 ? value.title : title, (24573 & 1024) != 0 ? value.selectedArticleUrl : null, (24573 & 2048) != 0 ? value.didShowModelSelectView : false, (24573 & 4096) != 0 ? value.didShowDetailView : false, (24573 & 8192) != 0 ? value.shouldShowLoadingCloud : false, (24573 & 16384) != 0 ? value.didAutoSelectModel : false));
    }

    public final void navigateBackToMainView() {
        setSelectedArticleUrl(null);
        configureView(true);
        MutableStateFlow<RepairMethodsState> mutableStateFlow = this._uiState;
        RepairMethodsState value = mutableStateFlow.getValue();
        mutableStateFlow.setValue(value.copy((24573 & 1) != 0 ? value.baseUrl : null, (24573 & 2) != 0 ? value.isSearchAllowed : false, (24573 & 4) != 0 ? value.didPerformSearch : false, (24573 & 8) != 0 ? value.isSearchInProgress : false, (24573 & 16) != 0 ? value.searchTerm : null, (24573 & 32) != 0 ? value.lastSearchUrl : null, (24573 & 64) != 0 ? value.mainUrl : null, (24573 & 128) != 0 ? value.repairMethodsUrl : null, (24573 & 256) != 0 ? value.modelSelectUrl : null, (24573 & 512) != 0 ? value.title : null, (24573 & 1024) != 0 ? value.selectedArticleUrl : null, (24573 & 2048) != 0 ? value.didShowModelSelectView : false, (24573 & 4096) != 0 ? value.didShowDetailView : false, (24573 & 8192) != 0 ? value.shouldShowLoadingCloud : false, (24573 & 16384) != 0 ? value.didAutoSelectModel : false));
        Function1<? super String, Unit> function1 = this.onRunScript;
        if (function1 != null) {
            function1.invoke("configureSideNavView();");
        }
    }

    public final void setSelectedArticleUrl(String url) {
        MutableStateFlow<RepairMethodsState> mutableStateFlow = this._uiState;
        RepairMethodsState value = mutableStateFlow.getValue();
        mutableStateFlow.setValue(value.copy((24573 & 1) != 0 ? value.baseUrl : null, (24573 & 2) != 0 ? value.isSearchAllowed : false, (24573 & 4) != 0 ? value.didPerformSearch : false, (24573 & 8) != 0 ? value.isSearchInProgress : false, (24573 & 16) != 0 ? value.searchTerm : null, (24573 & 32) != 0 ? value.lastSearchUrl : null, (24573 & 64) != 0 ? value.mainUrl : null, (24573 & 128) != 0 ? value.repairMethodsUrl : null, (24573 & 256) != 0 ? value.modelSelectUrl : null, (24573 & 512) != 0 ? value.title : null, (24573 & 1024) != 0 ? value.selectedArticleUrl : url, (24573 & 2048) != 0 ? value.didShowModelSelectView : false, (24573 & 4096) != 0 ? value.didShowDetailView : false, (24573 & 8192) != 0 ? value.shouldShowLoadingCloud : false, (24573 & 16384) != 0 ? value.didAutoSelectModel : false));
        if (url == null) {
            MutableStateFlow<RepairMethodsState> mutableStateFlow2 = this._uiState;
            RepairMethodsState value2 = mutableStateFlow2.getValue();
            mutableStateFlow2.setValue(value2.copy((24573 & 1) != 0 ? value2.baseUrl : null, (24573 & 2) != 0 ? value2.isSearchAllowed : false, (24573 & 4) != 0 ? value2.didPerformSearch : false, (24573 & 8) != 0 ? value2.isSearchInProgress : false, (24573 & 16) != 0 ? value2.searchTerm : null, (24573 & 32) != 0 ? value2.lastSearchUrl : null, (24573 & 64) != 0 ? value2.mainUrl : null, (24573 & 128) != 0 ? value2.repairMethodsUrl : null, (24573 & 256) != 0 ? value2.modelSelectUrl : null, (24573 & 512) != 0 ? value2.title : EventNames.Categories.EVENT_CATEGORY_REPAIR_METHODS, (24573 & 1024) != 0 ? value2.selectedArticleUrl : null, (24573 & 2048) != 0 ? value2.didShowModelSelectView : false, (24573 & 4096) != 0 ? value2.didShowDetailView : false, (24573 & 8192) != 0 ? value2.shouldShowLoadingCloud : false, (24573 & 16384) != 0 ? value2.didAutoSelectModel : false));
        }
    }

    public final void onSearchPressed() {
        this.analyticsService.mo11317trackEvent(EventNames.Categories.EVENT_CATEGORY_REPAIR_METHODS, EventNames.EVENT_NAME_REPAIR_METHODS_SEARCH, null);
        String str = this.uiState.getValue().getMainUrl() + "&searchTerm=" + Uri.encode(this._uiState.getValue().getSearchTerm());
        if (Intrinsics.areEqual(this._uiState.getValue().getLastSearchUrl(), str)) {
            return;
        }
        MutableStateFlow<RepairMethodsState> mutableStateFlow = this._uiState;
        RepairMethodsState value = mutableStateFlow.getValue();
        mutableStateFlow.setValue(value.copy((24573 & 1) != 0 ? value.baseUrl : str, (24573 & 2) != 0 ? value.isSearchAllowed : false, (24573 & 4) != 0 ? value.didPerformSearch : true, (24573 & 8) != 0 ? value.isSearchInProgress : true, (24573 & 16) != 0 ? value.searchTerm : null, (24573 & 32) != 0 ? value.lastSearchUrl : str, (24573 & 64) != 0 ? value.mainUrl : null, (24573 & 128) != 0 ? value.repairMethodsUrl : null, (24573 & 256) != 0 ? value.modelSelectUrl : null, (24573 & 512) != 0 ? value.title : null, (24573 & 1024) != 0 ? value.selectedArticleUrl : null, (24573 & 2048) != 0 ? value.didShowModelSelectView : false, (24573 & 4096) != 0 ? value.didShowDetailView : false, (24573 & 8192) != 0 ? value.shouldShowLoadingCloud : true, (24573 & 16384) != 0 ? value.didAutoSelectModel : false));
    }

    public final void onSearchTermChanged(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        MutableStateFlow<RepairMethodsState> mutableStateFlow = this._uiState;
        RepairMethodsState value2 = mutableStateFlow.getValue();
        mutableStateFlow.setValue(value2.copy((24573 & 1) != 0 ? value2.baseUrl : null, (24573 & 2) != 0 ? value2.isSearchAllowed : false, (24573 & 4) != 0 ? value2.didPerformSearch : false, (24573 & 8) != 0 ? value2.isSearchInProgress : false, (24573 & 16) != 0 ? value2.searchTerm : value, (24573 & 32) != 0 ? value2.lastSearchUrl : null, (24573 & 64) != 0 ? value2.mainUrl : null, (24573 & 128) != 0 ? value2.repairMethodsUrl : null, (24573 & 256) != 0 ? value2.modelSelectUrl : null, (24573 & 512) != 0 ? value2.title : null, (24573 & 1024) != 0 ? value2.selectedArticleUrl : null, (24573 & 2048) != 0 ? value2.didShowModelSelectView : false, (24573 & 4096) != 0 ? value2.didShowDetailView : false, (24573 & 8192) != 0 ? value2.shouldShowLoadingCloud : false, (24573 & 16384) != 0 ? value2.didAutoSelectModel : false));
    }

    static /* synthetic */ void configureView$default(RepairMethodsViewModel repairMethodsViewModel, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        repairMethodsViewModel.configureView(z);
    }

    private final void configureView(boolean enableSearch) {
        MutableStateFlow<RepairMethodsState> mutableStateFlow = this._uiState;
        RepairMethodsState value = mutableStateFlow.getValue();
        mutableStateFlow.setValue(value.copy((24573 & 1) != 0 ? value.baseUrl : null, (24573 & 2) != 0 ? value.isSearchAllowed : enableSearch, (24573 & 4) != 0 ? value.didPerformSearch : false, (24573 & 8) != 0 ? value.isSearchInProgress : false, (24573 & 16) != 0 ? value.searchTerm : null, (24573 & 32) != 0 ? value.lastSearchUrl : null, (24573 & 64) != 0 ? value.mainUrl : null, (24573 & 128) != 0 ? value.repairMethodsUrl : null, (24573 & 256) != 0 ? value.modelSelectUrl : null, (24573 & 512) != 0 ? value.title : null, (24573 & 1024) != 0 ? value.selectedArticleUrl : null, (24573 & 2048) != 0 ? value.didShowModelSelectView : false, (24573 & 4096) != 0 ? value.didShowDetailView : false, (24573 & 8192) != 0 ? value.shouldShowLoadingCloud : this._uiState.getValue().isSearchInProgress(), (24573 & 16384) != 0 ? value.didAutoSelectModel : false));
    }

    public final void onMainUrlLoaded(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        Function1<? super String, Unit> function1 = this.onRunScript;
        if (function1 != null) {
            function1.invoke("configureSideNavView();");
        }
        Tracer.traceDebugC("RepairMethods", "Repair methods main view loaded.  Reconfigured side nav view via script", new Object[0]);
        if (this._uiState.getValue().getMainUrl() != null) {
            return;
        }
        MutableStateFlow<RepairMethodsState> mutableStateFlow = this._uiState;
        RepairMethodsState value = mutableStateFlow.getValue();
        mutableStateFlow.setValue(value.copy((24573 & 1) != 0 ? value.baseUrl : null, (24573 & 2) != 0 ? value.isSearchAllowed : false, (24573 & 4) != 0 ? value.didPerformSearch : false, (24573 & 8) != 0 ? value.isSearchInProgress : false, (24573 & 16) != 0 ? value.searchTerm : null, (24573 & 32) != 0 ? value.lastSearchUrl : null, (24573 & 64) != 0 ? value.mainUrl : removeSearchTerm(url), (24573 & 128) != 0 ? value.repairMethodsUrl : null, (24573 & 256) != 0 ? value.modelSelectUrl : null, (24573 & 512) != 0 ? value.title : null, (24573 & 1024) != 0 ? value.selectedArticleUrl : null, (24573 & 2048) != 0 ? value.didShowModelSelectView : false, (24573 & 4096) != 0 ? value.didShowDetailView : false, (24573 & 8192) != 0 ? value.shouldShowLoadingCloud : false, (24573 & 16384) != 0 ? value.didAutoSelectModel : false));
        cacheVehicleId(getQueryParamValue(url, "vehicleId"));
        if (this._uiState.getValue().getDidShowModelSelectView() && this._uiState.getValue().getModelSelectUrl() != null) {
            this.analyticsService.mo11317trackEvent(EventNames.Categories.EVENT_CATEGORY_REPAIR_METHODS, EventNames.EVENT_NAME_REPAIR_METHODS_MODEL_SELECT, null);
        }
        configureView(true);
    }

    private final void cacheVehicleId(String vehicleId) {
        Vehicle vehicle = this.vehicle;
        String str = vehicle != null ? vehicle.cccRefID : null;
        if (vehicleId == null || str == null) {
            return;
        }
        this.repairMethodsCache.setVehicleId(vehicleId, str);
    }

    private final void showLoadingCloud() {
        MutableStateFlow<RepairMethodsState> mutableStateFlow = this._uiState;
        RepairMethodsState value = mutableStateFlow.getValue();
        mutableStateFlow.setValue(value.copy((24573 & 1) != 0 ? value.baseUrl : null, (24573 & 2) != 0 ? value.isSearchAllowed : false, (24573 & 4) != 0 ? value.didPerformSearch : false, (24573 & 8) != 0 ? value.isSearchInProgress : false, (24573 & 16) != 0 ? value.searchTerm : null, (24573 & 32) != 0 ? value.lastSearchUrl : null, (24573 & 64) != 0 ? value.mainUrl : null, (24573 & 128) != 0 ? value.repairMethodsUrl : null, (24573 & 256) != 0 ? value.modelSelectUrl : null, (24573 & 512) != 0 ? value.title : null, (24573 & 1024) != 0 ? value.selectedArticleUrl : null, (24573 & 2048) != 0 ? value.didShowModelSelectView : false, (24573 & 4096) != 0 ? value.didShowDetailView : false, (24573 & 8192) != 0 ? value.shouldShowLoadingCloud : true, (24573 & 16384) != 0 ? value.didAutoSelectModel : false));
    }

    private final void hideLoadingCloud() {
        MutableStateFlow<RepairMethodsState> mutableStateFlow = this._uiState;
        RepairMethodsState value = mutableStateFlow.getValue();
        mutableStateFlow.setValue(value.copy((24573 & 1) != 0 ? value.baseUrl : null, (24573 & 2) != 0 ? value.isSearchAllowed : false, (24573 & 4) != 0 ? value.didPerformSearch : false, (24573 & 8) != 0 ? value.isSearchInProgress : false, (24573 & 16) != 0 ? value.searchTerm : null, (24573 & 32) != 0 ? value.lastSearchUrl : null, (24573 & 64) != 0 ? value.mainUrl : null, (24573 & 128) != 0 ? value.repairMethodsUrl : null, (24573 & 256) != 0 ? value.modelSelectUrl : null, (24573 & 512) != 0 ? value.title : null, (24573 & 1024) != 0 ? value.selectedArticleUrl : null, (24573 & 2048) != 0 ? value.didShowModelSelectView : false, (24573 & 4096) != 0 ? value.didShowDetailView : false, (24573 & 8192) != 0 ? value.shouldShowLoadingCloud : false, (24573 & 16384) != 0 ? value.didAutoSelectModel : false));
    }

    private final boolean onModelSelectLoaded(String url) {
        String str;
        Tracer.traceDebugC("RepairMethods", "Repair methods select model view loaded", new Object[0]);
        MutableStateFlow<RepairMethodsState> mutableStateFlow = this._uiState;
        RepairMethodsState value = mutableStateFlow.getValue();
        mutableStateFlow.setValue(value.copy((24573 & 1) != 0 ? value.baseUrl : null, (24573 & 2) != 0 ? value.isSearchAllowed : false, (24573 & 4) != 0 ? value.didPerformSearch : false, (24573 & 8) != 0 ? value.isSearchInProgress : false, (24573 & 16) != 0 ? value.searchTerm : null, (24573 & 32) != 0 ? value.lastSearchUrl : null, (24573 & 64) != 0 ? value.mainUrl : null, (24573 & 128) != 0 ? value.repairMethodsUrl : null, (24573 & 256) != 0 ? value.modelSelectUrl : url, (24573 & 512) != 0 ? value.title : null, (24573 & 1024) != 0 ? value.selectedArticleUrl : null, (24573 & 2048) != 0 ? value.didShowModelSelectView : true, (24573 & 4096) != 0 ? value.didShowDetailView : false, (24573 & 8192) != 0 ? value.shouldShowLoadingCloud : false, (24573 & 16384) != 0 ? value.didAutoSelectModel : false));
        configureView(false);
        if (!this._uiState.getValue().getDidAutoSelectModel()) {
            RepairMethodsCache repairMethodsCache = this.repairMethodsCache;
            Vehicle vehicle = this.vehicle;
            if (vehicle == null || (str = vehicle.cccRefID) == null) {
                str = "";
            }
            String vehicleId = repairMethodsCache.getVehicleId(str);
            if (vehicleId != null) {
                showLoadingCloud();
                String str2 = url + "&vehicleId=" + vehicleId;
                Tracer.traceDebugC("RepairMethods", "Loading auto-selected vehicle model: url: " + str2, new Object[0]);
                MutableStateFlow<RepairMethodsState> mutableStateFlow2 = this._uiState;
                RepairMethodsState value2 = mutableStateFlow2.getValue();
                mutableStateFlow2.setValue(value2.copy((24573 & 1) != 0 ? value2.baseUrl : str2, (24573 & 2) != 0 ? value2.isSearchAllowed : false, (24573 & 4) != 0 ? value2.didPerformSearch : false, (24573 & 8) != 0 ? value2.isSearchInProgress : false, (24573 & 16) != 0 ? value2.searchTerm : null, (24573 & 32) != 0 ? value2.lastSearchUrl : null, (24573 & 64) != 0 ? value2.mainUrl : null, (24573 & 128) != 0 ? value2.repairMethodsUrl : null, (24573 & 256) != 0 ? value2.modelSelectUrl : null, (24573 & 512) != 0 ? value2.title : null, (24573 & 1024) != 0 ? value2.selectedArticleUrl : null, (24573 & 2048) != 0 ? value2.didShowModelSelectView : false, (24573 & 4096) != 0 ? value2.didShowDetailView : false, (24573 & 8192) != 0 ? value2.shouldShowLoadingCloud : false, (24573 & 16384) != 0 ? value2.didAutoSelectModel : true));
                return true;
            }
        }
        return false;
    }

    private final void onUrlChangedMessageReceived(UrlChangedMessage message) {
        String url = message.getUrl();
        setBaseUrl(url);
        String str = url;
        if (StringsKt.contains$default((CharSequence) str, (CharSequence) "articleIdTrail=", false, 2, (Object) null)) {
            this.analyticsService.mo11317trackEvent(EventNames.Categories.EVENT_CATEGORY_REPAIR_METHODS, EventNames.EVENT_NAME_REPAIR_METHODS_SHOW_DETAILS, null);
            MutableStateFlow<RepairMethodsState> mutableStateFlow = this._uiState;
            RepairMethodsState value = mutableStateFlow.getValue();
            mutableStateFlow.setValue(value.copy((24573 & 1) != 0 ? value.baseUrl : null, (24573 & 2) != 0 ? value.isSearchAllowed : false, (24573 & 4) != 0 ? value.didPerformSearch : false, (24573 & 8) != 0 ? value.isSearchInProgress : false, (24573 & 16) != 0 ? value.searchTerm : null, (24573 & 32) != 0 ? value.lastSearchUrl : null, (24573 & 64) != 0 ? value.mainUrl : null, (24573 & 128) != 0 ? value.repairMethodsUrl : null, (24573 & 256) != 0 ? value.modelSelectUrl : null, (24573 & 512) != 0 ? value.title : null, (24573 & 1024) != 0 ? value.selectedArticleUrl : url, (24573 & 2048) != 0 ? value.didShowModelSelectView : false, (24573 & 4096) != 0 ? value.didShowDetailView : false, (24573 & 8192) != 0 ? value.shouldShowLoadingCloud : true, (24573 & 16384) != 0 ? value.didAutoSelectModel : false));
            return;
        }
        if (StringsKt.contains$default((CharSequence) str, (CharSequence) "vehicleId=", false, 2, (Object) null)) {
            onMainUrlLoaded(url);
        } else if (StringsKt.contains$default((CharSequence) str, (CharSequence) "vehicleIdChoices=", false, 2, (Object) null)) {
            onModelSelectLoaded(url);
        }
    }

    private final String getQueryParamValue(String urlString, String name) {
        return Uri.parse(urlString).getQueryParameter(name);
    }

    private final void onDetailViewLoaded() {
        Tracer.traceDebugC("RepairMethods", "Repair methods detail view loaded", new Object[0]);
        MutableStateFlow<RepairMethodsState> mutableStateFlow = this._uiState;
        RepairMethodsState value = mutableStateFlow.getValue();
        mutableStateFlow.setValue(value.copy((24573 & 1) != 0 ? value.baseUrl : null, (24573 & 2) != 0 ? value.isSearchAllowed : false, (24573 & 4) != 0 ? value.didPerformSearch : false, (24573 & 8) != 0 ? value.isSearchInProgress : false, (24573 & 16) != 0 ? value.searchTerm : null, (24573 & 32) != 0 ? value.lastSearchUrl : null, (24573 & 64) != 0 ? value.mainUrl : null, (24573 & 128) != 0 ? value.repairMethodsUrl : null, (24573 & 256) != 0 ? value.modelSelectUrl : null, (24573 & 512) != 0 ? value.title : null, (24573 & 1024) != 0 ? value.selectedArticleUrl : null, (24573 & 2048) != 0 ? value.didShowModelSelectView : false, (24573 & 4096) != 0 ? value.didShowDetailView : true, (24573 & 8192) != 0 ? value.shouldShowLoadingCloud : false, (24573 & 16384) != 0 ? value.didAutoSelectModel : false));
    }

    private final void onErrorMessageReceived(JavascriptErrorMessage message) {
        Intrinsics.areEqual(message.getError(), "AuthenticationError");
    }

    private final void onDocumentHeaderChangedMessageReceived(DocumentHeaderChangedMessage message) {
        if (this._uiState.getValue().getDidShowDetailView()) {
            MutableStateFlow<RepairMethodsState> mutableStateFlow = this._uiState;
            RepairMethodsState value = mutableStateFlow.getValue();
            mutableStateFlow.setValue(value.copy((24573 & 1) != 0 ? value.baseUrl : null, (24573 & 2) != 0 ? value.isSearchAllowed : false, (24573 & 4) != 0 ? value.didPerformSearch : false, (24573 & 8) != 0 ? value.isSearchInProgress : false, (24573 & 16) != 0 ? value.searchTerm : null, (24573 & 32) != 0 ? value.lastSearchUrl : null, (24573 & 64) != 0 ? value.mainUrl : null, (24573 & 128) != 0 ? value.repairMethodsUrl : null, (24573 & 256) != 0 ? value.modelSelectUrl : null, (24573 & 512) != 0 ? value.title : message.getTitle(), (24573 & 1024) != 0 ? value.selectedArticleUrl : null, (24573 & 2048) != 0 ? value.didShowModelSelectView : false, (24573 & 4096) != 0 ? value.didShowDetailView : false, (24573 & 8192) != 0 ? value.shouldShowLoadingCloud : false, (24573 & 16384) != 0 ? value.didAutoSelectModel : false));
        }
    }

    private final void onPrintDocumentMessageReceived(PrintDocumentMessage message) {
        Function0<Unit> function0 = this.onPrintHtml;
        if (function0 != null) {
            function0.invoke();
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @JavascriptInterface
    public final void postMessage(String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        JavascriptMessage javascriptMessage = (JavascriptMessage) new Gson().fromJson(message, JavascriptMessage.class);
        String messageType = javascriptMessage.getMessageType();
        switch (messageType.hashCode()) {
            case 57452002:
                if (messageType.equals("UrlChangedMessage")) {
                    Object objFromJson = new Gson().fromJson(javascriptMessage.getPayload(), (Class<Object>) UrlChangedMessage.class);
                    Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
                    onUrlChangedMessageReceived((UrlChangedMessage) objFromJson);
                }
                break;
            case 798641183:
                if (messageType.equals("PrintDocumentMessage")) {
                    Object objFromJson2 = new Gson().fromJson(javascriptMessage.getPayload(), (Class<Object>) PrintDocumentMessage.class);
                    Intrinsics.checkNotNullExpressionValue(objFromJson2, "fromJson(...)");
                    onPrintDocumentMessageReceived((PrintDocumentMessage) objFromJson2);
                    break;
                }
                break;
            case 820753531:
                if (messageType.equals("DocumentHeaderChangedMessage")) {
                    Object objFromJson3 = new Gson().fromJson(javascriptMessage.getPayload(), (Class<Object>) DocumentHeaderChangedMessage.class);
                    Intrinsics.checkNotNullExpressionValue(objFromJson3, "fromJson(...)");
                    onDocumentHeaderChangedMessageReceived((DocumentHeaderChangedMessage) objFromJson3);
                    break;
                }
                break;
            case 1367556351:
                if (messageType.equals("ErrorMessage")) {
                    Object objFromJson4 = new Gson().fromJson(javascriptMessage.getPayload(), (Class<Object>) JavascriptErrorMessage.class);
                    Intrinsics.checkNotNullExpressionValue(objFromJson4, "fromJson(...)");
                    onErrorMessageReceived((JavascriptErrorMessage) objFromJson4);
                    break;
                }
                break;
        }
    }

    public final void onSearchBarFocused() {
        MutableStateFlow<RepairMethodsState> mutableStateFlow = this._uiState;
        RepairMethodsState value = mutableStateFlow.getValue();
        mutableStateFlow.setValue(value.copy((24573 & 1) != 0 ? value.baseUrl : null, (24573 & 2) != 0 ? value.isSearchAllowed : false, (24573 & 4) != 0 ? value.didPerformSearch : false, (24573 & 8) != 0 ? value.isSearchInProgress : false, (24573 & 16) != 0 ? value.searchTerm : null, (24573 & 32) != 0 ? value.lastSearchUrl : null, (24573 & 64) != 0 ? value.mainUrl : null, (24573 & 128) != 0 ? value.repairMethodsUrl : null, (24573 & 256) != 0 ? value.modelSelectUrl : null, (24573 & 512) != 0 ? value.title : null, (24573 & 1024) != 0 ? value.selectedArticleUrl : null, (24573 & 2048) != 0 ? value.didShowModelSelectView : false, (24573 & 4096) != 0 ? value.didShowDetailView : false, (24573 & 8192) != 0 ? value.shouldShowLoadingCloud : false, (24573 & 16384) != 0 ? value.didAutoSelectModel : false));
    }

    public final void onUrlChanged(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        setBaseUrl(url);
        if (Intrinsics.areEqual(url, this._uiState.getValue().getLastSearchUrl())) {
            configureView(true);
            Function1<? super String, Unit> function1 = this.onRunScript;
            if (function1 != null) {
                function1.invoke("configureSideNavView();");
            }
            MutableStateFlow<RepairMethodsState> mutableStateFlow = this._uiState;
            RepairMethodsState value = mutableStateFlow.getValue();
            mutableStateFlow.setValue(value.copy((24573 & 1) != 0 ? value.baseUrl : null, (24573 & 2) != 0 ? value.isSearchAllowed : false, (24573 & 4) != 0 ? value.didPerformSearch : false, (24573 & 8) != 0 ? value.isSearchInProgress : false, (24573 & 16) != 0 ? value.searchTerm : null, (24573 & 32) != 0 ? value.lastSearchUrl : null, (24573 & 64) != 0 ? value.mainUrl : null, (24573 & 128) != 0 ? value.repairMethodsUrl : null, (24573 & 256) != 0 ? value.modelSelectUrl : null, (24573 & 512) != 0 ? value.title : null, (24573 & 1024) != 0 ? value.selectedArticleUrl : null, (24573 & 2048) != 0 ? value.didShowModelSelectView : false, (24573 & 4096) != 0 ? value.didShowDetailView : false, (24573 & 8192) != 0 ? value.shouldShowLoadingCloud : false, (24573 & 16384) != 0 ? value.didAutoSelectModel : false));
            Tracer.traceDebugC("RepairMethods", "Repair methods search result view loaded.  Reconfigured side nav view via script", new Object[0]);
            return;
        }
        if (Intrinsics.areEqual(url, this._uiState.getValue().getSelectedArticleUrl())) {
            onDetailViewLoaded();
            return;
        }
        if (!Intrinsics.areEqual(url, this._uiState.getValue().getMainUrl())) {
            String str = url;
            if (!StringsKt.contains$default((CharSequence) str, (CharSequence) "vehicleId=", false, 2, (Object) null)) {
                if (Intrinsics.areEqual(url, this._uiState.getValue().getModelSelectUrl()) || StringsKt.contains$default((CharSequence) str, (CharSequence) "vehicleIdChoices=", false, 2, (Object) null)) {
                    onModelSelectLoaded(url);
                    return;
                }
                return;
            }
        }
        onMainUrlLoaded(url);
    }

    private final String removeSearchTerm(String url) {
        String str = url;
        int iIndexOf$default = StringsKt.indexOf$default((CharSequence) str, "&searchTerm=", 0, false, 6, (Object) null);
        int iIndexOf$default2 = StringsKt.indexOf$default((CharSequence) str, "&", iIndexOf$default + 1, false, 4, (Object) null);
        if (iIndexOf$default == -1) {
            return url;
        }
        if (iIndexOf$default2 != -1) {
            return StringsKt.removeRange((CharSequence) str, iIndexOf$default, iIndexOf$default2).toString();
        }
        return StringsKt.removeRange((CharSequence) str, iIndexOf$default, url.length()).toString();
    }

    public final void onClearSearch() {
        onSearchTermChanged("");
    }

    public final boolean isDeviceOffline() {
        return !this.networkConnectivityService.isDeviceOnline();
    }

    public final void trackCloseDuringLoad() {
        this.analyticsService.mo11317trackEvent(EventNames.Categories.EVENT_CATEGORY_REPAIR_METHODS, EventNames.EVENT_NAME_REPAIR_METHODS_CLOSE_LOAD, null);
    }
}
