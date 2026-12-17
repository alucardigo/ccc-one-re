package com.cccis.cccone.views.workFile.areas.photos;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: PhotosViewEvent.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0083\u0004J\n\u0010\r\u001a\u00020\u000eHÖ\u0081\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/photos/AddPhotosFromLibrary;", "Lcom/cccis/cccone/views/workFile/areas/photos/PhotosViewEvent;", "scrollToBottom", "", "<init>", "(Z)V", "getScrollToBottom", "()Z", "component1", "copy", "equals", "other", "", "hashCode", "", "toString", "", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class AddPhotosFromLibrary extends PhotosViewEvent {
    public static final int $stable = 0;
    private final boolean scrollToBottom;

    public AddPhotosFromLibrary() {
        this(false, 1, null);
    }

    public static /* synthetic */ AddPhotosFromLibrary copy$default(AddPhotosFromLibrary addPhotosFromLibrary, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = addPhotosFromLibrary.scrollToBottom;
        }
        return addPhotosFromLibrary.copy(z);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getScrollToBottom() {
        return this.scrollToBottom;
    }

    public final AddPhotosFromLibrary copy(boolean scrollToBottom) {
        return new AddPhotosFromLibrary(scrollToBottom);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof AddPhotosFromLibrary) && this.scrollToBottom == ((AddPhotosFromLibrary) other).scrollToBottom;
    }

    public int hashCode() {
        return Boolean.hashCode(this.scrollToBottom);
    }

    public String toString() {
        return "AddPhotosFromLibrary(scrollToBottom=" + this.scrollToBottom + ")";
    }

    public AddPhotosFromLibrary(boolean z) {
        super(null);
        this.scrollToBottom = z;
    }

    public /* synthetic */ AddPhotosFromLibrary(boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? true : z);
    }

    public final boolean getScrollToBottom() {
        return this.scrollToBottom;
    }
}
