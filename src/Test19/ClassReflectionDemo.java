package Test19;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

public class ClassReflectionDemo {

    public static void main(String[] args) {
        // 示例：获取String类的信息
        getClassInfo(String.class);

        System.out.println("\n\n========== 分割线 ==========\n");

        // 示例：获取自定义类的信息
        getClassInfo(SampleClass.class);
    }

    /**
     * 获取任意类的所有方法和属性信息
     * @param clazz 要获取信息的类
     */
    public static void getClassInfo(Class<?> clazz) {
        System.out.println("正在分析类: " + clazz.getName());

        // 获取并显示所有属性
        System.out.println("\n=== 属性列表 ===");
        Field[] fields = clazz.getDeclaredFields();
        if (fields.length == 0) {
            System.out.println("该类没有属性");
        } else {
            for (Field field : fields) {
                System.out.println("属性名: " + field.getName() +
                        ", 类型: " + field.getType().getName() +
                        ", 修饰符: " + field.getModifiers());
            }
        }

        // 获取并显示所有方法
        System.out.println("\n=== 方法列表 ===");
        Method[] methods = clazz.getDeclaredMethods();
        if (methods.length == 0) {
            System.out.println("该类没有方法");
        } else {
            for (Method method : methods) {
                System.out.println("方法名: " + method.getName() +
                        ", 返回类型: " + method.getReturnType().getName() +
                        ", 参数个数: " + method.getParameterCount() +
                        ", 修饰符: " + method.getModifiers());
            }
        }
    }
}
