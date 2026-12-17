package com.cccis.cccone.xrfmobile.services.core.interceptor;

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
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 %2\u00020\u0001:\u0002$%B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007B/\b\u0010\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u0006\u0010\fJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019HÖ\u0083\u0004J\n\u0010\u001a\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\u001b\u001a\u00020\u0005HÖ\u0081\u0004J%\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u00002\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\"H\u0001¢\u0006\u0002\b#R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u001a\u0010\u0004\u001a\u00020\u0005X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012¨\u0006&"}, d2 = {"Lcom/cccis/cccone/xrfmobile/services/core/interceptor/InterceptRequestCommand;", "Lcom/cccis/cccone/xrfmobile/services/core/interceptor/IInterceptorCommand;", "request", "Lcom/cccis/cccone/xrfmobile/services/core/interceptor/HttpRequestInfo;", "name", "", "<init>", "(Lcom/cccis/cccone/xrfmobile/services/core/interceptor/HttpRequestInfo;Ljava/lang/String;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILcom/cccis/cccone/xrfmobile/services/core/interceptor/HttpRequestInfo;Ljava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getRequest", "()Lcom/cccis/cccone/xrfmobile/services/core/interceptor/HttpRequestInfo;", "getName", "()Ljava/lang/String;", "setName", "(Ljava/lang/String;)V", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$services", "$serializer", "Companion", "services"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Serializable
public final /* data */ class InterceptRequestCommand implements IInterceptorCommand {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private String name;
    private final HttpRequestInfo request;

    public static /* synthetic */ InterceptRequestCommand copy$default(InterceptRequestCommand interceptRequestCommand, HttpRequestInfo httpRequestInfo, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            httpRequestInfo = interceptRequestCommand.request;
        }
        if ((i & 2) != 0) {
            str = interceptRequestCommand.name;
        }
        return interceptRequestCommand.copy(httpRequestInfo, str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final HttpRequestInfo getRequest() {
        return this.request;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getName() {
        return this.name;
    }

    public final InterceptRequestCommand copy(HttpRequestInfo request, String name) {
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(name, "name");
        return new InterceptRequestCommand(request, name);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof InterceptRequestCommand)) {
            return false;
        }
        InterceptRequestCommand interceptRequestCommand = (InterceptRequestCommand) other;
        return Intrinsics.areEqual(this.request, interceptRequestCommand.request) && Intrinsics.areEqual(this.name, interceptRequestCommand.name);
    }

    public int hashCode() {
        return (this.request.hashCode() * 31) + this.name.hashCode();
    }

    public String toString() {
        return "InterceptRequestCommand(request=" + this.request + ", name=" + this.name + ")";
    }

    /* JADX INFO: compiled from: InterceptorCommands.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/cccis/cccone/xrfmobile/services/core/interceptor/InterceptRequestCommand$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/cccis/cccone/xrfmobile/services/core/interceptor/InterceptRequestCommand;", "services"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final KSerializer<InterceptRequestCommand> serializer() {
            return InterceptRequestCommand$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ InterceptRequestCommand(int i, HttpRequestInfo httpRequestInfo, String str, SerializationConstructorMarker serializationConstructorMarker) {
        if (3 != (i & 3)) {
            PluginExceptionsKt.throwMissingFieldException(i, 3, InterceptRequestCommand$$serializer.INSTANCE.getDescriptor());
        }
        this.request = httpRequestInfo;
        this.name = str;
    }

    public InterceptRequestCommand(HttpRequestInfo request, String name) {
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(name, "name");
        this.request = request;
        this.name = name;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$services(InterceptRequestCommand self, CompositeEncoder output, SerialDescriptor serialDesc) {
        output.encodeSerializableElement(serialDesc, 0, HttpRequestInfo$$serializer.INSTANCE, self.request);
        output.encodeStringElement(serialDesc, 1, self.getName());
    }

    public final HttpRequestInfo getRequest() {
        return this.request;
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
