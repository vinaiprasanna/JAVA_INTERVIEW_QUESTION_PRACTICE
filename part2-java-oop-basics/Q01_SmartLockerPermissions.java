// Q1. Smart Locker Permissions
public class Q01_SmartLockerPermissions {

    static class Permissions {
        static final int ENTER = 1;   // 0001
        static final int LOCK = 2;    // 0010
        static final int GUEST = 4;   // 0100
        static final int FREEZE = 8;  // 1000

        static int grant(int current, int flag) {
            return current | flag;
        }

        static int revoke(int current, int flag) {
            return current & ~flag;
        }

        static boolean has(int current, int flag) {
            return (current & flag) == flag;
        }

        static int toggle(int current, int flag) {
            return current ^ flag;
        }

        static String describe(int current) {
            StringBuilder sb = new StringBuilder();
            int[] flags = {ENTER, LOCK, GUEST, FREEZE};
            String[] names = {"ENTER", "LOCK", "GUEST", "FREEZE"};

            for (int i = 0; i < flags.length; i++) {
                if ((current & flags[i]) != 0) {
                    if (sb.length() > 0) {
                        sb.append("|");
                    }
                    sb.append(names[i]);
                }
            }
            return sb.length() == 0 ? "NONE" : sb.toString();
        }
    }

    public static void main(String[] args) {
        int perms = 0;
        System.out.println("Start:        " + Permissions.describe(perms));

        perms = Permissions.grant(perms, Permissions.ENTER | Permissions.GUEST);
        System.out.println("Grant E & G:  " + Permissions.describe(perms));

        perms = Permissions.toggle(perms, Permissions.LOCK);
        System.out.println("Toggle LOCK:  " + Permissions.describe(perms));

        perms = Permissions.revoke(perms, Permissions.ENTER);
        System.out.println("Revoke ENTER: " + Permissions.describe(perms));

        System.out.println("Has GUEST?    " + Permissions.has(perms, Permissions.GUEST));
        System.out.println("Has ENTER?    " + Permissions.has(perms, Permissions.ENTER));
    }
}
