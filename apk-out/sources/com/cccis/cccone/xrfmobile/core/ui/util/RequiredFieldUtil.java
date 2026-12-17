package com.cccis.cccone.xrfmobile.core.ui.util;

import com.cccis.cccone.xrfmobile.core.ui.componentModel.DropDownFieldProperty;
import com.cccis.cccone.xrfmobile.core.ui.componentModel.DropDownFormFieldPropertyViewModel;
import com.cccis.cccone.xrfmobile.core.ui.componentModel.FormFieldProperty;
import com.cccis.cccone.xrfmobile.core.ui.componentModel.FormFieldPropertyViewModel;
import com.cccis.cccone.xrfmobile.core.ui.componentModel.FormFieldValidationError;
import com.cccis.cccone.xrfmobile.core.ui.componentModel.IFormFieldValidatable;
import com.cccis.cccone.xrfmobile.core.ui.componentModel.NumericFormFieldProperty;
import com.cccis.cccone.xrfmobile.core.ui.componentModel.NumericFormFieldPropertyViewModel;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RequiredFieldUtil.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/cccis/cccone/xrfmobile/core/ui/util/RequiredFieldUtil;", "", "<init>", "()V", "Companion", "core"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class RequiredFieldUtil {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: compiled from: RequiredFieldUtil.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¨\u0006\t"}, d2 = {"Lcom/cccis/cccone/xrfmobile/core/ui/util/RequiredFieldUtil$Companion;", "", "<init>", "()V", "getFirstRequiredFieldError", "", "fields", "", "Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/IFormFieldValidatable;", "core"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final String getFirstRequiredFieldError(List<? extends IFormFieldValidatable> fields) {
            String message;
            String label;
            boolean hasRequiredFieldError;
            Intrinsics.checkNotNullParameter(fields, "fields");
            Iterator<? extends IFormFieldValidatable> it = fields.iterator();
            while (true) {
                message = null;
                if (!it.hasNext()) {
                    break;
                }
                IFormFieldValidatable next = it.next();
                if (next instanceof FormFieldPropertyViewModel) {
                    FormFieldPropertyViewModel formFieldPropertyViewModel = (FormFieldPropertyViewModel) next;
                    label = ((FormFieldProperty) formFieldPropertyViewModel.getModel().getValue()).getLabel();
                    FormFieldValidationError validationError = ((FormFieldProperty) formFieldPropertyViewModel.getModel().getValue()).getValidationError();
                    message = validationError != null ? validationError.getMessage() : null;
                    hasRequiredFieldError = ((FormFieldProperty) formFieldPropertyViewModel.getModel().getValue()).getHasRequiredFieldError();
                } else if (next instanceof NumericFormFieldPropertyViewModel) {
                    NumericFormFieldPropertyViewModel numericFormFieldPropertyViewModel = (NumericFormFieldPropertyViewModel) next;
                    label = ((NumericFormFieldProperty) numericFormFieldPropertyViewModel.getModel().getValue()).getLabel();
                    FormFieldValidationError validationError2 = ((NumericFormFieldProperty) numericFormFieldPropertyViewModel.getModel().getValue()).getValidationError();
                    message = validationError2 != null ? validationError2.getMessage() : null;
                    hasRequiredFieldError = ((NumericFormFieldProperty) numericFormFieldPropertyViewModel.getModel().getValue()).getHasRequiredFieldError();
                } else if (next instanceof DropDownFormFieldPropertyViewModel) {
                    DropDownFormFieldPropertyViewModel dropDownFormFieldPropertyViewModel = (DropDownFormFieldPropertyViewModel) next;
                    label = ((DropDownFieldProperty) dropDownFormFieldPropertyViewModel.getModel().getValue()).getLabel();
                    FormFieldValidationError validationError3 = ((DropDownFieldProperty) dropDownFormFieldPropertyViewModel.getModel().getValue()).getValidationError();
                    message = validationError3 != null ? validationError3.getMessage() : null;
                    hasRequiredFieldError = ((DropDownFieldProperty) dropDownFormFieldPropertyViewModel.getModel().getValue()).getHasRequiredFieldError();
                } else {
                    continue;
                }
                if (hasRequiredFieldError) {
                    if (message != null) {
                        break;
                    }
                    return label + " is required.";
                }
            }
            return message;
        }
    }
}
