# Лаб 16 — Киноны тасалбарын үнэ

**Ц.Бэлгүтэй · B232270053**  
F.CSA313 — Программ хангамжийн чанарын баталгаа ба тест

[Ажиллуулсан орчин](results/versions.txt)

```text
openjdk version "17.0.21.1" 2026-11-17
OpenJDK Runtime Environment Temurin-17.0.21.1+2 (build 17.0.21.1+2)
OpenJDK 64-Bit Server VM Temurin-17.0.21.1+2 (build 17.0.21.1+2, mixed mode, sharing)
Apache Maven 3.9.9 (8e8579a9e76f7d015ee5ec7bfcdc97d260186937)
Maven home: /opt/homebrew/Cellar/maven/3.9.9/libexec
Java version: 17.0.21.1, vendor: Eclipse Adoptium, runtime: /Users/belguteitsogbayar/Documents/Codex/2026-12-20/proc/work/jdk/jdk-17.0.21.1+2/Contents/Home
Default locale: en_US, platform encoding: UTF-8
OS name: "mac os x", version: "14.5", arch: "aarch64", family: "mac"
```

## Тестээр илрүүлсэн алдаанууд

[Тестийн дизайн](test-design.md)-д нас, өдрийн төрөл, бүлгийн хэмжээг ангилж, зааг тус бүрд хүлээгдэх үнийг тооцсон. [Дизайны commit](https://github.com/KarmenKei/batalgaa-lab-16/commit/abcee94) нь [JUnit тестийн commit](https://github.com/KarmenKei/batalgaa-lab-16/commit/7ba878a)-оос өмнө орсон.

[Засварын өмнөх код](https://github.com/KarmenKei/batalgaa-lab-16/blob/7ba878a/src/main/java/mn/edu/must/sqat/TicketPricing.java#L32-L60) дээр 42 тестээс [8 нь унасан](results/mvn-test-red.txt). Зургаан тохиолдол нэг шалтгаантай тул нийт гурван мөрөнд засвар хийв.

| № | Анхны мөр ба код | Спецификаци | Тест ба бодит зөрүү | Төрөл |
|---|---|---|---|---|
| 1 | 36, `age <= 6` | 5 нас хүртэл үнэгүй, 6 наснаас 5 000 ₮ | `basePriceAtBoundaries` (T07, 6 нас) — `expected: <5000> but was: <0>` | Дээд зааг |
| 2 | 42, `age > 65` | 65 нас хүрсэн өдрөөс ахмадын үнэ 4 000 ₮ | `basePriceAtBoundaries` (T15, 65 нас) — `expected: <4000> but was: <10000>` | Доод зааг |
| 3 | 55, `price + price / 20` | Амралтын өдөр 20% нэмээд, 10 ба түүнээс олон хүнд 15% хөнгөлнө | `finalPriceByDayAndGroup` (T28) — `expected: <12000> but was: <10500>`, (T30) — `expected: <10200> but was: <8925>` | Нэмэгдлийн хувь |

Гурав дахь алдаа T28–T31, T33, T34-д илэрсэн. Жишээлбэл, 10 хүнтэй бүлгийн том хүний үнийг 10 500 × 0.85 = 8 925 гэж бодсон байв. Зөв дүн нь 12 000 × 0.85 = 10 200 ₮. Харин T32-д суурь үнэ тэг тул буруу хувиар нэмсэн ч үр дүн өөрчлөгдөхгүй.
