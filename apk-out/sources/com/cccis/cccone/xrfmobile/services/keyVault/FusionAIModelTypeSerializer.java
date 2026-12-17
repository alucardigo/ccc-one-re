package com.cccis.cccone.xrfmobile.services.keyVault;

import com.cccis.cccone.xrfmobile.core.serialization.IntEnumSerializer;
import kotlin.Metadata;

/* JADX INFO: compiled from: ModelAccessTokenService.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/cccis/cccone/xrfmobile/services/keyVault/FusionAIModelTypeSerializer;", "Lcom/cccis/cccone/xrfmobile/core/serialization/IntEnumSerializer;", "Lcom/cccis/cccone/xrfmobile/services/keyVault/FusionAIModelType;", "<init>", "()V", "services"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class FusionAIModelTypeSerializer extends IntEnumSerializer<FusionAIModelType> {
    public static final FusionAIModelTypeSerializer INSTANCE = new FusionAIModelTypeSerializer();

    private FusionAIModelTypeSerializer() {
        super("FusionAIModelType", FusionAIModelType.values());
    }
}
