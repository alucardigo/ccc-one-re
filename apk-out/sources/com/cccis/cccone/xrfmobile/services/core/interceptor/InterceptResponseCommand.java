package com.cccis.cccone.xrfmobile.services.core.interceptor;

import com.google.android.gms.common.internal.ImagesContract;
import com.google.firebase.analytics.FirebaseAnalytics;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;

/* JADX INFO: compiled from: InterceptorCommands.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 12\u00020\u0001:\u000201B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\u0005¢\u0006\u0004\b\n\u0010\u000bBW\b\u0010\u0012\u0006\u0010\f\u001a\u00020\r\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\n\u0010\u0010J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0005HÆ\u0003J\t\u0010 \u001a\u00020\u0005HÆ\u0003JE\u0010!\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\"\u001a\u00020#2\b\u0010$\u001a\u0004\u0018\u00010%HÖ\u0083\u0004J\n\u0010&\u001a\u00020\rHÖ\u0081\u0004J\n\u0010'\u001a\u00020\u0005HÖ\u0081\u0004J%\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020\u00002\u0006\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020.H\u0001¢\u0006\u0002\b/R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0014R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0014R\u001a\u0010\t\u001a\u00020\u0005X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0014\"\u0004\b\u0019\u0010\u001a¨\u00062"}, d2 = {"Lcom/cccis/cccone/xrfmobile/services/core/interceptor/InterceptResponseCommand;", "Lcom/cccis/cccone/xrfmobile/services/core/interceptor/IInterceptorCommand;", "response", "Lcom/cccis/cccone/xrfmobile/services/core/interceptor/HttpResponseInfo;", ImagesContract.URL, "", FirebaseAnalytics.Param.METHOD, "requestID", "clientIpAddress", "name", "<init>", "(Lcom/cccis/cccone/xrfmobile/services/core/interceptor/HttpResponseInfo;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILcom/cccis/cccone/xrfmobile/services/core/interceptor/HttpResponseInfo;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getResponse", "()Lcom/cccis/cccone/xrfmobile/services/core/interceptor/HttpResponseInfo;", "getUrl", "()Ljava/lang/String;", "getMethod", "getRequestID", "getClientIpAddress", "getName", "setName", "(Ljava/lang/String;)V", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$services", "$serializer", "Companion", "services"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Serializable
public final /* data */ class InterceptResponseCommand implements IInterceptorCommand {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String clientIpAddress;
    private final String method;
    private String name;
    private final String requestID;
    private final HttpResponseInfo response;
    private final String url;

    public static /* synthetic */ InterceptResponseCommand copy$default(InterceptResponseCommand interceptResponseCommand, HttpResponseInfo httpResponseInfo, String str, String str2, String str3, String str4, String str5, int i, Object obj) {
        if ((i & 1) != 0) {
            httpResponseInfo = interceptResponseCommand.response;
        }
        if ((i & 2) != 0) {
            str = interceptResponseCommand.url;
        }
        if ((i & 4) != 0) {
            str2 = interceptResponseCommand.method;
        }
        if ((i & 8) != 0) {
            str3 = interceptResponseCommand.requestID;
        }
        if ((i & 16) != 0) {
            str4 = interceptResponseCommand.clientIpAddress;
        }
        if ((i & 32) != 0) {
            str5 = interceptResponseCommand.name;
        }
        String str6 = str4;
        String str7 = str5;
        return interceptResponseCommand.copy(httpResponseInfo, str, str2, str3, str6, str7);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final HttpResponseInfo getResponse() {
        return this.response;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getMethod() {
        return this.method;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getRequestID() {
        return this.requestID;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getClientIpAddress() {
        return this.clientIpAddress;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getName() {
        return this.name;
    }

    public final InterceptResponseCommand copy(HttpResponseInfo response, String url, String method, String requestID, String clientIpAddress, String name) {
        Intrinsics.checkNotNullParameter(response, "response");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(method, "method");
        Intrinsics.checkNotNullParameter(requestID, "requestID");
        Intrinsics.checkNotNullParameter(clientIpAddress, "clientIpAddress");
        Intrinsics.checkNotNullParameter(name, "name");
        return new InterceptResponseCommand(response, url, method, requestID, clientIpAddress, name);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof InterceptResponseCommand)) {
            return false;
        }
        InterceptResponseCommand interceptResponseCommand = (InterceptResponseCommand) other;
        return Intrinsics.areEqual(this.response, interceptResponseCommand.response) && Intrinsics.areEqual(this.url, interceptResponseCommand.url) && Intrinsics.areEqual(this.method, interceptResponseCommand.method) && Intrinsics.areEqual(this.requestID, interceptResponseCommand.requestID) && Intrinsics.areEqual(this.clientIpAddress, interceptResponseCommand.clientIpAddress) && Intrinsics.areEqual(this.name, interceptResponseCommand.name);
    }

    public int hashCode() {
        return (((((((((this.response.hashCode() * 31) + this.url.hashCode()) * 31) + this.method.hashCode()) * 31) + this.requestID.hashCode()) * 31) + this.clientIpAddress.hashCode()) * 31) + this.name.hashCode();
    }

    public String toString() {
        return "InterceptResponseCommand(response=" + this.response + ", url=" + this.url + ", method=" + this.method + ", requestID=" + this.requestID + ", clientIpAddress=" + this.clientIpAddress + ", name=" + this.name + ")";
    }

    /* JADX INFO: compiled from: InterceptorCommands.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/cccis/cccone/xrfmobile/services/core/interceptor/InterceptResponseCommand$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/cccis/cccone/xrfmobile/services/core/interceptor/InterceptResponseCommand;", "services"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final KSerializer<InterceptResponseCommand> serializer() {
            return InterceptResponseCommand$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ InterceptResponseCommand(int i, HttpResponseInfo httpResponseInfo, String str, String str2, String str3, String str4, String str5, SerializationConstructorMarker serializationConstructorMarker) {
        if (63 != (i & 63)) {
            PluginExceptionsKt.throwMissingFieldException(i, 63, InterceptResponseCommand$$serializer.INSTANCE.getDescriptor());
        }
        this.response = httpResponseInfo;
        this.url = str;
        this.method = str2;
        this.requestID = str3;
        this.clientIpAddress = str4;
        this.name = str5;
    }

    public InterceptResponseCommand(HttpResponseInfo response, String url, String method, String requestID, String clientIpAddress, String name) {
        Intrinsics.checkNotNullParameter(response, "response");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(method, "method");
        Intrinsics.checkNotNullParameter(requestID, "requestID");
        Intrinsics.checkNotNullParameter(clientIpAddress, "clientIpAddress");
        Intrinsics.checkNotNullParameter(name, "name");
        this.response = response;
        this.url = url;
        this.method = method;
        this.requestID = requestID;
        this.clientIpAddress = clientIpAddress;
        this.name = name;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$services(InterceptResponseCommand self, CompositeEncoder output, SerialDescriptor serialDesc) {
        output.encodeSerializableElement(serialDesc, 0, HttpResponseInfo$$serializer.INSTANCE, self.response);
        output.encodeStringElement(serialDesc, 1, self.url);
        output.encodeStringElement(serialDesc, 2, self.method);
        output.encodeStringElement(serialDesc, 3, self.requestID);
        output.encodeStringElement(serialDesc, 4, self.clientIpAddress);
        output.encodeStringElement(serialDesc, 5, self.getName());
    }

    public final HttpResponseInfo getResponse() {
        return this.response;
    }

    public final String getUrl() {
        return this.url;
    }

    public final String getMethod() {
        return this.method;
    }

    public final String getRequestID() {
        return this.requestID;
    }

    public final String getClientIpAddress() {
        return this.clientIpAddress;
    }

    @Override // com.cccis.cccone.xrfmobile.services.core.interceptor.IInterceptorCommand
    public String getName() {
        return this.name;
    }

    @Override // com.cccis.cccone.xrfmobile.services.core.interceptor.IInterceptorCommand
    public void setName(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.name = str;
    }
}
