package com.cccis.cccone.views.vinScan;

import com.cccis.framework.core.common.exceptions.CCCException;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: VinScanProcessor.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\f\rB\u0019\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0015\u0010\u0002\u001a\u00020\u0003X\u0096\u0084\b¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b\u0082\u0001\u0002\u000e\u000f¨\u0006\u0010"}, d2 = {"Lcom/cccis/cccone/views/vinScan/VinScanProcessorError;", "Lcom/cccis/framework/core/common/exceptions/CCCException;", "message", "", "innerError", "", "<init>", "(Ljava/lang/String;Ljava/lang/Throwable;)V", "getMessage", "()Ljava/lang/String;", "getInnerError", "()Ljava/lang/Throwable;", "AssignmentConversionFailed", "ConvertedAssignmentWorkfileLoadFailed", "Lcom/cccis/cccone/views/vinScan/VinScanProcessorError$AssignmentConversionFailed;", "Lcom/cccis/cccone/views/vinScan/VinScanProcessorError$ConvertedAssignmentWorkfileLoadFailed;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class VinScanProcessorError extends CCCException {
    public static final int $stable = 8;
    private final Throwable innerError;
    private final String message;

    public /* synthetic */ VinScanProcessorError(String str, Throwable th, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, th);
    }

    private VinScanProcessorError(String str, Throwable th) {
        super(str, th);
        this.message = str;
        this.innerError = th;
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        return this.message;
    }

    public Throwable getInnerError() {
        return this.innerError;
    }

    /* JADX INFO: compiled from: VinScanProcessor.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0015\u0010\u0002\u001a\u00020\u0003X\u0096\u0084\b¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/cccis/cccone/views/vinScan/VinScanProcessorError$AssignmentConversionFailed;", "Lcom/cccis/cccone/views/vinScan/VinScanProcessorError;", "message", "", "innerError", "", "<init>", "(Ljava/lang/String;Ljava/lang/Throwable;)V", "getMessage", "()Ljava/lang/String;", "getInnerError", "()Ljava/lang/Throwable;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class AssignmentConversionFailed extends VinScanProcessorError {
        public static final int $stable = 8;
        private final Throwable innerError;
        private final String message;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AssignmentConversionFailed(String message, Throwable innerError) {
            super(message, innerError, null);
            Intrinsics.checkNotNullParameter(message, "message");
            Intrinsics.checkNotNullParameter(innerError, "innerError");
            this.message = message;
            this.innerError = innerError;
        }

        @Override // com.cccis.cccone.views.vinScan.VinScanProcessorError, java.lang.Throwable
        public String getMessage() {
            return this.message;
        }

        @Override // com.cccis.cccone.views.vinScan.VinScanProcessorError
        public Throwable getInnerError() {
            return this.innerError;
        }
    }

    /* JADX INFO: compiled from: VinScanProcessor.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0015\u0010\u0002\u001a\u00020\u0003X\u0096\u0084\b¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/cccis/cccone/views/vinScan/VinScanProcessorError$ConvertedAssignmentWorkfileLoadFailed;", "Lcom/cccis/cccone/views/vinScan/VinScanProcessorError;", "message", "", "innerError", "", "<init>", "(Ljava/lang/String;Ljava/lang/Throwable;)V", "getMessage", "()Ljava/lang/String;", "getInnerError", "()Ljava/lang/Throwable;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class ConvertedAssignmentWorkfileLoadFailed extends VinScanProcessorError {
        public static final int $stable = 8;
        private final Throwable innerError;
        private final String message;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ConvertedAssignmentWorkfileLoadFailed(String message, Throwable innerError) {
            super(message, innerError, null);
            Intrinsics.checkNotNullParameter(message, "message");
            Intrinsics.checkNotNullParameter(innerError, "innerError");
            this.message = message;
            this.innerError = innerError;
        }

        @Override // com.cccis.cccone.views.vinScan.VinScanProcessorError, java.lang.Throwable
        public String getMessage() {
            return this.message;
        }

        @Override // com.cccis.cccone.views.vinScan.VinScanProcessorError
        public Throwable getInnerError() {
            return this.innerError;
        }
    }
}
