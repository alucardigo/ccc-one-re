package com.okta.authfoundation.claims;

import java.util.Set;
import kotlin.Metadata;
import kotlinx.serialization.DeserializationStrategy;

/* JADX INFO: compiled from: ClaimsProvider.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u000e\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H&J+\u0010\u0005\u001a\u0004\u0018\u0001H\u0006\"\u0004\b\u0000\u0010\u00062\u0006\u0010\u0007\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u0002H\u00060\tH&¢\u0006\u0002\u0010\nJ!\u0010\u000b\u001a\u0002H\u0006\"\u0004\b\u0000\u0010\u00062\f\u0010\b\u001a\b\u0012\u0004\u0012\u0002H\u00060\tH&¢\u0006\u0002\u0010\f¨\u0006\r"}, d2 = {"Lcom/okta/authfoundation/claims/ClaimsProvider;", "", "availableClaims", "", "", "deserializeClaim", "T", "claim", "deserializationStrategy", "Lkotlinx/serialization/DeserializationStrategy;", "(Ljava/lang/String;Lkotlinx/serialization/DeserializationStrategy;)Ljava/lang/Object;", "deserializeClaims", "(Lkotlinx/serialization/DeserializationStrategy;)Ljava/lang/Object;", "auth-foundation_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public interface ClaimsProvider {
    Set<String> availableClaims();

    <T> T deserializeClaim(String claim, DeserializationStrategy<T> deserializationStrategy);

    <T> T deserializeClaims(DeserializationStrategy<T> deserializationStrategy);
}
