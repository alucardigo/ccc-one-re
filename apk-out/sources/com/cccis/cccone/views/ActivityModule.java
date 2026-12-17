package com.cccis.cccone.views;

import android.app.Activity;
import com.cccis.cccone.services.workfile.DiagnosticScanRestApi;
import com.cccis.cccone.views.feedback.FeedbackComponent;
import com.cccis.cccone.views.vinScan.VinScanActivityComponent;
import com.cccis.cccone.views.workFile.IWorkfileLauncher;
import com.cccis.cccone.views.workFile.WorkfileLauncher;
import com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.SopItemDetailComponent;
import com.cccis.cccone.views.workFile.areas.jumpstart.JumpStartComponent;
import com.cccis.cccone.views.workFile.areas.notes.createNote.CreateNoteComponent;
import com.cccis.cccone.views.workFile.areas.totalLoss.TotalLossComponent;
import com.cccis.cccone.views.workFile.photoCapture.WorkfileCameraComponent;
import com.cccis.cccone.views.workFile.photoViewer.WorkfilePhotoGalleryComponent;
import com.cccis.framework.core.android.base.ActivityScope;
import com.cccis.framework.core.android.security.IPermissionManager;
import com.cccis.framework.core.android.security.IPermissionService;
import com.cccis.framework.core.android.security.PermissionManager;
import com.cccis.framework.core.android.security.PermissionManagerDelegate;
import dagger.Binds;
import dagger.Module;
import dagger.Provides;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import retrofit2.Retrofit;

/* JADX INFO: compiled from: ActivityModule.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bg\u0018\u0000 \u00062\u00020\u0001:\u0001\u0006J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H'¨\u0006\u0007À\u0006\u0003"}, d2 = {"Lcom/cccis/cccone/views/ActivityModule;", "", "bindWorkfileLauncher", "Lcom/cccis/cccone/views/workFile/IWorkfileLauncher;", "impl", "Lcom/cccis/cccone/views/workFile/WorkfileLauncher;", "Companion", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Module(subcomponents = {VinScanActivityComponent.class, WorkfileCameraComponent.class, FeedbackComponent.class, CreateNoteComponent.class, SopItemDetailComponent.class, WorkfilePhotoGalleryComponent.class, JumpStartComponent.class, TotalLossComponent.class, ViewControllerComponent.class})
public interface ActivityModule {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.$$INSTANCE;

    @ActivityScope
    @Binds
    IWorkfileLauncher bindWorkfileLauncher(WorkfileLauncher impl);

    /* JADX INFO: compiled from: ActivityModule.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0007J\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0007¨\u0006\u0010"}, d2 = {"Lcom/cccis/cccone/views/ActivityModule$Companion;", "", "<init>", "()V", "providePermissionManager", "Lcom/cccis/framework/core/android/security/IPermissionManager;", "activity", "Landroid/app/Activity;", "delegate", "Lcom/cccis/framework/core/android/security/PermissionManagerDelegate;", "permissionService", "Lcom/cccis/framework/core/android/security/IPermissionService;", "provideDiagnosticScanRestApi", "Lcom/cccis/cccone/services/workfile/DiagnosticScanRestApi;", "retrofit", "Lretrofit2/Retrofit;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        private Companion() {
        }

        @Provides
        @Singleton
        public final IPermissionManager providePermissionManager(Activity activity, PermissionManagerDelegate delegate, IPermissionService permissionService) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(delegate, "delegate");
            Intrinsics.checkNotNullParameter(permissionService, "permissionService");
            return new PermissionManager(activity, delegate, permissionService);
        }

        @Provides
        @ActivityScope
        public final DiagnosticScanRestApi provideDiagnosticScanRestApi(Retrofit retrofit) {
            Intrinsics.checkNotNullParameter(retrofit, "retrofit");
            Object objCreate = retrofit.create(DiagnosticScanRestApi.class);
            Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
            return (DiagnosticScanRestApi) objCreate;
        }
    }
}
