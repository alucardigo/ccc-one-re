package com.cccis.cccone.views.workFile.areas.vehicle;

import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.widget.GridView;
import android.widget.ListAdapter;
import androidx.appcompat.widget.Toolbar;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import com.cccis.cccone.R;
import com.cccis.cccone.SelectColorCellBindingModel_;
import com.cccis.cccone.databinding.ColorPickerViewBinding;
import com.cccis.cccone.views.workFile.areas.vehicle.controls.ColorPickerGridAdapter;
import com.cccis.cccone.views.workFile.areas.vehicle.viewModels.ColorPaletteItem;
import com.cccis.cccone.views.workFile.areas.vehicle.viewModels.ColorPickerDelegate;
import com.cccis.cccone.views.workFile.areas.vehicle.viewModels.ColorPickerViewModel;
import com.cccis.framework.core.android.base.ContextExtensionsKt;
import com.cccis.framework.core.android.tools.AndroidResourceResolver;
import com.cccis.framework.core.android.tools.AndroidUtilKt;
import com.cccis.framework.core.android.tools.KeyboardUtil;
import com.cccis.framework.core.android.tools.ResourceResolver;
import com.cccis.framework.ui.android.base.ActivityFinishListener;
import com.cccis.framework.ui.android.base.BindingViewControllerFragment;
import com.cccis.framework.ui.android.base.ParcelableObservable;
import com.cccis.framework.ui.android.base.SingleFragmentActivity;
import com.cccis.framework.ui.android.base.TraitToolbarViewController;
import com.cccis.framework.ui.widget.ClearableEditTextController;
import com.google.android.gms.analytics.ecommerce.Promotion;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: EditColorViewController.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u008b\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004*\u00017\b\u0017\u0018\u0000 >2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u00042\u00020\u0005:\u0001>B\u0007¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\u000e\u001a\u00020\u000fH\u0016J\u001a\u0010'\u001a\u00020\u001c2\u0006\u0010(\u001a\u00020)2\b\u0010*\u001a\u0004\u0018\u00010+H\u0016J\b\u0010,\u001a\u00020\u001cH\u0003J\u000e\u0010-\u001a\b\u0012\u0004\u0012\u00020/0.H\u0002J\u0010\u00100\u001a\u0002012\u0006\u00102\u001a\u000203H\u0016J\u0010\u00104\u001a\u0002012\u0006\u00102\u001a\u000203H\u0016J\b\u00105\u001a\u00020\u001cH\u0002J\u0010\u00109\u001a\u00020\u001c2\u0006\u0010:\u001a\u00020;H\u0016J\u0010\u0010<\u001a\u00020\u001c2\u0006\u0010=\u001a\u00020\tH\u0016R\u001b\u0010\b\u001a\u00020\t8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\n\u0010\u000bR\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00020\u0011X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0014\u001a\u00020\u0015X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R \u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u001c0\u001bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0014\u0010\u001f\u001a\u00020 8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b!\u0010\"R\u0014\u0010#\u001a\u00020$8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b%\u0010&R\u0010\u00106\u001a\u000207X\u0082\u0004¢\u0006\u0004\n\u0002\u00108¨\u0006?"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/vehicle/EditColorViewController;", "Lcom/cccis/framework/ui/android/base/BindingViewControllerFragment;", "Lcom/cccis/cccone/views/workFile/areas/vehicle/viewModels/ColorPickerViewModel;", "Lcom/cccis/cccone/databinding/ColorPickerViewBinding;", "Lcom/cccis/framework/ui/android/base/TraitToolbarViewController;", "Lcom/cccis/cccone/views/workFile/areas/vehicle/viewModels/ColorPickerDelegate;", "<init>", "()V", "argumentBundleKey", "", "getArgumentBundleKey", "()Ljava/lang/String;", "argumentBundleKey$delegate", "Lkotlin/Lazy;", "layoutResourceId", "", "viewModelProvider", "Lkotlin/Function0;", "getViewModelProvider", "()Lkotlin/jvm/functions/Function0;", "resolver", "Lcom/cccis/framework/core/android/tools/ResourceResolver;", "getResolver", "()Lcom/cccis/framework/core/android/tools/ResourceResolver;", "setResolver", "(Lcom/cccis/framework/core/android/tools/ResourceResolver;)V", "onBind", "Lkotlin/Function1;", "", "getOnBind", "()Lkotlin/jvm/functions/Function1;", "gridView", "Landroid/widget/GridView;", "getGridView", "()Landroid/widget/GridView;", "colorPickerContent", "Landroidx/constraintlayout/widget/ConstraintLayout;", "getColorPickerContent", "()Landroidx/constraintlayout/widget/ConstraintLayout;", "onViewCreated", Promotion.ACTION_VIEW, "Landroid/view/View;", "savedInstanceState", "Landroid/os/Bundle;", "configureView", "buildModels", "", "Lcom/cccis/cccone/SelectColorCellBindingModel_;", "onOptionsItemSelected", "", "item", "Landroid/view/MenuItem;", "handleOptionsItemSelected", "setActivityResult", "activityFinishListener", "com/cccis/cccone/views/workFile/areas/vehicle/EditColorViewController$activityFinishListener$1", "Lcom/cccis/cccone/views/workFile/areas/vehicle/EditColorViewController$activityFinishListener$1;", "onAttach", "context", "Landroid/content/Context;", "onColorSelected", TypedValues.Custom.S_COLOR, "Companion", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public class EditColorViewController extends BindingViewControllerFragment<ColorPickerViewModel, ColorPickerViewBinding> implements TraitToolbarViewController, ColorPickerDelegate {
    public ResourceResolver resolver;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private static final int editColorIntentKey = R.string.editColorIntentKey;

    /* JADX INFO: renamed from: argumentBundleKey$delegate, reason: from kotlin metadata */
    private final Lazy argumentBundleKey = LazyKt.lazy(new Function0() { // from class: com.cccis.cccone.views.workFile.areas.vehicle.EditColorViewController$$ExternalSyntheticLambda2
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return ContextExtensionsKt.getKey(this.f$0, R.string.editColorParcelKey);
        }
    });
    private final Function0<ColorPickerViewModel> viewModelProvider = new Function0() { // from class: com.cccis.cccone.views.workFile.areas.vehicle.EditColorViewController$$ExternalSyntheticLambda3
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return EditColorViewController.viewModelProvider$lambda$0(this.f$0);
        }
    };
    private final Function1<ColorPickerViewBinding, Unit> onBind = new Function1() { // from class: com.cccis.cccone.views.workFile.areas.vehicle.EditColorViewController$$ExternalSyntheticLambda4
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return EditColorViewController.onBind$lambda$0(this.f$0, (ColorPickerViewBinding) obj);
        }
    };
    private final EditColorViewController$activityFinishListener$1 activityFinishListener = new ActivityFinishListener() { // from class: com.cccis.cccone.views.workFile.areas.vehicle.EditColorViewController$activityFinishListener$1
        @Override // com.cccis.framework.ui.android.base.ActivityFinishListener
        public void onActivityFinishing() {
            FragmentActivity activity = this.this$0.getActivity();
            if (activity != null) {
                activity.overridePendingTransition(com.cccis.framework.ui.R.anim.hold, com.cccis.framework.ui.R.anim.slide_out_right);
            }
        }
    };

    @Override // com.cccis.framework.ui.android.base.TraitToolbarViewController
    public /* bridge */ void configureToolbar(Toolbar toolbar, String str) {
        super.configureToolbar(toolbar, str);
    }

    @Override // com.cccis.framework.ui.android.base.TraitToolbarViewController
    public /* bridge */ void configureToolbar(Toolbar toolbar, String str, int i, float f) {
        super.configureToolbar(toolbar, str, i, f);
    }

    @Override // com.cccis.framework.ui.android.base.BindingViewControllerFragment
    public String getArgumentBundleKey() {
        return (String) this.argumentBundleKey.getValue();
    }

    @Override // com.cccis.framework.ui.android.base.BindingViewControllerFragment
    public int layoutResourceId() {
        return R.layout.color_picker_view;
    }

    static final ColorPickerViewModel viewModelProvider$lambda$0(EditColorViewController editColorViewController) {
        ParcelableObservable parcelableObservableViewModelBundleArgumentProvider = editColorViewController.viewModelBundleArgumentProvider();
        Intrinsics.checkNotNull(parcelableObservableViewModelBundleArgumentProvider);
        return (ColorPickerViewModel) parcelableObservableViewModelBundleArgumentProvider;
    }

    @Override // com.cccis.framework.ui.android.base.BindingViewControllerFragment
    public Function0<ColorPickerViewModel> getViewModelProvider() {
        return this.viewModelProvider;
    }

    public final ResourceResolver getResolver() {
        ResourceResolver resourceResolver = this.resolver;
        if (resourceResolver != null) {
            return resourceResolver;
        }
        Intrinsics.throwUninitializedPropertyAccessException("resolver");
        return null;
    }

    public final void setResolver(ResourceResolver resourceResolver) {
        Intrinsics.checkNotNullParameter(resourceResolver, "<set-?>");
        this.resolver = resourceResolver;
    }

    @Override // com.cccis.framework.ui.android.base.BindingViewControllerFragment
    public Function1<ColorPickerViewBinding, Unit> getOnBind() {
        return this.onBind;
    }

    static final Unit onBind$lambda$0(EditColorViewController editColorViewController, ColorPickerViewBinding viewBinding) {
        Intrinsics.checkNotNullParameter(viewBinding, "viewBinding");
        viewBinding.setViewModel(editColorViewController.getViewModel());
        FragmentActivity activity = editColorViewController.getActivity();
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type android.content.Context");
        viewBinding.setClearableEditTextController(new ClearableEditTextController(activity, 0, 2, null));
        return Unit.INSTANCE;
    }

    private final GridView getGridView() {
        GridView gridView = getBinding().gridView;
        Intrinsics.checkNotNullExpressionValue(gridView, "gridView");
        return gridView;
    }

    private final ConstraintLayout getColorPickerContent() {
        ConstraintLayout colorPickerContent = getBinding().colorPickerContent;
        Intrinsics.checkNotNullExpressionValue(colorPickerContent, "colorPickerContent");
        return colorPickerContent;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        Application application = requireActivity().getApplication();
        Intrinsics.checkNotNullExpressionValue(application, "getApplication(...)");
        setResolver(new AndroidResourceResolver(application));
        Toolbar toolbar = getBinding().toolbarBinding.toolbar;
        Intrinsics.checkNotNullExpressionValue(toolbar, "toolbar");
        TraitToolbarViewController.configureToolbar$default(this, toolbar, getViewModel().getTitle(), WorkFileVehicleViewControllerKt.getVEHICLE_EDIT_TITLE_COLOR(), 0.0f, 8, null);
        AndroidUtilKt androidUtilKt = AndroidUtilKt.INSTANCE;
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        androidUtilKt.configureStatusBarWithResources(fragmentActivityRequireActivity, false, android.R.color.white);
        configureView();
    }

    private final void configureView() {
        int integer = getResolver().getInteger(R.integer.colorPickerSpanCount);
        List<SelectColorCellBindingModel_> listBuildModels = buildModels();
        GridView gridView = getGridView();
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        gridView.setAdapter((ListAdapter) new ColorPickerGridAdapter(fragmentActivityRequireActivity, listBuildModels));
        if (integer < getResolver().getInteger(R.integer.colorPickerGridMaxStatic)) {
            getGridView().setNumColumns(integer);
        } else {
            getGridView().setNumColumns(-1);
        }
        getGridView().setOnTouchListener(new View.OnTouchListener() { // from class: com.cccis.cccone.views.workFile.areas.vehicle.EditColorViewController$$ExternalSyntheticLambda0
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return EditColorViewController.configureView$lambda$0(this.f$0, view, motionEvent);
            }
        });
        getColorPickerContent().setOnClickListener(new View.OnClickListener() { // from class: com.cccis.cccone.views.workFile.areas.vehicle.EditColorViewController$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                EditColorViewController.configureView$lambda$1(this.f$0, view);
            }
        });
    }

    static final boolean configureView$lambda$0(EditColorViewController editColorViewController, View view, MotionEvent event) {
        Intrinsics.checkNotNullParameter(view, "<unused var>");
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.getActionMasked() != 1 || !KeyboardUtil.isAcceptingInput(editColorViewController.requireActivity())) {
            return false;
        }
        KeyboardUtil.hideAndClearFocus(editColorViewController.requireActivity());
        return false;
    }

    static final void configureView$lambda$1(EditColorViewController editColorViewController, View view) {
        if (KeyboardUtil.isAcceptingInput(editColorViewController.requireActivity())) {
            KeyboardUtil.hideAndClearFocus(editColorViewController.requireActivity());
        }
    }

    private final List<SelectColorCellBindingModel_> buildModels() {
        ArrayList arrayList = new ArrayList();
        for (ColorPaletteItem colorPaletteItem : getViewModel().getColorItems()) {
            SelectColorCellBindingModel_ selectColorCellBindingModel_ = new SelectColorCellBindingModel_();
            selectColorCellBindingModel_.mo10459id((CharSequence) colorPaletteItem.getName());
            selectColorCellBindingModel_.viewModel(colorPaletteItem);
            selectColorCellBindingModel_.delegate((ColorPickerDelegate) this);
            arrayList.add(selectColorCellBindingModel_);
        }
        return arrayList;
    }

    @Override // androidx.fragment.app.Fragment
    public boolean onOptionsItemSelected(MenuItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        if (handleOptionsItemSelected(item)) {
            return true;
        }
        return super.onOptionsItemSelected(item);
    }

    @Override // com.cccis.framework.ui.android.base.TraitToolbarViewController
    public boolean handleOptionsItemSelected(MenuItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        if (item.getItemId() != 16908332) {
            return false;
        }
        setActivityResult();
        return super.handleOptionsItemSelected(item);
    }

    private final void setActivityResult() {
        FragmentActivity activity = getActivity();
        if (activity != null) {
            Intent intent = new Intent();
            EditColorViewControllerKt.setResult(intent, EditColorViewControllerKt.editColorIntentKey(activity), new ColorPickerResult(getViewModel().getUpdatedColor(), getViewModel().getSource()));
            Unit unit = Unit.INSTANCE;
            activity.setResult(-1, intent);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        SingleFragmentActivity singleFragmentActivity = context instanceof SingleFragmentActivity ? (SingleFragmentActivity) context : null;
        if (singleFragmentActivity != null) {
            singleFragmentActivity.setListener(this.activityFinishListener);
        }
    }

    @Override // com.cccis.cccone.views.workFile.areas.vehicle.viewModels.ColorPickerDelegate
    public void onColorSelected(String color) {
        Intrinsics.checkNotNullParameter(color, "color");
        getViewModel().setSource(ColorInputSource.Picker);
        getViewModel().setUpdatedColor(color);
        setActivityResult();
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.finish();
        }
    }

    /* JADX INFO: compiled from: EditColorViewController.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rR\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u000e"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/vehicle/EditColorViewController$Companion;", "", "<init>", "()V", "editColorIntentKey", "", "getEditColorIntentKey", "()I", "createColorArgsBundle", "Landroid/os/Bundle;", "viewModel", "Lcom/cccis/cccone/views/workFile/areas/vehicle/viewModels/ColorPickerViewModel;", "bundleKey", "", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final int getEditColorIntentKey() {
            return EditColorViewController.editColorIntentKey;
        }

        public final Bundle createColorArgsBundle(ColorPickerViewModel viewModel, String bundleKey) {
            Intrinsics.checkNotNullParameter(viewModel, "viewModel");
            Intrinsics.checkNotNullParameter(bundleKey, "bundleKey");
            Bundle bundle = new Bundle();
            bundle.putParcelable(bundleKey, viewModel);
            return bundle;
        }
    }
}
