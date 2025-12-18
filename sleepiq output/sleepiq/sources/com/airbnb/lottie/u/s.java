package com.airbnb.lottie.u;

import android.graphics.Color;
import android.graphics.Rect;
import android.util.JsonReader;
import com.airbnb.lottie.s.k.d;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;

/* compiled from: LayerParser.java */
/* loaded from: classes.dex */
public class s {
    public static com.airbnb.lottie.s.k.d a(JsonReader jsonReader, com.airbnb.lottie.d dVar) throws IOException {
        ArrayList arrayList;
        ArrayList arrayList2;
        d.b bVar = d.b.None;
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        jsonReader.beginObject();
        Float valueOf = Float.valueOf(1.0f);
        Float valueOf2 = Float.valueOf(0.0f);
        d.b bVar2 = bVar;
        d.a aVar = null;
        String str = null;
        com.airbnb.lottie.s.i.l lVar = null;
        com.airbnb.lottie.s.i.j jVar = null;
        com.airbnb.lottie.s.i.k kVar = null;
        com.airbnb.lottie.s.i.b bVar3 = null;
        long j2 = 0;
        long j3 = -1;
        float f2 = 0.0f;
        float f3 = 0.0f;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        float f4 = 1.0f;
        float f5 = 0.0f;
        int i5 = 0;
        int i6 = 0;
        String str2 = null;
        String str3 = "UNSET";
        while (jsonReader.hasNext()) {
            String nextName = jsonReader.nextName();
            nextName.hashCode();
            switch (nextName) {
                case "parent":
                    j3 = jsonReader.nextInt();
                    continue;
                case "shapes":
                    jsonReader.beginArray();
                    while (jsonReader.hasNext()) {
                        com.airbnb.lottie.s.j.b a = g.a(jsonReader, dVar);
                        if (a != null) {
                            arrayList4.add(a);
                        }
                    }
                    jsonReader.endArray();
                    continue;
                case "h":
                    i6 = (int) (jsonReader.nextInt() * com.airbnb.lottie.v.f.e());
                    continue;
                case "t":
                    jsonReader.beginObject();
                    while (jsonReader.hasNext()) {
                        String nextName2 = jsonReader.nextName();
                        nextName2.hashCode();
                        if (nextName2.equals("a")) {
                            jsonReader.beginArray();
                            if (jsonReader.hasNext()) {
                                kVar = b.a(jsonReader, dVar);
                            }
                            while (jsonReader.hasNext()) {
                                jsonReader.skipValue();
                            }
                            jsonReader.endArray();
                        } else if (nextName2.equals("d")) {
                            jVar = d.d(jsonReader, dVar);
                        } else {
                            jsonReader.skipValue();
                        }
                    }
                    jsonReader.endObject();
                    continue;
                case "w":
                    i5 = (int) (jsonReader.nextInt() * com.airbnb.lottie.v.f.e());
                    continue;
                case "cl":
                    str2 = jsonReader.nextString();
                    continue;
                case "ef":
                    jsonReader.beginArray();
                    ArrayList arrayList5 = new ArrayList();
                    while (jsonReader.hasNext()) {
                        jsonReader.beginObject();
                        while (jsonReader.hasNext()) {
                            String nextName3 = jsonReader.nextName();
                            nextName3.hashCode();
                            if (nextName3.equals("nm")) {
                                arrayList5.add(jsonReader.nextString());
                            } else {
                                jsonReader.skipValue();
                            }
                        }
                        jsonReader.endObject();
                    }
                    jsonReader.endArray();
                    dVar.a("Lottie doesn't support layer effects. If you are using them for  fills, strokes, trim paths etc. then try adding them directly as contents  in your shape. Found: " + arrayList5);
                    continue;
                case "ip":
                    f2 = (float) jsonReader.nextDouble();
                    continue;
                case "ks":
                    lVar = c.a(jsonReader, dVar);
                    continue;
                case "nm":
                    str3 = jsonReader.nextString();
                    continue;
                case "op":
                    f3 = (float) jsonReader.nextDouble();
                    continue;
                case "sc":
                    i4 = Color.parseColor(jsonReader.nextString());
                    continue;
                case "sh":
                    i3 = (int) (jsonReader.nextInt() * com.airbnb.lottie.v.f.e());
                    continue;
                case "sr":
                    f4 = (float) jsonReader.nextDouble();
                    continue;
                case "st":
                    f5 = (float) jsonReader.nextDouble();
                    continue;
                case "sw":
                    i2 = (int) (jsonReader.nextInt() * com.airbnb.lottie.v.f.e());
                    continue;
                case "tm":
                    bVar3 = d.f(jsonReader, dVar, false);
                    continue;
                case "tt":
                    bVar2 = d.b.values()[jsonReader.nextInt()];
                    break;
                case "ty":
                    int nextInt = jsonReader.nextInt();
                    aVar = d.a.Unknown;
                    if (nextInt < aVar.ordinal()) {
                        aVar = d.a.values()[nextInt];
                        break;
                    }
                    break;
                case "ind":
                    j2 = jsonReader.nextInt();
                    break;
                case "refId":
                    str = jsonReader.nextString();
                    break;
                case "masksProperties":
                    jsonReader.beginArray();
                    while (jsonReader.hasNext()) {
                        arrayList3.add(u.a(jsonReader, dVar));
                    }
                    jsonReader.endArray();
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        float f6 = f2 / f4;
        float f7 = f3 / f4;
        ArrayList arrayList6 = new ArrayList();
        if (f6 > 0.0f) {
            arrayList = arrayList3;
            arrayList2 = arrayList6;
            arrayList2.add(new com.airbnb.lottie.w.a(dVar, valueOf2, valueOf2, null, 0.0f, Float.valueOf(f6)));
        } else {
            arrayList = arrayList3;
            arrayList2 = arrayList6;
        }
        if (f7 <= 0.0f) {
            f7 = dVar.f();
        }
        arrayList2.add(new com.airbnb.lottie.w.a(dVar, valueOf, valueOf, null, f6, Float.valueOf(f7)));
        arrayList2.add(new com.airbnb.lottie.w.a(dVar, valueOf2, valueOf2, null, f7, Float.valueOf(Float.MAX_VALUE)));
        if (str3.endsWith(".ai") || "ai".equals(str2)) {
            dVar.a("Convert your Illustrator layers to shape layers.");
        }
        return new com.airbnb.lottie.s.k.d(arrayList4, dVar, str3, j2, aVar, j3, str, arrayList, lVar, i2, i3, i4, f4, f5, i5, i6, jVar, kVar, arrayList2, bVar2, bVar3);
    }

    public static com.airbnb.lottie.s.k.d b(com.airbnb.lottie.d dVar) {
        Rect b2 = dVar.b();
        return new com.airbnb.lottie.s.k.d(Collections.emptyList(), dVar, "__container", -1L, d.a.PreComp, -1L, null, Collections.emptyList(), new com.airbnb.lottie.s.i.l(), 0, 0, 0, 0.0f, 0.0f, b2.width(), b2.height(), null, null, Collections.emptyList(), d.b.None, null);
    }
}
