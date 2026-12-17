package com.cccis.cccone.views.diagnostic.history.scan;

import android.content.Context;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.view.ViewGroupKt;
import com.cccis.cccone.databinding.DiagnosticBottomsheetViewBinding;
import com.cccis.framework.ui.R;
import com.google.android.material.chip.Chip;
import com.google.android.material.chip.ChipGroup;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: BottomSheetFiltersView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001:\u0001-B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u000e\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020%J\b\u0010\u0016\u001a\u00020#H\u0002J\u001c\u0010&\u001a\u00020#2\f\u0010'\u001a\b\u0012\u0004\u0012\u00020)0(2\u0006\u0010*\u001a\u00020)J\b\u0010+\u001a\u00020#H\u0002J\u0006\u0010,\u001a\u00020#R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u0018\u001a\u0004\u0018\u00010\u0019X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u000e\u0010\u001e\u001a\u00020\u001fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006."}, d2 = {"Lcom/cccis/cccone/views/diagnostic/history/scan/BottomSheetFiltersView;", "Landroid/widget/FrameLayout;", "ctx", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "binding", "Lcom/cccis/cccone/databinding/DiagnosticBottomsheetViewBinding;", "searchBox", "Landroid/widget/EditText;", "getSearchBox", "()Landroid/widget/EditText;", "filterGroup", "Lcom/google/android/material/chip/ChipGroup;", "endIcon", "Landroid/widget/ImageView;", "filterAssignedToMe", "Lcom/google/android/material/chip/Chip;", "reset", "Landroid/widget/TextView;", "delegate", "Lcom/cccis/cccone/views/diagnostic/history/scan/BottomSheetFiltersView$Delegate;", "getDelegate", "()Lcom/cccis/cccone/views/diagnostic/history/scan/BottomSheetFiltersView$Delegate;", "setDelegate", "(Lcom/cccis/cccone/views/diagnostic/history/scan/BottomSheetFiltersView$Delegate;)V", "scale", "", "closePadding", "searchPadding", "hideAssignToMeFilter", "", "isUserTechnician", "", "updateStates", "filterList", "", "", "currentKeyword", "setOnCheckedChangeListeners", "clearOnCheckedChangeListeners", "Delegate", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class BottomSheetFiltersView extends FrameLayout {
    public static final int $stable = 8;
    private final DiagnosticBottomsheetViewBinding binding;
    private final int closePadding;
    private Delegate delegate;
    private final ImageView endIcon;
    private final Chip filterAssignedToMe;
    private final ChipGroup filterGroup;
    private final TextView reset;
    private final float scale;
    private final EditText searchBox;
    private final int searchPadding;

    /* JADX INFO: compiled from: BottomSheetFiltersView.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&J\u0010\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\u0005H&J\b\u0010\n\u001a\u00020\u0003H&¨\u0006\u000bÀ\u0006\u0003"}, d2 = {"Lcom/cccis/cccone/views/diagnostic/history/scan/BottomSheetFiltersView$Delegate;", "", "onFilterChecked", "", "text", "", "checked", "", "onKeywordEntered", "keyword", "onResetClicked", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public interface Delegate {
        void onFilterChecked(String text, boolean checked);

        void onKeywordEntered(String keyword);

        void onResetClicked();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BottomSheetFiltersView(Context ctx) {
        this(ctx, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BottomSheetFiltersView(Context ctx, AttributeSet attributeSet) {
        this(ctx, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BottomSheetFiltersView(Context ctx, AttributeSet attributeSet, int i) {
        super(ctx, attributeSet, i);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        DiagnosticBottomsheetViewBinding diagnosticBottomsheetViewBindingInflate = DiagnosticBottomsheetViewBinding.inflate(LayoutInflater.from(ctx), this, true);
        Intrinsics.checkNotNullExpressionValue(diagnosticBottomsheetViewBindingInflate, "inflate(...)");
        this.binding = diagnosticBottomsheetViewBindingInflate;
        EditText tietSearch = diagnosticBottomsheetViewBindingInflate.tietSearch;
        Intrinsics.checkNotNullExpressionValue(tietSearch, "tietSearch");
        this.searchBox = tietSearch;
        ChipGroup filterGroup = diagnosticBottomsheetViewBindingInflate.filterGroup;
        Intrinsics.checkNotNullExpressionValue(filterGroup, "filterGroup");
        this.filterGroup = filterGroup;
        ImageView endIcon = diagnosticBottomsheetViewBindingInflate.endIcon;
        Intrinsics.checkNotNullExpressionValue(endIcon, "endIcon");
        this.endIcon = endIcon;
        Chip filterAssignedToMe = diagnosticBottomsheetViewBindingInflate.filterAssignedToMe;
        Intrinsics.checkNotNullExpressionValue(filterAssignedToMe, "filterAssignedToMe");
        this.filterAssignedToMe = filterAssignedToMe;
        TextView reset = diagnosticBottomsheetViewBindingInflate.reset;
        Intrinsics.checkNotNullExpressionValue(reset, "reset");
        this.reset = reset;
        float f = getResources().getDisplayMetrics().density;
        this.scale = f;
        this.closePadding = (int) (7.0f * f);
        this.searchPadding = (int) (9.0f * f);
        reset.setOnClickListener(new View.OnClickListener() { // from class: com.cccis.cccone.views.diagnostic.history.scan.BottomSheetFiltersView$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.reset();
            }
        });
        tietSearch.setImeOptions(6);
        tietSearch.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: com.cccis.cccone.views.diagnostic.history.scan.BottomSheetFiltersView$$ExternalSyntheticLambda2
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i2, KeyEvent keyEvent) {
                return BottomSheetFiltersView._init_$lambda$1(this.f$0, textView, i2, keyEvent);
            }
        });
        tietSearch.addTextChangedListener(new TextWatcher() { // from class: com.cccis.cccone.views.diagnostic.history.scan.BottomSheetFiltersView$special$$inlined$doOnTextChanged$1
            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable s) {
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence text, int start, int count, int after) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence text, int start, int before, int count) {
                if (text == null || StringsKt.isBlank(text)) {
                    ImageView imageView = this.this$0.endIcon;
                    imageView.setPadding(this.this$0.searchPadding, this.this$0.searchPadding, this.this$0.searchPadding, this.this$0.searchPadding);
                    imageView.setImageResource(R.drawable.ic_search);
                } else {
                    ImageView imageView2 = this.this$0.endIcon;
                    imageView2.setPadding(this.this$0.closePadding, this.this$0.closePadding, this.this$0.closePadding, this.this$0.closePadding);
                    imageView2.setImageResource(R.drawable.ic_close_24x24_gray);
                    final BottomSheetFiltersView bottomSheetFiltersView = this.this$0;
                    imageView2.setOnClickListener(new View.OnClickListener() { // from class: com.cccis.cccone.views.diagnostic.history.scan.BottomSheetFiltersView$3$1$1
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            bottomSheetFiltersView.getSearchBox().setText((CharSequence) null);
                        }
                    });
                }
            }
        });
    }

    public /* synthetic */ BottomSheetFiltersView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    public final EditText getSearchBox() {
        return this.searchBox;
    }

    public final Delegate getDelegate() {
        return this.delegate;
    }

    public final void setDelegate(Delegate delegate) {
        this.delegate = delegate;
    }

    static final boolean _init_$lambda$1(BottomSheetFiltersView bottomSheetFiltersView, TextView textView, int i, KeyEvent keyEvent) {
        if (i != 6) {
            return false;
        }
        Delegate delegate = bottomSheetFiltersView.delegate;
        if (delegate == null) {
            return true;
        }
        delegate.onKeywordEntered(StringsKt.trim((CharSequence) textView.getText().toString()).toString());
        return true;
    }

    public final void hideAssignToMeFilter(boolean isUserTechnician) {
        this.filterAssignedToMe.setVisibility(isUserTechnician ? 8 : 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void reset() {
        this.filterGroup.clearCheck();
        this.searchBox.setText((CharSequence) null);
        Delegate delegate = this.delegate;
        if (delegate != null) {
            delegate.onResetClicked();
        }
    }

    public final void updateStates(List<String> filterList, String currentKeyword) {
        String strSubstring;
        Intrinsics.checkNotNullParameter(filterList, "filterList");
        Intrinsics.checkNotNullParameter(currentKeyword, "currentKeyword");
        Iterator<View> it = ViewGroupKt.getChildren(this.filterGroup).iterator();
        while (true) {
            boolean zContains = false;
            if (!it.hasNext()) {
                break;
            }
            View next = it.next();
            Intrinsics.checkNotNull(next, "null cannot be cast to non-null type com.google.android.material.chip.Chip");
            Chip chip = (Chip) next;
            if (!filterList.isEmpty()) {
                zContains = filterList.contains(chip.getText().toString());
            }
            chip.setChecked(zContains);
        }
        EditText editText = this.searchBox;
        String str = currentKeyword;
        if (StringsKt.isBlank(str)) {
            strSubstring = "";
        } else {
            strSubstring = currentKeyword.substring(1, StringsKt.getLastIndex(str));
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        }
        editText.setText(strSubstring);
        Editable text = this.searchBox.getText();
        this.searchBox.setSelection(text != null ? text.length() : 0);
        setOnCheckedChangeListeners();
    }

    private final void setOnCheckedChangeListeners() {
        for (final View view : ViewGroupKt.getChildren(this.filterGroup)) {
            Intrinsics.checkNotNull(view, "null cannot be cast to non-null type com.google.android.material.chip.Chip");
            ((Chip) view).setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.cccis.cccone.views.diagnostic.history.scan.BottomSheetFiltersView$$ExternalSyntheticLambda0
                @Override // android.widget.CompoundButton.OnCheckedChangeListener
                public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                    BottomSheetFiltersView.setOnCheckedChangeListeners$lambda$0$0(this.f$0, view, compoundButton, z);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setOnCheckedChangeListeners$lambda$0$0(BottomSheetFiltersView bottomSheetFiltersView, View view, CompoundButton view2, boolean z) {
        Intrinsics.checkNotNullParameter(view2, "view");
        if (z) {
            Delegate delegate = bottomSheetFiltersView.delegate;
            if (delegate != null) {
                delegate.onFilterChecked(view2.getText().toString(), z);
                return;
            }
            return;
        }
        ((Chip) view).setChecked(true);
    }

    public final void clearOnCheckedChangeListeners() {
        for (View view : ViewGroupKt.getChildren(this.filterGroup)) {
            Intrinsics.checkNotNull(view, "null cannot be cast to non-null type com.google.android.material.chip.Chip");
            ((Chip) view).setOnCheckedChangeListener(null);
        }
    }
}
