package com.cccis.cccone.views.settings;

import com.cccis.cccone.app.AppViewModel;
import com.cccis.cccone.app.security.Biometrics;
import com.cccis.cccone.services.clientFeature.IClientFeatureService;
import com.cccis.cccone.views.settings.items.BiometricAuthenticationSettingItem;
import com.cccis.cccone.views.settings.items.ChecklistSpanishSettingItem;
import com.cccis.cccone.views.settings.items.DiagnosticsMockDataSettingItem;
import com.cccis.cccone.views.settings.items.ErrorReportSettingItem;
import com.cccis.cccone.views.settings.items.FusionAICameraShutterSettingItem;
import com.cccis.cccone.views.settings.items.HttpInterceptorSettingItem;
import com.cccis.cccone.views.settings.items.JumpStartDebugDataSettingItem;
import com.cccis.cccone.views.settings.items.JumpStartMockDataSettingItem;
import com.cccis.cccone.views.settings.items.MockContractorPayStatementSettingItem;
import com.cccis.cccone.views.settings.items.PhotoSaveCopyToGallerySettingItem;
import com.cccis.cccone.views.settings.items.PhotoTimeStampSettingItem;
import com.cccis.cccone.views.settings.items.RepairMethodsSettingItem;
import com.cccis.cccone.views.settings.items.TimeCardMockDataSettingItem;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes6.dex */
public final class SettingsViewModel_Factory implements Factory<SettingsViewModel> {
    private final Provider<AppViewModel> appViewModelProvider;
    private final Provider<BiometricAuthenticationSettingItem> biometricAuthenticationSettingItemProvider;
    private final Provider<Biometrics> biometricsProvider;
    private final Provider<ChecklistSpanishSettingItem> checklistSpanishSettingItemProvider;
    private final Provider<IClientFeatureService> clientFeatureServiceProvider;
    private final Provider<MockContractorPayStatementSettingItem> contractorPayStatementSettingItemProvider;
    private final Provider<DiagnosticsMockDataSettingItem> diagnosticsMockDataSettingItemProvider;
    private final Provider<ErrorReportSettingItem> errorReportSettingItemProvider;
    private final Provider<FusionAICameraShutterSettingItem> fusionAICameraShutterSettingItemProvider;
    private final Provider<HttpInterceptorSettingItem> httpInterceptorSettingItemProvider;
    private final Provider<JumpStartDebugDataSettingItem> jumpstartDebugDataSettingItemProvider;
    private final Provider<JumpStartMockDataSettingItem> jumpstartMockDataSettingItemProvider;
    private final Provider<PhotoSaveCopyToGallerySettingItem> photoSaveCopyToGallerySettingItemProvider;
    private final Provider<PhotoTimeStampSettingItem> photoTimeStampSettingItemProvider;
    private final Provider<RepairMethodsSettingItem> repairMethodsSettingItemProvider;
    private final Provider<TimeCardMockDataSettingItem> timeCardMockDataSettingItemProvider;

    private SettingsViewModel_Factory(Provider<AppViewModel> provider, Provider<Biometrics> provider2, Provider<IClientFeatureService> provider3, Provider<PhotoTimeStampSettingItem> provider4, Provider<PhotoSaveCopyToGallerySettingItem> provider5, Provider<BiometricAuthenticationSettingItem> provider6, Provider<ChecklistSpanishSettingItem> provider7, Provider<DiagnosticsMockDataSettingItem> provider8, Provider<JumpStartMockDataSettingItem> provider9, Provider<JumpStartDebugDataSettingItem> provider10, Provider<RepairMethodsSettingItem> provider11, Provider<ErrorReportSettingItem> provider12, Provider<HttpInterceptorSettingItem> provider13, Provider<MockContractorPayStatementSettingItem> provider14, Provider<FusionAICameraShutterSettingItem> provider15, Provider<TimeCardMockDataSettingItem> provider16) {
        this.appViewModelProvider = provider;
        this.biometricsProvider = provider2;
        this.clientFeatureServiceProvider = provider3;
        this.photoTimeStampSettingItemProvider = provider4;
        this.photoSaveCopyToGallerySettingItemProvider = provider5;
        this.biometricAuthenticationSettingItemProvider = provider6;
        this.checklistSpanishSettingItemProvider = provider7;
        this.diagnosticsMockDataSettingItemProvider = provider8;
        this.jumpstartMockDataSettingItemProvider = provider9;
        this.jumpstartDebugDataSettingItemProvider = provider10;
        this.repairMethodsSettingItemProvider = provider11;
        this.errorReportSettingItemProvider = provider12;
        this.httpInterceptorSettingItemProvider = provider13;
        this.contractorPayStatementSettingItemProvider = provider14;
        this.fusionAICameraShutterSettingItemProvider = provider15;
        this.timeCardMockDataSettingItemProvider = provider16;
    }

    @Override // javax.inject.Provider, jakarta.inject.Provider
    public SettingsViewModel get() {
        return newInstance(this.appViewModelProvider.get(), this.biometricsProvider.get(), this.clientFeatureServiceProvider.get(), this.photoTimeStampSettingItemProvider.get(), this.photoSaveCopyToGallerySettingItemProvider.get(), this.biometricAuthenticationSettingItemProvider.get(), this.checklistSpanishSettingItemProvider.get(), this.diagnosticsMockDataSettingItemProvider.get(), this.jumpstartMockDataSettingItemProvider.get(), this.jumpstartDebugDataSettingItemProvider.get(), this.repairMethodsSettingItemProvider.get(), this.errorReportSettingItemProvider.get(), this.httpInterceptorSettingItemProvider.get(), this.contractorPayStatementSettingItemProvider.get(), this.fusionAICameraShutterSettingItemProvider.get(), this.timeCardMockDataSettingItemProvider.get());
    }

    public static SettingsViewModel_Factory create(Provider<AppViewModel> provider, Provider<Biometrics> provider2, Provider<IClientFeatureService> provider3, Provider<PhotoTimeStampSettingItem> provider4, Provider<PhotoSaveCopyToGallerySettingItem> provider5, Provider<BiometricAuthenticationSettingItem> provider6, Provider<ChecklistSpanishSettingItem> provider7, Provider<DiagnosticsMockDataSettingItem> provider8, Provider<JumpStartMockDataSettingItem> provider9, Provider<JumpStartDebugDataSettingItem> provider10, Provider<RepairMethodsSettingItem> provider11, Provider<ErrorReportSettingItem> provider12, Provider<HttpInterceptorSettingItem> provider13, Provider<MockContractorPayStatementSettingItem> provider14, Provider<FusionAICameraShutterSettingItem> provider15, Provider<TimeCardMockDataSettingItem> provider16) {
        return new SettingsViewModel_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7, provider8, provider9, provider10, provider11, provider12, provider13, provider14, provider15, provider16);
    }

    public static SettingsViewModel newInstance(AppViewModel appViewModel, Biometrics biometrics, IClientFeatureService iClientFeatureService, PhotoTimeStampSettingItem photoTimeStampSettingItem, PhotoSaveCopyToGallerySettingItem photoSaveCopyToGallerySettingItem, BiometricAuthenticationSettingItem biometricAuthenticationSettingItem, ChecklistSpanishSettingItem checklistSpanishSettingItem, DiagnosticsMockDataSettingItem diagnosticsMockDataSettingItem, JumpStartMockDataSettingItem jumpStartMockDataSettingItem, JumpStartDebugDataSettingItem jumpStartDebugDataSettingItem, RepairMethodsSettingItem repairMethodsSettingItem, ErrorReportSettingItem errorReportSettingItem, HttpInterceptorSettingItem httpInterceptorSettingItem, MockContractorPayStatementSettingItem mockContractorPayStatementSettingItem, FusionAICameraShutterSettingItem fusionAICameraShutterSettingItem, TimeCardMockDataSettingItem timeCardMockDataSettingItem) {
        return new SettingsViewModel(appViewModel, biometrics, iClientFeatureService, photoTimeStampSettingItem, photoSaveCopyToGallerySettingItem, biometricAuthenticationSettingItem, checklistSpanishSettingItem, diagnosticsMockDataSettingItem, jumpStartMockDataSettingItem, jumpStartDebugDataSettingItem, repairMethodsSettingItem, errorReportSettingItem, httpInterceptorSettingItem, mockContractorPayStatementSettingItem, fusionAICameraShutterSettingItem, timeCardMockDataSettingItem);
    }
}
