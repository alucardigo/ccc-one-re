package com.cccis.cccone.xrfmobile.core.analytics;

import com.google.firebase.messaging.Constants;
import kotlin.Metadata;

/* JADX INFO: compiled from: AnalyticsEvent.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0012\u0010\u0006\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\u0005R\u0014\u0010\b\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\u0005R\u0014\u0010\n\u001a\u0004\u0018\u00010\u000bX¦\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0005¨\u0006\u0010À\u0006\u0003"}, d2 = {"Lcom/cccis/cccone/xrfmobile/core/analytics/IAnalyticsEvent;", "", "category", "", "getCategory", "()Ljava/lang/String;", "name", "getName", "label", "getLabel", "value", "", "getValue", "()Ljava/lang/Long;", Constants.ScionAnalytics.MessageType.DATA_MESSAGE, "getData", "core"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface IAnalyticsEvent {
    String getCategory();

    String getData();

    String getLabel();

    String getName();

    Long getValue();
}
