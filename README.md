# Courier Tracking Sistemi (Kafka + Redis + H2)

Bu proje, kuryelerin konumlarını takip eden ve aşağıdaki iş kurallarını uygulayan
mikroservis tabanlı bir sistemdir.

## 🎯 Amaç

- Kurye konumları HTTP üzerinden alınır
- Kafka üzerinden event olarak yayınlanır
- Migros mağazalarına **100 metre** mesafeye giren kuryeler tespit edilir
- Aynı mağazaya **1 dakikadan kısa sürede** tekrar giriş **yeni giriş sayılmaz**
- Kurye bazında **toplam kat edilen mesafe** hesaplanır
- Hatalı mesajlar **Dead Letter Queue (DLT)**’ye düşer

---
distance-service (Distance Calculation + H2)
### Kullanılan Teknolojiler
- Java 17
- Spring Boot
- Apache Kafka
- Redis
- H2 Database
- Docker & Docker Compose
- OpenAPI (Swagger)

---

## 🧩 Servisler

| Servis | Port | Açıklama |
|------|------|---------|
| ingestion-service | 8081 | Konum alır, Kafka’ya event basar |
| tracking-service | 8082 | Mağaza girişi tespit eder |
| distance-service | 8083 | Toplam mesafeyi hesaplar |
| Kafka | 9092 | Event altyapısı |
| Redis | 6379 | Cache + lock |
| H2 | in-memory | Veri saklama |
## ▶️ Çalıştırma

### 1️⃣ Altyapıyı Docker ile ayağa kaldır

> Kafka, Redis ve Kafdrop sadece docker-compose ile çalışır.

```bash
docker compose up
Bu komut aşağıdaki servisleri ayağa kaldırır:

Kafka (9092)

Redis (6379)

Kafdrop (9000)

2️⃣ Servisleri Maven ile çalıştır

Her servisi ayrı terminalde çalıştır:

ingestion-service
cd ingestion-service
mvn spring-boot:run

Port: 8081

tracking-service
cd tracking-service
mvn spring-boot:run

Port: 8082

distance-service
cd distance-service
mvn spring-boot:run

Port: 8083

📘 Swagger UI

Her servis Swagger UI ile test edilebilir:

Ingestion Service

http://localhost:8081/swagger-ui.html

Tracking Service

http://localhost:8082/swagger-ui.html

Distance Service

http://localhost:8083/swagger-ui.html

🔎 Kafka UI (Kafdrop)

Kafka topic’lerini ve mesajları görmek için:

http://localhost:9000


Önemli topic’ler:

courier.location.received

courier.location.received.DLT

🚀 Uçtan Uca Test Senaryosu
1️⃣ Konum gönder (ingestion-service)
curl -X POST http://localhost:8081/locations \
  -H "Content-Type: application/json" \
  -d '{
  "courierId": "x2",
  "lat": 40.9923307,
  "lng": 29.1244229,
  "timestamp": "2026-01-06T22:24:44.884Z"
}'

2️⃣ Mağaza giriş sayısını kontrol et (tracking-service)

curl http://localhost:8082/entries/count

Kurye bir mağazanın 100 metre içine girdiyse +1
Aynı mağazaya 1 dakika içinde tekrar girerse artmaz

3️⃣ Toplam mesafeyi sorgula (distance-service)
curl http://localhost:8083/distance/c1

➡️ Kurye c1 için toplam kat edilen mesafeyi (metre) döner.

🔐 1 Dakika Kuralı (Redis Lock)

Aynı kurye + aynı mağaza için

60 saniyelik Redis lock alınır

Lock aktifken yeni giriş DB’ye yazılmaz

Lock alınamazsa log atılır

🧪 Dead Letter Queue (DLQ)

Kafka consumer’da hata olursa mesaj otomatik olarak:

courier.location.received.DLT


topic’ine düşer.

Hatalı örnek payload:

{
  "courierId": "c1",
  "lat": "NOT_A_NUMBER",
  "lng": 29.1
}


Bu mesaj DLT’ye yönlendirilir.

 🧩 Design Patterns

1️⃣ Event-Driven Architecture (EDA) ✅
Nerede?

ingestion-service → Kafka’ya event üretir

tracking-service ve distance-service → aynı event’i bağımsız tüketir
Sistemi event-driven tasarladık; ingestion yalnızca event üretir, tracking ve distance servisleri aynı event’i kendi sorumlulukları kapsamında işler.

Neden?

Servisler birbirinden habersiz

Yeni bir consumer eklemek çok kolay

Loose coupling


2️⃣ Publish–Subscribe Pattern ✅
Nerede?

Kafka topic: courier.location.received

1 producer → N consumer

Örnek:

tracking-service → mağaza girişleri

distance-service → mesafe hesaplama

Kafka üzerinde publish–subscribe modeli kullandık; aynı event birden fazla servis tarafından farklı amaçlarla tüketiliyor.

3️⃣ Repository Pattern ✅