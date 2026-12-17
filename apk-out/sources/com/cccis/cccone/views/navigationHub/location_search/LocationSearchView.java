package com.cccis.cccone.views.navigationHub.location_search;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.cccis.cccone.databinding.LocationSearchViewBinding;

/* JADX INFO: loaded from: classes6.dex */
public final class LocationSearchView extends LinearLayout {
    private LocationSearchViewBinding binding;

    public LocationSearchView(Context context) {
        super(context);
        init(context);
    }

    public LocationSearchView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        init(context);
    }

    public LocationSearchView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        init(context);
    }

    public void init(Context context) {
        this.binding = LocationSearchViewBinding.inflate(LayoutInflater.from(context), this, true);
        showResults();
    }

    public void showSearchBox() {
        this.binding.locationSearchBox.setVisibility(0);
    }

    public void hideSearchBox() {
        this.binding.locationSearchBox.setVisibility(8);
    }

    public void showResults() {
        this.binding.locationSearchNoResults.setVisibility(8);
        this.binding.locationSearchItemsList.setVisibility(0);
    }

    public void showNoResults() {
        this.binding.locationSearchNoResults.setVisibility(0);
        this.binding.locationSearchItemsList.setVisibility(8);
    }

    public RecyclerView getLocationsList() {
        return this.binding.locationSearchItemsList;
    }

    public LocationSearchBox getSearchBox() {
        return this.binding.locationSearchBox;
    }

    public LinearLayout getNoResultsView() {
        return this.binding.locationSearchNoResults;
    }
}
