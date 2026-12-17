package com.cccis.cccone.views.myAccount.viewmodel;

import android.os.Bundle;
import com.cccis.cccone.app.ui.compose.component.TextFieldProperty;
import com.cccis.cccone.constants.EventNames;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: EditMyAccountBundler.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tJ\u000e\u0010\n\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\tR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/cccis/cccone/views/myAccount/viewmodel/EditMyAccountBundler;", "", "viewModel", "Lcom/cccis/cccone/views/myAccount/viewmodel/MyAccountEditViewModel;", "<init>", "(Lcom/cccis/cccone/views/myAccount/viewmodel/MyAccountEditViewModel;)V", EventNames.EVENT_NAME_SAVE_MY_ACCOUNT, "", "outState", "Landroid/os/Bundle;", "restore", "savedInstanceState", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class EditMyAccountBundler {
    public static final int $stable = 8;
    private final MyAccountEditViewModel viewModel;

    public EditMyAccountBundler(MyAccountEditViewModel viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.viewModel = viewModel;
    }

    public final void save(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        outState.putString(EditMyAccountBundlerKt.getFIRST_NAME(), this.viewModel.getFirstName().getValue());
        outState.putString(EditMyAccountBundlerKt.getMIDDLE(), this.viewModel.getMiddle().getValue());
        outState.putString(EditMyAccountBundlerKt.getLAST_NAME(), this.viewModel.getLastName().getValue());
        outState.putString(EditMyAccountBundlerKt.getDISPLAY_NAME(), this.viewModel.getDisplayName().getValue());
        outState.putLong(EditMyAccountBundlerKt.getDATE_OF_BIRTH(), this.viewModel.getDateOfBirth().getValue().getTime());
    }

    public final void restore(Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(savedInstanceState, "savedInstanceState");
        TextFieldProperty<String> firstName = this.viewModel.getFirstName();
        String string = savedInstanceState.getString(EditMyAccountBundlerKt.getFIRST_NAME(), "");
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        firstName.setValue(string);
        TextFieldProperty<String> middle = this.viewModel.getMiddle();
        String string2 = savedInstanceState.getString(EditMyAccountBundlerKt.getMIDDLE(), "");
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        middle.setValue(string2);
        TextFieldProperty<String> lastName = this.viewModel.getLastName();
        String string3 = savedInstanceState.getString(EditMyAccountBundlerKt.getLAST_NAME(), "");
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        lastName.setValue(string3);
        TextFieldProperty<String> displayName = this.viewModel.getDisplayName();
        String string4 = savedInstanceState.getString(EditMyAccountBundlerKt.getDISPLAY_NAME(), "");
        Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
        displayName.setValue(string4);
        long j = savedInstanceState.getLong(EditMyAccountBundlerKt.getDATE_OF_BIRTH(), 0L);
        if (j != 0) {
            this.viewModel.getDateOfBirth().getValue().setTime(j);
        }
    }
}
