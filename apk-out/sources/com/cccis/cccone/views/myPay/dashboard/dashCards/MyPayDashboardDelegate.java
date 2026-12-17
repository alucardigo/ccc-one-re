package com.cccis.cccone.views.myPay.dashboard.dashCards;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MyPayDashboardView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\u0018\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tH&¨\u0006\u000bÀ\u0006\u0003"}, d2 = {"Lcom/cccis/cccone/views/myPay/dashboard/dashCards/MyPayDashboardDelegate;", "", "onSideMenuButtonClicked", "", "launchPaysheetDetail", "ctx", "Lcom/cccis/cccone/views/myPay/dashboard/dashCards/MyPayDashboardContext;", "launchPDFViewer", "payStubId", "", "fileName", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface MyPayDashboardDelegate {
    void launchPDFViewer(String payStubId, String fileName);

    default void launchPaysheetDetail(MyPayDashboardContext ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
    }

    default void onSideMenuButtonClicked() {
    }

    /* JADX INFO: compiled from: MyPayDashboardView.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static void onSideMenuButtonClicked(MyPayDashboardDelegate myPayDashboardDelegate) {
            MyPayDashboardDelegate.super.onSideMenuButtonClicked();
        }

        @Deprecated
        public static void launchPaysheetDetail(MyPayDashboardDelegate myPayDashboardDelegate, MyPayDashboardContext ctx) {
            Intrinsics.checkNotNullParameter(ctx, "ctx");
            MyPayDashboardDelegate.super.launchPaysheetDetail(ctx);
        }
    }
}
