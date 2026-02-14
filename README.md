Latihan 1
1️⃣ Apa yang dilakukan @SpringBootApplication saat aplikasi dijalankan?

@SpringBootApplication adalah anotasi utama yang melakukan 3 hal otomatis:

✅ a. @Configuration

Menandakan class ini berisi konfigurasi Spring.

➡️ Spring tahu ini sumber bean & pengaturan.

✅ b. @EnableAutoConfiguration

Spring Boot otomatis mengatur:

Tomcat

Jackson (JSON)

DataSource

MVC

dll

➡️ Kamu tidak perlu konfigurasi manual.

Contoh:
Tanpa config → server langsung jalan di port 8080.

✅ c. @ComponentScan

Spring akan mencari komponen seperti:

@Controller

@Service

@Repository

@Component

di package yang sama & subpackage.

➡️ Bean dibuat otomatis.

🎯 Kesimpulan

Saat aplikasi jalan:
✔️ Konfigurasi dimuat
✔️ Auto config aktif
✔️ Semua komponen di-scan & dibuat bean

2️⃣ Kenapa pakai interface NotificationService bukan langsung EmailNotificationService?

Ini konsep Dependency Injection + Loose Coupling.

🎯 Tujuan: fleksibel & mudah diganti
❌ Kalau langsung:
EmailNotificationService service = new EmailNotificationService();


➡️ Kode terikat ke Email saja.

✅ Kalau pakai interface:
NotificationService service;


Bisa diganti:

EmailNotificationService

SMSNotificationService

WhatsAppNotificationService

Tanpa ubah kode utama.

🔥 Keuntungan utama
✔️ Mudah ganti implementasi
✔️ Mudah testing (pakai mock)
✔️ Clean architecture
✔️ Sesuai prinsip SOLID (Dependency Inversion)
3️⃣ Jika punya 100 class Service, perlu wiring manual di main()?

👉 TIDAK PERLU.

Karena Spring Boot pakai Dependency Injection otomatis.

❌ Cara lama (Week 0 style)

Manual:

EmailService email = new EmailService();
OrderService order = new OrderService(email);


Kalau 100 service → ribet & rawan error.

✅ Cara Spring Boot

Cukup beri anotasi:

@Service
public class OrderService { }


Spring otomatis:
✔️ membuat object
✔️ menghubungkan dependency
✔️ mengelola lifecycle

🎯 Kenapa?

Karena:

@ComponentScan + IoC Container


Spring yang mengurus semuanya.

4️⃣ Apa yang terjadi jika @Service ada di package berbeda?

Contoh:

Main class:

com.example.springdilab


Service:

com.other.package

❌ Hasil:

Spring TIDak menemukan service tersebut.

Error yang muncul:

No qualifying bean found

🧠 Kenapa?

Karena @ComponentScan hanya scan:

package main class + subpackage

✅ Cara memperbaiki
✔️ Opsi 1 — Pindahkan package

Letakkan service di:

com.example.springdilab.service


➡️ Paling benar.

✔️ Opsi 2 — Tambahkan scan manual

Di main class:

@SpringBootApplication(scanBasePackages = {
"com.example.springdilab",
"com.other.package"
})