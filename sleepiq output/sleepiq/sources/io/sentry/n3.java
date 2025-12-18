package io.sentry;

import cm.aptoide.pt.DeepLinkIntentReceiver;
import java.io.IOException;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.jetbrains.annotations.ApiStatus;

/* compiled from: ProfilingTransactionData.java */
@ApiStatus.Internal
/* loaded from: classes2.dex */
public final class n3 implements r2 {

    /* renamed from: f, reason: collision with root package name */
    private String f22506f;

    /* renamed from: g, reason: collision with root package name */
    private String f22507g;

    /* renamed from: h, reason: collision with root package name */
    private String f22508h;

    /* renamed from: i, reason: collision with root package name */
    private Long f22509i;

    /* renamed from: j, reason: collision with root package name */
    private Long f22510j;

    /* renamed from: k, reason: collision with root package name */
    private Long f22511k;
    private Long l;
    private Map<String, Object> m;

    /* compiled from: ProfilingTransactionData.java */
    public static final class a implements l2<n3> {
        @Override // io.sentry.l2
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public n3 a(n2 n2Var, w1 w1Var) throws Exception {
            String B;
            n2Var.b();
            n3 n3Var = new n3();
            ConcurrentHashMap concurrentHashMap = null;
            while (n2Var.N() == io.sentry.vendor.gson.stream.b.NAME) {
                B = n2Var.B();
                B.hashCode();
                switch (B) {
                    case "relative_start_ns":
                        Long G0 = n2Var.G0();
                        if (G0 == null) {
                            break;
                        } else {
                            n3Var.f22509i = G0;
                            break;
                        }
                    case "relative_end_ns":
                        Long G02 = n2Var.G0();
                        if (G02 == null) {
                            break;
                        } else {
                            n3Var.f22510j = G02;
                            break;
                        }
                    case "id":
                        String N0 = n2Var.N0();
                        if (N0 == null) {
                            break;
                        } else {
                            n3Var.f22506f = N0;
                            break;
                        }
                    case "name":
                        String N02 = n2Var.N0();
                        if (N02 == null) {
                            break;
                        } else {
                            n3Var.f22508h = N02;
                            break;
                        }
                    case "trace_id":
                        String N03 = n2Var.N0();
                        if (N03 == null) {
                            break;
                        } else {
                            n3Var.f22507g = N03;
                            break;
                        }
                    case "relative_cpu_end_ms":
                        Long G03 = n2Var.G0();
                        if (G03 == null) {
                            break;
                        } else {
                            n3Var.l = G03;
                            break;
                        }
                    case "relative_cpu_start_ms":
                        Long G04 = n2Var.G0();
                        if (G04 == null) {
                            break;
                        } else {
                            n3Var.f22511k = G04;
                            break;
                        }
                    default:
                        if (concurrentHashMap == null) {
                            concurrentHashMap = new ConcurrentHashMap();
                        }
                        n2Var.R0(w1Var, concurrentHashMap, B);
                        break;
                }
            }
            n3Var.j(concurrentHashMap);
            n2Var.j();
            return n3Var;
        }
    }

    public n3() {
        this(d3.r(), 0L, 0L);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || n3.class != obj.getClass()) {
            return false;
        }
        n3 n3Var = (n3) obj;
        return this.f22506f.equals(n3Var.f22506f) && this.f22507g.equals(n3Var.f22507g) && this.f22508h.equals(n3Var.f22508h) && this.f22509i.equals(n3Var.f22509i) && this.f22511k.equals(n3Var.f22511k) && io.sentry.util.q.a(this.l, n3Var.l) && io.sentry.util.q.a(this.f22510j, n3Var.f22510j) && io.sentry.util.q.a(this.m, n3Var.m);
    }

    public String h() {
        return this.f22506f;
    }

    public int hashCode() {
        return io.sentry.util.q.b(this.f22506f, this.f22507g, this.f22508h, this.f22509i, this.f22510j, this.f22511k, this.l, this.m);
    }

    public void i(Long l, Long l2, Long l3, Long l4) {
        if (this.f22510j == null) {
            this.f22510j = Long.valueOf(l.longValue() - l2.longValue());
            this.f22509i = Long.valueOf(this.f22509i.longValue() - l2.longValue());
            this.l = Long.valueOf(l3.longValue() - l4.longValue());
            this.f22511k = Long.valueOf(this.f22511k.longValue() - l4.longValue());
        }
    }

    public void j(Map<String, Object> map) {
        this.m = map;
    }

    @Override // io.sentry.r2
    public void serialize(h3 h3Var, w1 w1Var) throws IOException {
        h3Var.f();
        h3Var.k(DeepLinkIntentReceiver.DeepLinksKeys.ID).g(w1Var, this.f22506f);
        h3Var.k("trace_id").g(w1Var, this.f22507g);
        h3Var.k("name").g(w1Var, this.f22508h);
        h3Var.k("relative_start_ns").g(w1Var, this.f22509i);
        h3Var.k("relative_end_ns").g(w1Var, this.f22510j);
        h3Var.k("relative_cpu_start_ms").g(w1Var, this.f22511k);
        h3Var.k("relative_cpu_end_ms").g(w1Var, this.l);
        Map<String, Object> map = this.m;
        if (map != null) {
            for (String str : map.keySet()) {
                Object obj = this.m.get(str);
                h3Var.k(str);
                h3Var.g(w1Var, obj);
            }
        }
        h3Var.d();
    }

    public n3(e2 e2Var, Long l, Long l2) {
        this.f22506f = e2Var.k().toString();
        this.f22507g = e2Var.m().k().toString();
        this.f22508h = e2Var.getName();
        this.f22509i = l;
        this.f22511k = l2;
    }
}
