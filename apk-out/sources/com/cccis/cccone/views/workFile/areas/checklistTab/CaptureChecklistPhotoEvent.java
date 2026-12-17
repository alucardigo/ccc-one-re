package com.cccis.cccone.views.workFile.areas.checklistTab;

import com.cccis.cccone.p002domainobjects.PhotoCaptureSource;
import com.cccis.cccone.views.workFile.areas.checklistTab.sopItems.ChecklistSopItemModel;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ChecklistMenuActionsHandler.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/checklistTab/CaptureChecklistPhotoEvent;", "", "captureSource", "Lcom/cccis/cccone/domainobjects/PhotoCaptureSource;", "sopItemModel", "Lcom/cccis/cccone/views/workFile/areas/checklistTab/sopItems/ChecklistSopItemModel;", "<init>", "(Lcom/cccis/cccone/domainobjects/PhotoCaptureSource;Lcom/cccis/cccone/views/workFile/areas/checklistTab/sopItems/ChecklistSopItemModel;)V", "getCaptureSource", "()Lcom/cccis/cccone/domainobjects/PhotoCaptureSource;", "getSopItemModel", "()Lcom/cccis/cccone/views/workFile/areas/checklistTab/sopItems/ChecklistSopItemModel;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class CaptureChecklistPhotoEvent {
    public static final int $stable = 8;
    private final PhotoCaptureSource captureSource;
    private final ChecklistSopItemModel sopItemModel;

    public CaptureChecklistPhotoEvent(PhotoCaptureSource captureSource, ChecklistSopItemModel sopItemModel) {
        Intrinsics.checkNotNullParameter(captureSource, "captureSource");
        Intrinsics.checkNotNullParameter(sopItemModel, "sopItemModel");
        this.captureSource = captureSource;
        this.sopItemModel = sopItemModel;
    }

    public final PhotoCaptureSource getCaptureSource() {
        return this.captureSource;
    }

    public final ChecklistSopItemModel getSopItemModel() {
        return this.sopItemModel;
    }
}
