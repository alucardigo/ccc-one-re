package com.cccis.cccone.views.myAccount.viewmodel;

import androidx.autofill.HintConstants;
import com.cccis.cccone.app.AppViewModel;
import com.cccis.cccone.app.ui.compose.component.TextFieldProperty;
import com.cccis.cccone.views.myAccount.util.RequiredFieldUtil;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import io.ktor.sse.ServerSentEventKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: AddressModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B_\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u000b\u0010\fJ\u0014\u0010+\u001a\u00020,2\f\u0010-\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005J\u0014\u0010.\u001a\u00020,2\f\u0010-\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005J\u0014\u0010/\u001a\u00020,2\f\u0010-\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005J\u0014\u00100\u001a\u00020,2\f\u0010-\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005J\u0014\u00101\u001a\u00020,2\f\u0010-\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005J6\u00102\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u0006J\u0006\u0010:\u001a\u000204R \u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R \u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u000e\"\u0004\b\u0012\u0010\u0010R \u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u000e\"\u0004\b\u0014\u0010\u0010R \u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u000e\"\u0004\b\u0016\u0010\u0010R \u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u000e\"\u0004\b\u0018\u0010\u0010R\u001a\u0010\u0019\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u001d\u0010\u001b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u001c8F¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001eR\u001a\u0010\u001f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u001d\u0010 \u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u001c8F¢\u0006\u0006\u001a\u0004\b!\u0010\u001eR\u001a\u0010\"\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u001d\u0010#\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u001c8F¢\u0006\u0006\u001a\u0004\b$\u0010\u001eR\u001a\u0010%\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u001d\u0010&\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u001c8F¢\u0006\u0006\u001a\u0004\b'\u0010\u001eR\u001a\u0010(\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u001d\u0010)\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u001c8F¢\u0006\u0006\u001a\u0004\b*\u0010\u001eR\u0011\u00103\u001a\u0002048F¢\u0006\u0006\u001a\u0004\b5\u00106R\u0011\u00107\u001a\u00020\u00068F¢\u0006\u0006\u001a\u0004\b8\u00109¨\u0006;"}, d2 = {"Lcom/cccis/cccone/views/myAccount/viewmodel/AddressModel;", "", "appVM", "Lcom/cccis/cccone/app/AppViewModel;", "address1", "Lcom/cccis/cccone/app/ui/compose/component/TextFieldProperty;", "", "address2", "city", RemoteConfigConstants.ResponseFieldKey.STATE, "zip", "<init>", "(Lcom/cccis/cccone/app/AppViewModel;Lcom/cccis/cccone/app/ui/compose/component/TextFieldProperty;Lcom/cccis/cccone/app/ui/compose/component/TextFieldProperty;Lcom/cccis/cccone/app/ui/compose/component/TextFieldProperty;Lcom/cccis/cccone/app/ui/compose/component/TextFieldProperty;Lcom/cccis/cccone/app/ui/compose/component/TextFieldProperty;)V", "getAddress1", "()Lcom/cccis/cccone/app/ui/compose/component/TextFieldProperty;", "setAddress1", "(Lcom/cccis/cccone/app/ui/compose/component/TextFieldProperty;)V", "getAddress2", "setAddress2", "getCity", "setCity", "getState", "setState", "getZip", "setZip", "_address1Flow", "Lkotlinx/coroutines/flow/MutableStateFlow;", "address1Flow", "Lkotlinx/coroutines/flow/StateFlow;", "getAddress1Flow", "()Lkotlinx/coroutines/flow/StateFlow;", "_address2Flow", "address2Flow", "getAddress2Flow", "_cityFlow", "cityFlow", "getCityFlow", "_stateFlow", "stateFlow", "getStateFlow", "_zipFlow", "zipFlow", "getZipFlow", "updateAddress1", "", "newCopy", "updateAddress2", "updateCity", "updateState", "updateZip", "update", "hasPartialData", "", "getHasPartialData", "()Z", "fullAddress", "getFullAddress", "()Ljava/lang/String;", "validate", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class AddressModel {
    public static final int $stable = 8;
    private MutableStateFlow<TextFieldProperty<String>> _address1Flow;
    private MutableStateFlow<TextFieldProperty<String>> _address2Flow;
    private MutableStateFlow<TextFieldProperty<String>> _cityFlow;
    private MutableStateFlow<TextFieldProperty<String>> _stateFlow;
    private MutableStateFlow<TextFieldProperty<String>> _zipFlow;
    private TextFieldProperty<String> address1;
    private TextFieldProperty<String> address2;
    private TextFieldProperty<String> city;
    private TextFieldProperty<String> state;
    private TextFieldProperty<String> zip;

    public AddressModel(AppViewModel appVM, TextFieldProperty<String> address1, TextFieldProperty<String> address2, TextFieldProperty<String> city, TextFieldProperty<String> state, TextFieldProperty<String> zip) {
        Intrinsics.checkNotNullParameter(appVM, "appVM");
        Intrinsics.checkNotNullParameter(address1, "address1");
        Intrinsics.checkNotNullParameter(address2, "address2");
        Intrinsics.checkNotNullParameter(city, "city");
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(zip, "zip");
        this.address1 = address1;
        this.address2 = address2;
        this.city = city;
        this.state = state;
        this.zip = zip;
        this._address1Flow = StateFlowKt.MutableStateFlow(address1);
        this._address2Flow = StateFlowKt.MutableStateFlow(this.address2);
        this._cityFlow = StateFlowKt.MutableStateFlow(this.city);
        this._stateFlow = StateFlowKt.MutableStateFlow(this.state);
        this._zipFlow = StateFlowKt.MutableStateFlow(this.zip);
    }

    public /* synthetic */ AddressModel(AppViewModel appViewModel, TextFieldProperty textFieldProperty, TextFieldProperty textFieldProperty2, TextFieldProperty textFieldProperty3, TextFieldProperty textFieldProperty4, TextFieldProperty textFieldProperty5, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(appViewModel, (i & 2) != 0 ? new TextFieldProperty("", false, RequiredFieldUtil.INSTANCE.isEmployeeFieldRequired(appViewModel, "address1"), 40, null, false, null, 114, null) : textFieldProperty, (i & 4) != 0 ? new TextFieldProperty("", false, false, 40, null, false, null, 114, null) : textFieldProperty2, (i & 8) != 0 ? new TextFieldProperty("", false, RequiredFieldUtil.INSTANCE.isEmployeeFieldRequired(appViewModel, "city"), 30, null, false, null, 114, null) : textFieldProperty3, (i & 16) != 0 ? new TextFieldProperty("", false, RequiredFieldUtil.INSTANCE.isEmployeeFieldRequired(appViewModel, RemoteConfigConstants.ResponseFieldKey.STATE), 0, null, false, null, 122, null) : textFieldProperty4, (i & 32) != 0 ? new TextFieldProperty("", false, RequiredFieldUtil.INSTANCE.isEmployeeFieldRequired(appViewModel, HintConstants.AUTOFILL_HINT_POSTAL_CODE), 9, null, false, null, 114, null) : textFieldProperty5);
    }

    public final TextFieldProperty<String> getAddress1() {
        return this.address1;
    }

    public final void setAddress1(TextFieldProperty<String> textFieldProperty) {
        Intrinsics.checkNotNullParameter(textFieldProperty, "<set-?>");
        this.address1 = textFieldProperty;
    }

    public final TextFieldProperty<String> getAddress2() {
        return this.address2;
    }

    public final void setAddress2(TextFieldProperty<String> textFieldProperty) {
        Intrinsics.checkNotNullParameter(textFieldProperty, "<set-?>");
        this.address2 = textFieldProperty;
    }

    public final TextFieldProperty<String> getCity() {
        return this.city;
    }

    public final void setCity(TextFieldProperty<String> textFieldProperty) {
        Intrinsics.checkNotNullParameter(textFieldProperty, "<set-?>");
        this.city = textFieldProperty;
    }

    public final TextFieldProperty<String> getState() {
        return this.state;
    }

    public final void setState(TextFieldProperty<String> textFieldProperty) {
        Intrinsics.checkNotNullParameter(textFieldProperty, "<set-?>");
        this.state = textFieldProperty;
    }

    public final TextFieldProperty<String> getZip() {
        return this.zip;
    }

    public final void setZip(TextFieldProperty<String> textFieldProperty) {
        Intrinsics.checkNotNullParameter(textFieldProperty, "<set-?>");
        this.zip = textFieldProperty;
    }

    public final StateFlow<TextFieldProperty<String>> getAddress1Flow() {
        return this._address1Flow;
    }

    public final StateFlow<TextFieldProperty<String>> getAddress2Flow() {
        return this._address2Flow;
    }

    public final StateFlow<TextFieldProperty<String>> getCityFlow() {
        return this._cityFlow;
    }

    public final StateFlow<TextFieldProperty<String>> getStateFlow() {
        return this._stateFlow;
    }

    public final StateFlow<TextFieldProperty<String>> getZipFlow() {
        return this._zipFlow;
    }

    public final void updateAddress1(TextFieldProperty<String> newCopy) {
        Intrinsics.checkNotNullParameter(newCopy, "newCopy");
        this.address1 = newCopy;
        this._address1Flow.setValue(newCopy);
    }

    public final void updateAddress2(TextFieldProperty<String> newCopy) {
        Intrinsics.checkNotNullParameter(newCopy, "newCopy");
        this.address2 = newCopy;
        this._address2Flow.setValue(newCopy);
    }

    public final void updateCity(TextFieldProperty<String> newCopy) {
        Intrinsics.checkNotNullParameter(newCopy, "newCopy");
        this.city = newCopy;
        this._cityFlow.setValue(newCopy);
    }

    public final void updateState(TextFieldProperty<String> newCopy) {
        Intrinsics.checkNotNullParameter(newCopy, "newCopy");
        this.state = newCopy;
        this._stateFlow.setValue(newCopy);
    }

    public final void updateZip(TextFieldProperty<String> newCopy) {
        Intrinsics.checkNotNullParameter(newCopy, "newCopy");
        this.zip = newCopy;
        this._zipFlow.setValue(newCopy);
    }

    public final AddressModel update(AppViewModel appVM, String address1, String address2, String city, String state, String zip) {
        Intrinsics.checkNotNullParameter(appVM, "appVM");
        Intrinsics.checkNotNullParameter(address1, "address1");
        Intrinsics.checkNotNullParameter(address2, "address2");
        Intrinsics.checkNotNullParameter(city, "city");
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(zip, "zip");
        AddressModel addressModel = new AddressModel(appVM, null, null, null, null, null, 62, null);
        addressModel.updateAddress1(TextFieldProperty.copy$default(addressModel.address1, address1, null, null, null, 14, null));
        addressModel.updateAddress2(TextFieldProperty.copy$default(addressModel.address2, address2, null, null, null, 14, null));
        addressModel.updateCity(TextFieldProperty.copy$default(addressModel.city, city, null, null, null, 14, null));
        addressModel.updateState(TextFieldProperty.copy$default(addressModel.state, state, null, null, null, 14, null));
        addressModel.updateZip(TextFieldProperty.copy$default(addressModel.zip, zip, null, null, null, 14, null));
        return addressModel;
    }

    public final boolean getHasPartialData() {
        return this.address1.getValue().length() > 0 || this.address2.getValue().length() > 0 || this.city.getValue().length() > 0 || this.state.getValue().length() > 0 || this.zip.getValue().length() > 0;
    }

    public final String getFullAddress() {
        int length = this.address2.getValue().length();
        TextFieldProperty<String> textFieldProperty = this.address1;
        if (length == 0) {
            return ((Object) textFieldProperty.getValue()) + ", " + ((Object) this.city.getValue()) + ServerSentEventKt.SPACE + ((Object) this.state.getValue()) + ServerSentEventKt.SPACE + ((Object) this.zip.getValue());
        }
        return ((Object) textFieldProperty.getValue()) + ServerSentEventKt.SPACE + ((Object) this.address2.getValue()) + ", " + ((Object) this.city.getValue()) + ServerSentEventKt.SPACE + ((Object) this.state.getValue()) + ServerSentEventKt.SPACE + ((Object) this.zip.getValue());
    }

    public final boolean validate() {
        TextFieldProperty<String> textFieldProperty = this.address1;
        updateAddress1(TextFieldProperty.copy$default(textFieldProperty, null, Boolean.valueOf(!textFieldProperty.validate()), null, null, 13, null));
        TextFieldProperty<String> textFieldProperty2 = this.address2;
        updateAddress2(TextFieldProperty.copy$default(textFieldProperty2, null, Boolean.valueOf(!textFieldProperty2.validate()), null, null, 13, null));
        TextFieldProperty<String> textFieldProperty3 = this.city;
        updateCity(TextFieldProperty.copy$default(textFieldProperty3, null, Boolean.valueOf(!textFieldProperty3.validate()), null, null, 13, null));
        TextFieldProperty<String> textFieldProperty4 = this.state;
        updateState(TextFieldProperty.copy$default(textFieldProperty4, null, Boolean.valueOf(!textFieldProperty4.validate()), null, null, 13, null));
        TextFieldProperty<String> textFieldProperty5 = this.zip;
        updateZip(TextFieldProperty.copy$default(textFieldProperty5, null, Boolean.valueOf(!textFieldProperty5.validate()), null, null, 13, null));
        return (this.address1.getIsInvalid() || this.address2.getIsInvalid() || this.city.getIsInvalid() || this.state.getIsInvalid() || this.zip.getIsInvalid()) ? false : true;
    }
}
