package com.cccis.cccone.views.workFile.areas.vehicleOption.viewModels;

import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.cccis.cccone.p002domainobjects.vehicleOption.VehicleOption;
import com.cccis.cccone.p002domainobjects.vehicleOption.VehicleOptionType;
import com.google.firebase.perf.util.Constants;
import io.ktor.http.LinkHeader;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: VehicleOptionsGroupModel.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0010\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u000e\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020\u0007J\u000e\u0010+\u001a\u00020)2\u0006\u0010*\u001a\u00020\u0007J\u000e\u0010,\u001a\u00020)2\u0006\u0010-\u001a\u00020\u0000J\u0010\u0010.\u001a\u00020)2\u0006\u0010/\u001a\u00020\u0007H\u0002J\u000e\u00100\u001a\u00020)2\u0006\u00101\u001a\u00020\u0000J\u0010\u00102\u001a\u00020)2\u0006\u00103\u001a\u00020\u0007H\u0002J\t\u00104\u001a\u00020\u0003HÆ\u0003J\u000b\u00105\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u00106\u001a\u00020\u0007HÆ\u0003J)\u00107\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0014\u00108\u001a\u00020\u00072\b\u00109\u001a\u0004\u0018\u00010:HÖ\u0083\u0004J\n\u0010;\u001a\u00020<HÖ\u0081\u0004J\n\u0010=\u001a\u00020\u0014HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0013\u001a\u00020\u0014¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0017\u001a\u00020\u0014¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0016R\u0011\u0010\u0019\u001a\u00020\u001a¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u001a\u0010\u001d\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0010\"\u0004\b\u001e\u0010\u0012R\u001a\u0010\u001f\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u0010\"\u0004\b \u0010\u0012R\u0014\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00070\"X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00070$¢\u0006\b\n\u0000\u001a\u0004\b#\u0010%R\u0014\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00070\"X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00070$¢\u0006\b\n\u0000\u001a\u0004\b'\u0010%¨\u0006>"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/vehicleOption/viewModels/VehicleOptionModel;", "Landroidx/lifecycle/ViewModel;", "domainObj", "Lcom/cccis/cccone/domainobjects/vehicleOption/VehicleOption;", "group", "Lcom/cccis/cccone/views/workFile/areas/vehicleOption/viewModels/VehicleOptionsGroupModel;", Constants.ENABLE_DISABLE, "", "<init>", "(Lcom/cccis/cccone/domainobjects/vehicleOption/VehicleOption;Lcom/cccis/cccone/views/workFile/areas/vehicleOption/viewModels/VehicleOptionsGroupModel;Z)V", "getDomainObj", "()Lcom/cccis/cccone/domainobjects/vehicleOption/VehicleOption;", "getGroup", "()Lcom/cccis/cccone/views/workFile/areas/vehicleOption/viewModels/VehicleOptionsGroupModel;", "setGroup", "(Lcom/cccis/cccone/views/workFile/areas/vehicleOption/viewModels/VehicleOptionsGroupModel;)V", "()Z", "setEnabled", "(Z)V", LinkHeader.Parameters.Title, "", "getTitle", "()Ljava/lang/String;", "code", "getCode", "type", "Lcom/cccis/cccone/domainobjects/vehicleOption/VehicleOptionType;", "getType", "()Lcom/cccis/cccone/domainobjects/vehicleOption/VehicleOptionType;", "isSelected", "setSelected", "isInstalled", "setInstalled", "_isSelectedFlow", "Lkotlinx/coroutines/flow/MutableStateFlow;", "isSelectedFlow", "Lkotlinx/coroutines/flow/StateFlow;", "()Lkotlinx/coroutines/flow/StateFlow;", "_isEnabledFlow", "isEnabledFlow", "onAvailabilityUpdated", "", "value", "onOptionCheckUpdated", "subscribeToRelatedOption", "relatedModel", "onRelatedOptionChanged", "isRelationSelected", "subscribeToExclusiveOption", "excludedModel", "onExcludedOptionChanged", "isExclusionSelected", "component1", "component2", "component3", "copy", "equals", "other", "", "hashCode", "", "toString", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class VehicleOptionModel extends ViewModel {
    public static final int $stable = 8;
    private final MutableStateFlow<Boolean> _isEnabledFlow;
    private final MutableStateFlow<Boolean> _isSelectedFlow;
    private final String code;
    private final VehicleOption domainObj;
    private VehicleOptionsGroupModel group;
    private boolean isEnabled;
    private final StateFlow<Boolean> isEnabledFlow;
    private boolean isInstalled;
    private boolean isSelected;
    private final StateFlow<Boolean> isSelectedFlow;
    private final String title;
    private final VehicleOptionType type;

    public static /* synthetic */ VehicleOptionModel copy$default(VehicleOptionModel vehicleOptionModel, VehicleOption vehicleOption, VehicleOptionsGroupModel vehicleOptionsGroupModel, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            vehicleOption = vehicleOptionModel.domainObj;
        }
        if ((i & 2) != 0) {
            vehicleOptionsGroupModel = vehicleOptionModel.group;
        }
        if ((i & 4) != 0) {
            z = vehicleOptionModel.isEnabled;
        }
        return vehicleOptionModel.copy(vehicleOption, vehicleOptionsGroupModel, z);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final VehicleOption getDomainObj() {
        return this.domainObj;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final VehicleOptionsGroupModel getGroup() {
        return this.group;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getIsEnabled() {
        return this.isEnabled;
    }

    public final VehicleOptionModel copy(VehicleOption domainObj, VehicleOptionsGroupModel group, boolean isEnabled) {
        Intrinsics.checkNotNullParameter(domainObj, "domainObj");
        return new VehicleOptionModel(domainObj, group, isEnabled);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VehicleOptionModel)) {
            return false;
        }
        VehicleOptionModel vehicleOptionModel = (VehicleOptionModel) other;
        return Intrinsics.areEqual(this.domainObj, vehicleOptionModel.domainObj) && Intrinsics.areEqual(this.group, vehicleOptionModel.group) && this.isEnabled == vehicleOptionModel.isEnabled;
    }

    public int hashCode() {
        int iHashCode = this.domainObj.hashCode() * 31;
        VehicleOptionsGroupModel vehicleOptionsGroupModel = this.group;
        return ((iHashCode + (vehicleOptionsGroupModel == null ? 0 : vehicleOptionsGroupModel.hashCode())) * 31) + Boolean.hashCode(this.isEnabled);
    }

    public String toString() {
        return "VehicleOptionModel(domainObj=" + this.domainObj + ", group=" + this.group + ", isEnabled=" + this.isEnabled + ")";
    }

    public VehicleOptionModel(VehicleOption domainObj, VehicleOptionsGroupModel vehicleOptionsGroupModel, boolean z) {
        Intrinsics.checkNotNullParameter(domainObj, "domainObj");
        this.domainObj = domainObj;
        this.group = vehicleOptionsGroupModel;
        this.isEnabled = z;
        this.title = domainObj.getDisplayString();
        this.code = domainObj.getCode();
        this.type = domainObj.getType();
        this.isSelected = domainObj.isSelected();
        this.isInstalled = domainObj.isInstalled();
        MutableStateFlow<Boolean> MutableStateFlow = StateFlowKt.MutableStateFlow(Boolean.valueOf(this.isSelected));
        this._isSelectedFlow = MutableStateFlow;
        this.isSelectedFlow = FlowKt.asStateFlow(MutableStateFlow);
        MutableStateFlow<Boolean> MutableStateFlow2 = StateFlowKt.MutableStateFlow(Boolean.valueOf(this.isEnabled));
        this._isEnabledFlow = MutableStateFlow2;
        this.isEnabledFlow = FlowKt.asStateFlow(MutableStateFlow2);
    }

    public /* synthetic */ VehicleOptionModel(VehicleOption vehicleOption, VehicleOptionsGroupModel vehicleOptionsGroupModel, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(vehicleOption, (i & 2) != 0 ? null : vehicleOptionsGroupModel, (i & 4) != 0 ? true : z);
    }

    public final VehicleOption getDomainObj() {
        return this.domainObj;
    }

    public final VehicleOptionsGroupModel getGroup() {
        return this.group;
    }

    public final void setGroup(VehicleOptionsGroupModel vehicleOptionsGroupModel) {
        this.group = vehicleOptionsGroupModel;
    }

    public final boolean isEnabled() {
        return this.isEnabled;
    }

    public final void setEnabled(boolean z) {
        this.isEnabled = z;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getCode() {
        return this.code;
    }

    public final VehicleOptionType getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: isSelected, reason: from getter */
    public final boolean getIsSelected() {
        return this.isSelected;
    }

    public final void setSelected(boolean z) {
        this.isSelected = z;
    }

    /* JADX INFO: renamed from: isInstalled, reason: from getter */
    public final boolean getIsInstalled() {
        return this.isInstalled;
    }

    public final void setInstalled(boolean z) {
        this.isInstalled = z;
    }

    public final StateFlow<Boolean> isSelectedFlow() {
        return this.isSelectedFlow;
    }

    public final StateFlow<Boolean> isEnabledFlow() {
        return this.isEnabledFlow;
    }

    public final void onAvailabilityUpdated(boolean value) {
        this.isEnabled = value;
        this._isEnabledFlow.setValue(Boolean.valueOf(value));
    }

    public final void onOptionCheckUpdated(boolean value) {
        this.isSelected = value;
        this._isSelectedFlow.setValue(Boolean.valueOf(value));
        VehicleOptionsGroupModel vehicleOptionsGroupModel = this.group;
        if (vehicleOptionsGroupModel != null) {
            vehicleOptionsGroupModel.onOptionSelectionChanged(this.isSelected, this.code);
        }
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.workFile.areas.vehicleOption.viewModels.VehicleOptionModel$subscribeToRelatedOption$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: VehicleOptionsGroupModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.workFile.areas.vehicleOption.viewModels.VehicleOptionModel$subscribeToRelatedOption$1", f = "VehicleOptionsGroupModel.kt", i = {}, l = {45}, m = "invokeSuspend", n = {}, nl = {-1}, s = {}, v = 2)
    static final class C11901 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ VehicleOptionModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C11901(VehicleOptionModel vehicleOptionModel, Continuation<? super C11901> continuation) {
            super(2, continuation);
            this.this$0 = vehicleOptionModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return VehicleOptionModel.this.new C11901(this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C11901) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                StateFlow<Boolean> stateFlowIsSelectedFlow = VehicleOptionModel.this.isSelectedFlow();
                final VehicleOptionModel vehicleOptionModel = this.this$0;
                this.label = 1;
                if (stateFlowIsSelectedFlow.collect(new FlowCollector() { // from class: com.cccis.cccone.views.workFile.areas.vehicleOption.viewModels.VehicleOptionModel.subscribeToRelatedOption.1.1
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit(((Boolean) obj2).booleanValue(), (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(boolean z, Continuation<? super Unit> continuation) {
                        VehicleOptionsGroupModel group = vehicleOptionModel.getGroup();
                        if (group != null && !group.isLoadingOptions()) {
                            vehicleOptionModel.onRelatedOptionChanged(z);
                        }
                        return Unit.INSTANCE;
                    }
                }, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            throw new KotlinNothingValueException();
        }
    }

    public final void subscribeToRelatedOption(VehicleOptionModel relatedModel) {
        Intrinsics.checkNotNullParameter(relatedModel, "relatedModel");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, relatedModel.new C11901(this, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onRelatedOptionChanged(boolean isRelationSelected) {
        if (!isRelationSelected || this.isSelected) {
            return;
        }
        onOptionCheckUpdated(true);
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.workFile.areas.vehicleOption.viewModels.VehicleOptionModel$subscribeToExclusiveOption$1, reason: invalid class name */
    /* JADX INFO: compiled from: VehicleOptionsGroupModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.workFile.areas.vehicleOption.viewModels.VehicleOptionModel$subscribeToExclusiveOption$1", f = "VehicleOptionsGroupModel.kt", i = {}, l = {57}, m = "invokeSuspend", n = {}, nl = {-1}, s = {}, v = 2)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ VehicleOptionModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(VehicleOptionModel vehicleOptionModel, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = vehicleOptionModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return VehicleOptionModel.this.new AnonymousClass1(this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                StateFlow<Boolean> stateFlowIsSelectedFlow = VehicleOptionModel.this.isSelectedFlow();
                final VehicleOptionModel vehicleOptionModel = this.this$0;
                this.label = 1;
                if (stateFlowIsSelectedFlow.collect(new FlowCollector() { // from class: com.cccis.cccone.views.workFile.areas.vehicleOption.viewModels.VehicleOptionModel.subscribeToExclusiveOption.1.1
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit(((Boolean) obj2).booleanValue(), (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(boolean z, Continuation<? super Unit> continuation) {
                        VehicleOptionsGroupModel group = vehicleOptionModel.getGroup();
                        if (group != null && !group.isLoadingOptions()) {
                            vehicleOptionModel.onExcludedOptionChanged(z);
                        }
                        return Unit.INSTANCE;
                    }
                }, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            throw new KotlinNothingValueException();
        }
    }

    public final void subscribeToExclusiveOption(VehicleOptionModel excludedModel) {
        Intrinsics.checkNotNullParameter(excludedModel, "excludedModel");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, excludedModel.new AnonymousClass1(this, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onExcludedOptionChanged(boolean isExclusionSelected) {
        if (isExclusionSelected && this.isSelected) {
            onOptionCheckUpdated(false);
        }
    }
}
