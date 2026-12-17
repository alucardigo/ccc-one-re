package com.cccis.cccone.views.diagnostic.history.report;

import android.util.SparseArray;
import androidx.core.view.KeyEventDispatcher;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import com.cccis.cccone.views.diagnostic.history.report.summary.SummaryFragment;
import com.cccis.framework.core.common.dependencyInjection.IInjector;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DiagnosticScanReportActivity.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u000b\u001a\u00020\fH\u0016J\u0010\u0010\r\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\fH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u000f"}, d2 = {"Lcom/cccis/cccone/views/diagnostic/history/report/TabStateAdapter;", "Landroidx/viewpager2/adapter/FragmentStateAdapter;", "act", "Landroidx/fragment/app/FragmentActivity;", "<init>", "(Landroidx/fragment/app/FragmentActivity;)V", "fragmentArray", "Landroid/util/SparseArray;", "Landroidx/fragment/app/Fragment;", "getFragmentArray", "()Landroid/util/SparseArray;", "getItemCount", "", "createFragment", "position", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class TabStateAdapter extends FragmentStateAdapter {
    public static final int $stable = 8;
    private final FragmentActivity act;
    private final SparseArray<Fragment> fragmentArray;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return 3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TabStateAdapter(FragmentActivity act) {
        super(act);
        Intrinsics.checkNotNullParameter(act, "act");
        this.act = act;
        this.fragmentArray = new SparseArray<>(3);
    }

    public final SparseArray<Fragment> getFragmentArray() {
        return this.fragmentArray;
    }

    @Override // androidx.viewpager2.adapter.FragmentStateAdapter
    public Fragment createFragment(int position) {
        Fragment fragmentNewInstance;
        Fragment fragment;
        if (position == 0) {
            fragmentNewInstance = SummaryFragment.INSTANCE.newInstance();
        } else if (position == 1) {
            fragmentNewInstance = ModulesFragment.INSTANCE.newInstance();
        } else {
            fragmentNewInstance = position != 2 ? null : CodesFragment.INSTANCE.newInstance();
        }
        if (fragmentNewInstance == null) {
            Intrinsics.throwUninitializedPropertyAccessException("frag");
            fragment = null;
        } else {
            fragment = fragmentNewInstance;
        }
        if (fragment instanceof CodesFragment) {
            KeyEventDispatcher.Component component = this.act;
            IInjector iInjector = component instanceof IInjector ? (IInjector) component : null;
            if (iInjector != null) {
                iInjector.inject(fragmentNewInstance, iInjector.getDaggerComponent());
            }
        }
        this.fragmentArray.put(position, fragmentNewInstance);
        return fragmentNewInstance;
    }
}
