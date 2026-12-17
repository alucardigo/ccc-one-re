package com.google.android.gms.internal.firebase_ml;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;

/* JADX INFO: compiled from: com.google.firebase:firebase-ml-common@@22.1.1 */
/* JADX INFO: loaded from: classes7.dex */
public final class zzmv {

    @NullableDecl
    private static final Object zzalm;

    @NullableDecl
    private static final Method zzaln;

    @NullableDecl
    private static final Method zzalo;

    @Deprecated
    public static RuntimeException zza(Throwable th) {
        zzml.checkNotNull(th);
        if (th instanceof RuntimeException) {
            throw ((RuntimeException) th);
        }
        if (th instanceof Error) {
            throw ((Error) th);
        }
        throw new RuntimeException(th);
    }

    @NullableDecl
    private static Object zzjg() {
        try {
            return Class.forName("sun.misc.SharedSecrets", false, null).getMethod("getJavaLangAccess", null).invoke(null, null);
        } catch (ThreadDeath e) {
            throw e;
        } catch (Throwable unused) {
            return null;
        }
    }

    @NullableDecl
    private static Method zzjh() {
        try {
            Method methodZza = zza("getStackTraceDepth", Throwable.class);
            if (methodZza == null) {
                return null;
            }
            methodZza.invoke(zzjg(), new Throwable());
            return methodZza;
        } catch (IllegalAccessException | UnsupportedOperationException | InvocationTargetException unused) {
            return null;
        }
    }

    @NullableDecl
    private static Method zza(String str, Class<?>... clsArr) throws ThreadDeath {
        try {
            return Class.forName("sun.misc.JavaLangAccess", false, null).getMethod(str, clsArr);
        } catch (ThreadDeath e) {
            throw e;
        } catch (Throwable unused) {
            return null;
        }
    }

    static {
        Object objZzjg = zzjg();
        zzalm = objZzjg;
        zzaln = objZzjg == null ? null : zza("getStackTraceElement", Throwable.class, Integer.TYPE);
        zzalo = objZzjg != null ? zzjh() : null;
    }
}
