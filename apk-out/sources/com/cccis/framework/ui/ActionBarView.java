package com.cccis.framework.ui;

import android.content.Context;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.EditText;
import com.cccis.framework.ui.databinding.ActionbarViewBinding;
import com.cccis.framework.ui.widget.CCCFrameLayout;
import com.cccis.framework.ui.widget.CCCImageView;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ActionBarView.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u0002:\u0001+B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\b\u0010\u001d\u001a\u00020\u001eH\u0014J(\u0010\u001f\u001a\u00020\u001e2\u0006\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020\b2\u0006\u0010#\u001a\u00020\b2\u0006\u0010$\u001a\u00020\bH\u0016J(\u0010%\u001a\u00020\u001e2\u0006\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020\b2\u0006\u0010&\u001a\u00020\b2\u0006\u0010#\u001a\u00020\bH\u0016J\u0010\u0010'\u001a\u00020\u001e2\u0006\u0010 \u001a\u00020(H\u0016J\b\u0010)\u001a\u00020\u001eH\u0002J\b\u0010*\u001a\u00020\u001eH\u0002R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0011\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u0017\u001a\u0004\u0018\u00010\u0018X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001c¨\u0006,"}, d2 = {"Lcom/cccis/framework/ui/ActionBarView;", "Lcom/cccis/framework/ui/widget/CCCFrameLayout;", "Landroid/text/TextWatcher;", "ctx", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyle", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "binding", "Lcom/cccis/framework/ui/databinding/ActionbarViewBinding;", "searchEditText", "Landroid/widget/EditText;", "getSearchEditText", "()Landroid/widget/EditText;", "toggleButton", "Lcom/cccis/framework/ui/ActionBarDrawerToggleButton;", "getToggleButton", "()Lcom/cccis/framework/ui/ActionBarDrawerToggleButton;", "clearButton", "Lcom/cccis/framework/ui/widget/CCCImageView;", "delegate", "Lcom/cccis/framework/ui/ActionBarView$Delegate;", "getDelegate", "()Lcom/cccis/framework/ui/ActionBarView$Delegate;", "setDelegate", "(Lcom/cccis/framework/ui/ActionBarView$Delegate;)V", "onFinishInflate", "", "beforeTextChanged", "s", "", "start", "count", "after", "onTextChanged", "before", "afterTextChanged", "Landroid/text/Editable;", "showClearButton", "hideClearButton", "Delegate", "FrameworkUI"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ActionBarView extends CCCFrameLayout implements TextWatcher {
    private final ActionbarViewBinding binding;
    private final CCCImageView clearButton;
    private Delegate delegate;
    private final EditText searchEditText;
    private final ActionBarDrawerToggleButton toggleButton;

    /* JADX INFO: compiled from: ActionBarView.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H&J\b\u0010\u0007\u001a\u00020\u0003H&J\b\u0010\b\u001a\u00020\u0003H&¨\u0006\tÀ\u0006\u0003"}, d2 = {"Lcom/cccis/framework/ui/ActionBarView$Delegate;", "", "onSearchTextTap", "", "onSearchTextFocusChanged", "hasFocus", "", "onSearchTextChanged", "onHamburgerButtonClicked", "FrameworkUI"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public interface Delegate {
        void onHamburgerButtonClicked();

        void onSearchTextChanged();

        void onSearchTextFocusChanged(boolean hasFocus);

        void onSearchTextTap();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ActionBarView(Context ctx) {
        this(ctx, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ActionBarView(Context ctx, AttributeSet attributeSet) {
        this(ctx, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable s) {
        Intrinsics.checkNotNullParameter(s, "s");
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence s, int start, int count, int after) {
        Intrinsics.checkNotNullParameter(s, "s");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ActionBarView(Context ctx, AttributeSet attributeSet, int i) {
        super(ctx, attributeSet, i);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        ActionbarViewBinding actionbarViewBindingInflate = ActionbarViewBinding.inflate(LayoutInflater.from(ctx), this, true);
        Intrinsics.checkNotNullExpressionValue(actionbarViewBindingInflate, "inflate(...)");
        this.binding = actionbarViewBindingInflate;
        EditText homeActionBarSearch = actionbarViewBindingInflate.homeActionBarSearch;
        Intrinsics.checkNotNullExpressionValue(homeActionBarSearch, "homeActionBarSearch");
        this.searchEditText = homeActionBarSearch;
        ActionBarDrawerToggleButton actionBarToggleBtn = actionbarViewBindingInflate.actionBarToggleBtn;
        Intrinsics.checkNotNullExpressionValue(actionBarToggleBtn, "actionBarToggleBtn");
        this.toggleButton = actionBarToggleBtn;
        CCCImageView actionbarClear = actionbarViewBindingInflate.actionbarClear;
        Intrinsics.checkNotNullExpressionValue(actionbarClear, "actionbarClear");
        this.clearButton = actionbarClear;
        setClipToOutline(true);
        actionBarToggleBtn.setOnClickListener(new View.OnClickListener() { // from class: com.cccis.framework.ui.ActionBarView$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ActionBarView._init_$lambda$0(this.f$0, view);
            }
        });
        homeActionBarSearch.setOnClickListener(new View.OnClickListener() { // from class: com.cccis.framework.ui.ActionBarView$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ActionBarView._init_$lambda$1(this.f$0, view);
            }
        });
        homeActionBarSearch.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.cccis.framework.ui.ActionBarView$$ExternalSyntheticLambda2
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z) {
                ActionBarView._init_$lambda$2(this.f$0, view, z);
            }
        });
        actionbarClear.setOnClickListener(new View.OnClickListener() { // from class: com.cccis.framework.ui.ActionBarView$$ExternalSyntheticLambda3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ActionBarView._init_$lambda$3(this.f$0, view);
            }
        });
    }

    public /* synthetic */ ActionBarView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    public final EditText getSearchEditText() {
        return this.searchEditText;
    }

    public final ActionBarDrawerToggleButton getToggleButton() {
        return this.toggleButton;
    }

    public final Delegate getDelegate() {
        return this.delegate;
    }

    public final void setDelegate(Delegate delegate) {
        this.delegate = delegate;
    }

    static final void _init_$lambda$0(ActionBarView actionBarView, View view) {
        Delegate delegate = actionBarView.delegate;
        if (delegate != null) {
            delegate.onHamburgerButtonClicked();
        }
    }

    static final void _init_$lambda$1(ActionBarView actionBarView, View view) {
        Delegate delegate = actionBarView.delegate;
        if (delegate != null) {
            delegate.onSearchTextTap();
        }
    }

    static final void _init_$lambda$2(ActionBarView actionBarView, View view, boolean z) {
        Delegate delegate = actionBarView.delegate;
        if (delegate != null) {
            delegate.onSearchTextFocusChanged(z);
        }
    }

    static final void _init_$lambda$3(ActionBarView actionBarView, View view) {
        if (actionBarView.searchEditText.getText().toString().length() > 0) {
            actionBarView.searchEditText.setText("");
        }
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        this.toggleButton.animateArrowToHamburger();
        this.searchEditText.addTextChangedListener(this);
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence s, int start, int before, int count) {
        Intrinsics.checkNotNullParameter(s, "s");
        if (this.searchEditText.getText().toString().length() == 0) {
            hideClearButton();
        } else {
            showClearButton();
        }
        Delegate delegate = this.delegate;
        if (delegate != null) {
            delegate.onSearchTextChanged();
        }
    }

    private final void showClearButton() {
        if (this.clearButton.getVisibility() != 0) {
            this.clearButton.setVisibility(0);
        }
    }

    private final void hideClearButton() {
        if (8 != this.clearButton.getVisibility()) {
            this.clearButton.setVisibility(4);
        }
    }
}
