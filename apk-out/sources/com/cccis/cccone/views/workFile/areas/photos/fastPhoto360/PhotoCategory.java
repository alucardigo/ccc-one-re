package com.cccis.cccone.views.workFile.areas.photos.fastPhoto360;

import com.cccis.cccone.constants.EventNames;
import com.cccis.framework.core.common.analytics.Category;
import kotlin.Metadata;

/* JADX INFO: compiled from: FastPhotoAnalytics.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/photos/fastPhoto360/PhotoCategory;", "Lcom/cccis/framework/core/common/analytics/Category;", "<init>", "()V", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class PhotoCategory extends Category {
    public static final PhotoCategory INSTANCE = new PhotoCategory();
    public static final int $stable = 8;

    private PhotoCategory() {
        super(EventNames.Categories.EVENT_CATEGORY_NAME_PHOTOS);
    }
}
