package com.cccis.cccone.modules.error.domainObjects;

import com.cccis.framework.core.common.serialization.JsonSerializer;
import com.cccis.framework.core.common.system.Guid;
import java.io.Serializable;
import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ErrorReport.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001d\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u0000 .2\u00020\u0001:\u0001.Bc\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u0012\b\b\u0002\u0010\u000b\u001a\u00020\f\u0012\b\b\u0002\u0010\r\u001a\u00020\f\u0012\b\b\u0002\u0010\u000e\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\t\u0010#\u001a\u00020\nHÆ\u0003J\t\u0010$\u001a\u00020\fHÆ\u0003J\t\u0010%\u001a\u00020\fHÆ\u0003J\t\u0010&\u001a\u00020\fHÆ\u0003Jo\u0010'\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000e\u001a\u00020\fHÆ\u0001J\u0014\u0010(\u001a\u00020\f2\b\u0010)\u001a\u0004\u0018\u00010*HÖ\u0083\u0004J\n\u0010+\u001a\u00020,HÖ\u0081\u0004J\n\u0010-\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0012R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0012R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0012R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0012R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u001aR\u001a\u0010\r\u001a\u00020\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u0011\u0010\u000e\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u001a¨\u0006/"}, d2 = {"Lcom/cccis/cccone/modules/error/domainObjects/ErrorReport;", "Ljava/io/Serializable;", "id", "", "machine", "user", "os", "message", "applicationVersion", "createdDateTime", "Ljava/util/Date;", "isUploadRequired", "", "isDisplayRequired", "isCrash", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Date;ZZZ)V", "getId", "()Ljava/lang/String;", "getMachine", "getUser", "getOs", "getMessage", "getApplicationVersion", "getCreatedDateTime", "()Ljava/util/Date;", "()Z", "setDisplayRequired", "(Z)V", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "equals", "other", "", "hashCode", "", "toString", "Companion", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ErrorReport implements Serializable {
    private final String applicationVersion;
    private final Date createdDateTime;
    private final String id;
    private final boolean isCrash;
    private boolean isDisplayRequired;
    private final boolean isUploadRequired;
    private final String machine;
    private final String message;
    private final String os;
    private final String user;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    public static /* synthetic */ ErrorReport copy$default(ErrorReport errorReport, String str, String str2, String str3, String str4, String str5, String str6, Date date, boolean z, boolean z2, boolean z3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = errorReport.id;
        }
        if ((i & 2) != 0) {
            str2 = errorReport.machine;
        }
        if ((i & 4) != 0) {
            str3 = errorReport.user;
        }
        if ((i & 8) != 0) {
            str4 = errorReport.os;
        }
        if ((i & 16) != 0) {
            str5 = errorReport.message;
        }
        if ((i & 32) != 0) {
            str6 = errorReport.applicationVersion;
        }
        if ((i & 64) != 0) {
            date = errorReport.createdDateTime;
        }
        if ((i & 128) != 0) {
            z = errorReport.isUploadRequired;
        }
        if ((i & 256) != 0) {
            z2 = errorReport.isDisplayRequired;
        }
        if ((i & 512) != 0) {
            z3 = errorReport.isCrash;
        }
        boolean z4 = z2;
        boolean z5 = z3;
        Date date2 = date;
        boolean z6 = z;
        String str7 = str5;
        String str8 = str6;
        return errorReport.copy(str, str2, str3, str4, str7, str8, date2, z6, z4, z5);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final boolean getIsCrash() {
        return this.isCrash;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getMachine() {
        return this.machine;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getUser() {
        return this.user;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getOs() {
        return this.os;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getMessage() {
        return this.message;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getApplicationVersion() {
        return this.applicationVersion;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Date getCreatedDateTime() {
        return this.createdDateTime;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final boolean getIsUploadRequired() {
        return this.isUploadRequired;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final boolean getIsDisplayRequired() {
        return this.isDisplayRequired;
    }

    public final ErrorReport copy(String id, String machine, String user, String os, String message, String applicationVersion, Date createdDateTime, boolean isUploadRequired, boolean isDisplayRequired, boolean isCrash) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(machine, "machine");
        Intrinsics.checkNotNullParameter(os, "os");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(applicationVersion, "applicationVersion");
        Intrinsics.checkNotNullParameter(createdDateTime, "createdDateTime");
        return new ErrorReport(id, machine, user, os, message, applicationVersion, createdDateTime, isUploadRequired, isDisplayRequired, isCrash);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ErrorReport)) {
            return false;
        }
        ErrorReport errorReport = (ErrorReport) other;
        return Intrinsics.areEqual(this.id, errorReport.id) && Intrinsics.areEqual(this.machine, errorReport.machine) && Intrinsics.areEqual(this.user, errorReport.user) && Intrinsics.areEqual(this.os, errorReport.os) && Intrinsics.areEqual(this.message, errorReport.message) && Intrinsics.areEqual(this.applicationVersion, errorReport.applicationVersion) && Intrinsics.areEqual(this.createdDateTime, errorReport.createdDateTime) && this.isUploadRequired == errorReport.isUploadRequired && this.isDisplayRequired == errorReport.isDisplayRequired && this.isCrash == errorReport.isCrash;
    }

    public int hashCode() {
        int iHashCode = ((this.id.hashCode() * 31) + this.machine.hashCode()) * 31;
        String str = this.user;
        return ((((((((((((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.os.hashCode()) * 31) + this.message.hashCode()) * 31) + this.applicationVersion.hashCode()) * 31) + this.createdDateTime.hashCode()) * 31) + Boolean.hashCode(this.isUploadRequired)) * 31) + Boolean.hashCode(this.isDisplayRequired)) * 31) + Boolean.hashCode(this.isCrash);
    }

    public String toString() {
        return "ErrorReport(id=" + this.id + ", machine=" + this.machine + ", user=" + this.user + ", os=" + this.os + ", message=" + this.message + ", applicationVersion=" + this.applicationVersion + ", createdDateTime=" + this.createdDateTime + ", isUploadRequired=" + this.isUploadRequired + ", isDisplayRequired=" + this.isDisplayRequired + ", isCrash=" + this.isCrash + ")";
    }

    public ErrorReport(String id, String machine, String str, String os, String message, String applicationVersion, Date createdDateTime, boolean z, boolean z2, boolean z3) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(machine, "machine");
        Intrinsics.checkNotNullParameter(os, "os");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(applicationVersion, "applicationVersion");
        Intrinsics.checkNotNullParameter(createdDateTime, "createdDateTime");
        this.id = id;
        this.machine = machine;
        this.user = str;
        this.os = os;
        this.message = message;
        this.applicationVersion = applicationVersion;
        this.createdDateTime = createdDateTime;
        this.isUploadRequired = z;
        this.isDisplayRequired = z2;
        this.isCrash = z3;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ ErrorReport(String str, String str2, String str3, String str4, String str5, String str6, Date date, boolean z, boolean z2, boolean z3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 1) != 0) {
            str = Guid.newGuid();
            Intrinsics.checkNotNullExpressionValue(str, "newGuid(...)");
        }
        this(str, str2, str3, str4, str5, str6, (i & 64) != 0 ? new Date() : date, (i & 128) != 0 ? false : z, (i & 256) != 0 ? false : z2, (i & 512) != 0 ? false : z3);
    }

    public final String getId() {
        return this.id;
    }

    public final String getMachine() {
        return this.machine;
    }

    public final String getUser() {
        return this.user;
    }

    public final String getOs() {
        return this.os;
    }

    public final String getMessage() {
        return this.message;
    }

    public final String getApplicationVersion() {
        return this.applicationVersion;
    }

    public final Date getCreatedDateTime() {
        return this.createdDateTime;
    }

    public final boolean isUploadRequired() {
        return this.isUploadRequired;
    }

    public final boolean isDisplayRequired() {
        return this.isDisplayRequired;
    }

    public final void setDisplayRequired(boolean z) {
        this.isDisplayRequired = z;
    }

    public final boolean isCrash() {
        return this.isCrash;
    }

    /* JADX INFO: compiled from: ErrorReport.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/cccis/cccone/modules/error/domainObjects/ErrorReport$Companion;", "", "<init>", "()V", "fromJson", "Lcom/cccis/cccone/modules/error/domainObjects/ErrorReport;", "json", "", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final ErrorReport fromJson(String json) {
            Intrinsics.checkNotNullParameter(json, "json");
            Object objDeserialize = new JsonSerializer().deserialize(json, (Class<Object>) ErrorReport.class);
            Intrinsics.checkNotNull(objDeserialize);
            return (ErrorReport) objDeserialize;
        }
    }
}
