package com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.common;

import androidx.lifecycle.ViewModel;
import com.cccis.cccone.constants.SettingKeys;
import com.cccis.cccone.p002domainobjects.WorkFile;
import com.cccis.cccone.p002domainobjects.WorkFileSopItem;
import com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.common.ISopItemFragment;
import com.cccis.framework.core.android.configuration.UserSettingsService;
import com.cccis.framework.core.common.api.Tracer;
import java.lang.ref.WeakReference;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: SopItemBaseModels.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0002\b'\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u0005B\u0017\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u00103\u001a\u0002042\u0006\u00105\u001a\u000206H\u0017J\u0010\u00107\u001a\u0002042\u0006\u00108\u001a\u000209H\u0016R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u001e\u0010\u0010\u001a\u00020\u00118\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0016\u001a\u00020\u0017¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\u001a\u001a\u00020\u0017¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0019R\u0011\u0010\u001c\u001a\u00020\u001d¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0016\u0010 \u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010!X\u0082\u000e¢\u0006\u0002\n\u0000R(\u0010#\u001a\u0004\u0018\u00010\u00022\b\u0010\"\u001a\u0004\u0018\u00010\u00028V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\u001b\u0010(\u001a\u00020)8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b(\u0010*R\u001b\u0010-\u001a\u00020\u00178VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b/\u0010,\u001a\u0004\b.\u0010\u0019R\u001d\u00100\u001a\u0004\u0018\u00010\u00178VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b2\u0010,\u001a\u0004\b1\u0010\u0019R\u0014\u0010:\u001a\u00020)X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b:\u0010*¨\u0006;"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/checklistTab/sopItemDetail/common/SopItemBaseModel;", "F", "Lcom/cccis/cccone/views/workFile/areas/checklistTab/sopItemDetail/common/ISopItemFragment;", "Landroidx/lifecycle/ViewModel;", "Lcom/cccis/cccone/views/workFile/areas/checklistTab/sopItemDetail/common/ISopItemModel;", "Lcom/cccis/cccone/views/workFile/areas/checklistTab/sopItemDetail/common/SopItemUpdateHandler;", "sopItem", "Lcom/cccis/cccone/domainobjects/WorkFileSopItem;", "workfile", "Lcom/cccis/cccone/domainobjects/WorkFile;", "<init>", "(Lcom/cccis/cccone/domainobjects/WorkFileSopItem;Lcom/cccis/cccone/domainobjects/WorkFile;)V", "getSopItem", "()Lcom/cccis/cccone/domainobjects/WorkFileSopItem;", "getWorkfile", "()Lcom/cccis/cccone/domainobjects/WorkFile;", "userSettingsService", "Lcom/cccis/framework/core/android/configuration/UserSettingsService;", "getUserSettingsService", "()Lcom/cccis/framework/core/android/configuration/UserSettingsService;", "setUserSettingsService", "(Lcom/cccis/framework/core/android/configuration/UserSettingsService;)V", "typeName", "", "getTypeName", "()Ljava/lang/String;", "defaultName", "getDefaultName", "sopItemID", "", "getSopItemID", "()I", "fragRef", "Ljava/lang/ref/WeakReference;", "ref", "baseFragment", "getBaseFragment", "()Lcom/cccis/cccone/views/workFile/areas/checklistTab/sopItemDetail/common/ISopItemFragment;", "setBaseFragment", "(Lcom/cccis/cccone/views/workFile/areas/checklistTab/sopItemDetail/common/ISopItemFragment;)V", "isAlternateLanguageEnabled", "", "()Z", "isAlternateLanguageEnabled$delegate", "Lkotlin/Lazy;", "nameLabel", "getNameLabel", "nameLabel$delegate", "descriptionLabel", "getDescriptionLabel", "descriptionLabel$delegate", "onSopItemUpdated", "", "result", "Lcom/cccis/cccone/views/workFile/areas/checklistTab/sopItemDetail/common/SopItemUpdateResult;", "onSopItemUpdateError", "throwable", "", "isDirty", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class SopItemBaseModel<F extends ISopItemFragment> extends ViewModel implements ISopItemModel, SopItemUpdateHandler {
    public static final int $stable = 8;
    private final String defaultName;

    /* JADX INFO: renamed from: descriptionLabel$delegate, reason: from kotlin metadata */
    private final Lazy descriptionLabel;
    private WeakReference<ISopItemFragment> fragRef;

    /* JADX INFO: renamed from: isAlternateLanguageEnabled$delegate, reason: from kotlin metadata */
    private final Lazy isAlternateLanguageEnabled;
    private final boolean isDirty;

    /* JADX INFO: renamed from: nameLabel$delegate, reason: from kotlin metadata */
    private final Lazy nameLabel;
    private final WorkFileSopItem sopItem;
    private final int sopItemID;
    private final String typeName;

    @Inject
    public UserSettingsService userSettingsService;
    private final WorkFile workfile;

    public SopItemBaseModel(WorkFileSopItem sopItem, WorkFile workfile) {
        Intrinsics.checkNotNullParameter(sopItem, "sopItem");
        Intrinsics.checkNotNullParameter(workfile, "workfile");
        this.sopItem = sopItem;
        this.workfile = workfile;
        this.typeName = sopItem.sopItemType.name();
        String sopItemName = sopItem.sopItemName;
        Intrinsics.checkNotNullExpressionValue(sopItemName, "sopItemName");
        this.defaultName = sopItemName;
        this.sopItemID = sopItem.sopItemID;
        this.isAlternateLanguageEnabled = LazyKt.lazy(new Function0() { // from class: com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.common.SopItemBaseModel$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SopItemBaseModel.isAlternateLanguageEnabled_delegate$lambda$0(this.f$0);
            }
        });
        this.nameLabel = LazyKt.lazy(new Function0() { // from class: com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.common.SopItemBaseModel$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SopItemBaseModel.nameLabel_delegate$lambda$0(this.f$0);
            }
        });
        this.descriptionLabel = LazyKt.lazy(new Function0() { // from class: com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.common.SopItemBaseModel$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SopItemBaseModel.descriptionLabel_delegate$lambda$0(this.f$0);
            }
        });
    }

    @Override // com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.common.ISopItemModel
    public final WorkFileSopItem getSopItem() {
        return this.sopItem;
    }

    @Override // com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.common.ISopItemModel
    public final WorkFile getWorkfile() {
        return this.workfile;
    }

    public final UserSettingsService getUserSettingsService() {
        UserSettingsService userSettingsService = this.userSettingsService;
        if (userSettingsService != null) {
            return userSettingsService;
        }
        Intrinsics.throwUninitializedPropertyAccessException("userSettingsService");
        return null;
    }

    public final void setUserSettingsService(UserSettingsService userSettingsService) {
        Intrinsics.checkNotNullParameter(userSettingsService, "<set-?>");
        this.userSettingsService = userSettingsService;
    }

    @Override // com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.common.ISopItemModel
    public final String getTypeName() {
        return this.typeName;
    }

    @Override // com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.common.ISopItemModel
    public final String getDefaultName() {
        return this.defaultName;
    }

    public final int getSopItemID() {
        return this.sopItemID;
    }

    @Override // com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.common.ISopItemModel
    public ISopItemFragment getBaseFragment() {
        WeakReference<ISopItemFragment> weakReference = this.fragRef;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    @Override // com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.common.ISopItemModel
    public void setBaseFragment(ISopItemFragment iSopItemFragment) {
        this.fragRef = iSopItemFragment == null ? null : new WeakReference<>(iSopItemFragment);
    }

    private final boolean isAlternateLanguageEnabled() {
        Object value = this.isAlternateLanguageEnabled.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return ((Boolean) value).booleanValue();
    }

    static final Boolean isAlternateLanguageEnabled_delegate$lambda$0(SopItemBaseModel sopItemBaseModel) {
        return (Boolean) sopItemBaseModel.getUserSettingsService().getSetting(SettingKeys.User.IsChecklistSpanishEnabled, false);
    }

    @Override // com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.common.ISopItemModel
    public String getNameLabel() {
        return (String) this.nameLabel.getValue();
    }

    static final String nameLabel_delegate$lambda$0(SopItemBaseModel sopItemBaseModel) {
        String str;
        if (!sopItemBaseModel.isAlternateLanguageEnabled() || (str = sopItemBaseModel.sopItem.sopItemName2) == null || StringsKt.isBlank(str)) {
            return sopItemBaseModel.defaultName;
        }
        String str2 = sopItemBaseModel.sopItem.sopItemName2;
        Intrinsics.checkNotNull(str2);
        return str2;
    }

    @Override // com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.common.ISopItemModel
    public String getDescriptionLabel() {
        return (String) this.descriptionLabel.getValue();
    }

    static final String descriptionLabel_delegate$lambda$0(SopItemBaseModel sopItemBaseModel) {
        String str;
        if (!sopItemBaseModel.isAlternateLanguageEnabled() || (str = sopItemBaseModel.sopItem.sopItemDescription2) == null || StringsKt.isBlank(str)) {
            return sopItemBaseModel.sopItem.sopItemDescription;
        }
        String str2 = sopItemBaseModel.sopItem.sopItemDescription2;
        Intrinsics.checkNotNull(str2);
        return str2;
    }

    @Override // com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.common.SopItemUpdateHandler
    public void onSopItemUpdated(SopItemUpdateResult result) {
        Intrinsics.checkNotNullParameter(result, "result");
        Tracer.traceDebug("sop-item (ID: " + result.getSopItem().sopItemID + ", Name: " + result.getSopItem().sopItemName + ") updated", new Object[0]);
    }

    @Override // com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.common.SopItemUpdateHandler
    public void onSopItemUpdateError(Throwable throwable) {
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        Tracer.traceError(throwable, "sop-item update failed", new Object[0]);
    }

    @Override // com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.common.ISopItemModel
    /* JADX INFO: renamed from: isDirty, reason: from getter */
    public boolean getIsDirty() {
        return this.isDirty;
    }
}
