package com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockPunch.selectPunchType;

import com.cccis.cccone.rfmobilex.timemanagement.timecards.domainObjects.EligibleTeam;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.domainObjects.EligibleTeam$$serializer;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.PunchProcessType;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockPunch.roClockIn.TimeClockRepairOrderModel;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockPunch.roClockIn.TimeClockRepairOrderModel$$serializer;
import com.cccis.cccone.xrfmobile.core.ui.componentModel.DropDownFieldProperty;
import com.cccis.cccone.xrfmobile.core.ui.componentModel.FormFieldProperty;
import io.ktor.http.LinkHeader;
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
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.Transient;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.LongSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;

/* JADX INFO: compiled from: SelectPunchTypeModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b3\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 `2\u00020\u0001:\u0002_`BÏ\u0001\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r\u0012\u0006\u0010\u000f\u001a\u00020\u0010\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u000b\u0012\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00070\u0013\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0015\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u0015\u0012\u000e\b\u0002\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00180\n\u0012\u000e\b\u0002\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001a0\n\u0012\b\b\u0002\u0010\u001b\u001a\u00020\u0015\u0012\u000e\b\u0002\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00030\n\u0012\u0010\b\u0002\u0010\u001d\u001a\n\u0018\u00010\u001ej\u0004\u0018\u0001`\u001f¢\u0006\u0004\b \u0010!BÍ\u0001\b\u0010\u0012\u0006\u0010\"\u001a\u00020\u0010\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n\u0012\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r\u0012\u0006\u0010\u000f\u001a\u00020\u0010\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u000b\u0012\u000e\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0013\u0012\u0006\u0010\u0014\u001a\u00020\u0015\u0012\u0006\u0010\u0016\u001a\u00020\u0015\u0012\u000e\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0018\u0018\u00010\n\u0012\u000e\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010\n\u0012\u0006\u0010\u001b\u001a\u00020\u0015\u0012\u000e\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\n\u0012\b\u0010#\u001a\u0004\u0018\u00010$¢\u0006\u0004\b \u0010%J\u0010\u0010A\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010'J\t\u0010B\u001a\u00020\u0005HÆ\u0003J\t\u0010C\u001a\u00020\u0007HÆ\u0003J\t\u0010D\u001a\u00020\u0007HÆ\u0003J\u000f\u0010E\u001a\b\u0012\u0004\u0012\u00020\u000b0\nHÆ\u0003J\u000f\u0010F\u001a\b\u0012\u0004\u0012\u00020\u000e0\rHÆ\u0003J\t\u0010G\u001a\u00020\u0010HÆ\u0003J\u000b\u0010H\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u000f\u0010I\u001a\b\u0012\u0004\u0012\u00020\u00070\u0013HÆ\u0003J\t\u0010J\u001a\u00020\u0015HÆ\u0003J\t\u0010K\u001a\u00020\u0015HÆ\u0003J\u000f\u0010L\u001a\b\u0012\u0004\u0012\u00020\u00180\nHÆ\u0003J\u000f\u0010M\u001a\b\u0012\u0004\u0012\u00020\u001a0\nHÆ\u0003J\t\u0010N\u001a\u00020\u0015HÆ\u0003J\u000f\u0010O\u001a\b\u0012\u0004\u0012\u00020\u00030\nHÆ\u0003J\u0011\u0010P\u001a\n\u0018\u00010\u001ej\u0004\u0018\u0001`\u001fHÆ\u0003JÞ\u0001\u0010Q\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\b\b\u0002\u0010\u000f\u001a\u00020\u00102\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u000b2\u000e\b\u0002\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00070\u00132\b\b\u0002\u0010\u0014\u001a\u00020\u00152\b\b\u0002\u0010\u0016\u001a\u00020\u00152\u000e\b\u0002\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00180\n2\u000e\b\u0002\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001a0\n2\b\b\u0002\u0010\u001b\u001a\u00020\u00152\u000e\b\u0002\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00030\n2\u0010\b\u0002\u0010\u001d\u001a\n\u0018\u00010\u001ej\u0004\u0018\u0001`\u001fHÆ\u0001¢\u0006\u0002\u0010RJ\u0014\u0010S\u001a\u00020\u00152\b\u0010T\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010U\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010V\u001a\u00020\u0007HÖ\u0081\u0004J%\u0010W\u001a\u00020X2\u0006\u0010Y\u001a\u00020\u00002\u0006\u0010Z\u001a\u00020[2\u0006\u0010\\\u001a\u00020]H\u0001¢\u0006\u0002\b^R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010(\u001a\u0004\b&\u0010'R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b)\u0010*R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b+\u0010,R\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b-\u0010,R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\b\n\u0000\u001a\u0004\b.\u0010/R\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r¢\u0006\b\n\u0000\u001a\u0004\b0\u00101R\u0011\u0010\u000f\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b2\u00103R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b4\u00105R\u0017\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00070\u0013¢\u0006\b\n\u0000\u001a\u0004\b6\u00107R\u0011\u0010\u0014\u001a\u00020\u0015¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u00108R\u0011\u0010\u0016\u001a\u00020\u0015¢\u0006\b\n\u0000\u001a\u0004\b9\u00108R\u0017\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00180\n¢\u0006\b\n\u0000\u001a\u0004\b:\u0010/R\u0017\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001a0\n¢\u0006\b\n\u0000\u001a\u0004\b;\u0010/R\u0011\u0010\u001b\u001a\u00020\u0015¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u00108R\u0017\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00030\n¢\u0006\b\n\u0000\u001a\u0004\b<\u0010/R$\u0010\u001d\u001a\n\u0018\u00010\u001ej\u0004\u0018\u0001`\u001f8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b=\u0010>\u001a\u0004\b?\u0010@¨\u0006a"}, d2 = {"Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockPunch/selectPunchType/SelectPunchTypeModel;", "", "timecardId", "", "process", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/PunchProcessType;", LinkHeader.Parameters.Title, "", "buttonTitle", "punchTypeItems", "", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockPunch/selectPunchType/PunchTypeItem;", "punchTypeNote", "Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/DropDownFieldProperty;", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockPunch/selectPunchType/PunchTypeNote;", "repairFacilityId", "", "selectedPunchItem", "notes", "Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/FormFieldProperty;", "isButtonEnabled", "", "multipleRoAndTeamClockingEnabled", "repairOrders", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockPunch/roClockIn/TimeClockRepairOrderModel;", "teams", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/EligibleTeam;", "isRepairOrderEligible", "lastPunchRepairOrderIds", "exception", "Ljava/lang/Exception;", "Lkotlin/Exception;", "<init>", "(Ljava/lang/Long;Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/PunchProcessType;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/DropDownFieldProperty;ILcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockPunch/selectPunchType/PunchTypeItem;Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/FormFieldProperty;ZZLjava/util/List;Ljava/util/List;ZLjava/util/List;Ljava/lang/Exception;)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/Long;Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/PunchProcessType;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/DropDownFieldProperty;ILcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockPunch/selectPunchType/PunchTypeItem;Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/FormFieldProperty;ZZLjava/util/List;Ljava/util/List;ZLjava/util/List;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getTimecardId", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getProcess", "()Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/PunchProcessType;", "getTitle", "()Ljava/lang/String;", "getButtonTitle", "getPunchTypeItems", "()Ljava/util/List;", "getPunchTypeNote", "()Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/DropDownFieldProperty;", "getRepairFacilityId", "()I", "getSelectedPunchItem", "()Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockPunch/selectPunchType/PunchTypeItem;", "getNotes", "()Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/FormFieldProperty;", "()Z", "getMultipleRoAndTeamClockingEnabled", "getRepairOrders", "getTeams", "getLastPunchRepairOrderIds", "getException$annotations", "()V", "getException", "()Ljava/lang/Exception;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "copy", "(Ljava/lang/Long;Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/PunchProcessType;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/DropDownFieldProperty;ILcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockPunch/selectPunchType/PunchTypeItem;Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/FormFieldProperty;ZZLjava/util/List;Ljava/util/List;ZLjava/util/List;Ljava/lang/Exception;)Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockPunch/selectPunchType/SelectPunchTypeModel;", "equals", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$timemanagement", "$serializer", "Companion", "timemanagement"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Serializable
public final /* data */ class SelectPunchTypeModel {
    private final String buttonTitle;
    private final Exception exception;
    private final boolean isButtonEnabled;
    private final boolean isRepairOrderEligible;
    private final List<Long> lastPunchRepairOrderIds;
    private final boolean multipleRoAndTeamClockingEnabled;
    private final FormFieldProperty<String> notes;
    private final PunchProcessType process;
    private final List<PunchTypeItem> punchTypeItems;
    private final DropDownFieldProperty<PunchTypeNote> punchTypeNote;
    private final int repairFacilityId;
    private final List<TimeClockRepairOrderModel> repairOrders;
    private final PunchTypeItem selectedPunchItem;
    private final List<EligibleTeam> teams;
    private final Long timecardId;
    private final String title;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Lazy<KSerializer<Object>>[] $childSerializers = {null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockPunch.selectPunchType.SelectPunchTypeModel$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return SelectPunchTypeModel._childSerializers$_anonymous_();
        }
    }), null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockPunch.selectPunchType.SelectPunchTypeModel$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return SelectPunchTypeModel._childSerializers$_anonymous_$0();
        }
    }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockPunch.selectPunchType.SelectPunchTypeModel$$ExternalSyntheticLambda2
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return SelectPunchTypeModel._childSerializers$_anonymous_$1();
        }
    }), null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockPunch.selectPunchType.SelectPunchTypeModel$$ExternalSyntheticLambda3
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return SelectPunchTypeModel._childSerializers$_anonymous_$2();
        }
    }), null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockPunch.selectPunchType.SelectPunchTypeModel$$ExternalSyntheticLambda4
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return SelectPunchTypeModel._childSerializers$_anonymous_$3();
        }
    }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockPunch.selectPunchType.SelectPunchTypeModel$$ExternalSyntheticLambda5
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return SelectPunchTypeModel._childSerializers$_anonymous_$4();
        }
    }), null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockPunch.selectPunchType.SelectPunchTypeModel$$ExternalSyntheticLambda6
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return SelectPunchTypeModel._childSerializers$_anonymous_$5();
        }
    })};

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return PunchProcessType.INSTANCE.serializer();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$0() {
        return new ArrayListSerializer(PunchTypeItem$$serializer.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$1() {
        return DropDownFieldProperty.INSTANCE.serializer(PunchTypeNote$$serializer.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$2() {
        return FormFieldProperty.INSTANCE.serializer(StringSerializer.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$3() {
        return new ArrayListSerializer(TimeClockRepairOrderModel$$serializer.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$4() {
        return new ArrayListSerializer(EligibleTeam$$serializer.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$5() {
        return new ArrayListSerializer(LongSerializer.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SelectPunchTypeModel copy$default(SelectPunchTypeModel selectPunchTypeModel, Long l, PunchProcessType punchProcessType, String str, String str2, List list, DropDownFieldProperty dropDownFieldProperty, int i, PunchTypeItem punchTypeItem, FormFieldProperty formFieldProperty, boolean z, boolean z2, List list2, List list3, boolean z3, List list4, Exception exc, int i2, Object obj) {
        Long l2 = (i2 & 1) != 0 ? selectPunchTypeModel.timecardId : l;
        return selectPunchTypeModel.copy(l2, (i2 & 2) != 0 ? selectPunchTypeModel.process : punchProcessType, (i2 & 4) != 0 ? selectPunchTypeModel.title : str, (i2 & 8) != 0 ? selectPunchTypeModel.buttonTitle : str2, (i2 & 16) != 0 ? selectPunchTypeModel.punchTypeItems : list, (i2 & 32) != 0 ? selectPunchTypeModel.punchTypeNote : dropDownFieldProperty, (i2 & 64) != 0 ? selectPunchTypeModel.repairFacilityId : i, (i2 & 128) != 0 ? selectPunchTypeModel.selectedPunchItem : punchTypeItem, (i2 & 256) != 0 ? selectPunchTypeModel.notes : formFieldProperty, (i2 & 512) != 0 ? selectPunchTypeModel.isButtonEnabled : z, (i2 & 1024) != 0 ? selectPunchTypeModel.multipleRoAndTeamClockingEnabled : z2, (i2 & 2048) != 0 ? selectPunchTypeModel.repairOrders : list2, (i2 & 4096) != 0 ? selectPunchTypeModel.teams : list3, (i2 & 8192) != 0 ? selectPunchTypeModel.isRepairOrderEligible : z3, (i2 & 16384) != 0 ? selectPunchTypeModel.lastPunchRepairOrderIds : list4, (i2 & 32768) != 0 ? selectPunchTypeModel.exception : exc);
    }

    @Transient
    public static /* synthetic */ void getException$annotations() {
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Long getTimecardId() {
        return this.timecardId;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final boolean getIsButtonEnabled() {
        return this.isButtonEnabled;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final boolean getMultipleRoAndTeamClockingEnabled() {
        return this.multipleRoAndTeamClockingEnabled;
    }

    public final List<TimeClockRepairOrderModel> component12() {
        return this.repairOrders;
    }

    public final List<EligibleTeam> component13() {
        return this.teams;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final boolean getIsRepairOrderEligible() {
        return this.isRepairOrderEligible;
    }

    public final List<Long> component15() {
        return this.lastPunchRepairOrderIds;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final Exception getException() {
        return this.exception;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final PunchProcessType getProcess() {
        return this.process;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getButtonTitle() {
        return this.buttonTitle;
    }

    public final List<PunchTypeItem> component5() {
        return this.punchTypeItems;
    }

    public final DropDownFieldProperty<PunchTypeNote> component6() {
        return this.punchTypeNote;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final int getRepairFacilityId() {
        return this.repairFacilityId;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final PunchTypeItem getSelectedPunchItem() {
        return this.selectedPunchItem;
    }

    public final FormFieldProperty<String> component9() {
        return this.notes;
    }

    public final SelectPunchTypeModel copy(Long timecardId, PunchProcessType process, String title, String buttonTitle, List<PunchTypeItem> punchTypeItems, DropDownFieldProperty<PunchTypeNote> punchTypeNote, int repairFacilityId, PunchTypeItem selectedPunchItem, FormFieldProperty<String> notes, boolean isButtonEnabled, boolean multipleRoAndTeamClockingEnabled, List<TimeClockRepairOrderModel> repairOrders, List<EligibleTeam> teams, boolean isRepairOrderEligible, List<Long> lastPunchRepairOrderIds, Exception exception) {
        Intrinsics.checkNotNullParameter(process, "process");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(buttonTitle, "buttonTitle");
        Intrinsics.checkNotNullParameter(punchTypeItems, "punchTypeItems");
        Intrinsics.checkNotNullParameter(punchTypeNote, "punchTypeNote");
        Intrinsics.checkNotNullParameter(notes, "notes");
        Intrinsics.checkNotNullParameter(repairOrders, "repairOrders");
        Intrinsics.checkNotNullParameter(teams, "teams");
        Intrinsics.checkNotNullParameter(lastPunchRepairOrderIds, "lastPunchRepairOrderIds");
        return new SelectPunchTypeModel(timecardId, process, title, buttonTitle, punchTypeItems, punchTypeNote, repairFacilityId, selectedPunchItem, notes, isButtonEnabled, multipleRoAndTeamClockingEnabled, repairOrders, teams, isRepairOrderEligible, lastPunchRepairOrderIds, exception);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SelectPunchTypeModel)) {
            return false;
        }
        SelectPunchTypeModel selectPunchTypeModel = (SelectPunchTypeModel) other;
        return Intrinsics.areEqual(this.timecardId, selectPunchTypeModel.timecardId) && this.process == selectPunchTypeModel.process && Intrinsics.areEqual(this.title, selectPunchTypeModel.title) && Intrinsics.areEqual(this.buttonTitle, selectPunchTypeModel.buttonTitle) && Intrinsics.areEqual(this.punchTypeItems, selectPunchTypeModel.punchTypeItems) && Intrinsics.areEqual(this.punchTypeNote, selectPunchTypeModel.punchTypeNote) && this.repairFacilityId == selectPunchTypeModel.repairFacilityId && Intrinsics.areEqual(this.selectedPunchItem, selectPunchTypeModel.selectedPunchItem) && Intrinsics.areEqual(this.notes, selectPunchTypeModel.notes) && this.isButtonEnabled == selectPunchTypeModel.isButtonEnabled && this.multipleRoAndTeamClockingEnabled == selectPunchTypeModel.multipleRoAndTeamClockingEnabled && Intrinsics.areEqual(this.repairOrders, selectPunchTypeModel.repairOrders) && Intrinsics.areEqual(this.teams, selectPunchTypeModel.teams) && this.isRepairOrderEligible == selectPunchTypeModel.isRepairOrderEligible && Intrinsics.areEqual(this.lastPunchRepairOrderIds, selectPunchTypeModel.lastPunchRepairOrderIds) && Intrinsics.areEqual(this.exception, selectPunchTypeModel.exception);
    }

    public int hashCode() {
        Long l = this.timecardId;
        int iHashCode = (((((((((((((l == null ? 0 : l.hashCode()) * 31) + this.process.hashCode()) * 31) + this.title.hashCode()) * 31) + this.buttonTitle.hashCode()) * 31) + this.punchTypeItems.hashCode()) * 31) + this.punchTypeNote.hashCode()) * 31) + Integer.hashCode(this.repairFacilityId)) * 31;
        PunchTypeItem punchTypeItem = this.selectedPunchItem;
        int iHashCode2 = (((((((((((((((iHashCode + (punchTypeItem == null ? 0 : punchTypeItem.hashCode())) * 31) + this.notes.hashCode()) * 31) + Boolean.hashCode(this.isButtonEnabled)) * 31) + Boolean.hashCode(this.multipleRoAndTeamClockingEnabled)) * 31) + this.repairOrders.hashCode()) * 31) + this.teams.hashCode()) * 31) + Boolean.hashCode(this.isRepairOrderEligible)) * 31) + this.lastPunchRepairOrderIds.hashCode()) * 31;
        Exception exc = this.exception;
        return iHashCode2 + (exc != null ? exc.hashCode() : 0);
    }

    public String toString() {
        return "SelectPunchTypeModel(timecardId=" + this.timecardId + ", process=" + this.process + ", title=" + this.title + ", buttonTitle=" + this.buttonTitle + ", punchTypeItems=" + this.punchTypeItems + ", punchTypeNote=" + this.punchTypeNote + ", repairFacilityId=" + this.repairFacilityId + ", selectedPunchItem=" + this.selectedPunchItem + ", notes=" + this.notes + ", isButtonEnabled=" + this.isButtonEnabled + ", multipleRoAndTeamClockingEnabled=" + this.multipleRoAndTeamClockingEnabled + ", repairOrders=" + this.repairOrders + ", teams=" + this.teams + ", isRepairOrderEligible=" + this.isRepairOrderEligible + ", lastPunchRepairOrderIds=" + this.lastPunchRepairOrderIds + ", exception=" + this.exception + ")";
    }

    /* JADX INFO: compiled from: SelectPunchTypeModel.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockPunch/selectPunchType/SelectPunchTypeModel$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockPunch/selectPunchType/SelectPunchTypeModel;", "timemanagement"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final KSerializer<SelectPunchTypeModel> serializer() {
            return SelectPunchTypeModel$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ SelectPunchTypeModel(int i, Long l, PunchProcessType punchProcessType, String str, String str2, List list, DropDownFieldProperty dropDownFieldProperty, int i2, PunchTypeItem punchTypeItem, FormFieldProperty formFieldProperty, boolean z, boolean z2, List list2, List list3, boolean z3, List list4, SerializationConstructorMarker serializationConstructorMarker) {
        if (354 != (i & 354)) {
            PluginExceptionsKt.throwMissingFieldException(i, 354, SelectPunchTypeModel$$serializer.INSTANCE.getDescriptor());
        }
        if ((i & 1) == 0) {
            this.timecardId = null;
        } else {
            this.timecardId = l;
        }
        this.process = punchProcessType;
        if ((i & 4) == 0) {
            this.title = "";
        } else {
            this.title = str;
        }
        if ((i & 8) == 0) {
            this.buttonTitle = "";
        } else {
            this.buttonTitle = str2;
        }
        if ((i & 16) == 0) {
            this.punchTypeItems = CollectionsKt.emptyList();
        } else {
            this.punchTypeItems = list;
        }
        this.punchTypeNote = dropDownFieldProperty;
        this.repairFacilityId = i2;
        if ((i & 128) == 0) {
            this.selectedPunchItem = null;
        } else {
            this.selectedPunchItem = punchTypeItem;
        }
        this.notes = formFieldProperty;
        if ((i & 512) == 0) {
            this.isButtonEnabled = false;
        } else {
            this.isButtonEnabled = z;
        }
        if ((i & 1024) == 0) {
            this.multipleRoAndTeamClockingEnabled = false;
        } else {
            this.multipleRoAndTeamClockingEnabled = z2;
        }
        if ((i & 2048) == 0) {
            this.repairOrders = CollectionsKt.emptyList();
        } else {
            this.repairOrders = list2;
        }
        this.teams = (i & 4096) == 0 ? CollectionsKt.emptyList() : list3;
        if ((i & 8192) == 0) {
            this.isRepairOrderEligible = false;
        } else {
            this.isRepairOrderEligible = z3;
        }
        this.lastPunchRepairOrderIds = (i & 16384) == 0 ? CollectionsKt.emptyList() : list4;
        this.exception = null;
    }

    public SelectPunchTypeModel(Long l, PunchProcessType process, String title, String buttonTitle, List<PunchTypeItem> punchTypeItems, DropDownFieldProperty<PunchTypeNote> punchTypeNote, int i, PunchTypeItem punchTypeItem, FormFieldProperty<String> notes, boolean z, boolean z2, List<TimeClockRepairOrderModel> repairOrders, List<EligibleTeam> teams, boolean z3, List<Long> lastPunchRepairOrderIds, Exception exc) {
        Intrinsics.checkNotNullParameter(process, "process");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(buttonTitle, "buttonTitle");
        Intrinsics.checkNotNullParameter(punchTypeItems, "punchTypeItems");
        Intrinsics.checkNotNullParameter(punchTypeNote, "punchTypeNote");
        Intrinsics.checkNotNullParameter(notes, "notes");
        Intrinsics.checkNotNullParameter(repairOrders, "repairOrders");
        Intrinsics.checkNotNullParameter(teams, "teams");
        Intrinsics.checkNotNullParameter(lastPunchRepairOrderIds, "lastPunchRepairOrderIds");
        this.timecardId = l;
        this.process = process;
        this.title = title;
        this.buttonTitle = buttonTitle;
        this.punchTypeItems = punchTypeItems;
        this.punchTypeNote = punchTypeNote;
        this.repairFacilityId = i;
        this.selectedPunchItem = punchTypeItem;
        this.notes = notes;
        this.isButtonEnabled = z;
        this.multipleRoAndTeamClockingEnabled = z2;
        this.repairOrders = repairOrders;
        this.teams = teams;
        this.isRepairOrderEligible = z3;
        this.lastPunchRepairOrderIds = lastPunchRepairOrderIds;
        this.exception = exc;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$timemanagement(SelectPunchTypeModel self, CompositeEncoder output, SerialDescriptor serialDesc) {
        Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
        if (output.shouldEncodeElementDefault(serialDesc, 0) || self.timecardId != null) {
            output.encodeNullableSerializableElement(serialDesc, 0, LongSerializer.INSTANCE, self.timecardId);
        }
        output.encodeSerializableElement(serialDesc, 1, lazyArr[1].getValue(), self.process);
        if (output.shouldEncodeElementDefault(serialDesc, 2) || !Intrinsics.areEqual(self.title, "")) {
            output.encodeStringElement(serialDesc, 2, self.title);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 3) || !Intrinsics.areEqual(self.buttonTitle, "")) {
            output.encodeStringElement(serialDesc, 3, self.buttonTitle);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 4) || !Intrinsics.areEqual(self.punchTypeItems, CollectionsKt.emptyList())) {
            output.encodeSerializableElement(serialDesc, 4, lazyArr[4].getValue(), self.punchTypeItems);
        }
        output.encodeSerializableElement(serialDesc, 5, lazyArr[5].getValue(), self.punchTypeNote);
        output.encodeIntElement(serialDesc, 6, self.repairFacilityId);
        if (output.shouldEncodeElementDefault(serialDesc, 7) || self.selectedPunchItem != null) {
            output.encodeNullableSerializableElement(serialDesc, 7, PunchTypeItem$$serializer.INSTANCE, self.selectedPunchItem);
        }
        output.encodeSerializableElement(serialDesc, 8, lazyArr[8].getValue(), self.notes);
        if (output.shouldEncodeElementDefault(serialDesc, 9) || self.isButtonEnabled) {
            output.encodeBooleanElement(serialDesc, 9, self.isButtonEnabled);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 10) || self.multipleRoAndTeamClockingEnabled) {
            output.encodeBooleanElement(serialDesc, 10, self.multipleRoAndTeamClockingEnabled);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 11) || !Intrinsics.areEqual(self.repairOrders, CollectionsKt.emptyList())) {
            output.encodeSerializableElement(serialDesc, 11, lazyArr[11].getValue(), self.repairOrders);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 12) || !Intrinsics.areEqual(self.teams, CollectionsKt.emptyList())) {
            output.encodeSerializableElement(serialDesc, 12, lazyArr[12].getValue(), self.teams);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 13) || self.isRepairOrderEligible) {
            output.encodeBooleanElement(serialDesc, 13, self.isRepairOrderEligible);
        }
        if (!output.shouldEncodeElementDefault(serialDesc, 14) && Intrinsics.areEqual(self.lastPunchRepairOrderIds, CollectionsKt.emptyList())) {
            return;
        }
        output.encodeSerializableElement(serialDesc, 14, lazyArr[14].getValue(), self.lastPunchRepairOrderIds);
    }

    public /* synthetic */ SelectPunchTypeModel(Long l, PunchProcessType punchProcessType, String str, String str2, List list, DropDownFieldProperty dropDownFieldProperty, int i, PunchTypeItem punchTypeItem, FormFieldProperty formFieldProperty, boolean z, boolean z2, List list2, List list3, boolean z3, List list4, Exception exc, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : l, punchProcessType, (i2 & 4) != 0 ? "" : str, (i2 & 8) != 0 ? "" : str2, (i2 & 16) != 0 ? CollectionsKt.emptyList() : list, dropDownFieldProperty, i, (i2 & 128) != 0 ? null : punchTypeItem, formFieldProperty, (i2 & 512) != 0 ? false : z, (i2 & 1024) != 0 ? false : z2, (i2 & 2048) != 0 ? CollectionsKt.emptyList() : list2, (i2 & 4096) != 0 ? CollectionsKt.emptyList() : list3, (i2 & 8192) != 0 ? false : z3, (i2 & 16384) != 0 ? CollectionsKt.emptyList() : list4, (i2 & 32768) != 0 ? null : exc);
    }

    public final Long getTimecardId() {
        return this.timecardId;
    }

    public final PunchProcessType getProcess() {
        return this.process;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getButtonTitle() {
        return this.buttonTitle;
    }

    public final List<PunchTypeItem> getPunchTypeItems() {
        return this.punchTypeItems;
    }

    public final DropDownFieldProperty<PunchTypeNote> getPunchTypeNote() {
        return this.punchTypeNote;
    }

    public final int getRepairFacilityId() {
        return this.repairFacilityId;
    }

    public final PunchTypeItem getSelectedPunchItem() {
        return this.selectedPunchItem;
    }

    public final FormFieldProperty<String> getNotes() {
        return this.notes;
    }

    public final boolean isButtonEnabled() {
        return this.isButtonEnabled;
    }

    public final boolean getMultipleRoAndTeamClockingEnabled() {
        return this.multipleRoAndTeamClockingEnabled;
    }

    public final List<TimeClockRepairOrderModel> getRepairOrders() {
        return this.repairOrders;
    }

    public final List<EligibleTeam> getTeams() {
        return this.teams;
    }

    public final boolean isRepairOrderEligible() {
        return this.isRepairOrderEligible;
    }

    public final List<Long> getLastPunchRepairOrderIds() {
        return this.lastPunchRepairOrderIds;
    }

    public final Exception getException() {
        return this.exception;
    }
}
