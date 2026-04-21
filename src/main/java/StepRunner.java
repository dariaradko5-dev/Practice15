import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class StepRunner {
    public static void run(Object target) throws Exception {
        Class<?> clazz = target.getClass();
        Method[] methods = clazz.getDeclaredMethods();
        List<Method> stepMethods = new ArrayList<>();
        for (Method method : methods) {
            if (method.isAnnotationPresent(Step.class)) {
                if (method.getReturnType()!= void.class || method.getParameterCount()>0) {
                    throw new Exception("Method " + method.getName() + " must have void return type and no parameters");
                }
                stepMethods.add(method);
            }
        }
        stepMethods.sort(Comparator.comparingInt(m -> m.getAnnotation(Step.class).order()));
        for (Method method : stepMethods) {
            method.setAccessible(true);
            try{
                method.invoke(target);
            } catch (IllegalAccessException e) {
                throw new StepException("Cannot access method " + method.getName(), e);
            }catch (InvocationTargetException e) {
                throw new StepException("Error executing method " + method.getName(), e.getCause());
            }
        }
    }
}