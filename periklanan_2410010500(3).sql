-- phpMyAdmin SQL Dump
-- version 5.2.0
-- https://www.phpmyadmin.net/
--
-- Host: localhost:3306
-- Generation Time: Dec 05, 2026 at 11:20 AM
-- Server version: 5.7.39
-- PHP Version: 8.1.10

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

--
-- Database: `periklanan_2410010500`
--

-- --------------------------------------------------------

--
-- Table structure for table `data_barang`
--

CREATE TABLE `data_barang` (
  `id_barang` varchar(50) NOT NULL,
  `nama_barang` varchar(50) DEFAULT NULL,
  `deskripsi_barang` varchar(50) DEFAULT NULL,
  `stok` int(11) DEFAULT NULL,
  `id_1` int(11) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=latin1;

--
-- Dumping data for table `data_barang`
--

INSERT INTO `data_barang` (`id_barang`, `nama_barang`, `deskripsi_barang`, `stok`, `id_1`) VALUES
('BRG001', 'Spanduk', 'Spanduk promosi produk', 10, NULL),
('BRG002', 'Banner', 'Banner cawapres', 5, NULL),
('BRG003', 'whshsusuu', 'harumm', 3, NULL),
('BRG004', 'jjjdhcie ndj', 'jeedccjj', 0, NULL),
('BRG005', 'RERKVV', 'krvvfb', 0, NULL),
('BRG006', 'Brosur', 'Brosur promosi perusahaan', 20, 3),
('BRG007', 'Poster', 'Poster promosi produk', 15, 4),
('BRG008', 'Kartu Nama', 'Cetak kartu nama bisnis', 50, 5),
('BRG009', 'Neon Box', 'Media iklan neon box', 8, 6),
('BRG010', 'Billboard', 'Papan iklan luar ruangan', 5, 7);

-- --------------------------------------------------------

--
-- Table structure for table `data_keluhan`
--

CREATE TABLE `data_keluhan` (
  `customer` int(11) DEFAULT NULL,
  `operator` varchar(50) DEFAULT NULL,
  `pokok_pembahasan` varchar(50) DEFAULT NULL,
  `keluhan` varchar(50) DEFAULT NULL,
  `nomor_pesanan` decimal(50,0) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=latin1;

--
-- Dumping data for table `data_keluhan`
--

INSERT INTO `data_keluhan` (`customer`, `operator`, `pokok_pembahasan`, `keluhan`, `nomor_pesanan`) VALUES
(1, 'Budi', 'Terlambat', 'lelett', '12345'),
(3, 'Andi', 'Keterlambatan', 'Pesanan belum selesai', '12346'),
(4, 'Salsa', 'Kualitas Barang', 'Hasil cetakan kurang jelas', '12347'),
(5, 'Rani', 'Pembayaran', 'Konfirmasi pembayaran belum masuk', '12348'),
(6, 'Dina', 'Pengiriman', 'Barang belum diterima', '12349'),
(7, 'Budi', 'Pesanan', 'Ingin mengubah jumlah pesanan', '12350');

-- --------------------------------------------------------

--
-- Table structure for table `data_pembayaran`
--

CREATE TABLE `data_pembayaran` (
  `tanggal_bayar` date DEFAULT NULL,
  `total` decimal(10,0) DEFAULT NULL,
  `metode_pembayaran` varchar(50) DEFAULT NULL,
  `nomor_pesanan` decimal(50,0) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=latin1;

--
-- Dumping data for table `data_pembayaran`
--

INSERT INTO `data_pembayaran` (`tanggal_bayar`, `total`, `metode_pembayaran`, `nomor_pesanan`) VALUES
('2026-08-09', '2000', 'qriss', '12345'),
('2026-12-01', '150000', 'Transfer Bank', '12346'),
('2026-12-02', '250000', 'QRIS', '12347'),
('2026-12-03', '100000', 'Tunai', '12348'),
('2026-12-04', '500000', 'Transfer Bank', '12349'),
('2026-12-05', '750000', 'QRIS', '12350');

-- --------------------------------------------------------

--
-- Table structure for table `data_pengguna`
--

CREATE TABLE `data_pengguna` (
  `id_1` int(11) NOT NULL,
  `password` varchar(50) DEFAULT NULL,
  `email` varchar(50) DEFAULT NULL,
  `nomor_telepon` varchar(50) DEFAULT NULL,
  `alamat_lengkap` varchar(50) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=latin1;

--
-- Dumping data for table `data_pengguna`
--

INSERT INTO `data_pengguna` (`id_1`, `password`, `email`, `nomor_telepon`, `alamat_lengkap`) VALUES
(1, 'araaraara', 'araanara@gmail.com', '083150875967', 'jl m'),
(2, 'araaraaraa', 'sittinurhadisa@gmail.com', '081256699', 'jl muara pagatan'),
(3, 'password123', 'andi@gmail.com', '081234567890', 'Jl. Ahmad Yani'),
(4, 'password456', 'salsa@gmail.com', '082345678901', 'Jl. Gatot Subroto'),
(5, 'password789', 'rani@gmail.com', '085678901234', 'Jl. Pramuka'),
(6, 'password321', 'dina@gmail.com', '081298765432', 'Jl. Veteran'),
(7, 'password654', 'budi@gmail.com', '082112345678', 'Jl. Kayu Tangi');

-- --------------------------------------------------------

--
-- Table structure for table `data_pesanan`
--

CREATE TABLE `data_pesanan` (
  `tanggal_pesanan` date DEFAULT NULL,
  `nomor_pesanan` decimal(50,0) NOT NULL,
  `total_pembayaran` varchar(50) DEFAULT NULL,
  `pajak` varchar(50) DEFAULT NULL,
  `id_barang` varchar(50) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=latin1;

--
-- Dumping data for table `data_pesanan`
--

INSERT INTO `data_pesanan` (`tanggal_pesanan`, `nomor_pesanan`, `total_pembayaran`, `pajak`, `id_barang`) VALUES
('2026-05-06', '1', '350000', '5000', 'BRG002'),
('2026-08-09', '12', '200000', '2000', 'BRG001'),
('2026-03-07', '12345', '20000', '2000', 'BRG001'),
('2026-12-01', '12346', '150000', '5000', 'BRG006'),
('2026-12-02', '12347', '250000', '10000', 'BRG007'),
('2026-12-03', '12348', '100000', '5000', 'BRG008'),
('2026-12-04', '12349', '500000', '20000', 'BRG009'),
('2026-12-05', '12350', '750000', '25000', 'BRG010');

--
-- Indexes for dumped tables
--

--
-- Indexes for table `data_barang`
--
ALTER TABLE `data_barang`
  ADD PRIMARY KEY (`id_barang`),
  ADD KEY `fk_barang_pengguna` (`id_1`);

--
-- Indexes for table `data_keluhan`
--
ALTER TABLE `data_keluhan`
  ADD KEY `fk_keluhan_pembayaran` (`nomor_pesanan`);

--
-- Indexes for table `data_pembayaran`
--
ALTER TABLE `data_pembayaran`
  ADD KEY `fk_pembayaran_pesanan` (`nomor_pesanan`);

--
-- Indexes for table `data_pengguna`
--
ALTER TABLE `data_pengguna`
  ADD PRIMARY KEY (`id_1`);

--
-- Indexes for table `data_pesanan`
--
ALTER TABLE `data_pesanan`
  ADD PRIMARY KEY (`nomor_pesanan`),
  ADD KEY `fk_pesanan_barang` (`id_barang`);

--
-- Constraints for dumped tables
--

--
-- Constraints for table `data_barang`
--
ALTER TABLE `data_barang`
  ADD CONSTRAINT `fk_barang_pengguna` FOREIGN KEY (`id_1`) REFERENCES `data_pengguna` (`id_1`);

--
-- Constraints for table `data_keluhan`
--
ALTER TABLE `data_keluhan`
  ADD CONSTRAINT `fk_keluhan_pembayaran` FOREIGN KEY (`nomor_pesanan`) REFERENCES `data_pembayaran` (`nomor_pesanan`);

--
-- Constraints for table `data_pembayaran`
--
ALTER TABLE `data_pembayaran`
  ADD CONSTRAINT `fk_pembayaran_pesanan` FOREIGN KEY (`nomor_pesanan`) REFERENCES `data_pesanan` (`nomor_pesanan`);

--
-- Constraints for table `data_pesanan`
--
ALTER TABLE `data_pesanan`
  ADD CONSTRAINT `fk_pesanan_barang` FOREIGN KEY (`id_barang`) REFERENCES `data_barang` (`id_barang`);
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
