package com.google.android.gms.internal.firebase_ml;

import androidx.compose.runtime.composer.linkbuffer.GroupFlagsKt;
import java.io.IOException;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: com.google.firebase:firebase-ml-common@@22.1.1 */
/* JADX INFO: loaded from: classes7.dex */
final class zzyo<T> implements zzze<T> {
    private static final int[] zzcny = new int[0];
    private static final Unsafe zzcnz = zzaac.zzxe();
    private final int[] zzcoa;
    private final Object[] zzcob;
    private final int zzcoc;
    private final int zzcod;
    private final zzyk zzcoe;
    private final boolean zzcof;
    private final boolean zzcog;
    private final boolean zzcoh;
    private final boolean zzcoi;
    private final int[] zzcoj;
    private final int zzcok;
    private final int zzcol;
    private final zzys zzcom;
    private final zzxu zzcon;
    private final zzzw<?, ?> zzcoo;
    private final zzwq<?> zzcop;
    private final zzyh zzcoq;

    private zzyo(int[] iArr, Object[] objArr, int i, int i2, zzyk zzykVar, boolean z, boolean z2, int[] iArr2, int i3, int i4, zzys zzysVar, zzxu zzxuVar, zzzw<?, ?> zzzwVar, zzwq<?> zzwqVar, zzyh zzyhVar) {
        this.zzcoa = iArr;
        this.zzcob = objArr;
        this.zzcoc = i;
        this.zzcod = i2;
        this.zzcog = zzykVar instanceof zzwz;
        this.zzcoh = z;
        this.zzcof = zzwqVar != null && zzwqVar.zze(zzykVar);
        this.zzcoi = false;
        this.zzcoj = iArr2;
        this.zzcok = i3;
        this.zzcol = i4;
        this.zzcom = zzysVar;
        this.zzcon = zzxuVar;
        this.zzcoo = zzzwVar;
        this.zzcop = zzwqVar;
        this.zzcoe = zzykVar;
        this.zzcoq = zzyhVar;
    }

    /* JADX WARN: Code duplicated, block: B:125:0x0273  */
    /* JADX WARN: Code duplicated, block: B:126:0x0276  */
    /* JADX WARN: Code duplicated, block: B:129:0x0290  */
    /* JADX WARN: Code duplicated, block: B:130:0x0293  */
    /* JADX WARN: Code duplicated, block: B:178:0x037f  */
    static <T> zzyo<T> zza(Class<T> cls, zzyi zzyiVar, zzys zzysVar, zzxu zzxuVar, zzzw<?, ?> zzzwVar, zzwq<?> zzwqVar, zzyh zzyhVar) {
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
        if (zzyiVar instanceof zzzb) {
            zzzb zzzbVar = (zzzb) zzyiVar;
            int i26 = 0;
            boolean z = zzzbVar.zzvx() == zzwz.zzg.zzcmc;
            String strZzwi = zzzbVar.zzwi();
            int length = strZzwi.length();
            if (strZzwi.charAt(0) >= 55296) {
                int i27 = 1;
                while (true) {
                    i = i27 + 1;
                    if (strZzwi.charAt(i27) < 55296) {
                        break;
                    }
                    i27 = i;
                }
            } else {
                i = 1;
            }
            int i28 = i + 1;
            int iCharAt5 = strZzwi.charAt(i);
            if (iCharAt5 >= 55296) {
                int i29 = iCharAt5 & 8191;
                int i30 = 13;
                while (true) {
                    i25 = i28 + 1;
                    cCharAt13 = strZzwi.charAt(i28);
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
                iArr = zzcny;
                i3 = 0;
            } else {
                int i31 = i28 + 1;
                int iCharAt6 = strZzwi.charAt(i28);
                if (iCharAt6 >= 55296) {
                    int i32 = iCharAt6 & 8191;
                    int i33 = 13;
                    while (true) {
                        i11 = i31 + 1;
                        cCharAt8 = strZzwi.charAt(i31);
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
                int iCharAt7 = strZzwi.charAt(i31);
                if (iCharAt7 >= 55296) {
                    int i35 = iCharAt7 & 8191;
                    int i36 = 13;
                    while (true) {
                        i10 = i34 + 1;
                        cCharAt7 = strZzwi.charAt(i34);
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
                iCharAt = strZzwi.charAt(i34);
                if (iCharAt >= 55296) {
                    int i38 = iCharAt & 8191;
                    int i39 = 13;
                    while (true) {
                        i9 = i37 + 1;
                        cCharAt6 = strZzwi.charAt(i37);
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
                iCharAt2 = strZzwi.charAt(i37);
                if (iCharAt2 >= 55296) {
                    int i41 = iCharAt2 & 8191;
                    int i42 = 13;
                    while (true) {
                        i8 = i40 + 1;
                        cCharAt5 = strZzwi.charAt(i40);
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
                iCharAt3 = strZzwi.charAt(i40);
                if (iCharAt3 >= 55296) {
                    int i44 = iCharAt3 & 8191;
                    int i45 = 13;
                    while (true) {
                        i7 = i43 + 1;
                        cCharAt4 = strZzwi.charAt(i43);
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
                int iCharAt8 = strZzwi.charAt(i43);
                if (iCharAt8 >= 55296) {
                    int i47 = iCharAt8 & 8191;
                    int i48 = 13;
                    while (true) {
                        i6 = i46 + 1;
                        cCharAt3 = strZzwi.charAt(i46);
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
                int iCharAt9 = strZzwi.charAt(i46);
                if (iCharAt9 >= 55296) {
                    int i50 = iCharAt9 & 8191;
                    int i51 = 13;
                    while (true) {
                        i5 = i49 + 1;
                        cCharAt2 = strZzwi.charAt(i49);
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
                iCharAt4 = strZzwi.charAt(i49);
                if (iCharAt4 >= 55296) {
                    int i53 = iCharAt4 & 8191;
                    int i54 = i52;
                    int i55 = 13;
                    while (true) {
                        i4 = i54 + 1;
                        cCharAt = strZzwi.charAt(i54);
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
            Unsafe unsafe = zzcnz;
            Object[] objArrZzwj = zzzbVar.zzwj();
            Class<?> cls2 = zzzbVar.zzvz().getClass();
            int[] iArr3 = new int[iCharAt3 * 3];
            Object[] objArr = new Object[iCharAt3 << 1];
            int i56 = i3 + iCharAt4;
            int i57 = i56;
            int i58 = iCharAt4;
            int i59 = 0;
            int i60 = 0;
            while (i28 < length) {
                int i61 = i28 + 1;
                int iCharAt10 = strZzwi.charAt(i28);
                zzzb zzzbVar2 = zzzbVar;
                if (iCharAt10 >= 55296) {
                    int i62 = iCharAt10 & 8191;
                    int i63 = i61;
                    int i64 = 13;
                    while (true) {
                        i24 = i63 + 1;
                        cCharAt12 = strZzwi.charAt(i63);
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
                int iCharAt11 = strZzwi.charAt(i13);
                if (iCharAt11 >= 55296) {
                    int i66 = iCharAt11 & 8191;
                    int i67 = i65;
                    int i68 = 13;
                    while (true) {
                        i22 = i67 + 1;
                        cCharAt11 = strZzwi.charAt(i67);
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
                    int iCharAt12 = strZzwi.charAt(i14);
                    char c = 55296;
                    if (iCharAt12 >= 55296) {
                        int i73 = iCharAt12 & 8191;
                        int i74 = 13;
                        while (true) {
                            i21 = i72 + 1;
                            cCharAt10 = strZzwi.charAt(i72);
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
                        objArr[((i60 / 3) << 1) + 1] = objArrZzwj[i2];
                    } else {
                        if (i75 == 12 && !z) {
                            i18 = i2 + 1;
                            objArr[((i60 / 3) << 1) + 1] = objArrZzwj[i2];
                        }
                        i19 = i76 << 1;
                        obj = objArrZzwj[i19];
                        if (obj instanceof Field) {
                            fieldZza2 = (Field) obj;
                        } else {
                            fieldZza2 = zza(cls2, (String) obj);
                            objArrZzwj[i19] = fieldZza2;
                        }
                        int i77 = i72;
                        int iObjectFieldOffset3 = (int) unsafe.objectFieldOffset(fieldZza2);
                        i20 = i19 + 1;
                        obj2 = objArrZzwj[i20];
                        if (obj2 instanceof Field) {
                            fieldZza3 = (Field) obj2;
                        } else {
                            fieldZza3 = zza(cls2, (String) obj2);
                            objArrZzwj[i20] = fieldZza3;
                        }
                        strZzwi = strZzwi;
                        iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldZza3);
                        i17 = iObjectFieldOffset3;
                        i16 = 0;
                        i15 = i77;
                    }
                    i2 = i18;
                    i19 = i76 << 1;
                    obj = objArrZzwj[i19];
                    if (obj instanceof Field) {
                        fieldZza2 = (Field) obj;
                    } else {
                        fieldZza2 = zza(cls2, (String) obj);
                        objArrZzwj[i19] = fieldZza2;
                    }
                    int i78 = i72;
                    int iObjectFieldOffset4 = (int) unsafe.objectFieldOffset(fieldZza2);
                    i20 = i19 + 1;
                    obj2 = objArrZzwj[i20];
                    if (obj2 instanceof Field) {
                        fieldZza3 = (Field) obj2;
                    } else {
                        fieldZza3 = zza(cls2, (String) obj2);
                        objArrZzwj[i20] = fieldZza3;
                    }
                    strZzwi = strZzwi;
                    iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldZza3);
                    i17 = iObjectFieldOffset4;
                    i16 = 0;
                    i15 = i78;
                } else {
                    int i79 = i2 + 1;
                    Field fieldZza4 = zza(cls2, (String) objArrZzwj[i2]);
                    if (i70 == 9 || i70 == 17) {
                        objArr[((i60 / 3) << 1) + 1] = fieldZza4.getType();
                    } else {
                        if (i70 == 27 || i70 == 49) {
                            i2 += 2;
                            objArr[((i60 / 3) << 1) + 1] = objArrZzwj[i79];
                        } else if (i70 == 12 || i70 == 30 || i70 == 44) {
                            if (!z) {
                                i2 += 2;
                                objArr[((i60 / 3) << 1) + 1] = objArrZzwj[i79];
                            }
                        } else if (i70 == 50) {
                            int i80 = i58 + 1;
                            iArr[i58] = i60;
                            int i81 = (i60 / 3) << 1;
                            int i82 = i2 + 2;
                            objArr[i81] = objArrZzwj[i79];
                            if ((iCharAt11 & 2048) != 0) {
                                objArr[i81 + 1] = objArrZzwj[i82];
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
                            int iCharAt13 = strZzwi.charAt(i14);
                            if (iCharAt13 >= 55296) {
                                int i84 = iCharAt13 & 8191;
                                int i85 = 13;
                                while (true) {
                                    i15 = i83 + 1;
                                    cCharAt9 = strZzwi.charAt(i83);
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
                            Object obj3 = objArrZzwj[i86];
                            if (obj3 instanceof Field) {
                                fieldZza = (Field) obj3;
                            } else {
                                fieldZza = zza(cls2, (String) obj3);
                                objArrZzwj[i86] = fieldZza;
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
                zzzbVar = zzzbVar2;
                length = i12;
                i28 = i15;
                iArr3 = iArr4;
                strZzwi = strZzwi;
            }
            return new zzyo<>(iArr3, objArr, iCharAt, iCharAt2, zzzbVar.zzvz(), z, false, iArr, iCharAt4, i56, zzysVar, zzxuVar, zzzwVar, zzwqVar, zzyhVar);
        }
        ((zzzt) zzyiVar).zzvx();
        int i90 = zzwz.zzg.zzcmc;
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

    @Override // com.google.android.gms.internal.firebase_ml.zzze
    public final T newInstance() {
        return (T) this.zzcom.newInstance(this.zzcoe);
    }

    /* JADX WARN: Code duplicated, block: B:104:0x01c1  */
    @Override // com.google.android.gms.internal.firebase_ml.zzze
    public final boolean equals(T t, T t2) {
        int length = this.zzcoa.length;
        int i = 0;
        while (true) {
            boolean zZzf = true;
            if (i < length) {
                int iZzdw = zzdw(i);
                long j = iZzdw & 1048575;
                switch ((iZzdw & 267386880) >>> 20) {
                    case 0:
                        if (!zzc(t, t2, i) || Double.doubleToLongBits(zzaac.zzo(t, j)) != Double.doubleToLongBits(zzaac.zzo(t2, j))) {
                            zZzf = false;
                        }
                        break;
                    case 1:
                        if (!zzc(t, t2, i) || Float.floatToIntBits(zzaac.zzn(t, j)) != Float.floatToIntBits(zzaac.zzn(t2, j))) {
                            zZzf = false;
                        }
                        break;
                    case 2:
                        if (!zzc(t, t2, i) || zzaac.zzl(t, j) != zzaac.zzl(t2, j)) {
                            zZzf = false;
                        }
                        break;
                    case 3:
                        if (!zzc(t, t2, i) || zzaac.zzl(t, j) != zzaac.zzl(t2, j)) {
                            zZzf = false;
                        }
                        break;
                    case 4:
                        if (!zzc(t, t2, i) || zzaac.zzk(t, j) != zzaac.zzk(t2, j)) {
                            zZzf = false;
                        }
                        break;
                    case 5:
                        if (!zzc(t, t2, i) || zzaac.zzl(t, j) != zzaac.zzl(t2, j)) {
                            zZzf = false;
                        }
                        break;
                    case 6:
                        if (!zzc(t, t2, i) || zzaac.zzk(t, j) != zzaac.zzk(t2, j)) {
                            zZzf = false;
                        }
                        break;
                    case 7:
                        if (!zzc(t, t2, i) || zzaac.zzm(t, j) != zzaac.zzm(t2, j)) {
                            zZzf = false;
                        }
                        break;
                    case 8:
                        if (!zzc(t, t2, i) || !zzzg.zzf(zzaac.zzp(t, j), zzaac.zzp(t2, j))) {
                            zZzf = false;
                        }
                        break;
                    case 9:
                        if (!zzc(t, t2, i) || !zzzg.zzf(zzaac.zzp(t, j), zzaac.zzp(t2, j))) {
                            zZzf = false;
                        }
                        break;
                    case 10:
                        if (!zzc(t, t2, i) || !zzzg.zzf(zzaac.zzp(t, j), zzaac.zzp(t2, j))) {
                            zZzf = false;
                        }
                        break;
                    case 11:
                        if (!zzc(t, t2, i) || zzaac.zzk(t, j) != zzaac.zzk(t2, j)) {
                            zZzf = false;
                        }
                        break;
                    case 12:
                        if (!zzc(t, t2, i) || zzaac.zzk(t, j) != zzaac.zzk(t2, j)) {
                            zZzf = false;
                        }
                        break;
                    case 13:
                        if (!zzc(t, t2, i) || zzaac.zzk(t, j) != zzaac.zzk(t2, j)) {
                            zZzf = false;
                        }
                        break;
                    case 14:
                        if (!zzc(t, t2, i) || zzaac.zzl(t, j) != zzaac.zzl(t2, j)) {
                            zZzf = false;
                        }
                        break;
                    case 15:
                        if (!zzc(t, t2, i) || zzaac.zzk(t, j) != zzaac.zzk(t2, j)) {
                            zZzf = false;
                        }
                        break;
                    case 16:
                        if (!zzc(t, t2, i) || zzaac.zzl(t, j) != zzaac.zzl(t2, j)) {
                            zZzf = false;
                        }
                        break;
                    case 17:
                        if (!zzc(t, t2, i) || !zzzg.zzf(zzaac.zzp(t, j), zzaac.zzp(t2, j))) {
                            zZzf = false;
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
                        zZzf = zzzg.zzf(zzaac.zzp(t, j), zzaac.zzp(t2, j));
                        break;
                    case 50:
                        zZzf = zzzg.zzf(zzaac.zzp(t, j), zzaac.zzp(t2, j));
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
                        long jZzdx = zzdx(i) & 1048575;
                        if (zzaac.zzk(t, jZzdx) != zzaac.zzk(t2, jZzdx) || !zzzg.zzf(zzaac.zzp(t, j), zzaac.zzp(t2, j))) {
                            zZzf = false;
                        }
                        break;
                }
                if (!zZzf) {
                    return false;
                }
                i += 3;
            } else {
                if (!this.zzcoo.zzae(t).equals(this.zzcoo.zzae(t2))) {
                    return false;
                }
                if (this.zzcof) {
                    return this.zzcop.zzo(t).equals(this.zzcop.zzo(t2));
                }
                return true;
            }
        }
    }

    @Override // com.google.android.gms.internal.firebase_ml.zzze
    public final int hashCode(T t) {
        int i;
        int iZzaf;
        int length = this.zzcoa.length;
        int i2 = 0;
        for (int i3 = 0; i3 < length; i3 += 3) {
            int iZzdw = zzdw(i3);
            int i4 = this.zzcoa[i3];
            long j = 1048575 & iZzdw;
            int iHashCode = 37;
            switch ((iZzdw & 267386880) >>> 20) {
                case 0:
                    i = i2 * 53;
                    iZzaf = zzxd.zzaf(Double.doubleToLongBits(zzaac.zzo(t, j)));
                    i2 = i + iZzaf;
                    break;
                case 1:
                    i = i2 * 53;
                    iZzaf = Float.floatToIntBits(zzaac.zzn(t, j));
                    i2 = i + iZzaf;
                    break;
                case 2:
                    i = i2 * 53;
                    iZzaf = zzxd.zzaf(zzaac.zzl(t, j));
                    i2 = i + iZzaf;
                    break;
                case 3:
                    i = i2 * 53;
                    iZzaf = zzxd.zzaf(zzaac.zzl(t, j));
                    i2 = i + iZzaf;
                    break;
                case 4:
                    i = i2 * 53;
                    iZzaf = zzaac.zzk(t, j);
                    i2 = i + iZzaf;
                    break;
                case 5:
                    i = i2 * 53;
                    iZzaf = zzxd.zzaf(zzaac.zzl(t, j));
                    i2 = i + iZzaf;
                    break;
                case 6:
                    i = i2 * 53;
                    iZzaf = zzaac.zzk(t, j);
                    i2 = i + iZzaf;
                    break;
                case 7:
                    i = i2 * 53;
                    iZzaf = zzxd.zzaz(zzaac.zzm(t, j));
                    i2 = i + iZzaf;
                    break;
                case 8:
                    i = i2 * 53;
                    iZzaf = ((String) zzaac.zzp(t, j)).hashCode();
                    i2 = i + iZzaf;
                    break;
                case 9:
                    Object objZzp = zzaac.zzp(t, j);
                    if (objZzp != null) {
                        iHashCode = objZzp.hashCode();
                    }
                    i2 = (i2 * 53) + iHashCode;
                    break;
                case 10:
                    i = i2 * 53;
                    iZzaf = zzaac.zzp(t, j).hashCode();
                    i2 = i + iZzaf;
                    break;
                case 11:
                    i = i2 * 53;
                    iZzaf = zzaac.zzk(t, j);
                    i2 = i + iZzaf;
                    break;
                case 12:
                    i = i2 * 53;
                    iZzaf = zzaac.zzk(t, j);
                    i2 = i + iZzaf;
                    break;
                case 13:
                    i = i2 * 53;
                    iZzaf = zzaac.zzk(t, j);
                    i2 = i + iZzaf;
                    break;
                case 14:
                    i = i2 * 53;
                    iZzaf = zzxd.zzaf(zzaac.zzl(t, j));
                    i2 = i + iZzaf;
                    break;
                case 15:
                    i = i2 * 53;
                    iZzaf = zzaac.zzk(t, j);
                    i2 = i + iZzaf;
                    break;
                case 16:
                    i = i2 * 53;
                    iZzaf = zzxd.zzaf(zzaac.zzl(t, j));
                    i2 = i + iZzaf;
                    break;
                case 17:
                    Object objZzp2 = zzaac.zzp(t, j);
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
                    iZzaf = zzaac.zzp(t, j).hashCode();
                    i2 = i + iZzaf;
                    break;
                case 50:
                    i = i2 * 53;
                    iZzaf = zzaac.zzp(t, j).hashCode();
                    i2 = i + iZzaf;
                    break;
                case 51:
                    if (zza(t, i4, i3)) {
                        i = i2 * 53;
                        iZzaf = zzxd.zzaf(Double.doubleToLongBits(zzf(t, j)));
                        i2 = i + iZzaf;
                    }
                    break;
                case 52:
                    if (zza(t, i4, i3)) {
                        i = i2 * 53;
                        iZzaf = Float.floatToIntBits(zzg(t, j));
                        i2 = i + iZzaf;
                    }
                    break;
                case 53:
                    if (zza(t, i4, i3)) {
                        i = i2 * 53;
                        iZzaf = zzxd.zzaf(zzi(t, j));
                        i2 = i + iZzaf;
                    }
                    break;
                case 54:
                    if (zza(t, i4, i3)) {
                        i = i2 * 53;
                        iZzaf = zzxd.zzaf(zzi(t, j));
                        i2 = i + iZzaf;
                    }
                    break;
                case 55:
                    if (zza(t, i4, i3)) {
                        i = i2 * 53;
                        iZzaf = zzh(t, j);
                        i2 = i + iZzaf;
                    }
                    break;
                case 56:
                    if (zza(t, i4, i3)) {
                        i = i2 * 53;
                        iZzaf = zzxd.zzaf(zzi(t, j));
                        i2 = i + iZzaf;
                    }
                    break;
                case 57:
                    if (zza(t, i4, i3)) {
                        i = i2 * 53;
                        iZzaf = zzh(t, j);
                        i2 = i + iZzaf;
                    }
                    break;
                case 58:
                    if (zza(t, i4, i3)) {
                        i = i2 * 53;
                        iZzaf = zzxd.zzaz(zzj(t, j));
                        i2 = i + iZzaf;
                    }
                    break;
                case 59:
                    if (zza(t, i4, i3)) {
                        i = i2 * 53;
                        iZzaf = ((String) zzaac.zzp(t, j)).hashCode();
                        i2 = i + iZzaf;
                    }
                    break;
                case 60:
                    if (zza(t, i4, i3)) {
                        i = i2 * 53;
                        iZzaf = zzaac.zzp(t, j).hashCode();
                        i2 = i + iZzaf;
                    }
                    break;
                case 61:
                    if (zza(t, i4, i3)) {
                        i = i2 * 53;
                        iZzaf = zzaac.zzp(t, j).hashCode();
                        i2 = i + iZzaf;
                    }
                    break;
                case 62:
                    if (zza(t, i4, i3)) {
                        i = i2 * 53;
                        iZzaf = zzh(t, j);
                        i2 = i + iZzaf;
                    }
                    break;
                case 63:
                    if (zza(t, i4, i3)) {
                        i = i2 * 53;
                        iZzaf = zzh(t, j);
                        i2 = i + iZzaf;
                    }
                    break;
                case 64:
                    if (zza(t, i4, i3)) {
                        i = i2 * 53;
                        iZzaf = zzh(t, j);
                        i2 = i + iZzaf;
                    }
                    break;
                case 65:
                    if (zza(t, i4, i3)) {
                        i = i2 * 53;
                        iZzaf = zzxd.zzaf(zzi(t, j));
                        i2 = i + iZzaf;
                    }
                    break;
                case 66:
                    if (zza(t, i4, i3)) {
                        i = i2 * 53;
                        iZzaf = zzh(t, j);
                        i2 = i + iZzaf;
                    }
                    break;
                case 67:
                    if (zza(t, i4, i3)) {
                        i = i2 * 53;
                        iZzaf = zzxd.zzaf(zzi(t, j));
                        i2 = i + iZzaf;
                    }
                    break;
                case 68:
                    if (zza(t, i4, i3)) {
                        i = i2 * 53;
                        iZzaf = zzaac.zzp(t, j).hashCode();
                        i2 = i + iZzaf;
                    }
                    break;
            }
        }
        int iHashCode2 = (i2 * 53) + this.zzcoo.zzae(t).hashCode();
        return this.zzcof ? (iHashCode2 * 53) + this.zzcop.zzo(t).hashCode() : iHashCode2;
    }

    @Override // com.google.android.gms.internal.firebase_ml.zzze
    public final void zze(T t, T t2) {
        t2.getClass();
        for (int i = 0; i < this.zzcoa.length; i += 3) {
            int iZzdw = zzdw(i);
            long j = 1048575 & iZzdw;
            int i2 = this.zzcoa[i];
            switch ((iZzdw & 267386880) >>> 20) {
                case 0:
                    if (zza(t2, i)) {
                        zzaac.zza(t, j, zzaac.zzo(t2, j));
                        zzb(t, i);
                    }
                    break;
                case 1:
                    if (zza(t2, i)) {
                        zzaac.zza((Object) t, j, zzaac.zzn(t2, j));
                        zzb(t, i);
                    }
                    break;
                case 2:
                    if (zza(t2, i)) {
                        zzaac.zza((Object) t, j, zzaac.zzl(t2, j));
                        zzb(t, i);
                    }
                    break;
                case 3:
                    if (zza(t2, i)) {
                        zzaac.zza((Object) t, j, zzaac.zzl(t2, j));
                        zzb(t, i);
                    }
                    break;
                case 4:
                    if (zza(t2, i)) {
                        zzaac.zza((Object) t, j, zzaac.zzk(t2, j));
                        zzb(t, i);
                    }
                    break;
                case 5:
                    if (zza(t2, i)) {
                        zzaac.zza((Object) t, j, zzaac.zzl(t2, j));
                        zzb(t, i);
                    }
                    break;
                case 6:
                    if (zza(t2, i)) {
                        zzaac.zza((Object) t, j, zzaac.zzk(t2, j));
                        zzb(t, i);
                    }
                    break;
                case 7:
                    if (zza(t2, i)) {
                        zzaac.zza(t, j, zzaac.zzm(t2, j));
                        zzb(t, i);
                    }
                    break;
                case 8:
                    if (zza(t2, i)) {
                        zzaac.zza(t, j, zzaac.zzp(t2, j));
                        zzb(t, i);
                    }
                    break;
                case 9:
                    zza(t, t2, i);
                    break;
                case 10:
                    if (zza(t2, i)) {
                        zzaac.zza(t, j, zzaac.zzp(t2, j));
                        zzb(t, i);
                    }
                    break;
                case 11:
                    if (zza(t2, i)) {
                        zzaac.zza((Object) t, j, zzaac.zzk(t2, j));
                        zzb(t, i);
                    }
                    break;
                case 12:
                    if (zza(t2, i)) {
                        zzaac.zza((Object) t, j, zzaac.zzk(t2, j));
                        zzb(t, i);
                    }
                    break;
                case 13:
                    if (zza(t2, i)) {
                        zzaac.zza((Object) t, j, zzaac.zzk(t2, j));
                        zzb(t, i);
                    }
                    break;
                case 14:
                    if (zza(t2, i)) {
                        zzaac.zza((Object) t, j, zzaac.zzl(t2, j));
                        zzb(t, i);
                    }
                    break;
                case 15:
                    if (zza(t2, i)) {
                        zzaac.zza((Object) t, j, zzaac.zzk(t2, j));
                        zzb(t, i);
                    }
                    break;
                case 16:
                    if (zza(t2, i)) {
                        zzaac.zza((Object) t, j, zzaac.zzl(t2, j));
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
                    this.zzcon.zza(t, t2, j);
                    break;
                case 50:
                    zzzg.zza(this.zzcoq, t, t2, j);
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
                        zzaac.zza(t, j, zzaac.zzp(t2, j));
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
                        zzaac.zza(t, j, zzaac.zzp(t2, j));
                        zzb(t, i2, i);
                    }
                    break;
                case 68:
                    zzb(t, t2, i);
                    break;
            }
        }
        zzzg.zza(this.zzcoo, t, t2);
        if (this.zzcof) {
            zzzg.zza(this.zzcop, t, t2);
        }
    }

    private final void zza(T t, T t2, int i) {
        long jZzdw = zzdw(i) & 1048575;
        if (zza(t2, i)) {
            Object objZzp = zzaac.zzp(t, jZzdw);
            Object objZzp2 = zzaac.zzp(t2, jZzdw);
            if (objZzp != null && objZzp2 != null) {
                zzaac.zza(t, jZzdw, zzxd.zzc(objZzp, objZzp2));
                zzb(t, i);
            } else if (objZzp2 != null) {
                zzaac.zza(t, jZzdw, objZzp2);
                zzb(t, i);
            }
        }
    }

    private final void zzb(T t, T t2, int i) {
        int iZzdw = zzdw(i);
        int i2 = this.zzcoa[i];
        long j = iZzdw & 1048575;
        if (zza(t2, i2, i)) {
            Object objZzp = zzaac.zzp(t, j);
            Object objZzp2 = zzaac.zzp(t2, j);
            if (objZzp != null && objZzp2 != null) {
                zzaac.zza(t, j, zzxd.zzc(objZzp, objZzp2));
                zzb(t, i2, i);
            } else if (objZzp2 != null) {
                zzaac.zza(t, j, objZzp2);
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
    @Override // com.google.android.gms.internal.firebase_ml.zzze
    public final int zzaa(T t) {
        int i;
        int i2;
        int i3;
        boolean z;
        int iZzd;
        int iZzb;
        int iZzp;
        int i4;
        int iZzv;
        int iZzq;
        int iZzdf;
        int iZzdh;
        int iZzb2;
        int iZzq2;
        int iZzdf2;
        int iZzdh2;
        int i5 = 267386880;
        int i6 = 1048575;
        int i7 = 0;
        if (this.zzcoh) {
            Unsafe unsafe = zzcnz;
            int i8 = 0;
            int i9 = 0;
            while (i8 < this.zzcoa.length) {
                int iZzdw = zzdw(i8);
                int i10 = (iZzdw & i5) >>> 20;
                int i11 = i5;
                int i12 = this.zzcoa[i8];
                long j = iZzdw & 1048575;
                int i13 = (i10 < zzww.DOUBLE_LIST_PACKED.id() || i10 > zzww.SINT64_LIST_PACKED.id()) ? 0 : this.zzcoa[i8 + 2] & 1048575;
                switch (i10) {
                    case 0:
                        if (zza(t, i8)) {
                            iZzb2 = zzwi.zzb(i12, 0.0d);
                            i9 += iZzb2;
                        }
                        break;
                    case 1:
                        if (zza(t, i8)) {
                            iZzb2 = zzwi.zzb(i12, 0.0f);
                            i9 += iZzb2;
                        }
                        break;
                    case 2:
                        if (zza(t, i8)) {
                            iZzb2 = zzwi.zzd(i12, zzaac.zzl(t, j));
                            i9 += iZzb2;
                        }
                        break;
                    case 3:
                        if (zza(t, i8)) {
                            iZzb2 = zzwi.zze(i12, zzaac.zzl(t, j));
                            i9 += iZzb2;
                        }
                        break;
                    case 4:
                        if (zza(t, i8)) {
                            iZzb2 = zzwi.zzl(i12, zzaac.zzk(t, j));
                            i9 += iZzb2;
                        }
                        break;
                    case 5:
                        if (zza(t, i8)) {
                            iZzb2 = zzwi.zzg(i12, 0L);
                            i9 += iZzb2;
                        }
                        break;
                    case 6:
                        if (zza(t, i8)) {
                            iZzb2 = zzwi.zzo(i12, 0);
                            i9 += iZzb2;
                        }
                        break;
                    case 7:
                        if (zza(t, i8)) {
                            iZzb2 = zzwi.zzb(i12, true);
                            i9 += iZzb2;
                        }
                        break;
                    case 8:
                        if (zza(t, i8)) {
                            Object objZzp = zzaac.zzp(t, j);
                            if (objZzp instanceof zzvv) {
                                iZzb2 = zzwi.zzc(i12, (zzvv) objZzp);
                            } else {
                                iZzb2 = zzwi.zzc(i12, (String) objZzp);
                            }
                            i9 += iZzb2;
                        }
                        break;
                    case 9:
                        if (zza(t, i8)) {
                            iZzb2 = zzzg.zzc(i12, zzaac.zzp(t, j), zzdt(i8));
                            i9 += iZzb2;
                        }
                        break;
                    case 10:
                        if (zza(t, i8)) {
                            iZzb2 = zzwi.zzc(i12, (zzvv) zzaac.zzp(t, j));
                            i9 += iZzb2;
                        }
                        break;
                    case 11:
                        if (zza(t, i8)) {
                            iZzb2 = zzwi.zzm(i12, zzaac.zzk(t, j));
                            i9 += iZzb2;
                        }
                        break;
                    case 12:
                        if (zza(t, i8)) {
                            iZzb2 = zzwi.zzq(i12, zzaac.zzk(t, j));
                            i9 += iZzb2;
                        }
                        break;
                    case 13:
                        if (zza(t, i8)) {
                            iZzb2 = zzwi.zzp(i12, 0);
                            i9 += iZzb2;
                        }
                        break;
                    case 14:
                        if (zza(t, i8)) {
                            iZzb2 = zzwi.zzh(i12, 0L);
                            i9 += iZzb2;
                        }
                        break;
                    case 15:
                        if (zza(t, i8)) {
                            iZzb2 = zzwi.zzn(i12, zzaac.zzk(t, j));
                            i9 += iZzb2;
                        }
                        break;
                    case 16:
                        if (zza(t, i8)) {
                            iZzb2 = zzwi.zzf(i12, zzaac.zzl(t, j));
                            i9 += iZzb2;
                        }
                        break;
                    case 17:
                        if (zza(t, i8)) {
                            iZzb2 = zzwi.zzc(i12, (zzyk) zzaac.zzp(t, j), zzdt(i8));
                            i9 += iZzb2;
                        }
                        break;
                    case 18:
                        iZzb2 = zzzg.zzw(i12, zze(t, j), false);
                        i9 += iZzb2;
                        break;
                    case 19:
                        iZzb2 = zzzg.zzv(i12, zze(t, j), false);
                        i9 += iZzb2;
                        break;
                    case 20:
                        iZzb2 = zzzg.zzo(i12, zze(t, j), false);
                        i9 += iZzb2;
                        break;
                    case 21:
                        iZzb2 = zzzg.zzp(i12, zze(t, j), false);
                        i9 += iZzb2;
                        break;
                    case 22:
                        iZzb2 = zzzg.zzs(i12, zze(t, j), false);
                        i9 += iZzb2;
                        break;
                    case 23:
                        iZzb2 = zzzg.zzw(i12, zze(t, j), false);
                        i9 += iZzb2;
                        break;
                    case 24:
                        iZzb2 = zzzg.zzv(i12, zze(t, j), false);
                        i9 += iZzb2;
                        break;
                    case 25:
                        iZzb2 = zzzg.zzx(i12, zze(t, j), false);
                        i9 += iZzb2;
                        break;
                    case 26:
                        iZzb2 = zzzg.zzc(i12, zze(t, j));
                        i9 += iZzb2;
                        break;
                    case 27:
                        iZzb2 = zzzg.zzc(i12, zze(t, j), zzdt(i8));
                        i9 += iZzb2;
                        break;
                    case 28:
                        iZzb2 = zzzg.zzd(i12, zze(t, j));
                        i9 += iZzb2;
                        break;
                    case 29:
                        iZzb2 = zzzg.zzt(i12, zze(t, j), false);
                        i9 += iZzb2;
                        break;
                    case 30:
                        iZzb2 = zzzg.zzr(i12, zze(t, j), false);
                        i9 += iZzb2;
                        break;
                    case 31:
                        iZzb2 = zzzg.zzv(i12, zze(t, j), false);
                        i9 += iZzb2;
                        break;
                    case 32:
                        iZzb2 = zzzg.zzw(i12, zze(t, j), false);
                        i9 += iZzb2;
                        break;
                    case 33:
                        iZzb2 = zzzg.zzu(i12, zze(t, j), false);
                        i9 += iZzb2;
                        break;
                    case 34:
                        iZzb2 = zzzg.zzq(i12, zze(t, j), false);
                        i9 += iZzb2;
                        break;
                    case 35:
                        iZzq2 = zzzg.zzq((List) unsafe.getObject(t, j));
                        if (iZzq2 > 0) {
                            if (this.zzcoi) {
                                unsafe.putInt(t, i13, iZzq2);
                            }
                            iZzdf2 = zzwi.zzdf(i12);
                            iZzdh2 = zzwi.zzdh(iZzq2);
                            iZzb2 = iZzdf2 + iZzdh2 + iZzq2;
                            i9 += iZzb2;
                        }
                        break;
                    case 36:
                        iZzq2 = zzzg.zzp((List) unsafe.getObject(t, j));
                        if (iZzq2 > 0) {
                            if (this.zzcoi) {
                                unsafe.putInt(t, i13, iZzq2);
                            }
                            iZzdf2 = zzwi.zzdf(i12);
                            iZzdh2 = zzwi.zzdh(iZzq2);
                            iZzb2 = iZzdf2 + iZzdh2 + iZzq2;
                            i9 += iZzb2;
                        }
                        break;
                    case 37:
                        iZzq2 = zzzg.zzi((List) unsafe.getObject(t, j));
                        if (iZzq2 > 0) {
                            if (this.zzcoi) {
                                unsafe.putInt(t, i13, iZzq2);
                            }
                            iZzdf2 = zzwi.zzdf(i12);
                            iZzdh2 = zzwi.zzdh(iZzq2);
                            iZzb2 = iZzdf2 + iZzdh2 + iZzq2;
                            i9 += iZzb2;
                        }
                        break;
                    case 38:
                        iZzq2 = zzzg.zzj((List) unsafe.getObject(t, j));
                        if (iZzq2 > 0) {
                            if (this.zzcoi) {
                                unsafe.putInt(t, i13, iZzq2);
                            }
                            iZzdf2 = zzwi.zzdf(i12);
                            iZzdh2 = zzwi.zzdh(iZzq2);
                            iZzb2 = iZzdf2 + iZzdh2 + iZzq2;
                            i9 += iZzb2;
                        }
                        break;
                    case 39:
                        iZzq2 = zzzg.zzm((List<Integer>) unsafe.getObject(t, j));
                        if (iZzq2 > 0) {
                            if (this.zzcoi) {
                                unsafe.putInt(t, i13, iZzq2);
                            }
                            iZzdf2 = zzwi.zzdf(i12);
                            iZzdh2 = zzwi.zzdh(iZzq2);
                            iZzb2 = iZzdf2 + iZzdh2 + iZzq2;
                            i9 += iZzb2;
                        }
                        break;
                    case 40:
                        iZzq2 = zzzg.zzq((List) unsafe.getObject(t, j));
                        if (iZzq2 > 0) {
                            if (this.zzcoi) {
                                unsafe.putInt(t, i13, iZzq2);
                            }
                            iZzdf2 = zzwi.zzdf(i12);
                            iZzdh2 = zzwi.zzdh(iZzq2);
                            iZzb2 = iZzdf2 + iZzdh2 + iZzq2;
                            i9 += iZzb2;
                        }
                        break;
                    case 41:
                        iZzq2 = zzzg.zzp((List) unsafe.getObject(t, j));
                        if (iZzq2 > 0) {
                            if (this.zzcoi) {
                                unsafe.putInt(t, i13, iZzq2);
                            }
                            iZzdf2 = zzwi.zzdf(i12);
                            iZzdh2 = zzwi.zzdh(iZzq2);
                            iZzb2 = iZzdf2 + iZzdh2 + iZzq2;
                            i9 += iZzb2;
                        }
                        break;
                    case 42:
                        iZzq2 = zzzg.zzr((List) unsafe.getObject(t, j));
                        if (iZzq2 > 0) {
                            if (this.zzcoi) {
                                unsafe.putInt(t, i13, iZzq2);
                            }
                            iZzdf2 = zzwi.zzdf(i12);
                            iZzdh2 = zzwi.zzdh(iZzq2);
                            iZzb2 = iZzdf2 + iZzdh2 + iZzq2;
                            i9 += iZzb2;
                        }
                        break;
                    case 43:
                        iZzq2 = zzzg.zzn((List) unsafe.getObject(t, j));
                        if (iZzq2 > 0) {
                            if (this.zzcoi) {
                                unsafe.putInt(t, i13, iZzq2);
                            }
                            iZzdf2 = zzwi.zzdf(i12);
                            iZzdh2 = zzwi.zzdh(iZzq2);
                            iZzb2 = iZzdf2 + iZzdh2 + iZzq2;
                            i9 += iZzb2;
                        }
                        break;
                    case 44:
                        iZzq2 = zzzg.zzl((List) unsafe.getObject(t, j));
                        if (iZzq2 > 0) {
                            if (this.zzcoi) {
                                unsafe.putInt(t, i13, iZzq2);
                            }
                            iZzdf2 = zzwi.zzdf(i12);
                            iZzdh2 = zzwi.zzdh(iZzq2);
                            iZzb2 = iZzdf2 + iZzdh2 + iZzq2;
                            i9 += iZzb2;
                        }
                        break;
                    case 45:
                        iZzq2 = zzzg.zzp((List) unsafe.getObject(t, j));
                        if (iZzq2 > 0) {
                            if (this.zzcoi) {
                                unsafe.putInt(t, i13, iZzq2);
                            }
                            iZzdf2 = zzwi.zzdf(i12);
                            iZzdh2 = zzwi.zzdh(iZzq2);
                            iZzb2 = iZzdf2 + iZzdh2 + iZzq2;
                            i9 += iZzb2;
                        }
                        break;
                    case 46:
                        iZzq2 = zzzg.zzq((List) unsafe.getObject(t, j));
                        if (iZzq2 > 0) {
                            if (this.zzcoi) {
                                unsafe.putInt(t, i13, iZzq2);
                            }
                            iZzdf2 = zzwi.zzdf(i12);
                            iZzdh2 = zzwi.zzdh(iZzq2);
                            iZzb2 = iZzdf2 + iZzdh2 + iZzq2;
                            i9 += iZzb2;
                        }
                        break;
                    case 47:
                        iZzq2 = zzzg.zzo((List) unsafe.getObject(t, j));
                        if (iZzq2 > 0) {
                            if (this.zzcoi) {
                                unsafe.putInt(t, i13, iZzq2);
                            }
                            iZzdf2 = zzwi.zzdf(i12);
                            iZzdh2 = zzwi.zzdh(iZzq2);
                            iZzb2 = iZzdf2 + iZzdh2 + iZzq2;
                            i9 += iZzb2;
                        }
                        break;
                    case 48:
                        iZzq2 = zzzg.zzk((List) unsafe.getObject(t, j));
                        if (iZzq2 > 0) {
                            if (this.zzcoi) {
                                unsafe.putInt(t, i13, iZzq2);
                            }
                            iZzdf2 = zzwi.zzdf(i12);
                            iZzdh2 = zzwi.zzdh(iZzq2);
                            iZzb2 = iZzdf2 + iZzdh2 + iZzq2;
                            i9 += iZzb2;
                        }
                        break;
                    case 49:
                        iZzb2 = zzzg.zzd(i12, zze(t, j), zzdt(i8));
                        i9 += iZzb2;
                        break;
                    case 50:
                        iZzb2 = this.zzcoq.zzd(i12, zzaac.zzp(t, j), zzdu(i8));
                        i9 += iZzb2;
                        break;
                    case 51:
                        if (zza(t, i12, i8)) {
                            iZzb2 = zzwi.zzb(i12, 0.0d);
                            i9 += iZzb2;
                        }
                        break;
                    case 52:
                        if (zza(t, i12, i8)) {
                            iZzb2 = zzwi.zzb(i12, 0.0f);
                            i9 += iZzb2;
                        }
                        break;
                    case 53:
                        if (zza(t, i12, i8)) {
                            iZzb2 = zzwi.zzd(i12, zzi(t, j));
                            i9 += iZzb2;
                        }
                        break;
                    case 54:
                        if (zza(t, i12, i8)) {
                            iZzb2 = zzwi.zze(i12, zzi(t, j));
                            i9 += iZzb2;
                        }
                        break;
                    case 55:
                        if (zza(t, i12, i8)) {
                            iZzb2 = zzwi.zzl(i12, zzh(t, j));
                            i9 += iZzb2;
                        }
                        break;
                    case 56:
                        if (zza(t, i12, i8)) {
                            iZzb2 = zzwi.zzg(i12, 0L);
                            i9 += iZzb2;
                        }
                        break;
                    case 57:
                        if (zza(t, i12, i8)) {
                            iZzb2 = zzwi.zzo(i12, 0);
                            i9 += iZzb2;
                        }
                        break;
                    case 58:
                        if (zza(t, i12, i8)) {
                            iZzb2 = zzwi.zzb(i12, true);
                            i9 += iZzb2;
                        }
                        break;
                    case 59:
                        if (zza(t, i12, i8)) {
                            Object objZzp2 = zzaac.zzp(t, j);
                            if (objZzp2 instanceof zzvv) {
                                iZzb2 = zzwi.zzc(i12, (zzvv) objZzp2);
                            } else {
                                iZzb2 = zzwi.zzc(i12, (String) objZzp2);
                            }
                            i9 += iZzb2;
                        }
                        break;
                    case 60:
                        if (zza(t, i12, i8)) {
                            iZzb2 = zzzg.zzc(i12, zzaac.zzp(t, j), zzdt(i8));
                            i9 += iZzb2;
                        }
                        break;
                    case 61:
                        if (zza(t, i12, i8)) {
                            iZzb2 = zzwi.zzc(i12, (zzvv) zzaac.zzp(t, j));
                            i9 += iZzb2;
                        }
                        break;
                    case 62:
                        if (zza(t, i12, i8)) {
                            iZzb2 = zzwi.zzm(i12, zzh(t, j));
                            i9 += iZzb2;
                        }
                        break;
                    case 63:
                        if (zza(t, i12, i8)) {
                            iZzb2 = zzwi.zzq(i12, zzh(t, j));
                            i9 += iZzb2;
                        }
                        break;
                    case 64:
                        if (zza(t, i12, i8)) {
                            iZzb2 = zzwi.zzp(i12, 0);
                            i9 += iZzb2;
                        }
                        break;
                    case 65:
                        if (zza(t, i12, i8)) {
                            iZzb2 = zzwi.zzh(i12, 0L);
                            i9 += iZzb2;
                        }
                        break;
                    case 66:
                        if (zza(t, i12, i8)) {
                            iZzb2 = zzwi.zzn(i12, zzh(t, j));
                            i9 += iZzb2;
                        }
                        break;
                    case 67:
                        if (zza(t, i12, i8)) {
                            iZzb2 = zzwi.zzf(i12, zzi(t, j));
                            i9 += iZzb2;
                        }
                        break;
                    case 68:
                        if (zza(t, i12, i8)) {
                            iZzb2 = zzwi.zzc(i12, (zzyk) zzaac.zzp(t, j), zzdt(i8));
                            i9 += iZzb2;
                        }
                        break;
                }
                i8 += 3;
                i5 = i11;
            }
            return i9 + zza(this.zzcoo, t);
        }
        Unsafe unsafe2 = zzcnz;
        int i14 = 1048575;
        int i15 = 0;
        int iZzb3 = 0;
        int i16 = 0;
        while (i15 < this.zzcoa.length) {
            int iZzdw2 = zzdw(i15);
            int[] iArr = this.zzcoa;
            int i17 = iArr[i15];
            int i18 = i6;
            int i19 = (iZzdw2 & 267386880) >>> 20;
            if (i19 <= 17) {
                i = iArr[i15 + 2];
                int i20 = i & i18;
                i2 = 1 << (i >>> 20);
                if (i20 != i14) {
                    i16 = unsafe2.getInt(t, i20);
                    i14 = i20;
                }
            } else {
                i = (!this.zzcoi || i19 < zzww.DOUBLE_LIST_PACKED.id() || i19 > zzww.SINT64_LIST_PACKED.id()) ? 0 : this.zzcoa[i15 + 2] & i18;
                i2 = 0;
            }
            long j2 = iZzdw2 & i18;
            switch (i19) {
                case 0:
                    i3 = 0;
                    z = false;
                    if ((i16 & i2) != 0) {
                        iZzb3 += zzwi.zzb(i17, 0.0d);
                    }
                    break;
                case 1:
                    i3 = 0;
                    if ((i16 & i2) != 0) {
                        z = false;
                        iZzb3 += zzwi.zzb(i17, 0.0f);
                    } else {
                        z = false;
                    }
                    break;
                case 2:
                    i3 = 0;
                    if ((i16 & i2) != 0) {
                        iZzd = zzwi.zzd(i17, unsafe2.getLong(t, j2));
                        iZzb3 += iZzd;
                    }
                    z = false;
                    break;
                case 3:
                    i3 = 0;
                    if ((i16 & i2) != 0) {
                        iZzd = zzwi.zze(i17, unsafe2.getLong(t, j2));
                        iZzb3 += iZzd;
                    }
                    z = false;
                    break;
                case 4:
                    i3 = 0;
                    if ((i16 & i2) != 0) {
                        iZzd = zzwi.zzl(i17, unsafe2.getInt(t, j2));
                        iZzb3 += iZzd;
                    }
                    z = false;
                    break;
                case 5:
                    i3 = 0;
                    if ((i16 & i2) != 0) {
                        iZzd = zzwi.zzg(i17, 0L);
                        iZzb3 += iZzd;
                    }
                    z = false;
                    break;
                case 6:
                    if ((i16 & i2) != 0) {
                        i3 = 0;
                        iZzd = zzwi.zzo(i17, 0);
                        iZzb3 += iZzd;
                    } else {
                        i3 = 0;
                    }
                    z = false;
                    break;
                case 7:
                    if ((i16 & i2) != 0) {
                        iZzb = zzwi.zzb(i17, true);
                        iZzb3 += iZzb;
                    }
                    i3 = 0;
                    z = false;
                    break;
                case 8:
                    if ((i16 & i2) != 0) {
                        Object object = unsafe2.getObject(t, j2);
                        if (object instanceof zzvv) {
                            iZzb = zzwi.zzc(i17, (zzvv) object);
                        } else {
                            iZzb = zzwi.zzc(i17, (String) object);
                        }
                        iZzb3 += iZzb;
                    }
                    i3 = 0;
                    z = false;
                    break;
                case 9:
                    if ((i16 & i2) != 0) {
                        iZzb = zzzg.zzc(i17, unsafe2.getObject(t, j2), zzdt(i15));
                        iZzb3 += iZzb;
                    }
                    i3 = 0;
                    z = false;
                    break;
                case 10:
                    if ((i16 & i2) != 0) {
                        iZzb = zzwi.zzc(i17, (zzvv) unsafe2.getObject(t, j2));
                        iZzb3 += iZzb;
                    }
                    i3 = 0;
                    z = false;
                    break;
                case 11:
                    if ((i16 & i2) != 0) {
                        iZzb = zzwi.zzm(i17, unsafe2.getInt(t, j2));
                        iZzb3 += iZzb;
                    }
                    i3 = 0;
                    z = false;
                    break;
                case 12:
                    if ((i16 & i2) != 0) {
                        iZzb = zzwi.zzq(i17, unsafe2.getInt(t, j2));
                        iZzb3 += iZzb;
                    }
                    i3 = 0;
                    z = false;
                    break;
                case 13:
                    if ((i16 & i2) != 0) {
                        iZzp = zzwi.zzp(i17, 0);
                        iZzb3 += iZzp;
                    }
                    i3 = 0;
                    z = false;
                    break;
                case 14:
                    if ((i16 & i2) != 0) {
                        iZzb = zzwi.zzh(i17, 0L);
                        iZzb3 += iZzb;
                    }
                    i3 = 0;
                    z = false;
                    break;
                case 15:
                    if ((i16 & i2) != 0) {
                        iZzb = zzwi.zzn(i17, unsafe2.getInt(t, j2));
                        iZzb3 += iZzb;
                    }
                    i3 = 0;
                    z = false;
                    break;
                case 16:
                    if ((i16 & i2) != 0) {
                        iZzb = zzwi.zzf(i17, unsafe2.getLong(t, j2));
                        iZzb3 += iZzb;
                    }
                    i3 = 0;
                    z = false;
                    break;
                case 17:
                    if ((i16 & i2) != 0) {
                        iZzb = zzwi.zzc(i17, (zzyk) unsafe2.getObject(t, j2), zzdt(i15));
                        iZzb3 += iZzb;
                    }
                    i3 = 0;
                    z = false;
                    break;
                case 18:
                    iZzb = zzzg.zzw(i17, (List) unsafe2.getObject(t, j2), false);
                    iZzb3 += iZzb;
                    i3 = 0;
                    z = false;
                    break;
                case 19:
                    i4 = 0;
                    iZzv = zzzg.zzv(i17, (List) unsafe2.getObject(t, j2), false);
                    iZzb3 += iZzv;
                    i3 = i4;
                    z = false;
                    break;
                case 20:
                    i4 = 0;
                    iZzv = zzzg.zzo(i17, (List) unsafe2.getObject(t, j2), false);
                    iZzb3 += iZzv;
                    i3 = i4;
                    z = false;
                    break;
                case 21:
                    i4 = 0;
                    iZzv = zzzg.zzp(i17, (List) unsafe2.getObject(t, j2), false);
                    iZzb3 += iZzv;
                    i3 = i4;
                    z = false;
                    break;
                case 22:
                    i4 = 0;
                    iZzv = zzzg.zzs(i17, (List) unsafe2.getObject(t, j2), false);
                    iZzb3 += iZzv;
                    i3 = i4;
                    z = false;
                    break;
                case 23:
                    i4 = 0;
                    iZzv = zzzg.zzw(i17, (List) unsafe2.getObject(t, j2), false);
                    iZzb3 += iZzv;
                    i3 = i4;
                    z = false;
                    break;
                case 24:
                    i4 = 0;
                    iZzv = zzzg.zzv(i17, (List) unsafe2.getObject(t, j2), false);
                    iZzb3 += iZzv;
                    i3 = i4;
                    z = false;
                    break;
                case 25:
                    i4 = 0;
                    iZzv = zzzg.zzx(i17, (List) unsafe2.getObject(t, j2), false);
                    iZzb3 += iZzv;
                    i3 = i4;
                    z = false;
                    break;
                case 26:
                    iZzb = zzzg.zzc(i17, (List) unsafe2.getObject(t, j2));
                    iZzb3 += iZzb;
                    i3 = 0;
                    z = false;
                    break;
                case 27:
                    iZzb = zzzg.zzc(i17, (List<?>) unsafe2.getObject(t, j2), zzdt(i15));
                    iZzb3 += iZzb;
                    i3 = 0;
                    z = false;
                    break;
                case 28:
                    iZzb = zzzg.zzd(i17, (List) unsafe2.getObject(t, j2));
                    iZzb3 += iZzb;
                    i3 = 0;
                    z = false;
                    break;
                case 29:
                    iZzb = zzzg.zzt(i17, (List) unsafe2.getObject(t, j2), false);
                    iZzb3 += iZzb;
                    i3 = 0;
                    z = false;
                    break;
                case 30:
                    i4 = 0;
                    iZzv = zzzg.zzr(i17, (List) unsafe2.getObject(t, j2), false);
                    iZzb3 += iZzv;
                    i3 = i4;
                    z = false;
                    break;
                case 31:
                    i4 = 0;
                    iZzv = zzzg.zzv(i17, (List) unsafe2.getObject(t, j2), false);
                    iZzb3 += iZzv;
                    i3 = i4;
                    z = false;
                    break;
                case 32:
                    i4 = 0;
                    iZzv = zzzg.zzw(i17, (List) unsafe2.getObject(t, j2), false);
                    iZzb3 += iZzv;
                    i3 = i4;
                    z = false;
                    break;
                case 33:
                    i4 = 0;
                    iZzv = zzzg.zzu(i17, (List) unsafe2.getObject(t, j2), false);
                    iZzb3 += iZzv;
                    i3 = i4;
                    z = false;
                    break;
                case 34:
                    i4 = 0;
                    iZzv = zzzg.zzq(i17, (List) unsafe2.getObject(t, j2), false);
                    iZzb3 += iZzv;
                    i3 = i4;
                    z = false;
                    break;
                case 35:
                    iZzq = zzzg.zzq((List) unsafe2.getObject(t, j2));
                    if (iZzq > 0) {
                        if (this.zzcoi) {
                            unsafe2.putInt(t, i, iZzq);
                        }
                        iZzdf = zzwi.zzdf(i17);
                        iZzdh = zzwi.zzdh(iZzq);
                        iZzb = iZzdf + iZzdh + iZzq;
                        iZzb3 += iZzb;
                    }
                    i3 = 0;
                    z = false;
                    break;
                case 36:
                    iZzq = zzzg.zzp((List) unsafe2.getObject(t, j2));
                    if (iZzq > 0) {
                        if (this.zzcoi) {
                            unsafe2.putInt(t, i, iZzq);
                        }
                        iZzdf = zzwi.zzdf(i17);
                        iZzdh = zzwi.zzdh(iZzq);
                        iZzb = iZzdf + iZzdh + iZzq;
                        iZzb3 += iZzb;
                    }
                    i3 = 0;
                    z = false;
                    break;
                case 37:
                    iZzq = zzzg.zzi((List) unsafe2.getObject(t, j2));
                    if (iZzq > 0) {
                        if (this.zzcoi) {
                            unsafe2.putInt(t, i, iZzq);
                        }
                        iZzdf = zzwi.zzdf(i17);
                        iZzdh = zzwi.zzdh(iZzq);
                        iZzb = iZzdf + iZzdh + iZzq;
                        iZzb3 += iZzb;
                    }
                    i3 = 0;
                    z = false;
                    break;
                case 38:
                    iZzq = zzzg.zzj((List) unsafe2.getObject(t, j2));
                    if (iZzq > 0) {
                        if (this.zzcoi) {
                            unsafe2.putInt(t, i, iZzq);
                        }
                        iZzdf = zzwi.zzdf(i17);
                        iZzdh = zzwi.zzdh(iZzq);
                        iZzb = iZzdf + iZzdh + iZzq;
                        iZzb3 += iZzb;
                    }
                    i3 = 0;
                    z = false;
                    break;
                case 39:
                    iZzq = zzzg.zzm((List<Integer>) unsafe2.getObject(t, j2));
                    if (iZzq > 0) {
                        if (this.zzcoi) {
                            unsafe2.putInt(t, i, iZzq);
                        }
                        iZzdf = zzwi.zzdf(i17);
                        iZzdh = zzwi.zzdh(iZzq);
                        iZzb = iZzdf + iZzdh + iZzq;
                        iZzb3 += iZzb;
                    }
                    i3 = 0;
                    z = false;
                    break;
                case 40:
                    iZzq = zzzg.zzq((List) unsafe2.getObject(t, j2));
                    if (iZzq > 0) {
                        if (this.zzcoi) {
                            unsafe2.putInt(t, i, iZzq);
                        }
                        iZzdf = zzwi.zzdf(i17);
                        iZzdh = zzwi.zzdh(iZzq);
                        iZzb = iZzdf + iZzdh + iZzq;
                        iZzb3 += iZzb;
                    }
                    i3 = 0;
                    z = false;
                    break;
                case 41:
                    iZzq = zzzg.zzp((List) unsafe2.getObject(t, j2));
                    if (iZzq > 0) {
                        if (this.zzcoi) {
                            unsafe2.putInt(t, i, iZzq);
                        }
                        iZzdf = zzwi.zzdf(i17);
                        iZzdh = zzwi.zzdh(iZzq);
                        iZzb = iZzdf + iZzdh + iZzq;
                        iZzb3 += iZzb;
                    }
                    i3 = 0;
                    z = false;
                    break;
                case 42:
                    iZzq = zzzg.zzr((List) unsafe2.getObject(t, j2));
                    if (iZzq > 0) {
                        if (this.zzcoi) {
                            unsafe2.putInt(t, i, iZzq);
                        }
                        iZzdf = zzwi.zzdf(i17);
                        iZzdh = zzwi.zzdh(iZzq);
                        iZzb = iZzdf + iZzdh + iZzq;
                        iZzb3 += iZzb;
                    }
                    i3 = 0;
                    z = false;
                    break;
                case 43:
                    iZzq = zzzg.zzn((List) unsafe2.getObject(t, j2));
                    if (iZzq > 0) {
                        if (this.zzcoi) {
                            unsafe2.putInt(t, i, iZzq);
                        }
                        iZzdf = zzwi.zzdf(i17);
                        iZzdh = zzwi.zzdh(iZzq);
                        iZzb = iZzdf + iZzdh + iZzq;
                        iZzb3 += iZzb;
                    }
                    i3 = 0;
                    z = false;
                    break;
                case 44:
                    iZzq = zzzg.zzl((List) unsafe2.getObject(t, j2));
                    if (iZzq > 0) {
                        if (this.zzcoi) {
                            unsafe2.putInt(t, i, iZzq);
                        }
                        iZzdf = zzwi.zzdf(i17);
                        iZzdh = zzwi.zzdh(iZzq);
                        iZzb = iZzdf + iZzdh + iZzq;
                        iZzb3 += iZzb;
                    }
                    i3 = 0;
                    z = false;
                    break;
                case 45:
                    iZzq = zzzg.zzp((List) unsafe2.getObject(t, j2));
                    if (iZzq > 0) {
                        if (this.zzcoi) {
                            unsafe2.putInt(t, i, iZzq);
                        }
                        iZzdf = zzwi.zzdf(i17);
                        iZzdh = zzwi.zzdh(iZzq);
                        iZzb = iZzdf + iZzdh + iZzq;
                        iZzb3 += iZzb;
                    }
                    i3 = 0;
                    z = false;
                    break;
                case 46:
                    iZzq = zzzg.zzq((List) unsafe2.getObject(t, j2));
                    if (iZzq > 0) {
                        if (this.zzcoi) {
                            unsafe2.putInt(t, i, iZzq);
                        }
                        iZzdf = zzwi.zzdf(i17);
                        iZzdh = zzwi.zzdh(iZzq);
                        iZzb = iZzdf + iZzdh + iZzq;
                        iZzb3 += iZzb;
                    }
                    i3 = 0;
                    z = false;
                    break;
                case 47:
                    iZzq = zzzg.zzo((List) unsafe2.getObject(t, j2));
                    if (iZzq > 0) {
                        if (this.zzcoi) {
                            unsafe2.putInt(t, i, iZzq);
                        }
                        iZzdf = zzwi.zzdf(i17);
                        iZzdh = zzwi.zzdh(iZzq);
                        iZzb = iZzdf + iZzdh + iZzq;
                        iZzb3 += iZzb;
                    }
                    i3 = 0;
                    z = false;
                    break;
                case 48:
                    iZzq = zzzg.zzk((List) unsafe2.getObject(t, j2));
                    if (iZzq > 0) {
                        if (this.zzcoi) {
                            unsafe2.putInt(t, i, iZzq);
                        }
                        iZzdf = zzwi.zzdf(i17);
                        iZzdh = zzwi.zzdh(iZzq);
                        iZzb = iZzdf + iZzdh + iZzq;
                        iZzb3 += iZzb;
                    }
                    i3 = 0;
                    z = false;
                    break;
                case 49:
                    iZzb = zzzg.zzd(i17, (List) unsafe2.getObject(t, j2), zzdt(i15));
                    iZzb3 += iZzb;
                    i3 = 0;
                    z = false;
                    break;
                case 50:
                    iZzb = this.zzcoq.zzd(i17, unsafe2.getObject(t, j2), zzdu(i15));
                    iZzb3 += iZzb;
                    i3 = 0;
                    z = false;
                    break;
                case 51:
                    if (zza(t, i17, i15)) {
                        iZzb = zzwi.zzb(i17, 0.0d);
                        iZzb3 += iZzb;
                    }
                    i3 = 0;
                    z = false;
                    break;
                case 52:
                    if (zza(t, i17, i15)) {
                        iZzp = zzwi.zzb(i17, 0.0f);
                        iZzb3 += iZzp;
                    }
                    i3 = 0;
                    z = false;
                    break;
                case 53:
                    if (zza(t, i17, i15)) {
                        iZzb = zzwi.zzd(i17, zzi(t, j2));
                        iZzb3 += iZzb;
                    }
                    i3 = 0;
                    z = false;
                    break;
                case 54:
                    if (zza(t, i17, i15)) {
                        iZzb = zzwi.zze(i17, zzi(t, j2));
                        iZzb3 += iZzb;
                    }
                    i3 = 0;
                    z = false;
                    break;
                case 55:
                    if (zza(t, i17, i15)) {
                        iZzb = zzwi.zzl(i17, zzh(t, j2));
                        iZzb3 += iZzb;
                    }
                    i3 = 0;
                    z = false;
                    break;
                case 56:
                    if (zza(t, i17, i15)) {
                        iZzb = zzwi.zzg(i17, 0L);
                        iZzb3 += iZzb;
                    }
                    i3 = 0;
                    z = false;
                    break;
                case 57:
                    if (zza(t, i17, i15)) {
                        iZzp = zzwi.zzo(i17, 0);
                        iZzb3 += iZzp;
                    }
                    i3 = 0;
                    z = false;
                    break;
                case 58:
                    if (zza(t, i17, i15)) {
                        iZzb = zzwi.zzb(i17, true);
                        iZzb3 += iZzb;
                    }
                    i3 = 0;
                    z = false;
                    break;
                case 59:
                    if (zza(t, i17, i15)) {
                        Object object2 = unsafe2.getObject(t, j2);
                        if (object2 instanceof zzvv) {
                            iZzb = zzwi.zzc(i17, (zzvv) object2);
                        } else {
                            iZzb = zzwi.zzc(i17, (String) object2);
                        }
                        iZzb3 += iZzb;
                    }
                    i3 = 0;
                    z = false;
                    break;
                case 60:
                    if (zza(t, i17, i15)) {
                        iZzb = zzzg.zzc(i17, unsafe2.getObject(t, j2), zzdt(i15));
                        iZzb3 += iZzb;
                    }
                    i3 = 0;
                    z = false;
                    break;
                case 61:
                    if (zza(t, i17, i15)) {
                        iZzb = zzwi.zzc(i17, (zzvv) unsafe2.getObject(t, j2));
                        iZzb3 += iZzb;
                    }
                    i3 = 0;
                    z = false;
                    break;
                case 62:
                    if (zza(t, i17, i15)) {
                        iZzb = zzwi.zzm(i17, zzh(t, j2));
                        iZzb3 += iZzb;
                    }
                    i3 = 0;
                    z = false;
                    break;
                case 63:
                    if (zza(t, i17, i15)) {
                        iZzb = zzwi.zzq(i17, zzh(t, j2));
                        iZzb3 += iZzb;
                    }
                    i3 = 0;
                    z = false;
                    break;
                case 64:
                    if (zza(t, i17, i15)) {
                        iZzp = zzwi.zzp(i17, 0);
                        iZzb3 += iZzp;
                    }
                    i3 = 0;
                    z = false;
                    break;
                case 65:
                    if (zza(t, i17, i15)) {
                        iZzb = zzwi.zzh(i17, 0L);
                        iZzb3 += iZzb;
                    }
                    i3 = 0;
                    z = false;
                    break;
                case 66:
                    if (zza(t, i17, i15)) {
                        iZzb = zzwi.zzn(i17, zzh(t, j2));
                        iZzb3 += iZzb;
                    }
                    i3 = 0;
                    z = false;
                    break;
                case 67:
                    if (zza(t, i17, i15)) {
                        iZzb = zzwi.zzf(i17, zzi(t, j2));
                        iZzb3 += iZzb;
                    }
                    i3 = 0;
                    z = false;
                    break;
                case 68:
                    if (zza(t, i17, i15)) {
                        iZzb = zzwi.zzc(i17, (zzyk) unsafe2.getObject(t, j2), zzdt(i15));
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
        int iZzb4 = i7;
        int iZza = iZzb3 + zza(this.zzcoo, t);
        if (!this.zzcof) {
            return iZza;
        }
        zzwr<T> zzwrVarZzo = this.zzcop.zzo(t);
        for (int i21 = iZzb4; i21 < zzwrVarZzo.zzcil.zzwq(); i21++) {
            Map.Entry entryZzec = zzwrVarZzo.zzcil.zzec(i21);
            iZzb4 += zzwr.zzb((zzwt<?>) entryZzec.getKey(), entryZzec.getValue());
        }
        for (Map.Entry entry : zzwrVarZzo.zzcil.zzwr()) {
            iZzb4 += zzwr.zzb((zzwt<?>) entry.getKey(), entry.getValue());
        }
        return iZza + iZzb4;
    }

    private static <UT, UB> int zza(zzzw<UT, UB> zzzwVar, T t) {
        return zzzwVar.zzaa(zzzwVar.zzae(t));
    }

    private static List<?> zze(Object obj, long j) {
        return (List) zzaac.zzp(obj, j);
    }

    /* JADX WARN: Code duplicated, block: B:178:0x054a  */
    /* JADX WARN: Code duplicated, block: B:9:0x0032  */
    @Override // com.google.android.gms.internal.firebase_ml.zzze
    public final void zza(T t, zzaat zzaatVar) throws IOException {
        Iterator it;
        Map.Entry<?, ?> entry;
        Iterator itDescendingIterator;
        Map.Entry<?, ?> entry2;
        if (zzaatVar.zzub() == zzwz.zzg.zzcmf) {
            zza(this.zzcoo, t, zzaatVar);
            if (this.zzcof) {
                zzwr<T> zzwrVarZzo = this.zzcop.zzo(t);
                if (zzwrVarZzo.zzcil.isEmpty()) {
                    itDescendingIterator = null;
                    entry2 = null;
                } else {
                    itDescendingIterator = zzwrVarZzo.descendingIterator();
                    entry2 = (Map.Entry) itDescendingIterator.next();
                }
            } else {
                itDescendingIterator = null;
                entry2 = null;
            }
            for (int length = this.zzcoa.length - 3; length >= 0; length -= 3) {
                int iZzdw = zzdw(length);
                int i = this.zzcoa[length];
                while (entry2 != null && this.zzcop.zza(entry2) > i) {
                    this.zzcop.zza(zzaatVar, entry2);
                    entry2 = itDescendingIterator.hasNext() ? (Map.Entry) itDescendingIterator.next() : null;
                }
                switch ((iZzdw & 267386880) >>> 20) {
                    case 0:
                        if (zza(t, length)) {
                            zzaatVar.zza(i, zzaac.zzo(t, iZzdw & 1048575));
                        }
                        break;
                    case 1:
                        if (zza(t, length)) {
                            zzaatVar.zza(i, zzaac.zzn(t, iZzdw & 1048575));
                        }
                        break;
                    case 2:
                        if (zza(t, length)) {
                            zzaatVar.zzi(i, zzaac.zzl(t, iZzdw & 1048575));
                        }
                        break;
                    case 3:
                        if (zza(t, length)) {
                            zzaatVar.zza(i, zzaac.zzl(t, iZzdw & 1048575));
                        }
                        break;
                    case 4:
                        if (zza(t, length)) {
                            zzaatVar.zzh(i, zzaac.zzk(t, iZzdw & 1048575));
                        }
                        break;
                    case 5:
                        if (zza(t, length)) {
                            zzaatVar.zzc(i, zzaac.zzl(t, iZzdw & 1048575));
                        }
                        break;
                    case 6:
                        if (zza(t, length)) {
                            zzaatVar.zzk(i, zzaac.zzk(t, iZzdw & 1048575));
                        }
                        break;
                    case 7:
                        if (zza(t, length)) {
                            zzaatVar.zza(i, zzaac.zzm(t, iZzdw & 1048575));
                        }
                        break;
                    case 8:
                        if (zza(t, length)) {
                            zza(i, zzaac.zzp(t, iZzdw & 1048575), zzaatVar);
                        }
                        break;
                    case 9:
                        if (zza(t, length)) {
                            zzaatVar.zza(i, zzaac.zzp(t, iZzdw & 1048575), zzdt(length));
                        }
                        break;
                    case 10:
                        if (zza(t, length)) {
                            zzaatVar.zza(i, (zzvv) zzaac.zzp(t, iZzdw & 1048575));
                        }
                        break;
                    case 11:
                        if (zza(t, length)) {
                            zzaatVar.zzi(i, zzaac.zzk(t, iZzdw & 1048575));
                        }
                        break;
                    case 12:
                        if (zza(t, length)) {
                            zzaatVar.zzs(i, zzaac.zzk(t, iZzdw & 1048575));
                        }
                        break;
                    case 13:
                        if (zza(t, length)) {
                            zzaatVar.zzr(i, zzaac.zzk(t, iZzdw & 1048575));
                        }
                        break;
                    case 14:
                        if (zza(t, length)) {
                            zzaatVar.zzj(i, zzaac.zzl(t, iZzdw & 1048575));
                        }
                        break;
                    case 15:
                        if (zza(t, length)) {
                            zzaatVar.zzj(i, zzaac.zzk(t, iZzdw & 1048575));
                        }
                        break;
                    case 16:
                        if (zza(t, length)) {
                            zzaatVar.zzb(i, zzaac.zzl(t, iZzdw & 1048575));
                        }
                        break;
                    case 17:
                        if (zza(t, length)) {
                            zzaatVar.zzb(i, zzaac.zzp(t, iZzdw & 1048575), zzdt(length));
                        }
                        break;
                    case 18:
                        zzzg.zza(this.zzcoa[length], (List<Double>) zzaac.zzp(t, iZzdw & 1048575), zzaatVar, false);
                        break;
                    case 19:
                        zzzg.zzb(this.zzcoa[length], (List<Float>) zzaac.zzp(t, iZzdw & 1048575), zzaatVar, false);
                        break;
                    case 20:
                        zzzg.zzc(this.zzcoa[length], (List) zzaac.zzp(t, iZzdw & 1048575), zzaatVar, false);
                        break;
                    case 21:
                        zzzg.zzd(this.zzcoa[length], (List) zzaac.zzp(t, iZzdw & 1048575), zzaatVar, false);
                        break;
                    case 22:
                        zzzg.zzh(this.zzcoa[length], (List) zzaac.zzp(t, iZzdw & 1048575), zzaatVar, false);
                        break;
                    case 23:
                        zzzg.zzf(this.zzcoa[length], (List) zzaac.zzp(t, iZzdw & 1048575), zzaatVar, false);
                        break;
                    case 24:
                        zzzg.zzk(this.zzcoa[length], (List) zzaac.zzp(t, iZzdw & 1048575), zzaatVar, false);
                        break;
                    case 25:
                        zzzg.zzn(this.zzcoa[length], (List) zzaac.zzp(t, iZzdw & 1048575), zzaatVar, false);
                        break;
                    case 26:
                        zzzg.zza(this.zzcoa[length], (List<String>) zzaac.zzp(t, iZzdw & 1048575), zzaatVar);
                        break;
                    case 27:
                        zzzg.zza(this.zzcoa[length], (List<?>) zzaac.zzp(t, iZzdw & 1048575), zzaatVar, zzdt(length));
                        break;
                    case 28:
                        zzzg.zzb(this.zzcoa[length], (List) zzaac.zzp(t, iZzdw & 1048575), zzaatVar);
                        break;
                    case 29:
                        zzzg.zzi(this.zzcoa[length], (List) zzaac.zzp(t, iZzdw & 1048575), zzaatVar, false);
                        break;
                    case 30:
                        zzzg.zzm(this.zzcoa[length], (List) zzaac.zzp(t, iZzdw & 1048575), zzaatVar, false);
                        break;
                    case 31:
                        zzzg.zzl(this.zzcoa[length], (List) zzaac.zzp(t, iZzdw & 1048575), zzaatVar, false);
                        break;
                    case 32:
                        zzzg.zzg(this.zzcoa[length], (List) zzaac.zzp(t, iZzdw & 1048575), zzaatVar, false);
                        break;
                    case 33:
                        zzzg.zzj(this.zzcoa[length], (List) zzaac.zzp(t, iZzdw & 1048575), zzaatVar, false);
                        break;
                    case 34:
                        zzzg.zze(this.zzcoa[length], (List) zzaac.zzp(t, iZzdw & 1048575), zzaatVar, false);
                        break;
                    case 35:
                        zzzg.zza(this.zzcoa[length], (List<Double>) zzaac.zzp(t, iZzdw & 1048575), zzaatVar, true);
                        break;
                    case 36:
                        zzzg.zzb(this.zzcoa[length], (List<Float>) zzaac.zzp(t, iZzdw & 1048575), zzaatVar, true);
                        break;
                    case 37:
                        zzzg.zzc(this.zzcoa[length], (List) zzaac.zzp(t, iZzdw & 1048575), zzaatVar, true);
                        break;
                    case 38:
                        zzzg.zzd(this.zzcoa[length], (List) zzaac.zzp(t, iZzdw & 1048575), zzaatVar, true);
                        break;
                    case 39:
                        zzzg.zzh(this.zzcoa[length], (List) zzaac.zzp(t, iZzdw & 1048575), zzaatVar, true);
                        break;
                    case 40:
                        zzzg.zzf(this.zzcoa[length], (List) zzaac.zzp(t, iZzdw & 1048575), zzaatVar, true);
                        break;
                    case 41:
                        zzzg.zzk(this.zzcoa[length], (List) zzaac.zzp(t, iZzdw & 1048575), zzaatVar, true);
                        break;
                    case 42:
                        zzzg.zzn(this.zzcoa[length], (List) zzaac.zzp(t, iZzdw & 1048575), zzaatVar, true);
                        break;
                    case 43:
                        zzzg.zzi(this.zzcoa[length], (List) zzaac.zzp(t, iZzdw & 1048575), zzaatVar, true);
                        break;
                    case 44:
                        zzzg.zzm(this.zzcoa[length], (List) zzaac.zzp(t, iZzdw & 1048575), zzaatVar, true);
                        break;
                    case 45:
                        zzzg.zzl(this.zzcoa[length], (List) zzaac.zzp(t, iZzdw & 1048575), zzaatVar, true);
                        break;
                    case 46:
                        zzzg.zzg(this.zzcoa[length], (List) zzaac.zzp(t, iZzdw & 1048575), zzaatVar, true);
                        break;
                    case 47:
                        zzzg.zzj(this.zzcoa[length], (List) zzaac.zzp(t, iZzdw & 1048575), zzaatVar, true);
                        break;
                    case 48:
                        zzzg.zze(this.zzcoa[length], (List) zzaac.zzp(t, iZzdw & 1048575), zzaatVar, true);
                        break;
                    case 49:
                        zzzg.zzb(this.zzcoa[length], (List<?>) zzaac.zzp(t, iZzdw & 1048575), zzaatVar, zzdt(length));
                        break;
                    case 50:
                        zza(zzaatVar, i, zzaac.zzp(t, iZzdw & 1048575), length);
                        break;
                    case 51:
                        if (zza(t, i, length)) {
                            zzaatVar.zza(i, zzf(t, iZzdw & 1048575));
                        }
                        break;
                    case 52:
                        if (zza(t, i, length)) {
                            zzaatVar.zza(i, zzg(t, iZzdw & 1048575));
                        }
                        break;
                    case 53:
                        if (zza(t, i, length)) {
                            zzaatVar.zzi(i, zzi(t, iZzdw & 1048575));
                        }
                        break;
                    case 54:
                        if (zza(t, i, length)) {
                            zzaatVar.zza(i, zzi(t, iZzdw & 1048575));
                        }
                        break;
                    case 55:
                        if (zza(t, i, length)) {
                            zzaatVar.zzh(i, zzh(t, iZzdw & 1048575));
                        }
                        break;
                    case 56:
                        if (zza(t, i, length)) {
                            zzaatVar.zzc(i, zzi(t, iZzdw & 1048575));
                        }
                        break;
                    case 57:
                        if (zza(t, i, length)) {
                            zzaatVar.zzk(i, zzh(t, iZzdw & 1048575));
                        }
                        break;
                    case 58:
                        if (zza(t, i, length)) {
                            zzaatVar.zza(i, zzj(t, iZzdw & 1048575));
                        }
                        break;
                    case 59:
                        if (zza(t, i, length)) {
                            zza(i, zzaac.zzp(t, iZzdw & 1048575), zzaatVar);
                        }
                        break;
                    case 60:
                        if (zza(t, i, length)) {
                            zzaatVar.zza(i, zzaac.zzp(t, iZzdw & 1048575), zzdt(length));
                        }
                        break;
                    case 61:
                        if (zza(t, i, length)) {
                            zzaatVar.zza(i, (zzvv) zzaac.zzp(t, iZzdw & 1048575));
                        }
                        break;
                    case 62:
                        if (zza(t, i, length)) {
                            zzaatVar.zzi(i, zzh(t, iZzdw & 1048575));
                        }
                        break;
                    case 63:
                        if (zza(t, i, length)) {
                            zzaatVar.zzs(i, zzh(t, iZzdw & 1048575));
                        }
                        break;
                    case 64:
                        if (zza(t, i, length)) {
                            zzaatVar.zzr(i, zzh(t, iZzdw & 1048575));
                        }
                        break;
                    case 65:
                        if (zza(t, i, length)) {
                            zzaatVar.zzj(i, zzi(t, iZzdw & 1048575));
                        }
                        break;
                    case 66:
                        if (zza(t, i, length)) {
                            zzaatVar.zzj(i, zzh(t, iZzdw & 1048575));
                        }
                        break;
                    case 67:
                        if (zza(t, i, length)) {
                            zzaatVar.zzb(i, zzi(t, iZzdw & 1048575));
                        }
                        break;
                    case 68:
                        if (zza(t, i, length)) {
                            zzaatVar.zzb(i, zzaac.zzp(t, iZzdw & 1048575), zzdt(length));
                        }
                        break;
                }
            }
            while (entry2 != null) {
                this.zzcop.zza(zzaatVar, entry2);
                entry2 = itDescendingIterator.hasNext() ? (Map.Entry) itDescendingIterator.next() : null;
            }
            return;
        }
        if (this.zzcoh) {
            if (this.zzcof) {
                zzwr<T> zzwrVarZzo2 = this.zzcop.zzo(t);
                if (zzwrVarZzo2.zzcil.isEmpty()) {
                    it = null;
                    entry = null;
                } else {
                    it = zzwrVarZzo2.iterator();
                    entry = (Map.Entry) it.next();
                }
            } else {
                it = null;
                entry = null;
            }
            int length2 = this.zzcoa.length;
            for (int i2 = 0; i2 < length2; i2 += 3) {
                int iZzdw2 = zzdw(i2);
                int i3 = this.zzcoa[i2];
                while (entry != null && this.zzcop.zza(entry) <= i3) {
                    this.zzcop.zza(zzaatVar, entry);
                    entry = it.hasNext() ? (Map.Entry) it.next() : null;
                }
                switch ((iZzdw2 & 267386880) >>> 20) {
                    case 0:
                        if (zza(t, i2)) {
                            zzaatVar.zza(i3, zzaac.zzo(t, iZzdw2 & 1048575));
                        }
                        break;
                    case 1:
                        if (zza(t, i2)) {
                            zzaatVar.zza(i3, zzaac.zzn(t, iZzdw2 & 1048575));
                        }
                        break;
                    case 2:
                        if (zza(t, i2)) {
                            zzaatVar.zzi(i3, zzaac.zzl(t, iZzdw2 & 1048575));
                        }
                        break;
                    case 3:
                        if (zza(t, i2)) {
                            zzaatVar.zza(i3, zzaac.zzl(t, iZzdw2 & 1048575));
                        }
                        break;
                    case 4:
                        if (zza(t, i2)) {
                            zzaatVar.zzh(i3, zzaac.zzk(t, iZzdw2 & 1048575));
                        }
                        break;
                    case 5:
                        if (zza(t, i2)) {
                            zzaatVar.zzc(i3, zzaac.zzl(t, iZzdw2 & 1048575));
                        }
                        break;
                    case 6:
                        if (zza(t, i2)) {
                            zzaatVar.zzk(i3, zzaac.zzk(t, iZzdw2 & 1048575));
                        }
                        break;
                    case 7:
                        if (zza(t, i2)) {
                            zzaatVar.zza(i3, zzaac.zzm(t, iZzdw2 & 1048575));
                        }
                        break;
                    case 8:
                        if (zza(t, i2)) {
                            zza(i3, zzaac.zzp(t, iZzdw2 & 1048575), zzaatVar);
                        }
                        break;
                    case 9:
                        if (zza(t, i2)) {
                            zzaatVar.zza(i3, zzaac.zzp(t, iZzdw2 & 1048575), zzdt(i2));
                        }
                        break;
                    case 10:
                        if (zza(t, i2)) {
                            zzaatVar.zza(i3, (zzvv) zzaac.zzp(t, iZzdw2 & 1048575));
                        }
                        break;
                    case 11:
                        if (zza(t, i2)) {
                            zzaatVar.zzi(i3, zzaac.zzk(t, iZzdw2 & 1048575));
                        }
                        break;
                    case 12:
                        if (zza(t, i2)) {
                            zzaatVar.zzs(i3, zzaac.zzk(t, iZzdw2 & 1048575));
                        }
                        break;
                    case 13:
                        if (zza(t, i2)) {
                            zzaatVar.zzr(i3, zzaac.zzk(t, iZzdw2 & 1048575));
                        }
                        break;
                    case 14:
                        if (zza(t, i2)) {
                            zzaatVar.zzj(i3, zzaac.zzl(t, iZzdw2 & 1048575));
                        }
                        break;
                    case 15:
                        if (zza(t, i2)) {
                            zzaatVar.zzj(i3, zzaac.zzk(t, iZzdw2 & 1048575));
                        }
                        break;
                    case 16:
                        if (zza(t, i2)) {
                            zzaatVar.zzb(i3, zzaac.zzl(t, iZzdw2 & 1048575));
                        }
                        break;
                    case 17:
                        if (zza(t, i2)) {
                            zzaatVar.zzb(i3, zzaac.zzp(t, iZzdw2 & 1048575), zzdt(i2));
                        }
                        break;
                    case 18:
                        zzzg.zza(this.zzcoa[i2], (List<Double>) zzaac.zzp(t, iZzdw2 & 1048575), zzaatVar, false);
                        break;
                    case 19:
                        zzzg.zzb(this.zzcoa[i2], (List<Float>) zzaac.zzp(t, iZzdw2 & 1048575), zzaatVar, false);
                        break;
                    case 20:
                        zzzg.zzc(this.zzcoa[i2], (List) zzaac.zzp(t, iZzdw2 & 1048575), zzaatVar, false);
                        break;
                    case 21:
                        zzzg.zzd(this.zzcoa[i2], (List) zzaac.zzp(t, iZzdw2 & 1048575), zzaatVar, false);
                        break;
                    case 22:
                        zzzg.zzh(this.zzcoa[i2], (List) zzaac.zzp(t, iZzdw2 & 1048575), zzaatVar, false);
                        break;
                    case 23:
                        zzzg.zzf(this.zzcoa[i2], (List) zzaac.zzp(t, iZzdw2 & 1048575), zzaatVar, false);
                        break;
                    case 24:
                        zzzg.zzk(this.zzcoa[i2], (List) zzaac.zzp(t, iZzdw2 & 1048575), zzaatVar, false);
                        break;
                    case 25:
                        zzzg.zzn(this.zzcoa[i2], (List) zzaac.zzp(t, iZzdw2 & 1048575), zzaatVar, false);
                        break;
                    case 26:
                        zzzg.zza(this.zzcoa[i2], (List<String>) zzaac.zzp(t, iZzdw2 & 1048575), zzaatVar);
                        break;
                    case 27:
                        zzzg.zza(this.zzcoa[i2], (List<?>) zzaac.zzp(t, iZzdw2 & 1048575), zzaatVar, zzdt(i2));
                        break;
                    case 28:
                        zzzg.zzb(this.zzcoa[i2], (List) zzaac.zzp(t, iZzdw2 & 1048575), zzaatVar);
                        break;
                    case 29:
                        zzzg.zzi(this.zzcoa[i2], (List) zzaac.zzp(t, iZzdw2 & 1048575), zzaatVar, false);
                        break;
                    case 30:
                        zzzg.zzm(this.zzcoa[i2], (List) zzaac.zzp(t, iZzdw2 & 1048575), zzaatVar, false);
                        break;
                    case 31:
                        zzzg.zzl(this.zzcoa[i2], (List) zzaac.zzp(t, iZzdw2 & 1048575), zzaatVar, false);
                        break;
                    case 32:
                        zzzg.zzg(this.zzcoa[i2], (List) zzaac.zzp(t, iZzdw2 & 1048575), zzaatVar, false);
                        break;
                    case 33:
                        zzzg.zzj(this.zzcoa[i2], (List) zzaac.zzp(t, iZzdw2 & 1048575), zzaatVar, false);
                        break;
                    case 34:
                        zzzg.zze(this.zzcoa[i2], (List) zzaac.zzp(t, iZzdw2 & 1048575), zzaatVar, false);
                        break;
                    case 35:
                        zzzg.zza(this.zzcoa[i2], (List<Double>) zzaac.zzp(t, iZzdw2 & 1048575), zzaatVar, true);
                        break;
                    case 36:
                        zzzg.zzb(this.zzcoa[i2], (List<Float>) zzaac.zzp(t, iZzdw2 & 1048575), zzaatVar, true);
                        break;
                    case 37:
                        zzzg.zzc(this.zzcoa[i2], (List) zzaac.zzp(t, iZzdw2 & 1048575), zzaatVar, true);
                        break;
                    case 38:
                        zzzg.zzd(this.zzcoa[i2], (List) zzaac.zzp(t, iZzdw2 & 1048575), zzaatVar, true);
                        break;
                    case 39:
                        zzzg.zzh(this.zzcoa[i2], (List) zzaac.zzp(t, iZzdw2 & 1048575), zzaatVar, true);
                        break;
                    case 40:
                        zzzg.zzf(this.zzcoa[i2], (List) zzaac.zzp(t, iZzdw2 & 1048575), zzaatVar, true);
                        break;
                    case 41:
                        zzzg.zzk(this.zzcoa[i2], (List) zzaac.zzp(t, iZzdw2 & 1048575), zzaatVar, true);
                        break;
                    case 42:
                        zzzg.zzn(this.zzcoa[i2], (List) zzaac.zzp(t, iZzdw2 & 1048575), zzaatVar, true);
                        break;
                    case 43:
                        zzzg.zzi(this.zzcoa[i2], (List) zzaac.zzp(t, iZzdw2 & 1048575), zzaatVar, true);
                        break;
                    case 44:
                        zzzg.zzm(this.zzcoa[i2], (List) zzaac.zzp(t, iZzdw2 & 1048575), zzaatVar, true);
                        break;
                    case 45:
                        zzzg.zzl(this.zzcoa[i2], (List) zzaac.zzp(t, iZzdw2 & 1048575), zzaatVar, true);
                        break;
                    case 46:
                        zzzg.zzg(this.zzcoa[i2], (List) zzaac.zzp(t, iZzdw2 & 1048575), zzaatVar, true);
                        break;
                    case 47:
                        zzzg.zzj(this.zzcoa[i2], (List) zzaac.zzp(t, iZzdw2 & 1048575), zzaatVar, true);
                        break;
                    case 48:
                        zzzg.zze(this.zzcoa[i2], (List) zzaac.zzp(t, iZzdw2 & 1048575), zzaatVar, true);
                        break;
                    case 49:
                        zzzg.zzb(this.zzcoa[i2], (List<?>) zzaac.zzp(t, iZzdw2 & 1048575), zzaatVar, zzdt(i2));
                        break;
                    case 50:
                        zza(zzaatVar, i3, zzaac.zzp(t, iZzdw2 & 1048575), i2);
                        break;
                    case 51:
                        if (zza(t, i3, i2)) {
                            zzaatVar.zza(i3, zzf(t, iZzdw2 & 1048575));
                        }
                        break;
                    case 52:
                        if (zza(t, i3, i2)) {
                            zzaatVar.zza(i3, zzg(t, iZzdw2 & 1048575));
                        }
                        break;
                    case 53:
                        if (zza(t, i3, i2)) {
                            zzaatVar.zzi(i3, zzi(t, iZzdw2 & 1048575));
                        }
                        break;
                    case 54:
                        if (zza(t, i3, i2)) {
                            zzaatVar.zza(i3, zzi(t, iZzdw2 & 1048575));
                        }
                        break;
                    case 55:
                        if (zza(t, i3, i2)) {
                            zzaatVar.zzh(i3, zzh(t, iZzdw2 & 1048575));
                        }
                        break;
                    case 56:
                        if (zza(t, i3, i2)) {
                            zzaatVar.zzc(i3, zzi(t, iZzdw2 & 1048575));
                        }
                        break;
                    case 57:
                        if (zza(t, i3, i2)) {
                            zzaatVar.zzk(i3, zzh(t, iZzdw2 & 1048575));
                        }
                        break;
                    case 58:
                        if (zza(t, i3, i2)) {
                            zzaatVar.zza(i3, zzj(t, iZzdw2 & 1048575));
                        }
                        break;
                    case 59:
                        if (zza(t, i3, i2)) {
                            zza(i3, zzaac.zzp(t, iZzdw2 & 1048575), zzaatVar);
                        }
                        break;
                    case 60:
                        if (zza(t, i3, i2)) {
                            zzaatVar.zza(i3, zzaac.zzp(t, iZzdw2 & 1048575), zzdt(i2));
                        }
                        break;
                    case 61:
                        if (zza(t, i3, i2)) {
                            zzaatVar.zza(i3, (zzvv) zzaac.zzp(t, iZzdw2 & 1048575));
                        }
                        break;
                    case 62:
                        if (zza(t, i3, i2)) {
                            zzaatVar.zzi(i3, zzh(t, iZzdw2 & 1048575));
                        }
                        break;
                    case 63:
                        if (zza(t, i3, i2)) {
                            zzaatVar.zzs(i3, zzh(t, iZzdw2 & 1048575));
                        }
                        break;
                    case 64:
                        if (zza(t, i3, i2)) {
                            zzaatVar.zzr(i3, zzh(t, iZzdw2 & 1048575));
                        }
                        break;
                    case 65:
                        if (zza(t, i3, i2)) {
                            zzaatVar.zzj(i3, zzi(t, iZzdw2 & 1048575));
                        }
                        break;
                    case 66:
                        if (zza(t, i3, i2)) {
                            zzaatVar.zzj(i3, zzh(t, iZzdw2 & 1048575));
                        }
                        break;
                    case 67:
                        if (zza(t, i3, i2)) {
                            zzaatVar.zzb(i3, zzi(t, iZzdw2 & 1048575));
                        }
                        break;
                    case 68:
                        if (zza(t, i3, i2)) {
                            zzaatVar.zzb(i3, zzaac.zzp(t, iZzdw2 & 1048575), zzdt(i2));
                        }
                        break;
                }
            }
            while (entry != null) {
                this.zzcop.zza(zzaatVar, entry);
                entry = it.hasNext() ? (Map.Entry) it.next() : null;
            }
            zza(this.zzcoo, t, zzaatVar);
            return;
        }
        zzb(t, zzaatVar);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0023  */
    private final void zzb(T t, zzaat zzaatVar) throws IOException {
        Iterator it;
        Map.Entry<?, ?> entry;
        int i;
        if (this.zzcof) {
            zzwr<T> zzwrVarZzo = this.zzcop.zzo(t);
            if (zzwrVarZzo.zzcil.isEmpty()) {
                it = null;
                entry = null;
            } else {
                it = zzwrVarZzo.iterator();
                entry = (Map.Entry) it.next();
            }
        } else {
            it = null;
            entry = null;
        }
        int length = this.zzcoa.length;
        Unsafe unsafe = zzcnz;
        int i2 = 1048575;
        int i3 = 0;
        for (int i4 = 0; i4 < length; i4 += 3) {
            int iZzdw = zzdw(i4);
            int[] iArr = this.zzcoa;
            int i5 = iArr[i4];
            int i6 = (iZzdw & 267386880) >>> 20;
            if (this.zzcoh || i6 > 17) {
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
            while (entry != null && this.zzcop.zza(entry) <= i5) {
                this.zzcop.zza(zzaatVar, entry);
                entry = it.hasNext() ? (Map.Entry) it.next() : null;
            }
            long j = iZzdw & 1048575;
            switch (i6) {
                case 0:
                    if ((i3 & i) != 0) {
                        zzaatVar.zza(i5, zzaac.zzo(t, j));
                        continue;
                    }
                    break;
                case 1:
                    if ((i3 & i) != 0) {
                        zzaatVar.zza(i5, zzaac.zzn(t, j));
                    } else {
                        continue;
                    }
                    break;
                case 2:
                    if ((i3 & i) != 0) {
                        zzaatVar.zzi(i5, unsafe.getLong(t, j));
                    } else {
                        continue;
                    }
                    break;
                case 3:
                    if ((i3 & i) != 0) {
                        zzaatVar.zza(i5, unsafe.getLong(t, j));
                    } else {
                        continue;
                    }
                    break;
                case 4:
                    if ((i3 & i) != 0) {
                        zzaatVar.zzh(i5, unsafe.getInt(t, j));
                    } else {
                        continue;
                    }
                    break;
                case 5:
                    if ((i3 & i) != 0) {
                        zzaatVar.zzc(i5, unsafe.getLong(t, j));
                    } else {
                        continue;
                    }
                    break;
                case 6:
                    if ((i3 & i) != 0) {
                        zzaatVar.zzk(i5, unsafe.getInt(t, j));
                    } else {
                        continue;
                    }
                    break;
                case 7:
                    if ((i3 & i) != 0) {
                        zzaatVar.zza(i5, zzaac.zzm(t, j));
                    } else {
                        continue;
                    }
                    break;
                case 8:
                    if ((i3 & i) != 0) {
                        zza(i5, unsafe.getObject(t, j), zzaatVar);
                    } else {
                        continue;
                    }
                    break;
                case 9:
                    if ((i3 & i) != 0) {
                        zzaatVar.zza(i5, unsafe.getObject(t, j), zzdt(i4));
                    } else {
                        continue;
                    }
                    break;
                case 10:
                    if ((i3 & i) != 0) {
                        zzaatVar.zza(i5, (zzvv) unsafe.getObject(t, j));
                    } else {
                        continue;
                    }
                    break;
                case 11:
                    if ((i3 & i) != 0) {
                        zzaatVar.zzi(i5, unsafe.getInt(t, j));
                    } else {
                        continue;
                    }
                    break;
                case 12:
                    if ((i3 & i) != 0) {
                        zzaatVar.zzs(i5, unsafe.getInt(t, j));
                    } else {
                        continue;
                    }
                    break;
                case 13:
                    if ((i3 & i) != 0) {
                        zzaatVar.zzr(i5, unsafe.getInt(t, j));
                    } else {
                        continue;
                    }
                    break;
                case 14:
                    if ((i3 & i) != 0) {
                        zzaatVar.zzj(i5, unsafe.getLong(t, j));
                    } else {
                        continue;
                    }
                    break;
                case 15:
                    if ((i3 & i) != 0) {
                        zzaatVar.zzj(i5, unsafe.getInt(t, j));
                    } else {
                        continue;
                    }
                    break;
                case 16:
                    if ((i3 & i) != 0) {
                        zzaatVar.zzb(i5, unsafe.getLong(t, j));
                    } else {
                        continue;
                    }
                    break;
                case 17:
                    if ((i3 & i) != 0) {
                        zzaatVar.zzb(i5, unsafe.getObject(t, j), zzdt(i4));
                    } else {
                        continue;
                    }
                    break;
                case 18:
                    zzzg.zza(this.zzcoa[i4], (List<Double>) unsafe.getObject(t, j), zzaatVar, false);
                    continue;
                    break;
                case 19:
                    zzzg.zzb(this.zzcoa[i4], (List<Float>) unsafe.getObject(t, j), zzaatVar, false);
                    continue;
                    break;
                case 20:
                    zzzg.zzc(this.zzcoa[i4], (List) unsafe.getObject(t, j), zzaatVar, false);
                    continue;
                    break;
                case 21:
                    zzzg.zzd(this.zzcoa[i4], (List) unsafe.getObject(t, j), zzaatVar, false);
                    continue;
                    break;
                case 22:
                    zzzg.zzh(this.zzcoa[i4], (List) unsafe.getObject(t, j), zzaatVar, false);
                    continue;
                    break;
                case 23:
                    zzzg.zzf(this.zzcoa[i4], (List) unsafe.getObject(t, j), zzaatVar, false);
                    continue;
                    break;
                case 24:
                    zzzg.zzk(this.zzcoa[i4], (List) unsafe.getObject(t, j), zzaatVar, false);
                    continue;
                    break;
                case 25:
                    zzzg.zzn(this.zzcoa[i4], (List) unsafe.getObject(t, j), zzaatVar, false);
                    continue;
                    break;
                case 26:
                    zzzg.zza(this.zzcoa[i4], (List<String>) unsafe.getObject(t, j), zzaatVar);
                    break;
                case 27:
                    zzzg.zza(this.zzcoa[i4], (List<?>) unsafe.getObject(t, j), zzaatVar, zzdt(i4));
                    break;
                case 28:
                    zzzg.zzb(this.zzcoa[i4], (List) unsafe.getObject(t, j), zzaatVar);
                    break;
                case 29:
                    zzzg.zzi(this.zzcoa[i4], (List) unsafe.getObject(t, j), zzaatVar, false);
                    continue;
                    break;
                case 30:
                    zzzg.zzm(this.zzcoa[i4], (List) unsafe.getObject(t, j), zzaatVar, false);
                    continue;
                    break;
                case 31:
                    zzzg.zzl(this.zzcoa[i4], (List) unsafe.getObject(t, j), zzaatVar, false);
                    continue;
                    break;
                case 32:
                    zzzg.zzg(this.zzcoa[i4], (List) unsafe.getObject(t, j), zzaatVar, false);
                    continue;
                    break;
                case 33:
                    zzzg.zzj(this.zzcoa[i4], (List) unsafe.getObject(t, j), zzaatVar, false);
                    continue;
                    break;
                case 34:
                    zzzg.zze(this.zzcoa[i4], (List) unsafe.getObject(t, j), zzaatVar, false);
                    continue;
                    break;
                case 35:
                    zzzg.zza(this.zzcoa[i4], (List<Double>) unsafe.getObject(t, j), zzaatVar, true);
                    break;
                case 36:
                    zzzg.zzb(this.zzcoa[i4], (List<Float>) unsafe.getObject(t, j), zzaatVar, true);
                    break;
                case 37:
                    zzzg.zzc(this.zzcoa[i4], (List) unsafe.getObject(t, j), zzaatVar, true);
                    break;
                case 38:
                    zzzg.zzd(this.zzcoa[i4], (List) unsafe.getObject(t, j), zzaatVar, true);
                    break;
                case 39:
                    zzzg.zzh(this.zzcoa[i4], (List) unsafe.getObject(t, j), zzaatVar, true);
                    break;
                case 40:
                    zzzg.zzf(this.zzcoa[i4], (List) unsafe.getObject(t, j), zzaatVar, true);
                    break;
                case 41:
                    zzzg.zzk(this.zzcoa[i4], (List) unsafe.getObject(t, j), zzaatVar, true);
                    break;
                case 42:
                    zzzg.zzn(this.zzcoa[i4], (List) unsafe.getObject(t, j), zzaatVar, true);
                    break;
                case 43:
                    zzzg.zzi(this.zzcoa[i4], (List) unsafe.getObject(t, j), zzaatVar, true);
                    break;
                case 44:
                    zzzg.zzm(this.zzcoa[i4], (List) unsafe.getObject(t, j), zzaatVar, true);
                    break;
                case 45:
                    zzzg.zzl(this.zzcoa[i4], (List) unsafe.getObject(t, j), zzaatVar, true);
                    break;
                case 46:
                    zzzg.zzg(this.zzcoa[i4], (List) unsafe.getObject(t, j), zzaatVar, true);
                    break;
                case 47:
                    zzzg.zzj(this.zzcoa[i4], (List) unsafe.getObject(t, j), zzaatVar, true);
                    break;
                case 48:
                    zzzg.zze(this.zzcoa[i4], (List) unsafe.getObject(t, j), zzaatVar, true);
                    break;
                case 49:
                    zzzg.zzb(this.zzcoa[i4], (List<?>) unsafe.getObject(t, j), zzaatVar, zzdt(i4));
                    break;
                case 50:
                    zza(zzaatVar, i5, unsafe.getObject(t, j), i4);
                    break;
                case 51:
                    if (zza(t, i5, i4)) {
                        zzaatVar.zza(i5, zzf(t, j));
                    }
                    break;
                case 52:
                    if (zza(t, i5, i4)) {
                        zzaatVar.zza(i5, zzg(t, j));
                    }
                    break;
                case 53:
                    if (zza(t, i5, i4)) {
                        zzaatVar.zzi(i5, zzi(t, j));
                    }
                    break;
                case 54:
                    if (zza(t, i5, i4)) {
                        zzaatVar.zza(i5, zzi(t, j));
                    }
                    break;
                case 55:
                    if (zza(t, i5, i4)) {
                        zzaatVar.zzh(i5, zzh(t, j));
                    }
                    break;
                case 56:
                    if (zza(t, i5, i4)) {
                        zzaatVar.zzc(i5, zzi(t, j));
                    }
                    break;
                case 57:
                    if (zza(t, i5, i4)) {
                        zzaatVar.zzk(i5, zzh(t, j));
                    }
                    break;
                case 58:
                    if (zza(t, i5, i4)) {
                        zzaatVar.zza(i5, zzj(t, j));
                    }
                    break;
                case 59:
                    if (zza(t, i5, i4)) {
                        zza(i5, unsafe.getObject(t, j), zzaatVar);
                    }
                    break;
                case 60:
                    if (zza(t, i5, i4)) {
                        zzaatVar.zza(i5, unsafe.getObject(t, j), zzdt(i4));
                    }
                    break;
                case 61:
                    if (zza(t, i5, i4)) {
                        zzaatVar.zza(i5, (zzvv) unsafe.getObject(t, j));
                    }
                    break;
                case 62:
                    if (zza(t, i5, i4)) {
                        zzaatVar.zzi(i5, zzh(t, j));
                    }
                    break;
                case 63:
                    if (zza(t, i5, i4)) {
                        zzaatVar.zzs(i5, zzh(t, j));
                    }
                    break;
                case 64:
                    if (zza(t, i5, i4)) {
                        zzaatVar.zzr(i5, zzh(t, j));
                    }
                    break;
                case 65:
                    if (zza(t, i5, i4)) {
                        zzaatVar.zzj(i5, zzi(t, j));
                    }
                    break;
                case 66:
                    if (zza(t, i5, i4)) {
                        zzaatVar.zzj(i5, zzh(t, j));
                    }
                    break;
                case 67:
                    if (zza(t, i5, i4)) {
                        zzaatVar.zzb(i5, zzi(t, j));
                    }
                    break;
                case 68:
                    if (zza(t, i5, i4)) {
                        zzaatVar.zzb(i5, unsafe.getObject(t, j), zzdt(i4));
                    }
                    break;
            }
        }
        while (entry != null) {
            this.zzcop.zza(zzaatVar, entry);
            entry = it.hasNext() ? (Map.Entry) it.next() : null;
        }
        zza(this.zzcoo, t, zzaatVar);
    }

    private final <K, V> void zza(zzaat zzaatVar, int i, Object obj, int i2) throws IOException {
        if (obj != null) {
            zzaatVar.zza(i, this.zzcoq.zzv(zzdu(i2)), this.zzcoq.zzw(obj));
        }
    }

    private static <UT, UB> void zza(zzzw<UT, UB> zzzwVar, T t, zzaat zzaatVar) throws IOException {
        zzzwVar.zza(zzzwVar.zzae(t), zzaatVar);
    }

    private static zzzz zzab(Object obj) {
        zzwz zzwzVar = (zzwz) obj;
        zzzz zzzzVar = zzwzVar.zzclj;
        if (zzzzVar != zzzz.zzwz()) {
            return zzzzVar;
        }
        zzzz zzzzVarZzxa = zzzz.zzxa();
        zzwzVar.zzclj = zzzzVarZzxa;
        return zzzzVarZzxa;
    }

    private static int zza(byte[] bArr, int i, int i2, zzaan zzaanVar, Class<?> cls, zzvq zzvqVar) throws IOException {
        switch (zzyr.zzcis[zzaanVar.ordinal()]) {
            case 1:
                int iZzb = zzvr.zzb(bArr, i, zzvqVar);
                zzvqVar.zzchl = Boolean.valueOf(zzvqVar.zzchk != 0);
                return iZzb;
            case 2:
                return zzvr.zze(bArr, i, zzvqVar);
            case 3:
                zzvqVar.zzchl = Double.valueOf(zzvr.zzc(bArr, i));
                return i + 8;
            case 4:
            case 5:
                zzvqVar.zzchl = Integer.valueOf(zzvr.zza(bArr, i));
                return i + 4;
            case 6:
            case 7:
                zzvqVar.zzchl = Long.valueOf(zzvr.zzb(bArr, i));
                return i + 8;
            case 8:
                zzvqVar.zzchl = Float.valueOf(zzvr.zzd(bArr, i));
                return i + 4;
            case 9:
            case 10:
            case 11:
                int iZza = zzvr.zza(bArr, i, zzvqVar);
                zzvqVar.zzchl = Integer.valueOf(zzvqVar.zzchj);
                return iZza;
            case 12:
            case 13:
                int iZzb2 = zzvr.zzb(bArr, i, zzvqVar);
                zzvqVar.zzchl = Long.valueOf(zzvqVar.zzchk);
                return iZzb2;
            case 14:
                return zzvr.zza(zzyz.zzwh().zzl(cls), bArr, i, i2, zzvqVar);
            case 15:
                int iZza2 = zzvr.zza(bArr, i, zzvqVar);
                zzvqVar.zzchl = Integer.valueOf(zzwh.zzda(zzvqVar.zzchj));
                return iZza2;
            case 16:
                int iZzb3 = zzvr.zzb(bArr, i, zzvqVar);
                zzvqVar.zzchl = Long.valueOf(zzwh.zzv(zzvqVar.zzchk));
                return iZzb3;
            case 17:
                return zzvr.zzd(bArr, i, zzvqVar);
            default:
                throw new RuntimeException("unsupported field type.");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final int zza(T t, byte[] bArr, int i, int i2, int i3, int i4, int i5, int i6, long j, int i7, long j2, zzvq zzvqVar) throws IOException {
        int i8;
        int i9;
        int iZza;
        Unsafe unsafe = zzcnz;
        zzxl zzxlVarZzcv = (zzxl) unsafe.getObject(t, j2);
        if (!zzxlVarZzcv.zztl()) {
            int size = zzxlVarZzcv.size();
            zzxlVarZzcv = zzxlVarZzcv.zzcv(size == 0 ? 10 : size << 1);
            unsafe.putObject(t, j2, zzxlVarZzcv);
        }
        zzxl zzxlVar = zzxlVarZzcv;
        switch (i7) {
            case 18:
            case 35:
                if (i5 == 2) {
                    zzwn zzwnVar = (zzwn) zzxlVar;
                    int iZza2 = zzvr.zza(bArr, i, zzvqVar);
                    int i10 = zzvqVar.zzchj + iZza2;
                    while (iZza2 < i10) {
                        zzwnVar.zze(zzvr.zzc(bArr, iZza2));
                        iZza2 += 8;
                    }
                    if (iZza2 == i10) {
                        return iZza2;
                    }
                    throw zzxk.zzve();
                }
                if (i5 != 1) {
                    return i;
                }
                zzwn zzwnVar2 = (zzwn) zzxlVar;
                zzwnVar2.zze(zzvr.zzc(bArr, i));
                int i11 = i + 8;
                while (i11 < i2) {
                    int iZza3 = zzvr.zza(bArr, i11, zzvqVar);
                    if (i3 != zzvqVar.zzchj) {
                        return i11;
                    }
                    zzwnVar2.zze(zzvr.zzc(bArr, iZza3));
                    i11 = iZza3 + 8;
                }
                return i11;
            case 19:
            case 36:
                if (i5 == 2) {
                    zzwx zzwxVar = (zzwx) zzxlVar;
                    int iZza4 = zzvr.zza(bArr, i, zzvqVar);
                    int i12 = zzvqVar.zzchj + iZza4;
                    while (iZza4 < i12) {
                        zzwxVar.zzs(zzvr.zzd(bArr, iZza4));
                        iZza4 += 4;
                    }
                    if (iZza4 == i12) {
                        return iZza4;
                    }
                    throw zzxk.zzve();
                }
                if (i5 != 5) {
                    return i;
                }
                zzwx zzwxVar2 = (zzwx) zzxlVar;
                zzwxVar2.zzs(zzvr.zzd(bArr, i));
                int i13 = i + 4;
                while (i13 < i2) {
                    int iZza5 = zzvr.zza(bArr, i13, zzvqVar);
                    if (i3 != zzvqVar.zzchj) {
                        return i13;
                    }
                    zzwxVar2.zzs(zzvr.zzd(bArr, iZza5));
                    i13 = iZza5 + 4;
                }
                return i13;
            case 20:
            case 21:
            case 37:
            case 38:
                if (i5 == 2) {
                    zzxy zzxyVar = (zzxy) zzxlVar;
                    int iZza6 = zzvr.zza(bArr, i, zzvqVar);
                    int i14 = zzvqVar.zzchj + iZza6;
                    while (iZza6 < i14) {
                        iZza6 = zzvr.zzb(bArr, iZza6, zzvqVar);
                        zzxyVar.zzag(zzvqVar.zzchk);
                    }
                    if (iZza6 == i14) {
                        return iZza6;
                    }
                    throw zzxk.zzve();
                }
                if (i5 != 0) {
                    return i;
                }
                zzxy zzxyVar2 = (zzxy) zzxlVar;
                int iZzb = zzvr.zzb(bArr, i, zzvqVar);
                zzxyVar2.zzag(zzvqVar.zzchk);
                while (iZzb < i2) {
                    int iZza7 = zzvr.zza(bArr, iZzb, zzvqVar);
                    if (i3 != zzvqVar.zzchj) {
                        return iZzb;
                    }
                    iZzb = zzvr.zzb(bArr, iZza7, zzvqVar);
                    zzxyVar2.zzag(zzvqVar.zzchk);
                }
                return iZzb;
            case 22:
            case 29:
            case 39:
            case 43:
                if (i5 == 2) {
                    return zzvr.zza(bArr, i, (zzxl<?>) zzxlVar, zzvqVar);
                }
                return i5 == 0 ? zzvr.zza(i3, bArr, i, i2, (zzxl<?>) zzxlVar, zzvqVar) : i;
            case 23:
            case 32:
            case 40:
            case 46:
                if (i5 == 2) {
                    zzxy zzxyVar3 = (zzxy) zzxlVar;
                    int iZza8 = zzvr.zza(bArr, i, zzvqVar);
                    int i15 = zzvqVar.zzchj + iZza8;
                    while (iZza8 < i15) {
                        zzxyVar3.zzag(zzvr.zzb(bArr, iZza8));
                        iZza8 += 8;
                    }
                    if (iZza8 == i15) {
                        return iZza8;
                    }
                    throw zzxk.zzve();
                }
                if (i5 != 1) {
                    return i;
                }
                zzxy zzxyVar4 = (zzxy) zzxlVar;
                zzxyVar4.zzag(zzvr.zzb(bArr, i));
                int i16 = i + 8;
                while (i16 < i2) {
                    int iZza9 = zzvr.zza(bArr, i16, zzvqVar);
                    if (i3 != zzvqVar.zzchj) {
                        return i16;
                    }
                    zzxyVar4.zzag(zzvr.zzb(bArr, iZza9));
                    i16 = iZza9 + 8;
                }
                return i16;
            case 24:
            case 31:
            case 41:
            case 45:
                if (i5 == 2) {
                    zzxb zzxbVar = (zzxb) zzxlVar;
                    int iZza10 = zzvr.zza(bArr, i, zzvqVar);
                    int i17 = zzvqVar.zzchj + iZza10;
                    while (iZza10 < i17) {
                        zzxbVar.zzds(zzvr.zza(bArr, iZza10));
                        iZza10 += 4;
                    }
                    if (iZza10 == i17) {
                        return iZza10;
                    }
                    throw zzxk.zzve();
                }
                if (i5 != 5) {
                    return i;
                }
                zzxb zzxbVar2 = (zzxb) zzxlVar;
                zzxbVar2.zzds(zzvr.zza(bArr, i));
                int i18 = i + 4;
                while (i18 < i2) {
                    int iZza11 = zzvr.zza(bArr, i18, zzvqVar);
                    if (i3 != zzvqVar.zzchj) {
                        return i18;
                    }
                    zzxbVar2.zzds(zzvr.zza(bArr, iZza11));
                    i18 = iZza11 + 4;
                }
                return i18;
            case 25:
            case 42:
                if (i5 == 2) {
                    zzvt zzvtVar = (zzvt) zzxlVar;
                    int iZza12 = zzvr.zza(bArr, i, zzvqVar);
                    int i19 = zzvqVar.zzchj + iZza12;
                    while (iZza12 < i19) {
                        iZza12 = zzvr.zzb(bArr, iZza12, zzvqVar);
                        zzvtVar.addBoolean(zzvqVar.zzchk != 0);
                    }
                    if (iZza12 == i19) {
                        return iZza12;
                    }
                    throw zzxk.zzve();
                }
                if (i5 != 0) {
                    return i;
                }
                zzvt zzvtVar2 = (zzvt) zzxlVar;
                int iZzb2 = zzvr.zzb(bArr, i, zzvqVar);
                zzvtVar2.addBoolean(zzvqVar.zzchk != 0);
                while (iZzb2 < i2) {
                    int iZza13 = zzvr.zza(bArr, iZzb2, zzvqVar);
                    if (i3 != zzvqVar.zzchj) {
                        return iZzb2;
                    }
                    iZzb2 = zzvr.zzb(bArr, iZza13, zzvqVar);
                    zzvtVar2.addBoolean(zzvqVar.zzchk != 0);
                }
                return iZzb2;
            case 26:
                if (i5 != 2) {
                    return i;
                }
                if ((j & 536870912) == 0) {
                    int iZza14 = zzvr.zza(bArr, i, zzvqVar);
                    int i20 = zzvqVar.zzchj;
                    if (i20 < 0) {
                        throw zzxk.zzvf();
                    }
                    if (i20 == 0) {
                        zzxlVar.add("");
                    } else {
                        zzxlVar.add(new String(bArr, iZza14, i20, zzxd.UTF_8));
                        iZza14 += i20;
                    }
                    while (iZza14 < i2) {
                        int iZza15 = zzvr.zza(bArr, iZza14, zzvqVar);
                        if (i3 != zzvqVar.zzchj) {
                            return iZza14;
                        }
                        iZza14 = zzvr.zza(bArr, iZza15, zzvqVar);
                        int i21 = zzvqVar.zzchj;
                        if (i21 < 0) {
                            throw zzxk.zzvf();
                        }
                        if (i21 == 0) {
                            zzxlVar.add("");
                        } else {
                            zzxlVar.add(new String(bArr, iZza14, i21, zzxd.UTF_8));
                            iZza14 += i21;
                        }
                    }
                    return iZza14;
                }
                int iZza16 = zzvr.zza(bArr, i, zzvqVar);
                int i22 = zzvqVar.zzchj;
                if (i22 < 0) {
                    throw zzxk.zzvf();
                }
                if (i22 == 0) {
                    zzxlVar.add("");
                } else {
                    int i23 = iZza16 + i22;
                    if (!zzaaf.zzf(bArr, iZza16, i23)) {
                        throw zzxk.zzvj();
                    }
                    zzxlVar.add(new String(bArr, iZza16, i22, zzxd.UTF_8));
                    iZza16 = i23;
                }
                while (iZza16 < i2) {
                    int iZza17 = zzvr.zza(bArr, iZza16, zzvqVar);
                    if (i3 != zzvqVar.zzchj) {
                        return iZza16;
                    }
                    iZza16 = zzvr.zza(bArr, iZza17, zzvqVar);
                    int i24 = zzvqVar.zzchj;
                    if (i24 < 0) {
                        throw zzxk.zzvf();
                    }
                    if (i24 == 0) {
                        zzxlVar.add("");
                    } else {
                        int i25 = iZza16 + i24;
                        if (!zzaaf.zzf(bArr, iZza16, i25)) {
                            throw zzxk.zzvj();
                        }
                        zzxlVar.add(new String(bArr, iZza16, i24, zzxd.UTF_8));
                        iZza16 = i25;
                    }
                }
                return iZza16;
            case 27:
                i8 = i;
                if (i5 == 2) {
                    return zzvr.zza(zzdt(i6), i3, bArr, i8, i2, zzxlVar, zzvqVar);
                }
                return i8;
            case 28:
                i8 = i;
                if (i5 == 2) {
                    int iZza18 = zzvr.zza(bArr, i8, zzvqVar);
                    int i26 = zzvqVar.zzchj;
                    if (i26 < 0) {
                        throw zzxk.zzvf();
                    }
                    if (i26 > bArr.length - iZza18) {
                        throw zzxk.zzve();
                    }
                    if (i26 == 0) {
                        zzxlVar.add(zzvv.zzchp);
                    } else {
                        zzxlVar.add(zzvv.zzc(bArr, iZza18, i26));
                        iZza18 += i26;
                    }
                    while (iZza18 < i2) {
                        int iZza19 = zzvr.zza(bArr, iZza18, zzvqVar);
                        if (i3 != zzvqVar.zzchj) {
                            return iZza18;
                        }
                        iZza18 = zzvr.zza(bArr, iZza19, zzvqVar);
                        int i27 = zzvqVar.zzchj;
                        if (i27 < 0) {
                            throw zzxk.zzvf();
                        }
                        if (i27 > bArr.length - iZza18) {
                            throw zzxk.zzve();
                        }
                        if (i27 == 0) {
                            zzxlVar.add(zzvv.zzchp);
                        } else {
                            zzxlVar.add(zzvv.zzc(bArr, iZza18, i27));
                            iZza18 += i27;
                        }
                    }
                    return iZza18;
                }
                return i8;
            case 30:
            case 44:
                i9 = i;
                if (i5 != 2) {
                    if (i5 == 0) {
                        iZza = zzvr.zza(i3, bArr, i9, i2, (zzxl<?>) zzxlVar, zzvqVar);
                    }
                    return i9;
                }
                iZza = zzvr.zza(bArr, i9, (zzxl<?>) zzxlVar, zzvqVar);
                zzwz zzwzVar = (zzwz) t;
                zzzz zzzzVar = zzwzVar.zzclj;
                if (zzzzVar == zzzz.zzwz()) {
                    zzzzVar = null;
                }
                zzzz zzzzVar2 = (zzzz) zzzg.zza(i4, zzxlVar, zzdv(i6), zzzzVar, this.zzcoo);
                if (zzzzVar2 != null) {
                    zzwzVar.zzclj = zzzzVar2;
                }
                return iZza;
            case 33:
            case 47:
                i9 = i;
                if (i5 == 2) {
                    zzxb zzxbVar3 = (zzxb) zzxlVar;
                    int iZza20 = zzvr.zza(bArr, i9, zzvqVar);
                    int i28 = zzvqVar.zzchj + iZza20;
                    while (iZza20 < i28) {
                        iZza20 = zzvr.zza(bArr, iZza20, zzvqVar);
                        zzxbVar3.zzds(zzwh.zzda(zzvqVar.zzchj));
                    }
                    if (iZza20 == i28) {
                        return iZza20;
                    }
                    throw zzxk.zzve();
                }
                if (i5 == 0) {
                    zzxb zzxbVar4 = (zzxb) zzxlVar;
                    int iZza21 = zzvr.zza(bArr, i9, zzvqVar);
                    zzxbVar4.zzds(zzwh.zzda(zzvqVar.zzchj));
                    while (iZza21 < i2) {
                        int iZza22 = zzvr.zza(bArr, iZza21, zzvqVar);
                        if (i3 != zzvqVar.zzchj) {
                            return iZza21;
                        }
                        iZza21 = zzvr.zza(bArr, iZza22, zzvqVar);
                        zzxbVar4.zzds(zzwh.zzda(zzvqVar.zzchj));
                    }
                    return iZza21;
                }
                return i9;
            case 34:
            case 48:
                i9 = i;
                if (i5 == 2) {
                    zzxy zzxyVar5 = (zzxy) zzxlVar;
                    int iZza23 = zzvr.zza(bArr, i9, zzvqVar);
                    int i29 = zzvqVar.zzchj + iZza23;
                    while (iZza23 < i29) {
                        iZza23 = zzvr.zzb(bArr, iZza23, zzvqVar);
                        zzxyVar5.zzag(zzwh.zzv(zzvqVar.zzchk));
                    }
                    if (iZza23 == i29) {
                        return iZza23;
                    }
                    throw zzxk.zzve();
                }
                if (i5 == 0) {
                    zzxy zzxyVar6 = (zzxy) zzxlVar;
                    int iZzb3 = zzvr.zzb(bArr, i9, zzvqVar);
                    zzxyVar6.zzag(zzwh.zzv(zzvqVar.zzchk));
                    while (iZzb3 < i2) {
                        int iZza24 = zzvr.zza(bArr, iZzb3, zzvqVar);
                        if (i3 != zzvqVar.zzchj) {
                            return iZzb3;
                        }
                        iZzb3 = zzvr.zzb(bArr, iZza24, zzvqVar);
                        zzxyVar6.zzag(zzwh.zzv(zzvqVar.zzchk));
                    }
                    return iZzb3;
                }
                return i9;
            case 49:
                if (i5 == 3) {
                    zzze zzzeVarZzdt = zzdt(i6);
                    int i30 = (i3 & (-8)) | 4;
                    int iZza25 = zzvr.zza(zzzeVarZzdt, bArr, i, i2, i30, zzvqVar);
                    byte[] bArr2 = bArr;
                    int i31 = i2;
                    int i32 = i30;
                    zzvq zzvqVar2 = zzvqVar;
                    zzxlVar.add(zzvqVar2.zzchl);
                    while (iZza25 < i31) {
                        int iZza26 = zzvr.zza(bArr2, iZza25, zzvqVar2);
                        if (i3 != zzvqVar2.zzchj) {
                            return iZza25;
                        }
                        byte[] bArr3 = bArr2;
                        int i33 = i32;
                        int i34 = i31;
                        zzvq zzvqVar3 = zzvqVar2;
                        iZza25 = zzvr.zza(zzzeVarZzdt, bArr3, iZza26, i34, i33, zzvqVar3);
                        zzxlVar.add(zzvqVar3.zzchl);
                        i32 = i33;
                        bArr2 = bArr3;
                        i31 = i34;
                        zzvqVar2 = zzvqVar3;
                    }
                    return iZza25;
                }
            default:
                return i;
        }
    }

    private final <K, V> int zza(T t, byte[] bArr, int i, int i2, int i3, long j, zzvq zzvqVar) throws IOException {
        byte[] bArr2;
        zzvq zzvqVar2;
        int i4;
        Unsafe unsafe = zzcnz;
        Object objZzdu = zzdu(i3);
        Object object = unsafe.getObject(t, j);
        if (this.zzcoq.zzx(object)) {
            Object objZzz = this.zzcoq.zzz(objZzdu);
            this.zzcoq.zzd(objZzz, object);
            unsafe.putObject(t, j, objZzz);
            object = objZzz;
        }
        zzyf<?, ?> zzyfVarZzv = this.zzcoq.zzv(objZzdu);
        Map<?, ?> mapZzu = this.zzcoq.zzu(object);
        int iZza = zzvr.zza(bArr, i, zzvqVar);
        int i5 = zzvqVar.zzchj;
        if (i5 < 0 || i5 > i2 - iZza) {
            throw zzxk.zzve();
        }
        int i6 = i5 + iZza;
        K k = zzyfVarZzv.zzcnt;
        V v = zzyfVarZzv.zzcnv;
        while (iZza < i6) {
            int iZza2 = iZza + 1;
            int i7 = bArr[iZza];
            if (i7 < 0) {
                iZza2 = zzvr.zza(i7, bArr, iZza2, zzvqVar);
                i7 = zzvqVar.zzchj;
            }
            int i8 = iZza2;
            int i9 = i7 >>> 3;
            int i10 = i7 & 7;
            if (i9 == 1) {
                bArr2 = bArr;
                int i11 = i2;
                zzvqVar2 = zzvqVar;
                if (i10 == zzyfVarZzv.zzcns.zzxj()) {
                    i4 = i11;
                    iZza = zza(bArr2, i8, i4, zzyfVarZzv.zzcns, (Class<?>) null, zzvqVar2);
                    k = zzvqVar2.zzchl;
                } else {
                    i4 = i11;
                }
                bArr = bArr2;
                i2 = i4;
                zzvqVar = zzvqVar2;
            } else if (i9 == 2 && i10 == zzyfVarZzv.zzcnu.zzxj()) {
                byte[] bArr3 = bArr;
                int i12 = i2;
                zzvq zzvqVar3 = zzvqVar;
                iZza = zza(bArr3, i8, i12, zzyfVarZzv.zzcnu, zzyfVarZzv.zzcnv.getClass(), zzvqVar3);
                v = (V) zzvqVar3.zzchl;
                i2 = i12;
                bArr = bArr3;
            } else {
                bArr2 = bArr;
                i4 = i2;
                zzvqVar2 = zzvqVar;
            }
            iZza = zzvr.zza(i7, bArr2, i8, i4, zzvqVar2);
            k = k;
            bArr = bArr2;
            i2 = i4;
            zzvqVar = zzvqVar2;
        }
        if (iZza != i6) {
            throw zzxk.zzvi();
        }
        mapZzu.put(k, v);
        return i6;
    }

    private final int zza(T t, byte[] bArr, int i, int i2, int i3, int i4, int i5, int i6, int i7, long j, int i8, zzvq zzvqVar) throws IOException {
        int i9;
        int i10;
        int iZzb;
        Object object;
        Unsafe unsafe = zzcnz;
        long j2 = this.zzcoa[i8 + 2] & 1048575;
        switch (i7) {
            case 51:
                i9 = i;
                if (i5 != 1) {
                    return i9;
                }
                unsafe.putObject(t, j, Double.valueOf(zzvr.zzc(bArr, i)));
                iZzb = i9 + 8;
                unsafe.putInt(t, j2, i4);
                return iZzb;
            case 52:
                i10 = i;
                if (i5 != 5) {
                    return i10;
                }
                unsafe.putObject(t, j, Float.valueOf(zzvr.zzd(bArr, i)));
                iZzb = i10 + 4;
                unsafe.putInt(t, j2, i4);
                return iZzb;
            case 53:
            case 54:
                if (i5 != 0) {
                    return i;
                }
                iZzb = zzvr.zzb(bArr, i, zzvqVar);
                unsafe.putObject(t, j, Long.valueOf(zzvqVar.zzchk));
                unsafe.putInt(t, j2, i4);
                return iZzb;
            case 55:
            case 62:
                if (i5 != 0) {
                    return i;
                }
                iZzb = zzvr.zza(bArr, i, zzvqVar);
                unsafe.putObject(t, j, Integer.valueOf(zzvqVar.zzchj));
                unsafe.putInt(t, j2, i4);
                return iZzb;
            case 56:
            case 65:
                i9 = i;
                if (i5 != 1) {
                    return i9;
                }
                unsafe.putObject(t, j, Long.valueOf(zzvr.zzb(bArr, i)));
                iZzb = i9 + 8;
                unsafe.putInt(t, j2, i4);
                return iZzb;
            case 57:
            case 64:
                i10 = i;
                if (i5 != 5) {
                    return i10;
                }
                unsafe.putObject(t, j, Integer.valueOf(zzvr.zza(bArr, i)));
                iZzb = i10 + 4;
                unsafe.putInt(t, j2, i4);
                return iZzb;
            case 58:
                if (i5 != 0) {
                    return i;
                }
                iZzb = zzvr.zzb(bArr, i, zzvqVar);
                unsafe.putObject(t, j, Boolean.valueOf(zzvqVar.zzchk != 0));
                unsafe.putInt(t, j2, i4);
                return iZzb;
            case 59:
                if (i5 != 2) {
                    return i;
                }
                int iZza = zzvr.zza(bArr, i, zzvqVar);
                int i11 = zzvqVar.zzchj;
                if (i11 == 0) {
                    unsafe.putObject(t, j, "");
                } else {
                    if ((i6 & GroupFlagsKt.HasMovableContentFlag) != 0 && !zzaaf.zzf(bArr, iZza, iZza + i11)) {
                        throw zzxk.zzvj();
                    }
                    unsafe.putObject(t, j, new String(bArr, iZza, i11, zzxd.UTF_8));
                    iZza += i11;
                }
                unsafe.putInt(t, j2, i4);
                return iZza;
            case 60:
                if (i5 != 2) {
                    return i;
                }
                int iZza2 = zzvr.zza(zzdt(i8), bArr, i, i2, zzvqVar);
                object = unsafe.getInt(t, j2) == i4 ? unsafe.getObject(t, j) : null;
                if (object == null) {
                    unsafe.putObject(t, j, zzvqVar.zzchl);
                } else {
                    unsafe.putObject(t, j, zzxd.zzc(object, zzvqVar.zzchl));
                }
                unsafe.putInt(t, j2, i4);
                return iZza2;
            case 61:
                if (i5 != 2) {
                    return i;
                }
                iZzb = zzvr.zze(bArr, i, zzvqVar);
                unsafe.putObject(t, j, zzvqVar.zzchl);
                unsafe.putInt(t, j2, i4);
                return iZzb;
            case 63:
                if (i5 != 0) {
                    return i;
                }
                int iZza3 = zzvr.zza(bArr, i, zzvqVar);
                int i12 = zzvqVar.zzchj;
                zzxe zzxeVarZzdv = zzdv(i8);
                if (zzxeVarZzdv == null || zzxeVarZzdv.zzb(i12)) {
                    unsafe.putObject(t, j, Integer.valueOf(i12));
                    iZzb = iZza3;
                    unsafe.putInt(t, j2, i4);
                    return iZzb;
                }
                zzab(t).zzb(i3, Long.valueOf(i12));
                return iZza3;
            case 66:
                if (i5 != 0) {
                    return i;
                }
                iZzb = zzvr.zza(bArr, i, zzvqVar);
                unsafe.putObject(t, j, Integer.valueOf(zzwh.zzda(zzvqVar.zzchj)));
                unsafe.putInt(t, j2, i4);
                return iZzb;
            case 67:
                if (i5 != 0) {
                    return i;
                }
                iZzb = zzvr.zzb(bArr, i, zzvqVar);
                unsafe.putObject(t, j, Long.valueOf(zzwh.zzv(zzvqVar.zzchk)));
                unsafe.putInt(t, j2, i4);
                return iZzb;
            case 68:
                if (i5 == 3) {
                    iZzb = zzvr.zza(zzdt(i8), bArr, i, i2, (i3 & (-8)) | 4, zzvqVar);
                    object = unsafe.getInt(t, j2) == i4 ? unsafe.getObject(t, j) : null;
                    if (object == null) {
                        unsafe.putObject(t, j, zzvqVar.zzchl);
                    } else {
                        unsafe.putObject(t, j, zzxd.zzc(object, zzvqVar.zzchl));
                    }
                    unsafe.putInt(t, j2, i4);
                    return iZzb;
                }
            default:
                return i;
        }
    }

    private final zzze zzdt(int i) {
        int i2 = (i / 3) << 1;
        zzze zzzeVar = (zzze) this.zzcob[i2];
        if (zzzeVar != null) {
            return zzzeVar;
        }
        zzze<T> zzzeVarZzl = zzyz.zzwh().zzl((Class) this.zzcob[i2 + 1]);
        this.zzcob[i2] = zzzeVarZzl;
        return zzzeVarZzl;
    }

    private final Object zzdu(int i) {
        return this.zzcob[(i / 3) << 1];
    }

    private final zzxe zzdv(int i) {
        return (zzxe) this.zzcob[((i / 3) << 1) + 1];
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 12601. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    final int zza(T r27, byte[] r28, int r29, int r30, int r31, com.google.android.gms.internal.firebase_ml.zzvq r32) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 1260
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.firebase_ml.zzyo.zza(java.lang.Object, byte[], int, int, int, com.google.android.gms.internal.firebase_ml.zzvq):int");
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:25:0x0088. Please report as an issue. */
    @Override // com.google.android.gms.internal.firebase_ml.zzze
    public final void zza(T t, byte[] bArr, int i, int i2, zzvq zzvqVar) throws IOException {
        int iZzdy;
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
        zzvqVar = zzvqVar;
        if (this.zzcoh) {
            Unsafe unsafe2 = zzcnz;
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
                    iZza = zzvr.zza(i18, bArr2, iZza, zzvqVar);
                    i18 = zzvqVar.zzchj;
                }
                int i19 = iZza;
                i14 = i18 >>> 3;
                int i20 = i18 & 7;
                if (i14 > i14) {
                    iZzdy = this.zzt(i14, i15 / 3);
                } else {
                    iZzdy = this.zzdy(i14);
                }
                if (iZzdy == i13) {
                    t2 = t3;
                    unsafe = unsafe2;
                    i3 = i18;
                    i4 = i14;
                    i5 = 0;
                } else {
                    int[] iArr = this.zzcoa;
                    int i21 = iArr[iZzdy + 1];
                    int i22 = (i21 & 267386880) >>> 20;
                    int i23 = i18;
                    int i24 = iZzdy;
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
                                    zzaac.zza(t3, j, zzvr.zzc(bArr2, i19));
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
                                    zzaac.zza((Object) t3, j, zzvr.zzd(bArr2, i19));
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
                                    int iZzb2 = zzvr.zzb(bArr2, i19, zzvqVar);
                                    Unsafe unsafe3 = unsafe2;
                                    T t4 = t3;
                                    unsafe3.putLong(t4, j, zzvqVar.zzchk);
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
                                    int iZza2 = zzvr.zza(bArr2, i19, zzvqVar);
                                    unsafe2.putInt(t3, j, zzvqVar.zzchj);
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
                                    unsafe4.putLong(t5, j, zzvr.zzb(bArr2, i19));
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
                                    unsafe2.putInt(t3, j, zzvr.zza(bArr2, i19));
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
                                    iZzb = zzvr.zzb(bArr2, i19, zzvqVar);
                                    zzaac.zza(t3, j, zzvqVar.zzchk != 0);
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
                                        iZzb = zzvr.zzc(bArr2, i19, zzvqVar);
                                    } else {
                                        iZzb = zzvr.zzd(bArr2, i19, zzvqVar);
                                    }
                                    unsafe2.putObject(t3, j, zzvqVar.zzchl);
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
                                    iZzb = zzvr.zza(this.zzdt(i11), bArr2, i19, i12, zzvqVar);
                                    Object object = unsafe2.getObject(t3, j);
                                    if (object == null) {
                                        unsafe2.putObject(t3, j, zzvqVar.zzchl);
                                    } else {
                                        unsafe2.putObject(t3, j, zzxd.zzc(object, zzvqVar.zzchl));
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
                                    iZzb = zzvr.zze(bArr2, i19, zzvqVar);
                                    unsafe2.putObject(t3, j, zzvqVar.zzchl);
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
                                    iZzb = zzvr.zza(bArr2, i19, zzvqVar);
                                    unsafe2.putInt(t3, j, zzvqVar.zzchj);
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
                                    iZzb = zzvr.zza(bArr2, i19, zzvqVar);
                                    unsafe2.putInt(t3, j, zzwh.zzda(zzvqVar.zzchj));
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
                                    int iZzb3 = zzvr.zzb(bArr2, i19, zzvqVar);
                                    Unsafe unsafe5 = unsafe2;
                                    T t6 = t3;
                                    i11 = i24;
                                    unsafe5.putLong(t6, j, zzwh.zzv(zzvqVar.zzchk));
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
                                int iZza3 = this.zza(t, bArr, i6, i2, i23 == true ? 1 : 0, i14, i20, i5, i21, i22, j, zzvqVar);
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
                                        int iZza4 = zza(t, bArr, i6, i2, i5, j, zzvqVar);
                                        if (iZza4 == i6) {
                                            i5 = i5;
                                            i19 = iZza4;
                                        } else {
                                            i5 = i5;
                                            this = this;
                                            t3 = t;
                                            bArr2 = bArr;
                                            zzvqVar = zzvqVar;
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
                                    int iZza5 = zza(t, bArr, i6, i2, i10 == true ? 1 : 0, i4, i20, i21, i22, j, i5, zzvqVar);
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
                            zzxl zzxlVarZzcv = (zzxl) unsafe2.getObject(t3, j);
                            if (!zzxlVarZzcv.zztl()) {
                                int size = zzxlVarZzcv.size();
                                zzxlVarZzcv = zzxlVarZzcv.zzcv(size == 0 ? 10 : size << 1);
                                unsafe2.putObject(t3, j, zzxlVarZzcv);
                            }
                            int iZza6 = zzvr.zza(this.zzdt(i5), i23 == true ? 1 : 0, bArr2, i19, i2, zzxlVarZzcv, zzvqVar);
                            bArr2 = bArr;
                            zzvqVar = zzvqVar;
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
                int iZza7 = zzvr.zza(i3 == true ? 1 : 0, bArr, i19, i2, zzab(t2), zzvqVar);
                bArr2 = bArr;
                zzvqVar = zzvqVar;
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
                throw zzxk.zzvi();
            }
            return;
        }
        zza(t3, bArr, i, i12, 0, zzvqVar);
    }

    @Override // com.google.android.gms.internal.firebase_ml.zzze
    public final void zzq(T t) {
        int i;
        int[] iArr;
        int i2 = this.zzcok;
        while (true) {
            i = this.zzcol;
            iArr = this.zzcoj;
            if (i2 >= i) {
                break;
            }
            long jZzdw = zzdw(iArr[i2]) & 1048575;
            Object objZzp = zzaac.zzp(t, jZzdw);
            if (objZzp != null) {
                zzaac.zza(t, jZzdw, this.zzcoq.zzy(objZzp));
            }
            i2++;
        }
        int length = iArr.length;
        while (i < length) {
            this.zzcon.zzb(t, this.zzcoj[i]);
            i++;
        }
        this.zzcoo.zzq(t);
        if (this.zzcof) {
            this.zzcop.zzq(t);
        }
    }

    private final <K, V, UT, UB> UB zza(int i, int i2, Map<K, V> map, zzxe zzxeVar, UB ub, zzzw<UT, UB> zzzwVar) {
        zzyf<?, ?> zzyfVarZzv = this.zzcoq.zzv(zzdu(i));
        Iterator<Map.Entry<K, V>> it = map.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<K, V> next = it.next();
            if (!zzxeVar.zzb(((Integer) next.getValue()).intValue())) {
                if (ub == null) {
                    ub = zzzwVar.zzwy();
                }
                zzwd zzwdVarZzcy = zzvv.zzcy(zzyc.zza(zzyfVarZzv, next.getKey(), next.getValue()));
                try {
                    zzyc.zza(zzwdVarZzcy.zztw(), zzyfVarZzv, next.getKey(), next.getValue());
                    zzzwVar.zza(ub, i2, zzwdVarZzcy.zztv());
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
    /* JADX WARN: Type inference failed for: r15v21, types: [com.google.android.gms.internal.firebase_ml.zzze] */
    /* JADX WARN: Type inference failed for: r15v24 */
    /* JADX WARN: Type inference failed for: r15v25 */
    /* JADX WARN: Type inference failed for: r15v7, types: [com.google.android.gms.internal.firebase_ml.zzze] */
    @Override // com.google.android.gms.internal.firebase_ml.zzze
    public final boolean zzac(T t) {
        int i;
        int i2;
        zzyo<T> zzyoVar;
        T t2;
        List list;
        ?? Zzdt;
        int i3;
        int i4 = 1048575;
        int i5 = 0;
        int i6 = 0;
        while (i5 < this.zzcok) {
            int i7 = this.zzcoj[i5];
            int i8 = this.zzcoa[i7];
            int iZzdw = this.zzdw(i7);
            int i9 = this.zzcoa[i7 + 2];
            int i10 = i9 & 1048575;
            int i11 = 1 << (i9 >>> 20);
            if (i10 != i4) {
                if (i10 != 1048575) {
                    i6 = zzcnz.getInt(t, i10);
                }
                i2 = i6;
                i = i10;
            } else {
                i = i4;
                i2 = i6;
            }
            if ((268435456 & iZzdw) != 0) {
                zzyoVar = this;
                t2 = t;
                if (!zzyoVar.zza(t2, i7, i, i2, i11)) {
                    return false;
                }
            } else {
                zzyoVar = this;
                t2 = t;
            }
            int i12 = (267386880 & iZzdw) >>> 20;
            if (i12 == 9 || i12 == 17) {
                if (zzyoVar.zza(t2, i7, i, i2, i11) && !zza(t2, iZzdw, zzyoVar.zzdt(i7))) {
                    return false;
                }
            } else if (i12 == 27) {
                list = (List) zzaac.zzp(t2, iZzdw & 1048575);
                if (list.isEmpty()) {
                    continue;
                } else {
                    Zzdt = zzyoVar.zzdt(i7);
                    for (i3 = 0; i3 < list.size(); i3++) {
                        if (!Zzdt.zzac(list.get(i3))) {
                            return false;
                        }
                    }
                }
            } else if (i12 == 60 || i12 == 68) {
                if (zzyoVar.zza(t2, i8, i7) && !zza(t2, iZzdw, zzyoVar.zzdt(i7))) {
                    return false;
                }
            } else if (i12 == 49) {
                list = (List) zzaac.zzp(t2, iZzdw & 1048575);
                if (list.isEmpty()) {
                    Zzdt = zzyoVar.zzdt(i7);
                    while (i3 < list.size()) {
                        if (!Zzdt.zzac(list.get(i3))) {
                            return false;
                        }
                    }
                } else {
                    continue;
                }
            } else if (i12 != 50) {
                continue;
            } else {
                Map<?, ?> mapZzw = zzyoVar.zzcoq.zzw(zzaac.zzp(t2, iZzdw & 1048575));
                if (mapZzw.isEmpty()) {
                    continue;
                } else if (zzyoVar.zzcoq.zzv(zzyoVar.zzdu(i7)).zzcnu.zzxi() == zzaaq.MESSAGE) {
                    ?? Zzl = 0;
                    for (Object obj : mapZzw.values()) {
                        if (Zzl == 0) {
                            Zzl = Zzl;
                            Zzl = zzyz.zzwh().zzl(obj.getClass());
                        }
                        Zzl = Zzl;
                        if (!Zzl.zzac(obj)) {
                            return false;
                        }
                    }
                } else {
                    continue;
                }
            }
            i5++;
            this = zzyoVar;
            t = t2;
            i4 = i;
            i6 = i2;
        }
        zzyo<T> zzyoVar2 = this;
        return !zzyoVar2.zzcof || zzyoVar2.zzcop.zzo(t).isInitialized();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static boolean zza(Object obj, int i, zzze zzzeVar) {
        return zzzeVar.zzac(zzaac.zzp(obj, i & 1048575));
    }

    private static void zza(int i, Object obj, zzaat zzaatVar) throws IOException {
        if (obj instanceof String) {
            zzaatVar.zzb(i, (String) obj);
        } else {
            zzaatVar.zza(i, (zzvv) obj);
        }
    }

    private final int zzdw(int i) {
        return this.zzcoa[i + 1];
    }

    private final int zzdx(int i) {
        return this.zzcoa[i + 2];
    }

    private static <T> double zzf(T t, long j) {
        return ((Double) zzaac.zzp(t, j)).doubleValue();
    }

    private static <T> float zzg(T t, long j) {
        return ((Float) zzaac.zzp(t, j)).floatValue();
    }

    private static <T> int zzh(T t, long j) {
        return ((Integer) zzaac.zzp(t, j)).intValue();
    }

    private static <T> long zzi(T t, long j) {
        return ((Long) zzaac.zzp(t, j)).longValue();
    }

    private static <T> boolean zzj(T t, long j) {
        return ((Boolean) zzaac.zzp(t, j)).booleanValue();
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
        int iZzdx = zzdx(i);
        long j = iZzdx & 1048575;
        if (j != 1048575) {
            return ((1 << (iZzdx >>> 20)) & zzaac.zzk(t, j)) != 0;
        }
        int iZzdw = zzdw(i);
        long j2 = iZzdw & 1048575;
        switch ((iZzdw & 267386880) >>> 20) {
            case 0:
                return zzaac.zzo(t, j2) != 0.0d;
            case 1:
                return zzaac.zzn(t, j2) != 0.0f;
            case 2:
                return zzaac.zzl(t, j2) != 0;
            case 3:
                return zzaac.zzl(t, j2) != 0;
            case 4:
                return zzaac.zzk(t, j2) != 0;
            case 5:
                return zzaac.zzl(t, j2) != 0;
            case 6:
                return zzaac.zzk(t, j2) != 0;
            case 7:
                return zzaac.zzm(t, j2);
            case 8:
                Object objZzp = zzaac.zzp(t, j2);
                if (objZzp instanceof String) {
                    return !((String) objZzp).isEmpty();
                }
                if (objZzp instanceof zzvv) {
                    return !zzvv.zzchp.equals(objZzp);
                }
                throw new IllegalArgumentException();
            case 9:
                return zzaac.zzp(t, j2) != null;
            case 10:
                return !zzvv.zzchp.equals(zzaac.zzp(t, j2));
            case 11:
                return zzaac.zzk(t, j2) != 0;
            case 12:
                return zzaac.zzk(t, j2) != 0;
            case 13:
                return zzaac.zzk(t, j2) != 0;
            case 14:
                return zzaac.zzl(t, j2) != 0;
            case 15:
                return zzaac.zzk(t, j2) != 0;
            case 16:
                return zzaac.zzl(t, j2) != 0;
            case 17:
                return zzaac.zzp(t, j2) != null;
            default:
                throw new IllegalArgumentException();
        }
    }

    private final void zzb(T t, int i) {
        int iZzdx = zzdx(i);
        long j = 1048575 & iZzdx;
        if (j == 1048575) {
            return;
        }
        zzaac.zza((Object) t, j, (1 << (iZzdx >>> 20)) | zzaac.zzk(t, j));
    }

    private final boolean zza(T t, int i, int i2) {
        return zzaac.zzk(t, (long) (zzdx(i2) & 1048575)) == i;
    }

    private final void zzb(T t, int i, int i2) {
        zzaac.zza((Object) t, zzdx(i2) & 1048575, i);
    }

    private final int zzdy(int i) {
        if (i < this.zzcoc || i > this.zzcod) {
            return -1;
        }
        return zzu(i, 0);
    }

    private final int zzt(int i, int i2) {
        if (i < this.zzcoc || i > this.zzcod) {
            return -1;
        }
        return zzu(i, i2);
    }

    private final int zzu(int i, int i2) {
        int length = (this.zzcoa.length / 3) - 1;
        while (i2 <= length) {
            int i3 = (length + i2) >>> 1;
            int i4 = i3 * 3;
            int i5 = this.zzcoa[i4];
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
