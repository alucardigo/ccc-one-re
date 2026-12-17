package com.cccis.cccone.app.camera.fusionai;

import io.ktor.http.ContentType;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;

/* JADX INFO: compiled from: FusionAIDataDetectorFrameProcessor.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005JJ\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\b2\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\n0\u000f2\"\u0010\u0010\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0011H\u0086@¢\u0006\u0002\u0010\u0013JG\u0010\u0014\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\b2\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\n0\u000f2\"\u0010\u0010\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0011¢\u0006\u0002\u0010\u0015J@\u0010\u0016\u001a\u00020\f2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\n0\u000f2\"\u0010\u0010\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0011H\u0082@¢\u0006\u0002\u0010\u0017R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/cccis/cccone/app/camera/fusionai/FusionAIDataDetectorFrameProcessor;", "", "scope", "Lkotlinx/coroutines/CoroutineScope;", "<init>", "(Lkotlinx/coroutines/CoroutineScope;)V", "lock", "pendingFrame", "", "isProcessing", "", "onSubmit", "", ContentType.Image.TYPE, "isActive", "Lkotlin/Function0;", "process", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "([BLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "submit", "([BLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;)V", "drain", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class FusionAIDataDetectorFrameProcessor {
    public static final int $stable = 8;
    private boolean isProcessing;
    private final Object lock;
    private byte[] pendingFrame;
    private final CoroutineScope scope;

    /* JADX INFO: renamed from: com.cccis.cccone.app.camera.fusionai.FusionAIDataDetectorFrameProcessor$drain$1, reason: invalid class name */
    /* JADX INFO: compiled from: FusionAIDataDetectorFrameProcessor.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.app.camera.fusionai.FusionAIDataDetectorFrameProcessor", f = "FusionAIDataDetectorFrameProcessor.kt", i = {0, 0, 0}, l = {58}, m = "drain", n = {"isActive", "process", ContentType.Image.TYPE}, nl = {60}, s = {"L$0", "L$1", "L$2"}, v = 2)
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return FusionAIDataDetectorFrameProcessor.this.drain(null, null, this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public FusionAIDataDetectorFrameProcessor() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    static final boolean onSubmit$lambda$0() {
        return true;
    }

    static final boolean submit$lambda$0() {
        return true;
    }

    public FusionAIDataDetectorFrameProcessor(CoroutineScope scope) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        this.scope = scope;
        this.lock = new Object();
    }

    public /* synthetic */ FusionAIDataDetectorFrameProcessor(CoroutineScope coroutineScope, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? CoroutineScopeKt.CoroutineScope(Dispatchers.getDefault().plus(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null))) : coroutineScope);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Object onSubmit$default(FusionAIDataDetectorFrameProcessor fusionAIDataDetectorFrameProcessor, byte[] bArr, Function0 function0, Function2 function2, Continuation continuation, int i, Object obj) {
        if ((i & 2) != 0) {
            function0 = new Function0() { // from class: com.cccis.cccone.app.camera.fusionai.FusionAIDataDetectorFrameProcessor$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return Boolean.valueOf(FusionAIDataDetectorFrameProcessor.onSubmit$lambda$0());
                }
            };
        }
        return fusionAIDataDetectorFrameProcessor.onSubmit(bArr, function0, function2, continuation);
    }

    public final Object onSubmit(byte[] bArr, Function0<Boolean> function0, Function2<? super byte[], ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super Unit> continuation) throws Throwable {
        synchronized (this.lock) {
            this.pendingFrame = bArr;
            if (this.isProcessing) {
                return Unit.INSTANCE;
            }
            this.isProcessing = true;
            Unit unit = Unit.INSTANCE;
            Object objDrain = drain(function0, function2, continuation);
            return objDrain == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDrain : Unit.INSTANCE;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void submit$default(FusionAIDataDetectorFrameProcessor fusionAIDataDetectorFrameProcessor, byte[] bArr, Function0 function0, Function2 function2, int i, Object obj) {
        if ((i & 2) != 0) {
            function0 = new Function0() { // from class: com.cccis.cccone.app.camera.fusionai.FusionAIDataDetectorFrameProcessor$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return Boolean.valueOf(FusionAIDataDetectorFrameProcessor.submit$lambda$0());
                }
            };
        }
        fusionAIDataDetectorFrameProcessor.submit(bArr, function0, function2);
    }

    /* JADX INFO: renamed from: com.cccis.cccone.app.camera.fusionai.FusionAIDataDetectorFrameProcessor$submit$2, reason: invalid class name */
    /* JADX INFO: compiled from: FusionAIDataDetectorFrameProcessor.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.app.camera.fusionai.FusionAIDataDetectorFrameProcessor$submit$2", f = "FusionAIDataDetectorFrameProcessor.kt", i = {}, l = {38}, m = "invokeSuspend", n = {}, nl = {39}, s = {}, v = 2)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ byte[] $image;
        final /* synthetic */ Function0<Boolean> $isActive;
        final /* synthetic */ Function2<byte[], Continuation<? super Unit>, Object> $process;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass2(byte[] bArr, Function0<Boolean> function0, Function2<? super byte[], ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$image = bArr;
            this.$isActive = function0;
            this.$process = function2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return FusionAIDataDetectorFrameProcessor.this.new AnonymousClass2(this.$image, this.$isActive, this.$process, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$ArrayArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (FusionAIDataDetectorFrameProcessor.this.onSubmit(this.$image, this.$isActive, this.$process, this) == coroutine_suspended) {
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

    public final void submit(byte[] image, Function0<Boolean> isActive, Function2<? super byte[], ? super Continuation<? super Unit>, ? extends Object> process) {
        Intrinsics.checkNotNullParameter(image, "image");
        Intrinsics.checkNotNullParameter(isActive, "isActive");
        Intrinsics.checkNotNullParameter(process, "process");
        BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new AnonymousClass2(image, isActive, process, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:23:0x004e A[Catch: all -> 0x00b2, TRY_LEAVE, TryCatch #0 {, blocks: (B:21:0x004a, B:23:0x004e, B:27:0x0058), top: B:72:0x004a }] */
    /* JADX WARN: Code duplicated, block: B:26:0x0057  */
    /* JADX WARN: Code duplicated, block: B:31:0x0067 A[Catch: all -> 0x0097, TRY_LEAVE, TryCatch #2 {all -> 0x0097, blocks: (B:29:0x005b, B:31:0x0067), top: B:76:0x005b }] */
    /* JADX WARN: Code duplicated, block: B:33:0x0079 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:34:0x007a  */
    /* JADX WARN: Code duplicated, block: B:36:0x0080 A[PHI: r8 r9
  0x0080: PHI (r8v6 kotlin.jvm.functions.Function0<java.lang.Boolean>) = (r8v2 kotlin.jvm.functions.Function0<java.lang.Boolean>), (r8v8 kotlin.jvm.functions.Function0<java.lang.Boolean>) binds: [B:30:0x0065, B:35:0x007d] A[DONT_GENERATE, DONT_INLINE]
  0x0080: PHI (r9v4 kotlin.jvm.functions.Function2<? super byte[], ? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object>) = 
  (r9v2 kotlin.jvm.functions.Function2<? super byte[], ? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object>)
  (r9v6 kotlin.jvm.functions.Function2<? super byte[], ? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object>)
 binds: [B:30:0x0065, B:35:0x007d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:40:0x0087  */
    /* JADX WARN: Code duplicated, block: B:41:0x0089  */
    /* JADX WARN: Code duplicated, block: B:43:0x008c A[Catch: all -> 0x0094, TRY_LEAVE, TryCatch #1 {, blocks: (B:38:0x0083, B:43:0x008c), top: B:74:0x0083 }] */
    /* JADX WARN: Code duplicated, block: B:46:0x0091  */
    /* JADX WARN: Code duplicated, block: B:72:0x004a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:74:0x0083 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:30:0x0065 -> B:36:0x0080). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:34:0x007a -> B:35:0x007d). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:63:0x00ab -> B:19:0x0047). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object drain(kotlin.jvm.functions.Function0<java.lang.Boolean> r8, kotlin.jvm.functions.Function2<? super byte[], ? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object> r9, kotlin.coroutines.Continuation<? super kotlin.Unit> r10) throws java.lang.Throwable {
        /*
            r7 = this;
            boolean r0 = r10 instanceof com.cccis.cccone.app.camera.fusionai.FusionAIDataDetectorFrameProcessor.AnonymousClass1
            if (r0 == 0) goto L14
            r0 = r10
            com.cccis.cccone.app.camera.fusionai.FusionAIDataDetectorFrameProcessor$drain$1 r0 = (com.cccis.cccone.app.camera.fusionai.FusionAIDataDetectorFrameProcessor.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r10 = r0.label
            int r10 = r10 - r2
            r0.label = r10
            goto L19
        L14:
            com.cccis.cccone.app.camera.fusionai.FusionAIDataDetectorFrameProcessor$drain$1 r0 = new com.cccis.cccone.app.camera.fusionai.FusionAIDataDetectorFrameProcessor$drain$1
            r0.<init>(r10)
        L19:
            java.lang.Object r10 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L44
            if (r2 != r3) goto L3c
            java.lang.Object r8 = r0.L$2
            byte[] r8 = (byte[]) r8
            java.lang.Object r8 = r0.L$1
            kotlin.jvm.functions.Function2 r8 = (kotlin.jvm.functions.Function2) r8
            java.lang.Object r9 = r0.L$0
            kotlin.jvm.functions.Function0 r9 = (kotlin.jvm.functions.Function0) r9
            kotlin.ResultKt.throwOnFailure(r10)     // Catch: java.lang.Throwable -> L37
            goto L7d
        L37:
            r10 = move-exception
            r6 = r9
            r9 = r8
            r8 = r6
            goto L98
        L3c:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L44:
            kotlin.ResultKt.throwOnFailure(r10)
        L47:
            java.lang.Object r10 = r7.lock
            monitor-enter(r10)
            byte[] r2 = r7.pendingFrame     // Catch: java.lang.Throwable -> Lb2
            if (r2 != 0) goto L57
            r8 = r7
            com.cccis.cccone.app.camera.fusionai.FusionAIDataDetectorFrameProcessor r8 = (com.cccis.cccone.app.camera.fusionai.FusionAIDataDetectorFrameProcessor) r8     // Catch: java.lang.Throwable -> Lb2
            r7.isProcessing = r4     // Catch: java.lang.Throwable -> Lb2
            kotlin.Unit r7 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> Lb2
            monitor-exit(r10)
            return r7
        L57:
            r5 = 0
            r7.pendingFrame = r5     // Catch: java.lang.Throwable -> Lb2
            monitor-exit(r10)
            java.lang.Object r10 = r8.invoke()     // Catch: java.lang.Throwable -> L97
            java.lang.Boolean r10 = (java.lang.Boolean) r10     // Catch: java.lang.Throwable -> L97
            boolean r10 = r10.booleanValue()     // Catch: java.lang.Throwable -> L97
            if (r10 == 0) goto L80
            r0.L$0 = r8     // Catch: java.lang.Throwable -> L97
            r0.L$1 = r9     // Catch: java.lang.Throwable -> L97
            java.lang.Object r10 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r2)     // Catch: java.lang.Throwable -> L97
            r0.L$2 = r10     // Catch: java.lang.Throwable -> L97
            r0.label = r3     // Catch: java.lang.Throwable -> L97
            java.lang.Object r10 = r9.invoke(r2, r0)     // Catch: java.lang.Throwable -> L97
            if (r10 != r1) goto L7a
            return r1
        L7a:
            r6 = r9
            r9 = r8
            r8 = r6
        L7d:
            r6 = r9
            r9 = r8
            r8 = r6
        L80:
            java.lang.Object r10 = r7.lock
            monitor-enter(r10)
            byte[] r2 = r7.pendingFrame     // Catch: java.lang.Throwable -> L94
            if (r2 == 0) goto L89
            r2 = r3
            goto L8a
        L89:
            r2 = r4
        L8a:
            if (r2 != 0) goto L8e
            r7.isProcessing = r4     // Catch: java.lang.Throwable -> L94
        L8e:
            monitor-exit(r10)
            if (r2 != 0) goto L47
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        L94:
            r7 = move-exception
            monitor-exit(r10)
            throw r7
        L97:
            r10 = move-exception
        L98:
            java.lang.Object r2 = r7.lock
            monitor-enter(r2)
            byte[] r5 = r7.pendingFrame     // Catch: java.lang.Throwable -> Laf
            if (r5 == 0) goto La1
            r5 = r3
            goto La2
        La1:
            r5 = r4
        La2:
            if (r5 != 0) goto La6
            r7.isProcessing = r4     // Catch: java.lang.Throwable -> Laf
        La6:
            monitor-exit(r2)
            boolean r2 = r10 instanceof java.util.concurrent.CancellationException
            if (r2 != 0) goto Lae
            if (r5 == 0) goto Lae
            goto L47
        Lae:
            throw r10
        Laf:
            r7 = move-exception
            monitor-exit(r2)
            throw r7
        Lb2:
            r7 = move-exception
            monitor-exit(r10)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.cccis.cccone.app.camera.fusionai.FusionAIDataDetectorFrameProcessor.drain(kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function2, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
