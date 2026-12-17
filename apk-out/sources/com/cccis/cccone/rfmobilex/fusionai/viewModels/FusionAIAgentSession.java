package com.cccis.cccone.rfmobilex.fusionai.viewModels;

import androidx.core.app.NotificationCompat;
import com.cccis.cccone.rfmobilex.fusionai.viewModels.agents.FusionAIAgentType;
import com.cccis.cccone.xrfmobile.core.date.LocalDateTime_ExtKt;
import com.cccis.cccone.xrfmobile.core.serialization.ISODateTimeWithOffsetSerializer;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.uuid.Uuid;
import kotlinx.datetime.LocalDateTime;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;

/* JADX INFO: compiled from: FusionAIModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001e\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 =2\u00020\u0001:\u0002<=BK\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\n\u001a\u00020\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\f\u0010\rBa\b\u0010\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\n\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\f\u0010\u0012J\t\u0010'\u001a\u00020\u0003HÆ\u0003J\t\u0010(\u001a\u00020\u0003HÆ\u0003J\t\u0010)\u001a\u00020\u0006HÆ\u0003J\t\u0010*\u001a\u00020\bHÆ\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\bHÆ\u0003J\t\u0010,\u001a\u00020\bHÆ\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\u0003HÆ\u0003JS\u0010.\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\n\u001a\u00020\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010/\u001a\u0002002\b\u00101\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u00102\u001a\u00020\u000fHÖ\u0081\u0004J\n\u00103\u001a\u00020\u0003HÖ\u0081\u0004J%\u00104\u001a\u0002052\u0006\u00106\u001a\u00020\u00002\u0006\u00107\u001a\u0002082\u0006\u00109\u001a\u00020:H\u0001¢\u0006\u0002\b;R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u001c\u0010\u0007\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001e\u0010\t\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u001c\u0010\u0019\u001a\u0004\b\u001d\u0010\u001bR\u001c\u0010\n\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u001e\u0010\u0019\u001a\u0004\b\u001f\u0010\u001bR\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0014R\u0011\u0010!\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\"\u0010\u0014R\u0013\u0010#\u001a\u0004\u0018\u00010\u00038F¢\u0006\u0006\u001a\u0004\b$\u0010\u0014R\u0011\u0010%\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b&\u0010\u0014¨\u0006>"}, d2 = {"Lcom/cccis/cccone/rfmobilex/fusionai/viewModels/FusionAIAgentSession;", "", "sessionId", "", NotificationCompat.CATEGORY_STATUS, "agentType", "Lcom/cccis/cccone/rfmobilex/fusionai/viewModels/agents/FusionAIAgentType;", "startDateTime", "Lkotlinx/datetime/LocalDateTime;", "completedDateTime", "lastInteractionDateTime", "sessionState", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/cccis/cccone/rfmobilex/fusionai/viewModels/agents/FusionAIAgentType;Lkotlinx/datetime/LocalDateTime;Lkotlinx/datetime/LocalDateTime;Lkotlinx/datetime/LocalDateTime;Ljava/lang/String;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;Lcom/cccis/cccone/rfmobilex/fusionai/viewModels/agents/FusionAIAgentType;Lkotlinx/datetime/LocalDateTime;Lkotlinx/datetime/LocalDateTime;Lkotlinx/datetime/LocalDateTime;Ljava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getSessionId", "()Ljava/lang/String;", "getStatus", "getAgentType", "()Lcom/cccis/cccone/rfmobilex/fusionai/viewModels/agents/FusionAIAgentType;", "getStartDateTime$annotations", "()V", "getStartDateTime", "()Lkotlinx/datetime/LocalDateTime;", "getCompletedDateTime$annotations", "getCompletedDateTime", "getLastInteractionDateTime$annotations", "getLastInteractionDateTime", "getSessionState", "dateTimeFormatted", "getDateTimeFormatted", "completedDateTimeFormatted", "getCompletedDateTimeFormatted", "lastInteractionDateTimeFormatted", "getLastInteractionDateTimeFormatted", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$fusionai", "$serializer", "Companion", "fusionai"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Serializable
public final /* data */ class FusionAIAgentSession {
    private final FusionAIAgentType agentType;
    private final LocalDateTime completedDateTime;
    private final LocalDateTime lastInteractionDateTime;
    private final String sessionId;
    private final String sessionState;
    private final LocalDateTime startDateTime;
    private final String status;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Lazy<KSerializer<Object>>[] $childSerializers = {null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.rfmobilex.fusionai.viewModels.FusionAIAgentSession$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return FusionAIAgentSession._childSerializers$_anonymous_();
        }
    }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.rfmobilex.fusionai.viewModels.FusionAIAgentSession$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return FusionAIAgentSession._childSerializers$_anonymous_$0();
        }
    }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.rfmobilex.fusionai.viewModels.FusionAIAgentSession$$ExternalSyntheticLambda2
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return FusionAIAgentSession._childSerializers$_anonymous_$1();
        }
    }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.rfmobilex.fusionai.viewModels.FusionAIAgentSession$$ExternalSyntheticLambda3
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return FusionAIAgentSession._childSerializers$_anonymous_$2();
        }
    }), null};

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return FusionAIAgentType.INSTANCE.serializer();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$0() {
        return new ISODateTimeWithOffsetSerializer();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$1() {
        return new ISODateTimeWithOffsetSerializer();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$2() {
        return new ISODateTimeWithOffsetSerializer();
    }

    public static /* synthetic */ FusionAIAgentSession copy$default(FusionAIAgentSession fusionAIAgentSession, String str, String str2, FusionAIAgentType fusionAIAgentType, LocalDateTime localDateTime, LocalDateTime localDateTime2, LocalDateTime localDateTime3, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = fusionAIAgentSession.sessionId;
        }
        if ((i & 2) != 0) {
            str2 = fusionAIAgentSession.status;
        }
        if ((i & 4) != 0) {
            fusionAIAgentType = fusionAIAgentSession.agentType;
        }
        if ((i & 8) != 0) {
            localDateTime = fusionAIAgentSession.startDateTime;
        }
        if ((i & 16) != 0) {
            localDateTime2 = fusionAIAgentSession.completedDateTime;
        }
        if ((i & 32) != 0) {
            localDateTime3 = fusionAIAgentSession.lastInteractionDateTime;
        }
        if ((i & 64) != 0) {
            str3 = fusionAIAgentSession.sessionState;
        }
        LocalDateTime localDateTime4 = localDateTime3;
        String str4 = str3;
        LocalDateTime localDateTime5 = localDateTime2;
        FusionAIAgentType fusionAIAgentType2 = fusionAIAgentType;
        return fusionAIAgentSession.copy(str, str2, fusionAIAgentType2, localDateTime, localDateTime5, localDateTime4, str4);
    }

    @Serializable(with = ISODateTimeWithOffsetSerializer.class)
    public static /* synthetic */ void getCompletedDateTime$annotations() {
    }

    @Serializable(with = ISODateTimeWithOffsetSerializer.class)
    public static /* synthetic */ void getLastInteractionDateTime$annotations() {
    }

    @Serializable(with = ISODateTimeWithOffsetSerializer.class)
    public static /* synthetic */ void getStartDateTime$annotations() {
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getSessionId() {
        return this.sessionId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getStatus() {
        return this.status;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final FusionAIAgentType getAgentType() {
        return this.agentType;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final LocalDateTime getStartDateTime() {
        return this.startDateTime;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final LocalDateTime getCompletedDateTime() {
        return this.completedDateTime;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final LocalDateTime getLastInteractionDateTime() {
        return this.lastInteractionDateTime;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getSessionState() {
        return this.sessionState;
    }

    public final FusionAIAgentSession copy(String sessionId, String status, FusionAIAgentType agentType, LocalDateTime startDateTime, LocalDateTime completedDateTime, LocalDateTime lastInteractionDateTime, String sessionState) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(agentType, "agentType");
        Intrinsics.checkNotNullParameter(startDateTime, "startDateTime");
        Intrinsics.checkNotNullParameter(lastInteractionDateTime, "lastInteractionDateTime");
        return new FusionAIAgentSession(sessionId, status, agentType, startDateTime, completedDateTime, lastInteractionDateTime, sessionState);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FusionAIAgentSession)) {
            return false;
        }
        FusionAIAgentSession fusionAIAgentSession = (FusionAIAgentSession) other;
        return Intrinsics.areEqual(this.sessionId, fusionAIAgentSession.sessionId) && Intrinsics.areEqual(this.status, fusionAIAgentSession.status) && this.agentType == fusionAIAgentSession.agentType && Intrinsics.areEqual(this.startDateTime, fusionAIAgentSession.startDateTime) && Intrinsics.areEqual(this.completedDateTime, fusionAIAgentSession.completedDateTime) && Intrinsics.areEqual(this.lastInteractionDateTime, fusionAIAgentSession.lastInteractionDateTime) && Intrinsics.areEqual(this.sessionState, fusionAIAgentSession.sessionState);
    }

    public int hashCode() {
        int iHashCode = ((((((this.sessionId.hashCode() * 31) + this.status.hashCode()) * 31) + this.agentType.hashCode()) * 31) + this.startDateTime.hashCode()) * 31;
        LocalDateTime localDateTime = this.completedDateTime;
        int iHashCode2 = (((iHashCode + (localDateTime == null ? 0 : localDateTime.hashCode())) * 31) + this.lastInteractionDateTime.hashCode()) * 31;
        String str = this.sessionState;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        return "FusionAIAgentSession(sessionId=" + this.sessionId + ", status=" + this.status + ", agentType=" + this.agentType + ", startDateTime=" + this.startDateTime + ", completedDateTime=" + this.completedDateTime + ", lastInteractionDateTime=" + this.lastInteractionDateTime + ", sessionState=" + this.sessionState + ")";
    }

    /* JADX INFO: compiled from: FusionAIModel.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/cccis/cccone/rfmobilex/fusionai/viewModels/FusionAIAgentSession$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/cccis/cccone/rfmobilex/fusionai/viewModels/FusionAIAgentSession;", "fusionai"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final KSerializer<FusionAIAgentSession> serializer() {
            return FusionAIAgentSession$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ FusionAIAgentSession(int i, String str, String str2, FusionAIAgentType fusionAIAgentType, LocalDateTime localDateTime, LocalDateTime localDateTime2, LocalDateTime localDateTime3, String str3, SerializationConstructorMarker serializationConstructorMarker) {
        if (44 != (i & 44)) {
            PluginExceptionsKt.throwMissingFieldException(i, 44, FusionAIAgentSession$$serializer.INSTANCE.getDescriptor());
        }
        this.sessionId = (i & 1) == 0 ? Uuid.INSTANCE.random().toString() : str;
        if ((i & 2) == 0) {
            this.status = "Not Started";
        } else {
            this.status = str2;
        }
        this.agentType = fusionAIAgentType;
        this.startDateTime = localDateTime;
        if ((i & 16) == 0) {
            this.completedDateTime = null;
        } else {
            this.completedDateTime = localDateTime2;
        }
        this.lastInteractionDateTime = localDateTime3;
        if ((i & 64) == 0) {
            this.sessionState = null;
        } else {
            this.sessionState = str3;
        }
    }

    public FusionAIAgentSession(String sessionId, String status, FusionAIAgentType agentType, LocalDateTime startDateTime, LocalDateTime localDateTime, LocalDateTime lastInteractionDateTime, String str) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(agentType, "agentType");
        Intrinsics.checkNotNullParameter(startDateTime, "startDateTime");
        Intrinsics.checkNotNullParameter(lastInteractionDateTime, "lastInteractionDateTime");
        this.sessionId = sessionId;
        this.status = status;
        this.agentType = agentType;
        this.startDateTime = startDateTime;
        this.completedDateTime = localDateTime;
        this.lastInteractionDateTime = lastInteractionDateTime;
        this.sessionState = str;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$fusionai(FusionAIAgentSession self, CompositeEncoder output, SerialDescriptor serialDesc) {
        Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
        if (output.shouldEncodeElementDefault(serialDesc, 0) || !Intrinsics.areEqual(self.sessionId, Uuid.INSTANCE.random().toString())) {
            output.encodeStringElement(serialDesc, 0, self.sessionId);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 1) || !Intrinsics.areEqual(self.status, "Not Started")) {
            output.encodeStringElement(serialDesc, 1, self.status);
        }
        output.encodeSerializableElement(serialDesc, 2, lazyArr[2].getValue(), self.agentType);
        output.encodeSerializableElement(serialDesc, 3, lazyArr[3].getValue(), self.startDateTime);
        if (output.shouldEncodeElementDefault(serialDesc, 4) || self.completedDateTime != null) {
            output.encodeNullableSerializableElement(serialDesc, 4, lazyArr[4].getValue(), self.completedDateTime);
        }
        output.encodeSerializableElement(serialDesc, 5, lazyArr[5].getValue(), self.lastInteractionDateTime);
        if (!output.shouldEncodeElementDefault(serialDesc, 6) && self.sessionState == null) {
            return;
        }
        output.encodeNullableSerializableElement(serialDesc, 6, StringSerializer.INSTANCE, self.sessionState);
    }

    public /* synthetic */ FusionAIAgentSession(String str, String str2, FusionAIAgentType fusionAIAgentType, LocalDateTime localDateTime, LocalDateTime localDateTime2, LocalDateTime localDateTime3, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? Uuid.INSTANCE.random().toString() : str, (i & 2) != 0 ? "Not Started" : str2, fusionAIAgentType, localDateTime, (i & 16) != 0 ? null : localDateTime2, localDateTime3, (i & 64) != 0 ? null : str3);
    }

    public final String getSessionId() {
        return this.sessionId;
    }

    public final String getStatus() {
        return this.status;
    }

    public final FusionAIAgentType getAgentType() {
        return this.agentType;
    }

    public final LocalDateTime getStartDateTime() {
        return this.startDateTime;
    }

    public final LocalDateTime getCompletedDateTime() {
        return this.completedDateTime;
    }

    public final LocalDateTime getLastInteractionDateTime() {
        return this.lastInteractionDateTime;
    }

    public final String getSessionState() {
        return this.sessionState;
    }

    public final String getDateTimeFormatted() {
        return LocalDateTime_ExtKt.toStandardDateTimeString(this.startDateTime, true);
    }

    public final String getCompletedDateTimeFormatted() {
        LocalDateTime localDateTime = this.completedDateTime;
        if (localDateTime != null) {
            return LocalDateTime_ExtKt.toStandardDateTimeString(localDateTime, true);
        }
        return null;
    }

    public final String getLastInteractionDateTimeFormatted() {
        return LocalDateTime_ExtKt.toStandardDateTimeString(this.lastInteractionDateTime, true);
    }
}
