package com.cccis.framework.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BulletedList.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B3\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\n\u0010\u000bJ\u000e\u0010(\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\tJ\u0006\u0010)\u001a\u00020\u0000R\u001a\u0010\f\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0018\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u001a\u0010\u001d\u001a\u00020\u001eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\u001a\u0010#\u001a\u00020\u001eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010 \"\u0004\b%\u0010\"R\u0014\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00030'X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006*"}, d2 = {"Lcom/cccis/framework/ui/BulletedListRow;", "Landroid/widget/LinearLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "item", "Lcom/cccis/framework/ui/BulletedListItem;", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;ILcom/cccis/framework/ui/BulletedListItem;)V", "indentationLevel", "Lcom/cccis/framework/ui/BulletedListItem$Indentation;", "getIndentationLevel", "()Lcom/cccis/framework/ui/BulletedListItem$Indentation;", "setIndentationLevel", "(Lcom/cccis/framework/ui/BulletedListItem$Indentation;)V", "text", "", "getText", "()Ljava/lang/String;", "setText", "(Ljava/lang/String;)V", "colorResId", "getColorResId", "()I", "setColorResId", "(I)V", "bulletTextView", "Landroid/widget/TextView;", "getBulletTextView", "()Landroid/widget/TextView;", "setBulletTextView", "(Landroid/widget/TextView;)V", "textTextView", "getTextTextView", "setTextTextView", "contextRef", "Ljava/lang/ref/WeakReference;", "configure", "configureView", "FrameworkUI"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class BulletedListRow extends LinearLayout {
    private TextView bulletTextView;
    private int colorResId;
    private final WeakReference<Context> contextRef;
    private BulletedListItem.Indentation indentationLevel;
    private String text;
    private TextView textTextView;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BulletedListRow(Context context) {
        this(context, null, 0, null, 14, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BulletedListRow(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, null, 12, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BulletedListRow(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, null, 8, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BulletedListRow(Context context, AttributeSet attributeSet, int i, BulletedListItem bulletedListItem) {
        String text;
        BulletedListItem.Indentation indentationLevel;
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.indentationLevel = (bulletedListItem == null || (indentationLevel = bulletedListItem.getIndentationLevel()) == null) ? BulletedListItem.Indentation.FIRST : indentationLevel;
        this.text = (bulletedListItem == null || (text = bulletedListItem.getText()) == null) ? "" : text;
        this.colorResId = bulletedListItem != null ? bulletedListItem.getColorResId() : 0;
        this.contextRef = new WeakReference<>(context);
        LayoutInflater.from(getContext()).inflate(R.layout.bulleted_list_row, this);
        View viewFindViewById = findViewById(R.id.row_bullet);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.bulletTextView = (TextView) viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.bulleted_row_text);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.textTextView = (TextView) viewFindViewById2;
    }

    public /* synthetic */ BulletedListRow(Context context, AttributeSet attributeSet, int i, BulletedListItem bulletedListItem, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i, (i2 & 8) != 0 ? null : bulletedListItem);
    }

    public final BulletedListItem.Indentation getIndentationLevel() {
        return this.indentationLevel;
    }

    public final void setIndentationLevel(BulletedListItem.Indentation indentation) {
        Intrinsics.checkNotNullParameter(indentation, "<set-?>");
        this.indentationLevel = indentation;
    }

    public final String getText() {
        return this.text;
    }

    public final void setText(String str) {
        this.text = str;
    }

    public final int getColorResId() {
        return this.colorResId;
    }

    public final void setColorResId(int i) {
        this.colorResId = i;
    }

    public final TextView getBulletTextView() {
        return this.bulletTextView;
    }

    public final void setBulletTextView(TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "<set-?>");
        this.bulletTextView = textView;
    }

    public final TextView getTextTextView() {
        return this.textTextView;
    }

    public final void setTextTextView(TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "<set-?>");
        this.textTextView = textView;
    }

    public final BulletedListRow configure(BulletedListItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        this.text = item.getText();
        this.colorResId = item.getColorResId();
        this.indentationLevel = item.getIndentationLevel();
        return this;
    }

    public final BulletedListRow configureView() {
        this.bulletTextView.setText("•");
        TextView textView = this.bulletTextView;
        Context context = this.contextRef.get();
        Intrinsics.checkNotNull(context);
        textView.setTextColor(ContextCompat.getColor(context, this.colorResId));
        this.textTextView.setText(this.text);
        invalidate();
        return this;
    }
}
