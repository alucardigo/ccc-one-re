package com.cccis.cccone.services.authorization;

import com.cccis.cccone.modules.authentication.AuthenticationResponseProvider;
import com.cccis.cccone.p002domainobjects.AuthenticationResponse;
import com.cccis.framework.core.common.collections.CollectionUtil;
import com.cccis.framework.core.common.collections.Predicate;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AuthorizationServiceImpl.kt */
/* JADX INFO: loaded from: classes6.dex */
@Singleton
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0017J\u0010\u0010\n\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016J\u0010\u0010\u000b\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\rH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/cccis/cccone/services/authorization/AuthorizationServiceImpl;", "Lcom/cccis/cccone/services/authorization/AuthorizationService;", "authenticationResponseProvider", "Lcom/cccis/cccone/modules/authentication/AuthenticationResponseProvider;", "<init>", "(Lcom/cccis/cccone/modules/authentication/AuthenticationResponseProvider;)V", "hasPermission", "", "featureCode", "", "hasFeatureCode", "hasRole", "roleID", "", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class AuthorizationServiceImpl implements AuthorizationService {
    public static final int $stable = 8;
    private final AuthenticationResponseProvider authenticationResponseProvider;

    static final boolean hasRole$lambda$1(int i, int i2) {
        return i2 == i;
    }

    @Inject
    public AuthorizationServiceImpl(AuthenticationResponseProvider authenticationResponseProvider) {
        Intrinsics.checkNotNullParameter(authenticationResponseProvider, "authenticationResponseProvider");
        this.authenticationResponseProvider = authenticationResponseProvider;
    }

    @Override // com.cccis.cccone.services.authorization.AuthorizationService
    @Deprecated(message = "Deprecated in Java")
    public boolean hasPermission(final String featureCode) {
        Intrinsics.checkNotNullParameter(featureCode, "featureCode");
        AuthenticationResponse authenticationResponse = this.authenticationResponseProvider.getAuthenticationResponse();
        if (authenticationResponse != null) {
            return CollectionUtil.count(authenticationResponse.featureCodes, new Predicate() { // from class: com.cccis.cccone.services.authorization.AuthorizationServiceImpl$$ExternalSyntheticLambda1
                @Override // com.cccis.framework.core.common.collections.Predicate
                public final boolean filter(Object obj) {
                    return AuthorizationServiceImpl.hasPermission$lambda$1(featureCode, (String) obj);
                }
            }) == 1;
        }
        throw new IllegalArgumentException("AuthenticationResponse is null".toString());
    }

    static final boolean hasPermission$lambda$1(String str, String item) {
        Intrinsics.checkNotNullParameter(item, "item");
        return Intrinsics.areEqual(item, str);
    }

    @Override // com.cccis.cccone.services.authorization.AuthorizationService
    public boolean hasFeatureCode(String featureCode) {
        Intrinsics.checkNotNullParameter(featureCode, "featureCode");
        return hasPermission(featureCode);
    }

    @Override // com.cccis.cccone.services.authorization.AuthorizationService
    public boolean hasRole(final int roleID) {
        AuthenticationResponse authenticationResponse = this.authenticationResponseProvider.getAuthenticationResponse();
        if (authenticationResponse != null) {
            return authenticationResponse.roleIDs != null && CollectionUtil.count(authenticationResponse.roleIDs, new Predicate() { // from class: com.cccis.cccone.services.authorization.AuthorizationServiceImpl$$ExternalSyntheticLambda0
                @Override // com.cccis.framework.core.common.collections.Predicate
                public final boolean filter(Object obj) {
                    return AuthorizationServiceImpl.hasRole$lambda$1(roleID, ((Integer) obj).intValue());
                }
            }) == 1;
        }
        throw new IllegalArgumentException("AuthenticationResponse is null".toString());
    }
}
