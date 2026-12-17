package com.cccis.cccone.views.myAccount.viewmodel;

import android.util.Patterns;
import com.cccis.cccone.app.AppViewModel;
import com.cccis.cccone.app.ui.compose.component.TextFieldProperty;
import com.cccis.cccone.p002domainobjects.ContactPhoneType;
import com.cccis.cccone.p002domainobjects.worker.Worker;
import com.cccis.cccone.views.myAccount.util.RequiredFieldUtil;
import com.cccis.cccone.views.myAccount.view.edit.EditMyAccountCurrentSelectedType;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: ContactInfoModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B=\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0014\u0010\"\u001a\u00020#2\f\u0010$\u001a\b\u0012\u0004\u0012\u00020\b0\u0007J\u0016\u0010%\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010&\u001a\u00020'J\u0006\u0010(\u001a\u00020)J\u000e\u0010*\u001a\u00020#2\u0006\u0010+\u001a\u00020\bJ\u000e\u0010,\u001a\u00020#2\u0006\u0010-\u001a\u00020\bJ\u000e\u0010.\u001a\u00020#2\u0006\u0010-\u001a\u00020\bR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u001a\u0010\u000b\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0017\"\u0004\b\u001b\u0010\u0019R\u001a\u0010\u001c\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u001dX\u0082\u000e¢\u0006\u0002\n\u0000R\u001d\u0010\u001e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u001f8F¢\u0006\u0006\u001a\u0004\b \u0010!¨\u0006/"}, d2 = {"Lcom/cccis/cccone/views/myAccount/viewmodel/ContactInfoModel;", "", "appVM", "Lcom/cccis/cccone/app/AppViewModel;", "address", "Lcom/cccis/cccone/views/myAccount/viewmodel/AddressModel;", "email", "Lcom/cccis/cccone/app/ui/compose/component/TextFieldProperty;", "", "primaryPhone", "Lcom/cccis/cccone/views/myAccount/viewmodel/PhoneModel;", "alternatePhone", "<init>", "(Lcom/cccis/cccone/app/AppViewModel;Lcom/cccis/cccone/views/myAccount/viewmodel/AddressModel;Lcom/cccis/cccone/app/ui/compose/component/TextFieldProperty;Lcom/cccis/cccone/views/myAccount/viewmodel/PhoneModel;Lcom/cccis/cccone/views/myAccount/viewmodel/PhoneModel;)V", "getAddress", "()Lcom/cccis/cccone/views/myAccount/viewmodel/AddressModel;", "setAddress", "(Lcom/cccis/cccone/views/myAccount/viewmodel/AddressModel;)V", "getEmail", "()Lcom/cccis/cccone/app/ui/compose/component/TextFieldProperty;", "setEmail", "(Lcom/cccis/cccone/app/ui/compose/component/TextFieldProperty;)V", "getPrimaryPhone", "()Lcom/cccis/cccone/views/myAccount/viewmodel/PhoneModel;", "setPrimaryPhone", "(Lcom/cccis/cccone/views/myAccount/viewmodel/PhoneModel;)V", "getAlternatePhone", "setAlternatePhone", "_emailFlow", "Lkotlinx/coroutines/flow/MutableStateFlow;", "emailFlow", "Lkotlinx/coroutines/flow/StateFlow;", "getEmailFlow", "()Lkotlinx/coroutines/flow/StateFlow;", "updateEmail", "", "newCopy", "update", "worker", "Lcom/cccis/cccone/domainobjects/worker/Worker;", "validate", "", "updateStateCode", "stateCode", "updatePrimaryPhoneType", "type", "updateAlternatePhoneType", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ContactInfoModel {
    public static final int $stable = 8;
    private MutableStateFlow<TextFieldProperty<String>> _emailFlow;
    private AddressModel address;
    private PhoneModel alternatePhone;
    private TextFieldProperty<String> email;
    private PhoneModel primaryPhone;

    public ContactInfoModel(AppViewModel appVM, AddressModel address, TextFieldProperty<String> email, PhoneModel primaryPhone, PhoneModel alternatePhone) {
        Intrinsics.checkNotNullParameter(appVM, "appVM");
        Intrinsics.checkNotNullParameter(address, "address");
        Intrinsics.checkNotNullParameter(email, "email");
        Intrinsics.checkNotNullParameter(primaryPhone, "primaryPhone");
        Intrinsics.checkNotNullParameter(alternatePhone, "alternatePhone");
        this.address = address;
        this.email = email;
        this.primaryPhone = primaryPhone;
        this.alternatePhone = alternatePhone;
        this._emailFlow = StateFlowKt.MutableStateFlow(email);
    }

    public /* synthetic */ ContactInfoModel(AppViewModel appViewModel, AddressModel addressModel, TextFieldProperty textFieldProperty, PhoneModel phoneModel, PhoneModel phoneModel2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(appViewModel, (i & 2) != 0 ? new AddressModel(appViewModel, null, null, null, null, null, 62, null) : addressModel, (i & 4) != 0 ? new TextFieldProperty("", false, RequiredFieldUtil.INSTANCE.isEmployeeFieldRequired(appViewModel, "primaryEmail"), 80, "Email Address is invalid", false, new Function1() { // from class: com.cccis.cccone.views.myAccount.viewmodel.ContactInfoModel$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(ContactInfoModel._init_$lambda$0((String) obj));
            }
        }, 34, null) : textFieldProperty, (i & 8) != 0 ? new PhoneModel(appViewModel, EditMyAccountCurrentSelectedType.PrimaryPhone, null, null, null, null, false, 124, null) : phoneModel, (i & 16) != 0 ? new PhoneModel(appViewModel, EditMyAccountCurrentSelectedType.AlterPhone, null, null, null, null, false, 124, null) : phoneModel2);
    }

    public final AddressModel getAddress() {
        return this.address;
    }

    public final void setAddress(AddressModel addressModel) {
        Intrinsics.checkNotNullParameter(addressModel, "<set-?>");
        this.address = addressModel;
    }

    public final TextFieldProperty<String> getEmail() {
        return this.email;
    }

    public final void setEmail(TextFieldProperty<String> textFieldProperty) {
        Intrinsics.checkNotNullParameter(textFieldProperty, "<set-?>");
        this.email = textFieldProperty;
    }

    static final boolean _init_$lambda$0(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        String str = value;
        return str.length() > 0 && Patterns.EMAIL_ADDRESS.matcher(str).matches();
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

    public final StateFlow<TextFieldProperty<String>> getEmailFlow() {
        return this._emailFlow;
    }

    public final void updateEmail(TextFieldProperty<String> newCopy) {
        Intrinsics.checkNotNullParameter(newCopy, "newCopy");
        this.email = newCopy;
        this._emailFlow.setValue(newCopy);
    }

    public final ContactInfoModel update(AppViewModel appVM, Worker worker) {
        String strName;
        String strName2;
        Intrinsics.checkNotNullParameter(appVM, "appVM");
        Intrinsics.checkNotNullParameter(worker, "worker");
        TextFieldProperty<String> textFieldProperty = this.email;
        String email = worker.getEmail();
        String str = "";
        updateEmail(TextFieldProperty.copy$default(textFieldProperty, email == null ? "" : email, null, null, null, 14, null));
        AddressModel addressModel = this.address;
        String streetAddress = worker.getStreetAddress();
        String str2 = streetAddress == null ? "" : streetAddress;
        String streetAddress2 = worker.getStreetAddress2();
        String str3 = streetAddress2 == null ? "" : streetAddress2;
        String city = worker.getCity();
        String str4 = city == null ? "" : city;
        String stateCode = worker.getStateCode();
        String str5 = stateCode == null ? "" : stateCode;
        String zip = worker.getZip();
        this.address = addressModel.update(appVM, str2, str3, str4, str5, zip == null ? "" : zip);
        PhoneModel phoneModel = this.primaryPhone;
        String phoneNumber = worker.getPhoneNumber();
        if (phoneNumber == null) {
            phoneNumber = "";
        }
        ContactPhoneType.Companion companion = ContactPhoneType.INSTANCE;
        Integer phoneType = worker.getPhoneType();
        ContactPhoneType contactPhoneTypeFromInt = companion.fromInt(phoneType != null ? phoneType.intValue() : 0);
        if (contactPhoneTypeFromInt == null || (strName = contactPhoneTypeFromInt.name()) == null) {
            strName = "";
        }
        PhoneModel phoneModelUpdate = phoneModel.update(appVM, phoneNumber, strName);
        this.primaryPhone = phoneModelUpdate;
        phoneModelUpdate.setPendingWorker(worker);
        PhoneModel phoneModel2 = this.alternatePhone;
        String alternativePhoneNumber = worker.getAlternativePhoneNumber();
        if (alternativePhoneNumber == null) {
            alternativePhoneNumber = "";
        }
        ContactPhoneType.Companion companion2 = ContactPhoneType.INSTANCE;
        Integer alternativePhoneType = worker.getAlternativePhoneType();
        ContactPhoneType contactPhoneTypeFromInt2 = companion2.fromInt(alternativePhoneType != null ? alternativePhoneType.intValue() : 0);
        if (contactPhoneTypeFromInt2 != null && (strName2 = contactPhoneTypeFromInt2.name()) != null) {
            str = strName2;
        }
        PhoneModel phoneModelUpdate2 = phoneModel2.update(appVM, alternativePhoneNumber, str);
        this.alternatePhone = phoneModelUpdate2;
        phoneModelUpdate2.setPendingWorker(worker);
        return this;
    }

    public final boolean validate() {
        TextFieldProperty<String> textFieldProperty = this.email;
        updateEmail(TextFieldProperty.copy$default(textFieldProperty, null, Boolean.valueOf(!textFieldProperty.validate()), null, null, 13, null));
        return !this.email.getIsInvalid() && this.address.validate() && this.primaryPhone.validate() && this.alternatePhone.validate();
    }

    public final void updateStateCode(String stateCode) {
        Intrinsics.checkNotNullParameter(stateCode, "stateCode");
        AddressModel addressModel = this.address;
        addressModel.updateState(TextFieldProperty.copy$default(addressModel.getState(), stateCode, null, null, null, 14, null));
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
