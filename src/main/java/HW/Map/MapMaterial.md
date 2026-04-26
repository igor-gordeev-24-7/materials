# Тема 5: HashMap — Введение

---

## 🎓 БЛОК 1. ЛЕКЦИЯ

### 5.1. Зачем нужна Map, если есть List?

Представь себе: у тебя есть список студентов. Ты хочешь быстро найти студента по его номеру зачётки. Со списком тебе придётся перебирать **все** элементы: O(n). А если студентов 100 000?

> **Аналогия:** Список — это толстая книга, где все записи подряд. Чтобы найти нужную — листаешь страницу за страницей. А HashMap — это **телефонная книга с алфавитным указателем**: знаешь букву — сразу открываешь нужную страницу!

**Map** — это структура данных, которая хранит пары **ключ → значение (key → value)**. По ключу можно мгновенно (за O(1)!) получить значение.

```
Map<String, Integer> ages = ...

  Ключ (Key)       Значение (Value)
  ──────────       ────────────────
  "Анна"     →     25
  "Борис"    →     30
  "Виктор"   →     22
  
  ages.get("Борис") → 30   // мгновенно!
```

### 5.2. Интерфейс Map — не часть Collection!

```
              Iterable<E>
                  │
             Collection<E>                Map<K, V>
           ┌──────┼──────┐                    │
        List<E> Set<E> Queue<E>          ┌────┼────┐
                                    HashMap  TreeMap  LinkedHashMap
```

**Важно:** `Map` — это **отдельная** ветка иерархии, она НЕ наследует `Collection`. У Map нет `add()`, есть `put()`. Нельзя перебрать Map через обычный `for-each` (но можно через `entrySet()`).

### 5.3. Что такое HashMap?

**HashMap** — самая популярная реализация `Map`. Хранит пары ключ-значение. Обеспечивает **O(1)** для `put`, `get`, `remove` (в среднем).

Ключевые свойства HashMap:
- **Ключи уникальны** — нельзя два одинаковых ключа
- **Один null-ключ** разрешён
- **Порядок НЕ гарантирован** — элементы могут быть в любом порядке
- Значения (values) могут повторяться
- Значения могут быть null

```java
Map<String, Integer> ages = new HashMap<>();
ages.put("Анна", 25);
ages.put("Борис", 30);
ages.put("Анна", 26);  // ключ "Анна" уже есть → значение ПЕРЕЗАПИСЫВАЕТСЯ!

System.out.println(ages); // {Анна=26, Борис=30}
// Обрати внимание: Анна=26 (а не 25), потому что put перезаписал
```

### 5.4. Основные операции

#### put(key, value) — добавить/обновить

```java
Map<String, String> capitals = new HashMap<>();
capitals.put("Россия", "Москва");     // добавляем
capitals.put("Франция", "Париж");      // добавляем
capitals.put("Германия", "Берлин");    // добавляем
capitals.put("Россия", "Санкт-Петербург"); // ОБНОВЛЯЕМ (ключ уже есть)

System.out.println(capitals);
// {Россия=Санкт-Петербург, Франция=Париж, Германия=Берлин}
```

`put` возвращает **предыдущее значение** (или `null`, если ключа не было):
```java
String old = capitals.put("Россия", "Москва"); // old = "Санкт-Петербург"
String old2 = capitals.put("Япония", "Токио"); // old2 = null (новый ключ)
```

#### get(key) — получить значение по ключу

```java
String capital = capitals.get("Франция"); // "Париж"
String unknown = capitals.get("Китай");   // null (ключа нет)
```

⚠️ **Ловушка:** `get` возвращает `null` и когда ключа нет, и когда значение == `null`. Для различения — используй `containsKey`.

#### getOrDefault(key, defaultValue) — безопасное получение

```java
String capital = capitals.getOrDefault("Китай", "Неизвестно");
// "Неизвестно" — ключа "Китай" нет
```

#### containsKey(key) — проверка наличия ключа

```java
boolean has = capitals.containsKey("Франция"); // true
boolean no = capitals.containsKey("Китай");    // false
```

#### containsValue(value) — проверка наличия значения

```java
boolean has = capitals.containsValue("Москва"); // true
// ⚠️ Это O(n) — перебирает ВСЕ значения!
```

#### remove(key) — удалить по ключу

```java
String removed = capitals.remove("Германия"); // "Берлин"
String notFound = capitals.remove("Китай");   // null
```

#### size(), isEmpty(), clear()

```java
capitals.size();    // количество пар
capitals.isEmpty(); // пуст ли
capitals.clear();   // удалить всё
```

### 5.5. Перебор HashMap

HashMap можно перебирать **тремя способами**:

#### 1. По ключам — keySet()

```java
Map<String, Integer> ages = new HashMap<>();
ages.put("Анна", 25);
ages.put("Борис", 30);
ages.put("Виктор", 22);

for (String name : ages.keySet()) {
    System.out.println(name + " → " + ages.get(name));
}
```

#### 2. По значениям — values()

```java
for (Integer age : ages.values()) {
    System.out.println("Возраст: " + age);
}
```

#### 3. По парам — entrySet() (рекомендуемый!)

```java
for (Map.Entry<String, Integer> entry : ages.entrySet()) {
    String name = entry.getKey();
    Integer age = entry.getValue();
    System.out.println(name + " → " + age);
}
```

> **Итак, запомни:** Для перебора HashMap используй `entrySet()` — это эффективнее, чем `keySet()` + `get()` (один проход вместо двух обращений).

#### 4. forEach + lambda (Java 8+)

```java
ages.forEach((name, age) -> System.out.println(name + ": " + age));
```

### 5.6. Полезные методы Java 8+

```java
Map<String, Integer> scores = new HashMap<>();

// putIfAbsent — добавить, только если ключа ещё нет
scores.put("Анна", 90);
scores.putIfAbsent("Анна", 100);  // НЕ перезапишет! Анна останется = 90
scores.putIfAbsent("Борис", 85);  // Добавит Борис = 85

// computeIfAbsent — вычислить значение, если ключа нет
scores.computeIfAbsent("Виктор", key -> key.length() * 10); // 6 * 10 = 60

// merge — объединить значения
scores.merge("Анна", 5, Integer::sum); // 90 + 5 = 95

// replace — заменить (только если ключ есть)
scores.replace("Анна", 100); // Анна = 100
```

### 5.7. Создание HashMap

```java
// Пустая
Map<String, Integer> map1 = new HashMap<>();

// С начальной ёмкостью
Map<String, Integer> map2 = new HashMap<>(100);

// Из другой Map
Map<String, Integer> map3 = new HashMap<>(map1);

// Неизменяемая Map (Java 9+)
Map<String, Integer> map4 = Map.of("Анна", 25, "Борис", 30);
// ⚠️ Нельзя изменять! put/remove бросят UnsupportedOperationException

// Изменяемая копия
Map<String, Integer> map5 = new HashMap<>(Map.of("Анна", 25, "Борис", 30));
```

### 5.8. HashMap и null

```java
Map<String, String> map = new HashMap<>();

map.put(null, "значение для null-ключа");  // ✅ Один null-ключ разрешён
map.put("ключ", null);                     // ✅ null-значения разрешены
map.put(null, "новое значение");           // ✅ Перезаписывает

System.out.println(map.get(null));  // "новое значение"
System.out.println(map.get("ключ")); // null (это значение, а не "не найден")

// Как отличить "значение null" от "ключа нет"?
map.containsKey("ключ"); // true — ключ есть, значение = null
map.containsKey("нет");  // false — ключа нет
```

> **Итак, запомни:**
> - HashMap — пары ключ-значение, ключи уникальны
> - `put` добавляет или обновляет, `get` получает по ключу
> - Порядок НЕ гарантирован
> - O(1) для put/get/remove в среднем
> - Один null-ключ и любое количество null-значений разрешены
> - Для перебора используй `entrySet()`
> - Если нужен порядок вставки → `LinkedHashMap` (тема 6)
> - Если нужна сортировка по ключам → `TreeMap` (тема 6)

---



# Тема 6: LinkedHashMap и TreeMap

---

## 🎓 БЛОК 1. ЛЕКЦИЯ

### 6.1. Проблема HashMap: нет порядка

В теме 5 мы узнали, что HashMap **не гарантирует порядок** элементов. Но иногда порядок важен! Для этого есть два "продвинутых" варианта Map:

```
                   Map<K, V>
                ┌─────┼──────┐
                │     │      │
          HashMap  TreeMap  LinkedHashMap
          (нет      (сорт.   (порядок
          порядка)  по ключ.) вставки)
```

### 6.2. LinkedHashMap — HashMap + порядок вставки

**LinkedHashMap** = HashMap + двусвязный список для поддержания порядка.

> **Аналогия:** HashMap — куча карточек, разбросанных на столе. LinkedHashMap — те же карточки, но нанизанные на нитку в порядке добавления.

```java
Map<String, Integer> linked = new LinkedHashMap<>();
linked.put("Банан", 2);
linked.put("Яблоко", 5);
linked.put("Вишня", 10);

System.out.println(linked); // {Банан=2, Яблоко=5, Вишня=10}
// Всегда в порядке добавления!

Map<String, Integer> hash = new HashMap<>();
hash.put("Банан", 2);
hash.put("Яблоко", 5);
hash.put("Вишня", 10);

System.out.println(hash); // {Яблоко=5, Вишня=10, Банан=2} — порядок непредсказуем!
```

**Внутреннее устройство:**
```
HashMap:
  Бакеты: [0] → null
           [1] → Банан=2
           [2] → null
           [3] → Яблоко=5
           [4] → Вишня=10
  (порядок определяется хеш-функцией)

LinkedHashMap (те же бакеты + связный список):
  Бакеты: [1] → Банан=2
           [3] → Яблоко=5
           [4] → Вишня=10
  
  Двусвязный список (порядок вставки):
  head → [Банан=2] ←→ [Яблоко=5] ←→ [Вишня=10] ← tail
```

**Производительность:** Почти такая же, как HashMap — O(1) для put/get/remove. Чуть больше расход памяти (два дополнительных указателя на каждый Entry).

### 6.3. LinkedHashMap — режим порядка доступа

LinkedHashMap имеет специальный конструктор с параметром `accessOrder`:

```java
// accessOrder = false (по умолчанию) → порядок ВСТАВКИ
Map<String, Integer> insertionOrder = new LinkedHashMap<>();

// accessOrder = true → порядок ДОСТУПА (последний использованный — в конец)
Map<String, Integer> accessOrder = new LinkedHashMap<>(16, 0.75f, true);
```

Режим порядка доступа полезен для **LRU-кэша** (Least Recently Used):

```java
Map<String, Integer> lru = new LinkedHashMap<>(16, 0.75f, true);
lru.put("A", 1);
lru.put("B", 2);
lru.put("C", 3);
System.out.println(lru); // {A=1, B=2, C=3}

lru.get("A"); // обращение к "A" перемещает его в конец
System.out.println(lru); // {B=2, C=3, A=1}

lru.get("B");
System.out.println(lru); // {C=3, A=1, B=2}
```

### 6.4. TreeMap — Map с сортировкой по ключам

**TreeMap** хранит пары ключ-значение, **отсортированные по ключам**. Внутри — красно-чёрное дерево (самобалансирующееся двоичное дерево поиска).

> **Аналогия:** HashMap — куча книг на столе. TreeMap — книги, расставленные по алфавиту на полке. Вставка медленнее (нужно найти правильное место), но зато всегда порядок!

```java
Map<String, Integer> tree = new TreeMap<>();
tree.put("Виктор", 22);
tree.put("Анна", 25);
tree.put("Борис", 30);

System.out.println(tree); // {Анна=25, Борис=30, Виктор=22}
// Всегда отсортированы по ключу (алфавитный порядок для String)
```

**Визуализация красно-чёрного дерева:**
```
Вставка: Виктор, Анна, Борис

           Борис(30)
          /         \
    Анна(25)     Виктор(22)

Обход дерева "в порядке" (in-order):
  Анна → Борис → Виктор  (алфавитный порядок!)
```

### 6.5. Сравнение трёх реализаций Map

```
┌─────────────────────┬──────────────┬────────────────┬──────────────┐
│ Характеристика      │ HashMap      │ LinkedHashMap  │ TreeMap      │
├─────────────────────┼──────────────┼────────────────┼──────────────┤
│ Порядок             │ Нет          │ Порядок встав. │ Сортировка   │
│ put/get/remove      │ O(1)         │ O(1)           │ O(log n)     │
│ null-ключ           │ Да (один)    │ Да (один)      │ Нет! ❌      │
│ Внутренняя стр-ра   │ Хеш-таблица │ Хеш + список   │ Красно-чёрн. │
│ Реализует           │ Map          │ Map            │ Map +        │
│                     │              │                │ NavigableMap │
│ Память              │ Средняя      │ Чуть больше    │ Больше       │
│ Когда использовать  │ По умолчанию │ Нужен порядок  │ Нужна сортир.│
└─────────────────────┴──────────────┴────────────────┴──────────────┘
```

### 6.6. Уникальные методы TreeMap

TreeMap реализует `NavigableMap`, у которого есть мощные методы:

```java
TreeMap<Integer, String> scores = new TreeMap<>();
scores.put(60, "удовл.");
scores.put(70, "хорошо");
scores.put(85, "отлично");
scores.put(50, "неудовл.");
scores.put(95, "превосх.");

// Первый и последний ключ
System.out.println(scores.firstKey());  // 50
System.out.println(scores.lastKey());   // 95

// Ближайший ключ ≤ заданному
System.out.println(scores.floorKey(72)); // 70  (ближайший ≤ 72)
System.out.println(scores.floorKey(70)); // 70  (точное совпадение)

// Ближайший ключ ≥ заданному  
System.out.println(scores.ceilingKey(72)); // 85 (ближайший ≥ 72)

// Ближайший строго меньший / больший
System.out.println(scores.lowerKey(70));  // 60  (строго < 70)
System.out.println(scores.higherKey(70)); // 85  (строго > 70)

// Подмножество (от 60 до 85 включительно)
System.out.println(scores.subMap(60, true, 85, true));
// {60=удовл., 70=хорошо, 85=отлично}

// Все с ключом < 70
System.out.println(scores.headMap(70)); // {50=неудовл., 60=удовл.}

// Все с ключом ≥ 70
System.out.println(scores.tailMap(70)); // {70=хорошо, 85=отлично, 95=превосх.}

// В обратном порядке
System.out.println(scores.descendingMap()); // {95=превосх., 85=отлично, ...}
```

### 6.7. TreeMap и Comparable / Comparator

Для сортировки ключей TreeMap должен уметь их **сравнивать**. Два варианта:

**Вариант 1: Ключи реализуют Comparable** (String, Integer и др. уже реализуют):
```java
TreeMap<String, Integer> map = new TreeMap<>(); // String реализует Comparable
```

**Вариант 2: Передать Comparator в конструктор:**
```java
// Обратный порядок
TreeMap<String, Integer> map = new TreeMap<>(Comparator.reverseOrder());
map.put("Анна", 25);
map.put("Борис", 30);
map.put("Виктор", 22);
System.out.println(map); // {Виктор=22, Борис=30, Анна=25}

// По длине строки
TreeMap<String, Integer> byLength = new TreeMap<>(Comparator.comparingInt(String::length));
```

> **Связь с темами 11, 12:** Comparator и Comparable подробно разберём в темах 11 и 12.

### 6.8. TreeMap и null

```java
TreeMap<String, Integer> tree = new TreeMap<>();
tree.put(null, 1); // 💥 NullPointerException!
// TreeMap не допускает null-ключей (нельзя сравнить null!)
// Но null-ЗНАЧЕНИЯ допускаются:
tree.put("ключ", null); // ✅ ОК
```

> **Итак, запомни:**
> - **HashMap** — нет порядка, O(1), null-ключ ОК → используй по умолчанию
> - **LinkedHashMap** — порядок вставки (или доступа), O(1), null-ключ ОК → если важен порядок
> - **TreeMap** — сортировка по ключу, O(log n), null-ключ ❌ → если нужна сортировка или NavigableMap

---


# Тема 10: HashMap — Как устроен?

---

## 🎓 БЛОК 1. ЛЕКЦИЯ

### 10.1. Внутренняя структура HashMap

HashMap — это **массив бакетов (buckets)**, где каждый бакет — это связный список (или дерево при большом количестве коллизий).

```java
// Упрощённая внутренняя структура:
public class HashMap<K, V> {
    Node<K,V>[] table;     // массив бакетов
    int size;              // количество пар
    int threshold;         // порог для расширения
    float loadFactor;      // коэффициент загрузки (по умолч. 0.75)
    
    static class Node<K,V> {
        int hash;          // кешированный хеш ключа
        K key;
        V value;
        Node<K,V> next;    // следующий узел в цепочке (коллизия)
    }
}
```

**Визуализация:**
```
HashMap table[] (DEFAULT_CAPACITY = 16):

index: [0]  [1]  [2]  [3]  [4]  [5]  [6]  [7] ... [15]
        │    │    │    │    │    │    │    │         │
        ↓    ↓    ↓    ↓    ↓    ↓    ↓    ↓         ↓
       null  │   null  │   null null  │   null      null
             ↓         ↓              ↓
          ┌─────┐   ┌─────┐       ┌─────┐
          │K: Б  │   │K: A  │       │K: В  │
          │V: 30 │   │V: 25 │       │V: 22 │
          │next──┼→null     │       │next──┼→┌─────┐  (коллизия!)
          └─────┘   └─────┘       └─────┘  │K: Г  │
                                            │V: 28 │
                                            │next→null
                                            └─────┘
```

### 10.2. Как вычисляется индекс бакета

Когда ты вызываешь `map.put(key, value)`:

```
Шаг 1: hash = key.hashCode()
Шаг 2: hash = hash ^ (hash >>> 16)   ← дополнительное перемешивание!
Шаг 3: index = hash & (table.length - 1)   ← вместо % используется &

Пример для key = "Анна":
  hashCode("Анна") = 1234567
  hash = 1234567 ^ (1234567 >>> 16) = 1234567 ^ 18 = 1234581
  index = 1234581 & 15 = 1234581 % 16 = 5   (для 16 бакетов)
```

**Зачем `hash ^ (hash >>> 16)`?** Это "размазывает" старшие биты на младшие. Без этого, если все hashCode отличаются только в старших битах — они все попадут в один бакет.

**Зачем `&` вместо `%`?** Побитовое И быстрее деления. Работает, только когда размер = степень двойки (16, 32, 64...).

### 10.3. Как работает put(key, value) — пошагово

```java
map.put("Анна", 25);
```

```
Шаг 1: hash = hash("Анна") = 5 (для примера)
Шаг 2: index = 5 & (16-1) = 5
Шаг 3: Смотрим table[5]:
        │
        ├─ table[5] == null → просто создаём Node и кладём
        │  table[5] = new Node(hash=5, key="Анна", value=25, next=null)
        │
        └─ table[5] != null → уже есть элемент(ы)!
           │
           ├─ Проверяем ВСЕ узлы в цепочке:
           │  hash совпадает И key.equals(existingKey)?
           │  │
           │  ├─ Да → ОБНОВЛЯЕМ value (перезапись)
           │  │
           │  └─ Нет → добавляем в конец цепочки (новый Node)
           │
           └─ Если цепочка стала ≥ 8 → превращаем в дерево (treeify)
```

**Конкретный пример:**

```
map.put("Анна", 25):
  hash("Анна") → бакет [5]
  table[5] пуст → создаём Node("Анна", 25)

  table[5] → [Анна=25] → null

map.put("Борис", 30):
  hash("Борис") → бакет [1]
  table[1] пуст → создаём Node("Борис", 30)

map.put("Виктор", 22):
  hash("Виктор") → бакет [5]  ← КОЛЛИЗИЯ с "Анна"!
  table[5] не пуст → проверяем цепочку:
    "Анна".equals("Виктор")? → false
    → Добавляем в конец цепочки

  table[5] → [Анна=25] → [Виктор=22] → null

map.put("Анна", 26):
  hash("Анна") → бакет [5]
  table[5] не пуст → проверяем цепочку:
    hash совпадает И "Анна".equals("Анна")? → true!
    → ОБНОВЛЯЕМ: value 25 → 26

  table[5] → [Анна=26] → [Виктор=22] → null
```

### 10.4. Как работает get(key)

```java
String value = map.get("Виктор");
```

```
Шаг 1: hash = hash("Виктор") → бакет [5]
Шаг 2: Идём по цепочке в table[5]:
  
  [Анна=26] → hash совпадает? Нет (или да, но equals("Виктор")? Нет) → next
  [Виктор=22] → hash совпадает? Да. equals("Виктор")? Да! → return 22 ✅
```

### 10.5. Load Factor и расширение (rehash)

**Load Factor** (коэффициент загрузки) — порог заполненности, при котором HashMap расширяется.

```
DEFAULT_LOAD_FACTOR = 0.75

threshold = capacity × loadFactor = 16 × 0.75 = 12

Когда size > threshold → РАСШИРЕНИЕ (resize)!
```

**Почему 0.75?** Компромисс:
- 1.0 — экономия памяти, но много коллизий
- 0.5 — мало коллизий, но расход памяти
- **0.75** — баланс скорости и памяти

**Процесс расширения (rehash):**

```
ДО (capacity = 16, size = 13 > threshold = 12):
table[16]:
  [0]  [1]  [2]  ...  [15]
   │    │    │          │
   ↓    ↓    ↓          ↓
  элементы разбросаны по 16 бакетам

ПОСЛЕ (capacity = 32, threshold = 24):
table[32]:
  [0]  [1]  [2]  ...  [31]
   │    │    │          │
   ↓    ↓    ↓          ↓
  ВСЕ ЭЛЕМЕНТЫ ПЕРЕСЧИТАНЫ!
  index = hash & (32-1)  ← новая маска
```

⚠️ При resize ВСЕ элементы **пересчитываются** (новый индекс бакета). Это O(n)! Поэтому если знаешь размер — задай capacity в конструкторе.

### 10.6. Treeification — дерево вместо цепочки

С Java 8: если в одном бакете ≥ **8** элементов (коллизий) — цепочка превращается в **красно-чёрное дерево**. Это ускоряет поиск с O(n) до O(log n).

```
Цепочка (< 8 элементов):
  table[5] → A → B → C → D → null
  Поиск: O(n) — проверяем каждый

Дерево (≥ 8 элементов):
  table[5] →     C
               /     \
              A       E
             / \     / \
            ...     D   F
  Поиск: O(log n) — бинарный поиск
```

При уменьшении до ≤ **6** элементов — дерево обратно превращается в цепочку (untreeify).

### 10.7. Сводная таблица сложности

```
┌───────────────────────┬────────────────┬────────────────────────────────┐
│ Операция              │ Сложность      │ Комментарий                    │
├───────────────────────┼────────────────┼────────────────────────────────┤
│ put(key, value)       │ O(1) среднее   │ O(n) при resize                │
│ get(key)              │ O(1) среднее   │ O(log n) при treeified бакете  │
│ remove(key)           │ O(1) среднее   │                                │
│ containsKey(key)      │ O(1) среднее   │                                │
│ containsValue(value)  │ O(n) всегда!   │ Перебор ВСЕХ элементов         │
│ size()                │ O(1)           │                                │
│ resize                │ O(n)           │ Пересчёт всех бакетов          │
└───────────────────────┴────────────────┴────────────────────────────────┘
```

> **Итого:**
> - HashMap = массив бакетов, каждый бакет = цепочка/дерево
> - Индекс = hash & (capacity - 1)
> - Load factor 0.75 → resize при 75% заполнении
> - ≥ 8 коллизий → цепочка → дерево (Java 8+)
> - O(1) в среднем, O(n) при resize или вырожденном случае

---
