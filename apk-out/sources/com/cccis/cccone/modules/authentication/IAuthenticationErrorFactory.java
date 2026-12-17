package com.cccis.cccone.modules.authentication;

import com.cccis.cccone.p002domainobjects.AuthenticationResponse;
import com.cccis.framework.core.common.objectmodel.ApiResult;
import kotlin.Metadata;

/* JADX INFO: compiled from: AuthenticationErrorFactory.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0016\u0010\u0002\u001a\u00020\u00032\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H&¨\u0006\tÀ\u0006\u0003"}, d2 = {"Lcom/cccis/cccone/modules/authentication/IAuthenticationErrorFactory;", "", "createError", "Lcom/cccis/cccone/modules/authentication/AuthenticationError;", "sourceError", "", "apiResult", "Lcom/cccis/framework/core/common/objectmodel/ApiResult;", "Lcom/cccis/cccone/domainobjects/AuthenticationResponse;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface IAuthenticationErrorFactory {
    AuthenticationError createError(ApiResult<AuthenticationResponse> apiResult);

    AuthenticationError createError(Throwable sourceError);
}
