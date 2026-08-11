# FRAG

Учебный Android-проект для просмотра расписания и результатов матчей по CS:GO / CS2 на базе API PandaScore.

## Что реализовано
- Загрузка матчей с PandaScore API и локальное кэширование в Room
- Список матчей с фильтрацией по вкладкам (`LIVE`, `UPCOMING`, `FINISHED`)
- Отображение команд, логотипов, счёта, лиги и формата серии
- Обработка состояний загрузки, пустого списка и ручного обновления

## Стек
- **Язык:** Kotlin
- **UI:** Jetpack Compose, Material 3
- **Архитектура:** Clean Architecture, MVVM, StateFlow, Coroutines
- **DI:** Dagger Hilt
- **Сеть:** Retrofit, OkHttp, Kotlinx Serialization
- **База данных:** Room
- **Изображения:** Coil 3
