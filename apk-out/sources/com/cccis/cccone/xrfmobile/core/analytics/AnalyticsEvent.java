package com.cccis.cccone.xrfmobile.core.analytics;

import com.google.firebase.messaging.Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AnalyticsEvent.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\f\b&\u0018\u00002\u00020\u0001B;\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0014\u0010\u0004\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0096\u0004¢\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u000f\u0010\u0010R\u0016\u0010\b\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\f¨\u0006\u0013"}, d2 = {"Lcom/cccis/cccone/xrfmobile/core/analytics/AnalyticsEvent;", "Lcom/cccis/cccone/xrfmobile/core/analytics/IAnalyticsEvent;", "category", "", "name", "label", "value", "", Constants.ScionAnalytics.MessageType.DATA_MESSAGE, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;)V", "getCategory", "()Ljava/lang/String;", "getName", "getLabel", "getValue", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getData", "core"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class AnalyticsEvent implements IAnalyticsEvent {
    private final String category;
    private final String data;
    private final String label;
    private final String name;
    private final Long value;

    public AnalyticsEvent(String category, String name, String str, Long l, String str2) {
        Intrinsics.checkNotNullParameter(category, "category");
        Intrinsics.checkNotNullParameter(name, "name");
        this.category = category;
        this.name = name;
        this.label = str;
        this.value = l;
        this.data = str2;
    }

    public /* synthetic */ AnalyticsEvent(String str, String str2, String str3, Long l, String str4, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : l, (i & 16) != 0 ? null : str4);
    }

    @Override // com.cccis.cccone.xrfmobile.core.analytics.IAnalyticsEvent
    public String getCategory() {
        return this.category;
    }

    @Override // com.cccis.cccone.xrfmobile.core.analytics.IAnalyticsEvent
    public String getName() {
        return this.name;
    }

    @Override // com.cccis.cccone.xrfmobile.core.analytics.IAnalyticsEvent
    public String getLabel() {
        return this.label;
    }

    @Override // com.cccis.cccone.xrfmobile.core.analytics.IAnalyticsEvent
    public Long getValue() {
        return this.value;
    }

    @Override // com.cccis.cccone.xrfmobile.core.analytics.IAnalyticsEvent
    public String getData() {
        return this.data;
    }
}
