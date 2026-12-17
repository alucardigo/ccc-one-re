package com.cccis.cccone.rfmobilex.timemanagement.timecards.domainObjects;

import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;

/* JADX INFO: compiled from: RepairEligibilityResponse.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 &2\u00020\u0001:\u0002%&B1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\t\u0010\nBC\b\u0010\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\t\u0010\u000fJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J7\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0001J\u0014\u0010\u0018\u001a\u00020\u00032\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001a\u001a\u00020\fHÖ\u0081\u0004J\n\u0010\u001b\u001a\u00020\u001cHÖ\u0081\u0004J%\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u00002\u0006\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020#H\u0001¢\u0006\u0002\b$R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\u0010R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0010R\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006'"}, d2 = {"Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/RepairEligibilityResponse;", "", "isRepairOrderEligible", "", "isAbleToDoMultipleRepairOrders", "isAbleToDoUnassignedWork", "teams", "", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/EligibleTeam;", "<init>", "(ZZZLjava/util/List;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(IZZZLjava/util/List;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "()Z", "getTeams", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "toString", "", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$timemanagement", "$serializer", "Companion", "timemanagement"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Serializable
public final /* data */ class RepairEligibilityResponse {
    private final boolean isAbleToDoMultipleRepairOrders;
    private final boolean isAbleToDoUnassignedWork;
    private final boolean isRepairOrderEligible;
    private final List<EligibleTeam> teams;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Lazy<KSerializer<Object>>[] $childSerializers = {null, null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.rfmobilex.timemanagement.timecards.domainObjects.RepairEligibilityResponse$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return RepairEligibilityResponse._childSerializers$_anonymous_();
        }
    })};

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return new ArrayListSerializer(EligibleTeam$$serializer.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ RepairEligibilityResponse copy$default(RepairEligibilityResponse repairEligibilityResponse, boolean z, boolean z2, boolean z3, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            z = repairEligibilityResponse.isRepairOrderEligible;
        }
        if ((i & 2) != 0) {
            z2 = repairEligibilityResponse.isAbleToDoMultipleRepairOrders;
        }
        if ((i & 4) != 0) {
            z3 = repairEligibilityResponse.isAbleToDoUnassignedWork;
        }
        if ((i & 8) != 0) {
            list = repairEligibilityResponse.teams;
        }
        return repairEligibilityResponse.copy(z, z2, z3, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getIsRepairOrderEligible() {
        return this.isRepairOrderEligible;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getIsAbleToDoMultipleRepairOrders() {
        return this.isAbleToDoMultipleRepairOrders;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getIsAbleToDoUnassignedWork() {
        return this.isAbleToDoUnassignedWork;
    }

    public final List<EligibleTeam> component4() {
        return this.teams;
    }

    public final RepairEligibilityResponse copy(boolean isRepairOrderEligible, boolean isAbleToDoMultipleRepairOrders, boolean isAbleToDoUnassignedWork, List<EligibleTeam> teams) {
        Intrinsics.checkNotNullParameter(teams, "teams");
        return new RepairEligibilityResponse(isRepairOrderEligible, isAbleToDoMultipleRepairOrders, isAbleToDoUnassignedWork, teams);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RepairEligibilityResponse)) {
            return false;
        }
        RepairEligibilityResponse repairEligibilityResponse = (RepairEligibilityResponse) other;
        return this.isRepairOrderEligible == repairEligibilityResponse.isRepairOrderEligible && this.isAbleToDoMultipleRepairOrders == repairEligibilityResponse.isAbleToDoMultipleRepairOrders && this.isAbleToDoUnassignedWork == repairEligibilityResponse.isAbleToDoUnassignedWork && Intrinsics.areEqual(this.teams, repairEligibilityResponse.teams);
    }

    public int hashCode() {
        return (((((Boolean.hashCode(this.isRepairOrderEligible) * 31) + Boolean.hashCode(this.isAbleToDoMultipleRepairOrders)) * 31) + Boolean.hashCode(this.isAbleToDoUnassignedWork)) * 31) + this.teams.hashCode();
    }

    public String toString() {
        return "RepairEligibilityResponse(isRepairOrderEligible=" + this.isRepairOrderEligible + ", isAbleToDoMultipleRepairOrders=" + this.isAbleToDoMultipleRepairOrders + ", isAbleToDoUnassignedWork=" + this.isAbleToDoUnassignedWork + ", teams=" + this.teams + ")";
    }

    /* JADX INFO: compiled from: RepairEligibilityResponse.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/RepairEligibilityResponse$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/RepairEligibilityResponse;", "timemanagement"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final KSerializer<RepairEligibilityResponse> serializer() {
            return RepairEligibilityResponse$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ RepairEligibilityResponse(int i, boolean z, boolean z2, boolean z3, List list, SerializationConstructorMarker serializationConstructorMarker) {
        if (9 != (i & 9)) {
            PluginExceptionsKt.throwMissingFieldException(i, 9, RepairEligibilityResponse$$serializer.INSTANCE.getDescriptor());
        }
        this.isRepairOrderEligible = z;
        if ((i & 2) == 0) {
            this.isAbleToDoMultipleRepairOrders = false;
        } else {
            this.isAbleToDoMultipleRepairOrders = z2;
        }
        if ((i & 4) == 0) {
            this.isAbleToDoUnassignedWork = false;
        } else {
            this.isAbleToDoUnassignedWork = z3;
        }
        this.teams = list;
    }

    public RepairEligibilityResponse(boolean z, boolean z2, boolean z3, List<EligibleTeam> teams) {
        Intrinsics.checkNotNullParameter(teams, "teams");
        this.isRepairOrderEligible = z;
        this.isAbleToDoMultipleRepairOrders = z2;
        this.isAbleToDoUnassignedWork = z3;
        this.teams = teams;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$timemanagement(RepairEligibilityResponse self, CompositeEncoder output, SerialDescriptor serialDesc) {
        Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
        output.encodeBooleanElement(serialDesc, 0, self.isRepairOrderEligible);
        if (output.shouldEncodeElementDefault(serialDesc, 1) || self.isAbleToDoMultipleRepairOrders) {
            output.encodeBooleanElement(serialDesc, 1, self.isAbleToDoMultipleRepairOrders);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 2) || self.isAbleToDoUnassignedWork) {
            output.encodeBooleanElement(serialDesc, 2, self.isAbleToDoUnassignedWork);
        }
        output.encodeSerializableElement(serialDesc, 3, lazyArr[3].getValue(), self.teams);
    }

    public /* synthetic */ RepairEligibilityResponse(boolean z, boolean z2, boolean z3, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(z, (i & 2) != 0 ? false : z2, (i & 4) != 0 ? false : z3, list);
    }

    public final boolean isRepairOrderEligible() {
        return this.isRepairOrderEligible;
    }

    public final boolean isAbleToDoMultipleRepairOrders() {
        return this.isAbleToDoMultipleRepairOrders;
    }

    public final boolean isAbleToDoUnassignedWork() {
        return this.isAbleToDoUnassignedWork;
    }

    public final List<EligibleTeam> getTeams() {
        return this.teams;
    }
}
