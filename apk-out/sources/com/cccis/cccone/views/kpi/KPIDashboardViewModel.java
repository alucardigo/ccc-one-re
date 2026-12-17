package com.cccis.cccone.views.kpi;

import com.cccis.cccone.app.AppViewModel;
import com.cccis.cccone.p002domainobjects.ClientUrl;
import com.cccis.cccone.p002domainobjects.ClientUrlType;
import com.cccis.cccone.p002domainobjects.ReferenceDataType;
import com.cccis.cccone.p002domainobjects.RepairFacility;
import com.cccis.cccone.services.referenceData.ReferenceDataService;
import com.cccis.cccone.services.workfile.WorkFileSearchRestApi;
import com.cccis.framework.core.common.ui.ViewModel;
import io.ktor.http.LinkHeader;
import java.util.NoSuchElementException;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: KPIDashboardViewModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u000e\u0010\u0013\u001a\u00020\u0014H\u0086@¢\u0006\u0002\u0010\u0015J\b\u0010\u0016\u001a\u00020\fH\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000b\u001a\u00020\fX\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u001c\u0010\u000f\u001a\u00020\f8FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u000e\"\u0004\b\u0011\u0010\u0012¨\u0006\u0017"}, d2 = {"Lcom/cccis/cccone/views/kpi/KPIDashboardViewModel;", "Lcom/cccis/framework/core/common/ui/ViewModel;", "", "appViewModel", "Lcom/cccis/cccone/app/AppViewModel;", "referenceDataService", "Lcom/cccis/cccone/services/referenceData/ReferenceDataService;", "workfileSearchRestApi", "Lcom/cccis/cccone/services/workfile/WorkFileSearchRestApi;", "<init>", "(Lcom/cccis/cccone/app/AppViewModel;Lcom/cccis/cccone/services/referenceData/ReferenceDataService;Lcom/cccis/cccone/services/workfile/WorkFileSearchRestApi;)V", LinkHeader.Parameters.Title, "", "getTitle", "()Ljava/lang/String;", "dashboardUrl", "getDashboardUrl", "setDashboardUrl", "(Ljava/lang/String;)V", "tryConnectToRFCloudAsync", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "buildDashboardUrl", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class KPIDashboardViewModel extends ViewModel<Object> {
    public static final int $stable = 8;
    private final AppViewModel appViewModel;
    private String dashboardUrl;
    private final ReferenceDataService referenceDataService;
    private final String title;
    private final WorkFileSearchRestApi workfileSearchRestApi;

    @Inject
    public KPIDashboardViewModel(AppViewModel appViewModel, ReferenceDataService referenceDataService, WorkFileSearchRestApi workfileSearchRestApi) {
        Intrinsics.checkNotNullParameter(appViewModel, "appViewModel");
        Intrinsics.checkNotNullParameter(referenceDataService, "referenceDataService");
        Intrinsics.checkNotNullParameter(workfileSearchRestApi, "workfileSearchRestApi");
        this.appViewModel = appViewModel;
        this.referenceDataService = referenceDataService;
        this.workfileSearchRestApi = workfileSearchRestApi;
        this.title = "KPI Dashboards";
        this.dashboardUrl = buildDashboardUrl();
    }

    public final String getTitle() {
        return this.title;
    }

    public final void setDashboardUrl(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.dashboardUrl = str;
    }

    public final String getDashboardUrl() {
        return buildDashboardUrl();
    }

    public final Object tryConnectToRFCloudAsync(Continuation<? super Unit> continuation) {
        RepairFacility selectedRepairFacility = this.appViewModel.getSelectedRepairFacility();
        if (selectedRepairFacility != null) {
            Object objSearchAsync = this.workfileSearchRestApi.searchAsync(selectedRepairFacility.id, continuation);
            if (objSearchAsync == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                return objSearchAsync;
            }
        }
        return Unit.INSTANCE;
    }

    private final String buildDashboardUrl() {
        for (ClientUrl clientUrl : this.referenceDataService.mo10966getItemList(ReferenceDataType.REFERENCE_DATA_TYPE_CLIENT_URL, true)) {
            if (clientUrl.urlTypeID == ClientUrlType.KPIMobileViewUrl) {
                String url = clientUrl.url;
                Intrinsics.checkNotNullExpressionValue(url, "url");
                String strReplace$default = StringsKt.replace$default(StringsKt.replace$default(url, "{repairFacilityId}", String.valueOf(this.appViewModel.requireSelectedRepairFacility().id), false, 4, (Object) null), "{userId}", String.valueOf(this.appViewModel.getUserId()), false, 4, (Object) null);
                String sessionKey = this.appViewModel.getSessionKey();
                Intrinsics.checkNotNullExpressionValue(sessionKey, "getSessionKey(...)");
                return StringsKt.replace$default(strReplace$default, "{sessionKey}", sessionKey, false, 4, (Object) null);
            }
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }
}
