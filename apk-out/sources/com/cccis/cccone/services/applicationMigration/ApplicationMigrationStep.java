package com.cccis.cccone.services.applicationMigration;

import com.cccis.framework.ui.android.Controller;

/* JADX INFO: loaded from: classes6.dex */
public interface ApplicationMigrationStep extends Controller {
    Integer getTargetVersionCode();

    boolean shouldExecute();
}
