package sdk.pendo.io.e6;

import android.util.Log;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequenceScope;
import kotlin.sequences.SequencesKt;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u000b\u0010\fJ\"\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0007J\u001e\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\n2\u0006\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\t\u001a\u00020\u0002¨\u0006\r"}, d2 = {"Lsdk/pendo/io/e6/b;", "", "", "priority", "", "tag", "message", "", "a", "maxLength", "Lkotlin/sequences/Sequence;", "<init>", "()V", "pendoIO_release"}, k = 1, mv = {1, 9, 0})
public final class b {
    public static final b a = new b();

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0000\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\u008a@"}, d2 = {"Lkotlin/sequences/SequenceScope;", "", "", "<anonymous>"}, k = 3, mv = {1, 9, 0})
    @DebugMetadata(c = "sdk.pendo.io.logging.LogcatPrinter$chunks$1", f = "LogcatPrinter.kt", i = {1, 1, 1}, l = {18, 27}, m = "invokeSuspend", n = {"$this$sequence", "lineEnd", "chunkEnd"}, s = {"L$0", "I$0", "I$1"})
    static final class a extends RestrictedSuspendLambda implements Function2<SequenceScope<? super String>, Continuation<? super Unit>, Object> {
        int a;
        int b;
        int c;
        private /* synthetic */ Object d;
        final /* synthetic */ String e;
        final /* synthetic */ int f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(String str, int i, Continuation<? super a> continuation) {
            super(2, continuation);
            this.e = str;
            this.f = i;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(SequenceScope<? super String> sequenceScope, Continuation<? super Unit> continuation) {
            return ((a) create(sequenceScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.e, this.f, continuation);
            aVar.d = obj;
            return aVar;
        }

        /* JADX WARN: Code duplicated, block: B:21:0x0051  */
        /* JADX WARN: Code duplicated, block: B:24:0x0068  */
        /* JADX WARN: Code duplicated, block: B:26:0x006b  */
        /* JADX WARN: Code duplicated, block: B:27:0x0070  */
        /* JADX WARN: Code duplicated, block: B:34:0x009f  */
        /* JADX WARN: Code restructure failed: missing block: B:14:0x0041, code lost:
        
            if (r10.yield(r1, r9) == r0) goto L31;
         */
        /* JADX WARN: Code restructure failed: missing block: B:30:0x0096, code lost:
        
            if (r4.yield(r10, r9) == r0) goto L31;
         */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:30:0x0096 -> B:7:0x0019). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r10) {
            /*
                r9 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r9.c
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L28
                if (r1 == r3) goto L24
                if (r1 != r2) goto L1c
                int r1 = r9.b
                int r3 = r9.a
                java.lang.Object r4 = r9.d
                kotlin.sequences.SequenceScope r4 = (kotlin.sequences.SequenceScope) r4
                kotlin.ResultKt.throwOnFailure(r10)
            L19:
                r5 = r1
                goto L99
            L1c:
                java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
                java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
                r9.<init>(r10)
                throw r9
            L24:
                kotlin.ResultKt.throwOnFailure(r10)
                goto L44
            L28:
                kotlin.ResultKt.throwOnFailure(r10)
                java.lang.Object r10 = r9.d
                kotlin.sequences.SequenceScope r10 = (kotlin.sequences.SequenceScope) r10
                java.lang.String r1 = r9.e
                int r1 = r1.length()
                int r4 = r9.f
                if (r1 >= r4) goto L47
                java.lang.String r1 = r9.e
                r9.c = r3
                java.lang.Object r9 = r10.yield(r1, r9)
                if (r9 != r0) goto L44
                goto L98
            L44:
                kotlin.Unit r9 = kotlin.Unit.INSTANCE
                return r9
            L47:
                r1 = 0
                r5 = r1
            L49:
                java.lang.String r1 = r9.e
                int r1 = r1.length()
                if (r5 >= r1) goto L9f
                java.lang.String r3 = r9.e
                r7 = 4
                r8 = 0
                r4 = 10
                r6 = 0
                int r1 = kotlin.text.StringsKt.indexOf$default(r3, r4, r5, r6, r7, r8)
                java.lang.Integer r1 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r1)
                int r3 = r1.intValue()
                r4 = -1
                if (r3 == r4) goto L68
                goto L69
            L68:
                r1 = 0
            L69:
                if (r1 == 0) goto L70
                int r1 = r1.intValue()
                goto L76
            L70:
                java.lang.String r1 = r9.e
                int r1 = r1.length()
            L76:
                r4 = r10
                r3 = r1
            L78:
                int r10 = r9.f
                int r10 = r10 + r5
                int r1 = java.lang.Math.min(r3, r10)
                java.lang.String r10 = r9.e
                java.lang.String r10 = r10.substring(r5, r1)
                java.lang.String r5 = "this as java.lang.String…ing(startIndex, endIndex)"
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r10, r5)
                r9.d = r4
                r9.a = r3
                r9.b = r1
                r9.c = r2
                java.lang.Object r10 = r4.yield(r10, r9)
                if (r10 != r0) goto L19
            L98:
                return r0
            L99:
                if (r5 < r3) goto L78
                int r5 = r3 + 1
                r10 = r4
                goto L49
            L9f:
                kotlin.Unit r9 = kotlin.Unit.INSTANCE
                return r9
            */
            throw new UnsupportedOperationException("Method not decompiled: sdk.pendo.io.e6.b.a.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    private b() {
    }

    public final Sequence<String> a(String message, int maxLength) {
        Intrinsics.checkNotNullParameter(message, "message");
        return SequencesKt.sequence(new a(message, maxLength, null));
    }

    public static /* synthetic */ Sequence a(b bVar, String str, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 4000;
        }
        return bVar.a(str, i);
    }

    @JvmStatic
    public static final void a(int priority, String tag, String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        for (String str : a(a, message, 0, 2, null)) {
            if (priority == 7) {
                Log.wtf(tag, str);
            } else {
                Log.println(priority, tag, str);
            }
        }
    }
}
