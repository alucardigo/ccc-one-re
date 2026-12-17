package com.cccis.cccone.views.myAccount.view.edit;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.text.KeyboardOptions;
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
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.text.input.KeyboardType;
import androidx.compose.ui.text.input.PlatformImeOptions;
import androidx.compose.ui.text.intl.LocaleList;
import androidx.compose.ui.unit.Dp;
import com.cccis.cccone.R;
import com.cccis.cccone.app.ui.compose.component.CCCMaterialDropDownViewKt;
import com.cccis.cccone.app.ui.compose.component.CCCMaterialTextFieldKt;
import com.cccis.cccone.app.ui.compose.component.PhoneNumberVisualTransformation;
import com.cccis.cccone.app.ui.compose.component.TextFieldProperty;
import com.cccis.cccone.app.ui.inputFilter.ITextInputFilter;
import com.cccis.cccone.app.ui.inputFilter.TextInputFilters;
import com.cccis.cccone.p002domainobjects.worker.Worker;
import com.cccis.cccone.views.myAccount.viewmodel.MyAccountEditViewModel;
import java.io.IOException;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: EditEmergencyContactView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\"\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\u001a\u001d\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0007¢\u0006\u0002\u0010\u0006¨\u0006\u0007²\u0006\u0010\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tX\u008a\u0084\u0002²\u0006\u0010\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\tX\u008a\u0084\u0002²\u0006\u0010\u0010\f\u001a\b\u0012\u0004\u0012\u00020\n0\tX\u008a\u0084\u0002²\u0006\u0010\u0010\r\u001a\b\u0012\u0004\u0012\u00020\n0\tX\u008a\u0084\u0002²\u0006\u0010\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\n0\tX\u008a\u0084\u0002²\u0006\u0010\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\n0\tX\u008a\u0084\u0002"}, d2 = {"EmergencyContactForm", "", "vm", "Lcom/cccis/cccone/views/myAccount/viewmodel/MyAccountEditViewModel;", "delegate", "Lcom/cccis/cccone/views/myAccount/view/edit/EditMyAccountDelegate;", "(Lcom/cccis/cccone/views/myAccount/viewmodel/MyAccountEditViewModel;Lcom/cccis/cccone/views/myAccount/view/edit/EditMyAccountDelegate;Landroidx/compose/runtime/Composer;I)V", "androidApp", "name", "Lcom/cccis/cccone/app/ui/compose/component/TextFieldProperty;", "", "relationshipType", "priPhoneNumber", "priPhoneType", "secPhoneNumber", "secPhoneType"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class EditEmergencyContactViewKt {
    static final Unit EmergencyContactForm$lambda$7(MyAccountEditViewModel myAccountEditViewModel, EditMyAccountDelegate editMyAccountDelegate, int i, Composer composer, int i2) {
        EmergencyContactForm(myAccountEditViewModel, editMyAccountDelegate, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void EmergencyContactForm(final MyAccountEditViewModel vm, final EditMyAccountDelegate delegate, Composer composer, final int i) {
        int i2;
        final MyAccountEditViewModel myAccountEditViewModel;
        Intrinsics.checkNotNullParameter(vm, "vm");
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        Composer composerStartRestartGroup = composer.startRestartGroup(1181756859);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(EmergencyContactForm)N(vm,delegate)31@1339L16,32@1429L16,33@1525L16,34@1617L16,35@1715L16,36@1809L16,38@1831L6813:EditEmergencyContactView.kt#ro58a1");
        if ((i & 6) == 0) {
            i2 = i | (composerStartRestartGroup.changedInstance(vm) ? 4 : 2);
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= (i & 64) == 0 ? composerStartRestartGroup.changed(delegate) : composerStartRestartGroup.changedInstance(delegate) ? 32 : 16;
        }
        if (!composerStartRestartGroup.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            myAccountEditViewModel = vm;
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1181756859, i2, -1, "com.cccis.cccone.views.myAccount.view.edit.EmergencyContactForm (EditEmergencyContactView.kt:30)");
            }
            final State stateCollectAsState = SnapshotStateKt.collectAsState(vm.getEmergencyContactInfo().getNameFlow(), null, composerStartRestartGroup, 0, 1);
            final State stateCollectAsState2 = SnapshotStateKt.collectAsState(vm.getEmergencyContactInfo().getRelationshipTypeFlow(), null, composerStartRestartGroup, 0, 1);
            final State stateCollectAsState3 = SnapshotStateKt.collectAsState(vm.getEmergencyContactInfo().getPrimaryPhone().getPhoneNumberFlow(), null, composerStartRestartGroup, 0, 1);
            final State stateCollectAsState4 = SnapshotStateKt.collectAsState(vm.getEmergencyContactInfo().getPrimaryPhone().getPhoneTypeFlow(), null, composerStartRestartGroup, 0, 1);
            final State stateCollectAsState5 = SnapshotStateKt.collectAsState(vm.getEmergencyContactInfo().getAlternatePhone().getPhoneNumberFlow(), null, composerStartRestartGroup, 0, 1);
            final State stateCollectAsState6 = SnapshotStateKt.collectAsState(vm.getEmergencyContactInfo().getAlternatePhone().getPhoneTypeFlow(), null, composerStartRestartGroup, 0, 1);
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
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -97636667, "C44@1989L42,49@2150L367,46@2041L854,67@2905L41,72@3088L2,77@3332L271,69@2956L657,87@3623L41,89@3674L2421,140@6105L41,142@6156L2431,193@8597L41:EditEmergencyContactView.kt#ro58a1");
            EditPersonalInfoViewKt.SectionHeader("Emergency Contact", composerStartRestartGroup, 6);
            String value = EmergencyContactForm$lambda$0(stateCollectAsState).getValue();
            KeyboardOptions keyboardOptionsM2431copyINvB4aQ$default = KeyboardOptions.m2431copyINvB4aQ$default(KeyboardOptions.INSTANCE.getDefault(), 0, (Boolean) null, KeyboardType.INSTANCE.m9084getEmailPjHm6EE(), 0, (PlatformImeOptions) null, (Boolean) null, (LocaleList) null, 123, (Object) null);
            List<ITextInputFilter> list = TextInputFilters.INSTANCE.getDefault();
            int maxLength = EmergencyContactForm$lambda$0(stateCollectAsState).getMaxLength();
            boolean isRequired = EmergencyContactForm$lambda$0(stateCollectAsState).getIsRequired();
            boolean isInvalid = EmergencyContactForm$lambda$0(stateCollectAsState).getIsInvalid();
            String invalidErrorText = EmergencyContactForm$lambda$0(stateCollectAsState).getInvalidErrorText();
            int i3 = i2;
            Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -3150700, "CC(remember):EditEmergencyContactView.kt#9igjgp");
            boolean zChanged = composerStartRestartGroup.changed(stateCollectAsState) | composerStartRestartGroup.changedInstance(vm);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function1() { // from class: com.cccis.cccone.views.myAccount.view.edit.EditEmergencyContactViewKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return EditEmergencyContactViewKt.EmergencyContactForm$lambda$6$0$0(vm, stateCollectAsState, (String) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            CCCMaterialTextFieldKt.CCCMaterialTextField(modifierFillMaxWidth$default, "Name", value, (Function1) objRememberedValue, invalidErrorText, maxLength, isRequired, false, false, isInvalid, list, null, null, keyboardOptionsM2431copyINvB4aQ$default, null, null, null, composerStartRestartGroup, 54, 0, 121216);
            SpacerKt.Spacer(SizeKt.m2076height3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(15.0f)), composerStartRestartGroup, 6);
            String value2 = EmergencyContactForm$lambda$1(stateCollectAsState2).getValue();
            boolean isRequired2 = EmergencyContactForm$lambda$1(stateCollectAsState2).getIsRequired();
            boolean isInvalid2 = EmergencyContactForm$lambda$1(stateCollectAsState2).getIsInvalid();
            String invalidErrorText2 = EmergencyContactForm$lambda$1(stateCollectAsState2).getInvalidErrorText();
            Modifier modifierFillMaxWidth$default2 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -3121049, "CC(remember):EditEmergencyContactView.kt#9igjgp");
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function1() { // from class: com.cccis.cccone.views.myAccount.view.edit.EditEmergencyContactViewKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return EditEmergencyContactViewKt.EmergencyContactForm$lambda$6$1$0((String) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            Function1 function1 = (Function1) objRememberedValue2;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -3112972, "CC(remember):EditEmergencyContactView.kt#9igjgp");
            int i4 = i3 & 112;
            boolean zChangedInstance = (i4 == 32 || ((i3 & 64) != 0 && composerStartRestartGroup.changedInstance(delegate))) | composerStartRestartGroup.changedInstance(vm) | composerStartRestartGroup.changed(stateCollectAsState2);
            Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue3 = new Function0() { // from class: com.cccis.cccone.views.myAccount.view.edit.EditEmergencyContactViewKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return EditEmergencyContactViewKt.EmergencyContactForm$lambda$6$2$0(delegate, vm, stateCollectAsState2);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            Function0 function0 = (Function0) objRememberedValue3;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            myAccountEditViewModel = vm;
            CCCMaterialDropDownViewKt.CCCMaterialDropDownView(modifierFillMaxWidth$default2, "Relationship", value2, function1, isInvalid2, invalidErrorText2, isRequired2, false, function0, null, composerStartRestartGroup, 3126, 640);
            SpacerKt.Spacer(SizeKt.m2076height3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(15.0f)), composerStartRestartGroup, 6);
            Modifier modifierFillMaxWidth$default3 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), Alignment.INSTANCE.getTop(), composerStartRestartGroup, 0);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierFillMaxWidth$default3);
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
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -569597203, "C93@3868L938,90@3728L1528,119@5269L40,123@5460L2,129@5777L294,120@5322L763:EditEmergencyContactView.kt#ro58a1");
            String value3 = EmergencyContactForm$lambda$2(stateCollectAsState3).getValue();
            int maxLength2 = EmergencyContactForm$lambda$2(stateCollectAsState3).getMaxLength();
            boolean isRequired3 = EmergencyContactForm$lambda$2(stateCollectAsState3).getIsRequired();
            boolean isInvalid3 = EmergencyContactForm$lambda$2(stateCollectAsState3).getIsInvalid();
            String invalidErrorText3 = EmergencyContactForm$lambda$2(stateCollectAsState3).getInvalidErrorText();
            Modifier modifierWeight$default = RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null);
            KeyboardOptions keyboardOptions = new KeyboardOptions(0, (Boolean) null, KeyboardType.INSTANCE.m9088getPhonePjHm6EE(), 0, (PlatformImeOptions) null, (Boolean) null, (LocaleList) null, 123, (DefaultConstructorMarker) null);
            PhoneNumberVisualTransformation phoneNumberVisualTransformation = new PhoneNumberVisualTransformation();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1505649611, "CC(remember):EditEmergencyContactView.kt#9igjgp");
            boolean zChanged2 = composerStartRestartGroup.changed(stateCollectAsState3) | composerStartRestartGroup.changedInstance(myAccountEditViewModel) | composerStartRestartGroup.changed(stateCollectAsState4);
            Object objRememberedValue4 = composerStartRestartGroup.rememberedValue();
            if (zChanged2 || objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue4 = new Function1() { // from class: com.cccis.cccone.views.myAccount.view.edit.EditEmergencyContactViewKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return EditEmergencyContactViewKt.EmergencyContactForm$lambda$6$3$0$0(myAccountEditViewModel, stateCollectAsState3, stateCollectAsState4, (String) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            CCCMaterialTextFieldKt.CCCMaterialTextField(modifierWeight$default, "Primary Phone", value3, (Function1) objRememberedValue4, invalidErrorText3, maxLength2, isRequired3, false, false, isInvalid3, null, phoneNumberVisualTransformation, null, keyboardOptions, null, null, null, composerStartRestartGroup, 48, 3072, 120192);
            SpacerKt.Spacer(SizeKt.m2095width3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(12.0f)), composerStartRestartGroup, 6);
            String value4 = EmergencyContactForm$lambda$3(stateCollectAsState4).getValue();
            boolean isRequired4 = EmergencyContactForm$lambda$3(stateCollectAsState4).getIsRequired();
            boolean isInvalid4 = EmergencyContactForm$lambda$3(stateCollectAsState4).getIsInvalid();
            String invalidErrorText4 = EmergencyContactForm$lambda$3(stateCollectAsState4).getInvalidErrorText();
            Modifier modifierM2095width3ABfNKs = SizeKt.m2095width3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(135.0f));
            boolean z = EmergencyContactForm$lambda$2(stateCollectAsState3).getValue().length() > 0;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1505699619, "CC(remember):EditEmergencyContactView.kt#9igjgp");
            Object objRememberedValue5 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue5 = new Function1() { // from class: com.cccis.cccone.views.myAccount.view.edit.EditEmergencyContactViewKt$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return EditEmergencyContactViewKt.EmergencyContactForm$lambda$6$3$1$0((String) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
            }
            Function1 function2 = (Function1) objRememberedValue5;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1505710055, "CC(remember):EditEmergencyContactView.kt#9igjgp");
            boolean zChangedInstance2 = (i4 == 32 || ((i3 & 64) != 0 && composerStartRestartGroup.changedInstance(delegate))) | composerStartRestartGroup.changedInstance(myAccountEditViewModel) | composerStartRestartGroup.changed(stateCollectAsState4);
            Object objRememberedValue6 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance2 || objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue6 = new Function0() { // from class: com.cccis.cccone.views.myAccount.view.edit.EditEmergencyContactViewKt$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return EditEmergencyContactViewKt.EmergencyContactForm$lambda$6$3$2$0(delegate, myAccountEditViewModel, stateCollectAsState4);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            CCCMaterialDropDownViewKt.CCCMaterialDropDownView(modifierM2095width3ABfNKs, "Phone Type", value4, function2, isInvalid4, invalidErrorText4, isRequired4, z, (Function0) objRememberedValue6, null, composerStartRestartGroup, 3126, 512);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composerStartRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            SpacerKt.Spacer(SizeKt.m2076height3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(15.0f)), composerStartRestartGroup, 6);
            Modifier modifierFillMaxWidth$default4 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy2 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), Alignment.INSTANCE.getTop(), composerStartRestartGroup, 0);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap3 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierFillMaxWidth$default4);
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
            Updater.m5697setimpl(composerM5689constructorimpl3, measurePolicyRowMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5697setimpl(composerM5689constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m5693initimpl(composerM5689constructorimpl3, Integer.valueOf(iHashCode3), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m5695reconcileimpl(composerM5689constructorimpl3, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m5697setimpl(composerM5689constructorimpl3, modifierMaterializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -202317094, "C146@6354L946,143@6210L1540,172@7763L40,176@7954L2,182@8271L292,173@7816L761:EditEmergencyContactView.kt#ro58a1");
            String value5 = EmergencyContactForm$lambda$4(stateCollectAsState5).getValue();
            boolean isRequired5 = EmergencyContactForm$lambda$4(stateCollectAsState5).getIsRequired();
            int maxLength3 = EmergencyContactForm$lambda$4(stateCollectAsState5).getMaxLength();
            boolean isInvalid5 = EmergencyContactForm$lambda$4(stateCollectAsState5).getIsInvalid();
            String invalidErrorText5 = EmergencyContactForm$lambda$4(stateCollectAsState5).getInvalidErrorText();
            Modifier modifierWeight$default2 = RowScope.weight$default(rowScopeInstance2, Modifier.INSTANCE, 1.0f, false, 2, null);
            KeyboardOptions keyboardOptions2 = new KeyboardOptions(0, (Boolean) null, KeyboardType.INSTANCE.m9088getPhonePjHm6EE(), 0, (PlatformImeOptions) null, (Boolean) null, (LocaleList) null, 123, (DefaultConstructorMarker) null);
            PhoneNumberVisualTransformation phoneNumberVisualTransformation2 = new PhoneNumberVisualTransformation();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1114901828, "CC(remember):EditEmergencyContactView.kt#9igjgp");
            boolean zChanged3 = composerStartRestartGroup.changed(stateCollectAsState5) | composerStartRestartGroup.changedInstance(myAccountEditViewModel) | composerStartRestartGroup.changed(stateCollectAsState6);
            Object objRememberedValue7 = composerStartRestartGroup.rememberedValue();
            if (zChanged3 || objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue7 = new Function1() { // from class: com.cccis.cccone.views.myAccount.view.edit.EditEmergencyContactViewKt$$ExternalSyntheticLambda6
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return EditEmergencyContactViewKt.EmergencyContactForm$lambda$6$4$0$0(myAccountEditViewModel, stateCollectAsState5, stateCollectAsState6, (String) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue7);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            boolean z2 = true;
            CCCMaterialTextFieldKt.CCCMaterialTextField(modifierWeight$default2, "Alternative Phone", value5, (Function1) objRememberedValue7, invalidErrorText5, maxLength3, isRequired5, false, false, isInvalid5, null, phoneNumberVisualTransformation2, null, keyboardOptions2, null, null, null, composerStartRestartGroup, 48, 3072, 120192);
            composerStartRestartGroup = composerStartRestartGroup;
            SpacerKt.Spacer(SizeKt.m2095width3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(12.0f)), composerStartRestartGroup, 6);
            String value6 = EmergencyContactForm$lambda$5(stateCollectAsState6).getValue();
            boolean isRequired6 = EmergencyContactForm$lambda$5(stateCollectAsState6).getIsRequired();
            boolean isInvalid6 = EmergencyContactForm$lambda$5(stateCollectAsState6).getIsInvalid();
            String invalidErrorText6 = EmergencyContactForm$lambda$5(stateCollectAsState6).getInvalidErrorText();
            Modifier modifierM2095width3ABfNKs2 = SizeKt.m2095width3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(135.0f));
            boolean z3 = EmergencyContactForm$lambda$4(stateCollectAsState5).getValue().length() > 0;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1114851572, "CC(remember):EditEmergencyContactView.kt#9igjgp");
            Object objRememberedValue8 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue8 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue8 = new Function1() { // from class: com.cccis.cccone.views.myAccount.view.edit.EditEmergencyContactViewKt$$ExternalSyntheticLambda7
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return EditEmergencyContactViewKt.EmergencyContactForm$lambda$6$4$1$0((String) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue8);
            }
            Function1 function3 = (Function1) objRememberedValue8;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1114841138, "CC(remember):EditEmergencyContactView.kt#9igjgp");
            if (i4 != 32 && ((i3 & 64) == 0 || !composerStartRestartGroup.changedInstance(delegate))) {
                z2 = false;
            }
            boolean zChangedInstance3 = z2 | composerStartRestartGroup.changedInstance(myAccountEditViewModel) | composerStartRestartGroup.changed(stateCollectAsState6);
            Object objRememberedValue9 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance3 || objRememberedValue9 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue9 = new Function0() { // from class: com.cccis.cccone.views.myAccount.view.edit.EditEmergencyContactViewKt$$ExternalSyntheticLambda8
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return EditEmergencyContactViewKt.EmergencyContactForm$lambda$6$4$2$0(delegate, myAccountEditViewModel, stateCollectAsState6);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue9);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            CCCMaterialDropDownViewKt.CCCMaterialDropDownView(modifierM2095width3ABfNKs2, "Phone Type", value6, function3, isInvalid6, invalidErrorText6, isRequired6, z3, (Function0) objRememberedValue9, null, composerStartRestartGroup, 3126, 512);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composerStartRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.myAccount.view.edit.EditEmergencyContactViewKt$$ExternalSyntheticLambda9
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return EditEmergencyContactViewKt.EmergencyContactForm$lambda$7(myAccountEditViewModel, delegate, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit EmergencyContactForm$lambda$6$0$0(MyAccountEditViewModel myAccountEditViewModel, State state, String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        EmergencyContactForm$lambda$0(state).setValue(text);
        myAccountEditViewModel.getEmergencyContactInfo().updateName(TextFieldProperty.copy$default(EmergencyContactForm$lambda$0(state), text, EmergencyContactForm$lambda$0(state).getIsInvalid() ? Boolean.valueOf(!EmergencyContactForm$lambda$0(state).validate()) : null, null, null, 12, null));
        Worker pendingWorker = myAccountEditViewModel.getPendingWorker();
        if (pendingWorker != null) {
            pendingWorker.setEmergencyContactName(text);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit EmergencyContactForm$lambda$6$1$0(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit EmergencyContactForm$lambda$6$2$0(EditMyAccountDelegate editMyAccountDelegate, MyAccountEditViewModel myAccountEditViewModel, State state) {
        editMyAccountDelegate.onDropDownClick(myAccountEditViewModel.getRelationTypes(), R.string.relationship, EmergencyContactForm$lambda$1(state).getValue(), EditMyAccountCurrentSelectedType.EmergencyRelation);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit EmergencyContactForm$lambda$6$3$0$0(MyAccountEditViewModel myAccountEditViewModel, State state, State state2, String text) throws IOException {
        Intrinsics.checkNotNullParameter(text, "text");
        String str = text;
        if (str.length() == 0) {
            EmergencyContactForm$lambda$2(state).setRequired(myAccountEditViewModel.getEmergencyContactInfo().getPrimaryPhone().getIsInitiallyRequired());
        }
        EmergencyContactForm$lambda$2(state).setValue(text);
        myAccountEditViewModel.getEmergencyContactInfo().getPrimaryPhone().updatePhoneNumber(text, EmergencyContactForm$lambda$3(state2).getValue(), EmergencyContactForm$lambda$2(state).getIsInvalid() ? Boolean.valueOf(!EmergencyContactForm$lambda$2(state).validate()) : null, Boolean.valueOf(str.length() == 0 ? myAccountEditViewModel.getEmergencyContactInfo().getPrimaryPhone().getIsInitiallyRequired() : true), true);
        Worker pendingWorker = myAccountEditViewModel.getPendingWorker();
        if (pendingWorker != null) {
            pendingWorker.setEmergencyContactPrimaryPhone(text);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit EmergencyContactForm$lambda$6$3$1$0(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit EmergencyContactForm$lambda$6$3$2$0(EditMyAccountDelegate editMyAccountDelegate, MyAccountEditViewModel myAccountEditViewModel, State state) {
        editMyAccountDelegate.onDropDownClick(myAccountEditViewModel.getPhoneTypes(), R.string.phone_type, EmergencyContactForm$lambda$3(state).getValue(), EditMyAccountCurrentSelectedType.EmergencyPrimaryPhone);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit EmergencyContactForm$lambda$6$4$0$0(MyAccountEditViewModel myAccountEditViewModel, State state, State state2, String text) throws IOException {
        Intrinsics.checkNotNullParameter(text, "text");
        String str = text;
        if (str.length() == 0) {
            EmergencyContactForm$lambda$4(state).setRequired(myAccountEditViewModel.getEmergencyContactInfo().getAlternatePhone().getIsInitiallyRequired());
        }
        EmergencyContactForm$lambda$4(state).setValue(text);
        myAccountEditViewModel.getEmergencyContactInfo().getAlternatePhone().updatePhoneNumber(text, EmergencyContactForm$lambda$5(state2).getValue(), EmergencyContactForm$lambda$4(state).getIsInvalid() ? Boolean.valueOf(!EmergencyContactForm$lambda$4(state).validate()) : null, Boolean.valueOf(str.length() == 0 ? myAccountEditViewModel.getEmergencyContactInfo().getAlternatePhone().getIsInitiallyRequired() : true), true);
        Worker pendingWorker = myAccountEditViewModel.getPendingWorker();
        if (pendingWorker != null) {
            pendingWorker.setEmergencyContactSecondaryPhone(text);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit EmergencyContactForm$lambda$6$4$1$0(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit EmergencyContactForm$lambda$6$4$2$0(EditMyAccountDelegate editMyAccountDelegate, MyAccountEditViewModel myAccountEditViewModel, State state) {
        editMyAccountDelegate.onDropDownClick(myAccountEditViewModel.getPhoneTypes(), R.string.phone_type, EmergencyContactForm$lambda$5(state).getValue(), EditMyAccountCurrentSelectedType.EmergencyAlterPhone);
        return Unit.INSTANCE;
    }

    private static final TextFieldProperty<String> EmergencyContactForm$lambda$0(State<TextFieldProperty<String>> state) {
        return state.getValue();
    }

    private static final TextFieldProperty<String> EmergencyContactForm$lambda$1(State<TextFieldProperty<String>> state) {
        return state.getValue();
    }

    private static final TextFieldProperty<String> EmergencyContactForm$lambda$2(State<TextFieldProperty<String>> state) {
        return state.getValue();
    }

    private static final TextFieldProperty<String> EmergencyContactForm$lambda$3(State<TextFieldProperty<String>> state) {
        return state.getValue();
    }

    private static final TextFieldProperty<String> EmergencyContactForm$lambda$4(State<TextFieldProperty<String>> state) {
        return state.getValue();
    }

    private static final TextFieldProperty<String> EmergencyContactForm$lambda$5(State<TextFieldProperty<String>> state) {
        return state.getValue();
    }
}
