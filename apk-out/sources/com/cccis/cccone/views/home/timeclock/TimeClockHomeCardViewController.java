package com.cccis.cccone.views.home.timeclock;

import android.app.Activity;
import android.content.Intent;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.platform.ComposeView;
import com.cccis.cccone.app.ui.viewControllers.ActivityViewController;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.TimeClockHomeCardViewModel;
import com.cccis.cccone.views.home.HomeTileCompositionRootKt;
import com.cccis.cccone.views.home.timeclock.detail.TimeCardDetailActivity;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TimeClockHomeCardViewController.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u001f\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u000e\u0010\u0005\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\u000e\u001a\u00020\u000fH\u0014J\b\u0010\u0010\u001a\u00020\u000fH\u0016R\u001e\u0010\b\u001a\u00020\t8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\r¨\u0006\u0011"}, d2 = {"Lcom/cccis/cccone/views/home/timeclock/TimeClockHomeCardViewController;", "Lcom/cccis/cccone/app/ui/viewControllers/ActivityViewController;", "Landroid/app/Activity;", "Landroidx/compose/ui/platform/ComposeView;", "activity", "parent", "<init>", "(Landroid/app/Activity;Lcom/cccis/cccone/app/ui/viewControllers/ActivityViewController;)V", "viewModel", "Lcom/cccis/cccone/views/home/timeclock/TimeClockHomeCardTileViewModel;", "getViewModel", "()Lcom/cccis/cccone/views/home/timeclock/TimeClockHomeCardTileViewModel;", "setViewModel", "(Lcom/cccis/cccone/views/home/timeclock/TimeClockHomeCardTileViewModel;)V", "run", "", "dispose", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class TimeClockHomeCardViewController extends ActivityViewController<Activity, ComposeView> {
    public static final int $stable = 8;

    @Inject
    public TimeClockHomeCardTileViewModel viewModel;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TimeClockHomeCardViewController(Activity activity, ActivityViewController<?, ?> parent) {
        super(activity, new ComposeView(activity, null, 0, 6, null), parent);
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(parent, "parent");
    }

    public final TimeClockHomeCardTileViewModel getViewModel() {
        TimeClockHomeCardTileViewModel timeClockHomeCardTileViewModel = this.viewModel;
        if (timeClockHomeCardTileViewModel != null) {
            return timeClockHomeCardTileViewModel;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        return null;
    }

    public final void setViewModel(TimeClockHomeCardTileViewModel timeClockHomeCardTileViewModel) {
        Intrinsics.checkNotNullParameter(timeClockHomeCardTileViewModel, "<set-?>");
        this.viewModel = timeClockHomeCardTileViewModel;
    }

    @Override // com.cccis.framework.ui.android.ViewController
    protected void run() {
        final TimeClockHomeCardViewModel cardViewModel = getViewModel().getCardViewModel();
        if (cardViewModel == null) {
            return;
        }
        ((ComposeView) this.view).setContent(ComposableLambdaKt.composableLambdaInstance(419180826, true, new Function2() { // from class: com.cccis.cccone.views.home.timeclock.TimeClockHomeCardViewController$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return TimeClockHomeCardViewController.run$lambda$0(cardViewModel, this, (Composer) obj, ((Integer) obj2).intValue());
            }
        }));
    }

    static final Unit run$lambda$0(final TimeClockHomeCardViewModel timeClockHomeCardViewModel, final TimeClockHomeCardViewController timeClockHomeCardViewController, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C23@985L235,23@961L259:TimeClockHomeCardViewController.kt#wxjvgx");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(419180826, i, -1, "com.cccis.cccone.views.home.timeclock.TimeClockHomeCardViewController.run.<anonymous> (TimeClockHomeCardViewController.kt:23)");
            }
            HomeTileCompositionRootKt.HomeTileCompositionRoot(ComposableLambdaKt.rememberComposableLambda(926078638, true, new Function2() { // from class: com.cccis.cccone.views.home.timeclock.TimeClockHomeCardViewController$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return TimeClockHomeCardViewController.run$lambda$0$0(timeClockHomeCardViewModel, timeClockHomeCardViewController, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composer, 54), composer, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit run$lambda$0$0(TimeClockHomeCardViewModel timeClockHomeCardViewModel, final TimeClockHomeCardViewController timeClockHomeCardViewController, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C26@1108L79,24@1003L203:TimeClockHomeCardViewController.kt#wxjvgx");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(926078638, i, -1, "com.cccis.cccone.views.home.timeclock.TimeClockHomeCardViewController.run.<anonymous>.<anonymous> (TimeClockHomeCardViewController.kt:24)");
            }
            ComposerKt.sourceInformationMarkerStart(composer, 903344861, "CC(remember):TimeClockHomeCardViewController.kt#9igjgp");
            boolean zChangedInstance = composer.changedInstance(timeClockHomeCardViewController);
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.cccis.cccone.views.home.timeclock.TimeClockHomeCardViewController$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return TimeClockHomeCardViewController.run$lambda$0$0$0$0(this.f$0);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            TimeClockHomeCardViewKt.TimeClockHomeCardView(timeClockHomeCardViewModel, (Function0) objRememberedValue, composer, 0, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit run$lambda$0$0$0$0(TimeClockHomeCardViewController timeClockHomeCardViewController) {
        timeClockHomeCardViewController.activity.startActivity(new Intent(timeClockHomeCardViewController.context, (Class<?>) TimeCardDetailActivity.class));
        return Unit.INSTANCE;
    }

    @Override // com.cccis.framework.ui.android.ViewController, com.cccis.framework.core.android.objectModel.IDisposable
    public void dispose() {
        ((ComposeView) this.view).disposeComposition();
        super.dispose();
    }
}
