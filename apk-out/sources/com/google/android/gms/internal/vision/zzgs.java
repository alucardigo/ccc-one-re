package com.google.android.gms.internal.vision;

import com.google.android.gms.internal.vision.zzgs;
import com.google.android.gms.internal.vision.zzgs.zza;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.0.2 */
/* JADX INFO: loaded from: classes7.dex */
public abstract class zzgs<MessageType extends zzgs<MessageType, BuilderType>, BuilderType extends zza<MessageType, BuilderType>> extends zzet<MessageType, BuilderType> {
    private static Map<Object, zzgs<?, ?>> zzwl = new ConcurrentHashMap();
    protected zzjm zzwj = zzjm.zzig();
    private int zzwk = -1;

    /* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.0.2 */
    public static class zzc<T extends zzgs<T, ?>> extends zzey<T> {
        private final T zzwg;

        public zzc(T t) {
            this.zzwg = t;
        }
    }

    /* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.0.2 */
    public static final enum zzf {
        public static final int zzwr = 1;
        public static final int zzws = 2;
        public static final int zzwt = 3;
        public static final int zzwu = 4;
        public static final int zzwv = 5;
        public static final int zzww = 6;
        public static final int zzwx = 7;
        private static final /* synthetic */ int[] zzwy = {1, 2, 3, 4, 5, 6, 7};
        public static final int zzwz = 1;
        public static final int zzxa = 2;
        private static final /* synthetic */ int[] zzxb = {1, 2};
        public static final int zzxc = 1;
        public static final int zzxd = 2;
        private static final /* synthetic */ int[] zzxe = {1, 2};

        public static int[] values$50KLMJ33DTMIUPRFDTJMOP9FE1P6UT3FC9QMCBQ7CLN6ASJ1EHIM8JB5EDPM2PR59HKN8P949LIN8Q3FCHA6UIBEEPNMMP9R0() {
            return (int[]) zzwy.clone();
        }
    }

    protected abstract Object zza(int i, Object obj, Object obj2);

    /* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.0.2 */
    public static abstract class zzb<MessageType extends zze<MessageType, BuilderType>, BuilderType extends zzb<MessageType, BuilderType>> extends zza<MessageType, BuilderType> implements zzie {
        protected zzb(MessageType messagetype) {
            super(messagetype);
        }

        @Override // com.google.android.gms.internal.vision.zzgs.zza
        protected void zzfy() {
            super.zzfy();
            ((zze) this.zzwh).zzwq = (zzgi) ((zze) this.zzwh).zzwq.clone();
        }

        @Override // com.google.android.gms.internal.vision.zzgs.zza
        /* JADX INFO: renamed from: zzfz */
        public /* synthetic */ zzgs zzgb() {
            return (zze) zzgb();
        }

        @Override // com.google.android.gms.internal.vision.zzgs.zza, com.google.android.gms.internal.vision.zzib
        public /* synthetic */ zzic zzgb() {
            if (this.zzwi) {
                return (zze) this.zzwh;
            }
            ((zze) this.zzwh).zzwq.zzdp();
            return (zze) super.zzgb();
        }
    }

    /* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.0.2 */
    public static abstract class zze<MessageType extends zze<MessageType, BuilderType>, BuilderType extends zzb<MessageType, BuilderType>> extends zzgs<MessageType, BuilderType> implements zzie {
        protected zzgi<zzd> zzwq = zzgi.zzfn();

        final zzgi<zzd> zzgk() {
            if (this.zzwq.isImmutable()) {
                this.zzwq = (zzgi) this.zzwq.clone();
            }
            return this.zzwq;
        }

        /* JADX WARN: Type inference failed for: r0v7, types: [Type, java.util.ArrayList, java.util.List] */
        public final <Type> Type zzc(zzge<MessageType, Type> zzgeVar) {
            zzg zzgVarZza = zzgs.zza(zzgeVar);
            if (zzgVarZza.zzxf != ((zzgs) zzgd())) {
                throw new IllegalArgumentException("This extension is for a different message type.  Please make sure that you are not suppressing any generics type warnings.");
            }
            Type type = (Type) this.zzwq.zza(zzgVarZza.zzxh);
            if (type == null) {
                return zzgVarZza.zzgd;
            }
            if (zzgVarZza.zzxh.zzwo) {
                if (zzgVarZza.zzxh.zzwn.zzip() != zzkd.ENUM) {
                    return type;
                }
                ?? r0 = (Type) new ArrayList();
                Iterator it = ((List) type).iterator();
                while (it.hasNext()) {
                    r0.add(zzgVarZza.zzj(it.next()));
                }
                return r0;
            }
            return (Type) zzgVarZza.zzj(type);
        }
    }

    public String toString() {
        return zzid.zza(this, super.toString());
    }

    public int hashCode() {
        if (this.zzro != 0) {
            return this.zzro;
        }
        this.zzro = zzin.zzho().zzv(this).hashCode(this);
        return this.zzro;
    }

    /* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.0.2 */
    static final class zzd implements zzgk<zzd> {
        final zzka zzwn;
        final zzgv<?> zzwm = null;
        final int number = 202056002;
        final boolean zzwo = true;
        final boolean zzwp = false;

        zzd(zzgv<?> zzgvVar, int i, zzka zzkaVar, boolean z, boolean z2) {
            this.zzwn = zzkaVar;
        }

        @Override // com.google.android.gms.internal.vision.zzgk
        public final int zzag() {
            return this.number;
        }

        @Override // com.google.android.gms.internal.vision.zzgk
        public final zzka zzfs() {
            return this.zzwn;
        }

        @Override // com.google.android.gms.internal.vision.zzgk
        public final zzkd zzft() {
            return this.zzwn.zzip();
        }

        @Override // com.google.android.gms.internal.vision.zzgk
        public final boolean zzfu() {
            return this.zzwo;
        }

        @Override // com.google.android.gms.internal.vision.zzgk
        public final boolean zzfv() {
            return this.zzwp;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.android.gms.internal.vision.zzgk
        public final zzib zza(zzib zzibVar, zzic zzicVar) {
            return ((zza) zzibVar).zza((zzgs) zzicVar);
        }

        @Override // com.google.android.gms.internal.vision.zzgk
        public final zzih zza(zzih zzihVar, zzih zzihVar2) {
            throw new UnsupportedOperationException();
        }

        @Override // java.lang.Comparable
        public final /* synthetic */ int compareTo(Object obj) {
            return this.number - ((zzd) obj).number;
        }
    }

    /* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.0.2 */
    public static abstract class zza<MessageType extends zzgs<MessageType, BuilderType>, BuilderType extends zza<MessageType, BuilderType>> extends zzew<MessageType, BuilderType> {
        private final MessageType zzwg;
        protected MessageType zzwh;
        protected boolean zzwi = false;

        protected zza(MessageType messagetype) {
            this.zzwg = messagetype;
            this.zzwh = (MessageType) messagetype.zza(zzf.zzwu, null, null);
        }

        protected void zzfy() {
            MessageType messagetype = (MessageType) this.zzwh.zza(zzf.zzwu, null, null);
            zza(messagetype, this.zzwh);
            this.zzwh = messagetype;
        }

        @Override // com.google.android.gms.internal.vision.zzie
        public final boolean isInitialized() {
            return zzgs.zza(this.zzwh, false);
        }

        @Override // com.google.android.gms.internal.vision.zzib
        /* JADX INFO: renamed from: zzfz, reason: merged with bridge method [inline-methods] */
        public MessageType zzgb() {
            boolean z = this.zzwi;
            MessageType messagetype = this.zzwh;
            if (z) {
                return messagetype;
            }
            zzin.zzho().zzv(messagetype).zzh(messagetype);
            this.zzwi = true;
            return this.zzwh;
        }

        @Override // com.google.android.gms.internal.vision.zzib
        /* JADX INFO: renamed from: zzga, reason: merged with bridge method [inline-methods] */
        public final MessageType zzgc() {
            MessageType messagetype = (MessageType) zzgb();
            if (messagetype.isInitialized()) {
                return messagetype;
            }
            throw new zzjk(messagetype);
        }

        @Override // com.google.android.gms.internal.vision.zzew
        public final BuilderType zza(MessageType messagetype) {
            if (this.zzwi) {
                zzfy();
                this.zzwi = false;
            }
            zza(this.zzwh, messagetype);
            return this;
        }

        private static void zza(MessageType messagetype, MessageType messagetype2) {
            zzin.zzho().zzv(messagetype).zzd(messagetype, messagetype2);
        }

        private final BuilderType zzb(byte[] bArr, int i, int i2, zzgd zzgdVar) throws zzhc {
            if (this.zzwi) {
                zzfy();
                this.zzwi = false;
            }
            try {
                zzin.zzho().zzv(this.zzwh).zza(this.zzwh, bArr, 0, i2, new zzfb(zzgdVar));
                return this;
            } catch (zzhc e) {
                throw e;
            } catch (IOException e2) {
                throw new RuntimeException("Reading from byte array should not throw IOException.", e2);
            } catch (IndexOutOfBoundsException unused) {
                throw zzhc.zzgm();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        @Override // com.google.android.gms.internal.vision.zzew
        /* JADX INFO: renamed from: zzb, reason: merged with bridge method [inline-methods] */
        public final BuilderType zza(zzft zzftVar, zzgd zzgdVar) throws IOException {
            if (this.zzwi) {
                zzfy();
                this.zzwi = false;
            }
            try {
                zzin.zzho().zzv(this.zzwh).zza(this.zzwh, zzfy.zza(zzftVar), zzgdVar);
                return this;
            } catch (RuntimeException e) {
                if (e.getCause() instanceof IOException) {
                    throw ((IOException) e.getCause());
                }
                throw e;
            }
        }

        @Override // com.google.android.gms.internal.vision.zzew
        public final /* synthetic */ zzew zza(byte[] bArr, int i, int i2, zzgd zzgdVar) throws zzhc {
            return zzb(bArr, 0, i2, zzgdVar);
        }

        @Override // com.google.android.gms.internal.vision.zzew
        /* JADX INFO: renamed from: zzdn */
        public final /* synthetic */ zzew clone() {
            return (zza) clone();
        }

        @Override // com.google.android.gms.internal.vision.zzie
        public final /* synthetic */ zzic zzgd() {
            return this.zzwg;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.android.gms.internal.vision.zzew
        public /* synthetic */ Object clone() throws CloneNotSupportedException {
            zza zzaVar = (zza) this.zzwg.zza(zzf.zzwv, null, null);
            zzaVar.zza((zzgs) zzgb());
            return zzaVar;
        }
    }

    /* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.0.2 */
    public static class zzg<ContainingType extends zzic, Type> extends zzge<ContainingType, Type> {
        final Type zzgd;
        final ContainingType zzxf;
        final zzic zzxg;
        final zzd zzxh;

        zzg(ContainingType containingtype, Type type, zzic zzicVar, zzd zzdVar, Class cls) {
            if (containingtype == null) {
                throw new IllegalArgumentException("Null containingTypeDefaultInstance");
            }
            if (zzdVar.zzwn == zzka.zzacc && zzicVar == null) {
                throw new IllegalArgumentException("Null messageDefaultInstance");
            }
            this.zzxf = containingtype;
            this.zzgd = type;
            this.zzxg = zzicVar;
            this.zzxh = zzdVar;
        }

        final Object zzj(Object obj) {
            return this.zzxh.zzwn.zzip() == zzkd.ENUM ? this.zzxh.zzwm.zzh(((Integer) obj).intValue()) : obj;
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            return zzin.zzho().zzv(this).equals(this, (zzgs) obj);
        }
        return false;
    }

    protected final <MessageType extends zzgs<MessageType, BuilderType>, BuilderType extends zza<MessageType, BuilderType>> BuilderType zzge() {
        return (BuilderType) zza(zzf.zzwv, (Object) null, (Object) null);
    }

    @Override // com.google.android.gms.internal.vision.zzie
    public final boolean isInitialized() {
        return zza(this, Boolean.TRUE.booleanValue());
    }

    @Override // com.google.android.gms.internal.vision.zzet
    final int zzdl() {
        return this.zzwk;
    }

    @Override // com.google.android.gms.internal.vision.zzet
    final void zzae(int i) {
        this.zzwk = i;
    }

    @Override // com.google.android.gms.internal.vision.zzic
    public final void zzb(zzga zzgaVar) throws IOException {
        zzin.zzho().zzv(this).zza(this, zzgc.zza(zzgaVar));
    }

    @Override // com.google.android.gms.internal.vision.zzic
    public final int zzgf() {
        if (this.zzwk == -1) {
            this.zzwk = zzin.zzho().zzv(this).zzs(this);
        }
        return this.zzwk;
    }

    static <T extends zzgs<?, ?>> T zzd(Class<T> cls) {
        T t = (T) zzwl.get(cls);
        if (t == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                t = (T) zzwl.get(cls);
            } catch (ClassNotFoundException e) {
                throw new IllegalStateException("Class initialization cannot fail.", e);
            }
        }
        if (t != null) {
            return t;
        }
        T t2 = (T) ((zzgs) zzjp.zzh(cls)).zza(zzf.zzww, (Object) null, (Object) null);
        if (t2 == null) {
            throw new IllegalStateException();
        }
        zzwl.put(cls, t2);
        return t2;
    }

    protected static <T extends zzgs<?, ?>> void zza(Class<T> cls, T t) {
        zzwl.put(cls, t);
    }

    protected static Object zza(zzic zzicVar, String str, Object[] objArr) {
        return new zzip(zzicVar, str, objArr);
    }

    public static <ContainingType extends zzic, Type> zzg<ContainingType, Type> zza(ContainingType containingtype, zzic zzicVar, zzgv<?> zzgvVar, int i, zzka zzkaVar, boolean z, Class cls) {
        return new zzg<>(containingtype, Collections.EMPTY_LIST, zzicVar, new zzd(null, 202056002, zzkaVar, true, false), cls);
    }

    static Object zza(Method method, Object obj, Object... objArr) {
        try {
            return method.invoke(obj, objArr);
        } catch (IllegalAccessException e) {
            throw new RuntimeException("Couldn't use Java reflection to implement protocol message reflection.", e);
        } catch (InvocationTargetException e2) {
            Throwable cause = e2.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            if (cause instanceof Error) {
                throw ((Error) cause);
            }
            throw new RuntimeException("Unexpected exception thrown by generated accessor method.", cause);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static <MessageType extends zze<MessageType, BuilderType>, BuilderType extends zzb<MessageType, BuilderType>, T> zzg<MessageType, T> zza(zzge<MessageType, T> zzgeVar) {
        return (zzg) zzgeVar;
    }

    protected static final <T extends zzgs<T, ?>> boolean zza(T t, boolean z) {
        byte bByteValue = ((Byte) t.zza(zzf.zzwr, null, null)).byteValue();
        if (bByteValue == 1) {
            return true;
        }
        if (bByteValue == 0) {
            return false;
        }
        boolean zZzu = zzin.zzho().zzv(t).zzu(t);
        if (z) {
            t.zza(zzf.zzws, zZzu ? t : null, null);
        }
        return zZzu;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [com.google.android.gms.internal.vision.zzgu, com.google.android.gms.internal.vision.zzgx] */
    protected static zzgx zzgg() {
        return zzgu.zzgl();
    }

    protected static <E> zzgz<E> zzgh() {
        return zziq.zzhr();
    }

    protected static <E> zzgz<E> zza(zzgz<E> zzgzVar) {
        int size = zzgzVar.size();
        return zzgzVar.zzah(size == 0 ? 10 : size << 1);
    }

    private static <T extends zzgs<T, ?>> T zza(T t, byte[] bArr, int i, int i2, zzgd zzgdVar) throws zzhc {
        T t2 = (T) t.zza(zzf.zzwu, null, null);
        try {
            zzir zzirVarZzv = zzin.zzho().zzv(t2);
            zzirVarZzv.zza(t2, bArr, 0, i2, new zzfb(zzgdVar));
            zzirVarZzv.zzh(t2);
            if (t2.zzro == 0) {
                return t2;
            }
            throw new RuntimeException();
        } catch (IOException e) {
            if (e.getCause() instanceof zzhc) {
                throw ((zzhc) e.getCause());
            }
            throw new zzhc(e.getMessage()).zzg(t2);
        } catch (IndexOutOfBoundsException unused) {
            throw zzhc.zzgm().zzg(t2);
        }
    }

    private static <T extends zzgs<T, ?>> T zzb(T t) throws zzhc {
        if (t == null || t.isInitialized()) {
            return t;
        }
        throw new zzhc(new zzjk(t).getMessage()).zzg(t);
    }

    protected static <T extends zzgs<T, ?>> T zza(T t, byte[] bArr) throws zzhc {
        return (T) zzb(zza(t, bArr, 0, bArr.length, zzgd.zzfl()));
    }

    protected static <T extends zzgs<T, ?>> T zza(T t, byte[] bArr, zzgd zzgdVar) throws zzhc {
        return (T) zzb(zza(t, bArr, 0, bArr.length, zzgdVar));
    }

    @Override // com.google.android.gms.internal.vision.zzic
    public final /* synthetic */ zzib zzgi() {
        zza zzaVar = (zza) zza(zzf.zzwv, (Object) null, (Object) null);
        zzaVar.zza(this);
        return zzaVar;
    }

    @Override // com.google.android.gms.internal.vision.zzic
    public final /* synthetic */ zzib zzgj() {
        return (zza) zza(zzf.zzwv, (Object) null, (Object) null);
    }

    @Override // com.google.android.gms.internal.vision.zzie
    public final /* synthetic */ zzic zzgd() {
        return (zzgs) zza(zzf.zzww, (Object) null, (Object) null);
    }
}
