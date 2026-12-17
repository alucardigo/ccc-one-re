package com.cccis.cccone.rfmobilex.workfilecommon.photoViewer.analytics;

import com.cccis.cccone.constants.EventNames;
import com.cccis.cccone.xrfmobile.core.analytics.AnalyticsEvent;
import com.google.firebase.messaging.Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WorkfilePhotoViewerAnalytics.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/cccis/cccone/rfmobilex/workfilecommon/photoViewer/analytics/WorkfilePhotoViewerAnalyticsEvent;", "Lcom/cccis/cccone/xrfmobile/core/analytics/AnalyticsEvent;", "name", "", "label", "value", "", Constants.ScionAnalytics.MessageType.DATA_MESSAGE, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;)V", "workfileCommon"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class WorkfilePhotoViewerAnalyticsEvent extends AnalyticsEvent {
    public /* synthetic */ WorkfilePhotoViewerAnalyticsEvent(String str, String str2, Long l, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? 1L : l, (i & 8) != 0 ? null : str3);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WorkfilePhotoViewerAnalyticsEvent(String name, String str, Long l, String str2) {
        super(EventNames.Categories.EVENT_CATEGORY_NAME_PHOTOS, name, str, l, str2);
        Intrinsics.checkNotNullParameter(name, "name");
    }
}
