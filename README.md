# Lab 3

## Сравнение
- **Портируемость:** JAX-RS выше (стандарт), но на практике “переносимость” ломают расширения реализаций; Spring - lock-in на Spring.
- **Скорость разработки/интеграции:** Spring обычно быстрее (автоконфиг, Actuator, Security, интеграции).
- **Эксплуатация (health/metrics/obs):** Spring Boot даёт это “из коробки”; JAX-RS - через контейнер/MicroProfile, зависит от выбора.
- **Безопасность:** Spring Security мощный и стандарт де-факто в Spring; в JAX-RS - механизмы платформы/контейнера.
- **Тестирование:** в Spring инструменты более унифицированы; в JAX-RS зависят от реализации.
- **Выбор по умолчанию:** Spring Boot + Spring MVC для большинства REST-сервисов (простота + зрелая эксплуатация).
- **Когда JAX-RS лучше:** если проект в Jakarta EE/MicroProfile/Quarkus и принципиален стандарт/контейнерная модель.
- **Перспективность:** при трудоустройстве чаще важно знать Spring
- **Хочется:** хочу потыкать побольше Spring
- **Итог:** Spring REST

## Запуск

`./gradlew clean bootRun`

## Ссылки

lab3, xml, json:

- <http://localhost:8080/api/authors?format=xml>
- <http://localhost:8080/api/books?format=xml>
- <http://localhost:8080/api/authors?format=json>
- <http://localhost:8080/api/books?format=json>

lab2, default:

<http://localhost:8080>
