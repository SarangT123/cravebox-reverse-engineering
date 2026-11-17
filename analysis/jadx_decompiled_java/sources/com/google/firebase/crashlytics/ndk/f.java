package com.google.firebase.crashlytics.ndk;

import Z2.F;
import java.io.File;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
final class f {

    /* renamed from: a, reason: collision with root package name */
    public final c f13613a;

    /* renamed from: b, reason: collision with root package name */
    public final File f13614b;

    /* renamed from: c, reason: collision with root package name */
    public final File f13615c;

    /* renamed from: d, reason: collision with root package name */
    public final File f13616d;

    /* renamed from: e, reason: collision with root package name */
    public final File f13617e;

    /* renamed from: f, reason: collision with root package name */
    public final File f13618f;

    /* renamed from: g, reason: collision with root package name */
    public final File f13619g;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static final class b {

        /* renamed from: a, reason: collision with root package name */
        private c f13620a;

        /* renamed from: b, reason: collision with root package name */
        private File f13621b;

        /* renamed from: c, reason: collision with root package name */
        private File f13622c;

        /* renamed from: d, reason: collision with root package name */
        private File f13623d;

        /* renamed from: e, reason: collision with root package name */
        private File f13624e;

        /* renamed from: f, reason: collision with root package name */
        private File f13625f;

        /* renamed from: g, reason: collision with root package name */
        private File f13626g;

        b() {
        }

        b h(File file) {
            this.f13624e = file;
            return this;
        }

        f i() {
            return new f(this);
        }

        b j(File file) {
            this.f13625f = file;
            return this;
        }

        b k(File file) {
            this.f13622c = file;
            return this;
        }

        b l(c cVar) {
            this.f13620a = cVar;
            return this;
        }

        b m(File file) {
            this.f13626g = file;
            return this;
        }

        b n(File file) {
            this.f13623d = file;
            return this;
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static final class c {

        /* renamed from: a, reason: collision with root package name */
        public final File f13627a;

        /* renamed from: b, reason: collision with root package name */
        public final F.a f13628b;

        c(File file, F.a aVar) {
            this.f13627a = file;
            this.f13628b = aVar;
        }

        boolean a() {
            File file = this.f13627a;
            return (file != null && file.exists()) || this.f13628b != null;
        }
    }

    private f(b bVar) {
        this.f13613a = bVar.f13620a;
        this.f13614b = bVar.f13621b;
        this.f13615c = bVar.f13622c;
        this.f13616d = bVar.f13623d;
        this.f13617e = bVar.f13624e;
        this.f13618f = bVar.f13625f;
        this.f13619g = bVar.f13626g;
    }
}
