package com.cccis.cccone.services.feedback;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SubmitFeedbackService.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J)\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0015\u001a\u00020\u0005HÖ\u0081\u0004J\n\u0010\u0016\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u0017"}, d2 = {"Lcom/cccis/cccone/services/feedback/SubmitFeedbackRequest;", "", "description", "", "userID", "", "email", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getDescription", "()Ljava/lang/String;", "getUserID", "()I", "getEmail", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class SubmitFeedbackRequest {
    public static final int $stable = 0;
    private final String description;
    private final String email;
    private final int userID;

    public static /* synthetic */ SubmitFeedbackRequest copy$default(SubmitFeedbackRequest submitFeedbackRequest, String str, int i, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = submitFeedbackRequest.description;
        }
        if ((i2 & 2) != 0) {
            i = submitFeedbackRequest.userID;
        }
        if ((i2 & 4) != 0) {
            str2 = submitFeedbackRequest.email;
        }
        return submitFeedbackRequest.copy(str, i, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getUserID() {
        return this.userID;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getEmail() {
        return this.email;
    }

    public final SubmitFeedbackRequest copy(String description, int userID, String email) {
        Intrinsics.checkNotNullParameter(description, "description");
        return new SubmitFeedbackRequest(description, userID, email);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SubmitFeedbackRequest)) {
            return false;
        }
        SubmitFeedbackRequest submitFeedbackRequest = (SubmitFeedbackRequest) other;
        return Intrinsics.areEqual(this.description, submitFeedbackRequest.description) && this.userID == submitFeedbackRequest.userID && Intrinsics.areEqual(this.email, submitFeedbackRequest.email);
    }

    public int hashCode() {
        int iHashCode = ((this.description.hashCode() * 31) + Integer.hashCode(this.userID)) * 31;
        String str = this.email;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return "SubmitFeedbackRequest(description=" + this.description + ", userID=" + this.userID + ", email=" + this.email + ")";
    }

    public SubmitFeedbackRequest(String description, int i, String str) {
        Intrinsics.checkNotNullParameter(description, "description");
        this.description = description;
        this.userID = i;
        this.email = str;
    }

    public final String getDescription() {
        return this.description;
    }

    public final String getEmail() {
        return this.email;
    }

    public final int getUserID() {
        return this.userID;
    }
}
