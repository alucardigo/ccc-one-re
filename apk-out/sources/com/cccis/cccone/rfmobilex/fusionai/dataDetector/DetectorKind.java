package com.cccis.cccone.rfmobilex.fusionai.dataDetector;

import com.cccis.cccone.onecore.domainObjects.attachment.AttachmentClassificationType;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: DetectorKind.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\b8F¢\u0006\u0006\u001a\u0004\b\t\u0010\nj\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u000b"}, d2 = {"Lcom/cccis/cccone/rfmobilex/fusionai/dataDetector/DetectorKind;", "", "<init>", "(Ljava/lang/String;I)V", "ODOMETER", "LICENSE_PLATE", "FUEL", "attachmentClassification", "Lcom/cccis/cccone/onecore/domainObjects/attachment/AttachmentClassificationType;", "getAttachmentClassification", "()Lcom/cccis/cccone/onecore/domainObjects/attachment/AttachmentClassificationType;", "fusionai"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum DetectorKind {
    ODOMETER,
    LICENSE_PLATE,
    FUEL;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* JADX INFO: compiled from: DetectorKind.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[DetectorKind.values().length];
            try {
                iArr[DetectorKind.ODOMETER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[DetectorKind.LICENSE_PLATE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[DetectorKind.FUEL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static EnumEntries<DetectorKind> getEntries() {
        return $ENTRIES;
    }

    public final AttachmentClassificationType getAttachmentClassification() {
        int i = WhenMappings.$EnumSwitchMapping$0[ordinal()];
        if (i == 1) {
            return AttachmentClassificationType.Odometer;
        }
        if (i == 2) {
            return AttachmentClassificationType.LicensePlate;
        }
        if (i != 3) {
            throw new NoWhenBranchMatchedException();
        }
        return AttachmentClassificationType.Fuel;
    }
}
