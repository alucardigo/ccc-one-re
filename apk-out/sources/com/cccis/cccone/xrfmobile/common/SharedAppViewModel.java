package com.cccis.cccone.xrfmobile.common;

import com.cccis.cccone.domainObjects.rfcloud.authentication.AuthenticationResponse;
import com.cccis.cccone.domainObjects.rfcloud.repairFacility.RepairFacility;
import com.cccis.cccone.domainObjects.rfcloud.repairer.Repairer;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SharedAppViewModel.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010.\u001a\u00020/2\u0006\u00100\u001a\u00020\u00072\b\u00101\u001a\u0004\u0018\u00010\u001bR\u001e\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\f\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0012\u001a\u00020\u0013¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0016\u001a\u00020\u0017¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\u001a\u001a\u00020\u001b¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\u001e\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0011\u0010!\u001a\u00020\u001b¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u001dR\u0017\u0010#\u001a\b\u0012\u0004\u0012\u00020\u001b0\u000e¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u0011R\u0017\u0010%\u001a\b\u0012\u0004\u0012\u00020\u001b0\u000e¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u0011R\u0011\u0010'\u001a\u00020\u001b¢\u0006\b\n\u0000\u001a\u0004\b(\u0010\u001dR\u0011\u0010)\u001a\u00020*¢\u0006\b\n\u0000\u001a\u0004\b)\u0010+R\u0011\u0010,\u001a\u00020*¢\u0006\b\n\u0000\u001a\u0004\b,\u0010+R\u0010\u0010-\u001a\u0004\u0018\u00010\u001bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u00062"}, d2 = {"Lcom/cccis/cccone/xrfmobile/common/SharedAppViewModel;", "", "authenticationResponse", "Lcom/cccis/cccone/domainObjects/rfcloud/authentication/AuthenticationResponse;", "<init>", "(Lcom/cccis/cccone/domainObjects/rfcloud/authentication/AuthenticationResponse;)V", "selectedRepairFacilityId", "", "getSelectedRepairFacilityId", "()Ljava/lang/Integer;", "setSelectedRepairFacilityId", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "repairFacilities", "", "Lcom/cccis/cccone/domainObjects/rfcloud/repairFacility/RepairFacility;", "getRepairFacilities", "()Ljava/util/List;", "repairer", "Lcom/cccis/cccone/domainObjects/rfcloud/repairer/Repairer;", "getRepairer", "()Lcom/cccis/cccone/domainObjects/rfcloud/repairer/Repairer;", "userId", "", "getUserId", "()J", "userName", "", "getUserName", "()Ljava/lang/String;", "workerID", "getWorkerID", "()I", "sessionKey", "getSessionKey", "featureCodes", "getFeatureCodes", "permissions", "getPermissions", "displayName", "getDisplayName", "isTech", "", "()Z", "isServiceWriter", "defaultLicenseStateCode", "updateSelectedLocation", "", "repairFacilityId", "stateCode", "common"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class SharedAppViewModel {
    private String defaultLicenseStateCode;
    private final String displayName;
    private final List<String> featureCodes;
    private final boolean isServiceWriter;
    private final boolean isTech;
    private final List<String> permissions;
    private final List<RepairFacility> repairFacilities;
    private final Repairer repairer;
    private Integer selectedRepairFacilityId;
    private final String sessionKey;
    private final long userId;
    private final String userName;
    private final int workerID;

    public SharedAppViewModel(AuthenticationResponse authenticationResponse) {
        Object obj;
        Object next;
        String stateCode;
        Intrinsics.checkNotNullParameter(authenticationResponse, "authenticationResponse");
        Iterator<T> it = authenticationResponse.getRepairFacilities().iterator();
        do {
            obj = null;
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!((RepairFacility) next).getIsDefault());
        RepairFacility repairFacility = (RepairFacility) next;
        this.selectedRepairFacilityId = Integer.valueOf(repairFacility != null ? repairFacility.getId() : ((RepairFacility) CollectionsKt.first((List) authenticationResponse.getRepairFacilities())).getId());
        this.repairFacilities = authenticationResponse.getRepairFacilities();
        this.repairer = authenticationResponse.getRepairer();
        this.userId = authenticationResponse.getUserID();
        this.userName = authenticationResponse.getUserName();
        this.workerID = authenticationResponse.getWorkerID();
        this.sessionKey = authenticationResponse.getSessionKey();
        this.featureCodes = authenticationResponse.getFeatureCodes();
        this.permissions = authenticationResponse.getPermissions();
        this.displayName = authenticationResponse.getDisplayName();
        this.isTech = authenticationResponse.getIsTechnician();
        this.isServiceWriter = authenticationResponse.getIsServiceWriter();
        for (Object obj2 : authenticationResponse.getRepairFacilities()) {
            if (((RepairFacility) obj2).getIsDefault()) {
                obj = obj2;
                break;
            }
        }
        RepairFacility repairFacility2 = (RepairFacility) obj;
        this.defaultLicenseStateCode = (repairFacility2 == null || (stateCode = repairFacility2.getStateCode()) == null) ? ((RepairFacility) CollectionsKt.first((List) authenticationResponse.getRepairFacilities())).getStateCode() : stateCode;
    }

    public final Integer getSelectedRepairFacilityId() {
        return this.selectedRepairFacilityId;
    }

    public final void setSelectedRepairFacilityId(Integer num) {
        this.selectedRepairFacilityId = num;
    }

    public final List<RepairFacility> getRepairFacilities() {
        return this.repairFacilities;
    }

    public final Repairer getRepairer() {
        return this.repairer;
    }

    public final long getUserId() {
        return this.userId;
    }

    public final String getUserName() {
        return this.userName;
    }

    public final int getWorkerID() {
        return this.workerID;
    }

    public final String getSessionKey() {
        return this.sessionKey;
    }

    public final List<String> getFeatureCodes() {
        return this.featureCodes;
    }

    public final List<String> getPermissions() {
        return this.permissions;
    }

    public final String getDisplayName() {
        return this.displayName;
    }

    /* JADX INFO: renamed from: isTech, reason: from getter */
    public final boolean getIsTech() {
        return this.isTech;
    }

    /* JADX INFO: renamed from: isServiceWriter, reason: from getter */
    public final boolean getIsServiceWriter() {
        return this.isServiceWriter;
    }

    public final void updateSelectedLocation(int repairFacilityId, String stateCode) {
        this.selectedRepairFacilityId = Integer.valueOf(repairFacilityId);
        this.defaultLicenseStateCode = stateCode;
    }
}
