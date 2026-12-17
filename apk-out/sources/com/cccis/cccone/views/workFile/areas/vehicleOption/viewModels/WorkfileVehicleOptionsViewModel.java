package com.cccis.cccone.views.workFile.areas.vehicleOption.viewModels;

import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import androidx.lifecycle.ViewModel;
import com.cccis.cccone.app.AppViewModel;
import com.cccis.cccone.app.ui.compose.component.CCCTabBarViewModel;
import com.cccis.cccone.app.ui.compose.component.CCCTabViewModel;
import com.cccis.cccone.businessLogic.IWorkfileBusinessLogic;
import com.cccis.cccone.constants.EventNames;
import com.cccis.cccone.p002domainobjects.Vehicle;
import com.cccis.cccone.p002domainobjects.estimating.vehicle.VehicleOptions;
import com.cccis.cccone.p002domainobjects.vehicleOption.VehicleOption;
import com.cccis.cccone.p002domainobjects.vehicleOption.VehicleOptionGroup;
import com.cccis.cccone.p002domainobjects.vehicleOption.VehicleOptionType;
import com.cccis.cccone.p002domainobjects.workfile.IWorkfileRepository;
import com.cccis.cccone.services.attachment.AttachmentService;
import com.cccis.cccone.services.clientFeature.IClientFeatureService;
import com.cccis.cccone.services.estimating.IEstimatingService;
import com.cccis.cccone.services.vehicleOption.VehicleOptionsService;
import com.cccis.cccone.views.vinScan.VinScanUtil;
import com.cccis.cccone.views.workFile.models.WorkFileModel;
import com.cccis.cccone.views.workFile.models.WorkfileModelKt;
import com.cccis.cccone.views.workFile.viewModels.WorkfileViewModel;
import com.cccis.framework.core.android.net.NetworkConnectivityService;
import com.cccis.framework.core.common.analytics.IAnalyticsService;
import com.cccis.framework.core.common.api.Tracer;
import com.cccis.framework.core.common.caching.FileSystemCache;
import com.google.gson.Gson;
import com.squareup.otto.Bus;
import external.sdk.pendo.io.mozilla.javascript.Token;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: WorkfileVehicleOptionsViewModel.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000æ\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010#\n\u0002\b\u0017\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B{\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\u0006\u0010\u0012\u001a\u00020\u0013\u0012\u0006\u0010\u0014\u001a\u00020\u0015\u0012\u0006\u0010\u0016\u001a\u00020\u0017\u0012\n\u0010\u0018\u001a\u0006\u0012\u0002\b\u00030\u0019\u0012\u0006\u0010\u001a\u001a\u00020\u001b\u0012\u0006\u0010\u001c\u001a\u00020\u001d¢\u0006\u0004\b\u001e\u0010\u001fJ\"\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020)2\u0006\u0010+\u001a\u00020)2\b\u0010,\u001a\u0004\u0018\u00010-H\u0002J\u0006\u0010Y\u001a\u00020)J\u0006\u0010Z\u001a\u00020[J\u000e\u0010\\\u001a\u00020]H\u0086@¢\u0006\u0002\u0010^J\u000e\u0010_\u001a\u00020)2\u0006\u0010`\u001a\u00020]J\u001e\u0010a\u001a\u00020[2\u0006\u0010`\u001a\u00020]2\f\u0010b\u001a\b\u0012\u0004\u0012\u00020-0AH\u0002J\b\u0010c\u001a\u00020[H\u0002J\u0016\u0010d\u001a\u00020[2\f\u0010e\u001a\b\u0012\u0004\u0012\u0002020AH\u0002J\u000e\u0010f\u001a\u00020[2\u0006\u0010g\u001a\u00020-J\u000e\u0010h\u001a\u00020[2\u0006\u0010i\u001a\u00020jJ\b\u0010k\u001a\u00020[H\u0002J\u0006\u0010l\u001a\u00020)J\u0006\u0010m\u001a\u00020)J\u0006\u0010n\u001a\u00020)J\f\u0010o\u001a\b\u0012\u0004\u0012\u00020-0pJ\u0006\u0010q\u001a\u00020[J\u0012\u0010r\u001a\u00020[2\n\b\u0002\u0010s\u001a\u0004\u0018\u00010-J\u000e\u0010t\u001a\u00020[2\u0006\u0010u\u001a\u00020)J\u0006\u0010v\u001a\u00020[J\t\u0010w\u001a\u00020\u0003HÂ\u0003J\t\u0010x\u001a\u00020\u0005HÂ\u0003J\t\u0010y\u001a\u00020\u0007HÂ\u0003J\t\u0010z\u001a\u00020\tHÂ\u0003J\t\u0010{\u001a\u00020\u000bHÂ\u0003J\t\u0010|\u001a\u00020\rHÂ\u0003J\t\u0010}\u001a\u00020\u000fHÂ\u0003J\t\u0010~\u001a\u00020\u0011HÂ\u0003J\t\u0010\u007f\u001a\u00020\u0013HÆ\u0003J\n\u0010\u0080\u0001\u001a\u00020\u0015HÂ\u0003J\n\u0010\u0081\u0001\u001a\u00020\u0017HÂ\u0003J\u000e\u0010\u0082\u0001\u001a\u0006\u0012\u0002\b\u00030\u0019HÂ\u0003J\n\u0010\u0083\u0001\u001a\u00020\u001bHÆ\u0003J\n\u0010\u0084\u0001\u001a\u00020\u001dHÂ\u0003J\u009a\u0001\u0010\u0085\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u00112\b\b\u0002\u0010\u0012\u001a\u00020\u00132\b\b\u0002\u0010\u0014\u001a\u00020\u00152\b\b\u0002\u0010\u0016\u001a\u00020\u00172\f\b\u0002\u0010\u0018\u001a\u0006\u0012\u0002\b\u00030\u00192\b\b\u0002\u0010\u001a\u001a\u00020\u001b2\b\b\u0002\u0010\u001c\u001a\u00020\u001dHÆ\u0001J\u0017\u0010\u0086\u0001\u001a\u00020)2\n\u0010\u0087\u0001\u001a\u0005\u0018\u00010\u0088\u0001HÖ\u0083\u0004J\f\u0010\u0089\u0001\u001a\u00030\u008a\u0001HÖ\u0081\u0004J\u000b\u0010\u008b\u0001\u001a\u00020-HÖ\u0081\u0004R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0012\u001a\u00020\u0013¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\u0018\u001a\u0006\u0012\u0002\b\u00030\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u001a\u001a\u00020\u001b¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u000e\u0010\u001c\u001a\u00020\u001dX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010$\u001a\u00020%8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b&\u0010'R\u000e\u0010.\u001a\u00020/X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u00100\u001a\b\u0012\u0004\u0012\u00020201X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u00103\u001a\b\u0012\u0004\u0012\u00020201X\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u00104\u001a\u0002058F¢\u0006\u0006\u001a\u0004\b6\u00107R\u0013\u00108\u001a\u0004\u0018\u0001098F¢\u0006\u0006\u001a\u0004\b:\u0010;R\u0014\u0010<\u001a\u00020)8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b=\u0010>R\u001a\u0010?\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020-0A0@X\u0082\u0004¢\u0006\u0002\n\u0000R\u001d\u0010B\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020-0A0C8F¢\u0006\u0006\u001a\u0004\bD\u0010ER\u001a\u0010F\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002020A0@X\u0082\u000e¢\u0006\u0002\n\u0000R\u001d\u0010G\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002020A0C8F¢\u0006\u0006\u001a\u0004\bH\u0010ER\u0014\u0010I\u001a\b\u0012\u0004\u0012\u00020)0@X\u0082\u000e¢\u0006\u0002\n\u0000R\u0017\u0010J\u001a\b\u0012\u0004\u0012\u00020)0C8F¢\u0006\u0006\u001a\u0004\bK\u0010ER\u0014\u0010L\u001a\b\u0012\u0004\u0012\u00020/0@X\u0082\u000e¢\u0006\u0002\n\u0000R\u0017\u0010M\u001a\b\u0012\u0004\u0012\u00020/0C8F¢\u0006\u0006\u001a\u0004\bN\u0010ER\u001a\u0010O\u001a\u00020PX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bQ\u0010R\"\u0004\bS\u0010TR\u0011\u0010U\u001a\u00020V¢\u0006\b\n\u0000\u001a\u0004\bW\u0010X¨\u0006\u008c\u0001"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/vehicleOption/viewModels/WorkfileVehicleOptionsViewModel;", "Landroidx/lifecycle/ViewModel;", "appViewModel", "Lcom/cccis/cccone/app/AppViewModel;", "eventBus", "Lcom/squareup/otto/Bus;", "gson", "Lcom/google/gson/Gson;", "clientFeatureService", "Lcom/cccis/cccone/services/clientFeature/IClientFeatureService;", "networkConnectivityService", "Lcom/cccis/framework/core/android/net/NetworkConnectivityService;", "workfileRepository", "Lcom/cccis/cccone/domainobjects/workfile/IWorkfileRepository;", "analyticsService", "Lcom/cccis/framework/core/common/analytics/IAnalyticsService;", "workfileBusinessLogic", "Lcom/cccis/cccone/businessLogic/IWorkfileBusinessLogic;", "wfViewModel", "Lcom/cccis/cccone/views/workFile/viewModels/WorkfileViewModel;", "vehicleOptionsService", "Lcom/cccis/cccone/services/vehicleOption/VehicleOptionsService;", "attachmentService", "Lcom/cccis/cccone/services/attachment/AttachmentService;", "fileSystemCache", "Lcom/cccis/framework/core/common/caching/FileSystemCache;", "estimatingService", "Lcom/cccis/cccone/services/estimating/IEstimatingService;", "buildSheetUtil", "Lcom/cccis/cccone/views/workFile/areas/vehicleOption/viewModels/BuildSheetUtil;", "<init>", "(Lcom/cccis/cccone/app/AppViewModel;Lcom/squareup/otto/Bus;Lcom/google/gson/Gson;Lcom/cccis/cccone/services/clientFeature/IClientFeatureService;Lcom/cccis/framework/core/android/net/NetworkConnectivityService;Lcom/cccis/cccone/domainobjects/workfile/IWorkfileRepository;Lcom/cccis/framework/core/common/analytics/IAnalyticsService;Lcom/cccis/cccone/businessLogic/IWorkfileBusinessLogic;Lcom/cccis/cccone/views/workFile/viewModels/WorkfileViewModel;Lcom/cccis/cccone/services/vehicleOption/VehicleOptionsService;Lcom/cccis/cccone/services/attachment/AttachmentService;Lcom/cccis/framework/core/common/caching/FileSystemCache;Lcom/cccis/cccone/services/estimating/IEstimatingService;Lcom/cccis/cccone/views/workFile/areas/vehicleOption/viewModels/BuildSheetUtil;)V", "getWfViewModel", "()Lcom/cccis/cccone/views/workFile/viewModels/WorkfileViewModel;", "getEstimatingService", "()Lcom/cccis/cccone/services/estimating/IEstimatingService;", "workfile", "Lcom/cccis/cccone/views/workFile/models/WorkFileModel;", "getWorkfile", "()Lcom/cccis/cccone/views/workFile/models/WorkFileModel;", "isLockedNonE01", "", "locked", "linesExist", "supNumber", "", "selectedTabType", "Lcom/cccis/cccone/views/workFile/areas/vehicleOption/viewModels/VehicleOptionsTabType;", "optionGroups", "Landroidx/compose/runtime/snapshots/SnapshotStateList;", "Lcom/cccis/cccone/views/workFile/areas/vehicleOption/viewModels/VehicleOptionsGroupModel;", "filteredOptionGroups", "workFileID", "", "getWorkFileID", "()J", "vehicle", "Lcom/cccis/cccone/domainobjects/Vehicle;", "getVehicle", "()Lcom/cccis/cccone/domainobjects/Vehicle;", "shouldDisplayOptions", "getShouldDisplayOptions", "()Z", "_expandedCardIdsList", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "expandedCardIdsList", "Lkotlinx/coroutines/flow/StateFlow;", "getExpandedCardIdsList", "()Lkotlinx/coroutines/flow/StateFlow;", "_filteredOptionGroupsFlow", "filteredOptionGroupsFlow", "getFilteredOptionGroupsFlow", "_shouldShowOptionsFlow", "shouldShowOptionsFlow", "getShouldShowOptionsFlow", "_selectedTabTypeFlow", "selectedTabTypeFlow", "getSelectedTabTypeFlow", "optionsBarViewModel", "Lcom/cccis/cccone/app/ui/compose/component/CCCTabBarViewModel;", "getOptionsBarViewModel", "()Lcom/cccis/cccone/app/ui/compose/component/CCCTabBarViewModel;", "setOptionsBarViewModel", "(Lcom/cccis/cccone/app/ui/compose/component/CCCTabBarViewModel;)V", "verViewModel", "Lcom/cccis/cccone/views/workFile/areas/vehicleOption/viewModels/VERViewModel;", "getVerViewModel", "()Lcom/cccis/cccone/views/workFile/areas/vehicleOption/viewModels/VERViewModel;", "addInstalledTab", "moveToInstalledTab", "", "loadVehicleOptionList", "Lcom/cccis/cccone/views/workFile/areas/vehicleOption/viewModels/VehicleOptionsData;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "filterAndSortVehicleOptions", "optionsData", "updateSelectionOfOptionDOList", "selectedOptionCodes", "mapRelations", "endLoadingOptions", "groups", "onCardArrowClicked", "cardId", "onTabChanged", "tabMode", "Lcom/cccis/cccone/app/ui/compose/component/CCCTabViewModel;", "updateOptionsList", "shouldCallOptions", "isVinAllowedToAdd", "isDirty", "getCurrentSelectedCodes", "", "checkAvailability", "trackEventVerClicked", "label", "trackEventVehicleOptionLoaded", "hasInstalledOptions", "trackEventVehicleOptionErrorLoading", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "copy", "equals", "other", "", "hashCode", "", "toString", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class WorkfileVehicleOptionsViewModel extends ViewModel {
    public static final int $stable = 8;
    private final MutableStateFlow<List<String>> _expandedCardIdsList;
    private MutableStateFlow<List<VehicleOptionsGroupModel>> _filteredOptionGroupsFlow;
    private MutableStateFlow<VehicleOptionsTabType> _selectedTabTypeFlow;
    private MutableStateFlow<Boolean> _shouldShowOptionsFlow;
    private final IAnalyticsService analyticsService;
    private final AppViewModel appViewModel;
    private final AttachmentService attachmentService;
    private final BuildSheetUtil buildSheetUtil;
    private final IClientFeatureService clientFeatureService;
    private final IEstimatingService estimatingService;
    private final Bus eventBus;
    private final FileSystemCache<?> fileSystemCache;
    private SnapshotStateList<VehicleOptionsGroupModel> filteredOptionGroups;
    private final Gson gson;
    private final NetworkConnectivityService networkConnectivityService;
    private SnapshotStateList<VehicleOptionsGroupModel> optionGroups;
    private CCCTabBarViewModel optionsBarViewModel;
    private VehicleOptionsTabType selectedTabType;
    private final VehicleOptionsService vehicleOptionsService;
    private final VERViewModel verViewModel;
    private final WorkfileViewModel wfViewModel;
    private final IWorkfileBusinessLogic workfileBusinessLogic;
    private final IWorkfileRepository workfileRepository;

    /* JADX INFO: renamed from: com.cccis.cccone.views.workFile.areas.vehicleOption.viewModels.WorkfileVehicleOptionsViewModel$loadVehicleOptionList$1, reason: invalid class name */
    /* JADX INFO: compiled from: WorkfileVehicleOptionsViewModel.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.workFile.areas.vehicleOption.viewModels.WorkfileVehicleOptionsViewModel", f = "WorkfileVehicleOptionsViewModel.kt", i = {1, 1}, l = {156, 160}, m = "loadVehicleOptionList", n = {"optionGroups", "installedOptions"}, nl = {157, Token.LETEXPR}, s = {"L$0", "L$1"}, v = 2)
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return WorkfileVehicleOptionsViewModel.this.loadVehicleOptionList(this);
        }
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    private final AppViewModel getAppViewModel() {
        return this.appViewModel;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    private final VehicleOptionsService getVehicleOptionsService() {
        return this.vehicleOptionsService;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    private final AttachmentService getAttachmentService() {
        return this.attachmentService;
    }

    private final FileSystemCache<?> component12() {
        return this.fileSystemCache;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    private final BuildSheetUtil getBuildSheetUtil() {
        return this.buildSheetUtil;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    private final Bus getEventBus() {
        return this.eventBus;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    private final Gson getGson() {
        return this.gson;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    private final IClientFeatureService getClientFeatureService() {
        return this.clientFeatureService;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    private final NetworkConnectivityService getNetworkConnectivityService() {
        return this.networkConnectivityService;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    private final IWorkfileRepository getWorkfileRepository() {
        return this.workfileRepository;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    private final IAnalyticsService getAnalyticsService() {
        return this.analyticsService;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    private final IWorkfileBusinessLogic getWorkfileBusinessLogic() {
        return this.workfileBusinessLogic;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final IEstimatingService getEstimatingService() {
        return this.estimatingService;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final WorkfileViewModel getWfViewModel() {
        return this.wfViewModel;
    }

    public final WorkfileVehicleOptionsViewModel copy(AppViewModel appViewModel, Bus eventBus, Gson gson, IClientFeatureService clientFeatureService, NetworkConnectivityService networkConnectivityService, IWorkfileRepository workfileRepository, IAnalyticsService analyticsService, IWorkfileBusinessLogic workfileBusinessLogic, WorkfileViewModel wfViewModel, VehicleOptionsService vehicleOptionsService, AttachmentService attachmentService, FileSystemCache<?> fileSystemCache, IEstimatingService estimatingService, BuildSheetUtil buildSheetUtil) {
        Intrinsics.checkNotNullParameter(appViewModel, "appViewModel");
        Intrinsics.checkNotNullParameter(eventBus, "eventBus");
        Intrinsics.checkNotNullParameter(gson, "gson");
        Intrinsics.checkNotNullParameter(clientFeatureService, "clientFeatureService");
        Intrinsics.checkNotNullParameter(networkConnectivityService, "networkConnectivityService");
        Intrinsics.checkNotNullParameter(workfileRepository, "workfileRepository");
        Intrinsics.checkNotNullParameter(analyticsService, "analyticsService");
        Intrinsics.checkNotNullParameter(workfileBusinessLogic, "workfileBusinessLogic");
        Intrinsics.checkNotNullParameter(wfViewModel, "wfViewModel");
        Intrinsics.checkNotNullParameter(vehicleOptionsService, "vehicleOptionsService");
        Intrinsics.checkNotNullParameter(attachmentService, "attachmentService");
        Intrinsics.checkNotNullParameter(fileSystemCache, "fileSystemCache");
        Intrinsics.checkNotNullParameter(estimatingService, "estimatingService");
        Intrinsics.checkNotNullParameter(buildSheetUtil, "buildSheetUtil");
        return new WorkfileVehicleOptionsViewModel(appViewModel, eventBus, gson, clientFeatureService, networkConnectivityService, workfileRepository, analyticsService, workfileBusinessLogic, wfViewModel, vehicleOptionsService, attachmentService, fileSystemCache, estimatingService, buildSheetUtil);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WorkfileVehicleOptionsViewModel)) {
            return false;
        }
        WorkfileVehicleOptionsViewModel workfileVehicleOptionsViewModel = (WorkfileVehicleOptionsViewModel) other;
        return Intrinsics.areEqual(this.appViewModel, workfileVehicleOptionsViewModel.appViewModel) && Intrinsics.areEqual(this.eventBus, workfileVehicleOptionsViewModel.eventBus) && Intrinsics.areEqual(this.gson, workfileVehicleOptionsViewModel.gson) && Intrinsics.areEqual(this.clientFeatureService, workfileVehicleOptionsViewModel.clientFeatureService) && Intrinsics.areEqual(this.networkConnectivityService, workfileVehicleOptionsViewModel.networkConnectivityService) && Intrinsics.areEqual(this.workfileRepository, workfileVehicleOptionsViewModel.workfileRepository) && Intrinsics.areEqual(this.analyticsService, workfileVehicleOptionsViewModel.analyticsService) && Intrinsics.areEqual(this.workfileBusinessLogic, workfileVehicleOptionsViewModel.workfileBusinessLogic) && Intrinsics.areEqual(this.wfViewModel, workfileVehicleOptionsViewModel.wfViewModel) && Intrinsics.areEqual(this.vehicleOptionsService, workfileVehicleOptionsViewModel.vehicleOptionsService) && Intrinsics.areEqual(this.attachmentService, workfileVehicleOptionsViewModel.attachmentService) && Intrinsics.areEqual(this.fileSystemCache, workfileVehicleOptionsViewModel.fileSystemCache) && Intrinsics.areEqual(this.estimatingService, workfileVehicleOptionsViewModel.estimatingService) && Intrinsics.areEqual(this.buildSheetUtil, workfileVehicleOptionsViewModel.buildSheetUtil);
    }

    public int hashCode() {
        return (((((((((((((((((((((((((this.appViewModel.hashCode() * 31) + this.eventBus.hashCode()) * 31) + this.gson.hashCode()) * 31) + this.clientFeatureService.hashCode()) * 31) + this.networkConnectivityService.hashCode()) * 31) + this.workfileRepository.hashCode()) * 31) + this.analyticsService.hashCode()) * 31) + this.workfileBusinessLogic.hashCode()) * 31) + this.wfViewModel.hashCode()) * 31) + this.vehicleOptionsService.hashCode()) * 31) + this.attachmentService.hashCode()) * 31) + this.fileSystemCache.hashCode()) * 31) + this.estimatingService.hashCode()) * 31) + this.buildSheetUtil.hashCode();
    }

    public String toString() {
        return "WorkfileVehicleOptionsViewModel(appViewModel=" + this.appViewModel + ", eventBus=" + this.eventBus + ", gson=" + this.gson + ", clientFeatureService=" + this.clientFeatureService + ", networkConnectivityService=" + this.networkConnectivityService + ", workfileRepository=" + this.workfileRepository + ", analyticsService=" + this.analyticsService + ", workfileBusinessLogic=" + this.workfileBusinessLogic + ", wfViewModel=" + this.wfViewModel + ", vehicleOptionsService=" + this.vehicleOptionsService + ", attachmentService=" + this.attachmentService + ", fileSystemCache=" + this.fileSystemCache + ", estimatingService=" + this.estimatingService + ", buildSheetUtil=" + this.buildSheetUtil + ")";
    }

    public WorkfileVehicleOptionsViewModel(AppViewModel appViewModel, Bus eventBus, Gson gson, IClientFeatureService clientFeatureService, NetworkConnectivityService networkConnectivityService, IWorkfileRepository workfileRepository, IAnalyticsService analyticsService, IWorkfileBusinessLogic workfileBusinessLogic, WorkfileViewModel wfViewModel, VehicleOptionsService vehicleOptionsService, AttachmentService attachmentService, FileSystemCache<?> fileSystemCache, IEstimatingService estimatingService, BuildSheetUtil buildSheetUtil) {
        Intrinsics.checkNotNullParameter(appViewModel, "appViewModel");
        Intrinsics.checkNotNullParameter(eventBus, "eventBus");
        Intrinsics.checkNotNullParameter(gson, "gson");
        Intrinsics.checkNotNullParameter(clientFeatureService, "clientFeatureService");
        Intrinsics.checkNotNullParameter(networkConnectivityService, "networkConnectivityService");
        Intrinsics.checkNotNullParameter(workfileRepository, "workfileRepository");
        Intrinsics.checkNotNullParameter(analyticsService, "analyticsService");
        Intrinsics.checkNotNullParameter(workfileBusinessLogic, "workfileBusinessLogic");
        Intrinsics.checkNotNullParameter(wfViewModel, "wfViewModel");
        Intrinsics.checkNotNullParameter(vehicleOptionsService, "vehicleOptionsService");
        Intrinsics.checkNotNullParameter(attachmentService, "attachmentService");
        Intrinsics.checkNotNullParameter(fileSystemCache, "fileSystemCache");
        Intrinsics.checkNotNullParameter(estimatingService, "estimatingService");
        Intrinsics.checkNotNullParameter(buildSheetUtil, "buildSheetUtil");
        this.appViewModel = appViewModel;
        this.eventBus = eventBus;
        this.gson = gson;
        this.clientFeatureService = clientFeatureService;
        this.networkConnectivityService = networkConnectivityService;
        this.workfileRepository = workfileRepository;
        this.analyticsService = analyticsService;
        this.workfileBusinessLogic = workfileBusinessLogic;
        this.wfViewModel = wfViewModel;
        this.vehicleOptionsService = vehicleOptionsService;
        this.attachmentService = attachmentService;
        this.fileSystemCache = fileSystemCache;
        this.estimatingService = estimatingService;
        this.buildSheetUtil = buildSheetUtil;
        this.selectedTabType = VehicleOptionsTabType.All;
        this.optionGroups = SnapshotStateKt.mutableStateListOf();
        this.filteredOptionGroups = SnapshotStateKt.mutableStateListOf();
        this._expandedCardIdsList = StateFlowKt.MutableStateFlow(CollectionsKt.emptyList());
        this._filteredOptionGroupsFlow = StateFlowKt.MutableStateFlow(this.filteredOptionGroups);
        this._shouldShowOptionsFlow = StateFlowKt.MutableStateFlow(Boolean.valueOf(getShouldDisplayOptions()));
        this._selectedTabTypeFlow = StateFlowKt.MutableStateFlow(this.selectedTabType);
        this.verViewModel = new VERViewModel(wfViewModel.getWorkfile(), attachmentService, analyticsService, estimatingService, fileSystemCache);
        CCCTabViewModel cCCTabViewModel = new CCCTabViewModel(VehicleOptionsTabType.All.getId(), "All");
        cCCTabViewModel.selectTab();
        Unit unit = Unit.INSTANCE;
        SnapshotStateList snapshotStateListMutableStateListOf = SnapshotStateKt.mutableStateListOf(cCCTabViewModel, new CCCTabViewModel(VehicleOptionsTabType.Selected.getId(), "Selected"), new CCCTabViewModel(VehicleOptionsTabType.Standard.getId(), "Standard"), new CCCTabViewModel(VehicleOptionsTabType.Available.getId(), "Available"));
        if (buildSheetUtil.shouldDisplayInstalledOptions(getWorkfile())) {
            ((CCCTabViewModel) snapshotStateListMutableStateListOf.get(0)).deselectTab();
            CCCTabViewModel cCCTabViewModel2 = new CCCTabViewModel(VehicleOptionsTabType.Installed.getId(), "Installed");
            cCCTabViewModel2.selectTab();
            snapshotStateListMutableStateListOf.add(cCCTabViewModel2);
        }
        this.optionsBarViewModel = new CCCTabBarViewModel(snapshotStateListMutableStateListOf, (CCCTabViewModel) snapshotStateListMutableStateListOf.get(0));
    }

    public final WorkfileViewModel getWfViewModel() {
        return this.wfViewModel;
    }

    public final IEstimatingService getEstimatingService() {
        return this.estimatingService;
    }

    private final WorkFileModel getWorkfile() {
        WorkFileModel value = this.workfileBusinessLogic.getWorkfileState().getValue();
        if (value != null) {
            return value;
        }
        throw new IllegalStateException("workfileBusinessLogic has no workfileState");
    }

    private final boolean isLockedNonE01(boolean locked, boolean linesExist, String supNumber) {
        String lowerCase;
        if (!locked || linesExist) {
            return false;
        }
        if (supNumber != null) {
            lowerCase = supNumber.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        } else {
            lowerCase = null;
        }
        return !Intrinsics.areEqual(lowerCase, "e01");
    }

    public final long getWorkFileID() {
        return getWorkfile().getId();
    }

    public final Vehicle getVehicle() {
        return getWorkfile().getVehicleInfo();
    }

    private final boolean getShouldDisplayOptions() {
        Vehicle vehicle = getVehicle();
        String str = vehicle != null ? vehicle.cccRefID : null;
        if (str != null && str.length() != 0) {
            return true;
        }
        Vehicle vehicle2 = getVehicle();
        String str2 = vehicle2 != null ? vehicle2.motorChapterID : null;
        return (str2 == null || str2.length() == 0) ? false : true;
    }

    public final StateFlow<List<String>> getExpandedCardIdsList() {
        return this._expandedCardIdsList;
    }

    public final StateFlow<List<VehicleOptionsGroupModel>> getFilteredOptionGroupsFlow() {
        return this._filteredOptionGroupsFlow;
    }

    public final StateFlow<Boolean> getShouldShowOptionsFlow() {
        return this._shouldShowOptionsFlow;
    }

    public final StateFlow<VehicleOptionsTabType> getSelectedTabTypeFlow() {
        return this._selectedTabTypeFlow;
    }

    public final CCCTabBarViewModel getOptionsBarViewModel() {
        return this.optionsBarViewModel;
    }

    public final void setOptionsBarViewModel(CCCTabBarViewModel cCCTabBarViewModel) {
        Intrinsics.checkNotNullParameter(cCCTabBarViewModel, "<set-?>");
        this.optionsBarViewModel = cCCTabBarViewModel;
    }

    public final VERViewModel getVerViewModel() {
        return this.verViewModel;
    }

    public final boolean addInstalledTab() {
        this.optionsBarViewModel.addTab(new CCCTabViewModel(VehicleOptionsTabType.Installed.getId(), "Installed"));
        return true;
    }

    public final void moveToInstalledTab() {
        onTabChanged(new CCCTabViewModel(VehicleOptionsTabType.Installed.getId(), "Installed"));
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0085 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:26:0x0087  */
    /* JADX WARN: Code duplicated, block: B:27:0x008c  */
    /* JADX WARN: Code duplicated, block: B:39:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:40:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object loadVehicleOptionList(Continuation<? super VehicleOptionsData> continuation) {
        AnonymousClass1 anonymousClass1;
        List list;
        List<String> installedOptions;
        VehicleOptions vehicleOptions;
        Vehicle vehicle;
        List<String> list2;
        List<String> selectedPackages;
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
        Object vehicleOptions2 = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass1.label;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(vehicleOptions2);
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                installedOptions = (List) anonymousClass1.L$1;
                list = (List) anonymousClass1.L$0;
                ResultKt.throwOnFailure(vehicleOptions2);
            }
            vehicleOptions = (VehicleOptions) vehicleOptions2;
            vehicle = getVehicle();
            if (vehicle != null) {
                if (vehicleOptions != null) {
                    selectedPackages = vehicleOptions.getSelectedPackages();
                } else {
                    selectedPackages = null;
                }
                vehicle.selectedPackages = selectedPackages;
            }
            if (this.buildSheetUtil.isBuildSheetsEnabled() && Intrinsics.areEqual(getWorkfile().getBuildSheetApplied(), Boxing.boxBoolean(true)) && ((list2 = installedOptions) == null || list2.isEmpty())) {
                Tracer.traceDebug("VehicleOptions", "Installed options not found but buildSheet was applied.  getting installed options from EaaS...");
                if (vehicleOptions != null) {
                    installedOptions = vehicleOptions.getInstalledOptions();
                } else {
                    installedOptions = null;
                }
            }
            return new VehicleOptionsData(list, installedOptions);
        }
        ResultKt.throwOnFailure(vehicleOptions2);
        VehicleOptionsService vehicleOptionsService = this.vehicleOptionsService;
        Vehicle vehicleInfo = getWorkfile().getVehicleInfo();
        Intrinsics.checkNotNull(vehicleInfo);
        anonymousClass1.label = 1;
        vehicleOptions2 = vehicleOptionsService.getVehicleOptions(vehicleInfo, anonymousClass1);
        if (vehicleOptions2 != coroutine_suspended) {
        }
        return coroutine_suspended;
        List list3 = (List) vehicleOptions2;
        Vehicle vehicleInfo2 = getWorkfile().getVehicleInfo();
        Intrinsics.checkNotNull(vehicleInfo2);
        List<String> list4 = vehicleInfo2.installedOptions;
        IEstimatingService iEstimatingService = this.estimatingService;
        anonymousClass1.L$0 = list3;
        anonymousClass1.L$1 = list4;
        anonymousClass1.label = 2;
        Object vehicleOptions3 = iEstimatingService.getVehicleOptions(anonymousClass1);
        if (vehicleOptions3 != coroutine_suspended) {
            list = list3;
            vehicleOptions2 = vehicleOptions3;
            installedOptions = list4;
            vehicleOptions = (VehicleOptions) vehicleOptions2;
            vehicle = getVehicle();
            if (vehicle != null) {
                if (vehicleOptions != null) {
                    selectedPackages = vehicleOptions.getSelectedPackages();
                } else {
                    selectedPackages = null;
                }
                vehicle.selectedPackages = selectedPackages;
            }
            if (this.buildSheetUtil.isBuildSheetsEnabled()) {
                Tracer.traceDebug("VehicleOptions", "Installed options not found but buildSheet was applied.  getting installed options from EaaS...");
                if (vehicleOptions != null) {
                    installedOptions = vehicleOptions.getInstalledOptions();
                } else {
                    installedOptions = null;
                }
            }
            return new VehicleOptionsData(list, installedOptions);
        }
        return coroutine_suspended;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [T, java.util.List] */
    /* JADX WARN: Type inference failed for: r3v5, types: [T, java.util.List] */
    public final boolean filterAndSortVehicleOptions(VehicleOptionsData optionsData) {
        List<String> selectedOptionCodes;
        String str;
        Intrinsics.checkNotNullParameter(optionsData, "optionsData");
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = CollectionsKt.emptyList();
        Vehicle vehicle = getVehicle();
        if (vehicle != null && (str = vehicle.options) != null) {
            String str2 = str;
            if (str2.length() > 0) {
                List listSplit$default = StringsKt.split$default((CharSequence) str2, new String[]{","}, false, 0, 6, (Object) null);
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listSplit$default, 10));
                Iterator it = listSplit$default.iterator();
                while (it.hasNext()) {
                    arrayList.add(StringsKt.trim((CharSequence) it.next()).toString());
                }
                objectRef.element = arrayList;
            }
        }
        Vehicle vehicle2 = getVehicle();
        if (vehicle2 == null || (selectedOptionCodes = vehicle2.getSelectedOptionCodes()) == null) {
            selectedOptionCodes = (List) objectRef.element;
        }
        updateSelectionOfOptionDOList(optionsData, selectedOptionCodes);
        List listSortedWith = CollectionsKt.sortedWith(optionsData.getOptionGroups(), new Comparator() { // from class: com.cccis.cccone.views.workFile.areas.vehicleOption.viewModels.WorkfileVehicleOptionsViewModel$filterAndSortVehicleOptions$$inlined$sortedBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return ComparisonsKt.compareValues(((VehicleOptionGroup) t).getSequence(), ((VehicleOptionGroup) t2).getSequence());
            }
        });
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listSortedWith, 10));
        Iterator it2 = listSortedWith.iterator();
        while (true) {
            boolean z = true;
            if (!it2.hasNext()) {
                this.optionGroups.clear();
                this.optionGroups.addAll(arrayList2);
                mapRelations();
                endLoadingOptions(this.optionGroups);
                this._filteredOptionGroupsFlow.setValue(this.optionGroups);
                return true;
            }
            VehicleOptionGroup vehicleOptionGroup = (VehicleOptionGroup) it2.next();
            VehicleOptionsTabType vehicleOptionsTabType = this.selectedTabType;
            if (this.appViewModel.isUserTechnician() || this.wfViewModel.getWorkfile().linesExist || isLockedNonE01(this.wfViewModel.getWorkfile().isEstimateLocked, this.wfViewModel.getWorkfile().linesExist, this.wfViewModel.getWorkfile().estimateSupplementNumber)) {
                z = false;
            }
            arrayList2.add(new VehicleOptionsGroupModel(vehicleOptionGroup, vehicleOptionsTabType, z, false, 8, null));
        }
    }

    private final void updateSelectionOfOptionDOList(VehicleOptionsData optionsData, List<String> selectedOptionCodes) {
        VehicleOption vehicleOption;
        Object next;
        VehicleOption vehicleOption2;
        Object next2;
        List<String> installedOptions = optionsData.getInstalledOptions();
        if (installedOptions != null) {
            for (String str : installedOptions) {
                Iterator<VehicleOptionGroup> it = optionsData.getOptionGroups().iterator();
                while (it.hasNext()) {
                    List<VehicleOption> vehicleOptions = it.next().getVehicleOptions();
                    if (vehicleOptions != null) {
                        Iterator<T> it2 = vehicleOptions.iterator();
                        do {
                            if (!it2.hasNext()) {
                                next2 = null;
                                break;
                            }
                            next2 = it2.next();
                        } while (!Intrinsics.areEqual(((VehicleOption) next2).getCode(), str));
                        vehicleOption2 = (VehicleOption) next2;
                    } else {
                        vehicleOption2 = null;
                    }
                    if (vehicleOption2 != null) {
                        vehicleOption2.setInstalled(true);
                    }
                }
            }
        }
        if (!selectedOptionCodes.isEmpty()) {
            for (String str2 : selectedOptionCodes) {
                Iterator<VehicleOptionGroup> it3 = optionsData.getOptionGroups().iterator();
                while (it3.hasNext()) {
                    List<VehicleOption> vehicleOptions2 = it3.next().getVehicleOptions();
                    if (vehicleOptions2 != null) {
                        Iterator<T> it4 = vehicleOptions2.iterator();
                        do {
                            if (!it4.hasNext()) {
                                next = null;
                                break;
                            }
                            next = it4.next();
                        } while (!Intrinsics.areEqual(((VehicleOption) next).getCode(), str2));
                        vehicleOption = (VehicleOption) next;
                    } else {
                        vehicleOption = null;
                    }
                    if (vehicleOption != null) {
                        vehicleOption.setSelected(true);
                    }
                }
            }
            return;
        }
        Iterator<VehicleOptionGroup> it5 = optionsData.getOptionGroups().iterator();
        while (it5.hasNext()) {
            List<VehicleOption> vehicleOptions3 = it5.next().getVehicleOptions();
            if (vehicleOptions3 != null) {
                for (VehicleOption vehicleOption3 : vehicleOptions3) {
                    if (vehicleOption3.getType() == VehicleOptionType.Standard) {
                        vehicleOption3.setSelected(true);
                    }
                }
            }
        }
    }

    private final void mapRelations() {
        Iterator<VehicleOptionsGroupModel> it = this.optionGroups.iterator();
        while (it.hasNext()) {
            for (VehicleOptionModel vehicleOptionModel : it.next().getOptions()) {
                if (!vehicleOptionModel.getDomainObj().getRelatedOptions().isEmpty() || !vehicleOptionModel.getDomainObj().getExclusiveGroupingIDs().isEmpty()) {
                    Iterator<VehicleOptionsGroupModel> it2 = this.optionGroups.iterator();
                    while (it2.hasNext()) {
                        for (VehicleOptionModel vehicleOptionModel2 : it2.next().getOptions()) {
                            int size = vehicleOptionModel2.getDomainObj().getExclusiveGroupingIDs().size();
                            if (!Intrinsics.areEqual(vehicleOptionModel2.getCode(), vehicleOptionModel.getCode()) && vehicleOptionModel.getDomainObj().getRelatedOptions().contains(vehicleOptionModel2.getCode())) {
                                vehicleOptionModel2.subscribeToRelatedOption(vehicleOptionModel);
                            }
                            if (!Intrinsics.areEqual(vehicleOptionModel2.getCode(), vehicleOptionModel.getCode()) && size > 0 && vehicleOptionModel.getDomainObj().getExclusiveGroupingIDs().contains(vehicleOptionModel2.getCode())) {
                                vehicleOptionModel.subscribeToExclusiveOption(vehicleOptionModel2);
                            }
                        }
                    }
                }
            }
        }
    }

    private final void endLoadingOptions(List<VehicleOptionsGroupModel> groups) {
        Iterator<T> it = groups.iterator();
        while (it.hasNext()) {
            ((VehicleOptionsGroupModel) it.next()).setLoadingOptions(false);
        }
    }

    public final void onCardArrowClicked(String cardId) {
        Intrinsics.checkNotNullParameter(cardId, "cardId");
        MutableStateFlow<List<String>> mutableStateFlow = this._expandedCardIdsList;
        List<String> mutableList = CollectionsKt.toMutableList((Collection) mutableStateFlow.getValue());
        if (mutableList.contains(cardId)) {
            mutableList.remove(cardId);
        } else {
            mutableList.add(cardId);
        }
        mutableStateFlow.setValue(mutableList);
    }

    public final void onTabChanged(CCCTabViewModel tabMode) {
        Intrinsics.checkNotNullParameter(tabMode, "tabMode");
        this.optionsBarViewModel.updateSelectedTab(tabMode);
        if (tabMode.getId() != this.selectedTabType.ordinal()) {
            this.selectedTabType = VehicleOptionsTabType.INSTANCE.toType(tabMode.getId());
            updateOptionsList();
        }
    }

    private final void updateOptionsList() {
        Iterator<VehicleOptionsGroupModel> it = this.optionGroups.iterator();
        while (it.hasNext()) {
            it.next().updateTabType(this.selectedTabType);
        }
        this.filteredOptionGroups.clear();
        SnapshotStateList<VehicleOptionsGroupModel> snapshotStateList = this.optionGroups;
        ArrayList arrayList = new ArrayList();
        for (VehicleOptionsGroupModel vehicleOptionsGroupModel : snapshotStateList) {
            if (!vehicleOptionsGroupModel.getFilteredOptions().isEmpty()) {
                arrayList.add(vehicleOptionsGroupModel);
            }
        }
        this.filteredOptionGroups.addAll(arrayList);
        Iterator<VehicleOptionsGroupModel> it2 = this.filteredOptionGroups.iterator();
        while (it2.hasNext()) {
            it2.next().updateSelectedCount();
        }
        this._filteredOptionGroupsFlow.setValue(this.filteredOptionGroups);
        this._selectedTabTypeFlow.setValue(this.selectedTabType);
    }

    public final boolean shouldCallOptions() {
        this._shouldShowOptionsFlow.setValue(Boolean.valueOf(getShouldDisplayOptions()));
        Vehicle vehicle = getVehicle();
        String str = vehicle != null ? vehicle.cccRefID : null;
        return !(str == null || str.length() == 0);
    }

    public final boolean isVinAllowedToAdd() {
        return VinScanUtil.INSTANCE.isVinScanAllowed(WorkfileModelKt.toWorkfile(getWorkfile()), this.appViewModel.isUserTechnician(), this.clientFeatureService);
    }

    public final boolean isDirty() {
        List<String> selectedOptionCodes;
        Set<String> currentSelectedCodes = getCurrentSelectedCodes();
        if (currentSelectedCodes.isEmpty()) {
            return false;
        }
        Vehicle vehicle = getVehicle();
        return !Intrinsics.areEqual(currentSelectedCodes, (vehicle == null || (selectedOptionCodes = vehicle.getSelectedOptionCodes()) == null) ? null : CollectionsKt.toSet(selectedOptionCodes));
    }

    public final Set<String> getCurrentSelectedCodes() {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator<VehicleOptionsGroupModel> it = this.optionGroups.iterator();
        while (it.hasNext()) {
            linkedHashSet.addAll(it.next().getSelectedCodes());
        }
        return linkedHashSet;
    }

    public final void checkAvailability() {
        boolean z = (this.appViewModel.isUserTechnician() || this.wfViewModel.getWorkfile().linesExist || isLockedNonE01(this.wfViewModel.getWorkfile().isEstimateLocked, this.wfViewModel.getWorkfile().linesExist, this.wfViewModel.getWorkfile().estimateSupplementNumber)) ? false : true;
        Iterator<VehicleOptionsGroupModel> it = this._filteredOptionGroupsFlow.getValue().iterator();
        while (it.hasNext()) {
            it.next().onAvailabilityUpdated(z);
        }
        Iterator<VehicleOptionsGroupModel> it2 = this.optionGroups.iterator();
        while (it2.hasNext()) {
            it2.next().onAvailabilityUpdated(z);
        }
    }

    public static /* synthetic */ void trackEventVerClicked$default(WorkfileVehicleOptionsViewModel workfileVehicleOptionsViewModel, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        workfileVehicleOptionsViewModel.trackEventVerClicked(str);
    }

    public final void trackEventVerClicked(String label) {
        this.analyticsService.mo11317trackEvent(EventNames.Categories.EVENT_CATEGORY_VEHICLE_OPTIONS, EventNames.EVENT_NAME_VEHICLE_OPTION_VER_CLICK, label);
    }

    public final void trackEventVehicleOptionLoaded(boolean hasInstalledOptions) {
        this.analyticsService.mo11317trackEvent(EventNames.Categories.EVENT_CATEGORY_VEHICLE_OPTIONS, EventNames.EVENT_NAME_VEHICLE_OPTION_LOADED, hasInstalledOptions ? WorkfileVehicleOptionsViewModelKt.analyticLabelInstalledOptions : WorkfileVehicleOptionsViewModelKt.analyticLabelNoInstalledOptions);
    }

    public final void trackEventVehicleOptionErrorLoading() {
        this.analyticsService.mo11317trackEvent(EventNames.Categories.EVENT_CATEGORY_VEHICLE_OPTIONS, EventNames.EVENT_NAME_VEHICLE_OPTION_ERROR_LOADING, null);
    }
}
