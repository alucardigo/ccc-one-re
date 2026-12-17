package com.cccis.cccone.views.navigationHub.location_search;

import android.app.Activity;
import android.content.Context;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.EditText;
import android.widget.LinearLayout;
import com.cccis.cccone.databinding.LocationSearchBoxBinding;
import com.cccis.framework.core.android.tools.KeyboardManager;

/* JADX INFO: loaded from: classes6.dex */
public final class LocationSearchBox extends LinearLayout {
    private LocationSearchBoxBinding binding;
    LocationSearchTextDelegate delegate;
    final View.OnFocusChangeListener focusListener;
    final KeyboardManager keyboardManager;
    String lastSearchText;

    public interface LocationSearchTextDelegate {
        void onLocationSearchTextChanged(String str);
    }

    public LocationSearchBox(Context context) {
        super(context);
        this.lastSearchText = "";
        this.keyboardManager = new KeyboardManager((Activity) getContext());
        this.focusListener = new View.OnFocusChangeListener() { // from class: com.cccis.cccone.views.navigationHub.location_search.LocationSearchBox.1
            private int invocations = 0;

            @Override // android.view.View.OnFocusChangeListener
            public void onFocusChange(View view, boolean z) {
                if (!z && this.invocations > 0) {
                    LocationSearchBox.this.keyboardManager.hideKeyboard((EditText) view);
                }
                this.invocations++;
            }
        };
        init(context);
    }

    public LocationSearchBox(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.lastSearchText = "";
        this.keyboardManager = new KeyboardManager((Activity) getContext());
        this.focusListener = new View.OnFocusChangeListener() { // from class: com.cccis.cccone.views.navigationHub.location_search.LocationSearchBox.1
            private int invocations = 0;

            @Override // android.view.View.OnFocusChangeListener
            public void onFocusChange(View view, boolean z) {
                if (!z && this.invocations > 0) {
                    LocationSearchBox.this.keyboardManager.hideKeyboard((EditText) view);
                }
                this.invocations++;
            }
        };
        init(context);
    }

    public LocationSearchBox(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.lastSearchText = "";
        this.keyboardManager = new KeyboardManager((Activity) getContext());
        this.focusListener = new View.OnFocusChangeListener() { // from class: com.cccis.cccone.views.navigationHub.location_search.LocationSearchBox.1
            private int invocations = 0;

            @Override // android.view.View.OnFocusChangeListener
            public void onFocusChange(View view, boolean z) {
                if (!z && this.invocations > 0) {
                    LocationSearchBox.this.keyboardManager.hideKeyboard((EditText) view);
                }
                this.invocations++;
            }
        };
        init(context);
    }

    public void init(Context context) {
        this.binding = LocationSearchBoxBinding.inflate(LayoutInflater.from(context), this, true);
        hideClearSearchButton();
        this.binding.locationSearchEdittext.addTextChangedListener(new LocationSearchTextWatcher());
        this.binding.locationSearchClear.setOnClickListener(new View.OnClickListener() { // from class: com.cccis.cccone.views.navigationHub.location_search.LocationSearchBox$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.lambda$init$0(view);
            }
        });
        this.binding.locationSearchEdittext.setOnFocusChangeListener(this.focusListener);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$init$0(View view) {
        clearSearchText();
    }

    class LocationSearchTextWatcher implements TextWatcher {
        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        LocationSearchTextWatcher() {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            String string = LocationSearchBox.this.binding.locationSearchEdittext.getText().toString();
            boolean zIsEmpty = string.isEmpty();
            LocationSearchBox locationSearchBox = LocationSearchBox.this;
            if (zIsEmpty) {
                locationSearchBox.hideClearSearchButton();
            } else {
                locationSearchBox.showClearSearchButton();
            }
            if (LocationSearchBox.this.lastSearchText.equals(string)) {
                return;
            }
            LocationSearchBox.this.lastSearchText = string;
            if (LocationSearchBox.this.delegate != null) {
                LocationSearchBox.this.delegate.onLocationSearchTextChanged(charSequence.toString());
            }
        }
    }

    public void showClearSearchButton() {
        if (this.binding.locationSearchClear.getVisibility() != 0) {
            this.binding.locationSearchClear.setVisibility(0);
        }
    }

    public void hideClearSearchButton() {
        if (8 != this.binding.locationSearchClear.getVisibility()) {
            this.binding.locationSearchClear.setVisibility(8);
        }
    }

    public void clearSearchText() {
        this.binding.locationSearchEdittext.setText("");
    }

    void setDelegate(LocationSearchTextDelegate locationSearchTextDelegate) {
        this.delegate = locationSearchTextDelegate;
    }
}
