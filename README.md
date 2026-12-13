# Spring Catalog API

Katalog produk dengan REST API Spring Boot dan frontend web. Proyek ini melanjutkan [`catalog-product`](https://github.com/fathmuiz/catalog-product), yang sebelumnya menggunakan Jakarta Servlet.

## Tech stack

![Java 21](https://img.shields.io/badge/Java-21-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white) ![Spring Boot](https://img.shields.io/badge/Spring_Boot-4.2.0-6DB33F?style=for-the-badge&logo=springboot&logoColor=white) ![MariaDB](https://img.shields.io/badge/MariaDB-003545?style=for-the-badge&logo=mariadb&logoColor=white) ![HTML5](https://img.shields.io/badge/HTML5-E34F26?style=for-the-badge&logo=html5&logoColor=white) ![CSS3](https://img.shields.io/badge/CSS3-1572B6?style=for-the-badge&logo=css3&logoColor=white) ![JavaScript](https://img.shields.io/badge/JavaScript-F7DF1E?style=for-the-badge&logo=javascript&logoColor=black)

```mermaid
flowchart TB
    User[Pengguna] --> Frontend[Frontend]
    Frontend --> API[Spring Boot REST API]
    API --> Database[(MariaDB)]
```

## Menjalankan di Fedora/Linux

Persyaratan: JDK 21, MariaDB, OpenSSL, dan Python 3.

1. Jalankan MariaDB dan buat database serta user aplikasi:

   ```bash
   sudo systemctl enable --now mariadb
   sudo mariadb
   ```

   Di prompt MariaDB:

   ```sql
   CREATE DATABASE catalog_db;
   CREATE USER 'catalog_user'@'localhost' IDENTIFIED BY 'GANTI_PASSWORD';
   GRANT ALL PRIVILEGES ON catalog_db.* TO 'catalog_user'@'localhost';
   EXIT;
   ```

2. Dari folder project, atur environment dan jalankan backend. Ganti password dengan nilai yang sama seperti di SQL:

   ```bash
   export DB_USERNAME=catalog_user
   export DB_PASSWORD='GANTI_PASSWORD'
   export JWT_SECRET="$(openssl rand -base64 32)"
   ./mvnw spring-boot:run
   ```

   Backend/API berjalan di `http://localhost:8081`. Biarkan terminal ini tetap berjalan. Jika backend dimulai ulang, gunakan secret JWT yang sama agar token yang lama tetap dapat diverifikasi.

3. Di terminal lain, jalankan frontend:

   ```bash
   python3 -m http.server 5500 --directory frontend
   ```

   Buka `http://localhost:5500/login.html` dan masuk dengan akun demo `admin` / `password123`.

## API

| Method | Endpoint | Akses |
| --- | --- | --- |
| `POST` | `/api/auth/login` | Publik |
| `GET` | `/api/products` | Bearer token |
| `GET` | `/api/products/{id}` | Bearer token |
| `POST` | `/api/products` | Bearer token |
| `PUT` | `/api/products/{id}` | Bearer token |
| `DELETE` | `/api/products/{id}` | Bearer token |

Token berlaku 24 jam. Logout frontend menghapus token dari browser; token yang sudah disalin tetap berlaku sampai kedaluwarsa.

## Praktik Week 12

- [Panduan praktik](./LAB_GUIDE_WEEK12.md)
- [Jawaban JWT](./submission/week12/jwt.md)
- [Daftar bukti screenshot](./submission/week12/README.md)
