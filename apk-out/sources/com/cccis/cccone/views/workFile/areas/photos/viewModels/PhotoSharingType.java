package com.cccis.cccone.views.workFile.areas.photos.viewModels;

import io.ktor.http.LinkHeader;
import kotlin.Metadata;

/* JADX INFO: compiled from: PhotoSharingType.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001:\u0004\u0002\u0003\u0004\u0005¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/photos/viewModels/PhotoSharingType;", "", "All", "Customer", "Insurance", "FastPhoto", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface PhotoSharingType {

    /* JADX INFO: compiled from: PhotoSharingType.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/photos/viewModels/PhotoSharingType$All;", "Lcom/cccis/cccone/views/workFile/areas/photos/viewModels/PhotoSharingViewType;", "<init>", "()V", LinkHeader.Parameters.Title, "", "getTitle", "()Ljava/lang/String;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class All implements PhotoSharingViewType {
        public static final int $stable = 0;
        public static final All INSTANCE = new All();
        private static final String title = "All";

        private All() {
        }

        @Override // com.cccis.cccone.views.workFile.areas.photos.viewModels.PhotoSharingViewType
        public String getTitle() {
            return title;
        }
    }

    /* JADX INFO: compiled from: PhotoSharingType.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u0006X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/photos/viewModels/PhotoSharingType$Customer;", "Lcom/cccis/cccone/views/workFile/areas/photos/viewModels/PhotoSharingViewType;", "Lcom/cccis/cccone/views/workFile/areas/photos/viewModels/PhotoSharingType;", "<init>", "()V", LinkHeader.Parameters.Title, "", "getTitle", "()Ljava/lang/String;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Customer implements PhotoSharingViewType, PhotoSharingType {
        public static final int $stable = 0;
        public static final Customer INSTANCE = new Customer();
        private static final String title = "Customer";

        private Customer() {
        }

        @Override // com.cccis.cccone.views.workFile.areas.photos.viewModels.PhotoSharingViewType
        public String getTitle() {
            return title;
        }
    }

    /* JADX INFO: compiled from: PhotoSharingType.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u0006X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/photos/viewModels/PhotoSharingType$Insurance;", "Lcom/cccis/cccone/views/workFile/areas/photos/viewModels/PhotoSharingViewType;", "Lcom/cccis/cccone/views/workFile/areas/photos/viewModels/PhotoSharingType;", "<init>", "()V", LinkHeader.Parameters.Title, "", "getTitle", "()Ljava/lang/String;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Insurance implements PhotoSharingViewType, PhotoSharingType {
        public static final int $stable = 0;
        public static final Insurance INSTANCE = new Insurance();
        private static final String title = "Insurance";

        private Insurance() {
        }

        @Override // com.cccis.cccone.views.workFile.areas.photos.viewModels.PhotoSharingViewType
        public String getTitle() {
            return title;
        }
    }

    /* JADX INFO: compiled from: PhotoSharingType.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u0006X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/photos/viewModels/PhotoSharingType$FastPhoto;", "Lcom/cccis/cccone/views/workFile/areas/photos/viewModels/PhotoSharingViewType;", "Lcom/cccis/cccone/views/workFile/areas/photos/viewModels/PhotoSharingType;", "<init>", "()V", LinkHeader.Parameters.Title, "", "getTitle", "()Ljava/lang/String;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class FastPhoto implements PhotoSharingViewType, PhotoSharingType {
        public static final int $stable = 0;
        public static final FastPhoto INSTANCE = new FastPhoto();
        private static final String title = "FastPhoto";

        private FastPhoto() {
        }

        @Override // com.cccis.cccone.views.workFile.areas.photos.viewModels.PhotoSharingViewType
        public String getTitle() {
            return title;
        }
    }
}
