package com.cccis.cccone.p002domainobjects.payroll.payChange;

import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ReviewedOtherPayRequest.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u001a\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001BI\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\u0005\u0012\u0006\u0010\n\u001a\u00020\u0005\u0012\u0006\u0010\u000b\u001a\u00020\u0005\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000e\u0010\u000fJ\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0005HÆ\u0003J\t\u0010 \u001a\u00020\bHÆ\u0003J\t\u0010!\u001a\u00020\u0005HÆ\u0003J\t\u0010\"\u001a\u00020\u0005HÆ\u0003J\t\u0010#\u001a\u00020\u0005HÆ\u0003J\u0010\u0010$\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0002\u0010\u001bJ`\u0010%\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\u00052\b\b\u0002\u0010\u000b\u001a\u00020\u00052\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\rHÆ\u0001¢\u0006\u0002\u0010&J\u0014\u0010'\u001a\u00020(2\b\u0010)\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010*\u001a\u00020\rHÖ\u0081\u0004J\n\u0010+\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\t\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0013R\u0011\u0010\n\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0013R\u0011\u0010\u000b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0013R\u0015\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\n\n\u0002\u0010\u001c\u001a\u0004\b\u001a\u0010\u001b¨\u0006,"}, d2 = {"Lcom/cccis/cccone/domainobjects/payroll/payChange/ReviewedOtherPayRequest;", "", "otherPayRequestId", "", "payRequestType", "", "requestActionType", "modifiedDateTime", "Ljava/util/Date;", "reviewComment", "reviewerFirstName", "reviewerLastName", "modifiedByUserId", "", "<init>", "(JLjava/lang/String;Ljava/lang/String;Ljava/util/Date;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)V", "getOtherPayRequestId", "()J", "getPayRequestType", "()Ljava/lang/String;", "getRequestActionType", "getModifiedDateTime", "()Ljava/util/Date;", "getReviewComment", "getReviewerFirstName", "getReviewerLastName", "getModifiedByUserId", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "(JLjava/lang/String;Ljava/lang/String;Ljava/util/Date;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)Lcom/cccis/cccone/domainobjects/payroll/payChange/ReviewedOtherPayRequest;", "equals", "", "other", "hashCode", "toString", "libCCCDomainObjects"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ReviewedOtherPayRequest {
    private final Integer modifiedByUserId;
    private final Date modifiedDateTime;
    private final long otherPayRequestId;
    private final String payRequestType;
    private final String requestActionType;
    private final String reviewComment;
    private final String reviewerFirstName;
    private final String reviewerLastName;

    public static /* synthetic */ ReviewedOtherPayRequest copy$default(ReviewedOtherPayRequest reviewedOtherPayRequest, long j, String str, String str2, Date date, String str3, String str4, String str5, Integer num, int i, Object obj) {
        if ((i & 1) != 0) {
            j = reviewedOtherPayRequest.otherPayRequestId;
        }
        long j2 = j;
        if ((i & 2) != 0) {
            str = reviewedOtherPayRequest.payRequestType;
        }
        String str6 = str;
        if ((i & 4) != 0) {
            str2 = reviewedOtherPayRequest.requestActionType;
        }
        String str7 = str2;
        if ((i & 8) != 0) {
            date = reviewedOtherPayRequest.modifiedDateTime;
        }
        return reviewedOtherPayRequest.copy(j2, str6, str7, date, (i & 16) != 0 ? reviewedOtherPayRequest.reviewComment : str3, (i & 32) != 0 ? reviewedOtherPayRequest.reviewerFirstName : str4, (i & 64) != 0 ? reviewedOtherPayRequest.reviewerLastName : str5, (i & 128) != 0 ? reviewedOtherPayRequest.modifiedByUserId : num);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final long getOtherPayRequestId() {
        return this.otherPayRequestId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getPayRequestType() {
        return this.payRequestType;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getRequestActionType() {
        return this.requestActionType;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Date getModifiedDateTime() {
        return this.modifiedDateTime;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getReviewComment() {
        return this.reviewComment;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getReviewerFirstName() {
        return this.reviewerFirstName;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getReviewerLastName() {
        return this.reviewerLastName;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final Integer getModifiedByUserId() {
        return this.modifiedByUserId;
    }

    public final ReviewedOtherPayRequest copy(long otherPayRequestId, String payRequestType, String requestActionType, Date modifiedDateTime, String reviewComment, String reviewerFirstName, String reviewerLastName, Integer modifiedByUserId) {
        Intrinsics.checkNotNullParameter(payRequestType, "payRequestType");
        Intrinsics.checkNotNullParameter(requestActionType, "requestActionType");
        Intrinsics.checkNotNullParameter(modifiedDateTime, "modifiedDateTime");
        Intrinsics.checkNotNullParameter(reviewComment, "reviewComment");
        Intrinsics.checkNotNullParameter(reviewerFirstName, "reviewerFirstName");
        Intrinsics.checkNotNullParameter(reviewerLastName, "reviewerLastName");
        return new ReviewedOtherPayRequest(otherPayRequestId, payRequestType, requestActionType, modifiedDateTime, reviewComment, reviewerFirstName, reviewerLastName, modifiedByUserId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ReviewedOtherPayRequest)) {
            return false;
        }
        ReviewedOtherPayRequest reviewedOtherPayRequest = (ReviewedOtherPayRequest) other;
        return this.otherPayRequestId == reviewedOtherPayRequest.otherPayRequestId && Intrinsics.areEqual(this.payRequestType, reviewedOtherPayRequest.payRequestType) && Intrinsics.areEqual(this.requestActionType, reviewedOtherPayRequest.requestActionType) && Intrinsics.areEqual(this.modifiedDateTime, reviewedOtherPayRequest.modifiedDateTime) && Intrinsics.areEqual(this.reviewComment, reviewedOtherPayRequest.reviewComment) && Intrinsics.areEqual(this.reviewerFirstName, reviewedOtherPayRequest.reviewerFirstName) && Intrinsics.areEqual(this.reviewerLastName, reviewedOtherPayRequest.reviewerLastName) && Intrinsics.areEqual(this.modifiedByUserId, reviewedOtherPayRequest.modifiedByUserId);
    }

    public int hashCode() {
        int iHashCode = ((((((((((((Long.hashCode(this.otherPayRequestId) * 31) + this.payRequestType.hashCode()) * 31) + this.requestActionType.hashCode()) * 31) + this.modifiedDateTime.hashCode()) * 31) + this.reviewComment.hashCode()) * 31) + this.reviewerFirstName.hashCode()) * 31) + this.reviewerLastName.hashCode()) * 31;
        Integer num = this.modifiedByUserId;
        return iHashCode + (num == null ? 0 : num.hashCode());
    }

    public String toString() {
        return "ReviewedOtherPayRequest(otherPayRequestId=" + this.otherPayRequestId + ", payRequestType=" + this.payRequestType + ", requestActionType=" + this.requestActionType + ", modifiedDateTime=" + this.modifiedDateTime + ", reviewComment=" + this.reviewComment + ", reviewerFirstName=" + this.reviewerFirstName + ", reviewerLastName=" + this.reviewerLastName + ", modifiedByUserId=" + this.modifiedByUserId + ")";
    }

    public ReviewedOtherPayRequest(long j, String payRequestType, String requestActionType, Date modifiedDateTime, String reviewComment, String reviewerFirstName, String reviewerLastName, Integer num) {
        Intrinsics.checkNotNullParameter(payRequestType, "payRequestType");
        Intrinsics.checkNotNullParameter(requestActionType, "requestActionType");
        Intrinsics.checkNotNullParameter(modifiedDateTime, "modifiedDateTime");
        Intrinsics.checkNotNullParameter(reviewComment, "reviewComment");
        Intrinsics.checkNotNullParameter(reviewerFirstName, "reviewerFirstName");
        Intrinsics.checkNotNullParameter(reviewerLastName, "reviewerLastName");
        this.otherPayRequestId = j;
        this.payRequestType = payRequestType;
        this.requestActionType = requestActionType;
        this.modifiedDateTime = modifiedDateTime;
        this.reviewComment = reviewComment;
        this.reviewerFirstName = reviewerFirstName;
        this.reviewerLastName = reviewerLastName;
        this.modifiedByUserId = num;
    }

    public final long getOtherPayRequestId() {
        return this.otherPayRequestId;
    }

    public final String getPayRequestType() {
        return this.payRequestType;
    }

    public final String getRequestActionType() {
        return this.requestActionType;
    }

    public final Date getModifiedDateTime() {
        return this.modifiedDateTime;
    }

    public final String getReviewComment() {
        return this.reviewComment;
    }

    public final String getReviewerFirstName() {
        return this.reviewerFirstName;
    }

    public final String getReviewerLastName() {
        return this.reviewerLastName;
    }

    public final Integer getModifiedByUserId() {
        return this.modifiedByUserId;
    }
}
