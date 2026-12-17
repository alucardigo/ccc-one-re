package com.cccis.cccone.xrfmobile.app.domainObject;

import com.cccis.cccone.onecore.domainObjects.attachment.AttachmentClassificationType;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AttachmentClassificationType+Ext.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002¨\u0006\u0003"}, d2 = {"toSharedAttachmentClassificationType", "Lcom/cccis/cccone/onecore/domainObjects/attachment/AttachmentClassificationType;", "Lcom/cccis/cccone/domainobjects/AttachmentClassificationType;", "androidApp"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class AttachmentClassificationType_ExtKt {
    public static final AttachmentClassificationType toSharedAttachmentClassificationType(com.cccis.cccone.p002domainobjects.AttachmentClassificationType attachmentClassificationType) {
        Intrinsics.checkNotNullParameter(attachmentClassificationType, "<this>");
        AttachmentClassificationType attachmentClassificationTypeFromRawValue = AttachmentClassificationType.INSTANCE.fromRawValue(attachmentClassificationType.getValue());
        return attachmentClassificationTypeFromRawValue == null ? AttachmentClassificationType.Undefined : attachmentClassificationTypeFromRawValue;
    }
}
