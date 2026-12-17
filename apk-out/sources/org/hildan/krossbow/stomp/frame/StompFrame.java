package org.hildan.krossbow.stomp.frame;

import com.cccis.cccone.constants.EventNames;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.hildan.krossbow.stomp.headers.StompAbortHeaders;
import org.hildan.krossbow.stomp.headers.StompAckHeaders;
import org.hildan.krossbow.stomp.headers.StompBeginHeaders;
import org.hildan.krossbow.stomp.headers.StompCommitHeaders;
import org.hildan.krossbow.stomp.headers.StompConnectHeaders;
import org.hildan.krossbow.stomp.headers.StompConnectedHeaders;
import org.hildan.krossbow.stomp.headers.StompDisconnectHeaders;
import org.hildan.krossbow.stomp.headers.StompErrorHeaders;
import org.hildan.krossbow.stomp.headers.StompHeaders;
import org.hildan.krossbow.stomp.headers.StompMessageHeaders;
import org.hildan.krossbow.stomp.headers.StompNackHeaders;
import org.hildan.krossbow.stomp.headers.StompReceiptHeaders;
import org.hildan.krossbow.stomp.headers.StompSendHeaders;
import org.hildan.krossbow.stomp.headers.StompSubscribeHeaders;
import org.hildan.krossbow.stomp.headers.StompUnsubscribeHeaders;

/* JADX INFO: compiled from: StompFrame.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000 %2\u00020\u0001:\u0010\u0016\u0017\u0018\u0019\u001a\u001b\u001c\u001d\u001e\u001f !\"#$%B%\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u001b\u0010\u0010\u001a\u00020\u00118FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0012\u0010\u0013\u0082\u0001\u000f&'()*+,-./01234¨\u00065"}, d2 = {"Lorg/hildan/krossbow/stomp/frame/StompFrame;", "", "command", "Lorg/hildan/krossbow/stomp/frame/StompCommand;", "headers", "Lorg/hildan/krossbow/stomp/headers/StompHeaders;", "body", "Lorg/hildan/krossbow/stomp/frame/FrameBody;", "<init>", "(Lorg/hildan/krossbow/stomp/frame/StompCommand;Lorg/hildan/krossbow/stomp/headers/StompHeaders;Lorg/hildan/krossbow/stomp/frame/FrameBody;)V", "getCommand", "()Lorg/hildan/krossbow/stomp/frame/StompCommand;", "getHeaders", "()Lorg/hildan/krossbow/stomp/headers/StompHeaders;", "getBody", "()Lorg/hildan/krossbow/stomp/frame/FrameBody;", "bodyAsText", "", "getBodyAsText", "()Ljava/lang/String;", "bodyAsText$delegate", "Lkotlin/Lazy;", "Stomp", "Connect", "Connected", "Send", "Subscribe", "Unsubscribe", "Message", "Receipt", "Ack", "Nack", "Begin", "Commit", "Abort", "Disconnect", EventNames.Categories.EVENT_CATEGORY_NAME_ERROR, "Companion", "Lorg/hildan/krossbow/stomp/frame/StompFrame$Abort;", "Lorg/hildan/krossbow/stomp/frame/StompFrame$Ack;", "Lorg/hildan/krossbow/stomp/frame/StompFrame$Begin;", "Lorg/hildan/krossbow/stomp/frame/StompFrame$Commit;", "Lorg/hildan/krossbow/stomp/frame/StompFrame$Connect;", "Lorg/hildan/krossbow/stomp/frame/StompFrame$Connected;", "Lorg/hildan/krossbow/stomp/frame/StompFrame$Disconnect;", "Lorg/hildan/krossbow/stomp/frame/StompFrame$Error;", "Lorg/hildan/krossbow/stomp/frame/StompFrame$Message;", "Lorg/hildan/krossbow/stomp/frame/StompFrame$Nack;", "Lorg/hildan/krossbow/stomp/frame/StompFrame$Receipt;", "Lorg/hildan/krossbow/stomp/frame/StompFrame$Send;", "Lorg/hildan/krossbow/stomp/frame/StompFrame$Stomp;", "Lorg/hildan/krossbow/stomp/frame/StompFrame$Subscribe;", "Lorg/hildan/krossbow/stomp/frame/StompFrame$Unsubscribe;", "FrameworkStompClient"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class StompFrame {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final FrameBody body;

    /* JADX INFO: renamed from: bodyAsText$delegate, reason: from kotlin metadata */
    private final Lazy bodyAsText;
    private final StompCommand command;
    private final StompHeaders headers;

    public /* synthetic */ StompFrame(StompCommand stompCommand, StompHeaders stompHeaders, FrameBody frameBody, DefaultConstructorMarker defaultConstructorMarker) {
        this(stompCommand, stompHeaders, frameBody);
    }

    private StompFrame(StompCommand stompCommand, StompHeaders stompHeaders, FrameBody frameBody) {
        this.command = stompCommand;
        this.headers = stompHeaders;
        this.body = frameBody;
        this.bodyAsText = LazyKt.lazy(new Function0() { // from class: org.hildan.krossbow.stomp.frame.StompFrame$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return StompFrame.bodyAsText_delegate$lambda$0(this.f$0);
            }
        });
    }

    public /* synthetic */ StompFrame(StompCommand stompCommand, StompHeaders stompHeaders, FrameBody frameBody, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(stompCommand, stompHeaders, (i & 4) != 0 ? null : frameBody, null);
    }

    public final StompCommand getCommand() {
        return this.command;
    }

    public StompHeaders getHeaders() {
        return this.headers;
    }

    public FrameBody getBody() {
        return this.body;
    }

    static final String bodyAsText_delegate$lambda$0(StompFrame stompFrame) {
        String strAsText;
        FrameBody body = stompFrame.getBody();
        return (body == null || (strAsText = StompFrameKt.asText(body, stompFrame.getHeaders().getContentType())) == null) ? "" : strAsText;
    }

    public final String getBodyAsText() {
        return (String) this.bodyAsText.getValue();
    }

    /* JADX INFO: compiled from: StompFrame.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lorg/hildan/krossbow/stomp/frame/StompFrame$Stomp;", "Lorg/hildan/krossbow/stomp/frame/StompFrame;", "headers", "Lorg/hildan/krossbow/stomp/headers/StompConnectHeaders;", "<init>", "(Lorg/hildan/krossbow/stomp/headers/StompConnectHeaders;)V", "getHeaders", "()Lorg/hildan/krossbow/stomp/headers/StompConnectHeaders;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "FrameworkStompClient"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Stomp extends StompFrame {
        private final StompConnectHeaders headers;

        public static /* synthetic */ Stomp copy$default(Stomp stomp, StompConnectHeaders stompConnectHeaders, int i, Object obj) {
            if ((i & 1) != 0) {
                stompConnectHeaders = stomp.headers;
            }
            return stomp.copy(stompConnectHeaders);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final StompConnectHeaders getHeaders() {
            return this.headers;
        }

        public final Stomp copy(StompConnectHeaders headers) {
            Intrinsics.checkNotNullParameter(headers, "headers");
            return new Stomp(headers);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Stomp) && Intrinsics.areEqual(this.headers, ((Stomp) other).headers);
        }

        public int hashCode() {
            return this.headers.hashCode();
        }

        public String toString() {
            return "Stomp(headers=" + this.headers + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Stomp(StompConnectHeaders headers) {
            super(StompCommand.STOMP, headers, null, 4, null);
            Intrinsics.checkNotNullParameter(headers, "headers");
            this.headers = headers;
        }

        @Override // org.hildan.krossbow.stomp.frame.StompFrame
        public StompConnectHeaders getHeaders() {
            return this.headers;
        }
    }

    /* JADX INFO: compiled from: StompFrame.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lorg/hildan/krossbow/stomp/frame/StompFrame$Connect;", "Lorg/hildan/krossbow/stomp/frame/StompFrame;", "headers", "Lorg/hildan/krossbow/stomp/headers/StompConnectHeaders;", "<init>", "(Lorg/hildan/krossbow/stomp/headers/StompConnectHeaders;)V", "getHeaders", "()Lorg/hildan/krossbow/stomp/headers/StompConnectHeaders;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "FrameworkStompClient"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Connect extends StompFrame {
        private final StompConnectHeaders headers;

        public static /* synthetic */ Connect copy$default(Connect connect, StompConnectHeaders stompConnectHeaders, int i, Object obj) {
            if ((i & 1) != 0) {
                stompConnectHeaders = connect.headers;
            }
            return connect.copy(stompConnectHeaders);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final StompConnectHeaders getHeaders() {
            return this.headers;
        }

        public final Connect copy(StompConnectHeaders headers) {
            Intrinsics.checkNotNullParameter(headers, "headers");
            return new Connect(headers);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Connect) && Intrinsics.areEqual(this.headers, ((Connect) other).headers);
        }

        public int hashCode() {
            return this.headers.hashCode();
        }

        public String toString() {
            return "Connect(headers=" + this.headers + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Connect(StompConnectHeaders headers) {
            super(StompCommand.CONNECT, headers, null, 4, null);
            Intrinsics.checkNotNullParameter(headers, "headers");
            this.headers = headers;
        }

        @Override // org.hildan.krossbow.stomp.frame.StompFrame
        public StompConnectHeaders getHeaders() {
            return this.headers;
        }
    }

    /* JADX INFO: compiled from: StompFrame.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lorg/hildan/krossbow/stomp/frame/StompFrame$Connected;", "Lorg/hildan/krossbow/stomp/frame/StompFrame;", "headers", "Lorg/hildan/krossbow/stomp/headers/StompConnectedHeaders;", "<init>", "(Lorg/hildan/krossbow/stomp/headers/StompConnectedHeaders;)V", "getHeaders", "()Lorg/hildan/krossbow/stomp/headers/StompConnectedHeaders;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "FrameworkStompClient"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Connected extends StompFrame {
        private final StompConnectedHeaders headers;

        public static /* synthetic */ Connected copy$default(Connected connected, StompConnectedHeaders stompConnectedHeaders, int i, Object obj) {
            if ((i & 1) != 0) {
                stompConnectedHeaders = connected.headers;
            }
            return connected.copy(stompConnectedHeaders);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final StompConnectedHeaders getHeaders() {
            return this.headers;
        }

        public final Connected copy(StompConnectedHeaders headers) {
            Intrinsics.checkNotNullParameter(headers, "headers");
            return new Connected(headers);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Connected) && Intrinsics.areEqual(this.headers, ((Connected) other).headers);
        }

        public int hashCode() {
            return this.headers.hashCode();
        }

        public String toString() {
            return "Connected(headers=" + this.headers + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Connected(StompConnectedHeaders headers) {
            super(StompCommand.CONNECTED, headers, null, 4, null);
            Intrinsics.checkNotNullParameter(headers, "headers");
            this.headers = headers;
        }

        @Override // org.hildan.krossbow.stomp.frame.StompFrame
        public StompConnectedHeaders getHeaders() {
            return this.headers;
        }
    }

    /* JADX INFO: compiled from: StompFrame.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0016HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0017"}, d2 = {"Lorg/hildan/krossbow/stomp/frame/StompFrame$Send;", "Lorg/hildan/krossbow/stomp/frame/StompFrame;", "headers", "Lorg/hildan/krossbow/stomp/headers/StompSendHeaders;", "body", "Lorg/hildan/krossbow/stomp/frame/FrameBody;", "<init>", "(Lorg/hildan/krossbow/stomp/headers/StompSendHeaders;Lorg/hildan/krossbow/stomp/frame/FrameBody;)V", "getHeaders", "()Lorg/hildan/krossbow/stomp/headers/StompSendHeaders;", "getBody", "()Lorg/hildan/krossbow/stomp/frame/FrameBody;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "FrameworkStompClient"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Send extends StompFrame {
        private final FrameBody body;
        private final StompSendHeaders headers;

        public static /* synthetic */ Send copy$default(Send send, StompSendHeaders stompSendHeaders, FrameBody frameBody, int i, Object obj) {
            if ((i & 1) != 0) {
                stompSendHeaders = send.headers;
            }
            if ((i & 2) != 0) {
                frameBody = send.body;
            }
            return send.copy(stompSendHeaders, frameBody);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final StompSendHeaders getHeaders() {
            return this.headers;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final FrameBody getBody() {
            return this.body;
        }

        public final Send copy(StompSendHeaders headers, FrameBody body) {
            Intrinsics.checkNotNullParameter(headers, "headers");
            return new Send(headers, body);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Send)) {
                return false;
            }
            Send send = (Send) other;
            return Intrinsics.areEqual(this.headers, send.headers) && Intrinsics.areEqual(this.body, send.body);
        }

        public int hashCode() {
            int iHashCode = this.headers.hashCode() * 31;
            FrameBody frameBody = this.body;
            return iHashCode + (frameBody == null ? 0 : frameBody.hashCode());
        }

        public String toString() {
            return "Send(headers=" + this.headers + ", body=" + this.body + ")";
        }

        @Override // org.hildan.krossbow.stomp.frame.StompFrame
        public StompSendHeaders getHeaders() {
            return this.headers;
        }

        @Override // org.hildan.krossbow.stomp.frame.StompFrame
        public FrameBody getBody() {
            return this.body;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Send(StompSendHeaders headers, FrameBody frameBody) {
            super(StompCommand.SEND, headers, frameBody, null);
            Intrinsics.checkNotNullParameter(headers, "headers");
            this.headers = headers;
            this.body = frameBody;
        }
    }

    /* JADX INFO: compiled from: StompFrame.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lorg/hildan/krossbow/stomp/frame/StompFrame$Subscribe;", "Lorg/hildan/krossbow/stomp/frame/StompFrame;", "headers", "Lorg/hildan/krossbow/stomp/headers/StompSubscribeHeaders;", "<init>", "(Lorg/hildan/krossbow/stomp/headers/StompSubscribeHeaders;)V", "getHeaders", "()Lorg/hildan/krossbow/stomp/headers/StompSubscribeHeaders;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "FrameworkStompClient"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Subscribe extends StompFrame {
        private final StompSubscribeHeaders headers;

        public static /* synthetic */ Subscribe copy$default(Subscribe subscribe, StompSubscribeHeaders stompSubscribeHeaders, int i, Object obj) {
            if ((i & 1) != 0) {
                stompSubscribeHeaders = subscribe.headers;
            }
            return subscribe.copy(stompSubscribeHeaders);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final StompSubscribeHeaders getHeaders() {
            return this.headers;
        }

        public final Subscribe copy(StompSubscribeHeaders headers) {
            Intrinsics.checkNotNullParameter(headers, "headers");
            return new Subscribe(headers);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Subscribe) && Intrinsics.areEqual(this.headers, ((Subscribe) other).headers);
        }

        public int hashCode() {
            return this.headers.hashCode();
        }

        public String toString() {
            return "Subscribe(headers=" + this.headers + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Subscribe(StompSubscribeHeaders headers) {
            super(StompCommand.SUBSCRIBE, headers, null, 4, null);
            Intrinsics.checkNotNullParameter(headers, "headers");
            this.headers = headers;
        }

        @Override // org.hildan.krossbow.stomp.frame.StompFrame
        public StompSubscribeHeaders getHeaders() {
            return this.headers;
        }
    }

    /* JADX INFO: compiled from: StompFrame.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lorg/hildan/krossbow/stomp/frame/StompFrame$Unsubscribe;", "Lorg/hildan/krossbow/stomp/frame/StompFrame;", "headers", "Lorg/hildan/krossbow/stomp/headers/StompUnsubscribeHeaders;", "<init>", "(Lorg/hildan/krossbow/stomp/headers/StompUnsubscribeHeaders;)V", "getHeaders", "()Lorg/hildan/krossbow/stomp/headers/StompUnsubscribeHeaders;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "FrameworkStompClient"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Unsubscribe extends StompFrame {
        private final StompUnsubscribeHeaders headers;

        public static /* synthetic */ Unsubscribe copy$default(Unsubscribe unsubscribe, StompUnsubscribeHeaders stompUnsubscribeHeaders, int i, Object obj) {
            if ((i & 1) != 0) {
                stompUnsubscribeHeaders = unsubscribe.headers;
            }
            return unsubscribe.copy(stompUnsubscribeHeaders);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final StompUnsubscribeHeaders getHeaders() {
            return this.headers;
        }

        public final Unsubscribe copy(StompUnsubscribeHeaders headers) {
            Intrinsics.checkNotNullParameter(headers, "headers");
            return new Unsubscribe(headers);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Unsubscribe) && Intrinsics.areEqual(this.headers, ((Unsubscribe) other).headers);
        }

        public int hashCode() {
            return this.headers.hashCode();
        }

        public String toString() {
            return "Unsubscribe(headers=" + this.headers + ")";
        }

        @Override // org.hildan.krossbow.stomp.frame.StompFrame
        public StompUnsubscribeHeaders getHeaders() {
            return this.headers;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Unsubscribe(StompUnsubscribeHeaders headers) {
            super(StompCommand.UNSUBSCRIBE, headers, null, 4, null);
            Intrinsics.checkNotNullParameter(headers, "headers");
            this.headers = headers;
        }
    }

    /* JADX INFO: compiled from: StompFrame.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0016HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0017"}, d2 = {"Lorg/hildan/krossbow/stomp/frame/StompFrame$Message;", "Lorg/hildan/krossbow/stomp/frame/StompFrame;", "headers", "Lorg/hildan/krossbow/stomp/headers/StompMessageHeaders;", "body", "Lorg/hildan/krossbow/stomp/frame/FrameBody;", "<init>", "(Lorg/hildan/krossbow/stomp/headers/StompMessageHeaders;Lorg/hildan/krossbow/stomp/frame/FrameBody;)V", "getHeaders", "()Lorg/hildan/krossbow/stomp/headers/StompMessageHeaders;", "getBody", "()Lorg/hildan/krossbow/stomp/frame/FrameBody;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "FrameworkStompClient"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Message extends StompFrame {
        private final FrameBody body;
        private final StompMessageHeaders headers;

        public static /* synthetic */ Message copy$default(Message message, StompMessageHeaders stompMessageHeaders, FrameBody frameBody, int i, Object obj) {
            if ((i & 1) != 0) {
                stompMessageHeaders = message.headers;
            }
            if ((i & 2) != 0) {
                frameBody = message.body;
            }
            return message.copy(stompMessageHeaders, frameBody);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final StompMessageHeaders getHeaders() {
            return this.headers;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final FrameBody getBody() {
            return this.body;
        }

        public final Message copy(StompMessageHeaders headers, FrameBody body) {
            Intrinsics.checkNotNullParameter(headers, "headers");
            return new Message(headers, body);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Message)) {
                return false;
            }
            Message message = (Message) other;
            return Intrinsics.areEqual(this.headers, message.headers) && Intrinsics.areEqual(this.body, message.body);
        }

        public int hashCode() {
            int iHashCode = this.headers.hashCode() * 31;
            FrameBody frameBody = this.body;
            return iHashCode + (frameBody == null ? 0 : frameBody.hashCode());
        }

        public String toString() {
            return "Message(headers=" + this.headers + ", body=" + this.body + ")";
        }

        @Override // org.hildan.krossbow.stomp.frame.StompFrame
        public StompMessageHeaders getHeaders() {
            return this.headers;
        }

        @Override // org.hildan.krossbow.stomp.frame.StompFrame
        public FrameBody getBody() {
            return this.body;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Message(StompMessageHeaders headers, FrameBody frameBody) {
            super(StompCommand.MESSAGE, headers, frameBody, null);
            Intrinsics.checkNotNullParameter(headers, "headers");
            this.headers = headers;
            this.body = frameBody;
        }
    }

    /* JADX INFO: compiled from: StompFrame.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lorg/hildan/krossbow/stomp/frame/StompFrame$Receipt;", "Lorg/hildan/krossbow/stomp/frame/StompFrame;", "headers", "Lorg/hildan/krossbow/stomp/headers/StompReceiptHeaders;", "<init>", "(Lorg/hildan/krossbow/stomp/headers/StompReceiptHeaders;)V", "getHeaders", "()Lorg/hildan/krossbow/stomp/headers/StompReceiptHeaders;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "FrameworkStompClient"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Receipt extends StompFrame {
        private final StompReceiptHeaders headers;

        public static /* synthetic */ Receipt copy$default(Receipt receipt, StompReceiptHeaders stompReceiptHeaders, int i, Object obj) {
            if ((i & 1) != 0) {
                stompReceiptHeaders = receipt.headers;
            }
            return receipt.copy(stompReceiptHeaders);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final StompReceiptHeaders getHeaders() {
            return this.headers;
        }

        public final Receipt copy(StompReceiptHeaders headers) {
            Intrinsics.checkNotNullParameter(headers, "headers");
            return new Receipt(headers);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Receipt) && Intrinsics.areEqual(this.headers, ((Receipt) other).headers);
        }

        public int hashCode() {
            return this.headers.hashCode();
        }

        public String toString() {
            return "Receipt(headers=" + this.headers + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Receipt(StompReceiptHeaders headers) {
            super(StompCommand.RECEIPT, headers, null, 4, null);
            Intrinsics.checkNotNullParameter(headers, "headers");
            this.headers = headers;
        }

        @Override // org.hildan.krossbow.stomp.frame.StompFrame
        public StompReceiptHeaders getHeaders() {
            return this.headers;
        }
    }

    /* JADX INFO: compiled from: StompFrame.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lorg/hildan/krossbow/stomp/frame/StompFrame$Ack;", "Lorg/hildan/krossbow/stomp/frame/StompFrame;", "headers", "Lorg/hildan/krossbow/stomp/headers/StompAckHeaders;", "<init>", "(Lorg/hildan/krossbow/stomp/headers/StompAckHeaders;)V", "getHeaders", "()Lorg/hildan/krossbow/stomp/headers/StompAckHeaders;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "FrameworkStompClient"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Ack extends StompFrame {
        private final StompAckHeaders headers;

        public static /* synthetic */ Ack copy$default(Ack ack, StompAckHeaders stompAckHeaders, int i, Object obj) {
            if ((i & 1) != 0) {
                stompAckHeaders = ack.headers;
            }
            return ack.copy(stompAckHeaders);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final StompAckHeaders getHeaders() {
            return this.headers;
        }

        public final Ack copy(StompAckHeaders headers) {
            Intrinsics.checkNotNullParameter(headers, "headers");
            return new Ack(headers);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Ack) && Intrinsics.areEqual(this.headers, ((Ack) other).headers);
        }

        public int hashCode() {
            return this.headers.hashCode();
        }

        public String toString() {
            return "Ack(headers=" + this.headers + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Ack(StompAckHeaders headers) {
            super(StompCommand.ACK, headers, null, 4, null);
            Intrinsics.checkNotNullParameter(headers, "headers");
            this.headers = headers;
        }

        @Override // org.hildan.krossbow.stomp.frame.StompFrame
        public StompAckHeaders getHeaders() {
            return this.headers;
        }
    }

    /* JADX INFO: compiled from: StompFrame.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lorg/hildan/krossbow/stomp/frame/StompFrame$Nack;", "Lorg/hildan/krossbow/stomp/frame/StompFrame;", "headers", "Lorg/hildan/krossbow/stomp/headers/StompNackHeaders;", "<init>", "(Lorg/hildan/krossbow/stomp/headers/StompNackHeaders;)V", "getHeaders", "()Lorg/hildan/krossbow/stomp/headers/StompNackHeaders;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "FrameworkStompClient"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Nack extends StompFrame {
        private final StompNackHeaders headers;

        public static /* synthetic */ Nack copy$default(Nack nack, StompNackHeaders stompNackHeaders, int i, Object obj) {
            if ((i & 1) != 0) {
                stompNackHeaders = nack.headers;
            }
            return nack.copy(stompNackHeaders);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final StompNackHeaders getHeaders() {
            return this.headers;
        }

        public final Nack copy(StompNackHeaders headers) {
            Intrinsics.checkNotNullParameter(headers, "headers");
            return new Nack(headers);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Nack) && Intrinsics.areEqual(this.headers, ((Nack) other).headers);
        }

        public int hashCode() {
            return this.headers.hashCode();
        }

        public String toString() {
            return "Nack(headers=" + this.headers + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Nack(StompNackHeaders headers) {
            super(StompCommand.NACK, headers, null, 4, null);
            Intrinsics.checkNotNullParameter(headers, "headers");
            this.headers = headers;
        }

        @Override // org.hildan.krossbow.stomp.frame.StompFrame
        public StompNackHeaders getHeaders() {
            return this.headers;
        }
    }

    /* JADX INFO: compiled from: StompFrame.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lorg/hildan/krossbow/stomp/frame/StompFrame$Begin;", "Lorg/hildan/krossbow/stomp/frame/StompFrame;", "headers", "Lorg/hildan/krossbow/stomp/headers/StompBeginHeaders;", "<init>", "(Lorg/hildan/krossbow/stomp/headers/StompBeginHeaders;)V", "getHeaders", "()Lorg/hildan/krossbow/stomp/headers/StompBeginHeaders;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "FrameworkStompClient"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Begin extends StompFrame {
        private final StompBeginHeaders headers;

        public static /* synthetic */ Begin copy$default(Begin begin, StompBeginHeaders stompBeginHeaders, int i, Object obj) {
            if ((i & 1) != 0) {
                stompBeginHeaders = begin.headers;
            }
            return begin.copy(stompBeginHeaders);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final StompBeginHeaders getHeaders() {
            return this.headers;
        }

        public final Begin copy(StompBeginHeaders headers) {
            Intrinsics.checkNotNullParameter(headers, "headers");
            return new Begin(headers);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Begin) && Intrinsics.areEqual(this.headers, ((Begin) other).headers);
        }

        public int hashCode() {
            return this.headers.hashCode();
        }

        public String toString() {
            return "Begin(headers=" + this.headers + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Begin(StompBeginHeaders headers) {
            super(StompCommand.BEGIN, headers, null, 4, null);
            Intrinsics.checkNotNullParameter(headers, "headers");
            this.headers = headers;
        }

        @Override // org.hildan.krossbow.stomp.frame.StompFrame
        public StompBeginHeaders getHeaders() {
            return this.headers;
        }
    }

    /* JADX INFO: compiled from: StompFrame.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lorg/hildan/krossbow/stomp/frame/StompFrame$Commit;", "Lorg/hildan/krossbow/stomp/frame/StompFrame;", "headers", "Lorg/hildan/krossbow/stomp/headers/StompCommitHeaders;", "<init>", "(Lorg/hildan/krossbow/stomp/headers/StompCommitHeaders;)V", "getHeaders", "()Lorg/hildan/krossbow/stomp/headers/StompCommitHeaders;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "FrameworkStompClient"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Commit extends StompFrame {
        private final StompCommitHeaders headers;

        public static /* synthetic */ Commit copy$default(Commit commit, StompCommitHeaders stompCommitHeaders, int i, Object obj) {
            if ((i & 1) != 0) {
                stompCommitHeaders = commit.headers;
            }
            return commit.copy(stompCommitHeaders);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final StompCommitHeaders getHeaders() {
            return this.headers;
        }

        public final Commit copy(StompCommitHeaders headers) {
            Intrinsics.checkNotNullParameter(headers, "headers");
            return new Commit(headers);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Commit) && Intrinsics.areEqual(this.headers, ((Commit) other).headers);
        }

        public int hashCode() {
            return this.headers.hashCode();
        }

        public String toString() {
            return "Commit(headers=" + this.headers + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Commit(StompCommitHeaders headers) {
            super(StompCommand.COMMIT, headers, null, 4, null);
            Intrinsics.checkNotNullParameter(headers, "headers");
            this.headers = headers;
        }

        @Override // org.hildan.krossbow.stomp.frame.StompFrame
        public StompCommitHeaders getHeaders() {
            return this.headers;
        }
    }

    /* JADX INFO: compiled from: StompFrame.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lorg/hildan/krossbow/stomp/frame/StompFrame$Abort;", "Lorg/hildan/krossbow/stomp/frame/StompFrame;", "headers", "Lorg/hildan/krossbow/stomp/headers/StompAbortHeaders;", "<init>", "(Lorg/hildan/krossbow/stomp/headers/StompAbortHeaders;)V", "getHeaders", "()Lorg/hildan/krossbow/stomp/headers/StompAbortHeaders;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "FrameworkStompClient"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Abort extends StompFrame {
        private final StompAbortHeaders headers;

        public static /* synthetic */ Abort copy$default(Abort abort, StompAbortHeaders stompAbortHeaders, int i, Object obj) {
            if ((i & 1) != 0) {
                stompAbortHeaders = abort.headers;
            }
            return abort.copy(stompAbortHeaders);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final StompAbortHeaders getHeaders() {
            return this.headers;
        }

        public final Abort copy(StompAbortHeaders headers) {
            Intrinsics.checkNotNullParameter(headers, "headers");
            return new Abort(headers);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Abort) && Intrinsics.areEqual(this.headers, ((Abort) other).headers);
        }

        public int hashCode() {
            return this.headers.hashCode();
        }

        public String toString() {
            return "Abort(headers=" + this.headers + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Abort(StompAbortHeaders headers) {
            super(StompCommand.ABORT, headers, null, 4, null);
            Intrinsics.checkNotNullParameter(headers, "headers");
            this.headers = headers;
        }

        @Override // org.hildan.krossbow.stomp.frame.StompFrame
        public StompAbortHeaders getHeaders() {
            return this.headers;
        }
    }

    /* JADX INFO: compiled from: StompFrame.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lorg/hildan/krossbow/stomp/frame/StompFrame$Disconnect;", "Lorg/hildan/krossbow/stomp/frame/StompFrame;", "headers", "Lorg/hildan/krossbow/stomp/headers/StompDisconnectHeaders;", "<init>", "(Lorg/hildan/krossbow/stomp/headers/StompDisconnectHeaders;)V", "getHeaders", "()Lorg/hildan/krossbow/stomp/headers/StompDisconnectHeaders;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "FrameworkStompClient"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Disconnect extends StompFrame {
        private final StompDisconnectHeaders headers;

        public static /* synthetic */ Disconnect copy$default(Disconnect disconnect, StompDisconnectHeaders stompDisconnectHeaders, int i, Object obj) {
            if ((i & 1) != 0) {
                stompDisconnectHeaders = disconnect.headers;
            }
            return disconnect.copy(stompDisconnectHeaders);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final StompDisconnectHeaders getHeaders() {
            return this.headers;
        }

        public final Disconnect copy(StompDisconnectHeaders headers) {
            Intrinsics.checkNotNullParameter(headers, "headers");
            return new Disconnect(headers);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Disconnect) && Intrinsics.areEqual(this.headers, ((Disconnect) other).headers);
        }

        public int hashCode() {
            return this.headers.hashCode();
        }

        public String toString() {
            return "Disconnect(headers=" + this.headers + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Disconnect(StompDisconnectHeaders headers) {
            super(StompCommand.DISCONNECT, headers, null, 4, null);
            Intrinsics.checkNotNullParameter(headers, "headers");
            this.headers = headers;
        }

        @Override // org.hildan.krossbow.stomp.frame.StompFrame
        public StompDisconnectHeaders getHeaders() {
            return this.headers;
        }
    }

    /* JADX INFO: compiled from: StompFrame.kt */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0014\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016HÖ\u0083\u0004J\n\u0010\u0017\u001a\u00020\u0018HÖ\u0081\u0004J\n\u0010\u0019\u001a\u00020\rHÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\rX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, d2 = {"Lorg/hildan/krossbow/stomp/frame/StompFrame$Error;", "Lorg/hildan/krossbow/stomp/frame/StompFrame;", "headers", "Lorg/hildan/krossbow/stomp/headers/StompErrorHeaders;", "body", "Lorg/hildan/krossbow/stomp/frame/FrameBody;", "<init>", "(Lorg/hildan/krossbow/stomp/headers/StompErrorHeaders;Lorg/hildan/krossbow/stomp/frame/FrameBody;)V", "getHeaders", "()Lorg/hildan/krossbow/stomp/headers/StompErrorHeaders;", "getBody", "()Lorg/hildan/krossbow/stomp/frame/FrameBody;", "message", "", "getMessage$FrameworkStompClient", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "FrameworkStompClient"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Error extends StompFrame {
        private final FrameBody body;
        private final StompErrorHeaders headers;
        private final String message;

        public static /* synthetic */ Error copy$default(Error error, StompErrorHeaders stompErrorHeaders, FrameBody frameBody, int i, Object obj) {
            if ((i & 1) != 0) {
                stompErrorHeaders = error.headers;
            }
            if ((i & 2) != 0) {
                frameBody = error.body;
            }
            return error.copy(stompErrorHeaders, frameBody);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final StompErrorHeaders getHeaders() {
            return this.headers;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final FrameBody getBody() {
            return this.body;
        }

        public final Error copy(StompErrorHeaders headers, FrameBody body) {
            Intrinsics.checkNotNullParameter(headers, "headers");
            return new Error(headers, body);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Error)) {
                return false;
            }
            Error error = (Error) other;
            return Intrinsics.areEqual(this.headers, error.headers) && Intrinsics.areEqual(this.body, error.body);
        }

        public int hashCode() {
            int iHashCode = this.headers.hashCode() * 31;
            FrameBody frameBody = this.body;
            return iHashCode + (frameBody == null ? 0 : frameBody.hashCode());
        }

        public String toString() {
            return "Error(headers=" + this.headers + ", body=" + this.body + ")";
        }

        @Override // org.hildan.krossbow.stomp.frame.StompFrame
        public StompErrorHeaders getHeaders() {
            return this.headers;
        }

        @Override // org.hildan.krossbow.stomp.frame.StompFrame
        public FrameBody getBody() {
            return this.body;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public Error(StompErrorHeaders headers, FrameBody frameBody) {
            super(StompCommand.ERROR, headers, frameBody, 0 == true ? 1 : 0);
            Intrinsics.checkNotNullParameter(headers, "headers");
            this.headers = headers;
            this.body = frameBody;
            String message = getHeaders().getMessage();
            if (message == null) {
                FrameBody body = getBody();
                FrameBody.Text text = body instanceof FrameBody.Text ? (FrameBody.Text) body : null;
                String text2 = text != null ? text.getText() : null;
                message = text2 == null ? "(binary error message)" : text2;
            }
            this.message = message;
        }

        /* JADX INFO: renamed from: getMessage$FrameworkStompClient, reason: from getter */
        public final String getMessage() {
            return this.message;
        }
    }

    /* JADX INFO: compiled from: StompFrame.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0000¢\u0006\u0002\b\f¨\u0006\r"}, d2 = {"Lorg/hildan/krossbow/stomp/frame/StompFrame$Companion;", "", "<init>", "()V", "create", "Lorg/hildan/krossbow/stomp/frame/StompFrame;", "command", "Lorg/hildan/krossbow/stomp/frame/StompCommand;", "headers", "Lorg/hildan/krossbow/stomp/headers/StompHeaders;", "body", "Lorg/hildan/krossbow/stomp/frame/FrameBody;", "create$FrameworkStompClient", "FrameworkStompClient"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {

        /* JADX INFO: compiled from: StompFrame.kt */
        @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
        public static final /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[StompCommand.values().length];
                try {
                    iArr[StompCommand.STOMP.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[StompCommand.CONNECT.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[StompCommand.CONNECTED.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[StompCommand.MESSAGE.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[StompCommand.RECEIPT.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                try {
                    iArr[StompCommand.SEND.ordinal()] = 6;
                } catch (NoSuchFieldError unused6) {
                }
                try {
                    iArr[StompCommand.SUBSCRIBE.ordinal()] = 7;
                } catch (NoSuchFieldError unused7) {
                }
                try {
                    iArr[StompCommand.UNSUBSCRIBE.ordinal()] = 8;
                } catch (NoSuchFieldError unused8) {
                }
                try {
                    iArr[StompCommand.ACK.ordinal()] = 9;
                } catch (NoSuchFieldError unused9) {
                }
                try {
                    iArr[StompCommand.NACK.ordinal()] = 10;
                } catch (NoSuchFieldError unused10) {
                }
                try {
                    iArr[StompCommand.BEGIN.ordinal()] = 11;
                } catch (NoSuchFieldError unused11) {
                }
                try {
                    iArr[StompCommand.COMMIT.ordinal()] = 12;
                } catch (NoSuchFieldError unused12) {
                }
                try {
                    iArr[StompCommand.ABORT.ordinal()] = 13;
                } catch (NoSuchFieldError unused13) {
                }
                try {
                    iArr[StompCommand.DISCONNECT.ordinal()] = 14;
                } catch (NoSuchFieldError unused14) {
                }
                try {
                    iArr[StompCommand.ERROR.ordinal()] = 15;
                } catch (NoSuchFieldError unused15) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final StompFrame create$FrameworkStompClient(StompCommand command, StompHeaders headers, FrameBody body) {
            Intrinsics.checkNotNullParameter(command, "command");
            Intrinsics.checkNotNullParameter(headers, "headers");
            switch (WhenMappings.$EnumSwitchMapping$0[command.ordinal()]) {
                case 1:
                    return new Stomp(new StompConnectHeaders(headers));
                case 2:
                    return new Connect(new StompConnectHeaders(headers));
                case 3:
                    return new Connected(new StompConnectedHeaders(headers));
                case 4:
                    return new Message(new StompMessageHeaders(headers), body);
                case 5:
                    return new Receipt(new StompReceiptHeaders(headers));
                case 6:
                    return new Send(new StompSendHeaders(headers), body);
                case 7:
                    return new Subscribe(new StompSubscribeHeaders(headers));
                case 8:
                    return new Unsubscribe(new StompUnsubscribeHeaders(headers));
                case 9:
                    return new Ack(new StompAckHeaders(headers));
                case 10:
                    return new Nack(new StompNackHeaders(headers));
                case 11:
                    return new Begin(new StompBeginHeaders(headers));
                case 12:
                    return new Commit(new StompCommitHeaders(headers));
                case 13:
                    return new Abort(new StompAbortHeaders(headers));
                case 14:
                    return new Disconnect(new StompDisconnectHeaders(headers));
                case 15:
                    return new Error(new StompErrorHeaders(headers), body);
                default:
                    throw new NoWhenBranchMatchedException();
            }
        }
    }
}
