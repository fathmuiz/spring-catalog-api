# Jawaban Praktik JWT Week 12

### Question 1: Mengapa JWT lebih baik daripada session-based authentication?

JWT bersifat stateless: server tidak perlu menyimpan session untuk setiap pengguna. Ini memudahkan skalabilitas API. Namun, token yang dicuri tetap dapat dipakai sampai kedaluwarsa.

### Question 2: Mengapa secret key harus disimpan di environment variable, bukan di application.properties?

`application.properties` biasanya ikut masuk ke repository. Secret di dalamnya dapat terbaca orang lain. Environment variable memisahkan secret dari kode dan memudahkan penggunaan secret berbeda di setiap lingkungan. Secret tetap harus dijaga agar tidak masuk log atau dibagikan.

### Question 3: Mengapa JwtAuthenticationFilter harus berjalan sebelum UsernamePasswordAuthenticationFilter?

Filter JWT perlu membaca token dan mengisi `SecurityContext` sebelum Spring Security memutuskan apakah request diizinkan. Karena itu filter JWT ditempatkan sebelum `UsernamePasswordAuthenticationFilter`.

### Question 4: Mengapa endpoint `/api/auth/**` harus public, sedangkan `/api/products/**` harus authenticated?

Pengguna belum memiliki token saat akan login, jadi `/api/auth/**` harus dapat diakses tanpa autentikasi. Data dan operasi produk dilindungi agar hanya request dengan token yang valid yang dapat mengaksesnya.

### Question 5: Mengapa token yang sudah dikirim dari browser masih valid setelah logout di frontend?

Logout pada frontend hanya menghapus token dari `localStorage`. Server tidak menyimpan session atau daftar pencabutan token, sehingga salinan token tetap valid sampai masa berlakunya habis.
