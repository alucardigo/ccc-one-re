package com.google.android.gms.internal.firebase_ml;

import com.cccis.framework.core.common.strings.MaskFormatter;
import kotlin.text.Typography;
import kotlinx.io.files.FileSystemKt;

/* JADX INFO: compiled from: com.google.firebase:firebase-ml-common@@22.1.1 */
/* JADX INFO: loaded from: classes7.dex */
enum zzhl {
    PLUS('+', "", ",", false, true),
    HASH('#', MaskFormatter.MaskEntities.DigitMask, ",", false, true),
    DOT('.', ".", ".", false, false),
    FORWARD_SLASH(Character.valueOf(FileSystemKt.UnixPathSeparator), "/", "/", false, false),
    SEMI_COLON(';', ";", ";", true, false),
    QUERY('?', "?", "&", true, false),
    AMP(Character.valueOf(Typography.amp), "&", "&", true, false),
    SIMPLE(null, "", ",", false, false);

    private final Character zzadr;
    private final String zzads;
    private final String zzadt;
    private final boolean zzadu;
    private final boolean zzadv;

    zzhl(Character ch, String str, String str2, boolean z, boolean z2) {
        this.zzadr = ch;
        this.zzads = (String) zzml.checkNotNull(str);
        this.zzadt = (String) zzml.checkNotNull(str2);
        this.zzadu = z;
        this.zzadv = z2;
        if (ch != null) {
            zzhm.zzadx.put(ch, this);
        }
    }

    final String zzgn() {
        return this.zzads;
    }

    final String zzgo() {
        return this.zzadt;
    }

    final boolean zzgp() {
        return this.zzadu;
    }

    final int zzgq() {
        return this.zzadr == null ? 0 : 1;
    }

    final String zzak(String str) {
        if (this.zzadv) {
            return zzjw.zzas(str);
        }
        return zzjw.zzaq(str);
    }

    final boolean zzgr() {
        return this.zzadv;
    }
}
