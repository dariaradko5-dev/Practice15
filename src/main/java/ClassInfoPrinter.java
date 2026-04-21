import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Arrays;

public class ClassInfoPrinter {
    public static void print(Class<?> clazz){
        System.out.println("ClassInfoPrinter");
        System.out.println("name: " + clazz.getName());
        System.out.println(clazz.getSuperclass());
        System.out.println(Arrays.toString(clazz.getInterfaces()));
        System.out.println("Поля:");
        for (Field field : clazz.getDeclaredFields()) {
            System.out.println(field.getName());
        }

        System.out.println("Методи:");
        for (Method method : clazz.getDeclaredMethods()) {
            System.out.println(method.getName());
        }
    }
}
