# Jawaban Week 4 Lab

## Latihan 1

### Eksperimen 1: @Controller vs @RestController
- /test/view → Muncul tampilan halaman HTML dengan tulisan besar "Ini dari @Controller".
- /test/text → Muncul teks polos (plain text) di browser: "Ini dari @Controller + @ResponseBody → text langsung".
- Kesimpulan: @Controller tanpa @ResponseBody akan return nama template/view. Dengan @ResponseBody, ia akan return data langsung (seperti string atau JSON).

### Eksperimen 2: Template Tidak Ada
- Apakah berhasil?: Tidak.
- HTTP Status: 500 (Interval Server Error).
- Error: Error resolving template [product/halaman-tidak-ada], template might not exist

### Eksperimen 3: @RequestParam vs @PathVariable
| URL | Hasil |
|---|---|
| /greet | Selamat Pagi, Mahasiswa! |
| /greet?name=Budi | Selamat Pagi, Budi! |
| /greet?name=Budi&waktu=Siang | Selamat Siang, Budi! |
| /greet/Ani | Halo, Ani! |
| /greet/Ani/detail | Halo, Ani! |
| /greet/Ani/detail?lang=EN | Hello, Ani! |

**Pertanyaan:**
- URL mana yang pakai `@RequestParam`? **/greet, /greet?name=..., /greet/Ani/detail?lang=EN**
- URL mana yang pakai `@PathVariable`? **/greet/Ani, /greet/Ani/detail**
- URL mana yang pakai keduanya? **/greet/{name}/detail?lang=EN**

### Pertanyaan Refleksi
1. Apa perbedaan antara @Controller dan @RestController? Dalam kasus apa kamu pakai masing-masing?
   **Perbedaan @Controller vs @RestController:**
- @Controller: Return-nya adalah View (HTML). Cocok untuk web dengan Server-Side Rendering.
- @RestController: Return-nya adalah Data (JSON/XML). Cocok untuk REST API.
2. Perhatikan bahwa template product/list.html dipakai oleh 3 endpoint berbeda (list all, filter by category, search). Apa keuntungannya membuat template yang reusable seperti ini?<br> **Keuntungan Template Reusable:** Memudahkan maintenance. Jika ada perubahan desain tabel, kita hanya perlu mengubah satu file list.html, namun perubahannya akan otomatis diterapkan pada halaman daftar semua produk, filter kategori, maupun hasil pencarian.
3. Kenapa Controller inject ProductService (bukan langsung akses data di ArrayList)? Apa yang terjadi kalau Controller langsung manage data?<br> **Kenapa Inject ProductService?** Agar terjadi Separation of Concerns (Pemisahan Tugas). Controller fokus mengatur request/view, sementara Service fokus pada logika data. Jika Controller mengelola data langsung, kode akan sulit dikelola saat aplikasi membesar.
4. Apa perbedaan model.addAttribute("products", products) dengan return products langsung seperti di @RestController?<br> **model.addAttribute vs return langsung:** model.addAttribute menitipkan data ke objek Model (baki) untuk diproses Thymeleaf ke HTML, sedangkan return langsung (di @RestController) mengirim data mentah tersebut sebagai response body.
5. Jika kamu buka http://localhost:8080/products/abc (ID bukan angka), apa yang terjadi? Kenapa?<br> **Buka /products/abc:** Akan terjadi error 400 (Bad Request) atau MethodArgumentTypeMismatchException karena sistem mencoba memasukkan string "abc" ke dalam parameter Long id yang seharusnya angka.
6. Apa keuntungan pakai @RequestMapping("/products") di level class dibanding menulis full path di setiap @GetMapping?<br> **Keuntungan @RequestMapping di level class:** Menghindari pengulangan penulisan path yang sama (Don't Repeat Yourself). Semua endpoint di dalam class tersebut otomatis memiliki awalan /products.
7. Dalam lab ini, kata "Model" muncul dalam beberapa konteks berbeda. Sebutkan minimal 2 arti yang berbeda dan jelaskan perbedaannya.<br>
**Dua arti "Model":**
- Spring Model (Parameter): Objek penampung data (key-value) untuk dikirim ke View.
- Data Model (POJO): Class Java (seperti Product.java) yang merepresentasikan struktur data aplikasi.

## Latihan 2

### Eksperimen 1: Fragment Tidak Ada
- Apakah error? **Ya**
- Error message: This application has no explicit mapping for /error, so you are seeing this as a fallback.  
- Kesimpulan: Jika nama fragment salah, Thymeleaf akan melemparkan pengecualian (exception) saat aplikasi mencoba merender halaman, yang mengakibatkan munculnya halaman error 500 (Internal Server Error) di browser.
### Eksperimen 2: Static Resource
1. Jalankan dan buka halaman. Apakah CSS masih ter-load?
- CSS masih bekerja? **Ya**
2. Sekarang coba path yang salah
- Apakah halaman error? **Tidak**
- Apakah CSS diterapkan? **Tidak**
- Kesimpulan: th:href="@{}" lebih baik karena Thymeleaf akan secara otomatis menangani context path aplikasi, memastikan link tetap bekerja meskipun aplikasi di-deploy di sub-folder. Jika file CSS tidak ada, halaman HTML tetap akan dimuat secara normal namun tanpa gaya visual (tampilan polos).
### Pertanyaan Refleksi
1. Apa keuntungan menggunakan Thymeleaf Fragment untuk navbar dan footer?<br> **Keuntungan Fragment:** Mencegah duplikasi kode (DRY - Don't Repeat Yourself) sehingga perubahan navbar/footer cukup dilakukan di satu tempat saja.
2. Apa bedanya file di static/ dan templates/? Kenapa CSS ada di static/ bukan templates/?<br> **Static vs Templates:** File di static/ bersifat statis dan dikirim langsung ke browser (CSS, JS, Gambar), sedangkan file di templates/ adalah file dinamis yang perlu diproses oleh Thymeleaf di server terlebih dahulu.
3. Apa yang dimaksud dengan `th:replace` dan bagaimana bedanya dengan `th:insert`?
    - Hint: coba ganti `th:replace` jadi `th:insert` dan inspect element di browser <br>
**th:replace vs th:insert:** th:replace akan mengganti tag penampung sepenuhnya dengan isi fragment, sedangkan th:insert menyisipkan fragment ke dalam tag penampung tersebut.
4. Kenapa kita pakai @{} untuk URL di Thymeleaf, bukan langsung tulis path?<br> **Alasan pakai @{}:** Agar URL bersifat context-aware, sehingga link aplikasi tetap valid meskipun aplikasi di-deploy di context path atau domain yang berbeda.
5. Perhatikan bahwa ProductController inject ProductService melalui Constructor Injection (konsep dari Week 3). Apa jadinya kalau Controller tidak pakai DI dan langsung new ProductService() di dalam Controller?<br> **Tanpa DI (langsung new):** Jika menggunakan new ProductService(), Controller menjadi tightly coupled (sangat bergantung) pada implementasi Service, sulit dilakukan testing (mocking), dan tidak memanfaatkan siklus hidup Bean yang dikelola Spring.