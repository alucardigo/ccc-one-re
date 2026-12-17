package com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.common;

import android.content.Context;
import android.graphics.Color;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.MotionEvent;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.core.view.KeyEventDispatcher;
import androidx.core.widget.NestedScrollView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LiveData;
import com.cccis.cccone.R;
import com.cccis.cccone.app.ui.viewControllers.PhotoCaptureController;
import com.cccis.cccone.p002domainobjects.SopItemType;
import com.cccis.cccone.views.workFile.areas.checklistTab.photoCapture.ChecklistPhotoCaptureController;
import com.cccis.cccone.views.workFile.areas.checklistTab.photoCapture.ChecklistPhotoCaptureDelegate;
import com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.common.ISopItemDetailModel;
import com.cccis.framework.core.android.imaging.BitmapProviderFactory;
import com.cccis.framework.core.android.tools.ColorResCache;
import com.cccis.framework.core.common.dependencyInjection.IDaggerComponent;
import com.cccis.framework.core.common.dependencyInjection.IInjector;
import com.cccis.framework.ui.CloudImageView;
import com.cccis.framework.ui.android.InputFilters;
import java.lang.ref.WeakReference;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: SopItemBaseFragments.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\b'\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u00020\u00032\u00020\u00042\b\u0012\u0004\u0012\u0002H\u00010\u00052\u00020\u0006B\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0012\u00100\u001a\u0002012\b\u00102\u001a\u0004\u0018\u000103H\u0016J\u0010\u00104\u001a\u0002012\u0006\u00105\u001a\u000206H\u0016J\u0010\u00107\u001a\u0002012\u0006\u00105\u001a\u000206H\u0017J\b\u00108\u001a\u000201H\u0002J\u0010\u00109\u001a\u0002012\u0006\u0010:\u001a\u00020;H\u0016J\u0010\u0010<\u001a\u0002012\u0006\u0010:\u001a\u00020;H\u0002J\u0006\u0010=\u001a\u000201J\u0006\u0010>\u001a\u000201J\b\u0010?\u001a\u000201H\u0016J\b\u0010@\u001a\u000201H\u0016J\b\u0010A\u001a\u000201H\u0016J\u000e\u0010B\u001a\u0002012\u0006\u0010C\u001a\u00020DR\u001e\u0010\t\u001a\u00020\n8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001b\u0010\u000f\u001a\u00020\u00108FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u001c\u0010\u001b\u001a\u0004\u0018\u00010\u001cX\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\u0010\u0010!\u001a\u0004\u0018\u00010\"X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010#\u001a\u0004\u0018\u00010\u001cX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010$\u001a\u0004\u0018\u00010\u001cX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010%\u001a\u0004\u0018\u00010&X\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010'\u001a\u00020&8F¢\u0006\u0006\u001a\u0004\b(\u0010)R$\u0010+\u001a\u00028\u00002\u0006\u0010*\u001a\u00028\u00008V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/¨\u0006E"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/checklistTab/sopItemDetail/common/SopItemDetailBaseFragment;", "VM", "Lcom/cccis/cccone/views/workFile/areas/checklistTab/sopItemDetail/common/ISopItemDetailModel;", "Lcom/cccis/cccone/views/workFile/areas/checklistTab/sopItemDetail/common/SopItemBaseFragment;", "Lkotlinx/coroutines/CoroutineScope;", "Lcom/cccis/cccone/views/workFile/areas/checklistTab/sopItemDetail/common/ISopItemDetailFragment;", "Lcom/cccis/cccone/views/workFile/areas/checklistTab/photoCapture/ChecklistPhotoCaptureDelegate;", "<init>", "()V", "bitmapProviderFactory", "Lcom/cccis/framework/core/android/imaging/BitmapProviderFactory;", "getBitmapProviderFactory", "()Lcom/cccis/framework/core/android/imaging/BitmapProviderFactory;", "setBitmapProviderFactory", "(Lcom/cccis/framework/core/android/imaging/BitmapProviderFactory;)V", "itemPhotoCaptureController", "Lcom/cccis/cccone/views/workFile/areas/checklistTab/photoCapture/ChecklistPhotoCaptureController;", "getItemPhotoCaptureController", "()Lcom/cccis/cccone/views/workFile/areas/checklistTab/photoCapture/ChecklistPhotoCaptureController;", "itemPhotoCaptureController$delegate", "Lkotlin/Lazy;", "descriptionScrollView", "Landroidx/core/widget/NestedScrollView;", "getDescriptionScrollView", "()Landroidx/core/widget/NestedScrollView;", "setDescriptionScrollView", "(Landroidx/core/widget/NestedScrollView;)V", "descriptionLabel", "Landroid/widget/TextView;", "getDescriptionLabel", "()Landroid/widget/TextView;", "setDescriptionLabel", "(Landroid/widget/TextView;)V", "imageView", "Lcom/cccis/framework/ui/CloudImageView;", "addPhotoText", "notesErrorText", "notesEditText", "Landroid/widget/EditText;", "requireNotesEdit", "getRequireNotesEdit", "()Landroid/widget/EditText;", "value", "viewModel", "getViewModel", "()Lcom/cccis/cccone/views/workFile/areas/checklistTab/sopItemDetail/common/ISopItemDetailModel;", "setViewModel", "(Lcom/cccis/cccone/views/workFile/areas/checklistTab/sopItemDetail/common/ISopItemDetailModel;)V", "onActivityCreated", "", "savedInstanceState", "Landroid/os/Bundle;", "bindViews", "rootView", "Landroid/view/View;", "initViews", "onCapturePhoto", "onChecklistPhotoCaptured", "guid", "", "updateThumbnail", "showPhotoRequiredError", "showNoteRequiredError", "configureToolbar", "onResume", "onDestroyView", "descriptionLabelVisibilityHandler", "isKeyboardVisible", "", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class SopItemDetailBaseFragment<VM extends ISopItemDetailModel> extends SopItemBaseFragment implements CoroutineScope, ISopItemDetailFragment<VM>, ChecklistPhotoCaptureDelegate {
    public static final int $stable = 8;
    private TextView addPhotoText;

    @Inject
    public BitmapProviderFactory bitmapProviderFactory;
    private TextView descriptionLabel;
    private NestedScrollView descriptionScrollView;
    private CloudImageView imageView;

    /* JADX INFO: renamed from: itemPhotoCaptureController$delegate, reason: from kotlin metadata */
    private final Lazy itemPhotoCaptureController = LazyKt.lazy(new Function0() { // from class: com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.common.SopItemDetailBaseFragment$$ExternalSyntheticLambda6
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return SopItemDetailBaseFragment.itemPhotoCaptureController_delegate$lambda$0(this.f$0);
        }
    });
    private EditText notesEditText;
    private TextView notesErrorText;

    public final BitmapProviderFactory getBitmapProviderFactory() {
        BitmapProviderFactory bitmapProviderFactory = this.bitmapProviderFactory;
        if (bitmapProviderFactory != null) {
            return bitmapProviderFactory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("bitmapProviderFactory");
        return null;
    }

    public final void setBitmapProviderFactory(BitmapProviderFactory bitmapProviderFactory) {
        Intrinsics.checkNotNullParameter(bitmapProviderFactory, "<set-?>");
        this.bitmapProviderFactory = bitmapProviderFactory;
    }

    public final ChecklistPhotoCaptureController getItemPhotoCaptureController() {
        return (ChecklistPhotoCaptureController) this.itemPhotoCaptureController.getValue();
    }

    static final ChecklistPhotoCaptureController itemPhotoCaptureController_delegate$lambda$0(SopItemDetailBaseFragment sopItemDetailBaseFragment) {
        return new ChecklistPhotoCaptureController(sopItemDetailBaseFragment.requireActivity(), sopItemDetailBaseFragment);
    }

    protected final NestedScrollView getDescriptionScrollView() {
        return this.descriptionScrollView;
    }

    protected final void setDescriptionScrollView(NestedScrollView nestedScrollView) {
        this.descriptionScrollView = nestedScrollView;
    }

    protected final TextView getDescriptionLabel() {
        return this.descriptionLabel;
    }

    protected final void setDescriptionLabel(TextView textView) {
        this.descriptionLabel = textView;
    }

    public final EditText getRequireNotesEdit() {
        EditText editText = this.notesEditText;
        if (editText != null) {
            return editText;
        }
        throw new IllegalArgumentException("Required value was null.".toString());
    }

    @Override // com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.common.ISopItemDetailFragment
    public VM getViewModel() {
        ISopItemModel baseModel = getBaseModel();
        Intrinsics.checkNotNull(baseModel, "null cannot be cast to non-null type VM of com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.common.SopItemDetailBaseFragment");
        return (VM) baseModel;
    }

    @Override // com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.common.ISopItemDetailFragment
    public void setViewModel(VM value) {
        Intrinsics.checkNotNullParameter(value, "value");
        setBaseModel(value);
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle savedInstanceState) {
        LiveData<String> noteObservable;
        LiveData<String> guidObservable;
        super.onActivityCreated(savedInstanceState);
        KeyEventDispatcher.Component activity = getActivity();
        IInjector iInjector = activity instanceof IInjector ? (IInjector) activity : null;
        IDaggerComponent daggerComponent = iInjector != null ? iInjector.getDaggerComponent() : null;
        FragmentActivity activity2 = getActivity();
        Intrinsics.checkNotNull(activity2, "null cannot be cast to non-null type com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.common.SopItemDetailActivity");
        ((SopItemDetailActivity) activity2).inject(getItemPhotoCaptureController(), daggerComponent);
        FragmentActivity activity3 = getActivity();
        Intrinsics.checkNotNull(activity3, "null cannot be cast to non-null type com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.common.SopItemDetailActivity");
        PhotoCaptureController photoCaptureController = getItemPhotoCaptureController().getPhotoCaptureController();
        Intrinsics.checkNotNullExpressionValue(photoCaptureController, "getPhotoCaptureController(...)");
        ((SopItemDetailActivity) activity3).inject(photoCaptureController, daggerComponent);
        ISopItemDetailModel viewModel = getViewModel();
        SopItemDetailBaseModel sopItemDetailBaseModel = viewModel instanceof SopItemDetailBaseModel ? (SopItemDetailBaseModel) viewModel : null;
        if (sopItemDetailBaseModel != null && (guidObservable = sopItemDetailBaseModel.getGuidObservable()) != null) {
            guidObservable.observe(getViewLifecycleOwner(), new SopItemBaseFragmentsKt$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.common.SopItemDetailBaseFragment$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return SopItemDetailBaseFragment.onActivityCreated$lambda$0(this.f$0, (String) obj);
                }
            }));
        }
        ISopItemDetailModel viewModel2 = getViewModel();
        SopItemDetailBaseModel sopItemDetailBaseModel2 = viewModel2 instanceof SopItemDetailBaseModel ? (SopItemDetailBaseModel) viewModel2 : null;
        if (sopItemDetailBaseModel2 == null || (noteObservable = sopItemDetailBaseModel2.getNoteObservable()) == null) {
            return;
        }
        noteObservable.observe(getViewLifecycleOwner(), new SopItemBaseFragmentsKt$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.common.SopItemDetailBaseFragment$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SopItemDetailBaseFragment.onActivityCreated$lambda$1(this.f$0, (String) obj);
            }
        }));
    }

    static final Unit onActivityCreated$lambda$0(SopItemDetailBaseFragment sopItemDetailBaseFragment, String guid) {
        Intrinsics.checkNotNullParameter(guid, "guid");
        sopItemDetailBaseFragment.updateThumbnail(guid);
        return Unit.INSTANCE;
    }

    static final Unit onActivityCreated$lambda$1(SopItemDetailBaseFragment sopItemDetailBaseFragment, String note) {
        Intrinsics.checkNotNullParameter(note, "note");
        EditText editText = sopItemDetailBaseFragment.notesEditText;
        if (editText != null) {
            editText.setText(note);
        }
        return Unit.INSTANCE;
    }

    @Override // com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.common.SopItemBaseFragment
    public void bindViews(View rootView) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        this.descriptionLabel = (TextView) rootView.findViewById(R.id.description_textview);
        this.imageView = (CloudImageView) rootView.findViewById(R.id.cloudImageView);
        this.addPhotoText = (TextView) rootView.findViewById(R.id.photoRequired);
        this.notesEditText = (EditText) rootView.findViewById(R.id.notes_edittext);
        this.notesErrorText = (TextView) rootView.findViewById(R.id.notesErrorMessage);
    }

    @Override // com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.common.SopItemBaseFragment
    public void initViews(View rootView) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        final WeakReference weakReference = new WeakReference(this);
        TextView textView = this.descriptionLabel;
        if (textView != null) {
            String descriptionLabel = getViewModel().getDescriptionLabel();
            if (descriptionLabel == null || StringsKt.isBlank(descriptionLabel)) {
                textView.setVisibility(8);
            } else {
                textView.setText(getViewModel().getDescriptionLabel());
            }
        }
        CloudImageView cloudImageView = this.imageView;
        if (cloudImageView != null) {
            if (getViewModel().getSopItem().sopItemType == SopItemType.PhotoRequired) {
                cloudImageView.setContentBackgroundColor(0);
            } else {
                cloudImageView.setContentBackgroundColor(Color.parseColor("#EEEEEE"));
            }
            cloudImageView.setOnTouchListener(new View.OnTouchListener() { // from class: com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.common.SopItemDetailBaseFragment$$ExternalSyntheticLambda3
                @Override // android.view.View.OnTouchListener
                public final boolean onTouch(View view, MotionEvent motionEvent) {
                    return SopItemDetailBaseFragment.initViews$lambda$0(weakReference, view, motionEvent);
                }
            });
        }
        final EditText editText = this.notesEditText;
        if (editText != null) {
            editText.setFilters(new InputFilters.EmojiFilter[]{new InputFilters.EmojiFilter()});
            editText.addTextChangedListener(new TextWatcher() { // from class: com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.common.SopItemDetailBaseFragment.initViews.2
                @Override // android.text.TextWatcher
                public void afterTextChanged(Editable s) {
                    Intrinsics.checkNotNullParameter(s, "s");
                }

                @Override // android.text.TextWatcher
                public void beforeTextChanged(CharSequence s, int start, int count, int after) {
                    Intrinsics.checkNotNullParameter(s, "s");
                }

                @Override // android.text.TextWatcher
                public void onTextChanged(CharSequence s, int start, int before, int count) {
                    Intrinsics.checkNotNullParameter(s, "s");
                    SopItemDetailBaseFragment<VM> sopItemDetailBaseFragment = weakReference.get();
                    EditText editText2 = sopItemDetailBaseFragment != null ? ((SopItemDetailBaseFragment) sopItemDetailBaseFragment).notesEditText : null;
                    if (editText2 != null) {
                        this.getViewModel().setNote(editText2.getText().toString());
                    }
                }
            });
            editText.setOnTouchListener(new View.OnTouchListener() { // from class: com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.common.SopItemDetailBaseFragment$$ExternalSyntheticLambda4
                @Override // android.view.View.OnTouchListener
                public final boolean onTouch(View view, MotionEvent motionEvent) {
                    return SopItemDetailBaseFragment.initViews$lambda$1(view, motionEvent);
                }
            });
            TextView textView2 = this.notesErrorText;
            FragmentActivity activity = getActivity();
            if (textView2 != null && activity != null) {
                editText.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.common.SopItemDetailBaseFragment$$ExternalSyntheticLambda5
                    @Override // android.view.View.OnFocusChangeListener
                    public final void onFocusChange(View view, boolean z) {
                        SopItemDetailBaseFragment.initViews$lambda$2(weakReference, editText, view, z);
                    }
                });
            }
            if (Intrinsics.areEqual(editText.getHint(), getResources().getString(R.string.notesAsterisk))) {
                editText.requestFocus();
            }
        }
    }

    static final boolean initViews$lambda$0(WeakReference weakReference, View view, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action != 1) {
                return false;
            }
            SopItemDetailBaseFragment sopItemDetailBaseFragment = (SopItemDetailBaseFragment) weakReference.get();
            if (sopItemDetailBaseFragment != null) {
                sopItemDetailBaseFragment.onCapturePhoto();
            }
        }
        return true;
    }

    static final boolean initViews$lambda$1(View view, MotionEvent motionEvent) {
        view.getParent().requestDisallowInterceptTouchEvent((motionEvent.getAction() & 255) != 1);
        return false;
    }

    static final void initViews$lambda$2(WeakReference weakReference, EditText editText, View view, boolean z) {
        SopItemDetailBaseFragment sopItemDetailBaseFragment = (SopItemDetailBaseFragment) weakReference.get();
        EditText editText2 = sopItemDetailBaseFragment != null ? sopItemDetailBaseFragment.notesEditText : null;
        SopItemDetailBaseFragment sopItemDetailBaseFragment2 = (SopItemDetailBaseFragment) weakReference.get();
        TextView textView = sopItemDetailBaseFragment2 != null ? sopItemDetailBaseFragment2.notesErrorText : null;
        SopItemDetailBaseFragment sopItemDetailBaseFragment3 = (SopItemDetailBaseFragment) weakReference.get();
        FragmentActivity activity = sopItemDetailBaseFragment3 != null ? sopItemDetailBaseFragment3.getActivity() : null;
        if (editText2 == null || textView == null || activity == null) {
            return;
        }
        textView.setVisibility(4);
        FragmentActivity fragmentActivity = activity;
        editText.setBackground(ContextCompat.getDrawable(fragmentActivity, com.cccis.framework.ui.R.drawable.bkgd_comment));
        editText.setHintTextColor(ColorResCache.INSTANCE.getOrResolve(fragmentActivity, R.color.grey68));
        if (textView.getVisibility() == 0) {
            editText.setHintTextColor(ColorResCache.INSTANCE.getOrResolve(fragmentActivity, R.color.indicator_red));
        }
        if (editText.isFocused()) {
            editText.setHintTextColor(ColorResCache.INSTANCE.getOrResolve(fragmentActivity, R.color.primaryBlue));
        }
    }

    private final void onCapturePhoto() {
        SopItemDetailActivity sopItemActivity = getSopItemActivity();
        if (sopItemActivity != null) {
            sopItemActivity.onCapturePhoto(getItemPhotoCaptureController());
        }
    }

    @Override // com.cccis.cccone.views.workFile.areas.checklistTab.photoCapture.ChecklistPhotoCaptureDelegate
    public void onChecklistPhotoCaptured(String guid) {
        Intrinsics.checkNotNullParameter(guid, "guid");
        SopItemDetailActivity sopItemActivity = getSopItemActivity();
        if (sopItemActivity == null || !isAdded()) {
            return;
        }
        getViewModel().setAttachmentGuid(guid);
        updateThumbnail(guid);
        if (Intrinsics.areEqual(getRequireNotesEdit().getHint(), getResources().getString(R.string.notesAsterisk))) {
            String note = getViewModel().getNote();
            if (note == null || StringsKt.isBlank(note)) {
                sopItemActivity.resumeKeyboardForNotes();
            }
        }
    }

    private final void updateThumbnail(String guid) {
        CloudImageView cloudImageView = this.imageView;
        TextView textView = this.addPhotoText;
        if (cloudImageView == null || textView == null) {
            return;
        }
        cloudImageView.setImageProvider(getBitmapProviderFactory().create(guid, true));
        BuildersKt__Builders_commonKt.launch$default(this, null, null, new SopItemDetailBaseFragment$updateThumbnail$1$1(cloudImageView, textView, guid, null), 3, null);
    }

    public final void showPhotoRequiredError() {
        CloudImageView cloudImageView = this.imageView;
        TextView textView = this.addPhotoText;
        if (cloudImageView == null || textView == null) {
            return;
        }
        cloudImageView.setActivated(true);
        textView.setActivated(true);
    }

    public final void showNoteRequiredError() {
        EditText editText = this.notesEditText;
        TextView textView = this.notesErrorText;
        Context context = getContext();
        if (editText == null || textView == null || context == null) {
            return;
        }
        editText.setBackground(ContextCompat.getDrawable(context, com.cccis.framework.ui.R.drawable.bkgd_error_create_note));
        editText.setHintTextColor(ColorResCache.INSTANCE.getOrResolve(context, R.color.indicator_red));
        textView.setVisibility(0);
    }

    @Override // com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.common.SopItemBaseFragment
    public void configureToolbar() {
        SopItemDetailActivity sopItemActivity;
        if (!getViewModel().getShouldLaunchTrainingWebSite() || (sopItemActivity = getSopItemActivity()) == null) {
            return;
        }
        sopItemActivity.configureTrainingBtn(new View.OnClickListener() { // from class: com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.common.SopItemDetailBaseFragment$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.getViewModel().launchTrainingUrl();
            }
        });
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        String attachmentGuid;
        super.onResume();
        ISopItemDetailModel viewModel = getViewModel();
        SopItemDetailBaseModel sopItemDetailBaseModel = viewModel instanceof SopItemDetailBaseModel ? (SopItemDetailBaseModel) viewModel : null;
        if (sopItemDetailBaseModel == null || (attachmentGuid = sopItemDetailBaseModel.getAttachmentGuid()) == null) {
            return;
        }
        ISopItemDetailModel viewModel2 = getViewModel();
        SopItemDetailBaseModel sopItemDetailBaseModel2 = viewModel2 instanceof SopItemDetailBaseModel ? (SopItemDetailBaseModel) viewModel2 : null;
        if (sopItemDetailBaseModel2 != null) {
            sopItemDetailBaseModel2.updateGuidObservable(attachmentGuid);
        }
    }

    @Override // com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.common.SopItemBaseFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        getItemPhotoCaptureController().dispose();
        super.onDestroyView();
    }

    public final void descriptionLabelVisibilityHandler(boolean isKeyboardVisible) {
        TextView textView = this.descriptionLabel;
        if (textView != null) {
            if (isKeyboardVisible) {
                textView.setEllipsize(TextUtils.TruncateAt.END);
                textView.setMaxLines(1);
                textView.setSingleLine(true);
            } else {
                textView.setSingleLine(false);
                textView.setEllipsize(null);
                textView.setMaxLines(Integer.MAX_VALUE);
            }
        }
    }
}
