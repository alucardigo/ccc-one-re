package com.cccis.cccone.modules.authentication;

import com.cccis.cccone.p002domainobjects.AuthenticationErrorSource;
import com.cccis.cccone.p002domainobjects.AuthenticationResponse;
import com.cccis.cccone.tools.AuthenticationExceptionUtil;
import com.cccis.framework.core.android.objectModel.IdmErrorCodes;
import com.cccis.framework.core.android.objectModel.OamErrorCodes;
import com.cccis.framework.core.common.objectmodel.ApiResult;
import com.cccis.framework.core.common.tools.ExceptionUtilExtensions;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import sdk.pendo.io.network.responses.AuthTokenErrorResponse;

/* JADX INFO: compiled from: AuthenticationErrorFactory.kt */
/* JADX INFO: loaded from: classes6.dex */
@Singleton
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 \u00182\u00020\u0001:\u0001\u0018B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0016J\u0016\u0010\u0010\u001a\u00020\u00112\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015H\u0016J\u0016\u0010\u0017\u001a\u00020\u00112\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015H\u0002R\u001e\u0010\u0004\u001a\u00020\u00058\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001e\u0010\n\u001a\u00020\u000b8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u0019"}, d2 = {"Lcom/cccis/cccone/modules/authentication/AuthenticationErrorFactory;", "Lcom/cccis/cccone/modules/authentication/IAuthenticationErrorFactory;", "<init>", "()V", "idmErrorCodes", "Lcom/cccis/framework/core/android/objectModel/IdmErrorCodes;", "getIdmErrorCodes", "()Lcom/cccis/framework/core/android/objectModel/IdmErrorCodes;", "setIdmErrorCodes", "(Lcom/cccis/framework/core/android/objectModel/IdmErrorCodes;)V", "oamErrorCodes", "Lcom/cccis/framework/core/android/objectModel/OamErrorCodes;", "getOamErrorCodes", "()Lcom/cccis/framework/core/android/objectModel/OamErrorCodes;", "setOamErrorCodes", "(Lcom/cccis/framework/core/android/objectModel/OamErrorCodes;)V", "createError", "Lcom/cccis/cccone/modules/authentication/AuthenticationError;", "sourceError", "", "apiResult", "Lcom/cccis/framework/core/common/objectmodel/ApiResult;", "Lcom/cccis/cccone/domainobjects/AuthenticationResponse;", "handleApiResultError", "Companion", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class AuthenticationErrorFactory implements IAuthenticationErrorFactory {

    @Inject
    public IdmErrorCodes idmErrorCodes;

    @Inject
    public OamErrorCodes oamErrorCodes;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: compiled from: AuthenticationErrorFactory.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[AuthenticationErrorSource.values().length];
            try {
                iArr[AuthenticationErrorSource.AUTHENTICATION_ERROR_SOURCE_IDM.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AuthenticationErrorSource.AUTHENTICATION_ERROR_SOURCE_OAM.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[AuthenticationErrorSource.AUTHENTICATION_ERROR_SOURCE_UNKNOWN.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Inject
    public AuthenticationErrorFactory() {
    }

    /* JADX INFO: compiled from: AuthenticationErrorFactory.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¨\u0006\b"}, d2 = {"Lcom/cccis/cccone/modules/authentication/AuthenticationErrorFactory$Companion;", "", "<init>", "()V", "defaultError", "Lcom/cccis/cccone/modules/authentication/AuthenticationError;", AuthTokenErrorResponse.AUTHTOKEN_ERROR_MESSAGE, "", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public static /* synthetic */ AuthenticationError defaultError$default(Companion companion, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = null;
            }
            return companion.defaultError(str);
        }

        public final AuthenticationError defaultError(String errorMessage) {
            if (errorMessage == null) {
                errorMessage = "Unable to login user";
            }
            return new AuthenticationError.Generic401(errorMessage);
        }
    }

    public final IdmErrorCodes getIdmErrorCodes() {
        IdmErrorCodes idmErrorCodes = this.idmErrorCodes;
        if (idmErrorCodes != null) {
            return idmErrorCodes;
        }
        Intrinsics.throwUninitializedPropertyAccessException("idmErrorCodes");
        return null;
    }

    public final void setIdmErrorCodes(IdmErrorCodes idmErrorCodes) {
        Intrinsics.checkNotNullParameter(idmErrorCodes, "<set-?>");
        this.idmErrorCodes = idmErrorCodes;
    }

    public final OamErrorCodes getOamErrorCodes() {
        OamErrorCodes oamErrorCodes = this.oamErrorCodes;
        if (oamErrorCodes != null) {
            return oamErrorCodes;
        }
        Intrinsics.throwUninitializedPropertyAccessException("oamErrorCodes");
        return null;
    }

    public final void setOamErrorCodes(OamErrorCodes oamErrorCodes) {
        Intrinsics.checkNotNullParameter(oamErrorCodes, "<set-?>");
        this.oamErrorCodes = oamErrorCodes;
    }

    @Override // com.cccis.cccone.modules.authentication.IAuthenticationErrorFactory
    public AuthenticationError createError(Throwable sourceError) {
        Intrinsics.checkNotNullParameter(sourceError, "sourceError");
        if (ExceptionUtilExtensions.INSTANCE.isUnauthorizedError(sourceError)) {
            String localizedMessage = sourceError.getLocalizedMessage();
            if (localizedMessage != null) {
                return new AuthenticationError.Generic401(localizedMessage);
            }
            throw new IllegalArgumentException("Required value was null.".toString());
        }
        return new AuthenticationError.Generic(sourceError);
    }

    @Override // com.cccis.cccone.modules.authentication.IAuthenticationErrorFactory
    public AuthenticationError createError(ApiResult<AuthenticationResponse> apiResult) {
        Intrinsics.checkNotNullParameter(apiResult, "apiResult");
        if (apiResult.hasError()) {
            return handleApiResultError(apiResult);
        }
        return Companion.defaultError$default(INSTANCE, null, 1, null);
    }

    private final AuthenticationError handleApiResultError(ApiResult<AuthenticationResponse> apiResult) {
        if (AuthenticationExceptionUtil.isPasswordResetOrExpired(apiResult)) {
            return new AuthenticationError.PasswordResetOrExpired();
        }
        if (apiResult.response != null) {
            AuthenticationResponse authenticationResponse = apiResult.response;
            Intrinsics.checkNotNull(authenticationResponse, "null cannot be cast to non-null type com.cccis.cccone.domainobjects.AuthenticationResponse");
            AuthenticationResponse authenticationResponse2 = authenticationResponse;
            AuthenticationErrorSource authenticationErrorSource = authenticationResponse2.serverErrorSource;
            int i = authenticationErrorSource == null ? -1 : WhenMappings.$EnumSwitchMapping$0[authenticationErrorSource.ordinal()];
            if (i == 1) {
                String description = getIdmErrorCodes().getDescription(authenticationResponse2.serverErrorCode);
                Intrinsics.checkNotNullExpressionValue(description, "getDescription(...)");
                String serverErrorCode = authenticationResponse2.serverErrorCode;
                Intrinsics.checkNotNullExpressionValue(serverErrorCode, "serverErrorCode");
                return new AuthenticationError.Idm(description, serverErrorCode);
            }
            if (i == 2) {
                String description2 = getOamErrorCodes().getDescription(authenticationResponse2.serverErrorCode);
                Intrinsics.checkNotNullExpressionValue(description2, "getDescription(...)");
                String serverErrorCode2 = authenticationResponse2.serverErrorCode;
                Intrinsics.checkNotNullExpressionValue(serverErrorCode2, "serverErrorCode");
                return new AuthenticationError.Oam(description2, serverErrorCode2);
            }
            if (i == 3) {
                String str = apiResult.errorMessage;
                if (str != null) {
                    int iHashCode = str.hashCode();
                    if (iHashCode != -1032950315) {
                        if (iHashCode != -322008860) {
                            if (iHashCode == 474323356 && str.equals("Comp-Est login not supported.")) {
                                return new AuthenticationError.FeatureCodeMissingError(str);
                            }
                        } else if (str.equals("Security role requires access to CCC ONE Mobile.")) {
                            return new AuthenticationError.InvalidRoleError(str);
                        }
                    } else if (str.equals("User account is inactive.")) {
                        return new AuthenticationError.FeatureCodeMissingError(str);
                    }
                }
                return INSTANCE.defaultError(str);
            }
            return INSTANCE.defaultError(apiResult.errorMessage);
        }
        return INSTANCE.defaultError(apiResult.errorMessage);
    }
}
