package com.cccis.cccone.rfmobilex.tlvaluation.viewModel.request;

import androidx.core.app.NotificationCompat;
import com.cccis.cccone.domainObjects.eaas.contact.InsuranceContact;
import com.cccis.cccone.domainObjects.rfcloud.vehicle.Vehicle;
import com.cccis.cccone.rfmobilex.tlvaluation.domainObjects.GetValuationProfilesResponse;
import com.cccis.cccone.rfmobilex.tlvaluation.domainObjects.TLValuationRequestStatus;
import com.cccis.cccone.rfmobilex.tlvaluation.domainObjects.TotalLossIdResponse;
import com.cccis.cccone.rfmobilex.tlvaluation.domainObjects.ValuationOutputReport;
import com.cccis.cccone.rfmobilex.tlvaluation.domainObjects.ValuationReportType;
import com.cccis.cccone.rfmobilex.tlvaluation.domainObjects.ValuationResponse;
import com.cccis.cccone.rfmobilex.tlvaluation.domainObjects.VehicleValuationRequest;
import com.cccis.cccone.rfmobilex.tlvaluation.service.ITLValuationOfficeConfigService;
import com.cccis.cccone.rfmobilex.tlvaluation.service.ITLValuationReportService;
import com.cccis.cccone.rfmobilex.tlvaluation.service.ITLValuationService;
import com.cccis.cccone.rfmobilex.tlvaluation.util.UpdateStatusIfValuedResult;
import com.cccis.cccone.rfmobilex.tlvaluation.util.ValuationRequestStatusUpdater;
import com.cccis.cccone.rfmobilex.tlvaluation.viewModel.claim.TLValuationClaimModel;
import com.cccis.cccone.rfmobilex.tlvaluation.viewModel.claim.TLValuationClaimModelFactory;
import com.cccis.cccone.rfmobilex.tlvaluation.viewModel.detail.TLValuationDetailModel;
import com.cccis.cccone.rfmobilex.tlvaluation.viewModel.detail.TLValuationDetailModelFactory;
import com.cccis.cccone.rfmobilex.tlvaluation.viewModel.refurbishments.TLValuationRefurbishmentsModel;
import com.cccis.cccone.rfmobilex.tlvaluation.viewModel.refurbishments.TLValuationRefurbishmentsModelFactory;
import com.cccis.cccone.rfmobilex.tlvaluation.viewModel.vehicleCondition.TLValuationConditionCategoryModel;
import com.cccis.cccone.rfmobilex.tlvaluation.viewModel.vehicleCondition.TLValuationConditionCategoryModelFactory;
import com.cccis.cccone.rfmobilex.workfilecommon.SharedWorkfileModel;
import com.cccis.cccone.rfmobilex.workfilecommon.domainObjects.MandatoryFields;
import com.cccis.cccone.rfmobilex.workfilecommon.domainObjects.MandatoryFieldsResponse;
import com.cccis.cccone.rfmobilex.workfilecommon.services.ISharedWorkfileService;
import com.cccis.cccone.rfmobilex.workfilecommon.services.IWorkfileValidationService;
import com.cccis.cccone.rfmobilx.feature.common.pdf.PDFDocumentModel;
import com.cccis.cccone.rfmobilx.feature.common.pdf.PDFModel;
import com.cccis.cccone.xrfmobile.common.SharedAppViewModel;
import com.cccis.cccone.xrfmobile.core.date.LocalDateTime_ExtKt;
import com.cccis.cccone.xrfmobile.core.exceptions.CCCBusinessLogicException;
import com.cccis.cccone.xrfmobile.core.exceptions.CCCException;
import com.cccis.cccone.xrfmobile.core.ui.componentModel.PickerItem;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.datetime.LocalDateTime;
import org.koin.core.Koin;
import org.koin.core.component.KoinComponent;
import org.koin.core.component.KoinScopeComponent;
import org.koin.core.scope.Scope;

/* JADX INFO: compiled from: TLValuationRequestModelFactory.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0086@¢\u0006\u0002\u0010\b¨\u0006\t"}, d2 = {"Lcom/cccis/cccone/rfmobilex/tlvaluation/viewModel/request/TLValuationRequestModelFactory;", "Lorg/koin/core/component/KoinComponent;", "<init>", "()V", "createInstance", "Lcom/cccis/cccone/rfmobilex/tlvaluation/viewModel/request/TLValuationRequestModel;", "workfileModel", "Lcom/cccis/cccone/rfmobilex/workfilecommon/SharedWorkfileModel;", "(Lcom/cccis/cccone/rfmobilex/workfilecommon/SharedWorkfileModel;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "tlvaluation"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class TLValuationRequestModelFactory implements KoinComponent {
    @Override // org.koin.core.component.KoinComponent
    public /* bridge */ Koin getKoin() {
        return super.getKoin();
    }

    /* JADX INFO: renamed from: com.cccis.cccone.rfmobilex.tlvaluation.viewModel.request.TLValuationRequestModelFactory$createInstance$2, reason: invalid class name */
    /* JADX INFO: compiled from: TLValuationRequestModelFactory.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/cccis/cccone/rfmobilex/tlvaluation/viewModel/request/TLValuationRequestModel;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.rfmobilex.tlvaluation.viewModel.request.TLValuationRequestModelFactory$createInstance$2", f = "TLValuationRequestModelFactory.kt", i = {0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7}, l = {49, 50, 53, 56, 57, 71, 107, 113}, m = "invokeSuspend", n = {"appViewModel", NotificationCompat.CATEGORY_SERVICE, "workfileService", "valuationOfficeConfigService", "validationService", "valuationReportService", "appViewModel", NotificationCompat.CATEGORY_SERVICE, "workfileService", "valuationOfficeConfigService", "validationService", "valuationReportService", "mandatoryFields", "appViewModel", NotificationCompat.CATEGORY_SERVICE, "workfileService", "valuationOfficeConfigService", "validationService", "valuationReportService", "mandatoryFields", "valuationOfficeProfilesResponse", "appViewModel", NotificationCompat.CATEGORY_SERVICE, "workfileService", "valuationOfficeConfigService", "validationService", "valuationReportService", "mandatoryFields", "valuationOfficeProfilesResponse", "valuationResponse", "isReadOnly", "appViewModel", NotificationCompat.CATEGORY_SERVICE, "workfileService", "valuationOfficeConfigService", "validationService", "valuationReportService", "mandatoryFields", "valuationOfficeProfilesResponse", "valuationResponse", "claimModel", "isReadOnly", "appViewModel", NotificationCompat.CATEGORY_SERVICE, "workfileService", "valuationOfficeConfigService", "validationService", "valuationReportService", "mandatoryFields", "valuationOfficeProfilesResponse", "valuationResponse", "claimModel", "detailModel", "currentVehicleValuationRequest", "valuationRequestStatus", "reports", "isReadOnly", "appViewModel", NotificationCompat.CATEGORY_SERVICE, "workfileService", "valuationOfficeConfigService", "validationService", "valuationReportService", "mandatoryFields", "valuationOfficeProfilesResponse", "valuationResponse", "claimModel", "detailModel", "currentVehicleValuationRequest", "valuationRequestStatus", "reports", "isReadOnly", "appViewModel", NotificationCompat.CATEGORY_SERVICE, "workfileService", "valuationOfficeConfigService", "validationService", "valuationReportService", "mandatoryFields", "valuationOfficeProfilesResponse", "valuationResponse", "claimModel", "detailModel", "currentVehicleValuationRequest", "valuationRequestStatus", "reports", "isReadOnly"}, nl = {50, 53, 54, 57, 65, 75, 113, 89}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "L$12", "L$13", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "L$12", "L$13", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "L$12", "L$13", "I$0"}, v = 2)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super TLValuationRequestModel>, Object> {
        final /* synthetic */ SharedWorkfileModel $workfileModel;
        int I$0;
        int I$1;
        long J$0;
        Object L$0;
        Object L$1;
        Object L$10;
        Object L$11;
        Object L$12;
        Object L$13;
        Object L$14;
        Object L$15;
        Object L$16;
        Object L$17;
        Object L$18;
        Object L$19;
        Object L$2;
        Object L$20;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        Object L$8;
        Object L$9;
        int label;
        final /* synthetic */ TLValuationRequestModelFactory this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(SharedWorkfileModel sharedWorkfileModel, TLValuationRequestModelFactory tLValuationRequestModelFactory, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$workfileModel = sharedWorkfileModel;
            this.this$0 = tLValuationRequestModelFactory;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$workfileModel, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super TLValuationRequestModel> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:100:0x0505  */
        /* JADX WARN: Code duplicated, block: B:104:0x053a  */
        /* JADX WARN: Code duplicated, block: B:106:0x054e  */
        /* JADX WARN: Code duplicated, block: B:108:0x0554  */
        /* JADX WARN: Code duplicated, block: B:113:0x059f  */
        /* JADX WARN: Code duplicated, block: B:116:0x05e1  */
        /* JADX WARN: Code duplicated, block: B:117:0x05e8  */
        /* JADX WARN: Code duplicated, block: B:120:0x05f2  */
        /* JADX WARN: Code duplicated, block: B:121:0x05f9  */
        /* JADX WARN: Code duplicated, block: B:124:0x060c  */
        /* JADX WARN: Code duplicated, block: B:128:0x061a  */
        /* JADX WARN: Code duplicated, block: B:131:0x0623  */
        /* JADX WARN: Code duplicated, block: B:132:0x0625  */
        /* JADX WARN: Code duplicated, block: B:134:0x0628  */
        /* JADX WARN: Code duplicated, block: B:136:0x0639  */
        /* JADX WARN: Code duplicated, block: B:139:0x0640  */
        /* JADX WARN: Code duplicated, block: B:142:0x064f  */
        /* JADX WARN: Code duplicated, block: B:143:0x0656  */
        /* JADX WARN: Code duplicated, block: B:146:0x0668  */
        /* JADX WARN: Code duplicated, block: B:147:0x0671  */
        /* JADX WARN: Code duplicated, block: B:150:0x0681  */
        /* JADX WARN: Code duplicated, block: B:151:0x0684  */
        /* JADX WARN: Code duplicated, block: B:155:0x06f9  */
        /* JADX WARN: Code duplicated, block: B:158:0x071d  */
        /* JADX WARN: Code duplicated, block: B:159:0x0720  */
        /* JADX WARN: Code duplicated, block: B:162:0x072c  */
        /* JADX WARN: Code duplicated, block: B:163:0x0733  */
        /* JADX WARN: Code duplicated, block: B:167:0x07ad  */
        /* JADX WARN: Code duplicated, block: B:170:0x07ca  */
        /* JADX WARN: Code duplicated, block: B:171:0x07cd  */
        /* JADX WARN: Code duplicated, block: B:177:0x0586 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:179:0x0556 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:180:? A[RETURN, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:181:? A[RETURN, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:47:0x038d  */
        /* JADX WARN: Code duplicated, block: B:51:0x03b6  */
        /* JADX WARN: Code duplicated, block: B:54:0x03c3  */
        /* JADX WARN: Code duplicated, block: B:59:0x03d2  */
        /* JADX WARN: Code duplicated, block: B:63:0x0401  */
        /* JADX WARN: Code duplicated, block: B:66:0x0415  */
        /* JADX WARN: Code duplicated, block: B:67:0x041c  */
        /* JADX WARN: Code duplicated, block: B:69:0x0420  */
        /* JADX WARN: Code duplicated, block: B:70:0x0423  */
        /* JADX WARN: Code duplicated, block: B:73:0x0431  */
        /* JADX WARN: Code duplicated, block: B:75:0x0437  */
        /* JADX WARN: Code duplicated, block: B:76:0x043c  */
        /* JADX WARN: Code duplicated, block: B:78:0x0440  */
        /* JADX WARN: Code duplicated, block: B:82:0x047d  */
        /* JADX WARN: Code duplicated, block: B:85:0x048d  */
        /* JADX WARN: Code duplicated, block: B:86:0x0492  */
        /* JADX WARN: Code duplicated, block: B:88:0x0495  */
        /* JADX WARN: Code duplicated, block: B:93:0x04a7  */
        /* JADX WARN: Code duplicated, block: B:97:0x04b3  */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r11v4 */
        /* JADX WARN: Type inference failed for: r11v5, types: [boolean, int] */
        /* JADX WARN: Type inference failed for: r11v9 */
        /* JADX WARN: Type inference failed for: r13v1, types: [com.cccis.cccone.rfmobilex.tlvaluation.viewModel.claim.TLValuationClaimModelFactory] */
        /* JADX WARN: Type inference failed for: r2v106 */
        /* JADX WARN: Type inference failed for: r2v107 */
        /* JADX WARN: Type inference failed for: r2v9, types: [org.koin.core.scope.Scope] */
        /* JADX WARN: Type inference failed for: r4v10, types: [org.koin.core.scope.Scope] */
        /* JADX WARN: Type inference failed for: r4v64 */
        /* JADX WARN: Type inference failed for: r4v65 */
        /* JADX WARN: Type inference failed for: r50v3 */
        /* JADX WARN: Type inference failed for: r5v1 */
        /* JADX WARN: Type inference failed for: r5v2, types: [kotlin.jvm.functions.Function0, org.koin.core.qualifier.Qualifier] */
        /* JADX WARN: Type inference failed for: r5v6 */
        /* JADX WARN: Type inference failed for: r6v54 */
        /* JADX WARN: Type inference failed for: r6v55 */
        /* JADX WARN: Type inference failed for: r6v8, types: [org.koin.core.scope.Scope] */
        /* JADX WARN: Type inference failed for: r7v48 */
        /* JADX WARN: Type inference failed for: r7v49 */
        /* JADX WARN: Type inference failed for: r7v8, types: [org.koin.core.scope.Scope] */
        /* JADX WARN: Type inference failed for: r8v51 */
        /* JADX WARN: Type inference failed for: r8v52 */
        /* JADX WARN: Type inference failed for: r8v8, types: [org.koin.core.scope.Scope] */
        /* JADX WARN: Type inference failed for: r9v42 */
        /* JADX WARN: Type inference failed for: r9v43 */
        /* JADX WARN: Type inference failed for: r9v8, types: [org.koin.core.scope.Scope] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Exception {
            ?? r5;
            KClass orCreateKotlinClass;
            ?? r2;
            IWorkfileValidationService iWorkfileValidationService;
            Object mandatoryFields;
            SharedAppViewModel sharedAppViewModel;
            ITLValuationService iTLValuationService;
            ITLValuationReportService iTLValuationReportService;
            ISharedWorkfileService iSharedWorkfileService;
            ITLValuationOfficeConfigService iTLValuationOfficeConfigService;
            MandatoryFields valuationMandatoryFields;
            Object valuationOfficeProfiles;
            ITLValuationService iTLValuationService2;
            MandatoryFields mandatoryFields2;
            IWorkfileValidationService iWorkfileValidationService2;
            GetValuationProfilesResponse getValuationProfilesResponse;
            Object valuationData;
            SharedAppViewModel sharedAppViewModel2;
            ITLValuationOfficeConfigService iTLValuationOfficeConfigService2;
            MandatoryFields mandatoryFields3;
            ITLValuationService iTLValuationService3;
            IWorkfileValidationService iWorkfileValidationService3;
            GetValuationProfilesResponse getValuationProfilesResponse2;
            ISharedWorkfileService iSharedWorkfileService2;
            ITLValuationReportService iTLValuationReportService2;
            ValuationResponse valuationResponse;
            ?? r11;
            Object objCreateInstance;
            ITLValuationService iTLValuationService4;
            int i;
            VehicleValuationRequest vehicleValuationRequest;
            TLValuationClaimModel tLValuationClaimModel;
            VehicleValuationRequest vehicleValuationRequest2;
            boolean z;
            String value;
            Object objCreateInstance2;
            GetValuationProfilesResponse getValuationProfilesResponse3;
            TLValuationClaimModel tLValuationClaimModel2;
            ITLValuationService iTLValuationService5;
            ITLValuationOfficeConfigService iTLValuationOfficeConfigService3;
            ITLValuationReportService iTLValuationReportService3;
            SharedAppViewModel sharedAppViewModel3;
            ISharedWorkfileService iSharedWorkfileService3;
            IWorkfileValidationService iWorkfileValidationService4;
            MandatoryFields mandatoryFields4;
            ValuationResponse valuationResponse2;
            InsuranceContact insuranceContact;
            TLValuationDetailModel tLValuationDetailModel;
            VehicleValuationRequest vehicleValuationRequest3;
            ValuationResponse valuationResponse3;
            TLValuationRequestStatus tLValuationRequestStatus;
            List listEmptyList;
            TLValuationRequestStatus tLValuationRequestStatus2;
            GetValuationProfilesResponse getValuationProfilesResponse4;
            ValuationResponse valuationResponse4;
            TLValuationClaimModel tLValuationClaimModel3;
            TLValuationDetailModel tLValuationDetailModel2;
            TLValuationRequestStatus tLValuationRequestStatus3;
            VehicleValuationRequest updatedVehicleValuationRequest;
            int i2;
            MandatoryFields mandatoryFields5;
            SharedAppViewModel sharedAppViewModel4;
            GetValuationProfilesResponse getValuationProfilesResponse5;
            MandatoryFields mandatoryFields6;
            Object objUpdateStatusIfValued;
            GetValuationProfilesResponse getValuationProfilesResponse6;
            MandatoryFields mandatoryFields7;
            VehicleValuationRequest vehicleValuationRequest4;
            ITLValuationReportService iTLValuationReportService4;
            long workfileId;
            SharedAppViewModel sharedAppViewModel5;
            Vehicle vehicle;
            String vehicleDescription;
            Vehicle vehicle2;
            String vin;
            TLValuationVehicleOwnerModel tLValuationVehicleOwnerModel;
            String str;
            IWorkfileValidationService iWorkfileValidationService5;
            int i3;
            Object obj2;
            int i4;
            ISharedWorkfileService iSharedWorkfileService4;
            String str2;
            LocalDateTime localDateTime;
            String standardDateString$default;
            LocalDateTime vehicleValuedDate;
            PickerItem<TotalLossIdResponse> selectedItem;
            TotalLossIdResponse value2;
            boolean z2;
            int i5;
            LocalDateTime localDateTime2;
            Object objCreateInstance3;
            Object obj3;
            TLValuationVehicleOwnerModel tLValuationVehicleOwnerModel2;
            ITLValuationService iTLValuationService6;
            ITLValuationReportService iTLValuationReportService5;
            TLValuationRequestStatus tLValuationRequestStatus4;
            TLValuationDetailModel tLValuationDetailModel3;
            ITLValuationOfficeConfigService iTLValuationOfficeConfigService4;
            int i6;
            TLValuationRequestStatus tLValuationRequestStatus5;
            TLValuationClaimModel tLValuationClaimModel4;
            long j;
            LocalDateTime localDateTime3;
            List list;
            LocalDateTime vehicleValuedDate2;
            String vehValNumber;
            UpdateStatusIfValuedResult updateStatusIfValuedResult;
            ArrayList arrayList;
            Iterator it;
            Iterator it2;
            ValuationReportType valuationReportTypeFromType;
            String vrNumber;
            TLValuationConditionCategoryModel tLValuationConditionCategoryModel;
            Object obj4;
            boolean z3;
            Vehicle vehicle3;
            String typeCode;
            Object objCreateInstance4;
            TLValuationDetailModel tLValuationDetailModel4;
            TLValuationClaimModel tLValuationClaimModel5;
            TLValuationConditionCategoryModel tLValuationConditionCategoryModel2;
            String str3;
            long j2;
            LocalDateTime localDateTime4;
            TLValuationRequestStatus tLValuationRequestStatus6;
            String str4;
            TLValuationVehicleOwnerModel tLValuationVehicleOwnerModel3;
            int i7;
            List list2;
            boolean z4;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    if (this.$workfileModel.getClaimInfo() == null) {
                        throw new CCCBusinessLogicException("Missing claim info", 0, null, 6, null);
                    }
                    KoinComponent koinComponent = this.this$0;
                    if (koinComponent instanceof KoinScopeComponent) {
                        Scope scope = ((KoinScopeComponent) koinComponent).getScope();
                        orCreateKotlinClass = Reflection.getOrCreateKotlinClass(SharedAppViewModel.class);
                        r5 = 0;
                        r2 = scope;
                    } else {
                        r5 = 0;
                        Scope rootScope = koinComponent.getKoin().getScopeRegistry().getRootScope();
                        orCreateKotlinClass = Reflection.getOrCreateKotlinClass(SharedAppViewModel.class);
                        r2 = rootScope;
                    }
                    SharedAppViewModel sharedAppViewModel6 = (SharedAppViewModel) r2.get(orCreateKotlinClass, r5, r5);
                    KoinComponent koinComponent2 = this.this$0;
                    ITLValuationService iTLValuationService7 = (ITLValuationService) (koinComponent2 instanceof KoinScopeComponent ? ((KoinScopeComponent) koinComponent2).getScope() : koinComponent2.getKoin().getScopeRegistry().getRootScope()).get(Reflection.getOrCreateKotlinClass(ITLValuationService.class), r5, r5);
                    KoinComponent koinComponent3 = this.this$0;
                    ISharedWorkfileService iSharedWorkfileService5 = (ISharedWorkfileService) (koinComponent3 instanceof KoinScopeComponent ? ((KoinScopeComponent) koinComponent3).getScope() : koinComponent3.getKoin().getScopeRegistry().getRootScope()).get(Reflection.getOrCreateKotlinClass(ISharedWorkfileService.class), r5, r5);
                    KoinComponent koinComponent4 = this.this$0;
                    ITLValuationOfficeConfigService iTLValuationOfficeConfigService5 = (ITLValuationOfficeConfigService) (koinComponent4 instanceof KoinScopeComponent ? ((KoinScopeComponent) koinComponent4).getScope() : koinComponent4.getKoin().getScopeRegistry().getRootScope()).get(Reflection.getOrCreateKotlinClass(ITLValuationOfficeConfigService.class), r5, r5);
                    KoinComponent koinComponent5 = this.this$0;
                    iWorkfileValidationService = (IWorkfileValidationService) (koinComponent5 instanceof KoinScopeComponent ? ((KoinScopeComponent) koinComponent5).getScope() : koinComponent5.getKoin().getScopeRegistry().getRootScope()).get(Reflection.getOrCreateKotlinClass(IWorkfileValidationService.class), r5, r5);
                    KoinComponent koinComponent6 = this.this$0;
                    ITLValuationReportService iTLValuationReportService6 = (ITLValuationReportService) (koinComponent6 instanceof KoinScopeComponent ? ((KoinScopeComponent) koinComponent6).getScope() : koinComponent6.getKoin().getScopeRegistry().getRootScope()).get(Reflection.getOrCreateKotlinClass(ITLValuationReportService.class), r5, r5);
                    this.L$0 = sharedAppViewModel6;
                    this.L$1 = iTLValuationService7;
                    this.L$2 = iSharedWorkfileService5;
                    this.L$3 = iTLValuationOfficeConfigService5;
                    this.L$4 = SpillingKt.nullOutSpilledVariable(iWorkfileValidationService);
                    this.L$5 = iTLValuationReportService6;
                    this.label = 1;
                    mandatoryFields = iWorkfileValidationService.getMandatoryFields(this);
                    if (mandatoryFields != coroutine_suspended) {
                        sharedAppViewModel = sharedAppViewModel6;
                        iTLValuationService = iTLValuationService7;
                        iTLValuationReportService = iTLValuationReportService6;
                        iSharedWorkfileService = iSharedWorkfileService5;
                        iTLValuationOfficeConfigService = iTLValuationOfficeConfigService5;
                        valuationMandatoryFields = ((MandatoryFieldsResponse) mandatoryFields).getValuationMandatoryFields();
                        this.L$0 = sharedAppViewModel;
                        this.L$1 = iTLValuationService;
                        this.L$2 = iSharedWorkfileService;
                        this.L$3 = iTLValuationOfficeConfigService;
                        this.L$4 = SpillingKt.nullOutSpilledVariable(iWorkfileValidationService);
                        this.L$5 = iTLValuationReportService;
                        this.L$6 = valuationMandatoryFields;
                        this.label = 2;
                        valuationOfficeProfiles = iTLValuationOfficeConfigService.getValuationOfficeProfiles(this.$workfileModel.getWorkfileId(), this);
                        if (valuationOfficeProfiles != coroutine_suspended) {
                            IWorkfileValidationService iWorkfileValidationService6 = iWorkfileValidationService;
                            iTLValuationService2 = iTLValuationService;
                            mandatoryFields2 = valuationMandatoryFields;
                            iWorkfileValidationService2 = iWorkfileValidationService6;
                            getValuationProfilesResponse = (GetValuationProfilesResponse) valuationOfficeProfiles;
                            this.L$0 = sharedAppViewModel;
                            this.L$1 = iTLValuationService2;
                            this.L$2 = iSharedWorkfileService;
                            this.L$3 = iTLValuationOfficeConfigService;
                            this.L$4 = SpillingKt.nullOutSpilledVariable(iWorkfileValidationService2);
                            this.L$5 = iTLValuationReportService;
                            this.L$6 = mandatoryFields2;
                            this.L$7 = getValuationProfilesResponse;
                            this.label = 3;
                            valuationData = iTLValuationService2.getValuationData(this);
                            if (valuationData != coroutine_suspended) {
                                sharedAppViewModel2 = sharedAppViewModel;
                                iTLValuationOfficeConfigService2 = iTLValuationOfficeConfigService;
                                mandatoryFields3 = mandatoryFields2;
                                iTLValuationService3 = iTLValuationService2;
                                iWorkfileValidationService3 = iWorkfileValidationService2;
                                getValuationProfilesResponse2 = getValuationProfilesResponse;
                                iSharedWorkfileService2 = iSharedWorkfileService;
                                iTLValuationReportService2 = iTLValuationReportService;
                                valuationResponse = (ValuationResponse) valuationData;
                                if (valuationResponse == null && (vehicleValuationRequest = valuationResponse.getVehicleValuationRequest()) != null && vehicleValuationRequest.isSubmitted()) {
                                    r11 = 1;
                                } else {
                                    r11 = 0;
                                }
                                this.L$0 = sharedAppViewModel2;
                                this.L$1 = iTLValuationService3;
                                this.L$2 = SpillingKt.nullOutSpilledVariable(iSharedWorkfileService2);
                                this.L$3 = iTLValuationOfficeConfigService2;
                                this.L$4 = SpillingKt.nullOutSpilledVariable(iWorkfileValidationService3);
                                this.L$5 = iTLValuationReportService2;
                                this.L$6 = mandatoryFields3;
                                this.L$7 = getValuationProfilesResponse2;
                                this.L$8 = valuationResponse;
                                this.I$0 = r11;
                                this.label = 4;
                                objCreateInstance = new TLValuationClaimModelFactory(iSharedWorkfileService2, mandatoryFields3).createInstance(r11, this);
                                if (objCreateInstance != coroutine_suspended) {
                                    ?? r50 = r11;
                                    iTLValuationService4 = iTLValuationService3;
                                    i = r50 == true ? 1 : 0;
                                    tLValuationClaimModel = (TLValuationClaimModel) objCreateInstance;
                                    TLValuationDetailModelFactory tLValuationDetailModelFactory = new TLValuationDetailModelFactory(iTLValuationService4, iTLValuationOfficeConfigService2, mandatoryFields3);
                                    List<TotalLossIdResponse> totalLossIds = getValuationProfilesResponse2.getTotalLossIds();
                                    SharedWorkfileModel sharedWorkfileModel = this.$workfileModel;
                                    if (valuationResponse != null) {
                                        vehicleValuationRequest2 = valuationResponse.getVehicleValuationRequest();
                                    } else {
                                        vehicleValuationRequest2 = null;
                                    }
                                    if (i != 0) {
                                        z = true;
                                    } else {
                                        z = false;
                                    }
                                    value = tLValuationClaimModel.getInsuranceCompany().getValue();
                                    if (value == null) {
                                        insuranceContact = tLValuationClaimModel.getInsuranceContact();
                                        if (insuranceContact != null) {
                                            value = insuranceContact.getInsuranceCompanyName();
                                        } else {
                                            value = null;
                                        }
                                        if (value == null) {
                                            value = "Insurance Company";
                                        }
                                    }
                                    this.L$0 = sharedAppViewModel2;
                                    this.L$1 = iTLValuationService4;
                                    this.L$2 = SpillingKt.nullOutSpilledVariable(iSharedWorkfileService2);
                                    this.L$3 = iTLValuationOfficeConfigService2;
                                    this.L$4 = SpillingKt.nullOutSpilledVariable(iWorkfileValidationService3);
                                    this.L$5 = iTLValuationReportService2;
                                    this.L$6 = SpillingKt.nullOutSpilledVariable(mandatoryFields3);
                                    this.L$7 = SpillingKt.nullOutSpilledVariable(getValuationProfilesResponse2);
                                    this.L$8 = valuationResponse;
                                    this.L$9 = tLValuationClaimModel;
                                    this.I$0 = i;
                                    this.label = 5;
                                    objCreateInstance2 = tLValuationDetailModelFactory.createInstance(totalLossIds, sharedWorkfileModel, vehicleValuationRequest2, z, value, this);
                                    if (objCreateInstance2 != coroutine_suspended) {
                                        ITLValuationReportService iTLValuationReportService7 = iTLValuationReportService2;
                                        getValuationProfilesResponse3 = getValuationProfilesResponse2;
                                        tLValuationClaimModel2 = tLValuationClaimModel;
                                        iTLValuationService5 = iTLValuationService4;
                                        iTLValuationOfficeConfigService3 = iTLValuationOfficeConfigService2;
                                        iTLValuationReportService3 = iTLValuationReportService7;
                                        sharedAppViewModel3 = sharedAppViewModel2;
                                        iSharedWorkfileService3 = iSharedWorkfileService2;
                                        iWorkfileValidationService4 = iWorkfileValidationService3;
                                        mandatoryFields4 = mandatoryFields3;
                                        valuationResponse2 = valuationResponse;
                                        tLValuationDetailModel = (TLValuationDetailModel) objCreateInstance2;
                                        if (valuationResponse2 != null) {
                                            vehicleValuationRequest3 = valuationResponse2.getVehicleValuationRequest();
                                        } else {
                                            vehicleValuationRequest3 = null;
                                        }
                                        if (valuationResponse2 == null && (vehicleValuationRequest4 = valuationResponse2.getVehicleValuationRequest()) != null) {
                                            valuationResponse3 = valuationResponse2;
                                            if (vehicleValuationRequest4.isSubmitted()) {
                                                tLValuationRequestStatus = TLValuationRequestStatus.Submitted;
                                            }
                                            listEmptyList = CollectionsKt.emptyList();
                                            tLValuationRequestStatus2 = tLValuationRequestStatus;
                                            if (vehicleValuationRequest3 != null) {
                                                getValuationProfilesResponse5 = getValuationProfilesResponse3;
                                                this.L$0 = sharedAppViewModel3;
                                                this.L$1 = iTLValuationService5;
                                                mandatoryFields6 = mandatoryFields4;
                                                this.L$2 = SpillingKt.nullOutSpilledVariable(iSharedWorkfileService3);
                                                this.L$3 = iTLValuationOfficeConfigService3;
                                                this.L$4 = SpillingKt.nullOutSpilledVariable(iWorkfileValidationService4);
                                                this.L$5 = iTLValuationReportService3;
                                                this.L$6 = SpillingKt.nullOutSpilledVariable(mandatoryFields6);
                                                this.L$7 = SpillingKt.nullOutSpilledVariable(getValuationProfilesResponse5);
                                                this.L$8 = SpillingKt.nullOutSpilledVariable(valuationResponse3);
                                                this.L$9 = tLValuationClaimModel2;
                                                this.L$10 = tLValuationDetailModel;
                                                this.L$11 = SpillingKt.nullOutSpilledVariable(vehicleValuationRequest3);
                                                this.L$12 = SpillingKt.nullOutSpilledVariable(tLValuationRequestStatus2);
                                                this.L$13 = SpillingKt.nullOutSpilledVariable(listEmptyList);
                                                this.I$0 = i;
                                                this.label = 6;
                                                objUpdateStatusIfValued = ValuationRequestStatusUpdater.INSTANCE.updateStatusIfValued(iTLValuationService5, vehicleValuationRequest3, this);
                                                if (objUpdateStatusIfValued != coroutine_suspended) {
                                                    valuationResponse4 = valuationResponse3;
                                                    getValuationProfilesResponse6 = getValuationProfilesResponse5;
                                                    mandatoryFields7 = mandatoryFields6;
                                                    updateStatusIfValuedResult = (UpdateStatusIfValuedResult) objUpdateStatusIfValued;
                                                    TLValuationRequestStatus valuationRequestStatus = updateStatusIfValuedResult.getValuationRequestStatus();
                                                    updatedVehicleValuationRequest = updateStatusIfValuedResult.getUpdatedVehicleValuationRequest();
                                                    int i8 = i;
                                                    List<ValuationOutputReport> reports = updateStatusIfValuedResult.getReports();
                                                    TLValuationDetailModel tLValuationDetailModel5 = tLValuationDetailModel;
                                                    arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(reports, 10));
                                                    it = reports.iterator();
                                                    while (it.hasNext()) {
                                                        it2 = it;
                                                        valuationReportTypeFromType = ValuationReportType.INSTANCE.fromType(((ValuationOutputReport) it.next()).getReportType());
                                                        if (valuationReportTypeFromType != null) {
                                                            throw new CCCException("ReportType is null for valuation request", null, 2, null);
                                                        }
                                                        vrNumber = updateStatusIfValuedResult.getVrNumber();
                                                        if (vrNumber == null) {
                                                            vrNumber = "";
                                                        }
                                                        arrayList.add(new PDFModel(iTLValuationReportService3.generateReportCacheKey(vrNumber, valuationReportTypeFromType), valuationReportTypeFromType.getDisplayName(), valuationReportTypeFromType.getDisplayName() + ".pdf", (PDFDocumentModel) null, 8, (DefaultConstructorMarker) null));
                                                        it = it2;
                                                    }
                                                    getValuationProfilesResponse4 = getValuationProfilesResponse6;
                                                    tLValuationRequestStatus3 = valuationRequestStatus;
                                                    listEmptyList = arrayList;
                                                    tLValuationClaimModel3 = tLValuationClaimModel2;
                                                    tLValuationDetailModel2 = tLValuationDetailModel5;
                                                    i2 = i8 == true ? 1 : 0;
                                                    sharedAppViewModel4 = sharedAppViewModel3;
                                                    mandatoryFields5 = mandatoryFields7;
                                                }
                                            } else {
                                                getValuationProfilesResponse4 = getValuationProfilesResponse3;
                                                valuationResponse4 = valuationResponse3;
                                                tLValuationClaimModel3 = tLValuationClaimModel2;
                                                tLValuationDetailModel2 = tLValuationDetailModel;
                                                tLValuationRequestStatus3 = tLValuationRequestStatus2;
                                                updatedVehicleValuationRequest = vehicleValuationRequest3;
                                                i2 = i;
                                                mandatoryFields5 = mandatoryFields4;
                                                sharedAppViewModel4 = sharedAppViewModel3;
                                            }
                                            iTLValuationReportService4 = iTLValuationReportService3;
                                            workfileId = this.$workfileModel.getWorkfileId();
                                            sharedAppViewModel5 = sharedAppViewModel4;
                                            String displayName = this.$workfileModel.getPrimaryContact().getDisplayName(sharedAppViewModel5.getIsTech());
                                            String firstName = this.$workfileModel.getPrimaryContact().getFirstName();
                                            String lastName = this.$workfileModel.getPrimaryContact().getLastName();
                                            vehicle = this.$workfileModel.getVehicle();
                                            if (vehicle != null) {
                                                vehicleDescription = vehicle.getVehicleDescription();
                                            } else {
                                                vehicleDescription = null;
                                            }
                                            vehicle2 = this.$workfileModel.getVehicle();
                                            if (vehicle2 != null) {
                                                vin = vehicle2.getVin();
                                            } else {
                                                vin = null;
                                            }
                                            tLValuationVehicleOwnerModel = new TLValuationVehicleOwnerModel(displayName, firstName, lastName, this.$workfileModel.getPrimaryPhotoGuid(), vehicleDescription, vin);
                                            if (updatedVehicleValuationRequest != null || (vehValNumber = updatedVehicleValuationRequest.getVehValNumber()) == null) {
                                                str = "-";
                                            } else {
                                                str = vehValNumber;
                                            }
                                            iWorkfileValidationService5 = iWorkfileValidationService4;
                                            if (tLValuationRequestStatus3 == TLValuationRequestStatus.NotSubmitted) {
                                                i3 = 1;
                                            } else {
                                                i3 = 0;
                                            }
                                            if (updatedVehicleValuationRequest != null) {
                                                iSharedWorkfileService4 = iSharedWorkfileService3;
                                                vehicleValuedDate2 = updatedVehicleValuationRequest.getVehicleValuedDate();
                                                obj2 = coroutine_suspended;
                                                i4 = i3;
                                                str2 = "-";
                                                localDateTime = null;
                                                if (vehicleValuedDate2 != null || (standardDateString$default = LocalDateTime_ExtKt.toStandardDateString$default(vehicleValuedDate2, false, 1, null)) == null) {
                                                }
                                                if (updatedVehicleValuationRequest != null) {
                                                    vehicleValuedDate = updatedVehicleValuationRequest.getVehicleValuedDate();
                                                } else {
                                                    vehicleValuedDate = localDateTime;
                                                }
                                                TLValuationConditionCategoryModelFactory tLValuationConditionCategoryModelFactory = new TLValuationConditionCategoryModelFactory(iTLValuationService5, iTLValuationOfficeConfigService3, this.$workfileModel);
                                                selectedItem = tLValuationDetailModel2.getValuationUserId().getSelectedItem();
                                                if (selectedItem != null) {
                                                    value2 = selectedItem.getValue();
                                                } else {
                                                    value2 = null;
                                                }
                                                String value3 = tLValuationDetailModel2.getZipWhereGaraged().getValue();
                                                if (i2 != 0) {
                                                    z2 = true;
                                                } else {
                                                    z2 = false;
                                                }
                                                this.L$0 = SpillingKt.nullOutSpilledVariable(sharedAppViewModel5);
                                                this.L$1 = iTLValuationService5;
                                                this.L$2 = SpillingKt.nullOutSpilledVariable(iSharedWorkfileService4);
                                                this.L$3 = SpillingKt.nullOutSpilledVariable(iTLValuationOfficeConfigService3);
                                                this.L$4 = SpillingKt.nullOutSpilledVariable(iWorkfileValidationService5);
                                                this.L$5 = SpillingKt.nullOutSpilledVariable(iTLValuationReportService4);
                                                this.L$6 = SpillingKt.nullOutSpilledVariable(mandatoryFields5);
                                                this.L$7 = SpillingKt.nullOutSpilledVariable(getValuationProfilesResponse4);
                                                this.L$8 = SpillingKt.nullOutSpilledVariable(valuationResponse4);
                                                this.L$9 = tLValuationClaimModel3;
                                                this.L$10 = tLValuationDetailModel2;
                                                this.L$11 = SpillingKt.nullOutSpilledVariable(updatedVehicleValuationRequest);
                                                this.L$12 = SpillingKt.nullOutSpilledVariable(tLValuationRequestStatus3);
                                                this.L$13 = SpillingKt.nullOutSpilledVariable(listEmptyList);
                                                this.L$14 = listEmptyList;
                                                this.L$15 = tLValuationVehicleOwnerModel;
                                                this.L$16 = str;
                                                this.L$17 = tLValuationRequestStatus3;
                                                this.L$18 = standardDateString$default;
                                                this.L$19 = vehicleValuedDate;
                                                this.I$0 = i2;
                                                this.J$0 = workfileId;
                                                i5 = i4;
                                                this.I$1 = i5;
                                                localDateTime2 = vehicleValuedDate;
                                                this.label = 7;
                                                objCreateInstance3 = tLValuationConditionCategoryModelFactory.createInstance(value2, value3, false, z2, this);
                                                obj3 = obj2;
                                                if (objCreateInstance3 == obj3) {
                                                    return obj3;
                                                }
                                                ITLValuationService iTLValuationService8 = iTLValuationService5;
                                                tLValuationVehicleOwnerModel2 = tLValuationVehicleOwnerModel;
                                                iTLValuationService6 = iTLValuationService8;
                                                iTLValuationReportService5 = iTLValuationReportService4;
                                                obj = objCreateInstance3;
                                                tLValuationRequestStatus4 = tLValuationRequestStatus3;
                                                tLValuationDetailModel3 = tLValuationDetailModel2;
                                                iTLValuationOfficeConfigService4 = iTLValuationOfficeConfigService3;
                                                i6 = i2;
                                                tLValuationRequestStatus5 = tLValuationRequestStatus4;
                                                tLValuationClaimModel4 = tLValuationClaimModel3;
                                                j = workfileId;
                                                localDateTime3 = localDateTime2;
                                                list = listEmptyList;
                                                tLValuationConditionCategoryModel = (TLValuationConditionCategoryModel) obj;
                                                obj4 = obj3;
                                                TLValuationRefurbishmentsModelFactory tLValuationRefurbishmentsModelFactory = new TLValuationRefurbishmentsModelFactory(iTLValuationService6);
                                                if (i6 != 0) {
                                                    z3 = true;
                                                } else {
                                                    z3 = false;
                                                }
                                                ITLValuationService iTLValuationService9 = iTLValuationService6;
                                                vehicle3 = this.$workfileModel.getVehicle();
                                                if (vehicle3 != null) {
                                                    typeCode = vehicle3.getTypeCode();
                                                } else {
                                                    typeCode = null;
                                                }
                                                this.L$0 = SpillingKt.nullOutSpilledVariable(sharedAppViewModel5);
                                                this.L$1 = SpillingKt.nullOutSpilledVariable(iTLValuationService9);
                                                this.L$2 = SpillingKt.nullOutSpilledVariable(iSharedWorkfileService4);
                                                this.L$3 = SpillingKt.nullOutSpilledVariable(iTLValuationOfficeConfigService4);
                                                this.L$4 = SpillingKt.nullOutSpilledVariable(iWorkfileValidationService5);
                                                this.L$5 = SpillingKt.nullOutSpilledVariable(iTLValuationReportService5);
                                                this.L$6 = SpillingKt.nullOutSpilledVariable(mandatoryFields5);
                                                this.L$7 = SpillingKt.nullOutSpilledVariable(getValuationProfilesResponse4);
                                                this.L$8 = SpillingKt.nullOutSpilledVariable(valuationResponse4);
                                                this.L$9 = tLValuationClaimModel4;
                                                this.L$10 = tLValuationDetailModel3;
                                                this.L$11 = SpillingKt.nullOutSpilledVariable(updatedVehicleValuationRequest);
                                                this.L$12 = SpillingKt.nullOutSpilledVariable(tLValuationRequestStatus4);
                                                this.L$13 = SpillingKt.nullOutSpilledVariable(list);
                                                this.L$14 = listEmptyList;
                                                this.L$15 = tLValuationVehicleOwnerModel2;
                                                this.L$16 = str;
                                                this.L$17 = tLValuationRequestStatus5;
                                                this.L$18 = standardDateString$default;
                                                this.L$19 = localDateTime3;
                                                this.L$20 = tLValuationConditionCategoryModel;
                                                this.I$0 = i6;
                                                this.J$0 = j;
                                                this.I$1 = i5;
                                                this.label = 8;
                                                objCreateInstance4 = tLValuationRefurbishmentsModelFactory.createInstance(z3, typeCode, this);
                                                if (objCreateInstance4 == obj4) {
                                                    return obj4;
                                                }
                                                tLValuationDetailModel4 = tLValuationDetailModel3;
                                                tLValuationClaimModel5 = tLValuationClaimModel4;
                                                tLValuationConditionCategoryModel2 = tLValuationConditionCategoryModel;
                                                str3 = str;
                                                j2 = j;
                                                localDateTime4 = localDateTime3;
                                                tLValuationRequestStatus6 = tLValuationRequestStatus5;
                                                str4 = standardDateString$default;
                                                tLValuationVehicleOwnerModel3 = tLValuationVehicleOwnerModel2;
                                                i7 = i5;
                                                list2 = listEmptyList;
                                                TLValuationRefurbishmentsModel tLValuationRefurbishmentsModel = (TLValuationRefurbishmentsModel) objCreateInstance4;
                                                if (i7 != 0) {
                                                    z4 = true;
                                                } else {
                                                    z4 = false;
                                                }
                                                return new TLValuationRequestModel(j2, list2, tLValuationVehicleOwnerModel3, str3, tLValuationRequestStatus6, localDateTime4, str4, z4, false, tLValuationClaimModel5, tLValuationDetailModel4, tLValuationConditionCategoryModel2, tLValuationRefurbishmentsModel, 256, (DefaultConstructorMarker) null);
                                            }
                                            obj2 = coroutine_suspended;
                                            i4 = i3;
                                            iSharedWorkfileService4 = iSharedWorkfileService3;
                                            str2 = "-";
                                            localDateTime = null;
                                            standardDateString$default = str2;
                                            if (updatedVehicleValuationRequest != null) {
                                                vehicleValuedDate = updatedVehicleValuationRequest.getVehicleValuedDate();
                                            } else {
                                                vehicleValuedDate = localDateTime;
                                            }
                                            TLValuationConditionCategoryModelFactory tLValuationConditionCategoryModelFactory2 = new TLValuationConditionCategoryModelFactory(iTLValuationService5, iTLValuationOfficeConfigService3, this.$workfileModel);
                                            selectedItem = tLValuationDetailModel2.getValuationUserId().getSelectedItem();
                                            if (selectedItem != null) {
                                                value2 = selectedItem.getValue();
                                            } else {
                                                value2 = null;
                                            }
                                            String value4 = tLValuationDetailModel2.getZipWhereGaraged().getValue();
                                            if (i2 != 0) {
                                                z2 = true;
                                            } else {
                                                z2 = false;
                                            }
                                            this.L$0 = SpillingKt.nullOutSpilledVariable(sharedAppViewModel5);
                                            this.L$1 = iTLValuationService5;
                                            this.L$2 = SpillingKt.nullOutSpilledVariable(iSharedWorkfileService4);
                                            this.L$3 = SpillingKt.nullOutSpilledVariable(iTLValuationOfficeConfigService3);
                                            this.L$4 = SpillingKt.nullOutSpilledVariable(iWorkfileValidationService5);
                                            this.L$5 = SpillingKt.nullOutSpilledVariable(iTLValuationReportService4);
                                            this.L$6 = SpillingKt.nullOutSpilledVariable(mandatoryFields5);
                                            this.L$7 = SpillingKt.nullOutSpilledVariable(getValuationProfilesResponse4);
                                            this.L$8 = SpillingKt.nullOutSpilledVariable(valuationResponse4);
                                            this.L$9 = tLValuationClaimModel3;
                                            this.L$10 = tLValuationDetailModel2;
                                            this.L$11 = SpillingKt.nullOutSpilledVariable(updatedVehicleValuationRequest);
                                            this.L$12 = SpillingKt.nullOutSpilledVariable(tLValuationRequestStatus3);
                                            this.L$13 = SpillingKt.nullOutSpilledVariable(listEmptyList);
                                            this.L$14 = listEmptyList;
                                            this.L$15 = tLValuationVehicleOwnerModel;
                                            this.L$16 = str;
                                            this.L$17 = tLValuationRequestStatus3;
                                            this.L$18 = standardDateString$default;
                                            this.L$19 = vehicleValuedDate;
                                            this.I$0 = i2;
                                            this.J$0 = workfileId;
                                            i5 = i4;
                                            this.I$1 = i5;
                                            localDateTime2 = vehicleValuedDate;
                                            this.label = 7;
                                            objCreateInstance3 = tLValuationConditionCategoryModelFactory2.createInstance(value2, value4, false, z2, this);
                                            obj3 = obj2;
                                            if (objCreateInstance3 == obj3) {
                                                return obj3;
                                            }
                                            ITLValuationService iTLValuationService10 = iTLValuationService5;
                                            tLValuationVehicleOwnerModel2 = tLValuationVehicleOwnerModel;
                                            iTLValuationService6 = iTLValuationService10;
                                            iTLValuationReportService5 = iTLValuationReportService4;
                                            obj = objCreateInstance3;
                                            tLValuationRequestStatus4 = tLValuationRequestStatus3;
                                            tLValuationDetailModel3 = tLValuationDetailModel2;
                                            iTLValuationOfficeConfigService4 = iTLValuationOfficeConfigService3;
                                            i6 = i2;
                                            tLValuationRequestStatus5 = tLValuationRequestStatus4;
                                            tLValuationClaimModel4 = tLValuationClaimModel3;
                                            j = workfileId;
                                            localDateTime3 = localDateTime2;
                                            list = listEmptyList;
                                            tLValuationConditionCategoryModel = (TLValuationConditionCategoryModel) obj;
                                            obj4 = obj3;
                                            TLValuationRefurbishmentsModelFactory tLValuationRefurbishmentsModelFactory2 = new TLValuationRefurbishmentsModelFactory(iTLValuationService6);
                                            if (i6 != 0) {
                                                z3 = true;
                                            } else {
                                                z3 = false;
                                            }
                                            ITLValuationService iTLValuationService11 = iTLValuationService6;
                                            vehicle3 = this.$workfileModel.getVehicle();
                                            if (vehicle3 != null) {
                                                typeCode = vehicle3.getTypeCode();
                                            } else {
                                                typeCode = null;
                                            }
                                            this.L$0 = SpillingKt.nullOutSpilledVariable(sharedAppViewModel5);
                                            this.L$1 = SpillingKt.nullOutSpilledVariable(iTLValuationService11);
                                            this.L$2 = SpillingKt.nullOutSpilledVariable(iSharedWorkfileService4);
                                            this.L$3 = SpillingKt.nullOutSpilledVariable(iTLValuationOfficeConfigService4);
                                            this.L$4 = SpillingKt.nullOutSpilledVariable(iWorkfileValidationService5);
                                            this.L$5 = SpillingKt.nullOutSpilledVariable(iTLValuationReportService5);
                                            this.L$6 = SpillingKt.nullOutSpilledVariable(mandatoryFields5);
                                            this.L$7 = SpillingKt.nullOutSpilledVariable(getValuationProfilesResponse4);
                                            this.L$8 = SpillingKt.nullOutSpilledVariable(valuationResponse4);
                                            this.L$9 = tLValuationClaimModel4;
                                            this.L$10 = tLValuationDetailModel3;
                                            this.L$11 = SpillingKt.nullOutSpilledVariable(updatedVehicleValuationRequest);
                                            this.L$12 = SpillingKt.nullOutSpilledVariable(tLValuationRequestStatus4);
                                            this.L$13 = SpillingKt.nullOutSpilledVariable(list);
                                            this.L$14 = listEmptyList;
                                            this.L$15 = tLValuationVehicleOwnerModel2;
                                            this.L$16 = str;
                                            this.L$17 = tLValuationRequestStatus5;
                                            this.L$18 = standardDateString$default;
                                            this.L$19 = localDateTime3;
                                            this.L$20 = tLValuationConditionCategoryModel;
                                            this.I$0 = i6;
                                            this.J$0 = j;
                                            this.I$1 = i5;
                                            this.label = 8;
                                            objCreateInstance4 = tLValuationRefurbishmentsModelFactory2.createInstance(z3, typeCode, this);
                                            if (objCreateInstance4 == obj4) {
                                                return obj4;
                                            }
                                            tLValuationDetailModel4 = tLValuationDetailModel3;
                                            tLValuationClaimModel5 = tLValuationClaimModel4;
                                            tLValuationConditionCategoryModel2 = tLValuationConditionCategoryModel;
                                            str3 = str;
                                            j2 = j;
                                            localDateTime4 = localDateTime3;
                                            tLValuationRequestStatus6 = tLValuationRequestStatus5;
                                            str4 = standardDateString$default;
                                            tLValuationVehicleOwnerModel3 = tLValuationVehicleOwnerModel2;
                                            i7 = i5;
                                            list2 = listEmptyList;
                                            TLValuationRefurbishmentsModel tLValuationRefurbishmentsModel2 = (TLValuationRefurbishmentsModel) objCreateInstance4;
                                            if (i7 != 0) {
                                                z4 = true;
                                            } else {
                                                z4 = false;
                                            }
                                            return new TLValuationRequestModel(j2, list2, tLValuationVehicleOwnerModel3, str3, tLValuationRequestStatus6, localDateTime4, str4, z4, false, tLValuationClaimModel5, tLValuationDetailModel4, tLValuationConditionCategoryModel2, tLValuationRefurbishmentsModel2, 256, (DefaultConstructorMarker) null);
                                        }
                                        valuationResponse3 = valuationResponse2;
                                        tLValuationRequestStatus = TLValuationRequestStatus.NotSubmitted;
                                        listEmptyList = CollectionsKt.emptyList();
                                        tLValuationRequestStatus2 = tLValuationRequestStatus;
                                        if (vehicleValuationRequest3 != null) {
                                            getValuationProfilesResponse5 = getValuationProfilesResponse3;
                                            this.L$0 = sharedAppViewModel3;
                                            this.L$1 = iTLValuationService5;
                                            mandatoryFields6 = mandatoryFields4;
                                            this.L$2 = SpillingKt.nullOutSpilledVariable(iSharedWorkfileService3);
                                            this.L$3 = iTLValuationOfficeConfigService3;
                                            this.L$4 = SpillingKt.nullOutSpilledVariable(iWorkfileValidationService4);
                                            this.L$5 = iTLValuationReportService3;
                                            this.L$6 = SpillingKt.nullOutSpilledVariable(mandatoryFields6);
                                            this.L$7 = SpillingKt.nullOutSpilledVariable(getValuationProfilesResponse5);
                                            this.L$8 = SpillingKt.nullOutSpilledVariable(valuationResponse3);
                                            this.L$9 = tLValuationClaimModel2;
                                            this.L$10 = tLValuationDetailModel;
                                            this.L$11 = SpillingKt.nullOutSpilledVariable(vehicleValuationRequest3);
                                            this.L$12 = SpillingKt.nullOutSpilledVariable(tLValuationRequestStatus2);
                                            this.L$13 = SpillingKt.nullOutSpilledVariable(listEmptyList);
                                            this.I$0 = i;
                                            this.label = 6;
                                            objUpdateStatusIfValued = ValuationRequestStatusUpdater.INSTANCE.updateStatusIfValued(iTLValuationService5, vehicleValuationRequest3, this);
                                            if (objUpdateStatusIfValued != coroutine_suspended) {
                                                valuationResponse4 = valuationResponse3;
                                                getValuationProfilesResponse6 = getValuationProfilesResponse5;
                                                mandatoryFields7 = mandatoryFields6;
                                                updateStatusIfValuedResult = (UpdateStatusIfValuedResult) objUpdateStatusIfValued;
                                                TLValuationRequestStatus valuationRequestStatus2 = updateStatusIfValuedResult.getValuationRequestStatus();
                                                updatedVehicleValuationRequest = updateStatusIfValuedResult.getUpdatedVehicleValuationRequest();
                                                int i9 = i;
                                                List<ValuationOutputReport> reports2 = updateStatusIfValuedResult.getReports();
                                                TLValuationDetailModel tLValuationDetailModel6 = tLValuationDetailModel;
                                                arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(reports2, 10));
                                                it = reports2.iterator();
                                                while (it.hasNext()) {
                                                    it2 = it;
                                                    valuationReportTypeFromType = ValuationReportType.INSTANCE.fromType(((ValuationOutputReport) it.next()).getReportType());
                                                    if (valuationReportTypeFromType != null) {
                                                        throw new CCCException("ReportType is null for valuation request", null, 2, null);
                                                    }
                                                    vrNumber = updateStatusIfValuedResult.getVrNumber();
                                                    if (vrNumber == null) {
                                                        vrNumber = "";
                                                    }
                                                    arrayList.add(new PDFModel(iTLValuationReportService3.generateReportCacheKey(vrNumber, valuationReportTypeFromType), valuationReportTypeFromType.getDisplayName(), valuationReportTypeFromType.getDisplayName() + ".pdf", (PDFDocumentModel) null, 8, (DefaultConstructorMarker) null));
                                                    it = it2;
                                                }
                                                getValuationProfilesResponse4 = getValuationProfilesResponse6;
                                                tLValuationRequestStatus3 = valuationRequestStatus2;
                                                listEmptyList = arrayList;
                                                tLValuationClaimModel3 = tLValuationClaimModel2;
                                                tLValuationDetailModel2 = tLValuationDetailModel6;
                                                i2 = i9 == true ? 1 : 0;
                                                sharedAppViewModel4 = sharedAppViewModel3;
                                                mandatoryFields5 = mandatoryFields7;
                                            }
                                        } else {
                                            getValuationProfilesResponse4 = getValuationProfilesResponse3;
                                            valuationResponse4 = valuationResponse3;
                                            tLValuationClaimModel3 = tLValuationClaimModel2;
                                            tLValuationDetailModel2 = tLValuationDetailModel;
                                            tLValuationRequestStatus3 = tLValuationRequestStatus2;
                                            updatedVehicleValuationRequest = vehicleValuationRequest3;
                                            i2 = i;
                                            mandatoryFields5 = mandatoryFields4;
                                            sharedAppViewModel4 = sharedAppViewModel3;
                                        }
                                        iTLValuationReportService4 = iTLValuationReportService3;
                                        workfileId = this.$workfileModel.getWorkfileId();
                                        sharedAppViewModel5 = sharedAppViewModel4;
                                        String displayName2 = this.$workfileModel.getPrimaryContact().getDisplayName(sharedAppViewModel5.getIsTech());
                                        String firstName2 = this.$workfileModel.getPrimaryContact().getFirstName();
                                        String lastName2 = this.$workfileModel.getPrimaryContact().getLastName();
                                        vehicle = this.$workfileModel.getVehicle();
                                        if (vehicle != null) {
                                            vehicleDescription = vehicle.getVehicleDescription();
                                        } else {
                                            vehicleDescription = null;
                                        }
                                        vehicle2 = this.$workfileModel.getVehicle();
                                        if (vehicle2 != null) {
                                            vin = vehicle2.getVin();
                                        } else {
                                            vin = null;
                                        }
                                        tLValuationVehicleOwnerModel = new TLValuationVehicleOwnerModel(displayName2, firstName2, lastName2, this.$workfileModel.getPrimaryPhotoGuid(), vehicleDescription, vin);
                                        if (updatedVehicleValuationRequest != null) {
                                            str = "-";
                                        } else {
                                            str = "-";
                                        }
                                        iWorkfileValidationService5 = iWorkfileValidationService4;
                                        if (tLValuationRequestStatus3 == TLValuationRequestStatus.NotSubmitted) {
                                            i3 = 1;
                                        } else {
                                            i3 = 0;
                                        }
                                        if (updatedVehicleValuationRequest != null) {
                                            iSharedWorkfileService4 = iSharedWorkfileService3;
                                            vehicleValuedDate2 = updatedVehicleValuationRequest.getVehicleValuedDate();
                                            obj2 = coroutine_suspended;
                                            i4 = i3;
                                            str2 = "-";
                                            localDateTime = null;
                                            if (vehicleValuedDate2 != null) {
                                            }
                                            if (updatedVehicleValuationRequest != null) {
                                                vehicleValuedDate = updatedVehicleValuationRequest.getVehicleValuedDate();
                                            } else {
                                                vehicleValuedDate = localDateTime;
                                            }
                                            TLValuationConditionCategoryModelFactory tLValuationConditionCategoryModelFactory3 = new TLValuationConditionCategoryModelFactory(iTLValuationService5, iTLValuationOfficeConfigService3, this.$workfileModel);
                                            selectedItem = tLValuationDetailModel2.getValuationUserId().getSelectedItem();
                                            if (selectedItem != null) {
                                                value2 = selectedItem.getValue();
                                            } else {
                                                value2 = null;
                                            }
                                            String value5 = tLValuationDetailModel2.getZipWhereGaraged().getValue();
                                            if (i2 != 0) {
                                                z2 = true;
                                            } else {
                                                z2 = false;
                                            }
                                            this.L$0 = SpillingKt.nullOutSpilledVariable(sharedAppViewModel5);
                                            this.L$1 = iTLValuationService5;
                                            this.L$2 = SpillingKt.nullOutSpilledVariable(iSharedWorkfileService4);
                                            this.L$3 = SpillingKt.nullOutSpilledVariable(iTLValuationOfficeConfigService3);
                                            this.L$4 = SpillingKt.nullOutSpilledVariable(iWorkfileValidationService5);
                                            this.L$5 = SpillingKt.nullOutSpilledVariable(iTLValuationReportService4);
                                            this.L$6 = SpillingKt.nullOutSpilledVariable(mandatoryFields5);
                                            this.L$7 = SpillingKt.nullOutSpilledVariable(getValuationProfilesResponse4);
                                            this.L$8 = SpillingKt.nullOutSpilledVariable(valuationResponse4);
                                            this.L$9 = tLValuationClaimModel3;
                                            this.L$10 = tLValuationDetailModel2;
                                            this.L$11 = SpillingKt.nullOutSpilledVariable(updatedVehicleValuationRequest);
                                            this.L$12 = SpillingKt.nullOutSpilledVariable(tLValuationRequestStatus3);
                                            this.L$13 = SpillingKt.nullOutSpilledVariable(listEmptyList);
                                            this.L$14 = listEmptyList;
                                            this.L$15 = tLValuationVehicleOwnerModel;
                                            this.L$16 = str;
                                            this.L$17 = tLValuationRequestStatus3;
                                            this.L$18 = standardDateString$default;
                                            this.L$19 = vehicleValuedDate;
                                            this.I$0 = i2;
                                            this.J$0 = workfileId;
                                            i5 = i4;
                                            this.I$1 = i5;
                                            localDateTime2 = vehicleValuedDate;
                                            this.label = 7;
                                            objCreateInstance3 = tLValuationConditionCategoryModelFactory3.createInstance(value2, value5, false, z2, this);
                                            obj3 = obj2;
                                            if (objCreateInstance3 == obj3) {
                                                return obj3;
                                            }
                                            ITLValuationService iTLValuationService12 = iTLValuationService5;
                                            tLValuationVehicleOwnerModel2 = tLValuationVehicleOwnerModel;
                                            iTLValuationService6 = iTLValuationService12;
                                            iTLValuationReportService5 = iTLValuationReportService4;
                                            obj = objCreateInstance3;
                                            tLValuationRequestStatus4 = tLValuationRequestStatus3;
                                            tLValuationDetailModel3 = tLValuationDetailModel2;
                                            iTLValuationOfficeConfigService4 = iTLValuationOfficeConfigService3;
                                            i6 = i2;
                                            tLValuationRequestStatus5 = tLValuationRequestStatus4;
                                            tLValuationClaimModel4 = tLValuationClaimModel3;
                                            j = workfileId;
                                            localDateTime3 = localDateTime2;
                                            list = listEmptyList;
                                            tLValuationConditionCategoryModel = (TLValuationConditionCategoryModel) obj;
                                            obj4 = obj3;
                                            TLValuationRefurbishmentsModelFactory tLValuationRefurbishmentsModelFactory3 = new TLValuationRefurbishmentsModelFactory(iTLValuationService6);
                                            if (i6 != 0) {
                                                z3 = true;
                                            } else {
                                                z3 = false;
                                            }
                                            ITLValuationService iTLValuationService13 = iTLValuationService6;
                                            vehicle3 = this.$workfileModel.getVehicle();
                                            if (vehicle3 != null) {
                                                typeCode = vehicle3.getTypeCode();
                                            } else {
                                                typeCode = null;
                                            }
                                            this.L$0 = SpillingKt.nullOutSpilledVariable(sharedAppViewModel5);
                                            this.L$1 = SpillingKt.nullOutSpilledVariable(iTLValuationService13);
                                            this.L$2 = SpillingKt.nullOutSpilledVariable(iSharedWorkfileService4);
                                            this.L$3 = SpillingKt.nullOutSpilledVariable(iTLValuationOfficeConfigService4);
                                            this.L$4 = SpillingKt.nullOutSpilledVariable(iWorkfileValidationService5);
                                            this.L$5 = SpillingKt.nullOutSpilledVariable(iTLValuationReportService5);
                                            this.L$6 = SpillingKt.nullOutSpilledVariable(mandatoryFields5);
                                            this.L$7 = SpillingKt.nullOutSpilledVariable(getValuationProfilesResponse4);
                                            this.L$8 = SpillingKt.nullOutSpilledVariable(valuationResponse4);
                                            this.L$9 = tLValuationClaimModel4;
                                            this.L$10 = tLValuationDetailModel3;
                                            this.L$11 = SpillingKt.nullOutSpilledVariable(updatedVehicleValuationRequest);
                                            this.L$12 = SpillingKt.nullOutSpilledVariable(tLValuationRequestStatus4);
                                            this.L$13 = SpillingKt.nullOutSpilledVariable(list);
                                            this.L$14 = listEmptyList;
                                            this.L$15 = tLValuationVehicleOwnerModel2;
                                            this.L$16 = str;
                                            this.L$17 = tLValuationRequestStatus5;
                                            this.L$18 = standardDateString$default;
                                            this.L$19 = localDateTime3;
                                            this.L$20 = tLValuationConditionCategoryModel;
                                            this.I$0 = i6;
                                            this.J$0 = j;
                                            this.I$1 = i5;
                                            this.label = 8;
                                            objCreateInstance4 = tLValuationRefurbishmentsModelFactory3.createInstance(z3, typeCode, this);
                                            if (objCreateInstance4 == obj4) {
                                                return obj4;
                                            }
                                            tLValuationDetailModel4 = tLValuationDetailModel3;
                                            tLValuationClaimModel5 = tLValuationClaimModel4;
                                            tLValuationConditionCategoryModel2 = tLValuationConditionCategoryModel;
                                            str3 = str;
                                            j2 = j;
                                            localDateTime4 = localDateTime3;
                                            tLValuationRequestStatus6 = tLValuationRequestStatus5;
                                            str4 = standardDateString$default;
                                            tLValuationVehicleOwnerModel3 = tLValuationVehicleOwnerModel2;
                                            i7 = i5;
                                            list2 = listEmptyList;
                                            TLValuationRefurbishmentsModel tLValuationRefurbishmentsModel3 = (TLValuationRefurbishmentsModel) objCreateInstance4;
                                            if (i7 != 0) {
                                                z4 = true;
                                            } else {
                                                z4 = false;
                                            }
                                            return new TLValuationRequestModel(j2, list2, tLValuationVehicleOwnerModel3, str3, tLValuationRequestStatus6, localDateTime4, str4, z4, false, tLValuationClaimModel5, tLValuationDetailModel4, tLValuationConditionCategoryModel2, tLValuationRefurbishmentsModel3, 256, (DefaultConstructorMarker) null);
                                        }
                                        obj2 = coroutine_suspended;
                                        i4 = i3;
                                        iSharedWorkfileService4 = iSharedWorkfileService3;
                                        str2 = "-";
                                        localDateTime = null;
                                        standardDateString$default = str2;
                                        if (updatedVehicleValuationRequest != null) {
                                            vehicleValuedDate = updatedVehicleValuationRequest.getVehicleValuedDate();
                                        } else {
                                            vehicleValuedDate = localDateTime;
                                        }
                                        TLValuationConditionCategoryModelFactory tLValuationConditionCategoryModelFactory4 = new TLValuationConditionCategoryModelFactory(iTLValuationService5, iTLValuationOfficeConfigService3, this.$workfileModel);
                                        selectedItem = tLValuationDetailModel2.getValuationUserId().getSelectedItem();
                                        if (selectedItem != null) {
                                            value2 = selectedItem.getValue();
                                        } else {
                                            value2 = null;
                                        }
                                        String value6 = tLValuationDetailModel2.getZipWhereGaraged().getValue();
                                        if (i2 != 0) {
                                            z2 = true;
                                        } else {
                                            z2 = false;
                                        }
                                        this.L$0 = SpillingKt.nullOutSpilledVariable(sharedAppViewModel5);
                                        this.L$1 = iTLValuationService5;
                                        this.L$2 = SpillingKt.nullOutSpilledVariable(iSharedWorkfileService4);
                                        this.L$3 = SpillingKt.nullOutSpilledVariable(iTLValuationOfficeConfigService3);
                                        this.L$4 = SpillingKt.nullOutSpilledVariable(iWorkfileValidationService5);
                                        this.L$5 = SpillingKt.nullOutSpilledVariable(iTLValuationReportService4);
                                        this.L$6 = SpillingKt.nullOutSpilledVariable(mandatoryFields5);
                                        this.L$7 = SpillingKt.nullOutSpilledVariable(getValuationProfilesResponse4);
                                        this.L$8 = SpillingKt.nullOutSpilledVariable(valuationResponse4);
                                        this.L$9 = tLValuationClaimModel3;
                                        this.L$10 = tLValuationDetailModel2;
                                        this.L$11 = SpillingKt.nullOutSpilledVariable(updatedVehicleValuationRequest);
                                        this.L$12 = SpillingKt.nullOutSpilledVariable(tLValuationRequestStatus3);
                                        this.L$13 = SpillingKt.nullOutSpilledVariable(listEmptyList);
                                        this.L$14 = listEmptyList;
                                        this.L$15 = tLValuationVehicleOwnerModel;
                                        this.L$16 = str;
                                        this.L$17 = tLValuationRequestStatus3;
                                        this.L$18 = standardDateString$default;
                                        this.L$19 = vehicleValuedDate;
                                        this.I$0 = i2;
                                        this.J$0 = workfileId;
                                        i5 = i4;
                                        this.I$1 = i5;
                                        localDateTime2 = vehicleValuedDate;
                                        this.label = 7;
                                        objCreateInstance3 = tLValuationConditionCategoryModelFactory4.createInstance(value2, value6, false, z2, this);
                                        obj3 = obj2;
                                        if (objCreateInstance3 == obj3) {
                                            return obj3;
                                        }
                                        ITLValuationService iTLValuationService14 = iTLValuationService5;
                                        tLValuationVehicleOwnerModel2 = tLValuationVehicleOwnerModel;
                                        iTLValuationService6 = iTLValuationService14;
                                        iTLValuationReportService5 = iTLValuationReportService4;
                                        obj = objCreateInstance3;
                                        tLValuationRequestStatus4 = tLValuationRequestStatus3;
                                        tLValuationDetailModel3 = tLValuationDetailModel2;
                                        iTLValuationOfficeConfigService4 = iTLValuationOfficeConfigService3;
                                        i6 = i2;
                                        tLValuationRequestStatus5 = tLValuationRequestStatus4;
                                        tLValuationClaimModel4 = tLValuationClaimModel3;
                                        j = workfileId;
                                        localDateTime3 = localDateTime2;
                                        list = listEmptyList;
                                        tLValuationConditionCategoryModel = (TLValuationConditionCategoryModel) obj;
                                        obj4 = obj3;
                                        TLValuationRefurbishmentsModelFactory tLValuationRefurbishmentsModelFactory4 = new TLValuationRefurbishmentsModelFactory(iTLValuationService6);
                                        if (i6 != 0) {
                                            z3 = true;
                                        } else {
                                            z3 = false;
                                        }
                                        ITLValuationService iTLValuationService15 = iTLValuationService6;
                                        vehicle3 = this.$workfileModel.getVehicle();
                                        if (vehicle3 != null) {
                                            typeCode = vehicle3.getTypeCode();
                                        } else {
                                            typeCode = null;
                                        }
                                        this.L$0 = SpillingKt.nullOutSpilledVariable(sharedAppViewModel5);
                                        this.L$1 = SpillingKt.nullOutSpilledVariable(iTLValuationService15);
                                        this.L$2 = SpillingKt.nullOutSpilledVariable(iSharedWorkfileService4);
                                        this.L$3 = SpillingKt.nullOutSpilledVariable(iTLValuationOfficeConfigService4);
                                        this.L$4 = SpillingKt.nullOutSpilledVariable(iWorkfileValidationService5);
                                        this.L$5 = SpillingKt.nullOutSpilledVariable(iTLValuationReportService5);
                                        this.L$6 = SpillingKt.nullOutSpilledVariable(mandatoryFields5);
                                        this.L$7 = SpillingKt.nullOutSpilledVariable(getValuationProfilesResponse4);
                                        this.L$8 = SpillingKt.nullOutSpilledVariable(valuationResponse4);
                                        this.L$9 = tLValuationClaimModel4;
                                        this.L$10 = tLValuationDetailModel3;
                                        this.L$11 = SpillingKt.nullOutSpilledVariable(updatedVehicleValuationRequest);
                                        this.L$12 = SpillingKt.nullOutSpilledVariable(tLValuationRequestStatus4);
                                        this.L$13 = SpillingKt.nullOutSpilledVariable(list);
                                        this.L$14 = listEmptyList;
                                        this.L$15 = tLValuationVehicleOwnerModel2;
                                        this.L$16 = str;
                                        this.L$17 = tLValuationRequestStatus5;
                                        this.L$18 = standardDateString$default;
                                        this.L$19 = localDateTime3;
                                        this.L$20 = tLValuationConditionCategoryModel;
                                        this.I$0 = i6;
                                        this.J$0 = j;
                                        this.I$1 = i5;
                                        this.label = 8;
                                        objCreateInstance4 = tLValuationRefurbishmentsModelFactory4.createInstance(z3, typeCode, this);
                                        if (objCreateInstance4 == obj4) {
                                            return obj4;
                                        }
                                        tLValuationDetailModel4 = tLValuationDetailModel3;
                                        tLValuationClaimModel5 = tLValuationClaimModel4;
                                        tLValuationConditionCategoryModel2 = tLValuationConditionCategoryModel;
                                        str3 = str;
                                        j2 = j;
                                        localDateTime4 = localDateTime3;
                                        tLValuationRequestStatus6 = tLValuationRequestStatus5;
                                        str4 = standardDateString$default;
                                        tLValuationVehicleOwnerModel3 = tLValuationVehicleOwnerModel2;
                                        i7 = i5;
                                        list2 = listEmptyList;
                                        TLValuationRefurbishmentsModel tLValuationRefurbishmentsModel4 = (TLValuationRefurbishmentsModel) objCreateInstance4;
                                        if (i7 != 0) {
                                            z4 = true;
                                        } else {
                                            z4 = false;
                                        }
                                        return new TLValuationRequestModel(j2, list2, tLValuationVehicleOwnerModel3, str3, tLValuationRequestStatus6, localDateTime4, str4, z4, false, tLValuationClaimModel5, tLValuationDetailModel4, tLValuationConditionCategoryModel2, tLValuationRefurbishmentsModel4, 256, (DefaultConstructorMarker) null);
                                    }
                                }
                            }
                        }
                    }
                    return coroutine_suspended;
                case 1:
                    ITLValuationReportService iTLValuationReportService8 = (ITLValuationReportService) this.L$5;
                    IWorkfileValidationService iWorkfileValidationService7 = (IWorkfileValidationService) this.L$4;
                    ITLValuationOfficeConfigService iTLValuationOfficeConfigService6 = (ITLValuationOfficeConfigService) this.L$3;
                    ISharedWorkfileService iSharedWorkfileService6 = (ISharedWorkfileService) this.L$2;
                    ITLValuationService iTLValuationService16 = (ITLValuationService) this.L$1;
                    SharedAppViewModel sharedAppViewModel7 = (SharedAppViewModel) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    sharedAppViewModel = sharedAppViewModel7;
                    iWorkfileValidationService = iWorkfileValidationService7;
                    iTLValuationReportService = iTLValuationReportService8;
                    iTLValuationService = iTLValuationService16;
                    iSharedWorkfileService = iSharedWorkfileService6;
                    iTLValuationOfficeConfigService = iTLValuationOfficeConfigService6;
                    mandatoryFields = obj;
                    valuationMandatoryFields = ((MandatoryFieldsResponse) mandatoryFields).getValuationMandatoryFields();
                    this.L$0 = sharedAppViewModel;
                    this.L$1 = iTLValuationService;
                    this.L$2 = iSharedWorkfileService;
                    this.L$3 = iTLValuationOfficeConfigService;
                    this.L$4 = SpillingKt.nullOutSpilledVariable(iWorkfileValidationService);
                    this.L$5 = iTLValuationReportService;
                    this.L$6 = valuationMandatoryFields;
                    this.label = 2;
                    valuationOfficeProfiles = iTLValuationOfficeConfigService.getValuationOfficeProfiles(this.$workfileModel.getWorkfileId(), this);
                    if (valuationOfficeProfiles != coroutine_suspended) {
                        IWorkfileValidationService iWorkfileValidationService8 = iWorkfileValidationService;
                        iTLValuationService2 = iTLValuationService;
                        mandatoryFields2 = valuationMandatoryFields;
                        iWorkfileValidationService2 = iWorkfileValidationService8;
                        getValuationProfilesResponse = (GetValuationProfilesResponse) valuationOfficeProfiles;
                        this.L$0 = sharedAppViewModel;
                        this.L$1 = iTLValuationService2;
                        this.L$2 = iSharedWorkfileService;
                        this.L$3 = iTLValuationOfficeConfigService;
                        this.L$4 = SpillingKt.nullOutSpilledVariable(iWorkfileValidationService2);
                        this.L$5 = iTLValuationReportService;
                        this.L$6 = mandatoryFields2;
                        this.L$7 = getValuationProfilesResponse;
                        this.label = 3;
                        valuationData = iTLValuationService2.getValuationData(this);
                        if (valuationData != coroutine_suspended) {
                            sharedAppViewModel2 = sharedAppViewModel;
                            iTLValuationOfficeConfigService2 = iTLValuationOfficeConfigService;
                            mandatoryFields3 = mandatoryFields2;
                            iTLValuationService3 = iTLValuationService2;
                            iWorkfileValidationService3 = iWorkfileValidationService2;
                            getValuationProfilesResponse2 = getValuationProfilesResponse;
                            iSharedWorkfileService2 = iSharedWorkfileService;
                            iTLValuationReportService2 = iTLValuationReportService;
                            valuationResponse = (ValuationResponse) valuationData;
                            if (valuationResponse == null) {
                                r11 = 0;
                            } else {
                                r11 = 0;
                            }
                            this.L$0 = sharedAppViewModel2;
                            this.L$1 = iTLValuationService3;
                            this.L$2 = SpillingKt.nullOutSpilledVariable(iSharedWorkfileService2);
                            this.L$3 = iTLValuationOfficeConfigService2;
                            this.L$4 = SpillingKt.nullOutSpilledVariable(iWorkfileValidationService3);
                            this.L$5 = iTLValuationReportService2;
                            this.L$6 = mandatoryFields3;
                            this.L$7 = getValuationProfilesResponse2;
                            this.L$8 = valuationResponse;
                            this.I$0 = r11;
                            this.label = 4;
                            objCreateInstance = new TLValuationClaimModelFactory(iSharedWorkfileService2, mandatoryFields3).createInstance(r11, this);
                            if (objCreateInstance != coroutine_suspended) {
                                ?? r51 = r11;
                                iTLValuationService4 = iTLValuationService3;
                                i = r51 == true ? 1 : 0;
                                tLValuationClaimModel = (TLValuationClaimModel) objCreateInstance;
                                TLValuationDetailModelFactory tLValuationDetailModelFactory2 = new TLValuationDetailModelFactory(iTLValuationService4, iTLValuationOfficeConfigService2, mandatoryFields3);
                                List<TotalLossIdResponse> totalLossIds2 = getValuationProfilesResponse2.getTotalLossIds();
                                SharedWorkfileModel sharedWorkfileModel2 = this.$workfileModel;
                                if (valuationResponse != null) {
                                    vehicleValuationRequest2 = valuationResponse.getVehicleValuationRequest();
                                } else {
                                    vehicleValuationRequest2 = null;
                                }
                                if (i != 0) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                value = tLValuationClaimModel.getInsuranceCompany().getValue();
                                if (value == null) {
                                    insuranceContact = tLValuationClaimModel.getInsuranceContact();
                                    if (insuranceContact != null) {
                                        value = insuranceContact.getInsuranceCompanyName();
                                    } else {
                                        value = null;
                                    }
                                    if (value == null) {
                                        value = "Insurance Company";
                                    }
                                }
                                this.L$0 = sharedAppViewModel2;
                                this.L$1 = iTLValuationService4;
                                this.L$2 = SpillingKt.nullOutSpilledVariable(iSharedWorkfileService2);
                                this.L$3 = iTLValuationOfficeConfigService2;
                                this.L$4 = SpillingKt.nullOutSpilledVariable(iWorkfileValidationService3);
                                this.L$5 = iTLValuationReportService2;
                                this.L$6 = SpillingKt.nullOutSpilledVariable(mandatoryFields3);
                                this.L$7 = SpillingKt.nullOutSpilledVariable(getValuationProfilesResponse2);
                                this.L$8 = valuationResponse;
                                this.L$9 = tLValuationClaimModel;
                                this.I$0 = i;
                                this.label = 5;
                                objCreateInstance2 = tLValuationDetailModelFactory2.createInstance(totalLossIds2, sharedWorkfileModel2, vehicleValuationRequest2, z, value, this);
                                if (objCreateInstance2 != coroutine_suspended) {
                                    ITLValuationReportService iTLValuationReportService9 = iTLValuationReportService2;
                                    getValuationProfilesResponse3 = getValuationProfilesResponse2;
                                    tLValuationClaimModel2 = tLValuationClaimModel;
                                    iTLValuationService5 = iTLValuationService4;
                                    iTLValuationOfficeConfigService3 = iTLValuationOfficeConfigService2;
                                    iTLValuationReportService3 = iTLValuationReportService9;
                                    sharedAppViewModel3 = sharedAppViewModel2;
                                    iSharedWorkfileService3 = iSharedWorkfileService2;
                                    iWorkfileValidationService4 = iWorkfileValidationService3;
                                    mandatoryFields4 = mandatoryFields3;
                                    valuationResponse2 = valuationResponse;
                                    tLValuationDetailModel = (TLValuationDetailModel) objCreateInstance2;
                                    if (valuationResponse2 != null) {
                                        vehicleValuationRequest3 = valuationResponse2.getVehicleValuationRequest();
                                    } else {
                                        vehicleValuationRequest3 = null;
                                    }
                                    if (valuationResponse2 == null) {
                                        valuationResponse3 = valuationResponse2;
                                        tLValuationRequestStatus = TLValuationRequestStatus.NotSubmitted;
                                    } else {
                                        valuationResponse3 = valuationResponse2;
                                        tLValuationRequestStatus = TLValuationRequestStatus.NotSubmitted;
                                    }
                                    listEmptyList = CollectionsKt.emptyList();
                                    tLValuationRequestStatus2 = tLValuationRequestStatus;
                                    if (vehicleValuationRequest3 != null) {
                                        getValuationProfilesResponse5 = getValuationProfilesResponse3;
                                        this.L$0 = sharedAppViewModel3;
                                        this.L$1 = iTLValuationService5;
                                        mandatoryFields6 = mandatoryFields4;
                                        this.L$2 = SpillingKt.nullOutSpilledVariable(iSharedWorkfileService3);
                                        this.L$3 = iTLValuationOfficeConfigService3;
                                        this.L$4 = SpillingKt.nullOutSpilledVariable(iWorkfileValidationService4);
                                        this.L$5 = iTLValuationReportService3;
                                        this.L$6 = SpillingKt.nullOutSpilledVariable(mandatoryFields6);
                                        this.L$7 = SpillingKt.nullOutSpilledVariable(getValuationProfilesResponse5);
                                        this.L$8 = SpillingKt.nullOutSpilledVariable(valuationResponse3);
                                        this.L$9 = tLValuationClaimModel2;
                                        this.L$10 = tLValuationDetailModel;
                                        this.L$11 = SpillingKt.nullOutSpilledVariable(vehicleValuationRequest3);
                                        this.L$12 = SpillingKt.nullOutSpilledVariable(tLValuationRequestStatus2);
                                        this.L$13 = SpillingKt.nullOutSpilledVariable(listEmptyList);
                                        this.I$0 = i;
                                        this.label = 6;
                                        objUpdateStatusIfValued = ValuationRequestStatusUpdater.INSTANCE.updateStatusIfValued(iTLValuationService5, vehicleValuationRequest3, this);
                                        if (objUpdateStatusIfValued != coroutine_suspended) {
                                            valuationResponse4 = valuationResponse3;
                                            getValuationProfilesResponse6 = getValuationProfilesResponse5;
                                            mandatoryFields7 = mandatoryFields6;
                                            updateStatusIfValuedResult = (UpdateStatusIfValuedResult) objUpdateStatusIfValued;
                                            TLValuationRequestStatus valuationRequestStatus3 = updateStatusIfValuedResult.getValuationRequestStatus();
                                            updatedVehicleValuationRequest = updateStatusIfValuedResult.getUpdatedVehicleValuationRequest();
                                            int i10 = i;
                                            List<ValuationOutputReport> reports3 = updateStatusIfValuedResult.getReports();
                                            TLValuationDetailModel tLValuationDetailModel7 = tLValuationDetailModel;
                                            arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(reports3, 10));
                                            it = reports3.iterator();
                                            while (it.hasNext()) {
                                                it2 = it;
                                                valuationReportTypeFromType = ValuationReportType.INSTANCE.fromType(((ValuationOutputReport) it.next()).getReportType());
                                                if (valuationReportTypeFromType != null) {
                                                    throw new CCCException("ReportType is null for valuation request", null, 2, null);
                                                }
                                                vrNumber = updateStatusIfValuedResult.getVrNumber();
                                                if (vrNumber == null) {
                                                    vrNumber = "";
                                                }
                                                arrayList.add(new PDFModel(iTLValuationReportService3.generateReportCacheKey(vrNumber, valuationReportTypeFromType), valuationReportTypeFromType.getDisplayName(), valuationReportTypeFromType.getDisplayName() + ".pdf", (PDFDocumentModel) null, 8, (DefaultConstructorMarker) null));
                                                it = it2;
                                            }
                                            getValuationProfilesResponse4 = getValuationProfilesResponse6;
                                            tLValuationRequestStatus3 = valuationRequestStatus3;
                                            listEmptyList = arrayList;
                                            tLValuationClaimModel3 = tLValuationClaimModel2;
                                            tLValuationDetailModel2 = tLValuationDetailModel7;
                                            i2 = i10 == true ? 1 : 0;
                                            sharedAppViewModel4 = sharedAppViewModel3;
                                            mandatoryFields5 = mandatoryFields7;
                                        }
                                    } else {
                                        getValuationProfilesResponse4 = getValuationProfilesResponse3;
                                        valuationResponse4 = valuationResponse3;
                                        tLValuationClaimModel3 = tLValuationClaimModel2;
                                        tLValuationDetailModel2 = tLValuationDetailModel;
                                        tLValuationRequestStatus3 = tLValuationRequestStatus2;
                                        updatedVehicleValuationRequest = vehicleValuationRequest3;
                                        i2 = i;
                                        mandatoryFields5 = mandatoryFields4;
                                        sharedAppViewModel4 = sharedAppViewModel3;
                                    }
                                    iTLValuationReportService4 = iTLValuationReportService3;
                                    workfileId = this.$workfileModel.getWorkfileId();
                                    sharedAppViewModel5 = sharedAppViewModel4;
                                    String displayName3 = this.$workfileModel.getPrimaryContact().getDisplayName(sharedAppViewModel5.getIsTech());
                                    String firstName3 = this.$workfileModel.getPrimaryContact().getFirstName();
                                    String lastName3 = this.$workfileModel.getPrimaryContact().getLastName();
                                    vehicle = this.$workfileModel.getVehicle();
                                    if (vehicle != null) {
                                        vehicleDescription = vehicle.getVehicleDescription();
                                    } else {
                                        vehicleDescription = null;
                                    }
                                    vehicle2 = this.$workfileModel.getVehicle();
                                    if (vehicle2 != null) {
                                        vin = vehicle2.getVin();
                                    } else {
                                        vin = null;
                                    }
                                    tLValuationVehicleOwnerModel = new TLValuationVehicleOwnerModel(displayName3, firstName3, lastName3, this.$workfileModel.getPrimaryPhotoGuid(), vehicleDescription, vin);
                                    if (updatedVehicleValuationRequest != null) {
                                        str = "-";
                                    } else {
                                        str = "-";
                                    }
                                    iWorkfileValidationService5 = iWorkfileValidationService4;
                                    if (tLValuationRequestStatus3 == TLValuationRequestStatus.NotSubmitted) {
                                        i3 = 1;
                                    } else {
                                        i3 = 0;
                                    }
                                    if (updatedVehicleValuationRequest != null) {
                                        iSharedWorkfileService4 = iSharedWorkfileService3;
                                        vehicleValuedDate2 = updatedVehicleValuationRequest.getVehicleValuedDate();
                                        obj2 = coroutine_suspended;
                                        i4 = i3;
                                        str2 = "-";
                                        localDateTime = null;
                                        if (vehicleValuedDate2 != null) {
                                            break;
                                        }
                                        if (updatedVehicleValuationRequest != null) {
                                            vehicleValuedDate = updatedVehicleValuationRequest.getVehicleValuedDate();
                                        } else {
                                            vehicleValuedDate = localDateTime;
                                        }
                                        TLValuationConditionCategoryModelFactory tLValuationConditionCategoryModelFactory5 = new TLValuationConditionCategoryModelFactory(iTLValuationService5, iTLValuationOfficeConfigService3, this.$workfileModel);
                                        selectedItem = tLValuationDetailModel2.getValuationUserId().getSelectedItem();
                                        if (selectedItem != null) {
                                            value2 = selectedItem.getValue();
                                        } else {
                                            value2 = null;
                                        }
                                        String value7 = tLValuationDetailModel2.getZipWhereGaraged().getValue();
                                        if (i2 != 0) {
                                            z2 = true;
                                        } else {
                                            z2 = false;
                                        }
                                        this.L$0 = SpillingKt.nullOutSpilledVariable(sharedAppViewModel5);
                                        this.L$1 = iTLValuationService5;
                                        this.L$2 = SpillingKt.nullOutSpilledVariable(iSharedWorkfileService4);
                                        this.L$3 = SpillingKt.nullOutSpilledVariable(iTLValuationOfficeConfigService3);
                                        this.L$4 = SpillingKt.nullOutSpilledVariable(iWorkfileValidationService5);
                                        this.L$5 = SpillingKt.nullOutSpilledVariable(iTLValuationReportService4);
                                        this.L$6 = SpillingKt.nullOutSpilledVariable(mandatoryFields5);
                                        this.L$7 = SpillingKt.nullOutSpilledVariable(getValuationProfilesResponse4);
                                        this.L$8 = SpillingKt.nullOutSpilledVariable(valuationResponse4);
                                        this.L$9 = tLValuationClaimModel3;
                                        this.L$10 = tLValuationDetailModel2;
                                        this.L$11 = SpillingKt.nullOutSpilledVariable(updatedVehicleValuationRequest);
                                        this.L$12 = SpillingKt.nullOutSpilledVariable(tLValuationRequestStatus3);
                                        this.L$13 = SpillingKt.nullOutSpilledVariable(listEmptyList);
                                        this.L$14 = listEmptyList;
                                        this.L$15 = tLValuationVehicleOwnerModel;
                                        this.L$16 = str;
                                        this.L$17 = tLValuationRequestStatus3;
                                        this.L$18 = standardDateString$default;
                                        this.L$19 = vehicleValuedDate;
                                        this.I$0 = i2;
                                        this.J$0 = workfileId;
                                        i5 = i4;
                                        this.I$1 = i5;
                                        localDateTime2 = vehicleValuedDate;
                                        this.label = 7;
                                        objCreateInstance3 = tLValuationConditionCategoryModelFactory5.createInstance(value2, value7, false, z2, this);
                                        obj3 = obj2;
                                        if (objCreateInstance3 == obj3) {
                                            return obj3;
                                        }
                                        ITLValuationService iTLValuationService17 = iTLValuationService5;
                                        tLValuationVehicleOwnerModel2 = tLValuationVehicleOwnerModel;
                                        iTLValuationService6 = iTLValuationService17;
                                        iTLValuationReportService5 = iTLValuationReportService4;
                                        obj = objCreateInstance3;
                                        tLValuationRequestStatus4 = tLValuationRequestStatus3;
                                        tLValuationDetailModel3 = tLValuationDetailModel2;
                                        iTLValuationOfficeConfigService4 = iTLValuationOfficeConfigService3;
                                        i6 = i2;
                                        tLValuationRequestStatus5 = tLValuationRequestStatus4;
                                        tLValuationClaimModel4 = tLValuationClaimModel3;
                                        j = workfileId;
                                        localDateTime3 = localDateTime2;
                                        list = listEmptyList;
                                        tLValuationConditionCategoryModel = (TLValuationConditionCategoryModel) obj;
                                        obj4 = obj3;
                                        TLValuationRefurbishmentsModelFactory tLValuationRefurbishmentsModelFactory5 = new TLValuationRefurbishmentsModelFactory(iTLValuationService6);
                                        if (i6 != 0) {
                                            z3 = true;
                                        } else {
                                            z3 = false;
                                        }
                                        ITLValuationService iTLValuationService18 = iTLValuationService6;
                                        vehicle3 = this.$workfileModel.getVehicle();
                                        if (vehicle3 != null) {
                                            typeCode = vehicle3.getTypeCode();
                                        } else {
                                            typeCode = null;
                                        }
                                        this.L$0 = SpillingKt.nullOutSpilledVariable(sharedAppViewModel5);
                                        this.L$1 = SpillingKt.nullOutSpilledVariable(iTLValuationService18);
                                        this.L$2 = SpillingKt.nullOutSpilledVariable(iSharedWorkfileService4);
                                        this.L$3 = SpillingKt.nullOutSpilledVariable(iTLValuationOfficeConfigService4);
                                        this.L$4 = SpillingKt.nullOutSpilledVariable(iWorkfileValidationService5);
                                        this.L$5 = SpillingKt.nullOutSpilledVariable(iTLValuationReportService5);
                                        this.L$6 = SpillingKt.nullOutSpilledVariable(mandatoryFields5);
                                        this.L$7 = SpillingKt.nullOutSpilledVariable(getValuationProfilesResponse4);
                                        this.L$8 = SpillingKt.nullOutSpilledVariable(valuationResponse4);
                                        this.L$9 = tLValuationClaimModel4;
                                        this.L$10 = tLValuationDetailModel3;
                                        this.L$11 = SpillingKt.nullOutSpilledVariable(updatedVehicleValuationRequest);
                                        this.L$12 = SpillingKt.nullOutSpilledVariable(tLValuationRequestStatus4);
                                        this.L$13 = SpillingKt.nullOutSpilledVariable(list);
                                        this.L$14 = listEmptyList;
                                        this.L$15 = tLValuationVehicleOwnerModel2;
                                        this.L$16 = str;
                                        this.L$17 = tLValuationRequestStatus5;
                                        this.L$18 = standardDateString$default;
                                        this.L$19 = localDateTime3;
                                        this.L$20 = tLValuationConditionCategoryModel;
                                        this.I$0 = i6;
                                        this.J$0 = j;
                                        this.I$1 = i5;
                                        this.label = 8;
                                        objCreateInstance4 = tLValuationRefurbishmentsModelFactory5.createInstance(z3, typeCode, this);
                                        if (objCreateInstance4 == obj4) {
                                            return obj4;
                                        }
                                        tLValuationDetailModel4 = tLValuationDetailModel3;
                                        tLValuationClaimModel5 = tLValuationClaimModel4;
                                        tLValuationConditionCategoryModel2 = tLValuationConditionCategoryModel;
                                        str3 = str;
                                        j2 = j;
                                        localDateTime4 = localDateTime3;
                                        tLValuationRequestStatus6 = tLValuationRequestStatus5;
                                        str4 = standardDateString$default;
                                        tLValuationVehicleOwnerModel3 = tLValuationVehicleOwnerModel2;
                                        i7 = i5;
                                        list2 = listEmptyList;
                                        TLValuationRefurbishmentsModel tLValuationRefurbishmentsModel5 = (TLValuationRefurbishmentsModel) objCreateInstance4;
                                        if (i7 != 0) {
                                            z4 = true;
                                        } else {
                                            z4 = false;
                                        }
                                        return new TLValuationRequestModel(j2, list2, tLValuationVehicleOwnerModel3, str3, tLValuationRequestStatus6, localDateTime4, str4, z4, false, tLValuationClaimModel5, tLValuationDetailModel4, tLValuationConditionCategoryModel2, tLValuationRefurbishmentsModel5, 256, (DefaultConstructorMarker) null);
                                    }
                                    obj2 = coroutine_suspended;
                                    i4 = i3;
                                    iSharedWorkfileService4 = iSharedWorkfileService3;
                                    str2 = "-";
                                    localDateTime = null;
                                    standardDateString$default = str2;
                                    if (updatedVehicleValuationRequest != null) {
                                        vehicleValuedDate = updatedVehicleValuationRequest.getVehicleValuedDate();
                                    } else {
                                        vehicleValuedDate = localDateTime;
                                    }
                                    TLValuationConditionCategoryModelFactory tLValuationConditionCategoryModelFactory6 = new TLValuationConditionCategoryModelFactory(iTLValuationService5, iTLValuationOfficeConfigService3, this.$workfileModel);
                                    selectedItem = tLValuationDetailModel2.getValuationUserId().getSelectedItem();
                                    if (selectedItem != null) {
                                        value2 = selectedItem.getValue();
                                    } else {
                                        value2 = null;
                                    }
                                    String value8 = tLValuationDetailModel2.getZipWhereGaraged().getValue();
                                    if (i2 != 0) {
                                        z2 = true;
                                    } else {
                                        z2 = false;
                                    }
                                    this.L$0 = SpillingKt.nullOutSpilledVariable(sharedAppViewModel5);
                                    this.L$1 = iTLValuationService5;
                                    this.L$2 = SpillingKt.nullOutSpilledVariable(iSharedWorkfileService4);
                                    this.L$3 = SpillingKt.nullOutSpilledVariable(iTLValuationOfficeConfigService3);
                                    this.L$4 = SpillingKt.nullOutSpilledVariable(iWorkfileValidationService5);
                                    this.L$5 = SpillingKt.nullOutSpilledVariable(iTLValuationReportService4);
                                    this.L$6 = SpillingKt.nullOutSpilledVariable(mandatoryFields5);
                                    this.L$7 = SpillingKt.nullOutSpilledVariable(getValuationProfilesResponse4);
                                    this.L$8 = SpillingKt.nullOutSpilledVariable(valuationResponse4);
                                    this.L$9 = tLValuationClaimModel3;
                                    this.L$10 = tLValuationDetailModel2;
                                    this.L$11 = SpillingKt.nullOutSpilledVariable(updatedVehicleValuationRequest);
                                    this.L$12 = SpillingKt.nullOutSpilledVariable(tLValuationRequestStatus3);
                                    this.L$13 = SpillingKt.nullOutSpilledVariable(listEmptyList);
                                    this.L$14 = listEmptyList;
                                    this.L$15 = tLValuationVehicleOwnerModel;
                                    this.L$16 = str;
                                    this.L$17 = tLValuationRequestStatus3;
                                    this.L$18 = standardDateString$default;
                                    this.L$19 = vehicleValuedDate;
                                    this.I$0 = i2;
                                    this.J$0 = workfileId;
                                    i5 = i4;
                                    this.I$1 = i5;
                                    localDateTime2 = vehicleValuedDate;
                                    this.label = 7;
                                    objCreateInstance3 = tLValuationConditionCategoryModelFactory6.createInstance(value2, value8, false, z2, this);
                                    obj3 = obj2;
                                    if (objCreateInstance3 == obj3) {
                                        return obj3;
                                    }
                                    ITLValuationService iTLValuationService19 = iTLValuationService5;
                                    tLValuationVehicleOwnerModel2 = tLValuationVehicleOwnerModel;
                                    iTLValuationService6 = iTLValuationService19;
                                    iTLValuationReportService5 = iTLValuationReportService4;
                                    obj = objCreateInstance3;
                                    tLValuationRequestStatus4 = tLValuationRequestStatus3;
                                    tLValuationDetailModel3 = tLValuationDetailModel2;
                                    iTLValuationOfficeConfigService4 = iTLValuationOfficeConfigService3;
                                    i6 = i2;
                                    tLValuationRequestStatus5 = tLValuationRequestStatus4;
                                    tLValuationClaimModel4 = tLValuationClaimModel3;
                                    j = workfileId;
                                    localDateTime3 = localDateTime2;
                                    list = listEmptyList;
                                    tLValuationConditionCategoryModel = (TLValuationConditionCategoryModel) obj;
                                    obj4 = obj3;
                                    TLValuationRefurbishmentsModelFactory tLValuationRefurbishmentsModelFactory6 = new TLValuationRefurbishmentsModelFactory(iTLValuationService6);
                                    if (i6 != 0) {
                                        z3 = true;
                                    } else {
                                        z3 = false;
                                    }
                                    ITLValuationService iTLValuationService110 = iTLValuationService6;
                                    vehicle3 = this.$workfileModel.getVehicle();
                                    if (vehicle3 != null) {
                                        typeCode = vehicle3.getTypeCode();
                                    } else {
                                        typeCode = null;
                                    }
                                    this.L$0 = SpillingKt.nullOutSpilledVariable(sharedAppViewModel5);
                                    this.L$1 = SpillingKt.nullOutSpilledVariable(iTLValuationService110);
                                    this.L$2 = SpillingKt.nullOutSpilledVariable(iSharedWorkfileService4);
                                    this.L$3 = SpillingKt.nullOutSpilledVariable(iTLValuationOfficeConfigService4);
                                    this.L$4 = SpillingKt.nullOutSpilledVariable(iWorkfileValidationService5);
                                    this.L$5 = SpillingKt.nullOutSpilledVariable(iTLValuationReportService5);
                                    this.L$6 = SpillingKt.nullOutSpilledVariable(mandatoryFields5);
                                    this.L$7 = SpillingKt.nullOutSpilledVariable(getValuationProfilesResponse4);
                                    this.L$8 = SpillingKt.nullOutSpilledVariable(valuationResponse4);
                                    this.L$9 = tLValuationClaimModel4;
                                    this.L$10 = tLValuationDetailModel3;
                                    this.L$11 = SpillingKt.nullOutSpilledVariable(updatedVehicleValuationRequest);
                                    this.L$12 = SpillingKt.nullOutSpilledVariable(tLValuationRequestStatus4);
                                    this.L$13 = SpillingKt.nullOutSpilledVariable(list);
                                    this.L$14 = listEmptyList;
                                    this.L$15 = tLValuationVehicleOwnerModel2;
                                    this.L$16 = str;
                                    this.L$17 = tLValuationRequestStatus5;
                                    this.L$18 = standardDateString$default;
                                    this.L$19 = localDateTime3;
                                    this.L$20 = tLValuationConditionCategoryModel;
                                    this.I$0 = i6;
                                    this.J$0 = j;
                                    this.I$1 = i5;
                                    this.label = 8;
                                    objCreateInstance4 = tLValuationRefurbishmentsModelFactory6.createInstance(z3, typeCode, this);
                                    if (objCreateInstance4 == obj4) {
                                        return obj4;
                                    }
                                    tLValuationDetailModel4 = tLValuationDetailModel3;
                                    tLValuationClaimModel5 = tLValuationClaimModel4;
                                    tLValuationConditionCategoryModel2 = tLValuationConditionCategoryModel;
                                    str3 = str;
                                    j2 = j;
                                    localDateTime4 = localDateTime3;
                                    tLValuationRequestStatus6 = tLValuationRequestStatus5;
                                    str4 = standardDateString$default;
                                    tLValuationVehicleOwnerModel3 = tLValuationVehicleOwnerModel2;
                                    i7 = i5;
                                    list2 = listEmptyList;
                                    TLValuationRefurbishmentsModel tLValuationRefurbishmentsModel6 = (TLValuationRefurbishmentsModel) objCreateInstance4;
                                    if (i7 != 0) {
                                        z4 = true;
                                    } else {
                                        z4 = false;
                                    }
                                    return new TLValuationRequestModel(j2, list2, tLValuationVehicleOwnerModel3, str3, tLValuationRequestStatus6, localDateTime4, str4, z4, false, tLValuationClaimModel5, tLValuationDetailModel4, tLValuationConditionCategoryModel2, tLValuationRefurbishmentsModel6, 256, (DefaultConstructorMarker) null);
                                }
                            }
                        }
                    }
                    return coroutine_suspended;
                case 2:
                    mandatoryFields2 = (MandatoryFields) this.L$6;
                    iTLValuationReportService = (ITLValuationReportService) this.L$5;
                    iWorkfileValidationService2 = (IWorkfileValidationService) this.L$4;
                    iTLValuationOfficeConfigService = (ITLValuationOfficeConfigService) this.L$3;
                    iSharedWorkfileService = (ISharedWorkfileService) this.L$2;
                    iTLValuationService2 = (ITLValuationService) this.L$1;
                    sharedAppViewModel = (SharedAppViewModel) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    valuationOfficeProfiles = obj;
                    getValuationProfilesResponse = (GetValuationProfilesResponse) valuationOfficeProfiles;
                    this.L$0 = sharedAppViewModel;
                    this.L$1 = iTLValuationService2;
                    this.L$2 = iSharedWorkfileService;
                    this.L$3 = iTLValuationOfficeConfigService;
                    this.L$4 = SpillingKt.nullOutSpilledVariable(iWorkfileValidationService2);
                    this.L$5 = iTLValuationReportService;
                    this.L$6 = mandatoryFields2;
                    this.L$7 = getValuationProfilesResponse;
                    this.label = 3;
                    valuationData = iTLValuationService2.getValuationData(this);
                    if (valuationData != coroutine_suspended) {
                        sharedAppViewModel2 = sharedAppViewModel;
                        iTLValuationOfficeConfigService2 = iTLValuationOfficeConfigService;
                        mandatoryFields3 = mandatoryFields2;
                        iTLValuationService3 = iTLValuationService2;
                        iWorkfileValidationService3 = iWorkfileValidationService2;
                        getValuationProfilesResponse2 = getValuationProfilesResponse;
                        iSharedWorkfileService2 = iSharedWorkfileService;
                        iTLValuationReportService2 = iTLValuationReportService;
                        valuationResponse = (ValuationResponse) valuationData;
                        if (valuationResponse == null) {
                            r11 = 0;
                        } else {
                            r11 = 0;
                        }
                        this.L$0 = sharedAppViewModel2;
                        this.L$1 = iTLValuationService3;
                        this.L$2 = SpillingKt.nullOutSpilledVariable(iSharedWorkfileService2);
                        this.L$3 = iTLValuationOfficeConfigService2;
                        this.L$4 = SpillingKt.nullOutSpilledVariable(iWorkfileValidationService3);
                        this.L$5 = iTLValuationReportService2;
                        this.L$6 = mandatoryFields3;
                        this.L$7 = getValuationProfilesResponse2;
                        this.L$8 = valuationResponse;
                        this.I$0 = r11;
                        this.label = 4;
                        objCreateInstance = new TLValuationClaimModelFactory(iSharedWorkfileService2, mandatoryFields3).createInstance(r11, this);
                        if (objCreateInstance != coroutine_suspended) {
                            ?? r52 = r11;
                            iTLValuationService4 = iTLValuationService3;
                            i = r52 == true ? 1 : 0;
                            tLValuationClaimModel = (TLValuationClaimModel) objCreateInstance;
                            TLValuationDetailModelFactory tLValuationDetailModelFactory3 = new TLValuationDetailModelFactory(iTLValuationService4, iTLValuationOfficeConfigService2, mandatoryFields3);
                            List<TotalLossIdResponse> totalLossIds3 = getValuationProfilesResponse2.getTotalLossIds();
                            SharedWorkfileModel sharedWorkfileModel3 = this.$workfileModel;
                            if (valuationResponse != null) {
                                vehicleValuationRequest2 = valuationResponse.getVehicleValuationRequest();
                            } else {
                                vehicleValuationRequest2 = null;
                            }
                            if (i != 0) {
                                z = true;
                            } else {
                                z = false;
                            }
                            value = tLValuationClaimModel.getInsuranceCompany().getValue();
                            if (value == null) {
                                insuranceContact = tLValuationClaimModel.getInsuranceContact();
                                if (insuranceContact != null) {
                                    value = insuranceContact.getInsuranceCompanyName();
                                } else {
                                    value = null;
                                }
                                if (value == null) {
                                    value = "Insurance Company";
                                }
                            }
                            this.L$0 = sharedAppViewModel2;
                            this.L$1 = iTLValuationService4;
                            this.L$2 = SpillingKt.nullOutSpilledVariable(iSharedWorkfileService2);
                            this.L$3 = iTLValuationOfficeConfigService2;
                            this.L$4 = SpillingKt.nullOutSpilledVariable(iWorkfileValidationService3);
                            this.L$5 = iTLValuationReportService2;
                            this.L$6 = SpillingKt.nullOutSpilledVariable(mandatoryFields3);
                            this.L$7 = SpillingKt.nullOutSpilledVariable(getValuationProfilesResponse2);
                            this.L$8 = valuationResponse;
                            this.L$9 = tLValuationClaimModel;
                            this.I$0 = i;
                            this.label = 5;
                            objCreateInstance2 = tLValuationDetailModelFactory3.createInstance(totalLossIds3, sharedWorkfileModel3, vehicleValuationRequest2, z, value, this);
                            if (objCreateInstance2 != coroutine_suspended) {
                                ITLValuationReportService iTLValuationReportService10 = iTLValuationReportService2;
                                getValuationProfilesResponse3 = getValuationProfilesResponse2;
                                tLValuationClaimModel2 = tLValuationClaimModel;
                                iTLValuationService5 = iTLValuationService4;
                                iTLValuationOfficeConfigService3 = iTLValuationOfficeConfigService2;
                                iTLValuationReportService3 = iTLValuationReportService10;
                                sharedAppViewModel3 = sharedAppViewModel2;
                                iSharedWorkfileService3 = iSharedWorkfileService2;
                                iWorkfileValidationService4 = iWorkfileValidationService3;
                                mandatoryFields4 = mandatoryFields3;
                                valuationResponse2 = valuationResponse;
                                tLValuationDetailModel = (TLValuationDetailModel) objCreateInstance2;
                                if (valuationResponse2 != null) {
                                    vehicleValuationRequest3 = valuationResponse2.getVehicleValuationRequest();
                                } else {
                                    vehicleValuationRequest3 = null;
                                }
                                if (valuationResponse2 == null) {
                                    valuationResponse3 = valuationResponse2;
                                    tLValuationRequestStatus = TLValuationRequestStatus.NotSubmitted;
                                } else {
                                    valuationResponse3 = valuationResponse2;
                                    tLValuationRequestStatus = TLValuationRequestStatus.NotSubmitted;
                                }
                                listEmptyList = CollectionsKt.emptyList();
                                tLValuationRequestStatus2 = tLValuationRequestStatus;
                                if (vehicleValuationRequest3 != null) {
                                    getValuationProfilesResponse5 = getValuationProfilesResponse3;
                                    this.L$0 = sharedAppViewModel3;
                                    this.L$1 = iTLValuationService5;
                                    mandatoryFields6 = mandatoryFields4;
                                    this.L$2 = SpillingKt.nullOutSpilledVariable(iSharedWorkfileService3);
                                    this.L$3 = iTLValuationOfficeConfigService3;
                                    this.L$4 = SpillingKt.nullOutSpilledVariable(iWorkfileValidationService4);
                                    this.L$5 = iTLValuationReportService3;
                                    this.L$6 = SpillingKt.nullOutSpilledVariable(mandatoryFields6);
                                    this.L$7 = SpillingKt.nullOutSpilledVariable(getValuationProfilesResponse5);
                                    this.L$8 = SpillingKt.nullOutSpilledVariable(valuationResponse3);
                                    this.L$9 = tLValuationClaimModel2;
                                    this.L$10 = tLValuationDetailModel;
                                    this.L$11 = SpillingKt.nullOutSpilledVariable(vehicleValuationRequest3);
                                    this.L$12 = SpillingKt.nullOutSpilledVariable(tLValuationRequestStatus2);
                                    this.L$13 = SpillingKt.nullOutSpilledVariable(listEmptyList);
                                    this.I$0 = i;
                                    this.label = 6;
                                    objUpdateStatusIfValued = ValuationRequestStatusUpdater.INSTANCE.updateStatusIfValued(iTLValuationService5, vehicleValuationRequest3, this);
                                    if (objUpdateStatusIfValued != coroutine_suspended) {
                                        valuationResponse4 = valuationResponse3;
                                        getValuationProfilesResponse6 = getValuationProfilesResponse5;
                                        mandatoryFields7 = mandatoryFields6;
                                        updateStatusIfValuedResult = (UpdateStatusIfValuedResult) objUpdateStatusIfValued;
                                        TLValuationRequestStatus valuationRequestStatus4 = updateStatusIfValuedResult.getValuationRequestStatus();
                                        updatedVehicleValuationRequest = updateStatusIfValuedResult.getUpdatedVehicleValuationRequest();
                                        int i11 = i;
                                        List<ValuationOutputReport> reports4 = updateStatusIfValuedResult.getReports();
                                        TLValuationDetailModel tLValuationDetailModel8 = tLValuationDetailModel;
                                        arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(reports4, 10));
                                        it = reports4.iterator();
                                        while (it.hasNext()) {
                                            it2 = it;
                                            valuationReportTypeFromType = ValuationReportType.INSTANCE.fromType(((ValuationOutputReport) it.next()).getReportType());
                                            if (valuationReportTypeFromType != null) {
                                                throw new CCCException("ReportType is null for valuation request", null, 2, null);
                                            }
                                            vrNumber = updateStatusIfValuedResult.getVrNumber();
                                            if (vrNumber == null) {
                                                vrNumber = "";
                                            }
                                            arrayList.add(new PDFModel(iTLValuationReportService3.generateReportCacheKey(vrNumber, valuationReportTypeFromType), valuationReportTypeFromType.getDisplayName(), valuationReportTypeFromType.getDisplayName() + ".pdf", (PDFDocumentModel) null, 8, (DefaultConstructorMarker) null));
                                            it = it2;
                                        }
                                        getValuationProfilesResponse4 = getValuationProfilesResponse6;
                                        tLValuationRequestStatus3 = valuationRequestStatus4;
                                        listEmptyList = arrayList;
                                        tLValuationClaimModel3 = tLValuationClaimModel2;
                                        tLValuationDetailModel2 = tLValuationDetailModel8;
                                        i2 = i11 == true ? 1 : 0;
                                        sharedAppViewModel4 = sharedAppViewModel3;
                                        mandatoryFields5 = mandatoryFields7;
                                    }
                                } else {
                                    getValuationProfilesResponse4 = getValuationProfilesResponse3;
                                    valuationResponse4 = valuationResponse3;
                                    tLValuationClaimModel3 = tLValuationClaimModel2;
                                    tLValuationDetailModel2 = tLValuationDetailModel;
                                    tLValuationRequestStatus3 = tLValuationRequestStatus2;
                                    updatedVehicleValuationRequest = vehicleValuationRequest3;
                                    i2 = i;
                                    mandatoryFields5 = mandatoryFields4;
                                    sharedAppViewModel4 = sharedAppViewModel3;
                                }
                                iTLValuationReportService4 = iTLValuationReportService3;
                                workfileId = this.$workfileModel.getWorkfileId();
                                sharedAppViewModel5 = sharedAppViewModel4;
                                String displayName4 = this.$workfileModel.getPrimaryContact().getDisplayName(sharedAppViewModel5.getIsTech());
                                String firstName4 = this.$workfileModel.getPrimaryContact().getFirstName();
                                String lastName4 = this.$workfileModel.getPrimaryContact().getLastName();
                                vehicle = this.$workfileModel.getVehicle();
                                if (vehicle != null) {
                                    vehicleDescription = vehicle.getVehicleDescription();
                                } else {
                                    vehicleDescription = null;
                                }
                                vehicle2 = this.$workfileModel.getVehicle();
                                if (vehicle2 != null) {
                                    vin = vehicle2.getVin();
                                } else {
                                    vin = null;
                                }
                                tLValuationVehicleOwnerModel = new TLValuationVehicleOwnerModel(displayName4, firstName4, lastName4, this.$workfileModel.getPrimaryPhotoGuid(), vehicleDescription, vin);
                                if (updatedVehicleValuationRequest != null) {
                                    str = "-";
                                } else {
                                    str = "-";
                                }
                                iWorkfileValidationService5 = iWorkfileValidationService4;
                                if (tLValuationRequestStatus3 == TLValuationRequestStatus.NotSubmitted) {
                                    i3 = 1;
                                } else {
                                    i3 = 0;
                                }
                                if (updatedVehicleValuationRequest != null) {
                                    iSharedWorkfileService4 = iSharedWorkfileService3;
                                    vehicleValuedDate2 = updatedVehicleValuationRequest.getVehicleValuedDate();
                                    obj2 = coroutine_suspended;
                                    i4 = i3;
                                    str2 = "-";
                                    localDateTime = null;
                                    if (vehicleValuedDate2 != null) {
                                        break;
                                    }
                                    if (updatedVehicleValuationRequest != null) {
                                        vehicleValuedDate = updatedVehicleValuationRequest.getVehicleValuedDate();
                                    } else {
                                        vehicleValuedDate = localDateTime;
                                    }
                                    TLValuationConditionCategoryModelFactory tLValuationConditionCategoryModelFactory7 = new TLValuationConditionCategoryModelFactory(iTLValuationService5, iTLValuationOfficeConfigService3, this.$workfileModel);
                                    selectedItem = tLValuationDetailModel2.getValuationUserId().getSelectedItem();
                                    if (selectedItem != null) {
                                        value2 = selectedItem.getValue();
                                    } else {
                                        value2 = null;
                                    }
                                    String value9 = tLValuationDetailModel2.getZipWhereGaraged().getValue();
                                    if (i2 != 0) {
                                        z2 = true;
                                    } else {
                                        z2 = false;
                                    }
                                    this.L$0 = SpillingKt.nullOutSpilledVariable(sharedAppViewModel5);
                                    this.L$1 = iTLValuationService5;
                                    this.L$2 = SpillingKt.nullOutSpilledVariable(iSharedWorkfileService4);
                                    this.L$3 = SpillingKt.nullOutSpilledVariable(iTLValuationOfficeConfigService3);
                                    this.L$4 = SpillingKt.nullOutSpilledVariable(iWorkfileValidationService5);
                                    this.L$5 = SpillingKt.nullOutSpilledVariable(iTLValuationReportService4);
                                    this.L$6 = SpillingKt.nullOutSpilledVariable(mandatoryFields5);
                                    this.L$7 = SpillingKt.nullOutSpilledVariable(getValuationProfilesResponse4);
                                    this.L$8 = SpillingKt.nullOutSpilledVariable(valuationResponse4);
                                    this.L$9 = tLValuationClaimModel3;
                                    this.L$10 = tLValuationDetailModel2;
                                    this.L$11 = SpillingKt.nullOutSpilledVariable(updatedVehicleValuationRequest);
                                    this.L$12 = SpillingKt.nullOutSpilledVariable(tLValuationRequestStatus3);
                                    this.L$13 = SpillingKt.nullOutSpilledVariable(listEmptyList);
                                    this.L$14 = listEmptyList;
                                    this.L$15 = tLValuationVehicleOwnerModel;
                                    this.L$16 = str;
                                    this.L$17 = tLValuationRequestStatus3;
                                    this.L$18 = standardDateString$default;
                                    this.L$19 = vehicleValuedDate;
                                    this.I$0 = i2;
                                    this.J$0 = workfileId;
                                    i5 = i4;
                                    this.I$1 = i5;
                                    localDateTime2 = vehicleValuedDate;
                                    this.label = 7;
                                    objCreateInstance3 = tLValuationConditionCategoryModelFactory7.createInstance(value2, value9, false, z2, this);
                                    obj3 = obj2;
                                    if (objCreateInstance3 == obj3) {
                                        return obj3;
                                    }
                                    ITLValuationService iTLValuationService111 = iTLValuationService5;
                                    tLValuationVehicleOwnerModel2 = tLValuationVehicleOwnerModel;
                                    iTLValuationService6 = iTLValuationService111;
                                    iTLValuationReportService5 = iTLValuationReportService4;
                                    obj = objCreateInstance3;
                                    tLValuationRequestStatus4 = tLValuationRequestStatus3;
                                    tLValuationDetailModel3 = tLValuationDetailModel2;
                                    iTLValuationOfficeConfigService4 = iTLValuationOfficeConfigService3;
                                    i6 = i2;
                                    tLValuationRequestStatus5 = tLValuationRequestStatus4;
                                    tLValuationClaimModel4 = tLValuationClaimModel3;
                                    j = workfileId;
                                    localDateTime3 = localDateTime2;
                                    list = listEmptyList;
                                    tLValuationConditionCategoryModel = (TLValuationConditionCategoryModel) obj;
                                    obj4 = obj3;
                                    TLValuationRefurbishmentsModelFactory tLValuationRefurbishmentsModelFactory7 = new TLValuationRefurbishmentsModelFactory(iTLValuationService6);
                                    if (i6 != 0) {
                                        z3 = true;
                                    } else {
                                        z3 = false;
                                    }
                                    ITLValuationService iTLValuationService112 = iTLValuationService6;
                                    vehicle3 = this.$workfileModel.getVehicle();
                                    if (vehicle3 != null) {
                                        typeCode = vehicle3.getTypeCode();
                                    } else {
                                        typeCode = null;
                                    }
                                    this.L$0 = SpillingKt.nullOutSpilledVariable(sharedAppViewModel5);
                                    this.L$1 = SpillingKt.nullOutSpilledVariable(iTLValuationService112);
                                    this.L$2 = SpillingKt.nullOutSpilledVariable(iSharedWorkfileService4);
                                    this.L$3 = SpillingKt.nullOutSpilledVariable(iTLValuationOfficeConfigService4);
                                    this.L$4 = SpillingKt.nullOutSpilledVariable(iWorkfileValidationService5);
                                    this.L$5 = SpillingKt.nullOutSpilledVariable(iTLValuationReportService5);
                                    this.L$6 = SpillingKt.nullOutSpilledVariable(mandatoryFields5);
                                    this.L$7 = SpillingKt.nullOutSpilledVariable(getValuationProfilesResponse4);
                                    this.L$8 = SpillingKt.nullOutSpilledVariable(valuationResponse4);
                                    this.L$9 = tLValuationClaimModel4;
                                    this.L$10 = tLValuationDetailModel3;
                                    this.L$11 = SpillingKt.nullOutSpilledVariable(updatedVehicleValuationRequest);
                                    this.L$12 = SpillingKt.nullOutSpilledVariable(tLValuationRequestStatus4);
                                    this.L$13 = SpillingKt.nullOutSpilledVariable(list);
                                    this.L$14 = listEmptyList;
                                    this.L$15 = tLValuationVehicleOwnerModel2;
                                    this.L$16 = str;
                                    this.L$17 = tLValuationRequestStatus5;
                                    this.L$18 = standardDateString$default;
                                    this.L$19 = localDateTime3;
                                    this.L$20 = tLValuationConditionCategoryModel;
                                    this.I$0 = i6;
                                    this.J$0 = j;
                                    this.I$1 = i5;
                                    this.label = 8;
                                    objCreateInstance4 = tLValuationRefurbishmentsModelFactory7.createInstance(z3, typeCode, this);
                                    if (objCreateInstance4 == obj4) {
                                        return obj4;
                                    }
                                    tLValuationDetailModel4 = tLValuationDetailModel3;
                                    tLValuationClaimModel5 = tLValuationClaimModel4;
                                    tLValuationConditionCategoryModel2 = tLValuationConditionCategoryModel;
                                    str3 = str;
                                    j2 = j;
                                    localDateTime4 = localDateTime3;
                                    tLValuationRequestStatus6 = tLValuationRequestStatus5;
                                    str4 = standardDateString$default;
                                    tLValuationVehicleOwnerModel3 = tLValuationVehicleOwnerModel2;
                                    i7 = i5;
                                    list2 = listEmptyList;
                                    TLValuationRefurbishmentsModel tLValuationRefurbishmentsModel7 = (TLValuationRefurbishmentsModel) objCreateInstance4;
                                    if (i7 != 0) {
                                        z4 = true;
                                    } else {
                                        z4 = false;
                                    }
                                    return new TLValuationRequestModel(j2, list2, tLValuationVehicleOwnerModel3, str3, tLValuationRequestStatus6, localDateTime4, str4, z4, false, tLValuationClaimModel5, tLValuationDetailModel4, tLValuationConditionCategoryModel2, tLValuationRefurbishmentsModel7, 256, (DefaultConstructorMarker) null);
                                }
                                obj2 = coroutine_suspended;
                                i4 = i3;
                                iSharedWorkfileService4 = iSharedWorkfileService3;
                                str2 = "-";
                                localDateTime = null;
                                standardDateString$default = str2;
                                if (updatedVehicleValuationRequest != null) {
                                    vehicleValuedDate = updatedVehicleValuationRequest.getVehicleValuedDate();
                                } else {
                                    vehicleValuedDate = localDateTime;
                                }
                                TLValuationConditionCategoryModelFactory tLValuationConditionCategoryModelFactory8 = new TLValuationConditionCategoryModelFactory(iTLValuationService5, iTLValuationOfficeConfigService3, this.$workfileModel);
                                selectedItem = tLValuationDetailModel2.getValuationUserId().getSelectedItem();
                                if (selectedItem != null) {
                                    value2 = selectedItem.getValue();
                                } else {
                                    value2 = null;
                                }
                                String value10 = tLValuationDetailModel2.getZipWhereGaraged().getValue();
                                if (i2 != 0) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                this.L$0 = SpillingKt.nullOutSpilledVariable(sharedAppViewModel5);
                                this.L$1 = iTLValuationService5;
                                this.L$2 = SpillingKt.nullOutSpilledVariable(iSharedWorkfileService4);
                                this.L$3 = SpillingKt.nullOutSpilledVariable(iTLValuationOfficeConfigService3);
                                this.L$4 = SpillingKt.nullOutSpilledVariable(iWorkfileValidationService5);
                                this.L$5 = SpillingKt.nullOutSpilledVariable(iTLValuationReportService4);
                                this.L$6 = SpillingKt.nullOutSpilledVariable(mandatoryFields5);
                                this.L$7 = SpillingKt.nullOutSpilledVariable(getValuationProfilesResponse4);
                                this.L$8 = SpillingKt.nullOutSpilledVariable(valuationResponse4);
                                this.L$9 = tLValuationClaimModel3;
                                this.L$10 = tLValuationDetailModel2;
                                this.L$11 = SpillingKt.nullOutSpilledVariable(updatedVehicleValuationRequest);
                                this.L$12 = SpillingKt.nullOutSpilledVariable(tLValuationRequestStatus3);
                                this.L$13 = SpillingKt.nullOutSpilledVariable(listEmptyList);
                                this.L$14 = listEmptyList;
                                this.L$15 = tLValuationVehicleOwnerModel;
                                this.L$16 = str;
                                this.L$17 = tLValuationRequestStatus3;
                                this.L$18 = standardDateString$default;
                                this.L$19 = vehicleValuedDate;
                                this.I$0 = i2;
                                this.J$0 = workfileId;
                                i5 = i4;
                                this.I$1 = i5;
                                localDateTime2 = vehicleValuedDate;
                                this.label = 7;
                                objCreateInstance3 = tLValuationConditionCategoryModelFactory8.createInstance(value2, value10, false, z2, this);
                                obj3 = obj2;
                                if (objCreateInstance3 == obj3) {
                                    return obj3;
                                }
                                ITLValuationService iTLValuationService113 = iTLValuationService5;
                                tLValuationVehicleOwnerModel2 = tLValuationVehicleOwnerModel;
                                iTLValuationService6 = iTLValuationService113;
                                iTLValuationReportService5 = iTLValuationReportService4;
                                obj = objCreateInstance3;
                                tLValuationRequestStatus4 = tLValuationRequestStatus3;
                                tLValuationDetailModel3 = tLValuationDetailModel2;
                                iTLValuationOfficeConfigService4 = iTLValuationOfficeConfigService3;
                                i6 = i2;
                                tLValuationRequestStatus5 = tLValuationRequestStatus4;
                                tLValuationClaimModel4 = tLValuationClaimModel3;
                                j = workfileId;
                                localDateTime3 = localDateTime2;
                                list = listEmptyList;
                                tLValuationConditionCategoryModel = (TLValuationConditionCategoryModel) obj;
                                obj4 = obj3;
                                TLValuationRefurbishmentsModelFactory tLValuationRefurbishmentsModelFactory8 = new TLValuationRefurbishmentsModelFactory(iTLValuationService6);
                                if (i6 != 0) {
                                    z3 = true;
                                } else {
                                    z3 = false;
                                }
                                ITLValuationService iTLValuationService114 = iTLValuationService6;
                                vehicle3 = this.$workfileModel.getVehicle();
                                if (vehicle3 != null) {
                                    typeCode = vehicle3.getTypeCode();
                                } else {
                                    typeCode = null;
                                }
                                this.L$0 = SpillingKt.nullOutSpilledVariable(sharedAppViewModel5);
                                this.L$1 = SpillingKt.nullOutSpilledVariable(iTLValuationService114);
                                this.L$2 = SpillingKt.nullOutSpilledVariable(iSharedWorkfileService4);
                                this.L$3 = SpillingKt.nullOutSpilledVariable(iTLValuationOfficeConfigService4);
                                this.L$4 = SpillingKt.nullOutSpilledVariable(iWorkfileValidationService5);
                                this.L$5 = SpillingKt.nullOutSpilledVariable(iTLValuationReportService5);
                                this.L$6 = SpillingKt.nullOutSpilledVariable(mandatoryFields5);
                                this.L$7 = SpillingKt.nullOutSpilledVariable(getValuationProfilesResponse4);
                                this.L$8 = SpillingKt.nullOutSpilledVariable(valuationResponse4);
                                this.L$9 = tLValuationClaimModel4;
                                this.L$10 = tLValuationDetailModel3;
                                this.L$11 = SpillingKt.nullOutSpilledVariable(updatedVehicleValuationRequest);
                                this.L$12 = SpillingKt.nullOutSpilledVariable(tLValuationRequestStatus4);
                                this.L$13 = SpillingKt.nullOutSpilledVariable(list);
                                this.L$14 = listEmptyList;
                                this.L$15 = tLValuationVehicleOwnerModel2;
                                this.L$16 = str;
                                this.L$17 = tLValuationRequestStatus5;
                                this.L$18 = standardDateString$default;
                                this.L$19 = localDateTime3;
                                this.L$20 = tLValuationConditionCategoryModel;
                                this.I$0 = i6;
                                this.J$0 = j;
                                this.I$1 = i5;
                                this.label = 8;
                                objCreateInstance4 = tLValuationRefurbishmentsModelFactory8.createInstance(z3, typeCode, this);
                                if (objCreateInstance4 == obj4) {
                                    return obj4;
                                }
                                tLValuationDetailModel4 = tLValuationDetailModel3;
                                tLValuationClaimModel5 = tLValuationClaimModel4;
                                tLValuationConditionCategoryModel2 = tLValuationConditionCategoryModel;
                                str3 = str;
                                j2 = j;
                                localDateTime4 = localDateTime3;
                                tLValuationRequestStatus6 = tLValuationRequestStatus5;
                                str4 = standardDateString$default;
                                tLValuationVehicleOwnerModel3 = tLValuationVehicleOwnerModel2;
                                i7 = i5;
                                list2 = listEmptyList;
                                TLValuationRefurbishmentsModel tLValuationRefurbishmentsModel8 = (TLValuationRefurbishmentsModel) objCreateInstance4;
                                if (i7 != 0) {
                                    z4 = true;
                                } else {
                                    z4 = false;
                                }
                                return new TLValuationRequestModel(j2, list2, tLValuationVehicleOwnerModel3, str3, tLValuationRequestStatus6, localDateTime4, str4, z4, false, tLValuationClaimModel5, tLValuationDetailModel4, tLValuationConditionCategoryModel2, tLValuationRefurbishmentsModel8, 256, (DefaultConstructorMarker) null);
                            }
                        }
                    }
                    return coroutine_suspended;
                case 3:
                    GetValuationProfilesResponse getValuationProfilesResponse7 = (GetValuationProfilesResponse) this.L$7;
                    MandatoryFields mandatoryFields8 = (MandatoryFields) this.L$6;
                    ITLValuationReportService iTLValuationReportService11 = (ITLValuationReportService) this.L$5;
                    IWorkfileValidationService iWorkfileValidationService9 = (IWorkfileValidationService) this.L$4;
                    ITLValuationOfficeConfigService iTLValuationOfficeConfigService7 = (ITLValuationOfficeConfigService) this.L$3;
                    ISharedWorkfileService iSharedWorkfileService7 = (ISharedWorkfileService) this.L$2;
                    ITLValuationService iTLValuationService20 = (ITLValuationService) this.L$1;
                    SharedAppViewModel sharedAppViewModel8 = (SharedAppViewModel) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    getValuationProfilesResponse2 = getValuationProfilesResponse7;
                    iTLValuationService3 = iTLValuationService20;
                    iTLValuationOfficeConfigService2 = iTLValuationOfficeConfigService7;
                    iTLValuationReportService2 = iTLValuationReportService11;
                    valuationData = obj;
                    sharedAppViewModel2 = sharedAppViewModel8;
                    iSharedWorkfileService2 = iSharedWorkfileService7;
                    iWorkfileValidationService3 = iWorkfileValidationService9;
                    mandatoryFields3 = mandatoryFields8;
                    valuationResponse = (ValuationResponse) valuationData;
                    if (valuationResponse == null) {
                        r11 = 0;
                    } else {
                        r11 = 0;
                    }
                    this.L$0 = sharedAppViewModel2;
                    this.L$1 = iTLValuationService3;
                    this.L$2 = SpillingKt.nullOutSpilledVariable(iSharedWorkfileService2);
                    this.L$3 = iTLValuationOfficeConfigService2;
                    this.L$4 = SpillingKt.nullOutSpilledVariable(iWorkfileValidationService3);
                    this.L$5 = iTLValuationReportService2;
                    this.L$6 = mandatoryFields3;
                    this.L$7 = getValuationProfilesResponse2;
                    this.L$8 = valuationResponse;
                    this.I$0 = r11;
                    this.label = 4;
                    objCreateInstance = new TLValuationClaimModelFactory(iSharedWorkfileService2, mandatoryFields3).createInstance(r11, this);
                    if (objCreateInstance != coroutine_suspended) {
                        ?? r53 = r11;
                        iTLValuationService4 = iTLValuationService3;
                        i = r53 == true ? 1 : 0;
                        tLValuationClaimModel = (TLValuationClaimModel) objCreateInstance;
                        TLValuationDetailModelFactory tLValuationDetailModelFactory4 = new TLValuationDetailModelFactory(iTLValuationService4, iTLValuationOfficeConfigService2, mandatoryFields3);
                        List<TotalLossIdResponse> totalLossIds4 = getValuationProfilesResponse2.getTotalLossIds();
                        SharedWorkfileModel sharedWorkfileModel4 = this.$workfileModel;
                        if (valuationResponse != null) {
                            vehicleValuationRequest2 = valuationResponse.getVehicleValuationRequest();
                        } else {
                            vehicleValuationRequest2 = null;
                        }
                        if (i != 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        value = tLValuationClaimModel.getInsuranceCompany().getValue();
                        if (value == null) {
                            insuranceContact = tLValuationClaimModel.getInsuranceContact();
                            if (insuranceContact != null) {
                                value = insuranceContact.getInsuranceCompanyName();
                            } else {
                                value = null;
                            }
                            if (value == null) {
                                value = "Insurance Company";
                            }
                        }
                        this.L$0 = sharedAppViewModel2;
                        this.L$1 = iTLValuationService4;
                        this.L$2 = SpillingKt.nullOutSpilledVariable(iSharedWorkfileService2);
                        this.L$3 = iTLValuationOfficeConfigService2;
                        this.L$4 = SpillingKt.nullOutSpilledVariable(iWorkfileValidationService3);
                        this.L$5 = iTLValuationReportService2;
                        this.L$6 = SpillingKt.nullOutSpilledVariable(mandatoryFields3);
                        this.L$7 = SpillingKt.nullOutSpilledVariable(getValuationProfilesResponse2);
                        this.L$8 = valuationResponse;
                        this.L$9 = tLValuationClaimModel;
                        this.I$0 = i;
                        this.label = 5;
                        objCreateInstance2 = tLValuationDetailModelFactory4.createInstance(totalLossIds4, sharedWorkfileModel4, vehicleValuationRequest2, z, value, this);
                        if (objCreateInstance2 != coroutine_suspended) {
                            ITLValuationReportService iTLValuationReportService12 = iTLValuationReportService2;
                            getValuationProfilesResponse3 = getValuationProfilesResponse2;
                            tLValuationClaimModel2 = tLValuationClaimModel;
                            iTLValuationService5 = iTLValuationService4;
                            iTLValuationOfficeConfigService3 = iTLValuationOfficeConfigService2;
                            iTLValuationReportService3 = iTLValuationReportService12;
                            sharedAppViewModel3 = sharedAppViewModel2;
                            iSharedWorkfileService3 = iSharedWorkfileService2;
                            iWorkfileValidationService4 = iWorkfileValidationService3;
                            mandatoryFields4 = mandatoryFields3;
                            valuationResponse2 = valuationResponse;
                            tLValuationDetailModel = (TLValuationDetailModel) objCreateInstance2;
                            if (valuationResponse2 != null) {
                                vehicleValuationRequest3 = valuationResponse2.getVehicleValuationRequest();
                            } else {
                                vehicleValuationRequest3 = null;
                            }
                            if (valuationResponse2 == null) {
                                valuationResponse3 = valuationResponse2;
                                tLValuationRequestStatus = TLValuationRequestStatus.NotSubmitted;
                            } else {
                                valuationResponse3 = valuationResponse2;
                                tLValuationRequestStatus = TLValuationRequestStatus.NotSubmitted;
                            }
                            listEmptyList = CollectionsKt.emptyList();
                            tLValuationRequestStatus2 = tLValuationRequestStatus;
                            if (vehicleValuationRequest3 != null) {
                                getValuationProfilesResponse5 = getValuationProfilesResponse3;
                                this.L$0 = sharedAppViewModel3;
                                this.L$1 = iTLValuationService5;
                                mandatoryFields6 = mandatoryFields4;
                                this.L$2 = SpillingKt.nullOutSpilledVariable(iSharedWorkfileService3);
                                this.L$3 = iTLValuationOfficeConfigService3;
                                this.L$4 = SpillingKt.nullOutSpilledVariable(iWorkfileValidationService4);
                                this.L$5 = iTLValuationReportService3;
                                this.L$6 = SpillingKt.nullOutSpilledVariable(mandatoryFields6);
                                this.L$7 = SpillingKt.nullOutSpilledVariable(getValuationProfilesResponse5);
                                this.L$8 = SpillingKt.nullOutSpilledVariable(valuationResponse3);
                                this.L$9 = tLValuationClaimModel2;
                                this.L$10 = tLValuationDetailModel;
                                this.L$11 = SpillingKt.nullOutSpilledVariable(vehicleValuationRequest3);
                                this.L$12 = SpillingKt.nullOutSpilledVariable(tLValuationRequestStatus2);
                                this.L$13 = SpillingKt.nullOutSpilledVariable(listEmptyList);
                                this.I$0 = i;
                                this.label = 6;
                                objUpdateStatusIfValued = ValuationRequestStatusUpdater.INSTANCE.updateStatusIfValued(iTLValuationService5, vehicleValuationRequest3, this);
                                if (objUpdateStatusIfValued != coroutine_suspended) {
                                    valuationResponse4 = valuationResponse3;
                                    getValuationProfilesResponse6 = getValuationProfilesResponse5;
                                    mandatoryFields7 = mandatoryFields6;
                                    updateStatusIfValuedResult = (UpdateStatusIfValuedResult) objUpdateStatusIfValued;
                                    TLValuationRequestStatus valuationRequestStatus5 = updateStatusIfValuedResult.getValuationRequestStatus();
                                    updatedVehicleValuationRequest = updateStatusIfValuedResult.getUpdatedVehicleValuationRequest();
                                    int i12 = i;
                                    List<ValuationOutputReport> reports5 = updateStatusIfValuedResult.getReports();
                                    TLValuationDetailModel tLValuationDetailModel9 = tLValuationDetailModel;
                                    arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(reports5, 10));
                                    it = reports5.iterator();
                                    while (it.hasNext()) {
                                        it2 = it;
                                        valuationReportTypeFromType = ValuationReportType.INSTANCE.fromType(((ValuationOutputReport) it.next()).getReportType());
                                        if (valuationReportTypeFromType != null) {
                                            throw new CCCException("ReportType is null for valuation request", null, 2, null);
                                        }
                                        vrNumber = updateStatusIfValuedResult.getVrNumber();
                                        if (vrNumber == null) {
                                            vrNumber = "";
                                        }
                                        arrayList.add(new PDFModel(iTLValuationReportService3.generateReportCacheKey(vrNumber, valuationReportTypeFromType), valuationReportTypeFromType.getDisplayName(), valuationReportTypeFromType.getDisplayName() + ".pdf", (PDFDocumentModel) null, 8, (DefaultConstructorMarker) null));
                                        it = it2;
                                    }
                                    getValuationProfilesResponse4 = getValuationProfilesResponse6;
                                    tLValuationRequestStatus3 = valuationRequestStatus5;
                                    listEmptyList = arrayList;
                                    tLValuationClaimModel3 = tLValuationClaimModel2;
                                    tLValuationDetailModel2 = tLValuationDetailModel9;
                                    i2 = i12 == true ? 1 : 0;
                                    sharedAppViewModel4 = sharedAppViewModel3;
                                    mandatoryFields5 = mandatoryFields7;
                                }
                            } else {
                                getValuationProfilesResponse4 = getValuationProfilesResponse3;
                                valuationResponse4 = valuationResponse3;
                                tLValuationClaimModel3 = tLValuationClaimModel2;
                                tLValuationDetailModel2 = tLValuationDetailModel;
                                tLValuationRequestStatus3 = tLValuationRequestStatus2;
                                updatedVehicleValuationRequest = vehicleValuationRequest3;
                                i2 = i;
                                mandatoryFields5 = mandatoryFields4;
                                sharedAppViewModel4 = sharedAppViewModel3;
                            }
                            iTLValuationReportService4 = iTLValuationReportService3;
                            workfileId = this.$workfileModel.getWorkfileId();
                            sharedAppViewModel5 = sharedAppViewModel4;
                            String displayName5 = this.$workfileModel.getPrimaryContact().getDisplayName(sharedAppViewModel5.getIsTech());
                            String firstName5 = this.$workfileModel.getPrimaryContact().getFirstName();
                            String lastName5 = this.$workfileModel.getPrimaryContact().getLastName();
                            vehicle = this.$workfileModel.getVehicle();
                            if (vehicle != null) {
                                vehicleDescription = vehicle.getVehicleDescription();
                            } else {
                                vehicleDescription = null;
                            }
                            vehicle2 = this.$workfileModel.getVehicle();
                            if (vehicle2 != null) {
                                vin = vehicle2.getVin();
                            } else {
                                vin = null;
                            }
                            tLValuationVehicleOwnerModel = new TLValuationVehicleOwnerModel(displayName5, firstName5, lastName5, this.$workfileModel.getPrimaryPhotoGuid(), vehicleDescription, vin);
                            if (updatedVehicleValuationRequest != null) {
                                str = "-";
                            } else {
                                str = "-";
                            }
                            iWorkfileValidationService5 = iWorkfileValidationService4;
                            if (tLValuationRequestStatus3 == TLValuationRequestStatus.NotSubmitted) {
                                i3 = 1;
                            } else {
                                i3 = 0;
                            }
                            if (updatedVehicleValuationRequest != null) {
                                iSharedWorkfileService4 = iSharedWorkfileService3;
                                vehicleValuedDate2 = updatedVehicleValuationRequest.getVehicleValuedDate();
                                obj2 = coroutine_suspended;
                                i4 = i3;
                                str2 = "-";
                                localDateTime = null;
                                if (vehicleValuedDate2 != null) {
                                    break;
                                }
                                if (updatedVehicleValuationRequest != null) {
                                    vehicleValuedDate = updatedVehicleValuationRequest.getVehicleValuedDate();
                                } else {
                                    vehicleValuedDate = localDateTime;
                                }
                                TLValuationConditionCategoryModelFactory tLValuationConditionCategoryModelFactory9 = new TLValuationConditionCategoryModelFactory(iTLValuationService5, iTLValuationOfficeConfigService3, this.$workfileModel);
                                selectedItem = tLValuationDetailModel2.getValuationUserId().getSelectedItem();
                                if (selectedItem != null) {
                                    value2 = selectedItem.getValue();
                                } else {
                                    value2 = null;
                                }
                                String value11 = tLValuationDetailModel2.getZipWhereGaraged().getValue();
                                if (i2 != 0) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                this.L$0 = SpillingKt.nullOutSpilledVariable(sharedAppViewModel5);
                                this.L$1 = iTLValuationService5;
                                this.L$2 = SpillingKt.nullOutSpilledVariable(iSharedWorkfileService4);
                                this.L$3 = SpillingKt.nullOutSpilledVariable(iTLValuationOfficeConfigService3);
                                this.L$4 = SpillingKt.nullOutSpilledVariable(iWorkfileValidationService5);
                                this.L$5 = SpillingKt.nullOutSpilledVariable(iTLValuationReportService4);
                                this.L$6 = SpillingKt.nullOutSpilledVariable(mandatoryFields5);
                                this.L$7 = SpillingKt.nullOutSpilledVariable(getValuationProfilesResponse4);
                                this.L$8 = SpillingKt.nullOutSpilledVariable(valuationResponse4);
                                this.L$9 = tLValuationClaimModel3;
                                this.L$10 = tLValuationDetailModel2;
                                this.L$11 = SpillingKt.nullOutSpilledVariable(updatedVehicleValuationRequest);
                                this.L$12 = SpillingKt.nullOutSpilledVariable(tLValuationRequestStatus3);
                                this.L$13 = SpillingKt.nullOutSpilledVariable(listEmptyList);
                                this.L$14 = listEmptyList;
                                this.L$15 = tLValuationVehicleOwnerModel;
                                this.L$16 = str;
                                this.L$17 = tLValuationRequestStatus3;
                                this.L$18 = standardDateString$default;
                                this.L$19 = vehicleValuedDate;
                                this.I$0 = i2;
                                this.J$0 = workfileId;
                                i5 = i4;
                                this.I$1 = i5;
                                localDateTime2 = vehicleValuedDate;
                                this.label = 7;
                                objCreateInstance3 = tLValuationConditionCategoryModelFactory9.createInstance(value2, value11, false, z2, this);
                                obj3 = obj2;
                                if (objCreateInstance3 == obj3) {
                                    return obj3;
                                }
                                ITLValuationService iTLValuationService115 = iTLValuationService5;
                                tLValuationVehicleOwnerModel2 = tLValuationVehicleOwnerModel;
                                iTLValuationService6 = iTLValuationService115;
                                iTLValuationReportService5 = iTLValuationReportService4;
                                obj = objCreateInstance3;
                                tLValuationRequestStatus4 = tLValuationRequestStatus3;
                                tLValuationDetailModel3 = tLValuationDetailModel2;
                                iTLValuationOfficeConfigService4 = iTLValuationOfficeConfigService3;
                                i6 = i2;
                                tLValuationRequestStatus5 = tLValuationRequestStatus4;
                                tLValuationClaimModel4 = tLValuationClaimModel3;
                                j = workfileId;
                                localDateTime3 = localDateTime2;
                                list = listEmptyList;
                                tLValuationConditionCategoryModel = (TLValuationConditionCategoryModel) obj;
                                obj4 = obj3;
                                TLValuationRefurbishmentsModelFactory tLValuationRefurbishmentsModelFactory9 = new TLValuationRefurbishmentsModelFactory(iTLValuationService6);
                                if (i6 != 0) {
                                    z3 = true;
                                } else {
                                    z3 = false;
                                }
                                ITLValuationService iTLValuationService116 = iTLValuationService6;
                                vehicle3 = this.$workfileModel.getVehicle();
                                if (vehicle3 != null) {
                                    typeCode = vehicle3.getTypeCode();
                                } else {
                                    typeCode = null;
                                }
                                this.L$0 = SpillingKt.nullOutSpilledVariable(sharedAppViewModel5);
                                this.L$1 = SpillingKt.nullOutSpilledVariable(iTLValuationService116);
                                this.L$2 = SpillingKt.nullOutSpilledVariable(iSharedWorkfileService4);
                                this.L$3 = SpillingKt.nullOutSpilledVariable(iTLValuationOfficeConfigService4);
                                this.L$4 = SpillingKt.nullOutSpilledVariable(iWorkfileValidationService5);
                                this.L$5 = SpillingKt.nullOutSpilledVariable(iTLValuationReportService5);
                                this.L$6 = SpillingKt.nullOutSpilledVariable(mandatoryFields5);
                                this.L$7 = SpillingKt.nullOutSpilledVariable(getValuationProfilesResponse4);
                                this.L$8 = SpillingKt.nullOutSpilledVariable(valuationResponse4);
                                this.L$9 = tLValuationClaimModel4;
                                this.L$10 = tLValuationDetailModel3;
                                this.L$11 = SpillingKt.nullOutSpilledVariable(updatedVehicleValuationRequest);
                                this.L$12 = SpillingKt.nullOutSpilledVariable(tLValuationRequestStatus4);
                                this.L$13 = SpillingKt.nullOutSpilledVariable(list);
                                this.L$14 = listEmptyList;
                                this.L$15 = tLValuationVehicleOwnerModel2;
                                this.L$16 = str;
                                this.L$17 = tLValuationRequestStatus5;
                                this.L$18 = standardDateString$default;
                                this.L$19 = localDateTime3;
                                this.L$20 = tLValuationConditionCategoryModel;
                                this.I$0 = i6;
                                this.J$0 = j;
                                this.I$1 = i5;
                                this.label = 8;
                                objCreateInstance4 = tLValuationRefurbishmentsModelFactory9.createInstance(z3, typeCode, this);
                                if (objCreateInstance4 == obj4) {
                                    return obj4;
                                }
                                tLValuationDetailModel4 = tLValuationDetailModel3;
                                tLValuationClaimModel5 = tLValuationClaimModel4;
                                tLValuationConditionCategoryModel2 = tLValuationConditionCategoryModel;
                                str3 = str;
                                j2 = j;
                                localDateTime4 = localDateTime3;
                                tLValuationRequestStatus6 = tLValuationRequestStatus5;
                                str4 = standardDateString$default;
                                tLValuationVehicleOwnerModel3 = tLValuationVehicleOwnerModel2;
                                i7 = i5;
                                list2 = listEmptyList;
                                TLValuationRefurbishmentsModel tLValuationRefurbishmentsModel9 = (TLValuationRefurbishmentsModel) objCreateInstance4;
                                if (i7 != 0) {
                                    z4 = true;
                                } else {
                                    z4 = false;
                                }
                                return new TLValuationRequestModel(j2, list2, tLValuationVehicleOwnerModel3, str3, tLValuationRequestStatus6, localDateTime4, str4, z4, false, tLValuationClaimModel5, tLValuationDetailModel4, tLValuationConditionCategoryModel2, tLValuationRefurbishmentsModel9, 256, (DefaultConstructorMarker) null);
                            }
                            obj2 = coroutine_suspended;
                            i4 = i3;
                            iSharedWorkfileService4 = iSharedWorkfileService3;
                            str2 = "-";
                            localDateTime = null;
                            standardDateString$default = str2;
                            if (updatedVehicleValuationRequest != null) {
                                vehicleValuedDate = updatedVehicleValuationRequest.getVehicleValuedDate();
                            } else {
                                vehicleValuedDate = localDateTime;
                            }
                            TLValuationConditionCategoryModelFactory tLValuationConditionCategoryModelFactory10 = new TLValuationConditionCategoryModelFactory(iTLValuationService5, iTLValuationOfficeConfigService3, this.$workfileModel);
                            selectedItem = tLValuationDetailModel2.getValuationUserId().getSelectedItem();
                            if (selectedItem != null) {
                                value2 = selectedItem.getValue();
                            } else {
                                value2 = null;
                            }
                            String value12 = tLValuationDetailModel2.getZipWhereGaraged().getValue();
                            if (i2 != 0) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            this.L$0 = SpillingKt.nullOutSpilledVariable(sharedAppViewModel5);
                            this.L$1 = iTLValuationService5;
                            this.L$2 = SpillingKt.nullOutSpilledVariable(iSharedWorkfileService4);
                            this.L$3 = SpillingKt.nullOutSpilledVariable(iTLValuationOfficeConfigService3);
                            this.L$4 = SpillingKt.nullOutSpilledVariable(iWorkfileValidationService5);
                            this.L$5 = SpillingKt.nullOutSpilledVariable(iTLValuationReportService4);
                            this.L$6 = SpillingKt.nullOutSpilledVariable(mandatoryFields5);
                            this.L$7 = SpillingKt.nullOutSpilledVariable(getValuationProfilesResponse4);
                            this.L$8 = SpillingKt.nullOutSpilledVariable(valuationResponse4);
                            this.L$9 = tLValuationClaimModel3;
                            this.L$10 = tLValuationDetailModel2;
                            this.L$11 = SpillingKt.nullOutSpilledVariable(updatedVehicleValuationRequest);
                            this.L$12 = SpillingKt.nullOutSpilledVariable(tLValuationRequestStatus3);
                            this.L$13 = SpillingKt.nullOutSpilledVariable(listEmptyList);
                            this.L$14 = listEmptyList;
                            this.L$15 = tLValuationVehicleOwnerModel;
                            this.L$16 = str;
                            this.L$17 = tLValuationRequestStatus3;
                            this.L$18 = standardDateString$default;
                            this.L$19 = vehicleValuedDate;
                            this.I$0 = i2;
                            this.J$0 = workfileId;
                            i5 = i4;
                            this.I$1 = i5;
                            localDateTime2 = vehicleValuedDate;
                            this.label = 7;
                            objCreateInstance3 = tLValuationConditionCategoryModelFactory10.createInstance(value2, value12, false, z2, this);
                            obj3 = obj2;
                            if (objCreateInstance3 == obj3) {
                                return obj3;
                            }
                            ITLValuationService iTLValuationService117 = iTLValuationService5;
                            tLValuationVehicleOwnerModel2 = tLValuationVehicleOwnerModel;
                            iTLValuationService6 = iTLValuationService117;
                            iTLValuationReportService5 = iTLValuationReportService4;
                            obj = objCreateInstance3;
                            tLValuationRequestStatus4 = tLValuationRequestStatus3;
                            tLValuationDetailModel3 = tLValuationDetailModel2;
                            iTLValuationOfficeConfigService4 = iTLValuationOfficeConfigService3;
                            i6 = i2;
                            tLValuationRequestStatus5 = tLValuationRequestStatus4;
                            tLValuationClaimModel4 = tLValuationClaimModel3;
                            j = workfileId;
                            localDateTime3 = localDateTime2;
                            list = listEmptyList;
                            tLValuationConditionCategoryModel = (TLValuationConditionCategoryModel) obj;
                            obj4 = obj3;
                            TLValuationRefurbishmentsModelFactory tLValuationRefurbishmentsModelFactory10 = new TLValuationRefurbishmentsModelFactory(iTLValuationService6);
                            if (i6 != 0) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            ITLValuationService iTLValuationService118 = iTLValuationService6;
                            vehicle3 = this.$workfileModel.getVehicle();
                            if (vehicle3 != null) {
                                typeCode = vehicle3.getTypeCode();
                            } else {
                                typeCode = null;
                            }
                            this.L$0 = SpillingKt.nullOutSpilledVariable(sharedAppViewModel5);
                            this.L$1 = SpillingKt.nullOutSpilledVariable(iTLValuationService118);
                            this.L$2 = SpillingKt.nullOutSpilledVariable(iSharedWorkfileService4);
                            this.L$3 = SpillingKt.nullOutSpilledVariable(iTLValuationOfficeConfigService4);
                            this.L$4 = SpillingKt.nullOutSpilledVariable(iWorkfileValidationService5);
                            this.L$5 = SpillingKt.nullOutSpilledVariable(iTLValuationReportService5);
                            this.L$6 = SpillingKt.nullOutSpilledVariable(mandatoryFields5);
                            this.L$7 = SpillingKt.nullOutSpilledVariable(getValuationProfilesResponse4);
                            this.L$8 = SpillingKt.nullOutSpilledVariable(valuationResponse4);
                            this.L$9 = tLValuationClaimModel4;
                            this.L$10 = tLValuationDetailModel3;
                            this.L$11 = SpillingKt.nullOutSpilledVariable(updatedVehicleValuationRequest);
                            this.L$12 = SpillingKt.nullOutSpilledVariable(tLValuationRequestStatus4);
                            this.L$13 = SpillingKt.nullOutSpilledVariable(list);
                            this.L$14 = listEmptyList;
                            this.L$15 = tLValuationVehicleOwnerModel2;
                            this.L$16 = str;
                            this.L$17 = tLValuationRequestStatus5;
                            this.L$18 = standardDateString$default;
                            this.L$19 = localDateTime3;
                            this.L$20 = tLValuationConditionCategoryModel;
                            this.I$0 = i6;
                            this.J$0 = j;
                            this.I$1 = i5;
                            this.label = 8;
                            objCreateInstance4 = tLValuationRefurbishmentsModelFactory10.createInstance(z3, typeCode, this);
                            if (objCreateInstance4 == obj4) {
                                return obj4;
                            }
                            tLValuationDetailModel4 = tLValuationDetailModel3;
                            tLValuationClaimModel5 = tLValuationClaimModel4;
                            tLValuationConditionCategoryModel2 = tLValuationConditionCategoryModel;
                            str3 = str;
                            j2 = j;
                            localDateTime4 = localDateTime3;
                            tLValuationRequestStatus6 = tLValuationRequestStatus5;
                            str4 = standardDateString$default;
                            tLValuationVehicleOwnerModel3 = tLValuationVehicleOwnerModel2;
                            i7 = i5;
                            list2 = listEmptyList;
                            TLValuationRefurbishmentsModel tLValuationRefurbishmentsModel10 = (TLValuationRefurbishmentsModel) objCreateInstance4;
                            if (i7 != 0) {
                                z4 = true;
                            } else {
                                z4 = false;
                            }
                            return new TLValuationRequestModel(j2, list2, tLValuationVehicleOwnerModel3, str3, tLValuationRequestStatus6, localDateTime4, str4, z4, false, tLValuationClaimModel5, tLValuationDetailModel4, tLValuationConditionCategoryModel2, tLValuationRefurbishmentsModel10, 256, (DefaultConstructorMarker) null);
                        }
                    }
                    return coroutine_suspended;
                case 4:
                    i = this.I$0;
                    valuationResponse = (ValuationResponse) this.L$8;
                    getValuationProfilesResponse2 = (GetValuationProfilesResponse) this.L$7;
                    mandatoryFields3 = (MandatoryFields) this.L$6;
                    iTLValuationReportService2 = (ITLValuationReportService) this.L$5;
                    iWorkfileValidationService3 = (IWorkfileValidationService) this.L$4;
                    iTLValuationOfficeConfigService2 = (ITLValuationOfficeConfigService) this.L$3;
                    iSharedWorkfileService2 = (ISharedWorkfileService) this.L$2;
                    iTLValuationService4 = (ITLValuationService) this.L$1;
                    sharedAppViewModel2 = (SharedAppViewModel) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    objCreateInstance = obj;
                    tLValuationClaimModel = (TLValuationClaimModel) objCreateInstance;
                    TLValuationDetailModelFactory tLValuationDetailModelFactory5 = new TLValuationDetailModelFactory(iTLValuationService4, iTLValuationOfficeConfigService2, mandatoryFields3);
                    List<TotalLossIdResponse> totalLossIds5 = getValuationProfilesResponse2.getTotalLossIds();
                    SharedWorkfileModel sharedWorkfileModel5 = this.$workfileModel;
                    if (valuationResponse != null) {
                        vehicleValuationRequest2 = valuationResponse.getVehicleValuationRequest();
                    } else {
                        vehicleValuationRequest2 = null;
                    }
                    if (i != 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    value = tLValuationClaimModel.getInsuranceCompany().getValue();
                    if (value == null) {
                        insuranceContact = tLValuationClaimModel.getInsuranceContact();
                        if (insuranceContact != null) {
                            value = insuranceContact.getInsuranceCompanyName();
                        } else {
                            value = null;
                        }
                        if (value == null) {
                            value = "Insurance Company";
                        }
                    }
                    this.L$0 = sharedAppViewModel2;
                    this.L$1 = iTLValuationService4;
                    this.L$2 = SpillingKt.nullOutSpilledVariable(iSharedWorkfileService2);
                    this.L$3 = iTLValuationOfficeConfigService2;
                    this.L$4 = SpillingKt.nullOutSpilledVariable(iWorkfileValidationService3);
                    this.L$5 = iTLValuationReportService2;
                    this.L$6 = SpillingKt.nullOutSpilledVariable(mandatoryFields3);
                    this.L$7 = SpillingKt.nullOutSpilledVariable(getValuationProfilesResponse2);
                    this.L$8 = valuationResponse;
                    this.L$9 = tLValuationClaimModel;
                    this.I$0 = i;
                    this.label = 5;
                    objCreateInstance2 = tLValuationDetailModelFactory5.createInstance(totalLossIds5, sharedWorkfileModel5, vehicleValuationRequest2, z, value, this);
                    if (objCreateInstance2 != coroutine_suspended) {
                        ITLValuationReportService iTLValuationReportService13 = iTLValuationReportService2;
                        getValuationProfilesResponse3 = getValuationProfilesResponse2;
                        tLValuationClaimModel2 = tLValuationClaimModel;
                        iTLValuationService5 = iTLValuationService4;
                        iTLValuationOfficeConfigService3 = iTLValuationOfficeConfigService2;
                        iTLValuationReportService3 = iTLValuationReportService13;
                        sharedAppViewModel3 = sharedAppViewModel2;
                        iSharedWorkfileService3 = iSharedWorkfileService2;
                        iWorkfileValidationService4 = iWorkfileValidationService3;
                        mandatoryFields4 = mandatoryFields3;
                        valuationResponse2 = valuationResponse;
                        tLValuationDetailModel = (TLValuationDetailModel) objCreateInstance2;
                        if (valuationResponse2 != null) {
                            vehicleValuationRequest3 = valuationResponse2.getVehicleValuationRequest();
                        } else {
                            vehicleValuationRequest3 = null;
                        }
                        if (valuationResponse2 == null) {
                            valuationResponse3 = valuationResponse2;
                            tLValuationRequestStatus = TLValuationRequestStatus.NotSubmitted;
                        } else {
                            valuationResponse3 = valuationResponse2;
                            tLValuationRequestStatus = TLValuationRequestStatus.NotSubmitted;
                        }
                        listEmptyList = CollectionsKt.emptyList();
                        tLValuationRequestStatus2 = tLValuationRequestStatus;
                        if (vehicleValuationRequest3 != null) {
                            getValuationProfilesResponse5 = getValuationProfilesResponse3;
                            this.L$0 = sharedAppViewModel3;
                            this.L$1 = iTLValuationService5;
                            mandatoryFields6 = mandatoryFields4;
                            this.L$2 = SpillingKt.nullOutSpilledVariable(iSharedWorkfileService3);
                            this.L$3 = iTLValuationOfficeConfigService3;
                            this.L$4 = SpillingKt.nullOutSpilledVariable(iWorkfileValidationService4);
                            this.L$5 = iTLValuationReportService3;
                            this.L$6 = SpillingKt.nullOutSpilledVariable(mandatoryFields6);
                            this.L$7 = SpillingKt.nullOutSpilledVariable(getValuationProfilesResponse5);
                            this.L$8 = SpillingKt.nullOutSpilledVariable(valuationResponse3);
                            this.L$9 = tLValuationClaimModel2;
                            this.L$10 = tLValuationDetailModel;
                            this.L$11 = SpillingKt.nullOutSpilledVariable(vehicleValuationRequest3);
                            this.L$12 = SpillingKt.nullOutSpilledVariable(tLValuationRequestStatus2);
                            this.L$13 = SpillingKt.nullOutSpilledVariable(listEmptyList);
                            this.I$0 = i;
                            this.label = 6;
                            objUpdateStatusIfValued = ValuationRequestStatusUpdater.INSTANCE.updateStatusIfValued(iTLValuationService5, vehicleValuationRequest3, this);
                            if (objUpdateStatusIfValued != coroutine_suspended) {
                                valuationResponse4 = valuationResponse3;
                                getValuationProfilesResponse6 = getValuationProfilesResponse5;
                                mandatoryFields7 = mandatoryFields6;
                                updateStatusIfValuedResult = (UpdateStatusIfValuedResult) objUpdateStatusIfValued;
                                TLValuationRequestStatus valuationRequestStatus6 = updateStatusIfValuedResult.getValuationRequestStatus();
                                updatedVehicleValuationRequest = updateStatusIfValuedResult.getUpdatedVehicleValuationRequest();
                                int i13 = i;
                                List<ValuationOutputReport> reports6 = updateStatusIfValuedResult.getReports();
                                TLValuationDetailModel tLValuationDetailModel10 = tLValuationDetailModel;
                                arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(reports6, 10));
                                it = reports6.iterator();
                                while (it.hasNext()) {
                                    it2 = it;
                                    valuationReportTypeFromType = ValuationReportType.INSTANCE.fromType(((ValuationOutputReport) it.next()).getReportType());
                                    if (valuationReportTypeFromType != null) {
                                        throw new CCCException("ReportType is null for valuation request", null, 2, null);
                                    }
                                    vrNumber = updateStatusIfValuedResult.getVrNumber();
                                    if (vrNumber == null) {
                                        vrNumber = "";
                                    }
                                    arrayList.add(new PDFModel(iTLValuationReportService3.generateReportCacheKey(vrNumber, valuationReportTypeFromType), valuationReportTypeFromType.getDisplayName(), valuationReportTypeFromType.getDisplayName() + ".pdf", (PDFDocumentModel) null, 8, (DefaultConstructorMarker) null));
                                    it = it2;
                                }
                                getValuationProfilesResponse4 = getValuationProfilesResponse6;
                                tLValuationRequestStatus3 = valuationRequestStatus6;
                                listEmptyList = arrayList;
                                tLValuationClaimModel3 = tLValuationClaimModel2;
                                tLValuationDetailModel2 = tLValuationDetailModel10;
                                i2 = i13 == true ? 1 : 0;
                                sharedAppViewModel4 = sharedAppViewModel3;
                                mandatoryFields5 = mandatoryFields7;
                            }
                        } else {
                            getValuationProfilesResponse4 = getValuationProfilesResponse3;
                            valuationResponse4 = valuationResponse3;
                            tLValuationClaimModel3 = tLValuationClaimModel2;
                            tLValuationDetailModel2 = tLValuationDetailModel;
                            tLValuationRequestStatus3 = tLValuationRequestStatus2;
                            updatedVehicleValuationRequest = vehicleValuationRequest3;
                            i2 = i;
                            mandatoryFields5 = mandatoryFields4;
                            sharedAppViewModel4 = sharedAppViewModel3;
                        }
                        iTLValuationReportService4 = iTLValuationReportService3;
                        workfileId = this.$workfileModel.getWorkfileId();
                        sharedAppViewModel5 = sharedAppViewModel4;
                        String displayName6 = this.$workfileModel.getPrimaryContact().getDisplayName(sharedAppViewModel5.getIsTech());
                        String firstName6 = this.$workfileModel.getPrimaryContact().getFirstName();
                        String lastName6 = this.$workfileModel.getPrimaryContact().getLastName();
                        vehicle = this.$workfileModel.getVehicle();
                        if (vehicle != null) {
                            vehicleDescription = vehicle.getVehicleDescription();
                        } else {
                            vehicleDescription = null;
                        }
                        vehicle2 = this.$workfileModel.getVehicle();
                        if (vehicle2 != null) {
                            vin = vehicle2.getVin();
                        } else {
                            vin = null;
                        }
                        tLValuationVehicleOwnerModel = new TLValuationVehicleOwnerModel(displayName6, firstName6, lastName6, this.$workfileModel.getPrimaryPhotoGuid(), vehicleDescription, vin);
                        if (updatedVehicleValuationRequest != null) {
                            str = "-";
                        } else {
                            str = "-";
                        }
                        iWorkfileValidationService5 = iWorkfileValidationService4;
                        if (tLValuationRequestStatus3 == TLValuationRequestStatus.NotSubmitted) {
                            i3 = 1;
                        } else {
                            i3 = 0;
                        }
                        if (updatedVehicleValuationRequest != null) {
                            iSharedWorkfileService4 = iSharedWorkfileService3;
                            vehicleValuedDate2 = updatedVehicleValuationRequest.getVehicleValuedDate();
                            obj2 = coroutine_suspended;
                            i4 = i3;
                            str2 = "-";
                            localDateTime = null;
                            if (vehicleValuedDate2 != null) {
                                break;
                            }
                            if (updatedVehicleValuationRequest != null) {
                                vehicleValuedDate = updatedVehicleValuationRequest.getVehicleValuedDate();
                            } else {
                                vehicleValuedDate = localDateTime;
                            }
                            TLValuationConditionCategoryModelFactory tLValuationConditionCategoryModelFactory11 = new TLValuationConditionCategoryModelFactory(iTLValuationService5, iTLValuationOfficeConfigService3, this.$workfileModel);
                            selectedItem = tLValuationDetailModel2.getValuationUserId().getSelectedItem();
                            if (selectedItem != null) {
                                value2 = selectedItem.getValue();
                            } else {
                                value2 = null;
                            }
                            String value13 = tLValuationDetailModel2.getZipWhereGaraged().getValue();
                            if (i2 != 0) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            this.L$0 = SpillingKt.nullOutSpilledVariable(sharedAppViewModel5);
                            this.L$1 = iTLValuationService5;
                            this.L$2 = SpillingKt.nullOutSpilledVariable(iSharedWorkfileService4);
                            this.L$3 = SpillingKt.nullOutSpilledVariable(iTLValuationOfficeConfigService3);
                            this.L$4 = SpillingKt.nullOutSpilledVariable(iWorkfileValidationService5);
                            this.L$5 = SpillingKt.nullOutSpilledVariable(iTLValuationReportService4);
                            this.L$6 = SpillingKt.nullOutSpilledVariable(mandatoryFields5);
                            this.L$7 = SpillingKt.nullOutSpilledVariable(getValuationProfilesResponse4);
                            this.L$8 = SpillingKt.nullOutSpilledVariable(valuationResponse4);
                            this.L$9 = tLValuationClaimModel3;
                            this.L$10 = tLValuationDetailModel2;
                            this.L$11 = SpillingKt.nullOutSpilledVariable(updatedVehicleValuationRequest);
                            this.L$12 = SpillingKt.nullOutSpilledVariable(tLValuationRequestStatus3);
                            this.L$13 = SpillingKt.nullOutSpilledVariable(listEmptyList);
                            this.L$14 = listEmptyList;
                            this.L$15 = tLValuationVehicleOwnerModel;
                            this.L$16 = str;
                            this.L$17 = tLValuationRequestStatus3;
                            this.L$18 = standardDateString$default;
                            this.L$19 = vehicleValuedDate;
                            this.I$0 = i2;
                            this.J$0 = workfileId;
                            i5 = i4;
                            this.I$1 = i5;
                            localDateTime2 = vehicleValuedDate;
                            this.label = 7;
                            objCreateInstance3 = tLValuationConditionCategoryModelFactory11.createInstance(value2, value13, false, z2, this);
                            obj3 = obj2;
                            if (objCreateInstance3 == obj3) {
                                return obj3;
                            }
                            ITLValuationService iTLValuationService119 = iTLValuationService5;
                            tLValuationVehicleOwnerModel2 = tLValuationVehicleOwnerModel;
                            iTLValuationService6 = iTLValuationService119;
                            iTLValuationReportService5 = iTLValuationReportService4;
                            obj = objCreateInstance3;
                            tLValuationRequestStatus4 = tLValuationRequestStatus3;
                            tLValuationDetailModel3 = tLValuationDetailModel2;
                            iTLValuationOfficeConfigService4 = iTLValuationOfficeConfigService3;
                            i6 = i2;
                            tLValuationRequestStatus5 = tLValuationRequestStatus4;
                            tLValuationClaimModel4 = tLValuationClaimModel3;
                            j = workfileId;
                            localDateTime3 = localDateTime2;
                            list = listEmptyList;
                            tLValuationConditionCategoryModel = (TLValuationConditionCategoryModel) obj;
                            obj4 = obj3;
                            TLValuationRefurbishmentsModelFactory tLValuationRefurbishmentsModelFactory11 = new TLValuationRefurbishmentsModelFactory(iTLValuationService6);
                            if (i6 != 0) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            ITLValuationService iTLValuationService1110 = iTLValuationService6;
                            vehicle3 = this.$workfileModel.getVehicle();
                            if (vehicle3 != null) {
                                typeCode = vehicle3.getTypeCode();
                            } else {
                                typeCode = null;
                            }
                            this.L$0 = SpillingKt.nullOutSpilledVariable(sharedAppViewModel5);
                            this.L$1 = SpillingKt.nullOutSpilledVariable(iTLValuationService1110);
                            this.L$2 = SpillingKt.nullOutSpilledVariable(iSharedWorkfileService4);
                            this.L$3 = SpillingKt.nullOutSpilledVariable(iTLValuationOfficeConfigService4);
                            this.L$4 = SpillingKt.nullOutSpilledVariable(iWorkfileValidationService5);
                            this.L$5 = SpillingKt.nullOutSpilledVariable(iTLValuationReportService5);
                            this.L$6 = SpillingKt.nullOutSpilledVariable(mandatoryFields5);
                            this.L$7 = SpillingKt.nullOutSpilledVariable(getValuationProfilesResponse4);
                            this.L$8 = SpillingKt.nullOutSpilledVariable(valuationResponse4);
                            this.L$9 = tLValuationClaimModel4;
                            this.L$10 = tLValuationDetailModel3;
                            this.L$11 = SpillingKt.nullOutSpilledVariable(updatedVehicleValuationRequest);
                            this.L$12 = SpillingKt.nullOutSpilledVariable(tLValuationRequestStatus4);
                            this.L$13 = SpillingKt.nullOutSpilledVariable(list);
                            this.L$14 = listEmptyList;
                            this.L$15 = tLValuationVehicleOwnerModel2;
                            this.L$16 = str;
                            this.L$17 = tLValuationRequestStatus5;
                            this.L$18 = standardDateString$default;
                            this.L$19 = localDateTime3;
                            this.L$20 = tLValuationConditionCategoryModel;
                            this.I$0 = i6;
                            this.J$0 = j;
                            this.I$1 = i5;
                            this.label = 8;
                            objCreateInstance4 = tLValuationRefurbishmentsModelFactory11.createInstance(z3, typeCode, this);
                            if (objCreateInstance4 == obj4) {
                                return obj4;
                            }
                            tLValuationDetailModel4 = tLValuationDetailModel3;
                            tLValuationClaimModel5 = tLValuationClaimModel4;
                            tLValuationConditionCategoryModel2 = tLValuationConditionCategoryModel;
                            str3 = str;
                            j2 = j;
                            localDateTime4 = localDateTime3;
                            tLValuationRequestStatus6 = tLValuationRequestStatus5;
                            str4 = standardDateString$default;
                            tLValuationVehicleOwnerModel3 = tLValuationVehicleOwnerModel2;
                            i7 = i5;
                            list2 = listEmptyList;
                            TLValuationRefurbishmentsModel tLValuationRefurbishmentsModel11 = (TLValuationRefurbishmentsModel) objCreateInstance4;
                            if (i7 != 0) {
                                z4 = true;
                            } else {
                                z4 = false;
                            }
                            return new TLValuationRequestModel(j2, list2, tLValuationVehicleOwnerModel3, str3, tLValuationRequestStatus6, localDateTime4, str4, z4, false, tLValuationClaimModel5, tLValuationDetailModel4, tLValuationConditionCategoryModel2, tLValuationRefurbishmentsModel11, 256, (DefaultConstructorMarker) null);
                        }
                        obj2 = coroutine_suspended;
                        i4 = i3;
                        iSharedWorkfileService4 = iSharedWorkfileService3;
                        str2 = "-";
                        localDateTime = null;
                        standardDateString$default = str2;
                        if (updatedVehicleValuationRequest != null) {
                            vehicleValuedDate = updatedVehicleValuationRequest.getVehicleValuedDate();
                        } else {
                            vehicleValuedDate = localDateTime;
                        }
                        TLValuationConditionCategoryModelFactory tLValuationConditionCategoryModelFactory12 = new TLValuationConditionCategoryModelFactory(iTLValuationService5, iTLValuationOfficeConfigService3, this.$workfileModel);
                        selectedItem = tLValuationDetailModel2.getValuationUserId().getSelectedItem();
                        if (selectedItem != null) {
                            value2 = selectedItem.getValue();
                        } else {
                            value2 = null;
                        }
                        String value14 = tLValuationDetailModel2.getZipWhereGaraged().getValue();
                        if (i2 != 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        this.L$0 = SpillingKt.nullOutSpilledVariable(sharedAppViewModel5);
                        this.L$1 = iTLValuationService5;
                        this.L$2 = SpillingKt.nullOutSpilledVariable(iSharedWorkfileService4);
                        this.L$3 = SpillingKt.nullOutSpilledVariable(iTLValuationOfficeConfigService3);
                        this.L$4 = SpillingKt.nullOutSpilledVariable(iWorkfileValidationService5);
                        this.L$5 = SpillingKt.nullOutSpilledVariable(iTLValuationReportService4);
                        this.L$6 = SpillingKt.nullOutSpilledVariable(mandatoryFields5);
                        this.L$7 = SpillingKt.nullOutSpilledVariable(getValuationProfilesResponse4);
                        this.L$8 = SpillingKt.nullOutSpilledVariable(valuationResponse4);
                        this.L$9 = tLValuationClaimModel3;
                        this.L$10 = tLValuationDetailModel2;
                        this.L$11 = SpillingKt.nullOutSpilledVariable(updatedVehicleValuationRequest);
                        this.L$12 = SpillingKt.nullOutSpilledVariable(tLValuationRequestStatus3);
                        this.L$13 = SpillingKt.nullOutSpilledVariable(listEmptyList);
                        this.L$14 = listEmptyList;
                        this.L$15 = tLValuationVehicleOwnerModel;
                        this.L$16 = str;
                        this.L$17 = tLValuationRequestStatus3;
                        this.L$18 = standardDateString$default;
                        this.L$19 = vehicleValuedDate;
                        this.I$0 = i2;
                        this.J$0 = workfileId;
                        i5 = i4;
                        this.I$1 = i5;
                        localDateTime2 = vehicleValuedDate;
                        this.label = 7;
                        objCreateInstance3 = tLValuationConditionCategoryModelFactory12.createInstance(value2, value14, false, z2, this);
                        obj3 = obj2;
                        if (objCreateInstance3 == obj3) {
                            return obj3;
                        }
                        ITLValuationService iTLValuationService1111 = iTLValuationService5;
                        tLValuationVehicleOwnerModel2 = tLValuationVehicleOwnerModel;
                        iTLValuationService6 = iTLValuationService1111;
                        iTLValuationReportService5 = iTLValuationReportService4;
                        obj = objCreateInstance3;
                        tLValuationRequestStatus4 = tLValuationRequestStatus3;
                        tLValuationDetailModel3 = tLValuationDetailModel2;
                        iTLValuationOfficeConfigService4 = iTLValuationOfficeConfigService3;
                        i6 = i2;
                        tLValuationRequestStatus5 = tLValuationRequestStatus4;
                        tLValuationClaimModel4 = tLValuationClaimModel3;
                        j = workfileId;
                        localDateTime3 = localDateTime2;
                        list = listEmptyList;
                        tLValuationConditionCategoryModel = (TLValuationConditionCategoryModel) obj;
                        obj4 = obj3;
                        TLValuationRefurbishmentsModelFactory tLValuationRefurbishmentsModelFactory12 = new TLValuationRefurbishmentsModelFactory(iTLValuationService6);
                        if (i6 != 0) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        ITLValuationService iTLValuationService1112 = iTLValuationService6;
                        vehicle3 = this.$workfileModel.getVehicle();
                        if (vehicle3 != null) {
                            typeCode = vehicle3.getTypeCode();
                        } else {
                            typeCode = null;
                        }
                        this.L$0 = SpillingKt.nullOutSpilledVariable(sharedAppViewModel5);
                        this.L$1 = SpillingKt.nullOutSpilledVariable(iTLValuationService1112);
                        this.L$2 = SpillingKt.nullOutSpilledVariable(iSharedWorkfileService4);
                        this.L$3 = SpillingKt.nullOutSpilledVariable(iTLValuationOfficeConfigService4);
                        this.L$4 = SpillingKt.nullOutSpilledVariable(iWorkfileValidationService5);
                        this.L$5 = SpillingKt.nullOutSpilledVariable(iTLValuationReportService5);
                        this.L$6 = SpillingKt.nullOutSpilledVariable(mandatoryFields5);
                        this.L$7 = SpillingKt.nullOutSpilledVariable(getValuationProfilesResponse4);
                        this.L$8 = SpillingKt.nullOutSpilledVariable(valuationResponse4);
                        this.L$9 = tLValuationClaimModel4;
                        this.L$10 = tLValuationDetailModel3;
                        this.L$11 = SpillingKt.nullOutSpilledVariable(updatedVehicleValuationRequest);
                        this.L$12 = SpillingKt.nullOutSpilledVariable(tLValuationRequestStatus4);
                        this.L$13 = SpillingKt.nullOutSpilledVariable(list);
                        this.L$14 = listEmptyList;
                        this.L$15 = tLValuationVehicleOwnerModel2;
                        this.L$16 = str;
                        this.L$17 = tLValuationRequestStatus5;
                        this.L$18 = standardDateString$default;
                        this.L$19 = localDateTime3;
                        this.L$20 = tLValuationConditionCategoryModel;
                        this.I$0 = i6;
                        this.J$0 = j;
                        this.I$1 = i5;
                        this.label = 8;
                        objCreateInstance4 = tLValuationRefurbishmentsModelFactory12.createInstance(z3, typeCode, this);
                        if (objCreateInstance4 == obj4) {
                            return obj4;
                        }
                        tLValuationDetailModel4 = tLValuationDetailModel3;
                        tLValuationClaimModel5 = tLValuationClaimModel4;
                        tLValuationConditionCategoryModel2 = tLValuationConditionCategoryModel;
                        str3 = str;
                        j2 = j;
                        localDateTime4 = localDateTime3;
                        tLValuationRequestStatus6 = tLValuationRequestStatus5;
                        str4 = standardDateString$default;
                        tLValuationVehicleOwnerModel3 = tLValuationVehicleOwnerModel2;
                        i7 = i5;
                        list2 = listEmptyList;
                        TLValuationRefurbishmentsModel tLValuationRefurbishmentsModel12 = (TLValuationRefurbishmentsModel) objCreateInstance4;
                        if (i7 != 0) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        return new TLValuationRequestModel(j2, list2, tLValuationVehicleOwnerModel3, str3, tLValuationRequestStatus6, localDateTime4, str4, z4, false, tLValuationClaimModel5, tLValuationDetailModel4, tLValuationConditionCategoryModel2, tLValuationRefurbishmentsModel12, 256, (DefaultConstructorMarker) null);
                    }
                    return coroutine_suspended;
                case 5:
                    i = this.I$0;
                    TLValuationClaimModel tLValuationClaimModel6 = (TLValuationClaimModel) this.L$9;
                    ValuationResponse valuationResponse5 = (ValuationResponse) this.L$8;
                    GetValuationProfilesResponse getValuationProfilesResponse8 = (GetValuationProfilesResponse) this.L$7;
                    MandatoryFields mandatoryFields9 = (MandatoryFields) this.L$6;
                    ITLValuationReportService iTLValuationReportService14 = (ITLValuationReportService) this.L$5;
                    IWorkfileValidationService iWorkfileValidationService10 = (IWorkfileValidationService) this.L$4;
                    ITLValuationOfficeConfigService iTLValuationOfficeConfigService8 = (ITLValuationOfficeConfigService) this.L$3;
                    ISharedWorkfileService iSharedWorkfileService8 = (ISharedWorkfileService) this.L$2;
                    ITLValuationService iTLValuationService21 = (ITLValuationService) this.L$1;
                    SharedAppViewModel sharedAppViewModel9 = (SharedAppViewModel) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    objCreateInstance2 = obj;
                    sharedAppViewModel3 = sharedAppViewModel9;
                    iTLValuationService5 = iTLValuationService21;
                    iSharedWorkfileService3 = iSharedWorkfileService8;
                    iTLValuationOfficeConfigService3 = iTLValuationOfficeConfigService8;
                    iWorkfileValidationService4 = iWorkfileValidationService10;
                    iTLValuationReportService3 = iTLValuationReportService14;
                    mandatoryFields4 = mandatoryFields9;
                    getValuationProfilesResponse3 = getValuationProfilesResponse8;
                    valuationResponse2 = valuationResponse5;
                    tLValuationClaimModel2 = tLValuationClaimModel6;
                    tLValuationDetailModel = (TLValuationDetailModel) objCreateInstance2;
                    if (valuationResponse2 != null) {
                        vehicleValuationRequest3 = valuationResponse2.getVehicleValuationRequest();
                    } else {
                        vehicleValuationRequest3 = null;
                    }
                    if (valuationResponse2 == null) {
                        valuationResponse3 = valuationResponse2;
                        tLValuationRequestStatus = TLValuationRequestStatus.NotSubmitted;
                    } else {
                        valuationResponse3 = valuationResponse2;
                        tLValuationRequestStatus = TLValuationRequestStatus.NotSubmitted;
                    }
                    listEmptyList = CollectionsKt.emptyList();
                    tLValuationRequestStatus2 = tLValuationRequestStatus;
                    if (vehicleValuationRequest3 != null) {
                        getValuationProfilesResponse5 = getValuationProfilesResponse3;
                        this.L$0 = sharedAppViewModel3;
                        this.L$1 = iTLValuationService5;
                        mandatoryFields6 = mandatoryFields4;
                        this.L$2 = SpillingKt.nullOutSpilledVariable(iSharedWorkfileService3);
                        this.L$3 = iTLValuationOfficeConfigService3;
                        this.L$4 = SpillingKt.nullOutSpilledVariable(iWorkfileValidationService4);
                        this.L$5 = iTLValuationReportService3;
                        this.L$6 = SpillingKt.nullOutSpilledVariable(mandatoryFields6);
                        this.L$7 = SpillingKt.nullOutSpilledVariable(getValuationProfilesResponse5);
                        this.L$8 = SpillingKt.nullOutSpilledVariable(valuationResponse3);
                        this.L$9 = tLValuationClaimModel2;
                        this.L$10 = tLValuationDetailModel;
                        this.L$11 = SpillingKt.nullOutSpilledVariable(vehicleValuationRequest3);
                        this.L$12 = SpillingKt.nullOutSpilledVariable(tLValuationRequestStatus2);
                        this.L$13 = SpillingKt.nullOutSpilledVariable(listEmptyList);
                        this.I$0 = i;
                        this.label = 6;
                        objUpdateStatusIfValued = ValuationRequestStatusUpdater.INSTANCE.updateStatusIfValued(iTLValuationService5, vehicleValuationRequest3, this);
                        if (objUpdateStatusIfValued != coroutine_suspended) {
                            valuationResponse4 = valuationResponse3;
                            getValuationProfilesResponse6 = getValuationProfilesResponse5;
                            mandatoryFields7 = mandatoryFields6;
                            updateStatusIfValuedResult = (UpdateStatusIfValuedResult) objUpdateStatusIfValued;
                            TLValuationRequestStatus valuationRequestStatus7 = updateStatusIfValuedResult.getValuationRequestStatus();
                            updatedVehicleValuationRequest = updateStatusIfValuedResult.getUpdatedVehicleValuationRequest();
                            int i14 = i;
                            List<ValuationOutputReport> reports7 = updateStatusIfValuedResult.getReports();
                            TLValuationDetailModel tLValuationDetailModel11 = tLValuationDetailModel;
                            arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(reports7, 10));
                            it = reports7.iterator();
                            while (it.hasNext()) {
                                it2 = it;
                                valuationReportTypeFromType = ValuationReportType.INSTANCE.fromType(((ValuationOutputReport) it.next()).getReportType());
                                if (valuationReportTypeFromType != null) {
                                    throw new CCCException("ReportType is null for valuation request", null, 2, null);
                                }
                                vrNumber = updateStatusIfValuedResult.getVrNumber();
                                if (vrNumber == null) {
                                    vrNumber = "";
                                }
                                arrayList.add(new PDFModel(iTLValuationReportService3.generateReportCacheKey(vrNumber, valuationReportTypeFromType), valuationReportTypeFromType.getDisplayName(), valuationReportTypeFromType.getDisplayName() + ".pdf", (PDFDocumentModel) null, 8, (DefaultConstructorMarker) null));
                                it = it2;
                            }
                            getValuationProfilesResponse4 = getValuationProfilesResponse6;
                            tLValuationRequestStatus3 = valuationRequestStatus7;
                            listEmptyList = arrayList;
                            tLValuationClaimModel3 = tLValuationClaimModel2;
                            tLValuationDetailModel2 = tLValuationDetailModel11;
                            i2 = i14 == true ? 1 : 0;
                            sharedAppViewModel4 = sharedAppViewModel3;
                            mandatoryFields5 = mandatoryFields7;
                        }
                        return coroutine_suspended;
                    }
                    getValuationProfilesResponse4 = getValuationProfilesResponse3;
                    valuationResponse4 = valuationResponse3;
                    tLValuationClaimModel3 = tLValuationClaimModel2;
                    tLValuationDetailModel2 = tLValuationDetailModel;
                    tLValuationRequestStatus3 = tLValuationRequestStatus2;
                    updatedVehicleValuationRequest = vehicleValuationRequest3;
                    i2 = i;
                    mandatoryFields5 = mandatoryFields4;
                    sharedAppViewModel4 = sharedAppViewModel3;
                    iTLValuationReportService4 = iTLValuationReportService3;
                    workfileId = this.$workfileModel.getWorkfileId();
                    sharedAppViewModel5 = sharedAppViewModel4;
                    String displayName7 = this.$workfileModel.getPrimaryContact().getDisplayName(sharedAppViewModel5.getIsTech());
                    String firstName7 = this.$workfileModel.getPrimaryContact().getFirstName();
                    String lastName7 = this.$workfileModel.getPrimaryContact().getLastName();
                    vehicle = this.$workfileModel.getVehicle();
                    if (vehicle != null) {
                        vehicleDescription = vehicle.getVehicleDescription();
                    } else {
                        vehicleDescription = null;
                    }
                    vehicle2 = this.$workfileModel.getVehicle();
                    if (vehicle2 != null) {
                        vin = vehicle2.getVin();
                    } else {
                        vin = null;
                    }
                    tLValuationVehicleOwnerModel = new TLValuationVehicleOwnerModel(displayName7, firstName7, lastName7, this.$workfileModel.getPrimaryPhotoGuid(), vehicleDescription, vin);
                    if (updatedVehicleValuationRequest != null) {
                        str = "-";
                    } else {
                        str = "-";
                    }
                    iWorkfileValidationService5 = iWorkfileValidationService4;
                    if (tLValuationRequestStatus3 == TLValuationRequestStatus.NotSubmitted) {
                        i3 = 1;
                    } else {
                        i3 = 0;
                    }
                    if (updatedVehicleValuationRequest != null) {
                        iSharedWorkfileService4 = iSharedWorkfileService3;
                        vehicleValuedDate2 = updatedVehicleValuationRequest.getVehicleValuedDate();
                        obj2 = coroutine_suspended;
                        i4 = i3;
                        str2 = "-";
                        localDateTime = null;
                        if (vehicleValuedDate2 != null) {
                            break;
                        }
                        if (updatedVehicleValuationRequest != null) {
                            vehicleValuedDate = updatedVehicleValuationRequest.getVehicleValuedDate();
                        } else {
                            vehicleValuedDate = localDateTime;
                        }
                        TLValuationConditionCategoryModelFactory tLValuationConditionCategoryModelFactory13 = new TLValuationConditionCategoryModelFactory(iTLValuationService5, iTLValuationOfficeConfigService3, this.$workfileModel);
                        selectedItem = tLValuationDetailModel2.getValuationUserId().getSelectedItem();
                        if (selectedItem != null) {
                            value2 = selectedItem.getValue();
                        } else {
                            value2 = null;
                        }
                        String value15 = tLValuationDetailModel2.getZipWhereGaraged().getValue();
                        if (i2 != 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        this.L$0 = SpillingKt.nullOutSpilledVariable(sharedAppViewModel5);
                        this.L$1 = iTLValuationService5;
                        this.L$2 = SpillingKt.nullOutSpilledVariable(iSharedWorkfileService4);
                        this.L$3 = SpillingKt.nullOutSpilledVariable(iTLValuationOfficeConfigService3);
                        this.L$4 = SpillingKt.nullOutSpilledVariable(iWorkfileValidationService5);
                        this.L$5 = SpillingKt.nullOutSpilledVariable(iTLValuationReportService4);
                        this.L$6 = SpillingKt.nullOutSpilledVariable(mandatoryFields5);
                        this.L$7 = SpillingKt.nullOutSpilledVariable(getValuationProfilesResponse4);
                        this.L$8 = SpillingKt.nullOutSpilledVariable(valuationResponse4);
                        this.L$9 = tLValuationClaimModel3;
                        this.L$10 = tLValuationDetailModel2;
                        this.L$11 = SpillingKt.nullOutSpilledVariable(updatedVehicleValuationRequest);
                        this.L$12 = SpillingKt.nullOutSpilledVariable(tLValuationRequestStatus3);
                        this.L$13 = SpillingKt.nullOutSpilledVariable(listEmptyList);
                        this.L$14 = listEmptyList;
                        this.L$15 = tLValuationVehicleOwnerModel;
                        this.L$16 = str;
                        this.L$17 = tLValuationRequestStatus3;
                        this.L$18 = standardDateString$default;
                        this.L$19 = vehicleValuedDate;
                        this.I$0 = i2;
                        this.J$0 = workfileId;
                        i5 = i4;
                        this.I$1 = i5;
                        localDateTime2 = vehicleValuedDate;
                        this.label = 7;
                        objCreateInstance3 = tLValuationConditionCategoryModelFactory13.createInstance(value2, value15, false, z2, this);
                        obj3 = obj2;
                        if (objCreateInstance3 == obj3) {
                            return obj3;
                        }
                        ITLValuationService iTLValuationService1113 = iTLValuationService5;
                        tLValuationVehicleOwnerModel2 = tLValuationVehicleOwnerModel;
                        iTLValuationService6 = iTLValuationService1113;
                        iTLValuationReportService5 = iTLValuationReportService4;
                        obj = objCreateInstance3;
                        tLValuationRequestStatus4 = tLValuationRequestStatus3;
                        tLValuationDetailModel3 = tLValuationDetailModel2;
                        iTLValuationOfficeConfigService4 = iTLValuationOfficeConfigService3;
                        i6 = i2;
                        tLValuationRequestStatus5 = tLValuationRequestStatus4;
                        tLValuationClaimModel4 = tLValuationClaimModel3;
                        j = workfileId;
                        localDateTime3 = localDateTime2;
                        list = listEmptyList;
                        tLValuationConditionCategoryModel = (TLValuationConditionCategoryModel) obj;
                        obj4 = obj3;
                        TLValuationRefurbishmentsModelFactory tLValuationRefurbishmentsModelFactory13 = new TLValuationRefurbishmentsModelFactory(iTLValuationService6);
                        if (i6 != 0) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        ITLValuationService iTLValuationService1114 = iTLValuationService6;
                        vehicle3 = this.$workfileModel.getVehicle();
                        if (vehicle3 != null) {
                            typeCode = vehicle3.getTypeCode();
                        } else {
                            typeCode = null;
                        }
                        this.L$0 = SpillingKt.nullOutSpilledVariable(sharedAppViewModel5);
                        this.L$1 = SpillingKt.nullOutSpilledVariable(iTLValuationService1114);
                        this.L$2 = SpillingKt.nullOutSpilledVariable(iSharedWorkfileService4);
                        this.L$3 = SpillingKt.nullOutSpilledVariable(iTLValuationOfficeConfigService4);
                        this.L$4 = SpillingKt.nullOutSpilledVariable(iWorkfileValidationService5);
                        this.L$5 = SpillingKt.nullOutSpilledVariable(iTLValuationReportService5);
                        this.L$6 = SpillingKt.nullOutSpilledVariable(mandatoryFields5);
                        this.L$7 = SpillingKt.nullOutSpilledVariable(getValuationProfilesResponse4);
                        this.L$8 = SpillingKt.nullOutSpilledVariable(valuationResponse4);
                        this.L$9 = tLValuationClaimModel4;
                        this.L$10 = tLValuationDetailModel3;
                        this.L$11 = SpillingKt.nullOutSpilledVariable(updatedVehicleValuationRequest);
                        this.L$12 = SpillingKt.nullOutSpilledVariable(tLValuationRequestStatus4);
                        this.L$13 = SpillingKt.nullOutSpilledVariable(list);
                        this.L$14 = listEmptyList;
                        this.L$15 = tLValuationVehicleOwnerModel2;
                        this.L$16 = str;
                        this.L$17 = tLValuationRequestStatus5;
                        this.L$18 = standardDateString$default;
                        this.L$19 = localDateTime3;
                        this.L$20 = tLValuationConditionCategoryModel;
                        this.I$0 = i6;
                        this.J$0 = j;
                        this.I$1 = i5;
                        this.label = 8;
                        objCreateInstance4 = tLValuationRefurbishmentsModelFactory13.createInstance(z3, typeCode, this);
                        if (objCreateInstance4 == obj4) {
                            return obj4;
                        }
                        tLValuationDetailModel4 = tLValuationDetailModel3;
                        tLValuationClaimModel5 = tLValuationClaimModel4;
                        tLValuationConditionCategoryModel2 = tLValuationConditionCategoryModel;
                        str3 = str;
                        j2 = j;
                        localDateTime4 = localDateTime3;
                        tLValuationRequestStatus6 = tLValuationRequestStatus5;
                        str4 = standardDateString$default;
                        tLValuationVehicleOwnerModel3 = tLValuationVehicleOwnerModel2;
                        i7 = i5;
                        list2 = listEmptyList;
                        TLValuationRefurbishmentsModel tLValuationRefurbishmentsModel13 = (TLValuationRefurbishmentsModel) objCreateInstance4;
                        if (i7 != 0) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        return new TLValuationRequestModel(j2, list2, tLValuationVehicleOwnerModel3, str3, tLValuationRequestStatus6, localDateTime4, str4, z4, false, tLValuationClaimModel5, tLValuationDetailModel4, tLValuationConditionCategoryModel2, tLValuationRefurbishmentsModel13, 256, (DefaultConstructorMarker) null);
                    }
                    obj2 = coroutine_suspended;
                    i4 = i3;
                    iSharedWorkfileService4 = iSharedWorkfileService3;
                    str2 = "-";
                    localDateTime = null;
                    standardDateString$default = str2;
                    if (updatedVehicleValuationRequest != null) {
                        vehicleValuedDate = updatedVehicleValuationRequest.getVehicleValuedDate();
                    } else {
                        vehicleValuedDate = localDateTime;
                    }
                    TLValuationConditionCategoryModelFactory tLValuationConditionCategoryModelFactory14 = new TLValuationConditionCategoryModelFactory(iTLValuationService5, iTLValuationOfficeConfigService3, this.$workfileModel);
                    selectedItem = tLValuationDetailModel2.getValuationUserId().getSelectedItem();
                    if (selectedItem != null) {
                        value2 = selectedItem.getValue();
                    } else {
                        value2 = null;
                    }
                    String value16 = tLValuationDetailModel2.getZipWhereGaraged().getValue();
                    if (i2 != 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    this.L$0 = SpillingKt.nullOutSpilledVariable(sharedAppViewModel5);
                    this.L$1 = iTLValuationService5;
                    this.L$2 = SpillingKt.nullOutSpilledVariable(iSharedWorkfileService4);
                    this.L$3 = SpillingKt.nullOutSpilledVariable(iTLValuationOfficeConfigService3);
                    this.L$4 = SpillingKt.nullOutSpilledVariable(iWorkfileValidationService5);
                    this.L$5 = SpillingKt.nullOutSpilledVariable(iTLValuationReportService4);
                    this.L$6 = SpillingKt.nullOutSpilledVariable(mandatoryFields5);
                    this.L$7 = SpillingKt.nullOutSpilledVariable(getValuationProfilesResponse4);
                    this.L$8 = SpillingKt.nullOutSpilledVariable(valuationResponse4);
                    this.L$9 = tLValuationClaimModel3;
                    this.L$10 = tLValuationDetailModel2;
                    this.L$11 = SpillingKt.nullOutSpilledVariable(updatedVehicleValuationRequest);
                    this.L$12 = SpillingKt.nullOutSpilledVariable(tLValuationRequestStatus3);
                    this.L$13 = SpillingKt.nullOutSpilledVariable(listEmptyList);
                    this.L$14 = listEmptyList;
                    this.L$15 = tLValuationVehicleOwnerModel;
                    this.L$16 = str;
                    this.L$17 = tLValuationRequestStatus3;
                    this.L$18 = standardDateString$default;
                    this.L$19 = vehicleValuedDate;
                    this.I$0 = i2;
                    this.J$0 = workfileId;
                    i5 = i4;
                    this.I$1 = i5;
                    localDateTime2 = vehicleValuedDate;
                    this.label = 7;
                    objCreateInstance3 = tLValuationConditionCategoryModelFactory14.createInstance(value2, value16, false, z2, this);
                    obj3 = obj2;
                    if (objCreateInstance3 == obj3) {
                        return obj3;
                    }
                    ITLValuationService iTLValuationService1115 = iTLValuationService5;
                    tLValuationVehicleOwnerModel2 = tLValuationVehicleOwnerModel;
                    iTLValuationService6 = iTLValuationService1115;
                    iTLValuationReportService5 = iTLValuationReportService4;
                    obj = objCreateInstance3;
                    tLValuationRequestStatus4 = tLValuationRequestStatus3;
                    tLValuationDetailModel3 = tLValuationDetailModel2;
                    iTLValuationOfficeConfigService4 = iTLValuationOfficeConfigService3;
                    i6 = i2;
                    tLValuationRequestStatus5 = tLValuationRequestStatus4;
                    tLValuationClaimModel4 = tLValuationClaimModel3;
                    j = workfileId;
                    localDateTime3 = localDateTime2;
                    list = listEmptyList;
                    tLValuationConditionCategoryModel = (TLValuationConditionCategoryModel) obj;
                    obj4 = obj3;
                    TLValuationRefurbishmentsModelFactory tLValuationRefurbishmentsModelFactory14 = new TLValuationRefurbishmentsModelFactory(iTLValuationService6);
                    if (i6 != 0) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    ITLValuationService iTLValuationService1116 = iTLValuationService6;
                    vehicle3 = this.$workfileModel.getVehicle();
                    if (vehicle3 != null) {
                        typeCode = vehicle3.getTypeCode();
                    } else {
                        typeCode = null;
                    }
                    this.L$0 = SpillingKt.nullOutSpilledVariable(sharedAppViewModel5);
                    this.L$1 = SpillingKt.nullOutSpilledVariable(iTLValuationService1116);
                    this.L$2 = SpillingKt.nullOutSpilledVariable(iSharedWorkfileService4);
                    this.L$3 = SpillingKt.nullOutSpilledVariable(iTLValuationOfficeConfigService4);
                    this.L$4 = SpillingKt.nullOutSpilledVariable(iWorkfileValidationService5);
                    this.L$5 = SpillingKt.nullOutSpilledVariable(iTLValuationReportService5);
                    this.L$6 = SpillingKt.nullOutSpilledVariable(mandatoryFields5);
                    this.L$7 = SpillingKt.nullOutSpilledVariable(getValuationProfilesResponse4);
                    this.L$8 = SpillingKt.nullOutSpilledVariable(valuationResponse4);
                    this.L$9 = tLValuationClaimModel4;
                    this.L$10 = tLValuationDetailModel3;
                    this.L$11 = SpillingKt.nullOutSpilledVariable(updatedVehicleValuationRequest);
                    this.L$12 = SpillingKt.nullOutSpilledVariable(tLValuationRequestStatus4);
                    this.L$13 = SpillingKt.nullOutSpilledVariable(list);
                    this.L$14 = listEmptyList;
                    this.L$15 = tLValuationVehicleOwnerModel2;
                    this.L$16 = str;
                    this.L$17 = tLValuationRequestStatus5;
                    this.L$18 = standardDateString$default;
                    this.L$19 = localDateTime3;
                    this.L$20 = tLValuationConditionCategoryModel;
                    this.I$0 = i6;
                    this.J$0 = j;
                    this.I$1 = i5;
                    this.label = 8;
                    objCreateInstance4 = tLValuationRefurbishmentsModelFactory14.createInstance(z3, typeCode, this);
                    if (objCreateInstance4 == obj4) {
                        return obj4;
                    }
                    tLValuationDetailModel4 = tLValuationDetailModel3;
                    tLValuationClaimModel5 = tLValuationClaimModel4;
                    tLValuationConditionCategoryModel2 = tLValuationConditionCategoryModel;
                    str3 = str;
                    j2 = j;
                    localDateTime4 = localDateTime3;
                    tLValuationRequestStatus6 = tLValuationRequestStatus5;
                    str4 = standardDateString$default;
                    tLValuationVehicleOwnerModel3 = tLValuationVehicleOwnerModel2;
                    i7 = i5;
                    list2 = listEmptyList;
                    TLValuationRefurbishmentsModel tLValuationRefurbishmentsModel14 = (TLValuationRefurbishmentsModel) objCreateInstance4;
                    if (i7 != 0) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    return new TLValuationRequestModel(j2, list2, tLValuationVehicleOwnerModel3, str3, tLValuationRequestStatus6, localDateTime4, str4, z4, false, tLValuationClaimModel5, tLValuationDetailModel4, tLValuationConditionCategoryModel2, tLValuationRefurbishmentsModel14, 256, (DefaultConstructorMarker) null);
                case 6:
                    i = this.I$0;
                    tLValuationDetailModel = (TLValuationDetailModel) this.L$10;
                    tLValuationClaimModel2 = (TLValuationClaimModel) this.L$9;
                    valuationResponse4 = (ValuationResponse) this.L$8;
                    getValuationProfilesResponse6 = (GetValuationProfilesResponse) this.L$7;
                    mandatoryFields7 = (MandatoryFields) this.L$6;
                    iTLValuationReportService3 = (ITLValuationReportService) this.L$5;
                    iWorkfileValidationService4 = (IWorkfileValidationService) this.L$4;
                    iTLValuationOfficeConfigService3 = (ITLValuationOfficeConfigService) this.L$3;
                    iSharedWorkfileService3 = (ISharedWorkfileService) this.L$2;
                    iTLValuationService5 = (ITLValuationService) this.L$1;
                    sharedAppViewModel3 = (SharedAppViewModel) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    objUpdateStatusIfValued = obj;
                    updateStatusIfValuedResult = (UpdateStatusIfValuedResult) objUpdateStatusIfValued;
                    TLValuationRequestStatus valuationRequestStatus8 = updateStatusIfValuedResult.getValuationRequestStatus();
                    updatedVehicleValuationRequest = updateStatusIfValuedResult.getUpdatedVehicleValuationRequest();
                    int i15 = i;
                    List<ValuationOutputReport> reports8 = updateStatusIfValuedResult.getReports();
                    TLValuationDetailModel tLValuationDetailModel12 = tLValuationDetailModel;
                    arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(reports8, 10));
                    it = reports8.iterator();
                    while (it.hasNext()) {
                        it2 = it;
                        valuationReportTypeFromType = ValuationReportType.INSTANCE.fromType(((ValuationOutputReport) it.next()).getReportType());
                        if (valuationReportTypeFromType != null) {
                            throw new CCCException("ReportType is null for valuation request", null, 2, null);
                        }
                        vrNumber = updateStatusIfValuedResult.getVrNumber();
                        if (vrNumber == null) {
                            vrNumber = "";
                        }
                        arrayList.add(new PDFModel(iTLValuationReportService3.generateReportCacheKey(vrNumber, valuationReportTypeFromType), valuationReportTypeFromType.getDisplayName(), valuationReportTypeFromType.getDisplayName() + ".pdf", (PDFDocumentModel) null, 8, (DefaultConstructorMarker) null));
                        it = it2;
                    }
                    getValuationProfilesResponse4 = getValuationProfilesResponse6;
                    tLValuationRequestStatus3 = valuationRequestStatus8;
                    listEmptyList = arrayList;
                    tLValuationClaimModel3 = tLValuationClaimModel2;
                    tLValuationDetailModel2 = tLValuationDetailModel12;
                    i2 = i15 == true ? 1 : 0;
                    sharedAppViewModel4 = sharedAppViewModel3;
                    mandatoryFields5 = mandatoryFields7;
                    iTLValuationReportService4 = iTLValuationReportService3;
                    workfileId = this.$workfileModel.getWorkfileId();
                    sharedAppViewModel5 = sharedAppViewModel4;
                    String displayName8 = this.$workfileModel.getPrimaryContact().getDisplayName(sharedAppViewModel5.getIsTech());
                    String firstName8 = this.$workfileModel.getPrimaryContact().getFirstName();
                    String lastName8 = this.$workfileModel.getPrimaryContact().getLastName();
                    vehicle = this.$workfileModel.getVehicle();
                    if (vehicle != null) {
                        vehicleDescription = vehicle.getVehicleDescription();
                    } else {
                        vehicleDescription = null;
                    }
                    vehicle2 = this.$workfileModel.getVehicle();
                    if (vehicle2 != null) {
                        vin = vehicle2.getVin();
                    } else {
                        vin = null;
                    }
                    tLValuationVehicleOwnerModel = new TLValuationVehicleOwnerModel(displayName8, firstName8, lastName8, this.$workfileModel.getPrimaryPhotoGuid(), vehicleDescription, vin);
                    if (updatedVehicleValuationRequest != null) {
                        str = "-";
                    } else {
                        str = "-";
                    }
                    iWorkfileValidationService5 = iWorkfileValidationService4;
                    if (tLValuationRequestStatus3 == TLValuationRequestStatus.NotSubmitted) {
                        i3 = 1;
                    } else {
                        i3 = 0;
                    }
                    if (updatedVehicleValuationRequest != null) {
                        iSharedWorkfileService4 = iSharedWorkfileService3;
                        vehicleValuedDate2 = updatedVehicleValuationRequest.getVehicleValuedDate();
                        obj2 = coroutine_suspended;
                        i4 = i3;
                        str2 = "-";
                        localDateTime = null;
                        if (vehicleValuedDate2 != null) {
                            break;
                        }
                        if (updatedVehicleValuationRequest != null) {
                            vehicleValuedDate = updatedVehicleValuationRequest.getVehicleValuedDate();
                        } else {
                            vehicleValuedDate = localDateTime;
                        }
                        TLValuationConditionCategoryModelFactory tLValuationConditionCategoryModelFactory15 = new TLValuationConditionCategoryModelFactory(iTLValuationService5, iTLValuationOfficeConfigService3, this.$workfileModel);
                        selectedItem = tLValuationDetailModel2.getValuationUserId().getSelectedItem();
                        if (selectedItem != null) {
                            value2 = selectedItem.getValue();
                        } else {
                            value2 = null;
                        }
                        String value17 = tLValuationDetailModel2.getZipWhereGaraged().getValue();
                        if (i2 != 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        this.L$0 = SpillingKt.nullOutSpilledVariable(sharedAppViewModel5);
                        this.L$1 = iTLValuationService5;
                        this.L$2 = SpillingKt.nullOutSpilledVariable(iSharedWorkfileService4);
                        this.L$3 = SpillingKt.nullOutSpilledVariable(iTLValuationOfficeConfigService3);
                        this.L$4 = SpillingKt.nullOutSpilledVariable(iWorkfileValidationService5);
                        this.L$5 = SpillingKt.nullOutSpilledVariable(iTLValuationReportService4);
                        this.L$6 = SpillingKt.nullOutSpilledVariable(mandatoryFields5);
                        this.L$7 = SpillingKt.nullOutSpilledVariable(getValuationProfilesResponse4);
                        this.L$8 = SpillingKt.nullOutSpilledVariable(valuationResponse4);
                        this.L$9 = tLValuationClaimModel3;
                        this.L$10 = tLValuationDetailModel2;
                        this.L$11 = SpillingKt.nullOutSpilledVariable(updatedVehicleValuationRequest);
                        this.L$12 = SpillingKt.nullOutSpilledVariable(tLValuationRequestStatus3);
                        this.L$13 = SpillingKt.nullOutSpilledVariable(listEmptyList);
                        this.L$14 = listEmptyList;
                        this.L$15 = tLValuationVehicleOwnerModel;
                        this.L$16 = str;
                        this.L$17 = tLValuationRequestStatus3;
                        this.L$18 = standardDateString$default;
                        this.L$19 = vehicleValuedDate;
                        this.I$0 = i2;
                        this.J$0 = workfileId;
                        i5 = i4;
                        this.I$1 = i5;
                        localDateTime2 = vehicleValuedDate;
                        this.label = 7;
                        objCreateInstance3 = tLValuationConditionCategoryModelFactory15.createInstance(value2, value17, false, z2, this);
                        obj3 = obj2;
                        if (objCreateInstance3 == obj3) {
                            return obj3;
                        }
                        ITLValuationService iTLValuationService1117 = iTLValuationService5;
                        tLValuationVehicleOwnerModel2 = tLValuationVehicleOwnerModel;
                        iTLValuationService6 = iTLValuationService1117;
                        iTLValuationReportService5 = iTLValuationReportService4;
                        obj = objCreateInstance3;
                        tLValuationRequestStatus4 = tLValuationRequestStatus3;
                        tLValuationDetailModel3 = tLValuationDetailModel2;
                        iTLValuationOfficeConfigService4 = iTLValuationOfficeConfigService3;
                        i6 = i2;
                        tLValuationRequestStatus5 = tLValuationRequestStatus4;
                        tLValuationClaimModel4 = tLValuationClaimModel3;
                        j = workfileId;
                        localDateTime3 = localDateTime2;
                        list = listEmptyList;
                        tLValuationConditionCategoryModel = (TLValuationConditionCategoryModel) obj;
                        obj4 = obj3;
                        TLValuationRefurbishmentsModelFactory tLValuationRefurbishmentsModelFactory15 = new TLValuationRefurbishmentsModelFactory(iTLValuationService6);
                        if (i6 != 0) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        ITLValuationService iTLValuationService1118 = iTLValuationService6;
                        vehicle3 = this.$workfileModel.getVehicle();
                        if (vehicle3 != null) {
                            typeCode = vehicle3.getTypeCode();
                        } else {
                            typeCode = null;
                        }
                        this.L$0 = SpillingKt.nullOutSpilledVariable(sharedAppViewModel5);
                        this.L$1 = SpillingKt.nullOutSpilledVariable(iTLValuationService1118);
                        this.L$2 = SpillingKt.nullOutSpilledVariable(iSharedWorkfileService4);
                        this.L$3 = SpillingKt.nullOutSpilledVariable(iTLValuationOfficeConfigService4);
                        this.L$4 = SpillingKt.nullOutSpilledVariable(iWorkfileValidationService5);
                        this.L$5 = SpillingKt.nullOutSpilledVariable(iTLValuationReportService5);
                        this.L$6 = SpillingKt.nullOutSpilledVariable(mandatoryFields5);
                        this.L$7 = SpillingKt.nullOutSpilledVariable(getValuationProfilesResponse4);
                        this.L$8 = SpillingKt.nullOutSpilledVariable(valuationResponse4);
                        this.L$9 = tLValuationClaimModel4;
                        this.L$10 = tLValuationDetailModel3;
                        this.L$11 = SpillingKt.nullOutSpilledVariable(updatedVehicleValuationRequest);
                        this.L$12 = SpillingKt.nullOutSpilledVariable(tLValuationRequestStatus4);
                        this.L$13 = SpillingKt.nullOutSpilledVariable(list);
                        this.L$14 = listEmptyList;
                        this.L$15 = tLValuationVehicleOwnerModel2;
                        this.L$16 = str;
                        this.L$17 = tLValuationRequestStatus5;
                        this.L$18 = standardDateString$default;
                        this.L$19 = localDateTime3;
                        this.L$20 = tLValuationConditionCategoryModel;
                        this.I$0 = i6;
                        this.J$0 = j;
                        this.I$1 = i5;
                        this.label = 8;
                        objCreateInstance4 = tLValuationRefurbishmentsModelFactory15.createInstance(z3, typeCode, this);
                        if (objCreateInstance4 == obj4) {
                            return obj4;
                        }
                        tLValuationDetailModel4 = tLValuationDetailModel3;
                        tLValuationClaimModel5 = tLValuationClaimModel4;
                        tLValuationConditionCategoryModel2 = tLValuationConditionCategoryModel;
                        str3 = str;
                        j2 = j;
                        localDateTime4 = localDateTime3;
                        tLValuationRequestStatus6 = tLValuationRequestStatus5;
                        str4 = standardDateString$default;
                        tLValuationVehicleOwnerModel3 = tLValuationVehicleOwnerModel2;
                        i7 = i5;
                        list2 = listEmptyList;
                        TLValuationRefurbishmentsModel tLValuationRefurbishmentsModel15 = (TLValuationRefurbishmentsModel) objCreateInstance4;
                        if (i7 != 0) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        return new TLValuationRequestModel(j2, list2, tLValuationVehicleOwnerModel3, str3, tLValuationRequestStatus6, localDateTime4, str4, z4, false, tLValuationClaimModel5, tLValuationDetailModel4, tLValuationConditionCategoryModel2, tLValuationRefurbishmentsModel15, 256, (DefaultConstructorMarker) null);
                    }
                    obj2 = coroutine_suspended;
                    i4 = i3;
                    iSharedWorkfileService4 = iSharedWorkfileService3;
                    str2 = "-";
                    localDateTime = null;
                    standardDateString$default = str2;
                    if (updatedVehicleValuationRequest != null) {
                        vehicleValuedDate = updatedVehicleValuationRequest.getVehicleValuedDate();
                    } else {
                        vehicleValuedDate = localDateTime;
                    }
                    TLValuationConditionCategoryModelFactory tLValuationConditionCategoryModelFactory16 = new TLValuationConditionCategoryModelFactory(iTLValuationService5, iTLValuationOfficeConfigService3, this.$workfileModel);
                    selectedItem = tLValuationDetailModel2.getValuationUserId().getSelectedItem();
                    if (selectedItem != null) {
                        value2 = selectedItem.getValue();
                    } else {
                        value2 = null;
                    }
                    String value18 = tLValuationDetailModel2.getZipWhereGaraged().getValue();
                    if (i2 != 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    this.L$0 = SpillingKt.nullOutSpilledVariable(sharedAppViewModel5);
                    this.L$1 = iTLValuationService5;
                    this.L$2 = SpillingKt.nullOutSpilledVariable(iSharedWorkfileService4);
                    this.L$3 = SpillingKt.nullOutSpilledVariable(iTLValuationOfficeConfigService3);
                    this.L$4 = SpillingKt.nullOutSpilledVariable(iWorkfileValidationService5);
                    this.L$5 = SpillingKt.nullOutSpilledVariable(iTLValuationReportService4);
                    this.L$6 = SpillingKt.nullOutSpilledVariable(mandatoryFields5);
                    this.L$7 = SpillingKt.nullOutSpilledVariable(getValuationProfilesResponse4);
                    this.L$8 = SpillingKt.nullOutSpilledVariable(valuationResponse4);
                    this.L$9 = tLValuationClaimModel3;
                    this.L$10 = tLValuationDetailModel2;
                    this.L$11 = SpillingKt.nullOutSpilledVariable(updatedVehicleValuationRequest);
                    this.L$12 = SpillingKt.nullOutSpilledVariable(tLValuationRequestStatus3);
                    this.L$13 = SpillingKt.nullOutSpilledVariable(listEmptyList);
                    this.L$14 = listEmptyList;
                    this.L$15 = tLValuationVehicleOwnerModel;
                    this.L$16 = str;
                    this.L$17 = tLValuationRequestStatus3;
                    this.L$18 = standardDateString$default;
                    this.L$19 = vehicleValuedDate;
                    this.I$0 = i2;
                    this.J$0 = workfileId;
                    i5 = i4;
                    this.I$1 = i5;
                    localDateTime2 = vehicleValuedDate;
                    this.label = 7;
                    objCreateInstance3 = tLValuationConditionCategoryModelFactory16.createInstance(value2, value18, false, z2, this);
                    obj3 = obj2;
                    if (objCreateInstance3 == obj3) {
                        return obj3;
                    }
                    ITLValuationService iTLValuationService1119 = iTLValuationService5;
                    tLValuationVehicleOwnerModel2 = tLValuationVehicleOwnerModel;
                    iTLValuationService6 = iTLValuationService1119;
                    iTLValuationReportService5 = iTLValuationReportService4;
                    obj = objCreateInstance3;
                    tLValuationRequestStatus4 = tLValuationRequestStatus3;
                    tLValuationDetailModel3 = tLValuationDetailModel2;
                    iTLValuationOfficeConfigService4 = iTLValuationOfficeConfigService3;
                    i6 = i2;
                    tLValuationRequestStatus5 = tLValuationRequestStatus4;
                    tLValuationClaimModel4 = tLValuationClaimModel3;
                    j = workfileId;
                    localDateTime3 = localDateTime2;
                    list = listEmptyList;
                    tLValuationConditionCategoryModel = (TLValuationConditionCategoryModel) obj;
                    obj4 = obj3;
                    TLValuationRefurbishmentsModelFactory tLValuationRefurbishmentsModelFactory16 = new TLValuationRefurbishmentsModelFactory(iTLValuationService6);
                    if (i6 != 0) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    ITLValuationService iTLValuationService11110 = iTLValuationService6;
                    vehicle3 = this.$workfileModel.getVehicle();
                    if (vehicle3 != null) {
                        typeCode = vehicle3.getTypeCode();
                    } else {
                        typeCode = null;
                    }
                    this.L$0 = SpillingKt.nullOutSpilledVariable(sharedAppViewModel5);
                    this.L$1 = SpillingKt.nullOutSpilledVariable(iTLValuationService11110);
                    this.L$2 = SpillingKt.nullOutSpilledVariable(iSharedWorkfileService4);
                    this.L$3 = SpillingKt.nullOutSpilledVariable(iTLValuationOfficeConfigService4);
                    this.L$4 = SpillingKt.nullOutSpilledVariable(iWorkfileValidationService5);
                    this.L$5 = SpillingKt.nullOutSpilledVariable(iTLValuationReportService5);
                    this.L$6 = SpillingKt.nullOutSpilledVariable(mandatoryFields5);
                    this.L$7 = SpillingKt.nullOutSpilledVariable(getValuationProfilesResponse4);
                    this.L$8 = SpillingKt.nullOutSpilledVariable(valuationResponse4);
                    this.L$9 = tLValuationClaimModel4;
                    this.L$10 = tLValuationDetailModel3;
                    this.L$11 = SpillingKt.nullOutSpilledVariable(updatedVehicleValuationRequest);
                    this.L$12 = SpillingKt.nullOutSpilledVariable(tLValuationRequestStatus4);
                    this.L$13 = SpillingKt.nullOutSpilledVariable(list);
                    this.L$14 = listEmptyList;
                    this.L$15 = tLValuationVehicleOwnerModel2;
                    this.L$16 = str;
                    this.L$17 = tLValuationRequestStatus5;
                    this.L$18 = standardDateString$default;
                    this.L$19 = localDateTime3;
                    this.L$20 = tLValuationConditionCategoryModel;
                    this.I$0 = i6;
                    this.J$0 = j;
                    this.I$1 = i5;
                    this.label = 8;
                    objCreateInstance4 = tLValuationRefurbishmentsModelFactory16.createInstance(z3, typeCode, this);
                    if (objCreateInstance4 == obj4) {
                        return obj4;
                    }
                    tLValuationDetailModel4 = tLValuationDetailModel3;
                    tLValuationClaimModel5 = tLValuationClaimModel4;
                    tLValuationConditionCategoryModel2 = tLValuationConditionCategoryModel;
                    str3 = str;
                    j2 = j;
                    localDateTime4 = localDateTime3;
                    tLValuationRequestStatus6 = tLValuationRequestStatus5;
                    str4 = standardDateString$default;
                    tLValuationVehicleOwnerModel3 = tLValuationVehicleOwnerModel2;
                    i7 = i5;
                    list2 = listEmptyList;
                    TLValuationRefurbishmentsModel tLValuationRefurbishmentsModel16 = (TLValuationRefurbishmentsModel) objCreateInstance4;
                    if (i7 != 0) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    return new TLValuationRequestModel(j2, list2, tLValuationVehicleOwnerModel3, str3, tLValuationRequestStatus6, localDateTime4, str4, z4, false, tLValuationClaimModel5, tLValuationDetailModel4, tLValuationConditionCategoryModel2, tLValuationRefurbishmentsModel16, 256, (DefaultConstructorMarker) null);
                case 7:
                    int i16 = this.I$1;
                    j = this.J$0;
                    int i17 = this.I$0;
                    localDateTime3 = (LocalDateTime) this.L$19;
                    String str5 = (String) this.L$18;
                    tLValuationRequestStatus5 = (TLValuationRequestStatus) this.L$17;
                    String str6 = (String) this.L$16;
                    tLValuationVehicleOwnerModel2 = (TLValuationVehicleOwnerModel) this.L$15;
                    List list3 = (List) this.L$14;
                    List list4 = (List) this.L$13;
                    TLValuationRequestStatus tLValuationRequestStatus7 = (TLValuationRequestStatus) this.L$12;
                    VehicleValuationRequest vehicleValuationRequest5 = (VehicleValuationRequest) this.L$11;
                    TLValuationDetailModel tLValuationDetailModel13 = (TLValuationDetailModel) this.L$10;
                    TLValuationClaimModel tLValuationClaimModel7 = (TLValuationClaimModel) this.L$9;
                    ValuationResponse valuationResponse6 = (ValuationResponse) this.L$8;
                    GetValuationProfilesResponse getValuationProfilesResponse9 = (GetValuationProfilesResponse) this.L$7;
                    MandatoryFields mandatoryFields10 = (MandatoryFields) this.L$6;
                    ITLValuationReportService iTLValuationReportService15 = (ITLValuationReportService) this.L$5;
                    IWorkfileValidationService iWorkfileValidationService11 = (IWorkfileValidationService) this.L$4;
                    iTLValuationOfficeConfigService4 = (ITLValuationOfficeConfigService) this.L$3;
                    ISharedWorkfileService iSharedWorkfileService9 = (ISharedWorkfileService) this.L$2;
                    ITLValuationService iTLValuationService22 = (ITLValuationService) this.L$1;
                    SharedAppViewModel sharedAppViewModel10 = (SharedAppViewModel) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    obj3 = coroutine_suspended;
                    tLValuationDetailModel3 = tLValuationDetailModel13;
                    str = str6;
                    standardDateString$default = str5;
                    valuationResponse4 = valuationResponse6;
                    mandatoryFields5 = mandatoryFields10;
                    list = list4;
                    iTLValuationReportService5 = iTLValuationReportService15;
                    iWorkfileValidationService5 = iWorkfileValidationService11;
                    iSharedWorkfileService4 = iSharedWorkfileService9;
                    tLValuationRequestStatus4 = tLValuationRequestStatus7;
                    listEmptyList = list3;
                    i5 = i16;
                    i6 = i17;
                    updatedVehicleValuationRequest = vehicleValuationRequest5;
                    tLValuationClaimModel4 = tLValuationClaimModel7;
                    getValuationProfilesResponse4 = getValuationProfilesResponse9;
                    sharedAppViewModel5 = sharedAppViewModel10;
                    iTLValuationService6 = iTLValuationService22;
                    tLValuationConditionCategoryModel = (TLValuationConditionCategoryModel) obj;
                    obj4 = obj3;
                    TLValuationRefurbishmentsModelFactory tLValuationRefurbishmentsModelFactory17 = new TLValuationRefurbishmentsModelFactory(iTLValuationService6);
                    if (i6 != 0) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    ITLValuationService iTLValuationService11111 = iTLValuationService6;
                    vehicle3 = this.$workfileModel.getVehicle();
                    if (vehicle3 != null) {
                        typeCode = vehicle3.getTypeCode();
                    } else {
                        typeCode = null;
                    }
                    this.L$0 = SpillingKt.nullOutSpilledVariable(sharedAppViewModel5);
                    this.L$1 = SpillingKt.nullOutSpilledVariable(iTLValuationService11111);
                    this.L$2 = SpillingKt.nullOutSpilledVariable(iSharedWorkfileService4);
                    this.L$3 = SpillingKt.nullOutSpilledVariable(iTLValuationOfficeConfigService4);
                    this.L$4 = SpillingKt.nullOutSpilledVariable(iWorkfileValidationService5);
                    this.L$5 = SpillingKt.nullOutSpilledVariable(iTLValuationReportService5);
                    this.L$6 = SpillingKt.nullOutSpilledVariable(mandatoryFields5);
                    this.L$7 = SpillingKt.nullOutSpilledVariable(getValuationProfilesResponse4);
                    this.L$8 = SpillingKt.nullOutSpilledVariable(valuationResponse4);
                    this.L$9 = tLValuationClaimModel4;
                    this.L$10 = tLValuationDetailModel3;
                    this.L$11 = SpillingKt.nullOutSpilledVariable(updatedVehicleValuationRequest);
                    this.L$12 = SpillingKt.nullOutSpilledVariable(tLValuationRequestStatus4);
                    this.L$13 = SpillingKt.nullOutSpilledVariable(list);
                    this.L$14 = listEmptyList;
                    this.L$15 = tLValuationVehicleOwnerModel2;
                    this.L$16 = str;
                    this.L$17 = tLValuationRequestStatus5;
                    this.L$18 = standardDateString$default;
                    this.L$19 = localDateTime3;
                    this.L$20 = tLValuationConditionCategoryModel;
                    this.I$0 = i6;
                    this.J$0 = j;
                    this.I$1 = i5;
                    this.label = 8;
                    objCreateInstance4 = tLValuationRefurbishmentsModelFactory17.createInstance(z3, typeCode, this);
                    if (objCreateInstance4 == obj4) {
                        return obj4;
                    }
                    tLValuationDetailModel4 = tLValuationDetailModel3;
                    tLValuationClaimModel5 = tLValuationClaimModel4;
                    tLValuationConditionCategoryModel2 = tLValuationConditionCategoryModel;
                    str3 = str;
                    j2 = j;
                    localDateTime4 = localDateTime3;
                    tLValuationRequestStatus6 = tLValuationRequestStatus5;
                    str4 = standardDateString$default;
                    tLValuationVehicleOwnerModel3 = tLValuationVehicleOwnerModel2;
                    i7 = i5;
                    list2 = listEmptyList;
                    TLValuationRefurbishmentsModel tLValuationRefurbishmentsModel17 = (TLValuationRefurbishmentsModel) objCreateInstance4;
                    if (i7 != 0) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    return new TLValuationRequestModel(j2, list2, tLValuationVehicleOwnerModel3, str3, tLValuationRequestStatus6, localDateTime4, str4, z4, false, tLValuationClaimModel5, tLValuationDetailModel4, tLValuationConditionCategoryModel2, tLValuationRefurbishmentsModel17, 256, (DefaultConstructorMarker) null);
                case 8:
                    i7 = this.I$1;
                    long j3 = this.J$0;
                    TLValuationConditionCategoryModel tLValuationConditionCategoryModel3 = (TLValuationConditionCategoryModel) this.L$20;
                    LocalDateTime localDateTime5 = (LocalDateTime) this.L$19;
                    String str7 = (String) this.L$18;
                    TLValuationRequestStatus tLValuationRequestStatus8 = (TLValuationRequestStatus) this.L$17;
                    String str8 = (String) this.L$16;
                    TLValuationVehicleOwnerModel tLValuationVehicleOwnerModel4 = (TLValuationVehicleOwnerModel) this.L$15;
                    List list5 = (List) this.L$14;
                    TLValuationDetailModel tLValuationDetailModel14 = (TLValuationDetailModel) this.L$10;
                    TLValuationClaimModel tLValuationClaimModel8 = (TLValuationClaimModel) this.L$9;
                    ResultKt.throwOnFailure(obj);
                    objCreateInstance4 = obj;
                    j2 = j3;
                    tLValuationConditionCategoryModel2 = tLValuationConditionCategoryModel3;
                    localDateTime4 = localDateTime5;
                    str4 = str7;
                    tLValuationRequestStatus6 = tLValuationRequestStatus8;
                    str3 = str8;
                    tLValuationVehicleOwnerModel3 = tLValuationVehicleOwnerModel4;
                    list2 = list5;
                    tLValuationDetailModel4 = tLValuationDetailModel14;
                    tLValuationClaimModel5 = tLValuationClaimModel8;
                    TLValuationRefurbishmentsModel tLValuationRefurbishmentsModel18 = (TLValuationRefurbishmentsModel) objCreateInstance4;
                    if (i7 != 0) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    return new TLValuationRequestModel(j2, list2, tLValuationVehicleOwnerModel3, str3, tLValuationRequestStatus6, localDateTime4, str4, z4, false, tLValuationClaimModel5, tLValuationDetailModel4, tLValuationConditionCategoryModel2, tLValuationRefurbishmentsModel18, 256, (DefaultConstructorMarker) null);
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    public final Object createInstance(SharedWorkfileModel sharedWorkfileModel, Continuation<? super TLValuationRequestModel> continuation) throws Exception {
        return BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass2(sharedWorkfileModel, this, null), continuation);
    }
}
