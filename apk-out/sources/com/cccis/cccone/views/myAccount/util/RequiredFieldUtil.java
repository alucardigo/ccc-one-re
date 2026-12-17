package com.cccis.cccone.views.myAccount.util;

import androidx.autofill.HintConstants;
import com.cccis.cccone.app.AppViewModel;
import com.cccis.cccone.p002domainobjects.ReferenceData;
import com.cccis.cccone.p002domainobjects.requiredField.InputField;
import com.cccis.cccone.p002domainobjects.requiredField.InputFieldCategory;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RequiredFieldUtil.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0007\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/cccis/cccone/views/myAccount/util/RequiredFieldUtil;", "", "<init>", "()V", "Companion", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class RequiredFieldUtil {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final List<String> hrPayRequiredFields = CollectionsKt.listOf((Object[]) new String[]{"address1", "city", RemoteConfigConstants.ResponseFieldKey.STATE, HintConstants.AUTOFILL_HINT_POSTAL_CODE, "primaryEmail", "birthDate"});

    /* JADX INFO: compiled from: RequiredFieldUtil.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0006J \u0010\f\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u0006H\u0002R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/cccis/cccone/views/myAccount/util/RequiredFieldUtil$Companion;", "", "<init>", "()V", "hrPayRequiredFields", "", "", "isEmployeeFieldRequired", "", "appVM", "Lcom/cccis/cccone/app/AppViewModel;", "field", "isFieldRequired", "appVm", "category", "fieldName", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final boolean isEmployeeFieldRequired(AppViewModel appVM, String field) {
            Intrinsics.checkNotNullParameter(appVM, "appVM");
            Intrinsics.checkNotNullParameter(field, "field");
            if (appVM.hasHrPayFeature() && RequiredFieldUtil.hrPayRequiredFields.contains(field)) {
                return true;
            }
            return isFieldRequired(appVM, "Employee", field);
        }

        private final boolean isFieldRequired(AppViewModel appVm, String category, String fieldName) {
            InputFieldCategory inputFieldCategory;
            Object next;
            ReferenceData cachedReferenceData = appVm.provideReferenceDataService().getCachedReferenceData();
            if (cachedReferenceData != null) {
                ArrayList<InputFieldCategory> items = cachedReferenceData.inputFieldCategories.items;
                Intrinsics.checkNotNullExpressionValue(items, "items");
                Iterator<T> it = items.iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (!Intrinsics.areEqual(((InputFieldCategory) next).getName(), category));
                inputFieldCategory = (InputFieldCategory) next;
            } else {
                inputFieldCategory = null;
            }
            InputField inputField = inputFieldCategory != null ? inputFieldCategory.getFields().get(fieldName) : null;
            if (inputField != null) {
                return inputField.getIsRequired();
            }
            return false;
        }
    }
}
