# 💡 Matrix Calculator — Aljabar Linier dan Geometri (Tubes 1)

[![Review Assignment Due Date](https://classroom.github.com/assets/deadline-readme-button-22041afd0340ce965d47ae6ef1cefeee28c7c493a6346c4f15d667ab976d596c.svg)](https://classroom.github.com/a/M53Bs6Dv)

## 🧩 Deskripsi

Proyek ini merupakan **Tugas Besar 1** mata kuliah **IF2123 Aljabar Linier dan Geometri (2025/2026)**.  
Program ini adalah **kalkulator matriks interaktif** berbasis **Java (CLI & GUI)** yang dapat menyelesaikan berbagai permasalahan Aljabar Linier seperti:

- Sistem Persamaan Linier (SPL)
  - Eliminasi Gauss  
  - Eliminasi Gauss–Jordan  
  - Kaidah Cramer  
  - Metode Matriks Balikan  
- Determinan (reduksi baris dan ekspansi kofaktor)  
- Matriks Invers  
- Interpolasi Polinom  
- Regresi Linear Berganda  

---

## ⚙️ Persyaratan Sistem

Pastikan Anda sudah menginstal:

### ☕ **Java Development Kit (JDK)**
- **Versi minimum:** 17  
- **Download:** [Oracle JDK 17](https://www.oracle.com/java/technologies/downloads)

### 🧱 **Apache Maven**
- **Versi minimum:** 3.6.3  
- **Download:** [Maven Official Downloads](https://maven.apache.org/download.cgi)

---

## 📂 Struktur Direktori
```bash
algeo1-tiga-serangkai13/
├── pom.xml
├── README.md
├── src/
│   ├── main/
│   │   ├── java/algeo/
│   │   │   ├── App.java                ← Main program (CLI)
│   │   │   ├── AppFX.java              ← Main program (GUI / JavaFX)
│   │   │   ├── controllers/            ← Controller GUI
│   │   │   │   ├── GaussSolutionController.java
│   │   │   │   ├── MainMenuController.java
│   │   │   │   └── WelcomeScreenController.java
│   │   │   └── modules/                ← Modul logika utama
│   │   │       ├── Matrix.java
│   │   │       ├── Spl.java
│   │   │       ├── Determinan.java
│   │   │       ├── Invers.java
│   │   │       ├── Interpolasi.java
│   │   │       ├── Regresi.java
│   │   │       └── Util.java
│   │   └── resources/algeo/            ← Berkas sumber daya GUI
│   │       ├── assets/                 ← Ikon, logo, media
│   │       ├── css/                    ← File gaya tampilan
│   │       └── fxml/                   ← Layout tampilan (FXML)
│   └── test/                           ← Unit test (JUnit)
├── docs/                               ← Dokumentasi & laporan
└── bin/                                ← Output & file .jar

```

## 🛠️ Cara Menjalankan Program

### 1️⃣ Kompilasi Program
Jalankan perintah berikut di root proyek:
```bash
mvn clean package
```

## Perintah di atas akan menghasilkan direktori target/ berisi:
```bash
matrix-calculator-1.0-SNAPSHOT.jar
```

## Jika hanya ingin melakukan kompilasi tanpa membuat file .jar, gunakan:
```bash
mvn clean compile
```
### 2️⃣ Menjalankan Program
🔹 Mode CLI (Terminal)
```bash
mvn exec:java
```

🔹 Mode GUI (JavaFX)

Pastikan bagian GUI di App.java tidak dikomentari (lihat juga AppFX.java).

Jalankan:
```bash
mvn clean javafx:run
```

Jika berhasil, program akan menampilkan layar pembuka (Welcome Screen) dengan tampilan GUI berbasis JavaFX.

## 📦 Membuat File .jar untuk Distribusi

Setelah menjalankan perintah:
```bash
mvn clean package
```

File .jar akan muncul di:
```bash
target/matrix-calculator-1.0-SNAPSHOT.jar
```

Salin ke folder bin/ untuk keperluan submission:
```bash
bin/matrix-calculator.jar
```

Untuk menjalankan file .jar secara langsung:
```bash
java -jar bin/matrix-calculator.jar
```
## 🧠 Catatan Pengembangan

Semua kode utama berada di dalam folder:
```bash
src/main/java/algeo/
```

Modul-modul logika utama seperti SPL, Determinan, Invers, dll berada di dalam folder:
```bash
src/main/java/algeo/modules/
```

Semua file tampilan (FXML, CSS, ikon) untuk GUI berada di:
```bash
src/main/resources/algeo/
```

Unit test (JUnit) ditempatkan di:
```bash
src/test/
```
## 📘 Dokumentasi

Seluruh laporan dan dokumentasi proyek (termasuk analisis algoritma dan hasil pengujian) tersedia di:
```bash
docs/
```

## 💻 Fitur Utama
| Fitur                             | Deskripsi                                                              |
| --------------------------------- | ---------------------------------------------------------------------- |
| **Sistem Persamaan Linier (SPL)** | Penyelesaian SPL dengan metode Gauss, Gauss-Jordan, Cramer, dan Invers |
| **Determinan Matriks**            | Menggunakan reduksi baris dan ekspansi kofaktor                        |
| **Invers Matriks**                | Menggunakan metode eliminasi dan adjoint                               |
| **Interpolasi Polinom**           | Menentukan polinom interpolasi dari titik-titik dan splina bezier                  |
| **Regresi Linear Berganda**       | Menghitung model regresi untuk data multivariat                        |
| **Antarmuka GUI**                 | Berbasis JavaFX dengan controller modular                              |
| **Antarmuka CLI**                 | Tersedia untuk penggunaan terminal sederhana                           |

## 🧑‍💻 Tim Pengembang
| Nama     | NIM   |
| -------- | ----- | 
| Muhammad Ashkar | 13524007 | 
| Tengku Naufal Saqib | 13524012 |
| Rhenaldy Cahyadi Putra | 13524039 | 
