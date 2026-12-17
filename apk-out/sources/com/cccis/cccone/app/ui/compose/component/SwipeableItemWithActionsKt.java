package com.cccis.cccone.app.ui.compose.component;

import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.AnimatableKt;
import androidx.compose.animation.core.AnimationVector1D;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.IntrinsicKt;
import androidx.compose.foundation.layout.IntrinsicSize;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material3.SurfaceKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableFloatState;
import androidx.compose.runtime.PrimitiveSnapshotStateKt;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.layout.OnRemeasuredModifierKt;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.IntOffset;
import androidx.compose.ui.unit.IntSize;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.compose.LocalLifecycleOwnerKt;
import com.cccis.cccone.app.ui.compose.theme.ColorKt;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: SwipeableItemWithActions.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000>\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\u001al\u0010\u0000\u001a\u00020\u00012\u001c\u0010\u0002\u001a\u0018\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u0003¢\u0006\u0002\b\u0005¢\u0006\u0002\b\u00062\u0006\u0010\u0007\u001a\u00020\b2\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00010\n2\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00010\n2\u0017\u0010\f\u001a\u0013\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00010\u0003¢\u0006\u0002\b\u0005H\u0007¢\u0006\u0002\u0010\r\u001a\r\u0010\u000e\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010\u000f\u001a\u001b\u0010\u0010\u001a\u00020\u00012\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012H\u0003¢\u0006\u0002\u0010\u0014\u001a\u001b\u0010\u0015\u001a\u00020\u00012\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012H\u0003¢\u0006\u0002\u0010\u0014¨\u0006\u0016²\u0006\n\u0010\u0017\u001a\u00020\u0018X\u008a\u008e\u0002²\u0006\n\u0010\u0019\u001a\u00020\u001aX\u008a\u0084\u0002"}, d2 = {"SwipeableItemWithActions", "", "actionsContent", "Lkotlin/Function1;", "Landroidx/compose/foundation/layout/RowScope;", "Landroidx/compose/runtime/Composable;", "Lkotlin/ExtensionFunctionType;", "modifier", "Landroidx/compose/ui/Modifier;", "onExpanded", "Lkotlin/Function0;", "onCollapsed", "rowContent", "(Lkotlin/jvm/functions/Function3;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "Preview_SwipeableItemWithActions", "(Landroidx/compose/runtime/Composer;I)V", "ActionsContent", "actionTitles", "", "", "(Ljava/util/List;Landroidx/compose/runtime/Composer;I)V", "RowContent", "androidApp", "rowActionsWidth", "", "lifecycleState", "Landroidx/lifecycle/Lifecycle$State;"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class SwipeableItemWithActionsKt {
    static final Unit ActionsContent$lambda$1(List list, int i, Composer composer, int i2) {
        ActionsContent(list, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit Preview_SwipeableItemWithActions$lambda$0(int i, Composer composer, int i2) {
        Preview_SwipeableItemWithActions(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit RowContent$lambda$1(List list, int i, Composer composer, int i2) {
        RowContent(list, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit SwipeableItemWithActions$lambda$9(Function3 function3, Modifier modifier, Function0 function0, Function0 function1, Function3 function4, int i, int i2, Composer composer, int i3) {
        SwipeableItemWithActions(function3, modifier, function0, function1, function4, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x02fb  */
    /* JADX WARN: Code duplicated, block: B:102:0x02ff  */
    /* JADX WARN: Code duplicated, block: B:105:0x0385  */
    /* JADX WARN: Code duplicated, block: B:107:0x038d  */
    /* JADX WARN: Code duplicated, block: B:110:0x03bb  */
    /* JADX WARN: Code duplicated, block: B:111:0x03bd  */
    /* JADX WARN: Code duplicated, block: B:114:0x03c3  */
    /* JADX WARN: Code duplicated, block: B:115:0x03c5  */
    /* JADX WARN: Code duplicated, block: B:118:0x03cd  */
    /* JADX WARN: Code duplicated, block: B:122:0x03de  */
    /* JADX WARN: Code duplicated, block: B:125:0x043a  */
    /* JADX WARN: Code duplicated, block: B:127:0x0442  */
    /* JADX WARN: Code duplicated, block: B:130:0x044d  */
    /* JADX WARN: Code duplicated, block: B:132:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:30:0x0066  */
    /* JADX WARN: Code duplicated, block: B:31:0x0069  */
    /* JADX WARN: Code duplicated, block: B:33:0x006d  */
    /* JADX WARN: Code duplicated, block: B:35:0x0075  */
    /* JADX WARN: Code duplicated, block: B:36:0x0078  */
    /* JADX WARN: Code duplicated, block: B:41:0x0082  */
    /* JADX WARN: Code duplicated, block: B:43:0x0088  */
    /* JADX WARN: Code duplicated, block: B:44:0x008b  */
    /* JADX WARN: Code duplicated, block: B:48:0x0096  */
    /* JADX WARN: Code duplicated, block: B:49:0x0098  */
    /* JADX WARN: Code duplicated, block: B:52:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:54:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:56:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:58:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:60:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:62:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:64:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:67:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:70:0x010e  */
    /* JADX WARN: Code duplicated, block: B:73:0x012d  */
    /* JADX WARN: Code duplicated, block: B:76:0x0156  */
    /* JADX WARN: Code duplicated, block: B:79:0x01ac  */
    /* JADX WARN: Code duplicated, block: B:80:0x01ae  */
    /* JADX WARN: Code duplicated, block: B:83:0x01b6  */
    /* JADX WARN: Code duplicated, block: B:85:0x01be  */
    /* JADX WARN: Code duplicated, block: B:88:0x0227  */
    /* JADX WARN: Code duplicated, block: B:91:0x0233  */
    /* JADX WARN: Code duplicated, block: B:92:0x0237  */
    /* JADX WARN: Code duplicated, block: B:95:0x029f  */
    /* JADX WARN: Code duplicated, block: B:98:0x02ef  */
    public static final void SwipeableItemWithActions(final Function3<? super RowScope, ? super Composer, ? super Integer, Unit> actionsContent, final Modifier modifier, Function0<Unit> function0, Function0<Unit> function1, final Function3<? super Modifier, ? super Composer, ? super Integer, Unit> rowContent, Composer composer, final int i, final int i2) {
        int i3;
        Function0<Unit> function2;
        int i4;
        Function0<Unit> function3;
        int i5;
        boolean z;
        final Function0<Unit> function4;
        final Function0<Unit> function5;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Function0<Unit> function6;
        Function0<Unit> function7;
        Object objRememberedValue;
        final MutableFloatState mutableFloatState;
        Object objRememberedValue2;
        final Animatable animatable;
        Object objRememberedValue3;
        CoroutineScope coroutineScope;
        State stateCollectAsState;
        int i6;
        boolean z2;
        boolean z3;
        SwipeableItemWithActionsKt$SwipeableItemWithActions$3$1 swipeableItemWithActionsKt$SwipeableItemWithActions$3$1RememberedValue;
        Function0<ComposeUiNode> constructor;
        Object objRememberedValue4;
        Function0<ComposeUiNode> constructor2;
        boolean zChangedInstance;
        Object objRememberedValue5;
        boolean z4;
        boolean z5;
        boolean z6;
        CoroutineScope coroutineScope2;
        final MutableFloatState mutableFloatState2;
        SwipeableItemWithActionsKt$SwipeableItemWithActions$4$4$1 swipeableItemWithActionsKt$SwipeableItemWithActions$4$4$1;
        Object objRememberedValue6;
        Object objRememberedValue7;
        int i7;
        Intrinsics.checkNotNullParameter(actionsContent, "actionsContent");
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(rowContent, "rowContent");
        Composer composerStartRestartGroup = composer.startRestartGroup(902278256);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(SwipeableItemWithActions)N(actionsContent,modifier,onExpanded,onCollapsed,rowContent)44@1908L2,45@1942L2,48@2024L48,52@2098L54,56@2179L24,68@2448L7,69@2524L16,71@2577L152,71@2546L183,79@2736L1919:SwipeableItemWithActions.kt#odpykx");
        if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changedInstance(actionsContent) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= composerStartRestartGroup.changed(modifier) ? 32 : 16;
        }
        int i8 = i2 & 4;
        if (i8 == 0) {
            if ((i & 384) == 0) {
                function2 = function0;
                i3 |= composerStartRestartGroup.changedInstance(function2) ? 256 : 128;
            }
            i4 = i2 & 8;
            if (i4 != 0) {
                if ((i & 3072) == 0) {
                    function3 = function1;
                    if (composerStartRestartGroup.changedInstance(function3)) {
                        i5 = 2048;
                    } else {
                        i5 = 1024;
                    }
                    i3 |= i5;
                }
                if ((i & 24576) == 0) {
                    if (composerStartRestartGroup.changedInstance(rowContent)) {
                        i7 = 16384;
                    } else {
                        i7 = 8192;
                    }
                    i3 |= i7;
                }
                if ((i3 & 9363) != 9362) {
                    z = true;
                } else {
                    z = false;
                }
                if (composerStartRestartGroup.shouldExecute(z, i3 & 1)) {
                    composerStartRestartGroup.skipToGroupEnd();
                    function4 = function2;
                    function5 = function3;
                } else {
                    if (i8 != 0) {
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -493985422, "CC(remember):SwipeableItemWithActions.kt#9igjgp");
                        objRememberedValue7 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue7 = new Function0() { // from class: com.cccis.cccone.app.ui.compose.component.SwipeableItemWithActionsKt$$ExternalSyntheticLambda2
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue7);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        function6 = (Function0) objRememberedValue7;
                    } else {
                        function6 = function2;
                    }
                    if (i4 != 0) {
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -493984334, "CC(remember):SwipeableItemWithActions.kt#9igjgp");
                        objRememberedValue6 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue6 = new Function0() { // from class: com.cccis.cccone.app.ui.compose.component.SwipeableItemWithActionsKt$$ExternalSyntheticLambda3
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        function7 = (Function0) objRememberedValue6;
                    } else {
                        function7 = function3;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(902278256, i3, -1, "com.cccis.cccone.app.ui.compose.component.SwipeableItemWithActions (SwipeableItemWithActions.kt:47)");
                    }
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -493981664, "CC(remember):SwipeableItemWithActions.kt#9igjgp");
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue = PrimitiveSnapshotStateKt.mutableFloatStateOf(0.0f);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    mutableFloatState = (MutableFloatState) objRememberedValue;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -493979290, "CC(remember):SwipeableItemWithActions.kt#9igjgp");
                    objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue2 = AnimatableKt.Animatable$default(0.0f, 0.0f, 2, null);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    animatable = (Animatable) objRememberedValue2;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 773894976, "CC(rememberCoroutineScope)N(getContext)616@28039L68:Effects.kt#9igjgp");
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 683736516, "CC(remember):Effects.kt#9igjgp");
                    objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue3 = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composerStartRestartGroup);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                    }
                    coroutineScope = (CoroutineScope) objRememberedValue3;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ProvidableCompositionLocal<LifecycleOwner> localLifecycleOwner = LocalLifecycleOwnerKt.getLocalLifecycleOwner();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                    Object objConsume = composerStartRestartGroup.consume(localLifecycleOwner);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    stateCollectAsState = SnapshotStateKt.collectAsState(((LifecycleOwner) objConsume).getLifecycleRegistry().getCurrentStateFlow(), null, composerStartRestartGroup, 0, 1);
                    Lifecycle.State stateSwipeableItemWithActions$lambda$6 = SwipeableItemWithActions$lambda$6(stateCollectAsState);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -493963864, "CC(remember):SwipeableItemWithActions.kt#9igjgp");
                    boolean zChanged = composerStartRestartGroup.changed(stateCollectAsState) | composerStartRestartGroup.changedInstance(coroutineScope) | composerStartRestartGroup.changedInstance(animatable);
                    i6 = i3 & 7168;
                    if (i6 == 2048) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    z3 = z2 | zChanged;
                    swipeableItemWithActionsKt$SwipeableItemWithActions$3$1RememberedValue = composerStartRestartGroup.rememberedValue();
                    if (!z3 || swipeableItemWithActionsKt$SwipeableItemWithActions$3$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                        swipeableItemWithActionsKt$SwipeableItemWithActions$3$1RememberedValue = new SwipeableItemWithActionsKt$SwipeableItemWithActions$3$1(coroutineScope, stateCollectAsState, animatable, function7, null);
                        composerStartRestartGroup.updateRememberedValue(swipeableItemWithActionsKt$SwipeableItemWithActions$3$1RememberedValue);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    EffectsKt.LaunchedEffect(stateSwipeableItemWithActions$lambda$6, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) swipeableItemWithActionsKt$SwipeableItemWithActions$3$1RememberedValue, composerStartRestartGroup, 0);
                    Modifier modifierHeight = IntrinsicKt.height(SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, null), IntrinsicSize.Min);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                    int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                    CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierHeight);
                    constructor = ComposeUiNode.INSTANCE.getConstructor();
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
                    Updater.m5697setimpl(composerM5689constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m5697setimpl(composerM5689constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Updater.m5693initimpl(composerM5689constructorimpl, Integer.valueOf(iHashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                    Updater.m5695reconcileimpl(composerM5689constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                    Updater.m5697setimpl(composerM5689constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                    BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1656837717, "C81@2899L68,80@2801L217,90@3104L78,93@3226L1222,121@4459L190,88@3028L1621:SwipeableItemWithActions.kt#odpykx");
                    Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                    Modifier.Companion companion = Modifier.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 191995066, "CC(remember):SwipeableItemWithActions.kt#9igjgp");
                    objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue4 = new Function1() { // from class: com.cccis.cccone.app.ui.compose.component.SwipeableItemWithActionsKt$$ExternalSyntheticLambda4
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return SwipeableItemWithActionsKt.SwipeableItemWithActions$lambda$8$0$0(mutableFloatState, (IntSize) obj);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    Modifier modifierOnSizeChanged = OnRemeasuredModifierKt.onSizeChanged(companion, (Function1) objRememberedValue4);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                    MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically, composerStartRestartGroup, 48);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                    int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                    CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierOnSizeChanged);
                    constructor2 = ComposeUiNode.INSTANCE.getConstructor();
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
                    Updater.m5697setimpl(composerM5689constructorimpl2, measurePolicyRowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m5697setimpl(composerM5689constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Updater.m5693initimpl(composerM5689constructorimpl2, Integer.valueOf(iHashCode2), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                    Updater.m5695reconcileimpl(composerM5689constructorimpl2, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                    Updater.m5697setimpl(composerM5689constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                    RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1579646439, "C85@2992L16:SwipeableItemWithActions.kt#odpykx");
                    actionsContent.invoke(rowScopeInstance, composerStartRestartGroup, Integer.valueOf(((i3 << 3) & 112) | 6));
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    composerStartRestartGroup.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 192001636, "CC(remember):SwipeableItemWithActions.kt#9igjgp");
                    zChangedInstance = composerStartRestartGroup.changedInstance(animatable);
                    objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                    if (!zChangedInstance || objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue5 = new Function1() { // from class: com.cccis.cccone.app.ui.compose.component.SwipeableItemWithActionsKt$$ExternalSyntheticLambda5
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return SwipeableItemWithActionsKt.SwipeableItemWithActions$lambda$8$2$0(animatable, (Density) obj);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    Modifier modifierOffset = OffsetKt.offset(modifierFillMaxWidth$default, (Function1) objRememberedValue5);
                    Float fValueOf = Float.valueOf(SwipeableItemWithActions$lambda$3(mutableFloatState));
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 192006684, "CC(remember):SwipeableItemWithActions.kt#9igjgp");
                    boolean zChangedInstance2 = composerStartRestartGroup.changedInstance(animatable) | composerStartRestartGroup.changedInstance(coroutineScope);
                    if ((i3 & 896) == 256) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    boolean z7 = z4 | zChangedInstance2;
                    if (i6 == 2048) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    z6 = z7 | z5;
                    Object objRememberedValue8 = composerStartRestartGroup.rememberedValue();
                    if (!z6 || objRememberedValue8 == Composer.INSTANCE.getEmpty()) {
                        coroutineScope2 = coroutineScope;
                        mutableFloatState2 = mutableFloatState;
                        swipeableItemWithActionsKt$SwipeableItemWithActions$4$4$1 = new SwipeableItemWithActionsKt$SwipeableItemWithActions$4$4$1(animatable, coroutineScope2, mutableFloatState, function6, function7);
                        composerStartRestartGroup.updateRememberedValue(swipeableItemWithActionsKt$SwipeableItemWithActions$4$4$1);
                    } else {
                        mutableFloatState2 = mutableFloatState;
                        swipeableItemWithActionsKt$SwipeableItemWithActions$4$4$1 = objRememberedValue8;
                        coroutineScope2 = coroutineScope;
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    final CoroutineScope coroutineScope3 = coroutineScope2;
                    final Function0<Unit> function8 = function6;
                    SurfaceKt.m4154SurfaceT9BRK9s(SuspendingPointerInputFilterKt.pointerInput(modifierOffset, fValueOf, (PointerInputEventHandler) swipeableItemWithActionsKt$SwipeableItemWithActions$4$4$1), null, 0L, 0L, 0.0f, 0.0f, null, ComposableLambdaKt.rememberComposableLambda(936609745, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.SwipeableItemWithActionsKt$$ExternalSyntheticLambda6
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return SwipeableItemWithActionsKt.SwipeableItemWithActions$lambda$8$4(rowContent, coroutineScope3, animatable, function8, mutableFloatState2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    }, composerStartRestartGroup, 54), composerStartRestartGroup, 12582912, 126);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    composerStartRestartGroup.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    function4 = function6;
                    function5 = function7;
                }
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.SwipeableItemWithActionsKt$$ExternalSyntheticLambda7
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return SwipeableItemWithActionsKt.SwipeableItemWithActions$lambda$9(actionsContent, modifier, function4, function5, rowContent, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 3072;
            function3 = function1;
            if ((i & 24576) == 0) {
                if (composerStartRestartGroup.changedInstance(rowContent)) {
                    i7 = 16384;
                } else {
                    i7 = 8192;
                }
                i3 |= i7;
            }
            if ((i3 & 9363) != 9362) {
                z = true;
            } else {
                z = false;
            }
            if (composerStartRestartGroup.shouldExecute(z, i3 & 1)) {
                composerStartRestartGroup.skipToGroupEnd();
                function4 = function2;
                function5 = function3;
            } else {
                if (i8 != 0) {
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -493985422, "CC(remember):SwipeableItemWithActions.kt#9igjgp");
                    objRememberedValue7 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue7 = new Function0() { // from class: com.cccis.cccone.app.ui.compose.component.SwipeableItemWithActionsKt$$ExternalSyntheticLambda2
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue7);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    function6 = (Function0) objRememberedValue7;
                } else {
                    function6 = function2;
                }
                if (i4 != 0) {
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -493984334, "CC(remember):SwipeableItemWithActions.kt#9igjgp");
                    objRememberedValue6 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue6 = new Function0() { // from class: com.cccis.cccone.app.ui.compose.component.SwipeableItemWithActionsKt$$ExternalSyntheticLambda3
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    function7 = (Function0) objRememberedValue6;
                } else {
                    function7 = function3;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(902278256, i3, -1, "com.cccis.cccone.app.ui.compose.component.SwipeableItemWithActions (SwipeableItemWithActions.kt:47)");
                }
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -493981664, "CC(remember):SwipeableItemWithActions.kt#9igjgp");
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = PrimitiveSnapshotStateKt.mutableFloatStateOf(0.0f);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                mutableFloatState = (MutableFloatState) objRememberedValue;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -493979290, "CC(remember):SwipeableItemWithActions.kt#9igjgp");
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue2 = AnimatableKt.Animatable$default(0.0f, 0.0f, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                animatable = (Animatable) objRememberedValue2;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 773894976, "CC(rememberCoroutineScope)N(getContext)616@28039L68:Effects.kt#9igjgp");
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 683736516, "CC(remember):Effects.kt#9igjgp");
                objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue3 = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composerStartRestartGroup);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                }
                coroutineScope = (CoroutineScope) objRememberedValue3;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ProvidableCompositionLocal<LifecycleOwner> localLifecycleOwner2 = LocalLifecycleOwnerKt.getLocalLifecycleOwner();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                Object objConsume2 = composerStartRestartGroup.consume(localLifecycleOwner2);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                stateCollectAsState = SnapshotStateKt.collectAsState(((LifecycleOwner) objConsume2).getLifecycleRegistry().getCurrentStateFlow(), null, composerStartRestartGroup, 0, 1);
                Lifecycle.State stateSwipeableItemWithActions$lambda$7 = SwipeableItemWithActions$lambda$6(stateCollectAsState);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -493963864, "CC(remember):SwipeableItemWithActions.kt#9igjgp");
                boolean zChanged2 = composerStartRestartGroup.changed(stateCollectAsState) | composerStartRestartGroup.changedInstance(coroutineScope) | composerStartRestartGroup.changedInstance(animatable);
                i6 = i3 & 7168;
                if (i6 == 2048) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                z3 = z2 | zChanged2;
                swipeableItemWithActionsKt$SwipeableItemWithActions$3$1RememberedValue = composerStartRestartGroup.rememberedValue();
                if (!z3) {
                    swipeableItemWithActionsKt$SwipeableItemWithActions$3$1RememberedValue = new SwipeableItemWithActionsKt$SwipeableItemWithActions$3$1(coroutineScope, stateCollectAsState, animatable, function7, null);
                    composerStartRestartGroup.updateRememberedValue(swipeableItemWithActionsKt$SwipeableItemWithActions$3$1RememberedValue);
                } else {
                    swipeableItemWithActionsKt$SwipeableItemWithActions$3$1RememberedValue = new SwipeableItemWithActionsKt$SwipeableItemWithActions$3$1(coroutineScope, stateCollectAsState, animatable, function7, null);
                    composerStartRestartGroup.updateRememberedValue(swipeableItemWithActionsKt$SwipeableItemWithActions$3$1RememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                EffectsKt.LaunchedEffect(stateSwipeableItemWithActions$lambda$7, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) swipeableItemWithActionsKt$SwipeableItemWithActions$3$1RememberedValue, composerStartRestartGroup, 0);
                Modifier modifierHeight2 = IntrinsicKt.height(SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, null), IntrinsicSize.Min);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy2 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                int iHashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap3 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierHeight2);
                constructor = ComposeUiNode.INSTANCE.getConstructor();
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
                Updater.m5697setimpl(composerM5689constructorimpl3, measurePolicyMaybeCachedBoxMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m5697setimpl(composerM5689constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m5693initimpl(composerM5689constructorimpl3, Integer.valueOf(iHashCode3), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m5695reconcileimpl(composerM5689constructorimpl3, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m5697setimpl(composerM5689constructorimpl3, modifierMaterializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1656837717, "C81@2899L68,80@2801L217,90@3104L78,93@3226L1222,121@4459L190,88@3028L1621:SwipeableItemWithActions.kt#odpykx");
                Alignment.Vertical centerVertically2 = Alignment.INSTANCE.getCenterVertically();
                Modifier.Companion companion2 = Modifier.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 191995066, "CC(remember):SwipeableItemWithActions.kt#9igjgp");
                objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue4 = new Function1() { // from class: com.cccis.cccone.app.ui.compose.component.SwipeableItemWithActionsKt$$ExternalSyntheticLambda4
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return SwipeableItemWithActionsKt.SwipeableItemWithActions$lambda$8$0$0(mutableFloatState, (IntSize) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                Modifier modifierOnSizeChanged2 = OnRemeasuredModifierKt.onSizeChanged(companion2, (Function1) objRememberedValue4);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                MeasurePolicy measurePolicyRowMeasurePolicy2 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically2, composerStartRestartGroup, 48);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                int iHashCode4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap4 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier4 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierOnSizeChanged2);
                constructor2 = ComposeUiNode.INSTANCE.getConstructor();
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
                Updater.m5697setimpl(composerM5689constructorimpl4, measurePolicyRowMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m5697setimpl(composerM5689constructorimpl4, currentCompositionLocalMap4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m5693initimpl(composerM5689constructorimpl4, Integer.valueOf(iHashCode4), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m5695reconcileimpl(composerM5689constructorimpl4, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m5697setimpl(composerM5689constructorimpl4, modifierMaterializeModifier4, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1579646439, "C85@2992L16:SwipeableItemWithActions.kt#odpykx");
                actionsContent.invoke(rowScopeInstance2, composerStartRestartGroup, Integer.valueOf(((i3 << 3) & 112) | 6));
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composerStartRestartGroup.endNode();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                Modifier modifierFillMaxWidth$default2 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 192001636, "CC(remember):SwipeableItemWithActions.kt#9igjgp");
                zChangedInstance = composerStartRestartGroup.changedInstance(animatable);
                objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                if (!zChangedInstance) {
                    objRememberedValue5 = new Function1() { // from class: com.cccis.cccone.app.ui.compose.component.SwipeableItemWithActionsKt$$ExternalSyntheticLambda5
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return SwipeableItemWithActionsKt.SwipeableItemWithActions$lambda$8$2$0(animatable, (Density) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                } else {
                    objRememberedValue5 = new Function1() { // from class: com.cccis.cccone.app.ui.compose.component.SwipeableItemWithActionsKt$$ExternalSyntheticLambda5
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return SwipeableItemWithActionsKt.SwipeableItemWithActions$lambda$8$2$0(animatable, (Density) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                Modifier modifierOffset2 = OffsetKt.offset(modifierFillMaxWidth$default2, (Function1) objRememberedValue5);
                Float fValueOf2 = Float.valueOf(SwipeableItemWithActions$lambda$3(mutableFloatState));
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 192006684, "CC(remember):SwipeableItemWithActions.kt#9igjgp");
                boolean zChangedInstance3 = composerStartRestartGroup.changedInstance(animatable) | composerStartRestartGroup.changedInstance(coroutineScope);
                if ((i3 & 896) == 256) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                boolean z8 = z4 | zChangedInstance3;
                if (i6 == 2048) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                z6 = z8 | z5;
                Object objRememberedValue9 = composerStartRestartGroup.rememberedValue();
                if (z6) {
                    coroutineScope2 = coroutineScope;
                    mutableFloatState2 = mutableFloatState;
                    swipeableItemWithActionsKt$SwipeableItemWithActions$4$4$1 = new SwipeableItemWithActionsKt$SwipeableItemWithActions$4$4$1(animatable, coroutineScope2, mutableFloatState, function6, function7);
                    composerStartRestartGroup.updateRememberedValue(swipeableItemWithActionsKt$SwipeableItemWithActions$4$4$1);
                } else {
                    coroutineScope2 = coroutineScope;
                    mutableFloatState2 = mutableFloatState;
                    swipeableItemWithActionsKt$SwipeableItemWithActions$4$4$1 = new SwipeableItemWithActionsKt$SwipeableItemWithActions$4$4$1(animatable, coroutineScope2, mutableFloatState, function6, function7);
                    composerStartRestartGroup.updateRememberedValue(swipeableItemWithActionsKt$SwipeableItemWithActions$4$4$1);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                final CoroutineScope coroutineScope4 = coroutineScope2;
                final Function0 function9 = function6;
                SurfaceKt.m4154SurfaceT9BRK9s(SuspendingPointerInputFilterKt.pointerInput(modifierOffset2, fValueOf2, (PointerInputEventHandler) swipeableItemWithActionsKt$SwipeableItemWithActions$4$4$1), null, 0L, 0L, 0.0f, 0.0f, null, ComposableLambdaKt.rememberComposableLambda(936609745, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.SwipeableItemWithActionsKt$$ExternalSyntheticLambda6
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return SwipeableItemWithActionsKt.SwipeableItemWithActions$lambda$8$4(rowContent, coroutineScope4, animatable, function9, mutableFloatState2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, composerStartRestartGroup, 54), composerStartRestartGroup, 12582912, 126);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composerStartRestartGroup.endNode();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                function4 = function6;
                function5 = function7;
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.SwipeableItemWithActionsKt$$ExternalSyntheticLambda7
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return SwipeableItemWithActionsKt.SwipeableItemWithActions$lambda$9(actionsContent, modifier, function4, function5, rowContent, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 384;
        function2 = function0;
        i4 = i2 & 8;
        if (i4 != 0) {
            if ((i & 3072) == 0) {
                function3 = function1;
                if (composerStartRestartGroup.changedInstance(function3)) {
                    i5 = 2048;
                } else {
                    i5 = 1024;
                }
                i3 |= i5;
            }
            if ((i & 24576) == 0) {
                if (composerStartRestartGroup.changedInstance(rowContent)) {
                    i7 = 16384;
                } else {
                    i7 = 8192;
                }
                i3 |= i7;
            }
            if ((i3 & 9363) != 9362) {
                z = true;
            } else {
                z = false;
            }
            if (composerStartRestartGroup.shouldExecute(z, i3 & 1)) {
                composerStartRestartGroup.skipToGroupEnd();
                function4 = function2;
                function5 = function3;
            } else {
                if (i8 != 0) {
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -493985422, "CC(remember):SwipeableItemWithActions.kt#9igjgp");
                    objRememberedValue7 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue7 = new Function0() { // from class: com.cccis.cccone.app.ui.compose.component.SwipeableItemWithActionsKt$$ExternalSyntheticLambda2
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue7);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    function6 = (Function0) objRememberedValue7;
                } else {
                    function6 = function2;
                }
                if (i4 != 0) {
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -493984334, "CC(remember):SwipeableItemWithActions.kt#9igjgp");
                    objRememberedValue6 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue6 = new Function0() { // from class: com.cccis.cccone.app.ui.compose.component.SwipeableItemWithActionsKt$$ExternalSyntheticLambda3
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    function7 = (Function0) objRememberedValue6;
                } else {
                    function7 = function3;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(902278256, i3, -1, "com.cccis.cccone.app.ui.compose.component.SwipeableItemWithActions (SwipeableItemWithActions.kt:47)");
                }
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -493981664, "CC(remember):SwipeableItemWithActions.kt#9igjgp");
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = PrimitiveSnapshotStateKt.mutableFloatStateOf(0.0f);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                mutableFloatState = (MutableFloatState) objRememberedValue;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -493979290, "CC(remember):SwipeableItemWithActions.kt#9igjgp");
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue2 = AnimatableKt.Animatable$default(0.0f, 0.0f, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                animatable = (Animatable) objRememberedValue2;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 773894976, "CC(rememberCoroutineScope)N(getContext)616@28039L68:Effects.kt#9igjgp");
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 683736516, "CC(remember):Effects.kt#9igjgp");
                objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue3 = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composerStartRestartGroup);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                }
                coroutineScope = (CoroutineScope) objRememberedValue3;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ProvidableCompositionLocal<LifecycleOwner> localLifecycleOwner3 = LocalLifecycleOwnerKt.getLocalLifecycleOwner();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                Object objConsume3 = composerStartRestartGroup.consume(localLifecycleOwner3);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                stateCollectAsState = SnapshotStateKt.collectAsState(((LifecycleOwner) objConsume3).getLifecycleRegistry().getCurrentStateFlow(), null, composerStartRestartGroup, 0, 1);
                Lifecycle.State stateSwipeableItemWithActions$lambda$8 = SwipeableItemWithActions$lambda$6(stateCollectAsState);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -493963864, "CC(remember):SwipeableItemWithActions.kt#9igjgp");
                boolean zChanged3 = composerStartRestartGroup.changed(stateCollectAsState) | composerStartRestartGroup.changedInstance(coroutineScope) | composerStartRestartGroup.changedInstance(animatable);
                i6 = i3 & 7168;
                if (i6 == 2048) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                z3 = z2 | zChanged3;
                swipeableItemWithActionsKt$SwipeableItemWithActions$3$1RememberedValue = composerStartRestartGroup.rememberedValue();
                if (!z3) {
                    swipeableItemWithActionsKt$SwipeableItemWithActions$3$1RememberedValue = new SwipeableItemWithActionsKt$SwipeableItemWithActions$3$1(coroutineScope, stateCollectAsState, animatable, function7, null);
                    composerStartRestartGroup.updateRememberedValue(swipeableItemWithActionsKt$SwipeableItemWithActions$3$1RememberedValue);
                } else {
                    swipeableItemWithActionsKt$SwipeableItemWithActions$3$1RememberedValue = new SwipeableItemWithActionsKt$SwipeableItemWithActions$3$1(coroutineScope, stateCollectAsState, animatable, function7, null);
                    composerStartRestartGroup.updateRememberedValue(swipeableItemWithActionsKt$SwipeableItemWithActions$3$1RememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                EffectsKt.LaunchedEffect(stateSwipeableItemWithActions$lambda$8, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) swipeableItemWithActionsKt$SwipeableItemWithActions$3$1RememberedValue, composerStartRestartGroup, 0);
                Modifier modifierHeight3 = IntrinsicKt.height(SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, null), IntrinsicSize.Min);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy3 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                int iHashCode5 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap5 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier5 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierHeight3);
                constructor = ComposeUiNode.INSTANCE.getConstructor();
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
                Updater.m5697setimpl(composerM5689constructorimpl5, measurePolicyMaybeCachedBoxMeasurePolicy3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m5697setimpl(composerM5689constructorimpl5, currentCompositionLocalMap5, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m5693initimpl(composerM5689constructorimpl5, Integer.valueOf(iHashCode5), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m5695reconcileimpl(composerM5689constructorimpl5, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m5697setimpl(composerM5689constructorimpl5, modifierMaterializeModifier5, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance3 = BoxScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1656837717, "C81@2899L68,80@2801L217,90@3104L78,93@3226L1222,121@4459L190,88@3028L1621:SwipeableItemWithActions.kt#odpykx");
                Alignment.Vertical centerVertically3 = Alignment.INSTANCE.getCenterVertically();
                Modifier.Companion companion3 = Modifier.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 191995066, "CC(remember):SwipeableItemWithActions.kt#9igjgp");
                objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue4 = new Function1() { // from class: com.cccis.cccone.app.ui.compose.component.SwipeableItemWithActionsKt$$ExternalSyntheticLambda4
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return SwipeableItemWithActionsKt.SwipeableItemWithActions$lambda$8$0$0(mutableFloatState, (IntSize) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                Modifier modifierOnSizeChanged3 = OnRemeasuredModifierKt.onSizeChanged(companion3, (Function1) objRememberedValue4);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                MeasurePolicy measurePolicyRowMeasurePolicy3 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically3, composerStartRestartGroup, 48);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                int iHashCode6 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap6 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier6 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierOnSizeChanged3);
                constructor2 = ComposeUiNode.INSTANCE.getConstructor();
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
                Updater.m5697setimpl(composerM5689constructorimpl6, measurePolicyRowMeasurePolicy3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m5697setimpl(composerM5689constructorimpl6, currentCompositionLocalMap6, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m5693initimpl(composerM5689constructorimpl6, Integer.valueOf(iHashCode6), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m5695reconcileimpl(composerM5689constructorimpl6, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m5697setimpl(composerM5689constructorimpl6, modifierMaterializeModifier6, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance3 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1579646439, "C85@2992L16:SwipeableItemWithActions.kt#odpykx");
                actionsContent.invoke(rowScopeInstance3, composerStartRestartGroup, Integer.valueOf(((i3 << 3) & 112) | 6));
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composerStartRestartGroup.endNode();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                Modifier modifierFillMaxWidth$default3 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 192001636, "CC(remember):SwipeableItemWithActions.kt#9igjgp");
                zChangedInstance = composerStartRestartGroup.changedInstance(animatable);
                objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                if (!zChangedInstance) {
                    objRememberedValue5 = new Function1() { // from class: com.cccis.cccone.app.ui.compose.component.SwipeableItemWithActionsKt$$ExternalSyntheticLambda5
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return SwipeableItemWithActionsKt.SwipeableItemWithActions$lambda$8$2$0(animatable, (Density) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                } else {
                    objRememberedValue5 = new Function1() { // from class: com.cccis.cccone.app.ui.compose.component.SwipeableItemWithActionsKt$$ExternalSyntheticLambda5
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return SwipeableItemWithActionsKt.SwipeableItemWithActions$lambda$8$2$0(animatable, (Density) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                Modifier modifierOffset3 = OffsetKt.offset(modifierFillMaxWidth$default3, (Function1) objRememberedValue5);
                Float fValueOf3 = Float.valueOf(SwipeableItemWithActions$lambda$3(mutableFloatState));
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 192006684, "CC(remember):SwipeableItemWithActions.kt#9igjgp");
                boolean zChangedInstance4 = composerStartRestartGroup.changedInstance(animatable) | composerStartRestartGroup.changedInstance(coroutineScope);
                if ((i3 & 896) == 256) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                boolean z9 = z4 | zChangedInstance4;
                if (i6 == 2048) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                z6 = z9 | z5;
                Object objRememberedValue10 = composerStartRestartGroup.rememberedValue();
                if (z6) {
                    coroutineScope2 = coroutineScope;
                    mutableFloatState2 = mutableFloatState;
                    swipeableItemWithActionsKt$SwipeableItemWithActions$4$4$1 = new SwipeableItemWithActionsKt$SwipeableItemWithActions$4$4$1(animatable, coroutineScope2, mutableFloatState, function6, function7);
                    composerStartRestartGroup.updateRememberedValue(swipeableItemWithActionsKt$SwipeableItemWithActions$4$4$1);
                } else {
                    coroutineScope2 = coroutineScope;
                    mutableFloatState2 = mutableFloatState;
                    swipeableItemWithActionsKt$SwipeableItemWithActions$4$4$1 = new SwipeableItemWithActionsKt$SwipeableItemWithActions$4$4$1(animatable, coroutineScope2, mutableFloatState, function6, function7);
                    composerStartRestartGroup.updateRememberedValue(swipeableItemWithActionsKt$SwipeableItemWithActions$4$4$1);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                final CoroutineScope coroutineScope5 = coroutineScope2;
                final Function0 function10 = function6;
                SurfaceKt.m4154SurfaceT9BRK9s(SuspendingPointerInputFilterKt.pointerInput(modifierOffset3, fValueOf3, (PointerInputEventHandler) swipeableItemWithActionsKt$SwipeableItemWithActions$4$4$1), null, 0L, 0L, 0.0f, 0.0f, null, ComposableLambdaKt.rememberComposableLambda(936609745, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.SwipeableItemWithActionsKt$$ExternalSyntheticLambda6
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return SwipeableItemWithActionsKt.SwipeableItemWithActions$lambda$8$4(rowContent, coroutineScope5, animatable, function10, mutableFloatState2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, composerStartRestartGroup, 54), composerStartRestartGroup, 12582912, 126);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composerStartRestartGroup.endNode();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                function4 = function6;
                function5 = function7;
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.SwipeableItemWithActionsKt$$ExternalSyntheticLambda7
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return SwipeableItemWithActionsKt.SwipeableItemWithActions$lambda$9(actionsContent, modifier, function4, function5, rowContent, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 3072;
        function3 = function1;
        if ((i & 24576) == 0) {
            if (composerStartRestartGroup.changedInstance(rowContent)) {
                i7 = 16384;
            } else {
                i7 = 8192;
            }
            i3 |= i7;
        }
        if ((i3 & 9363) != 9362) {
            z = true;
        } else {
            z = false;
        }
        if (composerStartRestartGroup.shouldExecute(z, i3 & 1)) {
            composerStartRestartGroup.skipToGroupEnd();
            function4 = function2;
            function5 = function3;
        } else {
            if (i8 != 0) {
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -493985422, "CC(remember):SwipeableItemWithActions.kt#9igjgp");
                objRememberedValue7 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue7 = new Function0() { // from class: com.cccis.cccone.app.ui.compose.component.SwipeableItemWithActionsKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return Unit.INSTANCE;
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue7);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                function6 = (Function0) objRememberedValue7;
            } else {
                function6 = function2;
            }
            if (i4 != 0) {
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -493984334, "CC(remember):SwipeableItemWithActions.kt#9igjgp");
                objRememberedValue6 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue6 = new Function0() { // from class: com.cccis.cccone.app.ui.compose.component.SwipeableItemWithActionsKt$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return Unit.INSTANCE;
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                function7 = (Function0) objRememberedValue6;
            } else {
                function7 = function3;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(902278256, i3, -1, "com.cccis.cccone.app.ui.compose.component.SwipeableItemWithActions (SwipeableItemWithActions.kt:47)");
            }
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -493981664, "CC(remember):SwipeableItemWithActions.kt#9igjgp");
            objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = PrimitiveSnapshotStateKt.mutableFloatStateOf(0.0f);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            mutableFloatState = (MutableFloatState) objRememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -493979290, "CC(remember):SwipeableItemWithActions.kt#9igjgp");
            objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = AnimatableKt.Animatable$default(0.0f, 0.0f, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            animatable = (Animatable) objRememberedValue2;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 773894976, "CC(rememberCoroutineScope)N(getContext)616@28039L68:Effects.kt#9igjgp");
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 683736516, "CC(remember):Effects.kt#9igjgp");
            objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue3 = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composerStartRestartGroup);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            coroutineScope = (CoroutineScope) objRememberedValue3;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ProvidableCompositionLocal<LifecycleOwner> localLifecycleOwner4 = LocalLifecycleOwnerKt.getLocalLifecycleOwner();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume4 = composerStartRestartGroup.consume(localLifecycleOwner4);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            stateCollectAsState = SnapshotStateKt.collectAsState(((LifecycleOwner) objConsume4).getLifecycleRegistry().getCurrentStateFlow(), null, composerStartRestartGroup, 0, 1);
            Lifecycle.State stateSwipeableItemWithActions$lambda$9 = SwipeableItemWithActions$lambda$6(stateCollectAsState);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -493963864, "CC(remember):SwipeableItemWithActions.kt#9igjgp");
            boolean zChanged4 = composerStartRestartGroup.changed(stateCollectAsState) | composerStartRestartGroup.changedInstance(coroutineScope) | composerStartRestartGroup.changedInstance(animatable);
            i6 = i3 & 7168;
            if (i6 == 2048) {
                z2 = true;
            } else {
                z2 = false;
            }
            z3 = z2 | zChanged4;
            swipeableItemWithActionsKt$SwipeableItemWithActions$3$1RememberedValue = composerStartRestartGroup.rememberedValue();
            if (!z3) {
                swipeableItemWithActionsKt$SwipeableItemWithActions$3$1RememberedValue = new SwipeableItemWithActionsKt$SwipeableItemWithActions$3$1(coroutineScope, stateCollectAsState, animatable, function7, null);
                composerStartRestartGroup.updateRememberedValue(swipeableItemWithActionsKt$SwipeableItemWithActions$3$1RememberedValue);
            } else {
                swipeableItemWithActionsKt$SwipeableItemWithActions$3$1RememberedValue = new SwipeableItemWithActionsKt$SwipeableItemWithActions$3$1(coroutineScope, stateCollectAsState, animatable, function7, null);
                composerStartRestartGroup.updateRememberedValue(swipeableItemWithActionsKt$SwipeableItemWithActions$3$1RememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            EffectsKt.LaunchedEffect(stateSwipeableItemWithActions$lambda$9, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) swipeableItemWithActionsKt$SwipeableItemWithActions$3$1RememberedValue, composerStartRestartGroup, 0);
            Modifier modifierHeight4 = IntrinsicKt.height(SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, null), IntrinsicSize.Min);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy4 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode7 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap7 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier7 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierHeight4);
            constructor = ComposeUiNode.INSTANCE.getConstructor();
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
            Updater.m5697setimpl(composerM5689constructorimpl7, measurePolicyMaybeCachedBoxMeasurePolicy4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5697setimpl(composerM5689constructorimpl7, currentCompositionLocalMap7, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m5693initimpl(composerM5689constructorimpl7, Integer.valueOf(iHashCode7), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m5695reconcileimpl(composerM5689constructorimpl7, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m5697setimpl(composerM5689constructorimpl7, modifierMaterializeModifier7, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance4 = BoxScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1656837717, "C81@2899L68,80@2801L217,90@3104L78,93@3226L1222,121@4459L190,88@3028L1621:SwipeableItemWithActions.kt#odpykx");
            Alignment.Vertical centerVertically4 = Alignment.INSTANCE.getCenterVertically();
            Modifier.Companion companion4 = Modifier.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 191995066, "CC(remember):SwipeableItemWithActions.kt#9igjgp");
            objRememberedValue4 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue4 = new Function1() { // from class: com.cccis.cccone.app.ui.compose.component.SwipeableItemWithActionsKt$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return SwipeableItemWithActionsKt.SwipeableItemWithActions$lambda$8$0$0(mutableFloatState, (IntSize) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            Modifier modifierOnSizeChanged4 = OnRemeasuredModifierKt.onSizeChanged(companion4, (Function1) objRememberedValue4);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy4 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically4, composerStartRestartGroup, 48);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode8 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap8 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier8 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierOnSizeChanged4);
            constructor2 = ComposeUiNode.INSTANCE.getConstructor();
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
            Updater.m5697setimpl(composerM5689constructorimpl8, measurePolicyRowMeasurePolicy4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5697setimpl(composerM5689constructorimpl8, currentCompositionLocalMap8, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m5693initimpl(composerM5689constructorimpl8, Integer.valueOf(iHashCode8), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m5695reconcileimpl(composerM5689constructorimpl8, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m5697setimpl(composerM5689constructorimpl8, modifierMaterializeModifier8, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance4 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1579646439, "C85@2992L16:SwipeableItemWithActions.kt#odpykx");
            actionsContent.invoke(rowScopeInstance4, composerStartRestartGroup, Integer.valueOf(((i3 << 3) & 112) | 6));
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composerStartRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            Modifier modifierFillMaxWidth$default4 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 192001636, "CC(remember):SwipeableItemWithActions.kt#9igjgp");
            zChangedInstance = composerStartRestartGroup.changedInstance(animatable);
            objRememberedValue5 = composerStartRestartGroup.rememberedValue();
            if (!zChangedInstance) {
                objRememberedValue5 = new Function1() { // from class: com.cccis.cccone.app.ui.compose.component.SwipeableItemWithActionsKt$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return SwipeableItemWithActionsKt.SwipeableItemWithActions$lambda$8$2$0(animatable, (Density) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
            } else {
                objRememberedValue5 = new Function1() { // from class: com.cccis.cccone.app.ui.compose.component.SwipeableItemWithActionsKt$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return SwipeableItemWithActionsKt.SwipeableItemWithActions$lambda$8$2$0(animatable, (Density) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            Modifier modifierOffset4 = OffsetKt.offset(modifierFillMaxWidth$default4, (Function1) objRememberedValue5);
            Float fValueOf4 = Float.valueOf(SwipeableItemWithActions$lambda$3(mutableFloatState));
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 192006684, "CC(remember):SwipeableItemWithActions.kt#9igjgp");
            boolean zChangedInstance5 = composerStartRestartGroup.changedInstance(animatable) | composerStartRestartGroup.changedInstance(coroutineScope);
            if ((i3 & 896) == 256) {
                z4 = true;
            } else {
                z4 = false;
            }
            boolean z10 = z4 | zChangedInstance5;
            if (i6 == 2048) {
                z5 = true;
            } else {
                z5 = false;
            }
            z6 = z10 | z5;
            Object objRememberedValue11 = composerStartRestartGroup.rememberedValue();
            if (z6) {
                coroutineScope2 = coroutineScope;
                mutableFloatState2 = mutableFloatState;
                swipeableItemWithActionsKt$SwipeableItemWithActions$4$4$1 = new SwipeableItemWithActionsKt$SwipeableItemWithActions$4$4$1(animatable, coroutineScope2, mutableFloatState, function6, function7);
                composerStartRestartGroup.updateRememberedValue(swipeableItemWithActionsKt$SwipeableItemWithActions$4$4$1);
            } else {
                coroutineScope2 = coroutineScope;
                mutableFloatState2 = mutableFloatState;
                swipeableItemWithActionsKt$SwipeableItemWithActions$4$4$1 = new SwipeableItemWithActionsKt$SwipeableItemWithActions$4$4$1(animatable, coroutineScope2, mutableFloatState, function6, function7);
                composerStartRestartGroup.updateRememberedValue(swipeableItemWithActionsKt$SwipeableItemWithActions$4$4$1);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            final CoroutineScope coroutineScope6 = coroutineScope2;
            final Function0 function11 = function6;
            SurfaceKt.m4154SurfaceT9BRK9s(SuspendingPointerInputFilterKt.pointerInput(modifierOffset4, fValueOf4, (PointerInputEventHandler) swipeableItemWithActionsKt$SwipeableItemWithActions$4$4$1), null, 0L, 0L, 0.0f, 0.0f, null, ComposableLambdaKt.rememberComposableLambda(936609745, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.SwipeableItemWithActionsKt$$ExternalSyntheticLambda6
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SwipeableItemWithActionsKt.SwipeableItemWithActions$lambda$8$4(rowContent, coroutineScope6, animatable, function11, mutableFloatState2, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, 12582912, 126);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composerStartRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            function4 = function6;
            function5 = function7;
        }
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.SwipeableItemWithActionsKt$$ExternalSyntheticLambda7
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SwipeableItemWithActionsKt.SwipeableItemWithActions$lambda$9(actionsContent, modifier, function4, function5, rowContent, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float SwipeableItemWithActions$lambda$3(MutableFloatState mutableFloatState) {
        return mutableFloatState.getFloatValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public static final Object SwipeableItemWithActions$expand(Animatable<Float, AnimationVector1D> animatable, Function0<Unit> function0, MutableFloatState mutableFloatState, Continuation<? super Unit> continuation) {
        SwipeableItemWithActionsKt$SwipeableItemWithActions$expand$1 swipeableItemWithActionsKt$SwipeableItemWithActions$expand$1;
        if (continuation instanceof SwipeableItemWithActionsKt$SwipeableItemWithActions$expand$1) {
            swipeableItemWithActionsKt$SwipeableItemWithActions$expand$1 = (SwipeableItemWithActionsKt$SwipeableItemWithActions$expand$1) continuation;
            if ((swipeableItemWithActionsKt$SwipeableItemWithActions$expand$1.label & Integer.MIN_VALUE) != 0) {
                swipeableItemWithActionsKt$SwipeableItemWithActions$expand$1.label -= Integer.MIN_VALUE;
            } else {
                swipeableItemWithActionsKt$SwipeableItemWithActions$expand$1 = new SwipeableItemWithActionsKt$SwipeableItemWithActions$expand$1(continuation);
            }
        } else {
            swipeableItemWithActionsKt$SwipeableItemWithActions$expand$1 = new SwipeableItemWithActionsKt$SwipeableItemWithActions$expand$1(continuation);
        }
        SwipeableItemWithActionsKt$SwipeableItemWithActions$expand$1 swipeableItemWithActionsKt$SwipeableItemWithActions$expand$2 = swipeableItemWithActionsKt$SwipeableItemWithActions$expand$1;
        Object obj = swipeableItemWithActionsKt$SwipeableItemWithActions$expand$2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = swipeableItemWithActionsKt$SwipeableItemWithActions$expand$2.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Float fBoxFloat = Boxing.boxFloat(SwipeableItemWithActions$lambda$3(mutableFloatState));
            swipeableItemWithActionsKt$SwipeableItemWithActions$expand$2.L$0 = SpillingKt.nullOutSpilledVariable(animatable);
            swipeableItemWithActionsKt$SwipeableItemWithActions$expand$2.L$1 = function0;
            swipeableItemWithActionsKt$SwipeableItemWithActions$expand$2.L$2 = SpillingKt.nullOutSpilledVariable(mutableFloatState);
            swipeableItemWithActionsKt$SwipeableItemWithActions$expand$2.label = 1;
            if (Animatable.animateTo$default(animatable, fBoxFloat, null, null, null, swipeableItemWithActionsKt$SwipeableItemWithActions$expand$2, 14, null) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            function0 = (Function0) swipeableItemWithActionsKt$SwipeableItemWithActions$expand$2.L$1;
            ResultKt.throwOnFailure(obj);
        }
        function0.invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public static final Object SwipeableItemWithActions$collapse(Animatable<Float, AnimationVector1D> animatable, Function0<Unit> function0, Continuation<? super Unit> continuation) {
        SwipeableItemWithActionsKt$SwipeableItemWithActions$collapse$1 swipeableItemWithActionsKt$SwipeableItemWithActions$collapse$1;
        if (continuation instanceof SwipeableItemWithActionsKt$SwipeableItemWithActions$collapse$1) {
            swipeableItemWithActionsKt$SwipeableItemWithActions$collapse$1 = (SwipeableItemWithActionsKt$SwipeableItemWithActions$collapse$1) continuation;
            if ((swipeableItemWithActionsKt$SwipeableItemWithActions$collapse$1.label & Integer.MIN_VALUE) != 0) {
                swipeableItemWithActionsKt$SwipeableItemWithActions$collapse$1.label -= Integer.MIN_VALUE;
            } else {
                swipeableItemWithActionsKt$SwipeableItemWithActions$collapse$1 = new SwipeableItemWithActionsKt$SwipeableItemWithActions$collapse$1(continuation);
            }
        } else {
            swipeableItemWithActionsKt$SwipeableItemWithActions$collapse$1 = new SwipeableItemWithActionsKt$SwipeableItemWithActions$collapse$1(continuation);
        }
        SwipeableItemWithActionsKt$SwipeableItemWithActions$collapse$1 swipeableItemWithActionsKt$SwipeableItemWithActions$collapse$2 = swipeableItemWithActionsKt$SwipeableItemWithActions$collapse$1;
        Object obj = swipeableItemWithActionsKt$SwipeableItemWithActions$collapse$2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = swipeableItemWithActionsKt$SwipeableItemWithActions$collapse$2.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Float fBoxFloat = Boxing.boxFloat(0.0f);
            swipeableItemWithActionsKt$SwipeableItemWithActions$collapse$2.L$0 = SpillingKt.nullOutSpilledVariable(animatable);
            swipeableItemWithActionsKt$SwipeableItemWithActions$collapse$2.L$1 = function0;
            swipeableItemWithActionsKt$SwipeableItemWithActions$collapse$2.label = 1;
            if (Animatable.animateTo$default(animatable, fBoxFloat, null, null, null, swipeableItemWithActionsKt$SwipeableItemWithActions$collapse$2, 14, null) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            function0 = (Function0) swipeableItemWithActionsKt$SwipeableItemWithActions$collapse$2.L$1;
            ResultKt.throwOnFailure(obj);
        }
        function0.invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SwipeableItemWithActions$lambda$8$0$0(MutableFloatState mutableFloatState, IntSize intSize) {
        mutableFloatState.setFloatValue((int) (intSize.m9599unboximpl() >> 32));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final IntOffset SwipeableItemWithActions$lambda$8$2$0(Animatable animatable, Density offset) {
        Intrinsics.checkNotNullParameter(offset, "$this$offset");
        return IntOffset.m9543boximpl(IntOffset.m9546constructorimpl(((long) MathKt.roundToInt(((Number) animatable.getValue()).floatValue())) << 32));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SwipeableItemWithActions$lambda$8$4(Function3 function3, final CoroutineScope coroutineScope, final Animatable animatable, final Function0 function0, final MutableFloatState mutableFloatState, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C123@4520L118,122@4473L166:SwipeableItemWithActions.kt#odpykx");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(936609745, i, -1, "com.cccis.cccone.app.ui.compose.component.SwipeableItemWithActions.<anonymous>.<anonymous> (SwipeableItemWithActions.kt:122)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, -1861165145, "CC(remember):SwipeableItemWithActions.kt#9igjgp");
            boolean zChangedInstance = composer.changedInstance(coroutineScope) | composer.changedInstance(animatable) | composer.changed(function0);
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.cccis.cccone.app.ui.compose.component.SwipeableItemWithActionsKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return SwipeableItemWithActionsKt.SwipeableItemWithActions$lambda$8$4$0$0(coroutineScope, animatable, function0, mutableFloatState);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            function3.invoke(ClickableKt.m1490clickableoSLSa3U$default(companion, false, null, null, null, (Function0) objRememberedValue, 15, null), composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SwipeableItemWithActions$lambda$8$4$0$0(CoroutineScope coroutineScope, Animatable animatable, Function0 function0, MutableFloatState mutableFloatState) {
        BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new SwipeableItemWithActionsKt$SwipeableItemWithActions$4$5$1$1$1(animatable, function0, mutableFloatState, null), 3, null);
        return Unit.INSTANCE;
    }

    public static final void Preview_SwipeableItemWithActions(Composer composer, final int i) {
        Composer composerStartRestartGroup = composer.startRestartGroup(-1139787638);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(Preview_SwipeableItemWithActions)136@4796L222:SwipeableItemWithActions.kt#odpykx");
        if (!composerStartRestartGroup.shouldExecute(i != 0, i & 1)) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1139787638, i, -1, "com.cccis.cccone.app.ui.compose.component.Preview_SwipeableItemWithActions (SwipeableItemWithActions.kt:135)");
            }
            SwipeableItemWithActions(ComposableSingletons$SwipeableItemWithActionsKt.INSTANCE.m10679getLambda$373188721$androidApp(), Modifier.INSTANCE, null, null, ComposableSingletons$SwipeableItemWithActionsKt.INSTANCE.getLambda$1880334484$androidApp(), composerStartRestartGroup, 24630, 12);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.SwipeableItemWithActionsKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SwipeableItemWithActionsKt.Preview_SwipeableItemWithActions$lambda$0(i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ActionsContent(final List<String> list, Composer composer, final int i) {
        int i2;
        Composer composer2;
        Composer composerStartRestartGroup = composer.startRestartGroup(2030832883);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(ActionsContent)N(actionTitles)151@5131L293:SwipeableItemWithActions.kt#odpykx");
        int i3 = 2;
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(list) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (!composerStartRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            composer2 = composerStartRestartGroup;
            composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2030832883, i2, -1, "com.cccis.cccone.app.ui.compose.component.ActionsContent (SwipeableItemWithActions.kt:150)");
            }
            Modifier modifierM1455backgroundbw27NRU$default = BackgroundKt.m1455backgroundbw27NRU$default(SizeKt.m2076height3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(65.0f)), ColorKt.getPrimaryBlue(), null, 2, null);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), Alignment.INSTANCE.getTop(), composerStartRestartGroup, 0);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM1455backgroundbw27NRU$default);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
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
            Updater.m5697setimpl(composerM5689constructorimpl, measurePolicyRowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5697setimpl(composerM5689constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m5693initimpl(composerM5689constructorimpl, Integer.valueOf(iHashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m5695reconcileimpl(composerM5689constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m5697setimpl(composerM5689constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1739650485, "C:SwipeableItemWithActions.kt#odpykx");
            composerStartRestartGroup.startReplaceGroup(1744997963);
            ComposerKt.sourceInformation(composerStartRestartGroup, "*153@5228L180");
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                Composer composer3 = composerStartRestartGroup;
                TextKt.m4297TextNvy7gAk((String) it.next(), PaddingKt.m2046paddingVpY3zN4$default(Modifier.INSTANCE, Dp.m9424constructorimpl(4.0f), 0.0f, i3, null), Color.INSTANCE.m6624getWhite0d7_KjU(), null, TextUnitKt.getSp(12), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer3, 25008, 0, 262120);
                composerStartRestartGroup = composer3;
                i3 = i3;
            }
            composer2 = composerStartRestartGroup;
            composer2.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.SwipeableItemWithActionsKt$$ExternalSyntheticLambda9
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SwipeableItemWithActionsKt.ActionsContent$lambda$1(list, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void RowContent(final List<String> list, Composer composer, final int i) {
        int i2;
        Composer composer2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-1578566960);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(RowContent)N(actionTitles)165@5497L343:SwipeableItemWithActions.kt#odpykx");
        int i3 = 2;
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(list) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (!composerStartRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            composer2 = composerStartRestartGroup;
            composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1578566960, i2, -1, "com.cccis.cccone.app.ui.compose.component.RowContent (SwipeableItemWithActions.kt:164)");
            }
            Modifier modifierM1455backgroundbw27NRU$default = BackgroundKt.m1455backgroundbw27NRU$default(SizeKt.m2076height3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(65.0f)), Color.INSTANCE.m6624getWhite0d7_KjU(), null, 2, null);
            Arrangement.HorizontalOrVertical spaceBetween = Arrangement.INSTANCE.getSpaceBetween();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(spaceBetween, Alignment.INSTANCE.getTop(), composerStartRestartGroup, 6);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM1455backgroundbw27NRU$default);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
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
            Updater.m5697setimpl(composerM5689constructorimpl, measurePolicyRowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5697setimpl(composerM5689constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m5693initimpl(composerM5689constructorimpl, Integer.valueOf(iHashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m5695reconcileimpl(composerM5689constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m5697setimpl(composerM5689constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -552672946, "C:SwipeableItemWithActions.kt#odpykx");
            composerStartRestartGroup.startReplaceGroup(674908904);
            ComposerKt.sourceInformation(composerStartRestartGroup, "*167@5644L180");
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                Composer composer3 = composerStartRestartGroup;
                TextKt.m4297TextNvy7gAk((String) it.next(), PaddingKt.m2046paddingVpY3zN4$default(Modifier.INSTANCE, Dp.m9424constructorimpl(8.0f), 0.0f, i3, null), Color.INSTANCE.m6613getBlack0d7_KjU(), null, TextUnitKt.getSp(14), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer3, 25008, 0, 262120);
                composerStartRestartGroup = composer3;
                i3 = i3;
            }
            composer2 = composerStartRestartGroup;
            composer2.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.SwipeableItemWithActionsKt$$ExternalSyntheticLambda8
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SwipeableItemWithActionsKt.RowContent$lambda$1(list, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Lifecycle.State SwipeableItemWithActions$lambda$6(State<? extends Lifecycle.State> state) {
        return state.getValue();
    }
}
