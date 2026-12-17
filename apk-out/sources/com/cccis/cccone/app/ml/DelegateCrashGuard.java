package com.cccis.cccone.app.ml;

import android.content.Context;
import android.os.Build;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.core.content.pm.PackageInfoCompat;
import com.cccis.cccone.app.CCCOneApplication;
import com.cccis.cccone.xrfmobile.core.tracing.TracerKt;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.util.HashMap;
import java.util.Properties;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: DelegateCrashGuard.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\bÁ\u0002\u0018\u00002\u00020\u0001:\u0001'B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0005J\u000e\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0010\u001a\u00020\u0005J\u0016\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u000fJ\u0010\u0010\u0015\u001a\u00020\t2\u0006\u0010\u0016\u001a\u00020\u0007H\u0002J\u0015\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u0005H\u0000¢\u0006\u0002\b\u0018J\u000f\u0010\u0019\u001a\u0004\u0018\u00010\u001aH\u0000¢\u0006\u0002\b\u001bJ\n\u0010\u001c\u001a\u0004\u0018\u00010\u001dH\u0002J\r\u0010\u001e\u001a\u00020\tH\u0000¢\u0006\u0002\b\u001fJ\u0012\u0010 \u001a\u0004\u0018\u00010!2\u0006\u0010\"\u001a\u00020\u001dH\u0002J \u0010#\u001a\u00020\u00122\u0006\u0010$\u001a\u00020\u001d2\u0006\u0010%\u001a\u00020\u001d2\u0006\u0010&\u001a\u00020!H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R*\u0010\u000b\u001a\u001e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00070\fj\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0007`\rX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006("}, d2 = {"Lcom/cccis/cccone/app/ml/DelegateCrashGuard;", "", "<init>", "()V", "DIR_NAME", "", "MAX_CRASH_COUNT", "", "DAY_MS", "", "MAX_COOLDOWN_MS", "inFlight", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "shouldAttempt", "", "key", "attemptStarted", "", "attemptFinished", FirebaseAnalytics.Param.SUCCESS, "cooldownMs", "count", "sanitize", "sanitize$androidApp", "appContext", "Landroid/content/Context;", "appContext$androidApp", "guardDir", "Ljava/io/File;", "currentVersionCode", "currentVersionCode$androidApp", "loadState", "Lcom/cccis/cccone/app/ml/DelegateCrashGuard$State;", "file", "saveState", "dir", TypedValues.AttributesType.S_TARGET, RemoteConfigConstants.ResponseFieldKey.STATE, "State", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class DelegateCrashGuard {
    private static final long DAY_MS = 86400000;
    private static final String DIR_NAME = "tflite_nnapi_guard";
    private static final long MAX_COOLDOWN_MS = 1209600000;
    private static final int MAX_CRASH_COUNT = 30;
    public static final DelegateCrashGuard INSTANCE = new DelegateCrashGuard();
    private static final HashMap<String, Integer> inFlight = new HashMap<>();
    public static final int $stable = 8;

    private DelegateCrashGuard() {
    }

    /* JADX INFO: compiled from: DelegateCrashGuard.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\n\b\u0002\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/cccis/cccone/app/ml/DelegateCrashGuard$State;", "", "crashCount", "", "blockedUntilMs", "", "appVersionCode", "fingerprint", "", "<init>", "(IJJLjava/lang/String;)V", "getCrashCount", "()I", "getBlockedUntilMs", "()J", "getAppVersionCode", "getFingerprint", "()Ljava/lang/String;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    private static final class State {
        private final long appVersionCode;
        private final long blockedUntilMs;
        private final int crashCount;
        private final String fingerprint;

        public State(int i, long j, long j2, String fingerprint) {
            Intrinsics.checkNotNullParameter(fingerprint, "fingerprint");
            this.crashCount = i;
            this.blockedUntilMs = j;
            this.appVersionCode = j2;
            this.fingerprint = fingerprint;
        }

        public final int getCrashCount() {
            return this.crashCount;
        }

        public final long getBlockedUntilMs() {
            return this.blockedUntilMs;
        }

        public final long getAppVersionCode() {
            return this.appVersionCode;
        }

        public final String getFingerprint() {
            return this.fingerprint;
        }
    }

    /* JADX WARN: Code duplicated, block: B:52:0x0120  */
    public final synchronized boolean shouldAttempt(String key) {
        Object objM12054constructorimpl;
        String str;
        long blockedUntilMs;
        Intrinsics.checkNotNullParameter(key, "key");
        try {
            Result.Companion companion = Result.INSTANCE;
            DelegateCrashGuard delegateCrashGuard = this;
            File fileGuardDir = guardDir();
            if (fileGuardDir == null) {
                return true;
            }
            String strSanitize$androidApp = sanitize$androidApp(key);
            File file = new File(fileGuardDir, strSanitize$androidApp + ".state");
            File file2 = new File(fileGuardDir, strSanitize$androidApp + ".inprogress");
            long jCurrentVersionCode$androidApp = currentVersionCode$androidApp();
            String str2 = Build.FINGERPRINT;
            if (str2 == null) {
                str2 = "";
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            State stateLoadState = loadState(file);
            if (stateLoadState != null && (stateLoadState.getAppVersionCode() != jCurrentVersionCode$androidApp || !Intrinsics.areEqual(stateLoadState.getFingerprint(), str2))) {
                try {
                    Result.Companion companion2 = Result.INSTANCE;
                    Result.m12054constructorimpl(Boolean.valueOf(file.delete()));
                } catch (Throwable th) {
                    Result.Companion companion3 = Result.INSTANCE;
                    Result.m12054constructorimpl(ResultKt.createFailure(th));
                }
                try {
                    Result.Companion companion4 = Result.INSTANCE;
                    Result.m12054constructorimpl(Boolean.valueOf(file2.delete()));
                } catch (Throwable th2) {
                    Result.Companion companion5 = Result.INSTANCE;
                    Result.m12054constructorimpl(ResultKt.createFailure(th2));
                }
                return true;
            }
            if (file2.exists()) {
                Integer num = inFlight.get(strSanitize$androidApp);
                if ((num != null ? num.intValue() : 0) == 0) {
                    try {
                        Result.Companion companion6 = Result.INSTANCE;
                        Result.m12054constructorimpl(Boolean.valueOf(file2.delete()));
                    } catch (Throwable th3) {
                        Result.Companion companion7 = Result.INSTANCE;
                        Result.m12054constructorimpl(ResultKt.createFailure(th3));
                    }
                    int iMin = Math.min((stateLoadState != null ? stateLoadState.getCrashCount() : 0) + 1, 30);
                    if (iMin >= 2) {
                        blockedUntilMs = jCurrentTimeMillis + cooldownMs(iMin);
                    } else {
                        blockedUntilMs = stateLoadState != null ? stateLoadState.getBlockedUntilMs() : 0L;
                    }
                    str = str2;
                    stateLoadState = new State(iMin, blockedUntilMs, jCurrentVersionCode$androidApp, str);
                    saveState(fileGuardDir, file, stateLoadState);
                    TracerKt.getTracerX().traceInfo("Delegate guard: unfinished attempt for " + key + " detected, crashCount=" + iMin);
                } else {
                    str = str2;
                }
            } else {
                str = str2;
            }
            if (stateLoadState == null) {
                return true;
            }
            if (stateLoadState.getBlockedUntilMs() > jCurrentTimeMillis + MAX_COOLDOWN_MS) {
                saveState(fileGuardDir, file, new State(stateLoadState.getCrashCount(), 0L, jCurrentVersionCode$androidApp, str));
                return true;
            }
            State state = stateLoadState;
            if (state.getBlockedUntilMs() <= jCurrentTimeMillis) {
                objM12054constructorimpl = Result.m12054constructorimpl(true);
                if (Result.m12060isFailureimpl(objM12054constructorimpl)) {
                    objM12054constructorimpl = true;
                }
                return ((Boolean) objM12054constructorimpl).booleanValue();
            }
            TracerKt.getTracerX().traceInfo("Delegate guard: skipping " + key + " until " + state.getBlockedUntilMs());
            return false;
            throw th;
        } catch (Throwable th4) {
            Result.Companion companion8 = Result.INSTANCE;
            objM12054constructorimpl = Result.m12054constructorimpl(ResultKt.createFailure(th4));
        }
    }

    public final synchronized void attemptStarted(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        try {
            Result.Companion companion = Result.INSTANCE;
            DelegateCrashGuard delegateCrashGuard = this;
            HashMap<String, Integer> map = inFlight;
            HashMap<String, Integer> map2 = map;
            String strSanitize$androidApp = sanitize$androidApp(key);
            Integer num = map.get(sanitize$androidApp(key));
            map2.put(strSanitize$androidApp, Integer.valueOf((num != null ? num.intValue() : 0) + 1));
            File fileGuardDir = guardDir();
            if (fileGuardDir == null) {
                return;
            }
            fileGuardDir.mkdirs();
            Result.m12054constructorimpl(Boolean.valueOf(new File(fileGuardDir, sanitize$androidApp(key) + ".inprogress").createNewFile()));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m12054constructorimpl(ResultKt.createFailure(th));
        }
    }

    public final synchronized void attemptFinished(String key, boolean success) {
        Intrinsics.checkNotNullParameter(key, "key");
        try {
            Result.Companion companion = Result.INSTANCE;
            DelegateCrashGuard delegateCrashGuard = this;
            String strSanitize$androidApp = sanitize$androidApp(key);
            HashMap<String, Integer> map = inFlight;
            Integer num = map.get(strSanitize$androidApp);
            int iIntValue = (num != null ? num.intValue() : 1) - 1;
            if (iIntValue <= 0) {
                map.remove(strSanitize$androidApp);
            } else {
                map.put(strSanitize$androidApp, Integer.valueOf(iIntValue));
            }
            File fileGuardDir = guardDir();
            if (fileGuardDir == null) {
                return;
            }
            if (iIntValue <= 0) {
                new File(fileGuardDir, strSanitize$androidApp + ".inprogress").delete();
            }
            if (success) {
                new File(fileGuardDir, strSanitize$androidApp + ".state").delete();
            }
            Result.m12054constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m12054constructorimpl(ResultKt.createFailure(th));
        }
    }

    private final long cooldownMs(int count) {
        return Math.min(86400000 << RangesKt.coerceIn(count - 2, 0, 4), MAX_COOLDOWN_MS);
    }

    public final String sanitize$androidApp(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return new Regex("[^A-Za-z0-9._-]").replace(key, "_");
    }

    public final Context appContext$androidApp() {
        Object objM12054constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            DelegateCrashGuard delegateCrashGuard = this;
            objM12054constructorimpl = Result.m12054constructorimpl(CCCOneApplication.INSTANCE.getInstance().getApplicationContext());
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM12054constructorimpl = Result.m12054constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m12060isFailureimpl(objM12054constructorimpl)) {
            objM12054constructorimpl = null;
        }
        return (Context) objM12054constructorimpl;
    }

    private final File guardDir() {
        Object objM12054constructorimpl;
        File noBackupFilesDir;
        try {
            Result.Companion companion = Result.INSTANCE;
            DelegateCrashGuard delegateCrashGuard = this;
            Context contextAppContext$androidApp = appContext$androidApp();
            objM12054constructorimpl = Result.m12054constructorimpl((contextAppContext$androidApp == null || (noBackupFilesDir = contextAppContext$androidApp.getNoBackupFilesDir()) == null) ? null : new File(noBackupFilesDir, DIR_NAME));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM12054constructorimpl = Result.m12054constructorimpl(ResultKt.createFailure(th));
        }
        return (File) (Result.m12060isFailureimpl(objM12054constructorimpl) ? null : objM12054constructorimpl);
    }

    public final long currentVersionCode$androidApp() {
        Object objM12054constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            DelegateCrashGuard delegateCrashGuard = this;
            Context contextAppContext$androidApp = appContext$androidApp();
            if (contextAppContext$androidApp == null) {
                return -1L;
            }
            objM12054constructorimpl = Result.m12054constructorimpl(Long.valueOf(PackageInfoCompat.getLongVersionCode(contextAppContext$androidApp.getPackageManager().getPackageInfo(contextAppContext$androidApp.getPackageName(), 0))));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM12054constructorimpl = Result.m12054constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m12060isFailureimpl(objM12054constructorimpl)) {
            objM12054constructorimpl = -1L;
        }
        return ((Number) objM12054constructorimpl).longValue();
    }

    private final State loadState(File file) {
        Object objM12054constructorimpl;
        Integer intOrNull;
        Long longOrNull;
        Long longOrNull2;
        try {
            Result.Companion companion = Result.INSTANCE;
            DelegateCrashGuard delegateCrashGuard = this;
            if (!file.exists()) {
                return null;
            }
            Properties properties = new Properties();
            FileInputStream fileInputStream = new FileInputStream(file);
            try {
                properties.load(fileInputStream);
                Unit unit = Unit.INSTANCE;
                CloseableKt.closeFinally(fileInputStream, null);
                String property = properties.getProperty("crashCount");
                if (property != null && (intOrNull = StringsKt.toIntOrNull(property)) != null) {
                    int iIntValue = intOrNull.intValue();
                    String property2 = properties.getProperty("blockedUntilMs");
                    if (property2 != null && (longOrNull = StringsKt.toLongOrNull(property2)) != null) {
                        long jLongValue = longOrNull.longValue();
                        String property3 = properties.getProperty("appVersionCode");
                        if (property3 != null && (longOrNull2 = StringsKt.toLongOrNull(property3)) != null) {
                            long jLongValue2 = longOrNull2.longValue();
                            String property4 = properties.getProperty("fingerprint");
                            if (property4 == null) {
                                return null;
                            }
                            objM12054constructorimpl = Result.m12054constructorimpl(new State(iIntValue, jLongValue, jLongValue2, property4));
                        }
                    }
                }
                return null;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    CloseableKt.closeFinally(fileInputStream, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            Result.Companion companion2 = Result.INSTANCE;
            objM12054constructorimpl = Result.m12054constructorimpl(ResultKt.createFailure(th3));
        }
        return (State) (Result.m12060isFailureimpl(objM12054constructorimpl) ? null : objM12054constructorimpl);
    }

    private final void saveState(File dir, File target, State state) {
        Object objM12054constructorimpl;
        Object objM12053boximpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            DelegateCrashGuard delegateCrashGuard = this;
            dir.mkdirs();
            Properties properties = new Properties();
            properties.setProperty("crashCount", String.valueOf(state.getCrashCount()));
            properties.setProperty("blockedUntilMs", String.valueOf(state.getBlockedUntilMs()));
            properties.setProperty("appVersionCode", String.valueOf(state.getAppVersionCode()));
            properties.setProperty("fingerprint", state.getFingerprint());
            File file = new File(dir, target.getName() + ".tmp");
            try {
                FileOutputStream fileOutputStream = new FileOutputStream(file);
                try {
                    try {
                        properties.store(fileOutputStream, (String) null);
                        Unit unit = Unit.INSTANCE;
                        CloseableKt.closeFinally(fileOutputStream, null);
                        if (!file.renameTo(target)) {
                            file.delete();
                        }
                        objM12053boximpl = Unit.INSTANCE;
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            CloseableKt.closeFinally(fileOutputStream, th);
                            throw th2;
                        }
                    }
                } catch (Throwable th3) {
                    Result.Companion companion2 = Result.INSTANCE;
                    objM12054constructorimpl = Result.m12054constructorimpl(ResultKt.createFailure(th3));
                    objM12053boximpl = Result.m12053boximpl(objM12054constructorimpl);
                }
            } catch (Throwable unused) {
                Result.Companion companion3 = Result.INSTANCE;
                objM12054constructorimpl = Result.m12054constructorimpl(Boolean.valueOf(file.delete()));
                objM12053boximpl = Result.m12053boximpl(objM12054constructorimpl);
                Result.m12054constructorimpl(objM12053boximpl);
            }
            Result.m12054constructorimpl(objM12053boximpl);
        } catch (Throwable th4) {
            Result.Companion companion4 = Result.INSTANCE;
            Result.m12054constructorimpl(ResultKt.createFailure(th4));
        }
    }
}
