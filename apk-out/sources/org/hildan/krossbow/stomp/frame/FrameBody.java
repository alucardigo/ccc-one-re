package org.hildan.krossbow.stomp.frame;

import io.ktor.http.auth.HttpAuthHeader;
import java.nio.charset.Charset;
import java.nio.charset.CharsetDecoder;
import java.util.Arrays;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.hildan.krossbow.stomp.charsets.CharsetsJvmKt;

/* JADX INFO: compiled from: FrameBody.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\b\tB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003R\u0012\u0010\u0004\u001a\u00020\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007\u0082\u0001\u0002\n\u000b¨\u0006\f"}, d2 = {"Lorg/hildan/krossbow/stomp/frame/FrameBody;", "", "<init>", "()V", "bytes", "", "getBytes", "()[B", "Text", "Binary", "Lorg/hildan/krossbow/stomp/frame/FrameBody$Binary;", "Lorg/hildan/krossbow/stomp/frame/FrameBody$Text;", "FrameworkStompClient"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class FrameBody {
    public /* synthetic */ FrameBody(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public abstract byte[] getBytes();

    private FrameBody() {
    }

    /* JADX INFO: compiled from: FrameBody.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B\u0011\b\u0016\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\u0004\u0010\bJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÖ\u0083\u0004J\n\u0010\u0016\u001a\u00020\u0017HÖ\u0081\u0004J\n\u0010\u0018\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u001b\u0010\u000b\u001a\u00020\u00078VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\f\u0010\r¨\u0006\u0019"}, d2 = {"Lorg/hildan/krossbow/stomp/frame/FrameBody$Text;", "Lorg/hildan/krossbow/stomp/frame/FrameBody;", "text", "", "<init>", "(Ljava/lang/String;)V", "utf8Bytes", "", "([B)V", "getText", "()Ljava/lang/String;", "bytes", "getBytes", "()[B", "bytes$delegate", "Lkotlin/Lazy;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "FrameworkStompClient"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Text extends FrameBody {

        /* JADX INFO: renamed from: bytes$delegate, reason: from kotlin metadata */
        private final Lazy bytes;
        private final String text;

        public static /* synthetic */ Text copy$default(Text text, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = text.text;
            }
            return text.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getText() {
            return this.text;
        }

        public final Text copy(String text) {
            Intrinsics.checkNotNullParameter(text, "text");
            return new Text(text);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Text) && Intrinsics.areEqual(this.text, ((Text) other).text);
        }

        public int hashCode() {
            return this.text.hashCode();
        }

        public String toString() {
            return "Text(text=" + this.text + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Text(String text) {
            super(null);
            Intrinsics.checkNotNullParameter(text, "text");
            this.text = text;
            this.bytes = LazyKt.lazy(new Function0() { // from class: org.hildan.krossbow.stomp.frame.FrameBody$Text$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return StringsKt.encodeToByteArray(this.f$0.text);
                }
            });
        }

        public final String getText() {
            return this.text;
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public Text(byte[] utf8Bytes) {
            this(StringsKt.decodeToString(utf8Bytes));
            Intrinsics.checkNotNullParameter(utf8Bytes, "utf8Bytes");
        }

        @Override // org.hildan.krossbow.stomp.frame.FrameBody
        public byte[] getBytes() {
            return (byte[]) this.bytes.getValue();
        }
    }

    /* JADX INFO: compiled from: FrameBody.kt */
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\b\u001a\u00020\t2\n\u0010\n\u001a\u00060\u000bj\u0002`\fH\u0000¢\u0006\u0002\b\rJ\u0014\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0096\u0082\u0004J\n\u0010\u0012\u001a\u00020\u0013H\u0096\u0080\u0004J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\n\u0010\u0016\u001a\u00020\tHÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0017"}, d2 = {"Lorg/hildan/krossbow/stomp/frame/FrameBody$Binary;", "Lorg/hildan/krossbow/stomp/frame/FrameBody;", "bytes", "", "<init>", "([B)V", "getBytes", "()[B", "decodeAsText", "", HttpAuthHeader.Parameters.Charset, "Ljava/nio/charset/Charset;", "Lorg/hildan/krossbow/stomp/charsets/Charset;", "decodeAsText$FrameworkStompClient", "equals", "", "other", "", "hashCode", "", "component1", "copy", "toString", "FrameworkStompClient"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Binary extends FrameBody {
        private final byte[] bytes;

        public static /* synthetic */ Binary copy$default(Binary binary, byte[] bArr, int i, Object obj) {
            if ((i & 1) != 0) {
                bArr = binary.bytes;
            }
            return binary.copy(bArr);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final byte[] getBytes() {
            return this.bytes;
        }

        public final Binary copy(byte[] bytes) {
            Intrinsics.checkNotNullParameter(bytes, "bytes");
            return new Binary(bytes);
        }

        public String toString() {
            return "Binary(bytes=" + Arrays.toString(this.bytes) + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Binary(byte[] bytes) {
            super(null);
            Intrinsics.checkNotNullParameter(bytes, "bytes");
            this.bytes = bytes;
        }

        @Override // org.hildan.krossbow.stomp.frame.FrameBody
        public byte[] getBytes() {
            return this.bytes;
        }

        public final String decodeAsText$FrameworkStompClient(Charset charset) {
            Intrinsics.checkNotNullParameter(charset, "charset");
            CharsetDecoder charsetDecoderNewDecoder = charset.newDecoder();
            Intrinsics.checkNotNullExpressionValue(charsetDecoderNewDecoder, "newDecoder(...)");
            return CharsetsJvmKt.decode(charsetDecoderNewDecoder, getBytes());
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (other == null || getClass() != other.getClass()) {
                return false;
            }
            return Arrays.equals(getBytes(), ((Binary) other).getBytes());
        }

        public int hashCode() {
            return Arrays.hashCode(getBytes());
        }
    }
}
