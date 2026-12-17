package com.cccis.framework.camera.ui.thumbnails;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CameraThumbnailsViewModel.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\tJ\u0016\u0010\u0017\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u0019\u001a\u00020\u001aJ\u000e\u0010\u001b\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u000fJ\u0016\u0010\u001c\u001a\u00020\u00152\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u000f0\bH\u0002J\u0006\u0010\u001e\u001a\u00020\u0015J\r\u0010\u001f\u001a\u0004\u0018\u00010 ¢\u0006\u0002\u0010!J\u000f\u0010\"\u001a\u0004\u0018\u00010 H\u0002¢\u0006\u0002\u0010!R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u001d\u0010\f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u000e0\r¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00130\r¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011¨\u0006#"}, d2 = {"Lcom/cccis/framework/camera/ui/thumbnails/ThumbnailsViewModel;", "Landroidx/lifecycle/ViewModel;", "<init>", "()V", "startTime", "Ljava/util/Date;", "endTime", "thumbnailGuids", "", "", "getThumbnailGuids", "()Ljava/util/List;", "thumbnails", "Landroidx/lifecycle/LiveData;", "", "Lcom/cccis/framework/camera/ui/thumbnails/ThumbnailViewModel;", "getThumbnails", "()Landroidx/lifecycle/LiveData;", "isEmptyStateVisible", "", "addPrecaptureThumbnailGuid", "", "guid", "insertThumbnail", "thumbnail", "position", "", "removeThumbnail", "updateState", FirebaseAnalytics.Param.ITEMS, "beginDurationTimer", "endDurationTimer", "", "()Ljava/lang/Long;", "countDuration", "FrameworkCamera"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ThumbnailsViewModel extends ViewModel {
    private Date endTime;
    private final LiveData<Boolean> isEmptyStateVisible;
    private Date startTime;
    private final List<String> thumbnailGuids = new ArrayList();
    private final LiveData<List<ThumbnailViewModel>> thumbnails = new MutableLiveData();

    public ThumbnailsViewModel() {
        MutableLiveData mutableLiveData = new MutableLiveData();
        mutableLiveData.setValue(true);
        this.isEmptyStateVisible = mutableLiveData;
    }

    public final List<String> getThumbnailGuids() {
        return this.thumbnailGuids;
    }

    public final LiveData<List<ThumbnailViewModel>> getThumbnails() {
        return this.thumbnails;
    }

    public final LiveData<Boolean> isEmptyStateVisible() {
        return this.isEmptyStateVisible;
    }

    public final void addPrecaptureThumbnailGuid(String guid) {
        Intrinsics.checkNotNullParameter(guid, "guid");
        this.thumbnailGuids.add(guid);
    }

    public final void insertThumbnail(ThumbnailViewModel thumbnail, int position) {
        ArrayList arrayList;
        Object next;
        Intrinsics.checkNotNullParameter(thumbnail, "thumbnail");
        List<ThumbnailViewModel> value = this.thumbnails.getValue();
        if (value == null || (arrayList = CollectionsKt.toMutableList((Collection) value)) == null) {
            arrayList = new ArrayList();
        }
        arrayList.add(position, thumbnail);
        Iterator<T> it = this.thumbnailGuids.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.areEqual((String) next, thumbnail.getAttachmentGuid()));
        if (next == null) {
            addPrecaptureThumbnailGuid(thumbnail.getAttachmentGuid());
        }
        updateState(arrayList);
    }

    public final void removeThumbnail(ThumbnailViewModel thumbnail) {
        ArrayList arrayList;
        Intrinsics.checkNotNullParameter(thumbnail, "thumbnail");
        List<ThumbnailViewModel> value = this.thumbnails.getValue();
        if (value == null || (arrayList = CollectionsKt.toMutableList((Collection) value)) == null) {
            arrayList = new ArrayList();
        }
        arrayList.remove(thumbnail);
        Iterator<T> it = this.thumbnailGuids.iterator();
        Object obj = null;
        boolean z = false;
        Object obj2 = null;
        while (true) {
            if (!it.hasNext()) {
                if (!z) {
                    break;
                }
                obj = obj2;
                break;
            } else {
                Object next = it.next();
                if (Intrinsics.areEqual((String) next, thumbnail.getAttachmentGuid())) {
                    if (z) {
                        break;
                    }
                    z = true;
                    obj2 = next;
                }
            }
        }
        String str = (String) obj;
        if (str != null) {
            this.thumbnailGuids.remove(str);
        }
        updateState(arrayList);
    }

    private final void updateState(List<ThumbnailViewModel> items) {
        CameraThumbnailsViewModelKt.asMutable(this.isEmptyStateVisible).setValue(Boolean.valueOf(items.isEmpty()));
        CameraThumbnailsViewModelKt.asMutable(this.thumbnails).setValue(items);
    }

    public final void beginDurationTimer() {
        this.startTime = new Date();
    }

    public final Long endDurationTimer() {
        this.endTime = new Date();
        return countDuration();
    }

    private final Long countDuration() {
        Date date = this.startTime;
        if (date != null) {
            long time = date.getTime();
            Date date2 = this.endTime;
            if (date2 != null) {
                return Long.valueOf(date2.getTime() - time);
            }
        }
        return null;
    }
}
