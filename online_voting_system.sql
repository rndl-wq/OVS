-- phpMyAdmin SQL Dump
-- version 5.2.1
-- https://www.phpmyadmin.net/
--
-- Host: 127.0.0.1
-- Generation Time: Nov 30, 2026 at 05:50 AM
-- Server version: 10.5.26-MariaDB
-- PHP Version: 8.2.12

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

--
-- Database: `online_voting_system`
--

-- --------------------------------------------------------

--
-- Table structure for table `admin`
--

CREATE TABLE `admin` (
  `id` int(11) NOT NULL,
  `Username` varchar(251) NOT NULL,
  `Password` varchar(251) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `admin`
--

INSERT INTO `admin` (`id`, `Username`, `Password`) VALUES
(1, 'admin', 'kldadmin');

-- --------------------------------------------------------

--
-- Table structure for table `fcandidatedetails`
--

CREATE TABLE `fcandidatedetails` (
  `id` int(11) NOT NULL,
  `Fullname` varchar(251) NOT NULL,
  `Birthdate` date NOT NULL,
  `Age` varchar(251) NOT NULL,
  `Gender` varchar(251) NOT NULL,
  `Position` varchar(251) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `fcandidatedetails`
--

INSERT INTO `fcandidatedetails` (`id`, `Fullname`, `Birthdate`, `Age`, `Gender`, `Position`) VALUES
(1, 'Manny Pacquiao', '1978-12-17', '45', 'Male', 'President'),
(2, 'Isko Moreno', '1974-10-24', '49', 'Male', 'President'),
(3, 'Joseph Estrada', '1937-04-19', '87', 'Male', 'President'),
(4, 'Edu Manzano', '1955-09-14', '68', 'Male', 'Vice President'),
(5, 'Robin Padilla', '1969-11-23', '54', 'Male', 'Vice President'),
(6, 'Tito Sotto', '1948-08-24', '75', 'Male', 'Vice President'),
(7, 'Vilma Santos', '1953-11-03', '70', 'Female', 'Secretary'),
(8, 'Angelika Dela Cruz', '1981-10-29', '42', 'Female', 'Secretary'),
(9, 'Angelu De Leon', '1979-08-22', '44', 'Female', 'Secretary'),
(10, 'Joey Marquez', '1957-10-07', '66', 'Male', 'Treasurer'),
(11, 'Richard Gomez', '1966-04-07', '58', 'Male', 'Treasurer'),
(12, 'Alfred Vargas', '1981-10-24', '42', 'Male', 'Treasurer'),
(13, 'Anjo Yllana', '1968-04-24', '56', 'Male', 'Auditor'),
(14, 'Alma Moreno', '1959-05-25', '64', 'Female', 'Auditor'),
(15, 'Richard Yap', '1967-05-18', '56', 'Male', 'Auditor'),
(16, 'Aiko Melendez', '1975-12-16', '48', 'Female', 'Public Relational Officer'),
(17, 'Raffy Tulfo', '1960-03-12', '64', 'Male', 'Public Relational Officer'),
(18, 'Nora Aunor', '1953-05-21', '70', 'Female', 'Public Relational Officer'),
(19, 'Alden Richards', '1992-01-02', '32', 'Male', 'Business Manager'),
(20, 'Coco Martin', '1981-11-01', '42', 'Male', 'Business Manager'),
(21, 'Ruru Madrid', '1997-12-04', '26', 'Male', 'Business Manager'),
(28, 'hatdog123', '2009-12-04', '28', 'M', 'president');

-- --------------------------------------------------------

--
-- Table structure for table `registrationdetails`
--

CREATE TABLE `registrationdetails` (
  `id` int(11) NOT NULL,
  `FullName` varchar(251) NOT NULL,
  `StudentIDNumber` varchar(251) NOT NULL,
  `Password` varchar(251) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `registrationdetails`
--

INSERT INTO `registrationdetails` (`id`, `FullName`, `StudentIDNumber`, `Password`) VALUES
(1, 'Deligero Renbrant G.', '675398462', 'deligero19'),
(2, 'Russel Robert', '123456789', 'russel123'),
(3, 'Renbrant Deligero', '2023-2-001246', 'create123'),
(4, 'Redona Rhainy Jhade', '2023-2-00169', 'password'),
(8, 'Kaisser Hemor', '2023-2-00345', 'hemor'),
(9, 'james dela cruz', '2023-2-001242', 'password'),
(10, 'Lebron SUMMER jAMES', '3456789123', 'PASS123'),
(11, 'Lodel Millo', '7645689753', 'millo123'),
(12, 'Con Serrano', '346792345', 'serrano123');

-- --------------------------------------------------------

--
-- Table structure for table `voted_students`
--

CREATE TABLE `voted_students` (
  `id` int(11) NOT NULL,
  `StudentIDNumber` varchar(251) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `voted_students`
--

INSERT INTO `voted_students` (`id`, `StudentIDNumber`) VALUES
(1, '123456789'),
(2, '2023-2-0016'),
(3, '2023-2-0016'),
(5, '2023-2-00345');

-- --------------------------------------------------------

--
-- Table structure for table `votingform`
--

CREATE TABLE `votingform` (
  `id` int(11) NOT NULL,
  `President` varchar(251) NOT NULL,
  `Vice_President` varchar(251) NOT NULL,
  `Secretary` varchar(251) NOT NULL,
  `Treasurer` varchar(251) NOT NULL,
  `Auditor` varchar(251) NOT NULL,
  `Public_Relation_Officer` varchar(251) NOT NULL,
  `Business_Manager` varchar(251) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `votingform`
--

INSERT INTO `votingform` (`id`, `President`, `Vice_President`, `Secretary`, `Treasurer`, `Auditor`, `Public_Relation_Officer`, `Business_Manager`) VALUES
(1, 'JOSEPH ESTRADA', 'TITO SOTTO', 'ANGELU DE LEON', 'ALFRED VARGAS', 'RICHARD YAP', 'NORA AUNOR', 'RURU MADRID'),
(2, 'JOSEPH ESTRADA', 'TITO SOTTO', 'ANGELU DE LEON', 'ALFRED VARGAS', 'RICHARD YAP', 'NORA AUNOR', 'RURU MADRID'),
(3, 'JOSEPH ESTRADA', 'TITO SOTTO', 'ANGELU DE LEON', 'ALFRED VARGAS', 'RICHARD YAP', 'NORA AUNOR', 'RURU MADRID'),
(4, 'JOSEPH ESTRADA', 'TITO SOTTO', 'ANGELU DE LEON', 'ALFRED VARGAS', 'RICHARD YAP', 'NORA AUNOR', 'RURU MADRID'),
(5, 'JOSEPH ESTRADA', 'TITO SOTTO', 'ANGELU DE LEON', 'ALFRED VARGAS', 'RICHARD YAP', 'NORA AUNOR', 'RURU MADRID'),
(6, 'JOSEPH ESTRADA', 'TITO SOTTO', 'ANGELU DE LEON', 'ALFRED VARGAS', 'RICHARD YAP', 'NORA AUNOR', 'RURU MADRID'),
(7, 'JOSEPH ESTRADA', 'TITO SOTTO', 'ANGELU DE LEON', 'ALFRED VARGAS', 'RICHARD YAP', 'NORA AUNOR', 'RURU MADRID'),
(8, 'MANNY PACQUIAO', 'ROBIN PADILLA', 'VILMA SANTOS', 'RICHARD GOMEZ', 'ALMA MORENO', 'RAFFY TULFO', 'ALDEN RICHARDS'),
(9, 'MANNY PACQUIAO', 'EDU MANZANO', 'VILMA SANTOS', 'JOEY MARQUEZ', 'ANJO YLLANA', 'AIKO MELENDEZ', 'COCO MARTIN'),
(10, 'JOSEPH ESTRADA', 'TITO SOTTO', 'ANGELIKA DELA CRUZ', 'JOEY MARQUEZ', 'ANJO YLLANA', 'RAFFY TULFO', 'RURU MADRID'),
(11, 'ISKO MORENO', 'ROBIN PADILLA', 'ANGELU DE LEON', 'RICHARD GOMEZ', 'RICHARD YAP', 'NORA AUNOR', 'COCO MARTIN'),
(12, 'MANNY PACQUIAO', 'ROBIN PADILLA', 'ANGELIKA DELA CRUZ', 'JOEY MARQUEZ', 'RICHARD YAP', 'RAFFY TULFO', 'ALDEN RICHARDS'),
(13, 'MANNY PACQUIAO', 'EDU MANZANO', 'VILMA SANTOS', 'JOEY MARQUEZ', 'ANJO YLLANA', 'RAFFY TULFO', 'COCO MARTIN'),
(14, 'MANNY PACQUIAO', 'EDU MANZANO', 'VILMA SANTOS', 'JOEY MARQUEZ', 'ANJO YLLANA', 'AIKO MELENDEZ', 'ALDEN RICHARDS'),
(15, 'ISKO MORENO', 'TITO SOTTO', 'ANGELIKA DELA CRUZ', 'RICHARD GOMEZ', 'ALMA MORENO', 'NORA AUNOR', 'COCO MARTIN'),
(18, 'JOSEPH ESTRADA', 'TITO SOTTO', 'ANGELU DE LEON', 'JOEY MARQUEZ', 'ALMA MORENO', 'RAFFY TULFO', 'RURU MADRID'),
(19, 'MANNY PACQUIAO', 'TITO SOTTO', 'ANGELIKA DELA CRUZ', 'ALFRED VARGAS', 'ALMA MORENO', 'RAFFY TULFO', 'RURU MADRID'),
(20, 'MANNY PACQUIAO', 'EDU MANZANO', 'ANGELIKA DELA CRUZ', 'JOEY MARQUEZ', 'ALMA MORENO', 'NORA AUNOR', 'ALDEN RICHARDS'),
(21, 'ISKO MORENO', 'TITO SOTTO', 'ANGELU DE LEON', 'ALFRED VARGAS', 'RICHARD YAP', 'NORA AUNOR', 'RURU MADRID'),
(22, 'ISKO MORENO', 'ROBIN PADILLA', 'ANGELU DE LEON', 'RICHARD GOMEZ', 'RICHARD YAP', 'RAFFY TULFO', 'RURU MADRID'),
(23, 'MANNY PACQUIAO', 'ROBIN PADILLA', 'ANGELU DE LEON', 'RICHARD GOMEZ', 'ANJO YLLANA', 'RAFFY TULFO', 'ALDEN RICHARDS'),
(24, 'MANNY PACQUIAO', 'EDU MANZANO', 'ANGELIKA DELA CRUZ', 'JOEY MARQUEZ', 'ALMA MORENO', 'AIKO MELENDEZ', 'ALDEN RICHARDS'),
(25, 'JOSEPH ESTRADA', 'EDU MANZANO', 'ANGELIKA DELA CRUZ', 'ALFRED VARGAS', 'ALMA MORENO', 'AIKO MELENDEZ', 'COCO MARTIN'),
(26, 'MANNY PACQUIAO', 'ROBIN PADILLA', 'ANGELIKA DELA CRUZ', 'RICHARD GOMEZ', 'RICHARD YAP', 'NORA AUNOR', 'COCO MARTIN'),
(27, 'JOSEPH ESTRADA', 'TITO SOTTO', 'VILMA SANTOS', 'JOEY MARQUEZ', 'ANJO YLLANA', 'NORA AUNOR', 'ALDEN RICHARDS'),
(28, 'ISKO MORENO', 'ROBIN PADILLA', 'ANGELU DE LEON', 'ALFRED VARGAS', 'ALMA MORENO', 'NORA AUNOR', 'RURU MADRID'),
(29, 'JOSEPH ESTRADA', 'ROBIN PADILLA', 'ANGELIKA DELA CRUZ', 'ALFRED VARGAS', 'RICHARD YAP', 'NORA AUNOR', 'COCO MARTIN'),
(30, 'MANNY PACQUIAO', 'TITO SOTTO', 'VILMA SANTOS', 'ALFRED VARGAS', 'RICHARD YAP', 'RAFFY TULFO', 'COCO MARTIN'),
(31, 'JOSEPH ESTRADA', 'EDU MANZANO', 'ANGELIKA DELA CRUZ', 'RICHARD GOMEZ', 'RICHARD YAP', 'RAFFY TULFO', 'COCO MARTIN');

--
-- Indexes for dumped tables
--

--
-- Indexes for table `admin`
--
ALTER TABLE `admin`
  ADD PRIMARY KEY (`id`);

--
-- Indexes for table `fcandidatedetails`
--
ALTER TABLE `fcandidatedetails`
  ADD PRIMARY KEY (`id`);

--
-- Indexes for table `registrationdetails`
--
ALTER TABLE `registrationdetails`
  ADD PRIMARY KEY (`id`,`StudentIDNumber`);

--
-- Indexes for table `voted_students`
--
ALTER TABLE `voted_students`
  ADD PRIMARY KEY (`id`);

--
-- Indexes for table `votingform`
--
ALTER TABLE `votingform`
  ADD PRIMARY KEY (`id`);

--
-- AUTO_INCREMENT for dumped tables
--

--
-- AUTO_INCREMENT for table `admin`
--
ALTER TABLE `admin`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=2;

--
-- AUTO_INCREMENT for table `fcandidatedetails`
--
ALTER TABLE `fcandidatedetails`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=29;

--
-- AUTO_INCREMENT for table `registrationdetails`
--
ALTER TABLE `registrationdetails`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=13;

--
-- AUTO_INCREMENT for table `voted_students`
--
ALTER TABLE `voted_students`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=7;

--
-- AUTO_INCREMENT for table `votingform`
--
ALTER TABLE `votingform`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=32;
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
