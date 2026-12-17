package com.cccis.cccone.views.diagnostic.history;

import com.cccis.cccone.app.AppViewModel;
import com.cccis.cccone.diagnostics.service.DiagnosticServiceError;
import com.cccis.cccone.diagnostics.service.IDiagnosticsService;
import com.cccis.cccone.domainObjects.rfcloud.diagnostics.DiagnosticSearchResult;
import com.cccis.cccone.domainObjects.rfcloud.diagnostics.DiagnosticsScanReport;
import com.cccis.cccone.domainObjects.rfcloud.diagnostics.ScanPhase;
import com.cccis.cccone.domainObjects.rfcloud.diagnostics.ScanType;
import com.cccis.cccone.views.diagnostic.history.report.DiagnosticScanReportViewModel;
import com.cccis.cccone.views.diagnostic.history.scan.DiagnosticScan;
import com.cccis.cccone.views.diagnostic.history.scan.DiagnosticScanFactory;
import com.cccis.cccone.xrfmobile.core.tracing.TracerKt;
import com.cccis.cccone.xrfmobile.services.util.Exception_TypesKt;
import com.cccis.framework.core.android.net.DeviceOfflineException;
import com.cccis.framework.core.android.net.NetworkConnectivityService;
import com.cccis.framework.core.android.tools.ITimeFormatProvider;
import com.cccis.framework.core.android.tools.ResourceResolver;
import com.cccis.framework.core.common.exceptions.InvalidServerSessionException;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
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
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: DiagnosticViewModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ\b\u0010C\u001a\u00020DH\u0016J\u0010\u0010E\u001a\u00020D2\u0006\u0010F\u001a\u000202H\u0016J\u0010\u0010G\u001a\u00020D2\u0006\u0010H\u001a\u000202H\u0016J\u0010\u0010I\u001a\u00020D2\u0006\u0010H\u001a\u000202H\u0016J\u0016\u0010J\u001a\u00020\u00192\f\u0010K\u001a\b\u0012\u0004\u0012\u0002020\u001cH\u0016J\b\u0010L\u001a\u00020DH\u0002J\b\u0010M\u001a\u00020DH\u0002J\u0018\u0010N\u001a\u00020D2\b\u0010O\u001a\u0004\u0018\u00010\u0013H\u0096@¢\u0006\u0002\u0010PJ\u0016\u0010Q\u001a\u00020D2\f\u0010R\u001a\b\u0012\u0004\u0012\u0002090\u001cH\u0016J\u0018\u0010S\u001a\u0004\u0018\u00010T2\u0006\u0010U\u001a\u00020\u001dH\u0096@¢\u0006\u0002\u0010VR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0012\u001a\u00020\u00138BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0016\u001a\u00020\u00138BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0015R\u0014\u0010\u0018\u001a\u00020\u00198VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u001aR \u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001cX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\u001e\u0010\"\u001a\u0004\u0018\u00010\u0013X\u0096\u000e¢\u0006\u0010\n\u0002\u0010'\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\u001e\u0010(\u001a\u0004\u0018\u00010\u0013X\u0096\u000e¢\u0006\u0010\n\u0002\u0010'\u001a\u0004\b)\u0010$\"\u0004\b*\u0010&R\u001e\u0010+\u001a\u0004\u0018\u00010\u0019X\u0096\u000e¢\u0006\u0010\n\u0002\u00100\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R\u001c\u00101\u001a\u0004\u0018\u000102X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b3\u00104\"\u0004\b5\u00106R$\u00107\u001a\u0012\u0012\u0004\u0012\u00020908j\b\u0012\u0004\u0012\u000209`:X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b;\u0010<R\u001a\u0010=\u001a\b\u0012\u0004\u0012\u0002020>X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b?\u0010\u001fR\u001a\u0010@\u001a\u000202X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bA\u00104\"\u0004\bB\u00106¨\u0006W"}, d2 = {"Lcom/cccis/cccone/views/diagnostic/history/DiagnosticViewModel;", "Lcom/cccis/cccone/views/diagnostic/history/IDiagnosticViewModel;", "diagnosticsService", "Lcom/cccis/cccone/diagnostics/service/IDiagnosticsService;", "appVM", "Lcom/cccis/cccone/app/AppViewModel;", "resources", "Lcom/cccis/framework/core/android/tools/ResourceResolver;", "diagnosticsCache", "Lcom/cccis/cccone/views/diagnostic/history/DiagnosticsCache;", "networkConnectivityService", "Lcom/cccis/framework/core/android/net/NetworkConnectivityService;", "timeFormatProvider", "Lcom/cccis/framework/core/android/tools/ITimeFormatProvider;", "<init>", "(Lcom/cccis/cccone/diagnostics/service/IDiagnosticsService;Lcom/cccis/cccone/app/AppViewModel;Lcom/cccis/framework/core/android/tools/ResourceResolver;Lcom/cccis/cccone/views/diagnostic/history/DiagnosticsCache;Lcom/cccis/framework/core/android/net/NetworkConnectivityService;Lcom/cccis/framework/core/android/tools/ITimeFormatProvider;)V", "diagnosticScanFactory", "Lcom/cccis/cccone/views/diagnostic/history/scan/DiagnosticScanFactory;", "repairerId", "", "getRepairerId", "()I", "workerId", "getWorkerId", "isUserTechnician", "", "()Z", FirebaseAnalytics.Param.ITEMS, "", "Lcom/cccis/cccone/views/diagnostic/history/scan/DiagnosticScan;", "getItems", "()Ljava/util/List;", "setItems", "(Ljava/util/List;)V", "phaseFlag", "getPhaseFlag", "()Ljava/lang/Integer;", "setPhaseFlag", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "typeFlag", "getTypeFlag", "setTypeFlag", "assignedToUser", "getAssignedToUser", "()Ljava/lang/Boolean;", "setAssignedToUser", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "searchTerms", "", "getSearchTerms", "()Ljava/lang/String;", "setSearchTerms", "(Ljava/lang/String;)V", "scanFilters", "Ljava/util/ArrayList;", "Lcom/cccis/cccone/views/diagnostic/history/ScanFilter;", "Lkotlin/collections/ArrayList;", "getScanFilters", "()Ljava/util/ArrayList;", "filterList", "", "getFilterList", "currentKeyword", "getCurrentKeyword", "setCurrentKeyword", "resetFilters", "", "updateKeyword", "keyword", "addFilter", "txt", "removeFilter", "isDirty", "oldFilters", "assignFilterFlags", "resetFilterFlags", "loadScansAsync", "locationId", "(Ljava/lang/Integer;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "initWithFilters", "filters", "loadScanDetailsAsync", "Lcom/cccis/cccone/views/diagnostic/history/report/DiagnosticScanReportViewModel;", "scan", "(Lcom/cccis/cccone/views/diagnostic/history/scan/DiagnosticScan;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class DiagnosticViewModel implements IDiagnosticViewModel {
    public static final int $stable = 8;
    private final AppViewModel appVM;
    private Boolean assignedToUser;
    private String currentKeyword;
    private final DiagnosticScanFactory diagnosticScanFactory;
    private final DiagnosticsCache diagnosticsCache;
    private final IDiagnosticsService diagnosticsService;
    private final List<String> filterList;
    private List<DiagnosticScan> items;
    private final NetworkConnectivityService networkConnectivityService;
    private Integer phaseFlag;
    private final ResourceResolver resources;
    private final ArrayList<ScanFilter> scanFilters;
    private String searchTerms;
    private Integer typeFlag;

    /* JADX INFO: renamed from: com.cccis.cccone.views.diagnostic.history.DiagnosticViewModel$loadScanDetailsAsync$1, reason: invalid class name */
    /* JADX INFO: compiled from: DiagnosticViewModel.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.diagnostic.history.DiagnosticViewModel", f = "DiagnosticViewModel.kt", i = {0, 1, 1}, l = {261, 268}, m = "loadScanDetailsAsync", n = {"scan", "scan", "report"}, nl = {262, 269}, s = {"L$0", "L$0", "L$1"}, v = 2)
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
            return DiagnosticViewModel.this.loadScanDetailsAsync(null, this);
        }
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.diagnostic.history.DiagnosticViewModel$loadScansAsync$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: DiagnosticViewModel.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.diagnostic.history.DiagnosticViewModel", f = "DiagnosticViewModel.kt", i = {0}, l = {212}, m = "loadScansAsync", n = {"locationId"}, nl = {219}, s = {"L$0"}, v = 2)
    static final class C10561 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C10561(Continuation<? super C10561> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return DiagnosticViewModel.this.loadScansAsync(null, this);
        }
    }

    public DiagnosticViewModel(IDiagnosticsService diagnosticsService, AppViewModel appVM, ResourceResolver resources, DiagnosticsCache diagnosticsCache, NetworkConnectivityService networkConnectivityService, ITimeFormatProvider timeFormatProvider) {
        Intrinsics.checkNotNullParameter(diagnosticsService, "diagnosticsService");
        Intrinsics.checkNotNullParameter(appVM, "appVM");
        Intrinsics.checkNotNullParameter(resources, "resources");
        Intrinsics.checkNotNullParameter(diagnosticsCache, "diagnosticsCache");
        Intrinsics.checkNotNullParameter(networkConnectivityService, "networkConnectivityService");
        Intrinsics.checkNotNullParameter(timeFormatProvider, "timeFormatProvider");
        this.diagnosticsService = diagnosticsService;
        this.appVM = appVM;
        this.resources = resources;
        this.diagnosticsCache = diagnosticsCache;
        this.networkConnectivityService = networkConnectivityService;
        this.diagnosticScanFactory = new DiagnosticScanFactory(timeFormatProvider);
        this.items = CollectionsKt.emptyList();
        this.scanFilters = new ArrayList<>();
        this.filterList = new ArrayList();
        this.currentKeyword = "";
    }

    private final int getRepairerId() {
        return this.appVM.requireSelectedRepairFacility().id;
    }

    private final int getWorkerId() {
        return this.appVM.getWorkerId();
    }

    @Override // com.cccis.cccone.views.diagnostic.history.IDiagnosticViewModel
    public boolean isUserTechnician() {
        return this.appVM.isUserTechnician();
    }

    @Override // com.cccis.cccone.views.diagnostic.history.IDiagnosticViewModel
    public List<DiagnosticScan> getItems() {
        return this.items;
    }

    public void setItems(List<DiagnosticScan> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.items = list;
    }

    @Override // com.cccis.cccone.views.diagnostic.history.IDiagnosticViewModel
    public Integer getPhaseFlag() {
        return this.phaseFlag;
    }

    @Override // com.cccis.cccone.views.diagnostic.history.IDiagnosticViewModel
    public void setPhaseFlag(Integer num) {
        this.phaseFlag = num;
    }

    @Override // com.cccis.cccone.views.diagnostic.history.IDiagnosticViewModel
    public Integer getTypeFlag() {
        return this.typeFlag;
    }

    @Override // com.cccis.cccone.views.diagnostic.history.IDiagnosticViewModel
    public void setTypeFlag(Integer num) {
        this.typeFlag = num;
    }

    @Override // com.cccis.cccone.views.diagnostic.history.IDiagnosticViewModel
    public Boolean getAssignedToUser() {
        return this.assignedToUser;
    }

    @Override // com.cccis.cccone.views.diagnostic.history.IDiagnosticViewModel
    public void setAssignedToUser(Boolean bool) {
        this.assignedToUser = bool;
    }

    @Override // com.cccis.cccone.views.diagnostic.history.IDiagnosticViewModel
    public String getSearchTerms() {
        return this.searchTerms;
    }

    @Override // com.cccis.cccone.views.diagnostic.history.IDiagnosticViewModel
    public void setSearchTerms(String str) {
        this.searchTerms = str;
    }

    @Override // com.cccis.cccone.views.diagnostic.history.IDiagnosticViewModel
    public ArrayList<ScanFilter> getScanFilters() {
        return this.scanFilters;
    }

    @Override // com.cccis.cccone.views.diagnostic.history.IDiagnosticViewModel
    public List<String> getFilterList() {
        return this.filterList;
    }

    @Override // com.cccis.cccone.views.diagnostic.history.IDiagnosticViewModel
    public String getCurrentKeyword() {
        return this.currentKeyword;
    }

    @Override // com.cccis.cccone.views.diagnostic.history.IDiagnosticViewModel
    public void setCurrentKeyword(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.currentKeyword = str;
    }

    @Override // com.cccis.cccone.views.diagnostic.history.IDiagnosticViewModel
    public void resetFilters() {
        getScanFilters().clear();
        getFilterList().clear();
        setCurrentKeyword("");
    }

    @Override // com.cccis.cccone.views.diagnostic.history.IDiagnosticViewModel
    public void updateKeyword(String keyword) {
        Intrinsics.checkNotNullParameter(keyword, "keyword");
        removeFilter(getCurrentKeyword());
        if (!StringsKt.isBlank(keyword)) {
            addFilter(keyword);
        }
        setCurrentKeyword(keyword);
    }

    @Override // com.cccis.cccone.views.diagnostic.history.IDiagnosticViewModel
    public void addFilter(String txt) {
        Intrinsics.checkNotNullParameter(txt, "txt");
        getScanFilters().add(ScanFilter.INSTANCE.create(txt));
        ArrayList<ScanFilter> scanFilters = getScanFilters();
        if (scanFilters.size() > 1) {
            CollectionsKt.sortWith(scanFilters, new Comparator() { // from class: com.cccis.cccone.views.diagnostic.history.DiagnosticViewModel$addFilter$$inlined$sortBy$1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    return ComparisonsKt.compareValues(((ScanFilter) t).getDisplayOrder(), ((ScanFilter) t2).getDisplayOrder());
                }
            });
        }
        getFilterList().clear();
        List<String> filterList = getFilterList();
        ArrayList<ScanFilter> scanFilters2 = getScanFilters();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(scanFilters2, 10));
        Iterator<T> it = scanFilters2.iterator();
        while (it.hasNext()) {
            arrayList.add(((ScanFilter) it.next()).getDisplayName());
        }
        filterList.addAll(CollectionsKt.toList(arrayList));
    }

    @Override // com.cccis.cccone.views.diagnostic.history.IDiagnosticViewModel
    public void removeFilter(String txt) {
        Object next;
        Intrinsics.checkNotNullParameter(txt, "txt");
        Iterator<T> it = getScanFilters().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.areEqual(((ScanFilter) next).getDisplayName(), txt));
        ScanFilter scanFilter = (ScanFilter) next;
        if (scanFilter != null) {
            getScanFilters().remove(scanFilter);
            getFilterList().remove(txt);
        }
    }

    @Override // com.cccis.cccone.views.diagnostic.history.IDiagnosticViewModel
    public boolean isDirty(List<String> oldFilters) {
        Intrinsics.checkNotNullParameter(oldFilters, "oldFilters");
        StringBuilder sb = new StringBuilder();
        StringBuilder sb2 = new StringBuilder();
        Iterator<T> it = oldFilters.iterator();
        while (it.hasNext()) {
            sb.append(StringsKt.trim((CharSequence) it.next()).toString());
        }
        Iterator<T> it2 = getFilterList().iterator();
        while (it2.hasNext()) {
            sb2.append(StringsKt.trim((CharSequence) it2.next()).toString());
        }
        return !Intrinsics.areEqual(sb2.toString(), sb.toString());
    }

    private final void assignFilterFlags() {
        resetFilterFlags();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        String strSubstring = null;
        Boolean bool = null;
        for (ScanFilter scanFilter : getScanFilters()) {
            ScanPhase scanPhase = scanFilter.getScanPhase();
            if (scanPhase != null) {
                arrayList.add(Integer.valueOf(scanPhase.getSearchFlag()));
            }
            ScanType scanType = scanFilter.getScanType();
            if (scanType != null) {
                arrayList2.add(Integer.valueOf(scanType.getSearchFlag()));
            }
            Boolean assignToMe = scanFilter.getAssignToMe();
            if (assignToMe != null) {
                assignToMe.booleanValue();
                bool = assignToMe;
            }
        }
        if (arrayList.size() > 0) {
            setPhaseFlag((Integer) arrayList.remove(0));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                int iIntValue = ((Number) it.next()).intValue();
                Integer phaseFlag = getPhaseFlag();
                Intrinsics.checkNotNull(phaseFlag);
                setPhaseFlag(Integer.valueOf(iIntValue | phaseFlag.intValue()));
            }
        }
        if (arrayList2.size() > 0) {
            setTypeFlag((Integer) arrayList2.remove(0));
            Iterator it2 = arrayList2.iterator();
            while (it2.hasNext()) {
                int iIntValue2 = ((Number) it2.next()).intValue();
                Integer typeFlag = getTypeFlag();
                Intrinsics.checkNotNull(typeFlag);
                setTypeFlag(Integer.valueOf(iIntValue2 | typeFlag.intValue()));
            }
        }
        setAssignedToUser(bool);
        if (getCurrentKeyword().length() > 0) {
            strSubstring = getCurrentKeyword().substring(1, StringsKt.getLastIndex(getCurrentKeyword()));
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        }
        setSearchTerms(strSubstring);
    }

    private final void resetFilterFlags() {
        setPhaseFlag(null);
        setTypeFlag(null);
        setAssignedToUser(null);
        setSearchTerms(null);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.cccis.cccone.views.diagnostic.history.IDiagnosticViewModel
    public Object loadScansAsync(Integer num, Continuation<? super Unit> continuation) throws DeviceOfflineException, DiagnosticServiceError, InvalidServerSessionException {
        C10561 c10561;
        if (continuation instanceof C10561) {
            c10561 = (C10561) continuation;
            if ((c10561.label & Integer.MIN_VALUE) != 0) {
                c10561.label -= Integer.MIN_VALUE;
            } else {
                c10561 = new C10561(continuation);
            }
        } else {
            c10561 = new C10561(continuation);
        }
        C10561 c10562 = c10561;
        Object diagnosticsScansAsync = c10562.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c10562.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(diagnosticsScansAsync);
                if (this.networkConnectivityService.isDeviceOnline()) {
                    assignFilterFlags();
                    IDiagnosticsService iDiagnosticsService = this.diagnosticsService;
                    int iIntValue = num != null ? num.intValue() : getRepairerId();
                    Integer phaseFlag = getPhaseFlag();
                    Integer typeFlag = getTypeFlag();
                    Boolean assignedToUser = getAssignedToUser();
                    String searchTerms = getSearchTerms();
                    c10562.L$0 = SpillingKt.nullOutSpilledVariable(num);
                    c10562.label = 1;
                    diagnosticsScansAsync = iDiagnosticsService.getDiagnosticsScansAsync(iIntValue, phaseFlag, typeFlag, assignedToUser, searchTerms, c10562);
                    if (diagnosticsScansAsync == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    throw new DeviceOfflineException();
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(diagnosticsScansAsync);
            }
            List list = (List) diagnosticsScansAsync;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(this.diagnosticScanFactory.create((DiagnosticSearchResult) it.next(), Boxing.boxInt(getWorkerId())));
            }
            setItems(arrayList);
            return Unit.INSTANCE;
        } catch (Exception e) {
            Exception exc = e;
            if (Exception_TypesKt.isInvalidSessionError(exc)) {
                throw new InvalidServerSessionException();
            }
            DiagnosticServiceError diagnosticServiceError = new DiagnosticServiceError("Failed to get diagnostics scan reports", exc);
            TracerKt.getTracerX().traceError("Error getting initial diagnostic scans", diagnosticServiceError);
            throw diagnosticServiceError;
        }
    }

    @Override // com.cccis.cccone.views.diagnostic.history.IDiagnosticViewModel
    public void initWithFilters(List<ScanFilter> filters) {
        Object next;
        Intrinsics.checkNotNullParameter(filters, "filters");
        getScanFilters().clear();
        getScanFilters().addAll(filters);
        getFilterList().clear();
        List<String> filterList = getFilterList();
        ArrayList<ScanFilter> scanFilters = getScanFilters();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(scanFilters, 10));
        Iterator<T> it = scanFilters.iterator();
        while (it.hasNext()) {
            arrayList.add(((ScanFilter) it.next()).getDisplayName());
        }
        filterList.addAll(CollectionsKt.toList(arrayList));
        assignFilterFlags();
        Iterator<T> it2 = getScanFilters().iterator();
        while (true) {
            if (!it2.hasNext()) {
                next = null;
                break;
            }
            next = it2.next();
            String keyword = ((ScanFilter) next).getKeyword();
            if (keyword != null && (!StringsKt.isBlank(keyword))) {
                break;
            }
        }
        ScanFilter scanFilter = (ScanFilter) next;
        if (scanFilter != null) {
            String keyword2 = scanFilter.getKeyword();
            Intrinsics.checkNotNull(keyword2);
            setCurrentKeyword(keyword2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.cccis.cccone.views.diagnostic.history.IDiagnosticViewModel
    public Object loadScanDetailsAsync(DiagnosticScan diagnosticScan, Continuation<? super DiagnosticScanReportViewModel> continuation) throws DiagnosticServiceError, InvalidServerSessionException {
        AnonymousClass1 anonymousClass1;
        DiagnosticScan diagnosticScan2;
        DiagnosticsScanReport diagnosticsScanReport;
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
        Object diagnosticsScanReportAsync = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass1.label;
        try {
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(diagnosticsScanReportAsync);
                    if (diagnosticScan.getScanId() == null) {
                        throw new DiagnosticServiceError("Unable to get scan report details without a scan id.", null, 2, null);
                    }
                    IDiagnosticsService iDiagnosticsService = this.diagnosticsService;
                    int iIntValue = diagnosticScan.getScanId().intValue();
                    anonymousClass1.L$0 = diagnosticScan;
                    anonymousClass1.label = 1;
                    diagnosticsScanReportAsync = iDiagnosticsService.getDiagnosticsScanReportAsync(iIntValue, anonymousClass1);
                    if (diagnosticsScanReportAsync == coroutine_suspended) {
                    }
                    return coroutine_suspended;
                }
                if (i != 1) {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    diagnosticsScanReport = (DiagnosticsScanReport) anonymousClass1.L$1;
                    diagnosticScan2 = (DiagnosticScan) anonymousClass1.L$0;
                    try {
                        ResultKt.throwOnFailure(diagnosticsScanReportAsync);
                        return new DiagnosticScanReportViewModel(diagnosticsScanReport, this.resources);
                    } catch (Exception e) {
                        e = e;
                        diagnosticScan = diagnosticScan2;
                        Exception exc = e;
                        if (Exception_TypesKt.isInvalidSessionError(exc)) {
                            throw new InvalidServerSessionException();
                        }
                        DiagnosticServiceError diagnosticServiceError = new DiagnosticServiceError("Failed to get diagnostic scan report by id: " + diagnosticScan.getScanId(), exc);
                        TracerKt.getTracerX().traceError("Error getting diagnostic scan report by id: " + diagnosticScan.getScanId(), diagnosticServiceError);
                        throw diagnosticServiceError;
                    }
                }
                diagnosticScan = (DiagnosticScan) anonymousClass1.L$0;
                ResultKt.throwOnFailure(diagnosticsScanReportAsync);
                DiagnosticsScanReport diagnosticsScanReport2 = (DiagnosticsScanReport) diagnosticsScanReportAsync;
                diagnosticsScanReport2.setId(diagnosticScan.getScanId().intValue());
                diagnosticsScanReport2.setVin(diagnosticScan.getVin());
                diagnosticsScanReport2.setVehicleYear(diagnosticScan.getVehicleYear());
                diagnosticsScanReport2.setVehicleMake(diagnosticScan.getVehicleMake());
                diagnosticsScanReport2.setVehicleModel(diagnosticScan.getVehicleModel());
                DiagnosticsCache diagnosticsCache = this.diagnosticsCache;
                anonymousClass1.L$0 = diagnosticScan;
                anonymousClass1.L$1 = diagnosticsScanReport2;
                anonymousClass1.label = 2;
                if (diagnosticsCache.saveReport(diagnosticsScanReport2, anonymousClass1) != coroutine_suspended) {
                    diagnosticScan2 = diagnosticScan;
                    diagnosticsScanReport = diagnosticsScanReport2;
                    return new DiagnosticScanReportViewModel(diagnosticsScanReport, this.resources);
                }
                return coroutine_suspended;
            } catch (Exception e2) {
                e = e2;
            }
        } catch (CancellationException unused) {
            TracerKt.getTracerX().traceWarning("Getting diagnostics report was cancelled");
            return null;
        }
    }
}
