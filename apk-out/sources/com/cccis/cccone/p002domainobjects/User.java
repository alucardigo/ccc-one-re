package com.cccis.cccone.p002domainobjects;

import androidx.autofill.HintConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: User.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b/\b\u0086\b\u0018\u0000 A2\u00020\u0001:\u0001AB\u0091\u0001\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\r\u0012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\r\u0012\u0006\u0010\u000f\u001a\u00020\u0005\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\u0006\u0010\u0012\u001a\u00020\u0013\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u0012\u0006\u0010\u0015\u001a\u00020\u0013\u0012\u0006\u0010\u0016\u001a\u00020\u0013¢\u0006\u0004\b\u0017\u0010\u0018J\u000e\u0010+\u001a\u00020\u00132\u0006\u0010,\u001a\u00020\u0005J\t\u0010-\u001a\u00020\u0003HÆ\u0003J\t\u0010.\u001a\u00020\u0005HÆ\u0003J\t\u0010/\u001a\u00020\u0005HÆ\u0003J\t\u00100\u001a\u00020\u0005HÆ\u0003J\t\u00101\u001a\u00020\u0005HÆ\u0003J\t\u00102\u001a\u00020\nHÆ\u0003J\t\u00103\u001a\u00020\nHÆ\u0003J\u000f\u00104\u001a\b\u0012\u0004\u0012\u00020\u00050\rHÆ\u0003J\u000f\u00105\u001a\b\u0012\u0004\u0012\u00020\u00050\rHÆ\u0003J\t\u00106\u001a\u00020\u0005HÆ\u0003J\t\u00107\u001a\u00020\u0011HÆ\u0003J\t\u00108\u001a\u00020\u0013HÆ\u0003J\t\u00109\u001a\u00020\u0013HÆ\u0003J\t\u0010:\u001a\u00020\u0013HÆ\u0003J\t\u0010;\u001a\u00020\u0013HÆ\u0003J«\u0001\u0010<\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\n2\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\r2\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\r2\b\b\u0002\u0010\u000f\u001a\u00020\u00052\b\b\u0002\u0010\u0010\u001a\u00020\u00112\b\b\u0002\u0010\u0012\u001a\u00020\u00132\b\b\u0002\u0010\u0014\u001a\u00020\u00132\b\b\u0002\u0010\u0015\u001a\u00020\u00132\b\b\u0002\u0010\u0016\u001a\u00020\u0013HÆ\u0001J\u0014\u0010=\u001a\u00020\u00132\b\u0010>\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010?\u001a\u00020\nHÖ\u0081\u0004J\n\u0010@\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001cR\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001cR\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001cR\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0011\u0010\u000b\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010!R\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\r¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0017\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\r¢\u0006\b\n\u0000\u001a\u0004\b%\u0010$R\u0011\u0010\u000f\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u001cR\u0011\u0010\u0010\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b'\u0010(R\u0011\u0010\u0012\u001a\u00020\u0013¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010)R\u0011\u0010\u0014\u001a\u00020\u0013¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010)R\u0011\u0010\u0015\u001a\u00020\u0013¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010)R\u0011\u0010\u0016\u001a\u00020\u0013¢\u0006\b\n\u0000\u001a\u0004\b*\u0010)¨\u0006B"}, d2 = {"Lcom/cccis/cccone/domainobjects/User;", "", "userID", "", HintConstants.AUTOFILL_HINT_USERNAME, "", "firstName", "lastName", "displayName", "workerID", "", "payrollRepairFacilityID", "featureCodes", "", "permissions", "sessionKey", "repairer", "Lcom/cccis/cccone/domainobjects/Repairer;", "isUserTechnician", "", "isUserServiceWriter", "isUserContractor", "hasChecklistFeature", "<init>", "(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IILjava/util/List;Ljava/util/List;Ljava/lang/String;Lcom/cccis/cccone/domainobjects/Repairer;ZZZZ)V", "getUserID", "()J", "getUsername", "()Ljava/lang/String;", "getFirstName", "getLastName", "getDisplayName", "getWorkerID", "()I", "getPayrollRepairFacilityID", "getFeatureCodes", "()Ljava/util/List;", "getPermissions", "getSessionKey", "getRepairer", "()Lcom/cccis/cccone/domainobjects/Repairer;", "()Z", "getHasChecklistFeature", "hasPermission", "permission", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "copy", "equals", "other", "hashCode", "toString", "Companion", "libCCCDomainObjects"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class User {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String displayName;
    private final List<String> featureCodes;
    private final String firstName;
    private final boolean hasChecklistFeature;
    private final boolean isUserContractor;
    private final boolean isUserServiceWriter;
    private final boolean isUserTechnician;
    private final String lastName;
    private final int payrollRepairFacilityID;
    private final List<String> permissions;
    private final Repairer repairer;
    private final String sessionKey;
    private final long userID;
    private final String username;
    private final int workerID;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ User copy$default(User user, long j, String str, String str2, String str3, String str4, int i, int i2, List list, List list2, String str5, Repairer repairer, boolean z, boolean z2, boolean z3, boolean z4, int i3, Object obj) {
        long j2 = (i3 & 1) != 0 ? user.userID : j;
        return user.copy(j2, (i3 & 2) != 0 ? user.username : str, (i3 & 4) != 0 ? user.firstName : str2, (i3 & 8) != 0 ? user.lastName : str3, (i3 & 16) != 0 ? user.displayName : str4, (i3 & 32) != 0 ? user.workerID : i, (i3 & 64) != 0 ? user.payrollRepairFacilityID : i2, (i3 & 128) != 0 ? user.featureCodes : list, (i3 & 256) != 0 ? user.permissions : list2, (i3 & 512) != 0 ? user.sessionKey : str5, (i3 & 1024) != 0 ? user.repairer : repairer, (i3 & 2048) != 0 ? user.isUserTechnician : z, (i3 & 4096) != 0 ? user.isUserServiceWriter : z2, (i3 & 8192) != 0 ? user.isUserContractor : z3, (i3 & 16384) != 0 ? user.hasChecklistFeature : z4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final long getUserID() {
        return this.userID;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getSessionKey() {
        return this.sessionKey;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final Repairer getRepairer() {
        return this.repairer;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final boolean getIsUserTechnician() {
        return this.isUserTechnician;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final boolean getIsUserServiceWriter() {
        return this.isUserServiceWriter;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final boolean getIsUserContractor() {
        return this.isUserContractor;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final boolean getHasChecklistFeature() {
        return this.hasChecklistFeature;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getUsername() {
        return this.username;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getFirstName() {
        return this.firstName;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getLastName() {
        return this.lastName;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getDisplayName() {
        return this.displayName;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getWorkerID() {
        return this.workerID;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final int getPayrollRepairFacilityID() {
        return this.payrollRepairFacilityID;
    }

    public final List<String> component8() {
        return this.featureCodes;
    }

    public final List<String> component9() {
        return this.permissions;
    }

    public final User copy(long userID, String username, String firstName, String lastName, String displayName, int workerID, int payrollRepairFacilityID, List<String> featureCodes, List<String> permissions, String sessionKey, Repairer repairer, boolean isUserTechnician, boolean isUserServiceWriter, boolean isUserContractor, boolean hasChecklistFeature) {
        Intrinsics.checkNotNullParameter(username, "username");
        Intrinsics.checkNotNullParameter(firstName, "firstName");
        Intrinsics.checkNotNullParameter(lastName, "lastName");
        Intrinsics.checkNotNullParameter(displayName, "displayName");
        Intrinsics.checkNotNullParameter(featureCodes, "featureCodes");
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        Intrinsics.checkNotNullParameter(sessionKey, "sessionKey");
        Intrinsics.checkNotNullParameter(repairer, "repairer");
        return new User(userID, username, firstName, lastName, displayName, workerID, payrollRepairFacilityID, featureCodes, permissions, sessionKey, repairer, isUserTechnician, isUserServiceWriter, isUserContractor, hasChecklistFeature);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof User)) {
            return false;
        }
        User user = (User) other;
        return this.userID == user.userID && Intrinsics.areEqual(this.username, user.username) && Intrinsics.areEqual(this.firstName, user.firstName) && Intrinsics.areEqual(this.lastName, user.lastName) && Intrinsics.areEqual(this.displayName, user.displayName) && this.workerID == user.workerID && this.payrollRepairFacilityID == user.payrollRepairFacilityID && Intrinsics.areEqual(this.featureCodes, user.featureCodes) && Intrinsics.areEqual(this.permissions, user.permissions) && Intrinsics.areEqual(this.sessionKey, user.sessionKey) && Intrinsics.areEqual(this.repairer, user.repairer) && this.isUserTechnician == user.isUserTechnician && this.isUserServiceWriter == user.isUserServiceWriter && this.isUserContractor == user.isUserContractor && this.hasChecklistFeature == user.hasChecklistFeature;
    }

    public int hashCode() {
        return (((((((((((((((((((((((((((Long.hashCode(this.userID) * 31) + this.username.hashCode()) * 31) + this.firstName.hashCode()) * 31) + this.lastName.hashCode()) * 31) + this.displayName.hashCode()) * 31) + Integer.hashCode(this.workerID)) * 31) + Integer.hashCode(this.payrollRepairFacilityID)) * 31) + this.featureCodes.hashCode()) * 31) + this.permissions.hashCode()) * 31) + this.sessionKey.hashCode()) * 31) + this.repairer.hashCode()) * 31) + Boolean.hashCode(this.isUserTechnician)) * 31) + Boolean.hashCode(this.isUserServiceWriter)) * 31) + Boolean.hashCode(this.isUserContractor)) * 31) + Boolean.hashCode(this.hasChecklistFeature);
    }

    public String toString() {
        return "User(userID=" + this.userID + ", username=" + this.username + ", firstName=" + this.firstName + ", lastName=" + this.lastName + ", displayName=" + this.displayName + ", workerID=" + this.workerID + ", payrollRepairFacilityID=" + this.payrollRepairFacilityID + ", featureCodes=" + this.featureCodes + ", permissions=" + this.permissions + ", sessionKey=" + this.sessionKey + ", repairer=" + this.repairer + ", isUserTechnician=" + this.isUserTechnician + ", isUserServiceWriter=" + this.isUserServiceWriter + ", isUserContractor=" + this.isUserContractor + ", hasChecklistFeature=" + this.hasChecklistFeature + ")";
    }

    public User(long j, String username, String firstName, String lastName, String displayName, int i, int i2, List<String> featureCodes, List<String> permissions, String sessionKey, Repairer repairer, boolean z, boolean z2, boolean z3, boolean z4) {
        Intrinsics.checkNotNullParameter(username, "username");
        Intrinsics.checkNotNullParameter(firstName, "firstName");
        Intrinsics.checkNotNullParameter(lastName, "lastName");
        Intrinsics.checkNotNullParameter(displayName, "displayName");
        Intrinsics.checkNotNullParameter(featureCodes, "featureCodes");
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        Intrinsics.checkNotNullParameter(sessionKey, "sessionKey");
        Intrinsics.checkNotNullParameter(repairer, "repairer");
        this.userID = j;
        this.username = username;
        this.firstName = firstName;
        this.lastName = lastName;
        this.displayName = displayName;
        this.workerID = i;
        this.payrollRepairFacilityID = i2;
        this.featureCodes = featureCodes;
        this.permissions = permissions;
        this.sessionKey = sessionKey;
        this.repairer = repairer;
        this.isUserTechnician = z;
        this.isUserServiceWriter = z2;
        this.isUserContractor = z3;
        this.hasChecklistFeature = z4;
    }

    public /* synthetic */ User(long j, String str, String str2, String str3, String str4, int i, int i2, List list, List list2, String str5, Repairer repairer, boolean z, boolean z2, boolean z3, boolean z4, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? 0L : j, str, str2, str3, str4, (i3 & 32) != 0 ? 0 : i, (i3 & 64) != 0 ? 0 : i2, list, list2, str5, repairer, z, z2, z3, z4);
    }

    public final long getUserID() {
        return this.userID;
    }

    public final String getUsername() {
        return this.username;
    }

    public final String getFirstName() {
        return this.firstName;
    }

    public final String getLastName() {
        return this.lastName;
    }

    public final String getDisplayName() {
        return this.displayName;
    }

    public final int getWorkerID() {
        return this.workerID;
    }

    public final int getPayrollRepairFacilityID() {
        return this.payrollRepairFacilityID;
    }

    public final List<String> getFeatureCodes() {
        return this.featureCodes;
    }

    public final List<String> getPermissions() {
        return this.permissions;
    }

    public final String getSessionKey() {
        return this.sessionKey;
    }

    public final Repairer getRepairer() {
        return this.repairer;
    }

    public final boolean isUserTechnician() {
        return this.isUserTechnician;
    }

    public final boolean isUserServiceWriter() {
        return this.isUserServiceWriter;
    }

    public final boolean isUserContractor() {
        return this.isUserContractor;
    }

    public final boolean getHasChecklistFeature() {
        return this.hasChecklistFeature;
    }

    public final boolean hasPermission(String permission) {
        Intrinsics.checkNotNullParameter(permission, "permission");
        if (this.isUserTechnician && this.permissions.isEmpty()) {
            return true;
        }
        return this.permissions.contains(permission);
    }

    /* JADX INFO: compiled from: User.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/cccis/cccone/domainobjects/User$Companion;", "", "<init>", "()V", "create", "Lcom/cccis/cccone/domainobjects/User;", "authenticationResponse", "Lcom/cccis/cccone/domainobjects/AuthenticationResponse;", "libCCCDomainObjects"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final User create(AuthenticationResponse authenticationResponse) {
            Intrinsics.checkNotNullParameter(authenticationResponse, "authenticationResponse");
            long j = authenticationResponse.userID;
            String userName = authenticationResponse.userName;
            Intrinsics.checkNotNullExpressionValue(userName, "userName");
            String firstName = authenticationResponse.firstName;
            Intrinsics.checkNotNullExpressionValue(firstName, "firstName");
            String lastName = authenticationResponse.lastName;
            Intrinsics.checkNotNullExpressionValue(lastName, "lastName");
            String displayName = authenticationResponse.displayName;
            Intrinsics.checkNotNullExpressionValue(displayName, "displayName");
            List<String> featureCodes = authenticationResponse.featureCodes;
            Intrinsics.checkNotNullExpressionValue(featureCodes, "featureCodes");
            List<String> permissions = authenticationResponse.permissions;
            Intrinsics.checkNotNullExpressionValue(permissions, "permissions");
            int i = authenticationResponse.payrollRepairFacilityID;
            int i2 = authenticationResponse.workerID;
            String sessionKey = authenticationResponse.sessionKey;
            Intrinsics.checkNotNullExpressionValue(sessionKey, "sessionKey");
            Repairer repairer = authenticationResponse.repairer;
            Intrinsics.checkNotNullExpressionValue(repairer, "repairer");
            return new User(j, userName, firstName, lastName, displayName, i2, i, featureCodes, permissions, sessionKey, repairer, authenticationResponse.isTechnician, authenticationResponse.isServiceWriter, authenticationResponse.isContractor, authenticationResponse.featureCodes.contains(FeatureCodes.Checklist));
        }
    }
}
