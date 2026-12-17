package com.cccis.cccone.app.imaging;

import com.cccis.cccone.services.attachment.AttachmentRestApi;
import com.cccis.cccone.services.attachment.AttachmentService;
import com.cccis.cccone.services.attachment.AttachmentServiceImpl;
import com.cccis.cccone.services.attachment.AttachmentUploadRestApi;
import com.cccis.cccone.xrfmobile.services.environment.IEnvironmentSettingsService;
import com.cccis.framework.core.android.imaging.BitmapProviderFactory;
import com.google.gson.Gson;
import dagger.Binds;
import dagger.Module;
import dagger.Provides;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.OkHttpClient;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

/* JADX INFO: compiled from: ImagingModule.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bg\u0018\u0000 \t2\u00020\u0001:\u0001\tJ\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H'J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\bH'¨\u0006\nÀ\u0006\u0003"}, d2 = {"Lcom/cccis/cccone/app/imaging/ImagingModule;", "", "bindAttachmentService", "Lcom/cccis/cccone/services/attachment/AttachmentService;", "impl", "Lcom/cccis/cccone/services/attachment/AttachmentServiceImpl;", "bindBitmapProviderFactory", "Lcom/cccis/framework/core/android/imaging/BitmapProviderFactory;", "Lcom/cccis/cccone/app/imaging/BitmapProviderFactoryImpl;", "Companion", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Module
public interface ImagingModule {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.$$INSTANCE;

    @Singleton
    @Binds
    AttachmentService bindAttachmentService(AttachmentServiceImpl impl);

    @Singleton
    @Binds
    BitmapProviderFactory bindBitmapProviderFactory(BitmapProviderFactoryImpl impl);

    /* JADX INFO: compiled from: ImagingModule.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u00020\u00052\b\b\u0001\u0010\u0006\u001a\u00020\u0007H\u0007J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0007H\u0007J \u0010\n\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0007¨\u0006\u0011"}, d2 = {"Lcom/cccis/cccone/app/imaging/ImagingModule$Companion;", "", "<init>", "()V", "provideAttachmentUploadRestApi", "Lcom/cccis/cccone/services/attachment/AttachmentUploadRestApi;", "retrofit", "Lretrofit2/Retrofit;", "provideAttachmentRestApi", "Lcom/cccis/cccone/services/attachment/AttachmentRestApi;", "provideRetrofit", "gson", "Lcom/google/gson/Gson;", "environmentSettingsService", "Lcom/cccis/cccone/xrfmobile/services/environment/IEnvironmentSettingsService;", "okHttpClient", "Lokhttp3/OkHttpClient;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        private Companion() {
        }

        @Provides
        @Singleton
        public final AttachmentUploadRestApi provideAttachmentUploadRestApi(@ForAttachmentUpload Retrofit retrofit) {
            Intrinsics.checkNotNullParameter(retrofit, "retrofit");
            Object objCreate = retrofit.create(AttachmentUploadRestApi.class);
            Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
            return (AttachmentUploadRestApi) objCreate;
        }

        @Provides
        @Singleton
        public final AttachmentRestApi provideAttachmentRestApi(Retrofit retrofit) {
            Intrinsics.checkNotNullParameter(retrofit, "retrofit");
            Object objCreate = retrofit.create(AttachmentRestApi.class);
            Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
            return (AttachmentRestApi) objCreate;
        }

        @ForAttachmentUpload
        @Provides
        @Singleton
        public final Retrofit provideRetrofit(Gson gson, IEnvironmentSettingsService environmentSettingsService, OkHttpClient okHttpClient) {
            Intrinsics.checkNotNullParameter(gson, "gson");
            Intrinsics.checkNotNullParameter(environmentSettingsService, "environmentSettingsService");
            Intrinsics.checkNotNullParameter(okHttpClient, "okHttpClient");
            Retrofit retrofitBuild = new Retrofit.Builder().baseUrl(environmentSettingsService.getSelectedEnvironment().getUrl()).client(okHttpClient).addConverterFactory(GsonConverterFactory.create(gson)).build();
            Intrinsics.checkNotNullExpressionValue(retrofitBuild, "build(...)");
            return retrofitBuild;
        }
    }
}
