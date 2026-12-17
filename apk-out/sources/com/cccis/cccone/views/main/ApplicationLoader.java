package com.cccis.cccone.views.main;

import android.content.Context;
import com.cccis.cccone.app.AppViewModel;
import com.cccis.cccone.app.UserSessionScope;
import com.cccis.cccone.app.beamer.BeamerFeedViewModel;
import com.cccis.cccone.app.pendo.IAndroidPendoService;
import com.cccis.cccone.p002domainobjects.ReferenceData;
import com.cccis.cccone.p002domainobjects.RepairFacility;
import com.cccis.cccone.p002domainobjects.WorkfileSearchResults;
import com.cccis.cccone.p002domainobjects.payroll.LaborAccount;
import com.cccis.cccone.p002domainobjects.repairer.RepairerSetting;
import com.cccis.cccone.permissions.PermissionUtil;
import com.cccis.cccone.services.accounts.ICoreLaborAccountsService;
import com.cccis.cccone.services.beamer.BeamerFeedResponse;
import com.cccis.cccone.services.calendar.CalendarEventsResult;
import com.cccis.cccone.services.calendar.ICalendarService;
import com.cccis.cccone.services.referenceData.ReferenceDataService;
import com.cccis.cccone.services.repairerSettings.ICoreRepairerSettingsService;
import com.cccis.cccone.services.workfile.IWorkfileSearchService;
import com.cccis.cccone.views.repairMethods.IRepairMethodsService;
import com.cccis.cccone.xrfmobile.core.pendo.PendoSessionData;
import com.cccis.cccone.xrfmobile.services.environment.IEnvironmentSettingsService;
import com.cccis.framework.core.android.base.ForApplication;
import com.cccis.framework.core.common.analytics.IAnalyticsService;
import com.cccis.framework.core.common.exceptions.CCCException;
import defpackage.BuildFlavorNames;
import java.util.List;
import java.util.Locale;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import org.koin.core.Koin;
import org.koin.core.component.KoinComponent;

/* JADX INFO: compiled from: ApplicationLoader.kt */
/* JADX INFO: loaded from: classes6.dex */
@UserSessionScope
@Metadata(d1 = {"\u0000¼\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002Bs\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\u0006\u0010\u000f\u001a\u00020\u0010\u0012\u0006\u0010\u0011\u001a\u00020\u0012\u0012\u0006\u0010\u0013\u001a\u00020\u0014\u0012\u0006\u0010\u0015\u001a\u00020\u0016\u0012\u0006\u0010\u0017\u001a\u00020\u0018\u0012\u0006\u0010\u0019\u001a\u00020\u001a\u0012\u0006\u0010\u001b\u001a\u00020\u001c¢\u0006\u0004\b\u001d\u0010\u001eJ\u000e\u0010!\u001a\u00020\"H\u0096@¢\u0006\u0002\u0010#R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u001aX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u001cX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020 X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010$\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010&0%8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b'\u0010(R\u001c\u0010)\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010*0%8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b+\u0010(R\u001a\u0010,\u001a\b\u0012\u0004\u0012\u00020-0%8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b.\u0010(R\u001a\u0010/\u001a\b\u0012\u0004\u0012\u0002000%8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b1\u0010(R\u001c\u00102\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001030%8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b4\u0010(R\u001c\u00105\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001060%8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b7\u0010(R\"\u00108\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020:\u0018\u0001090%8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b;\u0010(R\u001c\u0010<\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010=0%8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b>\u0010(R\u0014\u0010?\u001a\u00020@8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bA\u0010B¨\u0006C"}, d2 = {"Lcom/cccis/cccone/views/main/ApplicationLoader;", "Lorg/koin/core/component/KoinComponent;", "Lcom/cccis/cccone/views/main/IApplicationLoader;", "context", "Landroid/content/Context;", "appViewModel", "Lcom/cccis/cccone/app/AppViewModel;", "analyticsService", "Lcom/cccis/framework/core/common/analytics/IAnalyticsService;", "workfileSearchService", "Lcom/cccis/cccone/services/workfile/IWorkfileSearchService;", "referenceDataService", "Lcom/cccis/cccone/services/referenceData/ReferenceDataService;", "calendarService", "Lcom/cccis/cccone/services/calendar/ICalendarService;", "repairMethodsService", "Lcom/cccis/cccone/views/repairMethods/IRepairMethodsService;", "beamerFeedViewModel", "Lcom/cccis/cccone/app/beamer/BeamerFeedViewModel;", "coreRepairerSettingsService", "Lcom/cccis/cccone/services/repairerSettings/ICoreRepairerSettingsService;", "environmentSettingsService", "Lcom/cccis/cccone/xrfmobile/services/environment/IEnvironmentSettingsService;", "coreLaborAccountsService", "Lcom/cccis/cccone/services/accounts/ICoreLaborAccountsService;", "pendoService", "Lcom/cccis/cccone/app/pendo/IAndroidPendoService;", "permissionUtil", "Lcom/cccis/cccone/permissions/PermissionUtil;", "<init>", "(Landroid/content/Context;Lcom/cccis/cccone/app/AppViewModel;Lcom/cccis/framework/core/common/analytics/IAnalyticsService;Lcom/cccis/cccone/services/workfile/IWorkfileSearchService;Lcom/cccis/cccone/services/referenceData/ReferenceDataService;Lcom/cccis/cccone/services/calendar/ICalendarService;Lcom/cccis/cccone/views/repairMethods/IRepairMethodsService;Lcom/cccis/cccone/app/beamer/BeamerFeedViewModel;Lcom/cccis/cccone/services/repairerSettings/ICoreRepairerSettingsService;Lcom/cccis/cccone/xrfmobile/services/environment/IEnvironmentSettingsService;Lcom/cccis/cccone/services/accounts/ICoreLaborAccountsService;Lcom/cccis/cccone/app/pendo/IAndroidPendoService;Lcom/cccis/cccone/permissions/PermissionUtil;)V", "defaultScope", "Lkotlinx/coroutines/CoroutineScope;", "loadDataAsync", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "loadSearchResultsTask", "Lkotlinx/coroutines/Deferred;", "Lcom/cccis/cccone/domainobjects/WorkfileSearchResults;", "getLoadSearchResultsTask", "()Lkotlinx/coroutines/Deferred;", "preloadFusionAIModelTask", "", "getPreloadFusionAIModelTask", "loadReferenceDataTask", "Lcom/cccis/cccone/domainobjects/ReferenceData;", "getLoadReferenceDataTask", "loadCalendarEventsTask", "Lcom/cccis/cccone/services/calendar/CalendarEventsResult;", "getLoadCalendarEventsTask", "loadBeamerNewFeed", "Lcom/cccis/cccone/services/beamer/BeamerFeedResponse;", "getLoadBeamerNewFeed", "loadRepairerSettingTask", "Lcom/cccis/cccone/domainobjects/repairer/RepairerSetting;", "getLoadRepairerSettingTask", "loadLaborAccountsTask", "", "Lcom/cccis/cccone/domainobjects/payroll/LaborAccount;", "getLoadLaborAccountsTask", "startPendoSessionTask", "Lcom/cccis/cccone/xrfmobile/core/pendo/PendoSessionData;", "getStartPendoSessionTask", "repairFacility", "Lcom/cccis/cccone/domainobjects/RepairFacility;", "getRepairFacility", "()Lcom/cccis/cccone/domainobjects/RepairFacility;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ApplicationLoader implements KoinComponent, IApplicationLoader {
    public static final int $stable = 8;
    private final IAnalyticsService analyticsService;
    private final AppViewModel appViewModel;
    private final BeamerFeedViewModel beamerFeedViewModel;
    private final ICalendarService calendarService;
    private final Context context;
    private final ICoreLaborAccountsService coreLaborAccountsService;
    private final ICoreRepairerSettingsService coreRepairerSettingsService;
    private final CoroutineScope defaultScope;
    private final IEnvironmentSettingsService environmentSettingsService;
    private final IAndroidPendoService pendoService;
    private final PermissionUtil permissionUtil;
    private final ReferenceDataService referenceDataService;
    private final IRepairMethodsService repairMethodsService;
    private final IWorkfileSearchService workfileSearchService;

    /* JADX INFO: renamed from: com.cccis.cccone.views.main.ApplicationLoader$loadDataAsync$1, reason: invalid class name */
    /* JADX INFO: compiled from: ApplicationLoader.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.main.ApplicationLoader", f = "ApplicationLoader.kt", i = {0, 1, 1, 2, 2}, l = {94, 105, 106}, m = "loadDataAsync", n = {"parallelTasks", "parallelTasks", "timeClockRefresh", "parallelTasks", "timeClockRefresh"}, nl = {98, 106, 108}, s = {"L$0", "L$0", "L$1", "L$0", "L$1"}, v = 2)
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
            return ApplicationLoader.this.loadDataAsync(this);
        }
    }

    @Inject
    public ApplicationLoader(@ForApplication Context context, AppViewModel appViewModel, IAnalyticsService analyticsService, IWorkfileSearchService workfileSearchService, ReferenceDataService referenceDataService, ICalendarService calendarService, IRepairMethodsService repairMethodsService, BeamerFeedViewModel beamerFeedViewModel, ICoreRepairerSettingsService coreRepairerSettingsService, IEnvironmentSettingsService environmentSettingsService, ICoreLaborAccountsService coreLaborAccountsService, IAndroidPendoService pendoService, PermissionUtil permissionUtil) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(appViewModel, "appViewModel");
        Intrinsics.checkNotNullParameter(analyticsService, "analyticsService");
        Intrinsics.checkNotNullParameter(workfileSearchService, "workfileSearchService");
        Intrinsics.checkNotNullParameter(referenceDataService, "referenceDataService");
        Intrinsics.checkNotNullParameter(calendarService, "calendarService");
        Intrinsics.checkNotNullParameter(repairMethodsService, "repairMethodsService");
        Intrinsics.checkNotNullParameter(beamerFeedViewModel, "beamerFeedViewModel");
        Intrinsics.checkNotNullParameter(coreRepairerSettingsService, "coreRepairerSettingsService");
        Intrinsics.checkNotNullParameter(environmentSettingsService, "environmentSettingsService");
        Intrinsics.checkNotNullParameter(coreLaborAccountsService, "coreLaborAccountsService");
        Intrinsics.checkNotNullParameter(pendoService, "pendoService");
        Intrinsics.checkNotNullParameter(permissionUtil, "permissionUtil");
        this.context = context;
        this.appViewModel = appViewModel;
        this.analyticsService = analyticsService;
        this.workfileSearchService = workfileSearchService;
        this.referenceDataService = referenceDataService;
        this.calendarService = calendarService;
        this.repairMethodsService = repairMethodsService;
        this.beamerFeedViewModel = beamerFeedViewModel;
        this.coreRepairerSettingsService = coreRepairerSettingsService;
        this.environmentSettingsService = environmentSettingsService;
        this.coreLaborAccountsService = coreLaborAccountsService;
        this.pendoService = pendoService;
        this.permissionUtil = permissionUtil;
        this.defaultScope = CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(Dispatchers.getDefault()));
    }

    @Override // org.koin.core.component.KoinComponent
    public /* bridge */ Koin getKoin() {
        return super.getKoin();
    }

    /* JADX WARN: Code duplicated, block: B:42:0x0116 A[Catch: all -> 0x0058, TryCatch #0 {all -> 0x0058, blocks: (B:14:0x0035, B:45:0x012b, B:19:0x004a, B:42:0x0116, B:22:0x0053, B:34:0x00e3, B:36:0x00eb, B:38:0x00f9, B:30:0x00cc), top: B:50:0x0025 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0128, code lost:
    
        if (r10.join(r0) == r1) goto L44;
     */
    @Override // com.cccis.cccone.views.main.IApplicationLoader
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object loadDataAsync(kotlin.coroutines.Continuation<? super kotlin.Unit> r11) {
        /*
            Method dump skipped, instruction units count: 317
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.cccis.cccone.views.main.ApplicationLoader.loadDataAsync(kotlin.coroutines.Continuation):java.lang.Object");
    }

    private final Deferred<WorkfileSearchResults> getLoadSearchResultsTask() {
        return BuildersKt__Builders_commonKt.async$default(this.defaultScope, null, CoroutineStart.LAZY, new ApplicationLoader$loadSearchResultsTask$1(this, null), 1, null);
    }

    private final Deferred<Object> getPreloadFusionAIModelTask() {
        return BuildersKt__Builders_commonKt.async$default(this.defaultScope, null, CoroutineStart.LAZY, new ApplicationLoader$preloadFusionAIModelTask$1(this, null), 1, null);
    }

    private final Deferred<ReferenceData> getLoadReferenceDataTask() {
        return BuildersKt__Builders_commonKt.async$default(this.defaultScope, null, null, new ApplicationLoader$loadReferenceDataTask$1(this, null), 3, null);
    }

    private final Deferred<CalendarEventsResult> getLoadCalendarEventsTask() {
        return BuildersKt__Builders_commonKt.async$default(this.defaultScope, null, CoroutineStart.LAZY, new ApplicationLoader$loadCalendarEventsTask$1(this, null), 1, null);
    }

    private final Deferred<BeamerFeedResponse> getLoadBeamerNewFeed() {
        return BuildersKt__Builders_commonKt.async$default(this.defaultScope, null, CoroutineStart.LAZY, new ApplicationLoader$loadBeamerNewFeed$1(this, null), 1, null);
    }

    private final Deferred<RepairerSetting> getLoadRepairerSettingTask() {
        return BuildersKt__Builders_commonKt.async$default(this.defaultScope, null, CoroutineStart.LAZY, new ApplicationLoader$loadRepairerSettingTask$1(this, null), 1, null);
    }

    private final Deferred<List<LaborAccount>> getLoadLaborAccountsTask() {
        return BuildersKt__Builders_commonKt.async$default(this.defaultScope, null, null, new ApplicationLoader$loadLaborAccountsTask$1(this, null), 3, null);
    }

    private final Deferred<PendoSessionData> getStartPendoSessionTask() {
        String name = this.environmentSettingsService.getSelectedEnvironment().getName();
        Locale locale = Locale.getDefault();
        Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
        String lowerCase = name.toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        return BuildersKt__Builders_commonKt.async$default(this.defaultScope, null, CoroutineStart.LAZY, new ApplicationLoader$startPendoSessionTask$1(Intrinsics.areEqual(lowerCase, BuildFlavorNames.QA) || Intrinsics.areEqual(lowerCase, "prod"), this, null), 1, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final RepairFacility getRepairFacility() throws CCCException {
        RepairFacility selectedRepairFacility = this.appViewModel.getSelectedRepairFacility();
        if (selectedRepairFacility != null) {
            return selectedRepairFacility;
        }
        throw new CCCException("Selected RepairFacility cannot be found.", null, 2, null);
    }
}
