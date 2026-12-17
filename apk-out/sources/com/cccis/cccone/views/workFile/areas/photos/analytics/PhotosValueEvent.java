package com.cccis.cccone.views.workFile.areas.photos.analytics;

import com.cccis.framework.core.common.analytics.AnalyticsValueEvent;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Tracking.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001B'\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0014\u0010\u0005\u001a\u00020\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r\u0082\u0001\u0016\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u0015\u0016\u0017\u0018\u0019\u001a\u001b\u001c\u001d\u001e\u001f !\"#¨\u0006$"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/photos/analytics/PhotosValueEvent;", "Lcom/cccis/framework/core/common/analytics/AnalyticsValueEvent;", "action", "", "label", "value", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;J)V", "getAction", "()Ljava/lang/String;", "getLabel", "getValue", "()J", "Lcom/cccis/cccone/views/workFile/areas/photos/analytics/AdditionalPhotosCaptured;", "Lcom/cccis/cccone/views/workFile/areas/photos/analytics/CameraInterrupted;", "Lcom/cccis/cccone/views/workFile/areas/photos/analytics/LaunchedFromFastPhoto;", "Lcom/cccis/cccone/views/workFile/areas/photos/analytics/LaunchedFromOverviewTabAddButton;", "Lcom/cccis/cccone/views/workFile/areas/photos/analytics/LaunchedFromOverviewTabPlaceholder;", "Lcom/cccis/cccone/views/workFile/areas/photos/analytics/LaunchedFromPhotoDetailRetake;", "Lcom/cccis/cccone/views/workFile/areas/photos/analytics/LaunchedFromPhotoTabAddButton;", "Lcom/cccis/cccone/views/workFile/areas/photos/analytics/LaunchedFromPhotoTabAddFromLibrary;", "Lcom/cccis/cccone/views/workFile/areas/photos/analytics/LaunchedFromPhotoTabPlaceholder;", "Lcom/cccis/cccone/views/workFile/areas/photos/analytics/LaunchedFromVehicleTabPlaceholder;", "Lcom/cccis/cccone/views/workFile/areas/photos/analytics/LaunchedFromVinScan;", "Lcom/cccis/cccone/views/workFile/areas/photos/analytics/LaunchedFromWorkFileMenuCamera;", "Lcom/cccis/cccone/views/workFile/areas/photos/analytics/LaunchedFromWorkFileMenuLibrary;", "Lcom/cccis/cccone/views/workFile/areas/photos/analytics/PhotoCaptured;", "Lcom/cccis/cccone/views/workFile/areas/photos/analytics/PhotoCapturedFromCameraBrightnessChanged;", "Lcom/cccis/cccone/views/workFile/areas/photos/analytics/PhotoCapturedFromCameraFlash;", "Lcom/cccis/cccone/views/workFile/areas/photos/analytics/PhotoCapturedFromCameraZoom;", "Lcom/cccis/cccone/views/workFile/areas/photos/analytics/PhotoCapturedMethod;", "Lcom/cccis/cccone/views/workFile/areas/photos/analytics/PhotoDeleted;", "Lcom/cccis/cccone/views/workFile/areas/photos/analytics/PhotoNamedChanged;", "Lcom/cccis/cccone/views/workFile/areas/photos/analytics/PhotoRetaken;", "Lcom/cccis/cccone/views/workFile/areas/photos/analytics/PhotosImportedFromLibrary;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class PhotosValueEvent extends AnalyticsValueEvent {
    public static final int $stable = 8;
    private final String action;
    private final String label;
    private final long value;

    public /* synthetic */ PhotosValueEvent(String str, String str2, long j, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, j);
    }

    private PhotosValueEvent(String str, String str2, long j) {
        super(Photos.INSTANCE, str, str2, j);
        this.action = str;
        this.label = str2;
        this.value = j;
    }

    public /* synthetic */ PhotosValueEvent(String str, String str2, long j, int i, DefaultConstructorMarker defaultConstructorMarker) {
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
}
