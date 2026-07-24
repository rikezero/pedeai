# Pedeaí

App Android de registro de vendas. Permite criar pedidos com múltiplos itens (descrição, quantidade, valor unitário), calcula o valor total de cada item e do pedido, e mantém histórico de todos os pedidos registrados.

## Stack

- Kotlin
- Jetpack Compose
- Room (persistência local)
- Coroutines
- Arquitetura MVVM

## Requisitos

- Android Studio Koala ou superior
- JDK 17
- Android SDK 34

## Como rodar

Abra o projeto no Android Studio e execute `app` em um emulador ou dispositivo (minSdk 24).

Via linha de comando:

```
./gradlew assembleDebug
```
