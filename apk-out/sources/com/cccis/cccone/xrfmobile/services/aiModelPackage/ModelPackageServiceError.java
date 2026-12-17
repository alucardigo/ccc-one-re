package com.cccis.cccone.xrfmobile.services.aiModelPackage;

import com.cccis.cccone.xrfmobile.core.exceptions.CCCException;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ModelPackageService.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\b\t\nB\u001d\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007\u0082\u0001\u0003\u000b\f\r¨\u0006\u000e"}, d2 = {"Lcom/cccis/cccone/xrfmobile/services/aiModelPackage/ModelPackageServiceError;", "Lcom/cccis/cccone/xrfmobile/core/exceptions/CCCException;", "message", "", "innerEx", "", "<init>", "(Ljava/lang/String;Ljava/lang/Throwable;)V", "GenericError", "DecryptionFailed", "WriteModelBytesFailed", "Lcom/cccis/cccone/xrfmobile/services/aiModelPackage/ModelPackageServiceError$DecryptionFailed;", "Lcom/cccis/cccone/xrfmobile/services/aiModelPackage/ModelPackageServiceError$GenericError;", "Lcom/cccis/cccone/xrfmobile/services/aiModelPackage/ModelPackageServiceError$WriteModelBytesFailed;", "services"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class ModelPackageServiceError extends CCCException {
    public /* synthetic */ ModelPackageServiceError(String str, Throwable th, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, th);
    }

    /* JADX INFO: compiled from: ModelPackageService.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/cccis/cccone/xrfmobile/services/aiModelPackage/ModelPackageServiceError$GenericError;", "Lcom/cccis/cccone/xrfmobile/services/aiModelPackage/ModelPackageServiceError;", "message", "", "innerEx", "", "<init>", "(Ljava/lang/String;Ljava/lang/Throwable;)V", "services"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class GenericError extends ModelPackageServiceError {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public GenericError(String message, Throwable th) {
            super(message, th, null);
            Intrinsics.checkNotNullParameter(message, "message");
        }

        public /* synthetic */ GenericError(String str, Throwable th, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i & 2) != 0 ? null : th);
        }
    }

    private ModelPackageServiceError(String str, Throwable th) {
        super(str, th);
    }

    public /* synthetic */ ModelPackageServiceError(String str, Throwable th, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? null : th, null);
    }

    /* JADX INFO: compiled from: ModelPackageService.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/cccis/cccone/xrfmobile/services/aiModelPackage/ModelPackageServiceError$DecryptionFailed;", "Lcom/cccis/cccone/xrfmobile/services/aiModelPackage/ModelPackageServiceError;", "message", "", "innerEx", "", "<init>", "(Ljava/lang/String;Ljava/lang/Throwable;)V", "services"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class DecryptionFailed extends ModelPackageServiceError {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public DecryptionFailed(String message, Throwable th) {
            super(message, th, null);
            Intrinsics.checkNotNullParameter(message, "message");
        }

        public /* synthetic */ DecryptionFailed(String str, Throwable th, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i & 2) != 0 ? null : th);
        }
    }

    /* JADX INFO: compiled from: ModelPackageService.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/cccis/cccone/xrfmobile/services/aiModelPackage/ModelPackageServiceError$WriteModelBytesFailed;", "Lcom/cccis/cccone/xrfmobile/services/aiModelPackage/ModelPackageServiceError;", "message", "", "innerEx", "", "<init>", "(Ljava/lang/String;Ljava/lang/Throwable;)V", "services"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class WriteModelBytesFailed extends ModelPackageServiceError {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public WriteModelBytesFailed(String message, Throwable th) {
            super(message, th, null);
            Intrinsics.checkNotNullParameter(message, "message");
        }

        public /* synthetic */ WriteModelBytesFailed(String str, Throwable th, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i & 2) != 0 ? null : th);
        }
    }
}
