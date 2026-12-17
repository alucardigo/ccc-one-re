package com.cccis.cccone.views.myAccount.view.edit;

import android.app.DatePickerDialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.widget.DatePicker;
import androidx.activity.compose.ComponentActivityKt;
import androidx.compose.animation.AnimatedContentScope;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.unit.Dp;
import androidx.core.view.PointerIconCompat;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.compose.LifecycleEffectKt;
import androidx.lifecycle.compose.LifecyclePauseOrDisposeEffectResult;
import androidx.lifecycle.compose.LifecycleResumePauseEffectScope;
import androidx.navigation.NavBackStackEntry;
import androidx.navigation.NavGraphBuilder;
import androidx.navigation.NavHostController;
import androidx.navigation.Navigator;
import androidx.navigation.compose.NavGraphBuilderKt;
import androidx.navigation.compose.NavHostControllerKt;
import androidx.navigation.compose.NavHostKt;
import com.cccis.cccone.R;
import com.cccis.cccone.app.AppViewModel;
import com.cccis.cccone.app.BaseRFActivity;
import com.cccis.cccone.app.error.Exception_ExtKt;
import com.cccis.cccone.app.ui.compose.component.TextFieldProperty;
import com.cccis.cccone.app.ui.compose.theme.ThemeKt;
import com.cccis.cccone.app.ui.edgeToEdge.EdgeToEdgeUtil;
import com.cccis.cccone.app.ui.views.alerts.error.ErrorAlertType;
import com.cccis.cccone.app.ui.views.alerts.loading.LoadingViewController;
import com.cccis.cccone.constants.EventNames;
import com.cccis.cccone.p002domainobjects.WorkfileContactKt;
import com.cccis.cccone.p002domainobjects.worker.EmergencyContactRelationshipTypeKt;
import com.cccis.cccone.p002domainobjects.worker.Worker;
import com.cccis.cccone.services.worker.IWorkerService;
import com.cccis.cccone.services.worker.WorkerServiceError;
import com.cccis.cccone.tools.BundleTooLargeHelper;
import com.cccis.cccone.views.myAccount.MyAccountCache;
import com.cccis.cccone.views.myAccount.viewmodel.MyAccountEditViewModel;
import com.cccis.cccone.views.workFile.areas.common.bottomSheet.BottomSheetPickerAdapter;
import com.cccis.cccone.views.workFile.areas.common.bottomSheet.BottomSheetPickerItem;
import com.cccis.cccone.views.workFile.areas.common.bottomSheet.BottomSheetPickerListener;
import com.cccis.cccone.views.workFile.areas.common.bottomSheet.BottomSheetPickerView;
import com.cccis.framework.core.android.net.NetworkConnectivityService;
import com.cccis.framework.core.android.tools.KeyboardUtil;
import com.cccis.framework.core.common.api.Tracer;
import com.cccis.framework.core.common.domainObjects.StatesList;
import com.cccis.framework.core.common.objectmodel.Action;
import com.cccis.framework.core.common.tools.DateExtensionsKt;
import com.cccis.framework.core.common.tools.ExceptionUtilExtensions;
import com.cccis.framework.core.common.tools.ExceptionUtilKt;
import com.cccis.framework.ui.widget.bottomSheet.CCCBottomSheetDialog;
import com.google.accompanist.insets.WindowInsetsKt;
import com.google.android.gms.analytics.ecommerce.Promotion;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.squareup.otto.Bus;
import io.ktor.http.LinkHeader;
import java.lang.reflect.Field;
import java.net.SocketTimeoutException;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import org.hildan.krossbow.stomp.headers.HeaderNames;
import sdk.pendo.io.Pendo;

/* JADX INFO: compiled from: EditMyAccountActivity.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000°\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u0012\u00107\u001a\u0002082\b\u00109\u001a\u0004\u0018\u00010:H\u0014J\u0016\u0010;\u001a\u0002082\f\u0010<\u001a\b\u0012\u0004\u0012\u00020>0=H\u0002J*\u0010?\u001a\u0002082\b\u0010@\u001a\u0004\u0018\u00010A2\u0006\u0010B\u001a\u00020C2\u0006\u0010D\u001a\u00020C2\u0006\u0010E\u001a\u00020CH\u0016J\u0016\u0010F\u001a\u0002082\f\u0010G\u001a\b\u0012\u0004\u0012\u00020>0=H\u0016J0\u0010H\u001a\u0002082\f\u0010I\u001a\b\u0012\u0004\u0012\u00020K0J2\b\b\u0001\u0010L\u001a\u00020C2\u0006\u0010G\u001a\u00020M2\u0006\u0010N\u001a\u000206H\u0002J\u001e\u0010O\u001a\u00020C2\f\u0010I\u001a\b\u0012\u0004\u0012\u00020K0J2\u0006\u0010P\u001a\u00020MH\u0002J\u0010\u0010Q\u001a\u0002082\u0006\u0010R\u001a\u00020KH\u0016J0\u0010S\u001a\u0002082\f\u0010I\u001a\b\u0012\u0004\u0012\u00020K0J2\b\b\u0001\u0010L\u001a\u00020C2\u0006\u0010G\u001a\u00020M2\u0006\u0010N\u001a\u000206H\u0016J\b\u0010T\u001a\u000208H\u0016J\b\u0010U\u001a\u000208H\u0016J\b\u0010V\u001a\u000208H\u0016J\u0010\u0010W\u001a\u0002082\u0006\u0010X\u001a\u00020YH\u0016J\u0010\u0010Z\u001a\u0002082\u0006\u0010[\u001a\u00020YH\u0016J\u001c\u0010\\\u001a\u0002082\n\u0010]\u001a\u00060^j\u0002`_2\u0006\u0010[\u001a\u00020YH\u0016J\u0010\u0010`\u001a\u0002082\u0006\u0010a\u001a\u00020:H\u0014J\u0010\u0010b\u001a\u0002082\u0006\u00109\u001a\u00020:H\u0014R\u001e\u0010\u0007\u001a\u00020\b8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001e\u0010\r\u001a\u00020\u000e8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001e\u0010\u0013\u001a\u00020\u00148\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001e\u0010\u0019\u001a\u00020\u001a8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u001e\u0010\u001f\u001a\u00020 8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\u001e\u0010%\u001a\u00020&8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R\u0010\u0010+\u001a\u0004\u0018\u00010,X\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010-\u001a\u00020.8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b/\u00100R\u0010\u00103\u001a\u0004\u0018\u000104X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u00105\u001a\u0004\u0018\u000106X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006c"}, d2 = {"Lcom/cccis/cccone/views/myAccount/view/edit/EditMyAccountActivity;", "Lcom/cccis/cccone/app/BaseRFActivity;", "Lcom/cccis/cccone/views/myAccount/view/edit/EditMyAccountDelegate;", "Landroid/app/DatePickerDialog$OnDateSetListener;", "Lcom/cccis/cccone/views/workFile/areas/common/bottomSheet/BottomSheetPickerListener;", "<init>", "()V", "workerService", "Lcom/cccis/cccone/services/worker/IWorkerService;", "getWorkerService", "()Lcom/cccis/cccone/services/worker/IWorkerService;", "setWorkerService", "(Lcom/cccis/cccone/services/worker/IWorkerService;)V", "appViewModel", "Lcom/cccis/cccone/app/AppViewModel;", "getAppViewModel", "()Lcom/cccis/cccone/app/AppViewModel;", "setAppViewModel", "(Lcom/cccis/cccone/app/AppViewModel;)V", "connectivityService", "Lcom/cccis/framework/core/android/net/NetworkConnectivityService;", "getConnectivityService", "()Lcom/cccis/framework/core/android/net/NetworkConnectivityService;", "setConnectivityService", "(Lcom/cccis/framework/core/android/net/NetworkConnectivityService;)V", "cache", "Lcom/cccis/cccone/views/myAccount/MyAccountCache;", "getCache", "()Lcom/cccis/cccone/views/myAccount/MyAccountCache;", "setCache", "(Lcom/cccis/cccone/views/myAccount/MyAccountCache;)V", "states", "Lcom/cccis/framework/core/common/domainObjects/StatesList;", "getStates", "()Lcom/cccis/framework/core/common/domainObjects/StatesList;", "setStates", "(Lcom/cccis/framework/core/common/domainObjects/StatesList;)V", "eventBus", "Lcom/squareup/otto/Bus;", "getEventBus", "()Lcom/squareup/otto/Bus;", "setEventBus", "(Lcom/squareup/otto/Bus;)V", "loadingView", "Lcom/cccis/cccone/app/ui/views/alerts/loading/LoadingViewController;", "viewModel", "Lcom/cccis/cccone/views/myAccount/viewmodel/MyAccountEditViewModel;", "getViewModel", "()Lcom/cccis/cccone/views/myAccount/viewmodel/MyAccountEditViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "bottomDialog", "Lcom/cccis/framework/ui/widget/bottomSheet/CCCBottomSheetDialog;", "currentSelectedType", "Lcom/cccis/cccone/views/myAccount/view/edit/EditMyAccountCurrentSelectedType;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "showDatePicker", "property", "Lcom/cccis/cccone/app/ui/compose/component/TextFieldProperty;", "Ljava/util/Date;", "onDateSet", Promotion.ACTION_VIEW, "Landroid/widget/DatePicker;", "year", "", "month", "dayOfMonth", "onDateOfBirthClick", "value", "showBottomSheet", FirebaseAnalytics.Param.ITEMS, "", "Lcom/cccis/cccone/views/workFile/areas/common/bottomSheet/BottomSheetPickerItem;", LinkHeader.Parameters.Title, "", "selectedType", "getSelectedIndex", "theText", "bottomSheetPickerItemSelected", "item", "onDropDownClick", "onDisplayNameInfoClick", "onPrimaryPhoneInfoClick", "onInvalidRequest", "onClosed", "didSave", "", "tryUpdateEmployeeInfo", "retry", "onUpdateEmployeeInfoError", "exception", "Ljava/lang/Exception;", "Lkotlin/Exception;", "onSaveInstanceState", "outState", "onRestoreInstanceState", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class EditMyAccountActivity extends BaseRFActivity implements EditMyAccountDelegate, DatePickerDialog.OnDateSetListener, BottomSheetPickerListener {
    public static final int $stable = 8;

    @Inject
    public AppViewModel appViewModel;
    private CCCBottomSheetDialog bottomDialog;

    @Inject
    public MyAccountCache cache;

    @Inject
    public NetworkConnectivityService connectivityService;
    private EditMyAccountCurrentSelectedType currentSelectedType;

    @Inject
    public Bus eventBus;
    private LoadingViewController loadingView;

    @Inject
    public StatesList states;

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    private final Lazy viewModel = LazyKt.lazy(new Function0() { // from class: com.cccis.cccone.views.myAccount.view.edit.EditMyAccountActivity$$ExternalSyntheticLambda4
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return EditMyAccountActivity.viewModel_delegate$lambda$0(this.f$0);
        }
    });

    @Inject
    public IWorkerService workerService;

    /* JADX INFO: compiled from: EditMyAccountActivity.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[EditMyAccountCurrentSelectedType.values().length];
            try {
                iArr[EditMyAccountCurrentSelectedType.State.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EditMyAccountCurrentSelectedType.PrimaryPhone.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EditMyAccountCurrentSelectedType.AlterPhone.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EditMyAccountCurrentSelectedType.EmergencyRelation.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[EditMyAccountCurrentSelectedType.EmergencyPrimaryPhone.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[EditMyAccountCurrentSelectedType.EmergencyAlterPhone.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public final IWorkerService getWorkerService() {
        IWorkerService iWorkerService = this.workerService;
        if (iWorkerService != null) {
            return iWorkerService;
        }
        Intrinsics.throwUninitializedPropertyAccessException("workerService");
        return null;
    }

    public final void setWorkerService(IWorkerService iWorkerService) {
        Intrinsics.checkNotNullParameter(iWorkerService, "<set-?>");
        this.workerService = iWorkerService;
    }

    public final AppViewModel getAppViewModel() {
        AppViewModel appViewModel = this.appViewModel;
        if (appViewModel != null) {
            return appViewModel;
        }
        Intrinsics.throwUninitializedPropertyAccessException("appViewModel");
        return null;
    }

    public final void setAppViewModel(AppViewModel appViewModel) {
        Intrinsics.checkNotNullParameter(appViewModel, "<set-?>");
        this.appViewModel = appViewModel;
    }

    public final NetworkConnectivityService getConnectivityService() {
        NetworkConnectivityService networkConnectivityService = this.connectivityService;
        if (networkConnectivityService != null) {
            return networkConnectivityService;
        }
        Intrinsics.throwUninitializedPropertyAccessException("connectivityService");
        return null;
    }

    public final void setConnectivityService(NetworkConnectivityService networkConnectivityService) {
        Intrinsics.checkNotNullParameter(networkConnectivityService, "<set-?>");
        this.connectivityService = networkConnectivityService;
    }

    public final MyAccountCache getCache() {
        MyAccountCache myAccountCache = this.cache;
        if (myAccountCache != null) {
            return myAccountCache;
        }
        Intrinsics.throwUninitializedPropertyAccessException("cache");
        return null;
    }

    public final void setCache(MyAccountCache myAccountCache) {
        Intrinsics.checkNotNullParameter(myAccountCache, "<set-?>");
        this.cache = myAccountCache;
    }

    public final StatesList getStates() {
        StatesList statesList = this.states;
        if (statesList != null) {
            return statesList;
        }
        Intrinsics.throwUninitializedPropertyAccessException("states");
        return null;
    }

    public final void setStates(StatesList statesList) {
        Intrinsics.checkNotNullParameter(statesList, "<set-?>");
        this.states = statesList;
    }

    public final Bus getEventBus() {
        Bus bus = this.eventBus;
        if (bus != null) {
            return bus;
        }
        Intrinsics.throwUninitializedPropertyAccessException("eventBus");
        return null;
    }

    public final void setEventBus(Bus bus) {
        Intrinsics.checkNotNullParameter(bus, "<set-?>");
        this.eventBus = bus;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final MyAccountEditViewModel getViewModel() {
        return (MyAccountEditViewModel) this.viewModel.getValue();
    }

    static final MyAccountEditViewModel viewModel_delegate$lambda$0(EditMyAccountActivity editMyAccountActivity) {
        return new MyAccountEditViewModel(editMyAccountActivity.getWorkerService(), editMyAccountActivity.getAppViewModel(), editMyAccountActivity.getAnalyticsService(), editMyAccountActivity.getCache(), editMyAccountActivity.getStates(), editMyAccountActivity.getEventBus());
    }

    @Override // com.cccis.cccone.app.BaseRFActivity, com.cccis.framework.ui.android.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        try {
            Field declaredField = Class.forName("androidx.compose.material3.TextFieldImplKt").getDeclaredField("IconDefaultSizeModifier");
            declaredField.setAccessible(true);
            declaredField.set(this, SizeKt.m2074defaultMinSizeVpY3zN4(Modifier.INSTANCE, Dp.m9424constructorimpl(20.0f), Dp.m9424constructorimpl(20.0f)));
        } catch (Exception e) {
            e.printStackTrace();
        }
        EditMyAccountActivity editMyAccountActivity = this;
        this.loadingView = LoadingViewController.INSTANCE.create(editMyAccountActivity, "Please wait...");
        BuildersKt__Builders_commonKt.launch$default(this, null, null, new AnonymousClass2(null), 3, null);
        ComponentActivityKt.setContent$default(this, null, ComposableLambdaKt.composableLambdaInstance(237347299, true, new Function2() { // from class: com.cccis.cccone.views.myAccount.view.edit.EditMyAccountActivity$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return EditMyAccountActivity.onCreate$lambda$1(this.f$0, (Composer) obj, ((Integer) obj2).intValue());
            }
        }), 1, null);
        EdgeToEdgeUtil.configureComposeSystemBarColorAndPadding$default(EdgeToEdgeUtil.INSTANCE, editMyAccountActivity, R.color.white, false, null, 12, null);
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.myAccount.view.edit.EditMyAccountActivity$onCreate$2, reason: invalid class name */
    /* JADX INFO: compiled from: EditMyAccountActivity.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.myAccount.view.edit.EditMyAccountActivity$onCreate$2", f = "EditMyAccountActivity.kt", i = {0}, l = {100}, m = "invokeSuspend", n = {"displayName"}, nl = {101}, s = {"L$0"}, v = 2)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        Object L$0;
        int label;

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return EditMyAccountActivity.this.new AnonymousClass2(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Bundle extras = EditMyAccountActivity.this.getIntent().getExtras();
                String string = extras != null ? extras.getString(EditMyAccountActivityKt.EXTRA_DISPLAY_NAME, "") : null;
                this.L$0 = SpillingKt.nullOutSpilledVariable(string);
                this.label = 1;
                if (EditMyAccountActivity.this.getViewModel().preLoad(string, this) == coroutine_suspended) {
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

    static final Unit onCreate$lambda$1(final EditMyAccountActivity editMyAccountActivity, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C103@4580L750,103@4568L762:EditMyAccountActivity.kt#ro58a1");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(237347299, i, -1, "com.cccis.cccone.views.myAccount.view.edit.EditMyAccountActivity.onCreate.<anonymous> (EditMyAccountActivity.kt:103)");
            }
            ThemeKt.CCCOneTheme(false, ComposableLambdaKt.rememberComposableLambda(1108895101, true, new Function2() { // from class: com.cccis.cccone.views.myAccount.view.edit.EditMyAccountActivity$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return EditMyAccountActivity.onCreate$lambda$1$0(this.f$0, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composer, 54), composer, 48, 1);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$1$0(final EditMyAccountActivity editMyAccountActivity, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C104@4622L23,107@4763L223,107@4735L251,114@5024L292,114@5004L312:EditMyAccountActivity.kt#ro58a1");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1108895101, i, -1, "com.cccis.cccone.views.myAccount.view.edit.EditMyAccountActivity.onCreate.<anonymous>.<anonymous> (EditMyAccountActivity.kt:104)");
            }
            final NavHostController navHostControllerRememberNavController = NavHostControllerKt.rememberNavController(new Navigator[0], composer, 0);
            Pendo.setComposeNavigationController(navHostControllerRememberNavController);
            ComposerKt.sourceInformationMarkerStart(composer, 496308732, "CC(remember):EditMyAccountActivity.kt#9igjgp");
            boolean zChangedInstance = composer.changedInstance(navHostControllerRememberNavController);
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function1() { // from class: com.cccis.cccone.views.myAccount.view.edit.EditMyAccountActivity$$ExternalSyntheticLambda7
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return EditMyAccountActivity.onCreate$lambda$1$0$0$0(navHostControllerRememberNavController, (LifecycleResumePauseEffectScope) obj);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            LifecycleEffectKt.LifecycleResumeEffect((Object) null, (LifecycleOwner) null, (Function1<? super LifecycleResumePauseEffectScope, ? extends LifecyclePauseOrDisposeEffectResult>) objRememberedValue, composer, 6, 2);
            WindowInsetsKt.ProvideWindowInsets(false, false, ComposableLambdaKt.rememberComposableLambda(-1024757789, true, new Function2() { // from class: com.cccis.cccone.views.myAccount.view.edit.EditMyAccountActivity$$ExternalSyntheticLambda8
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return EditMyAccountActivity.onCreate$lambda$1$0$1(navHostControllerRememberNavController, editMyAccountActivity, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composer, 54), composer, 384, 3);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LifecyclePauseOrDisposeEffectResult onCreate$lambda$1$0$0$0(NavHostController navHostController, final LifecycleResumePauseEffectScope LifecycleResumeEffect) {
        Intrinsics.checkNotNullParameter(LifecycleResumeEffect, "$this$LifecycleResumeEffect");
        Pendo.setComposeNavigationController(navHostController);
        return new LifecyclePauseOrDisposeEffectResult() { // from class: com.cccis.cccone.views.myAccount.view.edit.EditMyAccountActivity$onCreate$lambda$1$0$0$0$$inlined$onPauseOrDispose$1
            @Override // androidx.lifecycle.compose.LifecyclePauseOrDisposeEffectResult
            public void runPauseOrOnDisposeEffect() {
                LifecycleResumePauseEffectScope lifecycleResumePauseEffectScope = LifecycleResumeEffect;
                Pendo.setComposeNavigationController(null);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$1$0$1(NavHostController navHostController, final EditMyAccountActivity editMyAccountActivity, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C115@5110L188,115@5046L252:EditMyAccountActivity.kt#ro58a1");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1024757789, i, -1, "com.cccis.cccone.views.myAccount.view.edit.EditMyAccountActivity.onCreate.<anonymous>.<anonymous>.<anonymous> (EditMyAccountActivity.kt:115)");
            }
            ComposerKt.sourceInformationMarkerStart(composer, -1244721505, "CC(remember):EditMyAccountActivity.kt#9igjgp");
            boolean zChangedInstance = composer.changedInstance(editMyAccountActivity);
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function1() { // from class: com.cccis.cccone.views.myAccount.view.edit.EditMyAccountActivity$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return EditMyAccountActivity.onCreate$lambda$1$0$1$0$0(this.f$0, (NavGraphBuilder) obj);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            NavHostKt.NavHost(navHostController, "EditMyAccount", null, null, null, null, null, null, null, null, (Function1) objRememberedValue, composer, 48, 0, PointerIconCompat.TYPE_GRAB);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$1$0$1$0$0(final EditMyAccountActivity editMyAccountActivity, NavGraphBuilder NavHost) {
        Intrinsics.checkNotNullParameter(NavHost, "$this$NavHost");
        NavGraphBuilderKt.composable$default(NavHost, "EditMyAccount", (List) null, (List) null, (Function1) null, (Function1) null, (Function1) null, (Function1) null, (Function1) null, ComposableLambdaKt.composableLambdaInstance(1761057606, true, new Function4() { // from class: com.cccis.cccone.views.myAccount.view.edit.EditMyAccountActivity$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function4
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                return EditMyAccountActivity.onCreate$lambda$1$0$1$0$0$0(this.f$0, (AnimatedContentScope) obj, (NavBackStackEntry) obj2, (Composer) obj3, ((Integer) obj4).intValue());
            }
        }), 254, (Object) null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$1$0$1$0$0$0(EditMyAccountActivity editMyAccountActivity, AnimatedContentScope composable, NavBackStackEntry it, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(composable, "$this$composable");
        Intrinsics.checkNotNullParameter(it, "it");
        ComposerKt.sourceInformation(composer, "CN(it)117@5194L56:EditMyAccountActivity.kt#ro58a1");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1761057606, i, -1, "com.cccis.cccone.views.myAccount.view.edit.EditMyAccountActivity.onCreate.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (EditMyAccountActivity.kt:117)");
        }
        EditMyAccountViewKt.EditMyAccountView(editMyAccountActivity.getViewModel(), editMyAccountActivity, composer, 0);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return Unit.INSTANCE;
    }

    private final void showDatePicker(TextFieldProperty<Date> property) {
        int monthValue;
        int dayOfMonth;
        int i;
        KeyboardUtil.hide(this);
        Calendar calendar = Calendar.getInstance();
        if (property.getIsInitState()) {
            int i2 = calendar.get(1);
            monthValue = calendar.get(2);
            i = i2;
            dayOfMonth = calendar.get(5);
        } else {
            int year = DateExtensionsKt.toLocalDate(property.getValue()).getYear();
            monthValue = DateExtensionsKt.toLocalDate(property.getValue()).getMonthValue() - 1;
            dayOfMonth = DateExtensionsKt.toLocalDate(property.getValue()).getDayOfMonth();
            i = year;
        }
        DatePickerDialog datePickerDialog = new DatePickerDialog(this, R.style.DateTimePickerDialogTheme, this, i, monthValue, dayOfMonth);
        datePickerDialog.getDatePicker().setMaxDate(System.currentTimeMillis());
        datePickerDialog.show();
    }

    @Override // android.app.DatePickerDialog.OnDateSetListener
    public void onDateSet(DatePicker view, int year, int month, int dayOfMonth) {
        GregorianCalendar gregorianCalendar = new GregorianCalendar();
        gregorianCalendar.set(year, month, dayOfMonth, 0, 0, 0);
        getViewModel().setDateOfBirth(TextFieldProperty.copy$default(getViewModel().getDateOfBirth(), gregorianCalendar.getTime(), null, null, false, 6, null));
    }

    @Override // com.cccis.cccone.views.myAccount.view.edit.EditMyAccountDelegate
    public void onDateOfBirthClick(TextFieldProperty<Date> value) {
        Intrinsics.checkNotNullParameter(value, "value");
        showDatePicker(value);
    }

    private final void showBottomSheet(List<BottomSheetPickerItem> items, int title, String value, EditMyAccountCurrentSelectedType selectedType) {
        EditMyAccountActivity editMyAccountActivity = this;
        CCCBottomSheetDialog cCCBottomSheetDialogInitContentView = new CCCBottomSheetDialog(editMyAccountActivity, R.style.BottomSheetDialogTheme).initContentView(new BottomSheetPickerView(editMyAccountActivity, title).initBottomSheetPickerAdapter(new BottomSheetPickerAdapter(items, this, getSelectedIndex(items, value), true).initViewModel(getViewModel())));
        this.bottomDialog = cCCBottomSheetDialogInitContentView;
        Intrinsics.checkNotNull(cCCBottomSheetDialogInitContentView);
        cCCBottomSheetDialogInitContentView.show();
        this.currentSelectedType = selectedType;
    }

    private final int getSelectedIndex(List<BottomSheetPickerItem> items, String theText) {
        List<BottomSheetPickerItem> list = items;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((BottomSheetPickerItem) it.next()).getDisplay());
        }
        Integer numValueOf = Integer.valueOf(arrayList.indexOf(theText));
        if (numValueOf.intValue() == -1) {
            numValueOf = null;
        }
        if (numValueOf != null) {
            return numValueOf.intValue();
        }
        return -1;
    }

    @Override // com.cccis.cccone.views.workFile.areas.common.bottomSheet.BottomSheetPickerListener
    public void bottomSheetPickerItemSelected(BottomSheetPickerItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        EditMyAccountCurrentSelectedType editMyAccountCurrentSelectedType = this.currentSelectedType;
        switch (editMyAccountCurrentSelectedType == null ? -1 : WhenMappings.$EnumSwitchMapping$0[editMyAccountCurrentSelectedType.ordinal()]) {
            case -1:
                break;
            case 0:
            default:
                throw new NoWhenBranchMatchedException();
            case 1:
                Worker pendingWorker = getViewModel().getPendingWorker();
                if (pendingWorker != null) {
                    pendingWorker.setStateCode(item.getDisplay());
                    getViewModel().updateStateCode(item.getDisplay());
                }
                break;
            case 2:
                Worker pendingWorker2 = getViewModel().getPendingWorker();
                if (pendingWorker2 != null) {
                    pendingWorker2.setPhoneType(Integer.valueOf(WorkfileContactKt.toContactPhoneType(item.getDisplay()).getId()));
                    getViewModel().updatePrimaryPhoneType(item.getDisplay());
                }
                break;
            case 3:
                Worker pendingWorker3 = getViewModel().getPendingWorker();
                if (pendingWorker3 != null) {
                    pendingWorker3.setAlternativePhoneType(Integer.valueOf(WorkfileContactKt.toContactPhoneType(item.getDisplay()).getId()));
                    getViewModel().updateAlternatePhoneType(item.getDisplay());
                }
                break;
            case 4:
                Worker pendingWorker4 = getViewModel().getPendingWorker();
                if (pendingWorker4 != null) {
                    pendingWorker4.setEmergencyContactRelationship(Integer.valueOf(EmergencyContactRelationshipTypeKt.toEmergencyContactRelationshipType(item.getDisplay()).getValue()));
                    getViewModel().updateEmergencyRelationship(item.getDisplay());
                }
                break;
            case 5:
                Worker pendingWorker5 = getViewModel().getPendingWorker();
                if (pendingWorker5 != null) {
                    pendingWorker5.setEmergencyContactPrimaryPhoneType(Integer.valueOf(WorkfileContactKt.toContactPhoneType(item.getDisplay()).getId()));
                    getViewModel().updateEmergencyPrimaryPhoneType(item.getDisplay());
                }
                break;
            case 6:
                Worker pendingWorker6 = getViewModel().getPendingWorker();
                if (pendingWorker6 != null) {
                    pendingWorker6.setEmergencyContactSecondaryPhoneType(Integer.valueOf(WorkfileContactKt.toContactPhoneType(item.getDisplay()).getId()));
                    getViewModel().updateEmergencyAlternatePhoneType(item.getDisplay());
                }
                break;
        }
        CCCBottomSheetDialog cCCBottomSheetDialog = this.bottomDialog;
        if (cCCBottomSheetDialog != null) {
            cCCBottomSheetDialog.dismiss();
        }
        this.currentSelectedType = null;
    }

    @Override // com.cccis.cccone.views.myAccount.view.edit.EditMyAccountDelegate
    public void onDropDownClick(List<BottomSheetPickerItem> items, int title, String value, EditMyAccountCurrentSelectedType selectedType) {
        Intrinsics.checkNotNullParameter(items, "items");
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(selectedType, "selectedType");
        showBottomSheet(items, title, value, selectedType);
    }

    @Override // com.cccis.cccone.views.myAccount.view.edit.EditMyAccountDelegate
    public void onDisplayNameInfoClick() {
        getAppDialog().displayOkAlert("Display name is used for internal display purposes only.  Enter this name as you would like to appear on-screen in CCC ONE.", "Display name", (DialogInterface.OnClickListener) null);
    }

    @Override // com.cccis.cccone.views.myAccount.view.edit.EditMyAccountDelegate
    public void onPrimaryPhoneInfoClick() {
        getAppDialog().displayOkAlert("Primary phone is printed on estimate and supplement reports for estimators.", "Primary phone", (DialogInterface.OnClickListener) null);
    }

    @Override // com.cccis.cccone.views.myAccount.view.edit.EditMyAccountDelegate
    public void onInvalidRequest() {
        getAppDialog().displayAlertBar("One or more validation errors exist.", "Unable to save");
    }

    @Override // com.cccis.cccone.views.myAccount.view.edit.EditMyAccountDelegate
    public void onClosed(boolean didSave) {
        setResult(didSave ? 74 : 75);
        finish();
    }

    @Override // com.cccis.cccone.views.myAccount.view.edit.EditMyAccountDelegate
    public void tryUpdateEmployeeInfo(boolean retry) {
        LoadingViewController loadingViewController = this.loadingView;
        if (loadingViewController != null) {
            loadingViewController.show();
        }
        BuildersKt__Builders_commonKt.launch$default(this, null, null, new AnonymousClass1(retry, null), 3, null);
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.myAccount.view.edit.EditMyAccountActivity$tryUpdateEmployeeInfo$1, reason: invalid class name */
    /* JADX INFO: compiled from: EditMyAccountActivity.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.myAccount.view.edit.EditMyAccountActivity$tryUpdateEmployeeInfo$1", f = "EditMyAccountActivity.kt", i = {}, l = {287}, m = "invokeSuspend", n = {}, nl = {288}, s = {}, v = 2)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ boolean $retry;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(boolean z, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$retry = z;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return EditMyAccountActivity.this.new AnonymousClass1(this.$retry, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            LoadingViewController loadingViewController;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    this.label = 1;
                    obj = EditMyAccountActivity.this.getViewModel().save(this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                if (((Boolean) obj).booleanValue() && (loadingViewController = EditMyAccountActivity.this.loadingView) != null) {
                    final EditMyAccountActivity editMyAccountActivity = EditMyAccountActivity.this;
                    loadingViewController.hide(new Action() { // from class: com.cccis.cccone.views.myAccount.view.edit.EditMyAccountActivity$tryUpdateEmployeeInfo$1$$ExternalSyntheticLambda0
                        @Override // com.cccis.framework.core.common.objectmodel.Action
                        public final void invoke() {
                            editMyAccountActivity.onClosed(true);
                        }
                    });
                }
            } catch (Exception e) {
                LoadingViewController loadingViewController2 = EditMyAccountActivity.this.loadingView;
                if (loadingViewController2 != null) {
                    final EditMyAccountActivity editMyAccountActivity2 = EditMyAccountActivity.this;
                    final boolean z = this.$retry;
                    loadingViewController2.hide(new Action() { // from class: com.cccis.cccone.views.myAccount.view.edit.EditMyAccountActivity$tryUpdateEmployeeInfo$1$$ExternalSyntheticLambda1
                        @Override // com.cccis.framework.core.common.objectmodel.Action
                        public final void invoke() {
                            editMyAccountActivity2.onUpdateEmployeeInfoError(e, z);
                        }
                    });
                }
            }
            return Unit.INSTANCE;
        }
    }

    @Override // com.cccis.cccone.views.myAccount.view.edit.EditMyAccountDelegate
    public void onUpdateEmployeeInfoError(final Exception exception, final boolean retry) {
        Intrinsics.checkNotNullParameter(exception, "exception");
        Exception exc = exception;
        if (ExceptionUtilExtensions.INSTANCE.isNetworkError(exc)) {
            getAnalyticsService().mo11317trackEvent(EventNames.Categories.EVENT_CATEGORY_ACCOUNT, EventNames.EVENT_NAME_SAVE_MY_ACCOUNT_ERROR, "network");
        } else if (Exception_ExtKt.isTimeout(exception)) {
            getAnalyticsService().mo11317trackEvent(EventNames.Categories.EVENT_CATEGORY_ACCOUNT, EventNames.EVENT_NAME_SAVE_MY_ACCOUNT_ERROR, "timeout");
        } else if (ExceptionUtilKt.INSTANCE.unwrappedExceptionIsType(exc, Reflection.getOrCreateKotlinClass(WorkerServiceError.class))) {
            WorkerServiceError workerServiceError = exception instanceof WorkerServiceError ? (WorkerServiceError) exception : null;
            if (workerServiceError != null && workerServiceError.getIsServerError()) {
                getAnalyticsService().mo11317trackEvent(EventNames.Categories.EVENT_CATEGORY_ACCOUNT, EventNames.EVENT_NAME_SAVE_MY_ACCOUNT_ERROR, HeaderNames.SERVER);
            }
        } else {
            getAnalyticsService().mo11317trackEvent(EventNames.Categories.EVENT_CATEGORY_ACCOUNT, EventNames.EVENT_NAME_SAVE_MY_ACCOUNT_ERROR, "other");
        }
        if ((exception instanceof WorkerServiceError) && (exception.getCause() instanceof SocketTimeoutException)) {
            Tracer.traceError(exc, "The request timed out", new Object[0]);
            getAppDialog().displayAlertBar("The request timed out", ErrorAlertType.InternetConnection.toString(), new DialogInterface.OnDismissListener() { // from class: com.cccis.cccone.views.myAccount.view.edit.EditMyAccountActivity$$ExternalSyntheticLambda0
                @Override // android.content.DialogInterface.OnDismissListener
                public final void onDismiss(DialogInterface dialogInterface) {
                    EditMyAccountActivity.onUpdateEmployeeInfoError$lambda$1(retry, this, dialogInterface);
                }
            });
        } else {
            getAppDialog().displayError(exc, "An error occurred updating employee data", "Failed to update data", new DialogInterface.OnDismissListener() { // from class: com.cccis.cccone.views.myAccount.view.edit.EditMyAccountActivity$$ExternalSyntheticLambda1
                @Override // android.content.DialogInterface.OnDismissListener
                public final void onDismiss(DialogInterface dialogInterface) {
                    EditMyAccountActivity.onUpdateEmployeeInfoError$lambda$2(exception, retry, this, dialogInterface);
                }
            });
        }
    }

    static final void onUpdateEmployeeInfoError$lambda$1(boolean z, EditMyAccountActivity editMyAccountActivity, DialogInterface dialogInterface) {
        if (z) {
            editMyAccountActivity.tryUpdateEmployeeInfo(false);
        }
    }

    static final void onUpdateEmployeeInfoError$lambda$2(Exception exc, boolean z, EditMyAccountActivity editMyAccountActivity, DialogInterface dialogInterface) {
        Throwable cause = exc.getCause();
        if (cause != null && ExceptionUtilExtensions.INSTANCE.isUnauthorizedError(cause) && z) {
            editMyAccountActivity.tryUpdateEmployeeInfo(false);
        }
    }

    @Override // com.cccis.framework.ui.android.BaseActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onSaveInstanceState(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        getViewModel().saveState(outState);
        super.onSaveInstanceState(outState);
        if (BundleTooLargeHelper.INSTANCE.isTooLarge(outState)) {
            outState.clear();
        }
    }

    @Override // android.app.Activity
    protected void onRestoreInstanceState(Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(savedInstanceState, "savedInstanceState");
        super.onRestoreInstanceState(savedInstanceState);
        getViewModel().restoreState(savedInstanceState);
    }
}
