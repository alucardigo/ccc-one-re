package io.ktor.http.content;

import io.ktor.utils.io.ByteWriteChannel;
import io.ktor.utils.io.jvm.javaio.BlockingKt;
import java.io.Closeable;
import java.io.OutputStreamWriter;
import java.nio.charset.Charset;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: BlockingBridge.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n¨\u0006\u0003"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;", "io/ktor/http/content/BlockingBridgeKt$withBlockingWriter$2"}, k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "io.ktor.http.content.WriterContent$writeTo$$inlined$withBlockingWriter$default$1", f = "WriterContent.kt", i = {0, 0, 0}, l = {67}, m = "invokeSuspend", n = {"writer", "it", "$i$a$-use-BlockingBridgeKt$withBlockingWriter$2$1"}, s = {"L$0", "L$2", "I$0"}, v = 1)
public final class WriterContent$writeTo$$inlined$withBlockingWriter$default$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Function2 $block;
    final /* synthetic */ Charset $charset;
    final /* synthetic */ ByteWriteChannel $this_withBlockingWriter;
    int I$0;
    Object L$0;
    Object L$1;
    Object L$2;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WriterContent$writeTo$$inlined$withBlockingWriter$default$1(ByteWriteChannel byteWriteChannel, Charset charset, Function2 function2, Continuation continuation) {
        super(2, continuation);
        this.$this_withBlockingWriter = byteWriteChannel;
        this.$charset = charset;
        this.$block = function2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new WriterContent$writeTo$$inlined$withBlockingWriter$default$1(this.$this_withBlockingWriter, this.$charset, this.$block, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((WriterContent$writeTo$$inlined$withBlockingWriter$default$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Closeable closeable;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            OutputStreamWriter outputStreamWriter = new OutputStreamWriter(BlockingBridgeKt.nonClosing(BlockingKt.toOutputStream(this.$this_withBlockingWriter)), this.$charset);
            OutputStreamWriter outputStreamWriter2 = outputStreamWriter;
            Function2 function2 = this.$block;
            try {
                OutputStreamWriter outputStreamWriter3 = outputStreamWriter2;
                this.L$0 = SpillingKt.nullOutSpilledVariable(outputStreamWriter);
                this.L$1 = outputStreamWriter2;
                this.L$2 = SpillingKt.nullOutSpilledVariable(outputStreamWriter3);
                this.I$0 = 0;
                this.label = 1;
                if (function2.invoke(outputStreamWriter3, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                closeable = outputStreamWriter2;
            } catch (Throwable th) {
                th = th;
                closeable = outputStreamWriter2;
                throw th;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            closeable = (Closeable) this.L$1;
            try {
                ResultKt.throwOnFailure(obj);
            } catch (Throwable th2) {
                th = th2;
                try {
                    throw th;
                } catch (Throwable th3) {
                    CloseableKt.closeFinally(closeable, th);
                    throw th3;
                }
            }
        }
        Unit unit = Unit.INSTANCE;
        CloseableKt.closeFinally(closeable, null);
        return Unit.INSTANCE;
    }
}
