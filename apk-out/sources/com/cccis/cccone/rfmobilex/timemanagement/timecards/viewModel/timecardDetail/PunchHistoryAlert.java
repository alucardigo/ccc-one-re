package com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timecardDetail;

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
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;

/* JADX INFO: compiled from: PunchHistoryAlert.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 \"2\u00020\u0001:\u0002!\"B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007B/\b\u0010\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u0006\u0010\fJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0017\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\u0018\u001a\u00020\u0003HÖ\u0081\u0004J%\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u00002\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001fH\u0001¢\u0006\u0002\b R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006#"}, d2 = {"Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timecardDetail/PunchHistoryAlert;", "", "message", "", "severity", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timecardDetail/PunchHistoryAlertSeverity;", "<init>", "(Ljava/lang/String;Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timecardDetail/PunchHistoryAlertSeverity;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timecardDetail/PunchHistoryAlertSeverity;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getMessage", "()Ljava/lang/String;", "getSeverity", "()Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timecardDetail/PunchHistoryAlertSeverity;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$timemanagement", "$serializer", "Companion", "timemanagement"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Serializable
public final /* data */ class PunchHistoryAlert {
    private final String message;
    private final PunchHistoryAlertSeverity severity;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Lazy<KSerializer<Object>>[] $childSerializers = {null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timecardDetail.PunchHistoryAlert$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return PunchHistoryAlert._childSerializers$_anonymous_();
        }
    })};

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return PunchHistoryAlertSeverity.INSTANCE.serializer();
    }

    public static /* synthetic */ PunchHistoryAlert copy$default(PunchHistoryAlert punchHistoryAlert, String str, PunchHistoryAlertSeverity punchHistoryAlertSeverity, int i, Object obj) {
        if ((i & 1) != 0) {
            str = punchHistoryAlert.message;
        }
        if ((i & 2) != 0) {
            punchHistoryAlertSeverity = punchHistoryAlert.severity;
        }
        return punchHistoryAlert.copy(str, punchHistoryAlertSeverity);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getMessage() {
        return this.message;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final PunchHistoryAlertSeverity getSeverity() {
        return this.severity;
    }

    public final PunchHistoryAlert copy(String message, PunchHistoryAlertSeverity severity) {
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(severity, "severity");
        return new PunchHistoryAlert(message, severity);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PunchHistoryAlert)) {
            return false;
        }
        PunchHistoryAlert punchHistoryAlert = (PunchHistoryAlert) other;
        return Intrinsics.areEqual(this.message, punchHistoryAlert.message) && this.severity == punchHistoryAlert.severity;
    }

    public int hashCode() {
        return (this.message.hashCode() * 31) + this.severity.hashCode();
    }

    public String toString() {
        return "PunchHistoryAlert(message=" + this.message + ", severity=" + this.severity + ")";
    }

    /* JADX INFO: compiled from: PunchHistoryAlert.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timecardDetail/PunchHistoryAlert$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timecardDetail/PunchHistoryAlert;", "timemanagement"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final KSerializer<PunchHistoryAlert> serializer() {
            return PunchHistoryAlert$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ PunchHistoryAlert(int i, String str, PunchHistoryAlertSeverity punchHistoryAlertSeverity, SerializationConstructorMarker serializationConstructorMarker) {
        if (3 != (i & 3)) {
            PluginExceptionsKt.throwMissingFieldException(i, 3, PunchHistoryAlert$$serializer.INSTANCE.getDescriptor());
        }
        this.message = str;
        this.severity = punchHistoryAlertSeverity;
    }

    public PunchHistoryAlert(String message, PunchHistoryAlertSeverity severity) {
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(severity, "severity");
        this.message = message;
        this.severity = severity;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$timemanagement(PunchHistoryAlert self, CompositeEncoder output, SerialDescriptor serialDesc) {
        Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
        output.encodeStringElement(serialDesc, 0, self.message);
        output.encodeSerializableElement(serialDesc, 1, lazyArr[1].getValue(), self.severity);
    }

    public final String getMessage() {
        return this.message;
    }

    public final PunchHistoryAlertSeverity getSeverity() {
        return this.severity;
    }
}
