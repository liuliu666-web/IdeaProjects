package Test18;

public enum UserRole {
    ADMIN("管理员", "具有所有权限，包括用户管理、数据修改、系统设置等"),
    USER("普通用户", "具有基本操作权限，如查看和修改个人信息"),
    GUEST("访客", "仅具有查看公开信息的权限");

    private final String roleName;
    private final String permissionDescription;

    // 枚举构造函数
    UserRole(String roleName, String permissionDescription) {
        this.roleName = roleName;
        this.permissionDescription = permissionDescription;
    }

    // 获取角色名称
    public String getRoleName() {
        return roleName;
    }

    // 获取权限描述
    public String getPermissionDescription() {
        return permissionDescription;
    }

    // 根据角色输出权限信息
    public void displayPermissions() {
        System.out.println("角色: " + roleName + " (" + this.name() + ")");
        System.out.println("权限: " + permissionDescription);
        System.out.println("-----------------------------------");
    }
}
