CREATE DATABASE IF NOT EXISTS bloomdirect;
USE bloomdirect;

CREATE TABLE farmers (
  farmer_id BIGINT NOT NULL AUTO_INCREMENT,
  name VARCHAR(100) NOT NULL,
  email VARCHAR(150) NOT NULL,
  password VARCHAR(255) NOT NULL,
  phone VARCHAR(20),
  created_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
  PRIMARY KEY (farmer_id),
  CONSTRAINT uq_farmers_email UNIQUE (email)
) ENGINE=InnoDB;

CREATE TABLE flowers (
  flower_id BIGINT NOT NULL AUTO_INCREMENT,
  farmer_id BIGINT NOT NULL,
  name VARCHAR(120) NOT NULL,
  category VARCHAR(60) NOT NULL,
  description VARCHAR(1000),
  price DECIMAL(10,2) NOT NULL,
  stock INT NOT NULL DEFAULT 0,
  image_url VARCHAR(500),
  image2_url VARCHAR(500),
  image3_url VARCHAR(500),
  image4_url VARCHAR(500),
  status VARCHAR(20) NOT NULL DEFAULT 'AVAILABLE',
  created_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
  PRIMARY KEY (flower_id),
  CONSTRAINT fk_flowers_farmer FOREIGN KEY (farmer_id) REFERENCES farmers(farmer_id),
  CONSTRAINT chk_flowers_price CHECK (price >= 0),
  CONSTRAINT chk_flowers_stock CHECK (stock >= 0)
) ENGINE=InnoDB;

CREATE TABLE customer_orders (
  order_id BIGINT NOT NULL AUTO_INCREMENT,
  customer_name VARCHAR(100) NOT NULL,
  phone VARCHAR(20) NOT NULL,
  email VARCHAR(180) NOT NULL,
  delivery_address VARCHAR(500) NOT NULL,
  total_amount DECIMAL(10,2) NOT NULL,
  status VARCHAR(30) NOT NULL DEFAULT 'PLACED',
  order_date DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
  PRIMARY KEY (order_id),
  CONSTRAINT chk_orders_total CHECK (total_amount >= 0)
) ENGINE=InnoDB;

CREATE TABLE order_items (
  order_item_id BIGINT NOT NULL AUTO_INCREMENT,
  order_id BIGINT NOT NULL,
  flower_id BIGINT NOT NULL,
  quantity INT NOT NULL,
  unit_price DECIMAL(10,2) NOT NULL,
  PRIMARY KEY (order_item_id),
  CONSTRAINT fk_orderitems_order FOREIGN KEY (order_id) REFERENCES customer_orders(order_id),
  CONSTRAINT fk_orderitems_flower FOREIGN KEY (flower_id) REFERENCES flowers(flower_id),
  CONSTRAINT chk_orderitems_quantity CHECK (quantity > 0),
  CONSTRAINT chk_orderitems_price CHECK (unit_price >= 0)
) ENGINE=InnoDB;

-- Demo farmer. Change this password before real deployment.
INSERT INTO farmers (name,email,password,phone)
VALUES ('Demo Farmer','farmer@bloomdirect.com','farmer123','9876543210');

INSERT INTO flowers (farmer_id,name,category,description,price,stock,image_url,status)
VALUES
(1,'Jasmine','Seasonal','Freshly harvested jasmine flowers.',120.00,100,NULL,'AVAILABLE'),
(1,'Rose','Roses','Fresh red roses.',30.00,50,NULL,'AVAILABLE'),
(1,'Marigold','Seasonal','Fresh marigold flowers.',80.00,20,NULL,'AVAILABLE');
