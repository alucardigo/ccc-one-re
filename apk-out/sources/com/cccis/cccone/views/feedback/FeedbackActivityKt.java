package com.cccis.cccone.views.feedback;

import android.app.Activity;
import com.cccis.cccone.R;
import com.cccis.framework.core.android.tools.AndroidUtilKt;
import com.cccis.framework.core.android.tools.ColorResCache;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FeedbackActivity.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\t\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002\u001a\n\u0010\u0003\u001a\u00020\u0001*\u00020\u0002\"\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"setBlueStatusBar", "", "Landroid/app/Activity;", "setWhiteStatusBar", "IS_APP_REVIEW_UI_DISPLAYING", "", "FEEDBACK_TYPE_KEY", "FEEDBACK_SOURCE_KEY", "SATISFACTION_TYPE", "SUBMIT_FEEDBACK_TYPE", FeedbackActivityKt.FEEDBACK_SAVED_STATE_KEY, "FEEDBACK_SUBMIT_ERROR_TITLE", "FEEDBACK_OFFLINE_ERROR_MESSAGE", "IS_THANK_YOU_FINISHING_KEY", "androidApp"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class FeedbackActivityKt {
    public static final String FEEDBACK_OFFLINE_ERROR_MESSAGE = "Unable to submit feedback while offline. Please connect to the internet and try again.";
    public static final String FEEDBACK_SAVED_STATE_KEY = "FEEDBACK_SAVED_STATE_KEY";
    public static final String FEEDBACK_SOURCE_KEY = "feedback_source_key";
    public static final String FEEDBACK_SUBMIT_ERROR_TITLE = "Unable to submit feedback";
    public static final String FEEDBACK_TYPE_KEY = "feedback_type_key";
    public static final String IS_APP_REVIEW_UI_DISPLAYING = "isAppReviewUIShowing";
    public static final String IS_THANK_YOU_FINISHING_KEY = "is_thank_you_finishing_key";
    public static final String SATISFACTION_TYPE = "satisfaction_type";
    public static final String SUBMIT_FEEDBACK_TYPE = "submit_feedback_type";

    public static final void setBlueStatusBar(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "<this>");
        activity.getWindow().setStatusBarColor(ColorResCache.INSTANCE.getOrResolve(activity, R.color.primaryBlue));
        AndroidUtilKt.INSTANCE.setSystemBarTheme(activity, true);
    }

    public static final void setWhiteStatusBar(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "<this>");
        activity.getWindow().setStatusBarColor(ColorResCache.INSTANCE.getOrResolve(activity, R.color.white));
        AndroidUtilKt.INSTANCE.setSystemBarTheme(activity, false);
    }
}
