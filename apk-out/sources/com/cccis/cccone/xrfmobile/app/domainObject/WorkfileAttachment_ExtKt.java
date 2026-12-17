package com.cccis.cccone.xrfmobile.app.domainObject;

import com.cccis.cccone.onecore.domainObjects.attachment.AttachmentClassificationType;
import com.cccis.cccone.onecore.domainObjects.attachment.AttachmentHeader;
import com.cccis.cccone.p002domainobjects.AttachmentHeaderTagType;
import com.cccis.cccone.p002domainobjects.WorkFileAttachment;
import com.cccis.cccone.xrfmobile.services.WorkfileSearchServiceWrapperKt;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.datetime.LocalDateTime;
import kotlinx.datetime.OverloadMarker;
import kotlinx.datetime.TimeZone;
import kotlinx.datetime.TimeZoneKt__TimeZoneJvmKt;

/* JADX INFO: compiled from: WorkfileAttachment+Ext.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002\u001a\n\u0010\u0003\u001a\u00020\u0002*\u00020\u0001¨\u0006\u0004"}, d2 = {"toSharedAttachmentHeader", "Lcom/cccis/cccone/onecore/domainObjects/attachment/AttachmentHeader;", "Lcom/cccis/cccone/domainobjects/WorkFileAttachment;", "toWorkFileAttachment", "androidApp"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class WorkfileAttachment_ExtKt {

    /* JADX INFO: compiled from: WorkfileAttachment+Ext.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[AttachmentHeaderTagType.values().length];
            try {
                iArr[AttachmentHeaderTagType.IncludedWithWorkfile.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AttachmentHeaderTagType.InternalOnly.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x004e  */
    /* JADX WARN: Code duplicated, block: B:24:0x0066  */
    public static final AttachmentHeader toSharedAttachmentHeader(WorkFileAttachment workFileAttachment) {
        AttachmentClassificationType attachmentClassificationTypeFromRawValue;
        com.cccis.cccone.onecore.domainObjects.attachment.AttachmentHeaderTagType attachmentHeaderTagType;
        com.cccis.cccone.onecore.domainObjects.attachment.AttachmentHeaderTagType attachmentHeaderTagType2;
        LocalDateTime localDateTime;
        Date date;
        List<String> listEmptyList;
        Intrinsics.checkNotNullParameter(workFileAttachment, "<this>");
        com.cccis.cccone.p002domainobjects.AttachmentClassificationType attachmentClassificationType = workFileAttachment.classification;
        if (attachmentClassificationType == null || (attachmentClassificationTypeFromRawValue = AttachmentClassificationType.INSTANCE.fromRawValue(attachmentClassificationType.getValue())) == null) {
            attachmentClassificationTypeFromRawValue = AttachmentClassificationType.Undefined;
        }
        AttachmentClassificationType attachmentClassificationType2 = attachmentClassificationTypeFromRawValue;
        AttachmentHeaderTagType attachmentHeaderTagType3 = workFileAttachment.tagType;
        int i = attachmentHeaderTagType3 == null ? -1 : WhenMappings.$EnumSwitchMapping$0[attachmentHeaderTagType3.ordinal()];
        if (i == 1) {
            attachmentHeaderTagType = com.cccis.cccone.onecore.domainObjects.attachment.AttachmentHeaderTagType.IncludeWithWorkFile;
        } else {
            if (i != 2) {
                attachmentHeaderTagType2 = null;
            } else {
                attachmentHeaderTagType = com.cccis.cccone.onecore.domainObjects.attachment.AttachmentHeaderTagType.InternalOnly;
            }
            localDateTime = null;
            boolean z = workFileAttachment.isSentExternally;
            String str = workFileAttachment.repairPhaseName;
            String str2 = workFileAttachment.label;
            boolean zIsVisibleCustomer = workFileAttachment.isVisibleCustomer();
            String str3 = workFileAttachment.internalAttachmentTypeCode;
            Long l = workFileAttachment.workFileID;
            String str4 = workFileAttachment.metadata;
            date = workFileAttachment.createDateTime;
            if (date != null) {
                localDateTime = WorkfileSearchServiceWrapperKt.toLocalDateTime(date);
            }
            LocalDateTime localDateTime2 = localDateTime;
            String guid = workFileAttachment.guid;
            Intrinsics.checkNotNullExpressionValue(guid, "guid");
            Boolean bool = workFileAttachment.isPrimary;
            String str5 = workFileAttachment.notes;
            String str6 = workFileAttachment.label;
            listEmptyList = workFileAttachment.parts;
            if (listEmptyList == null) {
                listEmptyList = CollectionsKt.emptyList();
            }
            return new AttachmentHeader(z, str, str2, zIsVisibleCustomer, attachmentClassificationType2, attachmentHeaderTagType2, str3, l, str4, null, null, localDateTime2, guid, bool, null, str5, str6, listEmptyList, true, false, false, null, workFileAttachment.isDirty());
        }
        attachmentHeaderTagType2 = attachmentHeaderTagType;
        localDateTime = null;
        boolean z2 = workFileAttachment.isSentExternally;
        String str7 = workFileAttachment.repairPhaseName;
        String str8 = workFileAttachment.label;
        boolean zIsVisibleCustomer2 = workFileAttachment.isVisibleCustomer();
        String str9 = workFileAttachment.internalAttachmentTypeCode;
        Long l2 = workFileAttachment.workFileID;
        String str10 = workFileAttachment.metadata;
        date = workFileAttachment.createDateTime;
        if (date != null) {
            localDateTime = WorkfileSearchServiceWrapperKt.toLocalDateTime(date);
        }
        LocalDateTime localDateTime3 = localDateTime;
        String guid2 = workFileAttachment.guid;
        Intrinsics.checkNotNullExpressionValue(guid2, "guid");
        Boolean bool2 = workFileAttachment.isPrimary;
        String str11 = workFileAttachment.notes;
        String str12 = workFileAttachment.label;
        listEmptyList = workFileAttachment.parts;
        if (listEmptyList == null) {
            listEmptyList = CollectionsKt.emptyList();
        }
        return new AttachmentHeader(z2, str7, str8, zIsVisibleCustomer2, attachmentClassificationType2, attachmentHeaderTagType2, str9, l2, str10, null, null, localDateTime3, guid2, bool2, null, str11, str12, listEmptyList, true, false, false, null, workFileAttachment.isDirty());
    }

    public static final WorkFileAttachment toWorkFileAttachment(AttachmentHeader attachmentHeader) {
        com.cccis.cccone.p002domainobjects.AttachmentClassificationType attachmentClassificationType;
        Date date;
        com.cccis.cccone.p002domainobjects.AttachmentClassificationType next;
        Intrinsics.checkNotNullParameter(attachmentHeader, "<this>");
        AttachmentClassificationType classification = attachmentHeader.getClassification();
        if (classification != null) {
            int iIntValue = classification.getRawValue().intValue();
            Iterator<com.cccis.cccone.p002domainobjects.AttachmentClassificationType> it = com.cccis.cccone.p002domainobjects.AttachmentClassificationType.getEntries().iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (next.getValue().intValue() != iIntValue);
            attachmentClassificationType = next;
        } else {
            attachmentClassificationType = null;
        }
        boolean z = attachmentHeader.getTagType() == com.cccis.cccone.onecore.domainObjects.attachment.AttachmentHeaderTagType.IncludeWithWorkFile;
        LocalDateTime createDateTime = attachmentHeader.getCreateDateTime();
        if (createDateTime != null) {
            date = new Date(TimeZoneKt__TimeZoneJvmKt.toInstant$default(createDateTime, TimeZone.INSTANCE.currentSystemDefault(), (OverloadMarker) null, 2, (Object) null).toEpochMilliseconds());
        } else {
            date = new Date();
        }
        Date date2 = date;
        String guid = attachmentHeader.getGuid();
        Long workFileID = attachmentHeader.getWorkFileID();
        WorkFileAttachment workFileAttachment = new WorkFileAttachment(date2, guid, workFileID != null ? workFileID.longValue() : 0L, attachmentHeader.getLabel(), attachmentHeader.getNotes(), attachmentHeader.getRepairPhaseName(), attachmentClassificationType, attachmentHeader.isVisibleCustomer(), z, attachmentHeader.getInternalAttachmentTypeCode(), attachmentHeader.isPrimary());
        workFileAttachment.setDirty(attachmentHeader.isDirty());
        return workFileAttachment;
    }
}
