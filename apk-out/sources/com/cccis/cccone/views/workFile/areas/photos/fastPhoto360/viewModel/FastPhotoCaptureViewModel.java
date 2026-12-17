package com.cccis.cccone.views.workFile.areas.photos.fastPhoto360.viewModel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.SavedStateHandle;
import androidx.lifecycle.ViewModel;
import com.cccis.cccone.p002domainobjects.AttachmentClassificationType;
import com.cccis.cccone.p002domainobjects.WorkFileAttachment;
import com.cccis.framework.camera.ui.thumbnails.CameraThumbnailsViewModelKt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.function.Predicate;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FastPhotoCaptureViewModel.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u000e\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B%\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\b\u0010\u001e\u001a\u00020\u0004H\u0002J\u000e\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\u000fJ\u000e\u0010\"\u001a\u00020 2\u0006\u0010#\u001a\u00020\u0004J\u0016\u0010$\u001a\u00020 2\f\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u0002J\u0010\u0010&\u001a\u00020 2\u0006\u0010'\u001a\u00020\u0004H\u0002J\u0012\u0010(\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010)\u001a\u00020\u0006J\u0012\u0010*\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010)\u001a\u00020\u0006J\u0006\u0010+\u001a\u00020 J\b\u0010,\u001a\u00020 H\u0002J\u0006\u0010-\u001a\u00020 J\r\u0010.\u001a\u0004\u0018\u00010/¢\u0006\u0002\u00100J\u0006\u00101\u001a\u000202J\u0014\u00103\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010)\u001a\u00020\u0006H\u0002J\u0012\u00104\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010)\u001a\u00020\u0006J\u0010\u00105\u001a\u00020 2\u0006\u00106\u001a\u00020\u0004H\u0002R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\rR\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082D¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00040\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00040\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00040\u0018¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0018X\u0082\u0004¢\u0006\u0002\n\u0000R\u001d\u0010\u001c\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0018¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001a¨\u00067"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/photos/fastPhoto360/viewModel/FastPhotoCaptureViewModel;", "Landroidx/lifecycle/ViewModel;", "fastPhotoItems", "", "Lcom/cccis/cccone/views/workFile/areas/photos/fastPhoto360/viewModel/FastPhotoCaptureItemModel;", "isPrimary", "", "savedStateHandle", "Landroidx/lifecycle/SavedStateHandle;", "<init>", "(Ljava/util/List;ZLandroidx/lifecycle/SavedStateHandle;)V", "getFastPhotoItems", "()Ljava/util/List;", "()Z", "CURRENT_ITEM_INDEX_KEY", "", "startTime", "Ljava/util/Date;", "endTime", "initialItem", "currentPhotoItems", "", "sessionPhotos", "currentItem", "Landroidx/lifecycle/LiveData;", "getCurrentItem", "()Landroidx/lifecycle/LiveData;", "previousItem", "photos", "getPhotos", "getInitialItem", "clearAttachmentForGuid", "", "guid", "insertOrUpdateCapturedPhoto", "fastPhoto", "setPhotosState", "attachments", "updateSessionPhotos", "model", "getNextFastPhotoItem", "peekOnly", "getPrevFastPhotoItem", "beginSession", "resetLivePhotos", "endSession", "getSessionDuration", "", "()Ljava/lang/Long;", "getSessionPhotosCount", "", "moveToNextItem", "moveToPreviousItem", "setCurrentItem", "item", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class FastPhotoCaptureViewModel extends ViewModel {
    public static final int $stable = 8;
    private final String CURRENT_ITEM_INDEX_KEY;
    private final LiveData<FastPhotoCaptureItemModel> currentItem;
    private final List<FastPhotoCaptureItemModel> currentPhotoItems;
    private Date endTime;
    private final List<FastPhotoCaptureItemModel> fastPhotoItems;
    private final FastPhotoCaptureItemModel initialItem;
    private final boolean isPrimary;
    private final LiveData<List<FastPhotoCaptureItemModel>> photos;
    private final LiveData<FastPhotoCaptureItemModel> previousItem;
    private final SavedStateHandle savedStateHandle;
    private final List<FastPhotoCaptureItemModel> sessionPhotos;
    private Date startTime;

    public FastPhotoCaptureViewModel(List<FastPhotoCaptureItemModel> fastPhotoItems, boolean z, SavedStateHandle savedStateHandle) {
        Intrinsics.checkNotNullParameter(fastPhotoItems, "fastPhotoItems");
        Intrinsics.checkNotNullParameter(savedStateHandle, "savedStateHandle");
        this.fastPhotoItems = fastPhotoItems;
        this.isPrimary = z;
        this.savedStateHandle = savedStateHandle;
        this.CURRENT_ITEM_INDEX_KEY = "current_item_index";
        this.initialItem = getInitialItem();
        this.currentPhotoItems = CollectionsKt.toMutableList((Collection) fastPhotoItems);
        this.sessionPhotos = new ArrayList();
        this.currentItem = new MutableLiveData();
        this.previousItem = new MutableLiveData();
        this.photos = new MutableLiveData();
    }

    public final List<FastPhotoCaptureItemModel> getFastPhotoItems() {
        return this.fastPhotoItems;
    }

    /* JADX INFO: renamed from: isPrimary, reason: from getter */
    public final boolean getIsPrimary() {
        return this.isPrimary;
    }

    public final LiveData<FastPhotoCaptureItemModel> getCurrentItem() {
        return this.currentItem;
    }

    public final LiveData<List<FastPhotoCaptureItemModel>> getPhotos() {
        return this.photos;
    }

    private final FastPhotoCaptureItemModel getInitialItem() {
        Integer num = (Integer) this.savedStateHandle.get(this.CURRENT_ITEM_INDEX_KEY);
        if (num != null) {
            FastPhotoCaptureItemModel fastPhotoCaptureItemModel = this.fastPhotoItems.get(num.intValue());
            if (fastPhotoCaptureItemModel != null) {
                return fastPhotoCaptureItemModel;
            }
        }
        for (FastPhotoCaptureItemModel fastPhotoCaptureItemModel2 : this.fastPhotoItems) {
            if (fastPhotoCaptureItemModel2.getAttachmentType() == AttachmentClassificationType.Front) {
                return fastPhotoCaptureItemModel2;
            }
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }

    public final void clearAttachmentForGuid(final String guid) {
        ArrayList arrayList;
        Object next;
        WorkFileAttachment attachment;
        Intrinsics.checkNotNullParameter(guid, "guid");
        List<FastPhotoCaptureItemModel> value = this.photos.getValue();
        if (value == null || (arrayList = CollectionsKt.toMutableList((Collection) value)) == null) {
            arrayList = new ArrayList();
        }
        final Function1 function1 = new Function1() { // from class: com.cccis.cccone.views.workFile.areas.photos.fastPhoto360.viewModel.FastPhotoCaptureViewModel$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(FastPhotoCaptureViewModel.clearAttachmentForGuid$lambda$0(guid, (FastPhotoCaptureItemModel) obj));
            }
        };
        if (arrayList.removeIf(new Predicate() { // from class: com.cccis.cccone.views.workFile.areas.photos.fastPhoto360.viewModel.FastPhotoCaptureViewModel$$ExternalSyntheticLambda1
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return ((Boolean) function1.invoke(obj)).booleanValue();
            }
        })) {
            setPhotosState(arrayList);
            Iterator<T> it = this.currentPhotoItems.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                } else {
                    next = it.next();
                    attachment = ((FastPhotoCaptureItemModel) next).getAttachment();
                }
            } while (!Intrinsics.areEqual(attachment != null ? attachment.guid : null, guid));
            FastPhotoCaptureItemModel fastPhotoCaptureItemModel = (FastPhotoCaptureItemModel) next;
            if (fastPhotoCaptureItemModel != null) {
                fastPhotoCaptureItemModel.setAttachment(null);
            }
        }
    }

    static final boolean clearAttachmentForGuid$lambda$0(String str, FastPhotoCaptureItemModel it) {
        Intrinsics.checkNotNullParameter(it, "it");
        WorkFileAttachment attachment = it.getAttachment();
        return Intrinsics.areEqual(attachment != null ? attachment.guid : null, str);
    }

    public final void insertOrUpdateCapturedPhoto(FastPhotoCaptureItemModel fastPhoto) {
        ArrayList arrayList;
        Object next;
        Intrinsics.checkNotNullParameter(fastPhoto, "fastPhoto");
        for (FastPhotoCaptureItemModel fastPhotoCaptureItemModel : this.currentPhotoItems) {
            if (fastPhotoCaptureItemModel.getAttachmentType() == fastPhoto.getAttachmentType()) {
                fastPhotoCaptureItemModel.setAttachment(fastPhoto.getAttachment());
                setCurrentItem(fastPhotoCaptureItemModel);
                List<FastPhotoCaptureItemModel> value = this.photos.getValue();
                if (value == null || (arrayList = CollectionsKt.toMutableList((Collection) value)) == null) {
                    arrayList = new ArrayList();
                }
                Iterator<T> it = arrayList.iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (((FastPhotoCaptureItemModel) next).getAttachmentType() != fastPhoto.getAttachmentType());
                FastPhotoCaptureItemModel fastPhotoCaptureItemModel2 = (FastPhotoCaptureItemModel) next;
                if (fastPhotoCaptureItemModel2 == null) {
                    arrayList.add(fastPhoto);
                    updateSessionPhotos(fastPhoto);
                    fastPhotoCaptureItemModel.trackCaptureEvent(this.isPrimary);
                } else {
                    arrayList.set(arrayList.indexOf(fastPhotoCaptureItemModel2), fastPhoto);
                    updateSessionPhotos(fastPhoto);
                    fastPhotoCaptureItemModel.trackRetakeEvent(this.isPrimary);
                }
                setPhotosState(arrayList);
                return;
            }
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }

    private final void setPhotosState(List<FastPhotoCaptureItemModel> attachments) {
        CameraThumbnailsViewModelKt.asMutable(this.photos).postValue(attachments);
    }

    private final void updateSessionPhotos(FastPhotoCaptureItemModel model) {
        Object next;
        Iterator<T> it = this.sessionPhotos.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (((FastPhotoCaptureItemModel) next).getAttachmentType() != model.getAttachmentType());
        if (((FastPhotoCaptureItemModel) next) == null) {
            this.sessionPhotos.add(model);
        }
    }

    public static /* synthetic */ FastPhotoCaptureItemModel getNextFastPhotoItem$default(FastPhotoCaptureViewModel fastPhotoCaptureViewModel, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        return fastPhotoCaptureViewModel.getNextFastPhotoItem(z);
    }

    public final FastPhotoCaptureItemModel getNextFastPhotoItem(boolean peekOnly) {
        return peekOnly ? moveToNextItem(peekOnly) : this.currentItem.getValue();
    }

    public static /* synthetic */ FastPhotoCaptureItemModel getPrevFastPhotoItem$default(FastPhotoCaptureViewModel fastPhotoCaptureViewModel, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        return fastPhotoCaptureViewModel.getPrevFastPhotoItem(z);
    }

    public final FastPhotoCaptureItemModel getPrevFastPhotoItem(boolean peekOnly) {
        return peekOnly ? moveToPreviousItem(peekOnly) : this.currentItem.getValue();
    }

    public final void beginSession() {
        this.startTime = new Date();
        setCurrentItem(this.initialItem);
        resetLivePhotos();
    }

    private final void resetLivePhotos() {
        ArrayList arrayList;
        List<FastPhotoCaptureItemModel> value = this.photos.getValue();
        if (value == null || (arrayList = CollectionsKt.toMutableList((Collection) value)) == null) {
            arrayList = new ArrayList();
        }
        arrayList.clear();
        List<FastPhotoCaptureItemModel> list = this.fastPhotoItems;
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : list) {
            if (((FastPhotoCaptureItemModel) obj).getAttachment() != null) {
                arrayList2.add(obj);
            }
        }
        arrayList.addAll(arrayList2);
        setPhotosState(arrayList);
    }

    public final void endSession() {
        this.endTime = new Date();
    }

    public final Long getSessionDuration() {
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

    public final int getSessionPhotosCount() {
        return this.sessionPhotos.size();
    }

    static /* synthetic */ FastPhotoCaptureItemModel moveToNextItem$default(FastPhotoCaptureViewModel fastPhotoCaptureViewModel, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        return fastPhotoCaptureViewModel.moveToNextItem(z);
    }

    private final FastPhotoCaptureItemModel moveToNextItem(boolean peekOnly) {
        int iIndexOf = CollectionsKt.indexOf((List<? extends FastPhotoCaptureItemModel>) this.currentPhotoItems, this.currentItem.getValue());
        int i = iIndexOf + 1;
        if (iIndexOf < 0 || i >= this.currentPhotoItems.size()) {
            return null;
        }
        CameraThumbnailsViewModelKt.asMutable(this.previousItem).postValue(this.currentItem.getValue());
        List<FastPhotoCaptureItemModel> list = this.currentPhotoItems;
        if (!peekOnly) {
            setCurrentItem(list.get(i));
            return this.currentItem.getValue();
        }
        return list.get(i);
    }

    public static /* synthetic */ FastPhotoCaptureItemModel moveToPreviousItem$default(FastPhotoCaptureViewModel fastPhotoCaptureViewModel, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        return fastPhotoCaptureViewModel.moveToPreviousItem(z);
    }

    public final FastPhotoCaptureItemModel moveToPreviousItem(boolean peekOnly) {
        int iIndexOf = CollectionsKt.indexOf((List<? extends FastPhotoCaptureItemModel>) this.currentPhotoItems, this.currentItem.getValue());
        int i = iIndexOf - 1;
        if (iIndexOf < 1 || i < 0) {
            return null;
        }
        CameraThumbnailsViewModelKt.asMutable(this.previousItem).postValue(this.currentItem.getValue());
        List<FastPhotoCaptureItemModel> list = this.currentPhotoItems;
        if (!peekOnly) {
            setCurrentItem(list.get(i));
            return this.currentItem.getValue();
        }
        return list.get(i);
    }

    private final void setCurrentItem(FastPhotoCaptureItemModel item) {
        CameraThumbnailsViewModelKt.asMutable(this.currentItem).setValue(item);
        this.savedStateHandle.set(this.CURRENT_ITEM_INDEX_KEY, Integer.valueOf(this.currentPhotoItems.indexOf(item)));
    }
}
