package com.cccis.cccone.app;

import android.app.Application;
import android.content.Context;
import android.content.res.AssetManager;
import android.util.DisplayMetrics;
import com.cccis.cccone.domainObjects.rfcloud.ClientInfo;
import com.cccis.cccone.tools.ApplicationUtil;
import com.cccis.cccone.views.workFile.areas.vehicle.claimOffice.ClaimOfficeImpactPointRepository;
import com.cccis.framework.core.android.base.ForApplication;
import com.cccis.framework.core.android.net.NetworkConnectivityService;
import com.cccis.framework.core.android.net.NetworkConnectivityServiceImpl;
import com.cccis.framework.core.android.objectModel.IdmErrorCodes;
import com.cccis.framework.core.android.objectModel.OamErrorCodes;
import com.cccis.framework.core.android.tools.DeviceUtil;
import com.cccis.framework.core.android.tools.ITimeFormatProvider;
import com.cccis.framework.core.android.tools.IVibrateBeepManager;
import com.cccis.framework.core.android.tools.TimeFormatProvider;
import com.cccis.framework.core.android.tools.VibrateBeepManager;
import com.cccis.framework.core.common.objectmodel.Size;
import com.squareup.otto.Bus;
import dagger.Binds;
import dagger.Module;
import dagger.Provides;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AndroidModule.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bg\u0018\u0000 \f2\u00020\u0001:\u0001\fJ\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H'J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\bH'J\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u0004\u001a\u00020\u000bH'¨\u0006\rÀ\u0006\u0003"}, d2 = {"Lcom/cccis/cccone/app/AndroidModule;", "", "bindNetworkConnectivityService", "Lcom/cccis/framework/core/android/net/NetworkConnectivityService;", "impl", "Lcom/cccis/framework/core/android/net/NetworkConnectivityServiceImpl;", "bindVibrateBeepManager", "Lcom/cccis/framework/core/android/tools/IVibrateBeepManager;", "Lcom/cccis/framework/core/android/tools/VibrateBeepManager;", "bindDateFormatProvider", "Lcom/cccis/framework/core/android/tools/ITimeFormatProvider;", "Lcom/cccis/framework/core/android/tools/TimeFormatProvider;", "Companion", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Module
public interface AndroidModule {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.$$INSTANCE;

    @Singleton
    @Binds
    ITimeFormatProvider bindDateFormatProvider(TimeFormatProvider impl);

    @Singleton
    @Binds
    NetworkConnectivityService bindNetworkConnectivityService(NetworkConnectivityServiceImpl impl);

    @Singleton
    @Binds
    IVibrateBeepManager bindVibrateBeepManager(VibrateBeepManager impl);

    /* JADX INFO: compiled from: AndroidModule.kt */
    @Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u00020\u00052\b\b\u0001\u0010\u0006\u001a\u00020\u0007H\u0007J\b\u0010\b\u001a\u00020\tH\u0007J\u0012\u0010\n\u001a\u00020\u000b2\b\b\u0001\u0010\u0006\u001a\u00020\u0007H\u0007J\u0012\u0010\f\u001a\u00020\r2\b\b\u0001\u0010\u0006\u001a\u00020\u0007H\u0007J\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0007J\u0010\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u000fH\u0007J\u0010\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0006\u001a\u00020\u0007H\u0002¨\u0006\u0017"}, d2 = {"Lcom/cccis/cccone/app/AndroidModule$Companion;", "", "<init>", "()V", "provideClientInfo", "Lcom/cccis/cccone/domainObjects/rfcloud/ClientInfo;", "context", "Landroid/content/Context;", "provideEventBus", "Lcom/squareup/otto/Bus;", "provideOamErrorCodes", "Lcom/cccis/framework/core/android/objectModel/OamErrorCodes;", "provideIdmErrorCodes", "Lcom/cccis/framework/core/android/objectModel/IdmErrorCodes;", "provideAssetManager", "Landroid/content/res/AssetManager;", "app", "Landroid/app/Application;", "provideClaimOfficeImpactPointRepository", "Lcom/cccis/cccone/views/workFile/areas/vehicle/claimOffice/ClaimOfficeImpactPointRepository;", "assetManager", "getScreenDimensions", "Lcom/cccis/framework/core/common/objectmodel/Size;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        private Companion() {
        }

        @Provides
        public final ClientInfo provideClientInfo(@ForApplication Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            Size screenDimensions = getScreenDimensions(context);
            String systemNameWithVersion = DeviceUtil.getSystemNameWithVersion();
            Intrinsics.checkNotNullExpressionValue(systemNameWithVersion, "getSystemNameWithVersion(...)");
            String deviceName = DeviceUtil.getDeviceName();
            Intrinsics.checkNotNullExpressionValue(deviceName, "getDeviceName(...)");
            String str = ApplicationUtil.getApplicationVersion() + "." + ApplicationUtil.getApplicationBuildNumber();
            String buildString = ApplicationUtil.getBuildString();
            Intrinsics.checkNotNullExpressionValue(buildString, "getBuildString(...)");
            return new ClientInfo(systemNameWithVersion, deviceName, str, buildString, screenDimensions.getWidth() + "x" + screenDimensions.getHeight());
        }

        @Provides
        @Singleton
        public final Bus provideEventBus() {
            return new Bus();
        }

        @Provides
        @Singleton
        public final OamErrorCodes provideOamErrorCodes(@ForApplication Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            return new OamErrorCodes(context.getAssets());
        }

        @Provides
        @Singleton
        public final IdmErrorCodes provideIdmErrorCodes(@ForApplication Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            return new IdmErrorCodes(context.getAssets());
        }

        @Provides
        @Singleton
        public final AssetManager provideAssetManager(Application app) {
            Intrinsics.checkNotNullParameter(app, "app");
            AssetManager assets = app.getAssets();
            Intrinsics.checkNotNullExpressionValue(assets, "getAssets(...)");
            return assets;
        }

        @Provides
        @Singleton
        public final ClaimOfficeImpactPointRepository provideClaimOfficeImpactPointRepository(AssetManager assetManager) {
            Intrinsics.checkNotNullParameter(assetManager, "assetManager");
            return new ClaimOfficeImpactPointRepository(assetManager);
        }

        private final Size getScreenDimensions(Context context) {
            DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
            return new Size(displayMetrics.widthPixels, displayMetrics.heightPixels);
        }
    }
}
