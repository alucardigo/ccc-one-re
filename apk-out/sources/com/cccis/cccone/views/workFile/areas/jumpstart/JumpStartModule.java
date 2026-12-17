package com.cccis.cccone.views.workFile.areas.jumpstart;

import android.content.res.AssetManager;
import com.cccis.cccone.constants.SettingKeys;
import com.cccis.cccone.p002domainobjects.WorkFile;
import com.cccis.cccone.services.estimating.IEstimatingService;
import com.cccis.cccone.services.jumpstart.IJumpStartService;
import com.cccis.cccone.services.jumpstart.JumpStartService;
import com.cccis.cccone.services.jumpstart.MockJumpStartService;
import com.cccis.cccone.views.common.ViewScope;
import com.cccis.framework.core.android.configuration.UserSettingsService;
import com.cccis.framework.core.common.analytics.IAnalyticsService;
import com.cccis.framework.core.common.analytics.IPerfTrace;
import dagger.Module;
import dagger.Provides;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: JumpStartModule.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\bg\u0018\u0000 \u00022\u00020\u0001:\u0001\u0002¨\u0006\u0003À\u0006\u0003"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/jumpstart/JumpStartModule;", "", "Companion", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Module
public interface JumpStartModule {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.$$INSTANCE;

    /* JADX INFO: compiled from: JumpStartModule.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J:\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\b\b\u0001\u0010\u0010\u001a\u00020\u0011H\u0007¨\u0006\u0012"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/jumpstart/JumpStartModule$Companion;", "", "<init>", "()V", "provideJumpStartService", "Lcom/cccis/cccone/services/jumpstart/IJumpStartService;", "workFile", "Lcom/cccis/cccone/domainobjects/WorkFile;", "settingsService", "Lcom/cccis/framework/core/android/configuration/UserSettingsService;", "assetManager", "Landroid/content/res/AssetManager;", "estimatingService", "Lcom/cccis/cccone/services/estimating/IEstimatingService;", "analyticsService", "Lcom/cccis/framework/core/common/analytics/IAnalyticsService;", "jsPerfTracer", "Lcom/cccis/framework/core/common/analytics/IPerfTrace;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        private Companion() {
        }

        @Provides
        @ViewScope
        public final IJumpStartService provideJumpStartService(WorkFile workFile, UserSettingsService settingsService, AssetManager assetManager, IEstimatingService estimatingService, IAnalyticsService analyticsService, @Named("jumpstart") IPerfTrace jsPerfTracer) {
            Intrinsics.checkNotNullParameter(workFile, "workFile");
            Intrinsics.checkNotNullParameter(settingsService, "settingsService");
            Intrinsics.checkNotNullParameter(assetManager, "assetManager");
            Intrinsics.checkNotNullParameter(estimatingService, "estimatingService");
            Intrinsics.checkNotNullParameter(analyticsService, "analyticsService");
            Intrinsics.checkNotNullParameter(jsPerfTracer, "jsPerfTracer");
            if (((Boolean) settingsService.getSetting(SettingKeys.User.IsJumpStartMockDataEnabled, false)).booleanValue()) {
                return new MockJumpStartService(assetManager);
            }
            return new JumpStartService(workFile, estimatingService, analyticsService, jsPerfTracer);
        }
    }
}
