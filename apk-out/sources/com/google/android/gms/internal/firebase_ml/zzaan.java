package com.google.android.gms.internal.firebase_ml;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'zzcrm' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:422)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:351)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:153)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: compiled from: com.google.firebase:firebase-ml-common@@22.1.1 */
/* JADX INFO: loaded from: classes7.dex */
public class zzaan {
    public static final zzaan zzcre;
    public static final zzaan zzcrf;
    public static final zzaan zzcrg;
    public static final zzaan zzcrh;
    public static final zzaan zzcri;
    public static final zzaan zzcrj;
    public static final zzaan zzcrk;
    public static final zzaan zzcrl;
    public static final zzaan zzcrm;
    public static final zzaan zzcrn;
    public static final zzaan zzcro;
    public static final zzaan zzcrp;
    public static final zzaan zzcrq;
    public static final zzaan zzcrr;
    public static final zzaan zzcrs;
    public static final zzaan zzcrt;
    public static final zzaan zzcru;
    public static final zzaan zzcrv;
    private static final /* synthetic */ zzaan[] zzcry;
    private final zzaaq zzcrw;
    private final int zzcrx;

    public static zzaan[] values() {
        return (zzaan[]) zzcry.clone();
    }

    private zzaan(String str, int i, zzaaq zzaaqVar, int i2) {
        super(str, i);
        this.zzcrw = zzaaqVar;
        this.zzcrx = i2;
    }

    public final zzaaq zzxi() {
        return this.zzcrw;
    }

    public final int zzxj() {
        return this.zzcrx;
    }

    /* synthetic */ zzaan(String str, int i, zzaaq zzaaqVar, int i2, zzaak zzaakVar) {
        this(str, i, zzaaqVar, i2);
    }

    static {
        zzaan zzaanVar = new zzaan("DOUBLE", 0, zzaaq.DOUBLE, 1);
        zzcre = zzaanVar;
        zzaan zzaanVar2 = new zzaan("FLOAT", 1, zzaaq.FLOAT, 5);
        zzcrf = zzaanVar2;
        final int i = 2;
        zzaan zzaanVar3 = new zzaan("INT64", 2, zzaaq.LONG, 0);
        zzcrg = zzaanVar3;
        final int i2 = 3;
        zzaan zzaanVar4 = new zzaan("UINT64", 3, zzaaq.LONG, 0);
        zzcrh = zzaanVar4;
        zzaan zzaanVar5 = new zzaan("INT32", 4, zzaaq.INT, 0);
        zzcri = zzaanVar5;
        zzaan zzaanVar6 = new zzaan("FIXED64", 5, zzaaq.LONG, 1);
        zzcrj = zzaanVar6;
        zzaan zzaanVar7 = new zzaan("FIXED32", 6, zzaaq.INT, 5);
        zzcrk = zzaanVar7;
        zzaan zzaanVar8 = new zzaan("BOOL", 7, zzaaq.BOOLEAN, 0);
        zzcrl = zzaanVar8;
        final zzaaq zzaaqVar = zzaaq.STRING;
        final String str = "STRING";
        final int i3 = 8;
        zzaan zzaanVar9 = new zzaan(str, i3, zzaaqVar, i) { // from class: com.google.android.gms.internal.firebase_ml.zzaam
            {
                int i4 = 2;
                zzaak zzaakVar = null;
                int i5 = 8;
            }
        };
        zzcrm = zzaanVar9;
        final zzaaq zzaaqVar2 = zzaaq.MESSAGE;
        final String str2 = "GROUP";
        final int i4 = 9;
        zzaan zzaanVar10 = new zzaan(str2, i4, zzaaqVar2, i2) { // from class: com.google.android.gms.internal.firebase_ml.zzaap
            {
                int i5 = 3;
                zzaak zzaakVar = null;
                int i6 = 9;
            }
        };
        zzcrn = zzaanVar10;
        final zzaaq zzaaqVar3 = zzaaq.MESSAGE;
        final String str3 = "MESSAGE";
        final int i5 = 10;
        zzaan zzaanVar11 = new zzaan(str3, i5, zzaaqVar3, i) { // from class: com.google.android.gms.internal.firebase_ml.zzaao
            {
                int i6 = 2;
                zzaak zzaakVar = null;
                int i7 = 10;
            }
        };
        zzcro = zzaanVar11;
        final zzaaq zzaaqVar4 = zzaaq.BYTE_STRING;
        final String str4 = "BYTES";
        final int i6 = 11;
        zzaan zzaanVar12 = new zzaan(str4, i6, zzaaqVar4, i) { // from class: com.google.android.gms.internal.firebase_ml.zzaar
            {
                int i7 = 2;
                zzaak zzaakVar = null;
                int i8 = 11;
            }
        };
        zzcrp = zzaanVar12;
        zzaan zzaanVar13 = new zzaan("UINT32", 12, zzaaq.INT, 0);
        zzcrq = zzaanVar13;
        zzaan zzaanVar14 = new zzaan("ENUM", 13, zzaaq.ENUM, 0);
        zzcrr = zzaanVar14;
        zzaan zzaanVar15 = new zzaan("SFIXED32", 14, zzaaq.INT, 5);
        zzcrs = zzaanVar15;
        zzaan zzaanVar16 = new zzaan("SFIXED64", 15, zzaaq.LONG, 1);
        zzcrt = zzaanVar16;
        zzaan zzaanVar17 = new zzaan("SINT32", 16, zzaaq.INT, 0);
        zzcru = zzaanVar17;
        zzaan zzaanVar18 = new zzaan("SINT64", 17, zzaaq.LONG, 0);
        zzcrv = zzaanVar18;
        zzcry = new zzaan[]{zzaanVar, zzaanVar2, zzaanVar3, zzaanVar4, zzaanVar5, zzaanVar6, zzaanVar7, zzaanVar8, zzaanVar9, zzaanVar10, zzaanVar11, zzaanVar12, zzaanVar13, zzaanVar14, zzaanVar15, zzaanVar16, zzaanVar17, zzaanVar18};
    }
}
