package O1;

import android.content.Context;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
final class W extends SQLiteOpenHelper {

    /* renamed from: o, reason: collision with root package name */
    private static final String f3508o = "INSERT INTO global_log_event_state VALUES (" + System.currentTimeMillis() + ")";

    /* renamed from: p, reason: collision with root package name */
    static int f3509p = 7;

    /* renamed from: q, reason: collision with root package name */
    private static final a f3510q;

    /* renamed from: r, reason: collision with root package name */
    private static final a f3511r;

    /* renamed from: s, reason: collision with root package name */
    private static final a f3512s;

    /* renamed from: t, reason: collision with root package name */
    private static final a f3513t;

    /* renamed from: u, reason: collision with root package name */
    private static final a f3514u;

    /* renamed from: v, reason: collision with root package name */
    private static final a f3515v;

    /* renamed from: w, reason: collision with root package name */
    private static final a f3516w;

    /* renamed from: x, reason: collision with root package name */
    private static final List f3517x;

    /* renamed from: m, reason: collision with root package name */
    private final int f3518m;

    /* renamed from: n, reason: collision with root package name */
    private boolean f3519n;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public interface a {
        void a(SQLiteDatabase sQLiteDatabase);
    }

    static {
        a aVar = new a() { // from class: O1.O
            @Override // O1.W.a
            public final void a(SQLiteDatabase sQLiteDatabase) throws SQLException {
                W.f(sQLiteDatabase);
            }
        };
        f3510q = aVar;
        a aVar2 = new a() { // from class: O1.P
            @Override // O1.W.a
            public final void a(SQLiteDatabase sQLiteDatabase) throws SQLException {
                W.x(sQLiteDatabase);
            }
        };
        f3511r = aVar2;
        a aVar3 = new a() { // from class: O1.Q
            @Override // O1.W.a
            public final void a(SQLiteDatabase sQLiteDatabase) throws SQLException {
                sQLiteDatabase.execSQL("ALTER TABLE events ADD COLUMN payload_encoding TEXT");
            }
        };
        f3512s = aVar3;
        a aVar4 = new a() { // from class: O1.S
            @Override // O1.W.a
            public final void a(SQLiteDatabase sQLiteDatabase) throws SQLException {
                W.y(sQLiteDatabase);
            }
        };
        f3513t = aVar4;
        a aVar5 = new a() { // from class: O1.T
            @Override // O1.W.a
            public final void a(SQLiteDatabase sQLiteDatabase) throws SQLException {
                W.k(sQLiteDatabase);
            }
        };
        f3514u = aVar5;
        a aVar6 = new a() { // from class: O1.U
            @Override // O1.W.a
            public final void a(SQLiteDatabase sQLiteDatabase) throws SQLException {
                sQLiteDatabase.execSQL("ALTER TABLE events ADD COLUMN product_id INTEGER");
            }
        };
        f3515v = aVar6;
        a aVar7 = new a() { // from class: O1.V
            @Override // O1.W.a
            public final void a(SQLiteDatabase sQLiteDatabase) throws SQLException {
                W.h(sQLiteDatabase);
            }
        };
        f3516w = aVar7;
        f3517x = Arrays.asList(aVar, aVar2, aVar3, aVar4, aVar5, aVar6, aVar7);
    }

    W(Context context, String str, int i6) {
        super(context, str, (SQLiteDatabase.CursorFactory) null, i6);
        this.f3519n = false;
        this.f3518m = i6;
    }

    private void D(SQLiteDatabase sQLiteDatabase) {
        if (this.f3519n) {
            return;
        }
        onConfigure(sQLiteDatabase);
    }

    private void F(SQLiteDatabase sQLiteDatabase, int i6) {
        D(sQLiteDatabase);
        M(sQLiteDatabase, 0, i6);
    }

    private void M(SQLiteDatabase sQLiteDatabase, int i6, int i7) {
        List list = f3517x;
        if (i7 <= list.size()) {
            while (i6 < i7) {
                ((a) f3517x.get(i6)).a(sQLiteDatabase);
                i6++;
            }
            return;
        }
        throw new IllegalArgumentException("Migration from " + i6 + " to " + i7 + " was requested, but cannot be performed. Only " + list.size() + " migrations are provided");
    }

    public static /* synthetic */ void f(SQLiteDatabase sQLiteDatabase) throws SQLException {
        sQLiteDatabase.execSQL("CREATE TABLE events (_id INTEGER PRIMARY KEY, context_id INTEGER NOT NULL, transport_name TEXT NOT NULL, timestamp_ms INTEGER NOT NULL, uptime_ms INTEGER NOT NULL, payload BLOB NOT NULL, code INTEGER, num_attempts INTEGER NOT NULL,FOREIGN KEY (context_id) REFERENCES transport_contexts(_id) ON DELETE CASCADE)");
        sQLiteDatabase.execSQL("CREATE TABLE event_metadata (_id INTEGER PRIMARY KEY, event_id INTEGER NOT NULL, name TEXT NOT NULL, value TEXT NOT NULL,FOREIGN KEY (event_id) REFERENCES events(_id) ON DELETE CASCADE)");
        sQLiteDatabase.execSQL("CREATE TABLE transport_contexts (_id INTEGER PRIMARY KEY, backend_name TEXT NOT NULL, priority INTEGER NOT NULL, next_request_ms INTEGER NOT NULL)");
        sQLiteDatabase.execSQL("CREATE INDEX events_backend_id on events(context_id)");
        sQLiteDatabase.execSQL("CREATE UNIQUE INDEX contexts_backend_priority on transport_contexts(backend_name, priority)");
    }

    public static /* synthetic */ void h(SQLiteDatabase sQLiteDatabase) throws SQLException {
        sQLiteDatabase.execSQL("ALTER TABLE events ADD COLUMN pseudonymous_id TEXT");
        sQLiteDatabase.execSQL("ALTER TABLE events ADD COLUMN experiment_ids_clear_blob BLOB");
        sQLiteDatabase.execSQL("ALTER TABLE events ADD COLUMN experiment_ids_encrypted_blob BLOB");
    }

    public static /* synthetic */ void k(SQLiteDatabase sQLiteDatabase) throws SQLException {
        sQLiteDatabase.execSQL("DROP TABLE IF EXISTS log_event_dropped");
        sQLiteDatabase.execSQL("DROP TABLE IF EXISTS global_log_event_state");
        sQLiteDatabase.execSQL("CREATE TABLE log_event_dropped (log_source VARCHAR(45) NOT NULL,reason INTEGER NOT NULL,events_dropped_count BIGINT NOT NULL,PRIMARY KEY(log_source, reason))");
        sQLiteDatabase.execSQL("CREATE TABLE global_log_event_state (last_metrics_upload_ms BIGINT PRIMARY KEY)");
        sQLiteDatabase.execSQL(f3508o);
    }

    public static /* synthetic */ void x(SQLiteDatabase sQLiteDatabase) throws SQLException {
        sQLiteDatabase.execSQL("ALTER TABLE transport_contexts ADD COLUMN extras BLOB");
        sQLiteDatabase.execSQL("CREATE UNIQUE INDEX contexts_backend_priority_extras on transport_contexts(backend_name, priority, extras)");
        sQLiteDatabase.execSQL("DROP INDEX contexts_backend_priority");
    }

    public static /* synthetic */ void y(SQLiteDatabase sQLiteDatabase) throws SQLException {
        sQLiteDatabase.execSQL("ALTER TABLE events ADD COLUMN inline BOOLEAN NOT NULL DEFAULT 1");
        sQLiteDatabase.execSQL("DROP TABLE IF EXISTS event_payloads");
        sQLiteDatabase.execSQL("CREATE TABLE event_payloads (sequence_num INTEGER NOT NULL, event_id INTEGER NOT NULL, bytes BLOB NOT NULL,FOREIGN KEY (event_id) REFERENCES events(_id) ON DELETE CASCADE,PRIMARY KEY (sequence_num, event_id))");
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onConfigure(SQLiteDatabase sQLiteDatabase) {
        this.f3519n = true;
        sQLiteDatabase.rawQuery("PRAGMA busy_timeout=0;", new String[0]).close();
        sQLiteDatabase.setForeignKeyConstraintsEnabled(true);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase sQLiteDatabase) {
        F(sQLiteDatabase, this.f3518m);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onDowngrade(SQLiteDatabase sQLiteDatabase, int i6, int i7) throws SQLException {
        sQLiteDatabase.execSQL("DROP TABLE events");
        sQLiteDatabase.execSQL("DROP TABLE event_metadata");
        sQLiteDatabase.execSQL("DROP TABLE transport_contexts");
        sQLiteDatabase.execSQL("DROP TABLE IF EXISTS event_payloads");
        sQLiteDatabase.execSQL("DROP TABLE IF EXISTS log_event_dropped");
        sQLiteDatabase.execSQL("DROP TABLE IF EXISTS global_log_event_state");
        F(sQLiteDatabase, i7);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onOpen(SQLiteDatabase sQLiteDatabase) {
        D(sQLiteDatabase);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i6, int i7) {
        D(sQLiteDatabase);
        M(sQLiteDatabase, i6, i7);
    }
}
