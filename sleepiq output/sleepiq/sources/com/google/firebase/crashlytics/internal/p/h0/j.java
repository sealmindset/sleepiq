package com.google.firebase.crashlytics.internal.p.h0;

import android.util.Base64;
import android.util.JsonReader;
import cm.aptoide.pt.database.room.RoomNotification;
import com.google.firebase.crashlytics.internal.p.f0;
import com.google.firebase.encoders.json.d;
import java.io.IOException;
import java.io.StringReader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: CrashlyticsReportJsonTransform.java */
/* loaded from: classes2.dex */
public class j {
    private static final com.google.firebase.encoders.a a = new d().g(com.google.firebase.crashlytics.internal.p.a.a).h(true).f();

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: CrashlyticsReportJsonTransform.java */
    interface a<T> {
        T a(JsonReader jsonReader) throws IOException;
    }

    private static f0.e.d.f A(JsonReader jsonReader) throws IOException {
        f0.e.d.f.a a2 = f0.e.d.f.a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String nextName = jsonReader.nextName();
            nextName.hashCode();
            if (nextName.equals("assignments")) {
                a2.b(n(jsonReader, new a() { // from class: com.google.firebase.crashlytics.h.p.h0.b
                    @Override // com.google.firebase.crashlytics.h.p.h0.j.a
                    public final Object a(JsonReader jsonReader2) {
                        f0.e.d.AbstractC0226e z;
                        z = j.z(jsonReader2);
                        return z;
                    }
                }));
            } else {
                jsonReader.skipValue();
            }
        }
        jsonReader.endObject();
        return a2.a();
    }

    private static f0.e.d.a.b.AbstractC0218d B(JsonReader jsonReader) throws IOException {
        f0.e.d.a.b.AbstractC0218d.AbstractC0219a a2 = f0.e.d.a.b.AbstractC0218d.a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String nextName = jsonReader.nextName();
            nextName.hashCode();
            switch (nextName) {
                case "address":
                    a2.b(jsonReader.nextLong());
                    break;
                case "code":
                    a2.c(jsonReader.nextString());
                    break;
                case "name":
                    a2.d(jsonReader.nextString());
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return a2.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static f0.e.d.a.b.AbstractC0220e C(JsonReader jsonReader) throws IOException {
        f0.e.d.a.b.AbstractC0220e.AbstractC0221a a2 = f0.e.d.a.b.AbstractC0220e.a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String nextName = jsonReader.nextName();
            nextName.hashCode();
            switch (nextName) {
                case "frames":
                    a2.b(n(jsonReader, d.a));
                    break;
                case "name":
                    a2.d(jsonReader.nextString());
                    break;
                case "importance":
                    a2.c(jsonReader.nextInt());
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return a2.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static f0.d.b D(JsonReader jsonReader) throws IOException {
        f0.d.b.a a2 = f0.d.b.a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String nextName = jsonReader.nextName();
            nextName.hashCode();
            if (nextName.equals("filename")) {
                a2.c(jsonReader.nextString());
            } else if (nextName.equals("contents")) {
                a2.b(Base64.decode(jsonReader.nextString(), 2));
            } else {
                jsonReader.skipValue();
            }
        }
        jsonReader.endObject();
        return a2.a();
    }

    private static f0.d E(JsonReader jsonReader) throws IOException {
        f0.d.a a2 = f0.d.a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String nextName = jsonReader.nextName();
            nextName.hashCode();
            if (nextName.equals("files")) {
                a2.b(n(jsonReader, new a() { // from class: com.google.firebase.crashlytics.h.p.h0.g
                    @Override // com.google.firebase.crashlytics.h.p.h0.j.a
                    public final Object a(JsonReader jsonReader2) {
                        f0.d.b D;
                        D = j.D(jsonReader2);
                        return D;
                    }
                }));
            } else if (nextName.equals("orgId")) {
                a2.c(jsonReader.nextString());
            } else {
                jsonReader.skipValue();
            }
        }
        jsonReader.endObject();
        return a2.a();
    }

    private static f0.e.AbstractC0227e F(JsonReader jsonReader) throws IOException {
        f0.e.AbstractC0227e.a a2 = f0.e.AbstractC0227e.a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String nextName = jsonReader.nextName();
            nextName.hashCode();
            switch (nextName) {
                case "buildVersion":
                    a2.b(jsonReader.nextString());
                    break;
                case "jailbroken":
                    a2.c(jsonReader.nextBoolean());
                    break;
                case "version":
                    a2.e(jsonReader.nextString());
                    break;
                case "platform":
                    a2.d(jsonReader.nextInt());
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return a2.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static f0.e.d.a.c G(JsonReader jsonReader) throws IOException {
        f0.e.d.a.c.AbstractC0224a a2 = f0.e.d.a.c.a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String nextName = jsonReader.nextName();
            nextName.hashCode();
            switch (nextName) {
                case "pid":
                    a2.d(jsonReader.nextInt());
                    break;
                case "processName":
                    a2.e(jsonReader.nextString());
                    break;
                case "defaultProcess":
                    a2.b(jsonReader.nextBoolean());
                    break;
                case "importance":
                    a2.c(jsonReader.nextInt());
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return a2.a();
    }

    private static f0 H(JsonReader jsonReader) throws IOException {
        f0.b b2 = f0.b();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String nextName = jsonReader.nextName();
            nextName.hashCode();
            switch (nextName) {
                case "ndkPayload":
                    b2.i(E(jsonReader));
                    break;
                case "sdkVersion":
                    b2.k(jsonReader.nextString());
                    break;
                case "appQualitySessionId":
                    b2.c(jsonReader.nextString());
                    break;
                case "appExitInfo":
                    b2.b(m(jsonReader));
                    break;
                case "buildVersion":
                    b2.d(jsonReader.nextString());
                    break;
                case "gmpAppId":
                    b2.g(jsonReader.nextString());
                    break;
                case "installationUuid":
                    b2.h(jsonReader.nextString());
                    break;
                case "firebaseInstallationId":
                    b2.f(jsonReader.nextString());
                    break;
                case "platform":
                    b2.j(jsonReader.nextInt());
                    break;
                case "displayVersion":
                    b2.e(jsonReader.nextString());
                    break;
                case "session":
                    b2.l(J(jsonReader));
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return b2.a();
    }

    private static f0.e.d.AbstractC0226e.b I(JsonReader jsonReader) throws IOException {
        f0.e.d.AbstractC0226e.b.a a2 = f0.e.d.AbstractC0226e.b.a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String nextName = jsonReader.nextName();
            nextName.hashCode();
            if (nextName.equals("variantId")) {
                a2.c(jsonReader.nextString());
            } else if (nextName.equals("rolloutId")) {
                a2.b(jsonReader.nextString());
            } else {
                jsonReader.skipValue();
            }
        }
        jsonReader.endObject();
        return a2.a();
    }

    private static f0.e J(JsonReader jsonReader) throws IOException {
        f0.e.b a2 = f0.e.a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String nextName = jsonReader.nextName();
            nextName.hashCode();
            switch (nextName) {
                case "startedAt":
                    a2.m(jsonReader.nextLong());
                    break;
                case "appQualitySessionId":
                    a2.c(jsonReader.nextString());
                    break;
                case "identifier":
                    a2.k(Base64.decode(jsonReader.nextString(), 2));
                    break;
                case "endedAt":
                    a2.f(Long.valueOf(jsonReader.nextLong()));
                    break;
                case "device":
                    a2.e(q(jsonReader));
                    break;
                case "events":
                    a2.g(n(jsonReader, new a() { // from class: com.google.firebase.crashlytics.h.p.h0.a
                        @Override // com.google.firebase.crashlytics.h.p.h0.j.a
                        public final Object a(JsonReader jsonReader2) {
                            f0.e.d r;
                            r = j.r(jsonReader2);
                            return r;
                        }
                    }));
                    break;
                case "os":
                    a2.l(F(jsonReader));
                    break;
                case "app":
                    a2.b(l(jsonReader));
                    break;
                case "user":
                    a2.n(K(jsonReader));
                    break;
                case "generator":
                    a2.h(jsonReader.nextString());
                    break;
                case "crashed":
                    a2.d(jsonReader.nextBoolean());
                    break;
                case "generatorType":
                    a2.i(jsonReader.nextInt());
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return a2.a();
    }

    private static f0.e.f K(JsonReader jsonReader) throws IOException {
        f0.e.f.a a2 = f0.e.f.a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            if (jsonReader.nextName().equals("identifier")) {
                a2.b(jsonReader.nextString());
            } else {
                jsonReader.skipValue();
            }
        }
        jsonReader.endObject();
        return a2.a();
    }

    private static f0.e.a l(JsonReader jsonReader) throws IOException {
        f0.e.a.AbstractC0212a a2 = f0.e.a.a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String nextName = jsonReader.nextName();
            nextName.hashCode();
            switch (nextName) {
                case "identifier":
                    a2.e(jsonReader.nextString());
                    break;
                case "developmentPlatform":
                    a2.b(jsonReader.nextString());
                    break;
                case "developmentPlatformVersion":
                    a2.c(jsonReader.nextString());
                    break;
                case "version":
                    a2.g(jsonReader.nextString());
                    break;
                case "installationUuid":
                    a2.f(jsonReader.nextString());
                    break;
                case "displayVersion":
                    a2.d(jsonReader.nextString());
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return a2.a();
    }

    private static f0.a m(JsonReader jsonReader) throws IOException {
        f0.a.b a2 = f0.a.a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String nextName = jsonReader.nextName();
            nextName.hashCode();
            switch (nextName) {
                case "buildIdMappingForArch":
                    a2.b(n(jsonReader, new a() { // from class: com.google.firebase.crashlytics.h.p.h0.c
                        @Override // com.google.firebase.crashlytics.h.p.h0.j.a
                        public final Object a(JsonReader jsonReader2) {
                            f0.a.AbstractC0210a o;
                            o = j.o(jsonReader2);
                            return o;
                        }
                    }));
                    break;
                case "pid":
                    a2.d(jsonReader.nextInt());
                    break;
                case "pss":
                    a2.f(jsonReader.nextLong());
                    break;
                case "rss":
                    a2.h(jsonReader.nextLong());
                    break;
                case "timestamp":
                    a2.i(jsonReader.nextLong());
                    break;
                case "processName":
                    a2.e(jsonReader.nextString());
                    break;
                case "reasonCode":
                    a2.g(jsonReader.nextInt());
                    break;
                case "traceFile":
                    a2.j(jsonReader.nextString());
                    break;
                case "importance":
                    a2.c(jsonReader.nextInt());
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return a2.a();
    }

    private static <T> List<T> n(JsonReader jsonReader, a<T> aVar) throws IOException {
        ArrayList arrayList = new ArrayList();
        jsonReader.beginArray();
        while (jsonReader.hasNext()) {
            arrayList.add(aVar.a(jsonReader));
        }
        jsonReader.endArray();
        return Collections.unmodifiableList(arrayList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static f0.a.AbstractC0210a o(JsonReader jsonReader) throws IOException {
        f0.a.AbstractC0210a.AbstractC0211a a2 = f0.a.AbstractC0210a.a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String nextName = jsonReader.nextName();
            nextName.hashCode();
            switch (nextName) {
                case "libraryName":
                    a2.d(jsonReader.nextString());
                    break;
                case "arch":
                    a2.b(jsonReader.nextString());
                    break;
                case "buildId":
                    a2.c(jsonReader.nextString());
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return a2.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static f0.c p(JsonReader jsonReader) throws IOException {
        f0.c.a a2 = f0.c.a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String nextName = jsonReader.nextName();
            nextName.hashCode();
            if (nextName.equals(RoomNotification.KEY)) {
                a2.b(jsonReader.nextString());
            } else if (nextName.equals("value")) {
                a2.c(jsonReader.nextString());
            } else {
                jsonReader.skipValue();
            }
        }
        jsonReader.endObject();
        return a2.a();
    }

    private static f0.e.c q(JsonReader jsonReader) throws IOException {
        f0.e.c.a a2 = f0.e.c.a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String nextName = jsonReader.nextName();
            nextName.hashCode();
            switch (nextName) {
                case "simulator":
                    a2.i(jsonReader.nextBoolean());
                    break;
                case "manufacturer":
                    a2.e(jsonReader.nextString());
                    break;
                case "ram":
                    a2.h(jsonReader.nextLong());
                    break;
                case "arch":
                    a2.b(jsonReader.nextInt());
                    break;
                case "diskSpace":
                    a2.d(jsonReader.nextLong());
                    break;
                case "cores":
                    a2.c(jsonReader.nextInt());
                    break;
                case "model":
                    a2.f(jsonReader.nextString());
                    break;
                case "state":
                    a2.j(jsonReader.nextInt());
                    break;
                case "modelClass":
                    a2.g(jsonReader.nextString());
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return a2.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static f0.e.d r(JsonReader jsonReader) throws IOException {
        f0.e.d.b a2 = f0.e.d.a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String nextName = jsonReader.nextName();
            nextName.hashCode();
            switch (nextName) {
                case "device":
                    a2.c(u(jsonReader));
                    break;
                case "rollouts":
                    a2.e(A(jsonReader));
                    break;
                case "app":
                    a2.b(s(jsonReader));
                    break;
                case "log":
                    a2.d(y(jsonReader));
                    break;
                case "type":
                    a2.g(jsonReader.nextString());
                    break;
                case "timestamp":
                    a2.f(jsonReader.nextLong());
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return a2.a();
    }

    private static f0.e.d.a s(JsonReader jsonReader) throws IOException {
        f0.e.d.a.AbstractC0213a a2 = f0.e.d.a.a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String nextName = jsonReader.nextName();
            nextName.hashCode();
            switch (nextName) {
                case "appProcessDetails":
                    a2.b(n(jsonReader, new a() { // from class: com.google.firebase.crashlytics.h.p.h0.e
                        @Override // com.google.firebase.crashlytics.h.p.h0.j.a
                        public final Object a(JsonReader jsonReader2) {
                            f0.e.d.a.c G;
                            G = j.G(jsonReader2);
                            return G;
                        }
                    }));
                    break;
                case "background":
                    a2.c(Boolean.valueOf(jsonReader.nextBoolean()));
                    break;
                case "execution":
                    a2.f(v(jsonReader));
                    break;
                case "internalKeys":
                    a2.g(n(jsonReader, new a() { // from class: com.google.firebase.crashlytics.h.p.h0.i
                        @Override // com.google.firebase.crashlytics.h.p.h0.j.a
                        public final Object a(JsonReader jsonReader2) {
                            f0.c p;
                            p = j.p(jsonReader2);
                            return p;
                        }
                    }));
                    break;
                case "customAttributes":
                    a2.e(n(jsonReader, new a() { // from class: com.google.firebase.crashlytics.h.p.h0.i
                        @Override // com.google.firebase.crashlytics.h.p.h0.j.a
                        public final Object a(JsonReader jsonReader2) {
                            f0.c p;
                            p = j.p(jsonReader2);
                            return p;
                        }
                    }));
                    break;
                case "uiOrientation":
                    a2.h(jsonReader.nextInt());
                    break;
                case "currentProcessDetails":
                    a2.d(G(jsonReader));
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return a2.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static f0.e.d.a.b.AbstractC0214a t(JsonReader jsonReader) throws IOException {
        f0.e.d.a.b.AbstractC0214a.AbstractC0215a a2 = f0.e.d.a.b.AbstractC0214a.a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String nextName = jsonReader.nextName();
            nextName.hashCode();
            switch (nextName) {
                case "name":
                    a2.c(jsonReader.nextString());
                    break;
                case "size":
                    a2.d(jsonReader.nextLong());
                    break;
                case "uuid":
                    a2.f(Base64.decode(jsonReader.nextString(), 2));
                    break;
                case "baseAddress":
                    a2.b(jsonReader.nextLong());
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return a2.a();
    }

    private static f0.e.d.c u(JsonReader jsonReader) throws IOException {
        f0.e.d.c.a a2 = f0.e.d.c.a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String nextName = jsonReader.nextName();
            nextName.hashCode();
            switch (nextName) {
                case "batteryLevel":
                    a2.b(Double.valueOf(jsonReader.nextDouble()));
                    break;
                case "batteryVelocity":
                    a2.c(jsonReader.nextInt());
                    break;
                case "orientation":
                    a2.e(jsonReader.nextInt());
                    break;
                case "diskUsed":
                    a2.d(jsonReader.nextLong());
                    break;
                case "ramUsed":
                    a2.g(jsonReader.nextLong());
                    break;
                case "proximityOn":
                    a2.f(jsonReader.nextBoolean());
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return a2.a();
    }

    private static f0.e.d.a.b v(JsonReader jsonReader) throws IOException {
        f0.e.d.a.b.AbstractC0216b a2 = f0.e.d.a.b.a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String nextName = jsonReader.nextName();
            nextName.hashCode();
            switch (nextName) {
                case "appExitInfo":
                    a2.b(m(jsonReader));
                    break;
                case "threads":
                    a2.f(n(jsonReader, new a() { // from class: com.google.firebase.crashlytics.h.p.h0.f
                        @Override // com.google.firebase.crashlytics.h.p.h0.j.a
                        public final Object a(JsonReader jsonReader2) {
                            f0.e.d.a.b.AbstractC0220e C;
                            C = j.C(jsonReader2);
                            return C;
                        }
                    }));
                    break;
                case "signal":
                    a2.e(B(jsonReader));
                    break;
                case "binaries":
                    a2.c(n(jsonReader, new a() { // from class: com.google.firebase.crashlytics.h.p.h0.h
                        @Override // com.google.firebase.crashlytics.h.p.h0.j.a
                        public final Object a(JsonReader jsonReader2) {
                            f0.e.d.a.b.AbstractC0214a t;
                            t = j.t(jsonReader2);
                            return t;
                        }
                    }));
                    break;
                case "exception":
                    a2.d(w(jsonReader));
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return a2.a();
    }

    private static f0.e.d.a.b.c w(JsonReader jsonReader) throws IOException {
        f0.e.d.a.b.c.AbstractC0217a a2 = f0.e.d.a.b.c.a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String nextName = jsonReader.nextName();
            nextName.hashCode();
            switch (nextName) {
                case "frames":
                    a2.c(n(jsonReader, d.a));
                    break;
                case "reason":
                    a2.e(jsonReader.nextString());
                    break;
                case "type":
                    a2.f(jsonReader.nextString());
                    break;
                case "causedBy":
                    a2.b(w(jsonReader));
                    break;
                case "overflowCount":
                    a2.d(jsonReader.nextInt());
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return a2.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static f0.e.d.a.b.AbstractC0220e.AbstractC0222b x(JsonReader jsonReader) throws IOException {
        f0.e.d.a.b.AbstractC0220e.AbstractC0222b.AbstractC0223a a2 = f0.e.d.a.b.AbstractC0220e.AbstractC0222b.a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String nextName = jsonReader.nextName();
            nextName.hashCode();
            switch (nextName) {
                case "offset":
                    a2.d(jsonReader.nextLong());
                    break;
                case "symbol":
                    a2.f(jsonReader.nextString());
                    break;
                case "pc":
                    a2.e(jsonReader.nextLong());
                    break;
                case "file":
                    a2.b(jsonReader.nextString());
                    break;
                case "importance":
                    a2.c(jsonReader.nextInt());
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return a2.a();
    }

    private static f0.e.d.AbstractC0225d y(JsonReader jsonReader) throws IOException {
        f0.e.d.AbstractC0225d.a a2 = f0.e.d.AbstractC0225d.a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            if (jsonReader.nextName().equals("content")) {
                a2.b(jsonReader.nextString());
            } else {
                jsonReader.skipValue();
            }
        }
        jsonReader.endObject();
        return a2.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static f0.e.d.AbstractC0226e z(JsonReader jsonReader) throws IOException {
        f0.e.d.AbstractC0226e.a a2 = f0.e.d.AbstractC0226e.a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String nextName = jsonReader.nextName();
            nextName.hashCode();
            switch (nextName) {
                case "parameterKey":
                    a2.b(jsonReader.nextString());
                    break;
                case "templateVersion":
                    a2.e(jsonReader.nextLong());
                    break;
                case "rolloutVariant":
                    a2.d(I(jsonReader));
                    break;
                case "parameterValue":
                    a2.c(jsonReader.nextString());
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return a2.a();
    }

    public f0 L(String str) throws IOException {
        try {
            JsonReader jsonReader = new JsonReader(new StringReader(str));
            try {
                f0 H = H(jsonReader);
                jsonReader.close();
                return H;
            } catch (Throwable th) {
                try {
                    jsonReader.close();
                } catch (Throwable unused) {
                }
                throw th;
            }
        } catch (IllegalStateException e2) {
            throw new IOException(e2);
        }
    }

    public String M(f0 f0Var) {
        return a.b(f0Var);
    }

    public f0.e.d a(String str) throws IOException {
        try {
            JsonReader jsonReader = new JsonReader(new StringReader(str));
            try {
                f0.e.d r = r(jsonReader);
                jsonReader.close();
                return r;
            } catch (Throwable th) {
                try {
                    jsonReader.close();
                } catch (Throwable unused) {
                }
                throw th;
            }
        } catch (IllegalStateException e2) {
            throw new IOException(e2);
        }
    }

    public String b(f0.e.d dVar) {
        return a.b(dVar);
    }
}
