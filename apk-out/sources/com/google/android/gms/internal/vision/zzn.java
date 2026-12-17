package com.google.android.gms.internal.vision;

import android.content.Context;
import android.content.Intent;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.dynamite.DynamiteModule;

/* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.0.2 */
/* JADX INFO: loaded from: classes7.dex */
public abstract class zzn<T> {
    private static String PREFIX = "com.google.android.gms.vision.dynamite";
    private final String tag;
    private final String zzdf;
    private final String zzdg;
    private final boolean zzdh;
    private T zzdk;
    private final Context zze;
    private final Object lock = new Object();
    private boolean zzdi = false;
    private boolean zzdj = false;

    public zzn(Context context, String str, String str2) {
        boolean z = false;
        this.zze = context;
        this.tag = str;
        String str3 = PREFIX;
        StringBuilder sb = new StringBuilder(String.valueOf(str3).length() + 1 + String.valueOf(str2).length());
        sb.append(str3);
        sb.append(".");
        sb.append(str2);
        this.zzdf = sb.toString();
        this.zzdg = str2;
        if (context != null) {
            zzbe.maybeInit(context);
            zzdg zzdgVarZza = zzdg.zza("barcode", Boolean.valueOf(zzkv.zzjp()), "face", Boolean.TRUE, "ica", Boolean.valueOf(zzkv.zzjq()), "ocr", Boolean.TRUE);
            if (zzdgVarZza.containsKey(str2) && ((Boolean) zzdgVarZza.get(str2)).booleanValue()) {
                z = true;
            }
        }
        this.zzdh = z;
    }

    protected abstract T zza(DynamiteModule dynamiteModule, Context context) throws RemoteException, DynamiteModule.LoadingException;

    protected abstract void zzn() throws RemoteException;

    public final boolean isOperational() {
        return zzp() != null;
    }

    public final void zzo() {
        synchronized (this.lock) {
            if (this.zzdk == null) {
                return;
            }
            try {
                zzn();
            } catch (RemoteException e) {
                Log.e(this.tag, "Could not finalize native handle", e);
            }
        }
    }

    protected final T zzp() {
        DynamiteModule dynamiteModuleZza;
        synchronized (this.lock) {
            T t = this.zzdk;
            if (t != null) {
                return t;
            }
            try {
                dynamiteModuleZza = DynamiteModule.load(this.zze, DynamiteModule.PREFER_HIGHEST_OR_REMOTE_VERSION, this.zzdf);
            } catch (DynamiteModule.LoadingException unused) {
                Log.d(this.tag, "Cannot load feature, fall back to load dynamite module.");
                dynamiteModuleZza = zzr.zza(this.zze, this.zzdg, this.zzdh);
                if (dynamiteModuleZza == null && this.zzdh && !this.zzdi) {
                    String str = this.tag;
                    String strValueOf = String.valueOf(this.zzdg);
                    Log.d(str, strValueOf.length() != 0 ? "Broadcasting download intent for dependency ".concat(strValueOf) : new String("Broadcasting download intent for dependency "));
                    String str2 = this.zzdg;
                    Intent intent = new Intent();
                    intent.setClassName("com.google.android.gms", "com.google.android.gms.vision.DependencyBroadcastReceiverProxy");
                    intent.putExtra("com.google.android.gms.vision.DEPENDENCIES", str2);
                    intent.setAction("com.google.android.gms.vision.DEPENDENCY");
                    this.zze.sendBroadcast(intent);
                    this.zzdi = true;
                }
            }
            if (dynamiteModuleZza != null) {
                try {
                    this.zzdk = zza(dynamiteModuleZza, this.zze);
                } catch (RemoteException | DynamiteModule.LoadingException e) {
                    Log.e(this.tag, "Error creating remote native handle", e);
                }
            }
            boolean z = this.zzdj;
            if (!z && this.zzdk == null) {
                Log.w(this.tag, "Native handle not yet available. Reverting to no-op handle.");
                this.zzdj = true;
            } else if (z && this.zzdk != null) {
                Log.w(this.tag, "Native handle is now available.");
            }
            return this.zzdk;
        }
    }
}
