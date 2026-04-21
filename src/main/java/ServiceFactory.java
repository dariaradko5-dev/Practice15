import java.lang.reflect.InvocationTargetException;

public class ServiceFactory {
public static Object create(String className){
    try {
    Class<?> clazz = Class.forName(className);
    return clazz.getConstructor().newInstance();
    } catch (Exception e) {
        throw new RuntimeException(e);
    }
}
}
