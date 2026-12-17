package com.cccis.cccone.services.workfile;

import android.content.res.AssetManager;
import com.cccis.cccone.constants.SettingKeys;
import com.cccis.cccone.p002domainobjects.WorkFile;
import com.cccis.framework.core.android.configuration.UserSettingsService;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: EstimateControllerFactory.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B)\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u0006\u0010\f\u001a\u00020\rR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/cccis/cccone/services/workfile/EstimateControllerFactory;", "", "workfile", "Lcom/cccis/cccone/domainobjects/WorkFile;", "userSettingsService", "Lcom/cccis/framework/core/android/configuration/UserSettingsService;", "workfileService", "Lcom/cccis/cccone/services/workfile/IWorkfileService;", "assetManager", "Landroid/content/res/AssetManager;", "<init>", "(Lcom/cccis/cccone/domainobjects/WorkFile;Lcom/cccis/framework/core/android/configuration/UserSettingsService;Lcom/cccis/cccone/services/workfile/IWorkfileService;Landroid/content/res/AssetManager;)V", "createInstance", "Lcom/cccis/cccone/services/workfile/IEstimateController;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class EstimateControllerFactory {
    public static final int $stable = 8;
    private final AssetManager assetManager;
    private final UserSettingsService userSettingsService;
    private final WorkFile workfile;
    private final IWorkfileService workfileService;

    @Inject
    public EstimateControllerFactory(WorkFile workfile, UserSettingsService userSettingsService, IWorkfileService workfileService, AssetManager assetManager) {
        Intrinsics.checkNotNullParameter(workfile, "workfile");
        Intrinsics.checkNotNullParameter(userSettingsService, "userSettingsService");
        Intrinsics.checkNotNullParameter(workfileService, "workfileService");
        Intrinsics.checkNotNullParameter(assetManager, "assetManager");
        this.workfile = workfile;
        this.userSettingsService = userSettingsService;
        this.workfileService = workfileService;
        this.assetManager = assetManager;
    }

    public final IEstimateController createInstance() {
        if (((Boolean) this.userSettingsService.getSetting(SettingKeys.User.IsJumpStartMockDataEnabled, false)).booleanValue()) {
            Long id = this.workfile.id;
            Intrinsics.checkNotNullExpressionValue(id, "id");
            return new EstimateController(id.longValue(), new MockWorkfileService(this.assetManager));
        }
        Long id2 = this.workfile.id;
        Intrinsics.checkNotNullExpressionValue(id2, "id");
        return new EstimateController(id2.longValue(), this.workfileService);
    }
}
