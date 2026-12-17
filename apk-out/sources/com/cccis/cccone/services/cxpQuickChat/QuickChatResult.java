package com.cccis.cccone.services.cxpQuickChat;

import com.cccis.cccone.app.async.ResultXor;
import com.cccis.cccone.services.workfile.QuickChatError;
import com.google.firebase.messaging.Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CxpQuickChatService.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0002HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J!\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0002HÖ\u0081\u0004R\u0016\u0010\u0003\u001a\u0004\u0018\u00010\u0002X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/cccis/cccone/services/cxpQuickChat/QuickChatResult;", "Lcom/cccis/cccone/app/async/ResultXor;", "", "result", Constants.IPC_BUNDLE_KEY_SEND_ERROR, "Lcom/cccis/cccone/services/workfile/QuickChatError;", "<init>", "(Ljava/lang/String;Lcom/cccis/cccone/services/workfile/QuickChatError;)V", "getResult", "()Ljava/lang/String;", "getError", "()Lcom/cccis/cccone/services/workfile/QuickChatError;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class QuickChatResult extends ResultXor<String> {
    public static final int $stable = 8;
    private final QuickChatError error;
    private final String result;

    /* JADX WARN: Multi-variable type inference failed */
    public QuickChatResult() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ QuickChatResult copy$default(QuickChatResult quickChatResult, String str, QuickChatError quickChatError, int i, Object obj) {
        if ((i & 1) != 0) {
            str = quickChatResult.result;
        }
        if ((i & 2) != 0) {
            quickChatError = quickChatResult.error;
        }
        return quickChatResult.copy(str, quickChatError);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getResult() {
        return this.result;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final QuickChatError getError() {
        return this.error;
    }

    public final QuickChatResult copy(String result, QuickChatError error) {
        return new QuickChatResult(result, error);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof QuickChatResult)) {
            return false;
        }
        QuickChatResult quickChatResult = (QuickChatResult) other;
        return Intrinsics.areEqual(this.result, quickChatResult.result) && Intrinsics.areEqual(this.error, quickChatResult.error);
    }

    public int hashCode() {
        String str = this.result;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        QuickChatError quickChatError = this.error;
        return iHashCode + (quickChatError != null ? quickChatError.hashCode() : 0);
    }

    public String toString() {
        return "QuickChatResult(result=" + this.result + ", error=" + this.error + ")";
    }

    public /* synthetic */ QuickChatResult(String str, QuickChatError quickChatError, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : quickChatError);
    }

    @Override // com.cccis.cccone.app.async.ResultXor, com.cccis.cccone.app.async.IResult
    public String getResult() {
        return this.result;
    }

    @Override // com.cccis.cccone.app.async.ResultXor, com.cccis.cccone.app.async.IResult
    public QuickChatError getError() {
        return this.error;
    }

    public QuickChatResult(String str, QuickChatError quickChatError) {
        super(str, quickChatError);
        this.result = str;
        this.error = quickChatError;
    }
}
