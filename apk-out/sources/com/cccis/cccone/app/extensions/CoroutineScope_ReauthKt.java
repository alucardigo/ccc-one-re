package com.cccis.cccone.app.extensions;

import com.squareup.otto.Bus;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;

/* JADX INFO: compiled from: CoroutineScope+Reauth.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000*\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001ai\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042'\u0010\u0005\u001a#\b\u0001\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0006¢\u0006\u0002\b\n2'\u0010\u000b\u001a#\b\u0001\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0006¢\u0006\u0002\b\n¢\u0006\u0002\u0010\f¨\u0006\r"}, d2 = {"launchWithRetryOnReauth", "Lkotlinx/coroutines/Job;", "Lkotlinx/coroutines/CoroutineScope;", "eventBus", "Lcom/squareup/otto/Bus;", "block", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "", "", "Lkotlin/ExtensionFunctionType;", "retryBlock", "(Lkotlinx/coroutines/CoroutineScope;Lcom/squareup/otto/Bus;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;)Lkotlinx/coroutines/Job;", "androidApp"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class CoroutineScope_ReauthKt {

    /* JADX INFO: renamed from: com.cccis.cccone.app.extensions.CoroutineScope_ReauthKt$launchWithRetryOnReauth$1, reason: invalid class name */
    /* JADX INFO: compiled from: CoroutineScope+Reauth.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.app.extensions.CoroutineScope_ReauthKt$launchWithRetryOnReauth$1", f = "CoroutineScope+Reauth.kt", i = {0, 1, 1, 2, 2}, l = {17, 20, 21}, m = "invokeSuspend", n = {"$this$launch", "$this$launch", "ex", "$this$launch", "ex"}, nl = {18, 21, 24}, s = {"L$0", "L$0", "L$1", "L$0", "L$1"}, v = 2)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Function2<CoroutineScope, Continuation<? super Unit>, Object> $block;
        final /* synthetic */ Bus $eventBus;
        final /* synthetic */ Function2<CoroutineScope, Continuation<? super Unit>, Object> $retryBlock;
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass1(Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object> function2, Bus bus, Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object> function3, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$block = function2;
            this.$eventBus = bus;
            this.$retryBlock = function3;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$block, this.$eventBus, this.$retryBlock, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:17:0x0041, code lost:
        
            if (r7 == r1) goto L26;
         */
        /* JADX WARN: Code restructure failed: missing block: B:25:0x007e, code lost:
        
            if (r8.invoke(r0, r7) == r1) goto L26;
         */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r7v11 */
        /* JADX WARN: Type inference failed for: r7v13 */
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
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r8) {
            /*
                r7 = this;
                java.lang.Object r0 = r7.L$0
                kotlinx.coroutines.CoroutineScope r0 = (kotlinx.coroutines.CoroutineScope) r0
                java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r2 = r7.label
                r3 = 3
                r4 = 2
                r5 = 1
                if (r2 == 0) goto L34
                if (r2 == r5) goto L2d
                if (r2 == r4) goto L25
                if (r2 != r3) goto L1d
                java.lang.Object r7 = r7.L$1
                java.lang.Exception r7 = (java.lang.Exception) r7
                kotlin.ResultKt.throwOnFailure(r8)
                goto L81
            L1d:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r8)
                throw r7
            L25:
                java.lang.Object r2 = r7.L$1
                java.lang.Exception r2 = (java.lang.Exception) r2
                kotlin.ResultKt.throwOnFailure(r8)
                goto L6a
            L2d:
                kotlin.ResultKt.throwOnFailure(r8)     // Catch: java.lang.Exception -> L31
                goto L81
            L31:
                r8 = move-exception
                r2 = r8
                goto L44
            L34:
                kotlin.ResultKt.throwOnFailure(r8)
                kotlin.jvm.functions.Function2<kotlinx.coroutines.CoroutineScope, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> r8 = r7.$block     // Catch: java.lang.Exception -> L31
                r7.L$0 = r0     // Catch: java.lang.Exception -> L31
                r7.label = r5     // Catch: java.lang.Exception -> L31
                java.lang.Object r7 = r8.invoke(r0, r7)     // Catch: java.lang.Exception -> L31
                if (r7 != r1) goto L81
                goto L80
            L44:
                com.cccis.framework.core.common.tools.ExceptionUtilExtensions r8 = com.cccis.framework.core.common.tools.ExceptionUtilExtensions.INSTANCE
                r6 = r2
                java.lang.Throwable r6 = (java.lang.Throwable) r6
                boolean r8 = r8.isUnauthorizedError(r6)
                if (r8 == 0) goto L81
                com.cccis.cccone.services.authentication.AsyncReauthRetryManager r8 = new com.cccis.cccone.services.authentication.AsyncReauthRetryManager
                com.squareup.otto.Bus r6 = r7.$eventBus
                r8.<init>(r6, r5)
                r5 = r7
                kotlin.coroutines.Continuation r5 = (kotlin.coroutines.Continuation) r5
                r7.L$0 = r0
                java.lang.Object r6 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r2)
                r7.L$1 = r6
                r7.label = r4
                java.lang.Object r8 = r8.waitForReauthAsync(r5)
                if (r8 != r1) goto L6a
                goto L80
            L6a:
                kotlin.jvm.functions.Function2<kotlinx.coroutines.CoroutineScope, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> r8 = r7.$retryBlock
                java.lang.Object r4 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r0)
                r7.L$0 = r4
                java.lang.Object r2 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r2)
                r7.L$1 = r2
                r7.label = r3
                java.lang.Object r7 = r8.invoke(r0, r7)
                if (r7 != r1) goto L81
            L80:
                return r1
            L81:
                kotlin.Unit r7 = kotlin.Unit.INSTANCE
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: com.cccis.cccone.app.extensions.CoroutineScope_ReauthKt.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public static final Job launchWithRetryOnReauth(CoroutineScope coroutineScope, Bus eventBus, Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object> block, Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object> retryBlock) {
        Intrinsics.checkNotNullParameter(coroutineScope, "<this>");
        Intrinsics.checkNotNullParameter(eventBus, "eventBus");
        Intrinsics.checkNotNullParameter(block, "block");
        Intrinsics.checkNotNullParameter(retryBlock, "retryBlock");
        return BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new AnonymousClass1(block, eventBus, retryBlock, null), 3, null);
    }
}
