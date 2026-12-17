package com.google.android.gms.internal.vision;

/* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.0.2 */
/* JADX INFO: loaded from: classes7.dex */
final class zzjf {
    static String zzd(zzfh zzfhVar) {
        zzji zzjiVar = new zzji(zzfhVar);
        StringBuilder sb = new StringBuilder(zzjiVar.size());
        for (int i = 0; i < zzjiVar.size(); i++) {
            byte bZzao = zzjiVar.zzao(i);
            if (bZzao == 34) {
                sb.append("\\\"");
            } else if (bZzao == 39) {
                sb.append("\\'");
            } else if (bZzao != 92) {
                switch (bZzao) {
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
                        if (bZzao < 32 || bZzao > 126) {
                            sb.append('\\');
                            sb.append((char) (((bZzao >>> 6) & 3) + 48));
                            sb.append((char) (((bZzao >>> 3) & 7) + 48));
                            sb.append((char) ((bZzao & 7) + 48));
                        } else {
                            sb.append((char) bZzao);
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
