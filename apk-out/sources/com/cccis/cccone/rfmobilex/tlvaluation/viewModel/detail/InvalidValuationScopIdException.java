package com.cccis.cccone.rfmobilex.tlvaluation.viewModel.detail;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TLValuationDetailViewModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0016\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/cccis/cccone/rfmobilex/tlvaluation/viewModel/detail/InvalidValuationScopIdException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "message", "", "serializedProfile", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getSerializedProfile", "()Ljava/lang/String;", "tlvaluation"}, k = 1, mv = {2, 3, 0}, xi = 48)
public class InvalidValuationScopIdException extends Exception {
    private final String serializedProfile;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InvalidValuationScopIdException(String message, String str) {
        super(message);
        Intrinsics.checkNotNullParameter(message, "message");
        this.serializedProfile = str;
    }

    public final String getSerializedProfile() {
        return this.serializedProfile;
    }
}
