package com.facebook.o0.l0;

import android.content.SharedPreferences;
import com.facebook.GraphRequest;
import com.facebook.a0;
import com.facebook.d0;
import com.facebook.e0;
import com.facebook.g0;
import com.facebook.internal.j0;
import com.facebook.internal.p0;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.Map;
import kotlin.collections.s;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: AppEventsCAPIManager.kt */
/* loaded from: classes.dex */
public final class f {
    public static final f a = new f();

    /* renamed from: b, reason: collision with root package name */
    private static final String f10177b = f.class.getCanonicalName();

    /* renamed from: c, reason: collision with root package name */
    private static boolean f10178c;

    private f() {
    }

    public static final void a() {
        String b2;
        try {
            a aVar = new GraphRequest.b() { // from class: com.facebook.o0.l0.a
                @Override // com.facebook.GraphRequest.b
                public final void b(d0 d0Var) {
                    f.b(d0Var);
                }
            };
            a0 a0Var = a0.a;
            GraphRequest graphRequest = new GraphRequest(null, kotlin.jvm.internal.m.n(a0.d(), "/cloudbridge_settings"), null, e0.GET, aVar, null, 32, null);
            j0.a aVar2 = j0.a;
            g0 g0Var = g0.APP_EVENTS;
            String str = f10177b;
            if (str == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
            }
            aVar2.c(g0Var, str, " \n\nCreating Graph Request: \n=============\n%s\n\n ", graphRequest);
            graphRequest.k();
        } catch (JSONException e2) {
            j0.a aVar3 = j0.a;
            g0 g0Var2 = g0.APP_EVENTS;
            String str2 = f10177b;
            if (str2 == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
            }
            b2 = kotlin.b.b(e2);
            aVar3.c(g0Var2, str2, " \n\nGraph Request Exception: \n=============\n%s\n\n ", b2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void b(d0 d0Var) {
        kotlin.jvm.internal.m.f(d0Var, "response");
        a.c(d0Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:23:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:25:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:27:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.util.Map<java.lang.String, java.lang.Object> d() {
        /*
            com.facebook.a0 r0 = com.facebook.a0.a
            android.content.Context r0 = com.facebook.a0.c()
            java.lang.String r1 = "com.facebook.sdk.CloudBridgeSavedCredentials"
            r2 = 0
            android.content.SharedPreferences r0 = r0.getSharedPreferences(r1, r2)
            r1 = 0
            if (r0 != 0) goto L11
            return r1
        L11:
            com.facebook.o0.l0.o r3 = com.facebook.o0.l0.o.DATASETID
            java.lang.String r4 = r3.k()
            java.lang.String r4 = r0.getString(r4, r1)
            com.facebook.o0.l0.o r5 = com.facebook.o0.l0.o.URL
            java.lang.String r6 = r5.k()
            java.lang.String r6 = r0.getString(r6, r1)
            com.facebook.o0.l0.o r7 = com.facebook.o0.l0.o.ACCESSKEY
            java.lang.String r8 = r7.k()
            java.lang.String r0 = r0.getString(r8, r1)
            r8 = 1
            if (r4 == 0) goto L3b
            boolean r9 = kotlin.text.l.t(r4)
            if (r9 == 0) goto L39
            goto L3b
        L39:
            r9 = 0
            goto L3c
        L3b:
            r9 = 1
        L3c:
            if (r9 != 0) goto L8e
            if (r6 == 0) goto L49
            boolean r9 = kotlin.text.l.t(r6)
            if (r9 == 0) goto L47
            goto L49
        L47:
            r9 = 0
            goto L4a
        L49:
            r9 = 1
        L4a:
            if (r9 != 0) goto L8e
            if (r0 == 0) goto L57
            boolean r9 = kotlin.text.l.t(r0)
            if (r9 == 0) goto L55
            goto L57
        L55:
            r9 = 0
            goto L58
        L57:
            r9 = 1
        L58:
            if (r9 == 0) goto L5b
            goto L8e
        L5b:
            java.util.LinkedHashMap r1 = new java.util.LinkedHashMap
            r1.<init>()
            java.lang.String r5 = r5.k()
            r1.put(r5, r6)
            java.lang.String r3 = r3.k()
            r1.put(r3, r4)
            java.lang.String r3 = r7.k()
            r1.put(r3, r0)
            com.facebook.internal.j0$a r3 = com.facebook.internal.j0.a
            com.facebook.g0 r5 = com.facebook.g0.APP_EVENTS
            java.lang.String r7 = com.facebook.o0.l0.f.f10177b
            java.lang.String r7 = r7.toString()
            r9 = 3
            java.lang.Object[] r9 = new java.lang.Object[r9]
            r9[r2] = r4
            r9[r8] = r6
            r2 = 2
            r9[r2] = r0
            java.lang.String r0 = " \n\nLoading Cloudbridge settings from saved Prefs: \n================\n DATASETID: %s\n URL: %s \n ACCESSKEY: %s \n\n "
            r3.c(r5, r7, r0, r9)
        L8e:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.o0.l0.f.d():java.util.Map");
    }

    public final void c(d0 d0Var) {
        String b2;
        String b3;
        String b4;
        kotlin.jvm.internal.m.f(d0Var, "response");
        boolean z = false;
        if (d0Var.b() != null) {
            j0.a aVar = j0.a;
            g0 g0Var = g0.APP_EVENTS;
            String str = f10177b;
            if (str == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
            }
            aVar.c(g0Var, str, " \n\nGraph Response Error: \n================\nResponse Error: %s\nResponse Error Exception: %s\n\n ", d0Var.b().toString(), String.valueOf(d0Var.b().e()));
            Map<String, Object> d2 = d();
            if (d2 != null) {
                URL url = new URL(String.valueOf(d2.get(o.URL.k())));
                h hVar = h.a;
                h.c(String.valueOf(d2.get(o.DATASETID.k())), url.getProtocol() + "://" + ((Object) url.getHost()), String.valueOf(d2.get(o.ACCESSKEY.k())));
                f10178c = true;
                return;
            }
            return;
        }
        j0.a aVar2 = j0.a;
        g0 g0Var2 = g0.APP_EVENTS;
        String str2 = f10177b;
        if (str2 == null) {
            throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
        }
        aVar2.c(g0Var2, str2, " \n\nGraph Response Received: \n================\n%s\n\n ", d0Var);
        JSONObject c2 = d0Var.c();
        try {
            p0 p0Var = p0.a;
            Object obj = c2 == null ? null : c2.get("data");
            if (obj == null) {
                throw new NullPointerException("null cannot be cast to non-null type org.json.JSONArray");
            }
            Map<String, ? extends Object> l = p0.l(new JSONObject((String) s.W(p0.k((JSONArray) obj))));
            String str3 = (String) l.get(o.URL.k());
            String str4 = (String) l.get(o.DATASETID.k());
            String str5 = (String) l.get(o.ACCESSKEY.k());
            if (str3 == null || str4 == null || str5 == null) {
                kotlin.jvm.internal.m.e(str2, "TAG");
                aVar2.b(g0Var2, str2, "CloudBridge Settings API response doesn't have valid data");
                return;
            }
            try {
                h hVar2 = h.a;
                h.c(str4, str3, str5);
                g(l);
                o oVar = o.ENABLED;
                if (l.get(oVar.k()) != null) {
                    Object obj2 = l.get(oVar.k());
                    if (obj2 == null) {
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                    }
                    z = ((Boolean) obj2).booleanValue();
                }
                f10178c = z;
            } catch (MalformedURLException e2) {
                j0.a aVar3 = j0.a;
                g0 g0Var3 = g0.APP_EVENTS;
                String str6 = f10177b;
                kotlin.jvm.internal.m.e(str6, "TAG");
                b4 = kotlin.b.b(e2);
                aVar3.c(g0Var3, str6, "CloudBridge Settings API response doesn't have valid url\n %s ", b4);
            }
        } catch (NullPointerException e3) {
            j0.a aVar4 = j0.a;
            g0 g0Var4 = g0.APP_EVENTS;
            String str7 = f10177b;
            kotlin.jvm.internal.m.e(str7, "TAG");
            b3 = kotlin.b.b(e3);
            aVar4.c(g0Var4, str7, "CloudBridge Settings API response is not a valid json: \n%s ", b3);
        } catch (JSONException e4) {
            j0.a aVar5 = j0.a;
            g0 g0Var5 = g0.APP_EVENTS;
            String str8 = f10177b;
            kotlin.jvm.internal.m.e(str8, "TAG");
            b2 = kotlin.b.b(e4);
            aVar5.c(g0Var5, str8, "CloudBridge Settings API response is not a valid json: \n%s ", b2);
        }
    }

    public final boolean e() {
        return f10178c;
    }

    public final void g(Map<String, ? extends Object> map) {
        a0 a0Var = a0.a;
        SharedPreferences sharedPreferences = a0.c().getSharedPreferences("com.facebook.sdk.CloudBridgeSavedCredentials", 0);
        if (sharedPreferences == null) {
            return;
        }
        if (map == null) {
            SharedPreferences.Editor edit = sharedPreferences.edit();
            edit.clear();
            edit.apply();
            return;
        }
        o oVar = o.DATASETID;
        Object obj = map.get(oVar.k());
        o oVar2 = o.URL;
        Object obj2 = map.get(oVar2.k());
        o oVar3 = o.ACCESSKEY;
        Object obj3 = map.get(oVar3.k());
        if (obj == null || obj2 == null || obj3 == null) {
            return;
        }
        SharedPreferences.Editor edit2 = sharedPreferences.edit();
        edit2.putString(oVar.k(), obj.toString());
        edit2.putString(oVar2.k(), obj2.toString());
        edit2.putString(oVar3.k(), obj3.toString());
        edit2.apply();
        j0.a.c(g0.APP_EVENTS, f10177b.toString(), " \n\nSaving Cloudbridge settings from saved Prefs: \n================\n DATASETID: %s\n URL: %s \n ACCESSKEY: %s \n\n ", obj, obj2, obj3);
    }
}
