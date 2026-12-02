# Claude Visuals (Fabric 1.21.11)

Клиентский мод: работает в одиночной игре и на серверах (на сервере ставить не нужно).

## Модули (меню: Right Shift)
- AutoTotem — держит тотем во второй руке
- NoRender — убирает частицы и огонь на экране
- LowFire — опускает огонь на экране
- Fullbright — полная яркость
- AutoSprint — авто-бег
- Zoom — приближение, удерживать C
- HUD — FPS, координаты, список модулей

Настройки сохраняются в `config/claudevisuals.json`.

## Сборка
1. Установите JDK 21 и Gradle 8.14+ (или откройте проект в IntelliJ IDEA).
2. Сверьте версии в `gradle.properties` с https://fabricmc.net/develop/ для 1.21.11.
3. Выполните `gradle build`.
4. Готовый JAR: `build/libs/claude-visuals-1.0.0.jar` (не `-sources`).
5. Положите JAR в `mods/` вместе с Fabric API.

## Примечание
Модули вроде AutoTotem на серверах с античитом могут быть запрещены правилами. Используйте на свой риск.
