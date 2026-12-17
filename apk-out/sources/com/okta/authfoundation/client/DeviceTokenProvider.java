package com.okta.authfoundation.client;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.security.crypto.EncryptedSharedPreferences;
import androidx.security.crypto.MasterKeys;
import java.io.IOException;
import java.security.GeneralSecurityException;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DeviceTokenProvider.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\b\u001a\u00020\t8\u0000X\u0081\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u0016\u0010\u000e\u001a\n \u0010*\u0004\u0018\u00010\u000f0\u000fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/okta/authfoundation/client/DeviceTokenProvider;", "", "appContext", "Landroid/content/Context;", "(Landroid/content/Context;)V", "deviceToken", "", "masterKeyAlias", "sharedPrefs", "Landroid/content/SharedPreferences;", "getSharedPrefs$auth_foundation_release$annotations", "()V", "getSharedPrefs$auth_foundation_release", "()Landroid/content/SharedPreferences;", "sharedPrefsEditor", "Landroid/content/SharedPreferences$Editor;", "kotlin.jvm.PlatformType", "Companion", "auth-foundation_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class DeviceTokenProvider {
    private static final String FILE_NAME = "com.okta.authfoundation.device_token_storage";
    public static final String PREFERENCE_KEY = "com.okta.authfoundation.device_token_key";
    private static DeviceTokenProvider instance;
    private final String deviceToken;
    private final String masterKeyAlias;
    private final SharedPreferences sharedPrefs;
    private final SharedPreferences.Editor sharedPrefsEditor;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Object lock = new Object();

    public /* synthetic */ DeviceTokenProvider(Context context, DefaultConstructorMarker defaultConstructorMarker) {
        this(context);
    }

    public static /* synthetic */ void getSharedPrefs$auth_foundation_release$annotations() {
    }

    /* JADX INFO: compiled from: DeviceTokenProvider.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0080\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0015\u0010\r\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u000fH\u0000¢\u0006\u0002\b\u0010R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u0016\u0010\u0005\u001a\u00020\u00048\u0000X\u0081T¢\u0006\b\n\u0000\u0012\u0004\b\u0006\u0010\u0002R\u0014\u0010\u0007\u001a\u00020\u00048@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u000e\u0010\n\u001a\u00020\u000bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/okta/authfoundation/client/DeviceTokenProvider$Companion;", "", "()V", "FILE_NAME", "", "PREFERENCE_KEY", "getPREFERENCE_KEY$auth_foundation_release$annotations", "deviceToken", "getDeviceToken$auth_foundation_release", "()Ljava/lang/String;", "instance", "Lcom/okta/authfoundation/client/DeviceTokenProvider;", "lock", "initialize", "context", "Landroid/content/Context;", "initialize$auth_foundation_release", "auth-foundation_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ void getPREFERENCE_KEY$auth_foundation_release$annotations() {
        }

        private Companion() {
        }

        public final String getDeviceToken$auth_foundation_release() throws IOException {
            DeviceTokenProvider deviceTokenProvider = DeviceTokenProvider.instance;
            if (deviceTokenProvider == null) {
                Intrinsics.throwUninitializedPropertyAccessException("instance");
                deviceTokenProvider = null;
            }
            String str = deviceTokenProvider.deviceToken;
            StringBuilder sb = new StringBuilder();
            int length = str.length();
            for (int i = 0; i < length; i++) {
                char cCharAt = str.charAt(i);
                if (Character.isLetterOrDigit(cCharAt)) {
                    sb.append(cCharAt);
                }
            }
            String string = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string, "filterTo(StringBuilder(), predicate).toString()");
            return string;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r1v0, types: [kotlin.jvm.internal.DefaultConstructorMarker] */
        /* JADX WARN: Type inference failed for: r1v1 */
        public final DeviceTokenProvider initialize$auth_foundation_release(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            synchronized (DeviceTokenProvider.lock) {
                DeviceTokenProvider deviceTokenProvider = 0;
                DeviceTokenProvider deviceTokenProvider2 = null;
                if (DeviceTokenProvider.instance != null) {
                    DeviceTokenProvider deviceTokenProvider3 = DeviceTokenProvider.instance;
                    if (deviceTokenProvider3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("instance");
                    } else {
                        deviceTokenProvider2 = deviceTokenProvider3;
                    }
                    return deviceTokenProvider2;
                }
                Companion companion = DeviceTokenProvider.INSTANCE;
                Context applicationContext = context.getApplicationContext();
                Intrinsics.checkNotNullExpressionValue(applicationContext, "context.applicationContext");
                DeviceTokenProvider.instance = new DeviceTokenProvider(applicationContext, deviceTokenProvider);
                DeviceTokenProvider deviceTokenProvider4 = DeviceTokenProvider.instance;
                if (deviceTokenProvider4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("instance");
                } else {
                    deviceTokenProvider = deviceTokenProvider4;
                }
                return deviceTokenProvider;
            }
        }
    }

    private DeviceTokenProvider(Context context) throws GeneralSecurityException, IOException {
        String orCreate = MasterKeys.getOrCreate(MasterKeys.AES256_GCM_SPEC);
        Intrinsics.checkNotNullExpressionValue(orCreate, "getOrCreate(MasterKeys.AES256_GCM_SPEC)");
        this.masterKeyAlias = orCreate;
        SharedPreferences sharedPreferencesCreate = EncryptedSharedPreferences.create(FILE_NAME, orCreate, context, EncryptedSharedPreferences.PrefKeyEncryptionScheme.AES256_SIV, EncryptedSharedPreferences.PrefValueEncryptionScheme.AES256_GCM);
        Intrinsics.checkNotNullExpressionValue(sharedPreferencesCreate, "create(\n        FILE_NAM…onScheme.AES256_GCM\n    )");
        this.sharedPrefs = sharedPreferencesCreate;
        this.sharedPrefsEditor = sharedPreferencesCreate.edit();
        String string = sharedPreferencesCreate.getString(PREFERENCE_KEY, null);
        if (string == null) {
            string = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(string, "randomUUID().toString()");
            this.sharedPrefsEditor.putString(PREFERENCE_KEY, string);
            this.sharedPrefsEditor.commit();
        }
        Intrinsics.checkNotNullExpressionValue(string, "sharedPrefs.getString(PR…     newDeviceToken\n    }");
        this.deviceToken = string;
    }

    /* JADX INFO: renamed from: getSharedPrefs$auth_foundation_release, reason: from getter */
    public final SharedPreferences getSharedPrefs() {
        return this.sharedPrefs;
    }
}
