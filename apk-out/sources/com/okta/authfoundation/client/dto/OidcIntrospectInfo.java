package com.okta.authfoundation.client.dto;

import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.okta.authfoundation.claims.ClaimsProvider;
import com.okta.authfoundation.claims.DefaultClaimsProvider;
import com.okta.authfoundation.client.OidcConfiguration;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.DeserializationStrategy;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;

/* JADX INFO: compiled from: OidcIntrospectInfo.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000 \b2\u00020\u0001:\u0003\u0007\b\tB\u000f\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u0082\u0001\u0002\n\u000b¨\u0006\f"}, d2 = {"Lcom/okta/authfoundation/client/dto/OidcIntrospectInfo;", "", AppMeasurementSdk.ConditionalUserProperty.ACTIVE, "", "(Z)V", "getActive", "()Z", "Active", "Companion", "Inactive", "Lcom/okta/authfoundation/client/dto/OidcIntrospectInfo$Active;", "Lcom/okta/authfoundation/client/dto/OidcIntrospectInfo$Inactive;", "auth-foundation_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public abstract class OidcIntrospectInfo {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final boolean active;

    public /* synthetic */ OidcIntrospectInfo(boolean z, DefaultConstructorMarker defaultConstructorMarker) {
        this(z);
    }

    private OidcIntrospectInfo(boolean z) {
        this.active = z;
    }

    public final boolean getActive() {
        return this.active;
    }

    /* JADX INFO: compiled from: OidcIntrospectInfo.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0080\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0019\u0010\u0003\u001a\u00020\u0004*\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0000¢\u0006\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/okta/authfoundation/client/dto/OidcIntrospectInfo$Companion;", "", "()V", "asOidcIntrospectInfo", "Lcom/okta/authfoundation/client/dto/OidcIntrospectInfo;", "Lkotlinx/serialization/json/JsonObject;", "configuration", "Lcom/okta/authfoundation/client/OidcConfiguration;", "asOidcIntrospectInfo$auth_foundation_release", "auth-foundation_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final OidcIntrospectInfo asOidcIntrospectInfo$auth_foundation_release(JsonObject jsonObject, OidcConfiguration configuration) {
            Intrinsics.checkNotNullParameter(jsonObject, "<this>");
            Intrinsics.checkNotNullParameter(configuration, "configuration");
            Object obj = jsonObject.get(AppMeasurementSdk.ConditionalUserProperty.ACTIVE);
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlinx.serialization.json.JsonPrimitive");
            if (JsonElementKt.getBoolean((JsonPrimitive) obj)) {
                return new Active(DefaultClaimsProvider.INSTANCE.createClaimsDeserializer(configuration, jsonObject));
            }
            return Inactive.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: OidcIntrospectInfo.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0002\u0010\u0004J\u000f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0096\u0001J,\u0010\b\u001a\u0004\u0018\u0001H\t\"\u0004\b\u0000\u0010\t2\u0006\u0010\n\u001a\u00020\u00072\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u0002H\t0\fH\u0096\u0001¢\u0006\u0002\u0010\rJ\"\u0010\u000e\u001a\u0002H\t\"\u0004\b\u0000\u0010\t2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u0002H\t0\fH\u0096\u0001¢\u0006\u0002\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/okta/authfoundation/client/dto/OidcIntrospectInfo$Active;", "Lcom/okta/authfoundation/client/dto/OidcIntrospectInfo;", "Lcom/okta/authfoundation/claims/ClaimsProvider;", "claimsProvider", "(Lcom/okta/authfoundation/claims/ClaimsProvider;)V", "availableClaims", "", "", "deserializeClaim", "T", "claim", "deserializationStrategy", "Lkotlinx/serialization/DeserializationStrategy;", "(Ljava/lang/String;Lkotlinx/serialization/DeserializationStrategy;)Ljava/lang/Object;", "deserializeClaims", "(Lkotlinx/serialization/DeserializationStrategy;)Ljava/lang/Object;", "auth-foundation_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Active extends OidcIntrospectInfo implements ClaimsProvider {
        private final /* synthetic */ ClaimsProvider $$delegate_0;

        @Override // com.okta.authfoundation.claims.ClaimsProvider
        public Set<String> availableClaims() {
            return this.$$delegate_0.availableClaims();
        }

        @Override // com.okta.authfoundation.claims.ClaimsProvider
        public <T> T deserializeClaim(String claim, DeserializationStrategy<T> deserializationStrategy) {
            Intrinsics.checkNotNullParameter(claim, "claim");
            Intrinsics.checkNotNullParameter(deserializationStrategy, "deserializationStrategy");
            return (T) this.$$delegate_0.deserializeClaim(claim, deserializationStrategy);
        }

        @Override // com.okta.authfoundation.claims.ClaimsProvider
        public <T> T deserializeClaims(DeserializationStrategy<T> deserializationStrategy) {
            Intrinsics.checkNotNullParameter(deserializationStrategy, "deserializationStrategy");
            return (T) this.$$delegate_0.deserializeClaims(deserializationStrategy);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Active(ClaimsProvider claimsProvider) {
            super(true, null);
            Intrinsics.checkNotNullParameter(claimsProvider, "claimsProvider");
            this.$$delegate_0 = claimsProvider;
        }
    }

    /* JADX INFO: compiled from: OidcIntrospectInfo.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/okta/authfoundation/client/dto/OidcIntrospectInfo$Inactive;", "Lcom/okta/authfoundation/client/dto/OidcIntrospectInfo;", "()V", "auth-foundation_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Inactive extends OidcIntrospectInfo {
        public static final Inactive INSTANCE = new Inactive();

        private Inactive() {
            super(false, null);
        }
    }
}
