# Report 


## Objective
Implement a news portal simulation where subscribers receive notifications about new articles. Use Observer to manage subscriptions and Strategy to select delivery methods.


## Architecture
- Observer: `NewsAgency` (subject) + `Subscriber` (observers)
- Strategy: `INotificationStrategy` with `EmailStrategy`, `SmsStrategy`, `PushStrategy`.
- Factory: `StrategyFactory` creates strategies by key or class name (plugin-style).
- Decorator: `MessageDecorator` chain allows producing short or detailed notifications.


## How it meets the task skeleton
- `NewsAgency` manages registration and notifications.
- `NotificationStrategy` interface implemented by delivery classes.
- Subscribers can change strategies at runtime via `setStrategy`.
- Combined use of Observer + Strategy shown in `Main`.


