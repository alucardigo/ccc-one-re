package com.cccis.cccone.modules.authentication;

import android.content.Context;
import android.os.Build;
import com.cccis.cccone.app.security.Biometrics;
import com.cccis.cccone.services.authentication.AuthenticationRestApi;
import com.cccis.cccone.services.authentication.AuthenticationService;
import com.cccis.cccone.services.authentication.AuthenticationServiceImpl;
import com.cccis.cccone.services.authorization.AuthorizationService;
import com.cccis.cccone.services.authorization.AuthorizationServiceImpl;
import com.cccis.cccone.services.passcode.PasscodeService;
import com.cccis.cccone.services.passcode.PasscodeServiceImpl;
import com.cccis.cccone.services.userCredentials.UserCredentialService;
import com.cccis.cccone.services.userCredentials.UserCredentialServiceImpl;
import com.cccis.cccone.views.authentication.biometric.BiometricAuthenticationSetupViewModel;
import com.cccis.framework.core.android.base.ForApplication;
import com.cccis.framework.core.android.biometrics.ILocalAuthenticationService;
import com.cccis.framework.core.android.biometrics.LocalAuthenticationService;
import com.cccis.framework.core.android.biometrics.LocalXAuthenticationService;
import com.cccis.framework.core.android.configuration.ApplicationSettingsService;
import dagger.Binds;
import dagger.Module;
import dagger.Provides;
import javax.inject.Named;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import retrofit2.Retrofit;

/* JADX INFO: compiled from: AuthenticationModule.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bg\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H'J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\bH'J\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u0004\u001a\u00020\u000bH'J\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u0004\u001a\u00020\u000eH'J\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0004\u001a\u00020\u0011H'J\u0010\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0004\u001a\u00020\u0014H'¨\u0006\u0016À\u0006\u0003"}, d2 = {"Lcom/cccis/cccone/modules/authentication/AuthenticationModule;", "", "bindAuthorizationService", "Lcom/cccis/cccone/services/authorization/AuthorizationService;", "impl", "Lcom/cccis/cccone/services/authorization/AuthorizationServiceImpl;", "bindAuthenticationErrorFactory", "Lcom/cccis/cccone/modules/authentication/IAuthenticationErrorFactory;", "Lcom/cccis/cccone/modules/authentication/AuthenticationErrorFactory;", "bindPasscodeService", "Lcom/cccis/cccone/services/passcode/PasscodeService;", "Lcom/cccis/cccone/services/passcode/PasscodeServiceImpl;", "bindAuthenticationResponseProvider", "Lcom/cccis/cccone/modules/authentication/AuthenticationResponseProvider;", "Lcom/cccis/cccone/modules/authentication/AuthenticationResponseProviderImpl;", "bindUserCredentialService", "Lcom/cccis/cccone/services/userCredentials/UserCredentialService;", "Lcom/cccis/cccone/services/userCredentials/UserCredentialServiceImpl;", "bindAuthenticationService", "Lcom/cccis/cccone/services/authentication/AuthenticationService;", "Lcom/cccis/cccone/services/authentication/AuthenticationServiceImpl;", "Companion", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Module
public interface AuthenticationModule {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.$$INSTANCE;

    @Singleton
    @Binds
    IAuthenticationErrorFactory bindAuthenticationErrorFactory(AuthenticationErrorFactory impl);

    @Singleton
    @Binds
    AuthenticationResponseProvider bindAuthenticationResponseProvider(AuthenticationResponseProviderImpl impl);

    @Singleton
    @Binds
    AuthenticationService bindAuthenticationService(AuthenticationServiceImpl impl);

    @Singleton
    @Binds
    AuthorizationService bindAuthorizationService(AuthorizationServiceImpl impl);

    @Singleton
    @Binds
    PasscodeService bindPasscodeService(PasscodeServiceImpl impl);

    @Singleton
    @Binds
    UserCredentialService bindUserCredentialService(UserCredentialServiceImpl impl);

    /* JADX INFO: compiled from: AuthenticationModule.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u00020\u00052\b\b\u0001\u0010\u0006\u001a\u00020\u0007H\u0007J\u0018\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0007J\u0012\u0010\u000e\u001a\u00020\u000f2\b\b\u0001\u0010\u0010\u001a\u00020\u0011H\u0007¨\u0006\u0012"}, d2 = {"Lcom/cccis/cccone/modules/authentication/AuthenticationModule$Companion;", "", "<init>", "()V", "provideAuthenticationRestApi", "Lcom/cccis/cccone/services/authentication/AuthenticationRestApi;", "retrofit", "Lretrofit2/Retrofit;", "provideBiometricAuthenticationSetupViewModel", "Lcom/cccis/cccone/views/authentication/biometric/BiometricAuthenticationSetupViewModel;", "biometrics", "Lcom/cccis/cccone/app/security/Biometrics;", "applicationSettingsService", "Lcom/cccis/framework/core/android/configuration/ApplicationSettingsService;", "provideLocalAuthenticationService", "Lcom/cccis/framework/core/android/biometrics/ILocalAuthenticationService;", "context", "Landroid/content/Context;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        private Companion() {
        }

        @Provides
        @Singleton
        public final AuthenticationRestApi provideAuthenticationRestApi(@Named("RetrofitForSSO") Retrofit retrofit) {
            Intrinsics.checkNotNullParameter(retrofit, "retrofit");
            Object objCreate = retrofit.create(AuthenticationRestApi.class);
            Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
            return (AuthenticationRestApi) objCreate;
        }

        @Provides
        @Singleton
        public final BiometricAuthenticationSetupViewModel provideBiometricAuthenticationSetupViewModel(Biometrics biometrics, ApplicationSettingsService applicationSettingsService) {
            Intrinsics.checkNotNullParameter(biometrics, "biometrics");
            Intrinsics.checkNotNullParameter(applicationSettingsService, "applicationSettingsService");
            return new BiometricAuthenticationSetupViewModel(biometrics, applicationSettingsService);
        }

        @Provides
        @Singleton
        public final ILocalAuthenticationService provideLocalAuthenticationService(@ForApplication Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            if (Build.VERSION.SDK_INT >= 29) {
                return new LocalXAuthenticationService(context);
            }
            return new LocalAuthenticationService(context);
        }
    }
}
