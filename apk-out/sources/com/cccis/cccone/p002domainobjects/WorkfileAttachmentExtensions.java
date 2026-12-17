package com.cccis.cccone.p002domainobjects;

import android.text.TextUtils;
import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WorkfileAttachmentExtensions.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/cccis/cccone/domainobjects/WorkfileAttachmentExtensions;", "", "<init>", "()V", "Companion", "libCCCDomainObjects"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class WorkfileAttachmentExtensions {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @JvmStatic
    public static final WorkFileAttachment create(Date date, String str, long j, String str2, String str3, String str4, AttachmentClassificationType attachmentClassificationType, boolean z, boolean z2, String str5, boolean z3) {
        return INSTANCE.create(date, str, j, str2, str3, str4, attachmentClassificationType, z, z2, str5, z3);
    }

    @JvmStatic
    public static final AttachmentClassificationType requiredClassification(WorkFileAttachment workFileAttachment) {
        return INSTANCE.requiredClassification(workFileAttachment);
    }

    @JvmStatic
    public static final String requiredLabel(WorkFileAttachment workFileAttachment) {
        return INSTANCE.requiredLabel(workFileAttachment);
    }

    /* JADX INFO: compiled from: WorkfileAttachmentExtensions.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\u00020\u0005*\u00020\u0006H\u0007J\f\u0010\u0007\u001a\u00020\b*\u00020\u0006H\u0007J|\u0010\t\u001a\u00020\u00062\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\f\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00052\b\u0010\u0012\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\u0013\u001a\u00020\u00142\b\b\u0002\u0010\u0015\u001a\u00020\u00142\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0017\u001a\u00020\u0014H\u0007¨\u0006\u0018"}, d2 = {"Lcom/cccis/cccone/domainobjects/WorkfileAttachmentExtensions$Companion;", "", "<init>", "()V", "requiredLabel", "", "Lcom/cccis/cccone/domainobjects/WorkFileAttachment;", "requiredClassification", "Lcom/cccis/cccone/domainobjects/AttachmentClassificationType;", "create", "createDateTime", "Ljava/util/Date;", "guid", "workfileId", "", "label", "notes", "repairPhaseName", "classificationType", "isVisibleInsurance", "", "isVisibleCustomer", "internalAttachmentTypeCode", "isPrimary", "libCCCDomainObjects"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @JvmStatic
        public final String requiredLabel(WorkFileAttachment workFileAttachment) {
            Intrinsics.checkNotNullParameter(workFileAttachment, "<this>");
            if (TextUtils.isEmpty(workFileAttachment.label)) {
                return "";
            }
            String str = workFileAttachment.label;
            Intrinsics.checkNotNull(str);
            return str;
        }

        @JvmStatic
        public final AttachmentClassificationType requiredClassification(WorkFileAttachment workFileAttachment) {
            Intrinsics.checkNotNullParameter(workFileAttachment, "<this>");
            if (workFileAttachment.classification == null) {
                return AttachmentClassificationType.Undefined;
            }
            AttachmentClassificationType attachmentClassificationType = workFileAttachment.classification;
            Intrinsics.checkNotNull(attachmentClassificationType);
            return attachmentClassificationType;
        }

        @JvmStatic
        public final WorkFileAttachment create(Date createDateTime, String guid, long workfileId, String label, String notes, String repairPhaseName, AttachmentClassificationType classificationType, boolean isVisibleInsurance, boolean isVisibleCustomer, String internalAttachmentTypeCode, boolean isPrimary) {
            Intrinsics.checkNotNullParameter(guid, "guid");
            if (createDateTime == null) {
                createDateTime = new Date();
            }
            return new WorkFileAttachment(createDateTime, guid, workfileId, label, notes, repairPhaseName, classificationType, isVisibleCustomer, isVisibleInsurance, internalAttachmentTypeCode, Boolean.valueOf(isPrimary));
        }
    }
}
