package io.ktor.http.cio;

import io.ktor.utils.io.ByteReadChannel;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Deferred;
import kotlinx.io.Source;

/* JADX INFO: compiled from: Multipart.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\b\t\nB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H'¢\u0006\u0004\b\u0005\u0010\u0003J\u0010\u0010\u0006\u001a\u00020\u0004H¦@¢\u0006\u0004\b\u0006\u0010\u0007\u0082\u0001\u0003\u000b\f\r¨\u0006\u000e"}, d2 = {"Lio/ktor/http/cio/MultipartEvent;", "", "<init>", "()V", "", "release", "releaseSuspend", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Preamble", "MultipartPart", "Epilogue", "Lio/ktor/http/cio/MultipartEvent$Epilogue;", "Lio/ktor/http/cio/MultipartEvent$MultipartPart;", "Lio/ktor/http/cio/MultipartEvent$Preamble;", "ktor-http-cio"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class MultipartEvent {
    public /* synthetic */ MultipartEvent(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    @Deprecated(level = DeprecationLevel.WARNING, message = "Use releaseSuspend instead")
    public abstract void release();

    public abstract Object releaseSuspend(Continuation<? super Unit> continuation);

    private MultipartEvent() {
    }

    /* JADX INFO: compiled from: Multipart.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0006H\u0096@¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lio/ktor/http/cio/MultipartEvent$Preamble;", "Lio/ktor/http/cio/MultipartEvent;", "Lkotlinx/io/Source;", "body", "<init>", "(Lkotlinx/io/Source;)V", "", "release", "()V", "releaseSuspend", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlinx/io/Source;", "getBody", "()Lkotlinx/io/Source;", "ktor-http-cio"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Preamble extends MultipartEvent {
        private final Source body;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Preamble(Source body) {
            super(null);
            Intrinsics.checkNotNullParameter(body, "body");
            this.body = body;
        }

        public final Source getBody() {
            return this.body;
        }

        @Override // io.ktor.http.cio.MultipartEvent
        public void release() {
            this.body.close();
        }

        @Override // io.ktor.http.cio.MultipartEvent
        public Object releaseSuspend(Continuation<? super Unit> continuation) {
            this.body.close();
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: Multipart.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u000b\u0018\u00002\u00020\u0001B\u001d\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0017¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\tH\u0096@¢\u0006\u0004\b\f\u0010\rR\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lio/ktor/http/cio/MultipartEvent$MultipartPart;", "Lio/ktor/http/cio/MultipartEvent;", "Lkotlinx/coroutines/Deferred;", "Lio/ktor/http/cio/HttpHeadersMap;", "headers", "Lio/ktor/utils/io/ByteReadChannel;", "body", "<init>", "(Lkotlinx/coroutines/Deferred;Lio/ktor/utils/io/ByteReadChannel;)V", "", "release", "()V", "releaseSuspend", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlinx/coroutines/Deferred;", "getHeaders", "()Lkotlinx/coroutines/Deferred;", "Lio/ktor/utils/io/ByteReadChannel;", "getBody", "()Lio/ktor/utils/io/ByteReadChannel;", "ktor-http-cio"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class MultipartPart extends MultipartEvent {
        private final ByteReadChannel body;
        private final Deferred<HttpHeadersMap> headers;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MultipartPart(Deferred<HttpHeadersMap> headers, ByteReadChannel body) {
            super(null);
            Intrinsics.checkNotNullParameter(headers, "headers");
            Intrinsics.checkNotNullParameter(body, "body");
            this.headers = headers;
            this.body = body;
        }

        public final Deferred<HttpHeadersMap> getHeaders() {
            return this.headers;
        }

        public final ByteReadChannel getBody() {
            return this.body;
        }

        @Override // io.ktor.http.cio.MultipartEvent
        @Deprecated(level = DeprecationLevel.WARNING, message = "Use releaseSuspend instead")
        public void release() {
            this.headers.invokeOnCompletion(new Function1() { // from class: io.ktor.http.cio.MultipartEvent$MultipartPart$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return MultipartEvent.MultipartPart.release$lambda$0(this.f$0, (Throwable) obj);
                }
            });
            MultipartJvmAndPosixKt.discardBlocking(this.body);
        }

        static final Unit release$lambda$0(MultipartPart multipartPart, Throwable th) {
            if (th == null) {
                multipartPart.headers.getCompleted().release();
            }
            return Unit.INSTANCE;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0014  */
        /* JADX WARN: Code restructure failed: missing block: B:27:0x0067, code lost:
        
            if (io.ktor.utils.io.ByteReadChannelOperationsKt.discard$default(r1, 0, r4, 1, null) == r7) goto L33;
         */
        @Override // io.ktor.http.cio.MultipartEvent
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public java.lang.Object releaseSuspend(kotlin.coroutines.Continuation<? super kotlin.Unit> r9) throws java.lang.Throwable {
            /*
                r8 = this;
                boolean r0 = r9 instanceof io.ktor.http.cio.MultipartEvent$MultipartPart$releaseSuspend$1
                if (r0 == 0) goto L14
                r0 = r9
                io.ktor.http.cio.MultipartEvent$MultipartPart$releaseSuspend$1 r0 = (io.ktor.http.cio.MultipartEvent$MultipartPart$releaseSuspend$1) r0
                int r1 = r0.label
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r1 = r1 & r2
                if (r1 == 0) goto L14
                int r9 = r0.label
                int r9 = r9 - r2
                r0.label = r9
                goto L19
            L14:
                io.ktor.http.cio.MultipartEvent$MultipartPart$releaseSuspend$1 r0 = new io.ktor.http.cio.MultipartEvent$MultipartPart$releaseSuspend$1
                r0.<init>(r8, r9)
            L19:
                r4 = r0
                java.lang.Object r9 = r4.result
                java.lang.Object r7 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r0 = r4.label
                r1 = 3
                r2 = 2
                r3 = 1
                if (r0 == 0) goto L48
                if (r0 == r3) goto L41
                if (r0 == r2) goto L3d
                if (r0 == r1) goto L35
                java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
                r8.<init>(r9)
                throw r8
            L35:
                java.lang.Object r8 = r4.L$0
                java.lang.Throwable r8 = (java.lang.Throwable) r8
                kotlin.ResultKt.throwOnFailure(r9)
                goto L80
            L3d:
                kotlin.ResultKt.throwOnFailure(r9)
                goto L6a
            L41:
                kotlin.ResultKt.throwOnFailure(r9)     // Catch: java.lang.Throwable -> L45
                goto L56
            L45:
                r0 = move-exception
                r9 = r0
                goto L6d
            L48:
                kotlin.ResultKt.throwOnFailure(r9)
                kotlinx.coroutines.Deferred<io.ktor.http.cio.HttpHeadersMap> r9 = r8.headers     // Catch: java.lang.Throwable -> L45
                r4.label = r3     // Catch: java.lang.Throwable -> L45
                java.lang.Object r9 = r9.await(r4)     // Catch: java.lang.Throwable -> L45
                if (r9 != r7) goto L56
                goto L7e
            L56:
                io.ktor.http.cio.HttpHeadersMap r9 = (io.ktor.http.cio.HttpHeadersMap) r9     // Catch: java.lang.Throwable -> L45
                r9.release()     // Catch: java.lang.Throwable -> L45
                io.ktor.utils.io.ByteReadChannel r1 = r8.body
                r4.label = r2
                r2 = 0
                r5 = 1
                r6 = 0
                java.lang.Object r8 = io.ktor.utils.io.ByteReadChannelOperationsKt.discard$default(r1, r2, r4, r5, r6)
                if (r8 != r7) goto L6a
                goto L7e
            L6a:
                kotlin.Unit r8 = kotlin.Unit.INSTANCE
                return r8
            L6d:
                io.ktor.utils.io.ByteReadChannel r8 = r8.body
                r4.L$0 = r9
                r4.label = r1
                r2 = 0
                r5 = 1
                r6 = 0
                r1 = r8
                java.lang.Object r8 = io.ktor.utils.io.ByteReadChannelOperationsKt.discard$default(r1, r2, r4, r5, r6)
                if (r8 != r7) goto L7f
            L7e:
                return r7
            L7f:
                r8 = r9
            L80:
                throw r8
            */
            throw new UnsupportedOperationException("Method not decompiled: io.ktor.http.cio.MultipartEvent.MultipartPart.releaseSuspend(kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    /* JADX INFO: compiled from: Multipart.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0006H\u0096@¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lio/ktor/http/cio/MultipartEvent$Epilogue;", "Lio/ktor/http/cio/MultipartEvent;", "Lkotlinx/io/Source;", "body", "<init>", "(Lkotlinx/io/Source;)V", "", "release", "()V", "releaseSuspend", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlinx/io/Source;", "getBody", "()Lkotlinx/io/Source;", "ktor-http-cio"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Epilogue extends MultipartEvent {
        private final Source body;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Epilogue(Source body) {
            super(null);
            Intrinsics.checkNotNullParameter(body, "body");
            this.body = body;
        }

        public final Source getBody() {
            return this.body;
        }

        @Override // io.ktor.http.cio.MultipartEvent
        public void release() {
            this.body.close();
        }

        @Override // io.ktor.http.cio.MultipartEvent
        public Object releaseSuspend(Continuation<? super Unit> continuation) {
            this.body.close();
            return Unit.INSTANCE;
        }
    }
}
