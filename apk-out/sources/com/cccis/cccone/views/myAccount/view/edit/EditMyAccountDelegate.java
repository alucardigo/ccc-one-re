package com.cccis.cccone.views.myAccount.view.edit;

import com.cccis.cccone.app.ui.compose.component.TextFieldProperty;
import com.cccis.cccone.views.workFile.areas.common.bottomSheet.BottomSheetPickerItem;
import com.google.firebase.analytics.FirebaseAnalytics;
import io.ktor.http.LinkHeader;
import java.util.Date;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: EditMyAccountView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H&J0\u0010\u0007\u001a\u00020\u00032\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\b\b\u0001\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0004\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH&J\b\u0010\u0010\u001a\u00020\u0003H&J\b\u0010\u0011\u001a\u00020\u0003H&J\b\u0010\u0012\u001a\u00020\u0003H&J\u0012\u0010\u0013\u001a\u00020\u00032\b\b\u0002\u0010\u0014\u001a\u00020\u0015H&J\u001c\u0010\u0016\u001a\u00020\u00032\n\u0010\u0017\u001a\u00060\u0018j\u0002`\u00192\u0006\u0010\u0014\u001a\u00020\u0015H&J\u0010\u0010\u001a\u001a\u00020\u00032\u0006\u0010\u001b\u001a\u00020\u0015H&¨\u0006\u001cÀ\u0006\u0003"}, d2 = {"Lcom/cccis/cccone/views/myAccount/view/edit/EditMyAccountDelegate;", "", "onDateOfBirthClick", "", "value", "Lcom/cccis/cccone/app/ui/compose/component/TextFieldProperty;", "Ljava/util/Date;", "onDropDownClick", FirebaseAnalytics.Param.ITEMS, "", "Lcom/cccis/cccone/views/workFile/areas/common/bottomSheet/BottomSheetPickerItem;", LinkHeader.Parameters.Title, "", "", "selectedType", "Lcom/cccis/cccone/views/myAccount/view/edit/EditMyAccountCurrentSelectedType;", "onDisplayNameInfoClick", "onPrimaryPhoneInfoClick", "onInvalidRequest", "tryUpdateEmployeeInfo", "retry", "", "onUpdateEmployeeInfoError", "exception", "Ljava/lang/Exception;", "Lkotlin/Exception;", "onClosed", "didSave", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface EditMyAccountDelegate {
    void onClosed(boolean didSave);

    void onDateOfBirthClick(TextFieldProperty<Date> value);

    void onDisplayNameInfoClick();

    void onDropDownClick(List<BottomSheetPickerItem> items, int title, String value, EditMyAccountCurrentSelectedType selectedType);

    void onInvalidRequest();

    void onPrimaryPhoneInfoClick();

    void onUpdateEmployeeInfoError(Exception exception, boolean retry);

    void tryUpdateEmployeeInfo(boolean retry);

    /* JADX INFO: compiled from: EditMyAccountView.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
    }

    static /* synthetic */ void tryUpdateEmployeeInfo$default(EditMyAccountDelegate editMyAccountDelegate, boolean z, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: tryUpdateEmployeeInfo");
        }
        if ((i & 1) != 0) {
            z = true;
        }
        editMyAccountDelegate.tryUpdateEmployeeInfo(z);
    }
}
