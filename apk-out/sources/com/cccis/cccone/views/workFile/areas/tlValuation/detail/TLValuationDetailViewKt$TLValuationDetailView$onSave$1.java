package com.cccis.cccone.views.workFile.areas.tlValuation.detail;

import android.content.Context;
import androidx.compose.runtime.MutableState;
import androidx.lifecycle.ViewModelKt;
import androidx.navigation.NavHostController;
import com.cccis.cccone.app.ui.views.alerts.loading.LoadingViewController;
import com.cccis.cccone.rfmobilex.tlvaluation.viewModel.detail.TLValuationDetailViewModel;
import com.cccis.framework.ui.android.ApplicationDialog;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: TLValuationDetailView.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.cccis.cccone.views.workFile.areas.tlValuation.detail.TLValuationDetailViewKt$TLValuationDetailView$onSave$1", f = "TLValuationDetailView.kt", i = {1, 2, 3, 4, 5, 6, 7}, l = {102, 107, 108, 115, 120, 129, 153, 156}, m = "invokeSuspend", n = {"saved", "saved", "saved", "<unused var>", "validationEx", "ex", "ex"}, nl = {106, 108, 110, 118, 122, 133, 156, 161}, s = {"Z$0", "Z$0", "Z$0", "L$0", "L$0", "L$0", "L$0"}, v = 2)
final class TLValuationDetailViewKt$TLValuationDetailView$onSave$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ ApplicationDialog $appDialog;
    final /* synthetic */ Context $context;
    final /* synthetic */ MutableState<Boolean> $isNavigating;
    final /* synthetic */ NavHostController $navController;
    final /* synthetic */ LoadingViewController $savingLoadingView;
    final /* synthetic */ TLValuationDetailViewModel $viewModel;
    Object L$0;
    boolean Z$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    TLValuationDetailViewKt$TLValuationDetailView$onSave$1(TLValuationDetailViewModel tLValuationDetailViewModel, LoadingViewController loadingViewController, MutableState<Boolean> mutableState, NavHostController navHostController, Context context, ApplicationDialog applicationDialog, Continuation<? super TLValuationDetailViewKt$TLValuationDetailView$onSave$1> continuation) {
        super(2, continuation);
        this.$viewModel = tLValuationDetailViewModel;
        this.$savingLoadingView = loadingViewController;
        this.$isNavigating = mutableState;
        this.$navController = navHostController;
        this.$context = context;
        this.$appDialog = applicationDialog;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TLValuationDetailViewKt$TLValuationDetailView$onSave$1(this.$viewModel, this.$savingLoadingView, this.$isNavigating, this.$navController, this.$context, this.$appDialog, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((TLValuationDetailViewKt$TLValuationDetailView$onSave$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0075 A[Catch: Exception -> 0x0048, ValidationException -> 0x004b, CancellationException -> 0x004f, TryCatch #2 {ValidationException -> 0x004b, CancellationException -> 0x004f, Exception -> 0x0048, blocks: (B:10:0x0035, B:11:0x003a, B:35:0x0099, B:14:0x0040, B:32:0x0087, B:15:0x0044, B:27:0x006d, B:29:0x0075, B:36:0x00a2, B:24:0x0056), top: B:62:0x0006 }] */
    /* JADX WARN: Code duplicated, block: B:31:0x0085  */
    /* JADX WARN: Code duplicated, block: B:32:0x0087 A[Catch: Exception -> 0x0048, ValidationException -> 0x004b, CancellationException -> 0x004f, PHI: r0
  0x0087: PHI (r0v16 boolean) = (r0v14 boolean), (r0v18 boolean) binds: [B:30:0x0083, B:14:0x0040] A[DONT_GENERATE, DONT_INLINE], TryCatch #2 {ValidationException -> 0x004b, CancellationException -> 0x004f, Exception -> 0x0048, blocks: (B:10:0x0035, B:11:0x003a, B:35:0x0099, B:14:0x0040, B:32:0x0087, B:15:0x0044, B:27:0x006d, B:29:0x0075, B:36:0x00a2, B:24:0x0056), top: B:62:0x0006 }] */
    /* JADX WARN: Code duplicated, block: B:34:0x0097  */
    /* JADX WARN: Code duplicated, block: B:36:0x00a2 A[Catch: Exception -> 0x0048, ValidationException -> 0x004b, CancellationException -> 0x004f, TRY_LEAVE, TryCatch #2 {ValidationException -> 0x004b, CancellationException -> 0x004f, Exception -> 0x0048, blocks: (B:10:0x0035, B:11:0x003a, B:35:0x0099, B:14:0x0040, B:32:0x0087, B:15:0x0044, B:27:0x006d, B:29:0x0075, B:36:0x00a2, B:24:0x0056), top: B:62:0x0006 }] */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00b0, code lost:
    
        if (r9.$savingLoadingView.hideAsync(r9) == r1) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00ef, code lost:
    
        if (com.cccis.cccone.app.ui.ApplicationDialog_AsyncKt.displayErrorAsync$default(r9.$appDialog, com.cccis.cccone.xrfmobile.app.error.KMPErrorFactory.INSTANCE.createError(r0), "Unable to save TL Valuation Details", null, r9, 4, null) == r1) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x012a, code lost:
    
        if (r9.$savingLoadingView.hideAsync(r9) == r1) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x0161, code lost:
    
        if (r9.$savingLoadingView.hideAsync(r9) == r1) goto L58;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r10) {
        /*
            Method dump skipped, instruction units count: 394
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.cccis.cccone.views.workFile.areas.tlValuation.detail.TLValuationDetailViewKt$TLValuationDetailView$onSave$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    static final Unit invokeSuspend$lambda$0(LoadingViewController loadingViewController) {
        loadingViewController.show();
        return Unit.INSTANCE;
    }

    static final Unit invokeSuspend$lambda$1(TLValuationDetailViewModel tLValuationDetailViewModel, MutableState mutableState, NavHostController navHostController, ApplicationDialog applicationDialog) {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(tLValuationDetailViewModel), null, null, new TLValuationDetailViewKt$TLValuationDetailView$onSave$1$2$1(tLValuationDetailViewModel, mutableState, navHostController, applicationDialog, null), 3, null);
        return Unit.INSTANCE;
    }

    static final Unit invokeSuspend$lambda$2(TLValuationDetailViewModel tLValuationDetailViewModel, LoadingViewController loadingViewController, MutableState mutableState, NavHostController navHostController, Context context, ApplicationDialog applicationDialog) {
        TLValuationDetailViewKt.TLValuationDetailView$onSave(tLValuationDetailViewModel, loadingViewController, mutableState, navHostController, context, applicationDialog);
        return Unit.INSTANCE;
    }

    static final Unit invokeSuspend$lambda$3(TLValuationDetailViewModel tLValuationDetailViewModel, MutableState mutableState, NavHostController navHostController, ApplicationDialog applicationDialog) {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(tLValuationDetailViewModel), null, null, new TLValuationDetailViewKt$TLValuationDetailView$onSave$1$4$1(tLValuationDetailViewModel, mutableState, navHostController, applicationDialog, null), 3, null);
        return Unit.INSTANCE;
    }
}
