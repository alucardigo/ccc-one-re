package com.cccis.cccone.app.ui.compose.component.form;

import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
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
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambda;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.focus.FocusManager;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorFilter;
import androidx.compose.ui.graphics.painter.Painter;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.res.PainterResources_androidKt;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import com.cccis.cccone.R;
import com.cccis.cccone.app.ui.compose.component.TextBoxViewKt;
import com.cccis.cccone.app.ui.compose.theme.ColorKt;
import com.cccis.cccone.views.workFile.photoDetail.controller.MonthYearInputEditControlKt;
import com.cccis.cccone.xrfmobile.ColorsKt;
import com.cccis.cccone.xrfmobile.core.ui.componentModel.FormFieldProperty;
import com.cccis.cccone.xrfmobile.core.ui.componentModel.FormFieldPropertyViewModel;
import com.cccis.cccone.xrfmobile.core.ui.componentModel.FormFieldValidationError;
import com.cccis.framework.core.common.tools.DateExtensionsKt;
import com.cccis.framework.monthYearPicker.MonthYearPickerDialog;
import com.cccis.framework.monthYearPicker.MonthYearPickerDialogFragment;
import com.cccis.framework.ui.android.tools.FragmentUtil;
import java.util.Date;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.datetime.LocalDateTime;
import kotlinx.datetime.LocalDateTimeKt;
import kotlinx.datetime.Month;
import kotlinx.datetime.MonthKt;
import org.threeten.bp.LocalDate;

/* JADX INFO: compiled from: FormFieldMonthYearPickerView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000>\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\u001aU\u0010\u0000\u001a\u00020\u00012\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\u0014\u0010\u000b\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\b\u0012\u0004\u0012\u00020\u00010\fH\u0007¢\u0006\u0004\b\r\u0010\u000e\u001a\f\u0010\u000f\u001a\u00020\b*\u00020\u0010H\u0002¨\u0006\u0011²\u0006\u0010\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\b0\u0013X\u008a\u0084\u0002²\u0006\n\u0010\u0014\u001a\u00020\u0015X\u008a\u008e\u0002"}, d2 = {"FormFieldMonthYearPickerView", "", "modifier", "Landroidx/compose/ui/Modifier;", "width", "Landroidx/compose/ui/unit/Dp;", "viewModel", "Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/FormFieldPropertyViewModel;", "Lkotlinx/datetime/LocalDateTime;", "backgroundColor", "Landroidx/compose/ui/graphics/Color;", "onValueChanged", "Lkotlin/Function1;", "FormFieldMonthYearPickerView-q06mbcM", "(Landroidx/compose/ui/Modifier;Landroidx/compose/ui/unit/Dp;Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/FormFieldPropertyViewModel;Landroidx/compose/ui/graphics/Color;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V", "toKotlinLocalDateTime", "Lorg/threeten/bp/LocalDate;", "androidApp", "model", "Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/FormFieldProperty;", "showPicker", ""}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class FormFieldMonthYearPickerViewKt {
    static final Unit FormFieldMonthYearPickerView_q06mbcM$lambda$5(Modifier modifier, Dp dp, FormFieldPropertyViewModel formFieldPropertyViewModel, Color color, Function1 function1, int i, int i2, Composer composer, int i3) {
        m10734FormFieldMonthYearPickerViewq06mbcM(modifier, dp, formFieldPropertyViewModel, color, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0320  */
    /* JADX WARN: Code duplicated, block: B:104:0x033a  */
    /* JADX WARN: Code duplicated, block: B:107:0x0355  */
    /* JADX WARN: Code duplicated, block: B:109:0x035d  */
    /* JADX WARN: Code duplicated, block: B:110:0x0362  */
    /* JADX WARN: Code duplicated, block: B:112:0x0368  */
    /* JADX WARN: Code duplicated, block: B:115:0x0373  */
    /* JADX WARN: Code duplicated, block: B:117:0x0379  */
    /* JADX WARN: Code duplicated, block: B:118:0x037f  */
    /* JADX WARN: Code duplicated, block: B:121:0x038e  */
    /* JADX WARN: Code duplicated, block: B:126:0x03ab  */
    /* JADX WARN: Code duplicated, block: B:129:0x03c4  */
    /* JADX WARN: Code duplicated, block: B:134:0x03e1  */
    /* JADX WARN: Code duplicated, block: B:137:0x0400  */
    /* JADX WARN: Code duplicated, block: B:141:0x0438  */
    /* JADX WARN: Code duplicated, block: B:143:0x043e  */
    /* JADX WARN: Code duplicated, block: B:146:0x044c  */
    /* JADX WARN: Code duplicated, block: B:148:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x005e  */
    /* JADX WARN: Code duplicated, block: B:28:0x0064  */
    /* JADX WARN: Code duplicated, block: B:29:0x0067  */
    /* JADX WARN: Code duplicated, block: B:33:0x006e  */
    /* JADX WARN: Code duplicated, block: B:34:0x0071  */
    /* JADX WARN: Code duplicated, block: B:36:0x0075  */
    /* JADX WARN: Code duplicated, block: B:38:0x007d  */
    /* JADX WARN: Code duplicated, block: B:39:0x0080  */
    /* JADX WARN: Code duplicated, block: B:44:0x008a  */
    /* JADX WARN: Code duplicated, block: B:46:0x0090  */
    /* JADX WARN: Code duplicated, block: B:47:0x0093  */
    /* JADX WARN: Code duplicated, block: B:51:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:52:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:55:0x00ac A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:56:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:57:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:60:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:62:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:63:0x00be  */
    /* JADX WARN: Code duplicated, block: B:66:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:69:0x0121  */
    /* JADX WARN: Code duplicated, block: B:72:0x014a  */
    /* JADX WARN: Code duplicated, block: B:73:0x015c  */
    /* JADX WARN: Code duplicated, block: B:76:0x01ad  */
    /* JADX WARN: Code duplicated, block: B:79:0x01b9  */
    /* JADX WARN: Code duplicated, block: B:80:0x01bd  */
    /* JADX WARN: Code duplicated, block: B:83:0x023b  */
    /* JADX WARN: Code duplicated, block: B:84:0x0246  */
    /* JADX WARN: Code duplicated, block: B:87:0x0256  */
    /* JADX WARN: Code duplicated, block: B:89:0x025f  */
    /* JADX WARN: Code duplicated, block: B:91:0x0269  */
    /* JADX WARN: Code duplicated, block: B:92:0x026e  */
    /* JADX WARN: Code duplicated, block: B:95:0x02b7  */
    /* JADX WARN: Code duplicated, block: B:99:0x02c9  */
    /* JADX INFO: renamed from: FormFieldMonthYearPickerView-q06mbcM, reason: not valid java name */
    public static final void m10734FormFieldMonthYearPickerViewq06mbcM(Modifier modifier, Dp dp, FormFieldPropertyViewModel<LocalDateTime> formFieldPropertyViewModel, Color color, final Function1<? super LocalDateTime, Unit> onValueChanged, Composer composer, final int i, final int i2) {
        Modifier modifier2;
        int i3;
        Dp dp2;
        int i4;
        Color color2;
        int i5;
        int i6;
        boolean z;
        Composer composer2;
        final Modifier modifier3;
        final Color color3;
        final Dp dp3;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Modifier modifier4;
        Color color4;
        Context context;
        final FocusManager focusManager;
        final State stateCollectAsState;
        Object objRememberedValue;
        final CoroutineScope coroutineScope;
        Object objRememberedValue2;
        MutableState mutableState;
        Function0<ComposeUiNode> constructor;
        FormFieldValidationError validationError;
        String message;
        long secondaryText;
        boolean zChangedInstance;
        final Context context2;
        Object obj;
        final MutableState mutableState2;
        String str;
        boolean z2;
        String str2;
        boolean z3;
        LocalDate localDateNow;
        LocalDateTime value;
        LocalDateTime maxValue;
        int year;
        int year2;
        int monthValue;
        int i7;
        int i8;
        LocalDateTime minValue;
        Date date;
        long time;
        LocalDateTime maxValue2;
        Date date2;
        long time2;
        AppCompatActivity appCompatActivity;
        LocalDate localDateOf;
        LocalDate localDateOf2;
        Month monthM13654getMonth;
        LocalDate localDateOf3;
        int i9;
        int i10;
        final FormFieldPropertyViewModel<LocalDateTime> viewModel = formFieldPropertyViewModel;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(onValueChanged, "onValueChanged");
        Composer composerStartRestartGroup = composer.startRestartGroup(-1999423249);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(FormFieldMonthYearPickerView)N(modifier,width:c#ui.unit.Dp,viewModel,backgroundColor:c#ui.graphics.Color,onValueChanged)52@2300L7,53@2349L7,54@2390L16,56@2452L24,57@2499L34,59@2539L3933:FormFieldMonthYearPickerView.kt#4no5a7");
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
        int i12 = i2 & 2;
        if (i12 == 0) {
            if ((i & 48) == 0) {
                dp2 = dp;
                i3 |= composerStartRestartGroup.changed(dp2) ? 32 : 16;
            }
            if ((i & 384) == 0) {
                if (composerStartRestartGroup.changedInstance(viewModel)) {
                    i10 = 256;
                } else {
                    i10 = 128;
                }
                i3 |= i10;
            }
            i4 = i2 & 8;
            if (i4 != 0) {
                if ((i & 3072) == 0) {
                    color2 = color;
                    if (composerStartRestartGroup.changed(color2)) {
                        i5 = 2048;
                    } else {
                        i5 = 1024;
                    }
                    i3 |= i5;
                }
                if ((i & 24576) == 0) {
                    if (composerStartRestartGroup.changedInstance(onValueChanged)) {
                        i9 = 16384;
                    } else {
                        i9 = 8192;
                    }
                    i3 |= i9;
                }
                i6 = i3;
                if ((i6 & 9363) != 9362) {
                    z = true;
                } else {
                    z = false;
                }
                if (composerStartRestartGroup.shouldExecute(z, i6 & 1)) {
                    composer2 = composerStartRestartGroup;
                    composer2.skipToGroupEnd();
                    modifier3 = modifier2;
                    color3 = color2;
                } else {
                    if (i11 != 0) {
                        modifier4 = Modifier.INSTANCE;
                    } else {
                        modifier4 = modifier2;
                    }
                    if (i12 != 0) {
                        dp2 = null;
                    }
                    if (i4 != 0) {
                        color4 = null;
                    } else {
                        color4 = color2;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1999423249, i6, -1, "com.cccis.cccone.app.ui.compose.component.form.FormFieldMonthYearPickerView (FormFieldMonthYearPickerView.kt:51)");
                    }
                    ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                    Object objConsume = composerStartRestartGroup.consume(localContext);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    context = (Context) objConsume;
                    ProvidableCompositionLocal<FocusManager> localFocusManager = CompositionLocalsKt.getLocalFocusManager();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                    Object objConsume2 = composerStartRestartGroup.consume(localFocusManager);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    focusManager = (FocusManager) objConsume2;
                    stateCollectAsState = SnapshotStateKt.collectAsState(viewModel.getModel(), null, composerStartRestartGroup, 0, 1);
                    final String display = FormFieldMonthYearPickerView_q06mbcM$lambda$0(stateCollectAsState).getDisplay();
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
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1595346031, "CC(remember):FormFieldMonthYearPickerView.kt#9igjgp");
                    objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                        MutableState mutableStateMutableStateOf$default = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                        composerStartRestartGroup.updateRememberedValue(mutableStateMutableStateOf$default);
                        objRememberedValue2 = mutableStateMutableStateOf$default;
                    }
                    mutableState = (MutableState) objRememberedValue2;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                    int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                    CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifier4);
                    dp2 = dp2;
                    constructor = ComposeUiNode.INSTANCE.getConstructor();
                    Modifier modifier5 = modifier4;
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
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1525438138, "C73@3155L664,92@3845L330,100@4198L289,60@2574L1923:FormFieldMonthYearPickerView.kt#4no5a7");
                    String label = FormFieldMonthYearPickerView_q06mbcM$lambda$0(stateCollectAsState).getLabel();
                    boolean zIsEnabled = FormFieldMonthYearPickerView_q06mbcM$lambda$0(stateCollectAsState).isEnabled();
                    boolean zIsReadOnly = FormFieldMonthYearPickerView_q06mbcM$lambda$0(stateCollectAsState).isReadOnly();
                    boolean zIsFocused = FormFieldMonthYearPickerView_q06mbcM$lambda$0(stateCollectAsState).isFocused();
                    boolean hasRequiredFieldError = FormFieldMonthYearPickerView_q06mbcM$lambda$0(stateCollectAsState).getHasRequiredFieldError();
                    validationError = FormFieldMonthYearPickerView_q06mbcM$lambda$0(stateCollectAsState).getValidationError();
                    if (validationError != null) {
                        message = validationError.getMessage();
                    } else {
                        message = null;
                    }
                    if (FormFieldMonthYearPickerView_q06mbcM$lambda$0(stateCollectAsState).getHasRequiredFieldError()) {
                        secondaryText = Color.INSTANCE.m6621getRed0d7_KjU();
                    } else if (FormFieldMonthYearPickerView_q06mbcM$lambda$0(stateCollectAsState).getHasWarning()) {
                        secondaryText = ColorsKt.getWarningOrange();
                    } else {
                        secondaryText = ColorKt.getSecondaryText();
                    }
                    long j = secondaryText;
                    ComposableLambda composableLambdaRememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(-841066758, true, new Function3() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldMonthYearPickerViewKt$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function3
                        public final Object invoke(Object obj2, Object obj3, Object obj4) {
                            return FormFieldMonthYearPickerViewKt.FormFieldMonthYearPickerView_q06mbcM$lambda$4$0(display, stateCollectAsState, (Dp) obj2, (Composer) obj3, ((Integer) obj4).intValue());
                        }
                    }, composerStartRestartGroup, 54);
                    ComposableLambda composableLambdaRememberComposableLambda2 = ComposableLambdaKt.rememberComposableLambda(1162519183, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldMonthYearPickerViewKt$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj2, Object obj3) {
                            return FormFieldMonthYearPickerViewKt.FormFieldMonthYearPickerView_q06mbcM$lambda$4$1(stateCollectAsState, (Composer) obj2, ((Integer) obj3).intValue());
                        }
                    }, composerStartRestartGroup, 54);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1157537974, "CC(remember):FormFieldMonthYearPickerView.kt#9igjgp");
                    zChangedInstance = composerStartRestartGroup.changedInstance(coroutineScope) | composerStartRestartGroup.changedInstance(context) | composerStartRestartGroup.changedInstance(focusManager) | composerStartRestartGroup.changedInstance(viewModel);
                    Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                    if (!zChangedInstance || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                        context2 = context;
                        mutableState2 = mutableState;
                        str = null;
                        z2 = false;
                        obj = new Function0() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldMonthYearPickerViewKt$$ExternalSyntheticLambda2
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return FormFieldMonthYearPickerViewKt.FormFieldMonthYearPickerView_q06mbcM$lambda$4$2$0(coroutineScope, context2, focusManager, viewModel, mutableState2);
                            }
                        };
                        viewModel = viewModel;
                        composerStartRestartGroup.updateRememberedValue(obj);
                    } else {
                        context2 = context;
                        obj = objRememberedValue3;
                        mutableState2 = mutableState;
                        str = null;
                        z2 = false;
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    composer2 = composerStartRestartGroup;
                    str2 = str;
                    z3 = z2;
                    modifier3 = modifier5;
                    TextBoxViewKt.m10702TextBoxViewGst9eN8(null, 0.0f, dp2, label, null, null, zIsEnabled, zIsReadOnly, zIsFocused, hasRequiredFieldError, message, j, 0L, color4, null, false, composableLambdaRememberComposableLambda, composableLambdaRememberComposableLambda2, (Function0) obj, composer2, (i6 << 3) & 896, (i6 & 7168) | 14155776, 53299);
                    if (FormFieldMonthYearPickerView_q06mbcM$lambda$2(mutableState2)) {
                        localDateNow = LocalDate.now();
                        value = FormFieldMonthYearPickerView_q06mbcM$lambda$0(stateCollectAsState).getValue();
                        maxValue = FormFieldMonthYearPickerView_q06mbcM$lambda$0(stateCollectAsState).getMaxValue();
                        if (maxValue != null || (localDateOf3 = LocalDate.of(maxValue.getYear(), MonthKt.getNumber(maxValue.m13654getMonth()), maxValue.getDay())) == null) {
                            year = LocalDate.MAX.getYear();
                        } else {
                            year = localDateOf3.getYear();
                        }
                        if (value != null) {
                            year2 = value.getYear();
                        } else {
                            year2 = localDateNow.getYear();
                        }
                        if (value != null || (monthM13654getMonth = value.m13654getMonth()) == null) {
                            monthValue = localDateNow.getMonthValue();
                        } else {
                            monthValue = MonthKt.getNumber(monthM13654getMonth);
                        }
                        if (year2 > year) {
                            monthValue = localDateNow.getMonthValue();
                            i7 = year;
                        } else {
                            i7 = year2;
                        }
                        i8 = monthValue - 1;
                        minValue = FormFieldMonthYearPickerView_q06mbcM$lambda$0(stateCollectAsState).getMinValue();
                        if (minValue != null || (localDateOf2 = LocalDate.of(minValue.getYear(), MonthKt.getNumber(minValue.m13654getMonth()), minValue.getDay())) == null || (date = DateExtensionsKt.toDate(localDateOf2)) == null) {
                            date = DateExtensionsKt.toDate(MonthYearInputEditControlKt.getDEFAULT_MIN_DATE());
                        }
                        time = date.getTime();
                        maxValue2 = FormFieldMonthYearPickerView_q06mbcM$lambda$0(stateCollectAsState).getMaxValue();
                        if (maxValue2 != null || (localDateOf = LocalDate.of(maxValue2.getYear(), MonthKt.getNumber(maxValue2.m13654getMonth()), maxValue2.getDay())) == null || (date2 = DateExtensionsKt.toDate(localDateOf)) == null) {
                            date2 = DateExtensionsKt.toDate(MonthYearInputEditControlKt.getDEFAULT_MAX_DATE());
                        }
                        time2 = date2.getTime();
                        Intrinsics.checkNotNull(context2, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
                        appCompatActivity = (AppCompatActivity) context2;
                        if (FragmentUtil.canCommitFragmentTransaction(appCompatActivity)) {
                            MonthYearPickerDialogFragment instance$default = MonthYearPickerDialogFragment.Companion.getInstance$default(MonthYearPickerDialogFragment.INSTANCE, i8, i7, time, time2, 0, 16, null);
                            instance$default.show(appCompatActivity.getSupportFragmentManager(), str2);
                            instance$default.setDateChangeListener(new MonthYearPickerDialog.DateChangeListener() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldMonthYearPickerViewKt$FormFieldMonthYearPickerView$1$4
                                @Override // com.cccis.framework.monthYearPicker.MonthYearPickerDialog.DateChangeListener
                                public void onDateChanged(int year3, int monthOfYear) {
                                }

                                @Override // com.cccis.framework.monthYearPicker.MonthYearPickerDialog.DateChangeListener
                                public void onDateSet(int year3, int monthOfYear) {
                                    LocalDate localDateOf4 = LocalDate.of(year3, monthOfYear + 1, 1);
                                    Function1<LocalDateTime, Unit> function1 = onValueChanged;
                                    Intrinsics.checkNotNull(localDateOf4);
                                    function1.invoke(FormFieldMonthYearPickerViewKt.toKotlinLocalDateTime(localDateOf4));
                                    viewModel.onFocusChanged(false);
                                    FormFieldMonthYearPickerViewKt.FormFieldMonthYearPickerView_q06mbcM$lambda$3(mutableState2, false);
                                }
                            });
                        }
                        FormFieldMonthYearPickerView_q06mbcM$lambda$3(mutableState2, z3);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    color3 = color4;
                }
                dp3 = dp2;
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldMonthYearPickerViewKt$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj2, Object obj3) {
                            return FormFieldMonthYearPickerViewKt.FormFieldMonthYearPickerView_q06mbcM$lambda$5(modifier3, dp3, viewModel, color3, onValueChanged, i, i2, (Composer) obj2, ((Integer) obj3).intValue());
                        }
                    });
                }
            }
            i3 |= 3072;
            color2 = color;
            if ((i & 24576) == 0) {
                if (composerStartRestartGroup.changedInstance(onValueChanged)) {
                    i9 = 16384;
                } else {
                    i9 = 8192;
                }
                i3 |= i9;
            }
            i6 = i3;
            if ((i6 & 9363) != 9362) {
                z = true;
            } else {
                z = false;
            }
            if (composerStartRestartGroup.shouldExecute(z, i6 & 1)) {
                composer2 = composerStartRestartGroup;
                composer2.skipToGroupEnd();
                modifier3 = modifier2;
                color3 = color2;
            } else {
                if (i11 != 0) {
                    modifier4 = Modifier.INSTANCE;
                } else {
                    modifier4 = modifier2;
                }
                if (i12 != 0) {
                    dp2 = null;
                }
                if (i4 != 0) {
                    color4 = null;
                } else {
                    color4 = color2;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1999423249, i6, -1, "com.cccis.cccone.app.ui.compose.component.form.FormFieldMonthYearPickerView (FormFieldMonthYearPickerView.kt:51)");
                }
                ProvidableCompositionLocal<Context> localContext2 = AndroidCompositionLocals_androidKt.getLocalContext();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                Object objConsume3 = composerStartRestartGroup.consume(localContext2);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                context = (Context) objConsume3;
                ProvidableCompositionLocal<FocusManager> localFocusManager2 = CompositionLocalsKt.getLocalFocusManager();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                Object objConsume4 = composerStartRestartGroup.consume(localFocusManager2);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                focusManager = (FocusManager) objConsume4;
                stateCollectAsState = SnapshotStateKt.collectAsState(viewModel.getModel(), null, composerStartRestartGroup, 0, 1);
                final String display2 = FormFieldMonthYearPickerView_q06mbcM$lambda$0(stateCollectAsState).getDisplay();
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
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1595346031, "CC(remember):FormFieldMonthYearPickerView.kt#9igjgp");
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    MutableState mutableStateMutableStateOf$default2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(mutableStateMutableStateOf$default2);
                    objRememberedValue2 = mutableStateMutableStateOf$default2;
                }
                mutableState = (MutableState) objRememberedValue2;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy2 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifier4);
                dp2 = dp2;
                constructor = ComposeUiNode.INSTANCE.getConstructor();
                Modifier modifier6 = modifier4;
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
                Updater.m5697setimpl(composerM5689constructorimpl2, measurePolicyMaybeCachedBoxMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m5697setimpl(composerM5689constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m5693initimpl(composerM5689constructorimpl2, Integer.valueOf(iHashCode2), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m5695reconcileimpl(composerM5689constructorimpl2, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m5697setimpl(composerM5689constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1525438138, "C73@3155L664,92@3845L330,100@4198L289,60@2574L1923:FormFieldMonthYearPickerView.kt#4no5a7");
                String label2 = FormFieldMonthYearPickerView_q06mbcM$lambda$0(stateCollectAsState).getLabel();
                boolean zIsEnabled2 = FormFieldMonthYearPickerView_q06mbcM$lambda$0(stateCollectAsState).isEnabled();
                boolean zIsReadOnly2 = FormFieldMonthYearPickerView_q06mbcM$lambda$0(stateCollectAsState).isReadOnly();
                boolean zIsFocused2 = FormFieldMonthYearPickerView_q06mbcM$lambda$0(stateCollectAsState).isFocused();
                boolean hasRequiredFieldError2 = FormFieldMonthYearPickerView_q06mbcM$lambda$0(stateCollectAsState).getHasRequiredFieldError();
                validationError = FormFieldMonthYearPickerView_q06mbcM$lambda$0(stateCollectAsState).getValidationError();
                if (validationError != null) {
                    message = validationError.getMessage();
                } else {
                    message = null;
                }
                if (FormFieldMonthYearPickerView_q06mbcM$lambda$0(stateCollectAsState).getHasRequiredFieldError()) {
                    secondaryText = Color.INSTANCE.m6621getRed0d7_KjU();
                } else if (FormFieldMonthYearPickerView_q06mbcM$lambda$0(stateCollectAsState).getHasWarning()) {
                    secondaryText = ColorsKt.getWarningOrange();
                } else {
                    secondaryText = ColorKt.getSecondaryText();
                }
                long j2 = secondaryText;
                ComposableLambda composableLambdaRememberComposableLambda3 = ComposableLambdaKt.rememberComposableLambda(-841066758, true, new Function3() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldMonthYearPickerViewKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj2, Object obj3, Object obj4) {
                        return FormFieldMonthYearPickerViewKt.FormFieldMonthYearPickerView_q06mbcM$lambda$4$0(display2, stateCollectAsState, (Dp) obj2, (Composer) obj3, ((Integer) obj4).intValue());
                    }
                }, composerStartRestartGroup, 54);
                ComposableLambda composableLambdaRememberComposableLambda4 = ComposableLambdaKt.rememberComposableLambda(1162519183, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldMonthYearPickerViewKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj2, Object obj3) {
                        return FormFieldMonthYearPickerViewKt.FormFieldMonthYearPickerView_q06mbcM$lambda$4$1(stateCollectAsState, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                }, composerStartRestartGroup, 54);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1157537974, "CC(remember):FormFieldMonthYearPickerView.kt#9igjgp");
                zChangedInstance = composerStartRestartGroup.changedInstance(coroutineScope) | composerStartRestartGroup.changedInstance(context) | composerStartRestartGroup.changedInstance(focusManager) | composerStartRestartGroup.changedInstance(viewModel);
                Object objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                if (zChangedInstance) {
                    context2 = context;
                    mutableState2 = mutableState;
                    str = null;
                    z2 = false;
                    obj = new Function0() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldMonthYearPickerViewKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return FormFieldMonthYearPickerViewKt.FormFieldMonthYearPickerView_q06mbcM$lambda$4$2$0(coroutineScope, context2, focusManager, viewModel, mutableState2);
                        }
                    };
                    viewModel = viewModel;
                    composerStartRestartGroup.updateRememberedValue(obj);
                } else {
                    context2 = context;
                    mutableState2 = mutableState;
                    str = null;
                    z2 = false;
                    obj = new Function0() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldMonthYearPickerViewKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return FormFieldMonthYearPickerViewKt.FormFieldMonthYearPickerView_q06mbcM$lambda$4$2$0(coroutineScope, context2, focusManager, viewModel, mutableState2);
                        }
                    };
                    viewModel = viewModel;
                    composerStartRestartGroup.updateRememberedValue(obj);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composer2 = composerStartRestartGroup;
                str2 = str;
                z3 = z2;
                modifier3 = modifier6;
                TextBoxViewKt.m10702TextBoxViewGst9eN8(null, 0.0f, dp2, label2, null, null, zIsEnabled2, zIsReadOnly2, zIsFocused2, hasRequiredFieldError2, message, j2, 0L, color4, null, false, composableLambdaRememberComposableLambda3, composableLambdaRememberComposableLambda4, (Function0) obj, composer2, (i6 << 3) & 896, (i6 & 7168) | 14155776, 53299);
                if (FormFieldMonthYearPickerView_q06mbcM$lambda$2(mutableState2)) {
                    localDateNow = LocalDate.now();
                    value = FormFieldMonthYearPickerView_q06mbcM$lambda$0(stateCollectAsState).getValue();
                    maxValue = FormFieldMonthYearPickerView_q06mbcM$lambda$0(stateCollectAsState).getMaxValue();
                    if (maxValue != null) {
                        year = LocalDate.MAX.getYear();
                    } else {
                        year = LocalDate.MAX.getYear();
                    }
                    if (value != null) {
                        year2 = value.getYear();
                    } else {
                        year2 = localDateNow.getYear();
                    }
                    if (value != null) {
                        monthValue = localDateNow.getMonthValue();
                    } else {
                        monthValue = localDateNow.getMonthValue();
                    }
                    if (year2 > year) {
                        monthValue = localDateNow.getMonthValue();
                        i7 = year;
                    } else {
                        i7 = year2;
                    }
                    i8 = monthValue - 1;
                    minValue = FormFieldMonthYearPickerView_q06mbcM$lambda$0(stateCollectAsState).getMinValue();
                    if (minValue != null) {
                        date = DateExtensionsKt.toDate(MonthYearInputEditControlKt.getDEFAULT_MIN_DATE());
                    } else {
                        date = DateExtensionsKt.toDate(MonthYearInputEditControlKt.getDEFAULT_MIN_DATE());
                    }
                    time = date.getTime();
                    maxValue2 = FormFieldMonthYearPickerView_q06mbcM$lambda$0(stateCollectAsState).getMaxValue();
                    if (maxValue2 != null) {
                        date2 = DateExtensionsKt.toDate(MonthYearInputEditControlKt.getDEFAULT_MAX_DATE());
                    } else {
                        date2 = DateExtensionsKt.toDate(MonthYearInputEditControlKt.getDEFAULT_MAX_DATE());
                    }
                    time2 = date2.getTime();
                    Intrinsics.checkNotNull(context2, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
                    appCompatActivity = (AppCompatActivity) context2;
                    if (FragmentUtil.canCommitFragmentTransaction(appCompatActivity)) {
                        MonthYearPickerDialogFragment instance$default2 = MonthYearPickerDialogFragment.Companion.getInstance$default(MonthYearPickerDialogFragment.INSTANCE, i8, i7, time, time2, 0, 16, null);
                        instance$default2.show(appCompatActivity.getSupportFragmentManager(), str2);
                        instance$default2.setDateChangeListener(new MonthYearPickerDialog.DateChangeListener() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldMonthYearPickerViewKt$FormFieldMonthYearPickerView$1$4
                            @Override // com.cccis.framework.monthYearPicker.MonthYearPickerDialog.DateChangeListener
                            public void onDateChanged(int year3, int monthOfYear) {
                            }

                            @Override // com.cccis.framework.monthYearPicker.MonthYearPickerDialog.DateChangeListener
                            public void onDateSet(int year3, int monthOfYear) {
                                LocalDate localDateOf4 = LocalDate.of(year3, monthOfYear + 1, 1);
                                Function1<LocalDateTime, Unit> function1 = onValueChanged;
                                Intrinsics.checkNotNull(localDateOf4);
                                function1.invoke(FormFieldMonthYearPickerViewKt.toKotlinLocalDateTime(localDateOf4));
                                viewModel.onFocusChanged(false);
                                FormFieldMonthYearPickerViewKt.FormFieldMonthYearPickerView_q06mbcM$lambda$3(mutableState2, false);
                            }
                        });
                    }
                    FormFieldMonthYearPickerView_q06mbcM$lambda$3(mutableState2, z3);
                }
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                color3 = color4;
            }
            dp3 = dp2;
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldMonthYearPickerViewKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj2, Object obj3) {
                        return FormFieldMonthYearPickerViewKt.FormFieldMonthYearPickerView_q06mbcM$lambda$5(modifier3, dp3, viewModel, color3, onValueChanged, i, i2, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                });
            }
        }
        i3 |= 48;
        dp2 = dp;
        if ((i & 384) == 0) {
            if (composerStartRestartGroup.changedInstance(viewModel)) {
                i10 = 256;
            } else {
                i10 = 128;
            }
            i3 |= i10;
        }
        i4 = i2 & 8;
        if (i4 != 0) {
            if ((i & 3072) == 0) {
                color2 = color;
                if (composerStartRestartGroup.changed(color2)) {
                    i5 = 2048;
                } else {
                    i5 = 1024;
                }
                i3 |= i5;
            }
            if ((i & 24576) == 0) {
                if (composerStartRestartGroup.changedInstance(onValueChanged)) {
                    i9 = 16384;
                } else {
                    i9 = 8192;
                }
                i3 |= i9;
            }
            i6 = i3;
            if ((i6 & 9363) != 9362) {
                z = true;
            } else {
                z = false;
            }
            if (composerStartRestartGroup.shouldExecute(z, i6 & 1)) {
                composer2 = composerStartRestartGroup;
                composer2.skipToGroupEnd();
                modifier3 = modifier2;
                color3 = color2;
            } else {
                if (i11 != 0) {
                    modifier4 = Modifier.INSTANCE;
                } else {
                    modifier4 = modifier2;
                }
                if (i12 != 0) {
                    dp2 = null;
                }
                if (i4 != 0) {
                    color4 = null;
                } else {
                    color4 = color2;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1999423249, i6, -1, "com.cccis.cccone.app.ui.compose.component.form.FormFieldMonthYearPickerView (FormFieldMonthYearPickerView.kt:51)");
                }
                ProvidableCompositionLocal<Context> localContext3 = AndroidCompositionLocals_androidKt.getLocalContext();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                Object objConsume5 = composerStartRestartGroup.consume(localContext3);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                context = (Context) objConsume5;
                ProvidableCompositionLocal<FocusManager> localFocusManager3 = CompositionLocalsKt.getLocalFocusManager();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                Object objConsume6 = composerStartRestartGroup.consume(localFocusManager3);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                focusManager = (FocusManager) objConsume6;
                stateCollectAsState = SnapshotStateKt.collectAsState(viewModel.getModel(), null, composerStartRestartGroup, 0, 1);
                final String display3 = FormFieldMonthYearPickerView_q06mbcM$lambda$0(stateCollectAsState).getDisplay();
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
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1595346031, "CC(remember):FormFieldMonthYearPickerView.kt#9igjgp");
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    MutableState mutableStateMutableStateOf$default3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(mutableStateMutableStateOf$default3);
                    objRememberedValue2 = mutableStateMutableStateOf$default3;
                }
                mutableState = (MutableState) objRememberedValue2;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy3 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                int iHashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap3 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifier4);
                dp2 = dp2;
                constructor = ComposeUiNode.INSTANCE.getConstructor();
                Modifier modifier7 = modifier4;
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
                Updater.m5697setimpl(composerM5689constructorimpl3, measurePolicyMaybeCachedBoxMeasurePolicy3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m5697setimpl(composerM5689constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m5693initimpl(composerM5689constructorimpl3, Integer.valueOf(iHashCode3), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m5695reconcileimpl(composerM5689constructorimpl3, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m5697setimpl(composerM5689constructorimpl3, modifierMaterializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance3 = BoxScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1525438138, "C73@3155L664,92@3845L330,100@4198L289,60@2574L1923:FormFieldMonthYearPickerView.kt#4no5a7");
                String label3 = FormFieldMonthYearPickerView_q06mbcM$lambda$0(stateCollectAsState).getLabel();
                boolean zIsEnabled3 = FormFieldMonthYearPickerView_q06mbcM$lambda$0(stateCollectAsState).isEnabled();
                boolean zIsReadOnly3 = FormFieldMonthYearPickerView_q06mbcM$lambda$0(stateCollectAsState).isReadOnly();
                boolean zIsFocused3 = FormFieldMonthYearPickerView_q06mbcM$lambda$0(stateCollectAsState).isFocused();
                boolean hasRequiredFieldError3 = FormFieldMonthYearPickerView_q06mbcM$lambda$0(stateCollectAsState).getHasRequiredFieldError();
                validationError = FormFieldMonthYearPickerView_q06mbcM$lambda$0(stateCollectAsState).getValidationError();
                if (validationError != null) {
                    message = validationError.getMessage();
                } else {
                    message = null;
                }
                if (FormFieldMonthYearPickerView_q06mbcM$lambda$0(stateCollectAsState).getHasRequiredFieldError()) {
                    secondaryText = Color.INSTANCE.m6621getRed0d7_KjU();
                } else if (FormFieldMonthYearPickerView_q06mbcM$lambda$0(stateCollectAsState).getHasWarning()) {
                    secondaryText = ColorsKt.getWarningOrange();
                } else {
                    secondaryText = ColorKt.getSecondaryText();
                }
                long j3 = secondaryText;
                ComposableLambda composableLambdaRememberComposableLambda5 = ComposableLambdaKt.rememberComposableLambda(-841066758, true, new Function3() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldMonthYearPickerViewKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj2, Object obj3, Object obj4) {
                        return FormFieldMonthYearPickerViewKt.FormFieldMonthYearPickerView_q06mbcM$lambda$4$0(display3, stateCollectAsState, (Dp) obj2, (Composer) obj3, ((Integer) obj4).intValue());
                    }
                }, composerStartRestartGroup, 54);
                ComposableLambda composableLambdaRememberComposableLambda6 = ComposableLambdaKt.rememberComposableLambda(1162519183, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldMonthYearPickerViewKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj2, Object obj3) {
                        return FormFieldMonthYearPickerViewKt.FormFieldMonthYearPickerView_q06mbcM$lambda$4$1(stateCollectAsState, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                }, composerStartRestartGroup, 54);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1157537974, "CC(remember):FormFieldMonthYearPickerView.kt#9igjgp");
                zChangedInstance = composerStartRestartGroup.changedInstance(coroutineScope) | composerStartRestartGroup.changedInstance(context) | composerStartRestartGroup.changedInstance(focusManager) | composerStartRestartGroup.changedInstance(viewModel);
                Object objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                if (zChangedInstance) {
                    context2 = context;
                    mutableState2 = mutableState;
                    str = null;
                    z2 = false;
                    obj = new Function0() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldMonthYearPickerViewKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return FormFieldMonthYearPickerViewKt.FormFieldMonthYearPickerView_q06mbcM$lambda$4$2$0(coroutineScope, context2, focusManager, viewModel, mutableState2);
                        }
                    };
                    viewModel = viewModel;
                    composerStartRestartGroup.updateRememberedValue(obj);
                } else {
                    context2 = context;
                    mutableState2 = mutableState;
                    str = null;
                    z2 = false;
                    obj = new Function0() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldMonthYearPickerViewKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return FormFieldMonthYearPickerViewKt.FormFieldMonthYearPickerView_q06mbcM$lambda$4$2$0(coroutineScope, context2, focusManager, viewModel, mutableState2);
                        }
                    };
                    viewModel = viewModel;
                    composerStartRestartGroup.updateRememberedValue(obj);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composer2 = composerStartRestartGroup;
                str2 = str;
                z3 = z2;
                modifier3 = modifier7;
                TextBoxViewKt.m10702TextBoxViewGst9eN8(null, 0.0f, dp2, label3, null, null, zIsEnabled3, zIsReadOnly3, zIsFocused3, hasRequiredFieldError3, message, j3, 0L, color4, null, false, composableLambdaRememberComposableLambda5, composableLambdaRememberComposableLambda6, (Function0) obj, composer2, (i6 << 3) & 896, (i6 & 7168) | 14155776, 53299);
                if (FormFieldMonthYearPickerView_q06mbcM$lambda$2(mutableState2)) {
                    localDateNow = LocalDate.now();
                    value = FormFieldMonthYearPickerView_q06mbcM$lambda$0(stateCollectAsState).getValue();
                    maxValue = FormFieldMonthYearPickerView_q06mbcM$lambda$0(stateCollectAsState).getMaxValue();
                    if (maxValue != null) {
                        year = LocalDate.MAX.getYear();
                    } else {
                        year = LocalDate.MAX.getYear();
                    }
                    if (value != null) {
                        year2 = value.getYear();
                    } else {
                        year2 = localDateNow.getYear();
                    }
                    if (value != null) {
                        monthValue = localDateNow.getMonthValue();
                    } else {
                        monthValue = localDateNow.getMonthValue();
                    }
                    if (year2 > year) {
                        monthValue = localDateNow.getMonthValue();
                        i7 = year;
                    } else {
                        i7 = year2;
                    }
                    i8 = monthValue - 1;
                    minValue = FormFieldMonthYearPickerView_q06mbcM$lambda$0(stateCollectAsState).getMinValue();
                    if (minValue != null) {
                        date = DateExtensionsKt.toDate(MonthYearInputEditControlKt.getDEFAULT_MIN_DATE());
                    } else {
                        date = DateExtensionsKt.toDate(MonthYearInputEditControlKt.getDEFAULT_MIN_DATE());
                    }
                    time = date.getTime();
                    maxValue2 = FormFieldMonthYearPickerView_q06mbcM$lambda$0(stateCollectAsState).getMaxValue();
                    if (maxValue2 != null) {
                        date2 = DateExtensionsKt.toDate(MonthYearInputEditControlKt.getDEFAULT_MAX_DATE());
                    } else {
                        date2 = DateExtensionsKt.toDate(MonthYearInputEditControlKt.getDEFAULT_MAX_DATE());
                    }
                    time2 = date2.getTime();
                    Intrinsics.checkNotNull(context2, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
                    appCompatActivity = (AppCompatActivity) context2;
                    if (FragmentUtil.canCommitFragmentTransaction(appCompatActivity)) {
                        MonthYearPickerDialogFragment instance$default3 = MonthYearPickerDialogFragment.Companion.getInstance$default(MonthYearPickerDialogFragment.INSTANCE, i8, i7, time, time2, 0, 16, null);
                        instance$default3.show(appCompatActivity.getSupportFragmentManager(), str2);
                        instance$default3.setDateChangeListener(new MonthYearPickerDialog.DateChangeListener() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldMonthYearPickerViewKt$FormFieldMonthYearPickerView$1$4
                            @Override // com.cccis.framework.monthYearPicker.MonthYearPickerDialog.DateChangeListener
                            public void onDateChanged(int year3, int monthOfYear) {
                            }

                            @Override // com.cccis.framework.monthYearPicker.MonthYearPickerDialog.DateChangeListener
                            public void onDateSet(int year3, int monthOfYear) {
                                LocalDate localDateOf4 = LocalDate.of(year3, monthOfYear + 1, 1);
                                Function1<LocalDateTime, Unit> function1 = onValueChanged;
                                Intrinsics.checkNotNull(localDateOf4);
                                function1.invoke(FormFieldMonthYearPickerViewKt.toKotlinLocalDateTime(localDateOf4));
                                viewModel.onFocusChanged(false);
                                FormFieldMonthYearPickerViewKt.FormFieldMonthYearPickerView_q06mbcM$lambda$3(mutableState2, false);
                            }
                        });
                    }
                    FormFieldMonthYearPickerView_q06mbcM$lambda$3(mutableState2, z3);
                }
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                color3 = color4;
            }
            dp3 = dp2;
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldMonthYearPickerViewKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj2, Object obj3) {
                        return FormFieldMonthYearPickerViewKt.FormFieldMonthYearPickerView_q06mbcM$lambda$5(modifier3, dp3, viewModel, color3, onValueChanged, i, i2, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                });
            }
        }
        i3 |= 3072;
        color2 = color;
        if ((i & 24576) == 0) {
            if (composerStartRestartGroup.changedInstance(onValueChanged)) {
                i9 = 16384;
            } else {
                i9 = 8192;
            }
            i3 |= i9;
        }
        i6 = i3;
        if ((i6 & 9363) != 9362) {
            z = true;
        } else {
            z = false;
        }
        if (composerStartRestartGroup.shouldExecute(z, i6 & 1)) {
            composer2 = composerStartRestartGroup;
            composer2.skipToGroupEnd();
            modifier3 = modifier2;
            color3 = color2;
        } else {
            if (i11 != 0) {
                modifier4 = Modifier.INSTANCE;
            } else {
                modifier4 = modifier2;
            }
            if (i12 != 0) {
                dp2 = null;
            }
            if (i4 != 0) {
                color4 = null;
            } else {
                color4 = color2;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1999423249, i6, -1, "com.cccis.cccone.app.ui.compose.component.form.FormFieldMonthYearPickerView (FormFieldMonthYearPickerView.kt:51)");
            }
            ProvidableCompositionLocal<Context> localContext4 = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume7 = composerStartRestartGroup.consume(localContext4);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            context = (Context) objConsume7;
            ProvidableCompositionLocal<FocusManager> localFocusManager4 = CompositionLocalsKt.getLocalFocusManager();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume8 = composerStartRestartGroup.consume(localFocusManager4);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            focusManager = (FocusManager) objConsume8;
            stateCollectAsState = SnapshotStateKt.collectAsState(viewModel.getModel(), null, composerStartRestartGroup, 0, 1);
            final String display4 = FormFieldMonthYearPickerView_q06mbcM$lambda$0(stateCollectAsState).getDisplay();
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
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1595346031, "CC(remember):FormFieldMonthYearPickerView.kt#9igjgp");
            objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                MutableState mutableStateMutableStateOf$default4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(mutableStateMutableStateOf$default4);
                objRememberedValue2 = mutableStateMutableStateOf$default4;
            }
            mutableState = (MutableState) objRememberedValue2;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy4 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap4 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier4 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifier4);
            dp2 = dp2;
            constructor = ComposeUiNode.INSTANCE.getConstructor();
            Modifier modifier8 = modifier4;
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
            Updater.m5697setimpl(composerM5689constructorimpl4, measurePolicyMaybeCachedBoxMeasurePolicy4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5697setimpl(composerM5689constructorimpl4, currentCompositionLocalMap4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m5693initimpl(composerM5689constructorimpl4, Integer.valueOf(iHashCode4), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m5695reconcileimpl(composerM5689constructorimpl4, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m5697setimpl(composerM5689constructorimpl4, modifierMaterializeModifier4, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance4 = BoxScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1525438138, "C73@3155L664,92@3845L330,100@4198L289,60@2574L1923:FormFieldMonthYearPickerView.kt#4no5a7");
            String label4 = FormFieldMonthYearPickerView_q06mbcM$lambda$0(stateCollectAsState).getLabel();
            boolean zIsEnabled4 = FormFieldMonthYearPickerView_q06mbcM$lambda$0(stateCollectAsState).isEnabled();
            boolean zIsReadOnly4 = FormFieldMonthYearPickerView_q06mbcM$lambda$0(stateCollectAsState).isReadOnly();
            boolean zIsFocused4 = FormFieldMonthYearPickerView_q06mbcM$lambda$0(stateCollectAsState).isFocused();
            boolean hasRequiredFieldError4 = FormFieldMonthYearPickerView_q06mbcM$lambda$0(stateCollectAsState).getHasRequiredFieldError();
            validationError = FormFieldMonthYearPickerView_q06mbcM$lambda$0(stateCollectAsState).getValidationError();
            if (validationError != null) {
                message = validationError.getMessage();
            } else {
                message = null;
            }
            if (FormFieldMonthYearPickerView_q06mbcM$lambda$0(stateCollectAsState).getHasRequiredFieldError()) {
                secondaryText = Color.INSTANCE.m6621getRed0d7_KjU();
            } else if (FormFieldMonthYearPickerView_q06mbcM$lambda$0(stateCollectAsState).getHasWarning()) {
                secondaryText = ColorsKt.getWarningOrange();
            } else {
                secondaryText = ColorKt.getSecondaryText();
            }
            long j4 = secondaryText;
            ComposableLambda composableLambdaRememberComposableLambda7 = ComposableLambdaKt.rememberComposableLambda(-841066758, true, new Function3() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldMonthYearPickerViewKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj2, Object obj3, Object obj4) {
                    return FormFieldMonthYearPickerViewKt.FormFieldMonthYearPickerView_q06mbcM$lambda$4$0(display4, stateCollectAsState, (Dp) obj2, (Composer) obj3, ((Integer) obj4).intValue());
                }
            }, composerStartRestartGroup, 54);
            ComposableLambda composableLambdaRememberComposableLambda8 = ComposableLambdaKt.rememberComposableLambda(1162519183, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldMonthYearPickerViewKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return FormFieldMonthYearPickerViewKt.FormFieldMonthYearPickerView_q06mbcM$lambda$4$1(stateCollectAsState, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composerStartRestartGroup, 54);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1157537974, "CC(remember):FormFieldMonthYearPickerView.kt#9igjgp");
            zChangedInstance = composerStartRestartGroup.changedInstance(coroutineScope) | composerStartRestartGroup.changedInstance(context) | composerStartRestartGroup.changedInstance(focusManager) | composerStartRestartGroup.changedInstance(viewModel);
            Object objRememberedValue6 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance) {
                context2 = context;
                mutableState2 = mutableState;
                str = null;
                z2 = false;
                obj = new Function0() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldMonthYearPickerViewKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return FormFieldMonthYearPickerViewKt.FormFieldMonthYearPickerView_q06mbcM$lambda$4$2$0(coroutineScope, context2, focusManager, viewModel, mutableState2);
                    }
                };
                viewModel = viewModel;
                composerStartRestartGroup.updateRememberedValue(obj);
            } else {
                context2 = context;
                mutableState2 = mutableState;
                str = null;
                z2 = false;
                obj = new Function0() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldMonthYearPickerViewKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return FormFieldMonthYearPickerViewKt.FormFieldMonthYearPickerView_q06mbcM$lambda$4$2$0(coroutineScope, context2, focusManager, viewModel, mutableState2);
                    }
                };
                viewModel = viewModel;
                composerStartRestartGroup.updateRememberedValue(obj);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composer2 = composerStartRestartGroup;
            str2 = str;
            z3 = z2;
            modifier3 = modifier8;
            TextBoxViewKt.m10702TextBoxViewGst9eN8(null, 0.0f, dp2, label4, null, null, zIsEnabled4, zIsReadOnly4, zIsFocused4, hasRequiredFieldError4, message, j4, 0L, color4, null, false, composableLambdaRememberComposableLambda7, composableLambdaRememberComposableLambda8, (Function0) obj, composer2, (i6 << 3) & 896, (i6 & 7168) | 14155776, 53299);
            if (FormFieldMonthYearPickerView_q06mbcM$lambda$2(mutableState2)) {
                localDateNow = LocalDate.now();
                value = FormFieldMonthYearPickerView_q06mbcM$lambda$0(stateCollectAsState).getValue();
                maxValue = FormFieldMonthYearPickerView_q06mbcM$lambda$0(stateCollectAsState).getMaxValue();
                if (maxValue != null) {
                    year = LocalDate.MAX.getYear();
                } else {
                    year = LocalDate.MAX.getYear();
                }
                if (value != null) {
                    year2 = value.getYear();
                } else {
                    year2 = localDateNow.getYear();
                }
                if (value != null) {
                    monthValue = localDateNow.getMonthValue();
                } else {
                    monthValue = localDateNow.getMonthValue();
                }
                if (year2 > year) {
                    monthValue = localDateNow.getMonthValue();
                    i7 = year;
                } else {
                    i7 = year2;
                }
                i8 = monthValue - 1;
                minValue = FormFieldMonthYearPickerView_q06mbcM$lambda$0(stateCollectAsState).getMinValue();
                if (minValue != null) {
                    date = DateExtensionsKt.toDate(MonthYearInputEditControlKt.getDEFAULT_MIN_DATE());
                } else {
                    date = DateExtensionsKt.toDate(MonthYearInputEditControlKt.getDEFAULT_MIN_DATE());
                }
                time = date.getTime();
                maxValue2 = FormFieldMonthYearPickerView_q06mbcM$lambda$0(stateCollectAsState).getMaxValue();
                if (maxValue2 != null) {
                    date2 = DateExtensionsKt.toDate(MonthYearInputEditControlKt.getDEFAULT_MAX_DATE());
                } else {
                    date2 = DateExtensionsKt.toDate(MonthYearInputEditControlKt.getDEFAULT_MAX_DATE());
                }
                time2 = date2.getTime();
                Intrinsics.checkNotNull(context2, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
                appCompatActivity = (AppCompatActivity) context2;
                if (FragmentUtil.canCommitFragmentTransaction(appCompatActivity)) {
                    MonthYearPickerDialogFragment instance$default4 = MonthYearPickerDialogFragment.Companion.getInstance$default(MonthYearPickerDialogFragment.INSTANCE, i8, i7, time, time2, 0, 16, null);
                    instance$default4.show(appCompatActivity.getSupportFragmentManager(), str2);
                    instance$default4.setDateChangeListener(new MonthYearPickerDialog.DateChangeListener() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldMonthYearPickerViewKt$FormFieldMonthYearPickerView$1$4
                        @Override // com.cccis.framework.monthYearPicker.MonthYearPickerDialog.DateChangeListener
                        public void onDateChanged(int year3, int monthOfYear) {
                        }

                        @Override // com.cccis.framework.monthYearPicker.MonthYearPickerDialog.DateChangeListener
                        public void onDateSet(int year3, int monthOfYear) {
                            LocalDate localDateOf4 = LocalDate.of(year3, monthOfYear + 1, 1);
                            Function1<LocalDateTime, Unit> function1 = onValueChanged;
                            Intrinsics.checkNotNull(localDateOf4);
                            function1.invoke(FormFieldMonthYearPickerViewKt.toKotlinLocalDateTime(localDateOf4));
                            viewModel.onFocusChanged(false);
                            FormFieldMonthYearPickerViewKt.FormFieldMonthYearPickerView_q06mbcM$lambda$3(mutableState2, false);
                        }
                    });
                }
                FormFieldMonthYearPickerView_q06mbcM$lambda$3(mutableState2, z3);
            }
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            color3 = color4;
        }
        dp3 = dp2;
        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldMonthYearPickerViewKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return FormFieldMonthYearPickerViewKt.FormFieldMonthYearPickerView_q06mbcM$lambda$5(modifier3, dp3, viewModel, color3, onValueChanged, i, i2, (Composer) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    private static final boolean FormFieldMonthYearPickerView_q06mbcM$lambda$2(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void FormFieldMonthYearPickerView_q06mbcM$lambda$3(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FormFieldMonthYearPickerView_q06mbcM$lambda$4$0(String str, State state, Dp dp, Composer composer, int i) {
        long jM6586copywmQWz5c$default;
        ComposerKt.sourceInformation(composer, "CN(it:c#ui.unit.Dp):FormFieldMonthYearPickerView.kt#4no5a7");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-841066758, i, -1, "com.cccis.cccone.app.ui.compose.component.form.FormFieldMonthYearPickerView.<anonymous>.<anonymous> (FormFieldMonthYearPickerView.kt:74)");
            }
            if (!StringsKt.isBlank(str)) {
                composer.startReplaceGroup(619484434);
                ComposerKt.sourceInformation(composer, "75@3218L150");
                TextKt.m4297TextNvy7gAk(str, null, ColorKt.getPrimaryText(), null, TextUnitKt.getSp(15), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 24960, 0, 262122);
                composer.endReplaceGroup();
            } else {
                composer.startReplaceGroup(619685779);
                ComposerKt.sourceInformation(composer, "81@3414L373");
                String placeholder = FormFieldMonthYearPickerView_q06mbcM$lambda$0(state).getPlaceholder();
                if (placeholder == null) {
                    placeholder = "";
                }
                long sp = TextUnitKt.getSp(15);
                if (FormFieldMonthYearPickerView_q06mbcM$lambda$0(state).isFocused()) {
                    jM6586copywmQWz5c$default = ColorsKt.getPrimaryBlue();
                } else {
                    jM6586copywmQWz5c$default = Color.m6586copywmQWz5c$default(ColorKt.getLightGrey(), FormFieldMonthYearPickerView_q06mbcM$lambda$0(state).isEnabled() ? 1.0f : 0.5f, 0.0f, 0.0f, 0.0f, 14, null);
                }
                TextKt.m4297TextNvy7gAk(placeholder, null, jM6586copywmQWz5c$default, null, sp, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 24576, 0, 262122);
                composer.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FormFieldMonthYearPickerView_q06mbcM$lambda$4$1(State state, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C94@3900L52,93@3863L298:FormFieldMonthYearPickerView.kt#4no5a7");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1162519183, i, -1, "com.cccis.cccone.app.ui.compose.component.form.FormFieldMonthYearPickerView.<anonymous>.<anonymous> (FormFieldMonthYearPickerView.kt:93)");
            }
            ImageKt.Image(PainterResources_androidKt.painterResource(R.drawable.ic_account_calendar, composer, 0), (String) null, SizeKt.m2092sizeVpY3zN4(Modifier.INSTANCE, Dp.m9424constructorimpl(20.0f), Dp.m9424constructorimpl(14.0f)), (Alignment) null, (ContentScale) null, (!FormFieldMonthYearPickerView_q06mbcM$lambda$0(state).isEnabled() || FormFieldMonthYearPickerView_q06mbcM$lambda$0(state).isReadOnly()) ? 0.5f : 1.0f, (ColorFilter) null, composer, Painter.$stable | 432, 88);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FormFieldMonthYearPickerView_q06mbcM$lambda$4$2$0(CoroutineScope coroutineScope, Context context, FocusManager focusManager, FormFieldPropertyViewModel formFieldPropertyViewModel, MutableState mutableState) {
        BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new FormFieldMonthYearPickerViewKt$FormFieldMonthYearPickerView$1$3$1$1(context, focusManager, formFieldPropertyViewModel, mutableState, null), 3, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LocalDateTime toKotlinLocalDateTime(LocalDate localDate) {
        return LocalDateTimeKt.LocalDateTime(localDate.getYear(), localDate.getMonthValue(), localDate.getDayOfMonth(), 0, 0, 0, 0);
    }

    private static final FormFieldProperty<LocalDateTime> FormFieldMonthYearPickerView_q06mbcM$lambda$0(State<FormFieldProperty<LocalDateTime>> state) {
        return state.getValue();
    }
}
