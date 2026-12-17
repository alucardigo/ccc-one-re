package com.cccis.cccone.xrfmobile.core.ui.componentModel;

import com.cccis.cccone.xrfmobile.core.date.DateTime_ExtKt;
import com.cccis.cccone.xrfmobile.core.tracing.ITracer;
import com.cccis.cccone.xrfmobile.core.tracing.TracerKt;
import com.google.firebase.messaging.Constants;
import java.lang.Comparable;
import java.lang.Number;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import kotlinx.datetime.LocalDateTime;

/* JADX INFO: compiled from: NumericFormFieldProperty.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000f\n\u0002\u0010\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\u0018\u0000*\u0012\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u0002H\u00010\u0002*\u00020\u00032\u00020\u0004B1\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006\u0012\u001a\b\u0002\u0010\u0007\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00018\u0000\u0012\u0006\u0012\u0004\u0018\u00010\t\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u001d\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00018\u00002\u0006\u0010\u0015\u001a\u00020\u0016¢\u0006\u0002\u0010\u0017J\u000e\u0010\u0018\u001a\u00020\u00132\u0006\u0010\u0019\u001a\u00020\u001aJ\u000e\u0010\u001b\u001a\u00020\u00132\u0006\u0010\u001c\u001a\u00020\u001aJ\u000e\u0010\u001d\u001a\u00020\u00132\u0006\u0010\u001e\u001a\u00020\u001aJ\u000e\u0010\u001f\u001a\u00020\u00132\u0006\u0010 \u001a\u00020\u001aJ\u0010\u0010!\u001a\u00020\u001a2\u0006\u0010\"\u001a\u00020\u001aH\u0016J\b\u0010#\u001a\u00020\u0013H\u0016R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R \u0010\u0007\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00018\u0000\u0012\u0006\u0012\u0004\u0018\u00010\t\u0018\u00010\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00060\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u001d\u0010\u000e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00060\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006$"}, d2 = {"Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/NumericFormFieldPropertyViewModel;", "T", "", "", "Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/IFormFieldValidatable;", "initialState", "Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/NumericFormFieldProperty;", "onValidate", "Lkotlin/Function1;", "Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/FormFieldValidationError;", "<init>", "(Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/NumericFormFieldProperty;Lkotlin/jvm/functions/Function1;)V", "_model", "Lkotlinx/coroutines/flow/MutableStateFlow;", "model", "Lkotlinx/coroutines/flow/StateFlow;", "getModel", "()Lkotlinx/coroutines/flow/StateFlow;", "onValueChanged", "", "newValue", Constants.ScionAnalytics.MessageType.DISPLAY_NOTIFICATION, "", "(Ljava/lang/Number;Ljava/lang/String;)V", "onVisibilityChanged", "isVisible", "", "onFocusChanged", "isFocused", "onEnabledChanged", "enabled", "onReadOnlyChanged", "isReadOnly", "validate", "skipRequiredField", "reset", "core"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class NumericFormFieldPropertyViewModel<T extends Number & Comparable<? super T>> implements IFormFieldValidatable {
    private final MutableStateFlow<NumericFormFieldProperty<T>> _model;
    private final NumericFormFieldProperty<T> initialState;
    private final StateFlow<NumericFormFieldProperty<T>> model;
    private final Function1<T, FormFieldValidationError> onValidate;

    /* JADX WARN: Multi-variable type inference failed */
    public NumericFormFieldPropertyViewModel(NumericFormFieldProperty<T> initialState, Function1<? super T, ? extends FormFieldValidationError> function1) {
        Intrinsics.checkNotNullParameter(initialState, "initialState");
        this.initialState = initialState;
        this.onValidate = function1;
        MutableStateFlow<NumericFormFieldProperty<T>> MutableStateFlow = StateFlowKt.MutableStateFlow(initialState);
        this._model = MutableStateFlow;
        this.model = FlowKt.asStateFlow(MutableStateFlow);
    }

    public /* synthetic */ NumericFormFieldPropertyViewModel(NumericFormFieldProperty numericFormFieldProperty, Function1 function1, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(numericFormFieldProperty, (i & 2) != 0 ? null : function1);
    }

    public final StateFlow<NumericFormFieldProperty<T>> getModel() {
        return this.model;
    }

    public final void onValueChanged(T newValue, String display) {
        FormFieldValidationError formFieldValidationError;
        FormFieldValidationError validationError;
        Intrinsics.checkNotNullParameter(display, "display");
        ITracer.traceDebug$default(TracerKt.getTracerX(), "onValueChanged: " + this + ", newValue: " + newValue + ", oldValue: " + this._model.getValue().getValue() + ", display: " + display, null, 2, null);
        if (this._model.getValue().isRequired()) {
            if (newValue == null) {
                validationError = this._model.getValue().getValidationError();
            } else {
                Comparable comparable = (Comparable) newValue;
                FormFieldValidationError validationError2 = comparable.compareTo(this._model.getValue().getMinValue()) < 0 ? this._model.getValue().getValidationError() : null;
                if (this._model.getValue().getMaxValue() != null) {
                    Number maxValue = this._model.getValue().getMaxValue();
                    Intrinsics.checkNotNull(maxValue);
                    if (comparable.compareTo(maxValue) > 0) {
                        validationError = this._model.getValue().getValidationError();
                    }
                }
                formFieldValidationError = validationError2;
            }
            formFieldValidationError = validationError;
        } else {
            formFieldValidationError = null;
        }
        MutableStateFlow<NumericFormFieldProperty<T>> mutableStateFlow = this._model;
        NumericFormFieldProperty<T> value = this.model.getValue();
        mutableStateFlow.setValue(value.copy((31999 & 1) != 0 ? value.id : null, (31999 & 2) != 0 ? value.label : null, (31999 & 4) != 0 ? value.value : newValue, (31999 & 8) != 0 ? value.display : display, (31999 & 16) != 0 ? value.placeholder : null, (31999 & 32) != 0 ? value.isRequired : false, (31999 & 64) != 0 ? value.minValue : null, (31999 & 128) != 0 ? value.maxValue : null, (31999 & 256) != 0 ? value.isEnabled : false, (31999 & 512) != 0 ? value.isReadOnly : false, (31999 & 1024) != 0 ? value.isFocused : false, (31999 & 2048) != 0 ? value.isVisible : false, (31999 & 4096) != 0 ? value.validationError : formFieldValidationError, (31999 & 8192) != 0 ? value.valueModifiedDateTime : DateTime_ExtKt.now(LocalDateTime.INSTANCE), (31999 & 16384) != 0 ? value.isMultiLine : false));
        IFormFieldValidatable.validate$default(this, false, 1, null);
    }

    public final void onVisibilityChanged(boolean isVisible) {
        MutableStateFlow<NumericFormFieldProperty<T>> mutableStateFlow = this._model;
        NumericFormFieldProperty<T> value = this.model.getValue();
        mutableStateFlow.setValue(value.copy((31999 & 1) != 0 ? value.id : null, (31999 & 2) != 0 ? value.label : null, (31999 & 4) != 0 ? value.value : null, (31999 & 8) != 0 ? value.display : null, (31999 & 16) != 0 ? value.placeholder : null, (31999 & 32) != 0 ? value.isRequired : false, (31999 & 64) != 0 ? value.minValue : null, (31999 & 128) != 0 ? value.maxValue : null, (31999 & 256) != 0 ? value.isEnabled : false, (31999 & 512) != 0 ? value.isReadOnly : false, (31999 & 1024) != 0 ? value.isFocused : false, (31999 & 2048) != 0 ? value.isVisible : isVisible, (31999 & 4096) != 0 ? value.validationError : null, (31999 & 8192) != 0 ? value.valueModifiedDateTime : null, (31999 & 16384) != 0 ? value.isMultiLine : false));
    }

    public final void onFocusChanged(boolean isFocused) {
        MutableStateFlow<NumericFormFieldProperty<T>> mutableStateFlow = this._model;
        NumericFormFieldProperty<T> value = this.model.getValue();
        mutableStateFlow.setValue(value.copy((31999 & 1) != 0 ? value.id : null, (31999 & 2) != 0 ? value.label : null, (31999 & 4) != 0 ? value.value : null, (31999 & 8) != 0 ? value.display : null, (31999 & 16) != 0 ? value.placeholder : null, (31999 & 32) != 0 ? value.isRequired : false, (31999 & 64) != 0 ? value.minValue : null, (31999 & 128) != 0 ? value.maxValue : null, (31999 & 256) != 0 ? value.isEnabled : false, (31999 & 512) != 0 ? value.isReadOnly : false, (31999 & 1024) != 0 ? value.isFocused : isFocused, (31999 & 2048) != 0 ? value.isVisible : false, (31999 & 4096) != 0 ? value.validationError : null, (31999 & 8192) != 0 ? value.valueModifiedDateTime : null, (31999 & 16384) != 0 ? value.isMultiLine : false));
    }

    public final void onEnabledChanged(boolean enabled) {
        MutableStateFlow<NumericFormFieldProperty<T>> mutableStateFlow = this._model;
        NumericFormFieldProperty<T> value = this.model.getValue();
        mutableStateFlow.setValue(value.copy((31999 & 1) != 0 ? value.id : null, (31999 & 2) != 0 ? value.label : null, (31999 & 4) != 0 ? value.value : null, (31999 & 8) != 0 ? value.display : null, (31999 & 16) != 0 ? value.placeholder : null, (31999 & 32) != 0 ? value.isRequired : false, (31999 & 64) != 0 ? value.minValue : null, (31999 & 128) != 0 ? value.maxValue : null, (31999 & 256) != 0 ? value.isEnabled : enabled, (31999 & 512) != 0 ? value.isReadOnly : false, (31999 & 1024) != 0 ? value.isFocused : false, (31999 & 2048) != 0 ? value.isVisible : false, (31999 & 4096) != 0 ? value.validationError : null, (31999 & 8192) != 0 ? value.valueModifiedDateTime : null, (31999 & 16384) != 0 ? value.isMultiLine : false));
    }

    public final void onReadOnlyChanged(boolean isReadOnly) {
        MutableStateFlow<NumericFormFieldProperty<T>> mutableStateFlow = this._model;
        NumericFormFieldProperty<T> value = this.model.getValue();
        mutableStateFlow.setValue(value.copy((31999 & 1) != 0 ? value.id : null, (31999 & 2) != 0 ? value.label : null, (31999 & 4) != 0 ? value.value : null, (31999 & 8) != 0 ? value.display : null, (31999 & 16) != 0 ? value.placeholder : null, (31999 & 32) != 0 ? value.isRequired : false, (31999 & 64) != 0 ? value.minValue : null, (31999 & 128) != 0 ? value.maxValue : null, (31999 & 256) != 0 ? value.isEnabled : false, (31999 & 512) != 0 ? value.isReadOnly : isReadOnly, (31999 & 1024) != 0 ? value.isFocused : false, (31999 & 2048) != 0 ? value.isVisible : false, (31999 & 4096) != 0 ? value.validationError : null, (31999 & 8192) != 0 ? value.valueModifiedDateTime : null, (31999 & 16384) != 0 ? value.isMultiLine : false));
    }

    @Override // com.cccis.cccone.xrfmobile.core.ui.componentModel.IFormFieldValidatable
    public boolean validate(boolean skipRequiredField) {
        if (!skipRequiredField && this.model.getValue().isRequired()) {
            if (this.model.getValue().getValue() == null) {
                MutableStateFlow<NumericFormFieldProperty<T>> mutableStateFlow = this._model;
                NumericFormFieldProperty<T> value = this.model.getValue();
                mutableStateFlow.setValue(value.copy((31999 & 1) != 0 ? value.id : null, (31999 & 2) != 0 ? value.label : null, (31999 & 4) != 0 ? value.value : null, (31999 & 8) != 0 ? value.display : null, (31999 & 16) != 0 ? value.placeholder : null, (31999 & 32) != 0 ? value.isRequired : false, (31999 & 64) != 0 ? value.minValue : null, (31999 & 128) != 0 ? value.maxValue : null, (31999 & 256) != 0 ? value.isEnabled : false, (31999 & 512) != 0 ? value.isReadOnly : false, (31999 & 1024) != 0 ? value.isFocused : false, (31999 & 2048) != 0 ? value.isVisible : false, (31999 & 4096) != 0 ? value.validationError : new RequiredFieldValidationError(null, null, 3, null), (31999 & 8192) != 0 ? value.valueModifiedDateTime : null, (31999 & 16384) != 0 ? value.isMultiLine : false));
                return false;
            }
            Function1<T, FormFieldValidationError> function1 = this.onValidate;
            if (function1 != null) {
                FormFieldValidationError formFieldValidationErrorInvoke = function1.invoke((T) this.model.getValue().getValue());
                MutableStateFlow<NumericFormFieldProperty<T>> mutableStateFlow2 = this._model;
                if (formFieldValidationErrorInvoke != null) {
                    NumericFormFieldProperty<T> value2 = this.model.getValue();
                    mutableStateFlow2.setValue(value2.copy((31999 & 1) != 0 ? value2.id : null, (31999 & 2) != 0 ? value2.label : null, (31999 & 4) != 0 ? value2.value : null, (31999 & 8) != 0 ? value2.display : null, (31999 & 16) != 0 ? value2.placeholder : null, (31999 & 32) != 0 ? value2.isRequired : false, (31999 & 64) != 0 ? value2.minValue : null, (31999 & 128) != 0 ? value2.maxValue : null, (31999 & 256) != 0 ? value2.isEnabled : false, (31999 & 512) != 0 ? value2.isReadOnly : false, (31999 & 1024) != 0 ? value2.isFocused : false, (31999 & 2048) != 0 ? value2.isVisible : false, (31999 & 4096) != 0 ? value2.validationError : formFieldValidationErrorInvoke, (31999 & 8192) != 0 ? value2.valueModifiedDateTime : null, (31999 & 16384) != 0 ? value2.isMultiLine : false));
                    return false;
                }
                NumericFormFieldProperty<T> value3 = this.model.getValue();
                mutableStateFlow2.setValue(value3.copy((31999 & 1) != 0 ? value3.id : null, (31999 & 2) != 0 ? value3.label : null, (31999 & 4) != 0 ? value3.value : null, (31999 & 8) != 0 ? value3.display : null, (31999 & 16) != 0 ? value3.placeholder : null, (31999 & 32) != 0 ? value3.isRequired : false, (31999 & 64) != 0 ? value3.minValue : null, (31999 & 128) != 0 ? value3.maxValue : null, (31999 & 256) != 0 ? value3.isEnabled : false, (31999 & 512) != 0 ? value3.isReadOnly : false, (31999 & 1024) != 0 ? value3.isFocused : false, (31999 & 2048) != 0 ? value3.isVisible : false, (31999 & 4096) != 0 ? value3.validationError : null, (31999 & 8192) != 0 ? value3.valueModifiedDateTime : null, (31999 & 16384) != 0 ? value3.isMultiLine : false));
            }
        }
        return true;
    }

    @Override // com.cccis.cccone.xrfmobile.core.ui.componentModel.IFormFieldValidatable
    public void reset() {
        this._model.setValue(this.initialState);
    }
}
