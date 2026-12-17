package com.cccis.cccone.xrfmobile.services.keyVault;

import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;

/* JADX INFO: compiled from: ModelAccessTokenService.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 \"2\u00020\u0001:\u0002!\"B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007B-\b\u0010\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0006\u0010\u000bJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0016\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u0017\u001a\u00020\u0018HÖ\u0081\u0004J%\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u00002\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001fH\u0001¢\u0006\u0002\b R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006#"}, d2 = {"Lcom/cccis/cccone/xrfmobile/services/keyVault/GetModelAccessTokenRequest;", "", "repairFacilityId", "", "aiModelType", "Lcom/cccis/cccone/xrfmobile/services/keyVault/FusionAIModelType;", "<init>", "(ILcom/cccis/cccone/xrfmobile/services/keyVault/FusionAIModelType;)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(IILcom/cccis/cccone/xrfmobile/services/keyVault/FusionAIModelType;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getRepairFacilityId", "()I", "getAiModelType", "()Lcom/cccis/cccone/xrfmobile/services/keyVault/FusionAIModelType;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$services", "$serializer", "Companion", "services"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Serializable
public final /* data */ class GetModelAccessTokenRequest {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final FusionAIModelType aiModelType;
    private final int repairFacilityId;

    public static /* synthetic */ GetModelAccessTokenRequest copy$default(GetModelAccessTokenRequest getModelAccessTokenRequest, int i, FusionAIModelType fusionAIModelType, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = getModelAccessTokenRequest.repairFacilityId;
        }
        if ((i2 & 2) != 0) {
            fusionAIModelType = getModelAccessTokenRequest.aiModelType;
        }
        return getModelAccessTokenRequest.copy(i, fusionAIModelType);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getRepairFacilityId() {
        return this.repairFacilityId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final FusionAIModelType getAiModelType() {
        return this.aiModelType;
    }

    public final GetModelAccessTokenRequest copy(int repairFacilityId, FusionAIModelType aiModelType) {
        Intrinsics.checkNotNullParameter(aiModelType, "aiModelType");
        return new GetModelAccessTokenRequest(repairFacilityId, aiModelType);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GetModelAccessTokenRequest)) {
            return false;
        }
        GetModelAccessTokenRequest getModelAccessTokenRequest = (GetModelAccessTokenRequest) other;
        return this.repairFacilityId == getModelAccessTokenRequest.repairFacilityId && this.aiModelType == getModelAccessTokenRequest.aiModelType;
    }

    public int hashCode() {
        return (Integer.hashCode(this.repairFacilityId) * 31) + this.aiModelType.hashCode();
    }

    public String toString() {
        return "GetModelAccessTokenRequest(repairFacilityId=" + this.repairFacilityId + ", aiModelType=" + this.aiModelType + ")";
    }

    /* JADX INFO: compiled from: ModelAccessTokenService.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/cccis/cccone/xrfmobile/services/keyVault/GetModelAccessTokenRequest$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/cccis/cccone/xrfmobile/services/keyVault/GetModelAccessTokenRequest;", "services"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final KSerializer<GetModelAccessTokenRequest> serializer() {
            return GetModelAccessTokenRequest$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ GetModelAccessTokenRequest(int i, int i2, FusionAIModelType fusionAIModelType, SerializationConstructorMarker serializationConstructorMarker) {
        if (3 != (i & 3)) {
            PluginExceptionsKt.throwMissingFieldException(i, 3, GetModelAccessTokenRequest$$serializer.INSTANCE.getDescriptor());
        }
        this.repairFacilityId = i2;
        this.aiModelType = fusionAIModelType;
    }

    public GetModelAccessTokenRequest(int i, FusionAIModelType aiModelType) {
        Intrinsics.checkNotNullParameter(aiModelType, "aiModelType");
        this.repairFacilityId = i;
        this.aiModelType = aiModelType;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$services(GetModelAccessTokenRequest self, CompositeEncoder output, SerialDescriptor serialDesc) {
        output.encodeIntElement(serialDesc, 0, self.repairFacilityId);
        output.encodeSerializableElement(serialDesc, 1, FusionAIModelTypeSerializer.INSTANCE, self.aiModelType);
    }

    public final int getRepairFacilityId() {
        return this.repairFacilityId;
    }

    public final FusionAIModelType getAiModelType() {
        return this.aiModelType;
    }
}
