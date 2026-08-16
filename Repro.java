import com.google.common.collect.Iterables;
import java.util.List;

/**
 * Reproducer for bazelbuild/bazel#30743 (root cause: OpenJDK JDK-8225377,
 * tracked at google/error-prone#5426).
 *
 * <p>Iterables.getLast(iterable, defaultValue) declares defaultValue with
 * Guava's type-use @ParametricNullness, so passing null is legal. Error Prone's
 * NullArgumentForNonNullParameter nevertheless rejects it when javac (the JDK
 * running JavaBuilder + Error Prone) does not make that type-use annotation
 * visible across the compilation boundary. That is javac's default on JDK &lt; 22
 * unless -XDaddTypeAnnotationsToSymbol=true is passed; Bazel's JavaBuilder does
 * not pass it, so the check fires when the analyzer runs on JDK 21 and is clean
 * when it runs on JDK 22+.
 */
public class Repro {
  static <T> T lastOrNull(List<T> xs) {
    return Iterables.getLast(xs, null);
  }
}
