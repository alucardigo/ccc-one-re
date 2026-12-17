package io.ktor.http.cio;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: Multipart.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "io.ktor.http.cio.MultipartEvent$MultipartPart", f = "Multipart.kt", i = {}, l = {91, 93, 93}, m = "releaseSuspend", n = {}, s = {}, v = 1)
final class MultipartEvent$MultipartPart$releaseSuspend$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ MultipartEvent.MultipartPart this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    MultipartEvent$MultipartPart$releaseSuspend$1(MultipartEvent.MultipartPart multipartPart, Continuation<? super MultipartEvent$MultipartPart$releaseSuspend$1> continuation) {
        super(continuation);
        this.this$0 = multipartPart;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.releaseSuspend(this);
    }
}
