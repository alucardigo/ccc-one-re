package com.google.android.gms.internal.vision;

import kotlin.text.Typography;

/* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.0.2 */
/* JADX INFO: loaded from: classes7.dex */
public final class zzea {

    /* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.0.2 */
    public static final class zzb extends zzgs<zzb, zza> implements zzie {
        private static volatile zzil<zzb> zzbd;
        private static final zzha<Integer, zzeo> zzmr = new zzeb();
        private static final zzb zzms;
        private zzgx zzmq = zzgg();

        private zzb() {
        }

        /* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.0.2 */
        public static final class zza extends zzgs.zza<zzb, zza> implements zzie {
            private zza() {
                super(zzb.zzms);
            }

            /* synthetic */ zza(zzdz zzdzVar) {
                this();
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v13, types: [com.google.android.gms.internal.vision.zzgs$zzc, com.google.android.gms.internal.vision.zzil<com.google.android.gms.internal.vision.zzea$zzb>] */
        @Override // com.google.android.gms.internal.vision.zzgs
        protected final Object zza(int i, Object obj, Object obj2) {
            Object obj3;
            int i2 = zzdz.zzbe[i - 1];
            zzdz zzdzVar = null;
            switch (i2) {
                case 1:
                    return new zzb();
                case 2:
                    return new zza(zzdzVar);
                case 3:
                    return zza(zzms, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001e", new Object[]{"zzmq", zzeo.zzah()});
                case 4:
                    return zzms;
                case 5:
                    zzil<zzb> zzilVar = zzbd;
                    if (zzilVar != null) {
                        return zzilVar;
                    }
                    synchronized (zzb.class) {
                        zzil<zzb> zzilVar2 = zzbd;
                        obj3 = zzilVar2;
                        if (zzilVar2 == null) {
                            ?? zzcVar = new zzgs.zzc(zzms);
                            zzbd = zzcVar;
                            obj3 = zzcVar;
                        }
                        break;
                    }
                    return obj3;
                case 6:
                    return (byte) 1;
                case 7:
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [com.google.android.gms.internal.vision.zzeb, com.google.android.gms.internal.vision.zzha<java.lang.Integer, com.google.android.gms.internal.vision.zzeo>] */
        static {
            zzb zzbVar = new zzb();
            zzms = zzbVar;
            zzgs.zza((Class<zzb>) zzb.class, zzbVar);
        }
    }

    /* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.0.2 */
    public static final class zzc extends zzgs<zzc, zza> implements zzie {
        private static volatile zzil<zzc> zzbd;
        private static final zzc zzmw;
        private int zzbf;
        private int zzmt;
        private int zzmu;
        private String zzmv = "";

        private zzc() {
        }

        /* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.0.2 */
        public static final class zza extends zzgs.zza<zzc, zza> implements zzie {
            private zza() {
                super(zzc.zzmw);
            }

            /* synthetic */ zza(zzdz zzdzVar) {
                this();
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r6v12, types: [com.google.android.gms.internal.vision.zzgs$zzc, com.google.android.gms.internal.vision.zzil<com.google.android.gms.internal.vision.zzea$zzc>] */
        @Override // com.google.android.gms.internal.vision.zzgs
        protected final Object zza(int i, Object obj, Object obj2) {
            Object obj3;
            int i2 = zzdz.zzbe[i - 1];
            zzdz zzdzVar = null;
            switch (i2) {
                case 1:
                    return new zzc();
                case 2:
                    return new zza(zzdzVar);
                case 3:
                    return zza(zzmw, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဌ\u0000\u0002ဌ\u0001\u0003ဈ\u0002", new Object[]{"zzbf", "zzmt", zzeo.zzah(), "zzmu", zzes.zzah(), "zzmv"});
                case 4:
                    return zzmw;
                case 5:
                    zzil<zzc> zzilVar = zzbd;
                    if (zzilVar != null) {
                        return zzilVar;
                    }
                    synchronized (zzc.class) {
                        zzil<zzc> zzilVar2 = zzbd;
                        obj3 = zzilVar2;
                        if (zzilVar2 == null) {
                            ?? zzcVar = new zzgs.zzc(zzmw);
                            zzbd = zzcVar;
                            obj3 = zzcVar;
                        }
                        break;
                    }
                    return obj3;
                case 6:
                    return (byte) 1;
                case 7:
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }

        static {
            zzc zzcVar = new zzc();
            zzmw = zzcVar;
            zzgs.zza((Class<zzc>) zzc.class, zzcVar);
        }
    }

    /* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.0.2 */
    public static final class zze extends zzgs<zze, zzb> implements zzie {
        private static volatile zzil<zze> zzbd;
        private static final zze zznh;
        private int zzbf;
        private boolean zzna;
        private int zznb;
        private long zznc;
        private long zznd;
        private long zzne;
        private boolean zzng;
        private String zzmz = "";
        private String zznf = "";

        /* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.0.2 */
        public enum zza implements zzgw {
            REASON_UNKNOWN(0),
            REASON_MISSING(1),
            REASON_UPGRADE(2),
            REASON_INVALID(3);

            private static final zzgv<zza> zzhc = new zzed();
            private final int value;

            @Override // com.google.android.gms.internal.vision.zzgw
            public final int zzag() {
                return this.value;
            }

            public static zza zzt(int i) {
                if (i == 0) {
                    return REASON_UNKNOWN;
                }
                if (i == 1) {
                    return REASON_MISSING;
                }
                if (i == 2) {
                    return REASON_UPGRADE;
                }
                if (i != 3) {
                    return null;
                }
                return REASON_INVALID;
            }

            public static zzgy zzah() {
                return zzec.zzhf;
            }

            @Override // java.lang.Enum
            public final String toString() {
                return "<" + getClass().getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + this.value + " name=" + name() + Typography.greater;
            }

            zza(int i) {
                this.value = i;
            }
        }

        private zze() {
        }

        /* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.0.2 */
        public static final class zzb extends zzgs.zza<zze, zzb> implements zzie {
            private zzb() {
                super(zze.zznh);
            }

            /* synthetic */ zzb(zzdz zzdzVar) {
                this();
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r10v12, types: [com.google.android.gms.internal.vision.zzgs$zzc, com.google.android.gms.internal.vision.zzil<com.google.android.gms.internal.vision.zzea$zze>] */
        @Override // com.google.android.gms.internal.vision.zzgs
        protected final Object zza(int i, Object obj, Object obj2) {
            Object obj3;
            int i2 = zzdz.zzbe[i - 1];
            zzdz zzdzVar = null;
            switch (i2) {
                case 1:
                    return new zze();
                case 2:
                    return new zzb(zzdzVar);
                case 3:
                    return zza(zznh, "\u0001\b\u0000\u0001\u0001\b\b\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဇ\u0001\u0003ဌ\u0002\u0004ဂ\u0003\u0005ဂ\u0004\u0006ဂ\u0005\u0007ဈ\u0006\bဇ\u0007", new Object[]{"zzbf", "zzmz", "zzna", "zznb", zza.zzah(), "zznc", "zznd", "zzne", "zznf", "zzng"});
                case 4:
                    return zznh;
                case 5:
                    zzil<zze> zzilVar = zzbd;
                    if (zzilVar != null) {
                        return zzilVar;
                    }
                    synchronized (zze.class) {
                        zzil<zze> zzilVar2 = zzbd;
                        obj3 = zzilVar2;
                        if (zzilVar2 == null) {
                            ?? zzcVar = new zzgs.zzc(zznh);
                            zzbd = zzcVar;
                            obj3 = zzcVar;
                        }
                        break;
                    }
                    return obj3;
                case 6:
                    return (byte) 1;
                case 7:
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }

        static {
            zze zzeVar = new zze();
            zznh = zzeVar;
            zzgs.zza((Class<zze>) zze.class, zzeVar);
        }
    }

    /* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.0.2 */
    public static final class zzl extends zzgs<zzl, zza> implements zzie {
        private static volatile zzil<zzl> zzbd;
        private static final zzl zzpu;
        private int zzbf;
        private long zzns;
        private long zznt;

        private zzl() {
        }

        /* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.0.2 */
        public static final class zza extends zzgs.zza<zzl, zza> implements zzie {
            private zza() {
                super(zzl.zzpu);
            }

            /* synthetic */ zza(zzdz zzdzVar) {
                this();
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v13, types: [com.google.android.gms.internal.vision.zzgs$zzc, com.google.android.gms.internal.vision.zzil<com.google.android.gms.internal.vision.zzea$zzl>] */
        @Override // com.google.android.gms.internal.vision.zzgs
        protected final Object zza(int i, Object obj, Object obj2) {
            Object obj3;
            int i2 = zzdz.zzbe[i - 1];
            zzdz zzdzVar = null;
            switch (i2) {
                case 1:
                    return new zzl();
                case 2:
                    return new zza(zzdzVar);
                case 3:
                    return zza(zzpu, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဂ\u0000\u0002ဂ\u0001", new Object[]{"zzbf", "zzns", "zznt"});
                case 4:
                    return zzpu;
                case 5:
                    zzil<zzl> zzilVar = zzbd;
                    if (zzilVar != null) {
                        return zzilVar;
                    }
                    synchronized (zzl.class) {
                        zzil<zzl> zzilVar2 = zzbd;
                        obj3 = zzilVar2;
                        if (zzilVar2 == null) {
                            ?? zzcVar = new zzgs.zzc(zzpu);
                            zzbd = zzcVar;
                            obj3 = zzcVar;
                        }
                        break;
                    }
                    return obj3;
                case 6:
                    return (byte) 1;
                case 7:
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }

        static {
            zzl zzlVar = new zzl();
            zzpu = zzlVar;
            zzgs.zza((Class<zzl>) zzl.class, zzlVar);
        }
    }

    /* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.0.2 */
    public static final class zza extends zzgs<zza, C0159zza> implements zzie {
        private static volatile zzil<zza> zzbd;
        private static final zza zzmp;
        private int zzbf;
        private String zzmn = "";
        private String zzmo = "";

        private zza() {
        }

        /* JADX INFO: renamed from: com.google.android.gms.internal.vision.zzea$zza$zza, reason: collision with other inner class name */
        /* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.0.2 */
        public static final class C0159zza extends zzgs.zza<zza, C0159zza> implements zzie {
            private C0159zza() {
                super(zza.zzmp);
            }

            public final C0159zza zzl(String str) {
                if (this.zzwi) {
                    zzfy();
                    this.zzwi = false;
                }
                ((zza) this.zzwh).zzn(str);
                return this;
            }

            public final C0159zza zzm(String str) {
                if (this.zzwi) {
                    zzfy();
                    this.zzwi = false;
                }
                ((zza) this.zzwh).zzo(str);
                return this;
            }

            /* synthetic */ C0159zza(zzdz zzdzVar) {
                this();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void zzn(String str) {
            str.getClass();
            this.zzbf |= 1;
            this.zzmn = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void zzo(String str) {
            str.getClass();
            this.zzbf |= 2;
            this.zzmo = str;
        }

        public static C0159zza zzcj() {
            return zzmp.zzge();
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v13, types: [com.google.android.gms.internal.vision.zzgs$zzc, com.google.android.gms.internal.vision.zzil<com.google.android.gms.internal.vision.zzea$zza>] */
        @Override // com.google.android.gms.internal.vision.zzgs
        protected final Object zza(int i, Object obj, Object obj2) {
            Object obj3;
            int i2 = zzdz.zzbe[i - 1];
            zzdz zzdzVar = null;
            switch (i2) {
                case 1:
                    return new zza();
                case 2:
                    return new C0159zza(zzdzVar);
                case 3:
                    return zza(zzmp, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001", new Object[]{"zzbf", "zzmn", "zzmo"});
                case 4:
                    return zzmp;
                case 5:
                    zzil<zza> zzilVar = zzbd;
                    if (zzilVar != null) {
                        return zzilVar;
                    }
                    synchronized (zza.class) {
                        zzil<zza> zzilVar2 = zzbd;
                        obj3 = zzilVar2;
                        if (zzilVar2 == null) {
                            ?? zzcVar = new zzgs.zzc(zzmp);
                            zzbd = zzcVar;
                            obj3 = zzcVar;
                        }
                        break;
                    }
                    return obj3;
                case 6:
                    return (byte) 1;
                case 7:
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }

        static {
            zza zzaVar = new zza();
            zzmp = zzaVar;
            zzgs.zza((Class<zza>) zza.class, zzaVar);
        }
    }

    /* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.0.2 */
    public static final class zzd extends zzgs<zzd, zza> implements zzie {
        private static volatile zzil<zzd> zzbd;
        private static final zzd zzmy;
        private zzgz<zzm> zzmx = zzgh();

        private zzd() {
        }

        /* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.0.2 */
        public static final class zza extends zzgs.zza<zzd, zza> implements zzie {
            private zza() {
                super(zzd.zzmy);
            }

            public final zza zzb(zzm zzmVar) {
                if (this.zzwi) {
                    zzfy();
                    this.zzwi = false;
                }
                ((zzd) this.zzwh).zza(zzmVar);
                return this;
            }

            /* synthetic */ zza(zzdz zzdzVar) {
                this();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void zza(zzm zzmVar) {
            zzmVar.getClass();
            if (!this.zzmx.zzdo()) {
                this.zzmx = zzgs.zza(this.zzmx);
            }
            this.zzmx.add(zzmVar);
        }

        public static zza zzcn() {
            return zzmy.zzge();
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v13, types: [com.google.android.gms.internal.vision.zzgs$zzc, com.google.android.gms.internal.vision.zzil<com.google.android.gms.internal.vision.zzea$zzd>] */
        @Override // com.google.android.gms.internal.vision.zzgs
        protected final Object zza(int i, Object obj, Object obj2) {
            Object obj3;
            int i2 = zzdz.zzbe[i - 1];
            zzdz zzdzVar = null;
            switch (i2) {
                case 1:
                    return new zzd();
                case 2:
                    return new zza(zzdzVar);
                case 3:
                    return zza(zzmy, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"zzmx", zzm.class});
                case 4:
                    return zzmy;
                case 5:
                    zzil<zzd> zzilVar = zzbd;
                    if (zzilVar != null) {
                        return zzilVar;
                    }
                    synchronized (zzd.class) {
                        zzil<zzd> zzilVar2 = zzbd;
                        obj3 = zzilVar2;
                        if (zzilVar2 == null) {
                            ?? zzcVar = new zzgs.zzc(zzmy);
                            zzbd = zzcVar;
                            obj3 = zzcVar;
                        }
                        break;
                    }
                    return obj3;
                case 6:
                    return (byte) 1;
                case 7:
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }

        static {
            zzd zzdVar = new zzd();
            zzmy = zzdVar;
            zzgs.zza((Class<zzd>) zzd.class, zzdVar);
        }
    }

    /* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.0.2 */
    public static final class zzf extends zzgs<zzf, zza> implements zzie {
        private static volatile zzil<zzf> zzbd;
        private static final zzf zznv;
        private int zzbf;
        private int zznq;
        private long zzns;
        private long zznt;
        private String zznn = "";
        private String zzno = "";
        private zzgz<String> zznp = zzgs.zzgh();
        private String zznr = "";
        private zzgz<zzn> zznu = zzgh();

        /* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.0.2 */
        public enum zzb implements zzgw {
            RESULT_UNKNOWN(0),
            RESULT_SUCCESS(1),
            RESULT_FAIL(2),
            RESULT_SKIPPED(3);

            private static final zzgv<zzb> zzhc = new zzee();
            private final int value;

            @Override // com.google.android.gms.internal.vision.zzgw
            public final int zzag() {
                return this.value;
            }

            public static zzb zzu(int i) {
                if (i == 0) {
                    return RESULT_UNKNOWN;
                }
                if (i == 1) {
                    return RESULT_SUCCESS;
                }
                if (i == 2) {
                    return RESULT_FAIL;
                }
                if (i != 3) {
                    return null;
                }
                return RESULT_SKIPPED;
            }

            public static zzgy zzah() {
                return zzef.zzhf;
            }

            @Override // java.lang.Enum
            public final String toString() {
                return "<" + getClass().getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + this.value + " name=" + name() + Typography.greater;
            }

            zzb(int i) {
                this.value = i;
            }
        }

        private zzf() {
        }

        /* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.0.2 */
        public static final class zza extends zzgs.zza<zzf, zza> implements zzie {
            private zza() {
                super(zzf.zznv);
            }

            public final zza zzp(String str) {
                if (this.zzwi) {
                    zzfy();
                    this.zzwi = false;
                }
                ((zzf) this.zzwh).setName(str);
                return this;
            }

            public final zza zzq(String str) {
                if (this.zzwi) {
                    zzfy();
                    this.zzwi = false;
                }
                ((zzf) this.zzwh).zzr(str);
                return this;
            }

            public final zza zzd(long j) {
                if (this.zzwi) {
                    zzfy();
                    this.zzwi = false;
                }
                ((zzf) this.zzwh).zzf(j);
                return this;
            }

            public final zza zze(long j) {
                if (this.zzwi) {
                    zzfy();
                    this.zzwi = false;
                }
                ((zzf) this.zzwh).zzg(j);
                return this;
            }

            public final zza zzc(Iterable<? extends zzn> iterable) {
                if (this.zzwi) {
                    zzfy();
                    this.zzwi = false;
                }
                ((zzf) this.zzwh).zzd(iterable);
                return this;
            }

            /* synthetic */ zza(zzdz zzdzVar) {
                this();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void setName(String str) {
            str.getClass();
            this.zzbf |= 1;
            this.zznn = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void zzr(String str) {
            str.getClass();
            this.zzbf |= 8;
            this.zznr = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void zzf(long j) {
            this.zzbf |= 16;
            this.zzns = j;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void zzg(long j) {
            this.zzbf |= 32;
            this.zznt = j;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void zzd(Iterable<? extends zzn> iterable) {
            if (!this.zznu.zzdo()) {
                this.zznu = zzgs.zza(this.zznu);
            }
            zzet.zza(iterable, this.zznu);
        }

        public static zza zzcq() {
            return zznv.zzge();
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r11v12, types: [com.google.android.gms.internal.vision.zzgs$zzc, com.google.android.gms.internal.vision.zzil<com.google.android.gms.internal.vision.zzea$zzf>] */
        @Override // com.google.android.gms.internal.vision.zzgs
        protected final Object zza(int i, Object obj, Object obj2) {
            Object obj3;
            int i2 = zzdz.zzbe[i - 1];
            zzdz zzdzVar = null;
            switch (i2) {
                case 1:
                    return new zzf();
                case 2:
                    return new zza(zzdzVar);
                case 3:
                    return zza(zznv, "\u0001\b\u0000\u0001\u0001\b\b\u0000\u0002\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003\u001a\u0004ဌ\u0002\u0005ဈ\u0003\u0006ဂ\u0004\u0007ဂ\u0005\b\u001b", new Object[]{"zzbf", "zznn", "zzno", "zznp", "zznq", zzb.zzah(), "zznr", "zzns", "zznt", "zznu", zzn.class});
                case 4:
                    return zznv;
                case 5:
                    zzil<zzf> zzilVar = zzbd;
                    if (zzilVar != null) {
                        return zzilVar;
                    }
                    synchronized (zzf.class) {
                        zzil<zzf> zzilVar2 = zzbd;
                        obj3 = zzilVar2;
                        if (zzilVar2 == null) {
                            ?? zzcVar = new zzgs.zzc(zznv);
                            zzbd = zzcVar;
                            obj3 = zzcVar;
                        }
                        break;
                    }
                    return obj3;
                case 6:
                    return (byte) 1;
                case 7:
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }

        static {
            zzf zzfVar = new zzf();
            zznv = zzfVar;
            zzgs.zza((Class<zzf>) zzf.class, zzfVar);
        }
    }

    /* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.0.2 */
    public static final class zzg extends zzgs<zzg, zzb> implements zzie {
        private static volatile zzil<zzg> zzbd;
        private static final zzg zzof;
        private int zzbf;
        private float zzka;
        private boolean zzke;
        private int zzob;
        private int zzoc;
        private int zzod;
        private boolean zzoe;

        /* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.0.2 */
        public enum zza implements zzgw {
            CLASSIFICATION_UNKNOWN(0),
            CLASSIFICATION_NONE(1),
            CLASSIFICATION_ALL(2);

            private static final zzgv<zza> zzhc = new zzeh();
            private final int value;

            @Override // com.google.android.gms.internal.vision.zzgw
            public final int zzag() {
                return this.value;
            }

            public static zza zzv(int i) {
                if (i == 0) {
                    return CLASSIFICATION_UNKNOWN;
                }
                if (i == 1) {
                    return CLASSIFICATION_NONE;
                }
                if (i != 2) {
                    return null;
                }
                return CLASSIFICATION_ALL;
            }

            public static zzgy zzah() {
                return zzeg.zzhf;
            }

            @Override // java.lang.Enum
            public final String toString() {
                return "<" + getClass().getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + this.value + " name=" + name() + Typography.greater;
            }

            zza(int i) {
                this.value = i;
            }
        }

        /* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.0.2 */
        public enum zzc implements zzgw {
            LANDMARK_UNKNOWN(0),
            LANDMARK_NONE(1),
            LANDMARK_ALL(2),
            LANDMARK_CONTOUR(3);

            private static final zzgv<zzc> zzhc = new zzei();
            private final int value;

            @Override // com.google.android.gms.internal.vision.zzgw
            public final int zzag() {
                return this.value;
            }

            public static zzc zzw(int i) {
                if (i == 0) {
                    return LANDMARK_UNKNOWN;
                }
                if (i == 1) {
                    return LANDMARK_NONE;
                }
                if (i == 2) {
                    return LANDMARK_ALL;
                }
                if (i != 3) {
                    return null;
                }
                return LANDMARK_CONTOUR;
            }

            public static zzgy zzah() {
                return zzej.zzhf;
            }

            @Override // java.lang.Enum
            public final String toString() {
                return "<" + getClass().getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + this.value + " name=" + name() + Typography.greater;
            }

            zzc(int i) {
                this.value = i;
            }
        }

        /* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.0.2 */
        public enum zzd implements zzgw {
            MODE_UNKNOWN(0),
            MODE_ACCURATE(1),
            MODE_FAST(2),
            MODE_SELFIE(3);

            private static final zzgv<zzd> zzhc = new zzel();
            private final int value;

            @Override // com.google.android.gms.internal.vision.zzgw
            public final int zzag() {
                return this.value;
            }

            public static zzd zzx(int i) {
                if (i == 0) {
                    return MODE_UNKNOWN;
                }
                if (i == 1) {
                    return MODE_ACCURATE;
                }
                if (i == 2) {
                    return MODE_FAST;
                }
                if (i != 3) {
                    return null;
                }
                return MODE_SELFIE;
            }

            public static zzgy zzah() {
                return zzek.zzhf;
            }

            @Override // java.lang.Enum
            public final String toString() {
                return "<" + getClass().getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + this.value + " name=" + name() + Typography.greater;
            }

            zzd(int i) {
                this.value = i;
            }
        }

        private zzg() {
        }

        /* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.0.2 */
        public static final class zzb extends zzgs.zza<zzg, zzb> implements zzie {
            private zzb() {
                super(zzg.zzof);
            }

            public final zzb zzb(zzd zzdVar) {
                if (this.zzwi) {
                    zzfy();
                    this.zzwi = false;
                }
                ((zzg) this.zzwh).zza(zzdVar);
                return this;
            }

            public final zzb zzb(zzc zzcVar) {
                if (this.zzwi) {
                    zzfy();
                    this.zzwi = false;
                }
                ((zzg) this.zzwh).zza(zzcVar);
                return this;
            }

            public final zzb zzb(zza zzaVar) {
                if (this.zzwi) {
                    zzfy();
                    this.zzwi = false;
                }
                ((zzg) this.zzwh).zza(zzaVar);
                return this;
            }

            public final zzb zzh(boolean z) {
                if (this.zzwi) {
                    zzfy();
                    this.zzwi = false;
                }
                ((zzg) this.zzwh).zza(z);
                return this;
            }

            public final zzb zzi(boolean z) {
                if (this.zzwi) {
                    zzfy();
                    this.zzwi = false;
                }
                ((zzg) this.zzwh).zzg(z);
                return this;
            }

            public final zzb zzf(float f) {
                if (this.zzwi) {
                    zzfy();
                    this.zzwi = false;
                }
                ((zzg) this.zzwh).zzd(f);
                return this;
            }

            /* synthetic */ zzb(zzdz zzdzVar) {
                this();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void zza(zzd zzdVar) {
            this.zzob = zzdVar.zzag();
            this.zzbf |= 1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void zza(zzc zzcVar) {
            this.zzoc = zzcVar.zzag();
            this.zzbf |= 2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void zza(zza zzaVar) {
            this.zzod = zzaVar.zzag();
            this.zzbf |= 4;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void zza(boolean z) {
            this.zzbf |= 8;
            this.zzke = z;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void zzg(boolean z) {
            this.zzbf |= 16;
            this.zzoe = z;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void zzd(float f) {
            this.zzbf |= 32;
            this.zzka = f;
        }

        public static zzb zzcs() {
            return zzof.zzge();
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r10v12, types: [com.google.android.gms.internal.vision.zzgs$zzc, com.google.android.gms.internal.vision.zzil<com.google.android.gms.internal.vision.zzea$zzg>] */
        @Override // com.google.android.gms.internal.vision.zzgs
        protected final Object zza(int i, Object obj, Object obj2) {
            Object obj3;
            int i2 = zzdz.zzbe[i - 1];
            zzdz zzdzVar = null;
            switch (i2) {
                case 1:
                    return new zzg();
                case 2:
                    return new zzb(zzdzVar);
                case 3:
                    return zza(zzof, "\u0001\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0000\u0000\u0001ဌ\u0000\u0002ဌ\u0001\u0003ဌ\u0002\u0004ဇ\u0003\u0005ဇ\u0004\u0006ခ\u0005", new Object[]{"zzbf", "zzob", zzd.zzah(), "zzoc", zzc.zzah(), "zzod", zza.zzah(), "zzke", "zzoe", "zzka"});
                case 4:
                    return zzof;
                case 5:
                    zzil<zzg> zzilVar = zzbd;
                    if (zzilVar != null) {
                        return zzilVar;
                    }
                    synchronized (zzg.class) {
                        zzil<zzg> zzilVar2 = zzbd;
                        obj3 = zzilVar2;
                        if (zzilVar2 == null) {
                            ?? zzcVar = new zzgs.zzc(zzof);
                            zzbd = zzcVar;
                            obj3 = zzcVar;
                        }
                        break;
                    }
                    return obj3;
                case 6:
                    return (byte) 1;
                case 7:
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }

        static {
            zzg zzgVar = new zzg();
            zzof = zzgVar;
            zzgs.zza((Class<zzg>) zzg.class, zzgVar);
        }
    }

    /* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.0.2 */
    public static final class zzh extends zzgs<zzh, zza> implements zzie {
        private static volatile zzil<zzh> zzbd;
        private static final zzh zzpa;
        private int zzbf;
        private float zzou;
        private float zzov;
        private float zzow;
        private float zzox;
        private float zzoy;
        private float zzoz;

        private zzh() {
        }

        /* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.0.2 */
        public static final class zza extends zzgs.zza<zzh, zza> implements zzie {
            private zza() {
                super(zzh.zzpa);
            }

            public final zza zzg(float f) {
                if (this.zzwi) {
                    zzfy();
                    this.zzwi = false;
                }
                ((zzh) this.zzwh).zzm(f);
                return this;
            }

            public final zza zzh(float f) {
                if (this.zzwi) {
                    zzfy();
                    this.zzwi = false;
                }
                ((zzh) this.zzwh).zzn(f);
                return this;
            }

            public final zza zzi(float f) {
                if (this.zzwi) {
                    zzfy();
                    this.zzwi = false;
                }
                ((zzh) this.zzwh).zzo(f);
                return this;
            }

            public final zza zzj(float f) {
                if (this.zzwi) {
                    zzfy();
                    this.zzwi = false;
                }
                ((zzh) this.zzwh).zzp(f);
                return this;
            }

            public final zza zzk(float f) {
                if (this.zzwi) {
                    zzfy();
                    this.zzwi = false;
                }
                ((zzh) this.zzwh).zzq(f);
                return this;
            }

            public final zza zzl(float f) {
                if (this.zzwi) {
                    zzfy();
                    this.zzwi = false;
                }
                ((zzh) this.zzwh).zzr(f);
                return this;
            }

            /* synthetic */ zza(zzdz zzdzVar) {
                this();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void zzm(float f) {
            this.zzbf |= 1;
            this.zzou = f;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void zzn(float f) {
            this.zzbf |= 2;
            this.zzov = f;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void zzo(float f) {
            this.zzbf |= 4;
            this.zzow = f;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void zzp(float f) {
            this.zzbf |= 8;
            this.zzox = f;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void zzq(float f) {
            this.zzbf |= 16;
            this.zzoy = f;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void zzr(float f) {
            this.zzbf |= 32;
            this.zzoz = f;
        }

        public static zza zzcu() {
            return zzpa.zzge();
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r7v12, types: [com.google.android.gms.internal.vision.zzgs$zzc, com.google.android.gms.internal.vision.zzil<com.google.android.gms.internal.vision.zzea$zzh>] */
        @Override // com.google.android.gms.internal.vision.zzgs
        protected final Object zza(int i, Object obj, Object obj2) {
            Object obj3;
            int i2 = zzdz.zzbe[i - 1];
            zzdz zzdzVar = null;
            switch (i2) {
                case 1:
                    return new zzh();
                case 2:
                    return new zza(zzdzVar);
                case 3:
                    return zza(zzpa, "\u0001\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0000\u0000\u0001ခ\u0000\u0002ခ\u0001\u0003ခ\u0002\u0004ခ\u0003\u0005ခ\u0004\u0006ခ\u0005", new Object[]{"zzbf", "zzou", "zzov", "zzow", "zzox", "zzoy", "zzoz"});
                case 4:
                    return zzpa;
                case 5:
                    zzil<zzh> zzilVar = zzbd;
                    if (zzilVar != null) {
                        return zzilVar;
                    }
                    synchronized (zzh.class) {
                        zzil<zzh> zzilVar2 = zzbd;
                        obj3 = zzilVar2;
                        if (zzilVar2 == null) {
                            ?? zzcVar = new zzgs.zzc(zzpa);
                            zzbd = zzcVar;
                            obj3 = zzcVar;
                        }
                        break;
                    }
                    return obj3;
                case 6:
                    return (byte) 1;
                case 7:
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }

        static {
            zzh zzhVar = new zzh();
            zzpa = zzhVar;
            zzgs.zza((Class<zzh>) zzh.class, zzhVar);
        }
    }

    /* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.0.2 */
    public static final class zzi extends zzgs<zzi, zza> implements zzie {
        private static volatile zzil<zzi> zzbd;
        private static final zzi zzpe;
        private int zzbf;
        private zzj zzpb;
        private zzl zzpc;
        private zzgz<zzf> zzpd = zzgh();

        private zzi() {
        }

        /* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.0.2 */
        public static final class zza extends zzgs.zza<zzi, zza> implements zzie {
            private zza() {
                super(zzi.zzpe);
            }

            public final zza zza(zzj zzjVar) {
                if (this.zzwi) {
                    zzfy();
                    this.zzwi = false;
                }
                ((zzi) this.zzwh).zzb(zzjVar);
                return this;
            }

            public final zza zza(zzf.zza zzaVar) {
                if (this.zzwi) {
                    zzfy();
                    this.zzwi = false;
                }
                ((zzi) this.zzwh).zza((zzf) ((zzgs) zzaVar.zzgc()));
                return this;
            }

            public final zza zze(Iterable<? extends zzf> iterable) {
                if (this.zzwi) {
                    zzfy();
                    this.zzwi = false;
                }
                ((zzi) this.zzwh).zzf(iterable);
                return this;
            }

            /* synthetic */ zza(zzdz zzdzVar) {
                this();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void zzb(zzj zzjVar) {
            zzjVar.getClass();
            this.zzpb = zzjVar;
            this.zzbf |= 1;
        }

        private final void zzcw() {
            if (this.zzpd.zzdo()) {
                return;
            }
            this.zzpd = zzgs.zza(this.zzpd);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void zza(zzf zzfVar) {
            zzfVar.getClass();
            zzcw();
            this.zzpd.add(zzfVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void zzf(Iterable<? extends zzf> iterable) {
            zzcw();
            zzet.zza(iterable, this.zzpd);
        }

        public static zza zzcx() {
            return zzpe.zzge();
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r1v13, types: [com.google.android.gms.internal.vision.zzgs$zzc, com.google.android.gms.internal.vision.zzil<com.google.android.gms.internal.vision.zzea$zzi>] */
        @Override // com.google.android.gms.internal.vision.zzgs
        protected final Object zza(int i, Object obj, Object obj2) {
            Object obj3;
            int i2 = zzdz.zzbe[i - 1];
            zzdz zzdzVar = null;
            switch (i2) {
                case 1:
                    return new zzi();
                case 2:
                    return new zza(zzdzVar);
                case 3:
                    return zza(zzpe, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003\u001b", new Object[]{"zzbf", "zzpb", "zzpc", "zzpd", zzf.class});
                case 4:
                    return zzpe;
                case 5:
                    zzil<zzi> zzilVar = zzbd;
                    if (zzilVar != null) {
                        return zzilVar;
                    }
                    synchronized (zzi.class) {
                        zzil<zzi> zzilVar2 = zzbd;
                        obj3 = zzilVar2;
                        if (zzilVar2 == null) {
                            ?? zzcVar = new zzgs.zzc(zzpe);
                            zzbd = zzcVar;
                            obj3 = zzcVar;
                        }
                        break;
                    }
                    return obj3;
                case 6:
                    return (byte) 1;
                case 7:
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }

        static {
            zzi zziVar = new zzi();
            zzpe = zziVar;
            zzgs.zza((Class<zzi>) zzi.class, zziVar);
        }
    }

    /* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.0.2 */
    public static final class zzj extends zzgs<zzj, zza> implements zzie {
        private static volatile zzil<zzj> zzbd;
        private static final zzj zzpj;
        private int zzbf;
        private int zzmt;
        private long zzpf;
        private long zzpg;
        private long zzph;
        private long zzpi;

        /* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.0.2 */
        public enum zzb implements zzgw {
            FORMAT_UNKNOWN(0),
            FORMAT_LUMINANCE(1),
            FORMAT_RGB8(2),
            FORMAT_MONOCHROME(3);

            private static final zzgv<zzb> zzhc = new zzem();
            private final int value;

            @Override // com.google.android.gms.internal.vision.zzgw
            public final int zzag() {
                return this.value;
            }

            public static zzb zzy(int i) {
                if (i == 0) {
                    return FORMAT_UNKNOWN;
                }
                if (i == 1) {
                    return FORMAT_LUMINANCE;
                }
                if (i == 2) {
                    return FORMAT_RGB8;
                }
                if (i != 3) {
                    return null;
                }
                return FORMAT_MONOCHROME;
            }

            public static zzgy zzah() {
                return zzen.zzhf;
            }

            @Override // java.lang.Enum
            public final String toString() {
                return "<" + getClass().getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + this.value + " name=" + name() + Typography.greater;
            }

            zzb(int i) {
                this.value = i;
            }
        }

        private zzj() {
        }

        /* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.0.2 */
        public static final class zza extends zzgs.zza<zzj, zza> implements zzie {
            private zza() {
                super(zzj.zzpj);
            }

            public final zza zzh(long j) {
                if (this.zzwi) {
                    zzfy();
                    this.zzwi = false;
                }
                ((zzj) this.zzwh).zzl(j);
                return this;
            }

            public final zza zzi(long j) {
                if (this.zzwi) {
                    zzfy();
                    this.zzwi = false;
                }
                ((zzj) this.zzwh).zzm(j);
                return this;
            }

            public final zza zzj(long j) {
                if (this.zzwi) {
                    zzfy();
                    this.zzwi = false;
                }
                ((zzj) this.zzwh).zzn(j);
                return this;
            }

            public final zza zzk(long j) {
                if (this.zzwi) {
                    zzfy();
                    this.zzwi = false;
                }
                ((zzj) this.zzwh).zzo(j);
                return this;
            }

            /* synthetic */ zza(zzdz zzdzVar) {
                this();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void zzl(long j) {
            this.zzbf |= 2;
            this.zzpf = j;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void zzm(long j) {
            this.zzbf |= 4;
            this.zzpg = j;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void zzn(long j) {
            this.zzbf |= 8;
            this.zzph = j;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void zzo(long j) {
            this.zzbf |= 16;
            this.zzpi = j;
        }

        public static zza zzcz() {
            return zzpj.zzge();
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r7v12, types: [com.google.android.gms.internal.vision.zzgs$zzc, com.google.android.gms.internal.vision.zzil<com.google.android.gms.internal.vision.zzea$zzj>] */
        @Override // com.google.android.gms.internal.vision.zzgs
        protected final Object zza(int i, Object obj, Object obj2) {
            Object obj3;
            int i2 = zzdz.zzbe[i - 1];
            zzdz zzdzVar = null;
            switch (i2) {
                case 1:
                    return new zzj();
                case 2:
                    return new zza(zzdzVar);
                case 3:
                    return zza(zzpj, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001ဌ\u0000\u0002ဂ\u0001\u0003ဂ\u0002\u0004ဂ\u0004\u0005ဂ\u0003", new Object[]{"zzbf", "zzmt", zzb.zzah(), "zzpf", "zzpg", "zzpi", "zzph"});
                case 4:
                    return zzpj;
                case 5:
                    zzil<zzj> zzilVar = zzbd;
                    if (zzilVar != null) {
                        return zzilVar;
                    }
                    synchronized (zzj.class) {
                        zzil<zzj> zzilVar2 = zzbd;
                        obj3 = zzilVar2;
                        if (zzilVar2 == null) {
                            ?? zzcVar = new zzgs.zzc(zzpj);
                            zzbd = zzcVar;
                            obj3 = zzcVar;
                        }
                        break;
                    }
                    return obj3;
                case 6:
                    return (byte) 1;
                case 7:
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }

        static {
            zzj zzjVar = new zzj();
            zzpj = zzjVar;
            zzgs.zza((Class<zzj>) zzj.class, zzjVar);
        }
    }

    /* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.0.2 */
    public static final class zzk extends zzgs<zzk, zza> implements zzie {
        private static volatile zzil<zzk> zzbd;
        private static final zzk zzpt;
        private int zzbf;
        private long zzpp;
        private zza zzpq;
        private zzg zzpr;
        private zzb zzps;
        private String zznn = "";
        private String zznf = "";

        private zzk() {
        }

        /* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.0.2 */
        public static final class zza extends zzgs.zza<zzk, zza> implements zzie {
            private zza() {
                super(zzk.zzpt);
            }

            public final zza zzt(String str) {
                if (this.zzwi) {
                    zzfy();
                    this.zzwi = false;
                }
                ((zzk) this.zzwh).setName(str);
                return this;
            }

            public final zza zzq(long j) {
                if (this.zzwi) {
                    zzfy();
                    this.zzwi = false;
                }
                ((zzk) this.zzwh).zzp(j);
                return this;
            }

            public final zza zzb(zza zzaVar) {
                if (this.zzwi) {
                    zzfy();
                    this.zzwi = false;
                }
                ((zzk) this.zzwh).zza(zzaVar);
                return this;
            }

            public final zza zzu(String str) {
                if (this.zzwi) {
                    zzfy();
                    this.zzwi = false;
                }
                ((zzk) this.zzwh).zzs(str);
                return this;
            }

            public final zza zza(zzg.zzb zzbVar) {
                if (this.zzwi) {
                    zzfy();
                    this.zzwi = false;
                }
                ((zzk) this.zzwh).zza((zzg) ((zzgs) zzbVar.zzgc()));
                return this;
            }

            /* synthetic */ zza(zzdz zzdzVar) {
                this();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void setName(String str) {
            str.getClass();
            this.zzbf |= 1;
            this.zznn = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void zzp(long j) {
            this.zzbf |= 2;
            this.zzpp = j;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void zza(zza zzaVar) {
            zzaVar.getClass();
            this.zzpq = zzaVar;
            this.zzbf |= 4;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void zzs(String str) {
            str.getClass();
            this.zzbf |= 8;
            this.zznf = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void zza(zzg zzgVar) {
            zzgVar.getClass();
            this.zzpr = zzgVar;
            this.zzbf |= 16;
        }

        public static zza zzdb() {
            return zzpt.zzge();
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r7v12, types: [com.google.android.gms.internal.vision.zzgs$zzc, com.google.android.gms.internal.vision.zzil<com.google.android.gms.internal.vision.zzea$zzk>] */
        @Override // com.google.android.gms.internal.vision.zzgs
        protected final Object zza(int i, Object obj, Object obj2) {
            Object obj3;
            int i2 = zzdz.zzbe[i - 1];
            zzdz zzdzVar = null;
            switch (i2) {
                case 1:
                    return new zzk();
                case 2:
                    return new zza(zzdzVar);
                case 3:
                    return zza(zzpt, "\u0001\u0006\u0000\u0001\u0001\u0011\u0006\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဂ\u0001\u0003ဉ\u0002\u0006ဈ\u0003\u0010ဉ\u0004\u0011ဉ\u0005", new Object[]{"zzbf", "zznn", "zzpp", "zzpq", "zznf", "zzpr", "zzps"});
                case 4:
                    return zzpt;
                case 5:
                    zzil<zzk> zzilVar = zzbd;
                    if (zzilVar != null) {
                        return zzilVar;
                    }
                    synchronized (zzk.class) {
                        zzil<zzk> zzilVar2 = zzbd;
                        obj3 = zzilVar2;
                        if (zzilVar2 == null) {
                            ?? zzcVar = new zzgs.zzc(zzpt);
                            zzbd = zzcVar;
                            obj3 = zzcVar;
                        }
                        break;
                    }
                    return obj3;
                case 6:
                    return (byte) 1;
                case 7:
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }

        static {
            zzk zzkVar = new zzk();
            zzpt = zzkVar;
            zzgs.zza((Class<zzk>) zzk.class, zzkVar);
        }
    }

    /* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.0.2 */
    public static final class zzm extends zzgs<zzm, zza> implements zzie {
        private static volatile zzil<zzm> zzbd;
        private static final zzm zzpx;
        private int zzbf;
        private int zzpv;
        private int zzpw;

        private zzm() {
        }

        /* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.0.2 */
        public static final class zza extends zzgs.zza<zzm, zza> implements zzie {
            private zza() {
                super(zzm.zzpx);
            }

            public final zza zzz(int i) {
                if (this.zzwi) {
                    zzfy();
                    this.zzwi = false;
                }
                ((zzm) this.zzwh).setX(i);
                return this;
            }

            public final zza zzaa(int i) {
                if (this.zzwi) {
                    zzfy();
                    this.zzwi = false;
                }
                ((zzm) this.zzwh).setY(i);
                return this;
            }

            /* synthetic */ zza(zzdz zzdzVar) {
                this();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void setX(int i) {
            this.zzbf |= 1;
            this.zzpv = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void setY(int i) {
            this.zzbf |= 2;
            this.zzpw = i;
        }

        public static zza zzde() {
            return zzpx.zzge();
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v13, types: [com.google.android.gms.internal.vision.zzgs$zzc, com.google.android.gms.internal.vision.zzil<com.google.android.gms.internal.vision.zzea$zzm>] */
        @Override // com.google.android.gms.internal.vision.zzgs
        protected final Object zza(int i, Object obj, Object obj2) {
            Object obj3;
            int i2 = zzdz.zzbe[i - 1];
            zzdz zzdzVar = null;
            switch (i2) {
                case 1:
                    return new zzm();
                case 2:
                    return new zza(zzdzVar);
                case 3:
                    return zza(zzpx, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001င\u0000\u0002င\u0001", new Object[]{"zzbf", "zzpv", "zzpw"});
                case 4:
                    return zzpx;
                case 5:
                    zzil<zzm> zzilVar = zzbd;
                    if (zzilVar != null) {
                        return zzilVar;
                    }
                    synchronized (zzm.class) {
                        zzil<zzm> zzilVar2 = zzbd;
                        obj3 = zzilVar2;
                        if (zzilVar2 == null) {
                            ?? zzcVar = new zzgs.zzc(zzpx);
                            zzbd = zzcVar;
                            obj3 = zzcVar;
                        }
                        break;
                    }
                    return obj3;
                case 6:
                    return (byte) 1;
                case 7:
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }

        static {
            zzm zzmVar = new zzm();
            zzpx = zzmVar;
            zzgs.zza((Class<zzm>) zzm.class, zzmVar);
        }
    }

    /* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.0.2 */
    public static final class zzn extends zzgs<zzn, zza> implements zzie {
        private static volatile zzil<zzn> zzbd;
        private static final zzn zzqc;
        private int zzbf;
        private zzd zzpy;
        private int zzpz;
        private zzh zzqa;
        private zzc zzqb;

        private zzn() {
        }

        /* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.0.2 */
        public static final class zza extends zzgs.zza<zzn, zza> implements zzie {
            private zza() {
                super(zzn.zzqc);
            }

            public final zza zza(zzd.zza zzaVar) {
                if (this.zzwi) {
                    zzfy();
                    this.zzwi = false;
                }
                ((zzn) this.zzwh).zza((zzd) ((zzgs) zzaVar.zzgc()));
                return this;
            }

            public final zza zzab(int i) {
                if (this.zzwi) {
                    zzfy();
                    this.zzwi = false;
                }
                ((zzn) this.zzwh).setId(i);
                return this;
            }

            public final zza zzb(zzh zzhVar) {
                if (this.zzwi) {
                    zzfy();
                    this.zzwi = false;
                }
                ((zzn) this.zzwh).zza(zzhVar);
                return this;
            }

            /* synthetic */ zza(zzdz zzdzVar) {
                this();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void zza(zzd zzdVar) {
            zzdVar.getClass();
            this.zzpy = zzdVar;
            this.zzbf |= 1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void setId(int i) {
            this.zzbf |= 2;
            this.zzpz = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void zza(zzh zzhVar) {
            zzhVar.getClass();
            this.zzqa = zzhVar;
            this.zzbf |= 4;
        }

        public static zza zzdg() {
            return zzqc.zzge();
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r1v13, types: [com.google.android.gms.internal.vision.zzgs$zzc, com.google.android.gms.internal.vision.zzil<com.google.android.gms.internal.vision.zzea$zzn>] */
        @Override // com.google.android.gms.internal.vision.zzgs
        protected final Object zza(int i, Object obj, Object obj2) {
            Object obj3;
            int i2 = zzdz.zzbe[i - 1];
            zzdz zzdzVar = null;
            switch (i2) {
                case 1:
                    return new zzn();
                case 2:
                    return new zza(zzdzVar);
                case 3:
                    return zza(zzqc, "\u0001\u0004\u0000\u0001\u0001\u0011\u0004\u0000\u0000\u0000\u0001ဉ\u0000\u0002င\u0001\u0010ဉ\u0002\u0011ဉ\u0003", new Object[]{"zzbf", "zzpy", "zzpz", "zzqa", "zzqb"});
                case 4:
                    return zzqc;
                case 5:
                    zzil<zzn> zzilVar = zzbd;
                    if (zzilVar != null) {
                        return zzilVar;
                    }
                    synchronized (zzn.class) {
                        zzil<zzn> zzilVar2 = zzbd;
                        obj3 = zzilVar2;
                        if (zzilVar2 == null) {
                            ?? zzcVar = new zzgs.zzc(zzqc);
                            zzbd = zzcVar;
                            obj3 = zzcVar;
                        }
                        break;
                    }
                    return obj3;
                case 6:
                    return (byte) 1;
                case 7:
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }

        static {
            zzn zznVar = new zzn();
            zzqc = zznVar;
            zzgs.zza((Class<zzn>) zzn.class, zznVar);
        }
    }

    /* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.0.2 */
    public static final class zzo extends zzgs<zzo, zza> implements zzie {
        private static volatile zzil<zzo> zzbd;
        private static final zzo zzqh;
        private int zzbf;
        private zze zzqd;
        private zzk zzqe;
        private zzi zzqf;
        private int zzqg;

        private zzo() {
        }

        /* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.0.2 */
        public static final class zza extends zzgs.zza<zzo, zza> implements zzie {
            private zza() {
                super(zzo.zzqh);
            }

            public final zza zza(zzk.zza zzaVar) {
                if (this.zzwi) {
                    zzfy();
                    this.zzwi = false;
                }
                ((zzo) this.zzwh).zza((zzk) ((zzgs) zzaVar.zzgc()));
                return this;
            }

            public final zza zzb(zzi zziVar) {
                if (this.zzwi) {
                    zzfy();
                    this.zzwi = false;
                }
                ((zzo) this.zzwh).zza(zziVar);
                return this;
            }

            /* synthetic */ zza(zzdz zzdzVar) {
                this();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void zza(zzk zzkVar) {
            zzkVar.getClass();
            this.zzqe = zzkVar;
            this.zzbf |= 2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void zza(zzi zziVar) {
            zziVar.getClass();
            this.zzqf = zziVar;
            this.zzbf |= 4;
        }

        public static zza zzdi() {
            return zzqh.zzge();
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r1v13, types: [com.google.android.gms.internal.vision.zzgs$zzc, com.google.android.gms.internal.vision.zzil<com.google.android.gms.internal.vision.zzea$zzo>] */
        @Override // com.google.android.gms.internal.vision.zzgs
        protected final Object zza(int i, Object obj, Object obj2) {
            Object obj3;
            int i2 = zzdz.zzbe[i - 1];
            zzdz zzdzVar = null;
            switch (i2) {
                case 1:
                    return new zzo();
                case 2:
                    return new zza(zzdzVar);
                case 3:
                    return zza(zzqh, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003ဉ\u0002\u0004င\u0003", new Object[]{"zzbf", "zzqd", "zzqe", "zzqf", "zzqg"});
                case 4:
                    return zzqh;
                case 5:
                    zzil<zzo> zzilVar = zzbd;
                    if (zzilVar != null) {
                        return zzilVar;
                    }
                    synchronized (zzo.class) {
                        zzil<zzo> zzilVar2 = zzbd;
                        obj3 = zzilVar2;
                        if (zzilVar2 == null) {
                            ?? zzcVar = new zzgs.zzc(zzqh);
                            zzbd = zzcVar;
                            obj3 = zzcVar;
                        }
                        break;
                    }
                    return obj3;
                case 6:
                    return (byte) 1;
                case 7:
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }

        static {
            zzo zzoVar = new zzo();
            zzqh = zzoVar;
            zzgs.zza((Class<zzo>) zzo.class, zzoVar);
        }
    }
}
