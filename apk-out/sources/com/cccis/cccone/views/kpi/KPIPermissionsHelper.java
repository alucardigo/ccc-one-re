package com.cccis.cccone.views.kpi;

import com.cccis.cccone.app.AppViewModel;
import com.cccis.cccone.p002domainobjects.FeatureCodes;
import com.cccis.cccone.p002domainobjects.PermissionCodes;
import com.cccis.cccone.p002domainobjects.User;
import com.cccis.cccone.services.authorization.AuthorizationService;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: KPIPermissionsHelper.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\f\u001a\u00020\rH\u0016J\b\u0010\u000e\u001a\u00020\rH\u0016J\b\u0010\u000f\u001a\u00020\rH\u0016J\n\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\u00020\t8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000b¨\u0006\u0012"}, d2 = {"Lcom/cccis/cccone/views/kpi/KPIPermissionsHelper;", "Lcom/cccis/cccone/views/kpi/IKPIPermissionsHelper;", "authService", "Lcom/cccis/cccone/services/authorization/AuthorizationService;", "appViewModel", "Lcom/cccis/cccone/app/AppViewModel;", "<init>", "(Lcom/cccis/cccone/services/authorization/AuthorizationService;Lcom/cccis/cccone/app/AppViewModel;)V", "user", "Lcom/cccis/cccone/domainobjects/User;", "getUser", "()Lcom/cccis/cccone/domainobjects/User;", "doesUserHavePermission", "", "doesUserHaveAccess", "isKPIAvailable", "noPermissionsMessage", "Lcom/cccis/cccone/views/kpi/PermissionsErrorText;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class KPIPermissionsHelper implements IKPIPermissionsHelper {
    public static final int $stable = 8;
    private final AppViewModel appViewModel;
    private final AuthorizationService authService;

    @Inject
    public KPIPermissionsHelper(AuthorizationService authService, AppViewModel appViewModel) {
        Intrinsics.checkNotNullParameter(authService, "authService");
        Intrinsics.checkNotNullParameter(appViewModel, "appViewModel");
        this.authService = authService;
        this.appViewModel = appViewModel;
    }

    private final User getUser() {
        User user = this.appViewModel.getUser();
        Intrinsics.checkNotNullExpressionValue(user, "getUser(...)");
        return user;
    }

    @Override // com.cccis.cccone.views.kpi.IKPIPermissionsHelper
    public boolean doesUserHavePermission() {
        return getUser().hasPermission(PermissionCodes.canEditKPIs) || getUser().hasPermission(PermissionCodes.canPublishKPIs);
    }

    @Override // com.cccis.cccone.views.kpi.IKPIPermissionsHelper
    public boolean doesUserHaveAccess() {
        return this.authService.hasFeatureCode(FeatureCodes.CCWRO);
    }

    @Override // com.cccis.cccone.views.kpi.IKPIPermissionsHelper
    public boolean isKPIAvailable() {
        return !this.appViewModel.isUserTechnician() && this.authService.hasFeatureCode(FeatureCodes.KPI);
    }

    @Override // com.cccis.cccone.views.kpi.IKPIPermissionsHelper
    public PermissionsErrorText noPermissionsMessage() {
        if (!doesUserHaveAccess()) {
            return new PermissionsErrorText("Access denied", "KPIs are only available to shops with CCC ONE® Repair Workflow");
        }
        if (doesUserHavePermission()) {
            return null;
        }
        return new PermissionsErrorText("Insufficient permission", "You do not have permission to access KPIs");
    }
}
