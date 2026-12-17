package com.cccis.cccone.xrfmobile.services.environment;

import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: IEnvironmentSettingsService.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u000e\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H&J\u0010\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\bH&J\u001c\u0010\u0010\u001a\u00020\u00032\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00030\u0012H&R\u0018\u0010\t\u001a\u00020\bX¦\u000e¢\u0006\f\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\r¨\u0006\u0013À\u0006\u0003"}, d2 = {"Lcom/cccis/cccone/xrfmobile/services/environment/IEnvironmentSettingsService;", "", "initialize", "", "json", "", "getEnvironments", "", "Lcom/cccis/cccone/xrfmobile/services/environment/EnvironmentSetting;", "selectedEnvironment", "getSelectedEnvironment", "()Lcom/cccis/cccone/xrfmobile/services/environment/EnvironmentSetting;", "setSelectedEnvironment", "(Lcom/cccis/cccone/xrfmobile/services/environment/EnvironmentSetting;)V", "changeEnvironment", "environmentSetting", "setOnSelectedEnvironmentChangedListener", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lkotlin/Function1;", "services"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface IEnvironmentSettingsService {
    void changeEnvironment(EnvironmentSetting environmentSetting);

    List<EnvironmentSetting> getEnvironments();

    EnvironmentSetting getSelectedEnvironment();

    void initialize(String json);

    void setOnSelectedEnvironmentChangedListener(Function1<? super EnvironmentSetting, Unit> listener);

    void setSelectedEnvironment(EnvironmentSetting environmentSetting);
}
