package com.cccis.cccone.views.workFile.common;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import com.cccis.cccone.app.BaseRFActivity;
import com.cccis.cccone.p002domainobjects.WorkFile;
import com.cccis.cccone.p002domainobjects.workfile.IWorkfileRepository;
import com.cccis.framework.core.android.async.CoroutineActivity;
import java.util.concurrent.CancellationException;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.NonCancellable;

/* JADX INFO: compiled from: WorkfileActivityBase.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0017\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001cH\u0014J\b\u0010\u001d\u001a\u00020\u001aH\u0014R\u0014\u0010\u0007\u001a\u00020\b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\nR\u0016\u0010\u000b\u001a\u0004\u0018\u00010\f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000eR\u0014\u0010\u000f\u001a\u00020\u00108VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012R\u001e\u0010\u0013\u001a\u00020\u00148\u0016@\u0016X\u0097.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018¨\u0006\u001e"}, d2 = {"Lcom/cccis/cccone/views/workFile/common/WorkfileActivityBase;", "Lcom/cccis/cccone/app/BaseRFActivity;", "Lcom/cccis/cccone/views/workFile/common/IWorkfileStateController;", "Lkotlinx/coroutines/CoroutineScope;", "Lcom/cccis/framework/core/android/async/CoroutineActivity;", "<init>", "()V", "activity", "Landroid/app/Activity;", "getActivity", "()Landroid/app/Activity;", "workfile", "Lcom/cccis/cccone/domainobjects/WorkFile;", "getWorkfile", "()Lcom/cccis/cccone/domainobjects/WorkFile;", "workfileId", "", "getWorkfileId", "()J", "workfileRepository", "Lcom/cccis/cccone/domainobjects/workfile/IWorkfileRepository;", "getWorkfileRepository", "()Lcom/cccis/cccone/domainobjects/workfile/IWorkfileRepository;", "setWorkfileRepository", "(Lcom/cccis/cccone/domainobjects/workfile/IWorkfileRepository;)V", "onSaveInstanceState", "", "outState", "Landroid/os/Bundle;", "onDestroy", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public class WorkfileActivityBase extends BaseRFActivity implements IWorkfileStateController, CoroutineScope, CoroutineActivity {
    public static final int $stable = 8;

    @Inject
    public IWorkfileRepository workfileRepository;

    @Override // com.cccis.cccone.views.workFile.common.IWorkfileStateController
    public /* bridge */ Long getWorkfileIdFromIntent(Intent intent) {
        return super.getWorkfileIdFromIntent(intent);
    }

    @Override // com.cccis.cccone.views.workFile.common.IWorkfileStateController, com.cccis.cccone.views.workFile.common.IWorkfileStateRestorer
    public /* bridge */ WorkFile loadWorkfileFromRepository(long j) {
        return super.loadWorkfileFromRepository(j);
    }

    @Override // com.cccis.cccone.views.workFile.common.IWorkfileStateController, com.cccis.cccone.views.workFile.common.IWorkfileStateSaver
    public /* bridge */ Object saveWorkfileToRepository(WorkFile workFile, Continuation<? super Unit> continuation) {
        return super.saveWorkfileToRepository(workFile, continuation);
    }

    @Override // com.cccis.cccone.views.workFile.common.IWorkfileStateController
    public /* bridge */ void traceMissingParamErrorAndFinish(String str) {
        super.traceMissingParamErrorAndFinish(str);
    }

    @Override // com.cccis.cccone.views.workFile.common.IWorkfileStateController
    public Activity getActivity() {
        return this;
    }

    @Override // com.cccis.cccone.views.workFile.common.IWorkfileStateController
    public WorkFile getWorkfile() {
        if (this.workfileRepository != null) {
            return loadWorkfileFromRepository(getWorkfileId());
        }
        return null;
    }

    @Override // com.cccis.cccone.views.workFile.common.IWorkfileStateController
    public long getWorkfileId() {
        Long workfileIdFromIntent = getWorkfileIdFromIntent(getIntent());
        if (workfileIdFromIntent != null) {
            return workfileIdFromIntent.longValue();
        }
        throw new IllegalArgumentException("WorkfileId is required");
    }

    @Override // com.cccis.cccone.views.workFile.common.IWorkfileStateController
    public IWorkfileRepository getWorkfileRepository() {
        return this.workfileRepository;
    }

    @Override // com.cccis.cccone.views.workFile.common.IWorkfileStateController
    public void setWorkfileRepository(IWorkfileRepository iWorkfileRepository) {
        Intrinsics.checkNotNullParameter(iWorkfileRepository, "<set-?>");
        this.workfileRepository = iWorkfileRepository;
    }

    @Override // com.cccis.framework.ui.android.BaseActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onSaveInstanceState(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        super.onSaveInstanceState(outState);
        WorkFile workfile = getWorkfile();
        if (workfile != null) {
            BuildersKt.runBlockingK(NonCancellable.INSTANCE, new WorkfileActivityBase$onSaveInstanceState$1$1(this, workfile, null));
        }
    }

    @Override // com.cccis.cccone.app.BaseRFActivity, com.cccis.framework.ui.android.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        Job.cancel$default((Job) getJob(), (CancellationException) null, 1, (Object) null);
        super.onDestroy();
    }
}
