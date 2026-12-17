package com.google.android.gms.internal.vision;

import androidx.compose.runtime.composer.linkbuffer.GroupFlagsKt;
import java.io.IOException;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.0.2 */
/* JADX INFO: loaded from: classes7.dex */
final class zzig<T> implements zzir<T> {
    private static final int[] zzyy = new int[0];
    private static final Unsafe zzyz = zzjp.zzil();
    private final int[] zzza;
    private final Object[] zzzb;
    private final int zzzc;
    private final int zzzd;
    private final zzic zzze;
    private final boolean zzzf;
    private final boolean zzzg;
    private final boolean zzzh;
    private final boolean zzzi;
    private final int[] zzzj;
    private final int zzzk;
    private final int zzzl;
    private final zzik zzzm;
    private final zzhm zzzn;
    private final zzjj<?, ?> zzzo;
    private final zzgf<?> zzzp;
    private final zzhv zzzq;

    private zzig(int[] iArr, Object[] objArr, int i, int i2, zzic zzicVar, boolean z, boolean z2, int[] iArr2, int i3, int i4, zzik zzikVar, zzhm zzhmVar, zzjj<?, ?> zzjjVar, zzgf<?> zzgfVar, zzhv zzhvVar) {
        this.zzza = iArr;
        this.zzzb = objArr;
        this.zzzc = i;
        this.zzzd = i2;
        this.zzzg = zzicVar instanceof zzgs;
        this.zzzh = z;
        this.zzzf = zzgfVar != null && zzgfVar.zze(zzicVar);
        this.zzzi = false;
        this.zzzj = iArr2;
        this.zzzk = i3;
        this.zzzl = i4;
        this.zzzm = zzikVar;
        this.zzzn = zzhmVar;
        this.zzzo = zzjjVar;
        this.zzzp = zzgfVar;
        this.zzze = zzicVar;
        this.zzzq = zzhvVar;
    }

    private static boolean zzbs(int i) {
        return (i & GroupFlagsKt.HasMovableContentFlag) != 0;
    }

    /* JADX WARN: Code duplicated, block: B:125:0x0273  */
    /* JADX WARN: Code duplicated, block: B:126:0x0276  */
    /* JADX WARN: Code duplicated, block: B:129:0x0290  */
    /* JADX WARN: Code duplicated, block: B:130:0x0293  */
    /* JADX WARN: Code duplicated, block: B:178:0x037f  */
    static <T> zzig<T> zza(Class<T> cls, zzia zziaVar, zzik zzikVar, zzhm zzhmVar, zzjj<?, ?> zzjjVar, zzgf<?> zzgfVar, zzhv zzhvVar) {
        int i;
        int iCharAt;
        int iCharAt2;
        int iCharAt3;
        int iCharAt4;
        int i2;
        int i3;
        int[] iArr;
        int i4;
        char cCharAt;
        int i5;
        char cCharAt2;
        int i6;
        char cCharAt3;
        int i7;
        char cCharAt4;
        int i8;
        char cCharAt5;
        int i9;
        char cCharAt6;
        int i10;
        char cCharAt7;
        int i11;
        char cCharAt8;
        int i12;
        int i13;
        int i14;
        int iObjectFieldOffset;
        int iObjectFieldOffset2;
        int i15;
        int i16;
        int i17;
        Field fieldZza;
        char cCharAt9;
        int i18;
        int i19;
        Object obj;
        Field fieldZza2;
        int i20;
        Object obj2;
        Field fieldZza3;
        int i21;
        char cCharAt10;
        int i22;
        char cCharAt11;
        int i23;
        int i24;
        char cCharAt12;
        int i25;
        char cCharAt13;
        if (zziaVar instanceof zzip) {
            zzip zzipVar = (zzip) zziaVar;
            int i26 = 0;
            boolean z = zzipVar.zzhi() == zzgs.zzf.zzxa;
            String strZzhp = zzipVar.zzhp();
            int length = strZzhp.length();
            if (strZzhp.charAt(0) >= 55296) {
                int i27 = 1;
                while (true) {
                    i = i27 + 1;
                    if (strZzhp.charAt(i27) < 55296) {
                        break;
                    }
                    i27 = i;
                }
            } else {
                i = 1;
            }
            int i28 = i + 1;
            int iCharAt5 = strZzhp.charAt(i);
            if (iCharAt5 >= 55296) {
                int i29 = iCharAt5 & 8191;
                int i30 = 13;
                while (true) {
                    i25 = i28 + 1;
                    cCharAt13 = strZzhp.charAt(i28);
                    if (cCharAt13 < 55296) {
                        break;
                    }
                    i29 |= (cCharAt13 & 8191) << i30;
                    i30 += 13;
                    i28 = i25;
                }
                iCharAt5 = i29 | (cCharAt13 << i30);
                i28 = i25;
            }
            if (iCharAt5 == 0) {
                iCharAt = 0;
                iCharAt2 = 0;
                iCharAt3 = 0;
                i2 = 0;
                iCharAt4 = 0;
                iArr = zzyy;
                i3 = 0;
            } else {
                int i31 = i28 + 1;
                int iCharAt6 = strZzhp.charAt(i28);
                if (iCharAt6 >= 55296) {
                    int i32 = iCharAt6 & 8191;
                    int i33 = 13;
                    while (true) {
                        i11 = i31 + 1;
                        cCharAt8 = strZzhp.charAt(i31);
                        if (cCharAt8 < 55296) {
                            break;
                        }
                        i32 |= (cCharAt8 & 8191) << i33;
                        i33 += 13;
                        i31 = i11;
                    }
                    iCharAt6 = i32 | (cCharAt8 << i33);
                    i31 = i11;
                }
                int i34 = i31 + 1;
                int iCharAt7 = strZzhp.charAt(i31);
                if (iCharAt7 >= 55296) {
                    int i35 = iCharAt7 & 8191;
                    int i36 = 13;
                    while (true) {
                        i10 = i34 + 1;
                        cCharAt7 = strZzhp.charAt(i34);
                        if (cCharAt7 < 55296) {
                            break;
                        }
                        i35 |= (cCharAt7 & 8191) << i36;
                        i36 += 13;
                        i34 = i10;
                    }
                    iCharAt7 = i35 | (cCharAt7 << i36);
                    i34 = i10;
                }
                int i37 = i34 + 1;
                iCharAt = strZzhp.charAt(i34);
                if (iCharAt >= 55296) {
                    int i38 = iCharAt & 8191;
                    int i39 = 13;
                    while (true) {
                        i9 = i37 + 1;
                        cCharAt6 = strZzhp.charAt(i37);
                        if (cCharAt6 < 55296) {
                            break;
                        }
                        i38 |= (cCharAt6 & 8191) << i39;
                        i39 += 13;
                        i37 = i9;
                    }
                    iCharAt = i38 | (cCharAt6 << i39);
                    i37 = i9;
                }
                int i40 = i37 + 1;
                iCharAt2 = strZzhp.charAt(i37);
                if (iCharAt2 >= 55296) {
                    int i41 = iCharAt2 & 8191;
                    int i42 = 13;
                    while (true) {
                        i8 = i40 + 1;
                        cCharAt5 = strZzhp.charAt(i40);
                        if (cCharAt5 < 55296) {
                            break;
                        }
                        i41 |= (cCharAt5 & 8191) << i42;
                        i42 += 13;
                        i40 = i8;
                    }
                    iCharAt2 = i41 | (cCharAt5 << i42);
                    i40 = i8;
                }
                int i43 = i40 + 1;
                iCharAt3 = strZzhp.charAt(i40);
                if (iCharAt3 >= 55296) {
                    int i44 = iCharAt3 & 8191;
                    int i45 = 13;
                    while (true) {
                        i7 = i43 + 1;
                        cCharAt4 = strZzhp.charAt(i43);
                        if (cCharAt4 < 55296) {
                            break;
                        }
                        i44 |= (cCharAt4 & 8191) << i45;
                        i45 += 13;
                        i43 = i7;
                    }
                    iCharAt3 = i44 | (cCharAt4 << i45);
                    i43 = i7;
                }
                int i46 = i43 + 1;
                int iCharAt8 = strZzhp.charAt(i43);
                if (iCharAt8 >= 55296) {
                    int i47 = iCharAt8 & 8191;
                    int i48 = 13;
                    while (true) {
                        i6 = i46 + 1;
                        cCharAt3 = strZzhp.charAt(i46);
                        if (cCharAt3 < 55296) {
                            break;
                        }
                        i47 |= (cCharAt3 & 8191) << i48;
                        i48 += 13;
                        i46 = i6;
                    }
                    iCharAt8 = i47 | (cCharAt3 << i48);
                    i46 = i6;
                }
                int i49 = i46 + 1;
                int iCharAt9 = strZzhp.charAt(i46);
                if (iCharAt9 >= 55296) {
                    int i50 = iCharAt9 & 8191;
                    int i51 = 13;
                    while (true) {
                        i5 = i49 + 1;
                        cCharAt2 = strZzhp.charAt(i49);
                        if (cCharAt2 < 55296) {
                            break;
                        }
                        i50 |= (cCharAt2 & 8191) << i51;
                        i51 += 13;
                        i49 = i5;
                    }
                    iCharAt9 = i50 | (cCharAt2 << i51);
                    i49 = i5;
                }
                int i52 = i49 + 1;
                iCharAt4 = strZzhp.charAt(i49);
                if (iCharAt4 >= 55296) {
                    int i53 = iCharAt4 & 8191;
                    int i54 = i52;
                    int i55 = 13;
                    while (true) {
                        i4 = i54 + 1;
                        cCharAt = strZzhp.charAt(i54);
                        if (cCharAt < 55296) {
                            break;
                        }
                        i53 |= (cCharAt & 8191) << i55;
                        i55 += 13;
                        i54 = i4;
                    }
                    iCharAt4 = i53 | (cCharAt << i55);
                    i52 = i4;
                }
                int[] iArr2 = new int[iCharAt4 + iCharAt8 + iCharAt9];
                i2 = (iCharAt6 << 1) + iCharAt7;
                i3 = iCharAt8;
                iArr = iArr2;
                i26 = iCharAt6;
                i28 = i52;
            }
            Unsafe unsafe = zzyz;
            Object[] objArrZzhq = zzipVar.zzhq();
            Class<?> cls2 = zzipVar.zzhk().getClass();
            int[] iArr3 = new int[iCharAt3 * 3];
            Object[] objArr = new Object[iCharAt3 << 1];
            int i56 = i3 + iCharAt4;
            int i57 = i56;
            int i58 = iCharAt4;
            int i59 = 0;
            int i60 = 0;
            while (i28 < length) {
                int i61 = i28 + 1;
                int iCharAt10 = strZzhp.charAt(i28);
                zzip zzipVar2 = zzipVar;
                if (iCharAt10 >= 55296) {
                    int i62 = iCharAt10 & 8191;
                    int i63 = i61;
                    int i64 = 13;
                    while (true) {
                        i24 = i63 + 1;
                        cCharAt12 = strZzhp.charAt(i63);
                        i12 = length;
                        if (cCharAt12 < 55296) {
                            break;
                        }
                        i62 |= (cCharAt12 & 8191) << i64;
                        i64 += 13;
                        i63 = i24;
                        length = i12;
                    }
                    iCharAt10 = i62 | (cCharAt12 << i64);
                    i13 = i24;
                } else {
                    i12 = length;
                    i13 = i61;
                }
                int i65 = i13 + 1;
                int iCharAt11 = strZzhp.charAt(i13);
                if (iCharAt11 >= 55296) {
                    int i66 = iCharAt11 & 8191;
                    int i67 = i65;
                    int i68 = 13;
                    while (true) {
                        i22 = i67 + 1;
                        cCharAt11 = strZzhp.charAt(i67);
                        i23 = i66;
                        if (cCharAt11 < 55296) {
                            break;
                        }
                        i66 = i23 | ((cCharAt11 & 8191) << i68);
                        i68 += 13;
                        i67 = i22;
                    }
                    iCharAt11 = i23 | (cCharAt11 << i68);
                    i14 = i22;
                } else {
                    i14 = i65;
                }
                int i69 = i26;
                int i70 = iCharAt11 & 255;
                int i71 = iCharAt10;
                if ((iCharAt11 & 1024) != 0) {
                    iArr[i59] = i60;
                    i59++;
                }
                int[] iArr4 = iArr3;
                if (i70 >= 51) {
                    int i72 = i14 + 1;
                    int iCharAt12 = strZzhp.charAt(i14);
                    char c = 55296;
                    if (iCharAt12 >= 55296) {
                        int i73 = iCharAt12 & 8191;
                        int i74 = 13;
                        while (true) {
                            i21 = i72 + 1;
                            cCharAt10 = strZzhp.charAt(i72);
                            if (cCharAt10 < c) {
                                break;
                            }
                            i73 |= (cCharAt10 & 8191) << i74;
                            i74 += 13;
                            i72 = i21;
                            c = 55296;
                        }
                        iCharAt12 = i73 | (cCharAt10 << i74);
                        i72 = i21;
                    }
                    int i75 = i70 - 51;
                    int i76 = iCharAt12;
                    if (i75 == 9 || i75 == 17) {
                        i18 = i2 + 1;
                        objArr[((i60 / 3) << 1) + 1] = objArrZzhq[i2];
                    } else {
                        if (i75 == 12 && !z) {
                            i18 = i2 + 1;
                            objArr[((i60 / 3) << 1) + 1] = objArrZzhq[i2];
                        }
                        i19 = i76 << 1;
                        obj = objArrZzhq[i19];
                        if (obj instanceof Field) {
                            fieldZza2 = (Field) obj;
                        } else {
                            fieldZza2 = zza(cls2, (String) obj);
                            objArrZzhq[i19] = fieldZza2;
                        }
                        int i77 = i72;
                        int iObjectFieldOffset3 = (int) unsafe.objectFieldOffset(fieldZza2);
                        i20 = i19 + 1;
                        obj2 = objArrZzhq[i20];
                        if (obj2 instanceof Field) {
                            fieldZza3 = (Field) obj2;
                        } else {
                            fieldZza3 = zza(cls2, (String) obj2);
                            objArrZzhq[i20] = fieldZza3;
                        }
                        strZzhp = strZzhp;
                        iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldZza3);
                        i17 = iObjectFieldOffset3;
                        i16 = 0;
                        i15 = i77;
                    }
                    i2 = i18;
                    i19 = i76 << 1;
                    obj = objArrZzhq[i19];
                    if (obj instanceof Field) {
                        fieldZza2 = (Field) obj;
                    } else {
                        fieldZza2 = zza(cls2, (String) obj);
                        objArrZzhq[i19] = fieldZza2;
                    }
                    int i78 = i72;
                    int iObjectFieldOffset4 = (int) unsafe.objectFieldOffset(fieldZza2);
                    i20 = i19 + 1;
                    obj2 = objArrZzhq[i20];
                    if (obj2 instanceof Field) {
                        fieldZza3 = (Field) obj2;
                    } else {
                        fieldZza3 = zza(cls2, (String) obj2);
                        objArrZzhq[i20] = fieldZza3;
                    }
                    strZzhp = strZzhp;
                    iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldZza3);
                    i17 = iObjectFieldOffset4;
                    i16 = 0;
                    i15 = i78;
                } else {
                    int i79 = i2 + 1;
                    Field fieldZza4 = zza(cls2, (String) objArrZzhq[i2]);
                    if (i70 == 9 || i70 == 17) {
                        objArr[((i60 / 3) << 1) + 1] = fieldZza4.getType();
                    } else {
                        if (i70 == 27 || i70 == 49) {
                            i2 += 2;
                            objArr[((i60 / 3) << 1) + 1] = objArrZzhq[i79];
                        } else if (i70 == 12 || i70 == 30 || i70 == 44) {
                            if (!z) {
                                i2 += 2;
                                objArr[((i60 / 3) << 1) + 1] = objArrZzhq[i79];
                            }
                        } else if (i70 == 50) {
                            int i80 = i58 + 1;
                            iArr[i58] = i60;
                            int i81 = (i60 / 3) << 1;
                            int i82 = i2 + 2;
                            objArr[i81] = objArrZzhq[i79];
                            if ((iCharAt11 & 2048) != 0) {
                                objArr[i81 + 1] = objArrZzhq[i82];
                                i2 += 3;
                            } else {
                                i2 = i82;
                            }
                            i58 = i80;
                        }
                        iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldZza4);
                        if ((iCharAt11 & 4096) == 4096 || i70 > 17) {
                            iObjectFieldOffset2 = 1048575;
                            i15 = i14;
                            i16 = 0;
                        } else {
                            int i83 = i14 + 1;
                            int iCharAt13 = strZzhp.charAt(i14);
                            if (iCharAt13 >= 55296) {
                                int i84 = iCharAt13 & 8191;
                                int i85 = 13;
                                while (true) {
                                    i15 = i83 + 1;
                                    cCharAt9 = strZzhp.charAt(i83);
                                    if (cCharAt9 < 55296) {
                                        break;
                                    }
                                    i84 |= (cCharAt9 & 8191) << i85;
                                    i85 += 13;
                                    i83 = i15;
                                }
                                iCharAt13 = i84 | (cCharAt9 << i85);
                            } else {
                                i15 = i83;
                            }
                            int i86 = (i69 << 1) + (iCharAt13 / 32);
                            Object obj3 = objArrZzhq[i86];
                            if (obj3 instanceof Field) {
                                fieldZza = (Field) obj3;
                            } else {
                                fieldZza = zza(cls2, (String) obj3);
                                objArrZzhq[i86] = fieldZza;
                            }
                            iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldZza);
                            i16 = iCharAt13 % 32;
                        }
                        if (i70 >= 18 && i70 <= 49) {
                            iArr[i57] = iObjectFieldOffset;
                            i57++;
                        }
                        i17 = iObjectFieldOffset;
                    }
                    i2 = i79;
                    iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldZza4);
                    if ((iCharAt11 & 4096) == 4096) {
                        iObjectFieldOffset2 = 1048575;
                        i15 = i14;
                        i16 = 0;
                    } else {
                        iObjectFieldOffset2 = 1048575;
                        i15 = i14;
                        i16 = 0;
                    }
                    if (i70 >= 18) {
                        iArr[i57] = iObjectFieldOffset;
                        i57++;
                    }
                    i17 = iObjectFieldOffset;
                }
                int i87 = i60 + 1;
                iArr4[i60] = i71;
                int i88 = i60 + 2;
                int i89 = iObjectFieldOffset2;
                iArr4[i87] = ((iCharAt11 & 256) != 0 ? 268435456 : 0) | ((iCharAt11 & 512) != 0 ? GroupFlagsKt.HasMovableContentFlag : 0) | (i70 << 20) | i17;
                i60 += 3;
                iArr4[i88] = (i16 << 20) | i89;
                i26 = i69;
                zzipVar = zzipVar2;
                length = i12;
                i28 = i15;
                iArr3 = iArr4;
                strZzhp = strZzhp;
            }
            return new zzig<>(iArr3, objArr, iCharAt, iCharAt2, zzipVar.zzhk(), z, false, iArr, iCharAt4, i56, zzikVar, zzhmVar, zzjjVar, zzgfVar, zzhvVar);
        }
        ((zzjg) zziaVar).zzhi();
        int i90 = zzgs.zzf.zzxa;
        throw new NoSuchMethodError();
    }

    private static Field zza(Class<?> cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (NoSuchFieldException unused) {
            Field[] declaredFields = cls.getDeclaredFields();
            for (Field field : declaredFields) {
                if (str.equals(field.getName())) {
                    return field;
                }
            }
            String name = cls.getName();
            String string = Arrays.toString(declaredFields);
            StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 40 + String.valueOf(name).length() + String.valueOf(string).length());
            sb.append("Field ");
            sb.append(str);
            sb.append(" for ");
            sb.append(name);
            sb.append(" not found. Known fields are ");
            sb.append(string);
            throw new RuntimeException(sb.toString());
        }
    }

    @Override // com.google.android.gms.internal.vision.zzir
    public final T newInstance() {
        return (T) this.zzzm.newInstance(this.zzze);
    }

    /* JADX WARN: Code duplicated, block: B:104:0x01c1  */
    @Override // com.google.android.gms.internal.vision.zzir
    public final boolean equals(T t, T t2) {
        int length = this.zzza.length;
        int i = 0;
        while (true) {
            boolean zZze = true;
            if (i < length) {
                int iZzbq = zzbq(i);
                long j = iZzbq & 1048575;
                switch ((iZzbq & 267386880) >>> 20) {
                    case 0:
                        if (!zzc(t, t2, i) || Double.doubleToLongBits(zzjp.zzo(t, j)) != Double.doubleToLongBits(zzjp.zzo(t2, j))) {
                            zZze = false;
                        }
                        break;
                    case 1:
                        if (!zzc(t, t2, i) || Float.floatToIntBits(zzjp.zzn(t, j)) != Float.floatToIntBits(zzjp.zzn(t2, j))) {
                            zZze = false;
                        }
                        break;
                    case 2:
                        if (!zzc(t, t2, i) || zzjp.zzl(t, j) != zzjp.zzl(t2, j)) {
                            zZze = false;
                        }
                        break;
                    case 3:
                        if (!zzc(t, t2, i) || zzjp.zzl(t, j) != zzjp.zzl(t2, j)) {
                            zZze = false;
                        }
                        break;
                    case 4:
                        if (!zzc(t, t2, i) || zzjp.zzk(t, j) != zzjp.zzk(t2, j)) {
                            zZze = false;
                        }
                        break;
                    case 5:
                        if (!zzc(t, t2, i) || zzjp.zzl(t, j) != zzjp.zzl(t2, j)) {
                            zZze = false;
                        }
                        break;
                    case 6:
                        if (!zzc(t, t2, i) || zzjp.zzk(t, j) != zzjp.zzk(t2, j)) {
                            zZze = false;
                        }
                        break;
                    case 7:
                        if (!zzc(t, t2, i) || zzjp.zzm(t, j) != zzjp.zzm(t2, j)) {
                            zZze = false;
                        }
                        break;
                    case 8:
                        if (!zzc(t, t2, i) || !zzit.zze(zzjp.zzp(t, j), zzjp.zzp(t2, j))) {
                            zZze = false;
                        }
                        break;
                    case 9:
                        if (!zzc(t, t2, i) || !zzit.zze(zzjp.zzp(t, j), zzjp.zzp(t2, j))) {
                            zZze = false;
                        }
                        break;
                    case 10:
                        if (!zzc(t, t2, i) || !zzit.zze(zzjp.zzp(t, j), zzjp.zzp(t2, j))) {
                            zZze = false;
                        }
                        break;
                    case 11:
                        if (!zzc(t, t2, i) || zzjp.zzk(t, j) != zzjp.zzk(t2, j)) {
                            zZze = false;
                        }
                        break;
                    case 12:
                        if (!zzc(t, t2, i) || zzjp.zzk(t, j) != zzjp.zzk(t2, j)) {
                            zZze = false;
                        }
                        break;
                    case 13:
                        if (!zzc(t, t2, i) || zzjp.zzk(t, j) != zzjp.zzk(t2, j)) {
                            zZze = false;
                        }
                        break;
                    case 14:
                        if (!zzc(t, t2, i) || zzjp.zzl(t, j) != zzjp.zzl(t2, j)) {
                            zZze = false;
                        }
                        break;
                    case 15:
                        if (!zzc(t, t2, i) || zzjp.zzk(t, j) != zzjp.zzk(t2, j)) {
                            zZze = false;
                        }
                        break;
                    case 16:
                        if (!zzc(t, t2, i) || zzjp.zzl(t, j) != zzjp.zzl(t2, j)) {
                            zZze = false;
                        }
                        break;
                    case 17:
                        if (!zzc(t, t2, i) || !zzit.zze(zzjp.zzp(t, j), zzjp.zzp(t2, j))) {
                            zZze = false;
                        }
                        break;
                    case 18:
                    case 19:
                    case 20:
                    case 21:
                    case 22:
                    case 23:
                    case 24:
                    case 25:
                    case 26:
                    case 27:
                    case 28:
                    case 29:
                    case 30:
                    case 31:
                    case 32:
                    case 33:
                    case 34:
                    case 35:
                    case 36:
                    case 37:
                    case 38:
                    case 39:
                    case 40:
                    case 41:
                    case 42:
                    case 43:
                    case 44:
                    case 45:
                    case 46:
                    case 47:
                    case 48:
                    case 49:
                        zZze = zzit.zze(zzjp.zzp(t, j), zzjp.zzp(t2, j));
                        break;
                    case 50:
                        zZze = zzit.zze(zzjp.zzp(t, j), zzjp.zzp(t2, j));
                        break;
                    case 51:
                    case 52:
                    case 53:
                    case 54:
                    case 55:
                    case 56:
                    case 57:
                    case 58:
                    case 59:
                    case 60:
                    case 61:
                    case 62:
                    case 63:
                    case 64:
                    case 65:
                    case 66:
                    case 67:
                    case 68:
                        long jZzbr = zzbr(i) & 1048575;
                        if (zzjp.zzk(t, jZzbr) != zzjp.zzk(t2, jZzbr) || !zzit.zze(zzjp.zzp(t, j), zzjp.zzp(t2, j))) {
                            zZze = false;
                        }
                        break;
                }
                if (!zZze) {
                    return false;
                }
                i += 3;
            } else {
                if (!this.zzzo.zzw(t).equals(this.zzzo.zzw(t2))) {
                    return false;
                }
                if (this.zzzf) {
                    return this.zzzp.zzf(t).equals(this.zzzp.zzf(t2));
                }
                return true;
            }
        }
    }

    @Override // com.google.android.gms.internal.vision.zzir
    public final int hashCode(T t) {
        int i;
        int iZzab;
        int length = this.zzza.length;
        int i2 = 0;
        for (int i3 = 0; i3 < length; i3 += 3) {
            int iZzbq = zzbq(i3);
            int i4 = this.zzza[i3];
            long j = 1048575 & iZzbq;
            int iHashCode = 37;
            switch ((iZzbq & 267386880) >>> 20) {
                case 0:
                    i = i2 * 53;
                    iZzab = zzgt.zzab(Double.doubleToLongBits(zzjp.zzo(t, j)));
                    i2 = i + iZzab;
                    break;
                case 1:
                    i = i2 * 53;
                    iZzab = Float.floatToIntBits(zzjp.zzn(t, j));
                    i2 = i + iZzab;
                    break;
                case 2:
                    i = i2 * 53;
                    iZzab = zzgt.zzab(zzjp.zzl(t, j));
                    i2 = i + iZzab;
                    break;
                case 3:
                    i = i2 * 53;
                    iZzab = zzgt.zzab(zzjp.zzl(t, j));
                    i2 = i + iZzab;
                    break;
                case 4:
                    i = i2 * 53;
                    iZzab = zzjp.zzk(t, j);
                    i2 = i + iZzab;
                    break;
                case 5:
                    i = i2 * 53;
                    iZzab = zzgt.zzab(zzjp.zzl(t, j));
                    i2 = i + iZzab;
                    break;
                case 6:
                    i = i2 * 53;
                    iZzab = zzjp.zzk(t, j);
                    i2 = i + iZzab;
                    break;
                case 7:
                    i = i2 * 53;
                    iZzab = zzgt.zzm(zzjp.zzm(t, j));
                    i2 = i + iZzab;
                    break;
                case 8:
                    i = i2 * 53;
                    iZzab = ((String) zzjp.zzp(t, j)).hashCode();
                    i2 = i + iZzab;
                    break;
                case 9:
                    Object objZzp = zzjp.zzp(t, j);
                    if (objZzp != null) {
                        iHashCode = objZzp.hashCode();
                    }
                    i2 = (i2 * 53) + iHashCode;
                    break;
                case 10:
                    i = i2 * 53;
                    iZzab = zzjp.zzp(t, j).hashCode();
                    i2 = i + iZzab;
                    break;
                case 11:
                    i = i2 * 53;
                    iZzab = zzjp.zzk(t, j);
                    i2 = i + iZzab;
                    break;
                case 12:
                    i = i2 * 53;
                    iZzab = zzjp.zzk(t, j);
                    i2 = i + iZzab;
                    break;
                case 13:
                    i = i2 * 53;
                    iZzab = zzjp.zzk(t, j);
                    i2 = i + iZzab;
                    break;
                case 14:
                    i = i2 * 53;
                    iZzab = zzgt.zzab(zzjp.zzl(t, j));
                    i2 = i + iZzab;
                    break;
                case 15:
                    i = i2 * 53;
                    iZzab = zzjp.zzk(t, j);
                    i2 = i + iZzab;
                    break;
                case 16:
                    i = i2 * 53;
                    iZzab = zzgt.zzab(zzjp.zzl(t, j));
                    i2 = i + iZzab;
                    break;
                case 17:
                    Object objZzp2 = zzjp.zzp(t, j);
                    if (objZzp2 != null) {
                        iHashCode = objZzp2.hashCode();
                    }
                    i2 = (i2 * 53) + iHashCode;
                    break;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 32:
                case 33:
                case 34:
                case 35:
                case 36:
                case 37:
                case 38:
                case 39:
                case 40:
                case 41:
                case 42:
                case 43:
                case 44:
                case 45:
                case 46:
                case 47:
                case 48:
                case 49:
                    i = i2 * 53;
                    iZzab = zzjp.zzp(t, j).hashCode();
                    i2 = i + iZzab;
                    break;
                case 50:
                    i = i2 * 53;
                    iZzab = zzjp.zzp(t, j).hashCode();
                    i2 = i + iZzab;
                    break;
                case 51:
                    if (zza(t, i4, i3)) {
                        i = i2 * 53;
                        iZzab = zzgt.zzab(Double.doubleToLongBits(zzf(t, j)));
                        i2 = i + iZzab;
                    }
                    break;
                case 52:
                    if (zza(t, i4, i3)) {
                        i = i2 * 53;
                        iZzab = Float.floatToIntBits(zzg(t, j));
                        i2 = i + iZzab;
                    }
                    break;
                case 53:
                    if (zza(t, i4, i3)) {
                        i = i2 * 53;
                        iZzab = zzgt.zzab(zzi(t, j));
                        i2 = i + iZzab;
                    }
                    break;
                case 54:
                    if (zza(t, i4, i3)) {
                        i = i2 * 53;
                        iZzab = zzgt.zzab(zzi(t, j));
                        i2 = i + iZzab;
                    }
                    break;
                case 55:
                    if (zza(t, i4, i3)) {
                        i = i2 * 53;
                        iZzab = zzh(t, j);
                        i2 = i + iZzab;
                    }
                    break;
                case 56:
                    if (zza(t, i4, i3)) {
                        i = i2 * 53;
                        iZzab = zzgt.zzab(zzi(t, j));
                        i2 = i + iZzab;
                    }
                    break;
                case 57:
                    if (zza(t, i4, i3)) {
                        i = i2 * 53;
                        iZzab = zzh(t, j);
                        i2 = i + iZzab;
                    }
                    break;
                case 58:
                    if (zza(t, i4, i3)) {
                        i = i2 * 53;
                        iZzab = zzgt.zzm(zzj(t, j));
                        i2 = i + iZzab;
                    }
                    break;
                case 59:
                    if (zza(t, i4, i3)) {
                        i = i2 * 53;
                        iZzab = ((String) zzjp.zzp(t, j)).hashCode();
                        i2 = i + iZzab;
                    }
                    break;
                case 60:
                    if (zza(t, i4, i3)) {
                        i = i2 * 53;
                        iZzab = zzjp.zzp(t, j).hashCode();
                        i2 = i + iZzab;
                    }
                    break;
                case 61:
                    if (zza(t, i4, i3)) {
                        i = i2 * 53;
                        iZzab = zzjp.zzp(t, j).hashCode();
                        i2 = i + iZzab;
                    }
                    break;
                case 62:
                    if (zza(t, i4, i3)) {
                        i = i2 * 53;
                        iZzab = zzh(t, j);
                        i2 = i + iZzab;
                    }
                    break;
                case 63:
                    if (zza(t, i4, i3)) {
                        i = i2 * 53;
                        iZzab = zzh(t, j);
                        i2 = i + iZzab;
                    }
                    break;
                case 64:
                    if (zza(t, i4, i3)) {
                        i = i2 * 53;
                        iZzab = zzh(t, j);
                        i2 = i + iZzab;
                    }
                    break;
                case 65:
                    if (zza(t, i4, i3)) {
                        i = i2 * 53;
                        iZzab = zzgt.zzab(zzi(t, j));
                        i2 = i + iZzab;
                    }
                    break;
                case 66:
                    if (zza(t, i4, i3)) {
                        i = i2 * 53;
                        iZzab = zzh(t, j);
                        i2 = i + iZzab;
                    }
                    break;
                case 67:
                    if (zza(t, i4, i3)) {
                        i = i2 * 53;
                        iZzab = zzgt.zzab(zzi(t, j));
                        i2 = i + iZzab;
                    }
                    break;
                case 68:
                    if (zza(t, i4, i3)) {
                        i = i2 * 53;
                        iZzab = zzjp.zzp(t, j).hashCode();
                        i2 = i + iZzab;
                    }
                    break;
            }
        }
        int iHashCode2 = (i2 * 53) + this.zzzo.zzw(t).hashCode();
        return this.zzzf ? (iHashCode2 * 53) + this.zzzp.zzf(t).hashCode() : iHashCode2;
    }

    @Override // com.google.android.gms.internal.vision.zzir
    public final void zzd(T t, T t2) {
        t2.getClass();
        for (int i = 0; i < this.zzza.length; i += 3) {
            int iZzbq = zzbq(i);
            long j = 1048575 & iZzbq;
            int i2 = this.zzza[i];
            switch ((iZzbq & 267386880) >>> 20) {
                case 0:
                    if (zza(t2, i)) {
                        zzjp.zza(t, j, zzjp.zzo(t2, j));
                        zzb(t, i);
                    }
                    break;
                case 1:
                    if (zza(t2, i)) {
                        zzjp.zza((Object) t, j, zzjp.zzn(t2, j));
                        zzb(t, i);
                    }
                    break;
                case 2:
                    if (zza(t2, i)) {
                        zzjp.zza((Object) t, j, zzjp.zzl(t2, j));
                        zzb(t, i);
                    }
                    break;
                case 3:
                    if (zza(t2, i)) {
                        zzjp.zza((Object) t, j, zzjp.zzl(t2, j));
                        zzb(t, i);
                    }
                    break;
                case 4:
                    if (zza(t2, i)) {
                        zzjp.zzb(t, j, zzjp.zzk(t2, j));
                        zzb(t, i);
                    }
                    break;
                case 5:
                    if (zza(t2, i)) {
                        zzjp.zza((Object) t, j, zzjp.zzl(t2, j));
                        zzb(t, i);
                    }
                    break;
                case 6:
                    if (zza(t2, i)) {
                        zzjp.zzb(t, j, zzjp.zzk(t2, j));
                        zzb(t, i);
                    }
                    break;
                case 7:
                    if (zza(t2, i)) {
                        zzjp.zza(t, j, zzjp.zzm(t2, j));
                        zzb(t, i);
                    }
                    break;
                case 8:
                    if (zza(t2, i)) {
                        zzjp.zza(t, j, zzjp.zzp(t2, j));
                        zzb(t, i);
                    }
                    break;
                case 9:
                    zza(t, t2, i);
                    break;
                case 10:
                    if (zza(t2, i)) {
                        zzjp.zza(t, j, zzjp.zzp(t2, j));
                        zzb(t, i);
                    }
                    break;
                case 11:
                    if (zza(t2, i)) {
                        zzjp.zzb(t, j, zzjp.zzk(t2, j));
                        zzb(t, i);
                    }
                    break;
                case 12:
                    if (zza(t2, i)) {
                        zzjp.zzb(t, j, zzjp.zzk(t2, j));
                        zzb(t, i);
                    }
                    break;
                case 13:
                    if (zza(t2, i)) {
                        zzjp.zzb(t, j, zzjp.zzk(t2, j));
                        zzb(t, i);
                    }
                    break;
                case 14:
                    if (zza(t2, i)) {
                        zzjp.zza((Object) t, j, zzjp.zzl(t2, j));
                        zzb(t, i);
                    }
                    break;
                case 15:
                    if (zza(t2, i)) {
                        zzjp.zzb(t, j, zzjp.zzk(t2, j));
                        zzb(t, i);
                    }
                    break;
                case 16:
                    if (zza(t2, i)) {
                        zzjp.zza((Object) t, j, zzjp.zzl(t2, j));
                        zzb(t, i);
                    }
                    break;
                case 17:
                    zza(t, t2, i);
                    break;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 32:
                case 33:
                case 34:
                case 35:
                case 36:
                case 37:
                case 38:
                case 39:
                case 40:
                case 41:
                case 42:
                case 43:
                case 44:
                case 45:
                case 46:
                case 47:
                case 48:
                case 49:
                    this.zzzn.zza(t, t2, j);
                    break;
                case 50:
                    zzit.zza(this.zzzq, t, t2, j);
                    break;
                case 51:
                case 52:
                case 53:
                case 54:
                case 55:
                case 56:
                case 57:
                case 58:
                case 59:
                    if (zza(t2, i2, i)) {
                        zzjp.zza(t, j, zzjp.zzp(t2, j));
                        zzb(t, i2, i);
                    }
                    break;
                case 60:
                    zzb(t, t2, i);
                    break;
                case 61:
                case 62:
                case 63:
                case 64:
                case 65:
                case 66:
                case 67:
                    if (zza(t2, i2, i)) {
                        zzjp.zza(t, j, zzjp.zzp(t2, j));
                        zzb(t, i2, i);
                    }
                    break;
                case 68:
                    zzb(t, t2, i);
                    break;
            }
        }
        zzit.zza(this.zzzo, t, t2);
        if (this.zzzf) {
            zzit.zza(this.zzzp, t, t2);
        }
    }

    private final void zza(T t, T t2, int i) {
        long jZzbq = zzbq(i) & 1048575;
        if (zza(t2, i)) {
            Object objZzp = zzjp.zzp(t, jZzbq);
            Object objZzp2 = zzjp.zzp(t2, jZzbq);
            if (objZzp != null && objZzp2 != null) {
                zzjp.zza(t, jZzbq, zzgt.zzb(objZzp, objZzp2));
                zzb(t, i);
            } else if (objZzp2 != null) {
                zzjp.zza(t, jZzbq, objZzp2);
                zzb(t, i);
            }
        }
    }

    private final void zzb(T t, T t2, int i) {
        int iZzbq = zzbq(i);
        int i2 = this.zzza[i];
        long j = iZzbq & 1048575;
        if (zza(t2, i2, i)) {
            Object objZzp = zzjp.zzp(t, j);
            Object objZzp2 = zzjp.zzp(t2, j);
            if (objZzp != null && objZzp2 != null) {
                zzjp.zza(t, j, zzgt.zzb(objZzp, objZzp2));
                zzb(t, i2, i);
            } else if (objZzp2 != null) {
                zzjp.zza(t, j, objZzp2);
                zzb(t, i2, i);
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:420:0x090b A[PHI: r5
  0x090b: PHI (r5v4 int) = 
  (r5v1 int)
  (r5v1 int)
  (r5v1 int)
  (r5v1 int)
  (r5v1 int)
  (r5v1 int)
  (r5v1 int)
  (r5v1 int)
  (r5v1 int)
  (r5v1 int)
  (r5v1 int)
  (r5v1 int)
  (r5v1 int)
  (r5v1 int)
  (r5v1 int)
  (r5v1 int)
  (r5v1 int)
  (r5v1 int)
  (r5v1 int)
  (r5v1 int)
  (r5v1 int)
  (r5v1 int)
  (r5v1 int)
  (r5v1 int)
  (r5v1 int)
  (r5v1 int)
  (r5v1 int)
  (r5v1 int)
  (r5v1 int)
  (r5v1 int)
  (r5v1 int)
  (r5v1 int)
  (r5v1 int)
  (r5v1 int)
  (r5v1 int)
  (r5v1 int)
  (r5v1 int)
  (r5v1 int)
  (r5v1 int)
  (r5v1 int)
  (r5v12 int)
  (r5v1 int)
  (r5v1 int)
  (r5v1 int)
  (r5v1 int)
  (r5v13 int)
  (r5v1 int)
 binds: [B:255:0x0549, B:461:0x09b5, B:458:0x09ab, B:452:0x098f, B:449:0x097d, B:446:0x096e, B:443:0x0961, B:440:0x0954, B:436:0x0949, B:433:0x0940, B:430:0x0933, B:427:0x0926, B:424:0x0913, B:395:0x081e, B:389:0x0801, B:383:0x07e4, B:377:0x07c7, B:371:0x07a9, B:365:0x078b, B:359:0x076d, B:353:0x074f, B:347:0x0731, B:341:0x0713, B:335:0x06f5, B:329:0x06d7, B:323:0x06b9, B:317:0x069b, B:312:0x0667, B:309:0x065a, B:306:0x064a, B:303:0x063a, B:300:0x062a, B:297:0x061e, B:294:0x0611, B:291:0x0605, B:285:0x05e7, B:282:0x05d3, B:279:0x05c1, B:276:0x05b1, B:273:0x05a1, B:438:0x0950, B:270:0x0594, B:267:0x0588, B:264:0x0578, B:261:0x0568, B:419:0x090a, B:258:0x0552] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // com.google.android.gms.internal.vision.zzir
    public final int zzs(T t) {
        int i;
        int i2;
        int i3;
        boolean z;
        int iZzd;
        int iZzb;
        int iZzo;
        int i4;
        int iZzv;
        int iZzy;
        int iZzbb;
        int iZzbd;
        int iZzb2;
        int iZzy2;
        int iZzbb2;
        int iZzbd2;
        int i5 = 267386880;
        int i6 = 1048575;
        int i7 = 0;
        if (this.zzzh) {
            Unsafe unsafe = zzyz;
            int i8 = 0;
            int i9 = 0;
            while (i8 < this.zzza.length) {
                int iZzbq = zzbq(i8);
                int i10 = (iZzbq & i5) >>> 20;
                int i11 = i5;
                int i12 = this.zzza[i8];
                long j = iZzbq & 1048575;
                int i13 = (i10 < zzgn.DOUBLE_LIST_PACKED.id() || i10 > zzgn.SINT64_LIST_PACKED.id()) ? 0 : this.zzza[i8 + 2] & 1048575;
                switch (i10) {
                    case 0:
                        if (zza(t, i8)) {
                            iZzb2 = zzga.zzb(i12, 0.0d);
                            i9 += iZzb2;
                        }
                        break;
                    case 1:
                        if (zza(t, i8)) {
                            iZzb2 = zzga.zzb(i12, 0.0f);
                            i9 += iZzb2;
                        }
                        break;
                    case 2:
                        if (zza(t, i8)) {
                            iZzb2 = zzga.zzd(i12, zzjp.zzl(t, j));
                            i9 += iZzb2;
                        }
                        break;
                    case 3:
                        if (zza(t, i8)) {
                            iZzb2 = zzga.zze(i12, zzjp.zzl(t, j));
                            i9 += iZzb2;
                        }
                        break;
                    case 4:
                        if (zza(t, i8)) {
                            iZzb2 = zzga.zzk(i12, zzjp.zzk(t, j));
                            i9 += iZzb2;
                        }
                        break;
                    case 5:
                        if (zza(t, i8)) {
                            iZzb2 = zzga.zzg(i12, 0L);
                            i9 += iZzb2;
                        }
                        break;
                    case 6:
                        if (zza(t, i8)) {
                            iZzb2 = zzga.zzn(i12, 0);
                            i9 += iZzb2;
                        }
                        break;
                    case 7:
                        if (zza(t, i8)) {
                            iZzb2 = zzga.zzb(i12, true);
                            i9 += iZzb2;
                        }
                        break;
                    case 8:
                        if (zza(t, i8)) {
                            Object objZzp = zzjp.zzp(t, j);
                            if (objZzp instanceof zzfh) {
                                iZzb2 = zzga.zzc(i12, (zzfh) objZzp);
                            } else {
                                iZzb2 = zzga.zzb(i12, (String) objZzp);
                            }
                            i9 += iZzb2;
                        }
                        break;
                    case 9:
                        if (zza(t, i8)) {
                            iZzb2 = zzit.zzc(i12, zzjp.zzp(t, j), zzbn(i8));
                            i9 += iZzb2;
                        }
                        break;
                    case 10:
                        if (zza(t, i8)) {
                            iZzb2 = zzga.zzc(i12, (zzfh) zzjp.zzp(t, j));
                            i9 += iZzb2;
                        }
                        break;
                    case 11:
                        if (zza(t, i8)) {
                            iZzb2 = zzga.zzl(i12, zzjp.zzk(t, j));
                            i9 += iZzb2;
                        }
                        break;
                    case 12:
                        if (zza(t, i8)) {
                            iZzb2 = zzga.zzp(i12, zzjp.zzk(t, j));
                            i9 += iZzb2;
                        }
                        break;
                    case 13:
                        if (zza(t, i8)) {
                            iZzb2 = zzga.zzo(i12, 0);
                            i9 += iZzb2;
                        }
                        break;
                    case 14:
                        if (zza(t, i8)) {
                            iZzb2 = zzga.zzh(i12, 0L);
                            i9 += iZzb2;
                        }
                        break;
                    case 15:
                        if (zza(t, i8)) {
                            iZzb2 = zzga.zzm(i12, zzjp.zzk(t, j));
                            i9 += iZzb2;
                        }
                        break;
                    case 16:
                        if (zza(t, i8)) {
                            iZzb2 = zzga.zzf(i12, zzjp.zzl(t, j));
                            i9 += iZzb2;
                        }
                        break;
                    case 17:
                        if (zza(t, i8)) {
                            iZzb2 = zzga.zzc(i12, (zzic) zzjp.zzp(t, j), zzbn(i8));
                            i9 += iZzb2;
                        }
                        break;
                    case 18:
                        iZzb2 = zzit.zzw(i12, zze(t, j), false);
                        i9 += iZzb2;
                        break;
                    case 19:
                        iZzb2 = zzit.zzv(i12, zze(t, j), false);
                        i9 += iZzb2;
                        break;
                    case 20:
                        iZzb2 = zzit.zzo(i12, zze(t, j), false);
                        i9 += iZzb2;
                        break;
                    case 21:
                        iZzb2 = zzit.zzp(i12, zze(t, j), false);
                        i9 += iZzb2;
                        break;
                    case 22:
                        iZzb2 = zzit.zzs(i12, zze(t, j), false);
                        i9 += iZzb2;
                        break;
                    case 23:
                        iZzb2 = zzit.zzw(i12, zze(t, j), false);
                        i9 += iZzb2;
                        break;
                    case 24:
                        iZzb2 = zzit.zzv(i12, zze(t, j), false);
                        i9 += iZzb2;
                        break;
                    case 25:
                        iZzb2 = zzit.zzx(i12, zze(t, j), false);
                        i9 += iZzb2;
                        break;
                    case 26:
                        iZzb2 = zzit.zzc(i12, zze(t, j));
                        i9 += iZzb2;
                        break;
                    case 27:
                        iZzb2 = zzit.zzc(i12, zze(t, j), zzbn(i8));
                        i9 += iZzb2;
                        break;
                    case 28:
                        iZzb2 = zzit.zzd(i12, zze(t, j));
                        i9 += iZzb2;
                        break;
                    case 29:
                        iZzb2 = zzit.zzt(i12, zze(t, j), false);
                        i9 += iZzb2;
                        break;
                    case 30:
                        iZzb2 = zzit.zzr(i12, zze(t, j), false);
                        i9 += iZzb2;
                        break;
                    case 31:
                        iZzb2 = zzit.zzv(i12, zze(t, j), false);
                        i9 += iZzb2;
                        break;
                    case 32:
                        iZzb2 = zzit.zzw(i12, zze(t, j), false);
                        i9 += iZzb2;
                        break;
                    case 33:
                        iZzb2 = zzit.zzu(i12, zze(t, j), false);
                        i9 += iZzb2;
                        break;
                    case 34:
                        iZzb2 = zzit.zzq(i12, zze(t, j), false);
                        i9 += iZzb2;
                        break;
                    case 35:
                        iZzy2 = zzit.zzy((List) unsafe.getObject(t, j));
                        if (iZzy2 > 0) {
                            if (this.zzzi) {
                                unsafe.putInt(t, i13, iZzy2);
                            }
                            iZzbb2 = zzga.zzbb(i12);
                            iZzbd2 = zzga.zzbd(iZzy2);
                            iZzb2 = iZzbb2 + iZzbd2 + iZzy2;
                            i9 += iZzb2;
                        }
                        break;
                    case 36:
                        iZzy2 = zzit.zzx((List) unsafe.getObject(t, j));
                        if (iZzy2 > 0) {
                            if (this.zzzi) {
                                unsafe.putInt(t, i13, iZzy2);
                            }
                            iZzbb2 = zzga.zzbb(i12);
                            iZzbd2 = zzga.zzbd(iZzy2);
                            iZzb2 = iZzbb2 + iZzbd2 + iZzy2;
                            i9 += iZzb2;
                        }
                        break;
                    case 37:
                        iZzy2 = zzit.zzq((List) unsafe.getObject(t, j));
                        if (iZzy2 > 0) {
                            if (this.zzzi) {
                                unsafe.putInt(t, i13, iZzy2);
                            }
                            iZzbb2 = zzga.zzbb(i12);
                            iZzbd2 = zzga.zzbd(iZzy2);
                            iZzb2 = iZzbb2 + iZzbd2 + iZzy2;
                            i9 += iZzb2;
                        }
                        break;
                    case 38:
                        iZzy2 = zzit.zzr((List) unsafe.getObject(t, j));
                        if (iZzy2 > 0) {
                            if (this.zzzi) {
                                unsafe.putInt(t, i13, iZzy2);
                            }
                            iZzbb2 = zzga.zzbb(i12);
                            iZzbd2 = zzga.zzbd(iZzy2);
                            iZzb2 = iZzbb2 + iZzbd2 + iZzy2;
                            i9 += iZzb2;
                        }
                        break;
                    case 39:
                        iZzy2 = zzit.zzu((List) unsafe.getObject(t, j));
                        if (iZzy2 > 0) {
                            if (this.zzzi) {
                                unsafe.putInt(t, i13, iZzy2);
                            }
                            iZzbb2 = zzga.zzbb(i12);
                            iZzbd2 = zzga.zzbd(iZzy2);
                            iZzb2 = iZzbb2 + iZzbd2 + iZzy2;
                            i9 += iZzb2;
                        }
                        break;
                    case 40:
                        iZzy2 = zzit.zzy((List) unsafe.getObject(t, j));
                        if (iZzy2 > 0) {
                            if (this.zzzi) {
                                unsafe.putInt(t, i13, iZzy2);
                            }
                            iZzbb2 = zzga.zzbb(i12);
                            iZzbd2 = zzga.zzbd(iZzy2);
                            iZzb2 = iZzbb2 + iZzbd2 + iZzy2;
                            i9 += iZzb2;
                        }
                        break;
                    case 41:
                        iZzy2 = zzit.zzx((List) unsafe.getObject(t, j));
                        if (iZzy2 > 0) {
                            if (this.zzzi) {
                                unsafe.putInt(t, i13, iZzy2);
                            }
                            iZzbb2 = zzga.zzbb(i12);
                            iZzbd2 = zzga.zzbd(iZzy2);
                            iZzb2 = iZzbb2 + iZzbd2 + iZzy2;
                            i9 += iZzb2;
                        }
                        break;
                    case 42:
                        iZzy2 = zzit.zzz((List) unsafe.getObject(t, j));
                        if (iZzy2 > 0) {
                            if (this.zzzi) {
                                unsafe.putInt(t, i13, iZzy2);
                            }
                            iZzbb2 = zzga.zzbb(i12);
                            iZzbd2 = zzga.zzbd(iZzy2);
                            iZzb2 = iZzbb2 + iZzbd2 + iZzy2;
                            i9 += iZzb2;
                        }
                        break;
                    case 43:
                        iZzy2 = zzit.zzv((List) unsafe.getObject(t, j));
                        if (iZzy2 > 0) {
                            if (this.zzzi) {
                                unsafe.putInt(t, i13, iZzy2);
                            }
                            iZzbb2 = zzga.zzbb(i12);
                            iZzbd2 = zzga.zzbd(iZzy2);
                            iZzb2 = iZzbb2 + iZzbd2 + iZzy2;
                            i9 += iZzb2;
                        }
                        break;
                    case 44:
                        iZzy2 = zzit.zzt((List) unsafe.getObject(t, j));
                        if (iZzy2 > 0) {
                            if (this.zzzi) {
                                unsafe.putInt(t, i13, iZzy2);
                            }
                            iZzbb2 = zzga.zzbb(i12);
                            iZzbd2 = zzga.zzbd(iZzy2);
                            iZzb2 = iZzbb2 + iZzbd2 + iZzy2;
                            i9 += iZzb2;
                        }
                        break;
                    case 45:
                        iZzy2 = zzit.zzx((List) unsafe.getObject(t, j));
                        if (iZzy2 > 0) {
                            if (this.zzzi) {
                                unsafe.putInt(t, i13, iZzy2);
                            }
                            iZzbb2 = zzga.zzbb(i12);
                            iZzbd2 = zzga.zzbd(iZzy2);
                            iZzb2 = iZzbb2 + iZzbd2 + iZzy2;
                            i9 += iZzb2;
                        }
                        break;
                    case 46:
                        iZzy2 = zzit.zzy((List) unsafe.getObject(t, j));
                        if (iZzy2 > 0) {
                            if (this.zzzi) {
                                unsafe.putInt(t, i13, iZzy2);
                            }
                            iZzbb2 = zzga.zzbb(i12);
                            iZzbd2 = zzga.zzbd(iZzy2);
                            iZzb2 = iZzbb2 + iZzbd2 + iZzy2;
                            i9 += iZzb2;
                        }
                        break;
                    case 47:
                        iZzy2 = zzit.zzw((List) unsafe.getObject(t, j));
                        if (iZzy2 > 0) {
                            if (this.zzzi) {
                                unsafe.putInt(t, i13, iZzy2);
                            }
                            iZzbb2 = zzga.zzbb(i12);
                            iZzbd2 = zzga.zzbd(iZzy2);
                            iZzb2 = iZzbb2 + iZzbd2 + iZzy2;
                            i9 += iZzb2;
                        }
                        break;
                    case 48:
                        iZzy2 = zzit.zzs((List) unsafe.getObject(t, j));
                        if (iZzy2 > 0) {
                            if (this.zzzi) {
                                unsafe.putInt(t, i13, iZzy2);
                            }
                            iZzbb2 = zzga.zzbb(i12);
                            iZzbd2 = zzga.zzbd(iZzy2);
                            iZzb2 = iZzbb2 + iZzbd2 + iZzy2;
                            i9 += iZzb2;
                        }
                        break;
                    case 49:
                        iZzb2 = zzit.zzd(i12, zze(t, j), zzbn(i8));
                        i9 += iZzb2;
                        break;
                    case 50:
                        iZzb2 = this.zzzq.zzb(i12, zzjp.zzp(t, j), zzbo(i8));
                        i9 += iZzb2;
                        break;
                    case 51:
                        if (zza(t, i12, i8)) {
                            iZzb2 = zzga.zzb(i12, 0.0d);
                            i9 += iZzb2;
                        }
                        break;
                    case 52:
                        if (zza(t, i12, i8)) {
                            iZzb2 = zzga.zzb(i12, 0.0f);
                            i9 += iZzb2;
                        }
                        break;
                    case 53:
                        if (zza(t, i12, i8)) {
                            iZzb2 = zzga.zzd(i12, zzi(t, j));
                            i9 += iZzb2;
                        }
                        break;
                    case 54:
                        if (zza(t, i12, i8)) {
                            iZzb2 = zzga.zze(i12, zzi(t, j));
                            i9 += iZzb2;
                        }
                        break;
                    case 55:
                        if (zza(t, i12, i8)) {
                            iZzb2 = zzga.zzk(i12, zzh(t, j));
                            i9 += iZzb2;
                        }
                        break;
                    case 56:
                        if (zza(t, i12, i8)) {
                            iZzb2 = zzga.zzg(i12, 0L);
                            i9 += iZzb2;
                        }
                        break;
                    case 57:
                        if (zza(t, i12, i8)) {
                            iZzb2 = zzga.zzn(i12, 0);
                            i9 += iZzb2;
                        }
                        break;
                    case 58:
                        if (zza(t, i12, i8)) {
                            iZzb2 = zzga.zzb(i12, true);
                            i9 += iZzb2;
                        }
                        break;
                    case 59:
                        if (zza(t, i12, i8)) {
                            Object objZzp2 = zzjp.zzp(t, j);
                            if (objZzp2 instanceof zzfh) {
                                iZzb2 = zzga.zzc(i12, (zzfh) objZzp2);
                            } else {
                                iZzb2 = zzga.zzb(i12, (String) objZzp2);
                            }
                            i9 += iZzb2;
                        }
                        break;
                    case 60:
                        if (zza(t, i12, i8)) {
                            iZzb2 = zzit.zzc(i12, zzjp.zzp(t, j), zzbn(i8));
                            i9 += iZzb2;
                        }
                        break;
                    case 61:
                        if (zza(t, i12, i8)) {
                            iZzb2 = zzga.zzc(i12, (zzfh) zzjp.zzp(t, j));
                            i9 += iZzb2;
                        }
                        break;
                    case 62:
                        if (zza(t, i12, i8)) {
                            iZzb2 = zzga.zzl(i12, zzh(t, j));
                            i9 += iZzb2;
                        }
                        break;
                    case 63:
                        if (zza(t, i12, i8)) {
                            iZzb2 = zzga.zzp(i12, zzh(t, j));
                            i9 += iZzb2;
                        }
                        break;
                    case 64:
                        if (zza(t, i12, i8)) {
                            iZzb2 = zzga.zzo(i12, 0);
                            i9 += iZzb2;
                        }
                        break;
                    case 65:
                        if (zza(t, i12, i8)) {
                            iZzb2 = zzga.zzh(i12, 0L);
                            i9 += iZzb2;
                        }
                        break;
                    case 66:
                        if (zza(t, i12, i8)) {
                            iZzb2 = zzga.zzm(i12, zzh(t, j));
                            i9 += iZzb2;
                        }
                        break;
                    case 67:
                        if (zza(t, i12, i8)) {
                            iZzb2 = zzga.zzf(i12, zzi(t, j));
                            i9 += iZzb2;
                        }
                        break;
                    case 68:
                        if (zza(t, i12, i8)) {
                            iZzb2 = zzga.zzc(i12, (zzic) zzjp.zzp(t, j), zzbn(i8));
                            i9 += iZzb2;
                        }
                        break;
                }
                i8 += 3;
                i5 = i11;
            }
            return i9 + zza(this.zzzo, t);
        }
        Unsafe unsafe2 = zzyz;
        int i14 = 1048575;
        int i15 = 0;
        int iZzb3 = 0;
        int i16 = 0;
        while (i15 < this.zzza.length) {
            int iZzbq2 = zzbq(i15);
            int[] iArr = this.zzza;
            int i17 = iArr[i15];
            int i18 = i6;
            int i19 = (iZzbq2 & 267386880) >>> 20;
            if (i19 <= 17) {
                i = iArr[i15 + 2];
                int i20 = i & i18;
                i2 = 1 << (i >>> 20);
                if (i20 != i14) {
                    i16 = unsafe2.getInt(t, i20);
                    i14 = i20;
                }
            } else {
                i = (!this.zzzi || i19 < zzgn.DOUBLE_LIST_PACKED.id() || i19 > zzgn.SINT64_LIST_PACKED.id()) ? 0 : this.zzza[i15 + 2] & i18;
                i2 = 0;
            }
            long j2 = iZzbq2 & i18;
            switch (i19) {
                case 0:
                    i3 = 0;
                    z = false;
                    if ((i16 & i2) != 0) {
                        iZzb3 += zzga.zzb(i17, 0.0d);
                    }
                    break;
                case 1:
                    i3 = 0;
                    if ((i16 & i2) != 0) {
                        z = false;
                        iZzb3 += zzga.zzb(i17, 0.0f);
                    } else {
                        z = false;
                    }
                    break;
                case 2:
                    i3 = 0;
                    if ((i16 & i2) != 0) {
                        iZzd = zzga.zzd(i17, unsafe2.getLong(t, j2));
                        iZzb3 += iZzd;
                    }
                    z = false;
                    break;
                case 3:
                    i3 = 0;
                    if ((i16 & i2) != 0) {
                        iZzd = zzga.zze(i17, unsafe2.getLong(t, j2));
                        iZzb3 += iZzd;
                    }
                    z = false;
                    break;
                case 4:
                    i3 = 0;
                    if ((i16 & i2) != 0) {
                        iZzd = zzga.zzk(i17, unsafe2.getInt(t, j2));
                        iZzb3 += iZzd;
                    }
                    z = false;
                    break;
                case 5:
                    i3 = 0;
                    if ((i16 & i2) != 0) {
                        iZzd = zzga.zzg(i17, 0L);
                        iZzb3 += iZzd;
                    }
                    z = false;
                    break;
                case 6:
                    if ((i16 & i2) != 0) {
                        i3 = 0;
                        iZzd = zzga.zzn(i17, 0);
                        iZzb3 += iZzd;
                    } else {
                        i3 = 0;
                    }
                    z = false;
                    break;
                case 7:
                    if ((i16 & i2) != 0) {
                        iZzb = zzga.zzb(i17, true);
                        iZzb3 += iZzb;
                    }
                    i3 = 0;
                    z = false;
                    break;
                case 8:
                    if ((i16 & i2) != 0) {
                        Object object = unsafe2.getObject(t, j2);
                        if (object instanceof zzfh) {
                            iZzb = zzga.zzc(i17, (zzfh) object);
                        } else {
                            iZzb = zzga.zzb(i17, (String) object);
                        }
                        iZzb3 += iZzb;
                    }
                    i3 = 0;
                    z = false;
                    break;
                case 9:
                    if ((i16 & i2) != 0) {
                        iZzb = zzit.zzc(i17, unsafe2.getObject(t, j2), zzbn(i15));
                        iZzb3 += iZzb;
                    }
                    i3 = 0;
                    z = false;
                    break;
                case 10:
                    if ((i16 & i2) != 0) {
                        iZzb = zzga.zzc(i17, (zzfh) unsafe2.getObject(t, j2));
                        iZzb3 += iZzb;
                    }
                    i3 = 0;
                    z = false;
                    break;
                case 11:
                    if ((i16 & i2) != 0) {
                        iZzb = zzga.zzl(i17, unsafe2.getInt(t, j2));
                        iZzb3 += iZzb;
                    }
                    i3 = 0;
                    z = false;
                    break;
                case 12:
                    if ((i16 & i2) != 0) {
                        iZzb = zzga.zzp(i17, unsafe2.getInt(t, j2));
                        iZzb3 += iZzb;
                    }
                    i3 = 0;
                    z = false;
                    break;
                case 13:
                    if ((i16 & i2) != 0) {
                        iZzo = zzga.zzo(i17, 0);
                        iZzb3 += iZzo;
                    }
                    i3 = 0;
                    z = false;
                    break;
                case 14:
                    if ((i16 & i2) != 0) {
                        iZzb = zzga.zzh(i17, 0L);
                        iZzb3 += iZzb;
                    }
                    i3 = 0;
                    z = false;
                    break;
                case 15:
                    if ((i16 & i2) != 0) {
                        iZzb = zzga.zzm(i17, unsafe2.getInt(t, j2));
                        iZzb3 += iZzb;
                    }
                    i3 = 0;
                    z = false;
                    break;
                case 16:
                    if ((i16 & i2) != 0) {
                        iZzb = zzga.zzf(i17, unsafe2.getLong(t, j2));
                        iZzb3 += iZzb;
                    }
                    i3 = 0;
                    z = false;
                    break;
                case 17:
                    if ((i16 & i2) != 0) {
                        iZzb = zzga.zzc(i17, (zzic) unsafe2.getObject(t, j2), zzbn(i15));
                        iZzb3 += iZzb;
                    }
                    i3 = 0;
                    z = false;
                    break;
                case 18:
                    iZzb = zzit.zzw(i17, (List) unsafe2.getObject(t, j2), false);
                    iZzb3 += iZzb;
                    i3 = 0;
                    z = false;
                    break;
                case 19:
                    i4 = 0;
                    iZzv = zzit.zzv(i17, (List) unsafe2.getObject(t, j2), false);
                    iZzb3 += iZzv;
                    i3 = i4;
                    z = false;
                    break;
                case 20:
                    i4 = 0;
                    iZzv = zzit.zzo(i17, (List) unsafe2.getObject(t, j2), false);
                    iZzb3 += iZzv;
                    i3 = i4;
                    z = false;
                    break;
                case 21:
                    i4 = 0;
                    iZzv = zzit.zzp(i17, (List) unsafe2.getObject(t, j2), false);
                    iZzb3 += iZzv;
                    i3 = i4;
                    z = false;
                    break;
                case 22:
                    i4 = 0;
                    iZzv = zzit.zzs(i17, (List) unsafe2.getObject(t, j2), false);
                    iZzb3 += iZzv;
                    i3 = i4;
                    z = false;
                    break;
                case 23:
                    i4 = 0;
                    iZzv = zzit.zzw(i17, (List) unsafe2.getObject(t, j2), false);
                    iZzb3 += iZzv;
                    i3 = i4;
                    z = false;
                    break;
                case 24:
                    i4 = 0;
                    iZzv = zzit.zzv(i17, (List) unsafe2.getObject(t, j2), false);
                    iZzb3 += iZzv;
                    i3 = i4;
                    z = false;
                    break;
                case 25:
                    i4 = 0;
                    iZzv = zzit.zzx(i17, (List) unsafe2.getObject(t, j2), false);
                    iZzb3 += iZzv;
                    i3 = i4;
                    z = false;
                    break;
                case 26:
                    iZzb = zzit.zzc(i17, (List) unsafe2.getObject(t, j2));
                    iZzb3 += iZzb;
                    i3 = 0;
                    z = false;
                    break;
                case 27:
                    iZzb = zzit.zzc(i17, (List<?>) unsafe2.getObject(t, j2), zzbn(i15));
                    iZzb3 += iZzb;
                    i3 = 0;
                    z = false;
                    break;
                case 28:
                    iZzb = zzit.zzd(i17, (List) unsafe2.getObject(t, j2));
                    iZzb3 += iZzb;
                    i3 = 0;
                    z = false;
                    break;
                case 29:
                    iZzb = zzit.zzt(i17, (List) unsafe2.getObject(t, j2), false);
                    iZzb3 += iZzb;
                    i3 = 0;
                    z = false;
                    break;
                case 30:
                    i4 = 0;
                    iZzv = zzit.zzr(i17, (List) unsafe2.getObject(t, j2), false);
                    iZzb3 += iZzv;
                    i3 = i4;
                    z = false;
                    break;
                case 31:
                    i4 = 0;
                    iZzv = zzit.zzv(i17, (List) unsafe2.getObject(t, j2), false);
                    iZzb3 += iZzv;
                    i3 = i4;
                    z = false;
                    break;
                case 32:
                    i4 = 0;
                    iZzv = zzit.zzw(i17, (List) unsafe2.getObject(t, j2), false);
                    iZzb3 += iZzv;
                    i3 = i4;
                    z = false;
                    break;
                case 33:
                    i4 = 0;
                    iZzv = zzit.zzu(i17, (List) unsafe2.getObject(t, j2), false);
                    iZzb3 += iZzv;
                    i3 = i4;
                    z = false;
                    break;
                case 34:
                    i4 = 0;
                    iZzv = zzit.zzq(i17, (List) unsafe2.getObject(t, j2), false);
                    iZzb3 += iZzv;
                    i3 = i4;
                    z = false;
                    break;
                case 35:
                    iZzy = zzit.zzy((List) unsafe2.getObject(t, j2));
                    if (iZzy > 0) {
                        if (this.zzzi) {
                            unsafe2.putInt(t, i, iZzy);
                        }
                        iZzbb = zzga.zzbb(i17);
                        iZzbd = zzga.zzbd(iZzy);
                        iZzb = iZzbb + iZzbd + iZzy;
                        iZzb3 += iZzb;
                    }
                    i3 = 0;
                    z = false;
                    break;
                case 36:
                    iZzy = zzit.zzx((List) unsafe2.getObject(t, j2));
                    if (iZzy > 0) {
                        if (this.zzzi) {
                            unsafe2.putInt(t, i, iZzy);
                        }
                        iZzbb = zzga.zzbb(i17);
                        iZzbd = zzga.zzbd(iZzy);
                        iZzb = iZzbb + iZzbd + iZzy;
                        iZzb3 += iZzb;
                    }
                    i3 = 0;
                    z = false;
                    break;
                case 37:
                    iZzy = zzit.zzq((List) unsafe2.getObject(t, j2));
                    if (iZzy > 0) {
                        if (this.zzzi) {
                            unsafe2.putInt(t, i, iZzy);
                        }
                        iZzbb = zzga.zzbb(i17);
                        iZzbd = zzga.zzbd(iZzy);
                        iZzb = iZzbb + iZzbd + iZzy;
                        iZzb3 += iZzb;
                    }
                    i3 = 0;
                    z = false;
                    break;
                case 38:
                    iZzy = zzit.zzr((List) unsafe2.getObject(t, j2));
                    if (iZzy > 0) {
                        if (this.zzzi) {
                            unsafe2.putInt(t, i, iZzy);
                        }
                        iZzbb = zzga.zzbb(i17);
                        iZzbd = zzga.zzbd(iZzy);
                        iZzb = iZzbb + iZzbd + iZzy;
                        iZzb3 += iZzb;
                    }
                    i3 = 0;
                    z = false;
                    break;
                case 39:
                    iZzy = zzit.zzu((List) unsafe2.getObject(t, j2));
                    if (iZzy > 0) {
                        if (this.zzzi) {
                            unsafe2.putInt(t, i, iZzy);
                        }
                        iZzbb = zzga.zzbb(i17);
                        iZzbd = zzga.zzbd(iZzy);
                        iZzb = iZzbb + iZzbd + iZzy;
                        iZzb3 += iZzb;
                    }
                    i3 = 0;
                    z = false;
                    break;
                case 40:
                    iZzy = zzit.zzy((List) unsafe2.getObject(t, j2));
                    if (iZzy > 0) {
                        if (this.zzzi) {
                            unsafe2.putInt(t, i, iZzy);
                        }
                        iZzbb = zzga.zzbb(i17);
                        iZzbd = zzga.zzbd(iZzy);
                        iZzb = iZzbb + iZzbd + iZzy;
                        iZzb3 += iZzb;
                    }
                    i3 = 0;
                    z = false;
                    break;
                case 41:
                    iZzy = zzit.zzx((List) unsafe2.getObject(t, j2));
                    if (iZzy > 0) {
                        if (this.zzzi) {
                            unsafe2.putInt(t, i, iZzy);
                        }
                        iZzbb = zzga.zzbb(i17);
                        iZzbd = zzga.zzbd(iZzy);
                        iZzb = iZzbb + iZzbd + iZzy;
                        iZzb3 += iZzb;
                    }
                    i3 = 0;
                    z = false;
                    break;
                case 42:
                    iZzy = zzit.zzz((List) unsafe2.getObject(t, j2));
                    if (iZzy > 0) {
                        if (this.zzzi) {
                            unsafe2.putInt(t, i, iZzy);
                        }
                        iZzbb = zzga.zzbb(i17);
                        iZzbd = zzga.zzbd(iZzy);
                        iZzb = iZzbb + iZzbd + iZzy;
                        iZzb3 += iZzb;
                    }
                    i3 = 0;
                    z = false;
                    break;
                case 43:
                    iZzy = zzit.zzv((List) unsafe2.getObject(t, j2));
                    if (iZzy > 0) {
                        if (this.zzzi) {
                            unsafe2.putInt(t, i, iZzy);
                        }
                        iZzbb = zzga.zzbb(i17);
                        iZzbd = zzga.zzbd(iZzy);
                        iZzb = iZzbb + iZzbd + iZzy;
                        iZzb3 += iZzb;
                    }
                    i3 = 0;
                    z = false;
                    break;
                case 44:
                    iZzy = zzit.zzt((List) unsafe2.getObject(t, j2));
                    if (iZzy > 0) {
                        if (this.zzzi) {
                            unsafe2.putInt(t, i, iZzy);
                        }
                        iZzbb = zzga.zzbb(i17);
                        iZzbd = zzga.zzbd(iZzy);
                        iZzb = iZzbb + iZzbd + iZzy;
                        iZzb3 += iZzb;
                    }
                    i3 = 0;
                    z = false;
                    break;
                case 45:
                    iZzy = zzit.zzx((List) unsafe2.getObject(t, j2));
                    if (iZzy > 0) {
                        if (this.zzzi) {
                            unsafe2.putInt(t, i, iZzy);
                        }
                        iZzbb = zzga.zzbb(i17);
                        iZzbd = zzga.zzbd(iZzy);
                        iZzb = iZzbb + iZzbd + iZzy;
                        iZzb3 += iZzb;
                    }
                    i3 = 0;
                    z = false;
                    break;
                case 46:
                    iZzy = zzit.zzy((List) unsafe2.getObject(t, j2));
                    if (iZzy > 0) {
                        if (this.zzzi) {
                            unsafe2.putInt(t, i, iZzy);
                        }
                        iZzbb = zzga.zzbb(i17);
                        iZzbd = zzga.zzbd(iZzy);
                        iZzb = iZzbb + iZzbd + iZzy;
                        iZzb3 += iZzb;
                    }
                    i3 = 0;
                    z = false;
                    break;
                case 47:
                    iZzy = zzit.zzw((List) unsafe2.getObject(t, j2));
                    if (iZzy > 0) {
                        if (this.zzzi) {
                            unsafe2.putInt(t, i, iZzy);
                        }
                        iZzbb = zzga.zzbb(i17);
                        iZzbd = zzga.zzbd(iZzy);
                        iZzb = iZzbb + iZzbd + iZzy;
                        iZzb3 += iZzb;
                    }
                    i3 = 0;
                    z = false;
                    break;
                case 48:
                    iZzy = zzit.zzs((List) unsafe2.getObject(t, j2));
                    if (iZzy > 0) {
                        if (this.zzzi) {
                            unsafe2.putInt(t, i, iZzy);
                        }
                        iZzbb = zzga.zzbb(i17);
                        iZzbd = zzga.zzbd(iZzy);
                        iZzb = iZzbb + iZzbd + iZzy;
                        iZzb3 += iZzb;
                    }
                    i3 = 0;
                    z = false;
                    break;
                case 49:
                    iZzb = zzit.zzd(i17, (List) unsafe2.getObject(t, j2), zzbn(i15));
                    iZzb3 += iZzb;
                    i3 = 0;
                    z = false;
                    break;
                case 50:
                    iZzb = this.zzzq.zzb(i17, unsafe2.getObject(t, j2), zzbo(i15));
                    iZzb3 += iZzb;
                    i3 = 0;
                    z = false;
                    break;
                case 51:
                    if (zza(t, i17, i15)) {
                        iZzb = zzga.zzb(i17, 0.0d);
                        iZzb3 += iZzb;
                    }
                    i3 = 0;
                    z = false;
                    break;
                case 52:
                    if (zza(t, i17, i15)) {
                        iZzo = zzga.zzb(i17, 0.0f);
                        iZzb3 += iZzo;
                    }
                    i3 = 0;
                    z = false;
                    break;
                case 53:
                    if (zza(t, i17, i15)) {
                        iZzb = zzga.zzd(i17, zzi(t, j2));
                        iZzb3 += iZzb;
                    }
                    i3 = 0;
                    z = false;
                    break;
                case 54:
                    if (zza(t, i17, i15)) {
                        iZzb = zzga.zze(i17, zzi(t, j2));
                        iZzb3 += iZzb;
                    }
                    i3 = 0;
                    z = false;
                    break;
                case 55:
                    if (zza(t, i17, i15)) {
                        iZzb = zzga.zzk(i17, zzh(t, j2));
                        iZzb3 += iZzb;
                    }
                    i3 = 0;
                    z = false;
                    break;
                case 56:
                    if (zza(t, i17, i15)) {
                        iZzb = zzga.zzg(i17, 0L);
                        iZzb3 += iZzb;
                    }
                    i3 = 0;
                    z = false;
                    break;
                case 57:
                    if (zza(t, i17, i15)) {
                        iZzo = zzga.zzn(i17, 0);
                        iZzb3 += iZzo;
                    }
                    i3 = 0;
                    z = false;
                    break;
                case 58:
                    if (zza(t, i17, i15)) {
                        iZzb = zzga.zzb(i17, true);
                        iZzb3 += iZzb;
                    }
                    i3 = 0;
                    z = false;
                    break;
                case 59:
                    if (zza(t, i17, i15)) {
                        Object object2 = unsafe2.getObject(t, j2);
                        if (object2 instanceof zzfh) {
                            iZzb = zzga.zzc(i17, (zzfh) object2);
                        } else {
                            iZzb = zzga.zzb(i17, (String) object2);
                        }
                        iZzb3 += iZzb;
                    }
                    i3 = 0;
                    z = false;
                    break;
                case 60:
                    if (zza(t, i17, i15)) {
                        iZzb = zzit.zzc(i17, unsafe2.getObject(t, j2), zzbn(i15));
                        iZzb3 += iZzb;
                    }
                    i3 = 0;
                    z = false;
                    break;
                case 61:
                    if (zza(t, i17, i15)) {
                        iZzb = zzga.zzc(i17, (zzfh) unsafe2.getObject(t, j2));
                        iZzb3 += iZzb;
                    }
                    i3 = 0;
                    z = false;
                    break;
                case 62:
                    if (zza(t, i17, i15)) {
                        iZzb = zzga.zzl(i17, zzh(t, j2));
                        iZzb3 += iZzb;
                    }
                    i3 = 0;
                    z = false;
                    break;
                case 63:
                    if (zza(t, i17, i15)) {
                        iZzb = zzga.zzp(i17, zzh(t, j2));
                        iZzb3 += iZzb;
                    }
                    i3 = 0;
                    z = false;
                    break;
                case 64:
                    if (zza(t, i17, i15)) {
                        iZzo = zzga.zzo(i17, 0);
                        iZzb3 += iZzo;
                    }
                    i3 = 0;
                    z = false;
                    break;
                case 65:
                    if (zza(t, i17, i15)) {
                        iZzb = zzga.zzh(i17, 0L);
                        iZzb3 += iZzb;
                    }
                    i3 = 0;
                    z = false;
                    break;
                case 66:
                    if (zza(t, i17, i15)) {
                        iZzb = zzga.zzm(i17, zzh(t, j2));
                        iZzb3 += iZzb;
                    }
                    i3 = 0;
                    z = false;
                    break;
                case 67:
                    if (zza(t, i17, i15)) {
                        iZzb = zzga.zzf(i17, zzi(t, j2));
                        iZzb3 += iZzb;
                    }
                    i3 = 0;
                    z = false;
                    break;
                case 68:
                    if (zza(t, i17, i15)) {
                        iZzb = zzga.zzc(i17, (zzic) unsafe2.getObject(t, j2), zzbn(i15));
                        iZzb3 += iZzb;
                    }
                    i3 = 0;
                    z = false;
                    break;
                default:
                    i3 = 0;
                    z = false;
                    break;
            }
            i15 += 3;
            i7 = i3;
            i6 = i18;
        }
        int iZzc = i7;
        int iZza = iZzb3 + zza(this.zzzo, t);
        if (!this.zzzf) {
            return iZza;
        }
        zzgi<T> zzgiVarZzf = this.zzzp.zzf(t);
        for (int i21 = iZzc; i21 < zzgiVarZzf.zzth.zzhx(); i21++) {
            Map.Entry entryZzbv = zzgiVarZzf.zzth.zzbv(i21);
            iZzc += zzgi.zzc((zzgk) entryZzbv.getKey(), entryZzbv.getValue());
        }
        for (Map.Entry entry : zzgiVarZzf.zzth.zzhy()) {
            iZzc += zzgi.zzc((zzgk) entry.getKey(), entry.getValue());
        }
        return iZza + iZzc;
    }

    private static <UT, UB> int zza(zzjj<UT, UB> zzjjVar, T t) {
        return zzjjVar.zzs(zzjjVar.zzw(t));
    }

    private static List<?> zze(Object obj, long j) {
        return (List) zzjp.zzp(obj, j);
    }

    /* JADX WARN: Code duplicated, block: B:178:0x054a  */
    /* JADX WARN: Code duplicated, block: B:9:0x0032  */
    @Override // com.google.android.gms.internal.vision.zzir
    public final void zza(T t, zzkg zzkgVar) throws IOException {
        Iterator it;
        Map.Entry<?, ?> entry;
        Iterator itDescendingIterator;
        Map.Entry<?, ?> entry2;
        if (zzkgVar.zzfj() == zzgs.zzf.zzxd) {
            zza(this.zzzo, t, zzkgVar);
            if (this.zzzf) {
                zzgi<T> zzgiVarZzf = this.zzzp.zzf(t);
                if (zzgiVarZzf.zzth.isEmpty()) {
                    itDescendingIterator = null;
                    entry2 = null;
                } else {
                    itDescendingIterator = zzgiVarZzf.descendingIterator();
                    entry2 = (Map.Entry) itDescendingIterator.next();
                }
            } else {
                itDescendingIterator = null;
                entry2 = null;
            }
            for (int length = this.zzza.length - 3; length >= 0; length -= 3) {
                int iZzbq = zzbq(length);
                int i = this.zzza[length];
                while (entry2 != null && this.zzzp.zza(entry2) > i) {
                    this.zzzp.zza(zzkgVar, entry2);
                    entry2 = itDescendingIterator.hasNext() ? (Map.Entry) itDescendingIterator.next() : null;
                }
                switch ((iZzbq & 267386880) >>> 20) {
                    case 0:
                        if (zza(t, length)) {
                            zzkgVar.zza(i, zzjp.zzo(t, iZzbq & 1048575));
                        }
                        break;
                    case 1:
                        if (zza(t, length)) {
                            zzkgVar.zza(i, zzjp.zzn(t, iZzbq & 1048575));
                        }
                        break;
                    case 2:
                        if (zza(t, length)) {
                            zzkgVar.zzi(i, zzjp.zzl(t, iZzbq & 1048575));
                        }
                        break;
                    case 3:
                        if (zza(t, length)) {
                            zzkgVar.zza(i, zzjp.zzl(t, iZzbq & 1048575));
                        }
                        break;
                    case 4:
                        if (zza(t, length)) {
                            zzkgVar.zzg(i, zzjp.zzk(t, iZzbq & 1048575));
                        }
                        break;
                    case 5:
                        if (zza(t, length)) {
                            zzkgVar.zzc(i, zzjp.zzl(t, iZzbq & 1048575));
                        }
                        break;
                    case 6:
                        if (zza(t, length)) {
                            zzkgVar.zzj(i, zzjp.zzk(t, iZzbq & 1048575));
                        }
                        break;
                    case 7:
                        if (zza(t, length)) {
                            zzkgVar.zza(i, zzjp.zzm(t, iZzbq & 1048575));
                        }
                        break;
                    case 8:
                        if (zza(t, length)) {
                            zza(i, zzjp.zzp(t, iZzbq & 1048575), zzkgVar);
                        }
                        break;
                    case 9:
                        if (zza(t, length)) {
                            zzkgVar.zza(i, zzjp.zzp(t, iZzbq & 1048575), zzbn(length));
                        }
                        break;
                    case 10:
                        if (zza(t, length)) {
                            zzkgVar.zza(i, (zzfh) zzjp.zzp(t, iZzbq & 1048575));
                        }
                        break;
                    case 11:
                        if (zza(t, length)) {
                            zzkgVar.zzh(i, zzjp.zzk(t, iZzbq & 1048575));
                        }
                        break;
                    case 12:
                        if (zza(t, length)) {
                            zzkgVar.zzr(i, zzjp.zzk(t, iZzbq & 1048575));
                        }
                        break;
                    case 13:
                        if (zza(t, length)) {
                            zzkgVar.zzq(i, zzjp.zzk(t, iZzbq & 1048575));
                        }
                        break;
                    case 14:
                        if (zza(t, length)) {
                            zzkgVar.zzj(i, zzjp.zzl(t, iZzbq & 1048575));
                        }
                        break;
                    case 15:
                        if (zza(t, length)) {
                            zzkgVar.zzi(i, zzjp.zzk(t, iZzbq & 1048575));
                        }
                        break;
                    case 16:
                        if (zza(t, length)) {
                            zzkgVar.zzb(i, zzjp.zzl(t, iZzbq & 1048575));
                        }
                        break;
                    case 17:
                        if (zza(t, length)) {
                            zzkgVar.zzb(i, zzjp.zzp(t, iZzbq & 1048575), zzbn(length));
                        }
                        break;
                    case 18:
                        zzit.zza(this.zzza[length], (List<Double>) zzjp.zzp(t, iZzbq & 1048575), zzkgVar, false);
                        break;
                    case 19:
                        zzit.zzb(this.zzza[length], (List<Float>) zzjp.zzp(t, iZzbq & 1048575), zzkgVar, false);
                        break;
                    case 20:
                        zzit.zzc(this.zzza[length], (List) zzjp.zzp(t, iZzbq & 1048575), zzkgVar, false);
                        break;
                    case 21:
                        zzit.zzd(this.zzza[length], (List) zzjp.zzp(t, iZzbq & 1048575), zzkgVar, false);
                        break;
                    case 22:
                        zzit.zzh(this.zzza[length], (List) zzjp.zzp(t, iZzbq & 1048575), zzkgVar, false);
                        break;
                    case 23:
                        zzit.zzf(this.zzza[length], (List) zzjp.zzp(t, iZzbq & 1048575), zzkgVar, false);
                        break;
                    case 24:
                        zzit.zzk(this.zzza[length], (List) zzjp.zzp(t, iZzbq & 1048575), zzkgVar, false);
                        break;
                    case 25:
                        zzit.zzn(this.zzza[length], (List) zzjp.zzp(t, iZzbq & 1048575), zzkgVar, false);
                        break;
                    case 26:
                        zzit.zza(this.zzza[length], (List<String>) zzjp.zzp(t, iZzbq & 1048575), zzkgVar);
                        break;
                    case 27:
                        zzit.zza(this.zzza[length], (List<?>) zzjp.zzp(t, iZzbq & 1048575), zzkgVar, zzbn(length));
                        break;
                    case 28:
                        zzit.zzb(this.zzza[length], (List) zzjp.zzp(t, iZzbq & 1048575), zzkgVar);
                        break;
                    case 29:
                        zzit.zzi(this.zzza[length], (List) zzjp.zzp(t, iZzbq & 1048575), zzkgVar, false);
                        break;
                    case 30:
                        zzit.zzm(this.zzza[length], (List) zzjp.zzp(t, iZzbq & 1048575), zzkgVar, false);
                        break;
                    case 31:
                        zzit.zzl(this.zzza[length], (List) zzjp.zzp(t, iZzbq & 1048575), zzkgVar, false);
                        break;
                    case 32:
                        zzit.zzg(this.zzza[length], (List) zzjp.zzp(t, iZzbq & 1048575), zzkgVar, false);
                        break;
                    case 33:
                        zzit.zzj(this.zzza[length], (List) zzjp.zzp(t, iZzbq & 1048575), zzkgVar, false);
                        break;
                    case 34:
                        zzit.zze(this.zzza[length], (List) zzjp.zzp(t, iZzbq & 1048575), zzkgVar, false);
                        break;
                    case 35:
                        zzit.zza(this.zzza[length], (List<Double>) zzjp.zzp(t, iZzbq & 1048575), zzkgVar, true);
                        break;
                    case 36:
                        zzit.zzb(this.zzza[length], (List<Float>) zzjp.zzp(t, iZzbq & 1048575), zzkgVar, true);
                        break;
                    case 37:
                        zzit.zzc(this.zzza[length], (List) zzjp.zzp(t, iZzbq & 1048575), zzkgVar, true);
                        break;
                    case 38:
                        zzit.zzd(this.zzza[length], (List) zzjp.zzp(t, iZzbq & 1048575), zzkgVar, true);
                        break;
                    case 39:
                        zzit.zzh(this.zzza[length], (List) zzjp.zzp(t, iZzbq & 1048575), zzkgVar, true);
                        break;
                    case 40:
                        zzit.zzf(this.zzza[length], (List) zzjp.zzp(t, iZzbq & 1048575), zzkgVar, true);
                        break;
                    case 41:
                        zzit.zzk(this.zzza[length], (List) zzjp.zzp(t, iZzbq & 1048575), zzkgVar, true);
                        break;
                    case 42:
                        zzit.zzn(this.zzza[length], (List) zzjp.zzp(t, iZzbq & 1048575), zzkgVar, true);
                        break;
                    case 43:
                        zzit.zzi(this.zzza[length], (List) zzjp.zzp(t, iZzbq & 1048575), zzkgVar, true);
                        break;
                    case 44:
                        zzit.zzm(this.zzza[length], (List) zzjp.zzp(t, iZzbq & 1048575), zzkgVar, true);
                        break;
                    case 45:
                        zzit.zzl(this.zzza[length], (List) zzjp.zzp(t, iZzbq & 1048575), zzkgVar, true);
                        break;
                    case 46:
                        zzit.zzg(this.zzza[length], (List) zzjp.zzp(t, iZzbq & 1048575), zzkgVar, true);
                        break;
                    case 47:
                        zzit.zzj(this.zzza[length], (List) zzjp.zzp(t, iZzbq & 1048575), zzkgVar, true);
                        break;
                    case 48:
                        zzit.zze(this.zzza[length], (List) zzjp.zzp(t, iZzbq & 1048575), zzkgVar, true);
                        break;
                    case 49:
                        zzit.zzb(this.zzza[length], (List<?>) zzjp.zzp(t, iZzbq & 1048575), zzkgVar, zzbn(length));
                        break;
                    case 50:
                        zza(zzkgVar, i, zzjp.zzp(t, iZzbq & 1048575), length);
                        break;
                    case 51:
                        if (zza(t, i, length)) {
                            zzkgVar.zza(i, zzf(t, iZzbq & 1048575));
                        }
                        break;
                    case 52:
                        if (zza(t, i, length)) {
                            zzkgVar.zza(i, zzg(t, iZzbq & 1048575));
                        }
                        break;
                    case 53:
                        if (zza(t, i, length)) {
                            zzkgVar.zzi(i, zzi(t, iZzbq & 1048575));
                        }
                        break;
                    case 54:
                        if (zza(t, i, length)) {
                            zzkgVar.zza(i, zzi(t, iZzbq & 1048575));
                        }
                        break;
                    case 55:
                        if (zza(t, i, length)) {
                            zzkgVar.zzg(i, zzh(t, iZzbq & 1048575));
                        }
                        break;
                    case 56:
                        if (zza(t, i, length)) {
                            zzkgVar.zzc(i, zzi(t, iZzbq & 1048575));
                        }
                        break;
                    case 57:
                        if (zza(t, i, length)) {
                            zzkgVar.zzj(i, zzh(t, iZzbq & 1048575));
                        }
                        break;
                    case 58:
                        if (zza(t, i, length)) {
                            zzkgVar.zza(i, zzj(t, iZzbq & 1048575));
                        }
                        break;
                    case 59:
                        if (zza(t, i, length)) {
                            zza(i, zzjp.zzp(t, iZzbq & 1048575), zzkgVar);
                        }
                        break;
                    case 60:
                        if (zza(t, i, length)) {
                            zzkgVar.zza(i, zzjp.zzp(t, iZzbq & 1048575), zzbn(length));
                        }
                        break;
                    case 61:
                        if (zza(t, i, length)) {
                            zzkgVar.zza(i, (zzfh) zzjp.zzp(t, iZzbq & 1048575));
                        }
                        break;
                    case 62:
                        if (zza(t, i, length)) {
                            zzkgVar.zzh(i, zzh(t, iZzbq & 1048575));
                        }
                        break;
                    case 63:
                        if (zza(t, i, length)) {
                            zzkgVar.zzr(i, zzh(t, iZzbq & 1048575));
                        }
                        break;
                    case 64:
                        if (zza(t, i, length)) {
                            zzkgVar.zzq(i, zzh(t, iZzbq & 1048575));
                        }
                        break;
                    case 65:
                        if (zza(t, i, length)) {
                            zzkgVar.zzj(i, zzi(t, iZzbq & 1048575));
                        }
                        break;
                    case 66:
                        if (zza(t, i, length)) {
                            zzkgVar.zzi(i, zzh(t, iZzbq & 1048575));
                        }
                        break;
                    case 67:
                        if (zza(t, i, length)) {
                            zzkgVar.zzb(i, zzi(t, iZzbq & 1048575));
                        }
                        break;
                    case 68:
                        if (zza(t, i, length)) {
                            zzkgVar.zzb(i, zzjp.zzp(t, iZzbq & 1048575), zzbn(length));
                        }
                        break;
                }
            }
            while (entry2 != null) {
                this.zzzp.zza(zzkgVar, entry2);
                entry2 = itDescendingIterator.hasNext() ? (Map.Entry) itDescendingIterator.next() : null;
            }
            return;
        }
        if (this.zzzh) {
            if (this.zzzf) {
                zzgi<T> zzgiVarZzf2 = this.zzzp.zzf(t);
                if (zzgiVarZzf2.zzth.isEmpty()) {
                    it = null;
                    entry = null;
                } else {
                    it = zzgiVarZzf2.iterator();
                    entry = (Map.Entry) it.next();
                }
            } else {
                it = null;
                entry = null;
            }
            int length2 = this.zzza.length;
            for (int i2 = 0; i2 < length2; i2 += 3) {
                int iZzbq2 = zzbq(i2);
                int i3 = this.zzza[i2];
                while (entry != null && this.zzzp.zza(entry) <= i3) {
                    this.zzzp.zza(zzkgVar, entry);
                    entry = it.hasNext() ? (Map.Entry) it.next() : null;
                }
                switch ((iZzbq2 & 267386880) >>> 20) {
                    case 0:
                        if (zza(t, i2)) {
                            zzkgVar.zza(i3, zzjp.zzo(t, iZzbq2 & 1048575));
                        }
                        break;
                    case 1:
                        if (zza(t, i2)) {
                            zzkgVar.zza(i3, zzjp.zzn(t, iZzbq2 & 1048575));
                        }
                        break;
                    case 2:
                        if (zza(t, i2)) {
                            zzkgVar.zzi(i3, zzjp.zzl(t, iZzbq2 & 1048575));
                        }
                        break;
                    case 3:
                        if (zza(t, i2)) {
                            zzkgVar.zza(i3, zzjp.zzl(t, iZzbq2 & 1048575));
                        }
                        break;
                    case 4:
                        if (zza(t, i2)) {
                            zzkgVar.zzg(i3, zzjp.zzk(t, iZzbq2 & 1048575));
                        }
                        break;
                    case 5:
                        if (zza(t, i2)) {
                            zzkgVar.zzc(i3, zzjp.zzl(t, iZzbq2 & 1048575));
                        }
                        break;
                    case 6:
                        if (zza(t, i2)) {
                            zzkgVar.zzj(i3, zzjp.zzk(t, iZzbq2 & 1048575));
                        }
                        break;
                    case 7:
                        if (zza(t, i2)) {
                            zzkgVar.zza(i3, zzjp.zzm(t, iZzbq2 & 1048575));
                        }
                        break;
                    case 8:
                        if (zza(t, i2)) {
                            zza(i3, zzjp.zzp(t, iZzbq2 & 1048575), zzkgVar);
                        }
                        break;
                    case 9:
                        if (zza(t, i2)) {
                            zzkgVar.zza(i3, zzjp.zzp(t, iZzbq2 & 1048575), zzbn(i2));
                        }
                        break;
                    case 10:
                        if (zza(t, i2)) {
                            zzkgVar.zza(i3, (zzfh) zzjp.zzp(t, iZzbq2 & 1048575));
                        }
                        break;
                    case 11:
                        if (zza(t, i2)) {
                            zzkgVar.zzh(i3, zzjp.zzk(t, iZzbq2 & 1048575));
                        }
                        break;
                    case 12:
                        if (zza(t, i2)) {
                            zzkgVar.zzr(i3, zzjp.zzk(t, iZzbq2 & 1048575));
                        }
                        break;
                    case 13:
                        if (zza(t, i2)) {
                            zzkgVar.zzq(i3, zzjp.zzk(t, iZzbq2 & 1048575));
                        }
                        break;
                    case 14:
                        if (zza(t, i2)) {
                            zzkgVar.zzj(i3, zzjp.zzl(t, iZzbq2 & 1048575));
                        }
                        break;
                    case 15:
                        if (zza(t, i2)) {
                            zzkgVar.zzi(i3, zzjp.zzk(t, iZzbq2 & 1048575));
                        }
                        break;
                    case 16:
                        if (zza(t, i2)) {
                            zzkgVar.zzb(i3, zzjp.zzl(t, iZzbq2 & 1048575));
                        }
                        break;
                    case 17:
                        if (zza(t, i2)) {
                            zzkgVar.zzb(i3, zzjp.zzp(t, iZzbq2 & 1048575), zzbn(i2));
                        }
                        break;
                    case 18:
                        zzit.zza(this.zzza[i2], (List<Double>) zzjp.zzp(t, iZzbq2 & 1048575), zzkgVar, false);
                        break;
                    case 19:
                        zzit.zzb(this.zzza[i2], (List<Float>) zzjp.zzp(t, iZzbq2 & 1048575), zzkgVar, false);
                        break;
                    case 20:
                        zzit.zzc(this.zzza[i2], (List) zzjp.zzp(t, iZzbq2 & 1048575), zzkgVar, false);
                        break;
                    case 21:
                        zzit.zzd(this.zzza[i2], (List) zzjp.zzp(t, iZzbq2 & 1048575), zzkgVar, false);
                        break;
                    case 22:
                        zzit.zzh(this.zzza[i2], (List) zzjp.zzp(t, iZzbq2 & 1048575), zzkgVar, false);
                        break;
                    case 23:
                        zzit.zzf(this.zzza[i2], (List) zzjp.zzp(t, iZzbq2 & 1048575), zzkgVar, false);
                        break;
                    case 24:
                        zzit.zzk(this.zzza[i2], (List) zzjp.zzp(t, iZzbq2 & 1048575), zzkgVar, false);
                        break;
                    case 25:
                        zzit.zzn(this.zzza[i2], (List) zzjp.zzp(t, iZzbq2 & 1048575), zzkgVar, false);
                        break;
                    case 26:
                        zzit.zza(this.zzza[i2], (List<String>) zzjp.zzp(t, iZzbq2 & 1048575), zzkgVar);
                        break;
                    case 27:
                        zzit.zza(this.zzza[i2], (List<?>) zzjp.zzp(t, iZzbq2 & 1048575), zzkgVar, zzbn(i2));
                        break;
                    case 28:
                        zzit.zzb(this.zzza[i2], (List) zzjp.zzp(t, iZzbq2 & 1048575), zzkgVar);
                        break;
                    case 29:
                        zzit.zzi(this.zzza[i2], (List) zzjp.zzp(t, iZzbq2 & 1048575), zzkgVar, false);
                        break;
                    case 30:
                        zzit.zzm(this.zzza[i2], (List) zzjp.zzp(t, iZzbq2 & 1048575), zzkgVar, false);
                        break;
                    case 31:
                        zzit.zzl(this.zzza[i2], (List) zzjp.zzp(t, iZzbq2 & 1048575), zzkgVar, false);
                        break;
                    case 32:
                        zzit.zzg(this.zzza[i2], (List) zzjp.zzp(t, iZzbq2 & 1048575), zzkgVar, false);
                        break;
                    case 33:
                        zzit.zzj(this.zzza[i2], (List) zzjp.zzp(t, iZzbq2 & 1048575), zzkgVar, false);
                        break;
                    case 34:
                        zzit.zze(this.zzza[i2], (List) zzjp.zzp(t, iZzbq2 & 1048575), zzkgVar, false);
                        break;
                    case 35:
                        zzit.zza(this.zzza[i2], (List<Double>) zzjp.zzp(t, iZzbq2 & 1048575), zzkgVar, true);
                        break;
                    case 36:
                        zzit.zzb(this.zzza[i2], (List<Float>) zzjp.zzp(t, iZzbq2 & 1048575), zzkgVar, true);
                        break;
                    case 37:
                        zzit.zzc(this.zzza[i2], (List) zzjp.zzp(t, iZzbq2 & 1048575), zzkgVar, true);
                        break;
                    case 38:
                        zzit.zzd(this.zzza[i2], (List) zzjp.zzp(t, iZzbq2 & 1048575), zzkgVar, true);
                        break;
                    case 39:
                        zzit.zzh(this.zzza[i2], (List) zzjp.zzp(t, iZzbq2 & 1048575), zzkgVar, true);
                        break;
                    case 40:
                        zzit.zzf(this.zzza[i2], (List) zzjp.zzp(t, iZzbq2 & 1048575), zzkgVar, true);
                        break;
                    case 41:
                        zzit.zzk(this.zzza[i2], (List) zzjp.zzp(t, iZzbq2 & 1048575), zzkgVar, true);
                        break;
                    case 42:
                        zzit.zzn(this.zzza[i2], (List) zzjp.zzp(t, iZzbq2 & 1048575), zzkgVar, true);
                        break;
                    case 43:
                        zzit.zzi(this.zzza[i2], (List) zzjp.zzp(t, iZzbq2 & 1048575), zzkgVar, true);
                        break;
                    case 44:
                        zzit.zzm(this.zzza[i2], (List) zzjp.zzp(t, iZzbq2 & 1048575), zzkgVar, true);
                        break;
                    case 45:
                        zzit.zzl(this.zzza[i2], (List) zzjp.zzp(t, iZzbq2 & 1048575), zzkgVar, true);
                        break;
                    case 46:
                        zzit.zzg(this.zzza[i2], (List) zzjp.zzp(t, iZzbq2 & 1048575), zzkgVar, true);
                        break;
                    case 47:
                        zzit.zzj(this.zzza[i2], (List) zzjp.zzp(t, iZzbq2 & 1048575), zzkgVar, true);
                        break;
                    case 48:
                        zzit.zze(this.zzza[i2], (List) zzjp.zzp(t, iZzbq2 & 1048575), zzkgVar, true);
                        break;
                    case 49:
                        zzit.zzb(this.zzza[i2], (List<?>) zzjp.zzp(t, iZzbq2 & 1048575), zzkgVar, zzbn(i2));
                        break;
                    case 50:
                        zza(zzkgVar, i3, zzjp.zzp(t, iZzbq2 & 1048575), i2);
                        break;
                    case 51:
                        if (zza(t, i3, i2)) {
                            zzkgVar.zza(i3, zzf(t, iZzbq2 & 1048575));
                        }
                        break;
                    case 52:
                        if (zza(t, i3, i2)) {
                            zzkgVar.zza(i3, zzg(t, iZzbq2 & 1048575));
                        }
                        break;
                    case 53:
                        if (zza(t, i3, i2)) {
                            zzkgVar.zzi(i3, zzi(t, iZzbq2 & 1048575));
                        }
                        break;
                    case 54:
                        if (zza(t, i3, i2)) {
                            zzkgVar.zza(i3, zzi(t, iZzbq2 & 1048575));
                        }
                        break;
                    case 55:
                        if (zza(t, i3, i2)) {
                            zzkgVar.zzg(i3, zzh(t, iZzbq2 & 1048575));
                        }
                        break;
                    case 56:
                        if (zza(t, i3, i2)) {
                            zzkgVar.zzc(i3, zzi(t, iZzbq2 & 1048575));
                        }
                        break;
                    case 57:
                        if (zza(t, i3, i2)) {
                            zzkgVar.zzj(i3, zzh(t, iZzbq2 & 1048575));
                        }
                        break;
                    case 58:
                        if (zza(t, i3, i2)) {
                            zzkgVar.zza(i3, zzj(t, iZzbq2 & 1048575));
                        }
                        break;
                    case 59:
                        if (zza(t, i3, i2)) {
                            zza(i3, zzjp.zzp(t, iZzbq2 & 1048575), zzkgVar);
                        }
                        break;
                    case 60:
                        if (zza(t, i3, i2)) {
                            zzkgVar.zza(i3, zzjp.zzp(t, iZzbq2 & 1048575), zzbn(i2));
                        }
                        break;
                    case 61:
                        if (zza(t, i3, i2)) {
                            zzkgVar.zza(i3, (zzfh) zzjp.zzp(t, iZzbq2 & 1048575));
                        }
                        break;
                    case 62:
                        if (zza(t, i3, i2)) {
                            zzkgVar.zzh(i3, zzh(t, iZzbq2 & 1048575));
                        }
                        break;
                    case 63:
                        if (zza(t, i3, i2)) {
                            zzkgVar.zzr(i3, zzh(t, iZzbq2 & 1048575));
                        }
                        break;
                    case 64:
                        if (zza(t, i3, i2)) {
                            zzkgVar.zzq(i3, zzh(t, iZzbq2 & 1048575));
                        }
                        break;
                    case 65:
                        if (zza(t, i3, i2)) {
                            zzkgVar.zzj(i3, zzi(t, iZzbq2 & 1048575));
                        }
                        break;
                    case 66:
                        if (zza(t, i3, i2)) {
                            zzkgVar.zzi(i3, zzh(t, iZzbq2 & 1048575));
                        }
                        break;
                    case 67:
                        if (zza(t, i3, i2)) {
                            zzkgVar.zzb(i3, zzi(t, iZzbq2 & 1048575));
                        }
                        break;
                    case 68:
                        if (zza(t, i3, i2)) {
                            zzkgVar.zzb(i3, zzjp.zzp(t, iZzbq2 & 1048575), zzbn(i2));
                        }
                        break;
                }
            }
            while (entry != null) {
                this.zzzp.zza(zzkgVar, entry);
                entry = it.hasNext() ? (Map.Entry) it.next() : null;
            }
            zza(this.zzzo, t, zzkgVar);
            return;
        }
        zzb(t, zzkgVar);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0023  */
    private final void zzb(T t, zzkg zzkgVar) throws IOException {
        Iterator it;
        Map.Entry<?, ?> entry;
        int i;
        if (this.zzzf) {
            zzgi<T> zzgiVarZzf = this.zzzp.zzf(t);
            if (zzgiVarZzf.zzth.isEmpty()) {
                it = null;
                entry = null;
            } else {
                it = zzgiVarZzf.iterator();
                entry = (Map.Entry) it.next();
            }
        } else {
            it = null;
            entry = null;
        }
        int length = this.zzza.length;
        Unsafe unsafe = zzyz;
        int i2 = 1048575;
        int i3 = 0;
        for (int i4 = 0; i4 < length; i4 += 3) {
            int iZzbq = zzbq(i4);
            int[] iArr = this.zzza;
            int i5 = iArr[i4];
            int i6 = (iZzbq & 267386880) >>> 20;
            if (this.zzzh || i6 > 17) {
                i = 0;
            } else {
                int i7 = iArr[i4 + 2];
                int i8 = i7 & 1048575;
                if (i8 != i2) {
                    i3 = unsafe.getInt(t, i8);
                    i2 = i8;
                }
                i = 1 << (i7 >>> 20);
            }
            while (entry != null && this.zzzp.zza(entry) <= i5) {
                this.zzzp.zza(zzkgVar, entry);
                entry = it.hasNext() ? (Map.Entry) it.next() : null;
            }
            long j = iZzbq & 1048575;
            switch (i6) {
                case 0:
                    if ((i3 & i) != 0) {
                        zzkgVar.zza(i5, zzjp.zzo(t, j));
                        continue;
                    }
                    break;
                case 1:
                    if ((i3 & i) != 0) {
                        zzkgVar.zza(i5, zzjp.zzn(t, j));
                    } else {
                        continue;
                    }
                    break;
                case 2:
                    if ((i3 & i) != 0) {
                        zzkgVar.zzi(i5, unsafe.getLong(t, j));
                    } else {
                        continue;
                    }
                    break;
                case 3:
                    if ((i3 & i) != 0) {
                        zzkgVar.zza(i5, unsafe.getLong(t, j));
                    } else {
                        continue;
                    }
                    break;
                case 4:
                    if ((i3 & i) != 0) {
                        zzkgVar.zzg(i5, unsafe.getInt(t, j));
                    } else {
                        continue;
                    }
                    break;
                case 5:
                    if ((i3 & i) != 0) {
                        zzkgVar.zzc(i5, unsafe.getLong(t, j));
                    } else {
                        continue;
                    }
                    break;
                case 6:
                    if ((i3 & i) != 0) {
                        zzkgVar.zzj(i5, unsafe.getInt(t, j));
                    } else {
                        continue;
                    }
                    break;
                case 7:
                    if ((i3 & i) != 0) {
                        zzkgVar.zza(i5, zzjp.zzm(t, j));
                    } else {
                        continue;
                    }
                    break;
                case 8:
                    if ((i3 & i) != 0) {
                        zza(i5, unsafe.getObject(t, j), zzkgVar);
                    } else {
                        continue;
                    }
                    break;
                case 9:
                    if ((i3 & i) != 0) {
                        zzkgVar.zza(i5, unsafe.getObject(t, j), zzbn(i4));
                    } else {
                        continue;
                    }
                    break;
                case 10:
                    if ((i3 & i) != 0) {
                        zzkgVar.zza(i5, (zzfh) unsafe.getObject(t, j));
                    } else {
                        continue;
                    }
                    break;
                case 11:
                    if ((i3 & i) != 0) {
                        zzkgVar.zzh(i5, unsafe.getInt(t, j));
                    } else {
                        continue;
                    }
                    break;
                case 12:
                    if ((i3 & i) != 0) {
                        zzkgVar.zzr(i5, unsafe.getInt(t, j));
                    } else {
                        continue;
                    }
                    break;
                case 13:
                    if ((i3 & i) != 0) {
                        zzkgVar.zzq(i5, unsafe.getInt(t, j));
                    } else {
                        continue;
                    }
                    break;
                case 14:
                    if ((i3 & i) != 0) {
                        zzkgVar.zzj(i5, unsafe.getLong(t, j));
                    } else {
                        continue;
                    }
                    break;
                case 15:
                    if ((i3 & i) != 0) {
                        zzkgVar.zzi(i5, unsafe.getInt(t, j));
                    } else {
                        continue;
                    }
                    break;
                case 16:
                    if ((i3 & i) != 0) {
                        zzkgVar.zzb(i5, unsafe.getLong(t, j));
                    } else {
                        continue;
                    }
                    break;
                case 17:
                    if ((i3 & i) != 0) {
                        zzkgVar.zzb(i5, unsafe.getObject(t, j), zzbn(i4));
                    } else {
                        continue;
                    }
                    break;
                case 18:
                    zzit.zza(this.zzza[i4], (List<Double>) unsafe.getObject(t, j), zzkgVar, false);
                    continue;
                    break;
                case 19:
                    zzit.zzb(this.zzza[i4], (List<Float>) unsafe.getObject(t, j), zzkgVar, false);
                    continue;
                    break;
                case 20:
                    zzit.zzc(this.zzza[i4], (List) unsafe.getObject(t, j), zzkgVar, false);
                    continue;
                    break;
                case 21:
                    zzit.zzd(this.zzza[i4], (List) unsafe.getObject(t, j), zzkgVar, false);
                    continue;
                    break;
                case 22:
                    zzit.zzh(this.zzza[i4], (List) unsafe.getObject(t, j), zzkgVar, false);
                    continue;
                    break;
                case 23:
                    zzit.zzf(this.zzza[i4], (List) unsafe.getObject(t, j), zzkgVar, false);
                    continue;
                    break;
                case 24:
                    zzit.zzk(this.zzza[i4], (List) unsafe.getObject(t, j), zzkgVar, false);
                    continue;
                    break;
                case 25:
                    zzit.zzn(this.zzza[i4], (List) unsafe.getObject(t, j), zzkgVar, false);
                    continue;
                    break;
                case 26:
                    zzit.zza(this.zzza[i4], (List<String>) unsafe.getObject(t, j), zzkgVar);
                    break;
                case 27:
                    zzit.zza(this.zzza[i4], (List<?>) unsafe.getObject(t, j), zzkgVar, zzbn(i4));
                    break;
                case 28:
                    zzit.zzb(this.zzza[i4], (List) unsafe.getObject(t, j), zzkgVar);
                    break;
                case 29:
                    zzit.zzi(this.zzza[i4], (List) unsafe.getObject(t, j), zzkgVar, false);
                    continue;
                    break;
                case 30:
                    zzit.zzm(this.zzza[i4], (List) unsafe.getObject(t, j), zzkgVar, false);
                    continue;
                    break;
                case 31:
                    zzit.zzl(this.zzza[i4], (List) unsafe.getObject(t, j), zzkgVar, false);
                    continue;
                    break;
                case 32:
                    zzit.zzg(this.zzza[i4], (List) unsafe.getObject(t, j), zzkgVar, false);
                    continue;
                    break;
                case 33:
                    zzit.zzj(this.zzza[i4], (List) unsafe.getObject(t, j), zzkgVar, false);
                    continue;
                    break;
                case 34:
                    zzit.zze(this.zzza[i4], (List) unsafe.getObject(t, j), zzkgVar, false);
                    continue;
                    break;
                case 35:
                    zzit.zza(this.zzza[i4], (List<Double>) unsafe.getObject(t, j), zzkgVar, true);
                    break;
                case 36:
                    zzit.zzb(this.zzza[i4], (List<Float>) unsafe.getObject(t, j), zzkgVar, true);
                    break;
                case 37:
                    zzit.zzc(this.zzza[i4], (List) unsafe.getObject(t, j), zzkgVar, true);
                    break;
                case 38:
                    zzit.zzd(this.zzza[i4], (List) unsafe.getObject(t, j), zzkgVar, true);
                    break;
                case 39:
                    zzit.zzh(this.zzza[i4], (List) unsafe.getObject(t, j), zzkgVar, true);
                    break;
                case 40:
                    zzit.zzf(this.zzza[i4], (List) unsafe.getObject(t, j), zzkgVar, true);
                    break;
                case 41:
                    zzit.zzk(this.zzza[i4], (List) unsafe.getObject(t, j), zzkgVar, true);
                    break;
                case 42:
                    zzit.zzn(this.zzza[i4], (List) unsafe.getObject(t, j), zzkgVar, true);
                    break;
                case 43:
                    zzit.zzi(this.zzza[i4], (List) unsafe.getObject(t, j), zzkgVar, true);
                    break;
                case 44:
                    zzit.zzm(this.zzza[i4], (List) unsafe.getObject(t, j), zzkgVar, true);
                    break;
                case 45:
                    zzit.zzl(this.zzza[i4], (List) unsafe.getObject(t, j), zzkgVar, true);
                    break;
                case 46:
                    zzit.zzg(this.zzza[i4], (List) unsafe.getObject(t, j), zzkgVar, true);
                    break;
                case 47:
                    zzit.zzj(this.zzza[i4], (List) unsafe.getObject(t, j), zzkgVar, true);
                    break;
                case 48:
                    zzit.zze(this.zzza[i4], (List) unsafe.getObject(t, j), zzkgVar, true);
                    break;
                case 49:
                    zzit.zzb(this.zzza[i4], (List<?>) unsafe.getObject(t, j), zzkgVar, zzbn(i4));
                    break;
                case 50:
                    zza(zzkgVar, i5, unsafe.getObject(t, j), i4);
                    break;
                case 51:
                    if (zza(t, i5, i4)) {
                        zzkgVar.zza(i5, zzf(t, j));
                    }
                    break;
                case 52:
                    if (zza(t, i5, i4)) {
                        zzkgVar.zza(i5, zzg(t, j));
                    }
                    break;
                case 53:
                    if (zza(t, i5, i4)) {
                        zzkgVar.zzi(i5, zzi(t, j));
                    }
                    break;
                case 54:
                    if (zza(t, i5, i4)) {
                        zzkgVar.zza(i5, zzi(t, j));
                    }
                    break;
                case 55:
                    if (zza(t, i5, i4)) {
                        zzkgVar.zzg(i5, zzh(t, j));
                    }
                    break;
                case 56:
                    if (zza(t, i5, i4)) {
                        zzkgVar.zzc(i5, zzi(t, j));
                    }
                    break;
                case 57:
                    if (zza(t, i5, i4)) {
                        zzkgVar.zzj(i5, zzh(t, j));
                    }
                    break;
                case 58:
                    if (zza(t, i5, i4)) {
                        zzkgVar.zza(i5, zzj(t, j));
                    }
                    break;
                case 59:
                    if (zza(t, i5, i4)) {
                        zza(i5, unsafe.getObject(t, j), zzkgVar);
                    }
                    break;
                case 60:
                    if (zza(t, i5, i4)) {
                        zzkgVar.zza(i5, unsafe.getObject(t, j), zzbn(i4));
                    }
                    break;
                case 61:
                    if (zza(t, i5, i4)) {
                        zzkgVar.zza(i5, (zzfh) unsafe.getObject(t, j));
                    }
                    break;
                case 62:
                    if (zza(t, i5, i4)) {
                        zzkgVar.zzh(i5, zzh(t, j));
                    }
                    break;
                case 63:
                    if (zza(t, i5, i4)) {
                        zzkgVar.zzr(i5, zzh(t, j));
                    }
                    break;
                case 64:
                    if (zza(t, i5, i4)) {
                        zzkgVar.zzq(i5, zzh(t, j));
                    }
                    break;
                case 65:
                    if (zza(t, i5, i4)) {
                        zzkgVar.zzj(i5, zzi(t, j));
                    }
                    break;
                case 66:
                    if (zza(t, i5, i4)) {
                        zzkgVar.zzi(i5, zzh(t, j));
                    }
                    break;
                case 67:
                    if (zza(t, i5, i4)) {
                        zzkgVar.zzb(i5, zzi(t, j));
                    }
                    break;
                case 68:
                    if (zza(t, i5, i4)) {
                        zzkgVar.zzb(i5, unsafe.getObject(t, j), zzbn(i4));
                    }
                    break;
            }
        }
        while (entry != null) {
            this.zzzp.zza(zzkgVar, entry);
            entry = it.hasNext() ? (Map.Entry) it.next() : null;
        }
        zza(this.zzzo, t, zzkgVar);
    }

    private final <K, V> void zza(zzkg zzkgVar, int i, Object obj, int i2) throws IOException {
        if (obj != null) {
            zzkgVar.zza(i, this.zzzq.zzq(zzbo(i2)), this.zzzq.zzm(obj));
        }
    }

    private static <UT, UB> void zza(zzjj<UT, UB> zzjjVar, T t, zzkg zzkgVar) throws IOException {
        zzjjVar.zza(zzjjVar.zzw(t), zzkgVar);
    }

    /* JADX WARN: Code duplicated, block: B:164:0x05c8 A[LOOP:5: B:162:0x05c4->B:164:0x05c8, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:166:0x05d5  */
    /* JADX WARN: Code duplicated, block: B:355:? A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Override // com.google.android.gms.internal.vision.zzir
    public final void zza(T t, zzis zzisVar, zzgd zzgdVar) throws IOException {
        int i;
        zzgdVar.getClass();
        zzjj<?, ?> zzjjVar = this.zzzo;
        zzgf<?> zzgfVar = this.zzzp;
        zzgi zzgiVarZzg = null;
        Object objZza = null;
        while (true) {
            try {
                int iZzdu = zzisVar.zzdu();
                int iZzbt = zzbt(iZzdu);
                if (iZzbt >= 0) {
                    int iZzbq = zzbq(iZzbt);
                    switch ((267386880 & iZzbq) >>> 20) {
                        case 0:
                            zzjp.zza(t, iZzbq & 1048575, zzisVar.readDouble());
                            zzb(t, iZzbt);
                            continue;
                        case 1:
                            zzjp.zza((Object) t, iZzbq & 1048575, zzisVar.readFloat());
                            zzb(t, iZzbt);
                            continue;
                        case 2:
                            zzjp.zza((Object) t, iZzbq & 1048575, zzisVar.zzdx());
                            zzb(t, iZzbt);
                            continue;
                        case 3:
                            zzjp.zza((Object) t, iZzbq & 1048575, zzisVar.zzdw());
                            zzb(t, iZzbt);
                            continue;
                        case 4:
                            zzjp.zzb(t, iZzbq & 1048575, zzisVar.zzdy());
                            zzb(t, iZzbt);
                            continue;
                        case 5:
                            zzjp.zza((Object) t, iZzbq & 1048575, zzisVar.zzdz());
                            zzb(t, iZzbt);
                            continue;
                        case 6:
                            zzjp.zzb(t, iZzbq & 1048575, zzisVar.zzea());
                            zzb(t, iZzbt);
                            continue;
                        case 7:
                            zzjp.zza(t, iZzbq & 1048575, zzisVar.zzeb());
                            zzb(t, iZzbt);
                            continue;
                        case 8:
                            zza(t, iZzbq, zzisVar);
                            zzb(t, iZzbt);
                            continue;
                        case 9:
                            if (zza(t, iZzbt)) {
                                long j = iZzbq & 1048575;
                                zzjp.zza(t, j, zzgt.zzb(zzjp.zzp(t, j), zzisVar.zza(zzbn(iZzbt), zzgdVar)));
                            } else {
                                zzjp.zza(t, iZzbq & 1048575, zzisVar.zza(zzbn(iZzbt), zzgdVar));
                                zzb(t, iZzbt);
                                continue;
                            }
                            break;
                        case 10:
                            zzjp.zza(t, iZzbq & 1048575, zzisVar.zzed());
                            zzb(t, iZzbt);
                            continue;
                        case 11:
                            zzjp.zzb(t, iZzbq & 1048575, zzisVar.zzee());
                            zzb(t, iZzbt);
                            continue;
                        case 12:
                            int iZzef = zzisVar.zzef();
                            zzgy zzgyVarZzbp = zzbp(iZzbt);
                            if (zzgyVarZzbp == null || zzgyVarZzbp.zzg(iZzef)) {
                                zzjp.zzb(t, iZzbq & 1048575, iZzef);
                                zzb(t, iZzbt);
                                continue;
                            } else {
                                objZza = zzit.zza(iZzdu, iZzef, objZza, (zzjj<UT, Object>) zzjjVar);
                            }
                            break;
                        case 13:
                            zzjp.zzb(t, iZzbq & 1048575, zzisVar.zzeg());
                            zzb(t, iZzbt);
                            continue;
                        case 14:
                            zzjp.zza((Object) t, iZzbq & 1048575, zzisVar.zzeh());
                            zzb(t, iZzbt);
                            continue;
                        case 15:
                            zzjp.zzb(t, iZzbq & 1048575, zzisVar.zzei());
                            zzb(t, iZzbt);
                            continue;
                        case 16:
                            zzjp.zza((Object) t, iZzbq & 1048575, zzisVar.zzej());
                            zzb(t, iZzbt);
                            continue;
                        case 17:
                            if (zza(t, iZzbt)) {
                                long j2 = iZzbq & 1048575;
                                zzjp.zza(t, j2, zzgt.zzb(zzjp.zzp(t, j2), zzisVar.zzc(zzbn(iZzbt), zzgdVar)));
                            } else {
                                zzjp.zza(t, iZzbq & 1048575, zzisVar.zzc(zzbn(iZzbt), zzgdVar));
                                zzb(t, iZzbt);
                                continue;
                            }
                            break;
                        case 18:
                            zzisVar.zza(this.zzzn.zza(t, iZzbq & 1048575));
                            continue;
                        case 19:
                            zzisVar.zzb(this.zzzn.zza(t, iZzbq & 1048575));
                            continue;
                        case 20:
                            zzisVar.zzd(this.zzzn.zza(t, iZzbq & 1048575));
                            continue;
                        case 21:
                            zzisVar.zzc(this.zzzn.zza(t, iZzbq & 1048575));
                            continue;
                        case 22:
                            zzisVar.zze(this.zzzn.zza(t, iZzbq & 1048575));
                            continue;
                        case 23:
                            zzisVar.zzf(this.zzzn.zza(t, iZzbq & 1048575));
                            continue;
                        case 24:
                            zzisVar.zzg(this.zzzn.zza(t, iZzbq & 1048575));
                            continue;
                        case 25:
                            zzisVar.zzh(this.zzzn.zza(t, iZzbq & 1048575));
                            continue;
                        case 26:
                            boolean zZzbs = zzbs(iZzbq);
                            zzhm zzhmVar = this.zzzn;
                            if (zZzbs) {
                                zzisVar.zzi(zzhmVar.zza(t, iZzbq & 1048575));
                            } else {
                                zzisVar.readStringList(zzhmVar.zza(t, iZzbq & 1048575));
                                continue;
                            }
                            break;
                        case 27:
                            zzisVar.zza(this.zzzn.zza(t, iZzbq & 1048575), zzbn(iZzbt), zzgdVar);
                            continue;
                        case 28:
                            zzisVar.zzj(this.zzzn.zza(t, iZzbq & 1048575));
                            continue;
                        case 29:
                            zzisVar.zzk(this.zzzn.zza(t, iZzbq & 1048575));
                            continue;
                        case 30:
                            List<Integer> listZza = this.zzzn.zza(t, iZzbq & 1048575);
                            zzisVar.zzl(listZza);
                            objZza = zzit.zza(iZzdu, listZza, zzbp(iZzbt), objZza, (zzjj<UT, Object>) zzjjVar);
                            continue;
                        case 31:
                            zzisVar.zzm(this.zzzn.zza(t, iZzbq & 1048575));
                            continue;
                        case 32:
                            zzisVar.zzn(this.zzzn.zza(t, iZzbq & 1048575));
                            continue;
                        case 33:
                            zzisVar.zzo(this.zzzn.zza(t, iZzbq & 1048575));
                            continue;
                        case 34:
                            zzisVar.zzp(this.zzzn.zza(t, iZzbq & 1048575));
                            continue;
                        case 35:
                            zzisVar.zza(this.zzzn.zza(t, iZzbq & 1048575));
                            continue;
                        case 36:
                            zzisVar.zzb(this.zzzn.zza(t, iZzbq & 1048575));
                            continue;
                        case 37:
                            zzisVar.zzd(this.zzzn.zza(t, iZzbq & 1048575));
                            continue;
                        case 38:
                            zzisVar.zzc(this.zzzn.zza(t, iZzbq & 1048575));
                            continue;
                        case 39:
                            zzisVar.zze(this.zzzn.zza(t, iZzbq & 1048575));
                            continue;
                        case 40:
                            zzisVar.zzf(this.zzzn.zza(t, iZzbq & 1048575));
                            continue;
                        case 41:
                            zzisVar.zzg(this.zzzn.zza(t, iZzbq & 1048575));
                            continue;
                        case 42:
                            zzisVar.zzh(this.zzzn.zza(t, iZzbq & 1048575));
                            continue;
                        case 43:
                            zzisVar.zzk(this.zzzn.zza(t, iZzbq & 1048575));
                            continue;
                        case 44:
                            List<Integer> listZza2 = this.zzzn.zza(t, iZzbq & 1048575);
                            zzisVar.zzl(listZza2);
                            objZza = zzit.zza(iZzdu, listZza2, zzbp(iZzbt), objZza, (zzjj<UT, Object>) zzjjVar);
                            continue;
                        case 45:
                            zzisVar.zzm(this.zzzn.zza(t, iZzbq & 1048575));
                            continue;
                        case 46:
                            zzisVar.zzn(this.zzzn.zza(t, iZzbq & 1048575));
                            continue;
                        case 47:
                            zzisVar.zzo(this.zzzn.zza(t, iZzbq & 1048575));
                            continue;
                        case 48:
                            zzisVar.zzp(this.zzzn.zza(t, iZzbq & 1048575));
                            continue;
                        case 49:
                            zzisVar.zzb(this.zzzn.zza(t, iZzbq & 1048575), zzbn(iZzbt), zzgdVar);
                            continue;
                        case 50:
                            Object objZzbo = zzbo(iZzbt);
                            long jZzbq = zzbq(iZzbt) & 1048575;
                            Object objZzp = zzjp.zzp(t, jZzbq);
                            zzhv zzhvVar = this.zzzq;
                            if (objZzp == null) {
                                objZzp = zzhvVar.zzp(objZzbo);
                                zzjp.zza(t, jZzbq, objZzp);
                            } else if (zzhvVar.zzn(objZzp)) {
                                Object objZzp2 = this.zzzq.zzp(objZzbo);
                                this.zzzq.zzc(objZzp2, objZzp);
                                zzjp.zza(t, jZzbq, objZzp2);
                                objZzp = objZzp2;
                            }
                            zzisVar.zza(this.zzzq.zzl(objZzp), this.zzzq.zzq(objZzbo), zzgdVar);
                            continue;
                        case 51:
                            zzjp.zza(t, iZzbq & 1048575, Double.valueOf(zzisVar.readDouble()));
                            zzb(t, iZzdu, iZzbt);
                            continue;
                        case 52:
                            zzjp.zza(t, iZzbq & 1048575, Float.valueOf(zzisVar.readFloat()));
                            zzb(t, iZzdu, iZzbt);
                            continue;
                        case 53:
                            zzjp.zza(t, iZzbq & 1048575, Long.valueOf(zzisVar.zzdx()));
                            zzb(t, iZzdu, iZzbt);
                            continue;
                        case 54:
                            zzjp.zza(t, iZzbq & 1048575, Long.valueOf(zzisVar.zzdw()));
                            zzb(t, iZzdu, iZzbt);
                            continue;
                        case 55:
                            zzjp.zza(t, iZzbq & 1048575, Integer.valueOf(zzisVar.zzdy()));
                            zzb(t, iZzdu, iZzbt);
                            continue;
                        case 56:
                            zzjp.zza(t, iZzbq & 1048575, Long.valueOf(zzisVar.zzdz()));
                            zzb(t, iZzdu, iZzbt);
                            continue;
                        case 57:
                            zzjp.zza(t, iZzbq & 1048575, Integer.valueOf(zzisVar.zzea()));
                            zzb(t, iZzdu, iZzbt);
                            continue;
                        case 58:
                            zzjp.zza(t, iZzbq & 1048575, Boolean.valueOf(zzisVar.zzeb()));
                            zzb(t, iZzdu, iZzbt);
                            continue;
                        case 59:
                            zza(t, iZzbq, zzisVar);
                            zzb(t, iZzdu, iZzbt);
                            continue;
                        case 60:
                            if (zza(t, iZzdu, iZzbt)) {
                                long j3 = iZzbq & 1048575;
                                zzjp.zza(t, j3, zzgt.zzb(zzjp.zzp(t, j3), zzisVar.zza(zzbn(iZzbt), zzgdVar)));
                            } else {
                                zzjp.zza(t, iZzbq & 1048575, zzisVar.zza(zzbn(iZzbt), zzgdVar));
                                zzb(t, iZzbt);
                            }
                            zzb(t, iZzdu, iZzbt);
                            continue;
                        case 61:
                            zzjp.zza(t, iZzbq & 1048575, zzisVar.zzed());
                            zzb(t, iZzdu, iZzbt);
                            continue;
                        case 62:
                            zzjp.zza(t, iZzbq & 1048575, Integer.valueOf(zzisVar.zzee()));
                            zzb(t, iZzdu, iZzbt);
                            continue;
                        case 63:
                            int iZzef2 = zzisVar.zzef();
                            zzgy zzgyVarZzbp2 = zzbp(iZzbt);
                            if (zzgyVarZzbp2 == null || zzgyVarZzbp2.zzg(iZzef2)) {
                                zzjp.zza(t, iZzbq & 1048575, Integer.valueOf(iZzef2));
                                zzb(t, iZzdu, iZzbt);
                                continue;
                            } else {
                                objZza = zzit.zza(iZzdu, iZzef2, objZza, (zzjj<UT, Object>) zzjjVar);
                            }
                            break;
                        case 64:
                            zzjp.zza(t, iZzbq & 1048575, Integer.valueOf(zzisVar.zzeg()));
                            zzb(t, iZzdu, iZzbt);
                            continue;
                        case 65:
                            zzjp.zza(t, iZzbq & 1048575, Long.valueOf(zzisVar.zzeh()));
                            zzb(t, iZzdu, iZzbt);
                            continue;
                        case 66:
                            zzjp.zza(t, iZzbq & 1048575, Integer.valueOf(zzisVar.zzei()));
                            zzb(t, iZzdu, iZzbt);
                            continue;
                        case 67:
                            zzjp.zza(t, iZzbq & 1048575, Long.valueOf(zzisVar.zzej()));
                            zzb(t, iZzdu, iZzbt);
                            continue;
                        case 68:
                            zzjp.zza(t, iZzbq & 1048575, zzisVar.zzc(zzbn(iZzbt), zzgdVar));
                            zzb(t, iZzdu, iZzbt);
                            continue;
                        default:
                            if (objZza == null) {
                                try {
                                    objZza = zzjjVar.zzif();
                                } catch (zzhb unused) {
                                    zzjjVar.zza(zzisVar);
                                    if (objZza == null) {
                                        objZza = zzjjVar.zzx(t);
                                    }
                                    if (!zzjjVar.zza((Object) objZza, zzisVar)) {
                                        for (int i2 = this.zzzk; i2 < this.zzzl; i2++) {
                                            objZza = zza((Object) t, this.zzzj[i2], objZza, (zzjj<UT, Object>) zzjjVar);
                                        }
                                        if (objZza != null) {
                                            zzjjVar.zzg(t, (Object) objZza);
                                            return;
                                        }
                                        return;
                                    }
                                }
                                break;
                            }
                            if (!zzjjVar.zza((Object) objZza, zzisVar)) {
                                for (int i3 = this.zzzk; i3 < this.zzzl; i3++) {
                                    objZza = zza((Object) t, this.zzzj[i3], objZza, (zzjj<UT, Object>) zzjjVar);
                                }
                                if (objZza != null) {
                                    zzjjVar.zzg(t, (Object) objZza);
                                    return;
                                }
                                return;
                            }
                            break;
                            break;
                    }
                    for (i = this.zzzk; i < this.zzzl; i++) {
                        objZza = zza((Object) t, this.zzzj[i], objZza, (zzjj<UT, Object>) zzjjVar);
                    }
                    if (objZza != null) {
                        zzjjVar.zzg(t, (Object) objZza);
                        throw th;
                    }
                    throw th;
                }
                if (iZzdu == Integer.MAX_VALUE) {
                    for (int i4 = this.zzzk; i4 < this.zzzl; i4++) {
                        objZza = zza((Object) t, this.zzzj[i4], objZza, (zzjj<UT, Object>) zzjjVar);
                    }
                    if (objZza != null) {
                        zzjjVar.zzg(t, (Object) objZza);
                        return;
                    }
                    return;
                }
                Object objZza2 = !this.zzzf ? null : zzgfVar.zza(zzgdVar, this.zzze, iZzdu);
                if (objZza2 != null) {
                    if (zzgiVarZzg == null) {
                        zzgiVarZzg = zzgfVar.zzg(t);
                    }
                    zzgd zzgdVar2 = zzgdVar;
                    zzgi zzgiVar = zzgiVarZzg;
                    zzis zzisVar2 = zzisVar;
                    objZza = zzgfVar.zza(zzisVar2, objZza2, zzgdVar2, zzgiVar, objZza, zzjjVar);
                    zzisVar = zzisVar2;
                    zzgdVar = zzgdVar2;
                    zzgiVarZzg = zzgiVar;
                } else {
                    zzjjVar.zza(zzisVar);
                    if (objZza == null) {
                        objZza = zzjjVar.zzx(t);
                    }
                    if (!zzjjVar.zza((Object) objZza, zzisVar)) {
                        for (int i5 = this.zzzk; i5 < this.zzzl; i5++) {
                            objZza = zza((Object) t, this.zzzj[i5], objZza, (zzjj<UT, Object>) zzjjVar);
                        }
                        if (objZza != null) {
                            zzjjVar.zzg(t, (Object) objZza);
                            return;
                        }
                        return;
                    }
                }
            } catch (Throwable th) {
                while (i < this.zzzl) {
                    objZza = zza((Object) t, this.zzzj[i], objZza, (zzjj<UT, Object>) zzjjVar);
                }
                if (objZza != null) {
                    zzjjVar.zzg(t, (Object) objZza);
                    throw th;
                }
                throw th;
            }
        }
    }

    private static zzjm zzt(Object obj) {
        zzgs zzgsVar = (zzgs) obj;
        zzjm zzjmVar = zzgsVar.zzwj;
        if (zzjmVar != zzjm.zzig()) {
            return zzjmVar;
        }
        zzjm zzjmVarZzih = zzjm.zzih();
        zzgsVar.zzwj = zzjmVarZzih;
        return zzjmVarZzih;
    }

    private static int zza(byte[] bArr, int i, int i2, zzka zzkaVar, Class<?> cls, zzfb zzfbVar) throws IOException {
        switch (zzif.zzrx[zzkaVar.ordinal()]) {
            case 1:
                int iZzb = zzez.zzb(bArr, i, zzfbVar);
                zzfbVar.zzrw = Boolean.valueOf(zzfbVar.zzrv != 0);
                return iZzb;
            case 2:
                return zzez.zze(bArr, i, zzfbVar);
            case 3:
                zzfbVar.zzrw = Double.valueOf(zzez.zzc(bArr, i));
                return i + 8;
            case 4:
            case 5:
                zzfbVar.zzrw = Integer.valueOf(zzez.zza(bArr, i));
                return i + 4;
            case 6:
            case 7:
                zzfbVar.zzrw = Long.valueOf(zzez.zzb(bArr, i));
                return i + 8;
            case 8:
                zzfbVar.zzrw = Float.valueOf(zzez.zzd(bArr, i));
                return i + 4;
            case 9:
            case 10:
            case 11:
                int iZza = zzez.zza(bArr, i, zzfbVar);
                zzfbVar.zzrw = Integer.valueOf(zzfbVar.zzru);
                return iZza;
            case 12:
            case 13:
                int iZzb2 = zzez.zzb(bArr, i, zzfbVar);
                zzfbVar.zzrw = Long.valueOf(zzfbVar.zzrv);
                return iZzb2;
            case 14:
                return zzez.zza(zzin.zzho().zzf(cls), bArr, i, i2, zzfbVar);
            case 15:
                int iZza2 = zzez.zza(bArr, i, zzfbVar);
                zzfbVar.zzrw = Integer.valueOf(zzft.zzav(zzfbVar.zzru));
                return iZza2;
            case 16:
                int iZzb3 = zzez.zzb(bArr, i, zzfbVar);
                zzfbVar.zzrw = Long.valueOf(zzft.zzr(zzfbVar.zzrv));
                return iZzb3;
            case 17:
                return zzez.zzd(bArr, i, zzfbVar);
            default:
                throw new RuntimeException("unsupported field type.");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final int zza(T t, byte[] bArr, int i, int i2, int i3, int i4, int i5, int i6, long j, int i7, long j2, zzfb zzfbVar) throws IOException {
        int i8;
        int i9;
        int iZza;
        Unsafe unsafe = zzyz;
        zzgz zzgzVarZzah = (zzgz) unsafe.getObject(t, j2);
        if (!zzgzVarZzah.zzdo()) {
            int size = zzgzVarZzah.size();
            zzgzVarZzah = zzgzVarZzah.zzah(size == 0 ? 10 : size << 1);
            unsafe.putObject(t, j2, zzgzVarZzah);
        }
        zzgz zzgzVar = zzgzVarZzah;
        switch (i7) {
            case 18:
            case 35:
                if (i5 == 2) {
                    return zzez.zzf(bArr, i, zzgzVar, zzfbVar);
                }
                if (i5 != 1) {
                    return i;
                }
                zzgb zzgbVar = (zzgb) zzgzVar;
                zzgbVar.zzc(zzez.zzc(bArr, i));
                int i10 = i + 8;
                while (i10 < i2) {
                    int iZza2 = zzez.zza(bArr, i10, zzfbVar);
                    if (i3 != zzfbVar.zzru) {
                        return i10;
                    }
                    zzgbVar.zzc(zzez.zzc(bArr, iZza2));
                    i10 = iZza2 + 8;
                }
                return i10;
            case 19:
            case 36:
                if (i5 == 2) {
                    return zzez.zze(bArr, i, zzgzVar, zzfbVar);
                }
                if (i5 != 5) {
                    return i;
                }
                zzgo zzgoVar = (zzgo) zzgzVar;
                zzgoVar.zzu(zzez.zzd(bArr, i));
                int i11 = i + 4;
                while (i11 < i2) {
                    int iZza3 = zzez.zza(bArr, i11, zzfbVar);
                    if (i3 != zzfbVar.zzru) {
                        return i11;
                    }
                    zzgoVar.zzu(zzez.zzd(bArr, iZza3));
                    i11 = iZza3 + 4;
                }
                return i11;
            case 20:
            case 21:
            case 37:
            case 38:
                if (i5 == 2) {
                    return zzez.zzb(bArr, i, zzgzVar, zzfbVar);
                }
                if (i5 != 0) {
                    return i;
                }
                zzhq zzhqVar = (zzhq) zzgzVar;
                int iZzb = zzez.zzb(bArr, i, zzfbVar);
                zzhqVar.zzac(zzfbVar.zzrv);
                while (iZzb < i2) {
                    int iZza4 = zzez.zza(bArr, iZzb, zzfbVar);
                    if (i3 != zzfbVar.zzru) {
                        return iZzb;
                    }
                    iZzb = zzez.zzb(bArr, iZza4, zzfbVar);
                    zzhqVar.zzac(zzfbVar.zzrv);
                }
                return iZzb;
            case 22:
            case 29:
            case 39:
            case 43:
                if (i5 == 2) {
                    return zzez.zza(bArr, i, (zzgz<?>) zzgzVar, zzfbVar);
                }
                return i5 == 0 ? zzez.zza(i3, bArr, i, i2, (zzgz<?>) zzgzVar, zzfbVar) : i;
            case 23:
            case 32:
            case 40:
            case 46:
                if (i5 == 2) {
                    return zzez.zzd(bArr, i, zzgzVar, zzfbVar);
                }
                if (i5 != 1) {
                    return i;
                }
                zzhq zzhqVar2 = (zzhq) zzgzVar;
                zzhqVar2.zzac(zzez.zzb(bArr, i));
                int i12 = i + 8;
                while (i12 < i2) {
                    int iZza5 = zzez.zza(bArr, i12, zzfbVar);
                    if (i3 != zzfbVar.zzru) {
                        return i12;
                    }
                    zzhqVar2.zzac(zzez.zzb(bArr, iZza5));
                    i12 = iZza5 + 8;
                }
                return i12;
            case 24:
            case 31:
            case 41:
            case 45:
                if (i5 == 2) {
                    return zzez.zzc(bArr, i, zzgzVar, zzfbVar);
                }
                if (i5 != 5) {
                    return i;
                }
                zzgu zzguVar = (zzgu) zzgzVar;
                zzguVar.zzbm(zzez.zza(bArr, i));
                int i13 = i + 4;
                while (i13 < i2) {
                    int iZza6 = zzez.zza(bArr, i13, zzfbVar);
                    if (i3 != zzfbVar.zzru) {
                        return i13;
                    }
                    zzguVar.zzbm(zzez.zza(bArr, iZza6));
                    i13 = iZza6 + 4;
                }
                return i13;
            case 25:
            case 42:
                if (i5 == 2) {
                    return zzez.zzg(bArr, i, zzgzVar, zzfbVar);
                }
                if (i5 != 0) {
                    return i;
                }
                zzff zzffVar = (zzff) zzgzVar;
                int iZzb2 = zzez.zzb(bArr, i, zzfbVar);
                zzffVar.addBoolean(zzfbVar.zzrv != 0);
                while (iZzb2 < i2) {
                    int iZza7 = zzez.zza(bArr, iZzb2, zzfbVar);
                    if (i3 != zzfbVar.zzru) {
                        return iZzb2;
                    }
                    iZzb2 = zzez.zzb(bArr, iZza7, zzfbVar);
                    zzffVar.addBoolean(zzfbVar.zzrv != 0);
                }
                return iZzb2;
            case 26:
                if (i5 != 2) {
                    return i;
                }
                if ((j & 536870912) == 0) {
                    int iZza8 = zzez.zza(bArr, i, zzfbVar);
                    int i14 = zzfbVar.zzru;
                    if (i14 < 0) {
                        throw zzhc.zzgn();
                    }
                    if (i14 == 0) {
                        zzgzVar.add("");
                    } else {
                        zzgzVar.add(new String(bArr, iZza8, i14, zzgt.UTF_8));
                        iZza8 += i14;
                    }
                    while (iZza8 < i2) {
                        int iZza9 = zzez.zza(bArr, iZza8, zzfbVar);
                        if (i3 != zzfbVar.zzru) {
                            return iZza8;
                        }
                        iZza8 = zzez.zza(bArr, iZza9, zzfbVar);
                        int i15 = zzfbVar.zzru;
                        if (i15 < 0) {
                            throw zzhc.zzgn();
                        }
                        if (i15 == 0) {
                            zzgzVar.add("");
                        } else {
                            zzgzVar.add(new String(bArr, iZza8, i15, zzgt.UTF_8));
                            iZza8 += i15;
                        }
                    }
                    return iZza8;
                }
                int iZza10 = zzez.zza(bArr, i, zzfbVar);
                int i16 = zzfbVar.zzru;
                if (i16 < 0) {
                    throw zzhc.zzgn();
                }
                if (i16 == 0) {
                    zzgzVar.add("");
                } else {
                    int i17 = iZza10 + i16;
                    if (!zzjs.zzf(bArr, iZza10, i17)) {
                        throw zzhc.zzgt();
                    }
                    zzgzVar.add(new String(bArr, iZza10, i16, zzgt.UTF_8));
                    iZza10 = i17;
                }
                while (iZza10 < i2) {
                    int iZza11 = zzez.zza(bArr, iZza10, zzfbVar);
                    if (i3 != zzfbVar.zzru) {
                        return iZza10;
                    }
                    iZza10 = zzez.zza(bArr, iZza11, zzfbVar);
                    int i18 = zzfbVar.zzru;
                    if (i18 < 0) {
                        throw zzhc.zzgn();
                    }
                    if (i18 == 0) {
                        zzgzVar.add("");
                    } else {
                        int i19 = iZza10 + i18;
                        if (!zzjs.zzf(bArr, iZza10, i19)) {
                            throw zzhc.zzgt();
                        }
                        zzgzVar.add(new String(bArr, iZza10, i18, zzgt.UTF_8));
                        iZza10 = i19;
                    }
                }
                return iZza10;
            case 27:
                i8 = i;
                if (i5 == 2) {
                    return zzez.zza(zzbn(i6), i3, bArr, i8, i2, zzgzVar, zzfbVar);
                }
                return i8;
            case 28:
                i8 = i;
                if (i5 == 2) {
                    int iZza12 = zzez.zza(bArr, i8, zzfbVar);
                    int i20 = zzfbVar.zzru;
                    if (i20 < 0) {
                        throw zzhc.zzgn();
                    }
                    if (i20 > bArr.length - iZza12) {
                        throw zzhc.zzgm();
                    }
                    if (i20 == 0) {
                        zzgzVar.add(zzfh.zzsd);
                    } else {
                        zzgzVar.add(zzfh.zza(bArr, iZza12, i20));
                        iZza12 += i20;
                    }
                    while (iZza12 < i2) {
                        int iZza13 = zzez.zza(bArr, iZza12, zzfbVar);
                        if (i3 != zzfbVar.zzru) {
                            return iZza12;
                        }
                        iZza12 = zzez.zza(bArr, iZza13, zzfbVar);
                        int i21 = zzfbVar.zzru;
                        if (i21 < 0) {
                            throw zzhc.zzgn();
                        }
                        if (i21 > bArr.length - iZza12) {
                            throw zzhc.zzgm();
                        }
                        if (i21 == 0) {
                            zzgzVar.add(zzfh.zzsd);
                        } else {
                            zzgzVar.add(zzfh.zza(bArr, iZza12, i21));
                            iZza12 += i21;
                        }
                    }
                    return iZza12;
                }
                return i8;
            case 30:
            case 44:
                i9 = i;
                if (i5 != 2) {
                    if (i5 == 0) {
                        iZza = zzez.zza(i3, bArr, i9, i2, (zzgz<?>) zzgzVar, zzfbVar);
                    }
                    return i9;
                }
                iZza = zzez.zza(bArr, i9, (zzgz<?>) zzgzVar, zzfbVar);
                zzgs zzgsVar = (zzgs) t;
                zzjm zzjmVar = zzgsVar.zzwj;
                if (zzjmVar == zzjm.zzig()) {
                    zzjmVar = null;
                }
                zzjm zzjmVar2 = (zzjm) zzit.zza(i4, (List<Integer>) zzgzVar, zzbp(i6), zzjmVar, (zzjj<UT, zzjm>) this.zzzo);
                if (zzjmVar2 != null) {
                    zzgsVar.zzwj = zzjmVar2;
                }
                return iZza;
            case 33:
            case 47:
                i9 = i;
                if (i5 == 2) {
                    return zzez.zzh(bArr, i9, zzgzVar, zzfbVar);
                }
                if (i5 == 0) {
                    zzgu zzguVar2 = (zzgu) zzgzVar;
                    int iZza14 = zzez.zza(bArr, i9, zzfbVar);
                    zzguVar2.zzbm(zzft.zzav(zzfbVar.zzru));
                    while (iZza14 < i2) {
                        int iZza15 = zzez.zza(bArr, iZza14, zzfbVar);
                        if (i3 != zzfbVar.zzru) {
                            return iZza14;
                        }
                        iZza14 = zzez.zza(bArr, iZza15, zzfbVar);
                        zzguVar2.zzbm(zzft.zzav(zzfbVar.zzru));
                    }
                    return iZza14;
                }
                return i9;
            case 34:
            case 48:
                i9 = i;
                if (i5 == 2) {
                    return zzez.zzi(bArr, i9, zzgzVar, zzfbVar);
                }
                if (i5 == 0) {
                    zzhq zzhqVar3 = (zzhq) zzgzVar;
                    int iZzb3 = zzez.zzb(bArr, i9, zzfbVar);
                    zzhqVar3.zzac(zzft.zzr(zzfbVar.zzrv));
                    while (iZzb3 < i2) {
                        int iZza16 = zzez.zza(bArr, iZzb3, zzfbVar);
                        if (i3 != zzfbVar.zzru) {
                            return iZzb3;
                        }
                        iZzb3 = zzez.zzb(bArr, iZza16, zzfbVar);
                        zzhqVar3.zzac(zzft.zzr(zzfbVar.zzrv));
                    }
                    return iZzb3;
                }
                return i9;
            case 49:
                if (i5 == 3) {
                    zzir zzirVarZzbn = zzbn(i6);
                    int i22 = (i3 & (-8)) | 4;
                    int iZza17 = zzez.zza(zzirVarZzbn, bArr, i, i2, i22, zzfbVar);
                    byte[] bArr2 = bArr;
                    int i23 = i2;
                    int i24 = i22;
                    zzfb zzfbVar2 = zzfbVar;
                    zzgzVar.add(zzfbVar2.zzrw);
                    while (iZza17 < i23) {
                        int iZza18 = zzez.zza(bArr2, iZza17, zzfbVar2);
                        if (i3 != zzfbVar2.zzru) {
                            return iZza17;
                        }
                        byte[] bArr3 = bArr2;
                        int i25 = i24;
                        int i26 = i23;
                        zzfb zzfbVar3 = zzfbVar2;
                        iZza17 = zzez.zza(zzirVarZzbn, bArr3, iZza18, i26, i25, zzfbVar3);
                        zzgzVar.add(zzfbVar3.zzrw);
                        i24 = i25;
                        bArr2 = bArr3;
                        i23 = i26;
                        zzfbVar2 = zzfbVar3;
                    }
                    return iZza17;
                }
            default:
                return i;
        }
    }

    private final <K, V> int zza(T t, byte[] bArr, int i, int i2, int i3, long j, zzfb zzfbVar) throws IOException {
        byte[] bArr2;
        zzfb zzfbVar2;
        int i4;
        Unsafe unsafe = zzyz;
        Object objZzbo = zzbo(i3);
        Object object = unsafe.getObject(t, j);
        if (this.zzzq.zzn(object)) {
            Object objZzp = this.zzzq.zzp(objZzbo);
            this.zzzq.zzc(objZzp, object);
            unsafe.putObject(t, j, objZzp);
            object = objZzp;
        }
        zzht<?, ?> zzhtVarZzq = this.zzzq.zzq(objZzbo);
        Map<?, ?> mapZzl = this.zzzq.zzl(object);
        int iZza = zzez.zza(bArr, i, zzfbVar);
        int i5 = zzfbVar.zzru;
        if (i5 < 0 || i5 > i2 - iZza) {
            throw zzhc.zzgm();
        }
        int i6 = i5 + iZza;
        K k = zzhtVarZzq.zzyt;
        V v = zzhtVarZzq.zzgd;
        while (iZza < i6) {
            int iZza2 = iZza + 1;
            int i7 = bArr[iZza];
            if (i7 < 0) {
                iZza2 = zzez.zza(i7, bArr, iZza2, zzfbVar);
                i7 = zzfbVar.zzru;
            }
            int i8 = iZza2;
            int i9 = i7 >>> 3;
            int i10 = i7 & 7;
            if (i9 == 1) {
                bArr2 = bArr;
                int i11 = i2;
                zzfbVar2 = zzfbVar;
                if (i10 == zzhtVarZzq.zzys.zziq()) {
                    i4 = i11;
                    iZza = zza(bArr2, i8, i4, zzhtVarZzq.zzys, (Class<?>) null, zzfbVar2);
                    k = zzfbVar2.zzrw;
                } else {
                    i4 = i11;
                }
                bArr = bArr2;
                i2 = i4;
                zzfbVar = zzfbVar2;
            } else if (i9 == 2 && i10 == zzhtVarZzq.zzyu.zziq()) {
                byte[] bArr3 = bArr;
                int i12 = i2;
                zzfb zzfbVar3 = zzfbVar;
                iZza = zza(bArr3, i8, i12, zzhtVarZzq.zzyu, zzhtVarZzq.zzgd.getClass(), zzfbVar3);
                v = (V) zzfbVar3.zzrw;
                i2 = i12;
                bArr = bArr3;
            } else {
                bArr2 = bArr;
                i4 = i2;
                zzfbVar2 = zzfbVar;
            }
            iZza = zzez.zza(i7, bArr2, i8, i4, zzfbVar2);
            k = k;
            bArr = bArr2;
            i2 = i4;
            zzfbVar = zzfbVar2;
        }
        if (iZza != i6) {
            throw zzhc.zzgs();
        }
        mapZzl.put(k, v);
        return i6;
    }

    private final int zza(T t, byte[] bArr, int i, int i2, int i3, int i4, int i5, int i6, int i7, long j, int i8, zzfb zzfbVar) throws IOException {
        int i9;
        int i10;
        int iZzb;
        Object object;
        Unsafe unsafe = zzyz;
        long j2 = this.zzza[i8 + 2] & 1048575;
        switch (i7) {
            case 51:
                i9 = i;
                if (i5 != 1) {
                    return i9;
                }
                unsafe.putObject(t, j, Double.valueOf(zzez.zzc(bArr, i)));
                iZzb = i9 + 8;
                unsafe.putInt(t, j2, i4);
                return iZzb;
            case 52:
                i10 = i;
                if (i5 != 5) {
                    return i10;
                }
                unsafe.putObject(t, j, Float.valueOf(zzez.zzd(bArr, i)));
                iZzb = i10 + 4;
                unsafe.putInt(t, j2, i4);
                return iZzb;
            case 53:
            case 54:
                if (i5 != 0) {
                    return i;
                }
                iZzb = zzez.zzb(bArr, i, zzfbVar);
                unsafe.putObject(t, j, Long.valueOf(zzfbVar.zzrv));
                unsafe.putInt(t, j2, i4);
                return iZzb;
            case 55:
            case 62:
                if (i5 != 0) {
                    return i;
                }
                iZzb = zzez.zza(bArr, i, zzfbVar);
                unsafe.putObject(t, j, Integer.valueOf(zzfbVar.zzru));
                unsafe.putInt(t, j2, i4);
                return iZzb;
            case 56:
            case 65:
                i9 = i;
                if (i5 != 1) {
                    return i9;
                }
                unsafe.putObject(t, j, Long.valueOf(zzez.zzb(bArr, i)));
                iZzb = i9 + 8;
                unsafe.putInt(t, j2, i4);
                return iZzb;
            case 57:
            case 64:
                i10 = i;
                if (i5 != 5) {
                    return i10;
                }
                unsafe.putObject(t, j, Integer.valueOf(zzez.zza(bArr, i)));
                iZzb = i10 + 4;
                unsafe.putInt(t, j2, i4);
                return iZzb;
            case 58:
                if (i5 != 0) {
                    return i;
                }
                iZzb = zzez.zzb(bArr, i, zzfbVar);
                unsafe.putObject(t, j, Boolean.valueOf(zzfbVar.zzrv != 0));
                unsafe.putInt(t, j2, i4);
                return iZzb;
            case 59:
                if (i5 != 2) {
                    return i;
                }
                int iZza = zzez.zza(bArr, i, zzfbVar);
                int i11 = zzfbVar.zzru;
                if (i11 == 0) {
                    unsafe.putObject(t, j, "");
                } else {
                    if ((i6 & GroupFlagsKt.HasMovableContentFlag) != 0 && !zzjs.zzf(bArr, iZza, iZza + i11)) {
                        throw zzhc.zzgt();
                    }
                    unsafe.putObject(t, j, new String(bArr, iZza, i11, zzgt.UTF_8));
                    iZza += i11;
                }
                unsafe.putInt(t, j2, i4);
                return iZza;
            case 60:
                if (i5 != 2) {
                    return i;
                }
                int iZza2 = zzez.zza(zzbn(i8), bArr, i, i2, zzfbVar);
                object = unsafe.getInt(t, j2) == i4 ? unsafe.getObject(t, j) : null;
                if (object == null) {
                    unsafe.putObject(t, j, zzfbVar.zzrw);
                } else {
                    unsafe.putObject(t, j, zzgt.zzb(object, zzfbVar.zzrw));
                }
                unsafe.putInt(t, j2, i4);
                return iZza2;
            case 61:
                if (i5 != 2) {
                    return i;
                }
                iZzb = zzez.zze(bArr, i, zzfbVar);
                unsafe.putObject(t, j, zzfbVar.zzrw);
                unsafe.putInt(t, j2, i4);
                return iZzb;
            case 63:
                if (i5 != 0) {
                    return i;
                }
                int iZza3 = zzez.zza(bArr, i, zzfbVar);
                int i12 = zzfbVar.zzru;
                zzgy zzgyVarZzbp = zzbp(i8);
                if (zzgyVarZzbp == null || zzgyVarZzbp.zzg(i12)) {
                    unsafe.putObject(t, j, Integer.valueOf(i12));
                    iZzb = iZza3;
                    unsafe.putInt(t, j2, i4);
                    return iZzb;
                }
                zzt(t).zzb(i3, Long.valueOf(i12));
                return iZza3;
            case 66:
                if (i5 != 0) {
                    return i;
                }
                iZzb = zzez.zza(bArr, i, zzfbVar);
                unsafe.putObject(t, j, Integer.valueOf(zzft.zzav(zzfbVar.zzru)));
                unsafe.putInt(t, j2, i4);
                return iZzb;
            case 67:
                if (i5 != 0) {
                    return i;
                }
                iZzb = zzez.zzb(bArr, i, zzfbVar);
                unsafe.putObject(t, j, Long.valueOf(zzft.zzr(zzfbVar.zzrv)));
                unsafe.putInt(t, j2, i4);
                return iZzb;
            case 68:
                if (i5 == 3) {
                    iZzb = zzez.zza(zzbn(i8), bArr, i, i2, (i3 & (-8)) | 4, zzfbVar);
                    object = unsafe.getInt(t, j2) == i4 ? unsafe.getObject(t, j) : null;
                    if (object == null) {
                        unsafe.putObject(t, j, zzfbVar.zzrw);
                    } else {
                        unsafe.putObject(t, j, zzgt.zzb(object, zzfbVar.zzrw));
                    }
                    unsafe.putInt(t, j2, i4);
                    return iZzb;
                }
            default:
                return i;
        }
    }

    private final zzir zzbn(int i) {
        int i2 = (i / 3) << 1;
        zzir zzirVar = (zzir) this.zzzb[i2];
        if (zzirVar != null) {
            return zzirVar;
        }
        zzir<T> zzirVarZzf = zzin.zzho().zzf((Class) this.zzzb[i2 + 1]);
        this.zzzb[i2] = zzirVarZzf;
        return zzirVarZzf;
    }

    private final Object zzbo(int i) {
        return this.zzzb[(i / 3) << 1];
    }

    private final zzgy zzbp(int i) {
        return (zzgy) this.zzzb[((i / 3) << 1) + 1];
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 19461. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    final int zza(T r29, byte[] r30, int r31, int r32, int r33, com.google.android.gms.internal.vision.zzfb r34) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 1946
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.vision.zzig.zza(java.lang.Object, byte[], int, int, int, com.google.android.gms.internal.vision.zzfb):int");
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:25:0x0088. Please report as an issue. */
    @Override // com.google.android.gms.internal.vision.zzir
    public final void zza(T t, byte[] bArr, int i, int i2, zzfb zzfbVar) throws IOException {
        int iZzbt;
        T t2;
        Unsafe unsafe;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        this = this;
        T t3 = t;
        byte[] bArr2 = bArr;
        int i12 = i2;
        zzfbVar = zzfbVar;
        if (this.zzzh) {
            Unsafe unsafe2 = zzyz;
            int i13 = -1;
            int iZzb = i;
            int i14 = -1;
            int i15 = 0;
            int i16 = 0;
            int i17 = 1048575;
            while (iZzb < i12) {
                int iZza = iZzb + 1;
                int i18 = bArr2[iZzb];
                if (i18 < 0) {
                    iZza = zzez.zza(i18, bArr2, iZza, zzfbVar);
                    i18 = zzfbVar.zzru;
                }
                int i19 = iZza;
                i14 = i18 >>> 3;
                int i20 = i18 & 7;
                if (i14 > i14) {
                    iZzbt = this.zzs(i14, i15 / 3);
                } else {
                    iZzbt = this.zzbt(i14);
                }
                if (iZzbt == i13) {
                    t2 = t3;
                    unsafe = unsafe2;
                    i3 = i18;
                    i4 = i14;
                    i5 = 0;
                } else {
                    int[] iArr = this.zzza;
                    int i21 = iArr[iZzbt + 1];
                    int i22 = (i21 & 267386880) >>> 20;
                    int i23 = i18;
                    int i24 = iZzbt;
                    long j = i21 & 1048575;
                    if (i22 <= 17) {
                        int i25 = iArr[i24 + 2];
                        int i26 = 1 << (i25 >>> 20);
                        int i27 = i25 & 1048575;
                        int i28 = 1048575;
                        if (i27 != i17) {
                            if (i17 != 1048575) {
                                unsafe2.putInt(t3, i17, i16);
                                i28 = 1048575;
                            }
                            if (i27 != i28) {
                                i16 = unsafe2.getInt(t3, i27);
                            }
                            i17 = i27;
                        }
                        switch (i22) {
                            case 0:
                                i28 = i28;
                                if (i20 != 1) {
                                    t2 = t3;
                                    unsafe = unsafe2;
                                    i4 = i14;
                                    i5 = i24;
                                    i3 = i23 == true ? 1 : 0;
                                } else {
                                    zzjp.zza(t3, j, zzez.zzc(bArr2, i19));
                                    iZzb = i19 + 8;
                                    i16 |= i26;
                                    i12 = i2;
                                    i15 = i24;
                                    i13 = -1;
                                }
                                break;
                            case 1:
                                i28 = i28;
                                if (i20 != 5) {
                                    t2 = t3;
                                    unsafe = unsafe2;
                                    i4 = i14;
                                    i5 = i24;
                                    i3 = i23 == true ? 1 : 0;
                                } else {
                                    zzjp.zza((Object) t3, j, zzez.zzd(bArr2, i19));
                                    iZzb = i19 + 4;
                                    i16 |= i26;
                                    i12 = i2;
                                    i15 = i24;
                                    i13 = -1;
                                }
                                break;
                            case 2:
                            case 3:
                                i28 = i28;
                                if (i20 != 0) {
                                    t2 = t3;
                                    unsafe = unsafe2;
                                    i4 = i14;
                                    i5 = i24;
                                    i3 = i23 == true ? 1 : 0;
                                } else {
                                    int iZzb2 = zzez.zzb(bArr2, i19, zzfbVar);
                                    Unsafe unsafe3 = unsafe2;
                                    T t4 = t3;
                                    unsafe3.putLong(t4, j, zzfbVar.zzrv);
                                    unsafe2 = unsafe3;
                                    t3 = t4;
                                    i16 |= i26;
                                    iZzb = iZzb2;
                                    i14 = i14;
                                    i15 = i24;
                                    i13 = -1;
                                    i12 = i2;
                                }
                                break;
                            case 4:
                            case 11:
                                i28 = i28;
                                if (i20 != 0) {
                                    t2 = t3;
                                    unsafe = unsafe2;
                                    i4 = i14;
                                    i5 = i24;
                                    i3 = i23 == true ? 1 : 0;
                                } else {
                                    int iZza2 = zzez.zza(bArr2, i19, zzfbVar);
                                    unsafe2.putInt(t3, j, zzfbVar.zzru);
                                    i16 |= i26;
                                    i12 = i2;
                                    iZzb = iZza2;
                                    i15 = i24;
                                    i13 = -1;
                                }
                                break;
                            case 5:
                            case 14:
                                i28 = i28;
                                if (i20 != 1) {
                                    t2 = t3;
                                    unsafe = unsafe2;
                                    i4 = i14;
                                    i5 = i24;
                                    i3 = i23 == true ? 1 : 0;
                                } else {
                                    Unsafe unsafe4 = unsafe2;
                                    T t5 = t3;
                                    unsafe4.putLong(t5, j, zzez.zzb(bArr2, i19));
                                    unsafe2 = unsafe4;
                                    t3 = t5;
                                    iZzb = i19 + 8;
                                    i16 |= i26;
                                    i12 = i2;
                                    i15 = i24;
                                    i13 = -1;
                                }
                                break;
                            case 6:
                            case 13:
                                i28 = i28;
                                if (i20 != 5) {
                                    t2 = t3;
                                    unsafe = unsafe2;
                                    i4 = i14;
                                    i5 = i24;
                                    i3 = i23 == true ? 1 : 0;
                                } else {
                                    unsafe2.putInt(t3, j, zzez.zza(bArr2, i19));
                                    iZzb = i19 + 4;
                                    i16 |= i26;
                                    i12 = i2;
                                    i15 = i24;
                                    i13 = -1;
                                }
                                break;
                            case 7:
                                i28 = i28;
                                if (i20 != 0) {
                                    t2 = t3;
                                    unsafe = unsafe2;
                                    i4 = i14;
                                    i5 = i24;
                                    i3 = i23 == true ? 1 : 0;
                                } else {
                                    iZzb = zzez.zzb(bArr2, i19, zzfbVar);
                                    zzjp.zza(t3, j, zzfbVar.zzrv != 0);
                                    i16 |= i26;
                                    i12 = i2;
                                    i15 = i24;
                                    i13 = -1;
                                }
                                break;
                            case 8:
                                i28 = i28;
                                if (i20 != 2) {
                                    t2 = t3;
                                    unsafe = unsafe2;
                                    i4 = i14;
                                    i5 = i24;
                                    i3 = i23 == true ? 1 : 0;
                                } else {
                                    if ((536870912 & i21) == 0) {
                                        iZzb = zzez.zzc(bArr2, i19, zzfbVar);
                                    } else {
                                        iZzb = zzez.zzd(bArr2, i19, zzfbVar);
                                    }
                                    unsafe2.putObject(t3, j, zzfbVar.zzrw);
                                    i16 |= i26;
                                    i15 = i24;
                                    i13 = -1;
                                }
                                break;
                            case 9:
                                i11 = i24;
                                if (i20 != 2) {
                                    i24 = i11;
                                    t2 = t3;
                                    unsafe = unsafe2;
                                    i4 = i14;
                                    i5 = i24;
                                    i3 = i23 == true ? 1 : 0;
                                } else {
                                    iZzb = zzez.zza(this.zzbn(i11), bArr2, i19, i12, zzfbVar);
                                    Object object = unsafe2.getObject(t3, j);
                                    if (object == null) {
                                        unsafe2.putObject(t3, j, zzfbVar.zzrw);
                                    } else {
                                        unsafe2.putObject(t3, j, zzgt.zzb(object, zzfbVar.zzrw));
                                    }
                                    i16 |= i26;
                                    i15 = i11;
                                    i13 = -1;
                                }
                                break;
                            case 10:
                                i11 = i24;
                                if (i20 != 2) {
                                    i24 = i11;
                                    t2 = t3;
                                    unsafe = unsafe2;
                                    i4 = i14;
                                    i5 = i24;
                                    i3 = i23 == true ? 1 : 0;
                                } else {
                                    iZzb = zzez.zze(bArr2, i19, zzfbVar);
                                    unsafe2.putObject(t3, j, zzfbVar.zzrw);
                                    i16 |= i26;
                                    i15 = i11;
                                    i13 = -1;
                                }
                                break;
                            case 12:
                                i11 = i24;
                                if (i20 != 0) {
                                    i24 = i11;
                                    t2 = t3;
                                    unsafe = unsafe2;
                                    i4 = i14;
                                    i5 = i24;
                                    i3 = i23 == true ? 1 : 0;
                                } else {
                                    iZzb = zzez.zza(bArr2, i19, zzfbVar);
                                    unsafe2.putInt(t3, j, zzfbVar.zzru);
                                    i16 |= i26;
                                    i15 = i11;
                                    i13 = -1;
                                }
                                break;
                            case 15:
                                i11 = i24;
                                if (i20 != 0) {
                                    i24 = i11;
                                    t2 = t3;
                                    unsafe = unsafe2;
                                    i4 = i14;
                                    i5 = i24;
                                    i3 = i23 == true ? 1 : 0;
                                } else {
                                    iZzb = zzez.zza(bArr2, i19, zzfbVar);
                                    unsafe2.putInt(t3, j, zzft.zzav(zzfbVar.zzru));
                                    i16 |= i26;
                                    i15 = i11;
                                    i13 = -1;
                                }
                                break;
                            case 16:
                                if (i20 != 0) {
                                    i28 = i28;
                                    t2 = t3;
                                    unsafe = unsafe2;
                                    i4 = i14;
                                    i5 = i24;
                                    i3 = i23 == true ? 1 : 0;
                                } else {
                                    int iZzb3 = zzez.zzb(bArr2, i19, zzfbVar);
                                    Unsafe unsafe5 = unsafe2;
                                    T t6 = t3;
                                    i11 = i24;
                                    unsafe5.putLong(t6, j, zzft.zzr(zzfbVar.zzrv));
                                    unsafe2 = unsafe5;
                                    t3 = t6;
                                    i16 |= i26;
                                    iZzb = iZzb3;
                                    i15 = i11;
                                    i13 = -1;
                                }
                                break;
                            default:
                                i28 = i28;
                                t2 = t3;
                                unsafe = unsafe2;
                                i4 = i14;
                                i5 = i24;
                                i3 = i23 == true ? 1 : 0;
                                break;
                        }
                    } else {
                        i5 = i24;
                        if (i22 != 27) {
                            i6 = i19;
                            Unsafe unsafe6 = unsafe2;
                            if (i22 <= 49) {
                                int i29 = i17;
                                i7 = i16;
                                unsafe = unsafe6;
                                int iZza3 = this.zza(t, bArr, i6, i2, i23 == true ? 1 : 0, i14, i20, i5, i21, i22, j, zzfbVar);
                                if (iZza3 == i6) {
                                    i19 = iZza3;
                                    i4 = i14;
                                    i3 = i23 == true ? 1 : 0;
                                    i16 = i7;
                                    t2 = t;
                                    i17 = i29;
                                } else {
                                    t3 = t;
                                    i17 = i29;
                                    iZzb = iZza3;
                                    i15 = i5;
                                    i14 = i14;
                                    i16 = i7;
                                    unsafe2 = unsafe;
                                    i13 = -1;
                                    bArr2 = bArr;
                                    i12 = i2;
                                }
                            } else {
                                i7 = i16;
                                unsafe = unsafe6;
                                i8 = i14;
                                i9 = i17;
                                i10 = i23 == true ? 1 : 0;
                                if (i22 == 50) {
                                    if (i20 == 2) {
                                        int iZza4 = zza(t, bArr, i6, i2, i5, j, zzfbVar);
                                        if (iZza4 == i6) {
                                            i5 = i5;
                                            i19 = iZza4;
                                        } else {
                                            i5 = i5;
                                            this = this;
                                            t3 = t;
                                            bArr2 = bArr;
                                            zzfbVar = zzfbVar;
                                            iZzb = iZza4;
                                            i15 = i5;
                                            i14 = i8;
                                            i17 = i9;
                                            i16 = i7;
                                            unsafe2 = unsafe;
                                            i13 = -1;
                                            i12 = i2;
                                        }
                                    } else {
                                        i5 = i5;
                                        i19 = i6;
                                    }
                                    i4 = i8;
                                    i3 = i10;
                                    i17 = i9;
                                    i16 = i7;
                                    t2 = t;
                                } else {
                                    i4 = i8;
                                    int iZza5 = zza(t, bArr, i6, i2, i10 == true ? 1 : 0, i4, i20, i21, i22, j, i5, zzfbVar);
                                    t2 = t;
                                    i3 = i10 == true ? 1 : 0;
                                    if (iZza5 == i6) {
                                        i5 = i5;
                                        i19 = iZza5;
                                        i17 = i9;
                                        i16 = i7;
                                    } else {
                                        i5 = i5;
                                        i14 = i4;
                                        iZzb = iZza5;
                                        i15 = i5;
                                        t3 = t2;
                                        i17 = i9;
                                        i16 = i7;
                                        unsafe2 = unsafe;
                                        i13 = -1;
                                        bArr2 = bArr;
                                        i12 = i2;
                                    }
                                }
                            }
                        } else if (i20 == 2) {
                            zzgz zzgzVarZzah = (zzgz) unsafe2.getObject(t3, j);
                            if (!zzgzVarZzah.zzdo()) {
                                int size = zzgzVarZzah.size();
                                zzgzVarZzah = zzgzVarZzah.zzah(size == 0 ? 10 : size << 1);
                                unsafe2.putObject(t3, j, zzgzVarZzah);
                            }
                            int iZza6 = zzez.zza(this.zzbn(i5), i23 == true ? 1 : 0, bArr2, i19, i2, zzgzVarZzah, zzfbVar);
                            bArr2 = bArr;
                            zzfbVar = zzfbVar;
                            iZzb = iZza6;
                            i15 = i5;
                            unsafe2 = unsafe2;
                            i14 = i14;
                            i13 = -1;
                            t3 = t;
                            i12 = i2;
                        } else {
                            i6 = i19;
                            i7 = i16;
                            unsafe = unsafe2;
                            i8 = i14;
                            i9 = i17;
                            i10 = i23 == true ? 1 : 0;
                            i19 = i6;
                            i4 = i8;
                            i3 = i10;
                            i17 = i9;
                            i16 = i7;
                            t2 = t;
                        }
                    }
                }
                int iZza7 = zzez.zza(i3 == true ? 1 : 0, bArr, i19, i2, zzt(t2), zzfbVar);
                bArr2 = bArr;
                zzfbVar = zzfbVar;
                i14 = i4;
                i15 = i5;
                t3 = t2;
                unsafe2 = unsafe;
                i13 = -1;
                i12 = i2;
                iZzb = iZza7;
                this = this;
            }
            T t7 = t3;
            Unsafe unsafe7 = unsafe2;
            int i30 = i12;
            int i31 = i17;
            int i32 = i16;
            if (i31 != 1048575) {
                unsafe7.putInt(t7, i31, i32);
            }
            if (iZzb != i30) {
                throw zzhc.zzgs();
            }
            return;
        }
        zza(t3, bArr, i, i12, 0, zzfbVar);
    }

    @Override // com.google.android.gms.internal.vision.zzir
    public final void zzh(T t) {
        int i;
        int[] iArr;
        int i2 = this.zzzk;
        while (true) {
            i = this.zzzl;
            iArr = this.zzzj;
            if (i2 >= i) {
                break;
            }
            long jZzbq = zzbq(iArr[i2]) & 1048575;
            Object objZzp = zzjp.zzp(t, jZzbq);
            if (objZzp != null) {
                zzjp.zza(t, jZzbq, this.zzzq.zzo(objZzp));
            }
            i2++;
        }
        int length = iArr.length;
        while (i < length) {
            this.zzzn.zzb(t, this.zzzj[i]);
            i++;
        }
        this.zzzo.zzh(t);
        if (this.zzzf) {
            this.zzzp.zzh(t);
        }
    }

    private final <UT, UB> UB zza(Object obj, int i, UB ub, zzjj<UT, UB> zzjjVar) {
        zzgy zzgyVarZzbp;
        int i2 = this.zzza[i];
        Object objZzp = zzjp.zzp(obj, zzbq(i) & 1048575);
        return (objZzp == null || (zzgyVarZzbp = zzbp(i)) == null) ? ub : (UB) zza(i, i2, this.zzzq.zzl(objZzp), zzgyVarZzbp, ub, zzjjVar);
    }

    private final <K, V, UT, UB> UB zza(int i, int i2, Map<K, V> map, zzgy zzgyVar, UB ub, zzjj<UT, UB> zzjjVar) {
        zzht<?, ?> zzhtVarZzq = this.zzzq.zzq(zzbo(i));
        Iterator<Map.Entry<K, V>> it = map.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<K, V> next = it.next();
            if (!zzgyVar.zzg(((Integer) next.getValue()).intValue())) {
                if (ub == null) {
                    ub = zzjjVar.zzif();
                }
                zzfp zzfpVarZzaq = zzfh.zzaq(zzhu.zza(zzhtVarZzq, next.getKey(), next.getValue()));
                try {
                    zzhu.zza(zzfpVarZzaq.zzew(), zzhtVarZzq, next.getKey(), next.getValue());
                    zzjjVar.zza(ub, i2, zzfpVarZzaq.zzev());
                    it.remove();
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
            }
        }
        return ub;
    }

    /* JADX WARN: Code duplicated, block: B:50:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:52:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:55:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:58:0x00ec A[LOOP:2: B:53:0x00db->B:58:0x00ec, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:75:0x00eb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:82:0x0100 A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v19 */
    /* JADX WARN: Type inference failed for: r15v20 */
    /* JADX WARN: Type inference failed for: r15v21, types: [com.google.android.gms.internal.vision.zzir] */
    /* JADX WARN: Type inference failed for: r15v24 */
    /* JADX WARN: Type inference failed for: r15v25 */
    /* JADX WARN: Type inference failed for: r15v7, types: [com.google.android.gms.internal.vision.zzir] */
    @Override // com.google.android.gms.internal.vision.zzir
    public final boolean zzu(T t) {
        int i;
        int i2;
        zzig<T> zzigVar;
        T t2;
        List list;
        ?? Zzbn;
        int i3;
        int i4 = 1048575;
        int i5 = 0;
        int i6 = 0;
        while (i5 < this.zzzk) {
            int i7 = this.zzzj[i5];
            int i8 = this.zzza[i7];
            int iZzbq = this.zzbq(i7);
            int i9 = this.zzza[i7 + 2];
            int i10 = i9 & 1048575;
            int i11 = 1 << (i9 >>> 20);
            if (i10 != i4) {
                if (i10 != 1048575) {
                    i6 = zzyz.getInt(t, i10);
                }
                i2 = i6;
                i = i10;
            } else {
                i = i4;
                i2 = i6;
            }
            if ((268435456 & iZzbq) != 0) {
                zzigVar = this;
                t2 = t;
                if (!zzigVar.zza(t2, i7, i, i2, i11)) {
                    return false;
                }
            } else {
                zzigVar = this;
                t2 = t;
            }
            int i12 = (267386880 & iZzbq) >>> 20;
            if (i12 == 9 || i12 == 17) {
                if (zzigVar.zza(t2, i7, i, i2, i11) && !zza(t2, iZzbq, zzigVar.zzbn(i7))) {
                    return false;
                }
            } else if (i12 == 27) {
                list = (List) zzjp.zzp(t2, iZzbq & 1048575);
                if (list.isEmpty()) {
                    continue;
                } else {
                    Zzbn = zzigVar.zzbn(i7);
                    for (i3 = 0; i3 < list.size(); i3++) {
                        if (!Zzbn.zzu(list.get(i3))) {
                            return false;
                        }
                    }
                }
            } else if (i12 == 60 || i12 == 68) {
                if (zzigVar.zza(t2, i8, i7) && !zza(t2, iZzbq, zzigVar.zzbn(i7))) {
                    return false;
                }
            } else if (i12 == 49) {
                list = (List) zzjp.zzp(t2, iZzbq & 1048575);
                if (list.isEmpty()) {
                    Zzbn = zzigVar.zzbn(i7);
                    while (i3 < list.size()) {
                        if (!Zzbn.zzu(list.get(i3))) {
                            return false;
                        }
                    }
                } else {
                    continue;
                }
            } else if (i12 != 50) {
                continue;
            } else {
                Map<?, ?> mapZzm = zzigVar.zzzq.zzm(zzjp.zzp(t2, iZzbq & 1048575));
                if (mapZzm.isEmpty()) {
                    continue;
                } else if (zzigVar.zzzq.zzq(zzigVar.zzbo(i7)).zzyu.zzip() == zzkd.MESSAGE) {
                    ?? Zzf = 0;
                    for (Object obj : mapZzm.values()) {
                        if (Zzf == 0) {
                            Zzf = Zzf;
                            Zzf = zzin.zzho().zzf(obj.getClass());
                        }
                        Zzf = Zzf;
                        if (!Zzf.zzu(obj)) {
                            return false;
                        }
                    }
                } else {
                    continue;
                }
            }
            i5++;
            this = zzigVar;
            t = t2;
            i4 = i;
            i6 = i2;
        }
        zzig<T> zzigVar2 = this;
        return !zzigVar2.zzzf || zzigVar2.zzzp.zzf(t).isInitialized();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static boolean zza(Object obj, int i, zzir zzirVar) {
        return zzirVar.zzu(zzjp.zzp(obj, i & 1048575));
    }

    private static void zza(int i, Object obj, zzkg zzkgVar) throws IOException {
        if (obj instanceof String) {
            zzkgVar.zza(i, (String) obj);
        } else {
            zzkgVar.zza(i, (zzfh) obj);
        }
    }

    private final void zza(Object obj, int i, zzis zzisVar) throws IOException {
        if (zzbs(i)) {
            zzjp.zza(obj, i & 1048575, zzisVar.zzec());
        } else if (this.zzzg) {
            zzjp.zza(obj, i & 1048575, zzisVar.readString());
        } else {
            zzjp.zza(obj, i & 1048575, zzisVar.zzed());
        }
    }

    private final int zzbq(int i) {
        return this.zzza[i + 1];
    }

    private final int zzbr(int i) {
        return this.zzza[i + 2];
    }

    private static <T> double zzf(T t, long j) {
        return ((Double) zzjp.zzp(t, j)).doubleValue();
    }

    private static <T> float zzg(T t, long j) {
        return ((Float) zzjp.zzp(t, j)).floatValue();
    }

    private static <T> int zzh(T t, long j) {
        return ((Integer) zzjp.zzp(t, j)).intValue();
    }

    private static <T> long zzi(T t, long j) {
        return ((Long) zzjp.zzp(t, j)).longValue();
    }

    private static <T> boolean zzj(T t, long j) {
        return ((Boolean) zzjp.zzp(t, j)).booleanValue();
    }

    private final boolean zzc(T t, T t2, int i) {
        return zza(t, i) == zza(t2, i);
    }

    private final boolean zza(T t, int i, int i2, int i3, int i4) {
        if (i2 == 1048575) {
            return zza(t, i);
        }
        return (i3 & i4) != 0;
    }

    private final boolean zza(T t, int i) {
        int iZzbr = zzbr(i);
        long j = iZzbr & 1048575;
        if (j != 1048575) {
            return ((1 << (iZzbr >>> 20)) & zzjp.zzk(t, j)) != 0;
        }
        int iZzbq = zzbq(i);
        long j2 = iZzbq & 1048575;
        switch ((iZzbq & 267386880) >>> 20) {
            case 0:
                return zzjp.zzo(t, j2) != 0.0d;
            case 1:
                return zzjp.zzn(t, j2) != 0.0f;
            case 2:
                return zzjp.zzl(t, j2) != 0;
            case 3:
                return zzjp.zzl(t, j2) != 0;
            case 4:
                return zzjp.zzk(t, j2) != 0;
            case 5:
                return zzjp.zzl(t, j2) != 0;
            case 6:
                return zzjp.zzk(t, j2) != 0;
            case 7:
                return zzjp.zzm(t, j2);
            case 8:
                Object objZzp = zzjp.zzp(t, j2);
                if (objZzp instanceof String) {
                    return !((String) objZzp).isEmpty();
                }
                if (objZzp instanceof zzfh) {
                    return !zzfh.zzsd.equals(objZzp);
                }
                throw new IllegalArgumentException();
            case 9:
                return zzjp.zzp(t, j2) != null;
            case 10:
                return !zzfh.zzsd.equals(zzjp.zzp(t, j2));
            case 11:
                return zzjp.zzk(t, j2) != 0;
            case 12:
                return zzjp.zzk(t, j2) != 0;
            case 13:
                return zzjp.zzk(t, j2) != 0;
            case 14:
                return zzjp.zzl(t, j2) != 0;
            case 15:
                return zzjp.zzk(t, j2) != 0;
            case 16:
                return zzjp.zzl(t, j2) != 0;
            case 17:
                return zzjp.zzp(t, j2) != null;
            default:
                throw new IllegalArgumentException();
        }
    }

    private final void zzb(T t, int i) {
        int iZzbr = zzbr(i);
        long j = 1048575 & iZzbr;
        if (j == 1048575) {
            return;
        }
        zzjp.zzb(t, j, (1 << (iZzbr >>> 20)) | zzjp.zzk(t, j));
    }

    private final boolean zza(T t, int i, int i2) {
        return zzjp.zzk(t, (long) (zzbr(i2) & 1048575)) == i;
    }

    private final void zzb(T t, int i, int i2) {
        zzjp.zzb(t, zzbr(i2) & 1048575, i);
    }

    private final int zzbt(int i) {
        if (i < this.zzzc || i > this.zzzd) {
            return -1;
        }
        return zzt(i, 0);
    }

    private final int zzs(int i, int i2) {
        if (i < this.zzzc || i > this.zzzd) {
            return -1;
        }
        return zzt(i, i2);
    }

    private final int zzt(int i, int i2) {
        int length = (this.zzza.length / 3) - 1;
        while (i2 <= length) {
            int i3 = (length + i2) >>> 1;
            int i4 = i3 * 3;
            int i5 = this.zzza[i4];
            if (i == i5) {
                return i4;
            }
            if (i < i5) {
                length = i3 - 1;
            } else {
                i2 = i3 + 1;
            }
        }
        return -1;
    }
}
