package com.cccis.cccone.app.async;

import java.util.Date;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.DelayKt;

/* JADX INFO: compiled from: WaitUntilFunction.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0010\b\u0007\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u00020\u0003B#\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0016\u0010\u0014\u001a\u00028\u00012\u0006\u0010\u0015\u001a\u00028\u0000H\u0086@¢\u0006\u0002\u0010\u0016R\u001a\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001a\u0010\u000e\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u000b\"\u0004\b\u0010\u0010\rR\u001a\u0010\u0011\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u000b\"\u0004\b\u0013\u0010\r¨\u0006\u0017"}, d2 = {"Lcom/cccis/cccone/app/async/WaitUntilFunction;", "TInput", "TOutput", "", "function", "Lkotlin/Function1;", "minWaitDurationMS", "", "<init>", "(Lkotlin/jvm/functions/Function1;J)V", "getMinWaitDurationMS", "()J", "setMinWaitDurationMS", "(J)V", "startTime", "getStartTime", "setStartTime", "endTime", "getEndTime", "setEndTime", "invokeAsync", "param", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class WaitUntilFunction<TInput, TOutput> {
    public static final int $stable = 8;
    private long endTime;
    private final Function1<TInput, TOutput> function;
    private long minWaitDurationMS;
    private long startTime;

    /* JADX INFO: renamed from: com.cccis.cccone.app.async.WaitUntilFunction$invokeAsync$1, reason: invalid class name */
    /* JADX INFO: compiled from: WaitUntilFunction.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.app.async.WaitUntilFunction", f = "WaitUntilFunction.kt", i = {0, 0, 0}, l = {22}, m = "invokeAsync", n = {"param", "delta", "delayMs"}, nl = {23}, s = {"L$0", "J$0", "J$1"}, v = 2)
    static final class AnonymousClass1 extends ContinuationImpl {
        long J$0;
        long J$1;
        Object L$0;
        int label;
        /* synthetic */ Object result;
        final /* synthetic */ WaitUntilFunction<TInput, TOutput> this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(WaitUntilFunction<TInput, TOutput> waitUntilFunction, Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
            this.this$0 = waitUntilFunction;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return this.this$0.invokeAsync(null, this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public WaitUntilFunction(Function1<? super TInput, ? extends TOutput> function, long j) {
        Intrinsics.checkNotNullParameter(function, "function");
        this.function = function;
        this.minWaitDurationMS = j;
        this.startTime = new Date().getTime();
    }

    public final long getMinWaitDurationMS() {
        return this.minWaitDurationMS;
    }

    public final void setMinWaitDurationMS(long j) {
        this.minWaitDurationMS = j;
    }

    public final long getStartTime() {
        return this.startTime;
    }

    public final void setStartTime(long j) {
        this.startTime = j;
    }

    public final long getEndTime() {
        return this.endTime;
    }

    public final void setEndTime(long j) {
        this.endTime = j;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final Object invokeAsync(TInput tinput, Continuation<? super TOutput> continuation) {
        AnonymousClass1 anonymousClass1;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label -= Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(this, continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(this, continuation);
        }
        Object obj = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass1.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            long time = new Date().getTime();
            this.endTime = time;
            long j = time - this.startTime;
            long j2 = this.minWaitDurationMS;
            long j3 = j < j2 ? j2 - j : 0L;
            if (j3 == 0) {
                return this.function.invoke(tinput);
            }
            anonymousClass1.L$0 = tinput;
            anonymousClass1.J$0 = j;
            anonymousClass1.J$1 = j3;
            anonymousClass1.label = 1;
            if (DelayKt.delay(j3, anonymousClass1) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            long j4 = anonymousClass1.J$1;
            long j5 = anonymousClass1.J$0;
            tinput = (TInput) anonymousClass1.L$0;
            ResultKt.throwOnFailure(obj);
        }
        return this.function.invoke(tinput);
    }
}
