package task2;

import java.io.PrintStream;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;

public class Main {

    public static void main(String[] args) {
        run(System.out);
    }

    public static void run(PrintStream out) {
        TaskWorker worker = new TaskWorker(out);
        ArgumentFactory factory = new ArgumentFactory();
        int totalCalls = 0;

        for (Method method : TaskWorker.class.getDeclaredMethods()) {
            InvokeCount annotation = method.getAnnotation(InvokeCount.class);
            if (annotation == null) {
                continue;
            }

            int modifiers = method.getModifiers();
            if (!Modifier.isProtected(modifiers) && !Modifier.isPrivate(modifiers)) {
                out.println("Skipped (not protected/private): " + method.getName());
                continue;
            }

            method.setAccessible(true);

            Class<?>[] parameterTypes = method.getParameterTypes();
            Object[] arguments = new Object[parameterTypes.length];

            for (int i = 0; i < parameterTypes.length; i++) {
                Object value = factory.create(parameterTypes[i]);
                if (value == ArgumentFactory.UNSUPPORTED) {
                    out.println("Note: no instance for " + parameterTypes[i].getName() + ", passing null");
                    value = null;
                }
                arguments[i] = value;
            }

            for (int i = 0; i < annotation.value(); i++) {
                try {
                    Object result = method.invoke(worker, arguments);
                    totalCalls++;
                    if (result != null) {
                        out.println("result: " + result);
                    }
                } catch (ReflectiveOperationException e) {
                    out.println("Call of " + method.getName() + " failed: " + e.getCause());
                }
            }
            out.println("--- " + method.getName() + " called " + annotation.value() + " time(s), params: "
                    + describe(parameterTypes));
        }

        out.println("Total calls: " + totalCalls);
    }

    private static String describe(Class<?>[] parameterTypes) {
        StringBuilder text = new StringBuilder("[");
        for (int i = 0; i < parameterTypes.length; i++) {
            text.append(i > 0 ? ", " : "").append(parameterTypes[i].getSimpleName());
        }
        return text.append("]").toString();
    }
}
