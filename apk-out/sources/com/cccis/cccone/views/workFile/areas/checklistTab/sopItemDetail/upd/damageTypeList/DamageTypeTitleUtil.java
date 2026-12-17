package com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.upd.damageTypeList;

import com.cccis.cccone.constants.Strings;
import com.cccis.cccone.p002domainobjects.DamageType;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DamageTypeModels.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t¨\u0006\n"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/checklistTab/sopItemDetail/upd/damageTypeList/DamageTypeTitleUtil;", "", "<init>", "()V", "getDamageTypeString", "", "damageType", "Lcom/cccis/cccone/domainobjects/DamageType;", "useShortTitle", "", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class DamageTypeTitleUtil {
    public static final int $stable = 0;
    public static final DamageTypeTitleUtil INSTANCE = new DamageTypeTitleUtil();

    /* JADX INFO: compiled from: DamageTypeModels.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[DamageType.values().length];
            try {
                iArr[DamageType.Unknown.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[DamageType.Chip.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[DamageType.Broken.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[DamageType.Dent.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[DamageType.Rust.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[DamageType.Scratch.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[DamageType.SunFade.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[DamageType.MissingPart.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[DamageType.LooseMoulding.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private DamageTypeTitleUtil() {
    }

    public final String getDamageTypeString(DamageType damageType, boolean useShortTitle) {
        Intrinsics.checkNotNullParameter(damageType, "damageType");
        switch (WhenMappings.$EnumSwitchMapping$0[damageType.ordinal()]) {
            case 1:
                return useShortTitle ? "U" : Strings.UNKNOWN_STRING;
            case 2:
                return useShortTitle ? "C" : "Chip";
            case 3:
                return useShortTitle ? "B" : "Broken/Cracked";
            case 4:
                return useShortTitle ? "D" : "Dent/Ding";
            case 5:
                return useShortTitle ? "R" : "Rust";
            case 6:
                return useShortTitle ? "S" : "Scratch";
            case 7:
                return useShortTitle ? "F" : "Sun Fade";
            case 8:
                return useShortTitle ? "M" : "Missing Part";
            case 9:
                return useShortTitle ? "L" : "Loose Molding";
            default:
                throw new NoWhenBranchMatchedException();
        }
    }
}
