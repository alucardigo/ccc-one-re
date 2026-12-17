package com.cccis.cccone.xrfmobile.services.keyVault;

import kotlin.Metadata;

/* JADX INFO: compiled from: IKeyVaultService.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H&J\u0012\u0010\u0007\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\nÀ\u0006\u0003"}, d2 = {"Lcom/cccis/cccone/xrfmobile/services/keyVault/IKeyVaultService;", "", "writeKey", "", "guid", "", "secret", "readKey", "deleteKey", "", "services"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface IKeyVaultService {
    void deleteKey(String guid);

    String readKey(String guid);

    boolean writeKey(String guid, String secret);
}
