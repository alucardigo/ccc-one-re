package com.cccis.cccone.views.myPay.paySheet.changeRequests.viewmodels;

import androidx.lifecycle.ViewModel;
import com.google.firebase.perf.util.Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: PayChangeRequestFieldVM.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\b\u0017\u0018\u00002\u00020\u0001B;\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u000b\u0010\fJ\b\u00105\u001a\u00020\u0005H\u0016J\b\u00106\u001a\u000207H\u0016J\u0012\u00108\u001a\u00020\u00052\b\u0010 \u001a\u0004\u0018\u000109H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u001a\u0010\b\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u0015\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\n\n\u0002\u0010\u0014\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0015\u001a\u00020\u0016¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0013\u0010\u0019\u001a\u0004\u0018\u00010\u0016¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0018R\u0014\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00050\u001cX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00050\u001e¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001fR$\u0010!\u001a\u00020\u00052\u0006\u0010 \u001a\u00020\u0005@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\u000f\"\u0004\b\"\u0010\u0011R\u0014\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00050\u001cX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00050\u001e¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u001fR$\u0010%\u001a\u00020\u00052\u0006\u0010 \u001a\u00020\u0005@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010\u000f\"\u0004\b&\u0010\u0011R\u0014\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00050\u001cX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00050\u001e¢\u0006\b\n\u0000\u001a\u0004\b(\u0010\u001fR$\u0010)\u001a\u00020\u00052\u0006\u0010 \u001a\u00020\u0005@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010\u000f\"\u0004\b*\u0010\u0011R\u0014\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00160\u001cX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00160\u001e¢\u0006\b\n\u0000\u001a\u0004\b-\u0010\u001fR$\u0010.\u001a\u00020\u00162\u0006\u0010 \u001a\u00020\u0016@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b/\u0010\u0018\"\u0004\b0\u00101R\u0011\u00102\u001a\u00020\n8F¢\u0006\u0006\u001a\u0004\b3\u00104¨\u0006:"}, d2 = {"Lcom/cccis/cccone/views/myPay/paySheet/changeRequests/viewmodels/PayChangeRequestFieldVM;", "Landroidx/lifecycle/ViewModel;", "type", "Lcom/cccis/cccone/views/myPay/paySheet/changeRequests/viewmodels/PayChangeRequestFieldType;", "isInitialEnabled", "", "isInitialReadOnly", "isInitialFocused", "isRequired", "maxLength", "", "<init>", "(Lcom/cccis/cccone/views/myPay/paySheet/changeRequests/viewmodels/PayChangeRequestFieldType;ZZZZLjava/lang/Integer;)V", "getType", "()Lcom/cccis/cccone/views/myPay/paySheet/changeRequests/viewmodels/PayChangeRequestFieldType;", "()Z", "setRequired", "(Z)V", "getMaxLength", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "placeholder", "", "getPlaceholder", "()Ljava/lang/String;", "label", "getLabel", "_isEnabledFlow", "Lkotlinx/coroutines/flow/MutableStateFlow;", "isEnabledFlow", "Lkotlinx/coroutines/flow/StateFlow;", "()Lkotlinx/coroutines/flow/StateFlow;", "newValue", Constants.ENABLE_DISABLE, "setEnabled", "_isReadOnlyFlow", "isReadOnlyFlow", "isReadOnly", "setReadOnly", "_isFocusedFlow", "isFocusedFlow", "isFocused", "setFocused", "_textFlow", "textFlow", "getTextFlow", "text", "getText", "setText", "(Ljava/lang/String;)V", "id", "getId", "()I", "isValueValid", "clearField", "", "validateOnValueChange", "", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public class PayChangeRequestFieldVM extends ViewModel {
    public static final int $stable = 8;
    private final MutableStateFlow<Boolean> _isEnabledFlow;
    private final MutableStateFlow<Boolean> _isFocusedFlow;
    private final MutableStateFlow<Boolean> _isReadOnlyFlow;
    private final MutableStateFlow<String> _textFlow;
    private boolean isEnabled;
    private final StateFlow<Boolean> isEnabledFlow;
    private boolean isFocused;
    private final StateFlow<Boolean> isFocusedFlow;
    private boolean isReadOnly;
    private final StateFlow<Boolean> isReadOnlyFlow;
    private boolean isRequired;
    private final String label;
    private final Integer maxLength;
    private final String placeholder;
    private String text;
    private final StateFlow<String> textFlow;
    private final PayChangeRequestFieldType type;

    public PayChangeRequestFieldVM(PayChangeRequestFieldType type, boolean z, boolean z2, boolean z3, boolean z4, Integer num) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.type = type;
        this.isRequired = z4;
        this.maxLength = num;
        this.placeholder = type.getPlaceholder();
        this.label = type.getLabel();
        MutableStateFlow<Boolean> MutableStateFlow = StateFlowKt.MutableStateFlow(Boolean.valueOf(z));
        this._isEnabledFlow = MutableStateFlow;
        this.isEnabledFlow = FlowKt.asStateFlow(MutableStateFlow);
        this.isEnabled = z;
        MutableStateFlow<Boolean> MutableStateFlow2 = StateFlowKt.MutableStateFlow(Boolean.valueOf(z2));
        this._isReadOnlyFlow = MutableStateFlow2;
        this.isReadOnlyFlow = FlowKt.asStateFlow(MutableStateFlow2);
        this.isReadOnly = z2;
        MutableStateFlow<Boolean> MutableStateFlow3 = StateFlowKt.MutableStateFlow(Boolean.valueOf(z3));
        this._isFocusedFlow = MutableStateFlow3;
        this.isFocusedFlow = FlowKt.asStateFlow(MutableStateFlow3);
        this.isFocused = z3;
        MutableStateFlow<String> MutableStateFlow4 = StateFlowKt.MutableStateFlow("");
        this._textFlow = MutableStateFlow4;
        this.textFlow = FlowKt.asStateFlow(MutableStateFlow4);
        this.text = "";
    }

    public /* synthetic */ PayChangeRequestFieldVM(PayChangeRequestFieldType payChangeRequestFieldType, boolean z, boolean z2, boolean z3, boolean z4, Integer num, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(payChangeRequestFieldType, z, z2, z3, z4, (i & 32) != 0 ? null : num);
    }

    public final PayChangeRequestFieldType getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: isRequired, reason: from getter */
    public final boolean getIsRequired() {
        return this.isRequired;
    }

    public final void setRequired(boolean z) {
        this.isRequired = z;
    }

    public final Integer getMaxLength() {
        return this.maxLength;
    }

    public final String getPlaceholder() {
        return this.placeholder;
    }

    public final String getLabel() {
        return this.label;
    }

    public final StateFlow<Boolean> isEnabledFlow() {
        return this.isEnabledFlow;
    }

    /* JADX INFO: renamed from: isEnabled, reason: from getter */
    public final boolean getIsEnabled() {
        return this.isEnabled;
    }

    public final void setEnabled(boolean z) {
        this.isEnabled = z;
        this._isEnabledFlow.setValue(Boolean.valueOf(z));
    }

    public final StateFlow<Boolean> isReadOnlyFlow() {
        return this.isReadOnlyFlow;
    }

    /* JADX INFO: renamed from: isReadOnly, reason: from getter */
    public final boolean getIsReadOnly() {
        return this.isReadOnly;
    }

    public final void setReadOnly(boolean z) {
        this.isReadOnly = z;
        this._isReadOnlyFlow.setValue(Boolean.valueOf(z));
    }

    public final StateFlow<Boolean> isFocusedFlow() {
        return this.isFocusedFlow;
    }

    /* JADX INFO: renamed from: isFocused, reason: from getter */
    public final boolean getIsFocused() {
        return this.isFocused;
    }

    public final void setFocused(boolean z) {
        this.isFocused = z;
        this._isFocusedFlow.setValue(Boolean.valueOf(z));
    }

    public final StateFlow<String> getTextFlow() {
        return this.textFlow;
    }

    public final String getText() {
        return this.text;
    }

    public final void setText(String newValue) {
        Intrinsics.checkNotNullParameter(newValue, "newValue");
        this.text = newValue;
        this._textFlow.setValue(newValue);
    }

    public final int getId() {
        return this.type.getValue();
    }

    public boolean isValueValid() {
        return (this.isRequired && StringsKt.isBlank(this.text)) ? false : true;
    }

    public void clearField() {
        setText("");
    }

    public boolean validateOnValueChange(Object newValue) {
        String str = newValue instanceof String ? (String) newValue : null;
        return (this.isRequired && str != null && StringsKt.isBlank(str)) ? false : true;
    }
}
