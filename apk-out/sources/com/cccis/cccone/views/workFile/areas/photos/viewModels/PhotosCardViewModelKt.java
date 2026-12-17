package com.cccis.cccone.views.workFile.areas.photos.viewModels;

import com.cccis.cccone.p002domainobjects.AttachmentClassificationType;
import com.cccis.cccone.p002domainobjects.AttachmentClassificationTypeKt;
import com.cccis.cccone.p002domainobjects.WorkFileAttachment;
import com.cccis.cccone.views.workFile.viewModels.Thumbnails;
import com.cccis.framework.core.common.collections.CollectionExtensionsKt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: PhotosCardViewModel.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\u001aB\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00040\u00012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u00012\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\n\u001a(\u0010\f\u001a\u00020\r2\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u00012\u0006\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0002\u001a\u0012\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0002\u001a*\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u00012\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n\u001a*\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u00012\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n¨\u0006\u0015"}, d2 = {"createThumbnailViewModels", "", "Lcom/cccis/cccone/views/workFile/areas/photos/viewModels/PhotoThumbnailViewModel;", "types", "Lcom/cccis/cccone/views/workFile/areas/photos/viewModels/PhotoThumbnailType;", "attachments", "Lcom/cccis/cccone/domainobjects/WorkFileAttachment;", "sharingType", "Lcom/cccis/cccone/views/workFile/areas/photos/viewModels/PhotoSharingViewType;", "isEditable", "", "enablePhotoCountBadge", "countMatchingAttachments", "", "classificationType", "Lcom/cccis/cccone/domainobjects/AttachmentClassificationType;", "label", "", "baseLabel", "createAdditionalThumbnailViewModels", "createChecklistThumbnailViewModels", "androidApp"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class PhotosCardViewModelKt {
    public static /* synthetic */ List createThumbnailViewModels$default(List list, List list2, PhotoSharingViewType photoSharingViewType, boolean z, boolean z2, int i, Object obj) {
        if ((i & 16) != 0) {
            z2 = false;
        }
        return createThumbnailViewModels(list, list2, photoSharingViewType, z, z2);
    }

    public static final List<PhotoThumbnailViewModel> createThumbnailViewModels(List<? extends PhotoThumbnailType> types, List<? extends WorkFileAttachment> attachments, PhotoSharingViewType sharingType, boolean z, boolean z2) {
        Object next;
        String displayLabel;
        Intrinsics.checkNotNullParameter(types, "types");
        Intrinsics.checkNotNullParameter(attachments, "attachments");
        Intrinsics.checkNotNullParameter(sharingType, "sharingType");
        ArrayList arrayList = new ArrayList();
        for (PhotoThumbnailType photoThumbnailType : types) {
            Iterator<T> it = attachments.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (((WorkFileAttachment) next).classification != photoThumbnailType.getClassificationType());
            WorkFileAttachment workFileAttachment = (WorkFileAttachment) next;
            if (workFileAttachment == null || (displayLabel = Thumbnails.INSTANCE.thumbnailDisplayLabel(workFileAttachment, photoThumbnailType.getClassificationType())) == null) {
                displayLabel = photoThumbnailType.getClassificationType().getDisplayLabel();
            }
            PhotoSharingViewType photoSharingViewType = sharingType;
            arrayList.add(PhotoThumbnailViewModel.INSTANCE.create(photoThumbnailType, z, photoSharingViewType, workFileAttachment, z2 ? countMatchingAttachments(attachments, photoThumbnailType.getClassificationType(), displayLabel) : 0, z2));
            sharingType = photoSharingViewType;
        }
        return arrayList;
    }

    private static final int countMatchingAttachments(List<? extends WorkFileAttachment> list, AttachmentClassificationType attachmentClassificationType, String str) {
        String strBaseLabel = baseLabel(str);
        List<? extends WorkFileAttachment> list2 = list;
        if ((list2 instanceof Collection) && list2.isEmpty()) {
            return 0;
        }
        int i = 0;
        for (WorkFileAttachment workFileAttachment : list2) {
            boolean z = workFileAttachment.classification == attachmentClassificationType;
            boolean z2 = strBaseLabel.length() > 0 && Intrinsics.areEqual(baseLabel(workFileAttachment.label), strBaseLabel);
            if (z || z2) {
                i++;
                if (i < 0) {
                    CollectionsKt.throwCountOverflow();
                }
            }
        }
        return i;
    }

    private static final String baseLabel(String str) {
        String strSubstringBefore$default;
        String string;
        String lowerCase = null;
        if (str != null && (strSubstringBefore$default = StringsKt.substringBefore$default(str, "(", (String) null, 2, (Object) null)) != null && (string = StringsKt.trim((CharSequence) strSubstringBefore$default).toString()) != null) {
            lowerCase = string.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        }
        return lowerCase == null ? "" : lowerCase;
    }

    public static final List<PhotoThumbnailViewModel> createAdditionalThumbnailViewModels(List<? extends WorkFileAttachment> attachments, final PhotoSharingViewType sharingType, final boolean z) {
        Intrinsics.checkNotNullParameter(attachments, "attachments");
        Intrinsics.checkNotNullParameter(sharingType, "sharingType");
        return CollectionsKt.sortedWith(CollectionExtensionsKt.compactMap(attachments, new Function1() { // from class: com.cccis.cccone.views.workFile.areas.photos.viewModels.PhotosCardViewModelKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PhotosCardViewModelKt.createAdditionalThumbnailViewModels$lambda$0(z, sharingType, (WorkFileAttachment) obj);
            }
        }), new Comparator() { // from class: com.cccis.cccone.views.workFile.areas.photos.viewModels.PhotosCardViewModelKt$createAdditionalThumbnailViewModels$$inlined$sortedBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return ComparisonsKt.compareValues(((PhotoThumbnailViewModel) t).getCreateDateTime(), ((PhotoThumbnailViewModel) t2).getCreateDateTime());
            }
        });
    }

    static final PhotoThumbnailViewModel createAdditionalThumbnailViewModels$lambda$0(boolean z, PhotoSharingViewType photoSharingViewType, WorkFileAttachment attachment) {
        Intrinsics.checkNotNullParameter(attachment, "attachment");
        if (((!AttachmentClassificationTypeKt.isNullOrUndefinedType(attachment.classification) || attachment.isChecklistPhoto()) ? null : attachment) != null) {
            return PhotoThumbnailViewModel.Companion.create$default(PhotoThumbnailViewModel.INSTANCE, new PhotoThumbnailType.Additional(null, 1, null), z, photoSharingViewType, attachment, 0, false, 48, null);
        }
        return null;
    }

    public static final List<PhotoThumbnailViewModel> createChecklistThumbnailViewModels(List<? extends WorkFileAttachment> attachments, final PhotoSharingViewType sharingType, final boolean z) {
        Intrinsics.checkNotNullParameter(attachments, "attachments");
        Intrinsics.checkNotNullParameter(sharingType, "sharingType");
        return CollectionsKt.sortedWith(CollectionExtensionsKt.compactMap(attachments, new Function1() { // from class: com.cccis.cccone.views.workFile.areas.photos.viewModels.PhotosCardViewModelKt$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PhotosCardViewModelKt.createChecklistThumbnailViewModels$lambda$0(z, sharingType, (WorkFileAttachment) obj);
            }
        }), new Comparator() { // from class: com.cccis.cccone.views.workFile.areas.photos.viewModels.PhotosCardViewModelKt$createChecklistThumbnailViewModels$$inlined$sortedBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return ComparisonsKt.compareValues(((PhotoThumbnailViewModel) t).getCreateDateTime(), ((PhotoThumbnailViewModel) t2).getCreateDateTime());
            }
        });
    }

    static final PhotoThumbnailViewModel createChecklistThumbnailViewModels$lambda$0(boolean z, PhotoSharingViewType photoSharingViewType, WorkFileAttachment attachment) {
        Intrinsics.checkNotNullParameter(attachment, "attachment");
        if (((AttachmentClassificationTypeKt.isNullOrUndefinedType(attachment.classification) && attachment.isChecklistPhoto()) ? attachment : null) != null) {
            return PhotoThumbnailViewModel.Companion.create$default(PhotoThumbnailViewModel.INSTANCE, new PhotoThumbnailType.Additional(null, 1, null), z, photoSharingViewType, attachment, 0, false, 48, null);
        }
        return null;
    }
}
