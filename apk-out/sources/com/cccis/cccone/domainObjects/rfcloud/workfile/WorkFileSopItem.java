package com.cccis.cccone.domainObjects.rfcloud.workfile;

import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.datetime.LocalDateTime;
import kotlinx.datetime.serializers.LocalDateTimeSerializer;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.IntSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;

/* JADX INFO: compiled from: WorkFileSopItem.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b>\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 m2\u00020\u0001:\u0002lmBå\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\n\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\u0006\u0010\u0012\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0016\u0012\u0006\u0010\u0017\u001a\u00020\u0018\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0018\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0018\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u001d\u001a\u00020\u001e\u0012\u000e\b\u0002\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020!0 ¢\u0006\u0004\b\"\u0010#Bï\u0001\b\u0010\u0012\u0006\u0010$\u001a\u00020\u0005\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\f\u001a\u0004\u0018\u00010\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011\u0012\u0006\u0010\u0012\u001a\u00020\u0005\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0015\u001a\u00020\u0016\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u0018\u0012\b\u0010\u001b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u001c\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u001d\u001a\u0004\u0018\u00010\u001e\u0012\u000e\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020!\u0018\u00010 \u0012\b\u0010%\u001a\u0004\u0018\u00010&¢\u0006\u0004\b\"\u0010'J\t\u0010H\u001a\u00020\u0003HÆ\u0003J\t\u0010I\u001a\u00020\u0005HÆ\u0003J\t\u0010J\u001a\u00020\u0005HÆ\u0003J\t\u0010K\u001a\u00020\u0005HÆ\u0003J\t\u0010L\u001a\u00020\u0003HÆ\u0003J\t\u0010M\u001a\u00020\nHÆ\u0003J\u000b\u0010N\u001a\u0004\u0018\u00010\nHÆ\u0003J\u000b\u0010O\u001a\u0004\u0018\u00010\nHÆ\u0003J\u000b\u0010P\u001a\u0004\u0018\u00010\nHÆ\u0003J\t\u0010Q\u001a\u00020\u000fHÆ\u0003J\t\u0010R\u001a\u00020\u0011HÆ\u0003J\t\u0010S\u001a\u00020\u0005HÆ\u0003J\u000b\u0010T\u001a\u0004\u0018\u00010\nHÆ\u0003J\u0010\u0010U\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010;J\t\u0010V\u001a\u00020\u0016HÆ\u0003J\t\u0010W\u001a\u00020\u0018HÆ\u0003J\u000b\u0010X\u001a\u0004\u0018\u00010\u0018HÆ\u0003J\u000b\u0010Y\u001a\u0004\u0018\u00010\u0018HÆ\u0003J\u000b\u0010Z\u001a\u0004\u0018\u00010\nHÆ\u0003J\u0010\u0010[\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010;J\t\u0010\\\u001a\u00020\u001eHÆ\u0003J\u000f\u0010]\u001a\b\u0012\u0004\u0012\u00020!0 HÆ\u0003J\u0082\u0002\u0010^\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u00112\b\b\u0002\u0010\u0012\u001a\u00020\u00052\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0015\u001a\u00020\u00162\b\b\u0002\u0010\u0017\u001a\u00020\u00182\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00182\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00182\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u001d\u001a\u00020\u001e2\u000e\b\u0002\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020!0 HÆ\u0001¢\u0006\u0002\u0010_J\u0014\u0010`\u001a\u00020\u00162\b\u0010a\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010b\u001a\u00020\u0005HÖ\u0081\u0004J\n\u0010c\u001a\u00020\nHÖ\u0081\u0004J%\u0010d\u001a\u00020e2\u0006\u0010f\u001a\u00020\u00002\u0006\u0010g\u001a\u00020h2\u0006\u0010i\u001a\u00020jH\u0001¢\u0006\u0002\bkR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b(\u0010)R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b*\u0010+R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b,\u0010+R\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b-\u0010+R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b.\u0010)R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b/\u00100R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b1\u00100R\u0013\u0010\f\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b2\u00100R\u0013\u0010\r\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b3\u00100R\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b4\u00105R\u0011\u0010\u0010\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b6\u00107R\u0011\u0010\u0012\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b8\u0010+R\u0013\u0010\u0013\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b9\u00100R\u0015\u0010\u0014\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010<\u001a\u0004\b:\u0010;R\u0011\u0010\u0015\u001a\u00020\u0016¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010=R\u0011\u0010\u0017\u001a\u00020\u0018¢\u0006\b\n\u0000\u001a\u0004\b>\u0010?R\u0013\u0010\u0019\u001a\u0004\u0018\u00010\u0018¢\u0006\b\n\u0000\u001a\u0004\b@\u0010?R\u0013\u0010\u001a\u001a\u0004\u0018\u00010\u0018¢\u0006\b\n\u0000\u001a\u0004\bA\u0010?R\u0013\u0010\u001b\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\bB\u00100R\u0015\u0010\u001c\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010<\u001a\u0004\bC\u0010;R\u0011\u0010\u001d\u001a\u00020\u001e¢\u0006\b\n\u0000\u001a\u0004\bD\u0010ER\u0017\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020!0 ¢\u0006\b\n\u0000\u001a\u0004\bF\u0010G¨\u0006n"}, d2 = {"Lcom/cccis/cccone/domainObjects/rfcloud/workfile/WorkFileSopItem;", "", "workfileID", "", "sopItemID", "", "sopID", "sopPhaseID", "repairOrderSopItemID", "sopItemName", "", "sopItemName2", "sopItemDescription", "sopItemDescription2", "sopItemType", "Lcom/cccis/cccone/domainObjects/rfcloud/workfile/SopItemType;", "sopItemStatus", "Lcom/cccis/cccone/domainObjects/rfcloud/workfile/WorkFileSopItemStatusType;", "sequence", "trainingUrl", "requiredRoleID", "isMandatory", "", "createdDateTime", "Lkotlinx/datetime/LocalDateTime;", "modifiedDateTime", "repairOrderSopItemCreatedDateTime", "createdByUserDisplayName", "createdByUserID", "sopItemTriggerType", "Lcom/cccis/cccone/domainObjects/rfcloud/workfile/SopItemTriggerType;", "historyItems", "", "Lcom/cccis/cccone/domainObjects/rfcloud/workfile/SopItemHistoryEntry;", "<init>", "(JIIIJLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/cccis/cccone/domainObjects/rfcloud/workfile/SopItemType;Lcom/cccis/cccone/domainObjects/rfcloud/workfile/WorkFileSopItemStatusType;ILjava/lang/String;Ljava/lang/Integer;ZLkotlinx/datetime/LocalDateTime;Lkotlinx/datetime/LocalDateTime;Lkotlinx/datetime/LocalDateTime;Ljava/lang/String;Ljava/lang/Integer;Lcom/cccis/cccone/domainObjects/rfcloud/workfile/SopItemTriggerType;Ljava/util/List;)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(IJIIIJLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/cccis/cccone/domainObjects/rfcloud/workfile/SopItemType;Lcom/cccis/cccone/domainObjects/rfcloud/workfile/WorkFileSopItemStatusType;ILjava/lang/String;Ljava/lang/Integer;ZLkotlinx/datetime/LocalDateTime;Lkotlinx/datetime/LocalDateTime;Lkotlinx/datetime/LocalDateTime;Ljava/lang/String;Ljava/lang/Integer;Lcom/cccis/cccone/domainObjects/rfcloud/workfile/SopItemTriggerType;Ljava/util/List;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getWorkfileID", "()J", "getSopItemID", "()I", "getSopID", "getSopPhaseID", "getRepairOrderSopItemID", "getSopItemName", "()Ljava/lang/String;", "getSopItemName2", "getSopItemDescription", "getSopItemDescription2", "getSopItemType", "()Lcom/cccis/cccone/domainObjects/rfcloud/workfile/SopItemType;", "getSopItemStatus", "()Lcom/cccis/cccone/domainObjects/rfcloud/workfile/WorkFileSopItemStatusType;", "getSequence", "getTrainingUrl", "getRequiredRoleID", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "()Z", "getCreatedDateTime", "()Lkotlinx/datetime/LocalDateTime;", "getModifiedDateTime", "getRepairOrderSopItemCreatedDateTime", "getCreatedByUserDisplayName", "getCreatedByUserID", "getSopItemTriggerType", "()Lcom/cccis/cccone/domainObjects/rfcloud/workfile/SopItemTriggerType;", "getHistoryItems", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "component22", "copy", "(JIIIJLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/cccis/cccone/domainObjects/rfcloud/workfile/SopItemType;Lcom/cccis/cccone/domainObjects/rfcloud/workfile/WorkFileSopItemStatusType;ILjava/lang/String;Ljava/lang/Integer;ZLkotlinx/datetime/LocalDateTime;Lkotlinx/datetime/LocalDateTime;Lkotlinx/datetime/LocalDateTime;Ljava/lang/String;Ljava/lang/Integer;Lcom/cccis/cccone/domainObjects/rfcloud/workfile/SopItemTriggerType;Ljava/util/List;)Lcom/cccis/cccone/domainObjects/rfcloud/workfile/WorkFileSopItem;", "equals", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$domainObjects", "$serializer", "Companion", "domainObjects"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Serializable
public final /* data */ class WorkFileSopItem {
    private final String createdByUserDisplayName;
    private final Integer createdByUserID;
    private final LocalDateTime createdDateTime;
    private final List<SopItemHistoryEntry> historyItems;
    private final boolean isMandatory;
    private final LocalDateTime modifiedDateTime;
    private final LocalDateTime repairOrderSopItemCreatedDateTime;
    private final long repairOrderSopItemID;
    private final Integer requiredRoleID;
    private final int sequence;
    private final int sopID;
    private final String sopItemDescription;
    private final String sopItemDescription2;
    private final int sopItemID;
    private final String sopItemName;
    private final String sopItemName2;
    private final WorkFileSopItemStatusType sopItemStatus;
    private final SopItemTriggerType sopItemTriggerType;
    private final SopItemType sopItemType;
    private final int sopPhaseID;
    private final String trainingUrl;
    private final long workfileID;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Lazy<KSerializer<Object>>[] $childSerializers = {null, null, null, null, null, null, null, null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.domainObjects.rfcloud.workfile.WorkFileSopItem$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return WorkFileSopItem._childSerializers$_anonymous_();
        }
    }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.domainObjects.rfcloud.workfile.WorkFileSopItem$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return WorkFileSopItem._childSerializers$_anonymous_$0();
        }
    }), null, null, null, null, null, null, null, null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.domainObjects.rfcloud.workfile.WorkFileSopItem$$ExternalSyntheticLambda2
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return WorkFileSopItem._childSerializers$_anonymous_$1();
        }
    }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.domainObjects.rfcloud.workfile.WorkFileSopItem$$ExternalSyntheticLambda3
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return WorkFileSopItem._childSerializers$_anonymous_$2();
        }
    })};

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return SopItemType.INSTANCE.serializer();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$0() {
        return WorkFileSopItemStatusType.INSTANCE.serializer();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$1() {
        return SopItemTriggerType.INSTANCE.serializer();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$2() {
        return new ArrayListSerializer(SopItemHistoryEntry$$serializer.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ WorkFileSopItem copy$default(WorkFileSopItem workFileSopItem, long j, int i, int i2, int i3, long j2, String str, String str2, String str3, String str4, SopItemType sopItemType, WorkFileSopItemStatusType workFileSopItemStatusType, int i4, String str5, Integer num, boolean z, LocalDateTime localDateTime, LocalDateTime localDateTime2, LocalDateTime localDateTime3, String str6, Integer num2, SopItemTriggerType sopItemTriggerType, List list, int i5, Object obj) {
        List list2;
        SopItemTriggerType sopItemTriggerType2;
        long j3 = (i5 & 1) != 0 ? workFileSopItem.workfileID : j;
        int i6 = (i5 & 2) != 0 ? workFileSopItem.sopItemID : i;
        int i7 = (i5 & 4) != 0 ? workFileSopItem.sopID : i2;
        int i8 = (i5 & 8) != 0 ? workFileSopItem.sopPhaseID : i3;
        long j4 = (i5 & 16) != 0 ? workFileSopItem.repairOrderSopItemID : j2;
        String str7 = (i5 & 32) != 0 ? workFileSopItem.sopItemName : str;
        String str8 = (i5 & 64) != 0 ? workFileSopItem.sopItemName2 : str2;
        String str9 = (i5 & 128) != 0 ? workFileSopItem.sopItemDescription : str3;
        String str10 = (i5 & 256) != 0 ? workFileSopItem.sopItemDescription2 : str4;
        SopItemType sopItemType2 = (i5 & 512) != 0 ? workFileSopItem.sopItemType : sopItemType;
        WorkFileSopItemStatusType workFileSopItemStatusType2 = (i5 & 1024) != 0 ? workFileSopItem.sopItemStatus : workFileSopItemStatusType;
        int i9 = (i5 & 2048) != 0 ? workFileSopItem.sequence : i4;
        long j5 = j3;
        String str11 = (i5 & 4096) != 0 ? workFileSopItem.trainingUrl : str5;
        Integer num3 = (i5 & 8192) != 0 ? workFileSopItem.requiredRoleID : num;
        String str12 = str11;
        boolean z2 = (i5 & 16384) != 0 ? workFileSopItem.isMandatory : z;
        LocalDateTime localDateTime4 = (i5 & 32768) != 0 ? workFileSopItem.createdDateTime : localDateTime;
        LocalDateTime localDateTime5 = (i5 & 65536) != 0 ? workFileSopItem.modifiedDateTime : localDateTime2;
        LocalDateTime localDateTime6 = (i5 & 131072) != 0 ? workFileSopItem.repairOrderSopItemCreatedDateTime : localDateTime3;
        String str13 = (i5 & 262144) != 0 ? workFileSopItem.createdByUserDisplayName : str6;
        Integer num4 = (i5 & 524288) != 0 ? workFileSopItem.createdByUserID : num2;
        SopItemTriggerType sopItemTriggerType3 = (i5 & 1048576) != 0 ? workFileSopItem.sopItemTriggerType : sopItemTriggerType;
        if ((i5 & 2097152) != 0) {
            sopItemTriggerType2 = sopItemTriggerType3;
            list2 = workFileSopItem.historyItems;
        } else {
            list2 = list;
            sopItemTriggerType2 = sopItemTriggerType3;
        }
        return workFileSopItem.copy(j5, i6, i7, i8, j4, str7, str8, str9, str10, sopItemType2, workFileSopItemStatusType2, i9, str12, num3, z2, localDateTime4, localDateTime5, localDateTime6, str13, num4, sopItemTriggerType2, list2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final long getWorkfileID() {
        return this.workfileID;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final SopItemType getSopItemType() {
        return this.sopItemType;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final WorkFileSopItemStatusType getSopItemStatus() {
        return this.sopItemStatus;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final int getSequence() {
        return this.sequence;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getTrainingUrl() {
        return this.trainingUrl;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final Integer getRequiredRoleID() {
        return this.requiredRoleID;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final boolean getIsMandatory() {
        return this.isMandatory;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final LocalDateTime getCreatedDateTime() {
        return this.createdDateTime;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final LocalDateTime getModifiedDateTime() {
        return this.modifiedDateTime;
    }

    /* JADX INFO: renamed from: component18, reason: from getter */
    public final LocalDateTime getRepairOrderSopItemCreatedDateTime() {
        return this.repairOrderSopItemCreatedDateTime;
    }

    /* JADX INFO: renamed from: component19, reason: from getter */
    public final String getCreatedByUserDisplayName() {
        return this.createdByUserDisplayName;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getSopItemID() {
        return this.sopItemID;
    }

    /* JADX INFO: renamed from: component20, reason: from getter */
    public final Integer getCreatedByUserID() {
        return this.createdByUserID;
    }

    /* JADX INFO: renamed from: component21, reason: from getter */
    public final SopItemTriggerType getSopItemTriggerType() {
        return this.sopItemTriggerType;
    }

    public final List<SopItemHistoryEntry> component22() {
        return this.historyItems;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getSopID() {
        return this.sopID;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getSopPhaseID() {
        return this.sopPhaseID;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final long getRepairOrderSopItemID() {
        return this.repairOrderSopItemID;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getSopItemName() {
        return this.sopItemName;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getSopItemName2() {
        return this.sopItemName2;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getSopItemDescription() {
        return this.sopItemDescription;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getSopItemDescription2() {
        return this.sopItemDescription2;
    }

    public final WorkFileSopItem copy(long workfileID, int sopItemID, int sopID, int sopPhaseID, long repairOrderSopItemID, String sopItemName, String sopItemName2, String sopItemDescription, String sopItemDescription2, SopItemType sopItemType, WorkFileSopItemStatusType sopItemStatus, int sequence, String trainingUrl, Integer requiredRoleID, boolean isMandatory, LocalDateTime createdDateTime, LocalDateTime modifiedDateTime, LocalDateTime repairOrderSopItemCreatedDateTime, String createdByUserDisplayName, Integer createdByUserID, SopItemTriggerType sopItemTriggerType, List<SopItemHistoryEntry> historyItems) {
        Intrinsics.checkNotNullParameter(sopItemName, "sopItemName");
        Intrinsics.checkNotNullParameter(sopItemType, "sopItemType");
        Intrinsics.checkNotNullParameter(sopItemStatus, "sopItemStatus");
        Intrinsics.checkNotNullParameter(createdDateTime, "createdDateTime");
        Intrinsics.checkNotNullParameter(sopItemTriggerType, "sopItemTriggerType");
        Intrinsics.checkNotNullParameter(historyItems, "historyItems");
        return new WorkFileSopItem(workfileID, sopItemID, sopID, sopPhaseID, repairOrderSopItemID, sopItemName, sopItemName2, sopItemDescription, sopItemDescription2, sopItemType, sopItemStatus, sequence, trainingUrl, requiredRoleID, isMandatory, createdDateTime, modifiedDateTime, repairOrderSopItemCreatedDateTime, createdByUserDisplayName, createdByUserID, sopItemTriggerType, historyItems);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WorkFileSopItem)) {
            return false;
        }
        WorkFileSopItem workFileSopItem = (WorkFileSopItem) other;
        return this.workfileID == workFileSopItem.workfileID && this.sopItemID == workFileSopItem.sopItemID && this.sopID == workFileSopItem.sopID && this.sopPhaseID == workFileSopItem.sopPhaseID && this.repairOrderSopItemID == workFileSopItem.repairOrderSopItemID && Intrinsics.areEqual(this.sopItemName, workFileSopItem.sopItemName) && Intrinsics.areEqual(this.sopItemName2, workFileSopItem.sopItemName2) && Intrinsics.areEqual(this.sopItemDescription, workFileSopItem.sopItemDescription) && Intrinsics.areEqual(this.sopItemDescription2, workFileSopItem.sopItemDescription2) && this.sopItemType == workFileSopItem.sopItemType && this.sopItemStatus == workFileSopItem.sopItemStatus && this.sequence == workFileSopItem.sequence && Intrinsics.areEqual(this.trainingUrl, workFileSopItem.trainingUrl) && Intrinsics.areEqual(this.requiredRoleID, workFileSopItem.requiredRoleID) && this.isMandatory == workFileSopItem.isMandatory && Intrinsics.areEqual(this.createdDateTime, workFileSopItem.createdDateTime) && Intrinsics.areEqual(this.modifiedDateTime, workFileSopItem.modifiedDateTime) && Intrinsics.areEqual(this.repairOrderSopItemCreatedDateTime, workFileSopItem.repairOrderSopItemCreatedDateTime) && Intrinsics.areEqual(this.createdByUserDisplayName, workFileSopItem.createdByUserDisplayName) && Intrinsics.areEqual(this.createdByUserID, workFileSopItem.createdByUserID) && this.sopItemTriggerType == workFileSopItem.sopItemTriggerType && Intrinsics.areEqual(this.historyItems, workFileSopItem.historyItems);
    }

    public int hashCode() {
        int iHashCode = ((((((((((Long.hashCode(this.workfileID) * 31) + Integer.hashCode(this.sopItemID)) * 31) + Integer.hashCode(this.sopID)) * 31) + Integer.hashCode(this.sopPhaseID)) * 31) + Long.hashCode(this.repairOrderSopItemID)) * 31) + this.sopItemName.hashCode()) * 31;
        String str = this.sopItemName2;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.sopItemDescription;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.sopItemDescription2;
        int iHashCode4 = (((((((iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31) + this.sopItemType.hashCode()) * 31) + this.sopItemStatus.hashCode()) * 31) + Integer.hashCode(this.sequence)) * 31;
        String str4 = this.trainingUrl;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Integer num = this.requiredRoleID;
        int iHashCode6 = (((((iHashCode5 + (num == null ? 0 : num.hashCode())) * 31) + Boolean.hashCode(this.isMandatory)) * 31) + this.createdDateTime.hashCode()) * 31;
        LocalDateTime localDateTime = this.modifiedDateTime;
        int iHashCode7 = (iHashCode6 + (localDateTime == null ? 0 : localDateTime.hashCode())) * 31;
        LocalDateTime localDateTime2 = this.repairOrderSopItemCreatedDateTime;
        int iHashCode8 = (iHashCode7 + (localDateTime2 == null ? 0 : localDateTime2.hashCode())) * 31;
        String str5 = this.createdByUserDisplayName;
        int iHashCode9 = (iHashCode8 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Integer num2 = this.createdByUserID;
        return ((((iHashCode9 + (num2 != null ? num2.hashCode() : 0)) * 31) + this.sopItemTriggerType.hashCode()) * 31) + this.historyItems.hashCode();
    }

    public String toString() {
        return "WorkFileSopItem(workfileID=" + this.workfileID + ", sopItemID=" + this.sopItemID + ", sopID=" + this.sopID + ", sopPhaseID=" + this.sopPhaseID + ", repairOrderSopItemID=" + this.repairOrderSopItemID + ", sopItemName=" + this.sopItemName + ", sopItemName2=" + this.sopItemName2 + ", sopItemDescription=" + this.sopItemDescription + ", sopItemDescription2=" + this.sopItemDescription2 + ", sopItemType=" + this.sopItemType + ", sopItemStatus=" + this.sopItemStatus + ", sequence=" + this.sequence + ", trainingUrl=" + this.trainingUrl + ", requiredRoleID=" + this.requiredRoleID + ", isMandatory=" + this.isMandatory + ", createdDateTime=" + this.createdDateTime + ", modifiedDateTime=" + this.modifiedDateTime + ", repairOrderSopItemCreatedDateTime=" + this.repairOrderSopItemCreatedDateTime + ", createdByUserDisplayName=" + this.createdByUserDisplayName + ", createdByUserID=" + this.createdByUserID + ", sopItemTriggerType=" + this.sopItemTriggerType + ", historyItems=" + this.historyItems + ")";
    }

    /* JADX INFO: compiled from: WorkFileSopItem.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/cccis/cccone/domainObjects/rfcloud/workfile/WorkFileSopItem$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/cccis/cccone/domainObjects/rfcloud/workfile/WorkFileSopItem;", "domainObjects"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final KSerializer<WorkFileSopItem> serializer() {
            return WorkFileSopItem$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ WorkFileSopItem(int i, long j, int i2, int i3, int i4, long j2, String str, String str2, String str3, String str4, SopItemType sopItemType, WorkFileSopItemStatusType workFileSopItemStatusType, int i5, String str5, Integer num, boolean z, LocalDateTime localDateTime, LocalDateTime localDateTime2, LocalDateTime localDateTime3, String str6, Integer num2, SopItemTriggerType sopItemTriggerType, List list, SerializationConstructorMarker serializationConstructorMarker) {
        if (1084991 != (i & 1084991)) {
            PluginExceptionsKt.throwMissingFieldException(i, 1084991, WorkFileSopItem$$serializer.INSTANCE.getDescriptor());
        }
        this.workfileID = j;
        this.sopItemID = i2;
        this.sopID = i3;
        this.sopPhaseID = i4;
        this.repairOrderSopItemID = j2;
        this.sopItemName = str;
        if ((i & 64) == 0) {
            this.sopItemName2 = null;
        } else {
            this.sopItemName2 = str2;
        }
        if ((i & 128) == 0) {
            this.sopItemDescription = null;
        } else {
            this.sopItemDescription = str3;
        }
        if ((i & 256) == 0) {
            this.sopItemDescription2 = null;
        } else {
            this.sopItemDescription2 = str4;
        }
        this.sopItemType = sopItemType;
        this.sopItemStatus = workFileSopItemStatusType;
        this.sequence = i5;
        if ((i & 4096) == 0) {
            this.trainingUrl = null;
        } else {
            this.trainingUrl = str5;
        }
        if ((i & 8192) == 0) {
            this.requiredRoleID = null;
        } else {
            this.requiredRoleID = num;
        }
        this.isMandatory = (i & 16384) == 0 ? false : z;
        this.createdDateTime = localDateTime;
        if ((65536 & i) == 0) {
            this.modifiedDateTime = null;
        } else {
            this.modifiedDateTime = localDateTime2;
        }
        if ((131072 & i) == 0) {
            this.repairOrderSopItemCreatedDateTime = null;
        } else {
            this.repairOrderSopItemCreatedDateTime = localDateTime3;
        }
        if ((262144 & i) == 0) {
            this.createdByUserDisplayName = null;
        } else {
            this.createdByUserDisplayName = str6;
        }
        if ((524288 & i) == 0) {
            this.createdByUserID = null;
        } else {
            this.createdByUserID = num2;
        }
        this.sopItemTriggerType = sopItemTriggerType;
        this.historyItems = (i & 2097152) == 0 ? CollectionsKt.emptyList() : list;
    }

    public WorkFileSopItem(long j, int i, int i2, int i3, long j2, String sopItemName, String str, String str2, String str3, SopItemType sopItemType, WorkFileSopItemStatusType sopItemStatus, int i4, String str4, Integer num, boolean z, LocalDateTime createdDateTime, LocalDateTime localDateTime, LocalDateTime localDateTime2, String str5, Integer num2, SopItemTriggerType sopItemTriggerType, List<SopItemHistoryEntry> historyItems) {
        Intrinsics.checkNotNullParameter(sopItemName, "sopItemName");
        Intrinsics.checkNotNullParameter(sopItemType, "sopItemType");
        Intrinsics.checkNotNullParameter(sopItemStatus, "sopItemStatus");
        Intrinsics.checkNotNullParameter(createdDateTime, "createdDateTime");
        Intrinsics.checkNotNullParameter(sopItemTriggerType, "sopItemTriggerType");
        Intrinsics.checkNotNullParameter(historyItems, "historyItems");
        this.workfileID = j;
        this.sopItemID = i;
        this.sopID = i2;
        this.sopPhaseID = i3;
        this.repairOrderSopItemID = j2;
        this.sopItemName = sopItemName;
        this.sopItemName2 = str;
        this.sopItemDescription = str2;
        this.sopItemDescription2 = str3;
        this.sopItemType = sopItemType;
        this.sopItemStatus = sopItemStatus;
        this.sequence = i4;
        this.trainingUrl = str4;
        this.requiredRoleID = num;
        this.isMandatory = z;
        this.createdDateTime = createdDateTime;
        this.modifiedDateTime = localDateTime;
        this.repairOrderSopItemCreatedDateTime = localDateTime2;
        this.createdByUserDisplayName = str5;
        this.createdByUserID = num2;
        this.sopItemTriggerType = sopItemTriggerType;
        this.historyItems = historyItems;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$domainObjects(WorkFileSopItem self, CompositeEncoder output, SerialDescriptor serialDesc) {
        Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
        output.encodeLongElement(serialDesc, 0, self.workfileID);
        output.encodeIntElement(serialDesc, 1, self.sopItemID);
        output.encodeIntElement(serialDesc, 2, self.sopID);
        output.encodeIntElement(serialDesc, 3, self.sopPhaseID);
        output.encodeLongElement(serialDesc, 4, self.repairOrderSopItemID);
        output.encodeStringElement(serialDesc, 5, self.sopItemName);
        if (output.shouldEncodeElementDefault(serialDesc, 6) || self.sopItemName2 != null) {
            output.encodeNullableSerializableElement(serialDesc, 6, StringSerializer.INSTANCE, self.sopItemName2);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 7) || self.sopItemDescription != null) {
            output.encodeNullableSerializableElement(serialDesc, 7, StringSerializer.INSTANCE, self.sopItemDescription);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 8) || self.sopItemDescription2 != null) {
            output.encodeNullableSerializableElement(serialDesc, 8, StringSerializer.INSTANCE, self.sopItemDescription2);
        }
        output.encodeSerializableElement(serialDesc, 9, lazyArr[9].getValue(), self.sopItemType);
        output.encodeSerializableElement(serialDesc, 10, lazyArr[10].getValue(), self.sopItemStatus);
        output.encodeIntElement(serialDesc, 11, self.sequence);
        if (output.shouldEncodeElementDefault(serialDesc, 12) || self.trainingUrl != null) {
            output.encodeNullableSerializableElement(serialDesc, 12, StringSerializer.INSTANCE, self.trainingUrl);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 13) || self.requiredRoleID != null) {
            output.encodeNullableSerializableElement(serialDesc, 13, IntSerializer.INSTANCE, self.requiredRoleID);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 14) || self.isMandatory) {
            output.encodeBooleanElement(serialDesc, 14, self.isMandatory);
        }
        output.encodeSerializableElement(serialDesc, 15, LocalDateTimeSerializer.INSTANCE, self.createdDateTime);
        if (output.shouldEncodeElementDefault(serialDesc, 16) || self.modifiedDateTime != null) {
            output.encodeNullableSerializableElement(serialDesc, 16, LocalDateTimeSerializer.INSTANCE, self.modifiedDateTime);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 17) || self.repairOrderSopItemCreatedDateTime != null) {
            output.encodeNullableSerializableElement(serialDesc, 17, LocalDateTimeSerializer.INSTANCE, self.repairOrderSopItemCreatedDateTime);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 18) || self.createdByUserDisplayName != null) {
            output.encodeNullableSerializableElement(serialDesc, 18, StringSerializer.INSTANCE, self.createdByUserDisplayName);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 19) || self.createdByUserID != null) {
            output.encodeNullableSerializableElement(serialDesc, 19, IntSerializer.INSTANCE, self.createdByUserID);
        }
        output.encodeSerializableElement(serialDesc, 20, lazyArr[20].getValue(), self.sopItemTriggerType);
        if (!output.shouldEncodeElementDefault(serialDesc, 21) && Intrinsics.areEqual(self.historyItems, CollectionsKt.emptyList())) {
            return;
        }
        output.encodeSerializableElement(serialDesc, 21, lazyArr[21].getValue(), self.historyItems);
    }

    public final long getWorkfileID() {
        return this.workfileID;
    }

    public final int getSopItemID() {
        return this.sopItemID;
    }

    public final int getSopID() {
        return this.sopID;
    }

    public final int getSopPhaseID() {
        return this.sopPhaseID;
    }

    public final long getRepairOrderSopItemID() {
        return this.repairOrderSopItemID;
    }

    public final String getSopItemName() {
        return this.sopItemName;
    }

    public final String getSopItemName2() {
        return this.sopItemName2;
    }

    public final String getSopItemDescription() {
        return this.sopItemDescription;
    }

    public final String getSopItemDescription2() {
        return this.sopItemDescription2;
    }

    public final SopItemType getSopItemType() {
        return this.sopItemType;
    }

    public final WorkFileSopItemStatusType getSopItemStatus() {
        return this.sopItemStatus;
    }

    public final int getSequence() {
        return this.sequence;
    }

    public final String getTrainingUrl() {
        return this.trainingUrl;
    }

    public final Integer getRequiredRoleID() {
        return this.requiredRoleID;
    }

    public final boolean isMandatory() {
        return this.isMandatory;
    }

    public final LocalDateTime getCreatedDateTime() {
        return this.createdDateTime;
    }

    public final LocalDateTime getModifiedDateTime() {
        return this.modifiedDateTime;
    }

    public final LocalDateTime getRepairOrderSopItemCreatedDateTime() {
        return this.repairOrderSopItemCreatedDateTime;
    }

    public final String getCreatedByUserDisplayName() {
        return this.createdByUserDisplayName;
    }

    public final Integer getCreatedByUserID() {
        return this.createdByUserID;
    }

    public final SopItemTriggerType getSopItemTriggerType() {
        return this.sopItemTriggerType;
    }

    public /* synthetic */ WorkFileSopItem(long j, int i, int i2, int i3, long j2, String str, String str2, String str3, String str4, SopItemType sopItemType, WorkFileSopItemStatusType workFileSopItemStatusType, int i4, String str5, Integer num, boolean z, LocalDateTime localDateTime, LocalDateTime localDateTime2, LocalDateTime localDateTime3, String str6, Integer num2, SopItemTriggerType sopItemTriggerType, List list, int i5, DefaultConstructorMarker defaultConstructorMarker) {
        this(j, i, i2, i3, j2, str, (i5 & 64) != 0 ? null : str2, (i5 & 128) != 0 ? null : str3, (i5 & 256) != 0 ? null : str4, sopItemType, workFileSopItemStatusType, i4, (i5 & 4096) != 0 ? null : str5, (i5 & 8192) != 0 ? null : num, (i5 & 16384) != 0 ? false : z, localDateTime, (65536 & i5) != 0 ? null : localDateTime2, (131072 & i5) != 0 ? null : localDateTime3, (262144 & i5) != 0 ? null : str6, (524288 & i5) != 0 ? null : num2, sopItemTriggerType, (i5 & 2097152) != 0 ? CollectionsKt.emptyList() : list);
    }

    public final List<SopItemHistoryEntry> getHistoryItems() {
        return this.historyItems;
    }
}
