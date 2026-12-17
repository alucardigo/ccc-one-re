package com.cccis.cccone.views.workFile.common.photoDetail;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.WindowInsets;
import androidx.compose.foundation.layout.WindowInsets_androidKt;
import androidx.compose.foundation.relocation.BringIntoViewRequester;
import androidx.compose.foundation.relocation.BringIntoViewRequesterKt;
import androidx.compose.foundation.text.KeyboardOptions;
import androidx.compose.foundation.text.selection.TextSelectionColors;
import androidx.compose.material3.TextFieldColors;
import androidx.compose.material3.TextFieldDefaults;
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
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.focus.FocusChangedModifierKt;
import androidx.compose.ui.focus.FocusManager;
import androidx.compose.ui.focus.FocusRequester;
import androidx.compose.ui.focus.FocusRequesterModifierKt;
import androidx.compose.ui.focus.FocusState;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.PlatformTextStyle;
import androidx.compose.ui.text.TextRange;
import androidx.compose.ui.text.TextRangeKt;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontSynthesis;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.input.KeyboardType;
import androidx.compose.ui.text.input.PlatformImeOptions;
import androidx.compose.ui.text.input.TextFieldValue;
import androidx.compose.ui.text.input.VisualTransformation;
import androidx.compose.ui.text.intl.LocaleList;
import androidx.compose.ui.text.style.BaselineShift;
import androidx.compose.ui.text.style.LineHeightStyle;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextGeometricTransform;
import androidx.compose.ui.text.style.TextIndent;
import androidx.compose.ui.text.style.TextMotion;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.cccis.cccone.app.ui.compose.component.CCCTextFieldKt;
import com.cccis.cccone.app.ui.compose.component.TextBoxLabelPosition;
import com.cccis.cccone.app.ui.compose.component.TextBoxViewKt;
import com.cccis.cccone.app.ui.compose.component.form.FormFieldDropDownViewKt;
import com.cccis.cccone.app.ui.compose.component.form.FormFieldNotesTextFieldViewKt;
import com.cccis.cccone.app.ui.compose.component.form.FormFieldTextFieldViewKt;
import com.cccis.cccone.app.ui.compose.component.form.FormFieldTextFieldViewKt$FormFieldTextFieldView$1$1;
import com.cccis.cccone.app.ui.compose.component.form.FormFieldTextFieldViewKt$FormFieldTextFieldView$2$1;
import com.cccis.cccone.app.ui.compose.theme.ColorKt;
import com.cccis.cccone.app.ui.inputFilter.CCCDecimalNumberFormatter;
import com.cccis.cccone.app.ui.inputFilter.EmojiInputFilter;
import com.cccis.cccone.app.ui.inputFilter.ITextInputFilter;
import com.cccis.cccone.app.ui.inputFilter.InvalidCharacterInputFilter;
import com.cccis.cccone.app.ui.inputFilter.MaxLengthInputFilter;
import com.cccis.cccone.domainObjects.rfcloud.repairOrder.RepairPhase;
import com.cccis.cccone.rfmobilex.workfilecommon.photoDetail.PhotoDetailModel;
import com.cccis.cccone.rfmobilex.workfilecommon.photoDetail.PhotoDetailViewModel;
import com.cccis.cccone.xrfmobile.ColorsKt;
import com.cccis.cccone.xrfmobile.core.ui.componentModel.DropDownFieldProperty;
import com.cccis.cccone.xrfmobile.core.ui.componentModel.DropDownFormFieldPropertyViewModel;
import com.cccis.cccone.xrfmobile.core.ui.componentModel.FormFieldProperty;
import com.cccis.cccone.xrfmobile.core.ui.componentModel.FormFieldPropertyViewModel;
import com.cccis.cccone.xrfmobile.core.ui.componentModel.FormFieldValidationError;
import com.cccis.cccone.xrfmobile.core.ui.componentModel.PickerItem;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: WorkfilePhotoDetailView.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u001a\u001f\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005H\u0007¢\u0006\u0002\u0010\u0006¨\u0006\u0007²\u0006\n\u0010\b\u001a\u00020\tX\u008a\u0084\u0002²\u0006\u0010\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u008a\u0084\u0002²\u0006\u0010\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u008a\u0084\u0002²\u0006\u0010\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fX\u008a\u0084\u0002"}, d2 = {"WorkfilePhotoDetailView", "", "viewModel", "Lcom/cccis/cccone/rfmobilex/workfilecommon/photoDetail/PhotoDetailViewModel;", "modifier", "Landroidx/compose/ui/Modifier;", "(Lcom/cccis/cccone/rfmobilex/workfilecommon/photoDetail/PhotoDetailViewModel;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "androidApp", "model", "Lcom/cccis/cccone/rfmobilex/workfilecommon/photoDetail/PhotoDetailModel;", "nameModel", "Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/FormFieldProperty;", "", "notesModel", "repairPhaseModel", "Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/DropDownFieldProperty;", "Lcom/cccis/cccone/domainObjects/rfcloud/repairOrder/RepairPhase;"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class WorkfilePhotoDetailViewKt {
    static final Unit WorkfilePhotoDetailView$lambda$9(PhotoDetailViewModel photoDetailViewModel, Modifier modifier, int i, int i2, Composer composer, int i3) {
        WorkfilePhotoDetailView(photoDetailViewModel, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x04b0  */
    /* JADX WARN: Code duplicated, block: B:102:0x04bf  */
    /* JADX WARN: Code duplicated, block: B:105:0x04f3  */
    /* JADX WARN: Code duplicated, block: B:109:0x0505  */
    /* JADX WARN: Code duplicated, block: B:112:0x055e  */
    /* JADX WARN: Code duplicated, block: B:113:0x0563  */
    /* JADX WARN: Code duplicated, block: B:116:0x056f  */
    /* JADX WARN: Code duplicated, block: B:118:0x0576  */
    /* JADX WARN: Code duplicated, block: B:120:0x0580  */
    /* JADX WARN: Code duplicated, block: B:121:0x0585  */
    /* JADX WARN: Code duplicated, block: B:124:0x068d  */
    /* JADX WARN: Code duplicated, block: B:127:0x0699  */
    /* JADX WARN: Code duplicated, block: B:128:0x069d  */
    /* JADX WARN: Code duplicated, block: B:131:0x071a  */
    /* JADX WARN: Code duplicated, block: B:133:0x0722  */
    /* JADX WARN: Code duplicated, block: B:136:0x0751  */
    /* JADX WARN: Code duplicated, block: B:138:0x0784  */
    /* JADX WARN: Code duplicated, block: B:140:0x078c  */
    /* JADX WARN: Code duplicated, block: B:142:0x07ab  */
    /* JADX WARN: Code duplicated, block: B:145:0x07fa  */
    /* JADX WARN: Code duplicated, block: B:147:0x0800  */
    /* JADX WARN: Code duplicated, block: B:150:0x080a  */
    /* JADX WARN: Code duplicated, block: B:152:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:23:0x004b  */
    /* JADX WARN: Code duplicated, block: B:24:0x004d  */
    /* JADX WARN: Code duplicated, block: B:27:0x0056 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:28:0x0058  */
    /* JADX WARN: Code duplicated, block: B:29:0x005d  */
    /* JADX WARN: Code duplicated, block: B:32:0x0064  */
    /* JADX WARN: Code duplicated, block: B:35:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:36:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:39:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:42:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:45:0x0127  */
    /* JADX WARN: Code duplicated, block: B:48:0x0132  */
    /* JADX WARN: Code duplicated, block: B:52:0x016d  */
    /* JADX WARN: Code duplicated, block: B:54:0x0175  */
    /* JADX WARN: Code duplicated, block: B:57:0x01db  */
    /* JADX WARN: Code duplicated, block: B:60:0x01e7  */
    /* JADX WARN: Code duplicated, block: B:61:0x01eb  */
    /* JADX WARN: Code duplicated, block: B:64:0x02a9  */
    /* JADX WARN: Code duplicated, block: B:67:0x02b5  */
    /* JADX WARN: Code duplicated, block: B:68:0x02b9  */
    /* JADX WARN: Code duplicated, block: B:71:0x034c  */
    /* JADX WARN: Code duplicated, block: B:73:0x0354  */
    /* JADX WARN: Code duplicated, block: B:76:0x0397  */
    /* JADX WARN: Code duplicated, block: B:79:0x03ed  */
    /* JADX WARN: Code duplicated, block: B:81:0x03f8  */
    /* JADX WARN: Code duplicated, block: B:82:0x0401  */
    /* JADX WARN: Code duplicated, block: B:84:0x041c  */
    /* JADX WARN: Code duplicated, block: B:87:0x0437  */
    /* JADX WARN: Code duplicated, block: B:90:0x0459  */
    /* JADX WARN: Code duplicated, block: B:94:0x0468  */
    /* JADX WARN: Code duplicated, block: B:97:0x047b  */
    /* JADX WARN: Code duplicated, block: B:98:0x048d  */
    public static final void WorkfilePhotoDetailView(final PhotoDetailViewModel viewModel, Modifier modifier, Composer composer, final int i, final int i2) {
        int i3;
        final Modifier modifier2;
        boolean z;
        final PhotoDetailViewModel photoDetailViewModel;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Modifier.Companion companion;
        State stateCollectAsState;
        State stateCollectAsState2;
        Object objConsume;
        boolean z2;
        Object objRememberedValue;
        Object objRememberedValue2;
        BringIntoViewRequester bringIntoViewRequester;
        boolean zChanged;
        WorkfilePhotoDetailViewKt$WorkfilePhotoDetailView$1$1 workfilePhotoDetailViewKt$WorkfilePhotoDetailView$1$1RememberedValue;
        int i4;
        boolean zChanged2;
        WorkfilePhotoDetailViewKt$WorkfilePhotoDetailView$2$1 workfilePhotoDetailViewKt$WorkfilePhotoDetailView$2$1RememberedValue;
        Function0<ComposeUiNode> constructor;
        Function0<ComposeUiNode> constructor2;
        FormFieldPropertyViewModel<String> name;
        boolean zChangedInstance;
        Object objRememberedValue3;
        final int iM9282getStarte0LSkKk;
        Object objRememberedValue4;
        State stateCollectAsState3;
        String strFormFieldText;
        FocusManager focusManager;
        final long jFormFieldInitialSelection;
        Object objRememberedValue5;
        final MutableState mutableState;
        Object objRememberedValue6;
        boolean z3;
        Object objRememberedValue7;
        final MutableState mutableState2;
        Object objRememberedValue8;
        String str;
        boolean zChanged3;
        FormFieldTextFieldViewKt$FormFieldTextFieldView$2$1 formFieldTextFieldViewKt$FormFieldTextFieldView$2$1RememberedValue;
        String str2;
        final FormFieldPropertyViewModel<String> formFieldPropertyViewModel;
        final VisualTransformation visualTransformation;
        final State state;
        FormFieldValidationError validationError;
        String message;
        long secondaryText;
        String str3;
        Function0<ComposeUiNode> constructor3;
        boolean zChangedInstance2;
        Object objRememberedValue9;
        boolean zChangedInstance3;
        Object objRememberedValue10;
        long jM8852getZerod9O1mEE;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Composer composerStartRestartGroup = composer.startRestartGroup(167963596);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(WorkfilePhotoDetailView)N(viewModel,modifier)33@1629L16,34@1688L16,35@1749L16,36@1822L16,37@1870L7,38@1914L3,39@1978L37,40@2054L37,42@2147L107,42@2097L157,48@2311L109,48@2260L160,54@2426L2014:WorkfilePhotoDetailView.kt#ak5mm4");
        if ((i & 6) == 0) {
            i3 = i | (composerStartRestartGroup.changedInstance(viewModel) ? 4 : 2);
        } else {
            i3 = i;
        }
        int i5 = i2 & 2;
        if (i5 == 0) {
            if ((i & 48) == 0) {
                modifier2 = modifier;
                i3 |= composerStartRestartGroup.changed(modifier2) ? 32 : 16;
            }
            if ((i3 & 19) != 18) {
                z = true;
            } else {
                z = false;
            }
            if (composerStartRestartGroup.shouldExecute(z, i3 & 1)) {
                if (i5 != 0) {
                    companion = Modifier.INSTANCE;
                } else {
                    companion = modifier2;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(167963596, i3, -1, "com.cccis.cccone.views.workFile.common.photoDetail.WorkfilePhotoDetailView (WorkfilePhotoDetailView.kt:32)");
                }
                State stateCollectAsState4 = SnapshotStateKt.collectAsState(viewModel.getModel(), null, composerStartRestartGroup, 0, 1);
                State stateCollectAsState5 = SnapshotStateKt.collectAsState(viewModel.getName().getModel(), null, composerStartRestartGroup, 0, 1);
                stateCollectAsState = SnapshotStateKt.collectAsState(viewModel.getNotes().getModel(), null, composerStartRestartGroup, 0, 1);
                stateCollectAsState2 = SnapshotStateKt.collectAsState(viewModel.getRepairPhase().getModel(), null, composerStartRestartGroup, 0, 1);
                ProvidableCompositionLocal<Density> localDensity = CompositionLocalsKt.getLocalDensity();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                objConsume = composerStartRestartGroup.consume(localDensity);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                if (WindowInsets_androidKt.getIme(WindowInsets.INSTANCE, composerStartRestartGroup, 6).getBottom((Density) objConsume) > 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1795725903, "CC(remember):WorkfilePhotoDetailView.kt#9igjgp");
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = BringIntoViewRequesterKt.BringIntoViewRequester();
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                BringIntoViewRequester bringIntoViewRequester2 = (BringIntoViewRequester) objRememberedValue;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1795723471, "CC(remember):WorkfilePhotoDetailView.kt#9igjgp");
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue2 = BringIntoViewRequesterKt.BringIntoViewRequester();
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                bringIntoViewRequester = (BringIntoViewRequester) objRememberedValue2;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                Boolean boolValueOf = Boolean.valueOf(WorkfilePhotoDetailView$lambda$1(stateCollectAsState5).isFocused());
                Boolean boolValueOf2 = Boolean.valueOf(z2);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1795720425, "CC(remember):WorkfilePhotoDetailView.kt#9igjgp");
                zChanged = composerStartRestartGroup.changed(stateCollectAsState5) | composerStartRestartGroup.changedInstance(bringIntoViewRequester2);
                workfilePhotoDetailViewKt$WorkfilePhotoDetailView$1$1RememberedValue = composerStartRestartGroup.rememberedValue();
                if (zChanged) {
                    i4 = i3;
                } else {
                    i4 = i3;
                    if (workfilePhotoDetailViewKt$WorkfilePhotoDetailView$1$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    EffectsKt.LaunchedEffect(boolValueOf, boolValueOf2, (Function2) workfilePhotoDetailViewKt$WorkfilePhotoDetailView$1$1RememberedValue, composerStartRestartGroup, 0);
                    Boolean boolValueOf3 = Boolean.valueOf(WorkfilePhotoDetailView$lambda$2(stateCollectAsState).isFocused());
                    Boolean boolValueOf4 = Boolean.valueOf(z2);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1795715175, "CC(remember):WorkfilePhotoDetailView.kt#9igjgp");
                    zChanged2 = composerStartRestartGroup.changed(stateCollectAsState) | composerStartRestartGroup.changedInstance(bringIntoViewRequester);
                    workfilePhotoDetailViewKt$WorkfilePhotoDetailView$2$1RememberedValue = composerStartRestartGroup.rememberedValue();
                    if (zChanged2 || workfilePhotoDetailViewKt$WorkfilePhotoDetailView$2$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                        workfilePhotoDetailViewKt$WorkfilePhotoDetailView$2$1RememberedValue = new WorkfilePhotoDetailViewKt$WorkfilePhotoDetailView$2$1(bringIntoViewRequester, stateCollectAsState, null);
                        composerStartRestartGroup.updateRememberedValue(workfilePhotoDetailViewKt$WorkfilePhotoDetailView$2$1RememberedValue);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    EffectsKt.LaunchedEffect(boolValueOf3, boolValueOf4, (Function2) workfilePhotoDetailViewKt$WorkfilePhotoDetailView$2$1RememberedValue, composerStartRestartGroup, 0);
                    Arrangement.HorizontalOrVertical horizontalOrVerticalM1914spacedBy0680j_4 = Arrangement.INSTANCE.m1914spacedBy0680j_4(Dp.m9424constructorimpl(0.0f));
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                    MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(horizontalOrVerticalM1914spacedBy0680j_4, Alignment.INSTANCE.getStart(), composerStartRestartGroup, 6);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                    int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                    CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion);
                    constructor = ComposeUiNode.INSTANCE.getConstructor();
                    Modifier modifier3 = companion;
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
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -986964713, "C58@2536L723,77@3269L1165:WorkfilePhotoDetailView.kt#ak5mm4");
                    Modifier modifierM2045paddingVpY3zN4 = PaddingKt.m2045paddingVpY3zN4(BackgroundKt.m1455backgroundbw27NRU$default(SizeKt.fillMaxWidth$default(BringIntoViewRequesterKt.bringIntoViewRequester(Modifier.INSTANCE, bringIntoViewRequester2), 0.0f, 1, null), Color.INSTANCE.m6624getWhite0d7_KjU(), null, 2, null), Dp.m9424constructorimpl(24.0f), Dp.m9424constructorimpl(10.0f));
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                    MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), Alignment.INSTANCE.getTop(), composerStartRestartGroup, 0);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                    int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                    CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM2045paddingVpY3zN4);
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
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -850796003, "C73@3204L31,65@2801L448:WorkfilePhotoDetailView.kt#ak5mm4");
                    Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                    name = viewModel.getName();
                    TextBoxLabelPosition textBoxLabelPosition = TextBoxLabelPosition.Left;
                    Dp dpM9422boximpl = Dp.m9422boximpl(Dp.m9424constructorimpl(0.0f));
                    Color colorM6577boximpl = Color.m6577boximpl(Color.INSTANCE.m6624getWhite0d7_KjU());
                    final Color colorM6577boximpl2 = Color.m6577boximpl(ColorKt.getDisabledGrey());
                    Color colorM6577boximpl3 = Color.m6577boximpl(Color.INSTANCE.m6624getWhite0d7_KjU());
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1690000539, "CC(remember):WorkfilePhotoDetailView.kt#9igjgp");
                    zChangedInstance = composerStartRestartGroup.changedInstance(viewModel);
                    objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                    if (zChangedInstance || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue3 = new Function1() { // from class: com.cccis.cccone.views.workFile.common.photoDetail.WorkfilePhotoDetailViewKt$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return WorkfilePhotoDetailViewKt.WorkfilePhotoDetailView$lambda$8$0$0$0(viewModel, (String) obj);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                    }
                    final Function1 function1 = (Function1) objRememberedValue3;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 389985199, "CC(FormFieldTextFieldView)N(modifier,width:c#ui.unit.Dp,viewModel,height:c#ui.unit.Dp,textAlign:c#ui.text.style.TextAlign,labelPosition,borderWidth:c#ui.unit.Dp,isErrorIgnored,supportingTextSize:c#ui.unit.TextUnit,numberFormatter,keyboardOptions,textFieldBackgroundColor:c#ui.graphics.Color,readOnlyTextColor:c#ui.graphics.Color,readOnlyBackgroundColor:c#ui.graphics.Color,visualTransformation,rightView,onChange,onChangeOfValueAndText)74@3532L29,75@3598L16,77@3717L7,80@3823L253,91@4098L34,98@4549L34,99@4622L119,99@4588L153,106@4772L854,106@4747L879,148@6519L5578,128@5633L6470:FormFieldTextFieldView.kt#4no5a7");
                    final float fM9424constructorimpl = Dp.m9424constructorimpl(38.0f);
                    iM9282getStarte0LSkKk = TextAlign.INSTANCE.m9282getStarte0LSkKk();
                    long sp = TextUnitKt.getSp(11);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1113651788, "CC(remember):FormFieldTextFieldView.kt#9igjgp");
                    objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue4 = new FocusRequester();
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                    }
                    final FocusRequester focusRequester = (FocusRequester) objRememberedValue4;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    stateCollectAsState3 = SnapshotStateKt.collectAsState(name.getModel(), null, composerStartRestartGroup, 0, 1);
                    strFormFieldText = FormFieldTextFieldViewKt.formFieldText(FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(stateCollectAsState3), null);
                    ProvidableCompositionLocal<FocusManager> localFocusManager = CompositionLocalsKt.getLocalFocusManager();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                    Object objConsume2 = composerStartRestartGroup.consume(localFocusManager);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    focusManager = (FocusManager) objConsume2;
                    jFormFieldInitialSelection = FormFieldTextFieldViewKt.formFieldInitialSelection(FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(stateCollectAsState3), strFormFieldText);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1113661324, "CC(remember):FormFieldTextFieldView.kt#9igjgp");
                    objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue5 != Composer.INSTANCE.getEmpty()) {
                        if (strFormFieldText.length() == 0) {
                            jM8852getZerod9O1mEE = TextRange.INSTANCE.m8852getZerod9O1mEE();
                        } else {
                            jM8852getZerod9O1mEE = jFormFieldInitialSelection;
                        }
                        objRememberedValue5 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(new TextFieldValue(strFormFieldText, jM8852getZerod9O1mEE, (TextRange) null, 4, (DefaultConstructorMarker) null), null, 2, null);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                    }
                    mutableState = (MutableState) objRememberedValue5;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1113669905, "CC(remember):FormFieldTextFieldView.kt#9igjgp");
                    objRememberedValue6 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue6 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
                    }
                    final MutableState mutableState3 = (MutableState) objRememberedValue6;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    if (!TextAlign.m9273equalsimpl0(iM9282getStarte0LSkKk, TextAlign.INSTANCE.m9278getEnde0LSkKk()) || TextAlign.m9273equalsimpl0(iM9282getStarte0LSkKk, TextAlign.INSTANCE.m9281getRighte0LSkKk())) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1113684337, "CC(remember):FormFieldTextFieldView.kt#9igjgp");
                    objRememberedValue7 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue7 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue7);
                    }
                    mutableState2 = (MutableState) objRememberedValue7;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    Boolean boolValueOf5 = Boolean.valueOf(FormFieldTextFieldViewKt.m10756FormFieldTextFieldView_wUVbmXQ$lambda9(mutableState2));
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1113686758, "CC(remember):FormFieldTextFieldView.kt#9igjgp");
                    objRememberedValue8 = composerStartRestartGroup.rememberedValue();
                    final boolean z4 = z3;
                    if (objRememberedValue8 == Composer.INSTANCE.getEmpty()) {
                        FormFieldTextFieldViewKt$FormFieldTextFieldView$1$1 formFieldTextFieldViewKt$FormFieldTextFieldView$1$1 = new FormFieldTextFieldViewKt$FormFieldTextFieldView$1$1(mutableState2, null);
                        composerStartRestartGroup.updateRememberedValue(formFieldTextFieldViewKt$FormFieldTextFieldView$1$1);
                        str = null;
                        objRememberedValue8 = formFieldTextFieldViewKt$FormFieldTextFieldView$1$1;
                    } else {
                        str = null;
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    EffectsKt.LaunchedEffect(boolValueOf5, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) objRememberedValue8, composerStartRestartGroup, 0);
                    FormFieldProperty formFieldPropertyM10750FormFieldTextFieldView_wUVbmXQ$lambda1 = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(stateCollectAsState3);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1113692293, "CC(remember):FormFieldTextFieldView.kt#9igjgp");
                    zChanged3 = composerStartRestartGroup.changed(strFormFieldText) | composerStartRestartGroup.changed(stateCollectAsState3) | composerStartRestartGroup.changedInstance(focusManager) | composerStartRestartGroup.changedInstance(name) | composerStartRestartGroup.changed((Object) null);
                    formFieldTextFieldViewKt$FormFieldTextFieldView$2$1RememberedValue = composerStartRestartGroup.rememberedValue();
                    if (!zChanged3 || formFieldTextFieldViewKt$FormFieldTextFieldView$2$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                        str2 = strFormFieldText;
                        formFieldPropertyViewModel = name;
                        visualTransformation = null;
                        state = stateCollectAsState3;
                        formFieldTextFieldViewKt$FormFieldTextFieldView$2$1RememberedValue = new FormFieldTextFieldViewKt$FormFieldTextFieldView$2$1(str2, focusManager, formFieldPropertyViewModel, null, stateCollectAsState3, mutableState, null);
                        composerStartRestartGroup.updateRememberedValue(formFieldTextFieldViewKt$FormFieldTextFieldView$2$1RememberedValue);
                    } else {
                        str2 = strFormFieldText;
                        formFieldPropertyViewModel = name;
                        state = stateCollectAsState3;
                        visualTransformation = null;
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    EffectsKt.LaunchedEffect(formFieldPropertyM10750FormFieldTextFieldView_wUVbmXQ$lambda1, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) formFieldTextFieldViewKt$FormFieldTextFieldView$2$1RememberedValue, composerStartRestartGroup, 0);
                    String label = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state).getLabel();
                    boolean zIsEnabled = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state).isEnabled();
                    boolean zIsReadOnly = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state).isReadOnly();
                    boolean zIsFocused = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state).isFocused();
                    boolean hasRequiredFieldError = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state).getHasRequiredFieldError();
                    validationError = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state).getValidationError();
                    if (validationError != null) {
                        message = validationError.getMessage();
                    } else {
                        message = str;
                    }
                    if (FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state).getHasRequiredFieldError()) {
                        secondaryText = ColorKt.getRed();
                    } else if (FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state).getHasWarning()) {
                        secondaryText = ColorsKt.getWarningOrange();
                    } else {
                        secondaryText = ColorKt.getSecondaryText();
                    }
                    long j = secondaryText;
                    final boolean z5 = false;
                    final KeyboardOptions keyboardOptions = null;
                    final CCCDecimalNumberFormatter cCCDecimalNumberFormatter = null;
                    final Function2 function2 = null;
                    final Function2 function3 = null;
                    final String str4 = str2;
                    int i6 = i4;
                    str3 = str;
                    TextBoxViewKt.m10702TextBoxViewGst9eN8(modifierFillMaxWidth$default, fM9424constructorimpl, null, label, textBoxLabelPosition, dpM9422boximpl, zIsEnabled, zIsReadOnly, zIsFocused, hasRequiredFieldError, message, j, sp, colorM6577boximpl, colorM6577boximpl3, true, ComposableLambdaKt.rememberComposableLambda(1649212286, true, new Function3<Dp, Composer, Integer, Unit>() { // from class: com.cccis.cccone.views.workFile.common.photoDetail.WorkfilePhotoDetailViewKt$WorkfilePhotoDetailView$lambda$8$0$$inlined$FormFieldTextFieldView-wUVbmXQ$1
                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(Dp dp, Composer composer2, Integer num) {
                            m11463invoke8Feqmps(dp.m9438unboximpl(), composer2, num.intValue());
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke-8Feqmps, reason: not valid java name */
                        public final void m11463invoke8Feqmps(float f, Composer composer2, int i7) {
                            final FormFieldPropertyViewModel formFieldPropertyViewModel2;
                            KeyboardOptions keyboardOptions2;
                            ComposerKt.sourceInformation(composer2, "CN(it:c#ui.unit.Dp)149@6533L5554:FormFieldTextFieldView.kt#4no5a7");
                            if (!composer2.shouldExecute((i7 & 17) != 16, i7 & 1)) {
                                composer2.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(1649212286, i7, -1, "com.cccis.cccone.app.ui.compose.component.form.FormFieldTextFieldView.<anonymous> (FormFieldTextFieldView.kt:149)");
                            }
                            Modifier modifierM2076height3ABfNKs = SizeKt.m2076height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), fM9424constructorimpl);
                            Alignment center = Alignment.INSTANCE.getCenter();
                            float f2 = fM9424constructorimpl;
                            FocusRequester focusRequester2 = focusRequester;
                            FormFieldPropertyViewModel formFieldPropertyViewModel3 = formFieldPropertyViewModel;
                            final String str5 = str4;
                            final long j2 = jFormFieldInitialSelection;
                            final boolean z6 = z4;
                            boolean z7 = z5;
                            Color color = colorM6577boximpl2;
                            int i8 = iM9282getStarte0LSkKk;
                            KeyboardOptions keyboardOptions3 = keyboardOptions;
                            final VisualTransformation visualTransformation2 = visualTransformation;
                            final CCCDecimalNumberFormatter cCCDecimalNumberFormatter2 = cCCDecimalNumberFormatter;
                            final State state2 = state;
                            final Function2 function4 = function2;
                            final Function1 function5 = function1;
                            Function2 function6 = function3;
                            final MutableState mutableState4 = mutableState3;
                            final MutableState mutableState5 = mutableState;
                            final MutableState mutableState6 = mutableState2;
                            ComposerKt.sourceInformationMarkerStart(composer2, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
                            ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                            int iHashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
                            CompositionLocalMap currentCompositionLocalMap3 = composer2.getCurrentCompositionLocalMap();
                            Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composer2, modifierM2076height3ABfNKs);
                            Function0<ComposeUiNode> constructor4 = ComposeUiNode.INSTANCE.getConstructor();
                            ComposerKt.sourceInformationMarkerStart(composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                            if (!(composer2.getApplier() instanceof Applier)) {
                                ComposablesKt.invalidApplier();
                            }
                            composer2.startReusableNode();
                            if (composer2.getInserting()) {
                                composer2.createNode(constructor4);
                            } else {
                                composer2.useNode();
                            }
                            Composer composerM5689constructorimpl3 = Updater.m5689constructorimpl(composer2);
                            Updater.m5697setimpl(composerM5689constructorimpl3, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                            Updater.m5697setimpl(composerM5689constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                            Updater.m5693initimpl(composerM5689constructorimpl3, Integer.valueOf(iHashCode3), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                            Updater.m5695reconcileimpl(composerM5689constructorimpl3, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                            Updater.m5697setimpl(composerM5689constructorimpl3, modifierMaterializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
                            ComposerKt.sourceInformationMarkerStart(composer2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                            ComposerKt.sourceInformationMarkerStart(composer2, 1031910774, "C161@6996L706,236@11168L887,178@7891L1814,155@6720L5353:FormFieldTextFieldView.kt#4no5a7");
                            Modifier modifierFocusRequester = FocusRequesterModifierKt.focusRequester(SizeKt.m2076height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), f2), focusRequester2);
                            ComposerKt.sourceInformationMarkerStart(composer2, 864575622, "CC(remember):FormFieldTextFieldView.kt#9igjgp");
                            boolean zChangedInstance4 = composer2.changedInstance(formFieldPropertyViewModel3) | composer2.changed(str5) | composer2.changed(j2) | composer2.changed(z6);
                            Object objRememberedValue11 = composer2.rememberedValue();
                            if (zChangedInstance4 || objRememberedValue11 == Composer.INSTANCE.getEmpty()) {
                                formFieldPropertyViewModel2 = formFieldPropertyViewModel3;
                                objRememberedValue11 = (Function1) new Function1<FocusState, Unit>() { // from class: com.cccis.cccone.views.workFile.common.photoDetail.WorkfilePhotoDetailViewKt$WorkfilePhotoDetailView$lambda$8$0$$inlined$FormFieldTextFieldView-wUVbmXQ$1.1
                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Unit invoke(FocusState focusState) {
                                        invoke2(focusState);
                                        return Unit.INSTANCE;
                                    }

                                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                                    public final void invoke2(FocusState focusState) {
                                        Intrinsics.checkNotNullParameter(focusState, "focusState");
                                        formFieldPropertyViewModel2.onFocusChanged(focusState.isFocused());
                                        if (focusState.isFocused() && !FormFieldTextFieldViewKt.m10754FormFieldTextFieldView_wUVbmXQ$lambda6(mutableState4)) {
                                            MutableState mutableState7 = mutableState5;
                                            mutableState7.setValue(TextFieldValue.m9093copy3r_uNRQ$default(FormFieldTextFieldViewKt.m10752FormFieldTextFieldView_wUVbmXQ$lambda3(mutableState7), str5, j2, (TextRange) null, 4, (Object) null));
                                            FormFieldTextFieldViewKt.m10751FormFieldTextFieldView_wUVbmXQ$lambda10(mutableState6, z6);
                                        } else if (!focusState.isFocused()) {
                                            FormFieldTextFieldViewKt.m10751FormFieldTextFieldView_wUVbmXQ$lambda10(mutableState6, false);
                                        }
                                        FormFieldTextFieldViewKt.m10755FormFieldTextFieldView_wUVbmXQ$lambda7(mutableState4, focusState.isFocused());
                                    }
                                };
                                composer2.updateRememberedValue(objRememberedValue11);
                            } else {
                                formFieldPropertyViewModel2 = formFieldPropertyViewModel3;
                            }
                            ComposerKt.sourceInformationMarkerEnd(composer2);
                            Modifier modifierOnFocusChanged = FocusChangedModifierKt.onFocusChanged(modifierFocusRequester, (Function1) objRememberedValue11);
                            boolean zIsEnabled2 = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state2).isEnabled();
                            boolean zIsReadOnly2 = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state2).isReadOnly();
                            TextFieldValue textFieldValueM10752FormFieldTextFieldView_wUVbmXQ$lambda3 = FormFieldTextFieldViewKt.m10752FormFieldTextFieldView_wUVbmXQ$lambda3(r17);
                            List listListOf = CollectionsKt.listOf((Object[]) new ITextInputFilter[]{new EmojiInputFilter(), new MaxLengthInputFilter(FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state2).getMaxLength()), new InvalidCharacterInputFilter(FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state2).getInvalidCharacterSet())});
                            boolean hasRequiredFieldError2 = z7 ? false : FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state2).getHasRequiredFieldError();
                            boolean z8 = !FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state2).isMultiLine();
                            boolean z9 = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state2).getPlaceholder() != null && !FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state2).isFocused() && FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state2).getValue() == null && FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state2).isMultiLine();
                            TextStyle textStyle = new TextStyle((!FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state2).isReadOnly() || color == null) ? Color.INSTANCE.m6623getUnspecified0d7_KjU() : color.m6597unboximpl(), TextUnitKt.getSp(15), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, i8, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16744444, (DefaultConstructorMarker) null);
                            if (keyboardOptions3 == null) {
                                keyboardOptions2 = new KeyboardOptions(0, (Boolean) null, Number.class.isAssignableFrom(String.class) ? KeyboardType.INSTANCE.m9085getNumberPjHm6EE() : KeyboardType.INSTANCE.m9084getEmailPjHm6EE(), 0, (PlatformImeOptions) null, (Boolean) null, (LocaleList) null, 123, (DefaultConstructorMarker) null);
                            } else {
                                keyboardOptions2 = keyboardOptions3;
                            }
                            VisualTransformation none = visualTransformation2 == null ? VisualTransformation.INSTANCE.getNone() : visualTransformation2;
                            final FormFieldPropertyViewModel formFieldPropertyViewModel4 = formFieldPropertyViewModel2;
                            TextFieldColors textFieldColorsM4277colors0hiis_0 = TextFieldDefaults.INSTANCE.m4277colors0hiis_0(0L, 0L, (!FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state2).isReadOnly() || color == null) ? ColorKt.getLightText() : color.m6597unboximpl(), 0L, Color.INSTANCE.m6622getTransparent0d7_KjU(), Color.INSTANCE.m6622getTransparent0d7_KjU(), Color.INSTANCE.m6622getTransparent0d7_KjU(), Color.INSTANCE.m6622getTransparent0d7_KjU(), ColorKt.getPrimaryBlue(), ColorKt.getRed(), new TextSelectionColors(ColorKt.getPrimaryBlue(), ColorKt.getPrimaryBlue(), null), Color.INSTANCE.m6622getTransparent0d7_KjU(), Color.INSTANCE.m6622getTransparent0d7_KjU(), Color.INSTANCE.m6622getTransparent0d7_KjU(), Color.INSTANCE.m6622getTransparent0d7_KjU(), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composer2, 920346624, 28086, 0, 0, 3072, 2147450891, 4095);
                            ComposerKt.sourceInformationMarkerStart(composer2, 864605370, "CC(remember):FormFieldTextFieldView.kt#9igjgp");
                            boolean zChangedInstance5 = composer2.changedInstance(cCCDecimalNumberFormatter2) | composer2.changed(state2) | composer2.changed(function4) | composer2.changed(function5) | composer2.changedInstance(formFieldPropertyViewModel4) | composer2.changed(visualTransformation2);
                            Object objRememberedValue12 = composer2.rememberedValue();
                            if (zChangedInstance5 || objRememberedValue12 == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue12 = (Function1) new Function1<TextFieldValue, Unit>() { // from class: com.cccis.cccone.views.workFile.common.photoDetail.WorkfilePhotoDetailViewKt$WorkfilePhotoDetailView$lambda$8$0$$inlined$FormFieldTextFieldView-wUVbmXQ$1.2
                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Unit invoke(TextFieldValue textFieldValue) {
                                        invoke2(textFieldValue);
                                        return Unit.INSTANCE;
                                    }

                                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                                    public final void invoke2(TextFieldValue changedValue) {
                                        String str6;
                                        Intrinsics.checkNotNullParameter(changedValue, "changedValue");
                                        TextFieldValue textFieldValueM9092copy3r_uNRQ$default = (FormFieldTextFieldViewKt.m10756FormFieldTextFieldView_wUVbmXQ$lambda9(mutableState6) && Intrinsics.areEqual(changedValue.getText(), FormFieldTextFieldViewKt.m10752FormFieldTextFieldView_wUVbmXQ$lambda3(mutableState5).getText()) && TextRange.m8841getCollapsedimpl(changedValue.getSelection())) ? TextFieldValue.m9092copy3r_uNRQ$default(changedValue, (AnnotatedString) null, TextRangeKt.TextRange(changedValue.getText().length()), (TextRange) null, 5, (Object) null) : changedValue;
                                        FormFieldTextFieldViewKt.m10751FormFieldTextFieldView_wUVbmXQ$lambda10(mutableState6, false);
                                        String text = textFieldValueM9092copy3r_uNRQ$default.getText();
                                        CCCDecimalNumberFormatter cCCDecimalNumberFormatter3 = cCCDecimalNumberFormatter2;
                                        String str7 = (cCCDecimalNumberFormatter3 == null || (str6 = cCCDecimalNumberFormatter3.format(text, FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state2).getDisplay())) == null) ? text : str6;
                                        MutableState mutableState7 = mutableState5;
                                        if (!Intrinsics.areEqual(str7, text)) {
                                            textFieldValueM9092copy3r_uNRQ$default = FormFieldTextFieldViewKt.withFormFieldText(textFieldValueM9092copy3r_uNRQ$default, str7);
                                        }
                                        mutableState7.setValue(textFieldValueM9092copy3r_uNRQ$default);
                                        Function2 function7 = function4;
                                        String str8 = null;
                                        if (function7 == null) {
                                            Function1 function8 = function5;
                                            if (function8 != null) {
                                                if (Number.class.isAssignableFrom(String.class)) {
                                                    String strReplace$default = StringsKt.replace$default(str7, ",", "", false, 4, (Object) null);
                                                    KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(String.class);
                                                    if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Integer.TYPE))) {
                                                        str8 = (String) StringsKt.toIntOrNull(strReplace$default);
                                                    } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Long.TYPE))) {
                                                        str8 = (String) StringsKt.toLongOrNull(strReplace$default);
                                                    } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Float.TYPE))) {
                                                        str8 = (String) StringsKt.toFloatOrNull(strReplace$default);
                                                    } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Double.TYPE))) {
                                                        str8 = (String) StringsKt.toDoubleOrNull(strReplace$default);
                                                    } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Short.TYPE))) {
                                                        str8 = (String) StringsKt.toShortOrNull(strReplace$default);
                                                    } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Byte.TYPE))) {
                                                        str8 = (String) StringsKt.toByteOrNull(strReplace$default);
                                                    }
                                                } else {
                                                    if (String.class != String.class) {
                                                    }
                                                    function8.invoke(str7);
                                                }
                                                str7 = str8;
                                                function8.invoke(str7);
                                            }
                                        } else {
                                            if (Number.class.isAssignableFrom(String.class)) {
                                                String strReplace$default2 = StringsKt.replace$default(str7, ",", "", false, 4, (Object) null);
                                                KClass orCreateKotlinClass2 = Reflection.getOrCreateKotlinClass(String.class);
                                                if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Integer.TYPE))) {
                                                    str8 = (String) StringsKt.toIntOrNull(strReplace$default2);
                                                } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Long.TYPE))) {
                                                    str8 = (String) StringsKt.toLongOrNull(strReplace$default2);
                                                } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Float.TYPE))) {
                                                    str8 = (String) StringsKt.toFloatOrNull(strReplace$default2);
                                                } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Double.TYPE))) {
                                                    str8 = (String) StringsKt.toDoubleOrNull(strReplace$default2);
                                                } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Short.TYPE))) {
                                                    str8 = (String) StringsKt.toShortOrNull(strReplace$default2);
                                                } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Byte.TYPE))) {
                                                    str8 = (String) StringsKt.toByteOrNull(strReplace$default2);
                                                }
                                            } else if (String.class == String.class) {
                                                str8 = str7;
                                            }
                                            function7.invoke(str8, str7);
                                        }
                                        String strFormFieldText2 = FormFieldTextFieldViewKt.formFieldText((FormFieldProperty) formFieldPropertyViewModel4.getModel().getValue(), visualTransformation2);
                                        if (Intrinsics.areEqual(strFormFieldText2, FormFieldTextFieldViewKt.m10752FormFieldTextFieldView_wUVbmXQ$lambda3(mutableState5).getText())) {
                                            return;
                                        }
                                        MutableState mutableState8 = mutableState5;
                                        mutableState8.setValue(FormFieldTextFieldViewKt.withFormFieldText(FormFieldTextFieldViewKt.m10752FormFieldTextFieldView_wUVbmXQ$lambda3(mutableState8), strFormFieldText2));
                                    }
                                };
                                composer2.updateRememberedValue(objRememberedValue12);
                            }
                            ComposerKt.sourceInformationMarkerEnd(composer2);
                            CCCTextFieldKt.CCCTextField(textFieldValueM10752FormFieldTextFieldView_wUVbmXQ$lambda3, (Function1) objRememberedValue12, modifierOnFocusChanged, zIsEnabled2, zIsReadOnly2, false, textStyle, null, null, null, function6, null, null, null, hasRequiredFieldError2, none, keyboardOptions2, null, z8, 0, 0, true, z9, listListOf, null, null, null, textFieldColorsM4277colors0hiis_0, composer2, 0, 0, 48, 119159712);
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
                    }, composerStartRestartGroup, 54), null, null, composerStartRestartGroup, 221190, 1797120, 393216);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    composerStartRestartGroup.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    Modifier modifierM2047paddingqDBjuR0 = PaddingKt.m2047paddingqDBjuR0(BackgroundKt.m1455backgroundbw27NRU$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, str3), ColorKt.getPrimaryBg(), null, 2, null), Dp.m9424constructorimpl(24.0f), Dp.m9424constructorimpl(19.0f), Dp.m9424constructorimpl(24.0f), Dp.m9424constructorimpl(10.0f));
                    Arrangement.HorizontalOrVertical horizontalOrVerticalM1914spacedBy0680j_5 = Arrangement.INSTANCE.m1914spacedBy0680j_4(Dp.m9424constructorimpl(16.0f));
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                    MeasurePolicy measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(horizontalOrVerticalM1914spacedBy0680j_5, Alignment.INSTANCE.getStart(), composerStartRestartGroup, 6);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                    int iHashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                    CompositionLocalMap currentCompositionLocalMap3 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM2047paddingqDBjuR0);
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
                    Updater.m5697setimpl(composerM5689constructorimpl3, measurePolicyColumnMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m5697setimpl(composerM5689constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Updater.m5693initimpl(composerM5689constructorimpl3, Integer.valueOf(iHashCode3), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                    Updater.m5695reconcileimpl(composerM5689constructorimpl3, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                    Updater.m5697setimpl(composerM5689constructorimpl3, modifierMaterializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                    ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -675848320, "C84@3549L48,92@3914L38,86@3611L355,104@4344L80:WorkfilePhotoDetailView.kt#ak5mm4");
                    WorkfileVehiclePhotoDetailViewFactoryKt.WorkfileVehiclePhotoDetailViewFactory(viewModel, composerStartRestartGroup, i6 & 14);
                    Modifier modifierBringIntoViewRequester = BringIntoViewRequesterKt.bringIntoViewRequester(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, str3), bringIntoViewRequester);
                    FormFieldPropertyViewModel<String> notes = viewModel.getNotes();
                    long jM6624getWhite0d7_KjU = Color.INSTANCE.m6624getWhite0d7_KjU();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1917871934, "CC(remember):WorkfilePhotoDetailView.kt#9igjgp");
                    zChangedInstance2 = composerStartRestartGroup.changedInstance(viewModel);
                    objRememberedValue9 = composerStartRestartGroup.rememberedValue();
                    if (zChangedInstance2 || objRememberedValue9 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue9 = new Function1() { // from class: com.cccis.cccone.views.workFile.common.photoDetail.WorkfilePhotoDetailViewKt$$ExternalSyntheticLambda1
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return WorkfilePhotoDetailViewKt.WorkfilePhotoDetailView$lambda$8$1$0$0(viewModel, (String) obj);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue9);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    photoDetailViewModel = viewModel;
                    FormFieldNotesTextFieldViewKt.m10735FormFieldNotesTextFieldViewESYzSA(notes, modifierBringIntoViewRequester, 0.0f, 0, 0L, null, null, jM6624getWhite0d7_KjU, (Function1) objRememberedValue9, composerStartRestartGroup, 12582912, 124);
                    composerStartRestartGroup = composerStartRestartGroup;
                    if (WorkfilePhotoDetailView$lambda$3(stateCollectAsState2).isVisible()) {
                        composerStartRestartGroup.startReplaceGroup(-675406292);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "100@4260L38,96@4030L286");
                        Modifier modifierFillMaxWidth$default2 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, str3);
                        DropDownFormFieldPropertyViewModel<RepairPhase> repairPhase = photoDetailViewModel.getRepairPhase();
                        Color colorM6577boximpl4 = Color.m6577boximpl(Color.INSTANCE.m6624getWhite0d7_KjU());
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1917883006, "CC(remember):WorkfilePhotoDetailView.kt#9igjgp");
                        zChangedInstance3 = composerStartRestartGroup.changedInstance(photoDetailViewModel);
                        objRememberedValue10 = composerStartRestartGroup.rememberedValue();
                        if (zChangedInstance3 || objRememberedValue10 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue10 = new Function1() { // from class: com.cccis.cccone.views.workFile.common.photoDetail.WorkfilePhotoDetailViewKt$$ExternalSyntheticLambda2
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return WorkfilePhotoDetailViewKt.WorkfilePhotoDetailView$lambda$8$1$1$0(photoDetailViewModel, (PickerItem) obj);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue10);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        FormFieldDropDownViewKt.m10733FormFieldDropDownViewyqfXm3s(modifierFillMaxWidth$default2, repairPhase, colorM6577boximpl4, null, null, false, false, 0, 0.0f, (Function1) objRememberedValue10, composerStartRestartGroup, 390, TypedValues.PositionType.TYPE_PERCENT_HEIGHT);
                        composerStartRestartGroup.endReplaceGroup();
                    } else {
                        composerStartRestartGroup.startReplaceGroup(-675100694);
                        composerStartRestartGroup.endReplaceGroup();
                    }
                    PhotoInformationViewKt.PhotoInformationView(WorkfilePhotoDetailView$lambda$0(stateCollectAsState4), PaddingKt.m2048paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, 0.0f, 0.0f, Dp.m9424constructorimpl(10.0f), 7, null), composerStartRestartGroup, 48, 0);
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
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    modifier2 = modifier3;
                }
                workfilePhotoDetailViewKt$WorkfilePhotoDetailView$1$1RememberedValue = new WorkfilePhotoDetailViewKt$WorkfilePhotoDetailView$1$1(bringIntoViewRequester2, stateCollectAsState5, null);
                composerStartRestartGroup.updateRememberedValue(workfilePhotoDetailViewKt$WorkfilePhotoDetailView$1$1RememberedValue);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                EffectsKt.LaunchedEffect(boolValueOf, boolValueOf2, (Function2) workfilePhotoDetailViewKt$WorkfilePhotoDetailView$1$1RememberedValue, composerStartRestartGroup, 0);
                Boolean boolValueOf6 = Boolean.valueOf(WorkfilePhotoDetailView$lambda$2(stateCollectAsState).isFocused());
                Boolean boolValueOf7 = Boolean.valueOf(z2);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1795715175, "CC(remember):WorkfilePhotoDetailView.kt#9igjgp");
                zChanged2 = composerStartRestartGroup.changed(stateCollectAsState) | composerStartRestartGroup.changedInstance(bringIntoViewRequester);
                workfilePhotoDetailViewKt$WorkfilePhotoDetailView$2$1RememberedValue = composerStartRestartGroup.rememberedValue();
                if (zChanged2) {
                    workfilePhotoDetailViewKt$WorkfilePhotoDetailView$2$1RememberedValue = new WorkfilePhotoDetailViewKt$WorkfilePhotoDetailView$2$1(bringIntoViewRequester, stateCollectAsState, null);
                    composerStartRestartGroup.updateRememberedValue(workfilePhotoDetailViewKt$WorkfilePhotoDetailView$2$1RememberedValue);
                } else {
                    workfilePhotoDetailViewKt$WorkfilePhotoDetailView$2$1RememberedValue = new WorkfilePhotoDetailViewKt$WorkfilePhotoDetailView$2$1(bringIntoViewRequester, stateCollectAsState, null);
                    composerStartRestartGroup.updateRememberedValue(workfilePhotoDetailViewKt$WorkfilePhotoDetailView$2$1RememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                EffectsKt.LaunchedEffect(boolValueOf6, boolValueOf7, (Function2) workfilePhotoDetailViewKt$WorkfilePhotoDetailView$2$1RememberedValue, composerStartRestartGroup, 0);
                Arrangement.HorizontalOrVertical horizontalOrVerticalM1914spacedBy0680j_6 = Arrangement.INSTANCE.m1914spacedBy0680j_4(Dp.m9424constructorimpl(0.0f));
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                MeasurePolicy measurePolicyColumnMeasurePolicy3 = ColumnKt.columnMeasurePolicy(horizontalOrVerticalM1914spacedBy0680j_6, Alignment.INSTANCE.getStart(), composerStartRestartGroup, 6);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                int iHashCode4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap4 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier4 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion);
                constructor = ComposeUiNode.INSTANCE.getConstructor();
                Modifier modifier4 = companion;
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
                Updater.m5697setimpl(composerM5689constructorimpl4, measurePolicyColumnMeasurePolicy3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m5697setimpl(composerM5689constructorimpl4, currentCompositionLocalMap4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m5693initimpl(composerM5689constructorimpl4, Integer.valueOf(iHashCode4), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m5695reconcileimpl(composerM5689constructorimpl4, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m5697setimpl(composerM5689constructorimpl4, modifierMaterializeModifier4, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance3 = ColumnScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -986964713, "C58@2536L723,77@3269L1165:WorkfilePhotoDetailView.kt#ak5mm4");
                Modifier modifierM2045paddingVpY3zN5 = PaddingKt.m2045paddingVpY3zN4(BackgroundKt.m1455backgroundbw27NRU$default(SizeKt.fillMaxWidth$default(BringIntoViewRequesterKt.bringIntoViewRequester(Modifier.INSTANCE, bringIntoViewRequester2), 0.0f, 1, null), Color.INSTANCE.m6624getWhite0d7_KjU(), null, 2, null), Dp.m9424constructorimpl(24.0f), Dp.m9424constructorimpl(10.0f));
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                MeasurePolicy measurePolicyRowMeasurePolicy2 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), Alignment.INSTANCE.getTop(), composerStartRestartGroup, 0);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                int iHashCode5 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap5 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier5 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM2045paddingVpY3zN5);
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
                Composer composerM5689constructorimpl5 = Updater.m5689constructorimpl(composerStartRestartGroup);
                Updater.m5697setimpl(composerM5689constructorimpl5, measurePolicyRowMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m5697setimpl(composerM5689constructorimpl5, currentCompositionLocalMap5, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m5693initimpl(composerM5689constructorimpl5, Integer.valueOf(iHashCode5), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m5695reconcileimpl(composerM5689constructorimpl5, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m5697setimpl(composerM5689constructorimpl5, modifierMaterializeModifier5, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -850796003, "C73@3204L31,65@2801L448:WorkfilePhotoDetailView.kt#ak5mm4");
                Modifier modifierFillMaxWidth$default3 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                name = viewModel.getName();
                TextBoxLabelPosition textBoxLabelPosition2 = TextBoxLabelPosition.Left;
                Dp dpM9422boximpl2 = Dp.m9422boximpl(Dp.m9424constructorimpl(0.0f));
                Color colorM6577boximpl5 = Color.m6577boximpl(Color.INSTANCE.m6624getWhite0d7_KjU());
                final Color colorM6577boximpl6 = Color.m6577boximpl(ColorKt.getDisabledGrey());
                Color colorM6577boximpl7 = Color.m6577boximpl(Color.INSTANCE.m6624getWhite0d7_KjU());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1690000539, "CC(remember):WorkfilePhotoDetailView.kt#9igjgp");
                zChangedInstance = composerStartRestartGroup.changedInstance(viewModel);
                objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                if (zChangedInstance) {
                    objRememberedValue3 = new Function1() { // from class: com.cccis.cccone.views.workFile.common.photoDetail.WorkfilePhotoDetailViewKt$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return WorkfilePhotoDetailViewKt.WorkfilePhotoDetailView$lambda$8$0$0$0(viewModel, (String) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                } else {
                    objRememberedValue3 = new Function1() { // from class: com.cccis.cccone.views.workFile.common.photoDetail.WorkfilePhotoDetailViewKt$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return WorkfilePhotoDetailViewKt.WorkfilePhotoDetailView$lambda$8$0$0$0(viewModel, (String) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                }
                final Function1 function4 = (Function1) objRememberedValue3;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 389985199, "CC(FormFieldTextFieldView)N(modifier,width:c#ui.unit.Dp,viewModel,height:c#ui.unit.Dp,textAlign:c#ui.text.style.TextAlign,labelPosition,borderWidth:c#ui.unit.Dp,isErrorIgnored,supportingTextSize:c#ui.unit.TextUnit,numberFormatter,keyboardOptions,textFieldBackgroundColor:c#ui.graphics.Color,readOnlyTextColor:c#ui.graphics.Color,readOnlyBackgroundColor:c#ui.graphics.Color,visualTransformation,rightView,onChange,onChangeOfValueAndText)74@3532L29,75@3598L16,77@3717L7,80@3823L253,91@4098L34,98@4549L34,99@4622L119,99@4588L153,106@4772L854,106@4747L879,148@6519L5578,128@5633L6470:FormFieldTextFieldView.kt#4no5a7");
                final float fM9424constructorimpl2 = Dp.m9424constructorimpl(38.0f);
                iM9282getStarte0LSkKk = TextAlign.INSTANCE.m9282getStarte0LSkKk();
                long sp2 = TextUnitKt.getSp(11);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1113651788, "CC(remember):FormFieldTextFieldView.kt#9igjgp");
                objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue4 = new FocusRequester();
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                }
                final FocusRequester focusRequester2 = (FocusRequester) objRememberedValue4;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                stateCollectAsState3 = SnapshotStateKt.collectAsState(name.getModel(), null, composerStartRestartGroup, 0, 1);
                strFormFieldText = FormFieldTextFieldViewKt.formFieldText(FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(stateCollectAsState3), null);
                ProvidableCompositionLocal<FocusManager> localFocusManager2 = CompositionLocalsKt.getLocalFocusManager();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                Object objConsume3 = composerStartRestartGroup.consume(localFocusManager2);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                focusManager = (FocusManager) objConsume3;
                jFormFieldInitialSelection = FormFieldTextFieldViewKt.formFieldInitialSelection(FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(stateCollectAsState3), strFormFieldText);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1113661324, "CC(remember):FormFieldTextFieldView.kt#9igjgp");
                objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue5 != Composer.INSTANCE.getEmpty()) {
                    if (strFormFieldText.length() == 0) {
                        jM8852getZerod9O1mEE = TextRange.INSTANCE.m8852getZerod9O1mEE();
                    } else {
                        jM8852getZerod9O1mEE = jFormFieldInitialSelection;
                    }
                    objRememberedValue5 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(new TextFieldValue(strFormFieldText, jM8852getZerod9O1mEE, (TextRange) null, 4, (DefaultConstructorMarker) null), null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                }
                mutableState = (MutableState) objRememberedValue5;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1113669905, "CC(remember):FormFieldTextFieldView.kt#9igjgp");
                objRememberedValue6 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue6 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
                }
                final MutableState mutableState4 = (MutableState) objRememberedValue6;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                if (TextAlign.m9273equalsimpl0(iM9282getStarte0LSkKk, TextAlign.INSTANCE.m9278getEnde0LSkKk())) {
                    z3 = true;
                } else {
                    z3 = true;
                }
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1113684337, "CC(remember):FormFieldTextFieldView.kt#9igjgp");
                objRememberedValue7 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue7 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue7);
                }
                mutableState2 = (MutableState) objRememberedValue7;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                Boolean boolValueOf8 = Boolean.valueOf(FormFieldTextFieldViewKt.m10756FormFieldTextFieldView_wUVbmXQ$lambda9(mutableState2));
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1113686758, "CC(remember):FormFieldTextFieldView.kt#9igjgp");
                objRememberedValue8 = composerStartRestartGroup.rememberedValue();
                final boolean z6 = z3;
                if (objRememberedValue8 == Composer.INSTANCE.getEmpty()) {
                    FormFieldTextFieldViewKt$FormFieldTextFieldView$1$1 formFieldTextFieldViewKt$FormFieldTextFieldView$1$2 = new FormFieldTextFieldViewKt$FormFieldTextFieldView$1$1(mutableState2, null);
                    composerStartRestartGroup.updateRememberedValue(formFieldTextFieldViewKt$FormFieldTextFieldView$1$2);
                    str = null;
                    objRememberedValue8 = formFieldTextFieldViewKt$FormFieldTextFieldView$1$2;
                } else {
                    str = null;
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                EffectsKt.LaunchedEffect(boolValueOf8, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) objRememberedValue8, composerStartRestartGroup, 0);
                FormFieldProperty formFieldPropertyM10750FormFieldTextFieldView_wUVbmXQ$lambda2 = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(stateCollectAsState3);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1113692293, "CC(remember):FormFieldTextFieldView.kt#9igjgp");
                zChanged3 = composerStartRestartGroup.changed(strFormFieldText) | composerStartRestartGroup.changed(stateCollectAsState3) | composerStartRestartGroup.changedInstance(focusManager) | composerStartRestartGroup.changedInstance(name) | composerStartRestartGroup.changed((Object) null);
                formFieldTextFieldViewKt$FormFieldTextFieldView$2$1RememberedValue = composerStartRestartGroup.rememberedValue();
                if (zChanged3) {
                    str2 = strFormFieldText;
                    formFieldPropertyViewModel = name;
                    visualTransformation = null;
                    state = stateCollectAsState3;
                    formFieldTextFieldViewKt$FormFieldTextFieldView$2$1RememberedValue = new FormFieldTextFieldViewKt$FormFieldTextFieldView$2$1(str2, focusManager, formFieldPropertyViewModel, null, stateCollectAsState3, mutableState, null);
                    composerStartRestartGroup.updateRememberedValue(formFieldTextFieldViewKt$FormFieldTextFieldView$2$1RememberedValue);
                } else {
                    str2 = strFormFieldText;
                    formFieldPropertyViewModel = name;
                    visualTransformation = null;
                    state = stateCollectAsState3;
                    formFieldTextFieldViewKt$FormFieldTextFieldView$2$1RememberedValue = new FormFieldTextFieldViewKt$FormFieldTextFieldView$2$1(str2, focusManager, formFieldPropertyViewModel, null, stateCollectAsState3, mutableState, null);
                    composerStartRestartGroup.updateRememberedValue(formFieldTextFieldViewKt$FormFieldTextFieldView$2$1RememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                EffectsKt.LaunchedEffect(formFieldPropertyM10750FormFieldTextFieldView_wUVbmXQ$lambda2, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) formFieldTextFieldViewKt$FormFieldTextFieldView$2$1RememberedValue, composerStartRestartGroup, 0);
                String label2 = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state).getLabel();
                boolean zIsEnabled2 = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state).isEnabled();
                boolean zIsReadOnly2 = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state).isReadOnly();
                boolean zIsFocused2 = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state).isFocused();
                boolean hasRequiredFieldError2 = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state).getHasRequiredFieldError();
                validationError = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state).getValidationError();
                if (validationError != null) {
                    message = validationError.getMessage();
                } else {
                    message = str;
                }
                if (FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state).getHasRequiredFieldError()) {
                    secondaryText = ColorKt.getRed();
                } else if (FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state).getHasWarning()) {
                    secondaryText = ColorsKt.getWarningOrange();
                } else {
                    secondaryText = ColorKt.getSecondaryText();
                }
                long j2 = secondaryText;
                final boolean z7 = false;
                final KeyboardOptions keyboardOptions2 = null;
                final CCCDecimalNumberFormatter cCCDecimalNumberFormatter2 = null;
                final Function2 function5 = null;
                final Function2 function6 = null;
                final String str5 = str2;
                int i7 = i4;
                str3 = str;
                TextBoxViewKt.m10702TextBoxViewGst9eN8(modifierFillMaxWidth$default3, fM9424constructorimpl2, null, label2, textBoxLabelPosition2, dpM9422boximpl2, zIsEnabled2, zIsReadOnly2, zIsFocused2, hasRequiredFieldError2, message, j2, sp2, colorM6577boximpl5, colorM6577boximpl7, true, ComposableLambdaKt.rememberComposableLambda(1649212286, true, new Function3<Dp, Composer, Integer, Unit>() { // from class: com.cccis.cccone.views.workFile.common.photoDetail.WorkfilePhotoDetailViewKt$WorkfilePhotoDetailView$lambda$8$0$$inlined$FormFieldTextFieldView-wUVbmXQ$1
                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(Dp dp, Composer composer2, Integer num) {
                        m11463invoke8Feqmps(dp.m9438unboximpl(), composer2, num.intValue());
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke-8Feqmps, reason: not valid java name */
                    public final void m11463invoke8Feqmps(float f, Composer composer2, int i8) {
                        final FormFieldPropertyViewModel formFieldPropertyViewModel2;
                        KeyboardOptions keyboardOptions3;
                        ComposerKt.sourceInformation(composer2, "CN(it:c#ui.unit.Dp)149@6533L5554:FormFieldTextFieldView.kt#4no5a7");
                        if (!composer2.shouldExecute((i8 & 17) != 16, i8 & 1)) {
                            composer2.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1649212286, i8, -1, "com.cccis.cccone.app.ui.compose.component.form.FormFieldTextFieldView.<anonymous> (FormFieldTextFieldView.kt:149)");
                        }
                        Modifier modifierM2076height3ABfNKs = SizeKt.m2076height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), fM9424constructorimpl2);
                        Alignment center = Alignment.INSTANCE.getCenter();
                        float f2 = fM9424constructorimpl2;
                        FocusRequester focusRequester3 = focusRequester2;
                        FormFieldPropertyViewModel formFieldPropertyViewModel3 = formFieldPropertyViewModel;
                        final String str6 = str5;
                        final long j3 = jFormFieldInitialSelection;
                        final boolean z8 = z6;
                        boolean z9 = z7;
                        Color color = colorM6577boximpl6;
                        int i9 = iM9282getStarte0LSkKk;
                        KeyboardOptions keyboardOptions4 = keyboardOptions2;
                        final VisualTransformation visualTransformation2 = visualTransformation;
                        final CCCDecimalNumberFormatter cCCDecimalNumberFormatter3 = cCCDecimalNumberFormatter2;
                        final State state2 = state;
                        final Function2 function7 = function5;
                        final Function1 function8 = function4;
                        Function2 function9 = function6;
                        final MutableState mutableState5 = mutableState4;
                        final MutableState mutableState6 = mutableState;
                        final MutableState mutableState7 = mutableState2;
                        ComposerKt.sourceInformationMarkerStart(composer2, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                        MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
                        ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                        int iHashCode6 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
                        CompositionLocalMap currentCompositionLocalMap6 = composer2.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier6 = ComposedModifierKt.materializeModifier(composer2, modifierM2076height3ABfNKs);
                        Function0<ComposeUiNode> constructor4 = ComposeUiNode.INSTANCE.getConstructor();
                        ComposerKt.sourceInformationMarkerStart(composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                        if (!(composer2.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        composer2.startReusableNode();
                        if (composer2.getInserting()) {
                            composer2.createNode(constructor4);
                        } else {
                            composer2.useNode();
                        }
                        Composer composerM5689constructorimpl6 = Updater.m5689constructorimpl(composer2);
                        Updater.m5697setimpl(composerM5689constructorimpl6, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m5697setimpl(composerM5689constructorimpl6, currentCompositionLocalMap6, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Updater.m5693initimpl(composerM5689constructorimpl6, Integer.valueOf(iHashCode6), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                        Updater.m5695reconcileimpl(composerM5689constructorimpl6, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                        Updater.m5697setimpl(composerM5689constructorimpl6, modifierMaterializeModifier6, ComposeUiNode.INSTANCE.getSetModifier());
                        ComposerKt.sourceInformationMarkerStart(composer2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                        BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart(composer2, 1031910774, "C161@6996L706,236@11168L887,178@7891L1814,155@6720L5353:FormFieldTextFieldView.kt#4no5a7");
                        Modifier modifierFocusRequester = FocusRequesterModifierKt.focusRequester(SizeKt.m2076height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), f2), focusRequester3);
                        ComposerKt.sourceInformationMarkerStart(composer2, 864575622, "CC(remember):FormFieldTextFieldView.kt#9igjgp");
                        boolean zChangedInstance4 = composer2.changedInstance(formFieldPropertyViewModel3) | composer2.changed(str6) | composer2.changed(j3) | composer2.changed(z8);
                        Object objRememberedValue11 = composer2.rememberedValue();
                        if (zChangedInstance4 || objRememberedValue11 == Composer.INSTANCE.getEmpty()) {
                            formFieldPropertyViewModel2 = formFieldPropertyViewModel3;
                            objRememberedValue11 = (Function1) new Function1<FocusState, Unit>() { // from class: com.cccis.cccone.views.workFile.common.photoDetail.WorkfilePhotoDetailViewKt$WorkfilePhotoDetailView$lambda$8$0$$inlined$FormFieldTextFieldView-wUVbmXQ$1.1
                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Unit invoke(FocusState focusState) {
                                    invoke2(focusState);
                                    return Unit.INSTANCE;
                                }

                                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                                public final void invoke2(FocusState focusState) {
                                    Intrinsics.checkNotNullParameter(focusState, "focusState");
                                    formFieldPropertyViewModel2.onFocusChanged(focusState.isFocused());
                                    if (focusState.isFocused() && !FormFieldTextFieldViewKt.m10754FormFieldTextFieldView_wUVbmXQ$lambda6(mutableState5)) {
                                        MutableState mutableState8 = mutableState6;
                                        mutableState8.setValue(TextFieldValue.m9093copy3r_uNRQ$default(FormFieldTextFieldViewKt.m10752FormFieldTextFieldView_wUVbmXQ$lambda3(mutableState8), str6, j3, (TextRange) null, 4, (Object) null));
                                        FormFieldTextFieldViewKt.m10751FormFieldTextFieldView_wUVbmXQ$lambda10(mutableState7, z8);
                                    } else if (!focusState.isFocused()) {
                                        FormFieldTextFieldViewKt.m10751FormFieldTextFieldView_wUVbmXQ$lambda10(mutableState7, false);
                                    }
                                    FormFieldTextFieldViewKt.m10755FormFieldTextFieldView_wUVbmXQ$lambda7(mutableState5, focusState.isFocused());
                                }
                            };
                            composer2.updateRememberedValue(objRememberedValue11);
                        } else {
                            formFieldPropertyViewModel2 = formFieldPropertyViewModel3;
                        }
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        Modifier modifierOnFocusChanged = FocusChangedModifierKt.onFocusChanged(modifierFocusRequester, (Function1) objRememberedValue11);
                        boolean zIsEnabled3 = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state2).isEnabled();
                        boolean zIsReadOnly3 = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state2).isReadOnly();
                        TextFieldValue textFieldValueM10752FormFieldTextFieldView_wUVbmXQ$lambda3 = FormFieldTextFieldViewKt.m10752FormFieldTextFieldView_wUVbmXQ$lambda3(r17);
                        List listListOf = CollectionsKt.listOf((Object[]) new ITextInputFilter[]{new EmojiInputFilter(), new MaxLengthInputFilter(FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state2).getMaxLength()), new InvalidCharacterInputFilter(FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state2).getInvalidCharacterSet())});
                        boolean hasRequiredFieldError3 = z9 ? false : FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state2).getHasRequiredFieldError();
                        boolean z10 = !FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state2).isMultiLine();
                        boolean z11 = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state2).getPlaceholder() != null && !FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state2).isFocused() && FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state2).getValue() == null && FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state2).isMultiLine();
                        TextStyle textStyle = new TextStyle((!FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state2).isReadOnly() || color == null) ? Color.INSTANCE.m6623getUnspecified0d7_KjU() : color.m6597unboximpl(), TextUnitKt.getSp(15), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, i9, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16744444, (DefaultConstructorMarker) null);
                        if (keyboardOptions4 == null) {
                            keyboardOptions3 = new KeyboardOptions(0, (Boolean) null, Number.class.isAssignableFrom(String.class) ? KeyboardType.INSTANCE.m9085getNumberPjHm6EE() : KeyboardType.INSTANCE.m9084getEmailPjHm6EE(), 0, (PlatformImeOptions) null, (Boolean) null, (LocaleList) null, 123, (DefaultConstructorMarker) null);
                        } else {
                            keyboardOptions3 = keyboardOptions4;
                        }
                        VisualTransformation none = visualTransformation2 == null ? VisualTransformation.INSTANCE.getNone() : visualTransformation2;
                        final FormFieldPropertyViewModel formFieldPropertyViewModel4 = formFieldPropertyViewModel2;
                        TextFieldColors textFieldColorsM4277colors0hiis_0 = TextFieldDefaults.INSTANCE.m4277colors0hiis_0(0L, 0L, (!FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state2).isReadOnly() || color == null) ? ColorKt.getLightText() : color.m6597unboximpl(), 0L, Color.INSTANCE.m6622getTransparent0d7_KjU(), Color.INSTANCE.m6622getTransparent0d7_KjU(), Color.INSTANCE.m6622getTransparent0d7_KjU(), Color.INSTANCE.m6622getTransparent0d7_KjU(), ColorKt.getPrimaryBlue(), ColorKt.getRed(), new TextSelectionColors(ColorKt.getPrimaryBlue(), ColorKt.getPrimaryBlue(), null), Color.INSTANCE.m6622getTransparent0d7_KjU(), Color.INSTANCE.m6622getTransparent0d7_KjU(), Color.INSTANCE.m6622getTransparent0d7_KjU(), Color.INSTANCE.m6622getTransparent0d7_KjU(), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composer2, 920346624, 28086, 0, 0, 3072, 2147450891, 4095);
                        ComposerKt.sourceInformationMarkerStart(composer2, 864605370, "CC(remember):FormFieldTextFieldView.kt#9igjgp");
                        boolean zChangedInstance5 = composer2.changedInstance(cCCDecimalNumberFormatter3) | composer2.changed(state2) | composer2.changed(function7) | composer2.changed(function8) | composer2.changedInstance(formFieldPropertyViewModel4) | composer2.changed(visualTransformation2);
                        Object objRememberedValue12 = composer2.rememberedValue();
                        if (zChangedInstance5 || objRememberedValue12 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue12 = (Function1) new Function1<TextFieldValue, Unit>() { // from class: com.cccis.cccone.views.workFile.common.photoDetail.WorkfilePhotoDetailViewKt$WorkfilePhotoDetailView$lambda$8$0$$inlined$FormFieldTextFieldView-wUVbmXQ$1.2
                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Unit invoke(TextFieldValue textFieldValue) {
                                    invoke2(textFieldValue);
                                    return Unit.INSTANCE;
                                }

                                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                                public final void invoke2(TextFieldValue changedValue) {
                                    String str7;
                                    Intrinsics.checkNotNullParameter(changedValue, "changedValue");
                                    TextFieldValue textFieldValueM9092copy3r_uNRQ$default = (FormFieldTextFieldViewKt.m10756FormFieldTextFieldView_wUVbmXQ$lambda9(mutableState7) && Intrinsics.areEqual(changedValue.getText(), FormFieldTextFieldViewKt.m10752FormFieldTextFieldView_wUVbmXQ$lambda3(mutableState6).getText()) && TextRange.m8841getCollapsedimpl(changedValue.getSelection())) ? TextFieldValue.m9092copy3r_uNRQ$default(changedValue, (AnnotatedString) null, TextRangeKt.TextRange(changedValue.getText().length()), (TextRange) null, 5, (Object) null) : changedValue;
                                    FormFieldTextFieldViewKt.m10751FormFieldTextFieldView_wUVbmXQ$lambda10(mutableState7, false);
                                    String text = textFieldValueM9092copy3r_uNRQ$default.getText();
                                    CCCDecimalNumberFormatter cCCDecimalNumberFormatter4 = cCCDecimalNumberFormatter3;
                                    String str8 = (cCCDecimalNumberFormatter4 == null || (str7 = cCCDecimalNumberFormatter4.format(text, FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state2).getDisplay())) == null) ? text : str7;
                                    MutableState mutableState8 = mutableState6;
                                    if (!Intrinsics.areEqual(str8, text)) {
                                        textFieldValueM9092copy3r_uNRQ$default = FormFieldTextFieldViewKt.withFormFieldText(textFieldValueM9092copy3r_uNRQ$default, str8);
                                    }
                                    mutableState8.setValue(textFieldValueM9092copy3r_uNRQ$default);
                                    Function2 function10 = function7;
                                    String str9 = null;
                                    if (function10 == null) {
                                        Function1 function11 = function8;
                                        if (function11 != null) {
                                            if (Number.class.isAssignableFrom(String.class)) {
                                                String strReplace$default = StringsKt.replace$default(str8, ",", "", false, 4, (Object) null);
                                                KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(String.class);
                                                if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Integer.TYPE))) {
                                                    str9 = (String) StringsKt.toIntOrNull(strReplace$default);
                                                } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Long.TYPE))) {
                                                    str9 = (String) StringsKt.toLongOrNull(strReplace$default);
                                                } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Float.TYPE))) {
                                                    str9 = (String) StringsKt.toFloatOrNull(strReplace$default);
                                                } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Double.TYPE))) {
                                                    str9 = (String) StringsKt.toDoubleOrNull(strReplace$default);
                                                } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Short.TYPE))) {
                                                    str9 = (String) StringsKt.toShortOrNull(strReplace$default);
                                                } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Byte.TYPE))) {
                                                    str9 = (String) StringsKt.toByteOrNull(strReplace$default);
                                                }
                                            } else {
                                                if (String.class != String.class) {
                                                }
                                                function11.invoke(str8);
                                            }
                                            str8 = str9;
                                            function11.invoke(str8);
                                        }
                                    } else {
                                        if (Number.class.isAssignableFrom(String.class)) {
                                            String strReplace$default2 = StringsKt.replace$default(str8, ",", "", false, 4, (Object) null);
                                            KClass orCreateKotlinClass2 = Reflection.getOrCreateKotlinClass(String.class);
                                            if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Integer.TYPE))) {
                                                str9 = (String) StringsKt.toIntOrNull(strReplace$default2);
                                            } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Long.TYPE))) {
                                                str9 = (String) StringsKt.toLongOrNull(strReplace$default2);
                                            } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Float.TYPE))) {
                                                str9 = (String) StringsKt.toFloatOrNull(strReplace$default2);
                                            } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Double.TYPE))) {
                                                str9 = (String) StringsKt.toDoubleOrNull(strReplace$default2);
                                            } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Short.TYPE))) {
                                                str9 = (String) StringsKt.toShortOrNull(strReplace$default2);
                                            } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Byte.TYPE))) {
                                                str9 = (String) StringsKt.toByteOrNull(strReplace$default2);
                                            }
                                        } else if (String.class == String.class) {
                                            str9 = str8;
                                        }
                                        function10.invoke(str9, str8);
                                    }
                                    String strFormFieldText2 = FormFieldTextFieldViewKt.formFieldText((FormFieldProperty) formFieldPropertyViewModel4.getModel().getValue(), visualTransformation2);
                                    if (Intrinsics.areEqual(strFormFieldText2, FormFieldTextFieldViewKt.m10752FormFieldTextFieldView_wUVbmXQ$lambda3(mutableState6).getText())) {
                                        return;
                                    }
                                    MutableState mutableState9 = mutableState6;
                                    mutableState9.setValue(FormFieldTextFieldViewKt.withFormFieldText(FormFieldTextFieldViewKt.m10752FormFieldTextFieldView_wUVbmXQ$lambda3(mutableState9), strFormFieldText2));
                                }
                            };
                            composer2.updateRememberedValue(objRememberedValue12);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        CCCTextFieldKt.CCCTextField(textFieldValueM10752FormFieldTextFieldView_wUVbmXQ$lambda3, (Function1) objRememberedValue12, modifierOnFocusChanged, zIsEnabled3, zIsReadOnly3, false, textStyle, null, null, null, function9, null, null, null, hasRequiredFieldError3, none, keyboardOptions3, null, z10, 0, 0, true, z11, listListOf, null, null, null, textFieldColorsM4277colors0hiis_0, composer2, 0, 0, 48, 119159712);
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
                }, composerStartRestartGroup, 54), null, null, composerStartRestartGroup, 221190, 1797120, 393216);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composerStartRestartGroup.endNode();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                Modifier modifierM2047paddingqDBjuR1 = PaddingKt.m2047paddingqDBjuR0(BackgroundKt.m1455backgroundbw27NRU$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, str3), ColorKt.getPrimaryBg(), null, 2, null), Dp.m9424constructorimpl(24.0f), Dp.m9424constructorimpl(19.0f), Dp.m9424constructorimpl(24.0f), Dp.m9424constructorimpl(10.0f));
                Arrangement.HorizontalOrVertical horizontalOrVerticalM1914spacedBy0680j_7 = Arrangement.INSTANCE.m1914spacedBy0680j_4(Dp.m9424constructorimpl(16.0f));
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                MeasurePolicy measurePolicyColumnMeasurePolicy4 = ColumnKt.columnMeasurePolicy(horizontalOrVerticalM1914spacedBy0680j_7, Alignment.INSTANCE.getStart(), composerStartRestartGroup, 6);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                int iHashCode6 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap6 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier6 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM2047paddingqDBjuR1);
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
                Composer composerM5689constructorimpl6 = Updater.m5689constructorimpl(composerStartRestartGroup);
                Updater.m5697setimpl(composerM5689constructorimpl6, measurePolicyColumnMeasurePolicy4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m5697setimpl(composerM5689constructorimpl6, currentCompositionLocalMap6, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m5693initimpl(composerM5689constructorimpl6, Integer.valueOf(iHashCode6), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m5695reconcileimpl(composerM5689constructorimpl6, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m5697setimpl(composerM5689constructorimpl6, modifierMaterializeModifier6, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance4 = ColumnScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -675848320, "C84@3549L48,92@3914L38,86@3611L355,104@4344L80:WorkfilePhotoDetailView.kt#ak5mm4");
                WorkfileVehiclePhotoDetailViewFactoryKt.WorkfileVehiclePhotoDetailViewFactory(viewModel, composerStartRestartGroup, i7 & 14);
                Modifier modifierBringIntoViewRequester2 = BringIntoViewRequesterKt.bringIntoViewRequester(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, str3), bringIntoViewRequester);
                FormFieldPropertyViewModel<String> notes2 = viewModel.getNotes();
                long jM6624getWhite0d7_KjU2 = Color.INSTANCE.m6624getWhite0d7_KjU();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1917871934, "CC(remember):WorkfilePhotoDetailView.kt#9igjgp");
                zChangedInstance2 = composerStartRestartGroup.changedInstance(viewModel);
                objRememberedValue9 = composerStartRestartGroup.rememberedValue();
                if (zChangedInstance2) {
                    objRememberedValue9 = new Function1() { // from class: com.cccis.cccone.views.workFile.common.photoDetail.WorkfilePhotoDetailViewKt$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return WorkfilePhotoDetailViewKt.WorkfilePhotoDetailView$lambda$8$1$0$0(viewModel, (String) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue9);
                } else {
                    objRememberedValue9 = new Function1() { // from class: com.cccis.cccone.views.workFile.common.photoDetail.WorkfilePhotoDetailViewKt$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return WorkfilePhotoDetailViewKt.WorkfilePhotoDetailView$lambda$8$1$0$0(viewModel, (String) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue9);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                photoDetailViewModel = viewModel;
                FormFieldNotesTextFieldViewKt.m10735FormFieldNotesTextFieldViewESYzSA(notes2, modifierBringIntoViewRequester2, 0.0f, 0, 0L, null, null, jM6624getWhite0d7_KjU2, (Function1) objRememberedValue9, composerStartRestartGroup, 12582912, 124);
                composerStartRestartGroup = composerStartRestartGroup;
                if (WorkfilePhotoDetailView$lambda$3(stateCollectAsState2).isVisible()) {
                    composerStartRestartGroup.startReplaceGroup(-675406292);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "100@4260L38,96@4030L286");
                    Modifier modifierFillMaxWidth$default4 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, str3);
                    DropDownFormFieldPropertyViewModel<RepairPhase> repairPhase2 = photoDetailViewModel.getRepairPhase();
                    Color colorM6577boximpl8 = Color.m6577boximpl(Color.INSTANCE.m6624getWhite0d7_KjU());
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1917883006, "CC(remember):WorkfilePhotoDetailView.kt#9igjgp");
                    zChangedInstance3 = composerStartRestartGroup.changedInstance(photoDetailViewModel);
                    objRememberedValue10 = composerStartRestartGroup.rememberedValue();
                    if (zChangedInstance3) {
                        objRememberedValue10 = new Function1() { // from class: com.cccis.cccone.views.workFile.common.photoDetail.WorkfilePhotoDetailViewKt$$ExternalSyntheticLambda2
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return WorkfilePhotoDetailViewKt.WorkfilePhotoDetailView$lambda$8$1$1$0(photoDetailViewModel, (PickerItem) obj);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue10);
                    } else {
                        objRememberedValue10 = new Function1() { // from class: com.cccis.cccone.views.workFile.common.photoDetail.WorkfilePhotoDetailViewKt$$ExternalSyntheticLambda2
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return WorkfilePhotoDetailViewKt.WorkfilePhotoDetailView$lambda$8$1$1$0(photoDetailViewModel, (PickerItem) obj);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue10);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    FormFieldDropDownViewKt.m10733FormFieldDropDownViewyqfXm3s(modifierFillMaxWidth$default4, repairPhase2, colorM6577boximpl8, null, null, false, false, 0, 0.0f, (Function1) objRememberedValue10, composerStartRestartGroup, 390, TypedValues.PositionType.TYPE_PERCENT_HEIGHT);
                    composerStartRestartGroup.endReplaceGroup();
                } else {
                    composerStartRestartGroup.startReplaceGroup(-675100694);
                    composerStartRestartGroup.endReplaceGroup();
                }
                PhotoInformationViewKt.PhotoInformationView(WorkfilePhotoDetailView$lambda$0(stateCollectAsState4), PaddingKt.m2048paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, 0.0f, 0.0f, Dp.m9424constructorimpl(10.0f), 7, null), composerStartRestartGroup, 48, 0);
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
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                modifier2 = modifier4;
            } else {
                photoDetailViewModel = viewModel;
                composerStartRestartGroup.skipToGroupEnd();
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.workFile.common.photoDetail.WorkfilePhotoDetailViewKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return WorkfilePhotoDetailViewKt.WorkfilePhotoDetailView$lambda$9(photoDetailViewModel, modifier2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 48;
        modifier2 = modifier;
        if ((i3 & 19) != 18) {
            z = true;
        } else {
            z = false;
        }
        if (composerStartRestartGroup.shouldExecute(z, i3 & 1)) {
            if (i5 != 0) {
                companion = Modifier.INSTANCE;
            } else {
                companion = modifier2;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(167963596, i3, -1, "com.cccis.cccone.views.workFile.common.photoDetail.WorkfilePhotoDetailView (WorkfilePhotoDetailView.kt:32)");
            }
            State stateCollectAsState6 = SnapshotStateKt.collectAsState(viewModel.getModel(), null, composerStartRestartGroup, 0, 1);
            State stateCollectAsState7 = SnapshotStateKt.collectAsState(viewModel.getName().getModel(), null, composerStartRestartGroup, 0, 1);
            stateCollectAsState = SnapshotStateKt.collectAsState(viewModel.getNotes().getModel(), null, composerStartRestartGroup, 0, 1);
            stateCollectAsState2 = SnapshotStateKt.collectAsState(viewModel.getRepairPhase().getModel(), null, composerStartRestartGroup, 0, 1);
            ProvidableCompositionLocal<Density> localDensity2 = CompositionLocalsKt.getLocalDensity();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            objConsume = composerStartRestartGroup.consume(localDensity2);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            if (WindowInsets_androidKt.getIme(WindowInsets.INSTANCE, composerStartRestartGroup, 6).getBottom((Density) objConsume) > 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1795725903, "CC(remember):WorkfilePhotoDetailView.kt#9igjgp");
            objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = BringIntoViewRequesterKt.BringIntoViewRequester();
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            BringIntoViewRequester bringIntoViewRequester3 = (BringIntoViewRequester) objRememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1795723471, "CC(remember):WorkfilePhotoDetailView.kt#9igjgp");
            objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = BringIntoViewRequesterKt.BringIntoViewRequester();
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            bringIntoViewRequester = (BringIntoViewRequester) objRememberedValue2;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            Boolean boolValueOf9 = Boolean.valueOf(WorkfilePhotoDetailView$lambda$1(stateCollectAsState7).isFocused());
            Boolean boolValueOf10 = Boolean.valueOf(z2);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1795720425, "CC(remember):WorkfilePhotoDetailView.kt#9igjgp");
            zChanged = composerStartRestartGroup.changed(stateCollectAsState7) | composerStartRestartGroup.changedInstance(bringIntoViewRequester3);
            workfilePhotoDetailViewKt$WorkfilePhotoDetailView$1$1RememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChanged) {
                i4 = i3;
                if (workfilePhotoDetailViewKt$WorkfilePhotoDetailView$1$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                EffectsKt.LaunchedEffect(boolValueOf9, boolValueOf10, (Function2) workfilePhotoDetailViewKt$WorkfilePhotoDetailView$1$1RememberedValue, composerStartRestartGroup, 0);
                Boolean boolValueOf11 = Boolean.valueOf(WorkfilePhotoDetailView$lambda$2(stateCollectAsState).isFocused());
                Boolean boolValueOf12 = Boolean.valueOf(z2);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1795715175, "CC(remember):WorkfilePhotoDetailView.kt#9igjgp");
                zChanged2 = composerStartRestartGroup.changed(stateCollectAsState) | composerStartRestartGroup.changedInstance(bringIntoViewRequester);
                workfilePhotoDetailViewKt$WorkfilePhotoDetailView$2$1RememberedValue = composerStartRestartGroup.rememberedValue();
                if (zChanged2) {
                    workfilePhotoDetailViewKt$WorkfilePhotoDetailView$2$1RememberedValue = new WorkfilePhotoDetailViewKt$WorkfilePhotoDetailView$2$1(bringIntoViewRequester, stateCollectAsState, null);
                    composerStartRestartGroup.updateRememberedValue(workfilePhotoDetailViewKt$WorkfilePhotoDetailView$2$1RememberedValue);
                } else {
                    workfilePhotoDetailViewKt$WorkfilePhotoDetailView$2$1RememberedValue = new WorkfilePhotoDetailViewKt$WorkfilePhotoDetailView$2$1(bringIntoViewRequester, stateCollectAsState, null);
                    composerStartRestartGroup.updateRememberedValue(workfilePhotoDetailViewKt$WorkfilePhotoDetailView$2$1RememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                EffectsKt.LaunchedEffect(boolValueOf11, boolValueOf12, (Function2) workfilePhotoDetailViewKt$WorkfilePhotoDetailView$2$1RememberedValue, composerStartRestartGroup, 0);
                Arrangement.HorizontalOrVertical horizontalOrVerticalM1914spacedBy0680j_8 = Arrangement.INSTANCE.m1914spacedBy0680j_4(Dp.m9424constructorimpl(0.0f));
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                MeasurePolicy measurePolicyColumnMeasurePolicy5 = ColumnKt.columnMeasurePolicy(horizontalOrVerticalM1914spacedBy0680j_8, Alignment.INSTANCE.getStart(), composerStartRestartGroup, 6);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                int iHashCode7 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap7 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier7 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion);
                constructor = ComposeUiNode.INSTANCE.getConstructor();
                Modifier modifier5 = companion;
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
                Updater.m5697setimpl(composerM5689constructorimpl7, measurePolicyColumnMeasurePolicy5, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m5697setimpl(composerM5689constructorimpl7, currentCompositionLocalMap7, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m5693initimpl(composerM5689constructorimpl7, Integer.valueOf(iHashCode7), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m5695reconcileimpl(composerM5689constructorimpl7, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m5697setimpl(composerM5689constructorimpl7, modifierMaterializeModifier7, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance5 = ColumnScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -986964713, "C58@2536L723,77@3269L1165:WorkfilePhotoDetailView.kt#ak5mm4");
                Modifier modifierM2045paddingVpY3zN6 = PaddingKt.m2045paddingVpY3zN4(BackgroundKt.m1455backgroundbw27NRU$default(SizeKt.fillMaxWidth$default(BringIntoViewRequesterKt.bringIntoViewRequester(Modifier.INSTANCE, bringIntoViewRequester3), 0.0f, 1, null), Color.INSTANCE.m6624getWhite0d7_KjU(), null, 2, null), Dp.m9424constructorimpl(24.0f), Dp.m9424constructorimpl(10.0f));
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                MeasurePolicy measurePolicyRowMeasurePolicy3 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), Alignment.INSTANCE.getTop(), composerStartRestartGroup, 0);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                int iHashCode8 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap8 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier8 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM2045paddingVpY3zN6);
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
                Updater.m5697setimpl(composerM5689constructorimpl8, measurePolicyRowMeasurePolicy3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m5697setimpl(composerM5689constructorimpl8, currentCompositionLocalMap8, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m5693initimpl(composerM5689constructorimpl8, Integer.valueOf(iHashCode8), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m5695reconcileimpl(composerM5689constructorimpl8, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m5697setimpl(composerM5689constructorimpl8, modifierMaterializeModifier8, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance3 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -850796003, "C73@3204L31,65@2801L448:WorkfilePhotoDetailView.kt#ak5mm4");
                Modifier modifierFillMaxWidth$default5 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                name = viewModel.getName();
                TextBoxLabelPosition textBoxLabelPosition3 = TextBoxLabelPosition.Left;
                Dp dpM9422boximpl3 = Dp.m9422boximpl(Dp.m9424constructorimpl(0.0f));
                Color colorM6577boximpl9 = Color.m6577boximpl(Color.INSTANCE.m6624getWhite0d7_KjU());
                final Color colorM6577boximpl10 = Color.m6577boximpl(ColorKt.getDisabledGrey());
                Color colorM6577boximpl11 = Color.m6577boximpl(Color.INSTANCE.m6624getWhite0d7_KjU());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1690000539, "CC(remember):WorkfilePhotoDetailView.kt#9igjgp");
                zChangedInstance = composerStartRestartGroup.changedInstance(viewModel);
                objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                if (zChangedInstance) {
                    objRememberedValue3 = new Function1() { // from class: com.cccis.cccone.views.workFile.common.photoDetail.WorkfilePhotoDetailViewKt$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return WorkfilePhotoDetailViewKt.WorkfilePhotoDetailView$lambda$8$0$0$0(viewModel, (String) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                } else {
                    objRememberedValue3 = new Function1() { // from class: com.cccis.cccone.views.workFile.common.photoDetail.WorkfilePhotoDetailViewKt$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return WorkfilePhotoDetailViewKt.WorkfilePhotoDetailView$lambda$8$0$0$0(viewModel, (String) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                }
                final Function1 function7 = (Function1) objRememberedValue3;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 389985199, "CC(FormFieldTextFieldView)N(modifier,width:c#ui.unit.Dp,viewModel,height:c#ui.unit.Dp,textAlign:c#ui.text.style.TextAlign,labelPosition,borderWidth:c#ui.unit.Dp,isErrorIgnored,supportingTextSize:c#ui.unit.TextUnit,numberFormatter,keyboardOptions,textFieldBackgroundColor:c#ui.graphics.Color,readOnlyTextColor:c#ui.graphics.Color,readOnlyBackgroundColor:c#ui.graphics.Color,visualTransformation,rightView,onChange,onChangeOfValueAndText)74@3532L29,75@3598L16,77@3717L7,80@3823L253,91@4098L34,98@4549L34,99@4622L119,99@4588L153,106@4772L854,106@4747L879,148@6519L5578,128@5633L6470:FormFieldTextFieldView.kt#4no5a7");
                final float fM9424constructorimpl3 = Dp.m9424constructorimpl(38.0f);
                iM9282getStarte0LSkKk = TextAlign.INSTANCE.m9282getStarte0LSkKk();
                long sp3 = TextUnitKt.getSp(11);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1113651788, "CC(remember):FormFieldTextFieldView.kt#9igjgp");
                objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue4 = new FocusRequester();
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                }
                final FocusRequester focusRequester3 = (FocusRequester) objRememberedValue4;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                stateCollectAsState3 = SnapshotStateKt.collectAsState(name.getModel(), null, composerStartRestartGroup, 0, 1);
                strFormFieldText = FormFieldTextFieldViewKt.formFieldText(FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(stateCollectAsState3), null);
                ProvidableCompositionLocal<FocusManager> localFocusManager3 = CompositionLocalsKt.getLocalFocusManager();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                Object objConsume4 = composerStartRestartGroup.consume(localFocusManager3);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                focusManager = (FocusManager) objConsume4;
                jFormFieldInitialSelection = FormFieldTextFieldViewKt.formFieldInitialSelection(FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(stateCollectAsState3), strFormFieldText);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1113661324, "CC(remember):FormFieldTextFieldView.kt#9igjgp");
                objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue5 != Composer.INSTANCE.getEmpty()) {
                    if (strFormFieldText.length() == 0) {
                        jM8852getZerod9O1mEE = TextRange.INSTANCE.m8852getZerod9O1mEE();
                    } else {
                        jM8852getZerod9O1mEE = jFormFieldInitialSelection;
                    }
                    objRememberedValue5 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(new TextFieldValue(strFormFieldText, jM8852getZerod9O1mEE, (TextRange) null, 4, (DefaultConstructorMarker) null), null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                }
                mutableState = (MutableState) objRememberedValue5;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1113669905, "CC(remember):FormFieldTextFieldView.kt#9igjgp");
                objRememberedValue6 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue6 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
                }
                final MutableState mutableState5 = (MutableState) objRememberedValue6;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                if (TextAlign.m9273equalsimpl0(iM9282getStarte0LSkKk, TextAlign.INSTANCE.m9278getEnde0LSkKk())) {
                    z3 = true;
                } else {
                    z3 = true;
                }
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1113684337, "CC(remember):FormFieldTextFieldView.kt#9igjgp");
                objRememberedValue7 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue7 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue7);
                }
                mutableState2 = (MutableState) objRememberedValue7;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                Boolean boolValueOf13 = Boolean.valueOf(FormFieldTextFieldViewKt.m10756FormFieldTextFieldView_wUVbmXQ$lambda9(mutableState2));
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1113686758, "CC(remember):FormFieldTextFieldView.kt#9igjgp");
                objRememberedValue8 = composerStartRestartGroup.rememberedValue();
                final boolean z8 = z3;
                if (objRememberedValue8 == Composer.INSTANCE.getEmpty()) {
                    FormFieldTextFieldViewKt$FormFieldTextFieldView$1$1 formFieldTextFieldViewKt$FormFieldTextFieldView$1$3 = new FormFieldTextFieldViewKt$FormFieldTextFieldView$1$1(mutableState2, null);
                    composerStartRestartGroup.updateRememberedValue(formFieldTextFieldViewKt$FormFieldTextFieldView$1$3);
                    str = null;
                    objRememberedValue8 = formFieldTextFieldViewKt$FormFieldTextFieldView$1$3;
                } else {
                    str = null;
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                EffectsKt.LaunchedEffect(boolValueOf13, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) objRememberedValue8, composerStartRestartGroup, 0);
                FormFieldProperty formFieldPropertyM10750FormFieldTextFieldView_wUVbmXQ$lambda3 = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(stateCollectAsState3);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1113692293, "CC(remember):FormFieldTextFieldView.kt#9igjgp");
                zChanged3 = composerStartRestartGroup.changed(strFormFieldText) | composerStartRestartGroup.changed(stateCollectAsState3) | composerStartRestartGroup.changedInstance(focusManager) | composerStartRestartGroup.changedInstance(name) | composerStartRestartGroup.changed((Object) null);
                formFieldTextFieldViewKt$FormFieldTextFieldView$2$1RememberedValue = composerStartRestartGroup.rememberedValue();
                if (zChanged3) {
                    str2 = strFormFieldText;
                    formFieldPropertyViewModel = name;
                    visualTransformation = null;
                    state = stateCollectAsState3;
                    formFieldTextFieldViewKt$FormFieldTextFieldView$2$1RememberedValue = new FormFieldTextFieldViewKt$FormFieldTextFieldView$2$1(str2, focusManager, formFieldPropertyViewModel, null, stateCollectAsState3, mutableState, null);
                    composerStartRestartGroup.updateRememberedValue(formFieldTextFieldViewKt$FormFieldTextFieldView$2$1RememberedValue);
                } else {
                    str2 = strFormFieldText;
                    formFieldPropertyViewModel = name;
                    visualTransformation = null;
                    state = stateCollectAsState3;
                    formFieldTextFieldViewKt$FormFieldTextFieldView$2$1RememberedValue = new FormFieldTextFieldViewKt$FormFieldTextFieldView$2$1(str2, focusManager, formFieldPropertyViewModel, null, stateCollectAsState3, mutableState, null);
                    composerStartRestartGroup.updateRememberedValue(formFieldTextFieldViewKt$FormFieldTextFieldView$2$1RememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                EffectsKt.LaunchedEffect(formFieldPropertyM10750FormFieldTextFieldView_wUVbmXQ$lambda3, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) formFieldTextFieldViewKt$FormFieldTextFieldView$2$1RememberedValue, composerStartRestartGroup, 0);
                String label3 = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state).getLabel();
                boolean zIsEnabled3 = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state).isEnabled();
                boolean zIsReadOnly3 = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state).isReadOnly();
                boolean zIsFocused3 = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state).isFocused();
                boolean hasRequiredFieldError3 = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state).getHasRequiredFieldError();
                validationError = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state).getValidationError();
                if (validationError != null) {
                    message = validationError.getMessage();
                } else {
                    message = str;
                }
                if (FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state).getHasRequiredFieldError()) {
                    secondaryText = ColorKt.getRed();
                } else if (FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state).getHasWarning()) {
                    secondaryText = ColorsKt.getWarningOrange();
                } else {
                    secondaryText = ColorKt.getSecondaryText();
                }
                long j3 = secondaryText;
                final boolean z9 = false;
                final KeyboardOptions keyboardOptions3 = null;
                final CCCDecimalNumberFormatter cCCDecimalNumberFormatter3 = null;
                final Function2 function8 = null;
                final Function2 function9 = null;
                final String str6 = str2;
                int i8 = i4;
                str3 = str;
                TextBoxViewKt.m10702TextBoxViewGst9eN8(modifierFillMaxWidth$default5, fM9424constructorimpl3, null, label3, textBoxLabelPosition3, dpM9422boximpl3, zIsEnabled3, zIsReadOnly3, zIsFocused3, hasRequiredFieldError3, message, j3, sp3, colorM6577boximpl9, colorM6577boximpl11, true, ComposableLambdaKt.rememberComposableLambda(1649212286, true, new Function3<Dp, Composer, Integer, Unit>() { // from class: com.cccis.cccone.views.workFile.common.photoDetail.WorkfilePhotoDetailViewKt$WorkfilePhotoDetailView$lambda$8$0$$inlined$FormFieldTextFieldView-wUVbmXQ$1
                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(Dp dp, Composer composer2, Integer num) {
                        m11463invoke8Feqmps(dp.m9438unboximpl(), composer2, num.intValue());
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke-8Feqmps, reason: not valid java name */
                    public final void m11463invoke8Feqmps(float f, Composer composer2, int i9) {
                        final FormFieldPropertyViewModel formFieldPropertyViewModel2;
                        KeyboardOptions keyboardOptions4;
                        ComposerKt.sourceInformation(composer2, "CN(it:c#ui.unit.Dp)149@6533L5554:FormFieldTextFieldView.kt#4no5a7");
                        if (!composer2.shouldExecute((i9 & 17) != 16, i9 & 1)) {
                            composer2.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1649212286, i9, -1, "com.cccis.cccone.app.ui.compose.component.form.FormFieldTextFieldView.<anonymous> (FormFieldTextFieldView.kt:149)");
                        }
                        Modifier modifierM2076height3ABfNKs = SizeKt.m2076height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), fM9424constructorimpl3);
                        Alignment center = Alignment.INSTANCE.getCenter();
                        float f2 = fM9424constructorimpl3;
                        FocusRequester focusRequester4 = focusRequester3;
                        FormFieldPropertyViewModel formFieldPropertyViewModel3 = formFieldPropertyViewModel;
                        final String str7 = str6;
                        final long j4 = jFormFieldInitialSelection;
                        final boolean z10 = z8;
                        boolean z11 = z9;
                        Color color = colorM6577boximpl10;
                        int i10 = iM9282getStarte0LSkKk;
                        KeyboardOptions keyboardOptions5 = keyboardOptions3;
                        final VisualTransformation visualTransformation2 = visualTransformation;
                        final CCCDecimalNumberFormatter cCCDecimalNumberFormatter4 = cCCDecimalNumberFormatter3;
                        final State state2 = state;
                        final Function2 function10 = function8;
                        final Function1 function11 = function7;
                        Function2 function12 = function9;
                        final MutableState mutableState6 = mutableState5;
                        final MutableState mutableState7 = mutableState;
                        final MutableState mutableState8 = mutableState2;
                        ComposerKt.sourceInformationMarkerStart(composer2, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                        MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
                        ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                        int iHashCode9 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
                        CompositionLocalMap currentCompositionLocalMap9 = composer2.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier9 = ComposedModifierKt.materializeModifier(composer2, modifierM2076height3ABfNKs);
                        Function0<ComposeUiNode> constructor4 = ComposeUiNode.INSTANCE.getConstructor();
                        ComposerKt.sourceInformationMarkerStart(composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                        if (!(composer2.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        composer2.startReusableNode();
                        if (composer2.getInserting()) {
                            composer2.createNode(constructor4);
                        } else {
                            composer2.useNode();
                        }
                        Composer composerM5689constructorimpl9 = Updater.m5689constructorimpl(composer2);
                        Updater.m5697setimpl(composerM5689constructorimpl9, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m5697setimpl(composerM5689constructorimpl9, currentCompositionLocalMap9, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Updater.m5693initimpl(composerM5689constructorimpl9, Integer.valueOf(iHashCode9), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                        Updater.m5695reconcileimpl(composerM5689constructorimpl9, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                        Updater.m5697setimpl(composerM5689constructorimpl9, modifierMaterializeModifier9, ComposeUiNode.INSTANCE.getSetModifier());
                        ComposerKt.sourceInformationMarkerStart(composer2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                        BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart(composer2, 1031910774, "C161@6996L706,236@11168L887,178@7891L1814,155@6720L5353:FormFieldTextFieldView.kt#4no5a7");
                        Modifier modifierFocusRequester = FocusRequesterModifierKt.focusRequester(SizeKt.m2076height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), f2), focusRequester4);
                        ComposerKt.sourceInformationMarkerStart(composer2, 864575622, "CC(remember):FormFieldTextFieldView.kt#9igjgp");
                        boolean zChangedInstance4 = composer2.changedInstance(formFieldPropertyViewModel3) | composer2.changed(str7) | composer2.changed(j4) | composer2.changed(z10);
                        Object objRememberedValue11 = composer2.rememberedValue();
                        if (zChangedInstance4 || objRememberedValue11 == Composer.INSTANCE.getEmpty()) {
                            formFieldPropertyViewModel2 = formFieldPropertyViewModel3;
                            objRememberedValue11 = (Function1) new Function1<FocusState, Unit>() { // from class: com.cccis.cccone.views.workFile.common.photoDetail.WorkfilePhotoDetailViewKt$WorkfilePhotoDetailView$lambda$8$0$$inlined$FormFieldTextFieldView-wUVbmXQ$1.1
                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Unit invoke(FocusState focusState) {
                                    invoke2(focusState);
                                    return Unit.INSTANCE;
                                }

                                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                                public final void invoke2(FocusState focusState) {
                                    Intrinsics.checkNotNullParameter(focusState, "focusState");
                                    formFieldPropertyViewModel2.onFocusChanged(focusState.isFocused());
                                    if (focusState.isFocused() && !FormFieldTextFieldViewKt.m10754FormFieldTextFieldView_wUVbmXQ$lambda6(mutableState6)) {
                                        MutableState mutableState9 = mutableState7;
                                        mutableState9.setValue(TextFieldValue.m9093copy3r_uNRQ$default(FormFieldTextFieldViewKt.m10752FormFieldTextFieldView_wUVbmXQ$lambda3(mutableState9), str7, j4, (TextRange) null, 4, (Object) null));
                                        FormFieldTextFieldViewKt.m10751FormFieldTextFieldView_wUVbmXQ$lambda10(mutableState8, z10);
                                    } else if (!focusState.isFocused()) {
                                        FormFieldTextFieldViewKt.m10751FormFieldTextFieldView_wUVbmXQ$lambda10(mutableState8, false);
                                    }
                                    FormFieldTextFieldViewKt.m10755FormFieldTextFieldView_wUVbmXQ$lambda7(mutableState6, focusState.isFocused());
                                }
                            };
                            composer2.updateRememberedValue(objRememberedValue11);
                        } else {
                            formFieldPropertyViewModel2 = formFieldPropertyViewModel3;
                        }
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        Modifier modifierOnFocusChanged = FocusChangedModifierKt.onFocusChanged(modifierFocusRequester, (Function1) objRememberedValue11);
                        boolean zIsEnabled4 = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state2).isEnabled();
                        boolean zIsReadOnly4 = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state2).isReadOnly();
                        TextFieldValue textFieldValueM10752FormFieldTextFieldView_wUVbmXQ$lambda3 = FormFieldTextFieldViewKt.m10752FormFieldTextFieldView_wUVbmXQ$lambda3(r17);
                        List listListOf = CollectionsKt.listOf((Object[]) new ITextInputFilter[]{new EmojiInputFilter(), new MaxLengthInputFilter(FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state2).getMaxLength()), new InvalidCharacterInputFilter(FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state2).getInvalidCharacterSet())});
                        boolean hasRequiredFieldError4 = z11 ? false : FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state2).getHasRequiredFieldError();
                        boolean z12 = !FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state2).isMultiLine();
                        boolean z13 = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state2).getPlaceholder() != null && !FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state2).isFocused() && FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state2).getValue() == null && FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state2).isMultiLine();
                        TextStyle textStyle = new TextStyle((!FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state2).isReadOnly() || color == null) ? Color.INSTANCE.m6623getUnspecified0d7_KjU() : color.m6597unboximpl(), TextUnitKt.getSp(15), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, i10, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16744444, (DefaultConstructorMarker) null);
                        if (keyboardOptions5 == null) {
                            keyboardOptions4 = new KeyboardOptions(0, (Boolean) null, Number.class.isAssignableFrom(String.class) ? KeyboardType.INSTANCE.m9085getNumberPjHm6EE() : KeyboardType.INSTANCE.m9084getEmailPjHm6EE(), 0, (PlatformImeOptions) null, (Boolean) null, (LocaleList) null, 123, (DefaultConstructorMarker) null);
                        } else {
                            keyboardOptions4 = keyboardOptions5;
                        }
                        VisualTransformation none = visualTransformation2 == null ? VisualTransformation.INSTANCE.getNone() : visualTransformation2;
                        final FormFieldPropertyViewModel formFieldPropertyViewModel4 = formFieldPropertyViewModel2;
                        TextFieldColors textFieldColorsM4277colors0hiis_0 = TextFieldDefaults.INSTANCE.m4277colors0hiis_0(0L, 0L, (!FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state2).isReadOnly() || color == null) ? ColorKt.getLightText() : color.m6597unboximpl(), 0L, Color.INSTANCE.m6622getTransparent0d7_KjU(), Color.INSTANCE.m6622getTransparent0d7_KjU(), Color.INSTANCE.m6622getTransparent0d7_KjU(), Color.INSTANCE.m6622getTransparent0d7_KjU(), ColorKt.getPrimaryBlue(), ColorKt.getRed(), new TextSelectionColors(ColorKt.getPrimaryBlue(), ColorKt.getPrimaryBlue(), null), Color.INSTANCE.m6622getTransparent0d7_KjU(), Color.INSTANCE.m6622getTransparent0d7_KjU(), Color.INSTANCE.m6622getTransparent0d7_KjU(), Color.INSTANCE.m6622getTransparent0d7_KjU(), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composer2, 920346624, 28086, 0, 0, 3072, 2147450891, 4095);
                        ComposerKt.sourceInformationMarkerStart(composer2, 864605370, "CC(remember):FormFieldTextFieldView.kt#9igjgp");
                        boolean zChangedInstance5 = composer2.changedInstance(cCCDecimalNumberFormatter4) | composer2.changed(state2) | composer2.changed(function10) | composer2.changed(function11) | composer2.changedInstance(formFieldPropertyViewModel4) | composer2.changed(visualTransformation2);
                        Object objRememberedValue12 = composer2.rememberedValue();
                        if (zChangedInstance5 || objRememberedValue12 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue12 = (Function1) new Function1<TextFieldValue, Unit>() { // from class: com.cccis.cccone.views.workFile.common.photoDetail.WorkfilePhotoDetailViewKt$WorkfilePhotoDetailView$lambda$8$0$$inlined$FormFieldTextFieldView-wUVbmXQ$1.2
                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Unit invoke(TextFieldValue textFieldValue) {
                                    invoke2(textFieldValue);
                                    return Unit.INSTANCE;
                                }

                                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                                public final void invoke2(TextFieldValue changedValue) {
                                    String str8;
                                    Intrinsics.checkNotNullParameter(changedValue, "changedValue");
                                    TextFieldValue textFieldValueM9092copy3r_uNRQ$default = (FormFieldTextFieldViewKt.m10756FormFieldTextFieldView_wUVbmXQ$lambda9(mutableState8) && Intrinsics.areEqual(changedValue.getText(), FormFieldTextFieldViewKt.m10752FormFieldTextFieldView_wUVbmXQ$lambda3(mutableState7).getText()) && TextRange.m8841getCollapsedimpl(changedValue.getSelection())) ? TextFieldValue.m9092copy3r_uNRQ$default(changedValue, (AnnotatedString) null, TextRangeKt.TextRange(changedValue.getText().length()), (TextRange) null, 5, (Object) null) : changedValue;
                                    FormFieldTextFieldViewKt.m10751FormFieldTextFieldView_wUVbmXQ$lambda10(mutableState8, false);
                                    String text = textFieldValueM9092copy3r_uNRQ$default.getText();
                                    CCCDecimalNumberFormatter cCCDecimalNumberFormatter5 = cCCDecimalNumberFormatter4;
                                    String str9 = (cCCDecimalNumberFormatter5 == null || (str8 = cCCDecimalNumberFormatter5.format(text, FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state2).getDisplay())) == null) ? text : str8;
                                    MutableState mutableState9 = mutableState7;
                                    if (!Intrinsics.areEqual(str9, text)) {
                                        textFieldValueM9092copy3r_uNRQ$default = FormFieldTextFieldViewKt.withFormFieldText(textFieldValueM9092copy3r_uNRQ$default, str9);
                                    }
                                    mutableState9.setValue(textFieldValueM9092copy3r_uNRQ$default);
                                    Function2 function13 = function10;
                                    String str10 = null;
                                    if (function13 == null) {
                                        Function1 function14 = function11;
                                        if (function14 != null) {
                                            if (Number.class.isAssignableFrom(String.class)) {
                                                String strReplace$default = StringsKt.replace$default(str9, ",", "", false, 4, (Object) null);
                                                KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(String.class);
                                                if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Integer.TYPE))) {
                                                    str10 = (String) StringsKt.toIntOrNull(strReplace$default);
                                                } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Long.TYPE))) {
                                                    str10 = (String) StringsKt.toLongOrNull(strReplace$default);
                                                } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Float.TYPE))) {
                                                    str10 = (String) StringsKt.toFloatOrNull(strReplace$default);
                                                } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Double.TYPE))) {
                                                    str10 = (String) StringsKt.toDoubleOrNull(strReplace$default);
                                                } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Short.TYPE))) {
                                                    str10 = (String) StringsKt.toShortOrNull(strReplace$default);
                                                } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Byte.TYPE))) {
                                                    str10 = (String) StringsKt.toByteOrNull(strReplace$default);
                                                }
                                            } else {
                                                if (String.class != String.class) {
                                                }
                                                function14.invoke(str9);
                                            }
                                            str9 = str10;
                                            function14.invoke(str9);
                                        }
                                    } else {
                                        if (Number.class.isAssignableFrom(String.class)) {
                                            String strReplace$default2 = StringsKt.replace$default(str9, ",", "", false, 4, (Object) null);
                                            KClass orCreateKotlinClass2 = Reflection.getOrCreateKotlinClass(String.class);
                                            if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Integer.TYPE))) {
                                                str10 = (String) StringsKt.toIntOrNull(strReplace$default2);
                                            } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Long.TYPE))) {
                                                str10 = (String) StringsKt.toLongOrNull(strReplace$default2);
                                            } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Float.TYPE))) {
                                                str10 = (String) StringsKt.toFloatOrNull(strReplace$default2);
                                            } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Double.TYPE))) {
                                                str10 = (String) StringsKt.toDoubleOrNull(strReplace$default2);
                                            } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Short.TYPE))) {
                                                str10 = (String) StringsKt.toShortOrNull(strReplace$default2);
                                            } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Byte.TYPE))) {
                                                str10 = (String) StringsKt.toByteOrNull(strReplace$default2);
                                            }
                                        } else if (String.class == String.class) {
                                            str10 = str9;
                                        }
                                        function13.invoke(str10, str9);
                                    }
                                    String strFormFieldText2 = FormFieldTextFieldViewKt.formFieldText((FormFieldProperty) formFieldPropertyViewModel4.getModel().getValue(), visualTransformation2);
                                    if (Intrinsics.areEqual(strFormFieldText2, FormFieldTextFieldViewKt.m10752FormFieldTextFieldView_wUVbmXQ$lambda3(mutableState7).getText())) {
                                        return;
                                    }
                                    MutableState mutableState10 = mutableState7;
                                    mutableState10.setValue(FormFieldTextFieldViewKt.withFormFieldText(FormFieldTextFieldViewKt.m10752FormFieldTextFieldView_wUVbmXQ$lambda3(mutableState10), strFormFieldText2));
                                }
                            };
                            composer2.updateRememberedValue(objRememberedValue12);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        CCCTextFieldKt.CCCTextField(textFieldValueM10752FormFieldTextFieldView_wUVbmXQ$lambda3, (Function1) objRememberedValue12, modifierOnFocusChanged, zIsEnabled4, zIsReadOnly4, false, textStyle, null, null, null, function12, null, null, null, hasRequiredFieldError4, none, keyboardOptions4, null, z12, 0, 0, true, z13, listListOf, null, null, null, textFieldColorsM4277colors0hiis_0, composer2, 0, 0, 48, 119159712);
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
                }, composerStartRestartGroup, 54), null, null, composerStartRestartGroup, 221190, 1797120, 393216);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composerStartRestartGroup.endNode();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                Modifier modifierM2047paddingqDBjuR2 = PaddingKt.m2047paddingqDBjuR0(BackgroundKt.m1455backgroundbw27NRU$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, str3), ColorKt.getPrimaryBg(), null, 2, null), Dp.m9424constructorimpl(24.0f), Dp.m9424constructorimpl(19.0f), Dp.m9424constructorimpl(24.0f), Dp.m9424constructorimpl(10.0f));
                Arrangement.HorizontalOrVertical horizontalOrVerticalM1914spacedBy0680j_9 = Arrangement.INSTANCE.m1914spacedBy0680j_4(Dp.m9424constructorimpl(16.0f));
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                MeasurePolicy measurePolicyColumnMeasurePolicy6 = ColumnKt.columnMeasurePolicy(horizontalOrVerticalM1914spacedBy0680j_9, Alignment.INSTANCE.getStart(), composerStartRestartGroup, 6);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                int iHashCode9 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap9 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier9 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM2047paddingqDBjuR2);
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
                Composer composerM5689constructorimpl9 = Updater.m5689constructorimpl(composerStartRestartGroup);
                Updater.m5697setimpl(composerM5689constructorimpl9, measurePolicyColumnMeasurePolicy6, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m5697setimpl(composerM5689constructorimpl9, currentCompositionLocalMap9, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m5693initimpl(composerM5689constructorimpl9, Integer.valueOf(iHashCode9), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m5695reconcileimpl(composerM5689constructorimpl9, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m5697setimpl(composerM5689constructorimpl9, modifierMaterializeModifier9, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance6 = ColumnScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -675848320, "C84@3549L48,92@3914L38,86@3611L355,104@4344L80:WorkfilePhotoDetailView.kt#ak5mm4");
                WorkfileVehiclePhotoDetailViewFactoryKt.WorkfileVehiclePhotoDetailViewFactory(viewModel, composerStartRestartGroup, i8 & 14);
                Modifier modifierBringIntoViewRequester3 = BringIntoViewRequesterKt.bringIntoViewRequester(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, str3), bringIntoViewRequester);
                FormFieldPropertyViewModel<String> notes3 = viewModel.getNotes();
                long jM6624getWhite0d7_KjU3 = Color.INSTANCE.m6624getWhite0d7_KjU();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1917871934, "CC(remember):WorkfilePhotoDetailView.kt#9igjgp");
                zChangedInstance2 = composerStartRestartGroup.changedInstance(viewModel);
                objRememberedValue9 = composerStartRestartGroup.rememberedValue();
                if (zChangedInstance2) {
                    objRememberedValue9 = new Function1() { // from class: com.cccis.cccone.views.workFile.common.photoDetail.WorkfilePhotoDetailViewKt$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return WorkfilePhotoDetailViewKt.WorkfilePhotoDetailView$lambda$8$1$0$0(viewModel, (String) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue9);
                } else {
                    objRememberedValue9 = new Function1() { // from class: com.cccis.cccone.views.workFile.common.photoDetail.WorkfilePhotoDetailViewKt$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return WorkfilePhotoDetailViewKt.WorkfilePhotoDetailView$lambda$8$1$0$0(viewModel, (String) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue9);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                photoDetailViewModel = viewModel;
                FormFieldNotesTextFieldViewKt.m10735FormFieldNotesTextFieldViewESYzSA(notes3, modifierBringIntoViewRequester3, 0.0f, 0, 0L, null, null, jM6624getWhite0d7_KjU3, (Function1) objRememberedValue9, composerStartRestartGroup, 12582912, 124);
                composerStartRestartGroup = composerStartRestartGroup;
                if (WorkfilePhotoDetailView$lambda$3(stateCollectAsState2).isVisible()) {
                    composerStartRestartGroup.startReplaceGroup(-675406292);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "100@4260L38,96@4030L286");
                    Modifier modifierFillMaxWidth$default6 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, str3);
                    DropDownFormFieldPropertyViewModel<RepairPhase> repairPhase3 = photoDetailViewModel.getRepairPhase();
                    Color colorM6577boximpl12 = Color.m6577boximpl(Color.INSTANCE.m6624getWhite0d7_KjU());
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1917883006, "CC(remember):WorkfilePhotoDetailView.kt#9igjgp");
                    zChangedInstance3 = composerStartRestartGroup.changedInstance(photoDetailViewModel);
                    objRememberedValue10 = composerStartRestartGroup.rememberedValue();
                    if (zChangedInstance3) {
                        objRememberedValue10 = new Function1() { // from class: com.cccis.cccone.views.workFile.common.photoDetail.WorkfilePhotoDetailViewKt$$ExternalSyntheticLambda2
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return WorkfilePhotoDetailViewKt.WorkfilePhotoDetailView$lambda$8$1$1$0(photoDetailViewModel, (PickerItem) obj);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue10);
                    } else {
                        objRememberedValue10 = new Function1() { // from class: com.cccis.cccone.views.workFile.common.photoDetail.WorkfilePhotoDetailViewKt$$ExternalSyntheticLambda2
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return WorkfilePhotoDetailViewKt.WorkfilePhotoDetailView$lambda$8$1$1$0(photoDetailViewModel, (PickerItem) obj);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue10);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    FormFieldDropDownViewKt.m10733FormFieldDropDownViewyqfXm3s(modifierFillMaxWidth$default6, repairPhase3, colorM6577boximpl12, null, null, false, false, 0, 0.0f, (Function1) objRememberedValue10, composerStartRestartGroup, 390, TypedValues.PositionType.TYPE_PERCENT_HEIGHT);
                    composerStartRestartGroup.endReplaceGroup();
                } else {
                    composerStartRestartGroup.startReplaceGroup(-675100694);
                    composerStartRestartGroup.endReplaceGroup();
                }
                PhotoInformationViewKt.PhotoInformationView(WorkfilePhotoDetailView$lambda$0(stateCollectAsState6), PaddingKt.m2048paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, 0.0f, 0.0f, Dp.m9424constructorimpl(10.0f), 7, null), composerStartRestartGroup, 48, 0);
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
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                modifier2 = modifier5;
            } else {
                i4 = i3;
            }
            workfilePhotoDetailViewKt$WorkfilePhotoDetailView$1$1RememberedValue = new WorkfilePhotoDetailViewKt$WorkfilePhotoDetailView$1$1(bringIntoViewRequester3, stateCollectAsState7, null);
            composerStartRestartGroup.updateRememberedValue(workfilePhotoDetailViewKt$WorkfilePhotoDetailView$1$1RememberedValue);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            EffectsKt.LaunchedEffect(boolValueOf9, boolValueOf10, (Function2) workfilePhotoDetailViewKt$WorkfilePhotoDetailView$1$1RememberedValue, composerStartRestartGroup, 0);
            Boolean boolValueOf14 = Boolean.valueOf(WorkfilePhotoDetailView$lambda$2(stateCollectAsState).isFocused());
            Boolean boolValueOf15 = Boolean.valueOf(z2);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1795715175, "CC(remember):WorkfilePhotoDetailView.kt#9igjgp");
            zChanged2 = composerStartRestartGroup.changed(stateCollectAsState) | composerStartRestartGroup.changedInstance(bringIntoViewRequester);
            workfilePhotoDetailViewKt$WorkfilePhotoDetailView$2$1RememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChanged2) {
                workfilePhotoDetailViewKt$WorkfilePhotoDetailView$2$1RememberedValue = new WorkfilePhotoDetailViewKt$WorkfilePhotoDetailView$2$1(bringIntoViewRequester, stateCollectAsState, null);
                composerStartRestartGroup.updateRememberedValue(workfilePhotoDetailViewKt$WorkfilePhotoDetailView$2$1RememberedValue);
            } else {
                workfilePhotoDetailViewKt$WorkfilePhotoDetailView$2$1RememberedValue = new WorkfilePhotoDetailViewKt$WorkfilePhotoDetailView$2$1(bringIntoViewRequester, stateCollectAsState, null);
                composerStartRestartGroup.updateRememberedValue(workfilePhotoDetailViewKt$WorkfilePhotoDetailView$2$1RememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            EffectsKt.LaunchedEffect(boolValueOf14, boolValueOf15, (Function2) workfilePhotoDetailViewKt$WorkfilePhotoDetailView$2$1RememberedValue, composerStartRestartGroup, 0);
            Arrangement.HorizontalOrVertical horizontalOrVerticalM1914spacedBy0680j_10 = Arrangement.INSTANCE.m1914spacedBy0680j_4(Dp.m9424constructorimpl(0.0f));
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy7 = ColumnKt.columnMeasurePolicy(horizontalOrVerticalM1914spacedBy0680j_10, Alignment.INSTANCE.getStart(), composerStartRestartGroup, 6);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode10 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap10 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier10 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion);
            constructor = ComposeUiNode.INSTANCE.getConstructor();
            Modifier modifier6 = companion;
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
            Composer composerM5689constructorimpl10 = Updater.m5689constructorimpl(composerStartRestartGroup);
            Updater.m5697setimpl(composerM5689constructorimpl10, measurePolicyColumnMeasurePolicy7, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5697setimpl(composerM5689constructorimpl10, currentCompositionLocalMap10, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m5693initimpl(composerM5689constructorimpl10, Integer.valueOf(iHashCode10), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m5695reconcileimpl(composerM5689constructorimpl10, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m5697setimpl(composerM5689constructorimpl10, modifierMaterializeModifier10, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance7 = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -986964713, "C58@2536L723,77@3269L1165:WorkfilePhotoDetailView.kt#ak5mm4");
            Modifier modifierM2045paddingVpY3zN7 = PaddingKt.m2045paddingVpY3zN4(BackgroundKt.m1455backgroundbw27NRU$default(SizeKt.fillMaxWidth$default(BringIntoViewRequesterKt.bringIntoViewRequester(Modifier.INSTANCE, bringIntoViewRequester3), 0.0f, 1, null), Color.INSTANCE.m6624getWhite0d7_KjU(), null, 2, null), Dp.m9424constructorimpl(24.0f), Dp.m9424constructorimpl(10.0f));
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy4 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), Alignment.INSTANCE.getTop(), composerStartRestartGroup, 0);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode11 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap11 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier11 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM2045paddingVpY3zN7);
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
            Composer composerM5689constructorimpl11 = Updater.m5689constructorimpl(composerStartRestartGroup);
            Updater.m5697setimpl(composerM5689constructorimpl11, measurePolicyRowMeasurePolicy4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5697setimpl(composerM5689constructorimpl11, currentCompositionLocalMap11, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m5693initimpl(composerM5689constructorimpl11, Integer.valueOf(iHashCode11), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m5695reconcileimpl(composerM5689constructorimpl11, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m5697setimpl(composerM5689constructorimpl11, modifierMaterializeModifier11, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance4 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -850796003, "C73@3204L31,65@2801L448:WorkfilePhotoDetailView.kt#ak5mm4");
            Modifier modifierFillMaxWidth$default7 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            name = viewModel.getName();
            TextBoxLabelPosition textBoxLabelPosition4 = TextBoxLabelPosition.Left;
            Dp dpM9422boximpl4 = Dp.m9422boximpl(Dp.m9424constructorimpl(0.0f));
            Color colorM6577boximpl13 = Color.m6577boximpl(Color.INSTANCE.m6624getWhite0d7_KjU());
            final Color colorM6577boximpl14 = Color.m6577boximpl(ColorKt.getDisabledGrey());
            Color colorM6577boximpl15 = Color.m6577boximpl(Color.INSTANCE.m6624getWhite0d7_KjU());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1690000539, "CC(remember):WorkfilePhotoDetailView.kt#9igjgp");
            zChangedInstance = composerStartRestartGroup.changedInstance(viewModel);
            objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance) {
                objRememberedValue3 = new Function1() { // from class: com.cccis.cccone.views.workFile.common.photoDetail.WorkfilePhotoDetailViewKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return WorkfilePhotoDetailViewKt.WorkfilePhotoDetailView$lambda$8$0$0$0(viewModel, (String) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            } else {
                objRememberedValue3 = new Function1() { // from class: com.cccis.cccone.views.workFile.common.photoDetail.WorkfilePhotoDetailViewKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return WorkfilePhotoDetailViewKt.WorkfilePhotoDetailView$lambda$8$0$0$0(viewModel, (String) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            final Function1 function10 = (Function1) objRememberedValue3;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 389985199, "CC(FormFieldTextFieldView)N(modifier,width:c#ui.unit.Dp,viewModel,height:c#ui.unit.Dp,textAlign:c#ui.text.style.TextAlign,labelPosition,borderWidth:c#ui.unit.Dp,isErrorIgnored,supportingTextSize:c#ui.unit.TextUnit,numberFormatter,keyboardOptions,textFieldBackgroundColor:c#ui.graphics.Color,readOnlyTextColor:c#ui.graphics.Color,readOnlyBackgroundColor:c#ui.graphics.Color,visualTransformation,rightView,onChange,onChangeOfValueAndText)74@3532L29,75@3598L16,77@3717L7,80@3823L253,91@4098L34,98@4549L34,99@4622L119,99@4588L153,106@4772L854,106@4747L879,148@6519L5578,128@5633L6470:FormFieldTextFieldView.kt#4no5a7");
            final float fM9424constructorimpl4 = Dp.m9424constructorimpl(38.0f);
            iM9282getStarte0LSkKk = TextAlign.INSTANCE.m9282getStarte0LSkKk();
            long sp4 = TextUnitKt.getSp(11);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1113651788, "CC(remember):FormFieldTextFieldView.kt#9igjgp");
            objRememberedValue4 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue4 = new FocusRequester();
                composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
            }
            final FocusRequester focusRequester4 = (FocusRequester) objRememberedValue4;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            stateCollectAsState3 = SnapshotStateKt.collectAsState(name.getModel(), null, composerStartRestartGroup, 0, 1);
            strFormFieldText = FormFieldTextFieldViewKt.formFieldText(FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(stateCollectAsState3), null);
            ProvidableCompositionLocal<FocusManager> localFocusManager4 = CompositionLocalsKt.getLocalFocusManager();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume5 = composerStartRestartGroup.consume(localFocusManager4);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            focusManager = (FocusManager) objConsume5;
            jFormFieldInitialSelection = FormFieldTextFieldViewKt.formFieldInitialSelection(FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(stateCollectAsState3), strFormFieldText);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1113661324, "CC(remember):FormFieldTextFieldView.kt#9igjgp");
            objRememberedValue5 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue5 != Composer.INSTANCE.getEmpty()) {
                if (strFormFieldText.length() == 0) {
                    jM8852getZerod9O1mEE = TextRange.INSTANCE.m8852getZerod9O1mEE();
                } else {
                    jM8852getZerod9O1mEE = jFormFieldInitialSelection;
                }
                objRememberedValue5 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(new TextFieldValue(strFormFieldText, jM8852getZerod9O1mEE, (TextRange) null, 4, (DefaultConstructorMarker) null), null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
            }
            mutableState = (MutableState) objRememberedValue5;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1113669905, "CC(remember):FormFieldTextFieldView.kt#9igjgp");
            objRememberedValue6 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue6 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
            }
            final MutableState mutableState6 = (MutableState) objRememberedValue6;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            if (TextAlign.m9273equalsimpl0(iM9282getStarte0LSkKk, TextAlign.INSTANCE.m9278getEnde0LSkKk())) {
                z3 = true;
            } else {
                z3 = true;
            }
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1113684337, "CC(remember):FormFieldTextFieldView.kt#9igjgp");
            objRememberedValue7 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue7 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue7);
            }
            mutableState2 = (MutableState) objRememberedValue7;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            Boolean boolValueOf16 = Boolean.valueOf(FormFieldTextFieldViewKt.m10756FormFieldTextFieldView_wUVbmXQ$lambda9(mutableState2));
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1113686758, "CC(remember):FormFieldTextFieldView.kt#9igjgp");
            objRememberedValue8 = composerStartRestartGroup.rememberedValue();
            final boolean z10 = z3;
            if (objRememberedValue8 == Composer.INSTANCE.getEmpty()) {
                FormFieldTextFieldViewKt$FormFieldTextFieldView$1$1 formFieldTextFieldViewKt$FormFieldTextFieldView$1$4 = new FormFieldTextFieldViewKt$FormFieldTextFieldView$1$1(mutableState2, null);
                composerStartRestartGroup.updateRememberedValue(formFieldTextFieldViewKt$FormFieldTextFieldView$1$4);
                str = null;
                objRememberedValue8 = formFieldTextFieldViewKt$FormFieldTextFieldView$1$4;
            } else {
                str = null;
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            EffectsKt.LaunchedEffect(boolValueOf16, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) objRememberedValue8, composerStartRestartGroup, 0);
            FormFieldProperty formFieldPropertyM10750FormFieldTextFieldView_wUVbmXQ$lambda4 = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(stateCollectAsState3);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1113692293, "CC(remember):FormFieldTextFieldView.kt#9igjgp");
            zChanged3 = composerStartRestartGroup.changed(strFormFieldText) | composerStartRestartGroup.changed(stateCollectAsState3) | composerStartRestartGroup.changedInstance(focusManager) | composerStartRestartGroup.changedInstance(name) | composerStartRestartGroup.changed((Object) null);
            formFieldTextFieldViewKt$FormFieldTextFieldView$2$1RememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChanged3) {
                str2 = strFormFieldText;
                formFieldPropertyViewModel = name;
                visualTransformation = null;
                state = stateCollectAsState3;
                formFieldTextFieldViewKt$FormFieldTextFieldView$2$1RememberedValue = new FormFieldTextFieldViewKt$FormFieldTextFieldView$2$1(str2, focusManager, formFieldPropertyViewModel, null, stateCollectAsState3, mutableState, null);
                composerStartRestartGroup.updateRememberedValue(formFieldTextFieldViewKt$FormFieldTextFieldView$2$1RememberedValue);
            } else {
                str2 = strFormFieldText;
                formFieldPropertyViewModel = name;
                visualTransformation = null;
                state = stateCollectAsState3;
                formFieldTextFieldViewKt$FormFieldTextFieldView$2$1RememberedValue = new FormFieldTextFieldViewKt$FormFieldTextFieldView$2$1(str2, focusManager, formFieldPropertyViewModel, null, stateCollectAsState3, mutableState, null);
                composerStartRestartGroup.updateRememberedValue(formFieldTextFieldViewKt$FormFieldTextFieldView$2$1RememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            EffectsKt.LaunchedEffect(formFieldPropertyM10750FormFieldTextFieldView_wUVbmXQ$lambda4, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) formFieldTextFieldViewKt$FormFieldTextFieldView$2$1RememberedValue, composerStartRestartGroup, 0);
            String label4 = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state).getLabel();
            boolean zIsEnabled4 = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state).isEnabled();
            boolean zIsReadOnly4 = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state).isReadOnly();
            boolean zIsFocused4 = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state).isFocused();
            boolean hasRequiredFieldError4 = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state).getHasRequiredFieldError();
            validationError = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state).getValidationError();
            if (validationError != null) {
                message = validationError.getMessage();
            } else {
                message = str;
            }
            if (FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state).getHasRequiredFieldError()) {
                secondaryText = ColorKt.getRed();
            } else if (FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state).getHasWarning()) {
                secondaryText = ColorsKt.getWarningOrange();
            } else {
                secondaryText = ColorKt.getSecondaryText();
            }
            long j4 = secondaryText;
            final boolean z11 = false;
            final KeyboardOptions keyboardOptions4 = null;
            final CCCDecimalNumberFormatter cCCDecimalNumberFormatter4 = null;
            final Function2 function11 = null;
            final Function2 function12 = null;
            final String str7 = str2;
            int i9 = i4;
            str3 = str;
            TextBoxViewKt.m10702TextBoxViewGst9eN8(modifierFillMaxWidth$default7, fM9424constructorimpl4, null, label4, textBoxLabelPosition4, dpM9422boximpl4, zIsEnabled4, zIsReadOnly4, zIsFocused4, hasRequiredFieldError4, message, j4, sp4, colorM6577boximpl13, colorM6577boximpl15, true, ComposableLambdaKt.rememberComposableLambda(1649212286, true, new Function3<Dp, Composer, Integer, Unit>() { // from class: com.cccis.cccone.views.workFile.common.photoDetail.WorkfilePhotoDetailViewKt$WorkfilePhotoDetailView$lambda$8$0$$inlined$FormFieldTextFieldView-wUVbmXQ$1
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(Dp dp, Composer composer2, Integer num) {
                    m11463invoke8Feqmps(dp.m9438unboximpl(), composer2, num.intValue());
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke-8Feqmps, reason: not valid java name */
                public final void m11463invoke8Feqmps(float f, Composer composer2, int i10) {
                    final FormFieldPropertyViewModel formFieldPropertyViewModel2;
                    KeyboardOptions keyboardOptions5;
                    ComposerKt.sourceInformation(composer2, "CN(it:c#ui.unit.Dp)149@6533L5554:FormFieldTextFieldView.kt#4no5a7");
                    if (!composer2.shouldExecute((i10 & 17) != 16, i10 & 1)) {
                        composer2.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1649212286, i10, -1, "com.cccis.cccone.app.ui.compose.component.form.FormFieldTextFieldView.<anonymous> (FormFieldTextFieldView.kt:149)");
                    }
                    Modifier modifierM2076height3ABfNKs = SizeKt.m2076height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), fM9424constructorimpl4);
                    Alignment center = Alignment.INSTANCE.getCenter();
                    float f2 = fM9424constructorimpl4;
                    FocusRequester focusRequester5 = focusRequester4;
                    FormFieldPropertyViewModel formFieldPropertyViewModel3 = formFieldPropertyViewModel;
                    final String str8 = str7;
                    final long j5 = jFormFieldInitialSelection;
                    final boolean z12 = z10;
                    boolean z13 = z11;
                    Color color = colorM6577boximpl14;
                    int i11 = iM9282getStarte0LSkKk;
                    KeyboardOptions keyboardOptions6 = keyboardOptions4;
                    final VisualTransformation visualTransformation2 = visualTransformation;
                    final CCCDecimalNumberFormatter cCCDecimalNumberFormatter5 = cCCDecimalNumberFormatter4;
                    final State state2 = state;
                    final Function2 function13 = function11;
                    final Function1 function14 = function10;
                    Function2 function15 = function12;
                    final MutableState mutableState7 = mutableState6;
                    final MutableState mutableState8 = mutableState;
                    final MutableState mutableState9 = mutableState2;
                    ComposerKt.sourceInformationMarkerStart(composer2, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
                    ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                    int iHashCode12 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
                    CompositionLocalMap currentCompositionLocalMap12 = composer2.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier12 = ComposedModifierKt.materializeModifier(composer2, modifierM2076height3ABfNKs);
                    Function0<ComposeUiNode> constructor4 = ComposeUiNode.INSTANCE.getConstructor();
                    ComposerKt.sourceInformationMarkerStart(composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!(composer2.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composer2.startReusableNode();
                    if (composer2.getInserting()) {
                        composer2.createNode(constructor4);
                    } else {
                        composer2.useNode();
                    }
                    Composer composerM5689constructorimpl12 = Updater.m5689constructorimpl(composer2);
                    Updater.m5697setimpl(composerM5689constructorimpl12, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m5697setimpl(composerM5689constructorimpl12, currentCompositionLocalMap12, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Updater.m5693initimpl(composerM5689constructorimpl12, Integer.valueOf(iHashCode12), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                    Updater.m5695reconcileimpl(composerM5689constructorimpl12, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                    Updater.m5697setimpl(composerM5689constructorimpl12, modifierMaterializeModifier12, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composer2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                    BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composer2, 1031910774, "C161@6996L706,236@11168L887,178@7891L1814,155@6720L5353:FormFieldTextFieldView.kt#4no5a7");
                    Modifier modifierFocusRequester = FocusRequesterModifierKt.focusRequester(SizeKt.m2076height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), f2), focusRequester5);
                    ComposerKt.sourceInformationMarkerStart(composer2, 864575622, "CC(remember):FormFieldTextFieldView.kt#9igjgp");
                    boolean zChangedInstance4 = composer2.changedInstance(formFieldPropertyViewModel3) | composer2.changed(str8) | composer2.changed(j5) | composer2.changed(z12);
                    Object objRememberedValue11 = composer2.rememberedValue();
                    if (zChangedInstance4 || objRememberedValue11 == Composer.INSTANCE.getEmpty()) {
                        formFieldPropertyViewModel2 = formFieldPropertyViewModel3;
                        objRememberedValue11 = (Function1) new Function1<FocusState, Unit>() { // from class: com.cccis.cccone.views.workFile.common.photoDetail.WorkfilePhotoDetailViewKt$WorkfilePhotoDetailView$lambda$8$0$$inlined$FormFieldTextFieldView-wUVbmXQ$1.1
                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Unit invoke(FocusState focusState) {
                                invoke2(focusState);
                                return Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2(FocusState focusState) {
                                Intrinsics.checkNotNullParameter(focusState, "focusState");
                                formFieldPropertyViewModel2.onFocusChanged(focusState.isFocused());
                                if (focusState.isFocused() && !FormFieldTextFieldViewKt.m10754FormFieldTextFieldView_wUVbmXQ$lambda6(mutableState7)) {
                                    MutableState mutableState10 = mutableState8;
                                    mutableState10.setValue(TextFieldValue.m9093copy3r_uNRQ$default(FormFieldTextFieldViewKt.m10752FormFieldTextFieldView_wUVbmXQ$lambda3(mutableState10), str8, j5, (TextRange) null, 4, (Object) null));
                                    FormFieldTextFieldViewKt.m10751FormFieldTextFieldView_wUVbmXQ$lambda10(mutableState9, z12);
                                } else if (!focusState.isFocused()) {
                                    FormFieldTextFieldViewKt.m10751FormFieldTextFieldView_wUVbmXQ$lambda10(mutableState9, false);
                                }
                                FormFieldTextFieldViewKt.m10755FormFieldTextFieldView_wUVbmXQ$lambda7(mutableState7, focusState.isFocused());
                            }
                        };
                        composer2.updateRememberedValue(objRememberedValue11);
                    } else {
                        formFieldPropertyViewModel2 = formFieldPropertyViewModel3;
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    Modifier modifierOnFocusChanged = FocusChangedModifierKt.onFocusChanged(modifierFocusRequester, (Function1) objRememberedValue11);
                    boolean zIsEnabled5 = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state2).isEnabled();
                    boolean zIsReadOnly5 = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state2).isReadOnly();
                    TextFieldValue textFieldValueM10752FormFieldTextFieldView_wUVbmXQ$lambda3 = FormFieldTextFieldViewKt.m10752FormFieldTextFieldView_wUVbmXQ$lambda3(r17);
                    List listListOf = CollectionsKt.listOf((Object[]) new ITextInputFilter[]{new EmojiInputFilter(), new MaxLengthInputFilter(FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state2).getMaxLength()), new InvalidCharacterInputFilter(FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state2).getInvalidCharacterSet())});
                    boolean hasRequiredFieldError5 = z13 ? false : FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state2).getHasRequiredFieldError();
                    boolean z14 = !FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state2).isMultiLine();
                    boolean z15 = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state2).getPlaceholder() != null && !FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state2).isFocused() && FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state2).getValue() == null && FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state2).isMultiLine();
                    TextStyle textStyle = new TextStyle((!FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state2).isReadOnly() || color == null) ? Color.INSTANCE.m6623getUnspecified0d7_KjU() : color.m6597unboximpl(), TextUnitKt.getSp(15), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, i11, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16744444, (DefaultConstructorMarker) null);
                    if (keyboardOptions6 == null) {
                        keyboardOptions5 = new KeyboardOptions(0, (Boolean) null, Number.class.isAssignableFrom(String.class) ? KeyboardType.INSTANCE.m9085getNumberPjHm6EE() : KeyboardType.INSTANCE.m9084getEmailPjHm6EE(), 0, (PlatformImeOptions) null, (Boolean) null, (LocaleList) null, 123, (DefaultConstructorMarker) null);
                    } else {
                        keyboardOptions5 = keyboardOptions6;
                    }
                    VisualTransformation none = visualTransformation2 == null ? VisualTransformation.INSTANCE.getNone() : visualTransformation2;
                    final FormFieldPropertyViewModel formFieldPropertyViewModel4 = formFieldPropertyViewModel2;
                    TextFieldColors textFieldColorsM4277colors0hiis_0 = TextFieldDefaults.INSTANCE.m4277colors0hiis_0(0L, 0L, (!FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state2).isReadOnly() || color == null) ? ColorKt.getLightText() : color.m6597unboximpl(), 0L, Color.INSTANCE.m6622getTransparent0d7_KjU(), Color.INSTANCE.m6622getTransparent0d7_KjU(), Color.INSTANCE.m6622getTransparent0d7_KjU(), Color.INSTANCE.m6622getTransparent0d7_KjU(), ColorKt.getPrimaryBlue(), ColorKt.getRed(), new TextSelectionColors(ColorKt.getPrimaryBlue(), ColorKt.getPrimaryBlue(), null), Color.INSTANCE.m6622getTransparent0d7_KjU(), Color.INSTANCE.m6622getTransparent0d7_KjU(), Color.INSTANCE.m6622getTransparent0d7_KjU(), Color.INSTANCE.m6622getTransparent0d7_KjU(), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composer2, 920346624, 28086, 0, 0, 3072, 2147450891, 4095);
                    ComposerKt.sourceInformationMarkerStart(composer2, 864605370, "CC(remember):FormFieldTextFieldView.kt#9igjgp");
                    boolean zChangedInstance5 = composer2.changedInstance(cCCDecimalNumberFormatter5) | composer2.changed(state2) | composer2.changed(function13) | composer2.changed(function14) | composer2.changedInstance(formFieldPropertyViewModel4) | composer2.changed(visualTransformation2);
                    Object objRememberedValue12 = composer2.rememberedValue();
                    if (zChangedInstance5 || objRememberedValue12 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue12 = (Function1) new Function1<TextFieldValue, Unit>() { // from class: com.cccis.cccone.views.workFile.common.photoDetail.WorkfilePhotoDetailViewKt$WorkfilePhotoDetailView$lambda$8$0$$inlined$FormFieldTextFieldView-wUVbmXQ$1.2
                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Unit invoke(TextFieldValue textFieldValue) {
                                invoke2(textFieldValue);
                                return Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2(TextFieldValue changedValue) {
                                String str9;
                                Intrinsics.checkNotNullParameter(changedValue, "changedValue");
                                TextFieldValue textFieldValueM9092copy3r_uNRQ$default = (FormFieldTextFieldViewKt.m10756FormFieldTextFieldView_wUVbmXQ$lambda9(mutableState9) && Intrinsics.areEqual(changedValue.getText(), FormFieldTextFieldViewKt.m10752FormFieldTextFieldView_wUVbmXQ$lambda3(mutableState8).getText()) && TextRange.m8841getCollapsedimpl(changedValue.getSelection())) ? TextFieldValue.m9092copy3r_uNRQ$default(changedValue, (AnnotatedString) null, TextRangeKt.TextRange(changedValue.getText().length()), (TextRange) null, 5, (Object) null) : changedValue;
                                FormFieldTextFieldViewKt.m10751FormFieldTextFieldView_wUVbmXQ$lambda10(mutableState9, false);
                                String text = textFieldValueM9092copy3r_uNRQ$default.getText();
                                CCCDecimalNumberFormatter cCCDecimalNumberFormatter6 = cCCDecimalNumberFormatter5;
                                String str10 = (cCCDecimalNumberFormatter6 == null || (str9 = cCCDecimalNumberFormatter6.format(text, FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state2).getDisplay())) == null) ? text : str9;
                                MutableState mutableState10 = mutableState8;
                                if (!Intrinsics.areEqual(str10, text)) {
                                    textFieldValueM9092copy3r_uNRQ$default = FormFieldTextFieldViewKt.withFormFieldText(textFieldValueM9092copy3r_uNRQ$default, str10);
                                }
                                mutableState10.setValue(textFieldValueM9092copy3r_uNRQ$default);
                                Function2 function16 = function13;
                                String str11 = null;
                                if (function16 == null) {
                                    Function1 function17 = function14;
                                    if (function17 != null) {
                                        if (Number.class.isAssignableFrom(String.class)) {
                                            String strReplace$default = StringsKt.replace$default(str10, ",", "", false, 4, (Object) null);
                                            KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(String.class);
                                            if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Integer.TYPE))) {
                                                str11 = (String) StringsKt.toIntOrNull(strReplace$default);
                                            } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Long.TYPE))) {
                                                str11 = (String) StringsKt.toLongOrNull(strReplace$default);
                                            } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Float.TYPE))) {
                                                str11 = (String) StringsKt.toFloatOrNull(strReplace$default);
                                            } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Double.TYPE))) {
                                                str11 = (String) StringsKt.toDoubleOrNull(strReplace$default);
                                            } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Short.TYPE))) {
                                                str11 = (String) StringsKt.toShortOrNull(strReplace$default);
                                            } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Byte.TYPE))) {
                                                str11 = (String) StringsKt.toByteOrNull(strReplace$default);
                                            }
                                        } else {
                                            if (String.class != String.class) {
                                            }
                                            function17.invoke(str10);
                                        }
                                        str10 = str11;
                                        function17.invoke(str10);
                                    }
                                } else {
                                    if (Number.class.isAssignableFrom(String.class)) {
                                        String strReplace$default2 = StringsKt.replace$default(str10, ",", "", false, 4, (Object) null);
                                        KClass orCreateKotlinClass2 = Reflection.getOrCreateKotlinClass(String.class);
                                        if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Integer.TYPE))) {
                                            str11 = (String) StringsKt.toIntOrNull(strReplace$default2);
                                        } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Long.TYPE))) {
                                            str11 = (String) StringsKt.toLongOrNull(strReplace$default2);
                                        } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Float.TYPE))) {
                                            str11 = (String) StringsKt.toFloatOrNull(strReplace$default2);
                                        } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Double.TYPE))) {
                                            str11 = (String) StringsKt.toDoubleOrNull(strReplace$default2);
                                        } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Short.TYPE))) {
                                            str11 = (String) StringsKt.toShortOrNull(strReplace$default2);
                                        } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Byte.TYPE))) {
                                            str11 = (String) StringsKt.toByteOrNull(strReplace$default2);
                                        }
                                    } else if (String.class == String.class) {
                                        str11 = str10;
                                    }
                                    function16.invoke(str11, str10);
                                }
                                String strFormFieldText2 = FormFieldTextFieldViewKt.formFieldText((FormFieldProperty) formFieldPropertyViewModel4.getModel().getValue(), visualTransformation2);
                                if (Intrinsics.areEqual(strFormFieldText2, FormFieldTextFieldViewKt.m10752FormFieldTextFieldView_wUVbmXQ$lambda3(mutableState8).getText())) {
                                    return;
                                }
                                MutableState mutableState11 = mutableState8;
                                mutableState11.setValue(FormFieldTextFieldViewKt.withFormFieldText(FormFieldTextFieldViewKt.m10752FormFieldTextFieldView_wUVbmXQ$lambda3(mutableState11), strFormFieldText2));
                            }
                        };
                        composer2.updateRememberedValue(objRememberedValue12);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    CCCTextFieldKt.CCCTextField(textFieldValueM10752FormFieldTextFieldView_wUVbmXQ$lambda3, (Function1) objRememberedValue12, modifierOnFocusChanged, zIsEnabled5, zIsReadOnly5, false, textStyle, null, null, null, function15, null, null, null, hasRequiredFieldError5, none, keyboardOptions5, null, z14, 0, 0, true, z15, listListOf, null, null, null, textFieldColorsM4277colors0hiis_0, composer2, 0, 0, 48, 119159712);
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
            }, composerStartRestartGroup, 54), null, null, composerStartRestartGroup, 221190, 1797120, 393216);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composerStartRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            Modifier modifierM2047paddingqDBjuR3 = PaddingKt.m2047paddingqDBjuR0(BackgroundKt.m1455backgroundbw27NRU$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, str3), ColorKt.getPrimaryBg(), null, 2, null), Dp.m9424constructorimpl(24.0f), Dp.m9424constructorimpl(19.0f), Dp.m9424constructorimpl(24.0f), Dp.m9424constructorimpl(10.0f));
            Arrangement.HorizontalOrVertical horizontalOrVerticalM1914spacedBy0680j_11 = Arrangement.INSTANCE.m1914spacedBy0680j_4(Dp.m9424constructorimpl(16.0f));
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy8 = ColumnKt.columnMeasurePolicy(horizontalOrVerticalM1914spacedBy0680j_11, Alignment.INSTANCE.getStart(), composerStartRestartGroup, 6);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode12 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap12 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier12 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM2047paddingqDBjuR3);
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
            Composer composerM5689constructorimpl12 = Updater.m5689constructorimpl(composerStartRestartGroup);
            Updater.m5697setimpl(composerM5689constructorimpl12, measurePolicyColumnMeasurePolicy8, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5697setimpl(composerM5689constructorimpl12, currentCompositionLocalMap12, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m5693initimpl(composerM5689constructorimpl12, Integer.valueOf(iHashCode12), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m5695reconcileimpl(composerM5689constructorimpl12, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m5697setimpl(composerM5689constructorimpl12, modifierMaterializeModifier12, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance8 = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -675848320, "C84@3549L48,92@3914L38,86@3611L355,104@4344L80:WorkfilePhotoDetailView.kt#ak5mm4");
            WorkfileVehiclePhotoDetailViewFactoryKt.WorkfileVehiclePhotoDetailViewFactory(viewModel, composerStartRestartGroup, i9 & 14);
            Modifier modifierBringIntoViewRequester4 = BringIntoViewRequesterKt.bringIntoViewRequester(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, str3), bringIntoViewRequester);
            FormFieldPropertyViewModel<String> notes4 = viewModel.getNotes();
            long jM6624getWhite0d7_KjU4 = Color.INSTANCE.m6624getWhite0d7_KjU();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1917871934, "CC(remember):WorkfilePhotoDetailView.kt#9igjgp");
            zChangedInstance2 = composerStartRestartGroup.changedInstance(viewModel);
            objRememberedValue9 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance2) {
                objRememberedValue9 = new Function1() { // from class: com.cccis.cccone.views.workFile.common.photoDetail.WorkfilePhotoDetailViewKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return WorkfilePhotoDetailViewKt.WorkfilePhotoDetailView$lambda$8$1$0$0(viewModel, (String) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue9);
            } else {
                objRememberedValue9 = new Function1() { // from class: com.cccis.cccone.views.workFile.common.photoDetail.WorkfilePhotoDetailViewKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return WorkfilePhotoDetailViewKt.WorkfilePhotoDetailView$lambda$8$1$0$0(viewModel, (String) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue9);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            photoDetailViewModel = viewModel;
            FormFieldNotesTextFieldViewKt.m10735FormFieldNotesTextFieldViewESYzSA(notes4, modifierBringIntoViewRequester4, 0.0f, 0, 0L, null, null, jM6624getWhite0d7_KjU4, (Function1) objRememberedValue9, composerStartRestartGroup, 12582912, 124);
            composerStartRestartGroup = composerStartRestartGroup;
            if (WorkfilePhotoDetailView$lambda$3(stateCollectAsState2).isVisible()) {
                composerStartRestartGroup.startReplaceGroup(-675406292);
                ComposerKt.sourceInformation(composerStartRestartGroup, "100@4260L38,96@4030L286");
                Modifier modifierFillMaxWidth$default8 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, str3);
                DropDownFormFieldPropertyViewModel<RepairPhase> repairPhase4 = photoDetailViewModel.getRepairPhase();
                Color colorM6577boximpl16 = Color.m6577boximpl(Color.INSTANCE.m6624getWhite0d7_KjU());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1917883006, "CC(remember):WorkfilePhotoDetailView.kt#9igjgp");
                zChangedInstance3 = composerStartRestartGroup.changedInstance(photoDetailViewModel);
                objRememberedValue10 = composerStartRestartGroup.rememberedValue();
                if (zChangedInstance3) {
                    objRememberedValue10 = new Function1() { // from class: com.cccis.cccone.views.workFile.common.photoDetail.WorkfilePhotoDetailViewKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return WorkfilePhotoDetailViewKt.WorkfilePhotoDetailView$lambda$8$1$1$0(photoDetailViewModel, (PickerItem) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue10);
                } else {
                    objRememberedValue10 = new Function1() { // from class: com.cccis.cccone.views.workFile.common.photoDetail.WorkfilePhotoDetailViewKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return WorkfilePhotoDetailViewKt.WorkfilePhotoDetailView$lambda$8$1$1$0(photoDetailViewModel, (PickerItem) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue10);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                FormFieldDropDownViewKt.m10733FormFieldDropDownViewyqfXm3s(modifierFillMaxWidth$default8, repairPhase4, colorM6577boximpl16, null, null, false, false, 0, 0.0f, (Function1) objRememberedValue10, composerStartRestartGroup, 390, TypedValues.PositionType.TYPE_PERCENT_HEIGHT);
                composerStartRestartGroup.endReplaceGroup();
            } else {
                composerStartRestartGroup.startReplaceGroup(-675100694);
                composerStartRestartGroup.endReplaceGroup();
            }
            PhotoInformationViewKt.PhotoInformationView(WorkfilePhotoDetailView$lambda$0(stateCollectAsState6), PaddingKt.m2048paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, 0.0f, 0.0f, Dp.m9424constructorimpl(10.0f), 7, null), composerStartRestartGroup, 48, 0);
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
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            modifier2 = modifier6;
        } else {
            photoDetailViewModel = viewModel;
            composerStartRestartGroup.skipToGroupEnd();
        }
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.workFile.common.photoDetail.WorkfilePhotoDetailViewKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return WorkfilePhotoDetailViewKt.WorkfilePhotoDetailView$lambda$9(photoDetailViewModel, modifier2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit WorkfilePhotoDetailView$lambda$8$0$0$0(PhotoDetailViewModel photoDetailViewModel, String str) {
        photoDetailViewModel.onNameChanged(str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit WorkfilePhotoDetailView$lambda$8$1$0$0(PhotoDetailViewModel photoDetailViewModel, String str) {
        if (str == null) {
            str = "";
        }
        photoDetailViewModel.onNotesChanged(str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit WorkfilePhotoDetailView$lambda$8$1$1$0(PhotoDetailViewModel photoDetailViewModel, PickerItem it) {
        Intrinsics.checkNotNullParameter(it, "it");
        photoDetailViewModel.onRepairPhaseChanged(it);
        return Unit.INSTANCE;
    }

    private static final PhotoDetailModel WorkfilePhotoDetailView$lambda$0(State<PhotoDetailModel> state) {
        return state.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final FormFieldProperty<String> WorkfilePhotoDetailView$lambda$1(State<FormFieldProperty<String>> state) {
        return state.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final FormFieldProperty<String> WorkfilePhotoDetailView$lambda$2(State<FormFieldProperty<String>> state) {
        return state.getValue();
    }

    private static final DropDownFieldProperty<RepairPhase> WorkfilePhotoDetailView$lambda$3(State<DropDownFieldProperty<RepairPhase>> state) {
        return state.getValue();
    }
}
