package com.google.firebase.ml.common.internal.modeldownload;

import com.google.android.gms.common.internal.GmsLogger;
import com.google.android.gms.common.internal.Preconditions;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* JADX INFO: compiled from: com.google.firebase:firebase-ml-common@@22.1.1 */
/* JADX INFO: loaded from: classes8.dex */
public final class zzah {
    private static final GmsLogger zzbin = new GmsLogger("RemoteModelUtils", "");
    private final zzp zzbmr;

    zzah(zzp zzpVar) {
        Preconditions.checkNotNull(zzpVar);
        this.zzbmr = zzpVar;
    }

    /* JADX WARN: Code duplicated, block: B:37:0x007c  */
    /* JADX WARN: Not initialized variable reg: 3, insn: 0x0079: MOVE (r1 I:??[OBJECT, ARRAY]) = (r3 I:??[OBJECT, ARRAY]), block:B:35:0x0079 */
    private static String zzh(File file) throws Throwable {
        FileInputStream fileInputStream;
        FileInputStream fileInputStream2;
        int i;
        FileInputStream fileInputStream3 = null;
        try {
            try {
                MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
                fileInputStream = new FileInputStream(file);
                try {
                    byte[] bArr = new byte[1024];
                    while (true) {
                        int i2 = fileInputStream.read(bArr);
                        if (i2 == -1) {
                            break;
                        }
                        messageDigest.update(bArr, 0, i2);
                    }
                    byte[] bArrDigest = messageDigest.digest();
                    StringBuilder sb = new StringBuilder();
                    for (byte b : bArrDigest) {
                        String hexString = Integer.toHexString(b & 255);
                        if (hexString.length() == 1) {
                            sb.append('0');
                        }
                        sb.append(hexString);
                    }
                    String string = sb.toString();
                    fileInputStream.close();
                    return string;
                } catch (FileNotFoundException unused) {
                    zzbin.e("RemoteModelUtils", "Temp file is not found");
                    if (fileInputStream != null) {
                        fileInputStream.close();
                    }
                    return null;
                } catch (IOException unused2) {
                    zzbin.e("RemoteModelUtils", "Cannot read the temp file for SHA-256 check");
                    if (fileInputStream != null) {
                        fileInputStream.close();
                    }
                    return null;
                } catch (NoSuchAlgorithmException unused3) {
                    zzbin.e("RemoteModelUtils", "Do not have SHA-256 algorithm");
                    if (fileInputStream != null) {
                        fileInputStream.close();
                    }
                    return null;
                }
            } catch (Throwable th) {
                th = th;
                fileInputStream3 = fileInputStream2;
                if (fileInputStream3 != null) {
                    fileInputStream3.close();
                }
                throw th;
            }
        } catch (FileNotFoundException unused4) {
            fileInputStream = null;
        } catch (IOException unused5) {
            fileInputStream = null;
        } catch (NoSuchAlgorithmException unused6) {
            fileInputStream = null;
        } catch (Throwable th2) {
            th = th2;
            if (fileInputStream3 != null) {
                fileInputStream3.close();
            }
            throw th;
        }
    }

    static boolean zza(File file, String str) throws Throwable {
        String strZzh;
        try {
            strZzh = zzh(file);
        } catch (IOException unused) {
            GmsLogger gmsLogger = zzbin;
            String strValueOf = String.valueOf(file.getAbsolutePath());
            gmsLogger.d("RemoteModelUtils", strValueOf.length() != 0 ? "Failed to close the tmp FileInputStream: ".concat(strValueOf) : new String("Failed to close the tmp FileInputStream: "));
            strZzh = "";
        }
        GmsLogger gmsLogger2 = zzbin;
        String strValueOf2 = String.valueOf(strZzh);
        gmsLogger2.d("RemoteModelUtils", strValueOf2.length() != 0 ? "Calculated hash value is: ".concat(strValueOf2) : new String("Calculated hash value is: "));
        return str.equals(strZzh);
    }

    final zzs zzb(File file, zzw zzwVar) {
        return this.zzbmr.zza(file, zzwVar);
    }
}
