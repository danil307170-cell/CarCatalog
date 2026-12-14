# Каталог автомобилей (Индивидуальный проект)

## Описание
Мобильное приложение-справочник по автомобилям. Позволяет искать марки по названию и стране, просматривать модели, их поколения и доступные комплектации.

## Технологии
- **Язык:** Kotlin
- **Архитектура:** MVVM (Model-View-ViewModel)
- **UI:** ViewBinding, ConstraintLayout, LinearLayout, ListView с кастомным адаптером
- **Данные:** Локальный репозиторий (JSON-подобная структура в `CarData.kt`)
- **Стилизация:** ShapeDrawable, кастомные стили (styles.xml)

## Структура проекта
- `CarData.kt` — модели данных (CarBrand, CarModel, CarGeneration, CarTrim) и репозиторий.
- `MainActivity.kt` — главный экран с поиском и списком марок.
- `ModelActivity.kt` — выбор модели.
- `GenerationActivity.kt` — выбор поколения.
- `DetailActivity.kt` — вывод комплектаций.
- `AuthorActivity.kt` — информация об авторе.
- `BrandAdapter.kt` — кастомный адаптер для списка с логотипами.
- `MainViewModel.kt` — логика фильтрации.

## Как запустить
1. Откройте проект в Android Studio.
2. Дождитесь завершения Gradle Sync.
3. Запустите на эмуляторе или реальном устройстве (Minimum SDK: API 24).