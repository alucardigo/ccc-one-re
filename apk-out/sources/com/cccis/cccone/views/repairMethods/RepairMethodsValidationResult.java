package com.cccis.cccone.views.repairMethods;

import kotlin.Metadata;

/* JADX INFO: compiled from: RepairMethodsValidator.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0007R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/cccis/cccone/views/repairMethods/RepairMethodsValidationResult;", "", "isMakeSupported", "", "isYearSupported", "<init>", "(ZZ)V", "()Z", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class RepairMethodsValidationResult {
    public static final int $stable = 0;
    private final boolean isMakeSupported;
    private final boolean isYearSupported;

    public RepairMethodsValidationResult(boolean z, boolean z2) {
        this.isMakeSupported = z;
        this.isYearSupported = z2;
    }

    /* JADX INFO: renamed from: isMakeSupported, reason: from getter */
    public final boolean getIsMakeSupported() {
        return this.isMakeSupported;
    }

    /* JADX INFO: renamed from: isYearSupported, reason: from getter */
    public final boolean getIsYearSupported() {
        return this.isYearSupported;
    }
}
