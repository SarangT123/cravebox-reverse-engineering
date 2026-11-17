package com.google.firebase.components;

import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class DependencyCycleException extends DependencyException {

    /* renamed from: m, reason: collision with root package name */
    private final List f13538m;

    public DependencyCycleException(List list) {
        super("Dependency cycle detected: " + Arrays.toString(list.toArray()));
        this.f13538m = list;
    }
}
