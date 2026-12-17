package com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockPunch.selectPunchType;

import com.cccis.cccone.rfmobilex.timemanagement.timecards.domainObjects.EligibleTeam;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.domainObjects.EligibleTeam$$serializer;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.domainObjects.PayStatus;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.domainObjects.PunchType;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.domainObjects.PunchVoidReasonType;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.domainObjects.TimecardAlert;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.domainObjects.TimecardPunch;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.domainObjects.TimecardPunchCategory;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.util.TimeClockUtil;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockPunch.roClockIn.TimeClockRepairOrderModel;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockPunch.roClockIn.TimeClockRepairOrderModel$$serializer;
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
import kotlin.uuid.Uuid;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.LongSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;

/* JADX INFO: compiled from: SelectPunchTypeModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b7\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 b2\u00020\u0001:\u0002bcBÕ\u0001\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0005\u0012\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0012\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0012\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0012\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0012\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0017\u0012\u000e\b\u0002\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00190\r\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001d¢\u0006\u0004\b\u001e\u0010\u001fBÓ\u0001\b\u0010\u0012\u0006\u0010 \u001a\u00020!\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0005\u0012\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010\u0012\u0006\u0010\u0011\u001a\u00020\u0012\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0014\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0012\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017\u0012\u000e\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\r\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u001b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u001c\u001a\u0004\u0018\u00010\u001d\u0012\b\u0010\"\u001a\u0004\u0018\u00010#¢\u0006\u0004\b\u001e\u0010$J\t\u0010B\u001a\u00020\u0003HÆ\u0003J\u0010\u0010C\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010(J\u0010\u0010D\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010(J\t\u0010E\u001a\u00020\u0003HÆ\u0003J\t\u0010F\u001a\u00020\tHÆ\u0003J\u0010\u0010G\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010(J\u0010\u0010H\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010(J\u000f\u0010I\u001a\b\u0012\u0004\u0012\u00020\u000e0\rHÆ\u0003J\u000b\u0010J\u001a\u0004\u0018\u00010\u0010HÆ\u0003J\t\u0010K\u001a\u00020\u0012HÆ\u0003J\t\u0010L\u001a\u00020\u0012HÆ\u0003J\t\u0010M\u001a\u00020\u0012HÆ\u0003J\t\u0010N\u001a\u00020\u0012HÆ\u0003J\u000b\u0010O\u001a\u0004\u0018\u00010\u0017HÆ\u0003J\u000f\u0010P\u001a\b\u0012\u0004\u0012\u00020\u00190\rHÆ\u0003J\u000b\u0010Q\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010R\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010S\u001a\u0004\u0018\u00010\u001dHÆ\u0003Jà\u0001\u0010T\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00052\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00102\b\b\u0002\u0010\u0011\u001a\u00020\u00122\b\b\u0002\u0010\u0013\u001a\u00020\u00122\b\b\u0002\u0010\u0014\u001a\u00020\u00122\b\b\u0002\u0010\u0015\u001a\u00020\u00122\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00172\u000e\b\u0002\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00190\r2\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001dHÆ\u0001¢\u0006\u0002\u0010UJ\u0014\u0010V\u001a\u00020\u00122\b\u0010W\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010X\u001a\u00020!HÖ\u0081\u0004J\n\u0010Y\u001a\u00020\u0003HÖ\u0081\u0004J%\u0010Z\u001a\u00020[2\u0006\u0010\\\u001a\u00020\u00002\u0006\u0010]\u001a\u00020^2\u0006\u0010_\u001a\u00020`H\u0001¢\u0006\u0002\baR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010)\u001a\u0004\b'\u0010(R\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010)\u001a\u0004\b*\u0010(R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b+\u0010&R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b,\u0010-R\u0015\u0010\n\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010)\u001a\u0004\b.\u0010(R\u0015\u0010\u000b\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010)\u001a\u0004\b/\u0010(R\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r¢\u0006\b\n\u0000\u001a\u0004\b0\u00101R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\b\n\u0000\u001a\u0004\b2\u00103R\u0011\u0010\u0011\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u00104R\u0011\u0010\u0013\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u00104R\u0011\u0010\u0014\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u00104R\u0011\u0010\u0015\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u00104R\u0013\u0010\u0016\u001a\u0004\u0018\u00010\u0017¢\u0006\b\n\u0000\u001a\u0004\b5\u00106R\u0017\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00190\r¢\u0006\b\n\u0000\u001a\u0004\b7\u00101R\u0013\u0010\u001a\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b8\u0010&R\u0013\u0010\u001b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b9\u0010&R\u0013\u0010\u001c\u001a\u0004\u0018\u00010\u001d¢\u0006\b\n\u0000\u001a\u0004\b:\u0010;R\u0011\u0010<\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b=\u0010&R\u0011\u0010>\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b?\u0010&R\u0011\u0010@\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\bA\u0010&¨\u0006d"}, d2 = {"Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockPunch/selectPunchType/PunchTypeItem;", "", "id", "", "punchId", "", "categoryId", "name", "type", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/PunchType;", "durationInSeconds", "breakDurationInSeconds", "selectedRepairOrders", "", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockPunch/roClockIn/TimeClockRepairOrderModel;", "team", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/EligibleTeam;", "isSelected", "", "isPaid", "isActive", "isVoided", "voidReason", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/PunchVoidReasonType;", "alerts", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/TimecardAlert;", "punchInDateTime", "punchOutDateTime", "preDefinedPunchType", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockPunch/selectPunchType/PreDefinedPunchType;", "<init>", "(Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/String;Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/PunchType;Ljava/lang/Long;Ljava/lang/Long;Ljava/util/List;Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/EligibleTeam;ZZZZLcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/PunchVoidReasonType;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockPunch/selectPunchType/PreDefinedPunchType;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/String;Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/PunchType;Ljava/lang/Long;Ljava/lang/Long;Ljava/util/List;Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/EligibleTeam;ZZZZLcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/PunchVoidReasonType;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockPunch/selectPunchType/PreDefinedPunchType;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getId", "()Ljava/lang/String;", "getPunchId", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getCategoryId", "getName", "getType", "()Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/PunchType;", "getDurationInSeconds", "getBreakDurationInSeconds", "getSelectedRepairOrders", "()Ljava/util/List;", "getTeam", "()Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/EligibleTeam;", "()Z", "getVoidReason", "()Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/PunchVoidReasonType;", "getAlerts", "getPunchInDateTime", "getPunchOutDateTime", "getPreDefinedPunchType", "()Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockPunch/selectPunchType/PreDefinedPunchType;", "selectionDisplayName", "getSelectionDisplayName", "confirmationPunchDisplayName", "getConfirmationPunchDisplayName", "timeclockDisplayName", "getTimeclockDisplayName", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "copy", "(Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/String;Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/PunchType;Ljava/lang/Long;Ljava/lang/Long;Ljava/util/List;Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/EligibleTeam;ZZZZLcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/PunchVoidReasonType;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockPunch/selectPunchType/PreDefinedPunchType;)Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockPunch/selectPunchType/PunchTypeItem;", "equals", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$timemanagement", "Companion", "$serializer", "timemanagement"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Serializable
public final /* data */ class PunchTypeItem {
    private final List<TimecardAlert> alerts;
    private final Long breakDurationInSeconds;
    private final Long categoryId;
    private final Long durationInSeconds;
    private final String id;
    private final boolean isActive;
    private final boolean isPaid;
    private final boolean isSelected;
    private final boolean isVoided;
    private final String name;
    private final PreDefinedPunchType preDefinedPunchType;
    private final Long punchId;
    private final String punchInDateTime;
    private final String punchOutDateTime;
    private final List<TimeClockRepairOrderModel> selectedRepairOrders;
    private final EligibleTeam team;
    private final PunchType type;
    private final PunchVoidReasonType voidReason;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Lazy<KSerializer<Object>>[] $childSerializers = {null, null, null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockPunch.selectPunchType.PunchTypeItem$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return PunchTypeItem._childSerializers$_anonymous_();
        }
    }), null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockPunch.selectPunchType.PunchTypeItem$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return PunchTypeItem._childSerializers$_anonymous_$0();
        }
    }), null, null, null, null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockPunch.selectPunchType.PunchTypeItem$$ExternalSyntheticLambda2
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return PunchTypeItem._childSerializers$_anonymous_$1();
        }
    }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockPunch.selectPunchType.PunchTypeItem$$ExternalSyntheticLambda3
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return PunchTypeItem._childSerializers$_anonymous_$2();
        }
    }), null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockPunch.selectPunchType.PunchTypeItem$$ExternalSyntheticLambda4
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return PunchTypeItem._childSerializers$_anonymous_$3();
        }
    })};

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return PunchType.INSTANCE.serializer();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$0() {
        return new ArrayListSerializer(TimeClockRepairOrderModel$$serializer.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$1() {
        return PunchVoidReasonType.INSTANCE.serializer();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$2() {
        return new ArrayListSerializer(TimecardAlert.INSTANCE.serializer());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$3() {
        return PreDefinedPunchType.INSTANCE.serializer();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PunchTypeItem copy$default(PunchTypeItem punchTypeItem, String str, Long l, Long l2, String str2, PunchType punchType, Long l3, Long l4, List list, EligibleTeam eligibleTeam, boolean z, boolean z2, boolean z3, boolean z4, PunchVoidReasonType punchVoidReasonType, List list2, String str3, String str4, PreDefinedPunchType preDefinedPunchType, int i, Object obj) {
        PreDefinedPunchType preDefinedPunchType2;
        String str5;
        String str6 = (i & 1) != 0 ? punchTypeItem.id : str;
        Long l5 = (i & 2) != 0 ? punchTypeItem.punchId : l;
        Long l6 = (i & 4) != 0 ? punchTypeItem.categoryId : l2;
        String str7 = (i & 8) != 0 ? punchTypeItem.name : str2;
        PunchType punchType2 = (i & 16) != 0 ? punchTypeItem.type : punchType;
        Long l7 = (i & 32) != 0 ? punchTypeItem.durationInSeconds : l3;
        Long l8 = (i & 64) != 0 ? punchTypeItem.breakDurationInSeconds : l4;
        List list3 = (i & 128) != 0 ? punchTypeItem.selectedRepairOrders : list;
        EligibleTeam eligibleTeam2 = (i & 256) != 0 ? punchTypeItem.team : eligibleTeam;
        boolean z5 = (i & 512) != 0 ? punchTypeItem.isSelected : z;
        boolean z6 = (i & 1024) != 0 ? punchTypeItem.isPaid : z2;
        boolean z7 = (i & 2048) != 0 ? punchTypeItem.isActive : z3;
        boolean z8 = (i & 4096) != 0 ? punchTypeItem.isVoided : z4;
        PunchVoidReasonType punchVoidReasonType2 = (i & 8192) != 0 ? punchTypeItem.voidReason : punchVoidReasonType;
        String str8 = str6;
        List list4 = (i & 16384) != 0 ? punchTypeItem.alerts : list2;
        String str9 = (i & 32768) != 0 ? punchTypeItem.punchInDateTime : str3;
        String str10 = (i & 65536) != 0 ? punchTypeItem.punchOutDateTime : str4;
        if ((i & 131072) != 0) {
            str5 = str10;
            preDefinedPunchType2 = punchTypeItem.preDefinedPunchType;
        } else {
            preDefinedPunchType2 = preDefinedPunchType;
            str5 = str10;
        }
        return punchTypeItem.copy(str8, l5, l6, str7, punchType2, l7, l8, list3, eligibleTeam2, z5, z6, z7, z8, punchVoidReasonType2, list4, str9, str5, preDefinedPunchType2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final boolean getIsSelected() {
        return this.isSelected;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final boolean getIsPaid() {
        return this.isPaid;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final boolean getIsActive() {
        return this.isActive;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final boolean getIsVoided() {
        return this.isVoided;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final PunchVoidReasonType getVoidReason() {
        return this.voidReason;
    }

    public final List<TimecardAlert> component15() {
        return this.alerts;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final String getPunchInDateTime() {
        return this.punchInDateTime;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final String getPunchOutDateTime() {
        return this.punchOutDateTime;
    }

    /* JADX INFO: renamed from: component18, reason: from getter */
    public final PreDefinedPunchType getPreDefinedPunchType() {
        return this.preDefinedPunchType;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Long getPunchId() {
        return this.punchId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Long getCategoryId() {
        return this.categoryId;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final PunchType getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Long getDurationInSeconds() {
        return this.durationInSeconds;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Long getBreakDurationInSeconds() {
        return this.breakDurationInSeconds;
    }

    public final List<TimeClockRepairOrderModel> component8() {
        return this.selectedRepairOrders;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final EligibleTeam getTeam() {
        return this.team;
    }

    public final PunchTypeItem copy(String id, Long punchId, Long categoryId, String name, PunchType type, Long durationInSeconds, Long breakDurationInSeconds, List<TimeClockRepairOrderModel> selectedRepairOrders, EligibleTeam team, boolean isSelected, boolean isPaid, boolean isActive, boolean isVoided, PunchVoidReasonType voidReason, List<? extends TimecardAlert> alerts, String punchInDateTime, String punchOutDateTime, PreDefinedPunchType preDefinedPunchType) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(selectedRepairOrders, "selectedRepairOrders");
        Intrinsics.checkNotNullParameter(alerts, "alerts");
        return new PunchTypeItem(id, punchId, categoryId, name, type, durationInSeconds, breakDurationInSeconds, selectedRepairOrders, team, isSelected, isPaid, isActive, isVoided, voidReason, alerts, punchInDateTime, punchOutDateTime, preDefinedPunchType);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PunchTypeItem)) {
            return false;
        }
        PunchTypeItem punchTypeItem = (PunchTypeItem) other;
        return Intrinsics.areEqual(this.id, punchTypeItem.id) && Intrinsics.areEqual(this.punchId, punchTypeItem.punchId) && Intrinsics.areEqual(this.categoryId, punchTypeItem.categoryId) && Intrinsics.areEqual(this.name, punchTypeItem.name) && this.type == punchTypeItem.type && Intrinsics.areEqual(this.durationInSeconds, punchTypeItem.durationInSeconds) && Intrinsics.areEqual(this.breakDurationInSeconds, punchTypeItem.breakDurationInSeconds) && Intrinsics.areEqual(this.selectedRepairOrders, punchTypeItem.selectedRepairOrders) && Intrinsics.areEqual(this.team, punchTypeItem.team) && this.isSelected == punchTypeItem.isSelected && this.isPaid == punchTypeItem.isPaid && this.isActive == punchTypeItem.isActive && this.isVoided == punchTypeItem.isVoided && this.voidReason == punchTypeItem.voidReason && Intrinsics.areEqual(this.alerts, punchTypeItem.alerts) && Intrinsics.areEqual(this.punchInDateTime, punchTypeItem.punchInDateTime) && Intrinsics.areEqual(this.punchOutDateTime, punchTypeItem.punchOutDateTime) && this.preDefinedPunchType == punchTypeItem.preDefinedPunchType;
    }

    public int hashCode() {
        int iHashCode = this.id.hashCode() * 31;
        Long l = this.punchId;
        int iHashCode2 = (iHashCode + (l == null ? 0 : l.hashCode())) * 31;
        Long l2 = this.categoryId;
        int iHashCode3 = (((((iHashCode2 + (l2 == null ? 0 : l2.hashCode())) * 31) + this.name.hashCode()) * 31) + this.type.hashCode()) * 31;
        Long l3 = this.durationInSeconds;
        int iHashCode4 = (iHashCode3 + (l3 == null ? 0 : l3.hashCode())) * 31;
        Long l4 = this.breakDurationInSeconds;
        int iHashCode5 = (((iHashCode4 + (l4 == null ? 0 : l4.hashCode())) * 31) + this.selectedRepairOrders.hashCode()) * 31;
        EligibleTeam eligibleTeam = this.team;
        int iHashCode6 = (((((((((iHashCode5 + (eligibleTeam == null ? 0 : eligibleTeam.hashCode())) * 31) + Boolean.hashCode(this.isSelected)) * 31) + Boolean.hashCode(this.isPaid)) * 31) + Boolean.hashCode(this.isActive)) * 31) + Boolean.hashCode(this.isVoided)) * 31;
        PunchVoidReasonType punchVoidReasonType = this.voidReason;
        int iHashCode7 = (((iHashCode6 + (punchVoidReasonType == null ? 0 : punchVoidReasonType.hashCode())) * 31) + this.alerts.hashCode()) * 31;
        String str = this.punchInDateTime;
        int iHashCode8 = (iHashCode7 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.punchOutDateTime;
        int iHashCode9 = (iHashCode8 + (str2 == null ? 0 : str2.hashCode())) * 31;
        PreDefinedPunchType preDefinedPunchType = this.preDefinedPunchType;
        return iHashCode9 + (preDefinedPunchType != null ? preDefinedPunchType.hashCode() : 0);
    }

    public String toString() {
        return "PunchTypeItem(id=" + this.id + ", punchId=" + this.punchId + ", categoryId=" + this.categoryId + ", name=" + this.name + ", type=" + this.type + ", durationInSeconds=" + this.durationInSeconds + ", breakDurationInSeconds=" + this.breakDurationInSeconds + ", selectedRepairOrders=" + this.selectedRepairOrders + ", team=" + this.team + ", isSelected=" + this.isSelected + ", isPaid=" + this.isPaid + ", isActive=" + this.isActive + ", isVoided=" + this.isVoided + ", voidReason=" + this.voidReason + ", alerts=" + this.alerts + ", punchInDateTime=" + this.punchInDateTime + ", punchOutDateTime=" + this.punchOutDateTime + ", preDefinedPunchType=" + this.preDefinedPunchType + ")";
    }

    public /* synthetic */ PunchTypeItem(int i, String str, Long l, Long l2, String str2, PunchType punchType, Long l3, Long l4, List list, EligibleTeam eligibleTeam, boolean z, boolean z2, boolean z3, boolean z4, PunchVoidReasonType punchVoidReasonType, List list2, String str3, String str4, PreDefinedPunchType preDefinedPunchType, SerializationConstructorMarker serializationConstructorMarker) {
        if (24 != (i & 24)) {
            PluginExceptionsKt.throwMissingFieldException(i, 24, PunchTypeItem$$serializer.INSTANCE.getDescriptor());
        }
        this.id = (i & 1) == 0 ? Uuid.INSTANCE.random().toString() : str;
        if ((i & 2) == 0) {
            this.punchId = null;
        } else {
            this.punchId = l;
        }
        if ((i & 4) == 0) {
            this.categoryId = null;
        } else {
            this.categoryId = l2;
        }
        this.name = str2;
        this.type = punchType;
        if ((i & 32) == 0) {
            this.durationInSeconds = null;
        } else {
            this.durationInSeconds = l3;
        }
        if ((i & 64) == 0) {
            this.breakDurationInSeconds = null;
        } else {
            this.breakDurationInSeconds = l4;
        }
        if ((i & 128) == 0) {
            this.selectedRepairOrders = CollectionsKt.emptyList();
        } else {
            this.selectedRepairOrders = list;
        }
        if ((i & 256) == 0) {
            this.team = null;
        } else {
            this.team = eligibleTeam;
        }
        if ((i & 512) == 0) {
            this.isSelected = false;
        } else {
            this.isSelected = z;
        }
        if ((i & 1024) == 0) {
            this.isPaid = false;
        } else {
            this.isPaid = z2;
        }
        if ((i & 2048) == 0) {
            this.isActive = false;
        } else {
            this.isActive = z3;
        }
        if ((i & 4096) == 0) {
            this.isVoided = false;
        } else {
            this.isVoided = z4;
        }
        if ((i & 8192) == 0) {
            this.voidReason = null;
        } else {
            this.voidReason = punchVoidReasonType;
        }
        this.alerts = (i & 16384) == 0 ? CollectionsKt.emptyList() : list2;
        if ((32768 & i) == 0) {
            this.punchInDateTime = null;
        } else {
            this.punchInDateTime = str3;
        }
        if ((65536 & i) == 0) {
            this.punchOutDateTime = null;
        } else {
            this.punchOutDateTime = str4;
        }
        if ((i & 131072) == 0) {
            this.preDefinedPunchType = null;
        } else {
            this.preDefinedPunchType = preDefinedPunchType;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PunchTypeItem(String id, Long l, Long l2, String name, PunchType type, Long l3, Long l4, List<TimeClockRepairOrderModel> selectedRepairOrders, EligibleTeam eligibleTeam, boolean z, boolean z2, boolean z3, boolean z4, PunchVoidReasonType punchVoidReasonType, List<? extends TimecardAlert> alerts, String str, String str2, PreDefinedPunchType preDefinedPunchType) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(selectedRepairOrders, "selectedRepairOrders");
        Intrinsics.checkNotNullParameter(alerts, "alerts");
        this.id = id;
        this.punchId = l;
        this.categoryId = l2;
        this.name = name;
        this.type = type;
        this.durationInSeconds = l3;
        this.breakDurationInSeconds = l4;
        this.selectedRepairOrders = selectedRepairOrders;
        this.team = eligibleTeam;
        this.isSelected = z;
        this.isPaid = z2;
        this.isActive = z3;
        this.isVoided = z4;
        this.voidReason = punchVoidReasonType;
        this.alerts = alerts;
        this.punchInDateTime = str;
        this.punchOutDateTime = str2;
        this.preDefinedPunchType = preDefinedPunchType;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$timemanagement(PunchTypeItem self, CompositeEncoder output, SerialDescriptor serialDesc) {
        Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
        if (output.shouldEncodeElementDefault(serialDesc, 0) || !Intrinsics.areEqual(self.id, Uuid.INSTANCE.random().toString())) {
            output.encodeStringElement(serialDesc, 0, self.id);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 1) || self.punchId != null) {
            output.encodeNullableSerializableElement(serialDesc, 1, LongSerializer.INSTANCE, self.punchId);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 2) || self.categoryId != null) {
            output.encodeNullableSerializableElement(serialDesc, 2, LongSerializer.INSTANCE, self.categoryId);
        }
        output.encodeStringElement(serialDesc, 3, self.name);
        output.encodeSerializableElement(serialDesc, 4, lazyArr[4].getValue(), self.type);
        if (output.shouldEncodeElementDefault(serialDesc, 5) || self.durationInSeconds != null) {
            output.encodeNullableSerializableElement(serialDesc, 5, LongSerializer.INSTANCE, self.durationInSeconds);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 6) || self.breakDurationInSeconds != null) {
            output.encodeNullableSerializableElement(serialDesc, 6, LongSerializer.INSTANCE, self.breakDurationInSeconds);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 7) || !Intrinsics.areEqual(self.selectedRepairOrders, CollectionsKt.emptyList())) {
            output.encodeSerializableElement(serialDesc, 7, lazyArr[7].getValue(), self.selectedRepairOrders);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 8) || self.team != null) {
            output.encodeNullableSerializableElement(serialDesc, 8, EligibleTeam$$serializer.INSTANCE, self.team);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 9) || self.isSelected) {
            output.encodeBooleanElement(serialDesc, 9, self.isSelected);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 10) || self.isPaid) {
            output.encodeBooleanElement(serialDesc, 10, self.isPaid);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 11) || self.isActive) {
            output.encodeBooleanElement(serialDesc, 11, self.isActive);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 12) || self.isVoided) {
            output.encodeBooleanElement(serialDesc, 12, self.isVoided);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 13) || self.voidReason != null) {
            output.encodeNullableSerializableElement(serialDesc, 13, lazyArr[13].getValue(), self.voidReason);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 14) || !Intrinsics.areEqual(self.alerts, CollectionsKt.emptyList())) {
            output.encodeSerializableElement(serialDesc, 14, lazyArr[14].getValue(), self.alerts);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 15) || self.punchInDateTime != null) {
            output.encodeNullableSerializableElement(serialDesc, 15, StringSerializer.INSTANCE, self.punchInDateTime);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 16) || self.punchOutDateTime != null) {
            output.encodeNullableSerializableElement(serialDesc, 16, StringSerializer.INSTANCE, self.punchOutDateTime);
        }
        if (!output.shouldEncodeElementDefault(serialDesc, 17) && self.preDefinedPunchType == null) {
            return;
        }
        output.encodeNullableSerializableElement(serialDesc, 17, lazyArr[17].getValue(), self.preDefinedPunchType);
    }

    public /* synthetic */ PunchTypeItem(String str, Long l, Long l2, String str2, PunchType punchType, Long l3, Long l4, List list, EligibleTeam eligibleTeam, boolean z, boolean z2, boolean z3, boolean z4, PunchVoidReasonType punchVoidReasonType, List list2, String str3, String str4, PreDefinedPunchType preDefinedPunchType, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? Uuid.INSTANCE.random().toString() : str, (i & 2) != 0 ? null : l, (i & 4) != 0 ? null : l2, str2, punchType, (i & 32) != 0 ? null : l3, (i & 64) != 0 ? null : l4, (i & 128) != 0 ? CollectionsKt.emptyList() : list, (i & 256) != 0 ? null : eligibleTeam, (i & 512) != 0 ? false : z, (i & 1024) != 0 ? false : z2, (i & 2048) != 0 ? false : z3, (i & 4096) != 0 ? false : z4, (i & 8192) != 0 ? null : punchVoidReasonType, (i & 16384) != 0 ? CollectionsKt.emptyList() : list2, (32768 & i) != 0 ? null : str3, (65536 & i) != 0 ? null : str4, (i & 131072) != 0 ? null : preDefinedPunchType);
    }

    public final String getId() {
        return this.id;
    }

    public final Long getPunchId() {
        return this.punchId;
    }

    public final Long getCategoryId() {
        return this.categoryId;
    }

    public final String getName() {
        return this.name;
    }

    public final PunchType getType() {
        return this.type;
    }

    public final Long getDurationInSeconds() {
        return this.durationInSeconds;
    }

    public final Long getBreakDurationInSeconds() {
        return this.breakDurationInSeconds;
    }

    public final List<TimeClockRepairOrderModel> getSelectedRepairOrders() {
        return this.selectedRepairOrders;
    }

    public final EligibleTeam getTeam() {
        return this.team;
    }

    public final boolean isSelected() {
        return this.isSelected;
    }

    public final boolean isPaid() {
        return this.isPaid;
    }

    public final boolean isActive() {
        return this.isActive;
    }

    public final boolean isVoided() {
        return this.isVoided;
    }

    public final PunchVoidReasonType getVoidReason() {
        return this.voidReason;
    }

    public final List<TimecardAlert> getAlerts() {
        return this.alerts;
    }

    public final String getPunchInDateTime() {
        return this.punchInDateTime;
    }

    public final String getPunchOutDateTime() {
        return this.punchOutDateTime;
    }

    public final PreDefinedPunchType getPreDefinedPunchType() {
        return this.preDefinedPunchType;
    }

    public final String getSelectionDisplayName() {
        if (this.type != PunchType.Break) {
            return this.name;
        }
        if (!this.isPaid) {
            return this.name + " (Unpaid)";
        }
        Long l = this.breakDurationInSeconds;
        if (l != null && l.longValue() > 0) {
            return this.name + " (" + TimeClockUtil.INSTANCE.minutesFromSeconds(l) + " min)";
        }
        return this.name + " (Paid)";
    }

    public final String getConfirmationPunchDisplayName() {
        StringBuilder sb;
        String str;
        if (this.type != PunchType.Break) {
            return this.name;
        }
        boolean z = this.isPaid;
        String str2 = this.name;
        if (z) {
            sb = new StringBuilder();
            sb.append(str2);
            str = " (Paid)";
        } else {
            sb = new StringBuilder();
            sb.append(str2);
            str = " (Unpaid)";
        }
        sb.append(str);
        return sb.toString();
    }

    public final String getTimeclockDisplayName() {
        return this.name;
    }

    /* JADX INFO: compiled from: SelectPunchTypeModel.kt */
    @Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J&\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\fJ \u0010\r\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\b\b\u0002\u0010\u0012\u001a\u00020\u0013J\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u0015¨\u0006\u0016"}, d2 = {"Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockPunch/selectPunchType/PunchTypeItem$Companion;", "", "<init>", "()V", "fromPunch", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockPunch/selectPunchType/PunchTypeItem;", "punch", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/TimecardPunch;", "selectedRepairOrders", "", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockPunch/roClockIn/TimeClockRepairOrderModel;", "team", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/EligibleTeam;", "fromTimecardPunchCategory", "category", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/TimecardPunchCategory;", "type", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/PunchType;", "totalTimeInSeconds", "", "serializer", "Lkotlinx/serialization/KSerializer;", "timemanagement"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final KSerializer<PunchTypeItem> serializer() {
            return PunchTypeItem$$serializer.INSTANCE;
        }

        /* JADX WARN: Code duplicated, block: B:10:0x0034  */
        public final PunchTypeItem fromPunch(TimecardPunch punch, List<TimeClockRepairOrderModel> selectedRepairOrders, EligibleTeam team) {
            PreDefinedPunchType preDefinedPunchType;
            Intrinsics.checkNotNullParameter(punch, "punch");
            Intrinsics.checkNotNullParameter(selectedRepairOrders, "selectedRepairOrders");
            if (punch.getTimecardPunchType() != PunchType.Repair) {
                preDefinedPunchType = null;
            } else if (!punch.getRepairOrders().isEmpty()) {
                preDefinedPunchType = PreDefinedPunchType.RepairOrders;
            } else if (punch.getTeams().isEmpty()) {
                preDefinedPunchType = null;
            } else {
                preDefinedPunchType = PreDefinedPunchType.Teams;
            }
            PreDefinedPunchType preDefinedPunchType2 = preDefinedPunchType;
            Long lValueOf = Long.valueOf(punch.getTimecardPunchId());
            String allocatedToSettingName = punch.getAllocatedToSettingName();
            if (allocatedToSettingName == null) {
                allocatedToSettingName = punch.getTimecardPunchType().name();
            }
            return new PunchTypeItem((String) null, lValueOf, (Long) null, allocatedToSettingName, punch.getTimecardPunchType(), punch.getDurationSeconds(), punch.getBreakAllowedDurationSeconds(), (List) selectedRepairOrders, team, false, punch.getPaidType() == PayStatus.Paid, punch.getPunchOutDateTime() == null && !punch.isVoided(), punch.isVoided(), punch.getVoidReason(), (List) punch.getAlerts(), punch.getPunchInDateTime(), punch.getPunchOutDateTime(), preDefinedPunchType2, 5, (DefaultConstructorMarker) null);
        }

        public static /* synthetic */ PunchTypeItem fromTimecardPunchCategory$default(Companion companion, TimecardPunchCategory timecardPunchCategory, PunchType punchType, long j, int i, Object obj) {
            if ((i & 4) != 0) {
                j = 0;
            }
            return companion.fromTimecardPunchCategory(timecardPunchCategory, punchType, j);
        }

        public final PunchTypeItem fromTimecardPunchCategory(TimecardPunchCategory category, PunchType type, long totalTimeInSeconds) {
            Intrinsics.checkNotNullParameter(category, "category");
            Intrinsics.checkNotNullParameter(type, "type");
            return new PunchTypeItem((String) null, (Long) null, Long.valueOf(category.getCategorySettingId()), category.getCategoryName(), type, (Long) null, category.getDurationSeconds(), (List) null, (EligibleTeam) null, false, category.isPaid(), false, false, (PunchVoidReasonType) null, (List) null, (String) null, (String) null, (PreDefinedPunchType) null, 260515, (DefaultConstructorMarker) null);
        }
    }
}
