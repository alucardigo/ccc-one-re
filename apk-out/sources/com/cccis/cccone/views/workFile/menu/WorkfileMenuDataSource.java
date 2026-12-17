package com.cccis.cccone.views.workFile.menu;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import com.cccis.cccone.views.workFile.IWorkfileMenuController;
import com.cccis.cccone.views.workFile.viewModels.IWorkfileMenuItem;
import com.cccis.cccone.views.workFile.viewModels.WorkfileMenuItemType;
import com.cccis.framework.core.android.tools.ScreenUtil;
import com.cccis.framework.core.common.objectmodel.Action;
import com.cccis.framework.ui.android.ListDataSource;
import com.google.android.gms.analytics.ecommerce.Promotion;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.lang.ref.WeakReference;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WorkfileMenuDataSource.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B'\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0002J\u0012\u0010\u0012\u001a\u00020\u00112\b\b\u0001\u0010\u0013\u001a\u00020\u0011H\u0007J\"\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\b\u0010\u0015\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0016\u001a\u00020\u0017H\u0016J0\u0010\u0018\u001a\u00020\u00192\f\u0010\u0016\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u001c\u001a\u00020\u00112\u0006\u0010\u001d\u001a\u00020\u001eH\u0016J\f\u0010\u001f\u001a\u00020 *\u00020!H\u0002J\b\u0010\"\u001a\u00020\u0011H\u0016J\u0010\u0010#\u001a\u00020 2\u0006\u0010\u001c\u001a\u00020\u0011H\u0002J\u0010\u0010$\u001a\u00020\u00112\u0006\u0010\u001c\u001a\u00020\u0011H\u0016R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00070\rX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006%"}, d2 = {"Lcom/cccis/cccone/views/workFile/menu/WorkfileMenuDataSource;", "Lcom/cccis/framework/ui/android/ListDataSource;", "Lcom/cccis/cccone/views/workFile/viewModels/IWorkfileMenuItem;", "Landroid/widget/AdapterView$OnItemClickListener;", "models", "", "context", "Landroid/content/Context;", "menuController", "Lcom/cccis/cccone/views/workFile/IWorkfileMenuController;", "<init>", "(Ljava/util/List;Landroid/content/Context;Lcom/cccis/cccone/views/workFile/IWorkfileMenuController;)V", "contextRef", "Ljava/lang/ref/WeakReference;", "createCellView", "Landroid/view/View;", FirebaseAnalytics.Param.INDEX, "", "dpToPx", "dpQuant", "getView", "convertView", "parent", "Landroid/view/ViewGroup;", "onItemClick", "", "Landroid/widget/AdapterView;", Promotion.ACTION_VIEW, "position", "id", "", "toViewType", "Lcom/cccis/cccone/views/workFile/menu/ViewType;", "Lcom/cccis/cccone/views/workFile/viewModels/WorkfileMenuItemType;", "getViewTypeCount", "viewTypeForPosition", "getItemViewType", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class WorkfileMenuDataSource extends ListDataSource<IWorkfileMenuItem> implements AdapterView.OnItemClickListener {
    public static final int $stable = 8;
    private final WeakReference<Context> contextRef;
    private final IWorkfileMenuController menuController;

    /* JADX INFO: compiled from: WorkfileMenuDataSource.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[WorkfileMenuItemType.values().length];
            try {
                iArr[WorkfileMenuItemType.Title.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[WorkfileMenuItemType.ChecklistTitle.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[WorkfileMenuItemType.Separator.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[WorkfileMenuItemType.Spacer.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[WorkfileMenuItemType.ChecklistBoolean.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WorkfileMenuDataSource(List<? extends IWorkfileMenuItem> models, Context context, IWorkfileMenuController iWorkfileMenuController) {
        super(models);
        Intrinsics.checkNotNullParameter(models, "models");
        Intrinsics.checkNotNullParameter(context, "context");
        this.menuController = iWorkfileMenuController;
        this.contextRef = new WeakReference<>(context);
    }

    private final View createCellView(int index) {
        WorkfileMenuTitleView workfileMenuTitleView;
        IWorkfileMenuItem iWorkfileMenuItem = getItems().get(index);
        Context context = this.contextRef.get();
        if (context == null) {
            throw new IllegalStateException("Required value was null.".toString());
        }
        Context context2 = context;
        int i = WhenMappings.$EnumSwitchMapping$0[iWorkfileMenuItem.getType().ordinal()];
        if (i == 1 || i == 2) {
            workfileMenuTitleView = new WorkfileMenuTitleView(context2);
        } else if (i == 3) {
            workfileMenuTitleView = new WorkfileMenuSeparatorView(context2);
        } else if (i == 4) {
            Intrinsics.checkNotNull(iWorkfileMenuItem, "null cannot be cast to non-null type com.cccis.cccone.views.workFile.viewModels.IWorkfileMenuItem");
            workfileMenuTitleView = new WorkfileMenuSpacerView(context2, dpToPx(iWorkfileMenuItem.getDp()));
        } else if (i == 5) {
            workfileMenuTitleView = new WorkfileMenuButtonView(context2);
        } else {
            workfileMenuTitleView = new WorkfileMenuCellItem(context2);
        }
        Intrinsics.checkNotNull(iWorkfileMenuItem);
        workfileMenuTitleView.bindData(iWorkfileMenuItem);
        return workfileMenuTitleView.getView();
    }

    public final int dpToPx(int dpQuant) {
        Context context = this.contextRef.get();
        if (context != null) {
            return (int) ScreenUtil.convertDipToPixel(context, dpQuant);
        }
        return 1;
    }

    @Override // com.cccis.framework.ui.android.ListDataSource, android.widget.Adapter
    public View getView(int index, View convertView, ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return createCellView(index);
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
        Action action;
        IWorkfileMenuItem iWorkfileMenuItem = getItems().get(position);
        if (iWorkfileMenuItem != null && (action = iWorkfileMenuItem.getAction()) != null) {
            action.invoke();
        }
        IWorkfileMenuController iWorkfileMenuController = this.menuController;
        if (iWorkfileMenuController != null) {
            iWorkfileMenuController.hideMenu();
        }
    }

    private final ViewType toViewType(WorkfileMenuItemType workfileMenuItemType) {
        int i = WhenMappings.$EnumSwitchMapping$0[workfileMenuItemType.ordinal()];
        if (i == 1) {
            return ViewType.Title;
        }
        if (i == 3) {
            return ViewType.Separator;
        }
        if (i == 4) {
            return ViewType.Spacer;
        }
        return ViewType.Regular;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public int getViewTypeCount() {
        return ViewType.values().length;
    }

    private final ViewType viewTypeForPosition(int position) {
        return toViewType(getItems().get(position).getType());
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public int getItemViewType(int position) {
        return viewTypeForPosition(position).getValue();
    }
}
