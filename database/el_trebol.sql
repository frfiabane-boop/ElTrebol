-- phpMyAdmin SQL Dump
-- version 5.2.3
-- https://www.phpmyadmin.net/
--
-- Servidor: 127.0.0.1
-- Tiempo de generación: 10-12-2026 a las 01:22:58
-- Versión del servidor: 10.11.19-MariaDB
-- Versión de PHP: 8.5.13

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

--
-- Base de datos: `el_trebol`
--
CREATE DATABASE IF NOT EXISTS `el_trebol` DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE `el_trebol`;

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `bebida`
--

CREATE TABLE `bebida` (
                          `codigo` char(6) NOT NULL,
                          `contenido_neto` int(11) NOT NULL,
                          `sabor` varchar(20) NOT NULL
) ;

--
-- Volcado de datos para la tabla `bebida`
--

INSERT INTO `bebida` (`codigo`, `contenido_neto`, `sabor`) VALUES
    ('BEB204', 1500, 'Cola');

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `cliente`
--

CREATE TABLE `cliente` (
                           `rut` varchar(10) NOT NULL,
                           `nombre_completo` varchar(100) NOT NULL,
                           `telefono` char(9) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

--
-- Volcado de datos para la tabla `cliente`
--

INSERT INTO `cliente` (`rut`, `nombre_completo`, `telefono`) VALUES
    ('12345678-5', 'Cliente de prueba', '912345678');

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `producto`
--

CREATE TABLE `producto` (
                            `codigo` char(6) NOT NULL,
                            `nombre` varchar(100) NOT NULL,
                            `costo_base` int(11) NOT NULL,
                            `cantidad` int(11) NOT NULL,
                            `estado` varchar(20) NOT NULL,
                            `tipo_producto` varchar(10) NOT NULL,
                            `rut_cliente` varchar(10) NOT NULL
) ;

--
-- Volcado de datos para la tabla `producto`
--

INSERT INTO `producto` (`codigo`, `nombre`, `costo_base`, `cantidad`, `estado`, `tipo_producto`, `rut_cliente`) VALUES
                                                                                                                    ('ASE105', 'Desinfectante', 1000, 6, 'En caja', 'ASEO', '12345678-5'),
                                                                                                                    ('BEB204', 'Bebida Cola', 1000, 2, 'En caja', 'BEBIDA', '12345678-5');

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `producto_aseo`
--

CREATE TABLE `producto_aseo` (
                                 `codigo` char(6) NOT NULL,
                                 `tipo` varchar(30) NOT NULL,
                                 `formato` varchar(20) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

--
-- Volcado de datos para la tabla `producto_aseo`
--

INSERT INTO `producto_aseo` (`codigo`, `tipo`, `formato`) VALUES
    ('ASE105', 'Desinfectante', 'Aerosol');

--
-- Índices para tablas volcadas
--

--
-- Indices de la tabla `bebida`
--
ALTER TABLE `bebida`
    ADD PRIMARY KEY (`codigo`);

--
-- Indices de la tabla `cliente`
--
ALTER TABLE `cliente`
    ADD PRIMARY KEY (`rut`);

--
-- Indices de la tabla `producto`
--
ALTER TABLE `producto`
    ADD PRIMARY KEY (`codigo`),
  ADD KEY `rut_cliente` (`rut_cliente`);

--
-- Indices de la tabla `producto_aseo`
--
ALTER TABLE `producto_aseo`
    ADD PRIMARY KEY (`codigo`);

--
-- Restricciones para tablas volcadas
--

--
-- Filtros para la tabla `bebida`
--
ALTER TABLE `bebida`
    ADD CONSTRAINT `bebida_ibfk_1` FOREIGN KEY (`codigo`) REFERENCES `producto` (`codigo`) ON DELETE CASCADE;

--
-- Filtros para la tabla `producto`
--
ALTER TABLE `producto`
    ADD CONSTRAINT `producto_ibfk_1` FOREIGN KEY (`rut_cliente`) REFERENCES `cliente` (`rut`);

--
-- Filtros para la tabla `producto_aseo`
--
ALTER TABLE `producto_aseo`
    ADD CONSTRAINT `producto_aseo_ibfk_1` FOREIGN KEY (`codigo`) REFERENCES `producto` (`codigo`) ON DELETE CASCADE;
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
