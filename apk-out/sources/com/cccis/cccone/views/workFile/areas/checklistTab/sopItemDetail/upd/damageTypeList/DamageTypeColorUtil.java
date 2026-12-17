package com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.upd.damageTypeList;

import android.content.Context;
import com.cccis.cccone.R;
import com.cccis.cccone.p002domainobjects.DamageType;
import com.cccis.framework.core.android.tools.ColorResCache;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DamageTypeViews.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0007R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/checklistTab/sopItemDetail/upd/damageTypeList/DamageTypeColorUtil;", "", "ctx", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "colorForDamageType", "", "damageType", "Lcom/cccis/cccone/domainobjects/DamageType;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class DamageTypeColorUtil {
    public static final int $stable = 8;
    private final Context ctx;

    /* JADX INFO: compiled from: DamageTypeViews.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[DamageType.values().length];
            try {
                iArr[DamageType.Chip.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[DamageType.Broken.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[DamageType.Dent.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[DamageType.Rust.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[DamageType.Scratch.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[DamageType.SunFade.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[DamageType.MissingPart.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[DamageType.LooseMoulding.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[DamageType.Unknown.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public DamageTypeColorUtil(Context ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        this.ctx = ctx;
    }

    public final int colorForDamageType(DamageType damageType) {
        Intrinsics.checkNotNullParameter(damageType, "damageType");
        switch (WhenMappings.$EnumSwitchMapping$0[damageType.ordinal()]) {
            case 1:
                return ColorResCache.INSTANCE.getOrResolve(this.ctx, R.color.damage_type_chip_background_color);
            case 2:
                return ColorResCache.INSTANCE.getOrResolve(this.ctx, R.color.damage_type_broken_background_color);
            case 3:
                return ColorResCache.INSTANCE.getOrResolve(this.ctx, R.color.damage_type_dent_background_color);
            case 4:
                return ColorResCache.INSTANCE.getOrResolve(this.ctx, R.color.damage_type_rust_background_color);
            case 5:
                return ColorResCache.INSTANCE.getOrResolve(this.ctx, R.color.damage_type_scratch_background_color);
            case 6:
                return ColorResCache.INSTANCE.getOrResolve(this.ctx, R.color.damage_type_sunfade_background_color);
            case 7:
                return ColorResCache.INSTANCE.getOrResolve(this.ctx, R.color.damage_type_missingpart_background_color);
            case 8:
                return ColorResCache.INSTANCE.getOrResolve(this.ctx, R.color.damage_type_loosemoulding_background_color);
            case 9:
                return 0;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }
}
