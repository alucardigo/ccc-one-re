package com.cccis.cccone.xrfmobile.core.ui.componentModel;

import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: DropDownFieldProperty.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\b\t\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u00020\u0003B1\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005\u0012\u001a\b\u0002\u0010\u0006\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00018\u0000\u0012\u0006\u0012\u0004\u0018\u00010\b\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u0016\u0010\u0011\u001a\u00020\u00122\u000e\u0010\u0013\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0014J\u0010\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0016H\u0016J\b\u0010\u0018\u001a\u00020\u0012H\u0016J\u001b\u0010\u0019\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00142\u0006\u0010\u001a\u001a\u00028\u0000¢\u0006\u0002\u0010\u001bJ\u001a\u0010\u001c\u001a\u00020\u00122\u0012\u0010\u001d\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00140\u001eJ\u000e\u0010\u001f\u001a\u00020\u00122\u0006\u0010 \u001a\u00020\u0016J\u000e\u0010!\u001a\u00020\u00122\u0006\u0010\"\u001a\u00020\u0016J\u000e\u0010#\u001a\u00020\u00122\u0006\u0010$\u001a\u00020\u0016J\u000e\u0010%\u001a\u00020\u00122\u0006\u0010&\u001a\u00020\u0016R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R \u0010\u0006\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00018\u0000\u0012\u0006\u0012\u0004\u0018\u00010\b\u0018\u00010\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00050\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u001d\u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00050\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006'"}, d2 = {"Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/DropDownFormFieldPropertyViewModel;", "T", "", "Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/IFormFieldValidatable;", "initialState", "Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/DropDownFieldProperty;", "onValidate", "Lkotlin/Function1;", "Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/FormFieldValidationError;", "<init>", "(Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/DropDownFieldProperty;Lkotlin/jvm/functions/Function1;)V", "_model", "Lkotlinx/coroutines/flow/MutableStateFlow;", "model", "Lkotlinx/coroutines/flow/StateFlow;", "getModel", "()Lkotlinx/coroutines/flow/StateFlow;", "onValueChanged", "", "newValue", "Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/PickerItem;", "validate", "", "skipRequiredField", "reset", "findPickerItem", "item", "(Ljava/lang/Object;)Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/PickerItem;", "updateItems", FirebaseAnalytics.Param.ITEMS, "", "onReadOnlyChanged", "isReadOnly", "onEnabledChanged", "enabled", "onVisibilityChanged", "isVisible", "onFocusChanged", "isFocused", "core"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class DropDownFormFieldPropertyViewModel<T> implements IFormFieldValidatable {
    private final MutableStateFlow<DropDownFieldProperty<T>> _model;
    private final DropDownFieldProperty<T> initialState;
    private final StateFlow<DropDownFieldProperty<T>> model;
    private final Function1<T, FormFieldValidationError> onValidate;

    /* JADX WARN: Multi-variable type inference failed */
    public DropDownFormFieldPropertyViewModel(DropDownFieldProperty<T> initialState, Function1<? super T, ? extends FormFieldValidationError> function1) {
        Intrinsics.checkNotNullParameter(initialState, "initialState");
        this.initialState = initialState;
        this.onValidate = function1;
        MutableStateFlow<DropDownFieldProperty<T>> MutableStateFlow = StateFlowKt.MutableStateFlow(initialState);
        this._model = MutableStateFlow;
        this.model = FlowKt.asStateFlow(MutableStateFlow);
    }

    public /* synthetic */ DropDownFormFieldPropertyViewModel(DropDownFieldProperty dropDownFieldProperty, Function1 function1, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(dropDownFieldProperty, (i & 2) != 0 ? null : function1);
    }

    public final StateFlow<DropDownFieldProperty<T>> getModel() {
        return this.model;
    }

    public final void onValueChanged(PickerItem<T> newValue) {
        FormFieldValidationError validationError = (this._model.getValue().isRequired() && newValue == null) ? this._model.getValue().getValidationError() : null;
        PickerItem pickerItemCopy$default = newValue != null ? PickerItem.copy$default(newValue, null, null, null, true, 7, null) : null;
        List<PickerItem<T>> items = this._model.getValue().getItems();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(items, 10));
        Iterator<T> it = items.iterator();
        while (it.hasNext()) {
            PickerItem pickerItemCopy$default2 = (PickerItem) it.next();
            if (pickerItemCopy$default2.isSelected()) {
                pickerItemCopy$default2 = PickerItem.copy$default(pickerItemCopy$default2, null, null, null, false, 7, null);
            } else {
                if (Intrinsics.areEqual(pickerItemCopy$default2.getId(), pickerItemCopy$default != null ? pickerItemCopy$default.getId() : null)) {
                    pickerItemCopy$default2 = pickerItemCopy$default;
                }
            }
            arrayList.add(pickerItemCopy$default2);
        }
        MutableStateFlow<DropDownFieldProperty<T>> mutableStateFlow = this._model;
        mutableStateFlow.setValue(DropDownFieldProperty.copy$default(mutableStateFlow.getValue(), null, null, pickerItemCopy$default, null, arrayList, false, false, false, false, false, validationError, 1003, null));
        IFormFieldValidatable.validate$default(this, false, 1, null);
    }

    @Override // com.cccis.cccone.xrfmobile.core.ui.componentModel.IFormFieldValidatable
    public boolean validate(boolean skipRequiredField) {
        boolean z;
        Function1<T, FormFieldValidationError> function1;
        if (skipRequiredField || !this.model.getValue().isRequired()) {
            z = true;
        } else if (this.model.getValue().getSelectedItem() == null) {
            this._model.setValue(DropDownFieldProperty.copy$default(this.model.getValue(), null, null, null, null, null, false, false, false, false, false, new RequiredFieldValidationError(null, null, 3, null), 1023, null));
            z = false;
        } else {
            if (this.model.getValue().getValidationError() != null) {
                this._model.setValue(DropDownFieldProperty.copy$default(this.model.getValue(), null, null, null, null, null, false, false, false, false, false, null, 1023, null));
            }
            z = true;
        }
        if (z && (function1 = this.onValidate) != null) {
            PickerItem<T> selectedItem = this.model.getValue().getSelectedItem();
            FormFieldValidationError formFieldValidationError = (FormFieldValidationError) function1.invoke(selectedItem != null ? selectedItem.getValue() : null);
            if (formFieldValidationError != null) {
                this._model.setValue(DropDownFieldProperty.copy$default(this.model.getValue(), null, null, null, null, null, false, false, false, false, false, formFieldValidationError, 1023, null));
                return false;
            }
        }
        return z;
    }

    @Override // com.cccis.cccone.xrfmobile.core.ui.componentModel.IFormFieldValidatable
    public void reset() {
        this._model.setValue(this.initialState);
    }

    public final PickerItem<T> findPickerItem(T item) {
        T next;
        Intrinsics.checkNotNullParameter(item, "item");
        Iterator<T> it = this.model.getValue().getItems().iterator();
        while (it.hasNext()) {
            next = it.next();
            if (Intrinsics.areEqual(((PickerItem) next).getValue(), item)) {
                return next;
            }
        }
        next = (T) null;
        return next;
    }

    public final void updateItems(List<PickerItem<T>> items) {
        Intrinsics.checkNotNullParameter(items, "items");
        this._model.setValue(DropDownFieldProperty.copy$default(this.model.getValue(), null, null, null, null, items, false, false, false, false, false, null, 2031, null));
    }

    public final void onReadOnlyChanged(boolean isReadOnly) {
        this._model.setValue(DropDownFieldProperty.copy$default(this.model.getValue(), null, null, null, null, null, false, false, isReadOnly, false, false, null, 1919, null));
    }

    public final void onEnabledChanged(boolean enabled) {
        this._model.setValue(DropDownFieldProperty.copy$default(this.model.getValue(), null, null, null, null, null, false, enabled, false, false, false, null, 1983, null));
    }

    public final void onVisibilityChanged(boolean isVisible) {
        this._model.setValue(DropDownFieldProperty.copy$default(this.model.getValue(), null, null, null, null, null, false, false, false, false, isVisible, null, 1535, null));
    }

    public final void onFocusChanged(boolean isFocused) {
        this._model.setValue(DropDownFieldProperty.copy$default(this.model.getValue(), null, null, null, null, null, false, false, false, isFocused, false, null, 1791, null));
    }
}
