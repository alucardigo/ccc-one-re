package com.google.android.gms.internal.firebase_ml;

import androidx.compose.ui.autofill.AutofillUtils_androidKt;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.cccis.framework.camera.ui.ZoomControlKt;
import java.io.IOException;
import java.io.InputStream;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: com.google.firebase:firebase-ml-common@@22.1.1 */
/* JADX INFO: loaded from: classes7.dex */
public final class zzhc {
    private zzjm zzaas;
    private String zzaax;
    private final zzhh zzabf;
    private zzgw zzabw;
    private zzgy zzacj;
    private zzgt zzacq;
    private zzgu zzacr;
    private zzhi zzacu;
    private zzgx zzack = new zzgx();
    private zzgx zzacl = new zzgx();
    private int zzacm = 10;
    private int zzacn = 16384;
    private boolean zzaco = true;
    private boolean zzacp = true;
    private int zzacs = AccessibilityNodeInfoCompat.EXTRA_DATA_TEXT_CHARACTER_LOCATION_ARG_MAX_LENGTH;
    private int zzact = AccessibilityNodeInfoCompat.EXTRA_DATA_TEXT_CHARACTER_LOCATION_ARG_MAX_LENGTH;
    private boolean zzacv = true;
    private boolean zzacw = true;

    @Deprecated
    private boolean zzacx = false;
    private zzjo zzacy = zzjo.zzaif;

    zzhc(zzhh zzhhVar, String str) {
        this.zzabf = zzhhVar;
        zzaf(null);
    }

    public final zzhh zzfv() {
        return this.zzabf;
    }

    public final String getRequestMethod() {
        return this.zzaax;
    }

    public final zzhc zzaf(String str) {
        zzml.checkArgument(str == null || zzgz.zzae(str));
        this.zzaax = str;
        return this;
    }

    public final zzgu zzfw() {
        return this.zzacr;
    }

    public final zzhc zza(zzgu zzguVar) {
        this.zzacr = (zzgu) zzml.checkNotNull(zzguVar);
        return this;
    }

    public final zzgt zzfx() {
        return this.zzacq;
    }

    public final zzhc zza(zzgt zzgtVar) {
        this.zzacq = zzgtVar;
        return this;
    }

    public final zzhc zza(zzgw zzgwVar) {
        this.zzabw = zzgwVar;
        return this;
    }

    public final int zzfy() {
        return this.zzacn;
    }

    public final boolean zzfz() {
        return this.zzaco;
    }

    public final zzhc zzad(int i) {
        zzml.checkArgument(true);
        this.zzacs = AutofillUtils_androidKt.MAX_AUTOFILL_TEXT_LENGTH;
        return this;
    }

    public final zzhc zzae(int i) {
        zzml.checkArgument(true);
        this.zzact = ZoomControlKt.ROTATED_DRAWABLE_MAX_LEVEL;
        return this;
    }

    public final zzgx zzga() {
        return this.zzack;
    }

    public final zzgx zzgb() {
        return this.zzacl;
    }

    public final zzhc zza(zzgy zzgyVar) {
        this.zzacj = zzgyVar;
        return this;
    }

    public final zzhi zzgc() {
        return this.zzacu;
    }

    public final zzhc zza(zzhi zzhiVar) {
        this.zzacu = zzhiVar;
        return this;
    }

    public final zzhc zza(zzjm zzjmVar) {
        this.zzaas = zzjmVar;
        return this;
    }

    public final zzjm zzgd() {
        return this.zzaas;
    }

    public final boolean zzge() {
        return this.zzacw;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x027a A[Catch: all -> 0x02a5, TRY_LEAVE, TryCatch #0 {all -> 0x02a5, blocks: (B:83:0x0219, B:85:0x021f, B:89:0x0233, B:92:0x0239, B:94:0x024b, B:96:0x0255, B:98:0x0277, B:100:0x027a), top: B:128:0x0219 }] */
    /* JADX WARN: Code duplicated, block: B:102:0x027e  */
    /* JADX WARN: Code duplicated, block: B:107:0x0288  */
    /* JADX WARN: Code duplicated, block: B:119:0x02a2 A[LOOP:0: B:7:0x0019->B:119:0x02a2, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:134:0x0284 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:29:0x0093  */
    /* JADX WARN: Code duplicated, block: B:30:0x0099  */
    /* JADX WARN: Code duplicated, block: B:33:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:36:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:38:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:41:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:42:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:44:0x0101  */
    /* JADX WARN: Code duplicated, block: B:46:0x0107  */
    /* JADX WARN: Code duplicated, block: B:48:0x0115  */
    /* JADX WARN: Code duplicated, block: B:49:0x011a  */
    /* JADX WARN: Code duplicated, block: B:52:0x0129  */
    /* JADX WARN: Code duplicated, block: B:53:0x014b  */
    /* JADX WARN: Code duplicated, block: B:56:0x0151  */
    /* JADX WARN: Code duplicated, block: B:58:0x015d  */
    /* JADX WARN: Code duplicated, block: B:59:0x0162  */
    /* JADX WARN: Code duplicated, block: B:62:0x0171  */
    /* JADX WARN: Code duplicated, block: B:65:0x0196  */
    /* JADX WARN: Code duplicated, block: B:66:0x01b2  */
    /* JADX WARN: Code duplicated, block: B:68:0x01ba  */
    /* JADX WARN: Code duplicated, block: B:70:0x01cc  */
    /* JADX WARN: Code duplicated, block: B:72:0x01d4  */
    /* JADX WARN: Code duplicated, block: B:74:0x01e3  */
    /* JADX WARN: Code duplicated, block: B:76:0x01f6  */
    /* JADX WARN: Code duplicated, block: B:79:0x0206  */
    /* JADX WARN: Code duplicated, block: B:80:0x0208  */
    /* JADX WARN: Code duplicated, block: B:85:0x021f A[Catch: all -> 0x02a5, TryCatch #0 {all -> 0x02a5, blocks: (B:83:0x0219, B:85:0x021f, B:89:0x0233, B:92:0x0239, B:94:0x024b, B:96:0x0255, B:98:0x0277, B:100:0x027a), top: B:128:0x0219 }] */
    /* JADX WARN: Code duplicated, block: B:87:0x022f  */
    /* JADX WARN: Code duplicated, block: B:89:0x0233 A[Catch: all -> 0x02a5, TryCatch #0 {all -> 0x02a5, blocks: (B:83:0x0219, B:85:0x021f, B:89:0x0233, B:92:0x0239, B:94:0x024b, B:96:0x0255, B:98:0x0277, B:100:0x027a), top: B:128:0x0219 }] */
    /* JADX WARN: Code duplicated, block: B:90:0x0236  */
    /* JADX WARN: Code duplicated, block: B:91:0x0237 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:92:0x0239 A[Catch: all -> 0x02a5, TryCatch #0 {all -> 0x02a5, blocks: (B:83:0x0219, B:85:0x021f, B:89:0x0233, B:92:0x0239, B:94:0x024b, B:96:0x0255, B:98:0x0277, B:100:0x027a), top: B:128:0x0219 }] */
    /* JADX WARN: Code duplicated, block: B:94:0x024b A[Catch: all -> 0x02a5, TryCatch #0 {all -> 0x02a5, blocks: (B:83:0x0219, B:85:0x021f, B:89:0x0233, B:92:0x0239, B:94:0x024b, B:96:0x0255, B:98:0x0277, B:100:0x027a), top: B:128:0x0219 }] */
    /* JADX WARN: Code duplicated, block: B:95:0x0254  */
    /* JADX WARN: Code duplicated, block: B:97:0x0275  */
    public final zzhd zzgf() throws IOException {
        StringBuilder sb;
        StringBuilder sb2;
        String userAgent;
        zzgx zzgxVar;
        zzgt zzgtVar;
        int i;
        boolean z;
        zzjq zzjqVar;
        boolean z2;
        zzhj zzhjVarZzgm;
        boolean z3;
        int i2;
        zzhi zzhiVar;
        int statusCode;
        String location;
        boolean z4;
        String str;
        String type;
        zzjq zzjkVar;
        zzgw zzgwVar;
        String str2;
        zzjq zzjqVar2;
        long jZzb;
        String strValueOf;
        String str3;
        String strValueOf2;
        String str4;
        zzml.checkArgument(this.zzacm >= 0);
        int i3 = this.zzacm;
        zzml.checkNotNull(this.zzaax);
        zzml.checkNotNull(this.zzacr);
        zzhd zzhdVar = null;
        while (true) {
            if (zzhdVar != null) {
                zzhdVar.ignore();
            }
            zzgy zzgyVar = this.zzacj;
            if (zzgyVar != null) {
                zzgyVar.zzb(this);
            }
            String strZzft = this.zzacr.zzft();
            zzhk zzhkVarZzc = this.zzabf.zzc(this.zzaax, strZzft);
            Logger logger = zzhh.zzadf;
            boolean z5 = this.zzaco && logger.isLoggable(Level.CONFIG);
            String str5 = "GET";
            try {
                try {
                    if (z5) {
                        sb = new StringBuilder();
                        sb.append("-------------- REQUEST  --------------");
                        sb.append(zzjt.zzaig);
                        sb.append(this.zzaax);
                        sb.append(' ');
                        sb.append(strZzft);
                        sb.append(zzjt.zzaig);
                        if (this.zzacp) {
                            sb2 = new StringBuilder("curl -v --compressed");
                            if (!this.zzaax.equals("GET")) {
                                sb2.append(" -X ");
                                sb2.append(this.zzaax);
                            }
                        }
                        userAgent = this.zzack.getUserAgent();
                        zzgxVar = this.zzack;
                        if (userAgent == null) {
                            zzgxVar.zzad("Google-HTTP-Java-Client/1.26.0-SNAPSHOT (gzip)");
                        } else {
                            StringBuilder sb3 = new StringBuilder(String.valueOf(userAgent).length() + 47);
                            sb3.append(userAgent);
                            sb3.append(" Google-HTTP-Java-Client/1.26.0-SNAPSHOT (gzip)");
                            zzgxVar.zzad(sb3.toString());
                        }
                        zzgx.zza(this.zzack, sb, sb2, logger, zzhkVarZzc);
                        this.zzack.zzad(userAgent);
                        zzgtVar = this.zzacq;
                        if (zzgtVar != null) {
                            zzgtVar.zzfr();
                        }
                        if (zzgtVar != null) {
                            i = i3;
                            z = z5;
                            str5 = "GET";
                        } else {
                            type = this.zzacq.getType();
                            if (z5) {
                                zzjkVar = zzgtVar;
                                zzjkVar = new zzjk(zzgtVar, zzhh.zzadf, Level.CONFIG, this.zzacn);
                            }
                            zzjkVar = zzgtVar;
                            zzgwVar = this.zzabw;
                            if (zzgwVar == null) {
                                jZzb = this.zzacq.getLength();
                                str2 = null;
                            } else {
                                String name = zzgwVar.getName();
                                zzgv zzgvVar = new zzgv(zzjkVar, this.zzabw);
                                str2 = name;
                                zzjqVar2 = zzgvVar;
                                jZzb = zzjh.zzb(zzgvVar);
                            }
                            if (z5) {
                                i = i3;
                                if (type != null) {
                                    strValueOf2 = String.valueOf(type);
                                    z = z5;
                                    if (strValueOf2.length() != 0) {
                                        zzjqVar2 = zzjkVar;
                                        str4 = "Content-Type: ".concat(strValueOf2);
                                    } else {
                                        zzjqVar2 = zzjkVar;
                                        str4 = new String("Content-Type: ");
                                    }
                                    sb.append(str4);
                                    sb.append(zzjt.zzaig);
                                    if (sb2 != null) {
                                        StringBuilder sb4 = new StringBuilder(String.valueOf(str4).length() + 6);
                                        sb4.append(" -H '");
                                        sb4.append(str4);
                                        sb4.append("'");
                                        sb2.append(sb4.toString());
                                    }
                                    if (str2 != null) {
                                        strValueOf = String.valueOf(str2);
                                        if (strValueOf.length() != 0) {
                                            str3 = "Content-Encoding: ".concat(strValueOf);
                                        } else {
                                            str3 = new String("Content-Encoding: ");
                                        }
                                        sb.append(str3);
                                        sb.append(zzjt.zzaig);
                                        if (sb2 != null) {
                                            StringBuilder sb5 = new StringBuilder(String.valueOf(str3).length() + 6);
                                            sb5.append(" -H '");
                                            sb5.append(str3);
                                            sb5.append("'");
                                            sb2.append(sb5.toString());
                                        }
                                    }
                                    if (jZzb >= 0) {
                                        StringBuilder sb6 = new StringBuilder(36);
                                        sb6.append("Content-Length: ");
                                        sb6.append(jZzb);
                                        sb.append(sb6.toString());
                                        sb.append(zzjt.zzaig);
                                    }
                                } else {
                                    zzjqVar2 = zzjkVar;
                                    z = z5;
                                }
                                if (str2 != null) {
                                    strValueOf = String.valueOf(str2);
                                    if (strValueOf.length() != 0) {
                                        str3 = "Content-Encoding: ".concat(strValueOf);
                                    } else {
                                        str3 = new String("Content-Encoding: ");
                                    }
                                    sb.append(str3);
                                    sb.append(zzjt.zzaig);
                                    if (sb2 != null) {
                                        StringBuilder sb7 = new StringBuilder(String.valueOf(str3).length() + 6);
                                        sb7.append(" -H '");
                                        sb7.append(str3);
                                        sb7.append("'");
                                        sb2.append(sb7.toString());
                                    }
                                }
                                if (jZzb >= 0) {
                                    StringBuilder sb8 = new StringBuilder(36);
                                    sb8.append("Content-Length: ");
                                    sb8.append(jZzb);
                                    sb.append(sb8.toString());
                                    sb.append(zzjt.zzaig);
                                }
                            } else {
                                i = i3;
                                z = z5;
                                str5 = "GET";
                            }
                            if (sb2 != null) {
                                zzjqVar2 = zzjkVar;
                                sb2.append(" -d '@-'");
                            }
                            zzjqVar2 = zzjkVar;
                            zzhkVarZzc.setContentType(type);
                            zzhkVarZzc.setContentEncoding(str2);
                            zzhkVarZzc.setContentLength(jZzb);
                            zzhkVarZzc.zza(zzjqVar2);
                            zzjqVar = zzjqVar2;
                        }
                        if (z) {
                            zzjqVar = zzgtVar;
                            logger.logp(Level.CONFIG, "com.google.api.client.http.HttpRequest", "execute", sb.toString());
                            if (sb2 != null) {
                                sb2.append(" -- '");
                                sb2.append(strZzft.replaceAll("'", "'\"'\"'"));
                                sb2.append("'");
                                if (zzjqVar != null) {
                                    sb2.append(" << $$$");
                                }
                                logger.logp(Level.CONFIG, "com.google.api.client.http.HttpRequest", "execute", sb2.toString());
                            }
                        }
                        if (i > 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        zzhkVarZzc.zza(this.zzacs, this.zzact);
                        zzhjVarZzgm = zzhkVarZzc.zzgm();
                        zzhdVar = new zzhd(this, zzhjVarZzgm);
                        if (zzhdVar.zzgg()) {
                            z3 = false;
                        } else {
                            statusCode = zzhdVar.getStatusCode();
                            location = zzhdVar.zzga().getLocation();
                            if (!this.zzacv) {
                                z4 = false;
                            } else if (statusCode != 307) {
                                switch (statusCode) {
                                    case 301:
                                    case 302:
                                    case 303:
                                        if (location != null) {
                                            z4 = false;
                                        } else {
                                            zza(new zzgu(this.zzacr.zzt(location)));
                                            if (statusCode == 303) {
                                                zzaf(str5);
                                                str = null;
                                                this.zzacq = null;
                                            } else {
                                                str = null;
                                            }
                                            this.zzack.zzx(str);
                                            this.zzack.zzz(str);
                                            this.zzack.zzaa(str);
                                            this.zzack.zzy(str);
                                            this.zzack.zzab(str);
                                            this.zzack.zzac(str);
                                            z4 = true;
                                        }
                                        break;
                                    default:
                                        z4 = false;
                                        break;
                                }
                            } else if (location != null) {
                                zza(new zzgu(this.zzacr.zzt(location)));
                                if (statusCode == 303) {
                                    zzaf(str5);
                                    str = null;
                                    this.zzacq = null;
                                } else {
                                    str = null;
                                }
                                this.zzack.zzx(str);
                                this.zzack.zzz(str);
                                this.zzack.zzaa(str);
                                this.zzack.zzy(str);
                                this.zzack.zzab(str);
                                this.zzack.zzac(str);
                                z4 = true;
                            } else {
                                z4 = false;
                            }
                            z3 = z2 & z4;
                            if (z3) {
                                zzhdVar.ignore();
                            }
                        }
                        i2 = i - 1;
                        if (!z3) {
                            zzhiVar = this.zzacu;
                            if (zzhiVar != null) {
                                zzhiVar.zzb(zzhdVar);
                            }
                            if (this.zzacw || zzhdVar.zzgg()) {
                                return zzhdVar;
                            }
                            try {
                                throw new zzhg(zzhdVar);
                            } catch (Throwable th) {
                                zzhdVar.disconnect();
                                throw th;
                            }
                        }
                        i3 = i2;
                    } else {
                        sb = null;
                    }
                    if (zzhdVar.zzgg()) {
                        statusCode = zzhdVar.getStatusCode();
                        location = zzhdVar.zzga().getLocation();
                        if (!this.zzacv) {
                            z4 = false;
                        } else if (statusCode != 307) {
                            switch (statusCode) {
                                case 301:
                                case 302:
                                case 303:
                                    if (location != null) {
                                        z4 = false;
                                    } else {
                                        zza(new zzgu(this.zzacr.zzt(location)));
                                        if (statusCode == 303) {
                                            zzaf(str5);
                                            str = null;
                                            this.zzacq = null;
                                        } else {
                                            str = null;
                                        }
                                        this.zzack.zzx(str);
                                        this.zzack.zzz(str);
                                        this.zzack.zzaa(str);
                                        this.zzack.zzy(str);
                                        this.zzack.zzab(str);
                                        this.zzack.zzac(str);
                                        z4 = true;
                                    }
                                    break;
                                default:
                                    z4 = false;
                                    break;
                            }
                        } else if (location != null) {
                            zza(new zzgu(this.zzacr.zzt(location)));
                            if (statusCode == 303) {
                                zzaf(str5);
                                str = null;
                                this.zzacq = null;
                            } else {
                                str = null;
                            }
                            this.zzack.zzx(str);
                            this.zzack.zzz(str);
                            this.zzack.zzaa(str);
                            this.zzack.zzy(str);
                            this.zzack.zzab(str);
                            this.zzack.zzac(str);
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        z3 = z2 & z4;
                        if (z3) {
                            zzhdVar.ignore();
                        }
                    } else {
                        z3 = false;
                    }
                    i2 = i - 1;
                    if (!z3) {
                        zzhiVar = this.zzacu;
                        if (zzhiVar != null) {
                            zzhiVar.zzb(zzhdVar);
                        }
                        if (this.zzacw) {
                        }
                        return zzhdVar;
                    }
                    i3 = i2;
                } catch (Throwable th2) {
                    zzhdVar.disconnect();
                    throw th2;
                }
                zzhdVar = new zzhd(this, zzhjVarZzgm);
            } catch (Throwable th3) {
                InputStream content = zzhjVarZzgm.getContent();
                if (content != null) {
                    content.close();
                }
                throw th3;
            }
            sb2 = null;
            userAgent = this.zzack.getUserAgent();
            zzgxVar = this.zzack;
            if (userAgent == null) {
                zzgxVar.zzad("Google-HTTP-Java-Client/1.26.0-SNAPSHOT (gzip)");
            } else {
                StringBuilder sb9 = new StringBuilder(String.valueOf(userAgent).length() + 47);
                sb9.append(userAgent);
                sb9.append(" Google-HTTP-Java-Client/1.26.0-SNAPSHOT (gzip)");
                zzgxVar.zzad(sb9.toString());
            }
            zzgx.zza(this.zzack, sb, sb2, logger, zzhkVarZzc);
            this.zzack.zzad(userAgent);
            zzgtVar = this.zzacq;
            if (zzgtVar != null) {
                zzgtVar.zzfr();
            }
            if (zzgtVar != null) {
                i = i3;
                z = z5;
                str5 = "GET";
            } else {
                type = this.zzacq.getType();
                if (z5) {
                    zzjkVar = zzgtVar;
                    zzjkVar = new zzjk(zzgtVar, zzhh.zzadf, Level.CONFIG, this.zzacn);
                }
                zzjkVar = zzgtVar;
                zzgwVar = this.zzabw;
                if (zzgwVar == null) {
                    jZzb = this.zzacq.getLength();
                    str2 = null;
                } else {
                    String name2 = zzgwVar.getName();
                    zzgv zzgvVar2 = new zzgv(zzjkVar, this.zzabw);
                    str2 = name2;
                    zzjqVar2 = zzgvVar2;
                    jZzb = zzjh.zzb(zzgvVar2);
                }
                if (z5) {
                    i = i3;
                    if (type != null) {
                        strValueOf2 = String.valueOf(type);
                        z = z5;
                        if (strValueOf2.length() != 0) {
                            zzjqVar2 = zzjkVar;
                            str4 = "Content-Type: ".concat(strValueOf2);
                        } else {
                            zzjqVar2 = zzjkVar;
                            str4 = new String("Content-Type: ");
                        }
                        sb.append(str4);
                        sb.append(zzjt.zzaig);
                        if (sb2 != null) {
                            StringBuilder sb10 = new StringBuilder(String.valueOf(str4).length() + 6);
                            sb10.append(" -H '");
                            sb10.append(str4);
                            sb10.append("'");
                            sb2.append(sb10.toString());
                        }
                        if (str2 != null) {
                            strValueOf = String.valueOf(str2);
                            if (strValueOf.length() != 0) {
                                str3 = "Content-Encoding: ".concat(strValueOf);
                            } else {
                                str3 = new String("Content-Encoding: ");
                            }
                            sb.append(str3);
                            sb.append(zzjt.zzaig);
                            if (sb2 != null) {
                                StringBuilder sb11 = new StringBuilder(String.valueOf(str3).length() + 6);
                                sb11.append(" -H '");
                                sb11.append(str3);
                                sb11.append("'");
                                sb2.append(sb11.toString());
                            }
                        }
                        if (jZzb >= 0) {
                            StringBuilder sb12 = new StringBuilder(36);
                            sb12.append("Content-Length: ");
                            sb12.append(jZzb);
                            sb.append(sb12.toString());
                            sb.append(zzjt.zzaig);
                        }
                    } else {
                        zzjqVar2 = zzjkVar;
                        z = z5;
                    }
                    if (str2 != null) {
                        strValueOf = String.valueOf(str2);
                        if (strValueOf.length() != 0) {
                            str3 = "Content-Encoding: ".concat(strValueOf);
                        } else {
                            str3 = new String("Content-Encoding: ");
                        }
                        sb.append(str3);
                        sb.append(zzjt.zzaig);
                        if (sb2 != null) {
                            StringBuilder sb13 = new StringBuilder(String.valueOf(str3).length() + 6);
                            sb13.append(" -H '");
                            sb13.append(str3);
                            sb13.append("'");
                            sb2.append(sb13.toString());
                        }
                    }
                    if (jZzb >= 0) {
                        StringBuilder sb14 = new StringBuilder(36);
                        sb14.append("Content-Length: ");
                        sb14.append(jZzb);
                        sb.append(sb14.toString());
                        sb.append(zzjt.zzaig);
                    }
                } else {
                    i = i3;
                    z = z5;
                    str5 = "GET";
                }
                if (sb2 != null) {
                    zzjqVar2 = zzjkVar;
                    sb2.append(" -d '@-'");
                }
                zzjqVar2 = zzjkVar;
                zzhkVarZzc.setContentType(type);
                zzhkVarZzc.setContentEncoding(str2);
                zzhkVarZzc.setContentLength(jZzb);
                zzhkVarZzc.zza(zzjqVar2);
                zzjqVar = zzjqVar2;
            }
            if (z) {
                zzjqVar = zzgtVar;
                logger.logp(Level.CONFIG, "com.google.api.client.http.HttpRequest", "execute", sb.toString());
                if (sb2 != null) {
                    sb2.append(" -- '");
                    sb2.append(strZzft.replaceAll("'", "'\"'\"'"));
                    sb2.append("'");
                    if (zzjqVar != null) {
                        sb2.append(" << $$$");
                    }
                    logger.logp(Level.CONFIG, "com.google.api.client.http.HttpRequest", "execute", sb2.toString());
                }
            }
            if (i > 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            zzhkVarZzc.zza(this.zzacs, this.zzact);
            zzhjVarZzgm = zzhkVarZzc.zzgm();
        }
    }
}
