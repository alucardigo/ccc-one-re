package com.okta.authfoundation.jwt;

import com.google.firebase.crashlytics.internal.metadata.UserMetadata;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Jwks.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0001\u000bB\u0015\b\u0000\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0002\u0010\u0005J\r\u0010\b\u001a\u00020\tH\u0000¢\u0006\u0002\b\nR\u001a\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\f"}, d2 = {"Lcom/okta/authfoundation/jwt/Jwks;", "", UserMetadata.KEYDATA_FILENAME, "", "Lcom/okta/authfoundation/jwt/Jwks$Key;", "(Ljava/util/List;)V", "getKeys$auth_foundation_release", "()Ljava/util/List;", "toSerializableJwks", "Lcom/okta/authfoundation/jwt/SerializableJwks;", "toSerializableJwks$auth_foundation_release", "Key", "auth-foundation_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class Jwks {
    private final List<Key> keys;

    public Jwks(List<Key> keys) {
        Intrinsics.checkNotNullParameter(keys, "keys");
        this.keys = keys;
    }

    public final List<Key> getKeys$auth_foundation_release() {
        return this.keys;
    }

    /* JADX INFO: compiled from: Jwks.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B;\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\tJ\r\u0010\u0011\u001a\u00020\u0012H\u0000¢\u0006\u0002\b\u0013R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000b¨\u0006\u0014"}, d2 = {"Lcom/okta/authfoundation/jwt/Jwks$Key;", "", "keyId", "", "use", "keyType", "algorithm", "exponent", "modulus", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getAlgorithm", "()Ljava/lang/String;", "getExponent", "getKeyId", "getKeyType", "getModulus", "getUse", "toSerializableJwksKey", "Lcom/okta/authfoundation/jwt/SerializableJwks$Key;", "toSerializableJwksKey$auth_foundation_release", "auth-foundation_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Key {
        private final String algorithm;
        private final String exponent;
        private final String keyId;
        private final String keyType;
        private final String modulus;
        private final String use;

        public Key(String keyId, String use, String keyType, String str, String str2, String str3) {
            Intrinsics.checkNotNullParameter(keyId, "keyId");
            Intrinsics.checkNotNullParameter(use, "use");
            Intrinsics.checkNotNullParameter(keyType, "keyType");
            this.keyId = keyId;
            this.use = use;
            this.keyType = keyType;
            this.algorithm = str;
            this.exponent = str2;
            this.modulus = str3;
        }

        public final String getKeyId() {
            return this.keyId;
        }

        public final String getUse() {
            return this.use;
        }

        public final String getKeyType() {
            return this.keyType;
        }

        public final String getAlgorithm() {
            return this.algorithm;
        }

        public final String getExponent() {
            return this.exponent;
        }

        public final String getModulus() {
            return this.modulus;
        }

        public final SerializableJwks.Key toSerializableJwksKey$auth_foundation_release() {
            String str = this.algorithm;
            String str2 = this.exponent;
            String str3 = this.modulus;
            return new SerializableJwks.Key(this.keyId, this.use, this.keyType, str, str2, str3);
        }
    }

    public final SerializableJwks toSerializableJwks$auth_foundation_release() {
        List<Key> list = this.keys;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((Key) it.next()).toSerializableJwksKey$auth_foundation_release());
        }
        return new SerializableJwks(arrayList);
    }
}
