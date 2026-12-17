package com.cccis.cccone.domainObjects.rfcloud.diagnostics;

import androidx.core.app.NotificationCompat;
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
import kotlinx.serialization.internal.StringSerializer;

/* JADX INFO: compiled from: DiagnosticSpecialFunction.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 +2\u00020\u0001:\u0002*+B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bBC\b\u0010\u0012\u0006\u0010\t\u001a\u00020\n\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u0007\u0010\rJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J7\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010 \u001a\u00020\nHÖ\u0081\u0004J\n\u0010!\u001a\u00020\u0003HÖ\u0081\u0004J%\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020\u00002\u0006\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020(H\u0001¢\u0006\u0002\b)R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u000f\"\u0004\b\u0013\u0010\u0011R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u000f\"\u0004\b\u0015\u0010\u0011R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u000f\"\u0004\b\u0017\u0010\u0011¨\u0006,"}, d2 = {"Lcom/cccis/cccone/domainObjects/rfcloud/diagnostics/DiagnosticSpecialFunction;", "", "scriptNumber", "", "functionName", NotificationCompat.CATEGORY_STATUS, "comments", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getScriptNumber", "()Ljava/lang/String;", "setScriptNumber", "(Ljava/lang/String;)V", "getFunctionName", "setFunctionName", "getStatus", "setStatus", "getComments", "setComments", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$domainObjects", "$serializer", "Companion", "domainObjects"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Serializable
public final /* data */ class DiagnosticSpecialFunction {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private String comments;
    private String functionName;
    private String scriptNumber;
    private String status;

    public static /* synthetic */ DiagnosticSpecialFunction copy$default(DiagnosticSpecialFunction diagnosticSpecialFunction, String str, String str2, String str3, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = diagnosticSpecialFunction.scriptNumber;
        }
        if ((i & 2) != 0) {
            str2 = diagnosticSpecialFunction.functionName;
        }
        if ((i & 4) != 0) {
            str3 = diagnosticSpecialFunction.status;
        }
        if ((i & 8) != 0) {
            str4 = diagnosticSpecialFunction.comments;
        }
        return diagnosticSpecialFunction.copy(str, str2, str3, str4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getScriptNumber() {
        return this.scriptNumber;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getFunctionName() {
        return this.functionName;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getStatus() {
        return this.status;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getComments() {
        return this.comments;
    }

    public final DiagnosticSpecialFunction copy(String scriptNumber, String functionName, String status, String comments) {
        Intrinsics.checkNotNullParameter(scriptNumber, "scriptNumber");
        return new DiagnosticSpecialFunction(scriptNumber, functionName, status, comments);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DiagnosticSpecialFunction)) {
            return false;
        }
        DiagnosticSpecialFunction diagnosticSpecialFunction = (DiagnosticSpecialFunction) other;
        return Intrinsics.areEqual(this.scriptNumber, diagnosticSpecialFunction.scriptNumber) && Intrinsics.areEqual(this.functionName, diagnosticSpecialFunction.functionName) && Intrinsics.areEqual(this.status, diagnosticSpecialFunction.status) && Intrinsics.areEqual(this.comments, diagnosticSpecialFunction.comments);
    }

    public int hashCode() {
        int iHashCode = this.scriptNumber.hashCode() * 31;
        String str = this.functionName;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.status;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.comments;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        return "DiagnosticSpecialFunction(scriptNumber=" + this.scriptNumber + ", functionName=" + this.functionName + ", status=" + this.status + ", comments=" + this.comments + ")";
    }

    /* JADX INFO: compiled from: DiagnosticSpecialFunction.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/cccis/cccone/domainObjects/rfcloud/diagnostics/DiagnosticSpecialFunction$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/cccis/cccone/domainObjects/rfcloud/diagnostics/DiagnosticSpecialFunction;", "domainObjects"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final KSerializer<DiagnosticSpecialFunction> serializer() {
            return DiagnosticSpecialFunction$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ DiagnosticSpecialFunction(int i, String str, String str2, String str3, String str4, SerializationConstructorMarker serializationConstructorMarker) {
        if (15 != (i & 15)) {
            PluginExceptionsKt.throwMissingFieldException(i, 15, DiagnosticSpecialFunction$$serializer.INSTANCE.getDescriptor());
        }
        this.scriptNumber = str;
        this.functionName = str2;
        this.status = str3;
        this.comments = str4;
    }

    public DiagnosticSpecialFunction(String scriptNumber, String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(scriptNumber, "scriptNumber");
        this.scriptNumber = scriptNumber;
        this.functionName = str;
        this.status = str2;
        this.comments = str3;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$domainObjects(DiagnosticSpecialFunction self, CompositeEncoder output, SerialDescriptor serialDesc) {
        output.encodeStringElement(serialDesc, 0, self.scriptNumber);
        output.encodeNullableSerializableElement(serialDesc, 1, StringSerializer.INSTANCE, self.functionName);
        output.encodeNullableSerializableElement(serialDesc, 2, StringSerializer.INSTANCE, self.status);
        output.encodeNullableSerializableElement(serialDesc, 3, StringSerializer.INSTANCE, self.comments);
    }

    public final String getScriptNumber() {
        return this.scriptNumber;
    }

    public final void setScriptNumber(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.scriptNumber = str;
    }

    public final String getFunctionName() {
        return this.functionName;
    }

    public final void setFunctionName(String str) {
        this.functionName = str;
    }

    public final String getStatus() {
        return this.status;
    }

    public final void setStatus(String str) {
        this.status = str;
    }

    public final String getComments() {
        return this.comments;
    }

    public final void setComments(String str) {
        this.comments = str;
    }
}
