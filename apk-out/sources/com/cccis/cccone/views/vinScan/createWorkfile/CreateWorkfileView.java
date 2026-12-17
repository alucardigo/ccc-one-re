package com.cccis.cccone.views.vinScan.createWorkfile;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ScrollView;
import android.widget.TextView;
import com.cccis.cccone.R;
import com.cccis.cccone.databinding.CreateWorkfileViewBinding;
import com.cccis.cccone.views.workFile.WorkfileInputFiltersKt;
import com.cccis.framework.ui.widget.ClearableEditTextController;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CreateWorkfileView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u000e\u00106\u001a\u0002072\u0006\u00108\u001a\u000209J\u0006\u0010:\u001a\u000207J\u0006\u0010;\u001a\u000207J\u0010\u0010<\u001a\u0002072\u0006\u0010=\u001a\u00020>H\u0003R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\f\u001a\u00020\r8F¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0010\u001a\u00020\u00118F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0014\u001a\u00020\u00158F¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0018\u001a\u00020\u00158F¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u0017R\u0011\u0010\u001a\u001a\u00020\u001b8F¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\u001e\u001a\u00020\u001b8F¢\u0006\u0006\u001a\u0004\b\u001f\u0010\u001dR\u0011\u0010 \u001a\u00020\u001b8F¢\u0006\u0006\u001a\u0004\b!\u0010\u001dR\u0011\u0010\"\u001a\u00020\u001b8F¢\u0006\u0006\u001a\u0004\b#\u0010\u001dR\u0011\u0010$\u001a\u00020\u001b8F¢\u0006\u0006\u001a\u0004\b%\u0010\u001dR\u0011\u0010&\u001a\u00020'8F¢\u0006\u0006\u001a\u0004\b(\u0010)R\u0011\u0010*\u001a\u00020'8F¢\u0006\u0006\u001a\u0004\b+\u0010)R\u0011\u0010,\u001a\u00020'8F¢\u0006\u0006\u001a\u0004\b-\u0010)R\u0011\u0010.\u001a\u00020'8F¢\u0006\u0006\u001a\u0004\b/\u0010)R\u0011\u00100\u001a\u00020'8F¢\u0006\u0006\u001a\u0004\b1\u0010)R\u0011\u00102\u001a\u000203¢\u0006\b\n\u0000\u001a\u0004\b4\u00105¨\u0006?"}, d2 = {"Lcom/cccis/cccone/views/vinScan/createWorkfile/CreateWorkfileView;", "Landroid/widget/ScrollView;", "ctx", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyle", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "binding", "Lcom/cccis/cccone/databinding/CreateWorkfileViewBinding;", "createWorkfileBtn", "Landroid/widget/Button;", "getCreateWorkfileBtn", "()Landroid/widget/Button;", "focusHandle", "Landroid/view/View;", "getFocusHandle", "()Landroid/view/View;", "vinLabel", "Landroid/widget/TextView;", "getVinLabel", "()Landroid/widget/TextView;", "vehicleDescription", "getVehicleDescription", "firstNameEditText", "Lcom/google/android/material/textfield/TextInputEditText;", "getFirstNameEditText", "()Lcom/google/android/material/textfield/TextInputEditText;", "lastNameEditText", "getLastNameEditText", "companyNameEditText", "getCompanyNameEditText", "emailEditText", "getEmailEditText", "phoneNumberEditText", "getPhoneNumberEditText", "firstNameTextInputLayout", "Lcom/google/android/material/textfield/TextInputLayout;", "getFirstNameTextInputLayout", "()Lcom/google/android/material/textfield/TextInputLayout;", "lastNameTextInputLayout", "getLastNameTextInputLayout", "companyNameTextInputLayout", "getCompanyNameTextInputLayout", "emailTextInputLayout", "getEmailTextInputLayout", "phoneNumberTextInputLayout", "getPhoneNumberTextInputLayout", "clearableEditTextController", "Lcom/cccis/framework/ui/widget/ClearableEditTextController;", "getClearableEditTextController", "()Lcom/cccis/framework/ui/widget/ClearableEditTextController;", "setDataSource", "", "viewModel", "Lcom/cccis/cccone/views/vinScan/createWorkfile/CreateWorkfileViewModel;", "setupEditTexts", "yieldAllFocus", "yieldFocusIfNeeded", "editText", "Landroid/widget/EditText;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class CreateWorkfileView extends ScrollView {
    public static final int $stable = 8;
    private final CreateWorkfileViewBinding binding;
    private final ClearableEditTextController clearableEditTextController;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CreateWorkfileView(Context ctx) {
        this(ctx, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CreateWorkfileView(Context ctx, AttributeSet attributeSet) {
        this(ctx, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CreateWorkfileView(Context ctx, AttributeSet attributeSet, int i) {
        super(ctx, attributeSet, i);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        CreateWorkfileViewBinding createWorkfileViewBindingInflate = CreateWorkfileViewBinding.inflate(LayoutInflater.from(getContext()), this, true);
        Intrinsics.checkNotNullExpressionValue(createWorkfileViewBindingInflate, "inflate(...)");
        this.binding = createWorkfileViewBindingInflate;
        this.clearableEditTextController = new ClearableEditTextController(ctx, R.color.primaryBlue);
        setFillViewport(true);
    }

    public /* synthetic */ CreateWorkfileView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    public final Button getCreateWorkfileBtn() {
        Button createWorkfileBtn = this.binding.createWorkfileBtn;
        Intrinsics.checkNotNullExpressionValue(createWorkfileBtn, "createWorkfileBtn");
        return createWorkfileBtn;
    }

    public final View getFocusHandle() {
        View focusHandle = this.binding.focusHandle;
        Intrinsics.checkNotNullExpressionValue(focusHandle, "focusHandle");
        return focusHandle;
    }

    public final TextView getVinLabel() {
        TextView vinLabel = this.binding.vinLabel;
        Intrinsics.checkNotNullExpressionValue(vinLabel, "vinLabel");
        return vinLabel;
    }

    public final TextView getVehicleDescription() {
        TextView vehicleDescription = this.binding.vehicleDescription;
        Intrinsics.checkNotNullExpressionValue(vehicleDescription, "vehicleDescription");
        return vehicleDescription;
    }

    public final TextInputEditText getFirstNameEditText() {
        TextInputEditText firstNameEditText = this.binding.firstNameEditText;
        Intrinsics.checkNotNullExpressionValue(firstNameEditText, "firstNameEditText");
        return firstNameEditText;
    }

    public final TextInputEditText getLastNameEditText() {
        TextInputEditText lastNameEditText = this.binding.lastNameEditText;
        Intrinsics.checkNotNullExpressionValue(lastNameEditText, "lastNameEditText");
        return lastNameEditText;
    }

    public final TextInputEditText getCompanyNameEditText() {
        TextInputEditText companyNameEditText = this.binding.companyNameEditText;
        Intrinsics.checkNotNullExpressionValue(companyNameEditText, "companyNameEditText");
        return companyNameEditText;
    }

    public final TextInputEditText getEmailEditText() {
        TextInputEditText emailEditText = this.binding.emailEditText;
        Intrinsics.checkNotNullExpressionValue(emailEditText, "emailEditText");
        return emailEditText;
    }

    public final TextInputEditText getPhoneNumberEditText() {
        TextInputEditText phoneNumberEditText = this.binding.phoneNumberEditText;
        Intrinsics.checkNotNullExpressionValue(phoneNumberEditText, "phoneNumberEditText");
        return phoneNumberEditText;
    }

    public final TextInputLayout getFirstNameTextInputLayout() {
        TextInputLayout firstNameTextInputLayout = this.binding.firstNameTextInputLayout;
        Intrinsics.checkNotNullExpressionValue(firstNameTextInputLayout, "firstNameTextInputLayout");
        return firstNameTextInputLayout;
    }

    public final TextInputLayout getLastNameTextInputLayout() {
        TextInputLayout lastNameTextInputLayout = this.binding.lastNameTextInputLayout;
        Intrinsics.checkNotNullExpressionValue(lastNameTextInputLayout, "lastNameTextInputLayout");
        return lastNameTextInputLayout;
    }

    public final TextInputLayout getCompanyNameTextInputLayout() {
        TextInputLayout companyNameTextInputLayout = this.binding.companyNameTextInputLayout;
        Intrinsics.checkNotNullExpressionValue(companyNameTextInputLayout, "companyNameTextInputLayout");
        return companyNameTextInputLayout;
    }

    public final TextInputLayout getEmailTextInputLayout() {
        TextInputLayout emailTextInputLayout = this.binding.emailTextInputLayout;
        Intrinsics.checkNotNullExpressionValue(emailTextInputLayout, "emailTextInputLayout");
        return emailTextInputLayout;
    }

    public final TextInputLayout getPhoneNumberTextInputLayout() {
        TextInputLayout phoneNumberTextInputLayout = this.binding.phoneNumberTextInputLayout;
        Intrinsics.checkNotNullExpressionValue(phoneNumberTextInputLayout, "phoneNumberTextInputLayout");
        return phoneNumberTextInputLayout;
    }

    public final ClearableEditTextController getClearableEditTextController() {
        return this.clearableEditTextController;
    }

    public final void setDataSource(CreateWorkfileViewModel viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        getVinLabel().setText(viewModel.getVin());
        getVehicleDescription().setText(viewModel.getVehicleDescription());
    }

    public final void setupEditTexts() {
        getFirstNameEditText().setFilters(WorkfileInputFiltersKt.createPhotoLabelInputFilters());
        getLastNameEditText().setFilters(WorkfileInputFiltersKt.createPhotoLabelInputFilters());
        getCompanyNameEditText().setFilters(WorkfileInputFiltersKt.createPhotoLabelInputFilters());
        getEmailEditText().setFilters(WorkfileInputFiltersKt.createPhotoLabelInputFilters());
        this.clearableEditTextController.configureClearableEditTextViews(getFirstNameEditText(), getLastNameEditText(), getCompanyNameEditText(), getEmailEditText(), getPhoneNumberEditText());
    }

    public final void yieldAllFocus() {
        yieldFocusIfNeeded(getFirstNameEditText());
        yieldFocusIfNeeded(getLastNameEditText());
        yieldFocusIfNeeded(getCompanyNameEditText());
        yieldFocusIfNeeded(getEmailEditText());
        yieldFocusIfNeeded(getPhoneNumberEditText());
    }

    private final void yieldFocusIfNeeded(EditText editText) {
        if (editText.hasFocus()) {
            editText.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
            editText.setOnTouchListener(null);
        }
    }
}
