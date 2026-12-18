# Heroes Battle

Учебный проект по реализации алгоритмов игры Heroes Battle на Java.

## Реализованные алгоритмы

### GeneratePresetImpl
Формирование армии в рамках заданного бюджета. Используется жадный алгоритм с сортировкой юнитов по отношению атаки и здоровья к стоимости.

### SimulateBattleImpl
Пошаговая симуляция сражения. Для определения очередности действий используется PriorityQueue.

### SuitableForAttackUnitsFinderImpl
Поиск живых юнитов, доступных для атаки. Для проверки занятых позиций используется HashSet.

### UnitTargetPathFinderImpl
Поиск кратчайшего пути между юнитами с помощью BFS (поиска в ширину). Учитываются препятствия и восемь направлений движения.

## Структура проекта

- `src/com/heroes_task/programs/` — исходный код алгоритмов.
- `libs/` — библиотека задания.
- `heroes_student_task.jar` — собранный JAR-файл.

## Требования

- Java JDK 21

## Компиляция

```powershell
$files = Get-ChildItem .\src\com\heroes_task\programs -Filter *.java | ForEach-Object { $_.FullName }

javac -encoding UTF-8 -cp ".\libs\heroes_task_lib-1.0-SNAPSHOT.jar" -d ".\out" $files
```

## Сборка JAR

```powershell
jar --create --file .\heroes_student_task.jar -C .\out com\heroes_task\programs
```

## Тестирование

Проект проверен запуском игрового приложения Heroes Battle. В тестовом сражении игрок победил: армия игрока сохранила 25 юнитов, армия компьютера была полностью уничтожена за 7 раундов.

## Репозиторий

https://github.com/goshasit/heroes_game