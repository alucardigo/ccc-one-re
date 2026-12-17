package com.cccis.cccone.p002domainobjects.diagnostics.liveScan;

import java.io.Serializable;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DiagnosticScanProvider.kt */
/* JADX INFO: loaded from: classes6.dex */
@Deprecated(message = "Do Not Use.  Will be removed in future versions")
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\t\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0003HÖ\u0081\u0004R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\u0005¨\u0006\u0012"}, d2 = {"Lcom/cccis/cccone/domainobjects/diagnostics/liveScan/DiagnosticScanProvider;", "Ljava/io/Serializable;", "providerCode", "", "<init>", "(Ljava/lang/String;)V", "getProviderCode", "()Ljava/lang/String;", "setProviderCode", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "libCCCDomainObjects"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class DiagnosticScanProvider implements Serializable {
    private String providerCode;

    public static /* synthetic */ DiagnosticScanProvider copy$default(DiagnosticScanProvider diagnosticScanProvider, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = diagnosticScanProvider.providerCode;
        }
        return diagnosticScanProvider.copy(str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getProviderCode() {
        return this.providerCode;
    }

    public final DiagnosticScanProvider copy(String providerCode) {
        Intrinsics.checkNotNullParameter(providerCode, "providerCode");
        return new DiagnosticScanProvider(providerCode);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof DiagnosticScanProvider) && Intrinsics.areEqual(this.providerCode, ((DiagnosticScanProvider) other).providerCode);
    }

    public int hashCode() {
        return this.providerCode.hashCode();
    }

    public String toString() {
        return "DiagnosticScanProvider(providerCode=" + this.providerCode + ")";
    }

    public DiagnosticScanProvider(String providerCode) {
        Intrinsics.checkNotNullParameter(providerCode, "providerCode");
        this.providerCode = providerCode;
    }

    public final String getProviderCode() {
        return this.providerCode;
    }

    public final void setProviderCode(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.providerCode = str;
    }
}
