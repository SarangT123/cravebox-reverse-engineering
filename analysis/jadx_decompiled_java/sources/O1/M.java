package O1;

import G1.i;
import J1.a;
import J1.c;
import P1.a;
import android.content.ContentValues;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteDatabaseLockedException;
import android.os.SystemClock;
import android.util.Base64;
import com.facebook.react.devsupport.StackTraceHelper;
import com.google.android.datatransport.runtime.synchronization.SynchronizationException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import javax.inject.Provider;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class M implements InterfaceC0354d, P1.a, InterfaceC0353c {

    /* renamed from: r, reason: collision with root package name */
    private static final E1.c f3495r = E1.c.b("proto");

    /* renamed from: m, reason: collision with root package name */
    private final W f3496m;

    /* renamed from: n, reason: collision with root package name */
    private final Q1.a f3497n;

    /* renamed from: o, reason: collision with root package name */
    private final Q1.a f3498o;

    /* renamed from: p, reason: collision with root package name */
    private final AbstractC0355e f3499p;

    /* renamed from: q, reason: collision with root package name */
    private final Provider f3500q;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    interface b {
        Object apply(Object obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static class c {

        /* renamed from: a, reason: collision with root package name */
        final String f3501a;

        /* renamed from: b, reason: collision with root package name */
        final String f3502b;

        private c(String str, String str2) {
            this.f3501a = str;
            this.f3502b = str2;
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    interface d {
        Object a();
    }

    M(Q1.a aVar, Q1.a aVar2, AbstractC0355e abstractC0355e, W w6, Provider provider) {
        this.f3496m = w6;
        this.f3497n = aVar;
        this.f3498o = aVar2;
        this.f3499p = abstractC0355e;
        this.f3500q = provider;
    }

    public static /* synthetic */ Long A0(Cursor cursor) {
        if (cursor.moveToNext()) {
            return Long.valueOf(cursor.getLong(0));
        }
        return 0L;
    }

    public static /* synthetic */ J1.f B0(final long j6, SQLiteDatabase sQLiteDatabase) {
        return (J1.f) X0(sQLiteDatabase.rawQuery("SELECT last_metrics_upload_ms FROM global_log_event_state LIMIT 1", new String[0]), new b() { // from class: O1.D
            @Override // O1.M.b
            public final Object apply(Object obj) {
                return M.t(j6, (Cursor) obj);
            }
        });
    }

    private c.b C0(int i6) {
        c.b bVar = c.b.REASON_UNKNOWN;
        if (i6 == bVar.c()) {
            return bVar;
        }
        c.b bVar2 = c.b.MESSAGE_TOO_OLD;
        if (i6 == bVar2.c()) {
            return bVar2;
        }
        c.b bVar3 = c.b.CACHE_FULL;
        if (i6 == bVar3.c()) {
            return bVar3;
        }
        c.b bVar4 = c.b.PAYLOAD_TOO_BIG;
        if (i6 == bVar4.c()) {
            return bVar4;
        }
        c.b bVar5 = c.b.MAX_RETRIES_REACHED;
        if (i6 == bVar5.c()) {
            return bVar5;
        }
        c.b bVar6 = c.b.INVALID_PAYLOD;
        if (i6 == bVar6.c()) {
            return bVar6;
        }
        c.b bVar7 = c.b.SERVER_ERROR;
        if (i6 == bVar7.c()) {
            return bVar7;
        }
        K1.a.b("SQLiteEventStore", "%n is not valid. No matched LogEventDropped-Reason found. Treated it as REASON_UNKNOWN", Integer.valueOf(i6));
        return bVar;
    }

    public static /* synthetic */ Object D(M m6, Cursor cursor) {
        m6.getClass();
        while (cursor.moveToNext()) {
            m6.h(cursor.getInt(0), c.b.MAX_RETRIES_REACHED, cursor.getString(1));
        }
        return null;
    }

    private void D0(final SQLiteDatabase sQLiteDatabase) {
        U0(new d() { // from class: O1.l
            @Override // O1.M.d
            public final Object a() {
                return M.h0(sQLiteDatabase);
            }
        }, new b() { // from class: O1.w
            @Override // O1.M.b
            public final Object apply(Object obj) {
                return M.j0((Throwable) obj);
            }
        });
    }

    private long E0(SQLiteDatabase sQLiteDatabase, G1.p pVar) {
        Long lL0 = L0(sQLiteDatabase, pVar);
        if (lL0 != null) {
            return lL0.longValue();
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("backend_name", pVar.b());
        contentValues.put("priority", Integer.valueOf(R1.a.a(pVar.d())));
        contentValues.put("next_request_ms", (Integer) 0);
        if (pVar.c() != null) {
            contentValues.put("extras", Base64.encodeToString(pVar.c(), 0));
        }
        return sQLiteDatabase.insert("transport_contexts", null, contentValues);
    }

    public static /* synthetic */ SQLiteDatabase F(Throwable th) {
        throw new SynchronizationException("Timed out while trying to open db.", th);
    }

    private J1.b H0() {
        return J1.b.b().b(J1.e.c().b(F0()).c(AbstractC0355e.f3536a.f()).a()).a();
    }

    private long I0() {
        return G0().compileStatement("PRAGMA page_count").simpleQueryForLong();
    }

    private long J0() {
        return G0().compileStatement("PRAGMA page_size").simpleQueryForLong();
    }

    private J1.f K0() {
        final long jA = this.f3497n.a();
        return (J1.f) M0(new b() { // from class: O1.C
            @Override // O1.M.b
            public final Object apply(Object obj) {
                return M.B0(jA, (SQLiteDatabase) obj);
            }
        });
    }

    private Long L0(SQLiteDatabase sQLiteDatabase, G1.p pVar) {
        StringBuilder sb = new StringBuilder("backend_name = ? and priority = ?");
        ArrayList arrayList = new ArrayList(Arrays.asList(pVar.b(), String.valueOf(R1.a.a(pVar.d()))));
        if (pVar.c() != null) {
            sb.append(" and extras = ?");
            arrayList.add(Base64.encodeToString(pVar.c(), 0));
        } else {
            sb.append(" and extras is null");
        }
        return (Long) X0(sQLiteDatabase.query("transport_contexts", new String[]{"_id"}, sb.toString(), (String[]) arrayList.toArray(new String[0]), null, null, null), new b() { // from class: O1.x
            @Override // O1.M.b
            public final Object apply(Object obj) {
                return M.i0((Cursor) obj);
            }
        });
    }

    public static /* synthetic */ Object M(M m6, Cursor cursor) {
        m6.getClass();
        while (cursor.moveToNext()) {
            m6.h(cursor.getInt(0), c.b.MESSAGE_TOO_OLD, cursor.getString(1));
        }
        return null;
    }

    private boolean N0() {
        return I0() * J0() >= this.f3499p.f();
    }

    private List O0(List list, Map map) {
        ListIterator listIterator = list.listIterator();
        while (listIterator.hasNext()) {
            AbstractC0361k abstractC0361k = (AbstractC0361k) listIterator.next();
            if (map.containsKey(Long.valueOf(abstractC0361k.c()))) {
                i.a aVarP = abstractC0361k.b().p();
                for (c cVar : (Set) map.get(Long.valueOf(abstractC0361k.c()))) {
                    aVarP.c(cVar.f3501a, cVar.f3502b);
                }
                listIterator.set(AbstractC0361k.a(abstractC0361k.c(), abstractC0361k.d(), aVarP.d()));
            }
        }
        return list;
    }

    private List P0(SQLiteDatabase sQLiteDatabase, final G1.p pVar, int i6) {
        final ArrayList arrayList = new ArrayList();
        Long lL0 = L0(sQLiteDatabase, pVar);
        if (lL0 == null) {
            return arrayList;
        }
        X0(sQLiteDatabase.query("events", new String[]{"_id", "transport_name", "timestamp_ms", "uptime_ms", "payload_encoding", "payload", "code", "inline", "product_id", "pseudonymous_id", "experiment_ids_clear_blob", "experiment_ids_encrypted_blob"}, "context_id = ?", new String[]{lL0.toString()}, null, null, null, String.valueOf(i6)), new b() { // from class: O1.v
            @Override // O1.M.b
            public final Object apply(Object obj) {
                return M.x0(this.f3559a, arrayList, pVar, (Cursor) obj);
            }
        });
        return arrayList;
    }

    private Map Q0(SQLiteDatabase sQLiteDatabase, List list) {
        final HashMap map = new HashMap();
        StringBuilder sb = new StringBuilder("event_id IN (");
        for (int i6 = 0; i6 < list.size(); i6++) {
            sb.append(((AbstractC0361k) list.get(i6)).c());
            if (i6 < list.size() - 1) {
                sb.append(',');
            }
        }
        sb.append(')');
        X0(sQLiteDatabase.query("event_metadata", new String[]{"event_id", StackTraceHelper.NAME_KEY, "value"}, sb.toString(), null, null, null, null), new b() { // from class: O1.z
            @Override // O1.M.b
            public final Object apply(Object obj) {
                return M.p0(map, (Cursor) obj);
            }
        });
        return map;
    }

    public static /* synthetic */ Object R(final M m6, String str, String str2, SQLiteDatabase sQLiteDatabase) {
        m6.getClass();
        sQLiteDatabase.compileStatement(str).execute();
        X0(sQLiteDatabase.rawQuery(str2, null), new b() { // from class: O1.u
            @Override // O1.M.b
            public final Object apply(Object obj) {
                return M.D(this.f3558a, (Cursor) obj);
            }
        });
        sQLiteDatabase.compileStatement("DELETE FROM events WHERE num_attempts >= 16").execute();
        return null;
    }

    private static byte[] R0(String str) {
        if (str == null) {
            return null;
        }
        return Base64.decode(str, 0);
    }

    private void S0(a.C0057a c0057a, Map map) {
        for (Map.Entry entry : map.entrySet()) {
            c0057a.a(J1.d.c().c((String) entry.getKey()).b((List) entry.getValue()).a());
        }
    }

    public static /* synthetic */ Boolean T(M m6, G1.p pVar, SQLiteDatabase sQLiteDatabase) {
        Long lL0 = m6.L0(sQLiteDatabase, pVar);
        return lL0 == null ? Boolean.FALSE : (Boolean) X0(m6.G0().rawQuery("SELECT 1 FROM events WHERE context_id = ? LIMIT 1", new String[]{lL0.toString()}), new b() { // from class: O1.t
            @Override // O1.M.b
            public final Object apply(Object obj) {
                return Boolean.valueOf(((Cursor) obj).moveToNext());
            }
        });
    }

    private byte[] T0(long j6) {
        return (byte[]) X0(G0().query("event_payloads", new String[]{"bytes"}, "event_id = ?", new String[]{String.valueOf(j6)}, null, null, "sequence_num"), new b() { // from class: O1.B
            @Override // O1.M.b
            public final Object apply(Object obj) {
                return M.W((Cursor) obj);
            }
        });
    }

    private Object U0(d dVar, b bVar) {
        long jA = this.f3498o.a();
        while (true) {
            try {
                return dVar.a();
            } catch (SQLiteDatabaseLockedException e6) {
                if (this.f3498o.a() >= this.f3499p.b() + jA) {
                    return bVar.apply(e6);
                }
                SystemClock.sleep(50L);
            }
        }
    }

    public static /* synthetic */ Object V(long j6, G1.p pVar, SQLiteDatabase sQLiteDatabase) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("next_request_ms", Long.valueOf(j6));
        if (sQLiteDatabase.update("transport_contexts", contentValues, "backend_name = ? and priority = ?", new String[]{pVar.b(), String.valueOf(R1.a.a(pVar.d()))}) < 1) {
            contentValues.put("backend_name", pVar.b());
            contentValues.put("priority", Integer.valueOf(R1.a.a(pVar.d())));
            sQLiteDatabase.insert("transport_contexts", null, contentValues);
        }
        return null;
    }

    private static E1.c V0(String str) {
        return str == null ? f3495r : E1.c.b(str);
    }

    public static /* synthetic */ byte[] W(Cursor cursor) {
        ArrayList arrayList = new ArrayList();
        int length = 0;
        while (cursor.moveToNext()) {
            byte[] blob = cursor.getBlob(0);
            arrayList.add(blob);
            length += blob.length;
        }
        byte[] bArr = new byte[length];
        int length2 = 0;
        for (int i6 = 0; i6 < arrayList.size(); i6++) {
            byte[] bArr2 = (byte[]) arrayList.get(i6);
            System.arraycopy(bArr2, 0, bArr, length2, bArr2.length);
            length2 += bArr2.length;
        }
        return bArr;
    }

    private static String W0(Iterable iterable) {
        StringBuilder sb = new StringBuilder("(");
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            sb.append(((AbstractC0361k) it.next()).c());
            if (it.hasNext()) {
                sb.append(',');
            }
        }
        sb.append(')');
        return sb.toString();
    }

    static Object X0(Cursor cursor, b bVar) {
        try {
            return bVar.apply(cursor);
        } finally {
            cursor.close();
        }
    }

    public static /* synthetic */ List Y(SQLiteDatabase sQLiteDatabase) {
        return (List) X0(sQLiteDatabase.rawQuery("SELECT distinct t._id, t.backend_name, t.priority, t.extras FROM transport_contexts AS t, events AS e WHERE e.context_id = t._id", new String[0]), new b() { // from class: O1.J
            @Override // O1.M.b
            public final Object apply(Object obj) {
                return M.y((Cursor) obj);
            }
        });
    }

    public static /* synthetic */ J1.a Z(M m6, Map map, a.C0057a c0057a, Cursor cursor) {
        m6.getClass();
        while (cursor.moveToNext()) {
            String string = cursor.getString(0);
            c.b bVarC0 = m6.C0(cursor.getInt(1));
            long j6 = cursor.getLong(2);
            if (!map.containsKey(string)) {
                map.put(string, new ArrayList());
            }
            ((List) map.get(string)).add(J1.c.c().c(bVarC0).b(j6).a());
        }
        m6.S0(c0057a, map);
        return c0057a.e(m6.K0()).d(m6.H0()).c((String) m6.f3500q.get()).b();
    }

    public static /* synthetic */ Long g0(M m6, G1.i iVar, G1.p pVar, SQLiteDatabase sQLiteDatabase) {
        if (m6.N0()) {
            m6.h(1L, c.b.CACHE_FULL, iVar.n());
            return -1L;
        }
        long jE0 = m6.E0(sQLiteDatabase, pVar);
        int iE = m6.f3499p.e();
        byte[] bArrA = iVar.e().a();
        boolean z6 = bArrA.length <= iE;
        ContentValues contentValues = new ContentValues();
        contentValues.put("context_id", Long.valueOf(jE0));
        contentValues.put("transport_name", iVar.n());
        contentValues.put("timestamp_ms", Long.valueOf(iVar.f()));
        contentValues.put("uptime_ms", Long.valueOf(iVar.o()));
        contentValues.put("payload_encoding", iVar.e().b().a());
        contentValues.put("code", iVar.d());
        contentValues.put("num_attempts", (Integer) 0);
        contentValues.put("inline", Boolean.valueOf(z6));
        contentValues.put("payload", z6 ? bArrA : new byte[0]);
        contentValues.put("product_id", iVar.l());
        contentValues.put("pseudonymous_id", iVar.m());
        contentValues.put("experiment_ids_clear_blob", iVar.g());
        contentValues.put("experiment_ids_encrypted_blob", iVar.h());
        long jInsert = sQLiteDatabase.insert("events", null, contentValues);
        if (!z6) {
            int iCeil = (int) Math.ceil(bArrA.length / iE);
            for (int i6 = 1; i6 <= iCeil; i6++) {
                byte[] bArrCopyOfRange = Arrays.copyOfRange(bArrA, (i6 - 1) * iE, Math.min(i6 * iE, bArrA.length));
                ContentValues contentValues2 = new ContentValues();
                contentValues2.put("event_id", Long.valueOf(jInsert));
                contentValues2.put("sequence_num", Integer.valueOf(i6));
                contentValues2.put("bytes", bArrCopyOfRange);
                sQLiteDatabase.insert("event_payloads", null, contentValues2);
            }
        }
        for (Map.Entry entry : iVar.k().entrySet()) {
            ContentValues contentValues3 = new ContentValues();
            contentValues3.put("event_id", Long.valueOf(jInsert));
            contentValues3.put(StackTraceHelper.NAME_KEY, (String) entry.getKey());
            contentValues3.put("value", (String) entry.getValue());
            sQLiteDatabase.insert("event_metadata", null, contentValues3);
        }
        return Long.valueOf(jInsert);
    }

    public static /* synthetic */ Object h0(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.beginTransaction();
        return null;
    }

    public static /* synthetic */ Long i0(Cursor cursor) {
        if (cursor.moveToNext()) {
            return Long.valueOf(cursor.getLong(0));
        }
        return null;
    }

    public static /* synthetic */ Object j0(Throwable th) {
        throw new SynchronizationException("Timed out while trying to acquire the lock.", th);
    }

    public static /* synthetic */ Object n0(String str, c.b bVar, long j6, SQLiteDatabase sQLiteDatabase) throws SQLException {
        if (((Boolean) X0(sQLiteDatabase.rawQuery("SELECT 1 FROM log_event_dropped WHERE log_source = ? AND reason = ?", new String[]{str, Integer.toString(bVar.c())}), new b() { // from class: O1.y
            @Override // O1.M.b
            public final Object apply(Object obj) {
                return Boolean.valueOf(((Cursor) obj).getCount() > 0);
            }
        })).booleanValue()) {
            sQLiteDatabase.execSQL("UPDATE log_event_dropped SET events_dropped_count = events_dropped_count + " + j6 + " WHERE log_source = ? AND reason = ?", new String[]{str, Integer.toString(bVar.c())});
            return null;
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("log_source", str);
        contentValues.put("reason", Integer.valueOf(bVar.c()));
        contentValues.put("events_dropped_count", Long.valueOf(j6));
        sQLiteDatabase.insert("log_event_dropped", null, contentValues);
        return null;
    }

    public static /* synthetic */ Object p0(Map map, Cursor cursor) {
        while (true) {
            if (!cursor.moveToNext()) {
                return null;
            }
            long j6 = cursor.getLong(0);
            Set hashSet = (Set) map.get(Long.valueOf(j6));
            if (hashSet == null) {
                hashSet = new HashSet();
                map.put(Long.valueOf(j6), hashSet);
            }
            hashSet.add(new c(cursor.getString(1), cursor.getString(2)));
        }
    }

    public static /* synthetic */ J1.f t(long j6, Cursor cursor) {
        cursor.moveToNext();
        return J1.f.c().c(cursor.getLong(0)).b(j6).a();
    }

    public static /* synthetic */ Integer w0(final M m6, long j6, SQLiteDatabase sQLiteDatabase) {
        m6.getClass();
        String[] strArr = {String.valueOf(j6)};
        X0(sQLiteDatabase.rawQuery("SELECT COUNT(*), transport_name FROM events WHERE timestamp_ms < ? GROUP BY transport_name", strArr), new b() { // from class: O1.r
            @Override // O1.M.b
            public final Object apply(Object obj) {
                return M.M(this.f3553a, (Cursor) obj);
            }
        });
        return Integer.valueOf(sQLiteDatabase.delete("events", "timestamp_ms < ?", strArr));
    }

    public static /* synthetic */ List x(M m6, G1.p pVar, SQLiteDatabase sQLiteDatabase) {
        List listP0 = m6.P0(sQLiteDatabase, pVar, m6.f3499p.d());
        for (E1.f fVar : E1.f.values()) {
            if (fVar != pVar.d()) {
                int iD = m6.f3499p.d() - listP0.size();
                if (iD <= 0) {
                    break;
                }
                listP0.addAll(m6.P0(sQLiteDatabase, pVar.f(fVar), iD));
            }
        }
        return m6.O0(listP0, m6.Q0(sQLiteDatabase, listP0));
    }

    public static /* synthetic */ Object x0(M m6, List list, G1.p pVar, Cursor cursor) {
        m6.getClass();
        while (cursor.moveToNext()) {
            long j6 = cursor.getLong(0);
            boolean z6 = cursor.getInt(7) != 0;
            i.a aVarO = G1.i.a().n(cursor.getString(1)).i(cursor.getLong(2)).o(cursor.getLong(3));
            if (z6) {
                aVarO.h(new G1.h(V0(cursor.getString(4)), cursor.getBlob(5)));
            } else {
                aVarO.h(new G1.h(V0(cursor.getString(4)), m6.T0(j6)));
            }
            if (!cursor.isNull(6)) {
                aVarO.g(Integer.valueOf(cursor.getInt(6)));
            }
            if (!cursor.isNull(8)) {
                aVarO.l(Integer.valueOf(cursor.getInt(8)));
            }
            if (!cursor.isNull(9)) {
                aVarO.m(cursor.getString(9));
            }
            if (!cursor.isNull(10)) {
                aVarO.j(cursor.getBlob(10));
            }
            if (!cursor.isNull(11)) {
                aVarO.k(cursor.getBlob(11));
            }
            list.add(AbstractC0361k.a(j6, pVar, aVarO.d()));
        }
        return null;
    }

    public static /* synthetic */ List y(Cursor cursor) {
        ArrayList arrayList = new ArrayList();
        while (cursor.moveToNext()) {
            arrayList.add(G1.p.a().b(cursor.getString(1)).d(R1.a.b(cursor.getInt(2))).c(R0(cursor.getString(3))).a());
        }
        return arrayList;
    }

    public static /* synthetic */ Object y0(M m6, SQLiteDatabase sQLiteDatabase) {
        m6.getClass();
        sQLiteDatabase.compileStatement("DELETE FROM log_event_dropped").execute();
        sQLiteDatabase.compileStatement("UPDATE global_log_event_state SET last_metrics_upload_ms=" + m6.f3497n.a()).execute();
        return null;
    }

    public static /* synthetic */ J1.a z0(final M m6, String str, final Map map, final a.C0057a c0057a, SQLiteDatabase sQLiteDatabase) {
        m6.getClass();
        return (J1.a) X0(sQLiteDatabase.rawQuery(str, new String[0]), new b() { // from class: O1.A
            @Override // O1.M.b
            public final Object apply(Object obj) {
                return M.Z(this.f3482a, map, c0057a, (Cursor) obj);
            }
        });
    }

    long F0() {
        return I0() * J0();
    }

    SQLiteDatabase G0() {
        final W w6 = this.f3496m;
        Objects.requireNonNull(w6);
        return (SQLiteDatabase) U0(new d() { // from class: O1.E
            @Override // O1.M.d
            public final Object a() {
                return w6.getWritableDatabase();
            }
        }, new b() { // from class: O1.F
            @Override // O1.M.b
            public final Object apply(Object obj) {
                return M.F((Throwable) obj);
            }
        });
    }

    @Override // O1.InterfaceC0354d
    public Iterable I(final G1.p pVar) {
        return (Iterable) M0(new b() { // from class: O1.L
            @Override // O1.M.b
            public final Object apply(Object obj) {
                return M.x(this.f3493a, pVar, (SQLiteDatabase) obj);
            }
        });
    }

    Object M0(b bVar) {
        SQLiteDatabase sQLiteDatabaseG0 = G0();
        sQLiteDatabaseG0.beginTransaction();
        try {
            Object objApply = bVar.apply(sQLiteDatabaseG0);
            sQLiteDatabaseG0.setTransactionSuccessful();
            return objApply;
        } finally {
            sQLiteDatabaseG0.endTransaction();
        }
    }

    @Override // O1.InterfaceC0354d
    public long X(G1.p pVar) {
        return ((Long) X0(G0().rawQuery("SELECT next_request_ms FROM transport_contexts WHERE backend_name = ? and priority = ?", new String[]{pVar.b(), String.valueOf(R1.a.a(pVar.d()))}), new b() { // from class: O1.H
            @Override // O1.M.b
            public final Object apply(Object obj) {
                return M.A0((Cursor) obj);
            }
        })).longValue();
    }

    @Override // O1.InterfaceC0354d
    public int a() {
        final long jA = this.f3497n.a() - this.f3499p.c();
        return ((Integer) M0(new b() { // from class: O1.I
            @Override // O1.M.b
            public final Object apply(Object obj) {
                return M.w0(this.f3488a, jA, (SQLiteDatabase) obj);
            }
        })).intValue();
    }

    @Override // O1.InterfaceC0354d
    public boolean b0(final G1.p pVar) {
        return ((Boolean) M0(new b() { // from class: O1.n
            @Override // O1.M.b
            public final Object apply(Object obj) {
                return M.T(this.f3545a, pVar, (SQLiteDatabase) obj);
            }
        })).booleanValue();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f3496m.close();
    }

    @Override // O1.InterfaceC0354d
    public void d0(final G1.p pVar, final long j6) {
        M0(new b() { // from class: O1.o
            @Override // O1.M.b
            public final Object apply(Object obj) {
                return M.V(j6, pVar, (SQLiteDatabase) obj);
            }
        });
    }

    @Override // P1.a
    public Object f(a.InterfaceC0075a interfaceC0075a) {
        SQLiteDatabase sQLiteDatabaseG0 = G0();
        D0(sQLiteDatabaseG0);
        try {
            Object objExecute = interfaceC0075a.execute();
            sQLiteDatabaseG0.setTransactionSuccessful();
            return objExecute;
        } finally {
            sQLiteDatabaseG0.endTransaction();
        }
    }

    @Override // O1.InterfaceC0354d
    public AbstractC0361k f0(final G1.p pVar, final G1.i iVar) {
        K1.a.c("SQLiteEventStore", "Storing event with priority=%s, name=%s for destination %s", pVar.d(), iVar.n(), pVar.b());
        long jLongValue = ((Long) M0(new b() { // from class: O1.m
            @Override // O1.M.b
            public final Object apply(Object obj) {
                return M.g0(this.f3542a, iVar, pVar, (SQLiteDatabase) obj);
            }
        })).longValue();
        if (jLongValue < 1) {
            return null;
        }
        return AbstractC0361k.a(jLongValue, pVar, iVar);
    }

    @Override // O1.InterfaceC0353c
    public void h(final long j6, final c.b bVar, final String str) {
        M0(new b() { // from class: O1.q
            @Override // O1.M.b
            public final Object apply(Object obj) {
                return M.n0(str, bVar, j6, (SQLiteDatabase) obj);
            }
        });
    }

    @Override // O1.InterfaceC0353c
    public void i() {
        M0(new b() { // from class: O1.p
            @Override // O1.M.b
            public final Object apply(Object obj) {
                return M.y0(this.f3549a, (SQLiteDatabase) obj);
            }
        });
    }

    @Override // O1.InterfaceC0354d
    public void j(Iterable iterable) {
        if (iterable.iterator().hasNext()) {
            G0().compileStatement("DELETE FROM events WHERE _id in " + W0(iterable)).execute();
        }
    }

    @Override // O1.InterfaceC0353c
    public J1.a k() {
        final a.C0057a c0057aE = J1.a.e();
        final HashMap map = new HashMap();
        final String str = "SELECT log_source, reason, events_dropped_count FROM log_event_dropped";
        return (J1.a) M0(new b() { // from class: O1.s
            @Override // O1.M.b
            public final Object apply(Object obj) {
                return M.z0(this.f3554a, str, map, c0057aE, (SQLiteDatabase) obj);
            }
        });
    }

    @Override // O1.InterfaceC0354d
    public void m0(Iterable iterable) {
        if (iterable.iterator().hasNext()) {
            final String str = "UPDATE events SET num_attempts = num_attempts + 1 WHERE _id in " + W0(iterable);
            final String str2 = "SELECT COUNT(*), transport_name FROM events WHERE num_attempts >= 16 GROUP BY transport_name";
            M0(new b() { // from class: O1.K
                @Override // O1.M.b
                public final Object apply(Object obj) {
                    return M.R(this.f3490a, str, str2, (SQLiteDatabase) obj);
                }
            });
        }
    }

    @Override // O1.InterfaceC0354d
    public Iterable s() {
        return (Iterable) M0(new b() { // from class: O1.G
            @Override // O1.M.b
            public final Object apply(Object obj) {
                return M.Y((SQLiteDatabase) obj);
            }
        });
    }
}
