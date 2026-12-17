package com.cccis.cccone.rfmobilex.fusionai.analytics;

import com.cccis.cccone.constants.EventNames;
import com.cccis.cccone.xrfmobile.core.analytics.AnalyticsEvent;
import com.google.firebase.messaging.Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FusionPhotoCaptureAnalytics.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/cccis/cccone/rfmobilex/fusionai/analytics/FusionPhotoCaptureAnalyticsEvent;", "Lcom/cccis/cccone/xrfmobile/core/analytics/AnalyticsEvent;", "name", "", "label", Constants.ScionAnalytics.MessageType.DATA_MESSAGE, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "fusionai"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class FusionPhotoCaptureAnalyticsEvent extends AnalyticsEvent {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FusionPhotoCaptureAnalyticsEvent(String name, String str, String str2) {
        super(EventNames.Categories.EVENT_CATEGORY_NAME_PHOTOS, name, str, null, str2, 8, null);
        Intrinsics.checkNotNullParameter(name, "name");
    }

    public /* synthetic */ FusionPhotoCaptureAnalyticsEvent(String str, String str2, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3);
    }
}
