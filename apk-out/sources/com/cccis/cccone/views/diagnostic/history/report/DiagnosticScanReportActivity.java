package com.cccis.cccone.views.diagnostic.history.report;

import android.os.Bundle;
import android.view.View;
import androidx.appcompat.widget.Toolbar;
import androidx.fragment.app.Fragment;
import androidx.viewpager2.widget.ViewPager2;
import com.cccis.cccone.R;
import com.cccis.cccone.app.BaseRFActivity;
import com.cccis.cccone.app.ui.edgeToEdge.EdgeToEdgeUtil;
import com.cccis.cccone.diagnostics.service.DiagnosticServiceError;
import com.cccis.cccone.domainObjects.rfcloud.diagnostics.DiagnosticsScanReport;
import com.cccis.cccone.views.diagnostic.history.DiagnosticsCache;
import com.cccis.framework.core.android.tools.ResourceResolver;
import com.cccis.framework.core.common.api.Tracer;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.TabLayoutMediator;
import java.util.concurrent.CancellationException;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: DiagnosticScanReportActivity.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0007\u0018\u0000 ,2\u00020\u00012\u00020\u0002:\u0001,B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0012\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aH\u0014J\u000e\u0010\u001b\u001a\u00020\u0018H\u0082@¢\u0006\u0002\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\u00182\u0006\u0010\u001e\u001a\u00020\u001aH\u0014J\u0018\u0010\u001f\u001a\u0004\u0018\u00010\u00162\u0006\u0010 \u001a\u00020!H\u0082@¢\u0006\u0002\u0010\"J\b\u0010#\u001a\u00020\u0018H\u0002J\b\u0010$\u001a\u00020\u0006H\u0016J\u000e\u0010%\u001a\u00020\u0016H\u0096@¢\u0006\u0002\u0010\u001cJ\u001a\u0010&\u001a\u00020\u00182\b\u0010'\u001a\u0004\u0018\u00010(2\u0006\u0010)\u001a\u00020*H\u0016J\b\u0010+\u001a\u00020\u0018H\u0016R\u001e\u0010\u0005\u001a\u00020\u00068\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001e\u0010\u000b\u001a\u00020\f8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006-"}, d2 = {"Lcom/cccis/cccone/views/diagnostic/history/report/DiagnosticScanReportActivity;", "Lcom/cccis/cccone/app/BaseRFActivity;", "Lcom/cccis/cccone/views/diagnostic/history/report/DiagnosticsScanReportListener;", "<init>", "()V", "resources", "Lcom/cccis/framework/core/android/tools/ResourceResolver;", "getResources", "()Lcom/cccis/framework/core/android/tools/ResourceResolver;", "setResources", "(Lcom/cccis/framework/core/android/tools/ResourceResolver;)V", "diagnosticsCache", "Lcom/cccis/cccone/views/diagnostic/history/DiagnosticsCache;", "getDiagnosticsCache", "()Lcom/cccis/cccone/views/diagnostic/history/DiagnosticsCache;", "setDiagnosticsCache", "(Lcom/cccis/cccone/views/diagnostic/history/DiagnosticsCache;)V", "tabStateAdapter", "Lcom/cccis/cccone/views/diagnostic/history/report/TabStateAdapter;", "viewPager", "Landroidx/viewpager2/widget/ViewPager2;", "diagnosticsReport", "Lcom/cccis/cccone/domainObjects/rfcloud/diagnostics/DiagnosticsScanReport;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "initializeUI", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onSaveInstanceState", "outState", "loadCachedReport", DiagnosticScanReportActivity.reportIdKey, "", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "initTabs", "provideResourceResolver", "getDiagnosticsReport", "navToCodesTab", "moduleName", "", "canNav", "", "finishAfterTransition", "Companion", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class DiagnosticScanReportActivity extends BaseRFActivity implements DiagnosticsScanReportListener {
    public static final String reportIdKey = "reportId";

    @Inject
    public DiagnosticsCache diagnosticsCache;
    private DiagnosticsScanReport diagnosticsReport;

    @Inject
    public ResourceResolver resources;
    private TabStateAdapter tabStateAdapter;
    private ViewPager2 viewPager;
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.cccis.cccone.views.diagnostic.history.report.DiagnosticScanReportActivity$getDiagnosticsReport$1, reason: invalid class name */
    /* JADX INFO: compiled from: DiagnosticScanReportActivity.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.diagnostic.history.report.DiagnosticScanReportActivity", f = "DiagnosticScanReportActivity.kt", i = {0}, l = {115}, m = "getDiagnosticsReport", n = {DiagnosticScanReportActivity.reportIdKey}, nl = {117}, s = {"I$0"}, v = 2)
    static final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        Object L$0;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return DiagnosticScanReportActivity.this.getDiagnosticsReport(this);
        }
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.diagnostic.history.report.DiagnosticScanReportActivity$initializeUI$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: DiagnosticScanReportActivity.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.diagnostic.history.report.DiagnosticScanReportActivity", f = "DiagnosticScanReportActivity.kt", i = {}, l = {61}, m = "initializeUI", n = {}, nl = {62}, s = {}, v = 2)
    static final class C10591 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C10591(Continuation<? super C10591> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return DiagnosticScanReportActivity.this.initializeUI(this);
        }
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.diagnostic.history.report.DiagnosticScanReportActivity$loadCachedReport$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: DiagnosticScanReportActivity.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.diagnostic.history.report.DiagnosticScanReportActivity", f = "DiagnosticScanReportActivity.kt", i = {0}, l = {75}, m = "loadCachedReport", n = {DiagnosticScanReportActivity.reportIdKey}, nl = {76}, s = {"I$0"}, v = 2)
    static final class C10601 extends ContinuationImpl {
        int I$0;
        int label;
        /* synthetic */ Object result;

        C10601(Continuation<? super C10601> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return DiagnosticScanReportActivity.this.loadCachedReport(0, this);
        }
    }

    @Override // android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public final ResourceResolver getResources() {
        ResourceResolver resourceResolver = this.resources;
        if (resourceResolver != null) {
            return resourceResolver;
        }
        Intrinsics.throwUninitializedPropertyAccessException("resources");
        return null;
    }

    public final void setResources(ResourceResolver resourceResolver) {
        Intrinsics.checkNotNullParameter(resourceResolver, "<set-?>");
        this.resources = resourceResolver;
    }

    public final DiagnosticsCache getDiagnosticsCache() {
        DiagnosticsCache diagnosticsCache = this.diagnosticsCache;
        if (diagnosticsCache != null) {
            return diagnosticsCache;
        }
        Intrinsics.throwUninitializedPropertyAccessException("diagnosticsCache");
        return null;
    }

    public final void setDiagnosticsCache(DiagnosticsCache diagnosticsCache) {
        Intrinsics.checkNotNullParameter(diagnosticsCache, "<set-?>");
        this.diagnosticsCache = diagnosticsCache;
    }

    @Override // com.cccis.cccone.app.BaseRFActivity, com.cccis.framework.ui.android.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_diagnostic_scan_report);
        overridePendingTransition(com.cccis.framework.ui.R.anim.slide_in_bottom, com.cccis.framework.ui.R.anim.hold);
        BuildersKt__Builders_commonKt.launch$default(this, null, null, new C10611(null), 3, null);
        EdgeToEdgeUtil.INSTANCE.configureSystemBarsColor(this, R.color.primaryBlue, true);
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.diagnostic.history.report.DiagnosticScanReportActivity$onCreate$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: DiagnosticScanReportActivity.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.diagnostic.history.report.DiagnosticScanReportActivity$onCreate$1", f = "DiagnosticScanReportActivity.kt", i = {}, l = {54}, m = "invokeSuspend", n = {}, nl = {55}, s = {}, v = 2)
    static final class C10611 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        C10611(Continuation<? super C10611> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return DiagnosticScanReportActivity.this.new C10611(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C10611) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (DiagnosticScanReportActivity.this.initializeUI(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object initializeUI(Continuation<? super Unit> continuation) {
        C10591 c10591;
        if (continuation instanceof C10591) {
            c10591 = (C10591) continuation;
            if ((c10591.label & Integer.MIN_VALUE) != 0) {
                c10591.label -= Integer.MIN_VALUE;
            } else {
                c10591 = new C10591(continuation);
            }
        } else {
            c10591 = new C10591(continuation);
        }
        Object diagnosticsReport = c10591.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c10591.label;
        if (i == 0) {
            ResultKt.throwOnFailure(diagnosticsReport);
            c10591.label = 1;
            diagnosticsReport = getDiagnosticsReport(c10591);
            if (diagnosticsReport == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(diagnosticsReport);
        }
        DiagnosticsScanReport diagnosticsScanReport = (DiagnosticsScanReport) diagnosticsReport;
        Toolbar toolbar = getToolbar();
        if (toolbar != null) {
            toolbar.setTitle(diagnosticsScanReport.getScanTitle());
        }
        initTabs();
        return Unit.INSTANCE;
    }

    @Override // com.cccis.framework.ui.android.BaseActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onSaveInstanceState(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        super.onSaveInstanceState(outState);
        outState.putInt(reportIdKey, getIntent().getIntExtra(reportIdKey, 0));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    public final Object loadCachedReport(int i, Continuation<? super DiagnosticsScanReport> continuation) {
        C10601 c10601;
        if (continuation instanceof C10601) {
            c10601 = (C10601) continuation;
            if ((c10601.label & Integer.MIN_VALUE) != 0) {
                c10601.label -= Integer.MIN_VALUE;
            } else {
                c10601 = new C10601(continuation);
            }
        } else {
            c10601 = new C10601(continuation);
        }
        Object objLoadReport = c10601.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c10601.label;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(objLoadReport);
                DiagnosticsCache diagnosticsCache = getDiagnosticsCache();
                c10601.I$0 = i;
                c10601.label = 1;
                objLoadReport = diagnosticsCache.loadReport(i, c10601);
                if (objLoadReport == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                i = c10601.I$0;
                ResultKt.throwOnFailure(objLoadReport);
            }
            DiagnosticsScanReport diagnosticsScanReport = (DiagnosticsScanReport) objLoadReport;
            if (diagnosticsScanReport == null) {
                getAppDialog().displayError(new DiagnosticServiceError("Report not found in cache by id: " + i, null, 2, null), "Failed to load Diagnostics Report");
            }
            return diagnosticsScanReport;
        } catch (CancellationException unused) {
            Tracer.traceWarning("Loading diagnostics report " + i + " was cancelled.", new Object[0]);
            return null;
        } catch (Exception e) {
            getAppDialog().displayError(e, "Failed to load Diagnostics Report");
            return null;
        }
    }

    private final void initTabs() {
        this.tabStateAdapter = new TabStateAdapter(this);
        View viewFindViewById = findViewById(R.id.pager);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        ViewPager2 viewPager2 = (ViewPager2) viewFindViewById;
        this.viewPager = viewPager2;
        TabStateAdapter tabStateAdapter = null;
        if (viewPager2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewPager");
            viewPager2 = null;
        }
        viewPager2.setUserInputEnabled(false);
        viewPager2.setOffscreenPageLimit(2);
        TabStateAdapter tabStateAdapter2 = this.tabStateAdapter;
        if (tabStateAdapter2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tabStateAdapter");
        } else {
            tabStateAdapter = tabStateAdapter2;
        }
        viewPager2.setAdapter(tabStateAdapter);
        new TabLayoutMediator((TabLayout) findViewById(R.id.tabLayout), viewPager2, new TabLayoutMediator.TabConfigurationStrategy() { // from class: com.cccis.cccone.views.diagnostic.history.report.DiagnosticScanReportActivity$$ExternalSyntheticLambda0
            @Override // com.google.android.material.tabs.TabLayoutMediator.TabConfigurationStrategy
            public final void onConfigureTab(TabLayout.Tab tab, int i) {
                DiagnosticScanReportActivity.initTabs$lambda$0$0(this.f$0, tab, i);
            }
        }).attach();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initTabs$lambda$0$0(DiagnosticScanReportActivity diagnosticScanReportActivity, TabLayout.Tab tab, int i) {
        Intrinsics.checkNotNullParameter(tab, "tab");
        if (i == 0) {
            tab.setText(diagnosticScanReportActivity.getString(R.string.summary_all_cap));
        } else if (i == 1) {
            tab.setText(diagnosticScanReportActivity.getString(R.string.modules_all_cap));
        } else {
            if (i != 2) {
                return;
            }
            tab.setText(diagnosticScanReportActivity.getString(R.string.codes_all_cap));
        }
    }

    @Override // com.cccis.cccone.views.diagnostic.history.report.DiagnosticsScanReportListener
    public ResourceResolver provideResourceResolver() {
        return getResources();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.cccis.cccone.views.diagnostic.history.report.DiagnosticsScanReportListener
    public Object getDiagnosticsReport(Continuation<? super DiagnosticsScanReport> continuation) {
        AnonymousClass1 anonymousClass1;
        DiagnosticScanReportActivity diagnosticScanReportActivity;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label -= Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object objLoadCachedReport = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass1.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objLoadCachedReport);
            if (this.diagnosticsReport == null) {
                int intExtra = getIntent().getIntExtra(reportIdKey, 0);
                anonymousClass1.L$0 = this;
                anonymousClass1.I$0 = intExtra;
                anonymousClass1.label = 1;
                objLoadCachedReport = loadCachedReport(intExtra, anonymousClass1);
                if (objLoadCachedReport == coroutine_suspended) {
                    return coroutine_suspended;
                }
                diagnosticScanReportActivity = this;
            }
            DiagnosticsScanReport diagnosticsScanReport = this.diagnosticsReport;
            Intrinsics.checkNotNull(diagnosticsScanReport);
            return diagnosticsScanReport;
        }
        if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        int i2 = anonymousClass1.I$0;
        diagnosticScanReportActivity = (DiagnosticScanReportActivity) anonymousClass1.L$0;
        ResultKt.throwOnFailure(objLoadCachedReport);
        diagnosticScanReportActivity.diagnosticsReport = (DiagnosticsScanReport) objLoadCachedReport;
        DiagnosticsScanReport diagnosticsScanReport2 = this.diagnosticsReport;
        Intrinsics.checkNotNull(diagnosticsScanReport2);
        return diagnosticsScanReport2;
    }

    @Override // com.cccis.cccone.views.diagnostic.history.report.DiagnosticsScanReportListener
    public void navToCodesTab(String moduleName, boolean canNav) {
        if (canNav) {
            ViewPager2 viewPager2 = this.viewPager;
            if (viewPager2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewPager");
                viewPager2 = null;
            }
            viewPager2.setCurrentItem(2, true);
            TabStateAdapter tabStateAdapter = this.tabStateAdapter;
            if (tabStateAdapter == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tabStateAdapter");
                tabStateAdapter = null;
            }
            Fragment fragment = tabStateAdapter.getFragmentArray().get(2);
            if (moduleName == null || moduleName.length() <= 0) {
                return;
            }
            CodesFragment codesFragment = fragment instanceof CodesFragment ? (CodesFragment) fragment : null;
            if (codesFragment != null) {
                codesFragment.scrollToSelectedModule(moduleName);
            }
        }
    }

    @Override // android.app.Activity
    public void finishAfterTransition() {
        super.finishAfterTransition();
        overridePendingTransition(com.cccis.framework.ui.R.anim.hold, com.cccis.framework.ui.R.anim.slide_out_bottom);
    }
}
