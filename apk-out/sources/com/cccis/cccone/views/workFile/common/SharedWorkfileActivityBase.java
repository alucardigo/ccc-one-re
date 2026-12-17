package com.cccis.cccone.views.workFile.common;

import android.app.Application;
import com.cccis.cccone.app.CCCOneApplication;
import com.cccis.cccone.p002domainobjects.WorkFile;
import com.cccis.cccone.rfmobilex.workfile.CreateWorkfileModuleKt;
import com.cccis.cccone.rfmobilex.workfilecommon.SharedWorkfileModel;
import com.cccis.cccone.rfmobilex.workfilecommon.SharedWorkfileViewModel;
import com.cccis.cccone.views.workFile.WorkfileComponentFactory;
import com.cccis.cccone.views.workFile.photoCapture.WorkfileCameraComponent;
import com.cccis.cccone.xrfmobile.common.SharedAppViewModel;
import com.cccis.cccone.xrfmobile.core.tracing.TracerKt;
import com.cccis.framework.core.common.dependencyInjection.IDaggerComponent;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.Deferred;
import org.koin.core.context.DefaultContextExtKt;
import org.koin.core.module.Module;

/* JADX INFO: compiled from: SharedWorkfileActivityBase.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0017\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0084@¢\u0006\u0002\u0010\bJ\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0002¨\u0006\r"}, d2 = {"Lcom/cccis/cccone/views/workFile/common/SharedWorkfileActivityBase;", "Lcom/cccis/cccone/views/workFile/common/WorkfileActivityBase;", "<init>", "()V", "resolveSharedWorkfileViewModelWithFallback", "Lcom/cccis/cccone/rfmobilex/workfilecommon/SharedWorkfileViewModel;", "traceOwner", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "ensureFallbackWorkfileModuleLoaded", "", "sharedModel", "Lcom/cccis/cccone/rfmobilex/workfilecommon/SharedWorkfileModel;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public class SharedWorkfileActivityBase extends WorkfileActivityBase {
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.cccis.cccone.views.workFile.common.SharedWorkfileActivityBase$resolveSharedWorkfileViewModelWithFallback$1, reason: invalid class name */
    /* JADX INFO: compiled from: SharedWorkfileActivityBase.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.workFile.common.SharedWorkfileActivityBase", f = "SharedWorkfileActivityBase.kt", i = {0}, l = {18}, m = "resolveSharedWorkfileViewModelWithFallback", n = {"traceOwner"}, nl = {19}, s = {"L$0"}, v = 2)
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SharedWorkfileActivityBase.this.resolveSharedWorkfileViewModelWithFallback(null, this);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final Object resolveSharedWorkfileViewModelWithFallback(String str, Continuation<? super SharedWorkfileViewModel> continuation) {
        AnonymousClass1 anonymousClass1;
        String str2;
        Object objM12054constructorimpl;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label -= Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object obj = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass1.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Application application = getApplication();
            Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.cccis.cccone.app.CCCOneApplication");
            Deferred<Unit> authenticatedModulesReady = ((CCCOneApplication) application).getAuthenticatedModulesReady();
            anonymousClass1.L$0 = str;
            anonymousClass1.label = 1;
            if (authenticatedModulesReady.await(anonymousClass1) == coroutine_suspended) {
                return coroutine_suspended;
            }
            str2 = str;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str2 = (String) anonymousClass1.L$0;
            ResultKt.throwOnFailure(obj);
        }
        SharedWorkfileViewModel sharedWorkfileViewModel = (SharedWorkfileViewModel) getKoin().getScopeRegistry().getRootScope().getOrNull(Reflection.getOrCreateKotlinClass(SharedWorkfileViewModel.class), null, null);
        if (sharedWorkfileViewModel != null) {
            return sharedWorkfileViewModel;
        }
        WorkFile workfile = getWorkfile();
        SharedAppViewModel sharedAppViewModel = (SharedAppViewModel) getKoin().getScopeRegistry().getRootScope().getOrNull(Reflection.getOrCreateKotlinClass(SharedAppViewModel.class), null, null);
        if (workfile == null || sharedAppViewModel == null) {
            TracerKt.getTracerX().traceError(str2 + "#resolveSharedWorkfileViewModelWithFallback", new IllegalStateException("Missing SharedWorkfileViewModel binding and fallback workfile=" + (workfile != null) + ", appViewModel=" + (sharedAppViewModel != null)));
            return null;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            SharedWorkfileActivityBase sharedWorkfileActivityBase = this;
            ensureFallbackWorkfileModuleLoaded(SharedWorkfileModelBuilderKt.buildSharedWorkfileModel$default(workfile, sharedAppViewModel.getIsTech(), null, false, null, null, null, null, null, null, null, null, false, false, 16380, null));
            objM12054constructorimpl = Result.m12054constructorimpl((SharedWorkfileViewModel) getKoin().getScopeRegistry().getRootScope().get(Reflection.getOrCreateKotlinClass(SharedWorkfileViewModel.class), null, null));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM12054constructorimpl = Result.m12054constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM12057exceptionOrNullimpl = Result.m12057exceptionOrNullimpl(objM12054constructorimpl);
        if (thM12057exceptionOrNullimpl == null) {
            return objM12054constructorimpl;
        }
        TracerKt.getTracerX().traceError(str2 + "#resolveSharedWorkfileViewModelWithFallback", new IllegalStateException("Failed to rebuild SharedWorkfileViewModel from fallback repository workfile", thM12057exceptionOrNullimpl));
        return null;
    }

    private final void ensureFallbackWorkfileModuleLoaded(SharedWorkfileModel sharedModel) {
        IDaggerComponent daggerComponent = getDaggerComponent();
        WorkfileCameraComponent workfileCameraComponent = daggerComponent instanceof WorkfileCameraComponent ? (WorkfileCameraComponent) daggerComponent : null;
        if (workfileCameraComponent == null) {
            throw new IllegalStateException("Missing WorkfileCameraComponent while loading fallback Workfile Koin module");
        }
        Module moduleCreateWorkfileModule = CreateWorkfileModuleKt.createWorkfileModule(new WorkfileComponentFactory(workfileCameraComponent.estimatingService(), workfileCameraComponent.photoProcessor(), workfileCameraComponent.photoUploader()), sharedModel);
        DefaultContextExtKt.loadKoinModules(moduleCreateWorkfileModule);
        WorkfileKoinFallbackModuleStore.INSTANCE.register(moduleCreateWorkfileModule);
    }
}
