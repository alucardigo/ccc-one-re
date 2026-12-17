package com.cccis.cccone.services.totalLoss;

import com.cccis.cccone.p002domainobjects.AttachmentClassificationType;
import com.cccis.cccone.p002domainobjects.WorkFile;
import com.cccis.cccone.p002domainobjects.WorkfileExtensions;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TotalLossUtil.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0007\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/cccis/cccone/services/totalLoss/TotalLossUtil;", "", "<init>", "()V", "Companion", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class TotalLossUtil {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final List<AttachmentClassificationType> requiredPhotoTypes = CollectionsKt.listOf((Object[]) new AttachmentClassificationType[]{AttachmentClassificationType.LeftFront, AttachmentClassificationType.RightFront, AttachmentClassificationType.LeftRear, AttachmentClassificationType.RightRear, AttachmentClassificationType.DamageLeft, AttachmentClassificationType.DamageRight, AttachmentClassificationType.DamageCenter});

    /* JADX INFO: compiled from: TotalLossUtil.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\n\u001a\u00020\u000bR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\f"}, d2 = {"Lcom/cccis/cccone/services/totalLoss/TotalLossUtil$Companion;", "", "<init>", "()V", "requiredPhotoTypes", "", "Lcom/cccis/cccone/domainobjects/AttachmentClassificationType;", "getRequiredPhotoTypes", "()Ljava/util/List;", "getMissingRequiredPhotoTypes", "workfile", "Lcom/cccis/cccone/domainobjects/WorkFile;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final List<AttachmentClassificationType> getRequiredPhotoTypes() {
            return TotalLossUtil.requiredPhotoTypes;
        }

        public final List<AttachmentClassificationType> getMissingRequiredPhotoTypes(WorkFile workfile) {
            Intrinsics.checkNotNullParameter(workfile, "workfile");
            return WorkfileExtensions.getMissingPhotoTypes(workfile, getRequiredPhotoTypes());
        }
    }
}
