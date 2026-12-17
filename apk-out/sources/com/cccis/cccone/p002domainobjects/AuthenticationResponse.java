package com.cccis.cccone.p002domainobjects;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public final class AuthenticationResponse implements Serializable {
    private static final long serialVersionUID = 6173350289361271770L;
    public boolean isContractor;
    public boolean isServiceWriter;
    public boolean isTechnician;
    public int payrollRepairFacilityID;
    public String serverErrorCode;
    public AuthenticationErrorSource serverErrorSource;
    public long userID;
    public String workerAttachmentGuid;
    public int workerID;
    public Repairer repairer = new Repairer();
    public List<RepairFacility> repairFacilities = new ArrayList();
    public List<String> featureCodes = new ArrayList();
    public List<Integer> roleIDs = new ArrayList();
    public String firstName = "";
    public String lastName = "";
    public String displayName = "";
    public List<String> permissions = new ArrayList();
    public List<Integer> permissionIDs = new ArrayList();
    public List<Integer> techPermissionIDs = new ArrayList();
    public List<Integer> featureIDs = new ArrayList();
    public String sessionKey = "";
    public String userName = "";
    public Date createDateTime = new Date();
}
