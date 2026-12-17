package com.cccis.cccone.services.userCredentials;

import com.cccis.framework.core.android.security.UserCredential;

/* JADX INFO: loaded from: classes6.dex */
public interface UserCredentialService {
    UserCredential getCredentials();

    boolean removeCredentials();

    boolean storeCredentials(UserCredential userCredential);
}
