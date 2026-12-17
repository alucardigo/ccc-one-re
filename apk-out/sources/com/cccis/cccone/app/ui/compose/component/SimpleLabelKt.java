package com.cccis.cccone.app.ui.compose.component;

import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SimpleLabel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\"\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a1\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\tH\u0007¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"SimpleLabel", "", "text", "", "fontSize", "", TypedValues.Custom.S_COLOR, "Landroidx/compose/ui/graphics/Color;", "weight", "Landroidx/compose/ui/text/font/FontWeight;", "SimpleLabel-cf5BqRc", "(Ljava/lang/String;IJLandroidx/compose/ui/text/font/FontWeight;Landroidx/compose/runtime/Composer;II)V", "androidApp"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class SimpleLabelKt {
    static final Unit SimpleLabel_cf5BqRc$lambda$0(String str, int i, long j, FontWeight fontWeight, int i2, int i3, Composer composer, int i4) {
        m10696SimpleLabelcf5BqRc(str, i, j, fontWeight, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1), i3);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:38:0x0071  */
    /* JADX WARN: Code duplicated, block: B:39:0x0073  */
    /* JADX WARN: Code duplicated, block: B:42:0x007c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:43:0x007e  */
    /* JADX WARN: Code duplicated, block: B:44:0x0085  */
    /* JADX WARN: Code duplicated, block: B:47:0x008c  */
    /* JADX WARN: Code duplicated, block: B:50:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:52:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:55:0x00de  */
    /* JADX WARN: Code duplicated, block: B:57:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: SimpleLabel-cf5BqRc, reason: not valid java name */
    public static final void m10696SimpleLabelcf5BqRc(final String text, final int i, final long j, FontWeight fontWeight, Composer composer, final int i2, final int i3) {
        int i4;
        FontWeight fontWeight2;
        boolean z;
        Composer composer2;
        final FontWeight fontWeight3;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        FontWeight normal;
        Intrinsics.checkNotNullParameter(text, "text");
        Composer composerStartRestartGroup = composer.startRestartGroup(1220385489);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(SimpleLabel)N(text,fontSize,color:c#ui.graphics.Color,weight)13@448L146:SimpleLabel.kt#odpykx");
        if ((i2 & 6) == 0) {
            i4 = (composerStartRestartGroup.changed(text) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= composerStartRestartGroup.changed(i) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i4 |= composerStartRestartGroup.changed(j) ? 256 : 128;
        }
        int i5 = i3 & 8;
        if (i5 == 0) {
            if ((i2 & 3072) == 0) {
                fontWeight2 = fontWeight;
                i4 |= composerStartRestartGroup.changed(fontWeight2) ? 2048 : 1024;
            }
            if ((i4 & 1171) != 1170) {
                z = true;
            } else {
                z = false;
            }
            if (composerStartRestartGroup.shouldExecute(z, i4 & 1)) {
                composer2 = composerStartRestartGroup;
                composer2.skipToGroupEnd();
                fontWeight3 = fontWeight2;
            } else {
                if (i5 != 0) {
                    normal = FontWeight.INSTANCE.getNormal();
                } else {
                    normal = fontWeight2;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1220385489, i4, -1, "com.cccis.cccone.app.ui.compose.component.SimpleLabel (SimpleLabel.kt:12)");
                }
                composer2 = composerStartRestartGroup;
                TextKt.m4297TextNvy7gAk(text, null, j, null, TextUnitKt.getSp(Dp.m9424constructorimpl(i)), null, normal, null, 0L, null, null, 0L, 0, false, 1, 0, null, null, composer2, (i4 & 910) | ((i4 << 9) & 3670016), 24576, 245674);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                fontWeight3 = normal;
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.SimpleLabelKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return SimpleLabelKt.SimpleLabel_cf5BqRc$lambda$0(text, i, j, fontWeight3, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i4 |= 3072;
        fontWeight2 = fontWeight;
        if ((i4 & 1171) != 1170) {
            z = true;
        } else {
            z = false;
        }
        if (composerStartRestartGroup.shouldExecute(z, i4 & 1)) {
            composer2 = composerStartRestartGroup;
            composer2.skipToGroupEnd();
            fontWeight3 = fontWeight2;
        } else {
            if (i5 != 0) {
                normal = FontWeight.INSTANCE.getNormal();
            } else {
                normal = fontWeight2;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1220385489, i4, -1, "com.cccis.cccone.app.ui.compose.component.SimpleLabel (SimpleLabel.kt:12)");
            }
            composer2 = composerStartRestartGroup;
            TextKt.m4297TextNvy7gAk(text, null, j, null, TextUnitKt.getSp(Dp.m9424constructorimpl(i)), null, normal, null, 0L, null, null, 0L, 0, false, 1, 0, null, null, composer2, (i4 & 910) | ((i4 << 9) & 3670016), 24576, 245674);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            fontWeight3 = normal;
        }
        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.SimpleLabelKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SimpleLabelKt.SimpleLabel_cf5BqRc$lambda$0(text, i, j, fontWeight3, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }
}
