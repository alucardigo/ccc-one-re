package com.cccis.cccone.rfmobilex.fusionai.viewModels;

import com.cccis.cccone.rfmobilex.fusionai.viewModels.agents.FusionAIAgentModel;
import com.cccis.cccone.rfmobilex.fusionai.viewModels.agents.FusionAIAgentModel$$serializer;
import com.cccis.cccone.rfmobilex.fusionai.viewModels.agents.FusionAIAgentType;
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
import kotlinx.serialization.internal.StringSerializer;
import kotlinx.serialization.json.Json;

/* JADX INFO: compiled from: FusionAIModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 ,2\u00020\u0001:\u0002,-B=\u0012\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u000b\u0010\fBO\b\u0010\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u000b\u0010\u0011J\u0006\u0010\u0019\u001a\u00020\nJ\u000f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\nHÆ\u0003JA\u0010\u001e\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\nHÆ\u0001J\u0014\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\"\u001a\u00020\u000eHÖ\u0081\u0004J\n\u0010#\u001a\u00020\nHÖ\u0081\u0004J%\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020\u00002\u0006\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020*H\u0001¢\u0006\u0002\b+R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018¨\u0006."}, d2 = {"Lcom/cccis/cccone/rfmobilex/fusionai/viewModels/FusionAIModel;", "", "agents", "", "Lcom/cccis/cccone/rfmobilex/fusionai/viewModels/agents/FusionAIAgentModel;", "sessions", "Lcom/cccis/cccone/rfmobilex/fusionai/viewModels/FusionAIAgentSession;", "selectedAgentType", "Lcom/cccis/cccone/rfmobilex/fusionai/viewModels/agents/FusionAIAgentType;", "selectedAgentSavedState", "", "<init>", "(Ljava/util/List;Ljava/util/List;Lcom/cccis/cccone/rfmobilex/fusionai/viewModels/agents/FusionAIAgentType;Ljava/lang/String;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/util/List;Ljava/util/List;Lcom/cccis/cccone/rfmobilex/fusionai/viewModels/agents/FusionAIAgentType;Ljava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getAgents", "()Ljava/util/List;", "getSessions", "getSelectedAgentType", "()Lcom/cccis/cccone/rfmobilex/fusionai/viewModels/agents/FusionAIAgentType;", "getSelectedAgentSavedState", "()Ljava/lang/String;", "toJson", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$fusionai", "Companion", "$serializer", "fusionai"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Serializable
public final /* data */ class FusionAIModel {
    private final List<FusionAIAgentModel> agents;
    private final String selectedAgentSavedState;
    private final FusionAIAgentType selectedAgentType;
    private final List<FusionAIAgentSession> sessions;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Lazy<KSerializer<Object>>[] $childSerializers = {LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.rfmobilex.fusionai.viewModels.FusionAIModel$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return FusionAIModel._childSerializers$_anonymous_();
        }
    }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.rfmobilex.fusionai.viewModels.FusionAIModel$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return FusionAIModel._childSerializers$_anonymous_$0();
        }
    }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.rfmobilex.fusionai.viewModels.FusionAIModel$$ExternalSyntheticLambda2
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return FusionAIModel._childSerializers$_anonymous_$1();
        }
    }), null};

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return new ArrayListSerializer(FusionAIAgentModel$$serializer.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$0() {
        return new ArrayListSerializer(FusionAIAgentSession$$serializer.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$1() {
        return FusionAIAgentType.INSTANCE.serializer();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ FusionAIModel copy$default(FusionAIModel fusionAIModel, List list, List list2, FusionAIAgentType fusionAIAgentType, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            list = fusionAIModel.agents;
        }
        if ((i & 2) != 0) {
            list2 = fusionAIModel.sessions;
        }
        if ((i & 4) != 0) {
            fusionAIAgentType = fusionAIModel.selectedAgentType;
        }
        if ((i & 8) != 0) {
            str = fusionAIModel.selectedAgentSavedState;
        }
        return fusionAIModel.copy(list, list2, fusionAIAgentType, str);
    }

    public final List<FusionAIAgentModel> component1() {
        return this.agents;
    }

    public final List<FusionAIAgentSession> component2() {
        return this.sessions;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final FusionAIAgentType getSelectedAgentType() {
        return this.selectedAgentType;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getSelectedAgentSavedState() {
        return this.selectedAgentSavedState;
    }

    public final FusionAIModel copy(List<FusionAIAgentModel> agents, List<FusionAIAgentSession> sessions, FusionAIAgentType selectedAgentType, String selectedAgentSavedState) {
        Intrinsics.checkNotNullParameter(agents, "agents");
        Intrinsics.checkNotNullParameter(sessions, "sessions");
        return new FusionAIModel(agents, sessions, selectedAgentType, selectedAgentSavedState);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FusionAIModel)) {
            return false;
        }
        FusionAIModel fusionAIModel = (FusionAIModel) other;
        return Intrinsics.areEqual(this.agents, fusionAIModel.agents) && Intrinsics.areEqual(this.sessions, fusionAIModel.sessions) && this.selectedAgentType == fusionAIModel.selectedAgentType && Intrinsics.areEqual(this.selectedAgentSavedState, fusionAIModel.selectedAgentSavedState);
    }

    public int hashCode() {
        int iHashCode = ((this.agents.hashCode() * 31) + this.sessions.hashCode()) * 31;
        FusionAIAgentType fusionAIAgentType = this.selectedAgentType;
        int iHashCode2 = (iHashCode + (fusionAIAgentType == null ? 0 : fusionAIAgentType.hashCode())) * 31;
        String str = this.selectedAgentSavedState;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        return "FusionAIModel(agents=" + this.agents + ", sessions=" + this.sessions + ", selectedAgentType=" + this.selectedAgentType + ", selectedAgentSavedState=" + this.selectedAgentSavedState + ")";
    }

    public /* synthetic */ FusionAIModel(int i, List list, List list2, FusionAIAgentType fusionAIAgentType, String str, SerializationConstructorMarker serializationConstructorMarker) {
        if (2 != (i & 2)) {
            PluginExceptionsKt.throwMissingFieldException(i, 2, FusionAIModel$$serializer.INSTANCE.getDescriptor());
        }
        this.agents = (i & 1) == 0 ? CollectionsKt.emptyList() : list;
        this.sessions = list2;
        if ((i & 4) == 0) {
            this.selectedAgentType = null;
        } else {
            this.selectedAgentType = fusionAIAgentType;
        }
        if ((i & 8) == 0) {
            this.selectedAgentSavedState = null;
        } else {
            this.selectedAgentSavedState = str;
        }
    }

    public FusionAIModel(List<FusionAIAgentModel> agents, List<FusionAIAgentSession> sessions, FusionAIAgentType fusionAIAgentType, String str) {
        Intrinsics.checkNotNullParameter(agents, "agents");
        Intrinsics.checkNotNullParameter(sessions, "sessions");
        this.agents = agents;
        this.sessions = sessions;
        this.selectedAgentType = fusionAIAgentType;
        this.selectedAgentSavedState = str;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$fusionai(FusionAIModel self, CompositeEncoder output, SerialDescriptor serialDesc) {
        Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
        if (output.shouldEncodeElementDefault(serialDesc, 0) || !Intrinsics.areEqual(self.agents, CollectionsKt.emptyList())) {
            output.encodeSerializableElement(serialDesc, 0, lazyArr[0].getValue(), self.agents);
        }
        output.encodeSerializableElement(serialDesc, 1, lazyArr[1].getValue(), self.sessions);
        if (output.shouldEncodeElementDefault(serialDesc, 2) || self.selectedAgentType != null) {
            output.encodeNullableSerializableElement(serialDesc, 2, lazyArr[2].getValue(), self.selectedAgentType);
        }
        if (!output.shouldEncodeElementDefault(serialDesc, 3) && self.selectedAgentSavedState == null) {
            return;
        }
        output.encodeNullableSerializableElement(serialDesc, 3, StringSerializer.INSTANCE, self.selectedAgentSavedState);
    }

    public /* synthetic */ FusionAIModel(List list, List list2, FusionAIAgentType fusionAIAgentType, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? CollectionsKt.emptyList() : list, list2, (i & 4) != 0 ? null : fusionAIAgentType, (i & 8) != 0 ? null : str);
    }

    public final List<FusionAIAgentModel> getAgents() {
        return this.agents;
    }

    public final List<FusionAIAgentSession> getSessions() {
        return this.sessions;
    }

    public final FusionAIAgentType getSelectedAgentType() {
        return this.selectedAgentType;
    }

    public final String getSelectedAgentSavedState() {
        return this.selectedAgentSavedState;
    }

    public final String toJson() {
        Json.Companion companion = Json.INSTANCE;
        companion.getSerializersModule();
        return companion.encodeToString(INSTANCE.serializer(), this);
    }

    /* JADX INFO: compiled from: FusionAIModel.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\t¨\u0006\n"}, d2 = {"Lcom/cccis/cccone/rfmobilex/fusionai/viewModels/FusionAIModel$Companion;", "", "<init>", "()V", "fromJson", "Lcom/cccis/cccone/rfmobilex/fusionai/viewModels/FusionAIModel;", "json", "", "serializer", "Lkotlinx/serialization/KSerializer;", "fusionai"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final KSerializer<FusionAIModel> serializer() {
            return FusionAIModel$$serializer.INSTANCE;
        }

        public final FusionAIModel fromJson(String json) {
            Intrinsics.checkNotNullParameter(json, "json");
            Json.Companion companion = Json.INSTANCE;
            companion.getSerializersModule();
            return (FusionAIModel) companion.decodeFromString(FusionAIModel.INSTANCE.serializer(), json);
        }
    }
}
