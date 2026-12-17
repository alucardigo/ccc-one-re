package com.cccis.cccone.xrfmobile.services.workfile.dto;

import com.cccis.cccone.server.infrastructure.domainObjects.workfile.WorkfileDetail;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;

/* JADX INFO: compiled from: GetWorkfileDetailResponse.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0081\b\u0018\u0000 \u001e2\u00020\u0001:\u0002\u001d\u001eB\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005B%\b\u0010\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u0004\u0010\nJ\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0007HÖ\u0081\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004J%\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00002\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001bH\u0001¢\u0006\u0002\b\u001cR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u001f"}, d2 = {"Lcom/cccis/cccone/xrfmobile/services/workfile/dto/GetWorkfileDetailResponse;", "", "workfileDetail", "Lcom/cccis/cccone/server/infrastructure/domainObjects/workfile/WorkfileDetail;", "<init>", "(Lcom/cccis/cccone/server/infrastructure/domainObjects/workfile/WorkfileDetail;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILcom/cccis/cccone/server/infrastructure/domainObjects/workfile/WorkfileDetail;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getWorkfileDetail", "()Lcom/cccis/cccone/server/infrastructure/domainObjects/workfile/WorkfileDetail;", "component1", "copy", "equals", "", "other", "hashCode", "toString", "", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$services", "$serializer", "Companion", "services"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Serializable
public final /* data */ class GetWorkfileDetailResponse {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final WorkfileDetail workfileDetail;

    public static /* synthetic */ GetWorkfileDetailResponse copy$default(GetWorkfileDetailResponse getWorkfileDetailResponse, WorkfileDetail workfileDetail, int i, Object obj) {
        if ((i & 1) != 0) {
            workfileDetail = getWorkfileDetailResponse.workfileDetail;
        }
        return getWorkfileDetailResponse.copy(workfileDetail);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final WorkfileDetail getWorkfileDetail() {
        return this.workfileDetail;
    }

    public final GetWorkfileDetailResponse copy(WorkfileDetail workfileDetail) {
        return new GetWorkfileDetailResponse(workfileDetail);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof GetWorkfileDetailResponse) && Intrinsics.areEqual(this.workfileDetail, ((GetWorkfileDetailResponse) other).workfileDetail);
    }

    public int hashCode() {
        WorkfileDetail workfileDetail = this.workfileDetail;
        if (workfileDetail == null) {
            return 0;
        }
        return workfileDetail.hashCode();
    }

    public String toString() {
        return "GetWorkfileDetailResponse(workfileDetail=" + this.workfileDetail + ")";
    }

    /* JADX INFO: compiled from: GetWorkfileDetailResponse.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/cccis/cccone/xrfmobile/services/workfile/dto/GetWorkfileDetailResponse$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/cccis/cccone/xrfmobile/services/workfile/dto/GetWorkfileDetailResponse;", "services"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final KSerializer<GetWorkfileDetailResponse> serializer() {
            return GetWorkfileDetailResponse$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ GetWorkfileDetailResponse(int i, WorkfileDetail workfileDetail, SerializationConstructorMarker serializationConstructorMarker) {
        if (1 != (i & 1)) {
            PluginExceptionsKt.throwMissingFieldException(i, 1, GetWorkfileDetailResponse$$serializer.INSTANCE.getDescriptor());
        }
        this.workfileDetail = workfileDetail;
    }

    public GetWorkfileDetailResponse(WorkfileDetail workfileDetail) {
        this.workfileDetail = workfileDetail;
    }

    public final WorkfileDetail getWorkfileDetail() {
        return this.workfileDetail;
    }
}
