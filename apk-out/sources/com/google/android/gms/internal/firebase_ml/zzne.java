package com.google.android.gms.internal.firebase_ml;

import java.io.PrintStream;

/* JADX INFO: compiled from: com.google.firebase:firebase-ml-common@@22.1.1 */
/* JADX INFO: loaded from: classes7.dex */
public final class zzne {
    private static final zznh zzalv;
    private static final int zzalw;

    public static void zza(Throwable th, Throwable th2) {
        zzalv.zza(th, th2);
    }

    /* JADX INFO: compiled from: com.google.firebase:firebase-ml-common@@22.1.1 */
    static final class zza extends zznh {
        zza() {
        }

        @Override // com.google.android.gms.internal.firebase_ml.zznh
        public final void zza(Throwable th, Throwable th2) {
        }

        @Override // com.google.android.gms.internal.firebase_ml.zznh
        public final void zzb(Throwable th) {
            th.printStackTrace();
        }
    }

    public static void zzb(Throwable th) {
        zzalv.zzb(th);
    }

    private static Integer zzjp() {
        try {
            return (Integer) Class.forName("android.os.Build$VERSION").getField("SDK_INT").get(null);
        } catch (Exception e) {
            System.err.println("Failed to retrieve value from android.os.Build$VERSION.SDK_INT due to the following exception.");
            e.printStackTrace(System.err);
            return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0022 A[Catch: all -> 0x0028, TRY_LEAVE, TryCatch #0 {all -> 0x0028, blocks: (B:4:0x0006, B:6:0x000e, B:7:0x0014, B:9:0x001c, B:10:0x0022), top: B:24:0x0006 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0014 A[Catch: all -> 0x0028, TryCatch #0 {all -> 0x0028, blocks: (B:4:0x0006, B:6:0x000e, B:7:0x0014, B:9:0x001c, B:10:0x0022), top: B:24:0x0006 }] */
    /* JADX WARN: Code duplicated, block: B:9:0x001c A[Catch: all -> 0x0028, TryCatch #0 {all -> 0x0028, blocks: (B:4:0x0006, B:6:0x000e, B:7:0x0014, B:9:0x001c, B:10:0x0022), top: B:24:0x0006 }] */
    static {
        Integer numZzjp;
        zznh zzaVar;
        try {
            numZzjp = zzjp();
            if (numZzjp != null) {
                try {
                    if (numZzjp.intValue() >= 19) {
                        zzaVar = new zznk();
                    } else if (!Boolean.getBoolean("com.google.devtools.build.android.desugar.runtime.twr_disable_mimic")) {
                        zzaVar = new zzni();
                    } else {
                        zzaVar = new zza();
                    }
                } catch (Throwable th) {
                    th = th;
                    PrintStream printStream = System.err;
                    String name = zza.class.getName();
                    StringBuilder sb = new StringBuilder(String.valueOf(name).length() + 133);
                    sb.append("An error has occurred when initializing the try-with-resources desuguring strategy. The default strategy ");
                    sb.append(name);
                    sb.append("will be used. The error is: ");
                    printStream.println(sb.toString());
                    th.printStackTrace(System.err);
                    zzaVar = new zza();
                }
            } else if (!Boolean.getBoolean("com.google.devtools.build.android.desugar.runtime.twr_disable_mimic")) {
                zzaVar = new zzni();
            } else {
                zzaVar = new zza();
            }
        } catch (Throwable th2) {
            th = th2;
            numZzjp = null;
        }
        zzalv = zzaVar;
        zzalw = numZzjp == null ? 1 : numZzjp.intValue();
    }
}
