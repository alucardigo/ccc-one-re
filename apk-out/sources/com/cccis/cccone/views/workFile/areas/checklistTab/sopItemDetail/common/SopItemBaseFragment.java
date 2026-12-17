package com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.common;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import androidx.fragment.app.Fragment;
import com.google.android.gms.analytics.ecommerce.Promotion;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt__JobKt;

/* JADX INFO: compiled from: SopItemBaseFragments.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\b'\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u0005B\u0007¢\u0006\u0004\b\u0006\u0010\u0007J$\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fH\u0016J\u001a\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020\u00192\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fH\u0016J\"\u0010#\u001a\u00020!2\u0006\u0010$\u001a\u00020%2\b\u0010&\u001a\u0004\u0018\u00010'2\u0006\u0010(\u001a\u00020%H\u0016J\b\u0010)\u001a\u00020!H\u0016J\u0010\u0010*\u001a\u00020!2\u0006\u0010+\u001a\u00020\u0019H&J\u0010\u0010,\u001a\u00020!2\u0006\u0010+\u001a\u00020\u0019H&J\b\u0010-\u001a\u00020!H\u0016J\b\u0010.\u001a\u00020!H\u0016J\b\u00101\u001a\u00020!H\u0002J\b\u00102\u001a\u00020!H\u0002J\b\u00103\u001a\u00020!H\u0017J\u0010\u00104\u001a\u00020!2\u0006\u00105\u001a\u00020\u0019H\u0016J\b\u00106\u001a\u00020!H\u0016J\u0010\u00107\u001a\u00020!2\u0006\u00105\u001a\u00020\u0019H\u0016J\u0010\u00108\u001a\u00020!2\u0006\u00109\u001a\u00020:H\u0016R\u0014\u0010\b\u001a\u00020\tX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\f\u001a\u0004\u0018\u00010\r8F¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0010\u001a\u00020\r8F¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u000fR\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u0010\u0010/\u001a\u0004\u0018\u000100X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006;"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/checklistTab/sopItemDetail/common/SopItemBaseFragment;", "Landroidx/fragment/app/Fragment;", "Lkotlinx/coroutines/CoroutineScope;", "Lcom/cccis/cccone/views/workFile/areas/checklistTab/sopItemDetail/common/ISopItemFragment;", "Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;", "Landroid/view/View$OnAttachStateChangeListener;", "<init>", "()V", "coroutineContext", "Lkotlin/coroutines/CoroutineContext;", "getCoroutineContext", "()Lkotlin/coroutines/CoroutineContext;", "sopItemActivity", "Lcom/cccis/cccone/views/workFile/areas/checklistTab/sopItemDetail/common/SopItemDetailActivity;", "getSopItemActivity", "()Lcom/cccis/cccone/views/workFile/areas/checklistTab/sopItemDetail/common/SopItemDetailActivity;", "requireActivity", "getRequireActivity", "baseModel", "Lcom/cccis/cccone/views/workFile/areas/checklistTab/sopItemDetail/common/ISopItemModel;", "getBaseModel", "()Lcom/cccis/cccone/views/workFile/areas/checklistTab/sopItemDetail/common/ISopItemModel;", "setBaseModel", "(Lcom/cccis/cccone/views/workFile/areas/checklistTab/sopItemDetail/common/ISopItemModel;)V", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "", Promotion.ACTION_VIEW, "endActivity", "sopItemId", "", "attachmentGuid", "", "resultCode", "onFragmentInjected", "bindViews", "rootView", "initViews", "configureToolbar", "onDestroyView", "viewTreeObserver", "Landroid/view/ViewTreeObserver;", "attachOnGlobalLayoutListener", "detachOnGlobalLayoutListener", "onGlobalLayout", "onViewAttachedToWindow", "v", "onViewFinishedLayout", "onViewDetachedFromWindow", "onKeyboardVisibilityChanged", "isKeyboardVisible", "", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class SopItemBaseFragment extends Fragment implements CoroutineScope, ISopItemFragment, ViewTreeObserver.OnGlobalLayoutListener, View.OnAttachStateChangeListener {
    public static final int $stable = 8;
    private ISopItemModel baseModel;
    private final CoroutineContext coroutineContext = JobKt__JobKt.Job$default((Job) null, 1, (Object) null).plus(Dispatchers.getMain());
    private ViewTreeObserver viewTreeObserver;

    public abstract void bindViews(View rootView);

    public void configureToolbar() {
    }

    public abstract void initViews(View rootView);

    public void onKeyboardVisibilityChanged(boolean isKeyboardVisible) {
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
    }

    @Override // com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.common.ISopItemFragment
    public void onViewFinishedLayout() {
    }

    @Override // kotlinx.coroutines.CoroutineScope
    public CoroutineContext getCoroutineContext() {
        return this.coroutineContext;
    }

    public final SopItemDetailActivity getSopItemActivity() {
        return (SopItemDetailActivity) getActivity();
    }

    public final SopItemDetailActivity getRequireActivity() {
        SopItemDetailActivity sopItemActivity = getSopItemActivity();
        if (sopItemActivity != null) {
            return sopItemActivity;
        }
        throw new IllegalArgumentException("Required value was null.".toString());
    }

    @Override // com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.common.ISopItemFragment
    public ISopItemModel getBaseModel() {
        return this.baseModel;
    }

    @Override // com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.common.ISopItemFragment
    public void setBaseModel(ISopItemModel iSopItemModel) {
        this.baseModel = iSopItemModel;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewInflate = inflater.inflate(getLayoutRes(), container, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        SopItemDetailActivity sopItemActivity = getSopItemActivity();
        if (sopItemActivity != null) {
            sopItemActivity.configureTitle();
        }
        view.addOnAttachStateChangeListener(this);
        bindViews(view);
        initViews(view);
        configureToolbar();
    }

    @Override // com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.common.ISopItemFragment
    public void endActivity(int sopItemId, String attachmentGuid, int resultCode) {
        SopItemDetailActivity sopItemActivity = getSopItemActivity();
        if (sopItemActivity != null) {
            Intent intent = new Intent();
            intent.putExtra(SopItemBaseFragmentsKt.UPDATED_SOP_ITEM_ID, sopItemId);
            intent.putExtra(SopItemBaseFragmentsKt.UPDATED_SOP_ITEM_ATTACHMENT_ID, attachmentGuid);
            Unit unit = Unit.INSTANCE;
            sopItemActivity.setResult(resultCode, intent);
            sopItemActivity.endImmediately();
        }
    }

    @Override // com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.common.ISopItemFragment
    public void onFragmentInjected() {
        ISopItemModel baseModel = getBaseModel();
        if (baseModel != null) {
            baseModel.setBaseFragment(this);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        detachOnGlobalLayoutListener();
        super.onDestroyView();
    }

    private final void attachOnGlobalLayoutListener() {
        View view = getView();
        if (view != null) {
            ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
            if (viewTreeObserver.isAlive()) {
                viewTreeObserver.addOnGlobalLayoutListener(this);
                this.viewTreeObserver = viewTreeObserver;
            }
        }
    }

    private final void detachOnGlobalLayoutListener() {
        ViewTreeObserver viewTreeObserver = this.viewTreeObserver;
        if (viewTreeObserver == null || !viewTreeObserver.isAlive()) {
            return;
        }
        viewTreeObserver.removeOnGlobalLayoutListener(this);
        this.viewTreeObserver = null;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        if (getActivity() == null) {
            return;
        }
        detachOnGlobalLayoutListener();
        onViewFinishedLayout();
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        attachOnGlobalLayoutListener();
    }
}
