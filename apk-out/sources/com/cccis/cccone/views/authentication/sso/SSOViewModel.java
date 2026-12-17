package com.cccis.cccone.views.authentication.sso;

import android.content.Context;
import com.cccis.cccone.domainObjects.rfcloud.ClientInfo;
import com.cccis.cccone.modules.authentication.AuthenticationResponseProvider;
import com.cccis.cccone.modules.authentication.IAuthenticationErrorFactory;
import com.cccis.cccone.services.authentication.AuthenticationRequestFactory;
import com.cccis.cccone.services.authentication.AuthenticationService;
import com.cccis.cccone.services.sso.IOktaService;
import com.cccis.cccone.views.authentication.base.AuthenticationViewModelBase;
import com.cccis.framework.core.android.base.ForActivity;
import com.squareup.otto.Bus;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SSOViewModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001BK\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\b\b\u0001\u0010\u0010\u001a\u00020\u0011¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/cccis/cccone/views/authentication/sso/SSOViewModel;", "Lcom/cccis/cccone/views/authentication/base/AuthenticationViewModelBase;", "authenticationService", "Lcom/cccis/cccone/services/authentication/AuthenticationService;", "authenticationErrorFactory", "Lcom/cccis/cccone/modules/authentication/IAuthenticationErrorFactory;", "authenticationResponseProvider", "Lcom/cccis/cccone/modules/authentication/AuthenticationResponseProvider;", "authenticationRequestFactory", "Lcom/cccis/cccone/services/authentication/AuthenticationRequestFactory;", "eventBus", "Lcom/squareup/otto/Bus;", "clientInfo", "Lcom/cccis/cccone/domainObjects/rfcloud/ClientInfo;", "oktaService", "Lcom/cccis/cccone/services/sso/IOktaService;", "context", "Landroid/content/Context;", "<init>", "(Lcom/cccis/cccone/services/authentication/AuthenticationService;Lcom/cccis/cccone/modules/authentication/IAuthenticationErrorFactory;Lcom/cccis/cccone/modules/authentication/AuthenticationResponseProvider;Lcom/cccis/cccone/services/authentication/AuthenticationRequestFactory;Lcom/squareup/otto/Bus;Lcom/cccis/cccone/domainObjects/rfcloud/ClientInfo;Lcom/cccis/cccone/services/sso/IOktaService;Landroid/content/Context;)V", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class SSOViewModel extends AuthenticationViewModelBase {
    public static final int $stable = 8;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public SSOViewModel(AuthenticationService authenticationService, IAuthenticationErrorFactory authenticationErrorFactory, AuthenticationResponseProvider authenticationResponseProvider, AuthenticationRequestFactory authenticationRequestFactory, Bus eventBus, ClientInfo clientInfo, IOktaService oktaService, @ForActivity Context context) {
        super(authenticationService, authenticationResponseProvider, authenticationErrorFactory, eventBus, clientInfo, oktaService, authenticationRequestFactory, context);
        Intrinsics.checkNotNullParameter(authenticationService, "authenticationService");
        Intrinsics.checkNotNullParameter(authenticationErrorFactory, "authenticationErrorFactory");
        Intrinsics.checkNotNullParameter(authenticationResponseProvider, "authenticationResponseProvider");
        Intrinsics.checkNotNullParameter(authenticationRequestFactory, "authenticationRequestFactory");
        Intrinsics.checkNotNullParameter(eventBus, "eventBus");
        Intrinsics.checkNotNullParameter(clientInfo, "clientInfo");
        Intrinsics.checkNotNullParameter(oktaService, "oktaService");
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
