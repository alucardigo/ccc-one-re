package com.google.android.gms.internal.firebase_ml;

/* JADX INFO: compiled from: com.google.firebase:firebase-ml-common@@22.1.1 */
/* JADX INFO: loaded from: classes7.dex */
final class zzzs {
    static String zzh(zzvv zzvvVar) {
        zzzv zzzvVar = new zzzv(zzvvVar);
        StringBuilder sb = new StringBuilder(zzzvVar.size());
        for (int i = 0; i < zzzvVar.size(); i++) {
            byte bZzcw = zzzvVar.zzcw(i);
            if (bZzcw == 34) {
                sb.append("\\\"");
            } else if (bZzcw == 39) {
                sb.append("\\'");
            } else if (bZzcw != 92) {
                switch (bZzcw) {
                    case 7:
                        sb.append("\\a");
                        break;
                    case 8:
                        sb.append("\\b");
                        break;
                    case 9:
                        sb.append("\\t");
                        break;
                    case 10:
                        sb.append("\\n");
                        break;
                    case 11:
                        sb.append("\\v");
                        break;
                    case 12:
                        sb.append("\\f");
                        break;
                    case 13:
                        sb.append("\\r");
                        break;
                    default:
                        if (bZzcw < 32 || bZzcw > 126) {
                            sb.append('\\');
                            sb.append((char) (((bZzcw >>> 6) & 3) + 48));
                            sb.append((char) (((bZzcw >>> 3) & 7) + 48));
                            sb.append((char) ((bZzcw & 7) + 48));
                        } else {
                            sb.append((char) bZzcw);
                        }
                        break;
                }
            } else {
                sb.append("\\\\");
            }
        }
        return sb.toString();
    }
}
