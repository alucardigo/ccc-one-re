package com.cccis.cccone.rfmobilex.fusionai.models;

import com.cccis.cccone.xrfmobile.core.exceptions.IExpectedError;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FusionAIModelLoader.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00060\u0001j\u0002`\u0002:\u0003\t\n\u000bB\u001d\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\b\u0082\u0001\u0003\f\r\u000e¨\u0006\u000f"}, d2 = {"Lcom/cccis/cccone/rfmobilex/fusionai/models/FusionAIModelLoadError;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "message", "", "cause", "", "<init>", "(Ljava/lang/String;Ljava/lang/Throwable;)V", "DownloadFailed", "ZipExtractionFailed", "DecryptionFailed", "Lcom/cccis/cccone/rfmobilex/fusionai/models/FusionAIModelLoadError$DecryptionFailed;", "Lcom/cccis/cccone/rfmobilex/fusionai/models/FusionAIModelLoadError$DownloadFailed;", "Lcom/cccis/cccone/rfmobilex/fusionai/models/FusionAIModelLoadError$ZipExtractionFailed;", "fusionai"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class FusionAIModelLoadError extends Exception {
    public /* synthetic */ FusionAIModelLoadError(String str, Throwable th, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, th);
    }

    /* JADX INFO: compiled from: FusionAIModelLoader.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/cccis/cccone/rfmobilex/fusionai/models/FusionAIModelLoadError$DownloadFailed;", "Lcom/cccis/cccone/rfmobilex/fusionai/models/FusionAIModelLoadError;", "Lcom/cccis/cccone/xrfmobile/core/exceptions/IExpectedError;", "message", "", "cause", "", "<init>", "(Ljava/lang/String;Ljava/lang/Throwable;)V", "fusionai"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class DownloadFailed extends FusionAIModelLoadError implements IExpectedError {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public DownloadFailed(String message, Throwable th) {
            super(message, th, null);
            Intrinsics.checkNotNullParameter(message, "message");
        }

        public /* synthetic */ DownloadFailed(String str, Throwable th, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i & 2) != 0 ? null : th);
        }
    }

    private FusionAIModelLoadError(String str, Throwable th) {
        super(str, th);
    }

    public /* synthetic */ FusionAIModelLoadError(String str, Throwable th, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? null : th, null);
    }

    /* JADX INFO: compiled from: FusionAIModelLoader.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/cccis/cccone/rfmobilex/fusionai/models/FusionAIModelLoadError$ZipExtractionFailed;", "Lcom/cccis/cccone/rfmobilex/fusionai/models/FusionAIModelLoadError;", "message", "", "cause", "", "<init>", "(Ljava/lang/String;Ljava/lang/Throwable;)V", "fusionai"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class ZipExtractionFailed extends FusionAIModelLoadError {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ZipExtractionFailed(String message, Throwable th) {
            super(message, th, null);
            Intrinsics.checkNotNullParameter(message, "message");
        }

        public /* synthetic */ ZipExtractionFailed(String str, Throwable th, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i & 2) != 0 ? null : th);
        }
    }

    /* JADX INFO: compiled from: FusionAIModelLoader.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/cccis/cccone/rfmobilex/fusionai/models/FusionAIModelLoadError$DecryptionFailed;", "Lcom/cccis/cccone/rfmobilex/fusionai/models/FusionAIModelLoadError;", "message", "", "cause", "", "<init>", "(Ljava/lang/String;Ljava/lang/Throwable;)V", "fusionai"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class DecryptionFailed extends FusionAIModelLoadError {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public DecryptionFailed(String message, Throwable th) {
            super(message, th, null);
            Intrinsics.checkNotNullParameter(message, "message");
        }

        public /* synthetic */ DecryptionFailed(String str, Throwable th, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i & 2) != 0 ? null : th);
        }
    }
}
