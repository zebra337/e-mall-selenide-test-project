# E-mall Selenide Test Project

![Java](https://img.shields.io/badge/Java-21-orange)
![Maven](https://img.shields.io/badge/Maven-3.9-blue)
![Selenide](https://img.shields.io/badge/Selenide-7.19-green)
![TestNG](https://img.shields.io/badge/TestNG-7.12-brightgreen)
![Allure](https://img.shields.io/badge/Allure-3.1-blueviolet)

Пет-проект автотестирования интернет-ресурса [Emall](https://emall.by).

## 🛠 Стек

- **Java 21**, **Maven**
- **TestNG** — тестовый фреймворк, запуск через `testNG.xml`
- **Selenium / Selenide** — работа с браузером
- **Allure Reports** — отчёты (результаты: `e-mall-selenide-test-project\target\allure-results`)
- **Lombok, Jackson** — POJO и чтение данных
- **Selenoid (Docker)** — удалённый запуск браузера в контейнере
- Архитектура: **Page Object + Steps**

## ⚙️ Параметризация

Тестовые данные берутся из двух источников:

- **JSON-файл** — утилита `JsonReader` подтягивает параметры через DataProvider (например, данные формы регистрации);
- **TestNG `<parameter>`** — часть параметров задаётся в `testNG.xml`,

например тип запуска (локальный - local / удалённый запуск Docker (Selenoid) - selenoid) :
```xml
<parameter name="startType" value="selenoid"/>
```
количество добавляемых товаров:
```xml
<parameter name="productCount" value="2"/>
```
и т.д.

## 📋 Тесты

### 📌 positiveFillingOfRegFormTest

Заполнение формы регистрации корректными данными.

- **Статус:** ✅ positive.

### 📌 sortingBySizeOfTiresUsingName

Сортировка летних шин по размерам, проверка по наименованиям товаров.  
(Сортировка по наименованиям не корректна, но позволяет продемонстрировать код и включить негативный тест.)

| Шины | Статус                                                                                  |
|------|-----------------------------------------------------------------------------------------|
| R18  | ✅ positive                                                                             |
| R20  | ❌ negative (на момент написания теста наименования некоторых позиций были некорректны) |
| R22  | ✅ positive                                                                             |

### 📌 sortingBySizeOfTiresUsingProdCard

Сортировка летних шин по размерам, проверка по карточкам товаров.  
Каждый товар временно открывается на отдельной закладке.

| Шины | Статус                                                                                  |
|------|-----------------------------------------------------------------------------------------|
| R18  | ✅ positive                                                                             |
| R20  | ✅ positive |
| R22  | ✅ positive                                                                             |

### 📌 sortByPriceAsc

Сортировка сгущёнки по цене по возрастанию после выбора соответствующего вида сортировки.

- **Статус:** ✅ positive.

### 📌 sortByPriceDesc

Сортировка сгущёнки по цене по убыванию после выбора соответствующего вида сортировки.

- **Статус:** ✅ positive.

### 📌 addProductsToCartTest

Добавление товаров в корзину. Проверка наличия в корзине — по наименованию и цене.  
Количество товаров задаётся в `productCount` (TestNG) или по умолчанию берутся 3 первых товара.  
Товары должны быть добавлены; на проверку пустой корзины предполагается отдельный тест.  

- **Статус:** ✅ positive.

### 📌 totalSumInCartTest

Проверка корректности суммы «Итого» в корзине.  
Количество товаров задаётся в `productCount` (TestNG) или по умолчанию берутся 3 первых товара.  
Товары должны быть добавлены; на проверку пустой корзины предполагается отдельный тест.

- **Статус:** ✅ positive.

## 🚀 Запуск

```bash
mvn clean test
```

## 📊 Отчёт Allure

```bash
mvn allure:serve
```

Результаты тестов складываются в `target/allure-results`.

## 📁 Структура проекта

```
e-mall-selenide-test-project/
├── src/
│   ├── main/
│   │   ├── java/by/emall/
│   │   │   ├── models/       # Модели тестовых данных (RegData, SizeOfTireData и т.д.)
│   │   │   ├── pages/        # Page Object: локаторы
│   │   │   ├── steps/        # Шаги: бизнес-действия над страницами
│   │   │   └── utils/        # JsonReader и вспомогательные утилиты
│   │   └── resources/
│   │       └── test_framework.properties
│   └── test/
│       ├── java/             # Тестовые классы (BaseTest, CartTest, RegFormTest, SortOfProductsTest)
│       └── resources/
│           ├── testNG.xml    # TestNG suite
│           ├── allure.properties
│           └── test-data/
│               └── testData.json  # Тестовые данные для JsonReader
├── pom.xml
└── target/allure-results     # Результаты для отчёта Allure
```
