package com.cccis.cccone.views.myAccount.viewmodel;

import com.cccis.cccone.app.AppViewModel;
import com.cccis.cccone.p002domainobjects.ContactPhoneType;
import com.cccis.cccone.p002domainobjects.RepairFacility;
import com.cccis.cccone.p002domainobjects.worker.Worker;
import com.cccis.cccone.views.myAccount.view.edit.EditMyAccountCurrentSelectedType;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: MyWorkplaceModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0016\b\u0007\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u001e\u0010\f\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010R\u0014\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00050\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u0017\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00050\u00148F¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016R$\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\u0005@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u0014\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\t0\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u0017\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\t0\u00148F¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u0016R$\u0010\b\u001a\u00020\t2\u0006\u0010\u0017\u001a\u00020\t@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\u0014\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00070\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u0017\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00070\u00148F¢\u0006\u0006\u001a\u0004\b%\u0010\u0016R$\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u0007@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)¨\u0006*"}, d2 = {"Lcom/cccis/cccone/views/myAccount/viewmodel/MyWorkplaceModel;", "", "appVM", "Lcom/cccis/cccone/app/AppViewModel;", "address", "Lcom/cccis/cccone/views/myAccount/viewmodel/AddressModel;", "repairFacilityName", "", "primaryPhone", "Lcom/cccis/cccone/views/myAccount/viewmodel/PhoneModel;", "<init>", "(Lcom/cccis/cccone/app/AppViewModel;Lcom/cccis/cccone/views/myAccount/viewmodel/AddressModel;Ljava/lang/String;Lcom/cccis/cccone/views/myAccount/viewmodel/PhoneModel;)V", "update", "worker", "Lcom/cccis/cccone/domainobjects/worker/Worker;", "repairFacility", "Lcom/cccis/cccone/domainobjects/RepairFacility;", "_addressFlow", "Lkotlinx/coroutines/flow/MutableStateFlow;", "addressFlow", "Lkotlinx/coroutines/flow/StateFlow;", "getAddressFlow", "()Lkotlinx/coroutines/flow/StateFlow;", "value", "getAddress", "()Lcom/cccis/cccone/views/myAccount/viewmodel/AddressModel;", "setAddress", "(Lcom/cccis/cccone/views/myAccount/viewmodel/AddressModel;)V", "_primaryPhoneFlow", "primaryPhoneFlow", "getPrimaryPhoneFlow", "getPrimaryPhone", "()Lcom/cccis/cccone/views/myAccount/viewmodel/PhoneModel;", "setPrimaryPhone", "(Lcom/cccis/cccone/views/myAccount/viewmodel/PhoneModel;)V", "_repairFacilityNameFlow", "repairFacilityNameFlow", "getRepairFacilityNameFlow", "getRepairFacilityName", "()Ljava/lang/String;", "setRepairFacilityName", "(Ljava/lang/String;)V", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class MyWorkplaceModel {
    public static final int $stable = 8;
    private MutableStateFlow<AddressModel> _addressFlow;
    private MutableStateFlow<PhoneModel> _primaryPhoneFlow;
    private MutableStateFlow<String> _repairFacilityNameFlow;
    private AddressModel address;
    private PhoneModel primaryPhone;
    private String repairFacilityName;

    public MyWorkplaceModel(AppViewModel appVM, AddressModel address, String repairFacilityName, PhoneModel primaryPhone) {
        Intrinsics.checkNotNullParameter(appVM, "appVM");
        Intrinsics.checkNotNullParameter(address, "address");
        Intrinsics.checkNotNullParameter(repairFacilityName, "repairFacilityName");
        Intrinsics.checkNotNullParameter(primaryPhone, "primaryPhone");
        this._addressFlow = StateFlowKt.MutableStateFlow(address);
        this.address = address;
        this._primaryPhoneFlow = StateFlowKt.MutableStateFlow(primaryPhone);
        this.primaryPhone = primaryPhone;
        this._repairFacilityNameFlow = StateFlowKt.MutableStateFlow(repairFacilityName);
        this.repairFacilityName = repairFacilityName;
    }

    public /* synthetic */ MyWorkplaceModel(AppViewModel appViewModel, AddressModel addressModel, String str, PhoneModel phoneModel, int i, DefaultConstructorMarker defaultConstructorMarker) {
        PhoneModel phoneModel2;
        AppViewModel appViewModel2;
        AddressModel addressModel2 = (i & 2) != 0 ? new AddressModel(appViewModel, null, null, null, null, null, 62, null) : addressModel;
        String str2 = (i & 4) != 0 ? "" : str;
        if ((i & 8) != 0) {
            appViewModel2 = appViewModel;
            phoneModel2 = new PhoneModel(appViewModel2, EditMyAccountCurrentSelectedType.PrimaryPhone, null, null, null, null, false, 124, null);
        } else {
            phoneModel2 = phoneModel;
            appViewModel2 = appViewModel;
        }
        this(appViewModel2, addressModel2, str2, phoneModel2);
    }

    public final MyWorkplaceModel update(AppViewModel appVM, Worker worker, RepairFacility repairFacility) {
        String strName;
        Intrinsics.checkNotNullParameter(appVM, "appVM");
        Intrinsics.checkNotNullParameter(worker, "worker");
        Intrinsics.checkNotNullParameter(repairFacility, "repairFacility");
        MyWorkplaceModel myWorkplaceModel = new MyWorkplaceModel(appVM, null, null, null, 14, null);
        AddressModel addressModel = myWorkplaceModel.address;
        String repairFacilityStreetAddress = worker.getRepairFacilityStreetAddress();
        String str = "";
        String str2 = repairFacilityStreetAddress == null ? "" : repairFacilityStreetAddress;
        String repairFacilityStreetAddress2 = worker.getRepairFacilityStreetAddress2();
        String str3 = repairFacilityStreetAddress2 == null ? "" : repairFacilityStreetAddress2;
        String repairFacilityCity = worker.getRepairFacilityCity();
        String str4 = repairFacilityCity == null ? "" : repairFacilityCity;
        String repairFacilityStateCode = worker.getRepairFacilityStateCode();
        if (repairFacilityStateCode == null) {
            RepairFacility selectedRepairFacility = appVM.getSelectedRepairFacility();
            Intrinsics.checkNotNull(selectedRepairFacility);
            repairFacilityStateCode = selectedRepairFacility.stateCode;
            Intrinsics.checkNotNull(repairFacilityStateCode);
        }
        String str5 = repairFacilityStateCode;
        String repairFacilityZip = worker.getRepairFacilityZip();
        myWorkplaceModel.setAddress(addressModel.update(appVM, str2, str3, str4, str5, repairFacilityZip == null ? "" : repairFacilityZip));
        String name = worker.getRepairFacilityName();
        if (name == null) {
            name = repairFacility.name;
            Intrinsics.checkNotNullExpressionValue(name, "name");
        }
        myWorkplaceModel.setRepairFacilityName(name);
        PhoneModel phoneModel = myWorkplaceModel.primaryPhone;
        String repairFacilityPhoneNumber = worker.getRepairFacilityPhoneNumber();
        if (repairFacilityPhoneNumber == null) {
            repairFacilityPhoneNumber = "";
        }
        ContactPhoneType.Companion companion = ContactPhoneType.INSTANCE;
        Integer repairFacilityPhoneType = worker.getRepairFacilityPhoneType();
        ContactPhoneType contactPhoneTypeFromInt = companion.fromInt(repairFacilityPhoneType != null ? repairFacilityPhoneType.intValue() : 0);
        if (contactPhoneTypeFromInt != null && (strName = contactPhoneTypeFromInt.name()) != null) {
            str = strName;
        }
        myWorkplaceModel.setPrimaryPhone(phoneModel.update(appVM, repairFacilityPhoneNumber, str));
        return myWorkplaceModel;
    }

    public final StateFlow<AddressModel> getAddressFlow() {
        return this._addressFlow;
    }

    public final AddressModel getAddress() {
        return this.address;
    }

    public final void setAddress(AddressModel value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.address = value;
        this._addressFlow.setValue(value);
    }

    public final StateFlow<PhoneModel> getPrimaryPhoneFlow() {
        return this._primaryPhoneFlow;
    }

    public final PhoneModel getPrimaryPhone() {
        return this.primaryPhone;
    }

    public final void setPrimaryPhone(PhoneModel value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.primaryPhone = value;
        this._primaryPhoneFlow.setValue(value);
    }

    public final StateFlow<String> getRepairFacilityNameFlow() {
        return this._repairFacilityNameFlow;
    }

    public final String getRepairFacilityName() {
        return this.repairFacilityName;
    }

    public final void setRepairFacilityName(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.repairFacilityName = value;
        this._repairFacilityNameFlow.setValue(value);
    }
}
