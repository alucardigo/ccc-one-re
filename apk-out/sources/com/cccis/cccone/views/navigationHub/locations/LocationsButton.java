package com.cccis.cccone.views.navigationHub.locations;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.ViewTreeObserver;
import android.widget.RelativeLayout;
import com.cccis.cccone.databinding.LocationsBtnBinding;

/* JADX INFO: loaded from: classes6.dex */
public class LocationsButton extends RelativeLayout {
    private LocationsBtnBinding binding;
    LocationsButtonDelegate delegate;
    private LocationsButtonUiState uiState;

    public interface LocationsButtonDelegate {
        void onLocationsButtonClicked();
    }

    public enum LocationsButtonUiState {
        DOWN_ARROW,
        UP_ARROW
    }

    public LocationsButton(Context context) {
        super(context);
        this.uiState = LocationsButtonUiState.DOWN_ARROW;
        init();
    }

    public LocationsButton(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.uiState = LocationsButtonUiState.DOWN_ARROW;
        init();
    }

    public LocationsButton(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.uiState = LocationsButtonUiState.DOWN_ARROW;
        init();
    }

    public LocationsButton(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.uiState = LocationsButtonUiState.DOWN_ARROW;
        init();
    }

    void init() {
        this.binding = LocationsBtnBinding.inflate(LayoutInflater.from(getContext()), this, true);
        getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.cccis.cccone.views.navigationHub.locations.LocationsButton.1
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public void onGlobalLayout() {
                LocationsButton.this.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                LocationsButton.this.setUiState(LocationsButtonUiState.DOWN_ARROW);
            }
        });
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() != 0) {
            return true;
        }
        toggleViewState();
        LocationsButtonDelegate locationsButtonDelegate = this.delegate;
        if (locationsButtonDelegate == null) {
            return true;
        }
        locationsButtonDelegate.onLocationsButtonClicked();
        return true;
    }

    public void setLocationText(String str) {
        this.binding.locationLabel.setText(str);
    }

    public void setDelegate(LocationsButtonDelegate locationsButtonDelegate) {
        this.delegate = locationsButtonDelegate;
    }

    public void setUiState(LocationsButtonUiState locationsButtonUiState) {
        int iOrdinal = locationsButtonUiState.ordinal();
        if (iOrdinal == 0) {
            this.binding.locationBtnIcon.setRotation(0.0f);
            this.uiState = LocationsButtonUiState.DOWN_ARROW;
        } else {
            if (iOrdinal != 1) {
                return;
            }
            this.binding.locationBtnIcon.setRotation(180.0f);
            this.uiState = LocationsButtonUiState.UP_ARROW;
        }
    }

    public void toggleViewState() {
        int iOrdinal = this.uiState.ordinal();
        if (iOrdinal == 0) {
            setUiState(LocationsButtonUiState.UP_ARROW);
        } else {
            if (iOrdinal != 1) {
                return;
            }
            setUiState(LocationsButtonUiState.DOWN_ARROW);
        }
    }

    public void hideArrowButton() {
        this.binding.locationBtnIcon.setVisibility(8);
    }

    public void showArrowButton() {
        this.binding.locationBtnIcon.setVisibility(0);
    }
}
