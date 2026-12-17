package com.cccis.cccone.domainObjects.rfcloud.workfile;

import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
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

/* JADX INFO: compiled from: WorkFileSopPhase.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 22\u00020\u0001:\u000212B?\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\u0004\b\r\u0010\u000eBW\b\u0010\u0012\u0006\u0010\u000f\u001a\u00020\u0003\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\r\u0010\u0012J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0006HÆ\u0003J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\tHÆ\u0003J\u000f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\f0\u000bHÆ\u0003JK\u0010#\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\t2\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bHÆ\u0001J\u0014\u0010$\u001a\u00020%2\b\u0010&\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010'\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010(\u001a\u00020\u0006HÖ\u0081\u0004J%\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020\u00002\u0006\u0010,\u001a\u00020-2\u0006\u0010.\u001a\u00020/H\u0001¢\u0006\u0002\b0R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0014R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001c¨\u00063"}, d2 = {"Lcom/cccis/cccone/domainObjects/rfcloud/workfile/WorkFileSopPhase;", "", "sopPhaseID", "", "sopID", "sopPhaseName", "", "sequence", "sopPhaseType", "Lcom/cccis/cccone/domainObjects/rfcloud/workfile/SopPhaseType;", FirebaseAnalytics.Param.ITEMS, "", "Lcom/cccis/cccone/domainObjects/rfcloud/workfile/WorkFileSopItem;", "<init>", "(IILjava/lang/String;ILcom/cccis/cccone/domainObjects/rfcloud/workfile/SopPhaseType;Ljava/util/List;)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(IIILjava/lang/String;ILcom/cccis/cccone/domainObjects/rfcloud/workfile/SopPhaseType;Ljava/util/List;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getSopPhaseID", "()I", "getSopID", "getSopPhaseName", "()Ljava/lang/String;", "getSequence", "getSopPhaseType", "()Lcom/cccis/cccone/domainObjects/rfcloud/workfile/SopPhaseType;", "getItems", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$domainObjects", "$serializer", "Companion", "domainObjects"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Serializable
public final /* data */ class WorkFileSopPhase {
    private final List<WorkFileSopItem> items;
    private final int sequence;
    private final int sopID;
    private final int sopPhaseID;
    private final String sopPhaseName;
    private final SopPhaseType sopPhaseType;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Lazy<KSerializer<Object>>[] $childSerializers = {null, null, null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.domainObjects.rfcloud.workfile.WorkFileSopPhase$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return WorkFileSopPhase._childSerializers$_anonymous_();
        }
    }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.domainObjects.rfcloud.workfile.WorkFileSopPhase$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return WorkFileSopPhase._childSerializers$_anonymous_$0();
        }
    })};

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return SopPhaseType.INSTANCE.serializer();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$0() {
        return new ArrayListSerializer(WorkFileSopItem$$serializer.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ WorkFileSopPhase copy$default(WorkFileSopPhase workFileSopPhase, int i, int i2, String str, int i3, SopPhaseType sopPhaseType, List list, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            i = workFileSopPhase.sopPhaseID;
        }
        if ((i4 & 2) != 0) {
            i2 = workFileSopPhase.sopID;
        }
        if ((i4 & 4) != 0) {
            str = workFileSopPhase.sopPhaseName;
        }
        if ((i4 & 8) != 0) {
            i3 = workFileSopPhase.sequence;
        }
        if ((i4 & 16) != 0) {
            sopPhaseType = workFileSopPhase.sopPhaseType;
        }
        if ((i4 & 32) != 0) {
            list = workFileSopPhase.items;
        }
        SopPhaseType sopPhaseType2 = sopPhaseType;
        List list2 = list;
        return workFileSopPhase.copy(i, i2, str, i3, sopPhaseType2, list2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getSopPhaseID() {
        return this.sopPhaseID;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getSopID() {
        return this.sopID;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getSopPhaseName() {
        return this.sopPhaseName;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getSequence() {
        return this.sequence;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final SopPhaseType getSopPhaseType() {
        return this.sopPhaseType;
    }

    public final List<WorkFileSopItem> component6() {
        return this.items;
    }

    public final WorkFileSopPhase copy(int sopPhaseID, int sopID, String sopPhaseName, int sequence, SopPhaseType sopPhaseType, List<WorkFileSopItem> items) {
        Intrinsics.checkNotNullParameter(sopPhaseName, "sopPhaseName");
        Intrinsics.checkNotNullParameter(sopPhaseType, "sopPhaseType");
        Intrinsics.checkNotNullParameter(items, "items");
        return new WorkFileSopPhase(sopPhaseID, sopID, sopPhaseName, sequence, sopPhaseType, items);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WorkFileSopPhase)) {
            return false;
        }
        WorkFileSopPhase workFileSopPhase = (WorkFileSopPhase) other;
        return this.sopPhaseID == workFileSopPhase.sopPhaseID && this.sopID == workFileSopPhase.sopID && Intrinsics.areEqual(this.sopPhaseName, workFileSopPhase.sopPhaseName) && this.sequence == workFileSopPhase.sequence && this.sopPhaseType == workFileSopPhase.sopPhaseType && Intrinsics.areEqual(this.items, workFileSopPhase.items);
    }

    public int hashCode() {
        return (((((((((Integer.hashCode(this.sopPhaseID) * 31) + Integer.hashCode(this.sopID)) * 31) + this.sopPhaseName.hashCode()) * 31) + Integer.hashCode(this.sequence)) * 31) + this.sopPhaseType.hashCode()) * 31) + this.items.hashCode();
    }

    public String toString() {
        return "WorkFileSopPhase(sopPhaseID=" + this.sopPhaseID + ", sopID=" + this.sopID + ", sopPhaseName=" + this.sopPhaseName + ", sequence=" + this.sequence + ", sopPhaseType=" + this.sopPhaseType + ", items=" + this.items + ")";
    }

    /* JADX INFO: compiled from: WorkFileSopPhase.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/cccis/cccone/domainObjects/rfcloud/workfile/WorkFileSopPhase$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/cccis/cccone/domainObjects/rfcloud/workfile/WorkFileSopPhase;", "domainObjects"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final KSerializer<WorkFileSopPhase> serializer() {
            return WorkFileSopPhase$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ WorkFileSopPhase(int i, int i2, int i3, String str, int i4, SopPhaseType sopPhaseType, List list, SerializationConstructorMarker serializationConstructorMarker) {
        if (31 != (i & 31)) {
            PluginExceptionsKt.throwMissingFieldException(i, 31, WorkFileSopPhase$$serializer.INSTANCE.getDescriptor());
        }
        this.sopPhaseID = i2;
        this.sopID = i3;
        this.sopPhaseName = str;
        this.sequence = i4;
        this.sopPhaseType = sopPhaseType;
        if ((i & 32) == 0) {
            this.items = CollectionsKt.emptyList();
        } else {
            this.items = list;
        }
    }

    public WorkFileSopPhase(int i, int i2, String sopPhaseName, int i3, SopPhaseType sopPhaseType, List<WorkFileSopItem> items) {
        Intrinsics.checkNotNullParameter(sopPhaseName, "sopPhaseName");
        Intrinsics.checkNotNullParameter(sopPhaseType, "sopPhaseType");
        Intrinsics.checkNotNullParameter(items, "items");
        this.sopPhaseID = i;
        this.sopID = i2;
        this.sopPhaseName = sopPhaseName;
        this.sequence = i3;
        this.sopPhaseType = sopPhaseType;
        this.items = items;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$domainObjects(WorkFileSopPhase self, CompositeEncoder output, SerialDescriptor serialDesc) {
        Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
        output.encodeIntElement(serialDesc, 0, self.sopPhaseID);
        output.encodeIntElement(serialDesc, 1, self.sopID);
        output.encodeStringElement(serialDesc, 2, self.sopPhaseName);
        output.encodeIntElement(serialDesc, 3, self.sequence);
        output.encodeSerializableElement(serialDesc, 4, lazyArr[4].getValue(), self.sopPhaseType);
        if (!output.shouldEncodeElementDefault(serialDesc, 5) && Intrinsics.areEqual(self.items, CollectionsKt.emptyList())) {
            return;
        }
        output.encodeSerializableElement(serialDesc, 5, lazyArr[5].getValue(), self.items);
    }

    public final int getSopPhaseID() {
        return this.sopPhaseID;
    }

    public final int getSopID() {
        return this.sopID;
    }

    public final String getSopPhaseName() {
        return this.sopPhaseName;
    }

    public final int getSequence() {
        return this.sequence;
    }

    public final SopPhaseType getSopPhaseType() {
        return this.sopPhaseType;
    }

    public /* synthetic */ WorkFileSopPhase(int i, int i2, String str, int i3, SopPhaseType sopPhaseType, List list, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, i2, str, i3, sopPhaseType, (i4 & 32) != 0 ? CollectionsKt.emptyList() : list);
    }

    public final List<WorkFileSopItem> getItems() {
        return this.items;
    }
}
