package com.cccis.cccone.views.home.home_main.whatsNew;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.cccis.framework.core.android.tools.ScreenUtil;
import com.cccis.framework.ui.BulletedListItem;
import com.cccis.framework.ui.BulletedListRow;
import com.cccis.framework.ui.android.ListDataSource;
import com.google.android.gms.analytics.ecommerce.Promotion;
import java.lang.ref.WeakReference;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WhatsNewViewController.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u001d\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\"\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0016J\u0010\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0013H\u0002J\u0010\u0010\u0015\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0013H\u0002R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\nX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/cccis/cccone/views/home/home_main/whatsNew/BulletedListDataSource;", "Lcom/cccis/framework/ui/android/ListDataSource;", "Lcom/cccis/framework/ui/BulletedListItem;", "rows", "", "context", "Landroid/content/Context;", "<init>", "(Ljava/util/List;Landroid/content/Context;)V", "contextRef", "Ljava/lang/ref/WeakReference;", "getView", "Landroid/view/View;", "i", "", Promotion.ACTION_VIEW, "viewGroup", "Landroid/view/ViewGroup;", "setupBulletView", "Lcom/cccis/framework/ui/BulletedListRow;", "row", "setupTextView", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class BulletedListDataSource extends ListDataSource<BulletedListItem> {
    public static final int $stable = 8;
    private final WeakReference<Context> contextRef;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BulletedListDataSource(List<BulletedListItem> rows, Context context) {
        super(rows);
        Intrinsics.checkNotNullParameter(rows, "rows");
        Intrinsics.checkNotNullParameter(context, "context");
        this.contextRef = new WeakReference<>(context);
    }

    @Override // com.cccis.framework.ui.android.ListDataSource, android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        BulletedListRow bulletedListRowConfigure;
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        BulletedListItem bulletedListItem = getItems().get(i);
        if (view == null) {
            Context context = this.contextRef.get();
            Intrinsics.checkNotNull(context);
            bulletedListRowConfigure = new BulletedListRow(context, null, 0, bulletedListItem);
        } else {
            Intrinsics.checkNotNull(bulletedListItem);
            bulletedListRowConfigure = ((BulletedListRow) view).configure(bulletedListItem);
        }
        return setupTextView(setupBulletView(bulletedListRowConfigure)).configureView();
    }

    private final BulletedListRow setupBulletView(BulletedListRow row) {
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        Context context = this.contextRef.get();
        Intrinsics.checkNotNull(context);
        layoutParams.setMargins((int) ScreenUtil.convertDipToPixel(context, 15), 0, 0, 0);
        row.getBulletTextView().setTextSize(2, 15.0f);
        row.getBulletTextView().setLayoutParams(layoutParams);
        return row;
    }

    private final BulletedListRow setupTextView(BulletedListRow row) {
        Context context = this.contextRef.get();
        Intrinsics.checkNotNull(context);
        int iConvertDipToPixel = (int) ScreenUtil.convertDipToPixel(context, 12);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.setMargins(iConvertDipToPixel, 0, 0, 0);
        row.getTextTextView().setLayoutParams(layoutParams);
        row.getTextTextView().setTextSize(2, 13.0f);
        return row;
    }
}
