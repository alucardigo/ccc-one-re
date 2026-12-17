package com.google.android.gms.internal.firebase_ml;

import com.google.android.gms.internal.firebase_ml.zzwz;
import com.google.android.gms.internal.firebase_ml.zzwz.zzb;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: com.google.firebase:firebase-ml-common@@22.1.1 */
/* JADX INFO: loaded from: classes7.dex */
public abstract class zzwz<MessageType extends zzwz<MessageType, BuilderType>, BuilderType extends zzb<MessageType, BuilderType>> extends zzvl<MessageType, BuilderType> {
    private static Map<Object, zzwz<?, ?>> zzcll = new ConcurrentHashMap();
    protected zzzz zzclj = zzzz.zzwz();
    private int zzclk = -1;

    /* JADX INFO: compiled from: com.google.firebase:firebase-ml-common@@22.1.1 */
    public static class zza<T extends zzwz<T, ?>> extends zzvm<T> {
        private final T zzcln;

        public zza(T t) {
            this.zzcln = t;
        }
    }

    /* JADX INFO: compiled from: com.google.firebase:firebase-ml-common@@22.1.1 */
    public static class zze<ContainingType extends zzyk, Type> extends zzwm<ContainingType, Type> {
    }

    /* JADX INFO: compiled from: com.google.firebase:firebase-ml-common@@22.1.1 */
    static final class zzf implements zzwt<zzf> {
        @Override // com.google.android.gms.internal.firebase_ml.zzwt
        public final int zzd() {
            throw new NoSuchMethodError();
        }

        @Override // com.google.android.gms.internal.firebase_ml.zzwt
        public final zzaan zzui() {
            throw new NoSuchMethodError();
        }

        @Override // com.google.android.gms.internal.firebase_ml.zzwt
        public final zzaaq zzuj() {
            throw new NoSuchMethodError();
        }

        @Override // com.google.android.gms.internal.firebase_ml.zzwt
        public final boolean zzuk() {
            throw new NoSuchMethodError();
        }

        @Override // com.google.android.gms.internal.firebase_ml.zzwt
        public final boolean zzul() {
            throw new NoSuchMethodError();
        }

        @Override // com.google.android.gms.internal.firebase_ml.zzwt
        public final zzyn zza(zzyn zzynVar, zzyk zzykVar) {
            throw new NoSuchMethodError();
        }

        @Override // com.google.android.gms.internal.firebase_ml.zzwt
        public final zzyt zza(zzyt zzytVar, zzyt zzytVar2) {
            throw new NoSuchMethodError();
        }

        @Override // java.lang.Comparable
        public final /* synthetic */ int compareTo(Object obj) {
            throw new NoSuchMethodError();
        }
    }

    /* JADX INFO: compiled from: com.google.firebase:firebase-ml-common@@22.1.1 */
    public static final enum zzg {
        public static final int zzclt = 1;
        public static final int zzclu = 2;
        public static final int zzclv = 3;
        public static final int zzclw = 4;
        public static final int zzclx = 5;
        public static final int zzcly = 6;
        public static final int zzclz = 7;
        private static final /* synthetic */ int[] zzcma = {1, 2, 3, 4, 5, 6, 7};
        public static final int zzcmb = 1;
        public static final int zzcmc = 2;
        private static final /* synthetic */ int[] zzcmd = {1, 2};
        public static final int zzcme = 1;
        public static final int zzcmf = 2;
        private static final /* synthetic */ int[] zzcmg = {1, 2};

        public static int[] values$50KLMJ33DTMIUPRFDTJMOP9FE1P6UT3FC9QMCBQ7CLN6ASJ1EHIM8JB5EDPM2PR59HKN8P949LIN8Q3FCHA6UIBEEPNMMP9R0() {
            return (int[]) zzcma.clone();
        }
    }

    protected abstract Object zza(int i, Object obj, Object obj2);

    /* JADX INFO: compiled from: com.google.firebase:firebase-ml-common@@22.1.1 */
    public static abstract class zzc<MessageType extends zzc<MessageType, BuilderType>, BuilderType extends zzd<MessageType, BuilderType>> extends zzwz<MessageType, BuilderType> implements zzym {
        protected zzwr<zzf> zzclq = zzwr.zzud();

        final zzwr<zzf> zzvc() {
            if (this.zzclq.isImmutable()) {
                this.zzclq = (zzwr) this.zzclq.clone();
            }
            return this.zzclq;
        }
    }

    /* JADX INFO: compiled from: com.google.firebase:firebase-ml-common@@22.1.1 */
    public static abstract class zzd<MessageType extends zzc<MessageType, BuilderType>, BuilderType extends zzd<MessageType, BuilderType>> extends zzb<MessageType, BuilderType> implements zzym {
        protected zzd(MessageType messagetype) {
            super(messagetype);
        }

        @Override // com.google.android.gms.internal.firebase_ml.zzwz.zzb
        protected void zzux() {
            super.zzux();
            ((zzc) this.zzclo).zzclq = (zzwr) ((zzc) this.zzclo).zzclq.clone();
        }

        @Override // com.google.android.gms.internal.firebase_ml.zzwz.zzb
        /* JADX INFO: renamed from: zzuy */
        public /* synthetic */ zzwz zzva() {
            return (zzc) zzva();
        }

        @Override // com.google.android.gms.internal.firebase_ml.zzwz.zzb, com.google.android.gms.internal.firebase_ml.zzyn
        public /* synthetic */ zzyk zzva() {
            if (this.zzclp) {
                return (zzc) this.zzclo;
            }
            ((zzc) this.zzclo).zzclq.zztm();
            return (zzc) super.zzva();
        }
    }

    public String toString() {
        return zzyp.zza(this, super.toString());
    }

    public int hashCode() {
        if (this.zzchd != 0) {
            return this.zzchd;
        }
        this.zzchd = zzyz.zzwh().zzad(this).hashCode(this);
        return this.zzchd;
    }

    /* JADX INFO: compiled from: com.google.firebase:firebase-ml-common@@22.1.1 */
    public static abstract class zzb<MessageType extends zzwz<MessageType, BuilderType>, BuilderType extends zzb<MessageType, BuilderType>> extends zzvk<MessageType, BuilderType> {
        private final MessageType zzcln;
        protected MessageType zzclo;
        protected boolean zzclp = false;

        protected zzb(MessageType messagetype) {
            this.zzcln = messagetype;
            this.zzclo = (MessageType) messagetype.zza(zzg.zzclw, null, null);
        }

        protected void zzux() {
            MessageType messagetype = (MessageType) this.zzclo.zza(zzg.zzclw, null, null);
            zza(messagetype, this.zzclo);
            this.zzclo = messagetype;
        }

        @Override // com.google.android.gms.internal.firebase_ml.zzym
        public final boolean isInitialized() {
            return zzwz.zza(this.zzclo, false);
        }

        @Override // com.google.android.gms.internal.firebase_ml.zzyn
        /* JADX INFO: renamed from: zzuy, reason: merged with bridge method [inline-methods] */
        public MessageType zzva() {
            boolean z = this.zzclp;
            MessageType messagetype = this.zzclo;
            if (z) {
                return messagetype;
            }
            zzyz.zzwh().zzad(messagetype).zzq(messagetype);
            this.zzclp = true;
            return this.zzclo;
        }

        @Override // com.google.android.gms.internal.firebase_ml.zzyn
        /* JADX INFO: renamed from: zzuz, reason: merged with bridge method [inline-methods] */
        public final MessageType zzvb() {
            MessageType messagetype = (MessageType) zzva();
            if (messagetype.isInitialized()) {
                return messagetype;
            }
            throw new zzzx(messagetype);
        }

        @Override // com.google.android.gms.internal.firebase_ml.zzvk
        public final BuilderType zza(MessageType messagetype) {
            if (this.zzclp) {
                zzux();
                this.zzclp = false;
            }
            zza(this.zzclo, messagetype);
            return this;
        }

        private static void zza(MessageType messagetype, MessageType messagetype2) {
            zzyz.zzwh().zzad(messagetype).zze(messagetype, messagetype2);
        }

        @Override // com.google.android.gms.internal.firebase_ml.zzvk
        /* JADX INFO: renamed from: zztf */
        public final /* synthetic */ zzvk clone() {
            return (zzb) clone();
        }

        @Override // com.google.android.gms.internal.firebase_ml.zzym
        public final /* synthetic */ zzyk zzuv() {
            return this.zzcln;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.android.gms.internal.firebase_ml.zzvk
        public /* synthetic */ Object clone() throws CloneNotSupportedException {
            zzb zzbVar = (zzb) this.zzcln.zza(zzg.zzclx, null, null);
            zzbVar.zza((zzwz) zzva());
            return zzbVar;
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            return zzyz.zzwh().zzad(this).equals(this, (zzwz) obj);
        }
        return false;
    }

    protected final <MessageType extends zzwz<MessageType, BuilderType>, BuilderType extends zzb<MessageType, BuilderType>> BuilderType zzun() {
        return (BuilderType) zza(zzg.zzclx, (Object) null, (Object) null);
    }

    @Override // com.google.android.gms.internal.firebase_ml.zzym
    public final boolean isInitialized() {
        return zza(this, Boolean.TRUE.booleanValue());
    }

    @Override // com.google.android.gms.internal.firebase_ml.zzvl
    final int zzth() {
        return this.zzclk;
    }

    @Override // com.google.android.gms.internal.firebase_ml.zzvl
    final void zzcs(int i) {
        this.zzclk = i;
    }

    @Override // com.google.android.gms.internal.firebase_ml.zzyk
    public final void zzb(zzwi zzwiVar) throws IOException {
        zzyz.zzwh().zzad(this).zza(this, zzwl.zza(zzwiVar));
    }

    @Override // com.google.android.gms.internal.firebase_ml.zzyk
    public final int zzuo() {
        if (this.zzclk == -1) {
            this.zzclk = zzyz.zzwh().zzad(this).zzaa(this);
        }
        return this.zzclk;
    }

    static <T extends zzwz<?, ?>> T zzh(Class<T> cls) {
        T t = (T) zzcll.get(cls);
        if (t == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                t = (T) zzcll.get(cls);
            } catch (ClassNotFoundException e) {
                throw new IllegalStateException("Class initialization cannot fail.", e);
            }
        }
        if (t != null) {
            return t;
        }
        T t2 = (T) ((zzwz) zzaac.zzn(cls)).zza(zzg.zzcly, (Object) null, (Object) null);
        if (t2 == null) {
            throw new IllegalStateException();
        }
        zzcll.put(cls, t2);
        return t2;
    }

    protected static <T extends zzwz<?, ?>> void zza(Class<T> cls, T t) {
        zzcll.put(cls, t);
    }

    protected static Object zza(zzyk zzykVar, String str, Object[] objArr) {
        return new zzzb(zzykVar, str, objArr);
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

    protected static final <T extends zzwz<T, ?>> boolean zza(T t, boolean z) {
        byte bByteValue = ((Byte) t.zza(zzg.zzclt, null, null)).byteValue();
        if (bByteValue == 1) {
            return true;
        }
        if (bByteValue == 0) {
            return false;
        }
        boolean zZzac = zzyz.zzwh().zzad(t).zzac(t);
        if (z) {
            t.zza(zzg.zzclu, zZzac ? t : null, null);
        }
        return zZzac;
    }

    protected static zzxg zzup() {
        return zzxb.zzvd();
    }

    protected static zzxg zza(zzxg zzxgVar) {
        int size = zzxgVar.size();
        return zzxgVar.zzcv(size == 0 ? 10 : size << 1);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [com.google.android.gms.internal.firebase_ml.zzxi, com.google.android.gms.internal.firebase_ml.zzxy] */
    protected static zzxi zzuq() {
        return zzxy.zzvr();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [com.google.android.gms.internal.firebase_ml.zzwx, com.google.android.gms.internal.firebase_ml.zzxh] */
    protected static zzxh zzur() {
        return zzwx.zzum();
    }

    protected static <E> zzxl<E> zzus() {
        return zzyy.zzwg();
    }

    protected static <E> zzxl<E> zza(zzxl<E> zzxlVar) {
        int size = zzxlVar.size();
        return zzxlVar.zzcv(size == 0 ? 10 : size << 1);
    }

    private static <T extends zzwz<T, ?>> T zza(T t, byte[] bArr, int i, int i2, zzwo zzwoVar) throws zzxk {
        T t2 = (T) t.zza(zzg.zzclw, null, null);
        try {
            zzze zzzeVarZzad = zzyz.zzwh().zzad(t2);
            zzzeVarZzad.zza(t2, bArr, 0, i2, new zzvq(zzwoVar));
            zzzeVarZzad.zzq(t2);
            if (t2.zzchd == 0) {
                return t2;
            }
            throw new RuntimeException();
        } catch (IOException e) {
            if (e.getCause() instanceof zzxk) {
                throw ((zzxk) e.getCause());
            }
            throw new zzxk(e.getMessage()).zzg(t2);
        } catch (IndexOutOfBoundsException unused) {
            throw zzxk.zzve().zzg(t2);
        }
    }

    protected static <T extends zzwz<T, ?>> T zza(T t, byte[] bArr, zzwo zzwoVar) throws zzxk {
        T t2 = (T) zza(t, bArr, 0, bArr.length, zzwoVar);
        if (t2 == null || t2.isInitialized()) {
            return t2;
        }
        throw new zzxk(new zzzx(t2).getMessage()).zzg(t2);
    }

    @Override // com.google.android.gms.internal.firebase_ml.zzyk
    public final /* synthetic */ zzyn zzut() {
        zzb zzbVar = (zzb) zza(zzg.zzclx, (Object) null, (Object) null);
        zzbVar.zza(this);
        return zzbVar;
    }

    @Override // com.google.android.gms.internal.firebase_ml.zzyk
    public final /* synthetic */ zzyn zzuu() {
        return (zzb) zza(zzg.zzclx, (Object) null, (Object) null);
    }

    @Override // com.google.android.gms.internal.firebase_ml.zzym
    public final /* synthetic */ zzyk zzuv() {
        return (zzwz) zza(zzg.zzcly, (Object) null, (Object) null);
    }
}
