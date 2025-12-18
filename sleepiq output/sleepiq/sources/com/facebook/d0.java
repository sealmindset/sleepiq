package com.facebook;

import android.util.Log;
import com.facebook.AccessToken;
import com.facebook.internal.p0;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.jvm.internal.StringCompanionObject;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.json.JSONTokener;

/* compiled from: GraphResponse.kt */
/* loaded from: classes.dex */
public final class d0 {
    public static final a a = new a(null);

    /* renamed from: b, reason: collision with root package name */
    private static final String f9691b = d0.class.getCanonicalName();

    /* renamed from: c, reason: collision with root package name */
    private final GraphRequest f9692c;

    /* renamed from: d, reason: collision with root package name */
    private final HttpURLConnection f9693d;

    /* renamed from: e, reason: collision with root package name */
    private final String f9694e;

    /* renamed from: f, reason: collision with root package name */
    private final JSONObject f9695f;

    /* renamed from: g, reason: collision with root package name */
    private final JSONArray f9696g;

    /* renamed from: h, reason: collision with root package name */
    private final FacebookRequestError f9697h;

    /* renamed from: i, reason: collision with root package name */
    private final JSONObject f9698i;

    /* renamed from: j, reason: collision with root package name */
    private final JSONArray f9699j;

    /* compiled from: GraphResponse.kt */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }

        private final d0 b(GraphRequest graphRequest, HttpURLConnection httpURLConnection, Object obj, Object obj2) throws JSONException {
            if (obj instanceof JSONObject) {
                JSONObject jSONObject = (JSONObject) obj;
                FacebookRequestError a = FacebookRequestError.f9605f.a(jSONObject, obj2, httpURLConnection);
                if (a != null) {
                    Log.e(d0.f9691b, a.toString());
                    if (a.b() == 190) {
                        p0 p0Var = p0.a;
                        if (p0.W(graphRequest.l())) {
                            if (a.g() != 493) {
                                AccessToken.f9559f.h(null);
                            } else {
                                AccessToken.c cVar = AccessToken.f9559f;
                                AccessToken e2 = cVar.e();
                                if (kotlin.jvm.internal.m.a(e2 != null ? Boolean.valueOf(e2.n()) : null, Boolean.FALSE)) {
                                    cVar.d();
                                }
                            }
                        }
                    }
                    return new d0(graphRequest, httpURLConnection, a);
                }
                p0 p0Var2 = p0.a;
                Object M = p0.M(jSONObject, "body", "FACEBOOK_NON_JSON_RESULT");
                if (M instanceof JSONObject) {
                    JSONObject jSONObject2 = (JSONObject) M;
                    return new d0(graphRequest, httpURLConnection, jSONObject2.toString(), jSONObject2);
                }
                if (M instanceof JSONArray) {
                    JSONArray jSONArray = (JSONArray) M;
                    return new d0(graphRequest, httpURLConnection, jSONArray.toString(), jSONArray);
                }
                obj = JSONObject.NULL;
                kotlin.jvm.internal.m.e(obj, "NULL");
            }
            if (obj == JSONObject.NULL) {
                return new d0(graphRequest, httpURLConnection, obj.toString(), (JSONObject) null);
            }
            throw new FacebookException(kotlin.jvm.internal.m.n("Got unexpected object type in response, class: ", obj.getClass().getSimpleName()));
        }

        /* JADX WARN: Removed duplicated region for block: B:11:0x0056  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        private final java.util.List<com.facebook.d0> c(java.net.HttpURLConnection r9, java.util.List<com.facebook.GraphRequest> r10, java.lang.Object r11) throws com.facebook.FacebookException, org.json.JSONException {
            /*
                r8 = this;
                int r0 = r10.size()
                java.util.ArrayList r1 = new java.util.ArrayList
                r1.<init>(r0)
                r2 = 0
                r3 = 1
                if (r0 != r3) goto L51
                java.lang.Object r3 = r10.get(r2)
                com.facebook.GraphRequest r3 = (com.facebook.GraphRequest) r3
                org.json.JSONObject r4 = new org.json.JSONObject     // Catch: java.io.IOException -> L34 org.json.JSONException -> L43
                r4.<init>()     // Catch: java.io.IOException -> L34 org.json.JSONException -> L43
                java.lang.String r5 = "body"
                r4.put(r5, r11)     // Catch: java.io.IOException -> L34 org.json.JSONException -> L43
                if (r9 != 0) goto L22
                r5 = 200(0xc8, float:2.8E-43)
                goto L26
            L22:
                int r5 = r9.getResponseCode()     // Catch: java.io.IOException -> L34 org.json.JSONException -> L43
            L26:
                java.lang.String r6 = "code"
                r4.put(r6, r5)     // Catch: java.io.IOException -> L34 org.json.JSONException -> L43
                org.json.JSONArray r5 = new org.json.JSONArray     // Catch: java.io.IOException -> L34 org.json.JSONException -> L43
                r5.<init>()     // Catch: java.io.IOException -> L34 org.json.JSONException -> L43
                r5.put(r4)     // Catch: java.io.IOException -> L34 org.json.JSONException -> L43
                goto L52
            L34:
                r4 = move-exception
                com.facebook.d0 r5 = new com.facebook.d0
                com.facebook.FacebookRequestError r6 = new com.facebook.FacebookRequestError
                r6.<init>(r9, r4)
                r5.<init>(r3, r9, r6)
                r1.add(r5)
                goto L51
            L43:
                r4 = move-exception
                com.facebook.d0 r5 = new com.facebook.d0
                com.facebook.FacebookRequestError r6 = new com.facebook.FacebookRequestError
                r6.<init>(r9, r4)
                r5.<init>(r3, r9, r6)
                r1.add(r5)
            L51:
                r5 = r11
            L52:
                boolean r3 = r5 instanceof org.json.JSONArray
                if (r3 == 0) goto La4
                r3 = r5
                org.json.JSONArray r3 = (org.json.JSONArray) r3
                int r4 = r3.length()
                if (r4 != r0) goto La4
                int r0 = r3.length()
                if (r0 <= 0) goto La3
            L65:
                int r3 = r2 + 1
                java.lang.Object r4 = r10.get(r2)
                com.facebook.GraphRequest r4 = (com.facebook.GraphRequest) r4
                r6 = r5
                org.json.JSONArray r6 = (org.json.JSONArray) r6     // Catch: com.facebook.FacebookException -> L81 org.json.JSONException -> L90
                java.lang.Object r2 = r6.get(r2)     // Catch: com.facebook.FacebookException -> L81 org.json.JSONException -> L90
                java.lang.String r6 = "obj"
                kotlin.jvm.internal.m.e(r2, r6)     // Catch: com.facebook.FacebookException -> L81 org.json.JSONException -> L90
                com.facebook.d0 r2 = r8.b(r4, r9, r2, r11)     // Catch: com.facebook.FacebookException -> L81 org.json.JSONException -> L90
                r1.add(r2)     // Catch: com.facebook.FacebookException -> L81 org.json.JSONException -> L90
                goto L9e
            L81:
                r2 = move-exception
                com.facebook.d0 r6 = new com.facebook.d0
                com.facebook.FacebookRequestError r7 = new com.facebook.FacebookRequestError
                r7.<init>(r9, r2)
                r6.<init>(r4, r9, r7)
                r1.add(r6)
                goto L9e
            L90:
                r2 = move-exception
                com.facebook.d0 r6 = new com.facebook.d0
                com.facebook.FacebookRequestError r7 = new com.facebook.FacebookRequestError
                r7.<init>(r9, r2)
                r6.<init>(r4, r9, r7)
                r1.add(r6)
            L9e:
                if (r3 < r0) goto La1
                goto La3
            La1:
                r2 = r3
                goto L65
            La3:
                return r1
            La4:
                com.facebook.FacebookException r9 = new com.facebook.FacebookException
                java.lang.String r10 = "Unexpected number of results"
                r9.<init>(r10)
                goto Lad
            Lac:
                throw r9
            Lad:
                goto Lac
            */
            throw new UnsupportedOperationException("Method not decompiled: com.facebook.d0.a.c(java.net.HttpURLConnection, java.util.List, java.lang.Object):java.util.List");
        }

        public final List<d0> a(List<GraphRequest> list, HttpURLConnection httpURLConnection, FacebookException facebookException) {
            kotlin.jvm.internal.m.f(list, "requests");
            ArrayList arrayList = new ArrayList(kotlin.collections.v.u(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(new d0((GraphRequest) it.next(), httpURLConnection, new FacebookRequestError(httpURLConnection, facebookException)));
            }
            return arrayList;
        }

        public final List<d0> d(InputStream inputStream, HttpURLConnection httpURLConnection, c0 c0Var) throws FacebookException, JSONException, IOException {
            kotlin.jvm.internal.m.f(c0Var, "requests");
            p0 p0Var = p0.a;
            String s0 = p0.s0(inputStream);
            com.facebook.internal.j0.a.c(g0.INCLUDE_RAW_RESPONSES, "Response", "Response (raw)\n  Size: %d\n  Response:\n%s\n", Integer.valueOf(s0.length()), s0);
            return e(s0, httpURLConnection, c0Var);
        }

        public final List<d0> e(String str, HttpURLConnection httpURLConnection, c0 c0Var) throws FacebookException, JSONException, IOException {
            kotlin.jvm.internal.m.f(str, "responseString");
            kotlin.jvm.internal.m.f(c0Var, "requests");
            Object nextValue = new JSONTokener(str).nextValue();
            kotlin.jvm.internal.m.e(nextValue, "resultObject");
            List<d0> c2 = c(httpURLConnection, c0Var, nextValue);
            com.facebook.internal.j0.a.c(g0.REQUESTS, "Response", "Response\n  Id: %s\n  Size: %d\n  Responses:\n%s\n", c0Var.v(), Integer.valueOf(str.length()), c2);
            return c2;
        }

        public final List<d0> f(HttpURLConnection httpURLConnection, c0 c0Var) {
            List<d0> a;
            kotlin.jvm.internal.m.f(httpURLConnection, "connection");
            kotlin.jvm.internal.m.f(c0Var, "requests");
            InputStream inputStream = null;
            try {
                try {
                    try {
                        a0 a0Var = a0.a;
                    } catch (Exception e2) {
                        com.facebook.internal.j0.a.c(g0.REQUESTS, "Response", "Response <Error>: %s", e2);
                        a = a(c0Var, httpURLConnection, new FacebookException(e2));
                    }
                } catch (FacebookException e3) {
                    com.facebook.internal.j0.a.c(g0.REQUESTS, "Response", "Response <Error>: %s", e3);
                    a = a(c0Var, httpURLConnection, e3);
                }
                if (!a0.v()) {
                    Log.e(d0.f9691b, "GraphRequest can't be used when Facebook SDK isn't fully initialized");
                    throw new FacebookException("GraphRequest can't be used when Facebook SDK isn't fully initialized");
                }
                inputStream = httpURLConnection.getResponseCode() >= 400 ? httpURLConnection.getErrorStream() : httpURLConnection.getInputStream();
                a = d(inputStream, httpURLConnection, c0Var);
                return a;
            } finally {
                p0 p0Var = p0.a;
                p0.h(null);
            }
        }
    }

    public d0(GraphRequest graphRequest, HttpURLConnection httpURLConnection, String str, JSONObject jSONObject, JSONArray jSONArray, FacebookRequestError facebookRequestError) {
        kotlin.jvm.internal.m.f(graphRequest, "request");
        this.f9692c = graphRequest;
        this.f9693d = httpURLConnection;
        this.f9694e = str;
        this.f9695f = jSONObject;
        this.f9696g = jSONArray;
        this.f9697h = facebookRequestError;
        this.f9698i = jSONObject;
        this.f9699j = jSONArray;
    }

    public final FacebookRequestError b() {
        return this.f9697h;
    }

    public final JSONObject c() {
        return this.f9695f;
    }

    public final JSONObject d() {
        return this.f9698i;
    }

    public String toString() {
        String str;
        try {
            StringCompanionObject stringCompanionObject = StringCompanionObject.a;
            Locale locale = Locale.US;
            Object[] objArr = new Object[1];
            HttpURLConnection httpURLConnection = this.f9693d;
            objArr[0] = Integer.valueOf(httpURLConnection == null ? 200 : httpURLConnection.getResponseCode());
            str = String.format(locale, "%d", Arrays.copyOf(objArr, 1));
            kotlin.jvm.internal.m.e(str, "java.lang.String.format(locale, format, *args)");
        } catch (IOException unused) {
            str = "unknown";
        }
        String str2 = "{Response:  responseCode: " + str + ", graphObject: " + this.f9695f + ", error: " + this.f9697h + "}";
        kotlin.jvm.internal.m.e(str2, "StringBuilder()\n        .append(\"{Response: \")\n        .append(\" responseCode: \")\n        .append(responseCode)\n        .append(\", graphObject: \")\n        .append(graphObject)\n        .append(\", error: \")\n        .append(error)\n        .append(\"}\")\n        .toString()");
        return str2;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public d0(GraphRequest graphRequest, HttpURLConnection httpURLConnection, String str, JSONObject jSONObject) {
        this(graphRequest, httpURLConnection, str, jSONObject, null, null);
        kotlin.jvm.internal.m.f(graphRequest, "request");
        kotlin.jvm.internal.m.f(str, "rawResponse");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public d0(GraphRequest graphRequest, HttpURLConnection httpURLConnection, String str, JSONArray jSONArray) {
        this(graphRequest, httpURLConnection, str, null, jSONArray, null);
        kotlin.jvm.internal.m.f(graphRequest, "request");
        kotlin.jvm.internal.m.f(str, "rawResponse");
        kotlin.jvm.internal.m.f(jSONArray, "graphObjects");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public d0(GraphRequest graphRequest, HttpURLConnection httpURLConnection, FacebookRequestError facebookRequestError) {
        this(graphRequest, httpURLConnection, null, null, null, facebookRequestError);
        kotlin.jvm.internal.m.f(graphRequest, "request");
        kotlin.jvm.internal.m.f(facebookRequestError, "error");
    }
}
