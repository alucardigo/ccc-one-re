package com.cccis.cccone.app.camera.fusionai;

import com.cccis.cccone.p002domainobjects.ClientDeploymentFeatureCodes;
import com.cccis.cccone.services.clientFeature.IClientFeatureService;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FusionAIUtil.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007¨\u0006\b"}, d2 = {"Lcom/cccis/cccone/app/camera/fusionai/FusionAIUtil;", "", "<init>", "()V", "isFusionAIPhotoFeatureEnabled", "", "clientFeatureService", "Lcom/cccis/cccone/services/clientFeature/IClientFeatureService;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class FusionAIUtil {
    public static final int $stable = 0;
    public static final FusionAIUtil INSTANCE = new FusionAIUtil();

    private FusionAIUtil() {
    }

    @JvmStatic
    public static final boolean isFusionAIPhotoFeatureEnabled(IClientFeatureService clientFeatureService) {
        Intrinsics.checkNotNullParameter(clientFeatureService, "clientFeatureService");
        return clientFeatureService.isClientFeatureEnabled(ClientDeploymentFeatureCodes.EnableFusionAIPhoto);
    }
}
