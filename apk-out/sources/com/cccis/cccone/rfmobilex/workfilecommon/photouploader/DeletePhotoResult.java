package com.cccis.cccone.rfmobilex.workfilecommon.photouploader;

import com.cccis.cccone.onecore.domainObjects.attachment.AttachmentHeader;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.messaging.Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import sdk.pendo.io.network.responses.AuthTokenErrorResponse;

/* JADX INFO: compiled from: DeletePhotoResult.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\nHÆ\u0003JA\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\nHÆ\u0001J\u0014\u0010\u001c\u001a\u00020\u00052\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001e\u001a\u00020\u001fHÖ\u0081\u0004J\n\u0010 \u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000eR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015¨\u0006!"}, d2 = {"Lcom/cccis/cccone/rfmobilex/workfilecommon/photouploader/DeletePhotoResult;", "", "guid", "", FirebaseAnalytics.Param.SUCCESS, "", AuthTokenErrorResponse.AUTHTOKEN_ERROR_MESSAGE, Constants.IPC_BUNDLE_KEY_SEND_ERROR, "", "newPrimaryAttachment", "Lcom/cccis/cccone/onecore/domainObjects/attachment/AttachmentHeader;", "<init>", "(Ljava/lang/String;ZLjava/lang/String;Ljava/lang/Throwable;Lcom/cccis/cccone/onecore/domainObjects/attachment/AttachmentHeader;)V", "getGuid", "()Ljava/lang/String;", "getSuccess", "()Z", "getErrorMessage", "getError", "()Ljava/lang/Throwable;", "getNewPrimaryAttachment", "()Lcom/cccis/cccone/onecore/domainObjects/attachment/AttachmentHeader;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "", "toString", "workfileCommon"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class DeletePhotoResult {
    private final Throwable error;
    private final String errorMessage;
    private final String guid;
    private final AttachmentHeader newPrimaryAttachment;
    private final boolean success;

    public static /* synthetic */ DeletePhotoResult copy$default(DeletePhotoResult deletePhotoResult, String str, boolean z, String str2, Throwable th, AttachmentHeader attachmentHeader, int i, Object obj) {
        if ((i & 1) != 0) {
            str = deletePhotoResult.guid;
        }
        if ((i & 2) != 0) {
            z = deletePhotoResult.success;
        }
        if ((i & 4) != 0) {
            str2 = deletePhotoResult.errorMessage;
        }
        if ((i & 8) != 0) {
            th = deletePhotoResult.error;
        }
        if ((i & 16) != 0) {
            attachmentHeader = deletePhotoResult.newPrimaryAttachment;
        }
        AttachmentHeader attachmentHeader2 = attachmentHeader;
        String str3 = str2;
        return deletePhotoResult.copy(str, z, str3, th, attachmentHeader2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getGuid() {
        return this.guid;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getSuccess() {
        return this.success;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getErrorMessage() {
        return this.errorMessage;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Throwable getError() {
        return this.error;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final AttachmentHeader getNewPrimaryAttachment() {
        return this.newPrimaryAttachment;
    }

    public final DeletePhotoResult copy(String guid, boolean success, String errorMessage, Throwable error, AttachmentHeader newPrimaryAttachment) {
        Intrinsics.checkNotNullParameter(guid, "guid");
        return new DeletePhotoResult(guid, success, errorMessage, error, newPrimaryAttachment);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DeletePhotoResult)) {
            return false;
        }
        DeletePhotoResult deletePhotoResult = (DeletePhotoResult) other;
        return Intrinsics.areEqual(this.guid, deletePhotoResult.guid) && this.success == deletePhotoResult.success && Intrinsics.areEqual(this.errorMessage, deletePhotoResult.errorMessage) && Intrinsics.areEqual(this.error, deletePhotoResult.error) && Intrinsics.areEqual(this.newPrimaryAttachment, deletePhotoResult.newPrimaryAttachment);
    }

    public int hashCode() {
        int iHashCode = ((this.guid.hashCode() * 31) + Boolean.hashCode(this.success)) * 31;
        String str = this.errorMessage;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Throwable th = this.error;
        int iHashCode3 = (iHashCode2 + (th == null ? 0 : th.hashCode())) * 31;
        AttachmentHeader attachmentHeader = this.newPrimaryAttachment;
        return iHashCode3 + (attachmentHeader != null ? attachmentHeader.hashCode() : 0);
    }

    public String toString() {
        return "DeletePhotoResult(guid=" + this.guid + ", success=" + this.success + ", errorMessage=" + this.errorMessage + ", error=" + this.error + ", newPrimaryAttachment=" + this.newPrimaryAttachment + ")";
    }

    public DeletePhotoResult(String guid, boolean z, String str, Throwable th, AttachmentHeader attachmentHeader) {
        Intrinsics.checkNotNullParameter(guid, "guid");
        this.guid = guid;
        this.success = z;
        this.errorMessage = str;
        this.error = th;
        this.newPrimaryAttachment = attachmentHeader;
    }

    public /* synthetic */ DeletePhotoResult(String str, boolean z, String str2, Throwable th, AttachmentHeader attachmentHeader, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, z, str2, (i & 8) != 0 ? null : th, (i & 16) != 0 ? null : attachmentHeader);
    }

    public final String getGuid() {
        return this.guid;
    }

    public final boolean getSuccess() {
        return this.success;
    }

    public final String getErrorMessage() {
        return this.errorMessage;
    }

    public final Throwable getError() {
        return this.error;
    }

    public final AttachmentHeader getNewPrimaryAttachment() {
        return this.newPrimaryAttachment;
    }
}
