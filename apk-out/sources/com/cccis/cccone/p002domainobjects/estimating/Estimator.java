package com.cccis.cccone.p002domainobjects.estimating;

import io.ktor.http.LinkHeader;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SessionRequestAndResponse.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BO\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\t\u0010\nJ\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003JQ\u0010\u0018\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001c\u001a\u00020\u001dHÖ\u0081\u0004J\n\u0010\u001e\u001a\u00020\u0003HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\fR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\f¨\u0006\u001f"}, d2 = {"Lcom/cccis/cccone/domainobjects/estimating/Estimator;", "", "cccCOMailboxId", "", "userName", "cccOneLicense", "firstName", "lastName", LinkHeader.Parameters.Title, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getCccCOMailboxId", "()Ljava/lang/String;", "getUserName", "getCccOneLicense", "getFirstName", "getLastName", "getTitle", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", "toString", "libCCCDomainObjects"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class Estimator {
    private final String cccCOMailboxId;
    private final String cccOneLicense;
    private final String firstName;
    private final String lastName;
    private final String title;
    private final String userName;

    public Estimator() {
        this(null, null, null, null, null, null, 63, null);
    }

    public static /* synthetic */ Estimator copy$default(Estimator estimator, String str, String str2, String str3, String str4, String str5, String str6, int i, Object obj) {
        if ((i & 1) != 0) {
            str = estimator.cccCOMailboxId;
        }
        if ((i & 2) != 0) {
            str2 = estimator.userName;
        }
        if ((i & 4) != 0) {
            str3 = estimator.cccOneLicense;
        }
        if ((i & 8) != 0) {
            str4 = estimator.firstName;
        }
        if ((i & 16) != 0) {
            str5 = estimator.lastName;
        }
        if ((i & 32) != 0) {
            str6 = estimator.title;
        }
        String str7 = str5;
        String str8 = str6;
        return estimator.copy(str, str2, str3, str4, str7, str8);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getCccCOMailboxId() {
        return this.cccCOMailboxId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getUserName() {
        return this.userName;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getCccOneLicense() {
        return this.cccOneLicense;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getFirstName() {
        return this.firstName;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getLastName() {
        return this.lastName;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    public final Estimator copy(String cccCOMailboxId, String userName, String cccOneLicense, String firstName, String lastName, String title) {
        return new Estimator(cccCOMailboxId, userName, cccOneLicense, firstName, lastName, title);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Estimator)) {
            return false;
        }
        Estimator estimator = (Estimator) other;
        return Intrinsics.areEqual(this.cccCOMailboxId, estimator.cccCOMailboxId) && Intrinsics.areEqual(this.userName, estimator.userName) && Intrinsics.areEqual(this.cccOneLicense, estimator.cccOneLicense) && Intrinsics.areEqual(this.firstName, estimator.firstName) && Intrinsics.areEqual(this.lastName, estimator.lastName) && Intrinsics.areEqual(this.title, estimator.title);
    }

    public int hashCode() {
        String str = this.cccCOMailboxId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.userName;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.cccOneLicense;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.firstName;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.lastName;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.title;
        return iHashCode5 + (str6 != null ? str6.hashCode() : 0);
    }

    public String toString() {
        return "Estimator(cccCOMailboxId=" + this.cccCOMailboxId + ", userName=" + this.userName + ", cccOneLicense=" + this.cccOneLicense + ", firstName=" + this.firstName + ", lastName=" + this.lastName + ", title=" + this.title + ")";
    }

    public Estimator(String str, String str2, String str3, String str4, String str5, String str6) {
        this.cccCOMailboxId = str;
        this.userName = str2;
        this.cccOneLicense = str3;
        this.firstName = str4;
        this.lastName = str5;
        this.title = str6;
    }

    public /* synthetic */ Estimator(String str, String str2, String str3, String str4, String str5, String str6, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : str4, (i & 16) != 0 ? null : str5, (i & 32) != 0 ? null : str6);
    }

    public final String getCccCOMailboxId() {
        return this.cccCOMailboxId;
    }

    public final String getUserName() {
        return this.userName;
    }

    public final String getCccOneLicense() {
        return this.cccOneLicense;
    }

    public final String getFirstName() {
        return this.firstName;
    }

    public final String getLastName() {
        return this.lastName;
    }

    public final String getTitle() {
        return this.title;
    }
}
