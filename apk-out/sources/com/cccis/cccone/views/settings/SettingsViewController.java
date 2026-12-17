package com.cccis.cccone.views.settings;

import android.app.Activity;
import android.view.View;
import android.view.Window;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.platform.ComposeView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.ViewTreeLifecycleOwner;
import androidx.lifecycle.ViewTreeViewModelStoreOwner;
import androidx.savedstate.ViewTreeSavedStateRegistryOwner;
import com.cccis.cccone.app.preferences.IRFSharedPreferences;
import com.cccis.cccone.app.ui.CCCLifecycleOwner;
import com.cccis.cccone.app.ui.compose.theme.ThemeKt;
import com.cccis.cccone.app.ui.viewControllers.ActivityViewController;
import com.cccis.cccone.constants.EventNames;
import com.cccis.cccone.constants.ScreenNames;
import com.cccis.cccone.views.settings.items.HttpInterceptorSettingItem;
import com.cccis.cccone.views.settings.items.HttpInterceptorSettingItemKt;
import com.cccis.cccone.xrfmobile.services.core.HttpInterceptorConfig;
import com.cccis.framework.core.android.async.CoroutineApplicationScope;
import com.cccis.framework.core.android.security.CheckPermissionResult;
import com.cccis.framework.core.android.security.ICheckPermissionResultHandler;
import com.cccis.framework.ui.android.BaseActivity;
import com.cccis.framework.ui.android.Overlay;
import com.cccis.framework.ui.views.settings.SettingItem;
import com.google.android.gms.analytics.ecommerce.Promotion;
import java.util.Iterator;
import java.util.List;
import java.util.function.Consumer;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: SettingsViewController.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0001B\u001b\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\u0014\u001a\u00020\u0015H\u0014J+\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u00182\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a2\u0006\u0010\u001c\u001a\u00020\u001dH\u0016¢\u0006\u0002\u0010\u001eJ5\u0010\u001f\u001a\u00020\u00152&\u0010 \u001a\"\u0012\u0013\u0012\u00110\"¢\u0006\f\b#\u0012\b\b$\u0012\u0004\b\b(%\u0012\u0004\u0012\u00020\u00150!¢\u0006\u0002\b&H\u0007¢\u0006\u0002\u0010'R\u001e\u0010\b\u001a\u00020\t8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001e\u0010\u000e\u001a\u00020\u000f8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013¨\u0006("}, d2 = {"Lcom/cccis/cccone/views/settings/SettingsViewController;", "Lcom/cccis/cccone/app/ui/viewControllers/ActivityViewController;", "Lcom/cccis/framework/ui/android/BaseActivity;", "Lcom/cccis/cccone/views/settings/SettingsView;", "activity", Promotion.ACTION_VIEW, "<init>", "(Lcom/cccis/framework/ui/android/BaseActivity;Lcom/cccis/cccone/views/settings/SettingsView;)V", "viewModel", "Lcom/cccis/cccone/views/settings/SettingsViewModel;", "getViewModel", "()Lcom/cccis/cccone/views/settings/SettingsViewModel;", "setViewModel", "(Lcom/cccis/cccone/views/settings/SettingsViewModel;)V", "sharedPreferences", "Lcom/cccis/cccone/app/preferences/IRFSharedPreferences;", "getSharedPreferences", "()Lcom/cccis/cccone/app/preferences/IRFSharedPreferences;", "setSharedPreferences", "(Lcom/cccis/cccone/app/preferences/IRFSharedPreferences;)V", "run", "", "onRequestPermissionsResult", "requestCode", "", "permissions", "", "", "grantResults", "", "(I[Ljava/lang/String;[I)V", "showDialog", "contentBuilder", "Lkotlin/Function1;", "Lcom/cccis/framework/ui/android/Overlay;", "Lkotlin/ParameterName;", "name", "overlay", "Landroidx/compose/runtime/Composable;", "(Lkotlin/jvm/functions/Function3;)V", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class SettingsViewController extends ActivityViewController<BaseActivity, SettingsView> {
    public static final int $stable = 8;

    @Inject
    public IRFSharedPreferences sharedPreferences;

    @Inject
    public SettingsViewModel viewModel;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SettingsViewController(BaseActivity baseActivity, SettingsView settingsView) {
        super(baseActivity, settingsView);
        Intrinsics.checkNotNull(settingsView);
    }

    public final SettingsViewModel getViewModel() {
        SettingsViewModel settingsViewModel = this.viewModel;
        if (settingsViewModel != null) {
            return settingsViewModel;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        return null;
    }

    public final void setViewModel(SettingsViewModel settingsViewModel) {
        Intrinsics.checkNotNullParameter(settingsViewModel, "<set-?>");
        this.viewModel = settingsViewModel;
    }

    public final IRFSharedPreferences getSharedPreferences() {
        IRFSharedPreferences iRFSharedPreferences = this.sharedPreferences;
        if (iRFSharedPreferences != null) {
            return iRFSharedPreferences;
        }
        Intrinsics.throwUninitializedPropertyAccessException("sharedPreferences");
        return null;
    }

    public final void setSharedPreferences(IRFSharedPreferences iRFSharedPreferences) {
        Intrinsics.checkNotNullParameter(iRFSharedPreferences, "<set-?>");
        this.sharedPreferences = iRFSharedPreferences;
    }

    @Override // com.cccis.framework.ui.android.ViewController
    protected void run() {
        Object next;
        setTitle(EventNames.Categories.EVENT_CATEGORY_NAME_SETTINGS);
        setScreenName(ScreenNames.SCREEN_NAME_SETTINGS);
        TView tview = this.view;
        Intrinsics.checkNotNull(tview);
        ((SettingsView) tview).setDatasource(getViewModel().items);
        List<SettingItem> items = getViewModel().items;
        Intrinsics.checkNotNullExpressionValue(items, "items");
        Iterator<T> it = items.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!(((SettingItem) next) instanceof HttpInterceptorSettingItem));
        final HttpInterceptorSettingItem httpInterceptorSettingItem = next instanceof HttpInterceptorSettingItem ? (HttpInterceptorSettingItem) next : null;
        if (httpInterceptorSettingItem != null) {
            httpInterceptorSettingItem.setOnChecked(new Function1() { // from class: com.cccis.cccone.views.settings.SettingsViewController$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return SettingsViewController.run$lambda$1$0(httpInterceptorSettingItem, this, ((Boolean) obj).booleanValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit run$lambda$1$0(HttpInterceptorSettingItem httpInterceptorSettingItem, final SettingsViewController settingsViewController, boolean z) {
        if (z && !httpInterceptorSettingItem.isChecked()) {
            settingsViewController.showDialog(ComposableLambdaKt.composableLambdaInstance(114896077, true, new Function3() { // from class: com.cccis.cccone.views.settings.SettingsViewController$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return SettingsViewController.run$lambda$1$0$0(this.f$0, (Overlay) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }));
        } else {
            settingsViewController.getSharedPreferences().setHttpInterceptorConfig(null);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit run$lambda$1$0$0(final SettingsViewController settingsViewController, final Overlay overlay, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(overlay, "overlay");
        ComposerKt.sourceInformation(composer, "CN(overlay)45@2180L159,45@2108L231:SettingsViewController.kt#18y668");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(114896077, i, -1, "com.cccis.cccone.views.settings.SettingsViewController.run.<anonymous>.<anonymous>.<anonymous> (SettingsViewController.kt:45)");
        }
        HttpInterceptorConfig httpInterceptorConfig = settingsViewController.getSharedPreferences().getHttpInterceptorConfig();
        ComposerKt.sourceInformationMarkerStart(composer, -1254016052, "CC(remember):SettingsViewController.kt#9igjgp");
        boolean zChangedInstance = composer.changedInstance(settingsViewController) | composer.changedInstance(overlay);
        Object objRememberedValue = composer.rememberedValue();
        if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
            objRememberedValue = new Function1() { // from class: com.cccis.cccone.views.settings.SettingsViewController$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return SettingsViewController.run$lambda$1$0$0$0$0(this.f$0, overlay, (HttpInterceptorConfig) obj);
                }
            };
            composer.updateRememberedValue(objRememberedValue);
        }
        ComposerKt.sourceInformationMarkerEnd(composer);
        HttpInterceptorSettingItemKt.HttpInterceptorConfigView(httpInterceptorConfig, (Function1) objRememberedValue, composer, 0);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit run$lambda$1$0$0$0$0(SettingsViewController settingsViewController, Overlay overlay, HttpInterceptorConfig config) {
        Intrinsics.checkNotNullParameter(config, "config");
        settingsViewController.getSharedPreferences().setHttpInterceptorConfig(config);
        overlay.hide();
        return Unit.INSTANCE;
    }

    @Override // com.cccis.cccone.app.ui.viewControllers.ActivityViewController
    public void onRequestPermissionsResult(int requestCode, final String[] permissions, final int[] grantResults) {
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        Intrinsics.checkNotNullParameter(grantResults, "grantResults");
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        SettingsViewModel viewModel = getViewModel();
        Intrinsics.checkNotNull(viewModel);
        viewModel.items.forEach(new Consumer() { // from class: com.cccis.cccone.views.settings.SettingsViewController$$ExternalSyntheticLambda3
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                SettingsViewController.onRequestPermissionsResult$lambda$0(permissions, grantResults, (SettingItem) obj);
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    static final void onRequestPermissionsResult$lambda$0(String[] strArr, int[] iArr, SettingItem settingItem) {
        if (settingItem instanceof ICheckPermissionResultHandler) {
            ((ICheckPermissionResultHandler) settingItem).onCheckPermissionResult(CheckPermissionResult.INSTANCE.createInstance(strArr, iArr));
        }
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.settings.SettingsViewController$showDialog$1, reason: invalid class name */
    /* JADX INFO: compiled from: SettingsViewController.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.settings.SettingsViewController$showDialog$1", f = "SettingsViewController.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Function3<Overlay, Composer, Integer, Unit> $contentBuilder;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass1(Function3<? super Overlay, ? super Composer, ? super Integer, Unit> function3, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$contentBuilder = function3;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SettingsViewController.this.new AnonymousClass1(this.$contentBuilder, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            View decorView;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                Activity activity = SettingsViewController.this.activity;
                Intrinsics.checkNotNullExpressionValue(activity, "access$getActivity$p$s-1262032060(...)");
                ComposeView composeView = new ComposeView(activity, null, 0, 6, null);
                final ViewModelStore viewModelStore = new ViewModelStore();
                ViewModelStoreOwner viewModelStoreOwner = new ViewModelStoreOwner() { // from class: com.cccis.cccone.views.settings.SettingsViewController$showDialog$1$viewModelStoreOwner$1
                    @Override // androidx.lifecycle.ViewModelStoreOwner
                    /* JADX INFO: renamed from: getViewModelStore, reason: from getter */
                    public ViewModelStore get$viewModelStore() {
                        return viewModelStore;
                    }
                };
                final Overlay overlay = new Overlay(SettingsViewController.this.activity);
                CCCLifecycleOwner cCCLifecycleOwner = new CCCLifecycleOwner();
                cCCLifecycleOwner.performRestore(null);
                cCCLifecycleOwner.handleLifecycleEvent(Lifecycle.Event.ON_CREATE);
                cCCLifecycleOwner.handleLifecycleEvent(Lifecycle.Event.ON_START);
                ComposeView composeView2 = composeView;
                CCCLifecycleOwner cCCLifecycleOwner2 = cCCLifecycleOwner;
                ViewTreeLifecycleOwner.set(composeView2, cCCLifecycleOwner2);
                ViewModelStoreOwner viewModelStoreOwner2 = viewModelStoreOwner;
                ViewTreeViewModelStoreOwner.set(composeView2, viewModelStoreOwner2);
                CCCLifecycleOwner cCCLifecycleOwner3 = cCCLifecycleOwner;
                ViewTreeSavedStateRegistryOwner.set(composeView2, cCCLifecycleOwner3);
                final Function3<Overlay, Composer, Integer, Unit> function3 = this.$contentBuilder;
                composeView.setContent(ComposableLambdaKt.composableLambdaInstance(258553463, true, new Function2() { // from class: com.cccis.cccone.views.settings.SettingsViewController$showDialog$1$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj2, Object obj3) {
                        return SettingsViewController.AnonymousClass1.invokeSuspend$lambda$0(function3, overlay, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                }));
                overlay.setContentView(composeView2);
                overlay.show();
                Window window = overlay.getWindow();
                if (window != null && (decorView = window.getDecorView()) != null) {
                    ViewTreeLifecycleOwner.set(decorView, cCCLifecycleOwner2);
                    ViewTreeViewModelStoreOwner.set(decorView, viewModelStoreOwner2);
                    ViewTreeSavedStateRegistryOwner.set(decorView, cCCLifecycleOwner3);
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        static final Unit invokeSuspend$lambda$0(final Function3 function3, final Overlay overlay, Composer composer, int i) {
            ComposerKt.sourceInformation(composer, "C92@4066L63,92@4054L75:SettingsViewController.kt#18y668");
            if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
                composer.skipToGroupEnd();
            } else {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(258553463, i, -1, "com.cccis.cccone.views.settings.SettingsViewController.showDialog.<anonymous>.<anonymous> (SettingsViewController.kt:92)");
                }
                ThemeKt.CCCOneTheme(false, ComposableLambdaKt.rememberComposableLambda(-45319907, true, new Function2() { // from class: com.cccis.cccone.views.settings.SettingsViewController$showDialog$1$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return SettingsViewController.AnonymousClass1.invokeSuspend$lambda$0$0(function3, overlay, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, composer, 54), composer, 48, 1);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$0$0(Function3 function3, Overlay overlay, Composer composer, int i) {
            ComposerKt.sourceInformation(composer, "C93@4088L23:SettingsViewController.kt#18y668");
            if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
                composer.skipToGroupEnd();
            } else {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-45319907, i, -1, "com.cccis.cccone.views.settings.SettingsViewController.showDialog.<anonymous>.<anonymous>.<anonymous> (SettingsViewController.kt:93)");
                }
                function3.invoke(overlay, composer, 0);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
            return Unit.INSTANCE;
        }
    }

    public final void showDialog(Function3<? super Overlay, ? super Composer, ? super Integer, Unit> contentBuilder) {
        Intrinsics.checkNotNullParameter(contentBuilder, "contentBuilder");
        BuildersKt__Builders_commonKt.launch$default(CoroutineApplicationScope.INSTANCE.getUiThreadScope(), null, null, new AnonymousClass1(contentBuilder, null), 3, null);
    }
}
