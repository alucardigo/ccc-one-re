package com.cccis.cccone.rfmobilex.tlvaluation.viewModel.detail;

import androidx.core.app.NotificationCompat;
import com.cccis.cccone.domainObjects.rfcloud.claim.Claim;
import com.cccis.cccone.domainObjects.rfcloud.claim.InsuranceCompany;
import com.cccis.cccone.domainObjects.rfcloud.contact.ContactAddress;
import com.cccis.cccone.domainObjects.rfcloud.workfile.WorkfileContact;
import com.cccis.cccone.rfmobilex.tlvaluation.domainObjects.CompanyProfileValuationClaimType;
import com.cccis.cccone.rfmobilex.tlvaluation.domainObjects.TotalLossCalculationTaxType;
import com.cccis.cccone.rfmobilex.tlvaluation.domainObjects.TotalLossIdResponse;
import com.cccis.cccone.rfmobilex.tlvaluation.domainObjects.TotalLossUserProfile;
import com.cccis.cccone.rfmobilex.tlvaluation.domainObjects.ValuationOfficeConfig;
import com.cccis.cccone.rfmobilex.tlvaluation.domainObjects.VehicleValuationRequest;
import com.cccis.cccone.rfmobilex.tlvaluation.service.ITLValuationOfficeConfigService;
import com.cccis.cccone.rfmobilex.tlvaluation.service.ITLValuationService;
import com.cccis.cccone.rfmobilex.workfilecommon.SharedWorkfileModel;
import com.cccis.cccone.rfmobilex.workfilecommon.domainObjects.MandatoryFields;
import com.cccis.cccone.xrfmobile.core.exceptions.CCCException;
import com.cccis.cccone.xrfmobile.core.exceptions.ExceptionUtilKt;
import com.cccis.cccone.xrfmobile.core.tracing.TracerKt;
import com.cccis.cccone.xrfmobile.core.ui.componentModel.DropDownFieldProperty;
import com.cccis.cccone.xrfmobile.core.ui.componentModel.FormFieldProperty;
import com.cccis.cccone.xrfmobile.core.ui.componentModel.FormFieldValidationError;
import com.cccis.cccone.xrfmobile.core.ui.componentModel.NumericFormFieldProperty;
import com.cccis.cccone.xrfmobile.core.ui.componentModel.PickerItem;
import com.cccis.cccone.xrfmobile.core.ui.componentModel.ToggleSwitchFormFieldProperty;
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
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;
import kotlinx.datetime.LocalDateTime;

/* JADX INFO: compiled from: TLValuationDetailModelFactory.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0000\u0018\u0000 \u00192\u00020\u0001:\u0001\u0019B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJB\u0010\n\u001a\u00020\u000b2\u0010\u0010\f\u001a\f\u0012\b\u0012\u00060\u000ej\u0002`\u000f0\r2\u0006\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017H\u0086@¢\u0006\u0002\u0010\u0018R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Lcom/cccis/cccone/rfmobilex/tlvaluation/viewModel/detail/TLValuationDetailModelFactory;", "", NotificationCompat.CATEGORY_SERVICE, "Lcom/cccis/cccone/rfmobilex/tlvaluation/service/ITLValuationService;", "valuationOfficeConfigService", "Lcom/cccis/cccone/rfmobilex/tlvaluation/service/ITLValuationOfficeConfigService;", "mandatoryFields", "Lcom/cccis/cccone/rfmobilex/workfilecommon/domainObjects/MandatoryFields;", "<init>", "(Lcom/cccis/cccone/rfmobilex/tlvaluation/service/ITLValuationService;Lcom/cccis/cccone/rfmobilex/tlvaluation/service/ITLValuationOfficeConfigService;Lcom/cccis/cccone/rfmobilex/workfilecommon/domainObjects/MandatoryFields;)V", "createInstance", "Lcom/cccis/cccone/rfmobilex/tlvaluation/viewModel/detail/TLValuationDetailModel;", "valuationOffices", "", "Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/TotalLossIdResponse;", "Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/ValuationOfficeProfile;", "workfileModel", "Lcom/cccis/cccone/rfmobilex/workfilecommon/SharedWorkfileModel;", "vehicleValuationRequest", "Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/VehicleValuationRequest;", "isReadOnly", "", "claimInfoName", "", "(Ljava/util/List;Lcom/cccis/cccone/rfmobilex/workfilecommon/SharedWorkfileModel;Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/VehicleValuationRequest;ZLjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "tlvaluation"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class TLValuationDetailModelFactory {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final MandatoryFields mandatoryFields;
    private final ITLValuationService service;
    private final ITLValuationOfficeConfigService valuationOfficeConfigService;

    /* JADX INFO: renamed from: com.cccis.cccone.rfmobilex.tlvaluation.viewModel.detail.TLValuationDetailModelFactory$createInstance$1, reason: invalid class name */
    /* JADX INFO: compiled from: TLValuationDetailModelFactory.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.rfmobilex.tlvaluation.viewModel.detail.TLValuationDetailModelFactory", f = "TLValuationDetailModelFactory.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0}, l = {71}, m = "createInstance", n = {"valuationOffices", "workfileModel", "vehicleValuationRequest", "claimInfoName", "defaultValuationOffice", "selectedOffice", "valuationPickerItems", "selectedValuationOffice", "carrierCode", "isReadOnly"}, nl = {75}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "Z$0"}, v = 2)
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        Object L$8;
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
            return TLValuationDetailModelFactory.this.createInstance(null, null, null, false, null, this);
        }
    }

    public TLValuationDetailModelFactory(ITLValuationService service, ITLValuationOfficeConfigService valuationOfficeConfigService, MandatoryFields mandatoryFields) {
        Intrinsics.checkNotNullParameter(service, "service");
        Intrinsics.checkNotNullParameter(valuationOfficeConfigService, "valuationOfficeConfigService");
        Intrinsics.checkNotNullParameter(mandatoryFields, "mandatoryFields");
        this.service = service;
        this.valuationOfficeConfigService = valuationOfficeConfigService;
        this.mandatoryFields = mandatoryFields;
    }

    /* JADX WARN: Code duplicated, block: B:138:0x0259  */
    /* JADX WARN: Code duplicated, block: B:140:0x0262  */
    /* JADX WARN: Code duplicated, block: B:146:0x029c  */
    /* JADX WARN: Code duplicated, block: B:149:0x02a7  */
    /* JADX WARN: Code duplicated, block: B:153:0x02b6  */
    /* JADX WARN: Code duplicated, block: B:159:0x02ed  */
    /* JADX WARN: Code duplicated, block: B:162:0x02f4 A[PHI: r4
  0x02f4: PHI (r4v15 java.lang.String) = (r4v11 java.lang.String), (r4v16 java.lang.String) binds: [B:169:0x0309, B:160:0x02f1] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:163:0x02f7  */
    /* JADX WARN: Code duplicated, block: B:165:0x02fd  */
    /* JADX WARN: Code duplicated, block: B:168:0x0308  */
    /* JADX WARN: Code duplicated, block: B:170:0x030b  */
    /* JADX WARN: Code duplicated, block: B:173:0x034a  */
    /* JADX WARN: Code duplicated, block: B:174:0x0351  */
    /* JADX WARN: Code duplicated, block: B:176:0x0354  */
    /* JADX WARN: Code duplicated, block: B:179:0x035f  */
    /* JADX WARN: Code duplicated, block: B:182:0x0368  */
    /* JADX WARN: Code duplicated, block: B:183:0x036f  */
    /* JADX WARN: Code duplicated, block: B:185:0x0373  */
    /* JADX WARN: Code duplicated, block: B:188:0x037a  */
    /* JADX WARN: Code duplicated, block: B:191:0x0380  */
    /* JADX WARN: Code duplicated, block: B:192:0x0383  */
    /* JADX WARN: Code duplicated, block: B:195:0x0396  */
    /* JADX WARN: Code duplicated, block: B:196:0x039d  */
    /* JADX WARN: Code duplicated, block: B:198:0x03a1  */
    /* JADX WARN: Code duplicated, block: B:201:0x03a8  */
    /* JADX WARN: Code duplicated, block: B:204:0x03ae  */
    /* JADX WARN: Code duplicated, block: B:205:0x03b1  */
    /* JADX WARN: Code duplicated, block: B:208:0x03c2  */
    /* JADX WARN: Code duplicated, block: B:209:0x03c9  */
    /* JADX WARN: Code duplicated, block: B:211:0x03cd  */
    /* JADX WARN: Code duplicated, block: B:214:0x03da  */
    /* JADX WARN: Code duplicated, block: B:217:0x03f3  */
    /* JADX WARN: Code duplicated, block: B:221:0x03fd  */
    /* JADX WARN: Code duplicated, block: B:224:0x0430  */
    /* JADX WARN: Code duplicated, block: B:225:0x0437  */
    /* JADX WARN: Code duplicated, block: B:228:0x0465  */
    /* JADX WARN: Code duplicated, block: B:229:0x0468  */
    /* JADX WARN: Code duplicated, block: B:244:0x02c4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x001a  */
    /* JADX WARN: Instruction removed from duplicated block: B:140:0x0262, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final Object createInstance(List<TotalLossIdResponse> list, SharedWorkfileModel sharedWorkfileModel, VehicleValuationRequest vehicleValuationRequest, boolean z, String str, Continuation<? super TLValuationDetailModel> continuation) throws Exception {
        AnonymousClass1 anonymousClass1;
        Object next;
        Object next2;
        int i;
        ArrayList arrayList;
        Object next3;
        SharedWorkfileModel sharedWorkfileModel2;
        String str2;
        List list2;
        ValuationOfficeConfig valuationOfficeConfig;
        boolean z2;
        String str3;
        boolean z3;
        String str4;
        PickerItem pickerItem;
        VehicleValuationRequest vehicleValuationRequest2;
        boolean z4;
        SharedWorkfileModel sharedWorkfileModel3;
        String str5;
        List list3;
        InsuranceCompany insuranceCompany;
        CompanyProfileValuationClaimType productType;
        String ecaCategoryType;
        TotalLossUserProfile userProfile;
        Object next4;
        CompanyProfileValuationClaimType productType2;
        TotalLossCalculationTaxType calculationTaxType;
        Iterator it;
        Object next5;
        boolean z5;
        WorkfileContact vehicleOwnerContact;
        String zip;
        String str6;
        ContactAddress primaryAddress;
        PickerItem<TotalLossCalculationTaxType> selectedItem;
        TotalLossCalculationTaxType totalLossCalculationTaxType;
        Double doubleOrNull;
        boolean zIsLeasedVehicle;
        boolean z6;
        boolean z7;
        boolean zIsThirdParty;
        boolean z8;
        boolean z9;
        boolean zIsSendDeductible;
        boolean z10;
        String str7;
        String instructions;
        boolean z11;
        String quickCommNoteText;
        String userTax;
        TotalLossCalculationTaxType value;
        TotalLossUserProfile tlUserProfile;
        VehicleValuationRequest vehicleValuationRequest3 = vehicleValuationRequest;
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
        Object obj = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass1.label;
        int i3 = 10;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(obj);
                List<TotalLossIdResponse> list4 = list;
                Iterator<T> it2 = list4.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it2.next();
                    TotalLossIdResponse totalLossIdResponse = (TotalLossIdResponse) next;
                    if (totalLossIdResponse.isDefault() && (productType2 = totalLossIdResponse.getProductType()) != null && productType2.isVehicleClaimType()) {
                        break;
                    }
                }
                TotalLossIdResponse totalLossIdResponse2 = (TotalLossIdResponse) next;
                if (totalLossIdResponse2 == null) {
                    Iterator<T> it3 = list4.iterator();
                    do {
                        if (!it3.hasNext()) {
                            next4 = null;
                            break;
                        }
                        next4 = it3.next();
                    } while (!((TotalLossIdResponse) next4).isActive());
                    totalLossIdResponse2 = (TotalLossIdResponse) next4;
                }
                Ref.ObjectRef objectRef = new Ref.ObjectRef();
                Iterator<T> it4 = list4.iterator();
                do {
                    if (!it4.hasNext()) {
                        next2 = null;
                        break;
                    }
                    next2 = it4.next();
                } while (!Intrinsics.areEqual((vehicleValuationRequest3 == null || (userProfile = vehicleValuationRequest3.getUserProfile()) == null) ? null : userProfile.getUserId(), ((TotalLossIdResponse) next2).getTotalLossId()));
                TotalLossIdResponse totalLossIdResponse3 = (TotalLossIdResponse) next2;
                T t = totalLossIdResponse3;
                if (totalLossIdResponse3 == null) {
                    t = totalLossIdResponse2;
                }
                objectRef.element = t;
                TotalLossIdResponse totalLossIdResponse4 = (TotalLossIdResponse) objectRef.element;
                String ecaRatingType = totalLossIdResponse4 != null ? totalLossIdResponse4.getEcaRatingType() : null;
                objectRef.element = (ecaRatingType == null || ecaRatingType.length() == 0 || (ecaCategoryType = ((TotalLossIdResponse) objectRef.element).getEcaCategoryType()) == null || ecaCategoryType.length() == 0) ? 0 : (TotalLossIdResponse) objectRef.element;
                ArrayList arrayList2 = new ArrayList();
                for (Object obj2 : list4) {
                    TotalLossIdResponse totalLossIdResponse5 = (TotalLossIdResponse) obj2;
                    if (totalLossIdResponse5.isActive() && (productType = totalLossIdResponse5.getProductType()) != null && productType.isVehicleClaimType()) {
                        arrayList2.add(obj2);
                    }
                }
                ArrayList arrayList3 = arrayList2;
                ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList3, 10));
                int i4 = 0;
                for (Object obj3 : arrayList3) {
                    int i5 = i4 + 1;
                    if (i4 < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    TotalLossIdResponse totalLossIdResponse6 = (TotalLossIdResponse) obj3;
                    String totalLossId = totalLossIdResponse6.getTotalLossId();
                    int i6 = i3;
                    String pickerItemDisplayText = TLValuationDetailModelFactoryKt.getPickerItemDisplayText(totalLossIdResponse6);
                    TotalLossIdResponse totalLossIdResponse7 = (TotalLossIdResponse) objectRef.element;
                    arrayList4.add(new PickerItem(totalLossId, pickerItemDisplayText, totalLossIdResponse6, Intrinsics.areEqual(totalLossIdResponse7 != null ? totalLossIdResponse7.getTotalLossId() : null, totalLossIdResponse6.getTotalLossId())));
                    i3 = i6;
                    i4 = i5;
                }
                i = i3;
                arrayList = arrayList4;
                Iterator it5 = arrayList.iterator();
                do {
                    if (!it5.hasNext()) {
                        next3 = null;
                        break;
                    }
                    next3 = it5.next();
                } while (!((PickerItem) next3).isSelected());
                PickerItem pickerItem2 = (PickerItem) next3;
                if (pickerItem2 != null) {
                    Claim claimInfo = sharedWorkfileModel.getClaimInfo();
                    String carrierCode = (claimInfo == null || (insuranceCompany = claimInfo.getInsuranceCompany()) == null) ? null : insuranceCompany.getCarrierCode();
                    String str8 = carrierCode;
                    if (str8 == null || str8.length() == 0) {
                        throw new CCCException("CarrierCode is required to get Valuation Office profile", null, 2, null);
                    }
                    try {
                        ITLValuationOfficeConfigService iTLValuationOfficeConfigService = this.valuationOfficeConfigService;
                        String totalLossId2 = ((TotalLossIdResponse) pickerItem2.getValue()).getTotalLossId();
                        long workfileId = sharedWorkfileModel.getWorkfileId();
                        anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(list);
                        sharedWorkfileModel2 = sharedWorkfileModel;
                        try {
                            anonymousClass1.L$1 = sharedWorkfileModel2;
                            anonymousClass1.L$2 = vehicleValuationRequest3;
                            str4 = str;
                            try {
                                anonymousClass1.L$3 = str4;
                                anonymousClass1.L$4 = SpillingKt.nullOutSpilledVariable(totalLossIdResponse2);
                                anonymousClass1.L$5 = SpillingKt.nullOutSpilledVariable(objectRef);
                                anonymousClass1.L$6 = arrayList;
                                anonymousClass1.L$7 = pickerItem2;
                                anonymousClass1.L$8 = SpillingKt.nullOutSpilledVariable(carrierCode);
                                z3 = z;
                                try {
                                    anonymousClass1.Z$0 = z3;
                                    anonymousClass1.label = 1;
                                    Object objOnCurrentValuationOfficeChanged = iTLValuationOfficeConfigService.onCurrentValuationOfficeChanged(totalLossId2, workfileId, anonymousClass1);
                                    if (objOnCurrentValuationOfficeChanged == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    vehicleValuationRequest2 = vehicleValuationRequest3;
                                    z4 = z3;
                                    pickerItem = pickerItem2;
                                    sharedWorkfileModel3 = sharedWorkfileModel2;
                                    str5 = str4;
                                    list3 = arrayList;
                                    obj = objOnCurrentValuationOfficeChanged;
                                } catch (Exception e) {
                                    e = e;
                                    pickerItem = pickerItem2;
                                    if (!ExceptionUtilKt.isCancellationError(e)) {
                                        TracerKt.getTracerX().traceError("Failed to switch to valuation office: " + ((TotalLossIdResponse) pickerItem.getValue()).getTotalLossId(), e);
                                        throw e;
                                    }
                                    list2 = arrayList;
                                    z2 = z3;
                                    str3 = str4;
                                    valuationOfficeConfig = null;
                                }
                            } catch (Exception e2) {
                                e = e2;
                                z3 = z;
                            }
                        } catch (Exception e3) {
                            e = e3;
                            z3 = z;
                            str4 = str;
                            pickerItem = pickerItem2;
                            if (!ExceptionUtilKt.isCancellationError(e)) {
                                TracerKt.getTracerX().traceError("Failed to switch to valuation office: " + ((TotalLossIdResponse) pickerItem.getValue()).getTotalLossId(), e);
                                throw e;
                            }
                            list2 = arrayList;
                            z2 = z3;
                            str3 = str4;
                            valuationOfficeConfig = null;
                            str2 = null;
                            if (valuationOfficeConfig != null) {
                                calculationTaxType = str2;
                            } else {
                                calculationTaxType = str2;
                            }
                            it = list2.iterator();
                            do {
                                if (it.hasNext()) {
                                    next5 = str2;
                                    break;
                                }
                                next5 = it.next();
                            } while (!((PickerItem) next5).isSelected());
                            z5 = z2;
                            DropDownFieldProperty dropDownFieldProperty = new DropDownFieldProperty("valuationUserId", "Name / User ID", (PickerItem) next5, (String) null, list2, true, !z2, z5, false, false, (FormFieldValidationError) null, 512, (DefaultConstructorMarker) null);
                            if (vehicleValuationRequest3 != null) {
                                vehicleOwnerContact = sharedWorkfileModel2.getVehicleOwnerContact();
                                if (vehicleOwnerContact != null) {
                                    zip = str2;
                                } else {
                                    zip = str2;
                                }
                                if (zip == null) {
                                    str6 = "";
                                } else {
                                    str6 = zip;
                                }
                            } else {
                                vehicleOwnerContact = sharedWorkfileModel2.getVehicleOwnerContact();
                                if (vehicleOwnerContact != null) {
                                    zip = str2;
                                } else {
                                    zip = str2;
                                }
                                if (zip == null) {
                                    str6 = "";
                                } else {
                                    str6 = zip;
                                }
                            }
                            FormFieldProperty formFieldProperty = new FormFieldProperty("zipWhereGaraged", "Zip Where Garaged", (Object) str6, str6, (String) null, true, Boxing.boxInt(i), (Object) null, (Object) null, !z5, z5, false, false, (FormFieldValidationError) null, (LocalDateTime) null, false, (String) null, 77952, (DefaultConstructorMarker) null);
                            Companion companion = INSTANCE;
                            DropDownFieldProperty<TotalLossCalculationTaxType> dropDownFieldPropertyConfigureTaxType = companion.configureTaxType(calculationTaxType, z5);
                            selectedItem = dropDownFieldPropertyConfigureTaxType.getSelectedItem();
                            if (selectedItem != null) {
                                value = selectedItem.getValue();
                            } else {
                                totalLossCalculationTaxType = str2;
                            }
                            if (vehicleValuationRequest3 != null) {
                                totalLossCalculationTaxType = value;
                                totalLossCalculationTaxType = value;
                                doubleOrNull = str2;
                            } else {
                                totalLossCalculationTaxType = value;
                                totalLossCalculationTaxType = value;
                                doubleOrNull = str2;
                            }
                            NumericFormFieldProperty<Double> numericFormFieldPropertyConfigureTaxRate = companion.configureTaxRate(calculationTaxType, totalLossCalculationTaxType, doubleOrNull, z5);
                            if (vehicleValuationRequest3 != null) {
                                zIsLeasedVehicle = vehicleValuationRequest3.isLeasedVehicle();
                            } else {
                                zIsLeasedVehicle = false;
                            }
                            if (z5) {
                                z6 = false;
                            } else {
                                z6 = false;
                            }
                            if (calculationTaxType != TotalLossCalculationTaxType.MANUAL) {
                                z7 = true;
                            } else {
                                z7 = false;
                            }
                            ToggleSwitchFormFieldProperty toggleSwitchFormFieldProperty = new ToggleSwitchFormFieldProperty("isLeasedVehicle", "Leased vehicle", zIsLeasedVehicle, z6, z5, z7);
                            if (vehicleValuationRequest3 != null) {
                                zIsThirdParty = vehicleValuationRequest3.isThirdParty();
                            } else {
                                zIsThirdParty = false;
                            }
                            if (z5) {
                                z8 = false;
                            } else {
                                z8 = false;
                            }
                            if (calculationTaxType != TotalLossCalculationTaxType.MANUAL) {
                                z9 = true;
                            } else {
                                z9 = false;
                            }
                            ToggleSwitchFormFieldProperty toggleSwitchFormFieldProperty2 = new ToggleSwitchFormFieldProperty("isThirdParty", "Third party", zIsThirdParty, z8, z5, z9);
                            if (vehicleValuationRequest3 != null) {
                                zIsSendDeductible = vehicleValuationRequest3.isSendDeductible();
                            } else {
                                zIsSendDeductible = false;
                            }
                            if (z5) {
                                z10 = false;
                            } else {
                                z10 = false;
                            }
                            ToggleSwitchFormFieldProperty toggleSwitchFormFieldProperty3 = new ToggleSwitchFormFieldProperty("sendDeductibleAsAdjustment", "Send deductible as an Adjustment", zIsSendDeductible, z10, z5, sharedWorkfileModel2.getPrimaryContact().isVehicleOwnerOrInsured());
                            if (vehicleValuationRequest3 != null) {
                                str7 = "";
                            } else {
                                str7 = "";
                            }
                            FormFieldProperty formFieldProperty2 = new FormFieldProperty("valuationRequestNotes", "Valuation request notes", (Object) str7, "", (String) null, false, Boxing.boxInt(1000), (Object) null, (Object) null, !z5, z5, false, false, (FormFieldValidationError) null, (LocalDateTime) null, true, (String) null, 96384, (DefaultConstructorMarker) null);
                            if (vehicleValuationRequest3 != null) {
                                instructions = vehicleValuationRequest3.getInstructions();
                            } else {
                                instructions = str2;
                            }
                            FormFieldProperty formFieldProperty3 = new FormFieldProperty("specialInstructionsToCCC", "Special instructions to CCC", (Object) instructions, "", (String) null, false, Boxing.boxInt(15), (Object) null, (Object) null, !z5, z5, false, false, (FormFieldValidationError) null, (LocalDateTime) null, true, (String) null, 96384, (DefaultConstructorMarker) null);
                            if (vehicleValuationRequest3 != null) {
                                z11 = true;
                            } else {
                                z11 = false;
                            }
                            return new TLValuationDetailModel("Valuation Details", formFieldProperty, (DropDownFieldProperty) dropDownFieldPropertyConfigureTaxType, (NumericFormFieldProperty) numericFormFieldPropertyConfigureTaxRate, toggleSwitchFormFieldProperty, toggleSwitchFormFieldProperty2, toggleSwitchFormFieldProperty3, formFieldProperty2, formFieldProperty3, dropDownFieldProperty, false, false, z11, (String) null, str3, 10240, (DefaultConstructorMarker) null);
                        }
                    } catch (Exception e4) {
                        e = e4;
                        sharedWorkfileModel2 = sharedWorkfileModel;
                    }
                } else {
                    sharedWorkfileModel2 = sharedWorkfileModel;
                    str2 = null;
                    list2 = arrayList;
                    valuationOfficeConfig = null;
                    z2 = z;
                    str3 = str;
                }
                if (valuationOfficeConfig != null || (tlUserProfile = valuationOfficeConfig.getTlUserProfile()) == null) {
                    calculationTaxType = str2;
                } else {
                    calculationTaxType = tlUserProfile.getCalculationTaxType();
                }
                it = list2.iterator();
                do {
                    if (it.hasNext()) {
                        next5 = str2;
                        break;
                    }
                    next5 = it.next();
                } while (!((PickerItem) next5).isSelected());
                z5 = z2;
                DropDownFieldProperty dropDownFieldProperty2 = new DropDownFieldProperty("valuationUserId", "Name / User ID", (PickerItem) next5, (String) null, list2, true, !z2, z5, false, false, (FormFieldValidationError) null, 512, (DefaultConstructorMarker) null);
                if (vehicleValuationRequest3 != null || (zip = vehicleValuationRequest3.getZip()) == null) {
                    vehicleOwnerContact = sharedWorkfileModel2.getVehicleOwnerContact();
                    if (vehicleOwnerContact != null || (primaryAddress = vehicleOwnerContact.getPrimaryAddress()) == null) {
                        zip = str2;
                    } else {
                        zip = primaryAddress.getZip();
                    }
                    if (zip == null) {
                        str6 = "";
                    } else {
                        str6 = zip;
                    }
                } else {
                    str6 = zip;
                }
                FormFieldProperty formFieldProperty4 = new FormFieldProperty("zipWhereGaraged", "Zip Where Garaged", (Object) str6, str6, (String) null, true, Boxing.boxInt(i), (Object) null, (Object) null, !z5, z5, false, false, (FormFieldValidationError) null, (LocalDateTime) null, false, (String) null, 77952, (DefaultConstructorMarker) null);
                Companion companion2 = INSTANCE;
                DropDownFieldProperty<TotalLossCalculationTaxType> dropDownFieldPropertyConfigureTaxType2 = companion2.configureTaxType(calculationTaxType, z5);
                selectedItem = dropDownFieldPropertyConfigureTaxType2.getSelectedItem();
                if (selectedItem != null) {
                    value = selectedItem.getValue();
                } else {
                    totalLossCalculationTaxType = str2;
                }
                if (vehicleValuationRequest3 != null || (userTax = vehicleValuationRequest3.getUserTax()) == null) {
                    totalLossCalculationTaxType = value;
                    totalLossCalculationTaxType = value;
                    doubleOrNull = str2;
                } else {
                    totalLossCalculationTaxType = value;
                    doubleOrNull = StringsKt.toDoubleOrNull(userTax);
                }
                NumericFormFieldProperty<Double> numericFormFieldPropertyConfigureTaxRate2 = companion2.configureTaxRate(calculationTaxType, totalLossCalculationTaxType, doubleOrNull, z5);
                if (vehicleValuationRequest3 != null) {
                    zIsLeasedVehicle = vehicleValuationRequest3.isLeasedVehicle();
                } else {
                    zIsLeasedVehicle = false;
                }
                if (z5 || calculationTaxType == TotalLossCalculationTaxType.MANUAL) {
                    z6 = false;
                } else {
                    z6 = true;
                }
                if (calculationTaxType != TotalLossCalculationTaxType.MANUAL) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                ToggleSwitchFormFieldProperty toggleSwitchFormFieldProperty4 = new ToggleSwitchFormFieldProperty("isLeasedVehicle", "Leased vehicle", zIsLeasedVehicle, z6, z5, z7);
                if (vehicleValuationRequest3 != null) {
                    zIsThirdParty = vehicleValuationRequest3.isThirdParty();
                } else {
                    zIsThirdParty = false;
                }
                if (z5 || calculationTaxType == TotalLossCalculationTaxType.MANUAL) {
                    z8 = false;
                } else {
                    z8 = true;
                }
                if (calculationTaxType != TotalLossCalculationTaxType.MANUAL) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                ToggleSwitchFormFieldProperty toggleSwitchFormFieldProperty5 = new ToggleSwitchFormFieldProperty("isThirdParty", "Third party", zIsThirdParty, z8, z5, z9);
                if (vehicleValuationRequest3 != null) {
                    zIsSendDeductible = vehicleValuationRequest3.isSendDeductible();
                } else {
                    zIsSendDeductible = false;
                }
                if (z5 || !sharedWorkfileModel2.getPrimaryContact().isVehicleOwnerOrInsured()) {
                    z10 = false;
                } else {
                    z10 = true;
                }
                ToggleSwitchFormFieldProperty toggleSwitchFormFieldProperty6 = new ToggleSwitchFormFieldProperty("sendDeductibleAsAdjustment", "Send deductible as an Adjustment", zIsSendDeductible, z10, z5, sharedWorkfileModel2.getPrimaryContact().isVehicleOwnerOrInsured());
                if (vehicleValuationRequest3 != null || (quickCommNoteText = vehicleValuationRequest3.getQuickCommNoteText()) == null) {
                    str7 = "";
                } else {
                    str7 = quickCommNoteText;
                }
                FormFieldProperty formFieldProperty5 = new FormFieldProperty("valuationRequestNotes", "Valuation request notes", (Object) str7, "", (String) null, false, Boxing.boxInt(1000), (Object) null, (Object) null, !z5, z5, false, false, (FormFieldValidationError) null, (LocalDateTime) null, true, (String) null, 96384, (DefaultConstructorMarker) null);
                if (vehicleValuationRequest3 != null) {
                    instructions = vehicleValuationRequest3.getInstructions();
                } else {
                    instructions = str2;
                }
                FormFieldProperty formFieldProperty6 = new FormFieldProperty("specialInstructionsToCCC", "Special instructions to CCC", (Object) instructions, "", (String) null, false, Boxing.boxInt(15), (Object) null, (Object) null, !z5, z5, false, false, (FormFieldValidationError) null, (LocalDateTime) null, true, (String) null, 96384, (DefaultConstructorMarker) null);
                if (vehicleValuationRequest3 != null) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                return new TLValuationDetailModel("Valuation Details", formFieldProperty4, (DropDownFieldProperty) dropDownFieldPropertyConfigureTaxType2, (NumericFormFieldProperty) numericFormFieldPropertyConfigureTaxRate2, toggleSwitchFormFieldProperty4, toggleSwitchFormFieldProperty5, toggleSwitchFormFieldProperty6, formFieldProperty5, formFieldProperty6, dropDownFieldProperty2, false, false, z11, (String) null, str3, 10240, (DefaultConstructorMarker) null);
            }
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            z4 = anonymousClass1.Z$0;
            pickerItem = (PickerItem) anonymousClass1.L$7;
            list3 = (List) anonymousClass1.L$6;
            str5 = (String) anonymousClass1.L$3;
            vehicleValuationRequest2 = (VehicleValuationRequest) anonymousClass1.L$2;
            sharedWorkfileModel3 = (SharedWorkfileModel) anonymousClass1.L$1;
            try {
                ResultKt.throwOnFailure(obj);
                i = 10;
            } catch (Exception e5) {
                e = e5;
                arrayList = list3;
                i = 10;
                str4 = str5;
                sharedWorkfileModel2 = sharedWorkfileModel3;
                z3 = z4;
                vehicleValuationRequest3 = vehicleValuationRequest2;
                if (!ExceptionUtilKt.isCancellationError(e)) {
                    TracerKt.getTracerX().traceError("Failed to switch to valuation office: " + ((TotalLossIdResponse) pickerItem.getValue()).getTotalLossId(), e);
                    throw e;
                }
                list2 = arrayList;
                z2 = z3;
                str3 = str4;
                valuationOfficeConfig = null;
                str2 = null;
                if (valuationOfficeConfig != null) {
                    calculationTaxType = str2;
                } else {
                    calculationTaxType = str2;
                }
                it = list2.iterator();
                do {
                    if (it.hasNext()) {
                        next5 = str2;
                        break;
                    }
                    next5 = it.next();
                } while (!((PickerItem) next5).isSelected());
                z5 = z2;
                DropDownFieldProperty dropDownFieldProperty3 = new DropDownFieldProperty("valuationUserId", "Name / User ID", (PickerItem) next5, (String) null, list2, true, !z2, z5, false, false, (FormFieldValidationError) null, 512, (DefaultConstructorMarker) null);
                if (vehicleValuationRequest3 != null) {
                    vehicleOwnerContact = sharedWorkfileModel2.getVehicleOwnerContact();
                    if (vehicleOwnerContact != null) {
                        zip = str2;
                    } else {
                        zip = str2;
                    }
                    if (zip == null) {
                        str6 = "";
                    } else {
                        str6 = zip;
                    }
                } else {
                    vehicleOwnerContact = sharedWorkfileModel2.getVehicleOwnerContact();
                    if (vehicleOwnerContact != null) {
                        zip = str2;
                    } else {
                        zip = str2;
                    }
                    if (zip == null) {
                        str6 = "";
                    } else {
                        str6 = zip;
                    }
                }
                FormFieldProperty formFieldProperty7 = new FormFieldProperty("zipWhereGaraged", "Zip Where Garaged", (Object) str6, str6, (String) null, true, Boxing.boxInt(i), (Object) null, (Object) null, !z5, z5, false, false, (FormFieldValidationError) null, (LocalDateTime) null, false, (String) null, 77952, (DefaultConstructorMarker) null);
                Companion companion3 = INSTANCE;
                DropDownFieldProperty<TotalLossCalculationTaxType> dropDownFieldPropertyConfigureTaxType3 = companion3.configureTaxType(calculationTaxType, z5);
                selectedItem = dropDownFieldPropertyConfigureTaxType3.getSelectedItem();
                if (selectedItem != null) {
                    value = selectedItem.getValue();
                } else {
                    totalLossCalculationTaxType = str2;
                }
                if (vehicleValuationRequest3 != null) {
                    totalLossCalculationTaxType = value;
                    totalLossCalculationTaxType = value;
                    doubleOrNull = str2;
                } else {
                    totalLossCalculationTaxType = value;
                    totalLossCalculationTaxType = value;
                    doubleOrNull = str2;
                }
                NumericFormFieldProperty<Double> numericFormFieldPropertyConfigureTaxRate3 = companion3.configureTaxRate(calculationTaxType, totalLossCalculationTaxType, doubleOrNull, z5);
                if (vehicleValuationRequest3 != null) {
                    zIsLeasedVehicle = vehicleValuationRequest3.isLeasedVehicle();
                } else {
                    zIsLeasedVehicle = false;
                }
                if (z5) {
                    z6 = false;
                } else {
                    z6 = false;
                }
                if (calculationTaxType != TotalLossCalculationTaxType.MANUAL) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                ToggleSwitchFormFieldProperty toggleSwitchFormFieldProperty7 = new ToggleSwitchFormFieldProperty("isLeasedVehicle", "Leased vehicle", zIsLeasedVehicle, z6, z5, z7);
                if (vehicleValuationRequest3 != null) {
                    zIsThirdParty = vehicleValuationRequest3.isThirdParty();
                } else {
                    zIsThirdParty = false;
                }
                if (z5) {
                    z8 = false;
                } else {
                    z8 = false;
                }
                if (calculationTaxType != TotalLossCalculationTaxType.MANUAL) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                ToggleSwitchFormFieldProperty toggleSwitchFormFieldProperty8 = new ToggleSwitchFormFieldProperty("isThirdParty", "Third party", zIsThirdParty, z8, z5, z9);
                if (vehicleValuationRequest3 != null) {
                    zIsSendDeductible = vehicleValuationRequest3.isSendDeductible();
                } else {
                    zIsSendDeductible = false;
                }
                if (z5) {
                    z10 = false;
                } else {
                    z10 = false;
                }
                ToggleSwitchFormFieldProperty toggleSwitchFormFieldProperty9 = new ToggleSwitchFormFieldProperty("sendDeductibleAsAdjustment", "Send deductible as an Adjustment", zIsSendDeductible, z10, z5, sharedWorkfileModel2.getPrimaryContact().isVehicleOwnerOrInsured());
                if (vehicleValuationRequest3 != null) {
                    str7 = "";
                } else {
                    str7 = "";
                }
                FormFieldProperty formFieldProperty8 = new FormFieldProperty("valuationRequestNotes", "Valuation request notes", (Object) str7, "", (String) null, false, Boxing.boxInt(1000), (Object) null, (Object) null, !z5, z5, false, false, (FormFieldValidationError) null, (LocalDateTime) null, true, (String) null, 96384, (DefaultConstructorMarker) null);
                if (vehicleValuationRequest3 != null) {
                    instructions = vehicleValuationRequest3.getInstructions();
                } else {
                    instructions = str2;
                }
                FormFieldProperty formFieldProperty9 = new FormFieldProperty("specialInstructionsToCCC", "Special instructions to CCC", (Object) instructions, "", (String) null, false, Boxing.boxInt(15), (Object) null, (Object) null, !z5, z5, false, false, (FormFieldValidationError) null, (LocalDateTime) null, true, (String) null, 96384, (DefaultConstructorMarker) null);
                if (vehicleValuationRequest3 != null) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                return new TLValuationDetailModel("Valuation Details", formFieldProperty7, (DropDownFieldProperty) dropDownFieldPropertyConfigureTaxType3, (NumericFormFieldProperty) numericFormFieldPropertyConfigureTaxRate3, toggleSwitchFormFieldProperty7, toggleSwitchFormFieldProperty8, toggleSwitchFormFieldProperty9, formFieldProperty8, formFieldProperty9, dropDownFieldProperty3, false, false, z11, (String) null, str3, 10240, (DefaultConstructorMarker) null);
            }
            valuationOfficeConfig = (ValuationOfficeConfig) obj;
            z2 = z4;
            list2 = list3;
            str3 = str5;
            vehicleValuationRequest3 = vehicleValuationRequest2;
            sharedWorkfileModel2 = sharedWorkfileModel3;
        } catch (Exception e6) {
            e = e6;
            arrayList = list3;
            str4 = str5;
            sharedWorkfileModel2 = sharedWorkfileModel3;
            z3 = z4;
            vehicleValuationRequest3 = vehicleValuationRequest2;
            if (!ExceptionUtilKt.isCancellationError(e)) {
                TracerKt.getTracerX().traceError("Failed to switch to valuation office: " + ((TotalLossIdResponse) pickerItem.getValue()).getTotalLossId(), e);
                throw e;
            }
            list2 = arrayList;
            z2 = z3;
            str3 = str4;
            valuationOfficeConfig = null;
        }
        str2 = null;
        if (valuationOfficeConfig != null) {
            calculationTaxType = str2;
        } else {
            calculationTaxType = str2;
        }
        it = list2.iterator();
        do {
            if (it.hasNext()) {
                next5 = str2;
                break;
            }
            next5 = it.next();
        } while (!((PickerItem) next5).isSelected());
        z5 = z2;
        DropDownFieldProperty dropDownFieldProperty4 = new DropDownFieldProperty("valuationUserId", "Name / User ID", (PickerItem) next5, (String) null, list2, true, !z2, z5, false, false, (FormFieldValidationError) null, 512, (DefaultConstructorMarker) null);
        if (vehicleValuationRequest3 != null) {
            vehicleOwnerContact = sharedWorkfileModel2.getVehicleOwnerContact();
            if (vehicleOwnerContact != null) {
                zip = str2;
            } else {
                zip = str2;
            }
            if (zip == null) {
                str6 = "";
            } else {
                str6 = zip;
            }
        } else {
            vehicleOwnerContact = sharedWorkfileModel2.getVehicleOwnerContact();
            if (vehicleOwnerContact != null) {
                zip = str2;
            } else {
                zip = str2;
            }
            if (zip == null) {
                str6 = "";
            } else {
                str6 = zip;
            }
        }
        FormFieldProperty formFieldProperty10 = new FormFieldProperty("zipWhereGaraged", "Zip Where Garaged", (Object) str6, str6, (String) null, true, Boxing.boxInt(i), (Object) null, (Object) null, !z5, z5, false, false, (FormFieldValidationError) null, (LocalDateTime) null, false, (String) null, 77952, (DefaultConstructorMarker) null);
        Companion companion4 = INSTANCE;
        DropDownFieldProperty<TotalLossCalculationTaxType> dropDownFieldPropertyConfigureTaxType4 = companion4.configureTaxType(calculationTaxType, z5);
        selectedItem = dropDownFieldPropertyConfigureTaxType4.getSelectedItem();
        if (selectedItem != null) {
            value = selectedItem.getValue();
        } else {
            totalLossCalculationTaxType = str2;
        }
        if (vehicleValuationRequest3 != null) {
            totalLossCalculationTaxType = value;
            totalLossCalculationTaxType = value;
            doubleOrNull = str2;
        } else {
            totalLossCalculationTaxType = value;
            totalLossCalculationTaxType = value;
            doubleOrNull = str2;
        }
        NumericFormFieldProperty<Double> numericFormFieldPropertyConfigureTaxRate4 = companion4.configureTaxRate(calculationTaxType, totalLossCalculationTaxType, doubleOrNull, z5);
        if (vehicleValuationRequest3 != null) {
            zIsLeasedVehicle = vehicleValuationRequest3.isLeasedVehicle();
        } else {
            zIsLeasedVehicle = false;
        }
        if (z5) {
            z6 = false;
        } else {
            z6 = false;
        }
        if (calculationTaxType != TotalLossCalculationTaxType.MANUAL) {
            z7 = true;
        } else {
            z7 = false;
        }
        ToggleSwitchFormFieldProperty toggleSwitchFormFieldProperty10 = new ToggleSwitchFormFieldProperty("isLeasedVehicle", "Leased vehicle", zIsLeasedVehicle, z6, z5, z7);
        if (vehicleValuationRequest3 != null) {
            zIsThirdParty = vehicleValuationRequest3.isThirdParty();
        } else {
            zIsThirdParty = false;
        }
        if (z5) {
            z8 = false;
        } else {
            z8 = false;
        }
        if (calculationTaxType != TotalLossCalculationTaxType.MANUAL) {
            z9 = true;
        } else {
            z9 = false;
        }
        ToggleSwitchFormFieldProperty toggleSwitchFormFieldProperty11 = new ToggleSwitchFormFieldProperty("isThirdParty", "Third party", zIsThirdParty, z8, z5, z9);
        if (vehicleValuationRequest3 != null) {
            zIsSendDeductible = vehicleValuationRequest3.isSendDeductible();
        } else {
            zIsSendDeductible = false;
        }
        if (z5) {
            z10 = false;
        } else {
            z10 = false;
        }
        ToggleSwitchFormFieldProperty toggleSwitchFormFieldProperty12 = new ToggleSwitchFormFieldProperty("sendDeductibleAsAdjustment", "Send deductible as an Adjustment", zIsSendDeductible, z10, z5, sharedWorkfileModel2.getPrimaryContact().isVehicleOwnerOrInsured());
        if (vehicleValuationRequest3 != null) {
            str7 = "";
        } else {
            str7 = "";
        }
        FormFieldProperty formFieldProperty11 = new FormFieldProperty("valuationRequestNotes", "Valuation request notes", (Object) str7, "", (String) null, false, Boxing.boxInt(1000), (Object) null, (Object) null, !z5, z5, false, false, (FormFieldValidationError) null, (LocalDateTime) null, true, (String) null, 96384, (DefaultConstructorMarker) null);
        if (vehicleValuationRequest3 != null) {
            instructions = vehicleValuationRequest3.getInstructions();
        } else {
            instructions = str2;
        }
        FormFieldProperty formFieldProperty12 = new FormFieldProperty("specialInstructionsToCCC", "Special instructions to CCC", (Object) instructions, "", (String) null, false, Boxing.boxInt(15), (Object) null, (Object) null, !z5, z5, false, false, (FormFieldValidationError) null, (LocalDateTime) null, true, (String) null, 96384, (DefaultConstructorMarker) null);
        if (vehicleValuationRequest3 != null) {
            z11 = true;
        } else {
            z11 = false;
        }
        return new TLValuationDetailModel("Valuation Details", formFieldProperty10, (DropDownFieldProperty) dropDownFieldPropertyConfigureTaxType4, (NumericFormFieldProperty) numericFormFieldPropertyConfigureTaxRate4, toggleSwitchFormFieldProperty10, toggleSwitchFormFieldProperty11, toggleSwitchFormFieldProperty12, formFieldProperty11, formFieldProperty12, dropDownFieldProperty4, false, false, z11, (String) null, str3, 10240, (DefaultConstructorMarker) null);
    }

    /* JADX INFO: compiled from: TLValuationDetailModelFactory.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\b\u001a\u00020\tJ=\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\f2\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/cccis/cccone/rfmobilex/tlvaluation/viewModel/detail/TLValuationDetailModelFactory$Companion;", "", "<init>", "()V", "configureTaxType", "Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/DropDownFieldProperty;", "Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/TotalLossCalculationTaxType;", "calculationTaxType", "isReadOnly", "", "configureTaxRate", "Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/NumericFormFieldProperty;", "", "selectedTaxType", "value", "(Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/TotalLossCalculationTaxType;Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/TotalLossCalculationTaxType;Ljava/lang/Double;Z)Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/NumericFormFieldProperty;", "tlvaluation"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public static /* synthetic */ DropDownFieldProperty configureTaxType$default(Companion companion, TotalLossCalculationTaxType totalLossCalculationTaxType, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                totalLossCalculationTaxType = null;
            }
            return companion.configureTaxType(totalLossCalculationTaxType, z);
        }

        public final DropDownFieldProperty<TotalLossCalculationTaxType> configureTaxType(TotalLossCalculationTaxType calculationTaxType, boolean isReadOnly) {
            Object next;
            List<TotalLossCalculationTaxType> listListOf = CollectionsKt.listOf((Object[]) new TotalLossCalculationTaxType[]{TotalLossCalculationTaxType.AUTOTAX, TotalLossCalculationTaxType.INDIVIDUAL});
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listListOf, 10));
            for (TotalLossCalculationTaxType totalLossCalculationTaxType : listListOf) {
                arrayList.add(new PickerItem(totalLossCalculationTaxType.name(), totalLossCalculationTaxType.toDisplayText(), totalLossCalculationTaxType, totalLossCalculationTaxType == TotalLossCalculationTaxType.AUTOTAX && calculationTaxType == TotalLossCalculationTaxType.INDIVIDUAL));
            }
            ArrayList arrayList2 = arrayList;
            boolean z = calculationTaxType == TotalLossCalculationTaxType.INDIVIDUAL;
            Iterator it = arrayList2.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!((PickerItem) next).isSelected());
            return new DropDownFieldProperty<>("taxType", "Tax type", (PickerItem) next, (String) null, (List) arrayList2, false, z, isReadOnly || !z, false, calculationTaxType != TotalLossCalculationTaxType.NONE, (FormFieldValidationError) null, 1024, (DefaultConstructorMarker) null);
        }

        public static /* synthetic */ NumericFormFieldProperty configureTaxRate$default(Companion companion, TotalLossCalculationTaxType totalLossCalculationTaxType, TotalLossCalculationTaxType totalLossCalculationTaxType2, Double d, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                totalLossCalculationTaxType = null;
            }
            if ((i & 2) != 0) {
                totalLossCalculationTaxType2 = null;
            }
            if ((i & 4) != 0) {
                d = null;
            }
            return companion.configureTaxRate(totalLossCalculationTaxType, totalLossCalculationTaxType2, d, z);
        }

        public final NumericFormFieldProperty<Double> configureTaxRate(TotalLossCalculationTaxType calculationTaxType, TotalLossCalculationTaxType selectedTaxType, Double value, boolean isReadOnly) {
            String strValueOf;
            boolean z = calculationTaxType == TotalLossCalculationTaxType.MANUAL || (calculationTaxType == TotalLossCalculationTaxType.INDIVIDUAL && selectedTaxType == TotalLossCalculationTaxType.INDIVIDUAL);
            double dDoubleValue = value != null ? value.doubleValue() : 0.0d;
            if (value == null || (strValueOf = String.valueOf(value.doubleValue())) == null) {
                strValueOf = "0.00";
            }
            return new NumericFormFieldProperty<>("taxRate", "Tax Rate", (Number) Double.valueOf(dDoubleValue), strValueOf, (String) null, false, (Number) Double.valueOf(0.0d), (Number) Double.valueOf(99.9999d), z, isReadOnly, false, calculationTaxType != TotalLossCalculationTaxType.NONE, (FormFieldValidationError) null, (LocalDateTime) null, false, 13312, (DefaultConstructorMarker) null);
        }
    }
}
