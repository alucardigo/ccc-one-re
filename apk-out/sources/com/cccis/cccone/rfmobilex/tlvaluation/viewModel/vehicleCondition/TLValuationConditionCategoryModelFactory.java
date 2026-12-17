package com.cccis.cccone.rfmobilex.tlvaluation.viewModel.vehicleCondition;

import androidx.core.app.NotificationCompat;
import com.cccis.cccone.constants.EventNames;
import com.cccis.cccone.domainObjects.rfcloud.claim.Claim;
import com.cccis.cccone.domainObjects.rfcloud.claim.WorkfileInsuranceLoss;
import com.cccis.cccone.domainObjects.rfcloud.contact.ContactAddress;
import com.cccis.cccone.domainObjects.rfcloud.contact.ContactType;
import com.cccis.cccone.domainObjects.rfcloud.vehicle.Vehicle;
import com.cccis.cccone.rfmobilex.tlvaluation.domainObjects.ECACategoryVO;
import com.cccis.cccone.rfmobilex.tlvaluation.domainObjects.GetConditionsResponse;
import com.cccis.cccone.rfmobilex.tlvaluation.domainObjects.SearchConditionsDetailRequest;
import com.cccis.cccone.rfmobilex.tlvaluation.domainObjects.SearchConditionsDetailResponse;
import com.cccis.cccone.rfmobilex.tlvaluation.domainObjects.SetConditionsRequest;
import com.cccis.cccone.rfmobilex.tlvaluation.domainObjects.TLMDisplayComponent;
import com.cccis.cccone.rfmobilex.tlvaluation.domainObjects.TotalLossIdResponse;
import com.cccis.cccone.rfmobilex.tlvaluation.domainObjects.ValuationOfficeConfig;
import com.cccis.cccone.rfmobilex.tlvaluation.domainObjects.estimating.EstimatingTotalLossConditionCommentsType;
import com.cccis.cccone.rfmobilex.tlvaluation.domainObjects.vehicle.ECA;
import com.cccis.cccone.rfmobilex.tlvaluation.service.ITLValuationOfficeConfigService;
import com.cccis.cccone.rfmobilex.tlvaluation.service.ITLValuationService;
import com.cccis.cccone.rfmobilex.tlvaluation.viewModel.detail.TLValuationDetailModelFactoryKt;
import com.cccis.cccone.rfmobilex.tlvaluation.viewModel.vehicleCondition.detail.ConditionRatingConfig;
import com.cccis.cccone.rfmobilex.tlvaluation.viewModel.vehicleCondition.detail.VehicleConditionDetailModel;
import com.cccis.cccone.rfmobilex.tlvaluation.viewModel.vehicleCondition.detail.VehicleConditionRating;
import com.cccis.cccone.rfmobilex.tlvaluation.viewModel.vehicleCondition.detail.VehicleConditionRatingDescriptionModel;
import com.cccis.cccone.rfmobilex.tlvaluation.viewModel.vehicleCondition.detail.VehicleConditionRatingModel;
import com.cccis.cccone.rfmobilex.workfilecommon.SharedWorkfileModel;
import com.cccis.cccone.xrfmobile.core.exceptions.CCCBusinessLogicException;
import com.cccis.cccone.xrfmobile.core.string.String_ExtKt;
import com.cccis.cccone.xrfmobile.core.tracing.TracerKt;
import com.cccis.cccone.xrfmobile.core.ui.componentModel.FormFieldProperty;
import com.cccis.cccone.xrfmobile.core.ui.componentModel.FormFieldValidationError;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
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
import kotlinx.datetime.LocalDateTime;
import kotlinx.datetime.LocalDateTimeKt;

/* JADX INFO: compiled from: TLValuationConditionCategoryModelFactory.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ8\u0010\n\u001a\u00020\u000b2\u000e\u0010\f\u001a\n\u0018\u00010\rj\u0004\u0018\u0001`\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0012H\u0086@¢\u0006\u0002\u0010\u0014J0\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00170\u00162\u0006\u0010\u0018\u001a\u00020\u00192\b\b\u0002\u0010\u001a\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0012H\u0080@¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 H\u0002J \u0010!\u001a\u0004\u0018\u00010\"2\u0006\u0010#\u001a\u00020\u00102\f\u0010$\u001a\b\u0012\u0004\u0012\u00020\"0\u0016H\u0002J>\u0010%\u001a\b\u0012\u0004\u0012\u00020&0\u00162\f\u0010'\u001a\b\u0012\u0004\u0012\u00020(0\u00162\u000e\u0010)\u001a\n\u0012\u0004\u0012\u00020*\u0018\u00010\u00162\b\u0010+\u001a\u0004\u0018\u00010,2\u0006\u0010\u0013\u001a\u00020\u0012H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006-"}, d2 = {"Lcom/cccis/cccone/rfmobilex/tlvaluation/viewModel/vehicleCondition/TLValuationConditionCategoryModelFactory;", "", NotificationCompat.CATEGORY_SERVICE, "Lcom/cccis/cccone/rfmobilex/tlvaluation/service/ITLValuationService;", "valuationOfficeConfigService", "Lcom/cccis/cccone/rfmobilex/tlvaluation/service/ITLValuationOfficeConfigService;", "workfileModel", "Lcom/cccis/cccone/rfmobilex/workfilecommon/SharedWorkfileModel;", "<init>", "(Lcom/cccis/cccone/rfmobilex/tlvaluation/service/ITLValuationService;Lcom/cccis/cccone/rfmobilex/tlvaluation/service/ITLValuationOfficeConfigService;Lcom/cccis/cccone/rfmobilex/workfilecommon/SharedWorkfileModel;)V", "createInstance", "Lcom/cccis/cccone/rfmobilex/tlvaluation/viewModel/vehicleCondition/TLValuationConditionCategoryModel;", "valuationOffice", "Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/TotalLossIdResponse;", "Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/ValuationOfficeProfile;", "zipWhereGaraged", "", "isCompleted", "", "isReadOnly", "(Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/TotalLossIdResponse;Ljava/lang/String;ZZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getVehicleConditionCategories", "", "Lcom/cccis/cccone/rfmobilex/tlvaluation/viewModel/vehicleCondition/detail/VehicleConditionDetailModel;", "valuationOfficeConfig", "Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/ValuationOfficeConfig;", "resetConditions", "getVehicleConditionCategories$tlvaluation", "(Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/ValuationOfficeConfig;ZZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "createOverallCondition", "Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/TLMDisplayComponent;", "conditionSettings", "Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/SearchConditionsDetailResponse;", "getECAByConditionCode", "Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/vehicle/ECA;", "conditionCode", "ecaList", "getRatings", "Lcom/cccis/cccone/rfmobilex/tlvaluation/viewModel/vehicleCondition/detail/VehicleConditionRatingModel;", "ratingsConfig", "Lcom/cccis/cccone/rfmobilex/tlvaluation/viewModel/vehicleCondition/detail/ConditionRatingConfig;", "conditions", "Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/ECACategoryVO;", "selectedRating", "Lcom/cccis/cccone/rfmobilex/tlvaluation/viewModel/vehicleCondition/detail/VehicleConditionRating;", "tlvaluation"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class TLValuationConditionCategoryModelFactory {
    private final ITLValuationService service;
    private final ITLValuationOfficeConfigService valuationOfficeConfigService;
    private final SharedWorkfileModel workfileModel;

    /* JADX INFO: renamed from: com.cccis.cccone.rfmobilex.tlvaluation.viewModel.vehicleCondition.TLValuationConditionCategoryModelFactory$createInstance$1, reason: invalid class name */
    /* JADX INFO: compiled from: TLValuationConditionCategoryModelFactory.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.rfmobilex.tlvaluation.viewModel.vehicleCondition.TLValuationConditionCategoryModelFactory", f = "TLValuationConditionCategoryModelFactory.kt", i = {0, 0, 0, 0, 0, 0, 0, 0}, l = {47}, m = "createInstance", n = {"valuationOffice", "zipWhereGaraged", "config", "categories", "it", "isCompleted", "isReadOnly", "$i$a$-let-TLValuationConditionCategoryModelFactory$createInstance$2"}, nl = {47}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "Z$0", "Z$1", "I$0"}, v = 2)
    static final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        boolean Z$0;
        boolean Z$1;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return TLValuationConditionCategoryModelFactory.this.createInstance(null, null, false, false, this);
        }
    }

    public TLValuationConditionCategoryModelFactory(ITLValuationService service, ITLValuationOfficeConfigService valuationOfficeConfigService, SharedWorkfileModel workfileModel) {
        Intrinsics.checkNotNullParameter(service, "service");
        Intrinsics.checkNotNullParameter(valuationOfficeConfigService, "valuationOfficeConfigService");
        Intrinsics.checkNotNullParameter(workfileModel, "workfileModel");
        this.service = service;
        this.valuationOfficeConfigService = valuationOfficeConfigService;
        this.workfileModel = workfileModel;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:25:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:7:0x001a  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v0, types: [T, java.util.List] */
    public final Object createInstance(TotalLossIdResponse totalLossIdResponse, String str, boolean z, boolean z2, Continuation<? super TLValuationConditionCategoryModel> continuation) throws Exception {
        AnonymousClass1 anonymousClass1;
        Ref.ObjectRef objectRef;
        TotalLossIdResponse totalLossIdResponse2;
        boolean z3;
        String str2;
        boolean z4;
        Ref.ObjectRef objectRef2;
        Ref.ObjectRef objectRef3;
        String str3;
        String totalLossId;
        T t;
        boolean z5 = z;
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
        int i = anonymousClass1.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            ValuationOfficeConfig currentConfig = this.valuationOfficeConfigService.getCurrentConfig();
            objectRef = new Ref.ObjectRef();
            objectRef.element = CollectionsKt.emptyList();
            if (currentConfig != null) {
                anonymousClass1.L$0 = totalLossIdResponse;
                anonymousClass1.L$1 = str;
                anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(currentConfig);
                anonymousClass1.L$3 = objectRef;
                anonymousClass1.L$4 = SpillingKt.nullOutSpilledVariable(currentConfig);
                anonymousClass1.L$5 = objectRef;
                anonymousClass1.Z$0 = z5;
                anonymousClass1.Z$1 = z2;
                anonymousClass1.I$0 = 0;
                anonymousClass1.label = 1;
                Object vehicleConditionCategories$tlvaluation = getVehicleConditionCategories$tlvaluation(currentConfig, z5, z2, anonymousClass1);
                if (vehicleConditionCategories$tlvaluation == coroutine_suspended) {
                    return coroutine_suspended;
                }
                totalLossIdResponse2 = totalLossIdResponse;
                z4 = z2;
                objectRef2 = objectRef;
                objectRef3 = objectRef2;
                str3 = str;
                t = vehicleConditionCategories$tlvaluation;
            } else {
                totalLossIdResponse2 = totalLossIdResponse;
                z3 = z2;
                str2 = str;
            }
            boolean z6 = z5;
            if (totalLossIdResponse2 != null) {
                totalLossId = totalLossIdResponse2.getTotalLossId();
            } else {
                totalLossId = null;
            }
            return new TLValuationConditionCategoryModel((String) null, totalLossId, str2, (List) objectRef.element, (VehicleConditionDetailModel) null, z6, z3, 17, (DefaultConstructorMarker) null);
        }
        if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        int i2 = anonymousClass1.I$0;
        z4 = anonymousClass1.Z$1;
        z5 = anonymousClass1.Z$0;
        objectRef2 = (Ref.ObjectRef) anonymousClass1.L$5;
        objectRef3 = (Ref.ObjectRef) anonymousClass1.L$3;
        str3 = (String) anonymousClass1.L$1;
        totalLossIdResponse2 = (TotalLossIdResponse) anonymousClass1.L$0;
        ResultKt.throwOnFailure(obj);
        t = obj;
        objectRef2.element = t;
        z3 = z4;
        str2 = str3;
        objectRef = objectRef3;
        boolean z7 = z5;
        if (totalLossIdResponse2 != null) {
            totalLossId = totalLossIdResponse2.getTotalLossId();
        } else {
            totalLossId = null;
        }
        return new TLValuationConditionCategoryModel((String) null, totalLossId, str2, (List) objectRef.element, (VehicleConditionDetailModel) null, z7, z3, 17, (DefaultConstructorMarker) null);
    }

    public static /* synthetic */ Object getVehicleConditionCategories$tlvaluation$default(TLValuationConditionCategoryModelFactory tLValuationConditionCategoryModelFactory, ValuationOfficeConfig valuationOfficeConfig, boolean z, boolean z2, Continuation continuation, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return tLValuationConditionCategoryModelFactory.getVehicleConditionCategories$tlvaluation(valuationOfficeConfig, z, z2, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:101:0x02ef  */
    /* JADX WARN: Code duplicated, block: B:103:0x02fb  */
    /* JADX WARN: Code duplicated, block: B:104:0x0300  */
    /* JADX WARN: Code duplicated, block: B:107:0x030d  */
    /* JADX WARN: Code duplicated, block: B:131:0x0365  */
    /* JADX WARN: Code duplicated, block: B:137:0x0385  */
    /* JADX WARN: Code duplicated, block: B:141:0x0396  */
    /* JADX WARN: Code duplicated, block: B:143:0x03a4  */
    /* JADX WARN: Code duplicated, block: B:144:0x03af  */
    /* JADX WARN: Code duplicated, block: B:148:0x03b9 A[LOOP:2: B:139:0x0390->B:148:0x03b9, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:152:0x03c2  */
    /* JADX WARN: Code duplicated, block: B:153:0x03c7  */
    /* JADX WARN: Code duplicated, block: B:156:0x03e3  */
    /* JADX WARN: Code duplicated, block: B:157:0x03ea  */
    /* JADX WARN: Code duplicated, block: B:161:0x03f4  */
    /* JADX WARN: Code duplicated, block: B:166:0x0431  */
    /* JADX WARN: Code duplicated, block: B:168:0x0437  */
    /* JADX WARN: Code duplicated, block: B:170:0x0445  */
    /* JADX WARN: Code duplicated, block: B:171:0x044a  */
    /* JADX WARN: Code duplicated, block: B:182:0x02d2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:185:0x02bf A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:188:0x04a8 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:194:0x03be A[EDGE_INSN: B:194:0x03be->B:150:0x03be BREAK  A[LOOP:2: B:139:0x0390->B:148:0x03b9], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:195:0x03bc A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:48:0x0139  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Code duplicated, block: B:82:0x0269  */
    /* JADX WARN: Code duplicated, block: B:83:0x0271  */
    /* JADX WARN: Code duplicated, block: B:85:0x0277  */
    /* JADX WARN: Code duplicated, block: B:86:0x027f  */
    /* JADX WARN: Code duplicated, block: B:90:0x02a1 A[LOOP:3: B:88:0x029b->B:90:0x02a1, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:95:0x02c5  */
    public final Object getVehicleConditionCategories$tlvaluation(ValuationOfficeConfig valuationOfficeConfig, boolean z, boolean z2, Continuation<? super List<VehicleConditionDetailModel>> continuation) throws CCCBusinessLogicException {
        TLValuationConditionCategoryModelFactory$getVehicleConditionCategories$1 tLValuationConditionCategoryModelFactory$getVehicleConditionCategories$1;
        String str;
        int i;
        SearchConditionsDetailRequest searchConditionsDetailRequest;
        ValuationOfficeConfig valuationOfficeConfig2;
        boolean z3;
        Integer num;
        String str2;
        boolean z4;
        WorkfileInsuranceLoss loss;
        String lowerCase;
        String lowerCase2;
        WorkfileInsuranceLoss loss2;
        LocalDateTime lossDateTime;
        boolean z5;
        String str3;
        SearchConditionsDetailResponse searchConditionsDetailResponse;
        int i2;
        String str4;
        ValuationOfficeConfig valuationOfficeConfig3;
        boolean z6;
        GetConditionsResponse getConditionsResponse;
        ArrayList arrayList;
        ArrayList arrayList2;
        Iterator<T> it;
        ArrayList arrayList3;
        ECACategoryVO conditionComponent;
        String ecaTypeCode;
        ECACategoryVO conditionComponent2;
        String ecaTypeDesc;
        GetConditionsResponse getConditionsResponse2;
        ValuationOfficeConfig valuationOfficeConfig4;
        boolean z7;
        ECA eCAByConditionCode;
        Byte bBoxByte;
        Iterator it2;
        Object next;
        TLMDisplayComponent tLMDisplayComponent;
        ECACategoryVO conditionComponent3;
        String upperCase;
        String conditionNotes;
        String conditionNotes2;
        List<ECACategoryVO> childConditionComponents;
        String str5;
        boolean z8;
        List<ECACategoryVO> listListOf;
        ECACategoryVO conditionComponent4;
        String ecaTypeCode2;
        Integer rating;
        if (continuation instanceof TLValuationConditionCategoryModelFactory$getVehicleConditionCategories$1) {
            tLValuationConditionCategoryModelFactory$getVehicleConditionCategories$1 = (TLValuationConditionCategoryModelFactory$getVehicleConditionCategories$1) continuation;
            if ((tLValuationConditionCategoryModelFactory$getVehicleConditionCategories$1.label & Integer.MIN_VALUE) != 0) {
                tLValuationConditionCategoryModelFactory$getVehicleConditionCategories$1.label -= Integer.MIN_VALUE;
            } else {
                tLValuationConditionCategoryModelFactory$getVehicleConditionCategories$1 = new TLValuationConditionCategoryModelFactory$getVehicleConditionCategories$1(this, continuation);
            }
        } else {
            tLValuationConditionCategoryModelFactory$getVehicleConditionCategories$1 = new TLValuationConditionCategoryModelFactory$getVehicleConditionCategories$1(this, continuation);
        }
        Object obj = tLValuationConditionCategoryModelFactory$getVehicleConditionCategories$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = tLValuationConditionCategoryModelFactory$getVehicleConditionCategories$1.label;
        if (i3 == 0) {
            ResultKt.throwOnFailure(obj);
            Claim claimInfo = this.workfileModel.getClaimInfo();
            str = (claimInfo == null || (loss2 = claimInfo.getLoss()) == null || (lossDateTime = loss2.getLossDateTime()) == null) ? null : LocalDateTimeKt.format(lossDateTime, TLValuationDetailModelFactoryKt.getLossDateFormat());
            ContactAddress primaryAddress = this.workfileModel.getPrimaryContact().getPrimaryAddress();
            String stateCode = primaryAddress != null ? primaryAddress.getStateCode() : null;
            Vehicle vehicle = this.workfileModel.getVehicle();
            Integer year = vehicle != null ? vehicle.getYear() : null;
            if (this.workfileModel.getPrimaryContact().getContactType() != ContactType.VehicleOwner) {
                i = 0;
            } else {
                if (stateCode != null) {
                    lowerCase = stateCode.toLowerCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                } else {
                    lowerCase = null;
                }
                if (!Intrinsics.areEqual(lowerCase, "ky")) {
                    if (stateCode != null) {
                        lowerCase2 = stateCode.toLowerCase(Locale.ROOT);
                        Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                    } else {
                        lowerCase2 = null;
                    }
                    if (!Intrinsics.areEqual(lowerCase2, "wv")) {
                        i = 0;
                    }
                }
                i = 1;
            }
            if (str == null || stateCode == null || year == null) {
                TracerKt.getTracerX().traceWarning("Loss Date, State Code and Vehicle Year are required in order to get vehicle condition categories");
                return CollectionsKt.emptyList();
            }
            String userId = valuationOfficeConfig.getTlUserProfile().getUserId();
            Vehicle vehicle2 = this.workfileModel.getVehicle();
            String cccRefID = vehicle2 != null ? vehicle2.getCccRefID() : null;
            int iIntValue = year.intValue();
            Claim claimInfo2 = this.workfileModel.getClaimInfo();
            searchConditionsDetailRequest = new SearchConditionsDetailRequest(stateCode, userId, cccRefID, iIntValue, str, (claimInfo2 == null || (loss = claimInfo2.getLoss()) == null) ? null : loss.getTypeOfLoss());
            ITLValuationOfficeConfigService iTLValuationOfficeConfigService = this.valuationOfficeConfigService;
            valuationOfficeConfig2 = valuationOfficeConfig;
            tLValuationConditionCategoryModelFactory$getVehicleConditionCategories$1.L$0 = valuationOfficeConfig2;
            tLValuationConditionCategoryModelFactory$getVehicleConditionCategories$1.L$1 = SpillingKt.nullOutSpilledVariable(str);
            tLValuationConditionCategoryModelFactory$getVehicleConditionCategories$1.L$2 = SpillingKt.nullOutSpilledVariable(stateCode);
            tLValuationConditionCategoryModelFactory$getVehicleConditionCategories$1.L$3 = SpillingKt.nullOutSpilledVariable(year);
            tLValuationConditionCategoryModelFactory$getVehicleConditionCategories$1.L$4 = SpillingKt.nullOutSpilledVariable(searchConditionsDetailRequest);
            tLValuationConditionCategoryModelFactory$getVehicleConditionCategories$1.Z$0 = z;
            z3 = z2;
            tLValuationConditionCategoryModelFactory$getVehicleConditionCategories$1.Z$1 = z3;
            tLValuationConditionCategoryModelFactory$getVehicleConditionCategories$1.I$0 = i;
            tLValuationConditionCategoryModelFactory$getVehicleConditionCategories$1.label = 1;
            Object conditionSettings = iTLValuationOfficeConfigService.getConditionSettings(searchConditionsDetailRequest, tLValuationConditionCategoryModelFactory$getVehicleConditionCategories$1);
            if (conditionSettings != coroutine_suspended) {
                num = year;
                obj = conditionSettings;
                str2 = stateCode;
                z4 = z;
            }
            return coroutine_suspended;
        }
        if (i3 != 1) {
            if (i3 == 2) {
                i2 = tLValuationConditionCategoryModelFactory$getVehicleConditionCategories$1.I$0;
                z6 = tLValuationConditionCategoryModelFactory$getVehicleConditionCategories$1.Z$1;
                boolean z9 = tLValuationConditionCategoryModelFactory$getVehicleConditionCategories$1.Z$0;
                str3 = (String) tLValuationConditionCategoryModelFactory$getVehicleConditionCategories$1.L$7;
                str4 = (String) tLValuationConditionCategoryModelFactory$getVehicleConditionCategories$1.L$6;
                searchConditionsDetailResponse = (SearchConditionsDetailResponse) tLValuationConditionCategoryModelFactory$getVehicleConditionCategories$1.L$5;
                valuationOfficeConfig3 = (ValuationOfficeConfig) tLValuationConditionCategoryModelFactory$getVehicleConditionCategories$1.L$0;
                ResultKt.throwOnFailure(obj);
                z5 = true;
                Unit unit = Unit.INSTANCE;
                getConditionsResponse = new GetConditionsResponse(0, (String) null, (String) null, (List) null, 15, (DefaultConstructorMarker) null);
                boolean z10 = z6;
                GetConditionsResponse getConditionsResponse3 = getConditionsResponse;
                arrayList = new ArrayList();
                if (searchConditionsDetailResponse.getSingleConditionAdjustment() != null) {
                    arrayList.add(searchConditionsDetailResponse.getSingleConditionAdjustment());
                } else {
                    if (searchConditionsDetailResponse.getOverAllConditionAdjustment() != null) {
                        arrayList.add(searchConditionsDetailResponse.getOverAllConditionAdjustment());
                    } else {
                        arrayList.add(createOverallCondition(searchConditionsDetailResponse));
                    }
                    List<TLMDisplayComponent> listofConditionItems = searchConditionsDetailResponse.getListofConditionItems();
                    arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listofConditionItems, 10));
                    it = listofConditionItems.iterator();
                    while (it.hasNext()) {
                        arrayList2.add((TLMDisplayComponent) it.next());
                    }
                    arrayList.addAll(arrayList2);
                }
                ArrayList arrayList4 = arrayList;
                arrayList3 = new ArrayList();
                for (Object obj2 : arrayList4) {
                    if (((TLMDisplayComponent) obj2).getConditionComponent() != null) {
                        arrayList3.add(obj2);
                    }
                }
                ArrayList<TLMDisplayComponent> arrayList5 = arrayList3;
                ArrayList arrayList6 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList5, 10));
                for (TLMDisplayComponent tLMDisplayComponent2 : arrayList5) {
                    conditionComponent = tLMDisplayComponent2.getConditionComponent();
                    if (conditionComponent != null) {
                        ecaTypeCode = conditionComponent.getEcaTypeCode();
                    } else {
                        ecaTypeCode = null;
                    }
                    boolean zAreEqual = Intrinsics.areEqual(ecaTypeCode, TLValuationConditionCategoryModelFactoryKt.overallECATypeCode);
                    conditionComponent2 = tLMDisplayComponent2.getConditionComponent();
                    if (conditionComponent2 != null) {
                    }
                    throw new CCCBusinessLogicException("ECATypeDesc is missing", 0, null, 6, null);
                }
                return arrayList6;
            }
            if (i3 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i2 = tLValuationConditionCategoryModelFactory$getVehicleConditionCategories$1.I$0;
            z6 = tLValuationConditionCategoryModelFactory$getVehicleConditionCategories$1.Z$1;
            boolean z11 = tLValuationConditionCategoryModelFactory$getVehicleConditionCategories$1.Z$0;
            str3 = (String) tLValuationConditionCategoryModelFactory$getVehicleConditionCategories$1.L$7;
            str4 = (String) tLValuationConditionCategoryModelFactory$getVehicleConditionCategories$1.L$6;
            searchConditionsDetailResponse = (SearchConditionsDetailResponse) tLValuationConditionCategoryModelFactory$getVehicleConditionCategories$1.L$5;
            valuationOfficeConfig3 = (ValuationOfficeConfig) tLValuationConditionCategoryModelFactory$getVehicleConditionCategories$1.L$0;
            ResultKt.throwOnFailure(obj);
            z5 = true;
            getConditionsResponse = (GetConditionsResponse) obj;
            boolean z12 = z6;
            GetConditionsResponse getConditionsResponse4 = getConditionsResponse;
            arrayList = new ArrayList();
            if (searchConditionsDetailResponse.getSingleConditionAdjustment() != null) {
                arrayList.add(searchConditionsDetailResponse.getSingleConditionAdjustment());
            } else {
                if (searchConditionsDetailResponse.getOverAllConditionAdjustment() != null) {
                    arrayList.add(searchConditionsDetailResponse.getOverAllConditionAdjustment());
                } else {
                    arrayList.add(createOverallCondition(searchConditionsDetailResponse));
                }
                List<TLMDisplayComponent> listofConditionItems2 = searchConditionsDetailResponse.getListofConditionItems();
                arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listofConditionItems2, 10));
                it = listofConditionItems2.iterator();
                while (it.hasNext()) {
                    arrayList2.add((TLMDisplayComponent) it.next());
                }
                arrayList.addAll(arrayList2);
            }
            ArrayList arrayList7 = arrayList;
            arrayList3 = new ArrayList();
            while (r9.hasNext()) {
                if (((TLMDisplayComponent) obj2).getConditionComponent() != null) {
                    arrayList3.add(obj2);
                }
            }
            ArrayList<TLMDisplayComponent> arrayList8 = arrayList3;
            ArrayList arrayList9 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList8, 10));
            while (r7.hasNext()) {
                conditionComponent = tLMDisplayComponent2.getConditionComponent();
                if (conditionComponent != null) {
                    ecaTypeCode = conditionComponent.getEcaTypeCode();
                } else {
                    ecaTypeCode = null;
                }
                boolean zAreEqual2 = Intrinsics.areEqual(ecaTypeCode, TLValuationConditionCategoryModelFactoryKt.overallECATypeCode);
                conditionComponent2 = tLMDisplayComponent2.getConditionComponent();
                if (conditionComponent2 != null || (ecaTypeDesc = conditionComponent2.getEcaTypeDesc()) == null) {
                    throw new CCCBusinessLogicException("ECATypeDesc is missing", 0, null, 6, null);
                }
                String ecaTypeCode3 = tLMDisplayComponent2.getConditionComponent().getEcaTypeCode();
                if (ecaTypeCode3 == null) {
                    throw new CCCBusinessLogicException("ECATypeCode is missing for " + tLMDisplayComponent2.getConditionComponent().getEcaTypeDesc(), 0, null, 6, null);
                }
                String str6 = zAreEqual2 ? "OVERALL CONDITION" : ecaTypeDesc;
                String str7 = zAreEqual2 ? str3 : str4;
                if (zAreEqual2) {
                    getConditionsResponse2 = getConditionsResponse4;
                    valuationOfficeConfig4 = valuationOfficeConfig3;
                } else {
                    getConditionsResponse2 = getConditionsResponse4;
                    valuationOfficeConfig4 = valuationOfficeConfig3;
                    boolean z13 = valuationOfficeConfig3.getTlUserProfile().getConditionComments() != EstimatingTotalLossConditionCommentsType.NO ? z5 : false;
                    if (i2 == 0 || !(zAreEqual2 || valuationOfficeConfig4.getTlUserProfile().getConditionComments() == EstimatingTotalLossConditionCommentsType.NO || valuationOfficeConfig4.getTlUserProfile().getConditionComments() == EstimatingTotalLossConditionCommentsType.YES)) {
                        z7 = z5;
                    } else {
                        z7 = false;
                    }
                    eCAByConditionCode = getECAByConditionCode(ecaTypeCode3, getConditionsResponse2.getEcaList());
                    VehicleConditionRating.Companion companion = VehicleConditionRating.INSTANCE;
                    if (eCAByConditionCode != null || (rating = eCAByConditionCode.getRating()) == null) {
                        bBoxByte = null;
                    } else {
                        bBoxByte = Boxing.boxByte((byte) rating.intValue());
                    }
                    VehicleConditionRating vehicleConditionRatingFromRawValue$tlvaluation = companion.fromRawValue$tlvaluation(bBoxByte);
                    it2 = arrayList7.iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it2.next();
                        conditionComponent4 = ((TLMDisplayComponent) next).getConditionComponent();
                        if (conditionComponent4 != null) {
                            ecaTypeCode2 = conditionComponent4.getEcaTypeCode();
                        } else {
                            ecaTypeCode2 = null;
                        }
                        if (Intrinsics.areEqual(ecaTypeCode2, TLValuationConditionCategoryModelFactoryKt.overallECATypeCode)) {
                            break;
                        }
                        it2 = it2;
                    }
                    tLMDisplayComponent = (TLMDisplayComponent) next;
                    if (tLMDisplayComponent != null) {
                        conditionComponent3 = tLMDisplayComponent.getConditionComponent();
                    } else {
                        conditionComponent3 = null;
                    }
                    String upperCase2 = ecaTypeDesc.toUpperCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(upperCase2, "toUpperCase(...)");
                    ECACategoryVO eCACategoryVO = conditionComponent3;
                    upperCase = str6.toUpperCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
                    boolean z14 = !z12;
                    if (eCAByConditionCode != 0) {
                        conditionNotes = eCAByConditionCode.getConditionNotes();
                    } else {
                        conditionNotes = null;
                    }
                    if (eCAByConditionCode != 0 || (conditionNotes2 = eCAByConditionCode.getConditionNotes()) == null) {
                        conditionNotes2 = "";
                    }
                    FormFieldProperty formFieldProperty = new FormFieldProperty("notes", "", (Object) conditionNotes, conditionNotes2, EventNames.Categories.EVENT_CATEGORY_NAME_NOTES, z7, Boxing.boxInt(250), (Object) null, (Object) null, z14, z12, false, z13, (FormFieldValidationError) null, (LocalDateTime) null, true, (String) null, 92544, (DefaultConstructorMarker) null);
                    boolean z15 = z12;
                    boolean z16 = !zAreEqual2;
                    List<ConditionRatingConfig> ratingsConfig = TLValuationConditionCategoryModelFactoryKt.getRatingsConfig(searchConditionsDetailResponse);
                    if (!zAreEqual2 && eCACategoryVO != null) {
                        listListOf = CollectionsKt.listOf(eCACategoryVO);
                        str5 = upperCase;
                        z8 = z5;
                    } else {
                        childConditionComponents = tLMDisplayComponent2.getChildConditionComponents();
                        if (childConditionComponents != null) {
                            str5 = upperCase;
                            z8 = z5;
                            if ((!childConditionComponents.isEmpty()) == z8) {
                                listListOf = tLMDisplayComponent2.getChildConditionComponents();
                            }
                        } else {
                            str5 = upperCase;
                            z8 = z5;
                        }
                        listListOf = CollectionsKt.listOf(tLMDisplayComponent2.getConditionComponent());
                    }
                    arrayList9.add(new VehicleConditionDetailModel(upperCase2, str5, ecaTypeCode3, str7, formFieldProperty, (VehicleConditionDetailModel) null, false, false, vehicleConditionRatingFromRawValue$tlvaluation, (List) getRatings(ratingsConfig, listListOf, vehicleConditionRatingFromRawValue$tlvaluation, z15), z16, false, 2272, (DefaultConstructorMarker) null));
                    getConditionsResponse4 = getConditionsResponse2;
                    z5 = z8;
                    z12 = z15;
                    valuationOfficeConfig3 = valuationOfficeConfig4;
                }
                if (i2 == 0) {
                    z7 = z5;
                } else {
                    z7 = z5;
                }
                eCAByConditionCode = getECAByConditionCode(ecaTypeCode3, getConditionsResponse2.getEcaList());
                VehicleConditionRating.Companion companion2 = VehicleConditionRating.INSTANCE;
                if (eCAByConditionCode != null) {
                    bBoxByte = null;
                } else {
                    bBoxByte = null;
                }
                VehicleConditionRating vehicleConditionRatingFromRawValue$tlvaluation2 = companion2.fromRawValue$tlvaluation(bBoxByte);
                it2 = arrayList7.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it2.next();
                    conditionComponent4 = ((TLMDisplayComponent) next).getConditionComponent();
                    if (conditionComponent4 != null) {
                        ecaTypeCode2 = conditionComponent4.getEcaTypeCode();
                    } else {
                        ecaTypeCode2 = null;
                    }
                    if (Intrinsics.areEqual(ecaTypeCode2, TLValuationConditionCategoryModelFactoryKt.overallECATypeCode)) {
                        break;
                        break;
                    }
                    it2 = it2;
                }
                tLMDisplayComponent = (TLMDisplayComponent) next;
                if (tLMDisplayComponent != null) {
                    conditionComponent3 = tLMDisplayComponent.getConditionComponent();
                } else {
                    conditionComponent3 = null;
                }
                String upperCase3 = ecaTypeDesc.toUpperCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(upperCase3, "toUpperCase(...)");
                ECACategoryVO eCACategoryVO2 = conditionComponent3;
                upperCase = str6.toUpperCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
                boolean z17 = !z12;
                if (eCAByConditionCode != 0) {
                    conditionNotes = eCAByConditionCode.getConditionNotes();
                } else {
                    conditionNotes = null;
                }
                if (eCAByConditionCode != 0) {
                    conditionNotes2 = "";
                } else {
                    conditionNotes2 = "";
                }
                FormFieldProperty formFieldProperty2 = new FormFieldProperty("notes", "", (Object) conditionNotes, conditionNotes2, EventNames.Categories.EVENT_CATEGORY_NAME_NOTES, z7, Boxing.boxInt(250), (Object) null, (Object) null, z17, z12, false, z13, (FormFieldValidationError) null, (LocalDateTime) null, true, (String) null, 92544, (DefaultConstructorMarker) null);
                boolean z18 = z12;
                boolean z19 = !zAreEqual2;
                List<ConditionRatingConfig> ratingsConfig2 = TLValuationConditionCategoryModelFactoryKt.getRatingsConfig(searchConditionsDetailResponse);
                if (!zAreEqual2) {
                    childConditionComponents = tLMDisplayComponent2.getChildConditionComponents();
                    if (childConditionComponents != null) {
                        str5 = upperCase;
                        z8 = z5;
                        if ((!childConditionComponents.isEmpty()) == z8) {
                            listListOf = tLMDisplayComponent2.getChildConditionComponents();
                        }
                    } else {
                        str5 = upperCase;
                        z8 = z5;
                    }
                    listListOf = CollectionsKt.listOf(tLMDisplayComponent2.getConditionComponent());
                } else {
                    childConditionComponents = tLMDisplayComponent2.getChildConditionComponents();
                    if (childConditionComponents != null) {
                        str5 = upperCase;
                        z8 = z5;
                        if ((!childConditionComponents.isEmpty()) == z8) {
                            listListOf = tLMDisplayComponent2.getChildConditionComponents();
                        }
                    } else {
                        str5 = upperCase;
                        z8 = z5;
                    }
                    listListOf = CollectionsKt.listOf(tLMDisplayComponent2.getConditionComponent());
                }
                arrayList9.add(new VehicleConditionDetailModel(upperCase3, str5, ecaTypeCode3, str7, formFieldProperty2, (VehicleConditionDetailModel) null, false, false, vehicleConditionRatingFromRawValue$tlvaluation2, (List) getRatings(ratingsConfig2, listListOf, vehicleConditionRatingFromRawValue$tlvaluation2, z18), z19, false, 2272, (DefaultConstructorMarker) null));
                getConditionsResponse4 = getConditionsResponse2;
                z5 = z8;
                z12 = z18;
                valuationOfficeConfig3 = valuationOfficeConfig4;
            }
            return arrayList9;
        }
        i = tLValuationConditionCategoryModelFactory$getVehicleConditionCategories$1.I$0;
        boolean z20 = tLValuationConditionCategoryModelFactory$getVehicleConditionCategories$1.Z$1;
        z4 = tLValuationConditionCategoryModelFactory$getVehicleConditionCategories$1.Z$0;
        SearchConditionsDetailRequest searchConditionsDetailRequest2 = (SearchConditionsDetailRequest) tLValuationConditionCategoryModelFactory$getVehicleConditionCategories$1.L$4;
        num = (Integer) tLValuationConditionCategoryModelFactory$getVehicleConditionCategories$1.L$3;
        String str8 = (String) tLValuationConditionCategoryModelFactory$getVehicleConditionCategories$1.L$2;
        str = (String) tLValuationConditionCategoryModelFactory$getVehicleConditionCategories$1.L$1;
        ValuationOfficeConfig valuationOfficeConfig5 = (ValuationOfficeConfig) tLValuationConditionCategoryModelFactory$getVehicleConditionCategories$1.L$0;
        ResultKt.throwOnFailure(obj);
        valuationOfficeConfig2 = valuationOfficeConfig5;
        str2 = str8;
        z3 = z20;
        searchConditionsDetailRequest = searchConditionsDetailRequest2;
        SearchConditionsDetailResponse searchConditionsDetailResponse2 = (SearchConditionsDetailResponse) obj;
        ITLValuationService iTLValuationService = this.service;
        z5 = true;
        str3 = "Quickly set the condition rating for all categories to the option selected below.  Condition rating for individual categories can be modified after selecting an overall condition.";
        if (z4) {
            SetConditionsRequest setConditionsRequest = new SetConditionsRequest(0, (String) null, (String) null, (List) null, 15, (DefaultConstructorMarker) null);
            tLValuationConditionCategoryModelFactory$getVehicleConditionCategories$1.L$0 = valuationOfficeConfig2;
            tLValuationConditionCategoryModelFactory$getVehicleConditionCategories$1.L$1 = SpillingKt.nullOutSpilledVariable(str);
            tLValuationConditionCategoryModelFactory$getVehicleConditionCategories$1.L$2 = SpillingKt.nullOutSpilledVariable(str2);
            tLValuationConditionCategoryModelFactory$getVehicleConditionCategories$1.L$3 = SpillingKt.nullOutSpilledVariable(num);
            tLValuationConditionCategoryModelFactory$getVehicleConditionCategories$1.L$4 = SpillingKt.nullOutSpilledVariable(searchConditionsDetailRequest);
            tLValuationConditionCategoryModelFactory$getVehicleConditionCategories$1.L$5 = searchConditionsDetailResponse2;
            tLValuationConditionCategoryModelFactory$getVehicleConditionCategories$1.L$6 = "Please specify a condition rating. Select an option to view the rating description.";
            tLValuationConditionCategoryModelFactory$getVehicleConditionCategories$1.L$7 = "Quickly set the condition rating for all categories to the option selected below.  Condition rating for individual categories can be modified after selecting an overall condition.";
            tLValuationConditionCategoryModelFactory$getVehicleConditionCategories$1.Z$0 = z4;
            tLValuationConditionCategoryModelFactory$getVehicleConditionCategories$1.Z$1 = z3;
            tLValuationConditionCategoryModelFactory$getVehicleConditionCategories$1.I$0 = i;
            tLValuationConditionCategoryModelFactory$getVehicleConditionCategories$1.label = 2;
            if (iTLValuationService.setConditions(setConditionsRequest, tLValuationConditionCategoryModelFactory$getVehicleConditionCategories$1) != coroutine_suspended) {
                searchConditionsDetailResponse = searchConditionsDetailResponse2;
                i2 = i;
                str4 = "Please specify a condition rating. Select an option to view the rating description.";
                valuationOfficeConfig3 = valuationOfficeConfig2;
                z6 = z3;
                Unit unit2 = Unit.INSTANCE;
                getConditionsResponse = new GetConditionsResponse(0, (String) null, (String) null, (List) null, 15, (DefaultConstructorMarker) null);
                boolean z110 = z6;
                GetConditionsResponse getConditionsResponse5 = getConditionsResponse;
                arrayList = new ArrayList();
                if (searchConditionsDetailResponse.getSingleConditionAdjustment() != null) {
                    arrayList.add(searchConditionsDetailResponse.getSingleConditionAdjustment());
                } else {
                    if (searchConditionsDetailResponse.getOverAllConditionAdjustment() != null) {
                        arrayList.add(searchConditionsDetailResponse.getOverAllConditionAdjustment());
                    } else {
                        arrayList.add(createOverallCondition(searchConditionsDetailResponse));
                    }
                    List<TLMDisplayComponent> listofConditionItems3 = searchConditionsDetailResponse.getListofConditionItems();
                    arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listofConditionItems3, 10));
                    it = listofConditionItems3.iterator();
                    while (it.hasNext()) {
                        arrayList2.add((TLMDisplayComponent) it.next());
                    }
                    arrayList.addAll(arrayList2);
                }
                ArrayList arrayList10 = arrayList;
                arrayList3 = new ArrayList();
                while (r9.hasNext()) {
                    if (((TLMDisplayComponent) obj2).getConditionComponent() != null) {
                        arrayList3.add(obj2);
                    }
                }
                ArrayList<TLMDisplayComponent> arrayList11 = arrayList3;
                ArrayList arrayList12 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList11, 10));
                while (r7.hasNext()) {
                    conditionComponent = tLMDisplayComponent2.getConditionComponent();
                    if (conditionComponent != null) {
                        ecaTypeCode = conditionComponent.getEcaTypeCode();
                    } else {
                        ecaTypeCode = null;
                    }
                    boolean zAreEqual3 = Intrinsics.areEqual(ecaTypeCode, TLValuationConditionCategoryModelFactoryKt.overallECATypeCode);
                    conditionComponent2 = tLMDisplayComponent2.getConditionComponent();
                    if (conditionComponent2 != null) {
                    }
                    throw new CCCBusinessLogicException("ECATypeDesc is missing", 0, null, 6, null);
                }
                return arrayList12;
            }
        } else {
            tLValuationConditionCategoryModelFactory$getVehicleConditionCategories$1.L$0 = valuationOfficeConfig2;
            tLValuationConditionCategoryModelFactory$getVehicleConditionCategories$1.L$1 = SpillingKt.nullOutSpilledVariable(str);
            tLValuationConditionCategoryModelFactory$getVehicleConditionCategories$1.L$2 = SpillingKt.nullOutSpilledVariable(str2);
            tLValuationConditionCategoryModelFactory$getVehicleConditionCategories$1.L$3 = SpillingKt.nullOutSpilledVariable(num);
            tLValuationConditionCategoryModelFactory$getVehicleConditionCategories$1.L$4 = SpillingKt.nullOutSpilledVariable(searchConditionsDetailRequest);
            tLValuationConditionCategoryModelFactory$getVehicleConditionCategories$1.L$5 = searchConditionsDetailResponse2;
            tLValuationConditionCategoryModelFactory$getVehicleConditionCategories$1.L$6 = "Please specify a condition rating. Select an option to view the rating description.";
            tLValuationConditionCategoryModelFactory$getVehicleConditionCategories$1.L$7 = "Quickly set the condition rating for all categories to the option selected below.  Condition rating for individual categories can be modified after selecting an overall condition.";
            tLValuationConditionCategoryModelFactory$getVehicleConditionCategories$1.Z$0 = z4;
            tLValuationConditionCategoryModelFactory$getVehicleConditionCategories$1.Z$1 = z3;
            tLValuationConditionCategoryModelFactory$getVehicleConditionCategories$1.I$0 = i;
            tLValuationConditionCategoryModelFactory$getVehicleConditionCategories$1.label = 3;
            Object conditions = iTLValuationService.getConditions(tLValuationConditionCategoryModelFactory$getVehicleConditionCategories$1);
            if (conditions != coroutine_suspended) {
                searchConditionsDetailResponse = searchConditionsDetailResponse2;
                obj = conditions;
                i2 = i;
                str4 = "Please specify a condition rating. Select an option to view the rating description.";
                valuationOfficeConfig3 = valuationOfficeConfig2;
                z6 = z3;
                getConditionsResponse = (GetConditionsResponse) obj;
                boolean z111 = z6;
                GetConditionsResponse getConditionsResponse6 = getConditionsResponse;
                arrayList = new ArrayList();
                if (searchConditionsDetailResponse.getSingleConditionAdjustment() != null) {
                    arrayList.add(searchConditionsDetailResponse.getSingleConditionAdjustment());
                } else {
                    if (searchConditionsDetailResponse.getOverAllConditionAdjustment() != null) {
                        arrayList.add(searchConditionsDetailResponse.getOverAllConditionAdjustment());
                    } else {
                        arrayList.add(createOverallCondition(searchConditionsDetailResponse));
                    }
                    List<TLMDisplayComponent> listofConditionItems4 = searchConditionsDetailResponse.getListofConditionItems();
                    arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listofConditionItems4, 10));
                    it = listofConditionItems4.iterator();
                    while (it.hasNext()) {
                        arrayList2.add((TLMDisplayComponent) it.next());
                    }
                    arrayList.addAll(arrayList2);
                }
                ArrayList arrayList13 = arrayList;
                arrayList3 = new ArrayList();
                while (r9.hasNext()) {
                    if (((TLMDisplayComponent) obj2).getConditionComponent() != null) {
                        arrayList3.add(obj2);
                    }
                }
                ArrayList<TLMDisplayComponent> arrayList14 = arrayList3;
                ArrayList arrayList15 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList14, 10));
                while (r7.hasNext()) {
                    conditionComponent = tLMDisplayComponent2.getConditionComponent();
                    if (conditionComponent != null) {
                        ecaTypeCode = conditionComponent.getEcaTypeCode();
                    } else {
                        ecaTypeCode = null;
                    }
                    boolean zAreEqual4 = Intrinsics.areEqual(ecaTypeCode, TLValuationConditionCategoryModelFactoryKt.overallECATypeCode);
                    conditionComponent2 = tLMDisplayComponent2.getConditionComponent();
                    if (conditionComponent2 != null) {
                    }
                    throw new CCCBusinessLogicException("ECATypeDesc is missing", 0, null, 6, null);
                }
                return arrayList15;
            }
        }
        return coroutine_suspended;
    }

    private final TLMDisplayComponent createOverallCondition(SearchConditionsDetailResponse conditionSettings) {
        TLMDisplayComponent tLMDisplayComponent = (TLMDisplayComponent) CollectionsKt.firstOrNull((List) conditionSettings.getListofConditionItems());
        ECACategoryVO conditionComponent = tLMDisplayComponent != null ? tLMDisplayComponent.getConditionComponent() : null;
        return new TLMDisplayComponent(new ECACategoryVO(TLValuationConditionCategoryModelFactoryKt.overallECATypeCode, "Overall Condition", (String) null, (String) null, (String) null, conditionComponent != null ? conditionComponent.getTopRatingDescription() : null, conditionComponent != null ? conditionComponent.getSecondRatingDescription() : null, conditionComponent != null ? conditionComponent.getThirdRatingDescription() : null, conditionComponent != null ? conditionComponent.getWorstRatingDescription() : null, 28, (DefaultConstructorMarker) null), (String) null, (ECACategoryVO) null, (List) null, 14, (DefaultConstructorMarker) null);
    }

    private final ECA getECAByConditionCode(String conditionCode, List<ECA> ecaList) {
        Object next;
        Iterator<T> it = ecaList.iterator();
        while (it.hasNext()) {
            next = it.next();
            if (Intrinsics.areEqual(((ECA) next).getConditionCode(), conditionCode)) {
                return (ECA) next;
            }
        }
        next = null;
        return (ECA) next;
    }

    private final List<VehicleConditionRatingModel> getRatings(List<ConditionRatingConfig> ratingsConfig, List<ECACategoryVO> conditions, VehicleConditionRating selectedRating, boolean isReadOnly) {
        if (conditions == null) {
            return CollectionsKt.emptyList();
        }
        List<ConditionRatingConfig> list = ratingsConfig;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (ConditionRatingConfig conditionRatingConfig : list) {
            boolean z = !isReadOnly;
            boolean z2 = conditionRatingConfig.getRating() == selectedRating;
            VehicleConditionRating rating = conditionRatingConfig.getRating();
            String titleCase = String_ExtKt.toTitleCase(conditionRatingConfig.getRatingDescription());
            List<ECACategoryVO> list2 = conditions;
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
            for (ECACategoryVO eCACategoryVO : list2) {
                String ecaTypeDesc = eCACategoryVO.getEcaTypeDesc();
                if (ecaTypeDesc == null) {
                    ecaTypeDesc = "";
                }
                List ratingDescription = TLValuationConditionCategoryModelFactoryKt.getRatingDescription(eCACategoryVO, conditionRatingConfig.getRating());
                if (ratingDescription == null) {
                    ratingDescription = CollectionsKt.emptyList();
                }
                arrayList2.add(new VehicleConditionRatingDescriptionModel(ecaTypeDesc, ratingDescription));
            }
            arrayList.add(new VehicleConditionRatingModel(rating, titleCase, z2, z, arrayList2));
        }
        return arrayList;
    }
}
