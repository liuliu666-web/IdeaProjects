package Test18;

public class UserPermissionManager {
    public static void main(String[] args) {
        // 遍历所有角色并显示权限信息
        System.out.println("========== 用户权限管理系统 ==========");
        for (UserRole role : UserRole.values()) {
            role.displayPermissions();
        }
    }
}
