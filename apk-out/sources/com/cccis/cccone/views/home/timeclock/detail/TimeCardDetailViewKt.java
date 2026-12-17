package com.cccis.cccone.views.home.timeclock.detail;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.interaction.InteractionSourceKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.layout.WindowInsets;
import androidx.compose.foundation.layout.WindowInsetsPaddingKt;
import androidx.compose.foundation.layout.WindowInsets_androidKt;
import androidx.compose.foundation.lazy.LazyDslKt;
import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.material3.DividerKt;
import androidx.compose.material3.IconButtonKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.ProgressIndicatorKt;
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
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambda;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.saveable.RememberSaveableKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.painter.Painter;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.res.PainterResources_androidKt;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.compose.FlowExtKt;
import androidx.lifecycle.compose.LifecycleEffectKt;
import androidx.lifecycle.compose.LifecyclePauseOrDisposeEffectResult;
import androidx.lifecycle.compose.LifecycleResumePauseEffectScope;
import androidx.profileinstaller.ProfileVerifier;
import com.cccis.cccone.R;
import com.cccis.cccone.app.camera.fusionai.dataDetectors.PaddleTextPredictor;
import com.cccis.cccone.app.ui.compose.component.sheet.CCCModalSheetKt;
import com.cccis.cccone.app.ui.compose.compositionLocal.LocalAppDialogCompositionKt;
import com.cccis.cccone.app.ui.compose.theme.ColorKt;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.util.PunchValidationErrorModel;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.TimeClockHomeCardModel;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.TimeClockHomeCardViewModel;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockCardContent.ClockedInContentViewModel;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockCardContent.OnBreakContentViewModel;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockCardContent.TimeClockContentViewModelBase;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockPunch.punchConfirmation.PunchInConfirmationModel;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockPunch.selectPunchType.SelectPunchTypeViewModel;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timecardDetail.IPunchHistoryItem;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timecardDetail.PunchHistoryItemModel;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timecardDetail.TimeCardDetailCalendarDateItem;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timecardDetail.TimeCardDetailModel;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timecardDetail.TimeCardDetailViewModel;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timecardDetail.emptyHistoryAndError.PunchHistoryEmptyModel;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timecardDetail.emptyHistoryAndError.PunchHistoryErrorModel;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timecardDetail.roPunchHistoryDetail.ROPunchHistoryDetailItemModel;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timecardDetail.roPunchHistoryDetail.ROPunchHistoryDetailModel;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timecardDetail.roPunchHistoryDetail.ROPunchHistoryDetailViewModel;
import com.cccis.cccone.views.home.timeclock.PunchInConfirmationViewKt;
import com.cccis.cccone.views.home.timeclock.TimeClockHomeCardViewKt;
import com.cccis.cccone.views.home.timeclock.actions.TimeClockPunchActions;
import com.cccis.cccone.views.home.timeclock.actions.TimeClockPunchActionsKt;
import com.cccis.cccone.views.home.timeclock.punchFlow.TimeClockPunchFlowHostKt;
import com.cccis.cccone.views.home.timeclock.punchFlow.TimeClockPunchValidationErrorViewKt;
import com.cccis.framework.ui.android.ApplicationDialog;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KFunction;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.datetime.LocalDateTime;

/* JADX INFO: compiled from: TimeCardDetailView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000l\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\u001a\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0000\u001aW\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\t0\u000f2\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\t0\u00112\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00142\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0001H\u0001¢\u0006\u0002\u0010\u0016\u001a#\u0010\u0017\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u00182\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\t0\u000fH\u0001¢\u0006\u0002\u0010\u0019\u001a/\u0010\u001a\u001a\u00020\t2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\t0\u000f2\b\b\u0002\u0010\u001c\u001a\u00020\u001d2\b\b\u0002\u0010\u001e\u001a\u00020\u0005H\u0003¢\u0006\u0002\u0010\u001f\u001a)\u0010 \u001a\u00020\t2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\t0\u000f2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\t0\u000fH\u0001¢\u0006\u0002\u0010\"\u001a\r\u0010#\u001a\u00020\tH\u0001¢\u0006\u0002\u0010$\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0003X\u0082T¢\u0006\u0002\n\u0000¨\u0006%²\u0006\n\u0010&\u001a\u00020'X\u008a\u0084\u0002²\u0006\n\u0010\u0006\u001a\u00020\u0007X\u008a\u0084\u0002²\u0006\n\u0010(\u001a\u00020)X\u008a\u0084\u0002²\u0006\f\u0010*\u001a\u0004\u0018\u00010+X\u008a\u008e\u0002²\u0006\n\u0010,\u001a\u00020\u0005X\u008a\u008e\u0002²\u0006\n\u0010-\u001a\u00020\u0005X\u008a\u008e\u0002²\u0006\f\u0010.\u001a\u0004\u0018\u00010\u0001X\u008a\u008e\u0002²\u0006\f\u0010/\u001a\u0004\u0018\u00010\u0014X\u008a\u008e\u0002²\u0006\n\u00100\u001a\u00020\u0005X\u008a\u008e\u0002²\u0006\n\u00101\u001a\u00020\u0005X\u008a\u008e\u0002²\u0006\n\u0010&\u001a\u000202X\u008a\u0084\u0002"}, d2 = {"MSG_DATE_CHANGE", "", "RESTORE_SETTLE_WINDOW_MS", "", "shouldRefreshClockedInContent", "", "contentViewModel", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockCardContent/TimeClockContentViewModelBase;", "TimeCardDetailView", "", "viewModel", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timecardDetail/TimeCardDetailViewModel;", "homeCardViewModel", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/TimeClockHomeCardViewModel;", "onDismiss", "Lkotlin/Function0;", "onOpenRepairOrders", "Lkotlin/Function1;", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timecardDetail/PunchHistoryItemModel;", "restoreDate", "Lkotlinx/datetime/LocalDateTime;", "restoreRoItemId", "(Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timecardDetail/TimeCardDetailViewModel;Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/TimeClockHomeCardViewModel;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlinx/datetime/LocalDateTime;Ljava/lang/String;Landroidx/compose/runtime/Composer;II)V", "ROPunchHistoryDetailView", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timecardDetail/roPunchHistoryDetail/ROPunchHistoryDetailViewModel;", "(Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timecardDetail/roPunchHistoryDetail/ROPunchHistoryDetailViewModel;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "TimeCardDetailBackButton", "onBack", "modifier", "Landroidx/compose/ui/Modifier;", "showLabel", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;ZLandroidx/compose/runtime/Composer;II)V", "TimeCardDetailHeader", "onCalendar", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "TimeCardDetailLoadingOverlay", "(Landroidx/compose/runtime/Composer;I)V", "androidApp", "model", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timecardDetail/TimeCardDetailModel;", "homeCardModel", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/TimeClockHomeCardModel;", "dateChangeJob", "Lkotlinx/coroutines/Job;", "isDateLoading", "isCalendarOpen", "pendingRoRestoreId", "pendingSnapRestoreDate", "restoreDateConsumed", "restoreRoConsumed", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timecardDetail/roPunchHistoryDetail/ROPunchHistoryDetailModel;"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class TimeCardDetailViewKt {
    private static final String MSG_DATE_CHANGE = "Unable to load time card for the selected date.";
    private static final long RESTORE_SETTLE_WINDOW_MS = 4000;

    static final Unit ROPunchHistoryDetailView$lambda$2(ROPunchHistoryDetailViewModel rOPunchHistoryDetailViewModel, Function0 function0, int i, Composer composer, int i2) {
        ROPunchHistoryDetailView(rOPunchHistoryDetailViewModel, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit TimeCardDetailBackButton$lambda$1(Function0 function0, Modifier modifier, boolean z, int i, int i2, Composer composer, int i3) {
        TimeCardDetailBackButton(function0, modifier, z, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    static final Unit TimeCardDetailHeader$lambda$1(Function0 function0, Function0 function1, int i, Composer composer, int i2) {
        TimeCardDetailHeader(function0, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit TimeCardDetailLoadingOverlay$lambda$3(int i, Composer composer, int i2) {
        TimeCardDetailLoadingOverlay(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit TimeCardDetailView$lambda$36(TimeCardDetailViewModel timeCardDetailViewModel, TimeClockHomeCardViewModel timeClockHomeCardViewModel, Function0 function0, Function1 function1, LocalDateTime localDateTime, String str, int i, int i2, Composer composer, int i3) {
        TimeCardDetailView(timeCardDetailViewModel, timeClockHomeCardViewModel, function0, function1, localDateTime, str, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    public static final boolean shouldRefreshClockedInContent(TimeClockContentViewModelBase contentViewModel) {
        Intrinsics.checkNotNullParameter(contentViewModel, "contentViewModel");
        return (contentViewModel instanceof ClockedInContentViewModel) || (contentViewModel instanceof OnBreakContentViewModel);
    }

    /* JADX WARN: Code duplicated, block: B:101:0x02c3  */
    /* JADX WARN: Code duplicated, block: B:105:0x02da  */
    /* JADX WARN: Code duplicated, block: B:108:0x0318  */
    /* JADX WARN: Code duplicated, block: B:109:0x0324  */
    /* JADX WARN: Code duplicated, block: B:112:0x0342  */
    /* JADX WARN: Code duplicated, block: B:115:0x037d  */
    /* JADX WARN: Code duplicated, block: B:116:0x037f  */
    /* JADX WARN: Code duplicated, block: B:119:0x0387  */
    /* JADX WARN: Code duplicated, block: B:123:0x0398  */
    /* JADX WARN: Code duplicated, block: B:126:0x03ca  */
    /* JADX WARN: Code duplicated, block: B:128:0x03d2  */
    /* JADX WARN: Code duplicated, block: B:131:0x03f9  */
    /* JADX WARN: Code duplicated, block: B:133:0x0414  */
    /* JADX WARN: Code duplicated, block: B:135:0x041c  */
    /* JADX WARN: Code duplicated, block: B:137:0x0485  */
    /* JADX WARN: Code duplicated, block: B:140:0x049f  */
    /* JADX WARN: Code duplicated, block: B:141:0x04a9  */
    /* JADX WARN: Code duplicated, block: B:143:0x04c4  */
    /* JADX WARN: Code duplicated, block: B:145:0x04cc  */
    /* JADX WARN: Code duplicated, block: B:149:0x04f0  */
    /* JADX WARN: Code duplicated, block: B:150:0x0500  */
    /* JADX WARN: Code duplicated, block: B:152:0x051b  */
    /* JADX WARN: Code duplicated, block: B:154:0x0523  */
    /* JADX WARN: Code duplicated, block: B:157:0x0540  */
    /* JADX WARN: Code duplicated, block: B:159:0x0548  */
    /* JADX WARN: Code duplicated, block: B:163:0x0576  */
    /* JADX WARN: Code duplicated, block: B:165:0x058b  */
    /* JADX WARN: Code duplicated, block: B:166:0x0590  */
    /* JADX WARN: Code duplicated, block: B:169:0x05a3  */
    /* JADX WARN: Code duplicated, block: B:170:0x05ae  */
    /* JADX WARN: Code duplicated, block: B:173:0x05cf  */
    /* JADX WARN: Code duplicated, block: B:177:0x05e8  */
    /* JADX WARN: Code duplicated, block: B:179:0x0618  */
    /* JADX WARN: Code duplicated, block: B:182:0x0692  */
    /* JADX WARN: Code duplicated, block: B:185:0x069e  */
    /* JADX WARN: Code duplicated, block: B:186:0x06a2  */
    /* JADX WARN: Code duplicated, block: B:189:0x073e  */
    /* JADX WARN: Code duplicated, block: B:192:0x074a  */
    /* JADX WARN: Code duplicated, block: B:193:0x074e  */
    /* JADX WARN: Code duplicated, block: B:196:0x07ad  */
    /* JADX WARN: Code duplicated, block: B:199:0x07db  */
    /* JADX WARN: Code duplicated, block: B:201:0x07e3  */
    /* JADX WARN: Code duplicated, block: B:204:0x0806  */
    /* JADX WARN: Code duplicated, block: B:206:0x080e  */
    /* JADX WARN: Code duplicated, block: B:209:0x0830  */
    /* JADX WARN: Code duplicated, block: B:211:0x0838  */
    /* JADX WARN: Code duplicated, block: B:214:0x085c  */
    /* JADX WARN: Code duplicated, block: B:217:0x0867  */
    /* JADX WARN: Code duplicated, block: B:221:0x088c  */
    /* JADX WARN: Code duplicated, block: B:223:0x0894  */
    /* JADX WARN: Code duplicated, block: B:226:0x08b8  */
    /* JADX WARN: Code duplicated, block: B:229:0x08c3  */
    /* JADX WARN: Code duplicated, block: B:233:0x0928  */
    /* JADX WARN: Code duplicated, block: B:237:0x0938  */
    /* JADX WARN: Code duplicated, block: B:240:0x09c5  */
    /* JADX WARN: Code duplicated, block: B:243:0x09d1  */
    /* JADX WARN: Code duplicated, block: B:244:0x09d5  */
    /* JADX WARN: Code duplicated, block: B:247:0x0a2b  */
    /* JADX WARN: Code duplicated, block: B:249:0x0a4e  */
    /* JADX WARN: Code duplicated, block: B:251:0x0a56  */
    /* JADX WARN: Code duplicated, block: B:253:0x0a7e  */
    /* JADX WARN: Code duplicated, block: B:255:0x0a8f  */
    /* JADX WARN: Code duplicated, block: B:256:0x0aaa  */
    /* JADX WARN: Code duplicated, block: B:259:0x0af8  */
    /* JADX WARN: Code duplicated, block: B:260:0x0b0b  */
    /* JADX WARN: Code duplicated, block: B:263:0x0b2c  */
    /* JADX WARN: Code duplicated, block: B:265:0x0b32  */
    /* JADX WARN: Code duplicated, block: B:268:0x0b3e  */
    /* JADX WARN: Code duplicated, block: B:270:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:44:0x0090  */
    /* JADX WARN: Code duplicated, block: B:45:0x0092  */
    /* JADX WARN: Code duplicated, block: B:47:0x0095  */
    /* JADX WARN: Code duplicated, block: B:49:0x009d  */
    /* JADX WARN: Code duplicated, block: B:50:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:55:0x00af  */
    /* JADX WARN: Code duplicated, block: B:56:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:59:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:61:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:62:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:64:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:67:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:70:0x0143  */
    /* JADX WARN: Code duplicated, block: B:73:0x016e  */
    /* JADX WARN: Code duplicated, block: B:76:0x018c  */
    /* JADX WARN: Code duplicated, block: B:79:0x01b0  */
    /* JADX WARN: Code duplicated, block: B:80:0x01c0  */
    /* JADX WARN: Code duplicated, block: B:83:0x01d9  */
    /* JADX WARN: Code duplicated, block: B:84:0x01e5  */
    /* JADX WARN: Code duplicated, block: B:87:0x0200  */
    /* JADX WARN: Code duplicated, block: B:88:0x020a  */
    /* JADX WARN: Code duplicated, block: B:91:0x0233  */
    /* JADX WARN: Code duplicated, block: B:95:0x024c  */
    /* JADX WARN: Code duplicated, block: B:98:0x0298  */
    public static final void TimeCardDetailView(final TimeCardDetailViewModel timeCardDetailViewModel, final TimeClockHomeCardViewModel timeClockHomeCardViewModel, final Function0<Unit> onDismiss, final Function1<? super PunchHistoryItemModel, Unit> onOpenRepairOrders, LocalDateTime localDateTime, String str, Composer composer, final int i, final int i2) {
        int i3;
        int i4;
        String str2;
        int i5;
        boolean z;
        LocalDateTime localDateTime2;
        final String str3;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        LocalDateTime localDateTime3;
        String str4;
        State stateCollectAsStateWithLifecycle;
        ApplicationDialog applicationDialog;
        final TimeClockPunchActions timeClockPunchActionsRememberTimeClockPunchActions;
        Object objRememberedValue;
        CoroutineScope coroutineScope;
        Object objRememberedValue2;
        int i6;
        MutableState mutableState;
        Object objRememberedValue3;
        MutableState mutableState2;
        Object objRememberedValue4;
        MutableState mutableState3;
        Object objRememberedValue5;
        MutableState mutableState4;
        Object objRememberedValue6;
        MutableState mutableState5;
        boolean zChangedInstance;
        ApplicationDialog applicationDialog2;
        MutableState mutableState6;
        MutableState mutableState7;
        CoroutineScope coroutineScope2;
        TimeCardDetailViewKt$TimeCardDetailView$1$1 timeCardDetailViewKt$TimeCardDetailView$1$1;
        int i7;
        final MutableState mutableState8;
        Object objRememberedValue7;
        MutableState mutableState9;
        boolean zChanged;
        int i8;
        final TimeClockHomeCardViewModel timeClockHomeCardViewModel2;
        LocalDateTime localDateTime4;
        MutableState mutableState10;
        TimeCardDetailViewModel timeCardDetailViewModel2;
        CoroutineScope coroutineScope3;
        TimeCardDetailViewKt$TimeCardDetailView$2$1 timeCardDetailViewKt$TimeCardDetailView$2$1;
        TimeCardDetailViewKt$TimeCardDetailView$3$1 timeCardDetailViewKt$TimeCardDetailView$3$1RememberedValue;
        Object objRememberedValue8;
        MutableState mutableState11;
        boolean z2;
        boolean z3;
        TimeCardDetailViewKt$TimeCardDetailView$4$1 timeCardDetailViewKt$TimeCardDetailView$4$1RememberedValue;
        State state;
        boolean zChangedInstance2;
        Object objRememberedValue9;
        final State state2;
        final SelectPunchTypeViewModel value;
        String str5;
        final TimeClockPunchActions timeClockPunchActions;
        int i9;
        PunchInConfirmationModel value2;
        boolean zChangedInstance3;
        Object objRememberedValue10;
        PunchValidationErrorModel value3;
        boolean zChangedInstance4;
        Object objRememberedValue11;
        boolean zChangedInstance5;
        TimeCardDetailViewKt$TimeCardDetailView$9$2$1 timeCardDetailViewKt$TimeCardDetailView$9$2$1RememberedValue;
        String str6;
        CoroutineScope coroutineScope4;
        Composer composer2;
        final TimeCardDetailViewModel timeCardDetailViewModel3;
        MutableState mutableState12;
        final CoroutineScope coroutineScope5;
        final ApplicationDialog applicationDialog3;
        MutableState mutableState13;
        final MutableState mutableState14;
        TimeClockPunchActions timeClockPunchActions2;
        final MutableState mutableState15;
        final MutableState mutableState16;
        Function0<ComposeUiNode> constructor;
        Function0<ComposeUiNode> constructor2;
        final MutableState mutableState17;
        Object objRememberedValue12;
        int i10;
        boolean zChangedInstance6;
        TimeCardDetailViewKt$TimeCardDetailView$12$1$2$1 timeCardDetailViewKt$TimeCardDetailView$12$1$2$1RememberedValue;
        boolean zChangedInstance7;
        TimeCardDetailViewKt$TimeCardDetailView$12$1$3$1 timeCardDetailViewKt$TimeCardDetailView$12$1$3$1RememberedValue;
        Function0 function0;
        boolean zChangedInstance8;
        TimeCardDetailViewKt$TimeCardDetailView$12$1$4$1 timeCardDetailViewKt$TimeCardDetailView$12$1$4$1RememberedValue;
        boolean zChangedInstance9;
        TimeCardDetailViewKt$TimeCardDetailView$12$1$5$1 timeCardDetailViewKt$TimeCardDetailView$12$1$5$1RememberedValue;
        Function0 function1;
        boolean zChangedInstance10;
        TimeCardDetailViewKt$TimeCardDetailView$12$1$6$1 timeCardDetailViewKt$TimeCardDetailView$12$1$6$1RememberedValue;
        Function0 function2;
        boolean zChangedInstance11;
        TimeCardDetailViewKt$TimeCardDetailView$12$1$7$1 timeCardDetailViewKt$TimeCardDetailView$12$1$7$1RememberedValue;
        Function0 function3;
        Composer composer3;
        String str7;
        boolean zChangedInstance12;
        Object obj;
        String str8;
        ApplicationDialog applicationDialog4;
        Function0<ComposeUiNode> constructor3;
        boolean zChanged2;
        Object objRememberedValue13;
        TimeCardDetailCalendarDateItem selectedDateItem;
        LocalDateTime date;
        Object objRememberedValue14;
        final MutableState mutableState18;
        boolean zChangedInstance13;
        Object obj2;
        boolean zChangedInstance14;
        Object objRememberedValue15;
        TimeCardDetailViewModel viewModel = timeCardDetailViewModel;
        TimeClockHomeCardViewModel homeCardViewModel = timeClockHomeCardViewModel;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(homeCardViewModel, "homeCardViewModel");
        Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
        Intrinsics.checkNotNullParameter(onOpenRepairOrders, "onOpenRepairOrders");
        Composer composerStartRestartGroup = composer.startRestartGroup(-642925994);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(TimeCardDetailView)N(viewModel,homeCardViewModel,onDismiss,onOpenRepairOrders,restoreDate,restoreRoItemId)101@5530L29,102@5623L29,103@5702L29,106@5888L7,107@5914L71,108@6002L24,109@6052L39,110@6117L34,111@6178L34,112@6243L44,116@6500L40,136@7205L706,136@7160L751,153@7995L25,153@7978L42,155@8125L139,155@8086L178,164@8495L162,164@8469L188,171@8739L25,171@8722L42,173@8902L451,173@8842L511,187@9432L251,187@9391L292,238@11484L2112:TimeCardDetailView.kt#4ah4c0");
        if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changedInstance(viewModel) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(homeCardViewModel) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(onDismiss) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(onOpenRepairOrders) ? 2048 : 1024;
        }
        int i11 = i2 & 16;
        if (i11 == 0) {
            if ((i & 24576) == 0) {
                i3 |= composerStartRestartGroup.changedInstance(localDateTime) ? 16384 : 8192;
            }
            i4 = i2 & 32;
            if (i4 != 0) {
                if ((196608 & i) == 0) {
                    str2 = str;
                    if (composerStartRestartGroup.changed(str2)) {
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
                    composerStartRestartGroup.skipToGroupEnd();
                    localDateTime2 = localDateTime;
                    str3 = str2;
                } else {
                    if (i11 != 0) {
                        localDateTime3 = null;
                    } else {
                        localDateTime3 = localDateTime;
                    }
                    if (i4 != 0) {
                        str2 = null;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-642925994, i3, -1, "com.cccis.cccone.views.home.timeclock.detail.TimeCardDetailView (TimeCardDetailView.kt:100)");
                    }
                    str4 = str2;
                    stateCollectAsStateWithLifecycle = FlowExtKt.collectAsStateWithLifecycle(viewModel.getModel(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, composerStartRestartGroup, 0, 7);
                    State stateCollectAsStateWithLifecycle2 = FlowExtKt.collectAsStateWithLifecycle(homeCardViewModel.getContentViewModel(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, composerStartRestartGroup, 0, 7);
                    State stateCollectAsStateWithLifecycle3 = FlowExtKt.collectAsStateWithLifecycle(homeCardViewModel.getModel(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, composerStartRestartGroup, 0, 7);
                    ProvidableCompositionLocal<ApplicationDialog> localAppDialog = LocalAppDialogCompositionKt.getLocalAppDialog();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                    Object objConsume = composerStartRestartGroup.consume(localAppDialog);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    applicationDialog = (ApplicationDialog) objConsume;
                    int i12 = (i3 >> 3) & 14;
                    timeClockPunchActionsRememberTimeClockPunchActions = TimeClockPunchActionsKt.rememberTimeClockPunchActions(homeCardViewModel, applicationDialog, composerStartRestartGroup, i12);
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
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 623440125, "CC(remember):TimeCardDetailView.kt#9igjgp");
                    objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                    i6 = i3;
                    if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    mutableState = (MutableState) objRememberedValue2;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 623442200, "CC(remember):TimeCardDetailView.kt#9igjgp");
                    objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                        MutableState mutableStateMutableStateOf$default = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                        composerStartRestartGroup.updateRememberedValue(mutableStateMutableStateOf$default);
                        objRememberedValue3 = mutableStateMutableStateOf$default;
                    }
                    mutableState2 = (MutableState) objRememberedValue3;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 623444152, "CC(remember):TimeCardDetailView.kt#9igjgp");
                    objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                    }
                    mutableState3 = (MutableState) objRememberedValue4;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 623446242, "CC(remember):TimeCardDetailView.kt#9igjgp");
                    objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue5 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(str4, null, 2, null);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                    }
                    mutableState4 = (MutableState) objRememberedValue5;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 623454462, "CC(remember):TimeCardDetailView.kt#9igjgp");
                    objRememberedValue6 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue6 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(localDateTime3, null, 2, null);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
                    }
                    mutableState5 = (MutableState) objRememberedValue6;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 623477688, "CC(remember):TimeCardDetailView.kt#9igjgp");
                    zChangedInstance = composerStartRestartGroup.changedInstance(homeCardViewModel) | composerStartRestartGroup.changedInstance(viewModel) | composerStartRestartGroup.changedInstance(coroutineScope) | composerStartRestartGroup.changedInstance(applicationDialog);
                    Object objRememberedValue16 = composerStartRestartGroup.rememberedValue();
                    if (!zChangedInstance || objRememberedValue16 == Composer.INSTANCE.getEmpty()) {
                        applicationDialog2 = applicationDialog;
                        mutableState6 = mutableState2;
                        TimeCardDetailViewKt$TimeCardDetailView$1$1 timeCardDetailViewKt$TimeCardDetailView$1$2 = new TimeCardDetailViewKt$TimeCardDetailView$1$1(timeClockHomeCardViewModel, viewModel, mutableState5, coroutineScope, mutableState, applicationDialog2, mutableState6, null);
                        homeCardViewModel = timeClockHomeCardViewModel;
                        mutableState5 = mutableState5;
                        mutableState7 = mutableState;
                        viewModel = viewModel;
                        coroutineScope2 = coroutineScope;
                        timeCardDetailViewKt$TimeCardDetailView$1$1 = timeCardDetailViewKt$TimeCardDetailView$1$2;
                        composerStartRestartGroup.updateRememberedValue(timeCardDetailViewKt$TimeCardDetailView$1$1);
                    } else {
                        coroutineScope2 = coroutineScope;
                        applicationDialog2 = applicationDialog;
                        mutableState6 = mutableState2;
                        timeCardDetailViewKt$TimeCardDetailView$1$1 = objRememberedValue16;
                        mutableState7 = mutableState;
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    i7 = i6 & 14;
                    mutableState8 = mutableState5;
                    EffectsKt.LaunchedEffect(viewModel, homeCardViewModel, (Function2) timeCardDetailViewKt$TimeCardDetailView$1$1, composerStartRestartGroup, i6 & 126);
                    Object[] objArr = new Object[0];
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 623502287, "CC(remember):TimeCardDetailView.kt#9igjgp");
                    objRememberedValue7 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue7 = new Function0() { // from class: com.cccis.cccone.views.home.timeclock.detail.TimeCardDetailViewKt$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return TimeCardDetailViewKt.TimeCardDetailView$lambda$19$0();
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue7);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    mutableState9 = (MutableState) RememberSaveableKt.rememberSaveable(objArr, (Function0) objRememberedValue7, composerStartRestartGroup, 48);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 623506561, "CC(remember):TimeCardDetailView.kt#9igjgp");
                    zChanged = composerStartRestartGroup.changed(mutableState9) | composerStartRestartGroup.changedInstance(localDateTime3);
                    Object objRememberedValue17 = composerStartRestartGroup.rememberedValue();
                    if (!zChanged || objRememberedValue17 == Composer.INSTANCE.getEmpty()) {
                        i8 = i7;
                        TimeCardDetailViewModel timeCardDetailViewModel4 = viewModel;
                        MutableState mutableState19 = mutableState7;
                        CoroutineScope coroutineScope6 = coroutineScope2;
                        LocalDateTime localDateTime5 = localDateTime3;
                        timeClockHomeCardViewModel2 = timeClockHomeCardViewModel;
                        TimeCardDetailViewKt$TimeCardDetailView$2$1 timeCardDetailViewKt$TimeCardDetailView$2$2 = new TimeCardDetailViewKt$TimeCardDetailView$2$1(localDateTime5, mutableState9, coroutineScope6, mutableState19, timeCardDetailViewModel4, applicationDialog2, mutableState6, null);
                        localDateTime4 = localDateTime5;
                        mutableState10 = mutableState19;
                        timeCardDetailViewModel2 = timeCardDetailViewModel4;
                        coroutineScope3 = coroutineScope6;
                        timeCardDetailViewKt$TimeCardDetailView$2$1 = timeCardDetailViewKt$TimeCardDetailView$2$2;
                        composerStartRestartGroup.updateRememberedValue(timeCardDetailViewKt$TimeCardDetailView$2$1);
                    } else {
                        timeClockHomeCardViewModel2 = homeCardViewModel;
                        localDateTime4 = localDateTime3;
                        mutableState10 = mutableState7;
                        i8 = i7;
                        timeCardDetailViewKt$TimeCardDetailView$2$1 = objRememberedValue17;
                        coroutineScope3 = coroutineScope2;
                        timeCardDetailViewModel2 = viewModel;
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    EffectsKt.LaunchedEffect(timeCardDetailViewModel2, localDateTime4, (Function2) timeCardDetailViewKt$TimeCardDetailView$2$1, composerStartRestartGroup, ((i6 >> 9) & 112) | i8);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 623518424, "CC(remember):TimeCardDetailView.kt#9igjgp");
                    timeCardDetailViewKt$TimeCardDetailView$3$1RememberedValue = composerStartRestartGroup.rememberedValue();
                    if (timeCardDetailViewKt$TimeCardDetailView$3$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                        timeCardDetailViewKt$TimeCardDetailView$3$1RememberedValue = new TimeCardDetailViewKt$TimeCardDetailView$3$1(mutableState8, null);
                        composerStartRestartGroup.updateRememberedValue(timeCardDetailViewKt$TimeCardDetailView$3$1RememberedValue);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    EffectsKt.LaunchedEffect(timeCardDetailViewModel2, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) timeCardDetailViewKt$TimeCardDetailView$3$1RememberedValue, composerStartRestartGroup, i8);
                    Object[] objArr2 = new Object[0];
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 623526095, "CC(remember):TimeCardDetailView.kt#9igjgp");
                    objRememberedValue8 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue8 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue8 = new Function0() { // from class: com.cccis.cccone.views.home.timeclock.detail.TimeCardDetailViewKt$$ExternalSyntheticLambda14
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return TimeCardDetailViewKt.TimeCardDetailView$lambda$24$0();
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue8);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    mutableState11 = (MutableState) RememberSaveableKt.rememberSaveable(objArr2, (Function0) objRememberedValue8, composerStartRestartGroup, 48);
                    List<IPunchHistoryItem> punchHistoryItems = TimeCardDetailView$lambda$0(stateCollectAsStateWithLifecycle).getPunchHistoryItems();
                    String strTimeCardDetailView$lambda$13 = TimeCardDetailView$lambda$13(mutableState4);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 623531737, "CC(remember):TimeCardDetailView.kt#9igjgp");
                    boolean zChanged3 = composerStartRestartGroup.changed(mutableState11) | composerStartRestartGroup.changed(stateCollectAsStateWithLifecycle);
                    localDateTime2 = localDateTime4;
                    if ((i6 & 7168) == 2048) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    z3 = z2 | zChanged3;
                    timeCardDetailViewKt$TimeCardDetailView$4$1RememberedValue = composerStartRestartGroup.rememberedValue();
                    if (!z3 || timeCardDetailViewKt$TimeCardDetailView$4$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                        state = stateCollectAsStateWithLifecycle;
                        timeCardDetailViewKt$TimeCardDetailView$4$1RememberedValue = new TimeCardDetailViewKt$TimeCardDetailView$4$1(mutableState11, mutableState4, state, onOpenRepairOrders, null);
                        composerStartRestartGroup.updateRememberedValue(timeCardDetailViewKt$TimeCardDetailView$4$1RememberedValue);
                    } else {
                        state = stateCollectAsStateWithLifecycle;
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    EffectsKt.LaunchedEffect(punchHistoryItems, strTimeCardDetailView$lambda$13, (Function2) timeCardDetailViewKt$TimeCardDetailView$4$1RememberedValue, composerStartRestartGroup, 0);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 623548497, "CC(remember):TimeCardDetailView.kt#9igjgp");
                    zChangedInstance2 = composerStartRestartGroup.changedInstance(timeClockHomeCardViewModel2);
                    objRememberedValue9 = composerStartRestartGroup.rememberedValue();
                    if (!zChangedInstance2 || objRememberedValue9 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue9 = new Function1() { // from class: com.cccis.cccone.views.home.timeclock.detail.TimeCardDetailViewKt$$ExternalSyntheticLambda15
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj3) {
                                return TimeCardDetailViewKt.TimeCardDetailView$lambda$28$0(timeClockHomeCardViewModel2, (LifecycleResumePauseEffectScope) obj3);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue9);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    state2 = state;
                    LifecycleEffectKt.LifecycleResumeEffect(timeClockHomeCardViewModel2, (LifecycleOwner) null, (Function1<? super LifecycleResumePauseEffectScope, ? extends LifecyclePauseOrDisposeEffectResult>) objRememberedValue9, composerStartRestartGroup, i12, 2);
                    value = timeClockPunchActionsRememberTimeClockPunchActions.getSelectPunchTypeViewModel().getValue();
                    if (value != null) {
                        str5 = "CC(remember):TimeCardDetailView.kt#9igjgp";
                        timeClockPunchActions = timeClockPunchActionsRememberTimeClockPunchActions;
                        i9 = 1;
                        composerStartRestartGroup.startReplaceGroup(-2143730804);
                        composerStartRestartGroup.endReplaceGroup();
                    } else {
                        composerStartRestartGroup.startReplaceGroup(-2144476540);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "198@9831L45,201@9997L10,202@10048L36,205@10233L312,197@9785L760");
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 623561059, "CC(remember):TimeCardDetailView.kt#9igjgp");
                        zChangedInstance14 = composerStartRestartGroup.changedInstance(timeClockPunchActionsRememberTimeClockPunchActions);
                        objRememberedValue15 = composerStartRestartGroup.rememberedValue();
                        if (!zChangedInstance14 || objRememberedValue15 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue15 = new Function0() { // from class: com.cccis.cccone.views.home.timeclock.detail.TimeCardDetailViewKt$$ExternalSyntheticLambda16
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return TimeCardDetailViewKt.TimeCardDetailView$lambda$29$0(timeClockPunchActionsRememberTimeClockPunchActions);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue15);
                        }
                        Function0 function4 = (Function0) objRememberedValue15;
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        Modifier modifierWindowInsetsPadding = WindowInsetsPaddingKt.windowInsetsPadding(SizeKt.fillMaxHeight(Modifier.INSTANCE, 0.9f), WindowInsets_androidKt.getStatusBars(WindowInsets.INSTANCE, composerStartRestartGroup, 6));
                        String strStringResource = StringResources_androidKt.stringResource(R.string.sheet_close, composerStartRestartGroup, 0);
                        ComposableLambda composableLambdaRememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(76053841, true, new Function3() { // from class: com.cccis.cccone.views.home.timeclock.detail.TimeCardDetailViewKt$$ExternalSyntheticLambda17
                            @Override // kotlin.jvm.functions.Function3
                            public final Object invoke(Object obj3, Object obj4, Object obj5) {
                                return TimeCardDetailViewKt.TimeCardDetailView$lambda$30(value, timeClockPunchActionsRememberTimeClockPunchActions, (ColumnScope) obj3, (Composer) obj4, ((Integer) obj5).intValue());
                            }
                        }, composerStartRestartGroup, 54);
                        str5 = "CC(remember):TimeCardDetailView.kt#9igjgp";
                        timeClockPunchActions = timeClockPunchActionsRememberTimeClockPunchActions;
                        i9 = 1;
                        CCCModalSheetKt.m10778CCCModalSheetvBC9BWo(function4, modifierWindowInsetsPadding, null, null, 0L, 0L, strStringResource, null, null, false, false, false, null, composableLambdaRememberComposableLambda, composerStartRestartGroup, 0, 3078, 7100);
                        composerStartRestartGroup.endReplaceGroup();
                    }
                    value2 = timeClockPunchActions.getConfirmationModel().getValue();
                    if (value2 == null) {
                        composerStartRestartGroup.startReplaceGroup(-2143686629);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "*214@10712L38,212@10625L136");
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1723816914, str5);
                        zChangedInstance3 = composerStartRestartGroup.changedInstance(timeClockPunchActions);
                        objRememberedValue10 = composerStartRestartGroup.rememberedValue();
                        if (!zChangedInstance3 || objRememberedValue10 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue10 = new Function0() { // from class: com.cccis.cccone.views.home.timeclock.detail.TimeCardDetailViewKt$$ExternalSyntheticLambda18
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return TimeCardDetailViewKt.TimeCardDetailView$lambda$31$0$0(timeClockPunchActions);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue10);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        PunchInConfirmationViewKt.PunchInConfirmationDialog(value2, (Function0) objRememberedValue10, composerStartRestartGroup, 0);
                        Unit unit = Unit.INSTANCE;
                        composerStartRestartGroup.endReplaceGroup();
                        Unit unit2 = Unit.INSTANCE;
                    } else {
                        composerStartRestartGroup.startReplaceGroup(-2143686630);
                        composerStartRestartGroup.endReplaceGroup();
                    }
                    value3 = timeClockPunchActions.getPunchValidationError().getValue();
                    if (value3 == null) {
                        composerStartRestartGroup.startReplaceGroup(-2143467862);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "*221@10930L41,222@10995L23,219@10837L192");
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -2142793383, str5);
                        zChangedInstance4 = composerStartRestartGroup.changedInstance(timeClockPunchActions);
                        objRememberedValue11 = composerStartRestartGroup.rememberedValue();
                        if (!zChangedInstance4 || objRememberedValue11 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue11 = new Function0() { // from class: com.cccis.cccone.views.home.timeclock.detail.TimeCardDetailViewKt$$ExternalSyntheticLambda19
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return TimeCardDetailViewKt.TimeCardDetailView$lambda$32$0$0(timeClockPunchActions);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue11);
                        }
                        Function0 function5 = (Function0) objRememberedValue11;
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -2142791321, str5);
                        zChangedInstance5 = composerStartRestartGroup.changedInstance(timeClockPunchActions);
                        timeCardDetailViewKt$TimeCardDetailView$9$2$1RememberedValue = composerStartRestartGroup.rememberedValue();
                        if (!zChangedInstance5 || timeCardDetailViewKt$TimeCardDetailView$9$2$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                            timeCardDetailViewKt$TimeCardDetailView$9$2$1RememberedValue = new TimeCardDetailViewKt$TimeCardDetailView$9$2$1(timeClockPunchActions);
                            composerStartRestartGroup.updateRememberedValue(timeCardDetailViewKt$TimeCardDetailView$9$2$1RememberedValue);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        Function0 function6 = (Function0) ((KFunction) timeCardDetailViewKt$TimeCardDetailView$9$2$1RememberedValue);
                        str6 = str5;
                        coroutineScope4 = coroutineScope3;
                        TimeClockPunchValidationErrorViewKt.TimeClockPunchValidationErrorDialog(value3, function5, function6, composerStartRestartGroup, 0, 0);
                        composer2 = composerStartRestartGroup;
                        Unit unit3 = Unit.INSTANCE;
                        composer2.endReplaceGroup();
                        Unit unit4 = Unit.INSTANCE;
                    } else {
                        composerStartRestartGroup.startReplaceGroup(-2143467863);
                        composerStartRestartGroup.endReplaceGroup();
                        str6 = str5;
                        composer2 = composerStartRestartGroup;
                        coroutineScope4 = coroutineScope3;
                    }
                    if (TimeCardDetailView$lambda$10(mutableState3)) {
                        composer2.startReplaceGroup(-2143211957);
                        ComposerKt.sourceInformation(composer2, "229@11184L26,230@11241L220,227@11071L401");
                        selectedDateItem = TimeCardDetailView$lambda$0(state2).getSelectedDateItem();
                        if (selectedDateItem != null) {
                            date = selectedDateItem.getDate();
                        } else {
                            date = null;
                        }
                        ComposerKt.sourceInformationMarkerStart(composer2, 623604336, str6);
                        objRememberedValue14 = composer2.rememberedValue();
                        if (objRememberedValue14 == Composer.INSTANCE.getEmpty()) {
                            mutableState18 = mutableState3;
                            objRememberedValue14 = new Function0() { // from class: com.cccis.cccone.views.home.timeclock.detail.TimeCardDetailViewKt$$ExternalSyntheticLambda1
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return TimeCardDetailViewKt.TimeCardDetailView$lambda$33$0(mutableState18);
                                }
                            };
                            composer2.updateRememberedValue(objRememberedValue14);
                        } else {
                            mutableState18 = mutableState3;
                        }
                        Function0 function7 = (Function0) objRememberedValue14;
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerStart(composer2, 623606354, str6);
                        zChangedInstance13 = composer2.changedInstance(coroutineScope4) | composer2.changedInstance(timeCardDetailViewModel2) | composer2.changedInstance(applicationDialog2);
                        Object objRememberedValue18 = composer2.rememberedValue();
                        if (!zChangedInstance13 || objRememberedValue18 == Composer.INSTANCE.getEmpty()) {
                            final CoroutineScope coroutineScope7 = coroutineScope4;
                            final TimeCardDetailViewModel timeCardDetailViewModel5 = timeCardDetailViewModel2;
                            timeClockPunchActions2 = timeClockPunchActions;
                            applicationDialog3 = applicationDialog2;
                            mutableState14 = mutableState6;
                            mutableState15 = mutableState18;
                            final MutableState mutableState20 = mutableState10;
                            obj2 = new Function1() { // from class: com.cccis.cccone.views.home.timeclock.detail.TimeCardDetailViewKt$$ExternalSyntheticLambda2
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj3) {
                                    return TimeCardDetailViewKt.TimeCardDetailView$lambda$34$0(mutableState15, mutableState8, coroutineScope7, mutableState20, timeCardDetailViewModel5, applicationDialog3, mutableState14, (LocalDateTime) obj3);
                                }
                            };
                            mutableState12 = mutableState8;
                            coroutineScope5 = coroutineScope7;
                            mutableState13 = mutableState20;
                            timeCardDetailViewModel3 = timeCardDetailViewModel5;
                            composer2.updateRememberedValue(obj2);
                        } else {
                            TimeCardDetailViewModel timeCardDetailViewModel6 = timeCardDetailViewModel2;
                            timeClockPunchActions2 = timeClockPunchActions;
                            obj2 = objRememberedValue18;
                            applicationDialog3 = applicationDialog2;
                            mutableState15 = mutableState18;
                            timeCardDetailViewModel3 = timeCardDetailViewModel6;
                            mutableState12 = mutableState8;
                            mutableState14 = mutableState6;
                            coroutineScope5 = coroutineScope4;
                            mutableState13 = mutableState10;
                        }
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        TimeCardDatePickerKt.TimeCardDetailDatePickerDialog(date, function7, (Function1) obj2, composer2, 48);
                        composer2.endReplaceGroup();
                    } else {
                        timeCardDetailViewModel3 = timeCardDetailViewModel2;
                        mutableState12 = mutableState8;
                        coroutineScope5 = coroutineScope4;
                        applicationDialog3 = applicationDialog2;
                        mutableState13 = mutableState10;
                        mutableState14 = mutableState6;
                        timeClockPunchActions2 = timeClockPunchActions;
                        i9 = i9;
                        mutableState15 = mutableState3;
                        composer2.startReplaceGroup(-2142811220);
                        composer2.endReplaceGroup();
                    }
                    Modifier modifierM1455backgroundbw27NRU$default = BackgroundKt.m1455backgroundbw27NRU$default(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, i9, null), Color.INSTANCE.m6624getWhite0d7_KjU(), null, 2, null);
                    mutableState16 = mutableState14;
                    ComposerKt.sourceInformationMarkerStart(composer2, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                    ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                    int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
                    CompositionLocalMap currentCompositionLocalMap = composer2.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer2, modifierM1455backgroundbw27NRU$default);
                    constructor = ComposeUiNode.INSTANCE.getConstructor();
                    ComposerKt.sourceInformationMarkerStart(composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!(composer2.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composer2.startReusableNode();
                    if (composer2.getInserting()) {
                        composer2.createNode(constructor);
                    } else {
                        composer2.useNode();
                    }
                    Composer composerM5689constructorimpl = Updater.m5689constructorimpl(composer2);
                    Updater.m5697setimpl(composerM5689constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m5697setimpl(composerM5689constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Updater.m5693initimpl(composerM5689constructorimpl, Integer.valueOf(iHashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                    Updater.m5695reconcileimpl(composerM5689constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                    Updater.m5697setimpl(composerM5689constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composer2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                    BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composer2, 2059098783, "C243@11598L1910:TimeCardDetailView.kt#4ah4c0");
                    Modifier modifierFillMaxSize$default = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
                    ComposerKt.sourceInformationMarkerStart(composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                    MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer2, 0);
                    ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                    int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
                    CompositionLocalMap currentCompositionLocalMap2 = composer2.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composer2, modifierFillMaxSize$default);
                    constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                    mutableState17 = mutableState13;
                    ComposerKt.sourceInformationMarkerStart(composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!(composer2.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composer2.startReusableNode();
                    if (composer2.getInserting()) {
                        composer2.createNode(constructor2);
                    } else {
                        composer2.useNode();
                    }
                    Composer composerM5689constructorimpl2 = Updater.m5689constructorimpl(composer2);
                    Updater.m5697setimpl(composerM5689constructorimpl2, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m5697setimpl(composerM5689constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Updater.m5693initimpl(composerM5689constructorimpl2, Integer.valueOf(iHashCode2), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                    Updater.m5695reconcileimpl(composerM5689constructorimpl2, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                    Updater.m5697setimpl(composerM5689constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composer2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                    ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composer2, -1176308483, "C246@11741L25,244@11654L127,250@11897L18,251@11946L19,252@11993L16,253@12038L17,254@12088L21,255@12139L18,248@11794L456,260@12375L214,258@12263L341,265@12617L881:TimeCardDetailView.kt#4ah4c0");
                    ComposerKt.sourceInformationMarkerStart(composer2, 1070434187, str6);
                    objRememberedValue12 = composer2.rememberedValue();
                    if (objRememberedValue12 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue12 = new Function0() { // from class: com.cccis.cccone.views.home.timeclock.detail.TimeCardDetailViewKt$$ExternalSyntheticLambda3
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return TimeCardDetailViewKt.TimeCardDetailView$lambda$35$0$0$0(mutableState15);
                            }
                        };
                        composer2.updateRememberedValue(objRememberedValue12);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    i10 = i6 >> 6;
                    TimeCardDetailHeader(onDismiss, (Function0) objRememberedValue12, composer2, (i10 & 14) | 48);
                    TimeClockContentViewModelBase timeClockContentViewModelBaseTimeCardDetailView$lambda$1 = TimeCardDetailView$lambda$1(stateCollectAsStateWithLifecycle2);
                    ComposerKt.sourceInformationMarkerStart(composer2, 1070439172, str6);
                    zChangedInstance6 = composer2.changedInstance(timeClockPunchActions2);
                    timeCardDetailViewKt$TimeCardDetailView$12$1$2$1RememberedValue = composer2.rememberedValue();
                    if (!zChangedInstance6 || timeCardDetailViewKt$TimeCardDetailView$12$1$2$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                        timeCardDetailViewKt$TimeCardDetailView$12$1$2$1RememberedValue = new TimeCardDetailViewKt$TimeCardDetailView$12$1$2$1(timeClockPunchActions2);
                        composer2.updateRememberedValue(timeCardDetailViewKt$TimeCardDetailView$12$1$2$1RememberedValue);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    Function0 function8 = (Function0) ((KFunction) timeCardDetailViewKt$TimeCardDetailView$12$1$2$1RememberedValue);
                    ComposerKt.sourceInformationMarkerStart(composer2, 1070440741, str6);
                    zChangedInstance7 = composer2.changedInstance(timeClockPunchActions2);
                    timeCardDetailViewKt$TimeCardDetailView$12$1$3$1RememberedValue = composer2.rememberedValue();
                    if (!zChangedInstance7 || timeCardDetailViewKt$TimeCardDetailView$12$1$3$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                        timeCardDetailViewKt$TimeCardDetailView$12$1$3$1RememberedValue = new TimeCardDetailViewKt$TimeCardDetailView$12$1$3$1(timeClockPunchActions2);
                        composer2.updateRememberedValue(timeCardDetailViewKt$TimeCardDetailView$12$1$3$1RememberedValue);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    function0 = (Function0) ((KFunction) timeCardDetailViewKt$TimeCardDetailView$12$1$3$1RememberedValue);
                    ComposerKt.sourceInformationMarkerStart(composer2, 1070442242, str6);
                    zChangedInstance8 = composer2.changedInstance(timeClockPunchActions2);
                    timeCardDetailViewKt$TimeCardDetailView$12$1$4$1RememberedValue = composer2.rememberedValue();
                    if (!zChangedInstance8 || timeCardDetailViewKt$TimeCardDetailView$12$1$4$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                        timeCardDetailViewKt$TimeCardDetailView$12$1$4$1RememberedValue = new TimeCardDetailViewKt$TimeCardDetailView$12$1$4$1(timeClockPunchActions2);
                        composer2.updateRememberedValue(timeCardDetailViewKt$TimeCardDetailView$12$1$4$1RememberedValue);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    Function0 function9 = (Function0) ((KFunction) timeCardDetailViewKt$TimeCardDetailView$12$1$4$1RememberedValue);
                    ComposerKt.sourceInformationMarkerStart(composer2, 1070443683, str6);
                    zChangedInstance9 = composer2.changedInstance(timeClockPunchActions2);
                    timeCardDetailViewKt$TimeCardDetailView$12$1$5$1RememberedValue = composer2.rememberedValue();
                    if (zChangedInstance9) {
                        function1 = function0;
                    } else {
                        function1 = function0;
                        if (timeCardDetailViewKt$TimeCardDetailView$12$1$5$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                        }
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        Function0 function10 = (Function0) ((KFunction) timeCardDetailViewKt$TimeCardDetailView$12$1$5$1RememberedValue);
                        ComposerKt.sourceInformationMarkerStart(composer2, 1070445287, str6);
                        zChangedInstance10 = composer2.changedInstance(timeClockPunchActions2);
                        timeCardDetailViewKt$TimeCardDetailView$12$1$6$1RememberedValue = composer2.rememberedValue();
                        if (!zChangedInstance10 || timeCardDetailViewKt$TimeCardDetailView$12$1$6$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                            timeCardDetailViewKt$TimeCardDetailView$12$1$6$1RememberedValue = new TimeCardDetailViewKt$TimeCardDetailView$12$1$6$1(timeClockPunchActions2);
                            composer2.updateRememberedValue(timeCardDetailViewKt$TimeCardDetailView$12$1$6$1RememberedValue);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        function2 = (Function0) ((KFunction) timeCardDetailViewKt$TimeCardDetailView$12$1$6$1RememberedValue);
                        ComposerKt.sourceInformationMarkerStart(composer2, 1070446916, str6);
                        zChangedInstance11 = composer2.changedInstance(timeClockPunchActions2);
                        timeCardDetailViewKt$TimeCardDetailView$12$1$7$1RememberedValue = composer2.rememberedValue();
                        if (zChangedInstance11) {
                            function3 = function2;
                        } else {
                            function3 = function2;
                            if (timeCardDetailViewKt$TimeCardDetailView$12$1$7$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                            }
                            ComposerKt.sourceInformationMarkerEnd(composer2);
                            composer3 = composer2;
                            str7 = str6;
                            TimeClockHomeCardViewKt.TimeClockContentSlot(timeClockContentViewModelBaseTimeCardDetailView$lambda$1, function8, function1, function9, function10, function3, (Function0) ((KFunction) timeCardDetailViewKt$TimeCardDetailView$12$1$7$1RememberedValue), !TimeCardDetailView$lambda$2(stateCollectAsStateWithLifecycle3).getBreakPunchItems().isEmpty(), false, false, composer3, 0, 768);
                            List<TimeCardDetailCalendarDateItem> calendarDateItems = TimeCardDetailView$lambda$0(state2).getCalendarDateItems();
                            ComposerKt.sourceInformationMarkerStart(composer3, 1070454664, str7);
                            zChangedInstance12 = composer3.changedInstance(coroutineScope5) | composer3.changedInstance(timeCardDetailViewModel3) | composer3.changedInstance(applicationDialog3);
                            Object objRememberedValue19 = composer3.rememberedValue();
                            if (!zChangedInstance12 || objRememberedValue19 == Composer.INSTANCE.getEmpty()) {
                                str8 = str7;
                                final MutableState mutableState21 = mutableState12;
                                final ApplicationDialog applicationDialog5 = applicationDialog3;
                                obj = new Function1() { // from class: com.cccis.cccone.views.home.timeclock.detail.TimeCardDetailViewKt$$ExternalSyntheticLambda11
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj3) {
                                        return TimeCardDetailViewKt.TimeCardDetailView$lambda$35$0$7$0(mutableState21, coroutineScope5, mutableState17, timeCardDetailViewModel3, applicationDialog5, mutableState16, (TimeCardDetailCalendarDateItem) obj3);
                                    }
                                };
                                applicationDialog4 = applicationDialog5;
                                composer3.updateRememberedValue(obj);
                            } else {
                                str8 = str7;
                                obj = objRememberedValue19;
                                applicationDialog4 = applicationDialog3;
                            }
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            DetailHistoryViewsKt.TimeCardDetailDateTabBarView(calendarDateItems, (Function1) obj, null, composer3, 0, 4);
                            Modifier modifierM2047paddingqDBjuR0 = PaddingKt.m2047paddingqDBjuR0(ColumnScope.weight$default(columnScopeInstance, SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 1.0f, false, 2, null), Dp.m9424constructorimpl(13.0f), Dp.m9424constructorimpl(20.0f), Dp.m9424constructorimpl(13.0f), Dp.m9424constructorimpl(20.0f));
                            ComposerKt.sourceInformationMarkerStart(composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy2 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                            ComposerKt.sourceInformationMarkerStart(composer3, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                            int iHashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer3, 0));
                            CompositionLocalMap currentCompositionLocalMap3 = composer3.getCurrentCompositionLocalMap();
                            Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composer3, modifierM2047paddingqDBjuR0);
                            constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                            ComposerKt.sourceInformationMarkerStart(composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                            if (!(composer3.getApplier() instanceof Applier)) {
                                ComposablesKt.invalidApplier();
                            }
                            composer3.startReusableNode();
                            if (composer3.getInserting()) {
                                composer3.createNode(constructor3);
                            } else {
                                composer3.useNode();
                            }
                            Composer composerM5689constructorimpl3 = Updater.m5689constructorimpl(composer3);
                            Updater.m5697setimpl(composerM5689constructorimpl3, measurePolicyMaybeCachedBoxMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                            Updater.m5697setimpl(composerM5689constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                            Updater.m5693initimpl(composerM5689constructorimpl3, Integer.valueOf(iHashCode3), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                            Updater.m5695reconcileimpl(composerM5689constructorimpl3, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                            Updater.m5697setimpl(composerM5689constructorimpl3, modifierMaterializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
                            ComposerKt.sourceInformationMarkerStart(composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                            BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.INSTANCE;
                            ComposerKt.sourceInformationMarkerStart(composer3, -1424418612, "C:TimeCardDetailView.kt#4ah4c0");
                            if (TimeCardDetailView$lambda$0(state2).getError() != null) {
                                composer3.startReplaceGroup(-1569968473);
                                ComposerKt.sourceInformation(composer3, "274@13024L55,272@12895L207");
                                PunchHistoryErrorModel punchHistoryErrorModelCreateDefault = PunchHistoryErrorModel.INSTANCE.createDefault();
                                ComposerKt.sourceInformationMarkerStart(composer3, -1569964497, str8);
                                zChanged2 = composer3.changed(state2);
                                objRememberedValue13 = composer3.rememberedValue();
                                if (!zChanged2 || objRememberedValue13 == Composer.INSTANCE.getEmpty()) {
                                    final ApplicationDialog applicationDialog6 = applicationDialog4;
                                    final CoroutineScope coroutineScope8 = coroutineScope5;
                                    Function0 function11 = new Function0() { // from class: com.cccis.cccone.views.home.timeclock.detail.TimeCardDetailViewKt$$ExternalSyntheticLambda12
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Object invoke() {
                                            return TimeCardDetailViewKt.TimeCardDetailView$lambda$35$0$8$0$0(state2, coroutineScope8, mutableState17, timeCardDetailViewModel, applicationDialog6, mutableState16);
                                        }
                                    };
                                    composer3.updateRememberedValue(function11);
                                    objRememberedValue13 = function11;
                                }
                                ComposerKt.sourceInformationMarkerEnd(composer3);
                                composerStartRestartGroup = composer3;
                                DetailHistoryViewsKt.PunchHistoryErrorView(punchHistoryErrorModelCreateDefault, (Function0) objRememberedValue13, null, composerStartRestartGroup, 0, 4);
                                composerStartRestartGroup.endReplaceGroup();
                            } else {
                                composerStartRestartGroup = composer3;
                                if (TimeCardDetailView$lambda$0(state2).getPunchHistoryItems().isEmpty()) {
                                    composerStartRestartGroup.startReplaceGroup(-1569960084);
                                    ComposerKt.sourceInformation(composerStartRestartGroup, "276@13160L116");
                                    DetailHistoryViewsKt.PunchHistoryEmptyView(PunchHistoryEmptyModel.INSTANCE.createDefault(), null, composerStartRestartGroup, 0, 2);
                                    composerStartRestartGroup.endReplaceGroup();
                                } else {
                                    composerStartRestartGroup.startReplaceGroup(-1569955399);
                                    ComposerKt.sourceInformation(composerStartRestartGroup, "279@13305L161");
                                    DetailHistoryViewsKt.PunchHistoryView(TimeCardDetailView$lambda$0(state2).getPunchHistoryItems(), onOpenRepairOrders, null, composerStartRestartGroup, i10 & 112, 4);
                                    composerStartRestartGroup = composerStartRestartGroup;
                                    composerStartRestartGroup.endReplaceGroup();
                                }
                            }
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
                            if (TimeCardDetailView$lambda$7(mutableState16)) {
                                composerStartRestartGroup.startReplaceGroup(2060961200);
                                ComposerKt.sourceInformation(composerStartRestartGroup, "287@13550L30");
                                TimeCardDetailLoadingOverlay(composerStartRestartGroup, 0);
                                composerStartRestartGroup.endReplaceGroup();
                            } else {
                                composerStartRestartGroup.startReplaceGroup(2061013094);
                                composerStartRestartGroup.endReplaceGroup();
                            }
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            composerStartRestartGroup.endNode();
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                            str3 = str4;
                        }
                        timeCardDetailViewKt$TimeCardDetailView$12$1$7$1RememberedValue = new TimeCardDetailViewKt$TimeCardDetailView$12$1$7$1(timeClockPunchActions2);
                        composer2.updateRememberedValue(timeCardDetailViewKt$TimeCardDetailView$12$1$7$1RememberedValue);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        composer3 = composer2;
                        str7 = str6;
                        TimeClockHomeCardViewKt.TimeClockContentSlot(timeClockContentViewModelBaseTimeCardDetailView$lambda$1, function8, function1, function9, function10, function3, (Function0) ((KFunction) timeCardDetailViewKt$TimeCardDetailView$12$1$7$1RememberedValue), !TimeCardDetailView$lambda$2(stateCollectAsStateWithLifecycle3).getBreakPunchItems().isEmpty(), false, false, composer3, 0, 768);
                        List<TimeCardDetailCalendarDateItem> calendarDateItems2 = TimeCardDetailView$lambda$0(state2).getCalendarDateItems();
                        ComposerKt.sourceInformationMarkerStart(composer3, 1070454664, str7);
                        zChangedInstance12 = composer3.changedInstance(coroutineScope5) | composer3.changedInstance(timeCardDetailViewModel3) | composer3.changedInstance(applicationDialog3);
                        Object objRememberedValue110 = composer3.rememberedValue();
                        if (zChangedInstance12) {
                            str8 = str7;
                            final MutableState mutableState22 = mutableState12;
                            final ApplicationDialog applicationDialog7 = applicationDialog3;
                            obj = new Function1() { // from class: com.cccis.cccone.views.home.timeclock.detail.TimeCardDetailViewKt$$ExternalSyntheticLambda11
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj3) {
                                    return TimeCardDetailViewKt.TimeCardDetailView$lambda$35$0$7$0(mutableState22, coroutineScope5, mutableState17, timeCardDetailViewModel3, applicationDialog7, mutableState16, (TimeCardDetailCalendarDateItem) obj3);
                                }
                            };
                            applicationDialog4 = applicationDialog7;
                            composer3.updateRememberedValue(obj);
                        } else {
                            str8 = str7;
                            final MutableState mutableState23 = mutableState12;
                            final ApplicationDialog applicationDialog8 = applicationDialog3;
                            obj = new Function1() { // from class: com.cccis.cccone.views.home.timeclock.detail.TimeCardDetailViewKt$$ExternalSyntheticLambda11
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj3) {
                                    return TimeCardDetailViewKt.TimeCardDetailView$lambda$35$0$7$0(mutableState23, coroutineScope5, mutableState17, timeCardDetailViewModel3, applicationDialog8, mutableState16, (TimeCardDetailCalendarDateItem) obj3);
                                }
                            };
                            applicationDialog4 = applicationDialog8;
                            composer3.updateRememberedValue(obj);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        DetailHistoryViewsKt.TimeCardDetailDateTabBarView(calendarDateItems2, (Function1) obj, null, composer3, 0, 4);
                        Modifier modifierM2047paddingqDBjuR1 = PaddingKt.m2047paddingqDBjuR0(ColumnScope.weight$default(columnScopeInstance, SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 1.0f, false, 2, null), Dp.m9424constructorimpl(13.0f), Dp.m9424constructorimpl(20.0f), Dp.m9424constructorimpl(13.0f), Dp.m9424constructorimpl(20.0f));
                        ComposerKt.sourceInformationMarkerStart(composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                        MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy3 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                        ComposerKt.sourceInformationMarkerStart(composer3, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                        int iHashCode4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer3, 0));
                        CompositionLocalMap currentCompositionLocalMap4 = composer3.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier4 = ComposedModifierKt.materializeModifier(composer3, modifierM2047paddingqDBjuR1);
                        constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                        ComposerKt.sourceInformationMarkerStart(composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                        if (!(composer3.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        composer3.startReusableNode();
                        if (composer3.getInserting()) {
                            composer3.createNode(constructor3);
                        } else {
                            composer3.useNode();
                        }
                        Composer composerM5689constructorimpl4 = Updater.m5689constructorimpl(composer3);
                        Updater.m5697setimpl(composerM5689constructorimpl4, measurePolicyMaybeCachedBoxMeasurePolicy3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m5697setimpl(composerM5689constructorimpl4, currentCompositionLocalMap4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Updater.m5693initimpl(composerM5689constructorimpl4, Integer.valueOf(iHashCode4), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                        Updater.m5695reconcileimpl(composerM5689constructorimpl4, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                        Updater.m5697setimpl(composerM5689constructorimpl4, modifierMaterializeModifier4, ComposeUiNode.INSTANCE.getSetModifier());
                        ComposerKt.sourceInformationMarkerStart(composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                        BoxScopeInstance boxScopeInstance3 = BoxScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart(composer3, -1424418612, "C:TimeCardDetailView.kt#4ah4c0");
                        if (TimeCardDetailView$lambda$0(state2).getError() != null) {
                            composer3.startReplaceGroup(-1569968473);
                            ComposerKt.sourceInformation(composer3, "274@13024L55,272@12895L207");
                            PunchHistoryErrorModel punchHistoryErrorModelCreateDefault2 = PunchHistoryErrorModel.INSTANCE.createDefault();
                            ComposerKt.sourceInformationMarkerStart(composer3, -1569964497, str8);
                            zChanged2 = composer3.changed(state2);
                            objRememberedValue13 = composer3.rememberedValue();
                            if (!zChanged2) {
                                final ApplicationDialog applicationDialog9 = applicationDialog4;
                                final CoroutineScope coroutineScope9 = coroutineScope5;
                                Function0 function12 = new Function0() { // from class: com.cccis.cccone.views.home.timeclock.detail.TimeCardDetailViewKt$$ExternalSyntheticLambda12
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return TimeCardDetailViewKt.TimeCardDetailView$lambda$35$0$8$0$0(state2, coroutineScope9, mutableState17, timeCardDetailViewModel, applicationDialog9, mutableState16);
                                    }
                                };
                                composer3.updateRememberedValue(function12);
                                objRememberedValue13 = function12;
                            } else {
                                final ApplicationDialog applicationDialog10 = applicationDialog4;
                                final CoroutineScope coroutineScope10 = coroutineScope5;
                                Function0 function13 = new Function0() { // from class: com.cccis.cccone.views.home.timeclock.detail.TimeCardDetailViewKt$$ExternalSyntheticLambda12
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return TimeCardDetailViewKt.TimeCardDetailView$lambda$35$0$8$0$0(state2, coroutineScope10, mutableState17, timeCardDetailViewModel, applicationDialog10, mutableState16);
                                    }
                                };
                                composer3.updateRememberedValue(function13);
                                objRememberedValue13 = function13;
                            }
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            composerStartRestartGroup = composer3;
                            DetailHistoryViewsKt.PunchHistoryErrorView(punchHistoryErrorModelCreateDefault2, (Function0) objRememberedValue13, null, composerStartRestartGroup, 0, 4);
                            composerStartRestartGroup.endReplaceGroup();
                        } else {
                            composerStartRestartGroup = composer3;
                            if (TimeCardDetailView$lambda$0(state2).getPunchHistoryItems().isEmpty()) {
                                composerStartRestartGroup.startReplaceGroup(-1569960084);
                                ComposerKt.sourceInformation(composerStartRestartGroup, "276@13160L116");
                                DetailHistoryViewsKt.PunchHistoryEmptyView(PunchHistoryEmptyModel.INSTANCE.createDefault(), null, composerStartRestartGroup, 0, 2);
                                composerStartRestartGroup.endReplaceGroup();
                            } else {
                                composerStartRestartGroup.startReplaceGroup(-1569955399);
                                ComposerKt.sourceInformation(composerStartRestartGroup, "279@13305L161");
                                DetailHistoryViewsKt.PunchHistoryView(TimeCardDetailView$lambda$0(state2).getPunchHistoryItems(), onOpenRepairOrders, null, composerStartRestartGroup, i10 & 112, 4);
                                composerStartRestartGroup = composerStartRestartGroup;
                                composerStartRestartGroup.endReplaceGroup();
                            }
                        }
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
                        if (TimeCardDetailView$lambda$7(mutableState16)) {
                            composerStartRestartGroup.startReplaceGroup(2060961200);
                            ComposerKt.sourceInformation(composerStartRestartGroup, "287@13550L30");
                            TimeCardDetailLoadingOverlay(composerStartRestartGroup, 0);
                            composerStartRestartGroup.endReplaceGroup();
                        } else {
                            composerStartRestartGroup.startReplaceGroup(2061013094);
                            composerStartRestartGroup.endReplaceGroup();
                        }
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        composerStartRestartGroup.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        str3 = str4;
                    }
                    timeCardDetailViewKt$TimeCardDetailView$12$1$5$1RememberedValue = new TimeCardDetailViewKt$TimeCardDetailView$12$1$5$1(timeClockPunchActions2);
                    composer2.updateRememberedValue(timeCardDetailViewKt$TimeCardDetailView$12$1$5$1RememberedValue);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    Function0 function14 = (Function0) ((KFunction) timeCardDetailViewKt$TimeCardDetailView$12$1$5$1RememberedValue);
                    ComposerKt.sourceInformationMarkerStart(composer2, 1070445287, str6);
                    zChangedInstance10 = composer2.changedInstance(timeClockPunchActions2);
                    timeCardDetailViewKt$TimeCardDetailView$12$1$6$1RememberedValue = composer2.rememberedValue();
                    if (!zChangedInstance10) {
                        timeCardDetailViewKt$TimeCardDetailView$12$1$6$1RememberedValue = new TimeCardDetailViewKt$TimeCardDetailView$12$1$6$1(timeClockPunchActions2);
                        composer2.updateRememberedValue(timeCardDetailViewKt$TimeCardDetailView$12$1$6$1RememberedValue);
                    } else {
                        timeCardDetailViewKt$TimeCardDetailView$12$1$6$1RememberedValue = new TimeCardDetailViewKt$TimeCardDetailView$12$1$6$1(timeClockPunchActions2);
                        composer2.updateRememberedValue(timeCardDetailViewKt$TimeCardDetailView$12$1$6$1RememberedValue);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    function2 = (Function0) ((KFunction) timeCardDetailViewKt$TimeCardDetailView$12$1$6$1RememberedValue);
                    ComposerKt.sourceInformationMarkerStart(composer2, 1070446916, str6);
                    zChangedInstance11 = composer2.changedInstance(timeClockPunchActions2);
                    timeCardDetailViewKt$TimeCardDetailView$12$1$7$1RememberedValue = composer2.rememberedValue();
                    if (zChangedInstance11) {
                        function3 = function2;
                        if (timeCardDetailViewKt$TimeCardDetailView$12$1$7$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                        }
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        composer3 = composer2;
                        str7 = str6;
                        TimeClockHomeCardViewKt.TimeClockContentSlot(timeClockContentViewModelBaseTimeCardDetailView$lambda$1, function8, function1, function9, function14, function3, (Function0) ((KFunction) timeCardDetailViewKt$TimeCardDetailView$12$1$7$1RememberedValue), !TimeCardDetailView$lambda$2(stateCollectAsStateWithLifecycle3).getBreakPunchItems().isEmpty(), false, false, composer3, 0, 768);
                        List<TimeCardDetailCalendarDateItem> calendarDateItems3 = TimeCardDetailView$lambda$0(state2).getCalendarDateItems();
                        ComposerKt.sourceInformationMarkerStart(composer3, 1070454664, str7);
                        zChangedInstance12 = composer3.changedInstance(coroutineScope5) | composer3.changedInstance(timeCardDetailViewModel3) | composer3.changedInstance(applicationDialog3);
                        Object objRememberedValue111 = composer3.rememberedValue();
                        if (zChangedInstance12) {
                            str8 = str7;
                            final MutableState mutableState24 = mutableState12;
                            final ApplicationDialog applicationDialog11 = applicationDialog3;
                            obj = new Function1() { // from class: com.cccis.cccone.views.home.timeclock.detail.TimeCardDetailViewKt$$ExternalSyntheticLambda11
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj3) {
                                    return TimeCardDetailViewKt.TimeCardDetailView$lambda$35$0$7$0(mutableState24, coroutineScope5, mutableState17, timeCardDetailViewModel3, applicationDialog11, mutableState16, (TimeCardDetailCalendarDateItem) obj3);
                                }
                            };
                            applicationDialog4 = applicationDialog11;
                            composer3.updateRememberedValue(obj);
                        } else {
                            str8 = str7;
                            final MutableState mutableState25 = mutableState12;
                            final ApplicationDialog applicationDialog12 = applicationDialog3;
                            obj = new Function1() { // from class: com.cccis.cccone.views.home.timeclock.detail.TimeCardDetailViewKt$$ExternalSyntheticLambda11
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj3) {
                                    return TimeCardDetailViewKt.TimeCardDetailView$lambda$35$0$7$0(mutableState25, coroutineScope5, mutableState17, timeCardDetailViewModel3, applicationDialog12, mutableState16, (TimeCardDetailCalendarDateItem) obj3);
                                }
                            };
                            applicationDialog4 = applicationDialog12;
                            composer3.updateRememberedValue(obj);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        DetailHistoryViewsKt.TimeCardDetailDateTabBarView(calendarDateItems3, (Function1) obj, null, composer3, 0, 4);
                        Modifier modifierM2047paddingqDBjuR2 = PaddingKt.m2047paddingqDBjuR0(ColumnScope.weight$default(columnScopeInstance, SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 1.0f, false, 2, null), Dp.m9424constructorimpl(13.0f), Dp.m9424constructorimpl(20.0f), Dp.m9424constructorimpl(13.0f), Dp.m9424constructorimpl(20.0f));
                        ComposerKt.sourceInformationMarkerStart(composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                        MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy4 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                        ComposerKt.sourceInformationMarkerStart(composer3, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                        int iHashCode5 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer3, 0));
                        CompositionLocalMap currentCompositionLocalMap5 = composer3.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier5 = ComposedModifierKt.materializeModifier(composer3, modifierM2047paddingqDBjuR2);
                        constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                        ComposerKt.sourceInformationMarkerStart(composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                        if (!(composer3.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        composer3.startReusableNode();
                        if (composer3.getInserting()) {
                            composer3.createNode(constructor3);
                        } else {
                            composer3.useNode();
                        }
                        Composer composerM5689constructorimpl5 = Updater.m5689constructorimpl(composer3);
                        Updater.m5697setimpl(composerM5689constructorimpl5, measurePolicyMaybeCachedBoxMeasurePolicy4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m5697setimpl(composerM5689constructorimpl5, currentCompositionLocalMap5, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Updater.m5693initimpl(composerM5689constructorimpl5, Integer.valueOf(iHashCode5), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                        Updater.m5695reconcileimpl(composerM5689constructorimpl5, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                        Updater.m5697setimpl(composerM5689constructorimpl5, modifierMaterializeModifier5, ComposeUiNode.INSTANCE.getSetModifier());
                        ComposerKt.sourceInformationMarkerStart(composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                        BoxScopeInstance boxScopeInstance4 = BoxScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart(composer3, -1424418612, "C:TimeCardDetailView.kt#4ah4c0");
                        if (TimeCardDetailView$lambda$0(state2).getError() != null) {
                            composer3.startReplaceGroup(-1569968473);
                            ComposerKt.sourceInformation(composer3, "274@13024L55,272@12895L207");
                            PunchHistoryErrorModel punchHistoryErrorModelCreateDefault3 = PunchHistoryErrorModel.INSTANCE.createDefault();
                            ComposerKt.sourceInformationMarkerStart(composer3, -1569964497, str8);
                            zChanged2 = composer3.changed(state2);
                            objRememberedValue13 = composer3.rememberedValue();
                            if (!zChanged2) {
                                final ApplicationDialog applicationDialog13 = applicationDialog4;
                                final CoroutineScope coroutineScope11 = coroutineScope5;
                                Function0 function15 = new Function0() { // from class: com.cccis.cccone.views.home.timeclock.detail.TimeCardDetailViewKt$$ExternalSyntheticLambda12
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return TimeCardDetailViewKt.TimeCardDetailView$lambda$35$0$8$0$0(state2, coroutineScope11, mutableState17, timeCardDetailViewModel, applicationDialog13, mutableState16);
                                    }
                                };
                                composer3.updateRememberedValue(function15);
                                objRememberedValue13 = function15;
                            } else {
                                final ApplicationDialog applicationDialog14 = applicationDialog4;
                                final CoroutineScope coroutineScope12 = coroutineScope5;
                                Function0 function16 = new Function0() { // from class: com.cccis.cccone.views.home.timeclock.detail.TimeCardDetailViewKt$$ExternalSyntheticLambda12
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return TimeCardDetailViewKt.TimeCardDetailView$lambda$35$0$8$0$0(state2, coroutineScope12, mutableState17, timeCardDetailViewModel, applicationDialog14, mutableState16);
                                    }
                                };
                                composer3.updateRememberedValue(function16);
                                objRememberedValue13 = function16;
                            }
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            composerStartRestartGroup = composer3;
                            DetailHistoryViewsKt.PunchHistoryErrorView(punchHistoryErrorModelCreateDefault3, (Function0) objRememberedValue13, null, composerStartRestartGroup, 0, 4);
                            composerStartRestartGroup.endReplaceGroup();
                        } else {
                            composerStartRestartGroup = composer3;
                            if (TimeCardDetailView$lambda$0(state2).getPunchHistoryItems().isEmpty()) {
                                composerStartRestartGroup.startReplaceGroup(-1569960084);
                                ComposerKt.sourceInformation(composerStartRestartGroup, "276@13160L116");
                                DetailHistoryViewsKt.PunchHistoryEmptyView(PunchHistoryEmptyModel.INSTANCE.createDefault(), null, composerStartRestartGroup, 0, 2);
                                composerStartRestartGroup.endReplaceGroup();
                            } else {
                                composerStartRestartGroup.startReplaceGroup(-1569955399);
                                ComposerKt.sourceInformation(composerStartRestartGroup, "279@13305L161");
                                DetailHistoryViewsKt.PunchHistoryView(TimeCardDetailView$lambda$0(state2).getPunchHistoryItems(), onOpenRepairOrders, null, composerStartRestartGroup, i10 & 112, 4);
                                composerStartRestartGroup = composerStartRestartGroup;
                                composerStartRestartGroup.endReplaceGroup();
                            }
                        }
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
                        if (TimeCardDetailView$lambda$7(mutableState16)) {
                            composerStartRestartGroup.startReplaceGroup(2060961200);
                            ComposerKt.sourceInformation(composerStartRestartGroup, "287@13550L30");
                            TimeCardDetailLoadingOverlay(composerStartRestartGroup, 0);
                            composerStartRestartGroup.endReplaceGroup();
                        } else {
                            composerStartRestartGroup.startReplaceGroup(2061013094);
                            composerStartRestartGroup.endReplaceGroup();
                        }
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        composerStartRestartGroup.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        str3 = str4;
                    } else {
                        function3 = function2;
                    }
                    timeCardDetailViewKt$TimeCardDetailView$12$1$7$1RememberedValue = new TimeCardDetailViewKt$TimeCardDetailView$12$1$7$1(timeClockPunchActions2);
                    composer2.updateRememberedValue(timeCardDetailViewKt$TimeCardDetailView$12$1$7$1RememberedValue);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    composer3 = composer2;
                    str7 = str6;
                    TimeClockHomeCardViewKt.TimeClockContentSlot(timeClockContentViewModelBaseTimeCardDetailView$lambda$1, function8, function1, function9, function14, function3, (Function0) ((KFunction) timeCardDetailViewKt$TimeCardDetailView$12$1$7$1RememberedValue), !TimeCardDetailView$lambda$2(stateCollectAsStateWithLifecycle3).getBreakPunchItems().isEmpty(), false, false, composer3, 0, 768);
                    List<TimeCardDetailCalendarDateItem> calendarDateItems4 = TimeCardDetailView$lambda$0(state2).getCalendarDateItems();
                    ComposerKt.sourceInformationMarkerStart(composer3, 1070454664, str7);
                    zChangedInstance12 = composer3.changedInstance(coroutineScope5) | composer3.changedInstance(timeCardDetailViewModel3) | composer3.changedInstance(applicationDialog3);
                    Object objRememberedValue112 = composer3.rememberedValue();
                    if (zChangedInstance12) {
                        str8 = str7;
                        final MutableState mutableState26 = mutableState12;
                        final ApplicationDialog applicationDialog15 = applicationDialog3;
                        obj = new Function1() { // from class: com.cccis.cccone.views.home.timeclock.detail.TimeCardDetailViewKt$$ExternalSyntheticLambda11
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj3) {
                                return TimeCardDetailViewKt.TimeCardDetailView$lambda$35$0$7$0(mutableState26, coroutineScope5, mutableState17, timeCardDetailViewModel3, applicationDialog15, mutableState16, (TimeCardDetailCalendarDateItem) obj3);
                            }
                        };
                        applicationDialog4 = applicationDialog15;
                        composer3.updateRememberedValue(obj);
                    } else {
                        str8 = str7;
                        final MutableState mutableState27 = mutableState12;
                        final ApplicationDialog applicationDialog16 = applicationDialog3;
                        obj = new Function1() { // from class: com.cccis.cccone.views.home.timeclock.detail.TimeCardDetailViewKt$$ExternalSyntheticLambda11
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj3) {
                                return TimeCardDetailViewKt.TimeCardDetailView$lambda$35$0$7$0(mutableState27, coroutineScope5, mutableState17, timeCardDetailViewModel3, applicationDialog16, mutableState16, (TimeCardDetailCalendarDateItem) obj3);
                            }
                        };
                        applicationDialog4 = applicationDialog16;
                        composer3.updateRememberedValue(obj);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    DetailHistoryViewsKt.TimeCardDetailDateTabBarView(calendarDateItems4, (Function1) obj, null, composer3, 0, 4);
                    Modifier modifierM2047paddingqDBjuR3 = PaddingKt.m2047paddingqDBjuR0(ColumnScope.weight$default(columnScopeInstance, SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 1.0f, false, 2, null), Dp.m9424constructorimpl(13.0f), Dp.m9424constructorimpl(20.0f), Dp.m9424constructorimpl(13.0f), Dp.m9424constructorimpl(20.0f));
                    ComposerKt.sourceInformationMarkerStart(composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy5 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                    ComposerKt.sourceInformationMarkerStart(composer3, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                    int iHashCode6 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer3, 0));
                    CompositionLocalMap currentCompositionLocalMap6 = composer3.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier6 = ComposedModifierKt.materializeModifier(composer3, modifierM2047paddingqDBjuR3);
                    constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                    ComposerKt.sourceInformationMarkerStart(composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!(composer3.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composer3.startReusableNode();
                    if (composer3.getInserting()) {
                        composer3.createNode(constructor3);
                    } else {
                        composer3.useNode();
                    }
                    Composer composerM5689constructorimpl6 = Updater.m5689constructorimpl(composer3);
                    Updater.m5697setimpl(composerM5689constructorimpl6, measurePolicyMaybeCachedBoxMeasurePolicy5, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m5697setimpl(composerM5689constructorimpl6, currentCompositionLocalMap6, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Updater.m5693initimpl(composerM5689constructorimpl6, Integer.valueOf(iHashCode6), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                    Updater.m5695reconcileimpl(composerM5689constructorimpl6, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                    Updater.m5697setimpl(composerM5689constructorimpl6, modifierMaterializeModifier6, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                    BoxScopeInstance boxScopeInstance5 = BoxScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composer3, -1424418612, "C:TimeCardDetailView.kt#4ah4c0");
                    if (TimeCardDetailView$lambda$0(state2).getError() != null) {
                        composer3.startReplaceGroup(-1569968473);
                        ComposerKt.sourceInformation(composer3, "274@13024L55,272@12895L207");
                        PunchHistoryErrorModel punchHistoryErrorModelCreateDefault4 = PunchHistoryErrorModel.INSTANCE.createDefault();
                        ComposerKt.sourceInformationMarkerStart(composer3, -1569964497, str8);
                        zChanged2 = composer3.changed(state2);
                        objRememberedValue13 = composer3.rememberedValue();
                        if (!zChanged2) {
                            final ApplicationDialog applicationDialog17 = applicationDialog4;
                            final CoroutineScope coroutineScope13 = coroutineScope5;
                            Function0 function17 = new Function0() { // from class: com.cccis.cccone.views.home.timeclock.detail.TimeCardDetailViewKt$$ExternalSyntheticLambda12
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return TimeCardDetailViewKt.TimeCardDetailView$lambda$35$0$8$0$0(state2, coroutineScope13, mutableState17, timeCardDetailViewModel, applicationDialog17, mutableState16);
                                }
                            };
                            composer3.updateRememberedValue(function17);
                            objRememberedValue13 = function17;
                        } else {
                            final ApplicationDialog applicationDialog18 = applicationDialog4;
                            final CoroutineScope coroutineScope14 = coroutineScope5;
                            Function0 function18 = new Function0() { // from class: com.cccis.cccone.views.home.timeclock.detail.TimeCardDetailViewKt$$ExternalSyntheticLambda12
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return TimeCardDetailViewKt.TimeCardDetailView$lambda$35$0$8$0$0(state2, coroutineScope14, mutableState17, timeCardDetailViewModel, applicationDialog18, mutableState16);
                                }
                            };
                            composer3.updateRememberedValue(function18);
                            objRememberedValue13 = function18;
                        }
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        composerStartRestartGroup = composer3;
                        DetailHistoryViewsKt.PunchHistoryErrorView(punchHistoryErrorModelCreateDefault4, (Function0) objRememberedValue13, null, composerStartRestartGroup, 0, 4);
                        composerStartRestartGroup.endReplaceGroup();
                    } else {
                        composerStartRestartGroup = composer3;
                        if (TimeCardDetailView$lambda$0(state2).getPunchHistoryItems().isEmpty()) {
                            composerStartRestartGroup.startReplaceGroup(-1569960084);
                            ComposerKt.sourceInformation(composerStartRestartGroup, "276@13160L116");
                            DetailHistoryViewsKt.PunchHistoryEmptyView(PunchHistoryEmptyModel.INSTANCE.createDefault(), null, composerStartRestartGroup, 0, 2);
                            composerStartRestartGroup.endReplaceGroup();
                        } else {
                            composerStartRestartGroup.startReplaceGroup(-1569955399);
                            ComposerKt.sourceInformation(composerStartRestartGroup, "279@13305L161");
                            DetailHistoryViewsKt.PunchHistoryView(TimeCardDetailView$lambda$0(state2).getPunchHistoryItems(), onOpenRepairOrders, null, composerStartRestartGroup, i10 & 112, 4);
                            composerStartRestartGroup = composerStartRestartGroup;
                            composerStartRestartGroup.endReplaceGroup();
                        }
                    }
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
                    if (TimeCardDetailView$lambda$7(mutableState16)) {
                        composerStartRestartGroup.startReplaceGroup(2060961200);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "287@13550L30");
                        TimeCardDetailLoadingOverlay(composerStartRestartGroup, 0);
                        composerStartRestartGroup.endReplaceGroup();
                    } else {
                        composerStartRestartGroup.startReplaceGroup(2061013094);
                        composerStartRestartGroup.endReplaceGroup();
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    composerStartRestartGroup.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    str3 = str4;
                }
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    final LocalDateTime localDateTime6 = localDateTime2;
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.home.timeclock.detail.TimeCardDetailViewKt$$ExternalSyntheticLambda13
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj3, Object obj4) {
                            return TimeCardDetailViewKt.TimeCardDetailView$lambda$36(timeCardDetailViewModel, timeClockHomeCardViewModel, onDismiss, onOpenRepairOrders, localDateTime6, str3, i, i2, (Composer) obj3, ((Integer) obj4).intValue());
                        }
                    });
                }
            }
            i3 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
            str2 = str;
            if ((74899 & i3) != 74898) {
                z = true;
            } else {
                z = false;
            }
            if (composerStartRestartGroup.shouldExecute(z, i3 & 1)) {
                composerStartRestartGroup.skipToGroupEnd();
                localDateTime2 = localDateTime;
                str3 = str2;
            } else {
                if (i11 != 0) {
                    localDateTime3 = null;
                } else {
                    localDateTime3 = localDateTime;
                }
                if (i4 != 0) {
                    str2 = null;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-642925994, i3, -1, "com.cccis.cccone.views.home.timeclock.detail.TimeCardDetailView (TimeCardDetailView.kt:100)");
                }
                str4 = str2;
                stateCollectAsStateWithLifecycle = FlowExtKt.collectAsStateWithLifecycle(viewModel.getModel(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, composerStartRestartGroup, 0, 7);
                State stateCollectAsStateWithLifecycle4 = FlowExtKt.collectAsStateWithLifecycle(homeCardViewModel.getContentViewModel(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, composerStartRestartGroup, 0, 7);
                State stateCollectAsStateWithLifecycle5 = FlowExtKt.collectAsStateWithLifecycle(homeCardViewModel.getModel(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, composerStartRestartGroup, 0, 7);
                ProvidableCompositionLocal<ApplicationDialog> localAppDialog2 = LocalAppDialogCompositionKt.getLocalAppDialog();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                Object objConsume2 = composerStartRestartGroup.consume(localAppDialog2);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                applicationDialog = (ApplicationDialog) objConsume2;
                int i13 = (i3 >> 3) & 14;
                timeClockPunchActionsRememberTimeClockPunchActions = TimeClockPunchActionsKt.rememberTimeClockPunchActions(homeCardViewModel, applicationDialog, composerStartRestartGroup, i13);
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
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 623440125, "CC(remember):TimeCardDetailView.kt#9igjgp");
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                i6 = i3;
                if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                mutableState = (MutableState) objRememberedValue2;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 623442200, "CC(remember):TimeCardDetailView.kt#9igjgp");
                objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    MutableState mutableStateMutableStateOf$default2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(mutableStateMutableStateOf$default2);
                    objRememberedValue3 = mutableStateMutableStateOf$default2;
                }
                mutableState2 = (MutableState) objRememberedValue3;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 623444152, "CC(remember):TimeCardDetailView.kt#9igjgp");
                objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                }
                mutableState3 = (MutableState) objRememberedValue4;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 623446242, "CC(remember):TimeCardDetailView.kt#9igjgp");
                objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue5 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(str4, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                }
                mutableState4 = (MutableState) objRememberedValue5;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 623454462, "CC(remember):TimeCardDetailView.kt#9igjgp");
                objRememberedValue6 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue6 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(localDateTime3, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
                }
                mutableState5 = (MutableState) objRememberedValue6;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 623477688, "CC(remember):TimeCardDetailView.kt#9igjgp");
                zChangedInstance = composerStartRestartGroup.changedInstance(homeCardViewModel) | composerStartRestartGroup.changedInstance(viewModel) | composerStartRestartGroup.changedInstance(coroutineScope) | composerStartRestartGroup.changedInstance(applicationDialog);
                Object objRememberedValue113 = composerStartRestartGroup.rememberedValue();
                if (zChangedInstance) {
                    applicationDialog2 = applicationDialog;
                    mutableState6 = mutableState2;
                    TimeCardDetailViewKt$TimeCardDetailView$1$1 timeCardDetailViewKt$TimeCardDetailView$1$3 = new TimeCardDetailViewKt$TimeCardDetailView$1$1(timeClockHomeCardViewModel, viewModel, mutableState5, coroutineScope, mutableState, applicationDialog2, mutableState6, null);
                    homeCardViewModel = timeClockHomeCardViewModel;
                    mutableState5 = mutableState5;
                    mutableState7 = mutableState;
                    viewModel = viewModel;
                    coroutineScope2 = coroutineScope;
                    timeCardDetailViewKt$TimeCardDetailView$1$1 = timeCardDetailViewKt$TimeCardDetailView$1$3;
                    composerStartRestartGroup.updateRememberedValue(timeCardDetailViewKt$TimeCardDetailView$1$1);
                } else {
                    applicationDialog2 = applicationDialog;
                    mutableState6 = mutableState2;
                    TimeCardDetailViewKt$TimeCardDetailView$1$1 timeCardDetailViewKt$TimeCardDetailView$1$4 = new TimeCardDetailViewKt$TimeCardDetailView$1$1(timeClockHomeCardViewModel, viewModel, mutableState5, coroutineScope, mutableState, applicationDialog2, mutableState6, null);
                    homeCardViewModel = timeClockHomeCardViewModel;
                    mutableState5 = mutableState5;
                    mutableState7 = mutableState;
                    viewModel = viewModel;
                    coroutineScope2 = coroutineScope;
                    timeCardDetailViewKt$TimeCardDetailView$1$1 = timeCardDetailViewKt$TimeCardDetailView$1$4;
                    composerStartRestartGroup.updateRememberedValue(timeCardDetailViewKt$TimeCardDetailView$1$1);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                i7 = i6 & 14;
                mutableState8 = mutableState5;
                EffectsKt.LaunchedEffect(viewModel, homeCardViewModel, (Function2) timeCardDetailViewKt$TimeCardDetailView$1$1, composerStartRestartGroup, i6 & 126);
                Object[] objArr3 = new Object[0];
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 623502287, "CC(remember):TimeCardDetailView.kt#9igjgp");
                objRememberedValue7 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue7 = new Function0() { // from class: com.cccis.cccone.views.home.timeclock.detail.TimeCardDetailViewKt$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return TimeCardDetailViewKt.TimeCardDetailView$lambda$19$0();
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue7);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                mutableState9 = (MutableState) RememberSaveableKt.rememberSaveable(objArr3, (Function0) objRememberedValue7, composerStartRestartGroup, 48);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 623506561, "CC(remember):TimeCardDetailView.kt#9igjgp");
                zChanged = composerStartRestartGroup.changed(mutableState9) | composerStartRestartGroup.changedInstance(localDateTime3);
                Object objRememberedValue114 = composerStartRestartGroup.rememberedValue();
                if (zChanged) {
                    i8 = i7;
                    TimeCardDetailViewModel timeCardDetailViewModel7 = viewModel;
                    MutableState mutableState110 = mutableState7;
                    CoroutineScope coroutineScope15 = coroutineScope2;
                    LocalDateTime localDateTime7 = localDateTime3;
                    timeClockHomeCardViewModel2 = timeClockHomeCardViewModel;
                    TimeCardDetailViewKt$TimeCardDetailView$2$1 timeCardDetailViewKt$TimeCardDetailView$2$3 = new TimeCardDetailViewKt$TimeCardDetailView$2$1(localDateTime7, mutableState9, coroutineScope15, mutableState110, timeCardDetailViewModel7, applicationDialog2, mutableState6, null);
                    localDateTime4 = localDateTime7;
                    mutableState10 = mutableState110;
                    timeCardDetailViewModel2 = timeCardDetailViewModel7;
                    coroutineScope3 = coroutineScope15;
                    timeCardDetailViewKt$TimeCardDetailView$2$1 = timeCardDetailViewKt$TimeCardDetailView$2$3;
                    composerStartRestartGroup.updateRememberedValue(timeCardDetailViewKt$TimeCardDetailView$2$1);
                } else {
                    i8 = i7;
                    TimeCardDetailViewModel timeCardDetailViewModel8 = viewModel;
                    MutableState mutableState111 = mutableState7;
                    CoroutineScope coroutineScope16 = coroutineScope2;
                    LocalDateTime localDateTime8 = localDateTime3;
                    timeClockHomeCardViewModel2 = timeClockHomeCardViewModel;
                    TimeCardDetailViewKt$TimeCardDetailView$2$1 timeCardDetailViewKt$TimeCardDetailView$2$4 = new TimeCardDetailViewKt$TimeCardDetailView$2$1(localDateTime8, mutableState9, coroutineScope16, mutableState111, timeCardDetailViewModel8, applicationDialog2, mutableState6, null);
                    localDateTime4 = localDateTime8;
                    mutableState10 = mutableState111;
                    timeCardDetailViewModel2 = timeCardDetailViewModel8;
                    coroutineScope3 = coroutineScope16;
                    timeCardDetailViewKt$TimeCardDetailView$2$1 = timeCardDetailViewKt$TimeCardDetailView$2$4;
                    composerStartRestartGroup.updateRememberedValue(timeCardDetailViewKt$TimeCardDetailView$2$1);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                EffectsKt.LaunchedEffect(timeCardDetailViewModel2, localDateTime4, (Function2) timeCardDetailViewKt$TimeCardDetailView$2$1, composerStartRestartGroup, ((i6 >> 9) & 112) | i8);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 623518424, "CC(remember):TimeCardDetailView.kt#9igjgp");
                timeCardDetailViewKt$TimeCardDetailView$3$1RememberedValue = composerStartRestartGroup.rememberedValue();
                if (timeCardDetailViewKt$TimeCardDetailView$3$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                    timeCardDetailViewKt$TimeCardDetailView$3$1RememberedValue = new TimeCardDetailViewKt$TimeCardDetailView$3$1(mutableState8, null);
                    composerStartRestartGroup.updateRememberedValue(timeCardDetailViewKt$TimeCardDetailView$3$1RememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                EffectsKt.LaunchedEffect(timeCardDetailViewModel2, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) timeCardDetailViewKt$TimeCardDetailView$3$1RememberedValue, composerStartRestartGroup, i8);
                Object[] objArr4 = new Object[0];
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 623526095, "CC(remember):TimeCardDetailView.kt#9igjgp");
                objRememberedValue8 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue8 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue8 = new Function0() { // from class: com.cccis.cccone.views.home.timeclock.detail.TimeCardDetailViewKt$$ExternalSyntheticLambda14
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return TimeCardDetailViewKt.TimeCardDetailView$lambda$24$0();
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue8);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                mutableState11 = (MutableState) RememberSaveableKt.rememberSaveable(objArr4, (Function0) objRememberedValue8, composerStartRestartGroup, 48);
                List<IPunchHistoryItem> punchHistoryItems2 = TimeCardDetailView$lambda$0(stateCollectAsStateWithLifecycle).getPunchHistoryItems();
                String strTimeCardDetailView$lambda$14 = TimeCardDetailView$lambda$13(mutableState4);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 623531737, "CC(remember):TimeCardDetailView.kt#9igjgp");
                boolean zChanged4 = composerStartRestartGroup.changed(mutableState11) | composerStartRestartGroup.changed(stateCollectAsStateWithLifecycle);
                localDateTime2 = localDateTime4;
                if ((i6 & 7168) == 2048) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                z3 = z2 | zChanged4;
                timeCardDetailViewKt$TimeCardDetailView$4$1RememberedValue = composerStartRestartGroup.rememberedValue();
                if (z3) {
                    state = stateCollectAsStateWithLifecycle;
                    timeCardDetailViewKt$TimeCardDetailView$4$1RememberedValue = new TimeCardDetailViewKt$TimeCardDetailView$4$1(mutableState11, mutableState4, state, onOpenRepairOrders, null);
                    composerStartRestartGroup.updateRememberedValue(timeCardDetailViewKt$TimeCardDetailView$4$1RememberedValue);
                } else {
                    state = stateCollectAsStateWithLifecycle;
                    timeCardDetailViewKt$TimeCardDetailView$4$1RememberedValue = new TimeCardDetailViewKt$TimeCardDetailView$4$1(mutableState11, mutableState4, state, onOpenRepairOrders, null);
                    composerStartRestartGroup.updateRememberedValue(timeCardDetailViewKt$TimeCardDetailView$4$1RememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                EffectsKt.LaunchedEffect(punchHistoryItems2, strTimeCardDetailView$lambda$14, (Function2) timeCardDetailViewKt$TimeCardDetailView$4$1RememberedValue, composerStartRestartGroup, 0);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 623548497, "CC(remember):TimeCardDetailView.kt#9igjgp");
                zChangedInstance2 = composerStartRestartGroup.changedInstance(timeClockHomeCardViewModel2);
                objRememberedValue9 = composerStartRestartGroup.rememberedValue();
                if (!zChangedInstance2) {
                    objRememberedValue9 = new Function1() { // from class: com.cccis.cccone.views.home.timeclock.detail.TimeCardDetailViewKt$$ExternalSyntheticLambda15
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj3) {
                            return TimeCardDetailViewKt.TimeCardDetailView$lambda$28$0(timeClockHomeCardViewModel2, (LifecycleResumePauseEffectScope) obj3);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue9);
                } else {
                    objRememberedValue9 = new Function1() { // from class: com.cccis.cccone.views.home.timeclock.detail.TimeCardDetailViewKt$$ExternalSyntheticLambda15
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj3) {
                            return TimeCardDetailViewKt.TimeCardDetailView$lambda$28$0(timeClockHomeCardViewModel2, (LifecycleResumePauseEffectScope) obj3);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue9);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                state2 = state;
                LifecycleEffectKt.LifecycleResumeEffect(timeClockHomeCardViewModel2, (LifecycleOwner) null, (Function1<? super LifecycleResumePauseEffectScope, ? extends LifecyclePauseOrDisposeEffectResult>) objRememberedValue9, composerStartRestartGroup, i13, 2);
                value = timeClockPunchActionsRememberTimeClockPunchActions.getSelectPunchTypeViewModel().getValue();
                if (value != null) {
                    str5 = "CC(remember):TimeCardDetailView.kt#9igjgp";
                    timeClockPunchActions = timeClockPunchActionsRememberTimeClockPunchActions;
                    i9 = 1;
                    composerStartRestartGroup.startReplaceGroup(-2143730804);
                    composerStartRestartGroup.endReplaceGroup();
                } else {
                    composerStartRestartGroup.startReplaceGroup(-2144476540);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "198@9831L45,201@9997L10,202@10048L36,205@10233L312,197@9785L760");
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 623561059, "CC(remember):TimeCardDetailView.kt#9igjgp");
                    zChangedInstance14 = composerStartRestartGroup.changedInstance(timeClockPunchActionsRememberTimeClockPunchActions);
                    objRememberedValue15 = composerStartRestartGroup.rememberedValue();
                    if (!zChangedInstance14) {
                        objRememberedValue15 = new Function0() { // from class: com.cccis.cccone.views.home.timeclock.detail.TimeCardDetailViewKt$$ExternalSyntheticLambda16
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return TimeCardDetailViewKt.TimeCardDetailView$lambda$29$0(timeClockPunchActionsRememberTimeClockPunchActions);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue15);
                    } else {
                        objRememberedValue15 = new Function0() { // from class: com.cccis.cccone.views.home.timeclock.detail.TimeCardDetailViewKt$$ExternalSyntheticLambda16
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return TimeCardDetailViewKt.TimeCardDetailView$lambda$29$0(timeClockPunchActionsRememberTimeClockPunchActions);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue15);
                    }
                    Function0 function19 = (Function0) objRememberedValue15;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    Modifier modifierWindowInsetsPadding2 = WindowInsetsPaddingKt.windowInsetsPadding(SizeKt.fillMaxHeight(Modifier.INSTANCE, 0.9f), WindowInsets_androidKt.getStatusBars(WindowInsets.INSTANCE, composerStartRestartGroup, 6));
                    String strStringResource2 = StringResources_androidKt.stringResource(R.string.sheet_close, composerStartRestartGroup, 0);
                    ComposableLambda composableLambdaRememberComposableLambda2 = ComposableLambdaKt.rememberComposableLambda(76053841, true, new Function3() { // from class: com.cccis.cccone.views.home.timeclock.detail.TimeCardDetailViewKt$$ExternalSyntheticLambda17
                        @Override // kotlin.jvm.functions.Function3
                        public final Object invoke(Object obj3, Object obj4, Object obj5) {
                            return TimeCardDetailViewKt.TimeCardDetailView$lambda$30(value, timeClockPunchActionsRememberTimeClockPunchActions, (ColumnScope) obj3, (Composer) obj4, ((Integer) obj5).intValue());
                        }
                    }, composerStartRestartGroup, 54);
                    str5 = "CC(remember):TimeCardDetailView.kt#9igjgp";
                    timeClockPunchActions = timeClockPunchActionsRememberTimeClockPunchActions;
                    i9 = 1;
                    CCCModalSheetKt.m10778CCCModalSheetvBC9BWo(function19, modifierWindowInsetsPadding2, null, null, 0L, 0L, strStringResource2, null, null, false, false, false, null, composableLambdaRememberComposableLambda2, composerStartRestartGroup, 0, 3078, 7100);
                    composerStartRestartGroup.endReplaceGroup();
                }
                value2 = timeClockPunchActions.getConfirmationModel().getValue();
                if (value2 == null) {
                    composerStartRestartGroup.startReplaceGroup(-2143686629);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "*214@10712L38,212@10625L136");
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1723816914, str5);
                    zChangedInstance3 = composerStartRestartGroup.changedInstance(timeClockPunchActions);
                    objRememberedValue10 = composerStartRestartGroup.rememberedValue();
                    if (!zChangedInstance3) {
                        objRememberedValue10 = new Function0() { // from class: com.cccis.cccone.views.home.timeclock.detail.TimeCardDetailViewKt$$ExternalSyntheticLambda18
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return TimeCardDetailViewKt.TimeCardDetailView$lambda$31$0$0(timeClockPunchActions);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue10);
                    } else {
                        objRememberedValue10 = new Function0() { // from class: com.cccis.cccone.views.home.timeclock.detail.TimeCardDetailViewKt$$ExternalSyntheticLambda18
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return TimeCardDetailViewKt.TimeCardDetailView$lambda$31$0$0(timeClockPunchActions);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue10);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    PunchInConfirmationViewKt.PunchInConfirmationDialog(value2, (Function0) objRememberedValue10, composerStartRestartGroup, 0);
                    Unit unit5 = Unit.INSTANCE;
                    composerStartRestartGroup.endReplaceGroup();
                    Unit unit6 = Unit.INSTANCE;
                } else {
                    composerStartRestartGroup.startReplaceGroup(-2143686630);
                    composerStartRestartGroup.endReplaceGroup();
                }
                value3 = timeClockPunchActions.getPunchValidationError().getValue();
                if (value3 == null) {
                    composerStartRestartGroup.startReplaceGroup(-2143467862);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "*221@10930L41,222@10995L23,219@10837L192");
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -2142793383, str5);
                    zChangedInstance4 = composerStartRestartGroup.changedInstance(timeClockPunchActions);
                    objRememberedValue11 = composerStartRestartGroup.rememberedValue();
                    if (!zChangedInstance4) {
                        objRememberedValue11 = new Function0() { // from class: com.cccis.cccone.views.home.timeclock.detail.TimeCardDetailViewKt$$ExternalSyntheticLambda19
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return TimeCardDetailViewKt.TimeCardDetailView$lambda$32$0$0(timeClockPunchActions);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue11);
                    } else {
                        objRememberedValue11 = new Function0() { // from class: com.cccis.cccone.views.home.timeclock.detail.TimeCardDetailViewKt$$ExternalSyntheticLambda19
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return TimeCardDetailViewKt.TimeCardDetailView$lambda$32$0$0(timeClockPunchActions);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue11);
                    }
                    Function0 function20 = (Function0) objRememberedValue11;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -2142791321, str5);
                    zChangedInstance5 = composerStartRestartGroup.changedInstance(timeClockPunchActions);
                    timeCardDetailViewKt$TimeCardDetailView$9$2$1RememberedValue = composerStartRestartGroup.rememberedValue();
                    if (!zChangedInstance5) {
                        timeCardDetailViewKt$TimeCardDetailView$9$2$1RememberedValue = new TimeCardDetailViewKt$TimeCardDetailView$9$2$1(timeClockPunchActions);
                        composerStartRestartGroup.updateRememberedValue(timeCardDetailViewKt$TimeCardDetailView$9$2$1RememberedValue);
                    } else {
                        timeCardDetailViewKt$TimeCardDetailView$9$2$1RememberedValue = new TimeCardDetailViewKt$TimeCardDetailView$9$2$1(timeClockPunchActions);
                        composerStartRestartGroup.updateRememberedValue(timeCardDetailViewKt$TimeCardDetailView$9$2$1RememberedValue);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    Function0 function21 = (Function0) ((KFunction) timeCardDetailViewKt$TimeCardDetailView$9$2$1RememberedValue);
                    str6 = str5;
                    coroutineScope4 = coroutineScope3;
                    TimeClockPunchValidationErrorViewKt.TimeClockPunchValidationErrorDialog(value3, function20, function21, composerStartRestartGroup, 0, 0);
                    composer2 = composerStartRestartGroup;
                    Unit unit7 = Unit.INSTANCE;
                    composer2.endReplaceGroup();
                    Unit unit8 = Unit.INSTANCE;
                } else {
                    composerStartRestartGroup.startReplaceGroup(-2143467863);
                    composerStartRestartGroup.endReplaceGroup();
                    str6 = str5;
                    composer2 = composerStartRestartGroup;
                    coroutineScope4 = coroutineScope3;
                }
                if (TimeCardDetailView$lambda$10(mutableState3)) {
                    composer2.startReplaceGroup(-2143211957);
                    ComposerKt.sourceInformation(composer2, "229@11184L26,230@11241L220,227@11071L401");
                    selectedDateItem = TimeCardDetailView$lambda$0(state2).getSelectedDateItem();
                    if (selectedDateItem != null) {
                        date = selectedDateItem.getDate();
                    } else {
                        date = null;
                    }
                    ComposerKt.sourceInformationMarkerStart(composer2, 623604336, str6);
                    objRememberedValue14 = composer2.rememberedValue();
                    if (objRememberedValue14 == Composer.INSTANCE.getEmpty()) {
                        mutableState18 = mutableState3;
                        objRememberedValue14 = new Function0() { // from class: com.cccis.cccone.views.home.timeclock.detail.TimeCardDetailViewKt$$ExternalSyntheticLambda1
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return TimeCardDetailViewKt.TimeCardDetailView$lambda$33$0(mutableState18);
                            }
                        };
                        composer2.updateRememberedValue(objRememberedValue14);
                    } else {
                        mutableState18 = mutableState3;
                    }
                    Function0 function22 = (Function0) objRememberedValue14;
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerStart(composer2, 623606354, str6);
                    zChangedInstance13 = composer2.changedInstance(coroutineScope4) | composer2.changedInstance(timeCardDetailViewModel2) | composer2.changedInstance(applicationDialog2);
                    Object objRememberedValue115 = composer2.rememberedValue();
                    if (zChangedInstance13) {
                        final CoroutineScope coroutineScope17 = coroutineScope4;
                        final TimeCardDetailViewModel timeCardDetailViewModel9 = timeCardDetailViewModel2;
                        timeClockPunchActions2 = timeClockPunchActions;
                        applicationDialog3 = applicationDialog2;
                        mutableState14 = mutableState6;
                        mutableState15 = mutableState18;
                        final MutableState mutableState28 = mutableState10;
                        obj2 = new Function1() { // from class: com.cccis.cccone.views.home.timeclock.detail.TimeCardDetailViewKt$$ExternalSyntheticLambda2
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj3) {
                                return TimeCardDetailViewKt.TimeCardDetailView$lambda$34$0(mutableState15, mutableState8, coroutineScope17, mutableState28, timeCardDetailViewModel9, applicationDialog3, mutableState14, (LocalDateTime) obj3);
                            }
                        };
                        mutableState12 = mutableState8;
                        coroutineScope5 = coroutineScope17;
                        mutableState13 = mutableState28;
                        timeCardDetailViewModel3 = timeCardDetailViewModel9;
                        composer2.updateRememberedValue(obj2);
                    } else {
                        final CoroutineScope coroutineScope18 = coroutineScope4;
                        final TimeCardDetailViewModel timeCardDetailViewModel10 = timeCardDetailViewModel2;
                        timeClockPunchActions2 = timeClockPunchActions;
                        applicationDialog3 = applicationDialog2;
                        mutableState14 = mutableState6;
                        mutableState15 = mutableState18;
                        final MutableState mutableState29 = mutableState10;
                        obj2 = new Function1() { // from class: com.cccis.cccone.views.home.timeclock.detail.TimeCardDetailViewKt$$ExternalSyntheticLambda2
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj3) {
                                return TimeCardDetailViewKt.TimeCardDetailView$lambda$34$0(mutableState15, mutableState8, coroutineScope18, mutableState29, timeCardDetailViewModel10, applicationDialog3, mutableState14, (LocalDateTime) obj3);
                            }
                        };
                        mutableState12 = mutableState8;
                        coroutineScope5 = coroutineScope18;
                        mutableState13 = mutableState29;
                        timeCardDetailViewModel3 = timeCardDetailViewModel10;
                        composer2.updateRememberedValue(obj2);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    TimeCardDatePickerKt.TimeCardDetailDatePickerDialog(date, function22, (Function1) obj2, composer2, 48);
                    composer2.endReplaceGroup();
                } else {
                    timeCardDetailViewModel3 = timeCardDetailViewModel2;
                    mutableState12 = mutableState8;
                    coroutineScope5 = coroutineScope4;
                    applicationDialog3 = applicationDialog2;
                    mutableState13 = mutableState10;
                    mutableState14 = mutableState6;
                    timeClockPunchActions2 = timeClockPunchActions;
                    i9 = i9;
                    mutableState15 = mutableState3;
                    composer2.startReplaceGroup(-2142811220);
                    composer2.endReplaceGroup();
                }
                Modifier modifierM1455backgroundbw27NRU$default2 = BackgroundKt.m1455backgroundbw27NRU$default(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, i9, null), Color.INSTANCE.m6624getWhite0d7_KjU(), null, 2, null);
                mutableState16 = mutableState14;
                ComposerKt.sourceInformationMarkerStart(composer2, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy6 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                int iHashCode7 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
                CompositionLocalMap currentCompositionLocalMap7 = composer2.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier7 = ComposedModifierKt.materializeModifier(composer2, modifierM1455backgroundbw27NRU$default2);
                constructor = ComposeUiNode.INSTANCE.getConstructor();
                ComposerKt.sourceInformationMarkerStart(composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!(composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composer2.startReusableNode();
                if (composer2.getInserting()) {
                    composer2.createNode(constructor);
                } else {
                    composer2.useNode();
                }
                Composer composerM5689constructorimpl7 = Updater.m5689constructorimpl(composer2);
                Updater.m5697setimpl(composerM5689constructorimpl7, measurePolicyMaybeCachedBoxMeasurePolicy6, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m5697setimpl(composerM5689constructorimpl7, currentCompositionLocalMap7, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m5693initimpl(composerM5689constructorimpl7, Integer.valueOf(iHashCode7), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m5695reconcileimpl(composerM5689constructorimpl7, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m5697setimpl(composerM5689constructorimpl7, modifierMaterializeModifier7, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composer2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance6 = BoxScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composer2, 2059098783, "C243@11598L1910:TimeCardDetailView.kt#4ah4c0");
                Modifier modifierFillMaxSize$default2 = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
                ComposerKt.sourceInformationMarkerStart(composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                MeasurePolicy measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer2, 0);
                ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                int iHashCode8 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
                CompositionLocalMap currentCompositionLocalMap8 = composer2.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier8 = ComposedModifierKt.materializeModifier(composer2, modifierFillMaxSize$default2);
                constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                mutableState17 = mutableState13;
                ComposerKt.sourceInformationMarkerStart(composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!(composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composer2.startReusableNode();
                if (composer2.getInserting()) {
                    composer2.createNode(constructor2);
                } else {
                    composer2.useNode();
                }
                Composer composerM5689constructorimpl8 = Updater.m5689constructorimpl(composer2);
                Updater.m5697setimpl(composerM5689constructorimpl8, measurePolicyColumnMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m5697setimpl(composerM5689constructorimpl8, currentCompositionLocalMap8, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m5693initimpl(composerM5689constructorimpl8, Integer.valueOf(iHashCode8), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m5695reconcileimpl(composerM5689constructorimpl8, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m5697setimpl(composerM5689constructorimpl8, modifierMaterializeModifier8, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composer2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composer2, -1176308483, "C246@11741L25,244@11654L127,250@11897L18,251@11946L19,252@11993L16,253@12038L17,254@12088L21,255@12139L18,248@11794L456,260@12375L214,258@12263L341,265@12617L881:TimeCardDetailView.kt#4ah4c0");
                ComposerKt.sourceInformationMarkerStart(composer2, 1070434187, str6);
                objRememberedValue12 = composer2.rememberedValue();
                if (objRememberedValue12 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue12 = new Function0() { // from class: com.cccis.cccone.views.home.timeclock.detail.TimeCardDetailViewKt$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return TimeCardDetailViewKt.TimeCardDetailView$lambda$35$0$0$0(mutableState15);
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue12);
                }
                ComposerKt.sourceInformationMarkerEnd(composer2);
                i10 = i6 >> 6;
                TimeCardDetailHeader(onDismiss, (Function0) objRememberedValue12, composer2, (i10 & 14) | 48);
                TimeClockContentViewModelBase timeClockContentViewModelBaseTimeCardDetailView$lambda$2 = TimeCardDetailView$lambda$1(stateCollectAsStateWithLifecycle4);
                ComposerKt.sourceInformationMarkerStart(composer2, 1070439172, str6);
                zChangedInstance6 = composer2.changedInstance(timeClockPunchActions2);
                timeCardDetailViewKt$TimeCardDetailView$12$1$2$1RememberedValue = composer2.rememberedValue();
                if (!zChangedInstance6) {
                    timeCardDetailViewKt$TimeCardDetailView$12$1$2$1RememberedValue = new TimeCardDetailViewKt$TimeCardDetailView$12$1$2$1(timeClockPunchActions2);
                    composer2.updateRememberedValue(timeCardDetailViewKt$TimeCardDetailView$12$1$2$1RememberedValue);
                } else {
                    timeCardDetailViewKt$TimeCardDetailView$12$1$2$1RememberedValue = new TimeCardDetailViewKt$TimeCardDetailView$12$1$2$1(timeClockPunchActions2);
                    composer2.updateRememberedValue(timeCardDetailViewKt$TimeCardDetailView$12$1$2$1RememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composer2);
                Function0 function23 = (Function0) ((KFunction) timeCardDetailViewKt$TimeCardDetailView$12$1$2$1RememberedValue);
                ComposerKt.sourceInformationMarkerStart(composer2, 1070440741, str6);
                zChangedInstance7 = composer2.changedInstance(timeClockPunchActions2);
                timeCardDetailViewKt$TimeCardDetailView$12$1$3$1RememberedValue = composer2.rememberedValue();
                if (!zChangedInstance7) {
                    timeCardDetailViewKt$TimeCardDetailView$12$1$3$1RememberedValue = new TimeCardDetailViewKt$TimeCardDetailView$12$1$3$1(timeClockPunchActions2);
                    composer2.updateRememberedValue(timeCardDetailViewKt$TimeCardDetailView$12$1$3$1RememberedValue);
                } else {
                    timeCardDetailViewKt$TimeCardDetailView$12$1$3$1RememberedValue = new TimeCardDetailViewKt$TimeCardDetailView$12$1$3$1(timeClockPunchActions2);
                    composer2.updateRememberedValue(timeCardDetailViewKt$TimeCardDetailView$12$1$3$1RememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composer2);
                function0 = (Function0) ((KFunction) timeCardDetailViewKt$TimeCardDetailView$12$1$3$1RememberedValue);
                ComposerKt.sourceInformationMarkerStart(composer2, 1070442242, str6);
                zChangedInstance8 = composer2.changedInstance(timeClockPunchActions2);
                timeCardDetailViewKt$TimeCardDetailView$12$1$4$1RememberedValue = composer2.rememberedValue();
                if (!zChangedInstance8) {
                    timeCardDetailViewKt$TimeCardDetailView$12$1$4$1RememberedValue = new TimeCardDetailViewKt$TimeCardDetailView$12$1$4$1(timeClockPunchActions2);
                    composer2.updateRememberedValue(timeCardDetailViewKt$TimeCardDetailView$12$1$4$1RememberedValue);
                } else {
                    timeCardDetailViewKt$TimeCardDetailView$12$1$4$1RememberedValue = new TimeCardDetailViewKt$TimeCardDetailView$12$1$4$1(timeClockPunchActions2);
                    composer2.updateRememberedValue(timeCardDetailViewKt$TimeCardDetailView$12$1$4$1RememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composer2);
                Function0 function24 = (Function0) ((KFunction) timeCardDetailViewKt$TimeCardDetailView$12$1$4$1RememberedValue);
                ComposerKt.sourceInformationMarkerStart(composer2, 1070443683, str6);
                zChangedInstance9 = composer2.changedInstance(timeClockPunchActions2);
                timeCardDetailViewKt$TimeCardDetailView$12$1$5$1RememberedValue = composer2.rememberedValue();
                if (zChangedInstance9) {
                    function1 = function0;
                    if (timeCardDetailViewKt$TimeCardDetailView$12$1$5$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    Function0 function110 = (Function0) ((KFunction) timeCardDetailViewKt$TimeCardDetailView$12$1$5$1RememberedValue);
                    ComposerKt.sourceInformationMarkerStart(composer2, 1070445287, str6);
                    zChangedInstance10 = composer2.changedInstance(timeClockPunchActions2);
                    timeCardDetailViewKt$TimeCardDetailView$12$1$6$1RememberedValue = composer2.rememberedValue();
                    if (!zChangedInstance10) {
                        timeCardDetailViewKt$TimeCardDetailView$12$1$6$1RememberedValue = new TimeCardDetailViewKt$TimeCardDetailView$12$1$6$1(timeClockPunchActions2);
                        composer2.updateRememberedValue(timeCardDetailViewKt$TimeCardDetailView$12$1$6$1RememberedValue);
                    } else {
                        timeCardDetailViewKt$TimeCardDetailView$12$1$6$1RememberedValue = new TimeCardDetailViewKt$TimeCardDetailView$12$1$6$1(timeClockPunchActions2);
                        composer2.updateRememberedValue(timeCardDetailViewKt$TimeCardDetailView$12$1$6$1RememberedValue);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    function2 = (Function0) ((KFunction) timeCardDetailViewKt$TimeCardDetailView$12$1$6$1RememberedValue);
                    ComposerKt.sourceInformationMarkerStart(composer2, 1070446916, str6);
                    zChangedInstance11 = composer2.changedInstance(timeClockPunchActions2);
                    timeCardDetailViewKt$TimeCardDetailView$12$1$7$1RememberedValue = composer2.rememberedValue();
                    if (zChangedInstance11) {
                        function3 = function2;
                        if (timeCardDetailViewKt$TimeCardDetailView$12$1$7$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                        }
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        composer3 = composer2;
                        str7 = str6;
                        TimeClockHomeCardViewKt.TimeClockContentSlot(timeClockContentViewModelBaseTimeCardDetailView$lambda$2, function23, function1, function24, function110, function3, (Function0) ((KFunction) timeCardDetailViewKt$TimeCardDetailView$12$1$7$1RememberedValue), !TimeCardDetailView$lambda$2(stateCollectAsStateWithLifecycle5).getBreakPunchItems().isEmpty(), false, false, composer3, 0, 768);
                        List<TimeCardDetailCalendarDateItem> calendarDateItems5 = TimeCardDetailView$lambda$0(state2).getCalendarDateItems();
                        ComposerKt.sourceInformationMarkerStart(composer3, 1070454664, str7);
                        zChangedInstance12 = composer3.changedInstance(coroutineScope5) | composer3.changedInstance(timeCardDetailViewModel3) | composer3.changedInstance(applicationDialog3);
                        Object objRememberedValue116 = composer3.rememberedValue();
                        if (zChangedInstance12) {
                            str8 = str7;
                            final MutableState mutableState210 = mutableState12;
                            final ApplicationDialog applicationDialog19 = applicationDialog3;
                            obj = new Function1() { // from class: com.cccis.cccone.views.home.timeclock.detail.TimeCardDetailViewKt$$ExternalSyntheticLambda11
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj3) {
                                    return TimeCardDetailViewKt.TimeCardDetailView$lambda$35$0$7$0(mutableState210, coroutineScope5, mutableState17, timeCardDetailViewModel3, applicationDialog19, mutableState16, (TimeCardDetailCalendarDateItem) obj3);
                                }
                            };
                            applicationDialog4 = applicationDialog19;
                            composer3.updateRememberedValue(obj);
                        } else {
                            str8 = str7;
                            final MutableState mutableState211 = mutableState12;
                            final ApplicationDialog applicationDialog110 = applicationDialog3;
                            obj = new Function1() { // from class: com.cccis.cccone.views.home.timeclock.detail.TimeCardDetailViewKt$$ExternalSyntheticLambda11
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj3) {
                                    return TimeCardDetailViewKt.TimeCardDetailView$lambda$35$0$7$0(mutableState211, coroutineScope5, mutableState17, timeCardDetailViewModel3, applicationDialog110, mutableState16, (TimeCardDetailCalendarDateItem) obj3);
                                }
                            };
                            applicationDialog4 = applicationDialog110;
                            composer3.updateRememberedValue(obj);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        DetailHistoryViewsKt.TimeCardDetailDateTabBarView(calendarDateItems5, (Function1) obj, null, composer3, 0, 4);
                        Modifier modifierM2047paddingqDBjuR4 = PaddingKt.m2047paddingqDBjuR0(ColumnScope.weight$default(columnScopeInstance2, SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 1.0f, false, 2, null), Dp.m9424constructorimpl(13.0f), Dp.m9424constructorimpl(20.0f), Dp.m9424constructorimpl(13.0f), Dp.m9424constructorimpl(20.0f));
                        ComposerKt.sourceInformationMarkerStart(composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                        MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy7 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                        ComposerKt.sourceInformationMarkerStart(composer3, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                        int iHashCode9 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer3, 0));
                        CompositionLocalMap currentCompositionLocalMap9 = composer3.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier9 = ComposedModifierKt.materializeModifier(composer3, modifierM2047paddingqDBjuR4);
                        constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                        ComposerKt.sourceInformationMarkerStart(composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                        if (!(composer3.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        composer3.startReusableNode();
                        if (composer3.getInserting()) {
                            composer3.createNode(constructor3);
                        } else {
                            composer3.useNode();
                        }
                        Composer composerM5689constructorimpl9 = Updater.m5689constructorimpl(composer3);
                        Updater.m5697setimpl(composerM5689constructorimpl9, measurePolicyMaybeCachedBoxMeasurePolicy7, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m5697setimpl(composerM5689constructorimpl9, currentCompositionLocalMap9, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Updater.m5693initimpl(composerM5689constructorimpl9, Integer.valueOf(iHashCode9), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                        Updater.m5695reconcileimpl(composerM5689constructorimpl9, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                        Updater.m5697setimpl(composerM5689constructorimpl9, modifierMaterializeModifier9, ComposeUiNode.INSTANCE.getSetModifier());
                        ComposerKt.sourceInformationMarkerStart(composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                        BoxScopeInstance boxScopeInstance7 = BoxScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart(composer3, -1424418612, "C:TimeCardDetailView.kt#4ah4c0");
                        if (TimeCardDetailView$lambda$0(state2).getError() != null) {
                            composer3.startReplaceGroup(-1569968473);
                            ComposerKt.sourceInformation(composer3, "274@13024L55,272@12895L207");
                            PunchHistoryErrorModel punchHistoryErrorModelCreateDefault5 = PunchHistoryErrorModel.INSTANCE.createDefault();
                            ComposerKt.sourceInformationMarkerStart(composer3, -1569964497, str8);
                            zChanged2 = composer3.changed(state2);
                            objRememberedValue13 = composer3.rememberedValue();
                            if (!zChanged2) {
                                final ApplicationDialog applicationDialog111 = applicationDialog4;
                                final CoroutineScope coroutineScope19 = coroutineScope5;
                                Function0 function111 = new Function0() { // from class: com.cccis.cccone.views.home.timeclock.detail.TimeCardDetailViewKt$$ExternalSyntheticLambda12
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return TimeCardDetailViewKt.TimeCardDetailView$lambda$35$0$8$0$0(state2, coroutineScope19, mutableState17, timeCardDetailViewModel, applicationDialog111, mutableState16);
                                    }
                                };
                                composer3.updateRememberedValue(function111);
                                objRememberedValue13 = function111;
                            } else {
                                final ApplicationDialog applicationDialog112 = applicationDialog4;
                                final CoroutineScope coroutineScope110 = coroutineScope5;
                                Function0 function112 = new Function0() { // from class: com.cccis.cccone.views.home.timeclock.detail.TimeCardDetailViewKt$$ExternalSyntheticLambda12
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return TimeCardDetailViewKt.TimeCardDetailView$lambda$35$0$8$0$0(state2, coroutineScope110, mutableState17, timeCardDetailViewModel, applicationDialog112, mutableState16);
                                    }
                                };
                                composer3.updateRememberedValue(function112);
                                objRememberedValue13 = function112;
                            }
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            composerStartRestartGroup = composer3;
                            DetailHistoryViewsKt.PunchHistoryErrorView(punchHistoryErrorModelCreateDefault5, (Function0) objRememberedValue13, null, composerStartRestartGroup, 0, 4);
                            composerStartRestartGroup.endReplaceGroup();
                        } else {
                            composerStartRestartGroup = composer3;
                            if (TimeCardDetailView$lambda$0(state2).getPunchHistoryItems().isEmpty()) {
                                composerStartRestartGroup.startReplaceGroup(-1569960084);
                                ComposerKt.sourceInformation(composerStartRestartGroup, "276@13160L116");
                                DetailHistoryViewsKt.PunchHistoryEmptyView(PunchHistoryEmptyModel.INSTANCE.createDefault(), null, composerStartRestartGroup, 0, 2);
                                composerStartRestartGroup.endReplaceGroup();
                            } else {
                                composerStartRestartGroup.startReplaceGroup(-1569955399);
                                ComposerKt.sourceInformation(composerStartRestartGroup, "279@13305L161");
                                DetailHistoryViewsKt.PunchHistoryView(TimeCardDetailView$lambda$0(state2).getPunchHistoryItems(), onOpenRepairOrders, null, composerStartRestartGroup, i10 & 112, 4);
                                composerStartRestartGroup = composerStartRestartGroup;
                                composerStartRestartGroup.endReplaceGroup();
                            }
                        }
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
                        if (TimeCardDetailView$lambda$7(mutableState16)) {
                            composerStartRestartGroup.startReplaceGroup(2060961200);
                            ComposerKt.sourceInformation(composerStartRestartGroup, "287@13550L30");
                            TimeCardDetailLoadingOverlay(composerStartRestartGroup, 0);
                            composerStartRestartGroup.endReplaceGroup();
                        } else {
                            composerStartRestartGroup.startReplaceGroup(2061013094);
                            composerStartRestartGroup.endReplaceGroup();
                        }
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        composerStartRestartGroup.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        str3 = str4;
                    } else {
                        function3 = function2;
                    }
                    timeCardDetailViewKt$TimeCardDetailView$12$1$7$1RememberedValue = new TimeCardDetailViewKt$TimeCardDetailView$12$1$7$1(timeClockPunchActions2);
                    composer2.updateRememberedValue(timeCardDetailViewKt$TimeCardDetailView$12$1$7$1RememberedValue);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    composer3 = composer2;
                    str7 = str6;
                    TimeClockHomeCardViewKt.TimeClockContentSlot(timeClockContentViewModelBaseTimeCardDetailView$lambda$2, function23, function1, function24, function110, function3, (Function0) ((KFunction) timeCardDetailViewKt$TimeCardDetailView$12$1$7$1RememberedValue), !TimeCardDetailView$lambda$2(stateCollectAsStateWithLifecycle5).getBreakPunchItems().isEmpty(), false, false, composer3, 0, 768);
                    List<TimeCardDetailCalendarDateItem> calendarDateItems6 = TimeCardDetailView$lambda$0(state2).getCalendarDateItems();
                    ComposerKt.sourceInformationMarkerStart(composer3, 1070454664, str7);
                    zChangedInstance12 = composer3.changedInstance(coroutineScope5) | composer3.changedInstance(timeCardDetailViewModel3) | composer3.changedInstance(applicationDialog3);
                    Object objRememberedValue117 = composer3.rememberedValue();
                    if (zChangedInstance12) {
                        str8 = str7;
                        final MutableState mutableState212 = mutableState12;
                        final ApplicationDialog applicationDialog113 = applicationDialog3;
                        obj = new Function1() { // from class: com.cccis.cccone.views.home.timeclock.detail.TimeCardDetailViewKt$$ExternalSyntheticLambda11
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj3) {
                                return TimeCardDetailViewKt.TimeCardDetailView$lambda$35$0$7$0(mutableState212, coroutineScope5, mutableState17, timeCardDetailViewModel3, applicationDialog113, mutableState16, (TimeCardDetailCalendarDateItem) obj3);
                            }
                        };
                        applicationDialog4 = applicationDialog113;
                        composer3.updateRememberedValue(obj);
                    } else {
                        str8 = str7;
                        final MutableState mutableState213 = mutableState12;
                        final ApplicationDialog applicationDialog114 = applicationDialog3;
                        obj = new Function1() { // from class: com.cccis.cccone.views.home.timeclock.detail.TimeCardDetailViewKt$$ExternalSyntheticLambda11
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj3) {
                                return TimeCardDetailViewKt.TimeCardDetailView$lambda$35$0$7$0(mutableState213, coroutineScope5, mutableState17, timeCardDetailViewModel3, applicationDialog114, mutableState16, (TimeCardDetailCalendarDateItem) obj3);
                            }
                        };
                        applicationDialog4 = applicationDialog114;
                        composer3.updateRememberedValue(obj);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    DetailHistoryViewsKt.TimeCardDetailDateTabBarView(calendarDateItems6, (Function1) obj, null, composer3, 0, 4);
                    Modifier modifierM2047paddingqDBjuR5 = PaddingKt.m2047paddingqDBjuR0(ColumnScope.weight$default(columnScopeInstance2, SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 1.0f, false, 2, null), Dp.m9424constructorimpl(13.0f), Dp.m9424constructorimpl(20.0f), Dp.m9424constructorimpl(13.0f), Dp.m9424constructorimpl(20.0f));
                    ComposerKt.sourceInformationMarkerStart(composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy8 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                    ComposerKt.sourceInformationMarkerStart(composer3, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                    int iHashCode10 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer3, 0));
                    CompositionLocalMap currentCompositionLocalMap10 = composer3.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier10 = ComposedModifierKt.materializeModifier(composer3, modifierM2047paddingqDBjuR5);
                    constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                    ComposerKt.sourceInformationMarkerStart(composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!(composer3.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composer3.startReusableNode();
                    if (composer3.getInserting()) {
                        composer3.createNode(constructor3);
                    } else {
                        composer3.useNode();
                    }
                    Composer composerM5689constructorimpl10 = Updater.m5689constructorimpl(composer3);
                    Updater.m5697setimpl(composerM5689constructorimpl10, measurePolicyMaybeCachedBoxMeasurePolicy8, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m5697setimpl(composerM5689constructorimpl10, currentCompositionLocalMap10, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Updater.m5693initimpl(composerM5689constructorimpl10, Integer.valueOf(iHashCode10), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                    Updater.m5695reconcileimpl(composerM5689constructorimpl10, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                    Updater.m5697setimpl(composerM5689constructorimpl10, modifierMaterializeModifier10, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                    BoxScopeInstance boxScopeInstance8 = BoxScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composer3, -1424418612, "C:TimeCardDetailView.kt#4ah4c0");
                    if (TimeCardDetailView$lambda$0(state2).getError() != null) {
                        composer3.startReplaceGroup(-1569968473);
                        ComposerKt.sourceInformation(composer3, "274@13024L55,272@12895L207");
                        PunchHistoryErrorModel punchHistoryErrorModelCreateDefault6 = PunchHistoryErrorModel.INSTANCE.createDefault();
                        ComposerKt.sourceInformationMarkerStart(composer3, -1569964497, str8);
                        zChanged2 = composer3.changed(state2);
                        objRememberedValue13 = composer3.rememberedValue();
                        if (!zChanged2) {
                            final ApplicationDialog applicationDialog115 = applicationDialog4;
                            final CoroutineScope coroutineScope111 = coroutineScope5;
                            Function0 function113 = new Function0() { // from class: com.cccis.cccone.views.home.timeclock.detail.TimeCardDetailViewKt$$ExternalSyntheticLambda12
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return TimeCardDetailViewKt.TimeCardDetailView$lambda$35$0$8$0$0(state2, coroutineScope111, mutableState17, timeCardDetailViewModel, applicationDialog115, mutableState16);
                                }
                            };
                            composer3.updateRememberedValue(function113);
                            objRememberedValue13 = function113;
                        } else {
                            final ApplicationDialog applicationDialog116 = applicationDialog4;
                            final CoroutineScope coroutineScope112 = coroutineScope5;
                            Function0 function114 = new Function0() { // from class: com.cccis.cccone.views.home.timeclock.detail.TimeCardDetailViewKt$$ExternalSyntheticLambda12
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return TimeCardDetailViewKt.TimeCardDetailView$lambda$35$0$8$0$0(state2, coroutineScope112, mutableState17, timeCardDetailViewModel, applicationDialog116, mutableState16);
                                }
                            };
                            composer3.updateRememberedValue(function114);
                            objRememberedValue13 = function114;
                        }
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        composerStartRestartGroup = composer3;
                        DetailHistoryViewsKt.PunchHistoryErrorView(punchHistoryErrorModelCreateDefault6, (Function0) objRememberedValue13, null, composerStartRestartGroup, 0, 4);
                        composerStartRestartGroup.endReplaceGroup();
                    } else {
                        composerStartRestartGroup = composer3;
                        if (TimeCardDetailView$lambda$0(state2).getPunchHistoryItems().isEmpty()) {
                            composerStartRestartGroup.startReplaceGroup(-1569960084);
                            ComposerKt.sourceInformation(composerStartRestartGroup, "276@13160L116");
                            DetailHistoryViewsKt.PunchHistoryEmptyView(PunchHistoryEmptyModel.INSTANCE.createDefault(), null, composerStartRestartGroup, 0, 2);
                            composerStartRestartGroup.endReplaceGroup();
                        } else {
                            composerStartRestartGroup.startReplaceGroup(-1569955399);
                            ComposerKt.sourceInformation(composerStartRestartGroup, "279@13305L161");
                            DetailHistoryViewsKt.PunchHistoryView(TimeCardDetailView$lambda$0(state2).getPunchHistoryItems(), onOpenRepairOrders, null, composerStartRestartGroup, i10 & 112, 4);
                            composerStartRestartGroup = composerStartRestartGroup;
                            composerStartRestartGroup.endReplaceGroup();
                        }
                    }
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
                    if (TimeCardDetailView$lambda$7(mutableState16)) {
                        composerStartRestartGroup.startReplaceGroup(2060961200);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "287@13550L30");
                        TimeCardDetailLoadingOverlay(composerStartRestartGroup, 0);
                        composerStartRestartGroup.endReplaceGroup();
                    } else {
                        composerStartRestartGroup.startReplaceGroup(2061013094);
                        composerStartRestartGroup.endReplaceGroup();
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    composerStartRestartGroup.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    str3 = str4;
                } else {
                    function1 = function0;
                }
                timeCardDetailViewKt$TimeCardDetailView$12$1$5$1RememberedValue = new TimeCardDetailViewKt$TimeCardDetailView$12$1$5$1(timeClockPunchActions2);
                composer2.updateRememberedValue(timeCardDetailViewKt$TimeCardDetailView$12$1$5$1RememberedValue);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                Function0 function115 = (Function0) ((KFunction) timeCardDetailViewKt$TimeCardDetailView$12$1$5$1RememberedValue);
                ComposerKt.sourceInformationMarkerStart(composer2, 1070445287, str6);
                zChangedInstance10 = composer2.changedInstance(timeClockPunchActions2);
                timeCardDetailViewKt$TimeCardDetailView$12$1$6$1RememberedValue = composer2.rememberedValue();
                if (!zChangedInstance10) {
                    timeCardDetailViewKt$TimeCardDetailView$12$1$6$1RememberedValue = new TimeCardDetailViewKt$TimeCardDetailView$12$1$6$1(timeClockPunchActions2);
                    composer2.updateRememberedValue(timeCardDetailViewKt$TimeCardDetailView$12$1$6$1RememberedValue);
                } else {
                    timeCardDetailViewKt$TimeCardDetailView$12$1$6$1RememberedValue = new TimeCardDetailViewKt$TimeCardDetailView$12$1$6$1(timeClockPunchActions2);
                    composer2.updateRememberedValue(timeCardDetailViewKt$TimeCardDetailView$12$1$6$1RememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composer2);
                function2 = (Function0) ((KFunction) timeCardDetailViewKt$TimeCardDetailView$12$1$6$1RememberedValue);
                ComposerKt.sourceInformationMarkerStart(composer2, 1070446916, str6);
                zChangedInstance11 = composer2.changedInstance(timeClockPunchActions2);
                timeCardDetailViewKt$TimeCardDetailView$12$1$7$1RememberedValue = composer2.rememberedValue();
                if (zChangedInstance11) {
                    function3 = function2;
                    if (timeCardDetailViewKt$TimeCardDetailView$12$1$7$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    composer3 = composer2;
                    str7 = str6;
                    TimeClockHomeCardViewKt.TimeClockContentSlot(timeClockContentViewModelBaseTimeCardDetailView$lambda$2, function23, function1, function24, function115, function3, (Function0) ((KFunction) timeCardDetailViewKt$TimeCardDetailView$12$1$7$1RememberedValue), !TimeCardDetailView$lambda$2(stateCollectAsStateWithLifecycle5).getBreakPunchItems().isEmpty(), false, false, composer3, 0, 768);
                    List<TimeCardDetailCalendarDateItem> calendarDateItems7 = TimeCardDetailView$lambda$0(state2).getCalendarDateItems();
                    ComposerKt.sourceInformationMarkerStart(composer3, 1070454664, str7);
                    zChangedInstance12 = composer3.changedInstance(coroutineScope5) | composer3.changedInstance(timeCardDetailViewModel3) | composer3.changedInstance(applicationDialog3);
                    Object objRememberedValue118 = composer3.rememberedValue();
                    if (zChangedInstance12) {
                        str8 = str7;
                        final MutableState mutableState214 = mutableState12;
                        final ApplicationDialog applicationDialog117 = applicationDialog3;
                        obj = new Function1() { // from class: com.cccis.cccone.views.home.timeclock.detail.TimeCardDetailViewKt$$ExternalSyntheticLambda11
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj3) {
                                return TimeCardDetailViewKt.TimeCardDetailView$lambda$35$0$7$0(mutableState214, coroutineScope5, mutableState17, timeCardDetailViewModel3, applicationDialog117, mutableState16, (TimeCardDetailCalendarDateItem) obj3);
                            }
                        };
                        applicationDialog4 = applicationDialog117;
                        composer3.updateRememberedValue(obj);
                    } else {
                        str8 = str7;
                        final MutableState mutableState215 = mutableState12;
                        final ApplicationDialog applicationDialog118 = applicationDialog3;
                        obj = new Function1() { // from class: com.cccis.cccone.views.home.timeclock.detail.TimeCardDetailViewKt$$ExternalSyntheticLambda11
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj3) {
                                return TimeCardDetailViewKt.TimeCardDetailView$lambda$35$0$7$0(mutableState215, coroutineScope5, mutableState17, timeCardDetailViewModel3, applicationDialog118, mutableState16, (TimeCardDetailCalendarDateItem) obj3);
                            }
                        };
                        applicationDialog4 = applicationDialog118;
                        composer3.updateRememberedValue(obj);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    DetailHistoryViewsKt.TimeCardDetailDateTabBarView(calendarDateItems7, (Function1) obj, null, composer3, 0, 4);
                    Modifier modifierM2047paddingqDBjuR6 = PaddingKt.m2047paddingqDBjuR0(ColumnScope.weight$default(columnScopeInstance2, SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 1.0f, false, 2, null), Dp.m9424constructorimpl(13.0f), Dp.m9424constructorimpl(20.0f), Dp.m9424constructorimpl(13.0f), Dp.m9424constructorimpl(20.0f));
                    ComposerKt.sourceInformationMarkerStart(composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy9 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                    ComposerKt.sourceInformationMarkerStart(composer3, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                    int iHashCode11 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer3, 0));
                    CompositionLocalMap currentCompositionLocalMap11 = composer3.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier11 = ComposedModifierKt.materializeModifier(composer3, modifierM2047paddingqDBjuR6);
                    constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                    ComposerKt.sourceInformationMarkerStart(composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!(composer3.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composer3.startReusableNode();
                    if (composer3.getInserting()) {
                        composer3.createNode(constructor3);
                    } else {
                        composer3.useNode();
                    }
                    Composer composerM5689constructorimpl11 = Updater.m5689constructorimpl(composer3);
                    Updater.m5697setimpl(composerM5689constructorimpl11, measurePolicyMaybeCachedBoxMeasurePolicy9, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m5697setimpl(composerM5689constructorimpl11, currentCompositionLocalMap11, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Updater.m5693initimpl(composerM5689constructorimpl11, Integer.valueOf(iHashCode11), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                    Updater.m5695reconcileimpl(composerM5689constructorimpl11, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                    Updater.m5697setimpl(composerM5689constructorimpl11, modifierMaterializeModifier11, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                    BoxScopeInstance boxScopeInstance9 = BoxScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composer3, -1424418612, "C:TimeCardDetailView.kt#4ah4c0");
                    if (TimeCardDetailView$lambda$0(state2).getError() != null) {
                        composer3.startReplaceGroup(-1569968473);
                        ComposerKt.sourceInformation(composer3, "274@13024L55,272@12895L207");
                        PunchHistoryErrorModel punchHistoryErrorModelCreateDefault7 = PunchHistoryErrorModel.INSTANCE.createDefault();
                        ComposerKt.sourceInformationMarkerStart(composer3, -1569964497, str8);
                        zChanged2 = composer3.changed(state2);
                        objRememberedValue13 = composer3.rememberedValue();
                        if (!zChanged2) {
                            final ApplicationDialog applicationDialog119 = applicationDialog4;
                            final CoroutineScope coroutineScope113 = coroutineScope5;
                            Function0 function116 = new Function0() { // from class: com.cccis.cccone.views.home.timeclock.detail.TimeCardDetailViewKt$$ExternalSyntheticLambda12
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return TimeCardDetailViewKt.TimeCardDetailView$lambda$35$0$8$0$0(state2, coroutineScope113, mutableState17, timeCardDetailViewModel, applicationDialog119, mutableState16);
                                }
                            };
                            composer3.updateRememberedValue(function116);
                            objRememberedValue13 = function116;
                        } else {
                            final ApplicationDialog applicationDialog1110 = applicationDialog4;
                            final CoroutineScope coroutineScope114 = coroutineScope5;
                            Function0 function117 = new Function0() { // from class: com.cccis.cccone.views.home.timeclock.detail.TimeCardDetailViewKt$$ExternalSyntheticLambda12
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return TimeCardDetailViewKt.TimeCardDetailView$lambda$35$0$8$0$0(state2, coroutineScope114, mutableState17, timeCardDetailViewModel, applicationDialog1110, mutableState16);
                                }
                            };
                            composer3.updateRememberedValue(function117);
                            objRememberedValue13 = function117;
                        }
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        composerStartRestartGroup = composer3;
                        DetailHistoryViewsKt.PunchHistoryErrorView(punchHistoryErrorModelCreateDefault7, (Function0) objRememberedValue13, null, composerStartRestartGroup, 0, 4);
                        composerStartRestartGroup.endReplaceGroup();
                    } else {
                        composerStartRestartGroup = composer3;
                        if (TimeCardDetailView$lambda$0(state2).getPunchHistoryItems().isEmpty()) {
                            composerStartRestartGroup.startReplaceGroup(-1569960084);
                            ComposerKt.sourceInformation(composerStartRestartGroup, "276@13160L116");
                            DetailHistoryViewsKt.PunchHistoryEmptyView(PunchHistoryEmptyModel.INSTANCE.createDefault(), null, composerStartRestartGroup, 0, 2);
                            composerStartRestartGroup.endReplaceGroup();
                        } else {
                            composerStartRestartGroup.startReplaceGroup(-1569955399);
                            ComposerKt.sourceInformation(composerStartRestartGroup, "279@13305L161");
                            DetailHistoryViewsKt.PunchHistoryView(TimeCardDetailView$lambda$0(state2).getPunchHistoryItems(), onOpenRepairOrders, null, composerStartRestartGroup, i10 & 112, 4);
                            composerStartRestartGroup = composerStartRestartGroup;
                            composerStartRestartGroup.endReplaceGroup();
                        }
                    }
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
                    if (TimeCardDetailView$lambda$7(mutableState16)) {
                        composerStartRestartGroup.startReplaceGroup(2060961200);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "287@13550L30");
                        TimeCardDetailLoadingOverlay(composerStartRestartGroup, 0);
                        composerStartRestartGroup.endReplaceGroup();
                    } else {
                        composerStartRestartGroup.startReplaceGroup(2061013094);
                        composerStartRestartGroup.endReplaceGroup();
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    composerStartRestartGroup.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    str3 = str4;
                } else {
                    function3 = function2;
                }
                timeCardDetailViewKt$TimeCardDetailView$12$1$7$1RememberedValue = new TimeCardDetailViewKt$TimeCardDetailView$12$1$7$1(timeClockPunchActions2);
                composer2.updateRememberedValue(timeCardDetailViewKt$TimeCardDetailView$12$1$7$1RememberedValue);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer3 = composer2;
                str7 = str6;
                TimeClockHomeCardViewKt.TimeClockContentSlot(timeClockContentViewModelBaseTimeCardDetailView$lambda$2, function23, function1, function24, function115, function3, (Function0) ((KFunction) timeCardDetailViewKt$TimeCardDetailView$12$1$7$1RememberedValue), !TimeCardDetailView$lambda$2(stateCollectAsStateWithLifecycle5).getBreakPunchItems().isEmpty(), false, false, composer3, 0, 768);
                List<TimeCardDetailCalendarDateItem> calendarDateItems8 = TimeCardDetailView$lambda$0(state2).getCalendarDateItems();
                ComposerKt.sourceInformationMarkerStart(composer3, 1070454664, str7);
                zChangedInstance12 = composer3.changedInstance(coroutineScope5) | composer3.changedInstance(timeCardDetailViewModel3) | composer3.changedInstance(applicationDialog3);
                Object objRememberedValue119 = composer3.rememberedValue();
                if (zChangedInstance12) {
                    str8 = str7;
                    final MutableState mutableState216 = mutableState12;
                    final ApplicationDialog applicationDialog1111 = applicationDialog3;
                    obj = new Function1() { // from class: com.cccis.cccone.views.home.timeclock.detail.TimeCardDetailViewKt$$ExternalSyntheticLambda11
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj3) {
                            return TimeCardDetailViewKt.TimeCardDetailView$lambda$35$0$7$0(mutableState216, coroutineScope5, mutableState17, timeCardDetailViewModel3, applicationDialog1111, mutableState16, (TimeCardDetailCalendarDateItem) obj3);
                        }
                    };
                    applicationDialog4 = applicationDialog1111;
                    composer3.updateRememberedValue(obj);
                } else {
                    str8 = str7;
                    final MutableState mutableState217 = mutableState12;
                    final ApplicationDialog applicationDialog1112 = applicationDialog3;
                    obj = new Function1() { // from class: com.cccis.cccone.views.home.timeclock.detail.TimeCardDetailViewKt$$ExternalSyntheticLambda11
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj3) {
                            return TimeCardDetailViewKt.TimeCardDetailView$lambda$35$0$7$0(mutableState217, coroutineScope5, mutableState17, timeCardDetailViewModel3, applicationDialog1112, mutableState16, (TimeCardDetailCalendarDateItem) obj3);
                        }
                    };
                    applicationDialog4 = applicationDialog1112;
                    composer3.updateRememberedValue(obj);
                }
                ComposerKt.sourceInformationMarkerEnd(composer3);
                DetailHistoryViewsKt.TimeCardDetailDateTabBarView(calendarDateItems8, (Function1) obj, null, composer3, 0, 4);
                Modifier modifierM2047paddingqDBjuR7 = PaddingKt.m2047paddingqDBjuR0(ColumnScope.weight$default(columnScopeInstance2, SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 1.0f, false, 2, null), Dp.m9424constructorimpl(13.0f), Dp.m9424constructorimpl(20.0f), Dp.m9424constructorimpl(13.0f), Dp.m9424constructorimpl(20.0f));
                ComposerKt.sourceInformationMarkerStart(composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy10 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                ComposerKt.sourceInformationMarkerStart(composer3, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                int iHashCode12 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer3, 0));
                CompositionLocalMap currentCompositionLocalMap12 = composer3.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier12 = ComposedModifierKt.materializeModifier(composer3, modifierM2047paddingqDBjuR7);
                constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                ComposerKt.sourceInformationMarkerStart(composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!(composer3.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composer3.startReusableNode();
                if (composer3.getInserting()) {
                    composer3.createNode(constructor3);
                } else {
                    composer3.useNode();
                }
                Composer composerM5689constructorimpl12 = Updater.m5689constructorimpl(composer3);
                Updater.m5697setimpl(composerM5689constructorimpl12, measurePolicyMaybeCachedBoxMeasurePolicy10, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m5697setimpl(composerM5689constructorimpl12, currentCompositionLocalMap12, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m5693initimpl(composerM5689constructorimpl12, Integer.valueOf(iHashCode12), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m5695reconcileimpl(composerM5689constructorimpl12, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m5697setimpl(composerM5689constructorimpl12, modifierMaterializeModifier12, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance10 = BoxScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composer3, -1424418612, "C:TimeCardDetailView.kt#4ah4c0");
                if (TimeCardDetailView$lambda$0(state2).getError() != null) {
                    composer3.startReplaceGroup(-1569968473);
                    ComposerKt.sourceInformation(composer3, "274@13024L55,272@12895L207");
                    PunchHistoryErrorModel punchHistoryErrorModelCreateDefault8 = PunchHistoryErrorModel.INSTANCE.createDefault();
                    ComposerKt.sourceInformationMarkerStart(composer3, -1569964497, str8);
                    zChanged2 = composer3.changed(state2);
                    objRememberedValue13 = composer3.rememberedValue();
                    if (!zChanged2) {
                        final ApplicationDialog applicationDialog1113 = applicationDialog4;
                        final CoroutineScope coroutineScope115 = coroutineScope5;
                        Function0 function118 = new Function0() { // from class: com.cccis.cccone.views.home.timeclock.detail.TimeCardDetailViewKt$$ExternalSyntheticLambda12
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return TimeCardDetailViewKt.TimeCardDetailView$lambda$35$0$8$0$0(state2, coroutineScope115, mutableState17, timeCardDetailViewModel, applicationDialog1113, mutableState16);
                            }
                        };
                        composer3.updateRememberedValue(function118);
                        objRememberedValue13 = function118;
                    } else {
                        final ApplicationDialog applicationDialog1114 = applicationDialog4;
                        final CoroutineScope coroutineScope116 = coroutineScope5;
                        Function0 function119 = new Function0() { // from class: com.cccis.cccone.views.home.timeclock.detail.TimeCardDetailViewKt$$ExternalSyntheticLambda12
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return TimeCardDetailViewKt.TimeCardDetailView$lambda$35$0$8$0$0(state2, coroutineScope116, mutableState17, timeCardDetailViewModel, applicationDialog1114, mutableState16);
                            }
                        };
                        composer3.updateRememberedValue(function119);
                        objRememberedValue13 = function119;
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    composerStartRestartGroup = composer3;
                    DetailHistoryViewsKt.PunchHistoryErrorView(punchHistoryErrorModelCreateDefault8, (Function0) objRememberedValue13, null, composerStartRestartGroup, 0, 4);
                    composerStartRestartGroup.endReplaceGroup();
                } else {
                    composerStartRestartGroup = composer3;
                    if (TimeCardDetailView$lambda$0(state2).getPunchHistoryItems().isEmpty()) {
                        composerStartRestartGroup.startReplaceGroup(-1569960084);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "276@13160L116");
                        DetailHistoryViewsKt.PunchHistoryEmptyView(PunchHistoryEmptyModel.INSTANCE.createDefault(), null, composerStartRestartGroup, 0, 2);
                        composerStartRestartGroup.endReplaceGroup();
                    } else {
                        composerStartRestartGroup.startReplaceGroup(-1569955399);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "279@13305L161");
                        DetailHistoryViewsKt.PunchHistoryView(TimeCardDetailView$lambda$0(state2).getPunchHistoryItems(), onOpenRepairOrders, null, composerStartRestartGroup, i10 & 112, 4);
                        composerStartRestartGroup = composerStartRestartGroup;
                        composerStartRestartGroup.endReplaceGroup();
                    }
                }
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
                if (TimeCardDetailView$lambda$7(mutableState16)) {
                    composerStartRestartGroup.startReplaceGroup(2060961200);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "287@13550L30");
                    TimeCardDetailLoadingOverlay(composerStartRestartGroup, 0);
                    composerStartRestartGroup.endReplaceGroup();
                } else {
                    composerStartRestartGroup.startReplaceGroup(2061013094);
                    composerStartRestartGroup.endReplaceGroup();
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composerStartRestartGroup.endNode();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                str3 = str4;
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                final LocalDateTime localDateTime9 = localDateTime2;
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.home.timeclock.detail.TimeCardDetailViewKt$$ExternalSyntheticLambda13
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj3, Object obj4) {
                        return TimeCardDetailViewKt.TimeCardDetailView$lambda$36(timeCardDetailViewModel, timeClockHomeCardViewModel, onDismiss, onOpenRepairOrders, localDateTime9, str3, i, i2, (Composer) obj3, ((Integer) obj4).intValue());
                    }
                });
            }
        }
        i3 |= 24576;
        i4 = i2 & 32;
        if (i4 != 0) {
            if ((196608 & i) == 0) {
                str2 = str;
                if (composerStartRestartGroup.changed(str2)) {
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
                composerStartRestartGroup.skipToGroupEnd();
                localDateTime2 = localDateTime;
                str3 = str2;
            } else {
                if (i11 != 0) {
                    localDateTime3 = null;
                } else {
                    localDateTime3 = localDateTime;
                }
                if (i4 != 0) {
                    str2 = null;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-642925994, i3, -1, "com.cccis.cccone.views.home.timeclock.detail.TimeCardDetailView (TimeCardDetailView.kt:100)");
                }
                str4 = str2;
                stateCollectAsStateWithLifecycle = FlowExtKt.collectAsStateWithLifecycle(viewModel.getModel(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, composerStartRestartGroup, 0, 7);
                State stateCollectAsStateWithLifecycle6 = FlowExtKt.collectAsStateWithLifecycle(homeCardViewModel.getContentViewModel(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, composerStartRestartGroup, 0, 7);
                State stateCollectAsStateWithLifecycle7 = FlowExtKt.collectAsStateWithLifecycle(homeCardViewModel.getModel(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, composerStartRestartGroup, 0, 7);
                ProvidableCompositionLocal<ApplicationDialog> localAppDialog3 = LocalAppDialogCompositionKt.getLocalAppDialog();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                Object objConsume3 = composerStartRestartGroup.consume(localAppDialog3);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                applicationDialog = (ApplicationDialog) objConsume3;
                int i14 = (i3 >> 3) & 14;
                timeClockPunchActionsRememberTimeClockPunchActions = TimeClockPunchActionsKt.rememberTimeClockPunchActions(homeCardViewModel, applicationDialog, composerStartRestartGroup, i14);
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
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 623440125, "CC(remember):TimeCardDetailView.kt#9igjgp");
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                i6 = i3;
                if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                mutableState = (MutableState) objRememberedValue2;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 623442200, "CC(remember):TimeCardDetailView.kt#9igjgp");
                objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    MutableState mutableStateMutableStateOf$default3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(mutableStateMutableStateOf$default3);
                    objRememberedValue3 = mutableStateMutableStateOf$default3;
                }
                mutableState2 = (MutableState) objRememberedValue3;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 623444152, "CC(remember):TimeCardDetailView.kt#9igjgp");
                objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                }
                mutableState3 = (MutableState) objRememberedValue4;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 623446242, "CC(remember):TimeCardDetailView.kt#9igjgp");
                objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue5 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(str4, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                }
                mutableState4 = (MutableState) objRememberedValue5;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 623454462, "CC(remember):TimeCardDetailView.kt#9igjgp");
                objRememberedValue6 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue6 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(localDateTime3, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
                }
                mutableState5 = (MutableState) objRememberedValue6;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 623477688, "CC(remember):TimeCardDetailView.kt#9igjgp");
                zChangedInstance = composerStartRestartGroup.changedInstance(homeCardViewModel) | composerStartRestartGroup.changedInstance(viewModel) | composerStartRestartGroup.changedInstance(coroutineScope) | composerStartRestartGroup.changedInstance(applicationDialog);
                Object objRememberedValue1110 = composerStartRestartGroup.rememberedValue();
                if (zChangedInstance) {
                    applicationDialog2 = applicationDialog;
                    mutableState6 = mutableState2;
                    TimeCardDetailViewKt$TimeCardDetailView$1$1 timeCardDetailViewKt$TimeCardDetailView$1$5 = new TimeCardDetailViewKt$TimeCardDetailView$1$1(timeClockHomeCardViewModel, viewModel, mutableState5, coroutineScope, mutableState, applicationDialog2, mutableState6, null);
                    homeCardViewModel = timeClockHomeCardViewModel;
                    mutableState5 = mutableState5;
                    mutableState7 = mutableState;
                    viewModel = viewModel;
                    coroutineScope2 = coroutineScope;
                    timeCardDetailViewKt$TimeCardDetailView$1$1 = timeCardDetailViewKt$TimeCardDetailView$1$5;
                    composerStartRestartGroup.updateRememberedValue(timeCardDetailViewKt$TimeCardDetailView$1$1);
                } else {
                    applicationDialog2 = applicationDialog;
                    mutableState6 = mutableState2;
                    TimeCardDetailViewKt$TimeCardDetailView$1$1 timeCardDetailViewKt$TimeCardDetailView$1$6 = new TimeCardDetailViewKt$TimeCardDetailView$1$1(timeClockHomeCardViewModel, viewModel, mutableState5, coroutineScope, mutableState, applicationDialog2, mutableState6, null);
                    homeCardViewModel = timeClockHomeCardViewModel;
                    mutableState5 = mutableState5;
                    mutableState7 = mutableState;
                    viewModel = viewModel;
                    coroutineScope2 = coroutineScope;
                    timeCardDetailViewKt$TimeCardDetailView$1$1 = timeCardDetailViewKt$TimeCardDetailView$1$6;
                    composerStartRestartGroup.updateRememberedValue(timeCardDetailViewKt$TimeCardDetailView$1$1);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                i7 = i6 & 14;
                mutableState8 = mutableState5;
                EffectsKt.LaunchedEffect(viewModel, homeCardViewModel, (Function2) timeCardDetailViewKt$TimeCardDetailView$1$1, composerStartRestartGroup, i6 & 126);
                Object[] objArr5 = new Object[0];
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 623502287, "CC(remember):TimeCardDetailView.kt#9igjgp");
                objRememberedValue7 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue7 = new Function0() { // from class: com.cccis.cccone.views.home.timeclock.detail.TimeCardDetailViewKt$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return TimeCardDetailViewKt.TimeCardDetailView$lambda$19$0();
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue7);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                mutableState9 = (MutableState) RememberSaveableKt.rememberSaveable(objArr5, (Function0) objRememberedValue7, composerStartRestartGroup, 48);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 623506561, "CC(remember):TimeCardDetailView.kt#9igjgp");
                zChanged = composerStartRestartGroup.changed(mutableState9) | composerStartRestartGroup.changedInstance(localDateTime3);
                Object objRememberedValue1111 = composerStartRestartGroup.rememberedValue();
                if (zChanged) {
                    i8 = i7;
                    TimeCardDetailViewModel timeCardDetailViewModel11 = viewModel;
                    MutableState mutableState112 = mutableState7;
                    CoroutineScope coroutineScope117 = coroutineScope2;
                    LocalDateTime localDateTime10 = localDateTime3;
                    timeClockHomeCardViewModel2 = timeClockHomeCardViewModel;
                    TimeCardDetailViewKt$TimeCardDetailView$2$1 timeCardDetailViewKt$TimeCardDetailView$2$5 = new TimeCardDetailViewKt$TimeCardDetailView$2$1(localDateTime10, mutableState9, coroutineScope117, mutableState112, timeCardDetailViewModel11, applicationDialog2, mutableState6, null);
                    localDateTime4 = localDateTime10;
                    mutableState10 = mutableState112;
                    timeCardDetailViewModel2 = timeCardDetailViewModel11;
                    coroutineScope3 = coroutineScope117;
                    timeCardDetailViewKt$TimeCardDetailView$2$1 = timeCardDetailViewKt$TimeCardDetailView$2$5;
                    composerStartRestartGroup.updateRememberedValue(timeCardDetailViewKt$TimeCardDetailView$2$1);
                } else {
                    i8 = i7;
                    TimeCardDetailViewModel timeCardDetailViewModel12 = viewModel;
                    MutableState mutableState113 = mutableState7;
                    CoroutineScope coroutineScope118 = coroutineScope2;
                    LocalDateTime localDateTime11 = localDateTime3;
                    timeClockHomeCardViewModel2 = timeClockHomeCardViewModel;
                    TimeCardDetailViewKt$TimeCardDetailView$2$1 timeCardDetailViewKt$TimeCardDetailView$2$6 = new TimeCardDetailViewKt$TimeCardDetailView$2$1(localDateTime11, mutableState9, coroutineScope118, mutableState113, timeCardDetailViewModel12, applicationDialog2, mutableState6, null);
                    localDateTime4 = localDateTime11;
                    mutableState10 = mutableState113;
                    timeCardDetailViewModel2 = timeCardDetailViewModel12;
                    coroutineScope3 = coroutineScope118;
                    timeCardDetailViewKt$TimeCardDetailView$2$1 = timeCardDetailViewKt$TimeCardDetailView$2$6;
                    composerStartRestartGroup.updateRememberedValue(timeCardDetailViewKt$TimeCardDetailView$2$1);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                EffectsKt.LaunchedEffect(timeCardDetailViewModel2, localDateTime4, (Function2) timeCardDetailViewKt$TimeCardDetailView$2$1, composerStartRestartGroup, ((i6 >> 9) & 112) | i8);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 623518424, "CC(remember):TimeCardDetailView.kt#9igjgp");
                timeCardDetailViewKt$TimeCardDetailView$3$1RememberedValue = composerStartRestartGroup.rememberedValue();
                if (timeCardDetailViewKt$TimeCardDetailView$3$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                    timeCardDetailViewKt$TimeCardDetailView$3$1RememberedValue = new TimeCardDetailViewKt$TimeCardDetailView$3$1(mutableState8, null);
                    composerStartRestartGroup.updateRememberedValue(timeCardDetailViewKt$TimeCardDetailView$3$1RememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                EffectsKt.LaunchedEffect(timeCardDetailViewModel2, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) timeCardDetailViewKt$TimeCardDetailView$3$1RememberedValue, composerStartRestartGroup, i8);
                Object[] objArr6 = new Object[0];
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 623526095, "CC(remember):TimeCardDetailView.kt#9igjgp");
                objRememberedValue8 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue8 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue8 = new Function0() { // from class: com.cccis.cccone.views.home.timeclock.detail.TimeCardDetailViewKt$$ExternalSyntheticLambda14
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return TimeCardDetailViewKt.TimeCardDetailView$lambda$24$0();
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue8);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                mutableState11 = (MutableState) RememberSaveableKt.rememberSaveable(objArr6, (Function0) objRememberedValue8, composerStartRestartGroup, 48);
                List<IPunchHistoryItem> punchHistoryItems3 = TimeCardDetailView$lambda$0(stateCollectAsStateWithLifecycle).getPunchHistoryItems();
                String strTimeCardDetailView$lambda$15 = TimeCardDetailView$lambda$13(mutableState4);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 623531737, "CC(remember):TimeCardDetailView.kt#9igjgp");
                boolean zChanged5 = composerStartRestartGroup.changed(mutableState11) | composerStartRestartGroup.changed(stateCollectAsStateWithLifecycle);
                localDateTime2 = localDateTime4;
                if ((i6 & 7168) == 2048) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                z3 = z2 | zChanged5;
                timeCardDetailViewKt$TimeCardDetailView$4$1RememberedValue = composerStartRestartGroup.rememberedValue();
                if (z3) {
                    state = stateCollectAsStateWithLifecycle;
                    timeCardDetailViewKt$TimeCardDetailView$4$1RememberedValue = new TimeCardDetailViewKt$TimeCardDetailView$4$1(mutableState11, mutableState4, state, onOpenRepairOrders, null);
                    composerStartRestartGroup.updateRememberedValue(timeCardDetailViewKt$TimeCardDetailView$4$1RememberedValue);
                } else {
                    state = stateCollectAsStateWithLifecycle;
                    timeCardDetailViewKt$TimeCardDetailView$4$1RememberedValue = new TimeCardDetailViewKt$TimeCardDetailView$4$1(mutableState11, mutableState4, state, onOpenRepairOrders, null);
                    composerStartRestartGroup.updateRememberedValue(timeCardDetailViewKt$TimeCardDetailView$4$1RememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                EffectsKt.LaunchedEffect(punchHistoryItems3, strTimeCardDetailView$lambda$15, (Function2) timeCardDetailViewKt$TimeCardDetailView$4$1RememberedValue, composerStartRestartGroup, 0);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 623548497, "CC(remember):TimeCardDetailView.kt#9igjgp");
                zChangedInstance2 = composerStartRestartGroup.changedInstance(timeClockHomeCardViewModel2);
                objRememberedValue9 = composerStartRestartGroup.rememberedValue();
                if (!zChangedInstance2) {
                    objRememberedValue9 = new Function1() { // from class: com.cccis.cccone.views.home.timeclock.detail.TimeCardDetailViewKt$$ExternalSyntheticLambda15
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj3) {
                            return TimeCardDetailViewKt.TimeCardDetailView$lambda$28$0(timeClockHomeCardViewModel2, (LifecycleResumePauseEffectScope) obj3);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue9);
                } else {
                    objRememberedValue9 = new Function1() { // from class: com.cccis.cccone.views.home.timeclock.detail.TimeCardDetailViewKt$$ExternalSyntheticLambda15
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj3) {
                            return TimeCardDetailViewKt.TimeCardDetailView$lambda$28$0(timeClockHomeCardViewModel2, (LifecycleResumePauseEffectScope) obj3);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue9);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                state2 = state;
                LifecycleEffectKt.LifecycleResumeEffect(timeClockHomeCardViewModel2, (LifecycleOwner) null, (Function1<? super LifecycleResumePauseEffectScope, ? extends LifecyclePauseOrDisposeEffectResult>) objRememberedValue9, composerStartRestartGroup, i14, 2);
                value = timeClockPunchActionsRememberTimeClockPunchActions.getSelectPunchTypeViewModel().getValue();
                if (value != null) {
                    str5 = "CC(remember):TimeCardDetailView.kt#9igjgp";
                    timeClockPunchActions = timeClockPunchActionsRememberTimeClockPunchActions;
                    i9 = 1;
                    composerStartRestartGroup.startReplaceGroup(-2143730804);
                    composerStartRestartGroup.endReplaceGroup();
                } else {
                    composerStartRestartGroup.startReplaceGroup(-2144476540);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "198@9831L45,201@9997L10,202@10048L36,205@10233L312,197@9785L760");
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 623561059, "CC(remember):TimeCardDetailView.kt#9igjgp");
                    zChangedInstance14 = composerStartRestartGroup.changedInstance(timeClockPunchActionsRememberTimeClockPunchActions);
                    objRememberedValue15 = composerStartRestartGroup.rememberedValue();
                    if (!zChangedInstance14) {
                        objRememberedValue15 = new Function0() { // from class: com.cccis.cccone.views.home.timeclock.detail.TimeCardDetailViewKt$$ExternalSyntheticLambda16
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return TimeCardDetailViewKt.TimeCardDetailView$lambda$29$0(timeClockPunchActionsRememberTimeClockPunchActions);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue15);
                    } else {
                        objRememberedValue15 = new Function0() { // from class: com.cccis.cccone.views.home.timeclock.detail.TimeCardDetailViewKt$$ExternalSyntheticLambda16
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return TimeCardDetailViewKt.TimeCardDetailView$lambda$29$0(timeClockPunchActionsRememberTimeClockPunchActions);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue15);
                    }
                    Function0 function120 = (Function0) objRememberedValue15;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    Modifier modifierWindowInsetsPadding3 = WindowInsetsPaddingKt.windowInsetsPadding(SizeKt.fillMaxHeight(Modifier.INSTANCE, 0.9f), WindowInsets_androidKt.getStatusBars(WindowInsets.INSTANCE, composerStartRestartGroup, 6));
                    String strStringResource3 = StringResources_androidKt.stringResource(R.string.sheet_close, composerStartRestartGroup, 0);
                    ComposableLambda composableLambdaRememberComposableLambda3 = ComposableLambdaKt.rememberComposableLambda(76053841, true, new Function3() { // from class: com.cccis.cccone.views.home.timeclock.detail.TimeCardDetailViewKt$$ExternalSyntheticLambda17
                        @Override // kotlin.jvm.functions.Function3
                        public final Object invoke(Object obj3, Object obj4, Object obj5) {
                            return TimeCardDetailViewKt.TimeCardDetailView$lambda$30(value, timeClockPunchActionsRememberTimeClockPunchActions, (ColumnScope) obj3, (Composer) obj4, ((Integer) obj5).intValue());
                        }
                    }, composerStartRestartGroup, 54);
                    str5 = "CC(remember):TimeCardDetailView.kt#9igjgp";
                    timeClockPunchActions = timeClockPunchActionsRememberTimeClockPunchActions;
                    i9 = 1;
                    CCCModalSheetKt.m10778CCCModalSheetvBC9BWo(function120, modifierWindowInsetsPadding3, null, null, 0L, 0L, strStringResource3, null, null, false, false, false, null, composableLambdaRememberComposableLambda3, composerStartRestartGroup, 0, 3078, 7100);
                    composerStartRestartGroup.endReplaceGroup();
                }
                value2 = timeClockPunchActions.getConfirmationModel().getValue();
                if (value2 == null) {
                    composerStartRestartGroup.startReplaceGroup(-2143686629);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "*214@10712L38,212@10625L136");
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1723816914, str5);
                    zChangedInstance3 = composerStartRestartGroup.changedInstance(timeClockPunchActions);
                    objRememberedValue10 = composerStartRestartGroup.rememberedValue();
                    if (!zChangedInstance3) {
                        objRememberedValue10 = new Function0() { // from class: com.cccis.cccone.views.home.timeclock.detail.TimeCardDetailViewKt$$ExternalSyntheticLambda18
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return TimeCardDetailViewKt.TimeCardDetailView$lambda$31$0$0(timeClockPunchActions);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue10);
                    } else {
                        objRememberedValue10 = new Function0() { // from class: com.cccis.cccone.views.home.timeclock.detail.TimeCardDetailViewKt$$ExternalSyntheticLambda18
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return TimeCardDetailViewKt.TimeCardDetailView$lambda$31$0$0(timeClockPunchActions);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue10);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    PunchInConfirmationViewKt.PunchInConfirmationDialog(value2, (Function0) objRememberedValue10, composerStartRestartGroup, 0);
                    Unit unit9 = Unit.INSTANCE;
                    composerStartRestartGroup.endReplaceGroup();
                    Unit unit10 = Unit.INSTANCE;
                } else {
                    composerStartRestartGroup.startReplaceGroup(-2143686630);
                    composerStartRestartGroup.endReplaceGroup();
                }
                value3 = timeClockPunchActions.getPunchValidationError().getValue();
                if (value3 == null) {
                    composerStartRestartGroup.startReplaceGroup(-2143467862);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "*221@10930L41,222@10995L23,219@10837L192");
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -2142793383, str5);
                    zChangedInstance4 = composerStartRestartGroup.changedInstance(timeClockPunchActions);
                    objRememberedValue11 = composerStartRestartGroup.rememberedValue();
                    if (!zChangedInstance4) {
                        objRememberedValue11 = new Function0() { // from class: com.cccis.cccone.views.home.timeclock.detail.TimeCardDetailViewKt$$ExternalSyntheticLambda19
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return TimeCardDetailViewKt.TimeCardDetailView$lambda$32$0$0(timeClockPunchActions);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue11);
                    } else {
                        objRememberedValue11 = new Function0() { // from class: com.cccis.cccone.views.home.timeclock.detail.TimeCardDetailViewKt$$ExternalSyntheticLambda19
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return TimeCardDetailViewKt.TimeCardDetailView$lambda$32$0$0(timeClockPunchActions);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue11);
                    }
                    Function0 function25 = (Function0) objRememberedValue11;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -2142791321, str5);
                    zChangedInstance5 = composerStartRestartGroup.changedInstance(timeClockPunchActions);
                    timeCardDetailViewKt$TimeCardDetailView$9$2$1RememberedValue = composerStartRestartGroup.rememberedValue();
                    if (!zChangedInstance5) {
                        timeCardDetailViewKt$TimeCardDetailView$9$2$1RememberedValue = new TimeCardDetailViewKt$TimeCardDetailView$9$2$1(timeClockPunchActions);
                        composerStartRestartGroup.updateRememberedValue(timeCardDetailViewKt$TimeCardDetailView$9$2$1RememberedValue);
                    } else {
                        timeCardDetailViewKt$TimeCardDetailView$9$2$1RememberedValue = new TimeCardDetailViewKt$TimeCardDetailView$9$2$1(timeClockPunchActions);
                        composerStartRestartGroup.updateRememberedValue(timeCardDetailViewKt$TimeCardDetailView$9$2$1RememberedValue);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    Function0 function26 = (Function0) ((KFunction) timeCardDetailViewKt$TimeCardDetailView$9$2$1RememberedValue);
                    str6 = str5;
                    coroutineScope4 = coroutineScope3;
                    TimeClockPunchValidationErrorViewKt.TimeClockPunchValidationErrorDialog(value3, function25, function26, composerStartRestartGroup, 0, 0);
                    composer2 = composerStartRestartGroup;
                    Unit unit11 = Unit.INSTANCE;
                    composer2.endReplaceGroup();
                    Unit unit12 = Unit.INSTANCE;
                } else {
                    composerStartRestartGroup.startReplaceGroup(-2143467863);
                    composerStartRestartGroup.endReplaceGroup();
                    str6 = str5;
                    composer2 = composerStartRestartGroup;
                    coroutineScope4 = coroutineScope3;
                }
                if (TimeCardDetailView$lambda$10(mutableState3)) {
                    composer2.startReplaceGroup(-2143211957);
                    ComposerKt.sourceInformation(composer2, "229@11184L26,230@11241L220,227@11071L401");
                    selectedDateItem = TimeCardDetailView$lambda$0(state2).getSelectedDateItem();
                    if (selectedDateItem != null) {
                        date = selectedDateItem.getDate();
                    } else {
                        date = null;
                    }
                    ComposerKt.sourceInformationMarkerStart(composer2, 623604336, str6);
                    objRememberedValue14 = composer2.rememberedValue();
                    if (objRememberedValue14 == Composer.INSTANCE.getEmpty()) {
                        mutableState18 = mutableState3;
                        objRememberedValue14 = new Function0() { // from class: com.cccis.cccone.views.home.timeclock.detail.TimeCardDetailViewKt$$ExternalSyntheticLambda1
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return TimeCardDetailViewKt.TimeCardDetailView$lambda$33$0(mutableState18);
                            }
                        };
                        composer2.updateRememberedValue(objRememberedValue14);
                    } else {
                        mutableState18 = mutableState3;
                    }
                    Function0 function27 = (Function0) objRememberedValue14;
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerStart(composer2, 623606354, str6);
                    zChangedInstance13 = composer2.changedInstance(coroutineScope4) | composer2.changedInstance(timeCardDetailViewModel2) | composer2.changedInstance(applicationDialog2);
                    Object objRememberedValue1112 = composer2.rememberedValue();
                    if (zChangedInstance13) {
                        final CoroutineScope coroutineScope119 = coroutineScope4;
                        final TimeCardDetailViewModel timeCardDetailViewModel13 = timeCardDetailViewModel2;
                        timeClockPunchActions2 = timeClockPunchActions;
                        applicationDialog3 = applicationDialog2;
                        mutableState14 = mutableState6;
                        mutableState15 = mutableState18;
                        final MutableState mutableState218 = mutableState10;
                        obj2 = new Function1() { // from class: com.cccis.cccone.views.home.timeclock.detail.TimeCardDetailViewKt$$ExternalSyntheticLambda2
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj3) {
                                return TimeCardDetailViewKt.TimeCardDetailView$lambda$34$0(mutableState15, mutableState8, coroutineScope119, mutableState218, timeCardDetailViewModel13, applicationDialog3, mutableState14, (LocalDateTime) obj3);
                            }
                        };
                        mutableState12 = mutableState8;
                        coroutineScope5 = coroutineScope119;
                        mutableState13 = mutableState218;
                        timeCardDetailViewModel3 = timeCardDetailViewModel13;
                        composer2.updateRememberedValue(obj2);
                    } else {
                        final CoroutineScope coroutineScope1110 = coroutineScope4;
                        final TimeCardDetailViewModel timeCardDetailViewModel14 = timeCardDetailViewModel2;
                        timeClockPunchActions2 = timeClockPunchActions;
                        applicationDialog3 = applicationDialog2;
                        mutableState14 = mutableState6;
                        mutableState15 = mutableState18;
                        final MutableState mutableState219 = mutableState10;
                        obj2 = new Function1() { // from class: com.cccis.cccone.views.home.timeclock.detail.TimeCardDetailViewKt$$ExternalSyntheticLambda2
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj3) {
                                return TimeCardDetailViewKt.TimeCardDetailView$lambda$34$0(mutableState15, mutableState8, coroutineScope1110, mutableState219, timeCardDetailViewModel14, applicationDialog3, mutableState14, (LocalDateTime) obj3);
                            }
                        };
                        mutableState12 = mutableState8;
                        coroutineScope5 = coroutineScope1110;
                        mutableState13 = mutableState219;
                        timeCardDetailViewModel3 = timeCardDetailViewModel14;
                        composer2.updateRememberedValue(obj2);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    TimeCardDatePickerKt.TimeCardDetailDatePickerDialog(date, function27, (Function1) obj2, composer2, 48);
                    composer2.endReplaceGroup();
                } else {
                    timeCardDetailViewModel3 = timeCardDetailViewModel2;
                    mutableState12 = mutableState8;
                    coroutineScope5 = coroutineScope4;
                    applicationDialog3 = applicationDialog2;
                    mutableState13 = mutableState10;
                    mutableState14 = mutableState6;
                    timeClockPunchActions2 = timeClockPunchActions;
                    i9 = i9;
                    mutableState15 = mutableState3;
                    composer2.startReplaceGroup(-2142811220);
                    composer2.endReplaceGroup();
                }
                Modifier modifierM1455backgroundbw27NRU$default3 = BackgroundKt.m1455backgroundbw27NRU$default(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, i9, null), Color.INSTANCE.m6624getWhite0d7_KjU(), null, 2, null);
                mutableState16 = mutableState14;
                ComposerKt.sourceInformationMarkerStart(composer2, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy11 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                int iHashCode13 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
                CompositionLocalMap currentCompositionLocalMap13 = composer2.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier13 = ComposedModifierKt.materializeModifier(composer2, modifierM1455backgroundbw27NRU$default3);
                constructor = ComposeUiNode.INSTANCE.getConstructor();
                ComposerKt.sourceInformationMarkerStart(composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!(composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composer2.startReusableNode();
                if (composer2.getInserting()) {
                    composer2.createNode(constructor);
                } else {
                    composer2.useNode();
                }
                Composer composerM5689constructorimpl13 = Updater.m5689constructorimpl(composer2);
                Updater.m5697setimpl(composerM5689constructorimpl13, measurePolicyMaybeCachedBoxMeasurePolicy11, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m5697setimpl(composerM5689constructorimpl13, currentCompositionLocalMap13, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m5693initimpl(composerM5689constructorimpl13, Integer.valueOf(iHashCode13), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m5695reconcileimpl(composerM5689constructorimpl13, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m5697setimpl(composerM5689constructorimpl13, modifierMaterializeModifier13, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composer2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance11 = BoxScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composer2, 2059098783, "C243@11598L1910:TimeCardDetailView.kt#4ah4c0");
                Modifier modifierFillMaxSize$default3 = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
                ComposerKt.sourceInformationMarkerStart(composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                MeasurePolicy measurePolicyColumnMeasurePolicy3 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer2, 0);
                ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                int iHashCode14 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
                CompositionLocalMap currentCompositionLocalMap14 = composer2.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier14 = ComposedModifierKt.materializeModifier(composer2, modifierFillMaxSize$default3);
                constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                mutableState17 = mutableState13;
                ComposerKt.sourceInformationMarkerStart(composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!(composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composer2.startReusableNode();
                if (composer2.getInserting()) {
                    composer2.createNode(constructor2);
                } else {
                    composer2.useNode();
                }
                Composer composerM5689constructorimpl14 = Updater.m5689constructorimpl(composer2);
                Updater.m5697setimpl(composerM5689constructorimpl14, measurePolicyColumnMeasurePolicy3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m5697setimpl(composerM5689constructorimpl14, currentCompositionLocalMap14, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m5693initimpl(composerM5689constructorimpl14, Integer.valueOf(iHashCode14), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m5695reconcileimpl(composerM5689constructorimpl14, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m5697setimpl(composerM5689constructorimpl14, modifierMaterializeModifier14, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composer2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance3 = ColumnScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composer2, -1176308483, "C246@11741L25,244@11654L127,250@11897L18,251@11946L19,252@11993L16,253@12038L17,254@12088L21,255@12139L18,248@11794L456,260@12375L214,258@12263L341,265@12617L881:TimeCardDetailView.kt#4ah4c0");
                ComposerKt.sourceInformationMarkerStart(composer2, 1070434187, str6);
                objRememberedValue12 = composer2.rememberedValue();
                if (objRememberedValue12 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue12 = new Function0() { // from class: com.cccis.cccone.views.home.timeclock.detail.TimeCardDetailViewKt$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return TimeCardDetailViewKt.TimeCardDetailView$lambda$35$0$0$0(mutableState15);
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue12);
                }
                ComposerKt.sourceInformationMarkerEnd(composer2);
                i10 = i6 >> 6;
                TimeCardDetailHeader(onDismiss, (Function0) objRememberedValue12, composer2, (i10 & 14) | 48);
                TimeClockContentViewModelBase timeClockContentViewModelBaseTimeCardDetailView$lambda$3 = TimeCardDetailView$lambda$1(stateCollectAsStateWithLifecycle6);
                ComposerKt.sourceInformationMarkerStart(composer2, 1070439172, str6);
                zChangedInstance6 = composer2.changedInstance(timeClockPunchActions2);
                timeCardDetailViewKt$TimeCardDetailView$12$1$2$1RememberedValue = composer2.rememberedValue();
                if (!zChangedInstance6) {
                    timeCardDetailViewKt$TimeCardDetailView$12$1$2$1RememberedValue = new TimeCardDetailViewKt$TimeCardDetailView$12$1$2$1(timeClockPunchActions2);
                    composer2.updateRememberedValue(timeCardDetailViewKt$TimeCardDetailView$12$1$2$1RememberedValue);
                } else {
                    timeCardDetailViewKt$TimeCardDetailView$12$1$2$1RememberedValue = new TimeCardDetailViewKt$TimeCardDetailView$12$1$2$1(timeClockPunchActions2);
                    composer2.updateRememberedValue(timeCardDetailViewKt$TimeCardDetailView$12$1$2$1RememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composer2);
                Function0 function28 = (Function0) ((KFunction) timeCardDetailViewKt$TimeCardDetailView$12$1$2$1RememberedValue);
                ComposerKt.sourceInformationMarkerStart(composer2, 1070440741, str6);
                zChangedInstance7 = composer2.changedInstance(timeClockPunchActions2);
                timeCardDetailViewKt$TimeCardDetailView$12$1$3$1RememberedValue = composer2.rememberedValue();
                if (!zChangedInstance7) {
                    timeCardDetailViewKt$TimeCardDetailView$12$1$3$1RememberedValue = new TimeCardDetailViewKt$TimeCardDetailView$12$1$3$1(timeClockPunchActions2);
                    composer2.updateRememberedValue(timeCardDetailViewKt$TimeCardDetailView$12$1$3$1RememberedValue);
                } else {
                    timeCardDetailViewKt$TimeCardDetailView$12$1$3$1RememberedValue = new TimeCardDetailViewKt$TimeCardDetailView$12$1$3$1(timeClockPunchActions2);
                    composer2.updateRememberedValue(timeCardDetailViewKt$TimeCardDetailView$12$1$3$1RememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composer2);
                function0 = (Function0) ((KFunction) timeCardDetailViewKt$TimeCardDetailView$12$1$3$1RememberedValue);
                ComposerKt.sourceInformationMarkerStart(composer2, 1070442242, str6);
                zChangedInstance8 = composer2.changedInstance(timeClockPunchActions2);
                timeCardDetailViewKt$TimeCardDetailView$12$1$4$1RememberedValue = composer2.rememberedValue();
                if (!zChangedInstance8) {
                    timeCardDetailViewKt$TimeCardDetailView$12$1$4$1RememberedValue = new TimeCardDetailViewKt$TimeCardDetailView$12$1$4$1(timeClockPunchActions2);
                    composer2.updateRememberedValue(timeCardDetailViewKt$TimeCardDetailView$12$1$4$1RememberedValue);
                } else {
                    timeCardDetailViewKt$TimeCardDetailView$12$1$4$1RememberedValue = new TimeCardDetailViewKt$TimeCardDetailView$12$1$4$1(timeClockPunchActions2);
                    composer2.updateRememberedValue(timeCardDetailViewKt$TimeCardDetailView$12$1$4$1RememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composer2);
                Function0 function29 = (Function0) ((KFunction) timeCardDetailViewKt$TimeCardDetailView$12$1$4$1RememberedValue);
                ComposerKt.sourceInformationMarkerStart(composer2, 1070443683, str6);
                zChangedInstance9 = composer2.changedInstance(timeClockPunchActions2);
                timeCardDetailViewKt$TimeCardDetailView$12$1$5$1RememberedValue = composer2.rememberedValue();
                if (zChangedInstance9) {
                    function1 = function0;
                    if (timeCardDetailViewKt$TimeCardDetailView$12$1$5$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    Function0 function1110 = (Function0) ((KFunction) timeCardDetailViewKt$TimeCardDetailView$12$1$5$1RememberedValue);
                    ComposerKt.sourceInformationMarkerStart(composer2, 1070445287, str6);
                    zChangedInstance10 = composer2.changedInstance(timeClockPunchActions2);
                    timeCardDetailViewKt$TimeCardDetailView$12$1$6$1RememberedValue = composer2.rememberedValue();
                    if (!zChangedInstance10) {
                        timeCardDetailViewKt$TimeCardDetailView$12$1$6$1RememberedValue = new TimeCardDetailViewKt$TimeCardDetailView$12$1$6$1(timeClockPunchActions2);
                        composer2.updateRememberedValue(timeCardDetailViewKt$TimeCardDetailView$12$1$6$1RememberedValue);
                    } else {
                        timeCardDetailViewKt$TimeCardDetailView$12$1$6$1RememberedValue = new TimeCardDetailViewKt$TimeCardDetailView$12$1$6$1(timeClockPunchActions2);
                        composer2.updateRememberedValue(timeCardDetailViewKt$TimeCardDetailView$12$1$6$1RememberedValue);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    function2 = (Function0) ((KFunction) timeCardDetailViewKt$TimeCardDetailView$12$1$6$1RememberedValue);
                    ComposerKt.sourceInformationMarkerStart(composer2, 1070446916, str6);
                    zChangedInstance11 = composer2.changedInstance(timeClockPunchActions2);
                    timeCardDetailViewKt$TimeCardDetailView$12$1$7$1RememberedValue = composer2.rememberedValue();
                    if (zChangedInstance11) {
                        function3 = function2;
                        if (timeCardDetailViewKt$TimeCardDetailView$12$1$7$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                        }
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        composer3 = composer2;
                        str7 = str6;
                        TimeClockHomeCardViewKt.TimeClockContentSlot(timeClockContentViewModelBaseTimeCardDetailView$lambda$3, function28, function1, function29, function1110, function3, (Function0) ((KFunction) timeCardDetailViewKt$TimeCardDetailView$12$1$7$1RememberedValue), !TimeCardDetailView$lambda$2(stateCollectAsStateWithLifecycle7).getBreakPunchItems().isEmpty(), false, false, composer3, 0, 768);
                        List<TimeCardDetailCalendarDateItem> calendarDateItems9 = TimeCardDetailView$lambda$0(state2).getCalendarDateItems();
                        ComposerKt.sourceInformationMarkerStart(composer3, 1070454664, str7);
                        zChangedInstance12 = composer3.changedInstance(coroutineScope5) | composer3.changedInstance(timeCardDetailViewModel3) | composer3.changedInstance(applicationDialog3);
                        Object objRememberedValue1113 = composer3.rememberedValue();
                        if (zChangedInstance12) {
                            str8 = str7;
                            final MutableState mutableState2110 = mutableState12;
                            final ApplicationDialog applicationDialog1115 = applicationDialog3;
                            obj = new Function1() { // from class: com.cccis.cccone.views.home.timeclock.detail.TimeCardDetailViewKt$$ExternalSyntheticLambda11
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj3) {
                                    return TimeCardDetailViewKt.TimeCardDetailView$lambda$35$0$7$0(mutableState2110, coroutineScope5, mutableState17, timeCardDetailViewModel3, applicationDialog1115, mutableState16, (TimeCardDetailCalendarDateItem) obj3);
                                }
                            };
                            applicationDialog4 = applicationDialog1115;
                            composer3.updateRememberedValue(obj);
                        } else {
                            str8 = str7;
                            final MutableState mutableState2111 = mutableState12;
                            final ApplicationDialog applicationDialog1116 = applicationDialog3;
                            obj = new Function1() { // from class: com.cccis.cccone.views.home.timeclock.detail.TimeCardDetailViewKt$$ExternalSyntheticLambda11
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj3) {
                                    return TimeCardDetailViewKt.TimeCardDetailView$lambda$35$0$7$0(mutableState2111, coroutineScope5, mutableState17, timeCardDetailViewModel3, applicationDialog1116, mutableState16, (TimeCardDetailCalendarDateItem) obj3);
                                }
                            };
                            applicationDialog4 = applicationDialog1116;
                            composer3.updateRememberedValue(obj);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        DetailHistoryViewsKt.TimeCardDetailDateTabBarView(calendarDateItems9, (Function1) obj, null, composer3, 0, 4);
                        Modifier modifierM2047paddingqDBjuR8 = PaddingKt.m2047paddingqDBjuR0(ColumnScope.weight$default(columnScopeInstance3, SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 1.0f, false, 2, null), Dp.m9424constructorimpl(13.0f), Dp.m9424constructorimpl(20.0f), Dp.m9424constructorimpl(13.0f), Dp.m9424constructorimpl(20.0f));
                        ComposerKt.sourceInformationMarkerStart(composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                        MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy12 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                        ComposerKt.sourceInformationMarkerStart(composer3, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                        int iHashCode15 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer3, 0));
                        CompositionLocalMap currentCompositionLocalMap15 = composer3.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier15 = ComposedModifierKt.materializeModifier(composer3, modifierM2047paddingqDBjuR8);
                        constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                        ComposerKt.sourceInformationMarkerStart(composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                        if (!(composer3.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        composer3.startReusableNode();
                        if (composer3.getInserting()) {
                            composer3.createNode(constructor3);
                        } else {
                            composer3.useNode();
                        }
                        Composer composerM5689constructorimpl15 = Updater.m5689constructorimpl(composer3);
                        Updater.m5697setimpl(composerM5689constructorimpl15, measurePolicyMaybeCachedBoxMeasurePolicy12, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m5697setimpl(composerM5689constructorimpl15, currentCompositionLocalMap15, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Updater.m5693initimpl(composerM5689constructorimpl15, Integer.valueOf(iHashCode15), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                        Updater.m5695reconcileimpl(composerM5689constructorimpl15, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                        Updater.m5697setimpl(composerM5689constructorimpl15, modifierMaterializeModifier15, ComposeUiNode.INSTANCE.getSetModifier());
                        ComposerKt.sourceInformationMarkerStart(composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                        BoxScopeInstance boxScopeInstance12 = BoxScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart(composer3, -1424418612, "C:TimeCardDetailView.kt#4ah4c0");
                        if (TimeCardDetailView$lambda$0(state2).getError() != null) {
                            composer3.startReplaceGroup(-1569968473);
                            ComposerKt.sourceInformation(composer3, "274@13024L55,272@12895L207");
                            PunchHistoryErrorModel punchHistoryErrorModelCreateDefault9 = PunchHistoryErrorModel.INSTANCE.createDefault();
                            ComposerKt.sourceInformationMarkerStart(composer3, -1569964497, str8);
                            zChanged2 = composer3.changed(state2);
                            objRememberedValue13 = composer3.rememberedValue();
                            if (!zChanged2) {
                                final ApplicationDialog applicationDialog1117 = applicationDialog4;
                                final CoroutineScope coroutineScope1111 = coroutineScope5;
                                Function0 function1111 = new Function0() { // from class: com.cccis.cccone.views.home.timeclock.detail.TimeCardDetailViewKt$$ExternalSyntheticLambda12
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return TimeCardDetailViewKt.TimeCardDetailView$lambda$35$0$8$0$0(state2, coroutineScope1111, mutableState17, timeCardDetailViewModel, applicationDialog1117, mutableState16);
                                    }
                                };
                                composer3.updateRememberedValue(function1111);
                                objRememberedValue13 = function1111;
                            } else {
                                final ApplicationDialog applicationDialog1118 = applicationDialog4;
                                final CoroutineScope coroutineScope1112 = coroutineScope5;
                                Function0 function1112 = new Function0() { // from class: com.cccis.cccone.views.home.timeclock.detail.TimeCardDetailViewKt$$ExternalSyntheticLambda12
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return TimeCardDetailViewKt.TimeCardDetailView$lambda$35$0$8$0$0(state2, coroutineScope1112, mutableState17, timeCardDetailViewModel, applicationDialog1118, mutableState16);
                                    }
                                };
                                composer3.updateRememberedValue(function1112);
                                objRememberedValue13 = function1112;
                            }
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            composerStartRestartGroup = composer3;
                            DetailHistoryViewsKt.PunchHistoryErrorView(punchHistoryErrorModelCreateDefault9, (Function0) objRememberedValue13, null, composerStartRestartGroup, 0, 4);
                            composerStartRestartGroup.endReplaceGroup();
                        } else {
                            composerStartRestartGroup = composer3;
                            if (TimeCardDetailView$lambda$0(state2).getPunchHistoryItems().isEmpty()) {
                                composerStartRestartGroup.startReplaceGroup(-1569960084);
                                ComposerKt.sourceInformation(composerStartRestartGroup, "276@13160L116");
                                DetailHistoryViewsKt.PunchHistoryEmptyView(PunchHistoryEmptyModel.INSTANCE.createDefault(), null, composerStartRestartGroup, 0, 2);
                                composerStartRestartGroup.endReplaceGroup();
                            } else {
                                composerStartRestartGroup.startReplaceGroup(-1569955399);
                                ComposerKt.sourceInformation(composerStartRestartGroup, "279@13305L161");
                                DetailHistoryViewsKt.PunchHistoryView(TimeCardDetailView$lambda$0(state2).getPunchHistoryItems(), onOpenRepairOrders, null, composerStartRestartGroup, i10 & 112, 4);
                                composerStartRestartGroup = composerStartRestartGroup;
                                composerStartRestartGroup.endReplaceGroup();
                            }
                        }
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
                        if (TimeCardDetailView$lambda$7(mutableState16)) {
                            composerStartRestartGroup.startReplaceGroup(2060961200);
                            ComposerKt.sourceInformation(composerStartRestartGroup, "287@13550L30");
                            TimeCardDetailLoadingOverlay(composerStartRestartGroup, 0);
                            composerStartRestartGroup.endReplaceGroup();
                        } else {
                            composerStartRestartGroup.startReplaceGroup(2061013094);
                            composerStartRestartGroup.endReplaceGroup();
                        }
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        composerStartRestartGroup.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        str3 = str4;
                    } else {
                        function3 = function2;
                    }
                    timeCardDetailViewKt$TimeCardDetailView$12$1$7$1RememberedValue = new TimeCardDetailViewKt$TimeCardDetailView$12$1$7$1(timeClockPunchActions2);
                    composer2.updateRememberedValue(timeCardDetailViewKt$TimeCardDetailView$12$1$7$1RememberedValue);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    composer3 = composer2;
                    str7 = str6;
                    TimeClockHomeCardViewKt.TimeClockContentSlot(timeClockContentViewModelBaseTimeCardDetailView$lambda$3, function28, function1, function29, function1110, function3, (Function0) ((KFunction) timeCardDetailViewKt$TimeCardDetailView$12$1$7$1RememberedValue), !TimeCardDetailView$lambda$2(stateCollectAsStateWithLifecycle7).getBreakPunchItems().isEmpty(), false, false, composer3, 0, 768);
                    List<TimeCardDetailCalendarDateItem> calendarDateItems10 = TimeCardDetailView$lambda$0(state2).getCalendarDateItems();
                    ComposerKt.sourceInformationMarkerStart(composer3, 1070454664, str7);
                    zChangedInstance12 = composer3.changedInstance(coroutineScope5) | composer3.changedInstance(timeCardDetailViewModel3) | composer3.changedInstance(applicationDialog3);
                    Object objRememberedValue1114 = composer3.rememberedValue();
                    if (zChangedInstance12) {
                        str8 = str7;
                        final MutableState mutableState2112 = mutableState12;
                        final ApplicationDialog applicationDialog1119 = applicationDialog3;
                        obj = new Function1() { // from class: com.cccis.cccone.views.home.timeclock.detail.TimeCardDetailViewKt$$ExternalSyntheticLambda11
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj3) {
                                return TimeCardDetailViewKt.TimeCardDetailView$lambda$35$0$7$0(mutableState2112, coroutineScope5, mutableState17, timeCardDetailViewModel3, applicationDialog1119, mutableState16, (TimeCardDetailCalendarDateItem) obj3);
                            }
                        };
                        applicationDialog4 = applicationDialog1119;
                        composer3.updateRememberedValue(obj);
                    } else {
                        str8 = str7;
                        final MutableState mutableState2113 = mutableState12;
                        final ApplicationDialog applicationDialog11110 = applicationDialog3;
                        obj = new Function1() { // from class: com.cccis.cccone.views.home.timeclock.detail.TimeCardDetailViewKt$$ExternalSyntheticLambda11
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj3) {
                                return TimeCardDetailViewKt.TimeCardDetailView$lambda$35$0$7$0(mutableState2113, coroutineScope5, mutableState17, timeCardDetailViewModel3, applicationDialog11110, mutableState16, (TimeCardDetailCalendarDateItem) obj3);
                            }
                        };
                        applicationDialog4 = applicationDialog11110;
                        composer3.updateRememberedValue(obj);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    DetailHistoryViewsKt.TimeCardDetailDateTabBarView(calendarDateItems10, (Function1) obj, null, composer3, 0, 4);
                    Modifier modifierM2047paddingqDBjuR9 = PaddingKt.m2047paddingqDBjuR0(ColumnScope.weight$default(columnScopeInstance3, SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 1.0f, false, 2, null), Dp.m9424constructorimpl(13.0f), Dp.m9424constructorimpl(20.0f), Dp.m9424constructorimpl(13.0f), Dp.m9424constructorimpl(20.0f));
                    ComposerKt.sourceInformationMarkerStart(composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy13 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                    ComposerKt.sourceInformationMarkerStart(composer3, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                    int iHashCode16 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer3, 0));
                    CompositionLocalMap currentCompositionLocalMap16 = composer3.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier16 = ComposedModifierKt.materializeModifier(composer3, modifierM2047paddingqDBjuR9);
                    constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                    ComposerKt.sourceInformationMarkerStart(composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!(composer3.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composer3.startReusableNode();
                    if (composer3.getInserting()) {
                        composer3.createNode(constructor3);
                    } else {
                        composer3.useNode();
                    }
                    Composer composerM5689constructorimpl16 = Updater.m5689constructorimpl(composer3);
                    Updater.m5697setimpl(composerM5689constructorimpl16, measurePolicyMaybeCachedBoxMeasurePolicy13, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m5697setimpl(composerM5689constructorimpl16, currentCompositionLocalMap16, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Updater.m5693initimpl(composerM5689constructorimpl16, Integer.valueOf(iHashCode16), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                    Updater.m5695reconcileimpl(composerM5689constructorimpl16, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                    Updater.m5697setimpl(composerM5689constructorimpl16, modifierMaterializeModifier16, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                    BoxScopeInstance boxScopeInstance13 = BoxScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composer3, -1424418612, "C:TimeCardDetailView.kt#4ah4c0");
                    if (TimeCardDetailView$lambda$0(state2).getError() != null) {
                        composer3.startReplaceGroup(-1569968473);
                        ComposerKt.sourceInformation(composer3, "274@13024L55,272@12895L207");
                        PunchHistoryErrorModel punchHistoryErrorModelCreateDefault10 = PunchHistoryErrorModel.INSTANCE.createDefault();
                        ComposerKt.sourceInformationMarkerStart(composer3, -1569964497, str8);
                        zChanged2 = composer3.changed(state2);
                        objRememberedValue13 = composer3.rememberedValue();
                        if (!zChanged2) {
                            final ApplicationDialog applicationDialog11111 = applicationDialog4;
                            final CoroutineScope coroutineScope1113 = coroutineScope5;
                            Function0 function1113 = new Function0() { // from class: com.cccis.cccone.views.home.timeclock.detail.TimeCardDetailViewKt$$ExternalSyntheticLambda12
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return TimeCardDetailViewKt.TimeCardDetailView$lambda$35$0$8$0$0(state2, coroutineScope1113, mutableState17, timeCardDetailViewModel, applicationDialog11111, mutableState16);
                                }
                            };
                            composer3.updateRememberedValue(function1113);
                            objRememberedValue13 = function1113;
                        } else {
                            final ApplicationDialog applicationDialog11112 = applicationDialog4;
                            final CoroutineScope coroutineScope1114 = coroutineScope5;
                            Function0 function1114 = new Function0() { // from class: com.cccis.cccone.views.home.timeclock.detail.TimeCardDetailViewKt$$ExternalSyntheticLambda12
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return TimeCardDetailViewKt.TimeCardDetailView$lambda$35$0$8$0$0(state2, coroutineScope1114, mutableState17, timeCardDetailViewModel, applicationDialog11112, mutableState16);
                                }
                            };
                            composer3.updateRememberedValue(function1114);
                            objRememberedValue13 = function1114;
                        }
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        composerStartRestartGroup = composer3;
                        DetailHistoryViewsKt.PunchHistoryErrorView(punchHistoryErrorModelCreateDefault10, (Function0) objRememberedValue13, null, composerStartRestartGroup, 0, 4);
                        composerStartRestartGroup.endReplaceGroup();
                    } else {
                        composerStartRestartGroup = composer3;
                        if (TimeCardDetailView$lambda$0(state2).getPunchHistoryItems().isEmpty()) {
                            composerStartRestartGroup.startReplaceGroup(-1569960084);
                            ComposerKt.sourceInformation(composerStartRestartGroup, "276@13160L116");
                            DetailHistoryViewsKt.PunchHistoryEmptyView(PunchHistoryEmptyModel.INSTANCE.createDefault(), null, composerStartRestartGroup, 0, 2);
                            composerStartRestartGroup.endReplaceGroup();
                        } else {
                            composerStartRestartGroup.startReplaceGroup(-1569955399);
                            ComposerKt.sourceInformation(composerStartRestartGroup, "279@13305L161");
                            DetailHistoryViewsKt.PunchHistoryView(TimeCardDetailView$lambda$0(state2).getPunchHistoryItems(), onOpenRepairOrders, null, composerStartRestartGroup, i10 & 112, 4);
                            composerStartRestartGroup = composerStartRestartGroup;
                            composerStartRestartGroup.endReplaceGroup();
                        }
                    }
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
                    if (TimeCardDetailView$lambda$7(mutableState16)) {
                        composerStartRestartGroup.startReplaceGroup(2060961200);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "287@13550L30");
                        TimeCardDetailLoadingOverlay(composerStartRestartGroup, 0);
                        composerStartRestartGroup.endReplaceGroup();
                    } else {
                        composerStartRestartGroup.startReplaceGroup(2061013094);
                        composerStartRestartGroup.endReplaceGroup();
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    composerStartRestartGroup.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    str3 = str4;
                } else {
                    function1 = function0;
                }
                timeCardDetailViewKt$TimeCardDetailView$12$1$5$1RememberedValue = new TimeCardDetailViewKt$TimeCardDetailView$12$1$5$1(timeClockPunchActions2);
                composer2.updateRememberedValue(timeCardDetailViewKt$TimeCardDetailView$12$1$5$1RememberedValue);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                Function0 function1115 = (Function0) ((KFunction) timeCardDetailViewKt$TimeCardDetailView$12$1$5$1RememberedValue);
                ComposerKt.sourceInformationMarkerStart(composer2, 1070445287, str6);
                zChangedInstance10 = composer2.changedInstance(timeClockPunchActions2);
                timeCardDetailViewKt$TimeCardDetailView$12$1$6$1RememberedValue = composer2.rememberedValue();
                if (!zChangedInstance10) {
                    timeCardDetailViewKt$TimeCardDetailView$12$1$6$1RememberedValue = new TimeCardDetailViewKt$TimeCardDetailView$12$1$6$1(timeClockPunchActions2);
                    composer2.updateRememberedValue(timeCardDetailViewKt$TimeCardDetailView$12$1$6$1RememberedValue);
                } else {
                    timeCardDetailViewKt$TimeCardDetailView$12$1$6$1RememberedValue = new TimeCardDetailViewKt$TimeCardDetailView$12$1$6$1(timeClockPunchActions2);
                    composer2.updateRememberedValue(timeCardDetailViewKt$TimeCardDetailView$12$1$6$1RememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composer2);
                function2 = (Function0) ((KFunction) timeCardDetailViewKt$TimeCardDetailView$12$1$6$1RememberedValue);
                ComposerKt.sourceInformationMarkerStart(composer2, 1070446916, str6);
                zChangedInstance11 = composer2.changedInstance(timeClockPunchActions2);
                timeCardDetailViewKt$TimeCardDetailView$12$1$7$1RememberedValue = composer2.rememberedValue();
                if (zChangedInstance11) {
                    function3 = function2;
                    if (timeCardDetailViewKt$TimeCardDetailView$12$1$7$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    composer3 = composer2;
                    str7 = str6;
                    TimeClockHomeCardViewKt.TimeClockContentSlot(timeClockContentViewModelBaseTimeCardDetailView$lambda$3, function28, function1, function29, function1115, function3, (Function0) ((KFunction) timeCardDetailViewKt$TimeCardDetailView$12$1$7$1RememberedValue), !TimeCardDetailView$lambda$2(stateCollectAsStateWithLifecycle7).getBreakPunchItems().isEmpty(), false, false, composer3, 0, 768);
                    List<TimeCardDetailCalendarDateItem> calendarDateItems11 = TimeCardDetailView$lambda$0(state2).getCalendarDateItems();
                    ComposerKt.sourceInformationMarkerStart(composer3, 1070454664, str7);
                    zChangedInstance12 = composer3.changedInstance(coroutineScope5) | composer3.changedInstance(timeCardDetailViewModel3) | composer3.changedInstance(applicationDialog3);
                    Object objRememberedValue1115 = composer3.rememberedValue();
                    if (zChangedInstance12) {
                        str8 = str7;
                        final MutableState mutableState2114 = mutableState12;
                        final ApplicationDialog applicationDialog11113 = applicationDialog3;
                        obj = new Function1() { // from class: com.cccis.cccone.views.home.timeclock.detail.TimeCardDetailViewKt$$ExternalSyntheticLambda11
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj3) {
                                return TimeCardDetailViewKt.TimeCardDetailView$lambda$35$0$7$0(mutableState2114, coroutineScope5, mutableState17, timeCardDetailViewModel3, applicationDialog11113, mutableState16, (TimeCardDetailCalendarDateItem) obj3);
                            }
                        };
                        applicationDialog4 = applicationDialog11113;
                        composer3.updateRememberedValue(obj);
                    } else {
                        str8 = str7;
                        final MutableState mutableState2115 = mutableState12;
                        final ApplicationDialog applicationDialog11114 = applicationDialog3;
                        obj = new Function1() { // from class: com.cccis.cccone.views.home.timeclock.detail.TimeCardDetailViewKt$$ExternalSyntheticLambda11
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj3) {
                                return TimeCardDetailViewKt.TimeCardDetailView$lambda$35$0$7$0(mutableState2115, coroutineScope5, mutableState17, timeCardDetailViewModel3, applicationDialog11114, mutableState16, (TimeCardDetailCalendarDateItem) obj3);
                            }
                        };
                        applicationDialog4 = applicationDialog11114;
                        composer3.updateRememberedValue(obj);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    DetailHistoryViewsKt.TimeCardDetailDateTabBarView(calendarDateItems11, (Function1) obj, null, composer3, 0, 4);
                    Modifier modifierM2047paddingqDBjuR10 = PaddingKt.m2047paddingqDBjuR0(ColumnScope.weight$default(columnScopeInstance3, SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 1.0f, false, 2, null), Dp.m9424constructorimpl(13.0f), Dp.m9424constructorimpl(20.0f), Dp.m9424constructorimpl(13.0f), Dp.m9424constructorimpl(20.0f));
                    ComposerKt.sourceInformationMarkerStart(composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy14 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                    ComposerKt.sourceInformationMarkerStart(composer3, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                    int iHashCode17 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer3, 0));
                    CompositionLocalMap currentCompositionLocalMap17 = composer3.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier17 = ComposedModifierKt.materializeModifier(composer3, modifierM2047paddingqDBjuR10);
                    constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                    ComposerKt.sourceInformationMarkerStart(composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!(composer3.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composer3.startReusableNode();
                    if (composer3.getInserting()) {
                        composer3.createNode(constructor3);
                    } else {
                        composer3.useNode();
                    }
                    Composer composerM5689constructorimpl17 = Updater.m5689constructorimpl(composer3);
                    Updater.m5697setimpl(composerM5689constructorimpl17, measurePolicyMaybeCachedBoxMeasurePolicy14, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m5697setimpl(composerM5689constructorimpl17, currentCompositionLocalMap17, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Updater.m5693initimpl(composerM5689constructorimpl17, Integer.valueOf(iHashCode17), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                    Updater.m5695reconcileimpl(composerM5689constructorimpl17, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                    Updater.m5697setimpl(composerM5689constructorimpl17, modifierMaterializeModifier17, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                    BoxScopeInstance boxScopeInstance14 = BoxScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composer3, -1424418612, "C:TimeCardDetailView.kt#4ah4c0");
                    if (TimeCardDetailView$lambda$0(state2).getError() != null) {
                        composer3.startReplaceGroup(-1569968473);
                        ComposerKt.sourceInformation(composer3, "274@13024L55,272@12895L207");
                        PunchHistoryErrorModel punchHistoryErrorModelCreateDefault11 = PunchHistoryErrorModel.INSTANCE.createDefault();
                        ComposerKt.sourceInformationMarkerStart(composer3, -1569964497, str8);
                        zChanged2 = composer3.changed(state2);
                        objRememberedValue13 = composer3.rememberedValue();
                        if (!zChanged2) {
                            final ApplicationDialog applicationDialog11115 = applicationDialog4;
                            final CoroutineScope coroutineScope1115 = coroutineScope5;
                            Function0 function1116 = new Function0() { // from class: com.cccis.cccone.views.home.timeclock.detail.TimeCardDetailViewKt$$ExternalSyntheticLambda12
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return TimeCardDetailViewKt.TimeCardDetailView$lambda$35$0$8$0$0(state2, coroutineScope1115, mutableState17, timeCardDetailViewModel, applicationDialog11115, mutableState16);
                                }
                            };
                            composer3.updateRememberedValue(function1116);
                            objRememberedValue13 = function1116;
                        } else {
                            final ApplicationDialog applicationDialog11116 = applicationDialog4;
                            final CoroutineScope coroutineScope1116 = coroutineScope5;
                            Function0 function1117 = new Function0() { // from class: com.cccis.cccone.views.home.timeclock.detail.TimeCardDetailViewKt$$ExternalSyntheticLambda12
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return TimeCardDetailViewKt.TimeCardDetailView$lambda$35$0$8$0$0(state2, coroutineScope1116, mutableState17, timeCardDetailViewModel, applicationDialog11116, mutableState16);
                                }
                            };
                            composer3.updateRememberedValue(function1117);
                            objRememberedValue13 = function1117;
                        }
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        composerStartRestartGroup = composer3;
                        DetailHistoryViewsKt.PunchHistoryErrorView(punchHistoryErrorModelCreateDefault11, (Function0) objRememberedValue13, null, composerStartRestartGroup, 0, 4);
                        composerStartRestartGroup.endReplaceGroup();
                    } else {
                        composerStartRestartGroup = composer3;
                        if (TimeCardDetailView$lambda$0(state2).getPunchHistoryItems().isEmpty()) {
                            composerStartRestartGroup.startReplaceGroup(-1569960084);
                            ComposerKt.sourceInformation(composerStartRestartGroup, "276@13160L116");
                            DetailHistoryViewsKt.PunchHistoryEmptyView(PunchHistoryEmptyModel.INSTANCE.createDefault(), null, composerStartRestartGroup, 0, 2);
                            composerStartRestartGroup.endReplaceGroup();
                        } else {
                            composerStartRestartGroup.startReplaceGroup(-1569955399);
                            ComposerKt.sourceInformation(composerStartRestartGroup, "279@13305L161");
                            DetailHistoryViewsKt.PunchHistoryView(TimeCardDetailView$lambda$0(state2).getPunchHistoryItems(), onOpenRepairOrders, null, composerStartRestartGroup, i10 & 112, 4);
                            composerStartRestartGroup = composerStartRestartGroup;
                            composerStartRestartGroup.endReplaceGroup();
                        }
                    }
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
                    if (TimeCardDetailView$lambda$7(mutableState16)) {
                        composerStartRestartGroup.startReplaceGroup(2060961200);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "287@13550L30");
                        TimeCardDetailLoadingOverlay(composerStartRestartGroup, 0);
                        composerStartRestartGroup.endReplaceGroup();
                    } else {
                        composerStartRestartGroup.startReplaceGroup(2061013094);
                        composerStartRestartGroup.endReplaceGroup();
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    composerStartRestartGroup.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    str3 = str4;
                } else {
                    function3 = function2;
                }
                timeCardDetailViewKt$TimeCardDetailView$12$1$7$1RememberedValue = new TimeCardDetailViewKt$TimeCardDetailView$12$1$7$1(timeClockPunchActions2);
                composer2.updateRememberedValue(timeCardDetailViewKt$TimeCardDetailView$12$1$7$1RememberedValue);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer3 = composer2;
                str7 = str6;
                TimeClockHomeCardViewKt.TimeClockContentSlot(timeClockContentViewModelBaseTimeCardDetailView$lambda$3, function28, function1, function29, function1115, function3, (Function0) ((KFunction) timeCardDetailViewKt$TimeCardDetailView$12$1$7$1RememberedValue), !TimeCardDetailView$lambda$2(stateCollectAsStateWithLifecycle7).getBreakPunchItems().isEmpty(), false, false, composer3, 0, 768);
                List<TimeCardDetailCalendarDateItem> calendarDateItems12 = TimeCardDetailView$lambda$0(state2).getCalendarDateItems();
                ComposerKt.sourceInformationMarkerStart(composer3, 1070454664, str7);
                zChangedInstance12 = composer3.changedInstance(coroutineScope5) | composer3.changedInstance(timeCardDetailViewModel3) | composer3.changedInstance(applicationDialog3);
                Object objRememberedValue1116 = composer3.rememberedValue();
                if (zChangedInstance12) {
                    str8 = str7;
                    final MutableState mutableState2116 = mutableState12;
                    final ApplicationDialog applicationDialog11117 = applicationDialog3;
                    obj = new Function1() { // from class: com.cccis.cccone.views.home.timeclock.detail.TimeCardDetailViewKt$$ExternalSyntheticLambda11
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj3) {
                            return TimeCardDetailViewKt.TimeCardDetailView$lambda$35$0$7$0(mutableState2116, coroutineScope5, mutableState17, timeCardDetailViewModel3, applicationDialog11117, mutableState16, (TimeCardDetailCalendarDateItem) obj3);
                        }
                    };
                    applicationDialog4 = applicationDialog11117;
                    composer3.updateRememberedValue(obj);
                } else {
                    str8 = str7;
                    final MutableState mutableState2117 = mutableState12;
                    final ApplicationDialog applicationDialog11118 = applicationDialog3;
                    obj = new Function1() { // from class: com.cccis.cccone.views.home.timeclock.detail.TimeCardDetailViewKt$$ExternalSyntheticLambda11
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj3) {
                            return TimeCardDetailViewKt.TimeCardDetailView$lambda$35$0$7$0(mutableState2117, coroutineScope5, mutableState17, timeCardDetailViewModel3, applicationDialog11118, mutableState16, (TimeCardDetailCalendarDateItem) obj3);
                        }
                    };
                    applicationDialog4 = applicationDialog11118;
                    composer3.updateRememberedValue(obj);
                }
                ComposerKt.sourceInformationMarkerEnd(composer3);
                DetailHistoryViewsKt.TimeCardDetailDateTabBarView(calendarDateItems12, (Function1) obj, null, composer3, 0, 4);
                Modifier modifierM2047paddingqDBjuR11 = PaddingKt.m2047paddingqDBjuR0(ColumnScope.weight$default(columnScopeInstance3, SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 1.0f, false, 2, null), Dp.m9424constructorimpl(13.0f), Dp.m9424constructorimpl(20.0f), Dp.m9424constructorimpl(13.0f), Dp.m9424constructorimpl(20.0f));
                ComposerKt.sourceInformationMarkerStart(composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy15 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                ComposerKt.sourceInformationMarkerStart(composer3, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                int iHashCode18 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer3, 0));
                CompositionLocalMap currentCompositionLocalMap18 = composer3.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier18 = ComposedModifierKt.materializeModifier(composer3, modifierM2047paddingqDBjuR11);
                constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                ComposerKt.sourceInformationMarkerStart(composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!(composer3.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composer3.startReusableNode();
                if (composer3.getInserting()) {
                    composer3.createNode(constructor3);
                } else {
                    composer3.useNode();
                }
                Composer composerM5689constructorimpl18 = Updater.m5689constructorimpl(composer3);
                Updater.m5697setimpl(composerM5689constructorimpl18, measurePolicyMaybeCachedBoxMeasurePolicy15, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m5697setimpl(composerM5689constructorimpl18, currentCompositionLocalMap18, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m5693initimpl(composerM5689constructorimpl18, Integer.valueOf(iHashCode18), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m5695reconcileimpl(composerM5689constructorimpl18, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m5697setimpl(composerM5689constructorimpl18, modifierMaterializeModifier18, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance15 = BoxScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composer3, -1424418612, "C:TimeCardDetailView.kt#4ah4c0");
                if (TimeCardDetailView$lambda$0(state2).getError() != null) {
                    composer3.startReplaceGroup(-1569968473);
                    ComposerKt.sourceInformation(composer3, "274@13024L55,272@12895L207");
                    PunchHistoryErrorModel punchHistoryErrorModelCreateDefault12 = PunchHistoryErrorModel.INSTANCE.createDefault();
                    ComposerKt.sourceInformationMarkerStart(composer3, -1569964497, str8);
                    zChanged2 = composer3.changed(state2);
                    objRememberedValue13 = composer3.rememberedValue();
                    if (!zChanged2) {
                        final ApplicationDialog applicationDialog11119 = applicationDialog4;
                        final CoroutineScope coroutineScope1117 = coroutineScope5;
                        Function0 function1118 = new Function0() { // from class: com.cccis.cccone.views.home.timeclock.detail.TimeCardDetailViewKt$$ExternalSyntheticLambda12
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return TimeCardDetailViewKt.TimeCardDetailView$lambda$35$0$8$0$0(state2, coroutineScope1117, mutableState17, timeCardDetailViewModel, applicationDialog11119, mutableState16);
                            }
                        };
                        composer3.updateRememberedValue(function1118);
                        objRememberedValue13 = function1118;
                    } else {
                        final ApplicationDialog applicationDialog111110 = applicationDialog4;
                        final CoroutineScope coroutineScope1118 = coroutineScope5;
                        Function0 function1119 = new Function0() { // from class: com.cccis.cccone.views.home.timeclock.detail.TimeCardDetailViewKt$$ExternalSyntheticLambda12
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return TimeCardDetailViewKt.TimeCardDetailView$lambda$35$0$8$0$0(state2, coroutineScope1118, mutableState17, timeCardDetailViewModel, applicationDialog111110, mutableState16);
                            }
                        };
                        composer3.updateRememberedValue(function1119);
                        objRememberedValue13 = function1119;
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    composerStartRestartGroup = composer3;
                    DetailHistoryViewsKt.PunchHistoryErrorView(punchHistoryErrorModelCreateDefault12, (Function0) objRememberedValue13, null, composerStartRestartGroup, 0, 4);
                    composerStartRestartGroup.endReplaceGroup();
                } else {
                    composerStartRestartGroup = composer3;
                    if (TimeCardDetailView$lambda$0(state2).getPunchHistoryItems().isEmpty()) {
                        composerStartRestartGroup.startReplaceGroup(-1569960084);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "276@13160L116");
                        DetailHistoryViewsKt.PunchHistoryEmptyView(PunchHistoryEmptyModel.INSTANCE.createDefault(), null, composerStartRestartGroup, 0, 2);
                        composerStartRestartGroup.endReplaceGroup();
                    } else {
                        composerStartRestartGroup.startReplaceGroup(-1569955399);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "279@13305L161");
                        DetailHistoryViewsKt.PunchHistoryView(TimeCardDetailView$lambda$0(state2).getPunchHistoryItems(), onOpenRepairOrders, null, composerStartRestartGroup, i10 & 112, 4);
                        composerStartRestartGroup = composerStartRestartGroup;
                        composerStartRestartGroup.endReplaceGroup();
                    }
                }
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
                if (TimeCardDetailView$lambda$7(mutableState16)) {
                    composerStartRestartGroup.startReplaceGroup(2060961200);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "287@13550L30");
                    TimeCardDetailLoadingOverlay(composerStartRestartGroup, 0);
                    composerStartRestartGroup.endReplaceGroup();
                } else {
                    composerStartRestartGroup.startReplaceGroup(2061013094);
                    composerStartRestartGroup.endReplaceGroup();
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composerStartRestartGroup.endNode();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                str3 = str4;
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                final LocalDateTime localDateTime12 = localDateTime2;
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.home.timeclock.detail.TimeCardDetailViewKt$$ExternalSyntheticLambda13
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj3, Object obj4) {
                        return TimeCardDetailViewKt.TimeCardDetailView$lambda$36(timeCardDetailViewModel, timeClockHomeCardViewModel, onDismiss, onOpenRepairOrders, localDateTime12, str3, i, i2, (Composer) obj3, ((Integer) obj4).intValue());
                    }
                });
            }
        }
        i3 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
        str2 = str;
        if ((74899 & i3) != 74898) {
            z = true;
        } else {
            z = false;
        }
        if (composerStartRestartGroup.shouldExecute(z, i3 & 1)) {
            composerStartRestartGroup.skipToGroupEnd();
            localDateTime2 = localDateTime;
            str3 = str2;
        } else {
            if (i11 != 0) {
                localDateTime3 = null;
            } else {
                localDateTime3 = localDateTime;
            }
            if (i4 != 0) {
                str2 = null;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-642925994, i3, -1, "com.cccis.cccone.views.home.timeclock.detail.TimeCardDetailView (TimeCardDetailView.kt:100)");
            }
            str4 = str2;
            stateCollectAsStateWithLifecycle = FlowExtKt.collectAsStateWithLifecycle(viewModel.getModel(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, composerStartRestartGroup, 0, 7);
            State stateCollectAsStateWithLifecycle8 = FlowExtKt.collectAsStateWithLifecycle(homeCardViewModel.getContentViewModel(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, composerStartRestartGroup, 0, 7);
            State stateCollectAsStateWithLifecycle9 = FlowExtKt.collectAsStateWithLifecycle(homeCardViewModel.getModel(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, composerStartRestartGroup, 0, 7);
            ProvidableCompositionLocal<ApplicationDialog> localAppDialog4 = LocalAppDialogCompositionKt.getLocalAppDialog();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume4 = composerStartRestartGroup.consume(localAppDialog4);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            applicationDialog = (ApplicationDialog) objConsume4;
            int i15 = (i3 >> 3) & 14;
            timeClockPunchActionsRememberTimeClockPunchActions = TimeClockPunchActionsKt.rememberTimeClockPunchActions(homeCardViewModel, applicationDialog, composerStartRestartGroup, i15);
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
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 623440125, "CC(remember):TimeCardDetailView.kt#9igjgp");
            objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            i6 = i3;
            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            mutableState = (MutableState) objRememberedValue2;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 623442200, "CC(remember):TimeCardDetailView.kt#9igjgp");
            objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                MutableState mutableStateMutableStateOf$default4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(mutableStateMutableStateOf$default4);
                objRememberedValue3 = mutableStateMutableStateOf$default4;
            }
            mutableState2 = (MutableState) objRememberedValue3;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 623444152, "CC(remember):TimeCardDetailView.kt#9igjgp");
            objRememberedValue4 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
            }
            mutableState3 = (MutableState) objRememberedValue4;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 623446242, "CC(remember):TimeCardDetailView.kt#9igjgp");
            objRememberedValue5 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue5 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(str4, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
            }
            mutableState4 = (MutableState) objRememberedValue5;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 623454462, "CC(remember):TimeCardDetailView.kt#9igjgp");
            objRememberedValue6 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue6 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(localDateTime3, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
            }
            mutableState5 = (MutableState) objRememberedValue6;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 623477688, "CC(remember):TimeCardDetailView.kt#9igjgp");
            zChangedInstance = composerStartRestartGroup.changedInstance(homeCardViewModel) | composerStartRestartGroup.changedInstance(viewModel) | composerStartRestartGroup.changedInstance(coroutineScope) | composerStartRestartGroup.changedInstance(applicationDialog);
            Object objRememberedValue1117 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance) {
                applicationDialog2 = applicationDialog;
                mutableState6 = mutableState2;
                TimeCardDetailViewKt$TimeCardDetailView$1$1 timeCardDetailViewKt$TimeCardDetailView$1$7 = new TimeCardDetailViewKt$TimeCardDetailView$1$1(timeClockHomeCardViewModel, viewModel, mutableState5, coroutineScope, mutableState, applicationDialog2, mutableState6, null);
                homeCardViewModel = timeClockHomeCardViewModel;
                mutableState5 = mutableState5;
                mutableState7 = mutableState;
                viewModel = viewModel;
                coroutineScope2 = coroutineScope;
                timeCardDetailViewKt$TimeCardDetailView$1$1 = timeCardDetailViewKt$TimeCardDetailView$1$7;
                composerStartRestartGroup.updateRememberedValue(timeCardDetailViewKt$TimeCardDetailView$1$1);
            } else {
                applicationDialog2 = applicationDialog;
                mutableState6 = mutableState2;
                TimeCardDetailViewKt$TimeCardDetailView$1$1 timeCardDetailViewKt$TimeCardDetailView$1$8 = new TimeCardDetailViewKt$TimeCardDetailView$1$1(timeClockHomeCardViewModel, viewModel, mutableState5, coroutineScope, mutableState, applicationDialog2, mutableState6, null);
                homeCardViewModel = timeClockHomeCardViewModel;
                mutableState5 = mutableState5;
                mutableState7 = mutableState;
                viewModel = viewModel;
                coroutineScope2 = coroutineScope;
                timeCardDetailViewKt$TimeCardDetailView$1$1 = timeCardDetailViewKt$TimeCardDetailView$1$8;
                composerStartRestartGroup.updateRememberedValue(timeCardDetailViewKt$TimeCardDetailView$1$1);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            i7 = i6 & 14;
            mutableState8 = mutableState5;
            EffectsKt.LaunchedEffect(viewModel, homeCardViewModel, (Function2) timeCardDetailViewKt$TimeCardDetailView$1$1, composerStartRestartGroup, i6 & 126);
            Object[] objArr7 = new Object[0];
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 623502287, "CC(remember):TimeCardDetailView.kt#9igjgp");
            objRememberedValue7 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue7 = new Function0() { // from class: com.cccis.cccone.views.home.timeclock.detail.TimeCardDetailViewKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return TimeCardDetailViewKt.TimeCardDetailView$lambda$19$0();
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue7);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            mutableState9 = (MutableState) RememberSaveableKt.rememberSaveable(objArr7, (Function0) objRememberedValue7, composerStartRestartGroup, 48);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 623506561, "CC(remember):TimeCardDetailView.kt#9igjgp");
            zChanged = composerStartRestartGroup.changed(mutableState9) | composerStartRestartGroup.changedInstance(localDateTime3);
            Object objRememberedValue1118 = composerStartRestartGroup.rememberedValue();
            if (zChanged) {
                i8 = i7;
                TimeCardDetailViewModel timeCardDetailViewModel15 = viewModel;
                MutableState mutableState114 = mutableState7;
                CoroutineScope coroutineScope1119 = coroutineScope2;
                LocalDateTime localDateTime13 = localDateTime3;
                timeClockHomeCardViewModel2 = timeClockHomeCardViewModel;
                TimeCardDetailViewKt$TimeCardDetailView$2$1 timeCardDetailViewKt$TimeCardDetailView$2$7 = new TimeCardDetailViewKt$TimeCardDetailView$2$1(localDateTime13, mutableState9, coroutineScope1119, mutableState114, timeCardDetailViewModel15, applicationDialog2, mutableState6, null);
                localDateTime4 = localDateTime13;
                mutableState10 = mutableState114;
                timeCardDetailViewModel2 = timeCardDetailViewModel15;
                coroutineScope3 = coroutineScope1119;
                timeCardDetailViewKt$TimeCardDetailView$2$1 = timeCardDetailViewKt$TimeCardDetailView$2$7;
                composerStartRestartGroup.updateRememberedValue(timeCardDetailViewKt$TimeCardDetailView$2$1);
            } else {
                i8 = i7;
                TimeCardDetailViewModel timeCardDetailViewModel16 = viewModel;
                MutableState mutableState115 = mutableState7;
                CoroutineScope coroutineScope11110 = coroutineScope2;
                LocalDateTime localDateTime14 = localDateTime3;
                timeClockHomeCardViewModel2 = timeClockHomeCardViewModel;
                TimeCardDetailViewKt$TimeCardDetailView$2$1 timeCardDetailViewKt$TimeCardDetailView$2$8 = new TimeCardDetailViewKt$TimeCardDetailView$2$1(localDateTime14, mutableState9, coroutineScope11110, mutableState115, timeCardDetailViewModel16, applicationDialog2, mutableState6, null);
                localDateTime4 = localDateTime14;
                mutableState10 = mutableState115;
                timeCardDetailViewModel2 = timeCardDetailViewModel16;
                coroutineScope3 = coroutineScope11110;
                timeCardDetailViewKt$TimeCardDetailView$2$1 = timeCardDetailViewKt$TimeCardDetailView$2$8;
                composerStartRestartGroup.updateRememberedValue(timeCardDetailViewKt$TimeCardDetailView$2$1);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            EffectsKt.LaunchedEffect(timeCardDetailViewModel2, localDateTime4, (Function2) timeCardDetailViewKt$TimeCardDetailView$2$1, composerStartRestartGroup, ((i6 >> 9) & 112) | i8);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 623518424, "CC(remember):TimeCardDetailView.kt#9igjgp");
            timeCardDetailViewKt$TimeCardDetailView$3$1RememberedValue = composerStartRestartGroup.rememberedValue();
            if (timeCardDetailViewKt$TimeCardDetailView$3$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                timeCardDetailViewKt$TimeCardDetailView$3$1RememberedValue = new TimeCardDetailViewKt$TimeCardDetailView$3$1(mutableState8, null);
                composerStartRestartGroup.updateRememberedValue(timeCardDetailViewKt$TimeCardDetailView$3$1RememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            EffectsKt.LaunchedEffect(timeCardDetailViewModel2, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) timeCardDetailViewKt$TimeCardDetailView$3$1RememberedValue, composerStartRestartGroup, i8);
            Object[] objArr8 = new Object[0];
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 623526095, "CC(remember):TimeCardDetailView.kt#9igjgp");
            objRememberedValue8 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue8 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue8 = new Function0() { // from class: com.cccis.cccone.views.home.timeclock.detail.TimeCardDetailViewKt$$ExternalSyntheticLambda14
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return TimeCardDetailViewKt.TimeCardDetailView$lambda$24$0();
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue8);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            mutableState11 = (MutableState) RememberSaveableKt.rememberSaveable(objArr8, (Function0) objRememberedValue8, composerStartRestartGroup, 48);
            List<IPunchHistoryItem> punchHistoryItems4 = TimeCardDetailView$lambda$0(stateCollectAsStateWithLifecycle).getPunchHistoryItems();
            String strTimeCardDetailView$lambda$16 = TimeCardDetailView$lambda$13(mutableState4);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 623531737, "CC(remember):TimeCardDetailView.kt#9igjgp");
            boolean zChanged6 = composerStartRestartGroup.changed(mutableState11) | composerStartRestartGroup.changed(stateCollectAsStateWithLifecycle);
            localDateTime2 = localDateTime4;
            if ((i6 & 7168) == 2048) {
                z2 = true;
            } else {
                z2 = false;
            }
            z3 = z2 | zChanged6;
            timeCardDetailViewKt$TimeCardDetailView$4$1RememberedValue = composerStartRestartGroup.rememberedValue();
            if (z3) {
                state = stateCollectAsStateWithLifecycle;
                timeCardDetailViewKt$TimeCardDetailView$4$1RememberedValue = new TimeCardDetailViewKt$TimeCardDetailView$4$1(mutableState11, mutableState4, state, onOpenRepairOrders, null);
                composerStartRestartGroup.updateRememberedValue(timeCardDetailViewKt$TimeCardDetailView$4$1RememberedValue);
            } else {
                state = stateCollectAsStateWithLifecycle;
                timeCardDetailViewKt$TimeCardDetailView$4$1RememberedValue = new TimeCardDetailViewKt$TimeCardDetailView$4$1(mutableState11, mutableState4, state, onOpenRepairOrders, null);
                composerStartRestartGroup.updateRememberedValue(timeCardDetailViewKt$TimeCardDetailView$4$1RememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            EffectsKt.LaunchedEffect(punchHistoryItems4, strTimeCardDetailView$lambda$16, (Function2) timeCardDetailViewKt$TimeCardDetailView$4$1RememberedValue, composerStartRestartGroup, 0);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 623548497, "CC(remember):TimeCardDetailView.kt#9igjgp");
            zChangedInstance2 = composerStartRestartGroup.changedInstance(timeClockHomeCardViewModel2);
            objRememberedValue9 = composerStartRestartGroup.rememberedValue();
            if (!zChangedInstance2) {
                objRememberedValue9 = new Function1() { // from class: com.cccis.cccone.views.home.timeclock.detail.TimeCardDetailViewKt$$ExternalSyntheticLambda15
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj3) {
                        return TimeCardDetailViewKt.TimeCardDetailView$lambda$28$0(timeClockHomeCardViewModel2, (LifecycleResumePauseEffectScope) obj3);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue9);
            } else {
                objRememberedValue9 = new Function1() { // from class: com.cccis.cccone.views.home.timeclock.detail.TimeCardDetailViewKt$$ExternalSyntheticLambda15
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj3) {
                        return TimeCardDetailViewKt.TimeCardDetailView$lambda$28$0(timeClockHomeCardViewModel2, (LifecycleResumePauseEffectScope) obj3);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue9);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            state2 = state;
            LifecycleEffectKt.LifecycleResumeEffect(timeClockHomeCardViewModel2, (LifecycleOwner) null, (Function1<? super LifecycleResumePauseEffectScope, ? extends LifecyclePauseOrDisposeEffectResult>) objRememberedValue9, composerStartRestartGroup, i15, 2);
            value = timeClockPunchActionsRememberTimeClockPunchActions.getSelectPunchTypeViewModel().getValue();
            if (value != null) {
                str5 = "CC(remember):TimeCardDetailView.kt#9igjgp";
                timeClockPunchActions = timeClockPunchActionsRememberTimeClockPunchActions;
                i9 = 1;
                composerStartRestartGroup.startReplaceGroup(-2143730804);
                composerStartRestartGroup.endReplaceGroup();
            } else {
                composerStartRestartGroup.startReplaceGroup(-2144476540);
                ComposerKt.sourceInformation(composerStartRestartGroup, "198@9831L45,201@9997L10,202@10048L36,205@10233L312,197@9785L760");
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 623561059, "CC(remember):TimeCardDetailView.kt#9igjgp");
                zChangedInstance14 = composerStartRestartGroup.changedInstance(timeClockPunchActionsRememberTimeClockPunchActions);
                objRememberedValue15 = composerStartRestartGroup.rememberedValue();
                if (!zChangedInstance14) {
                    objRememberedValue15 = new Function0() { // from class: com.cccis.cccone.views.home.timeclock.detail.TimeCardDetailViewKt$$ExternalSyntheticLambda16
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return TimeCardDetailViewKt.TimeCardDetailView$lambda$29$0(timeClockPunchActionsRememberTimeClockPunchActions);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue15);
                } else {
                    objRememberedValue15 = new Function0() { // from class: com.cccis.cccone.views.home.timeclock.detail.TimeCardDetailViewKt$$ExternalSyntheticLambda16
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return TimeCardDetailViewKt.TimeCardDetailView$lambda$29$0(timeClockPunchActionsRememberTimeClockPunchActions);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue15);
                }
                Function0 function121 = (Function0) objRememberedValue15;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                Modifier modifierWindowInsetsPadding4 = WindowInsetsPaddingKt.windowInsetsPadding(SizeKt.fillMaxHeight(Modifier.INSTANCE, 0.9f), WindowInsets_androidKt.getStatusBars(WindowInsets.INSTANCE, composerStartRestartGroup, 6));
                String strStringResource4 = StringResources_androidKt.stringResource(R.string.sheet_close, composerStartRestartGroup, 0);
                ComposableLambda composableLambdaRememberComposableLambda4 = ComposableLambdaKt.rememberComposableLambda(76053841, true, new Function3() { // from class: com.cccis.cccone.views.home.timeclock.detail.TimeCardDetailViewKt$$ExternalSyntheticLambda17
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj3, Object obj4, Object obj5) {
                        return TimeCardDetailViewKt.TimeCardDetailView$lambda$30(value, timeClockPunchActionsRememberTimeClockPunchActions, (ColumnScope) obj3, (Composer) obj4, ((Integer) obj5).intValue());
                    }
                }, composerStartRestartGroup, 54);
                str5 = "CC(remember):TimeCardDetailView.kt#9igjgp";
                timeClockPunchActions = timeClockPunchActionsRememberTimeClockPunchActions;
                i9 = 1;
                CCCModalSheetKt.m10778CCCModalSheetvBC9BWo(function121, modifierWindowInsetsPadding4, null, null, 0L, 0L, strStringResource4, null, null, false, false, false, null, composableLambdaRememberComposableLambda4, composerStartRestartGroup, 0, 3078, 7100);
                composerStartRestartGroup.endReplaceGroup();
            }
            value2 = timeClockPunchActions.getConfirmationModel().getValue();
            if (value2 == null) {
                composerStartRestartGroup.startReplaceGroup(-2143686629);
                ComposerKt.sourceInformation(composerStartRestartGroup, "*214@10712L38,212@10625L136");
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1723816914, str5);
                zChangedInstance3 = composerStartRestartGroup.changedInstance(timeClockPunchActions);
                objRememberedValue10 = composerStartRestartGroup.rememberedValue();
                if (!zChangedInstance3) {
                    objRememberedValue10 = new Function0() { // from class: com.cccis.cccone.views.home.timeclock.detail.TimeCardDetailViewKt$$ExternalSyntheticLambda18
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return TimeCardDetailViewKt.TimeCardDetailView$lambda$31$0$0(timeClockPunchActions);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue10);
                } else {
                    objRememberedValue10 = new Function0() { // from class: com.cccis.cccone.views.home.timeclock.detail.TimeCardDetailViewKt$$ExternalSyntheticLambda18
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return TimeCardDetailViewKt.TimeCardDetailView$lambda$31$0$0(timeClockPunchActions);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue10);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                PunchInConfirmationViewKt.PunchInConfirmationDialog(value2, (Function0) objRememberedValue10, composerStartRestartGroup, 0);
                Unit unit13 = Unit.INSTANCE;
                composerStartRestartGroup.endReplaceGroup();
                Unit unit14 = Unit.INSTANCE;
            } else {
                composerStartRestartGroup.startReplaceGroup(-2143686630);
                composerStartRestartGroup.endReplaceGroup();
            }
            value3 = timeClockPunchActions.getPunchValidationError().getValue();
            if (value3 == null) {
                composerStartRestartGroup.startReplaceGroup(-2143467862);
                ComposerKt.sourceInformation(composerStartRestartGroup, "*221@10930L41,222@10995L23,219@10837L192");
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -2142793383, str5);
                zChangedInstance4 = composerStartRestartGroup.changedInstance(timeClockPunchActions);
                objRememberedValue11 = composerStartRestartGroup.rememberedValue();
                if (!zChangedInstance4) {
                    objRememberedValue11 = new Function0() { // from class: com.cccis.cccone.views.home.timeclock.detail.TimeCardDetailViewKt$$ExternalSyntheticLambda19
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return TimeCardDetailViewKt.TimeCardDetailView$lambda$32$0$0(timeClockPunchActions);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue11);
                } else {
                    objRememberedValue11 = new Function0() { // from class: com.cccis.cccone.views.home.timeclock.detail.TimeCardDetailViewKt$$ExternalSyntheticLambda19
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return TimeCardDetailViewKt.TimeCardDetailView$lambda$32$0$0(timeClockPunchActions);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue11);
                }
                Function0 function210 = (Function0) objRememberedValue11;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -2142791321, str5);
                zChangedInstance5 = composerStartRestartGroup.changedInstance(timeClockPunchActions);
                timeCardDetailViewKt$TimeCardDetailView$9$2$1RememberedValue = composerStartRestartGroup.rememberedValue();
                if (!zChangedInstance5) {
                    timeCardDetailViewKt$TimeCardDetailView$9$2$1RememberedValue = new TimeCardDetailViewKt$TimeCardDetailView$9$2$1(timeClockPunchActions);
                    composerStartRestartGroup.updateRememberedValue(timeCardDetailViewKt$TimeCardDetailView$9$2$1RememberedValue);
                } else {
                    timeCardDetailViewKt$TimeCardDetailView$9$2$1RememberedValue = new TimeCardDetailViewKt$TimeCardDetailView$9$2$1(timeClockPunchActions);
                    composerStartRestartGroup.updateRememberedValue(timeCardDetailViewKt$TimeCardDetailView$9$2$1RememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                Function0 function211 = (Function0) ((KFunction) timeCardDetailViewKt$TimeCardDetailView$9$2$1RememberedValue);
                str6 = str5;
                coroutineScope4 = coroutineScope3;
                TimeClockPunchValidationErrorViewKt.TimeClockPunchValidationErrorDialog(value3, function210, function211, composerStartRestartGroup, 0, 0);
                composer2 = composerStartRestartGroup;
                Unit unit15 = Unit.INSTANCE;
                composer2.endReplaceGroup();
                Unit unit16 = Unit.INSTANCE;
            } else {
                composerStartRestartGroup.startReplaceGroup(-2143467863);
                composerStartRestartGroup.endReplaceGroup();
                str6 = str5;
                composer2 = composerStartRestartGroup;
                coroutineScope4 = coroutineScope3;
            }
            if (TimeCardDetailView$lambda$10(mutableState3)) {
                composer2.startReplaceGroup(-2143211957);
                ComposerKt.sourceInformation(composer2, "229@11184L26,230@11241L220,227@11071L401");
                selectedDateItem = TimeCardDetailView$lambda$0(state2).getSelectedDateItem();
                if (selectedDateItem != null) {
                    date = selectedDateItem.getDate();
                } else {
                    date = null;
                }
                ComposerKt.sourceInformationMarkerStart(composer2, 623604336, str6);
                objRememberedValue14 = composer2.rememberedValue();
                if (objRememberedValue14 == Composer.INSTANCE.getEmpty()) {
                    mutableState18 = mutableState3;
                    objRememberedValue14 = new Function0() { // from class: com.cccis.cccone.views.home.timeclock.detail.TimeCardDetailViewKt$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return TimeCardDetailViewKt.TimeCardDetailView$lambda$33$0(mutableState18);
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue14);
                } else {
                    mutableState18 = mutableState3;
                }
                Function0 function212 = (Function0) objRememberedValue14;
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerStart(composer2, 623606354, str6);
                zChangedInstance13 = composer2.changedInstance(coroutineScope4) | composer2.changedInstance(timeCardDetailViewModel2) | composer2.changedInstance(applicationDialog2);
                Object objRememberedValue1119 = composer2.rememberedValue();
                if (zChangedInstance13) {
                    final CoroutineScope coroutineScope11111 = coroutineScope4;
                    final TimeCardDetailViewModel timeCardDetailViewModel17 = timeCardDetailViewModel2;
                    timeClockPunchActions2 = timeClockPunchActions;
                    applicationDialog3 = applicationDialog2;
                    mutableState14 = mutableState6;
                    mutableState15 = mutableState18;
                    final MutableState mutableState2118 = mutableState10;
                    obj2 = new Function1() { // from class: com.cccis.cccone.views.home.timeclock.detail.TimeCardDetailViewKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj3) {
                            return TimeCardDetailViewKt.TimeCardDetailView$lambda$34$0(mutableState15, mutableState8, coroutineScope11111, mutableState2118, timeCardDetailViewModel17, applicationDialog3, mutableState14, (LocalDateTime) obj3);
                        }
                    };
                    mutableState12 = mutableState8;
                    coroutineScope5 = coroutineScope11111;
                    mutableState13 = mutableState2118;
                    timeCardDetailViewModel3 = timeCardDetailViewModel17;
                    composer2.updateRememberedValue(obj2);
                } else {
                    final CoroutineScope coroutineScope11112 = coroutineScope4;
                    final TimeCardDetailViewModel timeCardDetailViewModel18 = timeCardDetailViewModel2;
                    timeClockPunchActions2 = timeClockPunchActions;
                    applicationDialog3 = applicationDialog2;
                    mutableState14 = mutableState6;
                    mutableState15 = mutableState18;
                    final MutableState mutableState2119 = mutableState10;
                    obj2 = new Function1() { // from class: com.cccis.cccone.views.home.timeclock.detail.TimeCardDetailViewKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj3) {
                            return TimeCardDetailViewKt.TimeCardDetailView$lambda$34$0(mutableState15, mutableState8, coroutineScope11112, mutableState2119, timeCardDetailViewModel18, applicationDialog3, mutableState14, (LocalDateTime) obj3);
                        }
                    };
                    mutableState12 = mutableState8;
                    coroutineScope5 = coroutineScope11112;
                    mutableState13 = mutableState2119;
                    timeCardDetailViewModel3 = timeCardDetailViewModel18;
                    composer2.updateRememberedValue(obj2);
                }
                ComposerKt.sourceInformationMarkerEnd(composer2);
                TimeCardDatePickerKt.TimeCardDetailDatePickerDialog(date, function212, (Function1) obj2, composer2, 48);
                composer2.endReplaceGroup();
            } else {
                timeCardDetailViewModel3 = timeCardDetailViewModel2;
                mutableState12 = mutableState8;
                coroutineScope5 = coroutineScope4;
                applicationDialog3 = applicationDialog2;
                mutableState13 = mutableState10;
                mutableState14 = mutableState6;
                timeClockPunchActions2 = timeClockPunchActions;
                i9 = i9;
                mutableState15 = mutableState3;
                composer2.startReplaceGroup(-2142811220);
                composer2.endReplaceGroup();
            }
            Modifier modifierM1455backgroundbw27NRU$default4 = BackgroundKt.m1455backgroundbw27NRU$default(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, i9, null), Color.INSTANCE.m6624getWhite0d7_KjU(), null, 2, null);
            mutableState16 = mutableState14;
            ComposerKt.sourceInformationMarkerStart(composer2, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy16 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
            ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode19 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
            CompositionLocalMap currentCompositionLocalMap19 = composer2.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier19 = ComposedModifierKt.materializeModifier(composer2, modifierM1455backgroundbw27NRU$default4);
            constructor = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer2.startReusableNode();
            if (composer2.getInserting()) {
                composer2.createNode(constructor);
            } else {
                composer2.useNode();
            }
            Composer composerM5689constructorimpl19 = Updater.m5689constructorimpl(composer2);
            Updater.m5697setimpl(composerM5689constructorimpl19, measurePolicyMaybeCachedBoxMeasurePolicy16, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5697setimpl(composerM5689constructorimpl19, currentCompositionLocalMap19, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m5693initimpl(composerM5689constructorimpl19, Integer.valueOf(iHashCode19), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m5695reconcileimpl(composerM5689constructorimpl19, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m5697setimpl(composerM5689constructorimpl19, modifierMaterializeModifier19, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance16 = BoxScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer2, 2059098783, "C243@11598L1910:TimeCardDetailView.kt#4ah4c0");
            Modifier modifierFillMaxSize$default4 = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
            ComposerKt.sourceInformationMarkerStart(composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy4 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer2, 0);
            ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode110 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
            CompositionLocalMap currentCompositionLocalMap110 = composer2.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier110 = ComposedModifierKt.materializeModifier(composer2, modifierFillMaxSize$default4);
            constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            mutableState17 = mutableState13;
            ComposerKt.sourceInformationMarkerStart(composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer2.startReusableNode();
            if (composer2.getInserting()) {
                composer2.createNode(constructor2);
            } else {
                composer2.useNode();
            }
            Composer composerM5689constructorimpl110 = Updater.m5689constructorimpl(composer2);
            Updater.m5697setimpl(composerM5689constructorimpl110, measurePolicyColumnMeasurePolicy4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5697setimpl(composerM5689constructorimpl110, currentCompositionLocalMap110, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m5693initimpl(composerM5689constructorimpl110, Integer.valueOf(iHashCode110), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m5695reconcileimpl(composerM5689constructorimpl110, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m5697setimpl(composerM5689constructorimpl110, modifierMaterializeModifier110, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance4 = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer2, -1176308483, "C246@11741L25,244@11654L127,250@11897L18,251@11946L19,252@11993L16,253@12038L17,254@12088L21,255@12139L18,248@11794L456,260@12375L214,258@12263L341,265@12617L881:TimeCardDetailView.kt#4ah4c0");
            ComposerKt.sourceInformationMarkerStart(composer2, 1070434187, str6);
            objRememberedValue12 = composer2.rememberedValue();
            if (objRememberedValue12 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue12 = new Function0() { // from class: com.cccis.cccone.views.home.timeclock.detail.TimeCardDetailViewKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return TimeCardDetailViewKt.TimeCardDetailView$lambda$35$0$0$0(mutableState15);
                    }
                };
                composer2.updateRememberedValue(objRememberedValue12);
            }
            ComposerKt.sourceInformationMarkerEnd(composer2);
            i10 = i6 >> 6;
            TimeCardDetailHeader(onDismiss, (Function0) objRememberedValue12, composer2, (i10 & 14) | 48);
            TimeClockContentViewModelBase timeClockContentViewModelBaseTimeCardDetailView$lambda$4 = TimeCardDetailView$lambda$1(stateCollectAsStateWithLifecycle8);
            ComposerKt.sourceInformationMarkerStart(composer2, 1070439172, str6);
            zChangedInstance6 = composer2.changedInstance(timeClockPunchActions2);
            timeCardDetailViewKt$TimeCardDetailView$12$1$2$1RememberedValue = composer2.rememberedValue();
            if (!zChangedInstance6) {
                timeCardDetailViewKt$TimeCardDetailView$12$1$2$1RememberedValue = new TimeCardDetailViewKt$TimeCardDetailView$12$1$2$1(timeClockPunchActions2);
                composer2.updateRememberedValue(timeCardDetailViewKt$TimeCardDetailView$12$1$2$1RememberedValue);
            } else {
                timeCardDetailViewKt$TimeCardDetailView$12$1$2$1RememberedValue = new TimeCardDetailViewKt$TimeCardDetailView$12$1$2$1(timeClockPunchActions2);
                composer2.updateRememberedValue(timeCardDetailViewKt$TimeCardDetailView$12$1$2$1RememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer2);
            Function0 function213 = (Function0) ((KFunction) timeCardDetailViewKt$TimeCardDetailView$12$1$2$1RememberedValue);
            ComposerKt.sourceInformationMarkerStart(composer2, 1070440741, str6);
            zChangedInstance7 = composer2.changedInstance(timeClockPunchActions2);
            timeCardDetailViewKt$TimeCardDetailView$12$1$3$1RememberedValue = composer2.rememberedValue();
            if (!zChangedInstance7) {
                timeCardDetailViewKt$TimeCardDetailView$12$1$3$1RememberedValue = new TimeCardDetailViewKt$TimeCardDetailView$12$1$3$1(timeClockPunchActions2);
                composer2.updateRememberedValue(timeCardDetailViewKt$TimeCardDetailView$12$1$3$1RememberedValue);
            } else {
                timeCardDetailViewKt$TimeCardDetailView$12$1$3$1RememberedValue = new TimeCardDetailViewKt$TimeCardDetailView$12$1$3$1(timeClockPunchActions2);
                composer2.updateRememberedValue(timeCardDetailViewKt$TimeCardDetailView$12$1$3$1RememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer2);
            function0 = (Function0) ((KFunction) timeCardDetailViewKt$TimeCardDetailView$12$1$3$1RememberedValue);
            ComposerKt.sourceInformationMarkerStart(composer2, 1070442242, str6);
            zChangedInstance8 = composer2.changedInstance(timeClockPunchActions2);
            timeCardDetailViewKt$TimeCardDetailView$12$1$4$1RememberedValue = composer2.rememberedValue();
            if (!zChangedInstance8) {
                timeCardDetailViewKt$TimeCardDetailView$12$1$4$1RememberedValue = new TimeCardDetailViewKt$TimeCardDetailView$12$1$4$1(timeClockPunchActions2);
                composer2.updateRememberedValue(timeCardDetailViewKt$TimeCardDetailView$12$1$4$1RememberedValue);
            } else {
                timeCardDetailViewKt$TimeCardDetailView$12$1$4$1RememberedValue = new TimeCardDetailViewKt$TimeCardDetailView$12$1$4$1(timeClockPunchActions2);
                composer2.updateRememberedValue(timeCardDetailViewKt$TimeCardDetailView$12$1$4$1RememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer2);
            Function0 function214 = (Function0) ((KFunction) timeCardDetailViewKt$TimeCardDetailView$12$1$4$1RememberedValue);
            ComposerKt.sourceInformationMarkerStart(composer2, 1070443683, str6);
            zChangedInstance9 = composer2.changedInstance(timeClockPunchActions2);
            timeCardDetailViewKt$TimeCardDetailView$12$1$5$1RememberedValue = composer2.rememberedValue();
            if (zChangedInstance9) {
                function1 = function0;
                if (timeCardDetailViewKt$TimeCardDetailView$12$1$5$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                }
                ComposerKt.sourceInformationMarkerEnd(composer2);
                Function0 function11110 = (Function0) ((KFunction) timeCardDetailViewKt$TimeCardDetailView$12$1$5$1RememberedValue);
                ComposerKt.sourceInformationMarkerStart(composer2, 1070445287, str6);
                zChangedInstance10 = composer2.changedInstance(timeClockPunchActions2);
                timeCardDetailViewKt$TimeCardDetailView$12$1$6$1RememberedValue = composer2.rememberedValue();
                if (!zChangedInstance10) {
                    timeCardDetailViewKt$TimeCardDetailView$12$1$6$1RememberedValue = new TimeCardDetailViewKt$TimeCardDetailView$12$1$6$1(timeClockPunchActions2);
                    composer2.updateRememberedValue(timeCardDetailViewKt$TimeCardDetailView$12$1$6$1RememberedValue);
                } else {
                    timeCardDetailViewKt$TimeCardDetailView$12$1$6$1RememberedValue = new TimeCardDetailViewKt$TimeCardDetailView$12$1$6$1(timeClockPunchActions2);
                    composer2.updateRememberedValue(timeCardDetailViewKt$TimeCardDetailView$12$1$6$1RememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composer2);
                function2 = (Function0) ((KFunction) timeCardDetailViewKt$TimeCardDetailView$12$1$6$1RememberedValue);
                ComposerKt.sourceInformationMarkerStart(composer2, 1070446916, str6);
                zChangedInstance11 = composer2.changedInstance(timeClockPunchActions2);
                timeCardDetailViewKt$TimeCardDetailView$12$1$7$1RememberedValue = composer2.rememberedValue();
                if (zChangedInstance11) {
                    function3 = function2;
                    if (timeCardDetailViewKt$TimeCardDetailView$12$1$7$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    composer3 = composer2;
                    str7 = str6;
                    TimeClockHomeCardViewKt.TimeClockContentSlot(timeClockContentViewModelBaseTimeCardDetailView$lambda$4, function213, function1, function214, function11110, function3, (Function0) ((KFunction) timeCardDetailViewKt$TimeCardDetailView$12$1$7$1RememberedValue), !TimeCardDetailView$lambda$2(stateCollectAsStateWithLifecycle9).getBreakPunchItems().isEmpty(), false, false, composer3, 0, 768);
                    List<TimeCardDetailCalendarDateItem> calendarDateItems13 = TimeCardDetailView$lambda$0(state2).getCalendarDateItems();
                    ComposerKt.sourceInformationMarkerStart(composer3, 1070454664, str7);
                    zChangedInstance12 = composer3.changedInstance(coroutineScope5) | composer3.changedInstance(timeCardDetailViewModel3) | composer3.changedInstance(applicationDialog3);
                    Object objRememberedValue11110 = composer3.rememberedValue();
                    if (zChangedInstance12) {
                        str8 = str7;
                        final MutableState mutableState21110 = mutableState12;
                        final ApplicationDialog applicationDialog111111 = applicationDialog3;
                        obj = new Function1() { // from class: com.cccis.cccone.views.home.timeclock.detail.TimeCardDetailViewKt$$ExternalSyntheticLambda11
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj3) {
                                return TimeCardDetailViewKt.TimeCardDetailView$lambda$35$0$7$0(mutableState21110, coroutineScope5, mutableState17, timeCardDetailViewModel3, applicationDialog111111, mutableState16, (TimeCardDetailCalendarDateItem) obj3);
                            }
                        };
                        applicationDialog4 = applicationDialog111111;
                        composer3.updateRememberedValue(obj);
                    } else {
                        str8 = str7;
                        final MutableState mutableState21111 = mutableState12;
                        final ApplicationDialog applicationDialog111112 = applicationDialog3;
                        obj = new Function1() { // from class: com.cccis.cccone.views.home.timeclock.detail.TimeCardDetailViewKt$$ExternalSyntheticLambda11
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj3) {
                                return TimeCardDetailViewKt.TimeCardDetailView$lambda$35$0$7$0(mutableState21111, coroutineScope5, mutableState17, timeCardDetailViewModel3, applicationDialog111112, mutableState16, (TimeCardDetailCalendarDateItem) obj3);
                            }
                        };
                        applicationDialog4 = applicationDialog111112;
                        composer3.updateRememberedValue(obj);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    DetailHistoryViewsKt.TimeCardDetailDateTabBarView(calendarDateItems13, (Function1) obj, null, composer3, 0, 4);
                    Modifier modifierM2047paddingqDBjuR12 = PaddingKt.m2047paddingqDBjuR0(ColumnScope.weight$default(columnScopeInstance4, SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 1.0f, false, 2, null), Dp.m9424constructorimpl(13.0f), Dp.m9424constructorimpl(20.0f), Dp.m9424constructorimpl(13.0f), Dp.m9424constructorimpl(20.0f));
                    ComposerKt.sourceInformationMarkerStart(composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy17 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                    ComposerKt.sourceInformationMarkerStart(composer3, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                    int iHashCode111 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer3, 0));
                    CompositionLocalMap currentCompositionLocalMap111 = composer3.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier111 = ComposedModifierKt.materializeModifier(composer3, modifierM2047paddingqDBjuR12);
                    constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                    ComposerKt.sourceInformationMarkerStart(composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!(composer3.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composer3.startReusableNode();
                    if (composer3.getInserting()) {
                        composer3.createNode(constructor3);
                    } else {
                        composer3.useNode();
                    }
                    Composer composerM5689constructorimpl111 = Updater.m5689constructorimpl(composer3);
                    Updater.m5697setimpl(composerM5689constructorimpl111, measurePolicyMaybeCachedBoxMeasurePolicy17, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m5697setimpl(composerM5689constructorimpl111, currentCompositionLocalMap111, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Updater.m5693initimpl(composerM5689constructorimpl111, Integer.valueOf(iHashCode111), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                    Updater.m5695reconcileimpl(composerM5689constructorimpl111, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                    Updater.m5697setimpl(composerM5689constructorimpl111, modifierMaterializeModifier111, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                    BoxScopeInstance boxScopeInstance17 = BoxScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composer3, -1424418612, "C:TimeCardDetailView.kt#4ah4c0");
                    if (TimeCardDetailView$lambda$0(state2).getError() != null) {
                        composer3.startReplaceGroup(-1569968473);
                        ComposerKt.sourceInformation(composer3, "274@13024L55,272@12895L207");
                        PunchHistoryErrorModel punchHistoryErrorModelCreateDefault13 = PunchHistoryErrorModel.INSTANCE.createDefault();
                        ComposerKt.sourceInformationMarkerStart(composer3, -1569964497, str8);
                        zChanged2 = composer3.changed(state2);
                        objRememberedValue13 = composer3.rememberedValue();
                        if (!zChanged2) {
                            final ApplicationDialog applicationDialog111113 = applicationDialog4;
                            final CoroutineScope coroutineScope11113 = coroutineScope5;
                            Function0 function11111 = new Function0() { // from class: com.cccis.cccone.views.home.timeclock.detail.TimeCardDetailViewKt$$ExternalSyntheticLambda12
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return TimeCardDetailViewKt.TimeCardDetailView$lambda$35$0$8$0$0(state2, coroutineScope11113, mutableState17, timeCardDetailViewModel, applicationDialog111113, mutableState16);
                                }
                            };
                            composer3.updateRememberedValue(function11111);
                            objRememberedValue13 = function11111;
                        } else {
                            final ApplicationDialog applicationDialog111114 = applicationDialog4;
                            final CoroutineScope coroutineScope11114 = coroutineScope5;
                            Function0 function11112 = new Function0() { // from class: com.cccis.cccone.views.home.timeclock.detail.TimeCardDetailViewKt$$ExternalSyntheticLambda12
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return TimeCardDetailViewKt.TimeCardDetailView$lambda$35$0$8$0$0(state2, coroutineScope11114, mutableState17, timeCardDetailViewModel, applicationDialog111114, mutableState16);
                                }
                            };
                            composer3.updateRememberedValue(function11112);
                            objRememberedValue13 = function11112;
                        }
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        composerStartRestartGroup = composer3;
                        DetailHistoryViewsKt.PunchHistoryErrorView(punchHistoryErrorModelCreateDefault13, (Function0) objRememberedValue13, null, composerStartRestartGroup, 0, 4);
                        composerStartRestartGroup.endReplaceGroup();
                    } else {
                        composerStartRestartGroup = composer3;
                        if (TimeCardDetailView$lambda$0(state2).getPunchHistoryItems().isEmpty()) {
                            composerStartRestartGroup.startReplaceGroup(-1569960084);
                            ComposerKt.sourceInformation(composerStartRestartGroup, "276@13160L116");
                            DetailHistoryViewsKt.PunchHistoryEmptyView(PunchHistoryEmptyModel.INSTANCE.createDefault(), null, composerStartRestartGroup, 0, 2);
                            composerStartRestartGroup.endReplaceGroup();
                        } else {
                            composerStartRestartGroup.startReplaceGroup(-1569955399);
                            ComposerKt.sourceInformation(composerStartRestartGroup, "279@13305L161");
                            DetailHistoryViewsKt.PunchHistoryView(TimeCardDetailView$lambda$0(state2).getPunchHistoryItems(), onOpenRepairOrders, null, composerStartRestartGroup, i10 & 112, 4);
                            composerStartRestartGroup = composerStartRestartGroup;
                            composerStartRestartGroup.endReplaceGroup();
                        }
                    }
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
                    if (TimeCardDetailView$lambda$7(mutableState16)) {
                        composerStartRestartGroup.startReplaceGroup(2060961200);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "287@13550L30");
                        TimeCardDetailLoadingOverlay(composerStartRestartGroup, 0);
                        composerStartRestartGroup.endReplaceGroup();
                    } else {
                        composerStartRestartGroup.startReplaceGroup(2061013094);
                        composerStartRestartGroup.endReplaceGroup();
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    composerStartRestartGroup.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    str3 = str4;
                } else {
                    function3 = function2;
                }
                timeCardDetailViewKt$TimeCardDetailView$12$1$7$1RememberedValue = new TimeCardDetailViewKt$TimeCardDetailView$12$1$7$1(timeClockPunchActions2);
                composer2.updateRememberedValue(timeCardDetailViewKt$TimeCardDetailView$12$1$7$1RememberedValue);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer3 = composer2;
                str7 = str6;
                TimeClockHomeCardViewKt.TimeClockContentSlot(timeClockContentViewModelBaseTimeCardDetailView$lambda$4, function213, function1, function214, function11110, function3, (Function0) ((KFunction) timeCardDetailViewKt$TimeCardDetailView$12$1$7$1RememberedValue), !TimeCardDetailView$lambda$2(stateCollectAsStateWithLifecycle9).getBreakPunchItems().isEmpty(), false, false, composer3, 0, 768);
                List<TimeCardDetailCalendarDateItem> calendarDateItems14 = TimeCardDetailView$lambda$0(state2).getCalendarDateItems();
                ComposerKt.sourceInformationMarkerStart(composer3, 1070454664, str7);
                zChangedInstance12 = composer3.changedInstance(coroutineScope5) | composer3.changedInstance(timeCardDetailViewModel3) | composer3.changedInstance(applicationDialog3);
                Object objRememberedValue11111 = composer3.rememberedValue();
                if (zChangedInstance12) {
                    str8 = str7;
                    final MutableState mutableState21112 = mutableState12;
                    final ApplicationDialog applicationDialog111115 = applicationDialog3;
                    obj = new Function1() { // from class: com.cccis.cccone.views.home.timeclock.detail.TimeCardDetailViewKt$$ExternalSyntheticLambda11
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj3) {
                            return TimeCardDetailViewKt.TimeCardDetailView$lambda$35$0$7$0(mutableState21112, coroutineScope5, mutableState17, timeCardDetailViewModel3, applicationDialog111115, mutableState16, (TimeCardDetailCalendarDateItem) obj3);
                        }
                    };
                    applicationDialog4 = applicationDialog111115;
                    composer3.updateRememberedValue(obj);
                } else {
                    str8 = str7;
                    final MutableState mutableState21113 = mutableState12;
                    final ApplicationDialog applicationDialog111116 = applicationDialog3;
                    obj = new Function1() { // from class: com.cccis.cccone.views.home.timeclock.detail.TimeCardDetailViewKt$$ExternalSyntheticLambda11
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj3) {
                            return TimeCardDetailViewKt.TimeCardDetailView$lambda$35$0$7$0(mutableState21113, coroutineScope5, mutableState17, timeCardDetailViewModel3, applicationDialog111116, mutableState16, (TimeCardDetailCalendarDateItem) obj3);
                        }
                    };
                    applicationDialog4 = applicationDialog111116;
                    composer3.updateRememberedValue(obj);
                }
                ComposerKt.sourceInformationMarkerEnd(composer3);
                DetailHistoryViewsKt.TimeCardDetailDateTabBarView(calendarDateItems14, (Function1) obj, null, composer3, 0, 4);
                Modifier modifierM2047paddingqDBjuR13 = PaddingKt.m2047paddingqDBjuR0(ColumnScope.weight$default(columnScopeInstance4, SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 1.0f, false, 2, null), Dp.m9424constructorimpl(13.0f), Dp.m9424constructorimpl(20.0f), Dp.m9424constructorimpl(13.0f), Dp.m9424constructorimpl(20.0f));
                ComposerKt.sourceInformationMarkerStart(composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy18 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                ComposerKt.sourceInformationMarkerStart(composer3, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                int iHashCode112 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer3, 0));
                CompositionLocalMap currentCompositionLocalMap112 = composer3.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier112 = ComposedModifierKt.materializeModifier(composer3, modifierM2047paddingqDBjuR13);
                constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                ComposerKt.sourceInformationMarkerStart(composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!(composer3.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composer3.startReusableNode();
                if (composer3.getInserting()) {
                    composer3.createNode(constructor3);
                } else {
                    composer3.useNode();
                }
                Composer composerM5689constructorimpl112 = Updater.m5689constructorimpl(composer3);
                Updater.m5697setimpl(composerM5689constructorimpl112, measurePolicyMaybeCachedBoxMeasurePolicy18, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m5697setimpl(composerM5689constructorimpl112, currentCompositionLocalMap112, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m5693initimpl(composerM5689constructorimpl112, Integer.valueOf(iHashCode112), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m5695reconcileimpl(composerM5689constructorimpl112, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m5697setimpl(composerM5689constructorimpl112, modifierMaterializeModifier112, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance18 = BoxScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composer3, -1424418612, "C:TimeCardDetailView.kt#4ah4c0");
                if (TimeCardDetailView$lambda$0(state2).getError() != null) {
                    composer3.startReplaceGroup(-1569968473);
                    ComposerKt.sourceInformation(composer3, "274@13024L55,272@12895L207");
                    PunchHistoryErrorModel punchHistoryErrorModelCreateDefault14 = PunchHistoryErrorModel.INSTANCE.createDefault();
                    ComposerKt.sourceInformationMarkerStart(composer3, -1569964497, str8);
                    zChanged2 = composer3.changed(state2);
                    objRememberedValue13 = composer3.rememberedValue();
                    if (!zChanged2) {
                        final ApplicationDialog applicationDialog111117 = applicationDialog4;
                        final CoroutineScope coroutineScope11115 = coroutineScope5;
                        Function0 function11113 = new Function0() { // from class: com.cccis.cccone.views.home.timeclock.detail.TimeCardDetailViewKt$$ExternalSyntheticLambda12
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return TimeCardDetailViewKt.TimeCardDetailView$lambda$35$0$8$0$0(state2, coroutineScope11115, mutableState17, timeCardDetailViewModel, applicationDialog111117, mutableState16);
                            }
                        };
                        composer3.updateRememberedValue(function11113);
                        objRememberedValue13 = function11113;
                    } else {
                        final ApplicationDialog applicationDialog111118 = applicationDialog4;
                        final CoroutineScope coroutineScope11116 = coroutineScope5;
                        Function0 function11114 = new Function0() { // from class: com.cccis.cccone.views.home.timeclock.detail.TimeCardDetailViewKt$$ExternalSyntheticLambda12
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return TimeCardDetailViewKt.TimeCardDetailView$lambda$35$0$8$0$0(state2, coroutineScope11116, mutableState17, timeCardDetailViewModel, applicationDialog111118, mutableState16);
                            }
                        };
                        composer3.updateRememberedValue(function11114);
                        objRememberedValue13 = function11114;
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    composerStartRestartGroup = composer3;
                    DetailHistoryViewsKt.PunchHistoryErrorView(punchHistoryErrorModelCreateDefault14, (Function0) objRememberedValue13, null, composerStartRestartGroup, 0, 4);
                    composerStartRestartGroup.endReplaceGroup();
                } else {
                    composerStartRestartGroup = composer3;
                    if (TimeCardDetailView$lambda$0(state2).getPunchHistoryItems().isEmpty()) {
                        composerStartRestartGroup.startReplaceGroup(-1569960084);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "276@13160L116");
                        DetailHistoryViewsKt.PunchHistoryEmptyView(PunchHistoryEmptyModel.INSTANCE.createDefault(), null, composerStartRestartGroup, 0, 2);
                        composerStartRestartGroup.endReplaceGroup();
                    } else {
                        composerStartRestartGroup.startReplaceGroup(-1569955399);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "279@13305L161");
                        DetailHistoryViewsKt.PunchHistoryView(TimeCardDetailView$lambda$0(state2).getPunchHistoryItems(), onOpenRepairOrders, null, composerStartRestartGroup, i10 & 112, 4);
                        composerStartRestartGroup = composerStartRestartGroup;
                        composerStartRestartGroup.endReplaceGroup();
                    }
                }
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
                if (TimeCardDetailView$lambda$7(mutableState16)) {
                    composerStartRestartGroup.startReplaceGroup(2060961200);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "287@13550L30");
                    TimeCardDetailLoadingOverlay(composerStartRestartGroup, 0);
                    composerStartRestartGroup.endReplaceGroup();
                } else {
                    composerStartRestartGroup.startReplaceGroup(2061013094);
                    composerStartRestartGroup.endReplaceGroup();
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composerStartRestartGroup.endNode();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                str3 = str4;
            } else {
                function1 = function0;
            }
            timeCardDetailViewKt$TimeCardDetailView$12$1$5$1RememberedValue = new TimeCardDetailViewKt$TimeCardDetailView$12$1$5$1(timeClockPunchActions2);
            composer2.updateRememberedValue(timeCardDetailViewKt$TimeCardDetailView$12$1$5$1RememberedValue);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            Function0 function11115 = (Function0) ((KFunction) timeCardDetailViewKt$TimeCardDetailView$12$1$5$1RememberedValue);
            ComposerKt.sourceInformationMarkerStart(composer2, 1070445287, str6);
            zChangedInstance10 = composer2.changedInstance(timeClockPunchActions2);
            timeCardDetailViewKt$TimeCardDetailView$12$1$6$1RememberedValue = composer2.rememberedValue();
            if (!zChangedInstance10) {
                timeCardDetailViewKt$TimeCardDetailView$12$1$6$1RememberedValue = new TimeCardDetailViewKt$TimeCardDetailView$12$1$6$1(timeClockPunchActions2);
                composer2.updateRememberedValue(timeCardDetailViewKt$TimeCardDetailView$12$1$6$1RememberedValue);
            } else {
                timeCardDetailViewKt$TimeCardDetailView$12$1$6$1RememberedValue = new TimeCardDetailViewKt$TimeCardDetailView$12$1$6$1(timeClockPunchActions2);
                composer2.updateRememberedValue(timeCardDetailViewKt$TimeCardDetailView$12$1$6$1RememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer2);
            function2 = (Function0) ((KFunction) timeCardDetailViewKt$TimeCardDetailView$12$1$6$1RememberedValue);
            ComposerKt.sourceInformationMarkerStart(composer2, 1070446916, str6);
            zChangedInstance11 = composer2.changedInstance(timeClockPunchActions2);
            timeCardDetailViewKt$TimeCardDetailView$12$1$7$1RememberedValue = composer2.rememberedValue();
            if (zChangedInstance11) {
                function3 = function2;
                if (timeCardDetailViewKt$TimeCardDetailView$12$1$7$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                }
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer3 = composer2;
                str7 = str6;
                TimeClockHomeCardViewKt.TimeClockContentSlot(timeClockContentViewModelBaseTimeCardDetailView$lambda$4, function213, function1, function214, function11115, function3, (Function0) ((KFunction) timeCardDetailViewKt$TimeCardDetailView$12$1$7$1RememberedValue), !TimeCardDetailView$lambda$2(stateCollectAsStateWithLifecycle9).getBreakPunchItems().isEmpty(), false, false, composer3, 0, 768);
                List<TimeCardDetailCalendarDateItem> calendarDateItems15 = TimeCardDetailView$lambda$0(state2).getCalendarDateItems();
                ComposerKt.sourceInformationMarkerStart(composer3, 1070454664, str7);
                zChangedInstance12 = composer3.changedInstance(coroutineScope5) | composer3.changedInstance(timeCardDetailViewModel3) | composer3.changedInstance(applicationDialog3);
                Object objRememberedValue11112 = composer3.rememberedValue();
                if (zChangedInstance12) {
                    str8 = str7;
                    final MutableState mutableState21114 = mutableState12;
                    final ApplicationDialog applicationDialog111119 = applicationDialog3;
                    obj = new Function1() { // from class: com.cccis.cccone.views.home.timeclock.detail.TimeCardDetailViewKt$$ExternalSyntheticLambda11
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj3) {
                            return TimeCardDetailViewKt.TimeCardDetailView$lambda$35$0$7$0(mutableState21114, coroutineScope5, mutableState17, timeCardDetailViewModel3, applicationDialog111119, mutableState16, (TimeCardDetailCalendarDateItem) obj3);
                        }
                    };
                    applicationDialog4 = applicationDialog111119;
                    composer3.updateRememberedValue(obj);
                } else {
                    str8 = str7;
                    final MutableState mutableState21115 = mutableState12;
                    final ApplicationDialog applicationDialog1111110 = applicationDialog3;
                    obj = new Function1() { // from class: com.cccis.cccone.views.home.timeclock.detail.TimeCardDetailViewKt$$ExternalSyntheticLambda11
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj3) {
                            return TimeCardDetailViewKt.TimeCardDetailView$lambda$35$0$7$0(mutableState21115, coroutineScope5, mutableState17, timeCardDetailViewModel3, applicationDialog1111110, mutableState16, (TimeCardDetailCalendarDateItem) obj3);
                        }
                    };
                    applicationDialog4 = applicationDialog1111110;
                    composer3.updateRememberedValue(obj);
                }
                ComposerKt.sourceInformationMarkerEnd(composer3);
                DetailHistoryViewsKt.TimeCardDetailDateTabBarView(calendarDateItems15, (Function1) obj, null, composer3, 0, 4);
                Modifier modifierM2047paddingqDBjuR14 = PaddingKt.m2047paddingqDBjuR0(ColumnScope.weight$default(columnScopeInstance4, SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 1.0f, false, 2, null), Dp.m9424constructorimpl(13.0f), Dp.m9424constructorimpl(20.0f), Dp.m9424constructorimpl(13.0f), Dp.m9424constructorimpl(20.0f));
                ComposerKt.sourceInformationMarkerStart(composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy19 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                ComposerKt.sourceInformationMarkerStart(composer3, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                int iHashCode113 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer3, 0));
                CompositionLocalMap currentCompositionLocalMap113 = composer3.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier113 = ComposedModifierKt.materializeModifier(composer3, modifierM2047paddingqDBjuR14);
                constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                ComposerKt.sourceInformationMarkerStart(composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!(composer3.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composer3.startReusableNode();
                if (composer3.getInserting()) {
                    composer3.createNode(constructor3);
                } else {
                    composer3.useNode();
                }
                Composer composerM5689constructorimpl113 = Updater.m5689constructorimpl(composer3);
                Updater.m5697setimpl(composerM5689constructorimpl113, measurePolicyMaybeCachedBoxMeasurePolicy19, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m5697setimpl(composerM5689constructorimpl113, currentCompositionLocalMap113, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m5693initimpl(composerM5689constructorimpl113, Integer.valueOf(iHashCode113), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m5695reconcileimpl(composerM5689constructorimpl113, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m5697setimpl(composerM5689constructorimpl113, modifierMaterializeModifier113, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance19 = BoxScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composer3, -1424418612, "C:TimeCardDetailView.kt#4ah4c0");
                if (TimeCardDetailView$lambda$0(state2).getError() != null) {
                    composer3.startReplaceGroup(-1569968473);
                    ComposerKt.sourceInformation(composer3, "274@13024L55,272@12895L207");
                    PunchHistoryErrorModel punchHistoryErrorModelCreateDefault15 = PunchHistoryErrorModel.INSTANCE.createDefault();
                    ComposerKt.sourceInformationMarkerStart(composer3, -1569964497, str8);
                    zChanged2 = composer3.changed(state2);
                    objRememberedValue13 = composer3.rememberedValue();
                    if (!zChanged2) {
                        final ApplicationDialog applicationDialog1111111 = applicationDialog4;
                        final CoroutineScope coroutineScope11117 = coroutineScope5;
                        Function0 function11116 = new Function0() { // from class: com.cccis.cccone.views.home.timeclock.detail.TimeCardDetailViewKt$$ExternalSyntheticLambda12
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return TimeCardDetailViewKt.TimeCardDetailView$lambda$35$0$8$0$0(state2, coroutineScope11117, mutableState17, timeCardDetailViewModel, applicationDialog1111111, mutableState16);
                            }
                        };
                        composer3.updateRememberedValue(function11116);
                        objRememberedValue13 = function11116;
                    } else {
                        final ApplicationDialog applicationDialog1111112 = applicationDialog4;
                        final CoroutineScope coroutineScope11118 = coroutineScope5;
                        Function0 function11117 = new Function0() { // from class: com.cccis.cccone.views.home.timeclock.detail.TimeCardDetailViewKt$$ExternalSyntheticLambda12
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return TimeCardDetailViewKt.TimeCardDetailView$lambda$35$0$8$0$0(state2, coroutineScope11118, mutableState17, timeCardDetailViewModel, applicationDialog1111112, mutableState16);
                            }
                        };
                        composer3.updateRememberedValue(function11117);
                        objRememberedValue13 = function11117;
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    composerStartRestartGroup = composer3;
                    DetailHistoryViewsKt.PunchHistoryErrorView(punchHistoryErrorModelCreateDefault15, (Function0) objRememberedValue13, null, composerStartRestartGroup, 0, 4);
                    composerStartRestartGroup.endReplaceGroup();
                } else {
                    composerStartRestartGroup = composer3;
                    if (TimeCardDetailView$lambda$0(state2).getPunchHistoryItems().isEmpty()) {
                        composerStartRestartGroup.startReplaceGroup(-1569960084);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "276@13160L116");
                        DetailHistoryViewsKt.PunchHistoryEmptyView(PunchHistoryEmptyModel.INSTANCE.createDefault(), null, composerStartRestartGroup, 0, 2);
                        composerStartRestartGroup.endReplaceGroup();
                    } else {
                        composerStartRestartGroup.startReplaceGroup(-1569955399);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "279@13305L161");
                        DetailHistoryViewsKt.PunchHistoryView(TimeCardDetailView$lambda$0(state2).getPunchHistoryItems(), onOpenRepairOrders, null, composerStartRestartGroup, i10 & 112, 4);
                        composerStartRestartGroup = composerStartRestartGroup;
                        composerStartRestartGroup.endReplaceGroup();
                    }
                }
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
                if (TimeCardDetailView$lambda$7(mutableState16)) {
                    composerStartRestartGroup.startReplaceGroup(2060961200);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "287@13550L30");
                    TimeCardDetailLoadingOverlay(composerStartRestartGroup, 0);
                    composerStartRestartGroup.endReplaceGroup();
                } else {
                    composerStartRestartGroup.startReplaceGroup(2061013094);
                    composerStartRestartGroup.endReplaceGroup();
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composerStartRestartGroup.endNode();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                str3 = str4;
            } else {
                function3 = function2;
            }
            timeCardDetailViewKt$TimeCardDetailView$12$1$7$1RememberedValue = new TimeCardDetailViewKt$TimeCardDetailView$12$1$7$1(timeClockPunchActions2);
            composer2.updateRememberedValue(timeCardDetailViewKt$TimeCardDetailView$12$1$7$1RememberedValue);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer3 = composer2;
            str7 = str6;
            TimeClockHomeCardViewKt.TimeClockContentSlot(timeClockContentViewModelBaseTimeCardDetailView$lambda$4, function213, function1, function214, function11115, function3, (Function0) ((KFunction) timeCardDetailViewKt$TimeCardDetailView$12$1$7$1RememberedValue), !TimeCardDetailView$lambda$2(stateCollectAsStateWithLifecycle9).getBreakPunchItems().isEmpty(), false, false, composer3, 0, 768);
            List<TimeCardDetailCalendarDateItem> calendarDateItems16 = TimeCardDetailView$lambda$0(state2).getCalendarDateItems();
            ComposerKt.sourceInformationMarkerStart(composer3, 1070454664, str7);
            zChangedInstance12 = composer3.changedInstance(coroutineScope5) | composer3.changedInstance(timeCardDetailViewModel3) | composer3.changedInstance(applicationDialog3);
            Object objRememberedValue11113 = composer3.rememberedValue();
            if (zChangedInstance12) {
                str8 = str7;
                final MutableState mutableState21116 = mutableState12;
                final ApplicationDialog applicationDialog1111113 = applicationDialog3;
                obj = new Function1() { // from class: com.cccis.cccone.views.home.timeclock.detail.TimeCardDetailViewKt$$ExternalSyntheticLambda11
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj3) {
                        return TimeCardDetailViewKt.TimeCardDetailView$lambda$35$0$7$0(mutableState21116, coroutineScope5, mutableState17, timeCardDetailViewModel3, applicationDialog1111113, mutableState16, (TimeCardDetailCalendarDateItem) obj3);
                    }
                };
                applicationDialog4 = applicationDialog1111113;
                composer3.updateRememberedValue(obj);
            } else {
                str8 = str7;
                final MutableState mutableState21117 = mutableState12;
                final ApplicationDialog applicationDialog1111114 = applicationDialog3;
                obj = new Function1() { // from class: com.cccis.cccone.views.home.timeclock.detail.TimeCardDetailViewKt$$ExternalSyntheticLambda11
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj3) {
                        return TimeCardDetailViewKt.TimeCardDetailView$lambda$35$0$7$0(mutableState21117, coroutineScope5, mutableState17, timeCardDetailViewModel3, applicationDialog1111114, mutableState16, (TimeCardDetailCalendarDateItem) obj3);
                    }
                };
                applicationDialog4 = applicationDialog1111114;
                composer3.updateRememberedValue(obj);
            }
            ComposerKt.sourceInformationMarkerEnd(composer3);
            DetailHistoryViewsKt.TimeCardDetailDateTabBarView(calendarDateItems16, (Function1) obj, null, composer3, 0, 4);
            Modifier modifierM2047paddingqDBjuR15 = PaddingKt.m2047paddingqDBjuR0(ColumnScope.weight$default(columnScopeInstance4, SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 1.0f, false, 2, null), Dp.m9424constructorimpl(13.0f), Dp.m9424constructorimpl(20.0f), Dp.m9424constructorimpl(13.0f), Dp.m9424constructorimpl(20.0f));
            ComposerKt.sourceInformationMarkerStart(composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy110 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
            ComposerKt.sourceInformationMarkerStart(composer3, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode114 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer3, 0));
            CompositionLocalMap currentCompositionLocalMap114 = composer3.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier114 = ComposedModifierKt.materializeModifier(composer3, modifierM2047paddingqDBjuR15);
            constructor3 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(composer3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer3.startReusableNode();
            if (composer3.getInserting()) {
                composer3.createNode(constructor3);
            } else {
                composer3.useNode();
            }
            Composer composerM5689constructorimpl114 = Updater.m5689constructorimpl(composer3);
            Updater.m5697setimpl(composerM5689constructorimpl114, measurePolicyMaybeCachedBoxMeasurePolicy110, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5697setimpl(composerM5689constructorimpl114, currentCompositionLocalMap114, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m5693initimpl(composerM5689constructorimpl114, Integer.valueOf(iHashCode114), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m5695reconcileimpl(composerM5689constructorimpl114, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m5697setimpl(composerM5689constructorimpl114, modifierMaterializeModifier114, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance110 = BoxScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer3, -1424418612, "C:TimeCardDetailView.kt#4ah4c0");
            if (TimeCardDetailView$lambda$0(state2).getError() != null) {
                composer3.startReplaceGroup(-1569968473);
                ComposerKt.sourceInformation(composer3, "274@13024L55,272@12895L207");
                PunchHistoryErrorModel punchHistoryErrorModelCreateDefault16 = PunchHistoryErrorModel.INSTANCE.createDefault();
                ComposerKt.sourceInformationMarkerStart(composer3, -1569964497, str8);
                zChanged2 = composer3.changed(state2);
                objRememberedValue13 = composer3.rememberedValue();
                if (!zChanged2) {
                    final ApplicationDialog applicationDialog1111115 = applicationDialog4;
                    final CoroutineScope coroutineScope11119 = coroutineScope5;
                    Function0 function11118 = new Function0() { // from class: com.cccis.cccone.views.home.timeclock.detail.TimeCardDetailViewKt$$ExternalSyntheticLambda12
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return TimeCardDetailViewKt.TimeCardDetailView$lambda$35$0$8$0$0(state2, coroutineScope11119, mutableState17, timeCardDetailViewModel, applicationDialog1111115, mutableState16);
                        }
                    };
                    composer3.updateRememberedValue(function11118);
                    objRememberedValue13 = function11118;
                } else {
                    final ApplicationDialog applicationDialog1111116 = applicationDialog4;
                    final CoroutineScope coroutineScope111110 = coroutineScope5;
                    Function0 function11119 = new Function0() { // from class: com.cccis.cccone.views.home.timeclock.detail.TimeCardDetailViewKt$$ExternalSyntheticLambda12
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return TimeCardDetailViewKt.TimeCardDetailView$lambda$35$0$8$0$0(state2, coroutineScope111110, mutableState17, timeCardDetailViewModel, applicationDialog1111116, mutableState16);
                        }
                    };
                    composer3.updateRememberedValue(function11119);
                    objRememberedValue13 = function11119;
                }
                ComposerKt.sourceInformationMarkerEnd(composer3);
                composerStartRestartGroup = composer3;
                DetailHistoryViewsKt.PunchHistoryErrorView(punchHistoryErrorModelCreateDefault16, (Function0) objRememberedValue13, null, composerStartRestartGroup, 0, 4);
                composerStartRestartGroup.endReplaceGroup();
            } else {
                composerStartRestartGroup = composer3;
                if (TimeCardDetailView$lambda$0(state2).getPunchHistoryItems().isEmpty()) {
                    composerStartRestartGroup.startReplaceGroup(-1569960084);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "276@13160L116");
                    DetailHistoryViewsKt.PunchHistoryEmptyView(PunchHistoryEmptyModel.INSTANCE.createDefault(), null, composerStartRestartGroup, 0, 2);
                    composerStartRestartGroup.endReplaceGroup();
                } else {
                    composerStartRestartGroup.startReplaceGroup(-1569955399);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "279@13305L161");
                    DetailHistoryViewsKt.PunchHistoryView(TimeCardDetailView$lambda$0(state2).getPunchHistoryItems(), onOpenRepairOrders, null, composerStartRestartGroup, i10 & 112, 4);
                    composerStartRestartGroup = composerStartRestartGroup;
                    composerStartRestartGroup.endReplaceGroup();
                }
            }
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
            if (TimeCardDetailView$lambda$7(mutableState16)) {
                composerStartRestartGroup.startReplaceGroup(2060961200);
                ComposerKt.sourceInformation(composerStartRestartGroup, "287@13550L30");
                TimeCardDetailLoadingOverlay(composerStartRestartGroup, 0);
                composerStartRestartGroup.endReplaceGroup();
            } else {
                composerStartRestartGroup.startReplaceGroup(2061013094);
                composerStartRestartGroup.endReplaceGroup();
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composerStartRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            str3 = str4;
        }
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final LocalDateTime localDateTime15 = localDateTime2;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.home.timeclock.detail.TimeCardDetailViewKt$$ExternalSyntheticLambda13
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj3, Object obj4) {
                    return TimeCardDetailViewKt.TimeCardDetailView$lambda$36(timeCardDetailViewModel, timeClockHomeCardViewModel, onDismiss, onOpenRepairOrders, localDateTime15, str3, i, i2, (Composer) obj3, ((Integer) obj4).intValue());
                }
            });
        }
    }

    private static final Job TimeCardDetailView$lambda$4(MutableState<Job> mutableState) {
        return mutableState.getValue();
    }

    private static final boolean TimeCardDetailView$lambda$7(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void TimeCardDetailView$lambda$8(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final boolean TimeCardDetailView$lambda$10(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    private static final void TimeCardDetailView$lambda$11(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String TimeCardDetailView$lambda$13(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LocalDateTime TimeCardDetailView$lambda$16(MutableState<LocalDateTime> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void TimeCardDetailView$onDateSelected(CoroutineScope coroutineScope, MutableState<Job> mutableState, TimeCardDetailViewModel timeCardDetailViewModel, ApplicationDialog applicationDialog, MutableState<Boolean> mutableState2, LocalDateTime localDateTime) {
        Job jobTimeCardDetailView$lambda$4 = TimeCardDetailView$lambda$4(mutableState);
        if (jobTimeCardDetailView$lambda$4 == null || !jobTimeCardDetailView$lambda$4.isActive()) {
            mutableState.setValue(BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new TimeCardDetailViewKt$TimeCardDetailView$onDateSelected$1(timeCardDetailViewModel, localDateTime, applicationDialog, mutableState2, null), 3, null));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MutableState TimeCardDetailView$lambda$19$0() {
        return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean TimeCardDetailView$lambda$20(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void TimeCardDetailView$lambda$21(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MutableState TimeCardDetailView$lambda$24$0() {
        return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean TimeCardDetailView$lambda$25(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void TimeCardDetailView$lambda$26(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LifecyclePauseOrDisposeEffectResult TimeCardDetailView$lambda$28$0(TimeClockHomeCardViewModel timeClockHomeCardViewModel, final LifecycleResumePauseEffectScope LifecycleResumeEffect) {
        Intrinsics.checkNotNullParameter(LifecycleResumeEffect, "$this$LifecycleResumeEffect");
        if (shouldRefreshClockedInContent(timeClockHomeCardViewModel.getContentViewModel().getValue())) {
            timeClockHomeCardViewModel.refreshContentViewModel();
        }
        return new LifecyclePauseOrDisposeEffectResult() { // from class: com.cccis.cccone.views.home.timeclock.detail.TimeCardDetailViewKt$TimeCardDetailView$lambda$28$0$$inlined$onPauseOrDispose$1
            @Override // androidx.lifecycle.compose.LifecyclePauseOrDisposeEffectResult
            public void runPauseOrOnDisposeEffect() {
                LifecycleResumePauseEffectScope lifecycleResumePauseEffectScope = LifecycleResumeEffect;
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TimeCardDetailView$lambda$29$0(TimeClockPunchActions timeClockPunchActions) {
        timeClockPunchActions.setSelectPunchTypeViewModel(null);
        return Unit.INSTANCE;
    }

    static final Unit TimeCardDetailView$lambda$30(SelectPunchTypeViewModel selectPunchTypeViewModel, TimeClockPunchActions timeClockPunchActions, ColumnScope CCCModalSheet, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(CCCModalSheet, "$this$CCCModalSheet");
        ComposerKt.sourceInformation(composer, "C207@10464L71:TimeCardDetailView.kt#4ah4c0");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(76053841, i, -1, "com.cccis.cccone.views.home.timeclock.detail.TimeCardDetailView.<anonymous> (TimeCardDetailView.kt:207)");
            }
            TimeClockPunchFlowHostKt.TimeClockPunchFlowHost(selectPunchTypeViewModel, timeClockPunchActions, composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TimeCardDetailView$lambda$31$0$0(TimeClockPunchActions timeClockPunchActions) {
        timeClockPunchActions.setConfirmationModel(null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TimeCardDetailView$lambda$32$0$0(TimeClockPunchActions timeClockPunchActions) {
        timeClockPunchActions.setPunchValidationError(null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TimeCardDetailView$lambda$33$0(MutableState mutableState) {
        TimeCardDetailView$lambda$11(mutableState, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TimeCardDetailView$lambda$34$0(MutableState mutableState, MutableState mutableState2, CoroutineScope coroutineScope, MutableState mutableState3, TimeCardDetailViewModel timeCardDetailViewModel, ApplicationDialog applicationDialog, MutableState mutableState4, LocalDateTime selectedDate) {
        Intrinsics.checkNotNullParameter(selectedDate, "selectedDate");
        TimeCardDetailView$lambda$11(mutableState, false);
        mutableState2.setValue(null);
        TimeCardDetailView$onDateSelected(coroutineScope, mutableState3, timeCardDetailViewModel, applicationDialog, mutableState4, selectedDate);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TimeCardDetailView$lambda$35$0$0$0(MutableState mutableState) {
        TimeCardDetailView$lambda$11(mutableState, true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TimeCardDetailView$lambda$35$0$7$0(MutableState mutableState, CoroutineScope coroutineScope, MutableState mutableState2, TimeCardDetailViewModel timeCardDetailViewModel, ApplicationDialog applicationDialog, MutableState mutableState3, TimeCardDetailCalendarDateItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        mutableState.setValue(null);
        TimeCardDetailView$onDateSelected(coroutineScope, mutableState2, timeCardDetailViewModel, applicationDialog, mutableState3, item.getDate());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TimeCardDetailView$lambda$35$0$8$0$0(State state, CoroutineScope coroutineScope, MutableState mutableState, TimeCardDetailViewModel timeCardDetailViewModel, ApplicationDialog applicationDialog, MutableState mutableState2) {
        LocalDateTime date;
        TimeCardDetailCalendarDateItem selectedDateItem = TimeCardDetailView$lambda$0(state).getSelectedDateItem();
        if (selectedDateItem != null && (date = selectedDateItem.getDate()) != null) {
            TimeCardDetailView$onDateSelected(coroutineScope, mutableState, timeCardDetailViewModel, applicationDialog, mutableState2, date);
        }
        return Unit.INSTANCE;
    }

    public static final void ROPunchHistoryDetailView(final ROPunchHistoryDetailViewModel viewModel, final Function0<Unit> onDismiss, Composer composer, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
        Composer composerStartRestartGroup = composer.startRestartGroup(-139900460);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(ROPunchHistoryDetailView)N(viewModel,onDismiss)297@13761L29,298@13795L964:TimeCardDetailView.kt#4ah4c0");
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(viewModel) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(onDismiss) ? 32 : 16;
        }
        if (!composerStartRestartGroup.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-139900460, i2, -1, "com.cccis.cccone.views.home.timeclock.detail.ROPunchHistoryDetailView (TimeCardDetailView.kt:296)");
            }
            final State stateCollectAsStateWithLifecycle = FlowExtKt.collectAsStateWithLifecycle(viewModel.getModel(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, composerStartRestartGroup, 0, 7);
            Modifier modifierM1455backgroundbw27NRU$default = BackgroundKt.m1455backgroundbw27NRU$default(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), Color.INSTANCE.m6624getWhite0d7_KjU(), null, 2, null);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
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
            Updater.m5697setimpl(composerM5689constructorimpl, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5697setimpl(composerM5689constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m5693initimpl(composerM5689constructorimpl, Integer.valueOf(iHashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m5695reconcileimpl(composerM5689constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m5697setimpl(composerM5689constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1485054480, "C303@13912L478,318@14399L66,319@14520L233,319@14474L279:TimeCardDetailView.kt#4ah4c0");
            Modifier modifierM2048paddingqDBjuR0$default = PaddingKt.m2048paddingqDBjuR0$default(SizeKt.m2076height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m9424constructorimpl(56.0f)), Dp.m9424constructorimpl(4.0f), 0.0f, Dp.m9424constructorimpl(16.0f), 0.0f, 10, null);
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically, composerStartRestartGroup, 48);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM2048paddingqDBjuR0$default);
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
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1621249540, "C310@14139L63,311@14215L165:TimeCardDetailView.kt#4ah4c0");
            TimeCardDetailBackButton(onDismiss, null, false, composerStartRestartGroup, ((i2 >> 3) & 14) | 384, 2);
            TextKt.m4297TextNvy7gAk(ROPunchHistoryDetailView$lambda$0(stateCollectAsStateWithLifecycle).getTitle(), null, ColorKt.getPrimaryText(), null, TextUnitKt.getSp(18), null, FontWeight.INSTANCE.getSemiBold(), null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composerStartRestartGroup, 1597824, 0, 262058);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composerStartRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            DividerKt.m3624HorizontalDivider9IZ8Weo(Modifier.INSTANCE, Dp.m9424constructorimpl(1.0f), ColorKt.getDividerGrey(), composerStartRestartGroup, PaddleTextPredictor.VOCAB_SIZE, 0);
            Modifier modifierFillMaxSize$default = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -90623501, "CC(remember):TimeCardDetailView.kt#9igjgp");
            boolean zChanged = composerStartRestartGroup.changed(stateCollectAsStateWithLifecycle);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function1() { // from class: com.cccis.cccone.views.home.timeclock.detail.TimeCardDetailViewKt$$ExternalSyntheticLambda7
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return TimeCardDetailViewKt.ROPunchHistoryDetailView$lambda$1$1$0(stateCollectAsStateWithLifecycle, (LazyListScope) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            LazyDslKt.LazyColumn(modifierFillMaxSize$default, null, null, false, null, null, null, false, null, (Function1) objRememberedValue, composerStartRestartGroup, 6, TypedValues.PositionType.TYPE_POSITION_TYPE);
            composerStartRestartGroup = composerStartRestartGroup;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composerStartRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.home.timeclock.detail.TimeCardDetailViewKt$$ExternalSyntheticLambda8
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return TimeCardDetailViewKt.ROPunchHistoryDetailView$lambda$2(viewModel, onDismiss, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ROPunchHistoryDetailView$lambda$1$1$0(State state, LazyListScope LazyColumn) {
        Intrinsics.checkNotNullParameter(LazyColumn, "$this$LazyColumn");
        final List<ROPunchHistoryDetailItemModel> items = ROPunchHistoryDetailView$lambda$0(state).getItems();
        final Function1 function1 = new Function1() { // from class: com.cccis.cccone.views.home.timeclock.detail.TimeCardDetailViewKt$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TimeCardDetailViewKt.ROPunchHistoryDetailView$lambda$1$1$0$0((ROPunchHistoryDetailItemModel) obj);
            }
        };
        final TimeCardDetailViewKt$ROPunchHistoryDetailView$lambda$1$1$0$$inlined$items$default$1 timeCardDetailViewKt$ROPunchHistoryDetailView$lambda$1$1$0$$inlined$items$default$1 = new Function1() { // from class: com.cccis.cccone.views.home.timeclock.detail.TimeCardDetailViewKt$ROPunchHistoryDetailView$lambda$1$1$0$$inlined$items$default$1
            @Override // kotlin.jvm.functions.Function1
            public final Void invoke(ROPunchHistoryDetailItemModel rOPunchHistoryDetailItemModel) {
                return null;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                return invoke((ROPunchHistoryDetailItemModel) obj);
            }
        };
        LazyColumn.items(items.size(), new Function1<Integer, Object>() { // from class: com.cccis.cccone.views.home.timeclock.detail.TimeCardDetailViewKt$ROPunchHistoryDetailView$lambda$1$1$0$$inlined$items$default$2
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Integer num) {
                return invoke(num.intValue());
            }

            public final Object invoke(int i) {
                return function1.invoke(items.get(i));
            }
        }, new Function1<Integer, Object>() { // from class: com.cccis.cccone.views.home.timeclock.detail.TimeCardDetailViewKt$ROPunchHistoryDetailView$lambda$1$1$0$$inlined$items$default$3
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Integer num) {
                return invoke(num.intValue());
            }

            public final Object invoke(int i) {
                return timeCardDetailViewKt$ROPunchHistoryDetailView$lambda$1$1$0$$inlined$items$default$1.invoke(items.get(i));
            }
        }, ComposableLambdaKt.composableLambdaInstance(802480018, true, new Function4<LazyItemScope, Integer, Composer, Integer, Unit>() { // from class: com.cccis.cccone.views.home.timeclock.detail.TimeCardDetailViewKt$ROPunchHistoryDetailView$lambda$1$1$0$$inlined$items$default$4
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
                ROPunchHistoryDetailItemModel rOPunchHistoryDetailItemModel = (ROPunchHistoryDetailItemModel) items.get(i);
                composer.startReplaceGroup(-463327349);
                ComposerKt.sourceInformation(composer, "CN(item)*321@14604L42,322@14663L66:TimeCardDetailView.kt#4ah4c0");
                DetailHistoryViewsKt.ROPunchHistoryDetailItemView(rOPunchHistoryDetailItemModel, null, composer, 0, 2);
                DividerKt.m3624HorizontalDivider9IZ8Weo(Modifier.INSTANCE, Dp.m9424constructorimpl(1.0f), ColorKt.getDividerGrey(), composer, PaddleTextPredictor.VOCAB_SIZE, 0);
                composer.endReplaceGroup();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
        }));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object ROPunchHistoryDetailView$lambda$1$1$0$0(ROPunchHistoryDetailItemModel it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Long.valueOf(it.getId());
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0045  */
    /* JADX WARN: Code duplicated, block: B:24:0x0048  */
    /* JADX WARN: Code duplicated, block: B:26:0x004c  */
    /* JADX WARN: Code duplicated, block: B:28:0x0054  */
    /* JADX WARN: Code duplicated, block: B:29:0x0057  */
    /* JADX WARN: Code duplicated, block: B:34:0x0065  */
    /* JADX WARN: Code duplicated, block: B:35:0x0067  */
    /* JADX WARN: Code duplicated, block: B:38:0x0070 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:39:0x0072  */
    /* JADX WARN: Code duplicated, block: B:40:0x0077  */
    /* JADX WARN: Code duplicated, block: B:42:0x007a  */
    /* JADX WARN: Code duplicated, block: B:43:0x007d  */
    /* JADX WARN: Code duplicated, block: B:46:0x0085  */
    /* JADX WARN: Code duplicated, block: B:49:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:52:0x010a  */
    /* JADX WARN: Code duplicated, block: B:53:0x010e  */
    /* JADX WARN: Code duplicated, block: B:56:0x0187  */
    /* JADX WARN: Code duplicated, block: B:57:0x01d0  */
    /* JADX WARN: Code duplicated, block: B:60:0x01f1  */
    /* JADX WARN: Code duplicated, block: B:62:0x01f8  */
    /* JADX WARN: Code duplicated, block: B:65:0x0203  */
    /* JADX WARN: Code duplicated, block: B:67:? A[RETURN, SYNTHETIC] */
    private static final void TimeCardDetailBackButton(final Function0<Unit> function0, Modifier modifier, boolean z, Composer composer, final int i, final int i2) {
        Function0<Unit> function1;
        int i3;
        Modifier modifier2;
        int i4;
        boolean z2;
        int i5;
        boolean z3;
        final Modifier modifier3;
        final boolean z4;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Modifier.Companion companion;
        boolean z5;
        Function0<ComposeUiNode> constructor;
        Composer composerStartRestartGroup = composer.startRestartGroup(1700789365);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(TimeCardDetailBackButton)N(onBack,modifier,showLabel)334@14911L694:TimeCardDetailView.kt#4ah4c0");
        if ((i & 6) == 0) {
            function1 = function0;
            i3 = (composerStartRestartGroup.changedInstance(function1) ? 4 : 2) | i;
        } else {
            function1 = function0;
            i3 = i;
        }
        int i6 = i2 & 2;
        if (i6 == 0) {
            if ((i & 48) == 0) {
                modifier2 = modifier;
                i3 |= composerStartRestartGroup.changed(modifier2) ? 32 : 16;
            }
            i4 = i2 & 4;
            if (i4 != 0) {
                if ((i & 384) == 0) {
                    z2 = z;
                    if (composerStartRestartGroup.changed(z2)) {
                        i5 = 256;
                    } else {
                        i5 = 128;
                    }
                    i3 |= i5;
                }
                if ((i3 & 147) != 146) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (composerStartRestartGroup.shouldExecute(z3, i3 & 1)) {
                    composerStartRestartGroup.skipToGroupEnd();
                    modifier3 = modifier2;
                    z4 = z2;
                } else {
                    if (i6 != 0) {
                        companion = Modifier.INSTANCE;
                    } else {
                        companion = modifier2;
                    }
                    if (i4 != 0) {
                        z5 = true;
                    } else {
                        z5 = z2;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1700789365, i3, -1, "com.cccis.cccone.views.home.timeclock.detail.TimeCardDetailBackButton (TimeCardDetailView.kt:333)");
                    }
                    Modifier modifierM2046paddingVpY3zN4$default = PaddingKt.m2046paddingVpY3zN4$default(ClickableKt.m1490clickableoSLSa3U$default(SizeKt.m2078heightInVpY3zN4$default(companion, Dp.m9424constructorimpl(48.0f), 0.0f, 2, null), false, null, null, null, function1, 15, null), Dp.m9424constructorimpl(4.0f), 0.0f, 2, null);
                    Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                    Arrangement.HorizontalOrVertical horizontalOrVerticalM1914spacedBy0680j_4 = Arrangement.INSTANCE.m1914spacedBy0680j_4(Dp.m9424constructorimpl(4.0f));
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                    MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(horizontalOrVerticalM1914spacedBy0680j_4, centerVertically, composerStartRestartGroup, 54);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                    int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                    CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM2046paddingVpY3zN4$default);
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
                    Updater.m5697setimpl(composerM5689constructorimpl, measurePolicyRowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m5697setimpl(composerM5689constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Updater.m5693initimpl(composerM5689constructorimpl, Integer.valueOf(iHashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                    Updater.m5695reconcileimpl(composerM5689constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                    Updater.m5697setimpl(composerM5689constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                    RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 220443634, "C343@15211L51,342@15183L208:TimeCardDetailView.kt#4ah4c0");
                    Modifier modifier4 = companion;
                    IconKt.m3744Iconww6aTOc(PainterResources_androidKt.painterResource(DetailHistoryViewsKt.res(TimeCardDetailIcon.Back), composerStartRestartGroup, 0), "Back", SizeKt.m2090size3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(18.0f)), ColorKt.getPrimaryBlue(), composerStartRestartGroup, Painter.$stable | 3504, 0);
                    if (z5) {
                        composerStartRestartGroup.startReplaceGroup(220679729);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "349@15429L160");
                        TextKt.m4297TextNvy7gAk("BACK", null, ColorKt.getPrimaryBlue(), null, TextUnitKt.getSp(13), null, FontWeight.INSTANCE.getSemiBold(), null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composerStartRestartGroup, 1597830, 0, 262058);
                        composerStartRestartGroup = composerStartRestartGroup;
                        composerStartRestartGroup.endReplaceGroup();
                    } else {
                        composerStartRestartGroup.startReplaceGroup(220843409);
                        composerStartRestartGroup.endReplaceGroup();
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    composerStartRestartGroup.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    modifier3 = modifier4;
                    z4 = z5;
                }
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.home.timeclock.detail.TimeCardDetailViewKt$$ExternalSyntheticLambda5
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return TimeCardDetailViewKt.TimeCardDetailBackButton$lambda$1(function0, modifier3, z4, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 384;
            z2 = z;
            if ((i3 & 147) != 146) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (composerStartRestartGroup.shouldExecute(z3, i3 & 1)) {
                composerStartRestartGroup.skipToGroupEnd();
                modifier3 = modifier2;
                z4 = z2;
            } else {
                if (i6 != 0) {
                    companion = Modifier.INSTANCE;
                } else {
                    companion = modifier2;
                }
                if (i4 != 0) {
                    z5 = true;
                } else {
                    z5 = z2;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1700789365, i3, -1, "com.cccis.cccone.views.home.timeclock.detail.TimeCardDetailBackButton (TimeCardDetailView.kt:333)");
                }
                Modifier modifierM2046paddingVpY3zN4$default2 = PaddingKt.m2046paddingVpY3zN4$default(ClickableKt.m1490clickableoSLSa3U$default(SizeKt.m2078heightInVpY3zN4$default(companion, Dp.m9424constructorimpl(48.0f), 0.0f, 2, null), false, null, null, null, function1, 15, null), Dp.m9424constructorimpl(4.0f), 0.0f, 2, null);
                Alignment.Vertical centerVertically2 = Alignment.INSTANCE.getCenterVertically();
                Arrangement.HorizontalOrVertical horizontalOrVerticalM1914spacedBy0680j_5 = Arrangement.INSTANCE.m1914spacedBy0680j_4(Dp.m9424constructorimpl(4.0f));
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                MeasurePolicy measurePolicyRowMeasurePolicy2 = RowKt.rowMeasurePolicy(horizontalOrVerticalM1914spacedBy0680j_5, centerVertically2, composerStartRestartGroup, 54);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM2046paddingVpY3zN4$default2);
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
                Composer composerM5689constructorimpl2 = Updater.m5689constructorimpl(composerStartRestartGroup);
                Updater.m5697setimpl(composerM5689constructorimpl2, measurePolicyRowMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m5697setimpl(composerM5689constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m5693initimpl(composerM5689constructorimpl2, Integer.valueOf(iHashCode2), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m5695reconcileimpl(composerM5689constructorimpl2, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m5697setimpl(composerM5689constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 220443634, "C343@15211L51,342@15183L208:TimeCardDetailView.kt#4ah4c0");
                Modifier modifier5 = companion;
                IconKt.m3744Iconww6aTOc(PainterResources_androidKt.painterResource(DetailHistoryViewsKt.res(TimeCardDetailIcon.Back), composerStartRestartGroup, 0), "Back", SizeKt.m2090size3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(18.0f)), ColorKt.getPrimaryBlue(), composerStartRestartGroup, Painter.$stable | 3504, 0);
                if (z5) {
                    composerStartRestartGroup.startReplaceGroup(220679729);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "349@15429L160");
                    TextKt.m4297TextNvy7gAk("BACK", null, ColorKt.getPrimaryBlue(), null, TextUnitKt.getSp(13), null, FontWeight.INSTANCE.getSemiBold(), null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composerStartRestartGroup, 1597830, 0, 262058);
                    composerStartRestartGroup = composerStartRestartGroup;
                    composerStartRestartGroup.endReplaceGroup();
                } else {
                    composerStartRestartGroup.startReplaceGroup(220843409);
                    composerStartRestartGroup.endReplaceGroup();
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composerStartRestartGroup.endNode();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                modifier3 = modifier5;
                z4 = z5;
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.home.timeclock.detail.TimeCardDetailViewKt$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return TimeCardDetailViewKt.TimeCardDetailBackButton$lambda$1(function0, modifier3, z4, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 48;
        modifier2 = modifier;
        i4 = i2 & 4;
        if (i4 != 0) {
            if ((i & 384) == 0) {
                z2 = z;
                if (composerStartRestartGroup.changed(z2)) {
                    i5 = 256;
                } else {
                    i5 = 128;
                }
                i3 |= i5;
            }
            if ((i3 & 147) != 146) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (composerStartRestartGroup.shouldExecute(z3, i3 & 1)) {
                composerStartRestartGroup.skipToGroupEnd();
                modifier3 = modifier2;
                z4 = z2;
            } else {
                if (i6 != 0) {
                    companion = Modifier.INSTANCE;
                } else {
                    companion = modifier2;
                }
                if (i4 != 0) {
                    z5 = true;
                } else {
                    z5 = z2;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1700789365, i3, -1, "com.cccis.cccone.views.home.timeclock.detail.TimeCardDetailBackButton (TimeCardDetailView.kt:333)");
                }
                Modifier modifierM2046paddingVpY3zN4$default3 = PaddingKt.m2046paddingVpY3zN4$default(ClickableKt.m1490clickableoSLSa3U$default(SizeKt.m2078heightInVpY3zN4$default(companion, Dp.m9424constructorimpl(48.0f), 0.0f, 2, null), false, null, null, null, function1, 15, null), Dp.m9424constructorimpl(4.0f), 0.0f, 2, null);
                Alignment.Vertical centerVertically3 = Alignment.INSTANCE.getCenterVertically();
                Arrangement.HorizontalOrVertical horizontalOrVerticalM1914spacedBy0680j_6 = Arrangement.INSTANCE.m1914spacedBy0680j_4(Dp.m9424constructorimpl(4.0f));
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                MeasurePolicy measurePolicyRowMeasurePolicy3 = RowKt.rowMeasurePolicy(horizontalOrVerticalM1914spacedBy0680j_6, centerVertically3, composerStartRestartGroup, 54);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                int iHashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap3 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM2046paddingVpY3zN4$default3);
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
                Updater.m5697setimpl(composerM5689constructorimpl3, measurePolicyRowMeasurePolicy3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m5697setimpl(composerM5689constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m5693initimpl(composerM5689constructorimpl3, Integer.valueOf(iHashCode3), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m5695reconcileimpl(composerM5689constructorimpl3, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m5697setimpl(composerM5689constructorimpl3, modifierMaterializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance3 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 220443634, "C343@15211L51,342@15183L208:TimeCardDetailView.kt#4ah4c0");
                Modifier modifier6 = companion;
                IconKt.m3744Iconww6aTOc(PainterResources_androidKt.painterResource(DetailHistoryViewsKt.res(TimeCardDetailIcon.Back), composerStartRestartGroup, 0), "Back", SizeKt.m2090size3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(18.0f)), ColorKt.getPrimaryBlue(), composerStartRestartGroup, Painter.$stable | 3504, 0);
                if (z5) {
                    composerStartRestartGroup.startReplaceGroup(220679729);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "349@15429L160");
                    TextKt.m4297TextNvy7gAk("BACK", null, ColorKt.getPrimaryBlue(), null, TextUnitKt.getSp(13), null, FontWeight.INSTANCE.getSemiBold(), null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composerStartRestartGroup, 1597830, 0, 262058);
                    composerStartRestartGroup = composerStartRestartGroup;
                    composerStartRestartGroup.endReplaceGroup();
                } else {
                    composerStartRestartGroup.startReplaceGroup(220843409);
                    composerStartRestartGroup.endReplaceGroup();
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composerStartRestartGroup.endNode();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                modifier3 = modifier6;
                z4 = z5;
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.home.timeclock.detail.TimeCardDetailViewKt$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return TimeCardDetailViewKt.TimeCardDetailBackButton$lambda$1(function0, modifier3, z4, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 384;
        z2 = z;
        if ((i3 & 147) != 146) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (composerStartRestartGroup.shouldExecute(z3, i3 & 1)) {
            composerStartRestartGroup.skipToGroupEnd();
            modifier3 = modifier2;
            z4 = z2;
        } else {
            if (i6 != 0) {
                companion = Modifier.INSTANCE;
            } else {
                companion = modifier2;
            }
            if (i4 != 0) {
                z5 = true;
            } else {
                z5 = z2;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1700789365, i3, -1, "com.cccis.cccone.views.home.timeclock.detail.TimeCardDetailBackButton (TimeCardDetailView.kt:333)");
            }
            Modifier modifierM2046paddingVpY3zN4$default4 = PaddingKt.m2046paddingVpY3zN4$default(ClickableKt.m1490clickableoSLSa3U$default(SizeKt.m2078heightInVpY3zN4$default(companion, Dp.m9424constructorimpl(48.0f), 0.0f, 2, null), false, null, null, null, function1, 15, null), Dp.m9424constructorimpl(4.0f), 0.0f, 2, null);
            Alignment.Vertical centerVertically4 = Alignment.INSTANCE.getCenterVertically();
            Arrangement.HorizontalOrVertical horizontalOrVerticalM1914spacedBy0680j_7 = Arrangement.INSTANCE.m1914spacedBy0680j_4(Dp.m9424constructorimpl(4.0f));
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy4 = RowKt.rowMeasurePolicy(horizontalOrVerticalM1914spacedBy0680j_7, centerVertically4, composerStartRestartGroup, 54);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap4 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier4 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM2046paddingVpY3zN4$default4);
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
            Composer composerM5689constructorimpl4 = Updater.m5689constructorimpl(composerStartRestartGroup);
            Updater.m5697setimpl(composerM5689constructorimpl4, measurePolicyRowMeasurePolicy4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5697setimpl(composerM5689constructorimpl4, currentCompositionLocalMap4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m5693initimpl(composerM5689constructorimpl4, Integer.valueOf(iHashCode4), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m5695reconcileimpl(composerM5689constructorimpl4, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m5697setimpl(composerM5689constructorimpl4, modifierMaterializeModifier4, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance4 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 220443634, "C343@15211L51,342@15183L208:TimeCardDetailView.kt#4ah4c0");
            Modifier modifier7 = companion;
            IconKt.m3744Iconww6aTOc(PainterResources_androidKt.painterResource(DetailHistoryViewsKt.res(TimeCardDetailIcon.Back), composerStartRestartGroup, 0), "Back", SizeKt.m2090size3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(18.0f)), ColorKt.getPrimaryBlue(), composerStartRestartGroup, Painter.$stable | 3504, 0);
            if (z5) {
                composerStartRestartGroup.startReplaceGroup(220679729);
                ComposerKt.sourceInformation(composerStartRestartGroup, "349@15429L160");
                TextKt.m4297TextNvy7gAk("BACK", null, ColorKt.getPrimaryBlue(), null, TextUnitKt.getSp(13), null, FontWeight.INSTANCE.getSemiBold(), null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composerStartRestartGroup, 1597830, 0, 262058);
                composerStartRestartGroup = composerStartRestartGroup;
                composerStartRestartGroup.endReplaceGroup();
            } else {
                composerStartRestartGroup.startReplaceGroup(220843409);
                composerStartRestartGroup.endReplaceGroup();
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composerStartRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            modifier3 = modifier7;
            z4 = z5;
        }
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.home.timeclock.detail.TimeCardDetailViewKt$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return TimeCardDetailViewKt.TimeCardDetailBackButton$lambda$1(function0, modifier3, z4, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final void TimeCardDetailHeader(Function0<Unit> onBack, Function0<Unit> onCalendar, Composer composer, final int i) {
        int i2;
        final Function0<Unit> function0;
        final Function0<Unit> function1;
        Intrinsics.checkNotNullParameter(onBack, "onBack");
        Intrinsics.checkNotNullParameter(onCalendar, "onCalendar");
        Composer composerStartRestartGroup = composer.startRestartGroup(-704348534);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(TimeCardDetailHeader)N(onBack,onCalendar)364@15716L963,395@16684L66:TimeCardDetailView.kt#4ah4c0");
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(onBack) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(onCalendar) ? 32 : 16;
        }
        int i3 = i2;
        if (!composerStartRestartGroup.shouldExecute((i3 & 19) != 18, i3 & 1)) {
            function0 = onBack;
            function1 = onCalendar;
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-704348534, i3, -1, "com.cccis.cccone.views.home.timeclock.detail.TimeCardDetailHeader (TimeCardDetailView.kt:363)");
            }
            Modifier modifierM2048paddingqDBjuR0$default = PaddingKt.m2048paddingqDBjuR0$default(SizeKt.m2076height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m9424constructorimpl(56.0f)), Dp.m9424constructorimpl(8.0f), 0.0f, Dp.m9424constructorimpl(8.0f), 0.0f, 10, null);
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically, composerStartRestartGroup, 48);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM2048paddingqDBjuR0$default);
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
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1147072770, "C371@15914L110,375@16033L38,376@16080L153,382@16242L38,383@16289L384:TimeCardDetailView.kt#4ah4c0");
            TimeCardDetailBackButton(onBack, SizeKt.m2095width3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(72.0f)), false, composerStartRestartGroup, (i3 & 14) | 48, 4);
            SpacerKt.Spacer(RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), composerStartRestartGroup, 0);
            TextKt.m4297TextNvy7gAk("Time Card Details", null, ColorKt.getPrimaryText(), null, TextUnitKt.getSp(18), null, FontWeight.INSTANCE.getSemiBold(), null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composerStartRestartGroup, 1597830, 0, 262058);
            SpacerKt.Spacer(RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), composerStartRestartGroup, 0);
            function1 = onCalendar;
            function0 = onBack;
            IconButtonKt.IconButton(function1, SizeKt.m2092sizeVpY3zN4(Modifier.INSTANCE, Dp.m9424constructorimpl(72.0f), Dp.m9424constructorimpl(48.0f)), false, null, null, null, ComposableSingletons$TimeCardDetailViewKt.INSTANCE.m11022getLambda$687777396$androidApp(), composerStartRestartGroup, ((i3 >> 3) & 14) | 1572912, 60);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composerStartRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            DividerKt.m3624HorizontalDivider9IZ8Weo(Modifier.INSTANCE, Dp.m9424constructorimpl(1.0f), ColorKt.getDividerGrey(), composerStartRestartGroup, PaddleTextPredictor.VOCAB_SIZE, 0);
            composerStartRestartGroup = composerStartRestartGroup;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.home.timeclock.detail.TimeCardDetailViewKt$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return TimeCardDetailViewKt.TimeCardDetailHeader$lambda$1(function0, function1, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final void TimeCardDetailLoadingOverlay(Composer composer, final int i) {
        Composer composer2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-162310185);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(TimeCardDetailLoadingOverlay)405@17020L39,407@17122L2,400@16816L859:TimeCardDetailView.kt#4ah4c0");
        if (!composerStartRestartGroup.shouldExecute(i != 0, i & 1)) {
            composer2 = composerStartRestartGroup;
            composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-162310185, i, -1, "com.cccis.cccone.views.home.timeclock.detail.TimeCardDetailLoadingOverlay (TimeCardDetailView.kt:399)");
            }
            Modifier modifierFillMaxSize$default = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1361257250, "CC(remember):TimeCardDetailView.kt#9igjgp");
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = InteractionSourceKt.MutableInteractionSource();
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            MutableInteractionSource mutableInteractionSource = (MutableInteractionSource) objRememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1361254023, "CC(remember):TimeCardDetailView.kt#9igjgp");
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function0() { // from class: com.cccis.cccone.views.home.timeclock.detail.TimeCardDetailViewKt$$ExternalSyntheticLambda9
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Unit.INSTANCE;
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            Modifier modifierM1455backgroundbw27NRU$default = BackgroundKt.m1455backgroundbw27NRU$default(ClickableKt.m1486clickableO2vRcR0$default(modifierFillMaxSize$default, mutableInteractionSource, null, false, null, null, (Function0) objRememberedValue2, 28, null), Color.m6586copywmQWz5c$default(Color.INSTANCE.m6613getBlack0d7_KjU(), 0.22f, 0.0f, 0.0f, 0.0f, 14, null), null, 2, null);
            Alignment center = Alignment.INSTANCE.getCenter();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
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
            Updater.m5697setimpl(composerM5689constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5697setimpl(composerM5689constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m5693initimpl(composerM5689constructorimpl, Integer.valueOf(iHashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m5695reconcileimpl(composerM5689constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m5697setimpl(composerM5689constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -527714706, "C412@17249L420:TimeCardDetailView.kt#4ah4c0");
            Alignment.Horizontal centerHorizontally = Alignment.INSTANCE.getCenterHorizontally();
            Arrangement.HorizontalOrVertical horizontalOrVerticalM1914spacedBy0680j_4 = Arrangement.INSTANCE.m1914spacedBy0680j_4(Dp.m9424constructorimpl(12.0f));
            Modifier modifierM2045paddingVpY3zN4 = PaddingKt.m2045paddingVpY3zN4(BackgroundKt.m1455backgroundbw27NRU$default(Modifier.INSTANCE, Color.INSTANCE.m6624getWhite0d7_KjU(), null, 2, null), Dp.m9424constructorimpl(24.0f), Dp.m9424constructorimpl(20.0f));
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(horizontalOrVerticalM1914spacedBy0680j_4, centerHorizontally, composerStartRestartGroup, 54);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM2045paddingVpY3zN4);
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
            Updater.m5697setimpl(composerM5689constructorimpl2, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5697setimpl(composerM5689constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m5693initimpl(composerM5689constructorimpl2, Integer.valueOf(iHashCode2), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m5695reconcileimpl(composerM5689constructorimpl2, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m5697setimpl(composerM5689constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1113694220, "C419@17535L46,420@17594L65:TimeCardDetailView.kt#4ah4c0");
            ProgressIndicatorKt.m3952CircularProgressIndicator4lLiAd8(null, ColorKt.getPrimaryBlue(), 0.0f, 0L, 0, 0.0f, composerStartRestartGroup, 48, 61);
            composer2 = composerStartRestartGroup;
            TextKt.m4297TextNvy7gAk("Loading ...", null, ColorKt.getPrimaryText(), null, TextUnitKt.getSp(14), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer2, 24966, 0, 262122);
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
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.home.timeclock.detail.TimeCardDetailViewKt$$ExternalSyntheticLambda10
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return TimeCardDetailViewKt.TimeCardDetailLoadingOverlay$lambda$3(i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final TimeCardDetailModel TimeCardDetailView$lambda$0(State<TimeCardDetailModel> state) {
        return state.getValue();
    }

    private static final TimeClockContentViewModelBase TimeCardDetailView$lambda$1(State<? extends TimeClockContentViewModelBase> state) {
        return state.getValue();
    }

    private static final TimeClockHomeCardModel TimeCardDetailView$lambda$2(State<TimeClockHomeCardModel> state) {
        return state.getValue();
    }

    private static final ROPunchHistoryDetailModel ROPunchHistoryDetailView$lambda$0(State<ROPunchHistoryDetailModel> state) {
        return state.getValue();
    }
}
