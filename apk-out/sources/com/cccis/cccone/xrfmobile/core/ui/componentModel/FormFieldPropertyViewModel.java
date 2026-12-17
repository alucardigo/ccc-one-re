package com.cccis.cccone.xrfmobile.core.ui.componentModel;

import com.cccis.cccone.xrfmobile.core.date.DateTime_ExtKt;
import com.cccis.cccone.xrfmobile.core.tracing.ITracer;
import com.cccis.cccone.xrfmobile.core.tracing.TracerKt;
import com.google.firebase.messaging.Constants;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import kotlinx.datetime.LocalDateTime;

/* JADX INFO: compiled from: FormFieldProperty.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000f\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u00020\u0003B1\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005\u0012\u001a\b\u0002\u0010\u0006\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00018\u0000\u0012\u0006\u0012\u0004\u0018\u00010\b\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00018\u00002\u0006\u0010\u0014\u001a\u00020\u0015¢\u0006\u0002\u0010\u0016J\u000e\u0010\u0017\u001a\u00020\u00122\u0006\u0010\u0018\u001a\u00020\u0019J\u000e\u0010\u001a\u001a\u00020\u00122\u0006\u0010\u001b\u001a\u00020\u0019J\u000e\u0010\u001c\u001a\u00020\u00122\u0006\u0010\u001d\u001a\u00020\u0019J\u000e\u0010\u001e\u001a\u00020\u00122\u0006\u0010\u001f\u001a\u00020\u0019J\u0010\u0010 \u001a\u00020\u00192\u0006\u0010!\u001a\u00020\u0019H\u0016J\u0014\u0010\"\u001a\u00020\u00122\f\u0010#\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005J\b\u0010$\u001a\u00020\u0012H\u0016J\u0017\u0010%\u001a\u00020\u00192\b\u0010&\u001a\u0004\u0018\u00018\u0000H\u0002¢\u0006\u0002\u0010'R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R \u0010\u0006\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00018\u0000\u0012\u0006\u0012\u0004\u0018\u00010\b\u0018\u00010\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00050\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u001d\u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00050\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006("}, d2 = {"Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/FormFieldPropertyViewModel;", "T", "", "Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/IFormFieldValidatable;", "initialState", "Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/FormFieldProperty;", "onValidate", "Lkotlin/Function1;", "Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/FormFieldValidationError;", "<init>", "(Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/FormFieldProperty;Lkotlin/jvm/functions/Function1;)V", "_model", "Lkotlinx/coroutines/flow/MutableStateFlow;", "model", "Lkotlinx/coroutines/flow/StateFlow;", "getModel", "()Lkotlinx/coroutines/flow/StateFlow;", "onValueChanged", "", "newValue", Constants.ScionAnalytics.MessageType.DISPLAY_NOTIFICATION, "", "(Ljava/lang/Object;Ljava/lang/String;)V", "onVisibilityChanged", "isVisible", "", "onFocusChanged", "isFocused", "onReadOnlyChanged", "isReadOnly", "onEnabledChanged", "enabled", "validate", "skipRequiredField", "updateState", RemoteConfigConstants.ResponseFieldKey.STATE, "reset", "isValueNullOrEmptyString", "value", "(Ljava/lang/Object;)Z", "core"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class FormFieldPropertyViewModel<T> implements IFormFieldValidatable {
    private final MutableStateFlow<FormFieldProperty<T>> _model;
    private final FormFieldProperty<T> initialState;
    private final StateFlow<FormFieldProperty<T>> model;
    private final Function1<T, FormFieldValidationError> onValidate;

    /* JADX WARN: Multi-variable type inference failed */
    public FormFieldPropertyViewModel(FormFieldProperty<T> initialState, Function1<? super T, ? extends FormFieldValidationError> function1) {
        Intrinsics.checkNotNullParameter(initialState, "initialState");
        this.initialState = initialState;
        this.onValidate = function1;
        MutableStateFlow<FormFieldProperty<T>> MutableStateFlow = StateFlowKt.MutableStateFlow(initialState);
        this._model = MutableStateFlow;
        this.model = FlowKt.asStateFlow(MutableStateFlow);
    }

    public /* synthetic */ FormFieldPropertyViewModel(FormFieldProperty formFieldProperty, Function1 function1, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(formFieldProperty, (i & 2) != 0 ? null : function1);
    }

    public final StateFlow<FormFieldProperty<T>> getModel() {
        return this.model;
    }

    public final void onValueChanged(T newValue, String display) {
        Intrinsics.checkNotNullParameter(display, "display");
        ITracer.traceDebug$default(TracerKt.getTracerX(), "onValueChanged: " + this + ", newValue: " + newValue + ", oldValue: " + this._model.getValue().getValue() + ", display: " + display, null, 2, null);
        this._model.setValue(FormFieldProperty.copy$default(this.model.getValue(), null, null, newValue, display, null, false, null, null, null, false, false, false, false, (this._model.getValue().isRequired() && isValueNullOrEmptyString(newValue)) ? this._model.getValue().getValidationError() : null, DateTime_ExtKt.now(LocalDateTime.INSTANCE), false, null, 106483, null));
        IFormFieldValidatable.validate$default(this, false, 1, null);
    }

    public final void onVisibilityChanged(boolean isVisible) {
        this._model.setValue(FormFieldProperty.copy$default(this.model.getValue(), null, null, null, null, null, false, null, null, null, false, false, false, isVisible, null, null, false, null, 126975, null));
    }

    public final void onFocusChanged(boolean isFocused) {
        this._model.setValue(FormFieldProperty.copy$default(this.model.getValue(), null, null, null, null, null, false, null, null, null, false, false, isFocused, false, null, null, false, null, 129023, null));
    }

    public final void onReadOnlyChanged(boolean isReadOnly) {
        this._model.setValue(FormFieldProperty.copy$default(this.model.getValue(), null, null, null, null, null, false, null, null, null, false, isReadOnly, false, false, null, null, false, null, 130047, null));
    }

    public final void onEnabledChanged(boolean enabled) {
        this._model.setValue(FormFieldProperty.copy$default(this.model.getValue(), null, null, null, null, null, false, null, null, null, enabled, false, false, false, null, null, false, null, 130559, null));
    }

    @Override // com.cccis.cccone.xrfmobile.core.ui.componentModel.IFormFieldValidatable
    public boolean validate(boolean skipRequiredField) {
        boolean z;
        if (skipRequiredField || !this.model.getValue().isRequired()) {
            z = true;
        } else {
            boolean zIsValueNullOrEmptyString = isValueNullOrEmptyString(this.model.getValue().getValue());
            StateFlow<FormFieldProperty<T>> stateFlow = this.model;
            if (zIsValueNullOrEmptyString) {
                String label = stateFlow.getValue().getLabel();
                String label2 = (label == null || label.length() == 0) ? "Field" : this.model.getValue().getLabel();
                this._model.setValue(FormFieldProperty.copy$default(this.model.getValue(), null, null, null, null, null, false, null, null, null, false, false, false, false, new RequiredFieldValidationError(label2 + " Required.", null, 2, null), null, false, null, 122879, null));
                z = false;
            } else {
                if (stateFlow.getValue().getValidationError() != null) {
                    this._model.setValue(FormFieldProperty.copy$default(this.model.getValue(), null, null, null, null, null, false, null, null, null, false, false, false, false, null, null, false, null, 122879, null));
                }
                z = true;
            }
        }
        if (!z) {
            return z;
        }
        Function1<T, FormFieldValidationError> function1 = this.onValidate;
        FormFieldValidationError formFieldValidationError = function1 != null ? (FormFieldValidationError) function1.invoke(this.model.getValue().getValue()) : null;
        this._model.setValue(FormFieldProperty.copy$default(this.model.getValue(), null, null, null, null, null, false, null, null, null, false, false, false, false, formFieldValidationError, null, false, null, 122879, null));
        return formFieldValidationError == null;
    }

    public final void updateState(FormFieldProperty<T> state) {
        Intrinsics.checkNotNullParameter(state, "state");
        this._model.setValue(state);
    }

    @Override // com.cccis.cccone.xrfmobile.core.ui.componentModel.IFormFieldValidatable
    public void reset() {
        this._model.setValue(this.initialState);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final boolean isValueNullOrEmptyString(T value) {
        String string;
        if (value == 0) {
            return true;
        }
        if (Reflection.getOrCreateKotlinClass(String.class).isInstance(value)) {
            String str = value instanceof String ? (String) value : null;
            if (str != null && (string = StringsKt.trim((CharSequence) str).toString()) != null && string.length() == 0) {
                return true;
            }
        }
        return false;
    }
}
