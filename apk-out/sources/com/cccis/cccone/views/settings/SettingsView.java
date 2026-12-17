package com.cccis.cccone.views.settings;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ListAdapter;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.cccis.cccone.databinding.SettingsViewBinding;
import com.cccis.framework.ui.android.ListDataSource;
import com.cccis.framework.ui.views.settings.SettingItem;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public final class SettingsView extends ConstraintLayout {
    private SettingsViewBinding binding;
    private List<SettingItem> datasource;

    public SettingsView(Context context) {
        super(context);
        init(null);
    }

    public SettingsView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        init(attributeSet);
    }

    public void setDatasource(List<SettingItem> list) {
        this.datasource = list;
        bindData();
    }

    private void bindData() {
        this.binding.list.setAdapter((ListAdapter) new ListDataSource<SettingItem>(this.datasource) { // from class: com.cccis.cccone.views.settings.SettingsView.1
            @Override // com.cccis.framework.ui.android.ListDataSource, android.widget.Adapter
            public View getView(int i, View view, ViewGroup viewGroup) {
                return (view != null || SettingsView.this.datasource == null) ? view : ((SettingItem) SettingsView.this.datasource.get(i)).getView();
            }
        });
        this.binding.list.setOnItemClickListener(new AdapterView.OnItemClickListener() { // from class: com.cccis.cccone.views.settings.SettingsView$$ExternalSyntheticLambda0
            @Override // android.widget.AdapterView.OnItemClickListener
            public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
                this.f$0.lambda$bindData$0(adapterView, view, i, j);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$bindData$0(AdapterView adapterView, View view, int i, long j) {
        ((SettingItem) ((ListDataSource) this.binding.list.getAdapter()).getItem(i)).select();
    }

    private void init(AttributeSet attributeSet) {
        this.binding = SettingsViewBinding.inflate(LayoutInflater.from(getContext()), this, true);
    }
}
