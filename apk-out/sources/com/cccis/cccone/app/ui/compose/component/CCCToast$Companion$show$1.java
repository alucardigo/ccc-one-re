package com.cccis.cccone.app.ui.compose.component;

import android.content.Context;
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
import com.cccis.framework.ui.android.Overlay;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;

/* JADX INFO: compiled from: CCCToast.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.cccis.cccone.app.ui.compose.component.CCCToast$Companion$show$1", f = "CCCToast.kt", i = {0, 0, 0, 0, 0}, l = {83}, m = "invokeSuspend", n = {"composeView", "viewModelStore", "viewModelStoreOwner", "lifecycleOwner", "overlay"}, nl = {85}, s = {"L$0", "L$1", "L$2", "L$3", "L$4"}, v = 2)
final class CCCToast$Companion$show$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ long $backgroundColor;
    final /* synthetic */ Context $context;
    final /* synthetic */ long $durationMs;
    final /* synthetic */ String $message;
    final /* synthetic */ long $textColor;
    final /* synthetic */ String $title;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    CCCToast$Companion$show$1(Context context, long j, String str, String str2, long j2, long j3, Continuation<? super CCCToast$Companion$show$1> continuation) {
        super(2, continuation);
        this.$context = context;
        this.$durationMs = j;
        this.$title = str;
        this.$message = str2;
        this.$textColor = j2;
        this.$backgroundColor = j3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CCCToast$Companion$show$1(this.$context, this.$durationMs, this.$title, this.$message, this.$textColor, this.$backgroundColor, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((CCCToast$Companion$show$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Overlay overlay;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            ComposeView composeView = new ComposeView(this.$context, null, 0, 6, null);
            final String str = this.$title;
            final String str2 = this.$message;
            final long j = this.$textColor;
            final long j2 = this.$backgroundColor;
            composeView.setContent(ComposableLambdaKt.composableLambdaInstance(329269491, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.CCCToast$Companion$show$1$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return CCCToast$Companion$show$1.invokeSuspend$lambda$0(str, str2, j, j2, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }));
            final ViewModelStore viewModelStore = new ViewModelStore();
            ViewModelStoreOwner viewModelStoreOwner = new ViewModelStoreOwner() { // from class: com.cccis.cccone.app.ui.compose.component.CCCToast$Companion$show$1$viewModelStoreOwner$1
                @Override // androidx.lifecycle.ViewModelStoreOwner
                /* JADX INFO: renamed from: getViewModelStore, reason: from getter */
                public ViewModelStore get$viewModelStore() {
                    return viewModelStore;
                }
            };
            ToastLifecycleOwner toastLifecycleOwner = new ToastLifecycleOwner();
            toastLifecycleOwner.performRestore(null);
            toastLifecycleOwner.handleLifecycleEvent(Lifecycle.Event.ON_CREATE);
            ComposeView composeView2 = composeView;
            ViewTreeLifecycleOwner.set(composeView2, toastLifecycleOwner);
            ViewTreeViewModelStoreOwner.set(composeView2, viewModelStoreOwner);
            ViewTreeSavedStateRegistryOwner.set(composeView2, toastLifecycleOwner);
            Overlay overlay2 = new Overlay(this.$context);
            Window window = overlay2.getWindow();
            if (window != null) {
                window.setDimAmount(0.0f);
            }
            overlay2.setTapToDismiss(true);
            overlay2.setEntranceAnimation(0);
            overlay2.setExitAnimation(0);
            overlay2.setContentView(composeView2);
            overlay2.show();
            this.L$0 = SpillingKt.nullOutSpilledVariable(composeView);
            this.L$1 = SpillingKt.nullOutSpilledVariable(viewModelStore);
            this.L$2 = SpillingKt.nullOutSpilledVariable(viewModelStoreOwner);
            this.L$3 = SpillingKt.nullOutSpilledVariable(toastLifecycleOwner);
            this.L$4 = overlay2;
            this.label = 1;
            if (DelayKt.delay(this.$durationMs, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            overlay = overlay2;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            overlay = (Overlay) this.L$4;
            ResultKt.throwOnFailure(obj);
        }
        overlay.dismiss();
        return Unit.INSTANCE;
    }

    static final Unit invokeSuspend$lambda$0(String str, String str2, long j, long j2, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C57@2424L101:CCCToast.kt#odpykx");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(329269491, i, -1, "com.cccis.cccone.app.ui.compose.component.CCCToast.Companion.show.<anonymous>.<anonymous> (CCCToast.kt:57)");
            }
            CCCToastKt.m10672ToastVieweaDK9VM(str, str2, j, j2, composer, 0, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }
}
