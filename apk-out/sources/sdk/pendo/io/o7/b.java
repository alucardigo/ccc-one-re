package sdk.pendo.io.o7;

import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000 \u00052\u00020\u0001:\u0001\tB\u000f\u0012\u0006\u0010\u0017\u001a\u00020\u0015¢\u0006\u0004\b\u0018\u0010\u0019J\u001b\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0082@ø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0006J\u001b\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0004H\u0096@ø\u0001\u0000¢\u0006\u0004\b\t\u0010\nJ!\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u0010\f\u001a\u00020\u000bH\u0096@ø\u0001\u0000¢\u0006\u0004\b\t\u0010\u000fJ\u001d\u0010\u0005\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\f\u001a\u00020\u000bH\u0096@ø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u000fJ\u0013\u0010\u0005\u001a\u00020\u000bH\u0096@ø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0010J\u0013\u0010\t\u001a\u00020\u0002H\u0096@ø\u0001\u0000¢\u0006\u0004\b\t\u0010\u0010J#\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u0011H\u0096@ø\u0001\u0000¢\u0006\u0004\b\t\u0010\u0013J\u001b\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u0002H\u0096@ø\u0001\u0000¢\u0006\u0004\b\t\u0010\u0006J\u0013\u0010\u0014\u001a\u00020\bH\u0096@ø\u0001\u0000¢\u0006\u0004\b\u0014\u0010\u0010R\u0014\u0010\u0017\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0016\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u001a"}, d2 = {"Lsdk/pendo/io/o7/b;", "Lsdk/pendo/io/o7/a;", "", "id", "", "b", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "json", "", "a", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "limit", "", "Lsdk/pendo/io/q7/c;", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "isSending", "(JZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "c", "Lsdk/pendo/io/q7/a;", "Lsdk/pendo/io/q7/a;", "dao", "<init>", "(Lsdk/pendo/io/q7/a;)V", "pendoIO_release"}, k = 1, mv = {1, 9, 0})
public final class b implements sdk.pendo.io.o7.a {
    private static final a b = new a(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final sdk.pendo.io.q7.a dao;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0005\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0003\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004¨\u0006\u0007"}, d2 = {"Lsdk/pendo/io/o7/b$a;", "", "", "CHUNK_CHARS", "I", "<init>", "()V", "pendoIO_release"}, k = 1, mv = {1, 9, 0})
    private static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: sdk.pendo.io.o7.b$b, reason: collision with other inner class name */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "sdk.pendo.io.sessionreplay.datasource.local.SRLocalDataSource", f = "SRLocalDataSource.kt", i = {0, 1}, l = {24, 25}, m = "getLargestPendingChunked", n = {"this", "id"}, s = {"L$0", "J$0"})
    static final class C0324b extends ContinuationImpl {
        Object a;
        long b;
        /* synthetic */ Object c;
        int e;

        C0324b(Continuation<? super C0324b> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.c = obj;
            this.e |= Integer.MIN_VALUE;
            return b.this.b(0, (Continuation<? super sdk.pendo.io.q7.c>) this);
        }
    }

    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "sdk.pendo.io.sessionreplay.datasource.local.SRLocalDataSource", f = "SRLocalDataSource.kt", i = {0, 0, 0, 0}, l = {33}, m = "readPayloadChunked", n = {"this", "builder", "id", "start"}, s = {"L$0", "L$1", "J$0", "I$0"})
    static final class c extends ContinuationImpl {
        Object a;
        Object b;
        long c;
        int d;
        /* synthetic */ Object e;
        int g;

        c(Continuation<? super c> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.e = obj;
            this.g |= Integer.MIN_VALUE;
            return b.this.b(0L, (Continuation<? super String>) this);
        }
    }

    public b(sdk.pendo.io.q7.a dao) {
        Intrinsics.checkNotNullParameter(dao, "dao");
        this.dao = dao;
    }

    @Override // sdk.pendo.io.o7.a
    public Object b(Continuation<? super Integer> continuation) {
        return this.dao.b(continuation);
    }

    @Override // sdk.pendo.io.o7.a
    public Object c(Continuation<? super Unit> continuation) {
        Object objC = this.dao.c(continuation);
        return objC == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objC : Unit.INSTANCE;
    }

    @Override // sdk.pendo.io.o7.a
    public Object a(long j, Continuation<? super Unit> continuation) {
        Object objA = this.dao.a(j, (Continuation<? super Integer>) continuation);
        return objA == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objA : Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // sdk.pendo.io.o7.a
    public Object b(int i, Continuation<? super sdk.pendo.io.q7.c> continuation) {
        C0324b c0324b;
        b bVar;
        long j;
        if (continuation instanceof C0324b) {
            c0324b = (C0324b) continuation;
            int i2 = c0324b.e;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c0324b.e = i2 - Integer.MIN_VALUE;
            } else {
                c0324b = new C0324b(continuation);
            }
        } else {
            c0324b = new C0324b(continuation);
        }
        Object objB = c0324b.c;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = c0324b.e;
        if (i3 == 0) {
            ResultKt.throwOnFailure(objB);
            sdk.pendo.io.q7.a aVar = this.dao;
            c0324b.a = this;
            c0324b.e = 1;
            objB = aVar.b(i, c0324b);
            if (objB != coroutine_suspended) {
                bVar = this;
            }
            return coroutine_suspended;
        }
        if (i3 == 1) {
            bVar = (b) c0324b.a;
            ResultKt.throwOnFailure(objB);
        } else {
            if (i3 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            long j2 = c0324b.b;
            ResultKt.throwOnFailure(objB);
            j = j2;
        }
        String str = (String) objB;
        return new sdk.pendo.io.q7.c(j, str, str.length(), false, 8, null);
        Long l = (Long) objB;
        if (l == null) {
            return null;
        }
        long jLongValue = l.longValue();
        c0324b.a = null;
        c0324b.b = jLongValue;
        c0324b.e = 2;
        objB = bVar.b(jLongValue, c0324b);
        if (objB != coroutine_suspended) {
            j = jLongValue;
            String str2 = (String) objB;
            return new sdk.pendo.io.q7.c(j, str2, str2.length(), false, 8, null);
        }
        return coroutine_suspended;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:17:0x005f A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:18:0x0060  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x0060 -> B:19:0x0062). Please report as a decompilation issue!!! */
    public final Object b(long j, Continuation<? super String> continuation) {
        c cVar;
        long j2;
        StringBuilder sb;
        c cVar2;
        int i;
        b bVar;
        int i2;
        if (continuation instanceof c) {
            cVar = (c) continuation;
            int i3 = cVar.g;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                cVar.g = i3 - Integer.MIN_VALUE;
            } else {
                cVar = new c(continuation);
            }
        } else {
            cVar = new c(continuation);
        }
        Object objA = cVar.e;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i4 = cVar.g;
        if (i4 == 0) {
            ResultKt.throwOnFailure(objA);
            j2 = j;
            sb = new StringBuilder();
            cVar2 = cVar;
            i = 1;
            sdk.pendo.io.q7.a aVar = this.dao;
            cVar2.a = this;
            cVar2.b = sb;
            cVar2.c = j2;
            cVar2.d = i;
            cVar2.g = 1;
            objA = aVar.a(j2, i, 262144, cVar2);
            if (objA == coroutine_suspended) {
                return coroutine_suspended;
            }
            bVar = this;
            i2 = i;
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i2 = cVar.d;
            long j3 = cVar.c;
            sb = (StringBuilder) cVar.b;
            bVar = (b) cVar.a;
            ResultKt.throwOnFailure(objA);
            j2 = j3;
            cVar2 = cVar;
        }
        String str = (String) objA;
        if (str != null || str.length() == 0) {
            String string = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            return string;
        }
        sb.append(str);
        i = i2 + 262144;
        this = bVar;
        sdk.pendo.io.q7.a aVar2 = this.dao;
        cVar2.a = this;
        cVar2.b = sb;
        cVar2.c = j2;
        cVar2.d = i;
        cVar2.g = 1;
        objA = aVar2.a(j2, i, 262144, cVar2);
        if (objA == coroutine_suspended) {
            return coroutine_suspended;
        }
        bVar = this;
        i2 = i;
        String str2 = (String) objA;
        if (str2 != null) {
        }
        String string2 = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
        return string2;
    }

    @Override // sdk.pendo.io.o7.a
    public Object a(int i, Continuation<? super List<sdk.pendo.io.q7.c>> continuation) {
        return this.dao.a(i, continuation);
    }

    @Override // sdk.pendo.io.o7.a
    public Object a(String str, Continuation<? super Unit> continuation) {
        Object objA = this.dao.a(new sdk.pendo.io.q7.c(0L, str, str.length(), false, 1, null), (Continuation<? super Long>) continuation);
        return objA == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objA : Unit.INSTANCE;
    }

    @Override // sdk.pendo.io.o7.a
    public Object a(Continuation<? super Long> continuation) {
        return this.dao.a(continuation);
    }

    @Override // sdk.pendo.io.o7.a
    public Object a(long j, boolean z, Continuation<? super Unit> continuation) {
        Object objA = this.dao.a(j, z, continuation);
        return objA == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objA : Unit.INSTANCE;
    }
}
