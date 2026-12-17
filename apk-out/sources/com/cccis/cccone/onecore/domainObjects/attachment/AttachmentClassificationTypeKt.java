package com.cccis.cccone.onecore.domainObjects.attachment;

import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: AttachmentClassificationType.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\"\u0017\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0003\u0010\u0004\"\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0004\"\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0004¨\u0006\t"}, d2 = {"poiAttachmentTypes", "", "Lcom/cccis/cccone/onecore/domainObjects/attachment/AttachmentClassificationType;", "getPoiAttachmentTypes", "()Ljava/util/List;", "damageAttachmentTypes", "getDamageAttachmentTypes", "vehicleAttachmentTypes", "getVehicleAttachmentTypes", "domainObjects"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class AttachmentClassificationTypeKt {
    private static final List<AttachmentClassificationType> poiAttachmentTypes = CollectionsKt.listOf((Object[]) new AttachmentClassificationType[]{AttachmentClassificationType.Front, AttachmentClassificationType.LeftFront, AttachmentClassificationType.LeftFender, AttachmentClassificationType.LeftSide, AttachmentClassificationType.LeftQuarterPanel, AttachmentClassificationType.LeftRear, AttachmentClassificationType.RightRear, AttachmentClassificationType.RightQuarterPanel, AttachmentClassificationType.Rear, AttachmentClassificationType.RightSide, AttachmentClassificationType.RightFender, AttachmentClassificationType.RightFront});
    private static final List<AttachmentClassificationType> damageAttachmentTypes = CollectionsKt.listOf((Object[]) new AttachmentClassificationType[]{AttachmentClassificationType.DamageLeft, AttachmentClassificationType.DamageCenter, AttachmentClassificationType.DamageRight});
    private static final List<AttachmentClassificationType> vehicleAttachmentTypes = CollectionsKt.listOf((Object[]) new AttachmentClassificationType[]{AttachmentClassificationType.VinNumber, AttachmentClassificationType.DashPlate, AttachmentClassificationType.LicensePlate, AttachmentClassificationType.NamePlate, AttachmentClassificationType.Odometer, AttachmentClassificationType.OilChangeSticker, AttachmentClassificationType.HeadRests, AttachmentClassificationType.Exterior, AttachmentClassificationType.Interior, AttachmentClassificationType.Rollover, AttachmentClassificationType.Fuel});

    public static final List<AttachmentClassificationType> getPoiAttachmentTypes() {
        return poiAttachmentTypes;
    }

    public static final List<AttachmentClassificationType> getDamageAttachmentTypes() {
        return damageAttachmentTypes;
    }

    public static final List<AttachmentClassificationType> getVehicleAttachmentTypes() {
        return vehicleAttachmentTypes;
    }
}
