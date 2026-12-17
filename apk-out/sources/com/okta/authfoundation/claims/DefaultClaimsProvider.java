package com.okta.authfoundation.claims;

import com.okta.authfoundation.client.OidcConfiguration;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.DeserializationStrategy;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonObject;

/* JADX INFO: compiled from: DefaultClaimsProvider.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000 \u00122\u00020\u0001:\u0001\u0012B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u000e\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0016J+\u0010\n\u001a\u0004\u0018\u0001H\u000b\"\u0004\b\u0000\u0010\u000b2\u0006\u0010\f\u001a\u00020\t2\f\u0010\r\u001a\b\u0012\u0004\u0012\u0002H\u000b0\u000eH\u0016¢\u0006\u0002\u0010\u000fJ!\u0010\u0010\u001a\u0002H\u000b\"\u0004\b\u0000\u0010\u000b2\f\u0010\r\u001a\b\u0012\u0004\u0012\u0002H\u000b0\u000eH\u0016¢\u0006\u0002\u0010\u0011R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/okta/authfoundation/claims/DefaultClaimsProvider;", "Lcom/okta/authfoundation/claims/ClaimsProvider;", "claims", "Lkotlinx/serialization/json/JsonObject;", "json", "Lkotlinx/serialization/json/Json;", "(Lkotlinx/serialization/json/JsonObject;Lkotlinx/serialization/json/Json;)V", "availableClaims", "", "", "deserializeClaim", "T", "claim", "deserializationStrategy", "Lkotlinx/serialization/DeserializationStrategy;", "(Ljava/lang/String;Lkotlinx/serialization/DeserializationStrategy;)Ljava/lang/Object;", "deserializeClaims", "(Lkotlinx/serialization/DeserializationStrategy;)Ljava/lang/Object;", "Companion", "auth-foundation_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class DefaultClaimsProvider implements ClaimsProvider {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final JsonObject claims;
    private final Json json;

    public DefaultClaimsProvider(JsonObject claims, Json json) {
        Intrinsics.checkNotNullParameter(claims, "claims");
        Intrinsics.checkNotNullParameter(json, "json");
        this.claims = claims;
        this.json = json;
    }

    /* JADX INFO: compiled from: DefaultClaimsProvider.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0003\u001a\u00020\u0004*\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/okta/authfoundation/claims/DefaultClaimsProvider$Companion;", "", "()V", "createClaimsDeserializer", "Lcom/okta/authfoundation/claims/DefaultClaimsProvider;", "Lcom/okta/authfoundation/client/OidcConfiguration;", "claims", "Lkotlinx/serialization/json/JsonObject;", "auth-foundation_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final DefaultClaimsProvider createClaimsDeserializer(OidcConfiguration oidcConfiguration, JsonObject claims) {
            Intrinsics.checkNotNullParameter(oidcConfiguration, "<this>");
            Intrinsics.checkNotNullParameter(claims, "claims");
            return new DefaultClaimsProvider(claims, oidcConfiguration.getJson());
        }
    }

    @Override // com.okta.authfoundation.claims.ClaimsProvider
    public <T> T deserializeClaims(DeserializationStrategy<T> deserializationStrategy) {
        Intrinsics.checkNotNullParameter(deserializationStrategy, "deserializationStrategy");
        return (T) this.json.decodeFromJsonElement(deserializationStrategy, this.claims);
    }

    @Override // com.okta.authfoundation.claims.ClaimsProvider
    public Set<String> availableClaims() {
        return this.claims.keySet();
    }

    @Override // com.okta.authfoundation.claims.ClaimsProvider
    public <T> T deserializeClaim(String claim, DeserializationStrategy<T> deserializationStrategy) {
        Intrinsics.checkNotNullParameter(claim, "claim");
        Intrinsics.checkNotNullParameter(deserializationStrategy, "deserializationStrategy");
        JsonElement jsonElement = (JsonElement) this.claims.get((Object) claim);
        if (jsonElement == null) {
            return null;
        }
        return (T) this.json.decodeFromJsonElement(deserializationStrategy, jsonElement);
    }
}
