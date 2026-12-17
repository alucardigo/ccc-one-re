package com.cccis.cccone.app.ui.views.alerts.session;

import android.app.Activity;
import android.content.Context;
import androidx.core.content.ContextCompat;
import com.cccis.cccone.R;
import com.cccis.cccone.app.async.WaitUntilFunction;
import com.cccis.cccone.app.ui.views.alerts.error.ErrorAlertView;
import com.cccis.cccone.app.ui.views.alerts.error.ErrorAlertViewController;
import com.cccis.cccone.p002domainobjects.WorkFile;
import com.cccis.cccone.services.estimating.IEstimatingService;
import com.cccis.framework.core.android.async.CoroutineApplicationScope;
import com.cccis.framework.core.android.base.ForActivity;
import com.cccis.framework.ui.LoadingCloudView;
import com.cccis.framework.ui.android.ApplicationDialog;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: EaaSSessionAlertViewController.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B#\b\u0007\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\b\u0010\u0012\u001a\u00020\u0013H\u0014J\u000e\u0010\u0014\u001a\u00020\u0015H\u0082@¢\u0006\u0002\u0010\u0016R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\f\u001a\u00020\rX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011¨\u0006\u0017"}, d2 = {"Lcom/cccis/cccone/app/ui/views/alerts/session/EaaSSessionAlertViewController;", "Lcom/cccis/cccone/app/ui/views/alerts/error/ErrorAlertViewController;", "context", "Landroid/content/Context;", "appDialog", "Lcom/cccis/framework/ui/android/ApplicationDialog;", "estimatingService", "Lcom/cccis/cccone/services/estimating/IEstimatingService;", "<init>", "(Landroid/content/Context;Lcom/cccis/framework/ui/android/ApplicationDialog;Lcom/cccis/cccone/services/estimating/IEstimatingService;)V", "_loadingCloudView", "Lcom/cccis/framework/ui/LoadingCloudView;", "workfile", "Lcom/cccis/cccone/domainobjects/WorkFile;", "getWorkfile", "()Lcom/cccis/cccone/domainobjects/WorkFile;", "setWorkfile", "(Lcom/cccis/cccone/domainobjects/WorkFile;)V", "run", "", "refreshSessionAsync", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class EaaSSessionAlertViewController extends ErrorAlertViewController {
    public static final int $stable = 8;
    private LoadingCloudView _loadingCloudView;
    private final IEstimatingService estimatingService;
    public WorkFile workfile;

    /* JADX INFO: renamed from: com.cccis.cccone.app.ui.views.alerts.session.EaaSSessionAlertViewController$refreshSessionAsync$1, reason: invalid class name */
    /* JADX INFO: compiled from: EaaSSessionAlertViewController.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.app.ui.views.alerts.session.EaaSSessionAlertViewController", f = "EaaSSessionAlertViewController.kt", i = {0, 1, 2, 2}, l = {67, 69, 72}, m = "refreshSessionAsync", n = {"waitDismissAction", "waitDismissAction", "waitDismissAction", "ex"}, nl = {69, 70, 66}, s = {"L$0", "L$0", "L$0", "L$1"}, v = 2)
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return EaaSSessionAlertViewController.this.refreshSessionAsync(this);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public EaaSSessionAlertViewController(@ForActivity Context context, ApplicationDialog appDialog, IEstimatingService estimatingService) {
        super((Activity) context, new ErrorAlertView(context), appDialog);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(appDialog, "appDialog");
        Intrinsics.checkNotNullParameter(estimatingService, "estimatingService");
        this.estimatingService = estimatingService;
        this.shouldAutoDismiss = false;
    }

    public final WorkFile getWorkfile() {
        WorkFile workFile = this.workfile;
        if (workFile != null) {
            return workFile;
        }
        Intrinsics.throwUninitializedPropertyAccessException("workfile");
        return null;
    }

    public final void setWorkfile(WorkFile workFile) {
        Intrinsics.checkNotNullParameter(workFile, "<set-?>");
        this.workfile = workFile;
    }

    @Override // com.cccis.cccone.app.ui.views.alerts.error.ErrorAlertViewController, com.cccis.framework.ui.android.ViewController
    protected void run() throws Exception {
        super.run();
        Context context = this.context;
        Intrinsics.checkNotNullExpressionValue(context, "context");
        LoadingCloudView loadingCloudView = new LoadingCloudView(context, null, 0, null, 14, null);
        this._loadingCloudView = loadingCloudView;
        Intrinsics.checkNotNull(loadingCloudView);
        loadingCloudView.setLoadingCirclesColor(ContextCompat.getColor(this.context, R.color.white));
        ((ErrorAlertView) this.view).getLoadingImageContainer().addView(this._loadingCloudView);
        ((ErrorAlertView) this.view).getLoadingImageContainer().setVisibility(0);
        ((ErrorAlertView) this.view).getImageView().setVisibility(8);
        ((ErrorAlertView) this.view).getTitleTextView().setText("Reconnecting to CCC ONE");
        ((ErrorAlertView) this.view).getSubTitleTextView().setText("");
        ((ErrorAlertView) this.view).getDropDownImage().setVisibility(8);
        BuildersKt__Builders_commonKt.launch$default(CoroutineApplicationScope.INSTANCE.getIoThreadScope(), null, null, new C08491(null), 3, null);
    }

    /* JADX INFO: renamed from: com.cccis.cccone.app.ui.views.alerts.session.EaaSSessionAlertViewController$run$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: EaaSSessionAlertViewController.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.app.ui.views.alerts.session.EaaSSessionAlertViewController$run$1", f = "EaaSSessionAlertViewController.kt", i = {}, l = {52}, m = "invokeSuspend", n = {}, nl = {53}, s = {}, v = 2)
    static final class C08491 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        C08491(Continuation<? super C08491> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return EaaSSessionAlertViewController.this.new C08491(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C08491) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (EaaSSessionAlertViewController.this.refreshSessionAsync(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00be, code lost:
    
        if (r11 == r1) goto L38;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object refreshSessionAsync(kotlin.coroutines.Continuation<? super java.lang.Boolean> r11) {
        /*
            Method dump skipped, instruction units count: 204
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.cccis.cccone.app.ui.views.alerts.session.EaaSSessionAlertViewController.refreshSessionAsync(kotlin.coroutines.Continuation):java.lang.Object");
    }

    static final boolean refreshSessionAsync$lambda$0(EaaSSessionAlertViewController eaaSSessionAlertViewController, boolean z) {
        eaaSSessionAlertViewController.dismiss();
        return z;
    }

    /* JADX INFO: renamed from: com.cccis.cccone.app.ui.views.alerts.session.EaaSSessionAlertViewController$refreshSessionAsync$2, reason: invalid class name */
    /* JADX INFO: compiled from: EaaSSessionAlertViewController.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.app.ui.views.alerts.session.EaaSSessionAlertViewController$refreshSessionAsync$2", f = "EaaSSessionAlertViewController.kt", i = {}, l = {69}, m = "invokeSuspend", n = {}, nl = {-1}, s = {}, v = 2)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
        final /* synthetic */ WaitUntilFunction<Boolean, Boolean> $waitDismissAction;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(WaitUntilFunction<Boolean, Boolean> waitUntilFunction, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$waitDismissAction = waitUntilFunction;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$waitDismissAction, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            this.label = 1;
            Object objInvokeAsync = this.$waitDismissAction.invokeAsync(Boxing.boxBoolean(true), this);
            return objInvokeAsync == coroutine_suspended ? coroutine_suspended : objInvokeAsync;
        }
    }

    /* JADX INFO: renamed from: com.cccis.cccone.app.ui.views.alerts.session.EaaSSessionAlertViewController$refreshSessionAsync$3, reason: invalid class name */
    /* JADX INFO: compiled from: EaaSSessionAlertViewController.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.app.ui.views.alerts.session.EaaSSessionAlertViewController$refreshSessionAsync$3", f = "EaaSSessionAlertViewController.kt", i = {}, l = {72}, m = "invokeSuspend", n = {}, nl = {-1}, s = {}, v = 2)
    static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
        final /* synthetic */ WaitUntilFunction<Boolean, Boolean> $waitDismissAction;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass3(WaitUntilFunction<Boolean, Boolean> waitUntilFunction, Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
            this.$waitDismissAction = waitUntilFunction;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass3(this.$waitDismissAction, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
            return ((AnonymousClass3) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            this.label = 1;
            Object objInvokeAsync = this.$waitDismissAction.invokeAsync(Boxing.boxBoolean(false), this);
            return objInvokeAsync == coroutine_suspended ? coroutine_suspended : objInvokeAsync;
        }
    }
}
