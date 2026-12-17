package com.cccis.cccone.app.ui.compose.component;

import androidx.compose.animation.core.AnimateAsStateKt;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.BoxWithConstraintsKt;
import androidx.compose.foundation.layout.BoxWithConstraintsScope;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.lazy.LazyDslKt;
import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.foundation.lazy.LazyListStateKt;
import androidx.compose.foundation.pager.PagerKt;
import androidx.compose.foundation.pager.PagerScope;
import androidx.compose.foundation.pager.PagerState;
import androidx.compose.foundation.pager.PagerStateKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotIntStateKt;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.composer.linkbuffer.GroupFlagsKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.profileinstaller.ProfileVerifier;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.internal.LockFreeTaskQueueCore;

/* JADX INFO: compiled from: ContinousHorizontalPager.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000^\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\u001aæ\u0001\u0010\u0002\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u0002H\u00040\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u0002H\u0004\u0012\u0004\u0012\u00020\b0\n2\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00030\n2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0011\u001a\u00020\u00122\b\b\u0002\u0010\u0013\u001a\u00020\r2\b\b\u0002\u0010\u0014\u001a\u00020\u00152\b\b\u0002\u0010\u0016\u001a\u00020\u00152\b\b\u0002\u0010\u0017\u001a\u00020\u00182\b\b\u0002\u0010\u0019\u001a\u00020\u001a2\b\b\u0002\u0010\u001b\u001a\u00020\u001a2\b\b\u0002\u0010\u001c\u001a\u00020\u00012\b\b\u0002\u0010\u001d\u001a\u00020\u001e2\u0017\u0010\u001f\u001a\u0013\u0012\u0004\u0012\u0002H\u0004\u0012\u0004\u0012\u00020\u00030\n¢\u0006\u0002\b H\u0007¢\u0006\u0004\b!\u0010\"\u001a\u0018\u0010#\u001a\u00020\u00012\u0006\u0010$\u001a\u00020\u00012\u0006\u0010%\u001a\u00020\u0001H\u0002\u001a \u0010&\u001a\u00020\u00012\f\u0010'\u001a\b\u0012\u0004\u0012\u00020\b0\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0002\u001a \u0010(\u001a\u00020\u00012\u0006\u0010)\u001a\u00020\u00012\u0006\u0010*\u001a\u00020\u00012\u0006\u0010%\u001a\u00020\u0001H\u0002\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000¨\u0006+²\u0006\f\u0010,\u001a\u0004\u0018\u00010\bX\u008a\u008e\u0002²\u0006\n\u0010-\u001a\u00020\u0001X\u008a\u008e\u0002²\u0006\n\u0010.\u001a\u00020\u001aX\u008a\u0084\u0002"}, d2 = {"CONTINOUS_HORIZONTAL_PAGER_VIRTUAL_PAGE_COUNT", "", "ContinousHorizontalPager", "", "T", FirebaseAnalytics.Param.ITEMS, "", "selectedItemKey", "", "itemKey", "Lkotlin/Function1;", "onSelectionChanged", "modifier", "Landroidx/compose/ui/Modifier;", "userScrollEnabled", "", "showPageIndexIndicator", "indicatorPlacement", "Lcom/cccis/cccone/app/ui/compose/component/CCCHorizontalPagerIndicatorPlacement;", "indicatorModifier", "indicatorDotSize", "Landroidx/compose/ui/unit/Dp;", "indicatorDotSpacing", "indicatorColor", "Landroidx/compose/ui/graphics/Color;", "selectedIndicatorAlpha", "", "unselectedIndicatorAlpha", "indicatorAnimationDurationMillis", "indicatorContentPadding", "Landroidx/compose/foundation/layout/PaddingValues;", "pageContent", "Landroidx/compose/runtime/Composable;", "ContinousHorizontalPager-x8gokBg", "(Ljava/util/List;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;ZZLcom/cccis/cccone/app/ui/compose/component/CCCHorizontalPagerIndicatorPlacement;Landroidx/compose/ui/Modifier;FFJFFILandroidx/compose/foundation/layout/PaddingValues;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;III)V", "actualPageIndex", "page", "itemCount", "initialVirtualPage", "itemKeys", "nearestVirtualPage", "currentPage", "targetActualPage", "androidApp", "currentSelectedItemKey", "currentPageIndex", "animatedAlpha"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class ContinousHorizontalPagerKt {
    private static final int CONTINOUS_HORIZONTAL_PAGER_VIRTUAL_PAGE_COUNT = Integer.MAX_VALUE;

    /* JADX INFO: compiled from: ContinousHorizontalPager.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[CCCHorizontalPagerIndicatorPlacement.values().length];
            try {
                iArr[CCCHorizontalPagerIndicatorPlacement.BelowPager.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[CCCHorizontalPagerIndicatorPlacement.OverlayBottomCenter.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    static final Unit ContinousHorizontalPager_x8gokBg$lambda$0(List list, String str, Function1 function1, Function1 function2, Modifier modifier, boolean z, boolean z2, CCCHorizontalPagerIndicatorPlacement cCCHorizontalPagerIndicatorPlacement, Modifier modifier2, float f, float f2, long j, float f3, float f4, int i, PaddingValues paddingValues, Function3 function3, int i2, int i3, int i4, Composer composer, int i5) {
        m10680ContinousHorizontalPagerx8gokBg(list, str, function1, function2, modifier, z, z2, cCCHorizontalPagerIndicatorPlacement, modifier2, f, f2, j, f3, f4, i, paddingValues, function3, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1), RecomposeScopeImplKt.updateChangedFlags(i3), i4);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int ContinousHorizontalPager_x8gokBg$lambda$1$0(int i) {
        return i;
    }

    static final Unit ContinousHorizontalPager_x8gokBg$lambda$10(List list, String str, Function1 function1, Function1 function2, Modifier modifier, boolean z, boolean z2, CCCHorizontalPagerIndicatorPlacement cCCHorizontalPagerIndicatorPlacement, Modifier modifier2, float f, float f2, long j, float f3, float f4, int i, PaddingValues paddingValues, Function3 function3, int i2, int i3, int i4, Composer composer, int i5) {
        m10680ContinousHorizontalPagerx8gokBg(list, str, function1, function2, modifier, z, z2, cCCHorizontalPagerIndicatorPlacement, modifier2, f, f2, j, f3, f4, i, paddingValues, function3, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1), RecomposeScopeImplKt.updateChangedFlags(i3), i4);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x014d  */
    /* JADX WARN: Code duplicated, block: B:103:0x0157  */
    /* JADX WARN: Code duplicated, block: B:104:0x015a  */
    /* JADX WARN: Code duplicated, block: B:106:0x015f  */
    /* JADX WARN: Code duplicated, block: B:109:0x0169  */
    /* JADX WARN: Code duplicated, block: B:110:0x016e  */
    /* JADX WARN: Code duplicated, block: B:112:0x0172  */
    /* JADX WARN: Code duplicated, block: B:114:0x017c  */
    /* JADX WARN: Code duplicated, block: B:115:0x017f  */
    /* JADX WARN: Code duplicated, block: B:117:0x0184  */
    /* JADX WARN: Code duplicated, block: B:120:0x018e  */
    /* JADX WARN: Code duplicated, block: B:121:0x0191  */
    /* JADX WARN: Code duplicated, block: B:123:0x0197  */
    /* JADX WARN: Code duplicated, block: B:125:0x019f  */
    /* JADX WARN: Code duplicated, block: B:127:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:130:0x01b0  */
    /* JADX WARN: Code duplicated, block: B:131:0x01b3  */
    /* JADX WARN: Code duplicated, block: B:133:0x01b9  */
    /* JADX WARN: Code duplicated, block: B:135:0x01c1  */
    /* JADX WARN: Code duplicated, block: B:137:0x01c8  */
    /* JADX WARN: Code duplicated, block: B:140:0x01d2  */
    /* JADX WARN: Code duplicated, block: B:141:0x01d9  */
    /* JADX WARN: Code duplicated, block: B:143:0x01df  */
    /* JADX WARN: Code duplicated, block: B:146:0x01e8  */
    /* JADX WARN: Code duplicated, block: B:148:0x01ed  */
    /* JADX WARN: Code duplicated, block: B:151:0x01f8  */
    /* JADX WARN: Code duplicated, block: B:152:0x01fd  */
    /* JADX WARN: Code duplicated, block: B:154:0x0203  */
    /* JADX WARN: Code duplicated, block: B:156:0x0209  */
    /* JADX WARN: Code duplicated, block: B:157:0x020c  */
    /* JADX WARN: Code duplicated, block: B:161:0x0214  */
    /* JADX WARN: Code duplicated, block: B:163:0x021a  */
    /* JADX WARN: Code duplicated, block: B:164:0x021d  */
    /* JADX WARN: Code duplicated, block: B:168:0x022f  */
    /* JADX WARN: Code duplicated, block: B:172:0x023b  */
    /* JADX WARN: Code duplicated, block: B:175:0x0244 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:176:0x0246  */
    /* JADX WARN: Code duplicated, block: B:177:0x024c  */
    /* JADX WARN: Code duplicated, block: B:179:0x024f  */
    /* JADX WARN: Code duplicated, block: B:180:0x0251  */
    /* JADX WARN: Code duplicated, block: B:182:0x0254  */
    /* JADX WARN: Code duplicated, block: B:183:0x0256  */
    /* JADX WARN: Code duplicated, block: B:185:0x0259  */
    /* JADX WARN: Code duplicated, block: B:186:0x0261  */
    /* JADX WARN: Code duplicated, block: B:188:0x0266  */
    /* JADX WARN: Code duplicated, block: B:189:0x026c  */
    /* JADX WARN: Code duplicated, block: B:191:0x0270  */
    /* JADX WARN: Code duplicated, block: B:192:0x0278  */
    /* JADX WARN: Code duplicated, block: B:194:0x027c  */
    /* JADX WARN: Code duplicated, block: B:195:0x0284  */
    /* JADX WARN: Code duplicated, block: B:197:0x0288  */
    /* JADX WARN: Code duplicated, block: B:198:0x0295  */
    /* JADX WARN: Code duplicated, block: B:200:0x029b  */
    /* JADX WARN: Code duplicated, block: B:201:0x029e  */
    /* JADX WARN: Code duplicated, block: B:203:0x02a2  */
    /* JADX WARN: Code duplicated, block: B:204:0x02a6  */
    /* JADX WARN: Code duplicated, block: B:206:0x02aa  */
    /* JADX WARN: Code duplicated, block: B:207:0x02ad  */
    /* JADX WARN: Code duplicated, block: B:209:0x02b1  */
    /* JADX WARN: Code duplicated, block: B:210:0x02bc  */
    /* JADX WARN: Code duplicated, block: B:213:0x02c4  */
    /* JADX WARN: Code duplicated, block: B:214:0x02cf  */
    /* JADX WARN: Code duplicated, block: B:217:0x02d7  */
    /* JADX WARN: Code duplicated, block: B:219:0x02dd  */
    /* JADX WARN: Code duplicated, block: B:222:0x02e6  */
    /* JADX WARN: Code duplicated, block: B:225:0x0304  */
    /* JADX WARN: Code duplicated, block: B:228:0x0339 A[LOOP:0: B:226:0x0333->B:228:0x0339, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:231:0x0359  */
    /* JADX WARN: Code duplicated, block: B:232:0x035d  */
    /* JADX WARN: Code duplicated, block: B:235:0x0374  */
    /* JADX WARN: Code duplicated, block: B:237:0x037c  */
    /* JADX WARN: Code duplicated, block: B:240:0x03b1  */
    /* JADX WARN: Code duplicated, block: B:243:0x03db  */
    /* JADX WARN: Code duplicated, block: B:244:0x03dd  */
    /* JADX WARN: Code duplicated, block: B:247:0x03f3  */
    /* JADX WARN: Code duplicated, block: B:251:0x0403  */
    /* JADX WARN: Code duplicated, block: B:254:0x0447  */
    /* JADX WARN: Code duplicated, block: B:255:0x0449  */
    /* JADX WARN: Code duplicated, block: B:258:0x0451  */
    /* JADX WARN: Code duplicated, block: B:260:0x0459  */
    /* JADX WARN: Code duplicated, block: B:263:0x0489  */
    /* JADX WARN: Code duplicated, block: B:265:0x048c  */
    /* JADX WARN: Code duplicated, block: B:267:0x04de  */
    /* JADX WARN: Code duplicated, block: B:270:0x04ea  */
    /* JADX WARN: Code duplicated, block: B:271:0x04ee  */
    /* JADX WARN: Code duplicated, block: B:273:0x05b5  */
    /* JADX WARN: Code duplicated, block: B:275:0x05c4  */
    /* JADX WARN: Code duplicated, block: B:277:0x062f  */
    /* JADX WARN: Code duplicated, block: B:280:0x063b  */
    /* JADX WARN: Code duplicated, block: B:281:0x063f  */
    /* JADX WARN: Code duplicated, block: B:285:0x0703  */
    /* JADX WARN: Code duplicated, block: B:287:0x071f  */
    /* JADX WARN: Code duplicated, block: B:290:0x073f  */
    /* JADX WARN: Code duplicated, block: B:291:0x075b A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Code duplicated, block: B:293:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:44:0x009d  */
    /* JADX WARN: Code duplicated, block: B:45:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:47:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:49:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:50:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:54:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:55:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:57:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:59:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:60:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:64:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:65:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:67:0x00e0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:68:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:69:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:72:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:73:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:77:0x0101  */
    /* JADX WARN: Code duplicated, block: B:78:0x0106  */
    /* JADX WARN: Code duplicated, block: B:80:0x010c  */
    /* JADX WARN: Code duplicated, block: B:82:0x0112  */
    /* JADX WARN: Code duplicated, block: B:83:0x0115  */
    /* JADX WARN: Code duplicated, block: B:87:0x011f  */
    /* JADX WARN: Code duplicated, block: B:88:0x0122  */
    /* JADX WARN: Code duplicated, block: B:90:0x0126  */
    /* JADX WARN: Code duplicated, block: B:92:0x0130  */
    /* JADX WARN: Code duplicated, block: B:93:0x0133  */
    /* JADX WARN: Code duplicated, block: B:98:0x0140  */
    /* JADX WARN: Code duplicated, block: B:99:0x0149  */
    /* JADX INFO: renamed from: ContinousHorizontalPager-x8gokBg, reason: not valid java name */
    public static final <T> void m10680ContinousHorizontalPagerx8gokBg(final List<? extends T> items, final String str, final Function1<? super T, String> itemKey, final Function1<? super String, Unit> onSelectionChanged, Modifier modifier, boolean z, boolean z2, CCCHorizontalPagerIndicatorPlacement cCCHorizontalPagerIndicatorPlacement, Modifier modifier2, float f, float f2, long j, float f3, float f4, int i, PaddingValues paddingValues, final Function3<? super T, ? super Composer, ? super Integer, Unit> pageContent, Composer composer, final int i2, final int i3, final int i4) {
        int i5;
        Modifier modifier3;
        int i6;
        boolean z3;
        int i7;
        int i8;
        boolean z4;
        int i9;
        int i10;
        int iOrdinal;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        int i24;
        int i25;
        int i26;
        int i27;
        int i28;
        int i29;
        int i30;
        int i31;
        int i32;
        boolean z5;
        final CCCHorizontalPagerIndicatorPlacement cCCHorizontalPagerIndicatorPlacement2;
        final Modifier modifier4;
        final float f5;
        final float f6;
        final int i33;
        final PaddingValues paddingValues2;
        final boolean z6;
        Composer composer2;
        final boolean z7;
        final Modifier modifier5;
        final long j2;
        final float f7;
        final float f8;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Function2<? super Composer, ? super Integer, Unit> function2;
        ScopeUpdateScope scopeUpdateScope;
        final Modifier modifier6;
        final boolean z8;
        final boolean z9;
        int i34;
        final CCCHorizontalPagerIndicatorPlacement cCCHorizontalPagerIndicatorPlacement3;
        Modifier modifier7;
        final float fM9424constructorimpl;
        final float fM9424constructorimpl2;
        final long jM6624getWhite0d7_KjU;
        final float f9;
        final float f10;
        final int i35;
        final PaddingValues paddingValuesM2037PaddingValues0680j_4;
        float f11;
        long j3;
        float f12;
        float f13;
        int i36;
        PaddingValues paddingValues3;
        boolean z10;
        float f14;
        Modifier modifier8;
        Modifier modifier9;
        ArrayList arrayList;
        Iterator<T> it;
        ArrayList arrayList2;
        final int i37;
        boolean zChanged;
        Object objRememberedValue;
        PagerState pagerStateRememberPagerState;
        Object objRememberedValue2;
        MutableState mutableState;
        int iActualPageIndex;
        boolean z11;
        boolean zChangedInstance;
        ContinousHorizontalPagerKt$ContinousHorizontalPager$2$1 continousHorizontalPagerKt$ContinousHorizontalPager$2$1RememberedValue;
        String str2;
        PagerState pagerState;
        final List<? extends T> list;
        boolean z12;
        boolean z13;
        ContinousHorizontalPagerKt$ContinousHorizontalPager$3$1 continousHorizontalPagerKt$ContinousHorizontalPager$3$1RememberedValue;
        int i38;
        float f15;
        float f16;
        int i39;
        Function0<ComposeUiNode> constructor;
        Modifier modifier10;
        Composer composer3;
        boolean z14;
        Modifier modifier11;
        PaddingValues paddingValues4;
        long j4;
        Function0<ComposeUiNode> constructor2;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup2;
        int i40;
        Intrinsics.checkNotNullParameter(items, "items");
        Intrinsics.checkNotNullParameter(itemKey, "itemKey");
        Intrinsics.checkNotNullParameter(onSelectionChanged, "onSelectionChanged");
        Intrinsics.checkNotNullParameter(pageContent, "pageContent");
        Composer composerStartRestartGroup = composer.startRestartGroup(-1291868297);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(ContinousHorizontalPager)N(items,selectedItemKey,itemKey,onSelectionChanged,modifier,userScrollEnabled,showPageIndexIndicator,indicatorPlacement,indicatorModifier,indicatorDotSize:c#ui.unit.Dp,indicatorDotSpacing:c#ui.unit.Dp,indicatorColor:c#ui.graphics.Color,selectedIndicatorAlpha,unselectedIndicatorAlpha,indicatorAnimationDurationMillis,indicatorContentPadding,pageContent):ContinousHorizontalPager.kt#odpykx");
        if ((i2 & 6) == 0) {
            i5 = (composerStartRestartGroup.changedInstance(items) ? 4 : 2) | i2;
        } else {
            i5 = i2;
        }
        if ((i2 & 48) == 0) {
            i5 |= composerStartRestartGroup.changed(str) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i5 |= composerStartRestartGroup.changedInstance(itemKey) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i5 |= composerStartRestartGroup.changedInstance(onSelectionChanged) ? 2048 : 1024;
        }
        int i41 = i4 & 16;
        if (i41 == 0) {
            if ((i2 & 24576) == 0) {
                modifier3 = modifier;
                i5 |= composerStartRestartGroup.changed(modifier3) ? 16384 : 8192;
            }
            i6 = i4 & 32;
            if (i6 != 0) {
                i5 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                z3 = z;
            } else {
                z3 = z;
                if ((i2 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                    if (composerStartRestartGroup.changed(z3)) {
                        i7 = 131072;
                    } else {
                        i7 = 65536;
                    }
                    i5 |= i7;
                }
            }
            i8 = i4 & 64;
            if (i8 != 0) {
                i5 |= 1572864;
                z4 = z2;
            } else {
                z4 = z2;
                if ((i2 & 1572864) == 0) {
                    if (composerStartRestartGroup.changed(z4)) {
                        i9 = 1048576;
                    } else {
                        i9 = 524288;
                    }
                    i5 |= i9;
                }
            }
            i10 = i4 & 128;
            if (i10 != 0) {
                i5 |= 12582912;
            } else if ((i2 & 12582912) == 0) {
                if (cCCHorizontalPagerIndicatorPlacement == null) {
                    iOrdinal = -1;
                } else {
                    iOrdinal = cCCHorizontalPagerIndicatorPlacement.ordinal();
                }
                if (composerStartRestartGroup.changed(iOrdinal)) {
                    i11 = 8388608;
                } else {
                    i11 = 4194304;
                }
                i5 |= i11;
            }
            i12 = i4 & 256;
            if (i12 != 0) {
                i5 |= 100663296;
            } else if ((i2 & 100663296) == 0) {
                if (composerStartRestartGroup.changed(modifier2)) {
                    i13 = 67108864;
                } else {
                    i13 = GroupFlagsKt.HasAuxSlotFlag;
                }
                i5 |= i13;
            }
            i14 = i4 & 512;
            if (i14 != 0) {
                if ((i2 & 805306368) == 0) {
                    if (composerStartRestartGroup.changed(f)) {
                        i15 = GroupFlagsKt.HasMovableContentFlag;
                    } else {
                        i15 = 268435456;
                    }
                    i5 |= i15;
                }
                i16 = i4 & 1024;
                if (i16 != 0) {
                    i17 = i3 | 6;
                } else if ((i3 & 6) == 0) {
                    if (composerStartRestartGroup.changed(f2)) {
                        i18 = 4;
                    } else {
                        i18 = 2;
                    }
                    i17 = i3 | i18;
                } else {
                    i17 = i3;
                }
                i19 = i4 & 2048;
                if (i19 != 0) {
                    i17 |= 48;
                } else if ((i3 & 48) != 0) {
                    if (composerStartRestartGroup.changed(j)) {
                        i20 = 32;
                    } else {
                        i20 = 16;
                    }
                    i17 |= i20;
                }
                i21 = i17;
                i22 = i4 & 4096;
                if (i22 != 0) {
                    i23 = i21 | 384;
                } else if ((i3 & 384) == 0) {
                    i23 = i21 | (composerStartRestartGroup.changed(f3) ? 256 : 128);
                } else {
                    i23 = i21;
                }
                i24 = i4 & 8192;
                if (i24 != 0) {
                    i26 = i23 | 3072;
                } else {
                    i25 = i23;
                    if ((i3 & 3072) == 0) {
                        i26 = i25 | (composerStartRestartGroup.changed(f4) ? 2048 : 1024);
                    } else {
                        i26 = i25;
                    }
                }
                i27 = i4 & 16384;
                if (i27 != 0) {
                    i29 = i26 | 24576;
                } else {
                    i28 = i26;
                    if ((i3 & 24576) == 0) {
                        i29 = i28 | (composerStartRestartGroup.changed(i) ? 16384 : 8192);
                    } else {
                        i29 = i28;
                    }
                }
                i30 = i4 & 32768;
                if (i30 != 0) {
                    i29 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                } else if ((i3 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                    if (composerStartRestartGroup.changed(paddingValues)) {
                        i31 = 131072;
                    } else {
                        i31 = 65536;
                    }
                    i29 |= i31;
                }
                if ((i3 & 1572864) == 0) {
                    if (composerStartRestartGroup.changedInstance(pageContent)) {
                        i40 = 1048576;
                    } else {
                        i40 = 524288;
                    }
                    i29 |= i40;
                }
                i32 = i29;
                if ((i5 & 306783379) == 306783378 || (599187 & i32) != 599186) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if (composerStartRestartGroup.shouldExecute(z5, i5 & 1)) {
                    if (i41 != 0) {
                        modifier6 = Modifier.INSTANCE;
                    } else {
                        modifier6 = modifier3;
                    }
                    if (i6 != 0) {
                        z8 = true;
                    } else {
                        z8 = z3;
                    }
                    if (i8 != 0) {
                        z9 = true;
                    } else {
                        z9 = z4;
                    }
                    if (i10 != 0) {
                        cCCHorizontalPagerIndicatorPlacement3 = CCCHorizontalPagerIndicatorPlacement.BelowPager;
                        i34 = i12;
                    } else {
                        i34 = i12;
                        cCCHorizontalPagerIndicatorPlacement3 = cCCHorizontalPagerIndicatorPlacement;
                    }
                    if (i34 != 0) {
                        modifier7 = Modifier.INSTANCE;
                    } else {
                        modifier7 = modifier2;
                    }
                    if (i14 != 0) {
                        fM9424constructorimpl = Dp.m9424constructorimpl(8.0f);
                    } else {
                        fM9424constructorimpl = f;
                    }
                    if (i16 != 0) {
                        fM9424constructorimpl2 = Dp.m9424constructorimpl(8.0f);
                    } else {
                        fM9424constructorimpl2 = f2;
                    }
                    if (i19 != 0) {
                        jM6624getWhite0d7_KjU = Color.INSTANCE.m6624getWhite0d7_KjU();
                    } else {
                        jM6624getWhite0d7_KjU = j;
                    }
                    if (i22 != 0) {
                        f9 = 1.0f;
                    } else {
                        f9 = f3;
                    }
                    if (i24 != 0) {
                        f10 = 0.4f;
                    } else {
                        f10 = f4;
                    }
                    if (i27 != 0) {
                        i35 = 300;
                    } else {
                        i35 = i;
                    }
                    if (i30 != 0) {
                        paddingValuesM2037PaddingValues0680j_4 = PaddingKt.m2037PaddingValues0680j_4(Dp.m9424constructorimpl(0.0f));
                    } else {
                        paddingValuesM2037PaddingValues0680j_4 = paddingValues;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1291868297, i5, i32, "com.cccis.cccone.app.ui.compose.component.ContinousHorizontalPager (ContinousHorizontalPager.kt:62)");
                    }
                    if (items.isEmpty()) {
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        scopeUpdateScopeEndRestartGroup2 = composerStartRestartGroup.endRestartGroup();
                        if (scopeUpdateScopeEndRestartGroup2 != null) {
                            return;
                        }
                        final Modifier modifier12 = modifier7;
                        function2 = new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.ContinousHorizontalPagerKt$$ExternalSyntheticLambda4
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return ContinousHorizontalPagerKt.ContinousHorizontalPager_x8gokBg$lambda$0(items, str, itemKey, onSelectionChanged, modifier6, z8, z9, cCCHorizontalPagerIndicatorPlacement3, modifier12, fM9424constructorimpl, fM9424constructorimpl2, jM6624getWhite0d7_KjU, f9, f10, i35, paddingValuesM2037PaddingValues0680j_4, pageContent, i2, i3, i4, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        };
                        scopeUpdateScope = scopeUpdateScopeEndRestartGroup2;
                    } else {
                        CCCHorizontalPagerIndicatorPlacement cCCHorizontalPagerIndicatorPlacement4 = cCCHorizontalPagerIndicatorPlacement3;
                        f11 = fM9424constructorimpl2;
                        j3 = jM6624getWhite0d7_KjU;
                        f12 = f9;
                        f13 = f10;
                        i36 = i35;
                        paddingValues3 = paddingValuesM2037PaddingValues0680j_4;
                        z10 = z8;
                        f14 = fM9424constructorimpl;
                        modifier8 = modifier6;
                        modifier9 = modifier7;
                        List<? extends T> list2 = items;
                        arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
                        it = list2.iterator();
                        while (it.hasNext()) {
                            arrayList.add(itemKey.invoke(it.next()));
                        }
                        arrayList2 = arrayList;
                        composerStartRestartGroup.startMovableGroup(-239849768, arrayList2);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "73@3030L20,71@2913L147,77@3264L44,162@7667L540,162@7625L582,176@8254L405,176@8217L442");
                        if (items.size() > 1) {
                            i37 = Integer.MAX_VALUE;
                        } else {
                            i37 = 1;
                        }
                        int iInitialVirtualPage = initialVirtualPage(arrayList2, str);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -239848469, "CC(remember):ContinousHorizontalPager.kt#9igjgp");
                        zChanged = composerStartRestartGroup.changed(i37);
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue = new Function0() { // from class: com.cccis.cccone.app.ui.compose.component.ContinousHorizontalPagerKt$$ExternalSyntheticLambda5
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return Integer.valueOf(ContinousHorizontalPagerKt.ContinousHorizontalPager_x8gokBg$lambda$1$0(i37));
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        pagerStateRememberPagerState = PagerStateKt.rememberPagerState(iInitialVirtualPage, 0.0f, (Function0) objRememberedValue, composerStartRestartGroup, 0, 2);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -239840957, "CC(remember):ContinousHorizontalPager.kt#9igjgp");
                        objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(str, null, 2, null);
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                        }
                        mutableState = (MutableState) objRememberedValue2;
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        mutableState.setValue(str);
                        iActualPageIndex = actualPageIndex(pagerStateRememberPagerState.getCurrentPage(), items.size());
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -239699565, "CC(remember):ContinousHorizontalPager.kt#9igjgp");
                        if ((i5 & 112) == 32) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        zChangedInstance = z11 | composerStartRestartGroup.changedInstance(arrayList2) | composerStartRestartGroup.changed(pagerStateRememberPagerState) | composerStartRestartGroup.changedInstance(items);
                        continousHorizontalPagerKt$ContinousHorizontalPager$2$1RememberedValue = composerStartRestartGroup.rememberedValue();
                        if (!zChangedInstance || continousHorizontalPagerKt$ContinousHorizontalPager$2$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                            ContinousHorizontalPagerKt$ContinousHorizontalPager$2$1 continousHorizontalPagerKt$ContinousHorizontalPager$2$1 = new ContinousHorizontalPagerKt$ContinousHorizontalPager$2$1(str, arrayList2, pagerStateRememberPagerState, items, null);
                            str2 = str;
                            pagerState = pagerStateRememberPagerState;
                            list = items;
                            continousHorizontalPagerKt$ContinousHorizontalPager$2$1RememberedValue = continousHorizontalPagerKt$ContinousHorizontalPager$2$1;
                            composerStartRestartGroup.updateRememberedValue(continousHorizontalPagerKt$ContinousHorizontalPager$2$1RememberedValue);
                        } else {
                            list = items;
                            str2 = str;
                            pagerState = pagerStateRememberPagerState;
                        }
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        EffectsKt.LaunchedEffect(str2, arrayList2, (Function2) continousHorizontalPagerKt$ContinousHorizontalPager$2$1RememberedValue, composerStartRestartGroup, (i5 >> 3) & 14);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -239680916, "CC(remember):ContinousHorizontalPager.kt#9igjgp");
                        boolean zChanged2 = composerStartRestartGroup.changed(pagerState) | composerStartRestartGroup.changedInstance(list) | composerStartRestartGroup.changedInstance(arrayList2);
                        if ((i5 & 7168) == 2048) {
                            z12 = true;
                        } else {
                            z12 = false;
                        }
                        z13 = zChanged2 | z12;
                        continousHorizontalPagerKt$ContinousHorizontalPager$3$1RememberedValue = composerStartRestartGroup.rememberedValue();
                        if (z13 || continousHorizontalPagerKt$ContinousHorizontalPager$3$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                            continousHorizontalPagerKt$ContinousHorizontalPager$3$1RememberedValue = new ContinousHorizontalPagerKt$ContinousHorizontalPager$3$1(pagerState, list, arrayList2, onSelectionChanged, mutableState, null);
                            composerStartRestartGroup.updateRememberedValue(continousHorizontalPagerKt$ContinousHorizontalPager$3$1RememberedValue);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        EffectsKt.LaunchedEffect(pagerState, arrayList2, (Function2) continousHorizontalPagerKt$ContinousHorizontalPager$3$1RememberedValue, composerStartRestartGroup, 0);
                        i38 = WhenMappings.$EnumSwitchMapping$0[cCCHorizontalPagerIndicatorPlacement4.ordinal()];
                        if (i38 != 1) {
                            boolean z15 = z9;
                            f15 = f11;
                            f16 = f14;
                            i39 = i36;
                            composerStartRestartGroup.startReplaceGroup(1160331126);
                            ComposerKt.sourceInformation(composerStartRestartGroup, "190@8778L469");
                            Alignment.Horizontal centerHorizontally = Alignment.INSTANCE.getCenterHorizontally();
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                            Modifier.Companion companion = Modifier.INSTANCE;
                            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), centerHorizontally, composerStartRestartGroup, 48);
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
                            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion);
                            constructor = ComposeUiNode.INSTANCE.getConstructor();
                            PagerState pagerState2 = pagerState;
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                            if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                                ComposablesKt.invalidApplier();
                            }
                            composerStartRestartGroup.startReusableNode();
                            if (composerStartRestartGroup.getInserting()) {
                                composerStartRestartGroup.createNode(constructor);
                            } else {
                                composerStartRestartGroup.useNode();
                            }
                            Composer composerM5689constructorimpl = Updater.m5689constructorimpl(composerStartRestartGroup);
                            Updater.m5697setimpl(composerM5689constructorimpl, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                            Updater.m5697setimpl(composerM5689constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                            Updater.m5693initimpl(composerM5689constructorimpl, Integer.valueOf(iHashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                            Updater.m5695reconcileimpl(composerM5689constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                            Updater.m5697setimpl(composerM5689constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -952659691, "C195@9050L109,191@8859L300,199@9181L48:ContinousHorizontalPager.kt#odpykx");
                            PagerKt.m2298HorizontalPager8jOkeI(pagerState2, modifier8, null, null, 0, 0.0f, null, null, z10, false, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(-491009765, true, new Function4() { // from class: com.cccis.cccone.app.ui.compose.component.ContinousHorizontalPagerKt$$ExternalSyntheticLambda6
                                @Override // kotlin.jvm.functions.Function4
                                public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                                    return ContinousHorizontalPagerKt.ContinousHorizontalPager_x8gokBg$lambda$8$0(pageContent, list, (PagerScope) obj, ((Integer) obj2).intValue(), (Composer) obj3, ((Integer) obj4).intValue());
                                }
                            }, composerStartRestartGroup, 54), composerStartRestartGroup, ((i5 >> 9) & 112) | ((i5 << 9) & 234881024), 24576, 16124);
                            modifier10 = modifier8;
                            composer3 = composerStartRestartGroup;
                            z14 = z15;
                            modifier11 = modifier9;
                            paddingValues4 = paddingValues3;
                            j4 = j3;
                            ContinousHorizontalPager_x8gokBg$PageIndexIndicator(z14, list, pagerState2, f15, f12, f13, i39, f16, j4, iActualPageIndex, paddingValues4, modifier11, composer3, (i5 >> 24) & 14, 0);
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            composer3.endNode();
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            composer3.endReplaceGroup();
                            Unit unit = Unit.INSTANCE;
                        } else {
                            if (i38 == 2) {
                                composerStartRestartGroup.startReplaceGroup(-239666843);
                                composerStartRestartGroup.endReplaceGroup();
                                throw new NoWhenBranchMatchedException();
                            }
                            composerStartRestartGroup.startReplaceGroup(1160902177);
                            ComposerKt.sourceInformation(composerStartRestartGroup, "204@9353L490");
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                            Modifier.Companion companion2 = Modifier.INSTANCE;
                            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                            int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                            CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                            Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion2);
                            constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                            PagerState pagerState3 = pagerState;
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                            if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                                ComposablesKt.invalidApplier();
                            }
                            composerStartRestartGroup.startReusableNode();
                            if (composerStartRestartGroup.getInserting()) {
                                composerStartRestartGroup.createNode(constructor2);
                            } else {
                                composerStartRestartGroup.useNode();
                            }
                            Composer composerM5689constructorimpl2 = Updater.m5689constructorimpl(composerStartRestartGroup);
                            Updater.m5697setimpl(composerM5689constructorimpl2, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                            Updater.m5697setimpl(composerM5689constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                            Updater.m5693initimpl(composerM5689constructorimpl2, Integer.valueOf(iHashCode2), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                            Updater.m5695reconcileimpl(composerM5689constructorimpl2, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                            Updater.m5697setimpl(composerM5689constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -391453118, "C209@9570L109,205@9379L300,213@9701L124:ContinousHorizontalPager.kt#odpykx");
                            PagerKt.m2298HorizontalPager8jOkeI(pagerState3, modifier8, null, null, 0, 0.0f, null, null, z10, false, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(-1609347262, true, new Function4() { // from class: com.cccis.cccone.app.ui.compose.component.ContinousHorizontalPagerKt$$ExternalSyntheticLambda7
                                @Override // kotlin.jvm.functions.Function4
                                public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                                    return ContinousHorizontalPagerKt.ContinousHorizontalPager_x8gokBg$lambda$9$0(pageContent, list, (PagerScope) obj, ((Integer) obj2).intValue(), (Composer) obj3, ((Integer) obj4).intValue());
                                }
                            }, composerStartRestartGroup, 54), composerStartRestartGroup, ((i5 >> 9) & 112) | (234881024 & (i5 << 9)), 24576, 16124);
                            modifier10 = modifier8;
                            composer3 = composerStartRestartGroup;
                            Modifier modifierAlign = boxScopeInstance.align(modifier9, Alignment.INSTANCE.getBottomCenter());
                            z14 = z9;
                            f15 = f11;
                            j4 = j3;
                            paddingValues4 = paddingValues3;
                            f16 = f14;
                            i39 = i36;
                            ContinousHorizontalPager_x8gokBg$PageIndexIndicator(z14, list, pagerState3, f15, f12, f13, i39, f16, j4, iActualPageIndex, paddingValues4, modifierAlign, composer3, 0, 0);
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            composer3.endNode();
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            composer3.endReplaceGroup();
                            Unit unit2 = Unit.INSTANCE;
                            modifier11 = modifier9;
                        }
                        composer3.endMovableGroup();
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        f5 = f16;
                        composer2 = composer3;
                        modifier5 = modifier10;
                        f7 = f12;
                        f8 = f13;
                        z7 = z14;
                        i33 = i39;
                        z6 = z10;
                        paddingValues2 = paddingValues4;
                        f6 = f15;
                        modifier4 = modifier11;
                        j2 = j4;
                        cCCHorizontalPagerIndicatorPlacement2 = cCCHorizontalPagerIndicatorPlacement4;
                    }
                    scopeUpdateScope.updateScope(function2);
                }
                composerStartRestartGroup.skipToGroupEnd();
                cCCHorizontalPagerIndicatorPlacement2 = cCCHorizontalPagerIndicatorPlacement;
                modifier4 = modifier2;
                f5 = f;
                f6 = f2;
                i33 = i;
                paddingValues2 = paddingValues;
                z6 = z3;
                composer2 = composerStartRestartGroup;
                z7 = z4;
                modifier5 = modifier3;
                j2 = j;
                f7 = f3;
                f8 = f4;
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    function2 = new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.ContinousHorizontalPagerKt$$ExternalSyntheticLambda8
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return ContinousHorizontalPagerKt.ContinousHorizontalPager_x8gokBg$lambda$10(items, str, itemKey, onSelectionChanged, modifier5, z6, z7, cCCHorizontalPagerIndicatorPlacement2, modifier4, f5, f6, j2, f7, f8, i33, paddingValues2, pageContent, i2, i3, i4, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    };
                    scopeUpdateScope = scopeUpdateScopeEndRestartGroup;
                    scopeUpdateScope.updateScope(function2);
                }
            }
            i5 |= 805306368;
            i16 = i4 & 1024;
            if (i16 != 0) {
                i17 = i3 | 6;
            } else if ((i3 & 6) == 0) {
                if (composerStartRestartGroup.changed(f2)) {
                    i18 = 4;
                } else {
                    i18 = 2;
                }
                i17 = i3 | i18;
            } else {
                i17 = i3;
            }
            i19 = i4 & 2048;
            if (i19 != 0) {
                i17 |= 48;
            } else if ((i3 & 48) != 0) {
                if (composerStartRestartGroup.changed(j)) {
                    i20 = 32;
                } else {
                    i20 = 16;
                }
                i17 |= i20;
            }
            i21 = i17;
            i22 = i4 & 4096;
            if (i22 != 0) {
                i23 = i21 | 384;
            } else if ((i3 & 384) == 0) {
                i23 = i21 | (composerStartRestartGroup.changed(f3) ? 256 : 128);
            } else {
                i23 = i21;
            }
            i24 = i4 & 8192;
            if (i24 != 0) {
                i26 = i23 | 3072;
            } else {
                i25 = i23;
                if ((i3 & 3072) == 0) {
                    i26 = i25 | (composerStartRestartGroup.changed(f4) ? 2048 : 1024);
                } else {
                    i26 = i25;
                }
            }
            i27 = i4 & 16384;
            if (i27 != 0) {
                i29 = i26 | 24576;
            } else {
                i28 = i26;
                if ((i3 & 24576) == 0) {
                    i29 = i28 | (composerStartRestartGroup.changed(i) ? 16384 : 8192);
                } else {
                    i29 = i28;
                }
            }
            i30 = i4 & 32768;
            if (i30 != 0) {
                i29 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
            } else if ((i3 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                if (composerStartRestartGroup.changed(paddingValues)) {
                    i31 = 131072;
                } else {
                    i31 = 65536;
                }
                i29 |= i31;
            }
            if ((i3 & 1572864) == 0) {
                if (composerStartRestartGroup.changedInstance(pageContent)) {
                    i40 = 1048576;
                } else {
                    i40 = 524288;
                }
                i29 |= i40;
            }
            i32 = i29;
            if ((i5 & 306783379) == 306783378) {
                z5 = true;
            } else {
                z5 = true;
            }
            if (composerStartRestartGroup.shouldExecute(z5, i5 & 1)) {
                if (i41 != 0) {
                    modifier6 = Modifier.INSTANCE;
                } else {
                    modifier6 = modifier3;
                }
                if (i6 != 0) {
                    z8 = true;
                } else {
                    z8 = z3;
                }
                if (i8 != 0) {
                    z9 = true;
                } else {
                    z9 = z4;
                }
                if (i10 != 0) {
                    cCCHorizontalPagerIndicatorPlacement3 = CCCHorizontalPagerIndicatorPlacement.BelowPager;
                    i34 = i12;
                } else {
                    i34 = i12;
                    cCCHorizontalPagerIndicatorPlacement3 = cCCHorizontalPagerIndicatorPlacement;
                }
                if (i34 != 0) {
                    modifier7 = Modifier.INSTANCE;
                } else {
                    modifier7 = modifier2;
                }
                if (i14 != 0) {
                    fM9424constructorimpl = Dp.m9424constructorimpl(8.0f);
                } else {
                    fM9424constructorimpl = f;
                }
                if (i16 != 0) {
                    fM9424constructorimpl2 = Dp.m9424constructorimpl(8.0f);
                } else {
                    fM9424constructorimpl2 = f2;
                }
                if (i19 != 0) {
                    jM6624getWhite0d7_KjU = Color.INSTANCE.m6624getWhite0d7_KjU();
                } else {
                    jM6624getWhite0d7_KjU = j;
                }
                if (i22 != 0) {
                    f9 = 1.0f;
                } else {
                    f9 = f3;
                }
                if (i24 != 0) {
                    f10 = 0.4f;
                } else {
                    f10 = f4;
                }
                if (i27 != 0) {
                    i35 = 300;
                } else {
                    i35 = i;
                }
                if (i30 != 0) {
                    paddingValuesM2037PaddingValues0680j_4 = PaddingKt.m2037PaddingValues0680j_4(Dp.m9424constructorimpl(0.0f));
                } else {
                    paddingValuesM2037PaddingValues0680j_4 = paddingValues;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1291868297, i5, i32, "com.cccis.cccone.app.ui.compose.component.ContinousHorizontalPager (ContinousHorizontalPager.kt:62)");
                }
                if (items.isEmpty()) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    scopeUpdateScopeEndRestartGroup2 = composerStartRestartGroup.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup2 != null) {
                        return;
                    }
                    final Modifier modifier13 = modifier7;
                    function2 = new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.ContinousHorizontalPagerKt$$ExternalSyntheticLambda4
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return ContinousHorizontalPagerKt.ContinousHorizontalPager_x8gokBg$lambda$0(items, str, itemKey, onSelectionChanged, modifier6, z8, z9, cCCHorizontalPagerIndicatorPlacement3, modifier13, fM9424constructorimpl, fM9424constructorimpl2, jM6624getWhite0d7_KjU, f9, f10, i35, paddingValuesM2037PaddingValues0680j_4, pageContent, i2, i3, i4, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    };
                    scopeUpdateScope = scopeUpdateScopeEndRestartGroup2;
                } else {
                    CCCHorizontalPagerIndicatorPlacement cCCHorizontalPagerIndicatorPlacement5 = cCCHorizontalPagerIndicatorPlacement3;
                    f11 = fM9424constructorimpl2;
                    j3 = jM6624getWhite0d7_KjU;
                    f12 = f9;
                    f13 = f10;
                    i36 = i35;
                    paddingValues3 = paddingValuesM2037PaddingValues0680j_4;
                    z10 = z8;
                    f14 = fM9424constructorimpl;
                    modifier8 = modifier6;
                    modifier9 = modifier7;
                    List<? extends T> list3 = items;
                    arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list3, 10));
                    it = list3.iterator();
                    while (it.hasNext()) {
                        arrayList.add(itemKey.invoke(it.next()));
                    }
                    arrayList2 = arrayList;
                    composerStartRestartGroup.startMovableGroup(-239849768, arrayList2);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "73@3030L20,71@2913L147,77@3264L44,162@7667L540,162@7625L582,176@8254L405,176@8217L442");
                    if (items.size() > 1) {
                        i37 = Integer.MAX_VALUE;
                    } else {
                        i37 = 1;
                    }
                    int iInitialVirtualPage2 = initialVirtualPage(arrayList2, str);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -239848469, "CC(remember):ContinousHorizontalPager.kt#9igjgp");
                    zChanged = composerStartRestartGroup.changed(i37);
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (zChanged) {
                        objRememberedValue = new Function0() { // from class: com.cccis.cccone.app.ui.compose.component.ContinousHorizontalPagerKt$$ExternalSyntheticLambda5
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return Integer.valueOf(ContinousHorizontalPagerKt.ContinousHorizontalPager_x8gokBg$lambda$1$0(i37));
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    } else {
                        objRememberedValue = new Function0() { // from class: com.cccis.cccone.app.ui.compose.component.ContinousHorizontalPagerKt$$ExternalSyntheticLambda5
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return Integer.valueOf(ContinousHorizontalPagerKt.ContinousHorizontalPager_x8gokBg$lambda$1$0(i37));
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    pagerStateRememberPagerState = PagerStateKt.rememberPagerState(iInitialVirtualPage2, 0.0f, (Function0) objRememberedValue, composerStartRestartGroup, 0, 2);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -239840957, "CC(remember):ContinousHorizontalPager.kt#9igjgp");
                    objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(str, null, 2, null);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    mutableState = (MutableState) objRememberedValue2;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    mutableState.setValue(str);
                    iActualPageIndex = actualPageIndex(pagerStateRememberPagerState.getCurrentPage(), items.size());
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -239699565, "CC(remember):ContinousHorizontalPager.kt#9igjgp");
                    if ((i5 & 112) == 32) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    zChangedInstance = z11 | composerStartRestartGroup.changedInstance(arrayList2) | composerStartRestartGroup.changed(pagerStateRememberPagerState) | composerStartRestartGroup.changedInstance(items);
                    continousHorizontalPagerKt$ContinousHorizontalPager$2$1RememberedValue = composerStartRestartGroup.rememberedValue();
                    if (zChangedInstance) {
                        ContinousHorizontalPagerKt$ContinousHorizontalPager$2$1 continousHorizontalPagerKt$ContinousHorizontalPager$2$2 = new ContinousHorizontalPagerKt$ContinousHorizontalPager$2$1(str, arrayList2, pagerStateRememberPagerState, items, null);
                        str2 = str;
                        pagerState = pagerStateRememberPagerState;
                        list = items;
                        continousHorizontalPagerKt$ContinousHorizontalPager$2$1RememberedValue = continousHorizontalPagerKt$ContinousHorizontalPager$2$2;
                        composerStartRestartGroup.updateRememberedValue(continousHorizontalPagerKt$ContinousHorizontalPager$2$1RememberedValue);
                    } else {
                        ContinousHorizontalPagerKt$ContinousHorizontalPager$2$1 continousHorizontalPagerKt$ContinousHorizontalPager$2$3 = new ContinousHorizontalPagerKt$ContinousHorizontalPager$2$1(str, arrayList2, pagerStateRememberPagerState, items, null);
                        str2 = str;
                        pagerState = pagerStateRememberPagerState;
                        list = items;
                        continousHorizontalPagerKt$ContinousHorizontalPager$2$1RememberedValue = continousHorizontalPagerKt$ContinousHorizontalPager$2$3;
                        composerStartRestartGroup.updateRememberedValue(continousHorizontalPagerKt$ContinousHorizontalPager$2$1RememberedValue);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    EffectsKt.LaunchedEffect(str2, arrayList2, (Function2) continousHorizontalPagerKt$ContinousHorizontalPager$2$1RememberedValue, composerStartRestartGroup, (i5 >> 3) & 14);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -239680916, "CC(remember):ContinousHorizontalPager.kt#9igjgp");
                    boolean zChanged3 = composerStartRestartGroup.changed(pagerState) | composerStartRestartGroup.changedInstance(list) | composerStartRestartGroup.changedInstance(arrayList2);
                    if ((i5 & 7168) == 2048) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    z13 = zChanged3 | z12;
                    continousHorizontalPagerKt$ContinousHorizontalPager$3$1RememberedValue = composerStartRestartGroup.rememberedValue();
                    if (z13) {
                        continousHorizontalPagerKt$ContinousHorizontalPager$3$1RememberedValue = new ContinousHorizontalPagerKt$ContinousHorizontalPager$3$1(pagerState, list, arrayList2, onSelectionChanged, mutableState, null);
                        composerStartRestartGroup.updateRememberedValue(continousHorizontalPagerKt$ContinousHorizontalPager$3$1RememberedValue);
                    } else {
                        continousHorizontalPagerKt$ContinousHorizontalPager$3$1RememberedValue = new ContinousHorizontalPagerKt$ContinousHorizontalPager$3$1(pagerState, list, arrayList2, onSelectionChanged, mutableState, null);
                        composerStartRestartGroup.updateRememberedValue(continousHorizontalPagerKt$ContinousHorizontalPager$3$1RememberedValue);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    EffectsKt.LaunchedEffect(pagerState, arrayList2, (Function2) continousHorizontalPagerKt$ContinousHorizontalPager$3$1RememberedValue, composerStartRestartGroup, 0);
                    i38 = WhenMappings.$EnumSwitchMapping$0[cCCHorizontalPagerIndicatorPlacement5.ordinal()];
                    if (i38 != 1) {
                        boolean z16 = z9;
                        f15 = f11;
                        f16 = f14;
                        i39 = i36;
                        composerStartRestartGroup.startReplaceGroup(1160331126);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "190@8778L469");
                        Alignment.Horizontal centerHorizontally2 = Alignment.INSTANCE.getCenterHorizontally();
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                        Modifier.Companion companion3 = Modifier.INSTANCE;
                        MeasurePolicy measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), centerHorizontally2, composerStartRestartGroup, 48);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                        int iHashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                        CompositionLocalMap currentCompositionLocalMap3 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion3);
                        constructor = ComposeUiNode.INSTANCE.getConstructor();
                        PagerState pagerState4 = pagerState;
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                        if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        composerStartRestartGroup.startReusableNode();
                        if (composerStartRestartGroup.getInserting()) {
                            composerStartRestartGroup.createNode(constructor);
                        } else {
                            composerStartRestartGroup.useNode();
                        }
                        Composer composerM5689constructorimpl3 = Updater.m5689constructorimpl(composerStartRestartGroup);
                        Updater.m5697setimpl(composerM5689constructorimpl3, measurePolicyColumnMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m5697setimpl(composerM5689constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Updater.m5693initimpl(composerM5689constructorimpl3, Integer.valueOf(iHashCode3), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                        Updater.m5695reconcileimpl(composerM5689constructorimpl3, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                        Updater.m5697setimpl(composerM5689constructorimpl3, modifierMaterializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                        ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -952659691, "C195@9050L109,191@8859L300,199@9181L48:ContinousHorizontalPager.kt#odpykx");
                        PagerKt.m2298HorizontalPager8jOkeI(pagerState4, modifier8, null, null, 0, 0.0f, null, null, z10, false, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(-491009765, true, new Function4() { // from class: com.cccis.cccone.app.ui.compose.component.ContinousHorizontalPagerKt$$ExternalSyntheticLambda6
                            @Override // kotlin.jvm.functions.Function4
                            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                                return ContinousHorizontalPagerKt.ContinousHorizontalPager_x8gokBg$lambda$8$0(pageContent, list, (PagerScope) obj, ((Integer) obj2).intValue(), (Composer) obj3, ((Integer) obj4).intValue());
                            }
                        }, composerStartRestartGroup, 54), composerStartRestartGroup, ((i5 >> 9) & 112) | ((i5 << 9) & 234881024), 24576, 16124);
                        modifier10 = modifier8;
                        composer3 = composerStartRestartGroup;
                        z14 = z16;
                        modifier11 = modifier9;
                        paddingValues4 = paddingValues3;
                        j4 = j3;
                        ContinousHorizontalPager_x8gokBg$PageIndexIndicator(z14, list, pagerState4, f15, f12, f13, i39, f16, j4, iActualPageIndex, paddingValues4, modifier11, composer3, (i5 >> 24) & 14, 0);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        composer3.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        composer3.endReplaceGroup();
                        Unit unit3 = Unit.INSTANCE;
                    } else {
                        if (i38 == 2) {
                            composerStartRestartGroup.startReplaceGroup(-239666843);
                            composerStartRestartGroup.endReplaceGroup();
                            throw new NoWhenBranchMatchedException();
                        }
                        composerStartRestartGroup.startReplaceGroup(1160902177);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "204@9353L490");
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                        Modifier.Companion companion4 = Modifier.INSTANCE;
                        MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy2 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                        int iHashCode4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                        CompositionLocalMap currentCompositionLocalMap4 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier4 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion4);
                        constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                        PagerState pagerState5 = pagerState;
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                        if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        composerStartRestartGroup.startReusableNode();
                        if (composerStartRestartGroup.getInserting()) {
                            composerStartRestartGroup.createNode(constructor2);
                        } else {
                            composerStartRestartGroup.useNode();
                        }
                        Composer composerM5689constructorimpl4 = Updater.m5689constructorimpl(composerStartRestartGroup);
                        Updater.m5697setimpl(composerM5689constructorimpl4, measurePolicyMaybeCachedBoxMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m5697setimpl(composerM5689constructorimpl4, currentCompositionLocalMap4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Updater.m5693initimpl(composerM5689constructorimpl4, Integer.valueOf(iHashCode4), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                        Updater.m5695reconcileimpl(composerM5689constructorimpl4, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                        Updater.m5697setimpl(composerM5689constructorimpl4, modifierMaterializeModifier4, ComposeUiNode.INSTANCE.getSetModifier());
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                        BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -391453118, "C209@9570L109,205@9379L300,213@9701L124:ContinousHorizontalPager.kt#odpykx");
                        PagerKt.m2298HorizontalPager8jOkeI(pagerState5, modifier8, null, null, 0, 0.0f, null, null, z10, false, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(-1609347262, true, new Function4() { // from class: com.cccis.cccone.app.ui.compose.component.ContinousHorizontalPagerKt$$ExternalSyntheticLambda7
                            @Override // kotlin.jvm.functions.Function4
                            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                                return ContinousHorizontalPagerKt.ContinousHorizontalPager_x8gokBg$lambda$9$0(pageContent, list, (PagerScope) obj, ((Integer) obj2).intValue(), (Composer) obj3, ((Integer) obj4).intValue());
                            }
                        }, composerStartRestartGroup, 54), composerStartRestartGroup, ((i5 >> 9) & 112) | (234881024 & (i5 << 9)), 24576, 16124);
                        modifier10 = modifier8;
                        composer3 = composerStartRestartGroup;
                        Modifier modifierAlign2 = boxScopeInstance2.align(modifier9, Alignment.INSTANCE.getBottomCenter());
                        z14 = z9;
                        f15 = f11;
                        j4 = j3;
                        paddingValues4 = paddingValues3;
                        f16 = f14;
                        i39 = i36;
                        ContinousHorizontalPager_x8gokBg$PageIndexIndicator(z14, list, pagerState5, f15, f12, f13, i39, f16, j4, iActualPageIndex, paddingValues4, modifierAlign2, composer3, 0, 0);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        composer3.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        composer3.endReplaceGroup();
                        Unit unit4 = Unit.INSTANCE;
                        modifier11 = modifier9;
                    }
                    composer3.endMovableGroup();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    f5 = f16;
                    composer2 = composer3;
                    modifier5 = modifier10;
                    f7 = f12;
                    f8 = f13;
                    z7 = z14;
                    i33 = i39;
                    z6 = z10;
                    paddingValues2 = paddingValues4;
                    f6 = f15;
                    modifier4 = modifier11;
                    j2 = j4;
                    cCCHorizontalPagerIndicatorPlacement2 = cCCHorizontalPagerIndicatorPlacement5;
                }
                scopeUpdateScope.updateScope(function2);
            }
            composerStartRestartGroup.skipToGroupEnd();
            cCCHorizontalPagerIndicatorPlacement2 = cCCHorizontalPagerIndicatorPlacement;
            modifier4 = modifier2;
            f5 = f;
            f6 = f2;
            i33 = i;
            paddingValues2 = paddingValues;
            z6 = z3;
            composer2 = composerStartRestartGroup;
            z7 = z4;
            modifier5 = modifier3;
            j2 = j;
            f7 = f3;
            f8 = f4;
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                function2 = new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.ContinousHorizontalPagerKt$$ExternalSyntheticLambda8
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return ContinousHorizontalPagerKt.ContinousHorizontalPager_x8gokBg$lambda$10(items, str, itemKey, onSelectionChanged, modifier5, z6, z7, cCCHorizontalPagerIndicatorPlacement2, modifier4, f5, f6, j2, f7, f8, i33, paddingValues2, pageContent, i2, i3, i4, (Composer) obj, ((Integer) obj2).intValue());
                    }
                };
                scopeUpdateScope = scopeUpdateScopeEndRestartGroup;
                scopeUpdateScope.updateScope(function2);
            }
        }
        i5 |= 24576;
        modifier3 = modifier;
        i6 = i4 & 32;
        if (i6 != 0) {
            i5 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
            z3 = z;
        } else {
            z3 = z;
            if ((i2 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                if (composerStartRestartGroup.changed(z3)) {
                    i7 = 131072;
                } else {
                    i7 = 65536;
                }
                i5 |= i7;
            }
        }
        i8 = i4 & 64;
        if (i8 != 0) {
            i5 |= 1572864;
            z4 = z2;
        } else {
            z4 = z2;
            if ((i2 & 1572864) == 0) {
                if (composerStartRestartGroup.changed(z4)) {
                    i9 = 1048576;
                } else {
                    i9 = 524288;
                }
                i5 |= i9;
            }
        }
        i10 = i4 & 128;
        if (i10 != 0) {
            i5 |= 12582912;
        } else if ((i2 & 12582912) == 0) {
            if (cCCHorizontalPagerIndicatorPlacement == null) {
                iOrdinal = -1;
            } else {
                iOrdinal = cCCHorizontalPagerIndicatorPlacement.ordinal();
            }
            if (composerStartRestartGroup.changed(iOrdinal)) {
                i11 = 8388608;
            } else {
                i11 = 4194304;
            }
            i5 |= i11;
        }
        i12 = i4 & 256;
        if (i12 != 0) {
            i5 |= 100663296;
        } else if ((i2 & 100663296) == 0) {
            if (composerStartRestartGroup.changed(modifier2)) {
                i13 = 67108864;
            } else {
                i13 = GroupFlagsKt.HasAuxSlotFlag;
            }
            i5 |= i13;
        }
        i14 = i4 & 512;
        if (i14 != 0) {
            if ((i2 & 805306368) == 0) {
                if (composerStartRestartGroup.changed(f)) {
                    i15 = GroupFlagsKt.HasMovableContentFlag;
                } else {
                    i15 = 268435456;
                }
                i5 |= i15;
            }
            i16 = i4 & 1024;
            if (i16 != 0) {
                i17 = i3 | 6;
            } else if ((i3 & 6) == 0) {
                if (composerStartRestartGroup.changed(f2)) {
                    i18 = 4;
                } else {
                    i18 = 2;
                }
                i17 = i3 | i18;
            } else {
                i17 = i3;
            }
            i19 = i4 & 2048;
            if (i19 != 0) {
                i17 |= 48;
            } else if ((i3 & 48) != 0) {
                if (composerStartRestartGroup.changed(j)) {
                    i20 = 32;
                } else {
                    i20 = 16;
                }
                i17 |= i20;
            }
            i21 = i17;
            i22 = i4 & 4096;
            if (i22 != 0) {
                i23 = i21 | 384;
            } else if ((i3 & 384) == 0) {
                i23 = i21 | (composerStartRestartGroup.changed(f3) ? 256 : 128);
            } else {
                i23 = i21;
            }
            i24 = i4 & 8192;
            if (i24 != 0) {
                i26 = i23 | 3072;
            } else {
                i25 = i23;
                if ((i3 & 3072) == 0) {
                    i26 = i25 | (composerStartRestartGroup.changed(f4) ? 2048 : 1024);
                } else {
                    i26 = i25;
                }
            }
            i27 = i4 & 16384;
            if (i27 != 0) {
                i29 = i26 | 24576;
            } else {
                i28 = i26;
                if ((i3 & 24576) == 0) {
                    i29 = i28 | (composerStartRestartGroup.changed(i) ? 16384 : 8192);
                } else {
                    i29 = i28;
                }
            }
            i30 = i4 & 32768;
            if (i30 != 0) {
                i29 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
            } else if ((i3 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                if (composerStartRestartGroup.changed(paddingValues)) {
                    i31 = 131072;
                } else {
                    i31 = 65536;
                }
                i29 |= i31;
            }
            if ((i3 & 1572864) == 0) {
                if (composerStartRestartGroup.changedInstance(pageContent)) {
                    i40 = 1048576;
                } else {
                    i40 = 524288;
                }
                i29 |= i40;
            }
            i32 = i29;
            if ((i5 & 306783379) == 306783378) {
                z5 = true;
            } else {
                z5 = true;
            }
            if (composerStartRestartGroup.shouldExecute(z5, i5 & 1)) {
                if (i41 != 0) {
                    modifier6 = Modifier.INSTANCE;
                } else {
                    modifier6 = modifier3;
                }
                if (i6 != 0) {
                    z8 = true;
                } else {
                    z8 = z3;
                }
                if (i8 != 0) {
                    z9 = true;
                } else {
                    z9 = z4;
                }
                if (i10 != 0) {
                    cCCHorizontalPagerIndicatorPlacement3 = CCCHorizontalPagerIndicatorPlacement.BelowPager;
                    i34 = i12;
                } else {
                    i34 = i12;
                    cCCHorizontalPagerIndicatorPlacement3 = cCCHorizontalPagerIndicatorPlacement;
                }
                if (i34 != 0) {
                    modifier7 = Modifier.INSTANCE;
                } else {
                    modifier7 = modifier2;
                }
                if (i14 != 0) {
                    fM9424constructorimpl = Dp.m9424constructorimpl(8.0f);
                } else {
                    fM9424constructorimpl = f;
                }
                if (i16 != 0) {
                    fM9424constructorimpl2 = Dp.m9424constructorimpl(8.0f);
                } else {
                    fM9424constructorimpl2 = f2;
                }
                if (i19 != 0) {
                    jM6624getWhite0d7_KjU = Color.INSTANCE.m6624getWhite0d7_KjU();
                } else {
                    jM6624getWhite0d7_KjU = j;
                }
                if (i22 != 0) {
                    f9 = 1.0f;
                } else {
                    f9 = f3;
                }
                if (i24 != 0) {
                    f10 = 0.4f;
                } else {
                    f10 = f4;
                }
                if (i27 != 0) {
                    i35 = 300;
                } else {
                    i35 = i;
                }
                if (i30 != 0) {
                    paddingValuesM2037PaddingValues0680j_4 = PaddingKt.m2037PaddingValues0680j_4(Dp.m9424constructorimpl(0.0f));
                } else {
                    paddingValuesM2037PaddingValues0680j_4 = paddingValues;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1291868297, i5, i32, "com.cccis.cccone.app.ui.compose.component.ContinousHorizontalPager (ContinousHorizontalPager.kt:62)");
                }
                if (items.isEmpty()) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    scopeUpdateScopeEndRestartGroup2 = composerStartRestartGroup.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup2 != null) {
                        return;
                    }
                    final Modifier modifier14 = modifier7;
                    function2 = new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.ContinousHorizontalPagerKt$$ExternalSyntheticLambda4
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return ContinousHorizontalPagerKt.ContinousHorizontalPager_x8gokBg$lambda$0(items, str, itemKey, onSelectionChanged, modifier6, z8, z9, cCCHorizontalPagerIndicatorPlacement3, modifier14, fM9424constructorimpl, fM9424constructorimpl2, jM6624getWhite0d7_KjU, f9, f10, i35, paddingValuesM2037PaddingValues0680j_4, pageContent, i2, i3, i4, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    };
                    scopeUpdateScope = scopeUpdateScopeEndRestartGroup2;
                } else {
                    CCCHorizontalPagerIndicatorPlacement cCCHorizontalPagerIndicatorPlacement6 = cCCHorizontalPagerIndicatorPlacement3;
                    f11 = fM9424constructorimpl2;
                    j3 = jM6624getWhite0d7_KjU;
                    f12 = f9;
                    f13 = f10;
                    i36 = i35;
                    paddingValues3 = paddingValuesM2037PaddingValues0680j_4;
                    z10 = z8;
                    f14 = fM9424constructorimpl;
                    modifier8 = modifier6;
                    modifier9 = modifier7;
                    List<? extends T> list4 = items;
                    arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list4, 10));
                    it = list4.iterator();
                    while (it.hasNext()) {
                        arrayList.add(itemKey.invoke(it.next()));
                    }
                    arrayList2 = arrayList;
                    composerStartRestartGroup.startMovableGroup(-239849768, arrayList2);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "73@3030L20,71@2913L147,77@3264L44,162@7667L540,162@7625L582,176@8254L405,176@8217L442");
                    if (items.size() > 1) {
                        i37 = Integer.MAX_VALUE;
                    } else {
                        i37 = 1;
                    }
                    int iInitialVirtualPage3 = initialVirtualPage(arrayList2, str);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -239848469, "CC(remember):ContinousHorizontalPager.kt#9igjgp");
                    zChanged = composerStartRestartGroup.changed(i37);
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (zChanged) {
                        objRememberedValue = new Function0() { // from class: com.cccis.cccone.app.ui.compose.component.ContinousHorizontalPagerKt$$ExternalSyntheticLambda5
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return Integer.valueOf(ContinousHorizontalPagerKt.ContinousHorizontalPager_x8gokBg$lambda$1$0(i37));
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    } else {
                        objRememberedValue = new Function0() { // from class: com.cccis.cccone.app.ui.compose.component.ContinousHorizontalPagerKt$$ExternalSyntheticLambda5
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return Integer.valueOf(ContinousHorizontalPagerKt.ContinousHorizontalPager_x8gokBg$lambda$1$0(i37));
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    pagerStateRememberPagerState = PagerStateKt.rememberPagerState(iInitialVirtualPage3, 0.0f, (Function0) objRememberedValue, composerStartRestartGroup, 0, 2);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -239840957, "CC(remember):ContinousHorizontalPager.kt#9igjgp");
                    objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(str, null, 2, null);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    mutableState = (MutableState) objRememberedValue2;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    mutableState.setValue(str);
                    iActualPageIndex = actualPageIndex(pagerStateRememberPagerState.getCurrentPage(), items.size());
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -239699565, "CC(remember):ContinousHorizontalPager.kt#9igjgp");
                    if ((i5 & 112) == 32) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    zChangedInstance = z11 | composerStartRestartGroup.changedInstance(arrayList2) | composerStartRestartGroup.changed(pagerStateRememberPagerState) | composerStartRestartGroup.changedInstance(items);
                    continousHorizontalPagerKt$ContinousHorizontalPager$2$1RememberedValue = composerStartRestartGroup.rememberedValue();
                    if (zChangedInstance) {
                        ContinousHorizontalPagerKt$ContinousHorizontalPager$2$1 continousHorizontalPagerKt$ContinousHorizontalPager$2$4 = new ContinousHorizontalPagerKt$ContinousHorizontalPager$2$1(str, arrayList2, pagerStateRememberPagerState, items, null);
                        str2 = str;
                        pagerState = pagerStateRememberPagerState;
                        list = items;
                        continousHorizontalPagerKt$ContinousHorizontalPager$2$1RememberedValue = continousHorizontalPagerKt$ContinousHorizontalPager$2$4;
                        composerStartRestartGroup.updateRememberedValue(continousHorizontalPagerKt$ContinousHorizontalPager$2$1RememberedValue);
                    } else {
                        ContinousHorizontalPagerKt$ContinousHorizontalPager$2$1 continousHorizontalPagerKt$ContinousHorizontalPager$2$5 = new ContinousHorizontalPagerKt$ContinousHorizontalPager$2$1(str, arrayList2, pagerStateRememberPagerState, items, null);
                        str2 = str;
                        pagerState = pagerStateRememberPagerState;
                        list = items;
                        continousHorizontalPagerKt$ContinousHorizontalPager$2$1RememberedValue = continousHorizontalPagerKt$ContinousHorizontalPager$2$5;
                        composerStartRestartGroup.updateRememberedValue(continousHorizontalPagerKt$ContinousHorizontalPager$2$1RememberedValue);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    EffectsKt.LaunchedEffect(str2, arrayList2, (Function2) continousHorizontalPagerKt$ContinousHorizontalPager$2$1RememberedValue, composerStartRestartGroup, (i5 >> 3) & 14);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -239680916, "CC(remember):ContinousHorizontalPager.kt#9igjgp");
                    boolean zChanged4 = composerStartRestartGroup.changed(pagerState) | composerStartRestartGroup.changedInstance(list) | composerStartRestartGroup.changedInstance(arrayList2);
                    if ((i5 & 7168) == 2048) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    z13 = zChanged4 | z12;
                    continousHorizontalPagerKt$ContinousHorizontalPager$3$1RememberedValue = composerStartRestartGroup.rememberedValue();
                    if (z13) {
                        continousHorizontalPagerKt$ContinousHorizontalPager$3$1RememberedValue = new ContinousHorizontalPagerKt$ContinousHorizontalPager$3$1(pagerState, list, arrayList2, onSelectionChanged, mutableState, null);
                        composerStartRestartGroup.updateRememberedValue(continousHorizontalPagerKt$ContinousHorizontalPager$3$1RememberedValue);
                    } else {
                        continousHorizontalPagerKt$ContinousHorizontalPager$3$1RememberedValue = new ContinousHorizontalPagerKt$ContinousHorizontalPager$3$1(pagerState, list, arrayList2, onSelectionChanged, mutableState, null);
                        composerStartRestartGroup.updateRememberedValue(continousHorizontalPagerKt$ContinousHorizontalPager$3$1RememberedValue);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    EffectsKt.LaunchedEffect(pagerState, arrayList2, (Function2) continousHorizontalPagerKt$ContinousHorizontalPager$3$1RememberedValue, composerStartRestartGroup, 0);
                    i38 = WhenMappings.$EnumSwitchMapping$0[cCCHorizontalPagerIndicatorPlacement6.ordinal()];
                    if (i38 != 1) {
                        boolean z17 = z9;
                        f15 = f11;
                        f16 = f14;
                        i39 = i36;
                        composerStartRestartGroup.startReplaceGroup(1160331126);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "190@8778L469");
                        Alignment.Horizontal centerHorizontally3 = Alignment.INSTANCE.getCenterHorizontally();
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                        Modifier.Companion companion5 = Modifier.INSTANCE;
                        MeasurePolicy measurePolicyColumnMeasurePolicy3 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), centerHorizontally3, composerStartRestartGroup, 48);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                        int iHashCode5 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                        CompositionLocalMap currentCompositionLocalMap5 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier5 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion5);
                        constructor = ComposeUiNode.INSTANCE.getConstructor();
                        PagerState pagerState6 = pagerState;
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                        if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        composerStartRestartGroup.startReusableNode();
                        if (composerStartRestartGroup.getInserting()) {
                            composerStartRestartGroup.createNode(constructor);
                        } else {
                            composerStartRestartGroup.useNode();
                        }
                        Composer composerM5689constructorimpl5 = Updater.m5689constructorimpl(composerStartRestartGroup);
                        Updater.m5697setimpl(composerM5689constructorimpl5, measurePolicyColumnMeasurePolicy3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m5697setimpl(composerM5689constructorimpl5, currentCompositionLocalMap5, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Updater.m5693initimpl(composerM5689constructorimpl5, Integer.valueOf(iHashCode5), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                        Updater.m5695reconcileimpl(composerM5689constructorimpl5, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                        Updater.m5697setimpl(composerM5689constructorimpl5, modifierMaterializeModifier5, ComposeUiNode.INSTANCE.getSetModifier());
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                        ColumnScopeInstance columnScopeInstance3 = ColumnScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -952659691, "C195@9050L109,191@8859L300,199@9181L48:ContinousHorizontalPager.kt#odpykx");
                        PagerKt.m2298HorizontalPager8jOkeI(pagerState6, modifier8, null, null, 0, 0.0f, null, null, z10, false, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(-491009765, true, new Function4() { // from class: com.cccis.cccone.app.ui.compose.component.ContinousHorizontalPagerKt$$ExternalSyntheticLambda6
                            @Override // kotlin.jvm.functions.Function4
                            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                                return ContinousHorizontalPagerKt.ContinousHorizontalPager_x8gokBg$lambda$8$0(pageContent, list, (PagerScope) obj, ((Integer) obj2).intValue(), (Composer) obj3, ((Integer) obj4).intValue());
                            }
                        }, composerStartRestartGroup, 54), composerStartRestartGroup, ((i5 >> 9) & 112) | ((i5 << 9) & 234881024), 24576, 16124);
                        modifier10 = modifier8;
                        composer3 = composerStartRestartGroup;
                        z14 = z17;
                        modifier11 = modifier9;
                        paddingValues4 = paddingValues3;
                        j4 = j3;
                        ContinousHorizontalPager_x8gokBg$PageIndexIndicator(z14, list, pagerState6, f15, f12, f13, i39, f16, j4, iActualPageIndex, paddingValues4, modifier11, composer3, (i5 >> 24) & 14, 0);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        composer3.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        composer3.endReplaceGroup();
                        Unit unit5 = Unit.INSTANCE;
                    } else {
                        if (i38 == 2) {
                            composerStartRestartGroup.startReplaceGroup(-239666843);
                            composerStartRestartGroup.endReplaceGroup();
                            throw new NoWhenBranchMatchedException();
                        }
                        composerStartRestartGroup.startReplaceGroup(1160902177);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "204@9353L490");
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                        Modifier.Companion companion6 = Modifier.INSTANCE;
                        MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy3 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                        int iHashCode6 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                        CompositionLocalMap currentCompositionLocalMap6 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier6 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion6);
                        constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                        PagerState pagerState7 = pagerState;
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                        if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        composerStartRestartGroup.startReusableNode();
                        if (composerStartRestartGroup.getInserting()) {
                            composerStartRestartGroup.createNode(constructor2);
                        } else {
                            composerStartRestartGroup.useNode();
                        }
                        Composer composerM5689constructorimpl6 = Updater.m5689constructorimpl(composerStartRestartGroup);
                        Updater.m5697setimpl(composerM5689constructorimpl6, measurePolicyMaybeCachedBoxMeasurePolicy3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m5697setimpl(composerM5689constructorimpl6, currentCompositionLocalMap6, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Updater.m5693initimpl(composerM5689constructorimpl6, Integer.valueOf(iHashCode6), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                        Updater.m5695reconcileimpl(composerM5689constructorimpl6, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                        Updater.m5697setimpl(composerM5689constructorimpl6, modifierMaterializeModifier6, ComposeUiNode.INSTANCE.getSetModifier());
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                        BoxScopeInstance boxScopeInstance3 = BoxScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -391453118, "C209@9570L109,205@9379L300,213@9701L124:ContinousHorizontalPager.kt#odpykx");
                        PagerKt.m2298HorizontalPager8jOkeI(pagerState7, modifier8, null, null, 0, 0.0f, null, null, z10, false, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(-1609347262, true, new Function4() { // from class: com.cccis.cccone.app.ui.compose.component.ContinousHorizontalPagerKt$$ExternalSyntheticLambda7
                            @Override // kotlin.jvm.functions.Function4
                            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                                return ContinousHorizontalPagerKt.ContinousHorizontalPager_x8gokBg$lambda$9$0(pageContent, list, (PagerScope) obj, ((Integer) obj2).intValue(), (Composer) obj3, ((Integer) obj4).intValue());
                            }
                        }, composerStartRestartGroup, 54), composerStartRestartGroup, ((i5 >> 9) & 112) | (234881024 & (i5 << 9)), 24576, 16124);
                        modifier10 = modifier8;
                        composer3 = composerStartRestartGroup;
                        Modifier modifierAlign3 = boxScopeInstance3.align(modifier9, Alignment.INSTANCE.getBottomCenter());
                        z14 = z9;
                        f15 = f11;
                        j4 = j3;
                        paddingValues4 = paddingValues3;
                        f16 = f14;
                        i39 = i36;
                        ContinousHorizontalPager_x8gokBg$PageIndexIndicator(z14, list, pagerState7, f15, f12, f13, i39, f16, j4, iActualPageIndex, paddingValues4, modifierAlign3, composer3, 0, 0);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        composer3.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        composer3.endReplaceGroup();
                        Unit unit6 = Unit.INSTANCE;
                        modifier11 = modifier9;
                    }
                    composer3.endMovableGroup();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    f5 = f16;
                    composer2 = composer3;
                    modifier5 = modifier10;
                    f7 = f12;
                    f8 = f13;
                    z7 = z14;
                    i33 = i39;
                    z6 = z10;
                    paddingValues2 = paddingValues4;
                    f6 = f15;
                    modifier4 = modifier11;
                    j2 = j4;
                    cCCHorizontalPagerIndicatorPlacement2 = cCCHorizontalPagerIndicatorPlacement6;
                }
                scopeUpdateScope.updateScope(function2);
            }
            composerStartRestartGroup.skipToGroupEnd();
            cCCHorizontalPagerIndicatorPlacement2 = cCCHorizontalPagerIndicatorPlacement;
            modifier4 = modifier2;
            f5 = f;
            f6 = f2;
            i33 = i;
            paddingValues2 = paddingValues;
            z6 = z3;
            composer2 = composerStartRestartGroup;
            z7 = z4;
            modifier5 = modifier3;
            j2 = j;
            f7 = f3;
            f8 = f4;
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                function2 = new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.ContinousHorizontalPagerKt$$ExternalSyntheticLambda8
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return ContinousHorizontalPagerKt.ContinousHorizontalPager_x8gokBg$lambda$10(items, str, itemKey, onSelectionChanged, modifier5, z6, z7, cCCHorizontalPagerIndicatorPlacement2, modifier4, f5, f6, j2, f7, f8, i33, paddingValues2, pageContent, i2, i3, i4, (Composer) obj, ((Integer) obj2).intValue());
                    }
                };
                scopeUpdateScope = scopeUpdateScopeEndRestartGroup;
                scopeUpdateScope.updateScope(function2);
            }
        }
        i5 |= 805306368;
        i16 = i4 & 1024;
        if (i16 != 0) {
            i17 = i3 | 6;
        } else if ((i3 & 6) == 0) {
            if (composerStartRestartGroup.changed(f2)) {
                i18 = 4;
            } else {
                i18 = 2;
            }
            i17 = i3 | i18;
        } else {
            i17 = i3;
        }
        i19 = i4 & 2048;
        if (i19 != 0) {
            i17 |= 48;
        } else if ((i3 & 48) != 0) {
            if (composerStartRestartGroup.changed(j)) {
                i20 = 32;
            } else {
                i20 = 16;
            }
            i17 |= i20;
        }
        i21 = i17;
        i22 = i4 & 4096;
        if (i22 != 0) {
            i23 = i21 | 384;
        } else if ((i3 & 384) == 0) {
            i23 = i21 | (composerStartRestartGroup.changed(f3) ? 256 : 128);
        } else {
            i23 = i21;
        }
        i24 = i4 & 8192;
        if (i24 != 0) {
            i26 = i23 | 3072;
        } else {
            i25 = i23;
            if ((i3 & 3072) == 0) {
                i26 = i25 | (composerStartRestartGroup.changed(f4) ? 2048 : 1024);
            } else {
                i26 = i25;
            }
        }
        i27 = i4 & 16384;
        if (i27 != 0) {
            i29 = i26 | 24576;
        } else {
            i28 = i26;
            if ((i3 & 24576) == 0) {
                i29 = i28 | (composerStartRestartGroup.changed(i) ? 16384 : 8192);
            } else {
                i29 = i28;
            }
        }
        i30 = i4 & 32768;
        if (i30 != 0) {
            i29 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
        } else if ((i3 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
            if (composerStartRestartGroup.changed(paddingValues)) {
                i31 = 131072;
            } else {
                i31 = 65536;
            }
            i29 |= i31;
        }
        if ((i3 & 1572864) == 0) {
            if (composerStartRestartGroup.changedInstance(pageContent)) {
                i40 = 1048576;
            } else {
                i40 = 524288;
            }
            i29 |= i40;
        }
        i32 = i29;
        if ((i5 & 306783379) == 306783378) {
            z5 = true;
        } else {
            z5 = true;
        }
        if (composerStartRestartGroup.shouldExecute(z5, i5 & 1)) {
            if (i41 != 0) {
                modifier6 = Modifier.INSTANCE;
            } else {
                modifier6 = modifier3;
            }
            if (i6 != 0) {
                z8 = true;
            } else {
                z8 = z3;
            }
            if (i8 != 0) {
                z9 = true;
            } else {
                z9 = z4;
            }
            if (i10 != 0) {
                cCCHorizontalPagerIndicatorPlacement3 = CCCHorizontalPagerIndicatorPlacement.BelowPager;
                i34 = i12;
            } else {
                i34 = i12;
                cCCHorizontalPagerIndicatorPlacement3 = cCCHorizontalPagerIndicatorPlacement;
            }
            if (i34 != 0) {
                modifier7 = Modifier.INSTANCE;
            } else {
                modifier7 = modifier2;
            }
            if (i14 != 0) {
                fM9424constructorimpl = Dp.m9424constructorimpl(8.0f);
            } else {
                fM9424constructorimpl = f;
            }
            if (i16 != 0) {
                fM9424constructorimpl2 = Dp.m9424constructorimpl(8.0f);
            } else {
                fM9424constructorimpl2 = f2;
            }
            if (i19 != 0) {
                jM6624getWhite0d7_KjU = Color.INSTANCE.m6624getWhite0d7_KjU();
            } else {
                jM6624getWhite0d7_KjU = j;
            }
            if (i22 != 0) {
                f9 = 1.0f;
            } else {
                f9 = f3;
            }
            if (i24 != 0) {
                f10 = 0.4f;
            } else {
                f10 = f4;
            }
            if (i27 != 0) {
                i35 = 300;
            } else {
                i35 = i;
            }
            if (i30 != 0) {
                paddingValuesM2037PaddingValues0680j_4 = PaddingKt.m2037PaddingValues0680j_4(Dp.m9424constructorimpl(0.0f));
            } else {
                paddingValuesM2037PaddingValues0680j_4 = paddingValues;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1291868297, i5, i32, "com.cccis.cccone.app.ui.compose.component.ContinousHorizontalPager (ContinousHorizontalPager.kt:62)");
            }
            if (items.isEmpty()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                scopeUpdateScopeEndRestartGroup2 = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup2 != null) {
                    return;
                }
                final Modifier modifier15 = modifier7;
                function2 = new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.ContinousHorizontalPagerKt$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return ContinousHorizontalPagerKt.ContinousHorizontalPager_x8gokBg$lambda$0(items, str, itemKey, onSelectionChanged, modifier6, z8, z9, cCCHorizontalPagerIndicatorPlacement3, modifier15, fM9424constructorimpl, fM9424constructorimpl2, jM6624getWhite0d7_KjU, f9, f10, i35, paddingValuesM2037PaddingValues0680j_4, pageContent, i2, i3, i4, (Composer) obj, ((Integer) obj2).intValue());
                    }
                };
                scopeUpdateScope = scopeUpdateScopeEndRestartGroup2;
            } else {
                CCCHorizontalPagerIndicatorPlacement cCCHorizontalPagerIndicatorPlacement7 = cCCHorizontalPagerIndicatorPlacement3;
                f11 = fM9424constructorimpl2;
                j3 = jM6624getWhite0d7_KjU;
                f12 = f9;
                f13 = f10;
                i36 = i35;
                paddingValues3 = paddingValuesM2037PaddingValues0680j_4;
                z10 = z8;
                f14 = fM9424constructorimpl;
                modifier8 = modifier6;
                modifier9 = modifier7;
                List<? extends T> list5 = items;
                arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list5, 10));
                it = list5.iterator();
                while (it.hasNext()) {
                    arrayList.add(itemKey.invoke(it.next()));
                }
                arrayList2 = arrayList;
                composerStartRestartGroup.startMovableGroup(-239849768, arrayList2);
                ComposerKt.sourceInformation(composerStartRestartGroup, "73@3030L20,71@2913L147,77@3264L44,162@7667L540,162@7625L582,176@8254L405,176@8217L442");
                if (items.size() > 1) {
                    i37 = Integer.MAX_VALUE;
                } else {
                    i37 = 1;
                }
                int iInitialVirtualPage4 = initialVirtualPage(arrayList2, str);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -239848469, "CC(remember):ContinousHorizontalPager.kt#9igjgp");
                zChanged = composerStartRestartGroup.changed(i37);
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (zChanged) {
                    objRememberedValue = new Function0() { // from class: com.cccis.cccone.app.ui.compose.component.ContinousHorizontalPagerKt$$ExternalSyntheticLambda5
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return Integer.valueOf(ContinousHorizontalPagerKt.ContinousHorizontalPager_x8gokBg$lambda$1$0(i37));
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                } else {
                    objRememberedValue = new Function0() { // from class: com.cccis.cccone.app.ui.compose.component.ContinousHorizontalPagerKt$$ExternalSyntheticLambda5
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return Integer.valueOf(ContinousHorizontalPagerKt.ContinousHorizontalPager_x8gokBg$lambda$1$0(i37));
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                pagerStateRememberPagerState = PagerStateKt.rememberPagerState(iInitialVirtualPage4, 0.0f, (Function0) objRememberedValue, composerStartRestartGroup, 0, 2);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -239840957, "CC(remember):ContinousHorizontalPager.kt#9igjgp");
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(str, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                mutableState = (MutableState) objRememberedValue2;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                mutableState.setValue(str);
                iActualPageIndex = actualPageIndex(pagerStateRememberPagerState.getCurrentPage(), items.size());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -239699565, "CC(remember):ContinousHorizontalPager.kt#9igjgp");
                if ((i5 & 112) == 32) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                zChangedInstance = z11 | composerStartRestartGroup.changedInstance(arrayList2) | composerStartRestartGroup.changed(pagerStateRememberPagerState) | composerStartRestartGroup.changedInstance(items);
                continousHorizontalPagerKt$ContinousHorizontalPager$2$1RememberedValue = composerStartRestartGroup.rememberedValue();
                if (zChangedInstance) {
                    ContinousHorizontalPagerKt$ContinousHorizontalPager$2$1 continousHorizontalPagerKt$ContinousHorizontalPager$2$6 = new ContinousHorizontalPagerKt$ContinousHorizontalPager$2$1(str, arrayList2, pagerStateRememberPagerState, items, null);
                    str2 = str;
                    pagerState = pagerStateRememberPagerState;
                    list = items;
                    continousHorizontalPagerKt$ContinousHorizontalPager$2$1RememberedValue = continousHorizontalPagerKt$ContinousHorizontalPager$2$6;
                    composerStartRestartGroup.updateRememberedValue(continousHorizontalPagerKt$ContinousHorizontalPager$2$1RememberedValue);
                } else {
                    ContinousHorizontalPagerKt$ContinousHorizontalPager$2$1 continousHorizontalPagerKt$ContinousHorizontalPager$2$7 = new ContinousHorizontalPagerKt$ContinousHorizontalPager$2$1(str, arrayList2, pagerStateRememberPagerState, items, null);
                    str2 = str;
                    pagerState = pagerStateRememberPagerState;
                    list = items;
                    continousHorizontalPagerKt$ContinousHorizontalPager$2$1RememberedValue = continousHorizontalPagerKt$ContinousHorizontalPager$2$7;
                    composerStartRestartGroup.updateRememberedValue(continousHorizontalPagerKt$ContinousHorizontalPager$2$1RememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                EffectsKt.LaunchedEffect(str2, arrayList2, (Function2) continousHorizontalPagerKt$ContinousHorizontalPager$2$1RememberedValue, composerStartRestartGroup, (i5 >> 3) & 14);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -239680916, "CC(remember):ContinousHorizontalPager.kt#9igjgp");
                boolean zChanged5 = composerStartRestartGroup.changed(pagerState) | composerStartRestartGroup.changedInstance(list) | composerStartRestartGroup.changedInstance(arrayList2);
                if ((i5 & 7168) == 2048) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                z13 = zChanged5 | z12;
                continousHorizontalPagerKt$ContinousHorizontalPager$3$1RememberedValue = composerStartRestartGroup.rememberedValue();
                if (z13) {
                    continousHorizontalPagerKt$ContinousHorizontalPager$3$1RememberedValue = new ContinousHorizontalPagerKt$ContinousHorizontalPager$3$1(pagerState, list, arrayList2, onSelectionChanged, mutableState, null);
                    composerStartRestartGroup.updateRememberedValue(continousHorizontalPagerKt$ContinousHorizontalPager$3$1RememberedValue);
                } else {
                    continousHorizontalPagerKt$ContinousHorizontalPager$3$1RememberedValue = new ContinousHorizontalPagerKt$ContinousHorizontalPager$3$1(pagerState, list, arrayList2, onSelectionChanged, mutableState, null);
                    composerStartRestartGroup.updateRememberedValue(continousHorizontalPagerKt$ContinousHorizontalPager$3$1RememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                EffectsKt.LaunchedEffect(pagerState, arrayList2, (Function2) continousHorizontalPagerKt$ContinousHorizontalPager$3$1RememberedValue, composerStartRestartGroup, 0);
                i38 = WhenMappings.$EnumSwitchMapping$0[cCCHorizontalPagerIndicatorPlacement7.ordinal()];
                if (i38 != 1) {
                    boolean z18 = z9;
                    f15 = f11;
                    f16 = f14;
                    i39 = i36;
                    composerStartRestartGroup.startReplaceGroup(1160331126);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "190@8778L469");
                    Alignment.Horizontal centerHorizontally4 = Alignment.INSTANCE.getCenterHorizontally();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                    Modifier.Companion companion7 = Modifier.INSTANCE;
                    MeasurePolicy measurePolicyColumnMeasurePolicy4 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), centerHorizontally4, composerStartRestartGroup, 48);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                    int iHashCode7 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                    CompositionLocalMap currentCompositionLocalMap7 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier7 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion7);
                    constructor = ComposeUiNode.INSTANCE.getConstructor();
                    PagerState pagerState8 = pagerState;
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composerStartRestartGroup.startReusableNode();
                    if (composerStartRestartGroup.getInserting()) {
                        composerStartRestartGroup.createNode(constructor);
                    } else {
                        composerStartRestartGroup.useNode();
                    }
                    Composer composerM5689constructorimpl7 = Updater.m5689constructorimpl(composerStartRestartGroup);
                    Updater.m5697setimpl(composerM5689constructorimpl7, measurePolicyColumnMeasurePolicy4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m5697setimpl(composerM5689constructorimpl7, currentCompositionLocalMap7, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Updater.m5693initimpl(composerM5689constructorimpl7, Integer.valueOf(iHashCode7), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                    Updater.m5695reconcileimpl(composerM5689constructorimpl7, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                    Updater.m5697setimpl(composerM5689constructorimpl7, modifierMaterializeModifier7, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                    ColumnScopeInstance columnScopeInstance4 = ColumnScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -952659691, "C195@9050L109,191@8859L300,199@9181L48:ContinousHorizontalPager.kt#odpykx");
                    PagerKt.m2298HorizontalPager8jOkeI(pagerState8, modifier8, null, null, 0, 0.0f, null, null, z10, false, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(-491009765, true, new Function4() { // from class: com.cccis.cccone.app.ui.compose.component.ContinousHorizontalPagerKt$$ExternalSyntheticLambda6
                        @Override // kotlin.jvm.functions.Function4
                        public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                            return ContinousHorizontalPagerKt.ContinousHorizontalPager_x8gokBg$lambda$8$0(pageContent, list, (PagerScope) obj, ((Integer) obj2).intValue(), (Composer) obj3, ((Integer) obj4).intValue());
                        }
                    }, composerStartRestartGroup, 54), composerStartRestartGroup, ((i5 >> 9) & 112) | ((i5 << 9) & 234881024), 24576, 16124);
                    modifier10 = modifier8;
                    composer3 = composerStartRestartGroup;
                    z14 = z18;
                    modifier11 = modifier9;
                    paddingValues4 = paddingValues3;
                    j4 = j3;
                    ContinousHorizontalPager_x8gokBg$PageIndexIndicator(z14, list, pagerState8, f15, f12, f13, i39, f16, j4, iActualPageIndex, paddingValues4, modifier11, composer3, (i5 >> 24) & 14, 0);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    composer3.endReplaceGroup();
                    Unit unit7 = Unit.INSTANCE;
                } else {
                    if (i38 == 2) {
                        composerStartRestartGroup.startReplaceGroup(-239666843);
                        composerStartRestartGroup.endReplaceGroup();
                        throw new NoWhenBranchMatchedException();
                    }
                    composerStartRestartGroup.startReplaceGroup(1160902177);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "204@9353L490");
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                    Modifier.Companion companion8 = Modifier.INSTANCE;
                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy4 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                    int iHashCode8 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                    CompositionLocalMap currentCompositionLocalMap8 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier8 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion8);
                    constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                    PagerState pagerState9 = pagerState;
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composerStartRestartGroup.startReusableNode();
                    if (composerStartRestartGroup.getInserting()) {
                        composerStartRestartGroup.createNode(constructor2);
                    } else {
                        composerStartRestartGroup.useNode();
                    }
                    Composer composerM5689constructorimpl8 = Updater.m5689constructorimpl(composerStartRestartGroup);
                    Updater.m5697setimpl(composerM5689constructorimpl8, measurePolicyMaybeCachedBoxMeasurePolicy4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m5697setimpl(composerM5689constructorimpl8, currentCompositionLocalMap8, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Updater.m5693initimpl(composerM5689constructorimpl8, Integer.valueOf(iHashCode8), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                    Updater.m5695reconcileimpl(composerM5689constructorimpl8, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                    Updater.m5697setimpl(composerM5689constructorimpl8, modifierMaterializeModifier8, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                    BoxScopeInstance boxScopeInstance4 = BoxScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -391453118, "C209@9570L109,205@9379L300,213@9701L124:ContinousHorizontalPager.kt#odpykx");
                    PagerKt.m2298HorizontalPager8jOkeI(pagerState9, modifier8, null, null, 0, 0.0f, null, null, z10, false, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(-1609347262, true, new Function4() { // from class: com.cccis.cccone.app.ui.compose.component.ContinousHorizontalPagerKt$$ExternalSyntheticLambda7
                        @Override // kotlin.jvm.functions.Function4
                        public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                            return ContinousHorizontalPagerKt.ContinousHorizontalPager_x8gokBg$lambda$9$0(pageContent, list, (PagerScope) obj, ((Integer) obj2).intValue(), (Composer) obj3, ((Integer) obj4).intValue());
                        }
                    }, composerStartRestartGroup, 54), composerStartRestartGroup, ((i5 >> 9) & 112) | (234881024 & (i5 << 9)), 24576, 16124);
                    modifier10 = modifier8;
                    composer3 = composerStartRestartGroup;
                    Modifier modifierAlign4 = boxScopeInstance4.align(modifier9, Alignment.INSTANCE.getBottomCenter());
                    z14 = z9;
                    f15 = f11;
                    j4 = j3;
                    paddingValues4 = paddingValues3;
                    f16 = f14;
                    i39 = i36;
                    ContinousHorizontalPager_x8gokBg$PageIndexIndicator(z14, list, pagerState9, f15, f12, f13, i39, f16, j4, iActualPageIndex, paddingValues4, modifierAlign4, composer3, 0, 0);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    composer3.endReplaceGroup();
                    Unit unit8 = Unit.INSTANCE;
                    modifier11 = modifier9;
                }
                composer3.endMovableGroup();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                f5 = f16;
                composer2 = composer3;
                modifier5 = modifier10;
                f7 = f12;
                f8 = f13;
                z7 = z14;
                i33 = i39;
                z6 = z10;
                paddingValues2 = paddingValues4;
                f6 = f15;
                modifier4 = modifier11;
                j2 = j4;
                cCCHorizontalPagerIndicatorPlacement2 = cCCHorizontalPagerIndicatorPlacement7;
            }
            scopeUpdateScope.updateScope(function2);
        }
        composerStartRestartGroup.skipToGroupEnd();
        cCCHorizontalPagerIndicatorPlacement2 = cCCHorizontalPagerIndicatorPlacement;
        modifier4 = modifier2;
        f5 = f;
        f6 = f2;
        i33 = i;
        paddingValues2 = paddingValues;
        z6 = z3;
        composer2 = composerStartRestartGroup;
        z7 = z4;
        modifier5 = modifier3;
        j2 = j;
        f7 = f3;
        f8 = f4;
        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            function2 = new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.ContinousHorizontalPagerKt$$ExternalSyntheticLambda8
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ContinousHorizontalPagerKt.ContinousHorizontalPager_x8gokBg$lambda$10(items, str, itemKey, onSelectionChanged, modifier5, z6, z7, cCCHorizontalPagerIndicatorPlacement2, modifier4, f5, f6, j2, f7, f8, i33, paddingValues2, pageContent, i2, i3, i4, (Composer) obj, ((Integer) obj2).intValue());
                }
            };
            scopeUpdateScope = scopeUpdateScopeEndRestartGroup;
            scopeUpdateScope.updateScope(function2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String ContinousHorizontalPager_x8gokBg$lambda$3(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    private static final <T> void ContinousHorizontalPager_x8gokBg$PageIndexIndicator(boolean z, final List<? extends T> list, final PagerState pagerState, final float f, final float f2, final float f3, final int i, final float f4, final long j, final int i2, final PaddingValues paddingValues, Modifier modifier, Composer composer, int i3, int i4) {
        composer.startReplaceGroup(-150587631);
        ComposerKt.sourceInformation(composer, "C(PageIndexIndicator)N(modifier)88@3680L3925,88@3640L3965:ContinousHorizontalPager.kt#odpykx");
        Modifier.Companion companion = (i4 & 1) != 0 ? Modifier.INSTANCE : modifier;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-150587631, i3, -1, "com.cccis.cccone.app.ui.compose.component.ContinousHorizontalPager.<anonymous>.PageIndexIndicator (ContinousHorizontalPager.kt:83)");
        }
        if (!z || list.size() <= 1) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            composer.endReplaceGroup();
        } else {
            BoxWithConstraintsKt.BoxWithConstraints(companion, null, false, ComposableLambdaKt.rememberComposableLambda(1492807143, true, new Function3() { // from class: com.cccis.cccone.app.ui.compose.component.ContinousHorizontalPagerKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return ContinousHorizontalPagerKt.ContinousHorizontalPager_x8gokBg$PageIndexIndicator$lambda$5(list, pagerState, f, f2, f3, i, f4, j, i2, paddingValues, (BoxWithConstraintsScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composer, 54), composer, (i3 & 14) | 3072, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            composer.endReplaceGroup();
        }
    }

    static final Unit ContinousHorizontalPager_x8gokBg$PageIndexIndicator$lambda$5(final List list, PagerState pagerState, float f, final float f2, final float f3, final int i, final float f4, final long j, int i2, PaddingValues paddingValues, BoxWithConstraintsScope BoxWithConstraints, Composer composer, int i3) {
        int i4;
        PagerState pagerState2;
        Integer num;
        Object obj;
        Intrinsics.checkNotNullParameter(BoxWithConstraints, "$this$BoxWithConstraints");
        ComposerKt.sourceInformation(composer, "C89@3723L23,90@3784L24,91@3849L49,92@3942L7,108@4945L678,108@4906L717,129@6046L1545,123@5641L1950:ContinousHorizontalPager.kt#odpykx");
        if ((i3 & 6) == 0) {
            i4 = i3 | (composer.changed(BoxWithConstraints) ? 4 : 2);
        } else {
            i4 = i3;
        }
        if (!composer.shouldExecute((i4 & 19) != 18, i4 & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1492807143, i4, -1, "com.cccis.cccone.app.ui.compose.component.ContinousHorizontalPager.<anonymous>.PageIndexIndicator.<anonymous> (ContinousHorizontalPager.kt:89)");
            }
            LazyListState lazyListStateRememberLazyListState = LazyListStateKt.rememberLazyListState(0, 0, composer, 0, 3);
            ComposerKt.sourceInformationMarkerStart(composer, 773894976, "CC(rememberCoroutineScope)N(getContext)616@28039L68:Effects.kt#9igjgp");
            ComposerKt.sourceInformationMarkerStart(composer, 683736516, "CC(remember):Effects.kt#9igjgp");
            Object objRememberedValue = composer.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composer);
                composer.updateRememberedValue(objRememberedValue);
            }
            final CoroutineScope coroutineScope = (CoroutineScope) objRememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, 68593016, "CC(remember):ContinousHorizontalPager.kt#9igjgp");
            Object objRememberedValue2 = composer.rememberedValue();
            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = SnapshotIntStateKt.mutableIntStateOf(i2);
                composer.updateRememberedValue(objRememberedValue2);
            }
            final MutableIntState mutableIntState = (MutableIntState) objRememberedValue2;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ProvidableCompositionLocal<Density> localDensity = CompositionLocalsKt.getLocalDensity();
            ComposerKt.sourceInformationMarkerStart(composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = composer.consume(localDensity);
            ComposerKt.sourceInformationMarkerEnd(composer);
            Density density = (Density) objConsume;
            LayoutDirection layoutDirection = LayoutDirection.Ltr;
            int iM9377getMaxWidthimpl = Constraints.m9377getMaxWidthimpl(BoxWithConstraints.mo1938getConstraintsmsEJaDk());
            int iMo1625roundToPx0680j_4 = density.mo1625roundToPx0680j_4(f4);
            int size = (list.size() * iMo1625roundToPx0680j_4) + (RangesKt.coerceAtLeast(list.size() - 1, 0) * density.mo1625roundToPx0680j_4(f));
            int iMax = Math.max(density.mo1625roundToPx0680j_4(paddingValues.mo1994calculateLeftPaddingu2uoSUM(layoutDirection)), density.mo1625roundToPx0680j_4(paddingValues.mo1995calculateRightPaddingu2uoSUM(layoutDirection)));
            if (iM9377getMaxWidthimpl > 0) {
                iMax = Math.max((iM9377getMaxWidthimpl - size) / 2, iMax);
            }
            int i5 = iMax;
            Integer numValueOf = Integer.valueOf(list.size());
            ComposerKt.sourceInformationMarkerStart(composer, 68628717, "CC(remember):ContinousHorizontalPager.kt#9igjgp");
            boolean zChanged = composer.changed(pagerState) | composer.changedInstance(list) | composer.changed(iM9377getMaxWidthimpl) | composer.changed(iMo1625roundToPx0680j_4) | composer.changed(lazyListStateRememberLazyListState);
            Object objRememberedValue3 = composer.rememberedValue();
            if (zChanged || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                pagerState2 = pagerState;
                num = numValueOf;
                obj = (Function2) new ContinousHorizontalPagerKt$ContinousHorizontalPager$PageIndexIndicator$1$1$1(pagerState2, list, iM9377getMaxWidthimpl, iMo1625roundToPx0680j_4, lazyListStateRememberLazyListState, mutableIntState, null);
                composer.updateRememberedValue(obj);
            } else {
                pagerState2 = pagerState;
                num = numValueOf;
                obj = objRememberedValue3;
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            EffectsKt.LaunchedEffect(pagerState2, num, (Function2) obj, composer, 0);
            Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            PaddingValues paddingValuesM2039PaddingValuesYgX7TsA$default = PaddingKt.m2039PaddingValuesYgX7TsA$default(density.mo1628toDpu2uoSUM(i5), 0.0f, 2, null);
            Arrangement.HorizontalOrVertical horizontalOrVerticalM1914spacedBy0680j_4 = Arrangement.INSTANCE.m1914spacedBy0680j_4(f);
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart(composer, 68664816, "CC(remember):ContinousHorizontalPager.kt#9igjgp");
            boolean zChangedInstance = composer.changedInstance(list) | composer.changed(f2) | composer.changed(f3) | composer.changed(i) | composer.changed(f4) | composer.changed(j) | composer.changedInstance(coroutineScope) | composer.changed(pagerState2);
            Object objRememberedValue4 = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                final PagerState pagerState3 = pagerState2;
                Object obj2 = new Function1() { // from class: com.cccis.cccone.app.ui.compose.component.ContinousHorizontalPagerKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj3) {
                        return ContinousHorizontalPagerKt.ContinousHorizontalPager_x8gokBg$PageIndexIndicator$lambda$5$8$0(list, f2, f3, i, f4, j, coroutineScope, pagerState3, mutableIntState, (LazyListScope) obj3);
                    }
                };
                composer.updateRememberedValue(obj2);
                objRememberedValue4 = obj2;
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            LazyDslKt.LazyRow(modifierFillMaxWidth$default, lazyListStateRememberLazyListState, paddingValuesM2039PaddingValuesYgX7TsA$default, false, horizontalOrVerticalM1914spacedBy0680j_4, centerVertically, null, false, null, (Function1) objRememberedValue4, composer, 196614, 456);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    private static final int ContinousHorizontalPager_x8gokBg$PageIndexIndicator$lambda$5$1(MutableIntState mutableIntState) {
        return mutableIntState.getIntValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ContinousHorizontalPager_x8gokBg$PageIndexIndicator$lambda$5$8$0(final List list, final float f, final float f2, final int i, final float f3, final long j, final CoroutineScope coroutineScope, final PagerState pagerState, final MutableIntState mutableIntState, LazyListScope LazyRow) {
        Intrinsics.checkNotNullParameter(LazyRow, "$this$LazyRow");
        LazyListScope.items$default(LazyRow, list.size(), null, null, ComposableLambdaKt.composableLambdaInstance(-1562222149, true, new Function4() { // from class: com.cccis.cccone.app.ui.compose.component.ContinousHorizontalPagerKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function4
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                return ContinousHorizontalPagerKt.ContinousHorizontalPager_x8gokBg$PageIndexIndicator$lambda$5$8$0$0(f, f2, i, f3, j, coroutineScope, pagerState, list, mutableIntState, (LazyItemScope) obj, ((Integer) obj2).intValue(), (Composer) obj3, ((Integer) obj4).intValue());
            }
        }), 6, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ContinousHorizontalPager_x8gokBg$PageIndexIndicator$lambda$5$8$0$0(float f, float f2, int i, float f3, long j, final CoroutineScope coroutineScope, final PagerState pagerState, final List list, MutableIntState mutableIntState, LazyItemScope items, final int i2, Composer composer, int i3) {
        int i4;
        Intrinsics.checkNotNullParameter(items, "$this$items");
        ComposerKt.sourceInformation(composer, "CN(index)132@6209L332,145@6943L582,138@6567L984:ContinousHorizontalPager.kt#odpykx");
        if ((i3 & 48) == 0) {
            i4 = i3 | (composer.changed(i2) ? 32 : 16);
        } else {
            i4 = i3;
        }
        if (!composer.shouldExecute((i4 & 145) != 144, i4 & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1562222149, i4, -1, "com.cccis.cccone.app.ui.compose.component.ContinousHorizontalPager.<anonymous>.PageIndexIndicator.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ContinousHorizontalPager.kt:131)");
            }
            Modifier modifierM1454backgroundbw27NRU = BackgroundKt.m1454backgroundbw27NRU(SizeKt.m2090size3ABfNKs(Modifier.INSTANCE, f3), Color.m6586copywmQWz5c$default(j, ContinousHorizontalPager_x8gokBg$PageIndexIndicator$lambda$5$8$0$0$0(AnimateAsStateKt.animateFloatAsState(ContinousHorizontalPager_x8gokBg$PageIndexIndicator$lambda$5$1(mutableIntState) == i2 ? f : f2, AnimationSpecKt.tween$default(i, 0, null, 6, null), 0.0f, "ContinousHorizontalPagerDotAlpha", null, composer, 3072, 20)), 0.0f, 0.0f, 0.0f, 14, null), RoundedCornerShapeKt.getCircleShape());
            ComposerKt.sourceInformationMarkerStart(composer, 1943096417, "CC(remember):ContinousHorizontalPager.kt#9igjgp");
            boolean zChangedInstance = composer.changedInstance(coroutineScope) | composer.changed(pagerState) | ((i4 & 112) == 32) | composer.changedInstance(list);
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.cccis.cccone.app.ui.compose.component.ContinousHorizontalPagerKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ContinousHorizontalPagerKt.ContinousHorizontalPager_x8gokBg$PageIndexIndicator$lambda$5$8$0$0$1$0(coroutineScope, pagerState, i2, list);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            BoxKt.Box(ClickableKt.m1490clickableoSLSa3U$default(modifierM1454backgroundbw27NRU, false, null, null, null, (Function0) objRememberedValue, 15, null), composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ContinousHorizontalPager_x8gokBg$PageIndexIndicator$lambda$5$8$0$0$1$0(CoroutineScope coroutineScope, PagerState pagerState, int i, List list) {
        BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new ContinousHorizontalPagerKt$ContinousHorizontalPager$PageIndexIndicator$1$3$1$1$1$1$1(pagerState, i, list, null), 3, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ContinousHorizontalPager_x8gokBg$lambda$8$0(Function3 function3, List list, PagerScope HorizontalPager, int i, Composer composer, int i2) {
        Intrinsics.checkNotNullParameter(HorizontalPager, "$this$HorizontalPager");
        ComposerKt.sourceInformation(composer, "CN(page)196@9084L53:ContinousHorizontalPager.kt#odpykx");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-491009765, i2, -1, "com.cccis.cccone.app.ui.compose.component.ContinousHorizontalPager.<anonymous>.<anonymous>.<anonymous> (ContinousHorizontalPager.kt:196)");
        }
        function3.invoke(list.get(actualPageIndex(i, list.size())), composer, 0);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ContinousHorizontalPager_x8gokBg$lambda$9$0(Function3 function3, List list, PagerScope HorizontalPager, int i, Composer composer, int i2) {
        Intrinsics.checkNotNullParameter(HorizontalPager, "$this$HorizontalPager");
        ComposerKt.sourceInformation(composer, "CN(page)210@9604L53:ContinousHorizontalPager.kt#odpykx");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1609347262, i2, -1, "com.cccis.cccone.app.ui.compose.component.ContinousHorizontalPager.<anonymous>.<anonymous>.<anonymous> (ContinousHorizontalPager.kt:210)");
        }
        function3.invoke(list.get(actualPageIndex(i, list.size())), composer, 0);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int actualPageIndex(int i, int i2) {
        if (i2 <= 0) {
            return 0;
        }
        return ((i % i2) + i2) % i2;
    }

    private static final int initialVirtualPage(List<String> list, String str) {
        if (list.size() <= 1) {
            return 0;
        }
        Integer numValueOf = Integer.valueOf(CollectionsKt.indexOf((List<? extends String>) list, str));
        if (numValueOf.intValue() < 0) {
            numValueOf = null;
        }
        return (LockFreeTaskQueueCore.MAX_CAPACITY_MASK - (LockFreeTaskQueueCore.MAX_CAPACITY_MASK % list.size())) + (numValueOf != null ? numValueOf.intValue() : 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int nearestVirtualPage(int i, int i2, int i3) {
        Object obj;
        if (i3 <= 1) {
            return 0;
        }
        int i4 = i / i3;
        List listListOf = CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf((i4 * i3) + i2), Integer.valueOf(((i4 - 1) * i3) + i2), Integer.valueOf(((i4 + 1) * i3) + i2)});
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : listListOf) {
            int iIntValue = ((Number) obj2).intValue();
            if (iIntValue >= 0 && iIntValue < Integer.MAX_VALUE) {
                arrayList.add(obj2);
            }
        }
        Iterator it = arrayList.iterator();
        if (it.hasNext()) {
            Object next = it.next();
            if (it.hasNext()) {
                int iAbs = Math.abs(((Number) next).intValue() - i);
                do {
                    Object next2 = it.next();
                    int iAbs2 = Math.abs(((Number) next2).intValue() - i);
                    if (iAbs > iAbs2) {
                        next = next2;
                        iAbs = iAbs2;
                    }
                } while (it.hasNext());
            }
            obj = next;
        } else {
            obj = null;
        }
        Integer num = (Integer) obj;
        return num != null ? num.intValue() : i2;
    }

    private static final float ContinousHorizontalPager_x8gokBg$PageIndexIndicator$lambda$5$8$0$0$0(State<Float> state) {
        return state.getValue().floatValue();
    }
}
