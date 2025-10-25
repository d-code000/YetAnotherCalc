# Архитектура приложения YetAnotherCalc

## Обзор

Приложение реализовано с использованием современной архитектуры MVVM (Model-View-ViewModel) и принципов Clean Architecture, принятых в Android разработке.

## Структура проекта

```
com.disah.yetanothercalc/
├── domain/                          # Бизнес-логика (независима от Android)
│   ├── model/                       # Модели данных
│   │   ├── CalculatorOperation.kt   # Enum операций калькулятора
│   │   ├── CalculatorState.kt       # Состояние калькулятора
│   │   └── CalculatorAction.kt      # Действия пользователя (sealed class)
│   └── CalculatorEngine.kt          # Логика вычислений
├── presentation/                    # Слой представления
│   ├── CalculatorViewModel.kt       # ViewModel с управлением состоянием
│   ├── CalculatorScreen.kt          # Главный экран калькулятора
│   └── components/                  # UI компоненты
│       └── CalculatorButton.kt      # Переиспользуемая кнопка
├── ui/theme/                        # Тема приложения
│   ├── Color.kt
│   ├── Theme.kt
│   └── Type.kt
└── MainActivity.kt                  # Точка входа в приложение
```

## Архитектурные слои

### 1. Domain Layer (Доменный слой)

**Назначение**: Содержит бизнес-логику приложения, полностью независимую от Android Framework.

- **CalculatorState**: Data class для хранения состояния (два числа и операция)
- **CalculatorOperation**: Enum с типами операций (ADD, SUBTRACT, MULTIPLY, DIVIDE)
- **CalculatorAction**: Sealed class для типобезопасного представления действий пользователя
- **CalculatorEngine**: Класс с чистой бизнес-логикой вычислений

**Преимущества**:
- Легко тестируется (unit-тесты без Android)
- Переиспользуется в других платформах (KMM)
- Нет зависимостей от Android Framework

### 2. Presentation Layer (Слой представления)

**Назначение**: Управляет UI состоянием и взаимодействует с доменным слоем.

- **CalculatorViewModel**:
  - Наследует `ViewModel` для сохранения состояния при поворотах
  - Использует `StateFlow` для реактивного управления состоянием
  - Делегирует бизнес-логику в `CalculatorEngine`

- **CalculatorScreen**:
  - Composable функция для UI калькулятора
  - Получает состояние и коллбэки как параметры (State Hoisting)
  - Не содержит бизнес-логики

- **CalculatorButton**:
  - Переиспользуемый компонент кнопки
  - Кастомизируется через параметры (цвет, текст, действие)

### 3. UI Layer (Слой пользовательского интерфейса)

- **MainActivity**:
  - Single Activity архитектура
  - Создаёт ViewModel через `viewModels()` delegate
  - Подписывается на StateFlow через `collectAsState()`
  - Передаёт состояние в Composable функции

## Ключевые паттерны и технологии

### MVVM (Model-View-ViewModel)
- **Model**: `CalculatorState`, `CalculatorOperation`, `CalculatorAction`
- **View**: `CalculatorScreen`, `CalculatorButton` (Jetpack Compose)
- **ViewModel**: `CalculatorViewModel`

### Unidirectional Data Flow (Однонаправленный поток данных)
```
User Action → ViewModel.onAction() → CalculatorEngine →
StateFlow → UI recomposition
```

### State Management (Управление состоянием)
- **StateFlow**: Для реактивного управления состоянием
- **State Hoisting**: Состояние поднято в ViewModel, UI stateless
- **Configuration Changes**: ViewModel автоматически сохраняет состояние при поворотах

### Jetpack Compose
- Декларативный UI
- Material Design 3
- Автоматическая поддержка тёмной темы
- Recomposition только изменённых частей UI

## Функциональность

### Реализованные требования:
✅ Ввод целых и дробных чисел
✅ Бинарные операции: +, -, ×, ÷
✅ Кнопка CE (Clear Everything) - полная очистка
✅ Кнопка C (Clear) - удаление последнего символа
✅ Кнопка = (Calculate) - вычисление результата
✅ Поддержка тёмной темы (автоматически через Material 3)
✅ Поддержка поворота экрана (через ViewModel)

### Дополнительные возможности:
- Ограничение длины чисел (16 символов)
- Защита от деления на ноль
- Цепочка операций (результат предыдущей операции используется в следующей)
- Автоматическое форматирование результатов

## Преимущества архитектуры

1. **Тестируемость**: Каждый слой можно тестировать независимо
2. **Масштабируемость**: Легко добавлять новые функции (например, память калькулятора)
3. **Поддерживаемость**: Чёткое разделение ответственности
4. **Переиспользование**: Бизнес-логика может использоваться в других модулях
5. **Безопасность типов**: Sealed classes для действий, enum для операций
6. **Реактивность**: StateFlow обеспечивает автоматическое обновление UI

## Как запустить

1. Откройте проект в Android Studio
2. Дождитесь синхронизации Gradle
3. Запустите на эмуляторе или устройстве (API 31+)

## Как добавить новую операцию

1. Добавьте значение в `CalculatorOperation` enum
2. Добавьте обработку в `CalculatorEngine.performCalculation()`
3. Добавьте кнопку в `CalculatorScreen`

Пример:
```kotlin
// 1. В CalculatorOperation.kt
enum class CalculatorOperation(val symbol: String) {
    // ...
    POWER("^")
}

// 2. В CalculatorEngine.kt
val result = when (state.operation) {
    // ...
    CalculatorOperation.POWER -> number1.pow(number2)
}

// 3. В CalculatorScreen.kt
CalculatorButton(
    symbol = "^",
    onClick = { onAction(CalculatorAction.Operation(CalculatorOperation.POWER)) }
)
```
