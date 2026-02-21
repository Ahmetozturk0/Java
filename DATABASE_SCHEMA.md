# Banka Yönetim Sistemi - Veritabanı Şeması

## Veritabanı Adı: cr26

### Tablo: customer (Müşteriler)
```sql
CREATE TABLE customer (
    id INT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    address VARCHAR(200)
);
```

### Tablo: account (Hesaplar)
```sql
CREATE TABLE account (
    id SERIAL PRIMARY KEY,
    customer_id INT NOT NULL,
    account_number VARCHAR(50) UNIQUE NOT NULL,
    balance DECIMAL(10, 2) DEFAULT 0,
    FOREIGN KEY (customer_id) REFERENCES customer(id)
);
```

### Tablo: transaction (İşlemler)
```sql
CREATE TABLE transaction (
    id SERIAL PRIMARY KEY,
    account_id INT NOT NULL,
    transaction_type VARCHAR(50),
    amount DECIMAL(10, 2) NOT NULL,
    transaction_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    description VARCHAR(200),
    FOREIGN KEY (account_id) REFERENCES account(id)
);
```

## Örnek Veri Ekleme

```sql
-- Müşteri ekle
INSERT INTO customer (id, name, address)
VALUES (1, 'Ahmet Yılmaz', 'İstanbul, Türkiye');

-- Hesap aç
INSERT INTO account (customer_id, account_number, balance)
VALUES (1, 'ACC-001', 1000.00);

-- İşlem ekle
INSERT INTO transaction (account_id, transaction_type, amount, description)
VALUES (1, 'Para Yatırma', 500.00, 'Maaş Ödemesi');
```

## Veritabanı Bağlantı Bilgileri
- **Host**: localhost
- **Port**: 5432
- **Database**: cr26
- **User**: postgres
- **Password**: postgres
