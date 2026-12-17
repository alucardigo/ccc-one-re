package com.cccis.cccone.services.authorization;

/* JADX INFO: loaded from: classes6.dex */
public interface AuthorizationService {
    boolean hasFeatureCode(String str);

    @Deprecated
    boolean hasPermission(String str);

    boolean hasRole(int i);
}
