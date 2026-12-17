package com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockPunch.roClockIn;

import com.cccis.cccone.domainObjects.rfcloud.repairer.Repairer;
import com.cccis.cccone.domainObjects.rfcloud.repairer.Repairer$$serializer;
import com.cccis.cccone.domainObjects.rfcloud.workfileSearch.WorkfileSearchResult;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.domainObjects.TimecardLaborAccount;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.domainObjects.TimecardLaborAccount$$serializer;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.domainObjects.TimecardPunchRepairOrder;
import com.cccis.cccone.xrfmobile.common.SharedAppViewModel;
import com.cccis.cccone.xrfmobile.common.workfileSearch.WorkfileSearchItemModel;
import com.cccis.cccone.xrfmobile.common.workfileSearch.WorkfileSearchItemModel$$serializer;
import com.cccis.cccone.xrfmobile.core.ui.componentModel.DropDownFieldProperty;
import com.cccis.cccone.xrfmobile.core.ui.componentModel.PickerItem;
import java.util.ArrayList;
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
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;

/* JADX INFO: compiled from: TimeClockRepairOrderModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b$\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 V2\u00020\u0001:\u0002VWB_\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u0005\u0012\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\r0\u0010¢\u0006\u0004\b\u0011\u0010\u0012Bs\b\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0014\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\n\u001a\u00020\u0005\u0012\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\u000e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u0010\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016¢\u0006\u0004\b\u0011\u0010\u0017J\t\u0010A\u001a\u00020\u0003HÆ\u0003J\t\u0010B\u001a\u00020\u0005HÆ\u0003J\t\u0010C\u001a\u00020\u0007HÆ\u0003J\t\u0010D\u001a\u00020\tHÆ\u0003J\t\u0010E\u001a\u00020\u0005HÆ\u0003J\u000f\u0010F\u001a\b\u0012\u0004\u0012\u00020\r0\fHÆ\u0003J\u000b\u0010G\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000f\u0010H\u001a\b\u0012\u0004\u0012\u00020\r0\u0010HÆ\u0003Jg\u0010I\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u00052\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r2\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\r0\u0010HÆ\u0001J\u0014\u0010J\u001a\u00020\u00052\b\u0010K\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010L\u001a\u00020\u0014HÖ\u0081\u0004J\n\u0010M\u001a\u00020*HÖ\u0081\u0004J%\u0010N\u001a\u00020O2\u0006\u0010P\u001a\u00020\u00002\u0006\u0010Q\u001a\u00020R2\u0006\u0010S\u001a\u00020TH\u0001¢\u0006\u0002\bUR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\u001aR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0011\u0010\n\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u001aR\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0017\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\r0\u0010¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0011\u0010%\u001a\u00020&8F¢\u0006\u0006\u001a\u0004\b'\u0010(R\u0011\u0010)\u001a\u00020*8F¢\u0006\u0006\u001a\u0004\b+\u0010,R\u0011\u0010-\u001a\u00020*8F¢\u0006\u0006\u001a\u0004\b.\u0010,R\u0011\u0010/\u001a\u00020*8F¢\u0006\u0006\u001a\u0004\b0\u0010,R\u0011\u00101\u001a\u00020*8F¢\u0006\u0006\u001a\u0004\b2\u0010,R\u0011\u00103\u001a\u00020*8F¢\u0006\u0006\u001a\u0004\b4\u0010,R\u0011\u00105\u001a\u00020*8F¢\u0006\u0006\u001a\u0004\b6\u0010,R\u0011\u00107\u001a\u00020*8F¢\u0006\u0006\u001a\u0004\b8\u0010,R\u0011\u00109\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b9\u0010\u001aR\u0011\u0010:\u001a\u00020\u00148F¢\u0006\u0006\u001a\u0004\b;\u0010<R\u0013\u0010=\u001a\u0004\u0018\u00010*8F¢\u0006\u0006\u001a\u0004\b>\u0010,R\u0013\u0010?\u001a\u0004\u0018\u00010*8F¢\u0006\u0006\u001a\u0004\b@\u0010,¨\u0006X"}, d2 = {"Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockPunch/roClockIn/TimeClockRepairOrderModel;", "", "repairer", "Lcom/cccis/cccone/domainObjects/rfcloud/repairer/Repairer;", "isSelected", "", "imageLoadState", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockPunch/roClockIn/ImageLoadState;", "searchItem", "Lcom/cccis/cccone/xrfmobile/common/workfileSearch/WorkfileSearchItemModel;", "isAssignedToCurrentUser", "laborAccounts", "", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/TimecardLaborAccount;", "selectedLaborAccount", "laborTypeDropDownModel", "Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/DropDownFieldProperty;", "<init>", "(Lcom/cccis/cccone/domainObjects/rfcloud/repairer/Repairer;ZLcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockPunch/roClockIn/ImageLoadState;Lcom/cccis/cccone/xrfmobile/common/workfileSearch/WorkfileSearchItemModel;ZLjava/util/List;Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/TimecardLaborAccount;Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/DropDownFieldProperty;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILcom/cccis/cccone/domainObjects/rfcloud/repairer/Repairer;ZLcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockPunch/roClockIn/ImageLoadState;Lcom/cccis/cccone/xrfmobile/common/workfileSearch/WorkfileSearchItemModel;ZLjava/util/List;Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/TimecardLaborAccount;Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/DropDownFieldProperty;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getRepairer", "()Lcom/cccis/cccone/domainObjects/rfcloud/repairer/Repairer;", "()Z", "getImageLoadState", "()Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockPunch/roClockIn/ImageLoadState;", "getSearchItem", "()Lcom/cccis/cccone/xrfmobile/common/workfileSearch/WorkfileSearchItemModel;", "getLaborAccounts", "()Ljava/util/List;", "getSelectedLaborAccount", "()Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/TimecardLaborAccount;", "getLaborTypeDropDownModel", "()Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/DropDownFieldProperty;", "id", "", "getId", "()J", "ownerName", "", "getOwnerName", "()Ljava/lang/String;", "jobNumber", "getJobNumber", "firstName", "getFirstName", "lastNameOrCompanyName", "getLastNameOrCompanyName", "truncatedJobNumber", "getTruncatedJobNumber", "vehicleDetails", "getVehicleDetails", "estimatorDetails", "getEstimatorDetails", "isEstimator", "workerId", "getWorkerId", "()I", "primaryPhotoGuid", "getPrimaryPhotoGuid", "repairOrderNumber", "getRepairOrderNumber", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$timemanagement", "Companion", "$serializer", "timemanagement"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Serializable
public final /* data */ class TimeClockRepairOrderModel {
    private final ImageLoadState imageLoadState;
    private final boolean isAssignedToCurrentUser;
    private final boolean isSelected;
    private final List<TimecardLaborAccount> laborAccounts;
    private final DropDownFieldProperty<TimecardLaborAccount> laborTypeDropDownModel;
    private final Repairer repairer;
    private final WorkfileSearchItemModel searchItem;
    private final TimecardLaborAccount selectedLaborAccount;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Lazy<KSerializer<Object>>[] $childSerializers = {null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockPunch.roClockIn.TimeClockRepairOrderModel$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return TimeClockRepairOrderModel._childSerializers$_anonymous_();
        }
    }), null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockPunch.roClockIn.TimeClockRepairOrderModel$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return TimeClockRepairOrderModel._childSerializers$_anonymous_$0();
        }
    }), null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockPunch.roClockIn.TimeClockRepairOrderModel$$ExternalSyntheticLambda2
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return TimeClockRepairOrderModel._childSerializers$_anonymous_$1();
        }
    })};

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return ImageLoadState.INSTANCE.serializer();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$0() {
        return new ArrayListSerializer(TimecardLaborAccount$$serializer.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$1() {
        return DropDownFieldProperty.INSTANCE.serializer(TimecardLaborAccount$$serializer.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ TimeClockRepairOrderModel copy$default(TimeClockRepairOrderModel timeClockRepairOrderModel, Repairer repairer, boolean z, ImageLoadState imageLoadState, WorkfileSearchItemModel workfileSearchItemModel, boolean z2, List list, TimecardLaborAccount timecardLaborAccount, DropDownFieldProperty dropDownFieldProperty, int i, Object obj) {
        if ((i & 1) != 0) {
            repairer = timeClockRepairOrderModel.repairer;
        }
        if ((i & 2) != 0) {
            z = timeClockRepairOrderModel.isSelected;
        }
        if ((i & 4) != 0) {
            imageLoadState = timeClockRepairOrderModel.imageLoadState;
        }
        if ((i & 8) != 0) {
            workfileSearchItemModel = timeClockRepairOrderModel.searchItem;
        }
        if ((i & 16) != 0) {
            z2 = timeClockRepairOrderModel.isAssignedToCurrentUser;
        }
        if ((i & 32) != 0) {
            list = timeClockRepairOrderModel.laborAccounts;
        }
        if ((i & 64) != 0) {
            timecardLaborAccount = timeClockRepairOrderModel.selectedLaborAccount;
        }
        if ((i & 128) != 0) {
            dropDownFieldProperty = timeClockRepairOrderModel.laborTypeDropDownModel;
        }
        TimecardLaborAccount timecardLaborAccount2 = timecardLaborAccount;
        DropDownFieldProperty dropDownFieldProperty2 = dropDownFieldProperty;
        boolean z3 = z2;
        List list2 = list;
        return timeClockRepairOrderModel.copy(repairer, z, imageLoadState, workfileSearchItemModel, z3, list2, timecardLaborAccount2, dropDownFieldProperty2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Repairer getRepairer() {
        return this.repairer;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getIsSelected() {
        return this.isSelected;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final ImageLoadState getImageLoadState() {
        return this.imageLoadState;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final WorkfileSearchItemModel getSearchItem() {
        return this.searchItem;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getIsAssignedToCurrentUser() {
        return this.isAssignedToCurrentUser;
    }

    public final List<TimecardLaborAccount> component6() {
        return this.laborAccounts;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final TimecardLaborAccount getSelectedLaborAccount() {
        return this.selectedLaborAccount;
    }

    public final DropDownFieldProperty<TimecardLaborAccount> component8() {
        return this.laborTypeDropDownModel;
    }

    public final TimeClockRepairOrderModel copy(Repairer repairer, boolean isSelected, ImageLoadState imageLoadState, WorkfileSearchItemModel searchItem, boolean isAssignedToCurrentUser, List<TimecardLaborAccount> laborAccounts, TimecardLaborAccount selectedLaborAccount, DropDownFieldProperty<TimecardLaborAccount> laborTypeDropDownModel) {
        Intrinsics.checkNotNullParameter(repairer, "repairer");
        Intrinsics.checkNotNullParameter(imageLoadState, "imageLoadState");
        Intrinsics.checkNotNullParameter(searchItem, "searchItem");
        Intrinsics.checkNotNullParameter(laborAccounts, "laborAccounts");
        Intrinsics.checkNotNullParameter(laborTypeDropDownModel, "laborTypeDropDownModel");
        return new TimeClockRepairOrderModel(repairer, isSelected, imageLoadState, searchItem, isAssignedToCurrentUser, laborAccounts, selectedLaborAccount, laborTypeDropDownModel);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TimeClockRepairOrderModel)) {
            return false;
        }
        TimeClockRepairOrderModel timeClockRepairOrderModel = (TimeClockRepairOrderModel) other;
        return Intrinsics.areEqual(this.repairer, timeClockRepairOrderModel.repairer) && this.isSelected == timeClockRepairOrderModel.isSelected && Intrinsics.areEqual(this.imageLoadState, timeClockRepairOrderModel.imageLoadState) && Intrinsics.areEqual(this.searchItem, timeClockRepairOrderModel.searchItem) && this.isAssignedToCurrentUser == timeClockRepairOrderModel.isAssignedToCurrentUser && Intrinsics.areEqual(this.laborAccounts, timeClockRepairOrderModel.laborAccounts) && Intrinsics.areEqual(this.selectedLaborAccount, timeClockRepairOrderModel.selectedLaborAccount) && Intrinsics.areEqual(this.laborTypeDropDownModel, timeClockRepairOrderModel.laborTypeDropDownModel);
    }

    public int hashCode() {
        int iHashCode = ((((((((((this.repairer.hashCode() * 31) + Boolean.hashCode(this.isSelected)) * 31) + this.imageLoadState.hashCode()) * 31) + this.searchItem.hashCode()) * 31) + Boolean.hashCode(this.isAssignedToCurrentUser)) * 31) + this.laborAccounts.hashCode()) * 31;
        TimecardLaborAccount timecardLaborAccount = this.selectedLaborAccount;
        return ((iHashCode + (timecardLaborAccount == null ? 0 : timecardLaborAccount.hashCode())) * 31) + this.laborTypeDropDownModel.hashCode();
    }

    public String toString() {
        return "TimeClockRepairOrderModel(repairer=" + this.repairer + ", isSelected=" + this.isSelected + ", imageLoadState=" + this.imageLoadState + ", searchItem=" + this.searchItem + ", isAssignedToCurrentUser=" + this.isAssignedToCurrentUser + ", laborAccounts=" + this.laborAccounts + ", selectedLaborAccount=" + this.selectedLaborAccount + ", laborTypeDropDownModel=" + this.laborTypeDropDownModel + ")";
    }

    public /* synthetic */ TimeClockRepairOrderModel(int i, Repairer repairer, boolean z, ImageLoadState imageLoadState, WorkfileSearchItemModel workfileSearchItemModel, boolean z2, List list, TimecardLaborAccount timecardLaborAccount, DropDownFieldProperty dropDownFieldProperty, SerializationConstructorMarker serializationConstructorMarker) {
        if (137 != (i & 137)) {
            PluginExceptionsKt.throwMissingFieldException(i, 137, TimeClockRepairOrderModel$$serializer.INSTANCE.getDescriptor());
        }
        this.repairer = repairer;
        if ((i & 2) == 0) {
            this.isSelected = false;
        } else {
            this.isSelected = z;
        }
        if ((i & 4) == 0) {
            this.imageLoadState = ImageLoadState.Idle.INSTANCE;
        } else {
            this.imageLoadState = imageLoadState;
        }
        this.searchItem = workfileSearchItemModel;
        if ((i & 16) == 0) {
            this.isAssignedToCurrentUser = false;
        } else {
            this.isAssignedToCurrentUser = z2;
        }
        if ((i & 32) == 0) {
            this.laborAccounts = CollectionsKt.emptyList();
        } else {
            this.laborAccounts = list;
        }
        if ((i & 64) == 0) {
            this.selectedLaborAccount = null;
        } else {
            this.selectedLaborAccount = timecardLaborAccount;
        }
        this.laborTypeDropDownModel = dropDownFieldProperty;
    }

    public TimeClockRepairOrderModel(Repairer repairer, boolean z, ImageLoadState imageLoadState, WorkfileSearchItemModel searchItem, boolean z2, List<TimecardLaborAccount> laborAccounts, TimecardLaborAccount timecardLaborAccount, DropDownFieldProperty<TimecardLaborAccount> laborTypeDropDownModel) {
        Intrinsics.checkNotNullParameter(repairer, "repairer");
        Intrinsics.checkNotNullParameter(imageLoadState, "imageLoadState");
        Intrinsics.checkNotNullParameter(searchItem, "searchItem");
        Intrinsics.checkNotNullParameter(laborAccounts, "laborAccounts");
        Intrinsics.checkNotNullParameter(laborTypeDropDownModel, "laborTypeDropDownModel");
        this.repairer = repairer;
        this.isSelected = z;
        this.imageLoadState = imageLoadState;
        this.searchItem = searchItem;
        this.isAssignedToCurrentUser = z2;
        this.laborAccounts = laborAccounts;
        this.selectedLaborAccount = timecardLaborAccount;
        this.laborTypeDropDownModel = laborTypeDropDownModel;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$timemanagement(TimeClockRepairOrderModel self, CompositeEncoder output, SerialDescriptor serialDesc) {
        Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
        output.encodeSerializableElement(serialDesc, 0, Repairer$$serializer.INSTANCE, self.repairer);
        if (output.shouldEncodeElementDefault(serialDesc, 1) || self.isSelected) {
            output.encodeBooleanElement(serialDesc, 1, self.isSelected);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 2) || !Intrinsics.areEqual(self.imageLoadState, ImageLoadState.Idle.INSTANCE)) {
            output.encodeSerializableElement(serialDesc, 2, lazyArr[2].getValue(), self.imageLoadState);
        }
        output.encodeSerializableElement(serialDesc, 3, WorkfileSearchItemModel$$serializer.INSTANCE, self.searchItem);
        if (output.shouldEncodeElementDefault(serialDesc, 4) || self.isAssignedToCurrentUser) {
            output.encodeBooleanElement(serialDesc, 4, self.isAssignedToCurrentUser);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 5) || !Intrinsics.areEqual(self.laborAccounts, CollectionsKt.emptyList())) {
            output.encodeSerializableElement(serialDesc, 5, lazyArr[5].getValue(), self.laborAccounts);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 6) || self.selectedLaborAccount != null) {
            output.encodeNullableSerializableElement(serialDesc, 6, TimecardLaborAccount$$serializer.INSTANCE, self.selectedLaborAccount);
        }
        output.encodeSerializableElement(serialDesc, 7, lazyArr[7].getValue(), self.laborTypeDropDownModel);
    }

    public final Repairer getRepairer() {
        return this.repairer;
    }

    public final boolean isSelected() {
        return this.isSelected;
    }

    public /* synthetic */ TimeClockRepairOrderModel(Repairer repairer, boolean z, ImageLoadState.Idle idle, WorkfileSearchItemModel workfileSearchItemModel, boolean z2, List list, TimecardLaborAccount timecardLaborAccount, DropDownFieldProperty dropDownFieldProperty, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(repairer, (i & 2) != 0 ? false : z, (i & 4) != 0 ? ImageLoadState.Idle.INSTANCE : idle, workfileSearchItemModel, (i & 16) != 0 ? false : z2, (i & 32) != 0 ? CollectionsKt.emptyList() : list, (i & 64) != 0 ? null : timecardLaborAccount, dropDownFieldProperty);
    }

    public final ImageLoadState getImageLoadState() {
        return this.imageLoadState;
    }

    public final WorkfileSearchItemModel getSearchItem() {
        return this.searchItem;
    }

    public final boolean isAssignedToCurrentUser() {
        return this.isAssignedToCurrentUser;
    }

    public final List<TimecardLaborAccount> getLaborAccounts() {
        return this.laborAccounts;
    }

    public final TimecardLaborAccount getSelectedLaborAccount() {
        return this.selectedLaborAccount;
    }

    public final DropDownFieldProperty<TimecardLaborAccount> getLaborTypeDropDownModel() {
        return this.laborTypeDropDownModel;
    }

    public final long getId() {
        return this.searchItem.getId();
    }

    public final String getOwnerName() {
        return this.searchItem.getOwnerName();
    }

    public final String getJobNumber() {
        return this.searchItem.getJobNumber();
    }

    public final String getFirstName() {
        return this.searchItem.getFirstName();
    }

    public final String getLastNameOrCompanyName() {
        return this.searchItem.getLastNameOrCompany();
    }

    public final String getTruncatedJobNumber() {
        return this.searchItem.getTruncatedJobNumber();
    }

    public final String getVehicleDetails() {
        return this.searchItem.getVehicleDetails();
    }

    public final String getEstimatorDetails() {
        return this.searchItem.getEstimatorInitials();
    }

    public final boolean isEstimator() {
        return this.searchItem.isEstimator();
    }

    public final int getWorkerId() {
        return this.searchItem.getWorkerId();
    }

    public final String getPrimaryPhotoGuid() {
        return this.searchItem.getPrimaryPhotoGuid();
    }

    public final String getRepairOrderNumber() {
        return this.searchItem.getRepairOrderNumber();
    }

    /* JADX INFO: compiled from: TimeClockRepairOrderModel.kt */
    @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J<\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\b\b\u0002\u0010\r\u001a\u00020\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\fJ\u000e\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0005J\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00050\u0014¨\u0006\u0015"}, d2 = {"Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockPunch/roClockIn/TimeClockRepairOrderModel$Companion;", "", "<init>", "()V", "fromWorkfileSearchResult", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockPunch/roClockIn/TimeClockRepairOrderModel;", "result", "Lcom/cccis/cccone/domainObjects/rfcloud/workfileSearch/WorkfileSearchResult;", "appViewModel", "Lcom/cccis/cccone/xrfmobile/common/SharedAppViewModel;", "laborAccounts", "", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/TimecardLaborAccount;", "isAssignedToCurrentUser", "", "selectedLaborAccount", "toTimecardPunchRepairOrder", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/TimecardPunchRepairOrder;", "model", "serializer", "Lkotlinx/serialization/KSerializer;", "timemanagement"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final KSerializer<TimeClockRepairOrderModel> serializer() {
            return TimeClockRepairOrderModel$$serializer.INSTANCE;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ TimeClockRepairOrderModel fromWorkfileSearchResult$default(Companion companion, WorkfileSearchResult workfileSearchResult, SharedAppViewModel sharedAppViewModel, List list, boolean z, TimecardLaborAccount timecardLaborAccount, int i, Object obj) {
            if ((i & 4) != 0) {
                list = CollectionsKt.emptyList();
            }
            List list2 = list;
            if ((i & 8) != 0) {
                z = false;
            }
            boolean z2 = z;
            if ((i & 16) != 0) {
                timecardLaborAccount = null;
            }
            return companion.fromWorkfileSearchResult(workfileSearchResult, sharedAppViewModel, list2, z2, timecardLaborAccount);
        }

        public final TimeClockRepairOrderModel fromWorkfileSearchResult(WorkfileSearchResult result, SharedAppViewModel appViewModel, List<TimecardLaborAccount> laborAccounts, boolean isAssignedToCurrentUser, TimecardLaborAccount selectedLaborAccount) {
            PickerItem pickerItem;
            Intrinsics.checkNotNullParameter(result, "result");
            Intrinsics.checkNotNullParameter(appViewModel, "appViewModel");
            Intrinsics.checkNotNullParameter(laborAccounts, "laborAccounts");
            ArrayList arrayList = new ArrayList();
            for (TimecardLaborAccount timecardLaborAccount : laborAccounts) {
                Integer id = timecardLaborAccount.getId();
                if (id != null) {
                    id.intValue();
                    String strValueOf = String.valueOf(timecardLaborAccount.getId().intValue());
                    String name = timecardLaborAccount.getName();
                    boolean z = false;
                    if (selectedLaborAccount != null) {
                        int iIntValue = timecardLaborAccount.getId().intValue();
                        Integer id2 = selectedLaborAccount.getId();
                        if (id2 != null && iIntValue == id2.intValue()) {
                            z = true;
                        }
                    }
                    pickerItem = new PickerItem(strValueOf, name, timecardLaborAccount, z);
                } else {
                    pickerItem = null;
                }
                if (pickerItem != null) {
                    arrayList.add(pickerItem);
                }
            }
            DropDownFieldProperty dropDownFieldProperty = new DropDownFieldProperty("laborType", "Labor Type *", null, "Labor Type *", arrayList, true, true, false, false, true, null);
            return new TimeClockRepairOrderModel(appViewModel.getRepairer(), false, (ImageLoadState) null, WorkfileSearchItemModel.INSTANCE.fromWorkfileSearchResult(result, appViewModel.getWorkerID(), appViewModel.getRepairer().getIsEstimatingOnly()), isAssignedToCurrentUser, (List) laborAccounts, selectedLaborAccount, dropDownFieldProperty, 6, (DefaultConstructorMarker) null);
        }

        public final TimecardPunchRepairOrder toTimecardPunchRepairOrder(TimeClockRepairOrderModel model) {
            String name;
            Intrinsics.checkNotNullParameter(model, "model");
            long id = model.getId();
            String repairOrderNumber = model.getRepairOrderNumber();
            if (repairOrderNumber == null) {
                repairOrderNumber = "";
            }
            TimecardLaborAccount selectedLaborAccount = model.getSelectedLaborAccount();
            Integer id2 = selectedLaborAccount != null ? selectedLaborAccount.getId() : null;
            TimecardLaborAccount selectedLaborAccount2 = model.getSelectedLaborAccount();
            return new TimecardPunchRepairOrder(id, repairOrderNumber, id2, (selectedLaborAccount2 == null || (name = selectedLaborAccount2.getName()) == null) ? "" : name);
        }
    }
}
