package com.udacity.webcrawler.profiler;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.time.Clock;
import java.time.Duration;
import java.time.Instant;
import java.util.Objects;

/**
 * A method interceptor that checks whether {@link Method}s are annotated with the {@link Profiled}
 * annotation. If they are, the method interceptor records how long the method invocation took.
 */
final class ProfilingMethodInterceptor implements InvocationHandler {

  private final Clock clock;
  private final Object target;
  private final ProfilingState state;

  ProfilingMethodInterceptor(Clock clock, Object target, ProfilingState state) {
    this.clock = Objects.requireNonNull(clock);
    this.target = Objects.requireNonNull(target);
    this.state = Objects.requireNonNull(state);
  }

  @Override
  public Object invoke(Object proxy, Method method, Object[] args) throws Throwable {
    // Handle Object#equals(Object) specially
    if (method.getDeclaringClass() == Object.class && method.getName().equals("equals")) {
      return method.invoke(target, args);
    }

    // Check if method is annotated with @Profiled
    boolean isProfiled = method.isAnnotationPresent(Profiled.class);

    Instant start = null;
    if (isProfiled) {
      start = clock.instant();
    }

    try {
      // Invoke the actual method
      return method.invoke(target, args);
    } catch (InvocationTargetException e) {
      // Unwrap and rethrow the original exception
      throw e.getTargetException();
    } catch (IllegalAccessException e) {
      throw new RuntimeException(e);
    } finally {
      // Record the time even if an exception occurred
      if (isProfiled && start != null) {
        Duration duration = Duration.between(start, clock.instant());
        state.record(target.getClass(), method, duration);
      }
    }
  }
}