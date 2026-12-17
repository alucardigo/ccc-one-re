package com.cccis.cccone.p002domainobjects;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class WorkFileSopPhase {
    public int sequence;
    public int sopID;
    public int sopPhaseID;
    public SopPhaseType sopPhaseType;
    public String sopPhaseName = "";
    public List<WorkFileSopItem> items = new ArrayList();
}
