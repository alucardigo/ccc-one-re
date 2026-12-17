package com.okta.authfoundation.credential;

import com.google.android.gms.analytics.ecommerce.ProductAction;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TokenStorage.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\bf\u0018\u00002\u00020\u0001:\u0001\u000fJ\u0019\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H¦@ø\u0001\u0000¢\u0006\u0002\u0010\u0006J\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bH¦@ø\u0001\u0000¢\u0006\u0002\u0010\nJ\u0019\u0010\u000b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H¦@ø\u0001\u0000¢\u0006\u0002\u0010\u0006J\u0019\u0010\f\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\tH¦@ø\u0001\u0000¢\u0006\u0002\u0010\u000e\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0010"}, d2 = {"Lcom/okta/authfoundation/credential/TokenStorage;", "", ProductAction.ACTION_ADD, "", "id", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", RemoteConfigConstants.ResponseFieldKey.ENTRIES, "", "Lcom/okta/authfoundation/credential/TokenStorage$Entry;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", ProductAction.ACTION_REMOVE, "replace", "updatedEntry", "(Lcom/okta/authfoundation/credential/TokenStorage$Entry;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Entry", "auth-foundation_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public interface TokenStorage {
    Object add(String str, Continuation<? super Unit> continuation);

    Object entries(Continuation<? super List<Entry>> continuation);

    Object remove(String str, Continuation<? super Unit> continuation);

    Object replace(Entry entry, Continuation<? super Unit> continuation);

    /* JADX INFO: compiled from: TokenStorage.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0007¢\u0006\u0002\u0010\bJ\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u0012\u001a\u00020\u0013H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u001d\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u0014"}, d2 = {"Lcom/okta/authfoundation/credential/TokenStorage$Entry;", "", "identifier", "", "token", "Lcom/okta/authfoundation/credential/Token;", "tags", "", "(Ljava/lang/String;Lcom/okta/authfoundation/credential/Token;Ljava/util/Map;)V", "getIdentifier", "()Ljava/lang/String;", "getTags", "()Ljava/util/Map;", "getToken", "()Lcom/okta/authfoundation/credential/Token;", "equals", "", "other", "hashCode", "", "auth-foundation_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Entry {
        private final String identifier;
        private final Map<String, String> tags;
        private final Token token;

        public Entry(String identifier, Token token, Map<String, String> tags) {
            Intrinsics.checkNotNullParameter(identifier, "identifier");
            Intrinsics.checkNotNullParameter(tags, "tags");
            this.identifier = identifier;
            this.token = token;
            this.tags = tags;
        }

        public final String getIdentifier() {
            return this.identifier;
        }

        public final Token getToken() {
            return this.token;
        }

        public final Map<String, String> getTags() {
            return this.tags;
        }

        public boolean equals(Object other) {
            if (other == this) {
                return true;
            }
            if (!(other instanceof Entry)) {
                return false;
            }
            Entry entry = (Entry) other;
            return Intrinsics.areEqual(entry.identifier, this.identifier) && Intrinsics.areEqual(entry.token, this.token) && Intrinsics.areEqual(entry.tags, this.tags);
        }

        public int hashCode() {
            return Objects.hash(this.identifier, this.token, this.tags);
        }
    }
}
