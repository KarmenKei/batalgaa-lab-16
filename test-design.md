# Киноны тасалбарын үнийн тест дизайн

Үнийн дүрмийг [TicketPricing-ийн Javadoc](src/main/java/mn/edu/must/sqat/TicketPricing.java#L8-L24)-аас авсан. Үнэ нь нэг хүнийх бөгөөд төгрөгөөр илэрхийлэгдэнэ.

## 1. Эквивалент ангиуд (EP)

| ID | Насны ангилал | Нас | Суурь үнэ эсвэл алдаа |
|---|---|---|---|
| E1 | Доод хязгаараас бага | age < 0 | IllegalArgumentException |
| E2 | Бага насны хүүхэд | 0–5 | 0 |
| E3 | Хүүхэд | 6–17 | 5 000 |
| E4 | Том хүн | 18–64 | 10 000 |
| E5 | Ахмад | 65–120 | 4 000 |
| E6 | Дээд хязгаараас их | age > 120 | IllegalArgumentException |

| ID | Хэмжигдэхүүн | Утга | Эцсийн үнэд үзүүлэх нөлөө |
|---|---|---|---|
| F1 | weekend | false | Суурь үнэ хэвээр |
| F2 | weekend | true | Суурь үнэ 20% өснө |
| F3 | groupSize | 1-ээс бага | IllegalArgumentException |
| F4 | groupSize | 1–9 | Хөнгөлөлтгүй |
| F5 | groupSize | 10 ба түүнээс олон | Тухайн өдрийн үнийн 85%-ийг төлнө |

Насны зургаан анги эцсийн үнэд мөн үйлчилнэ. Амралтын өдөр 10 хүнтэй бүлгийн том хүн 10 000 × 120 / 100 = 12 000, дараа нь 12 000 × 85 / 100 = 10 200 төгрөг төлнө. Тооцоог бүхэл тоогоор хийнэ.

## 2. Зааг утгын шинжилгээ (BVA)

| Зааг | Шалгах утгууд | Ямар өөрчлөлт гарах вэ? |
|---|---|---|
| E1 / E2 | −2, −1, 0, 1 | 0 наснаас үнэгүй тасалбар олгоно |
| E2 / E3 | 4, 5, 6, 7 | 6 наснаас 5 000 төгрөг төлнө |
| E3 / E4 | 16, 17, 18, 19 | 18 наснаас 10 000 төгрөг төлнө |
| E4 / E5 | 63, 64, 65, 66 | 65 наснаас 4 000 төгрөг төлнө |
| E5 / E6 | 119, 120, 121, 122 | 120 нас зөвшөөрөгдөнө, 121 наснаас алдаа гарна |
| F3 / F4 | −1, 0, 1, 2 | 1 хүнтэй бол тасалбар авч болно |
| F4 / F5 | 8, 9, 10, 11 | Яг 10 хүнээс хөнгөлөлт эхэлнэ |
| F1 / F2 | false, true | Логик утгын хоёр төлөвийг ижил нас, ижил бүлгээр харьцуулна |

## 3. JUnit тестийн төлөвлөгөө

Мөр бүр нэг дуудлагыг шалгана. T02, T22, T26 нь эхний найман тестэд багтсан тул давтан бичихгүй. Бусад мөрийг хүлээгдэх үр дүнгийн төрлөөр бүлэглэж параметртэй тестэд оруулна.

| ID | Дуудлага | Хүлээгдэх үр дүн | EP / BVA |
|---|---|---|---|
| T01 | basePrice(-2) | IllegalArgumentException | E1 |
| T02 | basePrice(-1) | IllegalArgumentException | E1 |
| T03 | basePrice(0) | 0 | E2 доод |
| T04 | basePrice(1) | 0 | E2 |
| T05 | basePrice(4) | 0 | E2 |
| T06 | basePrice(5) | 0 | E2 дээд |
| T07 | basePrice(6) | 5000 | E3 доод |
| T08 | basePrice(7) | 5000 | E3 |
| T09 | basePrice(16) | 5000 | E3 |
| T10 | basePrice(17) | 5000 | E3 дээд |
| T11 | basePrice(18) | 10000 | E4 доод |
| T12 | basePrice(19) | 10000 | E4 |
| T13 | basePrice(63) | 10000 | E4 |
| T14 | basePrice(64) | 10000 | E4 дээд |
| T15 | basePrice(65) | 4000 | E5 доод |
| T16 | basePrice(66) | 4000 | E5 |
| T17 | basePrice(119) | 4000 | E5 |
| T18 | basePrice(120) | 4000 | E5 дээд |
| T19 | basePrice(121) | IllegalArgumentException | E6 |
| T20 | basePrice(122) | IllegalArgumentException | E6 |
| T21 | finalPrice(30, false, -1) | IllegalArgumentException | F3 |
| T22 | finalPrice(30, false, 0) | IllegalArgumentException | F3 |
| T23 | finalPrice(30, false, 1) | 10000 | F1, F4 доод |
| T24 | finalPrice(30, false, 2) | 10000 | F1, F4 |
| T25a | finalPrice(30, false, 8) | 10000 | F1, F4 |
| T25b | finalPrice(30, false, 9) | 10000 | F1, F4 дээд |
| T26 | finalPrice(30, false, 10) | 8500 | F1, F5 доод |
| T27 | finalPrice(30, false, 11) | 8500 | F1, F5 |
| T28 | finalPrice(30, true, 1) | 12000 | F2, F4 доод |
| T29 | finalPrice(30, true, 9) | 12000 | F2, F4 дээд |
| T30 | finalPrice(30, true, 10) | 10200 | F2, F5 доод |
| T31 | finalPrice(30, true, 11) | 10200 | F2, F5 |
| T32 | finalPrice(5, true, 10) | 0 | E2, F2, F5 |
| T33 | finalPrice(12, true, 10) | 5100 | E3, F2, F5 |
| T34 | finalPrice(70, true, 10) | 4080 | E5, F2, F5 |
| T35 | finalPrice(-1, false, 1) | IllegalArgumentException | E1, F1, F4 |
| T36 | finalPrice(121, true, 10) | IllegalArgumentException | E6, F2, F5 |
