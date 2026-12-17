package com.cccis.cccone.views.workFile;

import com.cccis.cccone.app.AppViewModel;
import com.cccis.cccone.p002domainobjects.WorkFile;
import com.cccis.cccone.p002domainobjects.workfile.IWorkfileRepository;
import com.cccis.cccone.services.workfile.IMruWorkfilesService;
import com.cccis.cccone.services.workfile.WorkfileMetaData;
import com.cccis.framework.ui.android.ActivityUINavigator;
import com.squareup.otto.Bus;
import javax.inject.Inject;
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
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt__JobKt;

/* JADX INFO: compiled from: WorkfileLauncher.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B1\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\u0016\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020$H\u0096@¢\u0006\u0002\u0010%R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\u0019\u001a\u00020\u001a¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0014\u0010\u001d\u001a\u00020\u001eX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 ¨\u0006&"}, d2 = {"Lcom/cccis/cccone/views/workFile/WorkfileLauncher;", "Lcom/cccis/cccone/views/workFile/IWorkfileLauncher;", "Lkotlinx/coroutines/CoroutineScope;", "uiNavigator", "Lcom/cccis/framework/ui/android/ActivityUINavigator;", "eventBus", "Lcom/squareup/otto/Bus;", "mruWorkfilesService", "Lcom/cccis/cccone/services/workfile/IMruWorkfilesService;", "workfileRepository", "Lcom/cccis/cccone/domainobjects/workfile/IWorkfileRepository;", "appViewModel", "Lcom/cccis/cccone/app/AppViewModel;", "<init>", "(Lcom/cccis/framework/ui/android/ActivityUINavigator;Lcom/squareup/otto/Bus;Lcom/cccis/cccone/services/workfile/IMruWorkfilesService;Lcom/cccis/cccone/domainobjects/workfile/IWorkfileRepository;Lcom/cccis/cccone/app/AppViewModel;)V", "getUiNavigator", "()Lcom/cccis/framework/ui/android/ActivityUINavigator;", "getEventBus", "()Lcom/squareup/otto/Bus;", "getMruWorkfilesService", "()Lcom/cccis/cccone/services/workfile/IMruWorkfilesService;", "getWorkfileRepository", "()Lcom/cccis/cccone/domainobjects/workfile/IWorkfileRepository;", "getAppViewModel", "()Lcom/cccis/cccone/app/AppViewModel;", "hidePII", "", "getHidePII", "()Z", "coroutineContext", "Lkotlin/coroutines/CoroutineContext;", "getCoroutineContext", "()Lkotlin/coroutines/CoroutineContext;", "launchWorkfileAsync", "", "workfile", "Lcom/cccis/cccone/domainobjects/WorkFile;", "(Lcom/cccis/cccone/domainobjects/WorkFile;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class WorkfileLauncher implements IWorkfileLauncher, CoroutineScope {
    public static final int $stable = 8;
    private final AppViewModel appViewModel;
    private final CoroutineContext coroutineContext;
    private final Bus eventBus;
    private final boolean hidePII;
    private final IMruWorkfilesService mruWorkfilesService;
    private final ActivityUINavigator uiNavigator;
    private final IWorkfileRepository workfileRepository;

    @Inject
    public WorkfileLauncher(ActivityUINavigator uiNavigator, Bus eventBus, IMruWorkfilesService mruWorkfilesService, IWorkfileRepository workfileRepository, AppViewModel appViewModel) {
        Intrinsics.checkNotNullParameter(uiNavigator, "uiNavigator");
        Intrinsics.checkNotNullParameter(eventBus, "eventBus");
        Intrinsics.checkNotNullParameter(mruWorkfilesService, "mruWorkfilesService");
        Intrinsics.checkNotNullParameter(workfileRepository, "workfileRepository");
        Intrinsics.checkNotNullParameter(appViewModel, "appViewModel");
        this.uiNavigator = uiNavigator;
        this.eventBus = eventBus;
        this.mruWorkfilesService = mruWorkfilesService;
        this.workfileRepository = workfileRepository;
        this.appViewModel = appViewModel;
        this.hidePII = appViewModel.isUserTechnician();
        this.coroutineContext = JobKt__JobKt.Job$default((Job) null, 1, (Object) null).plus(Dispatchers.getMain());
    }

    public final ActivityUINavigator getUiNavigator() {
        return this.uiNavigator;
    }

    public final Bus getEventBus() {
        return this.eventBus;
    }

    public final IMruWorkfilesService getMruWorkfilesService() {
        return this.mruWorkfilesService;
    }

    public final IWorkfileRepository getWorkfileRepository() {
        return this.workfileRepository;
    }

    public final AppViewModel getAppViewModel() {
        return this.appViewModel;
    }

    public final boolean getHidePII() {
        return this.hidePII;
    }

    @Override // kotlinx.coroutines.CoroutineScope
    public CoroutineContext getCoroutineContext() {
        return this.coroutineContext;
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.workFile.WorkfileLauncher$launchWorkfileAsync$2, reason: invalid class name */
    /* JADX INFO: compiled from: WorkfileLauncher.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.workFile.WorkfileLauncher$launchWorkfileAsync$2", f = "WorkfileLauncher.kt", i = {}, l = {33, 47}, m = "invokeSuspend", n = {}, nl = {34, 51}, s = {}, v = 2)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ WorkFile $workfile;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(WorkFile workFile, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$workfile = workFile;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return WorkfileLauncher.this.new AnonymousClass2(this.$workfile, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:15:0x0035, code lost:
        
            if (r8.this$0.getWorkfileRepository().addWorkfileToBothCaches(r8.$workfile, r8) == r0) goto L20;
         */
        /* JADX WARN: Code restructure failed: missing block: B:19:0x00cb, code lost:
        
            if (kotlinx.coroutines.BuildersKt.withContext(kotlinx.coroutines.Dispatchers.getDefault(), new com.cccis.cccone.views.workFile.WorkfileLauncher.AnonymousClass2.C01252(r8.this$0, r8.$workfile, null), r8) == r0) goto L20;
         */
        /* JADX WARN: Code restructure failed: missing block: B:20:0x00cd, code lost:
        
            return r0;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r9) {
            /*
                Method dump skipped, instruction units count: 223
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.cccis.cccone.views.workFile.WorkfileLauncher.AnonymousClass2.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        /* JADX INFO: renamed from: com.cccis.cccone.views.workFile.WorkfileLauncher$launchWorkfileAsync$2$2, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: WorkfileLauncher.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
        @DebugMetadata(c = "com.cccis.cccone.views.workFile.WorkfileLauncher$launchWorkfileAsync$2$2", f = "WorkfileLauncher.kt", i = {}, l = {48}, m = "invokeSuspend", n = {}, nl = {49}, s = {}, v = 2)
        static final class C01252 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ WorkFile $workfile;
            int label;
            final /* synthetic */ WorkfileLauncher this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C01252(WorkfileLauncher workfileLauncher, WorkFile workFile, Continuation<? super C01252> continuation) {
                super(2, continuation);
                this.this$0 = workfileLauncher;
                this.$workfile = workFile;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C01252(this.this$0, this.$workfile, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((C01252) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    this.label = 1;
                    if (this.this$0.getMruWorkfilesService().saveAsync(String.valueOf(this.$workfile.id), new WorkfileMetaData(this.$workfile, this.this$0.getHidePII()), this) == coroutine_suspended) {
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
    }

    @Override // com.cccis.cccone.views.workFile.IWorkfileLauncher
    public Object launchWorkfileAsync(WorkFile workFile, Continuation<? super Unit> continuation) {
        Object objWithContext = BuildersKt.withContext(Dispatchers.getMain(), new AnonymousClass2(workFile, null), continuation);
        return objWithContext == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }
}
