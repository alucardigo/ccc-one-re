package com.cccis.framework.ui.widget;

import android.R;
import android.app.DatePickerDialog;
import android.content.Context;
import android.content.res.TypedArray;
import android.os.Build;
import android.util.AttributeSet;
import android.widget.DatePicker;
import com.cccis.framework.core.android.tools.ReflectionUtil;
import com.cccis.framework.core.common.api.Tracer;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;

/* JADX INFO: loaded from: classes7.dex */
public class CCCDatePickerDialog extends DatePickerDialog {
    public CCCDatePickerDialog(Context context, DatePickerDialog.OnDateSetListener onDateSetListener, int i, int i2, int i3) {
        super(context, onDateSetListener, i, i2, i3);
        init(i, i2, i3);
    }

    public CCCDatePickerDialog(Context context, int i, DatePickerDialog.OnDateSetListener onDateSetListener, int i2, int i3, int i4) {
        super(context, i, onDateSetListener, i2, i3, i4);
        init(i2, i3, i4);
    }

    private void init(int i, int i2, int i3) {
        fixSpinner(getContext(), i, i2, i3);
    }

    private void fixSpinner(Context context, int i, int i2, int i3) {
        if (Build.VERSION.SDK_INT == 24) {
            try {
                Class<?> cls = Class.forName("com.android.internal.R$styleable");
                TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(null, (int[]) cls.getField("DatePicker").get(null), R.attr.datePickerStyle, 0);
                int i4 = typedArrayObtainStyledAttributes.getInt(cls.getField("DatePicker_datePickerMode").getInt(null), 1);
                typedArrayObtainStyledAttributes.recycle();
                if (i4 == 1) {
                    DatePicker datePicker = (DatePicker) ReflectionUtil.findField(DatePickerDialog.class, DatePicker.class, "mDatePicker").get(this);
                    Field fieldFindField = ReflectionUtil.findField(DatePicker.class, Class.forName("android.widget.DatePicker$DatePickerDelegate"), "mDelegate");
                    Object obj = fieldFindField.get(datePicker);
                    Class<?> cls2 = Class.forName("android.widget.DatePickerSpinnerDelegate");
                    if (obj.getClass() != cls2) {
                        fieldFindField.set(datePicker, null);
                        datePicker.removeAllViews();
                        Constructor<?> declaredConstructor = cls2.getDeclaredConstructor(DatePicker.class, Context.class, AttributeSet.class, Integer.TYPE, Integer.TYPE);
                        declaredConstructor.setAccessible(true);
                        fieldFindField.set(datePicker, declaredConstructor.newInstance(datePicker, context, null, Integer.valueOf(R.attr.datePickerStyle), 0));
                        datePicker.setCalendarViewShown(false);
                        datePicker.updateDate(i, i2, i3);
                    }
                }
            } catch (Error | Exception e) {
                Tracer.traceError(e, e.getMessage(), new Object[0]);
            }
        }
    }
}
