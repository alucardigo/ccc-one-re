package com.cccis.cccone.rfmobilex.tlvaluation.util;

import com.cccis.cccone.domainObjects.eaas.assignment.AssignmentType;
import com.cccis.cccone.domainObjects.rfcloud.claim.Claim;
import com.cccis.cccone.domainObjects.rfcloud.claim.InsuranceCompany;
import com.cccis.cccone.domainObjects.rfcloud.claim.WorkfileOrigin;
import com.cccis.cccone.domainObjects.rfcloud.repairOrder.CustomerVisitStageType;
import com.cccis.cccone.xrfmobile.common.SharedAppViewModel;
import com.cccis.cccone.xrfmobile.common.util.IPermissionsUtil;
import com.cccis.cccone.xrfmobile.core.tracing.Tracer;
import com.cccis.cccone.xrfmobile.core.tracing.TracerKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.koin.core.Koin;
import org.koin.core.component.KoinComponent;
import org.koin.core.component.KoinScopeComponent;
import org.koin.core.scope.Scope;

/* JADX INFO: compiled from: TLValuationUtil.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/cccis/cccone/rfmobilex/tlvaluation/util/TLValuationUtil;", "", "<init>", "()V", "Companion", "tlvaluation"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class TLValuationUtil {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: compiled from: TLValuationUtil.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005J\u0006\u0010\u0006\u001a\u00020\u0005J \u0010\u0007\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00052\b\u0010\t\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000b\u001a\u00020\f¨\u0006\r"}, d2 = {"Lcom/cccis/cccone/rfmobilex/tlvaluation/util/TLValuationUtil$Companion;", "Lorg/koin/core/component/KoinComponent;", "<init>", "()V", "isValuationFeatureAvailable", "", "isValuationPermissionGranted", "isValuationRequestAvailable", "isNativeWorkfile", "initialStage", "Lcom/cccis/cccone/domainObjects/rfcloud/repairOrder/CustomerVisitStageType;", "claim", "Lcom/cccis/cccone/domainObjects/rfcloud/claim/Claim;", "tlvaluation"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion implements KoinComponent {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @Override // org.koin.core.component.KoinComponent
        public /* bridge */ Koin getKoin() {
            return super.getKoin();
        }

        public final boolean isValuationFeatureAvailable() {
            Scope rootScope;
            Companion companion = this;
            if (companion instanceof KoinScopeComponent) {
                rootScope = ((KoinScopeComponent) companion).getScope();
            } else {
                rootScope = companion.getKoin().getScopeRegistry().getRootScope();
            }
            return ((IPermissionsUtil) rootScope.get(Reflection.getOrCreateKotlinClass(IPermissionsUtil.class), null, null)).hasTLValuationRequestFeatureCode();
        }

        public final boolean isValuationPermissionGranted() {
            Scope rootScope;
            Companion companion = this;
            if (companion instanceof KoinScopeComponent) {
                rootScope = ((KoinScopeComponent) companion).getScope();
            } else {
                rootScope = companion.getKoin().getScopeRegistry().getRootScope();
            }
            return !((SharedAppViewModel) rootScope.get(Reflection.getOrCreateKotlinClass(SharedAppViewModel.class), null, null)).getIsTech();
        }

        public final boolean isValuationRequestAvailable(boolean isNativeWorkfile, CustomerVisitStageType initialStage, Claim claim) {
            Intrinsics.checkNotNullParameter(claim, "claim");
            InsuranceCompany insuranceCompany = claim.getInsuranceCompany();
            String carrierCode = insuranceCompany != null ? insuranceCompany.getCarrierCode() : null;
            boolean z = carrierCode != null && carrierCode.length() != 0 && initialStage == CustomerVisitStageType.Assignment && claim.getAssignmentType() == AssignmentType.EXTERNAL && claim.getWorkfileOrigin() == WorkfileOrigin.External;
            boolean zIsValuationFeatureAvailable = isValuationFeatureAvailable();
            boolean zIsValuationPermissionGranted = isValuationPermissionGranted();
            boolean z2 = isNativeWorkfile && zIsValuationFeatureAvailable && zIsValuationPermissionGranted && z;
            Tracer tracerX = TracerKt.getTracerX();
            InsuranceCompany insuranceCompany2 = claim.getInsuranceCompany();
            String carrierCode2 = insuranceCompany2 != null ? insuranceCompany2.getCarrierCode() : null;
            tracerX.traceInfo("isValuationFeatureAvailable = " + zIsValuationFeatureAvailable + ", isValuationPermissionGranted = " + zIsValuationPermissionGranted + ", isNativeWorkfile = " + isNativeWorkfile + ", insuranceCompanyHasCarrierCode = " + (!(carrierCode2 == null || carrierCode2.length() == 0)) + ", initialStage = " + initialStage + ", assignmentType = " + claim.getAssignmentType() + ", workfileOrigin = " + claim.getWorkfileOrigin() + ", isAssignmentFromInsuranceCompany = " + z + ", isValuationRequestMenuAvailable = " + z2);
            return z2;
        }
    }
}
