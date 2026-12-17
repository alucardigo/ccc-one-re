package com.cccis.cccone.app.startup;

import android.content.Context;
import com.cccis.cccone.app.CCCOneApplication;
import com.cccis.cccone.constants.SettingKeys;
import com.cccis.cccone.modules.authentication.AuthenticationResponseProvider;
import com.cccis.cccone.p002domainobjects.AuthenticationResponse;
import com.cccis.cccone.p002domainobjects.RepairFacility;
import com.cccis.cccone.p002domainobjects.authentication.AuthenticationResponse_ExtKt;
import com.cccis.cccone.services.authentication.AuthenticationService;
import com.cccis.cccone.services.passcode.PasscodeService;
import com.cccis.cccone.services.userCredentials.UserCredentialService;
import com.cccis.cccone.services.workfile.IWorkfileSearchService;
import com.cccis.framework.core.android.base.ForApplication;
import com.cccis.framework.core.android.configuration.ApplicationSettingsService;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AppStartupUtil.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B;\b\u0007\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ\b\u0010\u0016\u001a\u00020\u0011H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0010\u001a\u00020\u00118F¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0012R\u0011\u0010\u0013\u001a\u00020\u00118F¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0012R\u0014\u0010\u0014\u001a\u00020\u00118BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0012R\u0011\u0010\u0015\u001a\u00020\u00118F¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0012R\u0014\u0010\u0017\u001a\u00020\u00118BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0012¨\u0006\u0018"}, d2 = {"Lcom/cccis/cccone/app/startup/AppStartupUtil;", "", "context", "Landroid/content/Context;", "passcodeService", "Lcom/cccis/cccone/services/passcode/PasscodeService;", "authenticationService", "Lcom/cccis/cccone/services/authentication/AuthenticationService;", "applicationSettingsService", "Lcom/cccis/framework/core/android/configuration/ApplicationSettingsService;", "authenticationResponseProvider", "Lcom/cccis/cccone/modules/authentication/AuthenticationResponseProvider;", "userCredentialService", "Lcom/cccis/cccone/services/userCredentials/UserCredentialService;", "<init>", "(Landroid/content/Context;Lcom/cccis/cccone/services/passcode/PasscodeService;Lcom/cccis/cccone/services/authentication/AuthenticationService;Lcom/cccis/framework/core/android/configuration/ApplicationSettingsService;Lcom/cccis/cccone/modules/authentication/AuthenticationResponseProvider;Lcom/cccis/cccone/services/userCredentials/UserCredentialService;)V", "isLoginRequired", "", "()Z", "isSessionUnlocked", "isStartupRefreshRequired", "isPinLoginRequired", "shouldLoadAppData", "isSearchResultsValid", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class AppStartupUtil {
    public static final int $stable = 8;
    private final ApplicationSettingsService applicationSettingsService;
    private final AuthenticationResponseProvider authenticationResponseProvider;
    private final AuthenticationService authenticationService;
    private final Context context;
    private final PasscodeService passcodeService;
    private final UserCredentialService userCredentialService;

    @Inject
    public AppStartupUtil(@ForApplication Context context, PasscodeService passcodeService, AuthenticationService authenticationService, ApplicationSettingsService applicationSettingsService, AuthenticationResponseProvider authenticationResponseProvider, UserCredentialService userCredentialService) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(passcodeService, "passcodeService");
        Intrinsics.checkNotNullParameter(authenticationService, "authenticationService");
        Intrinsics.checkNotNullParameter(applicationSettingsService, "applicationSettingsService");
        Intrinsics.checkNotNullParameter(authenticationResponseProvider, "authenticationResponseProvider");
        Intrinsics.checkNotNullParameter(userCredentialService, "userCredentialService");
        this.context = context;
        this.passcodeService = passcodeService;
        this.authenticationService = authenticationService;
        this.applicationSettingsService = applicationSettingsService;
        this.authenticationResponseProvider = authenticationResponseProvider;
        this.userCredentialService = userCredentialService;
    }

    public final boolean isLoginRequired() {
        return !this.passcodeService.passcodeExists() || this.userCredentialService.getCredentials() == null;
    }

    public final boolean isSessionUnlocked() {
        return CCCOneApplication.INSTANCE.getCCCOneApplication(this.context).getHasAuthenticatedComponent() && !isLoginRequired() && this.passcodeService.hasPinLoggedIn();
    }

    private final boolean isStartupRefreshRequired() {
        return !this.authenticationService.didAuthenticateToday() || this.authenticationResponseProvider.getAuthenticationResponse() == null || shouldLoadAppData();
    }

    public final boolean isPinLoginRequired() {
        return !isSessionUnlocked() || isStartupRefreshRequired();
    }

    private final boolean shouldLoadAppData() {
        Object setting = this.applicationSettingsService.getSetting(SettingKeys.Application.DidRunBiometricAuthenticationSetup, false);
        Intrinsics.checkNotNullExpressionValue(setting, "getSetting(...)");
        return (this.passcodeService.hasPinLoggedIn() && !((Boolean) setting).booleanValue()) || !isSearchResultsValid();
    }

    private final boolean isSearchResultsValid() {
        AuthenticationResponse authenticationResponse = this.authenticationResponseProvider.getAuthenticationResponse();
        if (authenticationResponse != null) {
            RepairFacility defaultRepairFacility = AuthenticationResponse_ExtKt.getDefaultRepairFacility(authenticationResponse);
            IWorkfileSearchService workfileSearchService = CCCOneApplication.INSTANCE.getCCCOneApplication(this.context).getWorkfileSearchService();
            if (workfileSearchService != null && workfileSearchService.getCachedSearchResults(defaultRepairFacility.id) != null) {
                return true;
            }
        }
        return false;
    }
}
