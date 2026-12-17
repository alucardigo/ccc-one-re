package com.cccis.cccone.app.ui.compose.component;

import androidx.compose.animation.core.Easing;
import androidx.compose.animation.core.SnapSpec;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.Indication;
import androidx.compose.foundation.IndicationKt;
import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.interaction.InteractionSourceKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.BoxWithConstraintsKt;
import androidx.compose.foundation.layout.BoxWithConstraintsScope;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.shape.CornerBasedShape;
import androidx.compose.material.FractionalThreshold;
import androidx.compose.material.SwipeableKt;
import androidx.compose.material.SwipeableState;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.AlphaKt;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.semantics.CustomAccessibilityAction;
import androidx.compose.ui.semantics.SemanticsModifierKt;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.IntOffset;
import androidx.compose.ui.unit.LayoutDirection;
import com.cccis.cccone.app.ui.compose.theme.ColorKt;
import com.cccis.cccone.app.ui.compose.theme.ThemeKt;
import com.cccis.cccone.views.workFile.areas.jumpstart.partUK.viewmodels.PartUkViewModel;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: RevealSwipe.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0092\u0001\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0010\n\u0002\u0018\u0002\u001a8\u0010\u0003\u001a\u0002H\u0004\"\u0004\b\u0000\u0010\u0004*\u0002H\u00042\u0006\u0010\u0005\u001a\u0002H\u00042\u0017\u0010\u0006\u001a\u0013\u0012\u0004\u0012\u0002H\u0004\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0002\b\tH\u0002¢\u0006\u0002\u0010\n\u001aÒ\u0003\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\b2\u0010\b\u0002\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u00112\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00132\u000e\b\u0002\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\b0\u00112\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00132\u000e\b\u0002\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\b0\u00112\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00132\u000e\b\u0002\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\b0\u00112\b\b\u0002\u0010\u0019\u001a\u00020\b2\b\b\u0002\u0010\u001a\u001a\u00020\b2\b\b\u0002\u0010\u001b\u001a\u00020\b2\b\b\u0002\u0010\u001c\u001a\u00020\b2\b\b\u0002\u0010\u001d\u001a\u00020\b2\b\b\u0002\u0010\u001e\u001a\u00020\u001f2\b\b\u0002\u0010 \u001a\u00020!2\b\b\u0002\u0010\"\u001a\u00020#2\b\b\u0002\u0010$\u001a\u00020#2\u000e\b\u0002\u0010%\u001a\b\u0012\u0004\u0012\u00020'0&2\b\b\u0002\u0010(\u001a\u00020)2\b\b\u0002\u0010*\u001a\u00020\u000e2\b\b\u0002\u0010+\u001a\u00020#2\b\b\u0002\u0010,\u001a\u00020)2\b\b\u0002\u0010-\u001a\u00020)2\b\b\u0002\u0010.\u001a\u00020)2\b\b\u0002\u0010/\u001a\u0002002\u0012\b\u0002\u00101\u001a\f\u0012\u0004\u0012\u00020\u00020\u0001j\u0002`22\n\b\u0002\u00103\u001a\u0004\u0018\u0001042\u001e\b\u0002\u00105\u001a\u0018\u0012\u0004\u0012\u000206\u0012\u0004\u0012\u00020\f0\u0007¢\u0006\u0002\b7¢\u0006\u0002\b\t2\u001e\b\u0002\u00108\u001a\u0018\u0012\u0004\u0012\u000206\u0012\u0004\u0012\u00020\f0\u0007¢\u0006\u0002\b7¢\u0006\u0002\b\t2\u001e\b\u0002\u00109\u001a\u0018\u0012\u0004\u0012\u000206\u0012\u0004\u0012\u00020\f0\u0007¢\u0006\u0002\b7¢\u0006\u0002\b\t2\u0017\u0010:\u001a\u0013\u0012\u0004\u0012\u00020;\u0012\u0004\u0012\u00020\f0\u0007¢\u0006\u0002\b7H\u0007¢\u0006\u0004\b<\u0010=\u001aC\u0010>\u001a\u00020\u000e*\u00020\u000e2\u0006\u0010?\u001a\u00020@2\u0006\u0010$\u001a\u00020#2\f\u0010%\u001a\b\u0012\u0004\u0012\u00020'0&2\u0010\u00101\u001a\f\u0012\u0004\u0012\u00020\u00020\u0001j\u0002`2H\u0003¢\u0006\u0004\bA\u0010B\u001a\f\u0010C\u001a\u00020@*\u00020@H\u0002\u001a7\u0010D\u001a\f\u0012\u0004\u0012\u00020\u00020\u0001j\u0002`22\b\b\u0002\u0010E\u001a\u00020\u00022\u0014\b\u0002\u0010F\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\b0\u0007H\u0007¢\u0006\u0002\u0010G\u001a\u001c\u0010H\u001a\u00020\f*\f\u0012\u0004\u0012\u00020\u00020\u0001j\u0002`2H\u0087@¢\u0006\u0002\u0010I\u001a\u001c\u0010J\u001a\u00020\f*\f\u0012\u0004\u0012\u00020\u00020\u0001j\u0002`2H\u0087@¢\u0006\u0002\u0010I\u001a\u001c\u0010K\u001a\u00020\f*\f\u0012\u0004\u0012\u00020\u00020\u0001j\u0002`2H\u0087@¢\u0006\u0002\u0010I\u001a\u001c\u0010L\u001a\u00020\f*\f\u0012\u0004\u0012\u00020\u00020\u0001j\u0002`2H\u0087@¢\u0006\u0002\u0010I\u001a\r\u0010M\u001a\u00020\fH\u0003¢\u0006\u0002\u0010N*\u0016\u0010\u0000\"\b\u0012\u0004\u0012\u00020\u00020\u00012\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006O²\u0006\n\u0010P\u001a\u00020QX\u008a\u008e\u0002"}, d2 = {"RevealState", "Landroidx/compose/material/SwipeableState;", "Lcom/cccis/cccone/app/ui/compose/component/RevealValue;", "or", "T", "orValue", "whenClosure", "Lkotlin/Function1;", "", "Lkotlin/ExtensionFunctionType;", "(Ljava/lang/Object;Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "RevealSwipe", "", "modifier", "Landroidx/compose/ui/Modifier;", "enableSwipe", "onContentClick", "Lkotlin/Function0;", "backgroundStartActionOneLabel", "", "onBackgroundStartOneClick", "backgroundStartActionTwoLabel", "onBackgroundStartTwoClick", "backgroundEndActionLabel", "onBackgroundEndClick", "closeOnContentClick", "closeOnBackgroundStartOneClick", "closeOnBackgroundStartTwoClick", "closeOnBackgroundEndClick", "animateBackgroundCardColor", "shape", "Landroidx/compose/foundation/shape/CornerBasedShape;", "alphaEasing", "Landroidx/compose/animation/core/Easing;", "maxRevealDp", "Landroidx/compose/ui/unit/Dp;", "maxAmountOfOverflow", "directions", "", "Lcom/cccis/cccone/app/ui/compose/component/RevealDirection;", "contentColor", "Landroidx/compose/ui/graphics/Color;", "backgroundCardModifier", "backgroundCardElevation", "backgroundCardStartColor", "backgroundCardEndColor", "backgroundCardContentColor", "coroutineScope", "Lkotlinx/coroutines/CoroutineScope;", RemoteConfigConstants.ResponseFieldKey.STATE, "Lcom/cccis/cccone/app/ui/compose/component/RevealState;", "partUkVM", "Lcom/cccis/cccone/views/workFile/areas/jumpstart/partUK/viewmodels/PartUkViewModel;", "hiddenContentEnd", "Landroidx/compose/foundation/layout/RowScope;", "Landroidx/compose/runtime/Composable;", "hiddenContentStartOne", "hiddenContentStartTwo", "content", "Landroidx/compose/ui/graphics/Shape;", "RevealSwipe-UwEk8Gs", "(Landroidx/compose/ui/Modifier;ZLkotlin/jvm/functions/Function0;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Ljava/lang/String;Lkotlin/jvm/functions/Function0;ZZZZZLandroidx/compose/foundation/shape/CornerBasedShape;Landroidx/compose/animation/core/Easing;FFLjava/util/Set;JLandroidx/compose/ui/Modifier;FJJJLkotlinx/coroutines/CoroutineScope;Landroidx/compose/material/SwipeableState;Lcom/cccis/cccone/views/workFile/areas/jumpstart/partUK/viewmodels/PartUkViewModel;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;IIIIII)V", "revealSwipeable", "maxRevealPx", "", "revealSwipeable-TDGSqEk", "(Landroidx/compose/ui/Modifier;FFLjava/util/Set;Landroidx/compose/material/SwipeableState;)Landroidx/compose/ui/Modifier;", "nonNaNorZero", "rememberRevealState", "initialValue", "confirmStateChange", "(Lcom/cccis/cccone/app/ui/compose/component/RevealValue;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)Landroidx/compose/material/SwipeableState;", "reset", "(Landroidx/compose/material/SwipeableState;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "revealStart", "revealEnd", "resetFast", "RevealSwipePreview", "(Landroidx/compose/runtime/Composer;I)V", "androidApp", "shapeSize", "Landroidx/compose/ui/geometry/Size;"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class RevealSwipeKt {
    public static /* synthetic */ void RevealState$annotations() {
    }

    static final Unit RevealSwipePreview$lambda$0(int i, Composer composer, int i2) {
        RevealSwipePreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean RevealSwipe_UwEk8Gs$lambda$0$0() {
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean RevealSwipe_UwEk8Gs$lambda$1$0() {
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean RevealSwipe_UwEk8Gs$lambda$2$0() {
        return true;
    }

    static final Unit RevealSwipe_UwEk8Gs$lambda$8(Modifier modifier, boolean z, Function0 function0, String str, Function0 function1, String str2, Function0 function2, String str3, Function0 function3, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, CornerBasedShape cornerBasedShape, Easing easing, float f, float f2, Set set, long j, Modifier modifier2, float f3, long j2, long j3, long j4, CoroutineScope coroutineScope, SwipeableState swipeableState, PartUkViewModel partUkViewModel, Function3 function4, Function3 function5, Function3 function6, Function3 function7, int i, int i2, int i3, int i4, int i5, int i6, Composer composer, int i7) {
        m10692RevealSwipeUwEk8Gs(modifier, z, function0, str, function1, str2, function2, str3, function3, z2, z3, z4, z5, z6, cornerBasedShape, easing, f, f2, set, j, modifier2, f3, j2, j3, j4, coroutineScope, swipeableState, partUkViewModel, function4, function5, function6, function7, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), RecomposeScopeImplKt.updateChangedFlags(i2), RecomposeScopeImplKt.updateChangedFlags(i3), RecomposeScopeImplKt.updateChangedFlags(i4), i5, i6);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean rememberRevealState$lambda$0$0(RevealValue it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return true;
    }

    private static final <T> T or(T t, T t2, Function1<? super T, Boolean> function1) {
        return function1.invoke(t).booleanValue() ? t2 : t;
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0143  */
    /* JADX WARN: Code duplicated, block: B:103:0x0146  */
    /* JADX WARN: Code duplicated, block: B:105:0x014a  */
    /* JADX WARN: Code duplicated, block: B:107:0x0154  */
    /* JADX WARN: Code duplicated, block: B:108:0x0157  */
    /* JADX WARN: Code duplicated, block: B:113:0x0164  */
    /* JADX WARN: Code duplicated, block: B:114:0x016d  */
    /* JADX WARN: Code duplicated, block: B:116:0x0171  */
    /* JADX WARN: Code duplicated, block: B:118:0x017b  */
    /* JADX WARN: Code duplicated, block: B:119:0x017e  */
    /* JADX WARN: Code duplicated, block: B:121:0x0183  */
    /* JADX WARN: Code duplicated, block: B:124:0x018d  */
    /* JADX WARN: Code duplicated, block: B:125:0x0192  */
    /* JADX WARN: Code duplicated, block: B:127:0x0196  */
    /* JADX WARN: Code duplicated, block: B:129:0x01a0  */
    /* JADX WARN: Code duplicated, block: B:130:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:132:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:135:0x01b4  */
    /* JADX WARN: Code duplicated, block: B:136:0x01b7  */
    /* JADX WARN: Code duplicated, block: B:138:0x01bd  */
    /* JADX WARN: Code duplicated, block: B:140:0x01c5  */
    /* JADX WARN: Code duplicated, block: B:141:0x01c8  */
    /* JADX WARN: Code duplicated, block: B:143:0x01cd  */
    /* JADX WARN: Code duplicated, block: B:147:0x01d7  */
    /* JADX WARN: Code duplicated, block: B:148:0x01dc  */
    /* JADX WARN: Code duplicated, block: B:150:0x01e2  */
    /* JADX WARN: Code duplicated, block: B:152:0x01ea  */
    /* JADX WARN: Code duplicated, block: B:153:0x01ed  */
    /* JADX WARN: Code duplicated, block: B:158:0x01f8  */
    /* JADX WARN: Code duplicated, block: B:160:0x01fc  */
    /* JADX WARN: Code duplicated, block: B:163:0x0207 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:166:0x020e  */
    /* JADX WARN: Code duplicated, block: B:169:0x0219  */
    /* JADX WARN: Code duplicated, block: B:170:0x021e  */
    /* JADX WARN: Code duplicated, block: B:172:0x0224  */
    /* JADX WARN: Code duplicated, block: B:174:0x022a  */
    /* JADX WARN: Code duplicated, block: B:175:0x022d  */
    /* JADX WARN: Code duplicated, block: B:179:0x0237  */
    /* JADX WARN: Code duplicated, block: B:180:0x023c  */
    /* JADX WARN: Code duplicated, block: B:182:0x0242  */
    /* JADX WARN: Code duplicated, block: B:184:0x0248  */
    /* JADX WARN: Code duplicated, block: B:185:0x024b  */
    /* JADX WARN: Code duplicated, block: B:189:0x0255  */
    /* JADX WARN: Code duplicated, block: B:190:0x025a  */
    /* JADX WARN: Code duplicated, block: B:192:0x0260  */
    /* JADX WARN: Code duplicated, block: B:194:0x0266  */
    /* JADX WARN: Code duplicated, block: B:195:0x0269  */
    /* JADX WARN: Code duplicated, block: B:199:0x0273  */
    /* JADX WARN: Code duplicated, block: B:200:0x0278  */
    /* JADX WARN: Code duplicated, block: B:202:0x027e  */
    /* JADX WARN: Code duplicated, block: B:204:0x0284  */
    /* JADX WARN: Code duplicated, block: B:205:0x0287  */
    /* JADX WARN: Code duplicated, block: B:209:0x0291  */
    /* JADX WARN: Code duplicated, block: B:211:0x0297  */
    /* JADX WARN: Code duplicated, block: B:214:0x02a0  */
    /* JADX WARN: Code duplicated, block: B:216:0x02a5  */
    /* JADX WARN: Code duplicated, block: B:219:0x02ab  */
    /* JADX WARN: Code duplicated, block: B:221:0x02b1  */
    /* JADX WARN: Code duplicated, block: B:224:0x02b9  */
    /* JADX WARN: Code duplicated, block: B:226:0x02bc  */
    /* JADX WARN: Code duplicated, block: B:229:0x02c5  */
    /* JADX WARN: Code duplicated, block: B:230:0x02ca  */
    /* JADX WARN: Code duplicated, block: B:232:0x02d0  */
    /* JADX WARN: Code duplicated, block: B:234:0x02d6  */
    /* JADX WARN: Code duplicated, block: B:235:0x02d9  */
    /* JADX WARN: Code duplicated, block: B:239:0x02e3  */
    /* JADX WARN: Code duplicated, block: B:240:0x02e7  */
    /* JADX WARN: Code duplicated, block: B:242:0x02ed  */
    /* JADX WARN: Code duplicated, block: B:244:0x02f5  */
    /* JADX WARN: Code duplicated, block: B:245:0x02f8  */
    /* JADX WARN: Code duplicated, block: B:247:0x02fd  */
    /* JADX WARN: Code duplicated, block: B:251:0x0306  */
    /* JADX WARN: Code duplicated, block: B:252:0x030b  */
    /* JADX WARN: Code duplicated, block: B:254:0x0313  */
    /* JADX WARN: Code duplicated, block: B:256:0x031b  */
    /* JADX WARN: Code duplicated, block: B:257:0x031e  */
    /* JADX WARN: Code duplicated, block: B:259:0x0323  */
    /* JADX WARN: Code duplicated, block: B:263:0x032c  */
    /* JADX WARN: Code duplicated, block: B:264:0x0333  */
    /* JADX WARN: Code duplicated, block: B:266:0x033b  */
    /* JADX WARN: Code duplicated, block: B:268:0x0343  */
    /* JADX WARN: Code duplicated, block: B:269:0x0346  */
    /* JADX WARN: Code duplicated, block: B:274:0x0353  */
    /* JADX WARN: Code duplicated, block: B:276:0x0359  */
    /* JADX WARN: Code duplicated, block: B:279:0x0362  */
    /* JADX WARN: Code duplicated, block: B:281:0x0367  */
    /* JADX WARN: Code duplicated, block: B:284:0x036d  */
    /* JADX WARN: Code duplicated, block: B:286:0x0371  */
    /* JADX WARN: Code duplicated, block: B:289:0x037c A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:292:0x0383  */
    /* JADX WARN: Code duplicated, block: B:295:0x038b  */
    /* JADX WARN: Code duplicated, block: B:296:0x0390  */
    /* JADX WARN: Code duplicated, block: B:298:0x0396  */
    /* JADX WARN: Code duplicated, block: B:300:0x039c  */
    /* JADX WARN: Code duplicated, block: B:301:0x039f  */
    /* JADX WARN: Code duplicated, block: B:305:0x03a9  */
    /* JADX WARN: Code duplicated, block: B:306:0x03ae  */
    /* JADX WARN: Code duplicated, block: B:308:0x03b4  */
    /* JADX WARN: Code duplicated, block: B:310:0x03ba  */
    /* JADX WARN: Code duplicated, block: B:311:0x03bd  */
    /* JADX WARN: Code duplicated, block: B:315:0x03c9  */
    /* JADX WARN: Code duplicated, block: B:316:0x03ce  */
    /* JADX WARN: Code duplicated, block: B:318:0x03d4  */
    /* JADX WARN: Code duplicated, block: B:320:0x03da  */
    /* JADX WARN: Code duplicated, block: B:321:0x03dd  */
    /* JADX WARN: Code duplicated, block: B:325:0x03e7  */
    /* JADX WARN: Code duplicated, block: B:326:0x03ec  */
    /* JADX WARN: Code duplicated, block: B:328:0x03f2  */
    /* JADX WARN: Code duplicated, block: B:330:0x03f8  */
    /* JADX WARN: Code duplicated, block: B:331:0x03fb  */
    /* JADX WARN: Code duplicated, block: B:333:0x0400  */
    /* JADX WARN: Code duplicated, block: B:336:0x0406  */
    /* JADX WARN: Code duplicated, block: B:338:0x040c  */
    /* JADX WARN: Code duplicated, block: B:339:0x040f  */
    /* JADX WARN: Code duplicated, block: B:343:0x041f  */
    /* JADX WARN: Code duplicated, block: B:351:0x043d  */
    /* JADX WARN: Code duplicated, block: B:354:0x0446  */
    /* JADX WARN: Code duplicated, block: B:356:0x045a  */
    /* JADX WARN: Code duplicated, block: B:375:0x04cd A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:376:0x04cf  */
    /* JADX WARN: Code duplicated, block: B:378:0x04d6  */
    /* JADX WARN: Code duplicated, block: B:37:0x0078  */
    /* JADX WARN: Code duplicated, block: B:380:0x04da  */
    /* JADX WARN: Code duplicated, block: B:382:0x04dd  */
    /* JADX WARN: Code duplicated, block: B:384:0x04e0  */
    /* JADX WARN: Code duplicated, block: B:386:0x04f2  */
    /* JADX WARN: Code duplicated, block: B:389:0x0502  */
    /* JADX WARN: Code duplicated, block: B:38:0x007b  */
    /* JADX WARN: Code duplicated, block: B:391:0x0505  */
    /* JADX WARN: Code duplicated, block: B:393:0x0517  */
    /* JADX WARN: Code duplicated, block: B:395:0x0525  */
    /* JADX WARN: Code duplicated, block: B:397:0x0529  */
    /* JADX WARN: Code duplicated, block: B:398:0x052b  */
    /* JADX WARN: Code duplicated, block: B:400:0x052f  */
    /* JADX WARN: Code duplicated, block: B:402:0x0541  */
    /* JADX WARN: Code duplicated, block: B:404:0x0550  */
    /* JADX WARN: Code duplicated, block: B:406:0x0554  */
    /* JADX WARN: Code duplicated, block: B:407:0x0557  */
    /* JADX WARN: Code duplicated, block: B:409:0x055b  */
    /* JADX WARN: Code duplicated, block: B:40:0x007f  */
    /* JADX WARN: Code duplicated, block: B:410:0x055e  */
    /* JADX WARN: Code duplicated, block: B:412:0x0562  */
    /* JADX WARN: Code duplicated, block: B:413:0x0565  */
    /* JADX WARN: Code duplicated, block: B:415:0x0569  */
    /* JADX WARN: Code duplicated, block: B:416:0x056c  */
    /* JADX WARN: Code duplicated, block: B:418:0x0570  */
    /* JADX WARN: Code duplicated, block: B:419:0x0573  */
    /* JADX WARN: Code duplicated, block: B:422:0x057b  */
    /* JADX WARN: Code duplicated, block: B:423:0x058f  */
    /* JADX WARN: Code duplicated, block: B:425:0x0595  */
    /* JADX WARN: Code duplicated, block: B:426:0x05ae  */
    /* JADX WARN: Code duplicated, block: B:428:0x05b6  */
    /* JADX WARN: Code duplicated, block: B:429:0x05bd  */
    /* JADX WARN: Code duplicated, block: B:42:0x0087  */
    /* JADX WARN: Code duplicated, block: B:431:0x05c1  */
    /* JADX WARN: Code duplicated, block: B:432:0x05c6  */
    /* JADX WARN: Code duplicated, block: B:434:0x05ca  */
    /* JADX WARN: Code duplicated, block: B:435:0x05da  */
    /* JADX WARN: Code duplicated, block: B:438:0x05e0  */
    /* JADX WARN: Code duplicated, block: B:439:0x0607  */
    /* JADX WARN: Code duplicated, block: B:43:0x008a  */
    /* JADX WARN: Code duplicated, block: B:442:0x0611  */
    /* JADX WARN: Code duplicated, block: B:443:0x0615  */
    /* JADX WARN: Code duplicated, block: B:445:0x0619  */
    /* JADX WARN: Code duplicated, block: B:446:0x061e  */
    /* JADX WARN: Code duplicated, block: B:448:0x0622  */
    /* JADX WARN: Code duplicated, block: B:449:0x0627  */
    /* JADX WARN: Code duplicated, block: B:451:0x062b  */
    /* JADX WARN: Code duplicated, block: B:452:0x0630  */
    /* JADX WARN: Code duplicated, block: B:454:0x0634  */
    /* JADX WARN: Code duplicated, block: B:455:0x063b  */
    /* JADX WARN: Code duplicated, block: B:458:0x0641  */
    /* JADX WARN: Code duplicated, block: B:460:0x065f  */
    /* JADX WARN: Code duplicated, block: B:462:0x0678  */
    /* JADX WARN: Code duplicated, block: B:465:0x0680  */
    /* JADX WARN: Code duplicated, block: B:466:0x0694  */
    /* JADX WARN: Code duplicated, block: B:468:0x069c  */
    /* JADX WARN: Code duplicated, block: B:469:0x069e  */
    /* JADX WARN: Code duplicated, block: B:471:0x06a2  */
    /* JADX WARN: Code duplicated, block: B:472:0x06a9  */
    /* JADX WARN: Code duplicated, block: B:474:0x06ad  */
    /* JADX WARN: Code duplicated, block: B:475:0x06b4  */
    /* JADX WARN: Code duplicated, block: B:477:0x06b8  */
    /* JADX WARN: Code duplicated, block: B:478:0x06ef  */
    /* JADX WARN: Code duplicated, block: B:481:0x072a  */
    /* JADX WARN: Code duplicated, block: B:482:0x0735  */
    /* JADX WARN: Code duplicated, block: B:485:0x074d  */
    /* JADX WARN: Code duplicated, block: B:489:0x0757  */
    /* JADX WARN: Code duplicated, block: B:48:0x0097  */
    /* JADX WARN: Code duplicated, block: B:491:0x075d A[PHI: r31
  0x075d: PHI (r31v7 int) = (r31v3 int), (r31v8 int) binds: [B:490:0x075b, B:488:0x0754] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:492:0x0760  */
    /* JADX WARN: Code duplicated, block: B:495:0x0768  */
    /* JADX WARN: Code duplicated, block: B:497:0x0770  */
    /* JADX WARN: Code duplicated, block: B:49:0x009a  */
    /* JADX WARN: Code duplicated, block: B:500:0x078b  */
    /* JADX WARN: Code duplicated, block: B:504:0x0795  */
    /* JADX WARN: Code duplicated, block: B:506:0x079b A[PHI: r55
  0x079b: PHI (r55v9 boolean) = (r55v2 boolean), (r55v10 boolean) binds: [B:505:0x0799, B:503:0x0792] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:507:0x079e  */
    /* JADX WARN: Code duplicated, block: B:510:0x07ac  */
    /* JADX WARN: Code duplicated, block: B:511:0x07af  */
    /* JADX WARN: Code duplicated, block: B:514:0x07b8  */
    /* JADX WARN: Code duplicated, block: B:516:0x07c0  */
    /* JADX WARN: Code duplicated, block: B:519:0x07dd  */
    /* JADX WARN: Code duplicated, block: B:51:0x009e  */
    /* JADX WARN: Code duplicated, block: B:523:0x07e7  */
    /* JADX WARN: Code duplicated, block: B:525:0x07ed A[PHI: r59
  0x07ed: PHI (r59v12 kotlinx.coroutines.CoroutineScope) = (r59v4 kotlinx.coroutines.CoroutineScope), (r59v13 kotlinx.coroutines.CoroutineScope) binds: [B:524:0x07eb, B:522:0x07e4] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:526:0x07f0  */
    /* JADX WARN: Code duplicated, block: B:529:0x07f8  */
    /* JADX WARN: Code duplicated, block: B:530:0x07fb  */
    /* JADX WARN: Code duplicated, block: B:533:0x0803  */
    /* JADX WARN: Code duplicated, block: B:537:0x0812  */
    /* JADX WARN: Code duplicated, block: B:53:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:540:0x0841  */
    /* JADX WARN: Code duplicated, block: B:542:0x0847  */
    /* JADX WARN: Code duplicated, block: B:548:0x085b  */
    /* JADX WARN: Code duplicated, block: B:549:0x085e  */
    /* JADX WARN: Code duplicated, block: B:54:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:552:0x0867  */
    /* JADX WARN: Code duplicated, block: B:554:0x086f  */
    /* JADX WARN: Code duplicated, block: B:557:0x08ce  */
    /* JADX WARN: Code duplicated, block: B:560:0x08da  */
    /* JADX WARN: Code duplicated, block: B:561:0x08de  */
    /* JADX WARN: Code duplicated, block: B:564:0x093c  */
    /* JADX WARN: Code duplicated, block: B:567:0x0996  */
    /* JADX WARN: Code duplicated, block: B:569:0x099e  */
    /* JADX WARN: Code duplicated, block: B:572:0x09d5  */
    /* JADX WARN: Code duplicated, block: B:574:0x09dd  */
    /* JADX WARN: Code duplicated, block: B:577:0x0a14  */
    /* JADX WARN: Code duplicated, block: B:579:0x0a1c  */
    /* JADX WARN: Code duplicated, block: B:582:0x0a53  */
    /* JADX WARN: Code duplicated, block: B:584:0x0a5b  */
    /* JADX WARN: Code duplicated, block: B:587:0x0ab3  */
    /* JADX WARN: Code duplicated, block: B:590:0x0abe  */
    /* JADX WARN: Code duplicated, block: B:594:0x0b0a  */
    /* JADX WARN: Code duplicated, block: B:596:0x0b12  */
    /* JADX WARN: Code duplicated, block: B:599:0x0b91  */
    /* JADX WARN: Code duplicated, block: B:59:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:603:0x0bb3  */
    /* JADX WARN: Code duplicated, block: B:605:0x0bb9  */
    /* JADX WARN: Code duplicated, block: B:609:0x0bde  */
    /* JADX WARN: Code duplicated, block: B:60:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:612:0x0cd5  */
    /* JADX WARN: Code duplicated, block: B:614:0x0d16  */
    /* JADX WARN: Code duplicated, block: B:617:0x0d58  */
    /* JADX WARN: Code duplicated, block: B:619:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:62:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:64:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:65:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:69:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:70:0x00db  */
    /* JADX WARN: Code duplicated, block: B:72:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:74:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:75:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:80:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:81:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:83:0x0100  */
    /* JADX WARN: Code duplicated, block: B:85:0x010a  */
    /* JADX WARN: Code duplicated, block: B:86:0x010d  */
    /* JADX WARN: Code duplicated, block: B:91:0x0120  */
    /* JADX WARN: Code duplicated, block: B:92:0x0125  */
    /* JADX WARN: Code duplicated, block: B:94:0x012b  */
    /* JADX WARN: Code duplicated, block: B:96:0x0133  */
    /* JADX WARN: Code duplicated, block: B:97:0x0136  */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:284:0x036d
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX INFO: renamed from: RevealSwipe-UwEk8Gs, reason: not valid java name */
    public static final void m10692RevealSwipeUwEk8Gs(androidx.compose.ui.Modifier r55, boolean r56, kotlin.jvm.functions.Function0<kotlin.Unit> r57, java.lang.String r58, kotlin.jvm.functions.Function0<java.lang.Boolean> r59, java.lang.String r60, kotlin.jvm.functions.Function0<java.lang.Boolean> r61, java.lang.String r62, kotlin.jvm.functions.Function0<java.lang.Boolean> r63, boolean r64, boolean r65, boolean r66, boolean r67, boolean r68, androidx.compose.foundation.shape.CornerBasedShape r69, androidx.compose.animation.core.Easing r70, float r71, float r72, java.util.Set<? extends com.cccis.cccone.app.ui.compose.component.RevealDirection> r73, long r74, androidx.compose.ui.Modifier r76, float r77, long r78, long r80, long r82, kotlinx.coroutines.CoroutineScope r84, androidx.compose.material.SwipeableState<com.cccis.cccone.app.ui.compose.component.RevealValue> r85, com.cccis.cccone.views.workFile.areas.jumpstart.partUK.viewmodels.PartUkViewModel r86, kotlin.jvm.functions.Function3<? super androidx.compose.foundation.layout.RowScope, ? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r87, kotlin.jvm.functions.Function3<? super androidx.compose.foundation.layout.RowScope, ? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r88, kotlin.jvm.functions.Function3<? super androidx.compose.foundation.layout.RowScope, ? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r89, final kotlin.jvm.functions.Function3<? super androidx.compose.ui.graphics.Shape, ? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r90, androidx.compose.runtime.Composer r91, final int r92, final int r93, final int r94, final int r95, final int r96, final int r97) {
        /*
            Method dump skipped, instruction units count: 3446
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.cccis.cccone.app.ui.compose.component.RevealSwipeKt.m10692RevealSwipeUwEk8Gs(androidx.compose.ui.Modifier, boolean, kotlin.jvm.functions.Function0, java.lang.String, kotlin.jvm.functions.Function0, java.lang.String, kotlin.jvm.functions.Function0, java.lang.String, kotlin.jvm.functions.Function0, boolean, boolean, boolean, boolean, boolean, androidx.compose.foundation.shape.CornerBasedShape, androidx.compose.animation.core.Easing, float, float, java.util.Set, long, androidx.compose.ui.Modifier, float, long, long, long, kotlinx.coroutines.CoroutineScope, androidx.compose.material.SwipeableState, com.cccis.cccone.views.workFile.areas.jumpstart.partUK.viewmodels.PartUkViewModel, kotlin.jvm.functions.Function3, kotlin.jvm.functions.Function3, kotlin.jvm.functions.Function3, kotlin.jvm.functions.Function3, androidx.compose.runtime.Composer, int, int, int, int, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RevealSwipe_UwEk8Gs$lambda$3$0(SwipeableState swipeableState, CoroutineScope coroutineScope) {
        if (swipeableState.getTargetValue() != RevealValue.Default) {
            BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new RevealSwipeKt$RevealSwipe$closeOnContentClickHandler$1$1$1(swipeableState, null), 3, null);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean RevealSwipe_UwEk8Gs$lambda$4$0(SwipeableState swipeableState, boolean z, CoroutineScope coroutineScope, Function0 function0) {
        if (swipeableState.getTargetValue() == RevealValue.FullyRevealedEnd && z) {
            BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new RevealSwipeKt$RevealSwipe$backgroundStartOneClick$1$1$1(swipeableState, null), 3, null);
        }
        return ((Boolean) function0.invoke()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RevealSwipe_UwEk8Gs$lambda$5$0(Function0 function0, SwipeableState swipeableState, boolean z, CoroutineScope coroutineScope, PartUkViewModel partUkViewModel) {
        function0.invoke();
        if (swipeableState.getTargetValue() == RevealValue.FullyRevealedEnd && z) {
            BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new RevealSwipeKt$RevealSwipe$backgroundStartTwoClick$1$1$1(partUkViewModel, swipeableState, null), 3, null);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean RevealSwipe_UwEk8Gs$lambda$6$0(SwipeableState swipeableState, boolean z, CoroutineScope coroutineScope, Function0 function0) {
        if (swipeableState.getTargetValue() == RevealValue.FullyRevealedStart && z) {
            BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new RevealSwipeKt$RevealSwipe$backgroundEndClick$1$1$1(swipeableState, null), 3, null);
        }
        return ((Boolean) function0.invoke()).booleanValue();
    }

    private static final long RevealSwipe_UwEk8Gs$lambda$7$1(MutableState<Size> mutableState) {
        return mutableState.getValue().m6399unboximpl();
    }

    private static final void RevealSwipe_UwEk8Gs$lambda$7$2(MutableState<Size> mutableState, long j) {
        mutableState.setValue(Size.m6382boximpl(j));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean RevealSwipe_UwEk8Gs$lambda$7$7$0(Set set, float f) {
        return !set.contains(RevealDirection.EndToStart);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean RevealSwipe_UwEk8Gs$lambda$7$8$0(Set set, float f) {
        return !set.contains(RevealDirection.StartToEnd);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RevealSwipe_UwEk8Gs$lambda$7$10(float f, Set set, long j, final Function0 function0, Function3 function3, final Function0 function1, Function3 function4, long j2, final Function0 function2, Function3 function5, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C231@9079L2598:RevealSwipe.kt#odpykx");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-250176603, i, -1, "com.cccis.cccone.app.ui.compose.component.RevealSwipe.<anonymous>.<anonymous> (RevealSwipe.kt:231)");
            }
            Modifier modifierAlpha = AlphaKt.alpha(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), f);
            Arrangement.Horizontal end = Arrangement.INSTANCE.getEnd();
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart(composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(end, centerVertically, composer, 54);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer, modifierAlpha);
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
            Updater.m5697setimpl(composerM5689constructorimpl, measurePolicyRowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5697setimpl(composerM5689constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m5693initimpl(composerM5689constructorimpl, Integer.valueOf(iHashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m5695reconcileimpl(composerM5689constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m5697setimpl(composerM5689constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, 803123111, "C243@9644L81,238@9332L586,250@9935L533,268@10797L81,263@10485L586,280@11401L76,275@11088L575:RevealSwipe.kt#odpykx");
            Modifier modifierM1455backgroundbw27NRU$default = BackgroundKt.m1455backgroundbw27NRU$default(SizeKt.fillMaxHeight$default(SizeKt.m2095width3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(100.0f)), 0.0f, 1, null), set.contains(RevealDirection.StartToEnd) ? j : Color.INSTANCE.m6622getTransparent0d7_KjU(), null, 2, null);
            ComposerKt.sourceInformationMarkerStart(composer, -1082463726, "CC(remember):RevealSwipe.kt#9igjgp");
            boolean zChanged = composer.changed(function0);
            Object objRememberedValue = composer.rememberedValue();
            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.cccis.cccone.app.ui.compose.component.RevealSwipeKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return RevealSwipeKt.RevealSwipe_UwEk8Gs$lambda$7$10$0$0$0(function0);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            Modifier modifierM1490clickableoSLSa3U$default = ClickableKt.m1490clickableoSLSa3U$default(modifierM1455backgroundbw27NRU$default, false, null, null, null, (Function0) objRememberedValue, 15, null);
            Arrangement.Horizontal start = Arrangement.INSTANCE.getStart();
            Alignment.Vertical centerVertically2 = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart(composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy2 = RowKt.rowMeasurePolicy(start, centerVertically2, composer, 54);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap2 = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composer, modifierM1490clickableoSLSa3U$default);
            Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer.startReusableNode();
            if (composer.getInserting()) {
                composer.createNode(constructor2);
            } else {
                composer.useNode();
            }
            Composer composerM5689constructorimpl2 = Updater.m5689constructorimpl(composer);
            Updater.m5697setimpl(composerM5689constructorimpl2, measurePolicyRowMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5697setimpl(composerM5689constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m5693initimpl(composerM5689constructorimpl2, Integer.valueOf(iHashCode2), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m5695reconcileimpl(composerM5689constructorimpl2, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m5697setimpl(composerM5689constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            function3.invoke(RowScopeInstance.INSTANCE, composer, 6);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            Arrangement.HorizontalOrVertical center = Arrangement.INSTANCE.getCenter();
            ComposerKt.sourceInformationMarkerStart(composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Modifier.Companion companion = Modifier.INSTANCE;
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(center, Alignment.INSTANCE.getStart(), composer, 6);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap3 = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composer, companion);
            Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer.startReusableNode();
            if (composer.getInserting()) {
                composer.createNode(constructor3);
            } else {
                composer.useNode();
            }
            Composer composerM5689constructorimpl3 = Updater.m5689constructorimpl(composer);
            Updater.m5697setimpl(composerM5689constructorimpl3, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5697setimpl(composerM5689constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m5693initimpl(composerM5689constructorimpl3, Integer.valueOf(iHashCode3), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m5695reconcileimpl(composerM5689constructorimpl3, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m5697setimpl(composerM5689constructorimpl3, modifierMaterializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, -1783644388, "C251@10006L119,254@10146L164,259@10331L119:RevealSwipe.kt#odpykx");
            SpacerKt.Spacer(SizeKt.m2092sizeVpY3zN4(BackgroundKt.m1455backgroundbw27NRU$default(Modifier.INSTANCE, ColorKt.getPrimaryBlue(), null, 2, null), Dp.m9424constructorimpl(1.0f), Dp.m9424constructorimpl(10.0f)), composer, 6);
            BoxKt.Box(BackgroundKt.m1455backgroundbw27NRU$default(SizeKt.m2092sizeVpY3zN4(Modifier.INSTANCE, Dp.m9424constructorimpl(1.0f), Dp.m9424constructorimpl(30.0f)), Color.INSTANCE.m6624getWhite0d7_KjU(), null, 2, null), composer, 6);
            SpacerKt.Spacer(SizeKt.m2092sizeVpY3zN4(BackgroundKt.m1455backgroundbw27NRU$default(Modifier.INSTANCE, ColorKt.getPrimaryBlue(), null, 2, null), Dp.m9424constructorimpl(1.0f), Dp.m9424constructorimpl(10.0f)), composer, 6);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            Modifier modifierM1455backgroundbw27NRU$default2 = BackgroundKt.m1455backgroundbw27NRU$default(SizeKt.fillMaxHeight$default(SizeKt.m2095width3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(100.0f)), 0.0f, 1, null), set.contains(RevealDirection.StartToEnd) ? j : Color.INSTANCE.m6622getTransparent0d7_KjU(), null, 2, null);
            ComposerKt.sourceInformationMarkerStart(composer, -1082426830, "CC(remember):RevealSwipe.kt#9igjgp");
            boolean zChanged2 = composer.changed(function1);
            Object objRememberedValue2 = composer.rememberedValue();
            if (zChanged2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function0() { // from class: com.cccis.cccone.app.ui.compose.component.RevealSwipeKt$$ExternalSyntheticLambda11
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return RevealSwipeKt.RevealSwipe_UwEk8Gs$lambda$7$10$0$2$0(function1);
                    }
                };
                composer.updateRememberedValue(objRememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            Modifier modifierM1490clickableoSLSa3U$default2 = ClickableKt.m1490clickableoSLSa3U$default(modifierM1455backgroundbw27NRU$default2, false, null, null, null, (Function0) objRememberedValue2, 15, null);
            Arrangement.Horizontal start2 = Arrangement.INSTANCE.getStart();
            Alignment.Vertical centerVertically3 = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart(composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy3 = RowKt.rowMeasurePolicy(start2, centerVertically3, composer, 54);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap4 = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier4 = ComposedModifierKt.materializeModifier(composer, modifierM1490clickableoSLSa3U$default2);
            Function0<ComposeUiNode> constructor4 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer.startReusableNode();
            if (composer.getInserting()) {
                composer.createNode(constructor4);
            } else {
                composer.useNode();
            }
            Composer composerM5689constructorimpl4 = Updater.m5689constructorimpl(composer);
            Updater.m5697setimpl(composerM5689constructorimpl4, measurePolicyRowMeasurePolicy3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5697setimpl(composerM5689constructorimpl4, currentCompositionLocalMap4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m5693initimpl(composerM5689constructorimpl4, Integer.valueOf(iHashCode4), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m5695reconcileimpl(composerM5689constructorimpl4, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m5697setimpl(composerM5689constructorimpl4, modifierMaterializeModifier4, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            function4.invoke(RowScopeInstance.INSTANCE, composer, 6);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            Modifier modifierM1455backgroundbw27NRU$default3 = BackgroundKt.m1455backgroundbw27NRU$default(SizeKt.fillMaxHeight$default(SizeKt.fillMaxWidth(Modifier.INSTANCE, 1.0f), 0.0f, 1, null), set.contains(RevealDirection.EndToStart) ? j2 : Color.INSTANCE.m6622getTransparent0d7_KjU(), null, 2, null);
            ComposerKt.sourceInformationMarkerStart(composer, -1082407507, "CC(remember):RevealSwipe.kt#9igjgp");
            boolean zChanged3 = composer.changed(function2);
            Object objRememberedValue3 = composer.rememberedValue();
            if (zChanged3 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue3 = new Function0() { // from class: com.cccis.cccone.app.ui.compose.component.RevealSwipeKt$$ExternalSyntheticLambda15
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return RevealSwipeKt.RevealSwipe_UwEk8Gs$lambda$7$10$0$3$0(function2);
                    }
                };
                composer.updateRememberedValue(objRememberedValue3);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            Modifier modifierM1490clickableoSLSa3U$default3 = ClickableKt.m1490clickableoSLSa3U$default(modifierM1455backgroundbw27NRU$default3, false, null, null, null, (Function0) objRememberedValue3, 15, null);
            Arrangement.Horizontal end2 = Arrangement.INSTANCE.getEnd();
            Alignment.Vertical centerVertically4 = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart(composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy4 = RowKt.rowMeasurePolicy(end2, centerVertically4, composer, 54);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode5 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap5 = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier5 = ComposedModifierKt.materializeModifier(composer, modifierM1490clickableoSLSa3U$default3);
            Function0<ComposeUiNode> constructor5 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer.startReusableNode();
            if (composer.getInserting()) {
                composer.createNode(constructor5);
            } else {
                composer.useNode();
            }
            Composer composerM5689constructorimpl5 = Updater.m5689constructorimpl(composer);
            Updater.m5697setimpl(composerM5689constructorimpl5, measurePolicyRowMeasurePolicy4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5697setimpl(composerM5689constructorimpl5, currentCompositionLocalMap5, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m5693initimpl(composerM5689constructorimpl5, Integer.valueOf(iHashCode5), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m5695reconcileimpl(composerM5689constructorimpl5, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m5697setimpl(composerM5689constructorimpl5, modifierMaterializeModifier5, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            function5.invoke(RowScopeInstance.INSTANCE, composer, 6);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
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
    public static final Unit RevealSwipe_UwEk8Gs$lambda$7$10$0$0$0(Function0 function0) {
        function0.invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RevealSwipe_UwEk8Gs$lambda$7$10$0$2$0(Function0 function0) {
        function0.invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RevealSwipe_UwEk8Gs$lambda$7$10$0$3$0(Function0 function0) {
        function0.invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RevealSwipe_UwEk8Gs$lambda$7$11(Modifier modifier, boolean z, final SwipeableState swipeableState, float f, float f2, Set set, final String str, final Function0 function0, final String str2, final Function0 function1, final String str3, final Function0 function2, final Function0 function3, boolean z2, final Function0 function4, BoxScope boxScope, Function3 function5, CornerBasedShape cornerBasedShape, final MutableState mutableState, Composer composer, int i) {
        Modifier.Companion companionSemantics$default;
        Modifier.Companion companionM1486clickableO2vRcR0$default;
        ComposerKt.sourceInformation(composer, "C293@11800L4276,377@16322L113,377@16264L171:RevealSwipe.kt#odpykx");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(500431976, i, -1, "com.cccis.cccone.app.ui.compose.component.RevealSwipe.<anonymous>.<anonymous> (RevealSwipe.kt:293)");
            }
            Indication indication = null;
            if (z) {
                composer.startReplaceGroup(-121183536);
                ComposerKt.sourceInformation(composer, "297@11954L215,309@12522L1438");
                Modifier.Companion companion = Modifier.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composer, -121202625, "CC(remember):RevealSwipe.kt#9igjgp");
                boolean zChanged = composer.changed(swipeableState);
                Object objRememberedValue = composer.rememberedValue();
                if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function1() { // from class: com.cccis.cccone.app.ui.compose.component.RevealSwipeKt$$ExternalSyntheticLambda10
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return RevealSwipeKt.RevealSwipe_UwEk8Gs$lambda$7$11$0$0(swipeableState, (Density) obj);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composer);
                Modifier modifierM10693revealSwipeableTDGSqEk = m10693revealSwipeableTDGSqEk(OffsetKt.offset(companion, (Function1) objRememberedValue), f, f2, set, swipeableState);
                ComposerKt.sourceInformationMarkerStart(composer, -121183226, "CC(remember):RevealSwipe.kt#9igjgp");
                boolean zChanged2 = composer.changed(str) | composer.changed(function0) | composer.changed(str2) | composer.changed(function1) | composer.changed(str3) | composer.changed(function2);
                Object objRememberedValue2 = composer.rememberedValue();
                if (zChanged2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue2 = new Function1() { // from class: com.cccis.cccone.app.ui.compose.component.RevealSwipeKt$$ExternalSyntheticLambda12
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return RevealSwipeKt.RevealSwipe_UwEk8Gs$lambda$7$11$1$0(str, str2, str3, function0, function1, function2, (SemanticsPropertyReceiver) obj);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue2);
                }
                ComposerKt.sourceInformationMarkerEnd(composer);
                companionSemantics$default = SemanticsModifierKt.semantics$default(modifierM10693revealSwipeableTDGSqEk, false, (Function1) objRememberedValue2, 1, null);
                composer.endReplaceGroup();
            } else {
                composer.startReplaceGroup(-121137680);
                composer.endReplaceGroup();
                companionSemantics$default = Modifier.INSTANCE;
            }
            Modifier modifierThen = modifier.then(companionSemantics$default);
            if (function3 != null && !z2) {
                composer.startReplaceGroup(539836920);
                composer.endReplaceGroup();
                companionM1486clickableO2vRcR0$default = ClickableKt.m1490clickableoSLSa3U$default(Modifier.INSTANCE, false, null, null, null, function3, 15, null);
            } else if (function3 == null && z2) {
                composer.startReplaceGroup(540232573);
                ComposerKt.sourceInformation(composer, "349@14704L39");
                Modifier.Companion companion2 = Modifier.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composer, -121114801, "CC(remember):RevealSwipe.kt#9igjgp");
                Object objRememberedValue3 = composer.rememberedValue();
                if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue3 = InteractionSourceKt.MutableInteractionSource();
                    composer.updateRememberedValue(objRememberedValue3);
                }
                ComposerKt.sourceInformationMarkerEnd(composer);
                companionM1486clickableO2vRcR0$default = ClickableKt.m1486clickableO2vRcR0$default(companion2, (MutableInteractionSource) objRememberedValue3, null, false, null, null, function4, 28, null);
                composer.endReplaceGroup();
            } else if (function3 == null || !z2) {
                composer.startReplaceGroup(-121074096);
                composer.endReplaceGroup();
                companionM1486clickableO2vRcR0$default = Modifier.INSTANCE;
            } else {
                composer.startReplaceGroup(540812831);
                ComposerKt.sourceInformation(composer, "368@15876L39,357@15171L460");
                Modifier.Companion companion3 = Modifier.INSTANCE;
                if (swipeableState.getTargetValue() != RevealValue.Default) {
                    composer.startReplaceGroup(541483701);
                } else {
                    composer.startReplaceGroup(-121079281);
                    ComposerKt.sourceInformation(composer, "367@15815L7");
                    ProvidableCompositionLocal<Indication> localIndication = IndicationKt.getLocalIndication();
                    ComposerKt.sourceInformationMarkerStart(composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                    Object objConsume = composer.consume(localIndication);
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    indication = (Indication) objConsume;
                }
                composer.endReplaceGroup();
                ComposerKt.sourceInformationMarkerStart(composer, -121077297, "CC(remember):RevealSwipe.kt#9igjgp");
                Object objRememberedValue4 = composer.rememberedValue();
                if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue4 = InteractionSourceKt.MutableInteractionSource();
                    composer.updateRememberedValue(objRememberedValue4);
                }
                MutableInteractionSource mutableInteractionSource = (MutableInteractionSource) objRememberedValue4;
                ComposerKt.sourceInformationMarkerEnd(composer);
                Modifier.Companion companion4 = companion3;
                ComposerKt.sourceInformationMarkerStart(composer, -121099436, "CC(remember):RevealSwipe.kt#9igjgp");
                boolean zChanged3 = composer.changed(swipeableState) | composer.changed(function4) | composer.changed(function3);
                Object objRememberedValue5 = composer.rememberedValue();
                if (zChanged3 || objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue5 = new Function0() { // from class: com.cccis.cccone.app.ui.compose.component.RevealSwipeKt$$ExternalSyntheticLambda13
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return RevealSwipeKt.RevealSwipe_UwEk8Gs$lambda$7$11$4$0(swipeableState, function4, function3);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue5);
                }
                ComposerKt.sourceInformationMarkerEnd(composer);
                companionM1486clickableO2vRcR0$default = ClickableKt.m1486clickableO2vRcR0$default(companion4, mutableInteractionSource, indication, false, null, null, (Function0) objRememberedValue5, 28, null);
                composer.endReplaceGroup();
            }
            Modifier modifierThen2 = modifierThen.then(companionM1486clickableO2vRcR0$default);
            ComposerKt.sourceInformationMarkerStart(composer, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer, modifierThen2);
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
            ComposerKt.sourceInformationMarkerStart(composer, 1768074891, "C373@16040L22:RevealSwipe.kt#odpykx");
            function5.invoke(cornerBasedShape, composer, 0);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            BoxWithConstraintsKt.BoxWithConstraints(boxScope.matchParentSize(Modifier.INSTANCE), null, false, ComposableLambdaKt.rememberComposableLambda(1623941714, true, new Function3() { // from class: com.cccis.cccone.app.ui.compose.component.RevealSwipeKt$$ExternalSyntheticLambda14
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return RevealSwipeKt.RevealSwipe_UwEk8Gs$lambda$7$11$6(mutableState, (BoxWithConstraintsScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composer, 54), composer, 3072, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final IntOffset RevealSwipe_UwEk8Gs$lambda$7$11$0$0(SwipeableState swipeableState, Density offset) {
        Intrinsics.checkNotNullParameter(offset, "$this$offset");
        return IntOffset.m9543boximpl(IntOffset.m9546constructorimpl(((long) MathKt.roundToInt(swipeableState.getOffset().getValue().floatValue())) << 32));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RevealSwipe_UwEk8Gs$lambda$7$11$1$0(String str, String str2, String str3, Function0 function0, Function0 function1, Function0 function2, SemanticsPropertyReceiver semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        List listCreateListBuilder = CollectionsKt.createListBuilder();
        if (str != null) {
            listCreateListBuilder.add(new CustomAccessibilityAction(str, function0));
        }
        if (str2 != null) {
            listCreateListBuilder.add(new CustomAccessibilityAction(str2, function1));
        }
        if (str3 != null) {
            listCreateListBuilder.add(new CustomAccessibilityAction(str3, function2));
        }
        SemanticsPropertiesKt.setCustomActions(semantics, CollectionsKt.build(listCreateListBuilder));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RevealSwipe_UwEk8Gs$lambda$7$11$4$0(SwipeableState swipeableState, Function0 function0, Function0 function1) {
        if (swipeableState.getTargetValue() != RevealValue.Default) {
            function0.invoke();
        } else {
            function1.invoke();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RevealSwipe_UwEk8Gs$lambda$7$11$6(MutableState mutableState, BoxWithConstraintsScope BoxWithConstraints, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(BoxWithConstraints, "$this$BoxWithConstraints");
        ComposerKt.sourceInformation(composer, "C:RevealSwipe.kt#odpykx");
        if ((i & 6) == 0) {
            i |= composer.changed(BoxWithConstraints) ? 4 : 2;
        }
        if (!composer.shouldExecute((i & 19) != 18, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1623941714, i, -1, "com.cccis.cccone.app.ui.compose.component.RevealSwipe.<anonymous>.<anonymous>.<anonymous> (RevealSwipe.kt:378)");
            }
            RevealSwipe_UwEk8Gs$lambda$7$2(mutableState, Size.m6385constructorimpl((((long) Float.floatToRawIntBits(Constraints.m9377getMaxWidthimpl(BoxWithConstraints.mo1938getConstraintsmsEJaDk()))) << 32) | (((long) Float.floatToRawIntBits(Constraints.m9376getMaxHeightimpl(BoxWithConstraints.mo1938getConstraintsmsEJaDk()))) & 4294967295L)));
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: revealSwipeable-TDGSqEk, reason: not valid java name */
    private static final Modifier m10693revealSwipeableTDGSqEk(Modifier modifier, final float f, final float f2, final Set<? extends RevealDirection> set, final SwipeableState<RevealValue> swipeableState) {
        return ComposedModifierKt.composed$default(modifier, null, new Function3() { // from class: com.cccis.cccone.app.ui.compose.component.RevealSwipeKt$$ExternalSyntheticLambda9
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return RevealSwipeKt.revealSwipeable_TDGSqEk$lambda$0(set, f, swipeableState, f2, (Modifier) obj, (Composer) obj2, ((Integer) obj3).intValue());
            }
        }, 1, null);
    }

    static final Modifier revealSwipeable_TDGSqEk$lambda$0(Set set, float f, SwipeableState swipeableState, float f2, Modifier composed, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(composed, "$this$composed");
        composer.startReplaceGroup(1900049048);
        ComposerKt.sourceInformation(composer, "C393@16766L7,395@16844L7,402@17172L75:RevealSwipe.kt#odpykx");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1900049048, i, -1, "com.cccis.cccone.app.ui.compose.component.revealSwipeable.<anonymous> (RevealSwipe.kt:393)");
        }
        ProvidableCompositionLocal<Density> localDensity = CompositionLocalsKt.getLocalDensity();
        ComposerKt.sourceInformationMarkerStart(composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
        Object objConsume = composer.consume(localDensity);
        ComposerKt.sourceInformationMarkerEnd(composer);
        float fMo1631toPx0680j_4 = ((Density) objConsume).mo1631toPx0680j_4(f2);
        ProvidableCompositionLocal<LayoutDirection> localLayoutDirection = CompositionLocalsKt.getLocalLayoutDirection();
        ComposerKt.sourceInformationMarkerStart(composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
        Object objConsume2 = composer.consume(localLayoutDirection);
        ComposerKt.sourceInformationMarkerEnd(composer);
        boolean z = objConsume2 == LayoutDirection.Rtl;
        Map mapMutableMapOf = MapsKt.mutableMapOf(TuplesKt.to(Float.valueOf(0.0f), RevealValue.Default));
        if (set.contains(RevealDirection.StartToEnd)) {
            Pair pair = TuplesKt.to(Float.valueOf(f), RevealValue.FullyRevealedEnd);
            mapMutableMapOf.put(pair.getFirst(), pair.getSecond());
        }
        if (set.contains(RevealDirection.EndToStart)) {
            Pair pair2 = TuplesKt.to(Float.valueOf((-f) / 2.0f), RevealValue.FullyRevealedStart);
            mapMutableMapOf.put(pair2.getFirst(), pair2.getSecond());
        }
        ComposerKt.sourceInformationMarkerStart(composer, 586049091, "CC(remember):RevealSwipe.kt#9igjgp");
        Object objRememberedValue = composer.rememberedValue();
        if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
            objRememberedValue = new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.RevealSwipeKt$$ExternalSyntheticLambda8
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return RevealSwipeKt.revealSwipeable_TDGSqEk$lambda$0$1$0((RevealValue) obj, (RevealValue) obj2);
                }
            };
            composer.updateRememberedValue(objRememberedValue);
        }
        Function2 function2 = (Function2) objRememberedValue;
        ComposerKt.sourceInformationMarkerEnd(composer);
        Modifier modifierM3189swipeablepPrIpRY = SwipeableKt.m3189swipeablepPrIpRY(Modifier.INSTANCE, swipeableState, mapMutableMapOf, Orientation.Horizontal, (288 & 8) != 0 ? true : true, (288 & 16) != 0 ? false : z, (288 & 32) != 0 ? null : null, (288 & 64) != 0 ? 
        /*  JADX ERROR: Method code generation error
            jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x00fe: INVOKE (r0v3 'modifierM3189swipeablepPrIpRY' androidx.compose.ui.Modifier) = 
              (wrap androidx.compose.ui.Modifier$Companion:0x00e8: SGET  A[WRAPPED] (LINE:412) androidx.compose.ui.Modifier.Companion androidx.compose.ui.Modifier$Companion)
              (r21v0 'swipeableState' androidx.compose.material.SwipeableState)
              (r9v0 'mapMutableMapOf' java.util.Map)
              (wrap androidx.compose.foundation.gestures.Orientation:0x00ea: SGET  A[WRAPPED] (LINE:416) androidx.compose.foundation.gestures.Orientation.Horizontal androidx.compose.foundation.gestures.Orientation)
              (wrap boolean:?: TERNARY null = ((wrap int:0x0002: ARITH (288 int) & (8 int) A[WRAPPED]) != (0 int)) ? true : true)
              (wrap boolean:?: TERNARY null = ((wrap int:0x000b: ARITH (288 int) & (16 int) A[WRAPPED]) != (0 int)) ? false : (r12v1 'z' boolean))
              (wrap androidx.compose.foundation.interaction.MutableInteractionSource:?: TERNARY null = ((wrap int:0x0014: ARITH (288 int) & (32 int) A[WRAPPED]) != (0 int)) ? (null androidx.compose.foundation.interaction.MutableInteractionSource) : (null androidx.compose.foundation.interaction.MutableInteractionSource))
              (wrap kotlin.jvm.functions.Function2:?: TERNARY null = ((wrap int:0x001d: ARITH (288 int) & (64 int) A[WRAPPED]) != (0 int)) ? (wrap ??:0x0026: CONSTRUCTOR  A[MD:():void (m), WRAPPED] (LINE:567) call: androidx.compose.material.SwipeableKt$$ExternalSyntheticLambda5.<init>():void type: CONSTRUCTOR) : (r14v1 'function2' kotlin.jvm.functions.Function2))
              (wrap androidx.compose.material.ResistanceConfig:?: TERNARY null = ((wrap int:0x002a: ARITH (288 int) & (128 int) A[WRAPPED]) != (0 int)) ? (wrap ??:0x003c: INVOKE 
              (wrap androidx.compose.material.SwipeableDefaults:0x002e: SGET  A[WRAPPED] (LINE:568) androidx.compose.material.SwipeableDefaults.INSTANCE androidx.compose.material.SwipeableDefaults)
              (wrap java.util.Set:0x0030: INVOKE (r9v0 'mapMutableMapOf' java.util.Map) INTERFACE call: java.util.Map.keySet():java.util.Set A[MD:():java.util.Set<K> (c), WRAPPED])
              (0.0f float)
              (0.0f float)
              (6 int)
              (null java.lang.Object)
             STATIC call: androidx.compose.material.SwipeableDefaults.resistanceConfig$default(androidx.compose.material.SwipeableDefaults, java.util.Set, float, float, int, java.lang.Object):androidx.compose.material.ResistanceConfig A[MD:(androidx.compose.material.SwipeableDefaults, java.util.Set, float, float, int, java.lang.Object):androidx.compose.material.ResistanceConfig (m), WRAPPED] (LINE:568)) : (wrap androidx.compose.material.ResistanceConfig:0x00ee: CONSTRUCTOR 
              (r2v6 'fMo1631toPx0680j_4' float)
              (wrap float:?: TERNARY null = ((wrap boolean:0x00d1: INVOKE 
              (r19v0 'set' java.util.Set)
              (wrap com.cccis.cccone.app.ui.compose.component.RevealDirection:0x00cf: SGET  A[WRAPPED] (LINE:408) com.cccis.cccone.app.ui.compose.component.RevealDirection.EndToStart com.cccis.cccone.app.ui.compose.component.RevealDirection)
             INTERFACE call: java.util.Set.contains(java.lang.Object):boolean A[MD:(java.lang.Object):boolean (c), WRAPPED] (LINE:408)) != false) ? (10.0f float) : (20.0f float))
              (wrap float:?: TERNARY null = ((wrap boolean:0x00e0: INVOKE 
              (r19v0 'set' java.util.Set)
              (wrap com.cccis.cccone.app.ui.compose.component.RevealDirection:0x00de: SGET  A[WRAPPED] (LINE:410) com.cccis.cccone.app.ui.compose.component.RevealDirection.StartToEnd com.cccis.cccone.app.ui.compose.component.RevealDirection)
             INTERFACE call: java.util.Set.contains(java.lang.Object):boolean A[MD:(java.lang.Object):boolean (c), WRAPPED] (LINE:410)) == true) ? (10.0f float) : (20.0f float))
             A[MD:(float, float, float):void (m), WRAPPED] (LINE:419) call: androidx.compose.material.ResistanceConfig.<init>(float, float, float):void type: CONSTRUCTOR))
              (wrap float:?: TERNARY null = ((wrap int:0x0040: ARITH (288 int) & (256 int) A[WRAPPED]) != (0 int)) ? (wrap ??:0x004a: INVOKE 
              (wrap androidx.compose.material.SwipeableDefaults:0x0044: SGET  A[WRAPPED] (LINE:569) androidx.compose.material.SwipeableDefaults.INSTANCE androidx.compose.material.SwipeableDefaults)
             VIRTUAL call: androidx.compose.material.SwipeableDefaults.getVelocityThreshold-D9Ej5fM():float A[MD:():float (m), WRAPPED] (LINE:569)) : (0.0f float))
             STATIC call: androidx.compose.material.SwipeableKt.swipeable-pPrIpRY(androidx.compose.ui.Modifier, androidx.compose.material.SwipeableState, java.util.Map, androidx.compose.foundation.gestures.Orientation, boolean, boolean, androidx.compose.foundation.interaction.MutableInteractionSource, kotlin.jvm.functions.Function2, androidx.compose.material.ResistanceConfig, float):androidx.compose.ui.Modifier A[DECLARE_VAR, MD:<T>:(androidx.compose.ui.Modifier, androidx.compose.material.SwipeableState<T>, java.util.Map<java.lang.Float, ? extends T>, androidx.compose.foundation.gestures.Orientation, boolean, boolean, androidx.compose.foundation.interaction.MutableInteractionSource, kotlin.jvm.functions.Function2<? super T, ? super T, ? extends androidx.compose.material.ThresholdConfig>, androidx.compose.material.ResistanceConfig, float):androidx.compose.ui.Modifier (m)] (LINE:560) in method: com.cccis.cccone.app.ui.compose.component.RevealSwipeKt.revealSwipeable_TDGSqEk$lambda$0(java.util.Set, float, androidx.compose.material.SwipeableState, float, androidx.compose.ui.Modifier, androidx.compose.runtime.Composer, int):androidx.compose.ui.Modifier, file: classes6.dex
            	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:310)
            	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:273)
            	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:94)
            	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
            	at jadx.core.dex.regions.Region.generate(Region.java:35)
            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
            	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:291)
            	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:270)
            	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:420)
            	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
            	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:299)
            	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:184)
            	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
            	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
            	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:261)
            Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Expected class to be processed at this point, class: androidx.compose.material.SwipeableKt$$ExternalSyntheticLambda5, state: NOT_LOADED
            	at jadx.core.dex.nodes.ClassNode.ensureProcessed(ClassNode.java:306)
            	at jadx.core.codegen.InsnGen.inlineAnonymousConstructor(InsnGen.java:807)
            	at jadx.core.codegen.InsnGen.makeConstructor(InsnGen.java:730)
            	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:418)
            	at jadx.core.codegen.InsnGen.addWrappedArg(InsnGen.java:145)
            	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:121)
            	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:108)
            	at jadx.core.codegen.InsnGen.makeTernary(InsnGen.java:1187)
            	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:536)
            	at jadx.core.codegen.InsnGen.addWrappedArg(InsnGen.java:145)
            	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:121)
            	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:108)
            	at jadx.core.codegen.InsnGen.generateMethodArguments(InsnGen.java:1143)
            	at jadx.core.codegen.InsnGen.makeInvoke(InsnGen.java:910)
            	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:422)
            	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:303)
            	... 15 more
            */
        /*
            Method dump skipped, instruction units count: 271
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.cccis.cccone.app.ui.compose.component.RevealSwipeKt.revealSwipeable_TDGSqEk$lambda$0(java.util.Set, float, androidx.compose.material.SwipeableState, float, androidx.compose.ui.Modifier, androidx.compose.runtime.Composer, int):androidx.compose.ui.Modifier");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final FractionalThreshold revealSwipeable_TDGSqEk$lambda$0$1$0(RevealValue revealValue, RevealValue revealValue2) {
        Intrinsics.checkNotNullParameter(revealValue, "<unused var>");
        Intrinsics.checkNotNullParameter(revealValue2, "<unused var>");
        return new FractionalThreshold(0.5f);
    }

    private static final float nonNaNorZero(float f) {
        if (Float.isNaN(f)) {
            return 0.0f;
        }
        return f;
    }

    public static final SwipeableState<RevealValue> rememberRevealState(RevealValue revealValue, Function1<? super RevealValue, Boolean> function1, Composer composer, int i, int i2) {
        ComposerKt.sourceInformationMarkerStart(composer, 381815201, "C(rememberRevealState)N(initialValue,confirmStateChange)470@19012L8,472@19050L114:RevealSwipe.kt#odpykx");
        if ((i2 & 1) != 0) {
            revealValue = RevealValue.Default;
        }
        RevealValue revealValue2 = revealValue;
        if ((i2 & 2) != 0) {
            ComposerKt.sourceInformationMarkerStart(composer, 1852192137, "CC(remember):RevealSwipe.kt#9igjgp");
            Object objRememberedValue = composer.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function1() { // from class: com.cccis.cccone.app.ui.compose.component.RevealSwipeKt$$ExternalSyntheticLambda16
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return Boolean.valueOf(RevealSwipeKt.rememberRevealState$lambda$0$0((RevealValue) obj));
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            function1 = (Function1) objRememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composer);
        }
        Function1<? super RevealValue, Boolean> function2 = function1;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(381815201, i, -1, "com.cccis.cccone.app.ui.compose.component.rememberRevealState (RevealSwipe.kt:471)");
        }
        SwipeableState<RevealValue> swipeableStateRememberSwipeableState = SwipeableKt.rememberSwipeableState(revealValue2, null, function2, composer, (i & 14) | ((i << 3) & 896), 2);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        ComposerKt.sourceInformationMarkerEnd(composer);
        return swipeableStateRememberSwipeableState;
    }

    public static final Object reset(SwipeableState<RevealValue> swipeableState, Continuation<? super Unit> continuation) {
        Object objAnimateTo$default = SwipeableState.animateTo$default(swipeableState, RevealValue.Default, null, continuation, 2, null);
        return objAnimateTo$default == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objAnimateTo$default : Unit.INSTANCE;
    }

    public static final Object revealStart(SwipeableState<RevealValue> swipeableState, Continuation<? super Unit> continuation) {
        Object objAnimateTo$default = SwipeableState.animateTo$default(swipeableState, RevealValue.FullyRevealedEnd, null, continuation, 2, null);
        return objAnimateTo$default == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objAnimateTo$default : Unit.INSTANCE;
    }

    public static final Object revealEnd(SwipeableState<RevealValue> swipeableState, Continuation<? super Unit> continuation) {
        Object objAnimateTo$default = SwipeableState.animateTo$default(swipeableState, RevealValue.FullyRevealedStart, null, continuation, 2, null);
        return objAnimateTo$default == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objAnimateTo$default : Unit.INSTANCE;
    }

    public static final Object resetFast(SwipeableState<RevealValue> swipeableState, Continuation<? super Unit> continuation) {
        Object objAnimateTo = swipeableState.animateTo(RevealValue.Default, new SnapSpec(1), continuation);
        return objAnimateTo == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objAnimateTo : Unit.INSTANCE;
    }

    private static final void RevealSwipePreview(Composer composer, final int i) {
        Composer composerStartRestartGroup = composer.startRestartGroup(337101179);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(RevealSwipePreview)517@20013L4973:RevealSwipe.kt#odpykx");
        if (!composerStartRestartGroup.shouldExecute(i != 0, i & 1)) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(337101179, i, -1, "com.cccis.cccone.app.ui.compose.component.RevealSwipePreview (RevealSwipe.kt:516)");
            }
            ThemeKt.CCCOneTheme(false, ComposableSingletons$RevealSwipeKt.INSTANCE.getLambda$1071492385$androidApp(), composerStartRestartGroup, 48, 1);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.RevealSwipeKt$$ExternalSyntheticLambda7
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return RevealSwipeKt.RevealSwipePreview$lambda$0(i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }
}
