package com.cccis.cccone.views.workFile.areas.common.tab;

import android.app.Activity;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import com.cccis.cccone.app.ui.viewControllers.ActivityViewController;
import com.cccis.cccone.views.workFile.IWorkfileAreaViewController;
import com.cccis.cccone.views.workFile.WorkfileViewController;
import com.cccis.framework.core.common.analytics.IAnalyticsService;
import com.cccis.framework.core.common.api.Tracer;
import com.cccis.framework.ui.android.BaseActivity;
import com.cccis.framework.ui.android.INavigationController;
import com.cccis.framework.ui.android.ViewController;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt__JobKt;

/* JADX INFO: compiled from: WorkfileTabViewController.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\b'\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u00042\u00020\u00052\u00020\u0006B/\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\r\u0010\u000eB3\b\u0016\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u000f\u001a\u00020\u0010\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\r\u0010\u0011J\b\u0010\u0018\u001a\u00020\u0019H\u0015J\b\u0010\u001a\u001a\u00020\u0019H\u0016R\u0014\u0010\u0012\u001a\u00020\u0013X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/common/tab/WorkfileTabViewController;", "Lcom/cccis/cccone/app/ui/viewControllers/ActivityViewController;", "Lcom/cccis/framework/ui/android/BaseActivity;", "Landroid/view/View;", "Lcom/cccis/cccone/views/workFile/IWorkfileAreaViewController;", "Lcom/cccis/cccone/views/workFile/areas/common/tab/ITrackScreenAnalyticsDelegate;", "Lkotlinx/coroutines/CoroutineScope;", "activity", "existingView", "navigator", "Lcom/cccis/framework/ui/android/INavigationController;", "parent", "Lcom/cccis/cccone/views/workFile/WorkfileViewController;", "<init>", "(Lcom/cccis/framework/ui/android/BaseActivity;Landroid/view/View;Lcom/cccis/framework/ui/android/INavigationController;Lcom/cccis/cccone/views/workFile/WorkfileViewController;)V", "layoutResourceID", "", "(Lcom/cccis/framework/ui/android/BaseActivity;ILcom/cccis/framework/ui/android/INavigationController;Lcom/cccis/cccone/views/workFile/WorkfileViewController;)V", "coroutineContext", "Lkotlin/coroutines/CoroutineContext;", "getCoroutineContext", "()Lkotlin/coroutines/CoroutineContext;", "initialActivationExecuted", "", "onActivated", "", "trackAnalyticsScreenView", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class WorkfileTabViewController extends ActivityViewController<BaseActivity, View> implements IWorkfileAreaViewController, ITrackScreenAnalyticsDelegate, CoroutineScope {
    public static final int $stable = 8;
    private final CoroutineContext coroutineContext;
    private boolean initialActivationExecuted;

    public /* synthetic */ WorkfileTabViewController(BaseActivity baseActivity, View view, INavigationController iNavigationController, WorkfileViewController workfileViewController, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(baseActivity, view, (i & 4) != 0 ? null : iNavigationController, (i & 8) != 0 ? null : workfileViewController);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WorkfileTabViewController(BaseActivity activity, View existingView, INavigationController iNavigationController, WorkfileViewController workfileViewController) {
        super(activity, existingView, iNavigationController, workfileViewController);
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(existingView, "existingView");
        this.coroutineContext = JobKt__JobKt.Job$default((Job) null, 1, (Object) null).plus(Dispatchers.getMain());
    }

    public /* synthetic */ WorkfileTabViewController(BaseActivity baseActivity, int i, INavigationController iNavigationController, WorkfileViewController workfileViewController, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(baseActivity, i, (i2 & 4) != 0 ? null : iNavigationController, (i2 & 8) != 0 ? null : workfileViewController);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public WorkfileTabViewController(BaseActivity activity, int i, INavigationController iNavigationController, WorkfileViewController workfileViewController) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        BaseActivity baseActivity = activity;
        View viewInflate = LayoutInflater.from(baseActivity).inflate(i, new FrameLayout(baseActivity));
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        this(activity, viewInflate, iNavigationController, workfileViewController);
    }

    public CoroutineContext getCoroutineContext() {
        return this.coroutineContext;
    }

    @Override // com.cccis.cccone.app.ui.viewControllers.ActivityViewController, com.cccis.framework.ui.android.ViewController
    protected void onActivated() {
        Tracer.traceInfo(getSimpleClassName() + " onActivated", new Object[0]);
        if (this.initialActivationExecuted && !TextUtils.isEmpty(this.screenName)) {
            BuildersKt__Builders_commonKt.launch$default(this, null, null, new AnonymousClass1(null), 3, null);
        } else {
            this.initialActivationExecuted = true;
        }
        if (shouldActivateChildViewControllers()) {
            Iterator<ViewController> it = this.viewControllers.iterator();
            while (it.hasNext()) {
                it.next().activate();
            }
        }
        configureBackIndicator();
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.workFile.areas.common.tab.WorkfileTabViewController$onActivated$1, reason: invalid class name */
    /* JADX INFO: compiled from: WorkfileTabViewController.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.workFile.areas.common.tab.WorkfileTabViewController$onActivated$1", f = "WorkfileTabViewController.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return WorkfileTabViewController.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                IAnalyticsService iAnalyticsService = WorkfileTabViewController.this.analyticsService;
                String str = WorkfileTabViewController.this.screenName;
                Activity activity = WorkfileTabViewController.this.activity;
                Intrinsics.checkNotNullExpressionValue(activity, "access$getActivity$p$s-1286987159(...)");
                iAnalyticsService.mo11322trackScreen(str, activity);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Override // com.cccis.cccone.views.workFile.areas.common.tab.ITrackScreenAnalyticsDelegate
    public void trackAnalyticsScreenView() {
        if (TextUtils.isEmpty(this.screenName)) {
            return;
        }
        IAnalyticsService iAnalyticsService = this.analyticsService;
        String str = this.screenName;
        Activity activity = this.activity;
        Intrinsics.checkNotNullExpressionValue(activity, "activity");
        iAnalyticsService.mo11322trackScreen(str, activity);
    }
}
