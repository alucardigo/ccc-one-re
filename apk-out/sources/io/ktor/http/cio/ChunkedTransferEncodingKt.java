package io.ktor.http.cio;

import io.ktor.http.ContentDisposition;
import io.ktor.sse.ServerSentEventKt;
import io.ktor.utils.io.ByteChannel;
import io.ktor.utils.io.ByteReadChannel;
import io.ktor.utils.io.ByteReadChannelOperationsKt;
import io.ktor.utils.io.ByteWriteChannel;
import io.ktor.utils.io.ByteWriteChannelOperationsKt;
import io.ktor.utils.io.ReaderJob;
import io.ktor.utils.io.ReaderScope;
import io.ktor.utils.io.WriterJob;
import io.ktor.utils.io.WriterScope;
import io.ktor.utils.io.core.StringsKt__StringsKt;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.GlobalScope;

/* JADX INFO: compiled from: ChunkedTransferEncoding.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0005\n\u0002\b\u0005\n\u0002\u0010\n\n\u0002\b\b\u001a\u001f\u0010\u0005\u001a\u00060\u0003j\u0002`\u0004*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001a%\u0010\u0005\u001a\u00060\u0003j\u0002`\u0004*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u0005\u0010\t\u001a \u0010\u0005\u001a\u00020\f2\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u000b\u001a\u00020\nH\u0086@¢\u0006\u0004\b\u0005\u0010\r\u001a\u0014\u0010\u000e\u001a\u00020\f*\u00020\u0001H\u0082@¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u0018\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u0002\u001a\u00020\u0001H\u0082@¢\u0006\u0004\b\u0010\u0010\u000f\u001a!\u0010\u0016\u001a\u00060\u0014j\u0002`\u00152\u0006\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0016\u0010\u0017\u001a \u0010\u0016\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0002\u001a\u00020\u0001H\u0086@¢\u0006\u0004\b\u0016\u0010\u0018\u001a\u0013\u0010\u0019\u001a\u00020\f*\u00020\u0001H\u0002¢\u0006\u0004\b\u0019\u0010\u001a\u001a,\u0010 \u001a\u00020\u001d*\u00020\n2\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001f\u001a\u00020\u001dH\u0082@¢\u0006\u0004\b \u0010!\"\u0014\u0010\"\u001a\u00020\u001d8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\"\u0010#\"\u0014\u0010%\u001a\u00020$8\u0002X\u0082T¢\u0006\u0006\n\u0004\b%\u0010&\"\u0014\u0010'\u001a\u00020$8\u0002X\u0082T¢\u0006\u0006\n\u0004\b'\u0010&\"\u0014\u0010(\u001a\u00020$8\u0002X\u0082T¢\u0006\u0006\n\u0004\b(\u0010&\"\u0014\u0010)\u001a\u00020$8\u0002X\u0082T¢\u0006\u0006\n\u0004\b)\u0010&\"\u0014\u0010+\u001a\u00020*8\u0002X\u0082T¢\u0006\u0006\n\u0004\b+\u0010,\"\u0014\u0010-\u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.\"\u0014\u0010/\u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u0010.*\n\u00100\"\u00020\u00032\u00020\u0003*\n\u00101\"\u00020\u00142\u00020\u0014¨\u00062"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "Lio/ktor/utils/io/ByteReadChannel;", "input", "Lio/ktor/utils/io/WriterJob;", "Lio/ktor/http/cio/DecoderJob;", "decodeChunked", "(Lkotlinx/coroutines/CoroutineScope;Lio/ktor/utils/io/ByteReadChannel;)Lio/ktor/utils/io/WriterJob;", "", "contentLength", "(Lkotlinx/coroutines/CoroutineScope;Lio/ktor/utils/io/ByteReadChannel;J)Lio/ktor/utils/io/WriterJob;", "Lio/ktor/utils/io/ByteWriteChannel;", "out", "", "(Lio/ktor/utils/io/ByteReadChannel;Lio/ktor/utils/io/ByteWriteChannel;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "skipCrLf", "(Lio/ktor/utils/io/ByteReadChannel;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "parseChunkSize", "output", "Lkotlin/coroutines/CoroutineContext;", "coroutineContext", "Lio/ktor/utils/io/ReaderJob;", "Lio/ktor/http/cio/EncoderJob;", "encodeChunked", "(Lio/ktor/utils/io/ByteWriteChannel;Lkotlin/coroutines/CoroutineContext;)Lio/ktor/utils/io/ReaderJob;", "(Lio/ktor/utils/io/ByteWriteChannel;Lio/ktor/utils/io/ByteReadChannel;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "rethrowCloseCause", "(Lio/ktor/utils/io/ByteReadChannel;)V", "", "memory", "", "startIndex", "endIndex", "writeChunk", "(Lio/ktor/utils/io/ByteWriteChannel;[BIILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "MAX_CHUNK_SIZE_LENGTH", "I", "", "CR", "B", "LF", "SEMICOLON", "QUOTE", "", "CrLfShort", "S", "CrLf", "[B", "LastChunkBytes", "DecoderJob", "EncoderJob", "ktor-http-cio"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class ChunkedTransferEncodingKt {
    private static final byte CR = 13;
    private static final short CrLfShort = 3338;
    private static final byte LF = 10;
    private static final int MAX_CHUNK_SIZE_LENGTH = 128;
    private static final byte QUOTE = 34;
    private static final byte SEMICOLON = 59;
    private static final byte[] CrLf = StringsKt__StringsKt.toByteArray$default(ServerSentEventKt.END_OF_LINE, null, 1, null);
    private static final byte[] LastChunkBytes = StringsKt__StringsKt.toByteArray$default("0\r\n\r\n", null, 1, null);

    /* JADX INFO: renamed from: io.ktor.http.cio.ChunkedTransferEncodingKt$decodeChunked$2, reason: invalid class name */
    /* JADX INFO: compiled from: ChunkedTransferEncoding.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "io.ktor.http.cio.ChunkedTransferEncodingKt", f = "ChunkedTransferEncoding.kt", i = {0, 0, 0, 1, 1, 1, 2, 2, 2, 2, 3, 3, 3, 3, 4, 4, 4, 4, 5, 5, 5, 5, 6, 6, 6, 7, 7, 7}, l = {64, 65, 67, 71, 72, 73, 80, 80}, m = "decodeChunked", n = {"input", "out", "totalBytesCopied", "input", "out", "totalBytesCopied", "input", "out", "totalBytesCopied", "chunkSize", "input", "out", "totalBytesCopied", "chunkSize", "input", "out", "totalBytesCopied", "chunkSize", "input", "out", "totalBytesCopied", "chunkSize", "input", "out", "totalBytesCopied", "input", "out", "totalBytesCopied"}, s = {"L$0", "L$1", "J$0", "L$0", "L$1", "J$0", "L$0", "L$1", "J$0", "J$1", "L$0", "L$1", "J$0", "J$1", "L$0", "L$1", "J$0", "J$1", "L$0", "L$1", "J$0", "J$1", "L$0", "L$1", "J$0", "L$0", "L$1", "J$0"}, v = 1)
    static final class AnonymousClass2 extends ContinuationImpl {
        long J$0;
        long J$1;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ChunkedTransferEncodingKt.decodeChunked((ByteReadChannel) null, (ByteWriteChannel) null, this);
        }
    }

    /* JADX INFO: renamed from: io.ktor.http.cio.ChunkedTransferEncodingKt$encodeChunked$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ChunkedTransferEncoding.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "io.ktor.http.cio.ChunkedTransferEncodingKt", f = "ChunkedTransferEncoding.kt", i = {0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 3, 3, 4, 4}, l = {244, 204, 209, 215, 215}, m = "encodeChunked", n = {"output", "input", "$this$read$iv", "$i$f$read", "output", "input", "$this$read$iv", "result$iv", "this_$iv$iv", "buffer$iv$iv", "head$iv$iv", "array$iv", "$completion", "source", "$i$f$read", "$i$f$readFromHead", "endExclusive$iv", "start$iv", "$i$a$-readFromHead-ByteReadChannelOperationsKt$read$2$iv", "endIndex", "startIndex", "$i$a$-read-ChunkedTransferEncodingKt$encodeChunked$3", "output", "input", "output", "input", "output", "input"}, s = {"L$0", "L$1", "L$2", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$9", "L$10", "I$0", "I$1", "I$2", "I$3", "I$4", "I$5", "I$6", "I$7", "L$0", "L$1", "L$0", "L$1", "L$0", "L$1"}, v = 1)
    static final class C13982 extends ContinuationImpl {
        int I$0;
        int I$1;
        int I$2;
        int I$3;
        int I$4;
        int I$5;
        int I$6;
        int I$7;
        Object L$0;
        Object L$1;
        Object L$10;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        Object L$8;
        Object L$9;
        int label;
        /* synthetic */ Object result;

        C13982(Continuation<? super C13982> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ChunkedTransferEncodingKt.encodeChunked(null, null, this);
        }
    }

    /* JADX INFO: renamed from: io.ktor.http.cio.ChunkedTransferEncodingKt$parseChunkSize$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ChunkedTransferEncoding.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "io.ktor.http.cio.ChunkedTransferEncodingKt", f = "ChunkedTransferEncoding.kt", i = {0, 0, 0, 0, 0, 0, 0}, l = {137}, m = "parseChunkSize", n = {"input", "buffer", "result", "inExtension", "inQuotes", "afterCr", "i"}, s = {"L$0", "L$1", "J$0", "I$0", "I$1", "I$2", "I$3"}, v = 1)
    static final class C13991 extends ContinuationImpl {
        int I$0;
        int I$1;
        int I$2;
        int I$3;
        long J$0;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C13991(Continuation<? super C13991> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ChunkedTransferEncodingKt.parseChunkSize(null, this);
        }
    }

    /* JADX INFO: renamed from: io.ktor.http.cio.ChunkedTransferEncodingKt$skipCrLf$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ChunkedTransferEncoding.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "io.ktor.http.cio.ChunkedTransferEncodingKt", f = "ChunkedTransferEncoding.kt", i = {0, 1}, l = {85, 86}, m = "skipCrLf", n = {"$this$skipCrLf", "$this$skipCrLf"}, s = {"L$0", "L$0"}, v = 1)
    static final class C14001 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C14001(Continuation<? super C14001> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ChunkedTransferEncodingKt.skipCrLf(null, this);
        }
    }

    /* JADX INFO: renamed from: io.ktor.http.cio.ChunkedTransferEncodingKt$writeChunk$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ChunkedTransferEncoding.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "io.ktor.http.cio.ChunkedTransferEncodingKt", f = "ChunkedTransferEncoding.kt", i = {0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 4, 4, 4, 4, 4}, l = {233, 234, 236, 237, 238}, m = "writeChunk", n = {"$this$writeChunk", "memory", "startIndex", "endIndex", ContentDisposition.Parameters.Size, "$this$writeChunk", "memory", "startIndex", "endIndex", ContentDisposition.Parameters.Size, "$this$writeChunk", "memory", "startIndex", "endIndex", ContentDisposition.Parameters.Size, "$this$writeChunk", "memory", "startIndex", "endIndex", ContentDisposition.Parameters.Size, "$this$writeChunk", "memory", "startIndex", "endIndex", ContentDisposition.Parameters.Size}, s = {"L$0", "L$1", "I$0", "I$1", "I$2", "L$0", "L$1", "I$0", "I$1", "I$2", "L$0", "L$1", "I$0", "I$1", "I$2", "L$0", "L$1", "I$0", "I$1", "I$2", "L$0", "L$1", "I$0", "I$1", "I$2"}, v = 1)
    static final class C14011 extends ContinuationImpl {
        int I$0;
        int I$1;
        int I$2;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C14011(Continuation<? super C14011> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ChunkedTransferEncodingKt.writeChunk(null, null, 0, 0, this);
        }
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "Specify content length if known or pass -1L", replaceWith = @ReplaceWith(expression = "decodeChunked(input, -1L)", imports = {}))
    public static final WriterJob decodeChunked(CoroutineScope coroutineScope, ByteReadChannel input) {
        Intrinsics.checkNotNullParameter(coroutineScope, "<this>");
        Intrinsics.checkNotNullParameter(input, "input");
        return decodeChunked(coroutineScope, input, -1L);
    }

    /* JADX INFO: renamed from: io.ktor.http.cio.ChunkedTransferEncodingKt$decodeChunked$1, reason: invalid class name */
    /* JADX INFO: compiled from: ChunkedTransferEncoding.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lio/ktor/utils/io/WriterScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "io.ktor.http.cio.ChunkedTransferEncodingKt$decodeChunked$1", f = "ChunkedTransferEncoding.kt", i = {0}, l = {47}, m = "invokeSuspend", n = {"$this$writer"}, s = {"L$0"}, v = 1)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<WriterScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ ByteReadChannel $input;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(ByteReadChannel byteReadChannel, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$input = byteReadChannel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$input, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(WriterScope writerScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(writerScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            WriterScope writerScope = (WriterScope) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.L$0 = SpillingKt.nullOutSpilledVariable(writerScope);
                this.label = 1;
                if (ChunkedTransferEncodingKt.decodeChunked(this.$input, writerScope.getChannel(), this) == coroutine_suspended) {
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

    public static final WriterJob decodeChunked(CoroutineScope coroutineScope, ByteReadChannel input, long j) {
        Intrinsics.checkNotNullParameter(coroutineScope, "<this>");
        Intrinsics.checkNotNullParameter(input, "input");
        return ByteWriteChannelOperationsKt.writer$default(coroutineScope, coroutineScope.getJob(), false, (Function2) new AnonymousClass1(input, null), 2, (Object) null);
    }

    /* JADX WARN: Code duplicated, block: B:38:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:41:0x00d8 A[Catch: all -> 0x00b6, TryCatch #1 {all -> 0x00b6, blocks: (B:15:0x005c, B:39:0x00d0, B:41:0x00d8, B:44:0x00e9, B:46:0x00f3, B:49:0x010a, B:52:0x011c, B:55:0x012e, B:18:0x006d, B:21:0x007e, B:24:0x0091, B:27:0x00a2, B:30:0x00b2), top: B:75:0x0023 }] */
    /* JADX WARN: Code duplicated, block: B:43:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:44:0x00e9 A[Catch: all -> 0x00b6, PHI: r2 r5 r7 r10
  0x00e9: PHI (r2v15 io.ktor.utils.io.ByteWriteChannel) = (r2v5 io.ktor.utils.io.ByteWriteChannel), (r2v16 io.ktor.utils.io.ByteWriteChannel) binds: [B:27:0x00a2, B:42:0x00e5] A[DONT_GENERATE, DONT_INLINE]
  0x00e9: PHI (r5v10 long) = (r5v3 long), (r5v11 long) binds: [B:27:0x00a2, B:42:0x00e5] A[DONT_GENERATE, DONT_INLINE]
  0x00e9: PHI (r7v14 io.ktor.utils.io.ByteReadChannel) = (r7v4 io.ktor.utils.io.ByteReadChannel), (r7v15 io.ktor.utils.io.ByteReadChannel) binds: [B:27:0x00a2, B:42:0x00e5] A[DONT_GENERATE, DONT_INLINE]
  0x00e9: PHI (r10v6 java.lang.Object) = (r10v1 java.lang.Object), (r10v14 java.lang.Object) binds: [B:27:0x00a2, B:42:0x00e5] A[DONT_GENERATE, DONT_INLINE], TryCatch #1 {all -> 0x00b6, blocks: (B:15:0x005c, B:39:0x00d0, B:41:0x00d8, B:44:0x00e9, B:46:0x00f3, B:49:0x010a, B:52:0x011c, B:55:0x012e, B:18:0x006d, B:21:0x007e, B:24:0x0091, B:27:0x00a2, B:30:0x00b2), top: B:75:0x0023 }] */
    /* JADX WARN: Code duplicated, block: B:46:0x00f3 A[Catch: all -> 0x00b6, TryCatch #1 {all -> 0x00b6, blocks: (B:15:0x005c, B:39:0x00d0, B:41:0x00d8, B:44:0x00e9, B:46:0x00f3, B:49:0x010a, B:52:0x011c, B:55:0x012e, B:18:0x006d, B:21:0x007e, B:24:0x0091, B:27:0x00a2, B:30:0x00b2), top: B:75:0x0023 }] */
    /* JADX WARN: Code duplicated, block: B:48:0x0108  */
    /* JADX WARN: Code duplicated, block: B:49:0x010a A[Catch: all -> 0x00b6, TryCatch #1 {all -> 0x00b6, blocks: (B:15:0x005c, B:39:0x00d0, B:41:0x00d8, B:44:0x00e9, B:46:0x00f3, B:49:0x010a, B:52:0x011c, B:55:0x012e, B:18:0x006d, B:21:0x007e, B:24:0x0091, B:27:0x00a2, B:30:0x00b2), top: B:75:0x0023 }] */
    /* JADX WARN: Code duplicated, block: B:51:0x011b  */
    /* JADX WARN: Code duplicated, block: B:52:0x011c A[Catch: all -> 0x00b6, PHI: r2 r5 r7 r8
  0x011c: PHI (r2v14 io.ktor.utils.io.ByteWriteChannel) = (r2v9 io.ktor.utils.io.ByteWriteChannel), (r2v15 io.ktor.utils.io.ByteWriteChannel) binds: [B:21:0x007e, B:50:0x0119] A[DONT_GENERATE, DONT_INLINE]
  0x011c: PHI (r5v9 long) = (r5v5 long), (r5v10 long) binds: [B:21:0x007e, B:50:0x0119] A[DONT_GENERATE, DONT_INLINE]
  0x011c: PHI (r7v13 io.ktor.utils.io.ByteReadChannel) = (r7v8 io.ktor.utils.io.ByteReadChannel), (r7v14 io.ktor.utils.io.ByteReadChannel) binds: [B:21:0x007e, B:50:0x0119] A[DONT_GENERATE, DONT_INLINE]
  0x011c: PHI (r8v18 long) = (r8v11 long), (r8v19 long) binds: [B:21:0x007e, B:50:0x0119] A[DONT_GENERATE, DONT_INLINE], TryCatch #1 {all -> 0x00b6, blocks: (B:15:0x005c, B:39:0x00d0, B:41:0x00d8, B:44:0x00e9, B:46:0x00f3, B:49:0x010a, B:52:0x011c, B:55:0x012e, B:18:0x006d, B:21:0x007e, B:24:0x0091, B:27:0x00a2, B:30:0x00b2), top: B:75:0x0023 }] */
    /* JADX WARN: Code duplicated, block: B:54:0x012d  */
    /* JADX WARN: Code duplicated, block: B:55:0x012e A[Catch: all -> 0x00b6, PHI: r2 r5 r7 r8
  0x012e: PHI (r2v13 io.ktor.utils.io.ByteWriteChannel) = (r2v11 io.ktor.utils.io.ByteWriteChannel), (r2v14 io.ktor.utils.io.ByteWriteChannel) binds: [B:18:0x006d, B:53:0x012b] A[DONT_GENERATE, DONT_INLINE]
  0x012e: PHI (r5v8 long) = (r5v6 long), (r5v9 long) binds: [B:18:0x006d, B:53:0x012b] A[DONT_GENERATE, DONT_INLINE]
  0x012e: PHI (r7v12 io.ktor.utils.io.ByteReadChannel) = (r7v10 io.ktor.utils.io.ByteReadChannel), (r7v13 io.ktor.utils.io.ByteReadChannel) binds: [B:18:0x006d, B:53:0x012b] A[DONT_GENERATE, DONT_INLINE]
  0x012e: PHI (r8v17 long) = (r8v12 long), (r8v18 long) binds: [B:18:0x006d, B:53:0x012b] A[DONT_GENERATE, DONT_INLINE], TRY_LEAVE, TryCatch #1 {all -> 0x00b6, blocks: (B:15:0x005c, B:39:0x00d0, B:41:0x00d8, B:44:0x00e9, B:46:0x00f3, B:49:0x010a, B:52:0x011c, B:55:0x012e, B:18:0x006d, B:21:0x007e, B:24:0x0091, B:27:0x00a2, B:30:0x00b2), top: B:75:0x0023 }] */
    /* JADX WARN: Code duplicated, block: B:59:0x0145 A[PHI: r2 r5 r7
  0x0145: PHI (r2v12 io.ktor.utils.io.ByteWriteChannel) = 
  (r2v7 io.ktor.utils.io.ByteWriteChannel)
  (r2v15 io.ktor.utils.io.ByteWriteChannel)
  (r2v16 io.ktor.utils.io.ByteWriteChannel)
 binds: [B:24:0x0091, B:47:0x0106, B:40:0x00d6] A[DONT_GENERATE, DONT_INLINE]
  0x0145: PHI (r5v7 long) = (r5v4 long), (r5v10 long), (r5v11 long) binds: [B:24:0x0091, B:47:0x0106, B:40:0x00d6] A[DONT_GENERATE, DONT_INLINE]
  0x0145: PHI (r7v11 io.ktor.utils.io.ByteReadChannel) = 
  (r7v6 io.ktor.utils.io.ByteReadChannel)
  (r7v14 io.ktor.utils.io.ByteReadChannel)
  (r7v15 io.ktor.utils.io.ByteReadChannel)
 binds: [B:24:0x0091, B:47:0x0106, B:40:0x00d6] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x013d, code lost:
    
        if (r2.flush(r0) == r1) goto L71;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x015a, code lost:
    
        if (r2.flushAndClose(r0) == r1) goto L71;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [int] */
    /* JADX WARN: Type inference failed for: r2v1, types: [io.ktor.utils.io.ByteWriteChannel, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:56:0x013d -> B:58:0x0140). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object decodeChunked(io.ktor.utils.io.ByteReadChannel r8, io.ktor.utils.io.ByteWriteChannel r9, kotlin.coroutines.Continuation<? super kotlin.Unit> r10) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 412
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.http.cio.ChunkedTransferEncodingKt.decodeChunked(io.ktor.utils.io.ByteReadChannel, io.ktor.utils.io.ByteWriteChannel, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0065, code lost:
    
        if (r6 == r1) goto L23;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object skipCrLf(io.ktor.utils.io.ByteReadChannel r5, kotlin.coroutines.Continuation<? super kotlin.Unit> r6) throws java.io.IOException {
        /*
            boolean r0 = r6 instanceof io.ktor.http.cio.ChunkedTransferEncodingKt.C14001
            if (r0 == 0) goto L14
            r0 = r6
            io.ktor.http.cio.ChunkedTransferEncodingKt$skipCrLf$1 r0 = (io.ktor.http.cio.ChunkedTransferEncodingKt.C14001) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r6 = r0.label
            int r6 = r6 - r2
            r0.label = r6
            goto L19
        L14:
            io.ktor.http.cio.ChunkedTransferEncodingKt$skipCrLf$1 r0 = new io.ktor.http.cio.ChunkedTransferEncodingKt$skipCrLf$1
            r0.<init>(r6)
        L19:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L41
            if (r2 == r4) goto L39
            if (r2 != r3) goto L31
            java.lang.Object r5 = r0.L$0
            io.ktor.utils.io.ByteReadChannel r5 = (io.ktor.utils.io.ByteReadChannel) r5
            kotlin.ResultKt.throwOnFailure(r6)
            goto L68
        L31:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L39:
            java.lang.Object r5 = r0.L$0
            io.ktor.utils.io.ByteReadChannel r5 = (io.ktor.utils.io.ByteReadChannel) r5
            kotlin.ResultKt.throwOnFailure(r6)
            goto L4f
        L41:
            kotlin.ResultKt.throwOnFailure(r6)
            r0.L$0 = r5
            r0.label = r4
            java.lang.Object r6 = io.ktor.utils.io.ByteReadChannelOperationsKt.readByte(r5, r0)
            if (r6 != r1) goto L4f
            goto L67
        L4f:
            java.lang.Number r6 = (java.lang.Number) r6
            byte r6 = r6.byteValue()
            r2 = 13
            if (r6 != r2) goto L7d
            java.lang.Object r6 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r5)
            r0.L$0 = r6
            r0.label = r3
            java.lang.Object r6 = io.ktor.utils.io.ByteReadChannelOperationsKt.readByte(r5, r0)
            if (r6 != r1) goto L68
        L67:
            return r1
        L68:
            java.lang.Number r6 = (java.lang.Number) r6
            byte r5 = r6.byteValue()
            r6 = 10
            if (r5 != r6) goto L75
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        L75:
            java.io.IOException r5 = new java.io.IOException
            java.lang.String r6 = "Expected LF"
            r5.<init>(r6)
            throw r5
        L7d:
            java.io.IOException r5 = new java.io.IOException
            java.lang.String r6 = "Expected CR"
            r5.<init>(r6)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.http.cio.ChunkedTransferEncodingKt.skipCrLf(io.ktor.utils.io.ByteReadChannel, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:17:0x005d  */
    /* JADX WARN: Code duplicated, block: B:19:0x0063  */
    /* JADX WARN: Code duplicated, block: B:21:0x007a A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:22:0x007b  */
    /* JADX WARN: Code duplicated, block: B:28:0x0091  */
    /* JADX WARN: Code duplicated, block: B:31:0x009a A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:32:0x009c  */
    /* JADX WARN: Code duplicated, block: B:34:0x00a2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:35:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:36:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:37:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:39:0x00ae A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:40:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:42:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:44:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:46:0x00be  */
    /* JADX WARN: Code duplicated, block: B:48:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:49:0x00c8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:50:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:51:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:53:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:55:0x00d3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:56:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:57:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:59:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:60:0x00df A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:61:0x00e1 A[PHI: r9 r10 r11
  0x00e1: PHI (r9v3 int) = (r9v2 int), (r9v6 int) binds: [B:60:0x00df, B:73:0x0109] A[DONT_GENERATE, DONT_INLINE]
  0x00e1: PHI (r10v4 int) = (r10v2 int), (r10v7 int) binds: [B:60:0x00df, B:73:0x0109] A[DONT_GENERATE, DONT_INLINE]
  0x00e1: PHI (r11v4 long) = (r11v2 long), (r11v7 long) binds: [B:60:0x00df, B:73:0x0109] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:62:0x00e3 A[PHI: r9 r10 r11
  0x00e3: PHI (r9v5 int) = (r9v2 int), (r9v6 int) binds: [B:60:0x00df, B:73:0x0109] A[DONT_GENERATE, DONT_INLINE]
  0x00e3: PHI (r10v6 int) = (r10v2 int), (r10v7 int) binds: [B:60:0x00df, B:73:0x0109] A[DONT_GENERATE, DONT_INLINE]
  0x00e3: PHI (r11v6 long) = (r11v2 long), (r11v7 long) binds: [B:60:0x00df, B:73:0x0109] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:64:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:66:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:67:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:70:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:72:0x0103  */
    /* JADX WARN: Code duplicated, block: B:75:0x010c  */
    /* JADX WARN: Code duplicated, block: B:77:0x0114  */
    /* JADX WARN: Code duplicated, block: B:79:0x013a  */
    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x007b -> B:23:0x0081). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:28:0x0091 -> B:29:0x0092). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:55:0x00d3
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object parseChunkSize(io.ktor.utils.io.ByteReadChannel r23, kotlin.coroutines.Continuation<? super java.lang.Long> r24) {
        /*
            Method dump skipped, instruction units count: 322
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.http.cio.ChunkedTransferEncodingKt.parseChunkSize(io.ktor.utils.io.ByteReadChannel, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: renamed from: io.ktor.http.cio.ChunkedTransferEncodingKt$encodeChunked$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ChunkedTransferEncoding.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lio/ktor/utils/io/ReaderScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "io.ktor.http.cio.ChunkedTransferEncodingKt$encodeChunked$1", f = "ChunkedTransferEncoding.kt", i = {0}, l = {191}, m = "invokeSuspend", n = {"$this$reader"}, s = {"L$0"}, v = 1)
    static final class C13971 extends SuspendLambda implements Function2<ReaderScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ ByteWriteChannel $output;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C13971(ByteWriteChannel byteWriteChannel, Continuation<? super C13971> continuation) {
            super(2, continuation);
            this.$output = byteWriteChannel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C13971 c13971 = new C13971(this.$output, continuation);
            c13971.L$0 = obj;
            return c13971;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ReaderScope readerScope, Continuation<? super Unit> continuation) {
            return ((C13971) create(readerScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            ReaderScope readerScope = (ReaderScope) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.L$0 = SpillingKt.nullOutSpilledVariable(readerScope);
                this.label = 1;
                if (ChunkedTransferEncodingKt.encodeChunked(this.$output, readerScope.getChannel(), this) == coroutine_suspended) {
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

    public static final ReaderJob encodeChunked(ByteWriteChannel output, CoroutineContext coroutineContext) {
        Intrinsics.checkNotNullParameter(output, "output");
        Intrinsics.checkNotNullParameter(coroutineContext, "coroutineContext");
        return ByteReadChannelOperationsKt.reader((CoroutineScope) GlobalScope.INSTANCE, coroutineContext, false, (Function2<? super ReaderScope, ? super Continuation<? super Unit>, ? extends Object>) new C13971(output, null));
    }

    /* JADX WARN: Code duplicated, block: B:118:0x01ec A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:119:0x00dd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:121:? A[LOOP:0: B:114:0x00d1->B:121:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:37:0x00d7 A[Catch: all -> 0x01e6, TRY_ENTER, TryCatch #2 {all -> 0x01e6, blocks: (B:59:0x01a2, B:62:0x01b0, B:64:0x01b6, B:65:0x01bb, B:66:0x01c2, B:67:0x01c3, B:68:0x01ca, B:69:0x01cb, B:37:0x00d7, B:39:0x00dd, B:41:0x00e7), top: B:107:0x01a2 }] */
    /* JADX WARN: Code duplicated, block: B:41:0x00e7 A[Catch: all -> 0x01e6, TRY_LEAVE, TryCatch #2 {all -> 0x01e6, blocks: (B:59:0x01a2, B:62:0x01b0, B:64:0x01b6, B:65:0x01bb, B:66:0x01c2, B:67:0x01c3, B:68:0x01ca, B:69:0x01cb, B:37:0x00d7, B:39:0x00dd, B:41:0x00e7), top: B:107:0x01a2 }] */
    /* JADX WARN: Code duplicated, block: B:44:0x0109  */
    /* JADX WARN: Code duplicated, block: B:46:0x0113  */
    /* JADX WARN: Code duplicated, block: B:49:0x011b A[Catch: all -> 0x01e2, TryCatch #0 {all -> 0x01e2, blocks: (B:47:0x0115, B:49:0x011b, B:51:0x0130, B:53:0x0149, B:54:0x0150, B:71:0x01d3, B:72:0x01de), top: B:103:0x0115 }] */
    /* JADX WARN: Code duplicated, block: B:51:0x0130 A[Catch: all -> 0x01e2, TryCatch #0 {all -> 0x01e2, blocks: (B:47:0x0115, B:49:0x011b, B:51:0x0130, B:53:0x0149, B:54:0x0150, B:71:0x01d3, B:72:0x01de), top: B:103:0x0115 }] */
    /* JADX WARN: Code duplicated, block: B:53:0x0149 A[Catch: all -> 0x01e2, TryCatch #0 {all -> 0x01e2, blocks: (B:47:0x0115, B:49:0x011b, B:51:0x0130, B:53:0x0149, B:54:0x0150, B:71:0x01d3, B:72:0x01de), top: B:103:0x0115 }] */
    /* JADX WARN: Code duplicated, block: B:54:0x0150 A[Catch: all -> 0x01e2, TRY_LEAVE, TryCatch #0 {all -> 0x01e2, blocks: (B:47:0x0115, B:49:0x011b, B:51:0x0130, B:53:0x0149, B:54:0x0150, B:71:0x01d3, B:72:0x01de), top: B:103:0x0115 }] */
    /* JADX WARN: Code duplicated, block: B:57:0x0194  */
    /* JADX WARN: Code duplicated, block: B:61:0x01ae  */
    /* JADX WARN: Code duplicated, block: B:62:0x01b0 A[Catch: all -> 0x01e6, TryCatch #2 {all -> 0x01e6, blocks: (B:59:0x01a2, B:62:0x01b0, B:64:0x01b6, B:65:0x01bb, B:66:0x01c2, B:67:0x01c3, B:68:0x01ca, B:69:0x01cb, B:37:0x00d7, B:39:0x00dd, B:41:0x00e7), top: B:107:0x01a2 }] */
    /* JADX WARN: Code duplicated, block: B:64:0x01b6 A[Catch: all -> 0x01e6, TryCatch #2 {all -> 0x01e6, blocks: (B:59:0x01a2, B:62:0x01b0, B:64:0x01b6, B:65:0x01bb, B:66:0x01c2, B:67:0x01c3, B:68:0x01ca, B:69:0x01cb, B:37:0x00d7, B:39:0x00dd, B:41:0x00e7), top: B:107:0x01a2 }] */
    /* JADX WARN: Code duplicated, block: B:65:0x01bb A[Catch: all -> 0x01e6, TryCatch #2 {all -> 0x01e6, blocks: (B:59:0x01a2, B:62:0x01b0, B:64:0x01b6, B:65:0x01bb, B:66:0x01c2, B:67:0x01c3, B:68:0x01ca, B:69:0x01cb, B:37:0x00d7, B:39:0x00dd, B:41:0x00e7), top: B:107:0x01a2 }] */
    /* JADX WARN: Code duplicated, block: B:67:0x01c3 A[Catch: all -> 0x01e6, TryCatch #2 {all -> 0x01e6, blocks: (B:59:0x01a2, B:62:0x01b0, B:64:0x01b6, B:65:0x01bb, B:66:0x01c2, B:67:0x01c3, B:68:0x01ca, B:69:0x01cb, B:37:0x00d7, B:39:0x00dd, B:41:0x00e7), top: B:107:0x01a2 }] */
    /* JADX WARN: Code duplicated, block: B:71:0x01d3 A[Catch: all -> 0x01e2, TRY_ENTER, TryCatch #0 {all -> 0x01e2, blocks: (B:47:0x0115, B:49:0x011b, B:51:0x0130, B:53:0x0149, B:54:0x0150, B:71:0x01d3, B:72:0x01de), top: B:103:0x0115 }] */
    /* JADX WARN: Code duplicated, block: B:73:0x01df  */
    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    /* JADX WARN: Code duplicated, block: B:84:0x021b  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:53:0x0149 -> B:107:0x01a2). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:57:0x0194 -> B:58:0x019c). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:73:0x01df -> B:114:0x00d1). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:67:0x01c3
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object encodeChunked(io.ktor.utils.io.ByteWriteChannel r21, io.ktor.utils.io.ByteReadChannel r22, kotlin.coroutines.Continuation<? super kotlin.Unit> r23) {
        /*
            Method dump skipped, instruction units count: 627
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.http.cio.ChunkedTransferEncodingKt.encodeChunked(io.ktor.utils.io.ByteWriteChannel, io.ktor.utils.io.ByteReadChannel, kotlin.coroutines.Continuation):java.lang.Object");
    }

    private static final void rethrowCloseCause(ByteReadChannel byteReadChannel) throws Throwable {
        Throwable closedCause = byteReadChannel instanceof ByteChannel ? ((ByteChannel) byteReadChannel).getClosedCause() : null;
        if (closedCause != null) {
            throw closedCause;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:20:0x0072 A[PHI: r1 r9 r10 r11 r12
  0x0072: PHI (r1v7 io.ktor.utils.io.ByteWriteChannel) = (r1v6 io.ktor.utils.io.ByteWriteChannel), (r1v14 io.ktor.utils.io.ByteWriteChannel) binds: [B:31:0x00e1, B:19:0x0061] A[DONT_GENERATE, DONT_INLINE]
  0x0072: PHI (r9v4 int) = (r9v3 int), (r9v11 int) binds: [B:31:0x00e1, B:19:0x0061] A[DONT_GENERATE, DONT_INLINE]
  0x0072: PHI (r10v4 int) = (r10v3 int), (r10v10 int) binds: [B:31:0x00e1, B:19:0x0061] A[DONT_GENERATE, DONT_INLINE]
  0x0072: PHI (r11v3 int) = (r11v2 int), (r11v7 int) binds: [B:31:0x00e1, B:19:0x0061] A[DONT_GENERATE, DONT_INLINE]
  0x0072: PHI (r12v4 byte[]) = (r12v3 byte[]), (r12v11 byte[]) binds: [B:31:0x00e1, B:19:0x0061] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:36:0x0101 A[PHI: r1 r9 r10 r11 r12
  0x0101: PHI (r1v8 io.ktor.utils.io.ByteWriteChannel) = (r1v7 io.ktor.utils.io.ByteWriteChannel), (r1v16 io.ktor.utils.io.ByteWriteChannel) binds: [B:34:0x00fe, B:18:0x004e] A[DONT_GENERATE, DONT_INLINE]
  0x0101: PHI (r9v5 int) = (r9v4 int), (r9v12 int) binds: [B:34:0x00fe, B:18:0x004e] A[DONT_GENERATE, DONT_INLINE]
  0x0101: PHI (r10v5 int) = (r10v4 int), (r10v11 int) binds: [B:34:0x00fe, B:18:0x004e] A[DONT_GENERATE, DONT_INLINE]
  0x0101: PHI (r11v4 int) = (r11v3 int), (r11v8 int) binds: [B:34:0x00fe, B:18:0x004e] A[DONT_GENERATE, DONT_INLINE]
  0x0101: PHI (r12v5 byte[]) = (r12v4 byte[]), (r12v13 byte[]) binds: [B:34:0x00fe, B:18:0x004e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0119, code lost:
    
        if (r1.flush(r5) == r0) goto L38;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object writeChunk(io.ktor.utils.io.ByteWriteChannel r9, byte[] r10, int r11, int r12, kotlin.coroutines.Continuation<? super java.lang.Integer> r13) {
        /*
            Method dump skipped, instruction units count: 289
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.http.cio.ChunkedTransferEncodingKt.writeChunk(io.ktor.utils.io.ByteWriteChannel, byte[], int, int, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
