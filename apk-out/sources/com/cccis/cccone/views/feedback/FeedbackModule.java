package com.cccis.cccone.views.feedback;

import com.cccis.cccone.app.AppViewModel;
import com.cccis.cccone.services.feedback.ISubmitFeedbackService;
import com.cccis.cccone.services.feedback.SubmitFeedbackApi;
import com.cccis.cccone.services.feedback.SubmitFeedbackService;
import com.cccis.cccone.views.common.ViewScope;
import dagger.Module;
import dagger.Provides;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import retrofit2.Retrofit;

/* JADX INFO: compiled from: FeedbackModule.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\bg\u0018\u0000 \u00022\u00020\u0001:\u0001\u0002¨\u0006\u0003À\u0006\u0003"}, d2 = {"Lcom/cccis/cccone/views/feedback/FeedbackModule;", "", "Companion", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Module
public interface FeedbackModule {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.$$INSTANCE;

    /* JADX INFO: compiled from: FeedbackModule.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007J\u0018\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\fH\u0007¨\u0006\r"}, d2 = {"Lcom/cccis/cccone/views/feedback/FeedbackModule$Companion;", "", "<init>", "()V", "provideSubmitFeedbackApi", "Lcom/cccis/cccone/services/feedback/SubmitFeedbackApi;", "retrofit", "Lretrofit2/Retrofit;", "provideSubmitFeedbackService", "Lcom/cccis/cccone/services/feedback/ISubmitFeedbackService;", "api", "appVm", "Lcom/cccis/cccone/app/AppViewModel;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        private Companion() {
        }

        @Provides
        @ViewScope
        public final SubmitFeedbackApi provideSubmitFeedbackApi(Retrofit retrofit) {
            Intrinsics.checkNotNullParameter(retrofit, "retrofit");
            Object objCreate = retrofit.create(SubmitFeedbackApi.class);
            Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
            return (SubmitFeedbackApi) objCreate;
        }

        @Provides
        @ViewScope
        public final ISubmitFeedbackService provideSubmitFeedbackService(SubmitFeedbackApi api, AppViewModel appVm) {
            Intrinsics.checkNotNullParameter(api, "api");
            Intrinsics.checkNotNullParameter(appVm, "appVm");
            return new SubmitFeedbackService(api, appVm.getUserId());
        }
    }
}
