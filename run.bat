@echo off
chcp 65001 >nul
cls
echo =====================================
echo      Mail Sender App - Курсовой проект
echo =====================================
echo.

echo Запуск напрямую из исходного кода...
echo.
echo ВАЖНО: Для полной функциональности запускайте
echo программу через IntelliJ IDEA (Main.java)
echo.
echo Тестирование базовой функциональности:
echo.

echo 1. Проверка Java...
java -version 2>nul && echo ✓ Java работает || echo ✗ Java не найдена

echo.
echo 2. Проверка компиляции...
javac -version 2>nul && echo ✓ Компилятор доступен || echo ✗ Только JRE (без компилятора)

echo.
echo 3. Информация о проекте:
echo    - Основной класс: ru.mailsender.Main
echo    - Тесты: src/test/java/ru/mailsender/
echo    - Конфигурация: src/main/resources/
echo    - Отчёт: README.md

echo.
echo =====================================
echo Для запуска программы:
echo 1. Откройте проект в IntelliJ IDEA
echo 2. Запустите Main.java (зелёная стрелка)
echo 3. Или установите JDK и выполните: gradlew.bat jar
echo =====================================
echo.
pause