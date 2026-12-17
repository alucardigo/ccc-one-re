package com.cccis.cccone.rfmobilex.parts.invoicing.service;

import com.cccis.cccone.xrfmobile.core.exceptions.CCCException;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: IPartsService.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0001\tB#\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0018\u00010\u0005j\u0004\u0018\u0001`\u0006¢\u0006\u0004\b\u0007\u0010\b\u0082\u0001\u0001\n¨\u0006\u000b"}, d2 = {"Lcom/cccis/cccone/rfmobilex/parts/invoicing/service/PartSearchError;", "Lcom/cccis/cccone/xrfmobile/core/exceptions/CCCException;", "message", "", "innerEx", "Ljava/lang/Exception;", "Lkotlin/Exception;", "<init>", "(Ljava/lang/String;Ljava/lang/Exception;)V", "NoPartsMatchError", "Lcom/cccis/cccone/rfmobilex/parts/invoicing/service/PartSearchError$NoPartsMatchError;", "parts"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class PartSearchError extends CCCException {
    public /* synthetic */ PartSearchError(String str, Exception exc, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, exc);
    }

    /* JADX INFO: compiled from: IPartsService.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÖ\u0083\u0004J\n\u0010\u0011\u001a\u00020\u0012HÖ\u0081\u0004J\n\u0010\u0013\u001a\u00020\u0003HÖ\u0081\u0004R\u0015\u0010\u0002\u001a\u00020\u0003X\u0096\u0084\b¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/cccis/cccone/rfmobilex/parts/invoicing/service/PartSearchError$NoPartsMatchError;", "Lcom/cccis/cccone/rfmobilex/parts/invoicing/service/PartSearchError;", "message", "", "scannedPartInfoString", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getMessage", "()Ljava/lang/String;", "getScannedPartInfoString", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "parts"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class NoPartsMatchError extends PartSearchError {
        private final String message;
        private final String scannedPartInfoString;

        public static /* synthetic */ NoPartsMatchError copy$default(NoPartsMatchError noPartsMatchError, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = noPartsMatchError.message;
            }
            if ((i & 2) != 0) {
                str2 = noPartsMatchError.scannedPartInfoString;
            }
            return noPartsMatchError.copy(str, str2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getMessage() {
            return this.message;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getScannedPartInfoString() {
            return this.scannedPartInfoString;
        }

        public final NoPartsMatchError copy(String message, String scannedPartInfoString) {
            Intrinsics.checkNotNullParameter(message, "message");
            Intrinsics.checkNotNullParameter(scannedPartInfoString, "scannedPartInfoString");
            return new NoPartsMatchError(message, scannedPartInfoString);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof NoPartsMatchError)) {
                return false;
            }
            NoPartsMatchError noPartsMatchError = (NoPartsMatchError) other;
            return Intrinsics.areEqual(this.message, noPartsMatchError.message) && Intrinsics.areEqual(this.scannedPartInfoString, noPartsMatchError.scannedPartInfoString);
        }

        public int hashCode() {
            return (this.message.hashCode() * 31) + this.scannedPartInfoString.hashCode();
        }

        @Override // java.lang.Throwable
        public String toString() {
            return "NoPartsMatchError(message=" + this.message + ", scannedPartInfoString=" + this.scannedPartInfoString + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public NoPartsMatchError(String message, String scannedPartInfoString) {
            super(message, null, 2, 0 == true ? 1 : 0);
            Intrinsics.checkNotNullParameter(message, "message");
            Intrinsics.checkNotNullParameter(scannedPartInfoString, "scannedPartInfoString");
            this.message = message;
            this.scannedPartInfoString = scannedPartInfoString;
        }

        @Override // java.lang.Throwable
        public String getMessage() {
            return this.message;
        }

        public final String getScannedPartInfoString() {
            return this.scannedPartInfoString;
        }
    }

    private PartSearchError(String str, Exception exc) {
        super(str, exc);
    }

    public /* synthetic */ PartSearchError(String str, Exception exc, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? null : exc, null);
    }
}
