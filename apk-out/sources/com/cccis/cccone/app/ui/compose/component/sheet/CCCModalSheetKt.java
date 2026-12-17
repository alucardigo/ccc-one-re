package com.cccis.cccone.app.ui.compose.component.sheet;

import android.os.Build;
import android.view.View;
import android.view.ViewParent;
import android.view.Window;
import androidx.activity.compose.BackHandlerKt;
import androidx.compose.animation.core.AnimationSpec;
import androidx.compose.foundation.CanvasKt;
import androidx.compose.foundation.gestures.DraggableKt;
import androidx.compose.foundation.gestures.DraggableState;
import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.WindowInsets;
import androidx.compose.foundation.layout.WindowInsetsPaddingKt;
import androidx.compose.material3.SurfaceKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.composer.linkbuffer.GroupFlagsKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.GraphicsLayerModifierKt;
import androidx.compose.ui.graphics.GraphicsLayerScope;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.input.nestedscroll.NestedScrollModifierKt;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.layout.OnRemeasuredModifierKt;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.semantics.SemanticsModifierKt;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.IntOffset;
import androidx.compose.ui.unit.IntSize;
import androidx.compose.ui.window.AndroidDialog_androidKt;
import androidx.compose.ui.window.DialogProperties;
import androidx.compose.ui.window.DialogWindowProvider;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsControllerCompat;
import androidx.profileinstaller.ProfileVerifier;
import com.cccis.cccone.R;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: CCCModalSheet.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000^\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\t\u001a\r\u0010\u0000\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010\u0002\u001aË\u0001\u0010\u0003\u001a\u00020\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\u00012\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u000f\u001a\u00020\u00102\b\b\u0002\u0010\u0011\u001a\u00020\u00102\u0013\b\u0002\u0010\u0012\u001a\r\u0012\u0004\u0012\u00020\u00130\u0006¢\u0006\u0002\b\u00142\b\b\u0002\u0010\u0015\u001a\u00020\u00162\b\b\u0002\u0010\u0017\u001a\u00020\u00162\b\b\u0002\u0010\u0018\u001a\u00020\u00162\u0015\b\u0002\u0010\u0019\u001a\u000f\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0006¢\u0006\u0002\b\u00142\u001c\u0010\u001a\u001a\u0018\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u00040\u001b¢\u0006\u0002\b\u0014¢\u0006\u0002\b\u001dH\u0007¢\u0006\u0004\b\u001e\u0010\u001f\u001a=\u0010 \u001a\u00020\u00042\u0006\u0010!\u001a\u00020\r2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020#0\u00062\u0006\u0010$\u001a\u00020\u00102\u000e\u0010%\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0006H\u0003¢\u0006\u0004\b&\u0010'¨\u0006(²\u0006\n\u0010)\u001a\u00020\u0016X\u008a\u008e\u0002²\u0006\n\u0010*\u001a\u00020\u0016X\u008a\u008e\u0002²\u0006\n\u0010+\u001a\u00020\u0016X\u008a\u008e\u0002²\u0006\u0012\u0010,\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0006X\u008a\u0084\u0002"}, d2 = {"rememberCCCModalSheetState", "Lcom/cccis/cccone/app/ui/compose/component/sheet/CCCModalSheetState;", "(Landroidx/compose/runtime/Composer;I)Lcom/cccis/cccone/app/ui/compose/component/sheet/CCCModalSheetState;", "CCCModalSheet", "", "onDismissRequest", "Lkotlin/Function0;", "modifier", "Landroidx/compose/ui/Modifier;", RemoteConfigConstants.ResponseFieldKey.STATE, "shape", "Landroidx/compose/ui/graphics/Shape;", "containerColor", "Landroidx/compose/ui/graphics/Color;", "scrimColor", "scrimContentDescription", "", "windowTitle", "contentWindowInsets", "Landroidx/compose/foundation/layout/WindowInsets;", "Landroidx/compose/runtime/Composable;", "dragEnabled", "", "dismissOnBackPress", "dismissOnScrimClick", "handle", "content", "Lkotlin/Function1;", "Landroidx/compose/foundation/layout/ColumnScope;", "Lkotlin/ExtensionFunctionType;", "CCCModalSheet-vBC9BWo", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Lcom/cccis/cccone/app/ui/compose/component/sheet/CCCModalSheetState;Landroidx/compose/ui/graphics/Shape;JJLjava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function2;ZZZLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;III)V", "Scrim", TypedValues.Custom.S_COLOR, "alpha", "", "contentDescription", "onDismiss", "Scrim-KTwxG1Y", "(JLkotlin/jvm/functions/Function0;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "androidApp", "entered", "dismissing", "dragging", "currentOnDismiss"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class CCCModalSheetKt {
    static final Unit CCCModalSheet_vBC9BWo$lambda$13(Function0 function0, Modifier modifier, CCCModalSheetState cCCModalSheetState, Shape shape, long j, long j2, String str, String str2, Function2 function2, boolean z, boolean z2, boolean z3, Function2 function3, Function3 function4, int i, int i2, int i3, Composer composer, int i4) {
        m10778CCCModalSheetvBC9BWo(function0, modifier, cCCModalSheetState, shape, j, j2, str, str2, function2, z, z2, z3, function3, function4, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), RecomposeScopeImplKt.updateChangedFlags(i2), i3);
        return Unit.INSTANCE;
    }

    static final Unit Scrim_KTwxG1Y$lambda$4(long j, Function0 function0, String str, Function0 function1, int i, Composer composer, int i2) {
        m10779ScrimKTwxG1Y(j, function0, str, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final CCCModalSheetState rememberCCCModalSheetState(Composer composer, int i) {
        ComposerKt.sourceInformationMarkerStart(composer, 995407786, "C(rememberCCCModalSheetState)153@6780L33:CCCModalSheet.kt#24juri");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(995407786, i, -1, "com.cccis.cccone.app.ui.compose.component.sheet.rememberCCCModalSheetState (CCCModalSheet.kt:153)");
        }
        ComposerKt.sourceInformationMarkerStart(composer, -1190822869, "CC(remember):CCCModalSheet.kt#9igjgp");
        Object objRememberedValue = composer.rememberedValue();
        if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
            objRememberedValue = new CCCModalSheetState();
            composer.updateRememberedValue(objRememberedValue);
        }
        CCCModalSheetState cCCModalSheetState = (CCCModalSheetState) objRememberedValue;
        ComposerKt.sourceInformationMarkerEnd(composer);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        ComposerKt.sourceInformationMarkerEnd(composer);
        return cCCModalSheetState;
    }

    static final WindowInsets CCCModalSheet_vBC9BWo$lambda$0(Composer composer, int i) {
        composer.startReplaceGroup(-1423982115);
        ComposerKt.sourceInformation(composer, "C175@7857L19:CCCModalSheet.kt#24juri");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1423982115, i, -1, "com.cccis.cccone.app.ui.compose.component.sheet.CCCModalSheet.<anonymous> (CCCModalSheet.kt:175)");
        }
        WindowInsets contentWindowInsets = CCCModalSheetDefaults.INSTANCE.getContentWindowInsets(composer, 0);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        composer.endReplaceGroup();
        return contentWindowInsets;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x012d  */
    /* JADX WARN: Code duplicated, block: B:102:0x0133  */
    /* JADX WARN: Code duplicated, block: B:103:0x0136  */
    /* JADX WARN: Code duplicated, block: B:107:0x013e  */
    /* JADX WARN: Code duplicated, block: B:108:0x0147  */
    /* JADX WARN: Code duplicated, block: B:110:0x014b  */
    /* JADX WARN: Code duplicated, block: B:112:0x0155  */
    /* JADX WARN: Code duplicated, block: B:113:0x0158  */
    /* JADX WARN: Code duplicated, block: B:115:0x015d  */
    /* JADX WARN: Code duplicated, block: B:118:0x0167  */
    /* JADX WARN: Code duplicated, block: B:119:0x016c  */
    /* JADX WARN: Code duplicated, block: B:121:0x0170  */
    /* JADX WARN: Code duplicated, block: B:123:0x017a  */
    /* JADX WARN: Code duplicated, block: B:124:0x017d  */
    /* JADX WARN: Code duplicated, block: B:126:0x0182  */
    /* JADX WARN: Code duplicated, block: B:129:0x018c  */
    /* JADX WARN: Code duplicated, block: B:130:0x0191  */
    /* JADX WARN: Code duplicated, block: B:132:0x0197  */
    /* JADX WARN: Code duplicated, block: B:134:0x019f  */
    /* JADX WARN: Code duplicated, block: B:135:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:140:0x01ad  */
    /* JADX WARN: Code duplicated, block: B:143:0x01b4  */
    /* JADX WARN: Code duplicated, block: B:147:0x01c6  */
    /* JADX WARN: Code duplicated, block: B:151:0x01cf  */
    /* JADX WARN: Code duplicated, block: B:154:0x01d8  */
    /* JADX WARN: Code duplicated, block: B:156:0x01e4  */
    /* JADX WARN: Code duplicated, block: B:178:0x022e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:179:0x0230  */
    /* JADX WARN: Code duplicated, block: B:182:0x0239  */
    /* JADX WARN: Code duplicated, block: B:185:0x0245  */
    /* JADX WARN: Code duplicated, block: B:186:0x024e  */
    /* JADX WARN: Code duplicated, block: B:188:0x0252  */
    /* JADX WARN: Code duplicated, block: B:189:0x0259  */
    /* JADX WARN: Code duplicated, block: B:192:0x025e  */
    /* JADX WARN: Code duplicated, block: B:195:0x026c  */
    /* JADX WARN: Code duplicated, block: B:196:0x027e  */
    /* JADX WARN: Code duplicated, block: B:199:0x0283  */
    /* JADX WARN: Code duplicated, block: B:200:0x028e  */
    /* JADX WARN: Code duplicated, block: B:203:0x0293  */
    /* JADX WARN: Code duplicated, block: B:204:0x029d  */
    /* JADX WARN: Code duplicated, block: B:206:0x02a1  */
    /* JADX WARN: Code duplicated, block: B:207:0x02a3  */
    /* JADX WARN: Code duplicated, block: B:209:0x02a7  */
    /* JADX WARN: Code duplicated, block: B:210:0x02aa  */
    /* JADX WARN: Code duplicated, block: B:212:0x02ae  */
    /* JADX WARN: Code duplicated, block: B:213:0x02b1  */
    /* JADX WARN: Code duplicated, block: B:215:0x02b5  */
    /* JADX WARN: Code duplicated, block: B:216:0x02c4  */
    /* JADX WARN: Code duplicated, block: B:220:0x02df  */
    /* JADX WARN: Code duplicated, block: B:223:0x0303  */
    /* JADX WARN: Code duplicated, block: B:226:0x032c  */
    /* JADX WARN: Code duplicated, block: B:227:0x033d  */
    /* JADX WARN: Code duplicated, block: B:230:0x0356  */
    /* JADX WARN: Code duplicated, block: B:231:0x0367  */
    /* JADX WARN: Code duplicated, block: B:234:0x0380  */
    /* JADX WARN: Code duplicated, block: B:235:0x0391  */
    /* JADX WARN: Code duplicated, block: B:238:0x03a6  */
    /* JADX WARN: Code duplicated, block: B:23:0x0052  */
    /* JADX WARN: Code duplicated, block: B:242:0x03b0  */
    /* JADX WARN: Code duplicated, block: B:244:0x03b6 A[PHI: r47
  0x03b6: PHI (r47v3 androidx.compose.runtime.MutableState) = (r47v1 androidx.compose.runtime.MutableState), (r47v4 androidx.compose.runtime.MutableState) binds: [B:243:0x03b4, B:241:0x03ad] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:245:0x03b9  */
    /* JADX WARN: Code duplicated, block: B:248:0x03c5  */
    /* JADX WARN: Code duplicated, block: B:249:0x03c7  */
    /* JADX WARN: Code duplicated, block: B:252:0x03d0  */
    /* JADX WARN: Code duplicated, block: B:256:0x03e7  */
    /* JADX WARN: Code duplicated, block: B:259:0x0419  */
    /* JADX WARN: Code duplicated, block: B:25:0x0056  */
    /* JADX WARN: Code duplicated, block: B:261:0x041f  */
    /* JADX WARN: Code duplicated, block: B:267:0x042d  */
    /* JADX WARN: Code duplicated, block: B:268:0x0430  */
    /* JADX WARN: Code duplicated, block: B:271:0x0438  */
    /* JADX WARN: Code duplicated, block: B:273:0x0440  */
    /* JADX WARN: Code duplicated, block: B:276:0x04b9  */
    /* JADX WARN: Code duplicated, block: B:278:0x04ce  */
    /* JADX WARN: Code duplicated, block: B:27:0x005e  */
    /* JADX WARN: Code duplicated, block: B:281:0x04eb  */
    /* JADX WARN: Code duplicated, block: B:283:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:28:0x0061  */
    /* JADX WARN: Code duplicated, block: B:31:0x0068  */
    /* JADX WARN: Code duplicated, block: B:34:0x0072  */
    /* JADX WARN: Code duplicated, block: B:42:0x0088  */
    /* JADX WARN: Code duplicated, block: B:45:0x008e  */
    /* JADX WARN: Code duplicated, block: B:46:0x0093  */
    /* JADX WARN: Code duplicated, block: B:48:0x0099  */
    /* JADX WARN: Code duplicated, block: B:50:0x009f  */
    /* JADX WARN: Code duplicated, block: B:51:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:55:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:60:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:62:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:65:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:70:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:72:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:75:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:77:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:79:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:80:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:83:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:86:0x0102  */
    /* JADX WARN: Code duplicated, block: B:94:0x0118  */
    /* JADX WARN: Code duplicated, block: B:97:0x0122  */
    /* JADX WARN: Code duplicated, block: B:98:0x0127  */
    /* JADX INFO: renamed from: CCCModalSheet-vBC9BWo, reason: not valid java name */
    public static final void m10778CCCModalSheetvBC9BWo(final Function0<Unit> onDismissRequest, Modifier modifier, CCCModalSheetState cCCModalSheetState, Shape shape, long j, long j2, String str, String str2, Function2<? super Composer, ? super Integer, ? extends WindowInsets> function2, boolean z, boolean z2, boolean z3, Function2<? super Composer, ? super Integer, Unit> function3, final Function3<? super ColumnScope, ? super Composer, ? super Integer, Unit> content, Composer composer, final int i, final int i2, final int i3) {
        int i4;
        final Modifier modifier2;
        final CCCModalSheetState cCCModalSheetStateRememberCCCModalSheetState;
        int i5;
        long j3;
        int i6;
        long jM10772getScrimColor0d7_KjU;
        String strStringResource;
        String str3;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        boolean z4;
        Composer composer2;
        final Shape shape2;
        final String str4;
        final long j4;
        final long j5;
        final Modifier modifier3;
        final CCCModalSheetState cCCModalSheetState2;
        final String str5;
        final Function2<? super Composer, ? super Integer, ? extends WindowInsets> function4;
        final boolean z5;
        final boolean z6;
        final boolean z7;
        final Function2<? super Composer, ? super Integer, Unit> function5;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Shape shape3;
        long jM6624getWhite0d7_KjU;
        int i19;
        final String strStringResource2;
        final Function2<? super Composer, ? super Integer, ? extends WindowInsets> function6;
        boolean z8;
        boolean z9;
        boolean z10;
        final boolean z11;
        final Function2<? super Composer, ? super Integer, Unit> function7;
        final Shape shape4;
        boolean z12;
        final String str6;
        Object objRememberedValue;
        final CoroutineScope coroutineScope;
        Object objRememberedValue2;
        final boolean z13;
        Object objRememberedValue3;
        final MutableState mutableState;
        Object objRememberedValue4;
        MutableState mutableState2;
        int i20;
        MutableState mutableState3;
        boolean z14;
        boolean z15;
        boolean z16;
        Object objRememberedValue5;
        final Function0<Unit> function0;
        boolean z17;
        boolean z18;
        boolean z19;
        Object objRememberedValue6;
        int i21;
        int i22;
        Intrinsics.checkNotNullParameter(onDismissRequest, "onDismissRequest");
        Intrinsics.checkNotNullParameter(content, "content");
        Composer composerStartRestartGroup = composer.startRestartGroup(-1822604142);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(CCCModalSheet)N(onDismissRequest,modifier,state,shape,containerColor:c#ui.graphics.Color,scrimColor:c#ui.graphics.Color,scrimContentDescription,windowTitle,contentWindowInsets,dragEnabled,dismissOnBackPress,dismissOnScrimClick,handle,content)182@8109L24,185@8259L34,186@8316L34,187@8371L34,244@10775L1648,289@12464L27,297@12863L3798,288@12429L4232:CCCModalSheet.kt#24juri");
        if ((i & 6) == 0) {
            i4 = (composerStartRestartGroup.changedInstance(onDismissRequest) ? 4 : 2) | i;
        } else {
            i4 = i;
        }
        int i23 = i3 & 2;
        if (i23 == 0) {
            if ((i & 48) == 0) {
                modifier2 = modifier;
                i4 |= composerStartRestartGroup.changed(modifier2) ? 32 : 16;
            }
            if ((i & 384) == 0) {
                if ((i3 & 4) == 0) {
                    cCCModalSheetStateRememberCCCModalSheetState = cCCModalSheetState;
                    int i24 = composerStartRestartGroup.changed(cCCModalSheetStateRememberCCCModalSheetState) ? 256 : 128;
                    i4 |= i24;
                } else {
                    cCCModalSheetStateRememberCCCModalSheetState = cCCModalSheetState;
                }
                i4 |= i24;
            } else {
                cCCModalSheetStateRememberCCCModalSheetState = cCCModalSheetState;
            }
            if ((i & 3072) != 0) {
                i4 |= ((i3 & 8) == 0 || !composerStartRestartGroup.changed(shape)) ? 1024 : 2048;
            }
            i5 = i3 & 16;
            if (i5 != 0) {
                i4 |= 24576;
                j3 = j;
            } else {
                j3 = j;
                if ((i & 24576) == 0) {
                    if (composerStartRestartGroup.changed(j3)) {
                        i6 = 16384;
                    } else {
                        i6 = 8192;
                    }
                    i4 |= i6;
                }
            }
            if ((i & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                jM10772getScrimColor0d7_KjU = j2;
                if ((i3 & 32) == 0 || !composerStartRestartGroup.changed(jM10772getScrimColor0d7_KjU)) {
                    i22 = 65536;
                } else {
                    i22 = 131072;
                }
                i4 |= i22;
            } else {
                jM10772getScrimColor0d7_KjU = j2;
            }
            if ((i & 1572864) == 0) {
                strStringResource = str;
                if ((i3 & 64) == 0 || !composerStartRestartGroup.changed(strStringResource)) {
                    i21 = 524288;
                } else {
                    i21 = 1048576;
                }
                i4 |= i21;
            } else {
                strStringResource = str;
            }
            if ((i & 12582912) == 0) {
                if ((i3 & 128) == 0) {
                    str3 = str2;
                    int i25 = composerStartRestartGroup.changed(str3) ? 8388608 : 4194304;
                    i4 |= i25;
                } else {
                    str3 = str2;
                }
                i4 |= i25;
            } else {
                str3 = str2;
            }
            if ((i & 100663296) != 0) {
                i4 |= ((i3 & 256) == 0 || !composerStartRestartGroup.changedInstance(function2)) ? GroupFlagsKt.HasAuxSlotFlag : 67108864;
            }
            i7 = i3 & 512;
            if (i7 != 0) {
                i4 |= 805306368;
            } else if ((i & 805306368) == 0) {
                if (composerStartRestartGroup.changed(z)) {
                    i8 = GroupFlagsKt.HasMovableContentFlag;
                } else {
                    i8 = 268435456;
                }
                i4 |= i8;
            }
            i9 = i3 & 1024;
            if (i9 != 0) {
                i10 = i2 | 6;
            } else if ((i2 & 6) == 0) {
                if (composerStartRestartGroup.changed(z2)) {
                    i11 = 4;
                } else {
                    i11 = 2;
                }
                i10 = i2 | i11;
            } else {
                i10 = i2;
            }
            i12 = i3 & 2048;
            if (i12 != 0) {
                i10 |= 48;
            } else if ((i2 & 48) != 0) {
                if (composerStartRestartGroup.changed(z3)) {
                    i13 = 32;
                } else {
                    i13 = 16;
                }
                i10 |= i13;
            }
            i14 = i10;
            i15 = i3 & 4096;
            if (i15 != 0) {
                i16 = i14;
                if ((i2 & 384) == 0) {
                    if (composerStartRestartGroup.changedInstance(function3)) {
                        i17 = 256;
                    } else {
                        i17 = 128;
                    }
                    i16 |= i17;
                }
                if ((i2 & 3072) == 0) {
                    i16 |= composerStartRestartGroup.changedInstance(content) ? 2048 : 1024;
                }
                i18 = i16;
                if ((i4 & 306783379) == 306783378 || (i18 & 1171) != 1170) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                if (composerStartRestartGroup.shouldExecute(z4, i4 & 1)) {
                    composerStartRestartGroup.startDefaults();
                    ComposerKt.sourceInformation(composerStartRestartGroup, "169@7453L28,173@7668L36,174@7732L41");
                    if ((i & 1) != 0 || composerStartRestartGroup.getDefaultsInvalid()) {
                        if (i23 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if ((i3 & 4) != 0) {
                            i4 &= -897;
                            cCCModalSheetStateRememberCCCModalSheetState = rememberCCCModalSheetState(composerStartRestartGroup, 0);
                        }
                        if ((i3 & 8) != 0) {
                            shape3 = CCCModalSheetDefaults.INSTANCE.getShape();
                            i4 &= -7169;
                        } else {
                            shape3 = shape;
                        }
                        if (i5 != 0) {
                            jM6624getWhite0d7_KjU = Color.INSTANCE.m6624getWhite0d7_KjU();
                        } else {
                            jM6624getWhite0d7_KjU = j3;
                        }
                        if ((i3 & 32) != 0) {
                            jM10772getScrimColor0d7_KjU = CCCModalSheetDefaults.INSTANCE.m10772getScrimColor0d7_KjU();
                            i4 &= -458753;
                        }
                        if ((i3 & 64) != 0) {
                            i4 &= -3670017;
                            strStringResource = StringResources_androidKt.stringResource(R.string.sheet_close, composerStartRestartGroup, 0);
                            i19 = 0;
                        } else {
                            i19 = 0;
                        }
                        if ((i3 & 128) != 0) {
                            strStringResource2 = StringResources_androidKt.stringResource(R.string.sheet_pane_title, composerStartRestartGroup, i19);
                            i4 &= -29360129;
                        } else {
                            strStringResource2 = str3;
                        }
                        if ((i3 & 256) != 0) {
                            function6 = new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.sheet.CCCModalSheetKt$$ExternalSyntheticLambda5
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return CCCModalSheetKt.CCCModalSheet_vBC9BWo$lambda$0((Composer) obj, ((Integer) obj2).intValue());
                                }
                            };
                            i4 &= -234881025;
                        } else {
                            function6 = function2;
                        }
                        if (i7 != 0) {
                            z8 = true;
                        } else {
                            z8 = z;
                        }
                        if (i9 != 0) {
                            z9 = true;
                        } else {
                            z9 = z2;
                        }
                        if (i12 != 0) {
                            z10 = true;
                        } else {
                            z10 = z3;
                        }
                        if (i15 != 0) {
                            z11 = z10;
                            function7 = null;
                        } else {
                            z11 = z10;
                            function7 = function3;
                        }
                        shape4 = shape3;
                        z12 = z8;
                        str6 = strStringResource;
                    } else {
                        composerStartRestartGroup.skipToGroupEnd();
                        if ((i3 & 4) != 0) {
                            i4 &= -897;
                        }
                        if ((i3 & 8) != 0) {
                            i4 &= -7169;
                        }
                        if ((i3 & 32) != 0) {
                            i4 &= -458753;
                        }
                        if ((i3 & 64) != 0) {
                            i4 &= -3670017;
                        }
                        if ((i3 & 128) != 0) {
                            i4 &= -29360129;
                        }
                        if ((i3 & 256) != 0) {
                            i4 &= -234881025;
                        }
                        shape4 = shape;
                        function6 = function2;
                        z12 = z;
                        z9 = z2;
                        function7 = function3;
                        strStringResource2 = str3;
                        jM6624getWhite0d7_KjU = j3;
                        cCCModalSheetStateRememberCCCModalSheetState = cCCModalSheetStateRememberCCCModalSheetState;
                        str6 = strStringResource;
                        i4 = i4;
                        z11 = z3;
                    }
                    composerStartRestartGroup.endDefaults();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1822604142, i4, i18, "com.cccis.cccone.app.ui.compose.component.sheet.CCCModalSheet (CCCModalSheet.kt:181)");
                    }
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 773894976, "CC(rememberCoroutineScope)N(getContext)616@28039L68:Effects.kt#9igjgp");
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 683736516, "CC(remember):Effects.kt#9igjgp");
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composerStartRestartGroup);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    coroutineScope = (CoroutineScope) objRememberedValue;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 824105972, "CC(remember):CCCModalSheet.kt#9igjgp");
                    objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                    z13 = z12;
                    if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    final MutableState mutableState4 = (MutableState) objRememberedValue2;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 824107796, "CC(remember):CCCModalSheet.kt#9igjgp");
                    objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                    }
                    mutableState = (MutableState) objRememberedValue3;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 824109556, "CC(remember):CCCModalSheet.kt#9igjgp");
                    objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                    }
                    mutableState2 = (MutableState) objRememberedValue4;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 824188098, "CC(remember):CCCModalSheet.kt#9igjgp");
                    i20 = (i4 & 896) ^ 384;
                    if (i20 > 256 || !composerStartRestartGroup.changed(cCCModalSheetStateRememberCCCModalSheetState)) {
                        mutableState3 = mutableState2;
                        if ((i4 & 384) != 256) {
                            z14 = false;
                        }
                        boolean z20 = z14;
                        if ((i4 & 1879048192) == 536870912) {
                            z15 = true;
                        } else {
                            z15 = false;
                        }
                        z16 = z20 | z15;
                        objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                        if (!z16 || objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue5 = new CCCModalSheetKt$CCCModalSheet$connection$1$1(z13, cCCModalSheetStateRememberCCCModalSheetState, coroutineScope, mutableState, onDismissRequest);
                            function0 = onDismissRequest;
                            z17 = true;
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                        } else {
                            function0 = onDismissRequest;
                            z17 = true;
                        }
                        final CCCModalSheetKt$CCCModalSheet$connection$1$1 cCCModalSheetKt$CCCModalSheet$connection$1$1 = (CCCModalSheetKt$CCCModalSheet$connection$1$1) objRememberedValue5;
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        final boolean z21 = z9;
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 824240525, "CC(remember):CCCModalSheet.kt#9igjgp");
                        boolean zChangedInstance = (((i20 > 256 || !composerStartRestartGroup.changed(cCCModalSheetStateRememberCCCModalSheetState)) && (i4 & 384) != 256) ? false : z17) | composerStartRestartGroup.changedInstance(coroutineScope);
                        if ((i4 & 14) == 4) {
                            z18 = z17;
                        } else {
                            z18 = false;
                        }
                        z19 = zChangedInstance | z18;
                        objRememberedValue6 = composerStartRestartGroup.rememberedValue();
                        if (!z19 || objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue6 = new Function0() { // from class: com.cccis.cccone.app.ui.compose.component.sheet.CCCModalSheetKt$$ExternalSyntheticLambda6
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return CCCModalSheetKt.CCCModalSheet_vBC9BWo$lambda$11$0(coroutineScope, cCCModalSheetStateRememberCCCModalSheetState, function0, mutableState);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        final Function0<Unit> function1 = function0;
                        final long j6 = jM6624getWhite0d7_KjU;
                        final long j7 = jM10772getScrimColor0d7_KjU;
                        final MutableState mutableState5 = mutableState3;
                        AndroidDialog_androidKt.Dialog((Function0) objRememberedValue6, new DialogProperties(false, false, null, false, false, strStringResource2, 0, null, 196, null), ComposableLambdaKt.rememberComposableLambda(408583515, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.sheet.CCCModalSheetKt$$ExternalSyntheticLambda7
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return CCCModalSheetKt.CCCModalSheet_vBC9BWo$lambda$12(j6, z21, coroutineScope, cCCModalSheetStateRememberCCCModalSheetState, function1, mutableState, mutableState4, mutableState5, j7, str6, z11, cCCModalSheetKt$CCCModalSheet$connection$1$1, z13, strStringResource2, modifier2, shape4, function6, function7, content, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        }, composerStartRestartGroup, 54), composerStartRestartGroup, 384, 0);
                        composer2 = composerStartRestartGroup;
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        j4 = j7;
                        str5 = str6;
                        z7 = z11;
                        z5 = z13;
                        str4 = strStringResource2;
                        shape2 = shape4;
                        function4 = function6;
                        function5 = function7;
                        z6 = z21;
                        cCCModalSheetState2 = cCCModalSheetStateRememberCCCModalSheetState;
                        j5 = j6;
                        modifier3 = modifier2;
                    } else {
                        mutableState3 = mutableState2;
                    }
                    z14 = true;
                    boolean z22 = z14;
                    if ((i4 & 1879048192) == 536870912) {
                        z15 = true;
                    } else {
                        z15 = false;
                    }
                    z16 = z22 | z15;
                    objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                    if (z16) {
                        objRememberedValue5 = new CCCModalSheetKt$CCCModalSheet$connection$1$1(z13, cCCModalSheetStateRememberCCCModalSheetState, coroutineScope, mutableState, onDismissRequest);
                        function0 = onDismissRequest;
                        z17 = true;
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                    } else {
                        objRememberedValue5 = new CCCModalSheetKt$CCCModalSheet$connection$1$1(z13, cCCModalSheetStateRememberCCCModalSheetState, coroutineScope, mutableState, onDismissRequest);
                        function0 = onDismissRequest;
                        z17 = true;
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                    }
                    final CCCModalSheetKt$CCCModalSheet$connection$1$1 cCCModalSheetKt$CCCModalSheet$connection$1$2 = (CCCModalSheetKt$CCCModalSheet$connection$1$1) objRememberedValue5;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    final boolean z23 = z9;
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 824240525, "CC(remember):CCCModalSheet.kt#9igjgp");
                    boolean zChangedInstance2 = (((i20 > 256 || !composerStartRestartGroup.changed(cCCModalSheetStateRememberCCCModalSheetState)) && (i4 & 384) != 256) ? false : z17) | composerStartRestartGroup.changedInstance(coroutineScope);
                    if ((i4 & 14) == 4) {
                        z18 = z17;
                    } else {
                        z18 = false;
                    }
                    z19 = zChangedInstance2 | z18;
                    objRememberedValue6 = composerStartRestartGroup.rememberedValue();
                    if (!z19) {
                        objRememberedValue6 = new Function0() { // from class: com.cccis.cccone.app.ui.compose.component.sheet.CCCModalSheetKt$$ExternalSyntheticLambda6
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return CCCModalSheetKt.CCCModalSheet_vBC9BWo$lambda$11$0(coroutineScope, cCCModalSheetStateRememberCCCModalSheetState, function0, mutableState);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
                    } else {
                        objRememberedValue6 = new Function0() { // from class: com.cccis.cccone.app.ui.compose.component.sheet.CCCModalSheetKt$$ExternalSyntheticLambda6
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return CCCModalSheetKt.CCCModalSheet_vBC9BWo$lambda$11$0(coroutineScope, cCCModalSheetStateRememberCCCModalSheetState, function0, mutableState);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    final Function0 function8 = function0;
                    final long j8 = jM6624getWhite0d7_KjU;
                    final long j9 = jM10772getScrimColor0d7_KjU;
                    final MutableState mutableState6 = mutableState3;
                    AndroidDialog_androidKt.Dialog((Function0) objRememberedValue6, new DialogProperties(false, false, null, false, false, strStringResource2, 0, null, 196, null), ComposableLambdaKt.rememberComposableLambda(408583515, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.sheet.CCCModalSheetKt$$ExternalSyntheticLambda7
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return CCCModalSheetKt.CCCModalSheet_vBC9BWo$lambda$12(j8, z23, coroutineScope, cCCModalSheetStateRememberCCCModalSheetState, function8, mutableState, mutableState4, mutableState6, j9, str6, z11, cCCModalSheetKt$CCCModalSheet$connection$1$2, z13, strStringResource2, modifier2, shape4, function6, function7, content, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    }, composerStartRestartGroup, 54), composerStartRestartGroup, 384, 0);
                    composer2 = composerStartRestartGroup;
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    j4 = j9;
                    str5 = str6;
                    z7 = z11;
                    z5 = z13;
                    str4 = strStringResource2;
                    shape2 = shape4;
                    function4 = function6;
                    function5 = function7;
                    z6 = z23;
                    cCCModalSheetState2 = cCCModalSheetStateRememberCCCModalSheetState;
                    j5 = j8;
                    modifier3 = modifier2;
                } else {
                    composer2 = composerStartRestartGroup;
                    composer2.skipToGroupEnd();
                    shape2 = shape;
                    str4 = str3;
                    j4 = jM10772getScrimColor0d7_KjU;
                    j5 = j3;
                    modifier3 = modifier2;
                    cCCModalSheetState2 = cCCModalSheetStateRememberCCCModalSheetState;
                    str5 = strStringResource;
                    function4 = function2;
                    z5 = z;
                    z6 = z2;
                    z7 = z3;
                    function5 = function3;
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.sheet.CCCModalSheetKt$$ExternalSyntheticLambda8
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return CCCModalSheetKt.CCCModalSheet_vBC9BWo$lambda$13(onDismissRequest, modifier3, cCCModalSheetState2, shape2, j5, j4, str5, str4, function4, z5, z6, z7, function5, content, i, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i16 = i14 | 384;
            if ((i2 & 3072) == 0) {
                i16 |= composerStartRestartGroup.changedInstance(content) ? 2048 : 1024;
            }
            i18 = i16;
            if ((i4 & 306783379) == 306783378) {
                z4 = true;
            } else {
                z4 = true;
            }
            if (composerStartRestartGroup.shouldExecute(z4, i4 & 1)) {
                composerStartRestartGroup.startDefaults();
                ComposerKt.sourceInformation(composerStartRestartGroup, "169@7453L28,173@7668L36,174@7732L41");
                if ((i & 1) != 0) {
                    if (i23 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if ((i3 & 4) != 0) {
                        i4 &= -897;
                        cCCModalSheetStateRememberCCCModalSheetState = rememberCCCModalSheetState(composerStartRestartGroup, 0);
                    }
                    if ((i3 & 8) != 0) {
                        shape3 = CCCModalSheetDefaults.INSTANCE.getShape();
                        i4 &= -7169;
                    } else {
                        shape3 = shape;
                    }
                    if (i5 != 0) {
                        jM6624getWhite0d7_KjU = Color.INSTANCE.m6624getWhite0d7_KjU();
                    } else {
                        jM6624getWhite0d7_KjU = j3;
                    }
                    if ((i3 & 32) != 0) {
                        jM10772getScrimColor0d7_KjU = CCCModalSheetDefaults.INSTANCE.m10772getScrimColor0d7_KjU();
                        i4 &= -458753;
                    }
                    if ((i3 & 64) != 0) {
                        i4 &= -3670017;
                        strStringResource = StringResources_androidKt.stringResource(R.string.sheet_close, composerStartRestartGroup, 0);
                        i19 = 0;
                    } else {
                        i19 = 0;
                    }
                    if ((i3 & 128) != 0) {
                        strStringResource2 = StringResources_androidKt.stringResource(R.string.sheet_pane_title, composerStartRestartGroup, i19);
                        i4 &= -29360129;
                    } else {
                        strStringResource2 = str3;
                    }
                    if ((i3 & 256) != 0) {
                        function6 = new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.sheet.CCCModalSheetKt$$ExternalSyntheticLambda5
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return CCCModalSheetKt.CCCModalSheet_vBC9BWo$lambda$0((Composer) obj, ((Integer) obj2).intValue());
                            }
                        };
                        i4 &= -234881025;
                    } else {
                        function6 = function2;
                    }
                    if (i7 != 0) {
                        z8 = true;
                    } else {
                        z8 = z;
                    }
                    if (i9 != 0) {
                        z9 = true;
                    } else {
                        z9 = z2;
                    }
                    if (i12 != 0) {
                        z10 = true;
                    } else {
                        z10 = z3;
                    }
                    if (i15 != 0) {
                        z11 = z10;
                        function7 = null;
                    } else {
                        z11 = z10;
                        function7 = function3;
                    }
                    shape4 = shape3;
                    z12 = z8;
                    str6 = strStringResource;
                } else {
                    if (i23 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if ((i3 & 4) != 0) {
                        i4 &= -897;
                        cCCModalSheetStateRememberCCCModalSheetState = rememberCCCModalSheetState(composerStartRestartGroup, 0);
                    }
                    if ((i3 & 8) != 0) {
                        shape3 = CCCModalSheetDefaults.INSTANCE.getShape();
                        i4 &= -7169;
                    } else {
                        shape3 = shape;
                    }
                    if (i5 != 0) {
                        jM6624getWhite0d7_KjU = Color.INSTANCE.m6624getWhite0d7_KjU();
                    } else {
                        jM6624getWhite0d7_KjU = j3;
                    }
                    if ((i3 & 32) != 0) {
                        jM10772getScrimColor0d7_KjU = CCCModalSheetDefaults.INSTANCE.m10772getScrimColor0d7_KjU();
                        i4 &= -458753;
                    }
                    if ((i3 & 64) != 0) {
                        i4 &= -3670017;
                        strStringResource = StringResources_androidKt.stringResource(R.string.sheet_close, composerStartRestartGroup, 0);
                        i19 = 0;
                    } else {
                        i19 = 0;
                    }
                    if ((i3 & 128) != 0) {
                        strStringResource2 = StringResources_androidKt.stringResource(R.string.sheet_pane_title, composerStartRestartGroup, i19);
                        i4 &= -29360129;
                    } else {
                        strStringResource2 = str3;
                    }
                    if ((i3 & 256) != 0) {
                        function6 = new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.sheet.CCCModalSheetKt$$ExternalSyntheticLambda5
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return CCCModalSheetKt.CCCModalSheet_vBC9BWo$lambda$0((Composer) obj, ((Integer) obj2).intValue());
                            }
                        };
                        i4 &= -234881025;
                    } else {
                        function6 = function2;
                    }
                    if (i7 != 0) {
                        z8 = true;
                    } else {
                        z8 = z;
                    }
                    if (i9 != 0) {
                        z9 = true;
                    } else {
                        z9 = z2;
                    }
                    if (i12 != 0) {
                        z10 = true;
                    } else {
                        z10 = z3;
                    }
                    if (i15 != 0) {
                        z11 = z10;
                        function7 = null;
                    } else {
                        z11 = z10;
                        function7 = function3;
                    }
                    shape4 = shape3;
                    z12 = z8;
                    str6 = strStringResource;
                }
                composerStartRestartGroup.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1822604142, i4, i18, "com.cccis.cccone.app.ui.compose.component.sheet.CCCModalSheet (CCCModalSheet.kt:181)");
                }
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 773894976, "CC(rememberCoroutineScope)N(getContext)616@28039L68:Effects.kt#9igjgp");
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 683736516, "CC(remember):Effects.kt#9igjgp");
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composerStartRestartGroup);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                coroutineScope = (CoroutineScope) objRememberedValue;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 824105972, "CC(remember):CCCModalSheet.kt#9igjgp");
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                z13 = z12;
                if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                final MutableState mutableState7 = (MutableState) objRememberedValue2;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 824107796, "CC(remember):CCCModalSheet.kt#9igjgp");
                objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                }
                mutableState = (MutableState) objRememberedValue3;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 824109556, "CC(remember):CCCModalSheet.kt#9igjgp");
                objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                }
                mutableState2 = (MutableState) objRememberedValue4;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 824188098, "CC(remember):CCCModalSheet.kt#9igjgp");
                i20 = (i4 & 896) ^ 384;
                if (i20 > 256) {
                    mutableState3 = mutableState2;
                    if ((i4 & 384) != 256) {
                        z14 = true;
                    } else {
                        z14 = false;
                    }
                } else {
                    mutableState3 = mutableState2;
                    if ((i4 & 384) != 256) {
                        z14 = true;
                    } else {
                        z14 = false;
                    }
                }
                boolean z24 = z14;
                if ((i4 & 1879048192) == 536870912) {
                    z15 = true;
                } else {
                    z15 = false;
                }
                z16 = z24 | z15;
                objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                if (z16) {
                    objRememberedValue5 = new CCCModalSheetKt$CCCModalSheet$connection$1$1(z13, cCCModalSheetStateRememberCCCModalSheetState, coroutineScope, mutableState, onDismissRequest);
                    function0 = onDismissRequest;
                    z17 = true;
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                } else {
                    objRememberedValue5 = new CCCModalSheetKt$CCCModalSheet$connection$1$1(z13, cCCModalSheetStateRememberCCCModalSheetState, coroutineScope, mutableState, onDismissRequest);
                    function0 = onDismissRequest;
                    z17 = true;
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                }
                final CCCModalSheetKt$CCCModalSheet$connection$1$1 cCCModalSheetKt$CCCModalSheet$connection$1$3 = (CCCModalSheetKt$CCCModalSheet$connection$1$1) objRememberedValue5;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                final boolean z25 = z9;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 824240525, "CC(remember):CCCModalSheet.kt#9igjgp");
                boolean zChangedInstance3 = (((i20 > 256 || !composerStartRestartGroup.changed(cCCModalSheetStateRememberCCCModalSheetState)) && (i4 & 384) != 256) ? false : z17) | composerStartRestartGroup.changedInstance(coroutineScope);
                if ((i4 & 14) == 4) {
                    z18 = z17;
                } else {
                    z18 = false;
                }
                z19 = zChangedInstance3 | z18;
                objRememberedValue6 = composerStartRestartGroup.rememberedValue();
                if (!z19) {
                    objRememberedValue6 = new Function0() { // from class: com.cccis.cccone.app.ui.compose.component.sheet.CCCModalSheetKt$$ExternalSyntheticLambda6
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return CCCModalSheetKt.CCCModalSheet_vBC9BWo$lambda$11$0(coroutineScope, cCCModalSheetStateRememberCCCModalSheetState, function0, mutableState);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
                } else {
                    objRememberedValue6 = new Function0() { // from class: com.cccis.cccone.app.ui.compose.component.sheet.CCCModalSheetKt$$ExternalSyntheticLambda6
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return CCCModalSheetKt.CCCModalSheet_vBC9BWo$lambda$11$0(coroutineScope, cCCModalSheetStateRememberCCCModalSheetState, function0, mutableState);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                final Function0 function9 = function0;
                final long j10 = jM6624getWhite0d7_KjU;
                final long j11 = jM10772getScrimColor0d7_KjU;
                final MutableState mutableState8 = mutableState3;
                AndroidDialog_androidKt.Dialog((Function0) objRememberedValue6, new DialogProperties(false, false, null, false, false, strStringResource2, 0, null, 196, null), ComposableLambdaKt.rememberComposableLambda(408583515, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.sheet.CCCModalSheetKt$$ExternalSyntheticLambda7
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return CCCModalSheetKt.CCCModalSheet_vBC9BWo$lambda$12(j10, z25, coroutineScope, cCCModalSheetStateRememberCCCModalSheetState, function9, mutableState, mutableState7, mutableState8, j11, str6, z11, cCCModalSheetKt$CCCModalSheet$connection$1$3, z13, strStringResource2, modifier2, shape4, function6, function7, content, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, composerStartRestartGroup, 54), composerStartRestartGroup, 384, 0);
                composer2 = composerStartRestartGroup;
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                j4 = j11;
                str5 = str6;
                z7 = z11;
                z5 = z13;
                str4 = strStringResource2;
                shape2 = shape4;
                function4 = function6;
                function5 = function7;
                z6 = z25;
                cCCModalSheetState2 = cCCModalSheetStateRememberCCCModalSheetState;
                j5 = j10;
                modifier3 = modifier2;
            } else {
                composer2 = composerStartRestartGroup;
                composer2.skipToGroupEnd();
                shape2 = shape;
                str4 = str3;
                j4 = jM10772getScrimColor0d7_KjU;
                j5 = j3;
                modifier3 = modifier2;
                cCCModalSheetState2 = cCCModalSheetStateRememberCCCModalSheetState;
                str5 = strStringResource;
                function4 = function2;
                z5 = z;
                z6 = z2;
                z7 = z3;
                function5 = function3;
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.sheet.CCCModalSheetKt$$ExternalSyntheticLambda8
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return CCCModalSheetKt.CCCModalSheet_vBC9BWo$lambda$13(onDismissRequest, modifier3, cCCModalSheetState2, shape2, j5, j4, str5, str4, function4, z5, z6, z7, function5, content, i, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i4 |= 48;
        modifier2 = modifier;
        if ((i & 384) == 0) {
            if ((i3 & 4) == 0) {
                cCCModalSheetStateRememberCCCModalSheetState = cCCModalSheetState;
                if (composerStartRestartGroup.changed(cCCModalSheetStateRememberCCCModalSheetState)) {
                }
                i4 |= i24;
            } else {
                cCCModalSheetStateRememberCCCModalSheetState = cCCModalSheetState;
            }
            i4 |= i24;
        } else {
            cCCModalSheetStateRememberCCCModalSheetState = cCCModalSheetState;
        }
        if ((i & 3072) != 0) {
            i4 |= ((i3 & 8) == 0 || !composerStartRestartGroup.changed(shape)) ? 1024 : 2048;
        }
        i5 = i3 & 16;
        if (i5 != 0) {
            i4 |= 24576;
            j3 = j;
        } else {
            j3 = j;
            if ((i & 24576) == 0) {
                if (composerStartRestartGroup.changed(j3)) {
                    i6 = 16384;
                } else {
                    i6 = 8192;
                }
                i4 |= i6;
            }
        }
        if ((i & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
            jM10772getScrimColor0d7_KjU = j2;
            if ((i3 & 32) == 0) {
                i22 = 65536;
            } else {
                i22 = 65536;
            }
            i4 |= i22;
        } else {
            jM10772getScrimColor0d7_KjU = j2;
        }
        if ((i & 1572864) == 0) {
            strStringResource = str;
            if ((i3 & 64) == 0) {
                i21 = 524288;
            } else {
                i21 = 524288;
            }
            i4 |= i21;
        } else {
            strStringResource = str;
        }
        if ((i & 12582912) == 0) {
            if ((i3 & 128) == 0) {
                str3 = str2;
                if (composerStartRestartGroup.changed(str3)) {
                }
                i4 |= i25;
            } else {
                str3 = str2;
            }
            i4 |= i25;
        } else {
            str3 = str2;
        }
        if ((i & 100663296) != 0) {
            i4 |= ((i3 & 256) == 0 || !composerStartRestartGroup.changedInstance(function2)) ? GroupFlagsKt.HasAuxSlotFlag : 67108864;
        }
        i7 = i3 & 512;
        if (i7 != 0) {
            i4 |= 805306368;
        } else if ((i & 805306368) == 0) {
            if (composerStartRestartGroup.changed(z)) {
                i8 = GroupFlagsKt.HasMovableContentFlag;
            } else {
                i8 = 268435456;
            }
            i4 |= i8;
        }
        i9 = i3 & 1024;
        if (i9 != 0) {
            i10 = i2 | 6;
        } else if ((i2 & 6) == 0) {
            if (composerStartRestartGroup.changed(z2)) {
                i11 = 4;
            } else {
                i11 = 2;
            }
            i10 = i2 | i11;
        } else {
            i10 = i2;
        }
        i12 = i3 & 2048;
        if (i12 != 0) {
            i10 |= 48;
        } else if ((i2 & 48) != 0) {
            if (composerStartRestartGroup.changed(z3)) {
                i13 = 32;
            } else {
                i13 = 16;
            }
            i10 |= i13;
        }
        i14 = i10;
        i15 = i3 & 4096;
        if (i15 != 0) {
            i16 = i14;
            if ((i2 & 384) == 0) {
                if (composerStartRestartGroup.changedInstance(function3)) {
                    i17 = 256;
                } else {
                    i17 = 128;
                }
                i16 |= i17;
            }
            if ((i2 & 3072) == 0) {
                i16 |= composerStartRestartGroup.changedInstance(content) ? 2048 : 1024;
            }
            i18 = i16;
            if ((i4 & 306783379) == 306783378) {
                z4 = true;
            } else {
                z4 = true;
            }
            if (composerStartRestartGroup.shouldExecute(z4, i4 & 1)) {
                composerStartRestartGroup.startDefaults();
                ComposerKt.sourceInformation(composerStartRestartGroup, "169@7453L28,173@7668L36,174@7732L41");
                if ((i & 1) != 0) {
                    if (i23 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if ((i3 & 4) != 0) {
                        i4 &= -897;
                        cCCModalSheetStateRememberCCCModalSheetState = rememberCCCModalSheetState(composerStartRestartGroup, 0);
                    }
                    if ((i3 & 8) != 0) {
                        shape3 = CCCModalSheetDefaults.INSTANCE.getShape();
                        i4 &= -7169;
                    } else {
                        shape3 = shape;
                    }
                    if (i5 != 0) {
                        jM6624getWhite0d7_KjU = Color.INSTANCE.m6624getWhite0d7_KjU();
                    } else {
                        jM6624getWhite0d7_KjU = j3;
                    }
                    if ((i3 & 32) != 0) {
                        jM10772getScrimColor0d7_KjU = CCCModalSheetDefaults.INSTANCE.m10772getScrimColor0d7_KjU();
                        i4 &= -458753;
                    }
                    if ((i3 & 64) != 0) {
                        i4 &= -3670017;
                        strStringResource = StringResources_androidKt.stringResource(R.string.sheet_close, composerStartRestartGroup, 0);
                        i19 = 0;
                    } else {
                        i19 = 0;
                    }
                    if ((i3 & 128) != 0) {
                        strStringResource2 = StringResources_androidKt.stringResource(R.string.sheet_pane_title, composerStartRestartGroup, i19);
                        i4 &= -29360129;
                    } else {
                        strStringResource2 = str3;
                    }
                    if ((i3 & 256) != 0) {
                        function6 = new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.sheet.CCCModalSheetKt$$ExternalSyntheticLambda5
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return CCCModalSheetKt.CCCModalSheet_vBC9BWo$lambda$0((Composer) obj, ((Integer) obj2).intValue());
                            }
                        };
                        i4 &= -234881025;
                    } else {
                        function6 = function2;
                    }
                    if (i7 != 0) {
                        z8 = true;
                    } else {
                        z8 = z;
                    }
                    if (i9 != 0) {
                        z9 = true;
                    } else {
                        z9 = z2;
                    }
                    if (i12 != 0) {
                        z10 = true;
                    } else {
                        z10 = z3;
                    }
                    if (i15 != 0) {
                        z11 = z10;
                        function7 = null;
                    } else {
                        z11 = z10;
                        function7 = function3;
                    }
                    shape4 = shape3;
                    z12 = z8;
                    str6 = strStringResource;
                } else {
                    if (i23 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if ((i3 & 4) != 0) {
                        i4 &= -897;
                        cCCModalSheetStateRememberCCCModalSheetState = rememberCCCModalSheetState(composerStartRestartGroup, 0);
                    }
                    if ((i3 & 8) != 0) {
                        shape3 = CCCModalSheetDefaults.INSTANCE.getShape();
                        i4 &= -7169;
                    } else {
                        shape3 = shape;
                    }
                    if (i5 != 0) {
                        jM6624getWhite0d7_KjU = Color.INSTANCE.m6624getWhite0d7_KjU();
                    } else {
                        jM6624getWhite0d7_KjU = j3;
                    }
                    if ((i3 & 32) != 0) {
                        jM10772getScrimColor0d7_KjU = CCCModalSheetDefaults.INSTANCE.m10772getScrimColor0d7_KjU();
                        i4 &= -458753;
                    }
                    if ((i3 & 64) != 0) {
                        i4 &= -3670017;
                        strStringResource = StringResources_androidKt.stringResource(R.string.sheet_close, composerStartRestartGroup, 0);
                        i19 = 0;
                    } else {
                        i19 = 0;
                    }
                    if ((i3 & 128) != 0) {
                        strStringResource2 = StringResources_androidKt.stringResource(R.string.sheet_pane_title, composerStartRestartGroup, i19);
                        i4 &= -29360129;
                    } else {
                        strStringResource2 = str3;
                    }
                    if ((i3 & 256) != 0) {
                        function6 = new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.sheet.CCCModalSheetKt$$ExternalSyntheticLambda5
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return CCCModalSheetKt.CCCModalSheet_vBC9BWo$lambda$0((Composer) obj, ((Integer) obj2).intValue());
                            }
                        };
                        i4 &= -234881025;
                    } else {
                        function6 = function2;
                    }
                    if (i7 != 0) {
                        z8 = true;
                    } else {
                        z8 = z;
                    }
                    if (i9 != 0) {
                        z9 = true;
                    } else {
                        z9 = z2;
                    }
                    if (i12 != 0) {
                        z10 = true;
                    } else {
                        z10 = z3;
                    }
                    if (i15 != 0) {
                        z11 = z10;
                        function7 = null;
                    } else {
                        z11 = z10;
                        function7 = function3;
                    }
                    shape4 = shape3;
                    z12 = z8;
                    str6 = strStringResource;
                }
                composerStartRestartGroup.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1822604142, i4, i18, "com.cccis.cccone.app.ui.compose.component.sheet.CCCModalSheet (CCCModalSheet.kt:181)");
                }
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 773894976, "CC(rememberCoroutineScope)N(getContext)616@28039L68:Effects.kt#9igjgp");
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 683736516, "CC(remember):Effects.kt#9igjgp");
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composerStartRestartGroup);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                coroutineScope = (CoroutineScope) objRememberedValue;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 824105972, "CC(remember):CCCModalSheet.kt#9igjgp");
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                z13 = z12;
                if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                final MutableState mutableState9 = (MutableState) objRememberedValue2;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 824107796, "CC(remember):CCCModalSheet.kt#9igjgp");
                objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                }
                mutableState = (MutableState) objRememberedValue3;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 824109556, "CC(remember):CCCModalSheet.kt#9igjgp");
                objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                }
                mutableState2 = (MutableState) objRememberedValue4;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 824188098, "CC(remember):CCCModalSheet.kt#9igjgp");
                i20 = (i4 & 896) ^ 384;
                if (i20 > 256) {
                    mutableState3 = mutableState2;
                    if ((i4 & 384) != 256) {
                        z14 = true;
                    } else {
                        z14 = false;
                    }
                } else {
                    mutableState3 = mutableState2;
                    if ((i4 & 384) != 256) {
                        z14 = true;
                    } else {
                        z14 = false;
                    }
                }
                boolean z26 = z14;
                if ((i4 & 1879048192) == 536870912) {
                    z15 = true;
                } else {
                    z15 = false;
                }
                z16 = z26 | z15;
                objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                if (z16) {
                    objRememberedValue5 = new CCCModalSheetKt$CCCModalSheet$connection$1$1(z13, cCCModalSheetStateRememberCCCModalSheetState, coroutineScope, mutableState, onDismissRequest);
                    function0 = onDismissRequest;
                    z17 = true;
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                } else {
                    objRememberedValue5 = new CCCModalSheetKt$CCCModalSheet$connection$1$1(z13, cCCModalSheetStateRememberCCCModalSheetState, coroutineScope, mutableState, onDismissRequest);
                    function0 = onDismissRequest;
                    z17 = true;
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                }
                final CCCModalSheetKt$CCCModalSheet$connection$1$1 cCCModalSheetKt$CCCModalSheet$connection$1$4 = (CCCModalSheetKt$CCCModalSheet$connection$1$1) objRememberedValue5;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                final boolean z27 = z9;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 824240525, "CC(remember):CCCModalSheet.kt#9igjgp");
                boolean zChangedInstance4 = (((i20 > 256 || !composerStartRestartGroup.changed(cCCModalSheetStateRememberCCCModalSheetState)) && (i4 & 384) != 256) ? false : z17) | composerStartRestartGroup.changedInstance(coroutineScope);
                if ((i4 & 14) == 4) {
                    z18 = z17;
                } else {
                    z18 = false;
                }
                z19 = zChangedInstance4 | z18;
                objRememberedValue6 = composerStartRestartGroup.rememberedValue();
                if (!z19) {
                    objRememberedValue6 = new Function0() { // from class: com.cccis.cccone.app.ui.compose.component.sheet.CCCModalSheetKt$$ExternalSyntheticLambda6
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return CCCModalSheetKt.CCCModalSheet_vBC9BWo$lambda$11$0(coroutineScope, cCCModalSheetStateRememberCCCModalSheetState, function0, mutableState);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
                } else {
                    objRememberedValue6 = new Function0() { // from class: com.cccis.cccone.app.ui.compose.component.sheet.CCCModalSheetKt$$ExternalSyntheticLambda6
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return CCCModalSheetKt.CCCModalSheet_vBC9BWo$lambda$11$0(coroutineScope, cCCModalSheetStateRememberCCCModalSheetState, function0, mutableState);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                final Function0 function10 = function0;
                final long j12 = jM6624getWhite0d7_KjU;
                final long j13 = jM10772getScrimColor0d7_KjU;
                final MutableState mutableState10 = mutableState3;
                AndroidDialog_androidKt.Dialog((Function0) objRememberedValue6, new DialogProperties(false, false, null, false, false, strStringResource2, 0, null, 196, null), ComposableLambdaKt.rememberComposableLambda(408583515, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.sheet.CCCModalSheetKt$$ExternalSyntheticLambda7
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return CCCModalSheetKt.CCCModalSheet_vBC9BWo$lambda$12(j12, z27, coroutineScope, cCCModalSheetStateRememberCCCModalSheetState, function10, mutableState, mutableState9, mutableState10, j13, str6, z11, cCCModalSheetKt$CCCModalSheet$connection$1$4, z13, strStringResource2, modifier2, shape4, function6, function7, content, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, composerStartRestartGroup, 54), composerStartRestartGroup, 384, 0);
                composer2 = composerStartRestartGroup;
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                j4 = j13;
                str5 = str6;
                z7 = z11;
                z5 = z13;
                str4 = strStringResource2;
                shape2 = shape4;
                function4 = function6;
                function5 = function7;
                z6 = z27;
                cCCModalSheetState2 = cCCModalSheetStateRememberCCCModalSheetState;
                j5 = j12;
                modifier3 = modifier2;
            } else {
                composer2 = composerStartRestartGroup;
                composer2.skipToGroupEnd();
                shape2 = shape;
                str4 = str3;
                j4 = jM10772getScrimColor0d7_KjU;
                j5 = j3;
                modifier3 = modifier2;
                cCCModalSheetState2 = cCCModalSheetStateRememberCCCModalSheetState;
                str5 = strStringResource;
                function4 = function2;
                z5 = z;
                z6 = z2;
                z7 = z3;
                function5 = function3;
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.sheet.CCCModalSheetKt$$ExternalSyntheticLambda8
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return CCCModalSheetKt.CCCModalSheet_vBC9BWo$lambda$13(onDismissRequest, modifier3, cCCModalSheetState2, shape2, j5, j4, str5, str4, function4, z5, z6, z7, function5, content, i, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i16 = i14 | 384;
        if ((i2 & 3072) == 0) {
            i16 |= composerStartRestartGroup.changedInstance(content) ? 2048 : 1024;
        }
        i18 = i16;
        if ((i4 & 306783379) == 306783378) {
            z4 = true;
        } else {
            z4 = true;
        }
        if (composerStartRestartGroup.shouldExecute(z4, i4 & 1)) {
            composerStartRestartGroup.startDefaults();
            ComposerKt.sourceInformation(composerStartRestartGroup, "169@7453L28,173@7668L36,174@7732L41");
            if ((i & 1) != 0) {
                if (i23 != 0) {
                    modifier2 = Modifier.INSTANCE;
                }
                if ((i3 & 4) != 0) {
                    i4 &= -897;
                    cCCModalSheetStateRememberCCCModalSheetState = rememberCCCModalSheetState(composerStartRestartGroup, 0);
                }
                if ((i3 & 8) != 0) {
                    shape3 = CCCModalSheetDefaults.INSTANCE.getShape();
                    i4 &= -7169;
                } else {
                    shape3 = shape;
                }
                if (i5 != 0) {
                    jM6624getWhite0d7_KjU = Color.INSTANCE.m6624getWhite0d7_KjU();
                } else {
                    jM6624getWhite0d7_KjU = j3;
                }
                if ((i3 & 32) != 0) {
                    jM10772getScrimColor0d7_KjU = CCCModalSheetDefaults.INSTANCE.m10772getScrimColor0d7_KjU();
                    i4 &= -458753;
                }
                if ((i3 & 64) != 0) {
                    i4 &= -3670017;
                    strStringResource = StringResources_androidKt.stringResource(R.string.sheet_close, composerStartRestartGroup, 0);
                    i19 = 0;
                } else {
                    i19 = 0;
                }
                if ((i3 & 128) != 0) {
                    strStringResource2 = StringResources_androidKt.stringResource(R.string.sheet_pane_title, composerStartRestartGroup, i19);
                    i4 &= -29360129;
                } else {
                    strStringResource2 = str3;
                }
                if ((i3 & 256) != 0) {
                    function6 = new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.sheet.CCCModalSheetKt$$ExternalSyntheticLambda5
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return CCCModalSheetKt.CCCModalSheet_vBC9BWo$lambda$0((Composer) obj, ((Integer) obj2).intValue());
                        }
                    };
                    i4 &= -234881025;
                } else {
                    function6 = function2;
                }
                if (i7 != 0) {
                    z8 = true;
                } else {
                    z8 = z;
                }
                if (i9 != 0) {
                    z9 = true;
                } else {
                    z9 = z2;
                }
                if (i12 != 0) {
                    z10 = true;
                } else {
                    z10 = z3;
                }
                if (i15 != 0) {
                    z11 = z10;
                    function7 = null;
                } else {
                    z11 = z10;
                    function7 = function3;
                }
                shape4 = shape3;
                z12 = z8;
                str6 = strStringResource;
            } else {
                if (i23 != 0) {
                    modifier2 = Modifier.INSTANCE;
                }
                if ((i3 & 4) != 0) {
                    i4 &= -897;
                    cCCModalSheetStateRememberCCCModalSheetState = rememberCCCModalSheetState(composerStartRestartGroup, 0);
                }
                if ((i3 & 8) != 0) {
                    shape3 = CCCModalSheetDefaults.INSTANCE.getShape();
                    i4 &= -7169;
                } else {
                    shape3 = shape;
                }
                if (i5 != 0) {
                    jM6624getWhite0d7_KjU = Color.INSTANCE.m6624getWhite0d7_KjU();
                } else {
                    jM6624getWhite0d7_KjU = j3;
                }
                if ((i3 & 32) != 0) {
                    jM10772getScrimColor0d7_KjU = CCCModalSheetDefaults.INSTANCE.m10772getScrimColor0d7_KjU();
                    i4 &= -458753;
                }
                if ((i3 & 64) != 0) {
                    i4 &= -3670017;
                    strStringResource = StringResources_androidKt.stringResource(R.string.sheet_close, composerStartRestartGroup, 0);
                    i19 = 0;
                } else {
                    i19 = 0;
                }
                if ((i3 & 128) != 0) {
                    strStringResource2 = StringResources_androidKt.stringResource(R.string.sheet_pane_title, composerStartRestartGroup, i19);
                    i4 &= -29360129;
                } else {
                    strStringResource2 = str3;
                }
                if ((i3 & 256) != 0) {
                    function6 = new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.sheet.CCCModalSheetKt$$ExternalSyntheticLambda5
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return CCCModalSheetKt.CCCModalSheet_vBC9BWo$lambda$0((Composer) obj, ((Integer) obj2).intValue());
                        }
                    };
                    i4 &= -234881025;
                } else {
                    function6 = function2;
                }
                if (i7 != 0) {
                    z8 = true;
                } else {
                    z8 = z;
                }
                if (i9 != 0) {
                    z9 = true;
                } else {
                    z9 = z2;
                }
                if (i12 != 0) {
                    z10 = true;
                } else {
                    z10 = z3;
                }
                if (i15 != 0) {
                    z11 = z10;
                    function7 = null;
                } else {
                    z11 = z10;
                    function7 = function3;
                }
                shape4 = shape3;
                z12 = z8;
                str6 = strStringResource;
            }
            composerStartRestartGroup.endDefaults();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1822604142, i4, i18, "com.cccis.cccone.app.ui.compose.component.sheet.CCCModalSheet (CCCModalSheet.kt:181)");
            }
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 773894976, "CC(rememberCoroutineScope)N(getContext)616@28039L68:Effects.kt#9igjgp");
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 683736516, "CC(remember):Effects.kt#9igjgp");
            objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composerStartRestartGroup);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            coroutineScope = (CoroutineScope) objRememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 824105972, "CC(remember):CCCModalSheet.kt#9igjgp");
            objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            z13 = z12;
            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            final MutableState mutableState11 = (MutableState) objRememberedValue2;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 824107796, "CC(remember):CCCModalSheet.kt#9igjgp");
            objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            mutableState = (MutableState) objRememberedValue3;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 824109556, "CC(remember):CCCModalSheet.kt#9igjgp");
            objRememberedValue4 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
            }
            mutableState2 = (MutableState) objRememberedValue4;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 824188098, "CC(remember):CCCModalSheet.kt#9igjgp");
            i20 = (i4 & 896) ^ 384;
            if (i20 > 256) {
                mutableState3 = mutableState2;
                if ((i4 & 384) != 256) {
                    z14 = true;
                } else {
                    z14 = false;
                }
            } else {
                mutableState3 = mutableState2;
                if ((i4 & 384) != 256) {
                    z14 = true;
                } else {
                    z14 = false;
                }
            }
            boolean z28 = z14;
            if ((i4 & 1879048192) == 536870912) {
                z15 = true;
            } else {
                z15 = false;
            }
            z16 = z28 | z15;
            objRememberedValue5 = composerStartRestartGroup.rememberedValue();
            if (z16) {
                objRememberedValue5 = new CCCModalSheetKt$CCCModalSheet$connection$1$1(z13, cCCModalSheetStateRememberCCCModalSheetState, coroutineScope, mutableState, onDismissRequest);
                function0 = onDismissRequest;
                z17 = true;
                composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
            } else {
                objRememberedValue5 = new CCCModalSheetKt$CCCModalSheet$connection$1$1(z13, cCCModalSheetStateRememberCCCModalSheetState, coroutineScope, mutableState, onDismissRequest);
                function0 = onDismissRequest;
                z17 = true;
                composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
            }
            final CCCModalSheetKt$CCCModalSheet$connection$1$1 cCCModalSheetKt$CCCModalSheet$connection$1$5 = (CCCModalSheetKt$CCCModalSheet$connection$1$1) objRememberedValue5;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            final boolean z29 = z9;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 824240525, "CC(remember):CCCModalSheet.kt#9igjgp");
            boolean zChangedInstance5 = (((i20 > 256 || !composerStartRestartGroup.changed(cCCModalSheetStateRememberCCCModalSheetState)) && (i4 & 384) != 256) ? false : z17) | composerStartRestartGroup.changedInstance(coroutineScope);
            if ((i4 & 14) == 4) {
                z18 = z17;
            } else {
                z18 = false;
            }
            z19 = zChangedInstance5 | z18;
            objRememberedValue6 = composerStartRestartGroup.rememberedValue();
            if (!z19) {
                objRememberedValue6 = new Function0() { // from class: com.cccis.cccone.app.ui.compose.component.sheet.CCCModalSheetKt$$ExternalSyntheticLambda6
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return CCCModalSheetKt.CCCModalSheet_vBC9BWo$lambda$11$0(coroutineScope, cCCModalSheetStateRememberCCCModalSheetState, function0, mutableState);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
            } else {
                objRememberedValue6 = new Function0() { // from class: com.cccis.cccone.app.ui.compose.component.sheet.CCCModalSheetKt$$ExternalSyntheticLambda6
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return CCCModalSheetKt.CCCModalSheet_vBC9BWo$lambda$11$0(coroutineScope, cCCModalSheetStateRememberCCCModalSheetState, function0, mutableState);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            final Function0 function11 = function0;
            final long j14 = jM6624getWhite0d7_KjU;
            final long j15 = jM10772getScrimColor0d7_KjU;
            final MutableState mutableState12 = mutableState3;
            AndroidDialog_androidKt.Dialog((Function0) objRememberedValue6, new DialogProperties(false, false, null, false, false, strStringResource2, 0, null, 196, null), ComposableLambdaKt.rememberComposableLambda(408583515, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.sheet.CCCModalSheetKt$$ExternalSyntheticLambda7
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return CCCModalSheetKt.CCCModalSheet_vBC9BWo$lambda$12(j14, z29, coroutineScope, cCCModalSheetStateRememberCCCModalSheetState, function11, mutableState, mutableState11, mutableState12, j15, str6, z11, cCCModalSheetKt$CCCModalSheet$connection$1$5, z13, strStringResource2, modifier2, shape4, function6, function7, content, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, 384, 0);
            composer2 = composerStartRestartGroup;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            j4 = j15;
            str5 = str6;
            z7 = z11;
            z5 = z13;
            str4 = strStringResource2;
            shape2 = shape4;
            function4 = function6;
            function5 = function7;
            z6 = z29;
            cCCModalSheetState2 = cCCModalSheetStateRememberCCCModalSheetState;
            j5 = j14;
            modifier3 = modifier2;
        } else {
            composer2 = composerStartRestartGroup;
            composer2.skipToGroupEnd();
            shape2 = shape;
            str4 = str3;
            j4 = jM10772getScrimColor0d7_KjU;
            j5 = j3;
            modifier3 = modifier2;
            cCCModalSheetState2 = cCCModalSheetStateRememberCCCModalSheetState;
            str5 = strStringResource;
            function4 = function2;
            z5 = z;
            z6 = z2;
            z7 = z3;
            function5 = function3;
        }
        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.sheet.CCCModalSheetKt$$ExternalSyntheticLambda8
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return CCCModalSheetKt.CCCModalSheet_vBC9BWo$lambda$13(onDismissRequest, modifier3, cCCModalSheetState2, shape2, j5, j4, str5, str4, function4, z5, z6, z7, function5, content, i, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean CCCModalSheet_vBC9BWo$lambda$2(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void CCCModalSheet_vBC9BWo$lambda$3(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean CCCModalSheet_vBC9BWo$lambda$5(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    private static final void CCCModalSheet_vBC9BWo$lambda$6(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean CCCModalSheet_vBC9BWo$lambda$8(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void CCCModalSheet_vBC9BWo$lambda$9(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public static final Object CCCModalSheet_vBC9BWo$exit(CCCModalSheetState cCCModalSheetState, Function0<Unit> function0, MutableState<Boolean> mutableState, float f, Continuation<? super Unit> continuation) {
        CCCModalSheetKt$CCCModalSheet$exit$1 cCCModalSheetKt$CCCModalSheet$exit$1;
        if (continuation instanceof CCCModalSheetKt$CCCModalSheet$exit$1) {
            cCCModalSheetKt$CCCModalSheet$exit$1 = (CCCModalSheetKt$CCCModalSheet$exit$1) continuation;
            if ((cCCModalSheetKt$CCCModalSheet$exit$1.label & Integer.MIN_VALUE) != 0) {
                cCCModalSheetKt$CCCModalSheet$exit$1.label -= Integer.MIN_VALUE;
            } else {
                cCCModalSheetKt$CCCModalSheet$exit$1 = new CCCModalSheetKt$CCCModalSheet$exit$1(continuation);
            }
        } else {
            cCCModalSheetKt$CCCModalSheet$exit$1 = new CCCModalSheetKt$CCCModalSheet$exit$1(continuation);
        }
        Object obj = cCCModalSheetKt$CCCModalSheet$exit$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = cCCModalSheetKt$CCCModalSheet$exit$1.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                if (CCCModalSheet_vBC9BWo$lambda$5(mutableState)) {
                    return Unit.INSTANCE;
                }
                CCCModalSheet_vBC9BWo$lambda$6(mutableState, true);
                float heightPx$androidApp = cCCModalSheetState.getHeightPx$androidApp();
                AnimationSpec<Float> exitSpec = CCCModalSheetDefaults.INSTANCE.getExitSpec();
                cCCModalSheetKt$CCCModalSheet$exit$1.L$0 = SpillingKt.nullOutSpilledVariable(cCCModalSheetState);
                cCCModalSheetKt$CCCModalSheet$exit$1.L$1 = function0;
                cCCModalSheetKt$CCCModalSheet$exit$1.L$2 = mutableState;
                cCCModalSheetKt$CCCModalSheet$exit$1.F$0 = f;
                cCCModalSheetKt$CCCModalSheet$exit$1.label = 1;
                if (cCCModalSheetState.animateTo$androidApp(heightPx$androidApp, exitSpec, f, cCCModalSheetKt$CCCModalSheet$exit$1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                float f2 = cCCModalSheetKt$CCCModalSheet$exit$1.F$0;
                mutableState = (MutableState) cCCModalSheetKt$CCCModalSheet$exit$1.L$2;
                function0 = (Function0) cCCModalSheetKt$CCCModalSheet$exit$1.L$1;
                ResultKt.throwOnFailure(obj);
            }
            function0.invoke();
            return Unit.INSTANCE;
        } catch (CancellationException e) {
            CCCModalSheet_vBC9BWo$lambda$6(mutableState, false);
            throw e;
        }
    }

    static /* synthetic */ Object CCCModalSheet_vBC9BWo$exit$default(CCCModalSheetState cCCModalSheetState, Function0 function0, MutableState mutableState, float f, Continuation continuation, int i, Object obj) {
        if ((i & 8) != 0) {
            f = 0.0f;
        }
        return CCCModalSheet_vBC9BWo$exit(cCCModalSheetState, function0, mutableState, f, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object CCCModalSheet_vBC9BWo$settle(CCCModalSheetState cCCModalSheetState, boolean z, MutableState<Boolean> mutableState, Function0<Unit> function0, float f, Continuation<? super Unit> continuation) {
        if (CCCModalSheet_vBC9BWo$lambda$5(mutableState)) {
            return Unit.INSTANCE;
        }
        float heightPx$androidApp = cCCModalSheetState.getHeightPx$androidApp();
        boolean z2 = heightPx$androidApp > 0.0f && cCCModalSheetState.getTargetY() > heightPx$androidApp * 0.5f;
        if (z && (z2 || f > 1500.0f)) {
            Object objCCCModalSheet_vBC9BWo$exit = CCCModalSheet_vBC9BWo$exit(cCCModalSheetState, function0, mutableState, f, continuation);
            return objCCCModalSheet_vBC9BWo$exit == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCCCModalSheet_vBC9BWo$exit : Unit.INSTANCE;
        }
        Object objAnimateTo$androidApp = cCCModalSheetState.animateTo$androidApp(0.0f, CCCModalSheetDefaults.INSTANCE.getSettleSpec(), f, continuation);
        return objAnimateTo$androidApp == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objAnimateTo$androidApp : Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float CCCModalSheet_vBC9BWo$consumeDrag(CCCModalSheetState cCCModalSheetState, CoroutineScope coroutineScope, MutableState<Boolean> mutableState, float f) {
        if (CCCModalSheet_vBC9BWo$lambda$5(mutableState)) {
            return 0.0f;
        }
        float heightPx$androidApp = cCCModalSheetState.getHeightPx$androidApp();
        if (heightPx$androidApp <= 0.0f) {
            return 0.0f;
        }
        float fFloatValue = (cCCModalSheetState.getOffsetY$androidApp().isRunning() && cCCModalSheetState.getPendingSnap() == null) ? cCCModalSheetState.getOffsetY$androidApp().getValue().floatValue() : cCCModalSheetState.getTargetY();
        float fCoerceIn = RangesKt.coerceIn(f + fFloatValue, 0.0f, heightPx$androidApp);
        float f2 = fCoerceIn - fFloatValue;
        cCCModalSheetState.setTargetY$androidApp(fCoerceIn);
        if (f2 == 0.0f) {
            return f2;
        }
        cCCModalSheetState.setPendingSnap$androidApp(BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new CCCModalSheetKt$CCCModalSheet$consumeDrag$1(cCCModalSheetState, fCoerceIn, null), 3, null));
        return f2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CCCModalSheet_vBC9BWo$lambda$11$0(CoroutineScope coroutineScope, CCCModalSheetState cCCModalSheetState, Function0 function0, MutableState mutableState) {
        BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new CCCModalSheetKt$CCCModalSheet$2$1$1(cCCModalSheetState, function0, mutableState, null), 3, null);
        return Unit.INSTANCE;
    }

    static final Unit CCCModalSheet_vBC9BWo$lambda$12(long j, boolean z, final CoroutineScope coroutineScope, final CCCModalSheetState cCCModalSheetState, final Function0 function0, final MutableState mutableState, final MutableState mutableState2, MutableState mutableState3, long j2, String str, boolean z2, CCCModalSheetKt$CCCModalSheet$connection$1$1 cCCModalSheetKt$CCCModalSheet$connection$1$1, boolean z3, final String str2, Modifier modifier, Shape shape, final Function2 function2, final Function2 function3, final Function3 function4, Composer composer, int i) {
        Boolean bool;
        Function0 function1;
        MutableState mutableState4;
        String str3;
        boolean z4;
        ComposerKt.sourceInformation(composer, "C298@12900L7,300@12985L1101,300@12974L1112,329@14429L527,329@14386L570,342@14966L1689:CCCModalSheet.kt#24juri");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(408583515, i, -1, "com.cccis.cccone.app.ui.compose.component.sheet.CCCModalSheet.<anonymous> (CCCModalSheet.kt:298)");
            }
            ProvidableCompositionLocal<View> localView = AndroidCompositionLocals_androidKt.getLocalView();
            ComposerKt.sourceInformationMarkerStart(composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = composer.consume(localView);
            ComposerKt.sourceInformationMarkerEnd(composer);
            final View view = (View) objConsume;
            final boolean z5 = ColorKt.m6639luminance8_81llA(j) > 0.5f;
            ComposerKt.sourceInformationMarkerStart(composer, 1806738984, "CC(remember):CCCModalSheet.kt#9igjgp");
            boolean zChangedInstance = composer.changedInstance(view) | composer.changed(z5);
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.cccis.cccone.app.ui.compose.component.sheet.CCCModalSheetKt$$ExternalSyntheticLambda13
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return CCCModalSheetKt.CCCModalSheet_vBC9BWo$lambda$12$0$0(view, z5);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            EffectsKt.SideEffect((Function0) objRememberedValue, composer, 0);
            if (z) {
                composer.startReplaceGroup(175554376);
                ComposerKt.sourceInformation(composer, "325@14274L27,325@14262L39");
                ComposerKt.sourceInformationMarkerStart(composer, 1806779158, "CC(remember):CCCModalSheet.kt#9igjgp");
                boolean zChangedInstance2 = composer.changedInstance(coroutineScope) | composer.changed(cCCModalSheetState) | composer.changed(function0);
                Object objRememberedValue2 = composer.rememberedValue();
                if (zChangedInstance2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue2 = new Function0() { // from class: com.cccis.cccone.app.ui.compose.component.sheet.CCCModalSheetKt$$ExternalSyntheticLambda14
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return CCCModalSheetKt.CCCModalSheet_vBC9BWo$lambda$12$1$0(coroutineScope, cCCModalSheetState, function0, mutableState);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue2);
                }
                ComposerKt.sourceInformationMarkerEnd(composer);
                BackHandlerKt.BackHandler(false, (Function0) objRememberedValue2, composer, 0, 1);
                composer.endReplaceGroup();
            } else {
                composer.startReplaceGroup(175614919);
                composer.endReplaceGroup();
            }
            Integer numValueOf = Integer.valueOf(cCCModalSheetState.getHeightPx$androidApp());
            Boolean boolValueOf = Boolean.valueOf(CCCModalSheet_vBC9BWo$lambda$5(mutableState));
            ComposerKt.sourceInformationMarkerStart(composer, 1806784618, "CC(remember):CCCModalSheet.kt#9igjgp");
            boolean zChanged = composer.changed(cCCModalSheetState);
            Object objRememberedValue3 = composer.rememberedValue();
            if (zChanged || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                bool = boolValueOf;
                objRememberedValue3 = (Function2) new CCCModalSheetKt$CCCModalSheet$3$3$1(cCCModalSheetState, mutableState2, mutableState, mutableState3, null);
                composer.updateRememberedValue(objRememberedValue3);
            } else {
                bool = boolValueOf;
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            EffectsKt.LaunchedEffect(numValueOf, bool, (Function2) objRememberedValue3, composer, 0);
            Modifier modifierFillMaxSize$default = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
            ComposerKt.sourceInformationMarkerStart(composer, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer, modifierFillMaxSize$default);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer.startReusableNode();
            if (composer.getInserting()) {
                composer.createNode(constructor);
            } else {
                composer.useNode();
            }
            Composer composerM5689constructorimpl = Updater.m5689constructorimpl(composer);
            Updater.m5697setimpl(composerM5689constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5697setimpl(composerM5689constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m5693initimpl(composerM5689constructorimpl, Integer.valueOf(iHashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m5695reconcileimpl(composerM5689constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m5697setimpl(composerM5689constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, -342470327, "C346@15193L18,343@15008L374,355@15556L50,356@15642L30,357@15708L35,362@15999L31,362@15976L54,363@16072L19,364@16133L129,369@16317L27,373@16467L178,351@15396L1249:CCCModalSheet.kt#24juri");
            ComposerKt.sourceInformationMarkerStart(composer, -11043129, "CC(remember):CCCModalSheet.kt#9igjgp");
            boolean zChanged2 = composer.changed(cCCModalSheetState);
            Object objRememberedValue4 = composer.rememberedValue();
            if (zChanged2 || objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue4 = new Function0() { // from class: com.cccis.cccone.app.ui.compose.component.sheet.CCCModalSheetKt$$ExternalSyntheticLambda15
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Float.valueOf(cCCModalSheetState.getProgress());
                    }
                };
                composer.updateRememberedValue(objRememberedValue4);
            }
            Function0 function5 = (Function0) objRememberedValue4;
            ComposerKt.sourceInformationMarkerEnd(composer);
            if (z2) {
                composer.startReplaceGroup(-342201806);
                ComposerKt.sourceInformation(composer, "348@15329L27");
                ComposerKt.sourceInformationMarkerStart(composer, -11038768, "CC(remember):CCCModalSheet.kt#9igjgp");
                boolean zChangedInstance3 = composer.changedInstance(coroutineScope) | composer.changed(cCCModalSheetState) | composer.changed(function0);
                Object objRememberedValue5 = composer.rememberedValue();
                if (zChangedInstance3 || objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue5 = new Function0() { // from class: com.cccis.cccone.app.ui.compose.component.sheet.CCCModalSheetKt$$ExternalSyntheticLambda16
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return CCCModalSheetKt.CCCModalSheet_vBC9BWo$lambda$12$3$1$0(coroutineScope, cCCModalSheetState, function0, mutableState);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue5);
                }
                ComposerKt.sourceInformationMarkerEnd(composer);
                composer.endReplaceGroup();
                function1 = (Function0) objRememberedValue5;
            } else {
                composer.startReplaceGroup(-342168792);
                composer.endReplaceGroup();
                function1 = null;
            }
            m10779ScrimKTwxG1Y(j2, function5, str, function1, composer, 0);
            Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(boxScopeInstance.align(Modifier.INSTANCE, Alignment.INSTANCE.getBottomCenter()), 0.0f, 1, null);
            ComposerKt.sourceInformationMarkerStart(composer, -11031481, "CC(remember):CCCModalSheet.kt#9igjgp");
            boolean zChanged3 = composer.changed(cCCModalSheetState);
            Object objRememberedValue6 = composer.rememberedValue();
            if (zChanged3 || objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue6 = new Function1() { // from class: com.cccis.cccone.app.ui.compose.component.sheet.CCCModalSheetKt$$ExternalSyntheticLambda17
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return CCCModalSheetKt.CCCModalSheet_vBC9BWo$lambda$12$3$2$0(cCCModalSheetState, (Density) obj);
                    }
                };
                composer.updateRememberedValue(objRememberedValue6);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            Modifier modifierOffset = OffsetKt.offset(modifierFillMaxWidth$default, (Function1) objRememberedValue6);
            ComposerKt.sourceInformationMarkerStart(composer, -11028749, "CC(remember):CCCModalSheet.kt#9igjgp");
            boolean zChanged4 = composer.changed(cCCModalSheetState);
            Object objRememberedValue7 = composer.rememberedValue();
            if (zChanged4 || objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue7 = new Function1() { // from class: com.cccis.cccone.app.ui.compose.component.sheet.CCCModalSheetKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return CCCModalSheetKt.CCCModalSheet_vBC9BWo$lambda$12$3$3$0(cCCModalSheetState, (IntSize) obj);
                    }
                };
                composer.updateRememberedValue(objRememberedValue7);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            Modifier modifierOnSizeChanged = OnRemeasuredModifierKt.onSizeChanged(modifierOffset, (Function1) objRememberedValue7);
            ComposerKt.sourceInformationMarkerStart(composer, -11026632, "CC(remember):CCCModalSheet.kt#9igjgp");
            Object objRememberedValue8 = composer.rememberedValue();
            if (objRememberedValue8 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue8 = new Function1() { // from class: com.cccis.cccone.app.ui.compose.component.sheet.CCCModalSheetKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return CCCModalSheetKt.CCCModalSheet_vBC9BWo$lambda$12$3$4$0(mutableState2, (GraphicsLayerScope) obj);
                    }
                };
                composer.updateRememberedValue(objRememberedValue8);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            Modifier modifierNestedScroll$default = NestedScrollModifierKt.nestedScroll$default(GraphicsLayerModifierKt.graphicsLayer(modifierOnSizeChanged, (Function1) objRememberedValue8), cCCModalSheetKt$CCCModalSheet$connection$1$1, null, 2, null);
            Orientation orientation = Orientation.Vertical;
            boolean z6 = z3 && !CCCModalSheet_vBC9BWo$lambda$5(mutableState);
            ComposerKt.sourceInformationMarkerStart(composer, -11017324, "CC(remember):CCCModalSheet.kt#9igjgp");
            boolean zChanged5 = composer.changed(cCCModalSheetState) | composer.changedInstance(coroutineScope);
            Object objRememberedValue9 = composer.rememberedValue();
            if (zChanged5 || objRememberedValue9 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue9 = new Function1() { // from class: com.cccis.cccone.app.ui.compose.component.sheet.CCCModalSheetKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return CCCModalSheetKt.CCCModalSheet_vBC9BWo$lambda$12$3$5$0(cCCModalSheetState, coroutineScope, mutableState, ((Float) obj).floatValue());
                    }
                };
                composer.updateRememberedValue(objRememberedValue9);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            DraggableState draggableStateRememberDraggableState = DraggableKt.rememberDraggableState((Function1) objRememberedValue9, composer, 0);
            ComposerKt.sourceInformationMarkerStart(composer, -11015000, "CC(remember):CCCModalSheet.kt#9igjgp");
            Object objRememberedValue10 = composer.rememberedValue();
            if (objRememberedValue10 == Composer.INSTANCE.getEmpty()) {
                mutableState4 = mutableState3;
                objRememberedValue10 = (Function3) new CCCModalSheetKt$CCCModalSheet$3$4$7$1(mutableState4, null);
                composer.updateRememberedValue(objRememberedValue10);
            } else {
                mutableState4 = mutableState3;
            }
            Function3 function6 = (Function3) objRememberedValue10;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, -11012938, "CC(remember):CCCModalSheet.kt#9igjgp");
            boolean zChanged6 = composer.changed(cCCModalSheetState) | composer.changed(z3) | composer.changed(function0);
            Object objRememberedValue11 = composer.rememberedValue();
            if (zChanged6 || objRememberedValue11 == Composer.INSTANCE.getEmpty()) {
                str3 = "CC(remember):CCCModalSheet.kt#9igjgp";
                MutableState mutableState5 = mutableState4;
                z4 = false;
                objRememberedValue11 = (Function3) new CCCModalSheetKt$CCCModalSheet$3$4$8$1(mutableState5, cCCModalSheetState, z3, mutableState, function0, null);
                composer.updateRememberedValue(objRememberedValue11);
            } else {
                str3 = "CC(remember):CCCModalSheet.kt#9igjgp";
                z4 = false;
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            Modifier modifierDraggable$default = DraggableKt.draggable$default(modifierNestedScroll$default, draggableStateRememberDraggableState, orientation, z6, null, false, function6, (Function3) objRememberedValue11, false, 152, null);
            ComposerKt.sourceInformationMarkerStart(composer, -11007152, str3);
            boolean zChanged7 = composer.changed(str2);
            Object objRememberedValue12 = composer.rememberedValue();
            if (zChanged7 || objRememberedValue12 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue12 = new Function1() { // from class: com.cccis.cccone.app.ui.compose.component.sheet.CCCModalSheetKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return CCCModalSheetKt.CCCModalSheet_vBC9BWo$lambda$12$3$8$0(str2, (SemanticsPropertyReceiver) obj);
                    }
                };
                composer.updateRememberedValue(objRememberedValue12);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            SurfaceKt.m4154SurfaceT9BRK9s(SemanticsModifierKt.semantics$default(modifierDraggable$default, z4, (Function1) objRememberedValue12, r3, null).then(modifier), shape, j, 0L, 0.0f, 0.0f, null, ComposableLambdaKt.rememberComposableLambda(-28200038, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.sheet.CCCModalSheetKt$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return CCCModalSheetKt.CCCModalSheet_vBC9BWo$lambda$12$3$9(function2, function3, function4, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composer, 54), composer, 12582912, 120);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CCCModalSheet_vBC9BWo$lambda$12$0$0(View view, boolean z) {
        Window window;
        ViewParent parent = view.getParent();
        DialogWindowProvider dialogWindowProvider = parent instanceof DialogWindowProvider ? (DialogWindowProvider) parent : null;
        if (dialogWindowProvider != null && (window = dialogWindowProvider.getWindow()) != null) {
            window.addFlags(Integer.MIN_VALUE);
            window.setLayout(-1, -1);
            window.setDimAmount(0.0f);
            window.setStatusBarColor(0);
            window.setNavigationBarColor(0);
            if (Build.VERSION.SDK_INT >= 29) {
                window.setNavigationBarContrastEnforced(false);
            }
            WindowInsetsControllerCompat insetsController = WindowCompat.getInsetsController(window, view);
            insetsController.setAppearanceLightStatusBars(z);
            insetsController.setAppearanceLightNavigationBars(z);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CCCModalSheet_vBC9BWo$lambda$12$1$0(CoroutineScope coroutineScope, CCCModalSheetState cCCModalSheetState, Function0 function0, MutableState mutableState) {
        BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new CCCModalSheetKt$CCCModalSheet$3$2$1$1(cCCModalSheetState, function0, mutableState, null), 3, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CCCModalSheet_vBC9BWo$lambda$12$3$1$0(CoroutineScope coroutineScope, CCCModalSheetState cCCModalSheetState, Function0 function0, MutableState mutableState) {
        BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new CCCModalSheetKt$CCCModalSheet$3$4$2$1$1(cCCModalSheetState, function0, mutableState, null), 3, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final IntOffset CCCModalSheet_vBC9BWo$lambda$12$3$2$0(CCCModalSheetState cCCModalSheetState, Density offset) {
        Intrinsics.checkNotNullParameter(offset, "$this$offset");
        return IntOffset.m9543boximpl(IntOffset.m9546constructorimpl(((long) MathKt.roundToInt(cCCModalSheetState.getOffsetY$androidApp().getValue().floatValue())) & 4294967295L));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CCCModalSheet_vBC9BWo$lambda$12$3$3$0(CCCModalSheetState cCCModalSheetState, IntSize intSize) {
        cCCModalSheetState.setHeightPx$androidApp((int) (intSize.m9599unboximpl() & 4294967295L));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CCCModalSheet_vBC9BWo$lambda$12$3$4$0(MutableState mutableState, GraphicsLayerScope graphicsLayer) {
        Intrinsics.checkNotNullParameter(graphicsLayer, "$this$graphicsLayer");
        graphicsLayer.setAlpha(CCCModalSheet_vBC9BWo$lambda$2(mutableState) ? 1.0f : 0.0f);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CCCModalSheet_vBC9BWo$lambda$12$3$5$0(CCCModalSheetState cCCModalSheetState, CoroutineScope coroutineScope, MutableState mutableState, float f) {
        CCCModalSheet_vBC9BWo$consumeDrag(cCCModalSheetState, coroutineScope, mutableState, f);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CCCModalSheet_vBC9BWo$lambda$12$3$8$0(String str, SemanticsPropertyReceiver semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        SemanticsPropertiesKt.setPaneTitle(semantics, str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CCCModalSheet_vBC9BWo$lambda$12$3$9(Function2 function2, Function2 function3, Function3 function4, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C374@16521L21,374@16485L146:CCCModalSheet.kt#24juri");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-28200038, i, -1, "com.cccis.cccone.app.ui.compose.component.sheet.CCCModalSheet.<anonymous>.<anonymous>.<anonymous> (CCCModalSheet.kt:374)");
            }
            Modifier modifierWindowInsetsPadding = WindowInsetsPaddingKt.windowInsetsPadding(Modifier.INSTANCE, (WindowInsets) function2.invoke(composer, 0));
            ComposerKt.sourceInformationMarkerStart(composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer, 0);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer, modifierWindowInsetsPadding);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer.startReusableNode();
            if (composer.getInserting()) {
                composer.createNode(constructor);
            } else {
                composer.useNode();
            }
            Composer composerM5689constructorimpl = Updater.m5689constructorimpl(composer);
            Updater.m5697setimpl(composerM5689constructorimpl, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5697setimpl(composerM5689constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m5693initimpl(composerM5689constructorimpl, Integer.valueOf(iHashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m5695reconcileimpl(composerM5689constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m5697setimpl(composerM5689constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, -1895277627, "C376@16604L9:CCCModalSheet.kt#24juri");
            if (function3 == null) {
                composer.startReplaceGroup(-1895270871);
            } else {
                composer.startReplaceGroup(-2139347752);
                ComposerKt.sourceInformation(composer, "375@16575L8");
                function3.invoke(composer, 0);
            }
            composer.endReplaceGroup();
            function4.invoke(columnScopeInstance, composer, 6);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: Scrim-KTwxG1Y, reason: not valid java name */
    private static final void m10779ScrimKTwxG1Y(final long j, final Function0<Float> function0, final String str, final Function0<Unit> function1, Composer composer, final int i) {
        int i2;
        Modifier.Companion companionSemantics;
        Composer composerStartRestartGroup = composer.startRestartGroup(-581544999);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(Scrim)N(color:c#ui.graphics.Color,alpha,contentDescription,onDismiss)395@17238L31,413@17855L73,413@17802L126:CCCModalSheet.kt#24juri");
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(j) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function0) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changed(str) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function1) ? 2048 : 1024;
        }
        if (!composerStartRestartGroup.shouldExecute((i2 & 1171) != 1170, i2 & 1)) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-581544999, i2, -1, "com.cccis.cccone.app.ui.compose.component.sheet.Scrim (CCCModalSheet.kt:394)");
            }
            final State stateRememberUpdatedState = SnapshotStateKt.rememberUpdatedState(function1, composerStartRestartGroup, (i2 >> 9) & 14);
            if (function1 != null) {
                composerStartRestartGroup.startReplaceGroup(1091255291);
                ComposerKt.sourceInformation(composerStartRestartGroup, "400@17387L52,401@17492L256");
                Modifier.Companion companion = Modifier.INSTANCE;
                Unit unit = Unit.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -518986035, "CC(remember):CCCModalSheet.kt#9igjgp");
                boolean zChanged = composerStartRestartGroup.changed(stateRememberUpdatedState);
                CCCModalSheetKt$Scrim$dismissModifier$1$1 cCCModalSheetKt$Scrim$dismissModifier$1$1RememberedValue = composerStartRestartGroup.rememberedValue();
                if (zChanged || cCCModalSheetKt$Scrim$dismissModifier$1$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                    cCCModalSheetKt$Scrim$dismissModifier$1$1RememberedValue = new CCCModalSheetKt$Scrim$dismissModifier$1$1(stateRememberUpdatedState);
                    composerStartRestartGroup.updateRememberedValue(cCCModalSheetKt$Scrim$dismissModifier$1$1RememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                Modifier modifierPointerInput = SuspendingPointerInputFilterKt.pointerInput(companion, unit, (PointerInputEventHandler) cCCModalSheetKt$Scrim$dismissModifier$1$1RememberedValue);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -518982471, "CC(remember):CCCModalSheet.kt#9igjgp");
                boolean zChanged2 = ((i2 & 896) == 256) | composerStartRestartGroup.changed(stateRememberUpdatedState);
                Object objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (zChanged2 || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function1() { // from class: com.cccis.cccone.app.ui.compose.component.sheet.CCCModalSheetKt$$ExternalSyntheticLambda9
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return CCCModalSheetKt.Scrim_KTwxG1Y$lambda$2$0(str, stateRememberUpdatedState, (SemanticsPropertyReceiver) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                companionSemantics = SemanticsModifierKt.semantics(modifierPointerInput, true, (Function1) objRememberedValue);
                composerStartRestartGroup.endReplaceGroup();
            } else {
                composerStartRestartGroup.startReplaceGroup(1091675465);
                composerStartRestartGroup.endReplaceGroup();
                companionSemantics = Modifier.INSTANCE;
            }
            Modifier modifierThen = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null).then(companionSemantics);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -518971038, "CC(remember):CCCModalSheet.kt#9igjgp");
            boolean z = ((i2 & 14) == 4) | ((i2 & 112) == 32);
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (z || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function1() { // from class: com.cccis.cccone.app.ui.compose.component.sheet.CCCModalSheetKt$$ExternalSyntheticLambda10
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return CCCModalSheetKt.Scrim_KTwxG1Y$lambda$3$0(j, function0, (DrawScope) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            CanvasKt.Canvas(modifierThen, (Function1) objRememberedValue2, composerStartRestartGroup, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.sheet.CCCModalSheetKt$$ExternalSyntheticLambda11
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return CCCModalSheetKt.Scrim_KTwxG1Y$lambda$4(j, function0, str, function1, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Scrim_KTwxG1Y$lambda$2$0(String str, final State state, SemanticsPropertyReceiver semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        SemanticsPropertiesKt.setContentDescription(semantics, str);
        SemanticsPropertiesKt.onClick$default(semantics, null, new Function0() { // from class: com.cccis.cccone.app.ui.compose.component.sheet.CCCModalSheetKt$$ExternalSyntheticLambda12
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(CCCModalSheetKt.Scrim_KTwxG1Y$lambda$2$0$0(state));
            }
        }, 1, null);
        SemanticsPropertiesKt.setTraversalIndex(semantics, 1.0f);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean Scrim_KTwxG1Y$lambda$2$0$0(State state) {
        Function0<Unit> function0Scrim_KTwxG1Y$lambda$0 = Scrim_KTwxG1Y$lambda$0(state);
        if (function0Scrim_KTwxG1Y$lambda$0 == null) {
            return true;
        }
        function0Scrim_KTwxG1Y$lambda$0.invoke();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Scrim_KTwxG1Y$lambda$3$0(long j, Function0 function0, DrawScope Canvas) {
        Intrinsics.checkNotNullParameter(Canvas, "$this$Canvas");
        DrawScope.m7155drawRectnJ9OG0$default(Canvas, j, 0L, 0L, RangesKt.coerceIn(((Number) function0.invoke()).floatValue(), 0.0f, 1.0f), null, null, 0, 118, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Function0<Unit> Scrim_KTwxG1Y$lambda$0(State<? extends Function0<Unit>> state) {
        return state.getValue();
    }
}
