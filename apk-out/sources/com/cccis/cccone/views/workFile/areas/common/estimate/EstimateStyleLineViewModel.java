package com.cccis.cccone.views.workFile.areas.common.estimate;

import androidx.lifecycle.ViewModel;
import com.cccis.cccone.p002domainobjects.EstimateKt;
import com.cccis.cccone.p002domainobjects.EstimateLineItem;
import com.cccis.cccone.p002domainobjects.EstimateLineType;
import com.cccis.cccone.p002domainobjects.EstimateOperationType;
import com.cccis.cccone.p002domainobjects.EstimatePartType;
import com.cccis.cccone.views.workFile.areas.estimate.lines.EstimateLineValueFormatter;
import com.cccis.cccone.views.workFile.areas.estimate.lines.IEstimateLineValueFormatter;
import com.google.firebase.analytics.FirebaseAnalytics;
import io.ktor.sse.ServerSentEventKt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: EstimateStyleLineViewModel.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\u0002\n\u0002\b\u000b\b\u0017\u0018\u0000 +2\u00020\u0001:\u0001+B\u001d\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J \u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001d\u001a\u00020\r2\u0006\u0010\u001e\u001a\u00020\r2\u0006\u0010\u001f\u001a\u00020\rH\u0002J\u001c\u0010 \u001a\u00020!2\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0002J\u001a\u0010\"\u001a\u00020!2\b\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0012\u0010#\u001a\u00020!2\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\u0002J\u0012\u0010$\u001a\u00020!2\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\u0016J-\u0010%\u001a\u00020\u00172\u0006\u0010&\u001a\u00020\t2\b\u0010'\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010(\u001a\u00020\u0017¢\u0006\u0002\u0010)J\u0014\u0010*\u001a\u0004\u0018\u00010\r2\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\u0016R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\"\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\u0010\f\u001a\u0004\u0018\u00010\r@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\"\u0010\u0011\u001a\u0004\u0018\u00010\r2\b\u0010\f\u001a\u0004\u0018\u00010\r@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\"\u0010\u0013\u001a\u0004\u0018\u00010\r2\b\u0010\f\u001a\u0004\u0018\u00010\r@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0010R\"\u0010\u0015\u001a\u0004\u0018\u00010\r2\b\u0010\f\u001a\u0004\u0018\u00010\r@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0010R\u001e\u0010\u0018\u001a\u00020\u00172\u0006\u0010\f\u001a\u00020\u0017@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R$\u0010\u001a\u001a\u00020\u00172\u0006\u0010\f\u001a\u00020\u0017@DX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0019\"\u0004\b\u001b\u0010\u001c¨\u0006,"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/common/estimate/EstimateStyleLineViewModel;", "Landroidx/lifecycle/ViewModel;", "lineItem", "Lcom/cccis/cccone/domainobjects/EstimateLineItem;", "formatter", "Lcom/cccis/cccone/views/workFile/areas/estimate/lines/IEstimateLineValueFormatter;", "<init>", "(Lcom/cccis/cccone/domainobjects/EstimateLineItem;Lcom/cccis/cccone/views/workFile/areas/estimate/lines/IEstimateLineValueFormatter;)V", "type", "Lcom/cccis/cccone/domainobjects/EstimateLineType;", "getType", "()Lcom/cccis/cccone/domainobjects/EstimateLineType;", "value", "", "lineNumber", "getLineNumber", "()Ljava/lang/String;", "note", "getNote", "description", "getDescription", FirebaseAnalytics.Param.QUANTITY, "getQuantity", "", "isFrameSheetLine", "()Z", "isLineClickable", "setLineClickable", "(Z)V", "lineDescription", "partType", "operation", "setupLineDescription", "", "initializeNonGroupHeaderItem", "configureStyles", "configureLineStyle", "shouldUnderline", "lineType", "isModified", "underliningEnabled", "(Lcom/cccis/cccone/domainobjects/EstimateLineType;Ljava/lang/Boolean;ZZ)Z", "buildLineDescription", "Companion", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public class EstimateStyleLineViewModel extends ViewModel {
    private String description;
    private boolean isFrameSheetLine;
    private boolean isLineClickable;
    private String lineNumber;
    private String note;
    private String quantity;
    private final EstimateLineType type;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX WARN: Multi-variable type inference failed */
    public EstimateStyleLineViewModel() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public void configureLineStyle(EstimateLineItem lineItem) {
    }

    public EstimateStyleLineViewModel(EstimateLineItem estimateLineItem, IEstimateLineValueFormatter formatter) {
        String operation;
        Long lineNumber;
        Intrinsics.checkNotNullParameter(formatter, "formatter");
        this.type = EstimateKt.toEstimateLineType(estimateLineItem);
        this.lineNumber = (estimateLineItem == null || (lineNumber = estimateLineItem.getLineNumber()) == null) ? null : String.valueOf(lineNumber.longValue());
        this.note = estimateLineItem != null ? estimateLineItem.getLineNotes() : null;
        setupLineDescription(estimateLineItem, formatter);
        String str = this.description;
        String str2 = "";
        str = str == null ? "" : str;
        String partType = (estimateLineItem == null || (partType = estimateLineItem.getPartType()) == null) ? "" : partType;
        if (estimateLineItem != null && (operation = estimateLineItem.getOperation()) != null) {
            str2 = operation;
        }
        this.isFrameSheetLine = isFrameSheetLine(str, partType, str2);
        this.isLineClickable = this.note != null;
        configureStyles(estimateLineItem);
    }

    public /* synthetic */ EstimateStyleLineViewModel(EstimateLineItem estimateLineItem, EstimateLineValueFormatter estimateLineValueFormatter, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : estimateLineItem, (i & 2) != 0 ? EstimateLineValueFormatter.INSTANCE.create() : estimateLineValueFormatter);
    }

    public final EstimateLineType getType() {
        return this.type;
    }

    public final String getLineNumber() {
        return this.lineNumber;
    }

    public final String getNote() {
        return this.note;
    }

    public final String getDescription() {
        return this.description;
    }

    public final String getQuantity() {
        return this.quantity;
    }

    /* JADX INFO: renamed from: isFrameSheetLine, reason: from getter */
    public final boolean getIsFrameSheetLine() {
        return this.isFrameSheetLine;
    }

    /* JADX INFO: renamed from: isLineClickable, reason: from getter */
    public final boolean getIsLineClickable() {
        return this.isLineClickable;
    }

    protected final void setLineClickable(boolean z) {
        this.isLineClickable = z;
    }

    private final boolean isFrameSheetLine(String lineDescription, String partType, String operation) {
        String lowerCase = lineDescription.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        if (Intrinsics.areEqual(lowerCase, "frame/unibody repair & set up") && Intrinsics.areEqual(partType, EstimatePartType.None.INSTANCE.getId())) {
            return Intrinsics.areEqual(operation, EstimateOperationType.BlankOper.INSTANCE.getId()) || Intrinsics.areEqual(operation, EstimateOperationType.Blank.INSTANCE.getId());
        }
        return false;
    }

    static /* synthetic */ void setupLineDescription$default(EstimateStyleLineViewModel estimateStyleLineViewModel, EstimateLineItem estimateLineItem, IEstimateLineValueFormatter iEstimateLineValueFormatter, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setupLineDescription");
        }
        if ((i & 1) != 0) {
            estimateLineItem = null;
        }
        estimateStyleLineViewModel.setupLineDescription(estimateLineItem, iEstimateLineValueFormatter);
    }

    private final void setupLineDescription(EstimateLineItem lineItem, IEstimateLineValueFormatter formatter) {
        String description;
        if (this.type != EstimateLineType.GroupHeader) {
            initializeNonGroupHeaderItem(lineItem, formatter);
        } else {
            this.description = (lineItem == null || (description = lineItem.getDescription()) == null) ? null : StringsKt.trim((CharSequence) description).toString();
        }
        this.lineNumber = (lineItem != null ? lineItem.getLineNumber() : null) != null ? String.valueOf(lineItem.getLineNumber()) : null;
        String lineNotes = lineItem != null ? lineItem.getLineNotes() : null;
        this.note = lineNotes != null ? StringsKt.trim((CharSequence) lineNotes).toString() : null;
    }

    public void initializeNonGroupHeaderItem(EstimateLineItem lineItem, IEstimateLineValueFormatter formatter) {
        Intrinsics.checkNotNullParameter(formatter, "formatter");
        this.description = buildLineDescription(lineItem);
        if (lineItem != null) {
            Long quantity = lineItem.getQuantity();
            this.quantity = (quantity != null && quantity.longValue() == 0) ? null : String.valueOf(quantity);
        }
    }

    private final void configureStyles(EstimateLineItem lineItem) {
        configureLineStyle(lineItem);
    }

    public final boolean shouldUnderline(EstimateLineType lineType, Boolean isModified, boolean isFrameSheetLine, boolean underliningEnabled) {
        Intrinsics.checkNotNullParameter(lineType, "lineType");
        return (Intrinsics.areEqual((Object) isModified, (Object) true) || lineType == EstimateLineType.Manual || lineType == EstimateLineType.PartCode) && !isFrameSheetLine && underliningEnabled;
    }

    public String buildLineDescription(EstimateLineItem lineItem) {
        if (lineItem == null) {
            return null;
        }
        return INSTANCE.buildLineDescription(lineItem.getDescription(), lineItem.getOperation(), lineItem.getPartType());
    }

    /* JADX INFO: compiled from: EstimateStyleLineViewModel.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J$\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\u0010\u0007\u001a\u0004\u0018\u00010\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u0005¨\u0006\t"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/common/estimate/EstimateStyleLineViewModel$Companion;", "", "<init>", "()V", "buildLineDescription", "", "itemDescription", "operation", "partTypeParam", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [T, java.util.List] */
        /* JADX WARN: Type inference failed for: r1v14, types: [T, java.util.ArrayList] */
        public final String buildLineDescription(String itemDescription, String operation, String partTypeParam) {
            String displayName;
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            objectRef.element = new ArrayList();
            if (itemDescription != null) {
                objectRef.element = new ArrayList(StringsKt.split$default((CharSequence) StringsKt.trim((CharSequence) itemDescription).toString(), new String[]{ServerSentEventKt.SPACE}, false, 0, 6, (Object) null));
            }
            EstimateOperationType estimateOperationTypeCreate = EstimateOperationType.INSTANCE.create(operation);
            EstimatePartType estimatePartTypeCreate = EstimatePartType.INSTANCE.create(partTypeParam);
            if (estimateOperationTypeCreate == null) {
                displayName = "";
            } else {
                displayName = estimateOperationTypeCreate.getDisplayName();
            }
            if (estimatePartTypeCreate != null) {
                String shortName = estimatePartTypeCreate.getShortName();
                if (!StringsKt.isBlank(displayName) && !StringsKt.isBlank(shortName)) {
                    displayName = displayName + ServerSentEventKt.SPACE + shortName;
                } else if (!StringsKt.isBlank(shortName)) {
                    displayName = shortName;
                }
            }
            if (!((Collection) objectRef.element).isEmpty()) {
                String lowerCase = ((String) ((List) objectRef.element).get(0)).toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                if (displayName.length() == 0) {
                    return buildLineDescription$joinedComponents(objectRef);
                }
                if (Intrinsics.areEqual(lowerCase, "rt") || Intrinsics.areEqual(lowerCase, "lt")) {
                    String str = (String) ((List) objectRef.element).get(0);
                    ((List) objectRef.element).remove(0);
                    buildLineDescription$removeOpOrPartIfNeeded(objectRef, estimateOperationTypeCreate, estimatePartTypeCreate);
                    if (!((Collection) objectRef.element).isEmpty()) {
                        return displayName + ServerSentEventKt.SPACE + str + ServerSentEventKt.SPACE + buildLineDescription$joinedComponents(objectRef);
                    }
                    return displayName + ServerSentEventKt.SPACE + str;
                }
                if (buildLineDescription$removeOpOrPartIfNeeded(objectRef, estimateOperationTypeCreate, estimatePartTypeCreate)) {
                    if (!((Collection) objectRef.element).isEmpty()) {
                        return displayName + ServerSentEventKt.SPACE + buildLineDescription$joinedComponents(objectRef);
                    }
                } else {
                    return displayName + ServerSentEventKt.SPACE + buildLineDescription$joinedComponents(objectRef);
                }
            }
            return displayName;
        }

        /* JADX WARN: Code restructure failed: missing block: B:17:0x004f, code lost:
        
            if (kotlin.jvm.internal.Intrinsics.areEqual(r0, r3) != false) goto L18;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        private static final boolean buildLineDescription$removeOpOrPartIfNeeded(kotlin.jvm.internal.Ref.ObjectRef<java.util.List<java.lang.String>> r5, com.cccis.cccone.p002domainobjects.EstimateOperationType r6, com.cccis.cccone.p002domainobjects.EstimatePartType r7) {
            /*
                T r0 = r5.element
                java.util.Collection r0 = (java.util.Collection) r0
                boolean r0 = r0.isEmpty()
                r1 = 0
                if (r0 != 0) goto L5a
                T r0 = r5.element
                java.util.List r0 = (java.util.List) r0
                java.lang.Object r0 = r0.get(r1)
                java.lang.String r0 = (java.lang.String) r0
                java.util.Locale r2 = java.util.Locale.ROOT
                java.lang.String r0 = r0.toLowerCase(r2)
                java.lang.String r2 = "toLowerCase(...)"
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r2)
                r3 = 0
                if (r6 == 0) goto L33
                java.lang.String r6 = r6.getDisplayName()
                if (r6 == 0) goto L33
                java.util.Locale r4 = java.util.Locale.ROOT
                java.lang.String r6 = r6.toLowerCase(r4)
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r6, r2)
                goto L34
            L33:
                r6 = r3
            L34:
                boolean r6 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r6)
                if (r6 != 0) goto L51
                if (r7 == 0) goto L4b
                java.lang.String r6 = r7.getShortName()
                if (r6 == 0) goto L4b
                java.util.Locale r7 = java.util.Locale.ROOT
                java.lang.String r3 = r6.toLowerCase(r7)
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r2)
            L4b:
                boolean r6 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r3)
                if (r6 == 0) goto L5a
            L51:
                T r5 = r5.element
                java.util.List r5 = (java.util.List) r5
                r5.remove(r1)
                r5 = 1
                return r5
            L5a:
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.cccis.cccone.views.workFile.areas.common.estimate.EstimateStyleLineViewModel.Companion.buildLineDescription$removeOpOrPartIfNeeded(kotlin.jvm.internal.Ref$ObjectRef, com.cccis.cccone.domainobjects.EstimateOperationType, com.cccis.cccone.domainobjects.EstimatePartType):boolean");
        }

        private static final String buildLineDescription$joinedComponents(Ref.ObjectRef<List<String>> objectRef) {
            return CollectionsKt.joinToString$default(objectRef.element, ServerSentEventKt.SPACE, null, null, 0, null, null, 62, null);
        }
    }
}
