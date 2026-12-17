package com.cccis.cccone.views.myAccount.view.edit;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.text.KeyboardOptions;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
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
import androidx.compose.ui.graphics.painter.Painter;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.res.PainterResources_androidKt;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.input.KeyboardType;
import androidx.compose.ui.text.input.PlatformImeOptions;
import androidx.compose.ui.text.intl.LocaleList;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import com.cccis.cccone.R;
import com.cccis.cccone.app.ui.compose.component.CCCMaterialTextFieldKt;
import com.cccis.cccone.app.ui.compose.component.TextFieldProperty;
import com.cccis.cccone.app.ui.compose.theme.ColorKt;
import com.cccis.cccone.app.ui.inputFilter.ITextInputFilter;
import com.cccis.cccone.app.ui.inputFilter.TextInputFilters;
import com.cccis.cccone.views.myAccount.viewmodel.MyAccountEditViewModel;
import io.ktor.http.LinkHeader;
import java.util.Date;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: EditPersonalInfoView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000*\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\u001a\u001d\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0007¢\u0006\u0002\u0010\u0006\u001a\u0015\u0010\u0007\u001a\u00020\u00012\u0006\u0010\b\u001a\u00020\tH\u0007¢\u0006\u0002\u0010\n¨\u0006\u000b²\u0006\u0010\u0010\f\u001a\b\u0012\u0004\u0012\u00020\t0\rX\u008a\u0084\u0002²\u0006\u0010\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\t0\rX\u008a\u0084\u0002²\u0006\u0010\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\t0\rX\u008a\u0084\u0002²\u0006\u0010\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\t0\rX\u008a\u0084\u0002²\u0006\u0010\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00120\rX\u008a\u0084\u0002"}, d2 = {"PersonalInformationForm", "", "vm", "Lcom/cccis/cccone/views/myAccount/viewmodel/MyAccountEditViewModel;", "delegate", "Lcom/cccis/cccone/views/myAccount/view/edit/EditMyAccountDelegate;", "(Lcom/cccis/cccone/views/myAccount/viewmodel/MyAccountEditViewModel;Lcom/cccis/cccone/views/myAccount/view/edit/EditMyAccountDelegate;Landroidx/compose/runtime/Composer;I)V", "SectionHeader", LinkHeader.Parameters.Title, "", "(Ljava/lang/String;Landroidx/compose/runtime/Composer;I)V", "androidApp", "firstName", "Lcom/cccis/cccone/app/ui/compose/component/TextFieldProperty;", "middle", "lastName", "displayName", "dob", "Ljava/util/Date;"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class EditPersonalInfoViewKt {
    static final Unit PersonalInformationForm$lambda$6(MyAccountEditViewModel myAccountEditViewModel, EditMyAccountDelegate editMyAccountDelegate, int i, Composer composer, int i2) {
        PersonalInformationForm(myAccountEditViewModel, editMyAccountDelegate, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit SectionHeader$lambda$0(String str, int i, Composer composer, int i2) {
        SectionHeader(str, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void PersonalInformationForm(final MyAccountEditViewModel vm, final EditMyAccountDelegate editMyAccountDelegate, Composer composer, final int i) {
        int i2;
        final EditMyAccountDelegate delegate = editMyAccountDelegate;
        Intrinsics.checkNotNullParameter(vm, "vm");
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        Composer composerStartRestartGroup = composer.startRestartGroup(-1310542787);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(PersonalInformationForm)N(vm,delegate)36@1603L16,37@1652L16,38@1705L16,39@1764L16,40@1815L16,43@1925L5415:EditPersonalInfoView.kt#ro58a1");
        if ((i & 6) == 0) {
            i2 = i | (composerStartRestartGroup.changedInstance(vm) ? 4 : 2);
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= (i & 64) == 0 ? composerStartRestartGroup.changed(delegate) : composerStartRestartGroup.changedInstance(delegate) ? 32 : 16;
        }
        if (!composerStartRestartGroup.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1310542787, i2, -1, "com.cccis.cccone.views.myAccount.view.edit.PersonalInformationForm (EditPersonalInfoView.kt:35)");
            }
            State stateCollectAsState = SnapshotStateKt.collectAsState(vm.getFirstNameFlow(), null, composerStartRestartGroup, 0, 1);
            State stateCollectAsState2 = SnapshotStateKt.collectAsState(vm.getMiddleFlow(), null, composerStartRestartGroup, 0, 1);
            State stateCollectAsState3 = SnapshotStateKt.collectAsState(vm.getLastNameFlow(), null, composerStartRestartGroup, 0, 1);
            State stateCollectAsState4 = SnapshotStateKt.collectAsState(vm.getDisplayNameFlow(), null, composerStartRestartGroup, 0, 1);
            State stateCollectAsState5 = SnapshotStateKt.collectAsState(vm.getDateOfBirthFlow(), null, composerStartRestartGroup, 0, 1);
            String strConvertToLocalDateString = PersonalInformationForm$lambda$4(stateCollectAsState5).getIsInitState() ? "" : vm.convertToLocalDateString(PersonalInformationForm$lambda$4(stateCollectAsState5).getValue());
            Modifier modifierM2046paddingVpY3zN4$default = PaddingKt.m2046paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(BackgroundKt.m1455backgroundbw27NRU$default(Modifier.INSTANCE, Color.INSTANCE.m6624getWhite0d7_KjU(), null, 2, null), 0.0f, 1, null), Dp.m9424constructorimpl(25.0f), 0.0f, 2, null);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM2046paddingVpY3zN4$default);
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
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1367561229, "C49@2083L45,51@2138L1509,84@3657L41,90@3921L288,86@3708L812,106@4530L41,112@4800L303,126@5445L646,108@4581L1520,145@6111L41,159@6649L47,150@6279L2,147@6162L1121,177@7293L41:EditPersonalInfoView.kt#ro58a1");
            SectionHeader("Personal Information", composerStartRestartGroup, 6);
            Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), Alignment.INSTANCE.getTop(), composerStartRestartGroup, 0);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierFillMaxWidth$default);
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
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1418719801, "C56@2423L321,52@2192L891,71@3096L40,75@3282L34,72@3149L488:EditPersonalInfoView.kt#ro58a1");
            String value = PersonalInformationForm$lambda$0(stateCollectAsState).getValue();
            KeyboardOptions keyboardOptionsM2431copyINvB4aQ$default = KeyboardOptions.m2431copyINvB4aQ$default(KeyboardOptions.INSTANCE.getDefault(), 0, (Boolean) null, KeyboardType.INSTANCE.m9084getEmailPjHm6EE(), 0, (PlatformImeOptions) null, (Boolean) null, (LocaleList) null, 123, (Object) null);
            List<ITextInputFilter> list = TextInputFilters.INSTANCE.getDefault();
            int maxLength = vm.getFirstName().getMaxLength();
            boolean isRequired = vm.getFirstName().getIsRequired();
            boolean isInvalid = vm.getFirstName().getIsInvalid();
            String invalidErrorText = vm.getFirstName().getInvalidErrorText();
            Modifier modifierWeight$default = RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1154137544, "CC(remember):EditPersonalInfoView.kt#9igjgp");
            boolean zChangedInstance = composerStartRestartGroup.changedInstance(vm);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function1() { // from class: com.cccis.cccone.views.myAccount.view.edit.EditPersonalInfoViewKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return EditPersonalInfoViewKt.PersonalInformationForm$lambda$5$0$0$0(vm, (String) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            int i3 = i2;
            boolean z = false;
            CCCMaterialTextFieldKt.CCCMaterialTextField(modifierWeight$default, "First Name", value, (Function1) objRememberedValue, invalidErrorText, maxLength, isRequired, false, false, isInvalid, list, null, null, keyboardOptionsM2431copyINvB4aQ$default, null, null, null, composerStartRestartGroup, 48, 0, 121216);
            SpacerKt.Spacer(SizeKt.m2095width3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(15.0f)), composerStartRestartGroup, 6);
            String value2 = PersonalInformationForm$lambda$1(stateCollectAsState2).getValue();
            KeyboardOptions keyboardOptionsM2431copyINvB4aQ$default2 = KeyboardOptions.m2431copyINvB4aQ$default(KeyboardOptions.INSTANCE.getDefault(), 0, (Boolean) null, KeyboardType.INSTANCE.m9084getEmailPjHm6EE(), 0, (PlatformImeOptions) null, (Boolean) null, (LocaleList) null, 123, (Object) null);
            List<ITextInputFilter> list2 = TextInputFilters.INSTANCE.getDefault();
            int maxLength2 = vm.getMiddle().getMaxLength();
            boolean isRequired2 = vm.getMiddle().getIsRequired();
            Modifier modifierM2095width3ABfNKs = SizeKt.m2095width3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(110.0f));
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1154110343, "CC(remember):EditPersonalInfoView.kt#9igjgp");
            boolean zChangedInstance2 = composerStartRestartGroup.changedInstance(vm);
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function1() { // from class: com.cccis.cccone.views.myAccount.view.edit.EditPersonalInfoViewKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return EditPersonalInfoViewKt.PersonalInformationForm$lambda$5$0$1$0(vm, (String) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            CCCMaterialTextFieldKt.CCCMaterialTextField(modifierM2095width3ABfNKs, "Middle Initial", value2, (Function1) objRememberedValue2, null, maxLength2, isRequired2, false, false, false, list2, null, null, keyboardOptionsM2431copyINvB4aQ$default2, null, null, null, composerStartRestartGroup, 54, 0, 121744);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composerStartRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            SpacerKt.Spacer(SizeKt.m2076height3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(15.0f)), composerStartRestartGroup, 6);
            String value3 = PersonalInformationForm$lambda$2(stateCollectAsState3).getValue();
            KeyboardOptions keyboardOptionsM2431copyINvB4aQ$default3 = KeyboardOptions.m2431copyINvB4aQ$default(KeyboardOptions.INSTANCE.getDefault(), 0, (Boolean) null, KeyboardType.INSTANCE.m9084getEmailPjHm6EE(), 0, (PlatformImeOptions) null, (Boolean) null, (LocaleList) null, 123, (Object) null);
            List<ITextInputFilter> list3 = TextInputFilters.INSTANCE.getDefault();
            int maxLength3 = vm.getLastName().getMaxLength();
            boolean isRequired3 = vm.getLastName().getIsRequired();
            boolean isInvalid2 = vm.getLastName().getIsInvalid();
            String invalidErrorText2 = vm.getLastName().getInvalidErrorText();
            Modifier modifierFillMaxWidth$default2 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -232925933, "CC(remember):EditPersonalInfoView.kt#9igjgp");
            boolean zChangedInstance3 = composerStartRestartGroup.changedInstance(vm);
            Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance3 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue3 = new Function1() { // from class: com.cccis.cccone.views.myAccount.view.edit.EditPersonalInfoViewKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return EditPersonalInfoViewKt.PersonalInformationForm$lambda$5$1$0(vm, (String) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            CCCMaterialTextFieldKt.CCCMaterialTextField(modifierFillMaxWidth$default2, "Last Name", value3, (Function1) objRememberedValue3, invalidErrorText2, maxLength3, isRequired3, false, false, isInvalid2, list3, null, null, keyboardOptionsM2431copyINvB4aQ$default3, null, null, null, composerStartRestartGroup, 54, 0, 121216);
            SpacerKt.Spacer(SizeKt.m2076height3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(15.0f)), composerStartRestartGroup, 6);
            String value4 = PersonalInformationForm$lambda$3(stateCollectAsState4).getValue();
            KeyboardOptions keyboardOptionsM2431copyINvB4aQ$default4 = KeyboardOptions.m2431copyINvB4aQ$default(KeyboardOptions.INSTANCE.getDefault(), 0, (Boolean) null, KeyboardType.INSTANCE.m9084getEmailPjHm6EE(), 0, (PlatformImeOptions) null, (Boolean) null, (LocaleList) null, 123, (Object) null);
            List<ITextInputFilter> list4 = TextInputFilters.INSTANCE.getDefault();
            int maxLength4 = vm.getDisplayName().getMaxLength();
            boolean isRequired4 = vm.getDisplayName().getIsRequired();
            boolean isInvalid3 = vm.getDisplayName().getIsInvalid();
            String invalidErrorText3 = vm.getDisplayName().getInvalidErrorText();
            Modifier modifierFillMaxWidth$default3 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -232897790, "CC(remember):EditPersonalInfoView.kt#9igjgp");
            boolean zChangedInstance4 = composerStartRestartGroup.changedInstance(vm);
            Object objRememberedValue4 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance4 || objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue4 = new Function1() { // from class: com.cccis.cccone.views.myAccount.view.edit.EditPersonalInfoViewKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return EditPersonalInfoViewKt.PersonalInformationForm$lambda$5$2$0(vm, (String) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            delegate = editMyAccountDelegate;
            CCCMaterialTextFieldKt.CCCMaterialTextField(modifierFillMaxWidth$default3, "Display Name", value4, (Function1) objRememberedValue4, invalidErrorText3, maxLength4, isRequired4, false, false, isInvalid3, list4, null, ComposableLambdaKt.rememberComposableLambda(1675699251, true, new Function2() { // from class: com.cccis.cccone.views.myAccount.view.edit.EditPersonalInfoViewKt$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return EditPersonalInfoViewKt.PersonalInformationForm$lambda$5$3(editMyAccountDelegate, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composerStartRestartGroup, 54), keyboardOptionsM2431copyINvB4aQ$default4, null, null, null, composerStartRestartGroup, 54, 384, 117120);
            SpacerKt.Spacer(SizeKt.m2076height3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(15.0f)), composerStartRestartGroup, 6);
            int maxLength5 = vm.getDateOfBirth().getMaxLength();
            boolean isRequired5 = vm.getDateOfBirth().getIsRequired();
            boolean isInvalid4 = vm.getDateOfBirth().getIsInvalid();
            String invalidErrorText4 = vm.getDateOfBirth().getInvalidErrorText();
            Modifier modifierFillMaxWidth$default4 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -232838878, "CC(remember):EditPersonalInfoView.kt#9igjgp");
            if ((i3 & 112) == 32 || ((i3 & 64) != 0 && composerStartRestartGroup.changedInstance(delegate))) {
                z = true;
            }
            boolean zChangedInstance5 = z | composerStartRestartGroup.changedInstance(vm);
            Object objRememberedValue5 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance5 || objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue5 = new Function0() { // from class: com.cccis.cccone.views.myAccount.view.edit.EditPersonalInfoViewKt$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return EditPersonalInfoViewKt.PersonalInformationForm$lambda$5$4$0(delegate, vm);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            Modifier modifierM1490clickableoSLSa3U$default = ClickableKt.m1490clickableoSLSa3U$default(modifierFillMaxWidth$default4, false, null, null, null, (Function0) objRememberedValue5, 15, null);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -232850763, "CC(remember):EditPersonalInfoView.kt#9igjgp");
            Object objRememberedValue6 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue6 = new Function1() { // from class: com.cccis.cccone.views.myAccount.view.edit.EditPersonalInfoViewKt$$ExternalSyntheticLambda6
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return EditPersonalInfoViewKt.PersonalInformationForm$lambda$5$5$0((String) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            CCCMaterialTextFieldKt.CCCMaterialTextField(modifierM1490clickableoSLSa3U$default, "Date of Birth", strConvertToLocalDateString, (Function1) objRememberedValue6, invalidErrorText4, maxLength5, isRequired5, false, true, isInvalid4, null, null, ComposableSingletons$EditPersonalInfoViewKt.INSTANCE.getLambda$1315239540$androidApp(), null, null, null, null, composerStartRestartGroup, 113249328, 384, 125952);
            composerStartRestartGroup = composerStartRestartGroup;
            SpacerKt.Spacer(SizeKt.m2076height3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(20.0f)), composerStartRestartGroup, 6);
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.myAccount.view.edit.EditPersonalInfoViewKt$$ExternalSyntheticLambda7
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return EditPersonalInfoViewKt.PersonalInformationForm$lambda$6(vm, delegate, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PersonalInformationForm$lambda$5$0$0$0(MyAccountEditViewModel myAccountEditViewModel, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        myAccountEditViewModel.getFirstName().setValue(it);
        myAccountEditViewModel.setFirstName(TextFieldProperty.copy$default(myAccountEditViewModel.getFirstName(), it, myAccountEditViewModel.getFirstName().getIsInvalid() ? Boolean.valueOf(!myAccountEditViewModel.getFirstName().validate()) : null, null, null, 12, null));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PersonalInformationForm$lambda$5$0$1$0(MyAccountEditViewModel myAccountEditViewModel, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        myAccountEditViewModel.setMiddle(TextFieldProperty.copy$default(myAccountEditViewModel.getMiddle(), it, null, null, null, 14, null));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PersonalInformationForm$lambda$5$1$0(MyAccountEditViewModel myAccountEditViewModel, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        myAccountEditViewModel.getLastName().setValue(it);
        myAccountEditViewModel.setLastName(TextFieldProperty.copy$default(myAccountEditViewModel.getLastName(), it, myAccountEditViewModel.getLastName().getIsInvalid() ? Boolean.valueOf(!myAccountEditViewModel.getLastName().validate()) : null, null, null, 12, null));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PersonalInformationForm$lambda$5$2$0(MyAccountEditViewModel myAccountEditViewModel, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        myAccountEditViewModel.getDisplayName().setValue(it);
        myAccountEditViewModel.setDisplayName(TextFieldProperty.copy$default(myAccountEditViewModel.getDisplayName(), it, myAccountEditViewModel.getDisplayName().getIsInvalid() ? Boolean.valueOf(!myAccountEditViewModel.getDisplayName().validate()) : null, null, null, 12, null));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PersonalInformationForm$lambda$5$3(final EditMyAccountDelegate editMyAccountDelegate, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C127@5463L614:EditPersonalInfoView.kt#ro58a1");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1675699251, i, -1, "com.cccis.cccone.views.myAccount.view.edit.PersonalInformationForm.<anonymous>.<anonymous> (EditPersonalInfoView.kt:127)");
            }
            Modifier modifierM2048paddingqDBjuR0$default = PaddingKt.m2048paddingqDBjuR0$default(SizeKt.m2076height3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(55.0f)), 0.0f, 0.0f, 0.0f, Dp.m9424constructorimpl(6.0f), 7, null);
            Alignment bottomCenter = Alignment.INSTANCE.getBottomCenter();
            ComposerKt.sourceInformationMarkerStart(composer, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(bottomCenter, false);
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
            Updater.m5697setimpl(composerM5689constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5697setimpl(composerM5689constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m5693initimpl(composerM5689constructorimpl, Integer.valueOf(iHashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m5695reconcileimpl(composerM5689constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m5697setimpl(composerM5689constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, -56113939, "C136@5828L37,137@5901L43,133@5698L361:EditPersonalInfoView.kt#ro58a1");
            Modifier modifierM2090size3ABfNKs = SizeKt.m2090size3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(20.0f));
            ComposerKt.sourceInformationMarkerStart(composer, 1245119698, "CC(remember):EditPersonalInfoView.kt#9igjgp");
            boolean zChangedInstance = composer.changedInstance(editMyAccountDelegate);
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.cccis.cccone.views.myAccount.view.edit.EditPersonalInfoViewKt$$ExternalSyntheticLambda9
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return EditPersonalInfoViewKt.PersonalInformationForm$lambda$5$3$0$0$0(editMyAccountDelegate);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            IconKt.m3744Iconww6aTOc(PainterResources_androidKt.painterResource(R.drawable.ic_account_info, composer, 0), "Info", ClickableKt.m1490clickableoSLSa3U$default(modifierM2090size3ABfNKs, false, null, null, null, (Function0) objRememberedValue, 15, null), ColorKt.getMidGrey(), composer, Painter.$stable | 3120, 0);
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
    public static final Unit PersonalInformationForm$lambda$5$3$0$0$0(EditMyAccountDelegate editMyAccountDelegate) {
        editMyAccountDelegate.onDisplayNameInfoClick();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PersonalInformationForm$lambda$5$5$0(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PersonalInformationForm$lambda$5$4$0(EditMyAccountDelegate editMyAccountDelegate, MyAccountEditViewModel myAccountEditViewModel) {
        editMyAccountDelegate.onDateOfBirthClick(myAccountEditViewModel.getDateOfBirth());
        return Unit.INSTANCE;
    }

    public static final void SectionHeader(final String title, Composer composer, final int i) {
        int i2;
        Composer composer2;
        Intrinsics.checkNotNullParameter(title, "title");
        Composer composerStartRestartGroup = composer.startRestartGroup(540553623);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(SectionHeader)N(title)183@7395L151:EditPersonalInfoView.kt#ro58a1");
        if ((i & 6) == 0) {
            i2 = i | (composerStartRestartGroup.changed(title) ? 4 : 2);
        } else {
            i2 = i;
        }
        if (!composerStartRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            composer2 = composerStartRestartGroup;
            composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(540553623, i2, -1, "com.cccis.cccone.views.myAccount.view.edit.SectionHeader (EditPersonalInfoView.kt:182)");
            }
            composer2 = composerStartRestartGroup;
            TextKt.m4297TextNvy7gAk(title, PaddingKt.m2046paddingVpY3zN4$default(Modifier.INSTANCE, 0.0f, Dp.m9424constructorimpl(10.0f), 1, null), 0L, null, TextUnitKt.getSp(16), null, FontWeight.INSTANCE.getBold(), null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer2, (i2 & 14) | 1597488, 0, 262060);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.myAccount.view.edit.EditPersonalInfoViewKt$$ExternalSyntheticLambda8
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return EditPersonalInfoViewKt.SectionHeader$lambda$0(title, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final TextFieldProperty<String> PersonalInformationForm$lambda$0(State<TextFieldProperty<String>> state) {
        return state.getValue();
    }

    private static final TextFieldProperty<String> PersonalInformationForm$lambda$1(State<TextFieldProperty<String>> state) {
        return state.getValue();
    }

    private static final TextFieldProperty<String> PersonalInformationForm$lambda$2(State<TextFieldProperty<String>> state) {
        return state.getValue();
    }

    private static final TextFieldProperty<String> PersonalInformationForm$lambda$3(State<TextFieldProperty<String>> state) {
        return state.getValue();
    }

    private static final TextFieldProperty<Date> PersonalInformationForm$lambda$4(State<TextFieldProperty<Date>> state) {
        return state.getValue();
    }
}
