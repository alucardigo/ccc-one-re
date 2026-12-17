package com.google.android.gms.internal.vision;

/* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.0.2 */
/* JADX INFO: loaded from: classes7.dex */
public final class zzkw implements zzku {
    private static final zzbe<Long> zzagx;
    private static final zzbe<Boolean> zzagy;
    private static final zzbe<Boolean> zzagz;
    private static final zzbe<Boolean> zzaha;
    private static final zzbe<Boolean> zzahb;
    private static final zzbe<Boolean> zzahc;
    private static final zzbe<Boolean> zzahd;
    private static final zzbe<Boolean> zzahe;
    private static final zzbe<Boolean> zzahf;
    private static final zzbe<Boolean> zzahg;
    private static final zzbe<Boolean> zzahh;
    private static final zzbe<Boolean> zzahi;
    private static final zzbe<Long> zzahj;
    private static final zzbe<Long> zzahk;

    @Override // com.google.android.gms.internal.vision.zzku
    public final boolean zzjp() {
        return zzagz.get().booleanValue();
    }

    @Override // com.google.android.gms.internal.vision.zzku
    public final boolean zzjq() {
        return zzahd.get().booleanValue();
    }

    static {
        zzbk zzbkVarZzf = new zzbk(zzbb.getContentProviderUri("com.google.android.gms.vision.sdk")).zzf("vision.sdk:");
        zzagx = zzbkVarZzf.zza("OptionalModule__check_alarm_seconds", 10L);
        zzagy = zzbkVarZzf.zza("OptionalModule__enable_barcode_optional_module", false);
        zzagz = zzbkVarZzf.zza("OptionalModule__enable_barcode_optional_module_v25", false);
        zzaha = zzbkVarZzf.zza("OptionalModule__enable_face_optional_module", false);
        zzahb = zzbkVarZzf.zza("OptionalModule__enable_face_optional_module_v25", true);
        zzahc = zzbkVarZzf.zza("OptionalModule__enable_ica_optional_module", false);
        zzahd = zzbkVarZzf.zza("OptionalModule__enable_ica_optional_module_v25", false);
        zzahe = zzbkVarZzf.zza("OptionalModule__enable_ocr_optional_module", false);
        zzahf = zzbkVarZzf.zza("OptionalModule__enable_ocr_optional_module_v25", false);
        zzahg = zzbkVarZzf.zza("OptionalModule__enable_old_download_path", true);
        zzahh = zzbkVarZzf.zza("OptionalModule__enable_optional_module_download_retry", false);
        zzahi = zzbkVarZzf.zza("OptionalModule__enable_progress_listener_for_optional_module_download", false);
        zzahj = zzbkVarZzf.zza("OptionalModule__listener_timeout_in_minutes", 5L);
        zzahk = zzbkVarZzf.zza("OptionalModule__max_download_status_pending_count", 5L);
    }
}
