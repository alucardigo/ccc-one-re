package com.cccis.cccone.services.authentication;

import com.cccis.cccone.domainObjects.rfcloud.ClientInfo;
import com.cccis.cccone.p002domainobjects.AuthenticationRequest;
import com.cccis.cccone.services.appInstall.ApplicationInstallService;
import com.cccis.cccone.services.notification.IBackgroundPushNotificationService;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AuthenticationRequestFactory.kt */
/* JADX INFO: loaded from: classes6.dex */
@Singleton
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0006\u0010\n\u001a\u00020\u000bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/cccis/cccone/services/authentication/AuthenticationRequestFactory;", "", "clientInfo", "Lcom/cccis/cccone/domainObjects/rfcloud/ClientInfo;", "appInstallService", "Lcom/cccis/cccone/services/appInstall/ApplicationInstallService;", "pushNotificationService", "Lcom/cccis/cccone/services/notification/IBackgroundPushNotificationService;", "<init>", "(Lcom/cccis/cccone/domainObjects/rfcloud/ClientInfo;Lcom/cccis/cccone/services/appInstall/ApplicationInstallService;Lcom/cccis/cccone/services/notification/IBackgroundPushNotificationService;)V", "create", "Lcom/cccis/cccone/domainobjects/AuthenticationRequest;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class AuthenticationRequestFactory {
    public static final int $stable = 8;
    private final ApplicationInstallService appInstallService;
    private final ClientInfo clientInfo;
    private final IBackgroundPushNotificationService pushNotificationService;

    @Inject
    public AuthenticationRequestFactory(ClientInfo clientInfo, ApplicationInstallService appInstallService, IBackgroundPushNotificationService pushNotificationService) {
        Intrinsics.checkNotNullParameter(clientInfo, "clientInfo");
        Intrinsics.checkNotNullParameter(appInstallService, "appInstallService");
        Intrinsics.checkNotNullParameter(pushNotificationService, "pushNotificationService");
        this.clientInfo = clientInfo;
        this.appInstallService = appInstallService;
        this.pushNotificationService = pushNotificationService;
    }

    public final AuthenticationRequest create() {
        return new AuthenticationRequest(this.clientInfo, this.pushNotificationService.get_notificationToken(), this.appInstallService.getAppInstallationID());
    }
}
