package com.cccis.cccone.views.legal;

import android.content.res.AssetManager;
import android.text.method.ScrollingMovementMethod;
import android.view.View;
import android.widget.Scroller;
import android.widget.TextView;
import androidx.core.text.HtmlCompat;
import com.cccis.cccone.app.ui.viewControllers.ActivityViewController;
import com.cccis.cccone.databinding.OpenSourceLibLicenseBinding;
import com.cccis.framework.core.common.legal.OpenSourceLibrary;
import com.cccis.framework.ui.android.BaseActivity;
import com.google.android.gms.analytics.ecommerce.Promotion;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LicenseViewController.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B/\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u000e\u0010\b\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u0001¢\u0006\u0004\b\t\u0010\nJ\b\u0010\u0014\u001a\u00020\u0015H\u0014R\u000e\u0010\u000b\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\u000e\u001a\u00020\u000f8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013¨\u0006\u0016"}, d2 = {"Lcom/cccis/cccone/views/legal/LicenseViewController;", "Lcom/cccis/cccone/app/ui/viewControllers/ActivityViewController;", "Lcom/cccis/framework/ui/android/BaseActivity;", "Landroid/view/View;", "activity", Promotion.ACTION_VIEW, "notice", "Lcom/cccis/cccone/views/legal/LegalNotice;", "parent", "<init>", "(Lcom/cccis/framework/ui/android/BaseActivity;Landroid/view/View;Lcom/cccis/cccone/views/legal/LegalNotice;Lcom/cccis/cccone/app/ui/viewControllers/ActivityViewController;)V", "legalNotice", "binding", "Lcom/cccis/cccone/databinding/OpenSourceLibLicenseBinding;", "assetManager", "Landroid/content/res/AssetManager;", "getAssetManager", "()Landroid/content/res/AssetManager;", "setAssetManager", "(Landroid/content/res/AssetManager;)V", "run", "", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class LicenseViewController extends ActivityViewController<BaseActivity, View> {
    public static final int $stable = 8;

    @Inject
    public AssetManager assetManager;
    private final OpenSourceLibLicenseBinding binding;
    private final LegalNotice legalNotice;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LicenseViewController(BaseActivity activity, View view, LegalNotice notice, ActivityViewController<?, ?> parent) {
        super(activity, view, parent);
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(notice, "notice");
        Intrinsics.checkNotNullParameter(parent, "parent");
        this.legalNotice = notice;
        OpenSourceLibLicenseBinding openSourceLibLicenseBindingBind = OpenSourceLibLicenseBinding.bind(view);
        Intrinsics.checkNotNullExpressionValue(openSourceLibLicenseBindingBind, "bind(...)");
        this.binding = openSourceLibLicenseBindingBind;
    }

    public final AssetManager getAssetManager() {
        AssetManager assetManager = this.assetManager;
        if (assetManager != null) {
            return assetManager;
        }
        Intrinsics.throwUninitializedPropertyAccessException("assetManager");
        return null;
    }

    public final void setAssetManager(AssetManager assetManager) {
        Intrinsics.checkNotNullParameter(assetManager, "<set-?>");
        this.assetManager = assetManager;
    }

    @Override // com.cccis.framework.ui.android.ViewController
    protected void run() {
        setTitle(this.legalNotice.displayTitle());
        TextView text1 = this.binding.text1;
        Intrinsics.checkNotNullExpressionValue(text1, "text1");
        text1.setEnabled(false);
        text1.setKeyListener(null);
        text1.setScroller(new Scroller(this.activity));
        text1.setVerticalScrollBarEnabled(true);
        text1.setMovementMethod(new ScrollingMovementMethod());
        boolean zIsOpenSourceLibrary = this.legalNotice.isOpenSourceLibrary();
        LegalNotice legalNotice = this.legalNotice;
        if (zIsOpenSourceLibrary) {
            OpenSourceLibrary openSourceLibrary = legalNotice.getOpenSourceLibrary();
            Intrinsics.checkNotNull(openSourceLibrary);
            text1.setText(openSourceLibrary.license(getAssetManager()));
            return;
        }
        CopyrightNotice copyrightNotice = legalNotice.getCopyrightNotice();
        Intrinsics.checkNotNull(copyrightNotice);
        String strText = copyrightNotice.text();
        if (this.legalNotice.isHtmlText()) {
            text1.setText(HtmlCompat.fromHtml(strText, 0));
        } else {
            text1.setText(strText);
        }
    }
}
