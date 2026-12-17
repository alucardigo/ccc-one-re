package com.cccis.cccone.xrfmobile.services.environment;

import com.cccis.cccone.xrfmobile.core.configuration.BuildConfigKt;
import com.cccis.cccone.xrfmobile.services.settings.IApplicationSettingsService;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import defpackage.BuildFlavorNames;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.Json;

/* JADX INFO: compiled from: EnvironmentSettingsService.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u0013H\u0016J\u000e\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0016J\u0010\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\u0016\u001a\u00020\bH\u0016J\u001c\u0010\u0017\u001a\u00020\u000b2\u0012\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u000b0\nH\u0016J\u0010\u0010\u0019\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u0013H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\f\u001a\u00020\bX\u0096.¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010¨\u0006\u001a"}, d2 = {"Lcom/cccis/cccone/xrfmobile/services/environment/EnvironmentSettingsService;", "Lcom/cccis/cccone/xrfmobile/services/environment/IEnvironmentSettingsService;", "appSettingsService", "Lcom/cccis/cccone/xrfmobile/services/settings/IApplicationSettingsService;", "<init>", "(Lcom/cccis/cccone/xrfmobile/services/settings/IApplicationSettingsService;)V", "environments", "", "Lcom/cccis/cccone/xrfmobile/services/environment/EnvironmentSetting;", "onSelectedEnvironmentChanged", "Lkotlin/Function1;", "", "selectedEnvironment", "getSelectedEnvironment", "()Lcom/cccis/cccone/xrfmobile/services/environment/EnvironmentSetting;", "setSelectedEnvironment", "(Lcom/cccis/cccone/xrfmobile/services/environment/EnvironmentSetting;)V", "initialize", "json", "", "getEnvironments", "changeEnvironment", "environmentSetting", "setOnSelectedEnvironmentChangedListener", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "loadEnvironmentConfigFile", "services"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class EnvironmentSettingsService implements IEnvironmentSettingsService {
    private final IApplicationSettingsService appSettingsService;
    private List<EnvironmentSetting> environments;
    private Function1<? super EnvironmentSetting, Unit> onSelectedEnvironmentChanged;
    public EnvironmentSetting selectedEnvironment;

    public EnvironmentSettingsService(IApplicationSettingsService appSettingsService) {
        Intrinsics.checkNotNullParameter(appSettingsService, "appSettingsService");
        this.appSettingsService = appSettingsService;
        this.environments = CollectionsKt.emptyList();
    }

    @Override // com.cccis.cccone.xrfmobile.services.environment.IEnvironmentSettingsService
    public EnvironmentSetting getSelectedEnvironment() {
        EnvironmentSetting environmentSetting = this.selectedEnvironment;
        if (environmentSetting != null) {
            return environmentSetting;
        }
        Intrinsics.throwUninitializedPropertyAccessException("selectedEnvironment");
        return null;
    }

    @Override // com.cccis.cccone.xrfmobile.services.environment.IEnvironmentSettingsService
    public void setSelectedEnvironment(EnvironmentSetting environmentSetting) {
        Intrinsics.checkNotNullParameter(environmentSetting, "<set-?>");
        this.selectedEnvironment = environmentSetting;
    }

    @Override // com.cccis.cccone.xrfmobile.services.environment.IEnvironmentSettingsService
    public void initialize(String json) {
        Intrinsics.checkNotNullParameter(json, "json");
        loadEnvironmentConfigFile(json);
    }

    @Override // com.cccis.cccone.xrfmobile.services.environment.IEnvironmentSettingsService
    public List<EnvironmentSetting> getEnvironments() {
        return this.environments;
    }

    @Override // com.cccis.cccone.xrfmobile.services.environment.IEnvironmentSettingsService
    public void changeEnvironment(EnvironmentSetting environmentSetting) {
        Intrinsics.checkNotNullParameter(environmentSetting, "environmentSetting");
        setSelectedEnvironment(environmentSetting);
        this.appSettingsService.setSetting("Setting.SelectedEnvironment.Name", environmentSetting.getName());
        Function1<? super EnvironmentSetting, Unit> function1 = this.onSelectedEnvironmentChanged;
        if (function1 != null) {
            function1.invoke(environmentSetting);
        }
    }

    @Override // com.cccis.cccone.xrfmobile.services.environment.IEnvironmentSettingsService
    public void setOnSelectedEnvironmentChangedListener(Function1<? super EnvironmentSetting, Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.onSelectedEnvironmentChanged = listener;
    }

    private final void loadEnvironmentConfigFile(String json) {
        Object next;
        Json.Companion companion = Json.INSTANCE;
        companion.getSerializersModule();
        this.environments = ((EnvironmentSettings) companion.decodeFromString(EnvironmentSettings.INSTANCE.serializer(), json)).getEnvironments();
        String str = (String) this.appSettingsService.getSetting("Setting.SelectedEnvironment.Name");
        if (BuildConfigKt.getBuildConfig().isProd()) {
            for (EnvironmentSetting environmentSetting : this.environments) {
                String lowerCase = environmentSetting.getName().toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                if (Intrinsics.areEqual(lowerCase, "prod")) {
                }
            }
            throw new NoSuchElementException("Collection contains no element matching the predicate.");
        }
        if (str != null) {
            for (EnvironmentSetting environmentSetting2 : this.environments) {
                String lowerCase2 = environmentSetting2.getName().toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                String lowerCase3 = str.toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase3, "toLowerCase(...)");
                if (Intrinsics.areEqual(lowerCase2, lowerCase3)) {
                    environmentSetting = environmentSetting2;
                }
            }
            throw new NoSuchElementException("Collection contains no element matching the predicate.");
        }
        boolean zIsQA = BuildConfigKt.getBuildConfig().isQA();
        List<EnvironmentSetting> list = this.environments;
        if (zIsQA) {
            for (EnvironmentSetting environmentSetting3 : list) {
                String lowerCase4 = environmentSetting3.getName().toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase4, "toLowerCase(...)");
                if (Intrinsics.areEqual(lowerCase4, BuildFlavorNames.QA)) {
                }
            }
            throw new NoSuchElementException("Collection contains no element matching the predicate.");
        }
        Iterator<T> it = list.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!((EnvironmentSetting) next).getSelected());
        environmentSetting3 = (EnvironmentSetting) next;
        if (environmentSetting3 == null) {
            for (EnvironmentSetting environmentSetting4 : this.environments) {
                String lowerCase5 = environmentSetting4.getName().toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase5, "toLowerCase(...)");
                String lowerCase6 = BuildConfigKt.getBuildConfig().getDefaultEnvironment().toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase6, "toLowerCase(...)");
                if (Intrinsics.areEqual(lowerCase5, lowerCase6)) {
                }
            }
            throw new NoSuchElementException("Collection contains no element matching the predicate.");
        }
        setSelectedEnvironment(environmentSetting4);
        getSelectedEnvironment().setSelected(true);
    }
}
