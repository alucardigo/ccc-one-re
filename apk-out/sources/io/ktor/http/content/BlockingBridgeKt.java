package io.ktor.http.content;

import io.ktor.http.auth.HttpAuthHeader;
import io.ktor.utils.io.ByteWriteChannel;
import io.ktor.utils.io.jvm.javaio.BlockingKt;
import java.io.Closeable;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.Writer;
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
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: compiled from: BlockingBridge.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\u001aD\u0010\t\u001a\u00020\u0006*\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00012$\b\u0004\u0010\b\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0003H\u0080H¢\u0006\u0004\b\t\u0010\n\u001aP\u0010\u000f\u001a\u00020\u0006*\u00020\u00002\n\u0010\r\u001a\u00060\u000bj\u0002`\f2\b\b\u0002\u0010\u0002\u001a\u00020\u00012$\b\u0004\u0010\b\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0003H\u0080H¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u0013\u0010\u0011\u001a\u00020\u0004*\u00020\u0004H\u0002¢\u0006\u0004\b\u0011\u0010\u0012\"\u0014\u0010\u0014\u001a\u00020\u00138\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015\"\u0014\u0010\u0016\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Lio/ktor/utils/io/ByteWriteChannel;", "Lkotlinx/coroutines/CoroutineDispatcher;", "dispatcher", "Lkotlin/Function2;", "Ljava/io/OutputStream;", "Lkotlin/coroutines/Continuation;", "", "", "block", "withBlockingOutputStream", "(Lio/ktor/utils/io/ByteWriteChannel;Lkotlinx/coroutines/CoroutineDispatcher;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Ljava/nio/charset/Charset;", "Lio/ktor/utils/io/charsets/Charset;", HttpAuthHeader.Parameters.Charset, "Ljava/io/Writer;", "withBlockingWriter", "(Lio/ktor/utils/io/ByteWriteChannel;Ljava/nio/charset/Charset;Lkotlinx/coroutines/CoroutineDispatcher;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "nonClosing", "(Ljava/io/OutputStream;)Ljava/io/OutputStream;", "", "BLOCKING_BRIDGE_PARALLELISM_PROPERTY_NAME", "Ljava/lang/String;", "BlockingBridgeDispatcher", "Lkotlinx/coroutines/CoroutineDispatcher;", "ktor-http"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class BlockingBridgeKt {
    private static final String BLOCKING_BRIDGE_PARALLELISM_PROPERTY_NAME = "io.ktor.blocking.bridge.parallelism";
    private static final CoroutineDispatcher BlockingBridgeDispatcher;

    static {
        Integer intOrNull;
        CoroutineDispatcher io2 = Dispatchers.getIO();
        String property = System.getProperty(BLOCKING_BRIDGE_PARALLELISM_PROPERTY_NAME);
        BlockingBridgeDispatcher = io2.limitedParallelism((property == null || (intOrNull = StringsKt.toIntOrNull(property)) == null) ? 64 : intOrNull.intValue(), "ktor-blocking-bridge");
    }

    public static /* synthetic */ Object withBlockingOutputStream$default(ByteWriteChannel byteWriteChannel, CoroutineDispatcher coroutineDispatcher, Function2 function2, Continuation continuation, int i, Object obj) {
        if ((i & 1) != 0) {
            coroutineDispatcher = BlockingBridgeDispatcher;
        }
        BuildersKt.withContext(coroutineDispatcher, new AnonymousClass2(byteWriteChannel, function2, null), continuation);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: io.ktor.http.content.BlockingBridgeKt$withBlockingOutputStream$2, reason: invalid class name */
    /* JADX INFO: compiled from: BlockingBridge.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 176)
    @DebugMetadata(c = "io.ktor.http.content.BlockingBridgeKt$withBlockingOutputStream$2", f = "BlockingBridge.kt", i = {0}, l = {47}, m = "invokeSuspend", n = {"outputStream"}, s = {"L$0"}, v = 1)
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Function2<OutputStream, Continuation<? super Unit>, Object> $block;
        final /* synthetic */ ByteWriteChannel $this_withBlockingOutputStream;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass2(ByteWriteChannel byteWriteChannel, Function2<? super OutputStream, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$this_withBlockingOutputStream = byteWriteChannel;
            this.$block = function2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$this_withBlockingOutputStream, this.$block, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                OutputStream outputStream = BlockingKt.toOutputStream(this.$this_withBlockingOutputStream);
                Function2<OutputStream, Continuation<? super Unit>, Object> function2 = this.$block;
                this.L$0 = SpillingKt.nullOutSpilledVariable(outputStream);
                this.label = 1;
                if (function2.invoke(outputStream, this) == coroutine_suspended) {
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

        public final Object invokeSuspend$$forInline(Object obj) {
            this.$block.invoke(BlockingKt.toOutputStream(this.$this_withBlockingOutputStream), this);
            return Unit.INSTANCE;
        }
    }

    public static final Object withBlockingOutputStream(ByteWriteChannel byteWriteChannel, CoroutineDispatcher coroutineDispatcher, Function2<? super OutputStream, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super Unit> continuation) {
        Object objWithContext = BuildersKt.withContext(coroutineDispatcher, new AnonymousClass2(byteWriteChannel, function2, null), continuation);
        return objWithContext == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }

    private static final Object withBlockingOutputStream$$forInline(ByteWriteChannel byteWriteChannel, CoroutineDispatcher coroutineDispatcher, Function2<? super OutputStream, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super Unit> continuation) {
        BuildersKt.withContext(coroutineDispatcher, new AnonymousClass2(byteWriteChannel, function2, null), continuation);
        return Unit.INSTANCE;
    }

    public static /* synthetic */ Object withBlockingWriter$default(ByteWriteChannel byteWriteChannel, Charset charset, CoroutineDispatcher coroutineDispatcher, Function2 function2, Continuation continuation, int i, Object obj) {
        if ((i & 2) != 0) {
            coroutineDispatcher = BlockingBridgeDispatcher;
        }
        BuildersKt.withContext(coroutineDispatcher, new C14072(byteWriteChannel, charset, function2, null), continuation);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: io.ktor.http.content.BlockingBridgeKt$withBlockingWriter$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: BlockingBridge.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 176)
    @DebugMetadata(c = "io.ktor.http.content.BlockingBridgeKt$withBlockingWriter$2", f = "BlockingBridge.kt", i = {0, 0, 0}, l = {67}, m = "invokeSuspend", n = {"writer", "it", "$i$a$-use-BlockingBridgeKt$withBlockingWriter$2$1"}, s = {"L$0", "L$2", "I$0"}, v = 1)
    public static final class C14072 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Function2<Writer, Continuation<? super Unit>, Object> $block;
        final /* synthetic */ Charset $charset;
        final /* synthetic */ ByteWriteChannel $this_withBlockingWriter;
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C14072(ByteWriteChannel byteWriteChannel, Charset charset, Function2<? super Writer, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super C14072> continuation) {
            super(2, continuation);
            this.$this_withBlockingWriter = byteWriteChannel;
            this.$charset = charset;
            this.$block = function2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C14072(this.$this_withBlockingWriter, this.$charset, this.$block, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C14072) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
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
                Function2<Writer, Continuation<? super Unit>, Object> function2 = this.$block;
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

        public final Object invokeSuspend$$forInline(Object obj) {
            OutputStreamWriter outputStreamWriter = new OutputStreamWriter(BlockingBridgeKt.nonClosing(BlockingKt.toOutputStream(this.$this_withBlockingWriter)), this.$charset);
            try {
                this.$block.invoke(outputStreamWriter, null);
                Unit unit = Unit.INSTANCE;
                CloseableKt.closeFinally(outputStreamWriter, null);
                return Unit.INSTANCE;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    CloseableKt.closeFinally(outputStreamWriter, th);
                    throw th2;
                }
            }
        }
    }

    public static final Object withBlockingWriter(ByteWriteChannel byteWriteChannel, Charset charset, CoroutineDispatcher coroutineDispatcher, Function2<? super Writer, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super Unit> continuation) {
        Object objWithContext = BuildersKt.withContext(coroutineDispatcher, new C14072(byteWriteChannel, charset, function2, null), continuation);
        return objWithContext == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }

    private static final Object withBlockingWriter$$forInline(ByteWriteChannel byteWriteChannel, Charset charset, CoroutineDispatcher coroutineDispatcher, Function2<? super Writer, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super Unit> continuation) {
        BuildersKt.withContext(coroutineDispatcher, new C14072(byteWriteChannel, charset, function2, null), continuation);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final OutputStream nonClosing(OutputStream outputStream) {
        return new NonClosingOutputStream(outputStream);
    }
}
