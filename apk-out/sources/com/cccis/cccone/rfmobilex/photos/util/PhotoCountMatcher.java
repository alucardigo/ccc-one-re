package com.cccis.cccone.rfmobilex.photos.util;

import com.cccis.cccone.onecore.domainObjects.attachment.AttachmentClassificationType;
import com.cccis.cccone.onecore.domainObjects.attachment.AttachmentHeader;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: PhotoCountMatcher.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005J,\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u00052\b\u0010\f\u001a\u0004\u0018\u00010\n2\b\u0010\r\u001a\u0004\u0018\u00010\u0005J&\u0010\u000e\u001a\u00020\u000f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\u0006\u0010\t\u001a\u00020\n2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005J\u0014\u0010\u0013\u001a\u00020\u000f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011¨\u0006\u0014"}, d2 = {"Lcom/cccis/cccone/rfmobilex/photos/util/PhotoCountMatcher;", "", "<init>", "()V", "baseLabel", "", "label", "isAttachmentMatch", "", "classificationType", "Lcom/cccis/cccone/onecore/domainObjects/attachment/AttachmentClassificationType;", "targetLabel", "attachmentClassificationType", "attachmentLabel", "countMatchingAttachments", "", "attachments", "", "Lcom/cccis/cccone/onecore/domainObjects/attachment/AttachmentHeader;", "countUndefinedAttachments", "common"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class PhotoCountMatcher {
    public final String baseLabel(String label) {
        String strSubstringBefore$default;
        String string;
        String lowerCase = null;
        if (label != null && (strSubstringBefore$default = StringsKt.substringBefore$default(label, "(", (String) null, 2, (Object) null)) != null && (string = StringsKt.trim((CharSequence) strSubstringBefore$default).toString()) != null) {
            lowerCase = string.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        }
        return lowerCase == null ? "" : lowerCase;
    }

    public final boolean isAttachmentMatch(AttachmentClassificationType classificationType, String targetLabel, AttachmentClassificationType attachmentClassificationType, String attachmentLabel) {
        Intrinsics.checkNotNullParameter(classificationType, "classificationType");
        String strBaseLabel = baseLabel(targetLabel);
        return (attachmentClassificationType == classificationType && (classificationType != AttachmentClassificationType.Undefined || strBaseLabel.length() == 0)) || (strBaseLabel.length() > 0 && Intrinsics.areEqual(baseLabel(attachmentLabel), strBaseLabel));
    }

    public final int countMatchingAttachments(List<AttachmentHeader> attachments, AttachmentClassificationType classificationType, String label) {
        Intrinsics.checkNotNullParameter(attachments, "attachments");
        Intrinsics.checkNotNullParameter(classificationType, "classificationType");
        List<AttachmentHeader> list = attachments;
        int i = 0;
        if ((list instanceof Collection) && list.isEmpty()) {
            return 0;
        }
        for (AttachmentHeader attachmentHeader : list) {
            if (isAttachmentMatch(classificationType, label, attachmentHeader.getClassification(), attachmentHeader.getLabel()) && (i = i + 1) < 0) {
                CollectionsKt.throwCountOverflow();
            }
        }
        return i;
    }

    public final int countUndefinedAttachments(List<AttachmentHeader> attachments) {
        Intrinsics.checkNotNullParameter(attachments, "attachments");
        EnumEntries<AttachmentClassificationType> entries = AttachmentClassificationType.getEntries();
        ArrayList arrayList = new ArrayList();
        for (AttachmentClassificationType attachmentClassificationType : entries) {
            if (attachmentClassificationType != AttachmentClassificationType.Undefined) {
                arrayList.add(attachmentClassificationType);
            }
        }
        HashSet hashSet = new HashSet();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            hashSet.add(baseLabel(((AttachmentClassificationType) it.next()).getDisplayLabel()));
        }
        HashSet hashSet2 = hashSet;
        List<AttachmentHeader> list = attachments;
        int i = 0;
        if ((list instanceof Collection) && list.isEmpty()) {
            return 0;
        }
        for (AttachmentHeader attachmentHeader : list) {
            if (attachmentHeader.getClassification() == null || attachmentHeader.getClassification() == AttachmentClassificationType.Undefined) {
                String strBaseLabel = baseLabel(attachmentHeader.getLabel());
                if (strBaseLabel.length() == 0 || !hashSet2.contains(strBaseLabel)) {
                    i++;
                    if (i < 0) {
                        CollectionsKt.throwCountOverflow();
                    }
                }
            }
        }
        return i;
    }
}
