package com.cccis.cccone.p002domainobjects.vehicle;

import com.google.firebase.messaging.Constants;
import kotlin.Metadata;

/* JADX INFO: compiled from: BuildSheetMetaData.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\t\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\u000bR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\r¨\u0006\u000f"}, d2 = {"Lcom/cccis/cccone/domainobjects/vehicle/BuildSheetMetaData;", "", "wasBuildSheetUsed", "", "isConfidenceHigh", Constants.IPC_BUNDLE_KEY_SEND_ERROR, "", "errorCode", "<init>", "(ZZLjava/lang/String;Ljava/lang/String;)V", "getWasBuildSheetUsed", "()Z", "getError", "()Ljava/lang/String;", "getErrorCode", "libCCCDomainObjects"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class BuildSheetMetaData {
    private final String error;
    private final String errorCode;
    private final boolean isConfidenceHigh;
    private final boolean wasBuildSheetUsed;

    public BuildSheetMetaData(boolean z, boolean z2, String str, String str2) {
        this.wasBuildSheetUsed = z;
        this.isConfidenceHigh = z2;
        this.error = str;
        this.errorCode = str2;
    }

    public final boolean getWasBuildSheetUsed() {
        return this.wasBuildSheetUsed;
    }

    /* JADX INFO: renamed from: isConfidenceHigh, reason: from getter */
    public final boolean getIsConfidenceHigh() {
        return this.isConfidenceHigh;
    }

    public final String getError() {
        return this.error;
    }

    public final String getErrorCode() {
        return this.errorCode;
    }
}
