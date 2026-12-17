package com.cccis.cccone.views.myAccount.viewmodel;

import android.util.Patterns;
import androidx.autofill.HintConstants;
import com.cccis.cccone.app.AppViewModel;
import com.cccis.cccone.app.ui.compose.component.TextFieldProperty;
import com.cccis.cccone.p002domainobjects.worker.Worker;
import com.cccis.cccone.views.myAccount.util.RequiredFieldUtil;
import com.cccis.cccone.views.myAccount.view.edit.EditMyAccountCurrentSelectedType;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: PhoneModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0012\b\u0007\u0018\u00002\u00020\u0001BW\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u000b\u0012\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\t0\u000b\u0012\b\b\u0002\u0010\r\u001a\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010J=\u0010'\u001a\u00020(2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\t2\n\b\u0002\u0010)\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010*\u001a\u0004\u0018\u00010\u000e2\b\b\u0002\u0010+\u001a\u00020\u000e¢\u0006\u0002\u0010,J\u0018\u0010-\u001a\u00020(2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\tH\u0002J\b\u0010.\u001a\u00020(H\u0002J\b\u0010/\u001a\u00020(H\u0002J\b\u00100\u001a\u00020(H\u0002J\u001e\u00101\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\tJ\u0010\u00105\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tH\u0002J\u0016\u0010'\u001a\u00020(2\f\u00108\u001a\b\u0012\u0004\u0012\u00020\t0\u000bH\u0002J\u0014\u0010-\u001a\u00020(2\f\u00108\u001a\b\u0012\u0004\u0012\u00020\t0\u000bJ\u0006\u00109\u001a\u00020\u000eR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R \u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R \u0010\f\u001a\b\u0012\u0004\u0012\u00020\t0\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u0016\"\u0004\b\u001a\u0010\u0018R\u001a\u0010\r\u001a\u00020\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u001a\u0010\u001e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u000b0\u001fX\u0082\u000e¢\u0006\u0002\n\u0000R\u001d\u0010 \u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u000b0!8F¢\u0006\u0006\u001a\u0004\b\"\u0010#R\u001a\u0010$\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u000b0\u001fX\u0082\u000e¢\u0006\u0002\n\u0000R\u001d\u0010%\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u000b0!8F¢\u0006\u0006\u001a\u0004\b&\u0010#R\u0011\u00102\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b3\u00104R\u0011\u00106\u001a\u00020\u000e8F¢\u0006\u0006\u001a\u0004\b7\u0010\u001b¨\u0006:"}, d2 = {"Lcom/cccis/cccone/views/myAccount/viewmodel/PhoneModel;", "", "appVM", "Lcom/cccis/cccone/app/AppViewModel;", "accountPhoneType", "Lcom/cccis/cccone/views/myAccount/view/edit/EditMyAccountCurrentSelectedType;", "pendingWorker", "Lcom/cccis/cccone/domainobjects/worker/Worker;", "requiredFieldName", "", HintConstants.AUTOFILL_HINT_PHONE_NUMBER, "Lcom/cccis/cccone/app/ui/compose/component/TextFieldProperty;", "phoneType", "isInitiallyRequired", "", "<init>", "(Lcom/cccis/cccone/app/AppViewModel;Lcom/cccis/cccone/views/myAccount/view/edit/EditMyAccountCurrentSelectedType;Lcom/cccis/cccone/domainobjects/worker/Worker;Ljava/lang/String;Lcom/cccis/cccone/app/ui/compose/component/TextFieldProperty;Lcom/cccis/cccone/app/ui/compose/component/TextFieldProperty;Z)V", "getPendingWorker", "()Lcom/cccis/cccone/domainobjects/worker/Worker;", "setPendingWorker", "(Lcom/cccis/cccone/domainobjects/worker/Worker;)V", "getPhoneNumber", "()Lcom/cccis/cccone/app/ui/compose/component/TextFieldProperty;", "setPhoneNumber", "(Lcom/cccis/cccone/app/ui/compose/component/TextFieldProperty;)V", "getPhoneType", "setPhoneType", "()Z", "setInitiallyRequired", "(Z)V", "_phoneNumberFlow", "Lkotlinx/coroutines/flow/MutableStateFlow;", "phoneNumberFlow", "Lkotlinx/coroutines/flow/StateFlow;", "getPhoneNumberFlow", "()Lkotlinx/coroutines/flow/StateFlow;", "_phoneTypeFlow", "phoneTypeFlow", "getPhoneTypeFlow", "updatePhoneNumber", "", "isInvalid", "isRequired", "shouldUpdatePhoneType", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Z)V", "updatePhoneType", "optionPhoneType", "deselectPhoneTypeFromPendingWorker", "requirePhoneType", "update", "formattedPhoneNumber", "getFormattedPhoneNumber", "()Ljava/lang/String;", "unformattedPhoneNumber", "hasPartialData", "getHasPartialData", "newCopy", "validate", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class PhoneModel {
    public static final int $stable = 8;
    private MutableStateFlow<TextFieldProperty<String>> _phoneNumberFlow;
    private MutableStateFlow<TextFieldProperty<String>> _phoneTypeFlow;
    private final EditMyAccountCurrentSelectedType accountPhoneType;
    private boolean isInitiallyRequired;
    private Worker pendingWorker;
    private TextFieldProperty<String> phoneNumber;
    private TextFieldProperty<String> phoneType;

    /* JADX INFO: compiled from: PhoneModel.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[EditMyAccountCurrentSelectedType.values().length];
            try {
                iArr[EditMyAccountCurrentSelectedType.PrimaryPhone.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EditMyAccountCurrentSelectedType.AlterPhone.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EditMyAccountCurrentSelectedType.EmergencyPrimaryPhone.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EditMyAccountCurrentSelectedType.EmergencyAlterPhone.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public PhoneModel(AppViewModel appVM, EditMyAccountCurrentSelectedType accountPhoneType, Worker worker, String requiredFieldName, TextFieldProperty<String> phoneNumber, TextFieldProperty<String> phoneType, boolean z) {
        Intrinsics.checkNotNullParameter(appVM, "appVM");
        Intrinsics.checkNotNullParameter(accountPhoneType, "accountPhoneType");
        Intrinsics.checkNotNullParameter(requiredFieldName, "requiredFieldName");
        Intrinsics.checkNotNullParameter(phoneNumber, "phoneNumber");
        Intrinsics.checkNotNullParameter(phoneType, "phoneType");
        this.accountPhoneType = accountPhoneType;
        this.pendingWorker = worker;
        this.phoneNumber = phoneNumber;
        this.phoneType = phoneType;
        this.isInitiallyRequired = z;
        this._phoneNumberFlow = StateFlowKt.MutableStateFlow(phoneNumber);
        this._phoneTypeFlow = StateFlowKt.MutableStateFlow(this.phoneType);
    }

    public final Worker getPendingWorker() {
        return this.pendingWorker;
    }

    public final void setPendingWorker(Worker worker) {
        this.pendingWorker = worker;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ PhoneModel(AppViewModel appViewModel, EditMyAccountCurrentSelectedType editMyAccountCurrentSelectedType, Worker worker, String str, TextFieldProperty textFieldProperty, TextFieldProperty textFieldProperty2, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        Worker worker2 = (i & 4) != 0 ? null : worker;
        String str2 = (i & 8) != 0 ? "primaryPhone" : str;
        this(appViewModel, editMyAccountCurrentSelectedType, worker2, str2, (i & 16) != 0 ? new TextFieldProperty("", false, RequiredFieldUtil.INSTANCE.isEmployeeFieldRequired(appViewModel, str2), 18, "Phone number is invalid", false, new Function1() { // from class: com.cccis.cccone.views.myAccount.viewmodel.PhoneModel$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(PhoneModel._init_$lambda$0((String) obj));
            }
        }, 34, null) : textFieldProperty, (i & 32) != 0 ? new TextFieldProperty("", false, false, 0, null, false, null, 126, null) : textFieldProperty2, (i & 64) != 0 ? RequiredFieldUtil.INSTANCE.isEmployeeFieldRequired(appViewModel, str2) : z);
    }

    public final TextFieldProperty<String> getPhoneNumber() {
        return this.phoneNumber;
    }

    public final void setPhoneNumber(TextFieldProperty<String> textFieldProperty) {
        Intrinsics.checkNotNullParameter(textFieldProperty, "<set-?>");
        this.phoneNumber = textFieldProperty;
    }

    static final boolean _init_$lambda$0(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        return value.length() >= 10 && Patterns.PHONE.matcher(value).matches();
    }

    public final TextFieldProperty<String> getPhoneType() {
        return this.phoneType;
    }

    public final void setPhoneType(TextFieldProperty<String> textFieldProperty) {
        Intrinsics.checkNotNullParameter(textFieldProperty, "<set-?>");
        this.phoneType = textFieldProperty;
    }

    /* JADX INFO: renamed from: isInitiallyRequired, reason: from getter */
    public final boolean getIsInitiallyRequired() {
        return this.isInitiallyRequired;
    }

    public final void setInitiallyRequired(boolean z) {
        this.isInitiallyRequired = z;
    }

    public final StateFlow<TextFieldProperty<String>> getPhoneNumberFlow() {
        return this._phoneNumberFlow;
    }

    public final StateFlow<TextFieldProperty<String>> getPhoneTypeFlow() {
        return this._phoneTypeFlow;
    }

    public static /* synthetic */ void updatePhoneNumber$default(PhoneModel phoneModel, String str, String str2, Boolean bool, Boolean bool2, boolean z, int i, Object obj) throws IOException {
        if ((i & 4) != 0) {
            bool = null;
        }
        if ((i & 8) != 0) {
            bool2 = null;
        }
        if ((i & 16) != 0) {
            z = false;
        }
        phoneModel.updatePhoneNumber(str, str2, bool, bool2, z);
    }

    public final void updatePhoneNumber(String phoneNumber, String phoneType, Boolean isInvalid, Boolean isRequired, boolean shouldUpdatePhoneType) throws IOException {
        boolean zBooleanValue;
        Intrinsics.checkNotNullParameter(phoneNumber, "phoneNumber");
        Intrinsics.checkNotNullParameter(phoneType, "phoneType");
        TextFieldProperty<String> textFieldProperty = this.phoneNumber;
        String strUnformattedPhoneNumber = unformattedPhoneNumber(phoneNumber);
        if (isRequired != null) {
            zBooleanValue = isRequired.booleanValue();
        } else {
            zBooleanValue = phoneType.length() > 0 || phoneNumber.length() > 0;
        }
        TextFieldProperty<String> textFieldPropertyCopy$default = TextFieldProperty.copy$default(textFieldProperty, strUnformattedPhoneNumber, null, Boolean.valueOf(zBooleanValue), null, 10, null);
        if (isInvalid != null) {
            textFieldPropertyCopy$default.setInvalid(isInvalid.booleanValue());
        }
        this.phoneNumber = textFieldPropertyCopy$default;
        this._phoneNumberFlow.setValue(textFieldPropertyCopy$default);
        if (shouldUpdatePhoneType) {
            if (phoneNumber.length() > 0) {
                requirePhoneType();
            } else {
                optionPhoneType();
            }
        }
    }

    private final void updatePhoneType(String phoneNumber, String phoneType) {
        TextFieldProperty<String> textFieldPropertyCopy$default = TextFieldProperty.copy$default(this.phoneType, phoneType, null, Boolean.valueOf(phoneNumber.length() > 0 || phoneType.length() > 0), null, 10, null);
        this.phoneType = textFieldPropertyCopy$default;
        this._phoneTypeFlow.setValue(textFieldPropertyCopy$default);
    }

    private final void optionPhoneType() {
        TextFieldProperty<String> textFieldPropertyCopy$default = TextFieldProperty.copy$default(this.phoneType, "", false, false, null, 8, null);
        this.phoneType = textFieldPropertyCopy$default;
        this._phoneTypeFlow.setValue(textFieldPropertyCopy$default);
        deselectPhoneTypeFromPendingWorker();
    }

    private final void deselectPhoneTypeFromPendingWorker() {
        Worker worker;
        int i = WhenMappings.$EnumSwitchMapping$0[this.accountPhoneType.ordinal()];
        if (i == 1) {
            Worker worker2 = this.pendingWorker;
            if (worker2 != null) {
                worker2.setPhoneType(null);
                return;
            }
            return;
        }
        if (i == 2) {
            Worker worker3 = this.pendingWorker;
            if (worker3 != null) {
                worker3.setAlternativePhoneType(null);
                return;
            }
            return;
        }
        if (i != 3) {
            if (i == 4 && (worker = this.pendingWorker) != null) {
                worker.setEmergencyContactSecondaryPhoneType(null);
                return;
            }
            return;
        }
        Worker worker4 = this.pendingWorker;
        if (worker4 != null) {
            worker4.setEmergencyContactPrimaryPhoneType(null);
        }
    }

    private final void requirePhoneType() {
        TextFieldProperty<String> textFieldPropertyCopy$default = TextFieldProperty.copy$default(this.phoneType, null, null, true, null, 11, null);
        this.phoneType = textFieldPropertyCopy$default;
        this._phoneTypeFlow.setValue(textFieldPropertyCopy$default);
    }

    public final PhoneModel update(AppViewModel appVM, String phoneNumber, String phoneType) {
        Intrinsics.checkNotNullParameter(appVM, "appVM");
        Intrinsics.checkNotNullParameter(phoneNumber, "phoneNumber");
        Intrinsics.checkNotNullParameter(phoneType, "phoneType");
        PhoneModel phoneModel = new PhoneModel(appVM, this.accountPhoneType, this.pendingWorker, null, null, null, false, 120, null);
        updatePhoneNumber$default(phoneModel, phoneNumber, phoneType, null, null, false, 28, null);
        phoneModel.updatePhoneType(phoneNumber, phoneType);
        return phoneModel;
    }

    public final String getFormattedPhoneNumber() {
        return MyAccountEditViewModelKt.ensureCCCPhoneFormat(this.phoneNumber.getValue());
    }

    public final boolean getHasPartialData() {
        return this.phoneNumber.getValue().length() > 0 || this.phoneType.getValue().length() > 0;
    }

    private final void updatePhoneNumber(TextFieldProperty<String> newCopy) {
        this.phoneNumber = newCopy;
        this._phoneNumberFlow.setValue(newCopy);
    }

    public final void updatePhoneType(TextFieldProperty<String> newCopy) {
        Intrinsics.checkNotNullParameter(newCopy, "newCopy");
        this.phoneType = newCopy;
        this._phoneTypeFlow.setValue(newCopy);
    }

    public final boolean validate() {
        TextFieldProperty<String> textFieldProperty = this.phoneNumber;
        updatePhoneNumber(TextFieldProperty.copy$default(textFieldProperty, null, Boolean.valueOf(!textFieldProperty.validate()), null, null, 13, null));
        TextFieldProperty<String> textFieldProperty2 = this.phoneType;
        updatePhoneType(TextFieldProperty.copy$default(textFieldProperty2, null, Boolean.valueOf(!textFieldProperty2.validate()), null, null, 13, null));
        return (this.phoneNumber.getIsInvalid() || this.phoneType.getIsInvalid()) ? false : true;
    }

    private final String unformattedPhoneNumber(String phoneNumber) throws IOException {
        String str = phoneNumber;
        StringBuilder sb = new StringBuilder();
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char cCharAt = str.charAt(i);
            if (Character.isDigit(cCharAt)) {
                sb.append(cCharAt);
            }
        }
        String string = sb.toString();
        return string.length() > 0 ? string : phoneNumber;
    }
}
