package com.cccis.framework.ui.views.logs;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import android.widget.BaseAdapter;
import android.widget.Button;
import android.widget.ListAdapter;
import android.widget.TextView;
import androidx.appcompat.app.ActionBar;
import androidx.databinding.ObservableArrayList;
import androidx.fragment.app.Fragment;
import androidx.webkit.internal.AssetHelper;
import com.cccis.framework.core.android.async.CoroutineActivity;
import com.cccis.framework.core.android.tools.AndroidUtil;
import com.cccis.framework.core.common.logs.ITraceLogItem;
import com.cccis.framework.core.common.logs.ITraceWatcher;
import com.cccis.framework.ui.R;
import com.cccis.framework.ui.android.BaseActivity;
import com.cccis.framework.ui.android.ListDataSource;
import com.cccis.framework.ui.databinding.ActivityLogsBinding;
import com.google.firebase.messaging.Constants;
import java.util.Comparator;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: compiled from: LogsActivity.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\b&\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0012\u0010#\u001a\u00020$2\b\u0010%\u001a\u0004\u0018\u00010&H\u0014J\u0010\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020\u001cH\u0016J\u0010\u0010*\u001a\u00020$2\u0006\u0010)\u001a\u00020\u001cH\u0002J\u0010\u0010+\u001a\u00020(2\u0006\u0010,\u001a\u00020-H\u0016J\u0012\u0010.\u001a\u00020(2\b\u0010,\u001a\u0004\u0018\u00010-H\u0016J\b\u0010/\u001a\u00020$H\u0014J\"\u00100\u001a\u00020$2\u0006\u00101\u001a\u00020\u00062\u0006\u00102\u001a\u00020\u00062\b\u00103\u001a\u0004\u0018\u000104H\u0014J\b\u00105\u001a\u00020$H\u0002J\u0010\u00106\u001a\u00020\u001e2\u0006\u0010\t\u001a\u00020\nH&J\u0010\u00107\u001a\u00020$2\u0006\u00108\u001a\u000209H\u0016J\b\u0010:\u001a\u00020$H\u0016R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082.¢\u0006\u0002\n\u0000R\u001e\u0010\t\u001a\u00020\n8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u000e\u0010\u000f\u001a\u00020\u0010X\u0082.¢\u0006\u0002\n\u0000R\u0014\u0010\u0011\u001a\u00020\u00128BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0015\u001a\u00020\u00168BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0019\u001a\u00020\u00168BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u0018R\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u001cX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u001d\u001a\u00020\u001eX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"¨\u0006;"}, d2 = {"Lcom/cccis/framework/ui/views/logs/LogsActivity;", "Lcom/cccis/framework/ui/android/BaseActivity;", "Lcom/cccis/framework/core/android/async/CoroutineActivity;", "<init>", "()V", "SAVE_LOG_FILE_REQUEST_CODE", "", "binding", "Lcom/cccis/framework/ui/databinding/ActivityLogsBinding;", "traceWatcher", "Lcom/cccis/framework/core/common/logs/ITraceWatcher;", "getTraceWatcher", "()Lcom/cccis/framework/core/common/logs/ITraceWatcher;", "setTraceWatcher", "(Lcom/cccis/framework/core/common/logs/ITraceWatcher;)V", "tracerFragment", "Lcom/cccis/framework/ui/views/logs/TraceLogFragment;", "statusTextView", "Landroid/widget/TextView;", "getStatusTextView", "()Landroid/widget/TextView;", "clearButton", "Landroid/widget/Button;", "getClearButton", "()Landroid/widget/Button;", "saveButton", "getSaveButton", "selectedCategoryMenuItem", "Landroid/view/MenuItem;", "viewModel", "Lcom/cccis/framework/ui/views/logs/ITraceLogViewModel;", "getViewModel", "()Lcom/cccis/framework/ui/views/logs/ITraceLogViewModel;", "setViewModel", "(Lcom/cccis/framework/ui/views/logs/ITraceLogViewModel;)V", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onOptionsItemSelected", "", "item", "onCategorySelected", "onCreateOptionsMenu", "menu", "Landroid/view/Menu;", "onPrepareOptionsMenu", "onStart", "onActivityResult", "requestCode", "resultCode", Constants.ScionAnalytics.MessageType.DATA_MESSAGE, "Landroid/content/Intent;", "onSavePressed", "createViewModel", "onAttachFragment", "fragment", "Landroidx/fragment/app/Fragment;", "onBackPressed", "FrameworkUI"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class LogsActivity extends BaseActivity implements CoroutineActivity {
    private final int SAVE_LOG_FILE_REQUEST_CODE = 2;
    private ActivityLogsBinding binding;
    private MenuItem selectedCategoryMenuItem;

    @Inject
    public ITraceWatcher traceWatcher;
    private TraceLogFragment tracerFragment;
    public ITraceLogViewModel viewModel;

    public abstract ITraceLogViewModel createViewModel(ITraceWatcher traceWatcher);

    public final ITraceWatcher getTraceWatcher() {
        ITraceWatcher iTraceWatcher = this.traceWatcher;
        if (iTraceWatcher != null) {
            return iTraceWatcher;
        }
        Intrinsics.throwUninitializedPropertyAccessException("traceWatcher");
        return null;
    }

    public final void setTraceWatcher(ITraceWatcher iTraceWatcher) {
        Intrinsics.checkNotNullParameter(iTraceWatcher, "<set-?>");
        this.traceWatcher = iTraceWatcher;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final TextView getStatusTextView() {
        ActivityLogsBinding activityLogsBinding = this.binding;
        if (activityLogsBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityLogsBinding = null;
        }
        TextView statusTextView = activityLogsBinding.statusTextView;
        Intrinsics.checkNotNullExpressionValue(statusTextView, "statusTextView");
        return statusTextView;
    }

    private final Button getClearButton() {
        ActivityLogsBinding activityLogsBinding = this.binding;
        if (activityLogsBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityLogsBinding = null;
        }
        Button clearButton = activityLogsBinding.clearButton;
        Intrinsics.checkNotNullExpressionValue(clearButton, "clearButton");
        return clearButton;
    }

    private final Button getSaveButton() {
        ActivityLogsBinding activityLogsBinding = this.binding;
        if (activityLogsBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityLogsBinding = null;
        }
        Button saveButton = activityLogsBinding.saveButton;
        Intrinsics.checkNotNullExpressionValue(saveButton, "saveButton");
        return saveButton;
    }

    public final ITraceLogViewModel getViewModel() {
        ITraceLogViewModel iTraceLogViewModel = this.viewModel;
        if (iTraceLogViewModel != null) {
            return iTraceLogViewModel;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        return null;
    }

    public final void setViewModel(ITraceLogViewModel iTraceLogViewModel) {
        Intrinsics.checkNotNullParameter(iTraceLogViewModel, "<set-?>");
        this.viewModel = iTraceLogViewModel;
    }

    @Override // com.cccis.framework.ui.android.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ActivityLogsBinding activityLogsBindingInflate = ActivityLogsBinding.inflate(LayoutInflater.from(this));
        Intrinsics.checkNotNullExpressionValue(activityLogsBindingInflate, "inflate(...)");
        this.binding = activityLogsBindingInflate;
        if (activityLogsBindingInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityLogsBindingInflate = null;
        }
        setContentView(activityLogsBindingInflate.getRoot());
        setSupportActionBar(getToolbar());
        ActionBar supportActionBar = getSupportActionBar();
        if (supportActionBar != null) {
            supportActionBar.setDisplayHomeAsUpEnabled(true);
        }
        ActionBar supportActionBar2 = getSupportActionBar();
        if (supportActionBar2 != null) {
            supportActionBar2.setTitle("Trace Logs");
        }
        AndroidUtil.setSystemBarTheme(this, false);
        getClearButton().setOnClickListener(new View.OnClickListener() { // from class: com.cccis.framework.ui.views.logs.LogsActivity$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LogsActivity.onCreate$lambda$0(this.f$0, view);
            }
        });
        getSaveButton().setOnClickListener(new View.OnClickListener() { // from class: com.cccis.framework.ui.views.logs.LogsActivity$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.onSavePressed();
            }
        });
    }

    static final void onCreate$lambda$0(LogsActivity logsActivity, View view) {
        TraceLogFragment traceLogFragment = logsActivity.tracerFragment;
        if (traceLogFragment == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tracerFragment");
            traceLogFragment = null;
        }
        ListAdapter adapter = traceLogFragment.getListView().getAdapter();
        Intrinsics.checkNotNull(adapter, "null cannot be cast to non-null type com.cccis.framework.ui.android.ListDataSource<*>");
        ((ListDataSource) adapter).updateItems(CollectionsKt.emptyList());
        logsActivity.getTraceWatcher().clearAll();
        logsActivity.getViewModel().clearAll();
        logsActivity.getStatusTextView().setVisibility(8);
    }

    @Override // com.cccis.framework.ui.android.BaseActivity, android.app.Activity
    public boolean onOptionsItemSelected(MenuItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        TraceLogFragment traceLogFragment = null;
        if (item.getItemId() == R.id.sortAscending) {
            ObservableArrayList<ITraceLogItem> visibleItems = getViewModel().getVisibleItems();
            if (visibleItems.size() > 1) {
                CollectionsKt.sortWith(visibleItems, new Comparator() { // from class: com.cccis.framework.ui.views.logs.LogsActivity$onOptionsItemSelected$$inlined$sortBy$1
                    @Override // java.util.Comparator
                    public final int compare(T t, T t2) {
                        return ComparisonsKt.compareValues(((ITraceLogItem) t).getCreatedDateTime(), ((ITraceLogItem) t2).getCreatedDateTime());
                    }
                });
            }
            TraceLogFragment traceLogFragment2 = this.tracerFragment;
            if (traceLogFragment2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tracerFragment");
            } else {
                traceLogFragment = traceLogFragment2;
            }
            ListAdapter adapter = traceLogFragment.getListView().getAdapter();
            Intrinsics.checkNotNull(adapter, "null cannot be cast to non-null type android.widget.BaseAdapter");
            ((BaseAdapter) adapter).notifyDataSetChanged();
            return true;
        }
        if (item.getItemId() == R.id.sortDescending) {
            ObservableArrayList<ITraceLogItem> visibleItems2 = getViewModel().getVisibleItems();
            if (visibleItems2.size() > 1) {
                CollectionsKt.sortWith(visibleItems2, new Comparator() { // from class: com.cccis.framework.ui.views.logs.LogsActivity$onOptionsItemSelected$$inlined$sortByDescending$1
                    @Override // java.util.Comparator
                    public final int compare(T t, T t2) {
                        return ComparisonsKt.compareValues(((ITraceLogItem) t2).getCreatedDateTime(), ((ITraceLogItem) t).getCreatedDateTime());
                    }
                });
            }
            TraceLogFragment traceLogFragment3 = this.tracerFragment;
            if (traceLogFragment3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tracerFragment");
            } else {
                traceLogFragment = traceLogFragment3;
            }
            ListAdapter adapter2 = traceLogFragment.getListView().getAdapter();
            Intrinsics.checkNotNull(adapter2, "null cannot be cast to non-null type android.widget.BaseAdapter");
            ((BaseAdapter) adapter2).notifyDataSetChanged();
            return true;
        }
        if (!CollectionsKt.contains(getViewModel().getCategories(), item.getTitle())) {
            return false;
        }
        onCategorySelected(item);
        return true;
    }

    private final void onCategorySelected(MenuItem item) {
        item.setChecked(!item.isChecked());
        TraceLogFragment traceLogFragment = null;
        if (item.isChecked()) {
            this.selectedCategoryMenuItem = item;
            getViewModel().getSelectedCategories().add(String.valueOf(item.getTitle()));
        } else {
            this.selectedCategoryMenuItem = null;
            getViewModel().getSelectedCategories().remove(String.valueOf(item.getTitle()));
        }
        getViewModel().filterItems();
        TraceLogFragment traceLogFragment2 = this.tracerFragment;
        if (traceLogFragment2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tracerFragment");
        } else {
            traceLogFragment = traceLogFragment2;
        }
        ListAdapter adapter = traceLogFragment.getListView().getAdapter();
        Intrinsics.checkNotNull(adapter, "null cannot be cast to non-null type android.widget.BaseAdapter");
        ((BaseAdapter) adapter).notifyDataSetChanged();
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        Intrinsics.checkNotNullParameter(menu, "menu");
        getMenuInflater().inflate(R.menu.menu_log_viewer, menu);
        MenuItem menuItemFindItem = menu.findItem(R.id.filteringMenu);
        if (menuItemFindItem != null) {
            for (String str : getViewModel().getCategories()) {
                SubMenu subMenu = menuItemFindItem.getSubMenu();
                Intrinsics.checkNotNull(subMenu);
                MenuItem menuItemAdd = subMenu.add(str);
                menuItemAdd.setCheckable(true);
                menuItemAdd.setChecked(false);
            }
        }
        return true;
    }

    @Override // android.app.Activity
    public boolean onPrepareOptionsMenu(Menu menu) {
        MenuItem menuItemFindItem;
        MenuItem menuItemFindItem2;
        if (menu != null && (menuItemFindItem2 = menu.findItem(R.id.sortDescending)) != null) {
            menuItemFindItem2.setShowAsAction(0);
        }
        if (menu != null && (menuItemFindItem = menu.findItem(R.id.sortAscending)) != null) {
            menuItemFindItem.setShowAsAction(0);
        }
        return super.onPrepareOptionsMenu(menu);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onStart() {
        super.onStart();
        ActivityLogsBinding activityLogsBinding = this.binding;
        ActivityLogsBinding activityLogsBinding2 = null;
        if (activityLogsBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityLogsBinding = null;
        }
        activityLogsBinding.setModel(getViewModel());
        ActivityLogsBinding activityLogsBinding3 = this.binding;
        if (activityLogsBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityLogsBinding2 = activityLogsBinding3;
        }
        activityLogsBinding2.setLifecycleOwner(this);
    }

    @Override // com.cccis.framework.ui.android.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        Uri data2;
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode != this.SAVE_LOG_FILE_REQUEST_CODE || resultCode != -1) {
            getStatusTextView().setVisibility(8);
        } else {
            if (data == null || (data2 = data.getData()) == null) {
                return;
            }
            BuildersKt__Builders_commonKt.launch$default(this, Dispatchers.getMain(), null, new LogsActivity$onActivityResult$1$1(this, data2, null), 2, null);
        }
    }

    /* JADX INFO: renamed from: com.cccis.framework.ui.views.logs.LogsActivity$onSavePressed$1, reason: invalid class name */
    /* JADX INFO: compiled from: LogsActivity.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.framework.ui.views.logs.LogsActivity$onSavePressed$1", f = "LogsActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return LogsActivity.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                try {
                    LogsActivity.this.getStatusTextView().setVisibility(0);
                    LogsActivity.this.getStatusTextView().setText(LogsActivity.this.getString(R.string.save_log_file));
                    Intent type = new Intent("android.intent.action.CREATE_DOCUMENT").addCategory("android.intent.category.OPENABLE").setType(AssetHelper.DEFAULT_MIME_TYPE);
                    Intrinsics.checkNotNullExpressionValue(type, "setType(...)");
                    type.putExtra("android.intent.extra.TITLE", LogsActivity.this.getViewModel().createLogFileName());
                    LogsActivity logsActivity = LogsActivity.this;
                    logsActivity.startActivityForResult(type, logsActivity.SAVE_LOG_FILE_REQUEST_CODE);
                } catch (Exception e) {
                    LogsActivity.this.getStatusTextView().setVisibility(8);
                    LogsActivity.this.getAppDialog().displayError(e, "Failed to save log file");
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onSavePressed() {
        BuildersKt__Builders_commonKt.launch$default(this, Dispatchers.getMain(), null, new AnonymousClass1(null), 2, null);
    }

    @Override // androidx.fragment.app.FragmentActivity
    public void onAttachFragment(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        super.onAttachFragment(fragment);
        if (fragment instanceof TraceLogFragment) {
            this.tracerFragment = (TraceLogFragment) fragment;
            setViewModel(createViewModel(getTraceWatcher()));
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        super.onBackPressed();
        overridePendingTransition(R.anim.slide_in_left, R.anim.slide_out_right);
    }
}
