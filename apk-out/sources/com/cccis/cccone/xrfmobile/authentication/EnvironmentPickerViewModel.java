package com.cccis.cccone.xrfmobile.authentication;

import com.cccis.cccone.xrfmobile.common.CCCSharedViewModelBase;
import com.cccis.cccone.xrfmobile.services.environment.EnvironmentSetting;
import com.cccis.cccone.xrfmobile.services.environment.IEnvironmentSettingsService;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import org.koin.core.component.KoinComponent;
import org.koin.core.component.KoinScopeComponent;
import org.koin.core.parameter.ParametersHolder;
import org.koin.core.qualifier.Qualifier;
import org.koin.core.scope.Scope;
import org.koin.mp.KoinPlatformTools;

/* JADX INFO: compiled from: EnvironmentPickerViewModel.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\fR\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0011\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u00120\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u001d\u0010\u0013\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u00120\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0010¨\u0006\u0018"}, d2 = {"Lcom/cccis/cccone/xrfmobile/authentication/EnvironmentPickerViewModel;", "Lcom/cccis/cccone/xrfmobile/common/CCCSharedViewModelBase;", "<init>", "()V", "environmentSettingsService", "Lcom/cccis/cccone/xrfmobile/services/environment/IEnvironmentSettingsService;", "getEnvironmentSettingsService", "()Lcom/cccis/cccone/xrfmobile/services/environment/IEnvironmentSettingsService;", "environmentSettingsService$delegate", "Lkotlin/Lazy;", "_selectedEnvironment", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/cccis/cccone/xrfmobile/services/environment/EnvironmentSetting;", "selectedEnvironment", "Lkotlinx/coroutines/flow/StateFlow;", "getSelectedEnvironment", "()Lkotlinx/coroutines/flow/StateFlow;", "_environments", "", "environments", "getEnvironments", "onEnvironmentSelected", "", "environmentSetting", "authentication"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class EnvironmentPickerViewModel extends CCCSharedViewModelBase {
    private final MutableStateFlow<List<EnvironmentSetting>> _environments;
    private final MutableStateFlow<EnvironmentSetting> _selectedEnvironment;

    /* JADX INFO: renamed from: environmentSettingsService$delegate, reason: from kotlin metadata */
    private final Lazy environmentSettingsService;
    private final StateFlow<List<EnvironmentSetting>> environments;
    private final StateFlow<EnvironmentSetting> selectedEnvironment;

    /* JADX WARN: Multi-variable type inference failed */
    public EnvironmentPickerViewModel() {
        final EnvironmentPickerViewModel environmentPickerViewModel = this;
        LazyThreadSafetyMode lazyThreadSafetyModeDefaultLazyMode = KoinPlatformTools.INSTANCE.defaultLazyMode();
        final Qualifier qualifier = null;
        final Object[] objArr = 0 == true ? 1 : 0;
        this.environmentSettingsService = LazyKt.lazy(lazyThreadSafetyModeDefaultLazyMode, (Function0) new Function0<IEnvironmentSettingsService>() { // from class: com.cccis.cccone.xrfmobile.authentication.EnvironmentPickerViewModel$special$$inlined$inject$default$1
            /* JADX WARN: Type inference failed for: r3v2, types: [com.cccis.cccone.xrfmobile.services.environment.IEnvironmentSettingsService, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function0
            public final IEnvironmentSettingsService invoke() {
                Scope rootScope;
                KoinComponent koinComponent = environmentPickerViewModel;
                Qualifier qualifier2 = qualifier;
                Function0<? extends ParametersHolder> function0 = objArr;
                if (koinComponent instanceof KoinScopeComponent) {
                    rootScope = ((KoinScopeComponent) koinComponent).getScope();
                } else {
                    rootScope = koinComponent.getKoin().getScopeRegistry().getRootScope();
                }
                return rootScope.get(Reflection.getOrCreateKotlinClass(IEnvironmentSettingsService.class), qualifier2, function0);
            }
        });
        MutableStateFlow<EnvironmentSetting> MutableStateFlow = StateFlowKt.MutableStateFlow(getEnvironmentSettingsService().getSelectedEnvironment());
        this._selectedEnvironment = MutableStateFlow;
        this.selectedEnvironment = FlowKt.asStateFlow(MutableStateFlow);
        MutableStateFlow<List<EnvironmentSetting>> MutableStateFlow2 = StateFlowKt.MutableStateFlow(getEnvironmentSettingsService().getEnvironments());
        this._environments = MutableStateFlow2;
        this.environments = FlowKt.asStateFlow(MutableStateFlow2);
    }

    private final IEnvironmentSettingsService getEnvironmentSettingsService() {
        return (IEnvironmentSettingsService) this.environmentSettingsService.getValue();
    }

    public final StateFlow<EnvironmentSetting> getSelectedEnvironment() {
        return this.selectedEnvironment;
    }

    public final StateFlow<List<EnvironmentSetting>> getEnvironments() {
        return this.environments;
    }

    public final void onEnvironmentSelected(EnvironmentSetting environmentSetting) {
        Intrinsics.checkNotNullParameter(environmentSetting, "environmentSetting");
        this._selectedEnvironment.tryEmit(environmentSetting);
        getEnvironmentSettingsService().changeEnvironment(environmentSetting);
    }
}
