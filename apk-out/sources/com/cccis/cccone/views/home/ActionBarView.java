package com.cccis.cccone.views.home;

import android.content.Context;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.EditText;
import android.widget.FrameLayout;
import com.cccis.cccone.databinding.ActionbarViewBinding;

/* JADX INFO: loaded from: classes6.dex */
public class ActionBarView extends FrameLayout implements TextWatcher {
    private ActionbarViewBinding binding;
    Delegate delegate;

    public interface Delegate {
        void onHamburgerButtonClicked();

        void onSearchTextChanged();

        void onSearchTextFocusChanged(boolean z);

        void onSearchTextTap();
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    public EditText getHomeActionBarSearch() {
        return this.binding.homeActionBarSearch;
    }

    public View getActionbarClear() {
        return this.binding.actionbarClear;
    }

    public ActionBarDrawerToggleButton getActionBarToggleBtn() {
        return this.binding.actionBarToggleBtn;
    }

    public ActionBarView(Context context) {
        super(context);
        init(context);
    }

    public ActionBarView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        init(context);
    }

    public ActionBarView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        init(context);
    }

    public ActionBarView(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        init(context);
    }

    private void init(Context context) {
        this.binding = ActionbarViewBinding.inflate(LayoutInflater.from(context), this, true);
        setClipToOutline(true);
        this.binding.homeActionBarSearch.setOnClickListener(new View.OnClickListener() { // from class: com.cccis.cccone.views.home.ActionBarView$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.lambda$init$0(view);
            }
        });
        this.binding.homeActionBarSearch.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.cccis.cccone.views.home.ActionBarView$$ExternalSyntheticLambda1
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z) {
                this.f$0.lambda$init$1(view, z);
            }
        });
        this.binding.actionbarClear.setOnClickListener(new View.OnClickListener() { // from class: com.cccis.cccone.views.home.ActionBarView$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.lambda$init$2(view);
            }
        });
        this.binding.actionBarToggleBtn.setOnClickListener(new View.OnClickListener() { // from class: com.cccis.cccone.views.home.ActionBarView$$ExternalSyntheticLambda3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.lambda$init$3(view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$init$0(View view) {
        Delegate delegate = this.delegate;
        if (delegate != null) {
            delegate.onSearchTextTap();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$init$1(View view, boolean z) {
        Delegate delegate = this.delegate;
        if (delegate != null) {
            delegate.onSearchTextFocusChanged(z);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$init$2(View view) {
        if (this.binding.homeActionBarSearch.getText().toString().isEmpty()) {
            return;
        }
        this.binding.homeActionBarSearch.setText("");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$init$3(View view) {
        onHamburgerButtonClicked();
    }

    public void setDelegate(Delegate delegate) {
        this.delegate = delegate;
    }

    public void onHamburgerButtonClicked() {
        Delegate delegate = this.delegate;
        if (delegate != null) {
            delegate.onHamburgerButtonClicked();
        }
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        this.binding.actionBarToggleBtn.animateArrowToHamburger();
        this.binding.homeActionBarSearch.addTextChangedListener(this);
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        if (this.binding.homeActionBarSearch.getText().toString().isEmpty()) {
            hideClearButton();
        } else {
            showClearButton();
        }
        Delegate delegate = this.delegate;
        if (delegate != null) {
            delegate.onSearchTextChanged();
        }
    }

    public void showClearButton() {
        if (this.binding.actionbarClear.getVisibility() != 0) {
            this.binding.actionbarClear.setVisibility(0);
        }
    }

    public void hideClearButton() {
        if (8 != this.binding.actionbarClear.getVisibility()) {
            this.binding.actionbarClear.setVisibility(4);
        }
    }

    public void initForNewDesign() {
        this.binding.actionBarToggleBtn.animateHamburgerToArrow();
        this.binding.actionBarToggleBtn.setVisibility(8);
        this.binding.homeActionBarSearch.setPadding(18, 0, 0, 0);
    }

    public void showBackButtonForNewDesign() {
        this.binding.homeActionBarSearch.setPadding(0, 0, 0, 0);
        this.binding.actionBarToggleBtn.setVisibility(0);
    }
}
