package com.cccis.cccone.views.myPay.paySheet.paysheetView.paysheetRowBase;

import com.cccis.cccone.constants.EventNames;
import com.cccis.cccone.p002domainobjects.payroll.payChange.PayRequest;
import com.cccis.framework.core.common.analytics.IAnalyticsService;
import com.cccis.framework.core.common.system.Guid;
import com.cccis.framework.ui.android.ApplicationDialog;
import io.ktor.http.LinkHeader;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: PaysheetPayableRowViewModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0017\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010$\u001a\u00020%2\b\u0010&\u001a\u0004\u0018\u00010\t2\b\u0010'\u001a\u0004\u0018\u00010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u001a\u0010\n\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0013\"\u0004\b\u0015\u0010\u0016R\u0016\u0010\u0017\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00190\u0018X\u0082\u0004¢\u0006\u0002\n\u0000R\u0019\u0010\u001a\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00190\u001b8F¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001dR(\u0010\u001f\u001a\u0004\u0018\u00010\u00192\b\u0010\u001e\u001a\u0004\u0018\u00010\u0019@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#¨\u0006("}, d2 = {"Lcom/cccis/cccone/views/myPay/paySheet/paysheetView/paysheetRowBase/PaysheetRowViewModelBase;", "", "isPayRequestEnabled", "", "appDialog", "Lcom/cccis/framework/ui/android/ApplicationDialog;", "analyticsService", "Lcom/cccis/framework/core/common/analytics/IAnalyticsService;", "id", "", LinkHeader.Parameters.Title, "<init>", "(ZLcom/cccis/framework/ui/android/ApplicationDialog;Lcom/cccis/framework/core/common/analytics/IAnalyticsService;Ljava/lang/String;Ljava/lang/String;)V", "()Z", "getAppDialog", "()Lcom/cccis/framework/ui/android/ApplicationDialog;", "getAnalyticsService", "()Lcom/cccis/framework/core/common/analytics/IAnalyticsService;", "getId", "()Ljava/lang/String;", "getTitle", "setTitle", "(Ljava/lang/String;)V", "_payRequestFlow", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/cccis/cccone/domainobjects/payroll/payChange/PayRequest;", "payRequestFlow", "Lkotlinx/coroutines/flow/StateFlow;", "getPayRequestFlow", "()Lkotlinx/coroutines/flow/StateFlow;", "newValue", "payRequest", "getPayRequest", "()Lcom/cccis/cccone/domainobjects/payroll/payChange/PayRequest;", "setPayRequest", "(Lcom/cccis/cccone/domainobjects/payroll/payChange/PayRequest;)V", "trackLoadingErrorEvent", "", "action", "label", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public class PaysheetRowViewModelBase {
    public static final int $stable = 8;
    private final MutableStateFlow<PayRequest> _payRequestFlow;
    private final IAnalyticsService analyticsService;
    private final ApplicationDialog appDialog;
    private final String id;
    private final boolean isPayRequestEnabled;
    private PayRequest payRequest;
    private String title;

    public PaysheetRowViewModelBase(boolean z, ApplicationDialog appDialog, IAnalyticsService analyticsService, String id, String title) {
        Intrinsics.checkNotNullParameter(appDialog, "appDialog");
        Intrinsics.checkNotNullParameter(analyticsService, "analyticsService");
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(title, "title");
        this.isPayRequestEnabled = z;
        this.appDialog = appDialog;
        this.analyticsService = analyticsService;
        this.id = id;
        this.title = title;
        this._payRequestFlow = StateFlowKt.MutableStateFlow(null);
    }

    /* JADX INFO: renamed from: isPayRequestEnabled, reason: from getter */
    public final boolean getIsPayRequestEnabled() {
        return this.isPayRequestEnabled;
    }

    public final ApplicationDialog getAppDialog() {
        return this.appDialog;
    }

    public final IAnalyticsService getAnalyticsService() {
        return this.analyticsService;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ PaysheetRowViewModelBase(boolean z, ApplicationDialog applicationDialog, IAnalyticsService iAnalyticsService, String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 8) != 0) {
            str = Guid.newGuid();
            Intrinsics.checkNotNullExpressionValue(str, "newGuid(...)");
        }
        this(z, applicationDialog, iAnalyticsService, str, (i & 16) != 0 ? "" : str2);
    }

    public final String getId() {
        return this.id;
    }

    public final String getTitle() {
        return this.title;
    }

    public final void setTitle(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.title = str;
    }

    public final StateFlow<PayRequest> getPayRequestFlow() {
        return this._payRequestFlow;
    }

    public final PayRequest getPayRequest() {
        return this.payRequest;
    }

    public final void setPayRequest(PayRequest payRequest) {
        this.payRequest = payRequest;
        this._payRequestFlow.setValue(payRequest);
    }

    public final void trackLoadingErrorEvent(String action, String label) {
        if (action != null) {
            this.analyticsService.mo11317trackEvent(EventNames.Categories.EVENT_CATEGORY_PAY, action, label);
        }
    }
}
