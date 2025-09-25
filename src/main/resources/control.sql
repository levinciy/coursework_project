-- phpMyAdmin SQL Dump
-- version 5.2.1
-- https://www.phpmyadmin.net/
--
-- Хост: 127.0.0.1
-- Время создания: Июн 18 2025 г., 01:58
-- Версия сервера: 10.4.32-MariaDB
-- Версия PHP: 8.2.12

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

--
-- База данных: `control`
--

-- --------------------------------------------------------

--
-- Структура таблицы `categories`
--

CREATE TABLE `categories` (
  `id` bigint(20) NOT NULL,
  `description` varchar(255) DEFAULT NULL,
  `name` varchar(255) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COLLATE=utf8_unicode_ci;

--
-- Дамп данных таблицы `categories`
--

INSERT INTO `categories` (`id`, `description`, `name`) VALUES
(1, 'Молочные приколы', 'Молочные'),
(2, 'Мясные продукты', 'Мясные'),
(5, 'Это не вода', 'Вода');

-- --------------------------------------------------------

--
-- Структура таблицы `movements`
--

CREATE TABLE `movements` (
  `id` bigint(20) NOT NULL,
  `expiration_date` date DEFAULT NULL,
  `movement_date` date DEFAULT NULL,
  `quantity` int(11) DEFAULT NULL,
  `type` enum('INCOMING','OUTGOING') DEFAULT NULL,
  `unit_price` double DEFAULT NULL,
  `product_id` bigint(20) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COLLATE=utf8_unicode_ci;

--
-- Дамп данных таблицы `movements`
--

INSERT INTO `movements` (`id`, `expiration_date`, `movement_date`, `quantity`, `type`, `unit_price`, `product_id`) VALUES
(1, '2025-07-04', '2025-06-13', 100, 'INCOMING', 45, 2),
(2, '2025-06-14', '2025-06-13', 1, 'INCOMING', 30, 4),
(3, '2025-07-04', '2025-06-13', 5, 'OUTGOING', 100, 2),
(4, '2025-07-04', '2025-06-13', 12, 'INCOMING', 56, 4),
(5, '2025-06-27', '2025-06-13', 14, 'INCOMING', 89, 7);

-- --------------------------------------------------------

--
-- Структура таблицы `products`
--

CREATE TABLE `products` (
  `id` bigint(20) NOT NULL,
  `article` varchar(255) DEFAULT NULL,
  `min_stock_level` int(11) DEFAULT NULL,
  `name` varchar(255) DEFAULT NULL,
  `unit` varchar(255) DEFAULT NULL,
  `category_id` bigint(20) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COLLATE=utf8_unicode_ci;

--
-- Дамп данных таблицы `products`
--

INSERT INTO `products` (`id`, `article`, `min_stock_level`, `name`, `unit`, `category_id`) VALUES
(2, 'MILK001', 5, 'MocoMilk', 'л', 1),
(3, 'WATR001', 5, 'FuwaWater', 'л', 5),
(4, 'MEAT001', 2, 'Грудинка', 'кг', 2),
(5, 'MMMM002', 2, 'мясо', 'кг', 2),
(6, 'WODA004', 1, 'Вода', 'л', 5),
(7, 'MEAT002', 1, 'Салями', 'кг', 2);

-- --------------------------------------------------------

--
-- Структура таблицы `users`
--

CREATE TABLE `users` (
  `id` bigint(20) NOT NULL,
  `password` varchar(60) NOT NULL,
  `username` varchar(255) DEFAULT NULL,
  `role` varchar(255) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COLLATE=utf8_unicode_ci;

--
-- Дамп данных таблицы `users`
--

INSERT INTO `users` (`id`, `password`, `username`, `role`) VALUES
(1, '$2a$10$Wmve5G1NlEARViPPGPsnGeFLWy7Q.AIfEE/c9meEocvUoMv8gUXzq', 'admin', 'ADMIN'),
(2, '$2a$10$YTOlBdeounr7hG91OzyGPuZV69U35Buruj6yILvY5NY/jtRVbXz0K', 'Klad', 'WAREHOUSE_MANAGER'),
(3, '$2a$10$VJaOwaqHb61A1o9ANm7z3uSbmkY9IdJUZSAdSU.zDmK6fnoNmnk7S', 'admin2', 'ADMIN');

--
-- Индексы сохранённых таблиц
--

--
-- Индексы таблицы `categories`
--
ALTER TABLE `categories`
  ADD PRIMARY KEY (`id`),
  ADD UNIQUE KEY `UKt8o6pivur7nn124jehx7cygw5` (`name`);

--
-- Индексы таблицы `movements`
--
ALTER TABLE `movements`
  ADD PRIMARY KEY (`id`),
  ADD KEY `FKsa9yjx1fbsv0amnaa0ffrdu33` (`product_id`);

--
-- Индексы таблицы `products`
--
ALTER TABLE `products`
  ADD PRIMARY KEY (`id`),
  ADD UNIQUE KEY `UK4sqdf66ehrb3e8lm9h004pc4m` (`article`),
  ADD KEY `FKog2rp4qthbtt2lfyhfo32lsw9` (`category_id`);

--
-- Индексы таблицы `users`
--
ALTER TABLE `users`
  ADD PRIMARY KEY (`id`);

--
-- AUTO_INCREMENT для сохранённых таблиц
--

--
-- AUTO_INCREMENT для таблицы `categories`
--
ALTER TABLE `categories`
  MODIFY `id` bigint(20) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=8;

--
-- AUTO_INCREMENT для таблицы `movements`
--
ALTER TABLE `movements`
  MODIFY `id` bigint(20) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=6;

--
-- AUTO_INCREMENT для таблицы `products`
--
ALTER TABLE `products`
  MODIFY `id` bigint(20) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=9;

--
-- AUTO_INCREMENT для таблицы `users`
--
ALTER TABLE `users`
  MODIFY `id` bigint(20) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=4;

--
-- Ограничения внешнего ключа сохраненных таблиц
--

--
-- Ограничения внешнего ключа таблицы `movements`
--
ALTER TABLE `movements`
  ADD CONSTRAINT `FKsa9yjx1fbsv0amnaa0ffrdu33` FOREIGN KEY (`product_id`) REFERENCES `products` (`id`);

--
-- Ограничения внешнего ключа таблицы `products`
--
ALTER TABLE `products`
  ADD CONSTRAINT `FKog2rp4qthbtt2lfyhfo32lsw9` FOREIGN KEY (`category_id`) REFERENCES `categories` (`id`);
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
