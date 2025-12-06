package Test10;
import java.lang.reflect.Method;
public class ReflectionDemo {
    public static void main(String[] args) {
        try {
            Class<?> clazz = BankAccount.class;

            Object account = clazz.newInstance();

            Method depositMethod = clazz.getMethod("deposit", double.class);

            depositMethod.invoke(account, 1000.0);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
