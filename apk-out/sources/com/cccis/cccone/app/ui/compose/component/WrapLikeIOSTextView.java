package com.cccis.cccone.app.ui.compose.component;

import android.content.Context;
import android.graphics.Canvas;
import android.text.Layout;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.window.reflection.WindowExtensionsConstants;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.IntIterator;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: MultiLineWrappedText.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0018\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u0007H\u0014J\u0010\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0002J\u0010\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\u0016H\u0014J,\u0010\u0017\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u00072\u0012\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\r0\u001aH\u0002J\b\u0010\u001b\u001a\u00020\u0007H\u0016R\u0012\u0010\n\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u000b¨\u0006\u001c"}, d2 = {"Lcom/cccis/cccone/app/ui/compose/component/WrapLikeIOSTextView;", "Landroidx/appcompat/widget/AppCompatTextView;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "extraPaddingRight", "Ljava/lang/Integer;", "onMeasure", "", "widthMeasureSpec", "heightMeasureSpec", "getMaxLineWidth", "", WindowExtensionsConstants.LAYOUT_PACKAGE, "Landroid/text/Layout;", "onDraw", "canvas", "Landroid/graphics/Canvas;", "drawTranslatedHorizontally", "xTranslation", "drawingAction", "Lkotlin/Function1;", "getCompoundPaddingRight", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class WrapLikeIOSTextView extends AppCompatTextView {
    public static final int $stable = 8;
    private Integer extraPaddingRight;

    /* JADX INFO: compiled from: MultiLineWrappedText.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ExplicitLayoutAlignment.values().length];
            try {
                iArr[ExplicitLayoutAlignment.RIGHT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ExplicitLayoutAlignment.CENTER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public WrapLikeIOSTextView(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public WrapLikeIOSTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WrapLikeIOSTextView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ WrapLikeIOSTextView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        if (getLayout() == null || getLayout().getLineCount() < 2) {
            return;
        }
        Layout layout = getLayout();
        Intrinsics.checkNotNullExpressionValue(layout, "getLayout(...)");
        setMeasuredDimension(getMeasuredWidth() - (getLayout().getWidth() - ((int) Math.ceil(getMaxLineWidth(layout)))), getMeasuredHeight());
    }

    private final float getMaxLineWidth(Layout layout) {
        Float fValueOf;
        Iterator<Integer> it = RangesKt.until(0, layout.getLineCount()).iterator();
        if (it.hasNext()) {
            IntIterator intIterator = (IntIterator) it;
            float lineWidth = layout.getLineWidth(intIterator.nextInt());
            while (it.hasNext()) {
                lineWidth = Math.max(lineWidth, layout.getLineWidth(intIterator.nextInt()));
            }
            fValueOf = Float.valueOf(lineWidth);
        } else {
            fValueOf = null;
        }
        if (fValueOf != null) {
            return fValueOf.floatValue();
        }
        return 0.0f;
    }

    @Override // android.widget.TextView, android.view.View
    protected void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        if (getLayout() == null || getLayout().getLineCount() < 2) {
            super.onDraw(canvas);
            return;
        }
        Layout layout = getLayout();
        Intrinsics.checkNotNullExpressionValue(layout, "getLayout(...)");
        ExplicitLayoutAlignment explicitAlignment = MultiLineWrappedTextKt.getExplicitAlignment(layout);
        if (explicitAlignment == ExplicitLayoutAlignment.MIXED) {
            super.onDraw(canvas);
            return;
        }
        int width = getLayout().getWidth();
        Layout layout2 = getLayout();
        Intrinsics.checkNotNullExpressionValue(layout2, "getLayout(...)");
        int iCeil = (int) Math.ceil(getMaxLineWidth(layout2));
        if (width == iCeil) {
            super.onDraw(canvas);
            return;
        }
        int i = WhenMappings.$EnumSwitchMapping$0[explicitAlignment.ordinal()];
        if (i == 1) {
            drawTranslatedHorizontally(canvas, (width - iCeil) * (-1), new Function1() { // from class: com.cccis.cccone.app.ui.compose.component.WrapLikeIOSTextView$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return WrapLikeIOSTextView.onDraw$lambda$0(this.f$0, (Canvas) obj);
                }
            });
        } else if (i == 2) {
            drawTranslatedHorizontally(canvas, ((width - iCeil) * (-1)) / 2, new Function1() { // from class: com.cccis.cccone.app.ui.compose.component.WrapLikeIOSTextView$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return WrapLikeIOSTextView.onDraw$lambda$1(this.f$0, (Canvas) obj);
                }
            });
        } else {
            super.onDraw(canvas);
        }
    }

    static final Unit onDraw$lambda$0(WrapLikeIOSTextView wrapLikeIOSTextView, Canvas it) {
        Intrinsics.checkNotNullParameter(it, "it");
        super.onDraw(it);
        return Unit.INSTANCE;
    }

    static final Unit onDraw$lambda$1(WrapLikeIOSTextView wrapLikeIOSTextView, Canvas it) {
        Intrinsics.checkNotNullParameter(it, "it");
        super.onDraw(it);
        return Unit.INSTANCE;
    }

    private final void drawTranslatedHorizontally(Canvas canvas, int xTranslation, Function1<? super Canvas, Unit> drawingAction) {
        this.extraPaddingRight = Integer.valueOf(xTranslation);
        canvas.save();
        canvas.translate(xTranslation, 0.0f);
        drawingAction.invoke(canvas);
        this.extraPaddingRight = null;
        canvas.restore();
    }

    @Override // android.widget.TextView
    public int getCompoundPaddingRight() {
        Integer num = this.extraPaddingRight;
        return num != null ? num.intValue() : super.getCompoundPaddingRight();
    }
}
