package com.cccis.cccone.views.workFile.photoCapture.API;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AttachmentProcessor.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\n"}, d2 = {"Lcom/cccis/cccone/views/workFile/photoCapture/API/ProcessPhotoResult;", "", "fullSizeItem", "Lcom/cccis/cccone/views/workFile/photoCapture/API/ProcessPhotoResultItem;", "thumbnailItem", "<init>", "(Lcom/cccis/cccone/views/workFile/photoCapture/API/ProcessPhotoResultItem;Lcom/cccis/cccone/views/workFile/photoCapture/API/ProcessPhotoResultItem;)V", "getFullSizeItem", "()Lcom/cccis/cccone/views/workFile/photoCapture/API/ProcessPhotoResultItem;", "getThumbnailItem", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ProcessPhotoResult {
    public static final int $stable = 8;
    private final ProcessPhotoResultItem fullSizeItem;
    private final ProcessPhotoResultItem thumbnailItem;

    public ProcessPhotoResult(ProcessPhotoResultItem fullSizeItem, ProcessPhotoResultItem thumbnailItem) {
        Intrinsics.checkNotNullParameter(fullSizeItem, "fullSizeItem");
        Intrinsics.checkNotNullParameter(thumbnailItem, "thumbnailItem");
        this.fullSizeItem = fullSizeItem;
        this.thumbnailItem = thumbnailItem;
    }

    public final ProcessPhotoResultItem getFullSizeItem() {
        return this.fullSizeItem;
    }

    public final ProcessPhotoResultItem getThumbnailItem() {
        return this.thumbnailItem;
    }
}
