package com.okta.authfoundation.credential;

import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Credential.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b2\u0018\u00002\u00020\u0001:\u0002\f\rB\u0007\b\u0004¢\u0006\u0002\u0010\u0002R \u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u00048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u0016\u0010\b\u001a\u0004\u0018\u00010\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000b\u0082\u0001\u0002\u000e\u000f¨\u0006\u0010"}, d2 = {"Lcom/okta/authfoundation/credential/CredentialState;", "", "()V", "tags", "", "", "getTags", "()Ljava/util/Map;", "token", "Lcom/okta/authfoundation/credential/Token;", "getToken", "()Lcom/okta/authfoundation/credential/Token;", "Data", "Deleted", "Lcom/okta/authfoundation/credential/CredentialState$Data;", "Lcom/okta/authfoundation/credential/CredentialState$Deleted;", "auth-foundation_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
abstract class CredentialState {
    public /* synthetic */ CredentialState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public Token getToken() {
        return null;
    }

    private CredentialState() {
    }

    public Map<String, String> getTags() {
        return MapsKt.emptyMap();
    }

    /* JADX INFO: compiled from: Credential.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0002\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J+\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0014\b\u0002\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0006HÖ\u0001R \u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/okta/authfoundation/credential/CredentialState$Data;", "Lcom/okta/authfoundation/credential/CredentialState;", "token", "Lcom/okta/authfoundation/credential/Token;", "tags", "", "", "(Lcom/okta/authfoundation/credential/Token;Ljava/util/Map;)V", "getTags", "()Ljava/util/Map;", "getToken", "()Lcom/okta/authfoundation/credential/Token;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "auth-foundation_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final /* data */ class Data extends CredentialState {
        private final Map<String, String> tags;
        private final Token token;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Data copy$default(Data data, Token token, Map map, int i, Object obj) {
            if ((i & 1) != 0) {
                token = data.getToken();
            }
            if ((i & 2) != 0) {
                map = data.getTags();
            }
            return data.copy(token, map);
        }

        public final Token component1() {
            return getToken();
        }

        public final Map<String, String> component2() {
            return getTags();
        }

        public final Data copy(Token token, Map<String, String> tags) {
            Intrinsics.checkNotNullParameter(tags, "tags");
            return new Data(token, tags);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Data)) {
                return false;
            }
            Data data = (Data) other;
            return Intrinsics.areEqual(getToken(), data.getToken()) && Intrinsics.areEqual(getTags(), data.getTags());
        }

        public int hashCode() {
            return ((getToken() == null ? 0 : getToken().hashCode()) * 31) + getTags().hashCode();
        }

        public String toString() {
            return "Data(token=" + getToken() + ", tags=" + getTags() + ')';
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Data(Token token, Map<String, String> tags) {
            super(null);
            Intrinsics.checkNotNullParameter(tags, "tags");
            this.token = token;
            this.tags = tags;
        }

        @Override // com.okta.authfoundation.credential.CredentialState
        public Map<String, String> getTags() {
            return this.tags;
        }

        @Override // com.okta.authfoundation.credential.CredentialState
        public Token getToken() {
            return this.token;
        }
    }

    /* JADX INFO: compiled from: Credential.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/okta/authfoundation/credential/CredentialState$Deleted;", "Lcom/okta/authfoundation/credential/CredentialState;", "()V", "auth-foundation_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Deleted extends CredentialState {
        public static final Deleted INSTANCE = new Deleted();

        private Deleted() {
            super(null);
        }
    }
}
