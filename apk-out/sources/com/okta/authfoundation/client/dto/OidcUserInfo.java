package com.okta.authfoundation.client.dto;

import com.okta.authfoundation.claims.ClaimsProvider;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.DeserializationStrategy;

/* JADX INFO: compiled from: OidcUserInfo.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0002\u0010\u0003J\u000f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u0096\u0001J,\u0010\u0007\u001a\u0004\u0018\u0001H\b\"\u0004\b\u0000\u0010\b2\u0006\u0010\t\u001a\u00020\u00062\f\u0010\n\u001a\b\u0012\u0004\u0012\u0002H\b0\u000bH\u0096\u0001¢\u0006\u0002\u0010\fJ\"\u0010\r\u001a\u0002H\b\"\u0004\b\u0000\u0010\b2\f\u0010\n\u001a\b\u0012\u0004\u0012\u0002H\b0\u000bH\u0096\u0001¢\u0006\u0002\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/okta/authfoundation/client/dto/OidcUserInfo;", "Lcom/okta/authfoundation/claims/ClaimsProvider;", "claimsProvider", "(Lcom/okta/authfoundation/claims/ClaimsProvider;)V", "availableClaims", "", "", "deserializeClaim", "T", "claim", "deserializationStrategy", "Lkotlinx/serialization/DeserializationStrategy;", "(Ljava/lang/String;Lkotlinx/serialization/DeserializationStrategy;)Ljava/lang/Object;", "deserializeClaims", "(Lkotlinx/serialization/DeserializationStrategy;)Ljava/lang/Object;", "auth-foundation_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class OidcUserInfo implements ClaimsProvider {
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

    public OidcUserInfo(ClaimsProvider claimsProvider) {
        Intrinsics.checkNotNullParameter(claimsProvider, "claimsProvider");
        this.$$delegate_0 = claimsProvider;
    }
}
