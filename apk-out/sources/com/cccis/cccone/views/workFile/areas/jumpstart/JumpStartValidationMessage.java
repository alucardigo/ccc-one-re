package com.cccis.cccone.views.workFile.areas.jumpstart;

import io.ktor.http.LinkHeader;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: JumpStartValidator.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\r\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/jumpstart/JumpStartValidationMessage;", "", LinkHeader.Parameters.Title, "", "message", "", "<init>", "(Ljava/lang/String;Ljava/lang/CharSequence;)V", "getTitle", "()Ljava/lang/String;", "getMessage", "()Ljava/lang/CharSequence;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class JumpStartValidationMessage {
    public static final int $stable = 8;
    private final CharSequence message;
    private final String title;

    public static /* synthetic */ JumpStartValidationMessage copy$default(JumpStartValidationMessage jumpStartValidationMessage, String str, CharSequence charSequence, int i, Object obj) {
        if ((i & 1) != 0) {
            str = jumpStartValidationMessage.title;
        }
        if ((i & 2) != 0) {
            charSequence = jumpStartValidationMessage.message;
        }
        return jumpStartValidationMessage.copy(str, charSequence);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final CharSequence getMessage() {
        return this.message;
    }

    public final JumpStartValidationMessage copy(String title, CharSequence message) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(message, "message");
        return new JumpStartValidationMessage(title, message);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof JumpStartValidationMessage)) {
            return false;
        }
        JumpStartValidationMessage jumpStartValidationMessage = (JumpStartValidationMessage) other;
        return Intrinsics.areEqual(this.title, jumpStartValidationMessage.title) && Intrinsics.areEqual(this.message, jumpStartValidationMessage.message);
    }

    public int hashCode() {
        return (this.title.hashCode() * 31) + this.message.hashCode();
    }

    public String toString() {
        return "JumpStartValidationMessage(title=" + this.title + ", message=" + ((Object) this.message) + ")";
    }

    public JumpStartValidationMessage(String title, CharSequence message) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(message, "message");
        this.title = title;
        this.message = message;
    }

    public final CharSequence getMessage() {
        return this.message;
    }

    public final String getTitle() {
        return this.title;
    }
}
