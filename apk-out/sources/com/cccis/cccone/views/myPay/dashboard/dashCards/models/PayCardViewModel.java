package com.cccis.cccone.views.myPay.dashboard.dashCards.models;

import io.ktor.http.LinkHeader;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PayCardViewModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/cccis/cccone/views/myPay/dashboard/dashCards/models/PayCardViewModel;", "Lcom/cccis/cccone/views/myPay/dashboard/dashCards/models/IPayCardViewModel;", LinkHeader.Parameters.Title, "", "content", "Lcom/cccis/cccone/views/myPay/dashboard/dashCards/models/PayCardContentViewModel;", "<init>", "(Ljava/lang/String;Lcom/cccis/cccone/views/myPay/dashboard/dashCards/models/PayCardContentViewModel;)V", "getTitle", "()Ljava/lang/String;", "getContent", "()Lcom/cccis/cccone/views/myPay/dashboard/dashCards/models/PayCardContentViewModel;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class PayCardViewModel implements IPayCardViewModel {
    public static final int $stable = 8;
    private final PayCardContentViewModel content;
    private final String title;

    public PayCardViewModel(String title, PayCardContentViewModel content) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(content, "content");
        this.title = title;
        this.content = content;
    }

    @Override // com.cccis.cccone.views.myPay.dashboard.dashCards.models.IPayCardViewModel
    public String getTitle() {
        return this.title;
    }

    public final PayCardContentViewModel getContent() {
        return this.content;
    }
}
