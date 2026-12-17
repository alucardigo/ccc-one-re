package com.cccis.cccone.rfmobilex.fastPhoto.viewModel;

import com.cccis.cccone.onecore.domainObjects.attachment.AttachmentClassificationType;
import com.cccis.cccone.onecore.domainObjects.attachment.AttachmentHeader;
import com.cccis.cccone.rfmobilex.fusionai.viewModels.camera.FusionAICameraMode;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.time.Instant;

/* JADX INFO: compiled from: FastPhotoAIModelFactory.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n¨\u0006\u000b"}, d2 = {"Lcom/cccis/cccone/rfmobilex/fastPhoto/viewModel/FastPhotoAIModelFactory;", "", "<init>", "()V", "createInstance", "Lcom/cccis/cccone/rfmobilex/fastPhoto/viewModel/FastPhotoAIModel;", "attachments", "", "Lcom/cccis/cccone/onecore/domainObjects/attachment/AttachmentHeader;", "selectedAttachmentType", "Lcom/cccis/cccone/onecore/domainObjects/attachment/AttachmentClassificationType;", "photos"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class FastPhotoAIModelFactory {
    public static /* synthetic */ FastPhotoAIModel createInstance$default(FastPhotoAIModelFactory fastPhotoAIModelFactory, List list, AttachmentClassificationType attachmentClassificationType, int i, Object obj) {
        if ((i & 2) != 0) {
            attachmentClassificationType = null;
        }
        return fastPhotoAIModelFactory.createInstance(list, attachmentClassificationType);
    }

    public final FastPhotoAIModel createInstance(List<AttachmentHeader> attachments, AttachmentClassificationType selectedAttachmentType) {
        Intrinsics.checkNotNullParameter(attachments, "attachments");
        return new FastPhotoAIModel((String) null, (String) null, (FusionAICameraMode) null, true, (List) attachments, selectedAttachmentType, false, false, false, (String) null, (Instant) null, (List) null, (List) null, (List) null, 16327, (DefaultConstructorMarker) null);
    }
}
