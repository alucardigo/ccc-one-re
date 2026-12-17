package com.cccis.cccone.app;

import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.security.keystore.KeyGenParameterSpec;
import androidx.core.app.NotificationCompat;
import androidx.core.content.ContextCompat;
import androidx.security.crypto.EncryptedSharedPreferences;
import androidx.security.crypto.MasterKeys;
import com.cccis.cccone.app.coroutine.IoDispatcher;
import com.cccis.cccone.app.okta.CredentialTokenStorage;
import com.cccis.cccone.app.okta.DefaultCredentialSharedPrefs;
import com.cccis.cccone.app.preferences.IRFSharedPreferences;
import com.cccis.cccone.app.tasks.BackgroundTaskProcessorFactory;
import com.cccis.cccone.app.tasks.BackgroundTaskServiceConnection;
import com.cccis.cccone.domainObjects.rfcloud.ClientInfo;
import com.cccis.cccone.rfmobilex.error.ApplicationClientInfo;
import com.cccis.cccone.rfmobilex.error.ApplicationPermissionInfo;
import com.cccis.cccone.rfmobilex.error.ApplicationPermissionSet;
import com.cccis.cccone.services.appInstall.ApplicationInstallService;
import com.cccis.cccone.services.appInstall.IApplicationInstallService;
import com.cccis.cccone.services.applicationMigration.ApplicationMigrationService;
import com.cccis.cccone.services.applicationMigration.ApplicationMigrationServiceImpl;
import com.cccis.cccone.services.notification.IBackgroundPushNotificationService;
import com.cccis.cccone.services.notification.PushNotificationService;
import com.cccis.cccone.services.sso.IOktaService;
import com.cccis.cccone.services.sso.OktaService;
import com.cccis.cccone.views.repairMethods.RepairMethodsCache;
import com.cccis.cccone.views.workFile.areas.jumpstart.disambiguation.graphics.svg.SVGCache;
import com.cccis.cccone.xrfmobile.services.ApplicationSettingsServiceWrapper;
import com.cccis.cccone.xrfmobile.services.settings.IApplicationSettingsService;
import com.cccis.core.android.tasks.IBackgroundTaskProcessorFactory;
import com.cccis.framework.camera.CameraParameterCache;
import com.cccis.framework.core.android.async.CoroutineApplicationScope;
import com.cccis.framework.core.android.async.Dispatcher;
import com.cccis.framework.core.android.async.DispatcherKt;
import com.cccis.framework.core.android.base.ForApplication;
import com.cccis.framework.core.android.configuration.ApplicationSettingsService;
import com.cccis.framework.core.android.imaging.ImageUtil;
import com.cccis.framework.core.android.security.IPermissionService;
import com.cccis.framework.core.android.security.PermissionService;
import com.cccis.framework.core.android.tools.ScreenUtil;
import com.cccis.framework.core.common.caching.BitmapCache;
import com.cccis.framework.core.common.caching.FileSystemCache;
import com.cccis.framework.core.common.caching.SecureBitmapCache;
import com.cccis.framework.core.common.caching.SecureFileSystemCache;
import com.cccis.framework.core.common.dependencyInjection.IAppComponentProvider;
import com.cccis.framework.core.common.dependencyInjection.IDaggerComponent;
import com.cccis.framework.core.common.objectmodel.Size;
import com.cccis.framework.ui.R;
import com.cccis.framework.ui.android.CCCApplication;
import dagger.Binds;
import dagger.Module;
import dagger.Provides;
import java.io.IOException;
import java.security.GeneralSecurityException;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Named;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: compiled from: AppModule.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bg\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H'J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\bH'J\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH'J\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0004\u001a\u00020\u000fH'J\u0010\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0004\u001a\u00020\u0012H'¨\u0006\u0014À\u0006\u0003"}, d2 = {"Lcom/cccis/cccone/app/AppModule;", "", "bindOktaService", "Lcom/cccis/cccone/services/sso/IOktaService;", "impl", "Lcom/cccis/cccone/services/sso/OktaService;", "bindPushNotificationService", "Lcom/cccis/cccone/services/notification/IBackgroundPushNotificationService;", "Lcom/cccis/cccone/services/notification/PushNotificationService;", "bindAppContext", "Landroid/content/Context;", "app", "Landroid/app/Application;", "bindApplicationMigrationService", "Lcom/cccis/cccone/services/applicationMigration/ApplicationMigrationService;", "Lcom/cccis/cccone/services/applicationMigration/ApplicationMigrationServiceImpl;", "bindApplicationInstallService", "Lcom/cccis/cccone/services/appInstall/IApplicationInstallService;", "Lcom/cccis/cccone/services/appInstall/ApplicationInstallService;", "Companion", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Module
public interface AppModule {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.$$INSTANCE;

    @Singleton
    @ForApplication
    @Binds
    Context bindAppContext(Application app);

    @Singleton
    @Binds
    IApplicationInstallService bindApplicationInstallService(ApplicationInstallService impl);

    @Singleton
    @Binds
    ApplicationMigrationService bindApplicationMigrationService(ApplicationMigrationServiceImpl impl);

    @Singleton
    @Binds
    IOktaService bindOktaService(OktaService impl);

    @Singleton
    @Binds
    IBackgroundPushNotificationService bindPushNotificationService(PushNotificationService impl);

    /* JADX INFO: compiled from: AppModule.kt */
    @Metadata(d1 = {"\u0000º\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0007J\b\u0010\u0006\u001a\u00020\u0007H\u0007J\u0012\u0010\b\u001a\u00020\t2\b\b\u0001\u0010\n\u001a\u00020\u000bH\u0007J\u0012\u0010\f\u001a\u00020\r2\b\b\u0001\u0010\u000e\u001a\u00020\u0005H\u0007J\b\u0010\u000f\u001a\u00020\u0010H\u0007J\u0010\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014H\u0007J\u0010\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0013\u001a\u00020\u0014H\u0007J\u001c\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u00122\n\u0010\u001a\u001a\u0006\u0012\u0002\b\u00030\u001bH\u0007J\u0010\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u0013\u001a\u00020\u0014H\u0007J\u0016\u0010\u001e\u001a\u0006\u0012\u0002\b\u00030\u001f2\b\b\u0001\u0010\n\u001a\u00020\u000bH\u0007J\u0016\u0010 \u001a\u0006\u0012\u0002\b\u00030\u001b2\b\b\u0001\u0010\n\u001a\u00020\u000bH\u0007J\u0010\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020$H\u0007J\u0012\u0010'\u001a\u00020(2\b\b\u0001\u0010\n\u001a\u00020\u000bH\u0007J\u0012\u0010)\u001a\u00020*2\b\b\u0001\u0010\n\u001a\u00020\u000bH\u0007J\u0012\u0010+\u001a\u00020,2\b\b\u0001\u0010\n\u001a\u00020\u000bH\u0007J\u0012\u0010-\u001a\u00020.2\b\b\u0001\u0010\n\u001a\u00020\u000bH\u0007J\u0018\u0010/\u001a\u0002002\u0006\u00101\u001a\u0002022\u0006\u00103\u001a\u000204H\u0007J\u0010\u00105\u001a\u0002042\u0006\u00106\u001a\u000207H\u0007J\u0018\u00108\u001a\u0002072\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u00109\u001a\u00020:H\u0007J \u0010;\u001a\u00020\t2\u0006\u0010<\u001a\u00020\u000b2\u0006\u0010=\u001a\u00020>2\u0006\u0010?\u001a\u00020@H\u0003R\u000e\u0010%\u001a\u00020&X\u0082T¢\u0006\u0002\n\u0000¨\u0006A"}, d2 = {"Lcom/cccis/cccone/app/AppModule$Companion;", "", "<init>", "()V", "providesIoDispatcher", "Lkotlinx/coroutines/CoroutineDispatcher;", "providesRepairMethodsCache", "Lcom/cccis/cccone/views/repairMethods/RepairMethodsCache;", "providesDefaultCredentialSharedPrefs", "Landroid/content/SharedPreferences;", "context", "Landroid/content/Context;", "provideCredentialTokenStorage", "Lcom/cccis/cccone/app/okta/CredentialTokenStorage;", "ioDispatcher", "provideDispatcher", "Lcom/cccis/framework/core/android/async/Dispatcher;", "provideBackgroundTaskProcessor", "Lcom/cccis/core/android/tasks/IBackgroundTaskProcessorFactory;", "app", "Landroid/app/Application;", "provideCCCApplication", "Lcom/cccis/framework/ui/android/CCCApplication;", "provideBackgroundTaskServiceConnection", "Lcom/cccis/cccone/app/tasks/BackgroundTaskServiceConnection;", "backgroundTaskProcessorFactory", "fileSystemCache", "Lcom/cccis/framework/core/common/caching/SecureFileSystemCache;", "provideCancelIcon", "Landroid/graphics/Bitmap;", "provideFileSystemCache", "Lcom/cccis/framework/core/common/caching/FileSystemCache;", "provideSecureFileSystemCache", "provideSharedApplicationSettingsService", "Lcom/cccis/cccone/xrfmobile/services/settings/IApplicationSettingsService;", "applicationSettingsService", "Lcom/cccis/framework/core/android/configuration/ApplicationSettingsService;", "MAX_BITMAP_MEMORY_CACHE_SIZE", "", "provideBitmapCache", "Lcom/cccis/framework/core/common/caching/BitmapCache;", "provideSecureBitmapCache", "Lcom/cccis/framework/core/common/caching/SecureBitmapCache;", "provideSVGCache", "Lcom/cccis/cccone/views/workFile/areas/jumpstart/disambiguation/graphics/svg/SVGCache;", "provideCameraParameterCache", "Lcom/cccis/framework/camera/CameraParameterCache;", "provideApplicationClientInfo", "Lcom/cccis/cccone/rfmobilex/error/ApplicationClientInfo;", "clientInfo", "Lcom/cccis/cccone/domainObjects/rfcloud/ClientInfo;", "permissionSet", "Lcom/cccis/cccone/rfmobilex/error/ApplicationPermissionSet;", "provideApplicationPermissionSet", NotificationCompat.CATEGORY_SERVICE, "Lcom/cccis/framework/core/android/security/IPermissionService;", "providePermissionService", "sharedPreferences", "Lcom/cccis/cccone/app/preferences/IRFSharedPreferences;", "createSharedPreferences", "applicationContext", "fileName", "", "keyGenParameterSpec", "Landroid/security/keystore/KeyGenParameterSpec;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();
        private static final int MAX_BITMAP_MEMORY_CACHE_SIZE = 8192000;

        private Companion() {
        }

        @Provides
        @IoDispatcher
        public final CoroutineDispatcher providesIoDispatcher() {
            return Dispatchers.getIO();
        }

        @Provides
        @Singleton
        public final RepairMethodsCache providesRepairMethodsCache() {
            return new RepairMethodsCache();
        }

        @DefaultCredentialSharedPrefs
        @Provides
        @Singleton
        public final SharedPreferences providesDefaultCredentialSharedPrefs(@ForApplication Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            KeyGenParameterSpec AES256_GCM_SPEC = MasterKeys.AES256_GCM_SPEC;
            Intrinsics.checkNotNullExpressionValue(AES256_GCM_SPEC, "AES256_GCM_SPEC");
            return createSharedPreferences(context, "com.cccis.cccone.non_biometric.storage", AES256_GCM_SPEC);
        }

        @Provides
        @Singleton
        public final CredentialTokenStorage provideCredentialTokenStorage(@IoDispatcher CoroutineDispatcher ioDispatcher) {
            Intrinsics.checkNotNullParameter(ioDispatcher, "ioDispatcher");
            return new CredentialTokenStorage(ioDispatcher);
        }

        @Provides
        @Singleton
        public final Dispatcher provideDispatcher() {
            return DispatcherKt.getDefaultDispatcher();
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Provides
        @Singleton
        public final IBackgroundTaskProcessorFactory provideBackgroundTaskProcessor(Application app) {
            Intrinsics.checkNotNullParameter(app, "app");
            IDaggerComponent appComponent = ((IAppComponentProvider) app).getAppComponent();
            Intrinsics.checkNotNull(appComponent, "null cannot be cast to non-null type com.cccis.cccone.app.AppComponent");
            return new BackgroundTaskProcessorFactory((AppComponent) appComponent);
        }

        @Provides
        @Singleton
        @ForApplication
        public final CCCApplication provideCCCApplication(Application app) {
            Intrinsics.checkNotNullParameter(app, "app");
            return (CCCApplication) app;
        }

        @Provides
        @Singleton
        public final BackgroundTaskServiceConnection provideBackgroundTaskServiceConnection(IBackgroundTaskProcessorFactory backgroundTaskProcessorFactory, SecureFileSystemCache<?> fileSystemCache) {
            Intrinsics.checkNotNullParameter(backgroundTaskProcessorFactory, "backgroundTaskProcessorFactory");
            Intrinsics.checkNotNullParameter(fileSystemCache, "fileSystemCache");
            return new BackgroundTaskServiceConnection(backgroundTaskProcessorFactory, fileSystemCache);
        }

        @Provides
        @Singleton
        @Named("cancelIcon")
        public final Bitmap provideCancelIcon(Application app) {
            Intrinsics.checkNotNullParameter(app, "app");
            Application application = app;
            int iConvertDipToPixel = (int) ScreenUtil.convertDipToPixel((Context) application, 12);
            Drawable drawable = ContextCompat.getDrawable(application, R.drawable.x_mask_16x16);
            Intrinsics.checkNotNull(drawable, "null cannot be cast to non-null type android.graphics.drawable.BitmapDrawable");
            Bitmap bitmapResizeImage = ImageUtil.resizeImage(((BitmapDrawable) drawable).getBitmap(), new Size(iConvertDipToPixel, iConvertDipToPixel));
            Intrinsics.checkNotNullExpressionValue(bitmapResizeImage, "resizeImage(...)");
            return bitmapResizeImage;
        }

        @Provides
        @Singleton
        public final FileSystemCache<?> provideFileSystemCache(@ForApplication Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            return new FileSystemCache<>(context);
        }

        @Provides
        @Singleton
        public final SecureFileSystemCache<?> provideSecureFileSystemCache(@ForApplication Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            return new SecureFileSystemCache<>(context);
        }

        @Provides
        @Singleton
        public final IApplicationSettingsService provideSharedApplicationSettingsService(ApplicationSettingsService applicationSettingsService) {
            Intrinsics.checkNotNullParameter(applicationSettingsService, "applicationSettingsService");
            return new ApplicationSettingsServiceWrapper(applicationSettingsService);
        }

        @Provides
        @Singleton
        public final BitmapCache provideBitmapCache(@ForApplication Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            return new BitmapCache(Integer.valueOf(MAX_BITMAP_MEMORY_CACHE_SIZE), new FileSystemCache(context, "bitmap", true));
        }

        @Provides
        @Singleton
        public final SecureBitmapCache provideSecureBitmapCache(@ForApplication Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            return new SecureBitmapCache(context, MAX_BITMAP_MEMORY_CACHE_SIZE);
        }

        @Provides
        @Singleton
        public final SVGCache provideSVGCache(@ForApplication Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            return new SVGCache(context);
        }

        @Provides
        @Singleton
        public final CameraParameterCache provideCameraParameterCache(@ForApplication Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            return new CameraParameterCache(context, CoroutineApplicationScope.INSTANCE.getIoThreadScope());
        }

        @Provides
        @Singleton
        public final ApplicationClientInfo provideApplicationClientInfo(ClientInfo clientInfo, ApplicationPermissionSet permissionSet) {
            Intrinsics.checkNotNullParameter(clientInfo, "clientInfo");
            Intrinsics.checkNotNullParameter(permissionSet, "permissionSet");
            return new ApplicationClientInfo(clientInfo, permissionSet);
        }

        @Provides
        @Singleton
        public final ApplicationPermissionSet provideApplicationPermissionSet(IPermissionService service) {
            Intrinsics.checkNotNullParameter(service, "service");
            List<String> listListOf = CollectionsKt.listOf((Object[]) new String[]{"android.permission.WRITE_EXTERNAL_STORAGE", "android.permission.READ_EXTERNAL_STORAGE", "android.permission.CAMERA", "android.permission.CALL_PHONE", "android.permission.USE_FINGERPRINT"});
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listListOf, 10));
            for (String str : listListOf) {
                arrayList.add(new ApplicationPermissionInfo(str, service.hasPermission(str)));
            }
            return new ApplicationPermissionSet(arrayList);
        }

        @Provides
        @Singleton
        public final IPermissionService providePermissionService(Application app, IRFSharedPreferences sharedPreferences) {
            Intrinsics.checkNotNullParameter(app, "app");
            Intrinsics.checkNotNullParameter(sharedPreferences, "sharedPreferences");
            return new PermissionService(app, sharedPreferences);
        }

        private final SharedPreferences createSharedPreferences(final Context applicationContext, final String fileName, KeyGenParameterSpec keyGenParameterSpec) throws GeneralSecurityException, IOException {
            Function1 function1 = new Function1() { // from class: com.cccis.cccone.app.AppModule$Companion$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return AppModule.Companion.createSharedPreferences$lambda$0(fileName, applicationContext, (String) obj);
                }
            };
            try {
                String orCreate = MasterKeys.getOrCreate(keyGenParameterSpec);
                Intrinsics.checkNotNullExpressionValue(orCreate, "getOrCreate(...)");
                Object objInvoke = function1.invoke(orCreate);
                Intrinsics.checkNotNull(objInvoke);
                return (SharedPreferences) objInvoke;
            } catch (KeyStoreException unused) {
                KeyStore keyStore = KeyStore.getInstance("AndroidKeystore");
                keyStore.load(null);
                keyStore.deleteEntry(keyGenParameterSpec.getKeystoreAlias());
                applicationContext.getSharedPreferences(fileName, 0).edit().clear().commit();
                String orCreate2 = MasterKeys.getOrCreate(keyGenParameterSpec);
                Intrinsics.checkNotNullExpressionValue(orCreate2, "getOrCreate(...)");
                Object objInvoke2 = function1.invoke(orCreate2);
                Intrinsics.checkNotNull(objInvoke2);
                return (SharedPreferences) objInvoke2;
            } catch (Exception unused2) {
                applicationContext.getSharedPreferences(fileName, 0).edit().clear().commit();
                String orCreate3 = MasterKeys.getOrCreate(keyGenParameterSpec);
                Intrinsics.checkNotNullExpressionValue(orCreate3, "getOrCreate(...)");
                Object objInvoke3 = function1.invoke(orCreate3);
                Intrinsics.checkNotNull(objInvoke3);
                return (SharedPreferences) objInvoke3;
            }
        }

        static final SharedPreferences createSharedPreferences$lambda$0(String str, Context context, String masterKeyAlias) {
            Intrinsics.checkNotNullParameter(masterKeyAlias, "masterKeyAlias");
            return EncryptedSharedPreferences.create(str, masterKeyAlias, context, EncryptedSharedPreferences.PrefKeyEncryptionScheme.AES256_SIV, EncryptedSharedPreferences.PrefValueEncryptionScheme.AES256_GCM);
        }
    }
}
