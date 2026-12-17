package com.cccis.cccone.services.applicationMigration.steps;

import com.cccis.cccone.services.applicationMigration.steps.attachmentUpload.v19b18.WorkFileAttachment;
import com.cccis.framework.core.common.api.Tracer;
import java.io.IOException;
import java.io.InputStream;
import java.io.ObjectInputStream;
import java.io.ObjectStreamClass;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: MigrateBackgroundTaskStepController.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0014\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u00072\u0006\u0010\b\u001a\u00020\tH\u0014¨\u0006\n"}, d2 = {"Lcom/cccis/cccone/services/applicationMigration/steps/CustomObjectInputStream;", "Ljava/io/ObjectInputStream;", "stream", "Ljava/io/InputStream;", "<init>", "(Ljava/io/InputStream;)V", "resolveClass", "Ljava/lang/Class;", "desc", "Ljava/io/ObjectStreamClass;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class CustomObjectInputStream extends ObjectInputStream {
    public static final int $stable = 8;

    public CustomObjectInputStream(InputStream inputStream) {
        super(inputStream);
    }

    @Override // java.io.ObjectInputStream
    protected Class<?> resolveClass(ObjectStreamClass desc) throws ClassNotFoundException, IOException {
        Intrinsics.checkNotNullParameter(desc, "desc");
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format("resolveClass for: %s", Arrays.copyOf(new Object[]{desc.getName()}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        Tracer.traceInfo(str, new Object[0]);
        if (StringsKt.equals(desc.getName(), "com.cccis.core.android.tasks.BackgroundTask", true)) {
            if (desc.getSerialVersionUID() == 6648211424068495595L) {
                return BackgroundTask.class;
            }
            if (desc.getSerialVersionUID() == -5651646812794897945L) {
                return com.cccis.cccone.services.applicationMigration.steps.backgroundTask.v1.BackgroundTask.class;
            }
        } else if (StringsKt.equals(desc.getName(), "com.cccis.cccone.services.attachment.tasks.AttachmentUploadBackgroundTask", true)) {
            if (desc.getSerialVersionUID() == 6194361819138204669L) {
                return AttachmentUploadBackgroundTask.class;
            }
            if (desc.getSerialVersionUID() == 5879865703752518243L) {
                return com.cccis.cccone.services.applicationMigration.steps.attachmentUpload.v19b18.AttachmentUploadBackgroundTask.class;
            }
        } else if (StringsKt.equals(desc.getName(), "com.cccis.cccone.domainobjects.WorkfileAttachment", true)) {
            if (desc.getSerialVersionUID() == 2290381148178792244L) {
                return WorkFileAttachment.class;
            }
            if (desc.getSerialVersionUID() == 7460627509560630399L) {
                return com.cccis.cccone.services.applicationMigration.steps.attachmentUpload.v20b1.WorkFileAttachment.class;
            }
        }
        Class<?> clsResolveClass = super.resolveClass(desc);
        Intrinsics.checkNotNullExpressionValue(clsResolveClass, "resolveClass(...)");
        return clsResolveClass;
    }
}
