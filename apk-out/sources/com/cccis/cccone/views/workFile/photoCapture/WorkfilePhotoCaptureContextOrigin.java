package com.cccis.cccone.views.workFile.photoCapture;

import com.cccis.cccone.constants.EventNames;
import com.cccis.framework.core.common.objectmodel.Identifiable;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: WorkfilePhotoCaptureContext.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0010\n\u0002\b\f\n\u0002\u0010\u000e\n\u0000\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0003B\u0011\b\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\r\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0002\u0010\u000eJ\n\u0010\u000f\u001a\u00020\u0010H\u0096\u0080\u0004R\u000e\u0010\u0004\u001a\u00020\u0002X\u0082\u0004¢\u0006\u0002\n\u0000j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\u0011"}, d2 = {"Lcom/cccis/cccone/views/workFile/photoCapture/WorkfilePhotoCaptureContextOrigin;", "Lcom/cccis/framework/core/common/objectmodel/Identifiable;", "", "", "enumVal", "<init>", "(Ljava/lang/String;II)V", "PhotosTabPlaceHolder", "PhotoCard", "PhotosTabAdditional", EventNames.Categories.EVENT_CATEGORY_NAME_MENU, "FastPhoto360", "OverviewTab", "getId", "()Ljava/lang/Integer;", "toString", "", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum WorkfilePhotoCaptureContextOrigin implements Identifiable<Integer> {
    PhotosTabPlaceHolder(1),
    PhotoCard(2),
    PhotosTabAdditional(3),
    Menu(4),
    FastPhoto360(5),
    OverviewTab(6);

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private final int enumVal;

    /* JADX INFO: compiled from: WorkfilePhotoCaptureContext.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[WorkfilePhotoCaptureContextOrigin.values().length];
            try {
                iArr[WorkfilePhotoCaptureContextOrigin.PhotosTabPlaceHolder.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[WorkfilePhotoCaptureContextOrigin.PhotoCard.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[WorkfilePhotoCaptureContextOrigin.PhotosTabAdditional.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[WorkfilePhotoCaptureContextOrigin.Menu.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[WorkfilePhotoCaptureContextOrigin.FastPhoto360.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[WorkfilePhotoCaptureContextOrigin.OverviewTab.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static EnumEntries<WorkfilePhotoCaptureContextOrigin> getEntries() {
        return $ENTRIES;
    }

    WorkfilePhotoCaptureContextOrigin(int i) {
        this.enumVal = i;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.cccis.framework.core.common.objectmodel.Identifiable
    /* JADX INFO: renamed from: getId */
    public Integer getValue() {
        return Integer.valueOf(this.enumVal);
    }

    @Override // java.lang.Enum
    public String toString() {
        switch (WhenMappings.$EnumSwitchMapping$0[ordinal()]) {
            case 1:
                return "Photos tab";
            case 2:
                return "Photos Card";
            case 3:
                return "Additional Photos";
            case 4:
                return EventNames.Categories.EVENT_CATEGORY_NAME_MENU;
            case 5:
                return "Fast Photo 360";
            case 6:
                return "Overview tab";
            default:
                throw new NoWhenBranchMatchedException();
        }
    }
}
