package com.cccis.cccone.services.workfile;

import com.cccis.cccone.app.async.ResultXor;
import com.cccis.cccone.p002domainobjects.Parts;
import com.google.firebase.messaging.Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: IWorkfileService.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0002HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J!\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0016HÖ\u0081\u0004R\u0016\u0010\u0003\u001a\u0004\u0018\u00010\u0002X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0017"}, d2 = {"Lcom/cccis/cccone/services/workfile/PartsResult;", "Lcom/cccis/cccone/app/async/ResultXor;", "Lcom/cccis/cccone/domainobjects/Parts;", "result", Constants.IPC_BUNDLE_KEY_SEND_ERROR, "Lcom/cccis/cccone/services/workfile/PartsError;", "<init>", "(Lcom/cccis/cccone/domainobjects/Parts;Lcom/cccis/cccone/services/workfile/PartsError;)V", "getResult", "()Lcom/cccis/cccone/domainobjects/Parts;", "getError", "()Lcom/cccis/cccone/services/workfile/PartsError;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class PartsResult extends ResultXor<Parts> {
    public static final int $stable = 8;
    private final PartsError error;
    private final Parts result;

    /* JADX WARN: Multi-variable type inference failed */
    public PartsResult() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ PartsResult copy$default(PartsResult partsResult, Parts parts, PartsError partsError, int i, Object obj) {
        if ((i & 1) != 0) {
            parts = partsResult.result;
        }
        if ((i & 2) != 0) {
            partsError = partsResult.error;
        }
        return partsResult.copy(parts, partsError);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Parts getResult() {
        return this.result;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final PartsError getError() {
        return this.error;
    }

    public final PartsResult copy(Parts result, PartsError error) {
        return new PartsResult(result, error);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PartsResult)) {
            return false;
        }
        PartsResult partsResult = (PartsResult) other;
        return Intrinsics.areEqual(this.result, partsResult.result) && Intrinsics.areEqual(this.error, partsResult.error);
    }

    public int hashCode() {
        Parts parts = this.result;
        int iHashCode = (parts == null ? 0 : parts.hashCode()) * 31;
        PartsError partsError = this.error;
        return iHashCode + (partsError != null ? partsError.hashCode() : 0);
    }

    public String toString() {
        return "PartsResult(result=" + this.result + ", error=" + this.error + ")";
    }

    public /* synthetic */ PartsResult(Parts parts, PartsError partsError, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : parts, (i & 2) != 0 ? null : partsError);
    }

    @Override // com.cccis.cccone.app.async.ResultXor, com.cccis.cccone.app.async.IResult
    public Parts getResult() {
        return this.result;
    }

    @Override // com.cccis.cccone.app.async.ResultXor, com.cccis.cccone.app.async.IResult
    public PartsError getError() {
        return this.error;
    }

    public PartsResult(Parts parts, PartsError partsError) {
        super(parts, partsError);
        this.result = parts;
        this.error = partsError;
    }
}
