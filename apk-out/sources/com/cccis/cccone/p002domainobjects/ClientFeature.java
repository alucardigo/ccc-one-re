package com.cccis.cccone.p002domainobjects;

import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ClientFeature.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/cccis/cccone/domainobjects/ClientFeature;", "Ljava/io/Serializable;", "clientFeatureGuid", "", "<init>", "(Ljava/lang/String;)V", "getClientFeatureGuid", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "Companion", "libCCCDomainObjects"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ClientFeature implements Serializable {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final long serialVersionUID = 33215621;
    private final String clientFeatureGuid;

    public static /* synthetic */ ClientFeature copy$default(ClientFeature clientFeature, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = clientFeature.clientFeatureGuid;
        }
        return clientFeature.copy(str);
    }

    public static final long getSerialVersionUID() {
        return INSTANCE.getSerialVersionUID();
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getClientFeatureGuid() {
        return this.clientFeatureGuid;
    }

    public final ClientFeature copy(String clientFeatureGuid) {
        Intrinsics.checkNotNullParameter(clientFeatureGuid, "clientFeatureGuid");
        return new ClientFeature(clientFeatureGuid);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof ClientFeature) && Intrinsics.areEqual(this.clientFeatureGuid, ((ClientFeature) other).clientFeatureGuid);
    }

    public int hashCode() {
        return this.clientFeatureGuid.hashCode();
    }

    public String toString() {
        return "ClientFeature(clientFeatureGuid=" + this.clientFeatureGuid + ")";
    }

    public ClientFeature(String clientFeatureGuid) {
        Intrinsics.checkNotNullParameter(clientFeatureGuid, "clientFeatureGuid");
        this.clientFeatureGuid = clientFeatureGuid;
    }

    public final String getClientFeatureGuid() {
        return this.clientFeatureGuid;
    }

    /* JADX INFO: compiled from: ClientFeature.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001c\u0010\u0004\u001a\u00020\u00058\u0006X\u0087D¢\u0006\u000e\n\u0000\u0012\u0004\b\u0006\u0010\u0003\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/cccis/cccone/domainobjects/ClientFeature$Companion;", "", "<init>", "()V", "serialVersionUID", "", "getSerialVersionUID$annotations", "getSerialVersionUID", "()J", "libCCCDomainObjects"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public static /* synthetic */ void getSerialVersionUID$annotations() {
        }

        private Companion() {
        }

        public final long getSerialVersionUID() {
            return ClientFeature.serialVersionUID;
        }
    }
}
