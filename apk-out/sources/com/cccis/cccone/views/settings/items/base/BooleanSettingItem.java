package com.cccis.cccone.views.settings.items.base;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.TextView;
import androidx.appcompat.widget.SwitchCompat;
import com.cccis.framework.core.android.configuration.ApplicationSettingsService;
import com.cccis.framework.ui.databinding.SettingsListViewSwitchItemBinding;
import com.cccis.framework.ui.views.settings.SettingItem;

/* JADX INFO: loaded from: classes6.dex */
public abstract class BooleanSettingItem extends SettingItem {
    protected final ApplicationSettingsService applicationSettingsService;
    protected SettingsListViewSwitchItemBinding binding;
    protected View view;

    protected abstract String getSettingKey();

    protected SwitchCompat getSwitchView() {
        return this.binding.switch1;
    }

    protected TextView getSettingTitleTextView() {
        return this.binding.settingTitle;
    }

    protected TextView getSettingHintTextView() {
        return this.binding.settingHint;
    }

    public BooleanSettingItem(Context context, ApplicationSettingsService applicationSettingsService, String str, String str2) {
        super(str, str2, context);
        this.applicationSettingsService = applicationSettingsService;
    }

    @Override // com.cccis.framework.ui.views.settings.SettingItem
    public View createView(ViewGroup viewGroup) {
        SettingsListViewSwitchItemBinding settingsListViewSwitchItemBindingInflate = SettingsListViewSwitchItemBinding.inflate(LayoutInflater.from(this.context), viewGroup, false);
        this.binding = settingsListViewSwitchItemBindingInflate;
        this.view = settingsListViewSwitchItemBindingInflate.getRoot();
        init();
        return this.view;
    }

    protected void init() {
        SettingsListViewSwitchItemBinding settingsListViewSwitchItemBinding = this.binding;
        if (settingsListViewSwitchItemBinding == null) {
            return;
        }
        settingsListViewSwitchItemBinding.switch1.setText("");
        this.binding.settingTitle.setText(this.title);
        this.binding.settingHint.setText(this.hint);
        this.binding.switch1.setOnCheckedChangeListener(null);
        bindData();
        this.binding.switch1.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.cccis.cccone.views.settings.items.base.BooleanSettingItem$$ExternalSyntheticLambda0
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                this.f$0.onCheckedChanged(compoundButton, z);
            }
        });
    }

    public boolean isChecked() {
        return Boolean.TRUE.equals(this.applicationSettingsService.getSetting(getSettingKey()));
    }

    @Override // com.cccis.framework.ui.views.settings.SettingItem
    public View getView() {
        View view = this.view;
        return view == null ? createView(null) : view;
    }

    protected void onCheckedChanged(CompoundButton compoundButton, boolean z) {
        this.applicationSettingsService.setSetting(getSettingKey(), Boolean.valueOf(z));
    }

    protected void bindData() {
        if (this.binding == null) {
            return;
        }
        Boolean bool = (Boolean) this.applicationSettingsService.getSetting(getSettingKey());
        this.binding.switch1.setChecked(bool != null && bool.booleanValue());
    }
}
