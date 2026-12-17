package com.cccis.cccone.views.workFile.areas.parts;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.view.View;
import android.widget.LinearLayout;
import androidx.core.content.res.ResourcesCompat;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.AsyncDifferConfig;
import androidx.recyclerview.widget.RecyclerView;
import com.cccis.cccone.R;
import com.cccis.cccone.app.ui.ViewModelDiffCallback;
import com.cccis.cccone.app.ui.viewControllers.ActivityViewController;
import com.cccis.cccone.app.ui.views.alerts.loading.LoadingViewController;
import com.cccis.cccone.constants.ScreenNames;
import com.cccis.cccone.databinding.WorkfilePartsEmptyViewBinding;
import com.cccis.cccone.databinding.WorkfileTabPartsBinding;
import com.cccis.cccone.services.workfile.EstimateError;
import com.cccis.cccone.services.workfile.PartsError;
import com.cccis.cccone.services.workfile.WorkfileError;
import com.cccis.cccone.services.workfile.WorkfileErrorKt;
import com.cccis.cccone.views.workFile.IWorkfileAreaViewController;
import com.cccis.cccone.views.workFile.WorkfileTabItemIdentifier;
import com.cccis.cccone.views.workFile.areas.common.tab.WorkfileTabMaterialSheetViewController;
import com.cccis.cccone.views.workFile.areas.common.widget.swipe.ElasticCoordinatorLayout;
import com.cccis.cccone.views.workFile.areas.common.widget.swipe.SwipeLayoutEx;
import com.cccis.framework.core.android.imaging.ImageLoader;
import com.cccis.framework.core.android.objectModel.IDisposable;
import com.cccis.framework.core.common.objectmodel.Action;
import com.cccis.framework.core.common.tools.ExceptionUtilExtensions;
import com.cccis.framework.ui.android.BaseActivity;
import com.cccis.framework.ui.android.INavigationController;
import com.google.firebase.messaging.Constants;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import sdk.pendo.io.network.responses.AuthTokenErrorResponse;

/* JADX INFO: compiled from: PartsViewController.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000ª\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u00042\u00020\u0005B/\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u000e\u0010\u000b\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\f¢\u0006\u0004\b\r\u0010\u000eJ\b\u0010\u001b\u001a\u00020\u001cH\u0014J\b\u0010\u001d\u001a\u00020\u001cH\u0002J\u000e\u0010\u001e\u001a\u00020\u001cH\u0082@¢\u0006\u0002\u0010\u001fJ\u0010\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020#H\u0002J\u001c\u0010$\u001a\u00020\u001c2\u0006\u0010%\u001a\u00020&2\n\b\u0002\u0010'\u001a\u0004\u0018\u00010(H\u0002J\b\u0010)\u001a\u00020\u001cH\u0002J\b\u0010*\u001a\u00020\u001cH\u0002J\u0010\u0010+\u001a\u00020\u001c2\u0006\u0010,\u001a\u00020-H\u0002J\b\u0010.\u001a\u00020/H\u0002J\u0016\u00100\u001a\u00020\u001c2\f\u00101\u001a\b\u0012\u0004\u0012\u00020302H\u0003J\u0010\u00104\u001a\n\u0012\u0006\b\u0001\u0012\u00020605H\u0016J\b\u00107\u001a\u00020\u001cH\u0002J\u0010\u00108\u001a\u00020\u001c2\u0006\u00109\u001a\u00020:H\u0002J\b\u0010;\u001a\u00020\u001cH\u0016J\b\u0010<\u001a\u00020\u001cH\u0016J\b\u0010=\u001a\u00020\u001cH\u0016J\b\u0010>\u001a\u00020\u001cH\u0016J\b\u0010?\u001a\u00020\u001cH\u0016J\b\u0010@\u001a\u00020\u001cH\u0016J\n\u0010A\u001a\u0004\u0018\u00010BH\u0016J\n\u0010C\u001a\u0004\u0018\u00010DH\u0016J\n\u0010E\u001a\u0004\u0018\u00010FH\u0016J\n\u0010G\u001a\u0004\u0018\u00010HH\u0016J\b\u0010I\u001a\u00020\u001cH\u0014J\b\u0010J\u001a\u00020\u001cH\u0014J\u0010\u0010K\u001a\u00020\u001c2\u0006\u0010\u0006\u001a\u00020\u0002H\u0016J\b\u0010L\u001a\u00020\u001cH\u0014R\u0014\u0010\u0006\u001a\u00020\u0002X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u001e\u0010\u0011\u001a\u00020\u00128\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0017\u001a\u00020\u0018X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001a¨\u0006M"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/parts/PartsViewController;", "Lcom/cccis/cccone/views/workFile/areas/common/tab/WorkfileTabMaterialSheetViewController;", "Lcom/cccis/cccone/views/workFile/areas/parts/PartsViewModel;", "Lcom/cccis/cccone/databinding/WorkfileTabPartsBinding;", "Lcom/cccis/cccone/views/workFile/IWorkfileAreaViewController;", "Lcom/cccis/cccone/views/workFile/areas/parts/IPartsCommandHandler;", "viewModel", "activity", "Lcom/cccis/framework/ui/android/BaseActivity;", "navigator", "Lcom/cccis/framework/ui/android/INavigationController;", "parent", "Lcom/cccis/cccone/app/ui/viewControllers/ActivityViewController;", "<init>", "(Lcom/cccis/cccone/views/workFile/areas/parts/PartsViewModel;Lcom/cccis/framework/ui/android/BaseActivity;Lcom/cccis/framework/ui/android/INavigationController;Lcom/cccis/cccone/app/ui/viewControllers/ActivityViewController;)V", "getViewModel", "()Lcom/cccis/cccone/views/workFile/areas/parts/PartsViewModel;", "imageLoader", "Lcom/cccis/framework/core/android/imaging/ImageLoader;", "getImageLoader", "()Lcom/cccis/framework/core/android/imaging/ImageLoader;", "setImageLoader", "(Lcom/cccis/framework/core/android/imaging/ImageLoader;)V", "tabId", "Lcom/cccis/cccone/views/workFile/WorkfileTabItemIdentifier;", "getTabId", "()Lcom/cccis/cccone/views/workFile/WorkfileTabItemIdentifier;", "run", "", "launchPartsRequest", "requestParts", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getError", "Lcom/cccis/cccone/services/workfile/WorkfileError;", "errorContainer", "Lcom/cccis/cccone/views/workFile/areas/parts/PartsOrEstimateError;", "onPartsLoadError", Constants.IPC_BUNDLE_KEY_SEND_ERROR, "", "onUserReauthenticated", "Lcom/cccis/framework/core/common/objectmodel/Action;", "onPartsLoadSuccess", "initialBindAndRender", "renderErrorView", AuthTokenErrorResponse.AUTHTOKEN_ERROR_MESSAGE, "", "bindAndRender", "", "renderUI", "partItems", "", "Lcom/cccis/cccone/views/workFile/areas/parts/PartItemLifecycleModel;", "getAdapter", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "scrollToTop", "onFilterSelected", "newFilter", "Lcom/cccis/cccone/views/workFile/areas/parts/PartFilter;", "applyFilterAll", "applyFilterOrdered", "applyFilterReceived", "applyFilterNotOrdered", "loadContent", "shouldReloadContent", "getElasticCoordinatorLayout", "Lcom/cccis/cccone/views/workFile/areas/common/widget/swipe/ElasticCoordinatorLayout;", "getSwipeLayout", "Lcom/cccis/cccone/views/workFile/areas/common/widget/swipe/SwipeLayoutEx;", "getSwipeIndicatorView", "Landroid/view/View;", "getElasticRecyclerView", "Landroidx/recyclerview/widget/RecyclerView;", "renderEmptyState", "renderContentReadyState", "bindViewModel", "onDispose", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class PartsViewController extends WorkfileTabMaterialSheetViewController<PartsViewModel, WorkfileTabPartsBinding> implements IWorkfileAreaViewController, IPartsCommandHandler {
    public static final int $stable = 8;

    @Inject
    public ImageLoader imageLoader;
    private final WorkfileTabItemIdentifier tabId;
    private final PartsViewModel viewModel;

    /* JADX INFO: renamed from: com.cccis.cccone.views.workFile.areas.parts.PartsViewController$requestParts$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: PartsViewController.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.workFile.areas.parts.PartsViewController", f = "PartsViewController.kt", i = {0, 0, 0, 0, 0, 0}, l = {78}, m = "requestParts", n = {"$this$letUsing$iv", "disposable$iv$iv", "loadingVC", "$i$f$letUsing", "$i$f$using", "$i$a$-letUsing-PartsViewController$requestParts$2"}, nl = {82}, s = {"L$0", "L$1", "L$2", "I$0", "I$1", "I$2"}, v = 2)
    static final class C11711 extends ContinuationImpl {
        int I$0;
        int I$1;
        int I$2;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        C11711(Continuation<? super C11711> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PartsViewController.this.requestParts(this);
        }
    }

    @Override // com.cccis.cccone.views.workFile.areas.common.controller.MaterialSheetViewController, com.cccis.cccone.app.ui.viewControllers.BindingActivityViewController
    public PartsViewModel getViewModel() {
        return this.viewModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PartsViewController(PartsViewModel viewModel, BaseActivity activity, INavigationController navigator, ActivityViewController<?, ?> parent) {
        super(viewModel, activity, navigator, parent, R.layout.workfile_tab_parts);
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(navigator, "navigator");
        Intrinsics.checkNotNullParameter(parent, "parent");
        this.viewModel = viewModel;
        this.tabId = WorkfileTabItemIdentifier.Parts;
        this.title = getTabId().title();
        setScreenName(ScreenNames.SCREEN_NAME_WORKFILE_PARTS);
        setIconResourceId(Integer.valueOf(R.drawable.vehicle_tab_icon));
    }

    public final ImageLoader getImageLoader() {
        ImageLoader imageLoader = this.imageLoader;
        if (imageLoader != null) {
            return imageLoader;
        }
        Intrinsics.throwUninitializedPropertyAccessException("imageLoader");
        return null;
    }

    public final void setImageLoader(ImageLoader imageLoader) {
        Intrinsics.checkNotNullParameter(imageLoader, "<set-?>");
        this.imageLoader = imageLoader;
    }

    @Override // com.cccis.cccone.views.workFile.IWorkfileAreaViewController
    public WorkfileTabItemIdentifier getTabId() {
        return this.tabId;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.cccis.cccone.views.workFile.areas.common.controller.MaterialSheetViewController, com.cccis.framework.ui.android.ViewController
    protected void run() {
        RecyclerView recyclerView;
        super.run();
        setBackIndicatorDrawable(ResourcesCompat.getDrawable(((BaseActivity) this.activity).getResources(), com.cccis.framework.ui.R.drawable.ic_close_white_22dp, null));
        getViewModel().getPartItems().observe((LifecycleOwner) this.activity, new PartsViewControllerKt$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.cccis.cccone.views.workFile.areas.parts.PartsViewController$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PartsViewController.run$lambda$0(this.f$0, (List) obj);
            }
        }));
        WorkfileTabPartsBinding workfileTabPartsBinding = (WorkfileTabPartsBinding) getBinding();
        if (workfileTabPartsBinding == null || (recyclerView = workfileTabPartsBinding.recyclerView) == null) {
            return;
        }
        recyclerView.setItemAnimator(null);
    }

    static final Unit run$lambda$0(PartsViewController partsViewController, List list) {
        partsViewController.bindAndRender();
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.workFile.areas.parts.PartsViewController$launchPartsRequest$1, reason: invalid class name */
    /* JADX INFO: compiled from: PartsViewController.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.workFile.areas.parts.PartsViewController$launchPartsRequest$1", f = "PartsViewController.kt", i = {}, l = {71}, m = "invokeSuspend", n = {}, nl = {-1}, s = {}, v = 2)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PartsViewController.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (PartsViewController.this.requestParts(this) == coroutine_suspended) {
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
    public final void launchPartsRequest() {
        BuildersKt__Builders_commonKt.launch$default(this, Dispatchers.getMain(), null, new AnonymousClass1(null), 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [int] */
    /* JADX WARN: Type inference failed for: r2v1, types: [com.cccis.framework.core.android.objectModel.IDisposable] */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v7, types: [com.cccis.framework.core.android.objectModel.IDisposable] */
    public final Object requestParts(Continuation<? super Unit> continuation) {
        C11711 c11711;
        IDisposable iDisposableCreate;
        LoadingViewController loadingViewController;
        final Exception e;
        if (continuation instanceof C11711) {
            c11711 = (C11711) continuation;
            if ((c11711.label & Integer.MIN_VALUE) != 0) {
                c11711.label -= Integer.MIN_VALUE;
            } else {
                c11711 = new C11711(continuation);
            }
        } else {
            c11711 = new C11711(continuation);
        }
        Object obj = c11711.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ?? r2 = c11711.label;
        try {
            if (r2 == 0) {
                ResultKt.throwOnFailure(obj);
                LoadingViewController.Companion companion = LoadingViewController.INSTANCE;
                Activity activity = this.activity;
                Intrinsics.checkNotNullExpressionValue(activity, "activity");
                iDisposableCreate = companion.create(activity, "Loading Parts");
                LoadingViewController loadingViewController2 = (LoadingViewController) iDisposableCreate;
                loadingViewController2.show();
                try {
                    CoroutineDispatcher coroutineDispatcher = Dispatchers.getDefault();
                    PartsViewController$requestParts$2$possibleError$1 partsViewController$requestParts$2$possibleError$1 = new PartsViewController$requestParts$2$possibleError$1(this, null);
                    c11711.L$0 = SpillingKt.nullOutSpilledVariable(iDisposableCreate);
                    c11711.L$1 = iDisposableCreate;
                    c11711.L$2 = loadingViewController2;
                    c11711.I$0 = 0;
                    c11711.I$1 = 0;
                    c11711.I$2 = 0;
                    c11711.label = 1;
                    Object objWithContext = BuildersKt.withContext(coroutineDispatcher, partsViewController$requestParts$2$possibleError$1, c11711);
                    if (objWithContext == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    loadingViewController = loadingViewController2;
                    obj = objWithContext;
                    iDisposableCreate = iDisposableCreate;
                } catch (Exception e2) {
                    loadingViewController = loadingViewController2;
                    e = e2;
                    loadingViewController.hide(new Action() { // from class: com.cccis.cccone.views.workFile.areas.parts.PartsViewController$$ExternalSyntheticLambda3
                        @Override // com.cccis.framework.core.common.objectmodel.Action
                        public final void invoke() {
                            PartsViewController.requestParts$lambda$0$1(this.f$0, e);
                        }
                    });
                    r2 = iDisposableCreate;
                }
            } else {
                if (r2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                int i = c11711.I$2;
                int i2 = c11711.I$1;
                int i3 = c11711.I$0;
                loadingViewController = (LoadingViewController) c11711.L$2;
                iDisposableCreate = (IDisposable) c11711.L$1;
                try {
                    ResultKt.throwOnFailure(obj);
                    iDisposableCreate = iDisposableCreate;
                } catch (Exception e3) {
                    e = e3;
                    loadingViewController.hide(new Action() { // from class: com.cccis.cccone.views.workFile.areas.parts.PartsViewController$$ExternalSyntheticLambda3
                        @Override // com.cccis.framework.core.common.objectmodel.Action
                        public final void invoke() {
                            PartsViewController.requestParts$lambda$0$1(this.f$0, e);
                        }
                    });
                    r2 = iDisposableCreate;
                }
            }
            final PartsOrEstimateError partsOrEstimateError = (PartsOrEstimateError) obj;
            loadingViewController.hide(new Action() { // from class: com.cccis.cccone.views.workFile.areas.parts.PartsViewController$$ExternalSyntheticLambda2
                @Override // com.cccis.framework.core.common.objectmodel.Action
                public final void invoke() {
                    PartsViewController.requestParts$lambda$0$0(partsOrEstimateError, this);
                }
            });
            r2 = iDisposableCreate;
            Unit unit = Unit.INSTANCE;
            r2.dispose();
            return Unit.INSTANCE;
        } catch (Throwable th) {
            r2.dispose();
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void requestParts$lambda$0$0(PartsOrEstimateError partsOrEstimateError, PartsViewController partsViewController) {
        if (partsOrEstimateError == null || !partsOrEstimateError.isFatalError()) {
            partsViewController.onPartsLoadSuccess();
        } else {
            onPartsLoadError$default(partsViewController, partsViewController.getError(partsOrEstimateError), null, 2, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void requestParts$lambda$0$1(final PartsViewController partsViewController, Exception exc) {
        partsViewController.onPartsLoadError(exc, new Action() { // from class: com.cccis.cccone.views.workFile.areas.parts.PartsViewController$$ExternalSyntheticLambda1
            @Override // com.cccis.framework.core.common.objectmodel.Action
            public final void invoke() {
                this.f$0.launchPartsRequest();
            }
        });
    }

    private final WorkfileError getError(PartsOrEstimateError errorContainer) {
        PartsError partsError = errorContainer.getPartsError();
        if (partsError != null) {
            return partsError;
        }
        EstimateError estimateError = errorContainer.getEstimateError();
        Intrinsics.checkNotNull(estimateError);
        return estimateError;
    }

    static /* synthetic */ void onPartsLoadError$default(PartsViewController partsViewController, Throwable th, Action action, int i, Object obj) {
        if ((i & 2) != 0) {
            action = null;
        }
        partsViewController.onPartsLoadError(th, action);
    }

    private final void onPartsLoadError(final Throwable error, final Action onUserReauthenticated) {
        if (ExceptionUtilExtensions.INSTANCE.isNetworkError(error) && !ExceptionUtilExtensions.INSTANCE.isUnauthorizedError(error)) {
            renderErrorView(WorkfileErrorKt.NoInternetErrorMessage);
        }
        this.appDialog.displayError(error, PartsViewControllerKt.PARTS_ERROR_MESSAGE, PartsViewControllerKt.PARTS_ERROR_TITLE, new DialogInterface.OnDismissListener() { // from class: com.cccis.cccone.views.workFile.areas.parts.PartsViewController$$ExternalSyntheticLambda4
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                PartsViewController.onPartsLoadError$lambda$0(error, onUserReauthenticated, dialogInterface);
            }
        });
    }

    static final void onPartsLoadError$lambda$0(Throwable th, Action action, DialogInterface dialogInterface) {
        if (!ExceptionUtilExtensions.INSTANCE.isUnauthorizedError(th) || action == null) {
            return;
        }
        action.invoke();
    }

    private final void onPartsLoadSuccess() {
        initialBindAndRender();
    }

    private final void initialBindAndRender() {
        if (bindAndRender()) {
            renderContentReadyState();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void renderErrorView(String errorMessage) {
        WorkfilePartsEmptyViewBinding workfilePartsEmptyViewBinding;
        LinearLayout linearLayout;
        getViewModel().setErrorText(errorMessage);
        getViewModel().getPartsLoadRequestCompleted().getAndSet(true);
        View swipeIndicatorView = getSwipeIndicatorView();
        if (swipeIndicatorView != null) {
            swipeIndicatorView.setVisibility(8);
        }
        RecyclerView elasticRecyclerView = getElasticRecyclerView();
        if (elasticRecyclerView != null) {
            elasticRecyclerView.setVisibility(8);
        }
        WorkfileTabPartsBinding workfileTabPartsBinding = (WorkfileTabPartsBinding) getBinding();
        if (workfileTabPartsBinding != null && (workfilePartsEmptyViewBinding = workfileTabPartsBinding.emptyPartsView) != null && (linearLayout = workfilePartsEmptyViewBinding.emptyPartsRoot) != null) {
            linearLayout.setVisibility(0);
        }
        bindViewModel(getViewModel());
    }

    private final boolean bindAndRender() {
        bindViewModel(getViewModel());
        List<PartItemLifecycleModel> partItemModels = getViewModel().getPartItemModels();
        if (partItemModels.isEmpty()) {
            renderEmptyState();
            return false;
        }
        renderUI(partItemModels);
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void renderUI(List<? extends PartItemLifecycleModel> partItems) {
        RecyclerView recyclerView;
        WorkfileTabPartsBinding workfileTabPartsBinding = (WorkfileTabPartsBinding) getBinding();
        RecyclerView.Adapter adapter = (workfileTabPartsBinding == null || (recyclerView = workfileTabPartsBinding.recyclerView) == null) ? null : recyclerView.getAdapter();
        Intrinsics.checkNotNull(adapter, "null cannot be cast to non-null type com.cccis.cccone.views.workFile.areas.parts.PartsViewAdapter");
        PartsViewAdapter partsViewAdapter = (PartsViewAdapter) adapter;
        partsViewAdapter.submitList(partItems);
        partsViewAdapter.notifyDataSetChanged();
    }

    @Override // com.cccis.cccone.views.workFile.areas.common.controller.MaterialSheetViewController
    public RecyclerView.Adapter<? extends RecyclerView.ViewHolder> getAdapter() {
        ImageLoader imageLoader = getImageLoader();
        Context activity = this.activity;
        Intrinsics.checkNotNullExpressionValue(activity, "activity");
        PartsItemsTemplateSelector partsItemsTemplateSelector = new PartsItemsTemplateSelector(activity);
        AsyncDifferConfig asyncDifferConfigBuild = new AsyncDifferConfig.Builder(new ViewModelDiffCallback()).build();
        Intrinsics.checkNotNullExpressionValue(asyncDifferConfigBuild, "build(...)");
        return new PartsViewAdapter(imageLoader, partsItemsTemplateSelector, this, asyncDifferConfigBuild);
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.workFile.areas.parts.PartsViewController$scrollToTop$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: PartsViewController.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.workFile.areas.parts.PartsViewController$scrollToTop$1", f = "PartsViewController.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    static final class C11721 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        C11721(Continuation<? super C11721> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PartsViewController.this.new C11721(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C11721) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            RecyclerView recyclerView;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            WorkfileTabPartsBinding workfileTabPartsBinding = (WorkfileTabPartsBinding) PartsViewController.this.getBinding();
            if (workfileTabPartsBinding != null && (recyclerView = workfileTabPartsBinding.recyclerView) != null) {
                recyclerView.scrollToPosition(0);
            }
            return Unit.INSTANCE;
        }
    }

    private final void scrollToTop() {
        BuildersKt__Builders_commonKt.launch$default(this, Dispatchers.getMain(), null, new C11721(null), 2, null);
    }

    private final void onFilterSelected(PartFilter newFilter) {
        PartFilter selectedFilter = getViewModel().getSelectedFilter();
        if (selectedFilter == newFilter && newFilter != PartFilter.All) {
            applyFilterAll();
        } else {
            getViewModel().applyFilter(newFilter);
        }
        if (selectedFilter == PartFilter.All && selectedFilter == newFilter) {
            return;
        }
        scrollToTop();
    }

    @Override // com.cccis.cccone.views.workFile.areas.parts.IPartsCommandHandler
    public void applyFilterAll() {
        this.analyticsService.mo11315track(new AllFilterSelected(getViewModel().getUserType()));
        onFilterSelected(PartFilter.All);
    }

    @Override // com.cccis.cccone.views.workFile.areas.parts.IPartsCommandHandler
    public void applyFilterOrdered() {
        this.analyticsService.mo11315track(new OrderedFilterSelected(getViewModel().getUserType()));
        onFilterSelected(PartFilter.Ordered);
    }

    @Override // com.cccis.cccone.views.workFile.areas.parts.IPartsCommandHandler
    public void applyFilterReceived() {
        this.analyticsService.mo11315track(new ReceivedFilterSelected(getViewModel().getUserType()));
        onFilterSelected(PartFilter.Received);
    }

    @Override // com.cccis.cccone.views.workFile.areas.parts.IPartsCommandHandler
    public void applyFilterNotOrdered() {
        this.analyticsService.mo11315track(new NotOrderedFilterSelected(getViewModel().getUserType()));
        onFilterSelected(PartFilter.NotOrdered);
    }

    @Override // com.cccis.cccone.views.workFile.areas.common.controller.MaterialSheetViewController
    public void loadContent() {
        launchPartsRequest();
    }

    @Override // com.cccis.cccone.views.workFile.areas.common.controller.MaterialSheetViewController
    public void shouldReloadContent() {
        setDidLoadContent(false);
        getViewModel().getEstimateController().resetState();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.cccis.cccone.views.workFile.areas.common.controller.MaterialSheetViewController
    public ElasticCoordinatorLayout getElasticCoordinatorLayout() {
        WorkfileTabPartsBinding workfileTabPartsBinding = (WorkfileTabPartsBinding) getBinding();
        if (workfileTabPartsBinding != null) {
            return workfileTabPartsBinding.coordinatorLayout;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.cccis.cccone.views.workFile.areas.common.controller.MaterialSheetViewController
    public SwipeLayoutEx getSwipeLayout() {
        WorkfileTabPartsBinding workfileTabPartsBinding = (WorkfileTabPartsBinding) getBinding();
        if (workfileTabPartsBinding != null) {
            return workfileTabPartsBinding.foregroundView;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.cccis.cccone.views.workFile.areas.common.controller.MaterialSheetViewController
    public View getSwipeIndicatorView() {
        WorkfileTabPartsBinding workfileTabPartsBinding = (WorkfileTabPartsBinding) getBinding();
        return workfileTabPartsBinding != null ? workfileTabPartsBinding.swipeIndicatorView : null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.cccis.cccone.views.workFile.areas.common.controller.MaterialSheetViewController
    public RecyclerView getElasticRecyclerView() {
        WorkfileTabPartsBinding workfileTabPartsBinding = (WorkfileTabPartsBinding) getBinding();
        if (workfileTabPartsBinding != null) {
            return workfileTabPartsBinding.recyclerView;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.cccis.cccone.views.workFile.areas.common.controller.MaterialSheetViewController
    protected void renderEmptyState() {
        WorkfilePartsEmptyViewBinding workfilePartsEmptyViewBinding;
        LinearLayout linearLayout;
        super.renderEmptyState();
        WorkfileTabPartsBinding workfileTabPartsBinding = (WorkfileTabPartsBinding) getBinding();
        if (workfileTabPartsBinding == null || (workfilePartsEmptyViewBinding = workfileTabPartsBinding.emptyPartsView) == null || (linearLayout = workfilePartsEmptyViewBinding.emptyPartsRoot) == null) {
            return;
        }
        linearLayout.setVisibility(8);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.cccis.cccone.views.workFile.areas.common.controller.MaterialSheetViewController
    protected void renderContentReadyState() {
        WorkfilePartsEmptyViewBinding workfilePartsEmptyViewBinding;
        LinearLayout linearLayout;
        super.renderContentReadyState();
        WorkfileTabPartsBinding workfileTabPartsBinding = (WorkfileTabPartsBinding) getBinding();
        if (workfileTabPartsBinding == null || (workfilePartsEmptyViewBinding = workfileTabPartsBinding.emptyPartsView) == null || (linearLayout = workfilePartsEmptyViewBinding.emptyPartsRoot) == null) {
            return;
        }
        linearLayout.setVisibility(0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.cccis.cccone.app.ui.viewControllers.BindingActivityViewController
    public void bindViewModel(PartsViewModel viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        WorkfileTabPartsBinding workfileTabPartsBinding = (WorkfileTabPartsBinding) getBinding();
        if (workfileTabPartsBinding != null) {
            workfileTabPartsBinding.setViewModel(viewModel);
        }
        WorkfileTabPartsBinding workfileTabPartsBinding2 = (WorkfileTabPartsBinding) getBinding();
        if (workfileTabPartsBinding2 != null) {
            workfileTabPartsBinding2.setCommandHandler(this);
        }
    }

    @Override // com.cccis.cccone.app.ui.viewControllers.BindingActivityViewController, com.cccis.cccone.app.ui.viewControllers.ActivityViewController, com.cccis.framework.ui.android.ViewController
    protected void onDispose() {
        getViewModel().getPartItems().removeObservers((LifecycleOwner) this.activity);
        getViewModel().dispose();
        super.onDispose();
    }
}
