package com.cccis.cccone.rfmobilex.tlvaluation.util;

import com.cccis.cccone.domainObjects.rfcloud.claim.Claim;
import com.cccis.cccone.domainObjects.rfcloud.claim.InsuranceCompany;
import com.cccis.cccone.domainObjects.rfcloud.contact.ContactAddress;
import com.cccis.cccone.domainObjects.rfcloud.vehicle.Vehicle;
import com.cccis.cccone.domainObjects.rfcloud.workfile.WorkfileContact;
import com.cccis.cccone.rfmobilex.tlvaluation.domainObjects.TotalLossIdResponse;
import com.cccis.cccone.rfmobilex.tlvaluation.viewModel.request.TLValuationRequestModel;
import com.cccis.cccone.rfmobilex.workfilecommon.SharedWorkfileModel;
import com.cccis.cccone.rfmobilex.workfilecommon.domainObjects.MandatoryField;
import com.cccis.cccone.rfmobilex.workfilecommon.domainObjects.MandatoryFields;
import com.cccis.cccone.xrfmobile.core.tracing.TracerKt;
import com.cccis.cccone.xrfmobile.core.ui.componentModel.PickerItem;
import com.cccis.cccone.xrfmobile.core.ui.componentModel.RequiredFieldValidationError;
import io.ktor.sse.ServerSentEventKt;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TLValuationRequestValidator.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/cccis/cccone/rfmobilex/tlvaluation/util/TLValuationRequestValidator;", "", "workfileModel", "Lcom/cccis/cccone/rfmobilex/workfilecommon/SharedWorkfileModel;", "valuationRequestModel", "Lcom/cccis/cccone/rfmobilex/tlvaluation/viewModel/request/TLValuationRequestModel;", "mandatoryFields", "Lcom/cccis/cccone/rfmobilex/workfilecommon/domainObjects/MandatoryFields;", "<init>", "(Lcom/cccis/cccone/rfmobilex/workfilecommon/SharedWorkfileModel;Lcom/cccis/cccone/rfmobilex/tlvaluation/viewModel/request/TLValuationRequestModel;Lcom/cccis/cccone/rfmobilex/workfilecommon/domainObjects/MandatoryFields;)V", "validate", "", "Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/RequiredFieldValidationError;", "tlvaluation"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class TLValuationRequestValidator {
    private final MandatoryFields mandatoryFields;
    private final TLValuationRequestModel valuationRequestModel;
    private final SharedWorkfileModel workfileModel;

    /* JADX INFO: compiled from: TLValuationRequestValidator.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[MandatoryField.values().length];
            try {
                iArr[MandatoryField.AdjusterName.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[MandatoryField.InsuranceClaimNumber.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[MandatoryField.InsuranceCompanyCode.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[MandatoryField.InsuranceLossDate.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[MandatoryField.InsuranceLossTime.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[MandatoryField.InsuranceLossType.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[MandatoryField.InsurancePayer.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[MandatoryField.InsuredCompanyName.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[MandatoryField.InsuredFirstName.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[MandatoryField.InsuredLastName.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[MandatoryField.TotalLossUserID.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr[MandatoryField.TotalLossZipWhereGaraged.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr[MandatoryField.VehicleBodyStyle.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr[MandatoryField.VehicleEngine.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr[MandatoryField.VehicleExteriorColor.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr[MandatoryField.VehicleImpactNote.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                iArr[MandatoryField.VehicleInteriorColor.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                iArr[MandatoryField.VehicleLicenseExpirationDate.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                iArr[MandatoryField.VehicleLicensePlate.ordinal()] = 19;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                iArr[MandatoryField.VehicleLicensePlateState.ordinal()] = 20;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                iArr[MandatoryField.VehicleMake.ordinal()] = 21;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                iArr[MandatoryField.VehicleMileageIn.ordinal()] = 22;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                iArr[MandatoryField.VehicleModel.ordinal()] = 23;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                iArr[MandatoryField.VehicleOptionsTransmission.ordinal()] = 24;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                iArr[MandatoryField.VehicleOwnerAddress.ordinal()] = 25;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                iArr[MandatoryField.VehicleOwnerCity.ordinal()] = 26;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                iArr[MandatoryField.VehicleOwnerCommPreferenceType.ordinal()] = 27;
            } catch (NoSuchFieldError unused27) {
            }
            try {
                iArr[MandatoryField.VehicleOwnerCompanyName.ordinal()] = 28;
            } catch (NoSuchFieldError unused28) {
            }
            try {
                iArr[MandatoryField.VehicleOwnerEmail.ordinal()] = 29;
            } catch (NoSuchFieldError unused29) {
            }
            try {
                iArr[MandatoryField.VehicleOwnerFirstName.ordinal()] = 30;
            } catch (NoSuchFieldError unused30) {
            }
            try {
                iArr[MandatoryField.VehicleOwnerLastName.ordinal()] = 31;
            } catch (NoSuchFieldError unused31) {
            }
            try {
                iArr[MandatoryField.VehicleOwnerPrimaryAddress.ordinal()] = 32;
            } catch (NoSuchFieldError unused32) {
            }
            try {
                iArr[MandatoryField.VehicleOwnerPrimaryPhone.ordinal()] = 33;
            } catch (NoSuchFieldError unused33) {
            }
            try {
                iArr[MandatoryField.VehicleOwnerSecondaryPhone.ordinal()] = 34;
            } catch (NoSuchFieldError unused34) {
            }
            try {
                iArr[MandatoryField.VehicleOwnerState.ordinal()] = 35;
            } catch (NoSuchFieldError unused35) {
            }
            try {
                iArr[MandatoryField.VehicleOwnerZip.ordinal()] = 36;
            } catch (NoSuchFieldError unused36) {
            }
            try {
                iArr[MandatoryField.VehiclePackage1.ordinal()] = 37;
            } catch (NoSuchFieldError unused37) {
            }
            try {
                iArr[MandatoryField.VehiclePackage2.ordinal()] = 38;
            } catch (NoSuchFieldError unused38) {
            }
            try {
                iArr[MandatoryField.VehiclePaintCode.ordinal()] = 39;
            } catch (NoSuchFieldError unused39) {
            }
            try {
                iArr[MandatoryField.VehiclePrimaryPointOfImpact.ordinal()] = 40;
            } catch (NoSuchFieldError unused40) {
            }
            try {
                iArr[MandatoryField.VehiclePriorDamageNote.ordinal()] = 41;
            } catch (NoSuchFieldError unused41) {
            }
            try {
                iArr[MandatoryField.VehicleProductionDate.ordinal()] = 42;
            } catch (NoSuchFieldError unused42) {
            }
            try {
                iArr[MandatoryField.VehicleSecondaryPointOfImpact.ordinal()] = 43;
            } catch (NoSuchFieldError unused43) {
            }
            try {
                iArr[MandatoryField.VehicleTrimCode.ordinal()] = 44;
            } catch (NoSuchFieldError unused44) {
            }
            try {
                iArr[MandatoryField.VehicleVehicleCondition.ordinal()] = 45;
            } catch (NoSuchFieldError unused45) {
            }
            try {
                iArr[MandatoryField.VehicleVehicleType.ordinal()] = 46;
            } catch (NoSuchFieldError unused46) {
            }
            try {
                iArr[MandatoryField.VehicleVin.ordinal()] = 47;
            } catch (NoSuchFieldError unused47) {
            }
            try {
                iArr[MandatoryField.VehicleYear.ordinal()] = 48;
            } catch (NoSuchFieldError unused48) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public TLValuationRequestValidator(SharedWorkfileModel workfileModel, TLValuationRequestModel valuationRequestModel, MandatoryFields mandatoryFields) {
        Intrinsics.checkNotNullParameter(workfileModel, "workfileModel");
        Intrinsics.checkNotNullParameter(valuationRequestModel, "valuationRequestModel");
        Intrinsics.checkNotNullParameter(mandatoryFields, "mandatoryFields");
        this.workfileModel = workfileModel;
        this.valuationRequestModel = valuationRequestModel;
        this.mandatoryFields = mandatoryFields;
    }

    public final List<RequiredFieldValidationError> validate() {
        String value;
        InsuranceCompany insuranceCompany;
        String companyName;
        String firstName;
        String lastName;
        ContactAddress primaryAddress;
        ContactAddress primaryAddress2;
        String companyName2;
        String firstName2;
        String lastName2;
        ContactAddress primaryAddress3;
        ContactAddress primaryAddress4;
        ArrayList arrayList = new ArrayList();
        WorkfileContact vehicleOwnerContact = this.workfileModel.getVehicleOwnerContact();
        WorkfileContact insuredContact = this.workfileModel.getInsuredContact();
        for (MandatoryField mandatoryField : this.mandatoryFields.getFields()) {
            Object carrierCode = null;
            switch (WhenMappings.$EnumSwitchMapping$0[mandatoryField.ordinal()]) {
                case 1:
                    String value2 = this.valuationRequestModel.getClaimInfo().getAdjusterFirstName().getValue();
                    if (value2 == null || value2.length() == 0 || (value = this.valuationRequestModel.getClaimInfo().getAdjusterLastName().getValue()) == null || value.length() == 0) {
                        validate$addError(arrayList, mandatoryField);
                    }
                    break;
                case 2:
                    Claim claimInfo = this.workfileModel.getClaimInfo();
                    CharSequence charSequence = (CharSequence) (claimInfo != null ? claimInfo.getClaimNumber() : null);
                    if (charSequence == null || charSequence.length() == 0) {
                        validate$addError(arrayList, mandatoryField);
                    }
                    break;
                case 3:
                    Claim claimInfo2 = this.workfileModel.getClaimInfo();
                    if (claimInfo2 != null && (insuranceCompany = claimInfo2.getInsuranceCompany()) != null) {
                        carrierCode = insuranceCompany.getCarrierCode();
                    }
                    CharSequence charSequence2 = (CharSequence) carrierCode;
                    if (charSequence2 == null || charSequence2.length() == 0) {
                        validate$addError(arrayList, mandatoryField);
                    }
                    break;
                case 4:
                    if (this.valuationRequestModel.getClaimInfo().getLossDate().getValue() == null) {
                        validate$addError(arrayList, mandatoryField);
                    }
                    break;
                case 5:
                    if (this.valuationRequestModel.getClaimInfo().getLossTime().getValue() == null) {
                        validate$addError(arrayList, mandatoryField);
                    }
                    break;
                case 6:
                    String value3 = this.valuationRequestModel.getClaimInfo().getLossType().getValue();
                    if (value3 == null || value3.length() == 0) {
                        validate$addError(arrayList, mandatoryField);
                    }
                    break;
                case 7:
                    Claim claimInfo3 = this.workfileModel.getClaimInfo();
                    if ((claimInfo3 != null ? claimInfo3.getPayer() : null) == null) {
                        validate$addError(arrayList, mandatoryField);
                    }
                    break;
                case 8:
                    if (insuredContact != null && !insuredContact.isIndividual() && ((companyName = insuredContact.getCompanyName()) == null || companyName.length() == 0)) {
                        validate$addError(arrayList, mandatoryField);
                    }
                    break;
                case 9:
                    if (insuredContact != null && insuredContact.isIndividual() && ((firstName = insuredContact.getFirstName()) == null || firstName.length() == 0)) {
                        validate$addError(arrayList, mandatoryField);
                    }
                    break;
                case 10:
                    if (insuredContact != null && insuredContact.isIndividual() && ((lastName = insuredContact.getLastName()) == null || lastName.length() == 0)) {
                        validate$addError(arrayList, mandatoryField);
                    }
                    break;
                case 11:
                    PickerItem<TotalLossIdResponse> selectedItem = this.valuationRequestModel.getValuationDetails().getValuationUserId().getSelectedItem();
                    if ((selectedItem != null ? (TotalLossIdResponse) selectedItem.getValue() : null) == null) {
                        validate$addError(arrayList, mandatoryField);
                    }
                    break;
                case 12:
                    String value4 = this.valuationRequestModel.getValuationDetails().getZipWhereGaraged().getValue();
                    if (value4 == null || value4.length() == 0) {
                        validate$addError(arrayList, mandatoryField);
                    }
                    break;
                case 13:
                    Vehicle vehicle = this.workfileModel.getVehicle();
                    CharSequence charSequence3 = (CharSequence) (vehicle != null ? vehicle.getBodyStyleName() : null);
                    if (charSequence3 == null || charSequence3.length() == 0) {
                        validate$addError(arrayList, mandatoryField);
                    }
                    break;
                case 14:
                    Vehicle vehicle2 = this.workfileModel.getVehicle();
                    CharSequence charSequence4 = (CharSequence) (vehicle2 != null ? vehicle2.getEngineName() : null);
                    if (charSequence4 == null || charSequence4.length() == 0) {
                        validate$addError(arrayList, mandatoryField);
                    }
                    break;
                case 15:
                    Vehicle vehicle3 = this.workfileModel.getVehicle();
                    CharSequence charSequence5 = (CharSequence) (vehicle3 != null ? vehicle3.getExteriorColor() : null);
                    if (charSequence5 == null || charSequence5.length() == 0) {
                        validate$addError(arrayList, mandatoryField);
                    }
                    break;
                case 16:
                    Vehicle vehicle4 = this.workfileModel.getVehicle();
                    CharSequence charSequence6 = (CharSequence) (vehicle4 != null ? vehicle4.getImpactNote() : null);
                    if (charSequence6 == null || charSequence6.length() == 0) {
                        validate$addError(arrayList, mandatoryField);
                    }
                    break;
                case 17:
                    Vehicle vehicle5 = this.workfileModel.getVehicle();
                    CharSequence charSequence7 = (CharSequence) (vehicle5 != null ? vehicle5.getInteriorColor() : null);
                    if (charSequence7 == null || charSequence7.length() == 0) {
                        validate$addError(arrayList, mandatoryField);
                    }
                    break;
                case 18:
                    Vehicle vehicle6 = this.workfileModel.getVehicle();
                    if ((vehicle6 != null ? vehicle6.getLicensePlateExpirationDate() : null) == null) {
                        validate$addError(arrayList, mandatoryField);
                    }
                    break;
                case 19:
                    Vehicle vehicle7 = this.workfileModel.getVehicle();
                    CharSequence charSequence8 = (CharSequence) (vehicle7 != null ? vehicle7.getLicensePlateNumber() : null);
                    if (charSequence8 == null || charSequence8.length() == 0) {
                        validate$addError(arrayList, mandatoryField);
                    }
                    break;
                case 20:
                    Vehicle vehicle8 = this.workfileModel.getVehicle();
                    CharSequence charSequence9 = (CharSequence) (vehicle8 != null ? vehicle8.getLicensePlateStateCode() : null);
                    if (charSequence9 == null || charSequence9.length() == 0) {
                        validate$addError(arrayList, mandatoryField);
                    }
                    break;
                case 21:
                    Vehicle vehicle9 = this.workfileModel.getVehicle();
                    CharSequence charSequence10 = (CharSequence) (vehicle9 != null ? vehicle9.getMakeCode() : null);
                    if (charSequence10 == null || charSequence10.length() == 0) {
                        validate$addError(arrayList, mandatoryField);
                    }
                    break;
                case 22:
                    Vehicle vehicle10 = this.workfileModel.getVehicle();
                    if ((vehicle10 != null ? vehicle10.getMileageIn() : null) == null) {
                        validate$addError(arrayList, mandatoryField);
                    }
                    break;
                case 23:
                    Vehicle vehicle11 = this.workfileModel.getVehicle();
                    CharSequence charSequence11 = (CharSequence) (vehicle11 != null ? vehicle11.getModelName() : null);
                    if (charSequence11 == null || charSequence11.length() == 0) {
                        validate$addError(arrayList, mandatoryField);
                    }
                    break;
                case 24:
                    break;
                case 25:
                    if (vehicleOwnerContact != null && (primaryAddress = vehicleOwnerContact.getPrimaryAddress()) != null) {
                        carrierCode = primaryAddress.getStreetAddress();
                    }
                    CharSequence charSequence12 = (CharSequence) carrierCode;
                    if (charSequence12 == null || charSequence12.length() == 0) {
                        validate$addError(arrayList, mandatoryField);
                    }
                    break;
                case 26:
                    if (vehicleOwnerContact != null && (primaryAddress2 = vehicleOwnerContact.getPrimaryAddress()) != null) {
                        carrierCode = primaryAddress2.getCity();
                    }
                    CharSequence charSequence13 = (CharSequence) carrierCode;
                    if (charSequence13 == null || charSequence13.length() == 0) {
                        validate$addError(arrayList, mandatoryField);
                    }
                    break;
                case 27:
                    if ((vehicleOwnerContact != null ? vehicleOwnerContact.getCommPrefType() : null) == null) {
                        validate$addError(arrayList, mandatoryField);
                    }
                    break;
                case 28:
                    if (vehicleOwnerContact != null && !vehicleOwnerContact.isIndividual() && ((companyName2 = vehicleOwnerContact.getCompanyName()) == null || companyName2.length() == 0)) {
                        validate$addError(arrayList, mandatoryField);
                    }
                    break;
                case 29:
                    CharSequence charSequence14 = (CharSequence) (vehicleOwnerContact != null ? vehicleOwnerContact.getEmail() : null);
                    if (charSequence14 == null || charSequence14.length() == 0) {
                        validate$addError(arrayList, mandatoryField);
                    }
                    break;
                case 30:
                    if (vehicleOwnerContact != null && vehicleOwnerContact.isIndividual() && ((firstName2 = vehicleOwnerContact.getFirstName()) == null || firstName2.length() == 0)) {
                        validate$addError(arrayList, mandatoryField);
                    }
                    break;
                case 31:
                    if (vehicleOwnerContact != null && vehicleOwnerContact.isIndividual() && ((lastName2 = vehicleOwnerContact.getLastName()) == null || lastName2.length() == 0)) {
                        validate$addError(arrayList, mandatoryField);
                    }
                    break;
                case 32:
                    if ((vehicleOwnerContact != null ? vehicleOwnerContact.getPrimaryAddress() : null) == null) {
                        validate$addError(arrayList, mandatoryField);
                    }
                    break;
                case 33:
                    if ((vehicleOwnerContact != null ? vehicleOwnerContact.getPrimaryPhone() : null) == null) {
                        validate$addError(arrayList, mandatoryField);
                    }
                    break;
                case 34:
                    if ((vehicleOwnerContact != null ? vehicleOwnerContact.getSecondaryPhone() : null) == null) {
                        validate$addError(arrayList, mandatoryField);
                    }
                    break;
                case 35:
                    if (vehicleOwnerContact != null && (primaryAddress3 = vehicleOwnerContact.getPrimaryAddress()) != null) {
                        carrierCode = primaryAddress3.getStateCode();
                    }
                    CharSequence charSequence15 = (CharSequence) carrierCode;
                    if (charSequence15 == null || charSequence15.length() == 0) {
                        validate$addError(arrayList, mandatoryField);
                    }
                    break;
                case 36:
                    if (vehicleOwnerContact != null && (primaryAddress4 = vehicleOwnerContact.getPrimaryAddress()) != null) {
                        carrierCode = primaryAddress4.getZip();
                    }
                    CharSequence charSequence16 = (CharSequence) carrierCode;
                    if (charSequence16 == null || charSequence16.length() == 0) {
                        validate$addError(arrayList, mandatoryField);
                    }
                    break;
                case 37:
                    Vehicle vehicle12 = this.workfileModel.getVehicle();
                    CharSequence charSequence17 = (CharSequence) (vehicle12 != null ? vehicle12.getPackage1() : null);
                    if (charSequence17 == null || charSequence17.length() == 0) {
                        validate$addError(arrayList, mandatoryField);
                    }
                    break;
                case 38:
                    Vehicle vehicle13 = this.workfileModel.getVehicle();
                    CharSequence charSequence18 = (CharSequence) (vehicle13 != null ? vehicle13.getPackage2() : null);
                    if (charSequence18 == null || charSequence18.length() == 0) {
                        validate$addError(arrayList, mandatoryField);
                    }
                    break;
                case 39:
                    Vehicle vehicle14 = this.workfileModel.getVehicle();
                    CharSequence charSequence19 = (CharSequence) (vehicle14 != null ? vehicle14.getPaintCode() : null);
                    if (charSequence19 == null || charSequence19.length() == 0) {
                        validate$addError(arrayList, mandatoryField);
                    }
                    break;
                case 40:
                    Vehicle vehicle15 = this.workfileModel.getVehicle();
                    if ((vehicle15 != null ? vehicle15.getPrimaryPOI() : null) == null) {
                        validate$addError(arrayList, mandatoryField);
                    }
                    break;
                case 41:
                    Vehicle vehicle16 = this.workfileModel.getVehicle();
                    CharSequence charSequence20 = (CharSequence) (vehicle16 != null ? vehicle16.getUnrelatedPriorDamageNote() : null);
                    if (charSequence20 == null || charSequence20.length() == 0) {
                        validate$addError(arrayList, mandatoryField);
                    }
                    break;
                case 42:
                    Vehicle vehicle17 = this.workfileModel.getVehicle();
                    if ((vehicle17 != null ? vehicle17.getProductionDate() : null) == null) {
                        validate$addError(arrayList, mandatoryField);
                    }
                    break;
                case 43:
                    Vehicle vehicle18 = this.workfileModel.getVehicle();
                    if ((vehicle18 != null ? vehicle18.getSecondaryPOI() : null) == null) {
                        validate$addError(arrayList, mandatoryField);
                    }
                    break;
                case 44:
                    Vehicle vehicle19 = this.workfileModel.getVehicle();
                    CharSequence charSequence21 = (CharSequence) (vehicle19 != null ? vehicle19.getTrimCode() : null);
                    if (charSequence21 == null || charSequence21.length() == 0) {
                        validate$addError(arrayList, mandatoryField);
                    }
                    break;
                case 45:
                    Vehicle vehicle20 = this.workfileModel.getVehicle();
                    if ((vehicle20 != null ? vehicle20.getCondition() : null) == null) {
                        validate$addError(arrayList, mandatoryField);
                    }
                    break;
                case 46:
                    Vehicle vehicle21 = this.workfileModel.getVehicle();
                    CharSequence charSequence22 = (CharSequence) (vehicle21 != null ? vehicle21.getTypeCode() : null);
                    if (charSequence22 == null || charSequence22.length() == 0) {
                        validate$addError(arrayList, mandatoryField);
                    }
                    break;
                case 47:
                    Vehicle vehicle22 = this.workfileModel.getVehicle();
                    CharSequence charSequence23 = (CharSequence) (vehicle22 != null ? vehicle22.getVin() : null);
                    if (charSequence23 == null || charSequence23.length() == 0) {
                        validate$addError(arrayList, mandatoryField);
                    }
                    break;
                case 48:
                    Vehicle vehicle23 = this.workfileModel.getVehicle();
                    if ((vehicle23 != null ? vehicle23.getYear() : null) == null) {
                        validate$addError(arrayList, mandatoryField);
                    }
                    break;
                default:
                    TracerKt.getTracerX().traceWarning("Unsupported Valuation Mandatory field.  " + mandatoryField.name());
                    break;
            }
        }
        return arrayList;
    }

    private static final void validate$addError(List<RequiredFieldValidationError> list, MandatoryField mandatoryField) {
        StringBuilder sb = new StringBuilder();
        String category = mandatoryField.getCategory();
        if (category != null) {
            sb.append(category);
        }
        String subCategory = mandatoryField.getSubCategory();
        if (subCategory != null) {
            if (sb.length() > 0) {
                sb.append("->");
            }
            sb.append(subCategory);
        }
        if (sb.length() > 0) {
            sb.append(ServerSentEventKt.SPACE);
        }
        list.add(new RequiredFieldValidationError(sb.toString() + mandatoryField.getDisplayName() + " must be specified.", "Unable to proceed"));
    }
}
