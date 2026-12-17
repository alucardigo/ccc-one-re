package com.google.android.gms.internal.gtm;

import android.content.Context;
import com.google.android.gms.common.internal.Preconditions;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Locale;
import java.util.UUID;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;

/* JADX INFO: compiled from: com.google.android.gms:play-services-analytics-impl@@17.0.1 */
/* JADX INFO: loaded from: classes7.dex */
public final class zzcn extends zzbs {
    private volatile String zza;
    private Future<String> zzb;

    protected zzcn(zzbv zzbvVar) {
        super(zzbvVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:43:0x004e A[EXC_TOP_SPLITTER, PHI: r4
  0x004e: PHI (r4v3 java.io.FileOutputStream) = (r4v2 java.io.FileOutputStream), (r4v4 java.io.FileOutputStream) binds: [B:19:0x004c, B:26:0x005c] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    public final String zzf() {
        String lowerCase = UUID.randomUUID().toString().toLowerCase(Locale.US);
        try {
            Context contextZza = zzq().zza();
            Preconditions.checkNotEmpty(lowerCase);
            Preconditions.checkNotMainThread("ClientId should be saved from worker thread");
            FileOutputStream fileOutputStreamOpenFileOutput = null;
            try {
                try {
                    try {
                        zzP("Storing clientId", lowerCase);
                        fileOutputStreamOpenFileOutput = contextZza.openFileOutput("gaClientId", 0);
                        fileOutputStreamOpenFileOutput.write(lowerCase.getBytes());
                        if (fileOutputStreamOpenFileOutput != null) {
                            try {
                                fileOutputStreamOpenFileOutput.close();
                                return lowerCase;
                            } catch (IOException e) {
                                zzK("Failed to close clientId writing stream", e);
                            }
                        }
                        return lowerCase;
                    } catch (Throwable th) {
                        if (fileOutputStreamOpenFileOutput != null) {
                            try {
                                fileOutputStreamOpenFileOutput.close();
                            } catch (IOException e2) {
                                zzK("Failed to close clientId writing stream", e2);
                            }
                        }
                        throw th;
                    }
                } catch (FileNotFoundException e3) {
                    zzK("Error creating clientId file", e3);
                    if (fileOutputStreamOpenFileOutput != null) {
                        try {
                            fileOutputStreamOpenFileOutput.close();
                        } catch (IOException e4) {
                            zzK("Failed to close clientId writing stream", e4);
                        }
                    }
                    return "0";
                }
            } catch (IOException e5) {
                zzK("Error writing to clientId file", e5);
                if (fileOutputStreamOpenFileOutput != null) {
                    fileOutputStreamOpenFileOutput.close();
                }
                return "0";
            }
        } catch (Exception e6) {
            zzK("Error saving clientId file", e6);
            return "0";
        }
    }

    public final String zzb() {
        String str;
        zzW();
        synchronized (this) {
            if (this.zza == null) {
                this.zzb = zzq().zzg(new zzcl(this));
            }
            Future<String> future = this.zzb;
            if (future != null) {
                try {
                    this.zza = future.get();
                } catch (InterruptedException e) {
                    zzS("ClientId loading or generation was interrupted", e);
                    this.zza = "0";
                } catch (ExecutionException e2) {
                    zzK("Failed to load or generate client id", e2);
                    this.zza = "0";
                }
                if (this.zza == null) {
                    this.zza = "0";
                }
                zzP("Loaded clientId", this.zza);
                this.zzb = null;
                str = this.zza;
            } else {
                str = this.zza;
            }
            throw th;
        }
        return str;
    }

    /* JADX INFO: Removed unreachable split cross block B:59:0x0087 */
    /* JADX WARN: Code duplicated, block: B:50:0x0076 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:55:0x0032 A[EXC_TOP_SPLITTER, PHI: r4
  0x0032: PHI (r4v5 java.io.FileInputStream) = 
  (r4v3 java.io.FileInputStream)
  (r4v4 java.io.FileInputStream)
  (r4v7 java.io.FileInputStream)
  (r4v7 java.io.FileInputStream)
 binds: [B:30:0x006f, B:41:0x0080, B:15:0x0047, B:8:0x0030] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0080, code lost:
    
        if (r4 != null) goto L55;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    final java.lang.String zzc() throws java.lang.Throwable {
        /*
            r9 = this;
            java.lang.String r0 = "gaClientId"
            java.lang.String r1 = "Failed to close client id reading stream"
            com.google.android.gms.analytics.zzr r2 = r9.zzq()
            android.content.Context r2 = r2.zza()
            java.lang.String r3 = "ClientId should be loaded from worker thread"
            com.google.android.gms.common.internal.Preconditions.checkNotMainThread(r3)
            r3 = 0
            java.io.FileInputStream r4 = r2.openFileInput(r0)     // Catch: java.lang.Throwable -> L63 java.io.IOException -> L65 java.io.FileNotFoundException -> L7f
            r5 = 36
            byte[] r6 = new byte[r5]     // Catch: java.io.IOException -> L61 java.lang.Throwable -> L72 java.io.FileNotFoundException -> L80
            r7 = 0
            int r5 = r4.read(r6, r7, r5)     // Catch: java.io.IOException -> L61 java.lang.Throwable -> L72 java.io.FileNotFoundException -> L80
            int r8 = r4.available()     // Catch: java.io.IOException -> L61 java.lang.Throwable -> L72 java.io.FileNotFoundException -> L80
            if (r8 <= 0) goto L36
            java.lang.String r5 = "clientId file seems corrupted, deleting it."
            r9.zzR(r5)     // Catch: java.io.IOException -> L61 java.lang.Throwable -> L72 java.io.FileNotFoundException -> L80
            r4.close()     // Catch: java.io.IOException -> L61 java.lang.Throwable -> L72 java.io.FileNotFoundException -> L80
            r2.deleteFile(r0)     // Catch: java.io.IOException -> L61 java.lang.Throwable -> L72 java.io.FileNotFoundException -> L80
            if (r4 == 0) goto L87
        L32:
            r4.close()     // Catch: java.io.IOException -> L83
            goto L87
        L36:
            r8 = 14
            if (r5 >= r8) goto L48
            java.lang.String r5 = "clientId file is empty, deleting it."
            r9.zzR(r5)     // Catch: java.io.IOException -> L61 java.lang.Throwable -> L72 java.io.FileNotFoundException -> L80
            r4.close()     // Catch: java.io.IOException -> L61 java.lang.Throwable -> L72 java.io.FileNotFoundException -> L80
            r2.deleteFile(r0)     // Catch: java.io.IOException -> L61 java.lang.Throwable -> L72 java.io.FileNotFoundException -> L80
            if (r4 == 0) goto L87
            goto L32
        L48:
            r4.close()     // Catch: java.io.IOException -> L61 java.lang.Throwable -> L72 java.io.FileNotFoundException -> L80
            java.lang.String r8 = new java.lang.String     // Catch: java.io.IOException -> L61 java.lang.Throwable -> L72 java.io.FileNotFoundException -> L80
            r8.<init>(r6, r7, r5)     // Catch: java.io.IOException -> L61 java.lang.Throwable -> L72 java.io.FileNotFoundException -> L80
            java.lang.String r5 = "Read client id from disk"
            r9.zzP(r5, r8)     // Catch: java.io.IOException -> L61 java.lang.Throwable -> L72 java.io.FileNotFoundException -> L80
            if (r4 == 0) goto L5f
            r4.close()     // Catch: java.io.IOException -> L5b
            goto L5f
        L5b:
            r0 = move-exception
            r9.zzK(r1, r0)
        L5f:
            r3 = r8
            goto L87
        L61:
            r5 = move-exception
            goto L67
        L63:
            r0 = move-exception
            goto L74
        L65:
            r5 = move-exception
            r4 = r3
        L67:
            java.lang.String r6 = "Error reading client id file, deleting it"
            r9.zzK(r6, r5)     // Catch: java.lang.Throwable -> L72
            r2.deleteFile(r0)     // Catch: java.lang.Throwable -> L72
            if (r4 == 0) goto L87
            goto L32
        L72:
            r0 = move-exception
            r3 = r4
        L74:
            if (r3 == 0) goto L7e
            r3.close()     // Catch: java.io.IOException -> L7a
            goto L7e
        L7a:
            r2 = move-exception
            r9.zzK(r1, r2)
        L7e:
            throw r0
        L7f:
            r4 = r3
        L80:
            if (r4 == 0) goto L87
            goto L32
        L83:
            r0 = move-exception
            r9.zzK(r1, r0)
        L87:
            if (r3 != 0) goto L8e
            java.lang.String r9 = r9.zzf()
            return r9
        L8e:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.gtm.zzcn.zzc():java.lang.String");
    }

    @Override // com.google.android.gms.internal.gtm.zzbs
    protected final void zzd() {
    }

    final String zze() {
        synchronized (this) {
            this.zza = null;
            this.zzb = zzq().zzg(new zzcm(this));
        }
        return zzb();
    }
}
