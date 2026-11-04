# Hytale Click Example

A Hytale plugin template demonstrating the included ClickEventLib sources. Right clicks report an entity UUID, block coordinates or `Air` in the player's chat.

## Features

| Example | Behavior |
|---|---|
| Click listener | Registers the default interaction handler during plugin setup and reacts to right clicks |
| Click Stick assets | Route primary and secondary item interactions through `ClickEventLib_Handler` |
| Test command | Registers `test` and replies with the plugin name and version |
| Packaging | Shadow jar includes dependencies and relocates Gson |

## Getting started

The source build requires JDK 25 and a compatible Hytale server jar at `libs/HytaleServer.jar`. The Unix wrapper script is absent, so use the included wrapper jar from the repository root:

```bash
java -classpath gradle/wrapper/gradle-wrapper.jar org.gradle.wrapper.GradleWrapperMain --no-daemon --console=plain build
```

The server jar is not in the repository, so the build fails without it. The configured output is `build/libs/HytaleTemplateTryClick-1.0.0.jar`, and a previously built jar is included.

## How it works

`ExamplePlugin.setup()` registers `ExampleCommand` and a listener through `ClickEventRegistry.init(this).register(...)`. The bundled `fr.swordtales.clickevent` sources resolve entity and block targets. JSON assets under `src/main/resources/Server/Item/` connect the Click Stick to the custom interaction codec. `src/main/resources/manifest.json` declares the entry point and asset pack; Gradle expands its values from `gradle.properties`.

## Limitations

`runServer` is configured to download a Paper Minecraft 1.21.10 jar, so it is not a working Hytale launch path. `deployToServer` targets a hardcoded Windows directory and should be reviewed before use. The build also warns about Kotlin targeting JVM 24 while Java targets 25. Item events require the configured interactions; the template does not detect arbitrary mouse input.

## License

MIT; see [LICENSE](LICENSE), copyright Hytale Modding Community.
