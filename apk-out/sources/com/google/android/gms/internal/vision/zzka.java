package com.google.android.gms.internal.vision;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'zzaca' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:422)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:351)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:153)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.0.2 */
/* JADX INFO: loaded from: classes7.dex */
public class zzka {
    public static final zzka zzabs;
    public static final zzka zzabt;
    public static final zzka zzabu;
    public static final zzka zzabv;
    public static final zzka zzabw;
    public static final zzka zzabx;
    public static final zzka zzaby;
    public static final zzka zzabz;
    public static final zzka zzaca;
    public static final zzka zzacb;
    public static final zzka zzacc;
    public static final zzka zzacd;
    public static final zzka zzace;
    public static final zzka zzacf;
    public static final zzka zzacg;
    public static final zzka zzach;
    public static final zzka zzaci;
    public static final zzka zzacj;
    private static final /* synthetic */ zzka[] zzacm;
    private final zzkd zzack;
    private final int zzacl;

    public static zzka[] values() {
        return (zzka[]) zzacm.clone();
    }

    private zzka(String str, int i, zzkd zzkdVar, int i2) {
        super(str, i);
        this.zzack = zzkdVar;
        this.zzacl = i2;
    }

    public final zzkd zzip() {
        return this.zzack;
    }

    public final int zziq() {
        return this.zzacl;
    }

    /* synthetic */ zzka(String str, int i, zzkd zzkdVar, int i2, zzjx zzjxVar) {
        this(str, i, zzkdVar, i2);
    }

    static {
        zzka zzkaVar = new zzka("DOUBLE", 0, zzkd.DOUBLE, 1);
        zzabs = zzkaVar;
        zzka zzkaVar2 = new zzka("FLOAT", 1, zzkd.FLOAT, 5);
        zzabt = zzkaVar2;
        final int i = 2;
        zzka zzkaVar3 = new zzka("INT64", 2, zzkd.LONG, 0);
        zzabu = zzkaVar3;
        final int i2 = 3;
        zzka zzkaVar4 = new zzka("UINT64", 3, zzkd.LONG, 0);
        zzabv = zzkaVar4;
        zzka zzkaVar5 = new zzka("INT32", 4, zzkd.INT, 0);
        zzabw = zzkaVar5;
        zzka zzkaVar6 = new zzka("FIXED64", 5, zzkd.LONG, 1);
        zzabx = zzkaVar6;
        zzka zzkaVar7 = new zzka("FIXED32", 6, zzkd.INT, 5);
        zzaby = zzkaVar7;
        zzka zzkaVar8 = new zzka("BOOL", 7, zzkd.BOOLEAN, 0);
        zzabz = zzkaVar8;
        final zzkd zzkdVar = zzkd.STRING;
        final String str = "STRING";
        final int i3 = 8;
        zzka zzkaVar9 = new zzka(str, i3, zzkdVar, i) { // from class: com.google.android.gms.internal.vision.zzjz
            {
                int i4 = 2;
                zzjx zzjxVar = null;
                int i5 = 8;
            }
        };
        zzaca = zzkaVar9;
        final zzkd zzkdVar2 = zzkd.MESSAGE;
        final String str2 = "GROUP";
        final int i4 = 9;
        zzka zzkaVar10 = new zzka(str2, i4, zzkdVar2, i2) { // from class: com.google.android.gms.internal.vision.zzkc
            {
                int i5 = 3;
                zzjx zzjxVar = null;
                int i6 = 9;
            }
        };
        zzacb = zzkaVar10;
        final zzkd zzkdVar3 = zzkd.MESSAGE;
        final String str3 = "MESSAGE";
        final int i5 = 10;
        zzka zzkaVar11 = new zzka(str3, i5, zzkdVar3, i) { // from class: com.google.android.gms.internal.vision.zzkb
            {
                int i6 = 2;
                zzjx zzjxVar = null;
                int i7 = 10;
            }
        };
        zzacc = zzkaVar11;
        final zzkd zzkdVar4 = zzkd.BYTE_STRING;
        final String str4 = "BYTES";
        final int i6 = 11;
        zzka zzkaVar12 = new zzka(str4, i6, zzkdVar4, i) { // from class: com.google.android.gms.internal.vision.zzke
            {
                int i7 = 2;
                zzjx zzjxVar = null;
                int i8 = 11;
            }
        };
        zzacd = zzkaVar12;
        zzka zzkaVar13 = new zzka("UINT32", 12, zzkd.INT, 0);
        zzace = zzkaVar13;
        zzka zzkaVar14 = new zzka("ENUM", 13, zzkd.ENUM, 0);
        zzacf = zzkaVar14;
        zzka zzkaVar15 = new zzka("SFIXED32", 14, zzkd.INT, 5);
        zzacg = zzkaVar15;
        zzka zzkaVar16 = new zzka("SFIXED64", 15, zzkd.LONG, 1);
        zzach = zzkaVar16;
        zzka zzkaVar17 = new zzka("SINT32", 16, zzkd.INT, 0);
        zzaci = zzkaVar17;
        zzka zzkaVar18 = new zzka("SINT64", 17, zzkd.LONG, 0);
        zzacj = zzkaVar18;
        zzacm = new zzka[]{zzkaVar, zzkaVar2, zzkaVar3, zzkaVar4, zzkaVar5, zzkaVar6, zzkaVar7, zzkaVar8, zzkaVar9, zzkaVar10, zzkaVar11, zzkaVar12, zzkaVar13, zzkaVar14, zzkaVar15, zzkaVar16, zzkaVar17, zzkaVar18};
    }
}
