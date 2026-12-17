package com.cccis.cccone.views.vinScan;

import com.cccis.cccone.p002domainobjects.ClientDeploymentFeatureCodes;
import com.cccis.cccone.p002domainobjects.Vehicle;
import com.cccis.cccone.p002domainobjects.WorkFile;
import com.cccis.cccone.services.clientFeature.IClientFeatureService;
import com.cccis.cccone.views.workFile.areas.estimate.Workfile_EstimateKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: VinScanUtil.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0007\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/cccis/cccone/views/vinScan/VinScanUtil;", "", "<init>", "()V", "Companion", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class VinScanUtil {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: compiled from: VinScanUtil.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\n¨\u0006\u000b"}, d2 = {"Lcom/cccis/cccone/views/vinScan/VinScanUtil$Companion;", "", "<init>", "()V", "isVinScanAllowed", "", "workFile", "Lcom/cccis/cccone/domainobjects/WorkFile;", "isTechnician", "clientFeatureService", "Lcom/cccis/cccone/services/clientFeature/IClientFeatureService;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final boolean isVinScanAllowed(WorkFile workFile, boolean isTechnician, IClientFeatureService clientFeatureService) {
            Intrinsics.checkNotNullParameter(workFile, "workFile");
            Intrinsics.checkNotNullParameter(clientFeatureService, "clientFeatureService");
            if (clientFeatureService.isClientFeatureEnabled(ClientDeploymentFeatureCodes.DisableAddVinToWorkfile) || isTechnician || !workFile.isNative || Workfile_EstimateKt.estimateExists(workFile)) {
                return false;
            }
            Vehicle vehicle = workFile.vehicleInfo;
            String str = vehicle != null ? vehicle.motorChapterID : null;
            if (str != null && str.length() != 0) {
                return false;
            }
            Vehicle vehicle2 = workFile.vehicleInfo;
            String str2 = vehicle2 != null ? vehicle2.cccRefID : null;
            return str2 == null || str2.length() == 0;
        }
    }
}
