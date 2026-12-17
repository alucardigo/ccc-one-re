package com.cccis.cccone.views.myPay.paySheet.payHistory;

import com.cccis.cccone.constants.EventNames;
import com.cccis.framework.core.common.analytics.IAnalyticsService;
import com.google.firebase.analytics.FirebaseAnalytics;
import io.ktor.http.LinkHeader;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PaysheetPayHistoryViewModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\u0006\u0010\u0019\u001a\u00020\u001aR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0012\u001a\u00020\u0003X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000eR\u0011\u0010\u0014\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000eR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u000e\"\u0004\b\u0017\u0010\u0018¨\u0006\u001b"}, d2 = {"Lcom/cccis/cccone/views/myPay/paySheet/payHistory/PaysheetPayHistoryViewModel;", "", "roNumber", "", "leftTitle", "rightTitle", FirebaseAnalytics.Param.ITEMS, "", "Lcom/cccis/cccone/views/myPay/paySheet/payHistory/PaysheetPayHistoryItemViewModel;", "analyticsService", "Lcom/cccis/framework/core/common/analytics/IAnalyticsService;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lcom/cccis/framework/core/common/analytics/IAnalyticsService;)V", "getLeftTitle", "()Ljava/lang/String;", "getRightTitle", "getItems", "()Ljava/util/List;", LinkHeader.Parameters.Title, "getTitle", "id", "getId", "getRoNumber", "setRoNumber", "(Ljava/lang/String;)V", "trackPayRequestAddFromHistory", "", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class PaysheetPayHistoryViewModel {
    public static final int $stable = 8;
    private final IAnalyticsService analyticsService;
    private final String id;
    private final List<PaysheetPayHistoryItemViewModel> items;
    private final String leftTitle;
    private final String rightTitle;
    private String roNumber;
    private final String title;

    public PaysheetPayHistoryViewModel(String roNumber, String leftTitle, String rightTitle, List<PaysheetPayHistoryItemViewModel> items, IAnalyticsService analyticsService) {
        Intrinsics.checkNotNullParameter(roNumber, "roNumber");
        Intrinsics.checkNotNullParameter(leftTitle, "leftTitle");
        Intrinsics.checkNotNullParameter(rightTitle, "rightTitle");
        Intrinsics.checkNotNullParameter(items, "items");
        Intrinsics.checkNotNullParameter(analyticsService, "analyticsService");
        this.leftTitle = leftTitle;
        this.rightTitle = rightTitle;
        this.items = items;
        this.analyticsService = analyticsService;
        this.title = "Pay History";
        this.id = roNumber;
        this.roNumber = "RO# " + roNumber;
    }

    public final String getLeftTitle() {
        return this.leftTitle;
    }

    public final String getRightTitle() {
        return this.rightTitle;
    }

    public final List<PaysheetPayHistoryItemViewModel> getItems() {
        return this.items;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getId() {
        return this.id;
    }

    public final String getRoNumber() {
        return this.roNumber;
    }

    public final void setRoNumber(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.roNumber = str;
    }

    public final void trackPayRequestAddFromHistory() {
        this.analyticsService.mo11317trackEvent(EventNames.Categories.EVENT_CATEGORY_PAY, EventNames.EVENT_NAME_PAYREQUEST_ADD, "history");
    }
}
