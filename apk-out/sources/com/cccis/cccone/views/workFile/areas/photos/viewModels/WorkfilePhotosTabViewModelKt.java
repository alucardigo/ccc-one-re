package com.cccis.cccone.views.workFile.areas.photos.viewModels;

import androidx.lifecycle.LiveData;
import com.cccis.cccone.views.workFile.areas.photos.ViewEvent;
import com.cccis.framework.camera.ui.thumbnails.CameraThumbnailsViewModelKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WorkfilePhotosTabViewModel.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0018\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0004\u001a\u00020\u0003¨\u0006\u0005"}, d2 = {"trigger", "", "Landroidx/lifecycle/LiveData;", "Lcom/cccis/cccone/views/workFile/areas/photos/ViewEvent;", "event", "androidApp"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class WorkfilePhotosTabViewModelKt {
    public static final void trigger(LiveData<ViewEvent> liveData, ViewEvent event) {
        Intrinsics.checkNotNullParameter(liveData, "<this>");
        Intrinsics.checkNotNullParameter(event, "event");
        CameraThumbnailsViewModelKt.asMutable(liveData).setValue(event);
    }
}
