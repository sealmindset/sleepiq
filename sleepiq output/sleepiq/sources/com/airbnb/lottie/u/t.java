package com.airbnb.lottie.u;

import android.graphics.Rect;
import android.util.JsonReader;
import com.airbnb.lottie.s.k.d;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* compiled from: LottieCompositionParser.java */
/* loaded from: classes.dex */
public class t {
    public static com.airbnb.lottie.d a(JsonReader jsonReader) throws IOException {
        c.e.h<com.airbnb.lottie.s.d> hVar;
        HashMap hashMap;
        float e2 = com.airbnb.lottie.v.f.e();
        c.e.d<com.airbnb.lottie.s.k.d> dVar = new c.e.d<>();
        ArrayList arrayList = new ArrayList();
        HashMap hashMap2 = new HashMap();
        HashMap hashMap3 = new HashMap();
        HashMap hashMap4 = new HashMap();
        c.e.h<com.airbnb.lottie.s.d> hVar2 = new c.e.h<>();
        com.airbnb.lottie.d dVar2 = new com.airbnb.lottie.d();
        jsonReader.beginObject();
        int i2 = 0;
        float f2 = 0.0f;
        float f3 = 0.0f;
        float f4 = 0.0f;
        int i3 = 0;
        while (jsonReader.hasNext()) {
            String nextName = jsonReader.nextName();
            nextName.hashCode();
            switch (nextName) {
                case "assets":
                    hVar = hVar2;
                    hashMap = hashMap4;
                    b(jsonReader, dVar2, hashMap2, hashMap3);
                    continue;
                case "layers":
                    hVar = hVar2;
                    hashMap = hashMap4;
                    e(jsonReader, dVar2, arrayList, dVar);
                    continue;
                case "h":
                    hVar = hVar2;
                    hashMap = hashMap4;
                    i3 = jsonReader.nextInt();
                    continue;
                case "v":
                    hVar = hVar2;
                    hashMap = hashMap4;
                    String[] split = jsonReader.nextString().split("\\.");
                    if (!com.airbnb.lottie.v.f.h(Integer.parseInt(split[0]), Integer.parseInt(split[1]), Integer.parseInt(split[2]), 4, 4, 0)) {
                        dVar2.a("Lottie only supports bodymovin >= 4.4.0");
                        break;
                    } else {
                        continue;
                    }
                case "w":
                    hVar = hVar2;
                    hashMap = hashMap4;
                    i2 = jsonReader.nextInt();
                    continue;
                case "fr":
                    hVar = hVar2;
                    hashMap = hashMap4;
                    f4 = (float) jsonReader.nextDouble();
                    continue;
                case "ip":
                    hVar = hVar2;
                    hashMap = hashMap4;
                    f2 = (float) jsonReader.nextDouble();
                    continue;
                case "op":
                    hVar = hVar2;
                    hashMap = hashMap4;
                    f3 = ((float) jsonReader.nextDouble()) - 0.01f;
                    continue;
                case "chars":
                    c(jsonReader, dVar2, hVar2);
                    break;
                case "fonts":
                    d(jsonReader, hashMap4);
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
            hVar = hVar2;
            hashMap = hashMap4;
            hashMap4 = hashMap;
            hVar2 = hVar;
        }
        jsonReader.endObject();
        dVar2.n(new Rect(0, 0, (int) (i2 * e2), (int) (i3 * e2)), f2, f3, f4, arrayList, dVar, hashMap2, hashMap3, hVar2, hashMap4);
        return dVar2;
    }

    private static void b(JsonReader jsonReader, com.airbnb.lottie.d dVar, Map<String, List<com.airbnb.lottie.s.k.d>> map, Map<String, com.airbnb.lottie.g> map2) throws IOException {
        jsonReader.beginArray();
        while (jsonReader.hasNext()) {
            ArrayList arrayList = new ArrayList();
            c.e.d dVar2 = new c.e.d();
            jsonReader.beginObject();
            String str = null;
            String str2 = null;
            String str3 = null;
            int i2 = 0;
            int i3 = 0;
            while (jsonReader.hasNext()) {
                String nextName = jsonReader.nextName();
                nextName.hashCode();
                switch (nextName) {
                    case "layers":
                        jsonReader.beginArray();
                        while (jsonReader.hasNext()) {
                            com.airbnb.lottie.s.k.d a = s.a(jsonReader, dVar);
                            dVar2.k(a.b(), a);
                            arrayList.add(a);
                        }
                        jsonReader.endArray();
                        break;
                    case "h":
                        i3 = jsonReader.nextInt();
                        break;
                    case "p":
                        str2 = jsonReader.nextString();
                        break;
                    case "u":
                        str3 = jsonReader.nextString();
                        break;
                    case "w":
                        i2 = jsonReader.nextInt();
                        break;
                    case "id":
                        str = jsonReader.nextString();
                        break;
                    default:
                        jsonReader.skipValue();
                        break;
                }
            }
            jsonReader.endObject();
            if (str2 != null) {
                com.airbnb.lottie.g gVar = new com.airbnb.lottie.g(i2, i3, str, str2, str3);
                map2.put(gVar.c(), gVar);
            } else {
                map.put(str, arrayList);
            }
        }
        jsonReader.endArray();
    }

    private static void c(JsonReader jsonReader, com.airbnb.lottie.d dVar, c.e.h<com.airbnb.lottie.s.d> hVar) throws IOException {
        jsonReader.beginArray();
        while (jsonReader.hasNext()) {
            com.airbnb.lottie.s.d a = j.a(jsonReader, dVar);
            hVar.k(a.hashCode(), a);
        }
        jsonReader.endArray();
    }

    private static void d(JsonReader jsonReader, Map<String, com.airbnb.lottie.s.c> map) throws IOException {
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String nextName = jsonReader.nextName();
            nextName.hashCode();
            if (nextName.equals("list")) {
                jsonReader.beginArray();
                while (jsonReader.hasNext()) {
                    com.airbnb.lottie.s.c a = k.a(jsonReader);
                    map.put(a.b(), a);
                }
                jsonReader.endArray();
            } else {
                jsonReader.skipValue();
            }
        }
        jsonReader.endObject();
    }

    private static void e(JsonReader jsonReader, com.airbnb.lottie.d dVar, List<com.airbnb.lottie.s.k.d> list, c.e.d<com.airbnb.lottie.s.k.d> dVar2) throws IOException {
        jsonReader.beginArray();
        int i2 = 0;
        while (jsonReader.hasNext()) {
            com.airbnb.lottie.s.k.d a = s.a(jsonReader, dVar);
            if (a.d() == d.a.Image) {
                i2++;
            }
            list.add(a);
            dVar2.k(a.b(), a);
            if (i2 > 4) {
                com.airbnb.lottie.c.d("You have " + i2 + " images. Lottie should primarily be used with shapes. If you are using Adobe Illustrator, convert the Illustrator layers to shape layers.");
            }
        }
        jsonReader.endArray();
    }
}
