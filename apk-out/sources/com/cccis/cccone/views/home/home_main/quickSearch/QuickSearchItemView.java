package com.cccis.cccone.views.home.home_main.quickSearch;

import android.content.Context;
import android.graphics.BitmapFactory;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.cccis.cccone.R;
import com.cccis.cccone.databinding.QuickSearchItemBinding;
import com.cccis.framework.core.android.tools.ColorResCache;
import io.ktor.http.ContentType;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: QuickSearchItemView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \u00172\u00020\u0001:\u0001\u0017B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u000e\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0016R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/cccis/cccone/views/home/home_main/quickSearch/QuickSearchItemView;", "Landroid/widget/FrameLayout;", "ctx", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyle", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "binding", "Lcom/cccis/cccone/databinding/QuickSearchItemBinding;", ContentType.Image.TYPE, "Landroid/widget/ImageView;", "getImage", "()Landroid/widget/ImageView;", "textView", "Landroid/widget/TextView;", "counterLabel", "bindData", "", "viewModel", "Lcom/cccis/cccone/views/home/home_main/quickSearch/QuickSearchItemViewModel;", "Companion", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class QuickSearchItemView extends FrameLayout {
    private final QuickSearchItemBinding binding;
    private final TextView counterLabel;
    private final ImageView image;
    private final TextView textView;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public QuickSearchItemView(Context ctx) {
        this(ctx, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public QuickSearchItemView(Context ctx, AttributeSet attributeSet) {
        this(ctx, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
    }

    @JvmStatic
    public static final QuickSearchItemView create(Context context, View view, QuickSearchItemViewModel quickSearchItemViewModel) {
        return INSTANCE.create(context, view, quickSearchItemViewModel);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public QuickSearchItemView(Context ctx, AttributeSet attributeSet, int i) {
        super(ctx, attributeSet, i);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        QuickSearchItemBinding quickSearchItemBindingInflate = QuickSearchItemBinding.inflate(LayoutInflater.from(getContext()), this, true);
        Intrinsics.checkNotNullExpressionValue(quickSearchItemBindingInflate, "inflate(...)");
        this.binding = quickSearchItemBindingInflate;
        ImageView imageView = quickSearchItemBindingInflate.imageView;
        Intrinsics.checkNotNullExpressionValue(imageView, "imageView");
        this.image = imageView;
        TextView textView = quickSearchItemBindingInflate.textView;
        Intrinsics.checkNotNullExpressionValue(textView, "textView");
        this.textView = textView;
        TextView counterLabel = quickSearchItemBindingInflate.counterLabel;
        Intrinsics.checkNotNullExpressionValue(counterLabel, "counterLabel");
        this.counterLabel = counterLabel;
    }

    public /* synthetic */ QuickSearchItemView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    public final ImageView getImage() {
        return this.image;
    }

    public final void bindData(QuickSearchItemViewModel viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Context context = getContext();
        this.textView.setText(viewModel.title);
        this.image.setImageBitmap(BitmapFactory.decodeResource(context.getResources(), R.drawable.icon_history));
        this.counterLabel.setText(String.valueOf(viewModel.getCount()));
        this.counterLabel.setVisibility(viewModel.isCountVisible ? 0 : 8);
        ColorResCache.Companion companion = ColorResCache.INSTANCE;
        Intrinsics.checkNotNull(context);
        int orResolve = companion.getOrResolve(context, R.color.primaryText);
        if (viewModel.quickSearchSubType != QuickSearchType.SubType.SAVED_SEARCHES && viewModel.getCount() == 0) {
            orResolve = ColorResCache.INSTANCE.getOrResolve(context, R.color.home_search_hint);
        }
        this.textView.setTextColor(orResolve);
        this.counterLabel.setTextColor(orResolve);
    }

    /* JADX INFO: compiled from: QuickSearchItemView.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\"\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\n\u001a\u00020\u000bH\u0007¨\u0006\f"}, d2 = {"Lcom/cccis/cccone/views/home/home_main/quickSearch/QuickSearchItemView$Companion;", "", "<init>", "()V", "create", "Lcom/cccis/cccone/views/home/home_main/quickSearch/QuickSearchItemView;", "ctx", "Landroid/content/Context;", "recycledView", "Landroid/view/View;", "viewModel", "Lcom/cccis/cccone/views/home/home_main/quickSearch/QuickSearchItemViewModel;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @JvmStatic
        public final QuickSearchItemView create(Context ctx, View recycledView, QuickSearchItemViewModel viewModel) {
            Intrinsics.checkNotNullParameter(ctx, "ctx");
            Intrinsics.checkNotNullParameter(viewModel, "viewModel");
            QuickSearchItemView quickSearchItemView = recycledView instanceof QuickSearchItemView ? (QuickSearchItemView) recycledView : null;
            if (quickSearchItemView == null) {
                quickSearchItemView = new QuickSearchItemView(ctx, null, 0, 6, null);
            }
            quickSearchItemView.bindData(viewModel);
            return quickSearchItemView;
        }
    }
}
