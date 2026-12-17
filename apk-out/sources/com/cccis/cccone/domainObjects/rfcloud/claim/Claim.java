package com.cccis.cccone.domainObjects.rfcloud.claim;

import com.cccis.cccone.domainObjects.eaas.assignment.AssignmentType;
import com.cccis.cccone.domainObjects.rfcloud.repairOrder.RepairOrderPayerType;
import com.cccis.cccone.domainObjects.rfcloud.workfile.WorkfileContact;
import com.cccis.cccone.domainObjects.rfcloud.workfile.WorkfileContact$$serializer;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.DoubleSerializer;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;

/* JADX INFO: compiled from: Claim.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b:\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 d2\u00020\u0001:\u0002cdB\u008b\u0001\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0012\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0014\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0016¢\u0006\u0004\b\u0017\u0010\u0018B\u0089\u0001\b\u0010\u0012\u0006\u0010\u0019\u001a\u00020\u001a\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016\u0012\b\u0010\u001b\u001a\u0004\u0018\u00010\u001c¢\u0006\u0004\b\u0017\u0010\u001dJ\u000b\u0010I\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010J\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010K\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010L\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010M\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u000b\u0010N\u001a\u0004\u0018\u00010\rHÆ\u0003J\u0010\u0010O\u001a\u0004\u0018\u00010\u000fHÆ\u0003¢\u0006\u0002\u00107J\u0010\u0010P\u001a\u0004\u0018\u00010\u000fHÆ\u0003¢\u0006\u0002\u00107J\u000b\u0010Q\u001a\u0004\u0018\u00010\u0012HÆ\u0003J\u000b\u0010R\u001a\u0004\u0018\u00010\u0014HÆ\u0003J\u000b\u0010S\u001a\u0004\u0018\u00010\u0016HÆ\u0003J\u0092\u0001\u0010T\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00122\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00142\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0016HÆ\u0001¢\u0006\u0002\u0010UJ\u0014\u0010V\u001a\u00020W2\b\u0010X\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010Y\u001a\u00020\u001aHÖ\u0081\u0004J\n\u0010Z\u001a\u00020\u0003HÖ\u0081\u0004J%\u0010[\u001a\u00020\\2\u0006\u0010]\u001a\u00020\u00002\u0006\u0010^\u001a\u00020_2\u0006\u0010`\u001a\u00020aH\u0001¢\u0006\u0002\bbR\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\u001c\u0010\b\u001a\u0004\u0018\u00010\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R\u001c\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R\u001c\u0010\f\u001a\u0004\u0018\u00010\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b2\u00103\"\u0004\b4\u00105R\u001e\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0086\u000e¢\u0006\u0010\n\u0002\u0010:\u001a\u0004\b6\u00107\"\u0004\b8\u00109R\u001e\u0010\u0010\u001a\u0004\u0018\u00010\u000fX\u0086\u000e¢\u0006\u0010\n\u0002\u0010:\u001a\u0004\b;\u00107\"\u0004\b<\u00109R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b=\u0010>\"\u0004\b?\u0010@R\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bA\u0010B\"\u0004\bC\u0010DR\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bE\u0010F\"\u0004\bG\u0010H¨\u0006e"}, d2 = {"Lcom/cccis/cccone/domainObjects/rfcloud/claim/Claim;", "", "claimNumber", "", "claimTypeId", "Lcom/cccis/cccone/domainObjects/rfcloud/claim/ClaimType;", "insuranceCompany", "Lcom/cccis/cccone/domainObjects/rfcloud/claim/InsuranceCompany;", "payer", "Lcom/cccis/cccone/domainObjects/rfcloud/repairOrder/RepairOrderPayerType;", "adjuster", "Lcom/cccis/cccone/domainObjects/rfcloud/workfile/WorkfileContact;", "deductibleType", "Lcom/cccis/cccone/domainObjects/rfcloud/claim/InsuranceDeductibleType;", "deductibleAmount", "", "deductiblePercent", "loss", "Lcom/cccis/cccone/domainObjects/rfcloud/claim/WorkfileInsuranceLoss;", "assignmentType", "Lcom/cccis/cccone/domainObjects/eaas/assignment/AssignmentType;", "workfileOrigin", "Lcom/cccis/cccone/domainObjects/rfcloud/claim/WorkfileOrigin;", "<init>", "(Ljava/lang/String;Lcom/cccis/cccone/domainObjects/rfcloud/claim/ClaimType;Lcom/cccis/cccone/domainObjects/rfcloud/claim/InsuranceCompany;Lcom/cccis/cccone/domainObjects/rfcloud/repairOrder/RepairOrderPayerType;Lcom/cccis/cccone/domainObjects/rfcloud/workfile/WorkfileContact;Lcom/cccis/cccone/domainObjects/rfcloud/claim/InsuranceDeductibleType;Ljava/lang/Double;Ljava/lang/Double;Lcom/cccis/cccone/domainObjects/rfcloud/claim/WorkfileInsuranceLoss;Lcom/cccis/cccone/domainObjects/eaas/assignment/AssignmentType;Lcom/cccis/cccone/domainObjects/rfcloud/claim/WorkfileOrigin;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Lcom/cccis/cccone/domainObjects/rfcloud/claim/ClaimType;Lcom/cccis/cccone/domainObjects/rfcloud/claim/InsuranceCompany;Lcom/cccis/cccone/domainObjects/rfcloud/repairOrder/RepairOrderPayerType;Lcom/cccis/cccone/domainObjects/rfcloud/workfile/WorkfileContact;Lcom/cccis/cccone/domainObjects/rfcloud/claim/InsuranceDeductibleType;Ljava/lang/Double;Ljava/lang/Double;Lcom/cccis/cccone/domainObjects/rfcloud/claim/WorkfileInsuranceLoss;Lcom/cccis/cccone/domainObjects/eaas/assignment/AssignmentType;Lcom/cccis/cccone/domainObjects/rfcloud/claim/WorkfileOrigin;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getClaimNumber", "()Ljava/lang/String;", "setClaimNumber", "(Ljava/lang/String;)V", "getClaimTypeId", "()Lcom/cccis/cccone/domainObjects/rfcloud/claim/ClaimType;", "setClaimTypeId", "(Lcom/cccis/cccone/domainObjects/rfcloud/claim/ClaimType;)V", "getInsuranceCompany", "()Lcom/cccis/cccone/domainObjects/rfcloud/claim/InsuranceCompany;", "setInsuranceCompany", "(Lcom/cccis/cccone/domainObjects/rfcloud/claim/InsuranceCompany;)V", "getPayer", "()Lcom/cccis/cccone/domainObjects/rfcloud/repairOrder/RepairOrderPayerType;", "setPayer", "(Lcom/cccis/cccone/domainObjects/rfcloud/repairOrder/RepairOrderPayerType;)V", "getAdjuster", "()Lcom/cccis/cccone/domainObjects/rfcloud/workfile/WorkfileContact;", "setAdjuster", "(Lcom/cccis/cccone/domainObjects/rfcloud/workfile/WorkfileContact;)V", "getDeductibleType", "()Lcom/cccis/cccone/domainObjects/rfcloud/claim/InsuranceDeductibleType;", "setDeductibleType", "(Lcom/cccis/cccone/domainObjects/rfcloud/claim/InsuranceDeductibleType;)V", "getDeductibleAmount", "()Ljava/lang/Double;", "setDeductibleAmount", "(Ljava/lang/Double;)V", "Ljava/lang/Double;", "getDeductiblePercent", "setDeductiblePercent", "getLoss", "()Lcom/cccis/cccone/domainObjects/rfcloud/claim/WorkfileInsuranceLoss;", "setLoss", "(Lcom/cccis/cccone/domainObjects/rfcloud/claim/WorkfileInsuranceLoss;)V", "getAssignmentType", "()Lcom/cccis/cccone/domainObjects/eaas/assignment/AssignmentType;", "setAssignmentType", "(Lcom/cccis/cccone/domainObjects/eaas/assignment/AssignmentType;)V", "getWorkfileOrigin", "()Lcom/cccis/cccone/domainObjects/rfcloud/claim/WorkfileOrigin;", "setWorkfileOrigin", "(Lcom/cccis/cccone/domainObjects/rfcloud/claim/WorkfileOrigin;)V", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "copy", "(Ljava/lang/String;Lcom/cccis/cccone/domainObjects/rfcloud/claim/ClaimType;Lcom/cccis/cccone/domainObjects/rfcloud/claim/InsuranceCompany;Lcom/cccis/cccone/domainObjects/rfcloud/repairOrder/RepairOrderPayerType;Lcom/cccis/cccone/domainObjects/rfcloud/workfile/WorkfileContact;Lcom/cccis/cccone/domainObjects/rfcloud/claim/InsuranceDeductibleType;Ljava/lang/Double;Ljava/lang/Double;Lcom/cccis/cccone/domainObjects/rfcloud/claim/WorkfileInsuranceLoss;Lcom/cccis/cccone/domainObjects/eaas/assignment/AssignmentType;Lcom/cccis/cccone/domainObjects/rfcloud/claim/WorkfileOrigin;)Lcom/cccis/cccone/domainObjects/rfcloud/claim/Claim;", "equals", "", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$domainObjects", "$serializer", "Companion", "domainObjects"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Serializable
public final /* data */ class Claim {
    private WorkfileContact adjuster;
    private AssignmentType assignmentType;
    private String claimNumber;
    private ClaimType claimTypeId;
    private Double deductibleAmount;
    private Double deductiblePercent;
    private InsuranceDeductibleType deductibleType;
    private InsuranceCompany insuranceCompany;
    private WorkfileInsuranceLoss loss;
    private RepairOrderPayerType payer;
    private WorkfileOrigin workfileOrigin;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Lazy<KSerializer<Object>>[] $childSerializers = {null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.domainObjects.rfcloud.claim.Claim$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Claim._childSerializers$_anonymous_();
        }
    }), null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.domainObjects.rfcloud.claim.Claim$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Claim._childSerializers$_anonymous_$0();
        }
    }), null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.domainObjects.rfcloud.claim.Claim$$ExternalSyntheticLambda2
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Claim._childSerializers$_anonymous_$1();
        }
    }), null, null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.domainObjects.rfcloud.claim.Claim$$ExternalSyntheticLambda3
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Claim._childSerializers$_anonymous_$2();
        }
    }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.domainObjects.rfcloud.claim.Claim$$ExternalSyntheticLambda4
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Claim._childSerializers$_anonymous_$3();
        }
    })};

    public Claim() {
        this((String) null, (ClaimType) null, (InsuranceCompany) null, (RepairOrderPayerType) null, (WorkfileContact) null, (InsuranceDeductibleType) null, (Double) null, (Double) null, (WorkfileInsuranceLoss) null, (AssignmentType) null, (WorkfileOrigin) null, 2047, (DefaultConstructorMarker) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return ClaimType.INSTANCE.serializer();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$0() {
        return RepairOrderPayerType.INSTANCE.serializer();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$1() {
        return InsuranceDeductibleType.INSTANCE.serializer();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$2() {
        return AssignmentType.INSTANCE.serializer();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$3() {
        return WorkfileOrigin.INSTANCE.serializer();
    }

    public static /* synthetic */ Claim copy$default(Claim claim, String str, ClaimType claimType, InsuranceCompany insuranceCompany, RepairOrderPayerType repairOrderPayerType, WorkfileContact workfileContact, InsuranceDeductibleType insuranceDeductibleType, Double d, Double d2, WorkfileInsuranceLoss workfileInsuranceLoss, AssignmentType assignmentType, WorkfileOrigin workfileOrigin, int i, Object obj) {
        if ((i & 1) != 0) {
            str = claim.claimNumber;
        }
        if ((i & 2) != 0) {
            claimType = claim.claimTypeId;
        }
        if ((i & 4) != 0) {
            insuranceCompany = claim.insuranceCompany;
        }
        if ((i & 8) != 0) {
            repairOrderPayerType = claim.payer;
        }
        if ((i & 16) != 0) {
            workfileContact = claim.adjuster;
        }
        if ((i & 32) != 0) {
            insuranceDeductibleType = claim.deductibleType;
        }
        if ((i & 64) != 0) {
            d = claim.deductibleAmount;
        }
        if ((i & 128) != 0) {
            d2 = claim.deductiblePercent;
        }
        if ((i & 256) != 0) {
            workfileInsuranceLoss = claim.loss;
        }
        if ((i & 512) != 0) {
            assignmentType = claim.assignmentType;
        }
        if ((i & 1024) != 0) {
            workfileOrigin = claim.workfileOrigin;
        }
        AssignmentType assignmentType2 = assignmentType;
        WorkfileOrigin workfileOrigin2 = workfileOrigin;
        Double d3 = d2;
        WorkfileInsuranceLoss workfileInsuranceLoss2 = workfileInsuranceLoss;
        InsuranceDeductibleType insuranceDeductibleType2 = insuranceDeductibleType;
        Double d4 = d;
        WorkfileContact workfileContact2 = workfileContact;
        InsuranceCompany insuranceCompany2 = insuranceCompany;
        return claim.copy(str, claimType, insuranceCompany2, repairOrderPayerType, workfileContact2, insuranceDeductibleType2, d4, d3, workfileInsuranceLoss2, assignmentType2, workfileOrigin2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getClaimNumber() {
        return this.claimNumber;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final AssignmentType getAssignmentType() {
        return this.assignmentType;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final WorkfileOrigin getWorkfileOrigin() {
        return this.workfileOrigin;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final ClaimType getClaimTypeId() {
        return this.claimTypeId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final InsuranceCompany getInsuranceCompany() {
        return this.insuranceCompany;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final RepairOrderPayerType getPayer() {
        return this.payer;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final WorkfileContact getAdjuster() {
        return this.adjuster;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final InsuranceDeductibleType getDeductibleType() {
        return this.deductibleType;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Double getDeductibleAmount() {
        return this.deductibleAmount;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final Double getDeductiblePercent() {
        return this.deductiblePercent;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final WorkfileInsuranceLoss getLoss() {
        return this.loss;
    }

    public final Claim copy(String claimNumber, ClaimType claimTypeId, InsuranceCompany insuranceCompany, RepairOrderPayerType payer, WorkfileContact adjuster, InsuranceDeductibleType deductibleType, Double deductibleAmount, Double deductiblePercent, WorkfileInsuranceLoss loss, AssignmentType assignmentType, WorkfileOrigin workfileOrigin) {
        return new Claim(claimNumber, claimTypeId, insuranceCompany, payer, adjuster, deductibleType, deductibleAmount, deductiblePercent, loss, assignmentType, workfileOrigin);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Claim)) {
            return false;
        }
        Claim claim = (Claim) other;
        return Intrinsics.areEqual(this.claimNumber, claim.claimNumber) && this.claimTypeId == claim.claimTypeId && Intrinsics.areEqual(this.insuranceCompany, claim.insuranceCompany) && this.payer == claim.payer && Intrinsics.areEqual(this.adjuster, claim.adjuster) && this.deductibleType == claim.deductibleType && Intrinsics.areEqual((Object) this.deductibleAmount, (Object) claim.deductibleAmount) && Intrinsics.areEqual((Object) this.deductiblePercent, (Object) claim.deductiblePercent) && Intrinsics.areEqual(this.loss, claim.loss) && this.assignmentType == claim.assignmentType && this.workfileOrigin == claim.workfileOrigin;
    }

    public int hashCode() {
        String str = this.claimNumber;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        ClaimType claimType = this.claimTypeId;
        int iHashCode2 = (iHashCode + (claimType == null ? 0 : claimType.hashCode())) * 31;
        InsuranceCompany insuranceCompany = this.insuranceCompany;
        int iHashCode3 = (iHashCode2 + (insuranceCompany == null ? 0 : insuranceCompany.hashCode())) * 31;
        RepairOrderPayerType repairOrderPayerType = this.payer;
        int iHashCode4 = (iHashCode3 + (repairOrderPayerType == null ? 0 : repairOrderPayerType.hashCode())) * 31;
        WorkfileContact workfileContact = this.adjuster;
        int iHashCode5 = (iHashCode4 + (workfileContact == null ? 0 : workfileContact.hashCode())) * 31;
        InsuranceDeductibleType insuranceDeductibleType = this.deductibleType;
        int iHashCode6 = (iHashCode5 + (insuranceDeductibleType == null ? 0 : insuranceDeductibleType.hashCode())) * 31;
        Double d = this.deductibleAmount;
        int iHashCode7 = (iHashCode6 + (d == null ? 0 : d.hashCode())) * 31;
        Double d2 = this.deductiblePercent;
        int iHashCode8 = (iHashCode7 + (d2 == null ? 0 : d2.hashCode())) * 31;
        WorkfileInsuranceLoss workfileInsuranceLoss = this.loss;
        int iHashCode9 = (iHashCode8 + (workfileInsuranceLoss == null ? 0 : workfileInsuranceLoss.hashCode())) * 31;
        AssignmentType assignmentType = this.assignmentType;
        int iHashCode10 = (iHashCode9 + (assignmentType == null ? 0 : assignmentType.hashCode())) * 31;
        WorkfileOrigin workfileOrigin = this.workfileOrigin;
        return iHashCode10 + (workfileOrigin != null ? workfileOrigin.hashCode() : 0);
    }

    public String toString() {
        return "Claim(claimNumber=" + this.claimNumber + ", claimTypeId=" + this.claimTypeId + ", insuranceCompany=" + this.insuranceCompany + ", payer=" + this.payer + ", adjuster=" + this.adjuster + ", deductibleType=" + this.deductibleType + ", deductibleAmount=" + this.deductibleAmount + ", deductiblePercent=" + this.deductiblePercent + ", loss=" + this.loss + ", assignmentType=" + this.assignmentType + ", workfileOrigin=" + this.workfileOrigin + ")";
    }

    /* JADX INFO: compiled from: Claim.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/cccis/cccone/domainObjects/rfcloud/claim/Claim$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/cccis/cccone/domainObjects/rfcloud/claim/Claim;", "domainObjects"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final KSerializer<Claim> serializer() {
            return Claim$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ Claim(int i, String str, ClaimType claimType, InsuranceCompany insuranceCompany, RepairOrderPayerType repairOrderPayerType, WorkfileContact workfileContact, InsuranceDeductibleType insuranceDeductibleType, Double d, Double d2, WorkfileInsuranceLoss workfileInsuranceLoss, AssignmentType assignmentType, WorkfileOrigin workfileOrigin, SerializationConstructorMarker serializationConstructorMarker) {
        if ((i & 1) == 0) {
            this.claimNumber = null;
        } else {
            this.claimNumber = str;
        }
        if ((i & 2) == 0) {
            this.claimTypeId = null;
        } else {
            this.claimTypeId = claimType;
        }
        if ((i & 4) == 0) {
            this.insuranceCompany = null;
        } else {
            this.insuranceCompany = insuranceCompany;
        }
        if ((i & 8) == 0) {
            this.payer = null;
        } else {
            this.payer = repairOrderPayerType;
        }
        if ((i & 16) == 0) {
            this.adjuster = null;
        } else {
            this.adjuster = workfileContact;
        }
        if ((i & 32) == 0) {
            this.deductibleType = null;
        } else {
            this.deductibleType = insuranceDeductibleType;
        }
        if ((i & 64) == 0) {
            this.deductibleAmount = null;
        } else {
            this.deductibleAmount = d;
        }
        if ((i & 128) == 0) {
            this.deductiblePercent = null;
        } else {
            this.deductiblePercent = d2;
        }
        if ((i & 256) == 0) {
            this.loss = null;
        } else {
            this.loss = workfileInsuranceLoss;
        }
        if ((i & 512) == 0) {
            this.assignmentType = null;
        } else {
            this.assignmentType = assignmentType;
        }
        if ((i & 1024) == 0) {
            this.workfileOrigin = null;
        } else {
            this.workfileOrigin = workfileOrigin;
        }
    }

    public Claim(String str, ClaimType claimType, InsuranceCompany insuranceCompany, RepairOrderPayerType repairOrderPayerType, WorkfileContact workfileContact, InsuranceDeductibleType insuranceDeductibleType, Double d, Double d2, WorkfileInsuranceLoss workfileInsuranceLoss, AssignmentType assignmentType, WorkfileOrigin workfileOrigin) {
        this.claimNumber = str;
        this.claimTypeId = claimType;
        this.insuranceCompany = insuranceCompany;
        this.payer = repairOrderPayerType;
        this.adjuster = workfileContact;
        this.deductibleType = insuranceDeductibleType;
        this.deductibleAmount = d;
        this.deductiblePercent = d2;
        this.loss = workfileInsuranceLoss;
        this.assignmentType = assignmentType;
        this.workfileOrigin = workfileOrigin;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$domainObjects(Claim self, CompositeEncoder output, SerialDescriptor serialDesc) {
        Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
        if (output.shouldEncodeElementDefault(serialDesc, 0) || self.claimNumber != null) {
            output.encodeNullableSerializableElement(serialDesc, 0, StringSerializer.INSTANCE, self.claimNumber);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 1) || self.claimTypeId != null) {
            output.encodeNullableSerializableElement(serialDesc, 1, lazyArr[1].getValue(), self.claimTypeId);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 2) || self.insuranceCompany != null) {
            output.encodeNullableSerializableElement(serialDesc, 2, InsuranceCompany$$serializer.INSTANCE, self.insuranceCompany);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 3) || self.payer != null) {
            output.encodeNullableSerializableElement(serialDesc, 3, lazyArr[3].getValue(), self.payer);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 4) || self.adjuster != null) {
            output.encodeNullableSerializableElement(serialDesc, 4, WorkfileContact$$serializer.INSTANCE, self.adjuster);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 5) || self.deductibleType != null) {
            output.encodeNullableSerializableElement(serialDesc, 5, lazyArr[5].getValue(), self.deductibleType);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 6) || self.deductibleAmount != null) {
            output.encodeNullableSerializableElement(serialDesc, 6, DoubleSerializer.INSTANCE, self.deductibleAmount);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 7) || self.deductiblePercent != null) {
            output.encodeNullableSerializableElement(serialDesc, 7, DoubleSerializer.INSTANCE, self.deductiblePercent);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 8) || self.loss != null) {
            output.encodeNullableSerializableElement(serialDesc, 8, WorkfileInsuranceLoss$$serializer.INSTANCE, self.loss);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 9) || self.assignmentType != null) {
            output.encodeNullableSerializableElement(serialDesc, 9, lazyArr[9].getValue(), self.assignmentType);
        }
        if (!output.shouldEncodeElementDefault(serialDesc, 10) && self.workfileOrigin == null) {
            return;
        }
        output.encodeNullableSerializableElement(serialDesc, 10, lazyArr[10].getValue(), self.workfileOrigin);
    }

    public /* synthetic */ Claim(String str, ClaimType claimType, InsuranceCompany insuranceCompany, RepairOrderPayerType repairOrderPayerType, WorkfileContact workfileContact, InsuranceDeductibleType insuranceDeductibleType, Double d, Double d2, WorkfileInsuranceLoss workfileInsuranceLoss, AssignmentType assignmentType, WorkfileOrigin workfileOrigin, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : claimType, (i & 4) != 0 ? null : insuranceCompany, (i & 8) != 0 ? null : repairOrderPayerType, (i & 16) != 0 ? null : workfileContact, (i & 32) != 0 ? null : insuranceDeductibleType, (i & 64) != 0 ? null : d, (i & 128) != 0 ? null : d2, (i & 256) != 0 ? null : workfileInsuranceLoss, (i & 512) != 0 ? null : assignmentType, (i & 1024) != 0 ? null : workfileOrigin);
    }

    public final String getClaimNumber() {
        return this.claimNumber;
    }

    public final void setClaimNumber(String str) {
        this.claimNumber = str;
    }

    public final ClaimType getClaimTypeId() {
        return this.claimTypeId;
    }

    public final void setClaimTypeId(ClaimType claimType) {
        this.claimTypeId = claimType;
    }

    public final InsuranceCompany getInsuranceCompany() {
        return this.insuranceCompany;
    }

    public final void setInsuranceCompany(InsuranceCompany insuranceCompany) {
        this.insuranceCompany = insuranceCompany;
    }

    public final RepairOrderPayerType getPayer() {
        return this.payer;
    }

    public final void setPayer(RepairOrderPayerType repairOrderPayerType) {
        this.payer = repairOrderPayerType;
    }

    public final WorkfileContact getAdjuster() {
        return this.adjuster;
    }

    public final void setAdjuster(WorkfileContact workfileContact) {
        this.adjuster = workfileContact;
    }

    public final InsuranceDeductibleType getDeductibleType() {
        return this.deductibleType;
    }

    public final void setDeductibleType(InsuranceDeductibleType insuranceDeductibleType) {
        this.deductibleType = insuranceDeductibleType;
    }

    public final Double getDeductibleAmount() {
        return this.deductibleAmount;
    }

    public final void setDeductibleAmount(Double d) {
        this.deductibleAmount = d;
    }

    public final Double getDeductiblePercent() {
        return this.deductiblePercent;
    }

    public final void setDeductiblePercent(Double d) {
        this.deductiblePercent = d;
    }

    public final WorkfileInsuranceLoss getLoss() {
        return this.loss;
    }

    public final void setLoss(WorkfileInsuranceLoss workfileInsuranceLoss) {
        this.loss = workfileInsuranceLoss;
    }

    public final AssignmentType getAssignmentType() {
        return this.assignmentType;
    }

    public final void setAssignmentType(AssignmentType assignmentType) {
        this.assignmentType = assignmentType;
    }

    public final WorkfileOrigin getWorkfileOrigin() {
        return this.workfileOrigin;
    }

    public final void setWorkfileOrigin(WorkfileOrigin workfileOrigin) {
        this.workfileOrigin = workfileOrigin;
    }
}
