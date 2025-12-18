package com.google.firebase.sessions.settings;

import androidx.datastore.core.e;
import c.l.b.i.d;
import c.l.b.i.f;
import cm.aptoide.pt.database.room.RoomNotification;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.j.internal.ContinuationImpl;
import kotlin.coroutines.j.internal.DebugMetadata;
import kotlin.coroutines.j.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.m;
import kotlin.o;
import kotlin.u;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.i;
import okhttp3.HttpUrl;

/* compiled from: SettingsCache.kt */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\t\n\u0002\b\n\b\u0000\u0018\u0000 .2\u00020\u0001:\u0001.B\u0013\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0002\u0010\u0005J\r\u0010\b\u001a\u00020\tH\u0000¢\u0006\u0002\b\nJ\u0013\u0010\u000b\u001a\u00020\fH\u0081@ø\u0001\u0000¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\u0002\u0010\u0011J\r\u0010\u0012\u001a\u0004\u0018\u00010\u0013¢\u0006\u0002\u0010\u0014J\r\u0010\u0015\u001a\u0004\u0018\u00010\t¢\u0006\u0002\u0010\u0016J/\u0010\u0017\u001a\u00020\f\"\u0004\b\u0000\u0010\u00182\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u0002H\u00180\u001a2\b\u0010\u001b\u001a\u0004\u0018\u0001H\u0018H\u0082@ø\u0001\u0000¢\u0006\u0002\u0010\u001cJ\u001b\u0010\u001d\u001a\u00020\f2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0013H\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\u001fJ\u001b\u0010 \u001a\u00020\f2\b\u0010!\u001a\u0004\u0018\u00010\u0010H\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\"J\u001b\u0010#\u001a\u00020\f2\b\u0010$\u001a\u0004\u0018\u00010%H\u0086@ø\u0001\u0000¢\u0006\u0002\u0010&J\u0010\u0010'\u001a\u00020\f2\u0006\u0010(\u001a\u00020\u0004H\u0002J\u001b\u0010)\u001a\u00020\f2\b\u0010*\u001a\u0004\u0018\u00010\u0010H\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\"J\u001b\u0010+\u001a\u00020\f2\b\u0010,\u001a\u0004\u0018\u00010\tH\u0086@ø\u0001\u0000¢\u0006\u0002\u0010-R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082.¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006/"}, d2 = {"Lcom/google/firebase/sessions/settings/SettingsCache;", HttpUrl.FRAGMENT_ENCODE_SET, "dataStore", "Landroidx/datastore/core/DataStore;", "Landroidx/datastore/preferences/core/Preferences;", "(Landroidx/datastore/core/DataStore;)V", "sessionConfigs", "Lcom/google/firebase/sessions/settings/SessionConfigs;", "hasCacheExpired", HttpUrl.FRAGMENT_ENCODE_SET, "hasCacheExpired$com_google_firebase_firebase_sessions", "removeConfigs", HttpUrl.FRAGMENT_ENCODE_SET, "removeConfigs$com_google_firebase_firebase_sessions", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "sessionRestartTimeout", HttpUrl.FRAGMENT_ENCODE_SET, "()Ljava/lang/Integer;", "sessionSamplingRate", HttpUrl.FRAGMENT_ENCODE_SET, "()Ljava/lang/Double;", "sessionsEnabled", "()Ljava/lang/Boolean;", "updateConfigValue", "T", RoomNotification.KEY, "Landroidx/datastore/preferences/core/Preferences$Key;", "value", "(Landroidx/datastore/preferences/core/Preferences$Key;Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateSamplingRate", "rate", "(Ljava/lang/Double;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateSessionCacheDuration", "cacheDurationInSeconds", "(Ljava/lang/Integer;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateSessionCacheUpdatedTime", "cacheUpdatedTime", HttpUrl.FRAGMENT_ENCODE_SET, "(Ljava/lang/Long;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateSessionConfigs", "preferences", "updateSessionRestartTimeout", "timeoutInSeconds", "updateSettingsEnabled", "enabled", "(Ljava/lang/Boolean;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "com.google.firebase-firebase-sessions"}, k = 1, mv = {1, 7, 1}, xi = 48)
/* renamed from: com.google.firebase.sessions.m0.g, reason: from Kotlin metadata */
/* loaded from: classes2.dex */
public final class SettingsCache {
    private static final b a = new b(null);

    /* renamed from: b, reason: collision with root package name */
    @Deprecated
    private static final d.a<Boolean> f20055b = f.a("firebase_sessions_enabled");

    /* renamed from: c, reason: collision with root package name */
    @Deprecated
    private static final d.a<Double> f20056c = f.b("firebase_sessions_sampling_rate");

    /* renamed from: d, reason: collision with root package name */
    @Deprecated
    private static final d.a<Integer> f20057d = f.d("firebase_sessions_restart_timeout");

    /* renamed from: e, reason: collision with root package name */
    @Deprecated
    private static final d.a<Integer> f20058e = f.d("firebase_sessions_cache_duration");

    /* renamed from: f, reason: collision with root package name */
    @Deprecated
    private static final d.a<Long> f20059f = f.e("firebase_sessions_cache_updated_time");

    /* renamed from: g, reason: collision with root package name */
    private final e<c.l.b.i.d> f20060g;

    /* renamed from: h, reason: collision with root package name */
    private SessionConfigs f20061h;

    /* compiled from: SettingsCache.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", HttpUrl.FRAGMENT_ENCODE_SET, "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 7, 1}, xi = 48)
    @DebugMetadata(c = "com.google.firebase.sessions.settings.SettingsCache$1", f = "SettingsCache.kt", l = {46}, m = "invokeSuspend")
    /* renamed from: com.google.firebase.sessions.m0.g$a */
    static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super u>, Object> {

        /* renamed from: f, reason: collision with root package name */
        Object f20062f;

        /* renamed from: g, reason: collision with root package name */
        int f20063g;

        a(Continuation<? super a> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.j.internal.BaseContinuationImpl
        public final Continuation<u> create(Object obj, Continuation<?> continuation) {
            return SettingsCache.this.new a(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super u> continuation) {
            return ((a) create(coroutineScope, continuation)).invokeSuspend(u.a);
        }

        @Override // kotlin.coroutines.j.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object c2;
            SettingsCache settingsCache;
            c2 = kotlin.coroutines.intrinsics.d.c();
            int i2 = this.f20063g;
            if (i2 == 0) {
                o.b(obj);
                SettingsCache settingsCache2 = SettingsCache.this;
                Flow b2 = settingsCache2.f20060g.b();
                this.f20062f = settingsCache2;
                this.f20063g = 1;
                Object f2 = kotlinx.coroutines.flow.d.f(b2, this);
                if (f2 == c2) {
                    return c2;
                }
                settingsCache = settingsCache2;
                obj = f2;
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                settingsCache = (SettingsCache) this.f20062f;
                o.b(obj);
            }
            settingsCache.l(((c.l.b.i.d) obj).d());
            return u.a;
        }
    }

    /* compiled from: SettingsCache.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0017\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u0007R\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u0007R\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0007R\u0017\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00110\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0007R\u000e\u0010\u0013\u001a\u00020\u0014X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/google/firebase/sessions/settings/SettingsCache$Companion;", HttpUrl.FRAGMENT_ENCODE_SET, "()V", "CACHE_DURATION_SECONDS", "Landroidx/datastore/preferences/core/Preferences$Key;", HttpUrl.FRAGMENT_ENCODE_SET, "getCACHE_DURATION_SECONDS", "()Landroidx/datastore/preferences/core/Preferences$Key;", "CACHE_UPDATED_TIME", HttpUrl.FRAGMENT_ENCODE_SET, "getCACHE_UPDATED_TIME", "RESTART_TIMEOUT_SECONDS", "getRESTART_TIMEOUT_SECONDS", "SAMPLING_RATE", HttpUrl.FRAGMENT_ENCODE_SET, "getSAMPLING_RATE", "SESSIONS_ENABLED", HttpUrl.FRAGMENT_ENCODE_SET, "getSESSIONS_ENABLED", "TAG", HttpUrl.FRAGMENT_ENCODE_SET, "com.google.firebase-firebase-sessions"}, k = 1, mv = {1, 7, 1}, xi = 48)
    /* renamed from: com.google.firebase.sessions.m0.g$b */
    private static final class b {
        private b() {
        }

        public /* synthetic */ b(g gVar) {
            this();
        }
    }

    /* compiled from: SettingsCache.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    @DebugMetadata(c = "com.google.firebase.sessions.settings.SettingsCache", f = "SettingsCache.kt", l = {112}, m = "updateConfigValue")
    /* renamed from: com.google.firebase.sessions.m0.g$c */
    static final class c<T> extends ContinuationImpl {

        /* renamed from: f, reason: collision with root package name */
        /* synthetic */ Object f20065f;

        /* renamed from: h, reason: collision with root package name */
        int f20067h;

        c(Continuation<? super c> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.j.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.f20065f = obj;
            this.f20067h |= Integer.MIN_VALUE;
            return SettingsCache.this.h(null, null, this);
        }
    }

    /* compiled from: SettingsCache.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\u008a@"}, d2 = {"<anonymous>", HttpUrl.FRAGMENT_ENCODE_SET, "T", "preferences", "Landroidx/datastore/preferences/core/MutablePreferences;"}, k = 3, mv = {1, 7, 1}, xi = 48)
    @DebugMetadata(c = "com.google.firebase.sessions.settings.SettingsCache$updateConfigValue$2", f = "SettingsCache.kt", l = {}, m = "invokeSuspend")
    /* renamed from: com.google.firebase.sessions.m0.g$d */
    static final class d extends SuspendLambda implements Function2<c.l.b.i.a, Continuation<? super u>, Object> {

        /* renamed from: f, reason: collision with root package name */
        int f20068f;

        /* renamed from: g, reason: collision with root package name */
        /* synthetic */ Object f20069g;

        /* renamed from: h, reason: collision with root package name */
        final /* synthetic */ T f20070h;

        /* renamed from: i, reason: collision with root package name */
        final /* synthetic */ d.a<T> f20071i;

        /* renamed from: j, reason: collision with root package name */
        final /* synthetic */ SettingsCache f20072j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(T t, d.a<T> aVar, SettingsCache settingsCache, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f20070h = t;
            this.f20071i = aVar;
            this.f20072j = settingsCache;
        }

        @Override // kotlin.coroutines.j.internal.BaseContinuationImpl
        public final Continuation<u> create(Object obj, Continuation<?> continuation) {
            d dVar = new d(this.f20070h, this.f20071i, this.f20072j, continuation);
            dVar.f20069g = obj;
            return dVar;
        }

        @Override // kotlin.jvm.functions.Function2
        /* renamed from: i, reason: merged with bridge method [inline-methods] */
        public final Object invoke(c.l.b.i.a aVar, Continuation<? super u> continuation) {
            return ((d) create(aVar, continuation)).invokeSuspend(u.a);
        }

        @Override // kotlin.coroutines.j.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            kotlin.coroutines.intrinsics.d.c();
            if (this.f20068f != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            o.b(obj);
            c.l.b.i.a aVar = (c.l.b.i.a) this.f20069g;
            T t = this.f20070h;
            if (t != 0) {
                aVar.i(this.f20071i, t);
            } else {
                aVar.h(this.f20071i);
            }
            this.f20072j.l(aVar);
            return u.a;
        }
    }

    public SettingsCache(e<c.l.b.i.d> eVar) {
        m.f(eVar, "dataStore");
        this.f20060g = eVar;
        i.b(null, new a(null), 1, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Can't wrap try/catch for region: R(10:0|1|(2:3|(7:5|6|7|(1:(1:10)(2:16|17))(3:18|19|(1:21))|11|12|13))|24|6|7|(0)(0)|11|12|13) */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0029, code lost:
    
        r6 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0047, code lost:
    
        android.util.Log.w("SettingsCache", "Failed to update cache config value: " + r6);
     */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final <T> java.lang.Object h(c.l.b.i.d.a<T> r6, T r7, kotlin.coroutines.Continuation<? super kotlin.u> r8) {
        /*
            r5 = this;
            boolean r0 = r8 instanceof com.google.firebase.sessions.settings.SettingsCache.c
            if (r0 == 0) goto L13
            r0 = r8
            com.google.firebase.sessions.m0.g$c r0 = (com.google.firebase.sessions.settings.SettingsCache.c) r0
            int r1 = r0.f20067h
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f20067h = r1
            goto L18
        L13:
            com.google.firebase.sessions.m0.g$c r0 = new com.google.firebase.sessions.m0.g$c
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.f20065f
            java.lang.Object r1 = kotlin.coroutines.intrinsics.b.c()
            int r2 = r0.f20067h
            r3 = 1
            if (r2 == 0) goto L33
            if (r2 != r3) goto L2b
            kotlin.o.b(r8)     // Catch: java.io.IOException -> L29
            goto L5d
        L29:
            r6 = move-exception
            goto L47
        L2b:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L33:
            kotlin.o.b(r8)
            androidx.datastore.core.e<c.l.b.i.d> r8 = r5.f20060g     // Catch: java.io.IOException -> L29
            com.google.firebase.sessions.m0.g$d r2 = new com.google.firebase.sessions.m0.g$d     // Catch: java.io.IOException -> L29
            r4 = 0
            r2.<init>(r7, r6, r5, r4)     // Catch: java.io.IOException -> L29
            r0.f20067h = r3     // Catch: java.io.IOException -> L29
            java.lang.Object r6 = c.l.b.i.g.a(r8, r2, r0)     // Catch: java.io.IOException -> L29
            if (r6 != r1) goto L5d
            return r1
        L47:
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>()
            java.lang.String r8 = "Failed to update cache config value: "
            r7.append(r8)
            r7.append(r6)
            java.lang.String r6 = r7.toString()
            java.lang.String r7 = "SettingsCache"
            android.util.Log.w(r7, r6)
        L5d:
            kotlin.u r6 = kotlin.u.a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.sessions.settings.SettingsCache.h(c.l.b.i.d$a, java.lang.Object, kotlin.y.d):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void l(c.l.b.i.d dVar) {
        this.f20061h = new SessionConfigs((Boolean) dVar.b(f20055b), (Double) dVar.b(f20056c), (Integer) dVar.b(f20057d), (Integer) dVar.b(f20058e), (Long) dVar.b(f20059f));
    }

    public final boolean d() {
        SessionConfigs sessionConfigs = this.f20061h;
        SessionConfigs sessionConfigs2 = null;
        if (sessionConfigs == null) {
            m.w("sessionConfigs");
            sessionConfigs = null;
        }
        Long cacheUpdatedTime = sessionConfigs.getCacheUpdatedTime();
        SessionConfigs sessionConfigs3 = this.f20061h;
        if (sessionConfigs3 == null) {
            m.w("sessionConfigs");
        } else {
            sessionConfigs2 = sessionConfigs3;
        }
        Integer cacheDuration = sessionConfigs2.getCacheDuration();
        return cacheUpdatedTime == null || cacheDuration == null || (System.currentTimeMillis() - cacheUpdatedTime.longValue()) / ((long) 1000) >= ((long) cacheDuration.intValue());
    }

    public final Integer e() {
        SessionConfigs sessionConfigs = this.f20061h;
        if (sessionConfigs == null) {
            m.w("sessionConfigs");
            sessionConfigs = null;
        }
        return sessionConfigs.getSessionRestartTimeout();
    }

    public final Double f() {
        SessionConfigs sessionConfigs = this.f20061h;
        if (sessionConfigs == null) {
            m.w("sessionConfigs");
            sessionConfigs = null;
        }
        return sessionConfigs.getSessionSamplingRate();
    }

    public final Boolean g() {
        SessionConfigs sessionConfigs = this.f20061h;
        if (sessionConfigs == null) {
            m.w("sessionConfigs");
            sessionConfigs = null;
        }
        return sessionConfigs.getSessionEnabled();
    }

    public final Object i(Double d2, Continuation<? super u> continuation) {
        Object c2;
        Object h2 = h(f20056c, d2, continuation);
        c2 = kotlin.coroutines.intrinsics.d.c();
        return h2 == c2 ? h2 : u.a;
    }

    public final Object j(Integer num, Continuation<? super u> continuation) {
        Object c2;
        Object h2 = h(f20058e, num, continuation);
        c2 = kotlin.coroutines.intrinsics.d.c();
        return h2 == c2 ? h2 : u.a;
    }

    public final Object k(Long l, Continuation<? super u> continuation) {
        Object c2;
        Object h2 = h(f20059f, l, continuation);
        c2 = kotlin.coroutines.intrinsics.d.c();
        return h2 == c2 ? h2 : u.a;
    }

    public final Object m(Integer num, Continuation<? super u> continuation) {
        Object c2;
        Object h2 = h(f20057d, num, continuation);
        c2 = kotlin.coroutines.intrinsics.d.c();
        return h2 == c2 ? h2 : u.a;
    }

    public final Object n(Boolean bool, Continuation<? super u> continuation) {
        Object c2;
        Object h2 = h(f20055b, bool, continuation);
        c2 = kotlin.coroutines.intrinsics.d.c();
        return h2 == c2 ? h2 : u.a;
    }
}
