package com.cccis.cccone.app;

import android.content.Context;
import android.text.TextUtils;
import com.cccis.cccone.constants.EventNames;
import com.cccis.cccone.constants.SettingKeys;
import com.cccis.cccone.events.UserReauthenticatedEvent;
import com.cccis.cccone.modules.authentication.AuthenticationResponseProvider;
import com.cccis.cccone.p002domainobjects.AuthenticationResponse;
import com.cccis.cccone.p002domainobjects.FeatureCodes;
import com.cccis.cccone.p002domainobjects.ReferenceDataType;
import com.cccis.cccone.p002domainobjects.RepairFacility;
import com.cccis.cccone.p002domainobjects.RepairFacilityReferenceData;
import com.cccis.cccone.p002domainobjects.Repairer;
import com.cccis.cccone.p002domainobjects.TechUserPermissionCode;
import com.cccis.cccone.p002domainobjects.User;
import com.cccis.cccone.p002domainobjects.authentication.AuthenticationResponse_ExtKt;
import com.cccis.cccone.p002domainobjects.payroll.LaborAccount;
import com.cccis.cccone.p002domainobjects.repairer.RepairerSetting;
import com.cccis.cccone.services.referenceData.ReferenceDataService;
import com.cccis.cccone.views.navigationHub.RepairFacilityViewModel;
import com.cccis.framework.core.android.base.ForApplication;
import com.cccis.framework.core.android.configuration.UserSettingsService;
import com.cccis.framework.core.android.tools.ContractUtils;
import com.cccis.framework.core.common.api.Tracer;
import com.cccis.framework.core.common.collections.CollectionUtil;
import com.cccis.framework.core.common.collections.Predicate;
import com.cccis.framework.core.common.domainObjects.USState;
import com.cccis.framework.core.common.tools.LookupUtility;
import com.squareup.otto.Bus;
import com.squareup.otto.Subscribe;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;

/* JADX INFO: loaded from: classes6.dex */
@UserSessionScope
public class AppViewModel {
    private AuthenticationResponse authenticationResponse;
    private RepairFacilityViewModel defaultRepairFacility;
    private final ReferenceDataService referenceDataService;
    private RepairerSetting repairerSetting;
    private RepairFacilityViewModel selectedRepairFacility;
    private User user;
    private final UserSettingsService userSettingsService;
    private List<RepairFacilityViewModel> repairFacilities = new ArrayList();
    private String defaultLicenseStateCode = "";
    private List<LaborAccount> laborAccounts = new ArrayList();
    private Map<String, String> stateCodeToNameMap = new HashMap();

    @Inject
    public AppViewModel(AuthenticationResponseProvider authenticationResponseProvider, UserSettingsService userSettingsService, ReferenceDataService referenceDataService, @ForApplication Context context, Bus bus) {
        this.authenticationResponse = authenticationResponseProvider.requireAuthenticationResponse();
        this.userSettingsService = userSettingsService;
        this.referenceDataService = referenceDataService;
        this.user = User.INSTANCE.create(this.authenticationResponse);
        bus.register(this);
        initStates(context);
        initializeData();
    }

    protected AppViewModel(AuthenticationResponse authenticationResponse, UserSettingsService userSettingsService, ReferenceDataService referenceDataService, RepairFacilityViewModel repairFacilityViewModel) {
        this.authenticationResponse = authenticationResponse;
        this.userSettingsService = userSettingsService;
        this.referenceDataService = referenceDataService;
        this.selectedRepairFacility = repairFacilityViewModel;
        this.user = User.INSTANCE.create(authenticationResponse);
    }

    private void initStates(Context context) {
        if (context != null) {
            try {
                this.stateCodeToNameMap = USState.getStateCodeToNameMap(LookupUtility.getUSStateList(context));
            } catch (IOException e) {
                Tracer.traceError(e, "could not load USStates list (from json-file)", new Object[0]);
            }
        }
    }

    public void updatedSelectedLocation(int i, String str) {
        updatedSelectedLocation(i);
        if (str != null) {
            this.defaultLicenseStateCode = str;
        }
    }

    private void updatedSelectedLocation(int i) {
        RepairFacilityViewModel repairFacilityViewModelFindRepairFacility = findRepairFacility(i);
        this.selectedRepairFacility = repairFacilityViewModelFindRepairFacility;
        if (repairFacilityViewModelFindRepairFacility == null) {
            this.selectedRepairFacility = this.defaultRepairFacility;
        }
        RepairFacilityViewModel repairFacilityViewModel = this.selectedRepairFacility;
        if (repairFacilityViewModel != null) {
            this.defaultLicenseStateCode = repairFacilityViewModel.stateCode;
        }
    }

    public RepairFacilityViewModel requireDefaultRepairFacility() {
        return (RepairFacilityViewModel) ContractUtils.requireNotNull(this.defaultRepairFacility);
    }

    public RepairFacility getSelectedRepairFacility() {
        RepairFacilityViewModel repairFacilityViewModel = this.selectedRepairFacility;
        if (repairFacilityViewModel != null) {
            return repairFacilityViewModel.toRepairFacility();
        }
        RepairFacilityViewModel repairFacilityViewModel2 = this.defaultRepairFacility;
        if (repairFacilityViewModel2 != null) {
            return repairFacilityViewModel2.toRepairFacility();
        }
        return null;
    }

    public RepairFacility requireSelectedRepairFacility() {
        return (RepairFacility) ContractUtils.requireNotNull(getSelectedRepairFacility());
    }

    public RepairFacilityViewModel getSelectedRepairFacilityViewModel() {
        final RepairFacility selectedRepairFacility = getSelectedRepairFacility();
        if (selectedRepairFacility != null) {
            return (RepairFacilityViewModel) CollectionUtil.single(this.repairFacilities, new Predicate() { // from class: com.cccis.cccone.app.AppViewModel$$ExternalSyntheticLambda0
                @Override // com.cccis.framework.core.common.collections.Predicate
                public final boolean filter(Object obj) {
                    return AppViewModel.lambda$getSelectedRepairFacilityViewModel$0(selectedRepairFacility, (RepairFacilityViewModel) obj);
                }
            });
        }
        return null;
    }

    static /* synthetic */ boolean lambda$getSelectedRepairFacilityViewModel$0(RepairFacility repairFacility, RepairFacilityViewModel repairFacilityViewModel) {
        return repairFacilityViewModel.getId() == repairFacility.id;
    }

    private RepairFacilityViewModel findRepairFacility(final int i) {
        return (RepairFacilityViewModel) CollectionUtil.single(this.repairFacilities, new Predicate() { // from class: com.cccis.cccone.app.AppViewModel$$ExternalSyntheticLambda1
            @Override // com.cccis.framework.core.common.collections.Predicate
            public final boolean filter(Object obj) {
                return AppViewModel.lambda$findRepairFacility$1(i, (RepairFacilityViewModel) obj);
            }
        });
    }

    static /* synthetic */ boolean lambda$findRepairFacility$1(int i, RepairFacilityViewModel repairFacilityViewModel) {
        return repairFacilityViewModel.getId() == i;
    }

    public void updateWithAuthenticationResponse(AuthenticationResponse authenticationResponse) {
        this.authenticationResponse = authenticationResponse;
        reinitializeData();
    }

    private void reinitializeData() {
        initAuthData();
        initializeData();
    }

    private void initAuthData() {
        this.user = User.INSTANCE.create(this.authenticationResponse);
    }

    private void initializeData() {
        initializeFacilities(this.authenticationResponse.repairFacilities);
        updateUsingReferenceData();
        this.defaultRepairFacility = findRepairFacility(AuthenticationResponse_ExtKt.getDefaultRepairFacility(this.authenticationResponse).id);
        Integer num = (Integer) this.userSettingsService.getSetting(SettingKeys.User.SelectedRepairFacilityID);
        if (num == null) {
            this.selectedRepairFacility = this.defaultRepairFacility;
        } else {
            updatedSelectedLocation(num.intValue());
        }
        RepairFacilityViewModel repairFacilityViewModel = this.selectedRepairFacility;
        if (repairFacilityViewModel != null) {
            setupDefaultLocationStateCode(repairFacilityViewModel.getId());
        }
    }

    public void updateUsingReferenceData() {
        List<RepairFacilityReferenceData> listMo10966getItemList = this.referenceDataService.mo10966getItemList(ReferenceDataType.REFERENCE_DATA_TYPE_REPAIR_FACILITIES, true);
        if (listMo10966getItemList.isEmpty()) {
            return;
        }
        updateFacilities(listMo10966getItemList);
    }

    @Subscribe
    public void onUserReauthenticated(UserReauthenticatedEvent userReauthenticatedEvent) {
        updateWithAuthenticationResponse(userReauthenticatedEvent.getAuthenticationResponse());
    }

    private void initializeFacilities(List<RepairFacility> list) {
        ArrayList arrayList = new ArrayList();
        Iterator<RepairFacility> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(new RepairFacilityViewModel(it.next()));
        }
        this.repairFacilities = Collections.unmodifiableList(arrayList);
    }

    private void updateFacilities(List<RepairFacilityReferenceData> list) {
        RepairFacility selectedRepairFacility;
        String str;
        for (RepairFacilityReferenceData repairFacilityReferenceData : list) {
            RepairFacilityViewModel repairFacilityViewModelFindRepairFacility = findRepairFacility(repairFacilityReferenceData.repairFacilityID);
            if (repairFacilityViewModelFindRepairFacility != null) {
                repairFacilityViewModelFindRepairFacility.updateWithReferenceData(repairFacilityReferenceData);
                if (!repairFacilityViewModelFindRepairFacility.stateCode.isEmpty() && (str = this.stateCodeToNameMap.get(repairFacilityViewModelFindRepairFacility.stateCode)) != null) {
                    repairFacilityViewModelFindRepairFacility.stateDisplayName = str;
                }
            }
        }
        if (!TextUtils.isEmpty(this.defaultLicenseStateCode) || (selectedRepairFacility = getSelectedRepairFacility()) == null) {
            return;
        }
        setupDefaultLocationStateCode(selectedRepairFacility.id);
    }

    static /* synthetic */ boolean lambda$setupDefaultLocationStateCode$2(int i, RepairFacilityViewModel repairFacilityViewModel) {
        return repairFacilityViewModel.getId() == i;
    }

    private void setupDefaultLocationStateCode(final int i) {
        RepairFacilityViewModel repairFacilityViewModel = (RepairFacilityViewModel) CollectionUtil.single(this.repairFacilities, new Predicate() { // from class: com.cccis.cccone.app.AppViewModel$$ExternalSyntheticLambda2
            @Override // com.cccis.framework.core.common.collections.Predicate
            public final boolean filter(Object obj) {
                return AppViewModel.lambda$setupDefaultLocationStateCode$2(i, (RepairFacilityViewModel) obj);
            }
        });
        if (repairFacilityViewModel != null) {
            String str = repairFacilityViewModel.stateCode;
            this.defaultLicenseStateCode = str;
            this.userSettingsService.setSetting(SettingKeys.User.SelectedRepairFacilityStateCode, str);
        }
    }

    public EventNames.UserType getCurrentUserType() {
        if (isUserServiceWriter()) {
            return EventNames.UserType.Estimator;
        }
        if (isUserTechnician()) {
            return EventNames.UserType.Technician;
        }
        return EventNames.UserType.Other;
    }

    public User getUser() {
        return this.user;
    }

    public Repairer getRepairer() {
        return this.user.getRepairer();
    }

    public String getSessionKey() {
        return this.user.getSessionKey();
    }

    public boolean isUserTechnician() {
        return this.user.isUserTechnician();
    }

    public boolean isUserServiceWriter() {
        return this.user.isUserServiceWriter();
    }

    public boolean isUserContractor() {
        return this.user.isUserContractor();
    }

    public int getWorkerId() {
        return this.user.getWorkerID();
    }

    public long getUserId() {
        return this.user.getUserID();
    }

    public String getUsername() {
        return this.user.getUsername();
    }

    public List<RepairFacilityViewModel> getRepairFacilities() {
        return this.repairFacilities;
    }

    public String getDefaultLicenseStateCode() {
        return this.defaultLicenseStateCode;
    }

    public String getSelectedRfLicenseNumber() {
        return this.selectedRepairFacility.licenseNumber;
    }

    public String getDefaultRfLicenseNumber() {
        RepairFacilityViewModel repairFacilityViewModel = this.defaultRepairFacility;
        if (repairFacilityViewModel != null) {
            return repairFacilityViewModel.licenseNumber;
        }
        return "";
    }

    public boolean hasChecklistFeature() {
        return this.authenticationResponse.featureCodes.contains(FeatureCodes.Checklist);
    }

    public boolean hasRepairMethodsFeature() {
        return this.authenticationResponse.featureCodes.contains(FeatureCodes.CCWRP);
    }

    public boolean hasBuildSheetsFeature() {
        return this.authenticationResponse.featureCodes.contains(FeatureCodes.BUILD_SHEETS);
    }

    public boolean hasHrPayFeature() {
        return this.authenticationResponse.featureCodes.contains(FeatureCodes.HR_PAY);
    }

    public boolean getAssignedWorkfileSearchResultsOnly() {
        if (isUserTechnician()) {
            return !this.user.hasPermission(TechUserPermissionCode.ViewWorklistWorkfiles.getValue());
        }
        return false;
    }

    public ReferenceDataService provideReferenceDataService() {
        return this.referenceDataService;
    }

    public RepairerSetting getRepairerSetting() {
        return this.repairerSetting;
    }

    public void setRepairerSetting(RepairerSetting repairerSetting) {
        this.repairerSetting = repairerSetting;
    }

    public AuthenticationResponse getCredentials() {
        return this.authenticationResponse;
    }

    public List<LaborAccount> getLaborAccounts() {
        return this.laborAccounts;
    }

    public void setLaborAccounts(List<LaborAccount> list) {
        this.laborAccounts = list;
    }
}
