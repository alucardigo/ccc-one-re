package com.cccis.cccone.views.workFile.areas.photos.viewModels;

import com.cccis.cccone.constants.EventNames;
import com.cccis.cccone.p002domainobjects.AttachmentClassificationType;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PhotoThumbnailType.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0006\n\u000b\f\r\u000e\u000fB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\b\u001a\u00020\tR\u0012\u0010\u0004\u001a\u00020\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007\u0082\u0001\u0006\u0010\u0011\u0012\u0013\u0014\u0015¨\u0006\u0016"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/photos/viewModels/PhotoThumbnailType;", "", "<init>", "()V", "classificationType", "Lcom/cccis/cccone/domainobjects/AttachmentClassificationType;", "getClassificationType", "()Lcom/cccis/cccone/domainobjects/AttachmentClassificationType;", "toImageSource", "Lcom/cccis/cccone/views/workFile/areas/photos/viewModels/ImageSource;", "Exterior", "Damage", EventNames.Categories.EVENT_CATEGORY_NAME_VEHICLE, "Additional", "PrimaryPhoto", "VehicleTab", "Lcom/cccis/cccone/views/workFile/areas/photos/viewModels/PhotoThumbnailType$Additional;", "Lcom/cccis/cccone/views/workFile/areas/photos/viewModels/PhotoThumbnailType$Damage;", "Lcom/cccis/cccone/views/workFile/areas/photos/viewModels/PhotoThumbnailType$Exterior;", "Lcom/cccis/cccone/views/workFile/areas/photos/viewModels/PhotoThumbnailType$PrimaryPhoto;", "Lcom/cccis/cccone/views/workFile/areas/photos/viewModels/PhotoThumbnailType$Vehicle;", "Lcom/cccis/cccone/views/workFile/areas/photos/viewModels/PhotoThumbnailType$VehicleTab;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class PhotoThumbnailType {
    public static final int $stable = 0;

    public /* synthetic */ PhotoThumbnailType(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public abstract AttachmentClassificationType getClassificationType();

    private PhotoThumbnailType() {
    }

    /* JADX INFO: compiled from: PhotoThumbnailType.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/photos/viewModels/PhotoThumbnailType$Exterior;", "Lcom/cccis/cccone/views/workFile/areas/photos/viewModels/PhotoThumbnailType;", "classificationType", "Lcom/cccis/cccone/domainobjects/AttachmentClassificationType;", "<init>", "(Lcom/cccis/cccone/domainobjects/AttachmentClassificationType;)V", "getClassificationType", "()Lcom/cccis/cccone/domainobjects/AttachmentClassificationType;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Exterior extends PhotoThumbnailType {
        public static final int $stable = 0;
        private final AttachmentClassificationType classificationType;

        public static /* synthetic */ Exterior copy$default(Exterior exterior, AttachmentClassificationType attachmentClassificationType, int i, Object obj) {
            if ((i & 1) != 0) {
                attachmentClassificationType = exterior.classificationType;
            }
            return exterior.copy(attachmentClassificationType);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final AttachmentClassificationType getClassificationType() {
            return this.classificationType;
        }

        public final Exterior copy(AttachmentClassificationType classificationType) {
            Intrinsics.checkNotNullParameter(classificationType, "classificationType");
            return new Exterior(classificationType);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Exterior) && this.classificationType == ((Exterior) other).classificationType;
        }

        public int hashCode() {
            return this.classificationType.hashCode();
        }

        public String toString() {
            return "Exterior(classificationType=" + this.classificationType + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Exterior(AttachmentClassificationType classificationType) {
            super(null);
            Intrinsics.checkNotNullParameter(classificationType, "classificationType");
            this.classificationType = classificationType;
        }

        @Override // com.cccis.cccone.views.workFile.areas.photos.viewModels.PhotoThumbnailType
        public AttachmentClassificationType getClassificationType() {
            return this.classificationType;
        }
    }

    /* JADX INFO: compiled from: PhotoThumbnailType.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/photos/viewModels/PhotoThumbnailType$Damage;", "Lcom/cccis/cccone/views/workFile/areas/photos/viewModels/PhotoThumbnailType;", "classificationType", "Lcom/cccis/cccone/domainobjects/AttachmentClassificationType;", "<init>", "(Lcom/cccis/cccone/domainobjects/AttachmentClassificationType;)V", "getClassificationType", "()Lcom/cccis/cccone/domainobjects/AttachmentClassificationType;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Damage extends PhotoThumbnailType {
        public static final int $stable = 0;
        private final AttachmentClassificationType classificationType;

        public static /* synthetic */ Damage copy$default(Damage damage, AttachmentClassificationType attachmentClassificationType, int i, Object obj) {
            if ((i & 1) != 0) {
                attachmentClassificationType = damage.classificationType;
            }
            return damage.copy(attachmentClassificationType);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final AttachmentClassificationType getClassificationType() {
            return this.classificationType;
        }

        public final Damage copy(AttachmentClassificationType classificationType) {
            Intrinsics.checkNotNullParameter(classificationType, "classificationType");
            return new Damage(classificationType);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Damage) && this.classificationType == ((Damage) other).classificationType;
        }

        public int hashCode() {
            return this.classificationType.hashCode();
        }

        public String toString() {
            return "Damage(classificationType=" + this.classificationType + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Damage(AttachmentClassificationType classificationType) {
            super(null);
            Intrinsics.checkNotNullParameter(classificationType, "classificationType");
            this.classificationType = classificationType;
        }

        @Override // com.cccis.cccone.views.workFile.areas.photos.viewModels.PhotoThumbnailType
        public AttachmentClassificationType getClassificationType() {
            return this.classificationType;
        }
    }

    /* JADX INFO: compiled from: PhotoThumbnailType.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/photos/viewModels/PhotoThumbnailType$Vehicle;", "Lcom/cccis/cccone/views/workFile/areas/photos/viewModels/PhotoThumbnailType;", "classificationType", "Lcom/cccis/cccone/domainobjects/AttachmentClassificationType;", "<init>", "(Lcom/cccis/cccone/domainobjects/AttachmentClassificationType;)V", "getClassificationType", "()Lcom/cccis/cccone/domainobjects/AttachmentClassificationType;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Vehicle extends PhotoThumbnailType {
        public static final int $stable = 0;
        private final AttachmentClassificationType classificationType;

        public static /* synthetic */ Vehicle copy$default(Vehicle vehicle, AttachmentClassificationType attachmentClassificationType, int i, Object obj) {
            if ((i & 1) != 0) {
                attachmentClassificationType = vehicle.classificationType;
            }
            return vehicle.copy(attachmentClassificationType);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final AttachmentClassificationType getClassificationType() {
            return this.classificationType;
        }

        public final Vehicle copy(AttachmentClassificationType classificationType) {
            Intrinsics.checkNotNullParameter(classificationType, "classificationType");
            return new Vehicle(classificationType);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Vehicle) && this.classificationType == ((Vehicle) other).classificationType;
        }

        public int hashCode() {
            return this.classificationType.hashCode();
        }

        public String toString() {
            return "Vehicle(classificationType=" + this.classificationType + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Vehicle(AttachmentClassificationType classificationType) {
            super(null);
            Intrinsics.checkNotNullParameter(classificationType, "classificationType");
            this.classificationType = classificationType;
        }

        @Override // com.cccis.cccone.views.workFile.areas.photos.viewModels.PhotoThumbnailType
        public AttachmentClassificationType getClassificationType() {
            return this.classificationType;
        }
    }

    /* JADX INFO: compiled from: PhotoThumbnailType.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/photos/viewModels/PhotoThumbnailType$Additional;", "Lcom/cccis/cccone/views/workFile/areas/photos/viewModels/PhotoThumbnailType;", "classificationType", "Lcom/cccis/cccone/domainobjects/AttachmentClassificationType;", "<init>", "(Lcom/cccis/cccone/domainobjects/AttachmentClassificationType;)V", "getClassificationType", "()Lcom/cccis/cccone/domainobjects/AttachmentClassificationType;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Additional extends PhotoThumbnailType {
        public static final int $stable = 0;
        private final AttachmentClassificationType classificationType;

        /* JADX WARN: Multi-variable type inference failed */
        public Additional() {
            this(null, 1, 0 == true ? 1 : 0);
        }

        public static /* synthetic */ Additional copy$default(Additional additional, AttachmentClassificationType attachmentClassificationType, int i, Object obj) {
            if ((i & 1) != 0) {
                attachmentClassificationType = additional.classificationType;
            }
            return additional.copy(attachmentClassificationType);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final AttachmentClassificationType getClassificationType() {
            return this.classificationType;
        }

        public final Additional copy(AttachmentClassificationType classificationType) {
            Intrinsics.checkNotNullParameter(classificationType, "classificationType");
            return new Additional(classificationType);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Additional) && this.classificationType == ((Additional) other).classificationType;
        }

        public int hashCode() {
            return this.classificationType.hashCode();
        }

        public String toString() {
            return "Additional(classificationType=" + this.classificationType + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Additional(AttachmentClassificationType classificationType) {
            super(null);
            Intrinsics.checkNotNullParameter(classificationType, "classificationType");
            this.classificationType = classificationType;
        }

        public /* synthetic */ Additional(AttachmentClassificationType attachmentClassificationType, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? AttachmentClassificationType.Undefined : attachmentClassificationType);
        }

        @Override // com.cccis.cccone.views.workFile.areas.photos.viewModels.PhotoThumbnailType
        public AttachmentClassificationType getClassificationType() {
            return this.classificationType;
        }
    }

    /* JADX INFO: compiled from: PhotoThumbnailType.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/photos/viewModels/PhotoThumbnailType$PrimaryPhoto;", "Lcom/cccis/cccone/views/workFile/areas/photos/viewModels/PhotoThumbnailType;", "classificationType", "Lcom/cccis/cccone/domainobjects/AttachmentClassificationType;", "<init>", "(Lcom/cccis/cccone/domainobjects/AttachmentClassificationType;)V", "getClassificationType", "()Lcom/cccis/cccone/domainobjects/AttachmentClassificationType;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class PrimaryPhoto extends PhotoThumbnailType {
        public static final int $stable = 0;
        private final AttachmentClassificationType classificationType;

        public static /* synthetic */ PrimaryPhoto copy$default(PrimaryPhoto primaryPhoto, AttachmentClassificationType attachmentClassificationType, int i, Object obj) {
            if ((i & 1) != 0) {
                attachmentClassificationType = primaryPhoto.classificationType;
            }
            return primaryPhoto.copy(attachmentClassificationType);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final AttachmentClassificationType getClassificationType() {
            return this.classificationType;
        }

        public final PrimaryPhoto copy(AttachmentClassificationType classificationType) {
            Intrinsics.checkNotNullParameter(classificationType, "classificationType");
            return new PrimaryPhoto(classificationType);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof PrimaryPhoto) && this.classificationType == ((PrimaryPhoto) other).classificationType;
        }

        public int hashCode() {
            return this.classificationType.hashCode();
        }

        public String toString() {
            return "PrimaryPhoto(classificationType=" + this.classificationType + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public PrimaryPhoto(AttachmentClassificationType classificationType) {
            super(null);
            Intrinsics.checkNotNullParameter(classificationType, "classificationType");
            this.classificationType = classificationType;
        }

        @Override // com.cccis.cccone.views.workFile.areas.photos.viewModels.PhotoThumbnailType
        public AttachmentClassificationType getClassificationType() {
            return this.classificationType;
        }
    }

    /* JADX INFO: compiled from: PhotoThumbnailType.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/photos/viewModels/PhotoThumbnailType$VehicleTab;", "Lcom/cccis/cccone/views/workFile/areas/photos/viewModels/PhotoThumbnailType;", "classificationType", "Lcom/cccis/cccone/domainobjects/AttachmentClassificationType;", "<init>", "(Lcom/cccis/cccone/domainobjects/AttachmentClassificationType;)V", "getClassificationType", "()Lcom/cccis/cccone/domainobjects/AttachmentClassificationType;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class VehicleTab extends PhotoThumbnailType {
        public static final int $stable = 0;
        private final AttachmentClassificationType classificationType;

        public static /* synthetic */ VehicleTab copy$default(VehicleTab vehicleTab, AttachmentClassificationType attachmentClassificationType, int i, Object obj) {
            if ((i & 1) != 0) {
                attachmentClassificationType = vehicleTab.classificationType;
            }
            return vehicleTab.copy(attachmentClassificationType);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final AttachmentClassificationType getClassificationType() {
            return this.classificationType;
        }

        public final VehicleTab copy(AttachmentClassificationType classificationType) {
            Intrinsics.checkNotNullParameter(classificationType, "classificationType");
            return new VehicleTab(classificationType);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof VehicleTab) && this.classificationType == ((VehicleTab) other).classificationType;
        }

        public int hashCode() {
            return this.classificationType.hashCode();
        }

        public String toString() {
            return "VehicleTab(classificationType=" + this.classificationType + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public VehicleTab(AttachmentClassificationType classificationType) {
            super(null);
            Intrinsics.checkNotNullParameter(classificationType, "classificationType");
            this.classificationType = classificationType;
        }

        @Override // com.cccis.cccone.views.workFile.areas.photos.viewModels.PhotoThumbnailType
        public AttachmentClassificationType getClassificationType() {
            return this.classificationType;
        }
    }

    public final ImageSource toImageSource() {
        if (this instanceof Exterior) {
            return ImageSource.Exterior;
        }
        if (this instanceof Damage) {
            return ImageSource.Damage;
        }
        if (this instanceof Vehicle) {
            return ImageSource.Vehicle;
        }
        if (this instanceof Additional) {
            return ImageSource.Additional;
        }
        throw new AssertionError("unexpected PhotoThumbnailType " + this);
    }
}
