package com.example.course;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.function.Consumer;

public class Executor {

    public static void invokeAnnotatedMethods(Processor processor, Consumer<String> log) {
        Class<?> cls = processor.getClass();
        for (Method method : cls.getDeclaredMethods()) {
            // We only care about private or protected methods
            if (Modifier.isProtected(method.getModifiers()) || Modifier.isPrivate(method.getModifiers())) {

                boolean isAnnotated = method.isAnnotationPresent(Repeat.class);
                Repeat repeat = method.getAnnotation(Repeat.class);
                int times = isAnnotated ? repeat.times() : 1;
                method.setAccessible(true);

                Object[] args;
                try {
                    args = method.getParameterCount() == 0 ? new Object[0] : getArgs(method);
                } catch (IllegalArgumentException e) {
                    log.accept("Пропущен метод " + method.getName() + ": " + e.getMessage());
                    continue;
                }

                for (int i = 0; i < times; i++) {
                    try {
                        method.invoke(processor, args);
                        log.accept("+ Выполнен метод: " + method.getName());
                    } catch (IllegalArgumentException | IllegalAccessException | InvocationTargetException e) {
                        log.accept("- Ошибка при вызове " + method.getName() + ": " + e.getMessage());
                    }
                }
            }
        }
    }

    private static Object[] getArgs(Method method) {
        Class<?>[] paramTypes = method.getParameterTypes();
        Object[] args = new Object[paramTypes.length];

        for (int i = 0; i < paramTypes.length; i++) {
            if (paramTypes[i] == int[].class) {
                args[i] = new int[]{0, 1, 0, 0};
            } else if (paramTypes[i] == String.class && method.getName().equals("reset")) {
                args[i] = "default int var";
            } else if (paramTypes[i] == String.class && method.getName().equals("log")) {
                args[i] = "default status";
            } else {
                throw new IllegalArgumentException("Unsupported parameter type: " + paramTypes[i]);
            }
        }
        return args;
    }

    public static void execute(String name, Consumer<String> log) {
        Processor processor = new Processor(name, log);
        invokeAnnotatedMethods(processor, log);
    }
}
