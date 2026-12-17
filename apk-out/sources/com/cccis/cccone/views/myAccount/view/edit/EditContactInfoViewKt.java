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
import androidx.compose.ui.text.input.KeyboardType;
import androidx.compose.ui.text.input.PlatformImeOptions;
import androidx.compose.ui.text.intl.LocaleList;
import androidx.compose.ui.unit.Dp;
import com.cccis.cccone.R;
import com.cccis.cccone.app.ui.compose.component.CCCMaterialDropDownViewKt;
import com.cccis.cccone.app.ui.compose.component.CCCMaterialTextFieldKt;
import com.cccis.cccone.app.ui.compose.component.PhoneNumberVisualTransformation;
import com.cccis.cccone.app.ui.compose.component.TextFieldProperty;
import com.cccis.cccone.app.ui.compose.theme.ColorKt;
import com.cccis.cccone.app.ui.inputFilter.ITextInputFilter;
import com.cccis.cccone.app.ui.inputFilter.TextInputFilters;
import com.cccis.cccone.p002domainobjects.worker.Worker;
import com.cccis.cccone.views.myAccount.viewmodel.MyAccountEditViewModel;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import java.io.IOException;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: EditContactInfoView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\"\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\t\u001a\u001d\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0007¢\u0006\u0002\u0010\u0006¨\u0006\u0007²\u0006\u0010\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tX\u008a\u0084\u0002²\u0006\u0010\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\tX\u008a\u0084\u0002²\u0006\u0010\u0010\f\u001a\b\u0012\u0004\u0012\u00020\n0\tX\u008a\u0084\u0002²\u0006\u0010\u0010\r\u001a\b\u0012\u0004\u0012\u00020\n0\tX\u008a\u0084\u0002²\u0006\u0010\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\n0\tX\u008a\u0084\u0002²\u0006\u0010\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\n0\tX\u008a\u0084\u0002²\u0006\u0010\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\n0\tX\u008a\u0084\u0002²\u0006\u0010\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\n0\tX\u008a\u0084\u0002²\u0006\u0010\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\n0\tX\u008a\u0084\u0002²\u0006\u0010\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\n0\tX\u008a\u0084\u0002"}, d2 = {"ContactInformationForm", "", "vm", "Lcom/cccis/cccone/views/myAccount/viewmodel/MyAccountEditViewModel;", "delegate", "Lcom/cccis/cccone/views/myAccount/view/edit/EditMyAccountDelegate;", "(Lcom/cccis/cccone/views/myAccount/viewmodel/MyAccountEditViewModel;Lcom/cccis/cccone/views/myAccount/view/edit/EditMyAccountDelegate;Landroidx/compose/runtime/Composer;I)V", "androidApp", "address1", "Lcom/cccis/cccone/app/ui/compose/component/TextFieldProperty;", "", "address2", "city", RemoteConfigConstants.ResponseFieldKey.STATE, "zip", "priPhoneNumber", "priPhoneType", "altPhoneNumber", "altPhoneType", "email"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class EditContactInfoViewKt {
    static final Unit ContactInformationForm$lambda$11(MyAccountEditViewModel myAccountEditViewModel, EditMyAccountDelegate editMyAccountDelegate, int i, Composer composer, int i2) {
        ContactInformationForm(myAccountEditViewModel, editMyAccountDelegate, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0894  */
    /* JADX WARN: Code duplicated, block: B:103:0x08ae  */
    /* JADX WARN: Code duplicated, block: B:109:0x08bb  */
    /* JADX WARN: Code duplicated, block: B:112:0x08cc  */
    /* JADX WARN: Code duplicated, block: B:114:0x08d4  */
    /* JADX WARN: Code duplicated, block: B:117:0x0969  */
    /* JADX WARN: Code duplicated, block: B:120:0x0975  */
    /* JADX WARN: Code duplicated, block: B:121:0x0979  */
    /* JADX WARN: Code duplicated, block: B:124:0x0a3c  */
    /* JADX WARN: Code duplicated, block: B:126:0x0a44  */
    /* JADX WARN: Code duplicated, block: B:129:0x0acf  */
    /* JADX WARN: Code duplicated, block: B:130:0x0ad1  */
    /* JADX WARN: Code duplicated, block: B:133:0x0ae5  */
    /* JADX WARN: Code duplicated, block: B:136:0x0afb  */
    /* JADX WARN: Code duplicated, block: B:138:0x0aff  */
    /* JADX WARN: Code duplicated, block: B:141:0x0b08  */
    /* JADX WARN: Code duplicated, block: B:142:0x0b0b  */
    /* JADX WARN: Code duplicated, block: B:146:0x0b22  */
    /* JADX WARN: Code duplicated, block: B:148:0x0b2a  */
    /* JADX WARN: Code duplicated, block: B:151:0x0bd7  */
    /* JADX WARN: Code duplicated, block: B:153:0x0bdf  */
    /* JADX WARN: Code duplicated, block: B:156:0x0c32  */
    /* JADX WARN: Code duplicated, block: B:74:0x059f  */
    /* JADX WARN: Code duplicated, block: B:76:0x05a7  */
    /* JADX WARN: Code duplicated, block: B:79:0x0641  */
    /* JADX WARN: Code duplicated, block: B:81:0x0649  */
    /* JADX WARN: Code duplicated, block: B:84:0x06e7  */
    /* JADX WARN: Code duplicated, block: B:87:0x06f3  */
    /* JADX WARN: Code duplicated, block: B:88:0x06f7  */
    /* JADX WARN: Code duplicated, block: B:91:0x07bf  */
    /* JADX WARN: Code duplicated, block: B:93:0x07c7  */
    /* JADX WARN: Code duplicated, block: B:96:0x087f  */
    /* JADX WARN: Code duplicated, block: B:97:0x0881  */
    public static final void ContactInformationForm(final MyAccountEditViewModel vm, final EditMyAccountDelegate editMyAccountDelegate, Composer composer, final int i) {
        int i2;
        final EditMyAccountDelegate editMyAccountDelegate2;
        boolean z;
        boolean zChangedInstance;
        Object objRememberedValue;
        boolean zChanged;
        Object objRememberedValue2;
        Function0<ComposeUiNode> constructor;
        boolean zChanged2;
        Object objRememberedValue3;
        boolean z2;
        Object objRememberedValue4;
        boolean z3;
        boolean zChangedInstance2;
        Object objRememberedValue5;
        Function0<ComposeUiNode> constructor2;
        boolean zChanged3;
        Object objRememberedValue6;
        boolean z4;
        Object objRememberedValue7;
        boolean zChangedInstance3;
        Object objRememberedValue8;
        boolean zChanged4;
        Object objRememberedValue9;
        final EditMyAccountDelegate delegate = editMyAccountDelegate;
        Intrinsics.checkNotNullParameter(vm, "vm");
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        Composer composerStartRestartGroup = composer.startRestartGroup(1006966863);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(ContactInformationForm)N(vm,delegate)38@1662L16,39@1735L16,40@1800L16,41@1867L16,42@1930L16,43@2017L16,44@2100L16,45@2189L16,46@2274L16,47@2333L16,49@2355L11082:EditContactInfoView.kt#ro58a1");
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
                ComposerKt.traceEventStart(1006966863, i2, -1, "com.cccis.cccone.views.myAccount.view.edit.ContactInformationForm (EditContactInfoView.kt:37)");
            }
            final State stateCollectAsState = SnapshotStateKt.collectAsState(vm.getContactInfo().getAddress().getAddress1Flow(), null, composerStartRestartGroup, 0, 1);
            final State stateCollectAsState2 = SnapshotStateKt.collectAsState(vm.getContactInfo().getAddress().getAddress2Flow(), null, composerStartRestartGroup, 0, 1);
            final State stateCollectAsState3 = SnapshotStateKt.collectAsState(vm.getContactInfo().getAddress().getCityFlow(), null, composerStartRestartGroup, 0, 1);
            final State stateCollectAsState4 = SnapshotStateKt.collectAsState(vm.getContactInfo().getAddress().getStateFlow(), null, composerStartRestartGroup, 0, 1);
            final State stateCollectAsState5 = SnapshotStateKt.collectAsState(vm.getContactInfo().getAddress().getZipFlow(), null, composerStartRestartGroup, 0, 1);
            final State stateCollectAsState6 = SnapshotStateKt.collectAsState(vm.getContactInfo().getPrimaryPhone().getPhoneNumberFlow(), null, composerStartRestartGroup, 0, 1);
            final State stateCollectAsState7 = SnapshotStateKt.collectAsState(vm.getContactInfo().getPrimaryPhone().getPhoneTypeFlow(), null, composerStartRestartGroup, 0, 1);
            final State stateCollectAsState8 = SnapshotStateKt.collectAsState(vm.getContactInfo().getAlternatePhone().getPhoneNumberFlow(), null, composerStartRestartGroup, 0, 1);
            int i3 = i2;
            final State stateCollectAsState9 = SnapshotStateKt.collectAsState(vm.getContactInfo().getAlternatePhone().getPhoneTypeFlow(), null, composerStartRestartGroup, 0, 1);
            final State stateCollectAsState10 = SnapshotStateKt.collectAsState(vm.getContactInfo().getEmailFlow(), null, composerStartRestartGroup, 0, 1);
            Modifier modifierM2046paddingVpY3zN4$default = PaddingKt.m2046paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(BackgroundKt.m1455backgroundbw27NRU$default(Modifier.INSTANCE, Color.INSTANCE.m6624getWhite0d7_KjU(), null, 2, null), 0.0f, 1, null), Dp.m9424constructorimpl(25.0f), 0.0f, 2, null);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM2046paddingVpY3zN4$default);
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
            Composer composerM5689constructorimpl = Updater.m5689constructorimpl(composerStartRestartGroup);
            Updater.m5697setimpl(composerM5689constructorimpl, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5697setimpl(composerM5689constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m5693initimpl(composerM5689constructorimpl, Integer.valueOf(iHashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m5695reconcileimpl(composerM5689constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m5697setimpl(composerM5689constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1969321848, "C55@2513L44,60@2690L379,57@2567L896,78@3473L41,83@3647L165,80@3524L682,96@4216L41,98@4267L2581,159@6858L41,161@6909L3112,229@10031L41,231@10082L2388,283@12480L41,288@12650L348,285@12531L849,306@13390L41:EditContactInfoView.kt#ro58a1");
            EditPersonalInfoViewKt.SectionHeader("Contact Information", composerStartRestartGroup, 6);
            String value = ContactInformationForm$lambda$0(stateCollectAsState).getValue();
            KeyboardOptions keyboardOptionsM2431copyINvB4aQ$default = KeyboardOptions.m2431copyINvB4aQ$default(KeyboardOptions.INSTANCE.getDefault(), 0, (Boolean) null, KeyboardType.INSTANCE.m9084getEmailPjHm6EE(), 0, (PlatformImeOptions) null, (Boolean) null, (LocaleList) null, 123, (Object) null);
            List<ITextInputFilter> list = TextInputFilters.INSTANCE.getDefault();
            int maxLength = ContactInformationForm$lambda$0(stateCollectAsState).getMaxLength();
            boolean isRequired = ContactInformationForm$lambda$0(stateCollectAsState).getIsRequired();
            boolean isInvalid = ContactInformationForm$lambda$0(stateCollectAsState).getIsInvalid();
            String invalidErrorText = ContactInformationForm$lambda$0(stateCollectAsState).getInvalidErrorText();
            Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -75025696, "CC(remember):EditContactInfoView.kt#9igjgp");
            boolean zChanged5 = composerStartRestartGroup.changed(stateCollectAsState) | composerStartRestartGroup.changedInstance(vm);
            Object objRememberedValue10 = composerStartRestartGroup.rememberedValue();
            if (zChanged5 || objRememberedValue10 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue10 = new Function1() { // from class: com.cccis.cccone.views.myAccount.view.edit.EditContactInfoViewKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return EditContactInfoViewKt.ContactInformationForm$lambda$10$0$0(vm, stateCollectAsState, (String) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue10);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            CCCMaterialTextFieldKt.CCCMaterialTextField(modifierFillMaxWidth$default, "Address Line 1", value, (Function1) objRememberedValue10, invalidErrorText, maxLength, isRequired, false, false, isInvalid, list, null, null, keyboardOptionsM2431copyINvB4aQ$default, null, null, null, composerStartRestartGroup, 54, 0, 121216);
            SpacerKt.Spacer(SizeKt.m2076height3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(15.0f)), composerStartRestartGroup, 6);
            String value2 = ContactInformationForm$lambda$1(stateCollectAsState2).getValue();
            KeyboardOptions keyboardOptionsM2431copyINvB4aQ$default2 = KeyboardOptions.m2431copyINvB4aQ$default(KeyboardOptions.INSTANCE.getDefault(), 0, (Boolean) null, KeyboardType.INSTANCE.m9084getEmailPjHm6EE(), 0, (PlatformImeOptions) null, (Boolean) null, (LocaleList) null, 123, (Object) null);
            List<ITextInputFilter> list2 = TextInputFilters.INSTANCE.getDefault();
            int maxLength2 = ContactInformationForm$lambda$1(stateCollectAsState2).getMaxLength();
            boolean isRequired2 = ContactInformationForm$lambda$1(stateCollectAsState2).getIsRequired();
            boolean isInvalid2 = ContactInformationForm$lambda$1(stateCollectAsState2).getIsInvalid();
            String invalidErrorText2 = ContactInformationForm$lambda$1(stateCollectAsState2).getInvalidErrorText();
            Modifier modifierFillMaxWidth$default2 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -74995286, "CC(remember):EditContactInfoView.kt#9igjgp");
            boolean zChangedInstance4 = composerStartRestartGroup.changedInstance(vm) | composerStartRestartGroup.changed(stateCollectAsState2);
            Object objRememberedValue11 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance4 || objRememberedValue11 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue11 = new Function1() { // from class: com.cccis.cccone.views.myAccount.view.edit.EditContactInfoViewKt$$ExternalSyntheticLambda12
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return EditContactInfoViewKt.ContactInformationForm$lambda$10$1$0(vm, stateCollectAsState2, (String) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue11);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            CCCMaterialTextFieldKt.CCCMaterialTextField(modifierFillMaxWidth$default2, "Address Line 2", value2, (Function1) objRememberedValue11, invalidErrorText2, maxLength2, isRequired2, false, false, isInvalid2, list2, null, null, keyboardOptionsM2431copyINvB4aQ$default2, null, null, null, composerStartRestartGroup, 54, 0, 121216);
            SpacerKt.Spacer(SizeKt.m2076height3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(15.0f)), composerStartRestartGroup, 6);
            Modifier modifierFillMaxWidth$default3 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), Alignment.INSTANCE.getTop(), composerStartRestartGroup, 0);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierFillMaxWidth$default3);
            Function0<ComposeUiNode> constructor4 = ComposeUiNode.INSTANCE.getConstructor();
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
            Composer composerM5689constructorimpl2 = Updater.m5689constructorimpl(composerStartRestartGroup);
            Updater.m5697setimpl(composerM5689constructorimpl2, measurePolicyRowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5697setimpl(composerM5689constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m5693initimpl(composerM5689constructorimpl2, Integer.valueOf(iHashCode2), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m5695reconcileimpl(composerM5689constructorimpl2, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m5697setimpl(composerM5689constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -277406779, "C102@4442L382,99@4321L909,119@5243L40,123@5422L2,128@5651L278,120@5296L647,137@5956L39,141@6127L376,138@6008L830:EditContactInfoView.kt#ro58a1");
            String value3 = ContactInformationForm$lambda$2(stateCollectAsState3).getValue();
            KeyboardOptions keyboardOptionsM2431copyINvB4aQ$default3 = KeyboardOptions.m2431copyINvB4aQ$default(KeyboardOptions.INSTANCE.getDefault(), 0, (Boolean) null, KeyboardType.INSTANCE.m9084getEmailPjHm6EE(), 0, (PlatformImeOptions) null, (Boolean) null, (LocaleList) null, 123, (Object) null);
            List<ITextInputFilter> list3 = TextInputFilters.INSTANCE.getDefault();
            int maxLength3 = ContactInformationForm$lambda$2(stateCollectAsState3).getMaxLength();
            boolean isRequired3 = ContactInformationForm$lambda$2(stateCollectAsState3).getIsRequired();
            boolean isInvalid3 = ContactInformationForm$lambda$2(stateCollectAsState3).getIsInvalid();
            String invalidErrorText3 = ContactInformationForm$lambda$2(stateCollectAsState3).getInvalidErrorText();
            Modifier modifierWeight$default = RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -147494201, "CC(remember):EditContactInfoView.kt#9igjgp");
            boolean zChanged6 = composerStartRestartGroup.changed(stateCollectAsState3) | composerStartRestartGroup.changedInstance(vm);
            Object objRememberedValue12 = composerStartRestartGroup.rememberedValue();
            if (zChanged6 || objRememberedValue12 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue12 = new Function1() { // from class: com.cccis.cccone.views.myAccount.view.edit.EditContactInfoViewKt$$ExternalSyntheticLambda13
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return EditContactInfoViewKt.ContactInformationForm$lambda$10$2$0$0(vm, stateCollectAsState3, (String) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue12);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            CCCMaterialTextFieldKt.CCCMaterialTextField(modifierWeight$default, "City", value3, (Function1) objRememberedValue12, invalidErrorText3, maxLength3, isRequired3, false, false, isInvalid3, list3, null, null, keyboardOptionsM2431copyINvB4aQ$default3, null, null, null, composerStartRestartGroup, 48, 0, 121216);
            SpacerKt.Spacer(SizeKt.m2095width3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(10.0f)), composerStartRestartGroup, 6);
            String value4 = ContactInformationForm$lambda$3(stateCollectAsState4).getValue();
            boolean isRequired4 = ContactInformationForm$lambda$3(stateCollectAsState4).getIsRequired();
            boolean isInvalid4 = ContactInformationForm$lambda$3(stateCollectAsState4).getIsInvalid();
            String invalidErrorText4 = ContactInformationForm$lambda$3(stateCollectAsState4).getInvalidErrorText();
            Modifier modifierM2095width3ABfNKs = SizeKt.m2095width3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(69.0f));
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -147463221, "CC(remember):EditContactInfoView.kt#9igjgp");
            Object objRememberedValue13 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue13 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue13 = new Function1() { // from class: com.cccis.cccone.views.myAccount.view.edit.EditContactInfoViewKt$$ExternalSyntheticLambda14
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return EditContactInfoViewKt.ContactInformationForm$lambda$10$2$1$0((String) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue13);
            }
            Function1 function1 = (Function1) objRememberedValue13;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -147455617, "CC(remember):EditContactInfoView.kt#9igjgp");
            int i4 = i3 & 112;
            if (i4 != 32) {
                if ((i3 & 64) != 0) {
                    editMyAccountDelegate2 = editMyAccountDelegate;
                    if (composerStartRestartGroup.changedInstance(editMyAccountDelegate2)) {
                    }
                    zChangedInstance = z | composerStartRestartGroup.changedInstance(vm) | composerStartRestartGroup.changed(stateCollectAsState4);
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (!zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue = new Function0() { // from class: com.cccis.cccone.views.myAccount.view.edit.EditContactInfoViewKt$$ExternalSyntheticLambda15
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return EditContactInfoViewKt.ContactInformationForm$lambda$10$2$2$0(editMyAccountDelegate2, vm, stateCollectAsState4);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    CCCMaterialDropDownViewKt.CCCMaterialDropDownView(modifierM2095width3ABfNKs, "State", value4, function1, isInvalid4, invalidErrorText4, isRequired4, false, (Function0) objRememberedValue, null, composerStartRestartGroup, 3126, 640);
                    SpacerKt.Spacer(SizeKt.m2095width3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(8.0f)), composerStartRestartGroup, 6);
                    String value5 = ContactInformationForm$lambda$4(stateCollectAsState5).getValue();
                    int maxLength4 = ContactInformationForm$lambda$4(stateCollectAsState5).getMaxLength();
                    boolean isRequired5 = ContactInformationForm$lambda$4(stateCollectAsState5).getIsRequired();
                    boolean isInvalid5 = ContactInformationForm$lambda$4(stateCollectAsState5).getIsInvalid();
                    String invalidErrorText5 = ContactInformationForm$lambda$4(stateCollectAsState5).getInvalidErrorText();
                    Modifier modifierM2095width3ABfNKs2 = SizeKt.m2095width3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(78.0f));
                    KeyboardOptions keyboardOptions = new KeyboardOptions(0, (Boolean) null, KeyboardType.INSTANCE.m9085getNumberPjHm6EE(), 0, (PlatformImeOptions) null, (Boolean) null, (LocaleList) null, 123, (DefaultConstructorMarker) null);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -147440287, "CC(remember):EditContactInfoView.kt#9igjgp");
                    zChanged = composerStartRestartGroup.changed(stateCollectAsState5) | composerStartRestartGroup.changedInstance(vm);
                    objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                    if (!zChanged || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue2 = new Function1() { // from class: com.cccis.cccone.views.myAccount.view.edit.EditContactInfoViewKt$$ExternalSyntheticLambda1
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return EditContactInfoViewKt.ContactInformationForm$lambda$10$2$3$0(vm, stateCollectAsState5, (String) obj);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    CCCMaterialTextFieldKt.CCCMaterialTextField(modifierM2095width3ABfNKs2, "Zip", value5, (Function1) objRememberedValue2, invalidErrorText5, maxLength4, isRequired5, false, false, isInvalid5, null, null, null, keyboardOptions, null, null, null, composerStartRestartGroup, 54, 3072, 122240);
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
                    Updater.m5697setimpl(composerM5689constructorimpl3, measurePolicyRowMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m5697setimpl(composerM5689constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Updater.m5693initimpl(composerM5689constructorimpl3, Integer.valueOf(iHashCode3), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                    Updater.m5695reconcileimpl(composerM5689constructorimpl3, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                    Updater.m5697setimpl(composerM5689constructorimpl3, modifierMaterializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                    RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 855077051, "C165@7103L894,189@8392L711,162@6963L2228,208@9204L40,212@9395L2,218@9712L285,209@9257L754:EditContactInfoView.kt#ro58a1");
                    String value6 = ContactInformationForm$lambda$5(stateCollectAsState6).getValue();
                    int maxLength5 = ContactInformationForm$lambda$5(stateCollectAsState6).getMaxLength();
                    boolean isRequired6 = ContactInformationForm$lambda$5(stateCollectAsState6).getIsRequired();
                    boolean isInvalid6 = ContactInformationForm$lambda$5(stateCollectAsState6).getIsInvalid();
                    String invalidErrorText6 = ContactInformationForm$lambda$5(stateCollectAsState6).getInvalidErrorText();
                    Modifier modifierWeight$default2 = RowScope.weight$default(rowScopeInstance2, Modifier.INSTANCE, 1.0f, false, 2, null);
                    KeyboardOptions keyboardOptions2 = new KeyboardOptions(0, (Boolean) null, KeyboardType.INSTANCE.m9088getPhonePjHm6EE(), 0, (PlatformImeOptions) null, (Boolean) null, (LocaleList) null, 123, (DefaultConstructorMarker) null);
                    PhoneNumberVisualTransformation phoneNumberVisualTransformation = new PhoneNumberVisualTransformation();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1551606110, "CC(remember):EditContactInfoView.kt#9igjgp");
                    zChanged2 = composerStartRestartGroup.changed(stateCollectAsState6) | composerStartRestartGroup.changedInstance(vm) | composerStartRestartGroup.changed(stateCollectAsState7);
                    objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                    if (!zChanged2 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue3 = new Function1() { // from class: com.cccis.cccone.views.myAccount.view.edit.EditContactInfoViewKt$$ExternalSyntheticLambda2
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return EditContactInfoViewKt.ContactInformationForm$lambda$10$3$0$0(vm, stateCollectAsState6, stateCollectAsState7, (String) obj);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    CCCMaterialTextFieldKt.CCCMaterialTextField(modifierWeight$default2, "Primary Phone", value6, (Function1) objRememberedValue3, invalidErrorText6, maxLength5, isRequired6, false, false, isInvalid6, null, phoneNumberVisualTransformation, ComposableLambdaKt.rememberComposableLambda(1800668265, true, new Function2() { // from class: com.cccis.cccone.views.myAccount.view.edit.EditContactInfoViewKt$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return EditContactInfoViewKt.ContactInformationForm$lambda$10$3$1(editMyAccountDelegate, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    }, composerStartRestartGroup, 54), keyboardOptions2, null, null, null, composerStartRestartGroup, 48, 3456, 116096);
                    SpacerKt.Spacer(SizeKt.m2095width3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(12.0f)), composerStartRestartGroup, 6);
                    String value7 = ContactInformationForm$lambda$6(stateCollectAsState7).getValue();
                    boolean isRequired7 = ContactInformationForm$lambda$6(stateCollectAsState7).getIsRequired();
                    boolean isInvalid7 = ContactInformationForm$lambda$6(stateCollectAsState7).getIsInvalid();
                    String invalidErrorText7 = ContactInformationForm$lambda$6(stateCollectAsState7).getInvalidErrorText();
                    Modifier modifierM2095width3ABfNKs3 = SizeKt.m2095width3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(155.0f));
                    if (ContactInformationForm$lambda$5(stateCollectAsState6).getValue().length() > 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1551678562, "CC(remember):EditContactInfoView.kt#9igjgp");
                    objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue4 = new Function1() { // from class: com.cccis.cccone.views.myAccount.view.edit.EditContactInfoViewKt$$ExternalSyntheticLambda4
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return EditContactInfoViewKt.ContactInformationForm$lambda$10$3$2$0((String) obj);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                    }
                    Function1 function2 = (Function1) objRememberedValue4;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1551688989, "CC(remember):EditContactInfoView.kt#9igjgp");
                    if (i4 != 32 || ((i3 & 64) != 0 && composerStartRestartGroup.changedInstance(editMyAccountDelegate))) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    zChangedInstance2 = z3 | composerStartRestartGroup.changedInstance(vm) | composerStartRestartGroup.changed(stateCollectAsState7);
                    objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                    if (!zChangedInstance2 || objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue5 = new Function0() { // from class: com.cccis.cccone.views.myAccount.view.edit.EditContactInfoViewKt$$ExternalSyntheticLambda5
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return EditContactInfoViewKt.ContactInformationForm$lambda$10$3$3$0(editMyAccountDelegate, vm, stateCollectAsState7);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    CCCMaterialDropDownViewKt.CCCMaterialDropDownView(modifierM2095width3ABfNKs3, "Phone Type", value7, function2, isInvalid7, invalidErrorText7, isRequired7, z2, (Function0) objRememberedValue5, null, composerStartRestartGroup, 3126, 512);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    composerStartRestartGroup.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    SpacerKt.Spacer(SizeKt.m2076height3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(15.0f)), composerStartRestartGroup, 6);
                    Modifier modifierFillMaxWidth$default5 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                    MeasurePolicy measurePolicyRowMeasurePolicy3 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), Alignment.INSTANCE.getTop(), composerStartRestartGroup, 0);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                    int iHashCode4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                    CompositionLocalMap currentCompositionLocalMap4 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier4 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierFillMaxWidth$default5);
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
                    Updater.m5697setimpl(composerM5689constructorimpl4, measurePolicyRowMeasurePolicy3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m5697setimpl(composerM5689constructorimpl4, currentCompositionLocalMap4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Updater.m5693initimpl(composerM5689constructorimpl4, Integer.valueOf(iHashCode4), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                    Updater.m5695reconcileimpl(composerM5689constructorimpl4, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                    Updater.m5697setimpl(composerM5689constructorimpl4, modifierMaterializeModifier4, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                    RowScopeInstance rowScopeInstance3 = RowScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1729261842, "C239@10508L911,232@10136L1505,261@11654L40,269@12014L2,272@12163L283,263@11708L752:EditContactInfoView.kt#ro58a1");
                    String value8 = ContactInformationForm$lambda$7(stateCollectAsState8).getValue();
                    int maxLength6 = ContactInformationForm$lambda$7(stateCollectAsState8).getMaxLength();
                    boolean isRequired8 = ContactInformationForm$lambda$7(stateCollectAsState8).getIsRequired();
                    boolean isInvalid8 = ContactInformationForm$lambda$7(stateCollectAsState8).getIsInvalid();
                    String invalidErrorText8 = ContactInformationForm$lambda$7(stateCollectAsState8).getInvalidErrorText();
                    Modifier modifierWeight$default3 = RowScope.weight$default(rowScopeInstance3, Modifier.INSTANCE, 1.0f, false, 2, null);
                    KeyboardOptions keyboardOptions3 = new KeyboardOptions(0, (Boolean) null, KeyboardType.INSTANCE.m9088getPhonePjHm6EE(), 0, (PlatformImeOptions) null, (Boolean) null, (LocaleList) null, 123, (DefaultConstructorMarker) null);
                    PhoneNumberVisualTransformation phoneNumberVisualTransformation2 = new PhoneNumberVisualTransformation();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1191153840, "CC(remember):EditContactInfoView.kt#9igjgp");
                    zChanged3 = composerStartRestartGroup.changed(stateCollectAsState8) | composerStartRestartGroup.changedInstance(vm) | composerStartRestartGroup.changed(stateCollectAsState9);
                    objRememberedValue6 = composerStartRestartGroup.rememberedValue();
                    if (!zChanged3 || objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue6 = new Function1() { // from class: com.cccis.cccone.views.myAccount.view.edit.EditContactInfoViewKt$$ExternalSyntheticLambda7
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return EditContactInfoViewKt.ContactInformationForm$lambda$10$4$0$0(vm, stateCollectAsState8, stateCollectAsState9, (String) obj);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    boolean z5 = false;
                    CCCMaterialTextFieldKt.CCCMaterialTextField(modifierWeight$default3, "Alternative Phone", value8, (Function1) objRememberedValue6, invalidErrorText8, maxLength6, isRequired8, false, false, isInvalid8, null, phoneNumberVisualTransformation2, null, keyboardOptions3, null, null, null, composerStartRestartGroup, 48, 3072, 120192);
                    SpacerKt.Spacer(SizeKt.m2095width3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(12.0f)), composerStartRestartGroup, 6);
                    String value9 = ContactInformationForm$lambda$8(stateCollectAsState9).getValue();
                    boolean isRequired9 = ContactInformationForm$lambda$8(stateCollectAsState9).getIsRequired();
                    boolean isInvalid9 = ContactInformationForm$lambda$8(stateCollectAsState9).getIsInvalid();
                    String invalidErrorText9 = ContactInformationForm$lambda$8(stateCollectAsState9).getInvalidErrorText();
                    Modifier modifierM2095width3ABfNKs4 = SizeKt.m2095width3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(155.0f));
                    if (ContactInformationForm$lambda$7(stateCollectAsState8).getValue().length() > 0) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1191201123, "CC(remember):EditContactInfoView.kt#9igjgp");
                    objRememberedValue7 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue7 = new Function1() { // from class: com.cccis.cccone.views.myAccount.view.edit.EditContactInfoViewKt$$ExternalSyntheticLambda8
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return EditContactInfoViewKt.ContactInformationForm$lambda$10$4$1$0((String) obj);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue7);
                    }
                    Function1 function3 = (Function1) objRememberedValue7;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1191206172, "CC(remember):EditContactInfoView.kt#9igjgp");
                    if (i4 != 32) {
                        if ((i3 & 64) != 0) {
                            delegate = editMyAccountDelegate;
                            if (composerStartRestartGroup.changedInstance(delegate)) {
                            }
                        } else {
                            delegate = editMyAccountDelegate;
                        }
                        zChangedInstance3 = z5 | composerStartRestartGroup.changedInstance(vm) | composerStartRestartGroup.changed(stateCollectAsState9);
                        objRememberedValue8 = composerStartRestartGroup.rememberedValue();
                        if (!zChangedInstance3 || objRememberedValue8 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue8 = new Function0() { // from class: com.cccis.cccone.views.myAccount.view.edit.EditContactInfoViewKt$$ExternalSyntheticLambda9
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return EditContactInfoViewKt.ContactInformationForm$lambda$10$4$2$0(delegate, vm, stateCollectAsState9);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue8);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        CCCMaterialDropDownViewKt.CCCMaterialDropDownView(modifierM2095width3ABfNKs4, "Phone Type", value9, function3, isInvalid9, invalidErrorText9, isRequired9, z4, (Function0) objRememberedValue8, null, composerStartRestartGroup, 3126, 512);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        composerStartRestartGroup.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        SpacerKt.Spacer(SizeKt.m2076height3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(15.0f)), composerStartRestartGroup, 6);
                        String value10 = ContactInformationForm$lambda$9(stateCollectAsState10).getValue();
                        KeyboardOptions keyboardOptionsM2431copyINvB4aQ$default4 = KeyboardOptions.m2431copyINvB4aQ$default(KeyboardOptions.INSTANCE.getDefault(), 0, (Boolean) null, KeyboardType.INSTANCE.m9084getEmailPjHm6EE(), 0, (PlatformImeOptions) null, (Boolean) null, (LocaleList) null, 123, (Object) null);
                        List<ITextInputFilter> list4 = TextInputFilters.INSTANCE.getDefault();
                        int maxLength7 = ContactInformationForm$lambda$9(stateCollectAsState10).getMaxLength();
                        boolean isRequired10 = ContactInformationForm$lambda$9(stateCollectAsState10).getIsRequired();
                        boolean isInvalid10 = ContactInformationForm$lambda$9(stateCollectAsState10).getIsInvalid();
                        String invalidErrorText10 = ContactInformationForm$lambda$9(stateCollectAsState10).getInvalidErrorText();
                        Modifier modifierFillMaxWidth$default6 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -74707007, "CC(remember):EditContactInfoView.kt#9igjgp");
                        zChanged4 = composerStartRestartGroup.changed(stateCollectAsState10) | composerStartRestartGroup.changedInstance(vm);
                        objRememberedValue9 = composerStartRestartGroup.rememberedValue();
                        if (!zChanged4 || objRememberedValue9 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue9 = new Function1() { // from class: com.cccis.cccone.views.myAccount.view.edit.EditContactInfoViewKt$$ExternalSyntheticLambda10
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return EditContactInfoViewKt.ContactInformationForm$lambda$10$5$0(vm, stateCollectAsState10, (String) obj);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue9);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        CCCMaterialTextFieldKt.CCCMaterialTextField(modifierFillMaxWidth$default6, "Email Address", value10, (Function1) objRememberedValue9, invalidErrorText10, maxLength7, isRequired10, false, false, isInvalid10, list4, null, null, keyboardOptionsM2431copyINvB4aQ$default4, null, null, null, composerStartRestartGroup, 54, 0, 121216);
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
                    } else {
                        delegate = editMyAccountDelegate;
                    }
                    z5 = true;
                    zChangedInstance3 = z5 | composerStartRestartGroup.changedInstance(vm) | composerStartRestartGroup.changed(stateCollectAsState9);
                    objRememberedValue8 = composerStartRestartGroup.rememberedValue();
                    if (!zChangedInstance3) {
                        objRememberedValue8 = new Function0() { // from class: com.cccis.cccone.views.myAccount.view.edit.EditContactInfoViewKt$$ExternalSyntheticLambda9
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return EditContactInfoViewKt.ContactInformationForm$lambda$10$4$2$0(delegate, vm, stateCollectAsState9);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue8);
                    } else {
                        objRememberedValue8 = new Function0() { // from class: com.cccis.cccone.views.myAccount.view.edit.EditContactInfoViewKt$$ExternalSyntheticLambda9
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return EditContactInfoViewKt.ContactInformationForm$lambda$10$4$2$0(delegate, vm, stateCollectAsState9);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue8);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    CCCMaterialDropDownViewKt.CCCMaterialDropDownView(modifierM2095width3ABfNKs4, "Phone Type", value9, function3, isInvalid9, invalidErrorText9, isRequired9, z4, (Function0) objRememberedValue8, null, composerStartRestartGroup, 3126, 512);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    composerStartRestartGroup.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    SpacerKt.Spacer(SizeKt.m2076height3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(15.0f)), composerStartRestartGroup, 6);
                    String value11 = ContactInformationForm$lambda$9(stateCollectAsState10).getValue();
                    KeyboardOptions keyboardOptionsM2431copyINvB4aQ$default5 = KeyboardOptions.m2431copyINvB4aQ$default(KeyboardOptions.INSTANCE.getDefault(), 0, (Boolean) null, KeyboardType.INSTANCE.m9084getEmailPjHm6EE(), 0, (PlatformImeOptions) null, (Boolean) null, (LocaleList) null, 123, (Object) null);
                    List<ITextInputFilter> list5 = TextInputFilters.INSTANCE.getDefault();
                    int maxLength8 = ContactInformationForm$lambda$9(stateCollectAsState10).getMaxLength();
                    boolean isRequired11 = ContactInformationForm$lambda$9(stateCollectAsState10).getIsRequired();
                    boolean isInvalid11 = ContactInformationForm$lambda$9(stateCollectAsState10).getIsInvalid();
                    String invalidErrorText11 = ContactInformationForm$lambda$9(stateCollectAsState10).getInvalidErrorText();
                    Modifier modifierFillMaxWidth$default7 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -74707007, "CC(remember):EditContactInfoView.kt#9igjgp");
                    zChanged4 = composerStartRestartGroup.changed(stateCollectAsState10) | composerStartRestartGroup.changedInstance(vm);
                    objRememberedValue9 = composerStartRestartGroup.rememberedValue();
                    if (!zChanged4) {
                        objRememberedValue9 = new Function1() { // from class: com.cccis.cccone.views.myAccount.view.edit.EditContactInfoViewKt$$ExternalSyntheticLambda10
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return EditContactInfoViewKt.ContactInformationForm$lambda$10$5$0(vm, stateCollectAsState10, (String) obj);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue9);
                    } else {
                        objRememberedValue9 = new Function1() { // from class: com.cccis.cccone.views.myAccount.view.edit.EditContactInfoViewKt$$ExternalSyntheticLambda10
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return EditContactInfoViewKt.ContactInformationForm$lambda$10$5$0(vm, stateCollectAsState10, (String) obj);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue9);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    CCCMaterialTextFieldKt.CCCMaterialTextField(modifierFillMaxWidth$default7, "Email Address", value11, (Function1) objRememberedValue9, invalidErrorText11, maxLength8, isRequired11, false, false, isInvalid11, list5, null, null, keyboardOptionsM2431copyINvB4aQ$default5, null, null, null, composerStartRestartGroup, 54, 0, 121216);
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
                } else {
                    editMyAccountDelegate2 = editMyAccountDelegate;
                }
                z = false;
                zChangedInstance = z | composerStartRestartGroup.changedInstance(vm) | composerStartRestartGroup.changed(stateCollectAsState4);
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (!zChangedInstance) {
                    objRememberedValue = new Function0() { // from class: com.cccis.cccone.views.myAccount.view.edit.EditContactInfoViewKt$$ExternalSyntheticLambda15
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return EditContactInfoViewKt.ContactInformationForm$lambda$10$2$2$0(editMyAccountDelegate2, vm, stateCollectAsState4);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                } else {
                    objRememberedValue = new Function0() { // from class: com.cccis.cccone.views.myAccount.view.edit.EditContactInfoViewKt$$ExternalSyntheticLambda15
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return EditContactInfoViewKt.ContactInformationForm$lambda$10$2$2$0(editMyAccountDelegate2, vm, stateCollectAsState4);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                CCCMaterialDropDownViewKt.CCCMaterialDropDownView(modifierM2095width3ABfNKs, "State", value4, function1, isInvalid4, invalidErrorText4, isRequired4, false, (Function0) objRememberedValue, null, composerStartRestartGroup, 3126, 640);
                SpacerKt.Spacer(SizeKt.m2095width3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(8.0f)), composerStartRestartGroup, 6);
                String value12 = ContactInformationForm$lambda$4(stateCollectAsState5).getValue();
                int maxLength9 = ContactInformationForm$lambda$4(stateCollectAsState5).getMaxLength();
                boolean isRequired12 = ContactInformationForm$lambda$4(stateCollectAsState5).getIsRequired();
                boolean isInvalid12 = ContactInformationForm$lambda$4(stateCollectAsState5).getIsInvalid();
                String invalidErrorText12 = ContactInformationForm$lambda$4(stateCollectAsState5).getInvalidErrorText();
                Modifier modifierM2095width3ABfNKs5 = SizeKt.m2095width3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(78.0f));
                KeyboardOptions keyboardOptions4 = new KeyboardOptions(0, (Boolean) null, KeyboardType.INSTANCE.m9085getNumberPjHm6EE(), 0, (PlatformImeOptions) null, (Boolean) null, (LocaleList) null, 123, (DefaultConstructorMarker) null);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -147440287, "CC(remember):EditContactInfoView.kt#9igjgp");
                zChanged = composerStartRestartGroup.changed(stateCollectAsState5) | composerStartRestartGroup.changedInstance(vm);
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (!zChanged) {
                    objRememberedValue2 = new Function1() { // from class: com.cccis.cccone.views.myAccount.view.edit.EditContactInfoViewKt$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return EditContactInfoViewKt.ContactInformationForm$lambda$10$2$3$0(vm, stateCollectAsState5, (String) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                } else {
                    objRememberedValue2 = new Function1() { // from class: com.cccis.cccone.views.myAccount.view.edit.EditContactInfoViewKt$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return EditContactInfoViewKt.ContactInformationForm$lambda$10$2$3$0(vm, stateCollectAsState5, (String) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                CCCMaterialTextFieldKt.CCCMaterialTextField(modifierM2095width3ABfNKs5, "Zip", value12, (Function1) objRememberedValue2, invalidErrorText12, maxLength9, isRequired12, false, false, isInvalid12, null, null, null, keyboardOptions4, null, null, null, composerStartRestartGroup, 54, 3072, 122240);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composerStartRestartGroup.endNode();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                SpacerKt.Spacer(SizeKt.m2076height3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(15.0f)), composerStartRestartGroup, 6);
                Modifier modifierFillMaxWidth$default8 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                MeasurePolicy measurePolicyRowMeasurePolicy4 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), Alignment.INSTANCE.getTop(), composerStartRestartGroup, 0);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                int iHashCode5 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap5 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier5 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierFillMaxWidth$default8);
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
                Updater.m5697setimpl(composerM5689constructorimpl5, measurePolicyRowMeasurePolicy4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m5697setimpl(composerM5689constructorimpl5, currentCompositionLocalMap5, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m5693initimpl(composerM5689constructorimpl5, Integer.valueOf(iHashCode5), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m5695reconcileimpl(composerM5689constructorimpl5, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m5697setimpl(composerM5689constructorimpl5, modifierMaterializeModifier5, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance4 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 855077051, "C165@7103L894,189@8392L711,162@6963L2228,208@9204L40,212@9395L2,218@9712L285,209@9257L754:EditContactInfoView.kt#ro58a1");
                String value13 = ContactInformationForm$lambda$5(stateCollectAsState6).getValue();
                int maxLength10 = ContactInformationForm$lambda$5(stateCollectAsState6).getMaxLength();
                boolean isRequired13 = ContactInformationForm$lambda$5(stateCollectAsState6).getIsRequired();
                boolean isInvalid13 = ContactInformationForm$lambda$5(stateCollectAsState6).getIsInvalid();
                String invalidErrorText13 = ContactInformationForm$lambda$5(stateCollectAsState6).getInvalidErrorText();
                Modifier modifierWeight$default4 = RowScope.weight$default(rowScopeInstance4, Modifier.INSTANCE, 1.0f, false, 2, null);
                KeyboardOptions keyboardOptions5 = new KeyboardOptions(0, (Boolean) null, KeyboardType.INSTANCE.m9088getPhonePjHm6EE(), 0, (PlatformImeOptions) null, (Boolean) null, (LocaleList) null, 123, (DefaultConstructorMarker) null);
                PhoneNumberVisualTransformation phoneNumberVisualTransformation3 = new PhoneNumberVisualTransformation();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1551606110, "CC(remember):EditContactInfoView.kt#9igjgp");
                zChanged2 = composerStartRestartGroup.changed(stateCollectAsState6) | composerStartRestartGroup.changedInstance(vm) | composerStartRestartGroup.changed(stateCollectAsState7);
                objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                if (!zChanged2) {
                    objRememberedValue3 = new Function1() { // from class: com.cccis.cccone.views.myAccount.view.edit.EditContactInfoViewKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return EditContactInfoViewKt.ContactInformationForm$lambda$10$3$0$0(vm, stateCollectAsState6, stateCollectAsState7, (String) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                } else {
                    objRememberedValue3 = new Function1() { // from class: com.cccis.cccone.views.myAccount.view.edit.EditContactInfoViewKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return EditContactInfoViewKt.ContactInformationForm$lambda$10$3$0$0(vm, stateCollectAsState6, stateCollectAsState7, (String) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                CCCMaterialTextFieldKt.CCCMaterialTextField(modifierWeight$default4, "Primary Phone", value13, (Function1) objRememberedValue3, invalidErrorText13, maxLength10, isRequired13, false, false, isInvalid13, null, phoneNumberVisualTransformation3, ComposableLambdaKt.rememberComposableLambda(1800668265, true, new Function2() { // from class: com.cccis.cccone.views.myAccount.view.edit.EditContactInfoViewKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return EditContactInfoViewKt.ContactInformationForm$lambda$10$3$1(editMyAccountDelegate, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, composerStartRestartGroup, 54), keyboardOptions5, null, null, null, composerStartRestartGroup, 48, 3456, 116096);
                SpacerKt.Spacer(SizeKt.m2095width3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(12.0f)), composerStartRestartGroup, 6);
                String value14 = ContactInformationForm$lambda$6(stateCollectAsState7).getValue();
                boolean isRequired14 = ContactInformationForm$lambda$6(stateCollectAsState7).getIsRequired();
                boolean isInvalid14 = ContactInformationForm$lambda$6(stateCollectAsState7).getIsInvalid();
                String invalidErrorText14 = ContactInformationForm$lambda$6(stateCollectAsState7).getInvalidErrorText();
                Modifier modifierM2095width3ABfNKs6 = SizeKt.m2095width3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(155.0f));
                if (ContactInformationForm$lambda$5(stateCollectAsState6).getValue().length() > 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1551678562, "CC(remember):EditContactInfoView.kt#9igjgp");
                objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue4 = new Function1() { // from class: com.cccis.cccone.views.myAccount.view.edit.EditContactInfoViewKt$$ExternalSyntheticLambda4
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return EditContactInfoViewKt.ContactInformationForm$lambda$10$3$2$0((String) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                }
                Function1 function4 = (Function1) objRememberedValue4;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1551688989, "CC(remember):EditContactInfoView.kt#9igjgp");
                if (i4 != 32) {
                    z3 = true;
                } else {
                    z3 = true;
                }
                zChangedInstance2 = z3 | composerStartRestartGroup.changedInstance(vm) | composerStartRestartGroup.changed(stateCollectAsState7);
                objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                if (!zChangedInstance2) {
                    objRememberedValue5 = new Function0() { // from class: com.cccis.cccone.views.myAccount.view.edit.EditContactInfoViewKt$$ExternalSyntheticLambda5
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return EditContactInfoViewKt.ContactInformationForm$lambda$10$3$3$0(editMyAccountDelegate, vm, stateCollectAsState7);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                } else {
                    objRememberedValue5 = new Function0() { // from class: com.cccis.cccone.views.myAccount.view.edit.EditContactInfoViewKt$$ExternalSyntheticLambda5
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return EditContactInfoViewKt.ContactInformationForm$lambda$10$3$3$0(editMyAccountDelegate, vm, stateCollectAsState7);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                CCCMaterialDropDownViewKt.CCCMaterialDropDownView(modifierM2095width3ABfNKs6, "Phone Type", value14, function4, isInvalid14, invalidErrorText14, isRequired14, z2, (Function0) objRememberedValue5, null, composerStartRestartGroup, 3126, 512);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composerStartRestartGroup.endNode();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                SpacerKt.Spacer(SizeKt.m2076height3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(15.0f)), composerStartRestartGroup, 6);
                Modifier modifierFillMaxWidth$default9 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                MeasurePolicy measurePolicyRowMeasurePolicy5 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), Alignment.INSTANCE.getTop(), composerStartRestartGroup, 0);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                int iHashCode6 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap6 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier6 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierFillMaxWidth$default9);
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
                Updater.m5697setimpl(composerM5689constructorimpl6, measurePolicyRowMeasurePolicy5, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m5697setimpl(composerM5689constructorimpl6, currentCompositionLocalMap6, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m5693initimpl(composerM5689constructorimpl6, Integer.valueOf(iHashCode6), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m5695reconcileimpl(composerM5689constructorimpl6, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m5697setimpl(composerM5689constructorimpl6, modifierMaterializeModifier6, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance5 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1729261842, "C239@10508L911,232@10136L1505,261@11654L40,269@12014L2,272@12163L283,263@11708L752:EditContactInfoView.kt#ro58a1");
                String value15 = ContactInformationForm$lambda$7(stateCollectAsState8).getValue();
                int maxLength11 = ContactInformationForm$lambda$7(stateCollectAsState8).getMaxLength();
                boolean isRequired15 = ContactInformationForm$lambda$7(stateCollectAsState8).getIsRequired();
                boolean isInvalid15 = ContactInformationForm$lambda$7(stateCollectAsState8).getIsInvalid();
                String invalidErrorText15 = ContactInformationForm$lambda$7(stateCollectAsState8).getInvalidErrorText();
                Modifier modifierWeight$default5 = RowScope.weight$default(rowScopeInstance5, Modifier.INSTANCE, 1.0f, false, 2, null);
                KeyboardOptions keyboardOptions6 = new KeyboardOptions(0, (Boolean) null, KeyboardType.INSTANCE.m9088getPhonePjHm6EE(), 0, (PlatformImeOptions) null, (Boolean) null, (LocaleList) null, 123, (DefaultConstructorMarker) null);
                PhoneNumberVisualTransformation phoneNumberVisualTransformation4 = new PhoneNumberVisualTransformation();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1191153840, "CC(remember):EditContactInfoView.kt#9igjgp");
                zChanged3 = composerStartRestartGroup.changed(stateCollectAsState8) | composerStartRestartGroup.changedInstance(vm) | composerStartRestartGroup.changed(stateCollectAsState9);
                objRememberedValue6 = composerStartRestartGroup.rememberedValue();
                if (!zChanged3) {
                    objRememberedValue6 = new Function1() { // from class: com.cccis.cccone.views.myAccount.view.edit.EditContactInfoViewKt$$ExternalSyntheticLambda7
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return EditContactInfoViewKt.ContactInformationForm$lambda$10$4$0$0(vm, stateCollectAsState8, stateCollectAsState9, (String) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
                } else {
                    objRememberedValue6 = new Function1() { // from class: com.cccis.cccone.views.myAccount.view.edit.EditContactInfoViewKt$$ExternalSyntheticLambda7
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return EditContactInfoViewKt.ContactInformationForm$lambda$10$4$0$0(vm, stateCollectAsState8, stateCollectAsState9, (String) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                boolean z6 = false;
                CCCMaterialTextFieldKt.CCCMaterialTextField(modifierWeight$default5, "Alternative Phone", value15, (Function1) objRememberedValue6, invalidErrorText15, maxLength11, isRequired15, false, false, isInvalid15, null, phoneNumberVisualTransformation4, null, keyboardOptions6, null, null, null, composerStartRestartGroup, 48, 3072, 120192);
                SpacerKt.Spacer(SizeKt.m2095width3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(12.0f)), composerStartRestartGroup, 6);
                String value16 = ContactInformationForm$lambda$8(stateCollectAsState9).getValue();
                boolean isRequired16 = ContactInformationForm$lambda$8(stateCollectAsState9).getIsRequired();
                boolean isInvalid16 = ContactInformationForm$lambda$8(stateCollectAsState9).getIsInvalid();
                String invalidErrorText16 = ContactInformationForm$lambda$8(stateCollectAsState9).getInvalidErrorText();
                Modifier modifierM2095width3ABfNKs7 = SizeKt.m2095width3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(155.0f));
                if (ContactInformationForm$lambda$7(stateCollectAsState8).getValue().length() > 0) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1191201123, "CC(remember):EditContactInfoView.kt#9igjgp");
                objRememberedValue7 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue7 = new Function1() { // from class: com.cccis.cccone.views.myAccount.view.edit.EditContactInfoViewKt$$ExternalSyntheticLambda8
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return EditContactInfoViewKt.ContactInformationForm$lambda$10$4$1$0((String) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue7);
                }
                Function1 function5 = (Function1) objRememberedValue7;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1191206172, "CC(remember):EditContactInfoView.kt#9igjgp");
                if (i4 != 32) {
                    if ((i3 & 64) != 0) {
                        delegate = editMyAccountDelegate;
                        if (composerStartRestartGroup.changedInstance(delegate)) {
                        }
                    } else {
                        delegate = editMyAccountDelegate;
                    }
                    zChangedInstance3 = z6 | composerStartRestartGroup.changedInstance(vm) | composerStartRestartGroup.changed(stateCollectAsState9);
                    objRememberedValue8 = composerStartRestartGroup.rememberedValue();
                    if (!zChangedInstance3) {
                        objRememberedValue8 = new Function0() { // from class: com.cccis.cccone.views.myAccount.view.edit.EditContactInfoViewKt$$ExternalSyntheticLambda9
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return EditContactInfoViewKt.ContactInformationForm$lambda$10$4$2$0(delegate, vm, stateCollectAsState9);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue8);
                    } else {
                        objRememberedValue8 = new Function0() { // from class: com.cccis.cccone.views.myAccount.view.edit.EditContactInfoViewKt$$ExternalSyntheticLambda9
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return EditContactInfoViewKt.ContactInformationForm$lambda$10$4$2$0(delegate, vm, stateCollectAsState9);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue8);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    CCCMaterialDropDownViewKt.CCCMaterialDropDownView(modifierM2095width3ABfNKs7, "Phone Type", value16, function5, isInvalid16, invalidErrorText16, isRequired16, z4, (Function0) objRememberedValue8, null, composerStartRestartGroup, 3126, 512);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    composerStartRestartGroup.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    SpacerKt.Spacer(SizeKt.m2076height3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(15.0f)), composerStartRestartGroup, 6);
                    String value17 = ContactInformationForm$lambda$9(stateCollectAsState10).getValue();
                    KeyboardOptions keyboardOptionsM2431copyINvB4aQ$default6 = KeyboardOptions.m2431copyINvB4aQ$default(KeyboardOptions.INSTANCE.getDefault(), 0, (Boolean) null, KeyboardType.INSTANCE.m9084getEmailPjHm6EE(), 0, (PlatformImeOptions) null, (Boolean) null, (LocaleList) null, 123, (Object) null);
                    List<ITextInputFilter> list6 = TextInputFilters.INSTANCE.getDefault();
                    int maxLength12 = ContactInformationForm$lambda$9(stateCollectAsState10).getMaxLength();
                    boolean isRequired17 = ContactInformationForm$lambda$9(stateCollectAsState10).getIsRequired();
                    boolean isInvalid17 = ContactInformationForm$lambda$9(stateCollectAsState10).getIsInvalid();
                    String invalidErrorText17 = ContactInformationForm$lambda$9(stateCollectAsState10).getInvalidErrorText();
                    Modifier modifierFillMaxWidth$default10 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -74707007, "CC(remember):EditContactInfoView.kt#9igjgp");
                    zChanged4 = composerStartRestartGroup.changed(stateCollectAsState10) | composerStartRestartGroup.changedInstance(vm);
                    objRememberedValue9 = composerStartRestartGroup.rememberedValue();
                    if (!zChanged4) {
                        objRememberedValue9 = new Function1() { // from class: com.cccis.cccone.views.myAccount.view.edit.EditContactInfoViewKt$$ExternalSyntheticLambda10
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return EditContactInfoViewKt.ContactInformationForm$lambda$10$5$0(vm, stateCollectAsState10, (String) obj);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue9);
                    } else {
                        objRememberedValue9 = new Function1() { // from class: com.cccis.cccone.views.myAccount.view.edit.EditContactInfoViewKt$$ExternalSyntheticLambda10
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return EditContactInfoViewKt.ContactInformationForm$lambda$10$5$0(vm, stateCollectAsState10, (String) obj);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue9);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    CCCMaterialTextFieldKt.CCCMaterialTextField(modifierFillMaxWidth$default10, "Email Address", value17, (Function1) objRememberedValue9, invalidErrorText17, maxLength12, isRequired17, false, false, isInvalid17, list6, null, null, keyboardOptionsM2431copyINvB4aQ$default6, null, null, null, composerStartRestartGroup, 54, 0, 121216);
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
                } else {
                    delegate = editMyAccountDelegate;
                }
                z6 = true;
                zChangedInstance3 = z6 | composerStartRestartGroup.changedInstance(vm) | composerStartRestartGroup.changed(stateCollectAsState9);
                objRememberedValue8 = composerStartRestartGroup.rememberedValue();
                if (!zChangedInstance3) {
                    objRememberedValue8 = new Function0() { // from class: com.cccis.cccone.views.myAccount.view.edit.EditContactInfoViewKt$$ExternalSyntheticLambda9
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return EditContactInfoViewKt.ContactInformationForm$lambda$10$4$2$0(delegate, vm, stateCollectAsState9);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue8);
                } else {
                    objRememberedValue8 = new Function0() { // from class: com.cccis.cccone.views.myAccount.view.edit.EditContactInfoViewKt$$ExternalSyntheticLambda9
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return EditContactInfoViewKt.ContactInformationForm$lambda$10$4$2$0(delegate, vm, stateCollectAsState9);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue8);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                CCCMaterialDropDownViewKt.CCCMaterialDropDownView(modifierM2095width3ABfNKs7, "Phone Type", value16, function5, isInvalid16, invalidErrorText16, isRequired16, z4, (Function0) objRememberedValue8, null, composerStartRestartGroup, 3126, 512);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composerStartRestartGroup.endNode();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                SpacerKt.Spacer(SizeKt.m2076height3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(15.0f)), composerStartRestartGroup, 6);
                String value18 = ContactInformationForm$lambda$9(stateCollectAsState10).getValue();
                KeyboardOptions keyboardOptionsM2431copyINvB4aQ$default7 = KeyboardOptions.m2431copyINvB4aQ$default(KeyboardOptions.INSTANCE.getDefault(), 0, (Boolean) null, KeyboardType.INSTANCE.m9084getEmailPjHm6EE(), 0, (PlatformImeOptions) null, (Boolean) null, (LocaleList) null, 123, (Object) null);
                List<ITextInputFilter> list7 = TextInputFilters.INSTANCE.getDefault();
                int maxLength13 = ContactInformationForm$lambda$9(stateCollectAsState10).getMaxLength();
                boolean isRequired18 = ContactInformationForm$lambda$9(stateCollectAsState10).getIsRequired();
                boolean isInvalid18 = ContactInformationForm$lambda$9(stateCollectAsState10).getIsInvalid();
                String invalidErrorText18 = ContactInformationForm$lambda$9(stateCollectAsState10).getInvalidErrorText();
                Modifier modifierFillMaxWidth$default11 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -74707007, "CC(remember):EditContactInfoView.kt#9igjgp");
                zChanged4 = composerStartRestartGroup.changed(stateCollectAsState10) | composerStartRestartGroup.changedInstance(vm);
                objRememberedValue9 = composerStartRestartGroup.rememberedValue();
                if (!zChanged4) {
                    objRememberedValue9 = new Function1() { // from class: com.cccis.cccone.views.myAccount.view.edit.EditContactInfoViewKt$$ExternalSyntheticLambda10
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return EditContactInfoViewKt.ContactInformationForm$lambda$10$5$0(vm, stateCollectAsState10, (String) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue9);
                } else {
                    objRememberedValue9 = new Function1() { // from class: com.cccis.cccone.views.myAccount.view.edit.EditContactInfoViewKt$$ExternalSyntheticLambda10
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return EditContactInfoViewKt.ContactInformationForm$lambda$10$5$0(vm, stateCollectAsState10, (String) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue9);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                CCCMaterialTextFieldKt.CCCMaterialTextField(modifierFillMaxWidth$default11, "Email Address", value18, (Function1) objRememberedValue9, invalidErrorText18, maxLength13, isRequired18, false, false, isInvalid18, list7, null, null, keyboardOptionsM2431copyINvB4aQ$default7, null, null, null, composerStartRestartGroup, 54, 0, 121216);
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
            } else {
                editMyAccountDelegate2 = editMyAccountDelegate;
            }
            z = true;
            zChangedInstance = z | composerStartRestartGroup.changedInstance(vm) | composerStartRestartGroup.changed(stateCollectAsState4);
            objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (!zChangedInstance) {
                objRememberedValue = new Function0() { // from class: com.cccis.cccone.views.myAccount.view.edit.EditContactInfoViewKt$$ExternalSyntheticLambda15
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return EditContactInfoViewKt.ContactInformationForm$lambda$10$2$2$0(editMyAccountDelegate2, vm, stateCollectAsState4);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            } else {
                objRememberedValue = new Function0() { // from class: com.cccis.cccone.views.myAccount.view.edit.EditContactInfoViewKt$$ExternalSyntheticLambda15
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return EditContactInfoViewKt.ContactInformationForm$lambda$10$2$2$0(editMyAccountDelegate2, vm, stateCollectAsState4);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            CCCMaterialDropDownViewKt.CCCMaterialDropDownView(modifierM2095width3ABfNKs, "State", value4, function1, isInvalid4, invalidErrorText4, isRequired4, false, (Function0) objRememberedValue, null, composerStartRestartGroup, 3126, 640);
            SpacerKt.Spacer(SizeKt.m2095width3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(8.0f)), composerStartRestartGroup, 6);
            String value19 = ContactInformationForm$lambda$4(stateCollectAsState5).getValue();
            int maxLength14 = ContactInformationForm$lambda$4(stateCollectAsState5).getMaxLength();
            boolean isRequired19 = ContactInformationForm$lambda$4(stateCollectAsState5).getIsRequired();
            boolean isInvalid19 = ContactInformationForm$lambda$4(stateCollectAsState5).getIsInvalid();
            String invalidErrorText19 = ContactInformationForm$lambda$4(stateCollectAsState5).getInvalidErrorText();
            Modifier modifierM2095width3ABfNKs8 = SizeKt.m2095width3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(78.0f));
            KeyboardOptions keyboardOptions7 = new KeyboardOptions(0, (Boolean) null, KeyboardType.INSTANCE.m9085getNumberPjHm6EE(), 0, (PlatformImeOptions) null, (Boolean) null, (LocaleList) null, 123, (DefaultConstructorMarker) null);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -147440287, "CC(remember):EditContactInfoView.kt#9igjgp");
            zChanged = composerStartRestartGroup.changed(stateCollectAsState5) | composerStartRestartGroup.changedInstance(vm);
            objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (!zChanged) {
                objRememberedValue2 = new Function1() { // from class: com.cccis.cccone.views.myAccount.view.edit.EditContactInfoViewKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return EditContactInfoViewKt.ContactInformationForm$lambda$10$2$3$0(vm, stateCollectAsState5, (String) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            } else {
                objRememberedValue2 = new Function1() { // from class: com.cccis.cccone.views.myAccount.view.edit.EditContactInfoViewKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return EditContactInfoViewKt.ContactInformationForm$lambda$10$2$3$0(vm, stateCollectAsState5, (String) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            CCCMaterialTextFieldKt.CCCMaterialTextField(modifierM2095width3ABfNKs8, "Zip", value19, (Function1) objRememberedValue2, invalidErrorText19, maxLength14, isRequired19, false, false, isInvalid19, null, null, null, keyboardOptions7, null, null, null, composerStartRestartGroup, 54, 3072, 122240);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composerStartRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            SpacerKt.Spacer(SizeKt.m2076height3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(15.0f)), composerStartRestartGroup, 6);
            Modifier modifierFillMaxWidth$default12 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy6 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), Alignment.INSTANCE.getTop(), composerStartRestartGroup, 0);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode7 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap7 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier7 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierFillMaxWidth$default12);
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
            Updater.m5697setimpl(composerM5689constructorimpl7, measurePolicyRowMeasurePolicy6, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5697setimpl(composerM5689constructorimpl7, currentCompositionLocalMap7, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m5693initimpl(composerM5689constructorimpl7, Integer.valueOf(iHashCode7), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m5695reconcileimpl(composerM5689constructorimpl7, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m5697setimpl(composerM5689constructorimpl7, modifierMaterializeModifier7, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance6 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 855077051, "C165@7103L894,189@8392L711,162@6963L2228,208@9204L40,212@9395L2,218@9712L285,209@9257L754:EditContactInfoView.kt#ro58a1");
            String value110 = ContactInformationForm$lambda$5(stateCollectAsState6).getValue();
            int maxLength15 = ContactInformationForm$lambda$5(stateCollectAsState6).getMaxLength();
            boolean isRequired110 = ContactInformationForm$lambda$5(stateCollectAsState6).getIsRequired();
            boolean isInvalid110 = ContactInformationForm$lambda$5(stateCollectAsState6).getIsInvalid();
            String invalidErrorText110 = ContactInformationForm$lambda$5(stateCollectAsState6).getInvalidErrorText();
            Modifier modifierWeight$default6 = RowScope.weight$default(rowScopeInstance6, Modifier.INSTANCE, 1.0f, false, 2, null);
            KeyboardOptions keyboardOptions8 = new KeyboardOptions(0, (Boolean) null, KeyboardType.INSTANCE.m9088getPhonePjHm6EE(), 0, (PlatformImeOptions) null, (Boolean) null, (LocaleList) null, 123, (DefaultConstructorMarker) null);
            PhoneNumberVisualTransformation phoneNumberVisualTransformation5 = new PhoneNumberVisualTransformation();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1551606110, "CC(remember):EditContactInfoView.kt#9igjgp");
            zChanged2 = composerStartRestartGroup.changed(stateCollectAsState6) | composerStartRestartGroup.changedInstance(vm) | composerStartRestartGroup.changed(stateCollectAsState7);
            objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (!zChanged2) {
                objRememberedValue3 = new Function1() { // from class: com.cccis.cccone.views.myAccount.view.edit.EditContactInfoViewKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return EditContactInfoViewKt.ContactInformationForm$lambda$10$3$0$0(vm, stateCollectAsState6, stateCollectAsState7, (String) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            } else {
                objRememberedValue3 = new Function1() { // from class: com.cccis.cccone.views.myAccount.view.edit.EditContactInfoViewKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return EditContactInfoViewKt.ContactInformationForm$lambda$10$3$0$0(vm, stateCollectAsState6, stateCollectAsState7, (String) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            CCCMaterialTextFieldKt.CCCMaterialTextField(modifierWeight$default6, "Primary Phone", value110, (Function1) objRememberedValue3, invalidErrorText110, maxLength15, isRequired110, false, false, isInvalid110, null, phoneNumberVisualTransformation5, ComposableLambdaKt.rememberComposableLambda(1800668265, true, new Function2() { // from class: com.cccis.cccone.views.myAccount.view.edit.EditContactInfoViewKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return EditContactInfoViewKt.ContactInformationForm$lambda$10$3$1(editMyAccountDelegate, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composerStartRestartGroup, 54), keyboardOptions8, null, null, null, composerStartRestartGroup, 48, 3456, 116096);
            SpacerKt.Spacer(SizeKt.m2095width3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(12.0f)), composerStartRestartGroup, 6);
            String value111 = ContactInformationForm$lambda$6(stateCollectAsState7).getValue();
            boolean isRequired111 = ContactInformationForm$lambda$6(stateCollectAsState7).getIsRequired();
            boolean isInvalid111 = ContactInformationForm$lambda$6(stateCollectAsState7).getIsInvalid();
            String invalidErrorText111 = ContactInformationForm$lambda$6(stateCollectAsState7).getInvalidErrorText();
            Modifier modifierM2095width3ABfNKs9 = SizeKt.m2095width3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(155.0f));
            if (ContactInformationForm$lambda$5(stateCollectAsState6).getValue().length() > 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1551678562, "CC(remember):EditContactInfoView.kt#9igjgp");
            objRememberedValue4 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue4 = new Function1() { // from class: com.cccis.cccone.views.myAccount.view.edit.EditContactInfoViewKt$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return EditContactInfoViewKt.ContactInformationForm$lambda$10$3$2$0((String) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
            }
            Function1 function6 = (Function1) objRememberedValue4;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1551688989, "CC(remember):EditContactInfoView.kt#9igjgp");
            if (i4 != 32) {
                z3 = true;
            } else {
                z3 = true;
            }
            zChangedInstance2 = z3 | composerStartRestartGroup.changedInstance(vm) | composerStartRestartGroup.changed(stateCollectAsState7);
            objRememberedValue5 = composerStartRestartGroup.rememberedValue();
            if (!zChangedInstance2) {
                objRememberedValue5 = new Function0() { // from class: com.cccis.cccone.views.myAccount.view.edit.EditContactInfoViewKt$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return EditContactInfoViewKt.ContactInformationForm$lambda$10$3$3$0(editMyAccountDelegate, vm, stateCollectAsState7);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
            } else {
                objRememberedValue5 = new Function0() { // from class: com.cccis.cccone.views.myAccount.view.edit.EditContactInfoViewKt$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return EditContactInfoViewKt.ContactInformationForm$lambda$10$3$3$0(editMyAccountDelegate, vm, stateCollectAsState7);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            CCCMaterialDropDownViewKt.CCCMaterialDropDownView(modifierM2095width3ABfNKs9, "Phone Type", value111, function6, isInvalid111, invalidErrorText111, isRequired111, z2, (Function0) objRememberedValue5, null, composerStartRestartGroup, 3126, 512);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composerStartRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            SpacerKt.Spacer(SizeKt.m2076height3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(15.0f)), composerStartRestartGroup, 6);
            Modifier modifierFillMaxWidth$default13 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy7 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), Alignment.INSTANCE.getTop(), composerStartRestartGroup, 0);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode8 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap8 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier8 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierFillMaxWidth$default13);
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
            Updater.m5697setimpl(composerM5689constructorimpl8, measurePolicyRowMeasurePolicy7, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5697setimpl(composerM5689constructorimpl8, currentCompositionLocalMap8, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m5693initimpl(composerM5689constructorimpl8, Integer.valueOf(iHashCode8), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m5695reconcileimpl(composerM5689constructorimpl8, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m5697setimpl(composerM5689constructorimpl8, modifierMaterializeModifier8, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance7 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1729261842, "C239@10508L911,232@10136L1505,261@11654L40,269@12014L2,272@12163L283,263@11708L752:EditContactInfoView.kt#ro58a1");
            String value112 = ContactInformationForm$lambda$7(stateCollectAsState8).getValue();
            int maxLength16 = ContactInformationForm$lambda$7(stateCollectAsState8).getMaxLength();
            boolean isRequired112 = ContactInformationForm$lambda$7(stateCollectAsState8).getIsRequired();
            boolean isInvalid112 = ContactInformationForm$lambda$7(stateCollectAsState8).getIsInvalid();
            String invalidErrorText112 = ContactInformationForm$lambda$7(stateCollectAsState8).getInvalidErrorText();
            Modifier modifierWeight$default7 = RowScope.weight$default(rowScopeInstance7, Modifier.INSTANCE, 1.0f, false, 2, null);
            KeyboardOptions keyboardOptions9 = new KeyboardOptions(0, (Boolean) null, KeyboardType.INSTANCE.m9088getPhonePjHm6EE(), 0, (PlatformImeOptions) null, (Boolean) null, (LocaleList) null, 123, (DefaultConstructorMarker) null);
            PhoneNumberVisualTransformation phoneNumberVisualTransformation6 = new PhoneNumberVisualTransformation();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1191153840, "CC(remember):EditContactInfoView.kt#9igjgp");
            zChanged3 = composerStartRestartGroup.changed(stateCollectAsState8) | composerStartRestartGroup.changedInstance(vm) | composerStartRestartGroup.changed(stateCollectAsState9);
            objRememberedValue6 = composerStartRestartGroup.rememberedValue();
            if (!zChanged3) {
                objRememberedValue6 = new Function1() { // from class: com.cccis.cccone.views.myAccount.view.edit.EditContactInfoViewKt$$ExternalSyntheticLambda7
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return EditContactInfoViewKt.ContactInformationForm$lambda$10$4$0$0(vm, stateCollectAsState8, stateCollectAsState9, (String) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
            } else {
                objRememberedValue6 = new Function1() { // from class: com.cccis.cccone.views.myAccount.view.edit.EditContactInfoViewKt$$ExternalSyntheticLambda7
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return EditContactInfoViewKt.ContactInformationForm$lambda$10$4$0$0(vm, stateCollectAsState8, stateCollectAsState9, (String) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            boolean z7 = false;
            CCCMaterialTextFieldKt.CCCMaterialTextField(modifierWeight$default7, "Alternative Phone", value112, (Function1) objRememberedValue6, invalidErrorText112, maxLength16, isRequired112, false, false, isInvalid112, null, phoneNumberVisualTransformation6, null, keyboardOptions9, null, null, null, composerStartRestartGroup, 48, 3072, 120192);
            SpacerKt.Spacer(SizeKt.m2095width3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(12.0f)), composerStartRestartGroup, 6);
            String value113 = ContactInformationForm$lambda$8(stateCollectAsState9).getValue();
            boolean isRequired113 = ContactInformationForm$lambda$8(stateCollectAsState9).getIsRequired();
            boolean isInvalid113 = ContactInformationForm$lambda$8(stateCollectAsState9).getIsInvalid();
            String invalidErrorText113 = ContactInformationForm$lambda$8(stateCollectAsState9).getInvalidErrorText();
            Modifier modifierM2095width3ABfNKs10 = SizeKt.m2095width3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(155.0f));
            if (ContactInformationForm$lambda$7(stateCollectAsState8).getValue().length() > 0) {
                z4 = true;
            } else {
                z4 = false;
            }
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1191201123, "CC(remember):EditContactInfoView.kt#9igjgp");
            objRememberedValue7 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue7 = new Function1() { // from class: com.cccis.cccone.views.myAccount.view.edit.EditContactInfoViewKt$$ExternalSyntheticLambda8
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return EditContactInfoViewKt.ContactInformationForm$lambda$10$4$1$0((String) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue7);
            }
            Function1 function7 = (Function1) objRememberedValue7;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1191206172, "CC(remember):EditContactInfoView.kt#9igjgp");
            if (i4 != 32) {
                if ((i3 & 64) != 0) {
                    delegate = editMyAccountDelegate;
                    if (composerStartRestartGroup.changedInstance(delegate)) {
                    }
                } else {
                    delegate = editMyAccountDelegate;
                }
                zChangedInstance3 = z7 | composerStartRestartGroup.changedInstance(vm) | composerStartRestartGroup.changed(stateCollectAsState9);
                objRememberedValue8 = composerStartRestartGroup.rememberedValue();
                if (!zChangedInstance3) {
                    objRememberedValue8 = new Function0() { // from class: com.cccis.cccone.views.myAccount.view.edit.EditContactInfoViewKt$$ExternalSyntheticLambda9
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return EditContactInfoViewKt.ContactInformationForm$lambda$10$4$2$0(delegate, vm, stateCollectAsState9);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue8);
                } else {
                    objRememberedValue8 = new Function0() { // from class: com.cccis.cccone.views.myAccount.view.edit.EditContactInfoViewKt$$ExternalSyntheticLambda9
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return EditContactInfoViewKt.ContactInformationForm$lambda$10$4$2$0(delegate, vm, stateCollectAsState9);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue8);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                CCCMaterialDropDownViewKt.CCCMaterialDropDownView(modifierM2095width3ABfNKs10, "Phone Type", value113, function7, isInvalid113, invalidErrorText113, isRequired113, z4, (Function0) objRememberedValue8, null, composerStartRestartGroup, 3126, 512);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composerStartRestartGroup.endNode();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                SpacerKt.Spacer(SizeKt.m2076height3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(15.0f)), composerStartRestartGroup, 6);
                String value114 = ContactInformationForm$lambda$9(stateCollectAsState10).getValue();
                KeyboardOptions keyboardOptionsM2431copyINvB4aQ$default8 = KeyboardOptions.m2431copyINvB4aQ$default(KeyboardOptions.INSTANCE.getDefault(), 0, (Boolean) null, KeyboardType.INSTANCE.m9084getEmailPjHm6EE(), 0, (PlatformImeOptions) null, (Boolean) null, (LocaleList) null, 123, (Object) null);
                List<ITextInputFilter> list8 = TextInputFilters.INSTANCE.getDefault();
                int maxLength17 = ContactInformationForm$lambda$9(stateCollectAsState10).getMaxLength();
                boolean isRequired114 = ContactInformationForm$lambda$9(stateCollectAsState10).getIsRequired();
                boolean isInvalid114 = ContactInformationForm$lambda$9(stateCollectAsState10).getIsInvalid();
                String invalidErrorText114 = ContactInformationForm$lambda$9(stateCollectAsState10).getInvalidErrorText();
                Modifier modifierFillMaxWidth$default14 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -74707007, "CC(remember):EditContactInfoView.kt#9igjgp");
                zChanged4 = composerStartRestartGroup.changed(stateCollectAsState10) | composerStartRestartGroup.changedInstance(vm);
                objRememberedValue9 = composerStartRestartGroup.rememberedValue();
                if (!zChanged4) {
                    objRememberedValue9 = new Function1() { // from class: com.cccis.cccone.views.myAccount.view.edit.EditContactInfoViewKt$$ExternalSyntheticLambda10
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return EditContactInfoViewKt.ContactInformationForm$lambda$10$5$0(vm, stateCollectAsState10, (String) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue9);
                } else {
                    objRememberedValue9 = new Function1() { // from class: com.cccis.cccone.views.myAccount.view.edit.EditContactInfoViewKt$$ExternalSyntheticLambda10
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return EditContactInfoViewKt.ContactInformationForm$lambda$10$5$0(vm, stateCollectAsState10, (String) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue9);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                CCCMaterialTextFieldKt.CCCMaterialTextField(modifierFillMaxWidth$default14, "Email Address", value114, (Function1) objRememberedValue9, invalidErrorText114, maxLength17, isRequired114, false, false, isInvalid114, list8, null, null, keyboardOptionsM2431copyINvB4aQ$default8, null, null, null, composerStartRestartGroup, 54, 0, 121216);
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
            } else {
                delegate = editMyAccountDelegate;
            }
            z7 = true;
            zChangedInstance3 = z7 | composerStartRestartGroup.changedInstance(vm) | composerStartRestartGroup.changed(stateCollectAsState9);
            objRememberedValue8 = composerStartRestartGroup.rememberedValue();
            if (!zChangedInstance3) {
                objRememberedValue8 = new Function0() { // from class: com.cccis.cccone.views.myAccount.view.edit.EditContactInfoViewKt$$ExternalSyntheticLambda9
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return EditContactInfoViewKt.ContactInformationForm$lambda$10$4$2$0(delegate, vm, stateCollectAsState9);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue8);
            } else {
                objRememberedValue8 = new Function0() { // from class: com.cccis.cccone.views.myAccount.view.edit.EditContactInfoViewKt$$ExternalSyntheticLambda9
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return EditContactInfoViewKt.ContactInformationForm$lambda$10$4$2$0(delegate, vm, stateCollectAsState9);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue8);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            CCCMaterialDropDownViewKt.CCCMaterialDropDownView(modifierM2095width3ABfNKs10, "Phone Type", value113, function7, isInvalid113, invalidErrorText113, isRequired113, z4, (Function0) objRememberedValue8, null, composerStartRestartGroup, 3126, 512);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composerStartRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            SpacerKt.Spacer(SizeKt.m2076height3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(15.0f)), composerStartRestartGroup, 6);
            String value115 = ContactInformationForm$lambda$9(stateCollectAsState10).getValue();
            KeyboardOptions keyboardOptionsM2431copyINvB4aQ$default9 = KeyboardOptions.m2431copyINvB4aQ$default(KeyboardOptions.INSTANCE.getDefault(), 0, (Boolean) null, KeyboardType.INSTANCE.m9084getEmailPjHm6EE(), 0, (PlatformImeOptions) null, (Boolean) null, (LocaleList) null, 123, (Object) null);
            List<ITextInputFilter> list9 = TextInputFilters.INSTANCE.getDefault();
            int maxLength18 = ContactInformationForm$lambda$9(stateCollectAsState10).getMaxLength();
            boolean isRequired115 = ContactInformationForm$lambda$9(stateCollectAsState10).getIsRequired();
            boolean isInvalid115 = ContactInformationForm$lambda$9(stateCollectAsState10).getIsInvalid();
            String invalidErrorText115 = ContactInformationForm$lambda$9(stateCollectAsState10).getInvalidErrorText();
            Modifier modifierFillMaxWidth$default15 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -74707007, "CC(remember):EditContactInfoView.kt#9igjgp");
            zChanged4 = composerStartRestartGroup.changed(stateCollectAsState10) | composerStartRestartGroup.changedInstance(vm);
            objRememberedValue9 = composerStartRestartGroup.rememberedValue();
            if (!zChanged4) {
                objRememberedValue9 = new Function1() { // from class: com.cccis.cccone.views.myAccount.view.edit.EditContactInfoViewKt$$ExternalSyntheticLambda10
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return EditContactInfoViewKt.ContactInformationForm$lambda$10$5$0(vm, stateCollectAsState10, (String) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue9);
            } else {
                objRememberedValue9 = new Function1() { // from class: com.cccis.cccone.views.myAccount.view.edit.EditContactInfoViewKt$$ExternalSyntheticLambda10
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return EditContactInfoViewKt.ContactInformationForm$lambda$10$5$0(vm, stateCollectAsState10, (String) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue9);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            CCCMaterialTextFieldKt.CCCMaterialTextField(modifierFillMaxWidth$default15, "Email Address", value115, (Function1) objRememberedValue9, invalidErrorText115, maxLength18, isRequired115, false, false, isInvalid115, list9, null, null, keyboardOptionsM2431copyINvB4aQ$default9, null, null, null, composerStartRestartGroup, 54, 0, 121216);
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.myAccount.view.edit.EditContactInfoViewKt$$ExternalSyntheticLambda11
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return EditContactInfoViewKt.ContactInformationForm$lambda$11(vm, delegate, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ContactInformationForm$lambda$10$0$0(MyAccountEditViewModel myAccountEditViewModel, State state, String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        ContactInformationForm$lambda$0(state).setValue(text);
        myAccountEditViewModel.getContactInfo().getAddress().updateAddress1(TextFieldProperty.copy$default(ContactInformationForm$lambda$0(state), text, ContactInformationForm$lambda$0(state).getIsInvalid() ? Boolean.valueOf(!ContactInformationForm$lambda$0(state).validate()) : null, null, null, 12, null));
        Worker pendingWorker = myAccountEditViewModel.getPendingWorker();
        if (pendingWorker != null) {
            pendingWorker.setStreetAddress(text);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ContactInformationForm$lambda$10$1$0(MyAccountEditViewModel myAccountEditViewModel, State state, String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        myAccountEditViewModel.getContactInfo().getAddress().updateAddress2(TextFieldProperty.copy$default(ContactInformationForm$lambda$1(state), text, null, null, null, 14, null));
        Worker pendingWorker = myAccountEditViewModel.getPendingWorker();
        if (pendingWorker != null) {
            pendingWorker.setStreetAddress2(text);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ContactInformationForm$lambda$10$2$0$0(MyAccountEditViewModel myAccountEditViewModel, State state, String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        ContactInformationForm$lambda$2(state).setValue(text);
        myAccountEditViewModel.getContactInfo().getAddress().updateCity(TextFieldProperty.copy$default(ContactInformationForm$lambda$2(state), text, ContactInformationForm$lambda$2(state).getIsInvalid() ? Boolean.valueOf(!ContactInformationForm$lambda$2(state).validate()) : null, null, null, 12, null));
        Worker pendingWorker = myAccountEditViewModel.getPendingWorker();
        if (pendingWorker != null) {
            pendingWorker.setCity(text);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ContactInformationForm$lambda$10$2$1$0(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ContactInformationForm$lambda$10$2$2$0(EditMyAccountDelegate editMyAccountDelegate, MyAccountEditViewModel myAccountEditViewModel, State state) {
        editMyAccountDelegate.onDropDownClick(myAccountEditViewModel.getStates(), R.string.vehicleCardFieldState, ContactInformationForm$lambda$3(state).getValue(), EditMyAccountCurrentSelectedType.State);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ContactInformationForm$lambda$10$2$3$0(MyAccountEditViewModel myAccountEditViewModel, State state, String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        ContactInformationForm$lambda$4(state).setValue(text);
        myAccountEditViewModel.getContactInfo().getAddress().updateZip(TextFieldProperty.copy$default(ContactInformationForm$lambda$4(state), text, ContactInformationForm$lambda$4(state).getIsInvalid() ? Boolean.valueOf(!ContactInformationForm$lambda$4(state).validate()) : null, null, null, 12, null));
        Worker pendingWorker = myAccountEditViewModel.getPendingWorker();
        if (pendingWorker != null) {
            pendingWorker.setZip(text);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ContactInformationForm$lambda$10$3$0$0(MyAccountEditViewModel myAccountEditViewModel, State state, State state2, String text) throws IOException {
        Intrinsics.checkNotNullParameter(text, "text");
        String str = text;
        if (str.length() == 0) {
            ContactInformationForm$lambda$5(state).setRequired(myAccountEditViewModel.getContactInfo().getPrimaryPhone().getIsInitiallyRequired());
        }
        ContactInformationForm$lambda$5(state).setValue(text);
        myAccountEditViewModel.getContactInfo().getPrimaryPhone().updatePhoneNumber(text, ContactInformationForm$lambda$6(state2).getValue(), ContactInformationForm$lambda$5(state).getIsInvalid() ? Boolean.valueOf(!ContactInformationForm$lambda$5(state).validate()) : null, Boolean.valueOf(str.length() == 0 ? myAccountEditViewModel.getContactInfo().getPrimaryPhone().getIsInitiallyRequired() : true), true);
        Worker pendingWorker = myAccountEditViewModel.getPendingWorker();
        if (pendingWorker != null) {
            pendingWorker.setPhoneNumber(text);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ContactInformationForm$lambda$10$3$1(final EditMyAccountDelegate editMyAccountDelegate, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C190@8414L671:EditContactInfoView.kt#ro58a1");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1800668265, i, -1, "com.cccis.cccone.views.myAccount.view.edit.ContactInformationForm.<anonymous>.<anonymous>.<anonymous> (EditContactInfoView.kt:190)");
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
            ComposerKt.sourceInformationMarkerStart(composer, 431264506, "C199@8815L38,200@8893L43,196@8673L390:EditContactInfoView.kt#ro58a1");
            Modifier modifierM2090size3ABfNKs = SizeKt.m2090size3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(20.0f));
            ComposerKt.sourceInformationMarkerStart(composer, -1233010039, "CC(remember):EditContactInfoView.kt#9igjgp");
            boolean zChangedInstance = composer.changedInstance(editMyAccountDelegate);
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.cccis.cccone.views.myAccount.view.edit.EditContactInfoViewKt$$ExternalSyntheticLambda6
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return EditContactInfoViewKt.ContactInformationForm$lambda$10$3$1$0$0$0(editMyAccountDelegate);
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
    public static final Unit ContactInformationForm$lambda$10$3$1$0$0$0(EditMyAccountDelegate editMyAccountDelegate) {
        editMyAccountDelegate.onPrimaryPhoneInfoClick();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ContactInformationForm$lambda$10$3$2$0(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ContactInformationForm$lambda$10$3$3$0(EditMyAccountDelegate editMyAccountDelegate, MyAccountEditViewModel myAccountEditViewModel, State state) {
        editMyAccountDelegate.onDropDownClick(myAccountEditViewModel.getPhoneTypes(), R.string.phone_type, ContactInformationForm$lambda$6(state).getValue(), EditMyAccountCurrentSelectedType.PrimaryPhone);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ContactInformationForm$lambda$10$4$0$0(MyAccountEditViewModel myAccountEditViewModel, State state, State state2, String text) throws IOException {
        Intrinsics.checkNotNullParameter(text, "text");
        String str = text;
        if (str.length() == 0) {
            ContactInformationForm$lambda$7(state).setRequired(myAccountEditViewModel.getContactInfo().getAlternatePhone().getIsInitiallyRequired());
        }
        ContactInformationForm$lambda$7(state).setValue(text);
        myAccountEditViewModel.getContactInfo().getAlternatePhone().updatePhoneNumber(text, ContactInformationForm$lambda$8(state2).getValue(), ContactInformationForm$lambda$7(state).getIsInvalid() ? Boolean.valueOf(!ContactInformationForm$lambda$7(state).validate()) : null, Boolean.valueOf(str.length() == 0 ? myAccountEditViewModel.getContactInfo().getAlternatePhone().getIsInitiallyRequired() : true), true);
        Worker pendingWorker = myAccountEditViewModel.getPendingWorker();
        if (pendingWorker != null) {
            pendingWorker.setAlternativePhoneNumber(text);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ContactInformationForm$lambda$10$4$1$0(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ContactInformationForm$lambda$10$4$2$0(EditMyAccountDelegate editMyAccountDelegate, MyAccountEditViewModel myAccountEditViewModel, State state) {
        editMyAccountDelegate.onDropDownClick(myAccountEditViewModel.getPhoneTypes(), R.string.phone_type, ContactInformationForm$lambda$8(state).getValue(), EditMyAccountCurrentSelectedType.AlterPhone);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ContactInformationForm$lambda$10$5$0(MyAccountEditViewModel myAccountEditViewModel, State state, String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        ContactInformationForm$lambda$9(state).setValue(text);
        myAccountEditViewModel.getContactInfo().updateEmail(TextFieldProperty.copy$default(ContactInformationForm$lambda$9(state), text, ContactInformationForm$lambda$9(state).getIsInvalid() ? Boolean.valueOf(!ContactInformationForm$lambda$9(state).validate()) : null, null, null, 12, null));
        Worker pendingWorker = myAccountEditViewModel.getPendingWorker();
        if (pendingWorker != null) {
            pendingWorker.setEmail(text);
        }
        return Unit.INSTANCE;
    }

    private static final TextFieldProperty<String> ContactInformationForm$lambda$0(State<TextFieldProperty<String>> state) {
        return state.getValue();
    }

    private static final TextFieldProperty<String> ContactInformationForm$lambda$1(State<TextFieldProperty<String>> state) {
        return state.getValue();
    }

    private static final TextFieldProperty<String> ContactInformationForm$lambda$2(State<TextFieldProperty<String>> state) {
        return state.getValue();
    }

    private static final TextFieldProperty<String> ContactInformationForm$lambda$3(State<TextFieldProperty<String>> state) {
        return state.getValue();
    }

    private static final TextFieldProperty<String> ContactInformationForm$lambda$4(State<TextFieldProperty<String>> state) {
        return state.getValue();
    }

    private static final TextFieldProperty<String> ContactInformationForm$lambda$5(State<TextFieldProperty<String>> state) {
        return state.getValue();
    }

    private static final TextFieldProperty<String> ContactInformationForm$lambda$6(State<TextFieldProperty<String>> state) {
        return state.getValue();
    }

    private static final TextFieldProperty<String> ContactInformationForm$lambda$7(State<TextFieldProperty<String>> state) {
        return state.getValue();
    }

    private static final TextFieldProperty<String> ContactInformationForm$lambda$8(State<TextFieldProperty<String>> state) {
        return state.getValue();
    }

    private static final TextFieldProperty<String> ContactInformationForm$lambda$9(State<TextFieldProperty<String>> state) {
        return state.getValue();
    }
}
