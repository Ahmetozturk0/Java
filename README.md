# Banka Yönetim Sistemi (Bank Management System)

Basit bir banka uygulaması. Müşteriler, hesaplar ve işlemler yönetilebilir.

## Özellikler

- **Müşteri Yönetimi**: Müşteri ekleme, güncelleme ve silme
- **Hesap Yönetimi**: Banka hesapları açma ve yönetme
- **İşlem Geçmişi**: Müşteri işlemlerinin kaydedilmesi ve görüntülenmesi

## Proje Yapısı

```
src/main/
├── java/com/sau/cr/
│   ├── CRApplication.java          # Ana uygulama
│   ├── controller/
│   │   ├── MainController.java      # Ana ekran kontrolcüsü
│   │   ├── CustomerController.java  # Müşteri yönetimi
│   │   ├── AccountController.java   # Hesap yönetimi
│   │   └── TransactionController.java # İşlem yönetimi
│   ├── dto/
│   │   ├── Customer.java            # Müşteri veri nesnesi
│   │   ├── Account.java             # Hesap veri nesnesi
│   │   └── Transaction.java         # İşlem veri nesnesi
│   └── db/
│       ├── CustomerCrudOperations.java    # Müşteri veritabanı işlemleri
│       ├── AccountCrudOperations.java     # Hesap veritabanı işlemleri
│       └── TransactionCrudOperations.java # İşlem veritabanı işlemleri
└── resources/com/sau/cr/
    ├── bank-view.fxml              # Ana arayüz
    ├── customer-management.fxml    # Müşteri yönetimi arayüzü
    ├── account-management.fxml     # Hesap yönetimi arayüzü
    └── transaction-history.fxml    # İşlem geçmişi arayüzü
```

## Teknolojiler

- **Java 21**
- **JavaFX 21** - Kullanıcı arayüzü
- **PostgreSQL** - Veritabanı
- **Maven** - Proje yönetimi

## Kurulum

### 1. Veritabanı Hazırlama

PostgreSQL'i kurulu olduğundan emin olun. Ardından DATABASE_SCHEMA.md dosyasındaki SQL komutlarını çalıştırın:

```bash
psql -U postgres -d postgres
```

```sql
CREATE DATABASE cr26;
\c cr26

-- DATABASE_SCHEMA.md dosyasındaki tüm CREATE TABLE komutlarını çalıştırın
```

### 2. Projeyi Çalıştırma

```bash
# Projeyi derle ve çalıştır
mvn clean javafx:run
```

## Kullanım

1. **Ana Ekran**: Üç buton ile başlarsınız:
   - Müşteri Yönetimi
   - Hesap Yönetimi
   - İşlem Geçmişi

2. **Müşteri Yönetimi**:
   - Müşteri bilgilerini girin (ID, Ad, Email, Telefon, Adres)
   - Ekle, Güncelle, Sil, Ara operasyonlarını gerçekleştirin

3. **Hesap Yönetimi**:
   - Müşteri için banka hesabı açın
   - Hesap numarası, bakiye ve türünü belirleyin
   - Hesapları yönetin

4. **İşlem Geçmişi**:
   - Hesaba para yatırma, çekme veya transfer işlemleri kaydedin
   - İşlem geçmişini görüntüleyin

## Veritabanı Bağlantı Bilgileri

Varsayılan bağlantı bilgileri (CRUD sınıflarında):
- **Host**: localhost
- **Port**: 5432
- **Database**: cr26
- **User**: postgres
- **Password**: postgres

Farklı bağlantı bilgileri için db/ klasöründeki dosyaları düzenleyin.

## Not

Bu basit bir proje örneğidir. Üretim ortamında:
- Şifreli bağlantı kullanın
- Giriş doğrulaması ekleyin
- Hata yönetimini iyileştirin
- SQL injection koruması ekleyin (Prepared Statements kullanın)
