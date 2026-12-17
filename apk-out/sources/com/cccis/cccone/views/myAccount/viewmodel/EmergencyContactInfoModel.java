package com.cccis.cccone.views.myAccount.viewmodel;

import com.cccis.cccone.app.AppViewModel;
import com.cccis.cccone.app.ui.compose.component.TextFieldProperty;
import com.cccis.cccone.p002domainobjects.ContactPhoneType;
import com.cccis.cccone.p002domainobjects.worker.EmergencyContactRelationshipType;
import com.cccis.cccone.p002domainobjects.worker.Worker;
import com.cccis.cccone.views.myAccount.util.RequiredFieldUtil;
import com.cccis.cccone.views.myAccount.view.edit.EditMyAccountCurrentSelectedType;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: EmergencyContactInfoModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001BC\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0014\u0010\"\u001a\u00020#2\f\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005J\u0016\u0010%\u001a\u00020#2\f\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u0002J\u0016\u0010&\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010'\u001a\u00020(J\u0006\u0010)\u001a\u00020*J\u000e\u0010+\u001a\u00020#2\u0006\u0010,\u001a\u00020\u0006J\u000e\u0010-\u001a\u00020#2\u0006\u0010.\u001a\u00020\u0006J\u000e\u0010/\u001a\u00020#2\u0006\u0010.\u001a\u00020\u0006R \u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R \u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u000e\"\u0004\b\u0012\u0010\u0010R\u001a\u0010\b\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001a\u0010\n\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0014\"\u0004\b\u0018\u0010\u0016R\u001a\u0010\u0019\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u001d\u0010\u001b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u001c8F¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001eR\u001a\u0010\u001f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u001d\u0010 \u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u001c8F¢\u0006\u0006\u001a\u0004\b!\u0010\u001e¨\u00060"}, d2 = {"Lcom/cccis/cccone/views/myAccount/viewmodel/EmergencyContactInfoModel;", "", "appVM", "Lcom/cccis/cccone/app/AppViewModel;", "name", "Lcom/cccis/cccone/app/ui/compose/component/TextFieldProperty;", "", "relationshipType", "primaryPhone", "Lcom/cccis/cccone/views/myAccount/viewmodel/PhoneModel;", "alternatePhone", "<init>", "(Lcom/cccis/cccone/app/AppViewModel;Lcom/cccis/cccone/app/ui/compose/component/TextFieldProperty;Lcom/cccis/cccone/app/ui/compose/component/TextFieldProperty;Lcom/cccis/cccone/views/myAccount/viewmodel/PhoneModel;Lcom/cccis/cccone/views/myAccount/viewmodel/PhoneModel;)V", "getName", "()Lcom/cccis/cccone/app/ui/compose/component/TextFieldProperty;", "setName", "(Lcom/cccis/cccone/app/ui/compose/component/TextFieldProperty;)V", "getRelationshipType", "setRelationshipType", "getPrimaryPhone", "()Lcom/cccis/cccone/views/myAccount/viewmodel/PhoneModel;", "setPrimaryPhone", "(Lcom/cccis/cccone/views/myAccount/viewmodel/PhoneModel;)V", "getAlternatePhone", "setAlternatePhone", "_nameFlow", "Lkotlinx/coroutines/flow/MutableStateFlow;", "nameFlow", "Lkotlinx/coroutines/flow/StateFlow;", "getNameFlow", "()Lkotlinx/coroutines/flow/StateFlow;", "_relationshipTypeFlow", "relationshipTypeFlow", "getRelationshipTypeFlow", "updateName", "", "newCopy", "updateRelationType", "update", "worker", "Lcom/cccis/cccone/domainobjects/worker/Worker;", "validate", "", "updateEmergencyRelationship", "relation", "updatePrimaryPhoneType", "type", "updateAlternatePhoneType", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class EmergencyContactInfoModel {
    public static final int $stable = 8;
    private MutableStateFlow<TextFieldProperty<String>> _nameFlow;
    private MutableStateFlow<TextFieldProperty<String>> _relationshipTypeFlow;
    private PhoneModel alternatePhone;
    private TextFieldProperty<String> name;
    private PhoneModel primaryPhone;
    private TextFieldProperty<String> relationshipType;

    public EmergencyContactInfoModel(AppViewModel appVM, TextFieldProperty<String> name, TextFieldProperty<String> relationshipType, PhoneModel primaryPhone, PhoneModel alternatePhone) {
        Intrinsics.checkNotNullParameter(appVM, "appVM");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(relationshipType, "relationshipType");
        Intrinsics.checkNotNullParameter(primaryPhone, "primaryPhone");
        Intrinsics.checkNotNullParameter(alternatePhone, "alternatePhone");
        this.name = name;
        this.relationshipType = relationshipType;
        this.primaryPhone = primaryPhone;
        this.alternatePhone = alternatePhone;
        this._nameFlow = StateFlowKt.MutableStateFlow(name);
        this._relationshipTypeFlow = StateFlowKt.MutableStateFlow(this.relationshipType);
    }

    public /* synthetic */ EmergencyContactInfoModel(AppViewModel appViewModel, TextFieldProperty textFieldProperty, TextFieldProperty textFieldProperty2, PhoneModel phoneModel, PhoneModel phoneModel2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(appViewModel, (i & 2) != 0 ? new TextFieldProperty("", false, RequiredFieldUtil.INSTANCE.isEmployeeFieldRequired(appViewModel, "emergencyContact"), 70, null, false, null, 114, null) : textFieldProperty, (i & 4) != 0 ? new TextFieldProperty("", false, RequiredFieldUtil.INSTANCE.isEmployeeFieldRequired(appViewModel, "emergencyContactRelationship"), 0, null, false, null, 122, null) : textFieldProperty2, (i & 8) != 0 ? new PhoneModel(appViewModel, EditMyAccountCurrentSelectedType.EmergencyPrimaryPhone, null, "priEmergencyPhone", null, null, false, 116, null) : phoneModel, (i & 16) != 0 ? new PhoneModel(appViewModel, EditMyAccountCurrentSelectedType.EmergencyAlterPhone, null, null, null, null, false, 124, null) : phoneModel2);
    }

    public final TextFieldProperty<String> getName() {
        return this.name;
    }

    public final void setName(TextFieldProperty<String> textFieldProperty) {
        Intrinsics.checkNotNullParameter(textFieldProperty, "<set-?>");
        this.name = textFieldProperty;
    }

    public final TextFieldProperty<String> getRelationshipType() {
        return this.relationshipType;
    }

    public final void setRelationshipType(TextFieldProperty<String> textFieldProperty) {
        Intrinsics.checkNotNullParameter(textFieldProperty, "<set-?>");
        this.relationshipType = textFieldProperty;
    }

    public final PhoneModel getPrimaryPhone() {
        return this.primaryPhone;
    }

    public final void setPrimaryPhone(PhoneModel phoneModel) {
        Intrinsics.checkNotNullParameter(phoneModel, "<set-?>");
        this.primaryPhone = phoneModel;
    }

    public final PhoneModel getAlternatePhone() {
        return this.alternatePhone;
    }

    public final void setAlternatePhone(PhoneModel phoneModel) {
        Intrinsics.checkNotNullParameter(phoneModel, "<set-?>");
        this.alternatePhone = phoneModel;
    }

    public final StateFlow<TextFieldProperty<String>> getNameFlow() {
        return this._nameFlow;
    }

    public final StateFlow<TextFieldProperty<String>> getRelationshipTypeFlow() {
        return this._relationshipTypeFlow;
    }

    public final void updateName(TextFieldProperty<String> newCopy) {
        Intrinsics.checkNotNullParameter(newCopy, "newCopy");
        this.name = newCopy;
        this._nameFlow.setValue(newCopy);
    }

    private final void updateRelationType(TextFieldProperty<String> newCopy) {
        this.relationshipType = newCopy;
        this._relationshipTypeFlow.setValue(newCopy);
    }

    public final EmergencyContactInfoModel update(AppViewModel appVM, Worker worker) {
        String strName;
        String strName2;
        String strName3;
        Intrinsics.checkNotNullParameter(appVM, "appVM");
        Intrinsics.checkNotNullParameter(worker, "worker");
        TextFieldProperty<String> textFieldProperty = this.name;
        String emergencyContactName = worker.getEmergencyContactName();
        String str = "";
        updateName(TextFieldProperty.copy$default(textFieldProperty, emergencyContactName == null ? "" : emergencyContactName, null, null, null, 14, null));
        TextFieldProperty<String> textFieldProperty2 = this.relationshipType;
        EmergencyContactRelationshipType.Companion companion = EmergencyContactRelationshipType.INSTANCE;
        Integer emergencyContactRelationship = worker.getEmergencyContactRelationship();
        EmergencyContactRelationshipType emergencyContactRelationshipTypeFromValue = companion.fromValue(emergencyContactRelationship != null ? emergencyContactRelationship.intValue() : 0);
        updateRelationType(TextFieldProperty.copy$default(textFieldProperty2, (emergencyContactRelationshipTypeFromValue == null || (strName3 = emergencyContactRelationshipTypeFromValue.name()) == null) ? "" : strName3, null, null, null, 14, null));
        PhoneModel phoneModel = this.primaryPhone;
        String emergencyContactPrimaryPhone = worker.getEmergencyContactPrimaryPhone();
        if (emergencyContactPrimaryPhone == null) {
            emergencyContactPrimaryPhone = "";
        }
        ContactPhoneType.Companion companion2 = ContactPhoneType.INSTANCE;
        Integer emergencyContactPrimaryPhoneType = worker.getEmergencyContactPrimaryPhoneType();
        ContactPhoneType contactPhoneTypeFromInt = companion2.fromInt(emergencyContactPrimaryPhoneType != null ? emergencyContactPrimaryPhoneType.intValue() : 0);
        if (contactPhoneTypeFromInt == null || (strName = contactPhoneTypeFromInt.name()) == null) {
            strName = "";
        }
        PhoneModel phoneModelUpdate = phoneModel.update(appVM, emergencyContactPrimaryPhone, strName);
        this.primaryPhone = phoneModelUpdate;
        phoneModelUpdate.setPendingWorker(worker);
        PhoneModel phoneModel2 = this.alternatePhone;
        String emergencyContactSecondaryPhone = worker.getEmergencyContactSecondaryPhone();
        if (emergencyContactSecondaryPhone == null) {
            emergencyContactSecondaryPhone = "";
        }
        ContactPhoneType.Companion companion3 = ContactPhoneType.INSTANCE;
        Integer emergencyContactSecondaryPhoneType = worker.getEmergencyContactSecondaryPhoneType();
        ContactPhoneType contactPhoneTypeFromInt2 = companion3.fromInt(emergencyContactSecondaryPhoneType != null ? emergencyContactSecondaryPhoneType.intValue() : 0);
        if (contactPhoneTypeFromInt2 != null && (strName2 = contactPhoneTypeFromInt2.name()) != null) {
            str = strName2;
        }
        PhoneModel phoneModelUpdate2 = phoneModel2.update(appVM, emergencyContactSecondaryPhone, str);
        this.alternatePhone = phoneModelUpdate2;
        phoneModelUpdate2.setPendingWorker(worker);
        return this;
    }

    public final boolean validate() {
        TextFieldProperty<String> textFieldProperty = this.name;
        updateName(TextFieldProperty.copy$default(textFieldProperty, null, Boolean.valueOf(!textFieldProperty.validate()), null, null, 13, null));
        TextFieldProperty<String> textFieldProperty2 = this.relationshipType;
        updateRelationType(TextFieldProperty.copy$default(textFieldProperty2, null, Boolean.valueOf(!textFieldProperty2.validate()), null, null, 13, null));
        return !this.name.getIsInvalid() && !this.relationshipType.getIsInvalid() && this.primaryPhone.validate() && this.alternatePhone.validate();
    }

    public final void updateEmergencyRelationship(String relation) {
        Intrinsics.checkNotNullParameter(relation, "relation");
        updateRelationType(TextFieldProperty.copy$default(this.relationshipType, relation, false, null, null, 12, null));
    }

    public final void updatePrimaryPhoneType(String type) {
        Intrinsics.checkNotNullParameter(type, "type");
        PhoneModel phoneModel = this.primaryPhone;
        phoneModel.updatePhoneType(TextFieldProperty.copy$default(phoneModel.getPhoneType(), type, false, true, null, 8, null));
    }

    public final void updateAlternatePhoneType(String type) {
        Intrinsics.checkNotNullParameter(type, "type");
        PhoneModel phoneModel = this.alternatePhone;
        phoneModel.updatePhoneType(TextFieldProperty.copy$default(phoneModel.getPhoneType(), type, false, true, null, 8, null));
    }
}
