package com.cccis.cccone.domainObjects.rfcloud.authentication;

import com.cccis.cccone.domainObjects.rfcloud.repairFacility.RepairFacility;
import com.cccis.cccone.domainObjects.rfcloud.repairFacility.RepairFacility$$serializer;
import com.cccis.cccone.domainObjects.rfcloud.repairer.Repairer;
import com.cccis.cccone.domainObjects.rfcloud.repairer.Repairer$$serializer;
import com.cccis.cccone.xrfmobile.core.serialization.ISODateTimeWithOffsetSerializer;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.datetime.LocalDateTime;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.IntSerializer;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonBuilder;
import kotlinx.serialization.json.JsonKt;

/* JADX INFO: compiled from: AuthenticationResponse.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b?\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 k2\u00020\u0001:\u0002klB\u009b\u0002\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0005\u0012\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0005\u0012\b\b\u0002\u0010\u000b\u001a\u00020\b\u0012\b\b\u0002\u0010\f\u001a\u00020\b\u0012\b\b\u0002\u0010\r\u001a\u00020\b\u0012\b\b\u0002\u0010\u000e\u001a\u00020\n\u0012\b\b\u0002\u0010\u000f\u001a\u00020\n\u0012\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\b0\u0005\u0012\u0010\b\u0002\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0005\u0012\u0010\b\u0002\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0005\u0012\u0010\b\u0002\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0015\u0012\b\b\u0002\u0010\u0016\u001a\u00020\b\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0018\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\b\u0012\b\b\u0002\u0010\u001b\u001a\u00020\b\u0012\b\b\u0002\u0010\u001c\u001a\u00020\u001d\u0012\b\b\u0002\u0010\u001e\u001a\u00020\u001d\u0012\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b \u0010!B\u0097\u0002\b\u0010\u0012\u0006\u0010\"\u001a\u00020\n\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0005\u0012\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0005\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\b\u0012\b\u0010\r\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\u000e\u001a\u00020\n\u0012\u0006\u0010\u000f\u001a\u00020\n\u0012\u000e\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0005\u0012\u000e\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0005\u0012\u000e\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0005\u0012\u000e\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0005\u0012\u0006\u0010\u0014\u001a\u00020\u0015\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u001b\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\u001c\u001a\u00020\u001d\u0012\u0006\u0010\u001e\u001a\u00020\u001d\u0012\b\u0010\u001f\u001a\u0004\u0018\u00010\b\u0012\b\u0010#\u001a\u0004\u0018\u00010$¢\u0006\u0004\b \u0010%J%\u0010c\u001a\u00020d2\u0006\u0010e\u001a\u00020\u00002\u0006\u0010f\u001a\u00020g2\u0006\u0010h\u001a\u00020iH\u0001¢\u0006\u0002\bjR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R \u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R \u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b.\u0010+\"\u0004\b/\u0010-R \u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b0\u0010+\"\u0004\b1\u0010-R\u001a\u0010\u000b\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b2\u00103\"\u0004\b4\u00105R\u001a\u0010\f\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b6\u00103\"\u0004\b7\u00105R\u001a\u0010\r\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b8\u00103\"\u0004\b9\u00105R\u001a\u0010\u000e\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b:\u0010;\"\u0004\b<\u0010=R\u001a\u0010\u000f\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b>\u0010;\"\u0004\b?\u0010=R \u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\b0\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b@\u0010+\"\u0004\bA\u0010-R\"\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bB\u0010+\"\u0004\bC\u0010-R\"\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bD\u0010+\"\u0004\bE\u0010-R\"\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bF\u0010+\"\u0004\bG\u0010-R\u001a\u0010\u0014\u001a\u00020\u0015X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bH\u0010I\"\u0004\bJ\u0010KR\u001a\u0010\u0016\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bL\u00103\"\u0004\bM\u00105R&\u0010\u0017\u001a\u0004\u0018\u00010\u00188\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0000\u0012\u0004\bN\u0010O\u001a\u0004\bP\u0010Q\"\u0004\bR\u0010SR\u001e\u0010\u0019\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u0010\n\u0002\u0010X\u001a\u0004\bT\u0010U\"\u0004\bV\u0010WR\u001c\u0010\u001a\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bY\u00103\"\u0004\bZ\u00105R\u001a\u0010\u001b\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b[\u00103\"\u0004\b\\\u00105R\u001a\u0010\u001c\u001a\u00020\u001dX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010]\"\u0004\b^\u0010_R\u001a\u0010\u001e\u001a\u00020\u001dX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010]\"\u0004\b`\u0010_R\u001c\u0010\u001f\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\ba\u00103\"\u0004\bb\u00105¨\u0006m"}, d2 = {"Lcom/cccis/cccone/domainObjects/rfcloud/authentication/AuthenticationResponse;", "", "repairer", "Lcom/cccis/cccone/domainObjects/rfcloud/repairer/Repairer;", "repairFacilities", "", "Lcom/cccis/cccone/domainObjects/rfcloud/repairFacility/RepairFacility;", "featureCodes", "", "roleIDs", "", "firstName", "lastName", "displayName", "workerID", "payrollRepairFacilityID", "permissions", "permissionIDs", "techPermissionIDs", "featureIDs", "userID", "", "sessionKey", "createDateTime", "Lkotlinx/datetime/LocalDateTime;", "serverErrorSource", "serverErrorCode", "userName", "isTechnician", "", "isServiceWriter", "workerAttachmentGuid", "<init>", "(Lcom/cccis/cccone/domainObjects/rfcloud/repairer/Repairer;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IILjava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;JLjava/lang/String;Lkotlinx/datetime/LocalDateTime;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;ZZLjava/lang/String;)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILcom/cccis/cccone/domainObjects/rfcloud/repairer/Repairer;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IILjava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;JLjava/lang/String;Lkotlinx/datetime/LocalDateTime;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;ZZLjava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getRepairer", "()Lcom/cccis/cccone/domainObjects/rfcloud/repairer/Repairer;", "setRepairer", "(Lcom/cccis/cccone/domainObjects/rfcloud/repairer/Repairer;)V", "getRepairFacilities", "()Ljava/util/List;", "setRepairFacilities", "(Ljava/util/List;)V", "getFeatureCodes", "setFeatureCodes", "getRoleIDs", "setRoleIDs", "getFirstName", "()Ljava/lang/String;", "setFirstName", "(Ljava/lang/String;)V", "getLastName", "setLastName", "getDisplayName", "setDisplayName", "getWorkerID", "()I", "setWorkerID", "(I)V", "getPayrollRepairFacilityID", "setPayrollRepairFacilityID", "getPermissions", "setPermissions", "getPermissionIDs", "setPermissionIDs", "getTechPermissionIDs", "setTechPermissionIDs", "getFeatureIDs", "setFeatureIDs", "getUserID", "()J", "setUserID", "(J)V", "getSessionKey", "setSessionKey", "getCreateDateTime$annotations", "()V", "getCreateDateTime", "()Lkotlinx/datetime/LocalDateTime;", "setCreateDateTime", "(Lkotlinx/datetime/LocalDateTime;)V", "getServerErrorSource", "()Ljava/lang/Integer;", "setServerErrorSource", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getServerErrorCode", "setServerErrorCode", "getUserName", "setUserName", "()Z", "setTechnician", "(Z)V", "setServiceWriter", "getWorkerAttachmentGuid", "setWorkerAttachmentGuid", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$domainObjects", "Companion", "$serializer", "domainObjects"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Serializable
public final class AuthenticationResponse {
    private LocalDateTime createDateTime;
    private String displayName;
    private List<String> featureCodes;
    private List<Integer> featureIDs;
    private String firstName;
    private boolean isServiceWriter;
    private boolean isTechnician;
    private String lastName;
    private int payrollRepairFacilityID;
    private List<Integer> permissionIDs;
    private List<String> permissions;
    private List<RepairFacility> repairFacilities;
    private Repairer repairer;
    private List<Integer> roleIDs;
    private String serverErrorCode;
    private Integer serverErrorSource;
    private String sessionKey;
    private List<Integer> techPermissionIDs;
    private long userID;
    private String userName;
    private String workerAttachmentGuid;
    private int workerID;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Lazy<KSerializer<Object>>[] $childSerializers = {null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.domainObjects.rfcloud.authentication.AuthenticationResponse$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return AuthenticationResponse._childSerializers$_anonymous_();
        }
    }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.domainObjects.rfcloud.authentication.AuthenticationResponse$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return AuthenticationResponse._childSerializers$_anonymous_$0();
        }
    }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.domainObjects.rfcloud.authentication.AuthenticationResponse$$ExternalSyntheticLambda2
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return AuthenticationResponse._childSerializers$_anonymous_$1();
        }
    }), null, null, null, null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.domainObjects.rfcloud.authentication.AuthenticationResponse$$ExternalSyntheticLambda3
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return AuthenticationResponse._childSerializers$_anonymous_$2();
        }
    }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.domainObjects.rfcloud.authentication.AuthenticationResponse$$ExternalSyntheticLambda4
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return AuthenticationResponse._childSerializers$_anonymous_$3();
        }
    }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.domainObjects.rfcloud.authentication.AuthenticationResponse$$ExternalSyntheticLambda5
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return AuthenticationResponse._childSerializers$_anonymous_$4();
        }
    }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.domainObjects.rfcloud.authentication.AuthenticationResponse$$ExternalSyntheticLambda6
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return AuthenticationResponse._childSerializers$_anonymous_$5();
        }
    }), null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.domainObjects.rfcloud.authentication.AuthenticationResponse$$ExternalSyntheticLambda7
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return AuthenticationResponse._childSerializers$_anonymous_$6();
        }
    }), null, null, null, null, null, null};

    public AuthenticationResponse() {
        this((Repairer) null, (List) null, (List) null, (List) null, (String) null, (String) null, (String) null, 0, 0, (List) null, (List) null, (List) null, (List) null, 0L, (String) null, (LocalDateTime) null, (Integer) null, (String) null, (String) null, false, false, (String) null, 4194303, (DefaultConstructorMarker) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return new ArrayListSerializer(RepairFacility$$serializer.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$0() {
        return new ArrayListSerializer(StringSerializer.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$1() {
        return new ArrayListSerializer(IntSerializer.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$2() {
        return new ArrayListSerializer(StringSerializer.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$3() {
        return new ArrayListSerializer(IntSerializer.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$4() {
        return new ArrayListSerializer(IntSerializer.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$5() {
        return new ArrayListSerializer(IntSerializer.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$6() {
        return new ISODateTimeWithOffsetSerializer();
    }

    @Serializable(with = ISODateTimeWithOffsetSerializer.class)
    public static /* synthetic */ void getCreateDateTime$annotations() {
    }

    public /* synthetic */ AuthenticationResponse(int i, Repairer repairer, List list, List list2, List list3, String str, String str2, String str3, int i2, int i3, List list4, List list5, List list6, List list7, long j, String str4, LocalDateTime localDateTime, Integer num, String str5, String str6, boolean z, boolean z2, String str7, SerializationConstructorMarker serializationConstructorMarker) {
        this.repairer = (i & 1) == 0 ? new Repairer() : repairer;
        if ((i & 2) == 0) {
            this.repairFacilities = CollectionsKt.emptyList();
        } else {
            this.repairFacilities = list;
        }
        if ((i & 4) == 0) {
            this.featureCodes = CollectionsKt.emptyList();
        } else {
            this.featureCodes = list2;
        }
        if ((i & 8) == 0) {
            this.roleIDs = CollectionsKt.emptyList();
        } else {
            this.roleIDs = list3;
        }
        if ((i & 16) == 0) {
            this.firstName = "";
        } else {
            this.firstName = str;
        }
        if ((i & 32) == 0) {
            this.lastName = "";
        } else {
            this.lastName = str2;
        }
        if ((i & 64) == 0) {
            this.displayName = "";
        } else {
            this.displayName = str3;
        }
        if ((i & 128) == 0) {
            this.workerID = 0;
        } else {
            this.workerID = i2;
        }
        if ((i & 256) == 0) {
            this.payrollRepairFacilityID = 0;
        } else {
            this.payrollRepairFacilityID = i3;
        }
        if ((i & 512) == 0) {
            this.permissions = CollectionsKt.emptyList();
        } else {
            this.permissions = list4;
        }
        if ((i & 1024) == 0) {
            this.permissionIDs = null;
        } else {
            this.permissionIDs = list5;
        }
        if ((i & 2048) == 0) {
            this.techPermissionIDs = null;
        } else {
            this.techPermissionIDs = list6;
        }
        if ((i & 4096) == 0) {
            this.featureIDs = null;
        } else {
            this.featureIDs = list7;
        }
        this.userID = (i & 8192) == 0 ? 0L : j;
        if ((i & 16384) == 0) {
            this.sessionKey = "";
        } else {
            this.sessionKey = str4;
        }
        if ((32768 & i) == 0) {
            this.createDateTime = null;
        } else {
            this.createDateTime = localDateTime;
        }
        if ((65536 & i) == 0) {
            this.serverErrorSource = null;
        } else {
            this.serverErrorSource = num;
        }
        if ((131072 & i) == 0) {
            this.serverErrorCode = null;
        } else {
            this.serverErrorCode = str5;
        }
        if ((262144 & i) == 0) {
            this.userName = "";
        } else {
            this.userName = str6;
        }
        if ((524288 & i) == 0) {
            this.isTechnician = false;
        } else {
            this.isTechnician = z;
        }
        if ((1048576 & i) == 0) {
            this.isServiceWriter = false;
        } else {
            this.isServiceWriter = z2;
        }
        if ((i & 2097152) == 0) {
            this.workerAttachmentGuid = null;
        } else {
            this.workerAttachmentGuid = str7;
        }
    }

    public AuthenticationResponse(Repairer repairer, List<RepairFacility> repairFacilities, List<String> featureCodes, List<Integer> roleIDs, String firstName, String lastName, String displayName, int i, int i2, List<String> permissions, List<Integer> list, List<Integer> list2, List<Integer> list3, long j, String sessionKey, LocalDateTime localDateTime, Integer num, String str, String userName, boolean z, boolean z2, String str2) {
        Intrinsics.checkNotNullParameter(repairer, "repairer");
        Intrinsics.checkNotNullParameter(repairFacilities, "repairFacilities");
        Intrinsics.checkNotNullParameter(featureCodes, "featureCodes");
        Intrinsics.checkNotNullParameter(roleIDs, "roleIDs");
        Intrinsics.checkNotNullParameter(firstName, "firstName");
        Intrinsics.checkNotNullParameter(lastName, "lastName");
        Intrinsics.checkNotNullParameter(displayName, "displayName");
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        Intrinsics.checkNotNullParameter(sessionKey, "sessionKey");
        Intrinsics.checkNotNullParameter(userName, "userName");
        this.repairer = repairer;
        this.repairFacilities = repairFacilities;
        this.featureCodes = featureCodes;
        this.roleIDs = roleIDs;
        this.firstName = firstName;
        this.lastName = lastName;
        this.displayName = displayName;
        this.workerID = i;
        this.payrollRepairFacilityID = i2;
        this.permissions = permissions;
        this.permissionIDs = list;
        this.techPermissionIDs = list2;
        this.featureIDs = list3;
        this.userID = j;
        this.sessionKey = sessionKey;
        this.createDateTime = localDateTime;
        this.serverErrorSource = num;
        this.serverErrorCode = str;
        this.userName = userName;
        this.isTechnician = z;
        this.isServiceWriter = z2;
        this.workerAttachmentGuid = str2;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$domainObjects(AuthenticationResponse self, CompositeEncoder output, SerialDescriptor serialDesc) {
        Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
        if (output.shouldEncodeElementDefault(serialDesc, 0) || !Intrinsics.areEqual(self.repairer, new Repairer())) {
            output.encodeSerializableElement(serialDesc, 0, Repairer$$serializer.INSTANCE, self.repairer);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 1) || !Intrinsics.areEqual(self.repairFacilities, CollectionsKt.emptyList())) {
            output.encodeSerializableElement(serialDesc, 1, lazyArr[1].getValue(), self.repairFacilities);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 2) || !Intrinsics.areEqual(self.featureCodes, CollectionsKt.emptyList())) {
            output.encodeSerializableElement(serialDesc, 2, lazyArr[2].getValue(), self.featureCodes);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 3) || !Intrinsics.areEqual(self.roleIDs, CollectionsKt.emptyList())) {
            output.encodeSerializableElement(serialDesc, 3, lazyArr[3].getValue(), self.roleIDs);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 4) || !Intrinsics.areEqual(self.firstName, "")) {
            output.encodeStringElement(serialDesc, 4, self.firstName);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 5) || !Intrinsics.areEqual(self.lastName, "")) {
            output.encodeStringElement(serialDesc, 5, self.lastName);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 6) || !Intrinsics.areEqual(self.displayName, "")) {
            output.encodeStringElement(serialDesc, 6, self.displayName);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 7) || self.workerID != 0) {
            output.encodeIntElement(serialDesc, 7, self.workerID);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 8) || self.payrollRepairFacilityID != 0) {
            output.encodeIntElement(serialDesc, 8, self.payrollRepairFacilityID);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 9) || !Intrinsics.areEqual(self.permissions, CollectionsKt.emptyList())) {
            output.encodeSerializableElement(serialDesc, 9, lazyArr[9].getValue(), self.permissions);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 10) || self.permissionIDs != null) {
            output.encodeNullableSerializableElement(serialDesc, 10, lazyArr[10].getValue(), self.permissionIDs);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 11) || self.techPermissionIDs != null) {
            output.encodeNullableSerializableElement(serialDesc, 11, lazyArr[11].getValue(), self.techPermissionIDs);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 12) || self.featureIDs != null) {
            output.encodeNullableSerializableElement(serialDesc, 12, lazyArr[12].getValue(), self.featureIDs);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 13) || self.userID != 0) {
            output.encodeLongElement(serialDesc, 13, self.userID);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 14) || !Intrinsics.areEqual(self.sessionKey, "")) {
            output.encodeStringElement(serialDesc, 14, self.sessionKey);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 15) || self.createDateTime != null) {
            output.encodeNullableSerializableElement(serialDesc, 15, lazyArr[15].getValue(), self.createDateTime);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 16) || self.serverErrorSource != null) {
            output.encodeNullableSerializableElement(serialDesc, 16, IntSerializer.INSTANCE, self.serverErrorSource);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 17) || self.serverErrorCode != null) {
            output.encodeNullableSerializableElement(serialDesc, 17, StringSerializer.INSTANCE, self.serverErrorCode);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 18) || !Intrinsics.areEqual(self.userName, "")) {
            output.encodeStringElement(serialDesc, 18, self.userName);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 19) || self.isTechnician) {
            output.encodeBooleanElement(serialDesc, 19, self.isTechnician);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 20) || self.isServiceWriter) {
            output.encodeBooleanElement(serialDesc, 20, self.isServiceWriter);
        }
        if (!output.shouldEncodeElementDefault(serialDesc, 21) && self.workerAttachmentGuid == null) {
            return;
        }
        output.encodeNullableSerializableElement(serialDesc, 21, StringSerializer.INSTANCE, self.workerAttachmentGuid);
    }

    public /* synthetic */ AuthenticationResponse(Repairer repairer, List list, List list2, List list3, String str, String str2, String str3, int i, int i2, List list4, List list5, List list6, List list7, long j, String str4, LocalDateTime localDateTime, Integer num, String str5, String str6, boolean z, boolean z2, String str7, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? new Repairer() : repairer, (i3 & 2) != 0 ? CollectionsKt.emptyList() : list, (i3 & 4) != 0 ? CollectionsKt.emptyList() : list2, (i3 & 8) != 0 ? CollectionsKt.emptyList() : list3, (i3 & 16) != 0 ? "" : str, (i3 & 32) != 0 ? "" : str2, (i3 & 64) != 0 ? "" : str3, (i3 & 128) != 0 ? 0 : i, (i3 & 256) != 0 ? 0 : i2, (i3 & 512) != 0 ? CollectionsKt.emptyList() : list4, (i3 & 1024) != 0 ? null : list5, (i3 & 2048) != 0 ? null : list6, (i3 & 4096) != 0 ? null : list7, (i3 & 8192) != 0 ? 0L : j, (i3 & 16384) != 0 ? "" : str4, (i3 & 32768) != 0 ? null : localDateTime, (i3 & 65536) != 0 ? null : num, (i3 & 131072) != 0 ? null : str5, (i3 & 262144) == 0 ? str6 : "", (i3 & 524288) != 0 ? false : z, (i3 & 1048576) != 0 ? false : z2, (i3 & 2097152) != 0 ? null : str7);
    }

    public final Repairer getRepairer() {
        return this.repairer;
    }

    public final void setRepairer(Repairer repairer) {
        Intrinsics.checkNotNullParameter(repairer, "<set-?>");
        this.repairer = repairer;
    }

    public final List<RepairFacility> getRepairFacilities() {
        return this.repairFacilities;
    }

    public final void setRepairFacilities(List<RepairFacility> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.repairFacilities = list;
    }

    public final List<String> getFeatureCodes() {
        return this.featureCodes;
    }

    public final void setFeatureCodes(List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.featureCodes = list;
    }

    public final List<Integer> getRoleIDs() {
        return this.roleIDs;
    }

    public final void setRoleIDs(List<Integer> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.roleIDs = list;
    }

    public final String getFirstName() {
        return this.firstName;
    }

    public final void setFirstName(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.firstName = str;
    }

    public final String getLastName() {
        return this.lastName;
    }

    public final void setLastName(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.lastName = str;
    }

    public final String getDisplayName() {
        return this.displayName;
    }

    public final void setDisplayName(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.displayName = str;
    }

    public final int getWorkerID() {
        return this.workerID;
    }

    public final void setWorkerID(int i) {
        this.workerID = i;
    }

    public final int getPayrollRepairFacilityID() {
        return this.payrollRepairFacilityID;
    }

    public final void setPayrollRepairFacilityID(int i) {
        this.payrollRepairFacilityID = i;
    }

    public final List<String> getPermissions() {
        return this.permissions;
    }

    public final void setPermissions(List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.permissions = list;
    }

    public final List<Integer> getPermissionIDs() {
        return this.permissionIDs;
    }

    public final void setPermissionIDs(List<Integer> list) {
        this.permissionIDs = list;
    }

    public final List<Integer> getTechPermissionIDs() {
        return this.techPermissionIDs;
    }

    public final void setTechPermissionIDs(List<Integer> list) {
        this.techPermissionIDs = list;
    }

    public final List<Integer> getFeatureIDs() {
        return this.featureIDs;
    }

    public final void setFeatureIDs(List<Integer> list) {
        this.featureIDs = list;
    }

    public final long getUserID() {
        return this.userID;
    }

    public final void setUserID(long j) {
        this.userID = j;
    }

    public final String getSessionKey() {
        return this.sessionKey;
    }

    public final void setSessionKey(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.sessionKey = str;
    }

    public final LocalDateTime getCreateDateTime() {
        return this.createDateTime;
    }

    public final void setCreateDateTime(LocalDateTime localDateTime) {
        this.createDateTime = localDateTime;
    }

    public final Integer getServerErrorSource() {
        return this.serverErrorSource;
    }

    public final void setServerErrorSource(Integer num) {
        this.serverErrorSource = num;
    }

    public final String getServerErrorCode() {
        return this.serverErrorCode;
    }

    public final void setServerErrorCode(String str) {
        this.serverErrorCode = str;
    }

    public final String getUserName() {
        return this.userName;
    }

    public final void setUserName(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.userName = str;
    }

    /* JADX INFO: renamed from: isTechnician, reason: from getter */
    public final boolean getIsTechnician() {
        return this.isTechnician;
    }

    public final void setTechnician(boolean z) {
        this.isTechnician = z;
    }

    /* JADX INFO: renamed from: isServiceWriter, reason: from getter */
    public final boolean getIsServiceWriter() {
        return this.isServiceWriter;
    }

    public final void setServiceWriter(boolean z) {
        this.isServiceWriter = z;
    }

    public final String getWorkerAttachmentGuid() {
        return this.workerAttachmentGuid;
    }

    public final void setWorkerAttachmentGuid(String str) {
        this.workerAttachmentGuid = str;
    }

    /* JADX INFO: compiled from: AuthenticationResponse.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\t¨\u0006\n"}, d2 = {"Lcom/cccis/cccone/domainObjects/rfcloud/authentication/AuthenticationResponse$Companion;", "", "<init>", "()V", "fromJson", "Lcom/cccis/cccone/domainObjects/rfcloud/authentication/AuthenticationResponse;", "value", "", "serializer", "Lkotlinx/serialization/KSerializer;", "domainObjects"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final KSerializer<AuthenticationResponse> serializer() {
            return AuthenticationResponse$$serializer.INSTANCE;
        }

        public final AuthenticationResponse fromJson(String value) throws Exception {
            Intrinsics.checkNotNullParameter(value, "value");
            Json jsonJson$default = JsonKt.Json$default(null, new Function1() { // from class: com.cccis.cccone.domainObjects.rfcloud.authentication.AuthenticationResponse$Companion$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return AuthenticationResponse.Companion.fromJson$lambda$0((JsonBuilder) obj);
                }
            }, 1, null);
            jsonJson$default.getSerializersModule();
            return (AuthenticationResponse) jsonJson$default.decodeFromString(AuthenticationResponse.INSTANCE.serializer(), value);
        }

        static final Unit fromJson$lambda$0(JsonBuilder Json) {
            Intrinsics.checkNotNullParameter(Json, "$this$Json");
            Json.setIgnoreUnknownKeys(true);
            return Unit.INSTANCE;
        }
    }
}
