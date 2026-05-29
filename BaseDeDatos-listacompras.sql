CREATE DATABASE  IF NOT EXISTS `listacompras` /*!40100 DEFAULT CHARACTER SET utf8mb3 */ /*!80016 DEFAULT ENCRYPTION='N' */;
USE `listacompras`;
-- MySQL dump 10.13  Distrib 8.0.43, for Win64 (x86_64)
--
-- Host: 127.0.0.1    Database: listacompras
-- ------------------------------------------------------
-- Server version	8.0.43

/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!50503 SET NAMES utf8 */;
/*!40103 SET @OLD_TIME_ZONE=@@TIME_ZONE */;
/*!40103 SET TIME_ZONE='+00:00' */;
/*!40014 SET @OLD_UNIQUE_CHECKS=@@UNIQUE_CHECKS, UNIQUE_CHECKS=0 */;
/*!40014 SET @OLD_FOREIGN_KEY_CHECKS=@@FOREIGN_KEY_CHECKS, FOREIGN_KEY_CHECKS=0 */;
/*!40101 SET @OLD_SQL_MODE=@@SQL_MODE, SQL_MODE='NO_AUTO_VALUE_ON_ZERO' */;
/*!40111 SET @OLD_SQL_NOTES=@@SQL_NOTES, SQL_NOTES=0 */;

--
-- Table structure for table `categoria`
--

DROP TABLE IF EXISTS `categoria`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `categoria` (
  `cat_id` int NOT NULL AUTO_INCREMENT,
  `cat_nombre` varchar(50) NOT NULL,
  `cat_descripcion` varchar(200) DEFAULT NULL,
  PRIMARY KEY (`cat_id`)
) ENGINE=InnoDB AUTO_INCREMENT=8 DEFAULT CHARSET=utf8mb3 COMMENT='Categorias para los productos';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `categoria`
--

LOCK TABLES `categoria` WRITE;
/*!40000 ALTER TABLE `categoria` DISABLE KEYS */;
INSERT INTO `categoria` VALUES (1,'Frutas','Aguacate, Fresas, etc.'),(2,'Lacteos',''),(3,'Verduras','Apios, Brócolis, etc.'),(4,'Bebidas','Refrescos, Agua, Jugos'),(5,'Higiene','Cosas de baño, limpieza personal, etc.'),(6,'Comida',''),(7,'Especias','');
/*!40000 ALTER TABLE `categoria` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `detalle_lista`
--

DROP TABLE IF EXISTS `detalle_lista`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `detalle_lista` (
  `list_id` int NOT NULL,
  `prod_id` int NOT NULL,
  `prod_precio` decimal(10,2) DEFAULT NULL,
  `prod_prioridad` varchar(8) NOT NULL,
  `prod_cantidad` int NOT NULL,
  `prod_estado` bit(1) NOT NULL,
  PRIMARY KEY (`list_id`,`prod_id`),
  KEY `prod_id_idx` (`prod_id`),
  CONSTRAINT `list_id` FOREIGN KEY (`list_id`) REFERENCES `lista` (`list_id`),
  CONSTRAINT `prod_id` FOREIGN KEY (`prod_id`) REFERENCES `producto` (`prod_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb3 COMMENT='La relacion entre producto y lista, aqui tambien se guardan otros datos';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `detalle_lista`
--

LOCK TABLES `detalle_lista` WRITE;
/*!40000 ALTER TABLE `detalle_lista` DISABLE KEYS */;
INSERT INTO `detalle_lista` VALUES (3,1,25.00,'Baja',3,_binary '\0'),(4,2,30.00,'Media',15,_binary '\0'),(4,3,12.00,'Baja',5,_binary '\0'),(5,3,12.00,'Baja',8,_binary '\0'),(6,4,250.00,'Alta',5,_binary '\0'),(6,5,55.00,'Alta',5,_binary ''),(7,6,90.00,'Alta',3,_binary ''),(8,2,30.00,'Alta',5,_binary '\0'),(8,4,250.00,'Media',30,_binary '\0'),(9,8,22.00,'Media',6,_binary '\0'),(10,9,45.00,'Alta',5,_binary '\0');
/*!40000 ALTER TABLE `detalle_lista` ENABLE KEYS */;
UNLOCK TABLES;
/*!50003 SET @saved_cs_client      = @@character_set_client */ ;
/*!50003 SET @saved_cs_results     = @@character_set_results */ ;
/*!50003 SET @saved_col_connection = @@collation_connection */ ;
/*!50003 SET character_set_client  = utf8mb4 */ ;
/*!50003 SET character_set_results = utf8mb4 */ ;
/*!50003 SET collation_connection  = utf8mb4_0900_ai_ci */ ;
/*!50003 SET @saved_sql_mode       = @@sql_mode */ ;
/*!50003 SET sql_mode              = 'ONLY_FULL_GROUP_BY,STRICT_TRANS_TABLES,NO_ZERO_IN_DATE,NO_ZERO_DATE,ERROR_FOR_DIVISION_BY_ZERO,NO_ENGINE_SUBSTITUTION' */ ;
DELIMITER ;;
/*!50003 CREATE*/ /*!50017 DEFINER=`root`@`%`*/ /*!50003 TRIGGER `trg_lista_total_insert` AFTER INSERT ON `detalle_lista` FOR EACH ROW BEGIN

    UPDATE lista
    SET list_total = (
        SELECT IFNULL(SUM(prod_precio * prod_cantidad), 0)
        FROM detalle_lista
        WHERE list_id = NEW.list_id
    )
    
    WHERE list_id = NEW.list_id;
END */;;
DELIMITER ;
/*!50003 SET sql_mode              = @saved_sql_mode */ ;
/*!50003 SET character_set_client  = @saved_cs_client */ ;
/*!50003 SET character_set_results = @saved_cs_results */ ;
/*!50003 SET collation_connection  = @saved_col_connection */ ;
/*!50003 SET @saved_cs_client      = @@character_set_client */ ;
/*!50003 SET @saved_cs_results     = @@character_set_results */ ;
/*!50003 SET @saved_col_connection = @@collation_connection */ ;
/*!50003 SET character_set_client  = utf8mb4 */ ;
/*!50003 SET character_set_results = utf8mb4 */ ;
/*!50003 SET collation_connection  = utf8mb4_0900_ai_ci */ ;
/*!50003 SET @saved_sql_mode       = @@sql_mode */ ;
/*!50003 SET sql_mode              = 'ONLY_FULL_GROUP_BY,STRICT_TRANS_TABLES,NO_ZERO_IN_DATE,NO_ZERO_DATE,ERROR_FOR_DIVISION_BY_ZERO,NO_ENGINE_SUBSTITUTION' */ ;
DELIMITER ;;
/*!50003 CREATE*/ /*!50017 DEFINER=`root`@`%`*/ /*!50003 TRIGGER `trg_lista_total_update` AFTER UPDATE ON `detalle_lista` FOR EACH ROW BEGIN

    UPDATE lista
    SET list_total = (
        SELECT IFNULL(SUM(prod_precio * prod_cantidad), 0)
        FROM detalle_lista
        WHERE list_id = NEW.list_id)
        
    WHERE list_id = NEW.list_id;
END */;;
DELIMITER ;
/*!50003 SET sql_mode              = @saved_sql_mode */ ;
/*!50003 SET character_set_client  = @saved_cs_client */ ;
/*!50003 SET character_set_results = @saved_cs_results */ ;
/*!50003 SET collation_connection  = @saved_col_connection */ ;
/*!50003 SET @saved_cs_client      = @@character_set_client */ ;
/*!50003 SET @saved_cs_results     = @@character_set_results */ ;
/*!50003 SET @saved_col_connection = @@collation_connection */ ;
/*!50003 SET character_set_client  = utf8mb4 */ ;
/*!50003 SET character_set_results = utf8mb4 */ ;
/*!50003 SET collation_connection  = utf8mb4_0900_ai_ci */ ;
/*!50003 SET @saved_sql_mode       = @@sql_mode */ ;
/*!50003 SET sql_mode              = 'ONLY_FULL_GROUP_BY,STRICT_TRANS_TABLES,NO_ZERO_IN_DATE,NO_ZERO_DATE,ERROR_FOR_DIVISION_BY_ZERO,NO_ENGINE_SUBSTITUTION' */ ;
DELIMITER ;;
/*!50003 CREATE*/ /*!50017 DEFINER=`root`@`%`*/ /*!50003 TRIGGER `trg_lista_total_delete` AFTER DELETE ON `detalle_lista` FOR EACH ROW BEGIN

    UPDATE lista
    SET list_total = (
        SELECT IFNULL(SUM(prod_precio * prod_cantidad), 0)
        FROM detalle_lista
        WHERE list_id = OLD.list_id)
        
    WHERE list_id = OLD.list_id;

END */;;
DELIMITER ;
/*!50003 SET sql_mode              = @saved_sql_mode */ ;
/*!50003 SET character_set_client  = @saved_cs_client */ ;
/*!50003 SET character_set_results = @saved_cs_results */ ;
/*!50003 SET collation_connection  = @saved_col_connection */ ;

--
-- Table structure for table `lista`
--

DROP TABLE IF EXISTS `lista`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `lista` (
  `list_id` int NOT NULL AUTO_INCREMENT,
  `list_nombre` varchar(50) NOT NULL,
  `list_descripcion` varchar(200) DEFAULT NULL,
  `list_estado` bit(1) DEFAULT NULL,
  `list_fecha` date NOT NULL,
  `list_total` decimal(10,2) NOT NULL,
  `usu_id` int NOT NULL,
  PRIMARY KEY (`list_id`),
  KEY `usu_id_idx` (`usu_id`),
  CONSTRAINT `usu_id` FOREIGN KEY (`usu_id`) REFERENCES `usuario` (`usu_id`)
) ENGINE=InnoDB AUTO_INCREMENT=11 DEFAULT CHARSET=utf8mb3 COMMENT='La lista de productos';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `lista`
--

LOCK TABLES `lista` WRITE;
/*!40000 ALTER TABLE `lista` DISABLE KEYS */;
INSERT INTO `lista` VALUES (3,'Despensa','Compras de la semana',_binary '\0','2026-05-27',75.00,1),(4,'Frutas y Verduras','Para la dieta que no hare',_binary '\0','2026-05-27',510.00,1),(5,'Verduras','',_binary '\0','2026-05-27',96.00,1),(6,'Cosas para el baño','',_binary '\0','2026-05-27',1525.00,1),(7,'Hot wheels','Prueba',_binary '\0','2026-05-27',270.00,1),(8,'Prueba usuario nuevo','Prueba en usuario diferente',_binary '\0','2026-05-27',7650.00,3),(9,'prueba procedimiento','Pruebas del procedimiento',_binary '\0','2026-05-28',132.00,1),(10,'Plantar Pasto','',_binary '\0','2026-05-28',225.00,1);
/*!40000 ALTER TABLE `lista` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `producto`
--

DROP TABLE IF EXISTS `producto`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `producto` (
  `prod_id` int NOT NULL AUTO_INCREMENT,
  `prod_nombre` varchar(50) NOT NULL,
  `prod_descripcion` varchar(50) DEFAULT NULL,
  `prod_imagen` varchar(250) DEFAULT NULL,
  `prod_precio` decimal(10,2) DEFAULT NULL,
  `cat_id` int NOT NULL,
  PRIMARY KEY (`prod_id`),
  KEY `cat_id_idx` (`cat_id`),
  CONSTRAINT `cat_id` FOREIGN KEY (`cat_id`) REFERENCES `categoria` (`cat_id`)
) ENGINE=InnoDB AUTO_INCREMENT=10 DEFAULT CHARSET=utf8mb3 COMMENT='Los productos de las listas';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `producto`
--

LOCK TABLES `producto` WRITE;
/*!40000 ALTER TABLE `producto` DISABLE KEYS */;
INSERT INTO `producto` VALUES (1,'Coca Cola','600 ml','https://www.coca-cola.com/content/dam/onexp/mx/es/brands/coca-cola/coca-cola-original/Product-Information-Section-Coca-Cola-Original.jpg',25.00,4),(2,'Fresas','Entre más, mejor','https://ensaladas.info/wp-content/uploads/2015/06/fresas-1024x623.jpg',40.00,1),(3,'Manzana','','https://educacocina.com/modules/xipblog/img/large-manzana.jpg',12.00,1),(4,'Papel Higiénico','De preferencia un paquete de 32 rollos','https://http2.mlstatic.com/D_Q_NP_866438-MLA110465849251_042026-F.webp',250.00,5),(5,'Shampoo','Anti caida','https://i5.walmartimages.com/asr/f8c9b4c2-aeff-476b-a517-167993b680db.5adb4215b108a7cedea7d3a32125b2f7.jpeg',55.00,5),(6,'Hamburgesa','Doble de todo con papas fritas','https://i.pinimg.com/1200x/9b/c2/96/9bc2961b8502588a2c04c7a2cf9f53cc.jpg',90.00,6),(7,'Jugo de Mango','1 litro','https://hebmx.vtexassets.com/arquivos/ids/598513-1200-1200?v=638581144062830000&width=1200&height=1200&aspect=true',25.00,4),(8,'Clavos de olor','Los clavos de comida, no de ferretería','https://http2.mlstatic.com/D_Q_NP_807487-MLA82270938073_022025-F.webp',22.00,7),(9,'Pasto en rollo quicullo','Pasto','',45.00,4);
/*!40000 ALTER TABLE `producto` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `usuario`
--

DROP TABLE IF EXISTS `usuario`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `usuario` (
  `usu_id` int NOT NULL AUTO_INCREMENT,
  `usu_nombre` varchar(255) DEFAULT NULL,
  `usu_inicio` varchar(255) DEFAULT NULL,
  `usu_contrasena` varchar(255) NOT NULL,
  PRIMARY KEY (`usu_id`)
) ENGINE=InnoDB AUTO_INCREMENT=4 DEFAULT CHARSET=utf8mb3 COMMENT='Usuarios de la aplicacion web';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `usuario`
--

LOCK TABLES `usuario` WRITE;
/*!40000 ALTER TABLE `usuario` DISABLE KEYS */;
INSERT INTO `usuario` VALUES (1,'Fernando','admin','$2a$10$bJi/2toj8cF4dktKB35ZseixYSR7tNlFdwtOaLqfpywkKq9NE9SlC'),(3,'Fernando','usuario','$2a$10$/YLB.Etr8JVpArwljms07OCzBQnoSSyPaoCWWx5iiZK.MkpXsk76S');
/*!40000 ALTER TABLE `usuario` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Dumping events for database 'listacompras'
--

--
-- Dumping routines for database 'listacompras'
--
/*!50003 DROP PROCEDURE IF EXISTS `sp_agregar_producto_lista` */;
/*!50003 SET @saved_cs_client      = @@character_set_client */ ;
/*!50003 SET @saved_cs_results     = @@character_set_results */ ;
/*!50003 SET @saved_col_connection = @@collation_connection */ ;
/*!50003 SET character_set_client  = utf8mb4 */ ;
/*!50003 SET character_set_results = utf8mb4 */ ;
/*!50003 SET collation_connection  = utf8mb4_0900_ai_ci */ ;
/*!50003 SET @saved_sql_mode       = @@sql_mode */ ;
/*!50003 SET sql_mode              = 'ONLY_FULL_GROUP_BY,STRICT_TRANS_TABLES,NO_ZERO_IN_DATE,NO_ZERO_DATE,ERROR_FOR_DIVISION_BY_ZERO,NO_ENGINE_SUBSTITUTION' */ ;
DELIMITER ;;
CREATE DEFINER=`root`@`%` PROCEDURE `sp_agregar_producto_lista`(
    IN p_list_id INT,
    IN p_prod_id INT,
    IN p_cantidad INT,
    IN p_prioridad VARCHAR(8)
)
BEGIN
    INSERT INTO detalle_lista(
        list_id,
        prod_id,
        prod_precio,
        prod_prioridad,
        prod_cantidad,
        prod_estado
    )

    VALUES(
        p_list_id,
        p_prod_id,
        (SELECT prod_precio
		FROM producto
		WHERE prod_id = p_prod_id),
        p_prioridad, p_cantidad, FALSE
	);

END ;;
DELIMITER ;
/*!50003 SET sql_mode              = @saved_sql_mode */ ;
/*!50003 SET character_set_client  = @saved_cs_client */ ;
/*!50003 SET character_set_results = @saved_cs_results */ ;
/*!50003 SET collation_connection  = @saved_col_connection */ ;
/*!40103 SET TIME_ZONE=@OLD_TIME_ZONE */;

/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
/*!40111 SET SQL_NOTES=@OLD_SQL_NOTES */;

-- Dump completed on 2026-05-28 19:26:08
