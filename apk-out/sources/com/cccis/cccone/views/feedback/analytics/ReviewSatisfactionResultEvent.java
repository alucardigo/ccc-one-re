package com.cccis.cccone.views.feedback.analytics;

import com.cccis.cccone.constants.EventNames;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Tracking.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0006\u001a\u00020\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u000bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/cccis/cccone/views/feedback/analytics/ReviewSatisfactionResultEvent;", "Lcom/cccis/cccone/views/feedback/analytics/AppReviewValueEvent;", "satisfaction", "Lcom/cccis/cccone/views/feedback/analytics/FeedbackSatisfaction;", "<init>", "(Lcom/cccis/cccone/views/feedback/analytics/FeedbackSatisfaction;)V", "label", "", "getLabel", "()Ljava/lang/String;", "value", "", "getValue", "()J", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ReviewSatisfactionResultEvent extends AppReviewValueEvent {
    public static final int $stable = 8;
    private final String label;
    private final long value;

    /* JADX INFO: compiled from: Tracking.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[FeedbackSatisfaction.values().length];
            try {
                iArr[FeedbackSatisfaction.Dissatisfied.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[FeedbackSatisfaction.Neutral.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[FeedbackSatisfaction.Satisfied.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ReviewSatisfactionResultEvent(FeedbackSatisfaction satisfaction) {
        String str;
        long j;
        super(EventNames.EVENT_NAME_REVIEW_SATISFACTION_RESULT, null, 0L, 6, null);
        Intrinsics.checkNotNullParameter(satisfaction, "satisfaction");
        int i = WhenMappings.$EnumSwitchMapping$0[satisfaction.ordinal()];
        if (i == 1) {
            str = "dissatisfied_1";
        } else if (i == 2) {
            str = "neutral_3";
        } else {
            if (i != 3) {
                throw new NoWhenBranchMatchedException();
            }
            str = "satisfied_5";
        }
        this.label = str;
        int i2 = WhenMappings.$EnumSwitchMapping$0[satisfaction.ordinal()];
        if (i2 == 1) {
            j = 1;
        } else if (i2 == 2) {
            j = 3;
        } else {
            if (i2 != 3) {
                throw new NoWhenBranchMatchedException();
            }
            j = 5;
        }
        this.value = j;
    }

    @Override // com.cccis.cccone.views.feedback.analytics.AppReviewValueEvent, com.cccis.framework.core.common.analytics.AnalyticsValueEvent
    public String getLabel() {
        return this.label;
    }

    @Override // com.cccis.cccone.views.feedback.analytics.AppReviewValueEvent, com.cccis.framework.core.common.analytics.AnalyticsValueEvent
    public long getValue() {
        return this.value;
    }
}
