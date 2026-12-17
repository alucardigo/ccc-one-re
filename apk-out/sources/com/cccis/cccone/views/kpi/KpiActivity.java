package com.cccis.cccone.views.kpi;

import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import androidx.appcompat.widget.Toolbar;
import com.cccis.cccone.R;
import com.cccis.cccone.app.BaseRFActivity;
import com.cccis.cccone.app.ui.edgeToEdge.EdgeToEdgeUtil;
import com.cccis.framework.ui.android.tools.IconUtil;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: KpiActivity.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0014R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082.¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/cccis/cccone/views/kpi/KpiActivity;", "Lcom/cccis/cccone/app/BaseRFActivity;", "<init>", "()V", "kpiViewController", "Lcom/cccis/cccone/views/kpi/KPIDashboardViewController;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class KpiActivity extends BaseRFActivity {
    public static final int $stable = 8;
    private KPIDashboardViewController kpiViewController;

    @Override // com.cccis.cccone.app.BaseRFActivity, com.cccis.framework.ui.android.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        KpiActivity kpiActivity = this;
        KPIDashboardViewController kPIDashboardViewController = new KPIDashboardViewController(this, new KPIDashboardView(kpiActivity), null);
        this.kpiViewController = kPIDashboardViewController;
        kPIDashboardViewController.execute();
        KPIDashboardViewController kPIDashboardViewController2 = this.kpiViewController;
        if (kPIDashboardViewController2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("kpiViewController");
            kPIDashboardViewController2 = null;
        }
        addDisposable(kPIDashboardViewController2);
        KPIDashboardViewController kPIDashboardViewController3 = this.kpiViewController;
        if (kPIDashboardViewController3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("kpiViewController");
            kPIDashboardViewController3 = null;
        }
        setContentView(kPIDashboardViewController3.getView());
        View viewFindViewById = findViewById(R.id.toolbar);
        Toolbar toolbar = viewFindViewById instanceof Toolbar ? (Toolbar) viewFindViewById : null;
        if (toolbar != null) {
            Resources resources = getResources();
            Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
            toolbar.setNavigationIcon(IconUtil.getCloseIcon(kpiActivity, resources, 16));
            setSupportActionBar(toolbar);
        }
        EdgeToEdgeUtil.INSTANCE.configureSystemBarsColor(this, R.color.secondaryBlue, true);
    }
}
