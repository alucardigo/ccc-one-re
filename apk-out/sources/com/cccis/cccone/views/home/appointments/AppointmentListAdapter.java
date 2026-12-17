package com.cccis.cccone.views.home.appointments;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.cccis.cccone.views.home.appointments.item.AppointmentItemView;
import com.cccis.cccone.views.home.appointments.item.AppointmentItemViewModel;
import com.cccis.cccone.views.home.appointments.item.IAppointmentItemViewModel;
import com.cccis.cccone.views.home.appointments.item.NoAppointmentViewModel;
import com.cccis.cccone.views.home.home_main.common.NoResultsView;
import com.cccis.framework.ui.android.ListDataSource;
import com.google.android.gms.analytics.ecommerce.Promotion;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.lang.ref.WeakReference;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AppointmentsViewController.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\"\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J\u0010\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\u0002H\u0002R\u001c\u0010\t\u001a\u0010\u0012\f\u0012\n \u000b*\u0004\u0018\u00010\u00040\u00040\nX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/cccis/cccone/views/home/appointments/AppointmentListAdapter;", "Lcom/cccis/framework/ui/android/ListDataSource;", "Lcom/cccis/cccone/views/home/appointments/item/IAppointmentItemViewModel;", "ctx", "Landroid/content/Context;", FirebaseAnalytics.Param.ITEMS, "", "<init>", "(Landroid/content/Context;Ljava/util/List;)V", "contextRef", "Ljava/lang/ref/WeakReference;", "kotlin.jvm.PlatformType", "getView", "Landroid/view/View;", "i", "", Promotion.ACTION_VIEW, "viewGroup", "Landroid/view/ViewGroup;", "createAppointmentView", "vm", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class AppointmentListAdapter extends ListDataSource<IAppointmentItemViewModel> {
    public static final int $stable = 8;
    private final WeakReference<Context> contextRef;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppointmentListAdapter(Context ctx, List<? extends IAppointmentItemViewModel> items) {
        super(items);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(items, "items");
        this.contextRef = new WeakReference<>(ctx);
    }

    @Override // com.cccis.framework.ui.android.ListDataSource, android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        IAppointmentItemViewModel iAppointmentItemViewModelRequireItem = requireItem(i);
        Intrinsics.checkNotNullExpressionValue(iAppointmentItemViewModelRequireItem, "requireItem(...)");
        return createAppointmentView(iAppointmentItemViewModelRequireItem);
    }

    private final View createAppointmentView(IAppointmentItemViewModel vm) {
        if (vm instanceof AppointmentItemViewModel) {
            Context context = this.contextRef.get();
            Intrinsics.checkNotNull(context);
            AppointmentItemView appointmentItemView = new AppointmentItemView(context, null, 0, 6, null);
            appointmentItemView.bindData((AppointmentItemViewModel) vm);
            return appointmentItemView;
        }
        NoResultsView.Companion companion = NoResultsView.INSTANCE;
        Context context2 = this.contextRef.get();
        Intrinsics.checkNotNull(context2);
        Intrinsics.checkNotNull(vm, "null cannot be cast to non-null type com.cccis.cccone.views.home.appointments.item.NoAppointmentViewModel");
        return companion.createNoAppointments(context2, (NoAppointmentViewModel) vm);
    }
}
