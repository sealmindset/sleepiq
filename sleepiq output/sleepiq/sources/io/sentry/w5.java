package io.sentry;

import io.sentry.protocol.q;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

/* compiled from: UserFeedback.java */
/* loaded from: classes2.dex */
public final class w5 implements r2 {

    /* renamed from: f, reason: collision with root package name */
    private final io.sentry.protocol.q f22809f;

    /* renamed from: g, reason: collision with root package name */
    private String f22810g;

    /* renamed from: h, reason: collision with root package name */
    private String f22811h;

    /* renamed from: i, reason: collision with root package name */
    private String f22812i;

    /* renamed from: j, reason: collision with root package name */
    private Map<String, Object> f22813j;

    /* compiled from: UserFeedback.java */
    public static final class a implements l2<w5> {
        @Override // io.sentry.l2
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public w5 a(n2 n2Var, w1 w1Var) throws Exception {
            String B;
            n2Var.b();
            io.sentry.protocol.q qVar = null;
            String str = null;
            String str2 = null;
            String str3 = null;
            HashMap hashMap = null;
            while (n2Var.N() == io.sentry.vendor.gson.stream.b.NAME) {
                B = n2Var.B();
                B.hashCode();
                switch (B) {
                    case "comments":
                        str3 = n2Var.N0();
                        break;
                    case "name":
                        str = n2Var.N0();
                        break;
                    case "email":
                        str2 = n2Var.N0();
                        break;
                    case "event_id":
                        qVar = new q.a().a(n2Var, w1Var);
                        break;
                    default:
                        if (hashMap == null) {
                            hashMap = new HashMap();
                        }
                        n2Var.R0(w1Var, hashMap, B);
                        break;
                }
            }
            n2Var.j();
            if (qVar != null) {
                w5 w5Var = new w5(qVar, str, str2, str3);
                w5Var.a(hashMap);
                return w5Var;
            }
            IllegalStateException illegalStateException = new IllegalStateException("Missing required field \"event_id\"");
            w1Var.b(s4.ERROR, "Missing required field \"event_id\"", illegalStateException);
            throw illegalStateException;
        }
    }

    public w5(io.sentry.protocol.q qVar, String str, String str2, String str3) {
        this.f22809f = qVar;
        this.f22810g = str;
        this.f22811h = str2;
        this.f22812i = str3;
    }

    public void a(Map<String, Object> map) {
        this.f22813j = map;
    }

    @Override // io.sentry.r2
    public void serialize(h3 h3Var, w1 w1Var) throws IOException {
        h3Var.f();
        h3Var.k("event_id");
        this.f22809f.serialize(h3Var, w1Var);
        if (this.f22810g != null) {
            h3Var.k("name").b(this.f22810g);
        }
        if (this.f22811h != null) {
            h3Var.k("email").b(this.f22811h);
        }
        if (this.f22812i != null) {
            h3Var.k("comments").b(this.f22812i);
        }
        Map<String, Object> map = this.f22813j;
        if (map != null) {
            for (String str : map.keySet()) {
                h3Var.k(str).g(w1Var, this.f22813j.get(str));
            }
        }
        h3Var.d();
    }

    public String toString() {
        return "UserFeedback{eventId=" + this.f22809f + ", name='" + this.f22810g + "', email='" + this.f22811h + "', comments='" + this.f22812i + "'}";
    }
}
