package com.cccis.cccone.views.home.timeclock.punchFlow;

import android.util.LruCache;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.lazy.LazyDslKt;
import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.foundation.text.BasicTextFieldKt;
import androidx.compose.foundation.text.KeyboardActions;
import androidx.compose.foundation.text.KeyboardOptions;
import androidx.compose.material3.CardDefaults;
import androidx.compose.material3.CardKt;
import androidx.compose.material3.ChipKt;
import androidx.compose.material3.DividerKt;
import androidx.compose.material3.FilterChipDefaults;
import androidx.compose.material3.IconButtonKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.SelectableChipColors;
import androidx.compose.material3.TextKt;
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
import androidx.compose.runtime.SnapshotMutationPolicy;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.focus.FocusChangedModifierKt;
import androidx.compose.ui.focus.FocusRequester;
import androidx.compose.ui.focus.FocusRequesterModifierKt;
import androidx.compose.ui.focus.FocusState;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.ImageBitmap;
import androidx.compose.ui.graphics.RectangleShapeKt;
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.graphics.painter.Painter;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.input.pointer.PointerInputScope;
import androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.res.PainterResources_androidKt;
import androidx.compose.ui.semantics.SemanticsModifierKt;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.ui.text.PlatformTextStyle;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontSynthesis;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.input.KeyboardType;
import androidx.compose.ui.text.input.PlatformImeOptions;
import androidx.compose.ui.text.input.VisualTransformation;
import androidx.compose.ui.text.intl.LocaleList;
import androidx.compose.ui.text.style.BaselineShift;
import androidx.compose.ui.text.style.LineHeightStyle;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextGeometricTransform;
import androidx.compose.ui.text.style.TextIndent;
import androidx.compose.ui.text.style.TextMotion;
import androidx.compose.ui.text.style.TextOverflow;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.IntSize;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.constraintlayout.compose.ConstrainedLayoutReference;
import androidx.constraintlayout.compose.ConstraintLayoutScope;
import androidx.constraintlayout.compose.ConstraintSetForInlineDsl;
import androidx.constraintlayout.compose.Measurer2;
import androidx.constraintlayout.compose.ToolingUtilsKt;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.compose.FlowExtKt;
import androidx.profileinstaller.ProfileVerifier;
import com.cccis.cccone.R;
import com.cccis.cccone.app.camera.fusionai.dataDetectors.PaddleTextPredictor;
import com.cccis.cccone.app.ui.compose.component.CCCDefaultButtonKt;
import com.cccis.cccone.app.ui.compose.compositionLocal.LocalAppDialogCompositionKt;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockPunch.roClockIn.ImageLoadState;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockPunch.roClockIn.MaxSelectedRepairOrdersReachedException;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockPunch.roClockIn.RepairOrderFilterModel;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockPunch.roClockIn.TimeClockRepairOrderModel;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockPunch.roClockIn.TimeClockRepairOrderViewModel;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockPunch.roClockIn.TimeClockSelectRepairOrderModel;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockPunch.roClockIn.TimeClockSelectRepairOrderViewModel;
import com.cccis.framework.ui.android.ApplicationDialog;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KFunction;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: TimeClockSelectRepairOrderView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001aU\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00070\r2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00070\r2\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00070\r2\b\b\u0002\u0010\u0010\u001a\u00020\u0011H\u0001¢\u0006\u0002\u0010\u0012\u001a)\u0010\u0018\u001a\u00020\u00072\u0006\u0010\u0019\u001a\u00020\u001a2\u0012\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u001d0\u001cH\u0001¢\u0006\u0002\u0010\u001e\"\u0010\u0010\u0000\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0002\"\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0013\u001a\u00020\u0014X\u0082T¢\u0006\u0002\n\u0000\"\u001a\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00170\u0016X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001f²\u0006\n\u0010 \u001a\u00020!X\u008a\u0084\u0002²\u0006\n\u0010 \u001a\u00020\"X\u008a\u0084\u0002²\u0006\f\u0010#\u001a\u0004\u0018\u00010\u0017X\u008a\u008e\u0002"}, d2 = {"photoWellBg", "Landroidx/compose/ui/graphics/Color;", "J", "FILTER_ASSIGNED_TO_ME", "", "FILTER_RESUME_LAST_ROS", "TimeClockSelectRepairOrderView", "", "modifier", "Landroidx/compose/ui/Modifier;", "viewModel", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockPunch/roClockIn/TimeClockSelectRepairOrderViewModel;", "onBack", "Lkotlin/Function0;", "onContinue", "onOpenVinScanner", "unassignedWorkAccess", "Lcom/cccis/cccone/views/home/timeclock/punchFlow/UnassignedWorkAccess;", "(Landroidx/compose/ui/Modifier;Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockPunch/roClockIn/TimeClockSelectRepairOrderViewModel;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lcom/cccis/cccone/views/home/timeclock/punchFlow/UnassignedWorkAccess;Landroidx/compose/runtime/Composer;II)V", "MAX_CACHED_REPAIR_ORDER_IMAGES", "", "imageCache", "Landroid/util/LruCache;", "Landroidx/compose/ui/graphics/ImageBitmap;", "TimeClockRepairOrderRow", "rowViewModel", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockPunch/roClockIn/TimeClockRepairOrderViewModel;", "onSelectionChange", "Lkotlin/Function1;", "", "(Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockPunch/roClockIn/TimeClockRepairOrderViewModel;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "androidApp", "model", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockPunch/roClockIn/TimeClockSelectRepairOrderModel;", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockPunch/roClockIn/TimeClockRepairOrderModel;", "photo"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class TimeClockSelectRepairOrderViewKt {
    private static final String FILTER_ASSIGNED_TO_ME = "assignedToMe";
    private static final String FILTER_RESUME_LAST_ROS = "resumeLastROs";
    private static final int MAX_CACHED_REPAIR_ORDER_IMAGES = 50;
    private static final long photoWellBg = ColorKt.Color(4293914607L);
    private static final LruCache<String, ImageBitmap> imageCache = new LruCache<>(50);

    static final Unit TimeClockRepairOrderRow$lambda$7(TimeClockRepairOrderViewModel timeClockRepairOrderViewModel, Function1 function1, int i, Composer composer, int i2) {
        TimeClockRepairOrderRow(timeClockRepairOrderViewModel, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit TimeClockSelectRepairOrderView$lambda$7(Modifier modifier, TimeClockSelectRepairOrderViewModel timeClockSelectRepairOrderViewModel, Function0 function0, Function0 function1, Function0 function2, UnassignedWorkAccess unassignedWorkAccess, int i, int i2, Composer composer, int i3) {
        TimeClockSelectRepairOrderView(modifier, timeClockSelectRepairOrderViewModel, function0, function1, function2, unassignedWorkAccess, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x021a  */
    /* JADX WARN: Code duplicated, block: B:110:0x0259  */
    /* JADX WARN: Code duplicated, block: B:114:0x02ca  */
    /* JADX WARN: Code duplicated, block: B:117:0x02d6  */
    /* JADX WARN: Code duplicated, block: B:118:0x02da  */
    /* JADX WARN: Code duplicated, block: B:121:0x036f  */
    /* JADX WARN: Code duplicated, block: B:124:0x037b  */
    /* JADX WARN: Code duplicated, block: B:125:0x037f  */
    /* JADX WARN: Code duplicated, block: B:128:0x0419  */
    /* JADX WARN: Code duplicated, block: B:131:0x0425  */
    /* JADX WARN: Code duplicated, block: B:132:0x0429  */
    /* JADX WARN: Code duplicated, block: B:135:0x0530  */
    /* JADX WARN: Code duplicated, block: B:138:0x053c  */
    /* JADX WARN: Code duplicated, block: B:139:0x0540  */
    /* JADX WARN: Code duplicated, block: B:142:0x06d9  */
    /* JADX WARN: Code duplicated, block: B:145:0x06e5  */
    /* JADX WARN: Code duplicated, block: B:146:0x06e9  */
    /* JADX WARN: Code duplicated, block: B:149:0x07ce  */
    /* JADX WARN: Code duplicated, block: B:151:0x083c  */
    /* JADX WARN: Code duplicated, block: B:154:0x0848  */
    /* JADX WARN: Code duplicated, block: B:155:0x084c  */
    /* JADX WARN: Code duplicated, block: B:159:0x08b7  */
    /* JADX WARN: Code duplicated, block: B:161:0x08c7  */
    /* JADX WARN: Code duplicated, block: B:162:0x08cc  */
    /* JADX WARN: Code duplicated, block: B:165:0x0972  */
    /* JADX WARN: Code duplicated, block: B:166:0x0975  */
    /* JADX WARN: Code duplicated, block: B:173:0x09a2  */
    /* JADX WARN: Code duplicated, block: B:176:0x0a24  */
    /* JADX WARN: Code duplicated, block: B:179:0x0a3d  */
    /* JADX WARN: Code duplicated, block: B:180:0x0a96  */
    /* JADX WARN: Code duplicated, block: B:183:0x0b2d  */
    /* JADX WARN: Code duplicated, block: B:186:0x0b39  */
    /* JADX WARN: Code duplicated, block: B:187:0x0b3d  */
    /* JADX WARN: Code duplicated, block: B:192:0x0bc0  */
    /* JADX WARN: Code duplicated, block: B:195:0x0c30  */
    /* JADX WARN: Code duplicated, block: B:198:0x0c86  */
    /* JADX WARN: Code duplicated, block: B:201:0x0c92  */
    /* JADX WARN: Code duplicated, block: B:202:0x0c96  */
    /* JADX WARN: Code duplicated, block: B:205:0x0d0b  */
    /* JADX WARN: Code duplicated, block: B:212:0x0d1f  */
    /* JADX WARN: Code duplicated, block: B:215:0x0d82  */
    /* JADX WARN: Code duplicated, block: B:217:0x0d8c  */
    /* JADX WARN: Code duplicated, block: B:220:0x0d9a  */
    /* JADX WARN: Code duplicated, block: B:228:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:47:0x009a A[PHI: r12
  0x009a: PHI (r12v49 int) = (r12v0 int), (r12v7 int), (r12v8 int) binds: [B:46:0x0098, B:56:0x00b3, B:55:0x00b1] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:48:0x009c  */
    /* JADX WARN: Code duplicated, block: B:50:0x009f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:51:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:52:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:55:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:56:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:59:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:60:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:63:0x00cc A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:64:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:65:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:68:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:70:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:72:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:74:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:75:0x0101  */
    /* JADX WARN: Code duplicated, block: B:78:0x0109  */
    /* JADX WARN: Code duplicated, block: B:81:0x0159  */
    /* JADX WARN: Code duplicated, block: B:84:0x017d  */
    /* JADX WARN: Code duplicated, block: B:87:0x019f  */
    /* JADX WARN: Code duplicated, block: B:88:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:93:0x01be  */
    /* JADX WARN: Code duplicated, block: B:98:0x0210  */
    public static final void TimeClockSelectRepairOrderView(Modifier modifier, final TimeClockSelectRepairOrderViewModel viewModel, final Function0<Unit> onBack, Function0<Unit> function0, Function0<Unit> function1, UnassignedWorkAccess unassignedWorkAccess, Composer composer, final int i, final int i2) {
        final Modifier modifier2;
        int i3;
        final Function0<Unit> function2;
        int i4;
        int i5;
        int iOrdinal;
        boolean z;
        final TimeClockSelectRepairOrderViewModel timeClockSelectRepairOrderViewModel;
        Composer composer2;
        final UnassignedWorkAccess unassignedWorkAccess2;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Modifier.Companion companion;
        Function0<Unit> function3;
        UnassignedWorkAccess unassignedWorkAccess3;
        State stateCollectAsStateWithLifecycle;
        Object objRememberedValue;
        Object objRememberedValue2;
        int i6;
        boolean z2;
        boolean zChanged;
        TimeClockSelectRepairOrderViewKt$TimeClockSelectRepairOrderView$2$1 timeClockSelectRepairOrderViewKt$TimeClockSelectRepairOrderView$2$1RememberedValue;
        UnassignedWorkAccess unassignedWorkAccess4;
        boolean zChanged2;
        Object objRememberedValue3;
        List<Long> filteredRepairOrderIds;
        Set set;
        final List list;
        Function0<ComposeUiNode> constructor;
        Function0<ComposeUiNode> constructor2;
        Function0<ComposeUiNode> constructor3;
        Function0<ComposeUiNode> constructor4;
        String str;
        Function0<ComposeUiNode> constructor5;
        int i7;
        ApplicationDialog applicationDialog;
        TimeClockSelectRepairOrderViewModel timeClockSelectRepairOrderViewModel2;
        int i8;
        State state;
        Composer composer3;
        float f;
        float f2;
        int i9;
        State state2;
        ApplicationDialog applicationDialog2;
        UnassignedWorkAccess unassignedWorkAccess5;
        String str2;
        String str3;
        final ApplicationDialog applicationDialog3;
        Function0<ComposeUiNode> constructor6;
        boolean zChangedInstance;
        Object objRememberedValue4;
        TimeClockSelectRepairOrderViewKt$TimeClockSelectRepairOrderView$3$2$2$1 timeClockSelectRepairOrderViewKt$TimeClockSelectRepairOrderView$3$2$2$1RememberedValue;
        Function0<ComposeUiNode> constructor7;
        boolean zChangedInstance2;
        Object objRememberedValue5;
        Function0<ComposeUiNode> constructor8;
        RepairOrderFilterModel activeFilter;
        String id;
        final State state3;
        int i10;
        final ApplicationDialog applicationDialog4;
        Composer composer4;
        boolean z3;
        boolean zChanged3;
        Object obj;
        UnassignedWorkAccess unassignedWorkAccess6;
        State state4;
        Object objRememberedValue6;
        final Function0<Unit> onContinue = function0;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(onBack, "onBack");
        Intrinsics.checkNotNullParameter(onContinue, "onContinue");
        Composer composerStartRestartGroup = composer.startRestartGroup(-1956321862);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(TimeClockSelectRepairOrderView)N(modifier,viewModel,onBack,onContinue,onOpenVinScanner,unassignedWorkAccess)103@5112L2,106@5231L29,108@5334L7,109@5367L29,111@5467L46,114@5639L149,114@5571L217,121@5884L254,128@6144L10738:TimeClockSelectRepairOrderView.kt#7hypj7");
        int i11 = i2 & 1;
        if (i11 != 0) {
            i3 = i | 6;
            modifier2 = modifier;
        } else if ((i & 6) == 0) {
            modifier2 = modifier;
            i3 = (composerStartRestartGroup.changed(modifier2) ? 4 : 2) | i;
        } else {
            modifier2 = modifier;
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(viewModel) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(onBack) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(onContinue) ? 2048 : 1024;
        }
        int i12 = i2 & 16;
        if (i12 == 0) {
            if ((i & 24576) == 0) {
                function2 = function1;
                i3 |= composerStartRestartGroup.changedInstance(function2) ? 16384 : 8192;
            }
            i4 = i2 & 32;
            i5 = ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
            if (i4 == 0) {
                i3 |= i5;
            } else if ((196608 & i) == 0) {
                if (unassignedWorkAccess == null) {
                    iOrdinal = -1;
                } else {
                    iOrdinal = unassignedWorkAccess.ordinal();
                }
                if (composerStartRestartGroup.changed(iOrdinal)) {
                    i5 = 131072;
                } else {
                    i5 = 65536;
                }
                i3 |= i5;
            }
            if ((74899 & i3) != 74898) {
                z = true;
            } else {
                z = false;
            }
            if (composerStartRestartGroup.shouldExecute(z, i3 & 1)) {
                if (i11 != 0) {
                    companion = Modifier.INSTANCE;
                } else {
                    companion = modifier2;
                }
                if (i12 != 0) {
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1170372988, "CC(remember):TimeClockSelectRepairOrderView.kt#9igjgp");
                    objRememberedValue6 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue6 = new Function0() { // from class: com.cccis.cccone.views.home.timeclock.punchFlow.TimeClockSelectRepairOrderViewKt$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    function3 = (Function0) objRememberedValue6;
                } else {
                    function3 = function2;
                }
                if (i4 != 0) {
                    unassignedWorkAccess3 = UnassignedWorkAccess.Allowed;
                } else {
                    unassignedWorkAccess3 = unassignedWorkAccess;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1956321862, i3, -1, "com.cccis.cccone.views.home.timeclock.punchFlow.TimeClockSelectRepairOrderView (TimeClockSelectRepairOrderView.kt:105)");
                }
                stateCollectAsStateWithLifecycle = FlowExtKt.collectAsStateWithLifecycle(viewModel.getModel(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, composerStartRestartGroup, 0, 7);
                final String searchTerm = TimeClockSelectRepairOrderView$lambda$1(stateCollectAsStateWithLifecycle).getSearchTerm();
                ProvidableCompositionLocal<ApplicationDialog> localAppDialog = LocalAppDialogCompositionKt.getLocalAppDialog();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                Object objConsume = composerStartRestartGroup.consume(localAppDialog);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ApplicationDialog applicationDialog5 = (ApplicationDialog) objConsume;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1170381175, "CC(remember):TimeClockSelectRepairOrderView.kt#9igjgp");
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new FocusRequester();
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                final FocusRequester focusRequester = (FocusRequester) objRememberedValue;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1170384392, "CC(remember):TimeClockSelectRepairOrderView.kt#9igjgp");
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                final String str4 = "All Workfiles";
                if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("All Workfiles", null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                final MutableState mutableState = (MutableState) objRememberedValue2;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                RepairOrderFilterModel activeFilter2 = TimeClockSelectRepairOrderView$lambda$1(stateCollectAsStateWithLifecycle).getActiveFilter();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1170389999, "CC(remember):TimeClockSelectRepairOrderView.kt#9igjgp");
                i6 = 458752 & i3;
                if (i6 == 131072) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                zChanged = z2 | composerStartRestartGroup.changed(stateCollectAsStateWithLifecycle) | composerStartRestartGroup.changedInstance(viewModel);
                timeClockSelectRepairOrderViewKt$TimeClockSelectRepairOrderView$2$1RememberedValue = composerStartRestartGroup.rememberedValue();
                if (zChanged || timeClockSelectRepairOrderViewKt$TimeClockSelectRepairOrderView$2$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                    timeClockSelectRepairOrderViewKt$TimeClockSelectRepairOrderView$2$1RememberedValue = new TimeClockSelectRepairOrderViewKt$TimeClockSelectRepairOrderView$2$1(unassignedWorkAccess3, viewModel, stateCollectAsStateWithLifecycle, null);
                    composerStartRestartGroup.updateRememberedValue(timeClockSelectRepairOrderViewKt$TimeClockSelectRepairOrderView$2$1RememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                int i13 = i3 >> 12;
                Modifier modifier3 = companion;
                int i14 = i3;
                UnassignedWorkAccess unassignedWorkAccess7 = unassignedWorkAccess3;
                EffectsKt.LaunchedEffect(viewModel, unassignedWorkAccess7, activeFilter2, (Function2) timeClockSelectRepairOrderViewKt$TimeClockSelectRepairOrderView$2$1RememberedValue, composerStartRestartGroup, ((i3 >> 3) & 14) | (i13 & 112));
                unassignedWorkAccess4 = unassignedWorkAccess7;
                List<Long> filteredRepairOrderIds2 = TimeClockSelectRepairOrderView$lambda$1(stateCollectAsStateWithLifecycle).getFilteredRepairOrderIds();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1170397944, "CC(remember):TimeClockSelectRepairOrderView.kt#9igjgp");
                zChanged2 = composerStartRestartGroup.changed(filteredRepairOrderIds2) | composerStartRestartGroup.changed(viewModel);
                objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                if (zChanged2 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    filteredRepairOrderIds = TimeClockSelectRepairOrderView$lambda$1(stateCollectAsStateWithLifecycle).getFilteredRepairOrderIds();
                    if (filteredRepairOrderIds != null || (set = CollectionsKt.toSet(filteredRepairOrderIds)) == null) {
                        objRememberedValue3 = viewModel.getRepairOrderViewModelList();
                    } else {
                        List<TimeClockRepairOrderViewModel> repairOrderViewModelList = viewModel.getRepairOrderViewModelList();
                        ArrayList arrayList = new ArrayList();
                        for (Object obj2 : repairOrderViewModelList) {
                            if (set.contains(Long.valueOf(((TimeClockRepairOrderViewModel) obj2).getId()))) {
                                arrayList.add(obj2);
                            }
                        }
                        objRememberedValue3 = arrayList;
                    }
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                }
                list = (List) objRememberedValue3;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                Modifier modifierM1455backgroundbw27NRU$default = BackgroundKt.m1455backgroundbw27NRU$default(SizeKt.fillMaxSize$default(modifier3, 0.0f, 1, null), Color.INSTANCE.m6624getWhite0d7_KjU(), null, 2, null);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM1455backgroundbw27NRU$default);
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
                Updater.m5697setimpl(composerM5689constructorimpl, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m5697setimpl(composerM5689constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m5693initimpl(composerM5689constructorimpl, Integer.valueOf(iHashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m5695reconcileimpl(composerM5689constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m5697setimpl(composerM5689constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -295805753, "C133@6260L8708,320@14978L56,322@15044L1832:TimeClockSelectRepairOrderView.kt#7hypj7");
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                Modifier.Companion companion2 = Modifier.INSTANCE;
                MeasurePolicy measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion2);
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
                Updater.m5697setimpl(composerM5689constructorimpl2, measurePolicyColumnMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m5697setimpl(composerM5689constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m5693initimpl(composerM5689constructorimpl2, Integer.valueOf(iHashCode2), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m5695reconcileimpl(composerM5689constructorimpl2, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m5697setimpl(composerM5689constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 238484208, "C134@6281L483,148@6777L1272,180@8062L66,182@8142L6816:TimeClockSelectRepairOrderView.kt#7hypj7");
                Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                Alignment.Horizontal centerHorizontally = Alignment.INSTANCE.getCenterHorizontally();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                MeasurePolicy measurePolicyColumnMeasurePolicy3 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), centerHorizontally, composerStartRestartGroup, 48);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                int iHashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap3 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierFillMaxWidth$default);
                constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composerStartRestartGroup.startReusableNode();
                if (composerStartRestartGroup.getInserting()) {
                    composerStartRestartGroup.createNode(constructor3);
                } else {
                    composerStartRestartGroup.useNode();
                }
                Composer composerM5689constructorimpl3 = Updater.m5689constructorimpl(composerStartRestartGroup);
                Updater.m5697setimpl(composerM5689constructorimpl3, measurePolicyColumnMeasurePolicy3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m5697setimpl(composerM5689constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m5693initimpl(composerM5689constructorimpl3, Integer.valueOf(iHashCode3), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m5695reconcileimpl(composerM5689constructorimpl3, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m5697setimpl(composerM5689constructorimpl3, modifierMaterializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance3 = ColumnScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -92282676, "C138@6431L30,139@6478L226,146@6721L29:TimeClockSelectRepairOrderView.kt#7hypj7");
                SpacerKt.Spacer(SizeKt.m2076height3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(10.0f)), composerStartRestartGroup, 6);
                BoxKt.Box(BackgroundKt.m1455backgroundbw27NRU$default(SizeKt.m2095width3ABfNKs(SizeKt.m2076height3ABfNKs(ClipKt.clip(Modifier.INSTANCE, RoundedCornerShapeKt.getCircleShape()), Dp.m9424constructorimpl(5.0f)), Dp.m9424constructorimpl(45.0f)), com.cccis.cccone.app.ui.compose.theme.ColorKt.getGrey62(), null, 2, null), composerStartRestartGroup, 0);
                SpacerKt.Spacer(SizeKt.m2076height3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(4.0f)), composerStartRestartGroup, 6);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composerStartRestartGroup.endNode();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                Modifier modifierM2076height3ABfNKs = SizeKt.m2076height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m9424constructorimpl(44.0f));
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                int iHashCode4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap4 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier4 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM2076height3ABfNKs);
                constructor4 = ComposeUiNode.INSTANCE.getConstructor();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composerStartRestartGroup.startReusableNode();
                if (composerStartRestartGroup.getInserting()) {
                    composerStartRestartGroup.createNode(constructor4);
                } else {
                    composerStartRestartGroup.useNode();
                }
                Composer composerM5689constructorimpl4 = Updater.m5689constructorimpl(composerStartRestartGroup);
                Updater.m5697setimpl(composerM5689constructorimpl4, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m5697setimpl(composerM5689constructorimpl4, currentCompositionLocalMap4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m5693initimpl(composerM5689constructorimpl4, Integer.valueOf(iHashCode4), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m5695reconcileimpl(composerM5689constructorimpl4, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m5697setimpl(composerM5689constructorimpl4, modifierMaterializeModifier4, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1694764534, "C153@6910L377,161@7304L264,168@7585L450:TimeClockSelectRepairOrderView.kt#7hypj7");
                str = "CC(remember):TimeClockSelectRepairOrderView.kt#9igjgp";
                IconButtonKt.IconButton(onBack, boxScopeInstance.align(Modifier.INSTANCE, Alignment.INSTANCE.getCenterStart()), false, null, null, null, ComposableSingletons$TimeClockSelectRepairOrderViewKt.INSTANCE.m11041getLambda$940175574$androidApp(), composerStartRestartGroup, ((i14 >> 6) & 14) | 1572864, 60);
                TextKt.m4297TextNvy7gAk("Select ROs to clock-in", boxScopeInstance.align(Modifier.INSTANCE, Alignment.INSTANCE.getCenter()), com.cccis.cccone.app.ui.compose.theme.ColorKt.getSecondaryText(), null, TextUnitKt.getSp(16), null, FontWeight.INSTANCE.getMedium(), null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composerStartRestartGroup, 1597830, 0, 262056);
                Function0<Unit> function4 = function3;
                IconButtonKt.IconButton(function4, boxScopeInstance.align(Modifier.INSTANCE, Alignment.INSTANCE.getCenterEnd()), false, null, null, null, ComposableSingletons$TimeClockSelectRepairOrderViewKt.INSTANCE.getLambda$613123859$androidApp(), composerStartRestartGroup, (i13 & 14) | 1572864, 60);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composerStartRestartGroup.endNode();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                DividerKt.m3624HorizontalDivider9IZ8Weo(Modifier.INSTANCE, Dp.m9424constructorimpl(1.0f), com.cccis.cccone.app.ui.compose.theme.ColorKt.getDividerGrey(), composerStartRestartGroup, PaddleTextPredictor.VOCAB_SIZE, 0);
                Modifier modifierM2047paddingqDBjuR0 = PaddingKt.m2047paddingqDBjuR0(Modifier.INSTANCE, Dp.m9424constructorimpl(20.0f), Dp.m9424constructorimpl(20.0f), Dp.m9424constructorimpl(20.0f), Dp.m9424constructorimpl(10.0f));
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                MeasurePolicy measurePolicyColumnMeasurePolicy4 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                int iHashCode5 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap5 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier5 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM2047paddingqDBjuR0);
                constructor5 = ComposeUiNode.INSTANCE.getConstructor();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composerStartRestartGroup.startReusableNode();
                if (composerStartRestartGroup.getInserting()) {
                    composerStartRestartGroup.createNode(constructor5);
                } else {
                    composerStartRestartGroup.useNode();
                }
                Composer composerM5689constructorimpl5 = Updater.m5689constructorimpl(composerStartRestartGroup);
                Updater.m5697setimpl(composerM5689constructorimpl5, measurePolicyColumnMeasurePolicy4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m5697setimpl(composerM5689constructorimpl5, currentCompositionLocalMap5, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m5693initimpl(composerM5689constructorimpl5, Integer.valueOf(iHashCode5), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m5695reconcileimpl(composerM5689constructorimpl5, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m5697setimpl(composerM5689constructorimpl5, modifierMaterializeModifier5, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance4 = ColumnScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -508831073, "C194@8549L6,195@8608L19,196@8646L2924,190@8381L3189:TimeClockSelectRepairOrderView.kt#7hypj7");
                i7 = i6;
                applicationDialog = applicationDialog5;
                timeClockSelectRepairOrderViewModel2 = viewModel;
                i8 = i14;
                state = stateCollectAsStateWithLifecycle;
                CardKt.Card(SizeKt.m2076height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m9424constructorimpl(40.0f)), MaterialTheme.INSTANCE.getShapes(composerStartRestartGroup, MaterialTheme.$stable).getSmall(), null, CardDefaults.INSTANCE.m3370cardElevationaqJV_2Y(Dp.m9424constructorimpl(4.0f), 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, composerStartRestartGroup, (CardDefaults.$stable << 18) | 6, 62), null, ComposableLambdaKt.rememberComposableLambda(1801429647, true, new Function3() { // from class: com.cccis.cccone.views.home.timeclock.punchFlow.TimeClockSelectRepairOrderViewKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj3, Object obj4, Object obj5) {
                        return TimeClockSelectRepairOrderViewKt.TimeClockSelectRepairOrderView$lambda$6$0$2$0(focusRequester, viewModel, mutableState, str4, searchTerm, (ColumnScope) obj3, (Composer) obj4, ((Integer) obj5).intValue());
                    }
                }, composerStartRestartGroup, 54), composerStartRestartGroup, 196614, 20);
                composer3 = composerStartRestartGroup;
                f = 12.0f;
                if (TimeClockSelectRepairOrderView$lambda$1(state).getAvailableFilters().isEmpty()) {
                    f2 = 12.0f;
                    i9 = i8;
                    state2 = state;
                    applicationDialog2 = applicationDialog;
                    unassignedWorkAccess5 = unassignedWorkAccess4;
                    str2 = str;
                    str3 = "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp";
                    composer3.startReplaceGroup(-502888095);
                    composer3.endReplaceGroup();
                } else {
                    composer3.startReplaceGroup(-505701500);
                    ComposerKt.sourceInformation(composer3, "259@11650L2909");
                    Arrangement.HorizontalOrVertical horizontalOrVerticalM1914spacedBy0680j_4 = Arrangement.INSTANCE.m1914spacedBy0680j_4(Dp.m9424constructorimpl(8.0f));
                    Modifier modifierM2048paddingqDBjuR0$default = PaddingKt.m2048paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m9424constructorimpl(12.0f), 0.0f, 0.0f, 13, null);
                    ComposerKt.sourceInformationMarkerStart(composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                    MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(horizontalOrVerticalM1914spacedBy0680j_4, Alignment.INSTANCE.getTop(), composer3, 6);
                    ComposerKt.sourceInformationMarkerStart(composer3, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                    int iHashCode6 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer3, 0));
                    CompositionLocalMap currentCompositionLocalMap6 = composer3.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier6 = ComposedModifierKt.materializeModifier(composer3, modifierM2048paddingqDBjuR0$default);
                    constructor8 = ComposeUiNode.INSTANCE.getConstructor();
                    str3 = "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp";
                    ComposerKt.sourceInformationMarkerStart(composer3, -553112988, str3);
                    if (!(composer3.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composer3.startReusableNode();
                    if (composer3.getInserting()) {
                        composer3.createNode(constructor8);
                    } else {
                        composer3.useNode();
                    }
                    Composer composerM5689constructorimpl6 = Updater.m5689constructorimpl(composer3);
                    Updater.m5697setimpl(composerM5689constructorimpl6, measurePolicyRowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m5697setimpl(composerM5689constructorimpl6, currentCompositionLocalMap6, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Updater.m5693initimpl(composerM5689constructorimpl6, Integer.valueOf(iHashCode6), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                    Updater.m5695reconcileimpl(composerM5689constructorimpl6, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                    Updater.m5697setimpl(composerM5689constructorimpl6, modifierMaterializeModifier6, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                    RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composer3, -2047604831, "C:TimeClockSelectRepairOrderView.kt#7hypj7");
                    composer3.startReplaceGroup(-1312977045);
                    ComposerKt.sourceInformation(composer3, "*290@13614L325,296@14001L412,268@12166L1101,287@13309L39,266@12061L2450");
                    for (final RepairOrderFilterModel repairOrderFilterModel : TimeClockSelectRepairOrderView$lambda$1(state).getAvailableFilters()) {
                        activeFilter = TimeClockSelectRepairOrderView$lambda$1(state).getActiveFilter();
                        if (activeFilter != null) {
                            id = activeFilter.getId();
                        } else {
                            id = null;
                        }
                        boolean zAreEqual = Intrinsics.areEqual(id, repairOrderFilterModel.getId());
                        int i15 = i8;
                        state3 = state;
                        i10 = i7;
                        applicationDialog4 = applicationDialog;
                        composer4 = composer3;
                        SelectableChipColors selectableChipColorsM3684filterChipColorsXqyqHi0 = FilterChipDefaults.INSTANCE.m3684filterChipColorsXqyqHi0(Color.INSTANCE.m6624getWhite0d7_KjU(), com.cccis.cccone.app.ui.compose.theme.ColorKt.getSecondaryText(), 0L, 0L, 0L, 0L, 0L, Color.INSTANCE.m6624getWhite0d7_KjU(), 0L, com.cccis.cccone.app.ui.compose.theme.ColorKt.getPrimaryBlue(), 0L, 0L, composer4, 817889334, FilterChipDefaults.$stable << 6, 3452);
                        BorderStroke borderStrokeM3683filterChipBorder_7El2pE = FilterChipDefaults.INSTANCE.m3683filterChipBorder_7El2pE(true, zAreEqual, com.cccis.cccone.app.ui.compose.theme.ColorKt.getDividerGrey(), com.cccis.cccone.app.ui.compose.theme.ColorKt.getPrimaryBlue(), 0L, 0L, Dp.m9424constructorimpl(1.0f), Dp.m9424constructorimpl(1.0f), composer4, (FilterChipDefaults.$stable << 24) | 14159238, 48);
                        RoundedCornerShape roundedCornerShapeM2352RoundedCornerShape0680j_4 = RoundedCornerShapeKt.m2352RoundedCornerShape0680j_4(Dp.m9424constructorimpl(16.0f));
                        String str5 = str;
                        ComposerKt.sourceInformationMarkerStart(composer4, -1403006976, str5);
                        boolean zChangedInstance3 = composer4.changedInstance(repairOrderFilterModel);
                        float f3 = f;
                        if (i10 == 131072) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        zChanged3 = zChangedInstance3 | z3 | composer4.changed(state3) | composer4.changedInstance(applicationDialog4) | composer4.changedInstance(timeClockSelectRepairOrderViewModel2);
                        Object objRememberedValue7 = composer4.rememberedValue();
                        if (!zChanged3 || objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                            final UnassignedWorkAccess unassignedWorkAccess8 = unassignedWorkAccess4;
                            obj = new Function0() { // from class: com.cccis.cccone.views.home.timeclock.punchFlow.TimeClockSelectRepairOrderViewKt$$ExternalSyntheticLambda4
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return TimeClockSelectRepairOrderViewKt.TimeClockSelectRepairOrderView$lambda$6$0$2$1$0$0$0(repairOrderFilterModel, unassignedWorkAccess8, applicationDialog4, viewModel, state3);
                                }
                            };
                            unassignedWorkAccess6 = unassignedWorkAccess8;
                            state4 = state3;
                            composer4.updateRememberedValue(obj);
                        } else {
                            state4 = state3;
                            obj = objRememberedValue7;
                            unassignedWorkAccess6 = unassignedWorkAccess4;
                        }
                        ComposerKt.sourceInformationMarkerEnd(composer4);
                        str = str5;
                        ChipKt.FilterChip(zAreEqual, (Function0) obj, ComposableLambdaKt.rememberComposableLambda(-1681355738, true, new Function2() { // from class: com.cccis.cccone.views.home.timeclock.punchFlow.TimeClockSelectRepairOrderViewKt$$ExternalSyntheticLambda5
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj3, Object obj4) {
                                return TimeClockSelectRepairOrderViewKt.TimeClockSelectRepairOrderView$lambda$6$0$2$1$0$1(repairOrderFilterModel, (Composer) obj3, ((Integer) obj4).intValue());
                            }
                        }, composer4, 54), null, false, null, null, roundedCornerShapeM2352RoundedCornerShape0680j_4, selectableChipColorsM3684filterChipColorsXqyqHi0, null, borderStrokeM3683filterChipBorder_7El2pE, null, composer4, 384, 0, 2680);
                        unassignedWorkAccess4 = unassignedWorkAccess6;
                        applicationDialog = applicationDialog4;
                        i8 = i15;
                        i7 = i10;
                        composer3 = composer4;
                        state = state4;
                        timeClockSelectRepairOrderViewModel2 = viewModel;
                        f = f3;
                    }
                    f2 = f;
                    i9 = i8;
                    state2 = state;
                    applicationDialog2 = applicationDialog;
                    unassignedWorkAccess5 = unassignedWorkAccess4;
                    str2 = str;
                    composer3.endReplaceGroup();
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    composer3.endReplaceGroup();
                }
                if (unassignedWorkAccess5 == UnassignedWorkAccess.Restricted) {
                    composer3.startReplaceGroup(-502781176);
                    ComposerKt.sourceInformation(composer3, "310@14677L249");
                    TextKt.m4297TextNvy7gAk(UnassignedWorkGateKt.UNASSIGNED_WORK_RESTRICTED_MESSAGE, PaddingKt.m2048paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m9424constructorimpl(f2), 0.0f, 0.0f, 13, null), com.cccis.cccone.app.ui.compose.theme.ColorKt.getSecondaryText(), null, TextUnitKt.getSp(12), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer3, 25014, 0, 262120);
                    composer3.endReplaceGroup();
                } else {
                    composer3.startReplaceGroup(-502524031);
                    composer3.endReplaceGroup();
                }
                ComposerKt.sourceInformationMarkerEnd(composer3);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer3);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer3);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                applicationDialog3 = applicationDialog2;
                int i16 = i9;
                UnassignedWorkAccess unassignedWorkAccess9 = unassignedWorkAccess5;
                timeClockSelectRepairOrderViewModel = viewModel;
                DividerKt.m3624HorizontalDivider9IZ8Weo(null, Dp.m9424constructorimpl(1.0f), com.cccis.cccone.app.ui.compose.theme.ColorKt.getDividerGrey(), composer3, 432, 1);
                Modifier modifierWeight$default = ColumnScope.weight$default(columnScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null);
                ComposerKt.sourceInformationMarkerStart(composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy2 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                ComposerKt.sourceInformationMarkerStart(composer3, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                int iHashCode7 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer3, 0));
                CompositionLocalMap currentCompositionLocalMap7 = composer3.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier7 = ComposedModifierKt.materializeModifier(composer3, modifierWeight$default);
                constructor6 = ComposeUiNode.INSTANCE.getConstructor();
                ComposerKt.sourceInformationMarkerStart(composer3, -553112988, str3);
                if (!(composer3.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composer3.startReusableNode();
                if (composer3.getInserting()) {
                    composer3.createNode(constructor6);
                } else {
                    composer3.useNode();
                }
                Composer composerM5689constructorimpl7 = Updater.m5689constructorimpl(composer3);
                Updater.m5697setimpl(composerM5689constructorimpl7, measurePolicyMaybeCachedBoxMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m5697setimpl(composerM5689constructorimpl7, currentCompositionLocalMap7, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m5693initimpl(composerM5689constructorimpl7, Integer.valueOf(iHashCode7), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m5695reconcileimpl(composerM5689constructorimpl7, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m5697setimpl(composerM5689constructorimpl7, modifierMaterializeModifier7, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composer3, -1250481575, "C323@15153L885,323@15094L944,348@16349L2,342@16052L814:TimeClockSelectRepairOrderView.kt#7hypj7");
                PaddingValues paddingValuesM2041PaddingValuesa9UjIt4$default = PaddingKt.m2041PaddingValuesa9UjIt4$default(0.0f, 0.0f, 0.0f, Dp.m9424constructorimpl(88.0f), 7, null);
                ComposerKt.sourceInformationMarkerStart(composer3, 1483683539, str2);
                zChangedInstance = composer3.changedInstance(list) | composer3.changedInstance(timeClockSelectRepairOrderViewModel) | composer3.changedInstance(applicationDialog3);
                objRememberedValue4 = composer3.rememberedValue();
                if (zChangedInstance || objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue4 = new Function1() { // from class: com.cccis.cccone.views.home.timeclock.punchFlow.TimeClockSelectRepairOrderViewKt$$ExternalSyntheticLambda6
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj3) {
                            return TimeClockSelectRepairOrderViewKt.TimeClockSelectRepairOrderView$lambda$6$1$0$0(list, timeClockSelectRepairOrderViewModel, applicationDialog3, (LazyListScope) obj3);
                        }
                    };
                    composer3.updateRememberedValue(objRememberedValue4);
                }
                ComposerKt.sourceInformationMarkerEnd(composer3);
                LazyDslKt.LazyColumn(null, null, paddingValuesM2041PaddingValuesa9UjIt4$default, false, null, null, null, false, null, (Function1) objRememberedValue4, composer3, 384, TypedValues.PositionType.TYPE_PERCENT_Y);
                Modifier modifierM1455backgroundbw27NRU$default2 = BackgroundKt.m1455backgroundbw27NRU$default(SizeKt.fillMaxWidth$default(boxScopeInstance2.align(Modifier.INSTANCE, Alignment.INSTANCE.getBottomCenter()), 0.0f, 1, null), Color.m6586copywmQWz5c$default(Color.INSTANCE.m6624getWhite0d7_KjU(), 0.85f, 0.0f, 0.0f, 0.0f, 14, null), null, 2, null);
                Unit unit = Unit.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composer3, 1483720928, str2);
                timeClockSelectRepairOrderViewKt$TimeClockSelectRepairOrderView$3$2$2$1RememberedValue = composer3.rememberedValue();
                if (timeClockSelectRepairOrderViewKt$TimeClockSelectRepairOrderView$3$2$2$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                    timeClockSelectRepairOrderViewKt$TimeClockSelectRepairOrderView$3$2$2$1RememberedValue = new PointerInputEventHandler() { // from class: com.cccis.cccone.views.home.timeclock.punchFlow.TimeClockSelectRepairOrderViewKt$TimeClockSelectRepairOrderView$3$2$2$1
                        @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
                        public final Object invoke(PointerInputScope pointerInputScope, Continuation<? super Unit> continuation) {
                            return Unit.INSTANCE;
                        }
                    };
                    composer3.updateRememberedValue(timeClockSelectRepairOrderViewKt$TimeClockSelectRepairOrderView$3$2$2$1RememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composer3);
                Modifier modifierM2045paddingVpY3zN4 = PaddingKt.m2045paddingVpY3zN4(SuspendingPointerInputFilterKt.pointerInput(modifierM1455backgroundbw27NRU$default2, unit, (PointerInputEventHandler) timeClockSelectRepairOrderViewKt$TimeClockSelectRepairOrderView$3$2$2$1RememberedValue), Dp.m9424constructorimpl(16.0f), Dp.m9424constructorimpl(f2));
                ComposerKt.sourceInformationMarkerStart(composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy3 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                ComposerKt.sourceInformationMarkerStart(composer3, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                int iHashCode8 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer3, 0));
                CompositionLocalMap currentCompositionLocalMap8 = composer3.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier8 = ComposedModifierKt.materializeModifier(composer3, modifierM2045paddingVpY3zN4);
                constructor7 = ComposeUiNode.INSTANCE.getConstructor();
                ComposerKt.sourceInformationMarkerStart(composer3, -553112988, str3);
                if (!(composer3.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composer3.startReusableNode();
                if (composer3.getInserting()) {
                    composer3.createNode(constructor7);
                } else {
                    composer3.useNode();
                }
                Composer composerM5689constructorimpl8 = Updater.m5689constructorimpl(composer3);
                Updater.m5697setimpl(composerM5689constructorimpl8, measurePolicyMaybeCachedBoxMeasurePolicy3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m5697setimpl(composerM5689constructorimpl8, currentCompositionLocalMap8, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m5693initimpl(composerM5689constructorimpl8, Integer.valueOf(iHashCode8), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m5695reconcileimpl(composerM5689constructorimpl8, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m5697setimpl(composerM5689constructorimpl8, modifierMaterializeModifier8, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance3 = BoxScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composer3, 1104782907, "C356@16725L108,351@16452L400:TimeClockSelectRepairOrderView.kt#7hypj7");
                String clockInButtonTitle = TimeClockSelectRepairOrderView$lambda$1(state2).getClockInButtonTitle();
                boolean zIsButtonEnabled = TimeClockSelectRepairOrderView$lambda$1(state2).isButtonEnabled();
                Modifier modifierFillMaxWidth$default2 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                Shape rectangleShape = RectangleShapeKt.getRectangleShape();
                ComposerKt.sourceInformationMarkerStart(composer3, 1975309252, str2);
                zChangedInstance2 = composer3.changedInstance(timeClockSelectRepairOrderViewModel) | ((i16 & 7168) == 2048);
                objRememberedValue5 = composer3.rememberedValue();
                if (!zChangedInstance2 || objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                    onContinue = function0;
                    objRememberedValue5 = new Function0() { // from class: com.cccis.cccone.views.home.timeclock.punchFlow.TimeClockSelectRepairOrderViewKt$$ExternalSyntheticLambda7
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return TimeClockSelectRepairOrderViewKt.TimeClockSelectRepairOrderView$lambda$6$1$2$0$0(timeClockSelectRepairOrderViewModel, onContinue);
                        }
                    };
                    composer3.updateRememberedValue(objRememberedValue5);
                } else {
                    onContinue = function0;
                }
                ComposerKt.sourceInformationMarkerEnd(composer3);
                Composer composer5 = composer3;
                CCCDefaultButtonKt.m10651CCCDefaultButtonA6OwG0Y(modifierFillMaxWidth$default2, clockInButtonTitle, zIsButtonEnabled, 0L, 0L, 0L, 0L, rectangleShape, 0.0f, (Function0) objRememberedValue5, composer5, 12582918, 376);
                composer2 = composer5;
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                function2 = function4;
                unassignedWorkAccess2 = unassignedWorkAccess9;
                modifier2 = modifier3;
            } else {
                timeClockSelectRepairOrderViewModel = viewModel;
                composer2 = composerStartRestartGroup;
                composer2.skipToGroupEnd();
                unassignedWorkAccess2 = unassignedWorkAccess;
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                final TimeClockSelectRepairOrderViewModel timeClockSelectRepairOrderViewModel3 = timeClockSelectRepairOrderViewModel;
                final Function0<Unit> function5 = onContinue;
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.home.timeclock.punchFlow.TimeClockSelectRepairOrderViewKt$$ExternalSyntheticLambda8
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj3, Object obj4) {
                        return TimeClockSelectRepairOrderViewKt.TimeClockSelectRepairOrderView$lambda$7(modifier2, timeClockSelectRepairOrderViewModel3, onBack, function5, function2, unassignedWorkAccess2, i, i2, (Composer) obj3, ((Integer) obj4).intValue());
                    }
                });
            }
        }
        i3 |= 24576;
        function2 = function1;
        i4 = i2 & 32;
        i5 = ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
        if (i4 == 0) {
            i3 |= i5;
        } else if ((196608 & i) == 0) {
            if (unassignedWorkAccess == null) {
                iOrdinal = -1;
            } else {
                iOrdinal = unassignedWorkAccess.ordinal();
            }
            if (composerStartRestartGroup.changed(iOrdinal)) {
                i5 = 131072;
            } else {
                i5 = 65536;
            }
            i3 |= i5;
        }
        if ((74899 & i3) != 74898) {
            z = true;
        } else {
            z = false;
        }
        if (composerStartRestartGroup.shouldExecute(z, i3 & 1)) {
            if (i11 != 0) {
                companion = Modifier.INSTANCE;
            } else {
                companion = modifier2;
            }
            if (i12 != 0) {
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1170372988, "CC(remember):TimeClockSelectRepairOrderView.kt#9igjgp");
                objRememberedValue6 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue6 = new Function0() { // from class: com.cccis.cccone.views.home.timeclock.punchFlow.TimeClockSelectRepairOrderViewKt$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return Unit.INSTANCE;
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                function3 = (Function0) objRememberedValue6;
            } else {
                function3 = function2;
            }
            if (i4 != 0) {
                unassignedWorkAccess3 = UnassignedWorkAccess.Allowed;
            } else {
                unassignedWorkAccess3 = unassignedWorkAccess;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1956321862, i3, -1, "com.cccis.cccone.views.home.timeclock.punchFlow.TimeClockSelectRepairOrderView (TimeClockSelectRepairOrderView.kt:105)");
            }
            stateCollectAsStateWithLifecycle = FlowExtKt.collectAsStateWithLifecycle(viewModel.getModel(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, composerStartRestartGroup, 0, 7);
            final String searchTerm2 = TimeClockSelectRepairOrderView$lambda$1(stateCollectAsStateWithLifecycle).getSearchTerm();
            ProvidableCompositionLocal<ApplicationDialog> localAppDialog2 = LocalAppDialogCompositionKt.getLocalAppDialog();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume2 = composerStartRestartGroup.consume(localAppDialog2);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ApplicationDialog applicationDialog6 = (ApplicationDialog) objConsume2;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1170381175, "CC(remember):TimeClockSelectRepairOrderView.kt#9igjgp");
            objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new FocusRequester();
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            final FocusRequester focusRequester2 = (FocusRequester) objRememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1170384392, "CC(remember):TimeClockSelectRepairOrderView.kt#9igjgp");
            objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            final String str6 = "All Workfiles";
            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("All Workfiles", null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            final MutableState mutableState2 = (MutableState) objRememberedValue2;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            RepairOrderFilterModel activeFilter3 = TimeClockSelectRepairOrderView$lambda$1(stateCollectAsStateWithLifecycle).getActiveFilter();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1170389999, "CC(remember):TimeClockSelectRepairOrderView.kt#9igjgp");
            i6 = 458752 & i3;
            if (i6 == 131072) {
                z2 = true;
            } else {
                z2 = false;
            }
            zChanged = z2 | composerStartRestartGroup.changed(stateCollectAsStateWithLifecycle) | composerStartRestartGroup.changedInstance(viewModel);
            timeClockSelectRepairOrderViewKt$TimeClockSelectRepairOrderView$2$1RememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChanged) {
                timeClockSelectRepairOrderViewKt$TimeClockSelectRepairOrderView$2$1RememberedValue = new TimeClockSelectRepairOrderViewKt$TimeClockSelectRepairOrderView$2$1(unassignedWorkAccess3, viewModel, stateCollectAsStateWithLifecycle, null);
                composerStartRestartGroup.updateRememberedValue(timeClockSelectRepairOrderViewKt$TimeClockSelectRepairOrderView$2$1RememberedValue);
            } else {
                timeClockSelectRepairOrderViewKt$TimeClockSelectRepairOrderView$2$1RememberedValue = new TimeClockSelectRepairOrderViewKt$TimeClockSelectRepairOrderView$2$1(unassignedWorkAccess3, viewModel, stateCollectAsStateWithLifecycle, null);
                composerStartRestartGroup.updateRememberedValue(timeClockSelectRepairOrderViewKt$TimeClockSelectRepairOrderView$2$1RememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            int i17 = i3 >> 12;
            Modifier modifier4 = companion;
            int i18 = i3;
            UnassignedWorkAccess unassignedWorkAccess10 = unassignedWorkAccess3;
            EffectsKt.LaunchedEffect(viewModel, unassignedWorkAccess10, activeFilter3, (Function2) timeClockSelectRepairOrderViewKt$TimeClockSelectRepairOrderView$2$1RememberedValue, composerStartRestartGroup, ((i3 >> 3) & 14) | (i17 & 112));
            unassignedWorkAccess4 = unassignedWorkAccess10;
            List<Long> filteredRepairOrderIds3 = TimeClockSelectRepairOrderView$lambda$1(stateCollectAsStateWithLifecycle).getFilteredRepairOrderIds();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1170397944, "CC(remember):TimeClockSelectRepairOrderView.kt#9igjgp");
            zChanged2 = composerStartRestartGroup.changed(filteredRepairOrderIds3) | composerStartRestartGroup.changed(viewModel);
            objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (zChanged2) {
                filteredRepairOrderIds = TimeClockSelectRepairOrderView$lambda$1(stateCollectAsStateWithLifecycle).getFilteredRepairOrderIds();
                if (filteredRepairOrderIds != null) {
                    objRememberedValue3 = viewModel.getRepairOrderViewModelList();
                } else {
                    objRememberedValue3 = viewModel.getRepairOrderViewModelList();
                }
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            } else {
                filteredRepairOrderIds = TimeClockSelectRepairOrderView$lambda$1(stateCollectAsStateWithLifecycle).getFilteredRepairOrderIds();
                if (filteredRepairOrderIds != null) {
                    objRememberedValue3 = viewModel.getRepairOrderViewModelList();
                } else {
                    objRememberedValue3 = viewModel.getRepairOrderViewModelList();
                }
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            list = (List) objRememberedValue3;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            Modifier modifierM1455backgroundbw27NRU$default3 = BackgroundKt.m1455backgroundbw27NRU$default(SizeKt.fillMaxSize$default(modifier4, 0.0f, 1, null), Color.INSTANCE.m6624getWhite0d7_KjU(), null, 2, null);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy5 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode9 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap9 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier9 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM1455backgroundbw27NRU$default3);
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
            Composer composerM5689constructorimpl9 = Updater.m5689constructorimpl(composerStartRestartGroup);
            Updater.m5697setimpl(composerM5689constructorimpl9, measurePolicyColumnMeasurePolicy5, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5697setimpl(composerM5689constructorimpl9, currentCompositionLocalMap9, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m5693initimpl(composerM5689constructorimpl9, Integer.valueOf(iHashCode9), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m5695reconcileimpl(composerM5689constructorimpl9, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m5697setimpl(composerM5689constructorimpl9, modifierMaterializeModifier9, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance5 = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -295805753, "C133@6260L8708,320@14978L56,322@15044L1832:TimeClockSelectRepairOrderView.kt#7hypj7");
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Modifier.Companion companion3 = Modifier.INSTANCE;
            MeasurePolicy measurePolicyColumnMeasurePolicy6 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode10 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap10 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier10 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion3);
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
            Composer composerM5689constructorimpl10 = Updater.m5689constructorimpl(composerStartRestartGroup);
            Updater.m5697setimpl(composerM5689constructorimpl10, measurePolicyColumnMeasurePolicy6, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5697setimpl(composerM5689constructorimpl10, currentCompositionLocalMap10, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m5693initimpl(composerM5689constructorimpl10, Integer.valueOf(iHashCode10), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m5695reconcileimpl(composerM5689constructorimpl10, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m5697setimpl(composerM5689constructorimpl10, modifierMaterializeModifier10, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance6 = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 238484208, "C134@6281L483,148@6777L1272,180@8062L66,182@8142L6816:TimeClockSelectRepairOrderView.kt#7hypj7");
            Modifier modifierFillMaxWidth$default3 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            Alignment.Horizontal centerHorizontally2 = Alignment.INSTANCE.getCenterHorizontally();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy7 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), centerHorizontally2, composerStartRestartGroup, 48);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode11 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap11 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier11 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierFillMaxWidth$default3);
            constructor3 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor3);
            } else {
                composerStartRestartGroup.useNode();
            }
            Composer composerM5689constructorimpl11 = Updater.m5689constructorimpl(composerStartRestartGroup);
            Updater.m5697setimpl(composerM5689constructorimpl11, measurePolicyColumnMeasurePolicy7, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5697setimpl(composerM5689constructorimpl11, currentCompositionLocalMap11, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m5693initimpl(composerM5689constructorimpl11, Integer.valueOf(iHashCode11), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m5695reconcileimpl(composerM5689constructorimpl11, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m5697setimpl(composerM5689constructorimpl11, modifierMaterializeModifier11, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance7 = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -92282676, "C138@6431L30,139@6478L226,146@6721L29:TimeClockSelectRepairOrderView.kt#7hypj7");
            SpacerKt.Spacer(SizeKt.m2076height3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(10.0f)), composerStartRestartGroup, 6);
            BoxKt.Box(BackgroundKt.m1455backgroundbw27NRU$default(SizeKt.m2095width3ABfNKs(SizeKt.m2076height3ABfNKs(ClipKt.clip(Modifier.INSTANCE, RoundedCornerShapeKt.getCircleShape()), Dp.m9424constructorimpl(5.0f)), Dp.m9424constructorimpl(45.0f)), com.cccis.cccone.app.ui.compose.theme.ColorKt.getGrey62(), null, 2, null), composerStartRestartGroup, 0);
            SpacerKt.Spacer(SizeKt.m2076height3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(4.0f)), composerStartRestartGroup, 6);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composerStartRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            Modifier modifierM2076height3ABfNKs2 = SizeKt.m2076height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m9424constructorimpl(44.0f));
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy4 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode12 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap12 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier12 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM2076height3ABfNKs2);
            constructor4 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor4);
            } else {
                composerStartRestartGroup.useNode();
            }
            Composer composerM5689constructorimpl12 = Updater.m5689constructorimpl(composerStartRestartGroup);
            Updater.m5697setimpl(composerM5689constructorimpl12, measurePolicyMaybeCachedBoxMeasurePolicy4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5697setimpl(composerM5689constructorimpl12, currentCompositionLocalMap12, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m5693initimpl(composerM5689constructorimpl12, Integer.valueOf(iHashCode12), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m5695reconcileimpl(composerM5689constructorimpl12, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m5697setimpl(composerM5689constructorimpl12, modifierMaterializeModifier12, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance4 = BoxScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1694764534, "C153@6910L377,161@7304L264,168@7585L450:TimeClockSelectRepairOrderView.kt#7hypj7");
            str = "CC(remember):TimeClockSelectRepairOrderView.kt#9igjgp";
            IconButtonKt.IconButton(onBack, boxScopeInstance4.align(Modifier.INSTANCE, Alignment.INSTANCE.getCenterStart()), false, null, null, null, ComposableSingletons$TimeClockSelectRepairOrderViewKt.INSTANCE.m11041getLambda$940175574$androidApp(), composerStartRestartGroup, ((i18 >> 6) & 14) | 1572864, 60);
            TextKt.m4297TextNvy7gAk("Select ROs to clock-in", boxScopeInstance4.align(Modifier.INSTANCE, Alignment.INSTANCE.getCenter()), com.cccis.cccone.app.ui.compose.theme.ColorKt.getSecondaryText(), null, TextUnitKt.getSp(16), null, FontWeight.INSTANCE.getMedium(), null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composerStartRestartGroup, 1597830, 0, 262056);
            Function0<Unit> function6 = function3;
            IconButtonKt.IconButton(function6, boxScopeInstance4.align(Modifier.INSTANCE, Alignment.INSTANCE.getCenterEnd()), false, null, null, null, ComposableSingletons$TimeClockSelectRepairOrderViewKt.INSTANCE.getLambda$613123859$androidApp(), composerStartRestartGroup, (i17 & 14) | 1572864, 60);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composerStartRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            DividerKt.m3624HorizontalDivider9IZ8Weo(Modifier.INSTANCE, Dp.m9424constructorimpl(1.0f), com.cccis.cccone.app.ui.compose.theme.ColorKt.getDividerGrey(), composerStartRestartGroup, PaddleTextPredictor.VOCAB_SIZE, 0);
            Modifier modifierM2047paddingqDBjuR1 = PaddingKt.m2047paddingqDBjuR0(Modifier.INSTANCE, Dp.m9424constructorimpl(20.0f), Dp.m9424constructorimpl(20.0f), Dp.m9424constructorimpl(20.0f), Dp.m9424constructorimpl(10.0f));
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy8 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode13 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap13 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier13 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM2047paddingqDBjuR1);
            constructor5 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor5);
            } else {
                composerStartRestartGroup.useNode();
            }
            Composer composerM5689constructorimpl13 = Updater.m5689constructorimpl(composerStartRestartGroup);
            Updater.m5697setimpl(composerM5689constructorimpl13, measurePolicyColumnMeasurePolicy8, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5697setimpl(composerM5689constructorimpl13, currentCompositionLocalMap13, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m5693initimpl(composerM5689constructorimpl13, Integer.valueOf(iHashCode13), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m5695reconcileimpl(composerM5689constructorimpl13, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m5697setimpl(composerM5689constructorimpl13, modifierMaterializeModifier13, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance8 = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -508831073, "C194@8549L6,195@8608L19,196@8646L2924,190@8381L3189:TimeClockSelectRepairOrderView.kt#7hypj7");
            i7 = i6;
            applicationDialog = applicationDialog6;
            timeClockSelectRepairOrderViewModel2 = viewModel;
            i8 = i18;
            state = stateCollectAsStateWithLifecycle;
            CardKt.Card(SizeKt.m2076height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m9424constructorimpl(40.0f)), MaterialTheme.INSTANCE.getShapes(composerStartRestartGroup, MaterialTheme.$stable).getSmall(), null, CardDefaults.INSTANCE.m3370cardElevationaqJV_2Y(Dp.m9424constructorimpl(4.0f), 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, composerStartRestartGroup, (CardDefaults.$stable << 18) | 6, 62), null, ComposableLambdaKt.rememberComposableLambda(1801429647, true, new Function3() { // from class: com.cccis.cccone.views.home.timeclock.punchFlow.TimeClockSelectRepairOrderViewKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj3, Object obj4, Object obj5) {
                    return TimeClockSelectRepairOrderViewKt.TimeClockSelectRepairOrderView$lambda$6$0$2$0(focusRequester2, viewModel, mutableState2, str6, searchTerm2, (ColumnScope) obj3, (Composer) obj4, ((Integer) obj5).intValue());
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, 196614, 20);
            composer3 = composerStartRestartGroup;
            f = 12.0f;
            if (TimeClockSelectRepairOrderView$lambda$1(state).getAvailableFilters().isEmpty()) {
                composer3.startReplaceGroup(-505701500);
                ComposerKt.sourceInformation(composer3, "259@11650L2909");
                Arrangement.HorizontalOrVertical horizontalOrVerticalM1914spacedBy0680j_5 = Arrangement.INSTANCE.m1914spacedBy0680j_4(Dp.m9424constructorimpl(8.0f));
                Modifier modifierM2048paddingqDBjuR0$default2 = PaddingKt.m2048paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m9424constructorimpl(12.0f), 0.0f, 0.0f, 13, null);
                ComposerKt.sourceInformationMarkerStart(composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                MeasurePolicy measurePolicyRowMeasurePolicy2 = RowKt.rowMeasurePolicy(horizontalOrVerticalM1914spacedBy0680j_5, Alignment.INSTANCE.getTop(), composer3, 6);
                ComposerKt.sourceInformationMarkerStart(composer3, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                int iHashCode14 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer3, 0));
                CompositionLocalMap currentCompositionLocalMap14 = composer3.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier14 = ComposedModifierKt.materializeModifier(composer3, modifierM2048paddingqDBjuR0$default2);
                constructor8 = ComposeUiNode.INSTANCE.getConstructor();
                str3 = "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp";
                ComposerKt.sourceInformationMarkerStart(composer3, -553112988, str3);
                if (!(composer3.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composer3.startReusableNode();
                if (composer3.getInserting()) {
                    composer3.createNode(constructor8);
                } else {
                    composer3.useNode();
                }
                Composer composerM5689constructorimpl14 = Updater.m5689constructorimpl(composer3);
                Updater.m5697setimpl(composerM5689constructorimpl14, measurePolicyRowMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m5697setimpl(composerM5689constructorimpl14, currentCompositionLocalMap14, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m5693initimpl(composerM5689constructorimpl14, Integer.valueOf(iHashCode14), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m5695reconcileimpl(composerM5689constructorimpl14, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m5697setimpl(composerM5689constructorimpl14, modifierMaterializeModifier14, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composer3, -2047604831, "C:TimeClockSelectRepairOrderView.kt#7hypj7");
                composer3.startReplaceGroup(-1312977045);
                ComposerKt.sourceInformation(composer3, "*290@13614L325,296@14001L412,268@12166L1101,287@13309L39,266@12061L2450");
                while (r6.hasNext()) {
                    activeFilter = TimeClockSelectRepairOrderView$lambda$1(state).getActiveFilter();
                    if (activeFilter != null) {
                        id = activeFilter.getId();
                    } else {
                        id = null;
                    }
                    boolean zAreEqual2 = Intrinsics.areEqual(id, repairOrderFilterModel.getId());
                    int i19 = i8;
                    state3 = state;
                    i10 = i7;
                    applicationDialog4 = applicationDialog;
                    composer4 = composer3;
                    SelectableChipColors selectableChipColorsM3684filterChipColorsXqyqHi1 = FilterChipDefaults.INSTANCE.m3684filterChipColorsXqyqHi0(Color.INSTANCE.m6624getWhite0d7_KjU(), com.cccis.cccone.app.ui.compose.theme.ColorKt.getSecondaryText(), 0L, 0L, 0L, 0L, 0L, Color.INSTANCE.m6624getWhite0d7_KjU(), 0L, com.cccis.cccone.app.ui.compose.theme.ColorKt.getPrimaryBlue(), 0L, 0L, composer4, 817889334, FilterChipDefaults.$stable << 6, 3452);
                    BorderStroke borderStrokeM3683filterChipBorder_7El2pE2 = FilterChipDefaults.INSTANCE.m3683filterChipBorder_7El2pE(true, zAreEqual2, com.cccis.cccone.app.ui.compose.theme.ColorKt.getDividerGrey(), com.cccis.cccone.app.ui.compose.theme.ColorKt.getPrimaryBlue(), 0L, 0L, Dp.m9424constructorimpl(1.0f), Dp.m9424constructorimpl(1.0f), composer4, (FilterChipDefaults.$stable << 24) | 14159238, 48);
                    RoundedCornerShape roundedCornerShapeM2352RoundedCornerShape0680j_5 = RoundedCornerShapeKt.m2352RoundedCornerShape0680j_4(Dp.m9424constructorimpl(16.0f));
                    String str7 = str;
                    ComposerKt.sourceInformationMarkerStart(composer4, -1403006976, str7);
                    boolean zChangedInstance4 = composer4.changedInstance(repairOrderFilterModel);
                    float f4 = f;
                    if (i10 == 131072) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    zChanged3 = zChangedInstance4 | z3 | composer4.changed(state3) | composer4.changedInstance(applicationDialog4) | composer4.changedInstance(timeClockSelectRepairOrderViewModel2);
                    Object objRememberedValue8 = composer4.rememberedValue();
                    if (zChanged3) {
                        final UnassignedWorkAccess unassignedWorkAccess11 = unassignedWorkAccess4;
                        obj = new Function0() { // from class: com.cccis.cccone.views.home.timeclock.punchFlow.TimeClockSelectRepairOrderViewKt$$ExternalSyntheticLambda4
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return TimeClockSelectRepairOrderViewKt.TimeClockSelectRepairOrderView$lambda$6$0$2$1$0$0$0(repairOrderFilterModel, unassignedWorkAccess11, applicationDialog4, viewModel, state3);
                            }
                        };
                        unassignedWorkAccess6 = unassignedWorkAccess11;
                        state4 = state3;
                        composer4.updateRememberedValue(obj);
                    } else {
                        final UnassignedWorkAccess unassignedWorkAccess12 = unassignedWorkAccess4;
                        obj = new Function0() { // from class: com.cccis.cccone.views.home.timeclock.punchFlow.TimeClockSelectRepairOrderViewKt$$ExternalSyntheticLambda4
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return TimeClockSelectRepairOrderViewKt.TimeClockSelectRepairOrderView$lambda$6$0$2$1$0$0$0(repairOrderFilterModel, unassignedWorkAccess12, applicationDialog4, viewModel, state3);
                            }
                        };
                        unassignedWorkAccess6 = unassignedWorkAccess12;
                        state4 = state3;
                        composer4.updateRememberedValue(obj);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer4);
                    str = str7;
                    ChipKt.FilterChip(zAreEqual2, (Function0) obj, ComposableLambdaKt.rememberComposableLambda(-1681355738, true, new Function2() { // from class: com.cccis.cccone.views.home.timeclock.punchFlow.TimeClockSelectRepairOrderViewKt$$ExternalSyntheticLambda5
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj3, Object obj4) {
                            return TimeClockSelectRepairOrderViewKt.TimeClockSelectRepairOrderView$lambda$6$0$2$1$0$1(repairOrderFilterModel, (Composer) obj3, ((Integer) obj4).intValue());
                        }
                    }, composer4, 54), null, false, null, null, roundedCornerShapeM2352RoundedCornerShape0680j_5, selectableChipColorsM3684filterChipColorsXqyqHi1, null, borderStrokeM3683filterChipBorder_7El2pE2, null, composer4, 384, 0, 2680);
                    unassignedWorkAccess4 = unassignedWorkAccess6;
                    applicationDialog = applicationDialog4;
                    i8 = i19;
                    i7 = i10;
                    composer3 = composer4;
                    state = state4;
                    timeClockSelectRepairOrderViewModel2 = viewModel;
                    f = f4;
                }
                f2 = f;
                i9 = i8;
                state2 = state;
                applicationDialog2 = applicationDialog;
                unassignedWorkAccess5 = unassignedWorkAccess4;
                str2 = str;
                composer3.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd(composer3);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer3);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                composer3.endReplaceGroup();
            } else {
                f2 = 12.0f;
                i9 = i8;
                state2 = state;
                applicationDialog2 = applicationDialog;
                unassignedWorkAccess5 = unassignedWorkAccess4;
                str2 = str;
                str3 = "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp";
                composer3.startReplaceGroup(-502888095);
                composer3.endReplaceGroup();
            }
            if (unassignedWorkAccess5 == UnassignedWorkAccess.Restricted) {
                composer3.startReplaceGroup(-502781176);
                ComposerKt.sourceInformation(composer3, "310@14677L249");
                TextKt.m4297TextNvy7gAk(UnassignedWorkGateKt.UNASSIGNED_WORK_RESTRICTED_MESSAGE, PaddingKt.m2048paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m9424constructorimpl(f2), 0.0f, 0.0f, 13, null), com.cccis.cccone.app.ui.compose.theme.ColorKt.getSecondaryText(), null, TextUnitKt.getSp(12), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer3, 25014, 0, 262120);
                composer3.endReplaceGroup();
            } else {
                composer3.startReplaceGroup(-502524031);
                composer3.endReplaceGroup();
            }
            ComposerKt.sourceInformationMarkerEnd(composer3);
            ComposerKt.sourceInformationMarkerEnd(composer3);
            composer3.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer3);
            ComposerKt.sourceInformationMarkerEnd(composer3);
            ComposerKt.sourceInformationMarkerEnd(composer3);
            ComposerKt.sourceInformationMarkerEnd(composer3);
            ComposerKt.sourceInformationMarkerEnd(composer3);
            composer3.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer3);
            ComposerKt.sourceInformationMarkerEnd(composer3);
            ComposerKt.sourceInformationMarkerEnd(composer3);
            applicationDialog3 = applicationDialog2;
            int i110 = i9;
            UnassignedWorkAccess unassignedWorkAccess13 = unassignedWorkAccess5;
            timeClockSelectRepairOrderViewModel = viewModel;
            DividerKt.m3624HorizontalDivider9IZ8Weo(null, Dp.m9424constructorimpl(1.0f), com.cccis.cccone.app.ui.compose.theme.ColorKt.getDividerGrey(), composer3, 432, 1);
            Modifier modifierWeight$default2 = ColumnScope.weight$default(columnScopeInstance5, Modifier.INSTANCE, 1.0f, false, 2, null);
            ComposerKt.sourceInformationMarkerStart(composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy5 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
            ComposerKt.sourceInformationMarkerStart(composer3, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode15 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer3, 0));
            CompositionLocalMap currentCompositionLocalMap15 = composer3.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier15 = ComposedModifierKt.materializeModifier(composer3, modifierWeight$default2);
            constructor6 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer3, -553112988, str3);
            if (!(composer3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer3.startReusableNode();
            if (composer3.getInserting()) {
                composer3.createNode(constructor6);
            } else {
                composer3.useNode();
            }
            Composer composerM5689constructorimpl15 = Updater.m5689constructorimpl(composer3);
            Updater.m5697setimpl(composerM5689constructorimpl15, measurePolicyMaybeCachedBoxMeasurePolicy5, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5697setimpl(composerM5689constructorimpl15, currentCompositionLocalMap15, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m5693initimpl(composerM5689constructorimpl15, Integer.valueOf(iHashCode15), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m5695reconcileimpl(composerM5689constructorimpl15, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m5697setimpl(composerM5689constructorimpl15, modifierMaterializeModifier15, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance5 = BoxScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer3, -1250481575, "C323@15153L885,323@15094L944,348@16349L2,342@16052L814:TimeClockSelectRepairOrderView.kt#7hypj7");
            PaddingValues paddingValuesM2041PaddingValuesa9UjIt4$default2 = PaddingKt.m2041PaddingValuesa9UjIt4$default(0.0f, 0.0f, 0.0f, Dp.m9424constructorimpl(88.0f), 7, null);
            ComposerKt.sourceInformationMarkerStart(composer3, 1483683539, str2);
            zChangedInstance = composer3.changedInstance(list) | composer3.changedInstance(timeClockSelectRepairOrderViewModel) | composer3.changedInstance(applicationDialog3);
            objRememberedValue4 = composer3.rememberedValue();
            if (zChangedInstance) {
                objRememberedValue4 = new Function1() { // from class: com.cccis.cccone.views.home.timeclock.punchFlow.TimeClockSelectRepairOrderViewKt$$ExternalSyntheticLambda6
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj3) {
                        return TimeClockSelectRepairOrderViewKt.TimeClockSelectRepairOrderView$lambda$6$1$0$0(list, timeClockSelectRepairOrderViewModel, applicationDialog3, (LazyListScope) obj3);
                    }
                };
                composer3.updateRememberedValue(objRememberedValue4);
            } else {
                objRememberedValue4 = new Function1() { // from class: com.cccis.cccone.views.home.timeclock.punchFlow.TimeClockSelectRepairOrderViewKt$$ExternalSyntheticLambda6
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj3) {
                        return TimeClockSelectRepairOrderViewKt.TimeClockSelectRepairOrderView$lambda$6$1$0$0(list, timeClockSelectRepairOrderViewModel, applicationDialog3, (LazyListScope) obj3);
                    }
                };
                composer3.updateRememberedValue(objRememberedValue4);
            }
            ComposerKt.sourceInformationMarkerEnd(composer3);
            LazyDslKt.LazyColumn(null, null, paddingValuesM2041PaddingValuesa9UjIt4$default2, false, null, null, null, false, null, (Function1) objRememberedValue4, composer3, 384, TypedValues.PositionType.TYPE_PERCENT_Y);
            Modifier modifierM1455backgroundbw27NRU$default4 = BackgroundKt.m1455backgroundbw27NRU$default(SizeKt.fillMaxWidth$default(boxScopeInstance5.align(Modifier.INSTANCE, Alignment.INSTANCE.getBottomCenter()), 0.0f, 1, null), Color.m6586copywmQWz5c$default(Color.INSTANCE.m6624getWhite0d7_KjU(), 0.85f, 0.0f, 0.0f, 0.0f, 14, null), null, 2, null);
            Unit unit2 = Unit.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer3, 1483720928, str2);
            timeClockSelectRepairOrderViewKt$TimeClockSelectRepairOrderView$3$2$2$1RememberedValue = composer3.rememberedValue();
            if (timeClockSelectRepairOrderViewKt$TimeClockSelectRepairOrderView$3$2$2$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                timeClockSelectRepairOrderViewKt$TimeClockSelectRepairOrderView$3$2$2$1RememberedValue = new PointerInputEventHandler() { // from class: com.cccis.cccone.views.home.timeclock.punchFlow.TimeClockSelectRepairOrderViewKt$TimeClockSelectRepairOrderView$3$2$2$1
                    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
                    public final Object invoke(PointerInputScope pointerInputScope, Continuation<? super Unit> continuation) {
                        return Unit.INSTANCE;
                    }
                };
                composer3.updateRememberedValue(timeClockSelectRepairOrderViewKt$TimeClockSelectRepairOrderView$3$2$2$1RememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer3);
            Modifier modifierM2045paddingVpY3zN5 = PaddingKt.m2045paddingVpY3zN4(SuspendingPointerInputFilterKt.pointerInput(modifierM1455backgroundbw27NRU$default4, unit2, (PointerInputEventHandler) timeClockSelectRepairOrderViewKt$TimeClockSelectRepairOrderView$3$2$2$1RememberedValue), Dp.m9424constructorimpl(16.0f), Dp.m9424constructorimpl(f2));
            ComposerKt.sourceInformationMarkerStart(composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy6 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
            ComposerKt.sourceInformationMarkerStart(composer3, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode16 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer3, 0));
            CompositionLocalMap currentCompositionLocalMap16 = composer3.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier16 = ComposedModifierKt.materializeModifier(composer3, modifierM2045paddingVpY3zN5);
            constructor7 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer3, -553112988, str3);
            if (!(composer3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer3.startReusableNode();
            if (composer3.getInserting()) {
                composer3.createNode(constructor7);
            } else {
                composer3.useNode();
            }
            Composer composerM5689constructorimpl16 = Updater.m5689constructorimpl(composer3);
            Updater.m5697setimpl(composerM5689constructorimpl16, measurePolicyMaybeCachedBoxMeasurePolicy6, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5697setimpl(composerM5689constructorimpl16, currentCompositionLocalMap16, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m5693initimpl(composerM5689constructorimpl16, Integer.valueOf(iHashCode16), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m5695reconcileimpl(composerM5689constructorimpl16, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m5697setimpl(composerM5689constructorimpl16, modifierMaterializeModifier16, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance6 = BoxScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer3, 1104782907, "C356@16725L108,351@16452L400:TimeClockSelectRepairOrderView.kt#7hypj7");
            String clockInButtonTitle2 = TimeClockSelectRepairOrderView$lambda$1(state2).getClockInButtonTitle();
            boolean zIsButtonEnabled2 = TimeClockSelectRepairOrderView$lambda$1(state2).isButtonEnabled();
            Modifier modifierFillMaxWidth$default4 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            Shape rectangleShape2 = RectangleShapeKt.getRectangleShape();
            ComposerKt.sourceInformationMarkerStart(composer3, 1975309252, str2);
            zChangedInstance2 = composer3.changedInstance(timeClockSelectRepairOrderViewModel) | ((i110 & 7168) == 2048);
            objRememberedValue5 = composer3.rememberedValue();
            if (zChangedInstance2) {
                onContinue = function0;
                objRememberedValue5 = new Function0() { // from class: com.cccis.cccone.views.home.timeclock.punchFlow.TimeClockSelectRepairOrderViewKt$$ExternalSyntheticLambda7
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return TimeClockSelectRepairOrderViewKt.TimeClockSelectRepairOrderView$lambda$6$1$2$0$0(timeClockSelectRepairOrderViewModel, onContinue);
                    }
                };
                composer3.updateRememberedValue(objRememberedValue5);
            } else {
                onContinue = function0;
                objRememberedValue5 = new Function0() { // from class: com.cccis.cccone.views.home.timeclock.punchFlow.TimeClockSelectRepairOrderViewKt$$ExternalSyntheticLambda7
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return TimeClockSelectRepairOrderViewKt.TimeClockSelectRepairOrderView$lambda$6$1$2$0$0(timeClockSelectRepairOrderViewModel, onContinue);
                    }
                };
                composer3.updateRememberedValue(objRememberedValue5);
            }
            ComposerKt.sourceInformationMarkerEnd(composer3);
            Composer composer6 = composer3;
            CCCDefaultButtonKt.m10651CCCDefaultButtonA6OwG0Y(modifierFillMaxWidth$default4, clockInButtonTitle2, zIsButtonEnabled2, 0L, 0L, 0L, 0L, rectangleShape2, 0.0f, (Function0) objRememberedValue5, composer6, 12582918, 376);
            composer2 = composer6;
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            function2 = function6;
            unassignedWorkAccess2 = unassignedWorkAccess13;
            modifier2 = modifier4;
        } else {
            timeClockSelectRepairOrderViewModel = viewModel;
            composer2 = composerStartRestartGroup;
            composer2.skipToGroupEnd();
            unassignedWorkAccess2 = unassignedWorkAccess;
        }
        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final TimeClockSelectRepairOrderViewModel timeClockSelectRepairOrderViewModel4 = timeClockSelectRepairOrderViewModel;
            final Function0 function7 = onContinue;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.home.timeclock.punchFlow.TimeClockSelectRepairOrderViewKt$$ExternalSyntheticLambda8
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj3, Object obj4) {
                    return TimeClockSelectRepairOrderViewKt.TimeClockSelectRepairOrderView$lambda$7(modifier2, timeClockSelectRepairOrderViewModel4, onBack, function7, function2, unassignedWorkAccess2, i, i2, (Composer) obj3, ((Integer) obj4).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TimeClockSelectRepairOrderView$lambda$6$0$2$0(FocusRequester focusRequester, final TimeClockSelectRepairOrderViewModel timeClockSelectRepairOrderViewModel, final MutableState mutableState, final String str, String str2, ColumnScope Card, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(Card, "$this$Card");
        ComposerKt.sourceInformation(composer, "C197@8668L2884:TimeClockSelectRepairOrderView.kt#7hypj7");
        if (composer.shouldExecute((i & 17) != 16, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1801429647, i, -1, "com.cccis.cccone.views.home.timeclock.punchFlow.TimeClockSelectRepairOrderView.<anonymous>.<anonymous>.<anonymous>.<anonymous> (TimeClockSelectRepairOrderView.kt:197)");
            }
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            Modifier modifierM2048paddingqDBjuR0$default = PaddingKt.m2048paddingqDBjuR0$default(SizeKt.fillMaxSize$default(BackgroundKt.m1455backgroundbw27NRU$default(Modifier.INSTANCE, Color.INSTANCE.m6624getWhite0d7_KjU(), null, 2, null), 0.0f, 1, null), Dp.m9424constructorimpl(8.0f), 0.0f, 0.0f, 0.0f, 14, null);
            ComposerKt.sourceInformationMarkerStart(composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically, composer, 48);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer, modifierM2048paddingqDBjuR0$default);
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
            ComposerKt.sourceInformationMarkerStart(composer, 2084660156, "C209@9230L298,204@8974L2084,246@11105L86,246@11084L446:TimeClockSelectRepairOrderView.kt#7hypj7");
            Modifier modifierFocusRequester = FocusRequesterModifierKt.focusRequester(SizeKt.m2076height3ABfNKs(RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), Dp.m9424constructorimpl(34.0f)), focusRequester);
            ComposerKt.sourceInformationMarkerStart(composer, 1452726357, "CC(remember):TimeClockSelectRepairOrderView.kt#9igjgp");
            Object objRememberedValue = composer.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function1() { // from class: com.cccis.cccone.views.home.timeclock.punchFlow.TimeClockSelectRepairOrderViewKt$$ExternalSyntheticLambda9
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return TimeClockSelectRepairOrderViewKt.TimeClockSelectRepairOrderView$lambda$6$0$2$0$0$0$0(mutableState, str, (FocusState) obj);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            Modifier modifierOnFocusChanged = FocusChangedModifierKt.onFocusChanged(modifierFocusRequester, (Function1) objRememberedValue);
            Alignment center = Alignment.INSTANCE.getCenter();
            ComposerKt.sourceInformationMarkerStart(composer, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap2 = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composer, modifierOnFocusChanged);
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
            Updater.m5697setimpl(composerM5689constructorimpl2, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5697setimpl(composerM5689constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m5693initimpl(composerM5689constructorimpl2, Integer.valueOf(iHashCode2), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m5695reconcileimpl(composerM5689constructorimpl2, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m5697setimpl(composerM5689constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, -1842859058, "C220@9756L27,218@9640L751:TimeClockSelectRepairOrderView.kt#7hypj7");
            ComposerKt.sourceInformationMarkerStart(composer, -613634048, "CC(remember):TimeClockSelectRepairOrderView.kt#9igjgp");
            boolean zChangedInstance = composer.changedInstance(timeClockSelectRepairOrderViewModel);
            TimeClockSelectRepairOrderViewKt$TimeClockSelectRepairOrderView$3$1$3$1$1$2$1$1 timeClockSelectRepairOrderViewKt$TimeClockSelectRepairOrderView$3$1$3$1$1$2$1$1RememberedValue = composer.rememberedValue();
            if (zChangedInstance || timeClockSelectRepairOrderViewKt$TimeClockSelectRepairOrderView$3$1$3$1$1$2$1$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                timeClockSelectRepairOrderViewKt$TimeClockSelectRepairOrderView$3$1$3$1$1$2$1$1RememberedValue = new TimeClockSelectRepairOrderViewKt$TimeClockSelectRepairOrderView$3$1$3$1$1$2$1$1(timeClockSelectRepairOrderViewModel);
                composer.updateRememberedValue(timeClockSelectRepairOrderViewKt$TimeClockSelectRepairOrderView$3$1$3$1$1$2$1$1RememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            BasicTextFieldKt.BasicTextField(str2, (Function1<? super String, Unit>) ((KFunction) timeClockSelectRepairOrderViewKt$TimeClockSelectRepairOrderView$3$1$3$1$1$2$1$1RememberedValue), PaddingKt.m2046paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m9424constructorimpl(0.0f), 0.0f, 2, null), false, false, new TextStyle(Color.INSTANCE.m6613getBlack0d7_KjU(), TextUnitKt.getSp(15), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, TextUnitKt.getSp(34), (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16646140, (DefaultConstructorMarker) null), new KeyboardOptions(0, (Boolean) null, KeyboardType.INSTANCE.m9084getEmailPjHm6EE(), 0, (PlatformImeOptions) null, (Boolean) null, (LocaleList) null, 123, (DefaultConstructorMarker) null), (KeyboardActions) null, true, 0, 0, (VisualTransformation) null, (Function1<? super TextLayoutResult, Unit>) null, (MutableInteractionSource) null, (Brush) null, (Function3<? super Function2<? super Composer, ? super Integer, Unit>, ? super Composer, ? super Integer, Unit>) null, composer, 102236544, 0, 65176);
            Composer composer2 = composer;
            if (str2.length() == 0) {
                composer2.startReplaceGroup(-1842052749);
                ComposerKt.sourceInformation(composer2, "233@10480L522");
                TextKt.m4297TextNvy7gAk((String) mutableState.getValue(), PaddingKt.m2048paddingqDBjuR0$default(boxScopeInstance.align(Modifier.INSTANCE, Alignment.INSTANCE.getCenterStart()), Dp.m9424constructorimpl(4.0f), 0.0f, 0.0f, 0.0f, 14, null), com.cccis.cccone.app.ui.compose.theme.ColorKt.getDisabledGrey(), null, 0L, null, null, null, 0L, null, null, 0L, TextOverflow.INSTANCE.m9335getEllipsisgIe3tQ8(), false, 1, 0, null, new TextStyle(0L, TextUnitKt.getSp(15), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777213, (DefaultConstructorMarker) null), composer, 384, 12607872, 110584);
                composer2 = composer;
                composer2.endReplaceGroup();
            } else {
                composer2.startReplaceGroup(-1841521347);
                composer2.endReplaceGroup();
            }
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerStart(composer2, 1452786145, "CC(remember):TimeClockSelectRepairOrderView.kt#9igjgp");
            boolean zChangedInstance2 = composer2.changedInstance(timeClockSelectRepairOrderViewModel);
            Object objRememberedValue2 = composer2.rememberedValue();
            if (zChangedInstance2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function0() { // from class: com.cccis.cccone.views.home.timeclock.punchFlow.TimeClockSelectRepairOrderViewKt$$ExternalSyntheticLambda10
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return TimeClockSelectRepairOrderViewKt.TimeClockSelectRepairOrderView$lambda$6$0$2$0$0$2$0(timeClockSelectRepairOrderViewModel);
                    }
                };
                composer2.updateRememberedValue(objRememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composer2);
            IconButtonKt.IconButton((Function0) objRememberedValue2, null, false, null, null, null, ComposableSingletons$TimeClockSelectRepairOrderViewKt.INSTANCE.getLambda$1940448461$androidApp(), composer2, 1572864, 62);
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

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TimeClockSelectRepairOrderView$lambda$6$0$2$0$0$0$0(MutableState mutableState, String str, FocusState it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.getHasFocus()) {
            str = "";
        }
        mutableState.setValue(str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TimeClockSelectRepairOrderView$lambda$6$0$2$0$0$2$0(TimeClockSelectRepairOrderViewModel timeClockSelectRepairOrderViewModel) {
        timeClockSelectRepairOrderViewModel.updateSearchTerm("");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TimeClockSelectRepairOrderView$lambda$6$0$2$1$0$0$0(RepairOrderFilterModel repairOrderFilterModel, UnassignedWorkAccess unassignedWorkAccess, ApplicationDialog applicationDialog, TimeClockSelectRepairOrderViewModel timeClockSelectRepairOrderViewModel, State state) {
        String id = repairOrderFilterModel.getId();
        if (Intrinsics.areEqual(id, FILTER_ASSIGNED_TO_ME)) {
            if (UnassignedWorkGateKt.shouldBlockClearingAssignedToMe(unassignedWorkAccess, TimeClockSelectRepairOrderView$lambda$1(state).getActiveFilter())) {
                applicationDialog.displayAlertBar(UnassignedWorkGateKt.UNASSIGNED_WORK_RESTRICTED_MESSAGE);
            } else {
                timeClockSelectRepairOrderViewModel.onFilterAssignedToMe();
            }
        } else if (Intrinsics.areEqual(id, FILTER_RESUME_LAST_ROS)) {
            timeClockSelectRepairOrderViewModel.onFilterResumeLastROs();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TimeClockSelectRepairOrderView$lambda$6$0$2$1$0$1(RepairOrderFilterModel repairOrderFilterModel, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C287@13311L35:TimeClockSelectRepairOrderView.kt#7hypj7");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1681355738, i, -1, "com.cccis.cccone.views.home.timeclock.punchFlow.TimeClockSelectRepairOrderView.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (TimeClockSelectRepairOrderView.kt:287)");
            }
            TextKt.m4297TextNvy7gAk(repairOrderFilterModel.getName(), null, 0L, null, TextUnitKt.getSp(13), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 24576, 0, 262126);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TimeClockSelectRepairOrderView$lambda$6$1$0$0(final List list, final TimeClockSelectRepairOrderViewModel timeClockSelectRepairOrderViewModel, final ApplicationDialog applicationDialog, LazyListScope LazyColumn) {
        Intrinsics.checkNotNullParameter(LazyColumn, "$this$LazyColumn");
        final Function1 function1 = new Function1() { // from class: com.cccis.cccone.views.home.timeclock.punchFlow.TimeClockSelectRepairOrderViewKt$$ExternalSyntheticLambda11
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TimeClockSelectRepairOrderViewKt.TimeClockSelectRepairOrderView$lambda$6$1$0$0$0((TimeClockRepairOrderViewModel) obj);
            }
        };
        final TimeClockSelectRepairOrderViewKt$TimeClockSelectRepairOrderView$lambda$6$1$0$0$$inlined$items$default$1 timeClockSelectRepairOrderViewKt$TimeClockSelectRepairOrderView$lambda$6$1$0$0$$inlined$items$default$1 = new Function1() { // from class: com.cccis.cccone.views.home.timeclock.punchFlow.TimeClockSelectRepairOrderViewKt$TimeClockSelectRepairOrderView$lambda$6$1$0$0$$inlined$items$default$1
            @Override // kotlin.jvm.functions.Function1
            public final Void invoke(TimeClockRepairOrderViewModel timeClockRepairOrderViewModel) {
                return null;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                return invoke((TimeClockRepairOrderViewModel) obj);
            }
        };
        LazyColumn.items(list.size(), new Function1<Integer, Object>() { // from class: com.cccis.cccone.views.home.timeclock.punchFlow.TimeClockSelectRepairOrderViewKt$TimeClockSelectRepairOrderView$lambda$6$1$0$0$$inlined$items$default$2
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Integer num) {
                return invoke(num.intValue());
            }

            public final Object invoke(int i) {
                return function1.invoke(list.get(i));
            }
        }, new Function1<Integer, Object>() { // from class: com.cccis.cccone.views.home.timeclock.punchFlow.TimeClockSelectRepairOrderViewKt$TimeClockSelectRepairOrderView$lambda$6$1$0$0$$inlined$items$default$3
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Integer num) {
                return invoke(num.intValue());
            }

            public final Object invoke(int i) {
                return timeClockSelectRepairOrderViewKt$TimeClockSelectRepairOrderView$lambda$6$1$0$0$$inlined$items$default$1.invoke(list.get(i));
            }
        }, ComposableLambdaKt.composableLambdaInstance(802480018, true, new Function4<LazyItemScope, Integer, Composer, Integer, Unit>() { // from class: com.cccis.cccone.views.home.timeclock.punchFlow.TimeClockSelectRepairOrderViewKt$TimeClockSelectRepairOrderView$lambda$6$1$0$0$$inlined$items$default$4
            @Override // kotlin.jvm.functions.Function4
            public /* bridge */ /* synthetic */ Unit invoke(LazyItemScope lazyItemScope, Integer num, Composer composer, Integer num2) {
                invoke(lazyItemScope, num.intValue(), composer, num2.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(LazyItemScope lazyItemScope, int i, Composer composer, int i2) {
                int i3;
                ComposerKt.sourceInformation(composer, "CN(it)178@8834L22:LazyDsl.kt#428nma");
                if ((i2 & 6) == 0) {
                    i3 = (composer.changed(lazyItemScope) ? 4 : 2) | i2;
                } else {
                    i3 = i2;
                }
                if ((i2 & 48) == 0) {
                    i3 |= composer.changed(i) ? 32 : 16;
                }
                if (!composer.shouldExecute((i3 & 147) != 146, i3 & 1)) {
                    composer.skipToGroupEnd();
                    return;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(802480018, i3, -1, "androidx.compose.foundation.lazy.items.<anonymous> (LazyDsl.kt:178)");
                }
                final TimeClockRepairOrderViewModel timeClockRepairOrderViewModel = (TimeClockRepairOrderViewModel) list.get(i);
                composer.startReplaceGroup(-343627140);
                ComposerKt.sourceInformation(composer, "CN(rowVm)*327@15357L626,325@15242L764:TimeClockSelectRepairOrderView.kt#7hypj7");
                ComposerKt.sourceInformationMarkerStart(composer, 1651486781, "CC(remember):TimeClockSelectRepairOrderView.kt#9igjgp");
                boolean zChangedInstance = composer.changedInstance(timeClockSelectRepairOrderViewModel) | composer.changedInstance(timeClockRepairOrderViewModel) | composer.changedInstance(applicationDialog);
                Object objRememberedValue = composer.rememberedValue();
                if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    final TimeClockSelectRepairOrderViewModel timeClockSelectRepairOrderViewModel2 = timeClockSelectRepairOrderViewModel;
                    final ApplicationDialog applicationDialog2 = applicationDialog;
                    objRememberedValue = (Function1) new Function1<Boolean, Boolean>() { // from class: com.cccis.cccone.views.home.timeclock.punchFlow.TimeClockSelectRepairOrderViewKt$TimeClockSelectRepairOrderView$3$2$1$1$2$1$1
                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Boolean invoke(Boolean bool) {
                            return invoke(bool.booleanValue());
                        }

                        public final Boolean invoke(boolean z) {
                            boolean z2;
                            try {
                                timeClockSelectRepairOrderViewModel2.updatedROSelected(timeClockRepairOrderViewModel.getModel().getValue(), z);
                                z2 = true;
                            } catch (MaxSelectedRepairOrdersReachedException e) {
                                applicationDialog2.displayAlertBar(e.getMessage());
                                z2 = false;
                            }
                            return Boolean.valueOf(z2);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composer);
                TimeClockSelectRepairOrderViewKt.TimeClockRepairOrderRow(timeClockRepairOrderViewModel, (Function1) objRememberedValue, composer, 0);
                composer.endReplaceGroup();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
        }));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object TimeClockSelectRepairOrderView$lambda$6$1$0$0$0(TimeClockRepairOrderViewModel it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Long.valueOf(it.getId());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TimeClockSelectRepairOrderView$lambda$6$1$2$0$0(TimeClockSelectRepairOrderViewModel timeClockSelectRepairOrderViewModel, Function0 function0) {
        timeClockSelectRepairOrderViewModel.updatePunch();
        function0.invoke();
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void TimeClockRepairOrderRow(final TimeClockRepairOrderViewModel rowViewModel, final Function1<? super Boolean, Boolean> onSelectionChange, Composer composer, final int i) {
        int i2;
        String str;
        final MutableState mutableState;
        int i3;
        String str2;
        int i4;
        SnapshotMutationPolicy snapshotMutationPolicy;
        Intrinsics.checkNotNullParameter(rowViewModel, "rowViewModel");
        Intrinsics.checkNotNullParameter(onSelectionChange, "onSelectionChange");
        Composer composerStartRestartGroup = composer.startRestartGroup(1348106311);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(TimeClockRepairOrderRow)N(rowViewModel,onSelectionChange)374@17212L29,375@17258L24,377@17338L63,379@17442L697,379@17407L732,403@18296L76,398@18145L6376:TimeClockSelectRepairOrderView.kt#7hypj7");
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(rowViewModel) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(onSelectionChange) ? 32 : 16;
        }
        if (composerStartRestartGroup.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1348106311, i2, -1, "com.cccis.cccone.views.home.timeclock.punchFlow.TimeClockRepairOrderRow (TimeClockSelectRepairOrderView.kt:373)");
            }
            final State stateCollectAsStateWithLifecycle = FlowExtKt.collectAsStateWithLifecycle(rowViewModel.getModel(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, composerStartRestartGroup, 0, 7);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 773894976, "CC(rememberCoroutineScope)N(getContext)616@28039L68:Effects.kt#9igjgp");
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 683736516, "CC(remember):Effects.kt#9igjgp");
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composerStartRestartGroup);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            CoroutineScope coroutineScope = (CoroutineScope) objRememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            String primaryPhotoGuid = TimeClockRepairOrderRow$lambda$0(stateCollectAsStateWithLifecycle).getPrimaryPhotoGuid();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1549949210, "CC(remember):TimeClockSelectRepairOrderView.kt#9igjgp");
            boolean zChanged = composerStartRestartGroup.changed(primaryPhotoGuid);
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (zChanged || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(primaryPhotoGuid != null ? imageCache.get(primaryPhotoGuid) : null, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            MutableState mutableState2 = (MutableState) objRememberedValue2;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1549945248, "CC(remember):TimeClockSelectRepairOrderView.kt#9igjgp");
            boolean zChanged2 = composerStartRestartGroup.changed(mutableState2) | composerStartRestartGroup.changed(primaryPhotoGuid) | composerStartRestartGroup.changedInstance(rowViewModel) | composerStartRestartGroup.changedInstance(coroutineScope);
            TimeClockSelectRepairOrderViewKt$TimeClockRepairOrderRow$1$1 timeClockSelectRepairOrderViewKt$TimeClockRepairOrderRow$1$1RememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChanged2 || timeClockSelectRepairOrderViewKt$TimeClockRepairOrderRow$1$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                str = primaryPhotoGuid;
                mutableState = mutableState2;
                i3 = 1;
                timeClockSelectRepairOrderViewKt$TimeClockRepairOrderRow$1$1RememberedValue = new TimeClockSelectRepairOrderViewKt$TimeClockRepairOrderRow$1$1(str, rowViewModel, mutableState, coroutineScope, null);
                composerStartRestartGroup.updateRememberedValue(timeClockSelectRepairOrderViewKt$TimeClockRepairOrderRow$1$1RememberedValue);
            } else {
                str = primaryPhotoGuid;
                mutableState = mutableState2;
                i3 = 1;
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            EffectsKt.LaunchedEffect(rowViewModel, str, (Function2) timeClockSelectRepairOrderViewKt$TimeClockRepairOrderRow$1$1RememberedValue, composerStartRestartGroup, i2 & 14);
            Modifier modifierM2076height3ABfNKs = SizeKt.m2076height3ABfNKs(SizeKt.fillMaxWidth$default(BackgroundKt.m1455backgroundbw27NRU$default(Modifier.INSTANCE, Color.INSTANCE.m6624getWhite0d7_KjU(), null, 2, null), 0.0f, i3, null), Dp.m9424constructorimpl(80.0f));
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1549918541, "CC(remember):TimeClockSelectRepairOrderView.kt#9igjgp");
            boolean z = ((((i2 & 112) == 32 ? i3 : r3) | (composerStartRestartGroup.changed(stateCollectAsStateWithLifecycle) ? 1 : 0)) == true ? 1 : 0) | (composerStartRestartGroup.changedInstance(rowViewModel) ? 1 : 0);
            Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (z != 0 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue3 = new Function0() { // from class: com.cccis.cccone.views.home.timeclock.punchFlow.TimeClockSelectRepairOrderViewKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return TimeClockSelectRepairOrderViewKt.TimeClockRepairOrderRow$lambda$5$0(onSelectionChange, rowViewModel, stateCollectAsStateWithLifecycle);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            Modifier modifierM1490clickableoSLSa3U$default = ClickableKt.m1490clickableoSLSa3U$default(modifierM2076height3ABfNKs, false, null, null, null, (Function0) objRememberedValue3, 15, null);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, r3);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM1490clickableoSLSa3U$default);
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
            Updater.m5697setimpl(composerM5689constructorimpl, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5697setimpl(composerM5689constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m5693initimpl(composerM5689constructorimpl, Integer.valueOf(iHashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m5695reconcileimpl(composerM5689constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m5697setimpl(composerM5689constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 361926937, "C405@18390L6060,542@24459L56:TimeClockSelectRepairOrderView.kt#7hypj7");
            Modifier modifierM2046paddingVpY3zN4$default = PaddingKt.m2046paddingVpY3zN4$default(ColumnScope.weight$default(columnScopeInstance, SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, i3, null), 1.0f, false, 2, null), Dp.m9424constructorimpl(13.0f), 0.0f, 2, null);
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            Arrangement.HorizontalOrVertical horizontalOrVerticalM1914spacedBy0680j_4 = Arrangement.INSTANCE.m1914spacedBy0680j_4(Dp.m9424constructorimpl(16.0f));
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(horizontalOrVerticalM1914spacedBy0680j_4, centerVertically, composerStartRestartGroup, 54);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM2046paddingVpY3zN4$default);
            Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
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
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -165955206, "C413@18672L711,431@19397L5043:TimeClockSelectRepairOrderView.kt#7hypj7");
            Modifier modifierM1466borderxT4_qwU = BorderKt.m1466borderxT4_qwU(BackgroundKt.m1455backgroundbw27NRU$default(ClipKt.clip(SizeKt.m2090size3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(20.0f)), RoundedCornerShapeKt.getCircleShape()), TimeClockRepairOrderRow$lambda$0(stateCollectAsStateWithLifecycle).isSelected() ? com.cccis.cccone.app.ui.compose.theme.ColorKt.getPrimaryBlue() : Color.INSTANCE.m6622getTransparent0d7_KjU(), null, 2, null), Dp.m9424constructorimpl(1.0f), TimeClockRepairOrderRow$lambda$0(stateCollectAsStateWithLifecycle).isSelected() ? com.cccis.cccone.app.ui.compose.theme.ColorKt.getPrimaryBlue() : com.cccis.cccone.app.ui.compose.theme.ColorKt.getGrey74(), RoundedCornerShapeKt.getCircleShape());
            Alignment center = Alignment.INSTANCE.getCenter();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap3 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM1466borderxT4_qwU);
            Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor3);
            } else {
                composerStartRestartGroup.useNode();
            }
            Composer composerM5689constructorimpl3 = Updater.m5689constructorimpl(composerStartRestartGroup);
            Updater.m5697setimpl(composerM5689constructorimpl3, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5697setimpl(composerM5689constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m5693initimpl(composerM5689constructorimpl3, Integer.valueOf(iHashCode3), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m5695reconcileimpl(composerM5689constructorimpl3, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m5697setimpl(composerM5689constructorimpl3, modifierMaterializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1344750584, "C:TimeClockSelectRepairOrderView.kt#7hypj7");
            if (TimeClockRepairOrderRow$lambda$0(stateCollectAsStateWithLifecycle).isSelected()) {
                composerStartRestartGroup.startReplaceGroup(1344792309);
                ComposerKt.sourceInformation(composerStartRestartGroup, "423@19129L47,422@19089L262");
                str2 = "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp";
                i4 = 1;
                snapshotMutationPolicy = null;
                IconKt.m3744Iconww6aTOc(PainterResources_androidKt.painterResource(R.drawable.checkmark_thin, composerStartRestartGroup, 0), (String) null, SizeKt.m2090size3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(10.0f)), Color.INSTANCE.m6624getWhite0d7_KjU(), composerStartRestartGroup, Painter.$stable | 3504, 0);
                composerStartRestartGroup = composerStartRestartGroup;
                composerStartRestartGroup.endReplaceGroup();
            } else {
                str2 = "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp";
                i4 = 1;
                snapshotMutationPolicy = null;
                composerStartRestartGroup.startReplaceGroup(1345061947);
                composerStartRestartGroup.endReplaceGroup();
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composerStartRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            Modifier modifierM2076height3ABfNKs2 = SizeKt.m2076height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, i4, snapshotMutationPolicy), Dp.m9424constructorimpl(80.0f));
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy2 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap4 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier4 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM2076height3ABfNKs2);
            Function0<ComposeUiNode> constructor4 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -553112988, str2);
            if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor4);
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
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -30254032, "C436@19541L4885:TimeClockSelectRepairOrderView.kt#7hypj7");
            Modifier modifierMatchParentSize = boxScopeInstance2.matchParentSize(Modifier.INSTANCE);
            composerStartRestartGroup.startReplaceGroup(-1003410150);
            ComposerKt.sourceInformation(composerStartRestartGroup, "CC(ConstraintLayout)P(3,4!1,2)414@18758L7,415@18785L31,416@18833L36,417@18904L34,418@18963L45,419@19034L53,421@19113L1030,445@20172L288,454@20553L33,456@20645L729,453@20495L885:ConstraintLayout.kt#fysre8");
            composerStartRestartGroup.startReplaceGroup(212064437);
            ComposerKt.sourceInformation(composerStartRestartGroup, "359@16265L33,360@16347L33,361@16401L70,362@16501L53,363@16587L101,366@16711L54,368@16821L1432,399@18263L441");
            composerStartRestartGroup.endReplaceGroup();
            ProvidableCompositionLocal<Density> localDensity = CompositionLocalsKt.getLocalDensity();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            Object objConsume = composerStartRestartGroup.consume(localDensity);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            Density density = (Density) objConsume;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 212145252, "CC(remember):ConstraintLayout.kt#9igjgp");
            Object objRememberedValue4 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue4 = new Measurer2(density);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
            }
            final Measurer2 measurer2 = (Measurer2) objRememberedValue4;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 212146793, "CC(remember):ConstraintLayout.kt#9igjgp");
            Object objRememberedValue5 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue5 = new ConstraintLayoutScope();
                composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
            }
            final ConstraintLayoutScope constraintLayoutScope = (ConstraintLayoutScope) objRememberedValue5;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 212149063, "CC(remember):ConstraintLayout.kt#9igjgp");
            Object objRememberedValue6 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue6 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, snapshotMutationPolicy, 2, snapshotMutationPolicy);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
            }
            final MutableState mutableState3 = (MutableState) objRememberedValue6;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 212150962, "CC(remember):ConstraintLayout.kt#9igjgp");
            Object objRememberedValue7 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue7 = new ConstraintSetForInlineDsl(constraintLayoutScope);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue7);
            }
            final ConstraintSetForInlineDsl constraintSetForInlineDsl = (ConstraintSetForInlineDsl) objRememberedValue7;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 212153242, "CC(remember):ConstraintLayout.kt#9igjgp");
            Object objRememberedValue8 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue8 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue8 = SnapshotStateKt.mutableStateOf(Unit.INSTANCE, SnapshotStateKt.neverEqualPolicy());
                composerStartRestartGroup.updateRememberedValue(objRememberedValue8);
            }
            final MutableState mutableState4 = (MutableState) objRememberedValue8;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 212156747, "CC(remember):ConstraintLayout.kt#9igjgp");
            final int i5 = 257;
            boolean zChangedInstance = composerStartRestartGroup.changedInstance(measurer2) | composerStartRestartGroup.changed(257);
            MeasurePolicy measurePolicyRememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance || measurePolicyRememberedValue == Composer.INSTANCE.getEmpty()) {
                measurePolicyRememberedValue = new MeasurePolicy() { // from class: com.cccis.cccone.views.home.timeclock.punchFlow.TimeClockSelectRepairOrderViewKt$TimeClockRepairOrderRow$lambda$6$0$1$$inlined$ConstraintLayout$2
                    @Override // androidx.compose.ui.layout.MeasurePolicy
                    /* JADX INFO: renamed from: measure-3p2s80s */
                    public final MeasureResult mo1232measure3p2s80s(MeasureScope measureScope, final List<? extends Measurable> list, long j) {
                        final LinkedHashMap linkedHashMap = new LinkedHashMap();
                        mutableState4.getValue();
                        long jM9824performMeasureDjhGOtQ = measurer2.m9824performMeasureDjhGOtQ(j, measureScope.getLayoutDirection(), constraintSetForInlineDsl, list, linkedHashMap, i5);
                        mutableState3.getValue();
                        int iM9595getWidthimpl = IntSize.m9595getWidthimpl(jM9824performMeasureDjhGOtQ);
                        int iM9594getHeightimpl = IntSize.m9594getHeightimpl(jM9824performMeasureDjhGOtQ);
                        final Measurer2 measurer3 = measurer2;
                        return MeasureScope.layout$default(measureScope, iM9595getWidthimpl, iM9594getHeightimpl, null, new Function1<Placeable.PlacementScope, Unit>() { // from class: com.cccis.cccone.views.home.timeclock.punchFlow.TimeClockSelectRepairOrderViewKt$TimeClockRepairOrderRow$lambda$6$0$1$$inlined$ConstraintLayout$2.1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Unit invoke(Placeable.PlacementScope placementScope) {
                                invoke2(placementScope);
                                return Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2(Placeable.PlacementScope placementScope) {
                                measurer3.performLayout(placementScope, list, linkedHashMap);
                            }
                        }, 4, null);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(measurePolicyRememberedValue);
            }
            MeasurePolicy measurePolicy = (MeasurePolicy) measurePolicyRememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 212189893, "CC(remember):ConstraintLayout.kt#9igjgp");
            Object objRememberedValue9 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue9 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue9 = (Function0) new Function0<Unit>() { // from class: com.cccis.cccone.views.home.timeclock.punchFlow.TimeClockSelectRepairOrderViewKt$TimeClockRepairOrderRow$lambda$6$0$1$$inlined$ConstraintLayout$3
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Unit invoke() {
                        invoke2();
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2() {
                        MutableState mutableState5 = mutableState3;
                        mutableState5.setValue(Boolean.valueOf(!((Boolean) mutableState5.getValue()).booleanValue()));
                        constraintSetForInlineDsl.setKnownDirty(true);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue9);
            }
            final Function0 function0 = (Function0) objRememberedValue9;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 212201830, "CC(remember):ConstraintLayout.kt#9igjgp");
            boolean zChangedInstance2 = composerStartRestartGroup.changedInstance(measurer2);
            Object objRememberedValue10 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance2 || objRememberedValue10 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue10 = (Function1) new Function1<SemanticsPropertyReceiver, Unit>() { // from class: com.cccis.cccone.views.home.timeclock.punchFlow.TimeClockSelectRepairOrderViewKt$TimeClockRepairOrderRow$lambda$6$0$1$$inlined$ConstraintLayout$4
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                        invoke2(semanticsPropertyReceiver);
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                        ToolingUtilsKt.setDesignInfoProvider(semanticsPropertyReceiver, measurer2);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue10);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            Composer composer2 = composerStartRestartGroup;
            LayoutKt.MultiMeasureLayout(SemanticsModifierKt.semantics$default(modifierMatchParentSize, false, (Function1) objRememberedValue10, 1, snapshotMutationPolicy), ComposableLambdaKt.rememberComposableLambda(1200550679, true, new Function2<Composer, Integer, Unit>() { // from class: com.cccis.cccone.views.home.timeclock.punchFlow.TimeClockSelectRepairOrderViewKt$TimeClockRepairOrderRow$lambda$6$0$1$$inlined$ConstraintLayout$5
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                    invoke(composer3, num.intValue());
                    return Unit.INSTANCE;
                }

                /* JADX WARN: Code duplicated, block: B:36:0x02cc  */
                /* JADX WARN: Code duplicated, block: B:41:0x0364  */
                /* JADX WARN: Code duplicated, block: B:46:0x03fd  */
                /* JADX WARN: Code duplicated, block: B:49:0x0489  */
                /* JADX WARN: Code duplicated, block: B:50:0x048e  */
                /* JADX WARN: Code duplicated, block: B:55:0x04b6  */
                /* JADX WARN: Code duplicated, block: B:58:0x050f  */
                /* JADX WARN: Code duplicated, block: B:61:0x051b  */
                /* JADX WARN: Code duplicated, block: B:62:0x051f  */
                /* JADX WARN: Code duplicated, block: B:65:0x05c4  */
                /* JADX WARN: Code duplicated, block: B:68:0x05d0  */
                /* JADX WARN: Code duplicated, block: B:70:? A[RETURN, SYNTHETIC] */
                public final void invoke(Composer composer3, int i6) {
                    ConstrainedLayoutReference constrainedLayoutReference;
                    ConstrainedLayoutReference constrainedLayoutReference2;
                    ConstrainedLayoutReference constrainedLayoutReference3;
                    String str3;
                    String str4;
                    String str5;
                    ConstrainedLayoutReference constrainedLayoutReference4;
                    String str6;
                    String str7;
                    ConstraintLayoutScope constraintLayoutScope2;
                    ConstrainedLayoutReference constrainedLayoutReference5;
                    ConstrainedLayoutReference constrainedLayoutReference6;
                    ConstrainedLayoutReference constrainedLayoutReference7;
                    ConstrainedLayoutReference constrainedLayoutReference8;
                    boolean zChanged3;
                    TimeClockSelectRepairOrderViewKt$TimeClockRepairOrderRow$3$1$2$1$3$1 timeClockSelectRepairOrderViewKt$TimeClockRepairOrderRow$3$1$2$1$3$1RememberedValue;
                    ConstrainedLayoutReference constrainedLayoutReference9;
                    boolean zChanged4;
                    TimeClockSelectRepairOrderViewKt$TimeClockRepairOrderRow$3$1$2$1$4$1 timeClockSelectRepairOrderViewKt$TimeClockRepairOrderRow$3$1$2$1$4$1RememberedValue;
                    ConstrainedLayoutReference constrainedLayoutReference10;
                    boolean zChanged5;
                    TimeClockSelectRepairOrderViewKt$TimeClockRepairOrderRow$3$1$2$1$5$1 timeClockSelectRepairOrderViewKt$TimeClockRepairOrderRow$3$1$2$1$5$1RememberedValue;
                    long secondaryGrey;
                    boolean zChanged6;
                    TimeClockSelectRepairOrderViewKt$TimeClockRepairOrderRow$3$1$2$1$6$1 timeClockSelectRepairOrderViewKt$TimeClockRepairOrderRow$3$1$2$1$6$1RememberedValue;
                    Function0<ComposeUiNode> constructor5;
                    Composer composer4 = composer3;
                    ComposerKt.sourceInformation(composer4, "C462@20987L9,467@21322L28:ConstraintLayout.kt#fysre8");
                    if ((i6 & 3) != 2 || !composer4.getSkipping()) {
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1200550679, i6, -1, "androidx.constraintlayout.compose.ConstraintLayout.<anonymous> (ConstraintLayout.kt:459)");
                        }
                        mutableState4.setValue(Unit.INSTANCE);
                        int helpersHashCode = constraintLayoutScope.getHelpersHashCode();
                        constraintLayoutScope.reset();
                        ConstraintLayoutScope constraintLayoutScope3 = constraintLayoutScope;
                        composer4.startReplaceGroup(1279392255);
                        ComposerKt.sourceInformation(composer4, "C448@20141L206,442@19840L1588,479@21676L302,475@21450L720,495@22416L217,491@22192L633,510@23099L308,506@22847L752,527@23946L155,522@23621L787:TimeClockSelectRepairOrderView.kt#7hypj7");
                        ConstraintLayoutScope.ConstrainedLayoutReferences constrainedLayoutReferencesCreateRefs = constraintLayoutScope3.createRefs();
                        ConstrainedLayoutReference constrainedLayoutReferenceComponent1 = constrainedLayoutReferencesCreateRefs.component1();
                        ConstrainedLayoutReference constrainedLayoutReferenceComponent2 = constrainedLayoutReferencesCreateRefs.component2();
                        ConstrainedLayoutReference constrainedLayoutReferenceComponent3 = constrainedLayoutReferencesCreateRefs.component3();
                        ConstrainedLayoutReference constrainedLayoutReferenceComponent4 = constrainedLayoutReferencesCreateRefs.component4();
                        ConstrainedLayoutReference constrainedLayoutReferenceComponent5 = constrainedLayoutReferencesCreateRefs.component5();
                        Alignment center2 = Alignment.INSTANCE.getCenter();
                        Modifier modifierM1455backgroundbw27NRU$default = BackgroundKt.m1455backgroundbw27NRU$default(ClipKt.clip(SizeKt.m2090size3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(58.0f)), RectangleShapeKt.getRectangleShape()), TimeClockSelectRepairOrderViewKt.photoWellBg, null, 2, null);
                        ComposerKt.sourceInformationMarkerStart(composer4, -1898380989, "CC(remember):TimeClockSelectRepairOrderView.kt#9igjgp");
                        TimeClockSelectRepairOrderViewKt$TimeClockRepairOrderRow$3$1$2$1$1$1 timeClockSelectRepairOrderViewKt$TimeClockRepairOrderRow$3$1$2$1$1$1RememberedValue = composer4.rememberedValue();
                        if (timeClockSelectRepairOrderViewKt$TimeClockRepairOrderRow$3$1$2$1$1$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                            timeClockSelectRepairOrderViewKt$TimeClockRepairOrderRow$3$1$2$1$1$1RememberedValue = TimeClockSelectRepairOrderViewKt$TimeClockRepairOrderRow$3$1$2$1$1$1.INSTANCE;
                            composer4.updateRememberedValue(timeClockSelectRepairOrderViewKt$TimeClockRepairOrderRow$3$1$2$1$1$1RememberedValue);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composer4);
                        Modifier modifierConstrainAs = constraintLayoutScope3.constrainAs(modifierM1455backgroundbw27NRU$default, constrainedLayoutReferenceComponent1, (Function1) timeClockSelectRepairOrderViewKt$TimeClockRepairOrderRow$3$1$2$1$1$1RememberedValue);
                        ComposerKt.sourceInformationMarkerStart(composer4, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                        MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy3 = BoxKt.maybeCachedBoxMeasurePolicy(center2, false);
                        ComposerKt.sourceInformationMarkerStart(composer4, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                        int iHashCode5 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer4, 0));
                        CompositionLocalMap currentCompositionLocalMap5 = composer4.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier5 = ComposedModifierKt.materializeModifier(composer4, modifierConstrainAs);
                        Function0<ComposeUiNode> constructor6 = ComposeUiNode.INSTANCE.getConstructor();
                        ComposerKt.sourceInformationMarkerStart(composer4, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                        if (!(composer4.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        composer4.startReusableNode();
                        if (composer4.getInserting()) {
                            composer4.createNode(constructor6);
                        } else {
                            composer4.useNode();
                        }
                        Composer composerM5689constructorimpl5 = Updater.m5689constructorimpl(composer4);
                        Updater.m5697setimpl(composerM5689constructorimpl5, measurePolicyMaybeCachedBoxMeasurePolicy3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m5697setimpl(composerM5689constructorimpl5, currentCompositionLocalMap5, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Updater.m5693initimpl(composerM5689constructorimpl5, Integer.valueOf(iHashCode5), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                        Updater.m5695reconcileimpl(composerM5689constructorimpl5, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                        Updater.m5697setimpl(composerM5689constructorimpl5, modifierMaterializeModifier5, ComposeUiNode.INSTANCE.getSetModifier());
                        ComposerKt.sourceInformationMarkerStart(composer4, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                        BoxScopeInstance boxScopeInstance3 = BoxScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart(composer4, -1594388671, "C:TimeClockSelectRepairOrderView.kt#7hypj7");
                        ImageLoadState imageLoadState = TimeClockSelectRepairOrderViewKt.TimeClockRepairOrderRow$lambda$0(stateCollectAsStateWithLifecycle).getImageLoadState();
                        if (TimeClockSelectRepairOrderViewKt.TimeClockRepairOrderRow$lambda$2(mutableState) != null) {
                            composer4.startReplaceGroup(-1436902322);
                            ComposerKt.sourceInformation(composer4, "455@20488L307");
                            ImageBitmap imageBitmapTimeClockRepairOrderRow$lambda$2 = TimeClockSelectRepairOrderViewKt.TimeClockRepairOrderRow$lambda$2(mutableState);
                            Intrinsics.checkNotNull(imageBitmapTimeClockRepairOrderRow$lambda$2);
                            str5 = "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo";
                            constrainedLayoutReference2 = constrainedLayoutReferenceComponent3;
                            constrainedLayoutReference3 = constrainedLayoutReferenceComponent4;
                            str3 = "C72@3469L9:Box.kt#2w3rfo";
                            constrainedLayoutReference = constrainedLayoutReferenceComponent5;
                            str4 = "CC(remember):TimeClockSelectRepairOrderView.kt#9igjgp";
                            ImageKt.m1512Image5hnEew(imageBitmapTimeClockRepairOrderRow$lambda$2, null, ClipKt.clip(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), RectangleShapeKt.getRectangleShape()), null, null, 0.0f, null, 0, composer3, 432, 248);
                            composer4 = composer3;
                            composer4.endReplaceGroup();
                        } else {
                            constrainedLayoutReference = constrainedLayoutReferenceComponent5;
                            constrainedLayoutReference2 = constrainedLayoutReferenceComponent3;
                            constrainedLayoutReference3 = constrainedLayoutReferenceComponent4;
                            str3 = "C72@3469L9:Box.kt#2w3rfo";
                            str4 = "CC(remember):TimeClockSelectRepairOrderView.kt#9igjgp";
                            str5 = "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo";
                            if ((imageLoadState instanceof ImageLoadState.Error) && ((ImageLoadState.Error) imageLoadState).getReason() == ImageLoadState.ImageLoadStateErrorReason.LoadFailed) {
                                composer4.startReplaceGroup(-1593817621);
                                ComposerKt.sourceInformation(composer4, "465@21021L51,464@20973L316");
                                IconKt.m3744Iconww6aTOc(PainterResources_androidKt.painterResource(R.drawable.ic_camera_no_photo, composer4, 0), "Photo failed to load", SizeKt.m2090size3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(28.0f)), com.cccis.cccone.app.ui.compose.theme.ColorKt.getRed(), composer4, Painter.$stable | 3504, 0);
                                composer4.endReplaceGroup();
                            } else {
                                composer4.startReplaceGroup(-1436875728);
                                ComposerKt.sourceInformation(composer4, "471@21327L53");
                                constrainedLayoutReference4 = constrainedLayoutReferenceComponent2;
                                str6 = "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp";
                                str7 = "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh";
                                constraintLayoutScope2 = constraintLayoutScope3;
                                constrainedLayoutReference5 = constrainedLayoutReferenceComponent1;
                                constrainedLayoutReference6 = constrainedLayoutReference2;
                                TextKt.m4297TextNvy7gAk("No Photo", null, com.cccis.cccone.app.ui.compose.theme.ColorKt.getLightText(), null, TextUnitKt.getSp(11), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer3, 24966, 0, 262122);
                                composer4 = composer3;
                                composer4.endReplaceGroup();
                            }
                            ComposerKt.sourceInformationMarkerEnd(composer4);
                            ComposerKt.sourceInformationMarkerEnd(composer4);
                            composer4.endNode();
                            ComposerKt.sourceInformationMarkerEnd(composer4);
                            ComposerKt.sourceInformationMarkerEnd(composer4);
                            ComposerKt.sourceInformationMarkerEnd(composer4);
                            String ownerName = TimeClockSelectRepairOrderViewKt.TimeClockRepairOrderRow$lambda$0(stateCollectAsStateWithLifecycle).getOwnerName();
                            Modifier modifierM2048paddingqDBjuR0$default = PaddingKt.m2048paddingqDBjuR0$default(Modifier.INSTANCE, Dp.m9424constructorimpl(10.0f), 0.0f, Dp.m9424constructorimpl(15.0f), 0.0f, 10, null);
                            String str8 = str4;
                            ComposerKt.sourceInformationMarkerStart(composer4, -1898331773, str8);
                            constrainedLayoutReference7 = constrainedLayoutReference5;
                            constrainedLayoutReference8 = constrainedLayoutReference6;
                            zChanged3 = composer4.changed(constrainedLayoutReference7) | composer4.changed(constrainedLayoutReference8);
                            timeClockSelectRepairOrderViewKt$TimeClockRepairOrderRow$3$1$2$1$3$1RememberedValue = composer4.rememberedValue();
                            if (!zChanged3 || timeClockSelectRepairOrderViewKt$TimeClockRepairOrderRow$3$1$2$1$3$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                                timeClockSelectRepairOrderViewKt$TimeClockRepairOrderRow$3$1$2$1$3$1RememberedValue = new TimeClockSelectRepairOrderViewKt$TimeClockRepairOrderRow$3$1$2$1$3$1(constrainedLayoutReference7, constrainedLayoutReference8);
                                composer4.updateRememberedValue(timeClockSelectRepairOrderViewKt$TimeClockRepairOrderRow$3$1$2$1$3$1RememberedValue);
                            }
                            ComposerKt.sourceInformationMarkerEnd(composer4);
                            ConstraintLayoutScope constraintLayoutScope4 = constraintLayoutScope2;
                            constrainedLayoutReference9 = constrainedLayoutReference4;
                            TextKt.m4297TextNvy7gAk(ownerName, constraintLayoutScope4.constrainAs(modifierM2048paddingqDBjuR0$default, constrainedLayoutReference4, (Function1) timeClockSelectRepairOrderViewKt$TimeClockRepairOrderRow$3$1$2$1$3$1RememberedValue), com.cccis.cccone.app.ui.compose.theme.ColorKt.getPrimaryText(), null, TextUnitKt.getSp(17), null, null, null, 0L, null, null, 0L, TextOverflow.INSTANCE.m9335getEllipsisgIe3tQ8(), false, 1, 0, null, null, composer3, 24960, 24960, 241640);
                            String truncatedJobNumber = TimeClockSelectRepairOrderViewKt.TimeClockRepairOrderRow$lambda$0(stateCollectAsStateWithLifecycle).getTruncatedJobNumber();
                            Modifier modifierM2048paddingqDBjuR0$default2 = PaddingKt.m2048paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, 0.0f, Dp.m9424constructorimpl(10.0f), 0.0f, 11, null);
                            ComposerKt.sourceInformationMarkerStart(composer3, -1898308178, str8);
                            zChanged4 = composer3.changed(constrainedLayoutReference9);
                            timeClockSelectRepairOrderViewKt$TimeClockRepairOrderRow$3$1$2$1$4$1RememberedValue = composer3.rememberedValue();
                            if (!zChanged4 || timeClockSelectRepairOrderViewKt$TimeClockRepairOrderRow$3$1$2$1$4$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                                timeClockSelectRepairOrderViewKt$TimeClockRepairOrderRow$3$1$2$1$4$1RememberedValue = new TimeClockSelectRepairOrderViewKt$TimeClockRepairOrderRow$3$1$2$1$4$1(constrainedLayoutReference9);
                                composer3.updateRememberedValue(timeClockSelectRepairOrderViewKt$TimeClockRepairOrderRow$3$1$2$1$4$1RememberedValue);
                            }
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            TextKt.m4297TextNvy7gAk(truncatedJobNumber, constraintLayoutScope4.constrainAs(modifierM2048paddingqDBjuR0$default2, constrainedLayoutReference8, (Function1) timeClockSelectRepairOrderViewKt$TimeClockRepairOrderRow$3$1$2$1$4$1RememberedValue), com.cccis.cccone.app.ui.compose.theme.ColorKt.getPrimaryBlue(), null, TextUnitKt.getSp(17), null, null, null, 0L, null, null, 0L, TextOverflow.INSTANCE.m9335getEllipsisgIe3tQ8(), false, 1, 0, null, null, composer3, 24960, 24960, 241640);
                            String vehicleDetails = TimeClockSelectRepairOrderViewKt.TimeClockRepairOrderRow$lambda$0(stateCollectAsStateWithLifecycle).getVehicleDetails();
                            Modifier modifierM2048paddingqDBjuR0$default3 = PaddingKt.m2048paddingqDBjuR0$default(Modifier.INSTANCE, Dp.m9424constructorimpl(10.0f), 0.0f, Dp.m9424constructorimpl(4.0f), Dp.m9424constructorimpl(10.0f), 2, null);
                            ComposerKt.sourceInformationMarkerStart(composer3, -1898286231, str8);
                            constrainedLayoutReference10 = constrainedLayoutReference;
                            zChanged5 = composer3.changed(constrainedLayoutReference7) | composer3.changed(constrainedLayoutReference10);
                            timeClockSelectRepairOrderViewKt$TimeClockRepairOrderRow$3$1$2$1$5$1RememberedValue = composer3.rememberedValue();
                            if (!zChanged5 || timeClockSelectRepairOrderViewKt$TimeClockRepairOrderRow$3$1$2$1$5$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                                timeClockSelectRepairOrderViewKt$TimeClockRepairOrderRow$3$1$2$1$5$1RememberedValue = new TimeClockSelectRepairOrderViewKt$TimeClockRepairOrderRow$3$1$2$1$5$1(constrainedLayoutReference7, constrainedLayoutReference10);
                                composer3.updateRememberedValue(timeClockSelectRepairOrderViewKt$TimeClockRepairOrderRow$3$1$2$1$5$1RememberedValue);
                            }
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            TextKt.m4297TextNvy7gAk(vehicleDetails, constraintLayoutScope4.constrainAs(modifierM2048paddingqDBjuR0$default3, constrainedLayoutReference3, (Function1) timeClockSelectRepairOrderViewKt$TimeClockRepairOrderRow$3$1$2$1$5$1RememberedValue), com.cccis.cccone.app.ui.compose.theme.ColorKt.getPrimaryText(), null, TextUnitKt.getSp(12), null, null, null, 0L, null, null, 0L, TextOverflow.INSTANCE.m9335getEllipsisgIe3tQ8(), false, 1, 0, null, null, composer3, 24960, 24960, 241640);
                            Modifier modifierM2090size3ABfNKs = SizeKt.m2090size3ABfNKs(PaddingKt.m2048paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, 0.0f, Dp.m9424constructorimpl(10.0f), Dp.m9424constructorimpl(5.0f), 3, null), Dp.m9424constructorimpl(24.0f));
                            if (TimeClockSelectRepairOrderViewKt.TimeClockRepairOrderRow$lambda$0(stateCollectAsStateWithLifecycle).isEstimator()) {
                                secondaryGrey = com.cccis.cccone.app.ui.compose.theme.ColorKt.getPrimaryBlue();
                            } else {
                                secondaryGrey = com.cccis.cccone.app.ui.compose.theme.ColorKt.getSecondaryGrey();
                            }
                            Modifier modifierM1455backgroundbw27NRU$default2 = BackgroundKt.m1455backgroundbw27NRU$default(modifierM2090size3ABfNKs, secondaryGrey, null, 2, null);
                            ComposerKt.sourceInformationMarkerStart(composer3, -1898259280, str8);
                            zChanged6 = composer3.changed(constrainedLayoutReference7);
                            timeClockSelectRepairOrderViewKt$TimeClockRepairOrderRow$3$1$2$1$6$1RememberedValue = composer3.rememberedValue();
                            if (!zChanged6 || timeClockSelectRepairOrderViewKt$TimeClockRepairOrderRow$3$1$2$1$6$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                                timeClockSelectRepairOrderViewKt$TimeClockRepairOrderRow$3$1$2$1$6$1RememberedValue = new TimeClockSelectRepairOrderViewKt$TimeClockRepairOrderRow$3$1$2$1$6$1(constrainedLayoutReference7);
                                composer3.updateRememberedValue(timeClockSelectRepairOrderViewKt$TimeClockRepairOrderRow$3$1$2$1$6$1RememberedValue);
                            }
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            Modifier modifierConstrainAs2 = constraintLayoutScope4.constrainAs(modifierM1455backgroundbw27NRU$default2, constrainedLayoutReference10, (Function1) timeClockSelectRepairOrderViewKt$TimeClockRepairOrderRow$3$1$2$1$6$1RememberedValue);
                            Alignment center3 = Alignment.INSTANCE.getCenter();
                            ComposerKt.sourceInformationMarkerStart(composer3, 1042775818, str5);
                            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy4 = BoxKt.maybeCachedBoxMeasurePolicy(center3, false);
                            ComposerKt.sourceInformationMarkerStart(composer3, -1159599143, str7);
                            int iHashCode6 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer3, 0));
                            CompositionLocalMap currentCompositionLocalMap6 = composer3.getCurrentCompositionLocalMap();
                            Modifier modifierMaterializeModifier6 = ComposedModifierKt.materializeModifier(composer3, modifierConstrainAs2);
                            constructor5 = ComposeUiNode.INSTANCE.getConstructor();
                            ComposerKt.sourceInformationMarkerStart(composer3, -553112988, str6);
                            if (!(composer3.getApplier() instanceof Applier)) {
                                ComposablesKt.invalidApplier();
                            }
                            composer3.startReusableNode();
                            if (composer3.getInserting()) {
                                composer3.createNode(constructor5);
                            } else {
                                composer3.useNode();
                            }
                            Composer composerM5689constructorimpl6 = Updater.m5689constructorimpl(composer3);
                            Updater.m5697setimpl(composerM5689constructorimpl6, measurePolicyMaybeCachedBoxMeasurePolicy4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                            Updater.m5697setimpl(composerM5689constructorimpl6, currentCompositionLocalMap6, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                            Updater.m5693initimpl(composerM5689constructorimpl6, Integer.valueOf(iHashCode6), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                            Updater.m5695reconcileimpl(composerM5689constructorimpl6, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                            Updater.m5697setimpl(composerM5689constructorimpl6, modifierMaterializeModifier6, ComposeUiNode.INSTANCE.getSetModifier());
                            ComposerKt.sourceInformationMarkerStart(composer3, 1833054614, str3);
                            BoxScopeInstance boxScopeInstance4 = BoxScopeInstance.INSTANCE;
                            ComposerKt.sourceInformationMarkerStart(composer3, 1365737881, "C533@24202L184:TimeClockSelectRepairOrderView.kt#7hypj7");
                            TextKt.m4297TextNvy7gAk(TimeClockSelectRepairOrderViewKt.TimeClockRepairOrderRow$lambda$0(stateCollectAsStateWithLifecycle).getEstimatorDetails(), null, Color.INSTANCE.m6624getWhite0d7_KjU(), null, TextUnitKt.getSp(12), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer3, 24960, 0, 262122);
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            composer3.endNode();
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            composer3.endReplaceGroup();
                            if (constraintLayoutScope.getHelpersHashCode() != helpersHashCode) {
                                EffectsKt.SideEffect(function0, composer3, 6);
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                                return;
                            }
                            return;
                        }
                        str6 = "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp";
                        constrainedLayoutReference5 = constrainedLayoutReferenceComponent1;
                        constrainedLayoutReference4 = constrainedLayoutReferenceComponent2;
                        constrainedLayoutReference6 = constrainedLayoutReference2;
                        str7 = "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh";
                        constraintLayoutScope2 = constraintLayoutScope3;
                        ComposerKt.sourceInformationMarkerEnd(composer4);
                        ComposerKt.sourceInformationMarkerEnd(composer4);
                        composer4.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer4);
                        ComposerKt.sourceInformationMarkerEnd(composer4);
                        ComposerKt.sourceInformationMarkerEnd(composer4);
                        String ownerName2 = TimeClockSelectRepairOrderViewKt.TimeClockRepairOrderRow$lambda$0(stateCollectAsStateWithLifecycle).getOwnerName();
                        Modifier modifierM2048paddingqDBjuR0$default4 = PaddingKt.m2048paddingqDBjuR0$default(Modifier.INSTANCE, Dp.m9424constructorimpl(10.0f), 0.0f, Dp.m9424constructorimpl(15.0f), 0.0f, 10, null);
                        String str9 = str4;
                        ComposerKt.sourceInformationMarkerStart(composer4, -1898331773, str9);
                        constrainedLayoutReference7 = constrainedLayoutReference5;
                        constrainedLayoutReference8 = constrainedLayoutReference6;
                        zChanged3 = composer4.changed(constrainedLayoutReference7) | composer4.changed(constrainedLayoutReference8);
                        timeClockSelectRepairOrderViewKt$TimeClockRepairOrderRow$3$1$2$1$3$1RememberedValue = composer4.rememberedValue();
                        if (!zChanged3) {
                            timeClockSelectRepairOrderViewKt$TimeClockRepairOrderRow$3$1$2$1$3$1RememberedValue = new TimeClockSelectRepairOrderViewKt$TimeClockRepairOrderRow$3$1$2$1$3$1(constrainedLayoutReference7, constrainedLayoutReference8);
                            composer4.updateRememberedValue(timeClockSelectRepairOrderViewKt$TimeClockRepairOrderRow$3$1$2$1$3$1RememberedValue);
                        } else {
                            timeClockSelectRepairOrderViewKt$TimeClockRepairOrderRow$3$1$2$1$3$1RememberedValue = new TimeClockSelectRepairOrderViewKt$TimeClockRepairOrderRow$3$1$2$1$3$1(constrainedLayoutReference7, constrainedLayoutReference8);
                            composer4.updateRememberedValue(timeClockSelectRepairOrderViewKt$TimeClockRepairOrderRow$3$1$2$1$3$1RememberedValue);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composer4);
                        ConstraintLayoutScope constraintLayoutScope5 = constraintLayoutScope2;
                        constrainedLayoutReference9 = constrainedLayoutReference4;
                        TextKt.m4297TextNvy7gAk(ownerName2, constraintLayoutScope5.constrainAs(modifierM2048paddingqDBjuR0$default4, constrainedLayoutReference4, (Function1) timeClockSelectRepairOrderViewKt$TimeClockRepairOrderRow$3$1$2$1$3$1RememberedValue), com.cccis.cccone.app.ui.compose.theme.ColorKt.getPrimaryText(), null, TextUnitKt.getSp(17), null, null, null, 0L, null, null, 0L, TextOverflow.INSTANCE.m9335getEllipsisgIe3tQ8(), false, 1, 0, null, null, composer3, 24960, 24960, 241640);
                        String truncatedJobNumber2 = TimeClockSelectRepairOrderViewKt.TimeClockRepairOrderRow$lambda$0(stateCollectAsStateWithLifecycle).getTruncatedJobNumber();
                        Modifier modifierM2048paddingqDBjuR0$default5 = PaddingKt.m2048paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, 0.0f, Dp.m9424constructorimpl(10.0f), 0.0f, 11, null);
                        ComposerKt.sourceInformationMarkerStart(composer3, -1898308178, str9);
                        zChanged4 = composer3.changed(constrainedLayoutReference9);
                        timeClockSelectRepairOrderViewKt$TimeClockRepairOrderRow$3$1$2$1$4$1RememberedValue = composer3.rememberedValue();
                        if (!zChanged4) {
                            timeClockSelectRepairOrderViewKt$TimeClockRepairOrderRow$3$1$2$1$4$1RememberedValue = new TimeClockSelectRepairOrderViewKt$TimeClockRepairOrderRow$3$1$2$1$4$1(constrainedLayoutReference9);
                            composer3.updateRememberedValue(timeClockSelectRepairOrderViewKt$TimeClockRepairOrderRow$3$1$2$1$4$1RememberedValue);
                        } else {
                            timeClockSelectRepairOrderViewKt$TimeClockRepairOrderRow$3$1$2$1$4$1RememberedValue = new TimeClockSelectRepairOrderViewKt$TimeClockRepairOrderRow$3$1$2$1$4$1(constrainedLayoutReference9);
                            composer3.updateRememberedValue(timeClockSelectRepairOrderViewKt$TimeClockRepairOrderRow$3$1$2$1$4$1RememberedValue);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        TextKt.m4297TextNvy7gAk(truncatedJobNumber2, constraintLayoutScope5.constrainAs(modifierM2048paddingqDBjuR0$default5, constrainedLayoutReference8, (Function1) timeClockSelectRepairOrderViewKt$TimeClockRepairOrderRow$3$1$2$1$4$1RememberedValue), com.cccis.cccone.app.ui.compose.theme.ColorKt.getPrimaryBlue(), null, TextUnitKt.getSp(17), null, null, null, 0L, null, null, 0L, TextOverflow.INSTANCE.m9335getEllipsisgIe3tQ8(), false, 1, 0, null, null, composer3, 24960, 24960, 241640);
                        String vehicleDetails2 = TimeClockSelectRepairOrderViewKt.TimeClockRepairOrderRow$lambda$0(stateCollectAsStateWithLifecycle).getVehicleDetails();
                        Modifier modifierM2048paddingqDBjuR0$default6 = PaddingKt.m2048paddingqDBjuR0$default(Modifier.INSTANCE, Dp.m9424constructorimpl(10.0f), 0.0f, Dp.m9424constructorimpl(4.0f), Dp.m9424constructorimpl(10.0f), 2, null);
                        ComposerKt.sourceInformationMarkerStart(composer3, -1898286231, str9);
                        constrainedLayoutReference10 = constrainedLayoutReference;
                        zChanged5 = composer3.changed(constrainedLayoutReference7) | composer3.changed(constrainedLayoutReference10);
                        timeClockSelectRepairOrderViewKt$TimeClockRepairOrderRow$3$1$2$1$5$1RememberedValue = composer3.rememberedValue();
                        if (!zChanged5) {
                            timeClockSelectRepairOrderViewKt$TimeClockRepairOrderRow$3$1$2$1$5$1RememberedValue = new TimeClockSelectRepairOrderViewKt$TimeClockRepairOrderRow$3$1$2$1$5$1(constrainedLayoutReference7, constrainedLayoutReference10);
                            composer3.updateRememberedValue(timeClockSelectRepairOrderViewKt$TimeClockRepairOrderRow$3$1$2$1$5$1RememberedValue);
                        } else {
                            timeClockSelectRepairOrderViewKt$TimeClockRepairOrderRow$3$1$2$1$5$1RememberedValue = new TimeClockSelectRepairOrderViewKt$TimeClockRepairOrderRow$3$1$2$1$5$1(constrainedLayoutReference7, constrainedLayoutReference10);
                            composer3.updateRememberedValue(timeClockSelectRepairOrderViewKt$TimeClockRepairOrderRow$3$1$2$1$5$1RememberedValue);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        TextKt.m4297TextNvy7gAk(vehicleDetails2, constraintLayoutScope5.constrainAs(modifierM2048paddingqDBjuR0$default6, constrainedLayoutReference3, (Function1) timeClockSelectRepairOrderViewKt$TimeClockRepairOrderRow$3$1$2$1$5$1RememberedValue), com.cccis.cccone.app.ui.compose.theme.ColorKt.getPrimaryText(), null, TextUnitKt.getSp(12), null, null, null, 0L, null, null, 0L, TextOverflow.INSTANCE.m9335getEllipsisgIe3tQ8(), false, 1, 0, null, null, composer3, 24960, 24960, 241640);
                        Modifier modifierM2090size3ABfNKs2 = SizeKt.m2090size3ABfNKs(PaddingKt.m2048paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, 0.0f, Dp.m9424constructorimpl(10.0f), Dp.m9424constructorimpl(5.0f), 3, null), Dp.m9424constructorimpl(24.0f));
                        if (TimeClockSelectRepairOrderViewKt.TimeClockRepairOrderRow$lambda$0(stateCollectAsStateWithLifecycle).isEstimator()) {
                            secondaryGrey = com.cccis.cccone.app.ui.compose.theme.ColorKt.getPrimaryBlue();
                        } else {
                            secondaryGrey = com.cccis.cccone.app.ui.compose.theme.ColorKt.getSecondaryGrey();
                        }
                        Modifier modifierM1455backgroundbw27NRU$default3 = BackgroundKt.m1455backgroundbw27NRU$default(modifierM2090size3ABfNKs2, secondaryGrey, null, 2, null);
                        ComposerKt.sourceInformationMarkerStart(composer3, -1898259280, str9);
                        zChanged6 = composer3.changed(constrainedLayoutReference7);
                        timeClockSelectRepairOrderViewKt$TimeClockRepairOrderRow$3$1$2$1$6$1RememberedValue = composer3.rememberedValue();
                        if (!zChanged6) {
                            timeClockSelectRepairOrderViewKt$TimeClockRepairOrderRow$3$1$2$1$6$1RememberedValue = new TimeClockSelectRepairOrderViewKt$TimeClockRepairOrderRow$3$1$2$1$6$1(constrainedLayoutReference7);
                            composer3.updateRememberedValue(timeClockSelectRepairOrderViewKt$TimeClockRepairOrderRow$3$1$2$1$6$1RememberedValue);
                        } else {
                            timeClockSelectRepairOrderViewKt$TimeClockRepairOrderRow$3$1$2$1$6$1RememberedValue = new TimeClockSelectRepairOrderViewKt$TimeClockRepairOrderRow$3$1$2$1$6$1(constrainedLayoutReference7);
                            composer3.updateRememberedValue(timeClockSelectRepairOrderViewKt$TimeClockRepairOrderRow$3$1$2$1$6$1RememberedValue);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        Modifier modifierConstrainAs3 = constraintLayoutScope5.constrainAs(modifierM1455backgroundbw27NRU$default3, constrainedLayoutReference10, (Function1) timeClockSelectRepairOrderViewKt$TimeClockRepairOrderRow$3$1$2$1$6$1RememberedValue);
                        Alignment center4 = Alignment.INSTANCE.getCenter();
                        ComposerKt.sourceInformationMarkerStart(composer3, 1042775818, str5);
                        MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy5 = BoxKt.maybeCachedBoxMeasurePolicy(center4, false);
                        ComposerKt.sourceInformationMarkerStart(composer3, -1159599143, str7);
                        int iHashCode7 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer3, 0));
                        CompositionLocalMap currentCompositionLocalMap7 = composer3.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier7 = ComposedModifierKt.materializeModifier(composer3, modifierConstrainAs3);
                        constructor5 = ComposeUiNode.INSTANCE.getConstructor();
                        ComposerKt.sourceInformationMarkerStart(composer3, -553112988, str6);
                        if (!(composer3.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        composer3.startReusableNode();
                        if (composer3.getInserting()) {
                            composer3.createNode(constructor5);
                        } else {
                            composer3.useNode();
                        }
                        Composer composerM5689constructorimpl7 = Updater.m5689constructorimpl(composer3);
                        Updater.m5697setimpl(composerM5689constructorimpl7, measurePolicyMaybeCachedBoxMeasurePolicy5, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m5697setimpl(composerM5689constructorimpl7, currentCompositionLocalMap7, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Updater.m5693initimpl(composerM5689constructorimpl7, Integer.valueOf(iHashCode7), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                        Updater.m5695reconcileimpl(composerM5689constructorimpl7, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                        Updater.m5697setimpl(composerM5689constructorimpl7, modifierMaterializeModifier7, ComposeUiNode.INSTANCE.getSetModifier());
                        ComposerKt.sourceInformationMarkerStart(composer3, 1833054614, str3);
                        BoxScopeInstance boxScopeInstance5 = BoxScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart(composer3, 1365737881, "C533@24202L184:TimeClockSelectRepairOrderView.kt#7hypj7");
                        TextKt.m4297TextNvy7gAk(TimeClockSelectRepairOrderViewKt.TimeClockRepairOrderRow$lambda$0(stateCollectAsStateWithLifecycle).getEstimatorDetails(), null, Color.INSTANCE.m6624getWhite0d7_KjU(), null, TextUnitKt.getSp(12), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer3, 24960, 0, 262122);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        composer3.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        composer3.endReplaceGroup();
                        if (constraintLayoutScope.getHelpersHashCode() != helpersHashCode) {
                            EffectsKt.SideEffect(function0, composer3, 6);
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                            return;
                        }
                        return;
                    }
                    composer4.skipToGroupEnd();
                }
            }, composerStartRestartGroup, 54), measurePolicy, composer2, 48, 0);
            composerStartRestartGroup = composer2;
            composerStartRestartGroup.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composerStartRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composerStartRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            DividerKt.m3624HorizontalDivider9IZ8Weo(null, Dp.m9424constructorimpl(1.0f), com.cccis.cccone.app.ui.compose.theme.ColorKt.getDividerGrey(), composerStartRestartGroup, 432, 1);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composerStartRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.home.timeclock.punchFlow.TimeClockSelectRepairOrderViewKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return TimeClockSelectRepairOrderViewKt.TimeClockRepairOrderRow$lambda$7(rowViewModel, onSelectionChange, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ImageBitmap TimeClockRepairOrderRow$lambda$2(MutableState<ImageBitmap> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TimeClockRepairOrderRow$lambda$5$0(Function1 function1, TimeClockRepairOrderViewModel timeClockRepairOrderViewModel, State state) {
        if (((Boolean) function1.invoke(Boolean.valueOf(!TimeClockRepairOrderRow$lambda$0(state).isSelected()))).booleanValue()) {
            timeClockRepairOrderViewModel.toggleSelection();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final TimeClockSelectRepairOrderModel TimeClockSelectRepairOrderView$lambda$1(State<TimeClockSelectRepairOrderModel> state) {
        return state.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final TimeClockRepairOrderModel TimeClockRepairOrderRow$lambda$0(State<TimeClockRepairOrderModel> state) {
        return state.getValue();
    }
}
