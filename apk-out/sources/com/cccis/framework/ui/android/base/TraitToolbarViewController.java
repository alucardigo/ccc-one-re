package com.cccis.framework.ui.android.base;

import android.app.Activity;
import android.view.MenuItem;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.content.ContextCompat;
import io.ktor.http.LinkHeader;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TraitToolbarViewController.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u000e\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H&J\n\u0010\u0005\u001a\u0004\u0018\u00010\u0006H&J\u0018\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0016J.\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\f2\b\b\u0001\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u0010H\u0016J\u0010\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014H\u0016¨\u0006\u0015À\u0006\u0003"}, d2 = {"Lcom/cccis/framework/ui/android/base/TraitToolbarViewController;", "", "getFragmentSelf", "Ljava/lang/ref/WeakReference;", "Lcom/cccis/framework/ui/android/base/ViewControllerFragment;", "getActivity", "Landroid/app/Activity;", "configureToolbar", "", "toolbar", "Landroidx/appcompat/widget/Toolbar;", LinkHeader.Parameters.Title, "", "textColor", "", "elevation", "", "handleOptionsItemSelected", "", "item", "Landroid/view/MenuItem;", "FrameworkUI"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface TraitToolbarViewController {
    Activity getActivity();

    WeakReference<ViewControllerFragment> getFragmentSelf();

    /* JADX INFO: compiled from: TraitToolbarViewController.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static void configureToolbar(TraitToolbarViewController traitToolbarViewController, Toolbar toolbar, String title) {
            Intrinsics.checkNotNullParameter(toolbar, "toolbar");
            Intrinsics.checkNotNullParameter(title, "title");
            TraitToolbarViewController.super.configureToolbar(toolbar, title);
        }

        @Deprecated
        public static void configureToolbar(TraitToolbarViewController traitToolbarViewController, Toolbar toolbar, String str, int i, float f) {
            Intrinsics.checkNotNullParameter(toolbar, "toolbar");
            TraitToolbarViewController.super.configureToolbar(toolbar, str, i, f);
        }

        @Deprecated
        public static boolean handleOptionsItemSelected(TraitToolbarViewController traitToolbarViewController, MenuItem item) {
            Intrinsics.checkNotNullParameter(item, "item");
            return TraitToolbarViewController.super.handleOptionsItemSelected(item);
        }
    }

    default void configureToolbar(Toolbar toolbar, String title) {
        Intrinsics.checkNotNullParameter(toolbar, "toolbar");
        Intrinsics.checkNotNullParameter(title, "title");
        Activity activity = getActivity();
        AppCompatActivity appCompatActivity = activity instanceof AppCompatActivity ? (AppCompatActivity) activity : null;
        if (appCompatActivity != null) {
            ViewControllerFragment viewControllerFragment = getFragmentSelf().get();
            if (viewControllerFragment != null) {
                viewControllerFragment.setHasOptionsMenu(true);
            }
            appCompatActivity.setSupportActionBar(toolbar);
            ActionBar supportActionBar = appCompatActivity.getSupportActionBar();
            if (supportActionBar != null) {
                supportActionBar.setTitle(title);
                supportActionBar.setDisplayHomeAsUpEnabled(true);
            }
        }
    }

    static /* synthetic */ void configureToolbar$default(TraitToolbarViewController traitToolbarViewController, Toolbar toolbar, String str, int i, float f, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: configureToolbar");
        }
        if ((i2 & 8) != 0) {
            f = 0.0f;
        }
        traitToolbarViewController.configureToolbar(toolbar, str, i, f);
    }

    default void configureToolbar(Toolbar toolbar, String title, int textColor, float elevation) {
        Intrinsics.checkNotNullParameter(toolbar, "toolbar");
        if (title == null) {
            title = "";
        }
        configureToolbar(toolbar, title);
        Activity activity = getActivity();
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type android.content.Context");
        toolbar.setTitleTextColor(ContextCompat.getColor(activity, textColor));
        toolbar.setElevation(elevation);
    }

    default boolean handleOptionsItemSelected(MenuItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        if (item.getItemId() != 16908332) {
            return false;
        }
        Activity activity = getActivity();
        if (activity == null) {
            return true;
        }
        activity.onBackPressed();
        return true;
    }
}
