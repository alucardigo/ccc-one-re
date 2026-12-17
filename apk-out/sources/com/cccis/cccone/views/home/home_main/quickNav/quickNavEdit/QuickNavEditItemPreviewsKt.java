package com.cccis.cccone.views.home.home_main.quickNav.quickNavEdit;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import com.cccis.cccone.constants.EventNames;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: QuickNavEditItemPreviews.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\u001a\r\u0010\u0000\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010\u0002\u001a\r\u0010\u0003\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010\u0002\u001a\r\u0010\u0004\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010\u0002\u001a\r\u0010\u0005\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010\u0002\u001a\r\u0010\u0006\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010\u0002¨\u0006\u0007"}, d2 = {"Preview_QuickNavEditItemView_Scan", "", "(Landroidx/compose/runtime/Composer;I)V", "Preview_QuickNavEditItemView_FastID", "Preview_QuickNavEditItemView_KPIs", "Preview_QuickNavEditItemView_Diagnostics", "Preview_QuickNavEditItemView_MyPay", "androidApp"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class QuickNavEditItemPreviewsKt {
    static final Unit Preview_QuickNavEditItemView_Diagnostics$lambda$0(int i, Composer composer, int i2) {
        Preview_QuickNavEditItemView_Diagnostics(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit Preview_QuickNavEditItemView_FastID$lambda$0(int i, Composer composer, int i2) {
        Preview_QuickNavEditItemView_FastID(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit Preview_QuickNavEditItemView_KPIs$lambda$0(int i, Composer composer, int i2) {
        Preview_QuickNavEditItemView_KPIs(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit Preview_QuickNavEditItemView_MyPay$lambda$0(int i, Composer composer, int i2) {
        Preview_QuickNavEditItemView_MyPay(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit Preview_QuickNavEditItemView_Scan$lambda$0(int i, Composer composer, int i2) {
        Preview_QuickNavEditItemView_Scan(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void Preview_QuickNavEditItemView_Scan(Composer composer, final int i) {
        Composer composerStartRestartGroup = composer.startRestartGroup(-1093997678);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(Preview_QuickNavEditItemView_Scan)9@343L83:QuickNavEditItemPreviews.kt#798cup");
        if (!composerStartRestartGroup.shouldExecute(i != 0, i & 1)) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1093997678, i, -1, "com.cccis.cccone.views.home.home_main.quickNav.quickNavEdit.Preview_QuickNavEditItemView_Scan (QuickNavEditItemPreviews.kt:8)");
            }
            QuickNavEditItemViewKt.QuickNavEditItemView(new QuickNavEditItemViewModel(new QuickNavSettingModel(QuickNavSettingType.Scan, "Scan", false, false, false, false, 60, null)), null, composerStartRestartGroup, 0, 2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.home.home_main.quickNav.quickNavEdit.QuickNavEditItemPreviewsKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return QuickNavEditItemPreviewsKt.Preview_QuickNavEditItemView_Scan$lambda$0(i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final void Preview_QuickNavEditItemView_FastID(Composer composer, final int i) {
        Composer composerStartRestartGroup = composer.startRestartGroup(-433745192);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(Preview_QuickNavEditItemView_FastID)15@522L88:QuickNavEditItemPreviews.kt#798cup");
        if (!composerStartRestartGroup.shouldExecute(i != 0, i & 1)) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-433745192, i, -1, "com.cccis.cccone.views.home.home_main.quickNav.quickNavEdit.Preview_QuickNavEditItemView_FastID (QuickNavEditItemPreviews.kt:14)");
            }
            QuickNavEditItemViewKt.QuickNavEditItemView(new QuickNavEditItemViewModel(new QuickNavSettingModel(QuickNavSettingType.FastID, EventNames.Categories.EVENT_CATEGORY_FASTID, false, false, false, false, 60, null)), null, composerStartRestartGroup, 0, 2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.home.home_main.quickNav.quickNavEdit.QuickNavEditItemPreviewsKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return QuickNavEditItemPreviewsKt.Preview_QuickNavEditItemView_FastID$lambda$0(i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final void Preview_QuickNavEditItemView_KPIs(Composer composer, final int i) {
        Composer composerStartRestartGroup = composer.startRestartGroup(414171264);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(Preview_QuickNavEditItemView_KPIs)21@704L83:QuickNavEditItemPreviews.kt#798cup");
        if (!composerStartRestartGroup.shouldExecute(i != 0, i & 1)) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(414171264, i, -1, "com.cccis.cccone.views.home.home_main.quickNav.quickNavEdit.Preview_QuickNavEditItemView_KPIs (QuickNavEditItemPreviews.kt:20)");
            }
            QuickNavEditItemViewKt.QuickNavEditItemView(new QuickNavEditItemViewModel(new QuickNavSettingModel(QuickNavSettingType.KPIs, "KPIs", false, false, false, false, 60, null)), null, composerStartRestartGroup, 0, 2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.home.home_main.quickNav.quickNavEdit.QuickNavEditItemPreviewsKt$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return QuickNavEditItemPreviewsKt.Preview_QuickNavEditItemView_KPIs$lambda$0(i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final void Preview_QuickNavEditItemView_Diagnostics(Composer composer, final int i) {
        Composer composerStartRestartGroup = composer.startRestartGroup(99640199);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(Preview_QuickNavEditItemView_Diagnostics)27@888L97:QuickNavEditItemPreviews.kt#798cup");
        if (!composerStartRestartGroup.shouldExecute(i != 0, i & 1)) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(99640199, i, -1, "com.cccis.cccone.views.home.home_main.quickNav.quickNavEdit.Preview_QuickNavEditItemView_Diagnostics (QuickNavEditItemPreviews.kt:26)");
            }
            QuickNavEditItemViewKt.QuickNavEditItemView(new QuickNavEditItemViewModel(new QuickNavSettingModel(QuickNavSettingType.Diagnostics, EventNames.Categories.EVENT_CATEGORY_DIAGNOSTICS, false, false, false, false, 60, null)), null, composerStartRestartGroup, 0, 2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.home.home_main.quickNav.quickNavEdit.QuickNavEditItemPreviewsKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return QuickNavEditItemPreviewsKt.Preview_QuickNavEditItemView_Diagnostics$lambda$0(i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final void Preview_QuickNavEditItemView_MyPay(Composer composer, final int i) {
        Composer composerStartRestartGroup = composer.startRestartGroup(-1150255785);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(Preview_QuickNavEditItemView_MyPay)33@1080L86:QuickNavEditItemPreviews.kt#798cup");
        if (!composerStartRestartGroup.shouldExecute(i != 0, i & 1)) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1150255785, i, -1, "com.cccis.cccone.views.home.home_main.quickNav.quickNavEdit.Preview_QuickNavEditItemView_MyPay (QuickNavEditItemPreviews.kt:32)");
            }
            QuickNavEditItemViewKt.QuickNavEditItemView(new QuickNavEditItemViewModel(new QuickNavSettingModel(QuickNavSettingType.MyPay, "My Pay", false, false, false, false, 60, null)), null, composerStartRestartGroup, 0, 2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.home.home_main.quickNav.quickNavEdit.QuickNavEditItemPreviewsKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return QuickNavEditItemPreviewsKt.Preview_QuickNavEditItemView_MyPay$lambda$0(i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }
}
