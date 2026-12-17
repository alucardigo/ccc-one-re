package com.google.android.gms.internal.firebase_ml;

/* JADX INFO: compiled from: com.google.firebase:firebase-ml-common@@22.1.1 */
/* JADX INFO: loaded from: classes7.dex */
abstract class zzmr extends zzlr<String> {
    private int limit;
    private final zzlw zzakc;
    final CharSequence zzaki;
    private int offset = 0;
    private final boolean zzakd = false;

    protected zzmr(zzmm zzmmVar, CharSequence charSequence) {
        this.zzakc = zzmmVar.zzakc;
        this.limit = zzmmVar.limit;
        this.zzaki = charSequence;
    }

    abstract int zzan(int i);

    abstract int zzao(int i);

    @Override // com.google.android.gms.internal.firebase_ml.zzlr
    protected final /* synthetic */ String zzjc() {
        int i = this.offset;
        while (true) {
            int i2 = this.offset;
            if (i2 != -1) {
                int iZzan = zzan(i2);
                if (iZzan == -1) {
                    iZzan = this.zzaki.length();
                    this.offset = -1;
                } else {
                    this.offset = zzao(iZzan);
                }
                int i3 = this.offset;
                if (i3 == i) {
                    int i4 = i3 + 1;
                    this.offset = i4;
                    if (i4 > this.zzaki.length()) {
                        this.offset = -1;
                    }
                } else {
                    while (i < iZzan && this.zzakc.zzb(this.zzaki.charAt(i))) {
                        i++;
                    }
                    while (iZzan > i && this.zzakc.zzb(this.zzaki.charAt(iZzan - 1))) {
                        iZzan--;
                    }
                    if (this.zzakd && i == iZzan) {
                        i = this.offset;
                    } else {
                        int i5 = this.limit;
                        if (i5 == 1) {
                            iZzan = this.zzaki.length();
                            this.offset = -1;
                            while (iZzan > i && this.zzakc.zzb(this.zzaki.charAt(iZzan - 1))) {
                                iZzan--;
                            }
                        } else {
                            this.limit = i5 - 1;
                        }
                        return this.zzaki.subSequence(i, iZzan).toString();
                    }
                }
            } else {
                zzjd();
                return null;
            }
        }
    }
}
