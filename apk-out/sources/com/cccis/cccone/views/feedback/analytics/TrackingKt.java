package com.cccis.cccone.views.feedback.analytics;

import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Tracking.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002\u001a\u0013\u0010\u0003\u001a\u0004\u0018\u00010\u0002*\u0004\u0018\u00010\u0004¢\u0006\u0002\u0010\u0005¨\u0006\u0006"}, d2 = {"toAnalyticsLabel", "", "Lcom/cccis/cccone/views/feedback/analytics/FeedbackSource;", "toFeedbackSource", "", "(Ljava/lang/Integer;)Lcom/cccis/cccone/views/feedback/analytics/FeedbackSource;", "androidApp"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class TrackingKt {

    /* JADX INFO: compiled from: Tracking.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[FeedbackSource.values().length];
            try {
                iArr[FeedbackSource.Menu.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[FeedbackSource.AppReview.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static final String toAnalyticsLabel(FeedbackSource feedbackSource) {
        Intrinsics.checkNotNullParameter(feedbackSource, "<this>");
        int i = WhenMappings.$EnumSwitchMapping$0[feedbackSource.ordinal()];
        if (i == 1) {
            return "from_menu";
        }
        if (i != 2) {
            throw new NoWhenBranchMatchedException();
        }
        return "from_app_review";
    }

    public static final FeedbackSource toFeedbackSource(Integer num) {
        if (num == null) {
            return null;
        }
        int iIntValue = num.intValue();
        if (iIntValue == FeedbackSource.Menu.ordinal()) {
            return FeedbackSource.Menu;
        }
        if (iIntValue == FeedbackSource.AppReview.ordinal()) {
            return FeedbackSource.AppReview;
        }
        return null;
    }
}
