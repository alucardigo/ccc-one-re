package com.cccis.cccone.xrfmobile.common;

import com.cccis.cccone.xrfmobile.common.services.ISharedBitmapCacheProvider;
import com.cccis.cccone.xrfmobile.common.services.ISharedReferenceDataService;
import com.cccis.cccone.xrfmobile.common.services.IWorkfileSearchService;
import com.cccis.cccone.xrfmobile.common.util.IPermissionsUtil;
import kotlin.Metadata;

/* JADX INFO: compiled from: AuthenticatedAppComponentFactory.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0012\u0010\u0006\u001a\u00020\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0012\u0010\n\u001a\u00020\u000bX¦\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u0012\u0010\u000e\u001a\u00020\u000fX¦\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0012À\u0006\u0003"}, d2 = {"Lcom/cccis/cccone/xrfmobile/common/IAuthenticatedAppComponentFactory;", "", "workfileSearchService", "Lcom/cccis/cccone/xrfmobile/common/services/IWorkfileSearchService;", "getWorkfileSearchService", "()Lcom/cccis/cccone/xrfmobile/common/services/IWorkfileSearchService;", "referenceDataService", "Lcom/cccis/cccone/xrfmobile/common/services/ISharedReferenceDataService;", "getReferenceDataService", "()Lcom/cccis/cccone/xrfmobile/common/services/ISharedReferenceDataService;", "permissionsUtil", "Lcom/cccis/cccone/xrfmobile/common/util/IPermissionsUtil;", "getPermissionsUtil", "()Lcom/cccis/cccone/xrfmobile/common/util/IPermissionsUtil;", "bitmapCacheProvider", "Lcom/cccis/cccone/xrfmobile/common/services/ISharedBitmapCacheProvider;", "getBitmapCacheProvider", "()Lcom/cccis/cccone/xrfmobile/common/services/ISharedBitmapCacheProvider;", "common"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface IAuthenticatedAppComponentFactory {
    ISharedBitmapCacheProvider getBitmapCacheProvider();

    IPermissionsUtil getPermissionsUtil();

    ISharedReferenceDataService getReferenceDataService();

    IWorkfileSearchService getWorkfileSearchService();
}
