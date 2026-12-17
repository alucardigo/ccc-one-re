package com.cccis.cccone.p002domainobjects;

import com.cccis.cccone.domainObjects.rfcloud.ClientInfo;

/* JADX INFO: loaded from: classes6.dex */
public class AuthenticationRequest {
    public ClientInfo clientInfo;
    public String installationId;
    public String notificationToken;

    public AuthenticationRequest(ClientInfo clientInfo, String str, String str2) {
        this.clientInfo = clientInfo;
        this.notificationToken = str;
        this.installationId = str2;
    }
}
