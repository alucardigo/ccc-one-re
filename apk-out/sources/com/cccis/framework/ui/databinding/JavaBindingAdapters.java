package com.cccis.framework.ui.databinding;

import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.ListView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.LiveData;
import com.cccis.framework.core.android.imaging.ImageLoader;
import com.cccis.framework.core.android.imaging.Options;
import com.cccis.framework.core.android.objectModel.Resource;
import com.cccis.framework.core.android.tools.AttachmentResourceResolver;
import com.cccis.framework.core.android.tools.ViewExtensionsKt;
import com.cccis.framework.ui.android.ListDataSource;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public final class JavaBindingAdapters {
    private JavaBindingAdapters() {
    }

    public static void setVisibilityVisibleWhen(View view, Boolean bool) {
        view.setVisibility(Boolean.TRUE.equals(bool) ? 0 : 8);
    }

    public static void setEnabledWhen(View view, Boolean bool) {
        view.setEnabled(Boolean.TRUE.equals(bool));
    }

    public static void setVisibilityGoneWhen(View view, Boolean bool) {
        view.setVisibility(Boolean.TRUE.equals(bool) ? 8 : 0);
    }

    public static void setVisibleWhenOrInvisible(View view, Boolean bool) {
        view.setVisibility(Boolean.TRUE.equals(bool) ? 0 : 4);
    }

    public static void setVisibleWhenOrInvisible(View view, LiveData<Boolean> liveData) {
        view.setVisibility(Boolean.TRUE.equals(liveData != null ? liveData.getValue() : null) ? 0 : 4);
    }

    public static void setItems(ListView listView, List list) {
        if (list != null && (listView.getAdapter() instanceof ListDataSource)) {
            ((ListDataSource) listView.getAdapter()).updateItems(list);
        }
    }

    public static void loadImage(ImageView imageView, String str, ImageLoader imageLoader, AttachmentResourceResolver attachmentResourceResolver, Boolean bool) {
        Resource resourceForGuid;
        if (str == null || imageLoader == null || attachmentResourceResolver == null || (resourceForGuid = attachmentResourceResolver.getResourceForGuid(str, Boolean.TRUE.equals(bool), true)) == null) {
            return;
        }
        imageLoader.load(resourceForGuid, imageView, null, null, null);
    }

    public static void hitRectIncrease(View view, Float f) {
        if (f != null) {
            ViewExtensionsKt.addTouchableArea(view, f.intValue());
        }
    }

    public static void setLayoutWidth(View view, Float f) {
        if (f == null || view.getLayoutParams() == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        layoutParams.width = f.intValue();
        view.setLayoutParams(layoutParams);
    }

    public static void setLayoutHeight(View view, Float f) {
        if (f == null || view.getLayoutParams() == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        layoutParams.height = f.intValue();
        view.setLayoutParams(layoutParams);
    }

    public static void setLayoutHeight(View view, int i) {
        if (view.getLayoutParams() == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        layoutParams.height = i;
        view.setLayoutParams(layoutParams);
    }

    public static void setLayoutMarginTop(View view, Float f) {
        if (f == null || !(view.getLayoutParams() instanceof ConstraintLayout.LayoutParams)) {
            return;
        }
        ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) view.getLayoutParams();
        layoutParams.setMargins(layoutParams.leftMargin, f.intValue(), layoutParams.rightMargin, layoutParams.bottomMargin);
        view.setLayoutParams(layoutParams);
    }

    public static void frameBorder(View view, Boolean bool) {
        if (Boolean.TRUE.equals(bool)) {
            view.setPadding(1, 1, 1, 1);
        }
    }

    public static void frameBorderDp(View view, Float f) {
        if (f != null) {
            int iIntValue = f.intValue();
            view.setPadding(iIntValue, iIntValue, iIntValue, iIntValue);
        }
    }

    public static void loadBackgroundWhen(ViewGroup viewGroup, ImageLoader imageLoader, Boolean bool, Resource resource, Options options) {
        if (imageLoader == null || resource == null || !Boolean.TRUE.equals(bool)) {
            return;
        }
        imageLoader.load(resource, viewGroup, options, null);
    }
}
