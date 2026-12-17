package com.cccis.cccone.services.applicationMigration.steps;

import android.text.TextUtils;
import com.cccis.cccone.constants.SettingKeys;
import com.cccis.cccone.p002domainobjects.ErrorReport;
import com.cccis.cccone.rfmobilex.error.IErrorReportingService;
import com.cccis.cccone.services.applicationMigration.ApplicationMigrationStep;
import com.cccis.framework.core.android.configuration.ApplicationSettingsService;
import com.cccis.framework.core.common.caching.SecureFileSystemCache;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.koin.core.Koin;
import org.koin.core.component.KoinComponent;
import org.koin.core.component.KoinScopeComponent;
import org.koin.core.scope.Scope;

/* JADX INFO: compiled from: MigrateErrorReportStepController.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u001d\b\u0007\u0012\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0002\u0010\rJ\b\u0010\u000e\u001a\u00020\u000fH\u0016J\b\u0010\u0010\u001a\u00020\u0011H\u0016J\n\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0002R\u0012\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/cccis/cccone/services/applicationMigration/steps/MigrateErrorReportStepController;", "Lcom/cccis/cccone/services/applicationMigration/ApplicationMigrationStep;", "Lorg/koin/core/component/KoinComponent;", "fsCache", "Lcom/cccis/framework/core/common/caching/SecureFileSystemCache;", "appSettingsService", "Lcom/cccis/framework/core/android/configuration/ApplicationSettingsService;", "<init>", "(Lcom/cccis/framework/core/common/caching/SecureFileSystemCache;Lcom/cccis/framework/core/android/configuration/ApplicationSettingsService;)V", "errorReportingService", "Lcom/cccis/cccone/rfmobilex/error/IErrorReportingService;", "getTargetVersionCode", "", "()Ljava/lang/Integer;", "shouldExecute", "", "execute", "", "getLastCrashReport", "Lcom/cccis/cccone/domainobjects/ErrorReport;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class MigrateErrorReportStepController implements ApplicationMigrationStep, KoinComponent {
    public static final int $stable = 8;
    private final ApplicationSettingsService appSettingsService;
    private final IErrorReportingService errorReportingService;
    private final SecureFileSystemCache<?> fsCache;

    @Override // com.cccis.cccone.services.applicationMigration.ApplicationMigrationStep
    public Integer getTargetVersionCode() {
        return null;
    }

    @Inject
    public MigrateErrorReportStepController(SecureFileSystemCache<?> fsCache, ApplicationSettingsService appSettingsService) {
        Scope rootScope;
        Intrinsics.checkNotNullParameter(fsCache, "fsCache");
        Intrinsics.checkNotNullParameter(appSettingsService, "appSettingsService");
        this.fsCache = fsCache;
        this.appSettingsService = appSettingsService;
        MigrateErrorReportStepController migrateErrorReportStepController = this;
        if (migrateErrorReportStepController instanceof KoinScopeComponent) {
            rootScope = ((KoinScopeComponent) migrateErrorReportStepController).getScope();
        } else {
            rootScope = migrateErrorReportStepController.getKoin().getScopeRegistry().getRootScope();
        }
        this.errorReportingService = (IErrorReportingService) rootScope.get(Reflection.getOrCreateKotlinClass(IErrorReportingService.class), null, null);
    }

    @Override // org.koin.core.component.KoinComponent
    public /* bridge */ Koin getKoin() {
        return super.getKoin();
    }

    @Override // com.cccis.cccone.services.applicationMigration.ApplicationMigrationStep
    public boolean shouldExecute() {
        return !((Boolean) this.appSettingsService.getSetting(SettingKeys.Application.DidMigrate_ErrorReport, false)).booleanValue();
    }

    @Override // com.cccis.framework.ui.android.Controller
    public void execute() {
        if (getLastCrashReport() != null) {
            this.errorReportingService.clearLastCrashReport();
        }
        this.appSettingsService.setSetting(SettingKeys.Application.DidMigrate_ErrorReport, true);
    }

    private final ErrorReport getLastCrashReport() {
        String lastCrashReportId = this.errorReportingService.getLastCrashReportId();
        if (TextUtils.isEmpty(lastCrashReportId)) {
            return null;
        }
        SecureFileSystemCache<?> secureFileSystemCache = this.fsCache;
        Intrinsics.checkNotNull(lastCrashReportId);
        Object obj = secureFileSystemCache.get(ErrorReport.class, lastCrashReportId);
        if (obj instanceof ErrorReport) {
            return (ErrorReport) obj;
        }
        return null;
    }
}
