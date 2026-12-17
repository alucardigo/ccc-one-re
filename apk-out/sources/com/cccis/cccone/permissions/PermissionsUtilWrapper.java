package com.cccis.cccone.permissions;

import com.cccis.cccone.xrfmobile.common.util.IPermissionsUtil;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PermissionsUtilWrapper.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0006\u001a\u00020\u0007H\u0016J\b\u0010\b\u001a\u00020\u0007H\u0016J\t\u0010\t\u001a\u00020\u0003HÂ\u0003J\u0013\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u000b\u001a\u00020\u00072\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/cccis/cccone/permissions/PermissionsUtilWrapper;", "Lcom/cccis/cccone/xrfmobile/common/util/IPermissionsUtil;", "permissionUtil", "Lcom/cccis/cccone/permissions/PermissionUtil;", "<init>", "(Lcom/cccis/cccone/permissions/PermissionUtil;)V", "hasAccessToInvoiceScanning", "", "hasTLValuationRequestFeatureCode", "component1", "copy", "equals", "other", "", "hashCode", "", "toString", "", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class PermissionsUtilWrapper implements IPermissionsUtil {
    public static final int $stable = 8;
    private final PermissionUtil permissionUtil;

    /* JADX INFO: renamed from: component1, reason: from getter */
    private final PermissionUtil getPermissionUtil() {
        return this.permissionUtil;
    }

    public static /* synthetic */ PermissionsUtilWrapper copy$default(PermissionsUtilWrapper permissionsUtilWrapper, PermissionUtil permissionUtil, int i, Object obj) {
        if ((i & 1) != 0) {
            permissionUtil = permissionsUtilWrapper.permissionUtil;
        }
        return permissionsUtilWrapper.copy(permissionUtil);
    }

    public final PermissionsUtilWrapper copy(PermissionUtil permissionUtil) {
        Intrinsics.checkNotNullParameter(permissionUtil, "permissionUtil");
        return new PermissionsUtilWrapper(permissionUtil);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof PermissionsUtilWrapper) && Intrinsics.areEqual(this.permissionUtil, ((PermissionsUtilWrapper) other).permissionUtil);
    }

    public int hashCode() {
        return this.permissionUtil.hashCode();
    }

    public String toString() {
        return "PermissionsUtilWrapper(permissionUtil=" + this.permissionUtil + ")";
    }

    public PermissionsUtilWrapper(PermissionUtil permissionUtil) {
        Intrinsics.checkNotNullParameter(permissionUtil, "permissionUtil");
        this.permissionUtil = permissionUtil;
    }

    @Override // com.cccis.cccone.xrfmobile.common.util.IPermissionsUtil
    public boolean hasAccessToInvoiceScanning() {
        return this.permissionUtil.getDoesUserHaveInvoiceAccess();
    }

    @Override // com.cccis.cccone.xrfmobile.common.util.IPermissionsUtil
    public boolean hasTLValuationRequestFeatureCode() {
        return this.permissionUtil.getHasTLValuationRequestFeatureCode() && this.permissionUtil.isMobileTLValuationClientFeatureEnabled();
    }
}
