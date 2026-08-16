# Reproducer for [bazelbuild/bazel#30743](https://github.com/bazelbuild/bazel/issues/30743)

Error Prone's `NullArgumentForNonNullParameter` false-positives on
`Iterables.getLast(xs, null)` (a `@ParametricNullness` default) when JavaBuilder
runs the analyzer on **JDK ≤ 21** — because it doesn't pass
`-XDaddTypeAnnotationsToSymbol=true` (OpenJDK JDK-8225377; google/error-prone#5426).

Guava is vendored (`guava.jar`), so no network is needed beyond `rules_java`/JDKs.

```bash
bazelisk build //:repro                 # analyzer JDK 21          -> FALSE POSITIVE (fails)
bazelisk build --config=jdk25 //:repro  # analyzer JDK 25          -> clean (fix default-on)
bazelisk build --config=flag21 //:repro # JDK 21 + the flag        -> clean (the fix)
```

The only variable is the JDK that runs the analyzer, not `-source`/`-target`.
