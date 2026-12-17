package com.cccis.cccone.views.workFile.areas.photos.fastPhoto360.widget;

import androidx.core.view.ViewCompat;
import androidx.viewpager.widget.ViewPager;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: FastPhotoTransitionView.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"com/cccis/cccone/views/workFile/areas/photos/fastPhoto360/widget/FastPhotoTransitionView$attachPageListener$listener$1", "Lcom/cccis/cccone/views/workFile/areas/photos/fastPhoto360/widget/BasicPageChangedListener;", "onPageScrollStateChanged", "", RemoteConfigConstants.ResponseFieldKey.STATE, "", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class FastPhotoTransitionView$attachPageListener$listener$1 extends BasicPageChangedListener {
    final /* synthetic */ Function0<Unit> $completion;
    final /* synthetic */ FastPhotoTransitionView this$0;

    FastPhotoTransitionView$attachPageListener$listener$1(Function0<Unit> function0, FastPhotoTransitionView fastPhotoTransitionView) {
        this.$completion = function0;
        this.this$0 = fastPhotoTransitionView;
    }

    @Override // com.cccis.cccone.views.workFile.areas.photos.fastPhoto360.widget.BasicPageChangedListener, androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageScrollStateChanged(int state) {
        if (state == 0) {
            Function0<Unit> function0 = this.$completion;
            if (function0 != null) {
                function0.invoke();
            }
            ViewPager viewPager = this.this$0.viewPager;
            final FastPhotoTransitionView fastPhotoTransitionView = this.this$0;
            ViewCompat.postOnAnimation(viewPager, new Runnable() { // from class: com.cccis.cccone.views.workFile.areas.photos.fastPhoto360.widget.FastPhotoTransitionView$attachPageListener$listener$1$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    fastPhotoTransitionView.viewPager.removeOnPageChangeListener(this);
                }
            });
        }
    }
}
