package com.google.android.gms.measurement.internal;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.text.TextUtils;
import android.util.Pair;
import cm.aptoide.pt.DeepLinkIntentReceiver;
import cm.aptoide.pt.reviews.RateAndReviewsFragment;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.internal.measurement.zzbj;
import com.google.android.gms.internal.measurement.zzbr;
import com.google.android.gms.internal.measurement.zzfd;
import com.google.android.gms.internal.measurement.zzky;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* compiled from: com.google.android.gms:play-services-measurement@@17.2.0 */
/* loaded from: classes2.dex */
final class c extends f7 {

    /* renamed from: d, reason: collision with root package name */
    private static final String[] f17712d = {"last_bundled_timestamp", "ALTER TABLE events ADD COLUMN last_bundled_timestamp INTEGER;", "last_bundled_day", "ALTER TABLE events ADD COLUMN last_bundled_day INTEGER;", "last_sampled_complex_event_id", "ALTER TABLE events ADD COLUMN last_sampled_complex_event_id INTEGER;", "last_sampling_rate", "ALTER TABLE events ADD COLUMN last_sampling_rate INTEGER;", "last_exempt_from_sampling", "ALTER TABLE events ADD COLUMN last_exempt_from_sampling INTEGER;", "current_session_count", "ALTER TABLE events ADD COLUMN current_session_count INTEGER;"};

    /* renamed from: e, reason: collision with root package name */
    private static final String[] f17713e = {"origin", "ALTER TABLE user_attributes ADD COLUMN origin TEXT;"};

    /* renamed from: f, reason: collision with root package name */
    private static final String[] f17714f = {"app_version", "ALTER TABLE apps ADD COLUMN app_version TEXT;", "app_store", "ALTER TABLE apps ADD COLUMN app_store TEXT;", "gmp_version", "ALTER TABLE apps ADD COLUMN gmp_version INTEGER;", "dev_cert_hash", "ALTER TABLE apps ADD COLUMN dev_cert_hash INTEGER;", "measurement_enabled", "ALTER TABLE apps ADD COLUMN measurement_enabled INTEGER;", "last_bundle_start_timestamp", "ALTER TABLE apps ADD COLUMN last_bundle_start_timestamp INTEGER;", "day", "ALTER TABLE apps ADD COLUMN day INTEGER;", "daily_public_events_count", "ALTER TABLE apps ADD COLUMN daily_public_events_count INTEGER;", "daily_events_count", "ALTER TABLE apps ADD COLUMN daily_events_count INTEGER;", "daily_conversions_count", "ALTER TABLE apps ADD COLUMN daily_conversions_count INTEGER;", "remote_config", "ALTER TABLE apps ADD COLUMN remote_config BLOB;", "config_fetched_time", "ALTER TABLE apps ADD COLUMN config_fetched_time INTEGER;", "failed_config_fetch_time", "ALTER TABLE apps ADD COLUMN failed_config_fetch_time INTEGER;", "app_version_int", "ALTER TABLE apps ADD COLUMN app_version_int INTEGER;", "firebase_instance_id", "ALTER TABLE apps ADD COLUMN firebase_instance_id TEXT;", "daily_error_events_count", "ALTER TABLE apps ADD COLUMN daily_error_events_count INTEGER;", "daily_realtime_events_count", "ALTER TABLE apps ADD COLUMN daily_realtime_events_count INTEGER;", "health_monitor_sample", "ALTER TABLE apps ADD COLUMN health_monitor_sample TEXT;", "android_id", "ALTER TABLE apps ADD COLUMN android_id INTEGER;", "adid_reporting_enabled", "ALTER TABLE apps ADD COLUMN adid_reporting_enabled INTEGER;", "ssaid_reporting_enabled", "ALTER TABLE apps ADD COLUMN ssaid_reporting_enabled INTEGER;", "admob_app_id", "ALTER TABLE apps ADD COLUMN admob_app_id TEXT;", "linked_admob_app_id", "ALTER TABLE apps ADD COLUMN linked_admob_app_id TEXT;", "dynamite_version", "ALTER TABLE apps ADD COLUMN dynamite_version INTEGER;", "safelisted_events", "ALTER TABLE apps ADD COLUMN safelisted_events TEXT;", "ga_app_id", "ALTER TABLE apps ADD COLUMN ga_app_id TEXT;"};

    /* renamed from: g, reason: collision with root package name */
    private static final String[] f17715g = {"realtime", "ALTER TABLE raw_events ADD COLUMN realtime INTEGER;"};

    /* renamed from: h, reason: collision with root package name */
    private static final String[] f17716h = {"has_realtime", "ALTER TABLE queue ADD COLUMN has_realtime INTEGER;", "retry_count", "ALTER TABLE queue ADD COLUMN retry_count INTEGER;"};

    /* renamed from: i, reason: collision with root package name */
    private static final String[] f17717i = {"session_scoped", "ALTER TABLE event_filters ADD COLUMN session_scoped BOOLEAN;"};

    /* renamed from: j, reason: collision with root package name */
    private static final String[] f17718j = {"session_scoped", "ALTER TABLE property_filters ADD COLUMN session_scoped BOOLEAN;"};

    /* renamed from: k, reason: collision with root package name */
    private static final String[] f17719k = {"previous_install_count", "ALTER TABLE app2 ADD COLUMN previous_install_count INTEGER;"};
    private final d l;
    private final c7 m;

    c(zzkc zzkcVar) {
        super(zzkcVar);
        this.m = new c7(j());
        this.l = new d(this, f(), "google_app_measurement.db");
    }

    private final long A(String str, String[] strArr, long j2) {
        Cursor cursor = null;
        try {
            try {
                cursor = x().rawQuery(str, strArr);
                if (!cursor.moveToFirst()) {
                    cursor.close();
                    return j2;
                }
                long j3 = cursor.getLong(0);
                cursor.close();
                return j3;
            } catch (SQLiteException e2) {
                h().H().c("Database error", str, e2);
                throw e2;
            }
        } catch (Throwable th) {
            if (cursor != null) {
                cursor.close();
            }
            throw th;
        }
    }

    @VisibleForTesting
    private final Object F(Cursor cursor, int i2) {
        int type = cursor.getType(i2);
        if (type == 0) {
            h().H().a("Loaded invalid null value from database");
            return null;
        }
        if (type == 1) {
            return Long.valueOf(cursor.getLong(i2));
        }
        if (type == 2) {
            return Double.valueOf(cursor.getDouble(i2));
        }
        if (type == 3) {
            return cursor.getString(i2);
        }
        if (type != 4) {
            h().H().b("Loaded invalid unknown value type, ignoring it", Integer.valueOf(type));
            return null;
        }
        h().H().a("Loaded invalid blob type value, ignoring it");
        return null;
    }

    private static void M(ContentValues contentValues, String str, Object obj) {
        Preconditions.g(str);
        Preconditions.k(obj);
        if (obj instanceof String) {
            contentValues.put(str, (String) obj);
        } else if (obj instanceof Long) {
            contentValues.put(str, (Long) obj);
        } else {
            if (!(obj instanceof Double)) {
                throw new IllegalArgumentException("Invalid value type");
            }
            contentValues.put(str, (Double) obj);
        }
    }

    private final boolean V(String str, int i2, zzbj.zzb zzbVar) {
        t();
        d();
        Preconditions.g(str);
        Preconditions.k(zzbVar);
        if (TextUtils.isEmpty(zzbVar.I())) {
            h().K().d("Event filter had no event name. Audience definition ignored. appId, audienceId, filterId", zzet.x(str), Integer.valueOf(i2), String.valueOf(zzbVar.G() ? Integer.valueOf(zzbVar.H()) : null));
            return false;
        }
        byte[] j2 = zzbVar.j();
        ContentValues contentValues = new ContentValues();
        contentValues.put(RateAndReviewsFragment.BundleCons.APP_ID, str);
        contentValues.put("audience_id", Integer.valueOf(i2));
        contentValues.put("filter_id", zzbVar.G() ? Integer.valueOf(zzbVar.H()) : null);
        contentValues.put("event_name", zzbVar.I());
        if (n().B(str, zzap.w0)) {
            contentValues.put("session_scoped", zzbVar.P() ? Boolean.valueOf(zzbVar.Q()) : null);
        }
        contentValues.put("data", j2);
        try {
            if (x().insertWithOnConflict("event_filters", null, contentValues, 5) != -1) {
                return true;
            }
            h().H().b("Failed to insert event filter (got -1). appId", zzet.x(str));
            return true;
        } catch (SQLiteException e2) {
            h().H().c("Error storing event filter. appId", zzet.x(str), e2);
            return false;
        }
    }

    private final boolean W(String str, int i2, zzbj.zze zzeVar) {
        t();
        d();
        Preconditions.g(str);
        Preconditions.k(zzeVar);
        if (TextUtils.isEmpty(zzeVar.F())) {
            h().K().d("Property filter had no property name. Audience definition ignored. appId, audienceId, filterId", zzet.x(str), Integer.valueOf(i2), String.valueOf(zzeVar.D() ? Integer.valueOf(zzeVar.E()) : null));
            return false;
        }
        byte[] j2 = zzeVar.j();
        ContentValues contentValues = new ContentValues();
        contentValues.put(RateAndReviewsFragment.BundleCons.APP_ID, str);
        contentValues.put("audience_id", Integer.valueOf(i2));
        contentValues.put("filter_id", zzeVar.D() ? Integer.valueOf(zzeVar.E()) : null);
        contentValues.put("property_name", zzeVar.F());
        if (n().B(str, zzap.w0)) {
            contentValues.put("session_scoped", zzeVar.J() ? Boolean.valueOf(zzeVar.K()) : null);
        }
        contentValues.put("data", j2);
        try {
            if (x().insertWithOnConflict("property_filters", null, contentValues, 5) != -1) {
                return true;
            }
            h().H().b("Failed to insert property filter (got -1). appId", zzet.x(str));
            return false;
        } catch (SQLiteException e2) {
            h().H().c("Error storing property filter. appId", zzet.x(str), e2);
            return false;
        }
    }

    private final boolean h0() {
        return f().getDatabasePath("google_app_measurement.db").exists();
    }

    private final long i0(String str, String[] strArr) {
        Cursor cursor = null;
        try {
            try {
                Cursor rawQuery = x().rawQuery(str, strArr);
                if (!rawQuery.moveToFirst()) {
                    throw new SQLiteException("Database returned empty set");
                }
                long j2 = rawQuery.getLong(0);
                rawQuery.close();
                return j2;
            } catch (SQLiteException e2) {
                h().H().c("Database error", str, e2);
                throw e2;
            }
        } catch (Throwable th) {
            if (0 != 0) {
                cursor.close();
            }
            throw th;
        }
    }

    private final boolean p0(String str, List<Integer> list) {
        Preconditions.g(str);
        t();
        d();
        SQLiteDatabase x = x();
        try {
            long i0 = i0("select count(1) from audience_filter_values where app_id=?", new String[]{str});
            int max = Math.max(0, Math.min(2000, n().t(str, zzap.M)));
            if (i0 <= max) {
                return false;
            }
            ArrayList arrayList = new ArrayList();
            for (int i2 = 0; i2 < list.size(); i2++) {
                Integer num = list.get(i2);
                if (num == null) {
                    return false;
                }
                arrayList.add(Integer.toString(num.intValue()));
            }
            String join = TextUtils.join(",", arrayList);
            StringBuilder sb = new StringBuilder(String.valueOf(join).length() + 2);
            sb.append("(");
            sb.append(join);
            sb.append(")");
            String sb2 = sb.toString();
            StringBuilder sb3 = new StringBuilder(String.valueOf(sb2).length() + 140);
            sb3.append("audience_id in (select audience_id from audience_filter_values where app_id=? and audience_id not in ");
            sb3.append(sb2);
            sb3.append(" order by rowid desc limit -1 offset ?)");
            return x.delete("audience_filter_values", sb3.toString(), new String[]{str, Integer.toString(max)}) > 0;
        } catch (SQLiteException e2) {
            h().H().c("Database error querying filters. appId", zzet.x(str), e2);
            return false;
        }
    }

    public final void A0() {
        t();
        x().endTransaction();
    }

    /* JADX WARN: Not initialized variable reg: 1, insn: 0x008b: MOVE (r0 I:??[OBJECT, ARRAY]) = (r1 I:??[OBJECT, ARRAY]), block:B:29:0x008b */
    /* JADX WARN: Removed duplicated region for block: B:31:0x008e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.util.Pair<com.google.android.gms.internal.measurement.zzbr.zzc, java.lang.Long> B(java.lang.String r8, java.lang.Long r9) {
        /*
            r7 = this;
            r7.d()
            r7.t()
            r0 = 0
            android.database.sqlite.SQLiteDatabase r1 = r7.x()     // Catch: java.lang.Throwable -> L73 android.database.sqlite.SQLiteException -> L75
            java.lang.String r2 = "select main_event, children_to_process from main_event_params where app_id=? and event_id=?"
            r3 = 2
            java.lang.String[] r3 = new java.lang.String[r3]     // Catch: java.lang.Throwable -> L73 android.database.sqlite.SQLiteException -> L75
            r4 = 0
            r3[r4] = r8     // Catch: java.lang.Throwable -> L73 android.database.sqlite.SQLiteException -> L75
            java.lang.String r5 = java.lang.String.valueOf(r9)     // Catch: java.lang.Throwable -> L73 android.database.sqlite.SQLiteException -> L75
            r6 = 1
            r3[r6] = r5     // Catch: java.lang.Throwable -> L73 android.database.sqlite.SQLiteException -> L75
            android.database.Cursor r1 = r1.rawQuery(r2, r3)     // Catch: java.lang.Throwable -> L73 android.database.sqlite.SQLiteException -> L75
            boolean r2 = r1.moveToFirst()     // Catch: android.database.sqlite.SQLiteException -> L71 java.lang.Throwable -> L8a
            if (r2 != 0) goto L35
            com.google.android.gms.measurement.internal.zzet r8 = r7.h()     // Catch: android.database.sqlite.SQLiteException -> L71 java.lang.Throwable -> L8a
            com.google.android.gms.measurement.internal.zzev r8 = r8.P()     // Catch: android.database.sqlite.SQLiteException -> L71 java.lang.Throwable -> L8a
            java.lang.String r9 = "Main event not found"
            r8.a(r9)     // Catch: android.database.sqlite.SQLiteException -> L71 java.lang.Throwable -> L8a
            r1.close()
            return r0
        L35:
            byte[] r2 = r1.getBlob(r4)     // Catch: android.database.sqlite.SQLiteException -> L71 java.lang.Throwable -> L8a
            long r3 = r1.getLong(r6)     // Catch: android.database.sqlite.SQLiteException -> L71 java.lang.Throwable -> L8a
            java.lang.Long r3 = java.lang.Long.valueOf(r3)     // Catch: android.database.sqlite.SQLiteException -> L71 java.lang.Throwable -> L8a
            com.google.android.gms.internal.measurement.zzbr$zzc$zza r4 = com.google.android.gms.internal.measurement.zzbr.zzc.c0()     // Catch: java.io.IOException -> L5b android.database.sqlite.SQLiteException -> L71 java.lang.Throwable -> L8a
            com.google.android.gms.internal.measurement.zzgn r2 = com.google.android.gms.measurement.internal.zzkg.A(r4, r2)     // Catch: java.io.IOException -> L5b android.database.sqlite.SQLiteException -> L71 java.lang.Throwable -> L8a
            com.google.android.gms.internal.measurement.zzbr$zzc$zza r2 = (com.google.android.gms.internal.measurement.zzbr.zzc.zza) r2     // Catch: java.io.IOException -> L5b android.database.sqlite.SQLiteException -> L71 java.lang.Throwable -> L8a
            com.google.android.gms.internal.measurement.zzgo r2 = r2.y()     // Catch: java.io.IOException -> L5b android.database.sqlite.SQLiteException -> L71 java.lang.Throwable -> L8a
            com.google.android.gms.internal.measurement.zzfd r2 = (com.google.android.gms.internal.measurement.zzfd) r2     // Catch: java.io.IOException -> L5b android.database.sqlite.SQLiteException -> L71 java.lang.Throwable -> L8a
            com.google.android.gms.internal.measurement.zzbr$zzc r2 = (com.google.android.gms.internal.measurement.zzbr.zzc) r2     // Catch: java.io.IOException -> L5b android.database.sqlite.SQLiteException -> L71 java.lang.Throwable -> L8a
            android.util.Pair r8 = android.util.Pair.create(r2, r3)     // Catch: android.database.sqlite.SQLiteException -> L71 java.lang.Throwable -> L8a
            r1.close()
            return r8
        L5b:
            r2 = move-exception
            com.google.android.gms.measurement.internal.zzet r3 = r7.h()     // Catch: android.database.sqlite.SQLiteException -> L71 java.lang.Throwable -> L8a
            com.google.android.gms.measurement.internal.zzev r3 = r3.H()     // Catch: android.database.sqlite.SQLiteException -> L71 java.lang.Throwable -> L8a
            java.lang.String r4 = "Failed to merge main event. appId, eventId"
            java.lang.Object r8 = com.google.android.gms.measurement.internal.zzet.x(r8)     // Catch: android.database.sqlite.SQLiteException -> L71 java.lang.Throwable -> L8a
            r3.d(r4, r8, r9, r2)     // Catch: android.database.sqlite.SQLiteException -> L71 java.lang.Throwable -> L8a
            r1.close()
            return r0
        L71:
            r8 = move-exception
            goto L77
        L73:
            r8 = move-exception
            goto L8c
        L75:
            r8 = move-exception
            r1 = r0
        L77:
            com.google.android.gms.measurement.internal.zzet r9 = r7.h()     // Catch: java.lang.Throwable -> L8a
            com.google.android.gms.measurement.internal.zzev r9 = r9.H()     // Catch: java.lang.Throwable -> L8a
            java.lang.String r2 = "Error selecting main event"
            r9.b(r2, r8)     // Catch: java.lang.Throwable -> L8a
            if (r1 == 0) goto L89
            r1.close()
        L89:
            return r0
        L8a:
            r8 = move-exception
            r0 = r1
        L8c:
            if (r0 == 0) goto L91
            r0.close()
        L91:
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.c.B(java.lang.String, java.lang.Long):android.util.Pair");
    }

    public final boolean B0() {
        return i0("select count(1) > 0 from queue where has_realtime = 1", null) != 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0126  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.google.android.gms.measurement.internal.zzab C(long r22, java.lang.String r24, boolean r25, boolean r26, boolean r27, boolean r28, boolean r29) {
        /*
            Method dump skipped, instructions count: 298
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.c.C(long, java.lang.String, boolean, boolean, boolean, boolean, boolean):com.google.android.gms.measurement.internal.zzab");
    }

    final void C0() {
        int delete;
        d();
        t();
        if (h0()) {
            long a = m().f17925i.a();
            long b2 = j().b();
            if (Math.abs(b2 - a) > zzap.F.a(null).longValue()) {
                m().f17925i.b(b2);
                d();
                t();
                if (!h0() || (delete = x().delete("queue", "abs(bundle_end_timestamp - ?) > cast(? as integer)", new String[]{String.valueOf(j().a()), String.valueOf(zzx.N())})) <= 0) {
                    return;
                }
                h().P().b("Deleted stale rows. rowsDeleted", Integer.valueOf(delete));
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x0171  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x017a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.google.android.gms.measurement.internal.h D(java.lang.String r30, java.lang.String r31) {
        /*
            Method dump skipped, instructions count: 382
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.c.D(java.lang.String, java.lang.String):com.google.android.gms.measurement.internal.h");
    }

    public final long D0() {
        return A("select max(bundle_end_timestamp) from queue", null, 0L);
    }

    public final long E0() {
        return A("select max(timestamp) from raw_events", null, 0L);
    }

    public final boolean F0() {
        return i0("select count(1) > 0 from raw_events", null) != 0;
    }

    public final boolean G0() {
        return i0("select count(1) > 0 from raw_events where realtime = 1", null) != 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0057  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String H(long r5) {
        /*
            r4 = this;
            r4.d()
            r4.t()
            r0 = 0
            android.database.sqlite.SQLiteDatabase r1 = r4.x()     // Catch: java.lang.Throwable -> L3c android.database.sqlite.SQLiteException -> L3e
            java.lang.String r2 = "select app_id from apps where app_id in (select distinct app_id from raw_events) and config_fetched_time < ? order by failed_config_fetch_time limit 1;"
            r3 = 1
            java.lang.String[] r3 = new java.lang.String[r3]     // Catch: java.lang.Throwable -> L3c android.database.sqlite.SQLiteException -> L3e
            java.lang.String r5 = java.lang.String.valueOf(r5)     // Catch: java.lang.Throwable -> L3c android.database.sqlite.SQLiteException -> L3e
            r6 = 0
            r3[r6] = r5     // Catch: java.lang.Throwable -> L3c android.database.sqlite.SQLiteException -> L3e
            android.database.Cursor r5 = r1.rawQuery(r2, r3)     // Catch: java.lang.Throwable -> L3c android.database.sqlite.SQLiteException -> L3e
            boolean r1 = r5.moveToFirst()     // Catch: android.database.sqlite.SQLiteException -> L3a java.lang.Throwable -> L53
            if (r1 != 0) goto L32
            com.google.android.gms.measurement.internal.zzet r6 = r4.h()     // Catch: android.database.sqlite.SQLiteException -> L3a java.lang.Throwable -> L53
            com.google.android.gms.measurement.internal.zzev r6 = r6.P()     // Catch: android.database.sqlite.SQLiteException -> L3a java.lang.Throwable -> L53
            java.lang.String r1 = "No expired configs for apps with pending events"
            r6.a(r1)     // Catch: android.database.sqlite.SQLiteException -> L3a java.lang.Throwable -> L53
            r5.close()
            return r0
        L32:
            java.lang.String r6 = r5.getString(r6)     // Catch: android.database.sqlite.SQLiteException -> L3a java.lang.Throwable -> L53
            r5.close()
            return r6
        L3a:
            r6 = move-exception
            goto L40
        L3c:
            r6 = move-exception
            goto L55
        L3e:
            r6 = move-exception
            r5 = r0
        L40:
            com.google.android.gms.measurement.internal.zzet r1 = r4.h()     // Catch: java.lang.Throwable -> L53
            com.google.android.gms.measurement.internal.zzev r1 = r1.H()     // Catch: java.lang.Throwable -> L53
            java.lang.String r2 = "Error selecting expired configs"
            r1.b(r2, r6)     // Catch: java.lang.Throwable -> L53
            if (r5 == 0) goto L52
            r5.close()
        L52:
            return r0
        L53:
            r6 = move-exception
            r0 = r5
        L55:
            if (r0 == 0) goto L5a
            r0.close()
        L5a:
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.c.H(long):java.lang.String");
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x00b4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List<com.google.android.gms.measurement.internal.m7> I(java.lang.String r23) {
        /*
            r22 = this;
            com.google.android.gms.common.internal.Preconditions.g(r23)
            r22.d()
            r22.t()
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1 = 0
            android.database.sqlite.SQLiteDatabase r2 = r22.x()     // Catch: java.lang.Throwable -> L91 android.database.sqlite.SQLiteException -> L95
            java.lang.String r3 = "user_attributes"
            r4 = 4
            java.lang.String[] r4 = new java.lang.String[r4]     // Catch: java.lang.Throwable -> L91 android.database.sqlite.SQLiteException -> L95
            java.lang.String r5 = "name"
            r11 = 0
            r4[r11] = r5     // Catch: java.lang.Throwable -> L91 android.database.sqlite.SQLiteException -> L95
            java.lang.String r5 = "origin"
            r12 = 1
            r4[r12] = r5     // Catch: java.lang.Throwable -> L91 android.database.sqlite.SQLiteException -> L95
            java.lang.String r5 = "set_timestamp"
            r13 = 2
            r4[r13] = r5     // Catch: java.lang.Throwable -> L91 android.database.sqlite.SQLiteException -> L95
            java.lang.String r5 = "value"
            r14 = 3
            r4[r14] = r5     // Catch: java.lang.Throwable -> L91 android.database.sqlite.SQLiteException -> L95
            java.lang.String r5 = "app_id=?"
            java.lang.String[] r6 = new java.lang.String[r12]     // Catch: java.lang.Throwable -> L91 android.database.sqlite.SQLiteException -> L95
            r6[r11] = r23     // Catch: java.lang.Throwable -> L91 android.database.sqlite.SQLiteException -> L95
            r7 = 0
            r8 = 0
            java.lang.String r9 = "rowid"
            java.lang.String r10 = "1000"
            android.database.Cursor r2 = r2.query(r3, r4, r5, r6, r7, r8, r9, r10)     // Catch: java.lang.Throwable -> L91 android.database.sqlite.SQLiteException -> L95
            boolean r3 = r2.moveToFirst()     // Catch: java.lang.Throwable -> L89 android.database.sqlite.SQLiteException -> L8d
            if (r3 != 0) goto L46
            r2.close()
            return r0
        L46:
            java.lang.String r18 = r2.getString(r11)     // Catch: java.lang.Throwable -> L89 android.database.sqlite.SQLiteException -> L8d
            java.lang.String r3 = r2.getString(r12)     // Catch: java.lang.Throwable -> L89 android.database.sqlite.SQLiteException -> L8d
            if (r3 != 0) goto L52
            java.lang.String r3 = ""
        L52:
            r17 = r3
            long r19 = r2.getLong(r13)     // Catch: java.lang.Throwable -> L89 android.database.sqlite.SQLiteException -> L8d
            r3 = r22
            java.lang.Object r21 = r3.F(r2, r14)     // Catch: android.database.sqlite.SQLiteException -> L87 java.lang.Throwable -> Lb0
            if (r21 != 0) goto L72
            com.google.android.gms.measurement.internal.zzet r4 = r22.h()     // Catch: android.database.sqlite.SQLiteException -> L87 java.lang.Throwable -> Lb0
            com.google.android.gms.measurement.internal.zzev r4 = r4.H()     // Catch: android.database.sqlite.SQLiteException -> L87 java.lang.Throwable -> Lb0
            java.lang.String r5 = "Read invalid user property value, ignoring it. appId"
            java.lang.Object r6 = com.google.android.gms.measurement.internal.zzet.x(r23)     // Catch: android.database.sqlite.SQLiteException -> L87 java.lang.Throwable -> Lb0
            r4.b(r5, r6)     // Catch: android.database.sqlite.SQLiteException -> L87 java.lang.Throwable -> Lb0
            goto L7d
        L72:
            com.google.android.gms.measurement.internal.m7 r4 = new com.google.android.gms.measurement.internal.m7     // Catch: android.database.sqlite.SQLiteException -> L87 java.lang.Throwable -> Lb0
            r15 = r4
            r16 = r23
            r15.<init>(r16, r17, r18, r19, r21)     // Catch: android.database.sqlite.SQLiteException -> L87 java.lang.Throwable -> Lb0
            r0.add(r4)     // Catch: android.database.sqlite.SQLiteException -> L87 java.lang.Throwable -> Lb0
        L7d:
            boolean r4 = r2.moveToNext()     // Catch: android.database.sqlite.SQLiteException -> L87 java.lang.Throwable -> Lb0
            if (r4 != 0) goto L46
            r2.close()
            return r0
        L87:
            r0 = move-exception
            goto L99
        L89:
            r0 = move-exception
            r3 = r22
            goto Lb1
        L8d:
            r0 = move-exception
            r3 = r22
            goto L99
        L91:
            r0 = move-exception
            r3 = r22
            goto Lb2
        L95:
            r0 = move-exception
            r3 = r22
            r2 = r1
        L99:
            com.google.android.gms.measurement.internal.zzet r4 = r22.h()     // Catch: java.lang.Throwable -> Lb0
            com.google.android.gms.measurement.internal.zzev r4 = r4.H()     // Catch: java.lang.Throwable -> Lb0
            java.lang.String r5 = "Error querying user properties. appId"
            java.lang.Object r6 = com.google.android.gms.measurement.internal.zzet.x(r23)     // Catch: java.lang.Throwable -> Lb0
            r4.c(r5, r6, r0)     // Catch: java.lang.Throwable -> Lb0
            if (r2 == 0) goto Laf
            r2.close()
        Laf:
            return r1
        Lb0:
            r0 = move-exception
        Lb1:
            r1 = r2
        Lb2:
            if (r1 == 0) goto Lb7
            r1.close()
        Lb7:
            goto Lb9
        Lb8:
            throw r0
        Lb9:
            goto Lb8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.c.I(java.lang.String):java.util.List");
    }

    public final List<Pair<zzbr.zzg, Long>> J(String str, int i2, int i3) {
        byte[] V;
        d();
        t();
        Preconditions.a(i2 > 0);
        Preconditions.a(i3 > 0);
        Preconditions.g(str);
        Cursor cursor = null;
        try {
            try {
                Cursor query = x().query("queue", new String[]{"rowid", "data", "retry_count"}, "app_id=?", new String[]{str}, null, null, "rowid", String.valueOf(i2));
                if (!query.moveToFirst()) {
                    List<Pair<zzbr.zzg, Long>> emptyList = Collections.emptyList();
                    query.close();
                    return emptyList;
                }
                ArrayList arrayList = new ArrayList();
                int i4 = 0;
                do {
                    long j2 = query.getLong(0);
                    try {
                        V = p().V(query.getBlob(1));
                    } catch (IOException e2) {
                        h().H().c("Failed to unzip queued bundle. appId", zzet.x(str), e2);
                    }
                    if (!arrayList.isEmpty() && V.length + i4 > i3) {
                        break;
                    }
                    try {
                        zzbr.zzg.zza zzaVar = (zzbr.zzg.zza) zzkg.A(zzbr.zzg.R0(), V);
                        if (!query.isNull(2)) {
                            zzaVar.x0(query.getInt(2));
                        }
                        i4 += V.length;
                        arrayList.add(Pair.create((zzbr.zzg) ((zzfd) zzaVar.y()), Long.valueOf(j2)));
                    } catch (IOException e3) {
                        h().H().c("Failed to merge queued bundle. appId", zzet.x(str), e3);
                    }
                    if (!query.moveToNext()) {
                        break;
                    }
                } while (i4 <= i3);
                query.close();
                return arrayList;
            } catch (SQLiteException e4) {
                h().H().c("Error querying bundles. appId", zzet.x(str), e4);
                List<Pair<zzbr.zzg, Long>> emptyList2 = Collections.emptyList();
                if (0 != 0) {
                    cursor.close();
                }
                return emptyList2;
            }
        } catch (Throwable th) {
            if (0 != 0) {
                cursor.close();
            }
            throw th;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:59:0x0098, code lost:
    
        h().H().b("Read more than the max allowed user properties, ignoring excess", 1000);
     */
    /* JADX WARN: Removed duplicated region for block: B:45:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0145  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List<com.google.android.gms.measurement.internal.m7> K(java.lang.String r22, java.lang.String r23, java.lang.String r24) {
        /*
            Method dump skipped, instructions count: 331
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.c.K(java.lang.String, java.lang.String, java.lang.String):java.util.List");
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x008c, code lost:
    
        h().H().b("Read more than the max allowed conditional properties, ignoring extra", 1000);
     */
    /* JADX WARN: Removed duplicated region for block: B:35:0x016d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List<com.google.android.gms.measurement.internal.zzv> L(java.lang.String r40, java.lang.String[] r41) {
        /*
            Method dump skipped, instructions count: 371
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.c.L(java.lang.String, java.lang.String[]):java.util.List");
    }

    public final void N(h hVar) {
        Preconditions.k(hVar);
        d();
        t();
        ContentValues contentValues = new ContentValues();
        contentValues.put(RateAndReviewsFragment.BundleCons.APP_ID, hVar.a);
        contentValues.put("name", hVar.f17784b);
        contentValues.put("lifetime_count", Long.valueOf(hVar.f17785c));
        contentValues.put("current_bundle_count", Long.valueOf(hVar.f17786d));
        contentValues.put("last_fire_timestamp", Long.valueOf(hVar.f17788f));
        contentValues.put("last_bundled_timestamp", Long.valueOf(hVar.f17789g));
        contentValues.put("last_bundled_day", hVar.f17790h);
        contentValues.put("last_sampled_complex_event_id", hVar.f17791i);
        contentValues.put("last_sampling_rate", hVar.f17792j);
        if (n().B(hVar.a, zzap.x0)) {
            contentValues.put("current_session_count", Long.valueOf(hVar.f17787e));
        }
        Boolean bool = hVar.f17793k;
        contentValues.put("last_exempt_from_sampling", (bool == null || !bool.booleanValue()) ? null : 1L);
        try {
            if (x().insertWithOnConflict("events", null, contentValues, 5) == -1) {
                h().H().b("Failed to insert/update event aggregates (got -1). appId", zzet.x(hVar.a));
            }
        } catch (SQLiteException e2) {
            h().H().c("Error storing event aggregates. appId", zzet.x(hVar.a), e2);
        }
    }

    public final void O(z3 z3Var) {
        Preconditions.k(z3Var);
        d();
        t();
        ContentValues contentValues = new ContentValues();
        contentValues.put(RateAndReviewsFragment.BundleCons.APP_ID, z3Var.t());
        contentValues.put("app_instance_id", z3Var.x());
        contentValues.put("gmp_app_id", z3Var.A());
        contentValues.put("resettable_device_id_hash", z3Var.J());
        contentValues.put("last_bundle_index", Long.valueOf(z3Var.f0()));
        contentValues.put("last_bundle_start_timestamp", Long.valueOf(z3Var.P()));
        contentValues.put("last_bundle_end_timestamp", Long.valueOf(z3Var.R()));
        contentValues.put("app_version", z3Var.T());
        contentValues.put("app_store", z3Var.X());
        contentValues.put("gmp_version", Long.valueOf(z3Var.Z()));
        contentValues.put("dev_cert_hash", Long.valueOf(z3Var.b0()));
        contentValues.put("measurement_enabled", Boolean.valueOf(z3Var.e0()));
        contentValues.put("day", Long.valueOf(z3Var.j0()));
        contentValues.put("daily_public_events_count", Long.valueOf(z3Var.k0()));
        contentValues.put("daily_events_count", Long.valueOf(z3Var.l0()));
        contentValues.put("daily_conversions_count", Long.valueOf(z3Var.m0()));
        contentValues.put("config_fetched_time", Long.valueOf(z3Var.g0()));
        contentValues.put("failed_config_fetch_time", Long.valueOf(z3Var.h0()));
        contentValues.put("app_version_int", Long.valueOf(z3Var.V()));
        contentValues.put("firebase_instance_id", z3Var.M());
        contentValues.put("daily_error_events_count", Long.valueOf(z3Var.h()));
        contentValues.put("daily_realtime_events_count", Long.valueOf(z3Var.g()));
        contentValues.put("health_monitor_sample", z3Var.i());
        contentValues.put("android_id", Long.valueOf(z3Var.k()));
        contentValues.put("adid_reporting_enabled", Boolean.valueOf(z3Var.l()));
        contentValues.put("ssaid_reporting_enabled", Boolean.valueOf(z3Var.m()));
        contentValues.put("admob_app_id", z3Var.D());
        contentValues.put("dynamite_version", Long.valueOf(z3Var.d0()));
        if (z3Var.o() != null) {
            if (z3Var.o().size() == 0) {
                h().K().b("Safelisted events should not be an empty list. appId", z3Var.t());
            } else {
                contentValues.put("safelisted_events", TextUtils.join(",", z3Var.o()));
            }
        }
        if (zzky.b() && n().B(z3Var.t(), zzap.N0)) {
            contentValues.put("ga_app_id", z3Var.G());
        }
        try {
            SQLiteDatabase x = x();
            if (x.update(DeepLinkIntentReceiver.DeepLinksTargets.APPS, contentValues, "app_id = ?", new String[]{z3Var.t()}) == 0 && x.insertWithOnConflict(DeepLinkIntentReceiver.DeepLinksTargets.APPS, null, contentValues, 5) == -1) {
                h().H().b("Failed to insert/update app (got -1). appId", zzet.x(z3Var.t()));
            }
        } catch (SQLiteException e2) {
            h().H().c("Error storing app. appId", zzet.x(z3Var.t()), e2);
        }
    }

    final void P(String str, List<zzbj.zza> list) {
        boolean z;
        t();
        d();
        Preconditions.g(str);
        Preconditions.k(list);
        SQLiteDatabase x = x();
        x.beginTransaction();
        try {
            t();
            d();
            Preconditions.g(str);
            SQLiteDatabase x2 = x();
            x2.delete("property_filters", "app_id=?", new String[]{str});
            x2.delete("event_filters", "app_id=?", new String[]{str});
            for (zzbj.zza zzaVar : list) {
                t();
                d();
                Preconditions.g(str);
                Preconditions.k(zzaVar);
                if (zzaVar.G()) {
                    int H = zzaVar.H();
                    Iterator<zzbj.zzb> it = zzaVar.L().iterator();
                    while (true) {
                        if (it.hasNext()) {
                            if (!it.next().G()) {
                                h().K().c("Event filter with no ID. Audience definition ignored. appId, audienceId", zzet.x(str), Integer.valueOf(H));
                                break;
                            }
                        } else {
                            Iterator<zzbj.zze> it2 = zzaVar.J().iterator();
                            while (true) {
                                if (it2.hasNext()) {
                                    if (!it2.next().D()) {
                                        h().K().c("Property filter with no ID. Audience definition ignored. appId, audienceId", zzet.x(str), Integer.valueOf(H));
                                        break;
                                    }
                                } else {
                                    Iterator<zzbj.zzb> it3 = zzaVar.L().iterator();
                                    while (true) {
                                        if (it3.hasNext()) {
                                            if (!V(str, H, it3.next())) {
                                                z = false;
                                                break;
                                            }
                                        } else {
                                            z = true;
                                            break;
                                        }
                                    }
                                    if (z) {
                                        Iterator<zzbj.zze> it4 = zzaVar.J().iterator();
                                        while (true) {
                                            if (it4.hasNext()) {
                                                if (!W(str, H, it4.next())) {
                                                    z = false;
                                                    break;
                                                }
                                            } else {
                                                break;
                                            }
                                        }
                                    }
                                    if (!z) {
                                        t();
                                        d();
                                        Preconditions.g(str);
                                        SQLiteDatabase x3 = x();
                                        x3.delete("property_filters", "app_id=? and audience_id=?", new String[]{str, String.valueOf(H)});
                                        x3.delete("event_filters", "app_id=? and audience_id=?", new String[]{str, String.valueOf(H)});
                                    }
                                }
                            }
                        }
                    }
                } else {
                    h().K().b("Audience with no ID. appId", zzet.x(str));
                }
            }
            ArrayList arrayList = new ArrayList();
            for (zzbj.zza zzaVar2 : list) {
                arrayList.add(zzaVar2.G() ? Integer.valueOf(zzaVar2.H()) : null);
            }
            p0(str, arrayList);
            x.setTransactionSuccessful();
        } finally {
            x.endTransaction();
        }
    }

    @VisibleForTesting
    final void Q(List<Long> list) {
        d();
        t();
        Preconditions.k(list);
        Preconditions.m(list.size());
        if (h0()) {
            String join = TextUtils.join(",", list);
            StringBuilder sb = new StringBuilder(String.valueOf(join).length() + 2);
            sb.append("(");
            sb.append(join);
            sb.append(")");
            String sb2 = sb.toString();
            StringBuilder sb3 = new StringBuilder(String.valueOf(sb2).length() + 80);
            sb3.append("SELECT COUNT(1) FROM queue WHERE rowid IN ");
            sb3.append(sb2);
            sb3.append(" AND retry_count =  2147483647 LIMIT 1");
            if (i0(sb3.toString(), null) > 0) {
                h().K().a("The number of upload retries exceeds the limit. Will remain unchanged.");
            }
            try {
                SQLiteDatabase x = x();
                StringBuilder sb4 = new StringBuilder(String.valueOf(sb2).length() + 127);
                sb4.append("UPDATE queue SET retry_count = IFNULL(retry_count, 0) + 1 WHERE rowid IN ");
                sb4.append(sb2);
                sb4.append(" AND (retry_count IS NULL OR retry_count < 2147483647)");
                x.execSQL(sb4.toString());
            } catch (SQLiteException e2) {
                h().H().b("Error incrementing retry count. error", e2);
            }
        }
    }

    public final boolean R(zzbr.zzg zzgVar, boolean z) {
        d();
        t();
        Preconditions.k(zzgVar);
        Preconditions.g(zzgVar.L2());
        Preconditions.n(zzgVar.o2());
        C0();
        long a = j().a();
        if (zzgVar.p2() < a - zzx.N() || zzgVar.p2() > zzx.N() + a) {
            h().K().d("Storing bundle outside of the max uploading time span. appId, now, timestamp", zzet.x(zzgVar.L2()), Long.valueOf(a), Long.valueOf(zzgVar.p2()));
        }
        try {
            byte[] W = p().W(zzgVar.j());
            h().P().b("Saving bundle, size", Integer.valueOf(W.length));
            ContentValues contentValues = new ContentValues();
            contentValues.put(RateAndReviewsFragment.BundleCons.APP_ID, zzgVar.L2());
            contentValues.put("bundle_end_timestamp", Long.valueOf(zzgVar.p2()));
            contentValues.put("data", W);
            contentValues.put("has_realtime", Integer.valueOf(z ? 1 : 0));
            if (zzgVar.A0()) {
                contentValues.put("retry_count", Integer.valueOf(zzgVar.N0()));
            }
            try {
                if (x().insert("queue", null, contentValues) != -1) {
                    return true;
                }
                h().H().b("Failed to insert bundle (got -1). appId", zzet.x(zzgVar.L2()));
                return false;
            } catch (SQLiteException e2) {
                h().H().c("Error storing bundle. appId", zzet.x(zzgVar.L2()), e2);
                return false;
            }
        } catch (IOException e3) {
            h().H().c("Data loss. Failed to serialize bundle. appId", zzet.x(zzgVar.L2()), e3);
            return false;
        }
    }

    public final boolean S(zzak zzakVar, long j2, boolean z) {
        d();
        t();
        Preconditions.k(zzakVar);
        Preconditions.g(zzakVar.a);
        zzbr.zzc.zza J = zzbr.zzc.c0().J(zzakVar.f18064e);
        Iterator<String> it = zzakVar.f18065f.iterator();
        while (it.hasNext()) {
            String next = it.next();
            zzbr.zze.zza C = zzbr.zze.T().C(next);
            p().J(C, zzakVar.f18065f.W(next));
            J.C(C);
        }
        byte[] j3 = ((zzbr.zzc) ((zzfd) J.y())).j();
        h().P().c("Saving event, name, data size", k().y(zzakVar.f18061b), Integer.valueOf(j3.length));
        ContentValues contentValues = new ContentValues();
        contentValues.put(RateAndReviewsFragment.BundleCons.APP_ID, zzakVar.a);
        contentValues.put("name", zzakVar.f18061b);
        contentValues.put("timestamp", Long.valueOf(zzakVar.f18063d));
        contentValues.put("metadata_fingerprint", Long.valueOf(j2));
        contentValues.put("data", j3);
        contentValues.put("realtime", Integer.valueOf(z ? 1 : 0));
        try {
            if (x().insert("raw_events", null, contentValues) != -1) {
                return true;
            }
            h().H().b("Failed to insert raw event (got -1). appId", zzet.x(zzakVar.a));
            return false;
        } catch (SQLiteException e2) {
            h().H().c("Error storing raw event. appId", zzet.x(zzakVar.a), e2);
            return false;
        }
    }

    public final boolean T(m7 m7Var) {
        Preconditions.k(m7Var);
        d();
        t();
        if (o0(m7Var.a, m7Var.f17873c) == null) {
            if (zzkk.Y(m7Var.f17873c)) {
                if (i0("select count(1) from user_attributes where app_id=? and name not like '!_%' escape '!'", new String[]{m7Var.a}) >= 25) {
                    return false;
                }
            } else if (n().B(m7Var.a, zzap.k0)) {
                if (!"_npa".equals(m7Var.f17873c) && i0("select count(1) from user_attributes where app_id=? and origin=? AND name like '!_%' escape '!'", new String[]{m7Var.a, m7Var.f17872b}) >= 25) {
                    return false;
                }
            } else if (i0("select count(1) from user_attributes where app_id=? and origin=? AND name like '!_%' escape '!'", new String[]{m7Var.a, m7Var.f17872b}) >= 25) {
                return false;
            }
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put(RateAndReviewsFragment.BundleCons.APP_ID, m7Var.a);
        contentValues.put("origin", m7Var.f17872b);
        contentValues.put("name", m7Var.f17873c);
        contentValues.put("set_timestamp", Long.valueOf(m7Var.f17874d));
        M(contentValues, "value", m7Var.f17875e);
        try {
            if (x().insertWithOnConflict("user_attributes", null, contentValues, 5) == -1) {
                h().H().b("Failed to insert/update user property (got -1). appId", zzet.x(m7Var.a));
            }
        } catch (SQLiteException e2) {
            h().H().c("Error storing user property. appId", zzet.x(m7Var.a), e2);
        }
        return true;
    }

    public final boolean U(zzv zzvVar) {
        Preconditions.k(zzvVar);
        d();
        t();
        if (o0(zzvVar.f18240f, zzvVar.f18242h.f18224g) == null && i0("SELECT COUNT(1) FROM conditional_properties WHERE app_id=?", new String[]{zzvVar.f18240f}) >= 1000) {
            return false;
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put(RateAndReviewsFragment.BundleCons.APP_ID, zzvVar.f18240f);
        contentValues.put("origin", zzvVar.f18241g);
        contentValues.put("name", zzvVar.f18242h.f18224g);
        M(contentValues, "value", zzvVar.f18242h.y());
        contentValues.put("active", Boolean.valueOf(zzvVar.f18244j));
        contentValues.put("trigger_event_name", zzvVar.f18245k);
        contentValues.put("trigger_timeout", Long.valueOf(zzvVar.m));
        l();
        contentValues.put("timed_out_event", zzkk.g0(zzvVar.l));
        contentValues.put("creation_timestamp", Long.valueOf(zzvVar.f18243i));
        l();
        contentValues.put("triggered_event", zzkk.g0(zzvVar.n));
        contentValues.put("triggered_timestamp", Long.valueOf(zzvVar.f18242h.f18225h));
        contentValues.put("time_to_live", Long.valueOf(zzvVar.o));
        l();
        contentValues.put("expired_event", zzkk.g0(zzvVar.p));
        try {
            if (x().insertWithOnConflict("conditional_properties", null, contentValues, 5) == -1) {
                h().H().b("Failed to insert/update conditional user property (got -1)", zzet.x(zzvVar.f18240f));
            }
        } catch (SQLiteException e2) {
            h().H().c("Error storing conditional user property", zzet.x(zzvVar.f18240f), e2);
        }
        return true;
    }

    public final boolean X(String str, Long l, long j2, zzbr.zzc zzcVar) {
        d();
        t();
        Preconditions.k(zzcVar);
        Preconditions.g(str);
        Preconditions.k(l);
        byte[] j3 = zzcVar.j();
        h().P().c("Saving complex main event, appId, data size", k().y(str), Integer.valueOf(j3.length));
        ContentValues contentValues = new ContentValues();
        contentValues.put(RateAndReviewsFragment.BundleCons.APP_ID, str);
        contentValues.put("event_id", l);
        contentValues.put("children_to_process", Long.valueOf(j2));
        contentValues.put("main_event", j3);
        try {
            if (x().insertWithOnConflict("main_event_params", null, contentValues, 5) != -1) {
                return true;
            }
            h().H().b("Failed to insert complex main event (got -1). appId", zzet.x(str));
            return false;
        } catch (SQLiteException e2) {
            h().H().c("Error storing complex main event. appId", zzet.x(str), e2);
            return false;
        }
    }

    public final long Y() {
        Cursor cursor = null;
        try {
            try {
                cursor = x().rawQuery("select rowid from raw_events order by rowid desc limit 1;", null);
                if (!cursor.moveToFirst()) {
                    cursor.close();
                    return -1L;
                }
                long j2 = cursor.getLong(0);
                cursor.close();
                return j2;
            } catch (SQLiteException e2) {
                h().H().b("Error querying raw events", e2);
                if (cursor != null) {
                    cursor.close();
                }
                return -1L;
            }
        } catch (Throwable th) {
            if (cursor != null) {
                cursor.close();
            }
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0190  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x01c8  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x01ef A[Catch: SQLiteException -> 0x0267, all -> 0x0290, TryCatch #0 {all -> 0x0290, blocks: (B:14:0x00e8, B:16:0x0145, B:20:0x014f, B:23:0x0199, B:26:0x01cf, B:28:0x01da, B:32:0x01e4, B:34:0x01ef, B:36:0x01f6, B:39:0x0211, B:41:0x021c, B:42:0x022e, B:44:0x0234, B:46:0x0240, B:47:0x0249, B:49:0x0252, B:53:0x020d, B:56:0x01cb, B:57:0x0194, B:60:0x0279), top: B:2:0x000c }] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x020a  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x021c A[Catch: SQLiteException -> 0x0267, all -> 0x0290, TryCatch #0 {all -> 0x0290, blocks: (B:14:0x00e8, B:16:0x0145, B:20:0x014f, B:23:0x0199, B:26:0x01cf, B:28:0x01da, B:32:0x01e4, B:34:0x01ef, B:36:0x01f6, B:39:0x0211, B:41:0x021c, B:42:0x022e, B:44:0x0234, B:46:0x0240, B:47:0x0249, B:49:0x0252, B:53:0x020d, B:56:0x01cb, B:57:0x0194, B:60:0x0279), top: B:2:0x000c }] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0234 A[Catch: SQLiteException -> 0x0267, all -> 0x0290, TryCatch #0 {all -> 0x0290, blocks: (B:14:0x00e8, B:16:0x0145, B:20:0x014f, B:23:0x0199, B:26:0x01cf, B:28:0x01da, B:32:0x01e4, B:34:0x01ef, B:36:0x01f6, B:39:0x0211, B:41:0x021c, B:42:0x022e, B:44:0x0234, B:46:0x0240, B:47:0x0249, B:49:0x0252, B:53:0x020d, B:56:0x01cb, B:57:0x0194, B:60:0x0279), top: B:2:0x000c }] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0252 A[Catch: SQLiteException -> 0x0267, all -> 0x0290, TRY_LEAVE, TryCatch #0 {all -> 0x0290, blocks: (B:14:0x00e8, B:16:0x0145, B:20:0x014f, B:23:0x0199, B:26:0x01cf, B:28:0x01da, B:32:0x01e4, B:34:0x01ef, B:36:0x01f6, B:39:0x0211, B:41:0x021c, B:42:0x022e, B:44:0x0234, B:46:0x0240, B:47:0x0249, B:49:0x0252, B:53:0x020d, B:56:0x01cb, B:57:0x0194, B:60:0x0279), top: B:2:0x000c }] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x020d A[Catch: SQLiteException -> 0x0267, all -> 0x0290, TryCatch #0 {all -> 0x0290, blocks: (B:14:0x00e8, B:16:0x0145, B:20:0x014f, B:23:0x0199, B:26:0x01cf, B:28:0x01da, B:32:0x01e4, B:34:0x01ef, B:36:0x01f6, B:39:0x0211, B:41:0x021c, B:42:0x022e, B:44:0x0234, B:46:0x0240, B:47:0x0249, B:49:0x0252, B:53:0x020d, B:56:0x01cb, B:57:0x0194, B:60:0x0279), top: B:2:0x000c }] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x01cb A[Catch: SQLiteException -> 0x0267, all -> 0x0290, TryCatch #0 {all -> 0x0290, blocks: (B:14:0x00e8, B:16:0x0145, B:20:0x014f, B:23:0x0199, B:26:0x01cf, B:28:0x01da, B:32:0x01e4, B:34:0x01ef, B:36:0x01f6, B:39:0x0211, B:41:0x021c, B:42:0x022e, B:44:0x0234, B:46:0x0240, B:47:0x0249, B:49:0x0252, B:53:0x020d, B:56:0x01cb, B:57:0x0194, B:60:0x0279), top: B:2:0x000c }] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0194 A[Catch: SQLiteException -> 0x0267, all -> 0x0290, TryCatch #0 {all -> 0x0290, blocks: (B:14:0x00e8, B:16:0x0145, B:20:0x014f, B:23:0x0199, B:26:0x01cf, B:28:0x01da, B:32:0x01e4, B:34:0x01ef, B:36:0x01f6, B:39:0x0211, B:41:0x021c, B:42:0x022e, B:44:0x0234, B:46:0x0240, B:47:0x0249, B:49:0x0252, B:53:0x020d, B:56:0x01cb, B:57:0x0194, B:60:0x0279), top: B:2:0x000c }] */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0294  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.google.android.gms.measurement.internal.z3 j0(java.lang.String r24) {
        /*
            Method dump skipped, instructions count: 664
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.c.j0(java.lang.String):com.google.android.gms.measurement.internal.z3");
    }

    public final List<zzv> k0(String str, String str2, String str3) {
        Preconditions.g(str);
        d();
        t();
        ArrayList arrayList = new ArrayList(3);
        arrayList.add(str);
        StringBuilder sb = new StringBuilder("app_id=?");
        if (!TextUtils.isEmpty(str2)) {
            arrayList.add(str2);
            sb.append(" and origin=?");
        }
        if (!TextUtils.isEmpty(str3)) {
            arrayList.add(String.valueOf(str3).concat("*"));
            sb.append(" and name glob ?");
        }
        return L(sb.toString(), (String[]) arrayList.toArray(new String[arrayList.size()]));
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x00c9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    final java.util.Map<java.lang.Integer, java.util.List<java.lang.Integer>> l0(java.lang.String r14, java.util.List<java.lang.String> r15) {
        /*
            r13 = this;
            r13.t()
            r13.d()
            com.google.android.gms.common.internal.Preconditions.g(r14)
            com.google.android.gms.common.internal.Preconditions.k(r15)
            c.e.a r0 = new c.e.a
            r0.<init>()
            boolean r1 = r15.isEmpty()
            if (r1 == 0) goto L18
            return r0
        L18:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "app_id=? AND property_name in ("
            r1.append(r2)
            r2 = 0
            r3 = 0
        L24:
            int r4 = r15.size()
            if (r3 >= r4) goto L39
            if (r3 <= 0) goto L31
            java.lang.String r4 = ","
            r1.append(r4)
        L31:
            java.lang.String r4 = "?"
            r1.append(r4)
            int r3 = r3 + 1
            goto L24
        L39:
            java.lang.String r3 = ")"
            r1.append(r3)
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>(r15)
            r3.add(r2, r14)
            android.database.sqlite.SQLiteDatabase r4 = r13.x()
            r15 = 0
            java.lang.String r5 = "property_filters"
            r6 = 2
            java.lang.String[] r6 = new java.lang.String[r6]     // Catch: java.lang.Throwable -> Laa android.database.sqlite.SQLiteException -> Lac
            java.lang.String r7 = "audience_id"
            r6[r2] = r7     // Catch: java.lang.Throwable -> Laa android.database.sqlite.SQLiteException -> Lac
            java.lang.String r7 = "filter_id"
            r12 = 1
            r6[r12] = r7     // Catch: java.lang.Throwable -> Laa android.database.sqlite.SQLiteException -> Lac
            java.lang.String r7 = r1.toString()     // Catch: java.lang.Throwable -> Laa android.database.sqlite.SQLiteException -> Lac
            java.lang.String[] r1 = new java.lang.String[r2]     // Catch: java.lang.Throwable -> Laa android.database.sqlite.SQLiteException -> Lac
            java.lang.Object[] r1 = r3.toArray(r1)     // Catch: java.lang.Throwable -> Laa android.database.sqlite.SQLiteException -> Lac
            r8 = r1
            java.lang.String[] r8 = (java.lang.String[]) r8     // Catch: java.lang.Throwable -> Laa android.database.sqlite.SQLiteException -> Lac
            r9 = 0
            r10 = 0
            r11 = 0
            android.database.Cursor r1 = r4.query(r5, r6, r7, r8, r9, r10, r11)     // Catch: java.lang.Throwable -> Laa android.database.sqlite.SQLiteException -> Lac
            boolean r3 = r1.moveToFirst()     // Catch: android.database.sqlite.SQLiteException -> La8 java.lang.Throwable -> Lc5
            if (r3 != 0) goto L77
            r1.close()
            return r0
        L77:
            int r3 = r1.getInt(r2)     // Catch: android.database.sqlite.SQLiteException -> La8 java.lang.Throwable -> Lc5
            java.lang.Integer r4 = java.lang.Integer.valueOf(r3)     // Catch: android.database.sqlite.SQLiteException -> La8 java.lang.Throwable -> Lc5
            java.lang.Object r4 = r0.get(r4)     // Catch: android.database.sqlite.SQLiteException -> La8 java.lang.Throwable -> Lc5
            java.util.List r4 = (java.util.List) r4     // Catch: android.database.sqlite.SQLiteException -> La8 java.lang.Throwable -> Lc5
            if (r4 != 0) goto L93
            java.util.ArrayList r4 = new java.util.ArrayList     // Catch: android.database.sqlite.SQLiteException -> La8 java.lang.Throwable -> Lc5
            r4.<init>()     // Catch: android.database.sqlite.SQLiteException -> La8 java.lang.Throwable -> Lc5
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)     // Catch: android.database.sqlite.SQLiteException -> La8 java.lang.Throwable -> Lc5
            r0.put(r3, r4)     // Catch: android.database.sqlite.SQLiteException -> La8 java.lang.Throwable -> Lc5
        L93:
            int r3 = r1.getInt(r12)     // Catch: android.database.sqlite.SQLiteException -> La8 java.lang.Throwable -> Lc5
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)     // Catch: android.database.sqlite.SQLiteException -> La8 java.lang.Throwable -> Lc5
            r4.add(r3)     // Catch: android.database.sqlite.SQLiteException -> La8 java.lang.Throwable -> Lc5
            boolean r3 = r1.moveToNext()     // Catch: android.database.sqlite.SQLiteException -> La8 java.lang.Throwable -> Lc5
            if (r3 != 0) goto L77
            r1.close()
            return r0
        La8:
            r0 = move-exception
            goto Lae
        Laa:
            r14 = move-exception
            goto Lc7
        Lac:
            r0 = move-exception
            r1 = r15
        Lae:
            com.google.android.gms.measurement.internal.zzet r2 = r13.h()     // Catch: java.lang.Throwable -> Lc5
            com.google.android.gms.measurement.internal.zzev r2 = r2.H()     // Catch: java.lang.Throwable -> Lc5
            java.lang.String r3 = "Database error querying filters. appId"
            java.lang.Object r14 = com.google.android.gms.measurement.internal.zzet.x(r14)     // Catch: java.lang.Throwable -> Lc5
            r2.c(r3, r14, r0)     // Catch: java.lang.Throwable -> Lc5
            if (r1 == 0) goto Lc4
            r1.close()
        Lc4:
            return r15
        Lc5:
            r14 = move-exception
            r15 = r1
        Lc7:
            if (r15 == 0) goto Lcc
            r15.close()
        Lcc:
            goto Lce
        Lcd:
            throw r14
        Lce:
            goto Lcd
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.c.l0(java.lang.String, java.util.List):java.util.Map");
    }

    public final void m0(String str, String str2) {
        Preconditions.g(str);
        Preconditions.g(str2);
        d();
        t();
        try {
            h().P().b("Deleted user attribute rows", Integer.valueOf(x().delete("user_attributes", "app_id=? and name=?", new String[]{str, str2})));
        } catch (SQLiteException e2) {
            h().H().d("Error deleting user attribute. appId", zzet.x(str), k().B(str2), e2);
        }
    }

    public final long n0(String str) {
        Preconditions.g(str);
        d();
        t();
        try {
            return x().delete("raw_events", "rowid in (select rowid from raw_events where app_id=? order by rowid desc limit -1 offset ?)", new String[]{str, String.valueOf(Math.max(0, Math.min(1000000, n().t(str, zzap.w))))});
        } catch (SQLiteException e2) {
            h().H().c("Error deleting over the limit events. appId", zzet.x(str), e2);
            return 0L;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x00aa  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.google.android.gms.measurement.internal.m7 o0(java.lang.String r19, java.lang.String r20) {
        /*
            r18 = this;
            r8 = r20
            com.google.android.gms.common.internal.Preconditions.g(r19)
            com.google.android.gms.common.internal.Preconditions.g(r20)
            r18.d()
            r18.t()
            r9 = 0
            android.database.sqlite.SQLiteDatabase r10 = r18.x()     // Catch: java.lang.Throwable -> L7f android.database.sqlite.SQLiteException -> L83
            java.lang.String r11 = "user_attributes"
            r0 = 3
            java.lang.String[] r12 = new java.lang.String[r0]     // Catch: java.lang.Throwable -> L7f android.database.sqlite.SQLiteException -> L83
            java.lang.String r0 = "set_timestamp"
            r1 = 0
            r12[r1] = r0     // Catch: java.lang.Throwable -> L7f android.database.sqlite.SQLiteException -> L83
            java.lang.String r0 = "value"
            r2 = 1
            r12[r2] = r0     // Catch: java.lang.Throwable -> L7f android.database.sqlite.SQLiteException -> L83
            java.lang.String r0 = "origin"
            r3 = 2
            r12[r3] = r0     // Catch: java.lang.Throwable -> L7f android.database.sqlite.SQLiteException -> L83
            java.lang.String r13 = "app_id=? and name=?"
            java.lang.String[] r14 = new java.lang.String[r3]     // Catch: java.lang.Throwable -> L7f android.database.sqlite.SQLiteException -> L83
            r14[r1] = r19     // Catch: java.lang.Throwable -> L7f android.database.sqlite.SQLiteException -> L83
            r14[r2] = r8     // Catch: java.lang.Throwable -> L7f android.database.sqlite.SQLiteException -> L83
            r15 = 0
            r16 = 0
            r17 = 0
            android.database.Cursor r10 = r10.query(r11, r12, r13, r14, r15, r16, r17)     // Catch: java.lang.Throwable -> L7f android.database.sqlite.SQLiteException -> L83
            boolean r0 = r10.moveToFirst()     // Catch: java.lang.Throwable -> L77 android.database.sqlite.SQLiteException -> L7b
            if (r0 != 0) goto L42
            r10.close()
            return r9
        L42:
            long r5 = r10.getLong(r1)     // Catch: java.lang.Throwable -> L77 android.database.sqlite.SQLiteException -> L7b
            r11 = r18
            java.lang.Object r7 = r11.F(r10, r2)     // Catch: android.database.sqlite.SQLiteException -> L75 java.lang.Throwable -> La6
            java.lang.String r3 = r10.getString(r3)     // Catch: android.database.sqlite.SQLiteException -> L75 java.lang.Throwable -> La6
            com.google.android.gms.measurement.internal.m7 r0 = new com.google.android.gms.measurement.internal.m7     // Catch: android.database.sqlite.SQLiteException -> L75 java.lang.Throwable -> La6
            r1 = r0
            r2 = r19
            r4 = r20
            r1.<init>(r2, r3, r4, r5, r7)     // Catch: android.database.sqlite.SQLiteException -> L75 java.lang.Throwable -> La6
            boolean r1 = r10.moveToNext()     // Catch: android.database.sqlite.SQLiteException -> L75 java.lang.Throwable -> La6
            if (r1 == 0) goto L71
            com.google.android.gms.measurement.internal.zzet r1 = r18.h()     // Catch: android.database.sqlite.SQLiteException -> L75 java.lang.Throwable -> La6
            com.google.android.gms.measurement.internal.zzev r1 = r1.H()     // Catch: android.database.sqlite.SQLiteException -> L75 java.lang.Throwable -> La6
            java.lang.String r2 = "Got multiple records for user property, expected one. appId"
            java.lang.Object r3 = com.google.android.gms.measurement.internal.zzet.x(r19)     // Catch: android.database.sqlite.SQLiteException -> L75 java.lang.Throwable -> La6
            r1.b(r2, r3)     // Catch: android.database.sqlite.SQLiteException -> L75 java.lang.Throwable -> La6
        L71:
            r10.close()
            return r0
        L75:
            r0 = move-exception
            goto L87
        L77:
            r0 = move-exception
            r11 = r18
            goto La7
        L7b:
            r0 = move-exception
            r11 = r18
            goto L87
        L7f:
            r0 = move-exception
            r11 = r18
            goto La8
        L83:
            r0 = move-exception
            r11 = r18
            r10 = r9
        L87:
            com.google.android.gms.measurement.internal.zzet r1 = r18.h()     // Catch: java.lang.Throwable -> La6
            com.google.android.gms.measurement.internal.zzev r1 = r1.H()     // Catch: java.lang.Throwable -> La6
            java.lang.String r2 = "Error querying user property. appId"
            java.lang.Object r3 = com.google.android.gms.measurement.internal.zzet.x(r19)     // Catch: java.lang.Throwable -> La6
            com.google.android.gms.measurement.internal.zzer r4 = r18.k()     // Catch: java.lang.Throwable -> La6
            java.lang.String r4 = r4.B(r8)     // Catch: java.lang.Throwable -> La6
            r1.d(r2, r3, r4, r0)     // Catch: java.lang.Throwable -> La6
            if (r10 == 0) goto La5
            r10.close()
        La5:
            return r9
        La6:
            r0 = move-exception
        La7:
            r9 = r10
        La8:
            if (r9 == 0) goto Lad
            r9.close()
        Lad:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.c.o0(java.lang.String, java.lang.String):com.google.android.gms.measurement.internal.m7");
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x014e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.google.android.gms.measurement.internal.zzv q0(java.lang.String r33, java.lang.String r34) {
        /*
            Method dump skipped, instructions count: 338
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.c.q0(java.lang.String, java.lang.String):com.google.android.gms.measurement.internal.zzv");
    }

    /* JADX WARN: Not initialized variable reg: 1, insn: 0x0072: MOVE (r0 I:??[OBJECT, ARRAY]) = (r1 I:??[OBJECT, ARRAY]), block:B:23:0x0072 */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0075  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final byte[] r0(java.lang.String r12) {
        /*
            r11 = this;
            com.google.android.gms.common.internal.Preconditions.g(r12)
            r11.d()
            r11.t()
            r0 = 0
            android.database.sqlite.SQLiteDatabase r1 = r11.x()     // Catch: java.lang.Throwable -> L56 android.database.sqlite.SQLiteException -> L58
            java.lang.String r2 = "apps"
            r3 = 1
            java.lang.String[] r4 = new java.lang.String[r3]     // Catch: java.lang.Throwable -> L56 android.database.sqlite.SQLiteException -> L58
            java.lang.String r5 = "remote_config"
            r9 = 0
            r4[r9] = r5     // Catch: java.lang.Throwable -> L56 android.database.sqlite.SQLiteException -> L58
            java.lang.String r5 = "app_id=?"
            java.lang.String[] r6 = new java.lang.String[r3]     // Catch: java.lang.Throwable -> L56 android.database.sqlite.SQLiteException -> L58
            r6[r9] = r12     // Catch: java.lang.Throwable -> L56 android.database.sqlite.SQLiteException -> L58
            r7 = 0
            r8 = 0
            r10 = 0
            r3 = r4
            r4 = r5
            r5 = r6
            r6 = r7
            r7 = r8
            r8 = r10
            android.database.Cursor r1 = r1.query(r2, r3, r4, r5, r6, r7, r8)     // Catch: java.lang.Throwable -> L56 android.database.sqlite.SQLiteException -> L58
            boolean r2 = r1.moveToFirst()     // Catch: android.database.sqlite.SQLiteException -> L54 java.lang.Throwable -> L71
            if (r2 != 0) goto L35
            r1.close()
            return r0
        L35:
            byte[] r2 = r1.getBlob(r9)     // Catch: android.database.sqlite.SQLiteException -> L54 java.lang.Throwable -> L71
            boolean r3 = r1.moveToNext()     // Catch: android.database.sqlite.SQLiteException -> L54 java.lang.Throwable -> L71
            if (r3 == 0) goto L50
            com.google.android.gms.measurement.internal.zzet r3 = r11.h()     // Catch: android.database.sqlite.SQLiteException -> L54 java.lang.Throwable -> L71
            com.google.android.gms.measurement.internal.zzev r3 = r3.H()     // Catch: android.database.sqlite.SQLiteException -> L54 java.lang.Throwable -> L71
            java.lang.String r4 = "Got multiple records for app config, expected one. appId"
            java.lang.Object r5 = com.google.android.gms.measurement.internal.zzet.x(r12)     // Catch: android.database.sqlite.SQLiteException -> L54 java.lang.Throwable -> L71
            r3.b(r4, r5)     // Catch: android.database.sqlite.SQLiteException -> L54 java.lang.Throwable -> L71
        L50:
            r1.close()
            return r2
        L54:
            r2 = move-exception
            goto L5a
        L56:
            r12 = move-exception
            goto L73
        L58:
            r2 = move-exception
            r1 = r0
        L5a:
            com.google.android.gms.measurement.internal.zzet r3 = r11.h()     // Catch: java.lang.Throwable -> L71
            com.google.android.gms.measurement.internal.zzev r3 = r3.H()     // Catch: java.lang.Throwable -> L71
            java.lang.String r4 = "Error querying remote config. appId"
            java.lang.Object r12 = com.google.android.gms.measurement.internal.zzet.x(r12)     // Catch: java.lang.Throwable -> L71
            r3.c(r4, r12, r2)     // Catch: java.lang.Throwable -> L71
            if (r1 == 0) goto L70
            r1.close()
        L70:
            return r0
        L71:
            r12 = move-exception
            r0 = r1
        L73:
            if (r0 == 0) goto L78
            r0.close()
        L78:
            throw r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.c.r0(java.lang.String):byte[]");
    }

    public final int s0(String str, String str2) {
        Preconditions.g(str);
        Preconditions.g(str2);
        d();
        t();
        try {
            return x().delete("conditional_properties", "app_id=? and name=?", new String[]{str, str2});
        } catch (SQLiteException e2) {
            h().H().d("Error deleting conditional property", zzet.x(str), k().B(str2), e2);
            return 0;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0082  */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r2v2 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    final java.util.Map<java.lang.Integer, java.util.List<java.lang.Integer>> t0(java.lang.String r8) {
        /*
            r7 = this;
            r7.t()
            r7.d()
            com.google.android.gms.common.internal.Preconditions.g(r8)
            c.e.a r0 = new c.e.a
            r0.<init>()
            android.database.sqlite.SQLiteDatabase r1 = r7.x()
            r2 = 0
            java.lang.String r3 = "select audience_id, filter_id from event_filters where app_id = ? and session_scoped = 1 UNION select audience_id, filter_id from property_filters where app_id = ? and session_scoped = 1;"
            r4 = 2
            java.lang.String[] r4 = new java.lang.String[r4]     // Catch: java.lang.Throwable -> L63 android.database.sqlite.SQLiteException -> L65
            r5 = 0
            r4[r5] = r8     // Catch: java.lang.Throwable -> L63 android.database.sqlite.SQLiteException -> L65
            r6 = 1
            r4[r6] = r8     // Catch: java.lang.Throwable -> L63 android.database.sqlite.SQLiteException -> L65
            android.database.Cursor r1 = r1.rawQuery(r3, r4)     // Catch: java.lang.Throwable -> L63 android.database.sqlite.SQLiteException -> L65
            boolean r3 = r1.moveToFirst()     // Catch: android.database.sqlite.SQLiteException -> L61 java.lang.Throwable -> L7e
            if (r3 != 0) goto L30
            java.util.Map r8 = java.util.Collections.emptyMap()     // Catch: android.database.sqlite.SQLiteException -> L61 java.lang.Throwable -> L7e
            r1.close()
            return r8
        L30:
            int r3 = r1.getInt(r5)     // Catch: android.database.sqlite.SQLiteException -> L61 java.lang.Throwable -> L7e
            java.lang.Integer r4 = java.lang.Integer.valueOf(r3)     // Catch: android.database.sqlite.SQLiteException -> L61 java.lang.Throwable -> L7e
            java.lang.Object r4 = r0.get(r4)     // Catch: android.database.sqlite.SQLiteException -> L61 java.lang.Throwable -> L7e
            java.util.List r4 = (java.util.List) r4     // Catch: android.database.sqlite.SQLiteException -> L61 java.lang.Throwable -> L7e
            if (r4 != 0) goto L4c
            java.util.ArrayList r4 = new java.util.ArrayList     // Catch: android.database.sqlite.SQLiteException -> L61 java.lang.Throwable -> L7e
            r4.<init>()     // Catch: android.database.sqlite.SQLiteException -> L61 java.lang.Throwable -> L7e
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)     // Catch: android.database.sqlite.SQLiteException -> L61 java.lang.Throwable -> L7e
            r0.put(r3, r4)     // Catch: android.database.sqlite.SQLiteException -> L61 java.lang.Throwable -> L7e
        L4c:
            int r3 = r1.getInt(r6)     // Catch: android.database.sqlite.SQLiteException -> L61 java.lang.Throwable -> L7e
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)     // Catch: android.database.sqlite.SQLiteException -> L61 java.lang.Throwable -> L7e
            r4.add(r3)     // Catch: android.database.sqlite.SQLiteException -> L61 java.lang.Throwable -> L7e
            boolean r3 = r1.moveToNext()     // Catch: android.database.sqlite.SQLiteException -> L61 java.lang.Throwable -> L7e
            if (r3 != 0) goto L30
            r1.close()
            return r0
        L61:
            r0 = move-exception
            goto L67
        L63:
            r8 = move-exception
            goto L80
        L65:
            r0 = move-exception
            r1 = r2
        L67:
            com.google.android.gms.measurement.internal.zzet r3 = r7.h()     // Catch: java.lang.Throwable -> L7e
            com.google.android.gms.measurement.internal.zzev r3 = r3.H()     // Catch: java.lang.Throwable -> L7e
            java.lang.String r4 = "Database error querying scoped filters. appId"
            java.lang.Object r8 = com.google.android.gms.measurement.internal.zzet.x(r8)     // Catch: java.lang.Throwable -> L7e
            r3.c(r4, r8, r0)     // Catch: java.lang.Throwable -> L7e
            if (r1 == 0) goto L7d
            r1.close()
        L7d:
            return r2
        L7e:
            r8 = move-exception
            r2 = r1
        L80:
            if (r2 == 0) goto L85
            r2.close()
        L85:
            goto L87
        L86:
            throw r8
        L87:
            goto L86
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.c.t0(java.lang.String):java.util.Map");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:34:0x009c  */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r8v2 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    final java.util.Map<java.lang.Integer, com.google.android.gms.internal.measurement.zzbr.zzi> u0(java.lang.String r12) {
        /*
            r11 = this;
            r11.t()
            r11.d()
            com.google.android.gms.common.internal.Preconditions.g(r12)
            android.database.sqlite.SQLiteDatabase r0 = r11.x()
            r8 = 0
            java.lang.String r1 = "audience_filter_values"
            r2 = 2
            java.lang.String[] r2 = new java.lang.String[r2]     // Catch: java.lang.Throwable -> L7d android.database.sqlite.SQLiteException -> L7f
            java.lang.String r3 = "audience_id"
            r9 = 0
            r2[r9] = r3     // Catch: java.lang.Throwable -> L7d android.database.sqlite.SQLiteException -> L7f
            java.lang.String r3 = "current_results"
            r10 = 1
            r2[r10] = r3     // Catch: java.lang.Throwable -> L7d android.database.sqlite.SQLiteException -> L7f
            java.lang.String r3 = "app_id=?"
            java.lang.String[] r4 = new java.lang.String[r10]     // Catch: java.lang.Throwable -> L7d android.database.sqlite.SQLiteException -> L7f
            r4[r9] = r12     // Catch: java.lang.Throwable -> L7d android.database.sqlite.SQLiteException -> L7f
            r5 = 0
            r6 = 0
            r7 = 0
            android.database.Cursor r0 = r0.query(r1, r2, r3, r4, r5, r6, r7)     // Catch: java.lang.Throwable -> L7d android.database.sqlite.SQLiteException -> L7f
            boolean r1 = r0.moveToFirst()     // Catch: android.database.sqlite.SQLiteException -> L7b java.lang.Throwable -> L98
            if (r1 != 0) goto L34
            r0.close()
            return r8
        L34:
            c.e.a r1 = new c.e.a     // Catch: android.database.sqlite.SQLiteException -> L7b java.lang.Throwable -> L98
            r1.<init>()     // Catch: android.database.sqlite.SQLiteException -> L7b java.lang.Throwable -> L98
        L39:
            int r2 = r0.getInt(r9)     // Catch: android.database.sqlite.SQLiteException -> L7b java.lang.Throwable -> L98
            byte[] r3 = r0.getBlob(r10)     // Catch: android.database.sqlite.SQLiteException -> L7b java.lang.Throwable -> L98
            com.google.android.gms.internal.measurement.zzbr$zzi$zza r4 = com.google.android.gms.internal.measurement.zzbr.zzi.a0()     // Catch: java.io.IOException -> L5b android.database.sqlite.SQLiteException -> L7b java.lang.Throwable -> L98
            com.google.android.gms.internal.measurement.zzgn r3 = com.google.android.gms.measurement.internal.zzkg.A(r4, r3)     // Catch: java.io.IOException -> L5b android.database.sqlite.SQLiteException -> L7b java.lang.Throwable -> L98
            com.google.android.gms.internal.measurement.zzbr$zzi$zza r3 = (com.google.android.gms.internal.measurement.zzbr.zzi.zza) r3     // Catch: java.io.IOException -> L5b android.database.sqlite.SQLiteException -> L7b java.lang.Throwable -> L98
            com.google.android.gms.internal.measurement.zzgo r3 = r3.y()     // Catch: java.io.IOException -> L5b android.database.sqlite.SQLiteException -> L7b java.lang.Throwable -> L98
            com.google.android.gms.internal.measurement.zzfd r3 = (com.google.android.gms.internal.measurement.zzfd) r3     // Catch: java.io.IOException -> L5b android.database.sqlite.SQLiteException -> L7b java.lang.Throwable -> L98
            com.google.android.gms.internal.measurement.zzbr$zzi r3 = (com.google.android.gms.internal.measurement.zzbr.zzi) r3     // Catch: java.io.IOException -> L5b android.database.sqlite.SQLiteException -> L7b java.lang.Throwable -> L98
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)     // Catch: android.database.sqlite.SQLiteException -> L7b java.lang.Throwable -> L98
            r1.put(r2, r3)     // Catch: android.database.sqlite.SQLiteException -> L7b java.lang.Throwable -> L98
            goto L71
        L5b:
            r3 = move-exception
            com.google.android.gms.measurement.internal.zzet r4 = r11.h()     // Catch: android.database.sqlite.SQLiteException -> L7b java.lang.Throwable -> L98
            com.google.android.gms.measurement.internal.zzev r4 = r4.H()     // Catch: android.database.sqlite.SQLiteException -> L7b java.lang.Throwable -> L98
            java.lang.String r5 = "Failed to merge filter results. appId, audienceId, error"
            java.lang.Object r6 = com.google.android.gms.measurement.internal.zzet.x(r12)     // Catch: android.database.sqlite.SQLiteException -> L7b java.lang.Throwable -> L98
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)     // Catch: android.database.sqlite.SQLiteException -> L7b java.lang.Throwable -> L98
            r4.d(r5, r6, r2, r3)     // Catch: android.database.sqlite.SQLiteException -> L7b java.lang.Throwable -> L98
        L71:
            boolean r2 = r0.moveToNext()     // Catch: android.database.sqlite.SQLiteException -> L7b java.lang.Throwable -> L98
            if (r2 != 0) goto L39
            r0.close()
            return r1
        L7b:
            r1 = move-exception
            goto L81
        L7d:
            r12 = move-exception
            goto L9a
        L7f:
            r1 = move-exception
            r0 = r8
        L81:
            com.google.android.gms.measurement.internal.zzet r2 = r11.h()     // Catch: java.lang.Throwable -> L98
            com.google.android.gms.measurement.internal.zzev r2 = r2.H()     // Catch: java.lang.Throwable -> L98
            java.lang.String r3 = "Database error querying filter results. appId"
            java.lang.Object r12 = com.google.android.gms.measurement.internal.zzet.x(r12)     // Catch: java.lang.Throwable -> L98
            r2.c(r3, r12, r1)     // Catch: java.lang.Throwable -> L98
            if (r0 == 0) goto L97
            r0.close()
        L97:
            return r8
        L98:
            r12 = move-exception
            r8 = r0
        L9a:
            if (r8 == 0) goto L9f
            r8.close()
        L9f:
            goto La1
        La0:
            throw r12
        La1:
            goto La0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.c.u0(java.lang.String):java.util.Map");
    }

    @Override // com.google.android.gms.measurement.internal.f7
    protected final boolean v() {
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00b9  */
    /* JADX WARN: Type inference failed for: r9v0 */
    /* JADX WARN: Type inference failed for: r9v1, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r9v2 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    final java.util.Map<java.lang.Integer, java.util.List<com.google.android.gms.internal.measurement.zzbj.zzb>> v0(java.lang.String r13, java.lang.String r14) {
        /*
            r12 = this;
            r12.t()
            r12.d()
            com.google.android.gms.common.internal.Preconditions.g(r13)
            com.google.android.gms.common.internal.Preconditions.g(r14)
            c.e.a r0 = new c.e.a
            r0.<init>()
            android.database.sqlite.SQLiteDatabase r1 = r12.x()
            r9 = 0
            java.lang.String r2 = "event_filters"
            r3 = 2
            java.lang.String[] r4 = new java.lang.String[r3]     // Catch: java.lang.Throwable -> L9a android.database.sqlite.SQLiteException -> L9c
            java.lang.String r5 = "audience_id"
            r10 = 0
            r4[r10] = r5     // Catch: java.lang.Throwable -> L9a android.database.sqlite.SQLiteException -> L9c
            java.lang.String r5 = "data"
            r11 = 1
            r4[r11] = r5     // Catch: java.lang.Throwable -> L9a android.database.sqlite.SQLiteException -> L9c
            java.lang.String r5 = "app_id=? AND event_name=?"
            java.lang.String[] r6 = new java.lang.String[r3]     // Catch: java.lang.Throwable -> L9a android.database.sqlite.SQLiteException -> L9c
            r6[r10] = r13     // Catch: java.lang.Throwable -> L9a android.database.sqlite.SQLiteException -> L9c
            r6[r11] = r14     // Catch: java.lang.Throwable -> L9a android.database.sqlite.SQLiteException -> L9c
            r14 = 0
            r7 = 0
            r8 = 0
            r3 = r4
            r4 = r5
            r5 = r6
            r6 = r14
            android.database.Cursor r14 = r1.query(r2, r3, r4, r5, r6, r7, r8)     // Catch: java.lang.Throwable -> L9a android.database.sqlite.SQLiteException -> L9c
            boolean r1 = r14.moveToFirst()     // Catch: android.database.sqlite.SQLiteException -> L98 java.lang.Throwable -> Lb5
            if (r1 != 0) goto L46
            java.util.Map r13 = java.util.Collections.emptyMap()     // Catch: android.database.sqlite.SQLiteException -> L98 java.lang.Throwable -> Lb5
            r14.close()
            return r13
        L46:
            byte[] r1 = r14.getBlob(r11)     // Catch: android.database.sqlite.SQLiteException -> L98 java.lang.Throwable -> Lb5
            com.google.android.gms.internal.measurement.zzbj$zzb$zza r2 = com.google.android.gms.internal.measurement.zzbj.zzb.R()     // Catch: java.io.IOException -> L7c android.database.sqlite.SQLiteException -> L98 java.lang.Throwable -> Lb5
            com.google.android.gms.internal.measurement.zzgn r1 = com.google.android.gms.measurement.internal.zzkg.A(r2, r1)     // Catch: java.io.IOException -> L7c android.database.sqlite.SQLiteException -> L98 java.lang.Throwable -> Lb5
            com.google.android.gms.internal.measurement.zzbj$zzb$zza r1 = (com.google.android.gms.internal.measurement.zzbj.zzb.zza) r1     // Catch: java.io.IOException -> L7c android.database.sqlite.SQLiteException -> L98 java.lang.Throwable -> Lb5
            com.google.android.gms.internal.measurement.zzgo r1 = r1.y()     // Catch: java.io.IOException -> L7c android.database.sqlite.SQLiteException -> L98 java.lang.Throwable -> Lb5
            com.google.android.gms.internal.measurement.zzfd r1 = (com.google.android.gms.internal.measurement.zzfd) r1     // Catch: java.io.IOException -> L7c android.database.sqlite.SQLiteException -> L98 java.lang.Throwable -> Lb5
            com.google.android.gms.internal.measurement.zzbj$zzb r1 = (com.google.android.gms.internal.measurement.zzbj.zzb) r1     // Catch: java.io.IOException -> L7c android.database.sqlite.SQLiteException -> L98 java.lang.Throwable -> Lb5
            int r2 = r14.getInt(r10)     // Catch: android.database.sqlite.SQLiteException -> L98 java.lang.Throwable -> Lb5
            java.lang.Integer r3 = java.lang.Integer.valueOf(r2)     // Catch: android.database.sqlite.SQLiteException -> L98 java.lang.Throwable -> Lb5
            java.lang.Object r3 = r0.get(r3)     // Catch: android.database.sqlite.SQLiteException -> L98 java.lang.Throwable -> Lb5
            java.util.List r3 = (java.util.List) r3     // Catch: android.database.sqlite.SQLiteException -> L98 java.lang.Throwable -> Lb5
            if (r3 != 0) goto L78
            java.util.ArrayList r3 = new java.util.ArrayList     // Catch: android.database.sqlite.SQLiteException -> L98 java.lang.Throwable -> Lb5
            r3.<init>()     // Catch: android.database.sqlite.SQLiteException -> L98 java.lang.Throwable -> Lb5
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)     // Catch: android.database.sqlite.SQLiteException -> L98 java.lang.Throwable -> Lb5
            r0.put(r2, r3)     // Catch: android.database.sqlite.SQLiteException -> L98 java.lang.Throwable -> Lb5
        L78:
            r3.add(r1)     // Catch: android.database.sqlite.SQLiteException -> L98 java.lang.Throwable -> Lb5
            goto L8e
        L7c:
            r1 = move-exception
            com.google.android.gms.measurement.internal.zzet r2 = r12.h()     // Catch: android.database.sqlite.SQLiteException -> L98 java.lang.Throwable -> Lb5
            com.google.android.gms.measurement.internal.zzev r2 = r2.H()     // Catch: android.database.sqlite.SQLiteException -> L98 java.lang.Throwable -> Lb5
            java.lang.String r3 = "Failed to merge filter. appId"
            java.lang.Object r4 = com.google.android.gms.measurement.internal.zzet.x(r13)     // Catch: android.database.sqlite.SQLiteException -> L98 java.lang.Throwable -> Lb5
            r2.c(r3, r4, r1)     // Catch: android.database.sqlite.SQLiteException -> L98 java.lang.Throwable -> Lb5
        L8e:
            boolean r1 = r14.moveToNext()     // Catch: android.database.sqlite.SQLiteException -> L98 java.lang.Throwable -> Lb5
            if (r1 != 0) goto L46
            r14.close()
            return r0
        L98:
            r0 = move-exception
            goto L9e
        L9a:
            r13 = move-exception
            goto Lb7
        L9c:
            r0 = move-exception
            r14 = r9
        L9e:
            com.google.android.gms.measurement.internal.zzet r1 = r12.h()     // Catch: java.lang.Throwable -> Lb5
            com.google.android.gms.measurement.internal.zzev r1 = r1.H()     // Catch: java.lang.Throwable -> Lb5
            java.lang.String r2 = "Database error querying filters. appId"
            java.lang.Object r13 = com.google.android.gms.measurement.internal.zzet.x(r13)     // Catch: java.lang.Throwable -> Lb5
            r1.c(r2, r13, r0)     // Catch: java.lang.Throwable -> Lb5
            if (r14 == 0) goto Lb4
            r14.close()
        Lb4:
            return r9
        Lb5:
            r13 = move-exception
            r9 = r14
        Lb7:
            if (r9 == 0) goto Lbc
            r9.close()
        Lbc:
            goto Lbe
        Lbd:
            throw r13
        Lbe:
            goto Lbd
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.c.v0(java.lang.String, java.lang.String):java.util.Map");
    }

    public final void w() {
        t();
        x().setTransactionSuccessful();
    }

    public final void w0() {
        t();
        x().beginTransaction();
    }

    @VisibleForTesting
    final SQLiteDatabase x() {
        d();
        try {
            return this.l.getWritableDatabase();
        } catch (SQLiteException e2) {
            h().K().b("Error opening database", e2);
            throw e2;
        }
    }

    public final long x0(String str) {
        Preconditions.g(str);
        return A("select count(1) from events where app_id=? and name not like '!_%' escape '!'", new String[]{str}, 0L);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:22:0x003d  */
    /* JADX WARN: Type inference failed for: r0v0, types: [android.database.sqlite.SQLiteDatabase] */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v4, types: [android.database.Cursor] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String y() {
        /*
            r6 = this;
            android.database.sqlite.SQLiteDatabase r0 = r6.x()
            r1 = 0
            java.lang.String r2 = "select app_id from queue order by has_realtime desc, rowid asc limit 1;"
            android.database.Cursor r0 = r0.rawQuery(r2, r1)     // Catch: java.lang.Throwable -> L20 android.database.sqlite.SQLiteException -> L25
            boolean r2 = r0.moveToFirst()     // Catch: android.database.sqlite.SQLiteException -> L1e java.lang.Throwable -> L3a
            if (r2 == 0) goto L1a
            r2 = 0
            java.lang.String r1 = r0.getString(r2)     // Catch: android.database.sqlite.SQLiteException -> L1e java.lang.Throwable -> L3a
            r0.close()
            return r1
        L1a:
            r0.close()
            return r1
        L1e:
            r2 = move-exception
            goto L27
        L20:
            r0 = move-exception
            r5 = r1
            r1 = r0
            r0 = r5
            goto L3b
        L25:
            r2 = move-exception
            r0 = r1
        L27:
            com.google.android.gms.measurement.internal.zzet r3 = r6.h()     // Catch: java.lang.Throwable -> L3a
            com.google.android.gms.measurement.internal.zzev r3 = r3.H()     // Catch: java.lang.Throwable -> L3a
            java.lang.String r4 = "Database error getting next bundle app id"
            r3.b(r4, r2)     // Catch: java.lang.Throwable -> L3a
            if (r0 == 0) goto L39
            r0.close()
        L39:
            return r1
        L3a:
            r1 = move-exception
        L3b:
            if (r0 == 0) goto L40
            r0.close()
        L40:
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.c.y():java.lang.String");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00b9  */
    /* JADX WARN: Type inference failed for: r9v0 */
    /* JADX WARN: Type inference failed for: r9v1, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r9v2 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    final java.util.Map<java.lang.Integer, java.util.List<com.google.android.gms.internal.measurement.zzbj.zze>> y0(java.lang.String r13, java.lang.String r14) {
        /*
            r12 = this;
            r12.t()
            r12.d()
            com.google.android.gms.common.internal.Preconditions.g(r13)
            com.google.android.gms.common.internal.Preconditions.g(r14)
            c.e.a r0 = new c.e.a
            r0.<init>()
            android.database.sqlite.SQLiteDatabase r1 = r12.x()
            r9 = 0
            java.lang.String r2 = "property_filters"
            r3 = 2
            java.lang.String[] r4 = new java.lang.String[r3]     // Catch: java.lang.Throwable -> L9a android.database.sqlite.SQLiteException -> L9c
            java.lang.String r5 = "audience_id"
            r10 = 0
            r4[r10] = r5     // Catch: java.lang.Throwable -> L9a android.database.sqlite.SQLiteException -> L9c
            java.lang.String r5 = "data"
            r11 = 1
            r4[r11] = r5     // Catch: java.lang.Throwable -> L9a android.database.sqlite.SQLiteException -> L9c
            java.lang.String r5 = "app_id=? AND property_name=?"
            java.lang.String[] r6 = new java.lang.String[r3]     // Catch: java.lang.Throwable -> L9a android.database.sqlite.SQLiteException -> L9c
            r6[r10] = r13     // Catch: java.lang.Throwable -> L9a android.database.sqlite.SQLiteException -> L9c
            r6[r11] = r14     // Catch: java.lang.Throwable -> L9a android.database.sqlite.SQLiteException -> L9c
            r14 = 0
            r7 = 0
            r8 = 0
            r3 = r4
            r4 = r5
            r5 = r6
            r6 = r14
            android.database.Cursor r14 = r1.query(r2, r3, r4, r5, r6, r7, r8)     // Catch: java.lang.Throwable -> L9a android.database.sqlite.SQLiteException -> L9c
            boolean r1 = r14.moveToFirst()     // Catch: android.database.sqlite.SQLiteException -> L98 java.lang.Throwable -> Lb5
            if (r1 != 0) goto L46
            java.util.Map r13 = java.util.Collections.emptyMap()     // Catch: android.database.sqlite.SQLiteException -> L98 java.lang.Throwable -> Lb5
            r14.close()
            return r13
        L46:
            byte[] r1 = r14.getBlob(r11)     // Catch: android.database.sqlite.SQLiteException -> L98 java.lang.Throwable -> Lb5
            com.google.android.gms.internal.measurement.zzbj$zze$zza r2 = com.google.android.gms.internal.measurement.zzbj.zze.L()     // Catch: java.io.IOException -> L7c android.database.sqlite.SQLiteException -> L98 java.lang.Throwable -> Lb5
            com.google.android.gms.internal.measurement.zzgn r1 = com.google.android.gms.measurement.internal.zzkg.A(r2, r1)     // Catch: java.io.IOException -> L7c android.database.sqlite.SQLiteException -> L98 java.lang.Throwable -> Lb5
            com.google.android.gms.internal.measurement.zzbj$zze$zza r1 = (com.google.android.gms.internal.measurement.zzbj.zze.zza) r1     // Catch: java.io.IOException -> L7c android.database.sqlite.SQLiteException -> L98 java.lang.Throwable -> Lb5
            com.google.android.gms.internal.measurement.zzgo r1 = r1.y()     // Catch: java.io.IOException -> L7c android.database.sqlite.SQLiteException -> L98 java.lang.Throwable -> Lb5
            com.google.android.gms.internal.measurement.zzfd r1 = (com.google.android.gms.internal.measurement.zzfd) r1     // Catch: java.io.IOException -> L7c android.database.sqlite.SQLiteException -> L98 java.lang.Throwable -> Lb5
            com.google.android.gms.internal.measurement.zzbj$zze r1 = (com.google.android.gms.internal.measurement.zzbj.zze) r1     // Catch: java.io.IOException -> L7c android.database.sqlite.SQLiteException -> L98 java.lang.Throwable -> Lb5
            int r2 = r14.getInt(r10)     // Catch: android.database.sqlite.SQLiteException -> L98 java.lang.Throwable -> Lb5
            java.lang.Integer r3 = java.lang.Integer.valueOf(r2)     // Catch: android.database.sqlite.SQLiteException -> L98 java.lang.Throwable -> Lb5
            java.lang.Object r3 = r0.get(r3)     // Catch: android.database.sqlite.SQLiteException -> L98 java.lang.Throwable -> Lb5
            java.util.List r3 = (java.util.List) r3     // Catch: android.database.sqlite.SQLiteException -> L98 java.lang.Throwable -> Lb5
            if (r3 != 0) goto L78
            java.util.ArrayList r3 = new java.util.ArrayList     // Catch: android.database.sqlite.SQLiteException -> L98 java.lang.Throwable -> Lb5
            r3.<init>()     // Catch: android.database.sqlite.SQLiteException -> L98 java.lang.Throwable -> Lb5
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)     // Catch: android.database.sqlite.SQLiteException -> L98 java.lang.Throwable -> Lb5
            r0.put(r2, r3)     // Catch: android.database.sqlite.SQLiteException -> L98 java.lang.Throwable -> Lb5
        L78:
            r3.add(r1)     // Catch: android.database.sqlite.SQLiteException -> L98 java.lang.Throwable -> Lb5
            goto L8e
        L7c:
            r1 = move-exception
            com.google.android.gms.measurement.internal.zzet r2 = r12.h()     // Catch: android.database.sqlite.SQLiteException -> L98 java.lang.Throwable -> Lb5
            com.google.android.gms.measurement.internal.zzev r2 = r2.H()     // Catch: android.database.sqlite.SQLiteException -> L98 java.lang.Throwable -> Lb5
            java.lang.String r3 = "Failed to merge filter"
            java.lang.Object r4 = com.google.android.gms.measurement.internal.zzet.x(r13)     // Catch: android.database.sqlite.SQLiteException -> L98 java.lang.Throwable -> Lb5
            r2.c(r3, r4, r1)     // Catch: android.database.sqlite.SQLiteException -> L98 java.lang.Throwable -> Lb5
        L8e:
            boolean r1 = r14.moveToNext()     // Catch: android.database.sqlite.SQLiteException -> L98 java.lang.Throwable -> Lb5
            if (r1 != 0) goto L46
            r14.close()
            return r0
        L98:
            r0 = move-exception
            goto L9e
        L9a:
            r13 = move-exception
            goto Lb7
        L9c:
            r0 = move-exception
            r14 = r9
        L9e:
            com.google.android.gms.measurement.internal.zzet r1 = r12.h()     // Catch: java.lang.Throwable -> Lb5
            com.google.android.gms.measurement.internal.zzev r1 = r1.H()     // Catch: java.lang.Throwable -> Lb5
            java.lang.String r2 = "Database error querying filters. appId"
            java.lang.Object r13 = com.google.android.gms.measurement.internal.zzet.x(r13)     // Catch: java.lang.Throwable -> Lb5
            r1.c(r2, r13, r0)     // Catch: java.lang.Throwable -> Lb5
            if (r14 == 0) goto Lb4
            r14.close()
        Lb4:
            return r9
        Lb5:
            r13 = move-exception
            r9 = r14
        Lb7:
            if (r9 == 0) goto Lbc
            r9.close()
        Lbc:
            goto Lbe
        Lbd:
            throw r13
        Lbe:
            goto Lbd
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.c.y0(java.lang.String, java.lang.String):java.util.Map");
    }

    public final long z(zzbr.zzg zzgVar) throws IOException {
        d();
        t();
        Preconditions.k(zzgVar);
        Preconditions.g(zzgVar.L2());
        byte[] j2 = zzgVar.j();
        long x = p().x(j2);
        ContentValues contentValues = new ContentValues();
        contentValues.put(RateAndReviewsFragment.BundleCons.APP_ID, zzgVar.L2());
        contentValues.put("metadata_fingerprint", Long.valueOf(x));
        contentValues.put("metadata", j2);
        try {
            x().insertWithOnConflict("raw_events_metadata", null, contentValues, 4);
            return x;
        } catch (SQLiteException e2) {
            h().H().c("Error storing raw event metadata. appId", zzet.x(zzgVar.L2()), e2);
            throw e2;
        }
    }

    @VisibleForTesting
    protected final long z0(String str, String str2) {
        long A;
        Preconditions.g(str);
        Preconditions.g(str2);
        d();
        t();
        SQLiteDatabase x = x();
        x.beginTransaction();
        long j2 = 0;
        try {
            StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 32);
            sb.append("select ");
            sb.append(str2);
            sb.append(" from app2 where app_id=?");
            try {
                try {
                    A = A(sb.toString(), new String[]{str}, -1L);
                    if (A == -1) {
                        ContentValues contentValues = new ContentValues();
                        contentValues.put(RateAndReviewsFragment.BundleCons.APP_ID, str);
                        contentValues.put("first_open_count", (Integer) 0);
                        contentValues.put("previous_install_count", (Integer) 0);
                        if (x.insertWithOnConflict("app2", null, contentValues, 5) == -1) {
                            h().H().c("Failed to insert column (got -1). appId", zzet.x(str), str2);
                            x.endTransaction();
                            return -1L;
                        }
                        A = 0;
                    }
                } catch (SQLiteException e2) {
                    e = e2;
                }
                try {
                    ContentValues contentValues2 = new ContentValues();
                    contentValues2.put(RateAndReviewsFragment.BundleCons.APP_ID, str);
                    contentValues2.put(str2, Long.valueOf(1 + A));
                    if (x.update("app2", contentValues2, "app_id = ?", new String[]{str}) == 0) {
                        h().H().c("Failed to update column (got 0). appId", zzet.x(str), str2);
                        x.endTransaction();
                        return -1L;
                    }
                    x.setTransactionSuccessful();
                    x.endTransaction();
                    return A;
                } catch (SQLiteException e3) {
                    e = e3;
                    j2 = A;
                    h().H().d("Error inserting column. appId", zzet.x(str), str2, e);
                    x.endTransaction();
                    return j2;
                }
            } catch (Throwable th) {
                th = th;
                x.endTransaction();
                throw th;
            }
        } catch (SQLiteException e4) {
            e = e4;
        } catch (Throwable th2) {
            th = th2;
        }
    }
}
