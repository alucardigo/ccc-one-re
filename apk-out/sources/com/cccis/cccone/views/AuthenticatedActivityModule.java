package com.cccis.cccone.views;

import com.cccis.cccone.services.worker.WorkerRestAPI;
import com.cccis.cccone.services.workfile.DiagnosticScanRestApi;
import com.cccis.cccone.views.common.roSearch.RoSearchComponent;
import com.cccis.cccone.views.feedback.FeedbackComponent;
import com.cccis.cccone.views.myPay.paySheet.PaysheetComponent;
import com.cccis.cccone.views.vinScan.VinScanActivityComponent;
import com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.SopItemDetailComponent;
import com.cccis.cccone.views.workFile.areas.notes.createNote.CreateNoteComponent;
import com.cccis.cccone.views.workFile.photoCapture.WorkfileCameraComponent;
import com.cccis.cccone.views.workFile.photoViewer.WorkfilePhotoGalleryComponent;
import com.cccis.framework.core.android.base.ActivityScope;
import dagger.Module;
import dagger.Provides;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import retrofit2.Retrofit;

/* JADX INFO: compiled from: AuthenticatedActivityModule.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\bg\u0018\u0000 \u00022\u00020\u0001:\u0001\u0002¨\u0006\u0003À\u0006\u0003"}, d2 = {"Lcom/cccis/cccone/views/AuthenticatedActivityModule;", "", "Companion", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Module(subcomponents = {VinScanActivityComponent.class, WorkfileCameraComponent.class, FeedbackComponent.class, CreateNoteComponent.class, SopItemDetailComponent.class, WorkfilePhotoGalleryComponent.class, ViewControllerComponent.class, PaysheetComponent.class, RoSearchComponent.class})
public interface AuthenticatedActivityModule {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.$$INSTANCE;

    /* JADX INFO: compiled from: AuthenticatedActivityModule.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0007H\u0007¨\u0006\n"}, d2 = {"Lcom/cccis/cccone/views/AuthenticatedActivityModule$Companion;", "", "<init>", "()V", "provideDiagnosticScanRestApi", "Lcom/cccis/cccone/services/workfile/DiagnosticScanRestApi;", "retrofit", "Lretrofit2/Retrofit;", "provideWorkerRestApi", "Lcom/cccis/cccone/services/worker/WorkerRestAPI;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        private Companion() {
        }

        @Provides
        @ActivityScope
        public final DiagnosticScanRestApi provideDiagnosticScanRestApi(Retrofit retrofit) {
            Intrinsics.checkNotNullParameter(retrofit, "retrofit");
            Object objCreate = retrofit.create(DiagnosticScanRestApi.class);
            Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
            return (DiagnosticScanRestApi) objCreate;
        }

        @Provides
        @ActivityScope
        public final WorkerRestAPI provideWorkerRestApi(Retrofit retrofit) {
            Intrinsics.checkNotNullParameter(retrofit, "retrofit");
            Object objCreate = retrofit.create(WorkerRestAPI.class);
            Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
            return (WorkerRestAPI) objCreate;
        }
    }
}
