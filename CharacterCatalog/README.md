# Character Atlas — «Список с деталями»

Готовый исходный проект для учебной практики Android. **Kotlin + Jetpack Compose + MVVM + Navigation Compose**, одна Activity.

## Возможности

- Три вкладки нижней навигации: **Каталог / Избранное / О проекте**.
- `LazyColumn` с 24 персонажами и стабильными `key`.
- Поиск по имени и виду.
- Переход на экран деталей с передачей `characterId` через navigation route.
- Карточка деталей с фото-заменителем, характеристиками и описанием.
- Кнопка «Назад» и системное возвращение.
- Добавление и удаление избранного с общим состоянием ViewModel.
- Все данные из `MockCharacters` — **сетевых запросов нет**.

## Как запустить

1. Распакуйте архив. Откройте **папку `CharacterCatalog`** через Android Studio → **Open**.
2. Нужны JDK 17, Android SDK Platform 35 и подключение к интернету для **первого скачивания зависимостей Gradle**.
3. Дождитесь Gradle Sync. Выберите эмулятор с Android 8.0+ и нажмите Run.
4. Если Android Studio предложит установить SDK 35, согласитесь.

> Примечание: исходный код собран в среде без доступа к Maven/Google, поэтому настоящая сборка Android-приложения здесь **не выполнена**. Проект содержит `gradlew` и компактный загрузчик Gradle (его Java-исходник включён) вместо стандартного официального wrapper JAR. Он скачивает **официальный Gradle 8.11.1** из `services.gradle.org`. При желании после первого запуска замените загрузчик стандартным wrapper командой `gradle wrapper --gradle-version 8.11.1`.

## Структура

```text
app/src/main/java/com/example/charactercatalog/
├── MainActivity.kt
├── data/
│   ├── Character.kt
│   └── MockCharacters.kt
└── ui/
    ├── navigation/AppNavigation.kt
    ├── screens/Components.kt
    ├── screens/CharacterListScreen.kt
    ├── screens/CharacterDetailScreen.kt
    ├── screens/FavoritesScreen.kt
    ├── screens/SettingsScreen.kt
    ├── theme/Theme.kt
    └── viewmodel/CatalogViewModel.kt
```

## Сценарий для видео

1. Открыть каталог, прокрутить список.
2. Найти персонажа поиском и открыть детали.
3. Вернуться назад.
4. Добавить героя в избранное (сердечко).
5. Перейти во вкладку «Избранное», открыть его детали и вернуться.
6. Перейти во вкладку «О проекте», вернуться в каталог.

## Git / сдача

```bash
git checkout -b feature/list-with-details
git add .
git commit -m "Implement list and details practice"
git push -u origin feature/list-with-details
```

Создайте merge request в вашем учебном репозитории и приложите ссылку в ведомости; запишите видео демонстрации. **Ветка / MR / видео не создаются автоматически**, так как для них нужен ваш репозиторий и работающий эмулятор.

## API

Предметная область — персонажи Rick and Morty (схема: список → детали). `MockCharacters` можно заменить под API вашего варианта из ведомости. Сведения в моках демонстрационные и не обязаны совпадать с фактической базой Rick and Morty.
