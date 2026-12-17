package com.cccis.cccone.modules.error;

import com.cccis.cccone.views.logs.ApplicationInactivityServiceImpl;
import com.cccis.framework.ui.services.ApplicationInactivityService;
import dagger.Module;
import dagger.Provides;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import retrofit2.Retrofit;

/* JADX INFO: compiled from: ErrorModule.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\bg\u0018\u0000 \u00022\u00020\u0001:\u0001\u0002¨\u0006\u0003À\u0006\u0003"}, d2 = {"Lcom/cccis/cccone/modules/error/ErrorModule;", "", "Companion", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Module
public interface ErrorModule {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.$$INSTANCE;

    /* JADX INFO: compiled from: ErrorModule.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0007J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0007¨\u0006\n"}, d2 = {"Lcom/cccis/cccone/modules/error/ErrorModule$Companion;", "", "<init>", "()V", "provideInactivityService", "Lcom/cccis/framework/ui/services/ApplicationInactivityService;", "provideErrorReportingRestApi", "Lcom/cccis/cccone/modules/error/ErrorReportingRestApi;", "retrofit", "Lretrofit2/Retrofit;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        private Companion() {
        }

        @Provides
        @Singleton
        public final ApplicationInactivityService provideInactivityService() {
            return new ApplicationInactivityServiceImpl();
        }

        @Provides
        @Singleton
        public final ErrorReportingRestApi provideErrorReportingRestApi(Retrofit retrofit) {
            Intrinsics.checkNotNullParameter(retrofit, "retrofit");
            Object objCreate = retrofit.create(ErrorReportingRestApi.class);
            Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
            return (ErrorReportingRestApi) objCreate;
        }
    }
}
