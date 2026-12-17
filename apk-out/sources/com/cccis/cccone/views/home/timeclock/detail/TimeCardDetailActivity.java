package com.cccis.cccone.views.home.timeclock.detail;

import android.app.Application;
import android.os.Bundle;
import androidx.activity.compose.ComponentActivityKt;
import androidx.compose.animation.AnimatedContentScope;
import androidx.compose.material3.ColorSchemeKt;
import androidx.compose.material3.MaterialThemeKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.DisposableEffectResult;
import androidx.compose.runtime.DisposableEffectScope;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ProvidedValue;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.graphics.Color;
import androidx.core.view.PointerIconCompat;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.compose.LifecycleEffectKt;
import androidx.lifecycle.compose.LifecyclePauseOrDisposeEffectResult;
import androidx.lifecycle.compose.LifecycleResumePauseEffectScope;
import androidx.navigation.NavBackStackEntry;
import androidx.navigation.NavDestination;
import androidx.navigation.NavGraphBuilder;
import androidx.navigation.NavHostController;
import androidx.navigation.Navigator;
import androidx.navigation.compose.NavGraphBuilderKt;
import androidx.navigation.compose.NavHostControllerKt;
import androidx.navigation.compose.NavHostKt;
import com.cccis.cccone.R;
import com.cccis.cccone.app.BaseRFActivity;
import com.cccis.cccone.app.CCCOneApplication;
import com.cccis.cccone.app.ui.compose.NavController_ExtKt;
import com.cccis.cccone.app.ui.compose.compositionLocal.LocalAppDialogCompositionKt;
import com.cccis.cccone.app.ui.compose.theme.ColorKt;
import com.cccis.cccone.app.ui.edgeToEdge.EdgeToEdgeUtil;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.TimeClockHomeCardViewModel;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timecardDetail.PunchHistoryItemModel;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timecardDetail.TimeCardDetailCalendarDateItem;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timecardDetail.TimeCardDetailModel;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timecardDetail.TimeCardDetailViewModel;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timecardDetail.roPunchHistoryDetail.ROPunchHistoryDetailViewModel;
import com.cccis.cccone.xrfmobile.core.tracing.TracerKt;
import com.cccis.cccone.xrfmobile.core.ui.SharedViewModelStoreOwner;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KFunction;
import kotlin.time.Instant;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.datetime.LocalDateTime;
import kotlinx.datetime.OverloadMarker;
import kotlinx.datetime.TimeZone;
import kotlinx.datetime.TimeZoneKt;
import kotlinx.datetime.TimeZoneKt__TimeZoneJvmKt;
import sdk.pendo.io.Pendo;

/* JADX INFO: compiled from: TimeCardDetailActivity.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\b\u0007\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0014J\u0010\u0010\u0010\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u000fH\u0014J\b\u0010\u0012\u001a\u00020\rH\u0014R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0014²\u0006\f\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u008a\u008e\u0002"}, d2 = {"Lcom/cccis/cccone/views/home/timeclock/detail/TimeCardDetailActivity;", "Lcom/cccis/cccone/app/BaseRFActivity;", "<init>", "()V", "detailViewModel", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timecardDetail/TimeCardDetailViewModel;", "detailOwner", "Lcom/cccis/cccone/xrfmobile/core/ui/SharedViewModelStoreOwner;", "navHostController", "Landroidx/navigation/NavHostController;", "openRoItemId", "", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onSaveInstanceState", "outState", "onDestroy", "Companion", "androidApp", "roDetailViewModel", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timecardDetail/roPunchHistoryDetail/ROPunchHistoryDetailViewModel;"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class TimeCardDetailActivity extends BaseRFActivity {

    @Deprecated
    public static final String KEY_RO_ITEM_ID = "TC_DETAIL_RO_ITEM_ID";

    @Deprecated
    public static final String KEY_SELECTED_DATE_MILLIS = "TC_DETAIL_SELECTED_DATE_MILLIS";

    @Deprecated
    public static final long NO_SAVED_DATE = -1;
    private SharedViewModelStoreOwner<TimeCardDetailViewModel> detailOwner;
    private TimeCardDetailViewModel detailViewModel;
    private NavHostController navHostController;
    private String openRoItemId;
    private static final Companion Companion = new Companion(null);
    public static final int $stable = 8;

    /* JADX WARN: Code duplicated, block: B:10:0x003a  */
    @Override // com.cccis.cccone.app.BaseRFActivity, com.cccis.framework.ui.android.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        LocalDateTime localDateTime;
        super.onCreate(savedInstanceState);
        if (savedInstanceState != null) {
            Long lValueOf = Long.valueOf(savedInstanceState.getLong(KEY_SELECTED_DATE_MILLIS, -1L));
            if (lValueOf.longValue() == -1) {
                lValueOf = null;
            }
            if (lValueOf != null) {
                localDateTime = TimeZoneKt.toLocalDateTime(Instant.INSTANCE.fromEpochMilliseconds(lValueOf.longValue()), TimeZone.INSTANCE.getUTC());
            } else {
                localDateTime = null;
            }
        } else {
            localDateTime = null;
        }
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), null, null, new AnonymousClass1(localDateTime, savedInstanceState != null ? savedInstanceState.getString(KEY_RO_ITEM_ID) : null, null), 3, null);
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.home.timeclock.detail.TimeCardDetailActivity$onCreate$1, reason: invalid class name */
    /* JADX INFO: compiled from: TimeCardDetailActivity.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.home.timeclock.detail.TimeCardDetailActivity$onCreate$1", f = "TimeCardDetailActivity.kt", i = {}, l = {63}, m = "invokeSuspend", n = {}, nl = {65}, s = {}, v = 2)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ LocalDateTime $restoreDate;
        final /* synthetic */ String $restoreRoItemId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(LocalDateTime localDateTime, String str, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$restoreDate = localDateTime;
            this.$restoreRoItemId = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return TimeCardDetailActivity.this.new AnonymousClass1(this.$restoreDate, this.$restoreRoItemId, continuation);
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
                Application application = TimeCardDetailActivity.this.getApplication();
                Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.cccis.cccone.app.CCCOneApplication");
                this.label = 1;
                if (((CCCOneApplication) application).getAuthenticatedModulesReady().await(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            final TimeClockHomeCardViewModel timeClockHomeCardViewModel = (TimeClockHomeCardViewModel) TimeCardDetailActivity.this.getKoin().getScopeRegistry().getRootScope().getOrNull(Reflection.getOrCreateKotlinClass(TimeClockHomeCardViewModel.class), null, null);
            if (timeClockHomeCardViewModel == null) {
                TracerKt.getTracerX().traceError("TimeCardDetailActivity#onCreate", new IllegalStateException("TimeClockHomeCardViewModel not bound after authenticatedModulesReady (process-death restore racing auth bootstrap)"));
                TimeCardDetailActivity.this.finish();
                return Unit.INSTANCE;
            }
            TimeCardDetailViewModel detailsViewModel = timeClockHomeCardViewModel.getDetailsViewModel();
            TimeCardDetailActivity.this.detailViewModel = detailsViewModel;
            TimeCardDetailActivity.this.detailOwner = new SharedViewModelStoreOwner(detailsViewModel);
            final TimeCardDetailActivity timeCardDetailActivity = TimeCardDetailActivity.this;
            final LocalDateTime localDateTime = this.$restoreDate;
            final String str = this.$restoreRoItemId;
            ComponentActivityKt.setContent$default(timeCardDetailActivity, null, ComposableLambdaKt.composableLambdaInstance(-834744140, true, new Function2() { // from class: com.cccis.cccone.views.home.timeclock.detail.TimeCardDetailActivity$onCreate$1$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return TimeCardDetailActivity.AnonymousClass1.invokeSuspend$lambda$0(timeCardDetailActivity, timeClockHomeCardViewModel, localDateTime, str, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }), 1, null);
            EdgeToEdgeUtil.configureComposeSystemBarColorAndPadding$default(EdgeToEdgeUtil.INSTANCE, TimeCardDetailActivity.this, R.color.primaryBlue, true, null, 8, null);
            return Unit.INSTANCE;
        }

        static final Unit invokeSuspend$lambda$0(final TimeCardDetailActivity timeCardDetailActivity, final TimeClockHomeCardViewModel timeClockHomeCardViewModel, final LocalDateTime localDateTime, final String str, Composer composer, int i) {
            ComposerKt.sourceInformation(composer, "C82@4103L23,84@4172L223,84@4144L251,91@4438L65,107@5301L2693,101@5039L2955:TimeCardDetailActivity.kt#4ah4c0");
            if (composer.shouldExecute((i & 3) != 2, i & 1)) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-834744140, i, -1, "com.cccis.cccone.views.home.timeclock.detail.TimeCardDetailActivity.onCreate.<anonymous>.<anonymous> (TimeCardDetailActivity.kt:82)");
                }
                timeCardDetailActivity.navHostController = NavHostControllerKt.rememberNavController(new Navigator[0], composer, 0);
                ComposerKt.sourceInformationMarkerStart(composer, 969769459, "CC(remember):TimeCardDetailActivity.kt#9igjgp");
                boolean zChangedInstance = composer.changedInstance(timeCardDetailActivity);
                Object objRememberedValue = composer.rememberedValue();
                if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function1() { // from class: com.cccis.cccone.views.home.timeclock.detail.TimeCardDetailActivity$onCreate$1$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return TimeCardDetailActivity.AnonymousClass1.invokeSuspend$lambda$0$0$0(timeCardDetailActivity, (LifecycleResumePauseEffectScope) obj);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composer);
                LifecycleEffectKt.LifecycleResumeEffect((Object) null, (LifecycleOwner) null, (Function1<? super LifecycleResumePauseEffectScope, ? extends LifecyclePauseOrDisposeEffectResult>) objRememberedValue, composer, 6, 2);
                ComposerKt.sourceInformationMarkerStart(composer, 969777813, "CC(remember):TimeCardDetailActivity.kt#9igjgp");
                Object objRememberedValue2 = composer.rememberedValue();
                if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                    composer.updateRememberedValue(objRememberedValue2);
                }
                final MutableState mutableState = (MutableState) objRememberedValue2;
                ComposerKt.sourceInformationMarkerEnd(composer);
                MaterialThemeKt.MaterialTheme(ColorSchemeKt.m3500lightColorScheme_VG5OTI$default(ColorKt.getPrimaryBlue(), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, Color.INSTANCE.m6624getWhite0d7_KjU(), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, Color.INSTANCE.m6624getWhite0d7_KjU(), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 2147450878, 65535, null), null, null, ComposableLambdaKt.rememberComposableLambda(-286529184, true, new Function2() { // from class: com.cccis.cccone.views.home.timeclock.detail.TimeCardDetailActivity$onCreate$1$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return TimeCardDetailActivity.AnonymousClass1.invokeSuspend$lambda$0$4(timeCardDetailActivity, timeClockHomeCardViewModel, localDateTime, str, mutableState, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, composer, 54), composer, 3072, 6);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            } else {
                composer.skipToGroupEnd();
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final LifecyclePauseOrDisposeEffectResult invokeSuspend$lambda$0$0$0(TimeCardDetailActivity timeCardDetailActivity, final LifecycleResumePauseEffectScope lifecycleResumePauseEffectScope) {
            NavHostController navHostController = timeCardDetailActivity.navHostController;
            if (navHostController == null) {
                Intrinsics.throwUninitializedPropertyAccessException("navHostController");
                navHostController = null;
            }
            Pendo.setComposeNavigationController(navHostController);
            return new LifecyclePauseOrDisposeEffectResult() { // from class: com.cccis.cccone.views.home.timeclock.detail.TimeCardDetailActivity$onCreate$1$invokeSuspend$lambda$0$0$0$$inlined$onPauseOrDispose$1
                @Override // androidx.lifecycle.compose.LifecyclePauseOrDisposeEffectResult
                public void runPauseOrOnDisposeEffect() {
                    LifecycleResumePauseEffectScope lifecycleResumePauseEffectScope2 = lifecycleResumePauseEffectScope;
                    Pendo.setComposeNavigationController(null);
                }
            };
        }

        private static final ROPunchHistoryDetailViewModel invokeSuspend$lambda$0$2(MutableState<ROPunchHistoryDetailViewModel> mutableState) {
            return mutableState.getValue();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void invokeSuspend$lambda$0$openRepairOrders(TimeCardDetailActivity timeCardDetailActivity, MutableState<ROPunchHistoryDetailViewModel> mutableState, PunchHistoryItemModel punchHistoryItemModel) {
            timeCardDetailActivity.openRoItemId = punchHistoryItemModel.getId();
            mutableState.setValue(PunchHistoryItemModel.INSTANCE.buildROPunchHistoryDetailViewModel(punchHistoryItemModel.getPunchItem()));
            NavHostController navHostController = timeCardDetailActivity.navHostController;
            if (navHostController == null) {
                Intrinsics.throwUninitializedPropertyAccessException("navHostController");
                navHostController = null;
            }
            NavController_ExtKt.navigateOnce(navHostController, TimeCardDetailNavPaths.ROPunchHistoryDetail);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$0$4(final TimeCardDetailActivity timeCardDetailActivity, final TimeClockHomeCardViewModel timeClockHomeCardViewModel, final LocalDateTime localDateTime, final String str, final MutableState mutableState, Composer composer, int i) {
            ComposerKt.sourceInformation(composer, "C108@5383L2593,108@5323L2653:TimeCardDetailActivity.kt#4ah4c0");
            if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
                composer.skipToGroupEnd();
            } else {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-286529184, i, -1, "com.cccis.cccone.views.home.timeclock.detail.TimeCardDetailActivity.onCreate.<anonymous>.<anonymous>.<anonymous> (TimeCardDetailActivity.kt:108)");
                }
                CompositionLocalKt.CompositionLocalProvider(LocalAppDialogCompositionKt.getLocalAppDialog().provides(timeCardDetailActivity.getAppDialog()), ComposableLambdaKt.rememberComposableLambda(-830206432, true, new Function2() { // from class: com.cccis.cccone.views.home.timeclock.detail.TimeCardDetailActivity$onCreate$1$$ExternalSyntheticLambda9
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return TimeCardDetailActivity.AnonymousClass1.invokeSuspend$lambda$0$4$0(timeCardDetailActivity, timeClockHomeCardViewModel, localDateTime, str, mutableState, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, composer, 54), composer, ProvidedValue.$stable | 48);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$0$4$0(final TimeCardDetailActivity timeCardDetailActivity, final TimeClockHomeCardViewModel timeClockHomeCardViewModel, final LocalDateTime localDateTime, final String str, final MutableState mutableState, Composer composer, int i) {
            ComposerKt.sourceInformation(composer, "C112@5593L2361,109@5409L2545:TimeCardDetailActivity.kt#4ah4c0");
            if (composer.shouldExecute((i & 3) != 2, i & 1)) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-830206432, i, -1, "com.cccis.cccone.views.home.timeclock.detail.TimeCardDetailActivity.onCreate.<anonymous>.<anonymous>.<anonymous>.<anonymous> (TimeCardDetailActivity.kt:109)");
                }
                NavHostController navHostController = timeCardDetailActivity.navHostController;
                if (navHostController == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("navHostController");
                    navHostController = null;
                }
                ComposerKt.sourceInformationMarkerStart(composer, 1035544985, "CC(remember):TimeCardDetailActivity.kt#9igjgp");
                boolean zChangedInstance = composer.changedInstance(timeCardDetailActivity) | composer.changedInstance(timeClockHomeCardViewModel) | composer.changedInstance(localDateTime) | composer.changed(str);
                Object objRememberedValue = composer.rememberedValue();
                if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function1() { // from class: com.cccis.cccone.views.home.timeclock.detail.TimeCardDetailActivity$onCreate$1$$ExternalSyntheticLambda6
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return TimeCardDetailActivity.AnonymousClass1.invokeSuspend$lambda$0$4$0$0$0(timeCardDetailActivity, timeClockHomeCardViewModel, localDateTime, str, mutableState, (NavGraphBuilder) obj);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composer);
                NavHostKt.NavHost(navHostController, TimeCardDetailNavPaths.TimeCardDetail, null, null, null, null, null, null, null, null, (Function1) objRememberedValue, composer, 48, 0, PointerIconCompat.TYPE_GRAB);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            } else {
                composer.skipToGroupEnd();
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$0$4$0$0$0(final TimeCardDetailActivity timeCardDetailActivity, final TimeClockHomeCardViewModel timeClockHomeCardViewModel, final LocalDateTime localDateTime, final String str, final MutableState mutableState, NavGraphBuilder navGraphBuilder) {
            NavGraphBuilderKt.composable$default(navGraphBuilder, TimeCardDetailNavPaths.TimeCardDetail, (List) null, (List) null, (Function1) null, (Function1) null, (Function1) null, (Function1) null, (Function1) null, ComposableLambdaKt.composableLambdaInstance(1026315459, true, new Function4() { // from class: com.cccis.cccone.views.home.timeclock.detail.TimeCardDetailActivity$onCreate$1$$ExternalSyntheticLambda7
                @Override // kotlin.jvm.functions.Function4
                public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                    return TimeCardDetailActivity.AnonymousClass1.invokeSuspend$lambda$0$4$0$0$0$0(timeCardDetailActivity, timeClockHomeCardViewModel, localDateTime, str, mutableState, (AnimatedContentScope) obj, (NavBackStackEntry) obj2, (Composer) obj3, ((Integer) obj4).intValue());
                }
            }), 254, (Object) null);
            NavGraphBuilderKt.composable$default(navGraphBuilder, TimeCardDetailNavPaths.ROPunchHistoryDetail, (List) null, (List) null, (Function1) null, (Function1) null, (Function1) null, (Function1) null, (Function1) null, ComposableLambdaKt.composableLambdaInstance(190188474, true, new Function4() { // from class: com.cccis.cccone.views.home.timeclock.detail.TimeCardDetailActivity$onCreate$1$$ExternalSyntheticLambda8
                @Override // kotlin.jvm.functions.Function4
                public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                    return TimeCardDetailActivity.AnonymousClass1.invokeSuspend$lambda$0$4$0$0$0$1(timeCardDetailActivity, mutableState, (AnimatedContentScope) obj, (NavBackStackEntry) obj2, (Composer) obj3, ((Integer) obj4).intValue());
                }
            }), 254, (Object) null);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$0$4$0$0$0$0(final TimeCardDetailActivity timeCardDetailActivity, TimeClockHomeCardViewModel timeClockHomeCardViewModel, LocalDateTime localDateTime, String str, MutableState mutableState, AnimatedContentScope animatedContentScope, NavBackStackEntry navBackStackEntry, Composer composer, int i) {
            ComposerKt.sourceInformation(composer, "CN(it)117@5920L12,118@5991L18,114@5707L471:TimeCardDetailActivity.kt#4ah4c0");
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1026315459, i, -1, "com.cccis.cccone.views.home.timeclock.detail.TimeCardDetailActivity.onCreate.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (TimeCardDetailActivity.kt:114)");
            }
            SharedViewModelStoreOwner sharedViewModelStoreOwner = timeCardDetailActivity.detailOwner;
            if (sharedViewModelStoreOwner == null) {
                Intrinsics.throwUninitializedPropertyAccessException("detailOwner");
                sharedViewModelStoreOwner = null;
            }
            TimeCardDetailViewModel timeCardDetailViewModel = (TimeCardDetailViewModel) sharedViewModelStoreOwner.getInstance();
            ComposerKt.sourceInformationMarkerStart(composer, -1553314065, "CC(remember):TimeCardDetailActivity.kt#9igjgp");
            boolean zChangedInstance = composer.changedInstance(timeCardDetailActivity);
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.cccis.cccone.views.home.timeclock.detail.TimeCardDetailActivity$onCreate$1$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return TimeCardDetailActivity.AnonymousClass1.invokeSuspend$lambda$0$4$0$0$0$0$0$0(timeCardDetailActivity);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            Function0 function0 = (Function0) objRememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, -1553311787, "CC(remember):TimeCardDetailActivity.kt#9igjgp");
            boolean zChangedInstance2 = composer.changedInstance(timeCardDetailActivity);
            TimeCardDetailActivity$onCreate$1$1$2$1$1$1$1$2$1 timeCardDetailActivity$onCreate$1$1$2$1$1$1$1$2$1RememberedValue = composer.rememberedValue();
            if (zChangedInstance2 || timeCardDetailActivity$onCreate$1$1$2$1$1$1$1$2$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                timeCardDetailActivity$onCreate$1$1$2$1$1$1$1$2$1RememberedValue = new TimeCardDetailActivity$onCreate$1$1$2$1$1$1$1$2$1(timeCardDetailActivity, mutableState);
                composer.updateRememberedValue(timeCardDetailActivity$onCreate$1$1$2$1$1$1$1$2$1RememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            TimeCardDetailViewKt.TimeCardDetailView(timeCardDetailViewModel, timeClockHomeCardViewModel, function0, (Function1) ((KFunction) timeCardDetailActivity$onCreate$1$1$2$1$1$1$1$2$1RememberedValue), localDateTime, str, composer, 0, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$0$4$0$0$0$0$0$0(TimeCardDetailActivity timeCardDetailActivity) {
            timeCardDetailActivity.finish();
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$0$4$0$0$0$1(final TimeCardDetailActivity timeCardDetailActivity, MutableState mutableState, AnimatedContentScope animatedContentScope, NavBackStackEntry navBackStackEntry, Composer composer, int i) {
            ComposerKt.sourceInformation(composer, "CN(entry):TimeCardDetailActivity.kt#4ah4c0");
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(190188474, i, -1, "com.cccis.cccone.views.home.timeclock.detail.TimeCardDetailActivity.onCreate.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (TimeCardDetailActivity.kt:125)");
            }
            ROPunchHistoryDetailViewModel rOPunchHistoryDetailViewModelInvokeSuspend$lambda$0$2 = invokeSuspend$lambda$0$2(mutableState);
            if (rOPunchHistoryDetailViewModelInvokeSuspend$lambda$0$2 == null) {
                composer.startReplaceGroup(843107306);
                ComposerKt.sourceInformation(composer, "130@6753L299,130@6732L320");
                Unit unit = Unit.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composer, -1912455227, "CC(remember):TimeCardDetailActivity.kt#9igjgp");
                boolean zChangedInstance = composer.changedInstance(timeCardDetailActivity);
                Object objRememberedValue = composer.rememberedValue();
                if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = (Function2) new TimeCardDetailActivity$onCreate$1$1$2$1$1$1$2$1$1(timeCardDetailActivity, null);
                    composer.updateRememberedValue(objRememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composer);
                EffectsKt.LaunchedEffect(unit, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) objRememberedValue, composer, 6);
                composer.endReplaceGroup();
            } else {
                composer.startReplaceGroup(843782114);
                ComposerKt.sourceInformation(composer, "137@7144L51,138@7256L199,138@7232L223,145@7641L184,143@7493L371");
                ComposerKt.sourceInformationMarkerStart(composer, -1912442963, "CC(remember):TimeCardDetailActivity.kt#9igjgp");
                boolean zChanged = composer.changed(navBackStackEntry);
                Object objRememberedValue2 = composer.rememberedValue();
                if (zChanged || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue2 = new SharedViewModelStoreOwner(rOPunchHistoryDetailViewModelInvokeSuspend$lambda$0$2);
                    composer.updateRememberedValue(objRememberedValue2);
                }
                final SharedViewModelStoreOwner sharedViewModelStoreOwner = (SharedViewModelStoreOwner) objRememberedValue2;
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerStart(composer, -1912439231, "CC(remember):TimeCardDetailActivity.kt#9igjgp");
                boolean zChangedInstance2 = composer.changedInstance(sharedViewModelStoreOwner);
                Object objRememberedValue3 = composer.rememberedValue();
                if (zChangedInstance2 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue3 = new Function1() { // from class: com.cccis.cccone.views.home.timeclock.detail.TimeCardDetailActivity$onCreate$1$$ExternalSyntheticLambda4
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return TimeCardDetailActivity.AnonymousClass1.invokeSuspend$lambda$0$4$0$0$0$1$2$0(sharedViewModelStoreOwner, (DisposableEffectScope) obj);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue3);
                }
                ComposerKt.sourceInformationMarkerEnd(composer);
                EffectsKt.DisposableEffect(navBackStackEntry, (Function1<? super DisposableEffectScope, ? extends DisposableEffectResult>) objRememberedValue3, composer, (i >> 3) & 14);
                ROPunchHistoryDetailViewModel rOPunchHistoryDetailViewModel = (ROPunchHistoryDetailViewModel) sharedViewModelStoreOwner.getInstance();
                ComposerKt.sourceInformationMarkerStart(composer, -1912426926, "CC(remember):TimeCardDetailActivity.kt#9igjgp");
                boolean zChangedInstance3 = composer.changedInstance(timeCardDetailActivity);
                Object objRememberedValue4 = composer.rememberedValue();
                if (zChangedInstance3 || objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue4 = new Function0() { // from class: com.cccis.cccone.views.home.timeclock.detail.TimeCardDetailActivity$onCreate$1$$ExternalSyntheticLambda5
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return TimeCardDetailActivity.AnonymousClass1.invokeSuspend$lambda$0$4$0$0$0$1$3$0(timeCardDetailActivity);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue4);
                }
                ComposerKt.sourceInformationMarkerEnd(composer);
                TimeCardDetailViewKt.ROPunchHistoryDetailView(rOPunchHistoryDetailViewModel, (Function0) objRememberedValue4, composer, 0);
                composer.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$0$4$0$0$0$1$3$0(TimeCardDetailActivity timeCardDetailActivity) {
            NavHostController navHostController = null;
            timeCardDetailActivity.openRoItemId = null;
            NavHostController navHostController2 = timeCardDetailActivity.navHostController;
            if (navHostController2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("navHostController");
            } else {
                navHostController = navHostController2;
            }
            navHostController.popBackStack();
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final DisposableEffectResult invokeSuspend$lambda$0$4$0$0$0$1$2$0(final SharedViewModelStoreOwner sharedViewModelStoreOwner, DisposableEffectScope disposableEffectScope) {
            return new DisposableEffectResult() { // from class: com.cccis.cccone.views.home.timeclock.detail.TimeCardDetailActivity$onCreate$1$invokeSuspend$lambda$0$4$0$0$0$1$2$0$$inlined$onDispose$1
                @Override // androidx.compose.runtime.DisposableEffectResult
                public void dispose() {
                    sharedViewModelStoreOwner.get$viewModelStore().clear();
                }
            };
        }
    }

    @Override // com.cccis.framework.ui.android.BaseActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onSaveInstanceState(Bundle outState) {
        String str;
        StateFlow<TimeCardDetailModel> model;
        TimeCardDetailModel value;
        TimeCardDetailCalendarDateItem selectedDateItem;
        LocalDateTime date;
        Intrinsics.checkNotNullParameter(outState, "outState");
        super.onSaveInstanceState(outState);
        TimeCardDetailViewModel timeCardDetailViewModel = this.detailViewModel;
        if (timeCardDetailViewModel != null && (model = timeCardDetailViewModel.getModel()) != null && (value = model.getValue()) != null && (selectedDateItem = value.getSelectedDateItem()) != null && (date = selectedDateItem.getDate()) != null) {
            outState.putLong(KEY_SELECTED_DATE_MILLIS, TimeZoneKt__TimeZoneJvmKt.toInstant$default(date, TimeZone.INSTANCE.getUTC(), (OverloadMarker) null, 2, (Object) null).toEpochMilliseconds());
        }
        NavHostController navHostController = this.navHostController;
        if (navHostController != null) {
            if (navHostController == null) {
                Intrinsics.throwUninitializedPropertyAccessException("navHostController");
                navHostController = null;
            }
            NavDestination currentDestination = navHostController.getCurrentDestination();
            if (!Intrinsics.areEqual(currentDestination != null ? currentDestination.getRoute() : null, TimeCardDetailNavPaths.ROPunchHistoryDetail) || (str = this.openRoItemId) == null) {
                return;
            }
            outState.putString(KEY_RO_ITEM_ID, str);
        }
    }

    @Override // com.cccis.cccone.app.BaseRFActivity, com.cccis.framework.ui.android.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        SharedViewModelStoreOwner<TimeCardDetailViewModel> sharedViewModelStoreOwner = this.detailOwner;
        if (sharedViewModelStoreOwner != null) {
            if (sharedViewModelStoreOwner == null) {
                Intrinsics.throwUninitializedPropertyAccessException("detailOwner");
                sharedViewModelStoreOwner = null;
            }
            sharedViewModelStoreOwner.get$viewModelStore().clear();
        }
        super.onDestroy();
    }

    /* JADX INFO: compiled from: TimeCardDetailActivity.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/cccis/cccone/views/home/timeclock/detail/TimeCardDetailActivity$Companion;", "", "<init>", "()V", "KEY_SELECTED_DATE_MILLIS", "", "KEY_RO_ITEM_ID", "NO_SAVED_DATE", "", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
