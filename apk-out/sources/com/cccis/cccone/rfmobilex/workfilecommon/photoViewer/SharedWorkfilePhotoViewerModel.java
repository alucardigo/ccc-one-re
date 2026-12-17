package com.cccis.cccone.rfmobilex.workfilecommon.photoViewer;

import com.cccis.cccone.rfmobilex.workfilecommon.photoDetail.PhotoDetailModel;
import com.cccis.cccone.rfmobilex.workfilecommon.photoDetail.PhotoDetailModel$$serializer;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.SerializationConstructorMarker;

/* JADX INFO: compiled from: SharedWorkfilePhotoViewerModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 62\u00020\u0001:\u000256BG\u0012\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fBU\b\u0010\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\t\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u000b\u0010\u0011J\u000e\u0010 \u001a\u00020\u000e2\u0006\u0010!\u001a\u00020\u0006J\u000f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003HÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\t\u0010%\u001a\u00020\tHÆ\u0003J\t\u0010&\u001a\u00020\tHÆ\u0003JI\u0010'\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\tHÆ\u0001J\u0014\u0010(\u001a\u00020\t2\b\u0010)\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010*\u001a\u00020\u000eHÖ\u0081\u0004J\n\u0010+\u001a\u00020,HÖ\u0081\u0004J%\u0010-\u001a\u00020.2\u0006\u0010/\u001a\u00020\u00002\u0006\u00100\u001a\u0002012\u0006\u00102\u001a\u000203H\u0001¢\u0006\u0002\b4R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\n\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0018R\u0011\u0010\u001a\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u0018R\u0011\u0010\u001c\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u0018R\u0011\u0010\u001e\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b\u001f\u0010\u0018¨\u00067"}, d2 = {"Lcom/cccis/cccone/rfmobilex/workfilecommon/photoViewer/SharedWorkfilePhotoViewerModel;", "", "photoDetails", "", "Lcom/cccis/cccone/rfmobilex/workfilecommon/photoDetail/PhotoDetailModel;", "photos", "Lcom/cccis/cccone/rfmobilex/workfilecommon/photoViewer/WorkfilePhotoModel;", "currentPhotoDetail", "showCamera", "", "dismissPhotoViewer", "<init>", "(Ljava/util/List;Ljava/util/List;Lcom/cccis/cccone/rfmobilex/workfilecommon/photoDetail/PhotoDetailModel;ZZ)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/util/List;Ljava/util/List;Lcom/cccis/cccone/rfmobilex/workfilecommon/photoDetail/PhotoDetailModel;ZZLkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getPhotoDetails", "()Ljava/util/List;", "getPhotos", "getCurrentPhotoDetail", "()Lcom/cccis/cccone/rfmobilex/workfilecommon/photoDetail/PhotoDetailModel;", "getShowCamera", "()Z", "getDismissPhotoViewer", "allPhotosExist", "getAllPhotosExist", "somePhotosExist", "getSomePhotosExist", "noPhotosExist", "getNoPhotosExist", "getPhotoIndex", "model", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "toString", "", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$workfileCommon", "$serializer", "Companion", "workfileCommon"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Serializable
public final /* data */ class SharedWorkfilePhotoViewerModel {
    private final PhotoDetailModel currentPhotoDetail;
    private final boolean dismissPhotoViewer;
    private final List<PhotoDetailModel> photoDetails;
    private final List<WorkfilePhotoModel> photos;
    private final boolean showCamera;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Lazy<KSerializer<Object>>[] $childSerializers = {LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.rfmobilex.workfilecommon.photoViewer.SharedWorkfilePhotoViewerModel$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return SharedWorkfilePhotoViewerModel._childSerializers$_anonymous_();
        }
    }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.rfmobilex.workfilecommon.photoViewer.SharedWorkfilePhotoViewerModel$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return SharedWorkfilePhotoViewerModel._childSerializers$_anonymous_$0();
        }
    }), null, null, null};

    public SharedWorkfilePhotoViewerModel() {
        this((List) null, (List) null, (PhotoDetailModel) null, false, false, 31, (DefaultConstructorMarker) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return new ArrayListSerializer(PhotoDetailModel$$serializer.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$0() {
        return new ArrayListSerializer(WorkfilePhotoModel$$serializer.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SharedWorkfilePhotoViewerModel copy$default(SharedWorkfilePhotoViewerModel sharedWorkfilePhotoViewerModel, List list, List list2, PhotoDetailModel photoDetailModel, boolean z, boolean z2, int i, Object obj) {
        if ((i & 1) != 0) {
            list = sharedWorkfilePhotoViewerModel.photoDetails;
        }
        if ((i & 2) != 0) {
            list2 = sharedWorkfilePhotoViewerModel.photos;
        }
        if ((i & 4) != 0) {
            photoDetailModel = sharedWorkfilePhotoViewerModel.currentPhotoDetail;
        }
        if ((i & 8) != 0) {
            z = sharedWorkfilePhotoViewerModel.showCamera;
        }
        if ((i & 16) != 0) {
            z2 = sharedWorkfilePhotoViewerModel.dismissPhotoViewer;
        }
        boolean z3 = z2;
        PhotoDetailModel photoDetailModel2 = photoDetailModel;
        return sharedWorkfilePhotoViewerModel.copy(list, list2, photoDetailModel2, z, z3);
    }

    public final List<PhotoDetailModel> component1() {
        return this.photoDetails;
    }

    public final List<WorkfilePhotoModel> component2() {
        return this.photos;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final PhotoDetailModel getCurrentPhotoDetail() {
        return this.currentPhotoDetail;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getShowCamera() {
        return this.showCamera;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getDismissPhotoViewer() {
        return this.dismissPhotoViewer;
    }

    public final SharedWorkfilePhotoViewerModel copy(List<PhotoDetailModel> photoDetails, List<WorkfilePhotoModel> photos, PhotoDetailModel currentPhotoDetail, boolean showCamera, boolean dismissPhotoViewer) {
        Intrinsics.checkNotNullParameter(photoDetails, "photoDetails");
        Intrinsics.checkNotNullParameter(photos, "photos");
        return new SharedWorkfilePhotoViewerModel(photoDetails, photos, currentPhotoDetail, showCamera, dismissPhotoViewer);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SharedWorkfilePhotoViewerModel)) {
            return false;
        }
        SharedWorkfilePhotoViewerModel sharedWorkfilePhotoViewerModel = (SharedWorkfilePhotoViewerModel) other;
        return Intrinsics.areEqual(this.photoDetails, sharedWorkfilePhotoViewerModel.photoDetails) && Intrinsics.areEqual(this.photos, sharedWorkfilePhotoViewerModel.photos) && Intrinsics.areEqual(this.currentPhotoDetail, sharedWorkfilePhotoViewerModel.currentPhotoDetail) && this.showCamera == sharedWorkfilePhotoViewerModel.showCamera && this.dismissPhotoViewer == sharedWorkfilePhotoViewerModel.dismissPhotoViewer;
    }

    public int hashCode() {
        int iHashCode = ((this.photoDetails.hashCode() * 31) + this.photos.hashCode()) * 31;
        PhotoDetailModel photoDetailModel = this.currentPhotoDetail;
        return ((((iHashCode + (photoDetailModel == null ? 0 : photoDetailModel.hashCode())) * 31) + Boolean.hashCode(this.showCamera)) * 31) + Boolean.hashCode(this.dismissPhotoViewer);
    }

    public String toString() {
        return "SharedWorkfilePhotoViewerModel(photoDetails=" + this.photoDetails + ", photos=" + this.photos + ", currentPhotoDetail=" + this.currentPhotoDetail + ", showCamera=" + this.showCamera + ", dismissPhotoViewer=" + this.dismissPhotoViewer + ")";
    }

    /* JADX INFO: compiled from: SharedWorkfilePhotoViewerModel.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/cccis/cccone/rfmobilex/workfilecommon/photoViewer/SharedWorkfilePhotoViewerModel$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/cccis/cccone/rfmobilex/workfilecommon/photoViewer/SharedWorkfilePhotoViewerModel;", "workfileCommon"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final KSerializer<SharedWorkfilePhotoViewerModel> serializer() {
            return SharedWorkfilePhotoViewerModel$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ SharedWorkfilePhotoViewerModel(int i, List list, List list2, PhotoDetailModel photoDetailModel, boolean z, boolean z2, SerializationConstructorMarker serializationConstructorMarker) {
        this.photoDetails = (i & 1) == 0 ? CollectionsKt.emptyList() : list;
        if ((i & 2) == 0) {
            this.photos = CollectionsKt.emptyList();
        } else {
            this.photos = list2;
        }
        if ((i & 4) == 0) {
            this.currentPhotoDetail = null;
        } else {
            this.currentPhotoDetail = photoDetailModel;
        }
        if ((i & 8) == 0) {
            this.showCamera = false;
        } else {
            this.showCamera = z;
        }
        if ((i & 16) == 0) {
            this.dismissPhotoViewer = false;
        } else {
            this.dismissPhotoViewer = z2;
        }
    }

    public SharedWorkfilePhotoViewerModel(List<PhotoDetailModel> photoDetails, List<WorkfilePhotoModel> photos, PhotoDetailModel photoDetailModel, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(photoDetails, "photoDetails");
        Intrinsics.checkNotNullParameter(photos, "photos");
        this.photoDetails = photoDetails;
        this.photos = photos;
        this.currentPhotoDetail = photoDetailModel;
        this.showCamera = z;
        this.dismissPhotoViewer = z2;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$workfileCommon(SharedWorkfilePhotoViewerModel self, CompositeEncoder output, SerialDescriptor serialDesc) {
        Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
        if (output.shouldEncodeElementDefault(serialDesc, 0) || !Intrinsics.areEqual(self.photoDetails, CollectionsKt.emptyList())) {
            output.encodeSerializableElement(serialDesc, 0, lazyArr[0].getValue(), self.photoDetails);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 1) || !Intrinsics.areEqual(self.photos, CollectionsKt.emptyList())) {
            output.encodeSerializableElement(serialDesc, 1, lazyArr[1].getValue(), self.photos);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 2) || self.currentPhotoDetail != null) {
            output.encodeNullableSerializableElement(serialDesc, 2, PhotoDetailModel$$serializer.INSTANCE, self.currentPhotoDetail);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 3) || self.showCamera) {
            output.encodeBooleanElement(serialDesc, 3, self.showCamera);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 4) || self.dismissPhotoViewer) {
            output.encodeBooleanElement(serialDesc, 4, self.dismissPhotoViewer);
        }
    }

    public /* synthetic */ SharedWorkfilePhotoViewerModel(List list, List list2, PhotoDetailModel photoDetailModel, boolean z, boolean z2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? CollectionsKt.emptyList() : list, (i & 2) != 0 ? CollectionsKt.emptyList() : list2, (i & 4) != 0 ? null : photoDetailModel, (i & 8) != 0 ? false : z, (i & 16) != 0 ? false : z2);
    }

    public final List<PhotoDetailModel> getPhotoDetails() {
        return this.photoDetails;
    }

    public final List<WorkfilePhotoModel> getPhotos() {
        return this.photos;
    }

    public final PhotoDetailModel getCurrentPhotoDetail() {
        return this.currentPhotoDetail;
    }

    public final boolean getShowCamera() {
        return this.showCamera;
    }

    public final boolean getDismissPhotoViewer() {
        return this.dismissPhotoViewer;
    }

    public final boolean getAllPhotosExist() {
        List<PhotoDetailModel> list = this.photoDetails;
        if ((list instanceof Collection) && list.isEmpty()) {
            return true;
        }
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            if (((PhotoDetailModel) it.next()).getPhoto().getAttachment() == null) {
                return false;
            }
        }
        return true;
    }

    public final boolean getSomePhotosExist() {
        int i;
        int size = this.photoDetails.size();
        List<PhotoDetailModel> list = this.photoDetails;
        if ((list instanceof Collection) && list.isEmpty()) {
            i = 0;
        } else {
            Iterator<T> it = list.iterator();
            i = 0;
            while (it.hasNext()) {
                if (((PhotoDetailModel) it.next()).getPhoto().getAttachment() != null && (i = i + 1) < 0) {
                    CollectionsKt.throwCountOverflow();
                }
            }
        }
        return 1 <= i && i < size;
    }

    public final boolean getNoPhotosExist() {
        List<PhotoDetailModel> list = this.photoDetails;
        if ((list instanceof Collection) && list.isEmpty()) {
            return true;
        }
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            if (((PhotoDetailModel) it.next()).getPhoto().getAttachment() != null) {
                return false;
            }
        }
        return true;
    }

    public final int getPhotoIndex(WorkfilePhotoModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        Iterator<PhotoDetailModel> it = this.photoDetails.iterator();
        int i = 0;
        while (it.hasNext()) {
            if (Intrinsics.areEqual(it.next().getPhoto(), model)) {
                return i;
            }
            i++;
        }
        return -1;
    }
}
