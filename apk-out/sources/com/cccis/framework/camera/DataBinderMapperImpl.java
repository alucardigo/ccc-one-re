package com.cccis.framework.camera;

import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import androidx.databinding.DataBinderMapper;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.cccis.framework.camera.databinding.CameraThumbnailViewBindingImpl;
import com.cccis.framework.camera.databinding.CameraThumbnailsViewBindingImpl;
import com.cccis.framework.camera.databinding.CameraViewBindingImpl;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class DataBinderMapperImpl extends DataBinderMapper {
    private static final SparseIntArray INTERNAL_LAYOUT_ID_LOOKUP;
    private static final int LAYOUT_CAMERATHUMBNAILSVIEW = 2;
    private static final int LAYOUT_CAMERATHUMBNAILVIEW = 1;
    private static final int LAYOUT_CAMERAVIEW = 3;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray(3);
        INTERNAL_LAYOUT_ID_LOOKUP = sparseIntArray;
        sparseIntArray.put(R.layout.camera_thumbnail_view, 1);
        sparseIntArray.put(R.layout.camera_thumbnails_view, 2);
        sparseIntArray.put(R.layout.camera_view, 3);
    }

    @Override // androidx.databinding.DataBinderMapper
    public ViewDataBinding getDataBinder(DataBindingComponent dataBindingComponent, View view, int i) {
        int i2 = INTERNAL_LAYOUT_ID_LOOKUP.get(i);
        if (i2 <= 0) {
            return null;
        }
        Object tag = view.getTag();
        if (tag == null) {
            throw new RuntimeException("view must have a tag");
        }
        if (i2 == 1) {
            if ("layout/camera_thumbnail_view_0".equals(tag)) {
                return new CameraThumbnailViewBindingImpl(dataBindingComponent, view);
            }
            throw new IllegalArgumentException("The tag for camera_thumbnail_view is invalid. Received: " + tag);
        }
        if (i2 == 2) {
            if ("layout/camera_thumbnails_view_0".equals(tag)) {
                return new CameraThumbnailsViewBindingImpl(dataBindingComponent, view);
            }
            throw new IllegalArgumentException("The tag for camera_thumbnails_view is invalid. Received: " + tag);
        }
        if (i2 != 3) {
            return null;
        }
        if ("layout/camera_view_0".equals(tag)) {
            return new CameraViewBindingImpl(dataBindingComponent, view);
        }
        throw new IllegalArgumentException("The tag for camera_view is invalid. Received: " + tag);
    }

    @Override // androidx.databinding.DataBinderMapper
    public ViewDataBinding getDataBinder(DataBindingComponent dataBindingComponent, View[] viewArr, int i) {
        if (viewArr == null || viewArr.length == 0 || INTERNAL_LAYOUT_ID_LOOKUP.get(i) <= 0 || viewArr[0].getTag() != null) {
            return null;
        }
        throw new RuntimeException("view must have a tag");
    }

    @Override // androidx.databinding.DataBinderMapper
    public int getLayoutId(String str) {
        Integer num;
        if (str == null || (num = InnerLayoutIdLookup.sKeys.get(str)) == null) {
            return 0;
        }
        return num.intValue();
    }

    @Override // androidx.databinding.DataBinderMapper
    public String convertBrIdToString(int i) {
        return InnerBrLookup.sKeys.get(i);
    }

    @Override // androidx.databinding.DataBinderMapper
    public List<DataBinderMapper> collectDependencies() {
        ArrayList arrayList = new ArrayList(3);
        arrayList.add(new androidx.databinding.library.baseAdapters.DataBinderMapperImpl());
        arrayList.add(new com.cccis.framework.core.DataBinderMapperImpl());
        arrayList.add(new com.cccis.framework.ui.DataBinderMapperImpl());
        return arrayList;
    }

    private static class InnerBrLookup {
        static final SparseArray<String> sKeys;

        private InnerBrLookup() {
        }

        static {
            SparseArray<String> sparseArray = new SparseArray<>(7);
            sKeys = sparseArray;
            sparseArray.put(0, "_all");
            sparseArray.put(1, "fragment");
            sparseArray.put(2, "handler");
            sparseArray.put(3, "imageLoader");
            sparseArray.put(4, "model");
            sparseArray.put(5, "resolver");
            sparseArray.put(6, "viewModel");
        }
    }

    private static class InnerLayoutIdLookup {
        static final HashMap<String, Integer> sKeys;

        private InnerLayoutIdLookup() {
        }

        static {
            HashMap<String, Integer> map = new HashMap<>(3);
            sKeys = map;
            map.put("layout/camera_thumbnail_view_0", Integer.valueOf(R.layout.camera_thumbnail_view));
            map.put("layout/camera_thumbnails_view_0", Integer.valueOf(R.layout.camera_thumbnails_view));
            map.put("layout/camera_view_0", Integer.valueOf(R.layout.camera_view));
        }
    }
}
