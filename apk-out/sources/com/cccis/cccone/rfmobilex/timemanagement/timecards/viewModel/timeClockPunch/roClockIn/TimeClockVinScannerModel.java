package com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockPunch.roClockIn;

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
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.SerializationConstructorMarker;

/* JADX INFO: compiled from: TimeClockVinScannerModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 -2\u00020\u0001:\u0002,-B7\u0012\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\b\u0002\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fBG\b\u0010\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u000b\u0010\u0011J\u000f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0006HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\bHÆ\u0003J\t\u0010\u001d\u001a\u00020\nHÆ\u0003J9\u0010\u001e\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\t\u001a\u00020\nHÆ\u0001J\u0014\u0010\u001f\u001a\u00020\n2\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010!\u001a\u00020\u000eHÖ\u0081\u0004J\n\u0010\"\u001a\u00020#HÖ\u0081\u0004J%\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020\u00002\u0006\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020*H\u0001¢\u0006\u0002\b+R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019¨\u0006."}, d2 = {"Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockPunch/roClockIn/TimeClockVinScannerModel;", "", "repairOrders", "", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockPunch/roClockIn/TimeClockRepairOrderModel;", "mode", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockPunch/roClockIn/SharedVinCaptureMode;", "roInfo", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockPunch/roClockIn/ScannedROInfo;", "multipleROAndTeamClockingEnabled", "", "<init>", "(Ljava/util/List;Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockPunch/roClockIn/SharedVinCaptureMode;Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockPunch/roClockIn/ScannedROInfo;Z)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/util/List;Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockPunch/roClockIn/SharedVinCaptureMode;Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockPunch/roClockIn/ScannedROInfo;ZLkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getRepairOrders", "()Ljava/util/List;", "getMode", "()Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockPunch/roClockIn/SharedVinCaptureMode;", "getRoInfo", "()Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockPunch/roClockIn/ScannedROInfo;", "getMultipleROAndTeamClockingEnabled", "()Z", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "toString", "", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$timemanagement", "$serializer", "Companion", "timemanagement"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Serializable
public final /* data */ class TimeClockVinScannerModel {
    private final SharedVinCaptureMode mode;
    private final boolean multipleROAndTeamClockingEnabled;
    private final List<TimeClockRepairOrderModel> repairOrders;
    private final ScannedROInfo roInfo;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Lazy<KSerializer<Object>>[] $childSerializers = {LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockPunch.roClockIn.TimeClockVinScannerModel$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return TimeClockVinScannerModel._childSerializers$_anonymous_();
        }
    }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockPunch.roClockIn.TimeClockVinScannerModel$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return TimeClockVinScannerModel._childSerializers$_anonymous_$0();
        }
    }), null, null};

    public TimeClockVinScannerModel() {
        this((List) null, (SharedVinCaptureMode) null, (ScannedROInfo) null, false, 15, (DefaultConstructorMarker) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return new ArrayListSerializer(TimeClockRepairOrderModel$$serializer.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$0() {
        return SharedVinCaptureMode.INSTANCE.serializer();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ TimeClockVinScannerModel copy$default(TimeClockVinScannerModel timeClockVinScannerModel, List list, SharedVinCaptureMode sharedVinCaptureMode, ScannedROInfo scannedROInfo, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            list = timeClockVinScannerModel.repairOrders;
        }
        if ((i & 2) != 0) {
            sharedVinCaptureMode = timeClockVinScannerModel.mode;
        }
        if ((i & 4) != 0) {
            scannedROInfo = timeClockVinScannerModel.roInfo;
        }
        if ((i & 8) != 0) {
            z = timeClockVinScannerModel.multipleROAndTeamClockingEnabled;
        }
        return timeClockVinScannerModel.copy(list, sharedVinCaptureMode, scannedROInfo, z);
    }

    public final List<TimeClockRepairOrderModel> component1() {
        return this.repairOrders;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final SharedVinCaptureMode getMode() {
        return this.mode;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final ScannedROInfo getRoInfo() {
        return this.roInfo;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getMultipleROAndTeamClockingEnabled() {
        return this.multipleROAndTeamClockingEnabled;
    }

    public final TimeClockVinScannerModel copy(List<TimeClockRepairOrderModel> repairOrders, SharedVinCaptureMode mode, ScannedROInfo roInfo, boolean multipleROAndTeamClockingEnabled) {
        Intrinsics.checkNotNullParameter(repairOrders, "repairOrders");
        Intrinsics.checkNotNullParameter(mode, "mode");
        return new TimeClockVinScannerModel(repairOrders, mode, roInfo, multipleROAndTeamClockingEnabled);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TimeClockVinScannerModel)) {
            return false;
        }
        TimeClockVinScannerModel timeClockVinScannerModel = (TimeClockVinScannerModel) other;
        return Intrinsics.areEqual(this.repairOrders, timeClockVinScannerModel.repairOrders) && this.mode == timeClockVinScannerModel.mode && Intrinsics.areEqual(this.roInfo, timeClockVinScannerModel.roInfo) && this.multipleROAndTeamClockingEnabled == timeClockVinScannerModel.multipleROAndTeamClockingEnabled;
    }

    public int hashCode() {
        int iHashCode = ((this.repairOrders.hashCode() * 31) + this.mode.hashCode()) * 31;
        ScannedROInfo scannedROInfo = this.roInfo;
        return ((iHashCode + (scannedROInfo == null ? 0 : scannedROInfo.hashCode())) * 31) + Boolean.hashCode(this.multipleROAndTeamClockingEnabled);
    }

    public String toString() {
        return "TimeClockVinScannerModel(repairOrders=" + this.repairOrders + ", mode=" + this.mode + ", roInfo=" + this.roInfo + ", multipleROAndTeamClockingEnabled=" + this.multipleROAndTeamClockingEnabled + ")";
    }

    /* JADX INFO: compiled from: TimeClockVinScannerModel.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockPunch/roClockIn/TimeClockVinScannerModel$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockPunch/roClockIn/TimeClockVinScannerModel;", "timemanagement"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final KSerializer<TimeClockVinScannerModel> serializer() {
            return TimeClockVinScannerModel$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ TimeClockVinScannerModel(int i, List list, SharedVinCaptureMode sharedVinCaptureMode, ScannedROInfo scannedROInfo, boolean z, SerializationConstructorMarker serializationConstructorMarker) {
        this.repairOrders = (i & 1) == 0 ? CollectionsKt.emptyList() : list;
        if ((i & 2) == 0) {
            this.mode = SharedVinCaptureMode.Barcode;
        } else {
            this.mode = sharedVinCaptureMode;
        }
        if ((i & 4) == 0) {
            this.roInfo = null;
        } else {
            this.roInfo = scannedROInfo;
        }
        if ((i & 8) == 0) {
            this.multipleROAndTeamClockingEnabled = false;
        } else {
            this.multipleROAndTeamClockingEnabled = z;
        }
    }

    public TimeClockVinScannerModel(List<TimeClockRepairOrderModel> repairOrders, SharedVinCaptureMode mode, ScannedROInfo scannedROInfo, boolean z) {
        Intrinsics.checkNotNullParameter(repairOrders, "repairOrders");
        Intrinsics.checkNotNullParameter(mode, "mode");
        this.repairOrders = repairOrders;
        this.mode = mode;
        this.roInfo = scannedROInfo;
        this.multipleROAndTeamClockingEnabled = z;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$timemanagement(TimeClockVinScannerModel self, CompositeEncoder output, SerialDescriptor serialDesc) {
        Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
        if (output.shouldEncodeElementDefault(serialDesc, 0) || !Intrinsics.areEqual(self.repairOrders, CollectionsKt.emptyList())) {
            output.encodeSerializableElement(serialDesc, 0, lazyArr[0].getValue(), self.repairOrders);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 1) || self.mode != SharedVinCaptureMode.Barcode) {
            output.encodeSerializableElement(serialDesc, 1, lazyArr[1].getValue(), self.mode);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 2) || self.roInfo != null) {
            output.encodeNullableSerializableElement(serialDesc, 2, ScannedROInfo$$serializer.INSTANCE, self.roInfo);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 3) || self.multipleROAndTeamClockingEnabled) {
            output.encodeBooleanElement(serialDesc, 3, self.multipleROAndTeamClockingEnabled);
        }
    }

    public /* synthetic */ TimeClockVinScannerModel(List list, SharedVinCaptureMode sharedVinCaptureMode, ScannedROInfo scannedROInfo, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? CollectionsKt.emptyList() : list, (i & 2) != 0 ? SharedVinCaptureMode.Barcode : sharedVinCaptureMode, (i & 4) != 0 ? null : scannedROInfo, (i & 8) != 0 ? false : z);
    }

    public final List<TimeClockRepairOrderModel> getRepairOrders() {
        return this.repairOrders;
    }

    public final SharedVinCaptureMode getMode() {
        return this.mode;
    }

    public final ScannedROInfo getRoInfo() {
        return this.roInfo;
    }

    public final boolean getMultipleROAndTeamClockingEnabled() {
        return this.multipleROAndTeamClockingEnabled;
    }
}
