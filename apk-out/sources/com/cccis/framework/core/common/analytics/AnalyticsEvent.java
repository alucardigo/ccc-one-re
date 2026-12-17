package com.cccis.framework.core.common.analytics;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Analytics.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0016\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u000e"}, d2 = {"Lcom/cccis/framework/core/common/analytics/AnalyticsEvent;", "", "category", "Lcom/cccis/framework/core/common/analytics/Category;", "action", "", "label", "<init>", "(Lcom/cccis/framework/core/common/analytics/Category;Ljava/lang/String;Ljava/lang/String;)V", "getCategory", "()Lcom/cccis/framework/core/common/analytics/Category;", "getAction", "()Ljava/lang/String;", "getLabel", "FrameworkCore"}, k = 1, mv = {2, 3, 0}, xi = 48)
public class AnalyticsEvent {
    private final String action;
    private final Category category;
    private final String label;

    public AnalyticsEvent(Category category, String action, String str) {
        Intrinsics.checkNotNullParameter(category, "category");
        Intrinsics.checkNotNullParameter(action, "action");
        this.category = category;
        this.action = action;
        this.label = str;
    }

    public /* synthetic */ AnalyticsEvent(Category category, String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(category, str, (i & 4) != 0 ? null : str2);
    }

    public final Category getCategory() {
        return this.category;
    }

    public String getAction() {
        return this.action;
    }

    public String getLabel() {
        return this.label;
    }
}
