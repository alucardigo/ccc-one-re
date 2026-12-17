package com.cccis.cccone.rfmobilex.tlvaluation.viewModel.claim;

import com.cccis.cccone.domainObjects.eaas.contact.ContactAddress;
import com.cccis.cccone.domainObjects.eaas.contact.ContactPhoneInformation;
import com.cccis.cccone.domainObjects.eaas.contact.ContactType;
import com.cccis.cccone.domainObjects.eaas.contact.InsuranceContact;
import com.cccis.cccone.domainObjects.eaas.contact.ModernPhoneType;
import com.cccis.cccone.domainObjects.eaas.contact.StandardContact;
import com.cccis.cccone.domainObjects.eaas.loss.LossType;
import com.cccis.cccone.rfmobilex.workfilecommon.domainObjects.GetContactsResponse;
import com.cccis.cccone.rfmobilex.workfilecommon.domainObjects.MandatoryField;
import com.cccis.cccone.rfmobilex.workfilecommon.domainObjects.MandatoryFields;
import com.cccis.cccone.rfmobilex.workfilecommon.services.ISharedWorkfileService;
import com.cccis.cccone.xrfmobile.core.address.ZipCodeFormatter;
import com.cccis.cccone.xrfmobile.core.date.LocalDateTime_ExtKt;
import com.cccis.cccone.xrfmobile.core.date.LocalTime_ExtKt;
import com.cccis.cccone.xrfmobile.core.number.PhoneNumberFormatter;
import com.cccis.cccone.xrfmobile.core.ui.componentModel.DropDownFieldProperty;
import com.cccis.cccone.xrfmobile.core.ui.componentModel.FormFieldProperty;
import com.cccis.cccone.xrfmobile.core.ui.componentModel.FormFieldValidationError;
import com.cccis.cccone.xrfmobile.core.ui.componentModel.PickerItem;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.datetime.LocalDateTime;
import kotlinx.datetime.LocalTime;

/* JADX INFO: compiled from: TLValuationClaimModelFactory.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0016\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0086@¢\u0006\u0002\u0010\fJ\u001e\u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u000f0\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/cccis/cccone/rfmobilex/tlvaluation/viewModel/claim/TLValuationClaimModelFactory;", "", "workfileService", "Lcom/cccis/cccone/rfmobilex/workfilecommon/services/ISharedWorkfileService;", "mandatoryFields", "Lcom/cccis/cccone/rfmobilex/workfilecommon/domainObjects/MandatoryFields;", "<init>", "(Lcom/cccis/cccone/rfmobilex/workfilecommon/services/ISharedWorkfileService;Lcom/cccis/cccone/rfmobilex/workfilecommon/domainObjects/MandatoryFields;)V", "createInstance", "Lcom/cccis/cccone/rfmobilex/tlvaluation/viewModel/claim/TLValuationClaimModel;", "isReadOnly", "", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getPhoneTypes", "", "Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/PickerItem;", "Lcom/cccis/cccone/domainObjects/eaas/contact/ModernPhoneType;", "phoneType", "tlvaluation"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class TLValuationClaimModelFactory {
    private final MandatoryFields mandatoryFields;
    private final ISharedWorkfileService workfileService;

    /* JADX INFO: renamed from: com.cccis.cccone.rfmobilex.tlvaluation.viewModel.claim.TLValuationClaimModelFactory$createInstance$1, reason: invalid class name */
    /* JADX INFO: compiled from: TLValuationClaimModelFactory.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.rfmobilex.tlvaluation.viewModel.claim.TLValuationClaimModelFactory", f = "TLValuationClaimModelFactory.kt", i = {0}, l = {30}, m = "createInstance", n = {"isReadOnly"}, nl = {31}, s = {"Z$0"}, v = 2)
    static final class AnonymousClass1 extends ContinuationImpl {
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return TLValuationClaimModelFactory.this.createInstance(false, this);
        }
    }

    public TLValuationClaimModelFactory(ISharedWorkfileService workfileService, MandatoryFields mandatoryFields) {
        Intrinsics.checkNotNullParameter(workfileService, "workfileService");
        Intrinsics.checkNotNullParameter(mandatoryFields, "mandatoryFields");
        this.workfileService = workfileService;
        this.mandatoryFields = mandatoryFields;
    }

    /* JADX WARN: Code duplicated, block: B:62:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final Object createInstance(boolean z, Continuation<? super TLValuationClaimModel> continuation) throws Exception {
        AnonymousClass1 anonymousClass1;
        StandardContact standardContact;
        LocalDateTime lossDate;
        LocalDateTime localDateTimeFromCentral;
        Object next;
        LocalTime time;
        String standardTimeString;
        String standardDateString$default;
        LossType lossType;
        ContactAddress claimOfficeAddress;
        ContactAddress claimOfficeAddress2;
        ContactAddress claimOfficeAddress3;
        ContactPhoneInformation primaryPhoneNumber;
        ContactPhoneInformation primaryPhoneNumber2;
        ContactAddress claimOfficeAddress4;
        ContactPhoneInformation primaryPhoneNumber3;
        Object next2;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label -= Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object contacts = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass1.label;
        if (i == 0) {
            ResultKt.throwOnFailure(contacts);
            ISharedWorkfileService iSharedWorkfileService = this.workfileService;
            anonymousClass1.Z$0 = z;
            anonymousClass1.label = 1;
            contacts = iSharedWorkfileService.getContacts(anonymousClass1);
            if (contacts == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            boolean z2 = anonymousClass1.Z$0;
            ResultKt.throwOnFailure(contacts);
        }
        GetContactsResponse getContactsResponse = (GetContactsResponse) contacts;
        InsuranceContact insuranceContact = getContactsResponse.getInsuranceContact();
        List<StandardContact> otherContacts = getContactsResponse.getOtherContacts();
        if (otherContacts != null) {
            Iterator<T> it = otherContacts.iterator();
            do {
                if (!it.hasNext()) {
                    next2 = null;
                    break;
                }
                next2 = it.next();
            } while (((StandardContact) next2).getContactType() != ContactType.ADJUSTER);
            standardContact = (StandardContact) next2;
        } else {
            standardContact = null;
        }
        List<PickerItem<ModernPhoneType>> phoneTypes = getPhoneTypes((standardContact == null || (primaryPhoneNumber3 = standardContact.getPrimaryPhoneNumber()) == null) ? null : primaryPhoneNumber3.getType());
        String str = new ZipCodeFormatter().format((insuranceContact == null || (claimOfficeAddress4 = insuranceContact.getClaimOfficeAddress()) == null) ? null : claimOfficeAddress4.getZip());
        String phoneNumberUnformatted = PhoneNumberFormatter.INSTANCE.getPhoneNumberUnformatted((standardContact == null || (primaryPhoneNumber2 = standardContact.getPrimaryPhoneNumber()) == null) ? null : primaryPhoneNumber2.getNumber(), (standardContact == null || (primaryPhoneNumber = standardContact.getPrimaryPhoneNumber()) == null) ? null : primaryPhoneNumber.getExtension());
        String str2 = new PhoneNumberFormatter().format(phoneNumberUnformatted);
        if (insuranceContact != null ? Intrinsics.areEqual(insuranceContact.isLossDateTimeInUtc(), Boxing.boxBoolean(true)) : false) {
            LocalDateTime lossDate2 = insuranceContact.getLossDate();
            if (lossDate2 != null) {
                localDateTimeFromCentral = LocalDateTime_ExtKt.fromUtc(lossDate2);
            } else {
                localDateTimeFromCentral = null;
            }
        } else if (insuranceContact == null || (lossDate = insuranceContact.getLossDate()) == null) {
            localDateTimeFromCentral = null;
        } else {
            localDateTimeFromCentral = LocalDateTime_ExtKt.fromCentral(lossDate);
        }
        FormFieldProperty formFieldProperty = new FormFieldProperty("company", "Company", (Object) (insuranceContact != null ? insuranceContact.getInsuranceCompanyName() : null), (String) null, (String) null, this.mandatoryFields.isMandatory(MandatoryField.InsuranceCompanyCode), (Integer) null, (Object) null, (Object) null, false, true, false, false, (FormFieldValidationError) null, (LocalDateTime) null, false, (String) null, 129496, (DefaultConstructorMarker) null);
        FormFieldProperty formFieldProperty2 = new FormFieldProperty("city", "City", (Object) ((insuranceContact == null || (claimOfficeAddress3 = insuranceContact.getClaimOfficeAddress()) == null) ? null : claimOfficeAddress3.getCity()), (String) null, (String) null, false, (Integer) null, (Object) null, (Object) null, false, true, false, false, (FormFieldValidationError) null, (LocalDateTime) null, false, (String) null, 129528, (DefaultConstructorMarker) null);
        FormFieldProperty formFieldProperty3 = new FormFieldProperty(RemoteConfigConstants.ResponseFieldKey.STATE, "State", (Object) ((insuranceContact == null || (claimOfficeAddress2 = insuranceContact.getClaimOfficeAddress()) == null) ? null : claimOfficeAddress2.getStateCode()), (String) null, (String) null, false, (Integer) null, (Object) null, (Object) null, false, true, false, false, (FormFieldValidationError) null, (LocalDateTime) null, false, (String) null, 129528, (DefaultConstructorMarker) null);
        FormFieldProperty formFieldProperty4 = new FormFieldProperty("zip", "Zip", (Object) ((insuranceContact == null || (claimOfficeAddress = insuranceContact.getClaimOfficeAddress()) == null) ? null : claimOfficeAddress.getZip()), str, (String) null, false, (Integer) null, (Object) null, (Object) null, false, true, false, false, (FormFieldValidationError) null, (LocalDateTime) null, false, (String) null, 129520, (DefaultConstructorMarker) null);
        FormFieldProperty formFieldProperty5 = new FormFieldProperty("claimNumber", "Claim Number", (Object) (insuranceContact != null ? insuranceContact.getClaimNumber() : null), (String) null, (String) null, this.mandatoryFields.isMandatory(MandatoryField.InsuranceClaimNumber), (Integer) null, (Object) null, (Object) null, false, true, false, false, (FormFieldValidationError) null, (LocalDateTime) null, false, (String) null, 129496, (DefaultConstructorMarker) null);
        FormFieldProperty formFieldProperty6 = new FormFieldProperty("adjusterFirstName", "Adjuster First", (Object) (standardContact != null ? standardContact.getFirstName() : null), (String) null, (String) null, this.mandatoryFields.isMandatory(MandatoryField.AdjusterName), Boxing.boxInt(35), (Object) null, (Object) null, true, false, false, false, (FormFieldValidationError) null, (LocalDateTime) null, false, (String) null, 129432, (DefaultConstructorMarker) null);
        FormFieldProperty formFieldProperty7 = new FormFieldProperty("adjusterLastName", "Adjuster Last", (Object) (standardContact != null ? standardContact.getLastName() : null), (String) null, (String) null, this.mandatoryFields.isMandatory(MandatoryField.AdjusterName), Boxing.boxInt(35), (Object) null, (Object) null, true, false, false, false, (FormFieldValidationError) null, (LocalDateTime) null, false, (String) null, 129432, (DefaultConstructorMarker) null);
        FormFieldProperty formFieldProperty8 = new FormFieldProperty("adjusterEmail", "Adjuster Email", (Object) (standardContact != null ? standardContact.getEmail() : null), (String) null, (String) null, false, Boxing.boxInt(80), (Object) null, (Object) null, true, false, false, false, (FormFieldValidationError) null, (LocalDateTime) null, false, (String) null, 129464, (DefaultConstructorMarker) null);
        FormFieldProperty formFieldProperty9 = new FormFieldProperty("adjusterPhoneNumber", "Adjuster Phone", (Object) phoneNumberUnformatted, str2, (String) null, false, Boxing.boxInt(18), (Object) null, (Object) null, true, false, false, false, (FormFieldValidationError) null, (LocalDateTime) null, false, (String) null, 129456, (DefaultConstructorMarker) null);
        Iterator<T> it2 = phoneTypes.iterator();
        do {
            if (!it2.hasNext()) {
                next = null;
                break;
            }
            next = it2.next();
        } while (!((PickerItem) next).isSelected());
        LocalDateTime localDateTime = localDateTimeFromCentral;
        return new TLValuationClaimModel((String) null, false, formFieldProperty, formFieldProperty2, formFieldProperty3, formFieldProperty4, formFieldProperty5, formFieldProperty6, formFieldProperty7, formFieldProperty8, formFieldProperty9, new DropDownFieldProperty("phoneType", "Phone Type", (PickerItem) next, (String) null, (List) phoneTypes, false, true, false, false, false, (FormFieldValidationError) null, 1832, (DefaultConstructorMarker) null), new FormFieldProperty("lossType", "Loss Type", (Object) ((insuranceContact == null || (lossType = insuranceContact.getLossType()) == null) ? null : lossType.name()), (String) null, (String) null, this.mandatoryFields.isMandatory(MandatoryField.InsuranceLossType), (Integer) null, (Object) null, (Object) null, false, true, false, false, (FormFieldValidationError) null, (LocalDateTime) null, false, (String) null, 129496, (DefaultConstructorMarker) null), new FormFieldProperty("lossDate", "Loss Date", (Object) localDateTime, (localDateTime == null || (standardDateString$default = LocalDateTime_ExtKt.toStandardDateString$default(localDateTime, false, 1, null)) == null) ? "" : standardDateString$default, (String) null, this.mandatoryFields.isMandatory(MandatoryField.InsuranceLossDate), (Integer) null, (Object) null, (Object) null, true, false, false, false, (FormFieldValidationError) null, (LocalDateTime) null, false, (String) null, 129488, (DefaultConstructorMarker) null), new FormFieldProperty("lossTime", "Loss Time", (Object) localDateTime, (localDateTime == null || (time = localDateTime.getTime()) == null || (standardTimeString = LocalTime_ExtKt.toStandardTimeString(time)) == null) ? "" : standardTimeString, (String) null, this.mandatoryFields.isMandatory(MandatoryField.InsuranceLossTime), (Integer) null, (Object) null, (Object) null, true, false, false, false, (FormFieldValidationError) null, (LocalDateTime) null, false, (String) null, 129488, (DefaultConstructorMarker) null), insuranceContact, standardContact, 3, (DefaultConstructorMarker) null);
    }

    private final List<PickerItem<ModernPhoneType>> getPhoneTypes(ModernPhoneType phoneType) {
        EnumEntries<ModernPhoneType> entries = ModernPhoneType.getEntries();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(entries, 10));
        Iterator<ModernPhoneType> it = entries.iterator();
        while (it.hasNext()) {
            ModernPhoneType next = it.next();
            arrayList.add(new PickerItem(String.valueOf(next.getRawValue().intValue()), next.toString(), next, phoneType == next));
        }
        return arrayList;
    }
}
