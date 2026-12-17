package com.cccis.cccone.views.workFile.areas.photos.fastPhoto360;

import com.cccis.framework.core.common.analytics.AnalyticsValueEvent;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: FastPhotoAnalytics.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001B'\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0014\u0010\u0005\u001a\u00020\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r\u0082\u0001\t\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u0015\u0016¨\u0006\u0017"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/photos/fastPhoto360/FastPhotoValueEvent;", "Lcom/cccis/framework/core/common/analytics/AnalyticsValueEvent;", "action", "", "label", "value", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;J)V", "getAction", "()Ljava/lang/String;", "getLabel", "getValue", "()J", "Lcom/cccis/cccone/views/workFile/areas/photos/fastPhoto360/FastPhotoCapture;", "Lcom/cccis/cccone/views/workFile/areas/photos/fastPhoto360/FastPhotoEnter;", "Lcom/cccis/cccone/views/workFile/areas/photos/fastPhoto360/FastPhotoExit;", "Lcom/cccis/cccone/views/workFile/areas/photos/fastPhoto360/FastPhotoExitComplete;", "Lcom/cccis/cccone/views/workFile/areas/photos/fastPhoto360/FastPhotoExitIncomplete;", "Lcom/cccis/cccone/views/workFile/areas/photos/fastPhoto360/FastPhotoExitPhotoCount;", "Lcom/cccis/cccone/views/workFile/areas/photos/fastPhoto360/FastPhotoManualBackward;", "Lcom/cccis/cccone/views/workFile/areas/photos/fastPhoto360/FastPhotoManualForward;", "Lcom/cccis/cccone/views/workFile/areas/photos/fastPhoto360/FastPhotoRetake;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class FastPhotoValueEvent extends AnalyticsValueEvent {
    public static final int $stable = 8;
    private final String action;
    private final String label;
    private final long value;

    public /* synthetic */ FastPhotoValueEvent(String str, String str2, long j, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, j);
    }

    public /* synthetic */ FastPhotoValueEvent(String str, String str2, long j, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? 1L : j, null);
    }

    @Override // com.cccis.framework.core.common.analytics.AnalyticsValueEvent
    public String getAction() {
        return this.action;
    }

    @Override // com.cccis.framework.core.common.analytics.AnalyticsValueEvent
    public String getLabel() {
        return this.label;
    }

    @Override // com.cccis.framework.core.common.analytics.AnalyticsValueEvent
    public long getValue() {
        return this.value;
    }

    private FastPhotoValueEvent(String str, String str2, long j) {
        super(PhotoCategory.INSTANCE, str, str2, j);
        this.action = str;
        this.label = str2;
        this.value = j;
    }
}
