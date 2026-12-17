package sdk.pendo.io.q7;

import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\ba\u0018\u00002\u00020\u0001J\u001b\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H§@ø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0006J!\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H§@ø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\nJ\u001d\u0010\u000b\u001a\u0004\u0018\u00010\u00042\u0006\u0010\b\u001a\u00020\u0007H§@ø\u0001\u0000¢\u0006\u0004\b\u000b\u0010\nJ-\u0010\u0005\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\f\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u0007H§@ø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0010J\u0013\u0010\u000b\u001a\u00020\u0007H§@ø\u0001\u0000¢\u0006\u0004\b\u000b\u0010\u0011J\u0013\u0010\u0005\u001a\u00020\u0004H§@ø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0011J#\u0010\u0005\u001a\u00020\u00142\u0006\u0010\f\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u0012H§@ø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0015J\u001b\u0010\u0005\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u0004H§@ø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0016J\u0013\u0010\u0017\u001a\u00020\u0014H§@ø\u0001\u0000¢\u0006\u0004\b\u0017\u0010\u0011\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0018"}, d2 = {"Lsdk/pendo/io/q7/a;", "", "Lsdk/pendo/io/q7/c;", "entity", "", "a", "(Lsdk/pendo/io/q7/c;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "limit", "", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "b", "id", "start", "len", "", "(JIILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "isSending", "", "(JZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "c", "pendoIO_release"}, k = 1, mv = {1, 9, 0})
public interface a {
    Object a(int i, Continuation<? super List<c>> continuation);

    Object a(long j, int i, int i2, Continuation<? super String> continuation);

    Object a(long j, Continuation<? super Integer> continuation);

    Object a(long j, boolean z, Continuation<? super Unit> continuation);

    Object a(Continuation<? super Long> continuation);

    Object a(c cVar, Continuation<? super Long> continuation);

    Object b(int i, Continuation<? super Long> continuation);

    Object b(Continuation<? super Integer> continuation);

    Object c(Continuation<? super Unit> continuation);
}
