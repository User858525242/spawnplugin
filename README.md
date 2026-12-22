# SimpleSpawn

A small spawn plugin for Paper 26.3.

## Commands

| Command | Description |
| --- | --- |
| `/spawn` | Teleport to the saved spawn. |
| `/setspawn` | Set the spawn at your current location. |
| `/setspawan` | Alias for `/setspawn`. |

## Permission

- `spawn.set` — required for `/setspawn` (OP by default).

The spawn location is saved in `plugins/SimpleSpawn/config.yml` and stays saved after a restart.

## Requirements

- Paper 26.3
- Java 25
- Gradle 9.1 or newer

## Build

Run the following command in the project folder:

```bash
gradle build
```

On Windows, if you use the Gradle executable downloaded by your build script, run that executable with the `build` task.

The plugin JAR will be in:

```text
build/libs/SimpleSpawn-1.1.1.jar
```

Copy the JAR into your server's `plugins` folder and restart the server.

## License

This project is licensed under the MIT License. See [LICENSE](LICENSE).
