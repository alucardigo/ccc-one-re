package com.google.android.gms.internal.firebase_ml;

import com.google.firebase.messaging.Constants;
import java.io.IOException;
import java.util.Collections;

/* JADX INFO: compiled from: com.google.firebase:firebase-ml-vision@@24.0.3 */
/* JADX INFO: loaded from: classes7.dex */
public final class zzgf extends zzhg {
    private final transient zzgd zzaav;

    private zzgf(zzhf zzhfVar, zzgd zzgdVar) {
        super(zzhfVar);
        this.zzaav = zzgdVar;
    }

    public final zzgd zzfj() {
        return this.zzaav;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0079  */
    /* JADX WARN: Code duplicated, block: B:50:0x00aa A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:51:0x00ac A[Catch: IOException -> 0x00b4, TryCatch #1 {IOException -> 0x00b4, blocks: (B:51:0x00ac, B:53:0x00b3, B:52:0x00b0, B:44:0x009a, B:46:0x00a0), top: B:69:0x002b }] */
    /* JADX WARN: Code duplicated, block: B:52:0x00b0 A[Catch: IOException -> 0x00b4, TryCatch #1 {IOException -> 0x00b4, blocks: (B:51:0x00ac, B:53:0x00b3, B:52:0x00b0, B:44:0x009a, B:46:0x00a0), top: B:69:0x002b }] */
    /* JADX WARN: Code duplicated, block: B:56:0x00b8 A[Catch: IOException -> 0x00bf, TRY_ENTER, TRY_LEAVE, TryCatch #5 {IOException -> 0x00bf, blocks: (B:3:0x0015, B:5:0x001b, B:7:0x0027, B:56:0x00b8), top: B:70:0x0015 }] */
    /* JADX WARN: Code duplicated, block: B:64:0x00d0  */
    /* JADX WARN: Multi-variable type inference failed */
    public static zzgf zza(zzhx zzhxVar, zzhd zzhdVar) throws Throwable {
        String strZzgt;
        zzgd zzgdVar;
        StringBuilder sbZzc;
        zzib zzibVarZza;
        zzgd zzgdVar2;
        zzhf zzhfVar = new zzhf(zzhdVar.getStatusCode(), zzhdVar.getStatusMessage(), zzhdVar.zzga());
        zzml.checkNotNull(zzhxVar);
        Object obj = null;
        strZzgh = null;
        String strZzgh = null;
        obj = null;
        obj = null;
        try {
            if (!zzhdVar.zzgg()) {
                String contentType = zzhdVar.getContentType();
                if (zzgz.zzb("application/json; charset=UTF-8", contentType)) {
                    try {
                        if (zzhdVar.getContent() != null) {
                            try {
                                zzibVarZza = zzhxVar.zza(zzhdVar.getContent());
                                try {
                                    zzih zzihVarZzhd = zzibVarZza.zzhd();
                                    if (zzihVarZzhd == null) {
                                        zzihVarZzhd = zzibVarZza.zzhc();
                                    }
                                    if (zzihVarZzhd != null) {
                                        zzibVarZza.zza(Collections.singleton(Constants.IPC_BUNDLE_KEY_SEND_ERROR));
                                        if (zzibVarZza.zzhd() == zzih.VALUE_STRING) {
                                            strZzgt = zzibVarZza.getText();
                                        } else if (zzibVarZza.zzhd() == zzih.START_OBJECT) {
                                            zzgd zzgdVar3 = (zzgd) zzibVarZza.zza(zzgd.class, null);
                                            try {
                                                strZzgt = zzgdVar3.zzgt();
                                                obj = zzgdVar3;
                                            } catch (IOException e) {
                                                zzgdVar2 = zzgdVar3;
                                                e = e;
                                                try {
                                                    zzne.zzb(e);
                                                    if (zzibVarZza == null) {
                                                        zzhdVar.ignore();
                                                        zzgdVar = zzgdVar2;
                                                    } else if (zzgdVar2 == null) {
                                                        zzibVarZza.close();
                                                        zzgdVar = zzgdVar2;
                                                    } else {
                                                        strZzgt = null;
                                                        obj = zzgdVar2;
                                                    }
                                                    sbZzc = zzhg.zzc(zzhdVar);
                                                    if (!zzms.zzbc(strZzgh)) {
                                                        sbZzc.append(zzjt.zzaig);
                                                        sbZzc.append(strZzgh);
                                                        zzhfVar.zzai(strZzgh);
                                                    }
                                                    zzhfVar.zzah(sbZzc.toString());
                                                    return new zzgf(zzhfVar, zzgdVar);
                                                } catch (Throwable th) {
                                                    th = th;
                                                    if (zzibVarZza != null) {
                                                        zzhdVar.ignore();
                                                    } else if (zzgdVar2 == null) {
                                                        zzibVarZza.close();
                                                    }
                                                    throw th;
                                                }
                                            } catch (Throwable th2) {
                                                zzgdVar2 = zzgdVar3;
                                                th = th2;
                                                if (zzibVarZza != null) {
                                                    zzhdVar.ignore();
                                                } else if (zzgdVar2 == null) {
                                                    zzibVarZza.close();
                                                }
                                                throw th;
                                            }
                                        } else {
                                            strZzgt = null;
                                        }
                                    } else {
                                        strZzgt = null;
                                    }
                                    try {
                                        if (zzibVarZza == null) {
                                            zzhdVar.ignore();
                                        } else {
                                            if (obj == null) {
                                                zzibVarZza.close();
                                            }
                                            zzgdVar = obj;
                                            strZzgh = strZzgt;
                                        }
                                    } catch (IOException e2) {
                                        e = e2;
                                        obj = obj;
                                        zzne.zzb(e);
                                    }
                                } catch (IOException e3) {
                                    e = e3;
                                    zzgdVar2 = null;
                                } catch (Throwable th3) {
                                    th = th3;
                                    zzgdVar2 = null;
                                }
                            } catch (IOException e4) {
                                e = e4;
                                zzibVarZza = null;
                                zzgdVar2 = null;
                            } catch (Throwable th4) {
                                th = th4;
                                zzibVarZza = null;
                                zzgdVar2 = null;
                            }
                            zzgdVar = obj;
                            strZzgh = strZzgt;
                        } else {
                            zzgdVar = 0;
                            strZzgh = zzhdVar.zzgh();
                        }
                    } catch (IOException e5) {
                        e = e5;
                        strZzgt = null;
                        obj = contentType;
                    }
                } else {
                    zzgdVar = 0;
                    strZzgh = zzhdVar.zzgh();
                }
            } else {
                zzgdVar = 0;
                strZzgh = zzhdVar.zzgh();
            }
        } catch (IOException e6) {
            e = e6;
            strZzgt = null;
        }
        sbZzc = zzhg.zzc(zzhdVar);
        if (!zzms.zzbc(strZzgh)) {
            sbZzc.append(zzjt.zzaig);
            sbZzc.append(strZzgh);
            zzhfVar.zzai(strZzgh);
        }
        zzhfVar.zzah(sbZzc.toString());
        return new zzgf(zzhfVar, zzgdVar);
    }
}
