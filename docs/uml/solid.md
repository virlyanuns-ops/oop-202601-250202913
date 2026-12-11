# Analisis SOLID

### 1. SRP (Single Responsibility Principle)
Setiap class memiliki tugas masing-masing, seperti `Aset` untuk data aset dan `KatalogAset` untuk mengelola aset.

### 2. OCP (Open/Closed Principle)
Aturan denda dapat ditambah tanpa harus mengubah `LayananDenda`, karena menggunakan interface `AturanDenda`.

### 3. LSP (Liskov Substitution Principle)
`Ruang`, `Laptop`, dan `AlatLab` dapat digunakan sebagai turunan dari `Aset`.

### 4. ISP (Interface Segregation Principle)
Interface dibuat sesuai kebutuhan, sehingga class tidak perlu menggunakan fungsi yang tidak diperlukan.

### 5. DIP (Dependency Inversion Principle)
`LayananDenda` menggunakan interface `AturanDenda`, sehingga aturan denda bisa diganti tanpa bergantung pada satu class tertentu.
