package com.cccis.framework.core.android.tools;

import com.cccis.framework.core.android.objectModel.Resource;
import kotlin.Metadata;

/* JADX INFO: compiled from: Resolvers.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J(\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u0007H&¨\u0006\tÀ\u0006\u0003"}, d2 = {"Lcom/cccis/framework/core/android/tools/AttachmentResourceResolver;", "", "getResourceForGuid", "Lcom/cccis/framework/core/android/objectModel/Resource;", "guid", "", "thumbnail", "", "optimizeSizeForDisplay", "FrameworkCore"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface AttachmentResourceResolver {
    Resource getResourceForGuid(String guid, boolean thumbnail, boolean optimizeSizeForDisplay);

    /* JADX INFO: compiled from: Resolvers.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
    }

    static /* synthetic */ Resource getResourceForGuid$default(AttachmentResourceResolver attachmentResourceResolver, String str, boolean z, boolean z2, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getResourceForGuid");
        }
        if ((i & 2) != 0) {
            z = true;
        }
        if ((i & 4) != 0) {
            z2 = false;
        }
        return attachmentResourceResolver.getResourceForGuid(str, z, z2);
    }
}
