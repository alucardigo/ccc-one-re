package com.cccis.cccone.xrfmobile.services;

import android.content.Context;
import android.content.SharedPreferences;
import android.security.keystore.KeyGenParameterSpec;
import android.util.Base64;
import com.cccis.cccone.xrfmobile.services.keyVault.IKeyVaultService;
import com.google.android.gms.stats.CodePackage;
import java.io.IOException;
import java.security.InvalidAlgorithmParameterException;
import java.security.Key;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.UnrecoverableKeyException;
import java.security.cert.CertificateException;
import java.util.List;
import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;
import javax.crypto.spec.GCMParameterSpec;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: KeyStoreService.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u0007H\u0016J\u0012\u0010\u0017\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0015\u001a\u00020\u0007H\u0016J\u0010\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u0015\u001a\u00020\u0007H\u0016J\u0010\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u0007H\u0002R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0007X\u0082D¢\u0006\u0002\n\u0000R\u0016\u0010\n\u001a\n \f*\u0004\u0018\u00010\u000b0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\r\u001a\u00020\u000e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001d"}, d2 = {"Lcom/cccis/cccone/xrfmobile/services/KeyVaultService;", "Lcom/cccis/cccone/xrfmobile/services/keyVault/IKeyVaultService;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "PROVIDER", "", "TRANSFORMATION", "IV_SEPARATOR", "prefs", "Landroid/content/SharedPreferences;", "kotlin.jvm.PlatformType", "keyStore", "Ljava/security/KeyStore;", "getKeyStore", "()Ljava/security/KeyStore;", "keyStore$delegate", "Lkotlin/Lazy;", "writeKey", "", "guid", "secret", "readKey", "deleteKey", "", "getOrCreateSecretKey", "Ljavax/crypto/SecretKey;", "alias", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class KeyVaultService implements IKeyVaultService {
    public static final int $stable = 8;
    private final String IV_SEPARATOR;
    private final String PROVIDER;
    private final String TRANSFORMATION;

    /* JADX INFO: renamed from: keyStore$delegate, reason: from kotlin metadata */
    private final Lazy keyStore;
    private final SharedPreferences prefs;

    public KeyVaultService(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.PROVIDER = "AndroidKeyStore";
        this.TRANSFORMATION = "AES/GCM/NoPadding";
        this.IV_SEPARATOR = "]";
        this.prefs = context.getSharedPreferences("secure_kmp_storage", 0);
        this.keyStore = LazyKt.lazy(new Function0() { // from class: com.cccis.cccone.xrfmobile.services.KeyVaultService$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return KeyVaultService.keyStore_delegate$lambda$0(this.f$0);
            }
        });
    }

    private final KeyStore getKeyStore() {
        Object value = this.keyStore.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (KeyStore) value;
    }

    static final KeyStore keyStore_delegate$lambda$0(KeyVaultService keyVaultService) throws NoSuchAlgorithmException, IOException, KeyStoreException, CertificateException {
        KeyStore keyStore = KeyStore.getInstance(keyVaultService.PROVIDER);
        keyStore.load(null);
        return keyStore;
    }

    @Override // com.cccis.cccone.xrfmobile.services.keyVault.IKeyVaultService
    public boolean writeKey(String guid, String secret) {
        Intrinsics.checkNotNullParameter(guid, "guid");
        Intrinsics.checkNotNullParameter(secret, "secret");
        try {
            SecretKey orCreateSecretKey = getOrCreateSecretKey(guid);
            Cipher cipher = Cipher.getInstance(this.TRANSFORMATION);
            cipher.init(1, orCreateSecretKey);
            byte[] bytes = secret.getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            byte[] bArrDoFinal = cipher.doFinal(bytes);
            String strEncodeToString = Base64.encodeToString(cipher.getIV(), 2);
            String strEncodeToString2 = Base64.encodeToString(bArrDoFinal, 2);
            String str = strEncodeToString + this.IV_SEPARATOR + strEncodeToString2;
            SharedPreferences prefs = this.prefs;
            Intrinsics.checkNotNullExpressionValue(prefs, "prefs");
            SharedPreferences.Editor editorEdit = prefs.edit();
            editorEdit.putString(guid, str);
            editorEdit.apply();
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override // com.cccis.cccone.xrfmobile.services.keyVault.IKeyVaultService
    public String readKey(String guid) {
        Intrinsics.checkNotNullParameter(guid, "guid");
        try {
            String string = this.prefs.getString(guid, null);
            if (string == null) {
                return null;
            }
            List listSplit$default = StringsKt.split$default((CharSequence) string, new String[]{this.IV_SEPARATOR}, false, 0, 6, (Object) null);
            if (listSplit$default.size() != 2) {
                return null;
            }
            byte[] bArrDecode = Base64.decode((String) listSplit$default.get(0), 2);
            byte[] bArrDecode2 = Base64.decode((String) listSplit$default.get(1), 2);
            Key key = getKeyStore().getKey(guid, null);
            SecretKey secretKey = key instanceof SecretKey ? (SecretKey) key : null;
            if (secretKey == null) {
                return null;
            }
            Cipher cipher = Cipher.getInstance(this.TRANSFORMATION);
            cipher.init(2, secretKey, new GCMParameterSpec(128, bArrDecode));
            byte[] bArrDoFinal = cipher.doFinal(bArrDecode2);
            Intrinsics.checkNotNull(bArrDoFinal);
            return new String(bArrDoFinal, Charsets.UTF_8);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    @Override // com.cccis.cccone.xrfmobile.services.keyVault.IKeyVaultService
    public void deleteKey(String guid) {
        Intrinsics.checkNotNullParameter(guid, "guid");
        try {
            if (getKeyStore().containsAlias(guid)) {
                getKeyStore().deleteEntry(guid);
            }
            SharedPreferences prefs = this.prefs;
            Intrinsics.checkNotNullExpressionValue(prefs, "prefs");
            SharedPreferences.Editor editorEdit = prefs.edit();
            editorEdit.remove(guid);
            editorEdit.apply();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private final SecretKey getOrCreateSecretKey(String alias) throws NoSuchAlgorithmException, UnrecoverableKeyException, KeyStoreException, NoSuchProviderException, InvalidAlgorithmParameterException {
        if (getKeyStore().containsAlias(alias)) {
            Key key = getKeyStore().getKey(alias, null);
            Intrinsics.checkNotNull(key, "null cannot be cast to non-null type javax.crypto.SecretKey");
            return (SecretKey) key;
        }
        KeyGenerator keyGenerator = KeyGenerator.getInstance("AES", this.PROVIDER);
        KeyGenParameterSpec keyGenParameterSpecBuild = new KeyGenParameterSpec.Builder(alias, 3).setBlockModes(CodePackage.GCM).setEncryptionPaddings("NoPadding").setKeySize(256).build();
        Intrinsics.checkNotNullExpressionValue(keyGenParameterSpecBuild, "build(...)");
        keyGenerator.init(keyGenParameterSpecBuild);
        SecretKey secretKeyGenerateKey = keyGenerator.generateKey();
        Intrinsics.checkNotNullExpressionValue(secretKeyGenerateKey, "generateKey(...)");
        return secretKeyGenerateKey;
    }
}
