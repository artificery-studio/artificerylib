# The Artificery Library

A collection of utilities for [Artificery Studio](https://artificery.studio) mod projects.

## For Users

It contains useful stuff that are used in multiple mod projects, so that we don't have to copy-paste them.
You generally do not need to use this library unless it is required by an Artificery Studio mod project.

## For Developers

Do note that this is not meant to be used in other projects outside of Artificery Studio, as it may contain
code that is specific to our projects and may not work in other contexts.
The built version also packages some SQL JDBC Drivers (which are licensed separately).

If you are looking for a more "general-purpose" utility library, you should check out something
like [owo-lib](https://modrinth.com/project/ccKDOlHs) or [Collective](https://modrinth.com/project/e0M1UDsY), because
this is not intended to be that.

```groovy
repositories {
    maven("https://maven.artificery.studio")
}
dependencies {
    // one module per loader: artificerylib-fabric / artificerylib-neoforge
    modImplementation "studio.artificery:artificerylib-fabric:${artificerylib_version}+mc${minecraft_version}"
}
```
