package com.cccis.cccone.views.workFile.areas.photos.viewModels;

import com.cccis.cccone.views.workFile.viewModels.WorkfileCardTitleIdViewModel;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: PhotosCardViewModel.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0002\u0010\u0004R\u0018\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\t¨\u0006\nÀ\u0006\u0003"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/photos/viewModels/PhotosCardViewModel;", "Lcom/cccis/cccone/views/workFile/viewModels/WorkfileCardTitleIdViewModel;", "isEditable", "", "()Z", "thumbnailViewModels", "", "Lcom/cccis/cccone/views/workFile/areas/photos/viewModels/PhotoThumbnailViewModel;", "getThumbnailViewModels", "()Ljava/util/List;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface PhotosCardViewModel extends WorkfileCardTitleIdViewModel {
    List<PhotoThumbnailViewModel> getThumbnailViewModels();

    boolean isEditable();

    /* JADX INFO: compiled from: PhotosCardViewModel.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static String getTitle(PhotosCardViewModel photosCardViewModel) {
            return PhotosCardViewModel.super.getTitle();
        }

        @Deprecated
        public static boolean isMenuVisible(PhotosCardViewModel photosCardViewModel) {
            return PhotosCardViewModel.super.isMenuVisible();
        }
    }
}
