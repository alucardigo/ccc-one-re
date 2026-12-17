package com.cccis.cccone.p002domainobjects;

import com.cccis.framework.core.common.objectmodel.Identifiable;

/* JADX INFO: loaded from: classes6.dex */
public enum AuthenticationErrorSource implements Identifiable<Integer> {
    AUTHENTICATION_ERROR_SOURCE_UNKNOWN(0),
    AUTHENTICATION_ERROR_SOURCE_IDM(1),
    AUTHENTICATION_ERROR_SOURCE_OAM(2);

    private final Integer id;

    AuthenticationErrorSource(Integer num) {
        this.id = num;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.cccis.framework.core.common.objectmodel.Identifiable
    public Integer getId() {
        return this.id;
    }
}
