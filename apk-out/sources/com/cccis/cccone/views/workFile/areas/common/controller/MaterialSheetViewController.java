package com.cccis.cccone.views.workFile.areas.common.controller;

import android.view.View;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import androidx.databinding.ViewDataBinding;
import androidx.lifecycle.ViewModel;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.cccis.cccone.app.ui.viewControllers.ActivityViewController;
import com.cccis.cccone.app.ui.viewControllers.BindingActivityViewController;
import com.cccis.cccone.views.workFile.areas.common.widget.swipe.ElasticCoordinatorLayout;
import com.cccis.cccone.views.workFile.areas.common.widget.swipe.ISwipeLayoutListener;
import com.cccis.cccone.views.workFile.areas.common.widget.swipe.SwipeLayoutEx;
import com.cccis.framework.core.android.tools.AnimationUtil;
import com.cccis.framework.core.android.tools.ScreenUtil;
import com.cccis.framework.ui.R;
import com.cccis.framework.ui.android.BaseActivity;
import com.cccis.framework.ui.android.INavigationController;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CompletableJob;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt__JobKt;

/* JADX INFO: compiled from: MaterialSheetViewController.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u000b\b'\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u0002*\b\b\u0001\u0010\u0003*\u00020\u00042\u0014\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u0002H\u0001\u0012\u0004\u0012\u0002H\u00030\u00052\u00020\u00072\u00020\bB;\u0012\u0006\u0010\t\u001a\u00028\u0000\u0012\u0006\u0010\n\u001a\u00020\u0006\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\u0010\u0010\r\u001a\f\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0018\u00010\u000e\u0012\u0006\u0010\u000f\u001a\u00020\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\n\u0010\"\u001a\u0004\u0018\u00010#H&J\n\u0010$\u001a\u0004\u0018\u00010%H&J\u0010\u0010&\u001a\n\u0012\u0006\b\u0001\u0012\u00020(0'H&J\n\u0010)\u001a\u0004\u0018\u00010*H&J\n\u0010+\u001a\u0004\u0018\u00010,H&J\b\u0010-\u001a\u00020.H&J\b\u0010/\u001a\u00020.H&J\b\u00102\u001a\u00020.H\u0015J\b\u00103\u001a\u00020.H\u0015J\b\u00104\u001a\u00020.H\u0015J\b\u00105\u001a\u00020.H\u0002J\b\u00106\u001a\u00020.H\u0005J\b\u00107\u001a\u00020.H\u0016J\u0012\u00108\u001a\u00020.2\b\b\u0002\u00109\u001a\u00020\u0017H\u0014J\b\u0010:\u001a\u00020.H\u0004J\b\u0010;\u001a\u00020.H\u0017R\u0016\u0010\t\u001a\u00028\u0000X\u0096\u0004¢\u0006\n\n\u0002\u0010\u0015\u001a\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0016\u001a\u00020\u0017X\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u000e\u0010\u001c\u001a\u00020\u001dX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u001e\u001a\u00020\u001fX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u000e\u00100\u001a\u000201X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006<"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/common/controller/MaterialSheetViewController;", "TViewModel", "Landroidx/lifecycle/ViewModel;", "TBinding", "Landroidx/databinding/ViewDataBinding;", "Lcom/cccis/cccone/app/ui/viewControllers/BindingActivityViewController;", "Lcom/cccis/framework/ui/android/BaseActivity;", "Lkotlinx/coroutines/CoroutineScope;", "Lcom/cccis/cccone/views/workFile/areas/common/widget/swipe/ISwipeLayoutListener;", "viewModel", "activity", "navigator", "Lcom/cccis/framework/ui/android/INavigationController;", "parent", "Lcom/cccis/cccone/app/ui/viewControllers/ActivityViewController;", "layoutResId", "", "<init>", "(Landroidx/lifecycle/ViewModel;Lcom/cccis/framework/ui/android/BaseActivity;Lcom/cccis/framework/ui/android/INavigationController;Lcom/cccis/cccone/app/ui/viewControllers/ActivityViewController;I)V", "getViewModel", "()Landroidx/lifecycle/ViewModel;", "Landroidx/lifecycle/ViewModel;", "didLoadContent", "", "getDidLoadContent", "()Z", "setDidLoadContent", "(Z)V", "job", "Lkotlinx/coroutines/CompletableJob;", "coroutineContext", "Lkotlin/coroutines/CoroutineContext;", "getCoroutineContext", "()Lkotlin/coroutines/CoroutineContext;", "getSwipeIndicatorView", "Landroid/view/View;", "getElasticRecyclerView", "Landroidx/recyclerview/widget/RecyclerView;", "getAdapter", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "getElasticCoordinatorLayout", "Lcom/cccis/cccone/views/workFile/areas/common/widget/swipe/ElasticCoordinatorLayout;", "getSwipeLayout", "Lcom/cccis/cccone/views/workFile/areas/common/widget/swipe/SwipeLayoutEx;", "loadContent", "", "shouldReloadContent", "duration", "", "renderEmptyState", "renderContentReadyState", "run", "animateSwipeIndicator", "configureElasticRecyclerView", "onTouchUpOrCancel", "scrollToElasticContentStartPosition", "animated", "scrollToEnd", "dispose", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class MaterialSheetViewController<TViewModel extends ViewModel, TBinding extends ViewDataBinding> extends BindingActivityViewController<BaseActivity, TViewModel, TBinding> implements CoroutineScope, ISwipeLayoutListener {
    public static final int $stable = 8;
    private final CoroutineContext coroutineContext;
    private boolean didLoadContent;
    private final long duration;
    private final CompletableJob job;
    private final TViewModel viewModel;

    public abstract RecyclerView.Adapter<? extends RecyclerView.ViewHolder> getAdapter();

    public abstract ElasticCoordinatorLayout getElasticCoordinatorLayout();

    public abstract RecyclerView getElasticRecyclerView();

    public abstract View getSwipeIndicatorView();

    public abstract SwipeLayoutEx getSwipeLayout();

    public abstract void loadContent();

    public abstract void shouldReloadContent();

    @Override // com.cccis.cccone.app.ui.viewControllers.BindingActivityViewController
    public TViewModel getViewModel() {
        return this.viewModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MaterialSheetViewController(TViewModel viewModel, BaseActivity activity, INavigationController iNavigationController, ActivityViewController<?, ?> activityViewController, int i) {
        super(activity, iNavigationController, activityViewController, viewModel, i);
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.viewModel = viewModel;
        CompletableJob completableJobJob$default = JobKt__JobKt.Job$default((Job) null, 1, (Object) null);
        this.job = completableJobJob$default;
        this.coroutineContext = completableJobJob$default.plus(Dispatchers.getMain());
        this.duration = AnimationUtil.getShortAnimationDuration(activity);
    }

    protected final boolean getDidLoadContent() {
        return this.didLoadContent;
    }

    protected final void setDidLoadContent(boolean z) {
        this.didLoadContent = z;
    }

    @Override // kotlinx.coroutines.CoroutineScope
    public CoroutineContext getCoroutineContext() {
        return this.coroutineContext;
    }

    protected void renderEmptyState() {
        View swipeIndicatorView = getSwipeIndicatorView();
        if (swipeIndicatorView != null) {
            swipeIndicatorView.setVisibility(8);
        }
        RecyclerView elasticRecyclerView = getElasticRecyclerView();
        if (elasticRecyclerView != null) {
            elasticRecyclerView.setVisibility(8);
        }
    }

    protected void renderContentReadyState() {
        this.didLoadContent = true;
        scrollToElasticContentStartPosition(false);
        final RecyclerView elasticRecyclerView = getElasticRecyclerView();
        if (elasticRecyclerView != null) {
            elasticRecyclerView.post(new Runnable() { // from class: com.cccis.cccone.views.workFile.areas.common.controller.MaterialSheetViewController$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    MaterialSheetViewController.renderContentReadyState$lambda$0$0(elasticRecyclerView, this);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void renderContentReadyState$lambda$0$0(RecyclerView recyclerView, MaterialSheetViewController materialSheetViewController) {
        recyclerView.setVisibility(0);
        View swipeIndicatorView = materialSheetViewController.getSwipeIndicatorView();
        if (swipeIndicatorView != null) {
            swipeIndicatorView.setVisibility(0);
        }
        materialSheetViewController.animateSwipeIndicator();
    }

    @Override // com.cccis.framework.ui.android.ViewController
    protected void run() {
        configureElasticRecyclerView();
    }

    private final void animateSwipeIndicator() {
        final View swipeIndicatorView = getSwipeIndicatorView();
        Animation animationLoadAnimation = AnimationUtils.loadAnimation(this.context, R.anim.horizontal_shift_slow);
        animationLoadAnimation.setAnimationListener(new Animation.AnimationListener() { // from class: com.cccis.cccone.views.workFile.areas.common.controller.MaterialSheetViewController$animateSwipeIndicator$listener$1
            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationRepeat(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationStart(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationEnd(Animation animation) {
                View view = swipeIndicatorView;
                if (view != null) {
                    view.setVisibility(8);
                }
            }
        });
        BuildersKt__Builders_commonKt.launch$default(this, null, null, new AnonymousClass1(swipeIndicatorView, animationLoadAnimation, null), 3, null);
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.workFile.areas.common.controller.MaterialSheetViewController$animateSwipeIndicator$1, reason: invalid class name */
    /* JADX INFO: compiled from: MaterialSheetViewController.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.workFile.areas.common.controller.MaterialSheetViewController$animateSwipeIndicator$1", f = "MaterialSheetViewController.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Animation $animation;
        final /* synthetic */ View $swipeIndicator;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(View view, Animation animation, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$swipeIndicator = view;
            this.$animation = animation;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$swipeIndicator, this.$animation, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            View view = this.$swipeIndicator;
            if (view != null) {
                view.startAnimation(this.$animation);
            }
            return Unit.INSTANCE;
        }
    }

    protected final void configureElasticRecyclerView() {
        RecyclerView.Adapter<? extends RecyclerView.ViewHolder> adapter = getAdapter();
        RecyclerView elasticRecyclerView = getElasticRecyclerView();
        if (elasticRecyclerView != null) {
            elasticRecyclerView.setLayoutManager(new LinearLayoutManager(this.context, 1, false));
            elasticRecyclerView.setAdapter(adapter);
        }
        SwipeLayoutEx swipeLayout = getSwipeLayout();
        if (swipeLayout != null) {
            swipeLayout.setListener(this);
        }
    }

    @Override // com.cccis.cccone.views.workFile.areas.common.widget.swipe.ISwipeLayoutListener
    public void onTouchUpOrCancel() {
        scrollToElasticContentStartPosition$default(this, false, 1, null);
    }

    public static /* synthetic */ void scrollToElasticContentStartPosition$default(MaterialSheetViewController materialSheetViewController, boolean z, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: scrollToElasticContentStartPosition");
        }
        if ((i & 1) != 0) {
            z = true;
        }
        materialSheetViewController.scrollToElasticContentStartPosition(z);
    }

    protected void scrollToElasticContentStartPosition(boolean animated) {
        ElasticCoordinatorLayout elasticCoordinatorLayout = getElasticCoordinatorLayout();
        if (elasticCoordinatorLayout != null) {
            float f = -ScreenUtil.convertDipToPixel(this.context, elasticCoordinatorLayout.getStartXOffset());
            SwipeLayoutEx swipeLayout = elasticCoordinatorLayout.getSwipeLayout();
            if (swipeLayout != null) {
                if (animated) {
                    swipeLayout.animate().translationX(f).setDuration(this.duration).setInterpolator(new AccelerateInterpolator()).start();
                } else {
                    swipeLayout.translateTo((int) f);
                }
            }
        }
    }

    protected final void scrollToEnd() {
        RecyclerView elasticRecyclerView = getElasticRecyclerView();
        if (elasticRecyclerView != null) {
            RecyclerView.Adapter adapter = elasticRecyclerView.getAdapter();
            Intrinsics.checkNotNull(adapter);
            elasticRecyclerView.scrollToPosition(adapter.getItemCount() - 1);
        }
    }

    @Override // com.cccis.framework.ui.android.ViewController, com.cccis.framework.core.android.objectModel.IDisposable
    public void dispose() {
        JobKt__JobKt.cancel$default(getCoroutineContext(), (CancellationException) null, 1, (Object) null);
        RecyclerView elasticRecyclerView = getElasticRecyclerView();
        if (elasticRecyclerView != null) {
            elasticRecyclerView.setAdapter(null);
        }
        super.dispose();
    }
}
