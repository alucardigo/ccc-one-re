package com.cccis.cccone.views.workFile.widget;

import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import androidx.databinding.BindingAdapter;
import com.cccis.cccone.R;
import com.cccis.cccone.views.workFile.viewModels.WorkfileCardTitleDelegate;
import com.cccis.cccone.views.workFile.viewModels.WorkfileCardTitleViewModel;
import com.cccis.framework.ui.DeclaredOnClickListener;
import com.cccis.framework.ui.databinding.BindingAdaptersKt;
import com.google.android.gms.analytics.ecommerce.Promotion;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import io.ktor.http.LinkHeader;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WorkfileCardView.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000F\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\u001a\u0016\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004H\u0007\u001a\u0014\u0010\u0005\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0007H\u0007\u001a1\u0010\b\u001a\u00020\u0001*\u00020\u00022#\u0010\t\u001a\u001f\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u0001\u0018\u00010\nH\u0007\u001a \u0010\u000f\u001a\u00020\u0001*\u00020\u00022\b\u0010\u0010\u001a\u0004\u0018\u00010\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0007\u001a\u001a\u0010\u0014\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0018¨\u0006\u0019"}, d2 = {"setTitle", "", "Lcom/cccis/cccone/views/workFile/widget/WorkfileCardView;", LinkHeader.Parameters.Title, "", "setShowMenu", "showMenu", "", "setMenuButtonOnClickListener", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lkotlin/Function1;", "Landroid/view/View;", "Lkotlin/ParameterName;", "name", Promotion.ACTION_VIEW, "setWorkfileCardTitleAttributes", "viewModel", "Lcom/cccis/cccone/views/workFile/viewModels/WorkfileCardTitleViewModel;", "delegate", "Lcom/cccis/cccone/views/workFile/viewModels/WorkfileCardTitleDelegate;", "applyAttributes", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "androidApp"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class WorkfileCardViewKt {
    @BindingAdapter({LinkHeader.Parameters.Title})
    public static final void setTitle(WorkfileCardView workfileCardView, CharSequence charSequence) {
        Intrinsics.checkNotNullParameter(workfileCardView, "<this>");
        workfileCardView.getTitleText().setText(charSequence);
    }

    @BindingAdapter({"showMenu"})
    public static final void setShowMenu(WorkfileCardView workfileCardView, boolean z) {
        Intrinsics.checkNotNullParameter(workfileCardView, "<this>");
        BindingAdaptersKt.setVisibilityGoneWhen(workfileCardView.getMenuButton(), Boolean.valueOf(!z));
    }

    @BindingAdapter({"menuClickListener"})
    public static final void setMenuButtonOnClickListener(WorkfileCardView workfileCardView, final Function1<? super View, Unit> function1) {
        Intrinsics.checkNotNullParameter(workfileCardView, "<this>");
        workfileCardView.getMenuButton().setOnClickListener(function1 != null ? new View.OnClickListener() { // from class: com.cccis.cccone.views.workFile.widget.WorkfileCardViewKt$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                function1.invoke(view);
            }
        } : null);
    }

    @BindingAdapter(requireAll = false, value = {"viewModel", "delegate"})
    public static final void setWorkfileCardTitleAttributes(WorkfileCardView workfileCardView, final WorkfileCardTitleViewModel workfileCardTitleViewModel, final WorkfileCardTitleDelegate workfileCardTitleDelegate) {
        Intrinsics.checkNotNullParameter(workfileCardView, "<this>");
        if (workfileCardTitleViewModel != null) {
            setShowMenu(workfileCardView, workfileCardTitleViewModel.isMenuVisible());
            setTitle(workfileCardView, workfileCardTitleViewModel.getTitle());
            if (workfileCardTitleDelegate != null) {
                setMenuButtonOnClickListener(workfileCardView, new Function1() { // from class: com.cccis.cccone.views.workFile.widget.WorkfileCardViewKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return WorkfileCardViewKt.setWorkfileCardTitleAttributes$lambda$0$0$0(workfileCardTitleDelegate, workfileCardTitleViewModel, (View) obj);
                    }
                });
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setWorkfileCardTitleAttributes$lambda$0$0$0(WorkfileCardTitleDelegate workfileCardTitleDelegate, WorkfileCardTitleViewModel workfileCardTitleViewModel, View it) {
        Intrinsics.checkNotNullParameter(it, "it");
        workfileCardTitleDelegate.onCardMenuClicked(workfileCardTitleViewModel);
        return Unit.INSTANCE;
    }

    public static final void applyAttributes(WorkfileCardView workfileCardView, AttributeSet attrs, int i) {
        Intrinsics.checkNotNullParameter(workfileCardView, "<this>");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        TypedArray typedArrayObtainStyledAttributes = workfileCardView.getContext().getTheme().obtainStyledAttributes(attrs, R.styleable.WorkfileCardView, i, 0);
        try {
            setShowMenu(workfileCardView, typedArrayObtainStyledAttributes.getBoolean(R.styleable.WorkfileCardView_showMenu, false));
            CharSequence text = typedArrayObtainStyledAttributes.getText(R.styleable.WorkfileCardView_titleText);
            if (text != null) {
                setTitle(workfileCardView, text);
            }
            String string = typedArrayObtainStyledAttributes.getString(R.styleable.WorkfileCardView_menuClickListener);
            if (string != null) {
                workfileCardView.getMenuButton().setOnClickListener(new DeclaredOnClickListener(workfileCardView.getMenuButton(), string));
            }
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }
}
