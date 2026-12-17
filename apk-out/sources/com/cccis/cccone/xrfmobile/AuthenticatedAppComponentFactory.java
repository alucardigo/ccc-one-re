package com.cccis.cccone.xrfmobile;

import com.cccis.cccone.app.UserSessionScope;
import com.cccis.cccone.permissions.PermissionUtil;
import com.cccis.cccone.permissions.PermissionsUtilWrapper;
import com.cccis.cccone.services.attachment.BitmapCacheProviderWrapper;
import com.cccis.cccone.services.referenceData.ReferenceDataService;
import com.cccis.cccone.xrfmobile.common.IAuthenticatedAppComponentFactory;
import com.cccis.cccone.xrfmobile.common.services.ISharedBitmapCacheProvider;
import com.cccis.cccone.xrfmobile.common.services.ISharedReferenceDataService;
import com.cccis.cccone.xrfmobile.common.services.IWorkfileSearchService;
import com.cccis.cccone.xrfmobile.common.util.IPermissionsUtil;
import com.cccis.cccone.xrfmobile.services.ReferenceDataServiceWrapper;
import com.cccis.cccone.xrfmobile.services.WorkfileSearchServiceWrapper;
import com.cccis.framework.core.common.caching.BitmapCache;
import com.cccis.framework.core.common.caching.SecureBitmapCache;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AuthenticatedAppComponentFactory.kt */
/* JADX INFO: loaded from: classes7.dex */
@UserSessionScope
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B1\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0002\u001a\u00020\u000eX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0004\u001a\u00020\u0011X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0006\u001a\u00020\u0014X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0017\u001a\u00020\u0018X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"Lcom/cccis/cccone/xrfmobile/AuthenticatedAppComponentFactory;", "Lcom/cccis/cccone/xrfmobile/common/IAuthenticatedAppComponentFactory;", "workfileSearchService", "Lcom/cccis/cccone/services/workfile/IWorkfileSearchService;", "referenceDataService", "Lcom/cccis/cccone/services/referenceData/ReferenceDataService;", "permissionsUtil", "Lcom/cccis/cccone/permissions/PermissionUtil;", "bitmapCache", "Lcom/cccis/framework/core/common/caching/BitmapCache;", "secureBitmapCache", "Lcom/cccis/framework/core/common/caching/SecureBitmapCache;", "<init>", "(Lcom/cccis/cccone/services/workfile/IWorkfileSearchService;Lcom/cccis/cccone/services/referenceData/ReferenceDataService;Lcom/cccis/cccone/permissions/PermissionUtil;Lcom/cccis/framework/core/common/caching/BitmapCache;Lcom/cccis/framework/core/common/caching/SecureBitmapCache;)V", "Lcom/cccis/cccone/xrfmobile/common/services/IWorkfileSearchService;", "getWorkfileSearchService", "()Lcom/cccis/cccone/xrfmobile/common/services/IWorkfileSearchService;", "Lcom/cccis/cccone/xrfmobile/common/services/ISharedReferenceDataService;", "getReferenceDataService", "()Lcom/cccis/cccone/xrfmobile/common/services/ISharedReferenceDataService;", "Lcom/cccis/cccone/xrfmobile/common/util/IPermissionsUtil;", "getPermissionsUtil", "()Lcom/cccis/cccone/xrfmobile/common/util/IPermissionsUtil;", "bitmapCacheProvider", "Lcom/cccis/cccone/xrfmobile/common/services/ISharedBitmapCacheProvider;", "getBitmapCacheProvider", "()Lcom/cccis/cccone/xrfmobile/common/services/ISharedBitmapCacheProvider;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class AuthenticatedAppComponentFactory implements IAuthenticatedAppComponentFactory {
    public static final int $stable = 8;
    private final ISharedBitmapCacheProvider bitmapCacheProvider;
    private final IPermissionsUtil permissionsUtil;
    private final ISharedReferenceDataService referenceDataService;
    private final IWorkfileSearchService workfileSearchService;

    @Inject
    public AuthenticatedAppComponentFactory(com.cccis.cccone.services.workfile.IWorkfileSearchService workfileSearchService, ReferenceDataService referenceDataService, PermissionUtil permissionsUtil, BitmapCache bitmapCache, SecureBitmapCache secureBitmapCache) {
        Intrinsics.checkNotNullParameter(workfileSearchService, "workfileSearchService");
        Intrinsics.checkNotNullParameter(referenceDataService, "referenceDataService");
        Intrinsics.checkNotNullParameter(permissionsUtil, "permissionsUtil");
        Intrinsics.checkNotNullParameter(bitmapCache, "bitmapCache");
        Intrinsics.checkNotNullParameter(secureBitmapCache, "secureBitmapCache");
        this.workfileSearchService = new WorkfileSearchServiceWrapper(workfileSearchService);
        this.referenceDataService = new ReferenceDataServiceWrapper(referenceDataService);
        this.permissionsUtil = new PermissionsUtilWrapper(permissionsUtil);
        this.bitmapCacheProvider = new BitmapCacheProviderWrapper(bitmapCache, secureBitmapCache);
    }

    @Override // com.cccis.cccone.xrfmobile.common.IAuthenticatedAppComponentFactory
    public IWorkfileSearchService getWorkfileSearchService() {
        return this.workfileSearchService;
    }

    @Override // com.cccis.cccone.xrfmobile.common.IAuthenticatedAppComponentFactory
    public ISharedReferenceDataService getReferenceDataService() {
        return this.referenceDataService;
    }

    @Override // com.cccis.cccone.xrfmobile.common.IAuthenticatedAppComponentFactory
    public IPermissionsUtil getPermissionsUtil() {
        return this.permissionsUtil;
    }

    @Override // com.cccis.cccone.xrfmobile.common.IAuthenticatedAppComponentFactory
    public ISharedBitmapCacheProvider getBitmapCacheProvider() {
        return this.bitmapCacheProvider;
    }
}
