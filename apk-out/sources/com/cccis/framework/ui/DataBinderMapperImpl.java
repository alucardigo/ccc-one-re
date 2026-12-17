package com.cccis.framework.ui;

import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import androidx.databinding.DataBinderMapper;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.cccis.framework.ui.databinding.ActivityLogsBindingImpl;
import com.cccis.framework.ui.databinding.DebugToolsHeapDumpListItemBindingImpl;
import com.cccis.framework.ui.databinding.DebugToolsViewBindingImpl;
import com.cccis.framework.ui.databinding.TraceLogFragmentBindingImpl;
import com.cccis.framework.ui.databinding.TraceLogListItemBindingImpl;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class DataBinderMapperImpl extends DataBinderMapper {
    private static final SparseIntArray INTERNAL_LAYOUT_ID_LOOKUP;
    private static final int LAYOUT_ACTIVITYLOGS = 1;
    private static final int LAYOUT_DEBUGTOOLSHEAPDUMPLISTITEM = 2;
    private static final int LAYOUT_DEBUGTOOLSVIEW = 3;
    private static final int LAYOUT_TRACELOGFRAGMENT = 4;
    private static final int LAYOUT_TRACELOGLISTITEM = 5;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray(5);
        INTERNAL_LAYOUT_ID_LOOKUP = sparseIntArray;
        sparseIntArray.put(R.layout.activity_logs, 1);
        sparseIntArray.put(R.layout.debug_tools_heap_dump_list_item, 2);
        sparseIntArray.put(R.layout.debug_tools_view, 3);
        sparseIntArray.put(R.layout.trace_log_fragment, 4);
        sparseIntArray.put(R.layout.trace_log_list_item, 5);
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
            if ("layout/activity_logs_0".equals(tag)) {
                return new ActivityLogsBindingImpl(dataBindingComponent, view);
            }
            throw new IllegalArgumentException("The tag for activity_logs is invalid. Received: " + tag);
        }
        if (i2 == 2) {
            if ("layout/debug_tools_heap_dump_list_item_0".equals(tag)) {
                return new DebugToolsHeapDumpListItemBindingImpl(dataBindingComponent, view);
            }
            throw new IllegalArgumentException("The tag for debug_tools_heap_dump_list_item is invalid. Received: " + tag);
        }
        if (i2 == 3) {
            if ("layout/debug_tools_view_0".equals(tag)) {
                return new DebugToolsViewBindingImpl(dataBindingComponent, view);
            }
            throw new IllegalArgumentException("The tag for debug_tools_view is invalid. Received: " + tag);
        }
        if (i2 == 4) {
            if ("layout/trace_log_fragment_0".equals(tag)) {
                return new TraceLogFragmentBindingImpl(dataBindingComponent, view);
            }
            throw new IllegalArgumentException("The tag for trace_log_fragment is invalid. Received: " + tag);
        }
        if (i2 != 5) {
            return null;
        }
        if ("layout/trace_log_list_item_0".equals(tag)) {
            return new TraceLogListItemBindingImpl(dataBindingComponent, view);
        }
        throw new IllegalArgumentException("The tag for trace_log_list_item is invalid. Received: " + tag);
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
        ArrayList arrayList = new ArrayList(2);
        arrayList.add(new androidx.databinding.library.baseAdapters.DataBinderMapperImpl());
        arrayList.add(new com.cccis.framework.core.DataBinderMapperImpl());
        return arrayList;
    }

    private static class InnerBrLookup {
        static final SparseArray<String> sKeys;

        private InnerBrLookup() {
        }

        static {
            SparseArray<String> sparseArray = new SparseArray<>(4);
            sKeys = sparseArray;
            sparseArray.put(0, "_all");
            sparseArray.put(1, "fragment");
            sparseArray.put(2, "handler");
            sparseArray.put(3, "model");
        }
    }

    private static class InnerLayoutIdLookup {
        static final HashMap<String, Integer> sKeys;

        private InnerLayoutIdLookup() {
        }

        static {
            HashMap<String, Integer> map = new HashMap<>(5);
            sKeys = map;
            map.put("layout/activity_logs_0", Integer.valueOf(R.layout.activity_logs));
            map.put("layout/debug_tools_heap_dump_list_item_0", Integer.valueOf(R.layout.debug_tools_heap_dump_list_item));
            map.put("layout/debug_tools_view_0", Integer.valueOf(R.layout.debug_tools_view));
            map.put("layout/trace_log_fragment_0", Integer.valueOf(R.layout.trace_log_fragment));
            map.put("layout/trace_log_list_item_0", Integer.valueOf(R.layout.trace_log_list_item));
        }
    }
}
